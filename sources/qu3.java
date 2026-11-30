// default package

import android.text.SpannableString;
import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class qu3 implements y14 {
    public final /* synthetic */ su3 a;

    public qu3(su3 su3Var) {
        this.a = su3Var;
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
        su3 su3Var = this.a;
        if (su3Var.b()) {
            su3Var.y = i != 0;
            su3Var.y();
            jpa jpaVar = su3Var.f;
            if (jpaVar != null) {
                jpaVar.R();
            }
        }
    }

    @Override // y14
    public final boolean k() {
        return false;
    }

    @Override // y14
    public final boolean l() {
        mu3 mu3Var = this.a.a;
        if (mu3Var.length() == 0) {
            return false;
        }
        mu3Var.dispatchKeyEvent(new KeyEvent(0, 67));
        return true;
    }

    @Override // y14
    public final void m(String str) {
        mu3 mu3Var = this.a.a;
        int selectionEnd = mu3Var.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            CharSequence m = yv3.m(str, mu3Var.getPaint().getFontMetricsInt(), false, null, 0);
            mu3Var.setText(mu3Var.getText().insert(selectionEnd, m));
            int length = selectionEnd + m.length();
            mu3Var.setSelection(length, length);
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override // y14
    public final void n() {
        su3 su3Var = this.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, su3Var.N, su3Var.getContext());
        String M0 = sc6.M0(2131752025, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        hdVar.U = sc6.M0(2131752026, null);
        alertDialog$Builder.j(sc6.M0(2131752056, null), new ou3(this, (byte) 0));
        alertDialog$Builder.g(sc6.M0(2131752562, null), null);
        e eVar = su3Var.h;
        if (eVar != null) {
            eVar.showDialog(hdVar);
        } else {
            alertDialog$Builder.o();
        }
    }

    @Override // y14
    public final float o() {
        return 0.0f;
    }

    @Override // y14
    public final void p() {
        e eVar = this.a.h;
        if (eVar == null) {
            new an8((e) new qu0(this, (byte) 2), 11, false).show();
        } else {
            eVar.showDialog(new an8(eVar, 11, false));
        }
    }

    @Override // y14
    public final void w(long j, TLRPC.Document document, String str, boolean z) {
        su3 su3Var = this.a;
        mu3 mu3Var = su3Var.a;
        int selectionEnd = mu3Var.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            SpannableString spannableString = new SpannableString(str);
            gm gmVar = document != null ? new gm(document, mu3Var.getPaint().getFontMetricsInt()) : new gm(j, mu3Var.getPaint().getFontMetricsInt());
            gmVar.cacheType = su3Var.d.c;
            spannableString.setSpan(gmVar, 0, spannableString.length(), 33);
            mu3Var.setText(mu3Var.getText().insert(selectionEnd, spannableString));
            int length = selectionEnd + spannableString.length();
            mu3Var.setSelection(length, length);
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override // y14
    public final boolean z() {
        return this.a.y;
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
