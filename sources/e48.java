// default package

import android.text.SpannableString;
import android.text.Spanned;
import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class e48 implements z34 {
    public final /* synthetic */ m48 a;

    public e48(m48 m48Var) {
        this.a = m48Var;
    }

    @Override // z34
    public final boolean A() {
        return false;
    }

    @Override // z34
    public final long a() {
        return 0L;
    }

    @Override // z34
    public final boolean b() {
        return false;
    }

    @Override // z34
    public final boolean c() {
        return false;
    }

    @Override // z34
    public final int f() {
        return 0;
    }

    @Override // z34
    public final boolean h() {
        return false;
    }

    @Override // z34
    public final boolean k() {
        return false;
    }

    @Override // z34
    public final boolean l() {
        ww3 editText = ((bub) this.a.j0).getEditText();
        if (editText == null || editText.length() == 0) {
            return false;
        }
        editText.dispatchKeyEvent(new KeyEvent(0, 67));
        return true;
    }

    @Override // z34
    public final void m(String str) {
        bub bubVar;
        ww3 editText;
        xx3[] xx3VarArr;
        p64 p64Var = this.a.j0;
        if (!(p64Var instanceof bub) || (editText = (bubVar = (bub) p64Var).getEditText()) == null) {
            return;
        }
        int selectionEnd = editText.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            CharSequence m = ay3.m(str, bubVar.getFontMetricsInt(), false, null, 0);
            if ((m instanceof Spanned) && (xx3VarArr = (xx3[]) ((Spanned) m).getSpans(0, m.length(), xx3.class)) != null) {
                for (xx3 xx3Var : xx3VarArr) {
                    xx3Var.b = 0.85f;
                }
            }
            editText.setText(editText.getText().insert(selectionEnd, m));
            int length = selectionEnd + m.length();
            editText.setSelection(length, length);
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override // z34
    public final void n() {
        m48 m48Var = this.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, m48Var.g1, m48Var.getContext());
        String M0 = jh6.M0(2131752027, null);
        ce ceVar = alertDialog$Builder.a;
        ceVar.S = M0;
        ceVar.U = jh6.M0(2131752028, null);
        alertDialog$Builder.j(jh6.M0(2131752058, null), new cp6(this, (byte) 28));
        alertDialog$Builder.g(jh6.M0(2131752564, null), null);
        alertDialog$Builder.o();
    }

    @Override // z34
    public final float o() {
        return 0.0f;
    }

    @Override // z34
    public final void w(long j, TLRPC.Document document, String str, boolean z) {
        an anVar;
        ww3 editText = ((bub) this.a.j0).getEditText();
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
                anVar = new an(document.id, 1.0f, editText.getPaint().getFontMetricsInt());
                anVar.document = document;
            } else {
                anVar = new an(j, 1.0f, editText.getPaint().getFontMetricsInt());
            }
            spannableString.setSpan(anVar, 0, spannableString.length(), 33);
            editText.setText(editText.getText().insert(selectionEnd, spannableString));
            int length = selectionEnd + spannableString.length();
            editText.setSelection(length, length);
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override // z34
    public final boolean z() {
        return false;
    }

    @Override // z34
    public final void g(kec kecVar) {
    }

    @Override // z34
    public final void i(TLRPC.StickerSetCovered stickerSetCovered) {
    }

    @Override // z34
    public final void j(int i) {
    }

    @Override // z34
    public final void p() {
    }

    @Override // z34
    public final void q(TLRPC.StickerSetCovered stickerSetCovered) {
    }

    @Override // z34
    public final void r(int i) {
    }

    @Override // z34
    public final void s(ArrayList arrayList) {
    }

    @Override // z34
    public final void t() {
    }

    @Override // z34
    public final void v() {
    }

    @Override // z34
    public final void y(long j) {
    }

    @Override // z34
    public final void e(Object obj, Object obj2) {
    }

    @Override // z34
    public final void d(TLRPC.StickerSet stickerSet, TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override // z34
    public final void u(View view, Object obj, String str, Object obj2, boolean z, int i, int i2) {
    }

    @Override // z34
    public final void x(View view, TLRPC.Document document, String str, Object obj, y97 y97Var, boolean z, int i) {
    }
}
