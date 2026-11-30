// default package

import android.text.SpannableString;
import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class gk9 implements b24 {
    public final /* synthetic */ nk9 a;

    public gk9(nk9 nk9Var) {
        this.a = nk9Var;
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
        nk9 nk9Var = this.a;
        if (i != 0 && (focusedEditTextOrNull = nk9Var.Q.getFocusedEditTextOrNull()) != null) {
            nk9Var.S0 = focusedEditTextOrNull;
            nk9Var.T0 = Math.max(0, focusedEditTextOrNull.getSelectionEnd());
        }
        boolean z = i != 0;
        nk9Var.D0 = z;
        nk9Var.a0(z);
    }

    @Override // b24
    public final boolean k() {
        return false;
    }

    @Override // b24
    public final boolean l() {
        tj9 s0 = this.a.s0();
        if (s0 == null || s0.length() == 0) {
            return false;
        }
        s0.dispatchKeyEvent(new KeyEvent(0, 67));
        return true;
    }

    @Override // b24
    public final void m(String str) {
        nk9 nk9Var = this.a;
        tj9 s0 = nk9Var.s0();
        if (s0 != null) {
            int t0 = nk9Var.t0(s0);
            try {
                CharSequence m = bw3.m(str, s0.getPaint().getFontMetricsInt(), false, null, 0);
                s0.setText(s0.getText().insert(t0, m));
                int length = t0 + m.length();
                s0.setSelection(length, length);
                if (s0 == nk9Var.S0) {
                    nk9Var.T0 = length;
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
    public final void s(ArrayList arrayList) {
        this.a.presentFragment(new StickersActivity(5, arrayList));
    }

    @Override // b24
    public final void v() {
        this.a.presentFragment(new StickersActivity(0, null));
    }

    @Override // b24
    public final void w(long j, TLRPC.Document document, String str, boolean z) {
        nk9 nk9Var = this.a;
        tj9 s0 = nk9Var.s0();
        if (s0 != null) {
            int t0 = nk9Var.t0(s0);
            try {
                if (str == null) {
                    str = "😀";
                }
                SpannableString spannableString = new SpannableString(str);
                hm hmVar = document != null ? new hm(document, s0.getPaint().getFontMetricsInt()) : new hm(j, s0.getPaint().getFontMetricsInt());
                hmVar.cacheType = wl.f();
                spannableString.setSpan(hmVar, 0, spannableString.length(), 33);
                s0.setText(s0.getText().insert(t0, spannableString));
                int length = t0 + spannableString.length();
                s0.setSelection(length, length);
                if (s0 == nk9Var.S0) {
                    nk9Var.T0 = length;
                }
            } catch (Exception unused) {
            }
        }
    }

    @Override // b24
    public final boolean z() {
        return this.a.D0;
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
