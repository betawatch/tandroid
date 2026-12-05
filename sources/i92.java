// default package

import android.text.SpannableString;
import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class i92 implements t34 {
    public final /* synthetic */ j92 a;

    public i92(j92 j92Var) {
        this.a = j92Var;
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
        tm9 focusedEditTextOrNull;
        j92 j92Var = this.a;
        if (i != 0 && (focusedEditTextOrNull = j92Var.K.getFocusedEditTextOrNull()) != null) {
            j92Var.R = focusedEditTextOrNull;
            j92Var.S = Math.max(0, focusedEditTextOrNull.getSelectionEnd());
        }
        j92Var.P = i != 0;
        j92Var.j0();
    }

    @Override // t34
    public final boolean k() {
        return false;
    }

    @Override // t34
    public final boolean l() {
        tm9 m0 = this.a.m0();
        if (m0 == null || m0.length() == 0) {
            return false;
        }
        m0.dispatchKeyEvent(new KeyEvent(0, 67));
        return true;
    }

    @Override // t34
    public final void m(String str) {
        j92 j92Var = this.a;
        tm9 m0 = j92Var.m0();
        if (m0 != null) {
            int n0 = j92Var.n0(m0);
            try {
                CharSequence m = ux3.m(str, m0.getPaint().getFontMetricsInt(), false, null, 0);
                m0.setText(m0.getText().insert(n0, m));
                int length = n0 + m.length();
                m0.setSelection(length, length);
                if (m0 == j92Var.R) {
                    j92Var.S = length;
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
    public final void w(long j, TLRPC.Document document, String str, boolean z) {
        j92 j92Var = this.a;
        tm9 m0 = j92Var.m0();
        if (m0 != null) {
            int n0 = j92Var.n0(m0);
            try {
                if (str == null) {
                    str = "😀";
                }
                SpannableString spannableString = new SpannableString(str);
                pm pmVar = document != null ? new pm(document, m0.getPaint().getFontMetricsInt()) : new pm(j, m0.getPaint().getFontMetricsInt());
                pmVar.cacheType = em.f();
                spannableString.setSpan(pmVar, 0, spannableString.length(), 33);
                m0.setText(m0.getText().insert(n0, spannableString));
                int length = n0 + spannableString.length();
                m0.setSelection(length, length);
                if (m0 == j92Var.R) {
                    j92Var.S = length;
                }
            } catch (Exception unused) {
            }
        }
    }

    @Override // t34
    public final boolean z() {
        return this.a.P;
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
    public final void v() {
    }

    @Override // t34
    public final void g(qdc qdcVar) {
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
    public final void s(ArrayList arrayList) {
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
    public final void x(View view, TLRPC.Document document, String str, Object obj, a97 a97Var, boolean z, int i) {
    }
}
