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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class mq3 {
    public static final int[] M = {1000, 2000, 5000, 10000};
    public static final String[][] N = {new String[]{"hey guys how are you", "Hey guys, how are you?"}, new String[]{"what do you think about this new feature | I recorded it this morning on my way to the office", "!I recorded it this morning on my way to the office."}, new String[]{"~", ""}, new String[]{"I think dictation looks really nice now and the text keeps every word even when I pause for a while", "I think dictation looks really nice now, and the text keeps every word even when I pause for a while."}, new String[]{"let's test it a bit more | then ship it to everyone this week if nobody finds a problem", "!Then ship it to everyone this week if nobody finds a problem."}};
    public boolean A;
    public cp3 B;
    public String C;
    public int D;
    public int E;
    public long F;
    public float[] G;
    public final kq3 H;
    public long I;
    public final kq3 J;
    public long K;
    public long L;
    public final Context a;
    public final int b;
    public final long c;
    public final lq3 d;
    public final boolean e;
    public final Handler f = new Handler(Looper.getMainLooper());
    public final sq3 g;
    public boolean h;
    public boolean i;
    public int j;
    public ArrayList k;
    public cp3 l;
    public xo3 m;
    public boolean n;
    public ap3 o;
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

    public mq3(Context context, int i, long j, boolean z, lq3 lq3Var) {
        sq3 sq3Var = new sq3();
        this.g = sq3Var;
        this.k = new ArrayList();
        this.q = new HashMap();
        this.r = "";
        this.H = new kq3(this, (byte) 0);
        this.J = new kq3(this, (byte) 1);
        this.a = context.getApplicationContext();
        this.b = i;
        this.c = j;
        this.e = z;
        this.d = lq3Var;
        sq3Var.g = new mc3((byte) 23);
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
        xo3 xo3Var = this.m;
        vo3[] vo3VarArr = DictationAsr.a;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        ArrayList arrayList = (ArrayList) xo3Var.d;
        if (arrayList != null) {
            linkedHashSet.addAll(arrayList);
        }
        if (strArr != null) {
            for (String str : strArr) {
                if (!linkedHashSet.contains(str) && DictationAsr.U(str, xo3Var, false, false) != null) {
                    linkedHashSet.add(str);
                }
            }
        }
        return TextUtils.join(",", linkedHashSet);
    }

    public final void b(Runnable runnable, long j) {
        this.L += j;
        this.f.postAtTime(new gg3(this, runnable, (byte) 21), SystemClock.uptimeMillis() + this.L);
    }

    public final void c() {
        this.i = true;
        this.f.removeCallbacksAndMessages(null);
        ap3 ap3Var = this.o;
        if (ap3Var != null) {
            ap3Var.p = true;
        }
        cp3 cp3Var = this.l;
        if (cp3Var != null) {
            cp3Var.d();
            this.l = null;
        }
    }

    public final void d(String str) {
        if (this.i) {
            return;
        }
        this.i = true;
        this.f.removeCallbacksAndMessages(null);
        ap3 ap3Var = this.o;
        if (ap3Var != null) {
            ap3Var.p = true;
        }
        cp3 cp3Var = this.l;
        if (cp3Var != null) {
            cp3Var.d();
            this.l = null;
        }
        String m = this.n ? this.r : this.g.m();
        StringBuilder p = js8.p("Dictation: finish error=", str, " sessions=");
        p.append(this.j);
        p.append(" chars=");
        p.append(m.length());
        mf4.b(p.toString());
        this.d.a(m, str);
    }

    public final void e() {
        ap3 ap3Var = this.o;
        if (ap3Var != null) {
            ap3Var.s = new eq3(this, (byte) 1);
            ap3Var.o = true;
            return;
        }
        cp3 cp3Var = this.l;
        if (cp3Var != null) {
            cp3Var.d();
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
        sq3 sq3Var = this.g;
        boolean g = sq3Var.g(i);
        StringBuilder m = op9.m(i, "Dictation: session ", " final ");
        m.append(sq3.b(str));
        op9.s(g ? "" : " (stale)", m);
        if (g) {
            if (sq3Var.g(i)) {
                String m2 = sq3Var.m();
                String trim = str.trim();
                if (!trim.isEmpty()) {
                    ArrayList n = sq3.n(trim);
                    ArrayList n2 = sq3.n(sq3Var.b);
                    if (n2.isEmpty() || !sq3.l(n, n2, Math.min(3, n2.size()))) {
                        sq3Var.a(trim, sq3Var.d);
                    } else {
                        sq3Var.b = "";
                        sq3Var.c = trim;
                    }
                }
                sq3Var.c("final");
                z = !m2.equals(sq3Var.m());
            } else {
                StringBuilder m3 = op9.m(i, "session ", " STALE final ignored (current ");
                m3.append(sq3Var.e);
                m3.append(", open ");
                m3.append(sq3Var.f);
                m3.append("): ");
                m3.append(sq3.b(str));
                sq3Var.i(m3.toString());
                z = false;
            }
            if (z) {
                this.d.g(sq3Var.m());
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
        sq3 sq3Var = this.g;
        boolean z = false;
        if (sq3Var.g(i)) {
            String m = sq3Var.m();
            String trim = str.trim();
            if (!str.isEmpty() && Character.isWhitespace(str.charAt(0))) {
                z = true;
            }
            sq3Var.a(trim, z);
            z = !m.equals(sq3Var.m());
        } else {
            StringBuilder m2 = op9.m(i, "session ", " STALE partial ignored (current ");
            m2.append(sq3Var.e);
            m2.append(", open ");
            m2.append(sq3Var.f);
            m2.append("): ");
            m2.append(sq3.b(str));
            sq3Var.i(m2.toString());
        }
        if (!z || this.h) {
            return;
        }
        this.d.g(sq3Var.m());
    }

    public final xo3 h() {
        vo3 V;
        ArrayList f = rp3.f(this.a);
        int size = f.size();
        byte b = 0;
        int i = 0;
        while (i < size) {
            Object obj = f.get(i);
            i++;
            String language = Locale.forLanguageTag((String) obj).getLanguage();
            if (!TextUtils.isEmpty(language) && (V = DictationAsr.V(language)) != null) {
                return new xo3(V, language, this.k, b);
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
        cp3 cp3Var = this.B;
        if (cp3Var != null) {
            this.l = cp3Var;
            cp3Var.g = new hq3(this, (byte) 0);
            this.m = DictationAsr.h0(rp3.d(this.a, this.b, this.c));
            return;
        }
        xo3 h0 = DictationAsr.h0(rp3.d(this.a, this.b, this.c));
        this.m = h0;
        if (h0 != null) {
            cp3 cp3Var2 = new cp3();
            this.l = cp3Var2;
            hq3 hq3Var = new hq3(this, (byte) 1);
            byte b = 16;
            try {
                AudioRecord audioRecord2 = new AudioRecord(6, zd1.AUDIO_CONTENT_SAMPLING_RATE, 16, 2, Math.max(AudioRecord.getMinBufferSize(zd1.AUDIO_CONTENT_SAMPLING_RATE, 16, 2), 12800));
                cp3Var2.e = audioRecord2;
                state = audioRecord2.getState();
                audioRecord = cp3Var2.e;
            } catch (Exception e) {
                mf4.e("Dictation: audio capture", e);
                AudioRecord audioRecord3 = cp3Var2.e;
                if (audioRecord3 != null) {
                    audioRecord3.release();
                }
                cp3Var2.e = null;
            }
            if (state != 1) {
                audioRecord.release();
                cp3Var2.e = null;
                mf4.b("Dictation: own audio capture unavailable");
                this.l = null;
                return;
            }
            audioRecord.startRecording();
            Thread thread = new Thread(new gg3(cp3Var2, hq3Var, b), "DictationAudio");
            cp3Var2.f = thread;
            thread.start();
        }
    }

    public final void j(xo3 xo3Var) {
        k(xo3Var, this.A);
    }

    public final void k(final xo3 xo3Var, boolean z) {
        this.u = true;
        final int i = this.s + 1;
        this.s = i;
        this.m = xo3Var;
        final String str = ((vo3) xo3Var.b).a + ":" + ((String) xo3Var.c);
        DictationAsr.x0((vo3) xo3Var.b, z, new wo3() { // from class: cq3
            @Override // wo3
            public final void a(boolean z2) {
                String str2;
                zo3 zo3Var;
                zo3 zo3Var2;
                mq3 mq3Var = mq3.this;
                int i2 = i;
                String str3 = str;
                xo3 xo3Var2 = xo3Var;
                if (mq3Var.i || i2 != mq3Var.s) {
                    return;
                }
                if (!z2) {
                    mq3Var.d("speech model download failed");
                    return;
                }
                if (mq3Var.o != null) {
                    if (!DictationAsr.D() && (str2 = mq3Var.p) != null && (zo3Var = mq3Var.o.h) != null && ((zo3Var2 = (zo3) mq3Var.q.get(str2)) == null || zo3Var.c >= zo3Var2.c)) {
                        mq3Var.q.put(mq3Var.p, zo3Var);
                    }
                    mq3Var.o.p = true;
                }
                zo3 zo3Var3 = !DictationAsr.D() ? (zo3) mq3Var.q.get(str3) : null;
                mq3Var.p = str3;
                mq3Var.o = new ap3(mq3Var.l, xo3Var2, zo3Var3, new wf(mq3Var, i2, xo3Var2, (byte) 4));
                if (zo3Var3 != null) {
                    StringBuilder p = js8.p("Dictation: tinyasr: restored ", str3, " (");
                    p.append(zo3Var3.a.length());
                    p.append(" chars) from ");
                    p.append(zo3Var3.c / 32);
                    p.append(" ms");
                    mf4.b(p.toString());
                }
                ap3 ap3Var = mq3Var.o;
                int i3 = zo3Var3 != null ? zo3Var3.c : 0;
                ap3Var.getClass();
                new Thread(new v23((Object) ap3Var, i3, (byte) 2), "DictationAsr").start();
                if (mq3Var.h) {
                    mq3Var.e();
                }
            }
        });
    }

    public final void l(String str) {
        vo3 V;
        if (this.i || !this.n || this.l == null || (V = DictationAsr.V(str)) == null) {
            return;
        }
        this.t = false;
        this.f.removeCallbacks(this.H);
        m(str);
        k(new xo3((Object) V, (Object) str, (Object) this.k, (byte) 0), true);
    }

    public final void m(String str) {
        if (str == null || rp3.g(str, this.C)) {
            return;
        }
        this.C = str;
        this.d.j(str);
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
        op9.s(str, sb);
        final byte b4 = 0;
        Handler handler = this.f;
        final byte b5 = 1;
        if (z2) {
            this.K = SystemClock.elapsedRealtime();
            long j2 = 0;
            this.L = 0L;
            handler.post(this.J);
            b(new vc((byte) 10), 500L);
            int i = 0;
            while (i < 5) {
                final int i2 = i + 1;
                String[] strArr = N[i];
                String str2 = strArr[b4];
                final String str3 = strArr[b5];
                b(new Runnable(this) { // from class: iq3
                    public final /* synthetic */ mq3 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b6 = b4;
                        boolean z3 = true;
                        int i3 = i2;
                        mq3 mq3Var = this.b;
                        switch (b6) {
                            case 0:
                                mq3Var.j = i3;
                                sq3 sq3Var = mq3Var.g;
                                if (sq3Var.f) {
                                    sq3Var.c("superseded");
                                }
                                sq3Var.e = i3;
                                sq3Var.f = true;
                                sq3Var.b = "";
                                sq3Var.c = "";
                                sq3Var.d = false;
                                sq3Var.i("session " + i3 + " begin");
                                mf4.b("Dictation: session " + i3 + " start (simulated)");
                                break;
                            default:
                                sq3 sq3Var2 = mq3Var.g;
                                if (!mq3Var.i) {
                                    if (!sq3Var2.g(i3) && i3 != mq3Var.j) {
                                        z3 = false;
                                    }
                                    op9.s(z3 ? "" : " (stale, ignored)", op9.m(i3, "Dictation: session ", " no match"));
                                    if (z3) {
                                        sq3Var2.f(i3, "no match");
                                        mq3Var.d.g(sq3Var2.m());
                                        if (mq3Var.h) {
                                            mq3Var.d(null);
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
                    b(new eq3(this, (byte) 3), 60L);
                }
                if (str2.equals("~")) {
                    b(new Runnable(this) { // from class: iq3
                        public final /* synthetic */ mq3 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b62 = b5;
                            boolean z3 = true;
                            int i3 = i2;
                            mq3 mq3Var = this.b;
                            switch (b62) {
                                case 0:
                                    mq3Var.j = i3;
                                    sq3 sq3Var = mq3Var.g;
                                    if (sq3Var.f) {
                                        sq3Var.c("superseded");
                                    }
                                    sq3Var.e = i3;
                                    sq3Var.f = true;
                                    sq3Var.b = "";
                                    sq3Var.c = "";
                                    sq3Var.d = false;
                                    sq3Var.i("session " + i3 + " begin");
                                    mf4.b("Dictation: session " + i3 + " start (simulated)");
                                    break;
                                default:
                                    sq3 sq3Var2 = mq3Var.g;
                                    if (!mq3Var.i) {
                                        if (!sq3Var2.g(i3) && i3 != mq3Var.j) {
                                            z3 = false;
                                        }
                                        op9.s(z3 ? "" : " (stale, ignored)", op9.m(i3, "Dictation: session ", " no match"));
                                        if (z3) {
                                            sq3Var2.f(i3, "no match");
                                            mq3Var.d.g(sq3Var2.m());
                                            if (mq3Var.h) {
                                                mq3Var.d(null);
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
                                b(new Runnable(this) { // from class: dq3
                                    public final /* synthetic */ mq3 b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b8 = b7;
                                        String str4 = sb3;
                                        int i5 = i2;
                                        mq3 mq3Var = this.b;
                                        switch (b8) {
                                            case 0:
                                                mq3Var.I = SystemClock.elapsedRealtime() + 400;
                                                mq3Var.g(i5, str4);
                                                break;
                                            case 1:
                                                mq3Var.f(i5, str4);
                                                break;
                                            case 2:
                                                mq3Var.I = SystemClock.elapsedRealtime() + 400;
                                                mq3Var.g(i5, str4);
                                                break;
                                            default:
                                                mq3Var.g(i5, str4);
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
                            b(new Runnable(this) { // from class: dq3
                                public final /* synthetic */ mq3 b;

                                {
                                    this.b = this;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b82 = b8;
                                    String str4 = concat;
                                    int i5 = i2;
                                    mq3 mq3Var = this.b;
                                    switch (b82) {
                                        case 0:
                                            mq3Var.I = SystemClock.elapsedRealtime() + 400;
                                            mq3Var.g(i5, str4);
                                            break;
                                        case 1:
                                            mq3Var.f(i5, str4);
                                            break;
                                        case 2:
                                            mq3Var.I = SystemClock.elapsedRealtime() + 400;
                                            mq3Var.g(i5, str4);
                                            break;
                                        default:
                                            mq3Var.g(i5, str4);
                                            break;
                                    }
                                }
                            }, length2);
                            b3 = 3;
                            b(new Runnable(this) { // from class: dq3
                                public final /* synthetic */ mq3 b;

                                {
                                    this.b = this;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b82 = b3;
                                    String str4 = sb3;
                                    int i5 = i2;
                                    mq3 mq3Var = this.b;
                                    switch (b82) {
                                        case 0:
                                            mq3Var.I = SystemClock.elapsedRealtime() + 400;
                                            mq3Var.g(i5, str4);
                                            break;
                                        case 1:
                                            mq3Var.f(i5, str4);
                                            break;
                                        case 2:
                                            mq3Var.I = SystemClock.elapsedRealtime() + 400;
                                            mq3Var.g(i5, str4);
                                            break;
                                        default:
                                            mq3Var.g(i5, str4);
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
                    b(new Runnable(this) { // from class: dq3
                        public final /* synthetic */ mq3 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b82 = b;
                            String str4 = str3;
                            int i5 = i2;
                            mq3 mq3Var = this.b;
                            switch (b82) {
                                case 0:
                                    mq3Var.I = SystemClock.elapsedRealtime() + 400;
                                    mq3Var.g(i5, str4);
                                    break;
                                case 1:
                                    mq3Var.f(i5, str4);
                                    break;
                                case 2:
                                    mq3Var.I = SystemClock.elapsedRealtime() + 400;
                                    mq3Var.g(i5, str4);
                                    break;
                                default:
                                    mq3Var.g(i5, str4);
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
            b(new eq3(this, (byte) 0), 1300L);
            return;
        }
        if (this.l == null) {
            i();
        }
        int i5 = this.b;
        long j3 = this.c;
        Context context = this.a;
        this.k = rp3.d(context, i5, j3);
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
                    vo3[] W = DictationAsr.W();
                    int length3 = W.length;
                    int i6 = 0;
                    while (true) {
                        if (i6 >= length3) {
                            z = false;
                            break;
                        }
                        vo3 vo3Var = W[i6];
                        if (DictationAsr.B(vo3Var) && DictationAsr.I(vo3Var)) {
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
                String string = xi7.e1().getString("tinylid_lang", null);
                xo3 j0 = string != null ? DictationAsr.j0(string, this.m) : null;
                if (j0 != null) {
                    this.m = j0;
                }
            } else {
                ArrayList f = rp3.f(context);
                int size = f.size();
                xo3 xo3Var = null;
                int i7 = 0;
                while (i7 < size) {
                    Object obj = f.get(i7);
                    i7++;
                    String language = Locale.forLanguageTag((String) obj).getLanguage();
                    if (!TextUtils.isEmpty(language) && (xo3Var = DictationAsr.j0(language, this.m)) != null) {
                        break;
                    }
                }
                if (xo3Var == null) {
                    ExecutorService executorService3 = DictationLid.a;
                    String string2 = xi7.e1().getString("tinylid_lang", null);
                    if (string2 != null) {
                        xo3Var = DictationAsr.j0(string2, this.m);
                    }
                }
                if (xo3Var == null) {
                    xo3Var = new xo3(r1.b, (Object) this.m.t(), this.m.d, (byte) 0);
                }
                this.m = xo3Var;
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
        sb4.append(xi7.e1().getString("tinylid_lang", null));
        sb4.append(")");
        mf4.b(sb4.toString());
        if (!this.t || DictationAsr.F((vo3) this.m.b) || DictationAsr.B((vo3) this.m.b)) {
            j(this.m);
        } else {
            op9.s(((vo3) this.m.b).a, new StringBuilder("Dictation: tinyasr: waiting for tinylid before downloading "));
        }
    }

    public final void o() {
        xo3 h;
        cp3 cp3Var;
        if (this.i) {
            return;
        }
        this.h = true;
        mf4.b("Dictation: stop requested (session " + this.j + ")");
        if (this.e) {
            Handler handler = this.f;
            handler.removeCallbacksAndMessages(null);
            this.g.f(this.j, "stop");
            this.d.g(this.g.m());
            handler.postDelayed(new eq3(this, (byte) 2), 350L);
            return;
        }
        if (!this.n) {
            d(null);
            return;
        }
        if (!this.t || this.w || this.x || DictationLid.c == 0 || (cp3Var = this.l) == null) {
            if (this.u || (h = h()) == null) {
                e();
                return;
            }
            cp3 cp3Var2 = this.l;
            if (cp3Var2 != null) {
                cp3Var2.d();
            }
            m(h.t());
            j(h);
            return;
        }
        this.x = true;
        final int i = this.s;
        cp3Var.d();
        cp3 cp3Var3 = this.l;
        final byte[] b = cp3Var3.b(0, cp3Var3.c());
        final qh qhVar = new qh((Object) this, i, (byte) 7);
        final int i2 = this.u ? 500 : 1000;
        if (this.G != null) {
            DictationLid.a.execute(new gg3(b, new glc() { // from class: fq3
                @Override // glc
                public final void a(Object obj) {
                    Integer num = (Integer) obj;
                    mq3 mq3Var = mq3.this;
                    if (mq3Var.i) {
                        return;
                    }
                    if (i == mq3Var.s) {
                        int intValue = num.intValue();
                        int i3 = mq3Var.E;
                        qh qhVar2 = qhVar;
                        if (intValue <= i3) {
                            qhVar2.a(mq3Var.G, 0L, i3);
                        } else {
                            DictationLid.i(i2, qhVar2, mq3Var.a(), b);
                        }
                    }
                }
            }, (byte) 20));
        } else {
            DictationLid.i(i2, qhVar, a(), b);
        }
    }
}
