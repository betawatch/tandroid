// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextPaint;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class o2d {
    public static final LinkedHashSet l = new LinkedHashSet();
    public final rr8 a;
    public qrb b;
    public String c;
    public boolean d;
    public lf1 e;
    public ie8 f;
    public ArrayList g;
    public nrb h;
    public boolean i;
    public float j;
    public final l3b k = new l3b(this, (byte) 13);

    public o2d(rr8 rr8Var) {
        this.a = rr8Var;
    }

    public static String a(int i, fi7 fi7Var) {
        if (fi7Var == null || fi7Var.k == null) {
            return null;
        }
        return i + "|" + fi7.E0(fi7Var.k) + "|" + fi7Var.i1();
    }

    public static String b(fi7 fi7Var, long j) {
        if (!d(fi7Var, j)) {
            return null;
        }
        String str = fi7Var.k.videoSpeechLanguage;
        String str2 = j + "|" + pq7.f1().getInt("videoCaptionsEpoch", 0) + "|";
        if (str == null || !str.startsWith(str2)) {
            return null;
        }
        return str.substring(str2.length());
    }

    public static boolean c() {
        SharedPreferences f1 = pq7.f1();
        return !f1.getBoolean("asr_video_captions_explicit", false) || f1.getBoolean("asr_video_captions", false);
    }

    public static boolean d(fi7 fi7Var, long j) {
        return (fi7Var == null || fi7Var.k == null || j == 0 || fi7Var.i1() <= 0 || fi7Var.r1) ? false : true;
    }

    public static void e(int i, fi7 fi7Var, long j, String str) {
        if (d(fi7Var, j)) {
            String str2 = j + "|" + pq7.f1().getInt("videoCaptionsEpoch", 0) + "|" + str;
            if (str2.equals(fi7Var.k.videoSpeechLanguage)) {
                return;
            }
            fi7Var.k.videoSpeechLanguage = str2;
            et7.a0(i).c2(fi7.E0(fi7Var.k), fi7Var.k);
        }
    }

    public static void g(boolean z) {
        pq7.f1().edit().putBoolean("asr_video_captions", z).putBoolean("asr_video_captions_explicit", true).apply();
        if (z) {
            return;
        }
        l.clear();
        vb2.d();
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00c9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(int i, orb orbVar, fi7 fi7Var) {
        boolean z;
        n2d n2dVar;
        boolean contains;
        orb orbVar2 = (orbVar == null || DictationAsr.U(i)) ? orbVar : null;
        String n = orbVar2 == null ? null : orbVar2.n();
        if (TextUtils.equals(n, this.c)) {
            return;
        }
        i();
        qrb qrbVar = this.b;
        if (qrbVar != null) {
            qrbVar.e();
            this.b = null;
        }
        this.c = n;
        if (orbVar2 != null) {
            qrb[] qrbVarArr = new qrb[1];
            long j = (fi7Var == null || fi7Var.I0() == null) ? 0L : fi7Var.I0().id;
            if (!pq7.f1().getBoolean("asr_video_captions", false)) {
                if (c()) {
                    String a = a(i, fi7Var);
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
                qrb qrbVar2 = new qrb(orbVar2, new jzb((Object) this.a, (byte) 23), b(fi7Var, j), new sb2(i, fi7Var, j, (byte) 1), new fsc((Object) this, (Object) qrbVarArr, z, (byte) 3));
                this.b = qrbVar2;
                qrbVarArr[0] = qrbVar2;
                qrbVar2.d = 1;
                if (fi7Var != null) {
                    qrbVar2.g = DictationAsr.y(i, fi7.E0(fi7Var.k), fi7Var);
                }
                n2dVar = d(fi7Var, j) ? new n2d(et7.a0(i), fi7.E0(fi7Var.k), fi7Var.i1(), j) : null;
                if (n2dVar != null) {
                    this.b.s(n2dVar);
                }
            }
            z = true;
            qrb qrbVar22 = new qrb(orbVar2, new jzb((Object) this.a, (byte) 23), b(fi7Var, j), new sb2(i, fi7Var, j, (byte) 1), new fsc((Object) this, (Object) qrbVarArr, z, (byte) 3));
            this.b = qrbVar22;
            qrbVarArr[0] = qrbVar22;
            qrbVar22.d = 1;
            if (fi7Var != null) {
            }
            if (d(fi7Var, j)) {
            }
            if (n2dVar != null) {
            }
        }
        this.a.a();
    }

    public final void h() {
        qrb qrbVar;
        PhotoViewer photoViewer = this.a.a;
        if (this.d || (qrbVar = this.b) == null || qrbVar.f == null) {
            return;
        }
        this.d = true;
        ie8 ie8Var = this.f;
        if (ie8Var == null) {
            ie8 ie8Var2 = new ie8(photoViewer.i0.getContext(), (byte) 1);
            this.f = ie8Var2;
            ie8Var2.setEnabled(false);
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
            yt8 yt8Var = photoViewer.i0;
            ie8 ie8Var3 = this.f;
            iu8 iu8Var = photoViewer.l3;
            yt8Var.addView(ie8Var3, iu8Var != null ? yt8Var.indexOfChild(iu8Var) : -1, mgf.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 0.0f));
        } else if (ie8Var.getParent() == null) {
            yt8 yt8Var2 = photoViewer.i0;
            ie8 ie8Var4 = this.f;
            iu8 iu8Var2 = photoViewer.l3;
            yt8Var2.addView(ie8Var4, iu8Var2 != null ? yt8Var2.indexOfChild(iu8Var2) : -1, mgf.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 0.0f));
        }
        qrb qrbVar2 = this.b;
        this.j = 0.0f;
        k();
        Context context = this.f.getContext();
        yt8 yt8Var3 = photoViewer.i0;
        h8c h8cVar = photoViewer.z2;
        b73 b73Var = qrbVar2.f;
        lf1 lf1Var = new lf1(context, yt8Var3, h8cVar, b73Var == null ? "" : ut3.t(b73Var.o()), new fxc(this, qrbVar2, (byte) 16));
        this.e = lf1Var;
        qrbVar2.t(0L, 0L, new xh8((Object) this, (Object) lf1Var, (Object) qrbVar2, (byte) 21));
        ie8 ie8Var5 = this.f;
        l3b l3bVar = this.k;
        ie8Var5.removeCallbacks(l3bVar);
        this.f.postOnAnimation(l3bVar);
    }

    public final void i() {
        qrb qrbVar = this.b;
        if (qrbVar != null) {
            qrbVar.u();
        }
        lf1 lf1Var = this.e;
        if (lf1Var != null) {
            lf1Var.e();
            this.e = null;
        }
        this.d = false;
        this.g = null;
        this.h = null;
        ie8 ie8Var = this.f;
        if (ie8Var != null) {
            ie8Var.removeCallbacks(this.k);
            this.f.animate().cancel();
            this.f.setAlpha(0.0f);
            this.i = false;
        }
    }

    public final void j() {
        qrb qrbVar = this.b;
        if (qrbVar == null || qrbVar.f == null) {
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
        qrb qrbVar = this.b;
        if (qrbVar != null) {
            qrbVar.r(new if1(textPaint, (byte) 2), min * 0.96f, 2);
        }
    }
}
