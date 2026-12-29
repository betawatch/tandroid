// default package

import android.app.Activity;
import android.text.SpannableString;
import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ur8 implements w44 {
    public final /* synthetic */ as8 a;

    public ur8(as8 as8Var) {
        this.a = as8Var;
    }

    @Override // w44
    public final boolean A() {
        return false;
    }

    @Override // w44
    public final long a() {
        return 0L;
    }

    @Override // w44
    public final boolean b() {
        return false;
    }

    @Override // w44
    public final int d() {
        return 0;
    }

    @Override // w44
    public final boolean e() {
        return false;
    }

    @Override // w44
    public final boolean g() {
        return false;
    }

    @Override // w44
    public final void h(int i) {
        boolean z = i != 0;
        as8 as8Var = this.a;
        as8Var.F0 = z;
        as8Var.e.requestLayout();
    }

    @Override // w44
    public final boolean i() {
        return false;
    }

    @Override // w44
    public final boolean j() {
        EditTextBoldCursor editField = this.a.f0.getEditField();
        if (editField == null) {
            return false;
        }
        editField.dispatchKeyEvent(new KeyEvent(0, 67));
        return true;
    }

    @Override // w44
    public final void k(String str) {
        EditTextBoldCursor editField = this.a.f0.getEditField();
        if (editField == null) {
            return;
        }
        int selectionEnd = editField.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            CharSequence m = oz3.m(str, editField.getPaint().getFontMetricsInt(), false, null, 0);
            editField.setText(editField.getText().insert(selectionEnd, m));
            int length = selectionEnd + m.length();
            editField.setSelection(length, length);
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override // w44
    public final void n() {
        ule uleVar;
        as8 as8Var = this.a;
        Activity parentActivity = as8Var.getParentActivity();
        uleVar = ((e) as8Var).resourceProvider;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, uleVar, parentActivity);
        String M0 = fj6.M0(2131751991, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        zeVar.X = fj6.M0(2131751992, null);
        alertDialog$Builder.j(fj6.M0(2131752022, null), new c18(this, (byte) 18));
        alertDialog$Builder.g(fj6.M0(2131752532, null), null);
        alertDialog$Builder.o();
    }

    @Override // w44
    public final float o() {
        return 0.0f;
    }

    @Override // w44
    public final void v(long j, TLRPC.Document document, String str, boolean z) {
        as8 as8Var = this.a;
        EditTextBoldCursor editField = as8Var.f0.getEditField();
        if (editField == null) {
            return;
        }
        int selectionEnd = editField.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            SpannableString spannableString = new SpannableString(str);
            nn nnVar = document != null ? new nn(document, editField.getPaint().getFontMetricsInt()) : new nn(j, editField.getPaint().getFontMetricsInt());
            nnVar.cacheType = as8Var.V.c;
            spannableString.setSpan(nnVar, 0, spannableString.length(), 33);
            editField.setText(editField.getText().insert(selectionEnd, spannableString));
            int length = selectionEnd + spannableString.length();
            editField.setSelection(length, length);
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override // w44
    public final boolean y() {
        return this.a.F0;
    }

    @Override // w44
    public final void p() {
    }

    @Override // w44
    public final void s() {
    }

    @Override // w44
    public final void u() {
    }

    @Override // w44
    public final void f(y4f y4fVar) {
    }

    @Override // w44
    public final void m(juc jucVar) {
    }

    @Override // w44
    public final void q(int i) {
    }

    @Override // w44
    public final void r(ArrayList arrayList) {
    }

    @Override // w44
    public final void x(long j) {
    }

    @Override // w44
    public final void z(juc jucVar) {
    }

    @Override // w44
    public final void c(Object obj, Object obj2) {
    }

    @Override // w44
    public final void l(TLRPC.StickerSet stickerSet, oac oacVar, boolean z) {
    }

    @Override // w44
    public final void t(View view, Object obj, String str, Object obj2, boolean z, int i, int i2) {
    }

    @Override // w44
    public final void w(View view, TLRPC.Document document, String str, Object obj, yb7 yb7Var, boolean z, int i) {
    }
}
