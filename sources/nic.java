// default package

import android.content.Context;
import android.text.TextPaint;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class nic {
    public final dd8 a;
    public oab b;
    public String c;
    public boolean d;
    public je4 e;
    public xz7 f;
    public ArrayList g;
    public lab h;
    public boolean i;
    public final mpa j = new mpa(this, (byte) 11);

    public nic(dd8 dd8Var) {
        this.a = dd8Var;
    }

    public final void a(int i, mab mabVar) {
        oab oabVar;
        wn3 wn3Var;
        mab mabVar2 = (mabVar == null || (DictationAsr.x(i) && xo3.h())) ? mabVar : null;
        String g = mabVar2 == null ? null : mabVar2.g();
        if (TextUtils.equals(g, this.c)) {
            return;
        }
        c();
        oab oabVar2 = this.b;
        if (oabVar2 != null) {
            oabVar2.c();
            this.b = null;
        }
        this.c = g;
        if (mabVar2 != null) {
            oab oabVar3 = new oab(mabVar2, 0L, 0L, new mac(this, r9, (byte) 17));
            this.b = oabVar3;
            oab[] oabVarArr = {oabVar3};
            if (oabVar3.f != null && ye7.f1().getBoolean("asr_video_captions", false) && (wn3Var = (oabVar = this.b).f) != null && (DictationAsr.B((un3) wn3Var.b) || DictationAsr.z((un3) oabVar.f.b))) {
                b();
            }
        }
        this.a.a();
    }

    public final void b() {
        oab oabVar;
        dd8 dd8Var = this.a;
        PhotoViewer photoViewer = dd8Var.a;
        if (this.d || (oabVar = this.b) == null || oabVar.f == null) {
            return;
        }
        this.d = true;
        xz7 xz7Var = this.f;
        if (xz7Var == null) {
            xz7 xz7Var2 = new xz7(photoViewer.f0.getContext(), (byte) 1);
            this.f = xz7Var2;
            xz7Var2.setEnabled(false);
            this.f.setFocusable(false);
            this.f.setClickable(false);
            this.f.setBackgroundColor(0);
            this.f.setTextSize(1, 16.0f);
            this.f.setTypeface(hm.o());
            this.f.setGravity(17);
            this.f.setTextAlignment(4);
            this.f.setHorizontallyScrolling(false);
            this.f.setMaxLines(3);
            this.f.setBreakStrategy(0);
            this.f.setPadding(hm.L(7.0f), hm.L(7.0f), hm.L(7.0f), hm.L(7.0f));
            this.f.setFrameColor(2130706432);
            this.f.setTextColor(-1);
            this.f.setTallFrame(true);
            this.f.setAlpha(0.0f);
            this.f.setImportantForAccessibility(2);
            kf8 kf8Var = photoViewer.f0;
            xz7 xz7Var3 = this.f;
            uf8 uf8Var = photoViewer.i3;
            kf8Var.addView(xz7Var3, uf8Var != null ? kf8Var.indexOfChild(uf8Var) : -1, dve.d(-2, -2.0f, 49, 16.0f, 0.0f, 16.0f, 0.0f));
        } else if (xz7Var.getParent() == null) {
            kf8 kf8Var2 = photoViewer.f0;
            xz7 xz7Var4 = this.f;
            uf8 uf8Var2 = photoViewer.i3;
            kf8Var2.addView(xz7Var4, uf8Var2 != null ? kf8Var2.indexOfChild(uf8Var2) : -1, dve.d(-2, -2.0f, 49, 16.0f, 0.0f, 16.0f, 0.0f));
        }
        oab oabVar2 = this.b;
        oabVar2.n = new lrb(dd8Var, (byte) 13);
        oabVar2.d = 1;
        TextPaint textPaint = new TextPaint(this.f.getPaint());
        float width = (((photoViewer.f0.getWidth() > 0 ? photoViewer.f0.getWidth() : hm.q.x) - hm.L(32.0f)) - this.f.getPaddingLeft()) - this.f.getPaddingRight();
        oabVar2.u = new gd1(textPaint, (byte) 1);
        oabVar2.v = width * 0.96f;
        Context context = this.f.getContext();
        kf8 kf8Var3 = photoViewer.f0;
        wqb wqbVar = photoViewer.w2;
        wn3 wn3Var = oabVar2.f;
        je4 je4Var = new je4(context, kf8Var3, wqbVar, wn3Var == null ? "" : io3.t(wn3Var.t()), new mac(this, oabVar2, (byte) 18));
        this.e = je4Var;
        oabVar2.h(0L, 0L, new gq9(this, je4Var, oabVar2));
        xz7 xz7Var5 = this.f;
        mpa mpaVar = this.j;
        xz7Var5.removeCallbacks(mpaVar);
        this.f.postOnAnimation(mpaVar);
    }

    public final void c() {
        oab oabVar = this.b;
        if (oabVar != null) {
            oabVar.i();
        }
        je4 je4Var = this.e;
        if (je4Var != null) {
            je4Var.f = null;
            v31 v31Var = (v31) je4Var.g;
            if (v31Var != null) {
                v31Var.b();
                je4Var.g = null;
            }
            this.e = null;
        }
        this.d = false;
        this.g = null;
        this.h = null;
        xz7 xz7Var = this.f;
        if (xz7Var != null) {
            xz7Var.removeCallbacks(this.j);
            this.f.animate().cancel();
            this.f.setAlpha(0.0f);
            this.i = false;
        }
    }

    public final void d() {
        oab oabVar = this.b;
        if (oabVar == null || oabVar.f == null) {
            return;
        }
        if (this.d) {
            ye7.f1().edit().putBoolean("asr_video_captions", false).apply();
            c();
        } else {
            ye7.f1().edit().putBoolean("asr_video_captions", true).apply();
            b();
        }
        this.a.a();
    }
}
