// default package

import android.text.SpannableString;
import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class aa2 implements o84 {
    public final /* synthetic */ ta2 a;

    public aa2(ta2 ta2Var) {
        this.a = ta2Var;
    }

    @Override // o84
    public final boolean A() {
        return false;
    }

    @Override // o84
    public final long a() {
        return 0L;
    }

    @Override // o84
    public final boolean b() {
        return false;
    }

    @Override // o84
    public final boolean d() {
        return false;
    }

    @Override // o84
    public final int f() {
        return 0;
    }

    @Override // o84
    public final boolean h() {
        return false;
    }

    @Override // o84
    public final void j(int i) {
        boolean z = i != 0;
        ta2 ta2Var = this.a;
        ta2Var.w1 = z;
        ta2Var.d.B2.requestLayout();
    }

    @Override // o84
    public final boolean k() {
        return false;
    }

    @Override // o84
    public final boolean l() {
        EditTextBoldCursor editField;
        ay8 ay8Var = this.a.v1;
        if (ay8Var == null || (editField = ay8Var.getEditField()) == null) {
            return false;
        }
        editField.dispatchKeyEvent(new KeyEvent(0, 67));
        return true;
    }

    @Override // o84
    public final void m(String str) {
        EditTextBoldCursor editField;
        ay8 ay8Var = this.a.v1;
        if (ay8Var == null || (editField = ay8Var.getEditField()) == null) {
            return;
        }
        int selectionEnd = editField.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            CharSequence m = s24.m(str, editField.getPaint().getFontMetricsInt(), false, null, 0);
            editField.setText(editField.getText().insert(selectionEnd, m));
            int length = selectionEnd + m.length();
            editField.setSelection(length, length);
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override // o84
    public final void n() {
        ta2 ta2Var = this.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ta2Var.c, ta2Var.getContext());
        String M0 = uo6.M0(2131751991, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        efVar.X = uo6.M0(2131751992, null);
        alertDialog$Builder.j(uo6.M0(2131752022, null), new ye1(this, (byte) 20));
        alertDialog$Builder.g(uo6.M0(2131752532, null), null);
        alertDialog$Builder.o();
    }

    @Override // o84
    public final float o() {
        return 0.0f;
    }

    @Override // o84
    public final void w(long j, TLRPC.Document document, String str, boolean z) {
        EditTextBoldCursor editField;
        ay8 ay8Var = this.a.v1;
        if (ay8Var == null || (editField = ay8Var.getEditField()) == null) {
            return;
        }
        int selectionEnd = editField.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            SpannableString spannableString = new SpannableString(str);
            co coVar = document != null ? new co(document, editField.getPaint().getFontMetricsInt()) : new co(j, editField.getPaint().getFontMetricsInt());
            coVar.cacheType = 3;
            spannableString.setSpan(coVar, 0, spannableString.length(), 33);
            editField.setText(editField.getText().insert(selectionEnd, spannableString));
            int length = selectionEnd + spannableString.length();
            editField.setSelection(length, length);
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override // o84
    public final boolean z() {
        return this.a.w1;
    }

    @Override // o84
    public final void p() {
    }

    @Override // o84
    public final void t() {
    }

    @Override // o84
    public final void v() {
    }

    @Override // o84
    public final void g(aqc aqcVar) {
    }

    @Override // o84
    public final void i(TLRPC.StickerSetCovered stickerSetCovered) {
    }

    @Override // o84
    public final void q(TLRPC.StickerSetCovered stickerSetCovered) {
    }

    @Override // o84
    public final void r(int i) {
    }

    @Override // o84
    public final void s(ArrayList arrayList) {
    }

    @Override // o84
    public final void y(long j) {
    }

    @Override // o84
    public final void e(Object obj, Object obj2) {
    }

    @Override // o84
    public final void c(TLRPC.StickerSet stickerSet, TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override // o84
    public final void u(View view, Object obj, String str, Object obj2, boolean z, int i, int i2) {
    }

    @Override // o84
    public final void x(View view, TLRPC.Document document, String str, Object obj, mh7 mh7Var, boolean z, int i) {
    }
}
