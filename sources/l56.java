// default package

import android.text.SpannableString;
import android.text.Spanned;
import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class l56 implements v44 {
    public final /* synthetic */ t56 a;

    public l56(t56 t56Var) {
        this.a = t56Var;
    }

    @Override // v44
    public final boolean A() {
        return false;
    }

    @Override // v44
    public final long a() {
        return 0L;
    }

    @Override // v44
    public final boolean b() {
        return false;
    }

    @Override // v44
    public final int d() {
        return 0;
    }

    @Override // v44
    public final boolean e() {
        return false;
    }

    @Override // v44
    public final boolean g() {
        return false;
    }

    @Override // v44
    public final boolean i() {
        return false;
    }

    @Override // v44
    public final boolean j() {
        ay3 editText = ((tge) this.a.w0).getEditText();
        if (editText == null || editText.length() == 0) {
            return false;
        }
        editText.dispatchKeyEvent(new KeyEvent(0, 67));
        return true;
    }

    @Override // v44
    public final void k(String str) {
        tge tgeVar;
        ay3 editText;
        kz3[] kz3VarArr;
        n74 n74Var = this.a.w0;
        if (!(n74Var instanceof tge) || (editText = (tgeVar = (tge) n74Var).getEditText()) == null) {
            return;
        }
        int selectionEnd = editText.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            CharSequence m = nz3.m(str, tgeVar.getFontMetricsInt(), false, null, 0);
            if ((m instanceof Spanned) && (kz3VarArr = (kz3[]) ((Spanned) m).getSpans(0, m.length(), kz3.class)) != null) {
                for (kz3 kz3Var : kz3VarArr) {
                    kz3Var.b = 0.85f;
                }
            }
            editText.setText(editText.getText().insert(selectionEnd, m));
            int length = selectionEnd + m.length();
            editText.setSelection(length, length);
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override // v44
    public final void n() {
        t56 t56Var = this.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, t56Var.v1, t56Var.getContext());
        String M0 = ki6.M0(2131751991, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        zeVar.X = ki6.M0(2131751992, null);
        alertDialog$Builder.j(ki6.M0(2131752022, null), new s15((Object) this, (byte) 23));
        alertDialog$Builder.g(ki6.M0(2131752532, null), null);
        alertDialog$Builder.o();
    }

    @Override // v44
    public final float o() {
        return 0.0f;
    }

    @Override // v44
    public final void v(long j, TLRPC.Document document, String str, boolean z) {
        ay3 editText = ((tge) this.a.w0).getEditText();
        if (editText == null) {
            return;
        }
        int selectionEnd = editText.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            SpannableString spannableString = new SpannableString(str);
            spannableString.setSpan(document != null ? new nn(document, editText.getPaint().getFontMetricsInt()) : new nn(j, editText.getPaint().getFontMetricsInt()), 0, spannableString.length(), 33);
            editText.setText(editText.getText().insert(selectionEnd, spannableString));
            int length = selectionEnd + spannableString.length();
            editText.setSelection(length, length);
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override // v44
    public final boolean y() {
        return false;
    }

    @Override // v44
    public final void p() {
    }

    @Override // v44
    public final void s() {
    }

    @Override // v44
    public final void u() {
    }

    @Override // v44
    public final void f(g1f g1fVar) {
    }

    @Override // v44
    public final void h(int i) {
    }

    @Override // v44
    public final void m(rrc rrcVar) {
    }

    @Override // v44
    public final void q(int i) {
    }

    @Override // v44
    public final void r(ArrayList arrayList) {
    }

    @Override // v44
    public final void x(long j) {
    }

    @Override // v44
    public final void z(rrc rrcVar) {
    }

    @Override // v44
    public final void c(Object obj, Object obj2) {
    }

    @Override // v44
    public final void l(TLRPC.StickerSet stickerSet, x7c x7cVar, boolean z) {
    }

    @Override // v44
    public final void t(View view, Object obj, String str, Object obj2, boolean z, int i, int i2) {
    }

    @Override // v44
    public final void w(View view, TLRPC.Document document, String str, Object obj, sa7 sa7Var, boolean z, int i) {
    }
}
