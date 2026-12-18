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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m21 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ m21(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0368  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x036c A[ADDED_TO_REGION, LOOP:6: B:158:0x036c->B:159:0x036e, LOOP_START, PHI: r10
      0x036c: PHI (r10v3 int) = (r10v9 int), (r10v4 int) binds: [B:155:0x0366, B:159:0x036e] A[DONT_GENERATE, DONT_INLINE]] */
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
                ArrayList arrayList = (ArrayList) obj2;
                LongSparseArray longSparseArray = (LongSparseArray) obj;
                cge.c.addAll(0, arrayList);
                for (int i2 = 0; i2 < longSparseArray.size(); i2++) {
                    cge.d.put(longSparseArray.keyAt(i2), (n21) longSparseArray.valueAt(i2));
                }
                cge.b = true;
                cge.a = false;
                ArrayList arrayList2 = cge.e;
                if (arrayList2 != null) {
                    int size = arrayList2.size();
                    while (b2 < size) {
                        ((yvc) arrayList2.get(b2)).a(arrayList);
                        b2++;
                    }
                    cge.e = null;
                    break;
                }
                break;
            case 1:
                w41 w41Var = (w41) obj2;
                CharSequence charSequence = (CharSequence) obj;
                w41Var.o = true;
                a41 a41Var = w41Var.e;
                if (a41Var instanceof b41) {
                    b41 b41Var = (b41) a41Var;
                    b41Var.b.setText(charSequence);
                    cm.S3(b41Var.d, false, false);
                    cm.S3(b41Var.b, true, false);
                }
                w41Var.i(true);
                break;
            case 2:
                boolean[] zArr = (boolean[]) obj2;
                ei2 ei2Var = (ei2) obj;
                if (!zArr[0]) {
                    zArr[0] = true;
                    ei2Var.run();
                    break;
                }
                break;
            case 3:
                y51 y51Var = (y51) obj2;
                TLObject tLObject = (TLObject) obj;
                y51Var.e = false;
                TL_account.connectedBots connectedbots = tLObject instanceof TL_account.connectedBots ? (TL_account.connectedBots) tLObject : null;
                y51Var.c = connectedbots;
                if (connectedbots != null) {
                    ep7.s1(y51Var.a).k4(y51Var.c.users, false);
                }
                y51Var.b = System.currentTimeMillis();
                y51Var.f = true;
                y51Var.d();
                break;
            case 4:
                f71 f71Var = (f71) obj2;
                wy0 wy0Var = (wy0) obj;
                int i3 = f71Var.M - 1;
                f71Var.M = i3;
                f71Var.c(i3, true);
                if (f71Var.M > 0) {
                    cm.g3(f71Var.N, 1000L);
                    break;
                } else {
                    f71Var.setClickable(true);
                    wy0Var.run();
                    break;
                }
            case 5:
                g81 g81Var = (g81) obj2;
                x71 x71Var = (x71) obj;
                ArrayList arrayList3 = g81Var.c;
                int i4 = 0;
                while (true) {
                    if (i4 >= arrayList3.size()) {
                        i4 = 0;
                    } else if (((f81) arrayList3.get(i4)).c == null || ((f81) arrayList3.get(i4)).c.a != x71Var.a) {
                        i4++;
                    }
                }
                co9 N = g81Var.b.N(i4);
                if (N != null) {
                    View view = N.a;
                    h96 h96Var = new h96(g81Var, g81Var.getParentActivity());
                    h96Var.h(true);
                    h96Var.setParentWindow(ek.N(g81Var, h96Var, view, view.getMeasuredWidth() / 2.0f, view.getMeasuredHeight() / 2.0f));
                    h96Var.setCallback(new d81(g81Var, x71Var, b2));
                    break;
                }
                break;
            case 6:
                ((c91) obj2).w0((ee) obj);
                break;
            case 7:
                ke9 ke9Var = new ke9((Context) obj2, on6.M0(2131748855, null), ((String[]) obj)[0], on6.M0(2131746115, null), false);
                ke9Var.x0();
                ke9Var.show();
                break;
            case 8:
                ((cb1) obj2).b.k0(((TLRPC.Message) y40.g(1, ((kb1) obj).c)).id, 100);
                break;
            case 9:
                ((CameraController) obj2).lambda$initCamera$2((Runnable) obj);
                break;
            case 10:
                CameraController.lambda$stopVideoRecording$16((Camera) obj2, (CameraSession) obj);
                break;
            case 11:
                qc1 qc1Var = (qc1) obj2;
                p97 p97Var = (p97) obj;
                RectF rectF = (RectF) p97Var.c;
                PointF[] pointFArr = (PointF[]) p97Var.d;
                RectF rectF2 = qc1Var.O;
                PointF[] pointFArr2 = qc1Var.K;
                RectF rectF3 = qc1Var.P;
                PointF[] pointFArr3 = qc1Var.L;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                long j = qc1Var.Q;
                if (j == 0) {
                    qc1Var.Q = elapsedRealtime - 75;
                    rectF3.set(rectF);
                    rectF2.set(rectF);
                    if (pointFArr == null) {
                        qc1.p0(rectF, pointFArr2);
                        qc1.p0(rectF, pointFArr3);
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
                            cm.Y1(min, rectF2, rectF3, rectF2);
                            for (int i6 = 0; i6 < 4; i6++) {
                                PointF pointF5 = pointFArr2[i6];
                                pointF5.set(cm.U1(pointF5.x, pointFArr3[i6].x, min), cm.U1(pointFArr2[i6].y, pointFArr3[i6].y, min));
                            }
                            rectF3.set(rectF);
                            if (pointFArr != null) {
                                qc1.p0(rectF3, pointFArr3);
                            } else {
                                for (int i7 = 0; i7 < 4; i7++) {
                                    PointF pointF6 = pointFArr3[i7];
                                    PointF pointF7 = pointFArr[i7];
                                    pointF6.set(pointF7.x, pointF7.y);
                                }
                            }
                            qc1Var.Q = elapsedRealtime;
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
                    qc1Var.Q = elapsedRealtime;
                }
                qc1Var.fragmentView.invalidate();
                break;
            case 12:
                qc1 qc1Var2 = (qc1) obj2;
                String str = (String) obj;
                pc1 pc1Var = qc1Var2.R;
                if (pc1Var != null) {
                    pc1Var.C(str);
                }
                if (qc1Var2.b0 != 3) {
                    qc1Var2.finishFragment();
                    break;
                }
                break;
            case 13:
                qc1 qc1Var3 = (qc1) obj2;
                pu7 pu7Var = (pu7) obj;
                qc1Var3.h.setText(pu7Var.p);
                qc1Var3.h.animate().setDuration(200L).alpha(1.0f).setInterpolator(i83.f).start();
                pc1 pc1Var2 = qc1Var3.R;
                if (pc1Var2 != null) {
                    pc1Var2.x1(pu7Var);
                }
                cm.g3(new ic1(qc1Var3, (byte) 4), 1200L);
                break;
            case 14:
                ((CameraView) obj2).lambda$createCamera$8((CameraView.CameraGLThread) obj);
                break;
            case 15:
                ((CameraView) obj2).lambda$enableDualInternal$1((Handler) obj);
                break;
            case 16:
                ((yd1) obj2).removeView((pr5) obj);
                break;
            case 17:
                ke1 ke1Var = (ke1) obj2;
                pe1 pe1Var = (pe1) obj;
                ke1Var.b.r();
                if (pe1Var.getParent() != null) {
                    ke1Var.a.w0(pe1Var);
                    break;
                }
                break;
            case 18:
                CarResultStub.lambda$notifyResults$1((Map.Entry) obj2, obj);
                break;
            case 19:
                ((ch1) obj2).n0((String) obj);
                break;
            case 20:
                ci1 ci1Var = (ci1) obj2;
                ci1Var.getClass();
                d51.b0(ci1Var).Q(R.raw.ic_ban, 36, cm.V2(on6.a0(null, null, 2131745660, muc.k((TLRPC.User) obj, true)))).k(false);
                ci1Var.h1();
                break;
            case 21:
                ci1 ci1Var2 = (ci1) obj2;
                TLObject tLObject2 = (TLObject) obj;
                ci1Var2.getClass();
                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                    xv2.v(null, 2131752435, d51.b0(ci1Var2), R.raw.msg_antispam, 36);
                    break;
                } else {
                    xv2.v(null, 2131743401, tLObject2 instanceof TLRPC.TL_boolFalse ? d51.b0(ci1Var2) : d51.b0(ci1Var2), R.raw.error, 36);
                    break;
                }
            case 22:
                ti1 ti1Var = (ti1) obj2;
                ti1Var.getMessagesController().H3(null, (TLRPC.User) obj, null, ti1Var.getClassGuid(), null, false, false);
                break;
            case 23:
                ((ti1) obj2).presentFragment(zw1.ka(((TL_payments.connectedBotStarRef) obj).bot_id));
                break;
            case 24:
                zi1 zi1Var = (zi1) obj2;
                zi1Var.d = (TL_stories.TL_premium_boostsStatus) obj;
                zi1Var.L.animate().cancel();
                zi1Var.L.animate().alpha(0.0f).setDuration(100L).setStartDelay(0L).setListener(new fa1((Object) zi1Var, (byte) 5));
                zi1Var.d(true);
                zi1Var.c(null);
                break;
            case 25:
                ck1 ck1Var = (ck1) obj2;
                ck1Var.getClass();
                ck1Var.presentFragment(njb.l0((TLRPC.Chat) obj, true));
                break;
            case 26:
                List list = (List) obj;
                ak1 ak1Var = ((zj1) obj2).b;
                int i9 = ak1Var.a;
                a7c a7cVar = ak1Var.d;
                ArrayList arrayList4 = ak1Var.c;
                if (list != null && !list.isEmpty()) {
                    ak1Var.n = true;
                    arrayList4.clear();
                    arrayList4.add(0, new xh2((a54) list.get(0)));
                    if (ak1Var.w != null && ak1Var.f) {
                        arrayList4.add(0, new xh2(a54.a(i9)));
                    }
                    f6c f6cVar = ak1Var.b;
                    int a = f6cVar != null ? f6cVar.a() : j6c.I.o();
                    for (int i10 = 1; i10 < list.size(); i10++) {
                        a54 a54Var = (a54) list.get(i10);
                        xh2 xh2Var = new xh2(a54Var);
                        a54Var.m(i9);
                        xh2Var.c = a;
                        arrayList4.add(xh2Var);
                    }
                    for (int i11 = 0; i11 < arrayList4.size(); i11++) {
                        xh2 xh2Var2 = (xh2) arrayList4.get(i11);
                        boolean z = TextUtils.equals(ak1Var.s, xh2Var2.a()) || (TextUtils.isEmpty(ak1Var.s) && xh2Var2.a.a);
                        xh2Var2.d = z;
                        if (z) {
                            i = i11;
                        }
                    }
                    yj1 yj1Var = ak1Var.h;
                    if (yj1Var != null) {
                        yj1Var.f();
                    }
                    a7cVar.animate().alpha(1.0f).setDuration(150L).start();
                    boolean z2 = ak1Var.n;
                    js4 js4Var = ak1Var.e;
                    if (z2) {
                        cm.W3(js4Var, false, 1.0f, true, true);
                    } else {
                        cm.W3(js4Var, true, 1.0f, true, true);
                    }
                    if (i >= 0 && (a7cVar.getLayoutManager() instanceof ug6)) {
                        ((ug6) a7cVar.getLayoutManager()).g1(i, (cm.q.x - cm.M(83.0f)) / 2);
                        break;
                    }
                }
                break;
            case 27:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                ((mk1) obj2).n0 = tL_error == null || !tL_error.text.equals("CHANNELS_ADMIN_PUBLIC_TOO_MUCH");
                break;
            case 28:
                mk1 mk1Var = (mk1) obj2;
                TLObject tLObject3 = (TLObject) obj;
                ArrayList arrayList5 = mk1Var.j0;
                mk1Var.h0 = false;
                if (tLObject3 != null && mk1Var.getParentActivity() != null) {
                    for (int i12 = 0; i12 < arrayList5.size(); i12++) {
                        mk1Var.P.removeView((View) arrayList5.get(i12));
                    }
                    arrayList5.clear();
                    TLRPC.TL_messages_chats tL_messages_chats = (TLRPC.TL_messages_chats) tLObject3;
                    int i13 = 0;
                    while (i13 < tL_messages_chats.chats.size()) {
                        nb nbVar = new nb(mk1Var.getParentActivity(), new fk1(mk1Var, b2), false, 0);
                        nbVar.a(tL_messages_chats.chats.get(i13), i13 == tL_messages_chats.chats.size() - 1);
                        arrayList5.add(nbVar);
                        mk1Var.P.addView(nbVar, zdf.o(-1, 72));
                        i13++;
                    }
                    mk1Var.t0();
                    break;
                }
                break;
            default:
                ((mk1) obj2).k0((String) obj);
                break;
        }
    }
}
