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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class fr3 {
    public static final int[] N = {1000, 2000, 5000, 10000};
    public static final String[][] O = {new String[]{"hey guys how are you", "Hey guys, how are you?"}, new String[]{"what do you think about this new feature | I recorded it this morning on my way to the office", "!I recorded it this morning on my way to the office."}, new String[]{"~", ""}, new String[]{"I think dictation looks really nice now and the text keeps every word even when I pause for a while", "I think dictation looks really nice now, and the text keeps every word even when I pause for a while."}, new String[]{"let's test it a bit more | then ship it to everyone this week if nobody finds a problem", "!Then ship it to everyone this week if nobody finds a problem."}};
    public boolean A;
    public tp3 B;
    public String C;
    public int D;
    public int E;
    public long F;
    public float[] G;
    public String H;
    public final dr3 I;
    public long J;
    public final dr3 K;
    public long L;
    public long M;
    public final Context a;
    public final int b;
    public final long c;
    public final er3 d;
    public final boolean e;
    public final Handler f = new Handler(Looper.getMainLooper());
    public final lr3 g;
    public boolean h;
    public boolean i;
    public int j;
    public ArrayList k;
    public tp3 l;
    public ue3 m;
    public boolean n;
    public rp3 o;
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

    public fr3(Context context, int i, long j, boolean z, er3 er3Var) {
        lr3 lr3Var = new lr3();
        this.g = lr3Var;
        this.k = new ArrayList();
        this.q = new HashMap();
        this.r = "";
        this.I = new dr3(this, (byte) 0);
        this.K = new dr3(this, (byte) 1);
        this.a = context.getApplicationContext();
        this.b = i;
        this.c = j;
        this.e = z;
        this.d = er3Var;
        lr3Var.g = new tc3((byte) 23);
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
        this.f.postAtTime(new uj3(this, runnable, (byte) 19), SystemClock.uptimeMillis() + this.M);
    }

    public final void c() {
        this.i = true;
        this.f.removeCallbacksAndMessages(null);
        rp3 rp3Var = this.o;
        if (rp3Var != null) {
            rp3Var.p = true;
        }
        tp3 tp3Var = this.l;
        if (tp3Var != null) {
            tp3Var.d();
            this.l = null;
        }
    }

    public final void d(String str) {
        if (this.i) {
            return;
        }
        this.i = true;
        this.f.removeCallbacksAndMessages(null);
        rp3 rp3Var = this.o;
        if (rp3Var != null) {
            rp3Var.p = true;
        }
        tp3 tp3Var = this.l;
        if (tp3Var != null) {
            tp3Var.d();
            this.l = null;
        }
        String m = this.n ? this.r : this.g.m();
        StringBuilder p = vu8.p("Dictation: finish error=", str, " sessions=");
        p.append(this.j);
        p.append(" chars=");
        p.append(m.length());
        zf4.b(p.toString());
        this.d.a(m, str);
    }

    public final void e() {
        rp3 rp3Var = this.o;
        if (rp3Var != null) {
            rp3Var.s = new wq3(this, (byte) 1);
            rp3Var.o = true;
            return;
        }
        tp3 tp3Var = this.l;
        if (tp3Var != null) {
            tp3Var.d();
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
        lr3 lr3Var = this.g;
        boolean g = lr3Var.g(i);
        StringBuilder m = nu9.m(i, "Dictation: session ", " final ");
        m.append(lr3.b(str));
        nu9.s(g ? "" : " (stale)", m);
        if (g) {
            if (lr3Var.g(i)) {
                String m2 = lr3Var.m();
                String trim = str.trim();
                if (!trim.isEmpty()) {
                    ArrayList n = lr3.n(trim);
                    ArrayList n2 = lr3.n(lr3Var.b);
                    if (n2.isEmpty() || !lr3.l(n, n2, Math.min(3, n2.size()))) {
                        lr3Var.a(trim, lr3Var.d);
                    } else {
                        lr3Var.b = "";
                        lr3Var.c = trim;
                    }
                }
                lr3Var.c("final");
                z = !m2.equals(lr3Var.m());
            } else {
                StringBuilder m3 = nu9.m(i, "session ", " STALE final ignored (current ");
                m3.append(lr3Var.e);
                m3.append(", open ");
                m3.append(lr3Var.f);
                m3.append("): ");
                m3.append(lr3.b(str));
                lr3Var.i(m3.toString());
                z = false;
            }
            if (z) {
                this.d.f(lr3Var.m());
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
        lr3 lr3Var = this.g;
        boolean z = false;
        if (lr3Var.g(i)) {
            String m = lr3Var.m();
            String trim = str.trim();
            if (!str.isEmpty() && Character.isWhitespace(str.charAt(0))) {
                z = true;
            }
            lr3Var.a(trim, z);
            z = !m.equals(lr3Var.m());
        } else {
            StringBuilder m2 = nu9.m(i, "session ", " STALE partial ignored (current ");
            m2.append(lr3Var.e);
            m2.append(", open ");
            m2.append(lr3Var.f);
            m2.append("): ");
            m2.append(lr3.b(str));
            lr3Var.i(m2.toString());
        }
        if (!z || this.h) {
            return;
        }
        this.d.f(lr3Var.m());
    }

    public final ue3 h() {
        np3 j0;
        ArrayList h = iq3.h(this.a);
        int size = h.size();
        int i = 0;
        while (i < size) {
            Object obj = h.get(i);
            i++;
            String language = Locale.forLanguageTag((String) obj).getLanguage();
            if (!TextUtils.isEmpty(language) && (j0 = DictationAsr.j0(language)) != null) {
                return new ue3((Object) j0, (Object) language, (Object) this.k, (byte) 1);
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
        tp3 tp3Var = this.B;
        if (tp3Var != null) {
            this.l = tp3Var;
            tp3Var.g = new ar3(this, (byte) 0);
            this.m = DictationAsr.w0(iq3.f(this.a, this.b, this.c));
            return;
        }
        ue3 w0 = DictationAsr.w0(iq3.f(this.a, this.b, this.c));
        this.m = w0;
        if (w0 != null) {
            tp3 tp3Var2 = new tp3();
            this.l = tp3Var2;
            ar3 ar3Var = new ar3(this, (byte) 1);
            try {
                AudioRecord audioRecord2 = new AudioRecord(6, zd1.AUDIO_CONTENT_SAMPLING_RATE, 16, 2, Math.max(AudioRecord.getMinBufferSize(zd1.AUDIO_CONTENT_SAMPLING_RATE, 16, 2), 12800));
                tp3Var2.e = audioRecord2;
                state = audioRecord2.getState();
                audioRecord = tp3Var2.e;
            } catch (Exception e) {
                zf4.e("Dictation: audio capture", e);
                AudioRecord audioRecord3 = tp3Var2.e;
                if (audioRecord3 != null) {
                    audioRecord3.release();
                }
                tp3Var2.e = null;
            }
            if (state != 1) {
                audioRecord.release();
                tp3Var2.e = null;
                zf4.b("Dictation: own audio capture unavailable");
                this.l = null;
                return;
            }
            audioRecord.startRecording();
            Thread thread = new Thread(new uj3(tp3Var2, ar3Var, (byte) 14), "DictationAudio");
            tp3Var2.f = thread;
            thread.start();
        }
    }

    public final void j(ue3 ue3Var) {
        k(ue3Var, this.A);
    }

    public final void k(final ue3 ue3Var, boolean z) {
        this.u = true;
        final int i = this.s + 1;
        this.s = i;
        this.m = ue3Var;
        final String str = ((np3) ue3Var.b).a + ":" + ((String) ue3Var.c);
        DictationAsr.O0((np3) ue3Var.b, z, new op3() { // from class: uq3
            @Override // op3
            public final void a(boolean z2) {
                String str2;
                qp3 qp3Var;
                qp3 qp3Var2;
                fr3 fr3Var = fr3.this;
                int i2 = i;
                String str3 = str;
                ue3 ue3Var2 = ue3Var;
                if (fr3Var.i || i2 != fr3Var.s) {
                    return;
                }
                if (!z2) {
                    fr3Var.d("speech model download failed");
                    return;
                }
                if (fr3Var.o != null) {
                    if (!DictationAsr.P() && (str2 = fr3Var.p) != null && (qp3Var = fr3Var.o.h) != null && ((qp3Var2 = (qp3) fr3Var.q.get(str2)) == null || qp3Var.c >= qp3Var2.c)) {
                        fr3Var.q.put(fr3Var.p, qp3Var);
                    }
                    fr3Var.o.p = true;
                }
                qp3 qp3Var3 = !DictationAsr.P() ? (qp3) fr3Var.q.get(str3) : null;
                fr3Var.p = str3;
                rp3 rp3Var = new rp3(fr3Var.l, ue3Var2, qp3Var3, new wf(fr3Var, i2, ue3Var2, (byte) 4));
                fr3Var.o = rp3Var;
                rp3Var.t = DictationAsr.z(fr3Var.b, fr3Var.c, null);
                if (qp3Var3 != null) {
                    StringBuilder p = vu8.p("Dictation: tinyasr: restored ", str3, " (");
                    p.append(qp3Var3.a.length());
                    p.append(" chars) from ");
                    p.append(qp3Var3.c / 32);
                    p.append(" ms");
                    zf4.b(p.toString());
                }
                rp3 rp3Var2 = fr3Var.o;
                int i3 = qp3Var3 != null ? qp3Var3.c : 0;
                rp3Var2.getClass();
                new Thread(new d33((Object) rp3Var2, i3, (byte) 2), "DictationAsr").start();
                if (fr3Var.h) {
                    fr3Var.e();
                }
            }
        });
    }

    public final void l(nq3 nq3Var) {
        String str = this.H;
        if (str == null || nq3Var == null || !str.equals(nq3Var.a) || nq3Var.b < 0.6f) {
            return;
        }
        String str2 = this.H;
        ExecutorService executorService = DictationLid.a;
        if (str2 == null || str2.equals(pk7.e1().getString("tinylid_lang", null))) {
            return;
        }
        pk7.e1().edit().putString("tinylid_lang", str2).apply();
    }

    public final void m(String str) {
        np3 j0;
        if (this.i || !this.n || this.l == null || (j0 = DictationAsr.j0(str)) == null) {
            return;
        }
        this.t = false;
        this.f.removeCallbacks(this.I);
        n(str);
        k(new ue3((Object) j0, (Object) str, (Object) this.k, (byte) 1), true);
    }

    public final void n(String str) {
        if (str == null || iq3.i(str, this.C)) {
            return;
        }
        this.C = str;
        this.d.i(str);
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
        nu9.s(str, sb);
        final byte b4 = 0;
        Handler handler = this.f;
        final byte b5 = 1;
        if (z2) {
            this.L = SystemClock.elapsedRealtime();
            long j2 = 0;
            this.M = 0L;
            handler.post(this.K);
            b(new vc((byte) 10), 500L);
            int i = 0;
            while (i < 5) {
                final int i2 = i + 1;
                String[] strArr = O[i];
                String str2 = strArr[b4];
                final String str3 = strArr[b5];
                b(new Runnable(this) { // from class: br3
                    public final /* synthetic */ fr3 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b6 = b4;
                        boolean z3 = true;
                        int i3 = i2;
                        fr3 fr3Var = this.b;
                        switch (b6) {
                            case 0:
                                fr3Var.j = i3;
                                lr3 lr3Var = fr3Var.g;
                                if (lr3Var.f) {
                                    lr3Var.c("superseded");
                                }
                                lr3Var.e = i3;
                                lr3Var.f = true;
                                lr3Var.b = "";
                                lr3Var.c = "";
                                lr3Var.d = false;
                                lr3Var.i("session " + i3 + " begin");
                                zf4.b("Dictation: session " + i3 + " start (simulated)");
                                break;
                            default:
                                lr3 lr3Var2 = fr3Var.g;
                                if (!fr3Var.i) {
                                    if (!lr3Var2.g(i3) && i3 != fr3Var.j) {
                                        z3 = false;
                                    }
                                    nu9.s(z3 ? "" : " (stale, ignored)", nu9.m(i3, "Dictation: session ", " no match"));
                                    if (z3) {
                                        lr3Var2.f(i3, "no match");
                                        fr3Var.d.f(lr3Var2.m());
                                        if (fr3Var.h) {
                                            fr3Var.d(null);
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
                    b(new wq3(this, (byte) 3), 60L);
                }
                if (str2.equals("~")) {
                    b(new Runnable(this) { // from class: br3
                        public final /* synthetic */ fr3 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b62 = b5;
                            boolean z3 = true;
                            int i3 = i2;
                            fr3 fr3Var = this.b;
                            switch (b62) {
                                case 0:
                                    fr3Var.j = i3;
                                    lr3 lr3Var = fr3Var.g;
                                    if (lr3Var.f) {
                                        lr3Var.c("superseded");
                                    }
                                    lr3Var.e = i3;
                                    lr3Var.f = true;
                                    lr3Var.b = "";
                                    lr3Var.c = "";
                                    lr3Var.d = false;
                                    lr3Var.i("session " + i3 + " begin");
                                    zf4.b("Dictation: session " + i3 + " start (simulated)");
                                    break;
                                default:
                                    lr3 lr3Var2 = fr3Var.g;
                                    if (!fr3Var.i) {
                                        if (!lr3Var2.g(i3) && i3 != fr3Var.j) {
                                            z3 = false;
                                        }
                                        nu9.s(z3 ? "" : " (stale, ignored)", nu9.m(i3, "Dictation: session ", " no match"));
                                        if (z3) {
                                            lr3Var2.f(i3, "no match");
                                            fr3Var.d.f(lr3Var2.m());
                                            if (fr3Var.h) {
                                                fr3Var.d(null);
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
                                b(new Runnable(this) { // from class: vq3
                                    public final /* synthetic */ fr3 b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b8 = b7;
                                        String str4 = sb3;
                                        int i5 = i2;
                                        fr3 fr3Var = this.b;
                                        switch (b8) {
                                            case 0:
                                                fr3Var.J = SystemClock.elapsedRealtime() + 400;
                                                fr3Var.g(i5, str4);
                                                break;
                                            case 1:
                                                fr3Var.f(i5, str4);
                                                break;
                                            case 2:
                                                fr3Var.J = SystemClock.elapsedRealtime() + 400;
                                                fr3Var.g(i5, str4);
                                                break;
                                            default:
                                                fr3Var.g(i5, str4);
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
                            b(new Runnable(this) { // from class: vq3
                                public final /* synthetic */ fr3 b;

                                {
                                    this.b = this;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b82 = b8;
                                    String str4 = concat;
                                    int i5 = i2;
                                    fr3 fr3Var = this.b;
                                    switch (b82) {
                                        case 0:
                                            fr3Var.J = SystemClock.elapsedRealtime() + 400;
                                            fr3Var.g(i5, str4);
                                            break;
                                        case 1:
                                            fr3Var.f(i5, str4);
                                            break;
                                        case 2:
                                            fr3Var.J = SystemClock.elapsedRealtime() + 400;
                                            fr3Var.g(i5, str4);
                                            break;
                                        default:
                                            fr3Var.g(i5, str4);
                                            break;
                                    }
                                }
                            }, length2);
                            b3 = 3;
                            b(new Runnable(this) { // from class: vq3
                                public final /* synthetic */ fr3 b;

                                {
                                    this.b = this;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b82 = b3;
                                    String str4 = sb3;
                                    int i5 = i2;
                                    fr3 fr3Var = this.b;
                                    switch (b82) {
                                        case 0:
                                            fr3Var.J = SystemClock.elapsedRealtime() + 400;
                                            fr3Var.g(i5, str4);
                                            break;
                                        case 1:
                                            fr3Var.f(i5, str4);
                                            break;
                                        case 2:
                                            fr3Var.J = SystemClock.elapsedRealtime() + 400;
                                            fr3Var.g(i5, str4);
                                            break;
                                        default:
                                            fr3Var.g(i5, str4);
                                            break;
                                    }
                                }
                            }, 180L);
                            i4++;
                            b6 = b3;
                            b4 = 0;
                            c = ' ';
                        }
                        b(new vc((byte) 10), 650L);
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
                    b(new Runnable(this) { // from class: vq3
                        public final /* synthetic */ fr3 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b82 = b;
                            String str4 = str3;
                            int i5 = i2;
                            fr3 fr3Var = this.b;
                            switch (b82) {
                                case 0:
                                    fr3Var.J = SystemClock.elapsedRealtime() + 400;
                                    fr3Var.g(i5, str4);
                                    break;
                                case 1:
                                    fr3Var.f(i5, str4);
                                    break;
                                case 2:
                                    fr3Var.J = SystemClock.elapsedRealtime() + 400;
                                    fr3Var.g(i5, str4);
                                    break;
                                default:
                                    fr3Var.g(i5, str4);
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
            b(new wq3(this, (byte) 0), 1300L);
            return;
        }
        int i5 = 0;
        if (this.l == null) {
            i();
        }
        int i6 = this.b;
        long j3 = this.c;
        Context context = this.a;
        this.k = iq3.f(context, i6, j3);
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
                    np3[] k0 = DictationAsr.k0();
                    int length3 = k0.length;
                    int i7 = 0;
                    while (true) {
                        if (i7 >= length3) {
                            z = false;
                            break;
                        }
                        np3 np3Var = k0[i7];
                        if (DictationAsr.N(np3Var) && DictationAsr.V(np3Var)) {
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
                String string = pk7.e1().getString("tinylid_lang", null);
                ue3 z0 = string != null ? DictationAsr.z0(string, this.m) : null;
                if (z0 != null) {
                    this.m = z0;
                }
            } else {
                ArrayList h = iq3.h(context);
                int size = h.size();
                ue3 ue3Var = null;
                while (i5 < size) {
                    Object obj = h.get(i5);
                    i5++;
                    String language = Locale.forLanguageTag((String) obj).getLanguage();
                    if (!TextUtils.isEmpty(language) && (ue3Var = DictationAsr.z0(language, this.m)) != null) {
                        break;
                    }
                }
                if (ue3Var == null) {
                    ExecutorService executorService3 = DictationLid.a;
                    String string2 = pk7.e1().getString("tinylid_lang", null);
                    if (string2 != null) {
                        ue3Var = DictationAsr.z0(string2, this.m);
                    }
                }
                if (ue3Var == null) {
                    ue3Var = new ue3(r2.b, (Object) this.m.s(), this.m.d, (byte) 1);
                }
                this.m = ue3Var;
            }
            handler.postDelayed(this.I, 700L);
        } else {
            n(this.m.s());
        }
        StringBuilder sb4 = new StringBuilder("Dictation: tinyasr route: ");
        sb4.append(this.m);
        sb4.append(" (candidates ");
        sb4.append(this.k);
        sb4.append(", last sure ");
        ExecutorService executorService4 = DictationLid.a;
        sb4.append(pk7.e1().getString("tinylid_lang", null));
        sb4.append(")");
        zf4.b(sb4.toString());
        if (!this.t || !M || DictationAsr.S((np3) this.m.b) || DictationAsr.N((np3) this.m.b)) {
            j(this.m);
        } else {
            nu9.s(((np3) this.m.b).a, new StringBuilder("Dictation: tinyasr: waiting for tinylid before downloading "));
        }
    }

    public final void p() {
        ue3 h;
        tp3 tp3Var;
        if (this.i) {
            return;
        }
        this.h = true;
        zf4.b("Dictation: stop requested (session " + this.j + ")");
        if (this.e) {
            Handler handler = this.f;
            handler.removeCallbacksAndMessages(null);
            this.g.f(this.j, "stop");
            this.d.f(this.g.m());
            handler.postDelayed(new wq3(this, (byte) 2), 350L);
            return;
        }
        if (!this.n) {
            d(null);
            return;
        }
        final boolean z = this.w;
        final nq3 n = DictationLid.n(0.0f, this.G);
        boolean z2 = !z || (n != null && n.b < 0.8f);
        if (!this.t || !z2 || this.x || DictationLid.c == 0 || (tp3Var = this.l) == null) {
            if (z) {
                l(n);
            }
            if (this.u || (h = h()) == null) {
                e();
                return;
            }
            tp3 tp3Var2 = this.l;
            if (tp3Var2 != null) {
                tp3Var2.d();
            }
            n(h.s());
            j(h);
            return;
        }
        this.x = true;
        final int i = this.s;
        tp3Var.d();
        tp3 tp3Var3 = this.l;
        final byte[] b = tp3Var3.b(0, tp3Var3.c());
        final xq3 xq3Var = new xq3(i, this, z);
        final int i2 = this.u ? 500 : 1000;
        if (this.G != null) {
            DictationLid.a.execute(new uj3(b, new cqc() { // from class: yq3
                @Override // cqc
                public final void a(Object obj) {
                    Integer num = (Integer) obj;
                    fr3 fr3Var = fr3.this;
                    if (fr3Var.i) {
                        return;
                    }
                    if (i == fr3Var.s) {
                        if (z && num.intValue() - fr3Var.E < 1000) {
                            fr3Var.l(n);
                            fr3Var.e();
                            return;
                        }
                        int intValue = num.intValue();
                        int i3 = fr3Var.E;
                        xq3 xq3Var2 = xq3Var;
                        if (intValue <= i3) {
                            xq3Var2.a(fr3Var.G, 0L, i3);
                        } else {
                            DictationLid.j(i2, xq3Var2, fr3Var.a(), b);
                        }
                    }
                }
            }, (byte) 18));
        } else {
            DictationLid.j(i2, xq3Var, a(), b);
        }
    }
}
