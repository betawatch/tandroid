// default package

import android.text.SpannableString;
import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class ij9 implements u24 {
    public final /* synthetic */ qj9 a;

    public ij9(qj9 qj9Var) {
        this.a = qj9Var;
    }

    @Override // u24
    public final boolean A() {
        return false;
    }

    @Override // u24
    public final long a() {
        return 0L;
    }

    @Override // u24
    public final boolean b() {
        return false;
    }

    @Override // u24
    public final boolean c() {
        return false;
    }

    @Override // u24
    public final int f() {
        return 0;
    }

    @Override // u24
    public final boolean h() {
        return false;
    }

    @Override // u24
    public final void j(int i) {
        vi9 focusedEditTextOrNull;
        qj9 qj9Var = this.a;
        if (i != 0 && (focusedEditTextOrNull = qj9Var.Q.getFocusedEditTextOrNull()) != null) {
            qj9Var.S0 = focusedEditTextOrNull;
            qj9Var.T0 = Math.max(0, focusedEditTextOrNull.getSelectionEnd());
        }
        boolean z = i != 0;
        qj9Var.D0 = z;
        qj9Var.b0(z);
    }

    @Override // u24
    public final boolean k() {
        return false;
    }

    @Override // u24
    public final boolean l() {
        vi9 t0 = this.a.t0();
        if (t0 == null || t0.length() == 0) {
            return false;
        }
        t0.dispatchKeyEvent(new KeyEvent(0, 67));
        return true;
    }

    @Override // u24
    public final void m(String str) {
        qj9 qj9Var = this.a;
        vi9 t0 = qj9Var.t0();
        if (t0 != null) {
            int u0 = qj9Var.u0(t0);
            try {
                CharSequence m = uw3.m(str, t0.getPaint().getFontMetricsInt(), false, null, 0);
                t0.setText(t0.getText().insert(u0, m));
                int length = u0 + m.length();
                t0.setSelection(length, length);
                if (t0 == qj9Var.S0) {
                    qj9Var.T0 = length;
                }
            } catch (Exception unused) {
            }
        }
    }

    @Override // u24
    public final float o() {
        return 0.0f;
    }

    @Override // u24
    public final void s(ArrayList arrayList) {
        this.a.presentFragment(new StickersActivity(5, arrayList));
    }

    @Override // u24
    public final void v() {
        this.a.presentFragment(new StickersActivity(0, null));
    }

    @Override // u24
    public final void w(long j, TLRPC.Document document, String str, boolean z) {
        qj9 qj9Var = this.a;
        vi9 t0 = qj9Var.t0();
        if (t0 != null) {
            int u0 = qj9Var.u0(t0);
            try {
                if (str == null) {
                    str = "😀";
                }
                SpannableString spannableString = new SpannableString(str);
                hn hnVar = document != null ? new hn(document, t0.getPaint().getFontMetricsInt()) : new hn(j, t0.getPaint().getFontMetricsInt());
                hnVar.cacheType = wm.f();
                spannableString.setSpan(hnVar, 0, spannableString.length(), 33);
                t0.setText(t0.getText().insert(u0, spannableString));
                int length = u0 + spannableString.length();
                t0.setSelection(length, length);
                if (t0 == qj9Var.S0) {
                    qj9Var.T0 = length;
                }
            } catch (Exception unused) {
            }
        }
    }

    @Override // u24
    public final boolean z() {
        return this.a.D0;
    }

    @Override // u24
    public final void n() {
    }

    @Override // u24
    public final void p() {
    }

    @Override // u24
    public final void t() {
    }

    @Override // u24
    public final void g(e9c e9cVar) {
    }

    @Override // u24
    public final void i(TLRPC.StickerSetCovered stickerSetCovered) {
    }

    @Override // u24
    public final void q(TLRPC.StickerSetCovered stickerSetCovered) {
    }

    @Override // u24
    public final void r(int i) {
    }

    @Override // u24
    public final void y(long j) {
    }

    @Override // u24
    public final void e(Object obj, Object obj2) {
    }

    @Override // u24
    public final void d(TLRPC.StickerSet stickerSet, TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override // u24
    public final void u(View view, Object obj, String str, Object obj2, boolean z, int i, int i2) {
    }

    @Override // u24
    public final void x(View view, TLRPC.Document document, String str, Object obj, o67 o67Var, boolean z, int i) {
    }
}
