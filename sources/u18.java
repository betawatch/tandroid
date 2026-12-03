// default package

import android.text.SpannableString;
import android.text.Spanned;
import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class u18 implements s34 {
    public final /* synthetic */ b28 a;

    public u18(b28 b28Var) {
        this.a = b28Var;
    }

    @Override // s34
    public final boolean A() {
        return false;
    }

    @Override // s34
    public final long a() {
        return 0L;
    }

    @Override // s34
    public final boolean b() {
        return false;
    }

    @Override // s34
    public final boolean c() {
        return false;
    }

    @Override // s34
    public final int f() {
        return 0;
    }

    @Override // s34
    public final boolean h() {
        return false;
    }

    @Override // s34
    public final boolean k() {
        return false;
    }

    @Override // s34
    public final boolean l() {
        ow3 editText = ((prb) this.a.D0).getEditText();
        if (editText == null || editText.length() == 0) {
            return false;
        }
        editText.dispatchKeyEvent(new KeyEvent(0, 67));
        return true;
    }

    @Override // s34
    public final void m(String str) {
        prb prbVar;
        ow3 editText;
        px3[] px3VarArr;
        j64 j64Var = this.a.D0;
        if (!(j64Var instanceof prb) || (editText = (prbVar = (prb) j64Var).getEditText()) == null) {
            return;
        }
        int selectionEnd = editText.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            CharSequence m = sx3.m(str, prbVar.getFontMetricsInt(), false, null, 0);
            if ((m instanceof Spanned) && (px3VarArr = (px3[]) ((Spanned) m).getSpans(0, m.length(), px3.class)) != null) {
                for (px3 px3Var : px3VarArr) {
                    px3Var.b = 0.85f;
                }
            }
            editText.setText(editText.getText().insert(selectionEnd, m));
            int length = selectionEnd + m.length();
            editText.setSelection(length, length);
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    @Override // s34
    public final void n() {
        b28 b28Var = this.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, b28Var.A1, b28Var.getContext());
        String M0 = of6.M0(2131752025, null);
        pd pdVar = alertDialog$Builder.a;
        pdVar.S = M0;
        pdVar.U = of6.M0(2131752026, null);
        alertDialog$Builder.j(of6.M0(2131752056, null), new zp6(this, (byte) 27));
        alertDialog$Builder.g(of6.M0(2131752562, null), null);
        alertDialog$Builder.o();
    }

    @Override // s34
    public final float o() {
        return 0.0f;
    }

    @Override // s34
    public final void w(long j, TLRPC.Document document, String str, boolean z) {
        om omVar;
        ow3 editText = ((prb) this.a.D0).getEditText();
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
                omVar = new om(document.id, 1.0f, editText.getPaint().getFontMetricsInt());
                omVar.document = document;
            } else {
                omVar = new om(j, 1.0f, editText.getPaint().getFontMetricsInt());
            }
            spannableString.setSpan(omVar, 0, spannableString.length(), 33);
            editText.setText(editText.getText().insert(selectionEnd, spannableString));
            int length = selectionEnd + spannableString.length();
            editText.setSelection(length, length);
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    @Override // s34
    public final boolean z() {
        return false;
    }

    @Override // s34
    public final void g(acc accVar) {
    }

    @Override // s34
    public final void i(TLRPC.StickerSetCovered stickerSetCovered) {
    }

    @Override // s34
    public final void j(int i) {
    }

    @Override // s34
    public final void p() {
    }

    @Override // s34
    public final void q(TLRPC.StickerSetCovered stickerSetCovered) {
    }

    @Override // s34
    public final void r(int i) {
    }

    @Override // s34
    public final void s(ArrayList arrayList) {
    }

    @Override // s34
    public final void t() {
    }

    @Override // s34
    public final void v() {
    }

    @Override // s34
    public final void y(long j) {
    }

    @Override // s34
    public final void e(Object obj, Object obj2) {
    }

    @Override // s34
    public final void d(TLRPC.StickerSet stickerSet, TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override // s34
    public final void u(View view, Object obj, String str, Object obj2, boolean z, int i, int i2) {
    }

    @Override // s34
    public final void x(View view, TLRPC.Document document, String str, Object obj, o87 o87Var, boolean z, int i) {
    }
}
