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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class qr3 {
    public static final int[] N = {1000, 2000, 5000, 10000};
    public static final String[][] O = {new String[]{"hey guys how are you", "Hey guys, how are you?"}, new String[]{"what do you think about this new feature | I recorded it this morning on my way to the office", "!I recorded it this morning on my way to the office."}, new String[]{"~", ""}, new String[]{"I think dictation looks really nice now and the text keeps every word even when I pause for a while", "I think dictation looks really nice now, and the text keeps every word even when I pause for a while."}, new String[]{"let's test it a bit more | then ship it to everyone this week if nobody finds a problem", "!Then ship it to everyone this week if nobody finds a problem."}};
    public boolean A;
    public dq3 B;
    public String C;
    public int D;
    public int E;
    public long F;
    public float[] G;
    public String H;
    public final or3 I;
    public long J;
    public final or3 K;
    public long L;
    public long M;
    public final Context a;
    public final int b;
    public final long c;
    public final pr3 d;
    public final boolean e;
    public final Handler f = new Handler(Looper.getMainLooper());
    public final wr3 g;
    public boolean h;
    public boolean i;
    public int j;
    public ArrayList k;
    public dq3 l;
    public bl2 m;
    public boolean n;
    public bq3 o;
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

    public qr3(Context context, int i, long j, boolean z, pr3 pr3Var) {
        wr3 wr3Var = new wr3();
        this.g = wr3Var;
        this.k = new ArrayList();
        this.q = new HashMap();
        this.r = "";
        this.I = new or3(this, (byte) 0);
        this.K = new or3(this, (byte) 1);
        this.a = context.getApplicationContext();
        this.b = i;
        this.c = j;
        this.e = z;
        this.d = pr3Var;
        wr3Var.g = new hc3((byte) 28);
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
        this.f.postAtTime(new zg3(this, runnable, (byte) 22), SystemClock.uptimeMillis() + this.M);
    }

    public final void c() {
        this.i = true;
        this.f.removeCallbacksAndMessages(null);
        bq3 bq3Var = this.o;
        if (bq3Var != null) {
            bq3Var.p = true;
        }
        dq3 dq3Var = this.l;
        if (dq3Var != null) {
            dq3Var.d();
            this.l = null;
        }
    }

    public final void d(String str) {
        if (this.i) {
            return;
        }
        this.i = true;
        this.f.removeCallbacksAndMessages(null);
        bq3 bq3Var = this.o;
        if (bq3Var != null) {
            bq3Var.p = true;
        }
        dq3 dq3Var = this.l;
        if (dq3Var != null) {
            dq3Var.d();
            this.l = null;
        }
        String m = this.n ? this.r : this.g.m();
        StringBuilder p = vs8.p("Dictation: finish error=", str, " sessions=");
        p.append(this.j);
        p.append(" chars=");
        p.append(m.length());
        tg4.b(p.toString());
        this.d.g(m, str);
    }

    public final void e() {
        bq3 bq3Var = this.o;
        if (bq3Var != null) {
            bq3Var.s = new hr3(this, (byte) 1);
            bq3Var.o = true;
            return;
        }
        dq3 dq3Var = this.l;
        if (dq3Var != null) {
            dq3Var.d();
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
        wr3 wr3Var = this.g;
        boolean g = wr3Var.g(i);
        StringBuilder m = emb.m(i, "Dictation: session ", " final ");
        m.append(wr3.b(str));
        g59.r(g ? "" : " (stale)", m);
        if (g) {
            if (wr3Var.g(i)) {
                String m2 = wr3Var.m();
                String trim = str.trim();
                if (!trim.isEmpty()) {
                    ArrayList n = wr3.n(trim);
                    ArrayList n2 = wr3.n(wr3Var.b);
                    if (n2.isEmpty() || !wr3.l(n, n2, Math.min(3, n2.size()))) {
                        wr3Var.a(trim, wr3Var.d);
                    } else {
                        wr3Var.b = "";
                        wr3Var.c = trim;
                    }
                }
                wr3Var.c("final");
                z = !m2.equals(wr3Var.m());
            } else {
                StringBuilder m3 = emb.m(i, "session ", " STALE final ignored (current ");
                m3.append(wr3Var.e);
                m3.append(", open ");
                m3.append(wr3Var.f);
                m3.append("): ");
                m3.append(wr3.b(str));
                wr3Var.i(m3.toString());
                z = false;
            }
            if (z) {
                this.d.m(wr3Var.m());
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
        wr3 wr3Var = this.g;
        boolean z = false;
        if (wr3Var.g(i)) {
            String m = wr3Var.m();
            String trim = str.trim();
            if (!str.isEmpty() && Character.isWhitespace(str.charAt(0))) {
                z = true;
            }
            wr3Var.a(trim, z);
            z = !m.equals(wr3Var.m());
        } else {
            StringBuilder m2 = emb.m(i, "session ", " STALE partial ignored (current ");
            m2.append(wr3Var.e);
            m2.append(", open ");
            m2.append(wr3Var.f);
            m2.append("): ");
            m2.append(wr3.b(str));
            wr3Var.i(m2.toString());
        }
        if (!z || this.h) {
            return;
        }
        this.d.m(wr3Var.m());
    }

    public final bl2 h() {
        xp3 j0;
        ArrayList h = sq3.h(this.a);
        int size = h.size();
        int i = 0;
        while (i < size) {
            Object obj = h.get(i);
            i++;
            String language = Locale.forLanguageTag((String) obj).getLanguage();
            if (!TextUtils.isEmpty(language) && (j0 = DictationAsr.j0(language)) != null) {
                return new bl2((Object) j0, (Object) language, (Object) this.k, (byte) 8);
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
        dq3 dq3Var = this.B;
        if (dq3Var != null) {
            this.l = dq3Var;
            dq3Var.g = new lr3(this, (byte) 0);
            this.m = DictationAsr.w0(sq3.f(this.a, this.b, this.c));
            return;
        }
        bl2 w0 = DictationAsr.w0(sq3.f(this.a, this.b, this.c));
        this.m = w0;
        if (w0 != null) {
            dq3 dq3Var2 = new dq3();
            this.l = dq3Var2;
            lr3 lr3Var = new lr3(this, (byte) 1);
            try {
                AudioRecord audioRecord2 = new AudioRecord(6, ee1.AUDIO_CONTENT_SAMPLING_RATE, 16, 2, Math.max(AudioRecord.getMinBufferSize(ee1.AUDIO_CONTENT_SAMPLING_RATE, 16, 2), 12800));
                dq3Var2.e = audioRecord2;
                state = audioRecord2.getState();
                audioRecord = dq3Var2.e;
            } catch (Exception e) {
                tg4.e("Dictation: audio capture", e);
                AudioRecord audioRecord3 = dq3Var2.e;
                if (audioRecord3 != null) {
                    audioRecord3.release();
                }
                dq3Var2.e = null;
            }
            if (state != 1) {
                audioRecord.release();
                dq3Var2.e = null;
                tg4.b("Dictation: own audio capture unavailable");
                this.l = null;
                return;
            }
            audioRecord.startRecording();
            Thread thread = new Thread(new zg3(dq3Var2, lr3Var, (byte) 17), "DictationAudio");
            dq3Var2.f = thread;
            thread.start();
        }
    }

    public final void j(bl2 bl2Var) {
        k(bl2Var, this.A);
    }

    public final void k(final bl2 bl2Var, boolean z) {
        this.u = true;
        final int i = this.s + 1;
        this.s = i;
        this.m = bl2Var;
        final String str = ((xp3) bl2Var.b).a + ":" + ((String) bl2Var.c);
        DictationAsr.O0((xp3) bl2Var.b, z, new yp3() { // from class: fr3
            @Override // yp3
            public final void a(boolean z2) {
                String str2;
                aq3 aq3Var;
                aq3 aq3Var2;
                qr3 qr3Var = qr3.this;
                int i2 = i;
                String str3 = str;
                bl2 bl2Var2 = bl2Var;
                if (qr3Var.i || i2 != qr3Var.s) {
                    return;
                }
                if (!z2) {
                    qr3Var.d("speech model download failed");
                    return;
                }
                if (qr3Var.o != null) {
                    if (!DictationAsr.P() && (str2 = qr3Var.p) != null && (aq3Var = qr3Var.o.h) != null && ((aq3Var2 = (aq3) qr3Var.q.get(str2)) == null || aq3Var.c >= aq3Var2.c)) {
                        qr3Var.q.put(qr3Var.p, aq3Var);
                    }
                    qr3Var.o.p = true;
                }
                aq3 aq3Var3 = !DictationAsr.P() ? (aq3) qr3Var.q.get(str3) : null;
                qr3Var.p = str3;
                bq3 bq3Var = new bq3(qr3Var.l, bl2Var2, aq3Var3, new tg(qr3Var, i2, bl2Var2, (byte) 4));
                qr3Var.o = bq3Var;
                bq3Var.t = DictationAsr.z(qr3Var.b, qr3Var.c, null);
                if (aq3Var3 != null) {
                    StringBuilder p = vs8.p("Dictation: tinyasr: restored ", str3, " (");
                    p.append(aq3Var3.a.length());
                    p.append(" chars) from ");
                    p.append(aq3Var3.c / 32);
                    p.append(" ms");
                    tg4.b(p.toString());
                }
                bq3 bq3Var2 = qr3Var.o;
                int i3 = aq3Var3 != null ? aq3Var3.c : 0;
                bq3Var2.getClass();
                new Thread(new k23((Object) bq3Var2, i3, (byte) 2), "DictationAsr").start();
                if (qr3Var.h) {
                    qr3Var.e();
                }
            }
        });
    }

    public final void l(yq3 yq3Var) {
        String str = this.H;
        if (str == null || yq3Var == null || !str.equals(yq3Var.a) || yq3Var.b < 0.6f) {
            return;
        }
        String str2 = this.H;
        ExecutorService executorService = DictationLid.a;
        if (str2 == null || str2.equals(gj7.g1().getString("tinylid_lang", null))) {
            return;
        }
        gj7.g1().edit().putString("tinylid_lang", str2).apply();
    }

    public final void m(String str) {
        xp3 j0;
        if (this.i || !this.n || this.l == null || (j0 = DictationAsr.j0(str)) == null) {
            return;
        }
        this.t = false;
        this.f.removeCallbacks(this.I);
        n(str);
        k(new bl2((Object) j0, (Object) str, (Object) this.k, (byte) 8), true);
    }

    public final void n(String str) {
        if (str == null || sq3.i(str, this.C)) {
            return;
        }
        this.C = str;
        this.d.U(str);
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
        g59.r(str, sb);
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
                b(new Runnable(this) { // from class: mr3
                    public final /* synthetic */ qr3 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b6 = b4;
                        boolean z3 = true;
                        int i3 = i2;
                        qr3 qr3Var = this.b;
                        switch (b6) {
                            case 0:
                                qr3Var.j = i3;
                                wr3 wr3Var = qr3Var.g;
                                if (wr3Var.f) {
                                    wr3Var.c("superseded");
                                }
                                wr3Var.e = i3;
                                wr3Var.f = true;
                                wr3Var.b = "";
                                wr3Var.c = "";
                                wr3Var.d = false;
                                wr3Var.i("session " + i3 + " begin");
                                tg4.b("Dictation: session " + i3 + " start (simulated)");
                                break;
                            default:
                                wr3 wr3Var2 = qr3Var.g;
                                if (!qr3Var.i) {
                                    if (!wr3Var2.g(i3) && i3 != qr3Var.j) {
                                        z3 = false;
                                    }
                                    g59.r(z3 ? "" : " (stale, ignored)", emb.m(i3, "Dictation: session ", " no match"));
                                    if (z3) {
                                        wr3Var2.f(i3, "no match");
                                        qr3Var.d.m(wr3Var2.m());
                                        if (qr3Var.h) {
                                            qr3Var.d(null);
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
                    b(new hr3(this, (byte) 3), 60L);
                }
                if (str2.equals("~")) {
                    b(new Runnable(this) { // from class: mr3
                        public final /* synthetic */ qr3 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b62 = b5;
                            boolean z3 = true;
                            int i3 = i2;
                            qr3 qr3Var = this.b;
                            switch (b62) {
                                case 0:
                                    qr3Var.j = i3;
                                    wr3 wr3Var = qr3Var.g;
                                    if (wr3Var.f) {
                                        wr3Var.c("superseded");
                                    }
                                    wr3Var.e = i3;
                                    wr3Var.f = true;
                                    wr3Var.b = "";
                                    wr3Var.c = "";
                                    wr3Var.d = false;
                                    wr3Var.i("session " + i3 + " begin");
                                    tg4.b("Dictation: session " + i3 + " start (simulated)");
                                    break;
                                default:
                                    wr3 wr3Var2 = qr3Var.g;
                                    if (!qr3Var.i) {
                                        if (!wr3Var2.g(i3) && i3 != qr3Var.j) {
                                            z3 = false;
                                        }
                                        g59.r(z3 ? "" : " (stale, ignored)", emb.m(i3, "Dictation: session ", " no match"));
                                        if (z3) {
                                            wr3Var2.f(i3, "no match");
                                            qr3Var.d.m(wr3Var2.m());
                                            if (qr3Var.h) {
                                                qr3Var.d(null);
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
                                b(new Runnable(this) { // from class: gr3
                                    public final /* synthetic */ qr3 b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b8 = b7;
                                        String str4 = sb3;
                                        int i5 = i2;
                                        qr3 qr3Var = this.b;
                                        switch (b8) {
                                            case 0:
                                                qr3Var.J = SystemClock.elapsedRealtime() + 400;
                                                qr3Var.g(i5, str4);
                                                break;
                                            case 1:
                                                qr3Var.f(i5, str4);
                                                break;
                                            case 2:
                                                qr3Var.J = SystemClock.elapsedRealtime() + 400;
                                                qr3Var.g(i5, str4);
                                                break;
                                            default:
                                                qr3Var.g(i5, str4);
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
                            b(new Runnable(this) { // from class: gr3
                                public final /* synthetic */ qr3 b;

                                {
                                    this.b = this;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b82 = b8;
                                    String str4 = concat;
                                    int i5 = i2;
                                    qr3 qr3Var = this.b;
                                    switch (b82) {
                                        case 0:
                                            qr3Var.J = SystemClock.elapsedRealtime() + 400;
                                            qr3Var.g(i5, str4);
                                            break;
                                        case 1:
                                            qr3Var.f(i5, str4);
                                            break;
                                        case 2:
                                            qr3Var.J = SystemClock.elapsedRealtime() + 400;
                                            qr3Var.g(i5, str4);
                                            break;
                                        default:
                                            qr3Var.g(i5, str4);
                                            break;
                                    }
                                }
                            }, length2);
                            b3 = 3;
                            b(new Runnable(this) { // from class: gr3
                                public final /* synthetic */ qr3 b;

                                {
                                    this.b = this;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b82 = b3;
                                    String str4 = sb3;
                                    int i5 = i2;
                                    qr3 qr3Var = this.b;
                                    switch (b82) {
                                        case 0:
                                            qr3Var.J = SystemClock.elapsedRealtime() + 400;
                                            qr3Var.g(i5, str4);
                                            break;
                                        case 1:
                                            qr3Var.f(i5, str4);
                                            break;
                                        case 2:
                                            qr3Var.J = SystemClock.elapsedRealtime() + 400;
                                            qr3Var.g(i5, str4);
                                            break;
                                        default:
                                            qr3Var.g(i5, str4);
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
                    b(new Runnable(this) { // from class: gr3
                        public final /* synthetic */ qr3 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b82 = b;
                            String str4 = str3;
                            int i5 = i2;
                            qr3 qr3Var = this.b;
                            switch (b82) {
                                case 0:
                                    qr3Var.J = SystemClock.elapsedRealtime() + 400;
                                    qr3Var.g(i5, str4);
                                    break;
                                case 1:
                                    qr3Var.f(i5, str4);
                                    break;
                                case 2:
                                    qr3Var.J = SystemClock.elapsedRealtime() + 400;
                                    qr3Var.g(i5, str4);
                                    break;
                                default:
                                    qr3Var.g(i5, str4);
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
            b(new hr3(this, (byte) 0), 1300L);
            return;
        }
        int i5 = 0;
        if (this.l == null) {
            i();
        }
        int i6 = this.b;
        long j3 = this.c;
        Context context = this.a;
        this.k = sq3.f(context, i6, j3);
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
                    xp3[] k0 = DictationAsr.k0();
                    int length3 = k0.length;
                    int i7 = 0;
                    while (true) {
                        if (i7 >= length3) {
                            z = false;
                            break;
                        }
                        xp3 xp3Var = k0[i7];
                        if (DictationAsr.N(xp3Var) && DictationAsr.V(xp3Var)) {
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
                String string = gj7.g1().getString("tinylid_lang", null);
                bl2 z0 = string != null ? DictationAsr.z0(string, this.m) : null;
                if (z0 != null) {
                    this.m = z0;
                }
            } else {
                ArrayList h = sq3.h(context);
                int size = h.size();
                bl2 bl2Var = null;
                while (i5 < size) {
                    Object obj = h.get(i5);
                    i5++;
                    String language = Locale.forLanguageTag((String) obj).getLanguage();
                    if (!TextUtils.isEmpty(language) && (bl2Var = DictationAsr.z0(language, this.m)) != null) {
                        break;
                    }
                }
                if (bl2Var == null) {
                    ExecutorService executorService3 = DictationLid.a;
                    String string2 = gj7.g1().getString("tinylid_lang", null);
                    if (string2 != null) {
                        bl2Var = DictationAsr.z0(string2, this.m);
                    }
                }
                if (bl2Var == null) {
                    bl2Var = new bl2(r2.b, (Object) this.m.o(), this.m.d, (byte) 8);
                }
                this.m = bl2Var;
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
        sb4.append(gj7.g1().getString("tinylid_lang", null));
        sb4.append(")");
        tg4.b(sb4.toString());
        if (!this.t || !M || DictationAsr.S((xp3) this.m.b) || DictationAsr.N((xp3) this.m.b)) {
            j(this.m);
        } else {
            g59.r(((xp3) this.m.b).a, new StringBuilder("Dictation: tinyasr: waiting for tinylid before downloading "));
        }
    }

    public final void p() {
        bl2 h;
        dq3 dq3Var;
        if (this.i) {
            return;
        }
        this.h = true;
        tg4.b("Dictation: stop requested (session " + this.j + ")");
        if (this.e) {
            Handler handler = this.f;
            handler.removeCallbacksAndMessages(null);
            this.g.f(this.j, "stop");
            this.d.m(this.g.m());
            handler.postDelayed(new hr3(this, (byte) 2), 350L);
            return;
        }
        if (!this.n) {
            d(null);
            return;
        }
        final boolean z = this.w;
        final yq3 n = DictationLid.n(0.0f, this.G);
        boolean z2 = !z || (n != null && n.b < 0.8f);
        if (!this.t || !z2 || this.x || DictationLid.c == 0 || (dq3Var = this.l) == null) {
            if (z) {
                l(n);
            }
            if (this.u || (h = h()) == null) {
                e();
                return;
            }
            dq3 dq3Var2 = this.l;
            if (dq3Var2 != null) {
                dq3Var2.d();
            }
            n(h.o());
            j(h);
            return;
        }
        this.x = true;
        final int i = this.s;
        dq3Var.d();
        dq3 dq3Var3 = this.l;
        final byte[] b = dq3Var3.b(0, dq3Var3.c());
        final ir3 ir3Var = new ir3(i, this, z);
        final int i2 = this.u ? 500 : 1000;
        if (this.G != null) {
            DictationLid.a.execute(new zg3(b, new d8f() { // from class: jr3
                @Override // d8f
                public final void a(Object obj) {
                    Integer num = (Integer) obj;
                    qr3 qr3Var = qr3.this;
                    if (qr3Var.i) {
                        return;
                    }
                    if (i == qr3Var.s) {
                        if (z && num.intValue() - qr3Var.E < 1000) {
                            qr3Var.l(n);
                            qr3Var.e();
                            return;
                        }
                        int intValue = num.intValue();
                        int i3 = qr3Var.E;
                        ir3 ir3Var2 = ir3Var;
                        if (intValue <= i3) {
                            ir3Var2.d(i3, 0L, qr3Var.G);
                        } else {
                            DictationLid.j(i2, ir3Var2, qr3Var.a(), b);
                        }
                    }
                }
            }, (byte) 21));
        } else {
            DictationLid.j(i2, ir3Var, a(), b);
        }
    }
}
