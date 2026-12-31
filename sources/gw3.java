// default package

import android.text.SpannableString;
import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class gw3 implements a34 {
    public final /* synthetic */ jw3 a;

    public gw3(jw3 jw3Var) {
        this.a = jw3Var;
    }

    @Override // a34
    public final boolean A() {
        return false;
    }

    @Override // a34
    public final long a() {
        return 0L;
    }

    @Override // a34
    public final boolean b() {
        return false;
    }

    @Override // a34
    public final int d() {
        return 0;
    }

    @Override // a34
    public final boolean e() {
        return false;
    }

    @Override // a34
    public final boolean g() {
        return false;
    }

    @Override // a34
    public final void h(int i) {
        jw3 jw3Var = this.a;
        if (jw3Var.b()) {
            jw3Var.y = i != 0;
            jw3Var.C();
            cqa cqaVar = jw3Var.f;
            if (cqaVar != null) {
                cqaVar.K();
            }
        }
    }

    @Override // a34
    public final boolean i() {
        return false;
    }

    @Override // a34
    public final boolean j() {
        dw3 dw3Var = this.a.a;
        if (dw3Var.length() == 0) {
            return false;
        }
        dw3Var.dispatchKeyEvent(new KeyEvent(0, 67));
        return true;
    }

    @Override // a34
    public final void k(String str) {
        dw3 dw3Var = this.a.a;
        int selectionEnd = dw3Var.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            CharSequence m = wx3.m(str, dw3Var.getPaint().getFontMetricsInt(), false, null, 0);
            dw3Var.setText(dw3Var.getText().insert(selectionEnd, m));
            int length = selectionEnd + m.length();
            dw3Var.setSelection(length, length);
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override // a34
    public final void m() {
        jw3 jw3Var = this.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, jw3Var.P, jw3Var.getContext());
        String M0 = rf6.M0(2131751991, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        bfVar.X = rf6.M0(2131751992, null);
        alertDialog$Builder.j(rf6.M0(2131752022, null), new et3(this, (byte) 2));
        alertDialog$Builder.g(rf6.M0(2131752532, null), null);
        e eVar = jw3Var.h;
        if (eVar != null) {
            eVar.showDialog(bfVar);
        } else {
            alertDialog$Builder.o();
        }
    }

    @Override // a34
    public final float n() {
        return 0.0f;
    }

    @Override // a34
    public final void o() {
        e eVar = this.a.h;
        if (eVar == null) {
            new gq8((e) new wv0(this, (byte) 2), 11, false).show();
        } else {
            eVar.showDialog(new gq8(eVar, 11, false));
        }
    }

    @Override // a34
    public final void u(long j, TLRPC.Document document, String str, boolean z) {
        jw3 jw3Var = this.a;
        dw3 dw3Var = jw3Var.a;
        int selectionEnd = dw3Var.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            SpannableString spannableString = new SpannableString(str);
            pn pnVar = document != null ? new pn(document, dw3Var.getPaint().getFontMetricsInt()) : new pn(j, dw3Var.getPaint().getFontMetricsInt());
            pnVar.cacheType = jw3Var.d.c;
            spannableString.setSpan(pnVar, 0, spannableString.length(), 33);
            dw3Var.setText(dw3Var.getText().insert(selectionEnd, spannableString));
            int length = selectionEnd + spannableString.length();
            dw3Var.setSelection(length, length);
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override // a34
    public final boolean y() {
        return this.a.y;
    }

    @Override // a34
    public final void r() {
    }

    @Override // a34
    public final void t() {
    }

    @Override // a34
    public final void f(edf edfVar) {
    }

    @Override // a34
    public final void l(szc szcVar) {
    }

    @Override // a34
    public final void p(int i) {
    }

    @Override // a34
    public final void q(ArrayList arrayList) {
    }

    @Override // a34
    public final void x(long j) {
    }

    @Override // a34
    public final void z(szc szcVar) {
    }

    @Override // a34
    public final void c(Object obj, Object obj2) {
    }

    @Override // a34
    public final void w(rzc rzcVar, q6c q6cVar, boolean z) {
    }

    @Override // a34
    public final void s(View view, Object obj, String str, Object obj2, boolean z, int i, int i2) {
    }

    @Override // a34
    public final void v(View view, TLRPC.Document document, String str, Object obj, v77 v77Var, boolean z, int i) {
    }
}
