// default package

import android.app.Activity;
import android.text.SpannableString;
import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ko8 implements x34 {
    public final /* synthetic */ qo8 a;

    public ko8(qo8 qo8Var) {
        this.a = qo8Var;
    }

    @Override // x34
    public final boolean A() {
        return false;
    }

    @Override // x34
    public final long a() {
        return 0L;
    }

    @Override // x34
    public final boolean b() {
        return false;
    }

    @Override // x34
    public final boolean c() {
        return false;
    }

    @Override // x34
    public final int f() {
        return 0;
    }

    @Override // x34
    public final boolean h() {
        return false;
    }

    @Override // x34
    public final void j(int i) {
        boolean z = i != 0;
        qo8 qo8Var = this.a;
        qo8Var.C0 = z;
        qo8Var.e.requestLayout();
    }

    @Override // x34
    public final boolean k() {
        return false;
    }

    @Override // x34
    public final boolean l() {
        EditTextBoldCursor editField = this.a.c0.getEditField();
        if (editField == null) {
            return false;
        }
        editField.dispatchKeyEvent(new KeyEvent(0, 67));
        return true;
    }

    @Override // x34
    public final void m(String str) {
        EditTextBoldCursor editField = this.a.c0.getEditField();
        if (editField == null) {
            return;
        }
        int selectionEnd = editField.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            CharSequence m = yx3.m(str, editField.getPaint().getFontMetricsInt(), false, null, 0);
            editField.setText(editField.getText().insert(selectionEnd, m));
            int length = selectionEnd + m.length();
            editField.setSelection(length, length);
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override // x34
    public final void n() {
        nvb nvbVar;
        qo8 qo8Var = this.a;
        Activity parentActivity = qo8Var.getParentActivity();
        nvbVar = ((e) qo8Var).resourceProvider;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, nvbVar, parentActivity);
        String M0 = fg6.M0(2131752026, null);
        wd wdVar = alertDialog$Builder.a;
        wdVar.S = M0;
        wdVar.U = fg6.M0(2131752027, null);
        alertDialog$Builder.j(fg6.M0(2131752057, null), new z58(this, (byte) 10));
        alertDialog$Builder.g(fg6.M0(2131752563, null), null);
        alertDialog$Builder.o();
    }

    @Override // x34
    public final float o() {
        return 0.0f;
    }

    @Override // x34
    public final void w(long j, TLRPC.Document document, String str, boolean z) {
        qo8 qo8Var = this.a;
        EditTextBoldCursor editField = qo8Var.c0.getEditField();
        if (editField == null) {
            return;
        }
        int selectionEnd = editField.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            SpannableString spannableString = new SpannableString(str);
            um umVar = document != null ? new um(document, editField.getPaint().getFontMetricsInt()) : new um(j, editField.getPaint().getFontMetricsInt());
            umVar.cacheType = qo8Var.S.c;
            spannableString.setSpan(umVar, 0, spannableString.length(), 33);
            editField.setText(editField.getText().insert(selectionEnd, spannableString));
            int length = selectionEnd + spannableString.length();
            editField.setSelection(length, length);
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override // x34
    public final boolean z() {
        return this.a.C0;
    }

    @Override // x34
    public final void g(vdc vdcVar) {
    }

    @Override // x34
    public final void i(TLRPC.StickerSetCovered stickerSetCovered) {
    }

    @Override // x34
    public final void p() {
    }

    @Override // x34
    public final void q(TLRPC.StickerSetCovered stickerSetCovered) {
    }

    @Override // x34
    public final void r(int i) {
    }

    @Override // x34
    public final void s(ArrayList arrayList) {
    }

    @Override // x34
    public final void t() {
    }

    @Override // x34
    public final void v() {
    }

    @Override // x34
    public final void y(long j) {
    }

    @Override // x34
    public final void e(Object obj, Object obj2) {
    }

    @Override // x34
    public final void d(TLRPC.StickerSet stickerSet, TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override // x34
    public final void u(View view, Object obj, String str, Object obj2, boolean z, int i, int i2) {
    }

    @Override // x34
    public final void x(View view, TLRPC.Document document, String str, Object obj, g97 g97Var, boolean z, int i) {
    }
}
