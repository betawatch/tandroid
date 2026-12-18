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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ex8 implements j74 {
    public final /* synthetic */ kx8 a;

    public ex8(kx8 kx8Var) {
        this.a = kx8Var;
    }

    @Override // j74
    public final boolean A() {
        return false;
    }

    @Override // j74
    public final long a() {
        return 0L;
    }

    @Override // j74
    public final boolean b() {
        return false;
    }

    @Override // j74
    public final boolean d() {
        return false;
    }

    @Override // j74
    public final int f() {
        return 0;
    }

    @Override // j74
    public final boolean h() {
        return false;
    }

    @Override // j74
    public final void j(int i) {
        boolean z = i != 0;
        kx8 kx8Var = this.a;
        kx8Var.F0 = z;
        kx8Var.e.requestLayout();
    }

    @Override // j74
    public final boolean k() {
        return false;
    }

    @Override // j74
    public final boolean l() {
        EditTextBoldCursor editField = this.a.f0.getEditField();
        if (editField == null) {
            return false;
        }
        editField.dispatchKeyEvent(new KeyEvent(0, 67));
        return true;
    }

    @Override // j74
    public final void m(String str) {
        EditTextBoldCursor editField = this.a.f0.getEditField();
        if (editField == null) {
            return;
        }
        int selectionEnd = editField.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            CharSequence m = m14.m(str, editField.getPaint().getFontMetricsInt(), false, null, 0);
            editField.setText(editField.getText().insert(selectionEnd, m));
            int length = selectionEnd + m.length();
            editField.setSelection(length, length);
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override // j74
    public final void n() {
        f6c f6cVar;
        kx8 kx8Var = this.a;
        Activity parentActivity = kx8Var.getParentActivity();
        f6cVar = ((e) kx8Var).resourceProvider;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, f6cVar, parentActivity);
        String M0 = on6.M0(2131752027, null);
        ee eeVar = alertDialog$Builder.a;
        eeVar.V = M0;
        eeVar.X = on6.M0(2131752028, null);
        alertDialog$Builder.j(on6.M0(2131752058, null), new td8(this, (byte) 12));
        alertDialog$Builder.g(on6.M0(2131752564, null), null);
        alertDialog$Builder.o();
    }

    @Override // j74
    public final float o() {
        return 0.0f;
    }

    @Override // j74
    public final void w(long j, TLRPC.Document document, String str, boolean z) {
        kx8 kx8Var = this.a;
        EditTextBoldCursor editField = kx8Var.f0.getEditField();
        if (editField == null) {
            return;
        }
        int selectionEnd = editField.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            SpannableString spannableString = new SpannableString(str);
            cn cnVar = document != null ? new cn(document, editField.getPaint().getFontMetricsInt()) : new cn(j, editField.getPaint().getFontMetricsInt());
            cnVar.cacheType = kx8Var.V.c;
            spannableString.setSpan(cnVar, 0, spannableString.length(), 33);
            editField.setText(editField.getText().insert(selectionEnd, spannableString));
            int length = selectionEnd + spannableString.length();
            editField.setSelection(length, length);
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override // j74
    public final boolean z() {
        return this.a.F0;
    }

    @Override // j74
    public final void p() {
    }

    @Override // j74
    public final void t() {
    }

    @Override // j74
    public final void v() {
    }

    @Override // j74
    public final void g(epc epcVar) {
    }

    @Override // j74
    public final void i(TLRPC.StickerSetCovered stickerSetCovered) {
    }

    @Override // j74
    public final void q(TLRPC.StickerSetCovered stickerSetCovered) {
    }

    @Override // j74
    public final void r(int i) {
    }

    @Override // j74
    public final void s(ArrayList arrayList) {
    }

    @Override // j74
    public final void y(long j) {
    }

    @Override // j74
    public final void e(Object obj, Object obj2) {
    }

    @Override // j74
    public final void c(TLRPC.StickerSet stickerSet, TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override // j74
    public final void u(View view, Object obj, String str, Object obj2, boolean z, int i, int i2) {
    }

    @Override // j74
    public final void x(View view, TLRPC.Document document, String str, Object obj, qg7 qg7Var, boolean z, int i) {
    }
}
