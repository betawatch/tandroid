// default package

import android.text.SpannableString;
import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class lw3 implements t34 {
    public final /* synthetic */ ow3 a;

    public lw3(ow3 ow3Var) {
        this.a = ow3Var;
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
        ow3 ow3Var = this.a;
        if (ow3Var.b()) {
            ow3Var.y = i != 0;
            ow3Var.C();
            psa psaVar = ow3Var.f;
            if (psaVar != null) {
                psaVar.S();
            }
        }
    }

    @Override // t34
    public final boolean k() {
        return false;
    }

    @Override // t34
    public final boolean l() {
        hw3 hw3Var = this.a.a;
        if (hw3Var.length() == 0) {
            return false;
        }
        hw3Var.dispatchKeyEvent(new KeyEvent(0, 67));
        return true;
    }

    @Override // t34
    public final void m(String str) {
        hw3 hw3Var = this.a.a;
        int selectionEnd = hw3Var.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            CharSequence m = tx3.m(str, hw3Var.getPaint().getFontMetricsInt(), false, null, 0);
            hw3Var.setText(hw3Var.getText().insert(selectionEnd, m));
            int length = selectionEnd + m.length();
            hw3Var.setSelection(length, length);
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override // t34
    public final void n() {
        ow3 ow3Var = this.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ow3Var.M, ow3Var.getContext());
        String M0 = qf6.M0(2131752025, null);
        qd qdVar = alertDialog$Builder.a;
        qdVar.S = M0;
        qdVar.U = qf6.M0(2131752026, null);
        alertDialog$Builder.j(qf6.M0(2131752056, null), new jw3(this, (byte) 0));
        alertDialog$Builder.g(qf6.M0(2131752562, null), null);
        e eVar = ow3Var.h;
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
            new dq8((e) new pv0(this, (byte) 2), 11, false).show();
        } else {
            eVar.showDialog(new dq8(eVar, 11, false));
        }
    }

    @Override // t34
    public final void w(long j, TLRPC.Document document, String str, boolean z) {
        ow3 ow3Var = this.a;
        hw3 hw3Var = ow3Var.a;
        int selectionEnd = hw3Var.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            SpannableString spannableString = new SpannableString(str);
            pm pmVar = document != null ? new pm(document, hw3Var.getPaint().getFontMetricsInt()) : new pm(j, hw3Var.getPaint().getFontMetricsInt());
            pmVar.cacheType = ow3Var.d.c;
            spannableString.setSpan(pmVar, 0, spannableString.length(), 33);
            hw3Var.setText(hw3Var.getText().insert(selectionEnd, spannableString));
            int length = selectionEnd + spannableString.length();
            hw3Var.setSelection(length, length);
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override // t34
    public final boolean z() {
        return this.a.y;
    }

    @Override // t34
    public final void g(bcc bccVar) {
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
    public final void x(View view, TLRPC.Document document, String str, Object obj, q87 q87Var, boolean z, int i) {
    }
}
