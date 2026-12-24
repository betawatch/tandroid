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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class ds8 implements o44 {
    public final /* synthetic */ js8 a;

    public ds8(js8 js8Var) {
        this.a = js8Var;
    }

    @Override // o44
    public final boolean A() {
        return false;
    }

    @Override // o44
    public final long a() {
        return 0L;
    }

    @Override // o44
    public final boolean b() {
        return false;
    }

    @Override // o44
    public final boolean c() {
        return false;
    }

    @Override // o44
    public final int f() {
        return 0;
    }

    @Override // o44
    public final boolean h() {
        return false;
    }

    @Override // o44
    public final void j(int i) {
        boolean z = i != 0;
        js8 js8Var = this.a;
        js8Var.C0 = z;
        js8Var.e.requestLayout();
    }

    @Override // o44
    public final boolean k() {
        return false;
    }

    @Override // o44
    public final boolean l() {
        EditTextBoldCursor editField = this.a.c0.getEditField();
        if (editField == null) {
            return false;
        }
        editField.dispatchKeyEvent(new KeyEvent(0, 67));
        return true;
    }

    @Override // o44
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
            CharSequence m = sy3.m(str, editField.getPaint().getFontMetricsInt(), false, null, 0);
            editField.setText(editField.getText().insert(selectionEnd, m));
            int length = selectionEnd + m.length();
            editField.setSelection(length, length);
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // o44
    public final void n() {
        k0c k0cVar;
        js8 js8Var = this.a;
        Activity parentActivity = js8Var.getParentActivity();
        k0cVar = ((e) js8Var).resourceProvider;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, k0cVar, parentActivity);
        String M0 = wi6.M0(2131752024, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = wi6.M0(2131752025, null);
        alertDialog$Builder.j(wi6.M0(2131752055, null), new e78(this, (byte) 13));
        alertDialog$Builder.g(wi6.M0(2131752564, null), null);
        alertDialog$Builder.o();
    }

    @Override // o44
    public final float o() {
        return 0.0f;
    }

    @Override // o44
    public final void w(long j, TLRPC.Document document, String str, boolean z) {
        js8 js8Var = this.a;
        EditTextBoldCursor editField = js8Var.c0.getEditField();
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
            bnVar.cacheType = js8Var.S.c;
            spannableString.setSpan(bnVar, 0, spannableString.length(), 33);
            editField.setText(editField.getText().insert(selectionEnd, spannableString));
            int length = selectionEnd + spannableString.length();
            editField.setSelection(length, length);
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // o44
    public final boolean z() {
        return this.a.C0;
    }

    @Override // o44
    public final void p() {
    }

    @Override // o44
    public final void t() {
    }

    @Override // o44
    public final void v() {
    }

    @Override // o44
    public final void g(djc djcVar) {
    }

    @Override // o44
    public final void i(TLRPC.StickerSetCovered stickerSetCovered) {
    }

    @Override // o44
    public final void q(TLRPC.StickerSetCovered stickerSetCovered) {
    }

    @Override // o44
    public final void r(int i) {
    }

    @Override // o44
    public final void s(ArrayList arrayList) {
    }

    @Override // o44
    public final void y(long j) {
    }

    @Override // o44
    public final void e(Object obj, Object obj2) {
    }

    @Override // o44
    public final void d(TLRPC.StickerSet stickerSet, TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override // o44
    public final void u(View view, Object obj, String str, Object obj2, boolean z, int i, int i2) {
    }

    @Override // o44
    public final void x(View view, TLRPC.Document document, String str, Object obj, bc7 bc7Var, boolean z, int i) {
    }
}
