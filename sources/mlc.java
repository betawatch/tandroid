// default package

import android.content.Context;
import android.text.TextPaint;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class mlc {
    public final uf8 a;
    public kdb b;
    public String c;
    public boolean d;
    public gd1 e;
    public m28 f;
    public ArrayList g;
    public hdb h;
    public boolean i;
    public final opa j = new opa(this, (byte) 13);

    public mlc(uf8 uf8Var) {
        this.a = uf8Var;
    }

    public final void a(int i, idb idbVar) {
        kdb kdbVar;
        no3 no3Var;
        idb idbVar2 = (idbVar == null || (DictationAsr.x(i) && qp3.h())) ? idbVar : null;
        String c = idbVar2 == null ? null : idbVar2.c();
        if (TextUtils.equals(c, this.c)) {
            return;
        }
        c();
        kdb kdbVar2 = this.b;
        if (kdbVar2 != null) {
            kdbVar2.c();
            this.b = null;
        }
        this.c = c;
        if (idbVar2 != null) {
            kdb kdbVar3 = new kdb(idbVar2, 0L, 0L, new bac(this, r9, (byte) 21));
            this.b = kdbVar3;
            kdb[] kdbVarArr = {kdbVar3};
            if (kdbVar3.f != null && yg7.e1().getBoolean("asr_video_captions", false) && (no3Var = (kdbVar = this.b).f) != null && (DictationAsr.D((lo3) no3Var.b) || DictationAsr.z((lo3) kdbVar.f.b))) {
                b();
            }
        }
        this.a.a();
    }

    public final void b() {
        kdb kdbVar;
        uf8 uf8Var = this.a;
        PhotoViewer photoViewer = uf8Var.a;
        if (this.d || (kdbVar = this.b) == null || kdbVar.f == null) {
            return;
        }
        this.d = true;
        m28 m28Var = this.f;
        if (m28Var == null) {
            m28 m28Var2 = new m28(photoViewer.f0.getContext(), (byte) 1);
            this.f = m28Var2;
            m28Var2.setEnabled(false);
            this.f.setFocusable(false);
            this.f.setClickable(false);
            this.f.setBackgroundColor(0);
            this.f.setTextSize(1, 16.0f);
            this.f.setTypeface(ol.o());
            this.f.setGravity(17);
            this.f.setTextAlignment(4);
            this.f.setHorizontallyScrolling(false);
            this.f.setMaxLines(3);
            this.f.setBreakStrategy(0);
            this.f.setPadding(ol.M(7.0f), ol.M(7.0f), ol.M(7.0f), ol.M(7.0f));
            this.f.setFrameColor(2130706432);
            this.f.setTextColor(-1);
            this.f.setTallFrame(true);
            this.f.setAlpha(0.0f);
            this.f.setImportantForAccessibility(2);
            ci8 ci8Var = photoViewer.f0;
            m28 m28Var3 = this.f;
            mi8 mi8Var = photoViewer.i3;
            ci8Var.addView(m28Var3, mi8Var != null ? ci8Var.indexOfChild(mi8Var) : -1, sye.d(-2, -2.0f, 49, 16.0f, 0.0f, 16.0f, 0.0f));
        } else if (m28Var.getParent() == null) {
            ci8 ci8Var2 = photoViewer.f0;
            m28 m28Var4 = this.f;
            mi8 mi8Var2 = photoViewer.i3;
            ci8Var2.addView(m28Var4, mi8Var2 != null ? ci8Var2.indexOfChild(mi8Var2) : -1, sye.d(-2, -2.0f, 49, 16.0f, 0.0f, 16.0f, 0.0f));
        }
        kdb kdbVar2 = this.b;
        kdbVar2.n = new dzb(uf8Var, (byte) 10);
        kdbVar2.d = 1;
        TextPaint textPaint = new TextPaint(this.f.getPaint());
        float width = (((photoViewer.f0.getWidth() > 0 ? photoViewer.f0.getWidth() : ol.q.x) - ol.M(32.0f)) - this.f.getPaddingLeft()) - this.f.getPaddingRight();
        kdbVar2.u = new dd1(textPaint, (byte) 1);
        kdbVar2.v = width * 0.96f;
        Context context = this.f.getContext();
        ci8 ci8Var3 = photoViewer.f0;
        rtb rtbVar = photoViewer.w2;
        no3 no3Var = kdbVar2.f;
        gd1 gd1Var = new gd1(context, ci8Var3, rtbVar, no3Var == null ? "" : cp3.t(no3Var.t()), new bac(this, kdbVar2, (byte) 22));
        this.e = gd1Var;
        kdbVar2.h(0L, 0L, new xs9(this, gd1Var, kdbVar2));
        m28 m28Var5 = this.f;
        opa opaVar = this.j;
        m28Var5.removeCallbacks(opaVar);
        this.f.postOnAnimation(opaVar);
    }

    public final void c() {
        kdb kdbVar = this.b;
        if (kdbVar != null) {
            kdbVar.i();
        }
        gd1 gd1Var = this.e;
        if (gd1Var != null) {
            gd1Var.e();
            this.e = null;
        }
        this.d = false;
        this.g = null;
        this.h = null;
        m28 m28Var = this.f;
        if (m28Var != null) {
            m28Var.removeCallbacks(this.j);
            this.f.animate().cancel();
            this.f.setAlpha(0.0f);
            this.i = false;
        }
    }

    public final void d() {
        kdb kdbVar = this.b;
        if (kdbVar == null || kdbVar.f == null) {
            return;
        }
        if (this.d) {
            yg7.e1().edit().putBoolean("asr_video_captions", false).apply();
            c();
        } else {
            yg7.e1().edit().putBoolean("asr_video_captions", true).apply();
            b();
        }
        this.a.a();
    }
}
