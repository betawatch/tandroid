// default package

import android.text.SpannableString;
import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class ca2 implements q84 {
    public final /* synthetic */ va2 a;

    public ca2(va2 va2Var) {
        this.a = va2Var;
    }

    @Override // q84
    public final boolean A() {
        return false;
    }

    @Override // q84
    public final long a() {
        return 0L;
    }

    @Override // q84
    public final boolean b() {
        return false;
    }

    @Override // q84
    public final boolean d() {
        return false;
    }

    @Override // q84
    public final int f() {
        return 0;
    }

    @Override // q84
    public final boolean h() {
        return false;
    }

    @Override // q84
    public final void j(int i) {
        boolean z = i != 0;
        va2 va2Var = this.a;
        va2Var.w1 = z;
        va2Var.d.B2.requestLayout();
    }

    @Override // q84
    public final boolean k() {
        return false;
    }

    @Override // q84
    public final boolean l() {
        EditTextBoldCursor editField;
        az8 az8Var = this.a.v1;
        if (az8Var == null || (editField = az8Var.getEditField()) == null) {
            return false;
        }
        editField.dispatchKeyEvent(new KeyEvent(0, 67));
        return true;
    }

    @Override // q84
    public final void m(String str) {
        EditTextBoldCursor editField;
        az8 az8Var = this.a.v1;
        if (az8Var == null || (editField = az8Var.getEditField()) == null) {
            return;
        }
        int selectionEnd = editField.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            CharSequence m = u24.m(str, editField.getPaint().getFontMetricsInt(), false, null, 0);
            editField.setText(editField.getText().insert(selectionEnd, m));
            int length = selectionEnd + m.length();
            editField.setSelection(length, length);
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override // q84
    public final void n() {
        va2 va2Var = this.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, va2Var.c, va2Var.getContext());
        String M0 = xo6.M0(2131751991, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        efVar.X = xo6.M0(2131751992, null);
        alertDialog$Builder.j(xo6.M0(2131752022, null), new af1(this, (byte) 20));
        alertDialog$Builder.g(xo6.M0(2131752532, null), null);
        alertDialog$Builder.o();
    }

    @Override // q84
    public final float o() {
        return 0.0f;
    }

    @Override // q84
    public final void w(long j, TLRPC.Document document, String str, boolean z) {
        EditTextBoldCursor editField;
        az8 az8Var = this.a.v1;
        if (az8Var == null || (editField = az8Var.getEditField()) == null) {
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
            tk4.g(e, true);
        }
    }

    @Override // q84
    public final boolean z() {
        return this.a.w1;
    }

    @Override // q84
    public final void p() {
    }

    @Override // q84
    public final void t() {
    }

    @Override // q84
    public final void v() {
    }

    @Override // q84
    public final void g(jrc jrcVar) {
    }

    @Override // q84
    public final void i(TLRPC.StickerSetCovered stickerSetCovered) {
    }

    @Override // q84
    public final void q(TLRPC.StickerSetCovered stickerSetCovered) {
    }

    @Override // q84
    public final void r(int i) {
    }

    @Override // q84
    public final void s(ArrayList arrayList) {
    }

    @Override // q84
    public final void y(long j) {
    }

    @Override // q84
    public final void e(Object obj, Object obj2) {
    }

    @Override // q84
    public final void c(TLRPC.StickerSet stickerSet, TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override // q84
    public final void u(View view, Object obj, String str, Object obj2, boolean z, int i, int i2) {
    }

    @Override // q84
    public final void x(View view, TLRPC.Document document, String str, Object obj, bi7 bi7Var, boolean z, int i) {
    }
}
