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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class hp8 implements z34 {
    public final /* synthetic */ np8 a;

    public hp8(np8 np8Var) {
        this.a = np8Var;
    }

    @Override // z34
    public final boolean A() {
        return false;
    }

    @Override // z34
    public final long a() {
        return 0L;
    }

    @Override // z34
    public final boolean b() {
        return false;
    }

    @Override // z34
    public final boolean c() {
        return false;
    }

    @Override // z34
    public final int f() {
        return 0;
    }

    @Override // z34
    public final boolean h() {
        return false;
    }

    @Override // z34
    public final void j(int i) {
        boolean z = i != 0;
        np8 np8Var = this.a;
        np8Var.C0 = z;
        np8Var.e.requestLayout();
    }

    @Override // z34
    public final boolean k() {
        return false;
    }

    @Override // z34
    public final boolean l() {
        EditTextBoldCursor editField = this.a.c0.getEditField();
        if (editField == null) {
            return false;
        }
        editField.dispatchKeyEvent(new KeyEvent(0, 67));
        return true;
    }

    @Override // z34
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
            CharSequence m = ay3.m(str, editField.getPaint().getFontMetricsInt(), false, null, 0);
            editField.setText(editField.getText().insert(selectionEnd, m));
            int length = selectionEnd + m.length();
            editField.setSelection(length, length);
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override // z34
    public final void n() {
        ewb ewbVar;
        np8 np8Var = this.a;
        Activity parentActivity = np8Var.getParentActivity();
        ewbVar = ((e) np8Var).resourceProvider;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ewbVar, parentActivity);
        String M0 = jh6.M0(2131752027, null);
        ce ceVar = alertDialog$Builder.a;
        ceVar.S = M0;
        ceVar.U = jh6.M0(2131752028, null);
        alertDialog$Builder.j(jh6.M0(2131752058, null), new e68(this, (byte) 11));
        alertDialog$Builder.g(jh6.M0(2131752564, null), null);
        alertDialog$Builder.o();
    }

    @Override // z34
    public final float o() {
        return 0.0f;
    }

    @Override // z34
    public final void w(long j, TLRPC.Document document, String str, boolean z) {
        np8 np8Var = this.a;
        EditTextBoldCursor editField = np8Var.c0.getEditField();
        if (editField == null) {
            return;
        }
        int selectionEnd = editField.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            SpannableString spannableString = new SpannableString(str);
            an anVar = document != null ? new an(document, editField.getPaint().getFontMetricsInt()) : new an(j, editField.getPaint().getFontMetricsInt());
            anVar.cacheType = np8Var.S.c;
            spannableString.setSpan(anVar, 0, spannableString.length(), 33);
            editField.setText(editField.getText().insert(selectionEnd, spannableString));
            int length = selectionEnd + spannableString.length();
            editField.setSelection(length, length);
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override // z34
    public final boolean z() {
        return this.a.C0;
    }

    @Override // z34
    public final void g(kec kecVar) {
    }

    @Override // z34
    public final void i(TLRPC.StickerSetCovered stickerSetCovered) {
    }

    @Override // z34
    public final void p() {
    }

    @Override // z34
    public final void q(TLRPC.StickerSetCovered stickerSetCovered) {
    }

    @Override // z34
    public final void r(int i) {
    }

    @Override // z34
    public final void s(ArrayList arrayList) {
    }

    @Override // z34
    public final void t() {
    }

    @Override // z34
    public final void v() {
    }

    @Override // z34
    public final void y(long j) {
    }

    @Override // z34
    public final void e(Object obj, Object obj2) {
    }

    @Override // z34
    public final void d(TLRPC.StickerSet stickerSet, TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override // z34
    public final void u(View view, Object obj, String str, Object obj2, boolean z, int i, int i2) {
    }

    @Override // z34
    public final void x(View view, TLRPC.Document document, String str, Object obj, y97 y97Var, boolean z, int i) {
    }
}
