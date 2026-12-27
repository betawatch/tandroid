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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a31 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ a31(Object obj, Object obj2, byte b) {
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
                ((h21) obj2).b((g21) obj);
                break;
            case 1:
                ArrayList arrayList = (ArrayList) obj2;
                LongSparseArray longSparseArray = (LongSparseArray) obj;
                p0g.c.addAll(0, arrayList);
                for (int i2 = 0; i2 < longSparseArray.size(); i2++) {
                    p0g.d.put(longSparseArray.keyAt(i2), (g31) longSparseArray.valueAt(i2));
                }
                p0g.b = true;
                p0g.a = false;
                ArrayList arrayList2 = p0g.e;
                if (arrayList2 != null) {
                    int size = arrayList2.size();
                    while (b2 < size) {
                        ((ege) arrayList2.get(b2)).a(arrayList);
                        b2++;
                    }
                    p0g.e = null;
                    break;
                }
                break;
            case 2:
                p51 p51Var = (p51) obj2;
                CharSequence charSequence = (CharSequence) obj;
                p51Var.o = true;
                t41 t41Var = p51Var.e;
                if (t41Var instanceof u41) {
                    u41 u41Var = (u41) t41Var;
                    u41Var.b.setText(charSequence);
                    an.U3(u41Var.d, false, false);
                    an.U3(u41Var.b, true, false);
                }
                p51Var.i(true);
                break;
            case 3:
                boolean[] zArr = (boolean[]) obj2;
                yi2 yi2Var = (yi2) obj;
                if (!zArr[0]) {
                    zArr[0] = true;
                    yi2Var.run();
                    break;
                }
                break;
            case 4:
                r61 r61Var = (r61) obj2;
                TLObject tLObject = (TLObject) obj;
                r61Var.e = false;
                rfc rfcVar = tLObject instanceof rfc ? (rfc) tLObject : null;
                r61Var.c = rfcVar;
                if (rfcVar != null) {
                    wp7.w1(r61Var.a).q4(r61Var.c.users, false);
                }
                r61Var.b = System.currentTimeMillis();
                r61Var.f = true;
                r61Var.d();
                break;
            case 5:
                y71 y71Var = (y71) obj2;
                qz0 qz0Var = (qz0) obj;
                int i3 = y71Var.M - 1;
                y71Var.M = i3;
                y71Var.c(i3, true);
                if (y71Var.M > 0) {
                    an.i3(y71Var.N, 1000L);
                    break;
                } else {
                    y71Var.setClickable(true);
                    qz0Var.run();
                    break;
                }
            case 6:
                z81 z81Var = (z81) obj2;
                q81 q81Var = (q81) obj;
                ArrayList arrayList3 = z81Var.c;
                int i4 = 0;
                while (true) {
                    if (i4 >= arrayList3.size()) {
                        i4 = 0;
                    } else if (((y81) arrayList3.get(i4)).c == null || ((y81) arrayList3.get(i4)).c.a != q81Var.a) {
                        i4++;
                    }
                }
                qo9 N = z81Var.b.N(i4);
                if (N != null) {
                    View view = N.a;
                    fa6 fa6Var = new fa6(z81Var, z81Var.getParentActivity());
                    fa6Var.h(true);
                    fa6Var.setParentWindow(dl.N(z81Var, fa6Var, view, view.getMeasuredWidth() / 2.0f, view.getMeasuredHeight() / 2.0f));
                    fa6Var.setCallback(new w81(z81Var, q81Var, b2));
                    break;
                }
                break;
            case 7:
                ((w91) obj2).x0((df) obj);
                break;
            case 8:
                ze9 ze9Var = new ze9((Context) obj2, oo6.M0(2131748812, null), ((String[]) obj)[0], oo6.M0(2131746073, null), false);
                ze9Var.z0();
                ze9Var.show();
                break;
            case 9:
                ((ub1) obj2).b.l0(((TLRPC.Message) w50.g(1, ((cc1) obj).c)).id, 100);
                break;
            case 10:
                ((CameraController) obj2).lambda$initCamera$2((Runnable) obj);
                break;
            case 11:
                CameraController.lambda$stopVideoRecording$16((Camera) obj2, (CameraSession) obj);
                break;
            case 12:
                id1 id1Var = (id1) obj2;
                fa7 fa7Var = (fa7) obj;
                RectF rectF = (RectF) fa7Var.c;
                PointF[] pointFArr = (PointF[]) fa7Var.d;
                RectF rectF2 = id1Var.O;
                PointF[] pointFArr2 = id1Var.K;
                RectF rectF3 = id1Var.P;
                PointF[] pointFArr3 = id1Var.L;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                long j = id1Var.Q;
                if (j == 0) {
                    id1Var.Q = elapsedRealtime - 75;
                    rectF3.set(rectF);
                    rectF2.set(rectF);
                    if (pointFArr == null) {
                        id1.q0(rectF, pointFArr2);
                        id1.q0(rectF, pointFArr3);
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
                                id1.q0(rectF3, pointFArr3);
                            } else {
                                for (int i7 = 0; i7 < 4; i7++) {
                                    PointF pointF6 = pointFArr3[i7];
                                    PointF pointF7 = pointFArr[i7];
                                    pointF6.set(pointF7.x, pointF7.y);
                                }
                            }
                            id1Var.Q = elapsedRealtime;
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
                    id1Var.Q = elapsedRealtime;
                }
                id1Var.fragmentView.invalidate();
                break;
            case 13:
                id1 id1Var2 = (id1) obj2;
                String str = (String) obj;
                hd1 hd1Var = id1Var2.R;
                if (hd1Var != null) {
                    hd1Var.t(str);
                }
                if (id1Var2.b0 != 3) {
                    id1Var2.finishFragment();
                    break;
                }
                break;
            case 14:
                id1 id1Var3 = (id1) obj2;
                jv7 jv7Var = (jv7) obj;
                id1Var3.h.setText(jv7Var.p);
                id1Var3.h.animate().setDuration(200L).alpha(1.0f).setInterpolator(c93.f).start();
                hd1 hd1Var2 = id1Var3.R;
                if (hd1Var2 != null) {
                    hd1Var2.B0(jv7Var);
                }
                an.i3(new ad1(id1Var3, (byte) 4), 1200L);
                break;
            case 15:
                ((CameraView) obj2).lambda$createCamera$8((CameraView.CameraGLThread) obj);
                break;
            case 16:
                ((CameraView) obj2).lambda$enableDualInternal$1((Handler) obj);
                break;
            case 17:
                ((qe1) obj2).removeView((ls5) obj);
                break;
            case 18:
                df1 df1Var = (df1) obj2;
                if1 if1Var = (if1) obj;
                df1Var.b.u();
                if (if1Var.getParent() != null) {
                    df1Var.a.J0(if1Var);
                    break;
                }
                break;
            case 19:
                CarResultStub.lambda$notifyResults$1((Map.Entry) obj2, obj);
                break;
            case 20:
                ((th1) obj2).o0((String) obj);
                break;
            case 21:
                ti1 ti1Var = (ti1) obj2;
                ti1Var.getClass();
                w51.b0(ti1Var).Q(R.raw.ic_ban, 36, an.X2(oo6.a0(null, null, 2131745618, nee.k((TLRPC.User) obj, true)))).k(false);
                ti1Var.h1();
                break;
            case 22:
                ti1 ti1Var2 = (ti1) obj2;
                TLObject tLObject2 = (TLObject) obj;
                ti1Var2.getClass();
                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                    rw2.v(null, 2131752403, w51.b0(ti1Var2), R.raw.msg_antispam, 36);
                    break;
                } else {
                    rw2.v(null, 2131743328, tLObject2 instanceof TLRPC.TL_boolFalse ? w51.b0(ti1Var2) : w51.b0(ti1Var2), R.raw.error, 36);
                    break;
                }
            case 23:
                kj1 kj1Var = (kj1) obj2;
                kj1Var.getMessagesController().N3(null, (TLRPC.User) obj, null, kj1Var.getClassGuid(), null, false, false);
                break;
            case 24:
                ((kj1) obj2).presentFragment(qx1.ra(((c1c) obj).bot_id));
                break;
            case 25:
                qj1 qj1Var = (qj1) obj2;
                qj1Var.d = (goc) obj;
                qj1Var.L.animate().cancel();
                qj1Var.L.animate().alpha(0.0f).setDuration(100L).setStartDelay(0L).setListener(new k01(qj1Var, (byte) 7));
                qj1Var.d(true);
                qj1Var.c(null);
                break;
            case 26:
                tk1 tk1Var = (tk1) obj2;
                tk1Var.getClass();
                tk1Var.presentFragment(fkb.m0((TLRPC.Chat) obj, true));
                break;
            case 27:
                List list = (List) obj;
                rk1 rk1Var = ((qk1) obj2).b;
                int i9 = rk1Var.a;
                vqd vqdVar = rk1Var.d;
                ArrayList arrayList4 = rk1Var.c;
                if (list != null && !list.isEmpty()) {
                    rk1Var.n = true;
                    arrayList4.clear();
                    arrayList4.add(0, new ri2((a64) list.get(0)));
                    if (rk1Var.w != null && rk1Var.f) {
                        arrayList4.add(0, new ri2(a64.a(i9)));
                    }
                    bqd bqdVar = rk1Var.b;
                    int a = bqdVar != null ? bqdVar.a() : fqd.I.o();
                    for (int i10 = 1; i10 < list.size(); i10++) {
                        a64 a64Var = (a64) list.get(i10);
                        ri2 ri2Var = new ri2(a64Var);
                        a64Var.n(i9);
                        ri2Var.c = a;
                        arrayList4.add(ri2Var);
                    }
                    for (int i11 = 0; i11 < arrayList4.size(); i11++) {
                        ri2 ri2Var2 = (ri2) arrayList4.get(i11);
                        boolean z = TextUtils.equals(rk1Var.s, ri2Var2.a()) || (TextUtils.isEmpty(rk1Var.s) && ri2Var2.a.a);
                        ri2Var2.d = z;
                        if (z) {
                            i = i11;
                        }
                    }
                    pk1 pk1Var = rk1Var.h;
                    if (pk1Var != null) {
                        pk1Var.f();
                    }
                    vqdVar.animate().alpha(1.0f).setDuration(150L).start();
                    boolean z2 = rk1Var.n;
                    ht4 ht4Var = rk1Var.e;
                    if (z2) {
                        an.Y3(ht4Var, false, 1.0f, true, true);
                    } else {
                        an.Y3(ht4Var, true, 1.0f, true, true);
                    }
                    if (i >= 0 && (vqdVar.getLayoutManager() instanceof vh6)) {
                        ((vh6) vqdVar.getLayoutManager()).g1(i, (an.q.x - an.M(83.0f)) / 2);
                        break;
                    }
                }
                break;
            case 28:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                ((el1) obj2).n0 = tL_error == null || !tL_error.text.equals("CHANNELS_ADMIN_PUBLIC_TOO_MUCH");
                break;
            default:
                el1 el1Var = (el1) obj2;
                TLObject tLObject3 = (TLObject) obj;
                ArrayList arrayList5 = el1Var.j0;
                el1Var.h0 = false;
                if (tLObject3 != null && el1Var.getParentActivity() != null) {
                    for (int i12 = 0; i12 < arrayList5.size(); i12++) {
                        el1Var.P.removeView((View) arrayList5.get(i12));
                    }
                    arrayList5.clear();
                    zjc zjcVar = (zjc) tLObject3;
                    int i13 = 0;
                    while (i13 < zjcVar.chats.size()) {
                        nb nbVar = new nb(el1Var.getParentActivity(), new xk1(el1Var, b2), false, 0);
                        nbVar.a(zjcVar.chats.get(i13), i13 == zjcVar.chats.size() - 1);
                        arrayList5.add(nbVar);
                        el1Var.P.addView(nbVar, hyg.o(-1, 72));
                        i13++;
                    }
                    el1Var.u0();
                    break;
                }
                break;
        }
    }
}
