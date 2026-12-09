// default package

import android.text.SpannableString;
import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class r92 implements b44 {
    public final /* synthetic */ s92 a;

    public r92(s92 s92Var) {
        this.a = s92Var;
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
        s92 s92Var = this.a;
        if (i != 0 && (focusedEditTextOrNull = s92Var.K.getFocusedEditTextOrNull()) != null) {
            s92Var.R = focusedEditTextOrNull;
            s92Var.S = Math.max(0, focusedEditTextOrNull.getSelectionEnd());
        }
        s92Var.P = i != 0;
        s92Var.j0();
    }

    @Override // b44
    public final boolean k() {
        return false;
    }

    @Override // b44
    public final boolean l() {
        yn9 m0 = this.a.m0();
        if (m0 == null || m0.length() == 0) {
            return false;
        }
        m0.dispatchKeyEvent(new KeyEvent(0, 67));
        return true;
    }

    @Override // b44
    public final void m(String str) {
        s92 s92Var = this.a;
        yn9 m0 = s92Var.m0();
        if (m0 != null) {
            int n0 = s92Var.n0(m0);
            try {
                CharSequence m = dy3.m(str, m0.getPaint().getFontMetricsInt(), false, null, 0);
                m0.setText(m0.getText().insert(n0, m));
                int length = n0 + m.length();
                m0.setSelection(length, length);
                if (m0 == s92Var.R) {
                    s92Var.S = length;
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
    public final void w(long j, TLRPC.Document document, String str, boolean z) {
        s92 s92Var = this.a;
        yn9 m0 = s92Var.m0();
        if (m0 != null) {
            int n0 = s92Var.n0(m0);
            try {
                if (str == null) {
                    str = "😀";
                }
                SpannableString spannableString = new SpannableString(str);
                bn bnVar = document != null ? new bn(document, m0.getPaint().getFontMetricsInt()) : new bn(j, m0.getPaint().getFontMetricsInt());
                bnVar.cacheType = qm.f();
                spannableString.setSpan(bnVar, 0, spannableString.length(), 33);
                m0.setText(m0.getText().insert(n0, spannableString));
                int length = n0 + spannableString.length();
                m0.setSelection(length, length);
                if (m0 == s92Var.R) {
                    s92Var.S = length;
                }
            } catch (Exception unused) {
            }
        }
    }

    @Override // b44
    public final boolean z() {
        return this.a.P;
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
    public final void v() {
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
    public final void s(ArrayList arrayList) {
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
