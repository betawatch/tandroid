// default package

import android.text.SpannableString;
import android.text.Spanned;
import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class m26 implements t34 {
    public final /* synthetic */ u26 a;

    public m26(u26 u26Var) {
        this.a = u26Var;
    }

    @Override // t34
    public final boolean A() {
        return false;
    }

    @Override // t34
    public final long a() {
        return 0L;
    }

    @Override // t34
    public final boolean b() {
        return false;
    }

    @Override // t34
    public final boolean c() {
        return false;
    }

    @Override // t34
    public final int f() {
        return 0;
    }

    @Override // t34
    public final boolean h() {
        return false;
    }

    @Override // t34
    public final boolean k() {
        return false;
    }

    @Override // t34
    public final boolean l() {
        pw3 editText = ((qrb) this.a.M0).getEditText();
        if (editText == null || editText.length() == 0) {
            return false;
        }
        editText.dispatchKeyEvent(new KeyEvent(0, 67));
        return true;
    }

    @Override // t34
    public final void m(String str) {
        qrb qrbVar;
        pw3 editText;
        qx3[] qx3VarArr;
        k64 k64Var = this.a.M0;
        if (!(k64Var instanceof qrb) || (editText = (qrbVar = (qrb) k64Var).getEditText()) == null) {
            return;
        }
        int selectionEnd = editText.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            CharSequence m = tx3.m(str, qrbVar.getFontMetricsInt(), false, null, 0);
            if ((m instanceof Spanned) && (qx3VarArr = (qx3[]) ((Spanned) m).getSpans(0, m.length(), qx3.class)) != null) {
                for (qx3 qx3Var : qx3VarArr) {
                    qx3Var.b = 0.85f;
                }
            }
            editText.setText(editText.getText().insert(selectionEnd, m));
            int length = selectionEnd + m.length();
            editText.setSelection(length, length);
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override // t34
    public final void n() {
        u26 u26Var = this.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, u26Var.K1, u26Var.getContext());
        String M0 = qf6.M0(2131752025, null);
        qd qdVar = alertDialog$Builder.a;
        qdVar.S = M0;
        qdVar.U = qf6.M0(2131752026, null);
        alertDialog$Builder.j(qf6.M0(2131752056, null), new p35((Object) this, (byte) 19));
        alertDialog$Builder.g(qf6.M0(2131752562, null), null);
        alertDialog$Builder.o();
    }

    @Override // t34
    public final float o() {
        return 0.0f;
    }

    @Override // t34
    public final void w(long j, TLRPC.Document document, String str, boolean z) {
        pw3 editText = ((qrb) this.a.M0).getEditText();
        if (editText == null) {
            return;
        }
        int selectionEnd = editText.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            SpannableString spannableString = new SpannableString(str);
            spannableString.setSpan(document != null ? new pm(document, editText.getPaint().getFontMetricsInt()) : new pm(j, editText.getPaint().getFontMetricsInt()), 0, spannableString.length(), 33);
            editText.setText(editText.getText().insert(selectionEnd, spannableString));
            int length = selectionEnd + spannableString.length();
            editText.setSelection(length, length);
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override // t34
    public final boolean z() {
        return false;
    }

    @Override // t34
    public final void g(bcc bccVar) {
    }

    @Override // t34
    public final void i(TLRPC.StickerSetCovered stickerSetCovered) {
    }

    @Override // t34
    public final void j(int i) {
    }

    @Override // t34
    public final void p() {
    }

    @Override // t34
    public final void q(TLRPC.StickerSetCovered stickerSetCovered) {
    }

    @Override // t34
    public final void r(int i) {
    }

    @Override // t34
    public final void s(ArrayList arrayList) {
    }

    @Override // t34
    public final void t() {
    }

    @Override // t34
    public final void v() {
    }

    @Override // t34
    public final void y(long j) {
    }

    @Override // t34
    public final void e(Object obj, Object obj2) {
    }

    @Override // t34
    public final void d(TLRPC.StickerSet stickerSet, TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override // t34
    public final void u(View view, Object obj, String str, Object obj2, boolean z, int i, int i2) {
    }

    @Override // t34
    public final void x(View view, TLRPC.Document document, String str, Object obj, q87 q87Var, boolean z, int i) {
    }
}
