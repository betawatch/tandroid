// default package

import android.text.SpannableString;
import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class jx3 implements q44 {
    public final /* synthetic */ mx3 a;

    public jx3(mx3 mx3Var) {
        this.a = mx3Var;
    }

    @Override // q44
    public final boolean A() {
        return false;
    }

    @Override // q44
    public final long a() {
        return 0L;
    }

    @Override // q44
    public final boolean b() {
        return false;
    }

    @Override // q44
    public final boolean c() {
        return false;
    }

    @Override // q44
    public final int f() {
        return 0;
    }

    @Override // q44
    public final boolean h() {
        return false;
    }

    @Override // q44
    public final void j(int i) {
        mx3 mx3Var = this.a;
        if (mx3Var.b()) {
            mx3Var.y = i != 0;
            mx3Var.C();
            nwa nwaVar = mx3Var.f;
            if (nwaVar != null) {
                nwaVar.K();
            }
        }
    }

    @Override // q44
    public final boolean k() {
        return false;
    }

    @Override // q44
    public final boolean l() {
        fx3 fx3Var = this.a.a;
        if (fx3Var.length() == 0) {
            return false;
        }
        fx3Var.dispatchKeyEvent(new KeyEvent(0, 67));
        return true;
    }

    @Override // q44
    public final void m(String str) {
        fx3 fx3Var = this.a.a;
        int selectionEnd = fx3Var.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            CharSequence m = ry3.m(str, fx3Var.getPaint().getFontMetricsInt(), false, null, 0);
            fx3Var.setText(fx3Var.getText().insert(selectionEnd, m));
            int length = selectionEnd + m.length();
            fx3Var.setSelection(length, length);
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override // q44
    public final void n() {
        mx3 mx3Var = this.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, mx3Var.M, mx3Var.getContext());
        String M0 = ii6.M0(2131752027, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = ii6.M0(2131752028, null);
        alertDialog$Builder.j(ii6.M0(2131752058, null), new hx3(this, (byte) 0));
        alertDialog$Builder.g(ii6.M0(2131752564, null), null);
        e eVar = mx3Var.h;
        if (eVar != null) {
            eVar.showDialog(deVar);
        } else {
            alertDialog$Builder.o();
        }
    }

    @Override // q44
    public final float o() {
        return 0.0f;
    }

    @Override // q44
    public final void p() {
        e eVar = this.a.h;
        if (eVar == null) {
            new st8((e) new zv0(this, (byte) 2), 11, false).show();
        } else {
            eVar.showDialog(new st8(eVar, 11, false));
        }
    }

    @Override // q44
    public final void w(long j, TLRPC.Document document, String str, boolean z) {
        mx3 mx3Var = this.a;
        fx3 fx3Var = mx3Var.a;
        int selectionEnd = fx3Var.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            SpannableString spannableString = new SpannableString(str);
            bn bnVar = document != null ? new bn(document, fx3Var.getPaint().getFontMetricsInt()) : new bn(j, fx3Var.getPaint().getFontMetricsInt());
            bnVar.cacheType = mx3Var.d.c;
            spannableString.setSpan(bnVar, 0, spannableString.length(), 33);
            fx3Var.setText(fx3Var.getText().insert(selectionEnd, spannableString));
            int length = selectionEnd + spannableString.length();
            fx3Var.setSelection(length, length);
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override // q44
    public final boolean z() {
        return this.a.y;
    }

    @Override // q44
    public final void g(mgc mgcVar) {
    }

    @Override // q44
    public final void i(TLRPC.StickerSetCovered stickerSetCovered) {
    }

    @Override // q44
    public final void q(TLRPC.StickerSetCovered stickerSetCovered) {
    }

    @Override // q44
    public final void r(int i) {
    }

    @Override // q44
    public final void s(ArrayList arrayList) {
    }

    @Override // q44
    public final void t() {
    }

    @Override // q44
    public final void v() {
    }

    @Override // q44
    public final void y(long j) {
    }

    @Override // q44
    public final void e(Object obj, Object obj2) {
    }

    @Override // q44
    public final void d(TLRPC.StickerSet stickerSet, TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override // q44
    public final void u(View view, Object obj, String str, Object obj2, boolean z, int i, int i2) {
    }

    @Override // q44
    public final void x(View view, TLRPC.Document document, String str, Object obj, xa7 xa7Var, boolean z, int i) {
    }
}
