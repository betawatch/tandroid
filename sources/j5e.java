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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class j5e {
    public static HashMap Q;
    public static HashMap R;
    public static ArrayList S;
    public static ef1 X;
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
    public final go j;
    public boolean k;
    public final go l;
    public int m;
    public final qi9 n;
    public int o;
    public final qi9 p;
    public f3a q;
    public final vf2 r;
    public final zfa s;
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
    public final eg4 C = new eg4((byte) 1);
    public long t = SystemClock.elapsedRealtime();

    public j5e(vf2 vf2Var, zfa zfaVar) {
        boolean z = false;
        z = false;
        final byte b = 1;
        this.r = vf2Var;
        this.s = zfaVar;
        Rect rect = new Rect(0, 0, an.M(30.0f), an.M(30.0f));
        this.u = rect;
        Rect rect2 = new Rect(rect);
        this.v = rect2;
        rect2.inset(an.M(8.0f), an.M(8.0f));
        qi9 qi9Var = new qi9(org.telegram.messenger.beta.R.raw.transcribe_out, an.M(26.0f), an.M(26.0f));
        this.p = qi9Var;
        qi9Var.I(0);
        qi9Var.setCallback(vf2Var);
        final byte b2 = z ? (byte) 1 : (byte) 0;
        qi9Var.O(19, new Runnable(this) { // from class: f5e
            public final /* synthetic */ j5e b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b2;
                j5e j5eVar = this.b;
                switch (b3) {
                    case 0:
                        j5eVar.p.stop();
                        qi9 qi9Var2 = j5eVar.n;
                        qi9Var2.stop();
                        j5eVar.z = true;
                        j5eVar.y = true;
                        qi9Var2.I(0);
                        break;
                    default:
                        j5eVar.n.stop();
                        qi9 qi9Var3 = j5eVar.p;
                        qi9Var3.stop();
                        j5eVar.z = false;
                        j5eVar.y = false;
                        qi9Var3.I(0);
                        break;
                }
            }
        });
        qi9Var.F(true);
        qi9 qi9Var2 = new qi9(org.telegram.messenger.beta.R.raw.transcribe_in, an.M(26.0f), an.M(26.0f));
        this.n = qi9Var2;
        qi9Var2.I(0);
        qi9Var2.setCallback(vf2Var);
        qi9Var2.N(vf2Var);
        qi9Var2.O(19, new Runnable(this) { // from class: f5e
            public final /* synthetic */ j5e b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b;
                j5e j5eVar = this.b;
                switch (b3) {
                    case 0:
                        j5eVar.p.stop();
                        qi9 qi9Var22 = j5eVar.n;
                        qi9Var22.stop();
                        j5eVar.z = true;
                        j5eVar.y = true;
                        qi9Var22.I(0);
                        break;
                    default:
                        j5eVar.n.stop();
                        qi9 qi9Var3 = j5eVar.p;
                        qi9Var3.stop();
                        j5eVar.z = false;
                        j5eVar.y = false;
                        qi9Var3.I(0);
                        break;
                }
            }
        });
        qi9Var2.F(true);
        this.y = false;
        this.z = false;
        if (vf2Var.getMessageObject() != null && aee.h(vf2Var.getMessageObject().K1).p()) {
            z = true;
        }
        this.x = z;
        c93 c93Var = c93.h;
        this.l = new go(250L, vf2Var, c93Var);
        this.j = new go(250L, vf2Var, c93Var);
    }

    public static boolean A(hh7 hh7Var) {
        if (hh7Var != null) {
            int i = hh7Var.K1;
            if (hh7Var.k == null || l(hh7Var) || F(hh7Var) || !TextUtils.isEmpty(hh7Var.k.voiceTranscription)) {
                return false;
            }
            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
            wp7 w1 = wp7.w1(i);
            if (!aee.h(i).p() && w1.N3 != 0 && connectionsManager.getCurrentTime() <= w1.N3 && w1.O3 <= 0) {
                return true;
            }
        }
        return false;
    }

    public static void B(hh7 hh7Var) {
        Integer valueOf = Integer.valueOf(v(hh7Var));
        hh7 hh7Var2 = (hh7) U.remove(valueOf);
        Runnable runnable = (Runnable) V.remove(valueOf);
        q(valueOf);
        if (hh7Var2 == null) {
            return;
        }
        if (runnable != null) {
            runnable.run();
        }
        HashMap hashMap = R;
        if (hashMap != null) {
            hashMap.remove(valueOf);
        }
        hh7[] hh7VarArr = {hh7Var2, hh7Var};
        for (int i = 0; i < 2; i++) {
            TLRPC.Message message = hh7VarArr[i].k;
            if (message != null && message.voiceTranscriptionLocal && !message.voiceTranscriptionFinal) {
                message.voiceTranscription = null;
                message.voiceTranscriptionWords = null;
                message.voiceTranscriptionLocal = false;
                message.voiceTranscriptionOpen = false;
            }
        }
        if (z31.a) {
            lk4.b("local transcription of msg_id=" + hh7Var.i1() + " stopped");
        }
        q28.f(hh7Var2.K1).k(q28.C1, hh7Var2);
    }

    public static void C(hh7 hh7Var, of2 of2Var) {
        int i = hh7Var.K1;
        if (R == null) {
            R = new HashMap();
        }
        Integer valueOf = Integer.valueOf(v(hh7Var));
        R.put(valueOf, hh7Var);
        U.put(valueOf, hh7Var);
        gk4.I(i);
        File P2 = gk4.P(hh7Var.k, false, true);
        if (P2 != null && P2.exists()) {
            D(hh7Var, P2.getAbsolutePath());
            return;
        }
        String t = gk4.t(null, hh7Var.I0());
        q28 f = q28.f(i);
        g5e g5eVar = new g5e(t, f, hh7Var, of2Var);
        f.a(g5eVar, q28.a2);
        f.a(g5eVar, q28.b2);
        V.put(valueOf, new vvd((Object) f, (Object) g5eVar, (byte) 9));
        gk4.I(i).a0(hh7Var.I0(), hh7Var, 3, 0);
    }

    public static void D(hh7 hh7Var, String str) {
        boolean z;
        int i = hh7Var.K1;
        long E0 = hh7.E0(hh7Var.k);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        final s63 w0 = DictationAsr.w0(st3.g(E0));
        if (z31.a) {
            lk4.b("local transcription of msg_id=" + hh7Var.i1() + " with " + w0);
        }
        Integer valueOf = Integer.valueOf(v(hh7Var));
        vs3 y = DictationAsr.y(i, E0, hh7Var);
        HashMap hashMap = V;
        h5e h5eVar = new h5e(valueOf, hh7Var, i, E0, elapsedRealtime);
        boolean[] zArr = {false};
        Context context = a.b;
        ExecutorService executorService = DictationLid.a;
        xs3[] k0 = DictationAsr.k0();
        int length = k0.length;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                z = false;
                break;
            }
            xs3 xs3Var = k0[i2];
            if (DictationAsr.N(xs3Var) && DictationAsr.V(xs3Var)) {
                z = true;
                break;
            }
            i2++;
        }
        DictationLid.a(context, z, true);
        if (w0 != null && !DictationAsr.S((xs3) w0.b) && DictationAsr.N((xs3) w0.b)) {
            DictationAsr.O0((xs3) w0.b, false, new ys3() { // from class: qs3
                @Override // ys3
                public final void a(boolean z2) {
                    s63 s63Var = s63.this;
                    xs3[] xs3VarArr = DictationAsr.a;
                    if (z2) {
                        new Thread(new ms3(s63Var, (byte) 0), "DictationAsr").start();
                    }
                }
            });
        }
        new Thread(new jn7((Object) str, (Object) zArr, (Object) h5eVar, (Object) w0, (Object) y, (byte) 28), "DictationAsrFile").start();
        hashMap.put(valueOf, new ip1(zArr, (byte) 2));
    }

    public static void E(final hh7 hh7Var, boolean z, final of2 of2Var) {
        String str;
        if (hh7Var == null || hh7Var.k == null || !hh7Var.B4()) {
            return;
        }
        final int i = hh7Var.K1;
        final long elapsedRealtime = SystemClock.elapsedRealtime();
        TLRPC.InputPeer q1 = wp7.w1(i).q1(hh7Var.k.peer_id);
        final long m = cm3.m(q1);
        TLRPC.Message message = hh7Var.k;
        final int i2 = message.id;
        final byte b = 1;
        if (!z) {
            B(hh7Var);
            HashMap hashMap = R;
            if (hashMap != null) {
                hashMap.remove(Integer.valueOf(v(hh7Var)));
            }
            TLRPC.Message message2 = hh7Var.k;
            message2.voiceTranscriptionOpen = false;
            message2.voiceTranscriptionExpanded = true;
            ms7.b0(i).i2(m, i2, hh7Var.k);
            an.h3(new Runnable() { // from class: d5e
                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = b;
                    hh7 hh7Var2 = hh7Var;
                    int i3 = i;
                    switch (b2) {
                        case 0:
                            q28 f = q28.f(i3);
                            Boolean bool = Boolean.TRUE;
                            f.k(q28.C1, hh7Var2, null, null, bool, bool);
                            break;
                        default:
                            q28.f(i3).k(q28.C1, hh7Var2, null, null, Boolean.FALSE, null);
                            break;
                    }
                }
            });
            return;
        }
        message.voiceTranscriptionExpanded = true;
        if (message.voiceTranscription != null && message.voiceTranscriptionFinal && (!message.voiceTranscriptionLocal || F(hh7Var))) {
            u(hh7Var);
            hh7Var.k.voiceTranscriptionOpen = true;
            ms7.b0(i).i2(m, i2, hh7Var.k);
            an.h3(new Runnable() { // from class: d5e
                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = r3;
                    hh7 hh7Var2 = hh7Var;
                    int i3 = i;
                    switch (b2) {
                        case 0:
                            q28 f = q28.f(i3);
                            Boolean bool = Boolean.TRUE;
                            f.k(q28.C1, hh7Var2, null, null, bool, bool);
                            break;
                        default:
                            q28.f(i3).k(q28.C1, hh7Var2, null, null, Boolean.FALSE, null);
                            break;
                    }
                }
            });
            return;
        }
        if (F(hh7Var)) {
            s63 w0 = DictationAsr.w0(st3.g(hh7.E0(hh7Var.k)));
            if (w0 == null) {
                str = null;
            } else {
                if (!DictationAsr.m0((xs3) w0.b)) {
                    C(hh7Var, of2Var);
                    return;
                }
                str = w0.o();
            }
            s(hh7Var, str);
            return;
        }
        if (m(hh7Var)) {
            r(hh7Var);
            return;
        }
        if (z31.a) {
            lk4.b("sending Transcription request, msg_id=" + i2 + " dialog_id=" + m);
        }
        ms7.b0(i).i2(m, i2, hh7Var.k);
        sad sadVar = new sad();
        sadVar.peer = q1;
        sadVar.msg_id = i2;
        if (R == null) {
            R = new HashMap();
        }
        final Integer valueOf = Integer.valueOf(v(hh7Var));
        R.put(valueOf, hh7Var);
        T.remove(valueOf);
        ConnectionsManager.getInstance(i).sendRequest(sadVar, new RequestDelegate() { // from class: e5e
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                long j;
                boolean z2;
                String str2;
                boolean remove = j5e.T.remove(valueOf);
                int i3 = i2;
                if (remove) {
                    if (z31.a) {
                        lk4.b("Transcription reply for msg_id=" + i3 + " dropped: on-device now");
                        return;
                    }
                    return;
                }
                boolean z3 = tLObject instanceof TLRPC.TL_messages_transcribedAudio;
                byte b2 = 9;
                int i4 = i;
                of2 of2Var2 = of2Var;
                hh7 hh7Var2 = hh7Var;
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
                        wp7 w1 = wp7.w1(i4);
                        int i5 = tL_messages_transcribedAudio.trial_remains_num;
                        if (i5 != w1.O3) {
                            w1.O3 = i5;
                            w1.d4.edit().putInt("transcribeAudioTrialCurrentNumber", w1.O3).apply();
                        }
                        wp7 w12 = wp7.w1(i4);
                        int i6 = tL_messages_transcribedAudio.trial_remains_until_date;
                        if (i6 != w12.N3) {
                            w12.N3 = i6;
                            w12.d4.edit().putInt("transcribeAudioTrialCooldownUntil", w12.N3).apply();
                            an.h3(new dl7(w12, b2));
                        }
                        an.h3(new vvd(of2Var2, tL_messages_transcribedAudio, (byte) 8));
                    }
                    HashMap hashMap2 = j5e.Q;
                    if (hashMap2 == null) {
                        hashMap2 = new HashMap();
                        j5e.Q = hashMap2;
                    }
                    hashMap2.put(Long.valueOf(j2), hh7Var2);
                    hh7Var2.k.voiceTranscriptionId = j2;
                    j = j2;
                    z2 = z5;
                } else {
                    if (tL_error != null && (str2 = tL_error.text) != null && str2.startsWith("FLOOD_WAIT_")) {
                        wp7 w13 = wp7.w1(i4);
                        if (w13.O3 != 0) {
                            w13.O3 = 0;
                            w13.d4.edit().putInt("transcribeAudioTrialCurrentNumber", w13.O3).apply();
                        }
                        wp7 w14 = wp7.w1(i4);
                        int intValue = Utilities.z(tL_error.text).intValue() + ConnectionsManager.getInstance(i4).getCurrentTime();
                        if (intValue != w14.N3) {
                            w14.N3 = intValue;
                            w14.d4.edit().putInt("transcribeAudioTrialCooldownUntil", w14.N3).apply();
                            an.h3(new dl7(w14, b2));
                        }
                        an.h3(new ktd(hh7Var2, of2Var2, i4, (byte) 3));
                        return;
                    }
                    j = 0;
                    z2 = true;
                }
                String str5 = str3;
                long elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
                j5e.u(hh7Var2);
                TLRPC.Message message3 = hh7Var2.k;
                message3.voiceTranscriptionOpen = true;
                message3.voiceTranscriptionFinal = z2;
                message3.voiceTranscriptionLocal = false;
                message3.voiceTranscriptionWords = null;
                if (z31.a) {
                    lk4.b("Transcription request sent, received final=" + z2 + " id=" + j + " text=" + str5);
                }
                ms7 b0 = ms7.b0(i4);
                b0.a.b(new k10((Object) b0, i3, m, (Object) hh7Var2.k, (Object) str5, (byte) 6));
                if (z2) {
                    an.i3(new c5e(hh7Var2, j, str5, (byte) 1), Math.max(0L, 350 - elapsedRealtime2));
                }
            }
        }, aee.h(i).p() ? (byte) 0 : ConnectionsManager.USE_IPV4_ONLY);
    }

    public static boolean F(hh7 hh7Var) {
        if (hh7Var != null) {
            int i = hh7Var.K1;
            if ((hh7.d5(hh7Var.k) || hh7Var.s4()) && ((m(hh7Var) || DictationAsr.T(i)) && DictationAsr.U(i) && hh7Var.P0() * 16000.0d * 4.0d < 3.145728E8d)) {
                return true;
            }
        }
        return false;
    }

    public static void a(Path path, int i, int i2, int i3, int i4, float f, float f2) {
        float a = lzg.a(f, 0.0f, 1.0f);
        float a2 = lzg.a(f2, 0.0f, 1.0f) - a;
        if (a2 <= 0.0f) {
            return;
        }
        if (i4 == 1) {
            an.P.set(i - i3, i2, i, i2 + i3);
        } else if (i4 == 2) {
            an.P.set(i - i3, i2 - i3, i, i2);
        } else if (i4 == 3) {
            an.P.set(i, i2 - i3, i + i3, i2);
        } else if (i4 == 4) {
            an.P.set(i, i2, i + i3, i2 + i3);
        }
        path.addArc(an.P, (a * 90.0f) + ((i4 * 90) - 180), a2 * 90.0f);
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
        float a = lzg.a(f, 0.0f, 1.0f);
        if (lzg.a(f2, 0.0f, 1.0f) - a <= 0.0f) {
            return;
        }
        path.moveTo(an.Y1(a, i, i3), an.Y1(a, i2, i4));
        path.lineTo(an.Y1(r8, i, i3), an.Y1(r8, i2, i4));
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

    public static boolean e(hh7 hh7Var) {
        if (hh7Var == null) {
            return false;
        }
        int i = hh7Var.K1;
        if (hh7Var.k == null) {
            return false;
        }
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
        wp7 w1 = wp7.w1(i);
        if (l(hh7Var)) {
            return true;
        }
        if (w1.M3 <= 0 || hh7Var.P0() > w1.r4.f2.f()) {
            return false;
        }
        return w1.N3 == 0 || connectionsManager.getCurrentTime() > w1.N3 || w1.O3 > 0;
    }

    public static void f(hh7 hh7Var) {
        if (!k(hh7Var)) {
            if (n(hh7Var)) {
                E(hh7Var, false, null);
                return;
            }
            return;
        }
        int i = hh7Var.K1;
        Integer valueOf = Integer.valueOf(v(hh7Var));
        TLRPC.Message message = hh7Var.k;
        HashMap hashMap = R;
        if (hashMap != null && hashMap.remove(valueOf) != null) {
            T.add(valueOf);
        }
        HashMap hashMap2 = Q;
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
        ms7 b0 = ms7.b0(i);
        b0.a.b(new k10((Object) b0, hh7Var.i1(), hh7.E0(hh7Var.k), (Object) message, (Object) null, (byte) 6));
        if (z31.a) {
            lk4.b("server transcription of msg_id=" + hh7Var.i1() + " pending while on-device now: transcribing on the device");
        }
        s63 w0 = DictationAsr.w0(st3.g(hh7.E0(hh7Var.k)));
        int i2 = q28.C1;
        if (w0 == null || DictationAsr.m0((xs3) w0.b)) {
            q28.f(i).k(i2, hh7Var, null, null, Boolean.FALSE, null);
        } else {
            C(hh7Var, null);
            q28.f(i).k(i2, hh7Var);
        }
    }

    public static boolean h(hh7 hh7Var, long j, String str) {
        try {
            HashMap hashMap = Q;
            hh7 hh7Var2 = hh7Var == null ? (hashMap == null || !hashMap.containsKey(Long.valueOf(j))) ? null : (hh7) Q.remove(Long.valueOf(j)) : hh7Var;
            if (hh7Var2 != null && hh7Var2.k != null) {
                HashMap hashMap2 = R;
                if (hashMap2 != null) {
                    hashMap2.remove(Integer.valueOf(v(hh7Var2)));
                }
                TLRPC.Message message = hh7Var2.k;
                message.voiceTranscriptionFinal = true;
                message.voiceTranscriptionLocal = false;
                message.voiceTranscriptionWords = null;
                ms7 b0 = ms7.b0(hh7Var2.K1);
                b0.a.b(new k10((Object) b0, hh7Var2.i1(), hh7.E0(hh7Var2.k), (Object) hh7Var2.k, (Object) str, (byte) 6));
                an.h3(new c5e(hh7Var2, j, str, (byte) 0));
                return true;
            }
        } catch (Exception unused) {
        }
        return false;
    }

    public static int i(int i) {
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
        wp7 w1 = wp7.w1(i);
        if (w1.M3 <= 0) {
            return 0;
        }
        return (w1.N3 == 0 || connectionsManager.getCurrentTime() > w1.N3) ? w1.M3 : w1.O3;
    }

    public static boolean k(hh7 hh7Var) {
        if (hh7Var != null && hh7Var.k != null && F(hh7Var) && !m(hh7Var)) {
            TLRPC.Message message = hh7Var.k;
            if (!message.voiceTranscriptionLocal && !message.voiceTranscriptionFinal) {
                if (!U.containsKey(Integer.valueOf(v(hh7Var)))) {
                    return message.voiceTranscriptionOpen || o(hh7Var);
                }
            }
        }
        return false;
    }

    public static boolean l(hh7 hh7Var) {
        if (hh7Var == null || hh7Var.k == null) {
            return false;
        }
        wp7 w1 = wp7.w1(hh7Var.K1);
        TLRPC.Chat O0 = w1.O0(Long.valueOf(hh7Var.y0()));
        return xg2.n0(O0) && O0.level >= w1.r4.p2.f();
    }

    public static boolean m(hh7 hh7Var) {
        return hh7Var != null && cm3.B(hh7.E0(hh7Var.k));
    }

    public static boolean n(hh7 hh7Var) {
        TLRPC.Message message;
        if (hh7Var != null && (message = hh7Var.k) != null && ((hh7.d5(message) || hh7Var.s4()) && hh7Var.B4())) {
            TLRPC.Message message2 = hh7Var.k;
            if (message2.voiceTranscriptionOpen && message2.voiceTranscriptionFinal && message2.voiceTranscription != null && message2.voiceTranscriptionLocal && !F(hh7Var) && ((aee.h(hh7Var.K1).p() || e(hh7Var)) && !o(hh7Var))) {
                return true;
            }
        }
        return k(hh7Var);
    }

    public static boolean o(hh7 hh7Var) {
        TLRPC.Message message;
        HashMap hashMap = R;
        if (hashMap != null && (hashMap.containsValue(hh7Var) || R.containsKey(Integer.valueOf(v(hh7Var))))) {
            return true;
        }
        HashMap hashMap2 = Q;
        return (hashMap2 == null || hh7Var == null || (message = hh7Var.k) == null || !hashMap2.containsKey(Long.valueOf(message.voiceTranscriptionId))) ? false : true;
    }

    public static boolean p(hh7 hh7Var) {
        if (!hh7Var.s4()) {
            return true;
        }
        ArrayList arrayList = S;
        return arrayList != null && arrayList.contains(Integer.valueOf(v(hh7Var)));
    }

    public static void q(Integer num) {
        ef1 ef1Var;
        HashMap hashMap = W;
        hashMap.remove(num);
        if (!hashMap.isEmpty() || (ef1Var = X) == null) {
            return;
        }
        ef1Var.e();
        X = null;
    }

    public static void r(hh7 hh7Var) {
        q(Integer.valueOf(v(hh7Var)));
        U.remove(Integer.valueOf(v(hh7Var)));
        V.remove(Integer.valueOf(v(hh7Var)));
        HashMap hashMap = R;
        if (hashMap != null) {
            hashMap.remove(Integer.valueOf(v(hh7Var)));
        }
        if (z31.a) {
            lk4.b("local transcription of msg_id=" + hh7Var.i1() + " failed");
        }
        q28.f(hh7Var.K1).k(q28.C1, hh7Var);
    }

    public static void s(hh7 hh7Var, String str) {
        r(hh7Var);
        if (z31.a) {
            lk4.b("local transcription of msg_id=" + hh7Var.i1() + ": no model and no auto-download, opening speech settings (lang=" + str + ")");
        }
        e T2 = LaunchActivity.T();
        if (T2 != null) {
            T2.presentFragment(new a7b(str));
        }
    }

    public static void u(hh7 hh7Var) {
        if (hh7Var == null || p(hh7Var)) {
            return;
        }
        ArrayList arrayList = S;
        if (arrayList == null) {
            arrayList = new ArrayList(1);
            S = arrayList;
        }
        arrayList.add(Integer.valueOf(v(hh7Var)));
    }

    public static int v(hh7 hh7Var) {
        if (hh7Var == null) {
            return 0;
        }
        return Objects.hash(Integer.valueOf(hh7Var.K1), Long.valueOf(hh7.E0(hh7Var.k)), Integer.valueOf(hh7Var.i1()));
    }

    public static void z(hh7 hh7Var, boolean z) {
        TLRPC.Message message = hh7Var.k;
        if (message != null) {
            message.voiceTranscriptionForce = true;
            ms7.b0(hh7Var.K1).i2(hh7.E0(hh7Var.k), hh7Var.i1(), hh7Var.k);
            if (z) {
                an.h3(new qv1(hh7Var, (byte) 4));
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
        this.v.set(rect.left - an.M(8.0f), rect.top - an.M(8.0f), an.M(8.0f) + rect.right, an.M(8.0f) + rect.bottom);
        Path path = this.D;
        if (path == null) {
            this.D = new Path();
        } else {
            path.rewind();
        }
        RectF rectF = an.P;
        rectF.set(rect);
        Path path2 = this.D;
        float f3 = this.F;
        path2.addRoundRect(rectF, f3, f3, Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.D);
        float f4 = this.e * f;
        float f5 = 1.0f;
        if (f4 > 0.0f) {
            vf2 vf2Var = ((bf2) this).Y.a;
            vf2Var.Q3();
            Paint e2 = vf2Var.W5.d6() ? vf2Var.e2(1.0f, 1) : vf2Var.h2("paintChatTimeBackground");
            int alpha = e2.getAlpha();
            e2.setAlpha((int) (alpha * f4));
            canvas.drawRect(rect, e2);
            e2.setAlpha(alpha);
        }
        Paint paint = this.f;
        if (paint != null) {
            int alpha2 = paint.getAlpha();
            this.f.setAlpha((int) (alpha2 * f));
            canvas.drawRect(rect, this.f);
            this.f.setAlpha(alpha2);
        }
        f3a f3aVar = this.q;
        if (f3aVar != null) {
            f3aVar.setBounds(rect);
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
                eg4 eg4Var = this.C;
                fArr[1] = (eg4Var.getInterpolation((j - i2) / 667.0f) * 250.0f) + f8;
                float[] fArr3 = this.O;
                fArr3[z3 ? 1 : 0] = (eg4Var.getInterpolation((j - (i2 + 667)) / 667.0f) * 250.0f) + fArr3[z3 ? 1 : 0];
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
            this.g.setStrokeWidth(an.M(1.5f));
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
        canvas.translate(an.M(-13.0f) + rect.centerX(), an.M(-13.0f) + rect.centerY());
        canvas.saveLayerAlpha(0.0f, 0.0f, an.M(26.0f), an.M(26.0f), q28.d4, 31);
        if (this.y) {
            qi9 qi9Var = this.n;
            qi9Var.setAlpha((int) (this.m * f));
            qi9Var.draw(canvas);
        } else {
            qi9 qi9Var2 = this.p;
            qi9Var2.setAlpha((int) (this.o * f));
            qi9Var2.draw(canvas);
        }
        float e = this.j.e((!this.i || this.y || this.k) ? z : true);
        if (e > 0.0f) {
            canvas.save();
            canvas.translate(an.M(18.0f), an.M(12.0f));
            if (this.J == null) {
                Paint paint2 = new Paint(1);
                this.J = paint2;
                paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
            }
            RectF rectF2 = an.P;
            rectF2.set(0.0f, -an.M(0.4f), an.M(6.666f), an.M(8.733f));
            canvas.scale(e, e, rectF2.centerX(), rectF2.centerY());
            canvas.drawRoundRect(rectF2, an.M(2.0f), an.M(2.0f), this.J);
            Paint paint3 = this.K;
            if (paint3 == null) {
                paint3 = new Paint(1);
                this.K = paint3;
            }
            paint3.setColor(this.c);
            int i19 = (int) (e * 255.0f);
            this.K.setAlpha(i19);
            rectF2.set(0.0f, an.M(3.33f), an.M(6.666f), an.M(8.33f));
            canvas.drawRoundRect(rectF2, an.M(1.33f), an.M(1.33f), this.K);
            if (this.N == null || Math.abs(this.M - an.p) > 0.1f) {
                this.M = an.p;
                Path path8 = new Path();
                this.N = path8;
                path8.moveTo(an.M(1.66f), an.M(3.33f));
                this.N.lineTo(an.M(1.66f), an.M(2.0f));
                rectF2.set(an.M(1.66f), an.M(0.33f), an.M(4.99f), an.M(3.6599998f));
                this.N.arcTo(rectF2, -180.0f, 180.0f, z);
                this.N.lineTo(an.M(5.0f), an.M(3.33f));
            }
            if (this.L == null) {
                Paint paint4 = new Paint(1);
                this.L = paint4;
                paint4.setStyle(Paint.Style.STROKE);
            }
            this.L.setStrokeWidth(an.M(f2));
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
        TLRPC.Message message;
        vf2 vf2Var = this.r;
        if (vf2Var != null) {
            this.w = false;
            hh7 messageObject = vf2Var.getMessageObject();
            if (this.z && messageObject != null && (message = messageObject.k) != null && message.voiceTranscriptionExpanded && messageObject.R2 && messageObject.C()) {
                f3a f3aVar = this.q;
                if (f3aVar != null) {
                    f3aVar.setState(StateSet.NOTHING);
                    vf2Var.invalidate();
                }
                this.A = false;
                int i = messageObject.K1;
                messageObject.k.voiceTranscriptionExpanded = false;
                ms7.b0(i).i2(hh7.E0(messageObject.k), messageObject.i1(), messageObject.k);
                q28 f = q28.f(i);
                Boolean bool = Boolean.TRUE;
                f.k(q28.C1, messageObject, null, null, bool, bool);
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
                if ((z4 || e(vf2Var.getMessageObject()) || F(vf2Var.getMessageObject())) && vf2Var.getMessageObject().B4()) {
                    w(true, true);
                }
            }
            f3a f3aVar2 = this.q;
            if (f3aVar2 != null) {
                f3aVar2.setState(StateSet.NOTHING);
                vf2Var.invalidate();
            }
            this.A = false;
            if (z) {
                if (z4 || z2) {
                    if (!z2) {
                        this.w = true;
                    }
                    E(vf2Var.getMessageObject(), z3, vf2Var.getDelegate());
                } else if (e(vf2Var.getMessageObject()) || F(vf2Var.getMessageObject()) || !(vf2Var.getMessageObject() == null || vf2Var.getMessageObject().k == null || TextUtils.isEmpty(vf2Var.getMessageObject().k.voiceTranscription))) {
                    E(vf2Var.getMessageObject(), z3, vf2Var.getDelegate());
                } else if (vf2Var.getDelegate() != null) {
                    if (wp7.w1(vf2Var.g6).M3 > 0) {
                        vf2Var.getDelegate().Y(3);
                    } else {
                        vf2Var.getDelegate().Y(0);
                    }
                }
            }
        }
    }

    public final void w(boolean z, boolean z2) {
        this.k = z;
        zfa zfaVar = this.s;
        if (!zfaVar.z && z && zfaVar.B.c <= 0.0f) {
            zfaVar.A = SystemClock.elapsedRealtime();
        }
        zfaVar.z = z;
        vf2 vf2Var = zfaVar.n;
        if (vf2Var != null) {
            vf2Var.invalidate();
        }
        go goVar = this.l;
        if (!z2) {
            goVar.g(this.k, true);
        } else if (goVar.c <= 0.0f) {
            this.t = SystemClock.elapsedRealtime();
        }
        vf2 vf2Var2 = this.r;
        if (vf2Var2 != null) {
            vf2Var2.invalidate();
        }
    }

    public final void x(boolean z, boolean z2) {
        vf2 vf2Var;
        if (this.i != z && (vf2Var = this.r) != null) {
            vf2Var.invalidate();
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
            ((bf2) this).Y.a.W2 = true;
        }
        this.z = z;
        qi9 qi9Var = this.p;
        qi9 qi9Var2 = this.n;
        if (!z2) {
            this.y = z;
            qi9Var2.stop();
            qi9Var.stop();
            qi9Var2.I(0);
            qi9Var.I(0);
        } else if (z) {
            if (!z3) {
                this.y = false;
                qi9Var2.I(0);
                qi9Var.I(0);
                qi9Var.start();
            }
        } else if (z3) {
            this.y = true;
            qi9Var.I(0);
            qi9Var2.I(0);
            qi9Var2.start();
        }
        vf2 vf2Var = this.r;
        if (vf2Var != null) {
            vf2Var.invalidate();
        }
    }
}
