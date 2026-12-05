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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public abstract class gac {
    public static HashMap P;
    public static HashMap Q;
    public static ArrayList R;
    public static hd1 W;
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
    public final um j;
    public boolean k;
    public final um l;
    public int m;
    public final u89 n;
    public int o;
    public final u89 p;
    public fg0 q;
    public final ld2 r;
    public final q5a s;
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
    public final xa4 B = new xa4((byte) 1);
    public long t = SystemClock.elapsedRealtime();

    public gac(ld2 ld2Var, q5a q5aVar) {
        boolean z = false;
        z = false;
        final byte b = 1;
        this.r = ld2Var;
        this.s = q5aVar;
        Rect rect = new Rect(0, 0, pl.M(30.0f), pl.M(30.0f));
        this.u = rect;
        Rect rect2 = new Rect(rect);
        this.v = rect2;
        rect2.inset(pl.M(8.0f), pl.M(8.0f));
        u89 u89Var = new u89(org.telegram.messenger.beta.R.raw.transcribe_out, pl.M(26.0f), pl.M(26.0f));
        this.p = u89Var;
        u89Var.I(0);
        u89Var.setCallback(ld2Var);
        final byte b2 = z ? (byte) 1 : (byte) 0;
        u89Var.O(19, new Runnable(this) { // from class: cac
            public final /* synthetic */ gac b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b2;
                gac gacVar = this.b;
                switch (b3) {
                    case 0:
                        gacVar.p.stop();
                        u89 u89Var2 = gacVar.n;
                        u89Var2.stop();
                        gacVar.z = true;
                        gacVar.y = true;
                        u89Var2.I(0);
                        break;
                    default:
                        gacVar.n.stop();
                        u89 u89Var3 = gacVar.p;
                        u89Var3.stop();
                        gacVar.z = false;
                        gacVar.y = false;
                        u89Var3.I(0);
                        break;
                }
            }
        });
        u89Var.F(true);
        u89 u89Var2 = new u89(org.telegram.messenger.beta.R.raw.transcribe_in, pl.M(26.0f), pl.M(26.0f));
        this.n = u89Var2;
        u89Var2.I(0);
        u89Var2.setCallback(ld2Var);
        u89Var2.N(ld2Var);
        u89Var2.O(19, new Runnable(this) { // from class: cac
            public final /* synthetic */ gac b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b;
                gac gacVar = this.b;
                switch (b3) {
                    case 0:
                        gacVar.p.stop();
                        u89 u89Var22 = gacVar.n;
                        u89Var22.stop();
                        gacVar.z = true;
                        gacVar.y = true;
                        u89Var22.I(0);
                        break;
                    default:
                        gacVar.n.stop();
                        u89 u89Var3 = gacVar.p;
                        u89Var3.stop();
                        gacVar.z = false;
                        gacVar.y = false;
                        u89Var3.I(0);
                        break;
                }
            }
        });
        u89Var2.F(true);
        this.y = false;
        this.z = false;
        if (ld2Var.getMessageObject() != null && nic.h(ld2Var.getMessageObject().K1).p()) {
            z = true;
        }
        this.x = z;
        j63 j63Var = j63.h;
        this.l = new um(250L, ld2Var, j63Var);
        this.j = new um(250L, ld2Var, j63Var);
    }

    public static boolean A(e97 e97Var) {
        if (e97Var != null) {
            int i = e97Var.K1;
            if (e97Var.k == null || l(e97Var) || F(e97Var) || !TextUtils.isEmpty(e97Var.k.voiceTranscription)) {
                return false;
            }
            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
            kh7 s1 = kh7.s1(i);
            if (!nic.h(i).p() && s1.K3 != 0 && connectionsManager.getCurrentTime() <= s1.K3 && s1.L3 <= 0) {
                return true;
            }
        }
        return false;
    }

    public static void B(e97 e97Var) {
        Integer valueOf = Integer.valueOf(v(e97Var));
        e97 e97Var2 = (e97) T.remove(valueOf);
        Runnable runnable = (Runnable) U.remove(valueOf);
        q(valueOf);
        if (e97Var2 == null) {
            return;
        }
        if (runnable != null) {
            runnable.run();
        }
        HashMap hashMap = Q;
        if (hashMap != null) {
            hashMap.remove(valueOf);
        }
        e97[] e97VarArr = {e97Var2, e97Var};
        for (int i = 0; i < 2; i++) {
            TLRPC.Message message = e97VarArr[i].k;
            if (message != null && message.voiceTranscriptionLocal && !message.voiceTranscriptionFinal) {
                message.voiceTranscription = null;
                message.voiceTranscriptionWords = null;
                message.voiceTranscriptionLocal = false;
                message.voiceTranscriptionOpen = false;
            }
        }
        if (e21.a) {
            ef4.b("local transcription of msg_id=" + e97Var.f1() + " stopped");
        }
        rt7.f(e97Var2.K1).k(rt7.C1, e97Var2);
    }

    public static void C(e97 e97Var, fd2 fd2Var) {
        int i = e97Var.K1;
        if (Q == null) {
            Q = new HashMap();
        }
        Integer valueOf = Integer.valueOf(v(e97Var));
        Q.put(valueOf, e97Var);
        T.put(valueOf, e97Var);
        ze4.H(i);
        File O2 = ze4.O(e97Var.k, false, true);
        if (O2 != null && O2.exists()) {
            D(e97Var, O2.getAbsolutePath());
            return;
        }
        String s = ze4.s(null, e97Var.F0());
        rt7 f = rt7.f(i);
        dac dacVar = new dac(s, f, e97Var, fd2Var);
        f.a(dacVar, rt7.a2);
        f.a(dacVar, rt7.b2);
        U.put(valueOf, new q0c((Object) f, (Object) dacVar, (byte) 8));
        ze4.H(i).Z(e97Var.F0(), e97Var, 3, 0);
    }

    public static void D(e97 e97Var, String str) {
        int i = e97Var.K1;
        long B0 = e97.B0(e97Var.k);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        oo3 h0 = DictationAsr.h0(jp3.e(B0));
        if (e21.a) {
            ef4.b("local transcription of msg_id=" + e97Var.f1() + " with " + h0);
        }
        Integer valueOf = Integer.valueOf(v(e97Var));
        HashMap hashMap = U;
        eac eacVar = new eac(valueOf, e97Var, i, B0, elapsedRealtime);
        boolean z = false;
        boolean[] zArr = {false};
        Context context = a.b;
        ExecutorService executorService = DictationLid.a;
        mo3[] W2 = DictationAsr.W();
        int length = W2.length;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                break;
            }
            mo3 mo3Var = W2[i2];
            if (DictationAsr.B(mo3Var) && DictationAsr.I(mo3Var)) {
                z = true;
                break;
            }
            i2++;
        }
        DictationLid.a(context, z, true);
        new Thread(new dp1(str, zArr, eacVar, h0, (byte) 14), "DictationAsrFile").start();
        hashMap.put(valueOf, new pn1(zArr, (byte) 2));
    }

    public static void E(final e97 e97Var, boolean z, final fd2 fd2Var) {
        String str;
        if (e97Var == null || e97Var.k == null || !e97Var.q4()) {
            return;
        }
        final int i = e97Var.K1;
        final long elapsedRealtime = SystemClock.elapsedRealtime();
        TLRPC.InputPeer m1 = kh7.s1(i).m1(e97Var.k.peer_id);
        final long m = uh3.m(m1);
        TLRPC.Message message = e97Var.k;
        final int i2 = message.id;
        final byte b = 1;
        if (!z) {
            B(e97Var);
            HashMap hashMap = Q;
            if (hashMap != null) {
                hashMap.remove(Integer.valueOf(v(e97Var)));
            }
            e97Var.k.voiceTranscriptionOpen = false;
            ak7 a0 = ak7.a0(i);
            a0.a.b(new fc7(a0, i2, m, (TLObject) e97Var.k, (byte) 11));
            pl.e3(new Runnable() { // from class: aac
                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = b;
                    e97 e97Var2 = e97Var;
                    int i3 = i;
                    switch (b2) {
                        case 0:
                            rt7 f = rt7.f(i3);
                            Boolean bool = Boolean.TRUE;
                            f.k(rt7.C1, e97Var2, null, null, bool, bool);
                            break;
                        default:
                            rt7.f(i3).k(rt7.C1, e97Var2, null, null, Boolean.FALSE, null);
                            break;
                    }
                }
            });
            return;
        }
        if (message.voiceTranscription != null && message.voiceTranscriptionFinal && (!message.voiceTranscriptionLocal || F(e97Var))) {
            u(e97Var);
            e97Var.k.voiceTranscriptionOpen = true;
            ak7 a02 = ak7.a0(i);
            a02.a.b(new fc7(a02, i2, m, (TLObject) e97Var.k, (byte) 11));
            pl.e3(new Runnable() { // from class: aac
                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = r3;
                    e97 e97Var2 = e97Var;
                    int i3 = i;
                    switch (b2) {
                        case 0:
                            rt7 f = rt7.f(i3);
                            Boolean bool = Boolean.TRUE;
                            f.k(rt7.C1, e97Var2, null, null, bool, bool);
                            break;
                        default:
                            rt7.f(i3).k(rt7.C1, e97Var2, null, null, Boolean.FALSE, null);
                            break;
                    }
                }
            });
            return;
        }
        if (F(e97Var)) {
            oo3 h0 = DictationAsr.h0(jp3.e(e97.B0(e97Var.k)));
            if (h0 == null) {
                str = null;
            } else {
                if (!DictationAsr.Y((mo3) h0.b)) {
                    C(e97Var, fd2Var);
                    return;
                }
                str = h0.t();
            }
            s(e97Var, str);
            return;
        }
        if (m(e97Var)) {
            r(e97Var);
            return;
        }
        if (e21.a) {
            ef4.b("sending Transcription request, msg_id=" + i2 + " dialog_id=" + m);
        }
        TLRPC.TL_messages_transcribeAudio tL_messages_transcribeAudio = new TLRPC.TL_messages_transcribeAudio();
        tL_messages_transcribeAudio.peer = m1;
        tL_messages_transcribeAudio.msg_id = i2;
        if (Q == null) {
            Q = new HashMap();
        }
        final Integer valueOf = Integer.valueOf(v(e97Var));
        Q.put(valueOf, e97Var);
        S.remove(valueOf);
        ConnectionsManager.getInstance(i).sendRequest(tL_messages_transcribeAudio, new RequestDelegate() { // from class: bac
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                long j;
                boolean z2;
                String str2;
                boolean remove = gac.S.remove(valueOf);
                int i3 = i2;
                if (remove) {
                    if (e21.a) {
                        ef4.b("Transcription reply for msg_id=" + i3 + " dropped: on-device now");
                        return;
                    }
                    return;
                }
                boolean z3 = tLObject instanceof TLRPC.TL_messages_transcribedAudio;
                byte b2 = 8;
                int i4 = i;
                fd2 fd2Var2 = fd2Var;
                e97 e97Var2 = e97Var;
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
                        kh7 s1 = kh7.s1(i4);
                        int i5 = tL_messages_transcribedAudio.trial_remains_num;
                        if (i5 != s1.L3) {
                            s1.L3 = i5;
                            s1.a4.edit().putInt("transcribeAudioTrialCurrentNumber", s1.L3).apply();
                        }
                        kh7 s12 = kh7.s1(i4);
                        int i6 = tL_messages_transcribedAudio.trial_remains_until_date;
                        if (i6 != s12.K3) {
                            s12.K3 = i6;
                            s12.a4.edit().putInt("transcribeAudioTrialCooldownUntil", s12.K3).apply();
                            pl.e3(new wc7(s12, b2));
                        }
                        pl.e3(new q0c((Object) fd2Var2, (Object) tL_messages_transcribedAudio, (byte) 7));
                    }
                    HashMap hashMap2 = gac.P;
                    if (hashMap2 == null) {
                        hashMap2 = new HashMap();
                        gac.P = hashMap2;
                    }
                    hashMap2.put(Long.valueOf(j2), e97Var2);
                    e97Var2.k.voiceTranscriptionId = j2;
                    j = j2;
                    z2 = z5;
                } else {
                    if (tL_error != null && (str2 = tL_error.text) != null && str2.startsWith("FLOOD_WAIT_")) {
                        kh7 s13 = kh7.s1(i4);
                        if (s13.L3 != 0) {
                            s13.L3 = 0;
                            s13.a4.edit().putInt("transcribeAudioTrialCurrentNumber", s13.L3).apply();
                        }
                        kh7 s14 = kh7.s1(i4);
                        int intValue = Utilities.z(tL_error.text).intValue() + ConnectionsManager.getInstance(i4).getCurrentTime();
                        if (intValue != s14.K3) {
                            s14.K3 = intValue;
                            s14.a4.edit().putInt("transcribeAudioTrialCooldownUntil", s14.K3).apply();
                            pl.e3(new wc7(s14, b2));
                        }
                        pl.e3(new a69(e97Var2, fd2Var2, i4, (byte) 29));
                        return;
                    }
                    j = 0;
                    z2 = true;
                }
                String str5 = str3;
                long elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
                gac.u(e97Var2);
                TLRPC.Message message2 = e97Var2.k;
                message2.voiceTranscriptionOpen = true;
                message2.voiceTranscriptionFinal = z2;
                message2.voiceTranscriptionLocal = false;
                message2.voiceTranscriptionWords = null;
                if (e21.a) {
                    ef4.b("Transcription request sent, received final=" + z2 + " id=" + j + " text=" + str5);
                }
                ak7 a03 = ak7.a0(i4);
                a03.a.b(new vz((Object) a03, i3, m, (Object) e97Var2.k, (Object) str5, (byte) 6));
                if (z2) {
                    pl.f3(new z9c(e97Var2, j, str5, (byte) 1), Math.max(0L, 350 - elapsedRealtime2));
                }
            }
        }, nic.h(i).p() ? (byte) 0 : ConnectionsManager.USE_IPV4_ONLY);
    }

    public static boolean F(e97 e97Var) {
        if (e97Var != null) {
            int i = e97Var.K1;
            if ((e97.R4(e97Var.k) || e97Var.h4()) && ((m(e97Var) || DictationAsr.G(i)) && DictationAsr.H(i) && e97Var.M0() * 16000.0d * 4.0d < 3.145728E8d)) {
                return true;
            }
        }
        return false;
    }

    public static void a(Path path, int i, int i2, int i3, int i4, float f, float f2) {
        float a = p1f.a(f, 0.0f, 1.0f);
        float a2 = p1f.a(f2, 0.0f, 1.0f) - a;
        if (a2 <= 0.0f) {
            return;
        }
        if (i4 == 1) {
            pl.P.set(i - i3, i2, i, i2 + i3);
        } else if (i4 == 2) {
            pl.P.set(i - i3, i2 - i3, i, i2);
        } else if (i4 == 3) {
            pl.P.set(i, i2 - i3, i + i3, i2);
        } else if (i4 == 4) {
            pl.P.set(i, i2, i + i3, i2 + i3);
        }
        path.addArc(pl.P, (a * 90.0f) + ((i4 * 90) - 180), a2 * 90.0f);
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
        float a = p1f.a(f, 0.0f, 1.0f);
        if (p1f.a(f2, 0.0f, 1.0f) - a <= 0.0f) {
            return;
        }
        path.moveTo(pl.W1(a, i, i3), pl.W1(a, i2, i4));
        path.lineTo(pl.W1(r8, i, i3), pl.W1(r8, i2, i4));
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

    public static boolean e(e97 e97Var) {
        if (e97Var == null) {
            return false;
        }
        int i = e97Var.K1;
        if (e97Var.k == null) {
            return false;
        }
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
        kh7 s1 = kh7.s1(i);
        if (l(e97Var)) {
            return true;
        }
        if (s1.J3 <= 0 || e97Var.M0() > s1.n4.a2.f()) {
            return false;
        }
        return s1.K3 == 0 || connectionsManager.getCurrentTime() > s1.K3 || s1.L3 > 0;
    }

    public static void f(e97 e97Var) {
        if (!k(e97Var)) {
            if (n(e97Var)) {
                E(e97Var, false, null);
                return;
            }
            return;
        }
        int i = e97Var.K1;
        Integer valueOf = Integer.valueOf(v(e97Var));
        TLRPC.Message message = e97Var.k;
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
        ak7 a0 = ak7.a0(i);
        a0.a.b(new vz((Object) a0, e97Var.f1(), e97.B0(e97Var.k), (Object) message, (Object) null, (byte) 6));
        if (e21.a) {
            ef4.b("server transcription of msg_id=" + e97Var.f1() + " pending while on-device now: transcribing on the device");
        }
        oo3 h0 = DictationAsr.h0(jp3.e(e97.B0(e97Var.k)));
        int i2 = rt7.C1;
        if (h0 == null || DictationAsr.Y((mo3) h0.b)) {
            rt7.f(i).k(i2, e97Var, null, null, Boolean.FALSE, null);
        } else {
            C(e97Var, null);
            rt7.f(i).k(i2, e97Var);
        }
    }

    public static boolean h(e97 e97Var, long j, String str) {
        try {
            HashMap hashMap = P;
            e97 e97Var2 = e97Var == null ? (hashMap == null || !hashMap.containsKey(Long.valueOf(j))) ? null : (e97) P.remove(Long.valueOf(j)) : e97Var;
            if (e97Var2 != null && e97Var2.k != null) {
                HashMap hashMap2 = Q;
                if (hashMap2 != null) {
                    hashMap2.remove(Integer.valueOf(v(e97Var2)));
                }
                TLRPC.Message message = e97Var2.k;
                message.voiceTranscriptionFinal = true;
                message.voiceTranscriptionLocal = false;
                message.voiceTranscriptionWords = null;
                ak7 a0 = ak7.a0(e97Var2.K1);
                a0.a.b(new vz((Object) a0, e97Var2.f1(), e97.B0(e97Var2.k), (Object) e97Var2.k, (Object) str, (byte) 6));
                pl.e3(new z9c(e97Var2, j, str, (byte) 0));
                return true;
            }
        } catch (Exception unused) {
        }
        return false;
    }

    public static int i(int i) {
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
        kh7 s1 = kh7.s1(i);
        if (s1.J3 <= 0) {
            return 0;
        }
        return (s1.K3 == 0 || connectionsManager.getCurrentTime() > s1.K3) ? s1.J3 : s1.L3;
    }

    public static boolean k(e97 e97Var) {
        if (e97Var != null && e97Var.k != null && F(e97Var) && !m(e97Var)) {
            TLRPC.Message message = e97Var.k;
            if (!message.voiceTranscriptionLocal && !message.voiceTranscriptionFinal) {
                if (!T.containsKey(Integer.valueOf(v(e97Var)))) {
                    return message.voiceTranscriptionOpen || o(e97Var);
                }
            }
        }
        return false;
    }

    public static boolean l(e97 e97Var) {
        if (e97Var == null || e97Var.k == null) {
            return false;
        }
        kh7 s1 = kh7.s1(e97Var.K1);
        TLRPC.Chat M0 = s1.M0(Long.valueOf(e97Var.x0()));
        return ne2.n0(M0) && M0.level >= s1.n4.k2.f();
    }

    public static boolean m(e97 e97Var) {
        return e97Var != null && uh3.B(e97.B0(e97Var.k));
    }

    public static boolean n(e97 e97Var) {
        TLRPC.Message message;
        if (e97Var != null && (message = e97Var.k) != null && ((e97.R4(message) || e97Var.h4()) && e97Var.q4())) {
            TLRPC.Message message2 = e97Var.k;
            if (message2.voiceTranscriptionOpen && message2.voiceTranscriptionFinal && message2.voiceTranscription != null && message2.voiceTranscriptionLocal && !F(e97Var) && ((nic.h(e97Var.K1).p() || e(e97Var)) && !o(e97Var))) {
                return true;
            }
        }
        return k(e97Var);
    }

    public static boolean o(e97 e97Var) {
        TLRPC.Message message;
        HashMap hashMap = Q;
        if (hashMap != null && (hashMap.containsValue(e97Var) || Q.containsKey(Integer.valueOf(v(e97Var))))) {
            return true;
        }
        HashMap hashMap2 = P;
        return (hashMap2 == null || e97Var == null || (message = e97Var.k) == null || !hashMap2.containsKey(Long.valueOf(message.voiceTranscriptionId))) ? false : true;
    }

    public static boolean p(e97 e97Var) {
        if (R != null) {
            return !e97Var.h4() || R.contains(Integer.valueOf(v(e97Var)));
        }
        return false;
    }

    public static void q(Integer num) {
        hd1 hd1Var;
        HashMap hashMap = V;
        hashMap.remove(num);
        if (!hashMap.isEmpty() || (hd1Var = W) == null) {
            return;
        }
        hd1Var.e();
        W = null;
    }

    public static void r(e97 e97Var) {
        q(Integer.valueOf(v(e97Var)));
        T.remove(Integer.valueOf(v(e97Var)));
        U.remove(Integer.valueOf(v(e97Var)));
        HashMap hashMap = Q;
        if (hashMap != null) {
            hashMap.remove(Integer.valueOf(v(e97Var)));
        }
        if (e21.a) {
            ef4.b("local transcription of msg_id=" + e97Var.f1() + " failed");
        }
        rt7.f(e97Var.K1).k(rt7.C1, e97Var);
    }

    public static void s(e97 e97Var, String str) {
        r(e97Var);
        if (e21.a) {
            ef4.b("local transcription of msg_id=" + e97Var.f1() + ": no model and no auto-download, opening speech settings (lang=" + str + ")");
        }
        e S2 = LaunchActivity.S();
        if (S2 != null) {
            S2.presentFragment(new bwa(str));
        }
    }

    public static void u(e97 e97Var) {
        if (e97Var == null || p(e97Var)) {
            return;
        }
        ArrayList arrayList = R;
        if (arrayList == null) {
            arrayList = new ArrayList(1);
            R = arrayList;
        }
        arrayList.add(Integer.valueOf(v(e97Var)));
    }

    public static int v(e97 e97Var) {
        if (e97Var == null) {
            return 0;
        }
        return Objects.hash(Integer.valueOf(e97Var.K1), Long.valueOf(e97.B0(e97Var.k)), Integer.valueOf(e97Var.f1()));
    }

    public static void z(e97 e97Var, boolean z) {
        TLRPC.Message message = e97Var.k;
        if (message != null) {
            message.voiceTranscriptionForce = true;
            ak7 a0 = ak7.a0(e97Var.K1);
            long B0 = e97.B0(e97Var.k);
            a0.a.b(new fc7(a0, e97Var.f1(), B0, (TLObject) e97Var.k, (byte) 11));
            if (z) {
                pl.e3(new du1(e97Var, (byte) 4));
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
        this.v.set(rect.left - pl.M(8.0f), rect.top - pl.M(8.0f), pl.M(8.0f) + rect.right, pl.M(8.0f) + rect.bottom);
        Path path = this.C;
        if (path == null) {
            this.C = new Path();
        } else {
            path.rewind();
        }
        RectF rectF = pl.P;
        rectF.set(rect);
        Path path2 = this.C;
        float f3 = this.E;
        path2.addRoundRect(rectF, f3, f3, Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.C);
        float f4 = this.e * f;
        if (f4 > 0.0f) {
            ld2 ld2Var = ((tc2) this).X.a;
            Paint c2 = ld2Var.T5.Q5() ? ld2Var.c2("paintChatActionBackground") : ld2Var.c2("paintChatTimeBackground");
            int alpha = c2.getAlpha();
            c2.setAlpha((int) (alpha * f4));
            ld2Var.x();
            canvas.drawRect(rect, c2);
            if (c2 == ld2Var.c2("paintChatActionBackground") && ld2Var.i2()) {
                int alpha2 = lvb.h2.getAlpha();
                lvb.h2.setAlpha((int) (alpha2 * f4));
                canvas.drawRect(rect, lvb.h2);
                lvb.h2.setAlpha(alpha2);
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
        fg0 fg0Var = this.q;
        if (fg0Var != null) {
            fg0Var.setBounds(rect);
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
                xa4 xa4Var = this.B;
                fArr[1] = (xa4Var.getInterpolation((j - i2) / 667.0f) * 250.0f) + f6;
                float[] fArr3 = this.N;
                fArr3[z3 ? 1 : 0] = (xa4Var.getInterpolation((j - (i2 + 667)) / 667.0f) * 250.0f) + fArr3[z3 ? 1 : 0];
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
            this.g.setStrokeWidth(pl.M(1.5f));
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
        canvas.translate(pl.M(-13.0f) + rect.centerX(), pl.M(-13.0f) + rect.centerY());
        canvas.saveLayerAlpha(0.0f, 0.0f, pl.M(26.0f), pl.M(26.0f), rt7.d4, 31);
        if (this.y) {
            u89 u89Var = this.n;
            u89Var.setAlpha((int) (this.m * f));
            u89Var.draw(canvas);
        } else {
            u89 u89Var2 = this.p;
            u89Var2.setAlpha((int) (this.o * f));
            u89Var2.draw(canvas);
        }
        float d = this.j.d((!this.i || this.y || this.k) ? z : true);
        if (d > 0.0f) {
            canvas.save();
            canvas.translate(pl.M(18.0f), pl.M(12.0f));
            if (this.I == null) {
                Paint paint2 = new Paint(1);
                this.I = paint2;
                paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
            }
            RectF rectF2 = pl.P;
            rectF2.set(0.0f, -pl.M(0.4f), pl.M(6.666f), pl.M(8.733f));
            canvas.scale(d, d, rectF2.centerX(), rectF2.centerY());
            canvas.drawRoundRect(rectF2, pl.M(2.0f), pl.M(2.0f), this.I);
            Paint paint3 = this.J;
            if (paint3 == null) {
                paint3 = new Paint(1);
                this.J = paint3;
            }
            paint3.setColor(this.c);
            int i19 = (int) (d * 255.0f);
            this.J.setAlpha(i19);
            rectF2.set(0.0f, pl.M(3.33f), pl.M(6.666f), pl.M(8.33f));
            canvas.drawRoundRect(rectF2, pl.M(1.33f), pl.M(1.33f), this.J);
            if (this.M == null || Math.abs(this.L - pl.p) > 0.1f) {
                this.L = pl.p;
                Path path8 = new Path();
                this.M = path8;
                path8.moveTo(pl.M(1.66f), pl.M(3.33f));
                this.M.lineTo(pl.M(1.66f), pl.M(2.0f));
                rectF2.set(pl.M(1.66f), pl.M(0.33f), pl.M(4.99f), pl.M(3.6599998f));
                this.M.arcTo(rectF2, -180.0f, 180.0f, z);
                this.M.lineTo(pl.M(5.0f), pl.M(3.33f));
            }
            if (this.K == null) {
                Paint paint4 = new Paint(1);
                this.K = paint4;
                paint4.setStyle(Paint.Style.STROKE);
            }
            this.K.setStrokeWidth(pl.M(f2));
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
                if ((z4 || e(ld2Var.getMessageObject()) || F(ld2Var.getMessageObject())) && ld2Var.getMessageObject().q4()) {
                    w(true, true);
                }
            }
            fg0 fg0Var = this.q;
            if (fg0Var != null) {
                fg0Var.setState(StateSet.NOTHING);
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
                    if (kh7.s1(ld2Var.d6).J3 > 0) {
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
        q5a q5aVar = this.s;
        if (!q5aVar.z && z && q5aVar.B.c <= 0.0f) {
            q5aVar.A = SystemClock.elapsedRealtime();
        }
        q5aVar.z = z;
        ld2 ld2Var = q5aVar.n;
        if (ld2Var != null) {
            ld2Var.invalidate();
        }
        um umVar = this.l;
        if (!z2) {
            umVar.f(this.k, true);
        } else if (umVar.c <= 0.0f) {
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
        u89 u89Var = this.p;
        u89 u89Var2 = this.n;
        if (!z2) {
            this.y = z;
            u89Var2.stop();
            u89Var.stop();
            u89Var2.I(0);
            u89Var.I(0);
        } else if (z) {
            if (!z3) {
                this.y = false;
                u89Var2.I(0);
                u89Var.I(0);
                u89Var.start();
            }
        } else if (z3) {
            this.y = true;
            u89Var.I(0);
            u89Var2.I(0);
            u89Var2.start();
        }
        ld2 ld2Var = this.r;
        if (ld2Var != null) {
            ld2Var.invalidate();
        }
    }
}
