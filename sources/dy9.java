// default package

import android.text.SpannableString;
import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class dy9 implements q84 {
    public final /* synthetic */ ly9 a;

    public dy9(ly9 ly9Var) {
        this.a = ly9Var;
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
        ly9 ly9Var = this.a;
        if (i != 0 && (focusedEditTextOrNull = ly9Var.T.getFocusedEditTextOrNull()) != null) {
            ly9Var.V0 = focusedEditTextOrNull;
            ly9Var.W0 = Math.max(0, focusedEditTextOrNull.getSelectionEnd());
        }
        boolean z = i != 0;
        ly9Var.G0 = z;
        ly9Var.i0(z);
    }

    @Override // q84
    public final boolean k() {
        return false;
    }

    @Override // q84
    public final boolean l() {
        px9 B0 = this.a.B0();
        if (B0 == null || B0.length() == 0) {
            return false;
        }
        B0.dispatchKeyEvent(new KeyEvent(0, 67));
        return true;
    }

    @Override // q84
    public final void m(String str) {
        ly9 ly9Var = this.a;
        px9 B0 = ly9Var.B0();
        if (B0 != null) {
            int C0 = ly9Var.C0(B0);
            try {
                CharSequence m = u24.m(str, B0.getPaint().getFontMetricsInt(), false, null, 0);
                B0.setText(B0.getText().insert(C0, m));
                int length = C0 + m.length();
                B0.setSelection(length, length);
                if (B0 == ly9Var.V0) {
                    ly9Var.W0 = length;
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
    public final void s(ArrayList arrayList) {
        this.a.presentFragment(new StickersActivity(5, arrayList));
    }

    @Override // q84
    public final void v() {
        this.a.presentFragment(new StickersActivity(0, null));
    }

    @Override // q84
    public final void w(long j, TLRPC.Document document, String str, boolean z) {
        ly9 ly9Var = this.a;
        px9 B0 = ly9Var.B0();
        if (B0 != null) {
            int C0 = ly9Var.C0(B0);
            try {
                if (str == null) {
                    str = "😀";
                }
                SpannableString spannableString = new SpannableString(str);
                co coVar = document != null ? new co(document, B0.getPaint().getFontMetricsInt()) : new co(j, B0.getPaint().getFontMetricsInt());
                coVar.cacheType = rn.f();
                spannableString.setSpan(coVar, 0, spannableString.length(), 33);
                B0.setText(B0.getText().insert(C0, spannableString));
                int length = C0 + spannableString.length();
                B0.setSelection(length, length);
                if (B0 == ly9Var.V0) {
                    ly9Var.W0 = length;
                }
            } catch (Exception unused) {
            }
        }
    }

    @Override // q84
    public final boolean z() {
        return this.a.G0;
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
