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
import org.telegram.ui.m;
import org.webrtc.IceCandidate;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.PeerConnection;
import org.webrtc.RtpSender;
import org.webrtc.RtpTransceiver;
import org.webrtc.StatsObserver;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class ao6 implements OnCompleteListener, re, ipe, yy, ov2, c77, yj7, rg9, ch3, g03, NativeLifecycleLock.NativeCallable, NativeLifecycleLock.NativePointerCallable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ao6(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // ov2
    public final void accept(Object obj) {
        byte b = this.a;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 7:
                f77 f77Var = (f77) obj3;
                j0f j0fVar = (j0f) obj2;
                sq8 sq8Var = (sq8) obj;
                jv5 jv5Var = j0fVar.H;
                if (!jv5Var.isEmpty()) {
                    i0f c = j0fVar.a().c();
                    s8f it = jv5Var.values().iterator();
                    while (it.hasNext()) {
                        g0f g0fVar = (g0f) it.next();
                        a0f a0fVar = (a0f) f77Var.d.n.get(g0fVar.a.b);
                        if (a0fVar == null || g0fVar.a.a != a0fVar.a) {
                            c.a(g0fVar);
                        } else {
                            c.a(new g0f(a0fVar, g0fVar.b));
                        }
                    }
                    j0fVar = c.b();
                }
                sq8Var.M(j0fVar);
                break;
            case 8:
                f77 f77Var2 = (f77) obj3;
                Surface surface = (Surface) obj2;
                sq8 sq8Var2 = (sq8) obj;
                ((l57) f77Var2.a.get()).getClass();
                if (surface != null) {
                    d77 d77Var = new d77(surface);
                    f77Var2.n = d77Var;
                    sq8Var2.Q(d77Var);
                    break;
                } else {
                    sq8Var2.Q(null);
                    f77Var2.n = null;
                    break;
                }
            case 9:
            case 10:
            default:
                wq wqVar = (wq) obj3;
                ((l77) obj).b(wqVar.b, (h77) wqVar.c, (y07) obj2);
                break;
            case 11:
                j47 j47Var = (j47) obj2;
                l57 l57Var = (l57) ((f77) obj3).a.get();
                if (l57Var != null && !l57Var.i()) {
                    uu5 c2 = uph.c(Boolean.TRUE);
                    h57 h57Var = new h57(l57Var, j47Var, false);
                    c2.b(new ay4((Object) c2, (Object) h57Var, (byte) 0), new jg2(l57Var, (byte) 2));
                    break;
                }
                break;
        }
    }

    @Override // yy
    public final we6 apply(Object obj) {
        h47 h47Var = (h47) obj;
        ((l57) this.b).s((j47) this.c, h47Var);
        return uph.c(h47Var);
    }

    @Override // yj7
    public final boolean b(TLRPC.TL_error tL_error) {
        pv2 pv2Var = (pv2) this.b;
        k2d k2dVar = (k2d) this.c;
        if (pv2Var != null) {
            pv2Var.accept(k2dVar);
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
            case 23:
                lambda$removeTrack$27 = peerConnection.lambda$removeTrack$27((RtpSender) obj);
                return lambda$removeTrack$27;
            case 24:
            case 26:
            default:
                lambda$addIceCandidate$13 = peerConnection.lambda$addIceCandidate$13((IceCandidate) obj);
                return lambda$addIceCandidate$13;
            case 25:
                lambda$setConfiguration$12 = peerConnection.lambda$setConfiguration$12((PeerConnection.RTCConfiguration) obj);
                return lambda$setConfiguration$12;
            case 27:
                lambda$removeIceCandidates$15 = peerConnection.lambda$removeIceCandidates$15((IceCandidate[]) obj);
                return lambda$removeIceCandidates$15;
        }
    }

    @Override // rg9
    public final void e(float f, float f2, int i, View view) {
        ((NotificationsCustomSettingsActivity) this.b).s0((Context) this.c, view, i, f, f2);
    }

    @Override // ch3
    public final void g(f79 f79Var) {
        ch3 ch3Var = (ch3) this.b;
        ch3 ch3Var2 = (ch3) this.c;
        ch3Var.g(f79Var);
        ch3Var2.g(f79Var);
    }

    @Override // c77
    public final Object o(l57 l57Var, j47 j47Var, int i) {
        byte b = this.a;
        Object obj = this.c;
        c77 c77Var = (c77) this.b;
        switch (b) {
            case 9:
                return l57Var.i() ? uph.c(new gka(-100)) : lbf.m0((we6) c77Var.o(l57Var, j47Var, i), new fw2((Object) l57Var, (Object) j47Var, obj, (byte) 16));
            default:
                return l57Var.i() ? uph.c(new gka(-100)) : lbf.m0((we6) c77Var.o(l57Var, j47Var, i), new fw2((Object) l57Var, (Object) j47Var, obj, (byte) 17));
        }
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                if4 if4Var = (if4) obj;
                kp6 kp6Var = ((bo6) obj2).I;
                if (kp6Var.getParentActivity() != null && !kp6Var.getParentActivity().isFinishing()) {
                    kp6Var.getParentActivity().startActivityForResult(if4Var.h(), ex7.d3);
                    break;
                }
                break;
            default:
                jp6 jp6Var = (jp6) obj2;
                CancellationTokenSource cancellationTokenSource = (CancellationTokenSource) obj;
                ze zeVar = jp6Var.h0;
                if (zeVar != null) {
                    zeVar.dismiss();
                    jp6Var.h0 = null;
                }
                if (jp6Var.g0 == cancellationTokenSource) {
                    jp6Var.g0 = null;
                    break;
                }
                break;
        }
    }

    @Override // ipe
    public final void run() {
        su6 su6Var = (su6) this.b;
        su6Var.W.set(su6Var.A((ey3) this.c, su6Var.Q, 0));
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        int i2;
        byte b = this.a;
        byte b2 = 2;
        byte b3 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 1:
                ((po6) obj2).v((Context) obj);
                break;
            case 2:
                jp6 jp6Var = (jp6) obj2;
                ((boolean[]) obj)[0] = true;
                if (jp6Var.o()) {
                    lc lcVar = new lc(b3);
                    CancellationTokenSource cancellationTokenSource = new CancellationTokenSource();
                    jp6Var.g0 = cancellationTokenSource;
                    Context context = jp6Var.getContext();
                    i2 = ((e) jp6Var.m0).currentAccount;
                    CancellationToken token = cancellationTokenSource.getToken();
                    dn6 dn6Var = new dn6((Object) jp6Var, (Object) cancellationTokenSource, (byte) 10);
                    TaskCompletionSource taskCompletionSource = new TaskCompletionSource(token);
                    context.getClass();
                    e43 e43Var = new e43(context);
                    Runnable[] runnableArr = new Runnable[1];
                    token.onCanceledRequested(new uu3((Object) runnableArr, (byte) 24));
                    mrd mrdVar = new mrd();
                    mrdVar.api_id = z21.d;
                    mrdVar.api_hash = z21.e;
                    ArrayList<Long> arrayList = new ArrayList<>();
                    for (int i3 = 0; i3 < 4; i3++) {
                        t9f h = t9f.h(i3);
                        if (h.o()) {
                            arrayList.add(Long.valueOf(h.e()));
                        }
                    }
                    mrdVar.except_ids = arrayList;
                    runnableArr[0] = new ev2(i2, ConnectionsManager.getInstance(i2).sendRequestTyped(mrdVar, new lc(b3), new wn4(token, taskCompletionSource, runnableArr, e43Var, context, dn6Var, i2), 8), b2);
                    if (token.isCancellationRequested()) {
                        runnableArr[0].run();
                    }
                    taskCompletionSource.getTask().addOnCompleteListener(lcVar, new ao6(jp6Var, cancellationTokenSource, (byte) 3)).addOnSuccessListener(lcVar, new fp6(jp6Var)).addOnFailureListener(lcVar, new fp6(jp6Var));
                    break;
                }
                break;
            case 4:
                Activity activity = (Activity) obj;
                ((jp6) obj2).b0 = activity.shouldShowRequestPermissionRationale(t4.l());
                activity.requestPermissions((String[]) new LinkedHashSet(Arrays.asList("android.permission.READ_PHONE_STATE", t4.l())).toArray(new String[0]), 241);
                break;
            case 13:
                ((boolean[]) obj)[0] = true;
                ((d97) obj2).Q();
                break;
            case 16:
                ((n38) obj2).a((TL_stars.TL_starGiftUnique) obj);
                break;
            case 18:
                mb8 mb8Var = (mb8) obj2;
                boolean[] zArr = (boolean[]) obj;
                if (!mb8Var.z0) {
                    mb8Var.w1.clear();
                }
                mb8Var.x1.clear();
                l01 l01Var = mb8Var.F1;
                ((mb8) l01Var.e).k1(mb8Var.I, mb8Var.J, mb8Var.K, zArr[0], null, null, l01Var.b);
                mb8Var.finishFragment();
                break;
            case 19:
                int[] iArr = ((mb8) obj2).y;
                iArr[2] = 0;
                iArr[1] = 0;
                iArr[0] = 0;
                ((EditTextBoldCursor) obj).setText(fj6.M0(2131747026, null));
                break;
            case 21:
                ((mb8) obj2).C1((k8d) obj);
                break;
            default:
                m mVar = (m) obj2;
                mVar.f0 = true;
                mVar.e0.email_unconfirmed_pattern = (String) obj;
                mVar.X0();
                break;
        }
    }

    @Override // rg9
    public final boolean z(View view) {
        return false;
    }

    @Override // g03
    public final void z0(d03 d03Var) {
        mb8 mb8Var = (mb8) this.b;
        int intValue = ((Integer) ((View) this.c).getTag()).intValue();
        EditTextBoldCursor editTextBoldCursor = mb8Var.c0[intValue];
        String str = d03Var.d;
        if (intValue == 5) {
            mb8Var.s = str;
        } else {
            mb8Var.w = str;
        }
        editTextBoldCursor.setText(d03Var.a);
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
            case 24:
                lambda$getStats$31 = peerConnection.lambda$getStats$31((StatsObserver) obj, j);
                return lambda$getStats$31;
            case 25:
            default:
                lambda$addTransceiver$28 = peerConnection.lambda$addTransceiver$28((RtpTransceiver.RtpTransceiverInit) obj, j);
                return lambda$addTransceiver$28;
            case 26:
                lambda$addTrack$24 = peerConnection.lambda$addTrack$24((List) obj, j);
                return lambda$addTrack$24;
        }
    }

    @Override // rg9
    public final void r(View view, float f, float f2) {
    }
}
