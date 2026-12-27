// default package

import android.text.SpannableString;
import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class hb2 implements k84 {
    public final /* synthetic */ ib2 a;

    public hb2(ib2 ib2Var) {
        this.a = ib2Var;
    }

    @Override // k84
    public final boolean A() {
        return false;
    }

    @Override // k84
    public final long a() {
        return 0L;
    }

    @Override // k84
    public final boolean b() {
        return false;
    }

    @Override // k84
    public final boolean d() {
        return false;
    }

    @Override // k84
    public final int f() {
        return 0;
    }

    @Override // k84
    public final boolean h() {
        return false;
    }

    @Override // k84
    public final void j(int i) {
        ix9 focusedEditTextOrNull;
        ib2 ib2Var = this.a;
        if (i != 0 && (focusedEditTextOrNull = ib2Var.N.getFocusedEditTextOrNull()) != null) {
            ib2Var.U = focusedEditTextOrNull;
            ib2Var.V = Math.max(0, focusedEditTextOrNull.getSelectionEnd());
        }
        ib2Var.S = i != 0;
        ib2Var.k0();
    }

    @Override // k84
    public final boolean k() {
        return false;
    }

    @Override // k84
    public final boolean l() {
        ix9 n0 = this.a.n0();
        if (n0 == null || n0.length() == 0) {
            return false;
        }
        n0.dispatchKeyEvent(new KeyEvent(0, 67));
        return true;
    }

    @Override // k84
    public final void m(String str) {
        ib2 ib2Var = this.a;
        ix9 n0 = ib2Var.n0();
        if (n0 != null) {
            int o0 = ib2Var.o0(n0);
            try {
                CharSequence m = p24.m(str, n0.getPaint().getFontMetricsInt(), false, null, 0);
                n0.setText(n0.getText().insert(o0, m));
                int length = o0 + m.length();
                n0.setSelection(length, length);
                if (n0 == ib2Var.U) {
                    ib2Var.V = length;
                }
            } catch (Exception unused) {
            }
        }
    }

    @Override // k84
    public final float o() {
        return 0.0f;
    }

    @Override // k84
    public final void w(long j, TLRPC.Document document, String str, boolean z) {
        ib2 ib2Var = this.a;
        ix9 n0 = ib2Var.n0();
        if (n0 != null) {
            int o0 = ib2Var.o0(n0);
            try {
                if (str == null) {
                    str = "😀";
                }
                SpannableString spannableString = new SpannableString(str);
                ao aoVar = document != null ? new ao(document, n0.getPaint().getFontMetricsInt()) : new ao(j, n0.getPaint().getFontMetricsInt());
                aoVar.cacheType = pn.f();
                spannableString.setSpan(aoVar, 0, spannableString.length(), 33);
                n0.setText(n0.getText().insert(o0, spannableString));
                int length = o0 + spannableString.length();
                n0.setSelection(length, length);
                if (n0 == ib2Var.U) {
                    ib2Var.V = length;
                }
            } catch (Exception unused) {
            }
        }
    }

    @Override // k84
    public final boolean z() {
        return this.a.S;
    }

    @Override // k84
    public final void n() {
    }

    @Override // k84
    public final void p() {
    }

    @Override // k84
    public final void t() {
    }

    @Override // k84
    public final void v() {
    }

    @Override // k84
    public final void g(nae naeVar) {
    }

    @Override // k84
    public final void i(TLRPC.StickerSetCovered stickerSetCovered) {
    }

    @Override // k84
    public final void q(TLRPC.StickerSetCovered stickerSetCovered) {
    }

    @Override // k84
    public final void r(int i) {
    }

    @Override // k84
    public final void s(ArrayList arrayList) {
    }

    @Override // k84
    public final void y(long j) {
    }

    @Override // k84
    public final void e(Object obj, Object obj2) {
    }

    @Override // k84
    public final void c(TLRPC.StickerSet stickerSet, TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override // k84
    public final void u(View view, Object obj, String str, Object obj2, boolean z, int i, int i2) {
    }

    @Override // k84
    public final void x(View view, TLRPC.Document document, String str, Object obj, rh7 rh7Var, boolean z, int i) {
    }
}
