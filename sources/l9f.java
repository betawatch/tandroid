// default package

import android.R;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.StateSet;
import j$.util.DesugarCollections;
import j$.util.Objects;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class l9f {
    public static HashMap Q;
    public static HashMap R;
    public static ArrayList S;
    public static cd1 X;
    private Path D;
    private Path E;
    public int F;
    public int G;
    public float H;
    public float I;
    public Paint J;
    public Paint K;
    public Paint L;
    public float M;
    private Path N;
    public float[] O;
    public int a;
    public int b;
    public int c;
    public int d;
    public float e;
    public Paint f;
    public Paint g;
    private Path h;
    public boolean i;
    public final un j;
    public boolean k;
    public final un l;
    public int m;
    public final n39 n;
    public int o;
    public final n39 p;
    public km9 q;
    public final nb2 r;
    public final oy9 s;
    public final Rect u;
    public final Rect v;
    public final boolean x;
    public boolean y;
    public boolean z;
    public static final int[] P = {R.attr.state_enabled, R.attr.state_pressed};
    public static final Set T = DesugarCollections.synchronizedSet(new HashSet());
    public static final HashMap U = new HashMap();
    public static final HashMap V = new HashMap();
    public static final HashMap W = new HashMap();
    public boolean w = false;
    public boolean A = false;
    public float B = 0.156f;
    public final x84 C = new x84((byte) 1);
    public long t = SystemClock.elapsedRealtime();

    public l9f(nb2 nb2Var, oy9 oy9Var) {
        boolean z = false;
        z = false;
        final byte b = 1;
        this.r = nb2Var;
        this.s = oy9Var;
        Rect rect = new Rect(0, 0, pm.M(30.0f), pm.M(30.0f));
        this.u = rect;
        Rect rect2 = new Rect(rect);
        this.v = rect2;
        rect2.inset(pm.M(8.0f), pm.M(8.0f));
        n39 n39Var = new n39(org.telegram.messenger.beta.R.raw.transcribe_out, pm.M(26.0f), pm.M(26.0f));
        this.p = n39Var;
        n39Var.I(0);
        n39Var.setCallback(nb2Var);
        final byte b2 = z ? (byte) 1 : (byte) 0;
        n39Var.O(19, new Runnable(this) { // from class: h9f
            public final /* synthetic */ l9f b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b2;
                l9f l9fVar = this.b;
                switch (b3) {
                    case 0:
                        l9fVar.p.stop();
                        n39 n39Var2 = l9fVar.n;
                        n39Var2.stop();
                        l9fVar.z = true;
                        l9fVar.y = true;
                        n39Var2.I(0);
                        break;
                    default:
                        l9fVar.n.stop();
                        n39 n39Var3 = l9fVar.p;
                        n39Var3.stop();
                        l9fVar.z = false;
                        l9fVar.y = false;
                        n39Var3.I(0);
                        break;
                }
            }
        });
        n39Var.F(true);
        n39 n39Var2 = new n39(org.telegram.messenger.beta.R.raw.transcribe_in, pm.M(26.0f), pm.M(26.0f));
        this.n = n39Var2;
        n39Var2.I(0);
        n39Var2.setCallback(nb2Var);
        n39Var2.N(nb2Var);
        n39Var2.O(19, new Runnable(this) { // from class: h9f
            public final /* synthetic */ l9f b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b;
                l9f l9fVar = this.b;
                switch (b3) {
                    case 0:
                        l9fVar.p.stop();
                        n39 n39Var22 = l9fVar.n;
                        n39Var22.stop();
                        l9fVar.z = true;
                        l9fVar.y = true;
                        n39Var22.I(0);
                        break;
                    default:
                        l9fVar.n.stop();
                        n39 n39Var3 = l9fVar.p;
                        n39Var3.stop();
                        l9fVar.z = false;
                        l9fVar.y = false;
                        n39Var3.I(0);
                        break;
                }
            }
        });
        n39Var2.F(true);
        this.y = false;
        this.z = false;
        if (nb2Var.getMessageObject() != null && yhf.h(nb2Var.getMessageObject().K1).p()) {
            z = true;
        }
        this.x = z;
        q33 q33Var = q33.h;
        this.l = new un(250L, nb2Var, q33Var);
        this.j = new un(250L, nb2Var, q33Var);
    }

    public static boolean A(n57 n57Var) {
        if (n57Var != null) {
            int i = n57Var.K1;
            if (n57Var.k == null || l(n57Var) || F(n57Var) || !TextUtils.isEmpty(n57Var.k.voiceTranscription)) {
                return false;
            }
            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
            rd7 w1 = rd7.w1(i);
            if (!yhf.h(i).p() && w1.N3 != 0 && connectionsManager.getCurrentTime() <= w1.N3 && w1.O3 <= 0) {
                return true;
            }
        }
        return false;
    }

    public static void B(n57 n57Var) {
        Integer valueOf = Integer.valueOf(v(n57Var));
        n57 n57Var2 = (n57) U.remove(valueOf);
        Runnable runnable = (Runnable) V.remove(valueOf);
        q(valueOf);
        if (n57Var2 == null) {
            return;
        }
        if (runnable != null) {
            runnable.run();
        }
        HashMap hashMap = R;
        if (hashMap != null) {
            hashMap.remove(valueOf);
        }
        n57[] n57VarArr = {n57Var2, n57Var};
        for (int i = 0; i < 2; i++) {
            a9c a9cVar = n57VarArr[i].k;
            if (a9cVar != null && a9cVar.voiceTranscriptionLocal && !a9cVar.voiceTranscriptionFinal) {
                a9cVar.voiceTranscription = null;
                a9cVar.voiceTranscriptionWords = null;
                a9cVar.voiceTranscriptionLocal = false;
                a9cVar.voiceTranscriptionOpen = false;
            }
        }
        if (i21.a) {
            xc4.b("local transcription of msg_id=" + n57Var.j1() + " stopped");
        }
        jq7.f(n57Var2.K1).k(jq7.C1, n57Var2);
    }

    public static void C(n57 n57Var, gb2 gb2Var) {
        int i = n57Var.K1;
        if (R == null) {
            R = new HashMap();
        }
        Integer valueOf = Integer.valueOf(v(n57Var));
        R.put(valueOf, n57Var);
        U.put(valueOf, n57Var);
        sc4.I(i);
        File P2 = sc4.P(n57Var.k, false, true);
        if (P2 != null && P2.exists()) {
            D(n57Var, P2.getAbsolutePath());
            return;
        }
        String t = sc4.t(null, n57Var.I0());
        jq7 f = jq7.f(i);
        i9f i9fVar = new i9f(t, f, n57Var, gb2Var);
        f.a(i9fVar, jq7.a2);
        f.a(i9fVar, jq7.b2);
        V.put(valueOf, new qwe((Object) f, (Object) i9fVar, (byte) 14));
        sc4.I(i).a0(n57Var.I0(), n57Var, 3, 0);
    }

    public static void D(n57 n57Var, String str) {
        boolean z;
        int i = n57Var.K1;
        long E0 = n57.E0(n57Var.k);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        final qg2 w0 = DictationAsr.w0(un3.g(E0));
        if (i21.a) {
            xc4.b("local transcription of msg_id=" + n57Var.j1() + " with " + w0);
        }
        Integer valueOf = Integer.valueOf(v(n57Var));
        wm3 y = DictationAsr.y(i, E0, n57Var);
        HashMap hashMap = V;
        j9f j9fVar = new j9f(valueOf, n57Var, i, E0, elapsedRealtime);
        boolean[] zArr = {false};
        Context context = a.b;
        ExecutorService executorService = DictationLid.a;
        ym3[] k0 = DictationAsr.k0();
        int length = k0.length;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                z = false;
                break;
            }
            ym3 ym3Var = k0[i2];
            if (DictationAsr.M(ym3Var) && DictationAsr.U(ym3Var)) {
                z = true;
                break;
            }
            i2++;
        }
        DictationLid.a(context, z, true);
        if (w0 != null && !DictationAsr.R((ym3) w0.b) && DictationAsr.M((ym3) w0.b)) {
            DictationAsr.M0((ym3) w0.b, false, new zm3() { // from class: rm3
                @Override // zm3
                public final void a(boolean z2) {
                    qg2 qg2Var = qg2.this;
                    ym3[] ym3VarArr = DictationAsr.a;
                    if (z2) {
                        new Thread(new lm3(qg2Var, (byte) 0), "DictationAsr").start();
                    }
                }
            });
        }
        new Thread(new ib7((Object) str, (Object) zArr, (Object) j9fVar, (Object) w0, (Object) y, (byte) 28), "DictationAsrFile").start();
        hashMap.put(valueOf, new tm1(zArr, (byte) 2));
    }

    public static void E(final n57 n57Var, boolean z, final gb2 gb2Var) {
        String str;
        if (n57Var == null || n57Var.k == null || !n57Var.D4()) {
            return;
        }
        final int i = n57Var.K1;
        final long elapsedRealtime = SystemClock.elapsedRealtime();
        r2c p1 = rd7.w1(i).p1(n57Var.k.peer_id);
        final long m = pth.m(p1);
        a9c a9cVar = n57Var.k;
        final int i2 = a9cVar.id;
        final byte b = 1;
        if (!z) {
            B(n57Var);
            HashMap hashMap = R;
            if (hashMap != null) {
                hashMap.remove(Integer.valueOf(v(n57Var)));
            }
            a9c a9cVar2 = n57Var.k;
            a9cVar2.voiceTranscriptionOpen = false;
            a9cVar2.voiceTranscriptionExpanded = true;
            hg7.c0(i).j2(m, i2, n57Var.k);
            pm.h3(new Runnable() { // from class: f9f
                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = b;
                    n57 n57Var2 = n57Var;
                    int i3 = i;
                    switch (b2) {
                        case 0:
                            jq7 f = jq7.f(i3);
                            Boolean bool = Boolean.TRUE;
                            f.k(jq7.C1, n57Var2, null, null, bool, bool);
                            break;
                        default:
                            jq7.f(i3).k(jq7.C1, n57Var2, null, null, Boolean.FALSE, null);
                            break;
                    }
                }
            });
            return;
        }
        a9cVar.voiceTranscriptionExpanded = true;
        if (a9cVar.voiceTranscription != null && a9cVar.voiceTranscriptionFinal && (!a9cVar.voiceTranscriptionLocal || F(n57Var))) {
            u(n57Var);
            n57Var.k.voiceTranscriptionOpen = true;
            hg7.c0(i).j2(m, i2, n57Var.k);
            pm.h3(new Runnable() { // from class: f9f
                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = r3;
                    n57 n57Var2 = n57Var;
                    int i3 = i;
                    switch (b2) {
                        case 0:
                            jq7 f = jq7.f(i3);
                            Boolean bool = Boolean.TRUE;
                            f.k(jq7.C1, n57Var2, null, null, bool, bool);
                            break;
                        default:
                            jq7.f(i3).k(jq7.C1, n57Var2, null, null, Boolean.FALSE, null);
                            break;
                    }
                }
            });
            return;
        }
        if (F(n57Var)) {
            qg2 w0 = DictationAsr.w0(un3.g(n57.E0(n57Var.k)));
            if (w0 == null) {
                str = null;
            } else {
                if (!DictationAsr.m0((ym3) w0.b)) {
                    C(n57Var, gb2Var);
                    return;
                }
                str = (String) w0.c;
            }
            s(n57Var, str);
            return;
        }
        if (m(n57Var)) {
            r(n57Var);
            return;
        }
        if (i21.a) {
            xc4.b("sending Transcription request, msg_id=" + i2 + " dialog_id=" + m);
        }
        hg7.c0(i).j2(m, i2, n57Var.k);
        gge ggeVar = new gge();
        ggeVar.peer = p1;
        ggeVar.msg_id = i2;
        if (R == null) {
            R = new HashMap();
        }
        final Integer valueOf = Integer.valueOf(v(n57Var));
        R.put(valueOf, n57Var);
        T.remove(valueOf);
        ConnectionsManager.getInstance(i).sendRequest(ggeVar, new RequestDelegate() { // from class: g9f
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, bvb bvbVar) {
                long j;
                boolean z2;
                String str2;
                boolean remove = l9f.T.remove(valueOf);
                int i3 = i2;
                if (remove) {
                    if (i21.a) {
                        xc4.b("Transcription reply for msg_id=" + i3 + " dropped: on-device now");
                        return;
                    }
                    return;
                }
                boolean z3 = tLObject instanceof tpd;
                int i4 = i;
                gb2 gb2Var2 = gb2Var;
                n57 n57Var2 = n57Var;
                String str3 = "";
                if (z3) {
                    tpd tpdVar = (tpd) tLObject;
                    String str4 = tpdVar.text;
                    long j2 = tpdVar.transcription_id;
                    boolean z4 = tpdVar.pending;
                    boolean z5 = !z4;
                    if (!TextUtils.isEmpty(str4)) {
                        str3 = str4;
                    } else if (z4) {
                        str3 = null;
                    }
                    if ((tpdVar.flags & 2) != 0) {
                        rd7 w1 = rd7.w1(i4);
                        int i5 = tpdVar.trial_remains_num;
                        if (i5 != w1.O3) {
                            w1.O3 = i5;
                            w1.d4.edit().putInt("transcribeAudioTrialCurrentNumber", w1.O3).apply();
                        }
                        rd7 w12 = rd7.w1(i4);
                        int i6 = tpdVar.trial_remains_until_date;
                        if (i6 != w12.N3) {
                            w12.N3 = i6;
                            w12.d4.edit().putInt("transcribeAudioTrialCooldownUntil", w12.N3).apply();
                            pm.h3(new i87(w12, (byte) 2));
                        }
                        pm.h3(new qwe((Object) gb2Var2, (Object) tpdVar, (byte) 13));
                    }
                    HashMap hashMap2 = l9f.Q;
                    if (hashMap2 == null) {
                        hashMap2 = new HashMap();
                        l9f.Q = hashMap2;
                    }
                    hashMap2.put(Long.valueOf(j2), n57Var2);
                    n57Var2.k.voiceTranscriptionId = j2;
                    j = j2;
                    z2 = z5;
                } else {
                    if (bvbVar != null && (str2 = bvbVar.text) != null && str2.startsWith("FLOOD_WAIT_")) {
                        rd7 w13 = rd7.w1(i4);
                        if (w13.O3 != 0) {
                            w13.O3 = 0;
                            w13.d4.edit().putInt("transcribeAudioTrialCurrentNumber", w13.O3).apply();
                        }
                        rd7 w14 = rd7.w1(i4);
                        int intValue = Utilities.A(bvbVar.text).intValue() + ConnectionsManager.getInstance(i4).getCurrentTime();
                        if (intValue != w14.N3) {
                            w14.N3 = intValue;
                            w14.d4.edit().putInt("transcribeAudioTrialCooldownUntil", w14.N3).apply();
                            pm.h3(new i87(w14, (byte) 2));
                        }
                        pm.h3(new m0f(n57Var2, gb2Var2, i4, (byte) 1));
                        return;
                    }
                    j = 0;
                    z2 = true;
                }
                String str5 = str3;
                long elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
                l9f.u(n57Var2);
                a9c a9cVar3 = n57Var2.k;
                a9cVar3.voiceTranscriptionOpen = true;
                a9cVar3.voiceTranscriptionFinal = z2;
                a9cVar3.voiceTranscriptionLocal = false;
                a9cVar3.voiceTranscriptionWords = null;
                if (i21.a) {
                    xc4.b("Transcription request sent, received final=" + z2 + " id=" + j + " text=" + str5);
                }
                hg7 c0 = hg7.c0(i4);
                c0.a.b(new s00((Object) c0, i3, m, (Object) n57Var2.k, (Object) str5, (byte) 8));
                if (z2) {
                    pm.i3(new e9f(n57Var2, j, str5, (byte) 1), Math.max(0L, 350 - elapsedRealtime2));
                }
            }
        }, yhf.h(i).p() ? (byte) 0 : ConnectionsManager.USE_IPV4_ONLY);
    }

    public static boolean F(n57 n57Var) {
        if (n57Var != null) {
            int i = n57Var.K1;
            if ((n57.f5(n57Var.k) || n57Var.u4()) && ((m(n57Var) || DictationAsr.S(i)) && DictationAsr.T(i) && n57Var.P0() * 16000.0d * 4.0d < 3.145728E8d)) {
                return true;
            }
        }
        return false;
    }

    public static void a(Path path, int i, int i2, int i3, int i4, float f, float f2) {
        float a = s3i.a(f, 0.0f, 1.0f);
        float a2 = s3i.a(f2, 0.0f, 1.0f) - a;
        if (a2 <= 0.0f) {
            return;
        }
        if (i4 == 1) {
            pm.P.set(i - i3, i2, i, i2 + i3);
        } else if (i4 == 2) {
            pm.P.set(i - i3, i2 - i3, i, i2);
        } else if (i4 == 3) {
            pm.P.set(i, i2 - i3, i + i3, i2);
        } else if (i4 == 4) {
            pm.P.set(i, i2, i + i3, i2 + i3);
        }
        path.addArc(pm.P, (a * 90.0f) + ((i4 * 90) - 180), a2 * 90.0f);
    }

    public static void b(Path path, int i, int i2, int i3, int i4, float f, float f2, float f3, float f4) {
        if (f <= f2) {
            float f5 = f4 - f3;
            a(path, i, i2, i3, i4, Math.max(0.0f, f - f3) / f5, (Math.min(f2, f4) - f3) / f5);
        } else {
            float f6 = f4 - f3;
            a(path, i, i2, i3, i4, (f - f3) / f6, 1.0f);
            a(path, i, i2, i3, i4, 0.0f, (f2 - f3) / f6);
        }
    }

    public static void c(Path path, int i, int i2, int i3, int i4, float f, float f2) {
        if (i == i3 && i2 == i4) {
            return;
        }
        float a = s3i.a(f, 0.0f, 1.0f);
        if (s3i.a(f2, 0.0f, 1.0f) - a <= 0.0f) {
            return;
        }
        path.moveTo(pm.Y1(a, i, i3), pm.Y1(a, i2, i4));
        path.lineTo(pm.Y1(r8, i, i3), pm.Y1(r8, i2, i4));
    }

    public static void d(Path path, int i, int i2, int i3, int i4, float f, float f2, float f3, float f4) {
        if (i == i3 && i2 == i4) {
            return;
        }
        if (f <= f2) {
            float f5 = f4 - f3;
            c(path, i, i2, i3, i4, Math.max(0.0f, f - f3) / f5, (Math.min(f2, f4) - f3) / f5);
        } else {
            float f6 = f4 - f3;
            c(path, i, i2, i3, i4, (f - f3) / f6, 1.0f);
            c(path, i, i2, i3, i4, 0.0f, (f2 - f3) / f6);
        }
    }

    public static boolean e(n57 n57Var) {
        if (n57Var != null) {
            int i = n57Var.K1;
            if (n57Var.k != null) {
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
                rd7 w1 = rd7.w1(i);
                if (l(n57Var)) {
                    return true;
                }
                if (w1.M3 > 0 && n57Var.P0() <= w1.r4.h2.f()) {
                    return w1.N3 == 0 || connectionsManager.getCurrentTime() > w1.N3 || w1.O3 > 0;
                }
            }
        }
        return false;
    }

    public static void f(n57 n57Var) {
        if (!k(n57Var)) {
            if (n(n57Var)) {
                E(n57Var, false, null);
                return;
            }
            return;
        }
        int i = n57Var.K1;
        Integer valueOf = Integer.valueOf(v(n57Var));
        a9c a9cVar = n57Var.k;
        HashMap hashMap = R;
        if (hashMap != null && hashMap.remove(valueOf) != null) {
            T.add(valueOf);
        }
        HashMap hashMap2 = Q;
        if (hashMap2 != null) {
            long j = a9cVar.voiceTranscriptionId;
            if (j != 0) {
                hashMap2.remove(Long.valueOf(j));
            }
        }
        a9cVar.voiceTranscription = null;
        a9cVar.voiceTranscriptionWords = null;
        a9cVar.voiceTranscriptionId = 0L;
        a9cVar.voiceTranscriptionFinal = false;
        a9cVar.voiceTranscriptionOpen = false;
        hg7 c0 = hg7.c0(i);
        c0.a.b(new s00((Object) c0, n57Var.j1(), n57.E0(n57Var.k), (Object) a9cVar, (Object) null, (byte) 8));
        if (i21.a) {
            xc4.b("server transcription of msg_id=" + n57Var.j1() + " pending while on-device now: transcribing on the device");
        }
        qg2 w0 = DictationAsr.w0(un3.g(n57.E0(n57Var.k)));
        int i2 = jq7.C1;
        if (w0 == null || DictationAsr.m0((ym3) w0.b)) {
            jq7.f(i).k(i2, n57Var, null, null, Boolean.FALSE, null);
        } else {
            C(n57Var, null);
            jq7.f(i).k(i2, n57Var);
        }
    }

    public static boolean h(n57 n57Var, long j, String str) {
        try {
            HashMap hashMap = Q;
            n57 n57Var2 = n57Var == null ? (hashMap == null || !hashMap.containsKey(Long.valueOf(j))) ? null : (n57) Q.remove(Long.valueOf(j)) : n57Var;
            if (n57Var2 != null && n57Var2.k != null) {
                HashMap hashMap2 = R;
                if (hashMap2 != null) {
                    hashMap2.remove(Integer.valueOf(v(n57Var2)));
                }
                a9c a9cVar = n57Var2.k;
                a9cVar.voiceTranscriptionFinal = true;
                a9cVar.voiceTranscriptionLocal = false;
                a9cVar.voiceTranscriptionWords = null;
                hg7 c0 = hg7.c0(n57Var2.K1);
                c0.a.b(new s00((Object) c0, n57Var2.j1(), n57.E0(n57Var2.k), (Object) n57Var2.k, (Object) str, (byte) 8));
                pm.h3(new e9f(n57Var2, j, str, (byte) 0));
                return true;
            }
        } catch (Exception unused) {
        }
        return false;
    }

    public static int i(int i) {
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
        rd7 w1 = rd7.w1(i);
        if (w1.M3 <= 0) {
            return 0;
        }
        return (w1.N3 == 0 || connectionsManager.getCurrentTime() > w1.N3) ? w1.M3 : w1.O3;
    }

    public static boolean k(n57 n57Var) {
        if (n57Var != null && n57Var.k != null && F(n57Var) && !m(n57Var)) {
            a9c a9cVar = n57Var.k;
            if (!a9cVar.voiceTranscriptionLocal && !a9cVar.voiceTranscriptionFinal) {
                if (!U.containsKey(Integer.valueOf(v(n57Var)))) {
                    return a9cVar.voiceTranscriptionOpen || o(n57Var);
                }
            }
        }
        return false;
    }

    public static boolean l(n57 n57Var) {
        if (n57Var != null && n57Var.k != null) {
            rd7 w1 = rd7.w1(n57Var.K1);
            jlb O0 = w1.O0(Long.valueOf(n57Var.y0()));
            if (lc2.n0(O0) && O0.level >= w1.r4.r2.f()) {
                return true;
            }
        }
        return false;
    }

    public static boolean m(n57 n57Var) {
        return n57Var != null && pth.B(n57.E0(n57Var.k));
    }

    public static boolean n(n57 n57Var) {
        a9c a9cVar;
        if (n57Var != null && (a9cVar = n57Var.k) != null && ((n57.f5(a9cVar) || n57Var.u4()) && n57Var.D4())) {
            a9c a9cVar2 = n57Var.k;
            if (a9cVar2.voiceTranscriptionOpen && a9cVar2.voiceTranscriptionFinal && a9cVar2.voiceTranscription != null && a9cVar2.voiceTranscriptionLocal && !F(n57Var) && ((yhf.h(n57Var.K1).p() || e(n57Var)) && !o(n57Var))) {
                return true;
            }
        }
        return k(n57Var);
    }

    public static boolean o(n57 n57Var) {
        a9c a9cVar;
        HashMap hashMap = R;
        if (hashMap != null && (hashMap.containsValue(n57Var) || R.containsKey(Integer.valueOf(v(n57Var))))) {
            return true;
        }
        HashMap hashMap2 = Q;
        return (hashMap2 == null || n57Var == null || (a9cVar = n57Var.k) == null || !hashMap2.containsKey(Long.valueOf(a9cVar.voiceTranscriptionId))) ? false : true;
    }

    public static boolean p(n57 n57Var) {
        if (!n57Var.u4()) {
            return true;
        }
        ArrayList arrayList = S;
        return arrayList != null && arrayList.contains(Integer.valueOf(v(n57Var)));
    }

    public static void q(Integer num) {
        cd1 cd1Var;
        HashMap hashMap = W;
        hashMap.remove(num);
        if (!hashMap.isEmpty() || (cd1Var = X) == null) {
            return;
        }
        cd1Var.b();
        X = null;
    }

    public static void r(n57 n57Var) {
        q(Integer.valueOf(v(n57Var)));
        U.remove(Integer.valueOf(v(n57Var)));
        V.remove(Integer.valueOf(v(n57Var)));
        HashMap hashMap = R;
        if (hashMap != null) {
            hashMap.remove(Integer.valueOf(v(n57Var)));
        }
        if (i21.a) {
            xc4.b("local transcription of msg_id=" + n57Var.j1() + " failed");
        }
        jq7.f(n57Var.K1).k(jq7.C1, n57Var);
    }

    public static void s(n57 n57Var, String str) {
        r(n57Var);
        if (i21.a) {
            xc4.b("local transcription of msg_id=" + n57Var.j1() + ": no model and no auto-download, opening speech settings (lang=" + str + ")");
        }
        e T2 = LaunchActivity.T();
        if (T2 != null) {
            T2.presentFragment(new ena(str));
        }
    }

    public static void u(n57 n57Var) {
        if (n57Var == null || p(n57Var)) {
            return;
        }
        ArrayList arrayList = S;
        if (arrayList == null) {
            arrayList = new ArrayList(1);
            S = arrayList;
        }
        arrayList.add(Integer.valueOf(v(n57Var)));
    }

    public static int v(n57 n57Var) {
        if (n57Var == null) {
            return 0;
        }
        return Objects.hash(Integer.valueOf(n57Var.K1), Long.valueOf(n57.E0(n57Var.k)), Integer.valueOf(n57Var.j1()));
    }

    public static void z(n57 n57Var, boolean z) {
        a9c a9cVar = n57Var.k;
        if (a9cVar != null) {
            a9cVar.voiceTranscriptionForce = true;
            hg7.c0(n57Var.K1).j2(n57.E0(n57Var.k), n57Var.j1(), n57Var.k);
            if (z) {
                pm.h3(new ws1(n57Var, (byte) 4));
            }
        }
    }

    public final int G() {
        return this.u.width();
    }

    public final void g(Canvas canvas, float f) {
        float f2;
        boolean z;
        float[] fArr;
        Rect rect = this.u;
        this.v.set(rect.left - pm.M(8.0f), rect.top - pm.M(8.0f), pm.M(8.0f) + rect.right, pm.M(8.0f) + rect.bottom);
        Path path = this.D;
        if (path == null) {
            this.D = new Path();
        } else {
            path.rewind();
        }
        RectF rectF = pm.P;
        rectF.set(rect);
        Path path2 = this.D;
        float f3 = this.F;
        path2.addRoundRect(rectF, f3, f3, Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.D);
        float f4 = this.e * f;
        float f5 = 1.0f;
        if (f4 > 0.0f) {
            nb2 nb2Var = ((ta2) this).Y.a;
            nb2Var.T3();
            Paint g2 = nb2Var.W5.f6() ? nb2Var.g2(1.0f, 1) : nb2Var.j2("paintChatTimeBackground");
            int alpha = g2.getAlpha();
            g2.setAlpha((int) (alpha * f4));
            canvas.drawRect(rect, g2);
            g2.setAlpha(alpha);
        }
        Paint paint = this.f;
        if (paint != null) {
            int alpha2 = paint.getAlpha();
            this.f.setAlpha((int) (alpha2 * f));
            canvas.drawRect(rect, this.f);
            this.f.setAlpha(alpha2);
        }
        km9 km9Var = this.q;
        if (km9Var != null) {
            km9Var.setBounds(rect);
            this.q.draw(canvas);
        }
        canvas.restore();
        boolean z2 = false;
        float f6 = this.l.f(false, this.k ? 1.0f : 0.0f);
        if (f6 > 0.0f) {
            long elapsedRealtime = (long) ((SystemClock.elapsedRealtime() - this.t) * 0.75f);
            float[] fArr2 = this.O;
            if (fArr2 == null) {
                fArr2 = new float[2];
                this.O = fArr2;
            }
            long j = elapsedRealtime % 5400;
            float f7 = (1520 * j) / 5400.0f;
            fArr2[0] = f7 - 20.0f;
            fArr2[1] = f7;
            int i = 0;
            while (true) {
                fArr = this.O;
                if (i >= 4) {
                    break;
                }
                float f8 = fArr[1];
                int i2 = i * 1350;
                boolean z3 = z2;
                x84 x84Var = this.C;
                fArr[1] = (x84Var.getInterpolation((j - i2) / 667.0f) * 250.0f) + f8;
                float[] fArr3 = this.O;
                fArr3[z3 ? 1 : 0] = (x84Var.getInterpolation((j - (i2 + 667)) / 667.0f) * 250.0f) + fArr3[z3 ? 1 : 0];
                i++;
                f5 = f5;
                z2 = z3 ? 1 : 0;
            }
            f2 = f5;
            z = z2;
            Path path3 = this.h;
            if (path3 == null) {
                this.h = new Path();
            } else {
                path3.rewind();
            }
            float max = Math.max(40.0f * f6, fArr[1] - fArr[z ? 1 : 0]);
            float f9 = ((f2 - f6) * max * (this.k ? 0.0f : f2)) + fArr[z ? 1 : 0];
            float f10 = (max * f6) + f9;
            float f11 = f9 % 360.0f;
            float f12 = f10 % 360.0f;
            if (f11 < 0.0f) {
                f11 += 360.0f;
            }
            float f13 = f11;
            if (f12 < 0.0f) {
                f12 += 360.0f;
            }
            float f14 = f12;
            Path path4 = this.h;
            int centerX = rect.centerX();
            int i3 = rect.top;
            d(path4, centerX, i3, rect.right - this.F, i3, f13, f14, 0.0f, this.H);
            b(this.h, rect.right, rect.top, this.G, 1, f13, f14, this.H, this.I);
            Path path5 = this.h;
            int i4 = rect.right;
            int i5 = rect.top;
            int i6 = this.F;
            int i7 = i5 + i6;
            int i8 = rect.bottom - i6;
            float f15 = this.I;
            d(path5, i4, i7, i4, i8, f13, f14, f15, 180.0f - f15);
            b(this.h, rect.right, rect.bottom, this.G, 2, f13, f14, 180.0f - this.I, 180.0f - this.H);
            Path path6 = this.h;
            int i9 = rect.right;
            int i10 = this.F;
            int i11 = i9 - i10;
            int i12 = rect.bottom;
            int i13 = rect.left + i10;
            float f16 = this.H;
            d(path6, i11, i12, i13, i12, f13, f14, 180.0f - f16, f16 + 180.0f);
            b(this.h, rect.left, rect.bottom, this.G, 3, f13, f14, this.H + 180.0f, this.I + 180.0f);
            Path path7 = this.h;
            int i14 = rect.left;
            int i15 = rect.bottom;
            int i16 = this.F;
            int i17 = i15 - i16;
            int i18 = rect.top + i16;
            float f17 = this.I;
            d(path7, i14, i17, i14, i18, f13, f14, f17 + 180.0f, 360.0f - f17);
            b(this.h, rect.left, rect.top, this.G, 4, f13, f14, 360.0f - this.I, 360.0f - this.H);
            d(this.h, rect.left + this.F, rect.top, rect.centerX(), rect.top, f13, f14, 360.0f - this.H, 360.0f);
            this.g.setStrokeWidth(pm.M(1.5f));
            int alpha3 = this.g.getAlpha();
            this.g.setAlpha((int) (alpha3 * f));
            canvas.drawPath(this.h, this.g);
            this.g.setAlpha(alpha3);
            this.r.invalidate();
        } else {
            f2 = 1.0f;
            z = false;
        }
        canvas.save();
        canvas.translate(pm.M(-13.0f) + rect.centerX(), pm.M(-13.0f) + rect.centerY());
        canvas.saveLayerAlpha(0.0f, 0.0f, pm.M(26.0f), pm.M(26.0f), jq7.d4, 31);
        if (this.y) {
            n39 n39Var = this.n;
            n39Var.setAlpha((int) (this.m * f));
            n39Var.draw(canvas);
        } else {
            n39 n39Var2 = this.p;
            n39Var2.setAlpha((int) (this.o * f));
            n39Var2.draw(canvas);
        }
        float e = this.j.e((!this.i || this.y || this.k) ? z : true);
        if (e > 0.0f) {
            canvas.save();
            canvas.translate(pm.M(18.0f), pm.M(12.0f));
            if (this.J == null) {
                Paint paint2 = new Paint(1);
                this.J = paint2;
                paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
            }
            RectF rectF2 = pm.P;
            rectF2.set(0.0f, -pm.M(0.4f), pm.M(6.666f), pm.M(8.733f));
            canvas.scale(e, e, rectF2.centerX(), rectF2.centerY());
            canvas.drawRoundRect(rectF2, pm.M(2.0f), pm.M(2.0f), this.J);
            Paint paint3 = this.K;
            if (paint3 == null) {
                paint3 = new Paint(1);
                this.K = paint3;
            }
            paint3.setColor(this.c);
            int i19 = (int) (e * 255.0f);
            this.K.setAlpha(i19);
            rectF2.set(0.0f, pm.M(3.33f), pm.M(6.666f), pm.M(8.33f));
            canvas.drawRoundRect(rectF2, pm.M(1.33f), pm.M(1.33f), this.K);
            if (this.N == null || Math.abs(this.M - pm.p) > 0.1f) {
                this.M = pm.p;
                Path path8 = new Path();
                this.N = path8;
                path8.moveTo(pm.M(1.66f), pm.M(3.33f));
                this.N.lineTo(pm.M(1.66f), pm.M(2.0f));
                rectF2.set(pm.M(1.66f), pm.M(0.33f), pm.M(4.99f), pm.M(3.6599998f));
                this.N.arcTo(rectF2, -180.0f, 180.0f, z);
                this.N.lineTo(pm.M(5.0f), pm.M(3.33f));
            }
            if (this.L == null) {
                Paint paint4 = new Paint(1);
                this.L = paint4;
                paint4.setStyle(Paint.Style.STROKE);
            }
            this.L.setStrokeWidth(pm.M(f2));
            this.L.setColor(this.c);
            this.L.setAlpha(i19);
            canvas.drawPath(this.N, this.L);
            canvas.restore();
        }
        canvas.restore();
        canvas.restore();
    }

    public final int j() {
        return this.u.height();
    }

    public final void t() {
        boolean z;
        a9c a9cVar;
        nb2 nb2Var = this.r;
        if (nb2Var != null) {
            this.w = false;
            n57 messageObject = nb2Var.getMessageObject();
            if (this.z && messageObject != null && (a9cVar = messageObject.k) != null && a9cVar.voiceTranscriptionExpanded && messageObject.S2 && messageObject.C()) {
                km9 km9Var = this.q;
                if (km9Var != null) {
                    km9Var.setState(StateSet.NOTHING);
                    nb2Var.invalidate();
                }
                this.A = false;
                int i = messageObject.K1;
                messageObject.k.voiceTranscriptionExpanded = false;
                hg7.c0(i).j2(n57.E0(messageObject.k), messageObject.j1(), messageObject.k);
                jq7 f = jq7.f(i);
                Boolean bool = Boolean.TRUE;
                f.k(jq7.C1, messageObject, null, null, bool, bool);
                return;
            }
            boolean z2 = this.z;
            boolean z3 = !z2;
            boolean z4 = this.x;
            if (z2) {
                y(false, true);
                w(false, true);
                z = true;
            } else {
                z = !this.k;
                if ((z4 || e(nb2Var.getMessageObject()) || F(nb2Var.getMessageObject())) && nb2Var.getMessageObject().D4()) {
                    w(true, true);
                }
            }
            km9 km9Var2 = this.q;
            if (km9Var2 != null) {
                km9Var2.setState(StateSet.NOTHING);
                nb2Var.invalidate();
            }
            this.A = false;
            if (z) {
                if (z4 || z2) {
                    if (!z2) {
                        this.w = true;
                    }
                    E(nb2Var.getMessageObject(), z3, nb2Var.getDelegate());
                } else if (e(nb2Var.getMessageObject()) || F(nb2Var.getMessageObject()) || !(nb2Var.getMessageObject() == null || nb2Var.getMessageObject().k == null || TextUtils.isEmpty(nb2Var.getMessageObject().k.voiceTranscription))) {
                    E(nb2Var.getMessageObject(), z3, nb2Var.getDelegate());
                } else if (nb2Var.getDelegate() != null) {
                    if (rd7.w1(nb2Var.g6).M3 > 0) {
                        nb2Var.getDelegate().u0(3);
                    } else {
                        nb2Var.getDelegate().u0(0);
                    }
                }
            }
        }
    }

    public final void w(boolean z, boolean z2) {
        this.k = z;
        oy9 oy9Var = this.s;
        if (!oy9Var.z && z && oy9Var.B.c <= 0.0f) {
            oy9Var.A = SystemClock.elapsedRealtime();
        }
        oy9Var.z = z;
        nb2 nb2Var = oy9Var.n;
        if (nb2Var != null) {
            nb2Var.invalidate();
        }
        un unVar = this.l;
        if (!z2) {
            unVar.g(this.k, true);
        } else if (unVar.c <= 0.0f) {
            this.t = SystemClock.elapsedRealtime();
        }
        nb2 nb2Var2 = this.r;
        if (nb2Var2 != null) {
            nb2Var2.invalidate();
        }
    }

    public final void x(boolean z, boolean z2) {
        nb2 nb2Var;
        if (this.i != z && (nb2Var = this.r) != null) {
            nb2Var.invalidate();
        }
        this.i = z;
        if (z2) {
            return;
        }
        this.j.g(z, true);
    }

    public final void y(boolean z, boolean z2) {
        boolean z3 = this.z;
        if (!z3 && z && this.w) {
            this.w = false;
            ((ta2) this).Y.a.W2 = true;
        }
        this.z = z;
        n39 n39Var = this.p;
        n39 n39Var2 = this.n;
        if (!z2) {
            this.y = z;
            n39Var2.stop();
            n39Var.stop();
            n39Var2.I(0);
            n39Var.I(0);
        } else if (z) {
            if (!z3) {
                this.y = false;
                n39Var2.I(0);
                n39Var.I(0);
                n39Var.start();
            }
        } else if (z3) {
            this.y = true;
            n39Var.I(0);
            n39Var2.I(0);
            n39Var2.start();
        }
        nb2 nb2Var = this.r;
        if (nb2Var != null) {
            nb2Var.invalidate();
        }
    }
}
