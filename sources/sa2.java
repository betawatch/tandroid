// default package

import android.text.SpannableString;
import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class sa2 implements j74 {
    public final /* synthetic */ ta2 a;

    public sa2(ta2 ta2Var) {
        this.a = ta2Var;
    }

    @Override // j74
    public final boolean A() {
        return false;
    }

    @Override // j74
    public final long a() {
        return 0L;
    }

    @Override // j74
    public final boolean b() {
        return false;
    }

    @Override // j74
    public final boolean d() {
        return false;
    }

    @Override // j74
    public final int f() {
        return 0;
    }

    @Override // j74
    public final boolean h() {
        return false;
    }

    @Override // j74
    public final void j(int i) {
        yv9 focusedEditTextOrNull;
        ta2 ta2Var = this.a;
        if (i != 0 && (focusedEditTextOrNull = ta2Var.N.getFocusedEditTextOrNull()) != null) {
            ta2Var.U = focusedEditTextOrNull;
            ta2Var.V = Math.max(0, focusedEditTextOrNull.getSelectionEnd());
        }
        ta2Var.S = i != 0;
        ta2Var.j0();
    }

    @Override // j74
    public final boolean k() {
        return false;
    }

    @Override // j74
    public final boolean l() {
        yv9 m0 = this.a.m0();
        if (m0 == null || m0.length() == 0) {
            return false;
        }
        m0.dispatchKeyEvent(new KeyEvent(0, 67));
        return true;
    }

    @Override // j74
    public final void m(String str) {
        ta2 ta2Var = this.a;
        yv9 m0 = ta2Var.m0();
        if (m0 != null) {
            int n0 = ta2Var.n0(m0);
            try {
                CharSequence m = m14.m(str, m0.getPaint().getFontMetricsInt(), false, null, 0);
                m0.setText(m0.getText().insert(n0, m));
                int length = n0 + m.length();
                m0.setSelection(length, length);
                if (m0 == ta2Var.U) {
                    ta2Var.V = length;
                }
            } catch (Exception unused) {
            }
        }
    }

    @Override // j74
    public final float o() {
        return 0.0f;
    }

    @Override // j74
    public final void w(long j, TLRPC.Document document, String str, boolean z) {
        ta2 ta2Var = this.a;
        yv9 m0 = ta2Var.m0();
        if (m0 != null) {
            int n0 = ta2Var.n0(m0);
            try {
                if (str == null) {
                    str = "😀";
                }
                SpannableString spannableString = new SpannableString(str);
                cn cnVar = document != null ? new cn(document, m0.getPaint().getFontMetricsInt()) : new cn(j, m0.getPaint().getFontMetricsInt());
                cnVar.cacheType = rm.f();
                spannableString.setSpan(cnVar, 0, spannableString.length(), 33);
                m0.setText(m0.getText().insert(n0, spannableString));
                int length = n0 + spannableString.length();
                m0.setSelection(length, length);
                if (m0 == ta2Var.U) {
                    ta2Var.V = length;
                }
            } catch (Exception unused) {
            }
        }
    }

    @Override // j74
    public final boolean z() {
        return this.a.S;
    }

    @Override // j74
    public final void n() {
    }

    @Override // j74
    public final void p() {
    }

    @Override // j74
    public final void t() {
    }

    @Override // j74
    public final void v() {
    }

    @Override // j74
    public final void g(epc epcVar) {
    }

    @Override // j74
    public final void i(TLRPC.StickerSetCovered stickerSetCovered) {
    }

    @Override // j74
    public final void q(TLRPC.StickerSetCovered stickerSetCovered) {
    }

    @Override // j74
    public final void r(int i) {
    }

    @Override // j74
    public final void s(ArrayList arrayList) {
    }

    @Override // j74
    public final void y(long j) {
    }

    @Override // j74
    public final void e(Object obj, Object obj2) {
    }

    @Override // j74
    public final void c(TLRPC.StickerSet stickerSet, TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override // j74
    public final void u(View view, Object obj, String str, Object obj2, boolean z, int i, int i2) {
    }

    @Override // j74
    public final void x(View view, TLRPC.Document document, String str, Object obj, qg7 qg7Var, boolean z, int i) {
    }
}
