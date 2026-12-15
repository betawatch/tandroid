// default package

import android.text.SpannableString;
import android.text.Spanned;
import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class h58 implements n44 {
    public final /* synthetic */ o58 a;

    public h58(o58 o58Var) {
        this.a = o58Var;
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
    public final boolean k() {
        return false;
    }

    @Override // n44
    public final boolean l() {
        kx3 editText = ((pvb) this.a.k0).getEditText();
        if (editText == null || editText.length() == 0) {
            return false;
        }
        editText.dispatchKeyEvent(new KeyEvent(0, 67));
        return true;
    }

    @Override // n44
    public final void m(String str) {
        pvb pvbVar;
        kx3 editText;
        ly3[] ly3VarArr;
        e74 e74Var = this.a.k0;
        if (!(e74Var instanceof pvb) || (editText = (pvbVar = (pvb) e74Var).getEditText()) == null) {
            return;
        }
        int selectionEnd = editText.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            CharSequence m = oy3.m(str, pvbVar.getFontMetricsInt(), false, null, 0);
            if ((m instanceof Spanned) && (ly3VarArr = (ly3[]) ((Spanned) m).getSpans(0, m.length(), ly3.class)) != null) {
                for (ly3 ly3Var : ly3VarArr) {
                    ly3Var.b = 0.85f;
                }
            }
            editText.setText(editText.getText().insert(selectionEnd, m));
            int length = selectionEnd + m.length();
            editText.setSelection(length, length);
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // n44
    public final void n() {
        o58 o58Var = this.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, o58Var.h1, o58Var.getContext());
        String M0 = fi6.M0(2131752027, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = fi6.M0(2131752028, null);
        alertDialog$Builder.j(fi6.M0(2131752058, null), new rs6(this, (byte) 27));
        alertDialog$Builder.g(fi6.M0(2131752564, null), null);
        alertDialog$Builder.o();
    }

    @Override // n44
    public final float o() {
        return 0.0f;
    }

    @Override // n44
    public final void w(long j, TLRPC.Document document, String str, boolean z) {
        bn bnVar;
        kx3 editText = ((pvb) this.a.k0).getEditText();
        if (editText == null) {
            return;
        }
        int selectionEnd = editText.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            SpannableString spannableString = new SpannableString(str);
            if (document != null) {
                bnVar = new bn(document.id, 1.0f, editText.getPaint().getFontMetricsInt());
                bnVar.document = document;
            } else {
                bnVar = new bn(j, 1.0f, editText.getPaint().getFontMetricsInt());
            }
            spannableString.setSpan(bnVar, 0, spannableString.length(), 33);
            editText.setText(editText.getText().insert(selectionEnd, spannableString));
            int length = selectionEnd + spannableString.length();
            editText.setSelection(length, length);
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // n44
    public final boolean z() {
        return false;
    }

    @Override // n44
    public final void g(dgc dgcVar) {
    }

    @Override // n44
    public final void i(TLRPC.StickerSetCovered stickerSetCovered) {
    }

    @Override // n44
    public final void j(int i) {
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
