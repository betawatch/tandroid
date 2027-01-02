// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextPaint;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.LocalTranslate.LocalTranslate;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class cof {
    public static final LinkedHashSet o = new LinkedHashSet();
    public final hd8 a;
    public j5b b;
    public String c;
    public boolean d;
    public cd1 e;
    public b18 f;
    public ArrayList g;
    public f5b h;
    public String[] i;
    public cd1 j;
    public mif k;
    public boolean l;
    public float m;
    public final wq9 n = new wq9(this, 22);

    public cof(hd8 hd8Var) {
        this.a = hd8Var;
    }

    public static String b(int i, n57 n57Var) {
        if (n57Var == null || n57Var.k == null) {
            return null;
        }
        return i + "|" + n57.E0(n57Var.k) + "|" + n57Var.j1();
    }

    public static String d() {
        return LocalTranslate.i(rd7.g1().getString("asr_video_captions_translate", null));
    }

    public static String e(n57 n57Var, long j) {
        if (!g(n57Var, j)) {
            return null;
        }
        String str = n57Var.k.videoSpeechLanguage;
        String str2 = j + "|" + rd7.g1().getInt("videoCaptionsEpoch", 0) + "|";
        if (str == null || !str.startsWith(str2)) {
            return null;
        }
        return str.substring(str2.length());
    }

    public static boolean f() {
        SharedPreferences g1 = rd7.g1();
        return !g1.getBoolean("asr_video_captions_explicit", false) || g1.getBoolean("asr_video_captions", false);
    }

    public static boolean g(n57 n57Var, long j) {
        return (n57Var == null || n57Var.k == null || j == 0 || n57Var.j1() <= 0 || n57Var.r1) ? false : true;
    }

    public static void h(int i, n57 n57Var, long j, String str) {
        if (g(n57Var, j)) {
            String str2 = j + "|" + rd7.g1().getInt("videoCaptionsEpoch", 0) + "|" + str;
            if (str2.equals(n57Var.k.videoSpeechLanguage)) {
                return;
            }
            n57Var.k.videoSpeechLanguage = str2;
            hg7.c0(i).e2(n57.E0(n57Var.k), n57Var.k);
        }
    }

    public static void i(String str) {
        String i = LocalTranslate.i(str);
        if (TextUtils.equals(i, d())) {
            return;
        }
        if (i == null) {
            rd7.g1().edit().remove("asr_video_captions_translate").apply();
        } else {
            rd7.g1().edit().putString("asr_video_captions_translate", i).apply();
        }
        p72.h();
    }

    public static void k(boolean z) {
        rd7.g1().edit().putBoolean("asr_video_captions", z).putBoolean("asr_video_captions_explicit", true).apply();
        if (z) {
            return;
        }
        o.clear();
        p72.f();
    }

    public static String o(j5b j5bVar) {
        if (j5bVar != null && LocalTranslate.h()) {
            String d = d();
            String B = j5bVar.B();
            if (d != null && B != null && !d.equals(B) && xc6.b(xc6.o(B, d))) {
                return d;
            }
        }
        return null;
    }

    public final void a(boolean z) {
        j5b j5bVar = this.b;
        if (j5bVar != null) {
            String B = j5bVar.B();
            String d = d();
            j5b j5bVar2 = this.b;
            String B2 = j5bVar2 == null ? null : j5bVar2.B();
            if (d == null || d.equals(B2)) {
                d = null;
            }
            if (!LocalTranslate.h() || B == null || d == null) {
                this.b.x(null, true);
                return;
            }
            String[] o2 = xc6.o(B, d);
            boolean b = xc6.b(o2);
            j5b j5bVar3 = this.b;
            if (b) {
                j5bVar3.x(d, true);
                return;
            }
            j5bVar3.x(null, true);
            if (z && this.d && this.i == null) {
                j5b j5bVar4 = this.b;
                this.i = o2;
                Context context = this.f.getContext();
                PhotoViewer photoViewer = this.a.a;
                cd1 cd1Var = new cd1(context, photoViewer.i0, photoViewer.z2, null, new t9f(this, (byte) 26));
                this.j = cd1Var;
                String[] l = xc6.l(o2);
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                for (String str : l) {
                    LocalTranslate.a(linkedHashSet, str);
                }
                if (linkedHashSet.isEmpty()) {
                    for (String str2 : o2) {
                        LocalTranslate.a(linkedHashSet, str2);
                    }
                }
                String c = LocalTranslate.c(linkedHashSet);
                cd1Var.g = c;
                q31 q31Var = (q31) cd1Var.i;
                if (q31Var != null) {
                    q31Var.setMultilineTitle(c);
                }
                mif mifVar = new mif(this, o2, (byte) 18);
                this.k = mifVar;
                xc6.a(mifVar);
                this.k.run();
                xc6.g(o2, new rq6((Object) this, (Object) o2, (Object) j5bVar4, (byte) 20));
            }
        }
    }

    public final void c() {
        this.i = null;
        mif mifVar = this.k;
        if (mifVar != null) {
            xc6.m.remove(mifVar);
            this.k = null;
        }
        cd1 cd1Var = this.j;
        if (cd1Var != null) {
            cd1Var.b();
            this.j = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00c9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j(int i, g5b g5bVar, n57 n57Var) {
        boolean z;
        bof bofVar;
        boolean contains;
        g5b g5bVar2 = (g5bVar == null || DictationAsr.T(i)) ? g5bVar : null;
        String B = g5bVar2 == null ? null : g5bVar2.B();
        if (TextUtils.equals(B, this.c)) {
            return;
        }
        m();
        j5b j5bVar = this.b;
        if (j5bVar != null) {
            j5bVar.f();
            this.b = null;
        }
        this.c = B;
        if (g5bVar2 != null) {
            j5b[] j5bVarArr = new j5b[1];
            long j = (n57Var == null || n57Var.I0() == null) ? 0L : n57Var.I0().id;
            if (!rd7.g1().getBoolean("asr_video_captions", false)) {
                if (f()) {
                    String b = b(i, n57Var);
                    if (b == null) {
                        contains = false;
                    } else {
                        LinkedHashSet linkedHashSet = o;
                        synchronized (linkedHashSet) {
                            contains = linkedHashSet.contains(b);
                        }
                    }
                    if (contains) {
                    }
                }
                z = false;
                j5b j5bVar2 = new j5b(g5bVar2, new d4b((Object) this.a, (byte) 28), e(n57Var, j), new m72(i, n57Var, j, (byte) 1), new zdf((Object) this, (Object) j5bVarArr, z, (byte) 3));
                this.b = j5bVar2;
                j5bVarArr[0] = j5bVar2;
                j5bVar2.d = 1;
                if (n57Var != null) {
                    j5bVar2.g = DictationAsr.y(i, n57.E0(n57Var.k), n57Var);
                }
                bofVar = g(n57Var, j) ? new bof(hg7.c0(i), n57.E0(n57Var.k), n57Var.j1(), j) : null;
                if (bofVar != null) {
                    this.b.w(bofVar);
                }
            }
            z = true;
            j5b j5bVar22 = new j5b(g5bVar2, new d4b((Object) this.a, (byte) 28), e(n57Var, j), new m72(i, n57Var, j, (byte) 1), new zdf((Object) this, (Object) j5bVarArr, z, (byte) 3));
            this.b = j5bVar22;
            j5bVarArr[0] = j5bVar22;
            j5bVar22.d = 1;
            if (n57Var != null) {
            }
            if (g(n57Var, j)) {
            }
            if (bofVar != null) {
            }
        }
        this.a.a();
    }

    public final void l() {
        j5b j5bVar;
        PhotoViewer photoViewer = this.a.a;
        if (this.d || (j5bVar = this.b) == null || j5bVar.f == null) {
            return;
        }
        this.d = true;
        b18 b18Var = this.f;
        if (b18Var == null) {
            b18 b18Var2 = new b18(photoViewer.i0.getContext(), (byte) 1);
            this.f = b18Var2;
            b18Var2.setEnabled(false);
            this.f.setFocusable(false);
            this.f.setClickable(false);
            this.f.setBackgroundColor(0);
            this.f.setTextSize(1, 16.0f);
            this.f.setTypeface(pm.o());
            this.f.setGravity(17);
            this.f.setTextAlignment(4);
            this.f.setHorizontallyScrolling(false);
            this.f.setMaxLines(3);
            this.f.setBreakStrategy(2);
            this.f.setHyphenationFrequency(0);
            this.f.setPadding(pm.M(7.0f), pm.M(7.0f), pm.M(7.0f), pm.M(7.0f));
            this.f.setFrameColor(2130706432);
            this.f.setTextColor(-1);
            this.f.setTallFrame(true);
            this.f.setAlpha(0.0f);
            this.f.setImportantForAccessibility(2);
            mf8 mf8Var = photoViewer.i0;
            b18 b18Var3 = this.f;
            wf8 wf8Var = photoViewer.l3;
            mf8Var.addView(b18Var3, wf8Var != null ? mf8Var.indexOfChild(wf8Var) : -1, f2i.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 0.0f));
        } else if (b18Var.getParent() == null) {
            mf8 mf8Var2 = photoViewer.i0;
            b18 b18Var4 = this.f;
            wf8 wf8Var2 = photoViewer.l3;
            mf8Var2.addView(b18Var4, wf8Var2 != null ? mf8Var2.indexOfChild(wf8Var2) : -1, f2i.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 0.0f));
        }
        j5b j5bVar2 = this.b;
        this.m = 0.0f;
        p();
        Context context = this.f.getContext();
        mf8 mf8Var3 = photoViewer.i0;
        ave aveVar = photoViewer.z2;
        qg2 qg2Var = j5bVar2.f;
        cd1 cd1Var = new cd1(context, mf8Var3, aveVar, qg2Var == null ? "" : on3.u((String) qg2Var.c), new mif(this, j5bVar2, (byte) 19));
        this.e = cd1Var;
        j5bVar2.y(0L, 0L, new mlf(this, cd1Var, j5bVar2, (byte) 1));
        a(xc6.e());
        b18 b18Var5 = this.f;
        wq9 wq9Var = this.n;
        b18Var5.removeCallbacks(wq9Var);
        this.f.postOnAnimation(wq9Var);
    }

    public final void m() {
        c();
        j5b j5bVar = this.b;
        if (j5bVar != null) {
            j5bVar.z();
        }
        cd1 cd1Var = this.e;
        if (cd1Var != null) {
            cd1Var.b();
            this.e = null;
        }
        this.d = false;
        this.g = null;
        this.h = null;
        b18 b18Var = this.f;
        if (b18Var != null) {
            b18Var.removeCallbacks(this.n);
            this.f.animate().cancel();
            this.f.setAlpha(0.0f);
            this.l = false;
        }
    }

    public final void n() {
        j5b j5bVar = this.b;
        if (j5bVar == null || j5bVar.f == null) {
            return;
        }
        if (this.d) {
            k(false);
            m();
        } else {
            k(true);
            l();
        }
        this.a.a();
    }

    public final void p() {
        PhotoViewer photoViewer = this.a.a;
        float min = (Math.min((photoViewer.i0.getWidth() > 0 ? photoViewer.i0.getWidth() : pm.q.x) - pm.M(32.0f), pm.M(460.0f)) - this.f.getPaddingLeft()) - this.f.getPaddingRight();
        if (min == this.m || min <= 0.0f) {
            return;
        }
        this.m = min;
        this.f.setMaxWidth(this.f.getPaddingRight() + this.f.getPaddingLeft() + ((int) Math.ceil(min)));
        TextPaint textPaint = new TextPaint(this.f.getPaint());
        j5b j5bVar = this.b;
        if (j5bVar != null) {
            j5bVar.v(new zc1(textPaint, (byte) 2), min * 0.96f, 2);
        }
    }
}
