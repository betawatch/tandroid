// default package

import android.text.SpannableString;
import android.text.Spanned;
import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ty7 implements y14 {
    public final /* synthetic */ az7 a;

    public ty7(az7 az7Var) {
        this.a = az7Var;
    }

    @Override // y14
    public final boolean A() {
        return false;
    }

    @Override // y14
    public final long a() {
        return 0L;
    }

    @Override // y14
    public final boolean b() {
        return false;
    }

    @Override // y14
    public final boolean c() {
        return false;
    }

    @Override // y14
    public final int f() {
        return 0;
    }

    @Override // y14
    public final boolean h() {
        return false;
    }

    @Override // y14
    public final boolean k() {
        return false;
    }

    @Override // y14
    public final boolean l() {
        tu3 editText = ((hob) this.a.t0).getEditText();
        if (editText == null || editText.length() == 0) {
            return false;
        }
        editText.dispatchKeyEvent(new KeyEvent(0, 67));
        return true;
    }

    @Override // y14
    public final void m(String str) {
        hob hobVar;
        tu3 editText;
        vv3[] vv3VarArr;
        q44 q44Var = this.a.t0;
        if (!(q44Var instanceof hob) || (editText = (hobVar = (hob) q44Var).getEditText()) == null) {
            return;
        }
        int selectionEnd = editText.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            CharSequence m = yv3.m(str, hobVar.getFontMetricsInt(), false, null, 0);
            if ((m instanceof Spanned) && (vv3VarArr = (vv3[]) ((Spanned) m).getSpans(0, m.length(), vv3.class)) != null) {
                for (vv3 vv3Var : vv3VarArr) {
                    vv3Var.b = 0.85f;
                }
            }
            editText.setText(editText.getText().insert(selectionEnd, m));
            int length = selectionEnd + m.length();
            editText.setSelection(length, length);
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override // y14
    public final void n() {
        az7 az7Var = this.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, az7Var.q1, az7Var.getContext());
        String M0 = sc6.M0(2131752025, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        hdVar.U = sc6.M0(2131752026, null);
        alertDialog$Builder.j(sc6.M0(2131752056, null), new gn6(this, (byte) 28));
        alertDialog$Builder.g(sc6.M0(2131752562, null), null);
        alertDialog$Builder.o();
    }

    @Override // y14
    public final float o() {
        return 0.0f;
    }

    @Override // y14
    public final void w(long j, TLRPC.Document document, String str, boolean z) {
        gm gmVar;
        tu3 editText = ((hob) this.a.t0).getEditText();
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
            yc4.g(e, true);
        }
    }

    @Override // y14
    public final boolean z() {
        return false;
    }

    @Override // y14
    public final void p() {
    }

    @Override // y14
    public final void t() {
    }

    @Override // y14
    public final void v() {
    }

    @Override // y14
    public final void g(t8c t8cVar) {
    }

    @Override // y14
    public final void i(TLRPC.StickerSetCovered stickerSetCovered) {
    }

    @Override // y14
    public final void j(int i) {
    }

    @Override // y14
    public final void q(TLRPC.StickerSetCovered stickerSetCovered) {
    }

    @Override // y14
    public final void r(int i) {
    }

    @Override // y14
    public final void s(ArrayList arrayList) {
    }

    @Override // y14
    public final void y(long j) {
    }

    @Override // y14
    public final void e(Object obj, Object obj2) {
    }

    @Override // y14
    public final void d(TLRPC.StickerSet stickerSet, TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override // y14
    public final void u(View view, Object obj, String str, Object obj2, boolean z, int i, int i2) {
    }

    @Override // y14
    public final void x(View view, TLRPC.Document document, String str, Object obj, u57 u57Var, boolean z, int i) {
    }
}
