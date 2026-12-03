// default package

import android.text.SpannableString;
import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class i92 implements s34 {
    public final /* synthetic */ j92 a;

    public i92(j92 j92Var) {
        this.a = j92Var;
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
    public final void j(int i) {
        ml9 focusedEditTextOrNull;
        j92 j92Var = this.a;
        if (i != 0 && (focusedEditTextOrNull = j92Var.K.getFocusedEditTextOrNull()) != null) {
            j92Var.R = focusedEditTextOrNull;
            j92Var.S = Math.max(0, focusedEditTextOrNull.getSelectionEnd());
        }
        j92Var.P = i != 0;
        j92Var.j0();
    }

    @Override // s34
    public final boolean k() {
        return false;
    }

    @Override // s34
    public final boolean l() {
        ml9 m0 = this.a.m0();
        if (m0 == null || m0.length() == 0) {
            return false;
        }
        m0.dispatchKeyEvent(new KeyEvent(0, 67));
        return true;
    }

    @Override // s34
    public final void m(String str) {
        j92 j92Var = this.a;
        ml9 m0 = j92Var.m0();
        if (m0 != null) {
            int n0 = j92Var.n0(m0);
            try {
                CharSequence m = sx3.m(str, m0.getPaint().getFontMetricsInt(), false, null, 0);
                m0.setText(m0.getText().insert(n0, m));
                int length = n0 + m.length();
                m0.setSelection(length, length);
                if (m0 == j92Var.R) {
                    j92Var.S = length;
                }
            } catch (Exception unused) {
            }
        }
    }

    @Override // s34
    public final float o() {
        return 0.0f;
    }

    @Override // s34
    public final void w(long j, TLRPC.Document document, String str, boolean z) {
        j92 j92Var = this.a;
        ml9 m0 = j92Var.m0();
        if (m0 != null) {
            int n0 = j92Var.n0(m0);
            try {
                if (str == null) {
                    str = "😀";
                }
                SpannableString spannableString = new SpannableString(str);
                om omVar = document != null ? new om(document, m0.getPaint().getFontMetricsInt()) : new om(j, m0.getPaint().getFontMetricsInt());
                omVar.cacheType = dm.f();
                spannableString.setSpan(omVar, 0, spannableString.length(), 33);
                m0.setText(m0.getText().insert(n0, spannableString));
                int length = n0 + spannableString.length();
                m0.setSelection(length, length);
                if (m0 == j92Var.R) {
                    j92Var.S = length;
                }
            } catch (Exception unused) {
            }
        }
    }

    @Override // s34
    public final boolean z() {
        return this.a.P;
    }

    @Override // s34
    public final void n() {
    }

    @Override // s34
    public final void p() {
    }

    @Override // s34
    public final void t() {
    }

    @Override // s34
    public final void v() {
    }

    @Override // s34
    public final void g(acc accVar) {
    }

    @Override // s34
    public final void i(TLRPC.StickerSetCovered stickerSetCovered) {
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
