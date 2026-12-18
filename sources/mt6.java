// default package

import android.content.Context;
import android.view.Surface;
import android.view.View;
import com.google.android.gms.tasks.CancellationToken;
import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.p;
import org.webrtc.AudioSource;
import org.webrtc.AudioTrack;
import org.webrtc.IceCandidate;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.PeerConnection;
import org.webrtc.PeerConnectionFactory;
import org.webrtc.RtpSender;
import org.webrtc.RtpTransceiver;
import org.webrtc.SdpObserver;
import org.webrtc.StatsObserver;
import org.webrtc.VideoSource;
import org.webrtc.VideoTrack;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class mt6 implements wd, OnCompleteListener, z9c, py, kx2, mb7, qo7, qm9, aj3, f23, NativeLifecycleLock.NativeCallable, NativeLifecycleLock.NativePointerCallable, NativeLifecycleLock.NativeRunnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ mt6(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // qm9
    public final boolean J(View view) {
        return false;
    }

    @Override // kx2
    public final void accept(Object obj) {
        byte b = this.a;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 4:
                pb7 pb7Var = (pb7) obj3;
                wkc wkcVar = (wkc) obj2;
                cw8 cw8Var = (cw8) obj;
                yz5 yz5Var = wkcVar.H;
                if (!yz5Var.isEmpty()) {
                    vkc c = wkcVar.a().c();
                    xsc it = yz5Var.values().iterator();
                    while (it.hasNext()) {
                        tkc tkcVar = (tkc) it.next();
                        nkc nkcVar = (nkc) pb7Var.d.n.get(tkcVar.a.b);
                        if (nkcVar == null || tkcVar.a.a != nkcVar.a) {
                            c.a(tkcVar);
                        } else {
                            c.a(new tkc(nkcVar, tkcVar.b));
                        }
                    }
                    wkcVar = c.b();
                }
                cw8Var.M(wkcVar);
                break;
            case 5:
                pb7 pb7Var2 = (pb7) obj3;
                Surface surface = (Surface) obj2;
                cw8 cw8Var2 = (cw8) obj;
                ((w97) pb7Var2.a.get()).getClass();
                if (surface != null) {
                    nb7 nb7Var = new nb7(surface);
                    pb7Var2.n = nb7Var;
                    cw8Var2.Q(nb7Var);
                    break;
                } else {
                    cw8Var2.Q(null);
                    pb7Var2.n = null;
                    break;
                }
            case 6:
            case 7:
            default:
                lq lqVar = (lq) obj3;
                ((wb7) obj).i(lqVar.b, (sb7) lqVar.c, (k57) obj2);
                break;
            case 8:
                v87 v87Var = (v87) obj2;
                w97 w97Var = (w97) ((pb7) obj3).a.get();
                if (w97Var != null && !w97Var.i()) {
                    jz5 c2 = l9f.c(Boolean.TRUE);
                    s97 s97Var = new s97(w97Var, v87Var, false);
                    c2.b(new a15((Object) c2, (Object) s97Var, (byte) 0), new zh2(w97Var, (byte) 2));
                    break;
                }
                break;
        }
    }

    @Override // py
    public final uj6 apply(Object obj) {
        t87 t87Var = (t87) obj;
        ((w97) this.b).s((v87) this.c, t87Var);
        return l9f.c(t87Var);
    }

    @Override // qo7
    public final boolean b(TLRPC.TL_error tL_error) {
        lx2 lx2Var = (lx2) this.b;
        TLRPC.User user = (TLRPC.User) this.c;
        if (lx2Var != null) {
            lx2Var.accept(user);
        }
        return tL_error == null || !"USER_PRIVACY_RESTRICTED".equals(tL_error.text);
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerCallable
    public final Object call(long j) {
        Boolean lambda$getStats$31;
        RtpSender lambda$addTrack$24;
        RtpTransceiver lambda$addTransceiver$28;
        AudioTrack lambda$createAudioTrack$7;
        VideoTrack lambda$createVideoTrack$4;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 21:
                lambda$getStats$31 = ((PeerConnection) obj2).lambda$getStats$31((StatsObserver) obj, j);
                return lambda$getStats$31;
            case 23:
                lambda$addTrack$24 = ((PeerConnection) obj2).lambda$addTrack$24((List) obj, j);
                return lambda$addTrack$24;
            case 26:
                lambda$addTransceiver$28 = ((PeerConnection) obj2).lambda$addTransceiver$28((RtpTransceiver.RtpTransceiverInit) obj, j);
                return lambda$addTransceiver$28;
            case 28:
                lambda$createAudioTrack$7 = PeerConnectionFactory.lambda$createAudioTrack$7((AudioSource) obj2, (String) obj, j);
                return lambda$createAudioTrack$7;
            default:
                lambda$createVideoTrack$4 = PeerConnectionFactory.lambda$createVideoTrack$4((VideoSource) obj2, (String) obj, j);
                return lambda$createVideoTrack$4;
        }
    }

    @Override // qm9
    public final void f(float f, float f2, int i, View view) {
        ((NotificationsCustomSettingsActivity) this.b).r0((Context) this.c, view, i, f, f2);
    }

    @Override // aj3
    public final void g(vc9 vc9Var) {
        aj3 aj3Var = (aj3) this.b;
        aj3 aj3Var2 = (aj3) this.c;
        aj3Var.g(vc9Var);
        aj3Var2.g(vc9Var);
    }

    @Override // mb7
    public final Object i(w97 w97Var, v87 v87Var, int i) {
        byte b = this.a;
        Object obj = this.c;
        mb7 mb7Var = (mb7) this.b;
        switch (b) {
            case 6:
                return w97Var.i() ? l9f.c(new lra(-100)) : ovc.m0((uj6) mb7Var.i(w97Var, v87Var, i), new by2((Object) w97Var, (Object) v87Var, obj, (byte) 16));
            default:
                return w97Var.i() ? l9f.c(new lra(-100)) : ovc.m0((uj6) mb7Var.i(w97Var, v87Var, i), new by2((Object) w97Var, (Object) v87Var, obj, (byte) 17));
        }
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        tt6 tt6Var = (tt6) this.b;
        CancellationTokenSource cancellationTokenSource = (CancellationTokenSource) this.c;
        ee eeVar = tt6Var.f0;
        if (eeVar != null) {
            eeVar.dismiss();
            tt6Var.f0 = null;
        }
        if (tt6Var.e0 == cancellationTokenSource) {
            tt6Var.e0 = null;
        }
    }

    @Override // wd
    public final void p(ee eeVar, int i) {
        int i2;
        byte b = this.a;
        byte b2 = 2;
        byte b3 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                tt6 tt6Var = (tt6) obj2;
                ((boolean[]) obj)[0] = true;
                if (tt6Var.o()) {
                    tc tcVar = new tc(b3);
                    CancellationTokenSource cancellationTokenSource = new CancellationTokenSource();
                    tt6Var.e0 = cancellationTokenSource;
                    Context context = tt6Var.getContext();
                    i2 = ((e) tt6Var.k0).currentAccount;
                    CancellationToken token = cancellationTokenSource.getToken();
                    ps6 ps6Var = new ps6((Object) tt6Var, (Object) cancellationTokenSource, (byte) 6);
                    TaskCompletionSource taskCompletionSource = new TaskCompletionSource(token);
                    context.getClass();
                    f63 f63Var = new f63(context, (byte) 0);
                    Runnable[] runnableArr = new Runnable[1];
                    token.onCanceledRequested(new b04((Object) runnableArr, (byte) 21));
                    TLRPC.TL_auth_initFirebasePnvLogin tL_auth_initFirebasePnvLogin = new TLRPC.TL_auth_initFirebasePnvLogin();
                    tL_auth_initFirebasePnvLogin.api_id = g31.d;
                    tL_auth_initFirebasePnvLogin.api_hash = g31.e;
                    ArrayList<Long> arrayList = new ArrayList<>();
                    for (int i3 = 0; i3 < 4; i3++) {
                        ztc h = ztc.h(i3);
                        if (h.o()) {
                            arrayList.add(Long.valueOf(h.e()));
                        }
                    }
                    tL_auth_initFirebasePnvLogin.except_ids = arrayList;
                    runnableArr[0] = new vw2(i2, ConnectionsManager.getInstance(i2).sendRequestTyped(tL_auth_initFirebasePnvLogin, new tc(b3), new sq4(token, taskCompletionSource, runnableArr, f63Var, context, ps6Var, i2), 8), b2);
                    if (token.isCancellationRequested()) {
                        runnableArr[0].run();
                    }
                    taskCompletionSource.getTask().addOnCompleteListener(tcVar, new mt6(tt6Var, cancellationTokenSource, (byte) 1)).addOnSuccessListener(tcVar, new pt6(tt6Var)).addOnFailureListener(tcVar, new pt6(tt6Var));
                    break;
                }
                break;
            case 10:
                ((boolean[]) obj)[0] = true;
                ((pd7) obj2).Q();
                break;
            case 13:
                ((a88) obj2).a((TL_stars.TL_starGiftUnique) obj);
                break;
            case 15:
                lg8 lg8Var = (lg8) obj2;
                boolean[] zArr = (boolean[]) obj;
                if (!lg8Var.z0) {
                    lg8Var.w1.clear();
                }
                lg8Var.x1.clear();
                qf8 qf8Var = lg8Var.F1;
                qf8Var.d.k1(lg8Var.I, lg8Var.J, lg8Var.K, zArr[0], null, null, qf8Var.b);
                lg8Var.finishFragment();
                break;
            case 16:
                int[] iArr = ((lg8) obj2).y;
                iArr[2] = 0;
                iArr[1] = 0;
                iArr[0] = 0;
                ((EditTextBoldCursor) obj).setText(on6.M0(2131747100, null));
                break;
            case 18:
                ((lg8) obj2).C1((TLRPC.TL_auth_passwordRecovery) obj);
                break;
            default:
                p pVar = (p) obj2;
                pVar.f0 = true;
                pVar.e0.email_unconfirmed_pattern = (String) obj;
                pVar.X0();
                break;
        }
    }

    @Override // f23
    public final void q0(c23 c23Var) {
        lg8 lg8Var = (lg8) this.b;
        int intValue = ((Integer) ((View) this.c).getTag()).intValue();
        EditTextBoldCursor editTextBoldCursor = lg8Var.c0[intValue];
        String str = c23Var.d;
        if (intValue == 5) {
            lg8Var.s = str;
        } else {
            lg8Var.w = str;
        }
        editTextBoldCursor.setText(c23Var.a);
    }

    @Override // z9c
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 2:
                gz6 gz6Var = (gz6) obj2;
                gz6Var.W.set(gz6Var.A((bb4) obj, gz6Var.Q, 0));
                break;
            default:
                ((PeerConnection) obj2).lambda$setLocalDescription$6((SdpObserver) obj);
                break;
        }
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeCallable
    public final Object call() {
        Boolean lambda$removeTrack$27;
        Boolean lambda$setConfiguration$12;
        Boolean lambda$removeIceCandidates$15;
        Boolean lambda$addIceCandidate$13;
        byte b = this.a;
        Object obj = this.c;
        PeerConnection peerConnection = (PeerConnection) this.b;
        switch (b) {
            case 20:
                lambda$removeTrack$27 = peerConnection.lambda$removeTrack$27((RtpSender) obj);
                return lambda$removeTrack$27;
            case 21:
            case 23:
            default:
                lambda$addIceCandidate$13 = peerConnection.lambda$addIceCandidate$13((IceCandidate) obj);
                return lambda$addIceCandidate$13;
            case 22:
                lambda$setConfiguration$12 = peerConnection.lambda$setConfiguration$12((PeerConnection.RTCConfiguration) obj);
                return lambda$setConfiguration$12;
            case 24:
                lambda$removeIceCandidates$15 = peerConnection.lambda$removeIceCandidates$15((IceCandidate[]) obj);
                return lambda$removeIceCandidates$15;
        }
    }

    @Override // qm9
    public final void y(View view, float f, float f2) {
    }
}
