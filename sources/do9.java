// default package

import android.text.SpannableString;
import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class do9 implements z34 {
    public final /* synthetic */ ko9 a;

    public do9(ko9 ko9Var) {
        this.a = ko9Var;
    }

    @Override // z34
    public final boolean A() {
        return false;
    }

    @Override // z34
    public final long a() {
        return 0L;
    }

    @Override // z34
    public final boolean b() {
        return false;
    }

    @Override // z34
    public final boolean c() {
        return false;
    }

    @Override // z34
    public final int f() {
        return 0;
    }

    @Override // z34
    public final boolean h() {
        return false;
    }

    @Override // z34
    public final void j(int i) {
        pn9 focusedEditTextOrNull;
        ko9 ko9Var = this.a;
        if (i != 0 && (focusedEditTextOrNull = ko9Var.Q.getFocusedEditTextOrNull()) != null) {
            ko9Var.S0 = focusedEditTextOrNull;
            ko9Var.T0 = Math.max(0, focusedEditTextOrNull.getSelectionEnd());
        }
        boolean z = i != 0;
        ko9Var.D0 = z;
        ko9Var.c0(z);
    }

    @Override // z34
    public final boolean k() {
        return false;
    }

    @Override // z34
    public final boolean l() {
        pn9 u0 = this.a.u0();
        if (u0 == null || u0.length() == 0) {
            return false;
        }
        u0.dispatchKeyEvent(new KeyEvent(0, 67));
        return true;
    }

    @Override // z34
    public final void m(String str) {
        ko9 ko9Var = this.a;
        pn9 u0 = ko9Var.u0();
        if (u0 != null) {
            int v0 = ko9Var.v0(u0);
            try {
                CharSequence m = ay3.m(str, u0.getPaint().getFontMetricsInt(), false, null, 0);
                u0.setText(u0.getText().insert(v0, m));
                int length = v0 + m.length();
                u0.setSelection(length, length);
                if (u0 == ko9Var.S0) {
                    ko9Var.T0 = length;
                }
            } catch (Exception unused) {
            }
        }
    }

    @Override // z34
    public final float o() {
        return 0.0f;
    }

    @Override // z34
    public final void s(ArrayList arrayList) {
        this.a.presentFragment(new StickersActivity(5, arrayList));
    }

    @Override // z34
    public final void v() {
        this.a.presentFragment(new StickersActivity(0, null));
    }

    @Override // z34
    public final void w(long j, TLRPC.Document document, String str, boolean z) {
        ko9 ko9Var = this.a;
        pn9 u0 = ko9Var.u0();
        if (u0 != null) {
            int v0 = ko9Var.v0(u0);
            try {
                if (str == null) {
                    str = "😀";
                }
                SpannableString spannableString = new SpannableString(str);
                an anVar = document != null ? new an(document, u0.getPaint().getFontMetricsInt()) : new an(j, u0.getPaint().getFontMetricsInt());
                anVar.cacheType = pm.f();
                spannableString.setSpan(anVar, 0, spannableString.length(), 33);
                u0.setText(u0.getText().insert(v0, spannableString));
                int length = v0 + spannableString.length();
                u0.setSelection(length, length);
                if (u0 == ko9Var.S0) {
                    ko9Var.T0 = length;
                }
            } catch (Exception unused) {
            }
        }
    }

    @Override // z34
    public final boolean z() {
        return this.a.D0;
    }

    @Override // z34
    public final void n() {
    }

    @Override // z34
    public final void p() {
    }

    @Override // z34
    public final void t() {
    }

    @Override // z34
    public final void g(kec kecVar) {
    }

    @Override // z34
    public final void i(TLRPC.StickerSetCovered stickerSetCovered) {
    }

    @Override // z34
    public final void q(TLRPC.StickerSetCovered stickerSetCovered) {
    }

    @Override // z34
    public final void r(int i) {
    }

    @Override // z34
    public final void y(long j) {
    }

    @Override // z34
    public final void e(Object obj, Object obj2) {
    }

    @Override // z34
    public final void d(TLRPC.StickerSet stickerSet, TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override // z34
    public final void u(View view, Object obj, String str, Object obj2, boolean z, int i, int i2) {
    }

    @Override // z34
    public final void x(View view, TLRPC.Document document, String str, Object obj, y97 y97Var, boolean z, int i) {
    }
}
