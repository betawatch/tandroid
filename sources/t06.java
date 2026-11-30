// default package

import android.text.SpannableString;
import android.text.Spanned;
import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class t06 implements b24 {
    public final /* synthetic */ b16 a;

    public t06(b16 b16Var) {
        this.a = b16Var;
    }

    @Override // b24
    public final boolean A() {
        return false;
    }

    @Override // b24
    public final long a() {
        return 0L;
    }

    @Override // b24
    public final boolean b() {
        return false;
    }

    @Override // b24
    public final boolean c() {
        return false;
    }

    @Override // b24
    public final int f() {
        return 0;
    }

    @Override // b24
    public final boolean h() {
        return false;
    }

    @Override // b24
    public final boolean k() {
        return false;
    }

    @Override // b24
    public final boolean l() {
        wu3 editText = ((ppb) this.a.I0).getEditText();
        if (editText == null || editText.length() == 0) {
            return false;
        }
        editText.dispatchKeyEvent(new KeyEvent(0, 67));
        return true;
    }

    @Override // b24
    public final void m(String str) {
        ppb ppbVar;
        wu3 editText;
        yv3[] yv3VarArr;
        t44 t44Var = this.a.I0;
        if (!(t44Var instanceof ppb) || (editText = (ppbVar = (ppb) t44Var).getEditText()) == null) {
            return;
        }
        int selectionEnd = editText.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            CharSequence m = bw3.m(str, ppbVar.getFontMetricsInt(), false, null, 0);
            if ((m instanceof Spanned) && (yv3VarArr = (yv3[]) ((Spanned) m).getSpans(0, m.length(), yv3.class)) != null) {
                for (yv3 yv3Var : yv3VarArr) {
                    yv3Var.b = 0.85f;
                }
            }
            editText.setText(editText.getText().insert(selectionEnd, m));
            int length = selectionEnd + m.length();
            editText.setSelection(length, length);
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override // b24
    public final void n() {
        b16 b16Var = this.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, b16Var.G1, b16Var.getContext());
        String M0 = xd6.M0(2131752025, null);
        id idVar = alertDialog$Builder.a;
        idVar.S = M0;
        idVar.U = xd6.M0(2131752026, null);
        alertDialog$Builder.j(xd6.M0(2131752056, null), new n25((Object) this, (byte) 18));
        alertDialog$Builder.g(xd6.M0(2131752562, null), null);
        alertDialog$Builder.o();
    }

    @Override // b24
    public final float o() {
        return 0.0f;
    }

    @Override // b24
    public final void w(long j, TLRPC.Document document, String str, boolean z) {
        wu3 editText = ((ppb) this.a.I0).getEditText();
        if (editText == null) {
            return;
        }
        int selectionEnd = editText.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            SpannableString spannableString = new SpannableString(str);
            spannableString.setSpan(document != null ? new hm(document, editText.getPaint().getFontMetricsInt()) : new hm(j, editText.getPaint().getFontMetricsInt()), 0, spannableString.length(), 33);
            editText.setText(editText.getText().insert(selectionEnd, spannableString));
            int length = selectionEnd + spannableString.length();
            editText.setSelection(length, length);
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override // b24
    public final boolean z() {
        return false;
    }

    @Override // b24
    public final void g(aac aacVar) {
    }

    @Override // b24
    public final void i(TLRPC.StickerSetCovered stickerSetCovered) {
    }

    @Override // b24
    public final void j(int i) {
    }

    @Override // b24
    public final void p() {
    }

    @Override // b24
    public final void q(TLRPC.StickerSetCovered stickerSetCovered) {
    }

    @Override // b24
    public final void r(int i) {
    }

    @Override // b24
    public final void s(ArrayList arrayList) {
    }

    @Override // b24
    public final void t() {
    }

    @Override // b24
    public final void v() {
    }

    @Override // b24
    public final void y(long j) {
    }

    @Override // b24
    public final void e(Object obj, Object obj2) {
    }

    @Override // b24
    public final void d(TLRPC.StickerSet stickerSet, TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override // b24
    public final void u(View view, Object obj, String str, Object obj2, boolean z, int i, int i2) {
    }

    @Override // b24
    public final void x(View view, TLRPC.Document document, String str, Object obj, w67 w67Var, boolean z, int i) {
    }
}
