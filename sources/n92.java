// default package

import android.text.SpannableString;
import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class n92 implements x34 {
    public final /* synthetic */ o92 a;

    public n92(o92 o92Var) {
        this.a = o92Var;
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
        o92 o92Var = this.a;
        if (i != 0 && (focusedEditTextOrNull = o92Var.K.getFocusedEditTextOrNull()) != null) {
            o92Var.R = focusedEditTextOrNull;
            o92Var.S = Math.max(0, focusedEditTextOrNull.getSelectionEnd());
        }
        o92Var.P = i != 0;
        o92Var.j0();
    }

    @Override // x34
    public final boolean k() {
        return false;
    }

    @Override // x34
    public final boolean l() {
        en9 m0 = this.a.m0();
        if (m0 == null || m0.length() == 0) {
            return false;
        }
        m0.dispatchKeyEvent(new KeyEvent(0, 67));
        return true;
    }

    @Override // x34
    public final void m(String str) {
        o92 o92Var = this.a;
        en9 m0 = o92Var.m0();
        if (m0 != null) {
            int n0 = o92Var.n0(m0);
            try {
                CharSequence m = yx3.m(str, m0.getPaint().getFontMetricsInt(), false, null, 0);
                m0.setText(m0.getText().insert(n0, m));
                int length = n0 + m.length();
                m0.setSelection(length, length);
                if (m0 == o92Var.R) {
                    o92Var.S = length;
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
    public final void w(long j, TLRPC.Document document, String str, boolean z) {
        o92 o92Var = this.a;
        en9 m0 = o92Var.m0();
        if (m0 != null) {
            int n0 = o92Var.n0(m0);
            try {
                if (str == null) {
                    str = "😀";
                }
                SpannableString spannableString = new SpannableString(str);
                um umVar = document != null ? new um(document, m0.getPaint().getFontMetricsInt()) : new um(j, m0.getPaint().getFontMetricsInt());
                umVar.cacheType = jm.f();
                spannableString.setSpan(umVar, 0, spannableString.length(), 33);
                m0.setText(m0.getText().insert(n0, spannableString));
                int length = n0 + spannableString.length();
                m0.setSelection(length, length);
                if (m0 == o92Var.R) {
                    o92Var.S = length;
                }
            } catch (Exception unused) {
            }
        }
    }

    @Override // x34
    public final boolean z() {
        return this.a.P;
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
    public final void v() {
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
    public final void s(ArrayList arrayList) {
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
