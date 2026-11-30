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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class sj8 implements y14 {
    public final /* synthetic */ yj8 a;

    public sj8(yj8 yj8Var) {
        this.a = yj8Var;
    }

    @Override // y14
    public final boolean A() {
        return false;
    }

    @Override // y14
    public final long a() {
        return 0L;
    }

    @Override // y14
    public final boolean b() {
        return false;
    }

    @Override // y14
    public final boolean c() {
        return false;
    }

    @Override // y14
    public final int f() {
        return 0;
    }

    @Override // y14
    public final boolean h() {
        return false;
    }

    @Override // y14
    public final void j(int i) {
        boolean z = i != 0;
        yj8 yj8Var = this.a;
        yj8Var.C0 = z;
        yj8Var.e.requestLayout();
    }

    @Override // y14
    public final boolean k() {
        return false;
    }

    @Override // y14
    public final boolean l() {
        EditTextBoldCursor editField = this.a.c0.getEditField();
        if (editField == null) {
            return false;
        }
        editField.dispatchKeyEvent(new KeyEvent(0, 67));
        return true;
    }

    @Override // y14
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
            CharSequence m = yv3.m(str, editField.getPaint().getFontMetricsInt(), false, null, 0);
            editField.setText(editField.getText().insert(selectionEnd, m));
            int length = selectionEnd + m.length();
            editField.setSelection(length, length);
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override // y14
    public final void n() {
        kqb kqbVar;
        yj8 yj8Var = this.a;
        Activity parentActivity = yj8Var.getParentActivity();
        kqbVar = ((e) yj8Var).resourceProvider;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, kqbVar, parentActivity);
        String M0 = sc6.M0(2131752025, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        hdVar.U = sc6.M0(2131752026, null);
        alertDialog$Builder.j(sc6.M0(2131752056, null), new t08(this, (byte) 11));
        alertDialog$Builder.g(sc6.M0(2131752562, null), null);
        alertDialog$Builder.o();
    }

    @Override // y14
    public final float o() {
        return 0.0f;
    }

    @Override // y14
    public final void w(long j, TLRPC.Document document, String str, boolean z) {
        yj8 yj8Var = this.a;
        EditTextBoldCursor editField = yj8Var.c0.getEditField();
        if (editField == null) {
            return;
        }
        int selectionEnd = editField.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            SpannableString spannableString = new SpannableString(str);
            gm gmVar = document != null ? new gm(document, editField.getPaint().getFontMetricsInt()) : new gm(j, editField.getPaint().getFontMetricsInt());
            gmVar.cacheType = yj8Var.S.c;
            spannableString.setSpan(gmVar, 0, spannableString.length(), 33);
            editField.setText(editField.getText().insert(selectionEnd, spannableString));
            int length = selectionEnd + spannableString.length();
            editField.setSelection(length, length);
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override // y14
    public final boolean z() {
        return this.a.C0;
    }

    @Override // y14
    public final void p() {
    }

    @Override // y14
    public final void t() {
    }

    @Override // y14
    public final void v() {
    }

    @Override // y14
    public final void g(t8c t8cVar) {
    }

    @Override // y14
    public final void i(TLRPC.StickerSetCovered stickerSetCovered) {
    }

    @Override // y14
    public final void q(TLRPC.StickerSetCovered stickerSetCovered) {
    }

    @Override // y14
    public final void r(int i) {
    }

    @Override // y14
    public final void s(ArrayList arrayList) {
    }

    @Override // y14
    public final void y(long j) {
    }

    @Override // y14
    public final void e(Object obj, Object obj2) {
    }

    @Override // y14
    public final void d(TLRPC.StickerSet stickerSet, TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override // y14
    public final void u(View view, Object obj, String str, Object obj2, boolean z, int i, int i2) {
    }

    @Override // y14
    public final void x(View view, TLRPC.Document document, String str, Object obj, u57 u57Var, boolean z, int i) {
    }
}
