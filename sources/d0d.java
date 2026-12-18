// default package

import android.content.Context;
import android.os.SystemClock;
import android.text.TextPaint;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class d0d {
    public final dq8 a;
    public ppb b;
    public String c;
    public boolean d;
    public le1 e;
    public tc8 f;
    public ArrayList g;
    public mpb h;
    public boolean i;
    public float j;
    public final x1b k = new x1b(this, (byte) 12);

    public d0d(dq8 dq8Var) {
        this.a = dq8Var;
    }

    public static boolean a(ug7 ug7Var, long j) {
        return (ug7Var == null || ug7Var.k == null || j == 0 || ug7Var.f1() <= 0 || ug7Var.r1) ? false : true;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00af  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(int i, npb npbVar, ug7 ug7Var) {
        String str;
        String str2 = null;
        npb npbVar2 = (npbVar == null || DictationAsr.K(i)) ? npbVar : null;
        String l = npbVar2 == null ? null : npbVar2.l();
        if (TextUtils.equals(l, this.c)) {
            return;
        }
        d();
        ppb ppbVar = this.b;
        if (ppbVar != null) {
            ppbVar.f();
            this.b = null;
        }
        this.c = l;
        dq8 dq8Var = this.a;
        if (npbVar2 != null) {
            ppb[] ppbVarArr = new ppb[1];
            long j = (ug7Var == null || ug7Var.F0() == null) ? 0L : ug7Var.F0().id;
            t6c t6cVar = new t6c(dq8Var, (byte) 17);
            if (a(ug7Var, j)) {
                String str3 = ug7Var.k.videoSpeechLanguage;
                String str4 = j + "|" + ep7.e1().getInt("videoCaptionsEpoch", 0) + "|";
                if (str3 == null || !str3.startsWith(str4)) {
                    str = null;
                    ppb ppbVar2 = new ppb(npbVar2, t6cVar, str, new gg(i, j, ug7Var), new gyc(this, ppbVarArr, (byte) 4));
                    this.b = ppbVar2;
                    ppbVarArr[0] = ppbVar2;
                    ppbVar2.d = 1;
                    if (a(ug7Var, j)) {
                        sr7 a0 = sr7.a0(i);
                        long B0 = ug7.B0(ug7Var.k);
                        int f1 = ug7Var.f1();
                        ppb ppbVar3 = this.b;
                        c0d c0dVar = new c0d(a0, B0, f1, j);
                        ppbVar3.p = c0dVar;
                        ppbVar3.r = false;
                        a0.a.b(new pf2(a0, B0, f1, j, new pnc((Object) ppbVar3, (Object) c0dVar, SystemClock.elapsedRealtime(), (byte) 9)));
                    }
                } else {
                    str2 = str3.substring(str4.length());
                }
            }
            str = str2;
            ppb ppbVar22 = new ppb(npbVar2, t6cVar, str, new gg(i, j, ug7Var), new gyc(this, ppbVarArr, (byte) 4));
            this.b = ppbVar22;
            ppbVarArr[0] = ppbVar22;
            ppbVar22.d = 1;
            if (a(ug7Var, j)) {
            }
        }
        dq8Var.a();
    }

    public final void c() {
        ppb ppbVar;
        PhotoViewer photoViewer = this.a.a;
        if (this.d || (ppbVar = this.b) == null || ppbVar.f == null) {
            return;
        }
        this.d = true;
        tc8 tc8Var = this.f;
        if (tc8Var == null) {
            tc8 tc8Var2 = new tc8(photoViewer.i0.getContext(), (byte) 1);
            this.f = tc8Var2;
            tc8Var2.setEnabled(false);
            this.f.setFocusable(false);
            this.f.setClickable(false);
            this.f.setBackgroundColor(0);
            this.f.setTextSize(1, 16.0f);
            this.f.setTypeface(cm.o());
            this.f.setGravity(17);
            this.f.setTextAlignment(4);
            this.f.setHorizontallyScrolling(false);
            this.f.setMaxLines(3);
            this.f.setBreakStrategy(2);
            this.f.setHyphenationFrequency(0);
            this.f.setPadding(cm.M(7.0f), cm.M(7.0f), cm.M(7.0f), cm.M(7.0f));
            this.f.setFrameColor(2130706432);
            this.f.setTextColor(-1);
            this.f.setTallFrame(true);
            this.f.setAlpha(0.0f);
            this.f.setImportantForAccessibility(2);
            ls8 ls8Var = photoViewer.i0;
            tc8 tc8Var3 = this.f;
            vs8 vs8Var = photoViewer.l3;
            ls8Var.addView(tc8Var3, vs8Var != null ? ls8Var.indexOfChild(vs8Var) : -1, zdf.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 0.0f));
        } else if (tc8Var.getParent() == null) {
            ls8 ls8Var2 = photoViewer.i0;
            tc8 tc8Var4 = this.f;
            vs8 vs8Var2 = photoViewer.l3;
            ls8Var2.addView(tc8Var4, vs8Var2 != null ? ls8Var2.indexOfChild(vs8Var2) : -1, zdf.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 0.0f));
        }
        ppb ppbVar2 = this.b;
        this.j = 0.0f;
        f();
        Context context = this.f.getContext();
        ls8 ls8Var3 = photoViewer.i0;
        f6c f6cVar = photoViewer.z2;
        re3 re3Var = ppbVar2.f;
        le1 le1Var = new le1(context, ls8Var3, f6cVar, re3Var == null ? "" : ns3.t(re3Var.q()), new gyc(this, ppbVar2, (byte) 5));
        this.e = le1Var;
        ppbVar2.q(0L, 0L, new e29(this, le1Var, ppbVar2, (byte) 20));
        tc8 tc8Var5 = this.f;
        x1b x1bVar = this.k;
        tc8Var5.removeCallbacks(x1bVar);
        this.f.postOnAnimation(x1bVar);
    }

    public final void d() {
        ppb ppbVar = this.b;
        if (ppbVar != null) {
            ppbVar.r();
        }
        le1 le1Var = this.e;
        if (le1Var != null) {
            le1Var.e();
            this.e = null;
        }
        this.d = false;
        this.g = null;
        this.h = null;
        tc8 tc8Var = this.f;
        if (tc8Var != null) {
            tc8Var.removeCallbacks(this.k);
            this.f.animate().cancel();
            this.f.setAlpha(0.0f);
            this.i = false;
        }
    }

    public final void e() {
        ppb ppbVar = this.b;
        if (ppbVar == null || ppbVar.f == null) {
            return;
        }
        if (this.d) {
            ep7.e1().edit().putBoolean("asr_video_captions", false).apply();
            d();
        } else {
            ep7.e1().edit().putBoolean("asr_video_captions", true).apply();
            c();
        }
        this.a.a();
    }

    public final void f() {
        PhotoViewer photoViewer = this.a.a;
        float min = (Math.min((photoViewer.i0.getWidth() > 0 ? photoViewer.i0.getWidth() : cm.q.x) - cm.M(32.0f), cm.M(460.0f)) - this.f.getPaddingLeft()) - this.f.getPaddingRight();
        if (min == this.j || min <= 0.0f) {
            return;
        }
        this.j = min;
        this.f.setMaxWidth(this.f.getPaddingRight() + this.f.getPaddingLeft() + ((int) Math.ceil(min)));
        TextPaint textPaint = new TextPaint(this.f.getPaint());
        ppb ppbVar = this.b;
        if (ppbVar != null) {
            ppbVar.p(new ie1(textPaint, (byte) 1), min * 0.96f, 2);
        }
    }
}
