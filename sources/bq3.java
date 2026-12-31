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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class bq3 {
    public static final int[] N = {1000, 2000, 5000, 10000};
    public static final String[][] O = {new String[]{"hey guys how are you", "Hey guys, how are you?"}, new String[]{"what do you think about this new feature | I recorded it this morning on my way to the office", "!I recorded it this morning on my way to the office."}, new String[]{"~", ""}, new String[]{"I think dictation looks really nice now and the text keeps every word even when I pause for a while", "I think dictation looks really nice now, and the text keeps every word even when I pause for a while."}, new String[]{"let's test it a bit more | then ship it to everyone this week if nobody finds a problem", "!Then ship it to everyone this week if nobody finds a problem."}};
    public boolean A;
    public oo3 B;
    public String C;
    public int D;
    public int E;
    public long F;
    public float[] G;
    public String H;
    public final zp3 I;
    public long J;
    public final zp3 K;
    public long L;
    public long M;
    public final Context a;
    public final int b;
    public final long c;
    public final aq3 d;
    public final boolean e;
    public final Handler f = new Handler(Looper.getMainLooper());
    public final hq3 g;
    public boolean h;
    public boolean i;
    public int j;
    public ArrayList k;
    public oo3 l;
    public oh2 m;
    public boolean n;
    public mo3 o;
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

    public bq3(Context context, int i, long j, boolean z, aq3 aq3Var) {
        hq3 hq3Var = new hq3();
        this.g = hq3Var;
        this.k = new ArrayList();
        this.q = new HashMap();
        this.r = "";
        this.I = new zp3(this, (byte) 0);
        this.K = new zp3(this, (byte) 1);
        this.a = context.getApplicationContext();
        this.b = i;
        this.c = j;
        this.e = z;
        this.d = aq3Var;
        hq3Var.g = new ta3((byte) 28);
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
        this.f.postAtTime(new jf3(this, runnable, (byte) 22), SystemClock.uptimeMillis() + this.M);
    }

    public final void c() {
        this.i = true;
        this.f.removeCallbacksAndMessages(null);
        mo3 mo3Var = this.o;
        if (mo3Var != null) {
            mo3Var.p = true;
        }
        oo3 oo3Var = this.l;
        if (oo3Var != null) {
            oo3Var.d();
            this.l = null;
        }
    }

    public final void d(String str) {
        if (this.i) {
            return;
        }
        this.i = true;
        this.f.removeCallbacksAndMessages(null);
        mo3 mo3Var = this.o;
        if (mo3Var != null) {
            mo3Var.p = true;
        }
        oo3 oo3Var = this.l;
        if (oo3Var != null) {
            oo3Var.d();
            this.l = null;
        }
        String m = this.n ? this.r : this.g.m();
        StringBuilder p = qp8.p("Dictation: finish error=", str, " sessions=");
        p.append(this.j);
        p.append(" chars=");
        p.append(m.length());
        qe4.b(p.toString());
        this.d.b(m, str);
    }

    public final void e() {
        mo3 mo3Var = this.o;
        if (mo3Var != null) {
            mo3Var.s = new sp3(this, (byte) 1);
            mo3Var.o = true;
            return;
        }
        oo3 oo3Var = this.l;
        if (oo3Var != null) {
            oo3Var.d();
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
        hq3 hq3Var = this.g;
        boolean g = hq3Var.g(i);
        StringBuilder n = loa.n(i, "Dictation: session ", " final ");
        n.append(hq3.b(str));
        dd8.q(g ? "" : " (stale)", n);
        if (g) {
            if (hq3Var.g(i)) {
                String m = hq3Var.m();
                String trim = str.trim();
                if (!trim.isEmpty()) {
                    ArrayList n2 = hq3.n(trim);
                    ArrayList n3 = hq3.n(hq3Var.b);
                    if (n3.isEmpty() || !hq3.l(n2, n3, Math.min(3, n3.size()))) {
                        hq3Var.a(trim, hq3Var.d);
                    } else {
                        hq3Var.b = "";
                        hq3Var.c = trim;
                    }
                }
                hq3Var.c("final");
                z = !m.equals(hq3Var.m());
            } else {
                StringBuilder n4 = loa.n(i, "session ", " STALE final ignored (current ");
                n4.append(hq3Var.e);
                n4.append(", open ");
                n4.append(hq3Var.f);
                n4.append("): ");
                n4.append(hq3.b(str));
                hq3Var.i(n4.toString());
                z = false;
            }
            if (z) {
                this.d.i(hq3Var.m());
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
        hq3 hq3Var = this.g;
        boolean z = false;
        if (hq3Var.g(i)) {
            String m = hq3Var.m();
            String trim = str.trim();
            if (!str.isEmpty() && Character.isWhitespace(str.charAt(0))) {
                z = true;
            }
            hq3Var.a(trim, z);
            z = !m.equals(hq3Var.m());
        } else {
            StringBuilder n = loa.n(i, "session ", " STALE partial ignored (current ");
            n.append(hq3Var.e);
            n.append(", open ");
            n.append(hq3Var.f);
            n.append("): ");
            n.append(hq3.b(str));
            hq3Var.i(n.toString());
        }
        if (!z || this.h) {
            return;
        }
        this.d.i(hq3Var.m());
    }

    public final oh2 h() {
        io3 j0;
        ArrayList h = dp3.h(this.a);
        int size = h.size();
        int i = 0;
        while (i < size) {
            Object obj = h.get(i);
            i++;
            String language = Locale.forLanguageTag((String) obj).getLanguage();
            if (!TextUtils.isEmpty(language) && (j0 = DictationAsr.j0(language)) != null) {
                return new oh2((Object) j0, (Object) language, (Object) this.k, (byte) 10);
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
        oo3 oo3Var = this.B;
        if (oo3Var != null) {
            this.l = oo3Var;
            oo3Var.g = new wp3(this, (byte) 0);
            this.m = DictationAsr.w0(dp3.f(this.a, this.b, this.c));
            return;
        }
        oh2 w0 = DictationAsr.w0(dp3.f(this.a, this.b, this.c));
        this.m = w0;
        if (w0 != null) {
            oo3 oo3Var2 = new oo3();
            this.l = oo3Var2;
            wp3 wp3Var = new wp3(this, (byte) 1);
            try {
                AudioRecord audioRecord2 = new AudioRecord(6, qd1.AUDIO_CONTENT_SAMPLING_RATE, 16, 2, Math.max(AudioRecord.getMinBufferSize(qd1.AUDIO_CONTENT_SAMPLING_RATE, 16, 2), 12800));
                oo3Var2.e = audioRecord2;
                state = audioRecord2.getState();
                audioRecord = oo3Var2.e;
            } catch (Exception e) {
                qe4.e("Dictation: audio capture", e);
                AudioRecord audioRecord3 = oo3Var2.e;
                if (audioRecord3 != null) {
                    audioRecord3.release();
                }
                oo3Var2.e = null;
            }
            if (state != 1) {
                audioRecord.release();
                oo3Var2.e = null;
                qe4.b("Dictation: own audio capture unavailable");
                this.l = null;
                return;
            }
            audioRecord.startRecording();
            Thread thread = new Thread(new jf3(oo3Var2, wp3Var, (byte) 17), "DictationAudio");
            oo3Var2.f = thread;
            thread.start();
        }
    }

    public final void j(oh2 oh2Var) {
        k(oh2Var, this.A);
    }

    public final void k(final oh2 oh2Var, boolean z) {
        this.u = true;
        final int i = this.s + 1;
        this.s = i;
        this.m = oh2Var;
        final String str = ((io3) oh2Var.b).a + ":" + ((String) oh2Var.c);
        DictationAsr.O0((io3) oh2Var.b, z, new jo3() { // from class: qp3
            @Override // jo3
            public final void a(boolean z2) {
                String str2;
                lo3 lo3Var;
                lo3 lo3Var2;
                bq3 bq3Var = bq3.this;
                int i2 = i;
                String str3 = str;
                oh2 oh2Var2 = oh2Var;
                if (bq3Var.i || i2 != bq3Var.s) {
                    return;
                }
                if (!z2) {
                    bq3Var.d("speech model download failed");
                    return;
                }
                if (bq3Var.o != null) {
                    if (!DictationAsr.P() && (str2 = bq3Var.p) != null && (lo3Var = bq3Var.o.h) != null && ((lo3Var2 = (lo3) bq3Var.q.get(str2)) == null || lo3Var.c >= lo3Var2.c)) {
                        bq3Var.q.put(bq3Var.p, lo3Var);
                    }
                    bq3Var.o.p = true;
                }
                lo3 lo3Var3 = !DictationAsr.P() ? (lo3) bq3Var.q.get(str3) : null;
                bq3Var.p = str3;
                mo3 mo3Var = new mo3(bq3Var.l, oh2Var2, lo3Var3, new ug(bq3Var, i2, oh2Var2, (byte) 4));
                bq3Var.o = mo3Var;
                mo3Var.t = DictationAsr.z(bq3Var.b, bq3Var.c, null);
                if (lo3Var3 != null) {
                    StringBuilder p = qp8.p("Dictation: tinyasr: restored ", str3, " (");
                    p.append(lo3Var3.a.length());
                    p.append(" chars) from ");
                    p.append(lo3Var3.c / 32);
                    p.append(" ms");
                    qe4.b(p.toString());
                }
                mo3 mo3Var2 = bq3Var.o;
                int i3 = lo3Var3 != null ? lo3Var3.c : 0;
                mo3Var2.getClass();
                new Thread(new w03((Object) mo3Var2, i3, (byte) 2), "DictationAsr").start();
                if (bq3Var.h) {
                    bq3Var.e();
                }
            }
        });
    }

    public final void l(jp3 jp3Var) {
        String str = this.H;
        if (str == null || jp3Var == null || !str.equals(jp3Var.a) || jp3Var.b < 0.6f) {
            return;
        }
        String str2 = this.H;
        ExecutorService executorService = DictationLid.a;
        if (str2 == null || str2.equals(gg7.g1().getString("tinylid_lang", null))) {
            return;
        }
        gg7.g1().edit().putString("tinylid_lang", str2).apply();
    }

    public final void m(String str) {
        io3 j0;
        if (this.i || !this.n || this.l == null || (j0 = DictationAsr.j0(str)) == null) {
            return;
        }
        this.t = false;
        this.f.removeCallbacks(this.I);
        n(str);
        k(new oh2((Object) j0, (Object) str, (Object) this.k, (byte) 10), true);
    }

    public final void n(String str) {
        if (str == null || dp3.i(str, this.C)) {
            return;
        }
        this.C = str;
        this.d.o(str);
    }

    public final void o() {
        String str;
        boolean z;
        final byte b;
        int i;
        long j;
        final byte b2;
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
        dd8.q(str, sb);
        int i2 = 0;
        final byte b3 = 0;
        Handler handler = this.f;
        final byte b4 = 1;
        if (z2) {
            this.L = SystemClock.elapsedRealtime();
            long j2 = 0;
            this.M = 0L;
            handler.post(this.K);
            b(new ud((byte) 10), 500L);
            int i3 = 0;
            while (i3 < 5) {
                final int i4 = i3 + 1;
                String[] strArr = O[i3];
                String str2 = strArr[b3];
                final String str3 = strArr[b4];
                b(new Runnable(this) { // from class: xp3
                    public final /* synthetic */ bq3 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b5 = b3;
                        boolean z3 = true;
                        int i5 = i4;
                        bq3 bq3Var = this.b;
                        switch (b5) {
                            case 0:
                                bq3Var.j = i5;
                                hq3 hq3Var = bq3Var.g;
                                if (hq3Var.f) {
                                    hq3Var.c("superseded");
                                }
                                hq3Var.e = i5;
                                hq3Var.f = true;
                                hq3Var.b = "";
                                hq3Var.c = "";
                                hq3Var.d = false;
                                hq3Var.i("session " + i5 + " begin");
                                qe4.b("Dictation: session " + i5 + " start (simulated)");
                                break;
                            default:
                                hq3 hq3Var2 = bq3Var.g;
                                if (!bq3Var.i) {
                                    if (!hq3Var2.g(i5) && i5 != bq3Var.j) {
                                        z3 = false;
                                    }
                                    dd8.q(z3 ? "" : " (stale, ignored)", loa.n(i5, "Dictation: session ", " no match"));
                                    if (z3) {
                                        hq3Var2.f(i5, "no match");
                                        bq3Var.d.i(hq3Var2.m());
                                        if (bq3Var.h) {
                                            bq3Var.d(null);
                                            break;
                                        }
                                    }
                                }
                                break;
                        }
                    }
                }, i3 == 0 ? j2 : 140L);
                byte b5 = 3;
                if (i3 == 2) {
                    b(new sp3(this, (byte) 3), 60L);
                }
                if (str2.equals("~")) {
                    b(new Runnable(this) { // from class: xp3
                        public final /* synthetic */ bq3 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b52 = b4;
                            boolean z3 = true;
                            int i5 = i4;
                            bq3 bq3Var = this.b;
                            switch (b52) {
                                case 0:
                                    bq3Var.j = i5;
                                    hq3 hq3Var = bq3Var.g;
                                    if (hq3Var.f) {
                                        hq3Var.c("superseded");
                                    }
                                    hq3Var.e = i5;
                                    hq3Var.f = true;
                                    hq3Var.b = "";
                                    hq3Var.c = "";
                                    hq3Var.d = false;
                                    hq3Var.i("session " + i5 + " begin");
                                    qe4.b("Dictation: session " + i5 + " start (simulated)");
                                    break;
                                default:
                                    hq3 hq3Var2 = bq3Var.g;
                                    if (!bq3Var.i) {
                                        if (!hq3Var2.g(i5) && i5 != bq3Var.j) {
                                            z3 = false;
                                        }
                                        dd8.q(z3 ? "" : " (stale, ignored)", loa.n(i5, "Dictation: session ", " no match"));
                                        if (z3) {
                                            hq3Var2.f(i5, "no match");
                                            bq3Var.d.i(hq3Var2.m());
                                            if (bq3Var.h) {
                                                bq3Var.d(null);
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
                    int i5 = b3;
                    while (i5 < length) {
                        String[] split2 = split[i5].split(" ");
                        StringBuilder sb2 = new StringBuilder();
                        int i6 = b3;
                        while (i6 < split2.length) {
                            if (i6 > 0) {
                                sb2.append(c);
                            }
                            sb2.append(split2[i6]);
                            final String sb3 = sb2.toString();
                            if (i3 == b5) {
                                i = length;
                                j = split2[i6].equals("now") ? ws7.W4 : split2[i6].equals("text") ? 800 : split2[i6].equals("word") ? 1100 : split2[i6].equals("pause") ? 1500 : b3;
                            } else {
                                i = length;
                                j = 0;
                            }
                            long length2 = (split2[i6].length() * 24) + j + 170 + ((long) (Math.random() * 60.0d));
                            if (split2[i6].equals("feature") || split2[i6].equals("office")) {
                                final String concat = sb3.substring(0, sb3.length() - split2[i6].length()).concat(split2[i6].equals("feature") ? "feet" : "offers");
                                final byte b6 = 2;
                                b(new Runnable(this) { // from class: rp3
                                    public final /* synthetic */ bq3 b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b7 = b6;
                                        String str4 = concat;
                                        int i7 = i4;
                                        bq3 bq3Var = this.b;
                                        switch (b7) {
                                            case 0:
                                                bq3Var.J = SystemClock.elapsedRealtime() + 400;
                                                bq3Var.g(i7, str4);
                                                break;
                                            case 1:
                                                bq3Var.f(i7, str4);
                                                break;
                                            case 2:
                                                bq3Var.J = SystemClock.elapsedRealtime() + 400;
                                                bq3Var.g(i7, str4);
                                                break;
                                            default:
                                                bq3Var.g(i7, str4);
                                                break;
                                        }
                                    }
                                }, length2);
                                b2 = 3;
                                b(new Runnable(this) { // from class: rp3
                                    public final /* synthetic */ bq3 b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b7 = b2;
                                        String str4 = sb3;
                                        int i7 = i4;
                                        bq3 bq3Var = this.b;
                                        switch (b7) {
                                            case 0:
                                                bq3Var.J = SystemClock.elapsedRealtime() + 400;
                                                bq3Var.g(i7, str4);
                                                break;
                                            case 1:
                                                bq3Var.f(i7, str4);
                                                break;
                                            case 2:
                                                bq3Var.J = SystemClock.elapsedRealtime() + 400;
                                                bq3Var.g(i7, str4);
                                                break;
                                            default:
                                                bq3Var.g(i7, str4);
                                                break;
                                        }
                                    }
                                }, 180L);
                            } else {
                                final byte b7 = 0;
                                b(new Runnable(this) { // from class: rp3
                                    public final /* synthetic */ bq3 b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b72 = b7;
                                        String str4 = sb3;
                                        int i7 = i4;
                                        bq3 bq3Var = this.b;
                                        switch (b72) {
                                            case 0:
                                                bq3Var.J = SystemClock.elapsedRealtime() + 400;
                                                bq3Var.g(i7, str4);
                                                break;
                                            case 1:
                                                bq3Var.f(i7, str4);
                                                break;
                                            case 2:
                                                bq3Var.J = SystemClock.elapsedRealtime() + 400;
                                                bq3Var.g(i7, str4);
                                                break;
                                            default:
                                                bq3Var.g(i7, str4);
                                                break;
                                        }
                                    }
                                }, length2);
                                b2 = 3;
                            }
                            i6++;
                            b5 = b2;
                            length = i;
                            b3 = 0;
                            c = ' ';
                        }
                        b(new ud((byte) 10), 650L);
                        i5++;
                        length = length;
                        b3 = 0;
                        c = ' ';
                    }
                    if (str3.startsWith("!")) {
                        b = 1;
                        str3 = str3.substring(1);
                    } else {
                        b = 1;
                    }
                    b(new Runnable(this) { // from class: rp3
                        public final /* synthetic */ bq3 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b72 = b;
                            String str4 = str3;
                            int i7 = i4;
                            bq3 bq3Var = this.b;
                            switch (b72) {
                                case 0:
                                    bq3Var.J = SystemClock.elapsedRealtime() + 400;
                                    bq3Var.g(i7, str4);
                                    break;
                                case 1:
                                    bq3Var.f(i7, str4);
                                    break;
                                case 2:
                                    bq3Var.J = SystemClock.elapsedRealtime() + 400;
                                    bq3Var.g(i7, str4);
                                    break;
                                default:
                                    bq3Var.g(i7, str4);
                                    break;
                            }
                        }
                    }, 900L);
                }
                i3 = i4;
                b3 = 0;
                c = ' ';
                b4 = 1;
                j2 = 0;
            }
            b(new sp3(this, (byte) 0), 1300L);
            return;
        }
        if (this.l == null) {
            i();
        }
        int i7 = this.b;
        long j3 = this.c;
        Context context = this.a;
        this.k = dp3.f(context, i7, j3);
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
                    io3[] k0 = DictationAsr.k0();
                    int length3 = k0.length;
                    int i8 = 0;
                    while (true) {
                        if (i8 >= length3) {
                            z = false;
                            break;
                        }
                        io3 io3Var = k0[i8];
                        if (DictationAsr.N(io3Var) && DictationAsr.V(io3Var)) {
                            z = true;
                            break;
                        }
                        i8++;
                    }
                    DictationLid.a(context, z, true);
                }
            } else if (context == null) {
                ExecutorService executorService2 = DictationLid.a;
            } else {
                DictationLid.a(context, true, true);
            }
            if (M && DictationAsr.P()) {
                String string = gg7.g1().getString("tinylid_lang", null);
                oh2 z0 = string != null ? DictationAsr.z0(string, this.m) : null;
                if (z0 != null) {
                    this.m = z0;
                }
            } else {
                ArrayList h = dp3.h(context);
                int size = h.size();
                oh2 oh2Var = null;
                while (i2 < size) {
                    Object obj = h.get(i2);
                    i2++;
                    String language = Locale.forLanguageTag((String) obj).getLanguage();
                    if (!TextUtils.isEmpty(language) && (oh2Var = DictationAsr.z0(language, this.m)) != null) {
                        break;
                    }
                }
                if (oh2Var == null) {
                    ExecutorService executorService3 = DictationLid.a;
                    String string2 = gg7.g1().getString("tinylid_lang", null);
                    if (string2 != null) {
                        oh2Var = DictationAsr.z0(string2, this.m);
                    }
                }
                if (oh2Var == null) {
                    oh2Var = new oh2(r2.b, (Object) this.m.o(), this.m.d, (byte) 10);
                }
                this.m = oh2Var;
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
        sb4.append(gg7.g1().getString("tinylid_lang", null));
        sb4.append(")");
        qe4.b(sb4.toString());
        if (!this.t || !M || DictationAsr.S((io3) this.m.b) || DictationAsr.N((io3) this.m.b)) {
            j(this.m);
        } else {
            dd8.q(((io3) this.m.b).a, new StringBuilder("Dictation: tinyasr: waiting for tinylid before downloading "));
        }
    }

    public final void p() {
        oh2 h;
        oo3 oo3Var;
        if (this.i) {
            return;
        }
        this.h = true;
        qe4.b("Dictation: stop requested (session " + this.j + ")");
        if (this.e) {
            Handler handler = this.f;
            handler.removeCallbacksAndMessages(null);
            this.g.f(this.j, "stop");
            this.d.i(this.g.m());
            handler.postDelayed(new sp3(this, (byte) 2), 350L);
            return;
        }
        if (!this.n) {
            d(null);
            return;
        }
        final boolean z = this.w;
        final jp3 n = DictationLid.n(0.0f, this.G);
        boolean z2 = !z || (n != null && n.b < 0.8f);
        if (!this.t || !z2 || this.x || DictationLid.c == 0 || (oo3Var = this.l) == null) {
            if (z) {
                l(n);
            }
            if (this.u || (h = h()) == null) {
                e();
                return;
            }
            oo3 oo3Var2 = this.l;
            if (oo3Var2 != null) {
                oo3Var2.d();
            }
            n(h.o());
            j(h);
            return;
        }
        this.x = true;
        final int i = this.s;
        oo3Var.d();
        oo3 oo3Var3 = this.l;
        final byte[] b = oo3Var3.b(0, oo3Var3.c());
        final tp3 tp3Var = new tp3(i, this, z);
        final int i2 = this.u ? 500 : 1000;
        if (this.G != null) {
            DictationLid.a.execute(new jf3(b, new yjf() { // from class: up3
                @Override // yjf
                public final void a(Object obj) {
                    Integer num = (Integer) obj;
                    bq3 bq3Var = bq3.this;
                    if (bq3Var.i) {
                        return;
                    }
                    if (i == bq3Var.s) {
                        if (z && num.intValue() - bq3Var.E < 1000) {
                            bq3Var.l(n);
                            bq3Var.e();
                            return;
                        }
                        int intValue = num.intValue();
                        int i3 = bq3Var.E;
                        tp3 tp3Var2 = tp3Var;
                        if (intValue <= i3) {
                            tp3Var2.d(i3, 0L, bq3Var.G);
                        } else {
                            DictationLid.j(i2, tp3Var2, bq3Var.a(), b);
                        }
                    }
                }
            }, (byte) 21));
        } else {
            DictationLid.j(i2, tp3Var, a(), b);
        }
    }
}
