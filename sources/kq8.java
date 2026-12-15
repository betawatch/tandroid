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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class kq8 implements p44 {
    public final /* synthetic */ qq8 a;

    public kq8(qq8 qq8Var) {
        this.a = qq8Var;
    }

    @Override // p44
    public final boolean A() {
        return false;
    }

    @Override // p44
    public final long a() {
        return 0L;
    }

    @Override // p44
    public final boolean b() {
        return false;
    }

    @Override // p44
    public final boolean c() {
        return false;
    }

    @Override // p44
    public final int f() {
        return 0;
    }

    @Override // p44
    public final boolean h() {
        return false;
    }

    @Override // p44
    public final void j(int i) {
        boolean z = i != 0;
        qq8 qq8Var = this.a;
        qq8Var.C0 = z;
        qq8Var.e.requestLayout();
    }

    @Override // p44
    public final boolean k() {
        return false;
    }

    @Override // p44
    public final boolean l() {
        EditTextBoldCursor editField = this.a.c0.getEditField();
        if (editField == null) {
            return false;
        }
        editField.dispatchKeyEvent(new KeyEvent(0, 67));
        return true;
    }

    @Override // p44
    public final void m(String str) {
        EditTextBoldCursor editField = this.a.c0.getEditField();
        if (editField == null) {
            return;
        }
        int selectionEnd = editField.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            CharSequence m = qy3.m(str, editField.getPaint().getFontMetricsInt(), false, null, 0);
            editField.setText(editField.getText().insert(selectionEnd, m));
            int length = selectionEnd + m.length();
            editField.setSelection(length, length);
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }

    @Override // p44
    public final void n() {
        yxb yxbVar;
        qq8 qq8Var = this.a;
        Activity parentActivity = qq8Var.getParentActivity();
        yxbVar = ((e) qq8Var).resourceProvider;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, yxbVar, parentActivity);
        String M0 = hi6.M0(2131752027, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = hi6.M0(2131752028, null);
        alertDialog$Builder.j(hi6.M0(2131752058, null), new x78(this, (byte) 10));
        alertDialog$Builder.g(hi6.M0(2131752564, null), null);
        alertDialog$Builder.o();
    }

    @Override // p44
    public final float o() {
        return 0.0f;
    }

    @Override // p44
    public final void w(long j, TLRPC.Document document, String str, boolean z) {
        qq8 qq8Var = this.a;
        EditTextBoldCursor editField = qq8Var.c0.getEditField();
        if (editField == null) {
            return;
        }
        int selectionEnd = editField.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            SpannableString spannableString = new SpannableString(str);
            bn bnVar = document != null ? new bn(document, editField.getPaint().getFontMetricsInt()) : new bn(j, editField.getPaint().getFontMetricsInt());
            bnVar.cacheType = qq8Var.S.c;
            spannableString.setSpan(bnVar, 0, spannableString.length(), 33);
            editField.setText(editField.getText().insert(selectionEnd, spannableString));
            int length = selectionEnd + spannableString.length();
            editField.setSelection(length, length);
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }

    @Override // p44
    public final boolean z() {
        return this.a.C0;
    }

    @Override // p44
    public final void g(kgc kgcVar) {
    }

    @Override // p44
    public final void i(TLRPC.StickerSetCovered stickerSetCovered) {
    }

    @Override // p44
    public final void p() {
    }

    @Override // p44
    public final void q(TLRPC.StickerSetCovered stickerSetCovered) {
    }

    @Override // p44
    public final void r(int i) {
    }

    @Override // p44
    public final void s(ArrayList arrayList) {
    }

    @Override // p44
    public final void t() {
    }

    @Override // p44
    public final void v() {
    }

    @Override // p44
    public final void y(long j) {
    }

    @Override // p44
    public final void e(Object obj, Object obj2) {
    }

    @Override // p44
    public final void d(TLRPC.StickerSet stickerSet, TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override // p44
    public final void u(View view, Object obj, String str, Object obj2, boolean z, int i, int i2) {
    }

    @Override // p44
    public final void x(View view, TLRPC.Document document, String str, Object obj, wa7 wa7Var, boolean z, int i) {
    }
}
