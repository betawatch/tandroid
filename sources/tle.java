// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextPaint;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class tle {
    public static final LinkedHashSet l = new LinkedHashSet();
    public final mr8 a;
    public jrb b;
    public String c;
    public boolean d;
    public ff1 e;
    public de8 f;
    public ArrayList g;
    public grb h;
    public boolean i;
    public float j;
    public final d3b k = new d3b(this, (byte) 13);

    public tle(mr8 mr8Var) {
        this.a = mr8Var;
    }

    public static String a(int i, vh7 vh7Var) {
        if (vh7Var == null || vh7Var.k == null) {
            return null;
        }
        return i + "|" + vh7.E0(vh7Var.k) + "|" + vh7Var.i1();
    }

    public static String b(vh7 vh7Var, long j) {
        if (!d(vh7Var, j)) {
            return null;
        }
        String str = vh7Var.k.videoSpeechLanguage;
        String str2 = j + "|" + kq7.g1().getInt("videoCaptionsEpoch", 0) + "|";
        if (str == null || !str.startsWith(str2)) {
            return null;
        }
        return str.substring(str2.length());
    }

    public static boolean c() {
        SharedPreferences g1 = kq7.g1();
        return !g1.getBoolean("asr_video_captions_explicit", false) || g1.getBoolean("asr_video_captions", false);
    }

    public static boolean d(vh7 vh7Var, long j) {
        return (vh7Var == null || vh7Var.k == null || j == 0 || vh7Var.i1() <= 0 || vh7Var.r1) ? false : true;
    }

    public static void e(int i, vh7 vh7Var, long j, String str) {
        if (d(vh7Var, j)) {
            String str2 = j + "|" + kq7.g1().getInt("videoCaptionsEpoch", 0) + "|" + str;
            if (str2.equals(vh7Var.k.videoSpeechLanguage)) {
                return;
            }
            vh7Var.k.videoSpeechLanguage = str2;
            at7.b0(i).d2(vh7.E0(vh7Var.k), vh7Var.k);
        }
    }

    public static void g(boolean z) {
        kq7.g1().edit().putBoolean("asr_video_captions", z).putBoolean("asr_video_captions_explicit", true).apply();
        if (z) {
            return;
        }
        l.clear();
        nb2.d();
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00c9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(int i, hrb hrbVar, vh7 vh7Var) {
        boolean z;
        sle sleVar;
        boolean contains;
        hrb hrbVar2 = (hrbVar == null || DictationAsr.U(i)) ? hrbVar : null;
        String k = hrbVar2 == null ? null : hrbVar2.k();
        if (TextUtils.equals(k, this.c)) {
            return;
        }
        i();
        jrb jrbVar = this.b;
        if (jrbVar != null) {
            jrbVar.e();
            this.b = null;
        }
        this.c = k;
        if (hrbVar2 != null) {
            jrb[] jrbVarArr = new jrb[1];
            long j = (vh7Var == null || vh7Var.I0() == null) ? 0L : vh7Var.I0().id;
            if (!kq7.g1().getBoolean("asr_video_captions", false)) {
                if (c()) {
                    String a = a(i, vh7Var);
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
                jrb jrbVar2 = new jrb(hrbVar2, new ryb((Object) this.a, (byte) 24), b(vh7Var, j), new kb2(i, vh7Var, j, (byte) 1), new jbe((Object) this, (Object) jrbVarArr, z, (byte) 3));
                this.b = jrbVar2;
                jrbVarArr[0] = jrbVar2;
                jrbVar2.d = 1;
                if (vh7Var != null) {
                    jrbVar2.g = DictationAsr.y(i, vh7.E0(vh7Var.k), vh7Var);
                }
                sleVar = d(vh7Var, j) ? new sle(at7.b0(i), vh7.E0(vh7Var.k), vh7Var.i1(), j) : null;
                if (sleVar != null) {
                    this.b.s(sleVar);
                }
            }
            z = true;
            jrb jrbVar22 = new jrb(hrbVar2, new ryb((Object) this.a, (byte) 24), b(vh7Var, j), new kb2(i, vh7Var, j, (byte) 1), new jbe((Object) this, (Object) jrbVarArr, z, (byte) 3));
            this.b = jrbVar22;
            jrbVarArr[0] = jrbVar22;
            jrbVar22.d = 1;
            if (vh7Var != null) {
            }
            if (d(vh7Var, j)) {
            }
            if (sleVar != null) {
            }
        }
        this.a.a();
    }

    public final void h() {
        jrb jrbVar;
        PhotoViewer photoViewer = this.a.a;
        if (this.d || (jrbVar = this.b) == null || jrbVar.f == null) {
            return;
        }
        this.d = true;
        de8 de8Var = this.f;
        if (de8Var == null) {
            de8 de8Var2 = new de8(photoViewer.i0.getContext(), (byte) 1);
            this.f = de8Var2;
            de8Var2.setEnabled(false);
            this.f.setFocusable(false);
            this.f.setClickable(false);
            this.f.setBackgroundColor(0);
            this.f.setTextSize(1, 16.0f);
            this.f.setTypeface(an.o());
            this.f.setGravity(17);
            this.f.setTextAlignment(4);
            this.f.setHorizontallyScrolling(false);
            this.f.setMaxLines(3);
            this.f.setBreakStrategy(2);
            this.f.setHyphenationFrequency(0);
            this.f.setPadding(an.M(7.0f), an.M(7.0f), an.M(7.0f), an.M(7.0f));
            this.f.setFrameColor(2130706432);
            this.f.setTextColor(-1);
            this.f.setTallFrame(true);
            this.f.setAlpha(0.0f);
            this.f.setImportantForAccessibility(2);
            ut8 ut8Var = photoViewer.i0;
            de8 de8Var3 = this.f;
            eu8 eu8Var = photoViewer.l3;
            ut8Var.addView(de8Var3, eu8Var != null ? ut8Var.indexOfChild(eu8Var) : -1, tzg.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 0.0f));
        } else if (de8Var.getParent() == null) {
            ut8 ut8Var2 = photoViewer.i0;
            de8 de8Var4 = this.f;
            eu8 eu8Var2 = photoViewer.l3;
            ut8Var2.addView(de8Var4, eu8Var2 != null ? ut8Var2.indexOfChild(eu8Var2) : -1, tzg.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 0.0f));
        }
        jrb jrbVar2 = this.b;
        this.j = 0.0f;
        k();
        Context context = this.f.getContext();
        ut8 ut8Var3 = photoViewer.i0;
        krd krdVar = photoViewer.z2;
        t63 t63Var = jrbVar2.f;
        ff1 ff1Var = new ff1(context, ut8Var3, krdVar, t63Var == null ? "" : nt3.t(t63Var.o()), new mge(this, jrbVar2, (byte) 15));
        this.e = ff1Var;
        jrbVar2.t(0L, 0L, new sh8((Object) this, (Object) ff1Var, (Object) jrbVar2, (byte) 21));
        de8 de8Var5 = this.f;
        d3b d3bVar = this.k;
        de8Var5.removeCallbacks(d3bVar);
        this.f.postOnAnimation(d3bVar);
    }

    public final void i() {
        jrb jrbVar = this.b;
        if (jrbVar != null) {
            jrbVar.u();
        }
        ff1 ff1Var = this.e;
        if (ff1Var != null) {
            ff1Var.e();
            this.e = null;
        }
        this.d = false;
        this.g = null;
        this.h = null;
        de8 de8Var = this.f;
        if (de8Var != null) {
            de8Var.removeCallbacks(this.k);
            this.f.animate().cancel();
            this.f.setAlpha(0.0f);
            this.i = false;
        }
    }

    public final void j() {
        jrb jrbVar = this.b;
        if (jrbVar == null || jrbVar.f == null) {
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
        float min = (Math.min((photoViewer.i0.getWidth() > 0 ? photoViewer.i0.getWidth() : an.q.x) - an.M(32.0f), an.M(460.0f)) - this.f.getPaddingLeft()) - this.f.getPaddingRight();
        if (min == this.j || min <= 0.0f) {
            return;
        }
        this.j = min;
        this.f.setMaxWidth(this.f.getPaddingRight() + this.f.getPaddingLeft() + ((int) Math.ceil(min)));
        TextPaint textPaint = new TextPaint(this.f.getPaint());
        jrb jrbVar = this.b;
        if (jrbVar != null) {
            jrbVar.r(new cf1(textPaint, (byte) 2), min * 0.96f, 2);
        }
    }
}
