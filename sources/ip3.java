// default package

import android.content.Context;
import android.media.AudioRecord;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class ip3 {
    public static final int[] F = {1000, 2000, 5000, 10000};
    public static final String[][] G = {new String[]{"hey guys how are you", "Hey guys, how are you?"}, new String[]{"what do you think about this new feature | I recorded it this morning on my way to the office", "!I recorded it this morning on my way to the office."}, new String[]{"~", ""}, new String[]{"I think dictation looks really nice now and the text keeps every word even when I pause for a while", "I think dictation looks really nice now, and the text keeps every word even when I pause for a while."}, new String[]{"let's test it a bit more | then ship it to everyone this week if nobody finds a problem", "!Then ship it to everyone this week if nobody finds a problem."}};
    public final gp3 A;
    public long B;
    public final gp3 C;
    public long D;
    public long E;
    public final Context a;
    public final long b;
    public final hp3 c;
    public final boolean d;
    public final Handler e = new Handler(Looper.getMainLooper());
    public final op3 f;
    public boolean g;
    public boolean h;
    public int i;
    public ArrayList j;
    public xn3 k;
    public un3 l;
    public boolean m;
    public vn3 n;
    public String o;
    public int p;
    public boolean q;
    public boolean r;
    public boolean s;
    public boolean t;
    public int u;
    public int v;
    public xn3 w;
    public String x;
    public int y;
    public int z;

    public ip3(Context context, int i, long j, boolean z, hp3 hp3Var) {
        op3 op3Var = new op3();
        this.f = op3Var;
        this.j = new ArrayList();
        this.o = "";
        this.A = new gp3(this, (byte) 0);
        this.C = new gp3(this, (byte) 1);
        this.a = context.getApplicationContext();
        this.b = j;
        this.d = z;
        this.c = hp3Var;
        op3Var.g = new jb3((byte) 23);
    }

    public final String a() {
        String[] strArr = DictationLid.d;
        un3 un3Var = this.l;
        sn3[] sn3VarArr = DictationAsr.a;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        ArrayList arrayList = (ArrayList) un3Var.d;
        if (arrayList != null) {
            linkedHashSet.addAll(arrayList);
        }
        if (strArr != null) {
            for (String str : strArr) {
                if (!linkedHashSet.contains(str) && DictationAsr.M(str, un3Var, false, false) != null) {
                    linkedHashSet.add(str);
                }
            }
        }
        return TextUtils.join(",", linkedHashSet);
    }

    public final void b(Runnable runnable, long j) {
        this.E += j;
        this.e.postAtTime(new bi3(this, runnable, (byte) 20), SystemClock.uptimeMillis() + this.E);
    }

    public final void c() {
        this.h = true;
        this.e.removeCallbacksAndMessages(null);
        vn3 vn3Var = this.n;
        if (vn3Var != null) {
            vn3Var.l = true;
        }
        xn3 xn3Var = this.k;
        if (xn3Var != null) {
            xn3Var.d();
            this.k = null;
        }
    }

    public final void d(String str) {
        if (this.h) {
            return;
        }
        this.h = true;
        this.e.removeCallbacksAndMessages(null);
        vn3 vn3Var = this.n;
        if (vn3Var != null) {
            vn3Var.l = true;
        }
        xn3 xn3Var = this.k;
        if (xn3Var != null) {
            xn3Var.d();
            this.k = null;
        }
        String m = this.m ? this.o : this.f.m();
        StringBuilder p = zo8.p("finish error=", str, " sessions=");
        p.append(this.i);
        p.append(" chars=");
        p.append(m.length());
        Log.d("Dictation", p.toString());
        this.c.a(m, str);
    }

    public final void e() {
        vn3 vn3Var = this.n;
        if (vn3Var != null) {
            vn3Var.o = new zo3(this, (byte) 2);
            vn3Var.k = true;
        } else {
            xn3 xn3Var = this.k;
            if (xn3Var != null) {
                xn3Var.d();
            }
        }
    }

    public final void f(int i, String str) {
        boolean z;
        if (this.h) {
            return;
        }
        op3 op3Var = this.f;
        boolean g = op3Var.g(i);
        StringBuilder l = nm9.l(i, "session ", " final ");
        l.append(op3.b(str));
        et2.w(l, g ? "" : " (stale)", "Dictation");
        if (g) {
            if (op3Var.g(i)) {
                String m = op3Var.m();
                String trim = str.trim();
                if (!trim.isEmpty()) {
                    ArrayList n = op3.n(trim);
                    ArrayList n2 = op3.n(op3Var.b);
                    if (n2.isEmpty() || !op3.l(n, n2, Math.min(3, n2.size()))) {
                        op3Var.a(trim, op3Var.d);
                    } else {
                        op3Var.b = "";
                        op3Var.c = trim;
                    }
                }
                op3Var.c("final");
                z = !m.equals(op3Var.m());
            } else {
                StringBuilder l2 = nm9.l(i, "session ", " STALE final ignored (current ");
                l2.append(op3Var.e);
                l2.append(", open ");
                l2.append(op3Var.f);
                l2.append("): ");
                l2.append(op3.b(str));
                op3Var.i(l2.toString());
                z = false;
            }
            if (z) {
                this.c.f(op3Var.m());
            }
            if (this.g) {
                d(null);
            }
        }
    }

    public final void g(int i, String str) {
        if (this.h) {
            return;
        }
        op3 op3Var = this.f;
        boolean z = false;
        if (op3Var.g(i)) {
            String m = op3Var.m();
            String trim = str.trim();
            if (!str.isEmpty() && Character.isWhitespace(str.charAt(0))) {
                z = true;
            }
            op3Var.a(trim, z);
            z = !m.equals(op3Var.m());
        } else {
            StringBuilder l = nm9.l(i, "session ", " STALE partial ignored (current ");
            l.append(op3Var.e);
            l.append(", open ");
            l.append(op3Var.f);
            l.append("): ");
            l.append(op3.b(str));
            op3Var.i(l.toString());
        }
        if (!z || this.g) {
            return;
        }
        this.c.f(op3Var.m());
    }

    public final void h() {
        int state;
        AudioRecord audioRecord;
        if (this.d || this.k != null || this.h) {
            return;
        }
        xn3 xn3Var = this.w;
        if (xn3Var != null) {
            this.k = xn3Var;
            xn3Var.g = new dp3(this, (byte) 0);
            this.l = DictationAsr.Y(oo3.c(this.a, this.b));
            return;
        }
        un3 Y = DictationAsr.Y(oo3.c(this.a, this.b));
        this.l = Y;
        if (Y != null) {
            xn3 xn3Var2 = new xn3();
            this.k = xn3Var2;
            dp3 dp3Var = new dp3(this, (byte) 1);
            try {
                AudioRecord audioRecord2 = new AudioRecord(6, cd1.AUDIO_CONTENT_SAMPLING_RATE, 16, 2, Math.max(AudioRecord.getMinBufferSize(cd1.AUDIO_CONTENT_SAMPLING_RATE, 16, 2), 12800));
                xn3Var2.e = audioRecord2;
                state = audioRecord2.getState();
                audioRecord = xn3Var2.e;
            } catch (Exception e) {
                Log.e("Dictation", "audio capture", e);
                AudioRecord audioRecord3 = xn3Var2.e;
                if (audioRecord3 != null) {
                    audioRecord3.release();
                }
                xn3Var2.e = null;
            }
            if (state != 1) {
                audioRecord.release();
                xn3Var2.e = null;
                Log.d("Dictation", "own audio capture unavailable");
                this.k = null;
                return;
            }
            audioRecord.startRecording();
            Thread thread = new Thread(new bi3(xn3Var2, dp3Var, (byte) 15), "DictationAudio");
            xn3Var2.f = thread;
            thread.start();
        }
    }

    public final void i(final un3 un3Var) {
        final int i = this.p + 1;
        this.p = i;
        this.l = un3Var;
        DictationAsr.l0((sn3) un3Var.b, false, new tn3() { // from class: bp3
            @Override // tn3
            public final void a(boolean z) {
                ip3 ip3Var = ip3.this;
                int i2 = i;
                un3 un3Var2 = un3Var;
                if (ip3Var.h || i2 != ip3Var.p) {
                    return;
                }
                if (!z) {
                    ip3Var.d("speech model download failed");
                    return;
                }
                vn3 vn3Var = ip3Var.n;
                if (vn3Var != null) {
                    vn3Var.l = true;
                }
                vn3 vn3Var2 = new vn3(ip3Var.k, un3Var2, new af(ip3Var, i2, un3Var2, (byte) 4));
                ip3Var.n = vn3Var2;
                new Thread(new ie3(vn3Var2, (byte) 17), "DictationAsr").start();
                if (ip3Var.g) {
                    ip3Var.e();
                }
            }
        });
    }

    public final void j(String str) {
        sn3 N;
        if (this.h || !this.m || this.k == null || (N = DictationAsr.N(str)) == null) {
            return;
        }
        this.q = false;
        this.e.removeCallbacks(this.A);
        k(str);
        i(new un3((Object) N, (Object) str, (Object) this.j, (byte) 0));
    }

    public final void k(String str) {
        if (str != null) {
            String str2 = this.x;
            HashMap hashMap = oo3.a;
            if (str2 == null ? false : Locale.forLanguageTag(str.replace('_', '-')).getLanguage().equals(Locale.forLanguageTag(str2.replace('_', '-')).getLanguage())) {
                return;
            }
            this.x = str;
            this.c.h(str);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x0255  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void l() {
        String str;
        un3 un3Var;
        boolean z;
        byte b;
        String[] strArr;
        long j;
        StringBuilder sb = new StringBuilder("start ");
        boolean z2 = this.d;
        sb.append(z2 ? "SIMULATED" : "real");
        sb.append(" sdk=");
        sb.append(Build.VERSION.SDK_INT);
        sb.append(" locale=");
        sb.append(Locale.getDefault());
        char c = ' ';
        if (this.k != null) {
            str = " (captured " + (this.k.c() / 32) + " ms already)";
        } else {
            str = "";
        }
        et2.w(sb, str, "Dictation");
        final byte b2 = 0;
        Handler handler = this.e;
        final byte b3 = 1;
        if (!z2) {
            if (this.k == null) {
                h();
            }
            long j2 = this.b;
            Context context = this.a;
            this.j = oo3.c(context, j2);
            if (this.l == null) {
                d("speech recognition unavailable");
                return;
            }
            if (this.k == null) {
                d("microphone error");
                return;
            }
            this.m = true;
            boolean y = DictationAsr.y();
            this.q = y;
            if (y) {
                ExecutorService executorService = DictationLid.a;
                if (DictationAsr.y()) {
                    sn3[] O = DictationAsr.O();
                    int length = O.length;
                    int i = 0;
                    while (true) {
                        if (i >= length) {
                            z = false;
                            break;
                        }
                        sn3 sn3Var = O[i];
                        if (DictationAsr.z(sn3Var) && DictationAsr.D(sn3Var)) {
                            z = true;
                            break;
                        }
                        i++;
                    }
                    DictationLid.a(context, z, true);
                }
                String string = fg7.e1().getString("tinylid_lang", null);
                if (string != null) {
                    un3 un3Var2 = this.l;
                    byte b4 = 0;
                    sn3 M = DictationAsr.M(string, un3Var2, false, false);
                    if (M != null) {
                        un3Var = new un3(M, string, (ArrayList) un3Var2.d, b4);
                        if (un3Var != null) {
                            this.l = un3Var;
                        }
                        handler.postDelayed(this.A, 700L);
                    }
                }
                un3Var = null;
                if (un3Var != null) {
                }
                handler.postDelayed(this.A, 700L);
            } else {
                k(this.l.u());
            }
            StringBuilder sb2 = new StringBuilder("tinyasr route: ");
            sb2.append(this.l);
            sb2.append(" (candidates ");
            sb2.append(this.j);
            sb2.append(", last sure ");
            ExecutorService executorService2 = DictationLid.a;
            sb2.append(fg7.e1().getString("tinylid_lang", null));
            sb2.append(")");
            Log.d("Dictation", sb2.toString());
            i(this.l);
            return;
        }
        this.D = SystemClock.elapsedRealtime();
        long j3 = 0;
        this.E = 0L;
        handler.post(this.C);
        b(new jc((byte) 10), 500L);
        int i2 = 0;
        while (i2 < 5) {
            final int i3 = i2 + 1;
            String[] strArr2 = G[i2];
            String str2 = strArr2[b2];
            final String str3 = strArr2[b3];
            b(new Runnable(this) { // from class: ep3
                public final /* synthetic */ ip3 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b5 = b2;
                    boolean z3 = true;
                    int i4 = i3;
                    ip3 ip3Var = this.b;
                    switch (b5) {
                        case 0:
                            ip3Var.i = i4;
                            op3 op3Var = ip3Var.f;
                            if (op3Var.f) {
                                op3Var.c("superseded");
                            }
                            op3Var.e = i4;
                            op3Var.f = true;
                            op3Var.b = "";
                            op3Var.c = "";
                            op3Var.d = false;
                            op3Var.i("session " + i4 + " begin");
                            Log.d("Dictation", "session " + i4 + " start (simulated)");
                            break;
                        default:
                            op3 op3Var2 = ip3Var.f;
                            if (!ip3Var.h) {
                                if (!op3Var2.g(i4) && i4 != ip3Var.i) {
                                    z3 = false;
                                }
                                et2.w(nm9.l(i4, "session ", " no match"), z3 ? "" : " (stale, ignored)", "Dictation");
                                if (z3) {
                                    op3Var2.f(i4, "no match");
                                    ip3Var.c.f(op3Var2.m());
                                    if (ip3Var.g) {
                                        ip3Var.d(null);
                                        break;
                                    }
                                }
                            }
                            break;
                    }
                }
            }, i2 == 0 ? j3 : 140L);
            final byte b5 = 3;
            if (i2 == 2) {
                b(new zo3(this, (byte) 3), 60L);
            }
            if (str2.equals("~")) {
                b(new Runnable(this) { // from class: ep3
                    public final /* synthetic */ ip3 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b52 = b3;
                        boolean z3 = true;
                        int i4 = i3;
                        ip3 ip3Var = this.b;
                        switch (b52) {
                            case 0:
                                ip3Var.i = i4;
                                op3 op3Var = ip3Var.f;
                                if (op3Var.f) {
                                    op3Var.c("superseded");
                                }
                                op3Var.e = i4;
                                op3Var.f = true;
                                op3Var.b = "";
                                op3Var.c = "";
                                op3Var.d = false;
                                op3Var.i("session " + i4 + " begin");
                                Log.d("Dictation", "session " + i4 + " start (simulated)");
                                break;
                            default:
                                op3 op3Var2 = ip3Var.f;
                                if (!ip3Var.h) {
                                    if (!op3Var2.g(i4) && i4 != ip3Var.i) {
                                        z3 = false;
                                    }
                                    et2.w(nm9.l(i4, "session ", " no match"), z3 ? "" : " (stale, ignored)", "Dictation");
                                    if (z3) {
                                        op3Var2.f(i4, "no match");
                                        ip3Var.c.f(op3Var2.m());
                                        if (ip3Var.g) {
                                            ip3Var.d(null);
                                            break;
                                        }
                                    }
                                }
                                break;
                        }
                    }
                }, 5000L);
                b = b3;
            } else {
                String[] split = str2.split(" \\| ");
                int length2 = split.length;
                int i4 = b2;
                while (i4 < length2) {
                    String[] split2 = split[i4].split(" ");
                    StringBuilder sb3 = new StringBuilder();
                    int i5 = b2;
                    while (i5 < split2.length) {
                        if (i5 > 0) {
                            sb3.append(c);
                        }
                        sb3.append(split2[i5]);
                        final String sb4 = sb3.toString();
                        if (i2 == 3) {
                            strArr = split2;
                            j = split2[i5].equals("now") ? (byte) 300 : split2[i5].equals("text") ? (byte) 800 : split2[i5].equals("word") ? (byte) 1100 : split2[i5].equals("pause") ? (byte) 1500 : b2;
                        } else {
                            strArr = split2;
                            j = 0;
                        }
                        int i6 = i2;
                        long length3 = (strArr[i5].length() * 24) + j + 170 + ((long) (Math.random() * 60.0d));
                        if (strArr[i5].equals("feature") || strArr[i5].equals("office")) {
                            final String concat = sb4.substring(0, sb4.length() - strArr[i5].length()).concat(strArr[i5].equals("feature") ? "feet" : "offers");
                            final byte b6 = 1;
                            b(new Runnable(this) { // from class: ap3
                                public final /* synthetic */ ip3 b;

                                {
                                    this.b = this;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b7 = b6;
                                    String str4 = concat;
                                    int i7 = i3;
                                    ip3 ip3Var = this.b;
                                    switch (b7) {
                                        case 0:
                                            ip3Var.f(i7, str4);
                                            break;
                                        case 1:
                                            ip3Var.B = SystemClock.elapsedRealtime() + 400;
                                            ip3Var.g(i7, str4);
                                            break;
                                        case 2:
                                            ip3Var.g(i7, str4);
                                            break;
                                        default:
                                            ip3Var.B = SystemClock.elapsedRealtime() + 400;
                                            ip3Var.g(i7, str4);
                                            break;
                                    }
                                }
                            }, length3);
                            final byte b7 = 2;
                            b(new Runnable(this) { // from class: ap3
                                public final /* synthetic */ ip3 b;

                                {
                                    this.b = this;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b72 = b7;
                                    String str4 = sb4;
                                    int i7 = i3;
                                    ip3 ip3Var = this.b;
                                    switch (b72) {
                                        case 0:
                                            ip3Var.f(i7, str4);
                                            break;
                                        case 1:
                                            ip3Var.B = SystemClock.elapsedRealtime() + 400;
                                            ip3Var.g(i7, str4);
                                            break;
                                        case 2:
                                            ip3Var.g(i7, str4);
                                            break;
                                        default:
                                            ip3Var.B = SystemClock.elapsedRealtime() + 400;
                                            ip3Var.g(i7, str4);
                                            break;
                                    }
                                }
                            }, 180L);
                        } else {
                            b(new Runnable(this) { // from class: ap3
                                public final /* synthetic */ ip3 b;

                                {
                                    this.b = this;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b72 = b5;
                                    String str4 = sb4;
                                    int i7 = i3;
                                    ip3 ip3Var = this.b;
                                    switch (b72) {
                                        case 0:
                                            ip3Var.f(i7, str4);
                                            break;
                                        case 1:
                                            ip3Var.B = SystemClock.elapsedRealtime() + 400;
                                            ip3Var.g(i7, str4);
                                            break;
                                        case 2:
                                            ip3Var.g(i7, str4);
                                            break;
                                        default:
                                            ip3Var.B = SystemClock.elapsedRealtime() + 400;
                                            ip3Var.g(i7, str4);
                                            break;
                                    }
                                }
                            }, length3);
                        }
                        i5++;
                        split2 = strArr;
                        i2 = i6;
                        b2 = 0;
                        c = ' ';
                    }
                    b(new jc((byte) 10), 650L);
                    i4++;
                    i2 = i2;
                    b2 = 0;
                    c = ' ';
                }
                b = 1;
                if (str3.startsWith("!")) {
                    str3 = str3.substring(1);
                }
                final byte b8 = 0;
                b(new Runnable(this) { // from class: ap3
                    public final /* synthetic */ ip3 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b72 = b8;
                        String str4 = str3;
                        int i7 = i3;
                        ip3 ip3Var = this.b;
                        switch (b72) {
                            case 0:
                                ip3Var.f(i7, str4);
                                break;
                            case 1:
                                ip3Var.B = SystemClock.elapsedRealtime() + 400;
                                ip3Var.g(i7, str4);
                                break;
                            case 2:
                                ip3Var.g(i7, str4);
                                break;
                            default:
                                ip3Var.B = SystemClock.elapsedRealtime() + 400;
                                ip3Var.g(i7, str4);
                                break;
                        }
                    }
                }, 900L);
            }
            i2 = i3;
            b3 = b;
            b2 = 0;
            c = ' ';
            j3 = 0;
        }
        b(new zo3(this, b3), 1300L);
    }

    public final void m() {
        xn3 xn3Var;
        if (this.h) {
            return;
        }
        this.g = true;
        Log.d("Dictation", "stop requested (session " + this.i + ")");
        if (this.d) {
            Handler handler = this.e;
            handler.removeCallbacksAndMessages(null);
            this.f.f(this.i, "stop");
            this.c.f(this.f.m());
            handler.postDelayed(new zo3(this, (byte) 0), 350L);
            return;
        }
        if (!this.m) {
            d(null);
            return;
        }
        if (!this.q || this.s || this.t || DictationLid.c == 0 || (xn3Var = this.k) == null) {
            e();
            return;
        }
        this.t = true;
        int i = this.p;
        xn3Var.d();
        xn3 xn3Var2 = this.k;
        DictationLid.i(500, new vg((Object) this, i, (byte) 7), a(), xn3Var2.b(0, xn3Var2.c()));
    }
}
