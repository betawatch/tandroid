// default package

import android.text.SpannableString;
import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class lo9 implements b44 {
    public final /* synthetic */ so9 a;

    public lo9(so9 so9Var) {
        this.a = so9Var;
    }

    @Override // b44
    public final boolean A() {
        return false;
    }

    @Override // b44
    public final long a() {
        return 0L;
    }

    @Override // b44
    public final boolean b() {
        return false;
    }

    @Override // b44
    public final boolean c() {
        return false;
    }

    @Override // b44
    public final int f() {
        return 0;
    }

    @Override // b44
    public final boolean h() {
        return false;
    }

    @Override // b44
    public final void j(int i) {
        yn9 focusedEditTextOrNull;
        so9 so9Var = this.a;
        if (i != 0 && (focusedEditTextOrNull = so9Var.Q.getFocusedEditTextOrNull()) != null) {
            so9Var.S0 = focusedEditTextOrNull;
            so9Var.T0 = Math.max(0, focusedEditTextOrNull.getSelectionEnd());
        }
        boolean z = i != 0;
        so9Var.D0 = z;
        so9Var.b0(z);
    }

    @Override // b44
    public final boolean k() {
        return false;
    }

    @Override // b44
    public final boolean l() {
        yn9 t0 = this.a.t0();
        if (t0 == null || t0.length() == 0) {
            return false;
        }
        t0.dispatchKeyEvent(new KeyEvent(0, 67));
        return true;
    }

    @Override // b44
    public final void m(String str) {
        so9 so9Var = this.a;
        yn9 t0 = so9Var.t0();
        if (t0 != null) {
            int u0 = so9Var.u0(t0);
            try {
                CharSequence m = dy3.m(str, t0.getPaint().getFontMetricsInt(), false, null, 0);
                t0.setText(t0.getText().insert(u0, m));
                int length = u0 + m.length();
                t0.setSelection(length, length);
                if (t0 == so9Var.S0) {
                    so9Var.T0 = length;
                }
            } catch (Exception unused) {
            }
        }
    }

    @Override // b44
    public final float o() {
        return 0.0f;
    }

    @Override // b44
    public final void s(ArrayList arrayList) {
        this.a.presentFragment(new StickersActivity(5, arrayList));
    }

    @Override // b44
    public final void v() {
        this.a.presentFragment(new StickersActivity(0, null));
    }

    @Override // b44
    public final void w(long j, TLRPC.Document document, String str, boolean z) {
        so9 so9Var = this.a;
        yn9 t0 = so9Var.t0();
        if (t0 != null) {
            int u0 = so9Var.u0(t0);
            try {
                if (str == null) {
                    str = "😀";
                }
                SpannableString spannableString = new SpannableString(str);
                bn bnVar = document != null ? new bn(document, t0.getPaint().getFontMetricsInt()) : new bn(j, t0.getPaint().getFontMetricsInt());
                bnVar.cacheType = qm.f();
                spannableString.setSpan(bnVar, 0, spannableString.length(), 33);
                t0.setText(t0.getText().insert(u0, spannableString));
                int length = u0 + spannableString.length();
                t0.setSelection(length, length);
                if (t0 == so9Var.S0) {
                    so9Var.T0 = length;
                }
            } catch (Exception unused) {
            }
        }
    }

    @Override // b44
    public final boolean z() {
        return this.a.D0;
    }

    @Override // b44
    public final void n() {
    }

    @Override // b44
    public final void p() {
    }

    @Override // b44
    public final void t() {
    }

    @Override // b44
    public final void g(pec pecVar) {
    }

    @Override // b44
    public final void i(TLRPC.StickerSetCovered stickerSetCovered) {
    }

    @Override // b44
    public final void q(TLRPC.StickerSetCovered stickerSetCovered) {
    }

    @Override // b44
    public final void r(int i) {
    }

    @Override // b44
    public final void y(long j) {
    }

    @Override // b44
    public final void e(Object obj, Object obj2) {
    }

    @Override // b44
    public final void d(TLRPC.StickerSet stickerSet, TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override // b44
    public final void u(View view, Object obj, String str, Object obj2, boolean z, int i, int i2) {
    }

    @Override // b44
    public final void x(View view, TLRPC.Document document, String str, Object obj, la7 la7Var, boolean z, int i) {
    }
}
