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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ck8 implements u24 {
    public final /* synthetic */ ik8 a;

    public ck8(ik8 ik8Var) {
        this.a = ik8Var;
    }

    @Override // u24
    public final boolean A() {
        return false;
    }

    @Override // u24
    public final long a() {
        return 0L;
    }

    @Override // u24
    public final boolean b() {
        return false;
    }

    @Override // u24
    public final boolean c() {
        return false;
    }

    @Override // u24
    public final int f() {
        return 0;
    }

    @Override // u24
    public final boolean h() {
        return false;
    }

    @Override // u24
    public final void j(int i) {
        boolean z = i != 0;
        ik8 ik8Var = this.a;
        ik8Var.C0 = z;
        ik8Var.e.requestLayout();
    }

    @Override // u24
    public final boolean k() {
        return false;
    }

    @Override // u24
    public final boolean l() {
        EditTextBoldCursor editField = this.a.c0.getEditField();
        if (editField == null) {
            return false;
        }
        editField.dispatchKeyEvent(new KeyEvent(0, 67));
        return true;
    }

    @Override // u24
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
            CharSequence m = uw3.m(str, editField.getPaint().getFontMetricsInt(), false, null, 0);
            editField.setText(editField.getText().insert(selectionEnd, m));
            int length = selectionEnd + m.length();
            editField.setSelection(length, length);
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override // u24
    public final void n() {
        wqb wqbVar;
        ik8 ik8Var = this.a;
        Activity parentActivity = ik8Var.getParentActivity();
        wqbVar = ((e) ik8Var).resourceProvider;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wqbVar, parentActivity);
        String M0 = nd6.M0(2131752001, null);
        ie ieVar = alertDialog$Builder.a;
        ieVar.S = M0;
        ieVar.U = nd6.M0(2131752002, null);
        alertDialog$Builder.j(nd6.M0(2131752032, null), new ez7(this, (byte) 13));
        alertDialog$Builder.g(nd6.M0(2131752538, null), null);
        alertDialog$Builder.o();
    }

    @Override // u24
    public final float o() {
        return 0.0f;
    }

    @Override // u24
    public final void w(long j, TLRPC.Document document, String str, boolean z) {
        ik8 ik8Var = this.a;
        EditTextBoldCursor editField = ik8Var.c0.getEditField();
        if (editField == null) {
            return;
        }
        int selectionEnd = editField.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            SpannableString spannableString = new SpannableString(str);
            hn hnVar = document != null ? new hn(document, editField.getPaint().getFontMetricsInt()) : new hn(j, editField.getPaint().getFontMetricsInt());
            hnVar.cacheType = ik8Var.S.c;
            spannableString.setSpan(hnVar, 0, spannableString.length(), 33);
            editField.setText(editField.getText().insert(selectionEnd, spannableString));
            int length = selectionEnd + spannableString.length();
            editField.setSelection(length, length);
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override // u24
    public final boolean z() {
        return this.a.C0;
    }

    @Override // u24
    public final void p() {
    }

    @Override // u24
    public final void t() {
    }

    @Override // u24
    public final void v() {
    }

    @Override // u24
    public final void g(e9c e9cVar) {
    }

    @Override // u24
    public final void i(TLRPC.StickerSetCovered stickerSetCovered) {
    }

    @Override // u24
    public final void q(TLRPC.StickerSetCovered stickerSetCovered) {
    }

    @Override // u24
    public final void r(int i) {
    }

    @Override // u24
    public final void s(ArrayList arrayList) {
    }

    @Override // u24
    public final void y(long j) {
    }

    @Override // u24
    public final void e(Object obj, Object obj2) {
    }

    @Override // u24
    public final void d(TLRPC.StickerSet stickerSet, TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override // u24
    public final void u(View view, Object obj, String str, Object obj2, boolean z, int i, int i2) {
    }

    @Override // u24
    public final void x(View view, TLRPC.Document document, String str, Object obj, o67 o67Var, boolean z, int i) {
    }
}
