// default package

import android.text.SpannableString;
import android.text.Spanned;
import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class e18 implements y24 {
    public final /* synthetic */ l18 a;

    public e18(l18 l18Var) {
        this.a = l18Var;
    }

    @Override // y24
    public final boolean A() {
        return false;
    }

    @Override // y24
    public final long a() {
        return 0L;
    }

    @Override // y24
    public final boolean b() {
        return false;
    }

    @Override // y24
    public final boolean c() {
        return false;
    }

    @Override // y24
    public final int f() {
        return 0;
    }

    @Override // y24
    public final boolean h() {
        return false;
    }

    @Override // y24
    public final boolean k() {
        return false;
    }

    @Override // y24
    public final boolean l() {
        vv3 editText = ((vqb) this.a.z0).getEditText();
        if (editText == null || editText.length() == 0) {
            return false;
        }
        editText.dispatchKeyEvent(new KeyEvent(0, 67));
        return true;
    }

    @Override // y24
    public final void m(String str) {
        vqb vqbVar;
        vv3 editText;
        ww3[] ww3VarArr;
        p54 p54Var = this.a.z0;
        if (!(p54Var instanceof vqb) || (editText = (vqbVar = (vqb) p54Var).getEditText()) == null) {
            return;
        }
        int selectionEnd = editText.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            CharSequence m = zw3.m(str, vqbVar.getFontMetricsInt(), false, null, 0);
            if ((m instanceof Spanned) && (ww3VarArr = (ww3[]) ((Spanned) m).getSpans(0, m.length(), ww3.class)) != null) {
                for (ww3 ww3Var : ww3VarArr) {
                    ww3Var.b = 0.85f;
                }
            }
            editText.setText(editText.getText().insert(selectionEnd, m));
            int length = selectionEnd + m.length();
            editText.setSelection(length, length);
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    @Override // y24
    public final void n() {
        l18 l18Var = this.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, l18Var.w1, l18Var.getContext());
        String M0 = ve6.M0(2131752025, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        hdVar.U = ve6.M0(2131752026, null);
        alertDialog$Builder.j(ve6.M0(2131752056, null), new hp6(this, (byte) 28));
        alertDialog$Builder.g(ve6.M0(2131752562, null), null);
        alertDialog$Builder.o();
    }

    @Override // y24
    public final float o() {
        return 0.0f;
    }

    @Override // y24
    public final void w(long j, TLRPC.Document document, String str, boolean z) {
        gm gmVar;
        vv3 editText = ((vqb) this.a.z0).getEditText();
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
            ae4.g(e, true);
        }
    }

    @Override // y24
    public final boolean z() {
        return false;
    }

    @Override // y24
    public final void g(fbc fbcVar) {
    }

    @Override // y24
    public final void i(TLRPC.StickerSetCovered stickerSetCovered) {
    }

    @Override // y24
    public final void j(int i) {
    }

    @Override // y24
    public final void p() {
    }

    @Override // y24
    public final void q(TLRPC.StickerSetCovered stickerSetCovered) {
    }

    @Override // y24
    public final void r(int i) {
    }

    @Override // y24
    public final void s(ArrayList arrayList) {
    }

    @Override // y24
    public final void t() {
    }

    @Override // y24
    public final void v() {
    }

    @Override // y24
    public final void y(long j) {
    }

    @Override // y24
    public final void e(Object obj, Object obj2) {
    }

    @Override // y24
    public final void d(TLRPC.StickerSet stickerSet, TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override // y24
    public final void u(View view, Object obj, String str, Object obj2, boolean z, int i, int i2) {
    }

    @Override // y24
    public final void x(View view, TLRPC.Document document, String str, Object obj, w77 w77Var, boolean z, int i) {
    }
}
