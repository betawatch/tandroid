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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class eq3 {
    public static final int[] M = {1000, 2000, 5000, 10000};
    public static final String[][] N = {new String[]{"hey guys how are you", "Hey guys, how are you?"}, new String[]{"what do you think about this new feature | I recorded it this morning on my way to the office", "!I recorded it this morning on my way to the office."}, new String[]{"~", ""}, new String[]{"I think dictation looks really nice now and the text keeps every word even when I pause for a while", "I think dictation looks really nice now, and the text keeps every word even when I pause for a while."}, new String[]{"let's test it a bit more | then ship it to everyone this week if nobody finds a problem", "!Then ship it to everyone this week if nobody finds a problem."}};
    public boolean A;
    public to3 B;
    public String C;
    public int D;
    public int E;
    public long F;
    public float[] G;
    public final cq3 H;
    public long I;
    public final cq3 J;
    public long K;
    public long L;
    public final Context a;
    public final int b;
    public final long c;
    public final dq3 d;
    public final boolean e;
    public final Handler f = new Handler(Looper.getMainLooper());
    public final kq3 g;
    public boolean h;
    public boolean i;
    public int j;
    public ArrayList k;
    public to3 l;
    public oo3 m;
    public boolean n;
    public ro3 o;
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

    public eq3(Context context, int i, long j, boolean z, dq3 dq3Var) {
        kq3 kq3Var = new kq3();
        this.g = kq3Var;
        this.k = new ArrayList();
        this.q = new HashMap();
        this.r = "";
        this.H = new cq3(this, (byte) 0);
        this.J = new cq3(this, (byte) 1);
        this.a = context.getApplicationContext();
        this.b = i;
        this.c = j;
        this.e = z;
        this.d = dq3Var;
        kq3Var.g = new dc3((byte) 23);
    }

    public final String a() {
        if (!this.u) {
            String[] M2 = DictationAsr.M();
            if (M2.length == 0) {
                return null;
            }
            return TextUtils.join(",", M2);
        }
        String[] strArr = DictationLid.d;
        oo3 oo3Var = this.m;
        mo3[] mo3VarArr = DictationAsr.a;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        ArrayList arrayList = (ArrayList) oo3Var.d;
        if (arrayList != null) {
            linkedHashSet.addAll(arrayList);
        }
        if (strArr != null) {
            for (String str : strArr) {
                if (!linkedHashSet.contains(str) && DictationAsr.R(str, oo3Var, false, false) != null) {
                    linkedHashSet.add(str);
                }
            }
        }
        return TextUtils.join(",", linkedHashSet);
    }

    public final void b(Runnable runnable, long j) {
        this.L += j;
        this.f.postAtTime(new vi3(this, runnable, (byte) 20), SystemClock.uptimeMillis() + this.L);
    }

    public final void c() {
        this.i = true;
        this.f.removeCallbacksAndMessages(null);
        ro3 ro3Var = this.o;
        if (ro3Var != null) {
            ro3Var.n = true;
        }
        to3 to3Var = this.l;
        if (to3Var != null) {
            to3Var.d();
            this.l = null;
        }
    }

    public final void d(String str) {
        if (this.i) {
            return;
        }
        this.i = true;
        this.f.removeCallbacksAndMessages(null);
        ro3 ro3Var = this.o;
        if (ro3Var != null) {
            ro3Var.n = true;
        }
        to3 to3Var = this.l;
        if (to3Var != null) {
            to3Var.d();
            this.l = null;
        }
        String m = this.n ? this.r : this.g.m();
        StringBuilder p = op8.p("Dictation: finish error=", str, " sessions=");
        p.append(this.j);
        p.append(" chars=");
        p.append(m.length());
        ve4.b(p.toString());
        this.d.a(m, str);
    }

    public final void e() {
        ro3 ro3Var = this.o;
        if (ro3Var != null) {
            ro3Var.q = new wp3(this, (byte) 1);
            ro3Var.m = true;
            return;
        }
        to3 to3Var = this.l;
        if (to3Var != null) {
            to3Var.d();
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
        kq3 kq3Var = this.g;
        boolean g = kq3Var.g(i);
        StringBuilder l = ep9.l(i, "Dictation: session ", " final ");
        l.append(kq3.b(str));
        ep9.r(g ? "" : " (stale)", l);
        if (g) {
            if (kq3Var.g(i)) {
                String m = kq3Var.m();
                String trim = str.trim();
                if (!trim.isEmpty()) {
                    ArrayList n = kq3.n(trim);
                    ArrayList n2 = kq3.n(kq3Var.b);
                    if (n2.isEmpty() || !kq3.l(n, n2, Math.min(3, n2.size()))) {
                        kq3Var.a(trim, kq3Var.d);
                    } else {
                        kq3Var.b = "";
                        kq3Var.c = trim;
                    }
                }
                kq3Var.c("final");
                z = !m.equals(kq3Var.m());
            } else {
                StringBuilder l2 = ep9.l(i, "session ", " STALE final ignored (current ");
                l2.append(kq3Var.e);
                l2.append(", open ");
                l2.append(kq3Var.f);
                l2.append("): ");
                l2.append(kq3.b(str));
                kq3Var.i(l2.toString());
                z = false;
            }
            if (z) {
                this.d.f(kq3Var.m());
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
        kq3 kq3Var = this.g;
        boolean z = false;
        if (kq3Var.g(i)) {
            String m = kq3Var.m();
            String trim = str.trim();
            if (!str.isEmpty() && Character.isWhitespace(str.charAt(0))) {
                z = true;
            }
            kq3Var.a(trim, z);
            z = !m.equals(kq3Var.m());
        } else {
            StringBuilder l = ep9.l(i, "session ", " STALE partial ignored (current ");
            l.append(kq3Var.e);
            l.append(", open ");
            l.append(kq3Var.f);
            l.append("): ");
            l.append(kq3.b(str));
            kq3Var.i(l.toString());
        }
        if (!z || this.h) {
            return;
        }
        this.d.f(kq3Var.m());
    }

    public final oo3 h() {
        mo3 S;
        ArrayList f = jp3.f(this.a);
        int size = f.size();
        byte b = 0;
        int i = 0;
        while (i < size) {
            Object obj = f.get(i);
            i++;
            String language = Locale.forLanguageTag((String) obj).getLanguage();
            if (!TextUtils.isEmpty(language) && (S = DictationAsr.S(language)) != null) {
                return new oo3(S, language, this.k, b);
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
        to3 to3Var = this.B;
        if (to3Var != null) {
            this.l = to3Var;
            to3Var.g = new zp3(this, (byte) 0);
            this.m = DictationAsr.d0(jp3.d(this.a, this.b, this.c));
            return;
        }
        oo3 d0 = DictationAsr.d0(jp3.d(this.a, this.b, this.c));
        this.m = d0;
        if (d0 != null) {
            to3 to3Var2 = new to3();
            this.l = to3Var2;
            zp3 zp3Var = new zp3(this, (byte) 1);
            try {
                AudioRecord audioRecord2 = new AudioRecord(6, pd1.AUDIO_CONTENT_SAMPLING_RATE, 16, 2, Math.max(AudioRecord.getMinBufferSize(pd1.AUDIO_CONTENT_SAMPLING_RATE, 16, 2), 12800));
                to3Var2.e = audioRecord2;
                state = audioRecord2.getState();
                audioRecord = to3Var2.e;
            } catch (Exception e) {
                ve4.e("Dictation: audio capture", e);
                AudioRecord audioRecord3 = to3Var2.e;
                if (audioRecord3 != null) {
                    audioRecord3.release();
                }
                to3Var2.e = null;
            }
            if (state != 1) {
                audioRecord.release();
                to3Var2.e = null;
                ve4.b("Dictation: own audio capture unavailable");
                this.l = null;
                return;
            }
            audioRecord.startRecording();
            Thread thread = new Thread(new vi3(to3Var2, zp3Var, (byte) 15), "DictationAudio");
            to3Var2.f = thread;
            thread.start();
        }
    }

    public final void j(oo3 oo3Var) {
        k(oo3Var, this.A);
    }

    public final void k(final oo3 oo3Var, boolean z) {
        this.u = true;
        final int i = this.s + 1;
        this.s = i;
        this.m = oo3Var;
        final String str = ((mo3) oo3Var.b).a + ":" + ((String) oo3Var.c);
        DictationAsr.t0((mo3) oo3Var.b, z, new no3() { // from class: up3
            @Override // no3
            public final void a(boolean z2) {
                String str2;
                qo3 qo3Var;
                qo3 qo3Var2;
                eq3 eq3Var = eq3.this;
                int i2 = i;
                String str3 = str;
                oo3 oo3Var2 = oo3Var;
                if (eq3Var.i || i2 != eq3Var.s) {
                    return;
                }
                if (!z2) {
                    eq3Var.d("speech model download failed");
                    return;
                }
                byte b = 1;
                if (eq3Var.o != null) {
                    if (!DictationAsr.B() && (str2 = eq3Var.p) != null && (qo3Var = eq3Var.o.h) != null && ((qo3Var2 = (qo3) eq3Var.q.get(str2)) == null || qo3Var.c >= qo3Var2.c)) {
                        eq3Var.q.put(eq3Var.p, qo3Var);
                    }
                    eq3Var.o.n = true;
                }
                qo3 qo3Var3 = !DictationAsr.B() ? (qo3) eq3Var.q.get(str3) : null;
                eq3Var.p = str3;
                eq3Var.o = new ro3(eq3Var.l, oo3Var2, qo3Var3, new kf(eq3Var, i2, oo3Var2, (byte) 4));
                if (qo3Var3 != null) {
                    StringBuilder p = op8.p("Dictation: tinyasr: restored ", str3, " (");
                    p.append(qo3Var3.a.length());
                    p.append(" chars) from ");
                    p.append(qo3Var3.c / 32);
                    p.append(" ms");
                    ve4.b(p.toString());
                }
                ro3 ro3Var = eq3Var.o;
                int i3 = qo3Var3 != null ? qo3Var3.c : 0;
                ro3Var.getClass();
                new Thread(new fn3(ro3Var, i3, b), "DictationAsr").start();
                if (eq3Var.h) {
                    eq3Var.e();
                }
            }
        });
    }

    public final void l(String str) {
        mo3 S;
        if (this.i || !this.n || this.l == null || (S = DictationAsr.S(str)) == null) {
            return;
        }
        this.t = false;
        this.f.removeCallbacks(this.H);
        m(str);
        k(new oo3((Object) S, (Object) str, (Object) this.k, (byte) 0), true);
    }

    public final void m(String str) {
        if (str == null || jp3.g(str, this.C)) {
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
        ep9.r(str, sb);
        final byte b4 = 0;
        Handler handler = this.f;
        final byte b5 = 1;
        if (z2) {
            this.K = SystemClock.elapsedRealtime();
            long j2 = 0;
            this.L = 0L;
            handler.post(this.J);
            b(new sc((byte) 10), 500L);
            int i = 0;
            while (i < 5) {
                final int i2 = i + 1;
                String[] strArr = N[i];
                String str2 = strArr[b4];
                final String str3 = strArr[b5];
                b(new Runnable(this) { // from class: aq3
                    public final /* synthetic */ eq3 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b6 = b4;
                        boolean z3 = true;
                        int i3 = i2;
                        eq3 eq3Var = this.b;
                        switch (b6) {
                            case 0:
                                eq3Var.j = i3;
                                kq3 kq3Var = eq3Var.g;
                                if (kq3Var.f) {
                                    kq3Var.c("superseded");
                                }
                                kq3Var.e = i3;
                                kq3Var.f = true;
                                kq3Var.b = "";
                                kq3Var.c = "";
                                kq3Var.d = false;
                                kq3Var.i("session " + i3 + " begin");
                                ve4.b("Dictation: session " + i3 + " start (simulated)");
                                break;
                            default:
                                kq3 kq3Var2 = eq3Var.g;
                                if (!eq3Var.i) {
                                    if (!kq3Var2.g(i3) && i3 != eq3Var.j) {
                                        z3 = false;
                                    }
                                    ep9.r(z3 ? "" : " (stale, ignored)", ep9.l(i3, "Dictation: session ", " no match"));
                                    if (z3) {
                                        kq3Var2.f(i3, "no match");
                                        eq3Var.d.f(kq3Var2.m());
                                        if (eq3Var.h) {
                                            eq3Var.d(null);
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
                    b(new wp3(this, (byte) 3), 60L);
                }
                if (str2.equals("~")) {
                    b(new Runnable(this) { // from class: aq3
                        public final /* synthetic */ eq3 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b62 = b5;
                            boolean z3 = true;
                            int i3 = i2;
                            eq3 eq3Var = this.b;
                            switch (b62) {
                                case 0:
                                    eq3Var.j = i3;
                                    kq3 kq3Var = eq3Var.g;
                                    if (kq3Var.f) {
                                        kq3Var.c("superseded");
                                    }
                                    kq3Var.e = i3;
                                    kq3Var.f = true;
                                    kq3Var.b = "";
                                    kq3Var.c = "";
                                    kq3Var.d = false;
                                    kq3Var.i("session " + i3 + " begin");
                                    ve4.b("Dictation: session " + i3 + " start (simulated)");
                                    break;
                                default:
                                    kq3 kq3Var2 = eq3Var.g;
                                    if (!eq3Var.i) {
                                        if (!kq3Var2.g(i3) && i3 != eq3Var.j) {
                                            z3 = false;
                                        }
                                        ep9.r(z3 ? "" : " (stale, ignored)", ep9.l(i3, "Dictation: session ", " no match"));
                                        if (z3) {
                                            kq3Var2.f(i3, "no match");
                                            eq3Var.d.f(kq3Var2.m());
                                            if (eq3Var.h) {
                                                eq3Var.d(null);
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
                                b(new Runnable(this) { // from class: vp3
                                    public final /* synthetic */ eq3 b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b8 = b7;
                                        String str4 = sb3;
                                        int i5 = i2;
                                        eq3 eq3Var = this.b;
                                        switch (b8) {
                                            case 0:
                                                eq3Var.I = SystemClock.elapsedRealtime() + 400;
                                                eq3Var.g(i5, str4);
                                                break;
                                            case 1:
                                                eq3Var.f(i5, str4);
                                                break;
                                            case 2:
                                                eq3Var.I = SystemClock.elapsedRealtime() + 400;
                                                eq3Var.g(i5, str4);
                                                break;
                                            default:
                                                eq3Var.g(i5, str4);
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
                            b(new Runnable(this) { // from class: vp3
                                public final /* synthetic */ eq3 b;

                                {
                                    this.b = this;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b82 = b8;
                                    String str4 = concat;
                                    int i5 = i2;
                                    eq3 eq3Var = this.b;
                                    switch (b82) {
                                        case 0:
                                            eq3Var.I = SystemClock.elapsedRealtime() + 400;
                                            eq3Var.g(i5, str4);
                                            break;
                                        case 1:
                                            eq3Var.f(i5, str4);
                                            break;
                                        case 2:
                                            eq3Var.I = SystemClock.elapsedRealtime() + 400;
                                            eq3Var.g(i5, str4);
                                            break;
                                        default:
                                            eq3Var.g(i5, str4);
                                            break;
                                    }
                                }
                            }, length2);
                            b3 = 3;
                            b(new Runnable(this) { // from class: vp3
                                public final /* synthetic */ eq3 b;

                                {
                                    this.b = this;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b82 = b3;
                                    String str4 = sb3;
                                    int i5 = i2;
                                    eq3 eq3Var = this.b;
                                    switch (b82) {
                                        case 0:
                                            eq3Var.I = SystemClock.elapsedRealtime() + 400;
                                            eq3Var.g(i5, str4);
                                            break;
                                        case 1:
                                            eq3Var.f(i5, str4);
                                            break;
                                        case 2:
                                            eq3Var.I = SystemClock.elapsedRealtime() + 400;
                                            eq3Var.g(i5, str4);
                                            break;
                                        default:
                                            eq3Var.g(i5, str4);
                                            break;
                                    }
                                }
                            }, 180L);
                            i4++;
                            b6 = b3;
                            b4 = 0;
                            c = ' ';
                        }
                        b(new sc((byte) 10), 650L);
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
                    b(new Runnable(this) { // from class: vp3
                        public final /* synthetic */ eq3 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b82 = b;
                            String str4 = str3;
                            int i5 = i2;
                            eq3 eq3Var = this.b;
                            switch (b82) {
                                case 0:
                                    eq3Var.I = SystemClock.elapsedRealtime() + 400;
                                    eq3Var.g(i5, str4);
                                    break;
                                case 1:
                                    eq3Var.f(i5, str4);
                                    break;
                                case 2:
                                    eq3Var.I = SystemClock.elapsedRealtime() + 400;
                                    eq3Var.g(i5, str4);
                                    break;
                                default:
                                    eq3Var.g(i5, str4);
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
            b(new wp3(this, (byte) 0), 1300L);
            return;
        }
        if (this.l == null) {
            i();
        }
        int i5 = this.b;
        long j3 = this.c;
        Context context = this.a;
        this.k = jp3.d(context, i5, j3);
        if (this.m == null) {
            d("speech recognition unavailable");
            return;
        }
        if (this.l == null) {
            d("microphone error");
            return;
        }
        this.n = true;
        boolean y = DictationAsr.y();
        this.t = y;
        if (y) {
            if (!this.A) {
                ExecutorService executorService = DictationLid.a;
                if (DictationAsr.y()) {
                    mo3[] T = DictationAsr.T();
                    int length3 = T.length;
                    int i6 = 0;
                    while (true) {
                        if (i6 >= length3) {
                            z = false;
                            break;
                        }
                        mo3 mo3Var = T[i6];
                        if (DictationAsr.z(mo3Var) && DictationAsr.G(mo3Var)) {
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
            if (DictationAsr.B()) {
                String string = ah7.e1().getString("tinylid_lang", null);
                oo3 f0 = string != null ? DictationAsr.f0(string, this.m) : null;
                if (f0 != null) {
                    this.m = f0;
                }
            } else {
                ArrayList f = jp3.f(context);
                int size = f.size();
                oo3 oo3Var = null;
                int i7 = 0;
                while (i7 < size) {
                    Object obj = f.get(i7);
                    i7++;
                    String language = Locale.forLanguageTag((String) obj).getLanguage();
                    if (!TextUtils.isEmpty(language) && (oo3Var = DictationAsr.f0(language, this.m)) != null) {
                        break;
                    }
                }
                if (oo3Var == null) {
                    ExecutorService executorService3 = DictationLid.a;
                    String string2 = ah7.e1().getString("tinylid_lang", null);
                    if (string2 != null) {
                        oo3Var = DictationAsr.f0(string2, this.m);
                    }
                }
                if (oo3Var == null) {
                    oo3Var = new oo3(r1.b, (Object) this.m.t(), this.m.d, (byte) 0);
                }
                this.m = oo3Var;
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
        sb4.append(ah7.e1().getString("tinylid_lang", null));
        sb4.append(")");
        ve4.b(sb4.toString());
        if (!this.t || DictationAsr.D((mo3) this.m.b) || DictationAsr.z((mo3) this.m.b)) {
            j(this.m);
        } else {
            ep9.r(((mo3) this.m.b).a, new StringBuilder("Dictation: tinyasr: waiting for tinylid before downloading "));
        }
    }

    public final void o() {
        oo3 h;
        to3 to3Var;
        if (this.i) {
            return;
        }
        this.h = true;
        ve4.b("Dictation: stop requested (session " + this.j + ")");
        if (this.e) {
            Handler handler = this.f;
            handler.removeCallbacksAndMessages(null);
            this.g.f(this.j, "stop");
            this.d.f(this.g.m());
            handler.postDelayed(new wp3(this, (byte) 2), 350L);
            return;
        }
        if (!this.n) {
            d(null);
            return;
        }
        if (!this.t || this.w || this.x || DictationLid.c == 0 || (to3Var = this.l) == null) {
            if (this.u || (h = h()) == null) {
                e();
                return;
            }
            to3 to3Var2 = this.l;
            if (to3Var2 != null) {
                to3Var2.d();
            }
            m(h.t());
            j(h);
            return;
        }
        this.x = true;
        final int i = this.s;
        to3Var.d();
        to3 to3Var3 = this.l;
        final byte[] b = to3Var3.b(0, to3Var3.c());
        final eh ehVar = new eh((Object) this, i, (byte) 7);
        final int i2 = this.u ? 500 : 1000;
        if (this.G != null) {
            DictationLid.a.execute(new vi3(b, new qic() { // from class: xp3
                @Override // qic
                public final void a(Object obj) {
                    Integer num = (Integer) obj;
                    eq3 eq3Var = eq3.this;
                    if (eq3Var.i) {
                        return;
                    }
                    if (i == eq3Var.s) {
                        int intValue = num.intValue();
                        int i3 = eq3Var.E;
                        eh ehVar2 = ehVar;
                        if (intValue <= i3) {
                            ehVar2.a(eq3Var.G, 0L, i3);
                        } else {
                            DictationLid.i(i2, ehVar2, eq3Var.a(), b);
                        }
                    }
                }
            }, (byte) 19));
        } else {
            DictationLid.i(i2, ehVar, a(), b);
        }
    }
}
