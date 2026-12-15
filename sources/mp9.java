// default package

import android.text.SpannableString;
import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class mp9 implements p44 {
    public final /* synthetic */ tp9 a;

    public mp9(tp9 tp9Var) {
        this.a = tp9Var;
    }

    @Override // p44
    public final boolean A() {
        return false;
    }

    @Override // p44
    public final long a() {
        return 0L;
    }

    @Override // p44
    public final boolean b() {
        return false;
    }

    @Override // p44
    public final boolean c() {
        return false;
    }

    @Override // p44
    public final int f() {
        return 0;
    }

    @Override // p44
    public final boolean h() {
        return false;
    }

    @Override // p44
    public final void j(int i) {
        yo9 focusedEditTextOrNull;
        tp9 tp9Var = this.a;
        if (i != 0 && (focusedEditTextOrNull = tp9Var.Q.getFocusedEditTextOrNull()) != null) {
            tp9Var.S0 = focusedEditTextOrNull;
            tp9Var.T0 = Math.max(0, focusedEditTextOrNull.getSelectionEnd());
        }
        boolean z = i != 0;
        tp9Var.D0 = z;
        tp9Var.c0(z);
    }

    @Override // p44
    public final boolean k() {
        return false;
    }

    @Override // p44
    public final boolean l() {
        yo9 u0 = this.a.u0();
        if (u0 == null || u0.length() == 0) {
            return false;
        }
        u0.dispatchKeyEvent(new KeyEvent(0, 67));
        return true;
    }

    @Override // p44
    public final void m(String str) {
        tp9 tp9Var = this.a;
        yo9 u0 = tp9Var.u0();
        if (u0 != null) {
            int v0 = tp9Var.v0(u0);
            try {
                CharSequence m = qy3.m(str, u0.getPaint().getFontMetricsInt(), false, null, 0);
                u0.setText(u0.getText().insert(v0, m));
                int length = v0 + m.length();
                u0.setSelection(length, length);
                if (u0 == tp9Var.S0) {
                    tp9Var.T0 = length;
                }
            } catch (Exception unused) {
            }
        }
    }

    @Override // p44
    public final float o() {
        return 0.0f;
    }

    @Override // p44
    public final void s(ArrayList arrayList) {
        this.a.presentFragment(new StickersActivity(5, arrayList));
    }

    @Override // p44
    public final void v() {
        this.a.presentFragment(new StickersActivity(0, null));
    }

    @Override // p44
    public final void w(long j, TLRPC.Document document, String str, boolean z) {
        tp9 tp9Var = this.a;
        yo9 u0 = tp9Var.u0();
        if (u0 != null) {
            int v0 = tp9Var.v0(u0);
            try {
                if (str == null) {
                    str = "😀";
                }
                SpannableString spannableString = new SpannableString(str);
                bn bnVar = document != null ? new bn(document, u0.getPaint().getFontMetricsInt()) : new bn(j, u0.getPaint().getFontMetricsInt());
                bnVar.cacheType = qm.f();
                spannableString.setSpan(bnVar, 0, spannableString.length(), 33);
                u0.setText(u0.getText().insert(v0, spannableString));
                int length = v0 + spannableString.length();
                u0.setSelection(length, length);
                if (u0 == tp9Var.S0) {
                    tp9Var.T0 = length;
                }
            } catch (Exception unused) {
            }
        }
    }

    @Override // p44
    public final boolean z() {
        return this.a.D0;
    }

    @Override // p44
    public final void n() {
    }

    @Override // p44
    public final void p() {
    }

    @Override // p44
    public final void t() {
    }

    @Override // p44
    public final void g(kgc kgcVar) {
    }

    @Override // p44
    public final void i(TLRPC.StickerSetCovered stickerSetCovered) {
    }

    @Override // p44
    public final void q(TLRPC.StickerSetCovered stickerSetCovered) {
    }

    @Override // p44
    public final void r(int i) {
    }

    @Override // p44
    public final void y(long j) {
    }

    @Override // p44
    public final void e(Object obj, Object obj2) {
    }

    @Override // p44
    public final void d(TLRPC.StickerSet stickerSet, TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override // p44
    public final void u(View view, Object obj, String str, Object obj2, boolean z, int i, int i2) {
    }

    @Override // p44
    public final void x(View view, TLRPC.Document document, String str, Object obj, wa7 wa7Var, boolean z, int i) {
    }
}
