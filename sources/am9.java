// default package

import android.text.SpannableString;
import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final class am9 implements t34 {
    public final /* synthetic */ hm9 a;

    public am9(hm9 hm9Var) {
        this.a = hm9Var;
    }

    @Override // t34
    public final boolean A() {
        return false;
    }

    @Override // t34
    public final long a() {
        return 0L;
    }

    @Override // t34
    public final boolean b() {
        return false;
    }

    @Override // t34
    public final boolean c() {
        return false;
    }

    @Override // t34
    public final int f() {
        return 0;
    }

    @Override // t34
    public final boolean h() {
        return false;
    }

    @Override // t34
    public final void j(int i) {
        nl9 focusedEditTextOrNull;
        hm9 hm9Var = this.a;
        if (i != 0 && (focusedEditTextOrNull = hm9Var.Q.getFocusedEditTextOrNull()) != null) {
            hm9Var.S0 = focusedEditTextOrNull;
            hm9Var.T0 = Math.max(0, focusedEditTextOrNull.getSelectionEnd());
        }
        boolean z = i != 0;
        hm9Var.D0 = z;
        hm9Var.b0(z);
    }

    @Override // t34
    public final boolean k() {
        return false;
    }

    @Override // t34
    public final boolean l() {
        nl9 t0 = this.a.t0();
        if (t0 == null || t0.length() == 0) {
            return false;
        }
        t0.dispatchKeyEvent(new KeyEvent(0, 67));
        return true;
    }

    @Override // t34
    public final void m(String str) {
        hm9 hm9Var = this.a;
        nl9 t0 = hm9Var.t0();
        if (t0 != null) {
            int u0 = hm9Var.u0(t0);
            try {
                CharSequence m = tx3.m(str, t0.getPaint().getFontMetricsInt(), false, null, 0);
                t0.setText(t0.getText().insert(u0, m));
                int length = u0 + m.length();
                t0.setSelection(length, length);
                if (t0 == hm9Var.S0) {
                    hm9Var.T0 = length;
                }
            } catch (Exception unused) {
            }
        }
    }

    @Override // t34
    public final float o() {
        return 0.0f;
    }

    @Override // t34
    public final void s(ArrayList arrayList) {
        this.a.presentFragment(new StickersActivity(5, arrayList));
    }

    @Override // t34
    public final void v() {
        this.a.presentFragment(new StickersActivity(0, null));
    }

    @Override // t34
    public final void w(long j, TLRPC.Document document, String str, boolean z) {
        hm9 hm9Var = this.a;
        nl9 t0 = hm9Var.t0();
        if (t0 != null) {
            int u0 = hm9Var.u0(t0);
            try {
                if (str == null) {
                    str = "😀";
                }
                SpannableString spannableString = new SpannableString(str);
                pm pmVar = document != null ? new pm(document, t0.getPaint().getFontMetricsInt()) : new pm(j, t0.getPaint().getFontMetricsInt());
                pmVar.cacheType = em.f();
                spannableString.setSpan(pmVar, 0, spannableString.length(), 33);
                t0.setText(t0.getText().insert(u0, spannableString));
                int length = u0 + spannableString.length();
                t0.setSelection(length, length);
                if (t0 == hm9Var.S0) {
                    hm9Var.T0 = length;
                }
            } catch (Exception unused) {
            }
        }
    }

    @Override // t34
    public final boolean z() {
        return this.a.D0;
    }

    @Override // t34
    public final void n() {
    }

    @Override // t34
    public final void p() {
    }

    @Override // t34
    public final void t() {
    }

    @Override // t34
    public final void g(bcc bccVar) {
    }

    @Override // t34
    public final void i(TLRPC.StickerSetCovered stickerSetCovered) {
    }

    @Override // t34
    public final void q(TLRPC.StickerSetCovered stickerSetCovered) {
    }

    @Override // t34
    public final void r(int i) {
    }

    @Override // t34
    public final void y(long j) {
    }

    @Override // t34
    public final void e(Object obj, Object obj2) {
    }

    @Override // t34
    public final void d(TLRPC.StickerSet stickerSet, TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override // t34
    public final void u(View view, Object obj, String str, Object obj2, boolean z, int i, int i2) {
    }

    @Override // t34
    public final void x(View view, TLRPC.Document document, String str, Object obj, q87 q87Var, boolean z, int i) {
    }
}
