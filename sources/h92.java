// default package

import android.text.SpannableString;
import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class h92 implements w44 {
    public final /* synthetic */ i92 a;

    public h92(i92 i92Var) {
        this.a = i92Var;
    }

    @Override // w44
    public final boolean A() {
        return false;
    }

    @Override // w44
    public final long a() {
        return 0L;
    }

    @Override // w44
    public final boolean b() {
        return false;
    }

    @Override // w44
    public final int d() {
        return 0;
    }

    @Override // w44
    public final boolean e() {
        return false;
    }

    @Override // w44
    public final boolean g() {
        return false;
    }

    @Override // w44
    public final void h(int i) {
        wp9 focusedEditTextOrNull;
        i92 i92Var = this.a;
        if (i != 0 && (focusedEditTextOrNull = i92Var.N.getFocusedEditTextOrNull()) != null) {
            i92Var.U = focusedEditTextOrNull;
            i92Var.V = Math.max(0, focusedEditTextOrNull.getSelectionEnd());
        }
        i92Var.S = i != 0;
        i92Var.k0();
    }

    @Override // w44
    public final boolean i() {
        return false;
    }

    @Override // w44
    public final boolean j() {
        wp9 n0 = this.a.n0();
        if (n0 == null || n0.length() == 0) {
            return false;
        }
        n0.dispatchKeyEvent(new KeyEvent(0, 67));
        return true;
    }

    @Override // w44
    public final void k(String str) {
        i92 i92Var = this.a;
        wp9 n0 = i92Var.n0();
        if (n0 != null) {
            int o0 = i92Var.o0(n0);
            try {
                CharSequence m = oz3.m(str, n0.getPaint().getFontMetricsInt(), false, null, 0);
                n0.setText(n0.getText().insert(o0, m));
                int length = o0 + m.length();
                n0.setSelection(length, length);
                if (n0 == i92Var.U) {
                    i92Var.V = length;
                }
            } catch (Exception unused) {
            }
        }
    }

    @Override // w44
    public final float o() {
        return 0.0f;
    }

    @Override // w44
    public final void v(long j, TLRPC.Document document, String str, boolean z) {
        i92 i92Var = this.a;
        wp9 n0 = i92Var.n0();
        if (n0 != null) {
            int o0 = i92Var.o0(n0);
            try {
                if (str == null) {
                    str = "😀";
                }
                SpannableString spannableString = new SpannableString(str);
                nn nnVar = document != null ? new nn(document, n0.getPaint().getFontMetricsInt()) : new nn(j, n0.getPaint().getFontMetricsInt());
                nnVar.cacheType = cn.f();
                spannableString.setSpan(nnVar, 0, spannableString.length(), 33);
                n0.setText(n0.getText().insert(o0, spannableString));
                int length = o0 + spannableString.length();
                n0.setSelection(length, length);
                if (n0 == i92Var.U) {
                    i92Var.V = length;
                }
            } catch (Exception unused) {
            }
        }
    }

    @Override // w44
    public final boolean y() {
        return this.a.S;
    }

    @Override // w44
    public final void n() {
    }

    @Override // w44
    public final void p() {
    }

    @Override // w44
    public final void s() {
    }

    @Override // w44
    public final void u() {
    }

    @Override // w44
    public final void f(y4f y4fVar) {
    }

    @Override // w44
    public final void m(juc jucVar) {
    }

    @Override // w44
    public final void q(int i) {
    }

    @Override // w44
    public final void r(ArrayList arrayList) {
    }

    @Override // w44
    public final void x(long j) {
    }

    @Override // w44
    public final void z(juc jucVar) {
    }

    @Override // w44
    public final void c(Object obj, Object obj2) {
    }

    @Override // w44
    public final void l(TLRPC.StickerSet stickerSet, oac oacVar, boolean z) {
    }

    @Override // w44
    public final void t(View view, Object obj, String str, Object obj2, boolean z, int i, int i2) {
    }

    @Override // w44
    public final void w(View view, TLRPC.Document document, String str, Object obj, yb7 yb7Var, boolean z, int i) {
    }
}
