// default package

import android.text.SpannableString;
import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class lr9 implements o44 {
    public final /* synthetic */ sr9 a;

    public lr9(sr9 sr9Var) {
        this.a = sr9Var;
    }

    @Override // o44
    public final boolean A() {
        return false;
    }

    @Override // o44
    public final long a() {
        return 0L;
    }

    @Override // o44
    public final boolean b() {
        return false;
    }

    @Override // o44
    public final boolean c() {
        return false;
    }

    @Override // o44
    public final int f() {
        return 0;
    }

    @Override // o44
    public final boolean h() {
        return false;
    }

    @Override // o44
    public final void j(int i) {
        wq9 focusedEditTextOrNull;
        sr9 sr9Var = this.a;
        if (i != 0 && (focusedEditTextOrNull = sr9Var.Q.getFocusedEditTextOrNull()) != null) {
            sr9Var.S0 = focusedEditTextOrNull;
            sr9Var.T0 = Math.max(0, focusedEditTextOrNull.getSelectionEnd());
        }
        boolean z = i != 0;
        sr9Var.D0 = z;
        sr9Var.b0(z);
    }

    @Override // o44
    public final boolean k() {
        return false;
    }

    @Override // o44
    public final boolean l() {
        wq9 u0 = this.a.u0();
        if (u0 == null || u0.length() == 0) {
            return false;
        }
        u0.dispatchKeyEvent(new KeyEvent(0, 67));
        return true;
    }

    @Override // o44
    public final void m(String str) {
        sr9 sr9Var = this.a;
        wq9 u0 = sr9Var.u0();
        if (u0 != null) {
            int v0 = sr9Var.v0(u0);
            try {
                CharSequence m = sy3.m(str, u0.getPaint().getFontMetricsInt(), false, null, 0);
                u0.setText(u0.getText().insert(v0, m));
                int length = v0 + m.length();
                u0.setSelection(length, length);
                if (u0 == sr9Var.S0) {
                    sr9Var.T0 = length;
                }
            } catch (Exception unused) {
            }
        }
    }

    @Override // o44
    public final float o() {
        return 0.0f;
    }

    @Override // o44
    public final void s(ArrayList arrayList) {
        this.a.presentFragment(new StickersActivity(5, arrayList));
    }

    @Override // o44
    public final void v() {
        this.a.presentFragment(new StickersActivity(0, null));
    }

    @Override // o44
    public final void w(long j, TLRPC.Document document, String str, boolean z) {
        sr9 sr9Var = this.a;
        wq9 u0 = sr9Var.u0();
        if (u0 != null) {
            int v0 = sr9Var.v0(u0);
            try {
                if (str == null) {
                    str = "😀";
                }
                SpannableString spannableString = new SpannableString(str);
                bn bnVar = document != null ? new bn(document, u0.getPaint().getFontMetricsInt()) : new bn(j, u0.getPaint().getFontMetricsInt());
                bnVar.cacheType = qm.f();
                spannableString.setSpan(bnVar, 0, spannableString.length(), 33);
                u0.setText(u0.getText().insert(v0, spannableString));
                int length = v0 + spannableString.length();
                u0.setSelection(length, length);
                if (u0 == sr9Var.S0) {
                    sr9Var.T0 = length;
                }
            } catch (Exception unused) {
            }
        }
    }

    @Override // o44
    public final boolean z() {
        return this.a.D0;
    }

    @Override // o44
    public final void n() {
    }

    @Override // o44
    public final void p() {
    }

    @Override // o44
    public final void t() {
    }

    @Override // o44
    public final void g(djc djcVar) {
    }

    @Override // o44
    public final void i(TLRPC.StickerSetCovered stickerSetCovered) {
    }

    @Override // o44
    public final void q(TLRPC.StickerSetCovered stickerSetCovered) {
    }

    @Override // o44
    public final void r(int i) {
    }

    @Override // o44
    public final void y(long j) {
    }

    @Override // o44
    public final void e(Object obj, Object obj2) {
    }

    @Override // o44
    public final void d(TLRPC.StickerSet stickerSet, TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override // o44
    public final void u(View view, Object obj, String str, Object obj2, boolean z, int i, int i2) {
    }

    @Override // o44
    public final void x(View view, TLRPC.Document document, String str, Object obj, bc7 bc7Var, boolean z, int i) {
    }
}
