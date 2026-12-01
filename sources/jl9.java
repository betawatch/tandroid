// default package

import android.text.SpannableString;
import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class jl9 implements y24 {
    public final /* synthetic */ ql9 a;

    public jl9(ql9 ql9Var) {
        this.a = ql9Var;
    }

    @Override // y24
    public final boolean A() {
        return false;
    }

    @Override // y24
    public final long a() {
        return 0L;
    }

    @Override // y24
    public final boolean b() {
        return false;
    }

    @Override // y24
    public final boolean c() {
        return false;
    }

    @Override // y24
    public final int f() {
        return 0;
    }

    @Override // y24
    public final boolean h() {
        return false;
    }

    @Override // y24
    public final void j(int i) {
        wk9 focusedEditTextOrNull;
        ql9 ql9Var = this.a;
        if (i != 0 && (focusedEditTextOrNull = ql9Var.Q.getFocusedEditTextOrNull()) != null) {
            ql9Var.S0 = focusedEditTextOrNull;
            ql9Var.T0 = Math.max(0, focusedEditTextOrNull.getSelectionEnd());
        }
        boolean z = i != 0;
        ql9Var.D0 = z;
        ql9Var.a0(z);
    }

    @Override // y24
    public final boolean k() {
        return false;
    }

    @Override // y24
    public final boolean l() {
        wk9 s0 = this.a.s0();
        if (s0 == null || s0.length() == 0) {
            return false;
        }
        s0.dispatchKeyEvent(new KeyEvent(0, 67));
        return true;
    }

    @Override // y24
    public final void m(String str) {
        ql9 ql9Var = this.a;
        wk9 s0 = ql9Var.s0();
        if (s0 != null) {
            int t0 = ql9Var.t0(s0);
            try {
                CharSequence m = zw3.m(str, s0.getPaint().getFontMetricsInt(), false, null, 0);
                s0.setText(s0.getText().insert(t0, m));
                int length = t0 + m.length();
                s0.setSelection(length, length);
                if (s0 == ql9Var.S0) {
                    ql9Var.T0 = length;
                }
            } catch (Exception unused) {
            }
        }
    }

    @Override // y24
    public final float o() {
        return 0.0f;
    }

    @Override // y24
    public final void s(ArrayList arrayList) {
        this.a.presentFragment(new StickersActivity(5, arrayList));
    }

    @Override // y24
    public final void v() {
        this.a.presentFragment(new StickersActivity(0, null));
    }

    @Override // y24
    public final void w(long j, TLRPC.Document document, String str, boolean z) {
        ql9 ql9Var = this.a;
        wk9 s0 = ql9Var.s0();
        if (s0 != null) {
            int t0 = ql9Var.t0(s0);
            try {
                if (str == null) {
                    str = "😀";
                }
                SpannableString spannableString = new SpannableString(str);
                gm gmVar = document != null ? new gm(document, s0.getPaint().getFontMetricsInt()) : new gm(j, s0.getPaint().getFontMetricsInt());
                gmVar.cacheType = vl.f();
                spannableString.setSpan(gmVar, 0, spannableString.length(), 33);
                s0.setText(s0.getText().insert(t0, spannableString));
                int length = t0 + spannableString.length();
                s0.setSelection(length, length);
                if (s0 == ql9Var.S0) {
                    ql9Var.T0 = length;
                }
            } catch (Exception unused) {
            }
        }
    }

    @Override // y24
    public final boolean z() {
        return this.a.D0;
    }

    @Override // y24
    public final void n() {
    }

    @Override // y24
    public final void p() {
    }

    @Override // y24
    public final void t() {
    }

    @Override // y24
    public final void g(fbc fbcVar) {
    }

    @Override // y24
    public final void i(TLRPC.StickerSetCovered stickerSetCovered) {
    }

    @Override // y24
    public final void q(TLRPC.StickerSetCovered stickerSetCovered) {
    }

    @Override // y24
    public final void r(int i) {
    }

    @Override // y24
    public final void y(long j) {
    }

    @Override // y24
    public final void e(Object obj, Object obj2) {
    }

    @Override // y24
    public final void d(TLRPC.StickerSet stickerSet, TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override // y24
    public final void u(View view, Object obj, String str, Object obj2, boolean z, int i, int i2) {
    }

    @Override // y24
    public final void x(View view, TLRPC.Document document, String str, Object obj, w77 w77Var, boolean z, int i) {
    }
}
