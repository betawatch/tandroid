// default package

import android.text.SpannableString;
import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class gb2 implements j84 {
    public final /* synthetic */ hb2 a;

    public gb2(hb2 hb2Var) {
        this.a = hb2Var;
    }

    @Override // j84
    public final boolean A() {
        return false;
    }

    @Override // j84
    public final long a() {
        return 0L;
    }

    @Override // j84
    public final boolean b() {
        return false;
    }

    @Override // j84
    public final boolean d() {
        return false;
    }

    @Override // j84
    public final int f() {
        return 0;
    }

    @Override // j84
    public final boolean h() {
        return false;
    }

    @Override // j84
    public final void j(int i) {
        jw9 focusedEditTextOrNull;
        hb2 hb2Var = this.a;
        if (i != 0 && (focusedEditTextOrNull = hb2Var.N.getFocusedEditTextOrNull()) != null) {
            hb2Var.U = focusedEditTextOrNull;
            hb2Var.V = Math.max(0, focusedEditTextOrNull.getSelectionEnd());
        }
        hb2Var.S = i != 0;
        hb2Var.k0();
    }

    @Override // j84
    public final boolean k() {
        return false;
    }

    @Override // j84
    public final boolean l() {
        jw9 n0 = this.a.n0();
        if (n0 == null || n0.length() == 0) {
            return false;
        }
        n0.dispatchKeyEvent(new KeyEvent(0, 67));
        return true;
    }

    @Override // j84
    public final void m(String str) {
        hb2 hb2Var = this.a;
        jw9 n0 = hb2Var.n0();
        if (n0 != null) {
            int o0 = hb2Var.o0(n0);
            try {
                CharSequence m = o24.m(str, n0.getPaint().getFontMetricsInt(), false, null, 0);
                n0.setText(n0.getText().insert(o0, m));
                int length = o0 + m.length();
                n0.setSelection(length, length);
                if (n0 == hb2Var.U) {
                    hb2Var.V = length;
                }
            } catch (Exception unused) {
            }
        }
    }

    @Override // j84
    public final float o() {
        return 0.0f;
    }

    @Override // j84
    public final void w(long j, TLRPC.Document document, String str, boolean z) {
        hb2 hb2Var = this.a;
        jw9 n0 = hb2Var.n0();
        if (n0 != null) {
            int o0 = hb2Var.o0(n0);
            try {
                if (str == null) {
                    str = "😀";
                }
                SpannableString spannableString = new SpannableString(str);
                ao aoVar = document != null ? new ao(document, n0.getPaint().getFontMetricsInt()) : new ao(j, n0.getPaint().getFontMetricsInt());
                aoVar.cacheType = pn.f();
                spannableString.setSpan(aoVar, 0, spannableString.length(), 33);
                n0.setText(n0.getText().insert(o0, spannableString));
                int length = o0 + spannableString.length();
                n0.setSelection(length, length);
                if (n0 == hb2Var.U) {
                    hb2Var.V = length;
                }
            } catch (Exception unused) {
            }
        }
    }

    @Override // j84
    public final boolean z() {
        return this.a.S;
    }

    @Override // j84
    public final void n() {
    }

    @Override // j84
    public final void p() {
    }

    @Override // j84
    public final void t() {
    }

    @Override // j84
    public final void v() {
    }

    @Override // j84
    public final void g(b9e b9eVar) {
    }

    @Override // j84
    public final void i(TLRPC.StickerSetCovered stickerSetCovered) {
    }

    @Override // j84
    public final void q(TLRPC.StickerSetCovered stickerSetCovered) {
    }

    @Override // j84
    public final void r(int i) {
    }

    @Override // j84
    public final void s(ArrayList arrayList) {
    }

    @Override // j84
    public final void y(long j) {
    }

    @Override // j84
    public final void e(Object obj, Object obj2) {
    }

    @Override // j84
    public final void c(TLRPC.StickerSet stickerSet, TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override // j84
    public final void u(View view, Object obj, String str, Object obj2, boolean z, int i, int i2) {
    }

    @Override // j84
    public final void x(View view, TLRPC.Document document, String str, Object obj, dh7 dh7Var, boolean z, int i) {
    }
}
