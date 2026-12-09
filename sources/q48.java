// default package

import android.text.SpannableString;
import android.text.Spanned;
import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class q48 implements b44 {
    public final /* synthetic */ y48 a;

    public q48(y48 y48Var) {
        this.a = y48Var;
    }

    @Override // b44
    public final boolean A() {
        return false;
    }

    @Override // b44
    public final long a() {
        return 0L;
    }

    @Override // b44
    public final boolean b() {
        return false;
    }

    @Override // b44
    public final boolean c() {
        return false;
    }

    @Override // b44
    public final int f() {
        return 0;
    }

    @Override // b44
    public final boolean h() {
        return false;
    }

    @Override // b44
    public final boolean k() {
        return false;
    }

    @Override // b44
    public final boolean l() {
        yw3 editText = ((gub) this.a.j0).getEditText();
        if (editText == null || editText.length() == 0) {
            return false;
        }
        editText.dispatchKeyEvent(new KeyEvent(0, 67));
        return true;
    }

    @Override // b44
    public final void m(String str) {
        gub gubVar;
        yw3 editText;
        ay3[] ay3VarArr;
        r64 r64Var = this.a.j0;
        if (!(r64Var instanceof gub) || (editText = (gubVar = (gub) r64Var).getEditText()) == null) {
            return;
        }
        int selectionEnd = editText.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            CharSequence m = dy3.m(str, gubVar.getFontMetricsInt(), false, null, 0);
            if ((m instanceof Spanned) && (ay3VarArr = (ay3[]) ((Spanned) m).getSpans(0, m.length(), ay3.class)) != null) {
                for (ay3 ay3Var : ay3VarArr) {
                    ay3Var.b = 0.85f;
                }
            }
            editText.setText(editText.getText().insert(selectionEnd, m));
            int length = selectionEnd + m.length();
            editText.setSelection(length, length);
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override // b44
    public final void n() {
        y48 y48Var = this.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, y48Var.g1, y48Var.getContext());
        String M0 = kh6.M0(2131752026, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = kh6.M0(2131752027, null);
        alertDialog$Builder.j(kh6.M0(2131752057, null), new dp6(this, (byte) 28));
        alertDialog$Builder.g(kh6.M0(2131752563, null), null);
        alertDialog$Builder.o();
    }

    @Override // b44
    public final float o() {
        return 0.0f;
    }

    @Override // b44
    public final void w(long j, TLRPC.Document document, String str, boolean z) {
        bn bnVar;
        yw3 editText = ((gub) this.a.j0).getEditText();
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
            mf4.g(e, true);
        }
    }

    @Override // b44
    public final boolean z() {
        return false;
    }

    @Override // b44
    public final void g(pec pecVar) {
    }

    @Override // b44
    public final void i(TLRPC.StickerSetCovered stickerSetCovered) {
    }

    @Override // b44
    public final void j(int i) {
    }

    @Override // b44
    public final void p() {
    }

    @Override // b44
    public final void q(TLRPC.StickerSetCovered stickerSetCovered) {
    }

    @Override // b44
    public final void r(int i) {
    }

    @Override // b44
    public final void s(ArrayList arrayList) {
    }

    @Override // b44
    public final void t() {
    }

    @Override // b44
    public final void v() {
    }

    @Override // b44
    public final void y(long j) {
    }

    @Override // b44
    public final void e(Object obj, Object obj2) {
    }

    @Override // b44
    public final void d(TLRPC.StickerSet stickerSet, TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override // b44
    public final void u(View view, Object obj, String str, Object obj2, boolean z, int i, int i2) {
    }

    @Override // b44
    public final void x(View view, TLRPC.Document document, String str, Object obj, la7 la7Var, boolean z, int i) {
    }
}
