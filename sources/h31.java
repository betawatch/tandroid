// default package

import android.content.Context;
import android.graphics.PointF;
import android.graphics.RectF;
import android.hardware.Camera;
import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.LongSparseArray;
import android.view.View;
import androidx.car.app.hardware.common.CarResultStub;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraSession;
import org.telegram.messenger.camera.CameraView;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h31 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ h31(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0360  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0364 A[ADDED_TO_REGION, LOOP:6: B:156:0x0364->B:157:0x0366, LOOP_START, PHI: r10
      0x0364: PHI (r10v3 int) = (r10v9 int), (r10v4 int) binds: [B:153:0x035e, B:157:0x0366] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        byte b = this.a;
        int i = -1;
        byte b2 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((o21) obj2).b((n21) obj);
                break;
            case 1:
                ArrayList arrayList = (ArrayList) obj2;
                LongSparseArray longSparseArray = (LongSparseArray) obj;
                sie.c.addAll(0, arrayList);
                for (int i2 = 0; i2 < longSparseArray.size(); i2++) {
                    sie.d.put(longSparseArray.keyAt(i2), (n31) longSparseArray.valueAt(i2));
                }
                sie.b = true;
                sie.a = false;
                ArrayList arrayList2 = sie.e;
                if (arrayList2 != null) {
                    int size = arrayList2.size();
                    while (b2 < size) {
                        ((kyc) arrayList2.get(b2)).a(arrayList);
                        b2++;
                    }
                    sie.e = null;
                    break;
                }
                break;
            case 2:
                w51 w51Var = (w51) obj2;
                CharSequence charSequence = (CharSequence) obj;
                w51Var.o = true;
                a51 a51Var = w51Var.e;
                if (a51Var instanceof b51) {
                    b51 b51Var = (b51) a51Var;
                    b51Var.b.setText(charSequence);
                    cn.T3(b51Var.d, false, false);
                    cn.T3(b51Var.b, true, false);
                }
                w51Var.i(true);
                break;
            case 3:
                boolean[] zArr = (boolean[]) obj2;
                ij2 ij2Var = (ij2) obj;
                if (!zArr[0]) {
                    zArr[0] = true;
                    ij2Var.run();
                    break;
                }
                break;
            case 4:
                y61 y61Var = (y61) obj2;
                TLObject tLObject = (TLObject) obj;
                y61Var.e = false;
                TL_account.connectedBots connectedbots = tLObject instanceof TL_account.connectedBots ? (TL_account.connectedBots) tLObject : null;
                y61Var.c = connectedbots;
                if (connectedbots != null) {
                    pq7.v1(y61Var.a).o4(y61Var.c.users, false);
                }
                y61Var.b = System.currentTimeMillis();
                y61Var.f = true;
                y61Var.d();
                break;
            case 5:
                f81 f81Var = (f81) obj2;
                vz0 vz0Var = (vz0) obj;
                int i3 = f81Var.M - 1;
                f81Var.M = i3;
                f81Var.c(i3, true);
                if (f81Var.M > 0) {
                    cn.h3(f81Var.N, 1000L);
                    break;
                } else {
                    f81Var.setClickable(true);
                    vz0Var.run();
                    break;
                }
            case 6:
                g91 g91Var = (g91) obj2;
                x81 x81Var = (x81) obj;
                ArrayList arrayList3 = g91Var.c;
                int i4 = 0;
                while (true) {
                    if (i4 >= arrayList3.size()) {
                        i4 = 0;
                    } else if (((f91) arrayList3.get(i4)).c == null || ((f91) arrayList3.get(i4)).c.a != x81Var.a) {
                        i4++;
                    }
                }
                vp9 N = g91Var.b.N(i4);
                if (N != null) {
                    View view = N.a;
                    pa6 pa6Var = new pa6(g91Var, g91Var.getParentActivity());
                    pa6Var.h(true);
                    pa6Var.setParentWindow(el.N(g91Var, pa6Var, view, view.getMeasuredWidth() / 2.0f, view.getMeasuredHeight() / 2.0f));
                    pa6Var.setCallback(new d91(g91Var, x81Var, b2));
                    break;
                }
                break;
            case 7:
                ((da1) obj2).x0((ef) obj);
                break;
            case 8:
                cg9 cg9Var = new cg9((Context) obj2, xo6.M0(2131748809, null), ((String[]) obj)[0], xo6.M0(2131746070, null), false);
                cg9Var.z0();
                cg9Var.show();
                break;
            case 9:
                ((bc1) obj2).b.k0(((TLRPC.Message) y50.g(1, ((jc1) obj).c)).id, 100);
                break;
            case 10:
                ((CameraController) obj2).lambda$initCamera$2((Runnable) obj);
                break;
            case 11:
                CameraController.lambda$stopVideoRecording$16((Camera) obj2, (CameraSession) obj);
                break;
            case 12:
                pd1 pd1Var = (pd1) obj2;
                bb7 bb7Var = (bb7) obj;
                RectF rectF = (RectF) bb7Var.c;
                PointF[] pointFArr = (PointF[]) bb7Var.d;
                RectF rectF2 = pd1Var.O;
                PointF[] pointFArr2 = pd1Var.K;
                RectF rectF3 = pd1Var.P;
                PointF[] pointFArr3 = pd1Var.L;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                long j = pd1Var.Q;
                if (j == 0) {
                    pd1Var.Q = elapsedRealtime - 75;
                    rectF3.set(rectF);
                    rectF2.set(rectF);
                    if (pointFArr == null) {
                        pd1.p0(rectF, pointFArr2);
                        pd1.p0(rectF, pointFArr3);
                    } else {
                        for (int i5 = 0; i5 < 4; i5++) {
                            PointF pointF = pointFArr2[i5];
                            PointF pointF2 = pointFArr[i5];
                            pointF.set(pointF2.x, pointF2.y);
                            PointF pointF3 = pointFArr3[i5];
                            PointF pointF4 = pointFArr[i5];
                            pointF3.set(pointF4.x, pointF4.y);
                        }
                    }
                } else {
                    if (rectF2 != null) {
                        long j2 = elapsedRealtime - j;
                        if (j2 < 75) {
                            float min = Math.min(1.0f, Math.max(0.0f, j2 / 75.0f));
                            cn.Z1(min, rectF2, rectF3, rectF2);
                            for (int i6 = 0; i6 < 4; i6++) {
                                PointF pointF5 = pointFArr2[i6];
                                pointF5.set(cn.V1(pointF5.x, pointFArr3[i6].x, min), cn.V1(pointFArr2[i6].y, pointFArr3[i6].y, min));
                            }
                            rectF3.set(rectF);
                            if (pointFArr != null) {
                                pd1.p0(rectF3, pointFArr3);
                            } else {
                                for (int i7 = 0; i7 < 4; i7++) {
                                    PointF pointF6 = pointFArr3[i7];
                                    PointF pointF7 = pointFArr[i7];
                                    pointF6.set(pointF7.x, pointF7.y);
                                }
                            }
                            pd1Var.Q = elapsedRealtime;
                        }
                    }
                    rectF2.set(rectF3);
                    for (int i8 = 0; i8 < 4; i8++) {
                        PointF pointF8 = pointFArr2[i8];
                        PointF pointF9 = pointFArr3[i8];
                        pointF8.set(pointF9.x, pointF9.y);
                    }
                    rectF3.set(rectF);
                    if (pointFArr != null) {
                    }
                    pd1Var.Q = elapsedRealtime;
                }
                pd1Var.fragmentView.invalidate();
                break;
            case 13:
                pd1 pd1Var2 = (pd1) obj2;
                String str = (String) obj;
                od1 od1Var = pd1Var2.R;
                if (od1Var != null) {
                    od1Var.C(str);
                }
                if (pd1Var2.b0 != 3) {
                    pd1Var2.finishFragment();
                    break;
                }
                break;
            case 14:
                pd1 pd1Var3 = (pd1) obj2;
                bw7 bw7Var = (bw7) obj;
                pd1Var3.h.setText(bw7Var.p);
                pd1Var3.h.animate().setDuration(200L).alpha(1.0f).setInterpolator(m93.f).start();
                od1 od1Var2 = pd1Var3.R;
                if (od1Var2 != null) {
                    od1Var2.K0(bw7Var);
                }
                cn.h3(new hd1(pd1Var3, (byte) 4), 1200L);
                break;
            case 15:
                ((CameraView) obj2).lambda$createCamera$8((CameraView.CameraGLThread) obj);
                break;
            case 16:
                ((CameraView) obj2).lambda$enableDualInternal$1((Handler) obj);
                break;
            case 17:
                ((xe1) obj2).removeView((ws5) obj);
                break;
            case 18:
                kf1 kf1Var = (kf1) obj2;
                pf1 pf1Var = (pf1) obj;
                kf1Var.b.u();
                if (pf1Var.getParent() != null) {
                    kf1Var.a.B0(pf1Var);
                    break;
                }
                break;
            case 19:
                CarResultStub.lambda$notifyResults$1((Map.Entry) obj2, obj);
                break;
            case 20:
                ((ai1) obj2).n0((String) obj);
                break;
            case 21:
                aj1 aj1Var = (aj1) obj2;
                aj1Var.getClass();
                d61.b0(aj1Var).Q(R.raw.ic_ban, 36, cn.W2(xo6.a0(null, null, 2131745615, uwc.k((TLRPC.User) obj, true)))).k(false);
                aj1Var.h1();
                break;
            case 22:
                aj1 aj1Var2 = (aj1) obj2;
                TLObject tLObject2 = (TLObject) obj;
                aj1Var2.getClass();
                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                    ax2.v(null, 2131752403, d61.b0(aj1Var2), R.raw.msg_antispam, 36);
                    break;
                } else {
                    ax2.v(null, 2131743325, tLObject2 instanceof TLRPC.TL_boolFalse ? d61.b0(aj1Var2) : d61.b0(aj1Var2), R.raw.error, 36);
                    break;
                }
            case 23:
                rj1 rj1Var = (rj1) obj2;
                rj1Var.getMessagesController().L3(null, (TLRPC.User) obj, null, rj1Var.getClassGuid(), null, false, false);
                break;
            case 24:
                ((rj1) obj2).presentFragment(yx1.na(((TL_payments.connectedBotStarRef) obj).bot_id));
                break;
            case 25:
                xj1 xj1Var = (xj1) obj2;
                xj1Var.d = (TL_stories.TL_premium_boostsStatus) obj;
                xj1Var.L.animate().cancel();
                xj1Var.L.animate().alpha(0.0f).setDuration(100L).setStartDelay(0L).setListener(new q01(xj1Var, (byte) 7));
                xj1Var.d(true);
                xj1Var.c(null);
                break;
            case 26:
                al1 al1Var = (al1) obj2;
                al1Var.getClass();
                al1Var.presentFragment(llb.l0((TLRPC.Chat) obj, true));
                break;
            case 27:
                List list = (List) obj;
                yk1 yk1Var = ((xk1) obj2).b;
                int i9 = yk1Var.a;
                b9c b9cVar = yk1Var.d;
                ArrayList arrayList4 = yk1Var.c;
                if (list != null && !list.isEmpty()) {
                    yk1Var.n = true;
                    arrayList4.clear();
                    arrayList4.add(0, new bj2((h64) list.get(0)));
                    if (yk1Var.w != null && yk1Var.f) {
                        arrayList4.add(0, new bj2(h64.a(i9)));
                    }
                    h8c h8cVar = yk1Var.b;
                    int a = h8cVar != null ? h8cVar.a() : l8c.I.o();
                    for (int i10 = 1; i10 < list.size(); i10++) {
                        h64 h64Var = (h64) list.get(i10);
                        bj2 bj2Var = new bj2(h64Var);
                        h64Var.n(i9);
                        bj2Var.c = a;
                        arrayList4.add(bj2Var);
                    }
                    for (int i11 = 0; i11 < arrayList4.size(); i11++) {
                        bj2 bj2Var2 = (bj2) arrayList4.get(i11);
                        boolean z = TextUtils.equals(yk1Var.s, bj2Var2.a()) || (TextUtils.isEmpty(yk1Var.s) && bj2Var2.a.a);
                        bj2Var2.d = z;
                        if (z) {
                            i = i11;
                        }
                    }
                    wk1 wk1Var = yk1Var.h;
                    if (wk1Var != null) {
                        wk1Var.f();
                    }
                    b9cVar.animate().alpha(1.0f).setDuration(150L).start();
                    boolean z2 = yk1Var.n;
                    pt4 pt4Var = yk1Var.e;
                    if (z2) {
                        cn.X3(pt4Var, false, 1.0f, true, true);
                    } else {
                        cn.X3(pt4Var, true, 1.0f, true, true);
                    }
                    if (i >= 0 && (b9cVar.getLayoutManager() instanceof di6)) {
                        ((di6) b9cVar.getLayoutManager()).g1(i, (cn.q.x - cn.M(83.0f)) / 2);
                        break;
                    }
                }
                break;
            case 28:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                ((ll1) obj2).n0 = tL_error == null || !tL_error.text.equals("CHANNELS_ADMIN_PUBLIC_TOO_MUCH");
                break;
            default:
                ll1 ll1Var = (ll1) obj2;
                TLObject tLObject3 = (TLObject) obj;
                ArrayList arrayList5 = ll1Var.j0;
                ll1Var.h0 = false;
                if (tLObject3 != null && ll1Var.getParentActivity() != null) {
                    for (int i12 = 0; i12 < arrayList5.size(); i12++) {
                        ll1Var.P.removeView((View) arrayList5.get(i12));
                    }
                    arrayList5.clear();
                    TLRPC.TL_messages_chats tL_messages_chats = (TLRPC.TL_messages_chats) tLObject3;
                    int i13 = 0;
                    while (i13 < tL_messages_chats.chats.size()) {
                        nb nbVar = new nb(ll1Var.getParentActivity(), new el1(ll1Var, b2), false, 0);
                        nbVar.a(tL_messages_chats.chats.get(i13), i13 == tL_messages_chats.chats.size() - 1);
                        arrayList5.add(nbVar);
                        ll1Var.P.addView(nbVar, mgf.o(-1, 72));
                        i13++;
                    }
                    ll1Var.t0();
                    break;
                }
                break;
        }
    }
}
