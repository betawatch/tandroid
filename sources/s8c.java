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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public abstract class s8c {
    public static HashMap P;
    public static HashMap Q;
    public static ArrayList R;
    public static gd1 W;
    private Path C;
    private Path D;
    public int E;
    public int F;
    public float G;
    public float H;
    public Paint I;
    public Paint J;
    public Paint K;
    public float L;
    private Path M;
    public float[] N;
    public int a;
    public int b;
    public int c;
    public int d;
    public float e;
    public Paint f;
    public Paint g;
    private Path h;
    public boolean i;
    public final tm j;
    public boolean k;
    public final tm l;
    public int m;
    public final l79 n;
    public int o;
    public final l79 p;
    public eg0 q;
    public final ld2 r;
    public final i4a s;
    public final Rect u;
    public final Rect v;
    public final boolean x;
    public boolean y;
    public boolean z;
    public static final int[] O = {R.attr.state_enabled, R.attr.state_pressed};
    public static final Set S = DesugarCollections.synchronizedSet(new HashSet());
    public static final HashMap T = new HashMap();
    public static final HashMap U = new HashMap();
    public static final HashMap V = new HashMap();
    public boolean w = false;
    public boolean A = false;
    public final ya4 B = new ya4((byte) 1);
    public long t = SystemClock.elapsedRealtime();

    public s8c(ld2 ld2Var, i4a i4aVar) {
        boolean z = false;
        z = false;
        final byte b = 1;
        this.r = ld2Var;
        this.s = i4aVar;
        Rect rect = new Rect(0, 0, ol.M(30.0f), ol.M(30.0f));
        this.u = rect;
        Rect rect2 = new Rect(rect);
        this.v = rect2;
        rect2.inset(ol.M(8.0f), ol.M(8.0f));
        l79 l79Var = new l79(org.telegram.messenger.beta.R.raw.transcribe_out, ol.M(26.0f), ol.M(26.0f));
        this.p = l79Var;
        l79Var.H(0);
        l79Var.setCallback(ld2Var);
        final byte b2 = z ? (byte) 1 : (byte) 0;
        l79Var.N(19, new Runnable(this) { // from class: o8c
            public final /* synthetic */ s8c b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b2;
                s8c s8cVar = this.b;
                switch (b3) {
                    case 0:
                        s8cVar.p.stop();
                        l79 l79Var2 = s8cVar.n;
                        l79Var2.stop();
                        s8cVar.z = true;
                        s8cVar.y = true;
                        l79Var2.H(0);
                        break;
                    default:
                        s8cVar.n.stop();
                        l79 l79Var3 = s8cVar.p;
                        l79Var3.stop();
                        s8cVar.z = false;
                        s8cVar.y = false;
                        l79Var3.H(0);
                        break;
                }
            }
        });
        l79Var.E(true);
        l79 l79Var2 = new l79(org.telegram.messenger.beta.R.raw.transcribe_in, ol.M(26.0f), ol.M(26.0f));
        this.n = l79Var2;
        l79Var2.H(0);
        l79Var2.setCallback(ld2Var);
        l79Var2.M(ld2Var);
        l79Var2.N(19, new Runnable(this) { // from class: o8c
            public final /* synthetic */ s8c b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b;
                s8c s8cVar = this.b;
                switch (b3) {
                    case 0:
                        s8cVar.p.stop();
                        l79 l79Var22 = s8cVar.n;
                        l79Var22.stop();
                        s8cVar.z = true;
                        s8cVar.y = true;
                        l79Var22.H(0);
                        break;
                    default:
                        s8cVar.n.stop();
                        l79 l79Var3 = s8cVar.p;
                        l79Var3.stop();
                        s8cVar.z = false;
                        s8cVar.y = false;
                        l79Var3.H(0);
                        break;
                }
            }
        });
        l79Var2.E(true);
        this.y = false;
        this.z = false;
        if (ld2Var.getMessageObject() != null && ygc.h(ld2Var.getMessageObject().K1).p()) {
            z = true;
        }
        this.x = z;
        j63 j63Var = j63.h;
        this.l = new tm(250L, ld2Var, j63Var);
        this.j = new tm(250L, ld2Var, j63Var);
    }

    public static boolean A(t87 t87Var) {
        if (t87Var != null) {
            int i = t87Var.K1;
            if (t87Var.k == null || l(t87Var) || F(t87Var) || !TextUtils.isEmpty(t87Var.k.voiceTranscription)) {
                return false;
            }
            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
            zg7 s1 = zg7.s1(i);
            if (!ygc.h(i).p() && s1.I3 != 0 && connectionsManager.getCurrentTime() <= s1.I3 && s1.J3 <= 0) {
                return true;
            }
        }
        return false;
    }

    public static void B(t87 t87Var) {
        Integer valueOf = Integer.valueOf(v(t87Var));
        t87 t87Var2 = (t87) T.remove(valueOf);
        Runnable runnable = (Runnable) U.remove(valueOf);
        q(valueOf);
        if (t87Var2 == null) {
            return;
        }
        if (runnable != null) {
            runnable.run();
        }
        HashMap hashMap = Q;
        if (hashMap != null) {
            hashMap.remove(valueOf);
        }
        t87[] t87VarArr = {t87Var2, t87Var};
        for (int i = 0; i < 2; i++) {
            TLRPC.Message message = t87VarArr[i].k;
            if (message != null && message.voiceTranscriptionLocal && !message.voiceTranscriptionFinal) {
                message.voiceTranscription = null;
                message.voiceTranscriptionWords = null;
                message.voiceTranscriptionLocal = false;
                message.voiceTranscriptionOpen = false;
            }
        }
        if (d21.a) {
            ve4.b("local transcription of msg_id=" + t87Var.e1() + " stopped");
        }
        es7.f(t87Var2.K1).k(es7.A1, t87Var2);
    }

    public static void C(t87 t87Var, fd2 fd2Var) {
        int i = t87Var.K1;
        if (Q == null) {
            Q = new HashMap();
        }
        Integer valueOf = Integer.valueOf(v(t87Var));
        Q.put(valueOf, t87Var);
        T.put(valueOf, t87Var);
        qe4.H(i);
        File O2 = qe4.O(t87Var.k, false, true);
        if (O2 != null && O2.exists()) {
            D(t87Var, O2.getAbsolutePath());
            return;
        }
        String s = qe4.s(null, t87Var.F0());
        es7 f = es7.f(i);
        p8c p8cVar = new p8c(s, f, t87Var, fd2Var);
        f.a(p8cVar, es7.Y1);
        f.a(p8cVar, es7.Z1);
        U.put(valueOf, new ieb((Object) f, (Object) p8cVar, (byte) 27));
        qe4.H(i).Z(t87Var.F0(), t87Var, 3, 0);
    }

    public static void D(t87 t87Var, String str) {
        int i = t87Var.K1;
        long B0 = t87.B0(t87Var.k);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        no3 c0 = DictationAsr.c0(ip3.d(B0));
        if (d21.a) {
            ve4.b("local transcription of msg_id=" + t87Var.e1() + " with " + c0);
        }
        Integer valueOf = Integer.valueOf(v(t87Var));
        HashMap hashMap = U;
        q8c q8cVar = new q8c(valueOf, t87Var, i, B0, elapsedRealtime);
        boolean z = false;
        boolean[] zArr = {false};
        Context context = a.b;
        ExecutorService executorService = DictationLid.a;
        lo3[] S2 = DictationAsr.S();
        int length = S2.length;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                break;
            }
            lo3 lo3Var = S2[i2];
            if (DictationAsr.z(lo3Var) && DictationAsr.F(lo3Var)) {
                z = true;
                break;
            }
            i2++;
        }
        DictationLid.a(context, z, true);
        new Thread(new cp1(str, zArr, q8cVar, c0, (byte) 14), "DictationAsrFile").start();
        hashMap.put(valueOf, new pn1(zArr, (byte) 2));
    }

    public static void E(final t87 t87Var, boolean z, final fd2 fd2Var) {
        String str;
        if (t87Var == null || t87Var.k == null || !t87Var.p4()) {
            return;
        }
        final int i = t87Var.K1;
        final long elapsedRealtime = SystemClock.elapsedRealtime();
        TLRPC.InputPeer m1 = zg7.s1(i).m1(t87Var.k.peer_id);
        final long m = uh3.m(m1);
        TLRPC.Message message = t87Var.k;
        final int i2 = message.id;
        final byte b = 1;
        if (!z) {
            B(t87Var);
            HashMap hashMap = Q;
            if (hashMap != null) {
                hashMap.remove(Integer.valueOf(v(t87Var)));
            }
            t87Var.k.voiceTranscriptionOpen = false;
            pj7 a0 = pj7.a0(i);
            a0.a.c(new ub7(a0, i2, m, (TLObject) t87Var.k, (byte) 11));
            ol.d3(new Runnable() { // from class: m8c
                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = b;
                    t87 t87Var2 = t87Var;
                    int i3 = i;
                    switch (b2) {
                        case 0:
                            es7 f = es7.f(i3);
                            Boolean bool = Boolean.TRUE;
                            f.k(es7.A1, t87Var2, null, null, bool, bool);
                            break;
                        default:
                            es7.f(i3).k(es7.A1, t87Var2, null, null, Boolean.FALSE, null);
                            break;
                    }
                }
            });
            return;
        }
        if (message.voiceTranscription != null && message.voiceTranscriptionFinal && (!message.voiceTranscriptionLocal || F(t87Var))) {
            u(t87Var);
            t87Var.k.voiceTranscriptionOpen = true;
            pj7 a02 = pj7.a0(i);
            a02.a.c(new ub7(a02, i2, m, (TLObject) t87Var.k, (byte) 11));
            ol.d3(new Runnable() { // from class: m8c
                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = r3;
                    t87 t87Var2 = t87Var;
                    int i3 = i;
                    switch (b2) {
                        case 0:
                            es7 f = es7.f(i3);
                            Boolean bool = Boolean.TRUE;
                            f.k(es7.A1, t87Var2, null, null, bool, bool);
                            break;
                        default:
                            es7.f(i3).k(es7.A1, t87Var2, null, null, Boolean.FALSE, null);
                            break;
                    }
                }
            });
            return;
        }
        if (F(t87Var)) {
            no3 c0 = DictationAsr.c0(ip3.d(t87.B0(t87Var.k)));
            if (c0 == null) {
                str = null;
            } else {
                if (!DictationAsr.U((lo3) c0.b)) {
                    C(t87Var, fd2Var);
                    return;
                }
                str = c0.t();
            }
            s(t87Var, str);
            return;
        }
        if (m(t87Var)) {
            r(t87Var);
            return;
        }
        if (d21.a) {
            ve4.b("sending Transcription request, msg_id=" + i2 + " dialog_id=" + m);
        }
        TLRPC.TL_messages_transcribeAudio tL_messages_transcribeAudio = new TLRPC.TL_messages_transcribeAudio();
        tL_messages_transcribeAudio.peer = m1;
        tL_messages_transcribeAudio.msg_id = i2;
        if (Q == null) {
            Q = new HashMap();
        }
        final Integer valueOf = Integer.valueOf(v(t87Var));
        Q.put(valueOf, t87Var);
        S.remove(valueOf);
        ConnectionsManager.getInstance(i).sendRequest(tL_messages_transcribeAudio, new RequestDelegate() { // from class: n8c
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                long j;
                boolean z2;
                String str2;
                boolean remove = s8c.S.remove(valueOf);
                int i3 = i2;
                if (remove) {
                    if (d21.a) {
                        ve4.b("Transcription reply for msg_id=" + i3 + " dropped: on-device now");
                        return;
                    }
                    return;
                }
                boolean z3 = tLObject instanceof TLRPC.TL_messages_transcribedAudio;
                byte b2 = 8;
                int i4 = i;
                fd2 fd2Var2 = fd2Var;
                t87 t87Var2 = t87Var;
                String str3 = "";
                if (z3) {
                    TLRPC.TL_messages_transcribedAudio tL_messages_transcribedAudio = (TLRPC.TL_messages_transcribedAudio) tLObject;
                    String str4 = tL_messages_transcribedAudio.text;
                    long j2 = tL_messages_transcribedAudio.transcription_id;
                    boolean z4 = tL_messages_transcribedAudio.pending;
                    boolean z5 = !z4;
                    if (!TextUtils.isEmpty(str4)) {
                        str3 = str4;
                    } else if (z4) {
                        str3 = null;
                    }
                    if ((tL_messages_transcribedAudio.flags & 2) != 0) {
                        zg7 s1 = zg7.s1(i4);
                        int i5 = tL_messages_transcribedAudio.trial_remains_num;
                        if (i5 != s1.J3) {
                            s1.J3 = i5;
                            s1.Y3.edit().putInt("transcribeAudioTrialCurrentNumber", s1.J3).apply();
                        }
                        zg7 s12 = zg7.s1(i4);
                        int i6 = tL_messages_transcribedAudio.trial_remains_until_date;
                        if (i6 != s12.I3) {
                            s12.I3 = i6;
                            s12.Y3.edit().putInt("transcribeAudioTrialCooldownUntil", s12.I3).apply();
                            ol.d3(new oc7(s12, b2));
                        }
                        ol.d3(new ieb(fd2Var2, tL_messages_transcribedAudio, (byte) 26));
                    }
                    HashMap hashMap2 = s8c.P;
                    if (hashMap2 == null) {
                        hashMap2 = new HashMap();
                        s8c.P = hashMap2;
                    }
                    hashMap2.put(Long.valueOf(j2), t87Var2);
                    t87Var2.k.voiceTranscriptionId = j2;
                    j = j2;
                    z2 = z5;
                } else {
                    if (tL_error != null && (str2 = tL_error.text) != null && str2.startsWith("FLOOD_WAIT_")) {
                        zg7 s13 = zg7.s1(i4);
                        if (s13.J3 != 0) {
                            s13.J3 = 0;
                            s13.Y3.edit().putInt("transcribeAudioTrialCurrentNumber", s13.J3).apply();
                        }
                        zg7 s14 = zg7.s1(i4);
                        int intValue = Utilities.z(tL_error.text).intValue() + ConnectionsManager.getInstance(i4).getCurrentTime();
                        if (intValue != s14.I3) {
                            s14.I3 = intValue;
                            s14.Y3.edit().putInt("transcribeAudioTrialCooldownUntil", s14.I3).apply();
                            ol.d3(new oc7(s14, b2));
                        }
                        ol.d3(new q49(t87Var2, fd2Var2, i4, (byte) 29));
                        return;
                    }
                    j = 0;
                    z2 = true;
                }
                String str5 = str3;
                long elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
                s8c.u(t87Var2);
                TLRPC.Message message2 = t87Var2.k;
                message2.voiceTranscriptionOpen = true;
                message2.voiceTranscriptionFinal = z2;
                message2.voiceTranscriptionLocal = false;
                message2.voiceTranscriptionWords = null;
                if (d21.a) {
                    ve4.b("Transcription request sent, received final=" + z2 + " id=" + j + " text=" + str5);
                }
                pj7 a03 = pj7.a0(i4);
                a03.a.c(new uz((Object) a03, i3, m, (Object) t87Var2.k, (Object) str5, (byte) 6));
                if (z2) {
                    ol.e3(new l8c(t87Var2, j, str5, (byte) 1), Math.max(0L, 350 - elapsedRealtime2));
                }
            }
        }, ygc.h(i).p() ? (byte) 0 : ConnectionsManager.USE_IPV4_ONLY);
    }

    public static boolean F(t87 t87Var) {
        if (t87Var != null) {
            int i = t87Var.K1;
            if ((t87.Q4(t87Var.k) || t87Var.g4()) && ((m(t87Var) || DictationAsr.E(i)) && DictationAsr.x(i) && qp3.h() && t87Var.L0() * 16000.0d * 4.0d < 3.145728E8d)) {
                return true;
            }
        }
        return false;
    }

    public static void a(Path path, int i, int i2, int i3, int i4, float f, float f2) {
        float a = zze.a(f, 0.0f, 1.0f);
        float a2 = zze.a(f2, 0.0f, 1.0f) - a;
        if (a2 <= 0.0f) {
            return;
        }
        if (i4 == 1) {
            ol.P.set(i - i3, i2, i, i2 + i3);
        } else if (i4 == 2) {
            ol.P.set(i - i3, i2 - i3, i, i2);
        } else if (i4 == 3) {
            ol.P.set(i, i2 - i3, i + i3, i2);
        } else if (i4 == 4) {
            ol.P.set(i, i2, i + i3, i2 + i3);
        }
        path.addArc(ol.P, (a * 90.0f) + ((i4 * 90) - 180), a2 * 90.0f);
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
        float a = zze.a(f, 0.0f, 1.0f);
        if (zze.a(f2, 0.0f, 1.0f) - a <= 0.0f) {
            return;
        }
        path.moveTo(ol.V1(a, i, i3), ol.V1(a, i2, i4));
        path.lineTo(ol.V1(r8, i, i3), ol.V1(r8, i2, i4));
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

    public static boolean e(t87 t87Var) {
        if (t87Var == null) {
            return false;
        }
        int i = t87Var.K1;
        if (t87Var.k == null) {
            return false;
        }
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
        zg7 s1 = zg7.s1(i);
        if (l(t87Var)) {
            return true;
        }
        if (s1.H3 <= 0 || t87Var.L0() > s1.l4.Y1.f()) {
            return false;
        }
        return s1.I3 == 0 || connectionsManager.getCurrentTime() > s1.I3 || s1.J3 > 0;
    }

    public static void f(t87 t87Var) {
        if (!k(t87Var)) {
            if (n(t87Var)) {
                E(t87Var, false, null);
                return;
            }
            return;
        }
        int i = t87Var.K1;
        Integer valueOf = Integer.valueOf(v(t87Var));
        TLRPC.Message message = t87Var.k;
        HashMap hashMap = Q;
        if (hashMap != null && hashMap.remove(valueOf) != null) {
            S.add(valueOf);
        }
        HashMap hashMap2 = P;
        if (hashMap2 != null) {
            long j = message.voiceTranscriptionId;
            if (j != 0) {
                hashMap2.remove(Long.valueOf(j));
            }
        }
        message.voiceTranscription = null;
        message.voiceTranscriptionWords = null;
        message.voiceTranscriptionId = 0L;
        message.voiceTranscriptionFinal = false;
        message.voiceTranscriptionOpen = false;
        pj7 a0 = pj7.a0(i);
        a0.a.c(new uz((Object) a0, t87Var.e1(), t87.B0(t87Var.k), (Object) message, (Object) null, (byte) 6));
        if (d21.a) {
            ve4.b("server transcription of msg_id=" + t87Var.e1() + " pending while on-device now: transcribing on the device");
        }
        no3 c0 = DictationAsr.c0(ip3.d(t87.B0(t87Var.k)));
        int i2 = es7.A1;
        if (c0 == null || DictationAsr.U((lo3) c0.b)) {
            es7.f(i).k(i2, t87Var, null, null, Boolean.FALSE, null);
        } else {
            C(t87Var, null);
            es7.f(i).k(i2, t87Var);
        }
    }

    public static boolean h(t87 t87Var, long j, String str) {
        try {
            HashMap hashMap = P;
            t87 t87Var2 = t87Var == null ? (hashMap == null || !hashMap.containsKey(Long.valueOf(j))) ? null : (t87) P.remove(Long.valueOf(j)) : t87Var;
            if (t87Var2 != null && t87Var2.k != null) {
                HashMap hashMap2 = Q;
                if (hashMap2 != null) {
                    hashMap2.remove(Integer.valueOf(v(t87Var2)));
                }
                TLRPC.Message message = t87Var2.k;
                message.voiceTranscriptionFinal = true;
                message.voiceTranscriptionLocal = false;
                message.voiceTranscriptionWords = null;
                pj7 a0 = pj7.a0(t87Var2.K1);
                a0.a.c(new uz((Object) a0, t87Var2.e1(), t87.B0(t87Var2.k), (Object) t87Var2.k, (Object) str, (byte) 6));
                ol.d3(new l8c(t87Var2, j, str, (byte) 0));
                return true;
            }
        } catch (Exception unused) {
        }
        return false;
    }

    public static int i(int i) {
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
        zg7 s1 = zg7.s1(i);
        if (s1.H3 <= 0) {
            return 0;
        }
        return (s1.I3 == 0 || connectionsManager.getCurrentTime() > s1.I3) ? s1.H3 : s1.J3;
    }

    public static boolean k(t87 t87Var) {
        if (t87Var != null && t87Var.k != null && F(t87Var) && !m(t87Var)) {
            TLRPC.Message message = t87Var.k;
            if (!message.voiceTranscriptionLocal && !message.voiceTranscriptionFinal) {
                if (!T.containsKey(Integer.valueOf(v(t87Var)))) {
                    return message.voiceTranscriptionOpen || o(t87Var);
                }
            }
        }
        return false;
    }

    public static boolean l(t87 t87Var) {
        if (t87Var == null || t87Var.k == null) {
            return false;
        }
        zg7 s1 = zg7.s1(t87Var.K1);
        TLRPC.Chat M0 = s1.M0(Long.valueOf(t87Var.x0()));
        return ne2.n0(M0) && M0.level >= s1.l4.i2.f();
    }

    public static boolean m(t87 t87Var) {
        return t87Var != null && uh3.B(t87.B0(t87Var.k));
    }

    public static boolean n(t87 t87Var) {
        TLRPC.Message message;
        if (t87Var != null && (message = t87Var.k) != null && ((t87.Q4(message) || t87Var.g4()) && t87Var.p4())) {
            TLRPC.Message message2 = t87Var.k;
            if (message2.voiceTranscriptionOpen && message2.voiceTranscriptionFinal && message2.voiceTranscription != null && message2.voiceTranscriptionLocal && !F(t87Var) && ((ygc.h(t87Var.K1).p() || e(t87Var)) && !o(t87Var))) {
                return true;
            }
        }
        return k(t87Var);
    }

    public static boolean o(t87 t87Var) {
        TLRPC.Message message;
        HashMap hashMap = Q;
        if (hashMap != null && (hashMap.containsValue(t87Var) || Q.containsKey(Integer.valueOf(v(t87Var))))) {
            return true;
        }
        HashMap hashMap2 = P;
        return (hashMap2 == null || t87Var == null || (message = t87Var.k) == null || !hashMap2.containsKey(Long.valueOf(message.voiceTranscriptionId))) ? false : true;
    }

    public static boolean p(t87 t87Var) {
        if (R != null) {
            return !t87Var.g4() || R.contains(Integer.valueOf(v(t87Var)));
        }
        return false;
    }

    public static void q(Integer num) {
        gd1 gd1Var;
        HashMap hashMap = V;
        hashMap.remove(num);
        if (!hashMap.isEmpty() || (gd1Var = W) == null) {
            return;
        }
        gd1Var.e();
        W = null;
    }

    public static void r(t87 t87Var) {
        q(Integer.valueOf(v(t87Var)));
        T.remove(Integer.valueOf(v(t87Var)));
        U.remove(Integer.valueOf(v(t87Var)));
        HashMap hashMap = Q;
        if (hashMap != null) {
            hashMap.remove(Integer.valueOf(v(t87Var)));
        }
        if (d21.a) {
            ve4.b("local transcription of msg_id=" + t87Var.e1() + " failed");
        }
        es7.f(t87Var.K1).k(es7.A1, t87Var);
    }

    public static void s(t87 t87Var, String str) {
        r(t87Var);
        if (d21.a) {
            ve4.b("local transcription of msg_id=" + t87Var.e1() + ": no model and no auto-download, opening speech settings (lang=" + str + ")");
        }
        e S2 = LaunchActivity.S();
        if (S2 != null) {
            S2.presentFragment(new oua(str));
        }
    }

    public static void u(t87 t87Var) {
        if (t87Var == null || p(t87Var)) {
            return;
        }
        ArrayList arrayList = R;
        if (arrayList == null) {
            arrayList = new ArrayList(1);
            R = arrayList;
        }
        arrayList.add(Integer.valueOf(v(t87Var)));
    }

    public static int v(t87 t87Var) {
        if (t87Var == null) {
            return 0;
        }
        return Objects.hash(Integer.valueOf(t87Var.K1), Long.valueOf(t87.B0(t87Var.k)), Integer.valueOf(t87Var.e1()));
    }

    public static void z(t87 t87Var, boolean z) {
        TLRPC.Message message = t87Var.k;
        if (message != null) {
            message.voiceTranscriptionForce = true;
            pj7 a0 = pj7.a0(t87Var.K1);
            long B0 = t87.B0(t87Var.k);
            a0.a.c(new ub7(a0, t87Var.e1(), B0, (TLObject) t87Var.k, (byte) 11));
            if (z) {
                ol.d3(new du1(t87Var, (byte) 4));
            }
        }
    }

    public final int G() {
        return this.u.width();
    }

    public final void g(Canvas canvas, float f) {
        boolean z;
        float f2;
        float[] fArr;
        Rect rect = this.u;
        this.v.set(rect.left - ol.M(8.0f), rect.top - ol.M(8.0f), ol.M(8.0f) + rect.right, ol.M(8.0f) + rect.bottom);
        Path path = this.C;
        if (path == null) {
            this.C = new Path();
        } else {
            path.rewind();
        }
        RectF rectF = ol.P;
        rectF.set(rect);
        Path path2 = this.C;
        float f3 = this.E;
        path2.addRoundRect(rectF, f3, f3, Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.C);
        float f4 = this.e * f;
        if (f4 > 0.0f) {
            ld2 ld2Var = ((tc2) this).X.a;
            Paint c2 = ld2Var.T5.P5() ? ld2Var.c2("paintChatActionBackground") : ld2Var.c2("paintChatTimeBackground");
            int alpha = c2.getAlpha();
            c2.setAlpha((int) (alpha * f4));
            ld2Var.y();
            canvas.drawRect(rect, c2);
            if (c2 == ld2Var.c2("paintChatActionBackground") && ld2Var.i2()) {
                int alpha2 = xtb.h2.getAlpha();
                xtb.h2.setAlpha((int) (alpha2 * f4));
                canvas.drawRect(rect, xtb.h2);
                xtb.h2.setAlpha(alpha2);
            }
            c2.setAlpha(alpha);
        }
        Paint paint = this.f;
        if (paint != null) {
            int alpha3 = paint.getAlpha();
            this.f.setAlpha((int) (alpha3 * f));
            canvas.drawRect(rect, this.f);
            this.f.setAlpha(alpha3);
        }
        eg0 eg0Var = this.q;
        if (eg0Var != null) {
            eg0Var.setBounds(rect);
            this.q.draw(canvas);
        }
        canvas.restore();
        boolean z2 = false;
        float e = this.l.e(false, this.k ? 1.0f : 0.0f);
        if (e > 0.0f) {
            long elapsedRealtime = (long) ((SystemClock.elapsedRealtime() - this.t) * 0.75f);
            float[] fArr2 = this.N;
            if (fArr2 == null) {
                fArr2 = new float[2];
                this.N = fArr2;
            }
            long j = elapsedRealtime % 5400;
            float f5 = (1520 * j) / 5400.0f;
            fArr2[0] = f5 - 20.0f;
            fArr2[1] = f5;
            int i = 0;
            while (true) {
                fArr = this.N;
                if (i >= 4) {
                    break;
                }
                float f6 = fArr[1];
                int i2 = i * 1350;
                boolean z3 = z2;
                ya4 ya4Var = this.B;
                fArr[1] = (ya4Var.getInterpolation((j - i2) / 667.0f) * 250.0f) + f6;
                float[] fArr3 = this.N;
                fArr3[z3 ? 1 : 0] = (ya4Var.getInterpolation((j - (i2 + 667)) / 667.0f) * 250.0f) + fArr3[z3 ? 1 : 0];
                i++;
                z2 = z3 ? 1 : 0;
            }
            z = z2;
            f2 = 1.0f;
            Path path3 = this.h;
            if (path3 == null) {
                this.h = new Path();
            } else {
                path3.rewind();
            }
            float max = Math.max(40.0f * e, fArr[1] - fArr[z ? 1 : 0]);
            float f7 = ((1.0f - e) * max * (this.k ? 0.0f : 1.0f)) + fArr[z ? 1 : 0];
            float f8 = (max * e) + f7;
            float f9 = f7 % 360.0f;
            float f10 = f8 % 360.0f;
            if (f9 < 0.0f) {
                f9 += 360.0f;
            }
            float f11 = f9;
            if (f10 < 0.0f) {
                f10 += 360.0f;
            }
            float f12 = f10;
            Path path4 = this.h;
            int centerX = rect.centerX();
            int i3 = rect.top;
            d(path4, centerX, i3, rect.right - this.E, i3, f11, f12, 0.0f, this.G);
            b(this.h, rect.right, rect.top, this.F, 1, f11, f12, this.G, this.H);
            Path path5 = this.h;
            int i4 = rect.right;
            int i5 = rect.top;
            int i6 = this.E;
            int i7 = i5 + i6;
            int i8 = rect.bottom - i6;
            float f13 = this.H;
            d(path5, i4, i7, i4, i8, f11, f12, f13, 180.0f - f13);
            b(this.h, rect.right, rect.bottom, this.F, 2, f11, f12, 180.0f - this.H, 180.0f - this.G);
            Path path6 = this.h;
            int i9 = rect.right;
            int i10 = this.E;
            int i11 = i9 - i10;
            int i12 = rect.bottom;
            int i13 = rect.left + i10;
            float f14 = this.G;
            d(path6, i11, i12, i13, i12, f11, f12, 180.0f - f14, f14 + 180.0f);
            b(this.h, rect.left, rect.bottom, this.F, 3, f11, f12, this.G + 180.0f, this.H + 180.0f);
            Path path7 = this.h;
            int i14 = rect.left;
            int i15 = rect.bottom;
            int i16 = this.E;
            int i17 = i15 - i16;
            int i18 = rect.top + i16;
            float f15 = this.H;
            d(path7, i14, i17, i14, i18, f11, f12, f15 + 180.0f, 360.0f - f15);
            b(this.h, rect.left, rect.top, this.F, 4, f11, f12, 360.0f - this.H, 360.0f - this.G);
            d(this.h, rect.left + this.E, rect.top, rect.centerX(), rect.top, f11, f12, 360.0f - this.G, 360.0f);
            this.g.setStrokeWidth(ol.M(1.5f));
            int alpha4 = this.g.getAlpha();
            this.g.setAlpha((int) (alpha4 * f));
            canvas.drawPath(this.h, this.g);
            this.g.setAlpha(alpha4);
            this.r.invalidate();
        } else {
            z = false;
            f2 = 1.0f;
        }
        canvas.save();
        canvas.translate(ol.M(-13.0f) + rect.centerX(), ol.M(-13.0f) + rect.centerY());
        canvas.saveLayerAlpha(0.0f, 0.0f, ol.M(26.0f), ol.M(26.0f), es7.d4, 31);
        if (this.y) {
            l79 l79Var = this.n;
            l79Var.setAlpha((int) (this.m * f));
            l79Var.draw(canvas);
        } else {
            l79 l79Var2 = this.p;
            l79Var2.setAlpha((int) (this.o * f));
            l79Var2.draw(canvas);
        }
        float d = this.j.d((!this.i || this.y || this.k) ? z : true);
        if (d > 0.0f) {
            canvas.save();
            canvas.translate(ol.M(18.0f), ol.M(12.0f));
            if (this.I == null) {
                Paint paint2 = new Paint(1);
                this.I = paint2;
                paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
            }
            RectF rectF2 = ol.P;
            rectF2.set(0.0f, -ol.M(0.4f), ol.M(6.666f), ol.M(8.733f));
            canvas.scale(d, d, rectF2.centerX(), rectF2.centerY());
            canvas.drawRoundRect(rectF2, ol.M(2.0f), ol.M(2.0f), this.I);
            Paint paint3 = this.J;
            if (paint3 == null) {
                paint3 = new Paint(1);
                this.J = paint3;
            }
            paint3.setColor(this.c);
            int i19 = (int) (d * 255.0f);
            this.J.setAlpha(i19);
            rectF2.set(0.0f, ol.M(3.33f), ol.M(6.666f), ol.M(8.33f));
            canvas.drawRoundRect(rectF2, ol.M(1.33f), ol.M(1.33f), this.J);
            if (this.M == null || Math.abs(this.L - ol.p) > 0.1f) {
                this.L = ol.p;
                Path path8 = new Path();
                this.M = path8;
                path8.moveTo(ol.M(1.66f), ol.M(3.33f));
                this.M.lineTo(ol.M(1.66f), ol.M(2.0f));
                rectF2.set(ol.M(1.66f), ol.M(0.33f), ol.M(4.99f), ol.M(3.6599998f));
                this.M.arcTo(rectF2, -180.0f, 180.0f, z);
                this.M.lineTo(ol.M(5.0f), ol.M(3.33f));
            }
            if (this.K == null) {
                Paint paint4 = new Paint(1);
                this.K = paint4;
                paint4.setStyle(Paint.Style.STROKE);
            }
            this.K.setStrokeWidth(ol.M(f2));
            this.K.setColor(this.c);
            this.K.setAlpha(i19);
            canvas.drawPath(this.M, this.K);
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
        ld2 ld2Var = this.r;
        if (ld2Var != null) {
            this.w = false;
            boolean z2 = this.z;
            boolean z3 = !z2;
            boolean z4 = this.x;
            if (z2) {
                y(false, true);
                w(false, true);
                z = true;
            } else {
                z = !this.k;
                if ((z4 || e(ld2Var.getMessageObject()) || F(ld2Var.getMessageObject())) && ld2Var.getMessageObject().p4()) {
                    w(true, true);
                }
            }
            eg0 eg0Var = this.q;
            if (eg0Var != null) {
                eg0Var.setState(StateSet.NOTHING);
                ld2Var.invalidate();
            }
            this.A = false;
            if (z) {
                if (z4 || z2) {
                    if (!z2) {
                        this.w = true;
                    }
                    E(ld2Var.getMessageObject(), z3, ld2Var.getDelegate());
                } else if (e(ld2Var.getMessageObject()) || F(ld2Var.getMessageObject()) || !(ld2Var.getMessageObject() == null || ld2Var.getMessageObject().k == null || TextUtils.isEmpty(ld2Var.getMessageObject().k.voiceTranscription))) {
                    E(ld2Var.getMessageObject(), z3, ld2Var.getDelegate());
                } else if (ld2Var.getDelegate() != null) {
                    if (zg7.s1(ld2Var.d6).H3 > 0) {
                        ld2Var.getDelegate().Y(3);
                    } else {
                        ld2Var.getDelegate().Y(0);
                    }
                }
            }
        }
    }

    public final void w(boolean z, boolean z2) {
        this.k = z;
        i4a i4aVar = this.s;
        if (!i4aVar.z && z && i4aVar.B.c <= 0.0f) {
            i4aVar.A = SystemClock.elapsedRealtime();
        }
        i4aVar.z = z;
        ld2 ld2Var = i4aVar.n;
        if (ld2Var != null) {
            ld2Var.invalidate();
        }
        tm tmVar = this.l;
        if (!z2) {
            tmVar.f(this.k, true);
        } else if (tmVar.c <= 0.0f) {
            this.t = SystemClock.elapsedRealtime();
        }
        ld2 ld2Var2 = this.r;
        if (ld2Var2 != null) {
            ld2Var2.invalidate();
        }
    }

    public final void x(boolean z, boolean z2) {
        ld2 ld2Var;
        if (this.i != z && (ld2Var = this.r) != null) {
            ld2Var.invalidate();
        }
        this.i = z;
        if (z2) {
            return;
        }
        this.j.f(z, true);
    }

    public final void y(boolean z, boolean z2) {
        boolean z3 = this.z;
        if (!z3 && z && this.w) {
            this.w = false;
            ((tc2) this).X.a.T2 = true;
        }
        this.z = z;
        l79 l79Var = this.p;
        l79 l79Var2 = this.n;
        if (!z2) {
            this.y = z;
            l79Var2.stop();
            l79Var.stop();
            l79Var2.H(0);
            l79Var.H(0);
        } else if (z) {
            if (!z3) {
                this.y = false;
                l79Var2.H(0);
                l79Var.H(0);
                l79Var.start();
            }
        } else if (z3) {
            this.y = true;
            l79Var.H(0);
            l79Var2.H(0);
            l79Var2.start();
        }
        ld2 ld2Var = this.r;
        if (ld2Var != null) {
            ld2Var.invalidate();
        }
    }
}
