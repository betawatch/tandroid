// default package

import android.text.SpannableString;
import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ov3 implements u24 {
    public final /* synthetic */ qv3 a;

    public ov3(qv3 qv3Var) {
        this.a = qv3Var;
    }

    @Override // u24
    public final boolean A() {
        return false;
    }

    @Override // u24
    public final long a() {
        return 0L;
    }

    @Override // u24
    public final boolean b() {
        return false;
    }

    @Override // u24
    public final boolean c() {
        return false;
    }

    @Override // u24
    public final int f() {
        return 0;
    }

    @Override // u24
    public final boolean h() {
        return false;
    }

    @Override // u24
    public final void j(int i) {
        qv3 qv3Var = this.a;
        if (qv3Var.b()) {
            qv3Var.y = i != 0;
            qv3Var.y();
            rpa rpaVar = qv3Var.f;
            if (rpaVar != null) {
                rpaVar.R();
            }
        }
    }

    @Override // u24
    public final boolean k() {
        return false;
    }

    @Override // u24
    public final boolean l() {
        lv3 lv3Var = this.a.a;
        if (lv3Var.length() == 0) {
            return false;
        }
        lv3Var.dispatchKeyEvent(new KeyEvent(0, 67));
        return true;
    }

    @Override // u24
    public final void m(String str) {
        lv3 lv3Var = this.a.a;
        int selectionEnd = lv3Var.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            CharSequence m = uw3.m(str, lv3Var.getPaint().getFontMetricsInt(), false, null, 0);
            lv3Var.setText(lv3Var.getText().insert(selectionEnd, m));
            int length = selectionEnd + m.length();
            lv3Var.setSelection(length, length);
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override // u24
    public final void n() {
        qv3 qv3Var = this.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, qv3Var.N, qv3Var.getContext());
        String M0 = nd6.M0(2131752001, null);
        ie ieVar = alertDialog$Builder.a;
        ieVar.S = M0;
        ieVar.U = nd6.M0(2131752002, null);
        alertDialog$Builder.j(nd6.M0(2131752032, null), new ks3(this, (byte) 2));
        alertDialog$Builder.g(nd6.M0(2131752538, null), null);
        e eVar = qv3Var.h;
        if (eVar != null) {
            eVar.showDialog(ieVar);
        } else {
            alertDialog$Builder.o();
        }
    }

    @Override // u24
    public final float o() {
        return 0.0f;
    }

    @Override // u24
    public final void p() {
        e eVar = this.a.h;
        if (eVar == null) {
            new jn8((e) new qv0(this, (byte) 2), 11, false).show();
        } else {
            eVar.showDialog(new jn8(eVar, 11, false));
        }
    }

    @Override // u24
    public final void w(long j, TLRPC.Document document, String str, boolean z) {
        qv3 qv3Var = this.a;
        lv3 lv3Var = qv3Var.a;
        int selectionEnd = lv3Var.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            SpannableString spannableString = new SpannableString(str);
            hn hnVar = document != null ? new hn(document, lv3Var.getPaint().getFontMetricsInt()) : new hn(j, lv3Var.getPaint().getFontMetricsInt());
            hnVar.cacheType = qv3Var.d.c;
            spannableString.setSpan(hnVar, 0, spannableString.length(), 33);
            lv3Var.setText(lv3Var.getText().insert(selectionEnd, spannableString));
            int length = selectionEnd + spannableString.length();
            lv3Var.setSelection(length, length);
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override // u24
    public final boolean z() {
        return this.a.y;
    }

    @Override // u24
    public final void t() {
    }

    @Override // u24
    public final void v() {
    }

    @Override // u24
    public final void g(e9c e9cVar) {
    }

    @Override // u24
    public final void i(TLRPC.StickerSetCovered stickerSetCovered) {
    }

    @Override // u24
    public final void q(TLRPC.StickerSetCovered stickerSetCovered) {
    }

    @Override // u24
    public final void r(int i) {
    }

    @Override // u24
    public final void s(ArrayList arrayList) {
    }

    @Override // u24
    public final void y(long j) {
    }

    @Override // u24
    public final void e(Object obj, Object obj2) {
    }

    @Override // u24
    public final void d(TLRPC.StickerSet stickerSet, TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override // u24
    public final void u(View view, Object obj, String str, Object obj2, boolean z, int i, int i2) {
    }

    @Override // u24
    public final void x(View view, TLRPC.Document document, String str, Object obj, o67 o67Var, boolean z, int i) {
    }
}
