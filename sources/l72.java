// default package

import android.text.SpannableString;
import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class l72 implements u24 {
    public final /* synthetic */ d82 a;

    public l72(d82 d82Var) {
        this.a = d82Var;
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
        d82 d82Var = this.a;
        d82Var.i1 = z;
        d82Var.b.o3.requestLayout();
    }

    @Override // u24
    public final boolean k() {
        return false;
    }

    @Override // u24
    public final boolean l() {
        EditTextBoldCursor editField;
        lk8 lk8Var = this.a.h1;
        if (lk8Var == null || (editField = lk8Var.getEditField()) == null) {
            return false;
        }
        editField.dispatchKeyEvent(new KeyEvent(0, 67));
        return true;
    }

    @Override // u24
    public final void m(String str) {
        EditTextBoldCursor editField;
        lk8 lk8Var = this.a.h1;
        if (lk8Var == null || (editField = lk8Var.getEditField()) == null) {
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
        d82 d82Var = this.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, d82Var.a, d82Var.getContext());
        String M0 = nd6.M0(2131752001, null);
        ie ieVar = alertDialog$Builder.a;
        ieVar.S = M0;
        ieVar.U = nd6.M0(2131752002, null);
        alertDialog$Builder.j(nd6.M0(2131752032, null), new yc1(this, (byte) 22));
        alertDialog$Builder.g(nd6.M0(2131752538, null), null);
        alertDialog$Builder.o();
    }

    @Override // u24
    public final float o() {
        return 0.0f;
    }

    @Override // u24
    public final void w(long j, TLRPC.Document document, String str, boolean z) {
        EditTextBoldCursor editField;
        lk8 lk8Var = this.a.h1;
        if (lk8Var == null || (editField = lk8Var.getEditField()) == null) {
            return;
        }
        int selectionEnd = editField.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            SpannableString spannableString = new SpannableString(str);
            hn hnVar = document != null ? new hn(document, editField.getPaint().getFontMetricsInt()) : new hn(j, editField.getPaint().getFontMetricsInt());
            hnVar.cacheType = 3;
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
        return this.a.i1;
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
