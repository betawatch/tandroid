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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class br3 {
    public static final int[] N = {1000, 2000, 5000, 10000};
    public static final String[][] O = {new String[]{"hey guys how are you", "Hey guys, how are you?"}, new String[]{"what do you think about this new feature | I recorded it this morning on my way to the office", "!I recorded it this morning on my way to the office."}, new String[]{"~", ""}, new String[]{"I think dictation looks really nice now and the text keeps every word even when I pause for a while", "I think dictation looks really nice now, and the text keeps every word even when I pause for a while."}, new String[]{"let's test it a bit more | then ship it to everyone this week if nobody finds a problem", "!Then ship it to everyone this week if nobody finds a problem."}};
    public boolean A;
    public qp3 B;
    public String C;
    public int D;
    public int E;
    public long F;
    public float[] G;
    public String H;
    public final zq3 I;
    public long J;
    public final zq3 K;
    public long L;
    public long M;
    public final Context a;
    public final int b;
    public final long c;
    public final ar3 d;
    public final boolean e;
    public final Handler f = new Handler(Looper.getMainLooper());
    public final hr3 g;
    public boolean h;
    public boolean i;
    public int j;
    public ArrayList k;
    public qp3 l;
    public lp3 m;
    public boolean n;
    public op3 o;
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

    public br3(Context context, int i, long j, boolean z, ar3 ar3Var) {
        hr3 hr3Var = new hr3();
        this.g = hr3Var;
        this.k = new ArrayList();
        this.q = new HashMap();
        this.r = "";
        this.I = new zq3(this, (byte) 0);
        this.K = new zq3(this, (byte) 1);
        this.a = context.getApplicationContext();
        this.b = i;
        this.c = j;
        this.e = z;
        this.d = ar3Var;
        hr3Var.g = new yc3((byte) 23);
    }

    public final String a() {
        if (this.u || !DictationAsr.B()) {
            return DictationAsr.S(DictationLid.d, this.m);
        }
        String[] R = DictationAsr.R();
        if (R.length == 0) {
            return null;
        }
        return TextUtils.join(",", R);
    }

    public final void b(Runnable runnable, long j) {
        this.M += j;
        this.f.postAtTime(new vj3(this, runnable, (byte) 19), SystemClock.uptimeMillis() + this.M);
    }

    public final void c() {
        this.i = true;
        this.f.removeCallbacksAndMessages(null);
        op3 op3Var = this.o;
        if (op3Var != null) {
            op3Var.p = true;
        }
        qp3 qp3Var = this.l;
        if (qp3Var != null) {
            qp3Var.d();
            this.l = null;
        }
    }

    public final void d(String str) {
        if (this.i) {
            return;
        }
        this.i = true;
        this.f.removeCallbacksAndMessages(null);
        op3 op3Var = this.o;
        if (op3Var != null) {
            op3Var.p = true;
        }
        qp3 qp3Var = this.l;
        if (qp3Var != null) {
            qp3Var.d();
            this.l = null;
        }
        String m = this.n ? this.r : this.g.m();
        StringBuilder p = ct8.p("Dictation: finish error=", str, " sessions=");
        p.append(this.j);
        p.append(" chars=");
        p.append(m.length());
        bg4.b(p.toString());
        this.d.a(m, str);
    }

    public final void e() {
        op3 op3Var = this.o;
        if (op3Var != null) {
            op3Var.s = new sq3(this, (byte) 1);
            op3Var.o = true;
            return;
        }
        qp3 qp3Var = this.l;
        if (qp3Var != null) {
            qp3Var.d();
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
        hr3 hr3Var = this.g;
        boolean g = hr3Var.g(i);
        StringBuilder l = ps9.l(i, "Dictation: session ", " final ");
        l.append(hr3.b(str));
        ps9.r(g ? "" : " (stale)", l);
        if (g) {
            if (hr3Var.g(i)) {
                String m = hr3Var.m();
                String trim = str.trim();
                if (!trim.isEmpty()) {
                    ArrayList n = hr3.n(trim);
                    ArrayList n2 = hr3.n(hr3Var.b);
                    if (n2.isEmpty() || !hr3.l(n, n2, Math.min(3, n2.size()))) {
                        hr3Var.a(trim, hr3Var.d);
                    } else {
                        hr3Var.b = "";
                        hr3Var.c = trim;
                    }
                }
                hr3Var.c("final");
                z = !m.equals(hr3Var.m());
            } else {
                StringBuilder l2 = ps9.l(i, "session ", " STALE final ignored (current ");
                l2.append(hr3Var.e);
                l2.append(", open ");
                l2.append(hr3Var.f);
                l2.append("): ");
                l2.append(hr3.b(str));
                hr3Var.i(l2.toString());
                z = false;
            }
            if (z) {
                this.d.h(hr3Var.m());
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
        hr3 hr3Var = this.g;
        boolean z = false;
        if (hr3Var.g(i)) {
            String m = hr3Var.m();
            String trim = str.trim();
            if (!str.isEmpty() && Character.isWhitespace(str.charAt(0))) {
                z = true;
            }
            hr3Var.a(trim, z);
            z = !m.equals(hr3Var.m());
        } else {
            StringBuilder l = ps9.l(i, "session ", " STALE partial ignored (current ");
            l.append(hr3Var.e);
            l.append(", open ");
            l.append(hr3Var.f);
            l.append("): ");
            l.append(hr3.b(str));
            hr3Var.i(l.toString());
        }
        if (!z || this.h) {
            return;
        }
        this.d.h(hr3Var.m());
    }

    public final lp3 h() {
        jp3 Y;
        ArrayList h = fq3.h(this.a);
        int size = h.size();
        byte b = 0;
        int i = 0;
        while (i < size) {
            Object obj = h.get(i);
            i++;
            String language = Locale.forLanguageTag((String) obj).getLanguage();
            if (!TextUtils.isEmpty(language) && (Y = DictationAsr.Y(language)) != null) {
                return new lp3(Y, language, this.k, b);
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
        qp3 qp3Var = this.B;
        if (qp3Var != null) {
            this.l = qp3Var;
            qp3Var.g = new wq3(this, (byte) 0);
            this.m = DictationAsr.k0(fq3.f(this.a, this.b, this.c));
            return;
        }
        lp3 k0 = DictationAsr.k0(fq3.f(this.a, this.b, this.c));
        this.m = k0;
        if (k0 != null) {
            qp3 qp3Var2 = new qp3();
            this.l = qp3Var2;
            wq3 wq3Var = new wq3(this, (byte) 1);
            try {
                AudioRecord audioRecord2 = new AudioRecord(6, ce1.AUDIO_CONTENT_SAMPLING_RATE, 16, 2, Math.max(AudioRecord.getMinBufferSize(ce1.AUDIO_CONTENT_SAMPLING_RATE, 16, 2), 12800));
                qp3Var2.e = audioRecord2;
                state = audioRecord2.getState();
                audioRecord = qp3Var2.e;
            } catch (Exception e) {
                bg4.e("Dictation: audio capture", e);
                AudioRecord audioRecord3 = qp3Var2.e;
                if (audioRecord3 != null) {
                    audioRecord3.release();
                }
                qp3Var2.e = null;
            }
            if (state != 1) {
                audioRecord.release();
                qp3Var2.e = null;
                bg4.b("Dictation: own audio capture unavailable");
                this.l = null;
                return;
            }
            audioRecord.startRecording();
            Thread thread = new Thread(new vj3(qp3Var2, wq3Var, (byte) 14), "DictationAudio");
            qp3Var2.f = thread;
            thread.start();
        }
    }

    public final void j(lp3 lp3Var) {
        k(lp3Var, this.A);
    }

    public final void k(final lp3 lp3Var, boolean z) {
        this.u = true;
        final int i = this.s + 1;
        this.s = i;
        this.m = lp3Var;
        final String str = ((jp3) lp3Var.b).a + ":" + ((String) lp3Var.c);
        DictationAsr.B0((jp3) lp3Var.b, z, new kp3() { // from class: qq3
            @Override // kp3
            public final void a(boolean z2) {
                String str2;
                np3 np3Var;
                np3 np3Var2;
                br3 br3Var = br3.this;
                int i2 = i;
                String str3 = str;
                lp3 lp3Var2 = lp3Var;
                if (br3Var.i || i2 != br3Var.s) {
                    return;
                }
                if (!z2) {
                    br3Var.d("speech model download failed");
                    return;
                }
                if (br3Var.o != null) {
                    if (!DictationAsr.E() && (str2 = br3Var.p) != null && (np3Var = br3Var.o.h) != null && ((np3Var2 = (np3) br3Var.q.get(str2)) == null || np3Var.c >= np3Var2.c)) {
                        br3Var.q.put(br3Var.p, np3Var);
                    }
                    br3Var.o.p = true;
                }
                np3 np3Var3 = !DictationAsr.E() ? (np3) br3Var.q.get(str3) : null;
                br3Var.p = str3;
                br3Var.o = new op3(br3Var.l, lp3Var2, np3Var3, new wf(br3Var, i2, lp3Var2, (byte) 4));
                if (np3Var3 != null) {
                    StringBuilder p = ct8.p("Dictation: tinyasr: restored ", str3, " (");
                    p.append(np3Var3.a.length());
                    p.append(" chars) from ");
                    p.append(np3Var3.c / 32);
                    p.append(" ms");
                    bg4.b(p.toString());
                }
                op3 op3Var = br3Var.o;
                int i3 = np3Var3 != null ? np3Var3.c : 0;
                op3Var.getClass();
                new Thread(new f33((Object) op3Var, i3, (byte) 2), "DictationAsr").start();
                if (br3Var.h) {
                    br3Var.e();
                }
            }
        });
    }

    public final void l(jq3 jq3Var) {
        String str = this.H;
        if (str == null || jq3Var == null || !str.equals(jq3Var.a) || jq3Var.b < 0.6f) {
            return;
        }
        String str2 = this.H;
        ExecutorService executorService = DictationLid.a;
        if (str2 == null || str2.equals(lj7.e1().getString("tinylid_lang", null))) {
            return;
        }
        lj7.e1().edit().putString("tinylid_lang", str2).apply();
    }

    public final void m(String str) {
        jp3 Y;
        if (this.i || !this.n || this.l == null || (Y = DictationAsr.Y(str)) == null) {
            return;
        }
        this.t = false;
        this.f.removeCallbacks(this.I);
        n(str);
        k(new lp3((Object) Y, (Object) str, (Object) this.k, (byte) 0), true);
    }

    public final void n(String str) {
        if (str == null || fq3.i(str, this.C)) {
            return;
        }
        this.C = str;
        this.d.l(str);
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
        ps9.r(str, sb);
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
                b(new Runnable(this) { // from class: xq3
                    public final /* synthetic */ br3 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b6 = b4;
                        boolean z3 = true;
                        int i3 = i2;
                        br3 br3Var = this.b;
                        switch (b6) {
                            case 0:
                                br3Var.j = i3;
                                hr3 hr3Var = br3Var.g;
                                if (hr3Var.f) {
                                    hr3Var.c("superseded");
                                }
                                hr3Var.e = i3;
                                hr3Var.f = true;
                                hr3Var.b = "";
                                hr3Var.c = "";
                                hr3Var.d = false;
                                hr3Var.i("session " + i3 + " begin");
                                bg4.b("Dictation: session " + i3 + " start (simulated)");
                                break;
                            default:
                                hr3 hr3Var2 = br3Var.g;
                                if (!br3Var.i) {
                                    if (!hr3Var2.g(i3) && i3 != br3Var.j) {
                                        z3 = false;
                                    }
                                    ps9.r(z3 ? "" : " (stale, ignored)", ps9.l(i3, "Dictation: session ", " no match"));
                                    if (z3) {
                                        hr3Var2.f(i3, "no match");
                                        br3Var.d.h(hr3Var2.m());
                                        if (br3Var.h) {
                                            br3Var.d(null);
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
                    b(new sq3(this, (byte) 3), 60L);
                }
                if (str2.equals("~")) {
                    b(new Runnable(this) { // from class: xq3
                        public final /* synthetic */ br3 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b62 = b5;
                            boolean z3 = true;
                            int i3 = i2;
                            br3 br3Var = this.b;
                            switch (b62) {
                                case 0:
                                    br3Var.j = i3;
                                    hr3 hr3Var = br3Var.g;
                                    if (hr3Var.f) {
                                        hr3Var.c("superseded");
                                    }
                                    hr3Var.e = i3;
                                    hr3Var.f = true;
                                    hr3Var.b = "";
                                    hr3Var.c = "";
                                    hr3Var.d = false;
                                    hr3Var.i("session " + i3 + " begin");
                                    bg4.b("Dictation: session " + i3 + " start (simulated)");
                                    break;
                                default:
                                    hr3 hr3Var2 = br3Var.g;
                                    if (!br3Var.i) {
                                        if (!hr3Var2.g(i3) && i3 != br3Var.j) {
                                            z3 = false;
                                        }
                                        ps9.r(z3 ? "" : " (stale, ignored)", ps9.l(i3, "Dictation: session ", " no match"));
                                        if (z3) {
                                            hr3Var2.f(i3, "no match");
                                            br3Var.d.h(hr3Var2.m());
                                            if (br3Var.h) {
                                                br3Var.d(null);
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
                                b(new Runnable(this) { // from class: rq3
                                    public final /* synthetic */ br3 b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b8 = b7;
                                        String str4 = sb3;
                                        int i5 = i2;
                                        br3 br3Var = this.b;
                                        switch (b8) {
                                            case 0:
                                                br3Var.J = SystemClock.elapsedRealtime() + 400;
                                                br3Var.g(i5, str4);
                                                break;
                                            case 1:
                                                br3Var.f(i5, str4);
                                                break;
                                            case 2:
                                                br3Var.J = SystemClock.elapsedRealtime() + 400;
                                                br3Var.g(i5, str4);
                                                break;
                                            default:
                                                br3Var.g(i5, str4);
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
                            b(new Runnable(this) { // from class: rq3
                                public final /* synthetic */ br3 b;

                                {
                                    this.b = this;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b82 = b8;
                                    String str4 = concat;
                                    int i5 = i2;
                                    br3 br3Var = this.b;
                                    switch (b82) {
                                        case 0:
                                            br3Var.J = SystemClock.elapsedRealtime() + 400;
                                            br3Var.g(i5, str4);
                                            break;
                                        case 1:
                                            br3Var.f(i5, str4);
                                            break;
                                        case 2:
                                            br3Var.J = SystemClock.elapsedRealtime() + 400;
                                            br3Var.g(i5, str4);
                                            break;
                                        default:
                                            br3Var.g(i5, str4);
                                            break;
                                    }
                                }
                            }, length2);
                            b3 = 3;
                            b(new Runnable(this) { // from class: rq3
                                public final /* synthetic */ br3 b;

                                {
                                    this.b = this;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b82 = b3;
                                    String str4 = sb3;
                                    int i5 = i2;
                                    br3 br3Var = this.b;
                                    switch (b82) {
                                        case 0:
                                            br3Var.J = SystemClock.elapsedRealtime() + 400;
                                            br3Var.g(i5, str4);
                                            break;
                                        case 1:
                                            br3Var.f(i5, str4);
                                            break;
                                        case 2:
                                            br3Var.J = SystemClock.elapsedRealtime() + 400;
                                            br3Var.g(i5, str4);
                                            break;
                                        default:
                                            br3Var.g(i5, str4);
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
                    b(new Runnable(this) { // from class: rq3
                        public final /* synthetic */ br3 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b82 = b;
                            String str4 = str3;
                            int i5 = i2;
                            br3 br3Var = this.b;
                            switch (b82) {
                                case 0:
                                    br3Var.J = SystemClock.elapsedRealtime() + 400;
                                    br3Var.g(i5, str4);
                                    break;
                                case 1:
                                    br3Var.f(i5, str4);
                                    break;
                                case 2:
                                    br3Var.J = SystemClock.elapsedRealtime() + 400;
                                    br3Var.g(i5, str4);
                                    break;
                                default:
                                    br3Var.g(i5, str4);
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
            b(new sq3(this, (byte) 0), 1300L);
            return;
        }
        if (this.l == null) {
            i();
        }
        int i5 = this.b;
        long j3 = this.c;
        Context context = this.a;
        this.k = fq3.f(context, i5, j3);
        if (this.m == null) {
            d("speech recognition unavailable");
            return;
        }
        if (this.l == null) {
            d("microphone error");
            return;
        }
        this.n = true;
        boolean B = DictationAsr.B();
        boolean G = DictationAsr.G();
        this.t = G;
        if (G) {
            if (!this.A) {
                ExecutorService executorService = DictationLid.a;
                if (DictationAsr.G()) {
                    jp3[] Z = DictationAsr.Z();
                    int length3 = Z.length;
                    int i6 = 0;
                    while (true) {
                        if (i6 >= length3) {
                            z = false;
                            break;
                        }
                        jp3 jp3Var = Z[i6];
                        if (DictationAsr.C(jp3Var) && DictationAsr.K(jp3Var)) {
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
            if (B && DictationAsr.E()) {
                String string = lj7.e1().getString("tinylid_lang", null);
                lp3 n0 = string != null ? DictationAsr.n0(string, this.m) : null;
                if (n0 != null) {
                    this.m = n0;
                }
            } else {
                ArrayList h = fq3.h(context);
                int size = h.size();
                lp3 lp3Var = null;
                int i7 = 0;
                while (i7 < size) {
                    Object obj = h.get(i7);
                    i7++;
                    String language = Locale.forLanguageTag((String) obj).getLanguage();
                    if (!TextUtils.isEmpty(language) && (lp3Var = DictationAsr.n0(language, this.m)) != null) {
                        break;
                    }
                }
                if (lp3Var == null) {
                    ExecutorService executorService3 = DictationLid.a;
                    String string2 = lj7.e1().getString("tinylid_lang", null);
                    if (string2 != null) {
                        lp3Var = DictationAsr.n0(string2, this.m);
                    }
                }
                if (lp3Var == null) {
                    lp3Var = new lp3(r2.b, (Object) this.m.s(), this.m.d, (byte) 0);
                }
                this.m = lp3Var;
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
        sb4.append(lj7.e1().getString("tinylid_lang", null));
        sb4.append(")");
        bg4.b(sb4.toString());
        if (!this.t || !B || DictationAsr.H((jp3) this.m.b) || DictationAsr.C((jp3) this.m.b)) {
            j(this.m);
        } else {
            ps9.r(((jp3) this.m.b).a, new StringBuilder("Dictation: tinyasr: waiting for tinylid before downloading "));
        }
    }

    public final void p() {
        lp3 h;
        qp3 qp3Var;
        if (this.i) {
            return;
        }
        this.h = true;
        bg4.b("Dictation: stop requested (session " + this.j + ")");
        if (this.e) {
            Handler handler = this.f;
            handler.removeCallbacksAndMessages(null);
            this.g.f(this.j, "stop");
            this.d.h(this.g.m());
            handler.postDelayed(new sq3(this, (byte) 2), 350L);
            return;
        }
        if (!this.n) {
            d(null);
            return;
        }
        final boolean z = this.w;
        final jq3 l = DictationLid.l(0.0f, this.G);
        boolean z2 = !z || (l != null && l.b < 0.8f);
        if (!this.t || !z2 || this.x || DictationLid.c == 0 || (qp3Var = this.l) == null) {
            if (z) {
                l(l);
            }
            if (this.u || (h = h()) == null) {
                e();
                return;
            }
            qp3 qp3Var2 = this.l;
            if (qp3Var2 != null) {
                qp3Var2.d();
            }
            n(h.s());
            j(h);
            return;
        }
        this.x = true;
        final int i = this.s;
        qp3Var.d();
        qp3 qp3Var3 = this.l;
        final byte[] b = qp3Var3.b(0, qp3Var3.c());
        final tq3 tq3Var = new tq3(i, this, z);
        final int i2 = this.u ? 500 : 1000;
        if (this.G != null) {
            DictationLid.a.execute(new vj3(b, new xmc() { // from class: uq3
                @Override // xmc
                public final void a(Object obj) {
                    Integer num = (Integer) obj;
                    br3 br3Var = br3.this;
                    if (br3Var.i) {
                        return;
                    }
                    if (i == br3Var.s) {
                        if (z && num.intValue() - br3Var.E < 1000) {
                            br3Var.l(l);
                            br3Var.e();
                            return;
                        }
                        int intValue = num.intValue();
                        int i3 = br3Var.E;
                        tq3 tq3Var2 = tq3Var;
                        if (intValue <= i3) {
                            tq3Var2.a(br3Var.G, 0L, i3);
                        } else {
                            DictationLid.i(i2, tq3Var2, br3Var.a(), b);
                        }
                    }
                }
            }, (byte) 18));
        } else {
            DictationLid.i(i2, tq3Var, a(), b);
        }
    }
}
