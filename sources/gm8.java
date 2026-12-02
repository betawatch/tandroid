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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class gm8 implements x24 {
    public final /* synthetic */ mm8 a;

    public gm8(mm8 mm8Var) {
        this.a = mm8Var;
    }

    @Override // x24
    public final boolean A() {
        return false;
    }

    @Override // x24
    public final long a() {
        return 0L;
    }

    @Override // x24
    public final boolean b() {
        return false;
    }

    @Override // x24
    public final boolean c() {
        return false;
    }

    @Override // x24
    public final int f() {
        return 0;
    }

    @Override // x24
    public final boolean h() {
        return false;
    }

    @Override // x24
    public final void j(int i) {
        boolean z = i != 0;
        mm8 mm8Var = this.a;
        mm8Var.C0 = z;
        mm8Var.e.requestLayout();
    }

    @Override // x24
    public final boolean k() {
        return false;
    }

    @Override // x24
    public final boolean l() {
        EditTextBoldCursor editField = this.a.c0.getEditField();
        if (editField == null) {
            return false;
        }
        editField.dispatchKeyEvent(new KeyEvent(0, 67));
        return true;
    }

    @Override // x24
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
            CharSequence m = yw3.m(str, editField.getPaint().getFontMetricsInt(), false, null, 0);
            editField.setText(editField.getText().insert(selectionEnd, m));
            int length = selectionEnd + m.length();
            editField.setSelection(length, length);
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override // x24
    public final void n() {
        atb atbVar;
        mm8 mm8Var = this.a;
        Activity parentActivity = mm8Var.getParentActivity();
        atbVar = ((e) mm8Var).resourceProvider;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, atbVar, parentActivity);
        String M0 = ue6.M0(2131752025, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        hdVar.U = ue6.M0(2131752026, null);
        alertDialog$Builder.j(ue6.M0(2131752056, null), new s38(this, (byte) 10));
        alertDialog$Builder.g(ue6.M0(2131752562, null), null);
        alertDialog$Builder.o();
    }

    @Override // x24
    public final float o() {
        return 0.0f;
    }

    @Override // x24
    public final void w(long j, TLRPC.Document document, String str, boolean z) {
        mm8 mm8Var = this.a;
        EditTextBoldCursor editField = mm8Var.c0.getEditField();
        if (editField == null) {
            return;
        }
        int selectionEnd = editField.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            SpannableString spannableString = new SpannableString(str);
            gm gmVar = document != null ? new gm(document, editField.getPaint().getFontMetricsInt()) : new gm(j, editField.getPaint().getFontMetricsInt());
            gmVar.cacheType = mm8Var.S.c;
            spannableString.setSpan(gmVar, 0, spannableString.length(), 33);
            editField.setText(editField.getText().insert(selectionEnd, spannableString));
            int length = selectionEnd + spannableString.length();
            editField.setSelection(length, length);
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override // x24
    public final boolean z() {
        return this.a.C0;
    }

    @Override // x24
    public final void p() {
    }

    @Override // x24
    public final void t() {
    }

    @Override // x24
    public final void v() {
    }

    @Override // x24
    public final void g(ibc ibcVar) {
    }

    @Override // x24
    public final void i(TLRPC.StickerSetCovered stickerSetCovered) {
    }

    @Override // x24
    public final void q(TLRPC.StickerSetCovered stickerSetCovered) {
    }

    @Override // x24
    public final void r(int i) {
    }

    @Override // x24
    public final void s(ArrayList arrayList) {
    }

    @Override // x24
    public final void y(long j) {
    }

    @Override // x24
    public final void e(Object obj, Object obj2) {
    }

    @Override // x24
    public final void d(TLRPC.StickerSet stickerSet, TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override // x24
    public final void u(View view, Object obj, String str, Object obj2, boolean z, int i, int i2) {
    }

    @Override // x24
    public final void x(View view, TLRPC.Document document, String str, Object obj, v77 v77Var, boolean z, int i) {
    }
}
