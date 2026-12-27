// default package

import android.text.SpannableString;
import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class u92 implements j84 {
    public final /* synthetic */ na2 a;

    public u92(na2 na2Var) {
        this.a = na2Var;
    }

    @Override // j84
    public final boolean A() {
        return false;
    }

    @Override // j84
    public final long a() {
        return 0L;
    }

    @Override // j84
    public final boolean b() {
        return false;
    }

    @Override // j84
    public final boolean d() {
        return false;
    }

    @Override // j84
    public final int f() {
        return 0;
    }

    @Override // j84
    public final boolean h() {
        return false;
    }

    @Override // j84
    public final void j(int i) {
        boolean z = i != 0;
        na2 na2Var = this.a;
        na2Var.w1 = z;
        na2Var.d.B2.requestLayout();
    }

    @Override // j84
    public final boolean k() {
        return false;
    }

    @Override // j84
    public final boolean l() {
        EditTextBoldCursor editField;
        vx8 vx8Var = this.a.v1;
        if (vx8Var == null || (editField = vx8Var.getEditField()) == null) {
            return false;
        }
        editField.dispatchKeyEvent(new KeyEvent(0, 67));
        return true;
    }

    @Override // j84
    public final void m(String str) {
        EditTextBoldCursor editField;
        vx8 vx8Var = this.a.v1;
        if (vx8Var == null || (editField = vx8Var.getEditField()) == null) {
            return;
        }
        int selectionEnd = editField.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            CharSequence m = o24.m(str, editField.getPaint().getFontMetricsInt(), false, null, 0);
            editField.setText(editField.getText().insert(selectionEnd, m));
            int length = selectionEnd + m.length();
            editField.setSelection(length, length);
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // j84
    public final void n() {
        na2 na2Var = this.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, na2Var.c, na2Var.getContext());
        String M0 = oo6.M0(2131751991, null);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M0;
        dfVar.X = oo6.M0(2131751992, null);
        alertDialog$Builder.j(oo6.M0(2131752022, null), new te1(this, (byte) 20));
        alertDialog$Builder.g(oo6.M0(2131752532, null), null);
        alertDialog$Builder.o();
    }

    @Override // j84
    public final float o() {
        return 0.0f;
    }

    @Override // j84
    public final void w(long j, TLRPC.Document document, String str, boolean z) {
        EditTextBoldCursor editField;
        vx8 vx8Var = this.a.v1;
        if (vx8Var == null || (editField = vx8Var.getEditField()) == null) {
            return;
        }
        int selectionEnd = editField.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            SpannableString spannableString = new SpannableString(str);
            ao aoVar = document != null ? new ao(document, editField.getPaint().getFontMetricsInt()) : new ao(j, editField.getPaint().getFontMetricsInt());
            aoVar.cacheType = 3;
            spannableString.setSpan(aoVar, 0, spannableString.length(), 33);
            editField.setText(editField.getText().insert(selectionEnd, spannableString));
            int length = selectionEnd + spannableString.length();
            editField.setSelection(length, length);
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // j84
    public final boolean z() {
        return this.a.w1;
    }

    @Override // j84
    public final void p() {
    }

    @Override // j84
    public final void t() {
    }

    @Override // j84
    public final void v() {
    }

    @Override // j84
    public final void g(b9e b9eVar) {
    }

    @Override // j84
    public final void i(TLRPC.StickerSetCovered stickerSetCovered) {
    }

    @Override // j84
    public final void q(TLRPC.StickerSetCovered stickerSetCovered) {
    }

    @Override // j84
    public final void r(int i) {
    }

    @Override // j84
    public final void s(ArrayList arrayList) {
    }

    @Override // j84
    public final void y(long j) {
    }

    @Override // j84
    public final void e(Object obj, Object obj2) {
    }

    @Override // j84
    public final void c(TLRPC.StickerSet stickerSet, TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override // j84
    public final void u(View view, Object obj, String str, Object obj2, boolean z, int i, int i2) {
    }

    @Override // j84
    public final void x(View view, TLRPC.Document document, String str, Object obj, dh7 dh7Var, boolean z, int i) {
    }
}
