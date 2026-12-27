// default package

import android.text.SpannableString;
import android.text.Spanned;
import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class hb6 implements j84 {
    public final /* synthetic */ pb6 a;

    public hb6(pb6 pb6Var) {
        this.a = pb6Var;
    }

    @Override // j84
    public final boolean A() {
        return false;
    }

    @Override // j84
    public final long a() {
        return 0L;
    }

    @Override // j84
    public final boolean b() {
        return false;
    }

    @Override // j84
    public final boolean d() {
        return false;
    }

    @Override // j84
    public final int f() {
        return 0;
    }

    @Override // j84
    public final boolean h() {
        return false;
    }

    @Override // j84
    public final boolean k() {
        return false;
    }

    @Override // j84
    public final boolean l() {
        b14 editText = ((ynd) this.a.w0).getEditText();
        if (editText == null || editText.length() == 0) {
            return false;
        }
        editText.dispatchKeyEvent(new KeyEvent(0, 67));
        return true;
    }

    @Override // j84
    public final void m(String str) {
        ynd yndVar;
        b14 editText;
        l24[] l24VarArr;
        cb4 cb4Var = this.a.w0;
        if (!(cb4Var instanceof ynd) || (editText = (yndVar = (ynd) cb4Var).getEditText()) == null) {
            return;
        }
        int selectionEnd = editText.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            CharSequence m = o24.m(str, yndVar.getFontMetricsInt(), false, null, 0);
            if ((m instanceof Spanned) && (l24VarArr = (l24[]) ((Spanned) m).getSpans(0, m.length(), l24.class)) != null) {
                for (l24 l24Var : l24VarArr) {
                    l24Var.b = 0.85f;
                }
            }
            editText.setText(editText.getText().insert(selectionEnd, m));
            int length = selectionEnd + m.length();
            editText.setSelection(length, length);
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // j84
    public final void n() {
        pb6 pb6Var = this.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, pb6Var.v1, pb6Var.getContext());
        String M0 = oo6.M0(2131751991, null);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M0;
        dfVar.X = oo6.M0(2131751992, null);
        alertDialog$Builder.j(oo6.M0(2131752022, null), new s55((Object) this, (byte) 23));
        alertDialog$Builder.g(oo6.M0(2131752532, null), null);
        alertDialog$Builder.o();
    }

    @Override // j84
    public final float o() {
        return 0.0f;
    }

    @Override // j84
    public final void w(long j, TLRPC.Document document, String str, boolean z) {
        b14 editText = ((ynd) this.a.w0).getEditText();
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
            lk4.g(e, true);
        }
    }

    @Override // j84
    public final boolean z() {
        return false;
    }

    @Override // j84
    public final void p() {
    }

    @Override // j84
    public final void t() {
    }

    @Override // j84
    public final void v() {
    }

    @Override // j84
    public final void g(b9e b9eVar) {
    }

    @Override // j84
    public final void i(TLRPC.StickerSetCovered stickerSetCovered) {
    }

    @Override // j84
    public final void j(int i) {
    }

    @Override // j84
    public final void q(TLRPC.StickerSetCovered stickerSetCovered) {
    }

    @Override // j84
    public final void r(int i) {
    }

    @Override // j84
    public final void s(ArrayList arrayList) {
    }

    @Override // j84
    public final void y(long j) {
    }

    @Override // j84
    public final void e(Object obj, Object obj2) {
    }

    @Override // j84
    public final void c(TLRPC.StickerSet stickerSet, TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override // j84
    public final void u(View view, Object obj, String str, Object obj2, boolean z, int i, int i2) {
    }

    @Override // j84
    public final void x(View view, TLRPC.Document document, String str, Object obj, dh7 dh7Var, boolean z, int i) {
    }
}
