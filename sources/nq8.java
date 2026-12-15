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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class nq8 implements q44 {
    public final /* synthetic */ tq8 a;

    public nq8(tq8 tq8Var) {
        this.a = tq8Var;
    }

    @Override // q44
    public final boolean A() {
        return false;
    }

    @Override // q44
    public final long a() {
        return 0L;
    }

    @Override // q44
    public final boolean b() {
        return false;
    }

    @Override // q44
    public final boolean c() {
        return false;
    }

    @Override // q44
    public final int f() {
        return 0;
    }

    @Override // q44
    public final boolean h() {
        return false;
    }

    @Override // q44
    public final void j(int i) {
        boolean z = i != 0;
        tq8 tq8Var = this.a;
        tq8Var.C0 = z;
        tq8Var.e.requestLayout();
    }

    @Override // q44
    public final boolean k() {
        return false;
    }

    @Override // q44
    public final boolean l() {
        EditTextBoldCursor editField = this.a.c0.getEditField();
        if (editField == null) {
            return false;
        }
        editField.dispatchKeyEvent(new KeyEvent(0, 67));
        return true;
    }

    @Override // q44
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
            CharSequence m = ry3.m(str, editField.getPaint().getFontMetricsInt(), false, null, 0);
            editField.setText(editField.getText().insert(selectionEnd, m));
            int length = selectionEnd + m.length();
            editField.setSelection(length, length);
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override // q44
    public final void n() {
        cyb cybVar;
        tq8 tq8Var = this.a;
        Activity parentActivity = tq8Var.getParentActivity();
        cybVar = ((e) tq8Var).resourceProvider;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, cybVar, parentActivity);
        String M0 = ki6.M0(2131752027, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = ki6.M0(2131752028, null);
        alertDialog$Builder.j(ki6.M0(2131752058, null), new a88(this, (byte) 10));
        alertDialog$Builder.g(ki6.M0(2131752564, null), null);
        alertDialog$Builder.o();
    }

    @Override // q44
    public final float o() {
        return 0.0f;
    }

    @Override // q44
    public final void w(long j, TLRPC.Document document, String str, boolean z) {
        tq8 tq8Var = this.a;
        EditTextBoldCursor editField = tq8Var.c0.getEditField();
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
            bnVar.cacheType = tq8Var.S.c;
            spannableString.setSpan(bnVar, 0, spannableString.length(), 33);
            editField.setText(editField.getText().insert(selectionEnd, spannableString));
            int length = selectionEnd + spannableString.length();
            editField.setSelection(length, length);
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override // q44
    public final boolean z() {
        return this.a.C0;
    }

    @Override // q44
    public final void g(ogc ogcVar) {
    }

    @Override // q44
    public final void i(TLRPC.StickerSetCovered stickerSetCovered) {
    }

    @Override // q44
    public final void p() {
    }

    @Override // q44
    public final void q(TLRPC.StickerSetCovered stickerSetCovered) {
    }

    @Override // q44
    public final void r(int i) {
    }

    @Override // q44
    public final void s(ArrayList arrayList) {
    }

    @Override // q44
    public final void t() {
    }

    @Override // q44
    public final void v() {
    }

    @Override // q44
    public final void y(long j) {
    }

    @Override // q44
    public final void e(Object obj, Object obj2) {
    }

    @Override // q44
    public final void d(TLRPC.StickerSet stickerSet, TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override // q44
    public final void u(View view, Object obj, String str, Object obj2, boolean z, int i, int i2) {
    }

    @Override // q44
    public final void x(View view, TLRPC.Document document, String str, Object obj, za7 za7Var, boolean z, int i) {
    }
}
