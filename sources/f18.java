// default package

import android.text.SpannableString;
import android.text.Spanned;
import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class f18 implements x24 {
    public final /* synthetic */ m18 a;

    public f18(m18 m18Var) {
        this.a = m18Var;
    }

    @Override // x24
    public final boolean A() {
        return false;
    }

    @Override // x24
    public final long a() {
        return 0L;
    }

    @Override // x24
    public final boolean b() {
        return false;
    }

    @Override // x24
    public final boolean c() {
        return false;
    }

    @Override // x24
    public final int f() {
        return 0;
    }

    @Override // x24
    public final boolean h() {
        return false;
    }

    @Override // x24
    public final boolean k() {
        return false;
    }

    @Override // x24
    public final boolean l() {
        uv3 editText = ((xqb) this.a.z0).getEditText();
        if (editText == null || editText.length() == 0) {
            return false;
        }
        editText.dispatchKeyEvent(new KeyEvent(0, 67));
        return true;
    }

    @Override // x24
    public final void m(String str) {
        xqb xqbVar;
        uv3 editText;
        vw3[] vw3VarArr;
        o54 o54Var = this.a.z0;
        if (!(o54Var instanceof xqb) || (editText = (xqbVar = (xqb) o54Var).getEditText()) == null) {
            return;
        }
        int selectionEnd = editText.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            CharSequence m = yw3.m(str, xqbVar.getFontMetricsInt(), false, null, 0);
            if ((m instanceof Spanned) && (vw3VarArr = (vw3[]) ((Spanned) m).getSpans(0, m.length(), vw3.class)) != null) {
                for (vw3 vw3Var : vw3VarArr) {
                    vw3Var.b = 0.85f;
                }
            }
            editText.setText(editText.getText().insert(selectionEnd, m));
            int length = selectionEnd + m.length();
            editText.setSelection(length, length);
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override // x24
    public final void n() {
        m18 m18Var = this.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, m18Var.w1, m18Var.getContext());
        String M0 = ue6.M0(2131752025, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        hdVar.U = ue6.M0(2131752026, null);
        alertDialog$Builder.j(ue6.M0(2131752056, null), new gp6(this, (byte) 27));
        alertDialog$Builder.g(ue6.M0(2131752562, null), null);
        alertDialog$Builder.o();
    }

    @Override // x24
    public final float o() {
        return 0.0f;
    }

    @Override // x24
    public final void w(long j, TLRPC.Document document, String str, boolean z) {
        gm gmVar;
        uv3 editText = ((xqb) this.a.z0).getEditText();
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
                gmVar = new gm(document.id, 1.0f, editText.getPaint().getFontMetricsInt());
                gmVar.document = document;
            } else {
                gmVar = new gm(j, 1.0f, editText.getPaint().getFontMetricsInt());
            }
            spannableString.setSpan(gmVar, 0, spannableString.length(), 33);
            editText.setText(editText.getText().insert(selectionEnd, spannableString));
            int length = selectionEnd + spannableString.length();
            editText.setSelection(length, length);
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override // x24
    public final boolean z() {
        return false;
    }

    @Override // x24
    public final void p() {
    }

    @Override // x24
    public final void t() {
    }

    @Override // x24
    public final void v() {
    }

    @Override // x24
    public final void g(ibc ibcVar) {
    }

    @Override // x24
    public final void i(TLRPC.StickerSetCovered stickerSetCovered) {
    }

    @Override // x24
    public final void j(int i) {
    }

    @Override // x24
    public final void q(TLRPC.StickerSetCovered stickerSetCovered) {
    }

    @Override // x24
    public final void r(int i) {
    }

    @Override // x24
    public final void s(ArrayList arrayList) {
    }

    @Override // x24
    public final void y(long j) {
    }

    @Override // x24
    public final void e(Object obj, Object obj2) {
    }

    @Override // x24
    public final void d(TLRPC.StickerSet stickerSet, TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override // x24
    public final void u(View view, Object obj, String str, Object obj2, boolean z, int i, int i2) {
    }

    @Override // x24
    public final void x(View view, TLRPC.Document document, String str, Object obj, v77 v77Var, boolean z, int i) {
    }
}
