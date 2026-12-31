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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.m;
import org.webrtc.IceCandidate;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.PeerConnection;
import org.webrtc.RtpSender;
import org.webrtc.RtpTransceiver;
import org.webrtc.SdpObserver;
import org.webrtc.StatsObserver;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class jk6 implements OnCompleteListener, te, eye, uy, zt2, f37, sf7, gb9, lf3, ry2, NativeLifecycleLock.NativeCallable, NativeLifecycleLock.NativePointerCallable, NativeLifecycleLock.NativeRunnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ jk6(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // zt2
    public final void accept(Object obj) {
        byte b = this.a;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 6:
                i37 i37Var = (i37) obj3;
                r8f r8fVar = (r8f) obj2;
                yl8 yl8Var = (yl8) obj;
                zr5 zr5Var = r8fVar.H;
                if (!zr5Var.isEmpty()) {
                    q8f c = r8fVar.a().c();
                    vgf it = zr5Var.values().iterator();
                    while (it.hasNext()) {
                        o8f o8fVar = (o8f) it.next();
                        i8f i8fVar = (i8f) i37Var.d.n.get(o8fVar.a.b);
                        if (i8fVar == null || o8fVar.a.a != i8fVar.a) {
                            c.a(o8fVar);
                        } else {
                            c.a(new o8f(i8fVar, o8fVar.b));
                        }
                    }
                    r8fVar = c.b();
                }
                yl8Var.M(r8fVar);
                break;
            case 7:
                i37 i37Var2 = (i37) obj3;
                Surface surface = (Surface) obj2;
                yl8 yl8Var2 = (yl8) obj;
                ((n17) i37Var2.a.get()).getClass();
                if (surface != null) {
                    g37 g37Var = new g37(surface);
                    i37Var2.n = g37Var;
                    yl8Var2.Q(g37Var);
                    break;
                } else {
                    yl8Var2.Q(null);
                    i37Var2.n = null;
                    break;
                }
            case 8:
            case 9:
            default:
                yq yqVar = (yq) obj3;
                ((o37) obj).b(yqVar.b, (k37) yqVar.c, (ax6) obj2);
                break;
            case 10:
                l07 l07Var = (l07) obj2;
                n17 n17Var = (n17) ((i37) obj3).a.get();
                if (n17Var != null && !n17Var.i()) {
                    lr5 c2 = hyh.c(Boolean.TRUE);
                    j17 j17Var = new j17(n17Var, l07Var, false);
                    c2.b(new kv4((Object) c2, (Object) j17Var, (byte) 0), new xe2(n17Var, (byte) 2));
                    break;
                }
                break;
        }
    }

    @Override // uy
    public final ib6 apply(Object obj) {
        j07 j07Var = (j07) obj;
        ((n17) this.b).s((l07) this.c, j07Var);
        return hyh.c(j07Var);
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

    @Override // gb9
    public final void e(float f, float f2, int i, View view) {
        ((NotificationsCustomSettingsActivity) this.b).r0((Context) this.c, view, i, f, f2);
    }

    @Override // lf3
    public final void g(x19 x19Var) {
        lf3 lf3Var = (lf3) this.b;
        lf3 lf3Var2 = (lf3) this.c;
        lf3Var.g(x19Var);
        lf3Var2.g(x19Var);
    }

    @Override // sf7
    public final boolean i(jxb jxbVar) {
        au2 au2Var = (au2) this.b;
        s8d s8dVar = (s8d) this.c;
        if (au2Var != null) {
            au2Var.accept(s8dVar);
        }
        return jxbVar == null || !"USER_PRIVACY_RESTRICTED".equals(jxbVar.text);
    }

    @Override // f37
    public final Object m(n17 n17Var, l07 l07Var, int i) {
        byte b = this.a;
        Object obj = this.c;
        f37 f37Var = (f37) this.b;
        switch (b) {
            case 8:
                return n17Var.i() ? hyh.c(new yda(-100)) : pjf.m0((ib6) f37Var.m(n17Var, l07Var, i), new qu2((Object) n17Var, (Object) l07Var, obj, (byte) 16));
            default:
                return n17Var.i() ? hyh.c(new yda(-100)) : pjf.m0((ib6) f37Var.m(n17Var, l07Var, i), new qu2((Object) n17Var, (Object) l07Var, obj, (byte) 17));
        }
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                fd4 fd4Var = (fd4) obj;
                tl6 tl6Var = ((kk6) obj2).I;
                if (tl6Var.getParentActivity() != null && !tl6Var.getParentActivity().isFinishing()) {
                    tl6Var.getParentActivity().startActivityForResult(fd4Var.h(), ws7.d3);
                    break;
                }
                break;
            default:
                sl6 sl6Var = (sl6) obj2;
                CancellationTokenSource cancellationTokenSource = (CancellationTokenSource) obj;
                bf bfVar = sl6Var.i0;
                if (bfVar != null) {
                    bfVar.dismiss();
                    sl6Var.i0 = null;
                }
                if (sl6Var.h0 == cancellationTokenSource) {
                    sl6Var.h0 = null;
                    break;
                }
                break;
        }
    }

    @Override // te
    public final void q(bf bfVar, int i) {
        int i2;
        byte b = this.a;
        byte b2 = 2;
        byte b3 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 1:
                ((yk6) obj2).u((Context) obj);
                break;
            case 2:
                sl6 sl6Var = (sl6) obj2;
                ((boolean[]) obj)[0] = true;
                if (sl6Var.o()) {
                    mc mcVar = new mc(b3);
                    CancellationTokenSource cancellationTokenSource = new CancellationTokenSource();
                    sl6Var.h0 = cancellationTokenSource;
                    Context context = sl6Var.getContext();
                    i2 = ((e) sl6Var.n0).currentAccount;
                    CancellationToken token = cancellationTokenSource.getToken();
                    mj6 mj6Var = new mj6((Object) sl6Var, (Object) cancellationTokenSource, (byte) 10);
                    TaskCompletionSource taskCompletionSource = new TaskCompletionSource(token);
                    context.getClass();
                    wk0 wk0Var = new wk0(context, (byte) 1);
                    Runnable[] runnableArr = new Runnable[1];
                    token.onCanceledRequested(new et3((Object) runnableArr, (byte) 24));
                    o0e o0eVar = new o0e();
                    o0eVar.api_id = n21.d;
                    o0eVar.api_hash = n21.e;
                    ArrayList<Long> arrayList = new ArrayList<>();
                    for (int i3 = 0; i3 < 4; i3++) {
                        zhf h = zhf.h(i3);
                        if (h.o()) {
                            arrayList.add(Long.valueOf(h.e()));
                        }
                    }
                    o0eVar.except_ids = arrayList;
                    runnableArr[0] = new pt2(i2, ConnectionsManager.getInstance(i2).sendRequestTyped(o0eVar, new mc(b3), new jl4(token, taskCompletionSource, runnableArr, wk0Var, context, mj6Var, i2), 8), b2);
                    if (token.isCancellationRequested()) {
                        runnableArr[0].run();
                    }
                    taskCompletionSource.getTask().addOnCompleteListener(mcVar, new jk6(sl6Var, cancellationTokenSource, (byte) 3)).addOnSuccessListener(mcVar, new ol6(sl6Var)).addOnFailureListener(mcVar, new ol6(sl6Var));
                    break;
                }
                break;
            case 12:
                ((boolean[]) obj)[0] = true;
                ((d57) obj2).Q();
                break;
            case 15:
                ((cz7) obj2).a((nxc) obj);
                break;
            case 17:
                x68 x68Var = (x68) obj2;
                boolean[] zArr = (boolean[]) obj;
                if (!x68Var.z0) {
                    x68Var.w1.clear();
                }
                x68Var.x1.clear();
                a01 a01Var = x68Var.F1;
                ((x68) a01Var.e).k1(x68Var.I, x68Var.J, x68Var.K, zArr[0], null, null, a01Var.b);
                x68Var.finishFragment();
                break;
            case 18:
                int[] iArr = ((x68) obj2).y;
                iArr[2] = 0;
                iArr[1] = 0;
                iArr[0] = 0;
                ((EditTextBoldCursor) obj).setText(rf6.M0(2131747026, null));
                break;
            case 20:
                ((x68) obj2).C1((mgd) obj);
                break;
            default:
                m mVar = (m) obj2;
                mVar.f0 = true;
                mVar.e0.email_unconfirmed_pattern = (String) obj;
                mVar.X0();
                break;
        }
    }

    @Override // eye, org.webrtc.NativeLifecycleLock.NativeRunnable
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 4:
                vq6 vq6Var = (vq6) obj2;
                vq6Var.W.set(vq6Var.A((oj3) obj, vq6Var.Q, 0));
                break;
            default:
                ((PeerConnection) obj2).lambda$setLocalDescription$6((SdpObserver) obj);
                break;
        }
    }

    @Override // gb9
    public final boolean u(View view) {
        return false;
    }

    @Override // ry2
    public final void v(oy2 oy2Var) {
        x68 x68Var = (x68) this.b;
        int intValue = ((Integer) ((View) this.c).getTag()).intValue();
        EditTextBoldCursor editTextBoldCursor = x68Var.c0[intValue];
        String str = oy2Var.d;
        if (intValue == 5) {
            x68Var.s = str;
        } else {
            x68Var.w = str;
        }
        editTextBoldCursor.setText(oy2Var.a);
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

    @Override // gb9
    public final void o(View view, float f, float f2) {
    }
}
