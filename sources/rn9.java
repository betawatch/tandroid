// default package

import android.text.SpannableString;
import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class rn9 implements x34 {
    public final /* synthetic */ yn9 a;

    public rn9(yn9 yn9Var) {
        this.a = yn9Var;
    }

    @Override // x34
    public final boolean A() {
        return false;
    }

    @Override // x34
    public final long a() {
        return 0L;
    }

    @Override // x34
    public final boolean b() {
        return false;
    }

    @Override // x34
    public final boolean c() {
        return false;
    }

    @Override // x34
    public final int f() {
        return 0;
    }

    @Override // x34
    public final boolean h() {
        return false;
    }

    @Override // x34
    public final void j(int i) {
        en9 focusedEditTextOrNull;
        yn9 yn9Var = this.a;
        if (i != 0 && (focusedEditTextOrNull = yn9Var.Q.getFocusedEditTextOrNull()) != null) {
            yn9Var.S0 = focusedEditTextOrNull;
            yn9Var.T0 = Math.max(0, focusedEditTextOrNull.getSelectionEnd());
        }
        boolean z = i != 0;
        yn9Var.D0 = z;
        yn9Var.b0(z);
    }

    @Override // x34
    public final boolean k() {
        return false;
    }

    @Override // x34
    public final boolean l() {
        en9 t0 = this.a.t0();
        if (t0 == null || t0.length() == 0) {
            return false;
        }
        t0.dispatchKeyEvent(new KeyEvent(0, 67));
        return true;
    }

    @Override // x34
    public final void m(String str) {
        yn9 yn9Var = this.a;
        en9 t0 = yn9Var.t0();
        if (t0 != null) {
            int u0 = yn9Var.u0(t0);
            try {
                CharSequence m = yx3.m(str, t0.getPaint().getFontMetricsInt(), false, null, 0);
                t0.setText(t0.getText().insert(u0, m));
                int length = u0 + m.length();
                t0.setSelection(length, length);
                if (t0 == yn9Var.S0) {
                    yn9Var.T0 = length;
                }
            } catch (Exception unused) {
            }
        }
    }

    @Override // x34
    public final float o() {
        return 0.0f;
    }

    @Override // x34
    public final void s(ArrayList arrayList) {
        this.a.presentFragment(new StickersActivity(5, arrayList));
    }

    @Override // x34
    public final void v() {
        this.a.presentFragment(new StickersActivity(0, null));
    }

    @Override // x34
    public final void w(long j, TLRPC.Document document, String str, boolean z) {
        yn9 yn9Var = this.a;
        en9 t0 = yn9Var.t0();
        if (t0 != null) {
            int u0 = yn9Var.u0(t0);
            try {
                if (str == null) {
                    str = "😀";
                }
                SpannableString spannableString = new SpannableString(str);
                um umVar = document != null ? new um(document, t0.getPaint().getFontMetricsInt()) : new um(j, t0.getPaint().getFontMetricsInt());
                umVar.cacheType = jm.f();
                spannableString.setSpan(umVar, 0, spannableString.length(), 33);
                t0.setText(t0.getText().insert(u0, spannableString));
                int length = u0 + spannableString.length();
                t0.setSelection(length, length);
                if (t0 == yn9Var.S0) {
                    yn9Var.T0 = length;
                }
            } catch (Exception unused) {
            }
        }
    }

    @Override // x34
    public final boolean z() {
        return this.a.D0;
    }

    @Override // x34
    public final void n() {
    }

    @Override // x34
    public final void p() {
    }

    @Override // x34
    public final void t() {
    }

    @Override // x34
    public final void g(vdc vdcVar) {
    }

    @Override // x34
    public final void i(TLRPC.StickerSetCovered stickerSetCovered) {
    }

    @Override // x34
    public final void q(TLRPC.StickerSetCovered stickerSetCovered) {
    }

    @Override // x34
    public final void r(int i) {
    }

    @Override // x34
    public final void y(long j) {
    }

    @Override // x34
    public final void e(Object obj, Object obj2) {
    }

    @Override // x34
    public final void d(TLRPC.StickerSet stickerSet, TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override // x34
    public final void u(View view, Object obj, String str, Object obj2, boolean z, int i, int i2) {
    }

    @Override // x34
    public final void x(View view, TLRPC.Document document, String str, Object obj, g97 g97Var, boolean z, int i) {
    }
}
