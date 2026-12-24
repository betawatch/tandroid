// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextPaint;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class ftc {
    public static final LinkedHashSet l = new LinkedHashSet();
    public final dl8 a;
    public wjb b;
    public String c;
    public boolean d;
    public rd1 e;
    public w78 f;
    public ArrayList g;
    public tjb h;
    public boolean i;
    public float j;
    public final uva k = new uva(this, (byte) 13);

    public ftc(dl8 dl8Var) {
        this.a = dl8Var;
    }

    public static String a(int i, fc7 fc7Var) {
        if (fc7Var == null || fc7Var.k == null) {
            return null;
        }
        return i + "|" + fc7.E0(fc7Var.k) + "|" + fc7Var.i1();
    }

    public static String b(fc7 fc7Var, long j) {
        if (!d(fc7Var, j)) {
            return null;
        }
        String str = fc7Var.k.videoSpeechLanguage;
        String str2 = j + "|" + pk7.e1().getInt("videoCaptionsEpoch", 0) + "|";
        if (str == null || !str.startsWith(str2)) {
            return null;
        }
        return str.substring(str2.length());
    }

    public static boolean c() {
        SharedPreferences e1 = pk7.e1();
        return !e1.getBoolean("asr_video_captions_explicit", false) || e1.getBoolean("asr_video_captions", false);
    }

    public static boolean d(fc7 fc7Var, long j) {
        return (fc7Var == null || fc7Var.k == null || j == 0 || fc7Var.i1() <= 0 || fc7Var.r1) ? false : true;
    }

    public static void e(int i, fc7 fc7Var, long j, String str) {
        if (d(fc7Var, j)) {
            String str2 = j + "|" + pk7.e1().getInt("videoCaptionsEpoch", 0) + "|" + str;
            if (str2.equals(fc7Var.k.videoSpeechLanguage)) {
                return;
            }
            fc7Var.k.videoSpeechLanguage = str2;
            en7.a0(i).c2(fc7.E0(fc7Var.k), fc7Var.k);
        }
    }

    public static void g(boolean z) {
        pk7.e1().edit().putBoolean("asr_video_captions", z).putBoolean("asr_video_captions_explicit", true).apply();
        if (z) {
            return;
        }
        l.clear();
        q92.d();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00cb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(int i, ujb ujbVar, fc7 fc7Var) {
        Object[] objArr;
        boolean z;
        etc etcVar;
        boolean contains;
        ujb ujbVar2 = (ujbVar == null || DictationAsr.U(i)) ? ujbVar : null;
        String g = ujbVar2 == null ? null : ujbVar2.g();
        if (TextUtils.equals(g, this.c)) {
            return;
        }
        i();
        wjb wjbVar = this.b;
        if (wjbVar != null) {
            wjbVar.e();
            this.b = null;
        }
        this.c = g;
        if (ujbVar2 != null) {
            byte b = 1;
            wjb[] wjbVarArr = new wjb[1];
            long j = (fc7Var == null || fc7Var.I0() == null) ? 0L : fc7Var.I0().id;
            if (!pk7.e1().getBoolean("asr_video_captions", false)) {
                if (c()) {
                    String a = a(i, fc7Var);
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
                objArr = false;
                wjb wjbVar2 = new wjb(ujbVar2, new ztb(this.a, (byte) 18), b(fc7Var, j), new n92(i, fc7Var, j, (byte) 1), new xrc(this, wjbVarArr, z, b));
                this.b = wjbVar2;
                wjbVarArr[objArr == true ? 1 : 0] = wjbVar2;
                wjbVar2.d = 1;
                if (fc7Var != null) {
                    wjbVar2.g = DictationAsr.y(i, fc7.E0(fc7Var.k), fc7Var);
                }
                etcVar = d(fc7Var, j) ? new etc(en7.a0(i), fc7.E0(fc7Var.k), fc7Var.i1(), j) : null;
                if (etcVar != null) {
                    this.b.s(etcVar);
                }
            }
            objArr = false;
            z = true;
            wjb wjbVar22 = new wjb(ujbVar2, new ztb(this.a, (byte) 18), b(fc7Var, j), new n92(i, fc7Var, j, (byte) 1), new xrc(this, wjbVarArr, z, b));
            this.b = wjbVar22;
            wjbVarArr[objArr == true ? 1 : 0] = wjbVar22;
            wjbVar22.d = 1;
            if (fc7Var != null) {
            }
            if (d(fc7Var, j)) {
            }
            if (etcVar != null) {
            }
        }
        this.a.a();
    }

    public final void h() {
        wjb wjbVar;
        PhotoViewer photoViewer = this.a.a;
        if (this.d || (wjbVar = this.b) == null || wjbVar.f == null) {
            return;
        }
        this.d = true;
        w78 w78Var = this.f;
        byte b = 0;
        if (w78Var == null) {
            w78 w78Var2 = new w78(photoViewer.f0.getContext(), (byte) 1);
            this.f = w78Var2;
            w78Var2.setEnabled(false);
            this.f.setFocusable(false);
            this.f.setClickable(false);
            this.f.setBackgroundColor(0);
            this.f.setTextSize(1, 16.0f);
            this.f.setTypeface(bm.o());
            this.f.setGravity(17);
            this.f.setTextAlignment(4);
            this.f.setHorizontallyScrolling(false);
            this.f.setMaxLines(3);
            this.f.setBreakStrategy(2);
            this.f.setHyphenationFrequency(0);
            this.f.setPadding(bm.M(7.0f), bm.M(7.0f), bm.M(7.0f), bm.M(7.0f));
            this.f.setFrameColor(2130706432);
            this.f.setTextColor(-1);
            this.f.setTallFrame(true);
            this.f.setAlpha(0.0f);
            this.f.setImportantForAccessibility(2);
            mn8 mn8Var = photoViewer.f0;
            w78 w78Var3 = this.f;
            wn8 wn8Var = photoViewer.i3;
            mn8Var.addView(w78Var3, wn8Var != null ? mn8Var.indexOfChild(wn8Var) : -1, n6f.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 0.0f));
        } else if (w78Var.getParent() == null) {
            mn8 mn8Var2 = photoViewer.f0;
            w78 w78Var4 = this.f;
            wn8 wn8Var2 = photoViewer.i3;
            mn8Var2.addView(w78Var4, wn8Var2 != null ? mn8Var2.indexOfChild(wn8Var2) : -1, n6f.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 0.0f));
        }
        wjb wjbVar2 = this.b;
        this.j = 0.0f;
        k();
        Context context = this.f.getContext();
        mn8 mn8Var3 = photoViewer.f0;
        k0c k0cVar = photoViewer.w2;
        ue3 ue3Var = wjbVar2.f;
        rd1 rd1Var = new rd1(context, mn8Var3, k0cVar, ue3Var == null ? "" : cq3.t(ue3Var.s()), new dtc(this, wjbVar2, b));
        this.e = rd1Var;
        wjbVar2.t(0L, 0L, new on9(this, rd1Var, wjbVar2, false, (byte) 18));
        w78 w78Var5 = this.f;
        uva uvaVar = this.k;
        w78Var5.removeCallbacks(uvaVar);
        this.f.postOnAnimation(uvaVar);
    }

    public final void i() {
        wjb wjbVar = this.b;
        if (wjbVar != null) {
            wjbVar.u();
        }
        rd1 rd1Var = this.e;
        if (rd1Var != null) {
            rd1Var.e();
            this.e = null;
        }
        this.d = false;
        this.g = null;
        this.h = null;
        w78 w78Var = this.f;
        if (w78Var != null) {
            w78Var.removeCallbacks(this.k);
            this.f.animate().cancel();
            this.f.setAlpha(0.0f);
            this.i = false;
        }
    }

    public final void j() {
        wjb wjbVar = this.b;
        if (wjbVar == null || wjbVar.f == null) {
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
        float min = (Math.min((photoViewer.f0.getWidth() > 0 ? photoViewer.f0.getWidth() : bm.q.x) - bm.M(32.0f), bm.M(460.0f)) - this.f.getPaddingLeft()) - this.f.getPaddingRight();
        if (min == this.j || min <= 0.0f) {
            return;
        }
        this.j = min;
        this.f.setMaxWidth(this.f.getPaddingRight() + this.f.getPaddingLeft() + ((int) Math.ceil(min)));
        TextPaint textPaint = new TextPaint(this.f.getPaint());
        wjb wjbVar = this.b;
        if (wjbVar != null) {
            wjbVar.r(new od1(textPaint, (byte) 2), min * 0.96f, 2);
        }
    }
}
