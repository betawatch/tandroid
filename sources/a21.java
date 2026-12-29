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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class a21 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ a21(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0368  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x036c A[ADDED_TO_REGION, LOOP:6: B:156:0x036c->B:157:0x036e, LOOP_START, PHI: r10
      0x036c: PHI (r10v3 int) = (r10v9 int), (r10v4 int) binds: [B:153:0x0366, B:157:0x036e] A[DONT_GENERATE, DONT_INLINE]] */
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
                ((h11) obj2).b((g11) obj);
                break;
            case 1:
                ArrayList arrayList = (ArrayList) obj2;
                LongSparseArray longSparseArray = (LongSparseArray) obj;
                kwg.c.addAll(0, arrayList);
                for (int i2 = 0; i2 < longSparseArray.size(); i2++) {
                    kwg.d.put(longSparseArray.keyAt(i2), (g21) longSparseArray.valueAt(i2));
                }
                kwg.b = true;
                kwg.a = false;
                ArrayList arrayList2 = kwg.e;
                if (arrayList2 != null) {
                    int size = arrayList2.size();
                    while (b2 < size) {
                        ((ubf) arrayList2.get(b2)).a(arrayList);
                        b2++;
                    }
                    kwg.e = null;
                    break;
                }
                break;
            case 2:
                o41 o41Var = (o41) obj2;
                CharSequence charSequence = (CharSequence) obj;
                o41Var.o = true;
                t31 t31Var = o41Var.e;
                if (t31Var instanceof u31) {
                    u31 u31Var = (u31) t31Var;
                    u31Var.b.setText(charSequence);
                    nm.U3(u31Var.d, false, false);
                    nm.U3(u31Var.b, true, false);
                }
                o41Var.i(true);
                break;
            case 3:
                boolean[] zArr = (boolean[]) obj2;
                og2 og2Var = (og2) obj;
                if (!zArr[0]) {
                    zArr[0] = true;
                    og2Var.run();
                    break;
                }
                break;
            case 4:
                q51 q51Var = (q51) obj2;
                TLObject tLObject = (TLObject) obj;
                q51Var.e = false;
                y5d y5dVar = tLObject instanceof y5d ? (y5d) tLObject : null;
                q51Var.c = y5dVar;
                if (y5dVar != null) {
                    mk7.w1(q51Var.a).o4(q51Var.c.users, false);
                }
                q51Var.b = System.currentTimeMillis();
                q51Var.f = true;
                q51Var.d();
                break;
            case 5:
                w61 w61Var = (w61) obj2;
                qy0 qy0Var = (qy0) obj;
                int i3 = w61Var.M - 1;
                w61Var.M = i3;
                w61Var.c(i3, true);
                if (w61Var.M > 0) {
                    nm.i3(w61Var.N, 1000L);
                    break;
                } else {
                    w61Var.setClickable(true);
                    qy0Var.run();
                    break;
                }
            case 6:
                w71 w71Var = (w71) obj2;
                o71 o71Var = (o71) obj;
                ArrayList arrayList3 = w71Var.c;
                int i4 = 0;
                while (true) {
                    if (i4 >= arrayList3.size()) {
                        i4 = 0;
                    } else if (((v71) arrayList3.get(i4)).c == null || ((v71) arrayList3.get(i4)).c.a != o71Var.a) {
                        i4++;
                    }
                }
                ci9 N = w71Var.b.N(i4);
                if (N != null) {
                    View view = N.a;
                    l46 l46Var = new l46(w71Var, w71Var.getParentActivity());
                    l46Var.h(true);
                    l46Var.setParentWindow(qk.N(w71Var, l46Var, view, view.getMeasuredWidth() / 2.0f, view.getMeasuredHeight() / 2.0f));
                    l46Var.setCallback(new u71(w71Var, o71Var, b2));
                    break;
                }
                break;
            case 7:
                ((t81) obj2).x0((ze) obj);
                break;
            case 8:
                s89 s89Var = new s89((Context) obj2, fj6.M0(2131748812, null), ((String[]) obj)[0], fj6.M0(2131746040, null), false);
                s89Var.z0();
                s89Var.show();
                break;
            case 9:
                ((ra1) obj2).b.l0(((TLRPC.Message) h50.g(1, ((xa1) obj).c)).id, 100);
                break;
            case 10:
                ((CameraController) obj2).lambda$initCamera$2((Runnable) obj);
                break;
            case 11:
                CameraController.lambda$stopVideoRecording$16((Camera) obj2, (CameraSession) obj);
                break;
            case 12:
                cc1 cc1Var = (cc1) obj2;
                d57 d57Var = (d57) obj;
                RectF rectF = (RectF) d57Var.c;
                PointF[] pointFArr = (PointF[]) d57Var.d;
                RectF rectF2 = cc1Var.O;
                PointF[] pointFArr2 = cc1Var.K;
                RectF rectF3 = cc1Var.P;
                PointF[] pointFArr3 = cc1Var.L;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                long j = cc1Var.Q;
                if (j == 0) {
                    cc1Var.Q = elapsedRealtime - 75;
                    rectF3.set(rectF);
                    rectF2.set(rectF);
                    if (pointFArr == null) {
                        cc1.q0(rectF, pointFArr2);
                        cc1.q0(rectF, pointFArr3);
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
                            nm.Z1(min, rectF2, rectF3, rectF2);
                            for (int i6 = 0; i6 < 4; i6++) {
                                PointF pointF5 = pointFArr2[i6];
                                pointF5.set(nm.V1(pointF5.x, pointFArr3[i6].x, min), nm.V1(pointFArr2[i6].y, pointFArr3[i6].y, min));
                            }
                            rectF3.set(rectF);
                            if (pointFArr != null) {
                                cc1.q0(rectF3, pointFArr3);
                            } else {
                                for (int i7 = 0; i7 < 4; i7++) {
                                    PointF pointF6 = pointFArr3[i7];
                                    PointF pointF7 = pointFArr[i7];
                                    pointF6.set(pointF7.x, pointF7.y);
                                }
                            }
                            cc1Var.Q = elapsedRealtime;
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
                    cc1Var.Q = elapsedRealtime;
                }
                cc1Var.fragmentView.invalidate();
                break;
            case 13:
                cc1 cc1Var2 = (cc1) obj2;
                String str = (String) obj;
                bc1 bc1Var = cc1Var2.R;
                if (bc1Var != null) {
                    bc1Var.D(str);
                }
                if (cc1Var2.b0 != 3) {
                    cc1Var2.finishFragment();
                    break;
                }
                break;
            case 14:
                cc1 cc1Var3 = (cc1) obj2;
                yp7 yp7Var = (yp7) obj;
                cc1Var3.h.setText(yp7Var.p);
                cc1Var3.h.animate().setDuration(200L).alpha(1.0f).setInterpolator(i63.f).start();
                bc1 bc1Var2 = cc1Var3.R;
                if (bc1Var2 != null) {
                    bc1Var2.N0(yp7Var);
                }
                nm.i3(new ub1(cc1Var3, (byte) 4), 1200L);
                break;
            case 15:
                ((CameraView) obj2).lambda$createCamera$8((CameraView.CameraGLThread) obj);
                break;
            case 16:
                ((CameraView) obj2).lambda$enableDualInternal$1((Handler) obj);
                break;
            case 17:
                ((jd1) obj2).removeView((an5) obj);
                break;
            case 18:
                wd1 wd1Var = (wd1) obj2;
                be1 be1Var = (be1) obj;
                wd1Var.b.A();
                if (be1Var.getParent() != null) {
                    wd1Var.a.M0(be1Var);
                    break;
                }
                break;
            case 19:
                CarResultStub.lambda$notifyResults$1((Map.Entry) obj2, obj);
                break;
            case 20:
                ((ng1) obj2).o0((String) obj);
                break;
            case 21:
                kh1 kh1Var = (kh1) obj2;
                kh1Var.getClass();
                v41.b0(kh1Var).Q(R.raw.ic_ban, 36, nm.X2(fj6.a0(null, null, 2131745585, faf.k((k2d) obj, true)))).k(false);
                kh1Var.h1();
                break;
            case 22:
                kh1 kh1Var2 = (kh1) obj2;
                TLObject tLObject2 = (TLObject) obj;
                kh1Var2.getClass();
                if (mob.d(psb.b, tLObject2)) {
                    eu2.v(null, 2131752403, v41.b0(kh1Var2), R.raw.msg_antispam, 36);
                    break;
                } else {
                    eu2.v(null, 2131743294, mob.d(psb.a, tLObject2) ? v41.b0(kh1Var2) : v41.b0(kh1Var2), R.raw.error, 36);
                    break;
                }
            case 23:
                ((bi1) obj2).presentFragment(yv1.ra(((yzb) obj).bot_id));
                break;
            case 24:
                bi1 bi1Var = (bi1) obj2;
                bi1Var.getMessagesController().L3(null, (k2d) obj, null, bi1Var.getClassGuid(), null, false, false);
                break;
            case 25:
                hi1 hi1Var = (hi1) obj2;
                hi1Var.d = (ujd) obj;
                hi1Var.L.animate().cancel();
                hi1Var.L.animate().alpha(0.0f).setDuration(100L).setStartDelay(0L).setListener(new sz0(hi1Var, (byte) 6));
                hi1Var.d(true);
                hi1Var.c(null);
                break;
            case 26:
                kj1 kj1Var = (kj1) obj2;
                kj1Var.getClass();
                kj1Var.presentFragment(sbb.m0((bxb) obj, true));
                break;
            case 27:
                List list = (List) obj;
                ij1 ij1Var = ((hj1) obj2).b;
                int i9 = ij1Var.a;
                ome omeVar = ij1Var.d;
                ArrayList arrayList4 = ij1Var.c;
                if (list != null && !list.isEmpty()) {
                    ij1Var.n = true;
                    arrayList4.clear();
                    arrayList4.add(0, new hg2((y24) list.get(0)));
                    if (ij1Var.w != null && ij1Var.f) {
                        arrayList4.add(0, new hg2(y24.a(i9)));
                    }
                    ule uleVar = ij1Var.b;
                    int a = uleVar != null ? uleVar.a() : yle.I.o();
                    for (int i10 = 1; i10 < list.size(); i10++) {
                        y24 y24Var = (y24) list.get(i10);
                        hg2 hg2Var = new hg2(y24Var);
                        y24Var.n(i9);
                        hg2Var.c = a;
                        arrayList4.add(hg2Var);
                    }
                    for (int i11 = 0; i11 < arrayList4.size(); i11++) {
                        hg2 hg2Var2 = (hg2) arrayList4.get(i11);
                        boolean z = TextUtils.equals(ij1Var.s, hg2Var2.a()) || (TextUtils.isEmpty(ij1Var.s) && hg2Var2.a.a);
                        hg2Var2.d = z;
                        if (z) {
                            i = i11;
                        }
                    }
                    gj1 gj1Var = ij1Var.h;
                    if (gj1Var != null) {
                        gj1Var.f();
                    }
                    omeVar.animate().alpha(1.0f).setDuration(150L).start();
                    boolean z2 = ij1Var.n;
                    lp4 lp4Var = ij1Var.e;
                    if (z2) {
                        nm.Y3(lp4Var, false, 1.0f, true, true);
                    } else {
                        nm.Y3(lp4Var, true, 1.0f, true, true);
                    }
                    if (i >= 0 && (omeVar.getLayoutManager() instanceof xb6)) {
                        ((xb6) omeVar.getLayoutManager()).g1(i, (nm.q.x - nm.M(83.0f)) / 2);
                        break;
                    }
                }
                break;
            case 28:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                ((vj1) obj2).n0 = tL_error == null || !tL_error.text.equals("CHANNELS_ADMIN_PUBLIC_TOO_MUCH");
                break;
            default:
                vj1 vj1Var = (vj1) obj2;
                TLObject tLObject3 = (TLObject) obj;
                ArrayList arrayList5 = vj1Var.j0;
                vj1Var.h0 = false;
                if (tLObject3 != null && vj1Var.getParentActivity() != null) {
                    for (int i12 = 0; i12 < arrayList5.size(); i12++) {
                        vj1Var.P.removeView((View) arrayList5.get(i12));
                    }
                    arrayList5.clear();
                    pdd pddVar = (pdd) tLObject3;
                    int i13 = 0;
                    while (i13 < pddVar.chats.size()) {
                        lb lbVar = new lb(vj1Var.getParentActivity(), new pj1(vj1Var, b2), false, 0);
                        lbVar.a(pddVar.chats.get(i13), i13 == pddVar.chats.size() - 1);
                        arrayList5.add(lbVar);
                        vj1Var.P.addView(lbVar, euh.o(-1, 72));
                        i13++;
                    }
                    vj1Var.u0();
                    break;
                }
                break;
        }
    }
}
