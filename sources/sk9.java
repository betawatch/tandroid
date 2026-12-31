// default package

import android.text.SpannableString;
import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class sk9 implements a34 {
    public final /* synthetic */ zk9 a;

    public sk9(zk9 zk9Var) {
        this.a = zk9Var;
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
        zk9 zk9Var = this.a;
        if (i != 0 && (focusedEditTextOrNull = zk9Var.T.getFocusedEditTextOrNull()) != null) {
            zk9Var.V0 = focusedEditTextOrNull;
            zk9Var.W0 = Math.max(0, focusedEditTextOrNull.getSelectionEnd());
        }
        boolean z = i != 0;
        zk9Var.G0 = z;
        zk9Var.i0(z);
    }

    @Override // a34
    public final boolean i() {
        return false;
    }

    @Override // a34
    public final boolean j() {
        gk9 A0 = this.a.A0();
        if (A0 == null || A0.length() == 0) {
            return false;
        }
        A0.dispatchKeyEvent(new KeyEvent(0, 67));
        return true;
    }

    @Override // a34
    public final void k(String str) {
        zk9 zk9Var = this.a;
        gk9 A0 = zk9Var.A0();
        if (A0 != null) {
            int B0 = zk9Var.B0(A0);
            try {
                CharSequence m = wx3.m(str, A0.getPaint().getFontMetricsInt(), false, null, 0);
                A0.setText(A0.getText().insert(B0, m));
                int length = B0 + m.length();
                A0.setSelection(length, length);
                if (A0 == zk9Var.V0) {
                    zk9Var.W0 = length;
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
    public final void q(ArrayList arrayList) {
        this.a.presentFragment(new StickersActivity(5, arrayList));
    }

    @Override // a34
    public final void t() {
        this.a.presentFragment(new StickersActivity(0, null));
    }

    @Override // a34
    public final void u(long j, TLRPC.Document document, String str, boolean z) {
        zk9 zk9Var = this.a;
        gk9 A0 = zk9Var.A0();
        if (A0 != null) {
            int B0 = zk9Var.B0(A0);
            try {
                if (str == null) {
                    str = "😀";
                }
                SpannableString spannableString = new SpannableString(str);
                pn pnVar = document != null ? new pn(document, A0.getPaint().getFontMetricsInt()) : new pn(j, A0.getPaint().getFontMetricsInt());
                pnVar.cacheType = en.f();
                spannableString.setSpan(pnVar, 0, spannableString.length(), 33);
                A0.setText(A0.getText().insert(B0, spannableString));
                int length = B0 + spannableString.length();
                A0.setSelection(length, length);
                if (A0 == zk9Var.V0) {
                    zk9Var.W0 = length;
                }
            } catch (Exception unused) {
            }
        }
    }

    @Override // a34
    public final boolean y() {
        return this.a.G0;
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
    public final void f(edf edfVar) {
    }

    @Override // a34
    public final void l(szc szcVar) {
    }

    @Override // a34
    public final void p(int i) {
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
