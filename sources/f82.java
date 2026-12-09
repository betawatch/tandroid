// default package

import android.text.SpannableString;
import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class f82 implements b44 {
    public final /* synthetic */ x82 a;

    public f82(x82 x82Var) {
        this.a = x82Var;
    }

    @Override // b44
    public final boolean A() {
        return false;
    }

    @Override // b44
    public final long a() {
        return 0L;
    }

    @Override // b44
    public final boolean b() {
        return false;
    }

    @Override // b44
    public final boolean c() {
        return false;
    }

    @Override // b44
    public final int f() {
        return 0;
    }

    @Override // b44
    public final boolean h() {
        return false;
    }

    @Override // b44
    public final void j(int i) {
        boolean z = i != 0;
        x82 x82Var = this.a;
        x82Var.t1 = z;
        x82Var.d.y2.requestLayout();
    }

    @Override // b44
    public final boolean k() {
        return false;
    }

    @Override // b44
    public final boolean l() {
        EditTextBoldCursor editField;
        aq8 aq8Var = this.a.s1;
        if (aq8Var == null || (editField = aq8Var.getEditField()) == null) {
            return false;
        }
        editField.dispatchKeyEvent(new KeyEvent(0, 67));
        return true;
    }

    @Override // b44
    public final void m(String str) {
        EditTextBoldCursor editField;
        aq8 aq8Var = this.a.s1;
        if (aq8Var == null || (editField = aq8Var.getEditField()) == null) {
            return;
        }
        int selectionEnd = editField.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            CharSequence m = dy3.m(str, editField.getPaint().getFontMetricsInt(), false, null, 0);
            editField.setText(editField.getText().insert(selectionEnd, m));
            int length = selectionEnd + m.length();
            editField.setSelection(length, length);
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override // b44
    public final void n() {
        x82 x82Var = this.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, x82Var.c, x82Var.getContext());
        String M0 = kh6.M0(2131752026, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = kh6.M0(2131752027, null);
        alertDialog$Builder.j(kh6.M0(2131752057, null), new cf1(this, (byte) 19));
        alertDialog$Builder.g(kh6.M0(2131752563, null), null);
        alertDialog$Builder.o();
    }

    @Override // b44
    public final float o() {
        return 0.0f;
    }

    @Override // b44
    public final void w(long j, TLRPC.Document document, String str, boolean z) {
        EditTextBoldCursor editField;
        aq8 aq8Var = this.a.s1;
        if (aq8Var == null || (editField = aq8Var.getEditField()) == null) {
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
            mf4.g(e, true);
        }
    }

    @Override // b44
    public final boolean z() {
        return this.a.t1;
    }

    @Override // b44
    public final void g(pec pecVar) {
    }

    @Override // b44
    public final void i(TLRPC.StickerSetCovered stickerSetCovered) {
    }

    @Override // b44
    public final void p() {
    }

    @Override // b44
    public final void q(TLRPC.StickerSetCovered stickerSetCovered) {
    }

    @Override // b44
    public final void r(int i) {
    }

    @Override // b44
    public final void s(ArrayList arrayList) {
    }

    @Override // b44
    public final void t() {
    }

    @Override // b44
    public final void v() {
    }

    @Override // b44
    public final void y(long j) {
    }

    @Override // b44
    public final void e(Object obj, Object obj2) {
    }

    @Override // b44
    public final void d(TLRPC.StickerSet stickerSet, TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override // b44
    public final void u(View view, Object obj, String str, Object obj2, boolean z, int i, int i2) {
    }

    @Override // b44
    public final void x(View view, TLRPC.Document document, String str, Object obj, la7 la7Var, boolean z, int i) {
    }
}
