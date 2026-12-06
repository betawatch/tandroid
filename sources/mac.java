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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public abstract class mac {
    public static HashMap P;
    public static HashMap Q;
    public static ArrayList R;
    public static md1 W;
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
    public final zm j;
    public boolean k;
    public final zm l;
    public int m;
    public final d99 n;
    public int o;
    public final d99 p;
    public kg0 q;
    public final qd2 r;
    public final a6a s;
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
    public final bb4 B = new bb4((byte) 1);
    public long t = SystemClock.elapsedRealtime();

    public mac(qd2 qd2Var, a6a a6aVar) {
        boolean z = false;
        z = false;
        final byte b = 1;
        this.r = qd2Var;
        this.s = a6aVar;
        Rect rect = new Rect(0, 0, ul.M(30.0f), ul.M(30.0f));
        this.u = rect;
        Rect rect2 = new Rect(rect);
        this.v = rect2;
        rect2.inset(ul.M(8.0f), ul.M(8.0f));
        d99 d99Var = new d99(org.telegram.messenger.beta.R.raw.transcribe_out, ul.M(26.0f), ul.M(26.0f));
        this.p = d99Var;
        d99Var.I(0);
        d99Var.setCallback(qd2Var);
        final byte b2 = z ? (byte) 1 : (byte) 0;
        d99Var.O(19, new Runnable(this) { // from class: iac
            public final /* synthetic */ mac b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b2;
                mac macVar = this.b;
                switch (b3) {
                    case 0:
                        macVar.p.stop();
                        d99 d99Var2 = macVar.n;
                        d99Var2.stop();
                        macVar.z = true;
                        macVar.y = true;
                        d99Var2.I(0);
                        break;
                    default:
                        macVar.n.stop();
                        d99 d99Var3 = macVar.p;
                        d99Var3.stop();
                        macVar.z = false;
                        macVar.y = false;
                        d99Var3.I(0);
                        break;
                }
            }
        });
        d99Var.F(true);
        d99 d99Var2 = new d99(org.telegram.messenger.beta.R.raw.transcribe_in, ul.M(26.0f), ul.M(26.0f));
        this.n = d99Var2;
        d99Var2.I(0);
        d99Var2.setCallback(qd2Var);
        d99Var2.N(qd2Var);
        d99Var2.O(19, new Runnable(this) { // from class: iac
            public final /* synthetic */ mac b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b;
                mac macVar = this.b;
                switch (b3) {
                    case 0:
                        macVar.p.stop();
                        d99 d99Var22 = macVar.n;
                        d99Var22.stop();
                        macVar.z = true;
                        macVar.y = true;
                        d99Var22.I(0);
                        break;
                    default:
                        macVar.n.stop();
                        d99 d99Var3 = macVar.p;
                        d99Var3.stop();
                        macVar.z = false;
                        macVar.y = false;
                        d99Var3.I(0);
                        break;
                }
            }
        });
        d99Var2.F(true);
        this.y = false;
        this.z = false;
        if (qd2Var.getMessageObject() != null && uic.h(qd2Var.getMessageObject().K1).p()) {
            z = true;
        }
        this.x = z;
        n63 n63Var = n63.h;
        this.l = new zm(250L, qd2Var, n63Var);
        this.j = new zm(250L, qd2Var, n63Var);
    }

    public static boolean A(k97 k97Var) {
        if (k97Var != null) {
            int i = k97Var.K1;
            if (k97Var.k == null || l(k97Var) || F(k97Var) || !TextUtils.isEmpty(k97Var.k.voiceTranscription)) {
                return false;
            }
            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
            qh7 s1 = qh7.s1(i);
            if (!uic.h(i).p() && s1.K3 != 0 && connectionsManager.getCurrentTime() <= s1.K3 && s1.L3 <= 0) {
                return true;
            }
        }
        return false;
    }

    public static void B(k97 k97Var) {
        Integer valueOf = Integer.valueOf(v(k97Var));
        k97 k97Var2 = (k97) T.remove(valueOf);
        Runnable runnable = (Runnable) U.remove(valueOf);
        q(valueOf);
        if (k97Var2 == null) {
            return;
        }
        if (runnable != null) {
            runnable.run();
        }
        HashMap hashMap = Q;
        if (hashMap != null) {
            hashMap.remove(valueOf);
        }
        k97[] k97VarArr = {k97Var2, k97Var};
        for (int i = 0; i < 2; i++) {
            TLRPC.Message message = k97VarArr[i].k;
            if (message != null && message.voiceTranscriptionLocal && !message.voiceTranscriptionFinal) {
                message.voiceTranscription = null;
                message.voiceTranscriptionWords = null;
                message.voiceTranscriptionLocal = false;
                message.voiceTranscriptionOpen = false;
            }
        }
        if (j21.a) {
            if4.b("local transcription of msg_id=" + k97Var.f1() + " stopped");
        }
        yt7.f(k97Var2.K1).k(yt7.C1, k97Var2);
    }

    public static void C(k97 k97Var, kd2 kd2Var) {
        int i = k97Var.K1;
        if (Q == null) {
            Q = new HashMap();
        }
        Integer valueOf = Integer.valueOf(v(k97Var));
        Q.put(valueOf, k97Var);
        T.put(valueOf, k97Var);
        df4.H(i);
        File O2 = df4.O(k97Var.k, false, true);
        if (O2 != null && O2.exists()) {
            D(k97Var, O2.getAbsolutePath());
            return;
        }
        String s = df4.s(null, k97Var.F0());
        yt7 f = yt7.f(i);
        jac jacVar = new jac(s, f, k97Var, kd2Var);
        f.a(jacVar, yt7.a2);
        f.a(jacVar, yt7.b2);
        U.put(valueOf, new x0c((Object) f, (Object) jacVar, (byte) 8));
        df4.H(i).Z(k97Var.F0(), k97Var, 3, 0);
    }

    public static void D(k97 k97Var, String str) {
        int i = k97Var.K1;
        long B0 = k97.B0(k97Var.k);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        uo3 h0 = DictationAsr.h0(op3.e(B0));
        if (j21.a) {
            if4.b("local transcription of msg_id=" + k97Var.f1() + " with " + h0);
        }
        Integer valueOf = Integer.valueOf(v(k97Var));
        HashMap hashMap = U;
        kac kacVar = new kac(valueOf, k97Var, i, B0, elapsedRealtime);
        boolean z = false;
        boolean[] zArr = {false};
        Context context = a.b;
        ExecutorService executorService = DictationLid.a;
        so3[] W2 = DictationAsr.W();
        int length = W2.length;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                break;
            }
            so3 so3Var = W2[i2];
            if (DictationAsr.B(so3Var) && DictationAsr.I(so3Var)) {
                z = true;
                break;
            }
            i2++;
        }
        DictationLid.a(context, z, true);
        new Thread(new jp1(str, zArr, kacVar, h0, (byte) 14), "DictationAsrFile").start();
        hashMap.put(valueOf, new vn1(zArr, (byte) 2));
    }

    public static void E(final k97 k97Var, boolean z, final kd2 kd2Var) {
        String str;
        if (k97Var == null || k97Var.k == null || !k97Var.q4()) {
            return;
        }
        final int i = k97Var.K1;
        final long elapsedRealtime = SystemClock.elapsedRealtime();
        TLRPC.InputPeer m1 = qh7.s1(i).m1(k97Var.k.peer_id);
        final long m = ai3.m(m1);
        TLRPC.Message message = k97Var.k;
        final int i2 = message.id;
        final byte b = 1;
        if (!z) {
            B(k97Var);
            HashMap hashMap = Q;
            if (hashMap != null) {
                hashMap.remove(Integer.valueOf(v(k97Var)));
            }
            k97Var.k.voiceTranscriptionOpen = false;
            gk7 a0 = gk7.a0(i);
            a0.a.b(new nc7(a0, i2, m, (TLObject) k97Var.k, (byte) 11));
            ul.e3(new Runnable() { // from class: gac
                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = b;
                    k97 k97Var2 = k97Var;
                    int i3 = i;
                    switch (b2) {
                        case 0:
                            yt7 f = yt7.f(i3);
                            Boolean bool = Boolean.TRUE;
                            f.k(yt7.C1, k97Var2, null, null, bool, bool);
                            break;
                        default:
                            yt7.f(i3).k(yt7.C1, k97Var2, null, null, Boolean.FALSE, null);
                            break;
                    }
                }
            });
            return;
        }
        if (message.voiceTranscription != null && message.voiceTranscriptionFinal && (!message.voiceTranscriptionLocal || F(k97Var))) {
            u(k97Var);
            k97Var.k.voiceTranscriptionOpen = true;
            gk7 a02 = gk7.a0(i);
            a02.a.b(new nc7(a02, i2, m, (TLObject) k97Var.k, (byte) 11));
            ul.e3(new Runnable() { // from class: gac
                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = r3;
                    k97 k97Var2 = k97Var;
                    int i3 = i;
                    switch (b2) {
                        case 0:
                            yt7 f = yt7.f(i3);
                            Boolean bool = Boolean.TRUE;
                            f.k(yt7.C1, k97Var2, null, null, bool, bool);
                            break;
                        default:
                            yt7.f(i3).k(yt7.C1, k97Var2, null, null, Boolean.FALSE, null);
                            break;
                    }
                }
            });
            return;
        }
        if (F(k97Var)) {
            uo3 h0 = DictationAsr.h0(op3.e(k97.B0(k97Var.k)));
            if (h0 == null) {
                str = null;
            } else {
                if (!DictationAsr.Y((so3) h0.b)) {
                    C(k97Var, kd2Var);
                    return;
                }
                str = h0.t();
            }
            s(k97Var, str);
            return;
        }
        if (m(k97Var)) {
            r(k97Var);
            return;
        }
        if (j21.a) {
            if4.b("sending Transcription request, msg_id=" + i2 + " dialog_id=" + m);
        }
        TLRPC.TL_messages_transcribeAudio tL_messages_transcribeAudio = new TLRPC.TL_messages_transcribeAudio();
        tL_messages_transcribeAudio.peer = m1;
        tL_messages_transcribeAudio.msg_id = i2;
        if (Q == null) {
            Q = new HashMap();
        }
        final Integer valueOf = Integer.valueOf(v(k97Var));
        Q.put(valueOf, k97Var);
        S.remove(valueOf);
        ConnectionsManager.getInstance(i).sendRequest(tL_messages_transcribeAudio, new RequestDelegate() { // from class: hac
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                long j;
                boolean z2;
                String str2;
                boolean remove = mac.S.remove(valueOf);
                int i3 = i2;
                if (remove) {
                    if (j21.a) {
                        if4.b("Transcription reply for msg_id=" + i3 + " dropped: on-device now");
                        return;
                    }
                    return;
                }
                boolean z3 = tLObject instanceof TLRPC.TL_messages_transcribedAudio;
                byte b2 = 8;
                int i4 = i;
                kd2 kd2Var2 = kd2Var;
                k97 k97Var2 = k97Var;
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
                        qh7 s1 = qh7.s1(i4);
                        int i5 = tL_messages_transcribedAudio.trial_remains_num;
                        if (i5 != s1.L3) {
                            s1.L3 = i5;
                            s1.a4.edit().putInt("transcribeAudioTrialCurrentNumber", s1.L3).apply();
                        }
                        qh7 s12 = qh7.s1(i4);
                        int i6 = tL_messages_transcribedAudio.trial_remains_until_date;
                        if (i6 != s12.K3) {
                            s12.K3 = i6;
                            s12.a4.edit().putInt("transcribeAudioTrialCooldownUntil", s12.K3).apply();
                            ul.e3(new ed7(s12, b2));
                        }
                        ul.e3(new x0c((Object) kd2Var2, (Object) tL_messages_transcribedAudio, (byte) 7));
                    }
                    HashMap hashMap2 = mac.P;
                    if (hashMap2 == null) {
                        hashMap2 = new HashMap();
                        mac.P = hashMap2;
                    }
                    hashMap2.put(Long.valueOf(j2), k97Var2);
                    k97Var2.k.voiceTranscriptionId = j2;
                    j = j2;
                    z2 = z5;
                } else {
                    if (tL_error != null && (str2 = tL_error.text) != null && str2.startsWith("FLOOD_WAIT_")) {
                        qh7 s13 = qh7.s1(i4);
                        if (s13.L3 != 0) {
                            s13.L3 = 0;
                            s13.a4.edit().putInt("transcribeAudioTrialCurrentNumber", s13.L3).apply();
                        }
                        qh7 s14 = qh7.s1(i4);
                        int intValue = Utilities.z(tL_error.text).intValue() + ConnectionsManager.getInstance(i4).getCurrentTime();
                        if (intValue != s14.K3) {
                            s14.K3 = intValue;
                            s14.a4.edit().putInt("transcribeAudioTrialCooldownUntil", s14.K3).apply();
                            ul.e3(new ed7(s14, b2));
                        }
                        ul.e3(new j69(k97Var2, kd2Var2, i4, (byte) 29));
                        return;
                    }
                    j = 0;
                    z2 = true;
                }
                String str5 = str3;
                long elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
                mac.u(k97Var2);
                TLRPC.Message message2 = k97Var2.k;
                message2.voiceTranscriptionOpen = true;
                message2.voiceTranscriptionFinal = z2;
                message2.voiceTranscriptionLocal = false;
                message2.voiceTranscriptionWords = null;
                if (j21.a) {
                    if4.b("Transcription request sent, received final=" + z2 + " id=" + j + " text=" + str5);
                }
                gk7 a03 = gk7.a0(i4);
                a03.a.b(new a00((Object) a03, i3, m, (Object) k97Var2.k, (Object) str5, (byte) 6));
                if (z2) {
                    ul.f3(new fac(k97Var2, j, str5, (byte) 1), Math.max(0L, 350 - elapsedRealtime2));
                }
            }
        }, uic.h(i).p() ? (byte) 0 : ConnectionsManager.USE_IPV4_ONLY);
    }

    public static boolean F(k97 k97Var) {
        if (k97Var != null) {
            int i = k97Var.K1;
            if ((k97.R4(k97Var.k) || k97Var.h4()) && ((m(k97Var) || DictationAsr.G(i)) && DictationAsr.H(i) && k97Var.M0() * 16000.0d * 4.0d < 3.145728E8d)) {
                return true;
            }
        }
        return false;
    }

    public static void a(Path path, int i, int i2, int i3, int i4, float f, float f2) {
        float a = t1f.a(f, 0.0f, 1.0f);
        float a2 = t1f.a(f2, 0.0f, 1.0f) - a;
        if (a2 <= 0.0f) {
            return;
        }
        if (i4 == 1) {
            ul.P.set(i - i3, i2, i, i2 + i3);
        } else if (i4 == 2) {
            ul.P.set(i - i3, i2 - i3, i, i2);
        } else if (i4 == 3) {
            ul.P.set(i, i2 - i3, i + i3, i2);
        } else if (i4 == 4) {
            ul.P.set(i, i2, i + i3, i2 + i3);
        }
        path.addArc(ul.P, (a * 90.0f) + ((i4 * 90) - 180), a2 * 90.0f);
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
        float a = t1f.a(f, 0.0f, 1.0f);
        if (t1f.a(f2, 0.0f, 1.0f) - a <= 0.0f) {
            return;
        }
        path.moveTo(ul.W1(a, i, i3), ul.W1(a, i2, i4));
        path.lineTo(ul.W1(r8, i, i3), ul.W1(r8, i2, i4));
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

    public static boolean e(k97 k97Var) {
        if (k97Var == null) {
            return false;
        }
        int i = k97Var.K1;
        if (k97Var.k == null) {
            return false;
        }
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
        qh7 s1 = qh7.s1(i);
        if (l(k97Var)) {
            return true;
        }
        if (s1.J3 <= 0 || k97Var.M0() > s1.n4.a2.f()) {
            return false;
        }
        return s1.K3 == 0 || connectionsManager.getCurrentTime() > s1.K3 || s1.L3 > 0;
    }

    public static void f(k97 k97Var) {
        if (!k(k97Var)) {
            if (n(k97Var)) {
                E(k97Var, false, null);
                return;
            }
            return;
        }
        int i = k97Var.K1;
        Integer valueOf = Integer.valueOf(v(k97Var));
        TLRPC.Message message = k97Var.k;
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
        gk7 a0 = gk7.a0(i);
        a0.a.b(new a00((Object) a0, k97Var.f1(), k97.B0(k97Var.k), (Object) message, (Object) null, (byte) 6));
        if (j21.a) {
            if4.b("server transcription of msg_id=" + k97Var.f1() + " pending while on-device now: transcribing on the device");
        }
        uo3 h0 = DictationAsr.h0(op3.e(k97.B0(k97Var.k)));
        int i2 = yt7.C1;
        if (h0 == null || DictationAsr.Y((so3) h0.b)) {
            yt7.f(i).k(i2, k97Var, null, null, Boolean.FALSE, null);
        } else {
            C(k97Var, null);
            yt7.f(i).k(i2, k97Var);
        }
    }

    public static boolean h(k97 k97Var, long j, String str) {
        try {
            HashMap hashMap = P;
            k97 k97Var2 = k97Var == null ? (hashMap == null || !hashMap.containsKey(Long.valueOf(j))) ? null : (k97) P.remove(Long.valueOf(j)) : k97Var;
            if (k97Var2 != null && k97Var2.k != null) {
                HashMap hashMap2 = Q;
                if (hashMap2 != null) {
                    hashMap2.remove(Integer.valueOf(v(k97Var2)));
                }
                TLRPC.Message message = k97Var2.k;
                message.voiceTranscriptionFinal = true;
                message.voiceTranscriptionLocal = false;
                message.voiceTranscriptionWords = null;
                gk7 a0 = gk7.a0(k97Var2.K1);
                a0.a.b(new a00((Object) a0, k97Var2.f1(), k97.B0(k97Var2.k), (Object) k97Var2.k, (Object) str, (byte) 6));
                ul.e3(new fac(k97Var2, j, str, (byte) 0));
                return true;
            }
        } catch (Exception unused) {
        }
        return false;
    }

    public static int i(int i) {
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
        qh7 s1 = qh7.s1(i);
        if (s1.J3 <= 0) {
            return 0;
        }
        return (s1.K3 == 0 || connectionsManager.getCurrentTime() > s1.K3) ? s1.J3 : s1.L3;
    }

    public static boolean k(k97 k97Var) {
        if (k97Var != null && k97Var.k != null && F(k97Var) && !m(k97Var)) {
            TLRPC.Message message = k97Var.k;
            if (!message.voiceTranscriptionLocal && !message.voiceTranscriptionFinal) {
                if (!T.containsKey(Integer.valueOf(v(k97Var)))) {
                    return message.voiceTranscriptionOpen || o(k97Var);
                }
            }
        }
        return false;
    }

    public static boolean l(k97 k97Var) {
        if (k97Var == null || k97Var.k == null) {
            return false;
        }
        qh7 s1 = qh7.s1(k97Var.K1);
        TLRPC.Chat M0 = s1.M0(Long.valueOf(k97Var.x0()));
        return se2.n0(M0) && M0.level >= s1.n4.k2.f();
    }

    public static boolean m(k97 k97Var) {
        return k97Var != null && ai3.B(k97.B0(k97Var.k));
    }

    public static boolean n(k97 k97Var) {
        TLRPC.Message message;
        if (k97Var != null && (message = k97Var.k) != null && ((k97.R4(message) || k97Var.h4()) && k97Var.q4())) {
            TLRPC.Message message2 = k97Var.k;
            if (message2.voiceTranscriptionOpen && message2.voiceTranscriptionFinal && message2.voiceTranscription != null && message2.voiceTranscriptionLocal && !F(k97Var) && ((uic.h(k97Var.K1).p() || e(k97Var)) && !o(k97Var))) {
                return true;
            }
        }
        return k(k97Var);
    }

    public static boolean o(k97 k97Var) {
        TLRPC.Message message;
        HashMap hashMap = Q;
        if (hashMap != null && (hashMap.containsValue(k97Var) || Q.containsKey(Integer.valueOf(v(k97Var))))) {
            return true;
        }
        HashMap hashMap2 = P;
        return (hashMap2 == null || k97Var == null || (message = k97Var.k) == null || !hashMap2.containsKey(Long.valueOf(message.voiceTranscriptionId))) ? false : true;
    }

    public static boolean p(k97 k97Var) {
        if (R != null) {
            return !k97Var.h4() || R.contains(Integer.valueOf(v(k97Var)));
        }
        return false;
    }

    public static void q(Integer num) {
        md1 md1Var;
        HashMap hashMap = V;
        hashMap.remove(num);
        if (!hashMap.isEmpty() || (md1Var = W) == null) {
            return;
        }
        md1Var.e();
        W = null;
    }

    public static void r(k97 k97Var) {
        q(Integer.valueOf(v(k97Var)));
        T.remove(Integer.valueOf(v(k97Var)));
        U.remove(Integer.valueOf(v(k97Var)));
        HashMap hashMap = Q;
        if (hashMap != null) {
            hashMap.remove(Integer.valueOf(v(k97Var)));
        }
        if (j21.a) {
            if4.b("local transcription of msg_id=" + k97Var.f1() + " failed");
        }
        yt7.f(k97Var.K1).k(yt7.C1, k97Var);
    }

    public static void s(k97 k97Var, String str) {
        r(k97Var);
        if (j21.a) {
            if4.b("local transcription of msg_id=" + k97Var.f1() + ": no model and no auto-download, opening speech settings (lang=" + str + ")");
        }
        e S2 = LaunchActivity.S();
        if (S2 != null) {
            S2.presentFragment(new jwa(str));
        }
    }

    public static void u(k97 k97Var) {
        if (k97Var == null || p(k97Var)) {
            return;
        }
        ArrayList arrayList = R;
        if (arrayList == null) {
            arrayList = new ArrayList(1);
            R = arrayList;
        }
        arrayList.add(Integer.valueOf(v(k97Var)));
    }

    public static int v(k97 k97Var) {
        if (k97Var == null) {
            return 0;
        }
        return Objects.hash(Integer.valueOf(k97Var.K1), Long.valueOf(k97.B0(k97Var.k)), Integer.valueOf(k97Var.f1()));
    }

    public static void z(k97 k97Var, boolean z) {
        TLRPC.Message message = k97Var.k;
        if (message != null) {
            message.voiceTranscriptionForce = true;
            gk7 a0 = gk7.a0(k97Var.K1);
            long B0 = k97.B0(k97Var.k);
            a0.a.b(new nc7(a0, k97Var.f1(), B0, (TLObject) k97Var.k, (byte) 11));
            if (z) {
                ul.e3(new iu1(k97Var, (byte) 4));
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
        this.v.set(rect.left - ul.M(8.0f), rect.top - ul.M(8.0f), ul.M(8.0f) + rect.right, ul.M(8.0f) + rect.bottom);
        Path path = this.C;
        if (path == null) {
            this.C = new Path();
        } else {
            path.rewind();
        }
        RectF rectF = ul.P;
        rectF.set(rect);
        Path path2 = this.C;
        float f3 = this.E;
        path2.addRoundRect(rectF, f3, f3, Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.C);
        float f4 = this.e * f;
        if (f4 > 0.0f) {
            qd2 qd2Var = ((yc2) this).X.a;
            Paint b2 = qd2Var.S5.Q5() ? qd2Var.b2("paintChatActionBackground") : qd2Var.b2("paintChatTimeBackground");
            int alpha = b2.getAlpha();
            b2.setAlpha((int) (alpha * f4));
            qd2Var.z();
            canvas.drawRect(rect, b2);
            if (b2 == qd2Var.b2("paintChatActionBackground") && qd2Var.h2()) {
                int alpha2 = svb.h2.getAlpha();
                svb.h2.setAlpha((int) (alpha2 * f4));
                canvas.drawRect(rect, svb.h2);
                svb.h2.setAlpha(alpha2);
            }
            b2.setAlpha(alpha);
        }
        Paint paint = this.f;
        if (paint != null) {
            int alpha3 = paint.getAlpha();
            this.f.setAlpha((int) (alpha3 * f));
            canvas.drawRect(rect, this.f);
            this.f.setAlpha(alpha3);
        }
        kg0 kg0Var = this.q;
        if (kg0Var != null) {
            kg0Var.setBounds(rect);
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
                bb4 bb4Var = this.B;
                fArr[1] = (bb4Var.getInterpolation((j - i2) / 667.0f) * 250.0f) + f6;
                float[] fArr3 = this.N;
                fArr3[z3 ? 1 : 0] = (bb4Var.getInterpolation((j - (i2 + 667)) / 667.0f) * 250.0f) + fArr3[z3 ? 1 : 0];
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
            this.g.setStrokeWidth(ul.M(1.5f));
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
        canvas.translate(ul.M(-13.0f) + rect.centerX(), ul.M(-13.0f) + rect.centerY());
        canvas.saveLayerAlpha(0.0f, 0.0f, ul.M(26.0f), ul.M(26.0f), yt7.d4, 31);
        if (this.y) {
            d99 d99Var = this.n;
            d99Var.setAlpha((int) (this.m * f));
            d99Var.draw(canvas);
        } else {
            d99 d99Var2 = this.p;
            d99Var2.setAlpha((int) (this.o * f));
            d99Var2.draw(canvas);
        }
        float d = this.j.d((!this.i || this.y || this.k) ? z : true);
        if (d > 0.0f) {
            canvas.save();
            canvas.translate(ul.M(18.0f), ul.M(12.0f));
            if (this.I == null) {
                Paint paint2 = new Paint(1);
                this.I = paint2;
                paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
            }
            RectF rectF2 = ul.P;
            rectF2.set(0.0f, -ul.M(0.4f), ul.M(6.666f), ul.M(8.733f));
            canvas.scale(d, d, rectF2.centerX(), rectF2.centerY());
            canvas.drawRoundRect(rectF2, ul.M(2.0f), ul.M(2.0f), this.I);
            Paint paint3 = this.J;
            if (paint3 == null) {
                paint3 = new Paint(1);
                this.J = paint3;
            }
            paint3.setColor(this.c);
            int i19 = (int) (d * 255.0f);
            this.J.setAlpha(i19);
            rectF2.set(0.0f, ul.M(3.33f), ul.M(6.666f), ul.M(8.33f));
            canvas.drawRoundRect(rectF2, ul.M(1.33f), ul.M(1.33f), this.J);
            if (this.M == null || Math.abs(this.L - ul.p) > 0.1f) {
                this.L = ul.p;
                Path path8 = new Path();
                this.M = path8;
                path8.moveTo(ul.M(1.66f), ul.M(3.33f));
                this.M.lineTo(ul.M(1.66f), ul.M(2.0f));
                rectF2.set(ul.M(1.66f), ul.M(0.33f), ul.M(4.99f), ul.M(3.6599998f));
                this.M.arcTo(rectF2, -180.0f, 180.0f, z);
                this.M.lineTo(ul.M(5.0f), ul.M(3.33f));
            }
            if (this.K == null) {
                Paint paint4 = new Paint(1);
                this.K = paint4;
                paint4.setStyle(Paint.Style.STROKE);
            }
            this.K.setStrokeWidth(ul.M(f2));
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
        qd2 qd2Var = this.r;
        if (qd2Var != null) {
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
                if ((z4 || e(qd2Var.getMessageObject()) || F(qd2Var.getMessageObject())) && qd2Var.getMessageObject().q4()) {
                    w(true, true);
                }
            }
            kg0 kg0Var = this.q;
            if (kg0Var != null) {
                kg0Var.setState(StateSet.NOTHING);
                qd2Var.invalidate();
            }
            this.A = false;
            if (z) {
                if (z4 || z2) {
                    if (!z2) {
                        this.w = true;
                    }
                    E(qd2Var.getMessageObject(), z3, qd2Var.getDelegate());
                } else if (e(qd2Var.getMessageObject()) || F(qd2Var.getMessageObject()) || !(qd2Var.getMessageObject() == null || qd2Var.getMessageObject().k == null || TextUtils.isEmpty(qd2Var.getMessageObject().k.voiceTranscription))) {
                    E(qd2Var.getMessageObject(), z3, qd2Var.getDelegate());
                } else if (qd2Var.getDelegate() != null) {
                    if (qh7.s1(qd2Var.c6).J3 > 0) {
                        qd2Var.getDelegate().X(3);
                    } else {
                        qd2Var.getDelegate().X(0);
                    }
                }
            }
        }
    }

    public final void w(boolean z, boolean z2) {
        this.k = z;
        a6a a6aVar = this.s;
        if (!a6aVar.z && z && a6aVar.B.c <= 0.0f) {
            a6aVar.A = SystemClock.elapsedRealtime();
        }
        a6aVar.z = z;
        qd2 qd2Var = a6aVar.n;
        if (qd2Var != null) {
            qd2Var.invalidate();
        }
        zm zmVar = this.l;
        if (!z2) {
            zmVar.f(this.k, true);
        } else if (zmVar.c <= 0.0f) {
            this.t = SystemClock.elapsedRealtime();
        }
        qd2 qd2Var2 = this.r;
        if (qd2Var2 != null) {
            qd2Var2.invalidate();
        }
    }

    public final void x(boolean z, boolean z2) {
        qd2 qd2Var;
        if (this.i != z && (qd2Var = this.r) != null) {
            qd2Var.invalidate();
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
            ((yc2) this).X.a.S2 = true;
        }
        this.z = z;
        d99 d99Var = this.p;
        d99 d99Var2 = this.n;
        if (!z2) {
            this.y = z;
            d99Var2.stop();
            d99Var.stop();
            d99Var2.I(0);
            d99Var.I(0);
        } else if (z) {
            if (!z3) {
                this.y = false;
                d99Var2.I(0);
                d99Var.I(0);
                d99Var.start();
            }
        } else if (z3) {
            this.y = true;
            d99Var.I(0);
            d99Var2.I(0);
            d99Var2.start();
        }
        qd2 qd2Var = this.r;
        if (qd2Var != null) {
            qd2Var.invalidate();
        }
    }
}
