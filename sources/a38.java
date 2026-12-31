// default package

import android.text.SpannableString;
import android.text.Spanned;
import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class a38 implements a34 {
    public final /* synthetic */ g38 a;

    public a38(g38 g38Var) {
        this.a = g38Var;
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
    public final boolean i() {
        return false;
    }

    @Override // a34
    public final boolean j() {
        kw3 editText = ((rse) this.a.n0).getEditText();
        if (editText == null || editText.length() == 0) {
            return false;
        }
        editText.dispatchKeyEvent(new KeyEvent(0, 67));
        return true;
    }

    @Override // a34
    public final void k(String str) {
        rse rseVar;
        kw3 editText;
        tx3[] tx3VarArr;
        p54 p54Var = this.a.n0;
        if (!(p54Var instanceof rse) || (editText = (rseVar = (rse) p54Var).getEditText()) == null) {
            return;
        }
        int selectionEnd = editText.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            CharSequence m = wx3.m(str, rseVar.getFontMetricsInt(), false, null, 0);
            if ((m instanceof Spanned) && (tx3VarArr = (tx3[]) ((Spanned) m).getSpans(0, m.length(), tx3.class)) != null) {
                for (tx3 tx3Var : tx3VarArr) {
                    tx3Var.b = 0.85f;
                }
            }
            editText.setText(editText.getText().insert(selectionEnd, m));
            int length = selectionEnd + m.length();
            editText.setSelection(length, length);
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override // a34
    public final void m() {
        g38 g38Var = this.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, g38Var.m1, g38Var.getContext());
        String M0 = rf6.M0(2131751991, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        bfVar.X = rf6.M0(2131751992, null);
        alertDialog$Builder.j(rf6.M0(2131752022, null), new kv7(this, (byte) 7));
        alertDialog$Builder.g(rf6.M0(2131752532, null), null);
        alertDialog$Builder.o();
    }

    @Override // a34
    public final float n() {
        return 0.0f;
    }

    @Override // a34
    public final void u(long j, TLRPC.Document document, String str, boolean z) {
        pn pnVar;
        kw3 editText = ((rse) this.a.n0).getEditText();
        if (editText == null) {
            return;
        }
        int selectionEnd = editText.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            SpannableString spannableString = new SpannableString(str);
            if (document != null) {
                pnVar = new pn(document.id, 1.0f, editText.getPaint().getFontMetricsInt());
                pnVar.document = document;
            } else {
                pnVar = new pn(j, 1.0f, editText.getPaint().getFontMetricsInt());
            }
            spannableString.setSpan(pnVar, 0, spannableString.length(), 33);
            editText.setText(editText.getText().insert(selectionEnd, spannableString));
            int length = selectionEnd + spannableString.length();
            editText.setSelection(length, length);
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override // a34
    public final boolean y() {
        return false;
    }

    @Override // a34
    public final void o() {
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
    public final void h(int i) {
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
