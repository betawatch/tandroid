// default package

import android.text.SpannableString;
import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class jq9 implements w44 {
    public final /* synthetic */ qq9 a;

    public jq9(qq9 qq9Var) {
        this.a = qq9Var;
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
        qq9 qq9Var = this.a;
        if (i != 0 && (focusedEditTextOrNull = qq9Var.T.getFocusedEditTextOrNull()) != null) {
            qq9Var.V0 = focusedEditTextOrNull;
            qq9Var.W0 = Math.max(0, focusedEditTextOrNull.getSelectionEnd());
        }
        boolean z = i != 0;
        qq9Var.G0 = z;
        qq9Var.j0(z);
    }

    @Override // w44
    public final boolean i() {
        return false;
    }

    @Override // w44
    public final boolean j() {
        wp9 B0 = this.a.B0();
        if (B0 == null || B0.length() == 0) {
            return false;
        }
        B0.dispatchKeyEvent(new KeyEvent(0, 67));
        return true;
    }

    @Override // w44
    public final void k(String str) {
        qq9 qq9Var = this.a;
        wp9 B0 = qq9Var.B0();
        if (B0 != null) {
            int C0 = qq9Var.C0(B0);
            try {
                CharSequence m = oz3.m(str, B0.getPaint().getFontMetricsInt(), false, null, 0);
                B0.setText(B0.getText().insert(C0, m));
                int length = C0 + m.length();
                B0.setSelection(length, length);
                if (B0 == qq9Var.V0) {
                    qq9Var.W0 = length;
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
    public final void r(ArrayList arrayList) {
        this.a.presentFragment(new StickersActivity(5, arrayList));
    }

    @Override // w44
    public final void u() {
        this.a.presentFragment(new StickersActivity(0, null));
    }

    @Override // w44
    public final void v(long j, TLRPC.Document document, String str, boolean z) {
        qq9 qq9Var = this.a;
        wp9 B0 = qq9Var.B0();
        if (B0 != null) {
            int C0 = qq9Var.C0(B0);
            try {
                if (str == null) {
                    str = "😀";
                }
                SpannableString spannableString = new SpannableString(str);
                nn nnVar = document != null ? new nn(document, B0.getPaint().getFontMetricsInt()) : new nn(j, B0.getPaint().getFontMetricsInt());
                nnVar.cacheType = cn.f();
                spannableString.setSpan(nnVar, 0, spannableString.length(), 33);
                B0.setText(B0.getText().insert(C0, spannableString));
                int length = C0 + spannableString.length();
                B0.setSelection(length, length);
                if (B0 == qq9Var.V0) {
                    qq9Var.W0 = length;
                }
            } catch (Exception unused) {
            }
        }
    }

    @Override // w44
    public final boolean y() {
        return this.a.G0;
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
    public final void f(y4f y4fVar) {
    }

    @Override // w44
    public final void m(juc jucVar) {
    }

    @Override // w44
    public final void q(int i) {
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
