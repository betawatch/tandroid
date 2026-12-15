// default package

import android.text.SpannableString;
import android.text.Spanned;
import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class n58 implements q44 {
    public final /* synthetic */ u58 a;

    public n58(u58 u58Var) {
        this.a = u58Var;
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
    public final boolean k() {
        return false;
    }

    @Override // q44
    public final boolean l() {
        nx3 editText = ((awb) this.a.k0).getEditText();
        if (editText == null || editText.length() == 0) {
            return false;
        }
        editText.dispatchKeyEvent(new KeyEvent(0, 67));
        return true;
    }

    @Override // q44
    public final void m(String str) {
        awb awbVar;
        nx3 editText;
        oy3[] oy3VarArr;
        h74 h74Var = this.a.k0;
        if (!(h74Var instanceof awb) || (editText = (awbVar = (awb) h74Var).getEditText()) == null) {
            return;
        }
        int selectionEnd = editText.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            CharSequence m = ry3.m(str, awbVar.getFontMetricsInt(), false, null, 0);
            if ((m instanceof Spanned) && (oy3VarArr = (oy3[]) ((Spanned) m).getSpans(0, m.length(), oy3.class)) != null) {
                for (oy3 oy3Var : oy3VarArr) {
                    oy3Var.b = 0.85f;
                }
            }
            editText.setText(editText.getText().insert(selectionEnd, m));
            int length = selectionEnd + m.length();
            editText.setSelection(length, length);
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override // q44
    public final void n() {
        u58 u58Var = this.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, u58Var.h1, u58Var.getContext());
        String M0 = ki6.M0(2131752027, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = ki6.M0(2131752028, null);
        alertDialog$Builder.j(ki6.M0(2131752058, null), new ws6(this, (byte) 27));
        alertDialog$Builder.g(ki6.M0(2131752564, null), null);
        alertDialog$Builder.o();
    }

    @Override // q44
    public final float o() {
        return 0.0f;
    }

    @Override // q44
    public final void w(long j, TLRPC.Document document, String str, boolean z) {
        bn bnVar;
        nx3 editText = ((awb) this.a.k0).getEditText();
        if (editText == null) {
            return;
        }
        int selectionEnd = editText.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            SpannableString spannableString = new SpannableString(str);
            if (document != null) {
                bnVar = new bn(document.id, 1.0f, editText.getPaint().getFontMetricsInt());
                bnVar.document = document;
            } else {
                bnVar = new bn(j, 1.0f, editText.getPaint().getFontMetricsInt());
            }
            spannableString.setSpan(bnVar, 0, spannableString.length(), 33);
            editText.setText(editText.getText().insert(selectionEnd, spannableString));
            int length = selectionEnd + spannableString.length();
            editText.setSelection(length, length);
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override // q44
    public final boolean z() {
        return false;
    }

    @Override // q44
    public final void g(ogc ogcVar) {
    }

    @Override // q44
    public final void i(TLRPC.StickerSetCovered stickerSetCovered) {
    }

    @Override // q44
    public final void j(int i) {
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
