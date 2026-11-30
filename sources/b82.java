// default package

import android.text.SpannableString;
import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class b82 implements b24 {
    public final /* synthetic */ c82 a;

    public b82(c82 c82Var) {
        this.a = c82Var;
    }

    @Override // b24
    public final boolean A() {
        return false;
    }

    @Override // b24
    public final long a() {
        return 0L;
    }

    @Override // b24
    public final boolean b() {
        return false;
    }

    @Override // b24
    public final boolean c() {
        return false;
    }

    @Override // b24
    public final int f() {
        return 0;
    }

    @Override // b24
    public final boolean h() {
        return false;
    }

    @Override // b24
    public final void j(int i) {
        tj9 focusedEditTextOrNull;
        c82 c82Var = this.a;
        if (i != 0 && (focusedEditTextOrNull = c82Var.r.getFocusedEditTextOrNull()) != null) {
            c82Var.G = focusedEditTextOrNull;
            c82Var.H = Math.max(0, focusedEditTextOrNull.getSelectionEnd());
        }
        c82Var.E = i != 0;
        c82Var.R();
    }

    @Override // b24
    public final boolean k() {
        return false;
    }

    @Override // b24
    public final boolean l() {
        tj9 U = this.a.U();
        if (U == null || U.length() == 0) {
            return false;
        }
        U.dispatchKeyEvent(new KeyEvent(0, 67));
        return true;
    }

    @Override // b24
    public final void m(String str) {
        c82 c82Var = this.a;
        tj9 U = c82Var.U();
        if (U != null) {
            int V = c82Var.V(U);
            try {
                CharSequence m = bw3.m(str, U.getPaint().getFontMetricsInt(), false, null, 0);
                U.setText(U.getText().insert(V, m));
                int length = V + m.length();
                U.setSelection(length, length);
                if (U == c82Var.G) {
                    c82Var.H = length;
                }
            } catch (Exception unused) {
            }
        }
    }

    @Override // b24
    public final float o() {
        return 0.0f;
    }

    @Override // b24
    public final void w(long j, TLRPC.Document document, String str, boolean z) {
        c82 c82Var = this.a;
        tj9 U = c82Var.U();
        if (U != null) {
            int V = c82Var.V(U);
            try {
                if (str == null) {
                    str = "😀";
                }
                SpannableString spannableString = new SpannableString(str);
                hm hmVar = document != null ? new hm(document, U.getPaint().getFontMetricsInt()) : new hm(j, U.getPaint().getFontMetricsInt());
                hmVar.cacheType = wl.f();
                spannableString.setSpan(hmVar, 0, spannableString.length(), 33);
                U.setText(U.getText().insert(V, spannableString));
                int length = V + spannableString.length();
                U.setSelection(length, length);
                if (U == c82Var.G) {
                    c82Var.H = length;
                }
            } catch (Exception unused) {
            }
        }
    }

    @Override // b24
    public final boolean z() {
        return this.a.E;
    }

    @Override // b24
    public final void n() {
    }

    @Override // b24
    public final void p() {
    }

    @Override // b24
    public final void t() {
    }

    @Override // b24
    public final void v() {
    }

    @Override // b24
    public final void g(aac aacVar) {
    }

    @Override // b24
    public final void i(TLRPC.StickerSetCovered stickerSetCovered) {
    }

    @Override // b24
    public final void q(TLRPC.StickerSetCovered stickerSetCovered) {
    }

    @Override // b24
    public final void r(int i) {
    }

    @Override // b24
    public final void s(ArrayList arrayList) {
    }

    @Override // b24
    public final void y(long j) {
    }

    @Override // b24
    public final void e(Object obj, Object obj2) {
    }

    @Override // b24
    public final void d(TLRPC.StickerSet stickerSet, TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override // b24
    public final void u(View view, Object obj, String str, Object obj2, boolean z, int i, int i2) {
    }

    @Override // b24
    public final void x(View view, TLRPC.Document document, String str, Object obj, w67 w67Var, boolean z, int i) {
    }
}
