// default package

import android.text.SpannableString;
import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class ip9 implements n44 {
    public final /* synthetic */ pp9 a;

    public ip9(pp9 pp9Var) {
        this.a = pp9Var;
    }

    @Override // n44
    public final boolean A() {
        return false;
    }

    @Override // n44
    public final long a() {
        return 0L;
    }

    @Override // n44
    public final boolean b() {
        return false;
    }

    @Override // n44
    public final boolean c() {
        return false;
    }

    @Override // n44
    public final int f() {
        return 0;
    }

    @Override // n44
    public final boolean h() {
        return false;
    }

    @Override // n44
    public final void j(int i) {
        vo9 focusedEditTextOrNull;
        pp9 pp9Var = this.a;
        if (i != 0 && (focusedEditTextOrNull = pp9Var.Q.getFocusedEditTextOrNull()) != null) {
            pp9Var.S0 = focusedEditTextOrNull;
            pp9Var.T0 = Math.max(0, focusedEditTextOrNull.getSelectionEnd());
        }
        boolean z = i != 0;
        pp9Var.D0 = z;
        pp9Var.c0(z);
    }

    @Override // n44
    public final boolean k() {
        return false;
    }

    @Override // n44
    public final boolean l() {
        vo9 u0 = this.a.u0();
        if (u0 == null || u0.length() == 0) {
            return false;
        }
        u0.dispatchKeyEvent(new KeyEvent(0, 67));
        return true;
    }

    @Override // n44
    public final void m(String str) {
        pp9 pp9Var = this.a;
        vo9 u0 = pp9Var.u0();
        if (u0 != null) {
            int v0 = pp9Var.v0(u0);
            try {
                CharSequence m = oy3.m(str, u0.getPaint().getFontMetricsInt(), false, null, 0);
                u0.setText(u0.getText().insert(v0, m));
                int length = v0 + m.length();
                u0.setSelection(length, length);
                if (u0 == pp9Var.S0) {
                    pp9Var.T0 = length;
                }
            } catch (Exception unused) {
            }
        }
    }

    @Override // n44
    public final float o() {
        return 0.0f;
    }

    @Override // n44
    public final void s(ArrayList arrayList) {
        this.a.presentFragment(new StickersActivity(5, arrayList));
    }

    @Override // n44
    public final void v() {
        this.a.presentFragment(new StickersActivity(0, null));
    }

    @Override // n44
    public final void w(long j, TLRPC.Document document, String str, boolean z) {
        pp9 pp9Var = this.a;
        vo9 u0 = pp9Var.u0();
        if (u0 != null) {
            int v0 = pp9Var.v0(u0);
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
                if (u0 == pp9Var.S0) {
                    pp9Var.T0 = length;
                }
            } catch (Exception unused) {
            }
        }
    }

    @Override // n44
    public final boolean z() {
        return this.a.D0;
    }

    @Override // n44
    public final void n() {
    }

    @Override // n44
    public final void p() {
    }

    @Override // n44
    public final void t() {
    }

    @Override // n44
    public final void g(dgc dgcVar) {
    }

    @Override // n44
    public final void i(TLRPC.StickerSetCovered stickerSetCovered) {
    }

    @Override // n44
    public final void q(TLRPC.StickerSetCovered stickerSetCovered) {
    }

    @Override // n44
    public final void r(int i) {
    }

    @Override // n44
    public final void y(long j) {
    }

    @Override // n44
    public final void e(Object obj, Object obj2) {
    }

    @Override // n44
    public final void d(TLRPC.StickerSet stickerSet, TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override // n44
    public final void u(View view, Object obj, String str, Object obj2, boolean z, int i, int i2) {
    }

    @Override // n44
    public final void x(View view, TLRPC.Document document, String str, Object obj, ta7 ta7Var, boolean z, int i) {
    }
}
