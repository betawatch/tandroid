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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class bgf {
    public static final LinkedHashSet o = new LinkedHashSet();
    public final vk8 a;
    public uhb b;
    public String c;
    public boolean d;
    public xd1 e;
    public b88 f;
    public ArrayList g;
    public qhb h;
    public String[] i;
    public xd1 j;
    public jaf k;
    public boolean l;
    public float m;
    public final oca n = new oca(this, (byte) 17);

    public bgf(vk8 vk8Var) {
        this.a = vk8Var;
    }

    public static String b(int i, dc7 dc7Var) {
        if (dc7Var == null || dc7Var.k == null) {
            return null;
        }
        return i + "|" + dc7.E0(dc7Var.k) + "|" + dc7Var.j1();
    }

    public static String d() {
        return LocalTranslate.i(mk7.g1().getString("asr_video_captions_translate", null));
    }

    public static String e(dc7 dc7Var, long j) {
        if (!g(dc7Var, j)) {
            return null;
        }
        String str = dc7Var.k.videoSpeechLanguage;
        String str2 = j + "|" + mk7.g1().getInt("videoCaptionsEpoch", 0) + "|";
        if (str == null || !str.startsWith(str2)) {
            return null;
        }
        return str.substring(str2.length());
    }

    public static boolean f() {
        SharedPreferences g1 = mk7.g1();
        return !g1.getBoolean("asr_video_captions_explicit", false) || g1.getBoolean("asr_video_captions", false);
    }

    public static boolean g(dc7 dc7Var, long j) {
        return (dc7Var == null || dc7Var.k == null || j == 0 || dc7Var.j1() <= 0 || dc7Var.r1) ? false : true;
    }

    public static void h(int i, dc7 dc7Var, long j, String str) {
        if (g(dc7Var, j)) {
            String str2 = j + "|" + mk7.g1().getInt("videoCaptionsEpoch", 0) + "|" + str;
            if (str2.equals(dc7Var.k.videoSpeechLanguage)) {
                return;
            }
            dc7Var.k.videoSpeechLanguage = str2;
            cn7.c0(i).e2(dc7.E0(dc7Var.k), dc7Var.k);
        }
    }

    public static void i(String str) {
        String i = LocalTranslate.i(str);
        if (TextUtils.equals(i, d())) {
            return;
        }
        if (i == null) {
            mk7.g1().edit().remove("asr_video_captions_translate").apply();
        } else {
            mk7.g1().edit().putString("asr_video_captions_translate", i).apply();
        }
        n92.h();
    }

    public static void k(boolean z) {
        mk7.g1().edit().putBoolean("asr_video_captions", z).putBoolean("asr_video_captions_explicit", true).apply();
        if (z) {
            return;
        }
        o.clear();
        n92.f();
    }

    public static String o(uhb uhbVar) {
        if (uhbVar != null && LocalTranslate.h()) {
            String d = d();
            String C = uhbVar.C();
            if (d != null && C != null && !d.equals(C) && qi6.b(qi6.o(C, d))) {
                return d;
            }
        }
        return null;
    }

    public final void a(boolean z) {
        uhb uhbVar = this.b;
        if (uhbVar != null) {
            String C = uhbVar.C();
            String d = d();
            uhb uhbVar2 = this.b;
            String C2 = uhbVar2 == null ? null : uhbVar2.C();
            if (d == null || d.equals(C2)) {
                d = null;
            }
            if (!LocalTranslate.h() || C == null || d == null) {
                this.b.y(null, true);
                return;
            }
            String[] o2 = qi6.o(C, d);
            boolean b = qi6.b(o2);
            uhb uhbVar3 = this.b;
            if (b) {
                uhbVar3.y(d, true);
                return;
            }
            uhbVar3.y(null, true);
            if (z && this.d && this.i == null) {
                uhb uhbVar4 = this.b;
                this.i = o2;
                Context context = this.f.getContext();
                PhotoViewer photoViewer = this.a.a;
                xd1 xd1Var = new xd1(context, photoViewer.i0, photoViewer.z2, null, new zff(this, (byte) 0));
                this.j = xd1Var;
                String[] l = qi6.l(o2);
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
                xd1Var.g = c;
                i41 i41Var = (i41) xd1Var.i;
                if (i41Var != null) {
                    i41Var.setMultilineTitle(c);
                }
                jaf jafVar = new jaf(this, o2, (byte) 18);
                this.k = jafVar;
                qi6.a(jafVar);
                this.k.run();
                qi6.g(o2, new wy6((Object) this, (Object) o2, (Object) uhbVar4, (byte) 20));
            }
        }
    }

    public final void c() {
        this.i = null;
        jaf jafVar = this.k;
        if (jafVar != null) {
            qi6.m.remove(jafVar);
            this.k = null;
        }
        xd1 xd1Var = this.j;
        if (xd1Var != null) {
            xd1Var.b();
            this.j = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00c9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j(int i, rhb rhbVar, dc7 dc7Var) {
        boolean z;
        agf agfVar;
        boolean contains;
        rhb rhbVar2 = (rhbVar == null || DictationAsr.U(i)) ? rhbVar : null;
        String m = rhbVar2 == null ? null : rhbVar2.m();
        if (TextUtils.equals(m, this.c)) {
            return;
        }
        m();
        uhb uhbVar = this.b;
        if (uhbVar != null) {
            uhbVar.f();
            this.b = null;
        }
        this.c = m;
        if (rhbVar2 != null) {
            uhb[] uhbVarArr = new uhb[1];
            long j = (dc7Var == null || dc7Var.I0() == null) ? 0L : dc7Var.I0().id;
            if (!mk7.g1().getBoolean("asr_video_captions", false)) {
                if (f()) {
                    String b = b(i, dc7Var);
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
                uhb uhbVar2 = new uhb(rhbVar2, new tlb((Object) this.a, (byte) 27), e(dc7Var, j), new k92(i, dc7Var, j, (byte) 1), new u5f((Object) this, (Object) uhbVarArr, z, (byte) 3));
                this.b = uhbVar2;
                uhbVarArr[0] = uhbVar2;
                uhbVar2.d = 1;
                if (dc7Var != null) {
                    uhbVar2.g = DictationAsr.y(i, dc7.E0(dc7Var.k), dc7Var);
                }
                agfVar = g(dc7Var, j) ? new agf(cn7.c0(i), dc7.E0(dc7Var.k), dc7Var.j1(), j) : null;
                if (agfVar != null) {
                    this.b.x(agfVar);
                }
            }
            z = true;
            uhb uhbVar22 = new uhb(rhbVar2, new tlb((Object) this.a, (byte) 27), e(dc7Var, j), new k92(i, dc7Var, j, (byte) 1), new u5f((Object) this, (Object) uhbVarArr, z, (byte) 3));
            this.b = uhbVar22;
            uhbVarArr[0] = uhbVar22;
            uhbVar22.d = 1;
            if (dc7Var != null) {
            }
            if (g(dc7Var, j)) {
            }
            if (agfVar != null) {
            }
        }
        this.a.a();
    }

    public final void l() {
        uhb uhbVar;
        PhotoViewer photoViewer = this.a.a;
        if (this.d || (uhbVar = this.b) == null || uhbVar.f == null) {
            return;
        }
        this.d = true;
        b88 b88Var = this.f;
        if (b88Var == null) {
            b88 b88Var2 = new b88(photoViewer.i0.getContext(), (byte) 1);
            this.f = b88Var2;
            b88Var2.setEnabled(false);
            this.f.setFocusable(false);
            this.f.setClickable(false);
            this.f.setBackgroundColor(0);
            this.f.setTextSize(1, 16.0f);
            this.f.setTypeface(nm.o());
            this.f.setGravity(17);
            this.f.setTextAlignment(4);
            this.f.setHorizontallyScrolling(false);
            this.f.setMaxLines(3);
            this.f.setBreakStrategy(2);
            this.f.setHyphenationFrequency(0);
            this.f.setPadding(nm.M(7.0f), nm.M(7.0f), nm.M(7.0f), nm.M(7.0f));
            this.f.setFrameColor(2130706432);
            this.f.setTextColor(-1);
            this.f.setTallFrame(true);
            this.f.setAlpha(0.0f);
            this.f.setImportantForAccessibility(2);
            bn8 bn8Var = photoViewer.i0;
            b88 b88Var3 = this.f;
            ln8 ln8Var = photoViewer.l3;
            bn8Var.addView(b88Var3, ln8Var != null ? bn8Var.indexOfChild(ln8Var) : -1, euh.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 0.0f));
        } else if (b88Var.getParent() == null) {
            bn8 bn8Var2 = photoViewer.i0;
            b88 b88Var4 = this.f;
            ln8 ln8Var2 = photoViewer.l3;
            bn8Var2.addView(b88Var4, ln8Var2 != null ? bn8Var2.indexOfChild(ln8Var2) : -1, euh.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 0.0f));
        }
        uhb uhbVar2 = this.b;
        this.m = 0.0f;
        p();
        Context context = this.f.getContext();
        bn8 bn8Var3 = photoViewer.i0;
        ule uleVar = photoViewer.z2;
        cl2 cl2Var = uhbVar2.f;
        xd1 xd1Var = new xd1(context, bn8Var3, uleVar, cl2Var == null ? "" : nq3.s(cl2Var.o()), new jaf(this, uhbVar2, (byte) 19));
        this.e = xd1Var;
        uhbVar2.z(0L, 0L, new cc7((Object) this, (Object) xd1Var, (Object) uhbVar2, false, (byte) 25));
        a(qi6.e());
        b88 b88Var5 = this.f;
        oca ocaVar = this.n;
        b88Var5.removeCallbacks(ocaVar);
        this.f.postOnAnimation(ocaVar);
    }

    public final void m() {
        c();
        uhb uhbVar = this.b;
        if (uhbVar != null) {
            uhbVar.A();
        }
        xd1 xd1Var = this.e;
        if (xd1Var != null) {
            xd1Var.b();
            this.e = null;
        }
        this.d = false;
        this.g = null;
        this.h = null;
        b88 b88Var = this.f;
        if (b88Var != null) {
            b88Var.removeCallbacks(this.n);
            this.f.animate().cancel();
            this.f.setAlpha(0.0f);
            this.l = false;
        }
    }

    public final void n() {
        uhb uhbVar = this.b;
        if (uhbVar == null || uhbVar.f == null) {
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
        float min = (Math.min((photoViewer.i0.getWidth() > 0 ? photoViewer.i0.getWidth() : nm.q.x) - nm.M(32.0f), nm.M(460.0f)) - this.f.getPaddingLeft()) - this.f.getPaddingRight();
        if (min == this.m || min <= 0.0f) {
            return;
        }
        this.m = min;
        this.f.setMaxWidth(this.f.getPaddingRight() + this.f.getPaddingLeft() + ((int) Math.ceil(min)));
        TextPaint textPaint = new TextPaint(this.f.getPaint());
        uhb uhbVar = this.b;
        if (uhbVar != null) {
            uhbVar.w(new ud1(textPaint, (byte) 2), min * 0.96f, 2);
        }
    }
}
