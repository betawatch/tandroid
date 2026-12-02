// default package

import android.text.SpannableString;
import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class kw3 implements s34 {
    public final /* synthetic */ nw3 a;

    public kw3(nw3 nw3Var) {
        this.a = nw3Var;
    }

    @Override // s34
    public final boolean A() {
        return false;
    }

    @Override // s34
    public final long a() {
        return 0L;
    }

    @Override // s34
    public final boolean b() {
        return false;
    }

    @Override // s34
    public final boolean c() {
        return false;
    }

    @Override // s34
    public final int f() {
        return 0;
    }

    @Override // s34
    public final boolean h() {
        return false;
    }

    @Override // s34
    public final void j(int i) {
        nw3 nw3Var = this.a;
        if (nw3Var.b()) {
            nw3Var.y = i != 0;
            nw3Var.C();
            psa psaVar = nw3Var.f;
            if (psaVar != null) {
                psaVar.S();
            }
        }
    }

    @Override // s34
    public final boolean k() {
        return false;
    }

    @Override // s34
    public final boolean l() {
        gw3 gw3Var = this.a.a;
        if (gw3Var.length() == 0) {
            return false;
        }
        gw3Var.dispatchKeyEvent(new KeyEvent(0, 67));
        return true;
    }

    @Override // s34
    public final void m(String str) {
        gw3 gw3Var = this.a.a;
        int selectionEnd = gw3Var.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            CharSequence m = sx3.m(str, gw3Var.getPaint().getFontMetricsInt(), false, null, 0);
            gw3Var.setText(gw3Var.getText().insert(selectionEnd, m));
            int length = selectionEnd + m.length();
            gw3Var.setSelection(length, length);
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override // s34
    public final void n() {
        nw3 nw3Var = this.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, nw3Var.M, nw3Var.getContext());
        String M0 = pf6.M0(2131752025, null);
        pd pdVar = alertDialog$Builder.a;
        pdVar.S = M0;
        pdVar.U = pf6.M0(2131752026, null);
        alertDialog$Builder.j(pf6.M0(2131752056, null), new iw3(this, (byte) 0));
        alertDialog$Builder.g(pf6.M0(2131752562, null), null);
        e eVar = nw3Var.h;
        if (eVar != null) {
            eVar.showDialog(pdVar);
        } else {
            alertDialog$Builder.o();
        }
    }

    @Override // s34
    public final float o() {
        return 0.0f;
    }

    @Override // s34
    public final void p() {
        e eVar = this.a.h;
        if (eVar == null) {
            new dq8((e) new ov0(this, (byte) 2), 11, false).show();
        } else {
            eVar.showDialog(new dq8(eVar, 11, false));
        }
    }

    @Override // s34
    public final void w(long j, TLRPC.Document document, String str, boolean z) {
        nw3 nw3Var = this.a;
        gw3 gw3Var = nw3Var.a;
        int selectionEnd = gw3Var.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            SpannableString spannableString = new SpannableString(str);
            om omVar = document != null ? new om(document, gw3Var.getPaint().getFontMetricsInt()) : new om(j, gw3Var.getPaint().getFontMetricsInt());
            omVar.cacheType = nw3Var.d.c;
            spannableString.setSpan(omVar, 0, spannableString.length(), 33);
            gw3Var.setText(gw3Var.getText().insert(selectionEnd, spannableString));
            int length = selectionEnd + spannableString.length();
            gw3Var.setSelection(length, length);
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override // s34
    public final boolean z() {
        return this.a.y;
    }

    @Override // s34
    public final void g(bcc bccVar) {
    }

    @Override // s34
    public final void i(TLRPC.StickerSetCovered stickerSetCovered) {
    }

    @Override // s34
    public final void q(TLRPC.StickerSetCovered stickerSetCovered) {
    }

    @Override // s34
    public final void r(int i) {
    }

    @Override // s34
    public final void s(ArrayList arrayList) {
    }

    @Override // s34
    public final void t() {
    }

    @Override // s34
    public final void v() {
    }

    @Override // s34
    public final void y(long j) {
    }

    @Override // s34
    public final void e(Object obj, Object obj2) {
    }

    @Override // s34
    public final void d(TLRPC.StickerSet stickerSet, TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override // s34
    public final void u(View view, Object obj, String str, Object obj2, boolean z, int i, int i2) {
    }

    @Override // s34
    public final void x(View view, TLRPC.Document document, String str, Object obj, p87 p87Var, boolean z, int i) {
    }
}
