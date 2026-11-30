// default package

import android.text.SpannableString;
import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class tu3 implements b24 {
    public final /* synthetic */ vu3 a;

    public tu3(vu3 vu3Var) {
        this.a = vu3Var;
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
    public final void j(int i) {
        vu3 vu3Var = this.a;
        if (vu3Var.b()) {
            vu3Var.y = i != 0;
            vu3Var.y();
            rqa rqaVar = vu3Var.f;
            if (rqaVar != null) {
                rqaVar.R();
            }
        }
    }

    @Override // b24
    public final boolean k() {
        return false;
    }

    @Override // b24
    public final boolean l() {
        qu3 qu3Var = this.a.a;
        if (qu3Var.length() == 0) {
            return false;
        }
        qu3Var.dispatchKeyEvent(new KeyEvent(0, 67));
        return true;
    }

    @Override // b24
    public final void m(String str) {
        qu3 qu3Var = this.a.a;
        int selectionEnd = qu3Var.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            CharSequence m = bw3.m(str, qu3Var.getPaint().getFontMetricsInt(), false, null, 0);
            qu3Var.setText(qu3Var.getText().insert(selectionEnd, m));
            int length = selectionEnd + m.length();
            qu3Var.setSelection(length, length);
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override // b24
    public final void n() {
        vu3 vu3Var = this.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, vu3Var.N, vu3Var.getContext());
        String M0 = xd6.M0(2131752025, null);
        id idVar = alertDialog$Builder.a;
        idVar.S = M0;
        idVar.U = xd6.M0(2131752026, null);
        alertDialog$Builder.j(xd6.M0(2131752056, null), new hu2(this, (byte) 29));
        alertDialog$Builder.g(xd6.M0(2131752562, null), null);
        e eVar = vu3Var.h;
        if (eVar != null) {
            eVar.showDialog(idVar);
        } else {
            alertDialog$Builder.o();
        }
    }

    @Override // b24
    public final float o() {
        return 0.0f;
    }

    @Override // b24
    public final void p() {
        e eVar = this.a.h;
        if (eVar == null) {
            new io8((e) new qu0(this, (byte) 2), 11, false).show();
        } else {
            eVar.showDialog(new io8(eVar, 11, false));
        }
    }

    @Override // b24
    public final void w(long j, TLRPC.Document document, String str, boolean z) {
        vu3 vu3Var = this.a;
        qu3 qu3Var = vu3Var.a;
        int selectionEnd = qu3Var.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            SpannableString spannableString = new SpannableString(str);
            hm hmVar = document != null ? new hm(document, qu3Var.getPaint().getFontMetricsInt()) : new hm(j, qu3Var.getPaint().getFontMetricsInt());
            hmVar.cacheType = vu3Var.d.c;
            spannableString.setSpan(hmVar, 0, spannableString.length(), 33);
            qu3Var.setText(qu3Var.getText().insert(selectionEnd, spannableString));
            int length = selectionEnd + spannableString.length();
            qu3Var.setSelection(length, length);
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override // b24
    public final boolean z() {
        return this.a.y;
    }

    @Override // b24
    public final void g(aac aacVar) {
    }

    @Override // b24
    public final void i(TLRPC.StickerSetCovered stickerSetCovered) {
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
