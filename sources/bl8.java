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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class bl8 implements b24 {
    public final /* synthetic */ hl8 a;

    public bl8(hl8 hl8Var) {
        this.a = hl8Var;
    }

    @Override // b24
    public final boolean A() {
        return false;
    }

    @Override // b24
    public final long a() {
        return 0L;
    }

    @Override // b24
    public final boolean b() {
        return false;
    }

    @Override // b24
    public final boolean c() {
        return false;
    }

    @Override // b24
    public final int f() {
        return 0;
    }

    @Override // b24
    public final boolean h() {
        return false;
    }

    @Override // b24
    public final void j(int i) {
        boolean z = i != 0;
        hl8 hl8Var = this.a;
        hl8Var.C0 = z;
        hl8Var.e.requestLayout();
    }

    @Override // b24
    public final boolean k() {
        return false;
    }

    @Override // b24
    public final boolean l() {
        EditTextBoldCursor editField = this.a.c0.getEditField();
        if (editField == null) {
            return false;
        }
        editField.dispatchKeyEvent(new KeyEvent(0, 67));
        return true;
    }

    @Override // b24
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
            CharSequence m = bw3.m(str, editField.getPaint().getFontMetricsInt(), false, null, 0);
            editField.setText(editField.getText().insert(selectionEnd, m));
            int length = selectionEnd + m.length();
            editField.setSelection(length, length);
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override // b24
    public final void n() {
        trb trbVar;
        hl8 hl8Var = this.a;
        Activity parentActivity = hl8Var.getParentActivity();
        trbVar = ((e) hl8Var).resourceProvider;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, trbVar, parentActivity);
        String M0 = xd6.M0(2131752025, null);
        id idVar = alertDialog$Builder.a;
        idVar.S = M0;
        idVar.U = xd6.M0(2131752026, null);
        alertDialog$Builder.j(xd6.M0(2131752056, null), new o28(this, (byte) 10));
        alertDialog$Builder.g(xd6.M0(2131752562, null), null);
        alertDialog$Builder.o();
    }

    @Override // b24
    public final float o() {
        return 0.0f;
    }

    @Override // b24
    public final void w(long j, TLRPC.Document document, String str, boolean z) {
        hl8 hl8Var = this.a;
        EditTextBoldCursor editField = hl8Var.c0.getEditField();
        if (editField == null) {
            return;
        }
        int selectionEnd = editField.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            SpannableString spannableString = new SpannableString(str);
            hm hmVar = document != null ? new hm(document, editField.getPaint().getFontMetricsInt()) : new hm(j, editField.getPaint().getFontMetricsInt());
            hmVar.cacheType = hl8Var.S.c;
            spannableString.setSpan(hmVar, 0, spannableString.length(), 33);
            editField.setText(editField.getText().insert(selectionEnd, spannableString));
            int length = selectionEnd + spannableString.length();
            editField.setSelection(length, length);
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override // b24
    public final boolean z() {
        return this.a.C0;
    }

    @Override // b24
    public final void g(aac aacVar) {
    }

    @Override // b24
    public final void i(TLRPC.StickerSetCovered stickerSetCovered) {
    }

    @Override // b24
    public final void p() {
    }

    @Override // b24
    public final void q(TLRPC.StickerSetCovered stickerSetCovered) {
    }

    @Override // b24
    public final void r(int i) {
    }

    @Override // b24
    public final void s(ArrayList arrayList) {
    }

    @Override // b24
    public final void t() {
    }

    @Override // b24
    public final void v() {
    }

    @Override // b24
    public final void y(long j) {
    }

    @Override // b24
    public final void e(Object obj, Object obj2) {
    }

    @Override // b24
    public final void d(TLRPC.StickerSet stickerSet, TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override // b24
    public final void u(View view, Object obj, String str, Object obj2, boolean z, int i, int i2) {
    }

    @Override // b24
    public final void x(View view, TLRPC.Document document, String str, Object obj, w67 w67Var, boolean z, int i) {
    }
}
