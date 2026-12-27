// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextPaint;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class eke {
    public static final LinkedHashSet l = new LinkedHashSet();
    public final mq8 a;
    public kqb b;
    public String c;
    public boolean d;
    public ef1 e;
    public dd8 f;
    public ArrayList g;
    public hqb h;
    public boolean i;
    public float j;
    public final e2b k = new e2b(this, (byte) 13);

    public eke(mq8 mq8Var) {
        this.a = mq8Var;
    }

    public static String a(int i, hh7 hh7Var) {
        if (hh7Var == null || hh7Var.k == null) {
            return null;
        }
        return i + "|" + hh7.E0(hh7Var.k) + "|" + hh7Var.i1();
    }

    public static String b(hh7 hh7Var, long j) {
        if (!d(hh7Var, j)) {
            return null;
        }
        String str = hh7Var.k.videoSpeechLanguage;
        String str2 = j + "|" + wp7.g1().getInt("videoCaptionsEpoch", 0) + "|";
        if (str == null || !str.startsWith(str2)) {
            return null;
        }
        return str.substring(str2.length());
    }

    public static boolean c() {
        SharedPreferences g1 = wp7.g1();
        return !g1.getBoolean("asr_video_captions_explicit", false) || g1.getBoolean("asr_video_captions", false);
    }

    public static boolean d(hh7 hh7Var, long j) {
        return (hh7Var == null || hh7Var.k == null || j == 0 || hh7Var.i1() <= 0 || hh7Var.r1) ? false : true;
    }

    public static void e(int i, hh7 hh7Var, long j, String str) {
        if (d(hh7Var, j)) {
            String str2 = j + "|" + wp7.g1().getInt("videoCaptionsEpoch", 0) + "|" + str;
            if (str2.equals(hh7Var.k.videoSpeechLanguage)) {
                return;
            }
            hh7Var.k.videoSpeechLanguage = str2;
            ms7.b0(i).d2(hh7.E0(hh7Var.k), hh7Var.k);
        }
    }

    public static void g(boolean z) {
        wp7.g1().edit().putBoolean("asr_video_captions", z).putBoolean("asr_video_captions_explicit", true).apply();
        if (z) {
            return;
        }
        l.clear();
        mb2.d();
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00c9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(int i, iqb iqbVar, hh7 hh7Var) {
        boolean z;
        dke dkeVar;
        boolean contains;
        iqb iqbVar2 = (iqbVar == null || DictationAsr.U(i)) ? iqbVar : null;
        String k = iqbVar2 == null ? null : iqbVar2.k();
        if (TextUtils.equals(k, this.c)) {
            return;
        }
        i();
        kqb kqbVar = this.b;
        if (kqbVar != null) {
            kqbVar.e();
            this.b = null;
        }
        this.c = k;
        if (iqbVar2 != null) {
            kqb[] kqbVarArr = new kqb[1];
            long j = (hh7Var == null || hh7Var.I0() == null) ? 0L : hh7Var.I0().id;
            if (!wp7.g1().getBoolean("asr_video_captions", false)) {
                if (c()) {
                    String a = a(i, hh7Var);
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
                kqb kqbVar2 = new kqb(iqbVar2, new tjd((Object) this.a, (byte) 22), b(hh7Var, j), new jb2(i, hh7Var, j, (byte) 1), new x9e((Object) this, (Object) kqbVarArr, z, (byte) 3));
                this.b = kqbVar2;
                kqbVarArr[0] = kqbVar2;
                kqbVar2.d = 1;
                if (hh7Var != null) {
                    kqbVar2.g = DictationAsr.y(i, hh7.E0(hh7Var.k), hh7Var);
                }
                dkeVar = d(hh7Var, j) ? new dke(ms7.b0(i), hh7.E0(hh7Var.k), hh7Var.i1(), j) : null;
                if (dkeVar != null) {
                    this.b.s(dkeVar);
                }
            }
            z = true;
            kqb kqbVar22 = new kqb(iqbVar2, new tjd((Object) this.a, (byte) 22), b(hh7Var, j), new jb2(i, hh7Var, j, (byte) 1), new x9e((Object) this, (Object) kqbVarArr, z, (byte) 3));
            this.b = kqbVar22;
            kqbVarArr[0] = kqbVar22;
            kqbVar22.d = 1;
            if (hh7Var != null) {
            }
            if (d(hh7Var, j)) {
            }
            if (dkeVar != null) {
            }
        }
        this.a.a();
    }

    public final void h() {
        kqb kqbVar;
        PhotoViewer photoViewer = this.a.a;
        if (this.d || (kqbVar = this.b) == null || kqbVar.f == null) {
            return;
        }
        this.d = true;
        dd8 dd8Var = this.f;
        if (dd8Var == null) {
            dd8 dd8Var2 = new dd8(photoViewer.i0.getContext(), (byte) 1);
            this.f = dd8Var2;
            dd8Var2.setEnabled(false);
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
            us8 us8Var = photoViewer.i0;
            dd8 dd8Var3 = this.f;
            et8 et8Var = photoViewer.l3;
            us8Var.addView(dd8Var3, et8Var != null ? us8Var.indexOfChild(et8Var) : -1, hyg.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 0.0f));
        } else if (dd8Var.getParent() == null) {
            us8 us8Var2 = photoViewer.i0;
            dd8 dd8Var4 = this.f;
            et8 et8Var2 = photoViewer.l3;
            us8Var2.addView(dd8Var4, et8Var2 != null ? us8Var2.indexOfChild(et8Var2) : -1, hyg.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 0.0f));
        }
        kqb kqbVar2 = this.b;
        this.j = 0.0f;
        k();
        Context context = this.f.getContext();
        us8 us8Var3 = photoViewer.i0;
        bqd bqdVar = photoViewer.z2;
        s63 s63Var = kqbVar2.f;
        ef1 ef1Var = new ef1(context, us8Var3, bqdVar, s63Var == null ? "" : mt3.t(s63Var.o()), new hfe((Object) this, (Object) kqbVar2, (byte) 12));
        this.e = ef1Var;
        kqbVar2.t(0L, 0L, new sg8((Object) this, (Object) ef1Var, (Object) kqbVar2, (byte) 21));
        dd8 dd8Var5 = this.f;
        e2b e2bVar = this.k;
        dd8Var5.removeCallbacks(e2bVar);
        this.f.postOnAnimation(e2bVar);
    }

    public final void i() {
        kqb kqbVar = this.b;
        if (kqbVar != null) {
            kqbVar.u();
        }
        ef1 ef1Var = this.e;
        if (ef1Var != null) {
            ef1Var.e();
            this.e = null;
        }
        this.d = false;
        this.g = null;
        this.h = null;
        dd8 dd8Var = this.f;
        if (dd8Var != null) {
            dd8Var.removeCallbacks(this.k);
            this.f.animate().cancel();
            this.f.setAlpha(0.0f);
            this.i = false;
        }
    }

    public final void j() {
        kqb kqbVar = this.b;
        if (kqbVar == null || kqbVar.f == null) {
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
        kqb kqbVar = this.b;
        if (kqbVar != null) {
            kqbVar.r(new bf1(textPaint, (byte) 2), min * 0.96f, 2);
        }
    }
}
