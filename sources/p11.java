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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class p11 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ p11(Object obj, Object obj2, byte b) {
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
                ((w01) obj2).b((v01) obj);
                break;
            case 1:
                ArrayList arrayList = (ArrayList) obj2;
                LongSparseArray longSparseArray = (LongSparseArray) obj;
                p4h.c.addAll(0, arrayList);
                for (int i = 0; i < longSparseArray.size(); i++) {
                    p4h.d.put(longSparseArray.keyAt(i), (u11) longSparseArray.valueAt(i));
                }
                p4h.b = true;
                p4h.a = false;
                ArrayList arrayList2 = p4h.e;
                if (arrayList2 != null) {
                    int size = arrayList2.size();
                    while (b2 < size) {
                        ((yjf) arrayList2.get(b2)).a(arrayList);
                        b2++;
                    }
                    p4h.e = null;
                    break;
                }
                break;
            case 2:
                c41 c41Var = (c41) obj2;
                CharSequence charSequence = (CharSequence) obj;
                c41Var.o = true;
                h31 h31Var = c41Var.e;
                if (h31Var instanceof i31) {
                    i31 i31Var = (i31) h31Var;
                    i31Var.b.setText(charSequence);
                    pm.U3(i31Var.d, false, false);
                    pm.U3(i31Var.b, true, false);
                }
                c41Var.i(true);
                break;
            case 3:
                boolean[] zArr = (boolean[]) obj2;
                bf2 bf2Var = (bf2) obj;
                if (!zArr[0]) {
                    zArr[0] = true;
                    bf2Var.run();
                    break;
                }
                break;
            case 4:
                e51 e51Var = (e51) obj2;
                TLObject tLObject = (TLObject) obj;
                e51Var.e = false;
                aed aedVar = tLObject instanceof aed ? (aed) tLObject : null;
                e51Var.c = aedVar;
                if (aedVar != null) {
                    gg7.w1(e51Var.a).o4(e51Var.c.users, false);
                }
                e51Var.b = System.currentTimeMillis();
                e51Var.f = true;
                e51Var.d();
                break;
            case 5:
                k61 k61Var = (k61) obj2;
                fy0 fy0Var = (fy0) obj;
                int i2 = k61Var.M - 1;
                k61Var.M = i2;
                k61Var.c(i2, true);
                if (k61Var.M > 0) {
                    pm.i3(k61Var.N, 1000L);
                    break;
                } else {
                    k61Var.setClickable(true);
                    fy0Var.run();
                    break;
                }
            case 6:
                k71 k71Var = (k71) obj2;
                c71 c71Var = (c71) obj;
                ArrayList arrayList3 = k71Var.c;
                int i3 = 0;
                while (true) {
                    if (i3 >= arrayList3.size()) {
                        i3 = 0;
                    } else if (((j71) arrayList3.get(i3)).c == null || ((j71) arrayList3.get(i3)).c.a != c71Var.a) {
                        i3++;
                    }
                }
                rc9 N = k71Var.b.N(i3);
                if (N != null) {
                    View view = N.a;
                    a16 a16Var = new a16(k71Var, k71Var.getParentActivity());
                    a16Var.h(true);
                    a16Var.setParentWindow(sk.N(k71Var, a16Var, view, view.getMeasuredWidth() / 2.0f, view.getMeasuredHeight() / 2.0f));
                    a16Var.setCallback(new i71(k71Var, c71Var, b2));
                    break;
                }
                break;
            case 7:
                ((h81) obj2).w0((bf) obj);
                break;
            case 8:
                j39 j39Var = new j39((Context) obj2, rf6.M0(2131748812, null), ((String[]) obj)[0], rf6.M0(2131746040, null), false);
                j39Var.y0();
                j39Var.show();
                break;
            case 9:
                ((la1) ((da1) obj2).c).k0(((fac) c50.g(1, ((ia1) obj).c)).id, 100);
                break;
            case 10:
                ((CameraController) obj2).lambda$initCamera$2((Runnable) obj);
                break;
            case 11:
                CameraController.lambda$stopVideoRecording$16((Camera) obj2, (CameraSession) obj);
                break;
            case 12:
                nb1 nb1Var = (nb1) obj2;
                f17 f17Var = (f17) obj;
                RectF rectF = (RectF) f17Var.c;
                PointF[] pointFArr = (PointF[]) f17Var.d;
                RectF rectF2 = nb1Var.O;
                PointF[] pointFArr2 = nb1Var.K;
                RectF rectF3 = nb1Var.P;
                PointF[] pointFArr3 = nb1Var.L;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                long j = nb1Var.Q;
                if (j == 0) {
                    nb1Var.Q = elapsedRealtime - 75;
                    rectF3.set(rectF);
                    rectF2.set(rectF);
                    if (pointFArr == null) {
                        nb1.p0(rectF, pointFArr2);
                        nb1.p0(rectF, pointFArr3);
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
                                nb1.p0(rectF3, pointFArr3);
                            } else {
                                for (int i6 = 0; i6 < 4; i6++) {
                                    PointF pointF6 = pointFArr3[i6];
                                    PointF pointF7 = pointFArr[i6];
                                    pointF6.set(pointF7.x, pointF7.y);
                                }
                            }
                            nb1Var.Q = elapsedRealtime;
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
                    nb1Var.Q = elapsedRealtime;
                }
                nb1Var.fragmentView.invalidate();
                break;
            case 13:
                nb1 nb1Var2 = (nb1) obj2;
                String str = (String) obj;
                mb1 mb1Var = nb1Var2.R;
                if (mb1Var != null) {
                    mb1Var.C(str);
                }
                if (nb1Var2.b0 != 3) {
                    nb1Var2.finishFragment();
                    break;
                }
                break;
            case 14:
                nb1 nb1Var3 = (nb1) obj2;
                sl7 sl7Var = (sl7) obj;
                nb1Var3.h.setText(sl7Var.p);
                nb1Var3.h.animate().setDuration(200L).alpha(1.0f).setInterpolator(t43.f).start();
                mb1 mb1Var2 = nb1Var3.R;
                if (mb1Var2 != null) {
                    mb1Var2.D1(sl7Var);
                }
                pm.i3(new fb1(nb1Var3, (byte) 4), 1200L);
                break;
            case 15:
                ((CameraView) obj2).lambda$createCamera$8((CameraView.CameraGLThread) obj);
                break;
            case 16:
                ((CameraView) obj2).lambda$enableDualInternal$1((Handler) obj);
                break;
            case 17:
                ((uc1) obj2).removeView((wj5) obj);
                break;
            case 18:
                hd1 hd1Var = (hd1) obj2;
                md1 md1Var = (md1) obj;
                hd1Var.b.A();
                if (md1Var.getParent() != null) {
                    hd1Var.a.v0(md1Var);
                    break;
                }
                break;
            case 19:
                CarResultStub.lambda$notifyResults$1((Map.Entry) obj2, obj);
                break;
            case 20:
                ((yf1) obj2).n0((String) obj);
                break;
            case 21:
                vg1 vg1Var = (vg1) obj2;
                vg1Var.getClass();
                j41.b0(vg1Var).Q(R.raw.ic_ban, 36, pm.X2(rf6.a0(null, null, 2131745585, iif.k((s8d) obj, true)))).k(false);
                vg1Var.h1();
                break;
            case 22:
                vg1 vg1Var2 = (vg1) obj2;
                TLObject tLObject2 = (TLObject) obj;
                vg1Var2.getClass();
                if (loa.d(flb.b, tLObject2)) {
                    os2.v(null, 2131752403, j41.b0(vg1Var2), R.raw.msg_antispam, 36);
                    break;
                } else {
                    os2.v(null, 2131743292, loa.d(flb.a, tLObject2) ? j41.b0(vg1Var2) : j41.b0(vg1Var2), R.raw.error, 36);
                    break;
                }
            case 23:
                ((mh1) obj2).presentFragment(wu1.ra(((iub) obj).bot_id));
                break;
            case 24:
                mh1 mh1Var = (mh1) obj2;
                mh1Var.getMessagesController().L3(null, (s8d) obj, null, mh1Var.getClassGuid(), null, false, false);
                break;
            case 25:
                sh1 sh1Var = (sh1) obj2;
                sh1Var.d = (osd) obj;
                sh1Var.L.animate().cancel();
                sh1Var.L.animate().alpha(0.0f).setDuration(100L).setStartDelay(0L).setListener(new hz0(sh1Var, (byte) 6));
                sh1Var.d(true);
                sh1Var.c(null);
                break;
            case 26:
                ti1 ti1Var = (ti1) obj2;
                ti1Var.getClass();
                ti1Var.presentFragment(t4b.l0(true, (iqb) obj));
                break;
            case 27:
                List list = (List) obj;
                ri1 ri1Var = (ri1) ((pe) obj2).c;
                int i8 = ri1Var.a;
                pve pveVar = ri1Var.d;
                ArrayList arrayList4 = ri1Var.c;
                if (list != null && !list.isEmpty()) {
                    ri1Var.n = true;
                    arrayList4.clear();
                    arrayList4.add(0, new ve2((e14) list.get(0)));
                    if (ri1Var.w != null && ri1Var.f) {
                        arrayList4.add(0, new ve2(e14.a(i8)));
                    }
                    wue wueVar = ri1Var.b;
                    int a = wueVar != null ? wueVar.a() : ave.I.o();
                    for (int i9 = 1; i9 < list.size(); i9++) {
                        e14 e14Var = (e14) list.get(i9);
                        ve2 ve2Var = new ve2(e14Var);
                        e14Var.n(i8);
                        ve2Var.c = a;
                        arrayList4.add(ve2Var);
                    }
                    int i10 = -1;
                    for (int i11 = 0; i11 < arrayList4.size(); i11++) {
                        ve2 ve2Var2 = (ve2) arrayList4.get(i11);
                        boolean z = TextUtils.equals(ri1Var.s, ve2Var2.a()) || (TextUtils.isEmpty(ri1Var.s) && ve2Var2.a.a);
                        ve2Var2.d = z;
                        if (z) {
                            i10 = i11;
                        }
                    }
                    qi1 qi1Var = ri1Var.h;
                    if (qi1Var != null) {
                        qi1Var.f();
                    }
                    pveVar.animate().alpha(1.0f).setDuration(150L).start();
                    boolean z2 = ri1Var.n;
                    zm4 zm4Var = ri1Var.e;
                    if (z2) {
                        pm.Y3(zm4Var, false, 1.0f, true, true);
                    } else {
                        pm.Y3(zm4Var, true, 1.0f, true, true);
                    }
                    if (i10 >= 0 && (pveVar.getLayoutManager() instanceof l86)) {
                        ((l86) pveVar.getLayoutManager()).g1(i10, (pm.q.x - pm.M(83.0f)) / 2);
                        break;
                    }
                }
                break;
            case 28:
                jxb jxbVar = (jxb) obj;
                ((ej1) obj2).n0 = jxbVar == null || !jxbVar.text.equals("CHANNELS_ADMIN_PUBLIC_TOO_MUCH");
                break;
            default:
                ((ej1) obj2).k0((String) obj);
                break;
        }
    }
}
