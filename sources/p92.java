// default package

import android.text.SpannableString;
import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class p92 implements z34 {
    public final /* synthetic */ q92 a;

    public p92(q92 q92Var) {
        this.a = q92Var;
    }

    @Override // z34
    public final boolean A() {
        return false;
    }

    @Override // z34
    public final long a() {
        return 0L;
    }

    @Override // z34
    public final boolean b() {
        return false;
    }

    @Override // z34
    public final boolean c() {
        return false;
    }

    @Override // z34
    public final int f() {
        return 0;
    }

    @Override // z34
    public final boolean h() {
        return false;
    }

    @Override // z34
    public final void j(int i) {
        pn9 focusedEditTextOrNull;
        q92 q92Var = this.a;
        if (i != 0 && (focusedEditTextOrNull = q92Var.K.getFocusedEditTextOrNull()) != null) {
            q92Var.R = focusedEditTextOrNull;
            q92Var.S = Math.max(0, focusedEditTextOrNull.getSelectionEnd());
        }
        q92Var.P = i != 0;
        q92Var.j0();
    }

    @Override // z34
    public final boolean k() {
        return false;
    }

    @Override // z34
    public final boolean l() {
        pn9 m0 = this.a.m0();
        if (m0 == null || m0.length() == 0) {
            return false;
        }
        m0.dispatchKeyEvent(new KeyEvent(0, 67));
        return true;
    }

    @Override // z34
    public final void m(String str) {
        q92 q92Var = this.a;
        pn9 m0 = q92Var.m0();
        if (m0 != null) {
            int n0 = q92Var.n0(m0);
            try {
                CharSequence m = ay3.m(str, m0.getPaint().getFontMetricsInt(), false, null, 0);
                m0.setText(m0.getText().insert(n0, m));
                int length = n0 + m.length();
                m0.setSelection(length, length);
                if (m0 == q92Var.R) {
                    q92Var.S = length;
                }
            } catch (Exception unused) {
            }
        }
    }

    @Override // z34
    public final float o() {
        return 0.0f;
    }

    @Override // z34
    public final void w(long j, TLRPC.Document document, String str, boolean z) {
        q92 q92Var = this.a;
        pn9 m0 = q92Var.m0();
        if (m0 != null) {
            int n0 = q92Var.n0(m0);
            try {
                if (str == null) {
                    str = "😀";
                }
                SpannableString spannableString = new SpannableString(str);
                an anVar = document != null ? new an(document, m0.getPaint().getFontMetricsInt()) : new an(j, m0.getPaint().getFontMetricsInt());
                anVar.cacheType = pm.f();
                spannableString.setSpan(anVar, 0, spannableString.length(), 33);
                m0.setText(m0.getText().insert(n0, spannableString));
                int length = n0 + spannableString.length();
                m0.setSelection(length, length);
                if (m0 == q92Var.R) {
                    q92Var.S = length;
                }
            } catch (Exception unused) {
            }
        }
    }

    @Override // z34
    public final boolean z() {
        return this.a.P;
    }

    @Override // z34
    public final void n() {
    }

    @Override // z34
    public final void p() {
    }

    @Override // z34
    public final void t() {
    }

    @Override // z34
    public final void v() {
    }

    @Override // z34
    public final void g(kec kecVar) {
    }

    @Override // z34
    public final void i(TLRPC.StickerSetCovered stickerSetCovered) {
    }

    @Override // z34
    public final void q(TLRPC.StickerSetCovered stickerSetCovered) {
    }

    @Override // z34
    public final void r(int i) {
    }

    @Override // z34
    public final void s(ArrayList arrayList) {
    }

    @Override // z34
    public final void y(long j) {
    }

    @Override // z34
    public final void e(Object obj, Object obj2) {
    }

    @Override // z34
    public final void d(TLRPC.StickerSet stickerSet, TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override // z34
    public final void u(View view, Object obj, String str, Object obj2, boolean z, int i, int i2) {
    }

    @Override // z34
    public final void x(View view, TLRPC.Document document, String str, Object obj, y97 y97Var, boolean z, int i) {
    }
}
