// default package

import android.text.SpannableString;
import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class kx3 implements o44 {
    public final /* synthetic */ nx3 a;

    public kx3(nx3 nx3Var) {
        this.a = nx3Var;
    }

    @Override // o44
    public final boolean A() {
        return false;
    }

    @Override // o44
    public final long a() {
        return 0L;
    }

    @Override // o44
    public final boolean b() {
        return false;
    }

    @Override // o44
    public final boolean c() {
        return false;
    }

    @Override // o44
    public final int f() {
        return 0;
    }

    @Override // o44
    public final boolean h() {
        return false;
    }

    @Override // o44
    public final void j(int i) {
        nx3 nx3Var = this.a;
        if (nx3Var.b()) {
            nx3Var.y = i != 0;
            nx3Var.C();
            oya oyaVar = nx3Var.f;
            if (oyaVar != null) {
                oyaVar.K();
            }
        }
    }

    @Override // o44
    public final boolean k() {
        return false;
    }

    @Override // o44
    public final boolean l() {
        hx3 hx3Var = this.a.a;
        if (hx3Var.length() == 0) {
            return false;
        }
        hx3Var.dispatchKeyEvent(new KeyEvent(0, 67));
        return true;
    }

    @Override // o44
    public final void m(String str) {
        hx3 hx3Var = this.a.a;
        int selectionEnd = hx3Var.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            CharSequence m = sy3.m(str, hx3Var.getPaint().getFontMetricsInt(), false, null, 0);
            hx3Var.setText(hx3Var.getText().insert(selectionEnd, m));
            int length = selectionEnd + m.length();
            hx3Var.setSelection(length, length);
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // o44
    public final void n() {
        nx3 nx3Var = this.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, nx3Var.M, nx3Var.getContext());
        String M0 = wi6.M0(2131752024, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = wi6.M0(2131752025, null);
        alertDialog$Builder.j(wi6.M0(2131752055, null), new dx3(this, (byte) 1));
        alertDialog$Builder.g(wi6.M0(2131752564, null), null);
        e eVar = nx3Var.h;
        if (eVar != null) {
            eVar.showDialog(deVar);
        } else {
            alertDialog$Builder.o();
        }
    }

    @Override // o44
    public final float o() {
        return 0.0f;
    }

    @Override // o44
    public final void p() {
        e eVar = this.a.h;
        if (eVar == null) {
            new lv8((e) new vv0(this, (byte) 2), 11, false).show();
        } else {
            eVar.showDialog(new lv8(eVar, 11, false));
        }
    }

    @Override // o44
    public final void w(long j, TLRPC.Document document, String str, boolean z) {
        nx3 nx3Var = this.a;
        hx3 hx3Var = nx3Var.a;
        int selectionEnd = hx3Var.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            SpannableString spannableString = new SpannableString(str);
            bn bnVar = document != null ? new bn(document, hx3Var.getPaint().getFontMetricsInt()) : new bn(j, hx3Var.getPaint().getFontMetricsInt());
            bnVar.cacheType = nx3Var.d.c;
            spannableString.setSpan(bnVar, 0, spannableString.length(), 33);
            hx3Var.setText(hx3Var.getText().insert(selectionEnd, spannableString));
            int length = selectionEnd + spannableString.length();
            hx3Var.setSelection(length, length);
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // o44
    public final boolean z() {
        return this.a.y;
    }

    @Override // o44
    public final void t() {
    }

    @Override // o44
    public final void v() {
    }

    @Override // o44
    public final void g(djc djcVar) {
    }

    @Override // o44
    public final void i(TLRPC.StickerSetCovered stickerSetCovered) {
    }

    @Override // o44
    public final void q(TLRPC.StickerSetCovered stickerSetCovered) {
    }

    @Override // o44
    public final void r(int i) {
    }

    @Override // o44
    public final void s(ArrayList arrayList) {
    }

    @Override // o44
    public final void y(long j) {
    }

    @Override // o44
    public final void e(Object obj, Object obj2) {
    }

    @Override // o44
    public final void d(TLRPC.StickerSet stickerSet, TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override // o44
    public final void u(View view, Object obj, String str, Object obj2, boolean z, int i, int i2) {
    }

    @Override // o44
    public final void x(View view, TLRPC.Document document, String str, Object obj, bc7 bc7Var, boolean z, int i) {
    }
}
