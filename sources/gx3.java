// default package

import android.text.SpannableString;
import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class gx3 implements n44 {
    public final /* synthetic */ jx3 a;

    public gx3(jx3 jx3Var) {
        this.a = jx3Var;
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
        jx3 jx3Var = this.a;
        if (jx3Var.b()) {
            jx3Var.y = i != 0;
            jx3Var.C();
            jwa jwaVar = jx3Var.f;
            if (jwaVar != null) {
                jwaVar.K();
            }
        }
    }

    @Override // n44
    public final boolean k() {
        return false;
    }

    @Override // n44
    public final boolean l() {
        cx3 cx3Var = this.a.a;
        if (cx3Var.length() == 0) {
            return false;
        }
        cx3Var.dispatchKeyEvent(new KeyEvent(0, 67));
        return true;
    }

    @Override // n44
    public final void m(String str) {
        cx3 cx3Var = this.a.a;
        int selectionEnd = cx3Var.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            CharSequence m = oy3.m(str, cx3Var.getPaint().getFontMetricsInt(), false, null, 0);
            cx3Var.setText(cx3Var.getText().insert(selectionEnd, m));
            int length = selectionEnd + m.length();
            cx3Var.setSelection(length, length);
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // n44
    public final void n() {
        jx3 jx3Var = this.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, jx3Var.M, jx3Var.getContext());
        String M0 = fi6.M0(2131752027, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = fi6.M0(2131752028, null);
        alertDialog$Builder.j(fi6.M0(2131752058, null), new ex3(this, (byte) 0));
        alertDialog$Builder.g(fi6.M0(2131752564, null), null);
        e eVar = jx3Var.h;
        if (eVar != null) {
            eVar.showDialog(deVar);
        } else {
            alertDialog$Builder.o();
        }
    }

    @Override // n44
    public final float o() {
        return 0.0f;
    }

    @Override // n44
    public final void p() {
        e eVar = this.a.h;
        if (eVar == null) {
            new ot8((e) new zv0(this, (byte) 2), 11, false).show();
        } else {
            eVar.showDialog(new ot8(eVar, 11, false));
        }
    }

    @Override // n44
    public final void w(long j, TLRPC.Document document, String str, boolean z) {
        jx3 jx3Var = this.a;
        cx3 cx3Var = jx3Var.a;
        int selectionEnd = cx3Var.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            SpannableString spannableString = new SpannableString(str);
            bn bnVar = document != null ? new bn(document, cx3Var.getPaint().getFontMetricsInt()) : new bn(j, cx3Var.getPaint().getFontMetricsInt());
            bnVar.cacheType = jx3Var.d.c;
            spannableString.setSpan(bnVar, 0, spannableString.length(), 33);
            cx3Var.setText(cx3Var.getText().insert(selectionEnd, spannableString));
            int length = selectionEnd + spannableString.length();
            cx3Var.setSelection(length, length);
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // n44
    public final boolean z() {
        return this.a.y;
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
    public final void s(ArrayList arrayList) {
    }

    @Override // n44
    public final void t() {
    }

    @Override // n44
    public final void v() {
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
