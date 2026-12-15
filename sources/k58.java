// default package

import android.text.SpannableString;
import android.text.Spanned;
import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class k58 implements p44 {
    public final /* synthetic */ r58 a;

    public k58(r58 r58Var) {
        this.a = r58Var;
    }

    @Override // p44
    public final boolean A() {
        return false;
    }

    @Override // p44
    public final long a() {
        return 0L;
    }

    @Override // p44
    public final boolean b() {
        return false;
    }

    @Override // p44
    public final boolean c() {
        return false;
    }

    @Override // p44
    public final int f() {
        return 0;
    }

    @Override // p44
    public final boolean h() {
        return false;
    }

    @Override // p44
    public final boolean k() {
        return false;
    }

    @Override // p44
    public final boolean l() {
        mx3 editText = ((wvb) this.a.k0).getEditText();
        if (editText == null || editText.length() == 0) {
            return false;
        }
        editText.dispatchKeyEvent(new KeyEvent(0, 67));
        return true;
    }

    @Override // p44
    public final void m(String str) {
        wvb wvbVar;
        mx3 editText;
        ny3[] ny3VarArr;
        g74 g74Var = this.a.k0;
        if (!(g74Var instanceof wvb) || (editText = (wvbVar = (wvb) g74Var).getEditText()) == null) {
            return;
        }
        int selectionEnd = editText.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            CharSequence m = qy3.m(str, wvbVar.getFontMetricsInt(), false, null, 0);
            if ((m instanceof Spanned) && (ny3VarArr = (ny3[]) ((Spanned) m).getSpans(0, m.length(), ny3.class)) != null) {
                for (ny3 ny3Var : ny3VarArr) {
                    ny3Var.b = 0.85f;
                }
            }
            editText.setText(editText.getText().insert(selectionEnd, m));
            int length = selectionEnd + m.length();
            editText.setSelection(length, length);
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }

    @Override // p44
    public final void n() {
        r58 r58Var = this.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, r58Var.h1, r58Var.getContext());
        String M0 = hi6.M0(2131752027, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = hi6.M0(2131752028, null);
        alertDialog$Builder.j(hi6.M0(2131752058, null), new ts6(this, (byte) 27));
        alertDialog$Builder.g(hi6.M0(2131752564, null), null);
        alertDialog$Builder.o();
    }

    @Override // p44
    public final float o() {
        return 0.0f;
    }

    @Override // p44
    public final void w(long j, TLRPC.Document document, String str, boolean z) {
        bn bnVar;
        mx3 editText = ((wvb) this.a.k0).getEditText();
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
            bg4.g(e, true);
        }
    }

    @Override // p44
    public final boolean z() {
        return false;
    }

    @Override // p44
    public final void g(kgc kgcVar) {
    }

    @Override // p44
    public final void i(TLRPC.StickerSetCovered stickerSetCovered) {
    }

    @Override // p44
    public final void j(int i) {
    }

    @Override // p44
    public final void p() {
    }

    @Override // p44
    public final void q(TLRPC.StickerSetCovered stickerSetCovered) {
    }

    @Override // p44
    public final void r(int i) {
    }

    @Override // p44
    public final void s(ArrayList arrayList) {
    }

    @Override // p44
    public final void t() {
    }

    @Override // p44
    public final void v() {
    }

    @Override // p44
    public final void y(long j) {
    }

    @Override // p44
    public final void e(Object obj, Object obj2) {
    }

    @Override // p44
    public final void d(TLRPC.StickerSet stickerSet, TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override // p44
    public final void u(View view, Object obj, String str, Object obj2, boolean z, int i, int i2) {
    }

    @Override // p44
    public final void x(View view, TLRPC.Document document, String str, Object obj, wa7 wa7Var, boolean z, int i) {
    }
}
