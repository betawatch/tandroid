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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class fi6 implements OnCompleteListener, te, iye, ty, ct2, x07, dd7, p79, he3, rx2, NativeLifecycleLock.NativeCallable, NativeLifecycleLock.NativePointerCallable, NativeLifecycleLock.NativeRunnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ fi6(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // p79
    public final boolean H(View view) {
        return false;
    }

    @Override // ct2
    public final void accept(Object obj) {
        byte b = this.a;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 6:
                a17 a17Var = (a17) obj3;
                u8f u8fVar = (u8f) obj2;
                ej8 ej8Var = (ej8) obj;
                bq5 bq5Var = u8fVar.H;
                if (!bq5Var.isEmpty()) {
                    t8f c = u8fVar.a().c();
                    ugf it = bq5Var.values().iterator();
                    while (it.hasNext()) {
                        r8f r8fVar = (r8f) it.next();
                        l8f l8fVar = (l8f) a17Var.d.n.get(r8fVar.a.b);
                        if (l8fVar == null || r8fVar.a.a != l8fVar.a) {
                            c.a(r8fVar);
                        } else {
                            c.a(new r8f(l8fVar, r8fVar.b));
                        }
                    }
                    u8fVar = c.b();
                }
                ej8Var.M(u8fVar);
                break;
            case 7:
                a17 a17Var2 = (a17) obj3;
                Surface surface = (Surface) obj2;
                ej8 ej8Var2 = (ej8) obj;
                ((gz6) a17Var2.a.get()).getClass();
                if (surface != null) {
                    y07 y07Var = new y07(surface);
                    a17Var2.n = y07Var;
                    ej8Var2.Q(y07Var);
                    break;
                } else {
                    ej8Var2.Q(null);
                    a17Var2.n = null;
                    break;
                }
            case 8:
            case 9:
            default:
                yq yqVar = (yq) obj3;
                ((g17) obj).b(yqVar.b, (c17) yqVar.c, (tu6) obj2);
                break;
            case 10:
                ey6 ey6Var = (ey6) obj2;
                gz6 gz6Var = (gz6) ((a17) obj3).a.get();
                if (gz6Var != null && !gz6Var.i()) {
                    np5 c2 = fyh.c(Boolean.TRUE);
                    cz6 cz6Var = new cz6(gz6Var, ey6Var, false);
                    c2.b(new qt4((Object) c2, (Object) cz6Var, (byte) 0), new ce2(gz6Var, (byte) 2));
                    break;
                }
                break;
        }
    }

    @Override // ty
    public final f96 apply(Object obj) {
        cy6 cy6Var = (cy6) obj;
        ((gz6) this.b).s((ey6) this.c, cy6Var);
        return fyh.c(cy6Var);
    }

    @Override // dd7
    public final boolean c(bvb bvbVar) {
        dt2 dt2Var = (dt2) this.b;
        w8d w8dVar = (w8d) this.c;
        if (dt2Var != null) {
            dt2Var.accept(w8dVar);
        }
        return bvbVar == null || !"USER_PRIVACY_RESTRICTED".equals(bvbVar.text);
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

    @Override // rx2
    public final void d0(ox2 ox2Var) {
        i48 i48Var = (i48) this.b;
        int intValue = ((Integer) ((View) this.c).getTag()).intValue();
        EditTextBoldCursor editTextBoldCursor = i48Var.c0[intValue];
        String str = ox2Var.d;
        if (intValue == 5) {
            i48Var.s = str;
        } else {
            i48Var.w = str;
        }
        editTextBoldCursor.setText(ox2Var.a);
    }

    @Override // p79
    public final void g(float f, float f2, int i, View view) {
        ((NotificationsCustomSettingsActivity) this.b).s0((Context) this.c, view, i, f, f2);
    }

    @Override // he3
    public final void i(oy8 oy8Var) {
        he3 he3Var = (he3) this.b;
        he3 he3Var2 = (he3) this.c;
        he3Var.i(oy8Var);
        he3Var2.i(oy8Var);
    }

    @Override // x07
    public final Object k(gz6 gz6Var, ey6 ey6Var, int i) {
        byte b = this.a;
        Object obj = this.c;
        x07 x07Var = (x07) this.b;
        switch (b) {
            case 8:
                return gz6Var.i() ? fyh.c(new l9a(-100)) : ojf.m0((f96) x07Var.k(gz6Var, ey6Var, i), new st2((Object) gz6Var, (Object) ey6Var, obj, (byte) 16));
            default:
                return gz6Var.i() ? fyh.c(new l9a(-100)) : ojf.m0((f96) x07Var.k(gz6Var, ey6Var, i), new st2((Object) gz6Var, (Object) ey6Var, obj, (byte) 17));
        }
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                mb4 mb4Var = (mb4) obj;
                pj6 pj6Var = ((gi6) obj2).I;
                if (pj6Var.getParentActivity() != null && !pj6Var.getParentActivity().isFinishing()) {
                    pj6Var.getParentActivity().startActivityForResult(mb4Var.h(), jq7.d3);
                    break;
                }
                break;
            default:
                oj6 oj6Var = (oj6) obj2;
                CancellationTokenSource cancellationTokenSource = (CancellationTokenSource) obj;
                bf bfVar = oj6Var.i0;
                if (bfVar != null) {
                    bfVar.dismiss();
                    oj6Var.i0 = null;
                }
                if (oj6Var.h0 == cancellationTokenSource) {
                    oj6Var.h0 = null;
                    break;
                }
                break;
        }
    }

    @Override // te
    public final void r(bf bfVar, int i) {
        int i2;
        byte b = this.a;
        byte b2 = 2;
        byte b3 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 1:
                ((ui6) obj2).u((Context) obj);
                break;
            case 2:
                oj6 oj6Var = (oj6) obj2;
                ((boolean[]) obj)[0] = true;
                if (oj6Var.o()) {
                    mc mcVar = new mc(b3);
                    CancellationTokenSource cancellationTokenSource = new CancellationTokenSource();
                    oj6Var.h0 = cancellationTokenSource;
                    Context context = oj6Var.getContext();
                    i2 = ((e) oj6Var.n0).currentAccount;
                    CancellationToken token = cancellationTokenSource.getToken();
                    hh6 hh6Var = new hh6((Object) oj6Var, (Object) cancellationTokenSource, (byte) 10);
                    TaskCompletionSource taskCompletionSource = new TaskCompletionSource(token);
                    context.getClass();
                    m13 m13Var = new m13(context);
                    Runnable[] runnableArr = new Runnable[1];
                    token.onCanceledRequested(new ur3((Object) runnableArr, (byte) 24));
                    t0e t0eVar = new t0e();
                    t0eVar.api_id = i21.d;
                    t0eVar.api_hash = i21.e;
                    ArrayList<Long> arrayList = new ArrayList<>();
                    for (int i3 = 0; i3 < 4; i3++) {
                        yhf h = yhf.h(i3);
                        if (h.o()) {
                            arrayList.add(Long.valueOf(h.e()));
                        }
                    }
                    t0eVar.except_ids = arrayList;
                    runnableArr[0] = new ss2(i2, ConnectionsManager.getInstance(i2).sendRequestTyped(t0eVar, new mc(b3), new pj4(token, taskCompletionSource, runnableArr, m13Var, context, hh6Var, i2), 8), b2);
                    if (token.isCancellationRequested()) {
                        runnableArr[0].run();
                    }
                    taskCompletionSource.getTask().addOnCompleteListener(mcVar, new fi6(oj6Var, cancellationTokenSource, (byte) 3)).addOnSuccessListener(mcVar, new kj6(oj6Var)).addOnFailureListener(mcVar, new kj6(oj6Var));
                    break;
                }
                break;
            case 12:
                ((boolean[]) obj)[0] = true;
                ((u27) obj2).Q();
                break;
            case 15:
                ((kw7) obj2).a((kxc) obj);
                break;
            case 17:
                i48 i48Var = (i48) obj2;
                boolean[] zArr = (boolean[]) obj;
                if (!i48Var.z0) {
                    i48Var.w1.clear();
                }
                i48Var.x1.clear();
                vz0 vz0Var = i48Var.F1;
                ((i48) vz0Var.e).k1(i48Var.I, i48Var.J, i48Var.K, zArr[0], null, null, vz0Var.b);
                i48Var.finishFragment();
                break;
            case 18:
                int[] iArr = ((i48) obj2).y;
                iArr[2] = 0;
                iArr[1] = 0;
                iArr[0] = 0;
                ((EditTextBoldCursor) obj).setText(md6.M0(2131747026, null));
                break;
            case 20:
                ((i48) obj2).C1((pgd) obj);
                break;
            default:
                m mVar = (m) obj2;
                mVar.f0 = true;
                mVar.e0.email_unconfirmed_pattern = (String) obj;
                mVar.X0();
                break;
        }
    }

    @Override // iye
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 4:
                po6 po6Var = (po6) obj2;
                po6Var.W.set(po6Var.A((nf3) obj, po6Var.Q, 0));
                break;
            default:
                ((PeerConnection) obj2).lambda$setLocalDescription$6((SdpObserver) obj);
                break;
        }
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

    @Override // p79
    public final void q(View view, float f, float f2) {
    }
}
