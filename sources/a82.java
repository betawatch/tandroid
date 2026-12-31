// default package

import android.text.SpannableString;
import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class a82 implements a34 {
    public final /* synthetic */ b82 a;

    public a82(b82 b82Var) {
        this.a = b82Var;
    }

    @Override // a34
    public final boolean A() {
        return false;
    }

    @Override // a34
    public final long a() {
        return 0L;
    }

    @Override // a34
    public final boolean b() {
        return false;
    }

    @Override // a34
    public final int d() {
        return 0;
    }

    @Override // a34
    public final boolean e() {
        return false;
    }

    @Override // a34
    public final boolean g() {
        return false;
    }

    @Override // a34
    public final void h(int i) {
        gk9 focusedEditTextOrNull;
        b82 b82Var = this.a;
        if (i != 0 && (focusedEditTextOrNull = b82Var.N.getFocusedEditTextOrNull()) != null) {
            b82Var.U = focusedEditTextOrNull;
            b82Var.V = Math.max(0, focusedEditTextOrNull.getSelectionEnd());
        }
        b82Var.S = i != 0;
        b82Var.j0();
    }

    @Override // a34
    public final boolean i() {
        return false;
    }

    @Override // a34
    public final boolean j() {
        gk9 m0 = this.a.m0();
        if (m0 == null || m0.length() == 0) {
            return false;
        }
        m0.dispatchKeyEvent(new KeyEvent(0, 67));
        return true;
    }

    @Override // a34
    public final void k(String str) {
        b82 b82Var = this.a;
        gk9 m0 = b82Var.m0();
        if (m0 != null) {
            int n0 = b82Var.n0(m0);
            try {
                CharSequence m = wx3.m(str, m0.getPaint().getFontMetricsInt(), false, null, 0);
                m0.setText(m0.getText().insert(n0, m));
                int length = n0 + m.length();
                m0.setSelection(length, length);
                if (m0 == b82Var.U) {
                    b82Var.V = length;
                }
            } catch (Exception unused) {
            }
        }
    }

    @Override // a34
    public final float n() {
        return 0.0f;
    }

    @Override // a34
    public final void u(long j, TLRPC.Document document, String str, boolean z) {
        b82 b82Var = this.a;
        gk9 m0 = b82Var.m0();
        if (m0 != null) {
            int n0 = b82Var.n0(m0);
            try {
                if (str == null) {
                    str = "😀";
                }
                SpannableString spannableString = new SpannableString(str);
                pn pnVar = document != null ? new pn(document, m0.getPaint().getFontMetricsInt()) : new pn(j, m0.getPaint().getFontMetricsInt());
                pnVar.cacheType = en.f();
                spannableString.setSpan(pnVar, 0, spannableString.length(), 33);
                m0.setText(m0.getText().insert(n0, spannableString));
                int length = n0 + spannableString.length();
                m0.setSelection(length, length);
                if (m0 == b82Var.U) {
                    b82Var.V = length;
                }
            } catch (Exception unused) {
            }
        }
    }

    @Override // a34
    public final boolean y() {
        return this.a.S;
    }

    @Override // a34
    public final void m() {
    }

    @Override // a34
    public final void o() {
    }

    @Override // a34
    public final void r() {
    }

    @Override // a34
    public final void t() {
    }

    @Override // a34
    public final void f(edf edfVar) {
    }

    @Override // a34
    public final void l(szc szcVar) {
    }

    @Override // a34
    public final void p(int i) {
    }

    @Override // a34
    public final void q(ArrayList arrayList) {
    }

    @Override // a34
    public final void x(long j) {
    }

    @Override // a34
    public final void z(szc szcVar) {
    }

    @Override // a34
    public final void c(Object obj, Object obj2) {
    }

    @Override // a34
    public final void w(rzc rzcVar, q6c q6cVar, boolean z) {
    }

    @Override // a34
    public final void s(View view, Object obj, String str, Object obj2, boolean z, int i, int i2) {
    }

    @Override // a34
    public final void v(View view, TLRPC.Document document, String str, Object obj, v77 v77Var, boolean z, int i) {
    }
}
