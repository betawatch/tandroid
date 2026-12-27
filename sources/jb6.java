// default package

import android.text.SpannableString;
import android.text.Spanned;
import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class jb6 implements k84 {
    public final /* synthetic */ rb6 a;

    public jb6(rb6 rb6Var) {
        this.a = rb6Var;
    }

    @Override // k84
    public final boolean A() {
        return false;
    }

    @Override // k84
    public final long a() {
        return 0L;
    }

    @Override // k84
    public final boolean b() {
        return false;
    }

    @Override // k84
    public final boolean d() {
        return false;
    }

    @Override // k84
    public final int f() {
        return 0;
    }

    @Override // k84
    public final boolean h() {
        return false;
    }

    @Override // k84
    public final boolean k() {
        return false;
    }

    @Override // k84
    public final boolean l() {
        c14 editText = ((hpd) this.a.w0).getEditText();
        if (editText == null || editText.length() == 0) {
            return false;
        }
        editText.dispatchKeyEvent(new KeyEvent(0, 67));
        return true;
    }

    @Override // k84
    public final void m(String str) {
        hpd hpdVar;
        c14 editText;
        m24[] m24VarArr;
        db4 db4Var = this.a.w0;
        if (!(db4Var instanceof hpd) || (editText = (hpdVar = (hpd) db4Var).getEditText()) == null) {
            return;
        }
        int selectionEnd = editText.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            CharSequence m = p24.m(str, hpdVar.getFontMetricsInt(), false, null, 0);
            if ((m instanceof Spanned) && (m24VarArr = (m24[]) ((Spanned) m).getSpans(0, m.length(), m24.class)) != null) {
                for (m24 m24Var : m24VarArr) {
                    m24Var.b = 0.85f;
                }
            }
            editText.setText(editText.getText().insert(selectionEnd, m));
            int length = selectionEnd + m.length();
            editText.setSelection(length, length);
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override // k84
    public final void n() {
        rb6 rb6Var = this.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rb6Var.v1, rb6Var.getContext());
        String M0 = qo6.M0(2131751991, null);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M0;
        dfVar.X = qo6.M0(2131751992, null);
        alertDialog$Builder.j(qo6.M0(2131752022, null), new t55((Object) this, (byte) 23));
        alertDialog$Builder.g(qo6.M0(2131752532, null), null);
        alertDialog$Builder.o();
    }

    @Override // k84
    public final float o() {
        return 0.0f;
    }

    @Override // k84
    public final void w(long j, TLRPC.Document document, String str, boolean z) {
        c14 editText = ((hpd) this.a.w0).getEditText();
        if (editText == null) {
            return;
        }
        int selectionEnd = editText.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            SpannableString spannableString = new SpannableString(str);
            spannableString.setSpan(document != null ? new ao(document, editText.getPaint().getFontMetricsInt()) : new ao(j, editText.getPaint().getFontMetricsInt()), 0, spannableString.length(), 33);
            editText.setText(editText.getText().insert(selectionEnd, spannableString));
            int length = selectionEnd + spannableString.length();
            editText.setSelection(length, length);
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override // k84
    public final boolean z() {
        return false;
    }

    @Override // k84
    public final void p() {
    }

    @Override // k84
    public final void t() {
    }

    @Override // k84
    public final void v() {
    }

    @Override // k84
    public final void g(nae naeVar) {
    }

    @Override // k84
    public final void i(TLRPC.StickerSetCovered stickerSetCovered) {
    }

    @Override // k84
    public final void j(int i) {
    }

    @Override // k84
    public final void q(TLRPC.StickerSetCovered stickerSetCovered) {
    }

    @Override // k84
    public final void r(int i) {
    }

    @Override // k84
    public final void s(ArrayList arrayList) {
    }

    @Override // k84
    public final void y(long j) {
    }

    @Override // k84
    public final void e(Object obj, Object obj2) {
    }

    @Override // k84
    public final void c(TLRPC.StickerSet stickerSet, TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override // k84
    public final void u(View view, Object obj, String str, Object obj2, boolean z, int i, int i2) {
    }

    @Override // k84
    public final void x(View view, TLRPC.Document document, String str, Object obj, rh7 rh7Var, boolean z, int i) {
    }
}
