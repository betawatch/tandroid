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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class hq8 implements n44 {
    public final /* synthetic */ nq8 a;

    public hq8(nq8 nq8Var) {
        this.a = nq8Var;
    }

    @Override // n44
    public final boolean A() {
        return false;
    }

    @Override // n44
    public final long a() {
        return 0L;
    }

    @Override // n44
    public final boolean b() {
        return false;
    }

    @Override // n44
    public final boolean c() {
        return false;
    }

    @Override // n44
    public final int f() {
        return 0;
    }

    @Override // n44
    public final boolean h() {
        return false;
    }

    @Override // n44
    public final void j(int i) {
        boolean z = i != 0;
        nq8 nq8Var = this.a;
        nq8Var.C0 = z;
        nq8Var.e.requestLayout();
    }

    @Override // n44
    public final boolean k() {
        return false;
    }

    @Override // n44
    public final boolean l() {
        EditTextBoldCursor editField = this.a.c0.getEditField();
        if (editField == null) {
            return false;
        }
        editField.dispatchKeyEvent(new KeyEvent(0, 67));
        return true;
    }

    @Override // n44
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
            CharSequence m = oy3.m(str, editField.getPaint().getFontMetricsInt(), false, null, 0);
            editField.setText(editField.getText().insert(selectionEnd, m));
            int length = selectionEnd + m.length();
            editField.setSelection(length, length);
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // n44
    public final void n() {
        rxb rxbVar;
        nq8 nq8Var = this.a;
        Activity parentActivity = nq8Var.getParentActivity();
        rxbVar = ((e) nq8Var).resourceProvider;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rxbVar, parentActivity);
        String M0 = fi6.M0(2131752027, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = fi6.M0(2131752028, null);
        alertDialog$Builder.j(fi6.M0(2131752058, null), new u78(this, (byte) 10));
        alertDialog$Builder.g(fi6.M0(2131752564, null), null);
        alertDialog$Builder.o();
    }

    @Override // n44
    public final float o() {
        return 0.0f;
    }

    @Override // n44
    public final void w(long j, TLRPC.Document document, String str, boolean z) {
        nq8 nq8Var = this.a;
        EditTextBoldCursor editField = nq8Var.c0.getEditField();
        if (editField == null) {
            return;
        }
        int selectionEnd = editField.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            SpannableString spannableString = new SpannableString(str);
            bn bnVar = document != null ? new bn(document, editField.getPaint().getFontMetricsInt()) : new bn(j, editField.getPaint().getFontMetricsInt());
            bnVar.cacheType = nq8Var.S.c;
            spannableString.setSpan(bnVar, 0, spannableString.length(), 33);
            editField.setText(editField.getText().insert(selectionEnd, spannableString));
            int length = selectionEnd + spannableString.length();
            editField.setSelection(length, length);
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // n44
    public final boolean z() {
        return this.a.C0;
    }

    @Override // n44
    public final void g(dgc dgcVar) {
    }

    @Override // n44
    public final void i(TLRPC.StickerSetCovered stickerSetCovered) {
    }

    @Override // n44
    public final void p() {
    }

    @Override // n44
    public final void q(TLRPC.StickerSetCovered stickerSetCovered) {
    }

    @Override // n44
    public final void r(int i) {
    }

    @Override // n44
    public final void s(ArrayList arrayList) {
    }

    @Override // n44
    public final void t() {
    }

    @Override // n44
    public final void v() {
    }

    @Override // n44
    public final void y(long j) {
    }

    @Override // n44
    public final void e(Object obj, Object obj2) {
    }

    @Override // n44
    public final void d(TLRPC.StickerSet stickerSet, TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override // n44
    public final void u(View view, Object obj, String str, Object obj2, boolean z, int i, int i2) {
    }

    @Override // n44
    public final void x(View view, TLRPC.Document document, String str, Object obj, ta7 ta7Var, boolean z, int i) {
    }
}
