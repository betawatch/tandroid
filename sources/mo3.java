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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class mo3 {
    public static final int[] F = {1000, 2000, 5000, 10000};
    public static final String[][] G = {new String[]{"hey guys how are you", "Hey guys, how are you?"}, new String[]{"what do you think about this new feature | I recorded it this morning on my way to the office", "!I recorded it this morning on my way to the office."}, new String[]{"~", ""}, new String[]{"I think dictation looks really nice now and the text keeps every word even when I pause for a while", "I think dictation looks really nice now, and the text keeps every word even when I pause for a while."}, new String[]{"let's test it a bit more | then ship it to everyone this week if nobody finds a problem", "!Then ship it to everyone this week if nobody finds a problem."}};
    public final ko3 A;
    public long B;
    public final ko3 C;
    public long D;
    public long E;
    public final Context a;
    public final long b;
    public final lo3 c;
    public final boolean d;
    public final Handler e = new Handler(Looper.getMainLooper());
    public final so3 f;
    public boolean g;
    public boolean h;
    public int i;
    public ArrayList j;
    public cn3 k;
    public zm3 l;
    public boolean m;
    public an3 n;
    public String o;
    public int p;
    public boolean q;
    public boolean r;
    public boolean s;
    public boolean t;
    public int u;
    public int v;
    public cn3 w;
    public String x;
    public int y;
    public int z;

    public mo3(Context context, int i, long j, boolean z, lo3 lo3Var) {
        so3 so3Var = new so3();
        this.f = so3Var;
        this.j = new ArrayList();
        this.o = "";
        this.A = new ko3(this, (byte) 0);
        this.C = new ko3(this, (byte) 1);
        this.a = context.getApplicationContext();
        this.b = j;
        this.d = z;
        this.c = lo3Var;
        so3Var.g = new ma3((byte) 21);
    }

    public final String a() {
        String[] strArr = DictationLid.d;
        zm3 zm3Var = this.l;
        xm3[] xm3VarArr = DictationAsr.a;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        ArrayList arrayList = (ArrayList) zm3Var.d;
        if (arrayList != null) {
            linkedHashSet.addAll(arrayList);
        }
        if (strArr != null) {
            for (String str : strArr) {
                if (!linkedHashSet.contains(str) && DictationAsr.M(str, zm3Var, false, false) != null) {
                    linkedHashSet.add(str);
                }
            }
        }
        return TextUtils.join(",", linkedHashSet);
    }

    public final void b(Runnable runnable, long j) {
        this.E += j;
        this.e.postAtTime(new fe3(this, runnable, (byte) 21), SystemClock.uptimeMillis() + this.E);
    }

    public final void c() {
        this.h = true;
        this.e.removeCallbacksAndMessages(null);
        an3 an3Var = this.n;
        if (an3Var != null) {
            an3Var.l = true;
        }
        cn3 cn3Var = this.k;
        if (cn3Var != null) {
            cn3Var.d();
            this.k = null;
        }
    }

    public final void d(String str) {
        if (this.h) {
            return;
        }
        this.h = true;
        this.e.removeCallbacksAndMessages(null);
        an3 an3Var = this.n;
        if (an3Var != null) {
            an3Var.l = true;
        }
        cn3 cn3Var = this.k;
        if (cn3Var != null) {
            cn3Var.d();
            this.k = null;
        }
        String m = this.m ? this.o : this.f.m();
        StringBuilder p = km8.p("finish error=", str, " sessions=");
        p.append(this.i);
        p.append(" chars=");
        p.append(m.length());
        Log.d("Dictation", p.toString());
        this.c.a(m, str);
    }

    public final void e() {
        an3 an3Var = this.n;
        if (an3Var != null) {
            an3Var.o = new do3(this, (byte) 2);
            an3Var.k = true;
        } else {
            cn3 cn3Var = this.k;
            if (cn3Var != null) {
                cn3Var.d();
            }
        }
    }

    public final void f(int i, String str) {
        boolean z;
        if (this.h) {
            return;
        }
        so3 so3Var = this.f;
        boolean g = so3Var.g(i);
        StringBuilder m = ck9.m(i, "session ", " final ");
        m.append(so3.b(str));
        ks2.x(m, g ? "" : " (stale)", "Dictation");
        if (g) {
            if (so3Var.g(i)) {
                String m2 = so3Var.m();
                String trim = str.trim();
                if (!trim.isEmpty()) {
                    ArrayList n = so3.n(trim);
                    ArrayList n2 = so3.n(so3Var.b);
                    if (n2.isEmpty() || !so3.l(n, n2, Math.min(3, n2.size()))) {
                        so3Var.a(trim, so3Var.d);
                    } else {
                        so3Var.b = "";
                        so3Var.c = trim;
                    }
                }
                so3Var.c("final");
                z = !m2.equals(so3Var.m());
            } else {
                StringBuilder m3 = ck9.m(i, "session ", " STALE final ignored (current ");
                m3.append(so3Var.e);
                m3.append(", open ");
                m3.append(so3Var.f);
                m3.append("): ");
                m3.append(so3.b(str));
                so3Var.i(m3.toString());
                z = false;
            }
            if (z) {
                this.c.f(so3Var.m());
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
        so3 so3Var = this.f;
        boolean z = false;
        if (so3Var.g(i)) {
            String m = so3Var.m();
            String trim = str.trim();
            if (!str.isEmpty() && Character.isWhitespace(str.charAt(0))) {
                z = true;
            }
            so3Var.a(trim, z);
            z = !m.equals(so3Var.m());
        } else {
            StringBuilder m2 = ck9.m(i, "session ", " STALE partial ignored (current ");
            m2.append(so3Var.e);
            m2.append(", open ");
            m2.append(so3Var.f);
            m2.append("): ");
            m2.append(so3.b(str));
            so3Var.i(m2.toString());
        }
        if (!z || this.g) {
            return;
        }
        this.c.f(so3Var.m());
    }

    public final void h() {
        int state;
        AudioRecord audioRecord;
        if (this.d || this.k != null || this.h) {
            return;
        }
        cn3 cn3Var = this.w;
        if (cn3Var != null) {
            this.k = cn3Var;
            cn3Var.g = new ho3(this, (byte) 0);
            this.l = DictationAsr.X(sn3.c(this.a, this.b));
            return;
        }
        zm3 X = DictationAsr.X(sn3.c(this.a, this.b));
        this.l = X;
        if (X != null) {
            cn3 cn3Var2 = new cn3();
            this.k = cn3Var2;
            ho3 ho3Var = new ho3(this, (byte) 1);
            byte b = 16;
            try {
                AudioRecord audioRecord2 = new AudioRecord(6, qc1.AUDIO_CONTENT_SAMPLING_RATE, 16, 2, Math.max(AudioRecord.getMinBufferSize(qc1.AUDIO_CONTENT_SAMPLING_RATE, 16, 2), 12800));
                cn3Var2.e = audioRecord2;
                state = audioRecord2.getState();
                audioRecord = cn3Var2.e;
            } catch (Exception e) {
                Log.e("Dictation", "audio capture", e);
                AudioRecord audioRecord3 = cn3Var2.e;
                if (audioRecord3 != null) {
                    audioRecord3.release();
                }
                cn3Var2.e = null;
            }
            if (state != 1) {
                audioRecord.release();
                cn3Var2.e = null;
                Log.d("Dictation", "own audio capture unavailable");
                this.k = null;
                return;
            }
            audioRecord.startRecording();
            Thread thread = new Thread(new fe3(cn3Var2, ho3Var, b), "DictationAudio");
            cn3Var2.f = thread;
            thread.start();
        }
    }

    public final void i(final zm3 zm3Var) {
        final int i = this.p + 1;
        this.p = i;
        this.l = zm3Var;
        DictationAsr.k0((xm3) zm3Var.b, false, new ym3() { // from class: fo3
            @Override // ym3
            public final void a(boolean z) {
                mo3 mo3Var = mo3.this;
                int i2 = i;
                zm3 zm3Var2 = zm3Var;
                if (mo3Var.h || i2 != mo3Var.p) {
                    return;
                }
                if (!z) {
                    mo3Var.d("speech model download failed");
                    return;
                }
                an3 an3Var = mo3Var.n;
                if (an3Var != null) {
                    an3Var.l = true;
                }
                an3 an3Var2 = new an3(mo3Var.k, zm3Var2, new af(mo3Var, i2, zm3Var2, (byte) 4));
                mo3Var.n = an3Var2;
                new Thread(new ih3(an3Var2, (byte) 15), "DictationAsr").start();
                if (mo3Var.g) {
                    mo3Var.e();
                }
            }
        });
    }

    public final void j(String str) {
        xm3 N;
        if (this.h || !this.m || this.k == null || (N = DictationAsr.N(str)) == null) {
            return;
        }
        this.q = false;
        this.e.removeCallbacks(this.A);
        k(str);
        i(new zm3((Object) N, (Object) str, (Object) this.j, (byte) 0));
    }

    public final void k(String str) {
        if (str != null) {
            String str2 = this.x;
            HashMap hashMap = sn3.a;
            if (str2 == null ? false : Locale.forLanguageTag(str.replace('_', '-')).getLanguage().equals(Locale.forLanguageTag(str2.replace('_', '-')).getLanguage())) {
                return;
            }
            this.x = str;
            this.c.i(str);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:96:0x0237  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void l() {
        String str;
        zm3 zm3Var;
        byte b;
        String[] strArr;
        long j;
        StringBuilder sb = new StringBuilder("start ");
        boolean z = this.d;
        sb.append(z ? "SIMULATED" : "real");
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
        ks2.x(sb, str, "Dictation");
        final byte b2 = 0;
        Handler handler = this.e;
        final byte b3 = 1;
        if (!z) {
            if (this.k == null) {
                h();
            }
            long j2 = this.b;
            Context context = this.a;
            this.j = sn3.c(context, j2);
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
                    DictationLid.a(context);
                }
                String string = ce7.e1().getString("tinylid_lang", null);
                if (string != null) {
                    zm3 zm3Var2 = this.l;
                    byte b4 = 0;
                    xm3 M = DictationAsr.M(string, zm3Var2, false, false);
                    if (M != null) {
                        zm3Var = new zm3(M, string, (ArrayList) zm3Var2.d, b4);
                        if (zm3Var != null) {
                            this.l = zm3Var;
                        }
                        handler.postDelayed(this.A, 700L);
                    }
                }
                zm3Var = null;
                if (zm3Var != null) {
                }
                handler.postDelayed(this.A, 700L);
            } else {
                k(this.l.t());
            }
            StringBuilder sb2 = new StringBuilder("tinyasr route: ");
            sb2.append(this.l);
            sb2.append(" (candidates ");
            sb2.append(this.j);
            sb2.append(", last sure ");
            ExecutorService executorService2 = DictationLid.a;
            sb2.append(ce7.e1().getString("tinylid_lang", null));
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
        int i = 0;
        while (i < 5) {
            final int i2 = i + 1;
            String[] strArr2 = G[i];
            String str2 = strArr2[b2];
            final String str3 = strArr2[b3];
            b(new Runnable(this) { // from class: io3
                public final /* synthetic */ mo3 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b5 = b2;
                    boolean z2 = true;
                    int i3 = i2;
                    mo3 mo3Var = this.b;
                    switch (b5) {
                        case 0:
                            mo3Var.i = i3;
                            so3 so3Var = mo3Var.f;
                            if (so3Var.f) {
                                so3Var.c("superseded");
                            }
                            so3Var.e = i3;
                            so3Var.f = true;
                            so3Var.b = "";
                            so3Var.c = "";
                            so3Var.d = false;
                            so3Var.i("session " + i3 + " begin");
                            Log.d("Dictation", "session " + i3 + " start (simulated)");
                            break;
                        default:
                            so3 so3Var2 = mo3Var.f;
                            if (!mo3Var.h) {
                                if (!so3Var2.g(i3) && i3 != mo3Var.i) {
                                    z2 = false;
                                }
                                ks2.x(ck9.m(i3, "session ", " no match"), z2 ? "" : " (stale, ignored)", "Dictation");
                                if (z2) {
                                    so3Var2.f(i3, "no match");
                                    mo3Var.c.f(so3Var2.m());
                                    if (mo3Var.g) {
                                        mo3Var.d(null);
                                        break;
                                    }
                                }
                            }
                            break;
                    }
                }
            }, i == 0 ? j3 : 140L);
            final byte b5 = 3;
            if (i == 2) {
                b(new do3(this, (byte) 3), 60L);
            }
            if (str2.equals("~")) {
                b(new Runnable(this) { // from class: io3
                    public final /* synthetic */ mo3 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b52 = b3;
                        boolean z2 = true;
                        int i3 = i2;
                        mo3 mo3Var = this.b;
                        switch (b52) {
                            case 0:
                                mo3Var.i = i3;
                                so3 so3Var = mo3Var.f;
                                if (so3Var.f) {
                                    so3Var.c("superseded");
                                }
                                so3Var.e = i3;
                                so3Var.f = true;
                                so3Var.b = "";
                                so3Var.c = "";
                                so3Var.d = false;
                                so3Var.i("session " + i3 + " begin");
                                Log.d("Dictation", "session " + i3 + " start (simulated)");
                                break;
                            default:
                                so3 so3Var2 = mo3Var.f;
                                if (!mo3Var.h) {
                                    if (!so3Var2.g(i3) && i3 != mo3Var.i) {
                                        z2 = false;
                                    }
                                    ks2.x(ck9.m(i3, "session ", " no match"), z2 ? "" : " (stale, ignored)", "Dictation");
                                    if (z2) {
                                        so3Var2.f(i3, "no match");
                                        mo3Var.c.f(so3Var2.m());
                                        if (mo3Var.g) {
                                            mo3Var.d(null);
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
                int length = split.length;
                int i3 = b2;
                while (i3 < length) {
                    String[] split2 = split[i3].split(" ");
                    StringBuilder sb3 = new StringBuilder();
                    int i4 = b2;
                    while (i4 < split2.length) {
                        if (i4 > 0) {
                            sb3.append(c);
                        }
                        sb3.append(split2[i4]);
                        final String sb4 = sb3.toString();
                        if (i == 3) {
                            strArr = split2;
                            j = split2[i4].equals("now") ? (byte) 300 : split2[i4].equals("text") ? (byte) 800 : split2[i4].equals("word") ? (byte) 1100 : split2[i4].equals("pause") ? (byte) 1500 : b2;
                        } else {
                            strArr = split2;
                            j = 0;
                        }
                        int i5 = i;
                        long length2 = (strArr[i4].length() * 24) + j + 170 + ((long) (Math.random() * 60.0d));
                        if (strArr[i4].equals("feature") || strArr[i4].equals("office")) {
                            final String concat = sb4.substring(0, sb4.length() - strArr[i4].length()).concat(strArr[i4].equals("feature") ? "feet" : "offers");
                            final byte b6 = 1;
                            b(new Runnable(this) { // from class: eo3
                                public final /* synthetic */ mo3 b;

                                {
                                    this.b = this;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b7 = b6;
                                    String str4 = concat;
                                    int i6 = i2;
                                    mo3 mo3Var = this.b;
                                    switch (b7) {
                                        case 0:
                                            mo3Var.f(i6, str4);
                                            break;
                                        case 1:
                                            mo3Var.B = SystemClock.elapsedRealtime() + 400;
                                            mo3Var.g(i6, str4);
                                            break;
                                        case 2:
                                            mo3Var.g(i6, str4);
                                            break;
                                        default:
                                            mo3Var.B = SystemClock.elapsedRealtime() + 400;
                                            mo3Var.g(i6, str4);
                                            break;
                                    }
                                }
                            }, length2);
                            final byte b7 = 2;
                            b(new Runnable(this) { // from class: eo3
                                public final /* synthetic */ mo3 b;

                                {
                                    this.b = this;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b72 = b7;
                                    String str4 = sb4;
                                    int i6 = i2;
                                    mo3 mo3Var = this.b;
                                    switch (b72) {
                                        case 0:
                                            mo3Var.f(i6, str4);
                                            break;
                                        case 1:
                                            mo3Var.B = SystemClock.elapsedRealtime() + 400;
                                            mo3Var.g(i6, str4);
                                            break;
                                        case 2:
                                            mo3Var.g(i6, str4);
                                            break;
                                        default:
                                            mo3Var.B = SystemClock.elapsedRealtime() + 400;
                                            mo3Var.g(i6, str4);
                                            break;
                                    }
                                }
                            }, 180L);
                        } else {
                            b(new Runnable(this) { // from class: eo3
                                public final /* synthetic */ mo3 b;

                                {
                                    this.b = this;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b72 = b5;
                                    String str4 = sb4;
                                    int i6 = i2;
                                    mo3 mo3Var = this.b;
                                    switch (b72) {
                                        case 0:
                                            mo3Var.f(i6, str4);
                                            break;
                                        case 1:
                                            mo3Var.B = SystemClock.elapsedRealtime() + 400;
                                            mo3Var.g(i6, str4);
                                            break;
                                        case 2:
                                            mo3Var.g(i6, str4);
                                            break;
                                        default:
                                            mo3Var.B = SystemClock.elapsedRealtime() + 400;
                                            mo3Var.g(i6, str4);
                                            break;
                                    }
                                }
                            }, length2);
                        }
                        i4++;
                        split2 = strArr;
                        i = i5;
                        b2 = 0;
                        c = ' ';
                    }
                    b(new jc((byte) 10), 650L);
                    i3++;
                    i = i;
                    b2 = 0;
                    c = ' ';
                }
                b = 1;
                if (str3.startsWith("!")) {
                    str3 = str3.substring(1);
                }
                final byte b8 = 0;
                b(new Runnable(this) { // from class: eo3
                    public final /* synthetic */ mo3 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b72 = b8;
                        String str4 = str3;
                        int i6 = i2;
                        mo3 mo3Var = this.b;
                        switch (b72) {
                            case 0:
                                mo3Var.f(i6, str4);
                                break;
                            case 1:
                                mo3Var.B = SystemClock.elapsedRealtime() + 400;
                                mo3Var.g(i6, str4);
                                break;
                            case 2:
                                mo3Var.g(i6, str4);
                                break;
                            default:
                                mo3Var.B = SystemClock.elapsedRealtime() + 400;
                                mo3Var.g(i6, str4);
                                break;
                        }
                    }
                }, 900L);
            }
            i = i2;
            b3 = b;
            b2 = 0;
            c = ' ';
            j3 = 0;
        }
        b(new do3(this, b3), 1300L);
    }

    public final void m() {
        cn3 cn3Var;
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
            handler.postDelayed(new do3(this, (byte) 0), 350L);
            return;
        }
        if (!this.m) {
            d(null);
            return;
        }
        if (!this.q || this.s || this.t || DictationLid.c == 0 || (cn3Var = this.k) == null) {
            e();
            return;
        }
        this.t = true;
        int i = this.p;
        cn3Var.d();
        cn3 cn3Var2 = this.k;
        DictationLid.i(500, new vg((Object) this, i, (byte) 7), a(), cn3Var2.b(0, cn3Var2.c()));
    }
}
