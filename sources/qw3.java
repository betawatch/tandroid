// default package

import android.text.SpannableString;
import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class qw3 implements x34 {
    public final /* synthetic */ tw3 a;

    public qw3(tw3 tw3Var) {
        this.a = tw3Var;
    }

    @Override // x34
    public final boolean A() {
        return false;
    }

    @Override // x34
    public final long a() {
        return 0L;
    }

    @Override // x34
    public final boolean b() {
        return false;
    }

    @Override // x34
    public final boolean c() {
        return false;
    }

    @Override // x34
    public final int f() {
        return 0;
    }

    @Override // x34
    public final boolean h() {
        return false;
    }

    @Override // x34
    public final void j(int i) {
        tw3 tw3Var = this.a;
        if (tw3Var.b()) {
            tw3Var.y = i != 0;
            tw3Var.C();
            kua kuaVar = tw3Var.f;
            if (kuaVar != null) {
                kuaVar.K();
            }
        }
    }

    @Override // x34
    public final boolean k() {
        return false;
    }

    @Override // x34
    public final boolean l() {
        mw3 mw3Var = this.a.a;
        if (mw3Var.length() == 0) {
            return false;
        }
        mw3Var.dispatchKeyEvent(new KeyEvent(0, 67));
        return true;
    }

    @Override // x34
    public final void m(String str) {
        mw3 mw3Var = this.a.a;
        int selectionEnd = mw3Var.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            CharSequence m = yx3.m(str, mw3Var.getPaint().getFontMetricsInt(), false, null, 0);
            mw3Var.setText(mw3Var.getText().insert(selectionEnd, m));
            int length = selectionEnd + m.length();
            mw3Var.setSelection(length, length);
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override // x34
    public final void n() {
        tw3 tw3Var = this.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, tw3Var.M, tw3Var.getContext());
        String M0 = fg6.M0(2131752026, null);
        wd wdVar = alertDialog$Builder.a;
        wdVar.S = M0;
        wdVar.U = fg6.M0(2131752027, null);
        alertDialog$Builder.j(fg6.M0(2131752057, null), new ow3(this, (byte) 0));
        alertDialog$Builder.g(fg6.M0(2131752563, null), null);
        e eVar = tw3Var.h;
        if (eVar != null) {
            eVar.showDialog(wdVar);
        } else {
            alertDialog$Builder.o();
        }
    }

    @Override // x34
    public final float o() {
        return 0.0f;
    }

    @Override // x34
    public final void p() {
        e eVar = this.a.h;
        if (eVar == null) {
            new tr8((e) new uv0(this, (byte) 2), 11, false).show();
        } else {
            eVar.showDialog(new tr8(eVar, 11, false));
        }
    }

    @Override // x34
    public final void w(long j, TLRPC.Document document, String str, boolean z) {
        tw3 tw3Var = this.a;
        mw3 mw3Var = tw3Var.a;
        int selectionEnd = mw3Var.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            SpannableString spannableString = new SpannableString(str);
            um umVar = document != null ? new um(document, mw3Var.getPaint().getFontMetricsInt()) : new um(j, mw3Var.getPaint().getFontMetricsInt());
            umVar.cacheType = tw3Var.d.c;
            spannableString.setSpan(umVar, 0, spannableString.length(), 33);
            mw3Var.setText(mw3Var.getText().insert(selectionEnd, spannableString));
            int length = selectionEnd + spannableString.length();
            mw3Var.setSelection(length, length);
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override // x34
    public final boolean z() {
        return this.a.y;
    }

    @Override // x34
    public final void g(vdc vdcVar) {
    }

    @Override // x34
    public final void i(TLRPC.StickerSetCovered stickerSetCovered) {
    }

    @Override // x34
    public final void q(TLRPC.StickerSetCovered stickerSetCovered) {
    }

    @Override // x34
    public final void r(int i) {
    }

    @Override // x34
    public final void s(ArrayList arrayList) {
    }

    @Override // x34
    public final void t() {
    }

    @Override // x34
    public final void v() {
    }

    @Override // x34
    public final void y(long j) {
    }

    @Override // x34
    public final void e(Object obj, Object obj2) {
    }

    @Override // x34
    public final void d(TLRPC.StickerSet stickerSet, TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override // x34
    public final void u(View view, Object obj, String str, Object obj2, boolean z, int i, int i2) {
    }

    @Override // x34
    public final void x(View view, TLRPC.Document document, String str, Object obj, g97 g97Var, boolean z, int i) {
    }
}
