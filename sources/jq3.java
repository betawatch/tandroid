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
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class jq3 {
    public static final int[] M = {1000, 2000, 5000, 10000};
    public static final String[][] N = {new String[]{"hey guys how are you", "Hey guys, how are you?"}, new String[]{"what do you think about this new feature | I recorded it this morning on my way to the office", "!I recorded it this morning on my way to the office."}, new String[]{"~", ""}, new String[]{"I think dictation looks really nice now and the text keeps every word even when I pause for a while", "I think dictation looks really nice now, and the text keeps every word even when I pause for a while."}, new String[]{"let's test it a bit more | then ship it to everyone this week if nobody finds a problem", "!Then ship it to everyone this week if nobody finds a problem."}};
    public boolean A;
    public zo3 B;
    public String C;
    public int D;
    public int E;
    public long F;
    public float[] G;
    public final hq3 H;
    public long I;
    public final hq3 J;
    public long K;
    public long L;
    public final Context a;
    public final int b;
    public final long c;
    public final iq3 d;
    public final boolean e;
    public final Handler f = new Handler(Looper.getMainLooper());
    public final pq3 g;
    public boolean h;
    public boolean i;
    public int j;
    public ArrayList k;
    public zo3 l;
    public uo3 m;
    public boolean n;
    public xo3 o;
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

    public jq3(Context context, int i, long j, boolean z, iq3 iq3Var) {
        pq3 pq3Var = new pq3();
        this.g = pq3Var;
        this.k = new ArrayList();
        this.q = new HashMap();
        this.r = "";
        this.H = new hq3(this, (byte) 0);
        this.J = new hq3(this, (byte) 1);
        this.a = context.getApplicationContext();
        this.b = i;
        this.c = j;
        this.e = z;
        this.d = iq3Var;
        pq3Var.g = new hc3((byte) 23);
    }

    public final String a() {
        if (!this.u) {
            String[] P = DictationAsr.P();
            if (P.length == 0) {
                return null;
            }
            return TextUtils.join(",", P);
        }
        String[] strArr = DictationLid.d;
        uo3 uo3Var = this.m;
        so3[] so3VarArr = DictationAsr.a;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        ArrayList arrayList = (ArrayList) uo3Var.d;
        if (arrayList != null) {
            linkedHashSet.addAll(arrayList);
        }
        if (strArr != null) {
            for (String str : strArr) {
                if (!linkedHashSet.contains(str) && DictationAsr.U(str, uo3Var, false, false) != null) {
                    linkedHashSet.add(str);
                }
            }
        }
        return TextUtils.join(",", linkedHashSet);
    }

    public final void b(Runnable runnable, long j) {
        this.L += j;
        this.f.postAtTime(new aj3(this, runnable, (byte) 20), SystemClock.uptimeMillis() + this.L);
    }

    public final void c() {
        this.i = true;
        this.f.removeCallbacksAndMessages(null);
        xo3 xo3Var = this.o;
        if (xo3Var != null) {
            xo3Var.p = true;
        }
        zo3 zo3Var = this.l;
        if (zo3Var != null) {
            zo3Var.d();
            this.l = null;
        }
    }

    public final void d(String str) {
        if (this.i) {
            return;
        }
        this.i = true;
        this.f.removeCallbacksAndMessages(null);
        xo3 xo3Var = this.o;
        if (xo3Var != null) {
            xo3Var.p = true;
        }
        zo3 zo3Var = this.l;
        if (zo3Var != null) {
            zo3Var.d();
            this.l = null;
        }
        String m = this.n ? this.r : this.g.m();
        StringBuilder p = er8.p("Dictation: finish error=", str, " sessions=");
        p.append(this.j);
        p.append(" chars=");
        p.append(m.length());
        if4.b(p.toString());
        this.d.a(m, str);
    }

    public final void e() {
        xo3 xo3Var = this.o;
        if (xo3Var != null) {
            xo3Var.s = new bq3(this, (byte) 1);
            xo3Var.o = true;
            return;
        }
        zo3 zo3Var = this.l;
        if (zo3Var != null) {
            zo3Var.d();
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
        pq3 pq3Var = this.g;
        boolean g = pq3Var.g(i);
        StringBuilder m = to9.m(i, "Dictation: session ", " final ");
        m.append(pq3.b(str));
        to9.s(g ? "" : " (stale)", m);
        if (g) {
            if (pq3Var.g(i)) {
                String m2 = pq3Var.m();
                String trim = str.trim();
                if (!trim.isEmpty()) {
                    ArrayList n = pq3.n(trim);
                    ArrayList n2 = pq3.n(pq3Var.b);
                    if (n2.isEmpty() || !pq3.l(n, n2, Math.min(3, n2.size()))) {
                        pq3Var.a(trim, pq3Var.d);
                    } else {
                        pq3Var.b = "";
                        pq3Var.c = trim;
                    }
                }
                pq3Var.c("final");
                z = !m2.equals(pq3Var.m());
            } else {
                StringBuilder m3 = to9.m(i, "session ", " STALE final ignored (current ");
                m3.append(pq3Var.e);
                m3.append(", open ");
                m3.append(pq3Var.f);
                m3.append("): ");
                m3.append(pq3.b(str));
                pq3Var.i(m3.toString());
                z = false;
            }
            if (z) {
                this.d.f(pq3Var.m());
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
        pq3 pq3Var = this.g;
        boolean z = false;
        if (pq3Var.g(i)) {
            String m = pq3Var.m();
            String trim = str.trim();
            if (!str.isEmpty() && Character.isWhitespace(str.charAt(0))) {
                z = true;
            }
            pq3Var.a(trim, z);
            z = !m.equals(pq3Var.m());
        } else {
            StringBuilder m2 = to9.m(i, "session ", " STALE partial ignored (current ");
            m2.append(pq3Var.e);
            m2.append(", open ");
            m2.append(pq3Var.f);
            m2.append("): ");
            m2.append(pq3.b(str));
            pq3Var.i(m2.toString());
        }
        if (!z || this.h) {
            return;
        }
        this.d.f(pq3Var.m());
    }

    public final uo3 h() {
        so3 V;
        ArrayList f = op3.f(this.a);
        int size = f.size();
        byte b = 0;
        int i = 0;
        while (i < size) {
            Object obj = f.get(i);
            i++;
            String language = Locale.forLanguageTag((String) obj).getLanguage();
            if (!TextUtils.isEmpty(language) && (V = DictationAsr.V(language)) != null) {
                return new uo3(V, language, this.k, b);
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
        zo3 zo3Var = this.B;
        if (zo3Var != null) {
            this.l = zo3Var;
            zo3Var.g = new eq3(this, (byte) 0);
            this.m = DictationAsr.h0(op3.d(this.a, this.b, this.c));
            return;
        }
        uo3 h0 = DictationAsr.h0(op3.d(this.a, this.b, this.c));
        this.m = h0;
        if (h0 != null) {
            zo3 zo3Var2 = new zo3();
            this.l = zo3Var2;
            eq3 eq3Var = new eq3(this, (byte) 1);
            try {
                AudioRecord audioRecord2 = new AudioRecord(6, ud1.AUDIO_CONTENT_SAMPLING_RATE, 16, 2, Math.max(AudioRecord.getMinBufferSize(ud1.AUDIO_CONTENT_SAMPLING_RATE, 16, 2), 12800));
                zo3Var2.e = audioRecord2;
                state = audioRecord2.getState();
                audioRecord = zo3Var2.e;
            } catch (Exception e) {
                if4.e("Dictation: audio capture", e);
                AudioRecord audioRecord3 = zo3Var2.e;
                if (audioRecord3 != null) {
                    audioRecord3.release();
                }
                zo3Var2.e = null;
            }
            if (state != 1) {
                audioRecord.release();
                zo3Var2.e = null;
                if4.b("Dictation: own audio capture unavailable");
                this.l = null;
                return;
            }
            audioRecord.startRecording();
            Thread thread = new Thread(new aj3(zo3Var2, eq3Var, (byte) 15), "DictationAudio");
            zo3Var2.f = thread;
            thread.start();
        }
    }

    public final void j(uo3 uo3Var) {
        k(uo3Var, this.A);
    }

    public final void k(final uo3 uo3Var, boolean z) {
        this.u = true;
        final int i = this.s + 1;
        this.s = i;
        this.m = uo3Var;
        final String str = ((so3) uo3Var.b).a + ":" + ((String) uo3Var.c);
        DictationAsr.x0((so3) uo3Var.b, z, new to3() { // from class: zp3
            @Override // to3
            public final void a(boolean z2) {
                String str2;
                wo3 wo3Var;
                wo3 wo3Var2;
                jq3 jq3Var = jq3.this;
                int i2 = i;
                String str3 = str;
                uo3 uo3Var2 = uo3Var;
                if (jq3Var.i || i2 != jq3Var.s) {
                    return;
                }
                if (!z2) {
                    jq3Var.d("speech model download failed");
                    return;
                }
                byte b = 1;
                if (jq3Var.o != null) {
                    if (!DictationAsr.D() && (str2 = jq3Var.p) != null && (wo3Var = jq3Var.o.h) != null && ((wo3Var2 = (wo3) jq3Var.q.get(str2)) == null || wo3Var.c >= wo3Var2.c)) {
                        jq3Var.q.put(jq3Var.p, wo3Var);
                    }
                    jq3Var.o.p = true;
                }
                wo3 wo3Var3 = !DictationAsr.D() ? (wo3) jq3Var.q.get(str3) : null;
                jq3Var.p = str3;
                jq3Var.o = new xo3(jq3Var.l, uo3Var2, wo3Var3, new qf(jq3Var, i2, uo3Var2, (byte) 4));
                if (wo3Var3 != null) {
                    StringBuilder p = er8.p("Dictation: tinyasr: restored ", str3, " (");
                    p.append(wo3Var3.a.length());
                    p.append(" chars) from ");
                    p.append(wo3Var3.c / 32);
                    p.append(" ms");
                    if4.b(p.toString());
                }
                xo3 xo3Var = jq3Var.o;
                int i3 = wo3Var3 != null ? wo3Var3.c : 0;
                xo3Var.getClass();
                new Thread(new kn3(xo3Var, i3, b), "DictationAsr").start();
                if (jq3Var.h) {
                    jq3Var.e();
                }
            }
        });
    }

    public final void l(String str) {
        so3 V;
        if (this.i || !this.n || this.l == null || (V = DictationAsr.V(str)) == null) {
            return;
        }
        this.t = false;
        this.f.removeCallbacks(this.H);
        m(str);
        k(new uo3((Object) V, (Object) str, (Object) this.k, (byte) 0), true);
    }

    public final void m(String str) {
        if (str == null || op3.g(str, this.C)) {
            return;
        }
        this.C = str;
        this.d.i(str);
    }

    public final void n() {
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
        to9.s(str, sb);
        final byte b4 = 0;
        Handler handler = this.f;
        final byte b5 = 1;
        if (z2) {
            this.K = SystemClock.elapsedRealtime();
            long j2 = 0;
            this.L = 0L;
            handler.post(this.J);
            b(new uc((byte) 10), 500L);
            int i = 0;
            while (i < 5) {
                final int i2 = i + 1;
                String[] strArr = N[i];
                String str2 = strArr[b4];
                final String str3 = strArr[b5];
                b(new Runnable(this) { // from class: fq3
                    public final /* synthetic */ jq3 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b6 = b4;
                        boolean z3 = true;
                        int i3 = i2;
                        jq3 jq3Var = this.b;
                        switch (b6) {
                            case 0:
                                jq3Var.j = i3;
                                pq3 pq3Var = jq3Var.g;
                                if (pq3Var.f) {
                                    pq3Var.c("superseded");
                                }
                                pq3Var.e = i3;
                                pq3Var.f = true;
                                pq3Var.b = "";
                                pq3Var.c = "";
                                pq3Var.d = false;
                                pq3Var.i("session " + i3 + " begin");
                                if4.b("Dictation: session " + i3 + " start (simulated)");
                                break;
                            default:
                                pq3 pq3Var2 = jq3Var.g;
                                if (!jq3Var.i) {
                                    if (!pq3Var2.g(i3) && i3 != jq3Var.j) {
                                        z3 = false;
                                    }
                                    to9.s(z3 ? "" : " (stale, ignored)", to9.m(i3, "Dictation: session ", " no match"));
                                    if (z3) {
                                        pq3Var2.f(i3, "no match");
                                        jq3Var.d.f(pq3Var2.m());
                                        if (jq3Var.h) {
                                            jq3Var.d(null);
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
                    b(new bq3(this, (byte) 3), 60L);
                }
                if (str2.equals("~")) {
                    b(new Runnable(this) { // from class: fq3
                        public final /* synthetic */ jq3 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b62 = b5;
                            boolean z3 = true;
                            int i3 = i2;
                            jq3 jq3Var = this.b;
                            switch (b62) {
                                case 0:
                                    jq3Var.j = i3;
                                    pq3 pq3Var = jq3Var.g;
                                    if (pq3Var.f) {
                                        pq3Var.c("superseded");
                                    }
                                    pq3Var.e = i3;
                                    pq3Var.f = true;
                                    pq3Var.b = "";
                                    pq3Var.c = "";
                                    pq3Var.d = false;
                                    pq3Var.i("session " + i3 + " begin");
                                    if4.b("Dictation: session " + i3 + " start (simulated)");
                                    break;
                                default:
                                    pq3 pq3Var2 = jq3Var.g;
                                    if (!jq3Var.i) {
                                        if (!pq3Var2.g(i3) && i3 != jq3Var.j) {
                                            z3 = false;
                                        }
                                        to9.s(z3 ? "" : " (stale, ignored)", to9.m(i3, "Dictation: session ", " no match"));
                                        if (z3) {
                                            pq3Var2.f(i3, "no match");
                                            jq3Var.d.f(pq3Var2.m());
                                            if (jq3Var.h) {
                                                jq3Var.d(null);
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
                                b(new Runnable(this) { // from class: aq3
                                    public final /* synthetic */ jq3 b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b8 = b7;
                                        String str4 = sb3;
                                        int i5 = i2;
                                        jq3 jq3Var = this.b;
                                        switch (b8) {
                                            case 0:
                                                jq3Var.I = SystemClock.elapsedRealtime() + 400;
                                                jq3Var.g(i5, str4);
                                                break;
                                            case 1:
                                                jq3Var.f(i5, str4);
                                                break;
                                            case 2:
                                                jq3Var.I = SystemClock.elapsedRealtime() + 400;
                                                jq3Var.g(i5, str4);
                                                break;
                                            default:
                                                jq3Var.g(i5, str4);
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
                            b(new Runnable(this) { // from class: aq3
                                public final /* synthetic */ jq3 b;

                                {
                                    this.b = this;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b82 = b8;
                                    String str4 = concat;
                                    int i5 = i2;
                                    jq3 jq3Var = this.b;
                                    switch (b82) {
                                        case 0:
                                            jq3Var.I = SystemClock.elapsedRealtime() + 400;
                                            jq3Var.g(i5, str4);
                                            break;
                                        case 1:
                                            jq3Var.f(i5, str4);
                                            break;
                                        case 2:
                                            jq3Var.I = SystemClock.elapsedRealtime() + 400;
                                            jq3Var.g(i5, str4);
                                            break;
                                        default:
                                            jq3Var.g(i5, str4);
                                            break;
                                    }
                                }
                            }, length2);
                            b3 = 3;
                            b(new Runnable(this) { // from class: aq3
                                public final /* synthetic */ jq3 b;

                                {
                                    this.b = this;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b82 = b3;
                                    String str4 = sb3;
                                    int i5 = i2;
                                    jq3 jq3Var = this.b;
                                    switch (b82) {
                                        case 0:
                                            jq3Var.I = SystemClock.elapsedRealtime() + 400;
                                            jq3Var.g(i5, str4);
                                            break;
                                        case 1:
                                            jq3Var.f(i5, str4);
                                            break;
                                        case 2:
                                            jq3Var.I = SystemClock.elapsedRealtime() + 400;
                                            jq3Var.g(i5, str4);
                                            break;
                                        default:
                                            jq3Var.g(i5, str4);
                                            break;
                                    }
                                }
                            }, 180L);
                            i4++;
                            b6 = b3;
                            b4 = 0;
                            c = ' ';
                        }
                        b(new uc((byte) 10), 650L);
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
                    b(new Runnable(this) { // from class: aq3
                        public final /* synthetic */ jq3 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b82 = b;
                            String str4 = str3;
                            int i5 = i2;
                            jq3 jq3Var = this.b;
                            switch (b82) {
                                case 0:
                                    jq3Var.I = SystemClock.elapsedRealtime() + 400;
                                    jq3Var.g(i5, str4);
                                    break;
                                case 1:
                                    jq3Var.f(i5, str4);
                                    break;
                                case 2:
                                    jq3Var.I = SystemClock.elapsedRealtime() + 400;
                                    jq3Var.g(i5, str4);
                                    break;
                                default:
                                    jq3Var.g(i5, str4);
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
            b(new bq3(this, (byte) 0), 1300L);
            return;
        }
        if (this.l == null) {
            i();
        }
        int i5 = this.b;
        long j3 = this.c;
        Context context = this.a;
        this.k = op3.d(context, i5, j3);
        if (this.m == null) {
            d("speech recognition unavailable");
            return;
        }
        if (this.l == null) {
            d("microphone error");
            return;
        }
        this.n = true;
        boolean A = DictationAsr.A();
        this.t = A;
        if (A) {
            if (!this.A) {
                ExecutorService executorService = DictationLid.a;
                if (DictationAsr.A()) {
                    so3[] W = DictationAsr.W();
                    int length3 = W.length;
                    int i6 = 0;
                    while (true) {
                        if (i6 >= length3) {
                            z = false;
                            break;
                        }
                        so3 so3Var = W[i6];
                        if (DictationAsr.B(so3Var) && DictationAsr.I(so3Var)) {
                            z = true;
                            break;
                        }
                        i6++;
                    }
                    DictationLid.a(context, z, true);
                }
            } else if (context == null) {
                ExecutorService executorService2 = DictationLid.a;
            } else {
                DictationLid.a(context, true, true);
            }
            if (DictationAsr.D()) {
                String string = qh7.e1().getString("tinylid_lang", null);
                uo3 j0 = string != null ? DictationAsr.j0(string, this.m) : null;
                if (j0 != null) {
                    this.m = j0;
                }
            } else {
                ArrayList f = op3.f(context);
                int size = f.size();
                uo3 uo3Var = null;
                int i7 = 0;
                while (i7 < size) {
                    Object obj = f.get(i7);
                    i7++;
                    String language = Locale.forLanguageTag((String) obj).getLanguage();
                    if (!TextUtils.isEmpty(language) && (uo3Var = DictationAsr.j0(language, this.m)) != null) {
                        break;
                    }
                }
                if (uo3Var == null) {
                    ExecutorService executorService3 = DictationLid.a;
                    String string2 = qh7.e1().getString("tinylid_lang", null);
                    if (string2 != null) {
                        uo3Var = DictationAsr.j0(string2, this.m);
                    }
                }
                if (uo3Var == null) {
                    uo3Var = new uo3(r1.b, (Object) this.m.t(), this.m.d, (byte) 0);
                }
                this.m = uo3Var;
            }
            handler.postDelayed(this.H, 700L);
        } else {
            m(this.m.t());
        }
        StringBuilder sb4 = new StringBuilder("Dictation: tinyasr route: ");
        sb4.append(this.m);
        sb4.append(" (candidates ");
        sb4.append(this.k);
        sb4.append(", last sure ");
        ExecutorService executorService4 = DictationLid.a;
        sb4.append(qh7.e1().getString("tinylid_lang", null));
        sb4.append(")");
        if4.b(sb4.toString());
        if (!this.t || DictationAsr.F((so3) this.m.b) || DictationAsr.B((so3) this.m.b)) {
            j(this.m);
        } else {
            to9.s(((so3) this.m.b).a, new StringBuilder("Dictation: tinyasr: waiting for tinylid before downloading "));
        }
    }

    public final void o() {
        uo3 h;
        zo3 zo3Var;
        if (this.i) {
            return;
        }
        this.h = true;
        if4.b("Dictation: stop requested (session " + this.j + ")");
        if (this.e) {
            Handler handler = this.f;
            handler.removeCallbacksAndMessages(null);
            this.g.f(this.j, "stop");
            this.d.f(this.g.m());
            handler.postDelayed(new bq3(this, (byte) 2), 350L);
            return;
        }
        if (!this.n) {
            d(null);
            return;
        }
        if (!this.t || this.w || this.x || DictationLid.c == 0 || (zo3Var = this.l) == null) {
            if (this.u || (h = h()) == null) {
                e();
                return;
            }
            zo3 zo3Var2 = this.l;
            if (zo3Var2 != null) {
                zo3Var2.d();
            }
            m(h.t());
            j(h);
            return;
        }
        this.x = true;
        final int i = this.s;
        zo3Var.d();
        zo3 zo3Var3 = this.l;
        final byte[] b = zo3Var3.b(0, zo3Var3.c());
        final kh khVar = new kh((Object) this, i, (byte) 7);
        final int i2 = this.u ? 500 : 1000;
        if (this.G != null) {
            DictationLid.a.execute(new aj3(b, new mkc() { // from class: cq3
                @Override // mkc
                public final void a(Object obj) {
                    Integer num = (Integer) obj;
                    jq3 jq3Var = jq3.this;
                    if (jq3Var.i) {
                        return;
                    }
                    if (i == jq3Var.s) {
                        int intValue = num.intValue();
                        int i3 = jq3Var.E;
                        kh khVar2 = khVar;
                        if (intValue <= i3) {
                            khVar2.a(jq3Var.G, 0L, i3);
                        } else {
                            DictationLid.i(i2, khVar2, jq3Var.a(), b);
                        }
                    }
                }
            }, (byte) 19));
        } else {
            DictationLid.i(i2, khVar, a(), b);
        }
    }
}
