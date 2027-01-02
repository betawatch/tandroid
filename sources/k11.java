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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class k11 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ k11(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0305  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0309 A[ADDED_TO_REGION, LOOP:4: B:134:0x0309->B:135:0x030b, LOOP_START, PHI: r9
      0x0309: PHI (r9v3 int) = (r9v9 int), (r9v4 int) binds: [B:131:0x0303, B:135:0x030b] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((r01) obj2).b((q01) obj);
                break;
            case 1:
                ArrayList arrayList = (ArrayList) obj2;
                LongSparseArray longSparseArray = (LongSparseArray) obj;
                j4h.c.addAll(0, arrayList);
                for (int i = 0; i < longSparseArray.size(); i++) {
                    j4h.d.put(longSparseArray.keyAt(i), (p11) longSparseArray.valueAt(i));
                }
                j4h.b = true;
                j4h.a = false;
                ArrayList arrayList2 = j4h.e;
                if (arrayList2 != null) {
                    int size = arrayList2.size();
                    while (b2 < size) {
                        ((xjf) arrayList2.get(b2)).a(arrayList);
                        b2++;
                    }
                    j4h.e = null;
                    break;
                }
                break;
            case 2:
                w31 w31Var = (w31) obj2;
                CharSequence charSequence = (CharSequence) obj;
                w31Var.o = true;
                c31 c31Var = w31Var.e;
                if (c31Var instanceof d31) {
                    d31 d31Var = (d31) c31Var;
                    d31Var.b.setText(charSequence);
                    pm.U3(d31Var.d, false, false);
                    pm.U3(d31Var.b, true, false);
                }
                w31Var.i(true);
                break;
            case 3:
                boolean[] zArr = (boolean[]) obj2;
                ge2 ge2Var = (ge2) obj;
                if (!zArr[0]) {
                    zArr[0] = true;
                    ge2Var.run();
                    break;
                }
                break;
            case 4:
                y41 y41Var = (y41) obj2;
                TLObject tLObject = (TLObject) obj;
                y41Var.e = false;
                ded dedVar = tLObject instanceof ded ? (ded) tLObject : null;
                y41Var.c = dedVar;
                if (dedVar != null) {
                    rd7.w1(y41Var.a).o4(y41Var.c.users, false);
                }
                y41Var.b = System.currentTimeMillis();
                y41Var.f = true;
                y41Var.d();
                break;
            case 5:
                e61 e61Var = (e61) obj2;
                ay0 ay0Var = (ay0) obj;
                int i2 = e61Var.M - 1;
                e61Var.M = i2;
                e61Var.c(i2, true);
                if (e61Var.M > 0) {
                    pm.i3(e61Var.N, 1000L);
                    break;
                } else {
                    e61Var.setClickable(true);
                    ay0Var.run();
                    break;
                }
            case 6:
                e71 e71Var = (e71) obj2;
                w61 w61Var = (w61) obj;
                ArrayList arrayList3 = e71Var.c;
                int i3 = 0;
                while (true) {
                    if (i3 >= arrayList3.size()) {
                        i3 = 0;
                    } else if (((d71) arrayList3.get(i3)).c == null || ((d71) arrayList3.get(i3)).c.a != w61Var.a) {
                        i3++;
                    }
                }
                z89 N = e71Var.b.N(i3);
                if (N != null) {
                    View view = N.a;
                    yy5 yy5Var = new yy5(e71Var, e71Var.getParentActivity());
                    yy5Var.h(true);
                    yy5Var.setParentWindow(sk.N(e71Var, yy5Var, view, view.getMeasuredWidth() / 2.0f, view.getMeasuredHeight() / 2.0f));
                    yy5Var.setCallback(new c71(e71Var, w61Var, b2));
                    break;
                }
                break;
            case 7:
                ((b81) obj2).x0((bf) obj);
                break;
            case 8:
                a09 a09Var = new a09((Context) obj2, md6.M0(2131748812, null), ((String[]) obj)[0], md6.M0(2131746040, null), false);
                a09Var.z0();
                a09Var.show();
                break;
            case 9:
                ((fa1) ((x91) obj2).c).j0(((a9c) b50.g(1, ((ca1) obj).c)).id, 100);
                break;
            case 10:
                ((CameraController) obj2).lambda$initCamera$2((Runnable) obj);
                break;
            case 11:
                CameraController.lambda$stopVideoRecording$16((Camera) obj2, (CameraSession) obj);
                break;
            case 12:
                hb1 hb1Var = (hb1) obj2;
                yy6 yy6Var = (yy6) obj;
                RectF rectF = (RectF) yy6Var.c;
                PointF[] pointFArr = (PointF[]) yy6Var.d;
                RectF rectF2 = hb1Var.O;
                PointF[] pointFArr2 = hb1Var.K;
                RectF rectF3 = hb1Var.P;
                PointF[] pointFArr3 = hb1Var.L;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                long j = hb1Var.Q;
                if (j == 0) {
                    hb1Var.Q = elapsedRealtime - 75;
                    rectF3.set(rectF);
                    rectF2.set(rectF);
                    if (pointFArr == null) {
                        hb1.p0(rectF, pointFArr2);
                        hb1.p0(rectF, pointFArr3);
                    } else {
                        for (int i4 = 0; i4 < 4; i4++) {
                            PointF pointF = pointFArr2[i4];
                            PointF pointF2 = pointFArr[i4];
                            pointF.set(pointF2.x, pointF2.y);
                            PointF pointF3 = pointFArr3[i4];
                            PointF pointF4 = pointFArr[i4];
                            pointF3.set(pointF4.x, pointF4.y);
                        }
                    }
                } else {
                    if (rectF2 != null) {
                        long j2 = elapsedRealtime - j;
                        if (j2 < 75) {
                            float min = Math.min(1.0f, Math.max(0.0f, j2 / 75.0f));
                            pm.Z1(min, rectF2, rectF3, rectF2);
                            for (int i5 = 0; i5 < 4; i5++) {
                                PointF pointF5 = pointFArr2[i5];
                                pointF5.set(pm.V1(pointF5.x, pointFArr3[i5].x, min), pm.V1(pointFArr2[i5].y, pointFArr3[i5].y, min));
                            }
                            rectF3.set(rectF);
                            if (pointFArr != null) {
                                hb1.p0(rectF3, pointFArr3);
                            } else {
                                for (int i6 = 0; i6 < 4; i6++) {
                                    PointF pointF6 = pointFArr3[i6];
                                    PointF pointF7 = pointFArr[i6];
                                    pointF6.set(pointF7.x, pointF7.y);
                                }
                            }
                            hb1Var.Q = elapsedRealtime;
                        }
                    }
                    rectF2.set(rectF3);
                    for (int i7 = 0; i7 < 4; i7++) {
                        PointF pointF8 = pointFArr2[i7];
                        PointF pointF9 = pointFArr3[i7];
                        pointF8.set(pointF9.x, pointF9.y);
                    }
                    rectF3.set(rectF);
                    if (pointFArr != null) {
                    }
                    hb1Var.Q = elapsedRealtime;
                }
                hb1Var.fragmentView.invalidate();
                break;
            case 13:
                hb1 hb1Var2 = (hb1) obj2;
                String str = (String) obj;
                gb1 gb1Var = hb1Var2.R;
                if (gb1Var != null) {
                    gb1Var.J(str);
                }
                if (hb1Var2.b0 != 3) {
                    hb1Var2.finishFragment();
                    break;
                }
                break;
            case 14:
                hb1 hb1Var3 = (hb1) obj2;
                dj7 dj7Var = (dj7) obj;
                hb1Var3.h.setText(dj7Var.p);
                hb1Var3.h.animate().setDuration(200L).alpha(1.0f).setInterpolator(q33.f).start();
                gb1 gb1Var2 = hb1Var3.R;
                if (gb1Var2 != null) {
                    gb1Var2.d1(dj7Var);
                }
                pm.i3(new za1(hb1Var3, (byte) 4), 1200L);
                break;
            case 15:
                ((CameraView) obj2).lambda$createCamera$8((CameraView.CameraGLThread) obj);
                break;
            case 16:
                ((CameraView) obj2).lambda$enableDualInternal$1((Handler) obj);
                break;
            case 17:
                ((oc1) obj2).removeView((yh5) obj);
                break;
            case 18:
                bd1 bd1Var = (bd1) obj2;
                gd1 gd1Var = (gd1) obj;
                bd1Var.b.z();
                if (gd1Var.getParent() != null) {
                    bd1Var.a.R(gd1Var);
                    break;
                }
                break;
            case 19:
                CarResultStub.lambda$notifyResults$1((Map.Entry) obj2, obj);
                break;
            case 20:
                ((sf1) obj2).m0((String) obj);
                break;
            case 21:
                pg1 pg1Var = (pg1) obj2;
                pg1Var.getClass();
                d41.b0(pg1Var).Q(R.raw.ic_ban, 36, pm.X2(md6.a0(null, null, 2131745585, hif.k((w8d) obj, true)))).k(false);
                pg1Var.h1();
                break;
            case 22:
                pg1 pg1Var2 = (pg1) obj2;
                TLObject tLObject2 = (TLObject) obj;
                pg1Var2.getClass();
                if (dja.b(xfb.b, tLObject2)) {
                    sr2.u(null, 2131752403, d41.b0(pg1Var2), R.raw.msg_antispam, 36);
                    break;
                } else {
                    sr2.u(null, 2131743230, dja.b(xfb.a, tLObject2) ? d41.b0(pg1Var2) : d41.b0(pg1Var2), R.raw.error, 36);
                    break;
                }
            case 23:
                ((gh1) obj2).presentFragment(ku1.ra(((opb) obj).bot_id));
                break;
            case 24:
                gh1 gh1Var = (gh1) obj2;
                gh1Var.getMessagesController().L3(null, (w8d) obj, null, gh1Var.getClassGuid(), null, false, false);
                break;
            case 25:
                mh1 mh1Var = (mh1) obj2;
                mh1Var.d = (usd) obj;
                mh1Var.L.animate().cancel();
                mh1Var.L.animate().alpha(0.0f).setDuration(100L).setStartDelay(0L).setListener(new cz0(mh1Var, (byte) 6));
                mh1Var.d(true);
                mh1Var.c(null);
                break;
            case 26:
                mi1 mi1Var = (mi1) obj2;
                mi1Var.getClass();
                mi1Var.presentFragment(tza.k0(true, (jlb) obj));
                break;
            case 27:
                List list = (List) obj;
                ki1 ki1Var = (ki1) ((pe) obj2).c;
                int i8 = ki1Var.a;
                tve tveVar = ki1Var.d;
                ArrayList arrayList4 = ki1Var.c;
                if (list != null && !list.isEmpty()) {
                    ki1Var.n = true;
                    arrayList4.clear();
                    arrayList4.add(0, new ae2((oz3) list.get(0)));
                    if (ki1Var.w != null && ki1Var.f) {
                        arrayList4.add(0, new ae2(oz3.a(i8)));
                    }
                    ave aveVar = ki1Var.b;
                    int a = aveVar != null ? aveVar.a() : eve.I.o();
                    for (int i9 = 1; i9 < list.size(); i9++) {
                        oz3 oz3Var = (oz3) list.get(i9);
                        ae2 ae2Var = new ae2(oz3Var);
                        oz3Var.n(i8);
                        ae2Var.c = a;
                        arrayList4.add(ae2Var);
                    }
                    int i10 = -1;
                    for (int i11 = 0; i11 < arrayList4.size(); i11++) {
                        ae2 ae2Var2 = (ae2) arrayList4.get(i11);
                        boolean z = TextUtils.equals(ki1Var.s, ae2Var2.a()) || (TextUtils.isEmpty(ki1Var.s) && ae2Var2.a.a);
                        ae2Var2.d = z;
                        if (z) {
                            i10 = i11;
                        }
                    }
                    ji1 ji1Var = ki1Var.h;
                    if (ji1Var != null) {
                        ji1Var.f();
                    }
                    tveVar.animate().alpha(1.0f).setDuration(150L).start();
                    boolean z2 = ki1Var.n;
                    fl4 fl4Var = ki1Var.e;
                    if (z2) {
                        pm.Y3(fl4Var, false, 1.0f, true, true);
                    } else {
                        pm.Y3(fl4Var, true, 1.0f, true, true);
                    }
                    if (i10 >= 0 && (tveVar.getLayoutManager() instanceof h66)) {
                        ((h66) tveVar.getLayoutManager()).g1(i10, (pm.q.x - pm.M(83.0f)) / 2);
                        break;
                    }
                }
                break;
            case 28:
                bvb bvbVar = (bvb) obj;
                ((xi1) obj2).n0 = bvbVar == null || !bvbVar.text.equals("CHANNELS_ADMIN_PUBLIC_TOO_MUCH");
                break;
            default:
                ((xi1) obj2).j0((String) obj);
                break;
        }
    }
}
