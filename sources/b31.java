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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b31 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ b31(Object obj, Object obj2, byte b) {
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
                ((i21) obj2).b((h21) obj);
                break;
            case 1:
                ArrayList arrayList = (ArrayList) obj2;
                LongSparseArray longSparseArray = (LongSparseArray) obj;
                d2g.c.addAll(0, arrayList);
                for (int i2 = 0; i2 < longSparseArray.size(); i2++) {
                    d2g.d.put(longSparseArray.keyAt(i2), (h31) longSparseArray.valueAt(i2));
                }
                d2g.b = true;
                d2g.a = false;
                ArrayList arrayList2 = d2g.e;
                if (arrayList2 != null) {
                    int size = arrayList2.size();
                    while (b2 < size) {
                        ((qhe) arrayList2.get(b2)).a(arrayList);
                        b2++;
                    }
                    d2g.e = null;
                    break;
                }
                break;
            case 2:
                q51 q51Var = (q51) obj2;
                CharSequence charSequence = (CharSequence) obj;
                q51Var.o = true;
                u41 u41Var = q51Var.e;
                if (u41Var instanceof v41) {
                    v41 v41Var = (v41) u41Var;
                    v41Var.b.setText(charSequence);
                    an.U3(v41Var.d, false, false);
                    an.U3(v41Var.b, true, false);
                }
                q51Var.i(true);
                break;
            case 3:
                boolean[] zArr = (boolean[]) obj2;
                zi2 zi2Var = (zi2) obj;
                if (!zArr[0]) {
                    zArr[0] = true;
                    zi2Var.run();
                    break;
                }
                break;
            case 4:
                s61 s61Var = (s61) obj2;
                TLObject tLObject = (TLObject) obj;
                s61Var.e = false;
                zgc zgcVar = tLObject instanceof zgc ? (zgc) tLObject : null;
                s61Var.c = zgcVar;
                if (zgcVar != null) {
                    kq7.w1(s61Var.a).q4(s61Var.c.users, false);
                }
                s61Var.b = System.currentTimeMillis();
                s61Var.f = true;
                s61Var.d();
                break;
            case 5:
                z71 z71Var = (z71) obj2;
                qz0 qz0Var = (qz0) obj;
                int i3 = z71Var.M - 1;
                z71Var.M = i3;
                z71Var.c(i3, true);
                if (z71Var.M > 0) {
                    an.i3(z71Var.N, 1000L);
                    break;
                } else {
                    z71Var.setClickable(true);
                    qz0Var.run();
                    break;
                }
            case 6:
                a91 a91Var = (a91) obj2;
                r81 r81Var = (r81) obj;
                ArrayList arrayList3 = a91Var.c;
                int i4 = 0;
                while (true) {
                    if (i4 >= arrayList3.size()) {
                        i4 = 0;
                    } else if (((z81) arrayList3.get(i4)).c == null || ((z81) arrayList3.get(i4)).c.a != r81Var.a) {
                        i4++;
                    }
                }
                pp9 N = a91Var.b.N(i4);
                if (N != null) {
                    View view = N.a;
                    ha6 ha6Var = new ha6(a91Var, a91Var.getParentActivity());
                    ha6Var.h(true);
                    ha6Var.setParentWindow(dl.N(a91Var, ha6Var, view, view.getMeasuredWidth() / 2.0f, view.getMeasuredHeight() / 2.0f));
                    ha6Var.setCallback(new x81(a91Var, r81Var, b2));
                    break;
                }
                break;
            case 7:
                ((x91) obj2).x0((df) obj);
                break;
            case 8:
                zf9 zf9Var = new zf9((Context) obj2, qo6.M0(2131748812, null), ((String[]) obj)[0], qo6.M0(2131746073, null), false);
                zf9Var.z0();
                zf9Var.show();
                break;
            case 9:
                ((vb1) obj2).b.l0(((TLRPC.Message) w50.g(1, ((dc1) obj).c)).id, 100);
                break;
            case 10:
                ((CameraController) obj2).lambda$initCamera$2((Runnable) obj);
                break;
            case 11:
                CameraController.lambda$stopVideoRecording$16((Camera) obj2, (CameraSession) obj);
                break;
            case 12:
                jd1 jd1Var = (jd1) obj2;
                ta7 ta7Var = (ta7) obj;
                RectF rectF = (RectF) ta7Var.c;
                PointF[] pointFArr = (PointF[]) ta7Var.d;
                RectF rectF2 = jd1Var.O;
                PointF[] pointFArr2 = jd1Var.K;
                RectF rectF3 = jd1Var.P;
                PointF[] pointFArr3 = jd1Var.L;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                long j = jd1Var.Q;
                if (j == 0) {
                    jd1Var.Q = elapsedRealtime - 75;
                    rectF3.set(rectF);
                    rectF2.set(rectF);
                    if (pointFArr == null) {
                        jd1.q0(rectF, pointFArr2);
                        jd1.q0(rectF, pointFArr3);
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
                            an.Z1(min, rectF2, rectF3, rectF2);
                            for (int i6 = 0; i6 < 4; i6++) {
                                PointF pointF5 = pointFArr2[i6];
                                pointF5.set(an.V1(pointF5.x, pointFArr3[i6].x, min), an.V1(pointFArr2[i6].y, pointFArr3[i6].y, min));
                            }
                            rectF3.set(rectF);
                            if (pointFArr != null) {
                                jd1.q0(rectF3, pointFArr3);
                            } else {
                                for (int i7 = 0; i7 < 4; i7++) {
                                    PointF pointF6 = pointFArr3[i7];
                                    PointF pointF7 = pointFArr[i7];
                                    pointF6.set(pointF7.x, pointF7.y);
                                }
                            }
                            jd1Var.Q = elapsedRealtime;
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
                    jd1Var.Q = elapsedRealtime;
                }
                jd1Var.fragmentView.invalidate();
                break;
            case 13:
                jd1 jd1Var2 = (jd1) obj2;
                String str = (String) obj;
                id1 id1Var = jd1Var2.R;
                if (id1Var != null) {
                    id1Var.t(str);
                }
                if (jd1Var2.b0 != 3) {
                    jd1Var2.finishFragment();
                    break;
                }
                break;
            case 14:
                jd1 jd1Var3 = (jd1) obj2;
                xv7 xv7Var = (xv7) obj;
                jd1Var3.h.setText(xv7Var.p);
                jd1Var3.h.animate().setDuration(200L).alpha(1.0f).setInterpolator(d93.f).start();
                id1 id1Var2 = jd1Var3.R;
                if (id1Var2 != null) {
                    id1Var2.C0(xv7Var);
                }
                an.i3(new bd1(jd1Var3, (byte) 4), 1200L);
                break;
            case 15:
                ((CameraView) obj2).lambda$createCamera$8((CameraView.CameraGLThread) obj);
                break;
            case 16:
                ((CameraView) obj2).lambda$enableDualInternal$1((Handler) obj);
                break;
            case 17:
                ((re1) obj2).removeView((ns5) obj);
                break;
            case 18:
                ef1 ef1Var = (ef1) obj2;
                jf1 jf1Var = (jf1) obj;
                ef1Var.b.u();
                if (jf1Var.getParent() != null) {
                    ef1Var.a.K0(jf1Var);
                    break;
                }
                break;
            case 19:
                CarResultStub.lambda$notifyResults$1((Map.Entry) obj2, obj);
                break;
            case 20:
                ((uh1) obj2).o0((String) obj);
                break;
            case 21:
                ui1 ui1Var = (ui1) obj2;
                ui1Var.getClass();
                x51.b0(ui1Var).Q(R.raw.ic_ban, 36, an.X2(qo6.a0(null, null, 2131745618, zfe.k((TLRPC.User) obj, true)))).k(false);
                ui1Var.h1();
                break;
            case 22:
                ui1 ui1Var2 = (ui1) obj2;
                TLObject tLObject2 = (TLObject) obj;
                ui1Var2.getClass();
                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                    sw2.v(null, 2131752403, x51.b0(ui1Var2), R.raw.msg_antispam, 36);
                    break;
                } else {
                    sw2.v(null, 2131743328, tLObject2 instanceof TLRPC.TL_boolFalse ? x51.b0(ui1Var2) : x51.b0(ui1Var2), R.raw.error, 36);
                    break;
                }
            case 23:
                lj1 lj1Var = (lj1) obj2;
                lj1Var.getMessagesController().N3(null, (TLRPC.User) obj, null, lj1Var.getClassGuid(), null, false, false);
                break;
            case 24:
                ((lj1) obj2).presentFragment(rx1.ra(((j2c) obj).bot_id));
                break;
            case 25:
                rj1 rj1Var = (rj1) obj2;
                rj1Var.d = (opc) obj;
                rj1Var.L.animate().cancel();
                rj1Var.L.animate().alpha(0.0f).setDuration(100L).setStartDelay(0L).setListener(new k01(rj1Var, (byte) 7));
                rj1Var.d(true);
                rj1Var.c(null);
                break;
            case 26:
                uk1 uk1Var = (uk1) obj2;
                uk1Var.getClass();
                uk1Var.presentFragment(elb.m0((TLRPC.Chat) obj, true));
                break;
            case 27:
                List list = (List) obj;
                sk1 sk1Var = ((rk1) obj2).b;
                int i9 = sk1Var.a;
                esd esdVar = sk1Var.d;
                ArrayList arrayList4 = sk1Var.c;
                if (list != null && !list.isEmpty()) {
                    sk1Var.n = true;
                    arrayList4.clear();
                    arrayList4.add(0, new si2((b64) list.get(0)));
                    if (sk1Var.w != null && sk1Var.f) {
                        arrayList4.add(0, new si2(b64.a(i9)));
                    }
                    krd krdVar = sk1Var.b;
                    int a = krdVar != null ? krdVar.a() : ord.I.o();
                    for (int i10 = 1; i10 < list.size(); i10++) {
                        b64 b64Var = (b64) list.get(i10);
                        si2 si2Var = new si2(b64Var);
                        b64Var.n(i9);
                        si2Var.c = a;
                        arrayList4.add(si2Var);
                    }
                    for (int i11 = 0; i11 < arrayList4.size(); i11++) {
                        si2 si2Var2 = (si2) arrayList4.get(i11);
                        boolean z = TextUtils.equals(sk1Var.s, si2Var2.a()) || (TextUtils.isEmpty(sk1Var.s) && si2Var2.a.a);
                        si2Var2.d = z;
                        if (z) {
                            i = i11;
                        }
                    }
                    qk1 qk1Var = sk1Var.h;
                    if (qk1Var != null) {
                        qk1Var.f();
                    }
                    esdVar.animate().alpha(1.0f).setDuration(150L).start();
                    boolean z2 = sk1Var.n;
                    it4 it4Var = sk1Var.e;
                    if (z2) {
                        an.Y3(it4Var, false, 1.0f, true, true);
                    } else {
                        an.Y3(it4Var, true, 1.0f, true, true);
                    }
                    if (i >= 0 && (esdVar.getLayoutManager() instanceof xh6)) {
                        ((xh6) esdVar.getLayoutManager()).g1(i, (an.q.x - an.M(83.0f)) / 2);
                        break;
                    }
                }
                break;
            case 28:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                ((fl1) obj2).n0 = tL_error == null || !tL_error.text.equals("CHANNELS_ADMIN_PUBLIC_TOO_MUCH");
                break;
            default:
                fl1 fl1Var = (fl1) obj2;
                TLObject tLObject3 = (TLObject) obj;
                ArrayList arrayList5 = fl1Var.j0;
                fl1Var.h0 = false;
                if (tLObject3 != null && fl1Var.getParentActivity() != null) {
                    for (int i12 = 0; i12 < arrayList5.size(); i12++) {
                        fl1Var.P.removeView((View) arrayList5.get(i12));
                    }
                    arrayList5.clear();
                    hlc hlcVar = (hlc) tLObject3;
                    int i13 = 0;
                    while (i13 < hlcVar.chats.size()) {
                        nb nbVar = new nb(fl1Var.getParentActivity(), new yk1(fl1Var, b2), false, 0);
                        nbVar.a(hlcVar.chats.get(i13), i13 == hlcVar.chats.size() - 1);
                        arrayList5.add(nbVar);
                        fl1Var.P.addView(nbVar, tzg.o(-1, 72));
                        i13++;
                    }
                    fl1Var.u0();
                    break;
                }
                break;
        }
    }
}
