// default package

import android.text.SpannableString;
import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class p92 implements p44 {
    public final /* synthetic */ q92 a;

    public p92(q92 q92Var) {
        this.a = q92Var;
    }

    @Override // p44
    public final boolean A() {
        return false;
    }

    @Override // p44
    public final long a() {
        return 0L;
    }

    @Override // p44
    public final boolean b() {
        return false;
    }

    @Override // p44
    public final boolean c() {
        return false;
    }

    @Override // p44
    public final int f() {
        return 0;
    }

    @Override // p44
    public final boolean h() {
        return false;
    }

    @Override // p44
    public final void j(int i) {
        yo9 focusedEditTextOrNull;
        q92 q92Var = this.a;
        if (i != 0 && (focusedEditTextOrNull = q92Var.K.getFocusedEditTextOrNull()) != null) {
            q92Var.R = focusedEditTextOrNull;
            q92Var.S = Math.max(0, focusedEditTextOrNull.getSelectionEnd());
        }
        q92Var.P = i != 0;
        q92Var.k0();
    }

    @Override // p44
    public final boolean k() {
        return false;
    }

    @Override // p44
    public final boolean l() {
        yo9 n0 = this.a.n0();
        if (n0 == null || n0.length() == 0) {
            return false;
        }
        n0.dispatchKeyEvent(new KeyEvent(0, 67));
        return true;
    }

    @Override // p44
    public final void m(String str) {
        q92 q92Var = this.a;
        yo9 n0 = q92Var.n0();
        if (n0 != null) {
            int o0 = q92Var.o0(n0);
            try {
                CharSequence m = qy3.m(str, n0.getPaint().getFontMetricsInt(), false, null, 0);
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

    @Override // p44
    public final float o() {
        return 0.0f;
    }

    @Override // p44
    public final void w(long j, TLRPC.Document document, String str, boolean z) {
        q92 q92Var = this.a;
        yo9 n0 = q92Var.n0();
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

    @Override // p44
    public final boolean z() {
        return this.a.P;
    }

    @Override // p44
    public final void n() {
    }

    @Override // p44
    public final void p() {
    }

    @Override // p44
    public final void t() {
    }

    @Override // p44
    public final void v() {
    }

    @Override // p44
    public final void g(kgc kgcVar) {
    }

    @Override // p44
    public final void i(TLRPC.StickerSetCovered stickerSetCovered) {
    }

    @Override // p44
    public final void q(TLRPC.StickerSetCovered stickerSetCovered) {
    }

    @Override // p44
    public final void r(int i) {
    }

    @Override // p44
    public final void s(ArrayList arrayList) {
    }

    @Override // p44
    public final void y(long j) {
    }

    @Override // p44
    public final void e(Object obj, Object obj2) {
    }

    @Override // p44
    public final void d(TLRPC.StickerSet stickerSet, TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override // p44
    public final void u(View view, Object obj, String str, Object obj2, boolean z, int i, int i2) {
    }

    @Override // p44
    public final void x(View view, TLRPC.Document document, String str, Object obj, wa7 wa7Var, boolean z, int i) {
    }
}
