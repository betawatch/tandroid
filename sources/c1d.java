// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextPaint;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class c1d {
    public static final LinkedHashSet l = new LinkedHashSet();
    public final rq8 a;
    public rqb b;
    public String c;
    public boolean d;
    public jf1 e;
    public id8 f;
    public ArrayList g;
    public oqb h;
    public boolean i;
    public float j;
    public final l2b k = new l2b(this, (byte) 13);

    public c1d(rq8 rq8Var) {
        this.a = rq8Var;
    }

    public static String a(int i, qh7 qh7Var) {
        if (qh7Var == null || qh7Var.k == null) {
            return null;
        }
        return i + "|" + qh7.E0(qh7Var.k) + "|" + qh7Var.i1();
    }

    public static String b(qh7 qh7Var, long j) {
        if (!d(qh7Var, j)) {
            return null;
        }
        String str = qh7Var.k.videoSpeechLanguage;
        String str2 = j + "|" + cq7.g1().getInt("videoCaptionsEpoch", 0) + "|";
        if (str == null || !str.startsWith(str2)) {
            return null;
        }
        return str.substring(str2.length());
    }

    public static boolean c() {
        SharedPreferences g1 = cq7.g1();
        return !g1.getBoolean("asr_video_captions_explicit", false) || g1.getBoolean("asr_video_captions", false);
    }

    public static boolean d(qh7 qh7Var, long j) {
        return (qh7Var == null || qh7Var.k == null || j == 0 || qh7Var.i1() <= 0 || qh7Var.r1) ? false : true;
    }

    public static void e(int i, qh7 qh7Var, long j, String str) {
        if (d(qh7Var, j)) {
            String str2 = j + "|" + cq7.g1().getInt("videoCaptionsEpoch", 0) + "|" + str;
            if (str2.equals(qh7Var.k.videoSpeechLanguage)) {
                return;
            }
            qh7Var.k.videoSpeechLanguage = str2;
            qs7.a0(i).c2(qh7.E0(qh7Var.k), qh7Var.k);
        }
    }

    public static void g(boolean z) {
        cq7.g1().edit().putBoolean("asr_video_captions", z).putBoolean("asr_video_captions_explicit", true).apply();
        if (z) {
            return;
        }
        l.clear();
        tb2.d();
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00c9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(int i, pqb pqbVar, qh7 qh7Var) {
        boolean z;
        b1d b1dVar;
        boolean contains;
        pqb pqbVar2 = (pqbVar == null || DictationAsr.U(i)) ? pqbVar : null;
        String n = pqbVar2 == null ? null : pqbVar2.n();
        if (TextUtils.equals(n, this.c)) {
            return;
        }
        i();
        rqb rqbVar = this.b;
        if (rqbVar != null) {
            rqbVar.e();
            this.b = null;
        }
        this.c = n;
        if (pqbVar2 != null) {
            rqb[] rqbVarArr = new rqb[1];
            long j = (qh7Var == null || qh7Var.I0() == null) ? 0L : qh7Var.I0().id;
            if (!cq7.g1().getBoolean("asr_video_captions", false)) {
                if (c()) {
                    String a = a(i, qh7Var);
                    if (a == null) {
                        contains = false;
                    } else {
                        LinkedHashSet linkedHashSet = l;
                        synchronized (linkedHashSet) {
                            contains = linkedHashSet.contains(a);
                        }
                    }
                    if (contains) {
                    }
                }
                z = false;
                rqb rqbVar2 = new rqb(pqbVar2, new p0c((Object) this.a, (byte) 22), b(qh7Var, j), new qb2(i, qh7Var, j, (byte) 1), new wqc((Object) this, (Object) rqbVarArr, z, (byte) 3));
                this.b = rqbVar2;
                rqbVarArr[0] = rqbVar2;
                rqbVar2.d = 1;
                if (qh7Var != null) {
                    rqbVar2.g = DictationAsr.y(i, qh7.E0(qh7Var.k), qh7Var);
                }
                b1dVar = d(qh7Var, j) ? new b1d(qs7.a0(i), qh7.E0(qh7Var.k), qh7Var.i1(), j) : null;
                if (b1dVar != null) {
                    this.b.s(b1dVar);
                }
            }
            z = true;
            rqb rqbVar22 = new rqb(pqbVar2, new p0c((Object) this.a, (byte) 22), b(qh7Var, j), new qb2(i, qh7Var, j, (byte) 1), new wqc((Object) this, (Object) rqbVarArr, z, (byte) 3));
            this.b = rqbVar22;
            rqbVarArr[0] = rqbVar22;
            rqbVar22.d = 1;
            if (qh7Var != null) {
            }
            if (d(qh7Var, j)) {
            }
            if (b1dVar != null) {
            }
        }
        this.a.a();
    }

    public final void h() {
        rqb rqbVar;
        PhotoViewer photoViewer = this.a.a;
        if (this.d || (rqbVar = this.b) == null || rqbVar.f == null) {
            return;
        }
        this.d = true;
        id8 id8Var = this.f;
        if (id8Var == null) {
            id8 id8Var2 = new id8(photoViewer.i0.getContext(), (byte) 1);
            this.f = id8Var2;
            id8Var2.setEnabled(false);
            this.f.setFocusable(false);
            this.f.setClickable(false);
            this.f.setBackgroundColor(0);
            this.f.setTextSize(1, 16.0f);
            this.f.setTypeface(cn.o());
            this.f.setGravity(17);
            this.f.setTextAlignment(4);
            this.f.setHorizontallyScrolling(false);
            this.f.setMaxLines(3);
            this.f.setBreakStrategy(2);
            this.f.setHyphenationFrequency(0);
            this.f.setPadding(cn.M(7.0f), cn.M(7.0f), cn.M(7.0f), cn.M(7.0f));
            this.f.setFrameColor(2130706432);
            this.f.setTextColor(-1);
            this.f.setTallFrame(true);
            this.f.setAlpha(0.0f);
            this.f.setImportantForAccessibility(2);
            ys8 ys8Var = photoViewer.i0;
            id8 id8Var3 = this.f;
            it8 it8Var = photoViewer.l3;
            ys8Var.addView(id8Var3, it8Var != null ? ys8Var.indexOfChild(it8Var) : -1, eff.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 0.0f));
        } else if (id8Var.getParent() == null) {
            ys8 ys8Var2 = photoViewer.i0;
            id8 id8Var4 = this.f;
            it8 it8Var2 = photoViewer.l3;
            ys8Var2.addView(id8Var4, it8Var2 != null ? ys8Var2.indexOfChild(it8Var2) : -1, eff.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 0.0f));
        }
        rqb rqbVar2 = this.b;
        this.j = 0.0f;
        k();
        Context context = this.f.getContext();
        ys8 ys8Var3 = photoViewer.i0;
        z6c z6cVar = photoViewer.z2;
        z63 z63Var = rqbVar2.f;
        jf1 jf1Var = new jf1(context, ys8Var3, z6cVar, z63Var == null ? "" : st3.t(z63Var.o()), new yvc(this, rqbVar2, (byte) 13));
        this.e = jf1Var;
        rqbVar2.t(0L, 0L, new xg8((Object) this, (Object) jf1Var, (Object) rqbVar2, (byte) 21));
        id8 id8Var5 = this.f;
        l2b l2bVar = this.k;
        id8Var5.removeCallbacks(l2bVar);
        this.f.postOnAnimation(l2bVar);
    }

    public final void i() {
        rqb rqbVar = this.b;
        if (rqbVar != null) {
            rqbVar.u();
        }
        jf1 jf1Var = this.e;
        if (jf1Var != null) {
            jf1Var.e();
            this.e = null;
        }
        this.d = false;
        this.g = null;
        this.h = null;
        id8 id8Var = this.f;
        if (id8Var != null) {
            id8Var.removeCallbacks(this.k);
            this.f.animate().cancel();
            this.f.setAlpha(0.0f);
            this.i = false;
        }
    }

    public final void j() {
        rqb rqbVar = this.b;
        if (rqbVar == null || rqbVar.f == null) {
            return;
        }
        if (this.d) {
            g(false);
            i();
        } else {
            g(true);
            h();
        }
        this.a.a();
    }

    public final void k() {
        PhotoViewer photoViewer = this.a.a;
        float min = (Math.min((photoViewer.i0.getWidth() > 0 ? photoViewer.i0.getWidth() : cn.q.x) - cn.M(32.0f), cn.M(460.0f)) - this.f.getPaddingLeft()) - this.f.getPaddingRight();
        if (min == this.j || min <= 0.0f) {
            return;
        }
        this.j = min;
        this.f.setMaxWidth(this.f.getPaddingRight() + this.f.getPaddingLeft() + ((int) Math.ceil(min)));
        TextPaint textPaint = new TextPaint(this.f.getPaint());
        rqb rqbVar = this.b;
        if (rqbVar != null) {
            rqbVar.r(new gf1(textPaint, (byte) 2), min * 0.96f, 2);
        }
    }
}
