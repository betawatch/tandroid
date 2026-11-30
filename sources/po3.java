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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class po3 {
    public static final int[] F = {1000, 2000, 5000, 10000};
    public static final String[][] G = {new String[]{"hey guys how are you", "Hey guys, how are you?"}, new String[]{"what do you think about this new feature | I recorded it this morning on my way to the office", "!I recorded it this morning on my way to the office."}, new String[]{"~", ""}, new String[]{"I think dictation looks really nice now and the text keeps every word even when I pause for a while", "I think dictation looks really nice now, and the text keeps every word even when I pause for a while."}, new String[]{"let's test it a bit more | then ship it to everyone this week if nobody finds a problem", "!Then ship it to everyone this week if nobody finds a problem."}};
    public final no3 A;
    public long B;
    public final no3 C;
    public long D;
    public long E;
    public final Context a;
    public final long b;
    public final oo3 c;
    public final boolean d;
    public final Handler e = new Handler(Looper.getMainLooper());
    public final vo3 f;
    public boolean g;
    public boolean h;
    public int i;
    public ArrayList j;
    public fn3 k;
    public cn3 l;
    public boolean m;
    public dn3 n;
    public String o;
    public int p;
    public boolean q;
    public boolean r;
    public boolean s;
    public boolean t;
    public int u;
    public int v;
    public fn3 w;
    public String x;
    public int y;
    public int z;

    public po3(Context context, int i, long j, boolean z, oo3 oo3Var) {
        vo3 vo3Var = new vo3();
        this.f = vo3Var;
        this.j = new ArrayList();
        this.o = "";
        this.A = new no3(this, (byte) 0);
        this.C = new no3(this, (byte) 1);
        this.a = context.getApplicationContext();
        this.b = j;
        this.d = z;
        this.c = oo3Var;
        vo3Var.g = new pa3((byte) 23);
    }

    public final String a() {
        String[] strArr = DictationLid.d;
        cn3 cn3Var = this.l;
        an3[] an3VarArr = DictationAsr.a;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        ArrayList arrayList = (ArrayList) cn3Var.d;
        if (arrayList != null) {
            linkedHashSet.addAll(arrayList);
        }
        if (strArr != null) {
            for (String str : strArr) {
                if (!linkedHashSet.contains(str) && DictationAsr.M(str, cn3Var, false, false) != null) {
                    linkedHashSet.add(str);
                }
            }
        }
        return TextUtils.join(",", linkedHashSet);
    }

    public final void b(Runnable runnable, long j) {
        this.E += j;
        this.e.postAtTime(new ie3(this, runnable, (byte) 21), SystemClock.uptimeMillis() + this.E);
    }

    public final void c() {
        this.h = true;
        this.e.removeCallbacksAndMessages(null);
        dn3 dn3Var = this.n;
        if (dn3Var != null) {
            dn3Var.l = true;
        }
        fn3 fn3Var = this.k;
        if (fn3Var != null) {
            fn3Var.d();
            this.k = null;
        }
    }

    public final void d(String str) {
        if (this.h) {
            return;
        }
        this.h = true;
        this.e.removeCallbacksAndMessages(null);
        dn3 dn3Var = this.n;
        if (dn3Var != null) {
            dn3Var.l = true;
        }
        fn3 fn3Var = this.k;
        if (fn3Var != null) {
            fn3Var.d();
            this.k = null;
        }
        String m = this.m ? this.o : this.f.m();
        StringBuilder p = tn8.p("finish error=", str, " sessions=");
        p.append(this.i);
        p.append(" chars=");
        p.append(m.length());
        Log.d("Dictation", p.toString());
        this.c.a(m, str);
    }

    public final void e() {
        dn3 dn3Var = this.n;
        if (dn3Var != null) {
            dn3Var.o = new go3(this, (byte) 2);
            dn3Var.k = true;
        } else {
            fn3 fn3Var = this.k;
            if (fn3Var != null) {
                fn3Var.d();
            }
        }
    }

    public final void f(int i, String str) {
        boolean z;
        if (this.h) {
            return;
        }
        vo3 vo3Var = this.f;
        boolean g = vo3Var.g(i);
        StringBuilder l = jl9.l(i, "session ", " final ");
        l.append(vo3.b(str));
        ls2.w(l, g ? "" : " (stale)", "Dictation");
        if (g) {
            if (vo3Var.g(i)) {
                String m = vo3Var.m();
                String trim = str.trim();
                if (!trim.isEmpty()) {
                    ArrayList n = vo3.n(trim);
                    ArrayList n2 = vo3.n(vo3Var.b);
                    if (n2.isEmpty() || !vo3.l(n, n2, Math.min(3, n2.size()))) {
                        vo3Var.a(trim, vo3Var.d);
                    } else {
                        vo3Var.b = "";
                        vo3Var.c = trim;
                    }
                }
                vo3Var.c("final");
                z = !m.equals(vo3Var.m());
            } else {
                StringBuilder l2 = jl9.l(i, "session ", " STALE final ignored (current ");
                l2.append(vo3Var.e);
                l2.append(", open ");
                l2.append(vo3Var.f);
                l2.append("): ");
                l2.append(vo3.b(str));
                vo3Var.i(l2.toString());
                z = false;
            }
            if (z) {
                this.c.f(vo3Var.m());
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
        vo3 vo3Var = this.f;
        boolean z = false;
        if (vo3Var.g(i)) {
            String m = vo3Var.m();
            String trim = str.trim();
            if (!str.isEmpty() && Character.isWhitespace(str.charAt(0))) {
                z = true;
            }
            vo3Var.a(trim, z);
            z = !m.equals(vo3Var.m());
        } else {
            StringBuilder l = jl9.l(i, "session ", " STALE partial ignored (current ");
            l.append(vo3Var.e);
            l.append(", open ");
            l.append(vo3Var.f);
            l.append("): ");
            l.append(vo3.b(str));
            vo3Var.i(l.toString());
        }
        if (!z || this.g) {
            return;
        }
        this.c.f(vo3Var.m());
    }

    public final void h() {
        int state;
        AudioRecord audioRecord;
        if (this.d || this.k != null || this.h) {
            return;
        }
        fn3 fn3Var = this.w;
        if (fn3Var != null) {
            this.k = fn3Var;
            fn3Var.g = new ko3(this, (byte) 0);
            this.l = DictationAsr.Y(vn3.c(this.a, this.b));
            return;
        }
        cn3 Y = DictationAsr.Y(vn3.c(this.a, this.b));
        this.l = Y;
        if (Y != null) {
            fn3 fn3Var2 = new fn3();
            this.k = fn3Var2;
            ko3 ko3Var = new ko3(this, (byte) 1);
            byte b = 16;
            try {
                AudioRecord audioRecord2 = new AudioRecord(6, rc1.AUDIO_CONTENT_SAMPLING_RATE, 16, 2, Math.max(AudioRecord.getMinBufferSize(rc1.AUDIO_CONTENT_SAMPLING_RATE, 16, 2), 12800));
                fn3Var2.e = audioRecord2;
                state = audioRecord2.getState();
                audioRecord = fn3Var2.e;
            } catch (Exception e) {
                Log.e("Dictation", "audio capture", e);
                AudioRecord audioRecord3 = fn3Var2.e;
                if (audioRecord3 != null) {
                    audioRecord3.release();
                }
                fn3Var2.e = null;
            }
            if (state != 1) {
                audioRecord.release();
                fn3Var2.e = null;
                Log.d("Dictation", "own audio capture unavailable");
                this.k = null;
                return;
            }
            audioRecord.startRecording();
            Thread thread = new Thread(new ie3(fn3Var2, ko3Var, b), "DictationAudio");
            fn3Var2.f = thread;
            thread.start();
        }
    }

    public final void i(final cn3 cn3Var) {
        final int i = this.p + 1;
        this.p = i;
        this.l = cn3Var;
        DictationAsr.l0((an3) cn3Var.b, false, new bn3() { // from class: io3
            @Override // bn3
            public final void a(boolean z) {
                po3 po3Var = po3.this;
                int i2 = i;
                cn3 cn3Var2 = cn3Var;
                if (po3Var.h || i2 != po3Var.p) {
                    return;
                }
                if (!z) {
                    po3Var.d("speech model download failed");
                    return;
                }
                dn3 dn3Var = po3Var.n;
                if (dn3Var != null) {
                    dn3Var.l = true;
                }
                dn3 dn3Var2 = new dn3(po3Var.k, cn3Var2, new bf(po3Var, i2, cn3Var2, (byte) 4));
                po3Var.n = dn3Var2;
                new Thread(new lh3(dn3Var2, (byte) 15), "DictationAsr").start();
                if (po3Var.g) {
                    po3Var.e();
                }
            }
        });
    }

    public final void j(String str) {
        an3 N;
        if (this.h || !this.m || this.k == null || (N = DictationAsr.N(str)) == null) {
            return;
        }
        this.q = false;
        this.e.removeCallbacks(this.A);
        k(str);
        i(new cn3((Object) N, (Object) str, (Object) this.j, (byte) 0));
    }

    public final void k(String str) {
        if (str != null) {
            String str2 = this.x;
            HashMap hashMap = vn3.a;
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
        cn3 cn3Var;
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
        ls2.w(sb, str, "Dictation");
        final byte b2 = 0;
        Handler handler = this.e;
        final byte b3 = 1;
        if (!z) {
            if (this.k == null) {
                h();
            }
            long j2 = this.b;
            Context context = this.a;
            this.j = vn3.c(context, j2);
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
                String string = ef7.e1().getString("tinylid_lang", null);
                if (string != null) {
                    cn3 cn3Var2 = this.l;
                    byte b4 = 0;
                    an3 M = DictationAsr.M(string, cn3Var2, false, false);
                    if (M != null) {
                        cn3Var = new cn3(M, string, (ArrayList) cn3Var2.d, b4);
                        if (cn3Var != null) {
                            this.l = cn3Var;
                        }
                        handler.postDelayed(this.A, 700L);
                    }
                }
                cn3Var = null;
                if (cn3Var != null) {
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
            sb2.append(ef7.e1().getString("tinylid_lang", null));
            sb2.append(")");
            Log.d("Dictation", sb2.toString());
            i(this.l);
            return;
        }
        this.D = SystemClock.elapsedRealtime();
        long j3 = 0;
        this.E = 0L;
        handler.post(this.C);
        b(new kc((byte) 10), 500L);
        int i = 0;
        while (i < 5) {
            final int i2 = i + 1;
            String[] strArr2 = G[i];
            String str2 = strArr2[b2];
            final String str3 = strArr2[b3];
            b(new Runnable(this) { // from class: lo3
                public final /* synthetic */ po3 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b5 = b2;
                    boolean z2 = true;
                    int i3 = i2;
                    po3 po3Var = this.b;
                    switch (b5) {
                        case 0:
                            po3Var.i = i3;
                            vo3 vo3Var = po3Var.f;
                            if (vo3Var.f) {
                                vo3Var.c("superseded");
                            }
                            vo3Var.e = i3;
                            vo3Var.f = true;
                            vo3Var.b = "";
                            vo3Var.c = "";
                            vo3Var.d = false;
                            vo3Var.i("session " + i3 + " begin");
                            Log.d("Dictation", "session " + i3 + " start (simulated)");
                            break;
                        default:
                            vo3 vo3Var2 = po3Var.f;
                            if (!po3Var.h) {
                                if (!vo3Var2.g(i3) && i3 != po3Var.i) {
                                    z2 = false;
                                }
                                ls2.w(jl9.l(i3, "session ", " no match"), z2 ? "" : " (stale, ignored)", "Dictation");
                                if (z2) {
                                    vo3Var2.f(i3, "no match");
                                    po3Var.c.f(vo3Var2.m());
                                    if (po3Var.g) {
                                        po3Var.d(null);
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
                b(new go3(this, (byte) 3), 60L);
            }
            if (str2.equals("~")) {
                b(new Runnable(this) { // from class: lo3
                    public final /* synthetic */ po3 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b52 = b3;
                        boolean z2 = true;
                        int i3 = i2;
                        po3 po3Var = this.b;
                        switch (b52) {
                            case 0:
                                po3Var.i = i3;
                                vo3 vo3Var = po3Var.f;
                                if (vo3Var.f) {
                                    vo3Var.c("superseded");
                                }
                                vo3Var.e = i3;
                                vo3Var.f = true;
                                vo3Var.b = "";
                                vo3Var.c = "";
                                vo3Var.d = false;
                                vo3Var.i("session " + i3 + " begin");
                                Log.d("Dictation", "session " + i3 + " start (simulated)");
                                break;
                            default:
                                vo3 vo3Var2 = po3Var.f;
                                if (!po3Var.h) {
                                    if (!vo3Var2.g(i3) && i3 != po3Var.i) {
                                        z2 = false;
                                    }
                                    ls2.w(jl9.l(i3, "session ", " no match"), z2 ? "" : " (stale, ignored)", "Dictation");
                                    if (z2) {
                                        vo3Var2.f(i3, "no match");
                                        po3Var.c.f(vo3Var2.m());
                                        if (po3Var.g) {
                                            po3Var.d(null);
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
                            b(new Runnable(this) { // from class: ho3
                                public final /* synthetic */ po3 b;

                                {
                                    this.b = this;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b7 = b6;
                                    String str4 = concat;
                                    int i6 = i2;
                                    po3 po3Var = this.b;
                                    switch (b7) {
                                        case 0:
                                            po3Var.f(i6, str4);
                                            break;
                                        case 1:
                                            po3Var.B = SystemClock.elapsedRealtime() + 400;
                                            po3Var.g(i6, str4);
                                            break;
                                        case 2:
                                            po3Var.g(i6, str4);
                                            break;
                                        default:
                                            po3Var.B = SystemClock.elapsedRealtime() + 400;
                                            po3Var.g(i6, str4);
                                            break;
                                    }
                                }
                            }, length2);
                            final byte b7 = 2;
                            b(new Runnable(this) { // from class: ho3
                                public final /* synthetic */ po3 b;

                                {
                                    this.b = this;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b72 = b7;
                                    String str4 = sb4;
                                    int i6 = i2;
                                    po3 po3Var = this.b;
                                    switch (b72) {
                                        case 0:
                                            po3Var.f(i6, str4);
                                            break;
                                        case 1:
                                            po3Var.B = SystemClock.elapsedRealtime() + 400;
                                            po3Var.g(i6, str4);
                                            break;
                                        case 2:
                                            po3Var.g(i6, str4);
                                            break;
                                        default:
                                            po3Var.B = SystemClock.elapsedRealtime() + 400;
                                            po3Var.g(i6, str4);
                                            break;
                                    }
                                }
                            }, 180L);
                        } else {
                            b(new Runnable(this) { // from class: ho3
                                public final /* synthetic */ po3 b;

                                {
                                    this.b = this;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b72 = b5;
                                    String str4 = sb4;
                                    int i6 = i2;
                                    po3 po3Var = this.b;
                                    switch (b72) {
                                        case 0:
                                            po3Var.f(i6, str4);
                                            break;
                                        case 1:
                                            po3Var.B = SystemClock.elapsedRealtime() + 400;
                                            po3Var.g(i6, str4);
                                            break;
                                        case 2:
                                            po3Var.g(i6, str4);
                                            break;
                                        default:
                                            po3Var.B = SystemClock.elapsedRealtime() + 400;
                                            po3Var.g(i6, str4);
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
                    b(new kc((byte) 10), 650L);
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
                b(new Runnable(this) { // from class: ho3
                    public final /* synthetic */ po3 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b72 = b8;
                        String str4 = str3;
                        int i6 = i2;
                        po3 po3Var = this.b;
                        switch (b72) {
                            case 0:
                                po3Var.f(i6, str4);
                                break;
                            case 1:
                                po3Var.B = SystemClock.elapsedRealtime() + 400;
                                po3Var.g(i6, str4);
                                break;
                            case 2:
                                po3Var.g(i6, str4);
                                break;
                            default:
                                po3Var.B = SystemClock.elapsedRealtime() + 400;
                                po3Var.g(i6, str4);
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
        b(new go3(this, b3), 1300L);
    }

    public final void m() {
        fn3 fn3Var;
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
            handler.postDelayed(new go3(this, (byte) 0), 350L);
            return;
        }
        if (!this.m) {
            d(null);
            return;
        }
        if (!this.q || this.s || this.t || DictationLid.c == 0 || (fn3Var = this.k) == null) {
            e();
            return;
        }
        this.t = true;
        int i = this.p;
        fn3Var.d();
        fn3 fn3Var2 = this.k;
        DictationLid.i(500, new wg((Object) this, i, (byte) 7), a(), fn3Var2.b(0, fn3Var2.c()));
    }
}
