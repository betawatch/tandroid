// default package

import android.text.SpannableString;
import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final class kl9 implements x24 {
    public final /* synthetic */ rl9 a;

    public kl9(rl9 rl9Var) {
        this.a = rl9Var;
    }

    @Override // x24
    public final boolean A() {
        return false;
    }

    @Override // x24
    public final long a() {
        return 0L;
    }

    @Override // x24
    public final boolean b() {
        return false;
    }

    @Override // x24
    public final boolean c() {
        return false;
    }

    @Override // x24
    public final int f() {
        return 0;
    }

    @Override // x24
    public final boolean h() {
        return false;
    }

    @Override // x24
    public final void j(int i) {
        xk9 focusedEditTextOrNull;
        rl9 rl9Var = this.a;
        if (i != 0 && (focusedEditTextOrNull = rl9Var.Q.getFocusedEditTextOrNull()) != null) {
            rl9Var.S0 = focusedEditTextOrNull;
            rl9Var.T0 = Math.max(0, focusedEditTextOrNull.getSelectionEnd());
        }
        boolean z = i != 0;
        rl9Var.D0 = z;
        rl9Var.b0(z);
    }

    @Override // x24
    public final boolean k() {
        return false;
    }

    @Override // x24
    public final boolean l() {
        xk9 t0 = this.a.t0();
        if (t0 == null || t0.length() == 0) {
            return false;
        }
        t0.dispatchKeyEvent(new KeyEvent(0, 67));
        return true;
    }

    @Override // x24
    public final void m(String str) {
        rl9 rl9Var = this.a;
        xk9 t0 = rl9Var.t0();
        if (t0 != null) {
            int u0 = rl9Var.u0(t0);
            try {
                CharSequence m = yw3.m(str, t0.getPaint().getFontMetricsInt(), false, null, 0);
                t0.setText(t0.getText().insert(u0, m));
                int length = u0 + m.length();
                t0.setSelection(length, length);
                if (t0 == rl9Var.S0) {
                    rl9Var.T0 = length;
                }
            } catch (Exception unused) {
            }
        }
    }

    @Override // x24
    public final float o() {
        return 0.0f;
    }

    @Override // x24
    public final void s(ArrayList arrayList) {
        this.a.presentFragment(new StickersActivity(5, arrayList));
    }

    @Override // x24
    public final void v() {
        this.a.presentFragment(new StickersActivity(0, null));
    }

    @Override // x24
    public final void w(long j, TLRPC.Document document, String str, boolean z) {
        rl9 rl9Var = this.a;
        xk9 t0 = rl9Var.t0();
        if (t0 != null) {
            int u0 = rl9Var.u0(t0);
            try {
                if (str == null) {
                    str = "😀";
                }
                SpannableString spannableString = new SpannableString(str);
                gm gmVar = document != null ? new gm(document, t0.getPaint().getFontMetricsInt()) : new gm(j, t0.getPaint().getFontMetricsInt());
                gmVar.cacheType = vl.f();
                spannableString.setSpan(gmVar, 0, spannableString.length(), 33);
                t0.setText(t0.getText().insert(u0, spannableString));
                int length = u0 + spannableString.length();
                t0.setSelection(length, length);
                if (t0 == rl9Var.S0) {
                    rl9Var.T0 = length;
                }
            } catch (Exception unused) {
            }
        }
    }

    @Override // x24
    public final boolean z() {
        return this.a.D0;
    }

    @Override // x24
    public final void n() {
    }

    @Override // x24
    public final void p() {
    }

    @Override // x24
    public final void t() {
    }

    @Override // x24
    public final void g(ibc ibcVar) {
    }

    @Override // x24
    public final void i(TLRPC.StickerSetCovered stickerSetCovered) {
    }

    @Override // x24
    public final void q(TLRPC.StickerSetCovered stickerSetCovered) {
    }

    @Override // x24
    public final void r(int i) {
    }

    @Override // x24
    public final void y(long j) {
    }

    @Override // x24
    public final void e(Object obj, Object obj2) {
    }

    @Override // x24
    public final void d(TLRPC.StickerSet stickerSet, TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override // x24
    public final void u(View view, Object obj, String str, Object obj2, boolean z, int i, int i2) {
    }

    @Override // x24
    public final void x(View view, TLRPC.Document document, String str, Object obj, v77 v77Var, boolean z, int i) {
    }
}
