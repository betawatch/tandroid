// default package

import android.app.Activity;
import android.content.Context;
import android.view.Surface;
import android.view.View;
import com.google.android.gms.tasks.CancellationToken;
import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.p;
import org.webrtc.IceCandidate;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.PeerConnection;
import org.webrtc.RtpSender;
import org.webrtc.RtpTransceiver;
import org.webrtc.SdpObserver;
import org.webrtc.StatsObserver;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rt6 implements ve, OnCompleteListener, vtd, nz, ey2, dc7, ip7, en9, vj3, y23, NativeLifecycleLock.NativeCallable, NativeLifecycleLock.NativePointerCallable, NativeLifecycleLock.NativeRunnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ rt6(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // y23
    public final void D0(v23 v23Var) {
        rg8 rg8Var = (rg8) this.b;
        int intValue = ((Integer) ((View) this.c).getTag()).intValue();
        EditTextBoldCursor editTextBoldCursor = rg8Var.c0[intValue];
        String str = v23Var.d;
        if (intValue == 5) {
            rg8Var.s = str;
        } else {
            rg8Var.w = str;
        }
        editTextBoldCursor.setText(v23Var.a);
    }

    @Override // ey2
    public final void accept(Object obj) {
        byte b = this.a;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 6:
                gc7 gc7Var = (gc7) obj3;
                r4e r4eVar = (r4e) obj2;
                kw8 kw8Var = (kw8) obj;
                v06 v06Var = r4eVar.H;
                if (!v06Var.isEmpty()) {
                    q4e c = r4eVar.a().c();
                    xce it = v06Var.values().iterator();
                    while (it.hasNext()) {
                        o4e o4eVar = (o4e) it.next();
                        i4e i4eVar = (i4e) gc7Var.d.n.get(o4eVar.a.b);
                        if (i4eVar == null || o4eVar.a.a != i4eVar.a) {
                            c.a(o4eVar);
                        } else {
                            c.a(new o4e(i4eVar, o4eVar.b));
                        }
                    }
                    r4eVar = c.b();
                }
                kw8Var.M(r4eVar);
                break;
            case 7:
                gc7 gc7Var2 = (gc7) obj3;
                Surface surface = (Surface) obj2;
                kw8 kw8Var2 = (kw8) obj;
                ((ma7) gc7Var2.a.get()).getClass();
                if (surface != null) {
                    ec7 ec7Var = new ec7(surface);
                    gc7Var2.n = ec7Var;
                    kw8Var2.Q(ec7Var);
                    break;
                } else {
                    kw8Var2.Q(null);
                    gc7Var2.n = null;
                    break;
                }
            case 8:
            case 9:
            default:
                jr jrVar = (jr) obj3;
                ((nc7) obj).i(jrVar.b, (jc7) jrVar.c, (b67) obj2);
                break;
            case 10:
                l97 l97Var = (l97) obj2;
                ma7 ma7Var = (ma7) ((gc7) obj3).a.get();
                if (ma7Var != null && !ma7Var.i()) {
                    g06 c2 = wtg.c(Boolean.TRUE);
                    ia7 ia7Var = new ia7(ma7Var, l97Var, false);
                    c2.b(new y15((Object) c2, (Object) ia7Var, (byte) 0), new ti2(ma7Var, (byte) 2));
                    break;
                }
                break;
        }
    }

    @Override // nz
    public final vk6 apply(Object obj) {
        j97 j97Var = (j97) obj;
        ((ma7) this.b).s((l97) this.c, j97Var);
        return wtg.c(j97Var);
    }

    @Override // ip7
    public final boolean b(TLRPC.TL_error tL_error) {
        fy2 fy2Var = (fy2) this.b;
        TLRPC.User user = (TLRPC.User) this.c;
        if (fy2Var != null) {
            fy2Var.accept(user);
        }
        return tL_error == null || !"USER_PRIVACY_RESTRICTED".equals(tL_error.text);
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
            case 22:
                lambda$removeTrack$27 = peerConnection.lambda$removeTrack$27((RtpSender) obj);
                return lambda$removeTrack$27;
            case 23:
            case 25:
            default:
                lambda$addIceCandidate$13 = peerConnection.lambda$addIceCandidate$13((IceCandidate) obj);
                return lambda$addIceCandidate$13;
            case 24:
                lambda$setConfiguration$12 = peerConnection.lambda$setConfiguration$12((PeerConnection.RTCConfiguration) obj);
                return lambda$setConfiguration$12;
            case 26:
                lambda$removeIceCandidates$15 = peerConnection.lambda$removeIceCandidates$15((IceCandidate[]) obj);
                return lambda$removeIceCandidates$15;
        }
    }

    @Override // en9
    public final void d(float f, float f2, int i, View view) {
        ((NotificationsCustomSettingsActivity) this.b).s0((Context) this.c, view, i, f, f2);
    }

    @Override // vj3
    public final void g(kd9 kd9Var) {
        vj3 vj3Var = (vj3) this.b;
        vj3 vj3Var2 = (vj3) this.c;
        vj3Var.g(kd9Var);
        vj3Var2.g(kd9Var);
    }

    @Override // dc7
    public final Object m(ma7 ma7Var, l97 l97Var, int i) {
        byte b = this.a;
        Object obj = this.c;
        dc7 dc7Var = (dc7) this.b;
        switch (b) {
            case 8:
                return ma7Var.i() ? wtg.c(new vra(-100)) : ufe.m0((vk6) dc7Var.m(ma7Var, l97Var, i), new vy2((Object) ma7Var, (Object) l97Var, obj, (byte) 16));
            default:
                return ma7Var.i() ? wtg.c(new vra(-100)) : ufe.m0((vk6) dc7Var.m(ma7Var, l97Var, i), new vy2((Object) ma7Var, (Object) l97Var, obj, (byte) 17));
        }
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        int i2;
        byte b = this.a;
        byte b2 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((au6) obj2).u((Context) obj);
                break;
            case 1:
                uu6 uu6Var = (uu6) obj2;
                ((boolean[]) obj)[0] = true;
                if (uu6Var.o()) {
                    oc ocVar = new oc(b2);
                    CancellationTokenSource cancellationTokenSource = new CancellationTokenSource();
                    uu6Var.g0 = cancellationTokenSource;
                    Context context = uu6Var.getContext();
                    i2 = ((e) uu6Var.m0).currentAccount;
                    CancellationToken token = cancellationTokenSource.getToken();
                    bt6 bt6Var = new bt6((Object) uu6Var, (Object) cancellationTokenSource, (byte) 8);
                    TaskCompletionSource taskCompletionSource = new TaskCompletionSource(token);
                    context.getClass();
                    om0 om0Var = new om0(context, (byte) 1);
                    Runnable[] runnableArr = new Runnable[1];
                    token.onCanceledRequested(new tx3((Object) runnableArr, (byte) 24));
                    fvc fvcVar = new fvc();
                    fvcVar.api_id = z31.d;
                    fvcVar.api_hash = z31.e;
                    ArrayList<Long> arrayList = new ArrayList<>();
                    for (int i3 = 0; i3 < 4; i3++) {
                        aee h = aee.h(i3);
                        if (h.o()) {
                            arrayList.add(Long.valueOf(h.e()));
                        }
                    }
                    fvcVar.except_ids = arrayList;
                    byte b3 = 2;
                    runnableArr[0] = new ux2(i2, ConnectionsManager.getInstance(i2).sendRequestTyped(fvcVar, new oc(b2), new pr4(token, taskCompletionSource, runnableArr, om0Var, context, bt6Var, i2), 8), b3);
                    if (token.isCancellationRequested()) {
                        runnableArr[0].run();
                    }
                    taskCompletionSource.getTask().addOnCompleteListener(ocVar, new rt6(uu6Var, cancellationTokenSource, b3)).addOnSuccessListener(ocVar, new qu6(uu6Var)).addOnFailureListener(ocVar, new qu6(uu6Var));
                    break;
                }
                break;
            case 3:
                Activity activity = (Activity) obj;
                ((uu6) obj2).b0 = activity.shouldShowRequestPermissionRationale(i3b.c());
                activity.requestPermissions((String[]) new LinkedHashSet(Arrays.asList("android.permission.READ_PHONE_STATE", i3b.c())).toArray(new String[0]), 241);
                break;
            case 12:
                ((boolean[]) obj)[0] = true;
                ((ge7) obj2).Q();
                break;
            case 15:
                ((o88) obj2).a((TL_stars.TL_starGiftUnique) obj);
                break;
            case 17:
                rg8 rg8Var = (rg8) obj2;
                boolean[] zArr = (boolean[]) obj;
                if (!rg8Var.z0) {
                    rg8Var.w1.clear();
                }
                rg8Var.x1.clear();
                yf8 yf8Var = rg8Var.F1;
                yf8Var.d.k1(rg8Var.I, rg8Var.J, rg8Var.K, zArr[0], null, null, yf8Var.b);
                rg8Var.finishFragment();
                break;
            case 18:
                int[] iArr = ((rg8) obj2).y;
                iArr[2] = 0;
                iArr[1] = 0;
                iArr[0] = 0;
                ((EditTextBoldCursor) obj).setText(oo6.M0(2131747059, null));
                break;
            case 20:
                ((rg8) obj2).C1((chc) obj);
                break;
            default:
                p pVar = (p) obj2;
                pVar.f0 = true;
                pVar.e0.email_unconfirmed_pattern = (String) obj;
                pVar.X0();
                break;
        }
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        uu6 uu6Var = (uu6) this.b;
        CancellationTokenSource cancellationTokenSource = (CancellationTokenSource) this.c;
        df dfVar = uu6Var.h0;
        if (dfVar != null) {
            dfVar.dismiss();
            uu6Var.h0 = null;
        }
        if (uu6Var.g0 == cancellationTokenSource) {
            uu6Var.g0 = null;
        }
    }

    @Override // vtd
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 4:
                vz6 vz6Var = (vz6) obj2;
                vz6Var.W.set(vz6Var.A((si4) obj, vz6Var.Q, 0));
                break;
            default:
                ((PeerConnection) obj2).lambda$setLocalDescription$6((SdpObserver) obj);
                break;
        }
    }

    @Override // en9
    public final boolean u(View view) {
        return false;
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerCallable
    public final Object call(long j) {
        Boolean lambda$getStats$31;
        RtpSender lambda$addTrack$24;
        RtpTransceiver lambda$addTransceiver$28;
        byte b = this.a;
        Object obj = this.c;
        PeerConnection peerConnection = (PeerConnection) this.b;
        switch (b) {
            case 23:
                lambda$getStats$31 = peerConnection.lambda$getStats$31((StatsObserver) obj, j);
                return lambda$getStats$31;
            case 24:
            default:
                lambda$addTransceiver$28 = peerConnection.lambda$addTransceiver$28((RtpTransceiver.RtpTransceiverInit) obj, j);
                return lambda$addTransceiver$28;
            case 25:
                lambda$addTrack$24 = peerConnection.lambda$addTrack$24((List) obj, j);
                return lambda$addTrack$24;
        }
    }

    @Override // en9
    public final void q(View view, float f, float f2) {
    }
}
