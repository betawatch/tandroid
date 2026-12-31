// default package

import android.text.SpannableString;
import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class r62 implements a34 {
    public final /* synthetic */ i72 a;

    public r62(i72 i72Var) {
        this.a = i72Var;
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
        boolean z = i != 0;
        i72 i72Var = this.a;
        i72Var.w1 = z;
        i72Var.d.B2.requestLayout();
    }

    @Override // a34
    public final boolean i() {
        return false;
    }

    @Override // a34
    public final boolean j() {
        EditTextBoldCursor editField;
        in8 in8Var = this.a.v1;
        if (in8Var == null || (editField = in8Var.getEditField()) == null) {
            return false;
        }
        editField.dispatchKeyEvent(new KeyEvent(0, 67));
        return true;
    }

    @Override // a34
    public final void k(String str) {
        EditTextBoldCursor editField;
        in8 in8Var = this.a.v1;
        if (in8Var == null || (editField = in8Var.getEditField()) == null) {
            return;
        }
        int selectionEnd = editField.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            CharSequence m = wx3.m(str, editField.getPaint().getFontMetricsInt(), false, null, 0);
            editField.setText(editField.getText().insert(selectionEnd, m));
            int length = selectionEnd + m.length();
            editField.setSelection(length, length);
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override // a34
    public final void m() {
        i72 i72Var = this.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, i72Var.c, i72Var.getContext());
        String M0 = rf6.M0(2131751991, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        bfVar.X = rf6.M0(2131751992, null);
        alertDialog$Builder.j(rf6.M0(2131752022, null), new xc1(this, (byte) 20));
        alertDialog$Builder.g(rf6.M0(2131752532, null), null);
        alertDialog$Builder.o();
    }

    @Override // a34
    public final float n() {
        return 0.0f;
    }

    @Override // a34
    public final void u(long j, TLRPC.Document document, String str, boolean z) {
        EditTextBoldCursor editField;
        in8 in8Var = this.a.v1;
        if (in8Var == null || (editField = in8Var.getEditField()) == null) {
            return;
        }
        int selectionEnd = editField.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            SpannableString spannableString = new SpannableString(str);
            pn pnVar = document != null ? new pn(document, editField.getPaint().getFontMetricsInt()) : new pn(j, editField.getPaint().getFontMetricsInt());
            pnVar.cacheType = 3;
            spannableString.setSpan(pnVar, 0, spannableString.length(), 33);
            editField.setText(editField.getText().insert(selectionEnd, spannableString));
            int length = selectionEnd + spannableString.length();
            editField.setSelection(length, length);
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override // a34
    public final boolean y() {
        return this.a.w1;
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
