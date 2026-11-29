// default package

import android.content.Context;
import android.media.AudioRecord;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class jp3 {
    public static final int[] F = {1000, 2000, 5000, 10000};
    public static final String[][] G = {new String[]{"hey guys how are you", "Hey guys, how are you?"}, new String[]{"what do you think about this new feature | I recorded it this morning on my way to the office", "!I recorded it this morning on my way to the office."}, new String[]{"~", ""}, new String[]{"I think dictation looks really nice now and the text keeps every word even when I pause for a while", "I think dictation looks really nice now, and the text keeps every word even when I pause for a while."}, new String[]{"let's test it a bit more | then ship it to everyone this week if nobody finds a problem", "!Then ship it to everyone this week if nobody finds a problem."}};
    public final hp3 A;
    public long B;
    public final hp3 C;
    public long D;
    public long E;
    public final Context a;
    public final long b;
    public final ip3 c;
    public final boolean d;
    public final Handler e = new Handler(Looper.getMainLooper());
    public final pp3 f;
    public boolean g;
    public boolean h;
    public int i;
    public ArrayList j;
    public zn3 k;
    public wn3 l;
    public boolean m;
    public xn3 n;
    public String o;
    public int p;
    public boolean q;
    public boolean r;
    public boolean s;
    public boolean t;
    public int u;
    public int v;
    public zn3 w;
    public String x;
    public int y;
    public int z;

    public jp3(Context context, int i, long j, boolean z, ip3 ip3Var) {
        pp3 pp3Var = new pp3();
        this.f = pp3Var;
        this.j = new ArrayList();
        this.o = "";
        this.A = new hp3(this, (byte) 0);
        this.C = new hp3(this, (byte) 1);
        this.a = context.getApplicationContext();
        this.b = j;
        this.d = z;
        this.c = ip3Var;
        pp3Var.g = new lb3((byte) 23);
    }

    public final String a() {
        String[] strArr = DictationLid.d;
        wn3 wn3Var = this.l;
        un3[] un3VarArr = DictationAsr.a;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        ArrayList arrayList = (ArrayList) wn3Var.d;
        if (arrayList != null) {
            linkedHashSet.addAll(arrayList);
        }
        if (strArr != null) {
            for (String str : strArr) {
                if (!linkedHashSet.contains(str) && DictationAsr.M(str, wn3Var, false, false) != null) {
                    linkedHashSet.add(str);
                }
            }
        }
        return TextUtils.join(",", linkedHashSet);
    }

    public final void b(Runnable runnable, long j) {
        this.E += j;
        this.e.postAtTime(new ye3(this, runnable, (byte) 22), SystemClock.uptimeMillis() + this.E);
    }

    public final void c() {
        this.h = true;
        this.e.removeCallbacksAndMessages(null);
        xn3 xn3Var = this.n;
        if (xn3Var != null) {
            xn3Var.l = true;
        }
        zn3 zn3Var = this.k;
        if (zn3Var != null) {
            zn3Var.d();
            this.k = null;
        }
    }

    public final void d(String str) {
        if (this.h) {
            return;
        }
        this.h = true;
        this.e.removeCallbacksAndMessages(null);
        xn3 xn3Var = this.n;
        if (xn3Var != null) {
            xn3Var.l = true;
        }
        zn3 zn3Var = this.k;
        if (zn3Var != null) {
            zn3Var.d();
            this.k = null;
        }
        String m = this.m ? this.o : this.f.m();
        StringBuilder p = um8.p("finish error=", str, " sessions=");
        p.append(this.i);
        p.append(" chars=");
        p.append(m.length());
        Log.d("Dictation", p.toString());
        this.c.a(m, str);
    }

    public final void e() {
        xn3 xn3Var = this.n;
        if (xn3Var != null) {
            xn3Var.o = new ap3(this, (byte) 2);
            xn3Var.k = true;
        } else {
            zn3 zn3Var = this.k;
            if (zn3Var != null) {
                zn3Var.d();
            }
        }
    }

    public final void f(int i, String str) {
        boolean z;
        if (this.h) {
            return;
        }
        pp3 pp3Var = this.f;
        boolean g = pp3Var.g(i);
        StringBuilder m = mk9.m(i, "session ", " final ");
        m.append(pp3.b(str));
        ht2.x(m, g ? "" : " (stale)", "Dictation");
        if (g) {
            if (pp3Var.g(i)) {
                String m2 = pp3Var.m();
                String trim = str.trim();
                if (!trim.isEmpty()) {
                    ArrayList n = pp3.n(trim);
                    ArrayList n2 = pp3.n(pp3Var.b);
                    if (n2.isEmpty() || !pp3.l(n, n2, Math.min(3, n2.size()))) {
                        pp3Var.a(trim, pp3Var.d);
                    } else {
                        pp3Var.b = "";
                        pp3Var.c = trim;
                    }
                }
                pp3Var.c("final");
                z = !m2.equals(pp3Var.m());
            } else {
                StringBuilder m3 = mk9.m(i, "session ", " STALE final ignored (current ");
                m3.append(pp3Var.e);
                m3.append(", open ");
                m3.append(pp3Var.f);
                m3.append("): ");
                m3.append(pp3.b(str));
                pp3Var.i(m3.toString());
                z = false;
            }
            if (z) {
                this.c.f(pp3Var.m());
            }
            if (this.g) {
                d(null);
            }
        }
    }

    public final void g(int i, String str) {
        if (this.h) {
            return;
        }
        pp3 pp3Var = this.f;
        boolean z = false;
        if (pp3Var.g(i)) {
            String m = pp3Var.m();
            String trim = str.trim();
            if (!str.isEmpty() && Character.isWhitespace(str.charAt(0))) {
                z = true;
            }
            pp3Var.a(trim, z);
            z = !m.equals(pp3Var.m());
        } else {
            StringBuilder m2 = mk9.m(i, "session ", " STALE partial ignored (current ");
            m2.append(pp3Var.e);
            m2.append(", open ");
            m2.append(pp3Var.f);
            m2.append("): ");
            m2.append(pp3.b(str));
            pp3Var.i(m2.toString());
        }
        if (!z || this.g) {
            return;
        }
        this.c.f(pp3Var.m());
    }

    public final void h() {
        int state;
        AudioRecord audioRecord;
        if (this.d || this.k != null || this.h) {
            return;
        }
        zn3 zn3Var = this.w;
        if (zn3Var != null) {
            this.k = zn3Var;
            zn3Var.g = new ep3(this, (byte) 0);
            this.l = DictationAsr.X(po3.c(this.a, this.b));
            return;
        }
        wn3 X = DictationAsr.X(po3.c(this.a, this.b));
        this.l = X;
        if (X != null) {
            zn3 zn3Var2 = new zn3();
            this.k = zn3Var2;
            ep3 ep3Var = new ep3(this, (byte) 1);
            try {
                AudioRecord audioRecord2 = new AudioRecord(6, qd1.AUDIO_CONTENT_SAMPLING_RATE, 16, 2, Math.max(AudioRecord.getMinBufferSize(qd1.AUDIO_CONTENT_SAMPLING_RATE, 16, 2), 12800));
                zn3Var2.e = audioRecord2;
                state = audioRecord2.getState();
                audioRecord = zn3Var2.e;
            } catch (Exception e) {
                Log.e("Dictation", "audio capture", e);
                AudioRecord audioRecord3 = zn3Var2.e;
                if (audioRecord3 != null) {
                    audioRecord3.release();
                }
                zn3Var2.e = null;
            }
            if (state != 1) {
                audioRecord.release();
                zn3Var2.e = null;
                Log.d("Dictation", "own audio capture unavailable");
                this.k = null;
                return;
            }
            audioRecord.startRecording();
            Thread thread = new Thread(new ye3(zn3Var2, ep3Var, (byte) 17), "DictationAudio");
            zn3Var2.f = thread;
            thread.start();
        }
    }

    public final void i(final wn3 wn3Var) {
        final int i = this.p + 1;
        this.p = i;
        this.l = wn3Var;
        DictationAsr.k0((un3) wn3Var.b, false, new vn3() { // from class: cp3
            @Override // vn3
            public final void a(boolean z) {
                jp3 jp3Var = jp3.this;
                int i2 = i;
                wn3 wn3Var2 = wn3Var;
                if (jp3Var.h || i2 != jp3Var.p) {
                    return;
                }
                if (!z) {
                    jp3Var.d("speech model download failed");
                    return;
                }
                xn3 xn3Var = jp3Var.n;
                if (xn3Var != null) {
                    xn3Var.l = true;
                }
                xn3 xn3Var2 = new xn3(jp3Var.k, wn3Var2, new cg(jp3Var, i2, wn3Var2, (byte) 4));
                jp3Var.n = xn3Var2;
                new Thread(new ke3(xn3Var2, (byte) 17), "DictationAsr").start();
                if (jp3Var.g) {
                    jp3Var.e();
                }
            }
        });
    }

    public final void j(String str) {
        un3 N;
        if (this.h || !this.m || this.k == null || (N = DictationAsr.N(str)) == null) {
            return;
        }
        this.q = false;
        this.e.removeCallbacks(this.A);
        k(str);
        i(new wn3((Object) N, (Object) str, (Object) this.j, (byte) 0));
    }

    public final void k(String str) {
        if (str != null) {
            String str2 = this.x;
            HashMap hashMap = po3.a;
            if (str2 == null ? false : Locale.forLanguageTag(str.replace('_', '-')).getLanguage().equals(Locale.forLanguageTag(str2.replace('_', '-')).getLanguage())) {
                return;
            }
            this.x = str;
            this.c.h(str);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:96:0x0237  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void l() {
        String str;
        wn3 wn3Var;
        byte b;
        String[] strArr;
        long j;
        StringBuilder sb = new StringBuilder("start ");
        boolean z = this.d;
        sb.append(z ? "SIMULATED" : "real");
        sb.append(" sdk=");
        sb.append(Build.VERSION.SDK_INT);
        sb.append(" locale=");
        sb.append(Locale.getDefault());
        char c = ' ';
        if (this.k != null) {
            str = " (captured " + (this.k.c() / 32) + " ms already)";
        } else {
            str = "";
        }
        ht2.x(sb, str, "Dictation");
        final byte b2 = 0;
        Handler handler = this.e;
        final byte b3 = 1;
        if (!z) {
            if (this.k == null) {
                h();
            }
            long j2 = this.b;
            Context context = this.a;
            this.j = po3.c(context, j2);
            if (this.l == null) {
                d("speech recognition unavailable");
                return;
            }
            if (this.k == null) {
                d("microphone error");
                return;
            }
            this.m = true;
            boolean y = DictationAsr.y();
            this.q = y;
            if (y) {
                ExecutorService executorService = DictationLid.a;
                if (DictationAsr.y()) {
                    DictationLid.a(context);
                }
                String string = ye7.f1().getString("tinylid_lang", null);
                if (string != null) {
                    wn3 wn3Var2 = this.l;
                    byte b4 = 0;
                    un3 M = DictationAsr.M(string, wn3Var2, false, false);
                    if (M != null) {
                        wn3Var = new wn3(M, string, (ArrayList) wn3Var2.d, b4);
                        if (wn3Var != null) {
                            this.l = wn3Var;
                        }
                        handler.postDelayed(this.A, 700L);
                    }
                }
                wn3Var = null;
                if (wn3Var != null) {
                }
                handler.postDelayed(this.A, 700L);
            } else {
                k(this.l.t());
            }
            StringBuilder sb2 = new StringBuilder("tinyasr route: ");
            sb2.append(this.l);
            sb2.append(" (candidates ");
            sb2.append(this.j);
            sb2.append(", last sure ");
            ExecutorService executorService2 = DictationLid.a;
            sb2.append(ye7.f1().getString("tinylid_lang", null));
            sb2.append(")");
            Log.d("Dictation", sb2.toString());
            i(this.l);
            return;
        }
        this.D = SystemClock.elapsedRealtime();
        long j3 = 0;
        this.E = 0L;
        handler.post(this.C);
        b(new kd((byte) 10), 500L);
        int i = 0;
        while (i < 5) {
            final int i2 = i + 1;
            String[] strArr2 = G[i];
            String str2 = strArr2[b2];
            final String str3 = strArr2[b3];
            b(new Runnable(this) { // from class: fp3
                public final /* synthetic */ jp3 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b5 = b2;
                    boolean z2 = true;
                    int i3 = i2;
                    jp3 jp3Var = this.b;
                    switch (b5) {
                        case 0:
                            jp3Var.i = i3;
                            pp3 pp3Var = jp3Var.f;
                            if (pp3Var.f) {
                                pp3Var.c("superseded");
                            }
                            pp3Var.e = i3;
                            pp3Var.f = true;
                            pp3Var.b = "";
                            pp3Var.c = "";
                            pp3Var.d = false;
                            pp3Var.i("session " + i3 + " begin");
                            Log.d("Dictation", "session " + i3 + " start (simulated)");
                            break;
                        default:
                            pp3 pp3Var2 = jp3Var.f;
                            if (!jp3Var.h) {
                                if (!pp3Var2.g(i3) && i3 != jp3Var.i) {
                                    z2 = false;
                                }
                                ht2.x(mk9.m(i3, "session ", " no match"), z2 ? "" : " (stale, ignored)", "Dictation");
                                if (z2) {
                                    pp3Var2.f(i3, "no match");
                                    jp3Var.c.f(pp3Var2.m());
                                    if (jp3Var.g) {
                                        jp3Var.d(null);
                                        break;
                                    }
                                }
                            }
                            break;
                    }
                }
            }, i == 0 ? j3 : 140L);
            final byte b5 = 3;
            if (i == 2) {
                b(new ap3(this, (byte) 3), 60L);
            }
            if (str2.equals("~")) {
                b(new Runnable(this) { // from class: fp3
                    public final /* synthetic */ jp3 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b52 = b3;
                        boolean z2 = true;
                        int i3 = i2;
                        jp3 jp3Var = this.b;
                        switch (b52) {
                            case 0:
                                jp3Var.i = i3;
                                pp3 pp3Var = jp3Var.f;
                                if (pp3Var.f) {
                                    pp3Var.c("superseded");
                                }
                                pp3Var.e = i3;
                                pp3Var.f = true;
                                pp3Var.b = "";
                                pp3Var.c = "";
                                pp3Var.d = false;
                                pp3Var.i("session " + i3 + " begin");
                                Log.d("Dictation", "session " + i3 + " start (simulated)");
                                break;
                            default:
                                pp3 pp3Var2 = jp3Var.f;
                                if (!jp3Var.h) {
                                    if (!pp3Var2.g(i3) && i3 != jp3Var.i) {
                                        z2 = false;
                                    }
                                    ht2.x(mk9.m(i3, "session ", " no match"), z2 ? "" : " (stale, ignored)", "Dictation");
                                    if (z2) {
                                        pp3Var2.f(i3, "no match");
                                        jp3Var.c.f(pp3Var2.m());
                                        if (jp3Var.g) {
                                            jp3Var.d(null);
                                            break;
                                        }
                                    }
                                }
                                break;
                        }
                    }
                }, 5000L);
                b = b3;
            } else {
                String[] split = str2.split(" \\| ");
                int length = split.length;
                int i3 = b2;
                while (i3 < length) {
                    String[] split2 = split[i3].split(" ");
                    StringBuilder sb3 = new StringBuilder();
                    int i4 = b2;
                    while (i4 < split2.length) {
                        if (i4 > 0) {
                            sb3.append(c);
                        }
                        sb3.append(split2[i4]);
                        final String sb4 = sb3.toString();
                        if (i == 3) {
                            strArr = split2;
                            j = split2[i4].equals("now") ? (byte) 300 : split2[i4].equals("text") ? (byte) 800 : split2[i4].equals("word") ? (byte) 1100 : split2[i4].equals("pause") ? (byte) 1500 : b2;
                        } else {
                            strArr = split2;
                            j = 0;
                        }
                        int i5 = i;
                        long length2 = (strArr[i4].length() * 24) + j + 170 + ((long) (Math.random() * 60.0d));
                        if (strArr[i4].equals("feature") || strArr[i4].equals("office")) {
                            final String concat = sb4.substring(0, sb4.length() - strArr[i4].length()).concat(strArr[i4].equals("feature") ? "feet" : "offers");
                            final byte b6 = 1;
                            b(new Runnable(this) { // from class: bp3
                                public final /* synthetic */ jp3 b;

                                {
                                    this.b = this;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b7 = b6;
                                    String str4 = concat;
                                    int i6 = i2;
                                    jp3 jp3Var = this.b;
                                    switch (b7) {
                                        case 0:
                                            jp3Var.f(i6, str4);
                                            break;
                                        case 1:
                                            jp3Var.B = SystemClock.elapsedRealtime() + 400;
                                            jp3Var.g(i6, str4);
                                            break;
                                        case 2:
                                            jp3Var.g(i6, str4);
                                            break;
                                        default:
                                            jp3Var.B = SystemClock.elapsedRealtime() + 400;
                                            jp3Var.g(i6, str4);
                                            break;
                                    }
                                }
                            }, length2);
                            final byte b7 = 2;
                            b(new Runnable(this) { // from class: bp3
                                public final /* synthetic */ jp3 b;

                                {
                                    this.b = this;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b72 = b7;
                                    String str4 = sb4;
                                    int i6 = i2;
                                    jp3 jp3Var = this.b;
                                    switch (b72) {
                                        case 0:
                                            jp3Var.f(i6, str4);
                                            break;
                                        case 1:
                                            jp3Var.B = SystemClock.elapsedRealtime() + 400;
                                            jp3Var.g(i6, str4);
                                            break;
                                        case 2:
                                            jp3Var.g(i6, str4);
                                            break;
                                        default:
                                            jp3Var.B = SystemClock.elapsedRealtime() + 400;
                                            jp3Var.g(i6, str4);
                                            break;
                                    }
                                }
                            }, 180L);
                        } else {
                            b(new Runnable(this) { // from class: bp3
                                public final /* synthetic */ jp3 b;

                                {
                                    this.b = this;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b72 = b5;
                                    String str4 = sb4;
                                    int i6 = i2;
                                    jp3 jp3Var = this.b;
                                    switch (b72) {
                                        case 0:
                                            jp3Var.f(i6, str4);
                                            break;
                                        case 1:
                                            jp3Var.B = SystemClock.elapsedRealtime() + 400;
                                            jp3Var.g(i6, str4);
                                            break;
                                        case 2:
                                            jp3Var.g(i6, str4);
                                            break;
                                        default:
                                            jp3Var.B = SystemClock.elapsedRealtime() + 400;
                                            jp3Var.g(i6, str4);
                                            break;
                                    }
                                }
                            }, length2);
                        }
                        i4++;
                        split2 = strArr;
                        i = i5;
                        b2 = 0;
                        c = ' ';
                    }
                    b(new kd((byte) 10), 650L);
                    i3++;
                    i = i;
                    b2 = 0;
                    c = ' ';
                }
                b = 1;
                if (str3.startsWith("!")) {
                    str3 = str3.substring(1);
                }
                final byte b8 = 0;
                b(new Runnable(this) { // from class: bp3
                    public final /* synthetic */ jp3 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b72 = b8;
                        String str4 = str3;
                        int i6 = i2;
                        jp3 jp3Var = this.b;
                        switch (b72) {
                            case 0:
                                jp3Var.f(i6, str4);
                                break;
                            case 1:
                                jp3Var.B = SystemClock.elapsedRealtime() + 400;
                                jp3Var.g(i6, str4);
                                break;
                            case 2:
                                jp3Var.g(i6, str4);
                                break;
                            default:
                                jp3Var.B = SystemClock.elapsedRealtime() + 400;
                                jp3Var.g(i6, str4);
                                break;
                        }
                    }
                }, 900L);
            }
            i = i2;
            b3 = b;
            b2 = 0;
            c = ' ';
            j3 = 0;
        }
        b(new ap3(this, b3), 1300L);
    }

    public final void m() {
        zn3 zn3Var;
        if (this.h) {
            return;
        }
        this.g = true;
        Log.d("Dictation", "stop requested (session " + this.i + ")");
        if (this.d) {
            Handler handler = this.e;
            handler.removeCallbacksAndMessages(null);
            this.f.f(this.i, "stop");
            this.c.f(this.f.m());
            handler.postDelayed(new ap3(this, (byte) 0), 350L);
            return;
        }
        if (!this.m) {
            d(null);
            return;
        }
        if (!this.q || this.s || this.t || DictationLid.c == 0 || (zn3Var = this.k) == null) {
            e();
            return;
        }
        this.t = true;
        int i = this.p;
        zn3Var.d();
        zn3 zn3Var2 = this.k;
        DictationLid.i(500, new wh((Object) this, i, (byte) 7), a(), zn3Var2.b(0, zn3Var2.c()));
    }
}
