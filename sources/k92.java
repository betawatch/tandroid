// default package

import android.text.SpannableString;
import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class k92 implements o44 {
    public final /* synthetic */ l92 a;

    public k92(l92 l92Var) {
        this.a = l92Var;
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
        l92 l92Var = this.a;
        if (i != 0 && (focusedEditTextOrNull = l92Var.K.getFocusedEditTextOrNull()) != null) {
            l92Var.R = focusedEditTextOrNull;
            l92Var.S = Math.max(0, focusedEditTextOrNull.getSelectionEnd());
        }
        l92Var.P = i != 0;
        l92Var.j0();
    }

    @Override // o44
    public final boolean k() {
        return false;
    }

    @Override // o44
    public final boolean l() {
        wq9 m0 = this.a.m0();
        if (m0 == null || m0.length() == 0) {
            return false;
        }
        m0.dispatchKeyEvent(new KeyEvent(0, 67));
        return true;
    }

    @Override // o44
    public final void m(String str) {
        l92 l92Var = this.a;
        wq9 m0 = l92Var.m0();
        if (m0 != null) {
            int n0 = l92Var.n0(m0);
            try {
                CharSequence m = sy3.m(str, m0.getPaint().getFontMetricsInt(), false, null, 0);
                m0.setText(m0.getText().insert(n0, m));
                int length = n0 + m.length();
                m0.setSelection(length, length);
                if (m0 == l92Var.R) {
                    l92Var.S = length;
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
    public final void w(long j, TLRPC.Document document, String str, boolean z) {
        l92 l92Var = this.a;
        wq9 m0 = l92Var.m0();
        if (m0 != null) {
            int n0 = l92Var.n0(m0);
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
                if (m0 == l92Var.R) {
                    l92Var.S = length;
                }
            } catch (Exception unused) {
            }
        }
    }

    @Override // o44
    public final boolean z() {
        return this.a.P;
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
    public final void v() {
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
    public final void s(ArrayList arrayList) {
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
