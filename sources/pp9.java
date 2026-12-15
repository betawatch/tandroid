// default package

import android.text.SpannableString;
import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class pp9 implements q44 {
    public final /* synthetic */ wp9 a;

    public pp9(wp9 wp9Var) {
        this.a = wp9Var;
    }

    @Override // q44
    public final boolean A() {
        return false;
    }

    @Override // q44
    public final long a() {
        return 0L;
    }

    @Override // q44
    public final boolean b() {
        return false;
    }

    @Override // q44
    public final boolean c() {
        return false;
    }

    @Override // q44
    public final int f() {
        return 0;
    }

    @Override // q44
    public final boolean h() {
        return false;
    }

    @Override // q44
    public final void j(int i) {
        bp9 focusedEditTextOrNull;
        wp9 wp9Var = this.a;
        if (i != 0 && (focusedEditTextOrNull = wp9Var.Q.getFocusedEditTextOrNull()) != null) {
            wp9Var.S0 = focusedEditTextOrNull;
            wp9Var.T0 = Math.max(0, focusedEditTextOrNull.getSelectionEnd());
        }
        boolean z = i != 0;
        wp9Var.D0 = z;
        wp9Var.c0(z);
    }

    @Override // q44
    public final boolean k() {
        return false;
    }

    @Override // q44
    public final boolean l() {
        bp9 u0 = this.a.u0();
        if (u0 == null || u0.length() == 0) {
            return false;
        }
        u0.dispatchKeyEvent(new KeyEvent(0, 67));
        return true;
    }

    @Override // q44
    public final void m(String str) {
        wp9 wp9Var = this.a;
        bp9 u0 = wp9Var.u0();
        if (u0 != null) {
            int v0 = wp9Var.v0(u0);
            try {
                CharSequence m = ry3.m(str, u0.getPaint().getFontMetricsInt(), false, null, 0);
                u0.setText(u0.getText().insert(v0, m));
                int length = v0 + m.length();
                u0.setSelection(length, length);
                if (u0 == wp9Var.S0) {
                    wp9Var.T0 = length;
                }
            } catch (Exception unused) {
            }
        }
    }

    @Override // q44
    public final float o() {
        return 0.0f;
    }

    @Override // q44
    public final void s(ArrayList arrayList) {
        this.a.presentFragment(new StickersActivity(5, arrayList));
    }

    @Override // q44
    public final void v() {
        this.a.presentFragment(new StickersActivity(0, null));
    }

    @Override // q44
    public final void w(long j, TLRPC.Document document, String str, boolean z) {
        wp9 wp9Var = this.a;
        bp9 u0 = wp9Var.u0();
        if (u0 != null) {
            int v0 = wp9Var.v0(u0);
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
                if (u0 == wp9Var.S0) {
                    wp9Var.T0 = length;
                }
            } catch (Exception unused) {
            }
        }
    }

    @Override // q44
    public final boolean z() {
        return this.a.D0;
    }

    @Override // q44
    public final void n() {
    }

    @Override // q44
    public final void p() {
    }

    @Override // q44
    public final void t() {
    }

    @Override // q44
    public final void g(ogc ogcVar) {
    }

    @Override // q44
    public final void i(TLRPC.StickerSetCovered stickerSetCovered) {
    }

    @Override // q44
    public final void q(TLRPC.StickerSetCovered stickerSetCovered) {
    }

    @Override // q44
    public final void r(int i) {
    }

    @Override // q44
    public final void y(long j) {
    }

    @Override // q44
    public final void e(Object obj, Object obj2) {
    }

    @Override // q44
    public final void d(TLRPC.StickerSet stickerSet, TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override // q44
    public final void u(View view, Object obj, String str, Object obj2, boolean z, int i, int i2) {
    }

    @Override // q44
    public final void x(View view, TLRPC.Document document, String str, Object obj, za7 za7Var, boolean z, int i) {
    }
}
