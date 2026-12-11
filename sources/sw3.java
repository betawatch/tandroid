// default package

import android.text.SpannableString;
import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class sw3 implements z34 {
    public final /* synthetic */ vw3 a;

    public sw3(vw3 vw3Var) {
        this.a = vw3Var;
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
    public final void j(int i) {
        vw3 vw3Var = this.a;
        if (vw3Var.b()) {
            vw3Var.y = i != 0;
            vw3Var.C();
            bva bvaVar = vw3Var.f;
            if (bvaVar != null) {
                bvaVar.K();
            }
        }
    }

    @Override // z34
    public final boolean k() {
        return false;
    }

    @Override // z34
    public final boolean l() {
        pw3 pw3Var = this.a.a;
        if (pw3Var.length() == 0) {
            return false;
        }
        pw3Var.dispatchKeyEvent(new KeyEvent(0, 67));
        return true;
    }

    @Override // z34
    public final void m(String str) {
        pw3 pw3Var = this.a.a;
        int selectionEnd = pw3Var.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            CharSequence m = ay3.m(str, pw3Var.getPaint().getFontMetricsInt(), false, null, 0);
            pw3Var.setText(pw3Var.getText().insert(selectionEnd, m));
            int length = selectionEnd + m.length();
            pw3Var.setSelection(length, length);
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override // z34
    public final void n() {
        vw3 vw3Var = this.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, vw3Var.M, vw3Var.getContext());
        String M0 = jh6.M0(2131752027, null);
        ce ceVar = alertDialog$Builder.a;
        ceVar.S = M0;
        ceVar.U = jh6.M0(2131752028, null);
        alertDialog$Builder.j(jh6.M0(2131752058, null), new lw3(this, (byte) 1));
        alertDialog$Builder.g(jh6.M0(2131752564, null), null);
        e eVar = vw3Var.h;
        if (eVar != null) {
            eVar.showDialog(ceVar);
        } else {
            alertDialog$Builder.o();
        }
    }

    @Override // z34
    public final float o() {
        return 0.0f;
    }

    @Override // z34
    public final void p() {
        e eVar = this.a.h;
        if (eVar == null) {
            new os8((e) new zv0(this, (byte) 2), 11, false).show();
        } else {
            eVar.showDialog(new os8(eVar, 11, false));
        }
    }

    @Override // z34
    public final void w(long j, TLRPC.Document document, String str, boolean z) {
        vw3 vw3Var = this.a;
        pw3 pw3Var = vw3Var.a;
        int selectionEnd = pw3Var.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            SpannableString spannableString = new SpannableString(str);
            an anVar = document != null ? new an(document, pw3Var.getPaint().getFontMetricsInt()) : new an(j, pw3Var.getPaint().getFontMetricsInt());
            anVar.cacheType = vw3Var.d.c;
            spannableString.setSpan(anVar, 0, spannableString.length(), 33);
            pw3Var.setText(pw3Var.getText().insert(selectionEnd, spannableString));
            int length = selectionEnd + spannableString.length();
            pw3Var.setSelection(length, length);
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override // z34
    public final boolean z() {
        return this.a.y;
    }

    @Override // z34
    public final void g(kec kecVar) {
    }

    @Override // z34
    public final void i(TLRPC.StickerSetCovered stickerSetCovered) {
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
