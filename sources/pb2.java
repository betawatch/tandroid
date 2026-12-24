// default package

import android.text.SpannableString;
import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class pb2 implements q84 {
    public final /* synthetic */ qb2 a;

    public pb2(qb2 qb2Var) {
        this.a = qb2Var;
    }

    @Override // q84
    public final boolean A() {
        return false;
    }

    @Override // q84
    public final long a() {
        return 0L;
    }

    @Override // q84
    public final boolean b() {
        return false;
    }

    @Override // q84
    public final boolean d() {
        return false;
    }

    @Override // q84
    public final int f() {
        return 0;
    }

    @Override // q84
    public final boolean h() {
        return false;
    }

    @Override // q84
    public final void j(int i) {
        px9 focusedEditTextOrNull;
        qb2 qb2Var = this.a;
        if (i != 0 && (focusedEditTextOrNull = qb2Var.N.getFocusedEditTextOrNull()) != null) {
            qb2Var.U = focusedEditTextOrNull;
            qb2Var.V = Math.max(0, focusedEditTextOrNull.getSelectionEnd());
        }
        qb2Var.S = i != 0;
        qb2Var.j0();
    }

    @Override // q84
    public final boolean k() {
        return false;
    }

    @Override // q84
    public final boolean l() {
        px9 m0 = this.a.m0();
        if (m0 == null || m0.length() == 0) {
            return false;
        }
        m0.dispatchKeyEvent(new KeyEvent(0, 67));
        return true;
    }

    @Override // q84
    public final void m(String str) {
        qb2 qb2Var = this.a;
        px9 m0 = qb2Var.m0();
        if (m0 != null) {
            int n0 = qb2Var.n0(m0);
            try {
                CharSequence m = u24.m(str, m0.getPaint().getFontMetricsInt(), false, null, 0);
                m0.setText(m0.getText().insert(n0, m));
                int length = n0 + m.length();
                m0.setSelection(length, length);
                if (m0 == qb2Var.U) {
                    qb2Var.V = length;
                }
            } catch (Exception unused) {
            }
        }
    }

    @Override // q84
    public final float o() {
        return 0.0f;
    }

    @Override // q84
    public final void w(long j, TLRPC.Document document, String str, boolean z) {
        qb2 qb2Var = this.a;
        px9 m0 = qb2Var.m0();
        if (m0 != null) {
            int n0 = qb2Var.n0(m0);
            try {
                if (str == null) {
                    str = "😀";
                }
                SpannableString spannableString = new SpannableString(str);
                co coVar = document != null ? new co(document, m0.getPaint().getFontMetricsInt()) : new co(j, m0.getPaint().getFontMetricsInt());
                coVar.cacheType = rn.f();
                spannableString.setSpan(coVar, 0, spannableString.length(), 33);
                m0.setText(m0.getText().insert(n0, spannableString));
                int length = n0 + spannableString.length();
                m0.setSelection(length, length);
                if (m0 == qb2Var.U) {
                    qb2Var.V = length;
                }
            } catch (Exception unused) {
            }
        }
    }

    @Override // q84
    public final boolean z() {
        return this.a.S;
    }

    @Override // q84
    public final void n() {
    }

    @Override // q84
    public final void p() {
    }

    @Override // q84
    public final void t() {
    }

    @Override // q84
    public final void v() {
    }

    @Override // q84
    public final void g(jrc jrcVar) {
    }

    @Override // q84
    public final void i(TLRPC.StickerSetCovered stickerSetCovered) {
    }

    @Override // q84
    public final void q(TLRPC.StickerSetCovered stickerSetCovered) {
    }

    @Override // q84
    public final void r(int i) {
    }

    @Override // q84
    public final void s(ArrayList arrayList) {
    }

    @Override // q84
    public final void y(long j) {
    }

    @Override // q84
    public final void e(Object obj, Object obj2) {
    }

    @Override // q84
    public final void c(TLRPC.StickerSet stickerSet, TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override // q84
    public final void u(View view, Object obj, String str, Object obj2, boolean z, int i, int i2) {
    }

    @Override // q84
    public final void x(View view, TLRPC.Document document, String str, Object obj, bi7 bi7Var, boolean z, int i) {
    }
}
