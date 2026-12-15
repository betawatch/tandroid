// default package

import android.text.SpannableString;
import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class p92 implements q44 {
    public final /* synthetic */ q92 a;

    public p92(q92 q92Var) {
        this.a = q92Var;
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
        zo9 focusedEditTextOrNull;
        q92 q92Var = this.a;
        if (i != 0 && (focusedEditTextOrNull = q92Var.K.getFocusedEditTextOrNull()) != null) {
            q92Var.R = focusedEditTextOrNull;
            q92Var.S = Math.max(0, focusedEditTextOrNull.getSelectionEnd());
        }
        q92Var.P = i != 0;
        q92Var.k0();
    }

    @Override // q44
    public final boolean k() {
        return false;
    }

    @Override // q44
    public final boolean l() {
        zo9 n0 = this.a.n0();
        if (n0 == null || n0.length() == 0) {
            return false;
        }
        n0.dispatchKeyEvent(new KeyEvent(0, 67));
        return true;
    }

    @Override // q44
    public final void m(String str) {
        q92 q92Var = this.a;
        zo9 n0 = q92Var.n0();
        if (n0 != null) {
            int o0 = q92Var.o0(n0);
            try {
                CharSequence m = ry3.m(str, n0.getPaint().getFontMetricsInt(), false, null, 0);
                n0.setText(n0.getText().insert(o0, m));
                int length = o0 + m.length();
                n0.setSelection(length, length);
                if (n0 == q92Var.R) {
                    q92Var.S = length;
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
    public final void w(long j, TLRPC.Document document, String str, boolean z) {
        q92 q92Var = this.a;
        zo9 n0 = q92Var.n0();
        if (n0 != null) {
            int o0 = q92Var.o0(n0);
            try {
                if (str == null) {
                    str = "😀";
                }
                SpannableString spannableString = new SpannableString(str);
                bn bnVar = document != null ? new bn(document, n0.getPaint().getFontMetricsInt()) : new bn(j, n0.getPaint().getFontMetricsInt());
                bnVar.cacheType = qm.f();
                spannableString.setSpan(bnVar, 0, spannableString.length(), 33);
                n0.setText(n0.getText().insert(o0, spannableString));
                int length = o0 + spannableString.length();
                n0.setSelection(length, length);
                if (n0 == q92Var.R) {
                    q92Var.S = length;
                }
            } catch (Exception unused) {
            }
        }
    }

    @Override // q44
    public final boolean z() {
        return this.a.P;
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
    public final void v() {
    }

    @Override // q44
    public final void g(mgc mgcVar) {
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
    public final void s(ArrayList arrayList) {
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
    public final void x(View view, TLRPC.Document document, String str, Object obj, xa7 xa7Var, boolean z, int i) {
    }
}
