// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextPaint;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ecf {
    public static final LinkedHashSet l = new LinkedHashSet();
    public final dj8 a;
    public zfb b;
    public String c;
    public boolean d;
    public wd1 e;
    public j68 f;
    public ArrayList g;
    public wfb h;
    public boolean i;
    public float j;
    public final uaa k = new uaa(this, (byte) 17);

    public ecf(dj8 dj8Var) {
        this.a = dj8Var;
    }

    public static String a(int i, xa7 xa7Var) {
        if (xa7Var == null || xa7Var.k == null) {
            return null;
        }
        return i + "|" + xa7.E0(xa7Var.k) + "|" + xa7Var.j1();
    }

    public static String b(xa7 xa7Var, long j) {
        if (!d(xa7Var, j)) {
            return null;
        }
        String str = xa7Var.k.videoSpeechLanguage;
        String str2 = j + "|" + gj7.g1().getInt("videoCaptionsEpoch", 0) + "|";
        if (str == null || !str.startsWith(str2)) {
            return null;
        }
        return str.substring(str2.length());
    }

    public static boolean c() {
        SharedPreferences g1 = gj7.g1();
        return !g1.getBoolean("asr_video_captions_explicit", false) || g1.getBoolean("asr_video_captions", false);
    }

    public static boolean d(xa7 xa7Var, long j) {
        return (xa7Var == null || xa7Var.k == null || j == 0 || xa7Var.j1() <= 0 || xa7Var.r1) ? false : true;
    }

    public static void e(int i, xa7 xa7Var, long j, String str) {
        if (d(xa7Var, j)) {
            String str2 = j + "|" + gj7.g1().getInt("videoCaptionsEpoch", 0) + "|" + str;
            if (str2.equals(xa7Var.k.videoSpeechLanguage)) {
                return;
            }
            xa7Var.k.videoSpeechLanguage = str2;
            xl7.b0(i).d2(xa7.E0(xa7Var.k), xa7Var.k);
        }
    }

    public static void g(boolean z) {
        gj7.g1().edit().putBoolean("asr_video_captions", z).putBoolean("asr_video_captions_explicit", true).apply();
        if (z) {
            return;
        }
        l.clear();
        m92.d();
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00c9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(int i, xfb xfbVar, xa7 xa7Var) {
        boolean z;
        dcf dcfVar;
        boolean contains;
        xfb xfbVar2 = (xfbVar == null || DictationAsr.U(i)) ? xfbVar : null;
        String C = xfbVar2 == null ? null : xfbVar2.C();
        if (TextUtils.equals(C, this.c)) {
            return;
        }
        i();
        zfb zfbVar = this.b;
        if (zfbVar != null) {
            zfbVar.e();
            this.b = null;
        }
        this.c = C;
        if (xfbVar2 != null) {
            zfb[] zfbVarArr = new zfb[1];
            long j = (xa7Var == null || xa7Var.I0() == null) ? 0L : xa7Var.I0().id;
            if (!gj7.g1().getBoolean("asr_video_captions", false)) {
                if (c()) {
                    String a = a(i, xa7Var);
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
                zfb zfbVar2 = new zfb(xfbVar2, new uce(this.a, (byte) 22), b(xa7Var, j), new j92(i, xa7Var, j, (byte) 1), new c2f((Object) this, (Object) zfbVarArr, z, (byte) 3));
                this.b = zfbVar2;
                zfbVarArr[0] = zfbVar2;
                zfbVar2.d = 1;
                if (xa7Var != null) {
                    zfbVar2.g = DictationAsr.y(i, xa7.E0(xa7Var.k), xa7Var);
                }
                dcfVar = d(xa7Var, j) ? new dcf(xl7.b0(i), xa7.E0(xa7Var.k), xa7Var.j1(), j) : null;
                if (dcfVar != null) {
                    this.b.s(dcfVar);
                }
            }
            z = true;
            zfb zfbVar22 = new zfb(xfbVar2, new uce(this.a, (byte) 22), b(xa7Var, j), new j92(i, xa7Var, j, (byte) 1), new c2f((Object) this, (Object) zfbVarArr, z, (byte) 3));
            this.b = zfbVar22;
            zfbVarArr[0] = zfbVar22;
            zfbVar22.d = 1;
            if (xa7Var != null) {
            }
            if (d(xa7Var, j)) {
            }
            if (dcfVar != null) {
            }
        }
        this.a.a();
    }

    public final void h() {
        zfb zfbVar;
        PhotoViewer photoViewer = this.a.a;
        if (this.d || (zfbVar = this.b) == null || zfbVar.f == null) {
            return;
        }
        this.d = true;
        j68 j68Var = this.f;
        if (j68Var == null) {
            j68 j68Var2 = new j68(photoViewer.i0.getContext(), (byte) 1);
            this.f = j68Var2;
            j68Var2.setEnabled(false);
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
            jl8 jl8Var = photoViewer.i0;
            j68 j68Var3 = this.f;
            tl8 tl8Var = photoViewer.l3;
            jl8Var.addView(j68Var3, tl8Var != null ? jl8Var.indexOfChild(tl8Var) : -1, nqh.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 0.0f));
        } else if (j68Var.getParent() == null) {
            jl8 jl8Var2 = photoViewer.i0;
            j68 j68Var4 = this.f;
            tl8 tl8Var2 = photoViewer.l3;
            jl8Var2.addView(j68Var4, tl8Var2 != null ? jl8Var2.indexOfChild(tl8Var2) : -1, nqh.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 0.0f));
        }
        zfb zfbVar2 = this.b;
        this.j = 0.0f;
        k();
        Context context = this.f.getContext();
        jl8 jl8Var3 = photoViewer.i0;
        wie wieVar = photoViewer.z2;
        bl2 bl2Var = zfbVar2.f;
        wd1 wd1Var = new wd1(context, jl8Var3, wieVar, bl2Var == null ? "" : mq3.r(bl2Var.o()), new g7f((Object) this, (Object) zfbVar2, (byte) 12));
        this.e = wd1Var;
        zfbVar2.t(0L, 0L, new wa7((Object) this, (Object) wd1Var, (Object) zfbVar2, false, (byte) 25));
        j68 j68Var5 = this.f;
        uaa uaaVar = this.k;
        j68Var5.removeCallbacks(uaaVar);
        this.f.postOnAnimation(uaaVar);
    }

    public final void i() {
        zfb zfbVar = this.b;
        if (zfbVar != null) {
            zfbVar.u();
        }
        wd1 wd1Var = this.e;
        if (wd1Var != null) {
            wd1Var.e();
            this.e = null;
        }
        this.d = false;
        this.g = null;
        this.h = null;
        j68 j68Var = this.f;
        if (j68Var != null) {
            j68Var.removeCallbacks(this.k);
            this.f.animate().cancel();
            this.f.setAlpha(0.0f);
            this.i = false;
        }
    }

    public final void j() {
        zfb zfbVar = this.b;
        if (zfbVar == null || zfbVar.f == null) {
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
        float min = (Math.min((photoViewer.i0.getWidth() > 0 ? photoViewer.i0.getWidth() : nm.q.x) - nm.M(32.0f), nm.M(460.0f)) - this.f.getPaddingLeft()) - this.f.getPaddingRight();
        if (min == this.j || min <= 0.0f) {
            return;
        }
        this.j = min;
        this.f.setMaxWidth(this.f.getPaddingRight() + this.f.getPaddingLeft() + ((int) Math.ceil(min)));
        TextPaint textPaint = new TextPaint(this.f.getPaint());
        zfb zfbVar = this.b;
        if (zfbVar != null) {
            zfbVar.r(new td1(textPaint, (byte) 2), min * 0.96f, 2);
        }
    }
}
