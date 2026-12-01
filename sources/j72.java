// default package

import android.text.SpannableString;
import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class j72 implements y24 {
    public final /* synthetic */ b82 a;

    public j72(b82 b82Var) {
        this.a = b82Var;
    }

    @Override // y24
    public final boolean A() {
        return false;
    }

    @Override // y24
    public final long a() {
        return 0L;
    }

    @Override // y24
    public final boolean b() {
        return false;
    }

    @Override // y24
    public final boolean c() {
        return false;
    }

    @Override // y24
    public final int f() {
        return 0;
    }

    @Override // y24
    public final boolean h() {
        return false;
    }

    @Override // y24
    public final void j(int i) {
        boolean z = i != 0;
        b82 b82Var = this.a;
        b82Var.t1 = z;
        b82Var.d.y2.requestLayout();
    }

    @Override // y24
    public final boolean k() {
        return false;
    }

    @Override // y24
    public final boolean l() {
        EditTextBoldCursor editField;
        om8 om8Var = this.a.s1;
        if (om8Var == null || (editField = om8Var.getEditField()) == null) {
            return false;
        }
        editField.dispatchKeyEvent(new KeyEvent(0, 67));
        return true;
    }

    @Override // y24
    public final void m(String str) {
        EditTextBoldCursor editField;
        om8 om8Var = this.a.s1;
        if (om8Var == null || (editField = om8Var.getEditField()) == null) {
            return;
        }
        int selectionEnd = editField.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            CharSequence m = zw3.m(str, editField.getPaint().getFontMetricsInt(), false, null, 0);
            editField.setText(editField.getText().insert(selectionEnd, m));
            int length = selectionEnd + m.length();
            editField.setSelection(length, length);
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    @Override // y24
    public final void n() {
        b82 b82Var = this.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, b82Var.c, b82Var.getContext());
        String M0 = ve6.M0(2131752025, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        hdVar.U = ve6.M0(2131752026, null);
        alertDialog$Builder.j(ve6.M0(2131752056, null), new fe1(this, (byte) 19));
        alertDialog$Builder.g(ve6.M0(2131752562, null), null);
        alertDialog$Builder.o();
    }

    @Override // y24
    public final float o() {
        return 0.0f;
    }

    @Override // y24
    public final void w(long j, TLRPC.Document document, String str, boolean z) {
        EditTextBoldCursor editField;
        om8 om8Var = this.a.s1;
        if (om8Var == null || (editField = om8Var.getEditField()) == null) {
            return;
        }
        int selectionEnd = editField.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            SpannableString spannableString = new SpannableString(str);
            gm gmVar = document != null ? new gm(document, editField.getPaint().getFontMetricsInt()) : new gm(j, editField.getPaint().getFontMetricsInt());
            gmVar.cacheType = 3;
            spannableString.setSpan(gmVar, 0, spannableString.length(), 33);
            editField.setText(editField.getText().insert(selectionEnd, spannableString));
            int length = selectionEnd + spannableString.length();
            editField.setSelection(length, length);
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    @Override // y24
    public final boolean z() {
        return this.a.t1;
    }

    @Override // y24
    public final void g(fbc fbcVar) {
    }

    @Override // y24
    public final void i(TLRPC.StickerSetCovered stickerSetCovered) {
    }

    @Override // y24
    public final void p() {
    }

    @Override // y24
    public final void q(TLRPC.StickerSetCovered stickerSetCovered) {
    }

    @Override // y24
    public final void r(int i) {
    }

    @Override // y24
    public final void s(ArrayList arrayList) {
    }

    @Override // y24
    public final void t() {
    }

    @Override // y24
    public final void v() {
    }

    @Override // y24
    public final void y(long j) {
    }

    @Override // y24
    public final void e(Object obj, Object obj2) {
    }

    @Override // y24
    public final void d(TLRPC.StickerSet stickerSet, TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override // y24
    public final void u(View view, Object obj, String str, Object obj2, boolean z, int i, int i2) {
    }

    @Override // y24
    public final void x(View view, TLRPC.Document document, String str, Object obj, w77 w77Var, boolean z, int i) {
    }
}
