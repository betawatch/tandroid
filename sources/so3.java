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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class so3 {
    public static final int[] O = {1000, 2000, 5000, 10000};
    public static final String[][] P = {new String[]{"hey guys how are you", "Hey guys, how are you?"}, new String[]{"what do you think about this new feature | I recorded it this morning on my way to the office", "!I recorded it this morning on my way to the office."}, new String[]{"~", ""}, new String[]{"I think dictation looks really nice now and the text keeps every word even when I pause for a while", "I think dictation looks really nice now, and the text keeps every word even when I pause for a while."}, new String[]{"let's test it a bit more | then ship it to everyone this week if nobody finds a problem", "!Then ship it to everyone this week if nobody finds a problem."}};
    public boolean A;
    public en3 B;
    public String C;
    public boolean D;
    public int E;
    public int F;
    public long G;
    public float[] H;
    public String I;
    public final qo3 J;
    public long K;
    public final qo3 L;
    public long M;
    public long N;
    public final Context a;
    public final int b;
    public final long c;
    public final ro3 d;
    public final boolean e;
    public final Handler f = new Handler(Looper.getMainLooper());
    public final yo3 g;
    public boolean h;
    public boolean i;
    public int j;
    public ArrayList k;
    public en3 l;
    public qg2 m;
    public boolean n;
    public cn3 o;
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

    public so3(Context context, int i, long j, boolean z, ro3 ro3Var) {
        yo3 yo3Var = new yo3();
        this.g = yo3Var;
        this.k = new ArrayList();
        this.q = new HashMap();
        this.r = "";
        this.J = new qo3(this, (byte) 0);
        this.L = new qo3(this, (byte) 1);
        this.a = context.getApplicationContext();
        this.b = i;
        this.c = j;
        this.e = z;
        this.d = ro3Var;
        yo3Var.g = new o93((byte) 28);
    }

    public final String a() {
        if (this.u || !DictationAsr.L()) {
            return DictationAsr.c0(DictationLid.d, this.m);
        }
        String[] b0 = DictationAsr.b0();
        if (b0.length == 0) {
            return null;
        }
        return TextUtils.join(",", b0);
    }

    public final void b(Runnable runnable, long j) {
        this.N += j;
        this.f.postAtTime(new fe3(this, runnable, (byte) 22), SystemClock.uptimeMillis() + this.N);
    }

    public final void c() {
        this.i = true;
        this.f.removeCallbacksAndMessages(null);
        cn3 cn3Var = this.o;
        if (cn3Var != null) {
            cn3Var.p = true;
        }
        en3 en3Var = this.l;
        if (en3Var != null) {
            en3Var.d();
            this.l = null;
        }
    }

    public final void d(String str) {
        if (this.i) {
            return;
        }
        this.i = true;
        this.f.removeCallbacksAndMessages(null);
        cn3 cn3Var = this.o;
        if (cn3Var != null) {
            cn3Var.p = true;
        }
        en3 en3Var = this.l;
        if (en3Var != null) {
            en3Var.d();
            this.l = null;
        }
        String m = this.n ? this.r : this.g.m();
        StringBuilder p = qm8.p("Dictation: finish error=", str, " sessions=");
        p.append(this.j);
        p.append(" chars=");
        p.append(m.length());
        xc4.b(p.toString());
        this.d.b(m, str);
    }

    public final void e() {
        cn3 cn3Var = this.o;
        if (cn3Var != null) {
            cn3Var.r = new jo3(this, (byte) 1);
            cn3Var.o = true;
            return;
        }
        en3 en3Var = this.l;
        if (en3Var != null) {
            en3Var.d();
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
        yo3 yo3Var = this.g;
        boolean g = yo3Var.g(i);
        StringBuilder m = dja.m(i, "Dictation: session ", " final ");
        m.append(yo3.b(str));
        s98.q(g ? "" : " (stale)", m);
        if (g) {
            if (yo3Var.g(i)) {
                String m2 = yo3Var.m();
                String trim = str.trim();
                if (!trim.isEmpty()) {
                    ArrayList n = yo3.n(trim);
                    ArrayList n2 = yo3.n(yo3Var.b);
                    if (n2.isEmpty() || !yo3.l(n, n2, Math.min(3, n2.size()))) {
                        yo3Var.a(trim, yo3Var.d);
                    } else {
                        yo3Var.b = "";
                        yo3Var.c = trim;
                    }
                }
                yo3Var.c("final");
                z = !m2.equals(yo3Var.m());
            } else {
                StringBuilder m3 = dja.m(i, "session ", " STALE final ignored (current ");
                m3.append(yo3Var.e);
                m3.append(", open ");
                m3.append(yo3Var.f);
                m3.append("): ");
                m3.append(yo3.b(str));
                yo3Var.i(m3.toString());
                z = false;
            }
            if (z) {
                this.d.l(yo3Var.m());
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
        yo3 yo3Var = this.g;
        boolean z = false;
        if (yo3Var.g(i)) {
            String m = yo3Var.m();
            String trim = str.trim();
            if (!str.isEmpty() && Character.isWhitespace(str.charAt(0))) {
                z = true;
            }
            yo3Var.a(trim, z);
            z = !m.equals(yo3Var.m());
        } else {
            StringBuilder m2 = dja.m(i, "session ", " STALE partial ignored (current ");
            m2.append(yo3Var.e);
            m2.append(", open ");
            m2.append(yo3Var.f);
            m2.append("): ");
            m2.append(yo3.b(str));
            yo3Var.i(m2.toString());
        }
        if (!z || this.h) {
            return;
        }
        this.d.l(yo3Var.m());
    }

    public final qg2 h() {
        ym3 i0;
        ArrayList h = un3.h(this.a);
        int size = h.size();
        int i = 0;
        while (i < size) {
            Object obj = h.get(i);
            i++;
            String language = Locale.forLanguageTag((String) obj).getLanguage();
            if (!TextUtils.isEmpty(language) && (i0 = DictationAsr.i0(language)) != null) {
                return new qg2((Object) i0, (Object) language, (Object) this.k, (byte) 11);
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
        en3 en3Var = this.B;
        if (en3Var != null) {
            this.l = en3Var;
            en3Var.g = new no3(this, (byte) 0);
            this.m = DictationAsr.w0(un3.f(this.a, this.b, this.c));
            return;
        }
        qg2 w0 = DictationAsr.w0(un3.f(this.a, this.b, this.c));
        this.m = w0;
        if (w0 != null) {
            en3 en3Var2 = new en3();
            this.l = en3Var2;
            no3 no3Var = new no3(this, (byte) 1);
            try {
                AudioRecord audioRecord2 = new AudioRecord(6, kd1.AUDIO_CONTENT_SAMPLING_RATE, 16, 2, Math.max(AudioRecord.getMinBufferSize(kd1.AUDIO_CONTENT_SAMPLING_RATE, 16, 2), 12800));
                en3Var2.e = audioRecord2;
                state = audioRecord2.getState();
                audioRecord = en3Var2.e;
            } catch (Exception e) {
                xc4.e("Dictation: audio capture", e);
                AudioRecord audioRecord3 = en3Var2.e;
                if (audioRecord3 != null) {
                    audioRecord3.release();
                }
                en3Var2.e = null;
            }
            if (state != 1) {
                audioRecord.release();
                en3Var2.e = null;
                xc4.b("Dictation: own audio capture unavailable");
                this.l = null;
                return;
            }
            audioRecord.startRecording();
            Thread thread = new Thread(new fe3(en3Var2, no3Var, (byte) 17), "DictationAudio");
            en3Var2.f = thread;
            thread.start();
        }
    }

    public final void j(qg2 qg2Var) {
        boolean z = this.A;
        this.u = true;
        int i = this.s + 1;
        this.s = i;
        this.m = qg2Var;
        DictationAsr.M0((ym3) qg2Var.b, z, new ho3(this, i, qg2Var.G(), qg2Var));
    }

    public final void k(ao3 ao3Var) {
        String str = this.I;
        if (str == null || ao3Var == null || !str.equals(ao3Var.a) || ao3Var.b < 0.6f) {
            return;
        }
        String str2 = this.I;
        ExecutorService executorService = DictationLid.a;
        if (str2 == null || str2.equals(rd7.g1().getString("tinylid_lang", null))) {
            return;
        }
        rd7.g1().edit().putString("tinylid_lang", str2).apply();
    }

    public final void l() {
        if (this.i || this.h || !this.n || this.l == null) {
            return;
        }
        this.t = true;
        boolean z = false;
        this.x = false;
        this.w = false;
        this.I = null;
        this.H = null;
        this.E = 0;
        this.F = 0;
        this.z = 0;
        this.y = 0;
        this.G = 0L;
        this.C = null;
        this.D = true;
        boolean z2 = this.A;
        Context context = this.a;
        if (!z2) {
            ExecutorService executorService = DictationLid.a;
            if (DictationAsr.Q()) {
                ym3[] k0 = DictationAsr.k0();
                int length = k0.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        break;
                    }
                    ym3 ym3Var = k0[i];
                    if (DictationAsr.M(ym3Var) && DictationAsr.U(ym3Var)) {
                        z = true;
                        break;
                    }
                    i++;
                }
                DictationLid.a(context, z, true);
            }
        } else if (context == null) {
            ExecutorService executorService2 = DictationLid.a;
        } else {
            DictationLid.a(context, true, true);
        }
        xc4.b("Dictation: tinyasr: Auto-Detect picked, tinylid on (route " + this.m + ")");
        Handler handler = this.f;
        qo3 qo3Var = this.J;
        handler.removeCallbacks(qo3Var);
        handler.post(qo3Var);
    }

    public final void m(String str) {
        ym3 i0;
        if (this.i || !this.n || this.l == null || (i0 = DictationAsr.i0(str)) == null) {
            return;
        }
        this.t = false;
        this.f.removeCallbacks(this.J);
        n(str);
        qg2 qg2Var = new qg2((Object) i0, (Object) str, (Object) this.k, (byte) 11);
        this.u = true;
        int i = this.s + 1;
        this.s = i;
        this.m = qg2Var;
        DictationAsr.M0(i0, true, new ho3(this, i, qg2Var.G(), qg2Var));
    }

    public final void n(String str) {
        if (str != null) {
            this.D = false;
            if (un3.i(str, this.C)) {
                return;
            }
            this.C = str;
            this.d.p(str);
        }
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
        s98.q(str, sb);
        final byte b4 = 0;
        Handler handler = this.f;
        final byte b5 = 1;
        if (z2) {
            this.M = SystemClock.elapsedRealtime();
            long j2 = 0;
            this.N = 0L;
            handler.post(this.L);
            b(new ud((byte) 10), 500L);
            int i = 0;
            while (i < 5) {
                final int i2 = i + 1;
                String[] strArr = P[i];
                String str2 = strArr[b4];
                final String str3 = strArr[b5];
                b(new Runnable(this) { // from class: oo3
                    public final /* synthetic */ so3 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b6 = b4;
                        boolean z3 = true;
                        int i3 = i2;
                        so3 so3Var = this.b;
                        switch (b6) {
                            case 0:
                                so3Var.j = i3;
                                yo3 yo3Var = so3Var.g;
                                if (yo3Var.f) {
                                    yo3Var.c("superseded");
                                }
                                yo3Var.e = i3;
                                yo3Var.f = true;
                                yo3Var.b = "";
                                yo3Var.c = "";
                                yo3Var.d = false;
                                yo3Var.i("session " + i3 + " begin");
                                xc4.b("Dictation: session " + i3 + " start (simulated)");
                                break;
                            default:
                                yo3 yo3Var2 = so3Var.g;
                                if (!so3Var.i) {
                                    if (!yo3Var2.g(i3) && i3 != so3Var.j) {
                                        z3 = false;
                                    }
                                    s98.q(z3 ? "" : " (stale, ignored)", dja.m(i3, "Dictation: session ", " no match"));
                                    if (z3) {
                                        yo3Var2.f(i3, "no match");
                                        so3Var.d.l(yo3Var2.m());
                                        if (so3Var.h) {
                                            so3Var.d(null);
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
                    b(new jo3(this, (byte) 3), 60L);
                }
                if (str2.equals("~")) {
                    b(new Runnable(this) { // from class: oo3
                        public final /* synthetic */ so3 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b62 = b5;
                            boolean z3 = true;
                            int i3 = i2;
                            so3 so3Var = this.b;
                            switch (b62) {
                                case 0:
                                    so3Var.j = i3;
                                    yo3 yo3Var = so3Var.g;
                                    if (yo3Var.f) {
                                        yo3Var.c("superseded");
                                    }
                                    yo3Var.e = i3;
                                    yo3Var.f = true;
                                    yo3Var.b = "";
                                    yo3Var.c = "";
                                    yo3Var.d = false;
                                    yo3Var.i("session " + i3 + " begin");
                                    xc4.b("Dictation: session " + i3 + " start (simulated)");
                                    break;
                                default:
                                    yo3 yo3Var2 = so3Var.g;
                                    if (!so3Var.i) {
                                        if (!yo3Var2.g(i3) && i3 != so3Var.j) {
                                            z3 = false;
                                        }
                                        s98.q(z3 ? "" : " (stale, ignored)", dja.m(i3, "Dictation: session ", " no match"));
                                        if (z3) {
                                            yo3Var2.f(i3, "no match");
                                            so3Var.d.l(yo3Var2.m());
                                            if (so3Var.h) {
                                                so3Var.d(null);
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
                                b(new Runnable(this) { // from class: io3
                                    public final /* synthetic */ so3 b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b8 = b7;
                                        String str4 = sb3;
                                        int i5 = i2;
                                        so3 so3Var = this.b;
                                        switch (b8) {
                                            case 0:
                                                so3Var.K = SystemClock.elapsedRealtime() + 400;
                                                so3Var.g(i5, str4);
                                                break;
                                            case 1:
                                                so3Var.f(i5, str4);
                                                break;
                                            case 2:
                                                so3Var.K = SystemClock.elapsedRealtime() + 400;
                                                so3Var.g(i5, str4);
                                                break;
                                            default:
                                                so3Var.g(i5, str4);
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
                            b(new Runnable(this) { // from class: io3
                                public final /* synthetic */ so3 b;

                                {
                                    this.b = this;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b82 = b8;
                                    String str4 = concat;
                                    int i5 = i2;
                                    so3 so3Var = this.b;
                                    switch (b82) {
                                        case 0:
                                            so3Var.K = SystemClock.elapsedRealtime() + 400;
                                            so3Var.g(i5, str4);
                                            break;
                                        case 1:
                                            so3Var.f(i5, str4);
                                            break;
                                        case 2:
                                            so3Var.K = SystemClock.elapsedRealtime() + 400;
                                            so3Var.g(i5, str4);
                                            break;
                                        default:
                                            so3Var.g(i5, str4);
                                            break;
                                    }
                                }
                            }, length2);
                            b3 = 3;
                            b(new Runnable(this) { // from class: io3
                                public final /* synthetic */ so3 b;

                                {
                                    this.b = this;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b82 = b3;
                                    String str4 = sb3;
                                    int i5 = i2;
                                    so3 so3Var = this.b;
                                    switch (b82) {
                                        case 0:
                                            so3Var.K = SystemClock.elapsedRealtime() + 400;
                                            so3Var.g(i5, str4);
                                            break;
                                        case 1:
                                            so3Var.f(i5, str4);
                                            break;
                                        case 2:
                                            so3Var.K = SystemClock.elapsedRealtime() + 400;
                                            so3Var.g(i5, str4);
                                            break;
                                        default:
                                            so3Var.g(i5, str4);
                                            break;
                                    }
                                }
                            }, 180L);
                            i4++;
                            b6 = b3;
                            b4 = 0;
                            c = ' ';
                        }
                        b(new ud((byte) 10), 650L);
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
                    b(new Runnable(this) { // from class: io3
                        public final /* synthetic */ so3 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b82 = b;
                            String str4 = str3;
                            int i5 = i2;
                            so3 so3Var = this.b;
                            switch (b82) {
                                case 0:
                                    so3Var.K = SystemClock.elapsedRealtime() + 400;
                                    so3Var.g(i5, str4);
                                    break;
                                case 1:
                                    so3Var.f(i5, str4);
                                    break;
                                case 2:
                                    so3Var.K = SystemClock.elapsedRealtime() + 400;
                                    so3Var.g(i5, str4);
                                    break;
                                default:
                                    so3Var.g(i5, str4);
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
            b(new jo3(this, (byte) 0), 1300L);
            return;
        }
        int i5 = 0;
        if (this.l == null) {
            i();
        }
        int i6 = this.b;
        long j3 = this.c;
        Context context = this.a;
        this.k = un3.f(context, i6, j3);
        if (this.m == null) {
            d("speech recognition unavailable");
            return;
        }
        if (this.l == null) {
            d("microphone error");
            return;
        }
        this.n = true;
        boolean L = DictationAsr.L();
        boolean Q = DictationAsr.Q();
        this.t = Q;
        if (Q) {
            if (!this.A) {
                ExecutorService executorService = DictationLid.a;
                if (DictationAsr.Q()) {
                    ym3[] k0 = DictationAsr.k0();
                    int length3 = k0.length;
                    int i7 = 0;
                    while (true) {
                        if (i7 >= length3) {
                            z = false;
                            break;
                        }
                        ym3 ym3Var = k0[i7];
                        if (DictationAsr.M(ym3Var) && DictationAsr.U(ym3Var)) {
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
            if (L && DictationAsr.O()) {
                String string = rd7.g1().getString("tinylid_lang", null);
                qg2 y0 = string != null ? DictationAsr.y0(string, this.m) : null;
                if (y0 != null) {
                    this.m = y0;
                }
            } else {
                ArrayList h = un3.h(context);
                int size = h.size();
                qg2 qg2Var = null;
                while (i5 < size) {
                    Object obj = h.get(i5);
                    i5++;
                    String language = Locale.forLanguageTag((String) obj).getLanguage();
                    if (!TextUtils.isEmpty(language) && (qg2Var = DictationAsr.y0(language, this.m)) != null) {
                        break;
                    }
                }
                if (qg2Var == null) {
                    ExecutorService executorService3 = DictationLid.a;
                    String string2 = rd7.g1().getString("tinylid_lang", null);
                    if (string2 != null) {
                        qg2Var = DictationAsr.y0(string2, this.m);
                    }
                }
                if (qg2Var != null) {
                    this.m = qg2Var;
                }
            }
            handler.postDelayed(this.J, 700L);
        } else {
            n((String) this.m.c);
        }
        StringBuilder sb4 = new StringBuilder("Dictation: tinyasr route: ");
        sb4.append(this.m);
        sb4.append(" (candidates ");
        sb4.append(this.k);
        sb4.append(", last sure ");
        ExecutorService executorService4 = DictationLid.a;
        sb4.append(rd7.g1().getString("tinylid_lang", null));
        sb4.append(")");
        xc4.b(sb4.toString());
        if (!this.t || !L || DictationAsr.R((ym3) this.m.b) || DictationAsr.M((ym3) this.m.b)) {
            j(this.m);
        } else {
            s98.q(((ym3) this.m.b).a, new StringBuilder("Dictation: tinyasr: waiting for tinylid before downloading "));
        }
    }

    public final void p() {
        qg2 h;
        en3 en3Var;
        if (this.i) {
            return;
        }
        this.h = true;
        xc4.b("Dictation: stop requested (session " + this.j + ")");
        if (this.e) {
            Handler handler = this.f;
            handler.removeCallbacksAndMessages(null);
            this.g.f(this.j, "stop");
            this.d.l(this.g.m());
            handler.postDelayed(new jo3(this, (byte) 2), 350L);
            return;
        }
        if (!this.n) {
            d(null);
            return;
        }
        final boolean z = this.w;
        final ao3 n = DictationLid.n(0.0f, this.H);
        boolean z2 = !z || (n != null && n.b < 0.8f);
        if (!this.t || !z2 || this.x || DictationLid.c == 0 || (en3Var = this.l) == null) {
            if (z) {
                k(n);
            }
            if (this.u || (h = h()) == null) {
                e();
                return;
            }
            en3 en3Var2 = this.l;
            if (en3Var2 != null) {
                en3Var2.d();
            }
            n((String) h.c);
            j(h);
            return;
        }
        this.x = true;
        final int i = this.s;
        en3Var.d();
        en3 en3Var3 = this.l;
        final byte[] b = en3Var3.b(0, en3Var3.c());
        final ko3 ko3Var = new ko3(i, this, z);
        final int i2 = this.u ? 500 : 1000;
        if (this.H != null) {
            DictationLid.a.execute(new fe3(b, new xjf() { // from class: lo3
                @Override // xjf
                public final void a(Object obj) {
                    Integer num = (Integer) obj;
                    so3 so3Var = so3.this;
                    if (so3Var.i) {
                        return;
                    }
                    if (i == so3Var.s) {
                        if (z && num.intValue() - so3Var.F < 1000) {
                            so3Var.k(n);
                            so3Var.e();
                            return;
                        }
                        int intValue = num.intValue();
                        int i3 = so3Var.F;
                        ko3 ko3Var2 = ko3Var;
                        if (intValue <= i3) {
                            ko3Var2.e(i3, 0L, so3Var.H);
                        } else {
                            DictationLid.j(i2, ko3Var2, so3Var.a(), b);
                        }
                    }
                }
            }, (byte) 21));
        } else {
            DictationLid.j(i2, ko3Var, a(), b);
        }
    }
}
