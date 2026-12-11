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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class lq3 {
    public static final int[] M = {1000, 2000, 5000, 10000};
    public static final String[][] N = {new String[]{"hey guys how are you", "Hey guys, how are you?"}, new String[]{"what do you think about this new feature | I recorded it this morning on my way to the office", "!I recorded it this morning on my way to the office."}, new String[]{"~", ""}, new String[]{"I think dictation looks really nice now and the text keeps every word even when I pause for a while", "I think dictation looks really nice now, and the text keeps every word even when I pause for a while."}, new String[]{"let's test it a bit more | then ship it to everyone this week if nobody finds a problem", "!Then ship it to everyone this week if nobody finds a problem."}};
    public boolean A;
    public bp3 B;
    public String C;
    public int D;
    public int E;
    public long F;
    public float[] G;
    public final jq3 H;
    public long I;
    public final jq3 J;
    public long K;
    public long L;
    public final Context a;
    public final int b;
    public final long c;
    public final kq3 d;
    public final boolean e;
    public final Handler f = new Handler(Looper.getMainLooper());
    public final rq3 g;
    public boolean h;
    public boolean i;
    public int j;
    public ArrayList k;
    public bp3 l;
    public wo3 m;
    public boolean n;
    public zo3 o;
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

    public lq3(Context context, int i, long j, boolean z, kq3 kq3Var) {
        rq3 rq3Var = new rq3();
        this.g = rq3Var;
        this.k = new ArrayList();
        this.q = new HashMap();
        this.r = "";
        this.H = new jq3(this, (byte) 0);
        this.J = new jq3(this, (byte) 1);
        this.a = context.getApplicationContext();
        this.b = i;
        this.c = j;
        this.e = z;
        this.d = kq3Var;
        rq3Var.g = new kc3((byte) 23);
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
        wo3 wo3Var = this.m;
        uo3[] uo3VarArr = DictationAsr.a;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        ArrayList arrayList = (ArrayList) wo3Var.d;
        if (arrayList != null) {
            linkedHashSet.addAll(arrayList);
        }
        if (strArr != null) {
            for (String str : strArr) {
                if (!linkedHashSet.contains(str) && DictationAsr.U(str, wo3Var, false, false) != null) {
                    linkedHashSet.add(str);
                }
            }
        }
        return TextUtils.join(",", linkedHashSet);
    }

    public final void b(Runnable runnable, long j) {
        this.L += j;
        this.f.postAtTime(new fg3(this, runnable, (byte) 21), SystemClock.uptimeMillis() + this.L);
    }

    public final void c() {
        this.i = true;
        this.f.removeCallbacksAndMessages(null);
        zo3 zo3Var = this.o;
        if (zo3Var != null) {
            zo3Var.p = true;
        }
        bp3 bp3Var = this.l;
        if (bp3Var != null) {
            bp3Var.d();
            this.l = null;
        }
    }

    public final void d(String str) {
        if (this.i) {
            return;
        }
        this.i = true;
        this.f.removeCallbacksAndMessages(null);
        zo3 zo3Var = this.o;
        if (zo3Var != null) {
            zo3Var.p = true;
        }
        bp3 bp3Var = this.l;
        if (bp3Var != null) {
            bp3Var.d();
            this.l = null;
        }
        String m = this.n ? this.r : this.g.m();
        StringBuilder p = zr8.p("Dictation: finish error=", str, " sessions=");
        p.append(this.j);
        p.append(" chars=");
        p.append(m.length());
        lf4.b(p.toString());
        this.d.a(m, str);
    }

    public final void e() {
        zo3 zo3Var = this.o;
        if (zo3Var != null) {
            zo3Var.s = new dq3(this, (byte) 1);
            zo3Var.o = true;
            return;
        }
        bp3 bp3Var = this.l;
        if (bp3Var != null) {
            bp3Var.d();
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
        rq3 rq3Var = this.g;
        boolean g = rq3Var.g(i);
        StringBuilder m = gp9.m(i, "Dictation: session ", " final ");
        m.append(rq3.b(str));
        gp9.s(g ? "" : " (stale)", m);
        if (g) {
            if (rq3Var.g(i)) {
                String m2 = rq3Var.m();
                String trim = str.trim();
                if (!trim.isEmpty()) {
                    ArrayList n = rq3.n(trim);
                    ArrayList n2 = rq3.n(rq3Var.b);
                    if (n2.isEmpty() || !rq3.l(n, n2, Math.min(3, n2.size()))) {
                        rq3Var.a(trim, rq3Var.d);
                    } else {
                        rq3Var.b = "";
                        rq3Var.c = trim;
                    }
                }
                rq3Var.c("final");
                z = !m2.equals(rq3Var.m());
            } else {
                StringBuilder m3 = gp9.m(i, "session ", " STALE final ignored (current ");
                m3.append(rq3Var.e);
                m3.append(", open ");
                m3.append(rq3Var.f);
                m3.append("): ");
                m3.append(rq3.b(str));
                rq3Var.i(m3.toString());
                z = false;
            }
            if (z) {
                this.d.g(rq3Var.m());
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
        rq3 rq3Var = this.g;
        boolean z = false;
        if (rq3Var.g(i)) {
            String m = rq3Var.m();
            String trim = str.trim();
            if (!str.isEmpty() && Character.isWhitespace(str.charAt(0))) {
                z = true;
            }
            rq3Var.a(trim, z);
            z = !m.equals(rq3Var.m());
        } else {
            StringBuilder m2 = gp9.m(i, "session ", " STALE partial ignored (current ");
            m2.append(rq3Var.e);
            m2.append(", open ");
            m2.append(rq3Var.f);
            m2.append("): ");
            m2.append(rq3.b(str));
            rq3Var.i(m2.toString());
        }
        if (!z || this.h) {
            return;
        }
        this.d.g(rq3Var.m());
    }

    public final wo3 h() {
        uo3 V;
        ArrayList f = qp3.f(this.a);
        int size = f.size();
        byte b = 0;
        int i = 0;
        while (i < size) {
            Object obj = f.get(i);
            i++;
            String language = Locale.forLanguageTag((String) obj).getLanguage();
            if (!TextUtils.isEmpty(language) && (V = DictationAsr.V(language)) != null) {
                return new wo3(V, language, this.k, b);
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
        bp3 bp3Var = this.B;
        if (bp3Var != null) {
            this.l = bp3Var;
            bp3Var.g = new gq3(this, (byte) 0);
            this.m = DictationAsr.h0(qp3.d(this.a, this.b, this.c));
            return;
        }
        wo3 h0 = DictationAsr.h0(qp3.d(this.a, this.b, this.c));
        this.m = h0;
        if (h0 != null) {
            bp3 bp3Var2 = new bp3();
            this.l = bp3Var2;
            gq3 gq3Var = new gq3(this, (byte) 1);
            byte b = 16;
            try {
                AudioRecord audioRecord2 = new AudioRecord(6, zd1.AUDIO_CONTENT_SAMPLING_RATE, 16, 2, Math.max(AudioRecord.getMinBufferSize(zd1.AUDIO_CONTENT_SAMPLING_RATE, 16, 2), 12800));
                bp3Var2.e = audioRecord2;
                state = audioRecord2.getState();
                audioRecord = bp3Var2.e;
            } catch (Exception e) {
                lf4.e("Dictation: audio capture", e);
                AudioRecord audioRecord3 = bp3Var2.e;
                if (audioRecord3 != null) {
                    audioRecord3.release();
                }
                bp3Var2.e = null;
            }
            if (state != 1) {
                audioRecord.release();
                bp3Var2.e = null;
                lf4.b("Dictation: own audio capture unavailable");
                this.l = null;
                return;
            }
            audioRecord.startRecording();
            Thread thread = new Thread(new fg3(bp3Var2, gq3Var, b), "DictationAudio");
            bp3Var2.f = thread;
            thread.start();
        }
    }

    public final void j(wo3 wo3Var) {
        k(wo3Var, this.A);
    }

    public final void k(final wo3 wo3Var, boolean z) {
        this.u = true;
        final int i = this.s + 1;
        this.s = i;
        this.m = wo3Var;
        final String str = ((uo3) wo3Var.b).a + ":" + ((String) wo3Var.c);
        DictationAsr.x0((uo3) wo3Var.b, z, new vo3() { // from class: bq3
            @Override // vo3
            public final void a(boolean z2) {
                String str2;
                yo3 yo3Var;
                yo3 yo3Var2;
                lq3 lq3Var = lq3.this;
                int i2 = i;
                String str3 = str;
                wo3 wo3Var2 = wo3Var;
                if (lq3Var.i || i2 != lq3Var.s) {
                    return;
                }
                if (!z2) {
                    lq3Var.d("speech model download failed");
                    return;
                }
                if (lq3Var.o != null) {
                    if (!DictationAsr.D() && (str2 = lq3Var.p) != null && (yo3Var = lq3Var.o.h) != null && ((yo3Var2 = (yo3) lq3Var.q.get(str2)) == null || yo3Var.c >= yo3Var2.c)) {
                        lq3Var.q.put(lq3Var.p, yo3Var);
                    }
                    lq3Var.o.p = true;
                }
                yo3 yo3Var3 = !DictationAsr.D() ? (yo3) lq3Var.q.get(str3) : null;
                lq3Var.p = str3;
                lq3Var.o = new zo3(lq3Var.l, wo3Var2, yo3Var3, new vf(lq3Var, i2, wo3Var2, (byte) 4));
                if (yo3Var3 != null) {
                    StringBuilder p = zr8.p("Dictation: tinyasr: restored ", str3, " (");
                    p.append(yo3Var3.a.length());
                    p.append(" chars) from ");
                    p.append(yo3Var3.c / 32);
                    p.append(" ms");
                    lf4.b(p.toString());
                }
                zo3 zo3Var = lq3Var.o;
                int i3 = yo3Var3 != null ? yo3Var3.c : 0;
                zo3Var.getClass();
                new Thread(new t23((Object) zo3Var, i3, (byte) 2), "DictationAsr").start();
                if (lq3Var.h) {
                    lq3Var.e();
                }
            }
        });
    }

    public final void l(String str) {
        uo3 V;
        if (this.i || !this.n || this.l == null || (V = DictationAsr.V(str)) == null) {
            return;
        }
        this.t = false;
        this.f.removeCallbacks(this.H);
        m(str);
        k(new wo3((Object) V, (Object) str, (Object) this.k, (byte) 0), true);
    }

    public final void m(String str) {
        if (str == null || qp3.g(str, this.C)) {
            return;
        }
        this.C = str;
        this.d.k(str);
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
        gp9.s(str, sb);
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
                b(new Runnable(this) { // from class: hq3
                    public final /* synthetic */ lq3 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b6 = b4;
                        boolean z3 = true;
                        int i3 = i2;
                        lq3 lq3Var = this.b;
                        switch (b6) {
                            case 0:
                                lq3Var.j = i3;
                                rq3 rq3Var = lq3Var.g;
                                if (rq3Var.f) {
                                    rq3Var.c("superseded");
                                }
                                rq3Var.e = i3;
                                rq3Var.f = true;
                                rq3Var.b = "";
                                rq3Var.c = "";
                                rq3Var.d = false;
                                rq3Var.i("session " + i3 + " begin");
                                lf4.b("Dictation: session " + i3 + " start (simulated)");
                                break;
                            default:
                                rq3 rq3Var2 = lq3Var.g;
                                if (!lq3Var.i) {
                                    if (!rq3Var2.g(i3) && i3 != lq3Var.j) {
                                        z3 = false;
                                    }
                                    gp9.s(z3 ? "" : " (stale, ignored)", gp9.m(i3, "Dictation: session ", " no match"));
                                    if (z3) {
                                        rq3Var2.f(i3, "no match");
                                        lq3Var.d.g(rq3Var2.m());
                                        if (lq3Var.h) {
                                            lq3Var.d(null);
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
                    b(new dq3(this, (byte) 3), 60L);
                }
                if (str2.equals("~")) {
                    b(new Runnable(this) { // from class: hq3
                        public final /* synthetic */ lq3 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b62 = b5;
                            boolean z3 = true;
                            int i3 = i2;
                            lq3 lq3Var = this.b;
                            switch (b62) {
                                case 0:
                                    lq3Var.j = i3;
                                    rq3 rq3Var = lq3Var.g;
                                    if (rq3Var.f) {
                                        rq3Var.c("superseded");
                                    }
                                    rq3Var.e = i3;
                                    rq3Var.f = true;
                                    rq3Var.b = "";
                                    rq3Var.c = "";
                                    rq3Var.d = false;
                                    rq3Var.i("session " + i3 + " begin");
                                    lf4.b("Dictation: session " + i3 + " start (simulated)");
                                    break;
                                default:
                                    rq3 rq3Var2 = lq3Var.g;
                                    if (!lq3Var.i) {
                                        if (!rq3Var2.g(i3) && i3 != lq3Var.j) {
                                            z3 = false;
                                        }
                                        gp9.s(z3 ? "" : " (stale, ignored)", gp9.m(i3, "Dictation: session ", " no match"));
                                        if (z3) {
                                            rq3Var2.f(i3, "no match");
                                            lq3Var.d.g(rq3Var2.m());
                                            if (lq3Var.h) {
                                                lq3Var.d(null);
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
                                b(new Runnable(this) { // from class: cq3
                                    public final /* synthetic */ lq3 b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b8 = b7;
                                        String str4 = sb3;
                                        int i5 = i2;
                                        lq3 lq3Var = this.b;
                                        switch (b8) {
                                            case 0:
                                                lq3Var.I = SystemClock.elapsedRealtime() + 400;
                                                lq3Var.g(i5, str4);
                                                break;
                                            case 1:
                                                lq3Var.f(i5, str4);
                                                break;
                                            case 2:
                                                lq3Var.I = SystemClock.elapsedRealtime() + 400;
                                                lq3Var.g(i5, str4);
                                                break;
                                            default:
                                                lq3Var.g(i5, str4);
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
                            b(new Runnable(this) { // from class: cq3
                                public final /* synthetic */ lq3 b;

                                {
                                    this.b = this;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b82 = b8;
                                    String str4 = concat;
                                    int i5 = i2;
                                    lq3 lq3Var = this.b;
                                    switch (b82) {
                                        case 0:
                                            lq3Var.I = SystemClock.elapsedRealtime() + 400;
                                            lq3Var.g(i5, str4);
                                            break;
                                        case 1:
                                            lq3Var.f(i5, str4);
                                            break;
                                        case 2:
                                            lq3Var.I = SystemClock.elapsedRealtime() + 400;
                                            lq3Var.g(i5, str4);
                                            break;
                                        default:
                                            lq3Var.g(i5, str4);
                                            break;
                                    }
                                }
                            }, length2);
                            b3 = 3;
                            b(new Runnable(this) { // from class: cq3
                                public final /* synthetic */ lq3 b;

                                {
                                    this.b = this;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b82 = b3;
                                    String str4 = sb3;
                                    int i5 = i2;
                                    lq3 lq3Var = this.b;
                                    switch (b82) {
                                        case 0:
                                            lq3Var.I = SystemClock.elapsedRealtime() + 400;
                                            lq3Var.g(i5, str4);
                                            break;
                                        case 1:
                                            lq3Var.f(i5, str4);
                                            break;
                                        case 2:
                                            lq3Var.I = SystemClock.elapsedRealtime() + 400;
                                            lq3Var.g(i5, str4);
                                            break;
                                        default:
                                            lq3Var.g(i5, str4);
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
                    b(new Runnable(this) { // from class: cq3
                        public final /* synthetic */ lq3 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b82 = b;
                            String str4 = str3;
                            int i5 = i2;
                            lq3 lq3Var = this.b;
                            switch (b82) {
                                case 0:
                                    lq3Var.I = SystemClock.elapsedRealtime() + 400;
                                    lq3Var.g(i5, str4);
                                    break;
                                case 1:
                                    lq3Var.f(i5, str4);
                                    break;
                                case 2:
                                    lq3Var.I = SystemClock.elapsedRealtime() + 400;
                                    lq3Var.g(i5, str4);
                                    break;
                                default:
                                    lq3Var.g(i5, str4);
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
            b(new dq3(this, (byte) 0), 1300L);
            return;
        }
        if (this.l == null) {
            i();
        }
        int i5 = this.b;
        long j3 = this.c;
        Context context = this.a;
        this.k = qp3.d(context, i5, j3);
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
                    uo3[] W = DictationAsr.W();
                    int length3 = W.length;
                    int i6 = 0;
                    while (true) {
                        if (i6 >= length3) {
                            z = false;
                            break;
                        }
                        uo3 uo3Var = W[i6];
                        if (DictationAsr.B(uo3Var) && DictationAsr.I(uo3Var)) {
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
                String string = li7.e1().getString("tinylid_lang", null);
                wo3 j0 = string != null ? DictationAsr.j0(string, this.m) : null;
                if (j0 != null) {
                    this.m = j0;
                }
            } else {
                ArrayList f = qp3.f(context);
                int size = f.size();
                wo3 wo3Var = null;
                int i7 = 0;
                while (i7 < size) {
                    Object obj = f.get(i7);
                    i7++;
                    String language = Locale.forLanguageTag((String) obj).getLanguage();
                    if (!TextUtils.isEmpty(language) && (wo3Var = DictationAsr.j0(language, this.m)) != null) {
                        break;
                    }
                }
                if (wo3Var == null) {
                    ExecutorService executorService3 = DictationLid.a;
                    String string2 = li7.e1().getString("tinylid_lang", null);
                    if (string2 != null) {
                        wo3Var = DictationAsr.j0(string2, this.m);
                    }
                }
                if (wo3Var == null) {
                    wo3Var = new wo3(r1.b, (Object) this.m.t(), this.m.d, (byte) 0);
                }
                this.m = wo3Var;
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
        sb4.append(li7.e1().getString("tinylid_lang", null));
        sb4.append(")");
        lf4.b(sb4.toString());
        if (!this.t || DictationAsr.F((uo3) this.m.b) || DictationAsr.B((uo3) this.m.b)) {
            j(this.m);
        } else {
            gp9.s(((uo3) this.m.b).a, new StringBuilder("Dictation: tinyasr: waiting for tinylid before downloading "));
        }
    }

    public final void o() {
        wo3 h;
        bp3 bp3Var;
        if (this.i) {
            return;
        }
        this.h = true;
        lf4.b("Dictation: stop requested (session " + this.j + ")");
        if (this.e) {
            Handler handler = this.f;
            handler.removeCallbacksAndMessages(null);
            this.g.f(this.j, "stop");
            this.d.g(this.g.m());
            handler.postDelayed(new dq3(this, (byte) 2), 350L);
            return;
        }
        if (!this.n) {
            d(null);
            return;
        }
        if (!this.t || this.w || this.x || DictationLid.c == 0 || (bp3Var = this.l) == null) {
            if (this.u || (h = h()) == null) {
                e();
                return;
            }
            bp3 bp3Var2 = this.l;
            if (bp3Var2 != null) {
                bp3Var2.d();
            }
            m(h.t());
            j(h);
            return;
        }
        this.x = true;
        final int i = this.s;
        bp3Var.d();
        bp3 bp3Var3 = this.l;
        final byte[] b = bp3Var3.b(0, bp3Var3.c());
        final ph phVar = new ph((Object) this, i, (byte) 7);
        final int i2 = this.u ? 500 : 1000;
        if (this.G != null) {
            DictationLid.a.execute(new fg3(b, new xkc() { // from class: eq3
                @Override // xkc
                public final void a(Object obj) {
                    Integer num = (Integer) obj;
                    lq3 lq3Var = lq3.this;
                    if (lq3Var.i) {
                        return;
                    }
                    if (i == lq3Var.s) {
                        int intValue = num.intValue();
                        int i3 = lq3Var.E;
                        ph phVar2 = phVar;
                        if (intValue <= i3) {
                            phVar2.a(lq3Var.G, 0L, i3);
                        } else {
                            DictationLid.i(i2, phVar2, lq3Var.a(), b);
                        }
                    }
                }
            }, (byte) 20));
        } else {
            DictationLid.i(i2, phVar, a(), b);
        }
    }
}
