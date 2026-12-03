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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class dq3 {
    public static final int[] M = {1000, 2000, 5000, 10000};
    public static final String[][] N = {new String[]{"hey guys how are you", "Hey guys, how are you?"}, new String[]{"what do you think about this new feature | I recorded it this morning on my way to the office", "!I recorded it this morning on my way to the office."}, new String[]{"~", ""}, new String[]{"I think dictation looks really nice now and the text keeps every word even when I pause for a while", "I think dictation looks really nice now, and the text keeps every word even when I pause for a while."}, new String[]{"let's test it a bit more | then ship it to everyone this week if nobody finds a problem", "!Then ship it to everyone this week if nobody finds a problem."}};
    public boolean A;
    public so3 B;
    public String C;
    public int D;
    public int E;
    public long F;
    public float[] G;
    public final bq3 H;
    public long I;
    public final bq3 J;
    public long K;
    public long L;
    public final Context a;
    public final int b;
    public final long c;
    public final cq3 d;
    public final boolean e;
    public final Handler f = new Handler(Looper.getMainLooper());
    public final jq3 g;
    public boolean h;
    public boolean i;
    public int j;
    public ArrayList k;
    public so3 l;
    public no3 m;
    public boolean n;
    public qo3 o;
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

    public dq3(Context context, int i, long j, boolean z, cq3 cq3Var) {
        jq3 jq3Var = new jq3();
        this.g = jq3Var;
        this.k = new ArrayList();
        this.q = new HashMap();
        this.r = "";
        this.H = new bq3(this, (byte) 0);
        this.J = new bq3(this, (byte) 1);
        this.a = context.getApplicationContext();
        this.b = i;
        this.c = j;
        this.e = z;
        this.d = cq3Var;
        jq3Var.g = new cc3((byte) 23);
    }

    public final String a() {
        if (!this.u) {
            String[] L = DictationAsr.L();
            if (L.length == 0) {
                return null;
            }
            return TextUtils.join(",", L);
        }
        String[] strArr = DictationLid.d;
        no3 no3Var = this.m;
        lo3[] lo3VarArr = DictationAsr.a;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        ArrayList arrayList = (ArrayList) no3Var.d;
        if (arrayList != null) {
            linkedHashSet.addAll(arrayList);
        }
        if (strArr != null) {
            for (String str : strArr) {
                if (!linkedHashSet.contains(str) && DictationAsr.Q(str, no3Var, false, false) != null) {
                    linkedHashSet.add(str);
                }
            }
        }
        return TextUtils.join(",", linkedHashSet);
    }

    public final void b(Runnable runnable, long j) {
        this.L += j;
        this.f.postAtTime(new ui3(this, runnable, (byte) 20), SystemClock.uptimeMillis() + this.L);
    }

    public final void c() {
        this.i = true;
        this.f.removeCallbacksAndMessages(null);
        qo3 qo3Var = this.o;
        if (qo3Var != null) {
            qo3Var.n = true;
        }
        so3 so3Var = this.l;
        if (so3Var != null) {
            so3Var.d();
            this.l = null;
        }
    }

    public final void d(String str) {
        if (this.i) {
            return;
        }
        this.i = true;
        this.f.removeCallbacksAndMessages(null);
        qo3 qo3Var = this.o;
        if (qo3Var != null) {
            qo3Var.n = true;
        }
        so3 so3Var = this.l;
        if (so3Var != null) {
            so3Var.d();
            this.l = null;
        }
        String m = this.n ? this.r : this.g.m();
        StringBuilder p = np8.p("Dictation: finish error=", str, " sessions=");
        p.append(this.j);
        p.append(" chars=");
        p.append(m.length());
        ue4.b(p.toString());
        this.d.a(m, str);
    }

    public final void e() {
        qo3 qo3Var = this.o;
        if (qo3Var != null) {
            qo3Var.q = new vp3(this, (byte) 1);
            qo3Var.m = true;
            return;
        }
        so3 so3Var = this.l;
        if (so3Var != null) {
            so3Var.d();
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
        jq3 jq3Var = this.g;
        boolean g = jq3Var.g(i);
        StringBuilder m = cn9.m(i, "Dictation: session ", " final ");
        m.append(jq3.b(str));
        cn9.s(g ? "" : " (stale)", m);
        if (g) {
            if (jq3Var.g(i)) {
                String m2 = jq3Var.m();
                String trim = str.trim();
                if (!trim.isEmpty()) {
                    ArrayList n = jq3.n(trim);
                    ArrayList n2 = jq3.n(jq3Var.b);
                    if (n2.isEmpty() || !jq3.l(n, n2, Math.min(3, n2.size()))) {
                        jq3Var.a(trim, jq3Var.d);
                    } else {
                        jq3Var.b = "";
                        jq3Var.c = trim;
                    }
                }
                jq3Var.c("final");
                z = !m2.equals(jq3Var.m());
            } else {
                StringBuilder m3 = cn9.m(i, "session ", " STALE final ignored (current ");
                m3.append(jq3Var.e);
                m3.append(", open ");
                m3.append(jq3Var.f);
                m3.append("): ");
                m3.append(jq3.b(str));
                jq3Var.i(m3.toString());
                z = false;
            }
            if (z) {
                this.d.f(jq3Var.m());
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
        jq3 jq3Var = this.g;
        boolean z = false;
        if (jq3Var.g(i)) {
            String m = jq3Var.m();
            String trim = str.trim();
            if (!str.isEmpty() && Character.isWhitespace(str.charAt(0))) {
                z = true;
            }
            jq3Var.a(trim, z);
            z = !m.equals(jq3Var.m());
        } else {
            StringBuilder m2 = cn9.m(i, "session ", " STALE partial ignored (current ");
            m2.append(jq3Var.e);
            m2.append(", open ");
            m2.append(jq3Var.f);
            m2.append("): ");
            m2.append(jq3.b(str));
            jq3Var.i(m2.toString());
        }
        if (!z || this.h) {
            return;
        }
        this.d.f(jq3Var.m());
    }

    public final no3 h() {
        lo3 R;
        ArrayList f = ip3.f(this.a);
        int size = f.size();
        byte b = 0;
        int i = 0;
        while (i < size) {
            Object obj = f.get(i);
            i++;
            String language = Locale.forLanguageTag((String) obj).getLanguage();
            if (!TextUtils.isEmpty(language) && (R = DictationAsr.R(language)) != null) {
                return new no3(R, language, this.k, b);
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
        so3 so3Var = this.B;
        if (so3Var != null) {
            this.l = so3Var;
            so3Var.g = new yp3(this, (byte) 0);
            this.m = DictationAsr.c0(ip3.d(this.a, this.b, this.c));
            return;
        }
        no3 c0 = DictationAsr.c0(ip3.d(this.a, this.b, this.c));
        this.m = c0;
        if (c0 != null) {
            so3 so3Var2 = new so3();
            this.l = so3Var2;
            yp3 yp3Var = new yp3(this, (byte) 1);
            try {
                AudioRecord audioRecord2 = new AudioRecord(6, od1.AUDIO_CONTENT_SAMPLING_RATE, 16, 2, Math.max(AudioRecord.getMinBufferSize(od1.AUDIO_CONTENT_SAMPLING_RATE, 16, 2), 12800));
                so3Var2.e = audioRecord2;
                state = audioRecord2.getState();
                audioRecord = so3Var2.e;
            } catch (Exception e) {
                ue4.e("Dictation: audio capture", e);
                AudioRecord audioRecord3 = so3Var2.e;
                if (audioRecord3 != null) {
                    audioRecord3.release();
                }
                so3Var2.e = null;
            }
            if (state != 1) {
                audioRecord.release();
                so3Var2.e = null;
                ue4.b("Dictation: own audio capture unavailable");
                this.l = null;
                return;
            }
            audioRecord.startRecording();
            Thread thread = new Thread(new ui3(so3Var2, yp3Var, (byte) 15), "DictationAudio");
            so3Var2.f = thread;
            thread.start();
        }
    }

    public final void j(no3 no3Var) {
        k(no3Var, this.A);
    }

    public final void k(final no3 no3Var, boolean z) {
        this.u = true;
        final int i = this.s + 1;
        this.s = i;
        this.m = no3Var;
        final String str = ((lo3) no3Var.b).a + ":" + ((String) no3Var.c);
        DictationAsr.s0((lo3) no3Var.b, z, new mo3() { // from class: tp3
            @Override // mo3
            public final void a(boolean z2) {
                String str2;
                po3 po3Var;
                po3 po3Var2;
                dq3 dq3Var = dq3.this;
                int i2 = i;
                String str3 = str;
                no3 no3Var2 = no3Var;
                if (dq3Var.i || i2 != dq3Var.s) {
                    return;
                }
                if (!z2) {
                    dq3Var.d("speech model download failed");
                    return;
                }
                byte b = 1;
                if (dq3Var.o != null) {
                    if (!DictationAsr.B() && (str2 = dq3Var.p) != null && (po3Var = dq3Var.o.h) != null && ((po3Var2 = (po3) dq3Var.q.get(str2)) == null || po3Var.c >= po3Var2.c)) {
                        dq3Var.q.put(dq3Var.p, po3Var);
                    }
                    dq3Var.o.n = true;
                }
                po3 po3Var3 = !DictationAsr.B() ? (po3) dq3Var.q.get(str3) : null;
                dq3Var.p = str3;
                dq3Var.o = new qo3(dq3Var.l, no3Var2, po3Var3, new jf(dq3Var, i2, no3Var2, (byte) 4));
                if (po3Var3 != null) {
                    StringBuilder p = np8.p("Dictation: tinyasr: restored ", str3, " (");
                    p.append(po3Var3.a.length());
                    p.append(" chars) from ");
                    p.append(po3Var3.c / 32);
                    p.append(" ms");
                    ue4.b(p.toString());
                }
                qo3 qo3Var = dq3Var.o;
                int i3 = po3Var3 != null ? po3Var3.c : 0;
                qo3Var.getClass();
                new Thread(new en3(qo3Var, i3, b), "DictationAsr").start();
                if (dq3Var.h) {
                    dq3Var.e();
                }
            }
        });
    }

    public final void l(String str) {
        lo3 R;
        if (this.i || !this.n || this.l == null || (R = DictationAsr.R(str)) == null) {
            return;
        }
        this.t = false;
        this.f.removeCallbacks(this.H);
        m(str);
        k(new no3((Object) R, (Object) str, (Object) this.k, (byte) 0), true);
    }

    public final void m(String str) {
        if (str == null || ip3.g(str, this.C)) {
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
        cn9.s(str, sb);
        final byte b4 = 0;
        Handler handler = this.f;
        final byte b5 = 1;
        if (z2) {
            this.K = SystemClock.elapsedRealtime();
            long j2 = 0;
            this.L = 0L;
            handler.post(this.J);
            b(new rc((byte) 10), 500L);
            int i = 0;
            while (i < 5) {
                final int i2 = i + 1;
                String[] strArr = N[i];
                String str2 = strArr[b4];
                final String str3 = strArr[b5];
                b(new Runnable(this) { // from class: zp3
                    public final /* synthetic */ dq3 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b6 = b4;
                        boolean z3 = true;
                        int i3 = i2;
                        dq3 dq3Var = this.b;
                        switch (b6) {
                            case 0:
                                dq3Var.j = i3;
                                jq3 jq3Var = dq3Var.g;
                                if (jq3Var.f) {
                                    jq3Var.c("superseded");
                                }
                                jq3Var.e = i3;
                                jq3Var.f = true;
                                jq3Var.b = "";
                                jq3Var.c = "";
                                jq3Var.d = false;
                                jq3Var.i("session " + i3 + " begin");
                                ue4.b("Dictation: session " + i3 + " start (simulated)");
                                break;
                            default:
                                jq3 jq3Var2 = dq3Var.g;
                                if (!dq3Var.i) {
                                    if (!jq3Var2.g(i3) && i3 != dq3Var.j) {
                                        z3 = false;
                                    }
                                    cn9.s(z3 ? "" : " (stale, ignored)", cn9.m(i3, "Dictation: session ", " no match"));
                                    if (z3) {
                                        jq3Var2.f(i3, "no match");
                                        dq3Var.d.f(jq3Var2.m());
                                        if (dq3Var.h) {
                                            dq3Var.d(null);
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
                    b(new vp3(this, (byte) 3), 60L);
                }
                if (str2.equals("~")) {
                    b(new Runnable(this) { // from class: zp3
                        public final /* synthetic */ dq3 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b62 = b5;
                            boolean z3 = true;
                            int i3 = i2;
                            dq3 dq3Var = this.b;
                            switch (b62) {
                                case 0:
                                    dq3Var.j = i3;
                                    jq3 jq3Var = dq3Var.g;
                                    if (jq3Var.f) {
                                        jq3Var.c("superseded");
                                    }
                                    jq3Var.e = i3;
                                    jq3Var.f = true;
                                    jq3Var.b = "";
                                    jq3Var.c = "";
                                    jq3Var.d = false;
                                    jq3Var.i("session " + i3 + " begin");
                                    ue4.b("Dictation: session " + i3 + " start (simulated)");
                                    break;
                                default:
                                    jq3 jq3Var2 = dq3Var.g;
                                    if (!dq3Var.i) {
                                        if (!jq3Var2.g(i3) && i3 != dq3Var.j) {
                                            z3 = false;
                                        }
                                        cn9.s(z3 ? "" : " (stale, ignored)", cn9.m(i3, "Dictation: session ", " no match"));
                                        if (z3) {
                                            jq3Var2.f(i3, "no match");
                                            dq3Var.d.f(jq3Var2.m());
                                            if (dq3Var.h) {
                                                dq3Var.d(null);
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
                                b(new Runnable(this) { // from class: up3
                                    public final /* synthetic */ dq3 b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b8 = b7;
                                        String str4 = sb3;
                                        int i5 = i2;
                                        dq3 dq3Var = this.b;
                                        switch (b8) {
                                            case 0:
                                                dq3Var.I = SystemClock.elapsedRealtime() + 400;
                                                dq3Var.g(i5, str4);
                                                break;
                                            case 1:
                                                dq3Var.f(i5, str4);
                                                break;
                                            case 2:
                                                dq3Var.I = SystemClock.elapsedRealtime() + 400;
                                                dq3Var.g(i5, str4);
                                                break;
                                            default:
                                                dq3Var.g(i5, str4);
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
                            b(new Runnable(this) { // from class: up3
                                public final /* synthetic */ dq3 b;

                                {
                                    this.b = this;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b82 = b8;
                                    String str4 = concat;
                                    int i5 = i2;
                                    dq3 dq3Var = this.b;
                                    switch (b82) {
                                        case 0:
                                            dq3Var.I = SystemClock.elapsedRealtime() + 400;
                                            dq3Var.g(i5, str4);
                                            break;
                                        case 1:
                                            dq3Var.f(i5, str4);
                                            break;
                                        case 2:
                                            dq3Var.I = SystemClock.elapsedRealtime() + 400;
                                            dq3Var.g(i5, str4);
                                            break;
                                        default:
                                            dq3Var.g(i5, str4);
                                            break;
                                    }
                                }
                            }, length2);
                            b3 = 3;
                            b(new Runnable(this) { // from class: up3
                                public final /* synthetic */ dq3 b;

                                {
                                    this.b = this;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b82 = b3;
                                    String str4 = sb3;
                                    int i5 = i2;
                                    dq3 dq3Var = this.b;
                                    switch (b82) {
                                        case 0:
                                            dq3Var.I = SystemClock.elapsedRealtime() + 400;
                                            dq3Var.g(i5, str4);
                                            break;
                                        case 1:
                                            dq3Var.f(i5, str4);
                                            break;
                                        case 2:
                                            dq3Var.I = SystemClock.elapsedRealtime() + 400;
                                            dq3Var.g(i5, str4);
                                            break;
                                        default:
                                            dq3Var.g(i5, str4);
                                            break;
                                    }
                                }
                            }, 180L);
                            i4++;
                            b6 = b3;
                            b4 = 0;
                            c = ' ';
                        }
                        b(new rc((byte) 10), 650L);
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
                    b(new Runnable(this) { // from class: up3
                        public final /* synthetic */ dq3 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b82 = b;
                            String str4 = str3;
                            int i5 = i2;
                            dq3 dq3Var = this.b;
                            switch (b82) {
                                case 0:
                                    dq3Var.I = SystemClock.elapsedRealtime() + 400;
                                    dq3Var.g(i5, str4);
                                    break;
                                case 1:
                                    dq3Var.f(i5, str4);
                                    break;
                                case 2:
                                    dq3Var.I = SystemClock.elapsedRealtime() + 400;
                                    dq3Var.g(i5, str4);
                                    break;
                                default:
                                    dq3Var.g(i5, str4);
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
            b(new vp3(this, (byte) 0), 1300L);
            return;
        }
        if (this.l == null) {
            i();
        }
        int i5 = this.b;
        long j3 = this.c;
        Context context = this.a;
        this.k = ip3.d(context, i5, j3);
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
                    lo3[] S = DictationAsr.S();
                    int length3 = S.length;
                    int i6 = 0;
                    while (true) {
                        if (i6 >= length3) {
                            z = false;
                            break;
                        }
                        lo3 lo3Var = S[i6];
                        if (DictationAsr.z(lo3Var) && DictationAsr.F(lo3Var)) {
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
                String string = yg7.e1().getString("tinylid_lang", null);
                no3 e0 = string != null ? DictationAsr.e0(string, this.m) : null;
                if (e0 != null) {
                    this.m = e0;
                }
            } else {
                ArrayList f = ip3.f(context);
                int size = f.size();
                no3 no3Var = null;
                int i7 = 0;
                while (i7 < size) {
                    Object obj = f.get(i7);
                    i7++;
                    String language = Locale.forLanguageTag((String) obj).getLanguage();
                    if (!TextUtils.isEmpty(language) && (no3Var = DictationAsr.e0(language, this.m)) != null) {
                        break;
                    }
                }
                if (no3Var == null) {
                    ExecutorService executorService3 = DictationLid.a;
                    String string2 = yg7.e1().getString("tinylid_lang", null);
                    if (string2 != null) {
                        no3Var = DictationAsr.e0(string2, this.m);
                    }
                }
                if (no3Var == null) {
                    no3Var = new no3(r1.b, (Object) this.m.t(), this.m.d, (byte) 0);
                }
                this.m = no3Var;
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
        sb4.append(yg7.e1().getString("tinylid_lang", null));
        sb4.append(")");
        ue4.b(sb4.toString());
        if (!this.t || DictationAsr.D((lo3) this.m.b) || DictationAsr.z((lo3) this.m.b)) {
            j(this.m);
        } else {
            cn9.s(((lo3) this.m.b).a, new StringBuilder("Dictation: tinyasr: waiting for tinylid before downloading "));
        }
    }

    public final void o() {
        no3 h;
        so3 so3Var;
        if (this.i) {
            return;
        }
        this.h = true;
        ue4.b("Dictation: stop requested (session " + this.j + ")");
        if (this.e) {
            Handler handler = this.f;
            handler.removeCallbacksAndMessages(null);
            this.g.f(this.j, "stop");
            this.d.f(this.g.m());
            handler.postDelayed(new vp3(this, (byte) 2), 350L);
            return;
        }
        if (!this.n) {
            d(null);
            return;
        }
        if (!this.t || this.w || this.x || DictationLid.c == 0 || (so3Var = this.l) == null) {
            if (this.u || (h = h()) == null) {
                e();
                return;
            }
            so3 so3Var2 = this.l;
            if (so3Var2 != null) {
                so3Var2.d();
            }
            m(h.t());
            j(h);
            return;
        }
        this.x = true;
        final int i = this.s;
        so3Var.d();
        so3 so3Var3 = this.l;
        final byte[] b = so3Var3.b(0, so3Var3.c());
        final dh dhVar = new dh((Object) this, i, (byte) 7);
        final int i2 = this.u ? 500 : 1000;
        if (this.G != null) {
            DictationLid.a.execute(new ui3(b, new pic() { // from class: wp3
                @Override // pic
                public final void a(Object obj) {
                    Integer num = (Integer) obj;
                    dq3 dq3Var = dq3.this;
                    if (dq3Var.i) {
                        return;
                    }
                    if (i == dq3Var.s) {
                        int intValue = num.intValue();
                        int i3 = dq3Var.E;
                        dh dhVar2 = dhVar;
                        if (intValue <= i3) {
                            dhVar2.a(dq3Var.G, 0L, i3);
                        } else {
                            DictationLid.i(i2, dhVar2, dq3Var.a(), b);
                        }
                    }
                }
            }, (byte) 19));
        } else {
            DictationLid.i(i2, dhVar, a(), b);
        }
    }
}
