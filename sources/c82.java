// default package

import android.text.SpannableString;
import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class c82 implements n44 {
    public final /* synthetic */ v82 a;

    public c82(v82 v82Var) {
        this.a = v82Var;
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
        boolean z = i != 0;
        v82 v82Var = this.a;
        v82Var.t1 = z;
        v82Var.d.y2.requestLayout();
    }

    @Override // n44
    public final boolean k() {
        return false;
    }

    @Override // n44
    public final boolean l() {
        EditTextBoldCursor editField;
        qq8 qq8Var = this.a.s1;
        if (qq8Var == null || (editField = qq8Var.getEditField()) == null) {
            return false;
        }
        editField.dispatchKeyEvent(new KeyEvent(0, 67));
        return true;
    }

    @Override // n44
    public final void m(String str) {
        EditTextBoldCursor editField;
        qq8 qq8Var = this.a.s1;
        if (qq8Var == null || (editField = qq8Var.getEditField()) == null) {
            return;
        }
        int selectionEnd = editField.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            CharSequence m = oy3.m(str, editField.getPaint().getFontMetricsInt(), false, null, 0);
            editField.setText(editField.getText().insert(selectionEnd, m));
            int length = selectionEnd + m.length();
            editField.setSelection(length, length);
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // n44
    public final void n() {
        v82 v82Var = this.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, v82Var.c, v82Var.getContext());
        String M0 = fi6.M0(2131752027, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = fi6.M0(2131752028, null);
        alertDialog$Builder.j(fi6.M0(2131752058, null), new ff1(this, (byte) 18));
        alertDialog$Builder.g(fi6.M0(2131752564, null), null);
        alertDialog$Builder.o();
    }

    @Override // n44
    public final float o() {
        return 0.0f;
    }

    @Override // n44
    public final void w(long j, TLRPC.Document document, String str, boolean z) {
        EditTextBoldCursor editField;
        qq8 qq8Var = this.a.s1;
        if (qq8Var == null || (editField = qq8Var.getEditField()) == null) {
            return;
        }
        int selectionEnd = editField.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            SpannableString spannableString = new SpannableString(str);
            bn bnVar = document != null ? new bn(document, editField.getPaint().getFontMetricsInt()) : new bn(j, editField.getPaint().getFontMetricsInt());
            bnVar.cacheType = 3;
            spannableString.setSpan(bnVar, 0, spannableString.length(), 33);
            editField.setText(editField.getText().insert(selectionEnd, spannableString));
            int length = selectionEnd + spannableString.length();
            editField.setSelection(length, length);
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // n44
    public final boolean z() {
        return this.a.t1;
    }

    @Override // n44
    public final void g(dgc dgcVar) {
    }

    @Override // n44
    public final void i(TLRPC.StickerSetCovered stickerSetCovered) {
    }

    @Override // n44
    public final void p() {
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
