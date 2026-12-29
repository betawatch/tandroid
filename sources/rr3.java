// default package

import android.content.Context;
import android.media.AudioRecord;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class rr3 {
    public static final int[] N = {1000, 2000, 5000, 10000};
    public static final String[][] O = {new String[]{"hey guys how are you", "Hey guys, how are you?"}, new String[]{"what do you think about this new feature | I recorded it this morning on my way to the office", "!I recorded it this morning on my way to the office."}, new String[]{"~", ""}, new String[]{"I think dictation looks really nice now and the text keeps every word even when I pause for a while", "I think dictation looks really nice now, and the text keeps every word even when I pause for a while."}, new String[]{"let's test it a bit more | then ship it to everyone this week if nobody finds a problem", "!Then ship it to everyone this week if nobody finds a problem."}};
    public boolean A;
    public eq3 B;
    public String C;
    public int D;
    public int E;
    public long F;
    public float[] G;
    public String H;
    public final pr3 I;
    public long J;
    public final pr3 K;
    public long L;
    public long M;
    public final Context a;
    public final int b;
    public final long c;
    public final qr3 d;
    public final boolean e;
    public final Handler f = new Handler(Looper.getMainLooper());
    public final xr3 g;
    public boolean h;
    public boolean i;
    public int j;
    public ArrayList k;
    public eq3 l;
    public cl2 m;
    public boolean n;
    public cq3 o;
    public String p;
    public final HashMap q;
    public String r;
    public int s;
    public boolean t;
    public boolean u;
    public boolean v;
    public boolean w;
    public boolean x;
    public int y;
    public int z;

    public rr3(Context context, int i, long j, boolean z, qr3 qr3Var) {
        xr3 xr3Var = new xr3();
        this.g = xr3Var;
        this.k = new ArrayList();
        this.q = new HashMap();
        this.r = "";
        this.I = new pr3(this, (byte) 0);
        this.K = new pr3(this, (byte) 1);
        this.a = context.getApplicationContext();
        this.b = i;
        this.c = j;
        this.e = z;
        this.d = qr3Var;
        xr3Var.g = new ic3((byte) 28);
    }

    public final String a() {
        if (this.u || !DictationAsr.M()) {
            return DictationAsr.d0(DictationLid.d, this.m);
        }
        String[] c0 = DictationAsr.c0();
        if (c0.length == 0) {
            return null;
        }
        return TextUtils.join(",", c0);
    }

    public final void b(Runnable runnable, long j) {
        this.M += j;
        this.f.postAtTime(new ah3(this, runnable, (byte) 22), SystemClock.uptimeMillis() + this.M);
    }

    public final void c() {
        this.i = true;
        this.f.removeCallbacksAndMessages(null);
        cq3 cq3Var = this.o;
        if (cq3Var != null) {
            cq3Var.p = true;
        }
        eq3 eq3Var = this.l;
        if (eq3Var != null) {
            eq3Var.d();
            this.l = null;
        }
    }

    public final void d(String str) {
        if (this.i) {
            return;
        }
        this.i = true;
        this.f.removeCallbacksAndMessages(null);
        cq3 cq3Var = this.o;
        if (cq3Var != null) {
            cq3Var.p = true;
        }
        eq3 eq3Var = this.l;
        if (eq3Var != null) {
            eq3Var.d();
            this.l = null;
        }
        String m = this.n ? this.r : this.g.m();
        StringBuilder p = nu8.p("Dictation: finish error=", str, " sessions=");
        p.append(this.j);
        p.append(" chars=");
        p.append(m.length());
        ug4.b(p.toString());
        this.d.g(m, str);
    }

    public final void e() {
        cq3 cq3Var = this.o;
        if (cq3Var != null) {
            cq3Var.s = new ir3(this, (byte) 1);
            cq3Var.o = true;
            return;
        }
        eq3 eq3Var = this.l;
        if (eq3Var != null) {
            eq3Var.d();
        }
        if (this.u) {
            return;
        }
        d(null);
    }

    public final void f(int i, String str) {
        boolean z;
        if (this.i) {
            return;
        }
        xr3 xr3Var = this.g;
        boolean g = xr3Var.g(i);
        StringBuilder m = mob.m(i, "Dictation: session ", " final ");
        m.append(xr3.b(str));
        y69.r(g ? "" : " (stale)", m);
        if (g) {
            if (xr3Var.g(i)) {
                String m2 = xr3Var.m();
                String trim = str.trim();
                if (!trim.isEmpty()) {
                    ArrayList n = xr3.n(trim);
                    ArrayList n2 = xr3.n(xr3Var.b);
                    if (n2.isEmpty() || !xr3.l(n, n2, Math.min(3, n2.size()))) {
                        xr3Var.a(trim, xr3Var.d);
                    } else {
                        xr3Var.b = "";
                        xr3Var.c = trim;
                    }
                }
                xr3Var.c("final");
                z = !m2.equals(xr3Var.m());
            } else {
                StringBuilder m3 = mob.m(i, "session ", " STALE final ignored (current ");
                m3.append(xr3Var.e);
                m3.append(", open ");
                m3.append(xr3Var.f);
                m3.append("): ");
                m3.append(xr3.b(str));
                xr3Var.i(m3.toString());
                z = false;
            }
            if (z) {
                this.d.l(xr3Var.m());
            }
            if (this.h) {
                d(null);
            }
        }
    }

    public final void g(int i, String str) {
        if (this.i) {
            return;
        }
        xr3 xr3Var = this.g;
        boolean z = false;
        if (xr3Var.g(i)) {
            String m = xr3Var.m();
            String trim = str.trim();
            if (!str.isEmpty() && Character.isWhitespace(str.charAt(0))) {
                z = true;
            }
            xr3Var.a(trim, z);
            z = !m.equals(xr3Var.m());
        } else {
            StringBuilder m2 = mob.m(i, "session ", " STALE partial ignored (current ");
            m2.append(xr3Var.e);
            m2.append(", open ");
            m2.append(xr3Var.f);
            m2.append("): ");
            m2.append(xr3.b(str));
            xr3Var.i(m2.toString());
        }
        if (!z || this.h) {
            return;
        }
        this.d.l(xr3Var.m());
    }

    public final cl2 h() {
        yp3 j0;
        ArrayList h = tq3.h(this.a);
        int size = h.size();
        int i = 0;
        while (i < size) {
            Object obj = h.get(i);
            i++;
            String language = Locale.forLanguageTag((String) obj).getLanguage();
            if (!TextUtils.isEmpty(language) && (j0 = DictationAsr.j0(language)) != null) {
                return new cl2((Object) j0, (Object) language, (Object) this.k, (byte) 8);
            }
        }
        return null;
    }

    public final void i() {
        int state;
        AudioRecord audioRecord;
        if (this.e || this.l != null || this.i) {
            return;
        }
        eq3 eq3Var = this.B;
        if (eq3Var != null) {
            this.l = eq3Var;
            eq3Var.g = new mr3(this, (byte) 0);
            this.m = DictationAsr.w0(tq3.f(this.a, this.b, this.c));
            return;
        }
        cl2 w0 = DictationAsr.w0(tq3.f(this.a, this.b, this.c));
        this.m = w0;
        if (w0 != null) {
            eq3 eq3Var2 = new eq3();
            this.l = eq3Var2;
            mr3 mr3Var = new mr3(this, (byte) 1);
            try {
                AudioRecord audioRecord2 = new AudioRecord(6, fe1.AUDIO_CONTENT_SAMPLING_RATE, 16, 2, Math.max(AudioRecord.getMinBufferSize(fe1.AUDIO_CONTENT_SAMPLING_RATE, 16, 2), 12800));
                eq3Var2.e = audioRecord2;
                state = audioRecord2.getState();
                audioRecord = eq3Var2.e;
            } catch (Exception e) {
                ug4.e("Dictation: audio capture", e);
                AudioRecord audioRecord3 = eq3Var2.e;
                if (audioRecord3 != null) {
                    audioRecord3.release();
                }
                eq3Var2.e = null;
            }
            if (state != 1) {
                audioRecord.release();
                eq3Var2.e = null;
                ug4.b("Dictation: own audio capture unavailable");
                this.l = null;
                return;
            }
            audioRecord.startRecording();
            Thread thread = new Thread(new ah3(eq3Var2, mr3Var, (byte) 17), "DictationAudio");
            eq3Var2.f = thread;
            thread.start();
        }
    }

    public final void j(cl2 cl2Var) {
        k(cl2Var, this.A);
    }

    public final void k(final cl2 cl2Var, boolean z) {
        this.u = true;
        final int i = this.s + 1;
        this.s = i;
        this.m = cl2Var;
        final String str = ((yp3) cl2Var.b).a + ":" + ((String) cl2Var.c);
        DictationAsr.O0((yp3) cl2Var.b, z, new zp3() { // from class: gr3
            @Override // zp3
            public final void a(boolean z2) {
                String str2;
                bq3 bq3Var;
                bq3 bq3Var2;
                rr3 rr3Var = rr3.this;
                int i2 = i;
                String str3 = str;
                cl2 cl2Var2 = cl2Var;
                if (rr3Var.i || i2 != rr3Var.s) {
                    return;
                }
                if (!z2) {
                    rr3Var.d("speech model download failed");
                    return;
                }
                if (rr3Var.o != null) {
                    if (!DictationAsr.P() && (str2 = rr3Var.p) != null && (bq3Var = rr3Var.o.h) != null && ((bq3Var2 = (bq3) rr3Var.q.get(str2)) == null || bq3Var.c >= bq3Var2.c)) {
                        rr3Var.q.put(rr3Var.p, bq3Var);
                    }
                    rr3Var.o.p = true;
                }
                bq3 bq3Var3 = !DictationAsr.P() ? (bq3) rr3Var.q.get(str3) : null;
                rr3Var.p = str3;
                cq3 cq3Var = new cq3(rr3Var.l, cl2Var2, bq3Var3, new tg(rr3Var, i2, cl2Var2, (byte) 4));
                rr3Var.o = cq3Var;
                cq3Var.t = DictationAsr.z(rr3Var.b, rr3Var.c, null);
                if (bq3Var3 != null) {
                    StringBuilder p = nu8.p("Dictation: tinyasr: restored ", str3, " (");
                    p.append(bq3Var3.a.length());
                    p.append(" chars) from ");
                    p.append(bq3Var3.c / 32);
                    p.append(" ms");
                    ug4.b(p.toString());
                }
                cq3 cq3Var2 = rr3Var.o;
                int i3 = bq3Var3 != null ? bq3Var3.c : 0;
                cq3Var2.getClass();
                new Thread(new l23((Object) cq3Var2, i3, (byte) 2), "DictationAsr").start();
                if (rr3Var.h) {
                    rr3Var.e();
                }
            }
        });
    }

    public final void l(zq3 zq3Var) {
        String str = this.H;
        if (str == null || zq3Var == null || !str.equals(zq3Var.a) || zq3Var.b < 0.6f) {
            return;
        }
        String str2 = this.H;
        ExecutorService executorService = DictationLid.a;
        if (str2 == null || str2.equals(mk7.g1().getString("tinylid_lang", null))) {
            return;
        }
        mk7.g1().edit().putString("tinylid_lang", str2).apply();
    }

    public final void m(String str) {
        yp3 j0;
        if (this.i || !this.n || this.l == null || (j0 = DictationAsr.j0(str)) == null) {
            return;
        }
        this.t = false;
        this.f.removeCallbacks(this.I);
        n(str);
        k(new cl2((Object) j0, (Object) str, (Object) this.k, (byte) 8), true);
    }

    public final void n(String str) {
        if (str == null || tq3.i(str, this.C)) {
            return;
        }
        this.C = str;
        this.d.I(str);
    }

    public final void o() {
        String str;
        boolean z;
        final byte b;
        long j;
        byte b2;
        final byte b3;
        StringBuilder sb = new StringBuilder("Dictation: start ");
        boolean z2 = this.e;
        sb.append(z2 ? "SIMULATED" : "real");
        sb.append(" sdk=");
        sb.append(Build.VERSION.SDK_INT);
        sb.append(" locale=");
        sb.append(Locale.getDefault());
        char c = ' ';
        if (this.l != null) {
            str = " (captured " + (this.l.c() / 32) + " ms already)";
        } else {
            str = "";
        }
        y69.r(str, sb);
        final byte b4 = 0;
        Handler handler = this.f;
        final byte b5 = 1;
        if (z2) {
            this.L = SystemClock.elapsedRealtime();
            long j2 = 0;
            this.M = 0L;
            handler.post(this.K);
            b(new sd((byte) 10), 500L);
            int i = 0;
            while (i < 5) {
                final int i2 = i + 1;
                String[] strArr = O[i];
                String str2 = strArr[b4];
                final String str3 = strArr[b5];
                b(new Runnable(this) { // from class: nr3
                    public final /* synthetic */ rr3 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b6 = b4;
                        boolean z3 = true;
                        int i3 = i2;
                        rr3 rr3Var = this.b;
                        switch (b6) {
                            case 0:
                                rr3Var.j = i3;
                                xr3 xr3Var = rr3Var.g;
                                if (xr3Var.f) {
                                    xr3Var.c("superseded");
                                }
                                xr3Var.e = i3;
                                xr3Var.f = true;
                                xr3Var.b = "";
                                xr3Var.c = "";
                                xr3Var.d = false;
                                xr3Var.i("session " + i3 + " begin");
                                ug4.b("Dictation: session " + i3 + " start (simulated)");
                                break;
                            default:
                                xr3 xr3Var2 = rr3Var.g;
                                if (!rr3Var.i) {
                                    if (!xr3Var2.g(i3) && i3 != rr3Var.j) {
                                        z3 = false;
                                    }
                                    y69.r(z3 ? "" : " (stale, ignored)", mob.m(i3, "Dictation: session ", " no match"));
                                    if (z3) {
                                        xr3Var2.f(i3, "no match");
                                        rr3Var.d.l(xr3Var2.m());
                                        if (rr3Var.h) {
                                            rr3Var.d(null);
                                            break;
                                        }
                                    }
                                }
                                break;
                        }
                    }
                }, i == 0 ? j2 : 140L);
                byte b6 = 3;
                if (i == 2) {
                    b(new ir3(this, (byte) 3), 60L);
                }
                if (str2.equals("~")) {
                    b(new Runnable(this) { // from class: nr3
                        public final /* synthetic */ rr3 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b62 = b5;
                            boolean z3 = true;
                            int i3 = i2;
                            rr3 rr3Var = this.b;
                            switch (b62) {
                                case 0:
                                    rr3Var.j = i3;
                                    xr3 xr3Var = rr3Var.g;
                                    if (xr3Var.f) {
                                        xr3Var.c("superseded");
                                    }
                                    xr3Var.e = i3;
                                    xr3Var.f = true;
                                    xr3Var.b = "";
                                    xr3Var.c = "";
                                    xr3Var.d = false;
                                    xr3Var.i("session " + i3 + " begin");
                                    ug4.b("Dictation: session " + i3 + " start (simulated)");
                                    break;
                                default:
                                    xr3 xr3Var2 = rr3Var.g;
                                    if (!rr3Var.i) {
                                        if (!xr3Var2.g(i3) && i3 != rr3Var.j) {
                                            z3 = false;
                                        }
                                        y69.r(z3 ? "" : " (stale, ignored)", mob.m(i3, "Dictation: session ", " no match"));
                                        if (z3) {
                                            xr3Var2.f(i3, "no match");
                                            rr3Var.d.l(xr3Var2.m());
                                            if (rr3Var.h) {
                                                rr3Var.d(null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                            }
                        }
                    }, 5000L);
                } else {
                    String[] split = str2.split(" \\| ");
                    int length = split.length;
                    int i3 = b4;
                    while (i3 < length) {
                        String[] split2 = split[i3].split(" ");
                        StringBuilder sb2 = new StringBuilder();
                        int i4 = b4;
                        while (i4 < split2.length) {
                            if (i4 > 0) {
                                sb2.append(c);
                            }
                            sb2.append(split2[i4]);
                            final String sb3 = sb2.toString();
                            if (i == b6) {
                                j = split2[i4].equals("now") ? (byte) 300 : split2[i4].equals("text") ? (byte) 800 : split2[i4].equals("word") ? (byte) 1100 : split2[i4].equals("pause") ? (byte) 1500 : b4;
                            } else {
                                j = 0;
                            }
                            long length2 = (split2[i4].length() * 24) + j + 170 + ((long) (Math.random() * 60.0d));
                            if (split2[i4].equals("feature")) {
                                b2 = b4;
                            } else if (split2[i4].equals("office")) {
                                b2 = 0;
                            } else {
                                final byte b7 = 0;
                                b(new Runnable(this) { // from class: hr3
                                    public final /* synthetic */ rr3 b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b8 = b7;
                                        String str4 = sb3;
                                        int i5 = i2;
                                        rr3 rr3Var = this.b;
                                        switch (b8) {
                                            case 0:
                                                rr3Var.J = SystemClock.elapsedRealtime() + 400;
                                                rr3Var.g(i5, str4);
                                                break;
                                            case 1:
                                                rr3Var.f(i5, str4);
                                                break;
                                            case 2:
                                                rr3Var.J = SystemClock.elapsedRealtime() + 400;
                                                rr3Var.g(i5, str4);
                                                break;
                                            default:
                                                rr3Var.g(i5, str4);
                                                break;
                                        }
                                    }
                                }, length2);
                                b3 = 3;
                                i4++;
                                b6 = b3;
                                b4 = 0;
                                c = ' ';
                            }
                            final String concat = sb3.substring(b2, sb3.length() - split2[i4].length()).concat(split2[i4].equals("feature") ? "feet" : "offers");
                            final byte b8 = 2;
                            b(new Runnable(this) { // from class: hr3
                                public final /* synthetic */ rr3 b;

                                {
                                    this.b = this;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b82 = b8;
                                    String str4 = concat;
                                    int i5 = i2;
                                    rr3 rr3Var = this.b;
                                    switch (b82) {
                                        case 0:
                                            rr3Var.J = SystemClock.elapsedRealtime() + 400;
                                            rr3Var.g(i5, str4);
                                            break;
                                        case 1:
                                            rr3Var.f(i5, str4);
                                            break;
                                        case 2:
                                            rr3Var.J = SystemClock.elapsedRealtime() + 400;
                                            rr3Var.g(i5, str4);
                                            break;
                                        default:
                                            rr3Var.g(i5, str4);
                                            break;
                                    }
                                }
                            }, length2);
                            b3 = 3;
                            b(new Runnable(this) { // from class: hr3
                                public final /* synthetic */ rr3 b;

                                {
                                    this.b = this;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b82 = b3;
                                    String str4 = sb3;
                                    int i5 = i2;
                                    rr3 rr3Var = this.b;
                                    switch (b82) {
                                        case 0:
                                            rr3Var.J = SystemClock.elapsedRealtime() + 400;
                                            rr3Var.g(i5, str4);
                                            break;
                                        case 1:
                                            rr3Var.f(i5, str4);
                                            break;
                                        case 2:
                                            rr3Var.J = SystemClock.elapsedRealtime() + 400;
                                            rr3Var.g(i5, str4);
                                            break;
                                        default:
                                            rr3Var.g(i5, str4);
                                            break;
                                    }
                                }
                            }, 180L);
                            i4++;
                            b6 = b3;
                            b4 = 0;
                            c = ' ';
                        }
                        b(new sd((byte) 10), 650L);
                        i3++;
                        b4 = 0;
                        c = ' ';
                    }
                    if (str3.startsWith("!")) {
                        b = 1;
                        str3 = str3.substring(1);
                    } else {
                        b = 1;
                    }
                    b(new Runnable(this) { // from class: hr3
                        public final /* synthetic */ rr3 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b82 = b;
                            String str4 = str3;
                            int i5 = i2;
                            rr3 rr3Var = this.b;
                            switch (b82) {
                                case 0:
                                    rr3Var.J = SystemClock.elapsedRealtime() + 400;
                                    rr3Var.g(i5, str4);
                                    break;
                                case 1:
                                    rr3Var.f(i5, str4);
                                    break;
                                case 2:
                                    rr3Var.J = SystemClock.elapsedRealtime() + 400;
                                    rr3Var.g(i5, str4);
                                    break;
                                default:
                                    rr3Var.g(i5, str4);
                                    break;
                            }
                        }
                    }, 900L);
                }
                i = i2;
                b4 = 0;
                c = ' ';
                b5 = 1;
                j2 = 0;
            }
            b(new ir3(this, (byte) 0), 1300L);
            return;
        }
        int i5 = 0;
        if (this.l == null) {
            i();
        }
        int i6 = this.b;
        long j3 = this.c;
        Context context = this.a;
        this.k = tq3.f(context, i6, j3);
        if (this.m == null) {
            d("speech recognition unavailable");
            return;
        }
        if (this.l == null) {
            d("microphone error");
            return;
        }
        this.n = true;
        boolean M = DictationAsr.M();
        boolean R = DictationAsr.R();
        this.t = R;
        if (R) {
            if (!this.A) {
                ExecutorService executorService = DictationLid.a;
                if (DictationAsr.R()) {
                    yp3[] k0 = DictationAsr.k0();
                    int length3 = k0.length;
                    int i7 = 0;
                    while (true) {
                        if (i7 >= length3) {
                            z = false;
                            break;
                        }
                        yp3 yp3Var = k0[i7];
                        if (DictationAsr.N(yp3Var) && DictationAsr.V(yp3Var)) {
                            z = true;
                            break;
                        }
                        i7++;
                    }
                    DictationLid.a(context, z, true);
                }
            } else if (context == null) {
                ExecutorService executorService2 = DictationLid.a;
            } else {
                DictationLid.a(context, true, true);
            }
            if (M && DictationAsr.P()) {
                String string = mk7.g1().getString("tinylid_lang", null);
                cl2 z0 = string != null ? DictationAsr.z0(string, this.m) : null;
                if (z0 != null) {
                    this.m = z0;
                }
            } else {
                ArrayList h = tq3.h(context);
                int size = h.size();
                cl2 cl2Var = null;
                while (i5 < size) {
                    Object obj = h.get(i5);
                    i5++;
                    String language = Locale.forLanguageTag((String) obj).getLanguage();
                    if (!TextUtils.isEmpty(language) && (cl2Var = DictationAsr.z0(language, this.m)) != null) {
                        break;
                    }
                }
                if (cl2Var == null) {
                    ExecutorService executorService3 = DictationLid.a;
                    String string2 = mk7.g1().getString("tinylid_lang", null);
                    if (string2 != null) {
                        cl2Var = DictationAsr.z0(string2, this.m);
                    }
                }
                if (cl2Var == null) {
                    cl2Var = new cl2(r2.b, (Object) this.m.o(), this.m.d, (byte) 8);
                }
                this.m = cl2Var;
            }
            handler.postDelayed(this.I, 700L);
        } else {
            n(this.m.o());
        }
        StringBuilder sb4 = new StringBuilder("Dictation: tinyasr route: ");
        sb4.append(this.m);
        sb4.append(" (candidates ");
        sb4.append(this.k);
        sb4.append(", last sure ");
        ExecutorService executorService4 = DictationLid.a;
        sb4.append(mk7.g1().getString("tinylid_lang", null));
        sb4.append(")");
        ug4.b(sb4.toString());
        if (!this.t || !M || DictationAsr.S((yp3) this.m.b) || DictationAsr.N((yp3) this.m.b)) {
            j(this.m);
        } else {
            y69.r(((yp3) this.m.b).a, new StringBuilder("Dictation: tinyasr: waiting for tinylid before downloading "));
        }
    }

    public final void p() {
        cl2 h;
        eq3 eq3Var;
        if (this.i) {
            return;
        }
        this.h = true;
        ug4.b("Dictation: stop requested (session " + this.j + ")");
        if (this.e) {
            Handler handler = this.f;
            handler.removeCallbacksAndMessages(null);
            this.g.f(this.j, "stop");
            this.d.l(this.g.m());
            handler.postDelayed(new ir3(this, (byte) 2), 350L);
            return;
        }
        if (!this.n) {
            d(null);
            return;
        }
        final boolean z = this.w;
        final zq3 n = DictationLid.n(0.0f, this.G);
        boolean z2 = !z || (n != null && n.b < 0.8f);
        if (!this.t || !z2 || this.x || DictationLid.c == 0 || (eq3Var = this.l) == null) {
            if (z) {
                l(n);
            }
            if (this.u || (h = h()) == null) {
                e();
                return;
            }
            eq3 eq3Var2 = this.l;
            if (eq3Var2 != null) {
                eq3Var2.d();
            }
            n(h.o());
            j(h);
            return;
        }
        this.x = true;
        final int i = this.s;
        eq3Var.d();
        eq3 eq3Var3 = this.l;
        final byte[] b = eq3Var3.b(0, eq3Var3.c());
        final jr3 jr3Var = new jr3(i, this, z);
        final int i2 = this.u ? 500 : 1000;
        if (this.G != null) {
            DictationLid.a.execute(new ah3(b, new ubf() { // from class: kr3
                @Override // ubf
                public final void a(Object obj) {
                    Integer num = (Integer) obj;
                    rr3 rr3Var = rr3.this;
                    if (rr3Var.i) {
                        return;
                    }
                    if (i == rr3Var.s) {
                        if (z && num.intValue() - rr3Var.E < 1000) {
                            rr3Var.l(n);
                            rr3Var.e();
                            return;
                        }
                        int intValue = num.intValue();
                        int i3 = rr3Var.E;
                        jr3 jr3Var2 = jr3Var;
                        if (intValue <= i3) {
                            jr3Var2.d(i3, 0L, rr3Var.G);
                        } else {
                            DictationLid.j(i2, jr3Var2, rr3Var.a(), b);
                        }
                    }
                }
            }, (byte) 21));
        } else {
            DictationLid.j(i2, jr3Var, a(), b);
        }
    }
}
