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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public abstract class abc {
    public static HashMap P;
    public static HashMap Q;
    public static ArrayList R;
    public static rd1 W;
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
    public final fn j;
    public boolean k;
    public final fn l;
    public int m;
    public final z99 n;
    public int o;
    public final z99 p;
    public pg0 q;
    public final td2 r;
    public final o6a s;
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
    public final eb4 B = new eb4((byte) 1);
    public long t = SystemClock.elapsedRealtime();

    public abc(td2 td2Var, o6a o6aVar) {
        boolean z = false;
        z = false;
        final byte b = 1;
        this.r = td2Var;
        this.s = o6aVar;
        Rect rect = new Rect(0, 0, am.M(30.0f), am.M(30.0f));
        this.u = rect;
        Rect rect2 = new Rect(rect);
        this.v = rect2;
        rect2.inset(am.M(8.0f), am.M(8.0f));
        z99 z99Var = new z99(org.telegram.messenger.beta.R.raw.transcribe_out, am.M(26.0f), am.M(26.0f));
        this.p = z99Var;
        z99Var.I(0);
        z99Var.setCallback(td2Var);
        final byte b2 = z ? (byte) 1 : (byte) 0;
        z99Var.O(19, new Runnable(this) { // from class: wac
            public final /* synthetic */ abc b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b2;
                abc abcVar = this.b;
                switch (b3) {
                    case 0:
                        abcVar.p.stop();
                        z99 z99Var2 = abcVar.n;
                        z99Var2.stop();
                        abcVar.z = true;
                        abcVar.y = true;
                        z99Var2.I(0);
                        break;
                    default:
                        abcVar.n.stop();
                        z99 z99Var3 = abcVar.p;
                        z99Var3.stop();
                        abcVar.z = false;
                        abcVar.y = false;
                        z99Var3.I(0);
                        break;
                }
            }
        });
        z99Var.F(true);
        z99 z99Var2 = new z99(org.telegram.messenger.beta.R.raw.transcribe_in, am.M(26.0f), am.M(26.0f));
        this.n = z99Var2;
        z99Var2.I(0);
        z99Var2.setCallback(td2Var);
        z99Var2.N(td2Var);
        z99Var2.O(19, new Runnable(this) { // from class: wac
            public final /* synthetic */ abc b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b;
                abc abcVar = this.b;
                switch (b3) {
                    case 0:
                        abcVar.p.stop();
                        z99 z99Var22 = abcVar.n;
                        z99Var22.stop();
                        abcVar.z = true;
                        abcVar.y = true;
                        z99Var22.I(0);
                        break;
                    default:
                        abcVar.n.stop();
                        z99 z99Var3 = abcVar.p;
                        z99Var3.stop();
                        abcVar.z = false;
                        abcVar.y = false;
                        z99Var3.I(0);
                        break;
                }
            }
        });
        z99Var2.F(true);
        this.y = false;
        this.z = false;
        if (td2Var.getMessageObject() != null && djc.h(td2Var.getMessageObject().K1).p()) {
            z = true;
        }
        this.x = z;
        r63 r63Var = r63.h;
        this.l = new fn(250L, td2Var, r63Var);
        this.j = new fn(250L, td2Var, r63Var);
    }

    public static boolean A(ca7 ca7Var) {
        if (ca7Var != null) {
            int i = ca7Var.K1;
            if (ca7Var.k == null || l(ca7Var) || F(ca7Var) || !TextUtils.isEmpty(ca7Var.k.voiceTranscription)) {
                return false;
            }
            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
            li7 s1 = li7.s1(i);
            if (!djc.h(i).p() && s1.K3 != 0 && connectionsManager.getCurrentTime() <= s1.K3 && s1.L3 <= 0) {
                return true;
            }
        }
        return false;
    }

    public static void B(ca7 ca7Var) {
        Integer valueOf = Integer.valueOf(v(ca7Var));
        ca7 ca7Var2 = (ca7) T.remove(valueOf);
        Runnable runnable = (Runnable) U.remove(valueOf);
        q(valueOf);
        if (ca7Var2 == null) {
            return;
        }
        if (runnable != null) {
            runnable.run();
        }
        HashMap hashMap = Q;
        if (hashMap != null) {
            hashMap.remove(valueOf);
        }
        ca7[] ca7VarArr = {ca7Var2, ca7Var};
        for (int i = 0; i < 2; i++) {
            TLRPC.Message message = ca7VarArr[i].k;
            if (message != null && message.voiceTranscriptionLocal && !message.voiceTranscriptionFinal) {
                message.voiceTranscription = null;
                message.voiceTranscriptionWords = null;
                message.voiceTranscriptionLocal = false;
                message.voiceTranscriptionOpen = false;
            }
        }
        if (o21.a) {
            lf4.b("local transcription of msg_id=" + ca7Var.f1() + " stopped");
        }
        ru7.f(ca7Var2.K1).k(ru7.C1, ca7Var2);
    }

    public static void C(ca7 ca7Var, nd2 nd2Var) {
        int i = ca7Var.K1;
        if (Q == null) {
            Q = new HashMap();
        }
        Integer valueOf = Integer.valueOf(v(ca7Var));
        Q.put(valueOf, ca7Var);
        T.put(valueOf, ca7Var);
        gf4.H(i);
        File O2 = gf4.O(ca7Var.k, false, true);
        if (O2 != null && O2.exists()) {
            D(ca7Var, O2.getAbsolutePath());
            return;
        }
        String s = gf4.s(null, ca7Var.F0());
        ru7 f = ru7.f(i);
        xac xacVar = new xac(s, f, ca7Var, nd2Var);
        f.a(xacVar, ru7.a2);
        f.a(xacVar, ru7.b2);
        U.put(valueOf, new nqb((Object) f, (Object) xacVar, (byte) 18));
        gf4.H(i).Z(ca7Var.F0(), ca7Var, 3, 0);
    }

    public static void D(ca7 ca7Var, String str) {
        int i = ca7Var.K1;
        long B0 = ca7.B0(ca7Var.k);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        wo3 h0 = DictationAsr.h0(qp3.e(B0));
        if (o21.a) {
            lf4.b("local transcription of msg_id=" + ca7Var.f1() + " with " + h0);
        }
        Integer valueOf = Integer.valueOf(v(ca7Var));
        HashMap hashMap = U;
        yac yacVar = new yac(valueOf, ca7Var, i, B0, elapsedRealtime);
        boolean z = false;
        boolean[] zArr = {false};
        Context context = a.b;
        ExecutorService executorService = DictationLid.a;
        uo3[] W2 = DictationAsr.W();
        int length = W2.length;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                break;
            }
            uo3 uo3Var = W2[i2];
            if (DictationAsr.B(uo3Var) && DictationAsr.I(uo3Var)) {
                z = true;
                break;
            }
            i2++;
        }
        DictationLid.a(context, z, true);
        new Thread(new lp1(str, zArr, yacVar, h0, (byte) 14), "DictationAsrFile").start();
        hashMap.put(valueOf, new xn1(zArr, (byte) 2));
    }

    public static void E(final ca7 ca7Var, boolean z, final nd2 nd2Var) {
        String str;
        if (ca7Var == null || ca7Var.k == null || !ca7Var.q4()) {
            return;
        }
        final int i = ca7Var.K1;
        final long elapsedRealtime = SystemClock.elapsedRealtime();
        TLRPC.InputPeer m1 = li7.s1(i).m1(ca7Var.k.peer_id);
        final long m = fi3.m(m1);
        TLRPC.Message message = ca7Var.k;
        final int i2 = message.id;
        final byte b = 1;
        if (!z) {
            B(ca7Var);
            HashMap hashMap = Q;
            if (hashMap != null) {
                hashMap.remove(Integer.valueOf(v(ca7Var)));
            }
            ca7Var.k.voiceTranscriptionOpen = false;
            zk7 a0 = zk7.a0(i);
            a0.a.b(new gd7(a0, i2, m, (TLObject) ca7Var.k, (byte) 11));
            am.f3(new Runnable() { // from class: uac
                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = b;
                    ca7 ca7Var2 = ca7Var;
                    int i3 = i;
                    switch (b2) {
                        case 0:
                            ru7 f = ru7.f(i3);
                            Boolean bool = Boolean.TRUE;
                            f.k(ru7.C1, ca7Var2, null, null, bool, bool);
                            break;
                        default:
                            ru7.f(i3).k(ru7.C1, ca7Var2, null, null, Boolean.FALSE, null);
                            break;
                    }
                }
            });
            return;
        }
        if (message.voiceTranscription != null && message.voiceTranscriptionFinal && (!message.voiceTranscriptionLocal || F(ca7Var))) {
            u(ca7Var);
            ca7Var.k.voiceTranscriptionOpen = true;
            zk7 a02 = zk7.a0(i);
            a02.a.b(new gd7(a02, i2, m, (TLObject) ca7Var.k, (byte) 11));
            am.f3(new Runnable() { // from class: uac
                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = r3;
                    ca7 ca7Var2 = ca7Var;
                    int i3 = i;
                    switch (b2) {
                        case 0:
                            ru7 f = ru7.f(i3);
                            Boolean bool = Boolean.TRUE;
                            f.k(ru7.C1, ca7Var2, null, null, bool, bool);
                            break;
                        default:
                            ru7.f(i3).k(ru7.C1, ca7Var2, null, null, Boolean.FALSE, null);
                            break;
                    }
                }
            });
            return;
        }
        if (F(ca7Var)) {
            wo3 h0 = DictationAsr.h0(qp3.e(ca7.B0(ca7Var.k)));
            if (h0 == null) {
                str = null;
            } else {
                if (!DictationAsr.Y((uo3) h0.b)) {
                    C(ca7Var, nd2Var);
                    return;
                }
                str = h0.t();
            }
            s(ca7Var, str);
            return;
        }
        if (m(ca7Var)) {
            r(ca7Var);
            return;
        }
        if (o21.a) {
            lf4.b("sending Transcription request, msg_id=" + i2 + " dialog_id=" + m);
        }
        TLRPC.TL_messages_transcribeAudio tL_messages_transcribeAudio = new TLRPC.TL_messages_transcribeAudio();
        tL_messages_transcribeAudio.peer = m1;
        tL_messages_transcribeAudio.msg_id = i2;
        if (Q == null) {
            Q = new HashMap();
        }
        final Integer valueOf = Integer.valueOf(v(ca7Var));
        Q.put(valueOf, ca7Var);
        S.remove(valueOf);
        ConnectionsManager.getInstance(i).sendRequest(tL_messages_transcribeAudio, new RequestDelegate() { // from class: vac
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                long j;
                boolean z2;
                String str2;
                boolean remove = abc.S.remove(valueOf);
                int i3 = i2;
                if (remove) {
                    if (o21.a) {
                        lf4.b("Transcription reply for msg_id=" + i3 + " dropped: on-device now");
                        return;
                    }
                    return;
                }
                boolean z3 = tLObject instanceof TLRPC.TL_messages_transcribedAudio;
                byte b2 = 8;
                int i4 = i;
                nd2 nd2Var2 = nd2Var;
                ca7 ca7Var2 = ca7Var;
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
                        li7 s1 = li7.s1(i4);
                        int i5 = tL_messages_transcribedAudio.trial_remains_num;
                        if (i5 != s1.L3) {
                            s1.L3 = i5;
                            s1.a4.edit().putInt("transcribeAudioTrialCurrentNumber", s1.L3).apply();
                        }
                        li7 s12 = li7.s1(i4);
                        int i6 = tL_messages_transcribedAudio.trial_remains_until_date;
                        if (i6 != s12.K3) {
                            s12.K3 = i6;
                            s12.a4.edit().putInt("transcribeAudioTrialCooldownUntil", s12.K3).apply();
                            am.f3(new xd7(s12, b2));
                        }
                        am.f3(new nqb((Object) nd2Var2, (Object) tL_messages_transcribedAudio, (byte) 17));
                    }
                    HashMap hashMap2 = abc.P;
                    if (hashMap2 == null) {
                        hashMap2 = new HashMap();
                        abc.P = hashMap2;
                    }
                    hashMap2.put(Long.valueOf(j2), ca7Var2);
                    ca7Var2.k.voiceTranscriptionId = j2;
                    j = j2;
                    z2 = z5;
                } else {
                    if (tL_error != null && (str2 = tL_error.text) != null && str2.startsWith("FLOOD_WAIT_")) {
                        li7 s13 = li7.s1(i4);
                        if (s13.L3 != 0) {
                            s13.L3 = 0;
                            s13.a4.edit().putInt("transcribeAudioTrialCurrentNumber", s13.L3).apply();
                        }
                        li7 s14 = li7.s1(i4);
                        int intValue = Utilities.z(tL_error.text).intValue() + ConnectionsManager.getInstance(i4).getCurrentTime();
                        if (intValue != s14.K3) {
                            s14.K3 = intValue;
                            s14.a4.edit().putInt("transcribeAudioTrialCooldownUntil", s14.K3).apply();
                            am.f3(new xd7(s14, b2));
                        }
                        am.f3(new o1c(ca7Var2, nd2Var2, i4, (byte) 1));
                        return;
                    }
                    j = 0;
                    z2 = true;
                }
                String str5 = str3;
                long elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
                abc.u(ca7Var2);
                TLRPC.Message message2 = ca7Var2.k;
                message2.voiceTranscriptionOpen = true;
                message2.voiceTranscriptionFinal = z2;
                message2.voiceTranscriptionLocal = false;
                message2.voiceTranscriptionWords = null;
                if (o21.a) {
                    lf4.b("Transcription request sent, received final=" + z2 + " id=" + j + " text=" + str5);
                }
                zk7 a03 = zk7.a0(i4);
                a03.a.b(new f00((Object) a03, i3, m, (Object) ca7Var2.k, (Object) str5, (byte) 6));
                if (z2) {
                    am.g3(new tac(ca7Var2, j, str5, (byte) 1), Math.max(0L, 350 - elapsedRealtime2));
                }
            }
        }, djc.h(i).p() ? (byte) 0 : ConnectionsManager.USE_IPV4_ONLY);
    }

    public static boolean F(ca7 ca7Var) {
        if (ca7Var != null) {
            int i = ca7Var.K1;
            if ((ca7.R4(ca7Var.k) || ca7Var.h4()) && ((m(ca7Var) || DictationAsr.G(i)) && DictationAsr.H(i) && ca7Var.M0() * 16000.0d * 4.0d < 3.145728E8d)) {
                return true;
            }
        }
        return false;
    }

    public static void a(Path path, int i, int i2, int i3, int i4, float f, float f2) {
        float a = i2f.a(f, 0.0f, 1.0f);
        float a2 = i2f.a(f2, 0.0f, 1.0f) - a;
        if (a2 <= 0.0f) {
            return;
        }
        if (i4 == 1) {
            am.P.set(i - i3, i2, i, i2 + i3);
        } else if (i4 == 2) {
            am.P.set(i - i3, i2 - i3, i, i2);
        } else if (i4 == 3) {
            am.P.set(i, i2 - i3, i + i3, i2);
        } else if (i4 == 4) {
            am.P.set(i, i2, i + i3, i2 + i3);
        }
        path.addArc(am.P, (a * 90.0f) + ((i4 * 90) - 180), a2 * 90.0f);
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
        float a = i2f.a(f, 0.0f, 1.0f);
        if (i2f.a(f2, 0.0f, 1.0f) - a <= 0.0f) {
            return;
        }
        path.moveTo(am.X1(a, i, i3), am.X1(a, i2, i4));
        path.lineTo(am.X1(r8, i, i3), am.X1(r8, i2, i4));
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

    public static boolean e(ca7 ca7Var) {
        if (ca7Var == null) {
            return false;
        }
        int i = ca7Var.K1;
        if (ca7Var.k == null) {
            return false;
        }
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
        li7 s1 = li7.s1(i);
        if (l(ca7Var)) {
            return true;
        }
        if (s1.J3 <= 0 || ca7Var.M0() > s1.n4.Z1.f()) {
            return false;
        }
        return s1.K3 == 0 || connectionsManager.getCurrentTime() > s1.K3 || s1.L3 > 0;
    }

    public static void f(ca7 ca7Var) {
        if (!k(ca7Var)) {
            if (n(ca7Var)) {
                E(ca7Var, false, null);
                return;
            }
            return;
        }
        int i = ca7Var.K1;
        Integer valueOf = Integer.valueOf(v(ca7Var));
        TLRPC.Message message = ca7Var.k;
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
        zk7 a0 = zk7.a0(i);
        a0.a.b(new f00((Object) a0, ca7Var.f1(), ca7.B0(ca7Var.k), (Object) message, (Object) null, (byte) 6));
        if (o21.a) {
            lf4.b("server transcription of msg_id=" + ca7Var.f1() + " pending while on-device now: transcribing on the device");
        }
        wo3 h0 = DictationAsr.h0(qp3.e(ca7.B0(ca7Var.k)));
        int i2 = ru7.C1;
        if (h0 == null || DictationAsr.Y((uo3) h0.b)) {
            ru7.f(i).k(i2, ca7Var, null, null, Boolean.FALSE, null);
        } else {
            C(ca7Var, null);
            ru7.f(i).k(i2, ca7Var);
        }
    }

    public static boolean h(ca7 ca7Var, long j, String str) {
        try {
            HashMap hashMap = P;
            ca7 ca7Var2 = ca7Var == null ? (hashMap == null || !hashMap.containsKey(Long.valueOf(j))) ? null : (ca7) P.remove(Long.valueOf(j)) : ca7Var;
            if (ca7Var2 != null && ca7Var2.k != null) {
                HashMap hashMap2 = Q;
                if (hashMap2 != null) {
                    hashMap2.remove(Integer.valueOf(v(ca7Var2)));
                }
                TLRPC.Message message = ca7Var2.k;
                message.voiceTranscriptionFinal = true;
                message.voiceTranscriptionLocal = false;
                message.voiceTranscriptionWords = null;
                zk7 a0 = zk7.a0(ca7Var2.K1);
                a0.a.b(new f00((Object) a0, ca7Var2.f1(), ca7.B0(ca7Var2.k), (Object) ca7Var2.k, (Object) str, (byte) 6));
                am.f3(new tac(ca7Var2, j, str, (byte) 0));
                return true;
            }
        } catch (Exception unused) {
        }
        return false;
    }

    public static int i(int i) {
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
        li7 s1 = li7.s1(i);
        if (s1.J3 <= 0) {
            return 0;
        }
        return (s1.K3 == 0 || connectionsManager.getCurrentTime() > s1.K3) ? s1.J3 : s1.L3;
    }

    public static boolean k(ca7 ca7Var) {
        if (ca7Var != null && ca7Var.k != null && F(ca7Var) && !m(ca7Var)) {
            TLRPC.Message message = ca7Var.k;
            if (!message.voiceTranscriptionLocal && !message.voiceTranscriptionFinal) {
                if (!T.containsKey(Integer.valueOf(v(ca7Var)))) {
                    return message.voiceTranscriptionOpen || o(ca7Var);
                }
            }
        }
        return false;
    }

    public static boolean l(ca7 ca7Var) {
        if (ca7Var == null || ca7Var.k == null) {
            return false;
        }
        li7 s1 = li7.s1(ca7Var.K1);
        TLRPC.Chat M0 = s1.M0(Long.valueOf(ca7Var.x0()));
        return ve2.n0(M0) && M0.level >= s1.n4.j2.f();
    }

    public static boolean m(ca7 ca7Var) {
        return ca7Var != null && fi3.B(ca7.B0(ca7Var.k));
    }

    public static boolean n(ca7 ca7Var) {
        TLRPC.Message message;
        if (ca7Var != null && (message = ca7Var.k) != null && ((ca7.R4(message) || ca7Var.h4()) && ca7Var.q4())) {
            TLRPC.Message message2 = ca7Var.k;
            if (message2.voiceTranscriptionOpen && message2.voiceTranscriptionFinal && message2.voiceTranscription != null && message2.voiceTranscriptionLocal && !F(ca7Var) && ((djc.h(ca7Var.K1).p() || e(ca7Var)) && !o(ca7Var))) {
                return true;
            }
        }
        return k(ca7Var);
    }

    public static boolean o(ca7 ca7Var) {
        TLRPC.Message message;
        HashMap hashMap = Q;
        if (hashMap != null && (hashMap.containsValue(ca7Var) || Q.containsKey(Integer.valueOf(v(ca7Var))))) {
            return true;
        }
        HashMap hashMap2 = P;
        return (hashMap2 == null || ca7Var == null || (message = ca7Var.k) == null || !hashMap2.containsKey(Long.valueOf(message.voiceTranscriptionId))) ? false : true;
    }

    public static boolean p(ca7 ca7Var) {
        if (R != null) {
            return !ca7Var.h4() || R.contains(Integer.valueOf(v(ca7Var)));
        }
        return false;
    }

    public static void q(Integer num) {
        rd1 rd1Var;
        HashMap hashMap = V;
        hashMap.remove(num);
        if (!hashMap.isEmpty() || (rd1Var = W) == null) {
            return;
        }
        rd1Var.e();
        W = null;
    }

    public static void r(ca7 ca7Var) {
        q(Integer.valueOf(v(ca7Var)));
        T.remove(Integer.valueOf(v(ca7Var)));
        U.remove(Integer.valueOf(v(ca7Var)));
        HashMap hashMap = Q;
        if (hashMap != null) {
            hashMap.remove(Integer.valueOf(v(ca7Var)));
        }
        if (o21.a) {
            lf4.b("local transcription of msg_id=" + ca7Var.f1() + " failed");
        }
        ru7.f(ca7Var.K1).k(ru7.C1, ca7Var);
    }

    public static void s(ca7 ca7Var, String str) {
        r(ca7Var);
        if (o21.a) {
            lf4.b("local transcription of msg_id=" + ca7Var.f1() + ": no model and no auto-download, opening speech settings (lang=" + str + ")");
        }
        e S2 = LaunchActivity.S();
        if (S2 != null) {
            S2.presentFragment(new zwa(str));
        }
    }

    public static void u(ca7 ca7Var) {
        if (ca7Var == null || p(ca7Var)) {
            return;
        }
        ArrayList arrayList = R;
        if (arrayList == null) {
            arrayList = new ArrayList(1);
            R = arrayList;
        }
        arrayList.add(Integer.valueOf(v(ca7Var)));
    }

    public static int v(ca7 ca7Var) {
        if (ca7Var == null) {
            return 0;
        }
        return Objects.hash(Integer.valueOf(ca7Var.K1), Long.valueOf(ca7.B0(ca7Var.k)), Integer.valueOf(ca7Var.f1()));
    }

    public static void z(ca7 ca7Var, boolean z) {
        TLRPC.Message message = ca7Var.k;
        if (message != null) {
            message.voiceTranscriptionForce = true;
            zk7 a0 = zk7.a0(ca7Var.K1);
            long B0 = ca7.B0(ca7Var.k);
            a0.a.b(new gd7(a0, ca7Var.f1(), B0, (TLObject) ca7Var.k, (byte) 11));
            if (z) {
                am.f3(new ju1(ca7Var, (byte) 4));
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
        this.v.set(rect.left - am.M(8.0f), rect.top - am.M(8.0f), am.M(8.0f) + rect.right, am.M(8.0f) + rect.bottom);
        Path path = this.C;
        if (path == null) {
            this.C = new Path();
        } else {
            path.rewind();
        }
        RectF rectF = am.P;
        rectF.set(rect);
        Path path2 = this.C;
        float f3 = this.E;
        path2.addRoundRect(rectF, f3, f3, Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.C);
        float f4 = this.e * f;
        if (f4 > 0.0f) {
            td2 td2Var = ((bd2) this).X.a;
            Paint e2 = td2Var.S5.R5() ? td2Var.e2("paintChatActionBackground") : td2Var.e2("paintChatTimeBackground");
            int alpha = e2.getAlpha();
            e2.setAlpha((int) (alpha * f4));
            td2Var.x();
            canvas.drawRect(rect, e2);
            if (e2 == td2Var.e2("paintChatActionBackground") && td2Var.k2()) {
                int alpha2 = jwb.h2.getAlpha();
                jwb.h2.setAlpha((int) (alpha2 * f4));
                canvas.drawRect(rect, jwb.h2);
                jwb.h2.setAlpha(alpha2);
            }
            e2.setAlpha(alpha);
        }
        Paint paint = this.f;
        if (paint != null) {
            int alpha3 = paint.getAlpha();
            this.f.setAlpha((int) (alpha3 * f));
            canvas.drawRect(rect, this.f);
            this.f.setAlpha(alpha3);
        }
        pg0 pg0Var = this.q;
        if (pg0Var != null) {
            pg0Var.setBounds(rect);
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
                eb4 eb4Var = this.B;
                fArr[1] = (eb4Var.getInterpolation((j - i2) / 667.0f) * 250.0f) + f6;
                float[] fArr3 = this.N;
                fArr3[z3 ? 1 : 0] = (eb4Var.getInterpolation((j - (i2 + 667)) / 667.0f) * 250.0f) + fArr3[z3 ? 1 : 0];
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
            this.g.setStrokeWidth(am.M(1.5f));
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
        canvas.translate(am.M(-13.0f) + rect.centerX(), am.M(-13.0f) + rect.centerY());
        canvas.saveLayerAlpha(0.0f, 0.0f, am.M(26.0f), am.M(26.0f), ru7.d4, 31);
        if (this.y) {
            z99 z99Var = this.n;
            z99Var.setAlpha((int) (this.m * f));
            z99Var.draw(canvas);
        } else {
            z99 z99Var2 = this.p;
            z99Var2.setAlpha((int) (this.o * f));
            z99Var2.draw(canvas);
        }
        float d = this.j.d((!this.i || this.y || this.k) ? z : true);
        if (d > 0.0f) {
            canvas.save();
            canvas.translate(am.M(18.0f), am.M(12.0f));
            if (this.I == null) {
                Paint paint2 = new Paint(1);
                this.I = paint2;
                paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
            }
            RectF rectF2 = am.P;
            rectF2.set(0.0f, -am.M(0.4f), am.M(6.666f), am.M(8.733f));
            canvas.scale(d, d, rectF2.centerX(), rectF2.centerY());
            canvas.drawRoundRect(rectF2, am.M(2.0f), am.M(2.0f), this.I);
            Paint paint3 = this.J;
            if (paint3 == null) {
                paint3 = new Paint(1);
                this.J = paint3;
            }
            paint3.setColor(this.c);
            int i19 = (int) (d * 255.0f);
            this.J.setAlpha(i19);
            rectF2.set(0.0f, am.M(3.33f), am.M(6.666f), am.M(8.33f));
            canvas.drawRoundRect(rectF2, am.M(1.33f), am.M(1.33f), this.J);
            if (this.M == null || Math.abs(this.L - am.p) > 0.1f) {
                this.L = am.p;
                Path path8 = new Path();
                this.M = path8;
                path8.moveTo(am.M(1.66f), am.M(3.33f));
                this.M.lineTo(am.M(1.66f), am.M(2.0f));
                rectF2.set(am.M(1.66f), am.M(0.33f), am.M(4.99f), am.M(3.6599998f));
                this.M.arcTo(rectF2, -180.0f, 180.0f, z);
                this.M.lineTo(am.M(5.0f), am.M(3.33f));
            }
            if (this.K == null) {
                Paint paint4 = new Paint(1);
                this.K = paint4;
                paint4.setStyle(Paint.Style.STROKE);
            }
            this.K.setStrokeWidth(am.M(f2));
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
        td2 td2Var = this.r;
        if (td2Var != null) {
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
                if ((z4 || e(td2Var.getMessageObject()) || F(td2Var.getMessageObject())) && td2Var.getMessageObject().q4()) {
                    w(true, true);
                }
            }
            pg0 pg0Var = this.q;
            if (pg0Var != null) {
                pg0Var.setState(StateSet.NOTHING);
                td2Var.invalidate();
            }
            this.A = false;
            if (z) {
                if (z4 || z2) {
                    if (!z2) {
                        this.w = true;
                    }
                    E(td2Var.getMessageObject(), z3, td2Var.getDelegate());
                } else if (e(td2Var.getMessageObject()) || F(td2Var.getMessageObject()) || !(td2Var.getMessageObject() == null || td2Var.getMessageObject().k == null || TextUtils.isEmpty(td2Var.getMessageObject().k.voiceTranscription))) {
                    E(td2Var.getMessageObject(), z3, td2Var.getDelegate());
                } else if (td2Var.getDelegate() != null) {
                    if (li7.s1(td2Var.c6).J3 > 0) {
                        td2Var.getDelegate().X(3);
                    } else {
                        td2Var.getDelegate().X(0);
                    }
                }
            }
        }
    }

    public final void w(boolean z, boolean z2) {
        this.k = z;
        o6a o6aVar = this.s;
        if (!o6aVar.z && z && o6aVar.B.c <= 0.0f) {
            o6aVar.A = SystemClock.elapsedRealtime();
        }
        o6aVar.z = z;
        td2 td2Var = o6aVar.n;
        if (td2Var != null) {
            td2Var.invalidate();
        }
        fn fnVar = this.l;
        if (!z2) {
            fnVar.f(this.k, true);
        } else if (fnVar.c <= 0.0f) {
            this.t = SystemClock.elapsedRealtime();
        }
        td2 td2Var2 = this.r;
        if (td2Var2 != null) {
            td2Var2.invalidate();
        }
    }

    public final void x(boolean z, boolean z2) {
        td2 td2Var;
        if (this.i != z && (td2Var = this.r) != null) {
            td2Var.invalidate();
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
            ((bd2) this).X.a.S2 = true;
        }
        this.z = z;
        z99 z99Var = this.p;
        z99 z99Var2 = this.n;
        if (!z2) {
            this.y = z;
            z99Var2.stop();
            z99Var.stop();
            z99Var2.I(0);
            z99Var.I(0);
        } else if (z) {
            if (!z3) {
                this.y = false;
                z99Var2.I(0);
                z99Var.I(0);
                z99Var.start();
            }
        } else if (z3) {
            this.y = true;
            z99Var.I(0);
            z99Var2.I(0);
            z99Var2.start();
        }
        td2 td2Var = this.r;
        if (td2Var != null) {
            td2Var.invalidate();
        }
    }
}
