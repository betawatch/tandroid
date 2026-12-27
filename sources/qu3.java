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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class qu3 {
    public static final int[] N = {1000, 2000, 5000, 10000};
    public static final String[][] O = {new String[]{"hey guys how are you", "Hey guys, how are you?"}, new String[]{"what do you think about this new feature | I recorded it this morning on my way to the office", "!I recorded it this morning on my way to the office."}, new String[]{"~", ""}, new String[]{"I think dictation looks really nice now and the text keeps every word even when I pause for a while", "I think dictation looks really nice now, and the text keeps every word even when I pause for a while."}, new String[]{"let's test it a bit more | then ship it to everyone this week if nobody finds a problem", "!Then ship it to everyone this week if nobody finds a problem."}};
    public boolean A;
    public dt3 B;
    public String C;
    public int D;
    public int E;
    public long F;
    public float[] G;
    public String H;
    public final ou3 I;
    public long J;
    public final ou3 K;
    public long L;
    public long M;
    public final Context a;
    public final int b;
    public final long c;
    public final pu3 d;
    public final boolean e;
    public final Handler f = new Handler(Looper.getMainLooper());
    public final wu3 g;
    public boolean h;
    public boolean i;
    public int j;
    public ArrayList k;
    public dt3 l;
    public s63 m;
    public boolean n;
    public bt3 o;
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

    public qu3(Context context, int i, long j, boolean z, pu3 pu3Var) {
        wu3 wu3Var = new wu3();
        this.g = wu3Var;
        this.k = new ArrayList();
        this.q = new HashMap();
        this.r = "";
        this.I = new ou3(this, (byte) 0);
        this.K = new ou3(this, (byte) 1);
        this.a = context.getApplicationContext();
        this.b = i;
        this.c = j;
        this.e = z;
        this.d = pu3Var;
        wu3Var.g = new df3((byte) 28);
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
        this.f.postAtTime(new tj3(this, runnable, (byte) 22), SystemClock.uptimeMillis() + this.M);
    }

    public final void c() {
        this.i = true;
        this.f.removeCallbacksAndMessages(null);
        bt3 bt3Var = this.o;
        if (bt3Var != null) {
            bt3Var.p = true;
        }
        dt3 dt3Var = this.l;
        if (dt3Var != null) {
            dt3Var.d();
            this.l = null;
        }
    }

    public final void d(String str) {
        if (this.i) {
            return;
        }
        this.i = true;
        this.f.removeCallbacksAndMessages(null);
        bt3 bt3Var = this.o;
        if (bt3Var != null) {
            bt3Var.p = true;
        }
        dt3 dt3Var = this.l;
        if (dt3Var != null) {
            dt3Var.d();
            this.l = null;
        }
        String m = this.n ? this.r : this.g.m();
        StringBuilder p = g09.p("Dictation: finish error=", str, " sessions=");
        p.append(this.j);
        p.append(" chars=");
        p.append(m.length());
        lk4.b(p.toString());
        this.d.e(m, str);
    }

    public final void e() {
        bt3 bt3Var = this.o;
        if (bt3Var != null) {
            bt3Var.s = new hu3(this, (byte) 1);
            bt3Var.o = true;
            return;
        }
        dt3 dt3Var = this.l;
        if (dt3Var != null) {
            dt3Var.d();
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
        wu3 wu3Var = this.g;
        boolean g = wu3Var.g(i);
        StringBuilder l = uwb.l(i, "Dictation: session ", " final ");
        l.append(wu3.b(str));
        dd9.r(g ? "" : " (stale)", l);
        if (g) {
            if (wu3Var.g(i)) {
                String m = wu3Var.m();
                String trim = str.trim();
                if (!trim.isEmpty()) {
                    ArrayList n = wu3.n(trim);
                    ArrayList n2 = wu3.n(wu3Var.b);
                    if (n2.isEmpty() || !wu3.l(n, n2, Math.min(3, n2.size()))) {
                        wu3Var.a(trim, wu3Var.d);
                    } else {
                        wu3Var.b = "";
                        wu3Var.c = trim;
                    }
                }
                wu3Var.c("final");
                z = !m.equals(wu3Var.m());
            } else {
                StringBuilder l2 = uwb.l(i, "session ", " STALE final ignored (current ");
                l2.append(wu3Var.e);
                l2.append(", open ");
                l2.append(wu3Var.f);
                l2.append("): ");
                l2.append(wu3.b(str));
                wu3Var.i(l2.toString());
                z = false;
            }
            if (z) {
                this.d.i(wu3Var.m());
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
        wu3 wu3Var = this.g;
        boolean z = false;
        if (wu3Var.g(i)) {
            String m = wu3Var.m();
            String trim = str.trim();
            if (!str.isEmpty() && Character.isWhitespace(str.charAt(0))) {
                z = true;
            }
            wu3Var.a(trim, z);
            z = !m.equals(wu3Var.m());
        } else {
            StringBuilder l = uwb.l(i, "session ", " STALE partial ignored (current ");
            l.append(wu3Var.e);
            l.append(", open ");
            l.append(wu3Var.f);
            l.append("): ");
            l.append(wu3.b(str));
            wu3Var.i(l.toString());
        }
        if (!z || this.h) {
            return;
        }
        this.d.i(wu3Var.m());
    }

    public final s63 h() {
        xs3 j0;
        ArrayList h = st3.h(this.a);
        int size = h.size();
        int i = 0;
        while (i < size) {
            Object obj = h.get(i);
            i++;
            String language = Locale.forLanguageTag((String) obj).getLanguage();
            if (!TextUtils.isEmpty(language) && (j0 = DictationAsr.j0(language)) != null) {
                return new s63((Object) j0, (Object) language, (Object) this.k, (byte) 5);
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
        dt3 dt3Var = this.B;
        if (dt3Var != null) {
            this.l = dt3Var;
            dt3Var.g = new lu3(this, (byte) 0);
            this.m = DictationAsr.w0(st3.f(this.a, this.b, this.c));
            return;
        }
        s63 w0 = DictationAsr.w0(st3.f(this.a, this.b, this.c));
        this.m = w0;
        if (w0 != null) {
            dt3 dt3Var2 = new dt3();
            this.l = dt3Var2;
            lu3 lu3Var = new lu3(this, (byte) 1);
            try {
                AudioRecord audioRecord2 = new AudioRecord(6, mf1.AUDIO_CONTENT_SAMPLING_RATE, 16, 2, Math.max(AudioRecord.getMinBufferSize(mf1.AUDIO_CONTENT_SAMPLING_RATE, 16, 2), 12800));
                dt3Var2.e = audioRecord2;
                state = audioRecord2.getState();
                audioRecord = dt3Var2.e;
            } catch (Exception e) {
                lk4.e("Dictation: audio capture", e);
                AudioRecord audioRecord3 = dt3Var2.e;
                if (audioRecord3 != null) {
                    audioRecord3.release();
                }
                dt3Var2.e = null;
            }
            if (state != 1) {
                audioRecord.release();
                dt3Var2.e = null;
                lk4.b("Dictation: own audio capture unavailable");
                this.l = null;
                return;
            }
            audioRecord.startRecording();
            Thread thread = new Thread(new tj3(dt3Var2, lu3Var, (byte) 17), "DictationAudio");
            dt3Var2.f = thread;
            thread.start();
        }
    }

    public final void j(s63 s63Var) {
        k(s63Var, this.A);
    }

    public final void k(final s63 s63Var, boolean z) {
        this.u = true;
        final int i = this.s + 1;
        this.s = i;
        this.m = s63Var;
        final String str = ((xs3) s63Var.b).a + ":" + ((String) s63Var.c);
        DictationAsr.O0((xs3) s63Var.b, z, new ys3() { // from class: fu3
            @Override // ys3
            public final void a(boolean z2) {
                String str2;
                at3 at3Var;
                at3 at3Var2;
                qu3 qu3Var = qu3.this;
                int i2 = i;
                String str3 = str;
                s63 s63Var2 = s63Var;
                if (qu3Var.i || i2 != qu3Var.s) {
                    return;
                }
                if (!z2) {
                    qu3Var.d("speech model download failed");
                    return;
                }
                if (qu3Var.o != null) {
                    if (!DictationAsr.P() && (str2 = qu3Var.p) != null && (at3Var = qu3Var.o.h) != null && ((at3Var2 = (at3) qu3Var.q.get(str2)) == null || at3Var.c >= at3Var2.c)) {
                        qu3Var.q.put(qu3Var.p, at3Var);
                    }
                    qu3Var.o.p = true;
                }
                at3 at3Var3 = !DictationAsr.P() ? (at3) qu3Var.q.get(str3) : null;
                qu3Var.p = str3;
                bt3 bt3Var = new bt3(qu3Var.l, s63Var2, at3Var3, new wg(qu3Var, i2, s63Var2, (byte) 4));
                qu3Var.o = bt3Var;
                bt3Var.t = DictationAsr.z(qu3Var.b, qu3Var.c, null);
                if (at3Var3 != null) {
                    StringBuilder p = g09.p("Dictation: tinyasr: restored ", str3, " (");
                    p.append(at3Var3.a.length());
                    p.append(" chars) from ");
                    p.append(at3Var3.c / 32);
                    p.append(" ms");
                    lk4.b(p.toString());
                }
                bt3 bt3Var2 = qu3Var.o;
                int i3 = at3Var3 != null ? at3Var3.c : 0;
                bt3Var2.getClass();
                new Thread(new e53((Object) bt3Var2, i3, (byte) 2), "DictationAsr").start();
                if (qu3Var.h) {
                    qu3Var.e();
                }
            }
        });
    }

    public final void l(yt3 yt3Var) {
        String str = this.H;
        if (str == null || yt3Var == null || !str.equals(yt3Var.a) || yt3Var.b < 0.6f) {
            return;
        }
        String str2 = this.H;
        ExecutorService executorService = DictationLid.a;
        if (str2 == null || str2.equals(wp7.g1().getString("tinylid_lang", null))) {
            return;
        }
        wp7.g1().edit().putString("tinylid_lang", str2).apply();
    }

    public final void m(String str) {
        xs3 j0;
        if (this.i || !this.n || this.l == null || (j0 = DictationAsr.j0(str)) == null) {
            return;
        }
        this.t = false;
        this.f.removeCallbacks(this.I);
        n(str);
        k(new s63((Object) j0, (Object) str, (Object) this.k, (byte) 5), true);
    }

    public final void n(String str) {
        if (str == null || st3.i(str, this.C)) {
            return;
        }
        this.C = str;
        this.d.m(str);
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
        dd9.r(str, sb);
        int i = 5;
        final byte b4 = 0;
        Handler handler = this.f;
        final byte b5 = 1;
        if (z2) {
            this.L = SystemClock.elapsedRealtime();
            long j2 = 0;
            this.M = 0L;
            handler.post(this.K);
            b(new wd((byte) 10), 500L);
            int i2 = 0;
            while (i2 < i) {
                final int i3 = i2 + 1;
                String[] strArr = O[i2];
                String str2 = strArr[b4];
                final String str3 = strArr[b5];
                b(new Runnable(this) { // from class: mu3
                    public final /* synthetic */ qu3 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b6 = b4;
                        boolean z3 = true;
                        int i4 = i3;
                        qu3 qu3Var = this.b;
                        switch (b6) {
                            case 0:
                                qu3Var.j = i4;
                                wu3 wu3Var = qu3Var.g;
                                if (wu3Var.f) {
                                    wu3Var.c("superseded");
                                }
                                wu3Var.e = i4;
                                wu3Var.f = true;
                                wu3Var.b = "";
                                wu3Var.c = "";
                                wu3Var.d = false;
                                wu3Var.i("session " + i4 + " begin");
                                lk4.b("Dictation: session " + i4 + " start (simulated)");
                                break;
                            default:
                                wu3 wu3Var2 = qu3Var.g;
                                if (!qu3Var.i) {
                                    if (!wu3Var2.g(i4) && i4 != qu3Var.j) {
                                        z3 = false;
                                    }
                                    dd9.r(z3 ? "" : " (stale, ignored)", uwb.l(i4, "Dictation: session ", " no match"));
                                    if (z3) {
                                        wu3Var2.f(i4, "no match");
                                        qu3Var.d.i(wu3Var2.m());
                                        if (qu3Var.h) {
                                            qu3Var.d(null);
                                            break;
                                        }
                                    }
                                }
                                break;
                        }
                    }
                }, i2 == 0 ? j2 : 140L);
                byte b6 = 3;
                if (i2 == 2) {
                    b(new hu3(this, (byte) 3), 60L);
                }
                if (str2.equals("~")) {
                    b(new Runnable(this) { // from class: mu3
                        public final /* synthetic */ qu3 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b62 = b5;
                            boolean z3 = true;
                            int i4 = i3;
                            qu3 qu3Var = this.b;
                            switch (b62) {
                                case 0:
                                    qu3Var.j = i4;
                                    wu3 wu3Var = qu3Var.g;
                                    if (wu3Var.f) {
                                        wu3Var.c("superseded");
                                    }
                                    wu3Var.e = i4;
                                    wu3Var.f = true;
                                    wu3Var.b = "";
                                    wu3Var.c = "";
                                    wu3Var.d = false;
                                    wu3Var.i("session " + i4 + " begin");
                                    lk4.b("Dictation: session " + i4 + " start (simulated)");
                                    break;
                                default:
                                    wu3 wu3Var2 = qu3Var.g;
                                    if (!qu3Var.i) {
                                        if (!wu3Var2.g(i4) && i4 != qu3Var.j) {
                                            z3 = false;
                                        }
                                        dd9.r(z3 ? "" : " (stale, ignored)", uwb.l(i4, "Dictation: session ", " no match"));
                                        if (z3) {
                                            wu3Var2.f(i4, "no match");
                                            qu3Var.d.i(wu3Var2.m());
                                            if (qu3Var.h) {
                                                qu3Var.d(null);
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
                    int i4 = b4;
                    while (i4 < length) {
                        String[] split2 = split[i4].split(" ");
                        StringBuilder sb2 = new StringBuilder();
                        int i5 = b4;
                        while (i5 < split2.length) {
                            if (i5 > 0) {
                                sb2.append(c);
                            }
                            sb2.append(split2[i5]);
                            final String sb3 = sb2.toString();
                            if (i2 == b6) {
                                j = split2[i5].equals("now") ? (byte) 300 : split2[i5].equals("text") ? (byte) 800 : split2[i5].equals("word") ? (byte) 1100 : split2[i5].equals("pause") ? (byte) 1500 : b4;
                            } else {
                                j = 0;
                            }
                            long length2 = (split2[i5].length() * 24) + j + 170 + ((long) (Math.random() * 60.0d));
                            if (split2[i5].equals("feature")) {
                                b2 = b4;
                            } else if (split2[i5].equals("office")) {
                                b2 = 0;
                            } else {
                                final byte b7 = 0;
                                b(new Runnable(this) { // from class: gu3
                                    public final /* synthetic */ qu3 b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b8 = b7;
                                        String str4 = sb3;
                                        int i6 = i3;
                                        qu3 qu3Var = this.b;
                                        switch (b8) {
                                            case 0:
                                                qu3Var.J = SystemClock.elapsedRealtime() + 400;
                                                qu3Var.g(i6, str4);
                                                break;
                                            case 1:
                                                qu3Var.f(i6, str4);
                                                break;
                                            case 2:
                                                qu3Var.J = SystemClock.elapsedRealtime() + 400;
                                                qu3Var.g(i6, str4);
                                                break;
                                            default:
                                                qu3Var.g(i6, str4);
                                                break;
                                        }
                                    }
                                }, length2);
                                b3 = 3;
                                i5++;
                                b6 = b3;
                                b4 = 0;
                                c = ' ';
                            }
                            final String concat = sb3.substring(b2, sb3.length() - split2[i5].length()).concat(split2[i5].equals("feature") ? "feet" : "offers");
                            final byte b8 = 2;
                            b(new Runnable(this) { // from class: gu3
                                public final /* synthetic */ qu3 b;

                                {
                                    this.b = this;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b82 = b8;
                                    String str4 = concat;
                                    int i6 = i3;
                                    qu3 qu3Var = this.b;
                                    switch (b82) {
                                        case 0:
                                            qu3Var.J = SystemClock.elapsedRealtime() + 400;
                                            qu3Var.g(i6, str4);
                                            break;
                                        case 1:
                                            qu3Var.f(i6, str4);
                                            break;
                                        case 2:
                                            qu3Var.J = SystemClock.elapsedRealtime() + 400;
                                            qu3Var.g(i6, str4);
                                            break;
                                        default:
                                            qu3Var.g(i6, str4);
                                            break;
                                    }
                                }
                            }, length2);
                            b3 = 3;
                            b(new Runnable(this) { // from class: gu3
                                public final /* synthetic */ qu3 b;

                                {
                                    this.b = this;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b82 = b3;
                                    String str4 = sb3;
                                    int i6 = i3;
                                    qu3 qu3Var = this.b;
                                    switch (b82) {
                                        case 0:
                                            qu3Var.J = SystemClock.elapsedRealtime() + 400;
                                            qu3Var.g(i6, str4);
                                            break;
                                        case 1:
                                            qu3Var.f(i6, str4);
                                            break;
                                        case 2:
                                            qu3Var.J = SystemClock.elapsedRealtime() + 400;
                                            qu3Var.g(i6, str4);
                                            break;
                                        default:
                                            qu3Var.g(i6, str4);
                                            break;
                                    }
                                }
                            }, 180L);
                            i5++;
                            b6 = b3;
                            b4 = 0;
                            c = ' ';
                        }
                        b(new wd((byte) 10), 650L);
                        i4++;
                        b6 = b6;
                        c = ' ';
                        b4 = 0;
                    }
                    if (str3.startsWith("!")) {
                        b = 1;
                        str3 = str3.substring(1);
                    } else {
                        b = 1;
                    }
                    b(new Runnable(this) { // from class: gu3
                        public final /* synthetic */ qu3 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b82 = b;
                            String str4 = str3;
                            int i6 = i3;
                            qu3 qu3Var = this.b;
                            switch (b82) {
                                case 0:
                                    qu3Var.J = SystemClock.elapsedRealtime() + 400;
                                    qu3Var.g(i6, str4);
                                    break;
                                case 1:
                                    qu3Var.f(i6, str4);
                                    break;
                                case 2:
                                    qu3Var.J = SystemClock.elapsedRealtime() + 400;
                                    qu3Var.g(i6, str4);
                                    break;
                                default:
                                    qu3Var.g(i6, str4);
                                    break;
                            }
                        }
                    }, 900L);
                }
                i2 = i3;
                i = 5;
                b4 = 0;
                c = ' ';
                b5 = 1;
                j2 = 0;
            }
            b(new hu3(this, (byte) 0), 1300L);
            return;
        }
        int i6 = 0;
        if (this.l == null) {
            i();
        }
        int i7 = this.b;
        long j3 = this.c;
        Context context = this.a;
        this.k = st3.f(context, i7, j3);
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
                    xs3[] k0 = DictationAsr.k0();
                    int length3 = k0.length;
                    int i8 = 0;
                    while (true) {
                        if (i8 >= length3) {
                            z = false;
                            break;
                        }
                        xs3 xs3Var = k0[i8];
                        if (DictationAsr.N(xs3Var) && DictationAsr.V(xs3Var)) {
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
                String string = wp7.g1().getString("tinylid_lang", null);
                s63 z0 = string != null ? DictationAsr.z0(string, this.m) : null;
                if (z0 != null) {
                    this.m = z0;
                }
            } else {
                ArrayList h = st3.h(context);
                int size = h.size();
                s63 s63Var = null;
                while (i6 < size) {
                    Object obj = h.get(i6);
                    i6++;
                    String language = Locale.forLanguageTag((String) obj).getLanguage();
                    if (!TextUtils.isEmpty(language) && (s63Var = DictationAsr.z0(language, this.m)) != null) {
                        break;
                    }
                }
                if (s63Var == null) {
                    ExecutorService executorService3 = DictationLid.a;
                    String string2 = wp7.g1().getString("tinylid_lang", null);
                    if (string2 != null) {
                        s63Var = DictationAsr.z0(string2, this.m);
                    }
                }
                if (s63Var == null) {
                    s63Var = new s63(r2.b, (Object) this.m.o(), this.m.d, (byte) 5);
                }
                this.m = s63Var;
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
        sb4.append(wp7.g1().getString("tinylid_lang", null));
        sb4.append(")");
        lk4.b(sb4.toString());
        if (!this.t || !M || DictationAsr.S((xs3) this.m.b) || DictationAsr.N((xs3) this.m.b)) {
            j(this.m);
        } else {
            dd9.r(((xs3) this.m.b).a, new StringBuilder("Dictation: tinyasr: waiting for tinylid before downloading "));
        }
    }

    public final void p() {
        s63 h;
        dt3 dt3Var;
        if (this.i) {
            return;
        }
        this.h = true;
        lk4.b("Dictation: stop requested (session " + this.j + ")");
        if (this.e) {
            Handler handler = this.f;
            handler.removeCallbacksAndMessages(null);
            this.g.f(this.j, "stop");
            this.d.i(this.g.m());
            handler.postDelayed(new hu3(this, (byte) 2), 350L);
            return;
        }
        if (!this.n) {
            d(null);
            return;
        }
        final boolean z = this.w;
        final yt3 n = DictationLid.n(0.0f, this.G);
        boolean z2 = !z || (n != null && n.b < 0.8f);
        if (!this.t || !z2 || this.x || DictationLid.c == 0 || (dt3Var = this.l) == null) {
            if (z) {
                l(n);
            }
            if (this.u || (h = h()) == null) {
                e();
                return;
            }
            dt3 dt3Var2 = this.l;
            if (dt3Var2 != null) {
                dt3Var2.d();
            }
            n(h.o());
            j(h);
            return;
        }
        this.x = true;
        final int i = this.s;
        dt3Var.d();
        dt3 dt3Var3 = this.l;
        final byte[] b = dt3Var3.b(0, dt3Var3.c());
        final iu3 iu3Var = new iu3(i, this, z);
        final int i2 = this.u ? 500 : 1000;
        if (this.G != null) {
            DictationLid.a.execute(new tj3(b, new ege() { // from class: ju3
                @Override // ege
                public final void a(Object obj) {
                    Integer num = (Integer) obj;
                    qu3 qu3Var = qu3.this;
                    if (qu3Var.i) {
                        return;
                    }
                    if (i == qu3Var.s) {
                        if (z && num.intValue() - qu3Var.E < 1000) {
                            qu3Var.l(n);
                            qu3Var.e();
                            return;
                        }
                        int intValue = num.intValue();
                        int i3 = qu3Var.E;
                        iu3 iu3Var2 = iu3Var;
                        if (intValue <= i3) {
                            iu3Var2.f(i3, 0L, qu3Var.G);
                        } else {
                            DictationLid.j(i2, iu3Var2, qu3Var.a(), b);
                        }
                    }
                }
            }, (byte) 21));
        } else {
            DictationLid.j(i2, iu3Var, a(), b);
        }
    }
}
