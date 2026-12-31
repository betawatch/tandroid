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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class dof {
    public static final LinkedHashSet o = new LinkedHashSet();
    public final ag8 a;
    public qab b;
    public String c;
    public boolean d;
    public id1 e;
    public r38 f;
    public ArrayList g;
    public mab h;
    public String[] i;
    public id1 j;
    public nif k;
    public boolean l;
    public float m;
    public final o6a n = new o6a(this, 18);

    public dof(ag8 ag8Var) {
        this.a = ag8Var;
    }

    public static String b(int i, z77 z77Var) {
        if (z77Var == null || z77Var.k == null) {
            return null;
        }
        return i + "|" + z77.E0(z77Var.k) + "|" + z77Var.j1();
    }

    public static String d() {
        return LocalTranslate.i(gg7.g1().getString("asr_video_captions_translate", null));
    }

    public static String e(z77 z77Var, long j) {
        if (!g(z77Var, j)) {
            return null;
        }
        String str = z77Var.k.videoSpeechLanguage;
        String str2 = j + "|" + gg7.g1().getInt("videoCaptionsEpoch", 0) + "|";
        if (str == null || !str.startsWith(str2)) {
            return null;
        }
        return str.substring(str2.length());
    }

    public static boolean f() {
        SharedPreferences g1 = gg7.g1();
        return !g1.getBoolean("asr_video_captions_explicit", false) || g1.getBoolean("asr_video_captions", false);
    }

    public static boolean g(z77 z77Var, long j) {
        return (z77Var == null || z77Var.k == null || j == 0 || z77Var.j1() <= 0 || z77Var.r1) ? false : true;
    }

    public static void h(int i, z77 z77Var, long j, String str) {
        if (g(z77Var, j)) {
            String str2 = j + "|" + gg7.g1().getInt("videoCaptionsEpoch", 0) + "|" + str;
            if (str2.equals(z77Var.k.videoSpeechLanguage)) {
                return;
            }
            z77Var.k.videoSpeechLanguage = str2;
            wi7.c0(i).e2(z77.E0(z77Var.k), z77Var.k);
        }
    }

    public static void i(String str) {
        String i = LocalTranslate.i(str);
        if (TextUtils.equals(i, d())) {
            return;
        }
        if (i == null) {
            gg7.g1().edit().remove("asr_video_captions_translate").apply();
        } else {
            gg7.g1().edit().putString("asr_video_captions_translate", i).apply();
        }
        g82.h();
    }

    public static void k(boolean z) {
        gg7.g1().edit().putBoolean("asr_video_captions", z).putBoolean("asr_video_captions_explicit", true).apply();
        if (z) {
            return;
        }
        o.clear();
        g82.f();
    }

    public static String o(qab qabVar) {
        if (qabVar != null && LocalTranslate.h()) {
            String d = d();
            String C = qabVar.C();
            if (d != null && C != null && !d.equals(C) && cf6.b(cf6.o(C, d))) {
                return d;
            }
        }
        return null;
    }

    public final void a(boolean z) {
        qab qabVar = this.b;
        if (qabVar != null) {
            String C = qabVar.C();
            String d = d();
            qab qabVar2 = this.b;
            String C2 = qabVar2 == null ? null : qabVar2.C();
            if (d == null || d.equals(C2)) {
                d = null;
            }
            if (!LocalTranslate.h() || C == null || d == null) {
                this.b.y(null, true);
                return;
            }
            String[] o2 = cf6.o(C, d);
            boolean b = cf6.b(o2);
            qab qabVar3 = this.b;
            if (b) {
                qabVar3.y(d, true);
                return;
            }
            qabVar3.y(null, true);
            if (z && this.d && this.i == null) {
                qab qabVar4 = this.b;
                this.i = o2;
                Context context = this.f.getContext();
                PhotoViewer photoViewer = this.a.a;
                id1 id1Var = new id1(context, photoViewer.i0, photoViewer.z2, null, new u8f(this, (byte) 27));
                this.j = id1Var;
                String[] l = cf6.l(o2);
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
                id1Var.g = c;
                w31 w31Var = (w31) id1Var.i;
                if (w31Var != null) {
                    w31Var.setMultilineTitle(c);
                }
                nif nifVar = new nif(this, o2, (byte) 18);
                this.k = nifVar;
                cf6.a(nifVar);
                this.k.run();
                cf6.g(o2, new av6((Object) this, (Object) o2, (Object) qabVar4, (byte) 20));
            }
        }
    }

    public final void c() {
        this.i = null;
        nif nifVar = this.k;
        if (nifVar != null) {
            cf6.m.remove(nifVar);
            this.k = null;
        }
        id1 id1Var = this.j;
        if (id1Var != null) {
            id1Var.b();
            this.j = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00c9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j(int i, nab nabVar, z77 z77Var) {
        boolean z;
        cof cofVar;
        boolean contains;
        nab nabVar2 = (nabVar == null || DictationAsr.U(i)) ? nabVar : null;
        String n = nabVar2 == null ? null : nabVar2.n();
        if (TextUtils.equals(n, this.c)) {
            return;
        }
        m();
        qab qabVar = this.b;
        if (qabVar != null) {
            qabVar.f();
            this.b = null;
        }
        this.c = n;
        if (nabVar2 != null) {
            qab[] qabVarArr = new qab[1];
            long j = (z77Var == null || z77Var.I0() == null) ? 0L : z77Var.I0().id;
            if (!gg7.g1().getBoolean("asr_video_captions", false)) {
                if (f()) {
                    String b = b(i, z77Var);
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
                qab qabVar2 = new qab(nabVar2, new i9b((Object) this.a, (byte) 28), e(z77Var, j), new d82(i, z77Var, j, (byte) 1), new aef((Object) this, (Object) qabVarArr, z, (byte) 3));
                this.b = qabVar2;
                qabVarArr[0] = qabVar2;
                qabVar2.d = 1;
                if (z77Var != null) {
                    qabVar2.g = DictationAsr.y(i, z77.E0(z77Var.k), z77Var);
                }
                cofVar = g(z77Var, j) ? new cof(wi7.c0(i), z77.E0(z77Var.k), z77Var.j1(), j) : null;
                if (cofVar != null) {
                    this.b.x(cofVar);
                }
            }
            z = true;
            qab qabVar22 = new qab(nabVar2, new i9b((Object) this.a, (byte) 28), e(z77Var, j), new d82(i, z77Var, j, (byte) 1), new aef((Object) this, (Object) qabVarArr, z, (byte) 3));
            this.b = qabVar22;
            qabVarArr[0] = qabVar22;
            qabVar22.d = 1;
            if (z77Var != null) {
            }
            if (g(z77Var, j)) {
            }
            if (cofVar != null) {
            }
        }
        this.a.a();
    }

    public final void l() {
        qab qabVar;
        PhotoViewer photoViewer = this.a.a;
        if (this.d || (qabVar = this.b) == null || qabVar.f == null) {
            return;
        }
        this.d = true;
        r38 r38Var = this.f;
        if (r38Var == null) {
            r38 r38Var2 = new r38(photoViewer.i0.getContext(), (byte) 1);
            this.f = r38Var2;
            r38Var2.setEnabled(false);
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
            gi8 gi8Var = photoViewer.i0;
            r38 r38Var3 = this.f;
            qi8 qi8Var = photoViewer.l3;
            gi8Var.addView(r38Var3, qi8Var != null ? gi8Var.indexOfChild(qi8Var) : -1, g2i.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 0.0f));
        } else if (r38Var.getParent() == null) {
            gi8 gi8Var2 = photoViewer.i0;
            r38 r38Var4 = this.f;
            qi8 qi8Var2 = photoViewer.l3;
            gi8Var2.addView(r38Var4, qi8Var2 != null ? gi8Var2.indexOfChild(qi8Var2) : -1, g2i.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 0.0f));
        }
        qab qabVar2 = this.b;
        this.m = 0.0f;
        p();
        Context context = this.f.getContext();
        gi8 gi8Var3 = photoViewer.i0;
        wue wueVar = photoViewer.z2;
        oh2 oh2Var = qabVar2.f;
        id1 id1Var = new id1(context, gi8Var3, wueVar, oh2Var == null ? "" : xo3.u(oh2Var.o()), new nif(this, qabVar2, (byte) 19));
        this.e = id1Var;
        qabVar2.z(0L, 0L, new c27((Object) this, (Object) id1Var, (Object) qabVar2, (byte) 29));
        a(cf6.e());
        r38 r38Var5 = this.f;
        o6a o6aVar = this.n;
        r38Var5.removeCallbacks(o6aVar);
        this.f.postOnAnimation(o6aVar);
    }

    public final void m() {
        c();
        qab qabVar = this.b;
        if (qabVar != null) {
            qabVar.A();
        }
        id1 id1Var = this.e;
        if (id1Var != null) {
            id1Var.b();
            this.e = null;
        }
        this.d = false;
        this.g = null;
        this.h = null;
        r38 r38Var = this.f;
        if (r38Var != null) {
            r38Var.removeCallbacks(this.n);
            this.f.animate().cancel();
            this.f.setAlpha(0.0f);
            this.l = false;
        }
    }

    public final void n() {
        qab qabVar = this.b;
        if (qabVar == null || qabVar.f == null) {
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
        qab qabVar = this.b;
        if (qabVar != null) {
            qabVar.w(new fd1(textPaint, (byte) 2), min * 0.96f, 2);
        }
    }
}
