// default package

import android.text.SpannableString;
import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class a82 implements y14 {
    public final /* synthetic */ b82 a;

    public a82(b82 b82Var) {
        this.a = b82Var;
    }

    @Override // y14
    public final boolean A() {
        return false;
    }

    @Override // y14
    public final long a() {
        return 0L;
    }

    @Override // y14
    public final boolean b() {
        return false;
    }

    @Override // y14
    public final boolean c() {
        return false;
    }

    @Override // y14
    public final int f() {
        return 0;
    }

    @Override // y14
    public final boolean h() {
        return false;
    }

    @Override // y14
    public final void j(int i) {
        mi9 focusedEditTextOrNull;
        b82 b82Var = this.a;
        if (i != 0 && (focusedEditTextOrNull = b82Var.r.getFocusedEditTextOrNull()) != null) {
            b82Var.G = focusedEditTextOrNull;
            b82Var.H = Math.max(0, focusedEditTextOrNull.getSelectionEnd());
        }
        b82Var.E = i != 0;
        b82Var.R();
    }

    @Override // y14
    public final boolean k() {
        return false;
    }

    @Override // y14
    public final boolean l() {
        mi9 U = this.a.U();
        if (U == null || U.length() == 0) {
            return false;
        }
        U.dispatchKeyEvent(new KeyEvent(0, 67));
        return true;
    }

    @Override // y14
    public final void m(String str) {
        b82 b82Var = this.a;
        mi9 U = b82Var.U();
        if (U != null) {
            int V = b82Var.V(U);
            try {
                CharSequence m = yv3.m(str, U.getPaint().getFontMetricsInt(), false, null, 0);
                U.setText(U.getText().insert(V, m));
                int length = V + m.length();
                U.setSelection(length, length);
                if (U == b82Var.G) {
                    b82Var.H = length;
                }
            } catch (Exception unused) {
            }
        }
    }

    @Override // y14
    public final float o() {
        return 0.0f;
    }

    @Override // y14
    public final void w(long j, TLRPC.Document document, String str, boolean z) {
        b82 b82Var = this.a;
        mi9 U = b82Var.U();
        if (U != null) {
            int V = b82Var.V(U);
            try {
                if (str == null) {
                    str = "😀";
                }
                SpannableString spannableString = new SpannableString(str);
                gm gmVar = document != null ? new gm(document, U.getPaint().getFontMetricsInt()) : new gm(j, U.getPaint().getFontMetricsInt());
                gmVar.cacheType = vl.f();
                spannableString.setSpan(gmVar, 0, spannableString.length(), 33);
                U.setText(U.getText().insert(V, spannableString));
                int length = V + spannableString.length();
                U.setSelection(length, length);
                if (U == b82Var.G) {
                    b82Var.H = length;
                }
            } catch (Exception unused) {
            }
        }
    }

    @Override // y14
    public final boolean z() {
        return this.a.E;
    }

    @Override // y14
    public final void n() {
    }

    @Override // y14
    public final void p() {
    }

    @Override // y14
    public final void t() {
    }

    @Override // y14
    public final void v() {
    }

    @Override // y14
    public final void g(t8c t8cVar) {
    }

    @Override // y14
    public final void i(TLRPC.StickerSetCovered stickerSetCovered) {
    }

    @Override // y14
    public final void q(TLRPC.StickerSetCovered stickerSetCovered) {
    }

    @Override // y14
    public final void r(int i) {
    }

    @Override // y14
    public final void s(ArrayList arrayList) {
    }

    @Override // y14
    public final void y(long j) {
    }

    @Override // y14
    public final void e(Object obj, Object obj2) {
    }

    @Override // y14
    public final void d(TLRPC.StickerSet stickerSet, TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override // y14
    public final void u(View view, Object obj, String str, Object obj2, boolean z, int i, int i2) {
    }

    @Override // y14
    public final void x(View view, TLRPC.Document document, String str, Object obj, u57 u57Var, boolean z, int i) {
    }
}
