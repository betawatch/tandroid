// default package

import android.text.SpannableString;
import android.text.Spanned;
import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class fz7 implements u24 {
    public final /* synthetic */ mz7 a;

    public fz7(mz7 mz7Var) {
        this.a = mz7Var;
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
    public final boolean k() {
        return false;
    }

    @Override // u24
    public final boolean l() {
        rv3 editText = ((tob) this.a.z0).getEditText();
        if (editText == null || editText.length() == 0) {
            return false;
        }
        editText.dispatchKeyEvent(new KeyEvent(0, 67));
        return true;
    }

    @Override // u24
    public final void m(String str) {
        tob tobVar;
        rv3 editText;
        rw3[] rw3VarArr;
        m54 m54Var = this.a.z0;
        if (!(m54Var instanceof tob) || (editText = (tobVar = (tob) m54Var).getEditText()) == null) {
            return;
        }
        int selectionEnd = editText.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            CharSequence m = uw3.m(str, tobVar.getFontMetricsInt(), false, null, 0);
            if ((m instanceof Spanned) && (rw3VarArr = (rw3[]) ((Spanned) m).getSpans(0, m.length(), rw3.class)) != null) {
                for (rw3 rw3Var : rw3VarArr) {
                    rw3Var.b = 0.85f;
                }
            }
            editText.setText(editText.getText().insert(selectionEnd, m));
            int length = selectionEnd + m.length();
            editText.setSelection(length, length);
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override // u24
    public final void n() {
        mz7 mz7Var = this.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, mz7Var.w1, mz7Var.getContext());
        String M0 = nd6.M0(2131752001, null);
        ie ieVar = alertDialog$Builder.a;
        ieVar.S = M0;
        ieVar.U = nd6.M0(2131752002, null);
        alertDialog$Builder.j(nd6.M0(2131752032, null), new ez7(this, (byte) 0));
        alertDialog$Builder.g(nd6.M0(2131752538, null), null);
        alertDialog$Builder.o();
    }

    @Override // u24
    public final float o() {
        return 0.0f;
    }

    @Override // u24
    public final void w(long j, TLRPC.Document document, String str, boolean z) {
        hn hnVar;
        rv3 editText = ((tob) this.a.z0).getEditText();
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
                hnVar = new hn(document.id, 1.0f, editText.getPaint().getFontMetricsInt());
                hnVar.document = document;
            } else {
                hnVar = new hn(j, 1.0f, editText.getPaint().getFontMetricsInt());
            }
            spannableString.setSpan(hnVar, 0, spannableString.length(), 33);
            editText.setText(editText.getText().insert(selectionEnd, spannableString));
            int length = selectionEnd + spannableString.length();
            editText.setSelection(length, length);
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override // u24
    public final boolean z() {
        return false;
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
    public final void j(int i) {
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
