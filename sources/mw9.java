// default package

import android.text.SpannableString;
import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class mw9 implements j74 {
    public final /* synthetic */ tw9 a;

    public mw9(tw9 tw9Var) {
        this.a = tw9Var;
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
        tw9 tw9Var = this.a;
        if (i != 0 && (focusedEditTextOrNull = tw9Var.T.getFocusedEditTextOrNull()) != null) {
            tw9Var.V0 = focusedEditTextOrNull;
            tw9Var.W0 = Math.max(0, focusedEditTextOrNull.getSelectionEnd());
        }
        boolean z = i != 0;
        tw9Var.G0 = z;
        tw9Var.i0(z);
    }

    @Override // j74
    public final boolean k() {
        return false;
    }

    @Override // j74
    public final boolean l() {
        yv9 B0 = this.a.B0();
        if (B0 == null || B0.length() == 0) {
            return false;
        }
        B0.dispatchKeyEvent(new KeyEvent(0, 67));
        return true;
    }

    @Override // j74
    public final void m(String str) {
        tw9 tw9Var = this.a;
        yv9 B0 = tw9Var.B0();
        if (B0 != null) {
            int C0 = tw9Var.C0(B0);
            try {
                CharSequence m = m14.m(str, B0.getPaint().getFontMetricsInt(), false, null, 0);
                B0.setText(B0.getText().insert(C0, m));
                int length = C0 + m.length();
                B0.setSelection(length, length);
                if (B0 == tw9Var.V0) {
                    tw9Var.W0 = length;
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
    public final void s(ArrayList arrayList) {
        this.a.presentFragment(new StickersActivity(5, arrayList));
    }

    @Override // j74
    public final void v() {
        this.a.presentFragment(new StickersActivity(0, null));
    }

    @Override // j74
    public final void w(long j, TLRPC.Document document, String str, boolean z) {
        tw9 tw9Var = this.a;
        yv9 B0 = tw9Var.B0();
        if (B0 != null) {
            int C0 = tw9Var.C0(B0);
            try {
                if (str == null) {
                    str = "😀";
                }
                SpannableString spannableString = new SpannableString(str);
                cn cnVar = document != null ? new cn(document, B0.getPaint().getFontMetricsInt()) : new cn(j, B0.getPaint().getFontMetricsInt());
                cnVar.cacheType = rm.f();
                spannableString.setSpan(cnVar, 0, spannableString.length(), 33);
                B0.setText(B0.getText().insert(C0, spannableString));
                int length = C0 + spannableString.length();
                B0.setSelection(length, length);
                if (B0 == tw9Var.V0) {
                    tw9Var.W0 = length;
                }
            } catch (Exception unused) {
            }
        }
    }

    @Override // j74
    public final boolean z() {
        return this.a.G0;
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
