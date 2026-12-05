// default package

import android.text.SpannableString;
import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class mw3 implements t34 {
    public final /* synthetic */ pw3 a;

    public mw3(pw3 pw3Var) {
        this.a = pw3Var;
    }

    @Override // t34
    public final boolean A() {
        return false;
    }

    @Override // t34
    public final long a() {
        return 0L;
    }

    @Override // t34
    public final boolean b() {
        return false;
    }

    @Override // t34
    public final boolean c() {
        return false;
    }

    @Override // t34
    public final int f() {
        return 0;
    }

    @Override // t34
    public final boolean h() {
        return false;
    }

    @Override // t34
    public final void j(int i) {
        pw3 pw3Var = this.a;
        if (pw3Var.b()) {
            pw3Var.y = i != 0;
            pw3Var.C();
            bua buaVar = pw3Var.f;
            if (buaVar != null) {
                buaVar.S();
            }
        }
    }

    @Override // t34
    public final boolean k() {
        return false;
    }

    @Override // t34
    public final boolean l() {
        iw3 iw3Var = this.a.a;
        if (iw3Var.length() == 0) {
            return false;
        }
        iw3Var.dispatchKeyEvent(new KeyEvent(0, 67));
        return true;
    }

    @Override // t34
    public final void m(String str) {
        iw3 iw3Var = this.a.a;
        int selectionEnd = iw3Var.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            CharSequence m = ux3.m(str, iw3Var.getPaint().getFontMetricsInt(), false, null, 0);
            iw3Var.setText(iw3Var.getText().insert(selectionEnd, m));
            int length = selectionEnd + m.length();
            iw3Var.setSelection(length, length);
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    @Override // t34
    public final void n() {
        pw3 pw3Var = this.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, pw3Var.M, pw3Var.getContext());
        String M0 = ag6.M0(2131752025, null);
        qd qdVar = alertDialog$Builder.a;
        qdVar.S = M0;
        qdVar.U = ag6.M0(2131752026, null);
        alertDialog$Builder.j(ag6.M0(2131752056, null), new kw3(this, (byte) 0));
        alertDialog$Builder.g(ag6.M0(2131752562, null), null);
        e eVar = pw3Var.h;
        if (eVar != null) {
            eVar.showDialog(qdVar);
        } else {
            alertDialog$Builder.o();
        }
    }

    @Override // t34
    public final float o() {
        return 0.0f;
    }

    @Override // t34
    public final void p() {
        e eVar = this.a.h;
        if (eVar == null) {
            new mr8((e) new pv0(this, (byte) 2), 11, false).show();
        } else {
            eVar.showDialog(new mr8(eVar, 11, false));
        }
    }

    @Override // t34
    public final void w(long j, TLRPC.Document document, String str, boolean z) {
        pw3 pw3Var = this.a;
        iw3 iw3Var = pw3Var.a;
        int selectionEnd = iw3Var.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            SpannableString spannableString = new SpannableString(str);
            pm pmVar = document != null ? new pm(document, iw3Var.getPaint().getFontMetricsInt()) : new pm(j, iw3Var.getPaint().getFontMetricsInt());
            pmVar.cacheType = pw3Var.d.c;
            spannableString.setSpan(pmVar, 0, spannableString.length(), 33);
            iw3Var.setText(iw3Var.getText().insert(selectionEnd, spannableString));
            int length = selectionEnd + spannableString.length();
            iw3Var.setSelection(length, length);
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    @Override // t34
    public final boolean z() {
        return this.a.y;
    }

    @Override // t34
    public final void g(qdc qdcVar) {
    }

    @Override // t34
    public final void i(TLRPC.StickerSetCovered stickerSetCovered) {
    }

    @Override // t34
    public final void q(TLRPC.StickerSetCovered stickerSetCovered) {
    }

    @Override // t34
    public final void r(int i) {
    }

    @Override // t34
    public final void s(ArrayList arrayList) {
    }

    @Override // t34
    public final void t() {
    }

    @Override // t34
    public final void v() {
    }

    @Override // t34
    public final void y(long j) {
    }

    @Override // t34
    public final void e(Object obj, Object obj2) {
    }

    @Override // t34
    public final void d(TLRPC.StickerSet stickerSet, TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override // t34
    public final void u(View view, Object obj, String str, Object obj2, boolean z, int i, int i2) {
    }

    @Override // t34
    public final void x(View view, TLRPC.Document document, String str, Object obj, a97 a97Var, boolean z, int i) {
    }
}
