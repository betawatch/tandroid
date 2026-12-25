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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class f31 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ f31(Object obj, Object obj2, byte b) {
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
                ((m21) obj2).b((l21) obj);
                break;
            case 1:
                ArrayList arrayList = (ArrayList) obj2;
                LongSparseArray longSparseArray = (LongSparseArray) obj;
                ohe.c.addAll(0, arrayList);
                for (int i2 = 0; i2 < longSparseArray.size(); i2++) {
                    ohe.d.put(longSparseArray.keyAt(i2), (l31) longSparseArray.valueAt(i2));
                }
                ohe.b = true;
                ohe.a = false;
                ArrayList arrayList2 = ohe.e;
                if (arrayList2 != null) {
                    int size = arrayList2.size();
                    while (b2 < size) {
                        ((cxc) arrayList2.get(b2)).a(arrayList);
                        b2++;
                    }
                    ohe.e = null;
                    break;
                }
                break;
            case 2:
                u51 u51Var = (u51) obj2;
                CharSequence charSequence = (CharSequence) obj;
                u51Var.o = true;
                y41 y41Var = u51Var.e;
                if (y41Var instanceof z41) {
                    z41 z41Var = (z41) y41Var;
                    z41Var.b.setText(charSequence);
                    cn.T3(z41Var.d, false, false);
                    cn.T3(z41Var.b, true, false);
                }
                u51Var.i(true);
                break;
            case 3:
                boolean[] zArr = (boolean[]) obj2;
                gj2 gj2Var = (gj2) obj;
                if (!zArr[0]) {
                    zArr[0] = true;
                    gj2Var.run();
                    break;
                }
                break;
            case 4:
                w61 w61Var = (w61) obj2;
                TLObject tLObject = (TLObject) obj;
                w61Var.e = false;
                TL_account.connectedBots connectedbots = tLObject instanceof TL_account.connectedBots ? (TL_account.connectedBots) tLObject : null;
                w61Var.c = connectedbots;
                if (connectedbots != null) {
                    cq7.w1(w61Var.a).p4(w61Var.c.users, false);
                }
                w61Var.b = System.currentTimeMillis();
                w61Var.f = true;
                w61Var.d();
                break;
            case 5:
                d81 d81Var = (d81) obj2;
                uz0 uz0Var = (uz0) obj;
                int i3 = d81Var.M - 1;
                d81Var.M = i3;
                d81Var.c(i3, true);
                if (d81Var.M > 0) {
                    cn.h3(d81Var.N, 1000L);
                    break;
                } else {
                    d81Var.setClickable(true);
                    uz0Var.run();
                    break;
                }
            case 6:
                e91 e91Var = (e91) obj2;
                v81 v81Var = (v81) obj;
                ArrayList arrayList3 = e91Var.c;
                int i4 = 0;
                while (true) {
                    if (i4 >= arrayList3.size()) {
                        i4 = 0;
                    } else if (((d91) arrayList3.get(i4)).c == null || ((d91) arrayList3.get(i4)).c.a != v81Var.a) {
                        i4++;
                    }
                }
                vo9 N = e91Var.b.N(i4);
                if (N != null) {
                    View view = N.a;
                    ma6 ma6Var = new ma6(e91Var, e91Var.getParentActivity());
                    ma6Var.h(true);
                    ma6Var.setParentWindow(el.N(e91Var, ma6Var, view, view.getMeasuredWidth() / 2.0f, view.getMeasuredHeight() / 2.0f));
                    ma6Var.setCallback(new b91(e91Var, v81Var, b2));
                    break;
                }
                break;
            case 7:
                ((ba1) obj2).x0((ef) obj);
                break;
            case 8:
                df9 df9Var = new df9((Context) obj2, uo6.M0(2131748812, null), ((String[]) obj)[0], uo6.M0(2131746073, null), false);
                df9Var.z0();
                df9Var.show();
                break;
            case 9:
                ((zb1) obj2).b.k0(((TLRPC.Message) y50.g(1, ((hc1) obj).c)).id, 100);
                break;
            case 10:
                ((CameraController) obj2).lambda$initCamera$2((Runnable) obj);
                break;
            case 11:
                CameraController.lambda$stopVideoRecording$16((Camera) obj2, (CameraSession) obj);
                break;
            case 12:
                nd1 nd1Var = (nd1) obj2;
                ma7 ma7Var = (ma7) obj;
                RectF rectF = (RectF) ma7Var.c;
                PointF[] pointFArr = (PointF[]) ma7Var.d;
                RectF rectF2 = nd1Var.O;
                PointF[] pointFArr2 = nd1Var.K;
                RectF rectF3 = nd1Var.P;
                PointF[] pointFArr3 = nd1Var.L;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                long j = nd1Var.Q;
                if (j == 0) {
                    nd1Var.Q = elapsedRealtime - 75;
                    rectF3.set(rectF);
                    rectF2.set(rectF);
                    if (pointFArr == null) {
                        nd1.p0(rectF, pointFArr2);
                        nd1.p0(rectF, pointFArr3);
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
                                nd1.p0(rectF3, pointFArr3);
                            } else {
                                for (int i7 = 0; i7 < 4; i7++) {
                                    PointF pointF6 = pointFArr3[i7];
                                    PointF pointF7 = pointFArr[i7];
                                    pointF6.set(pointF7.x, pointF7.y);
                                }
                            }
                            nd1Var.Q = elapsedRealtime;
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
                    nd1Var.Q = elapsedRealtime;
                }
                nd1Var.fragmentView.invalidate();
                break;
            case 13:
                nd1 nd1Var2 = (nd1) obj2;
                String str = (String) obj;
                md1 md1Var = nd1Var2.R;
                if (md1Var != null) {
                    md1Var.C(str);
                }
                if (nd1Var2.b0 != 3) {
                    nd1Var2.finishFragment();
                    break;
                }
                break;
            case 14:
                nd1 nd1Var3 = (nd1) obj2;
                nv7 nv7Var = (nv7) obj;
                nd1Var3.h.setText(nv7Var.p);
                nd1Var3.h.animate().setDuration(200L).alpha(1.0f).setInterpolator(k93.f).start();
                md1 md1Var2 = nd1Var3.R;
                if (md1Var2 != null) {
                    md1Var2.J0(nv7Var);
                }
                cn.h3(new fd1(nd1Var3, (byte) 4), 1200L);
                break;
            case 15:
                ((CameraView) obj2).lambda$createCamera$8((CameraView.CameraGLThread) obj);
                break;
            case 16:
                ((CameraView) obj2).lambda$enableDualInternal$1((Handler) obj);
                break;
            case 17:
                ((ve1) obj2).removeView((ss5) obj);
                break;
            case 18:
                if1 if1Var = (if1) obj2;
                nf1 nf1Var = (nf1) obj;
                if1Var.b.u();
                if (nf1Var.getParent() != null) {
                    if1Var.a.B0(nf1Var);
                    break;
                }
                break;
            case 19:
                CarResultStub.lambda$notifyResults$1((Map.Entry) obj2, obj);
                break;
            case 20:
                ((yh1) obj2).n0((String) obj);
                break;
            case 21:
                yi1 yi1Var = (yi1) obj2;
                yi1Var.getClass();
                b61.b0(yi1Var).Q(R.raw.ic_ban, 36, cn.W2(uo6.a0(null, null, 2131745618, lvc.k((TLRPC.User) obj, true)))).k(false);
                yi1Var.h1();
                break;
            case 22:
                yi1 yi1Var2 = (yi1) obj2;
                TLObject tLObject2 = (TLObject) obj;
                yi1Var2.getClass();
                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                    yw2.v(null, 2131752403, b61.b0(yi1Var2), R.raw.msg_antispam, 36);
                    break;
                } else {
                    yw2.v(null, 2131743328, tLObject2 instanceof TLRPC.TL_boolFalse ? b61.b0(yi1Var2) : b61.b0(yi1Var2), R.raw.error, 36);
                    break;
                }
            case 23:
                pj1 pj1Var = (pj1) obj2;
                pj1Var.getMessagesController().M3(null, (TLRPC.User) obj, null, pj1Var.getClassGuid(), null, false, false);
                break;
            case 24:
                ((pj1) obj2).presentFragment(wx1.oa(((TL_payments.connectedBotStarRef) obj).bot_id));
                break;
            case 25:
                vj1 vj1Var = (vj1) obj2;
                vj1Var.d = (TL_stories.TL_premium_boostsStatus) obj;
                vj1Var.L.animate().cancel();
                vj1Var.L.animate().alpha(0.0f).setDuration(100L).setStartDelay(0L).setListener(new p01(vj1Var, (byte) 7));
                vj1Var.d(true);
                vj1Var.c(null);
                break;
            case 26:
                yk1 yk1Var = (yk1) obj2;
                yk1Var.getClass();
                yk1Var.presentFragment(mkb.l0((TLRPC.Chat) obj, true));
                break;
            case 27:
                List list = (List) obj;
                wk1 wk1Var = ((vk1) obj2).b;
                int i9 = wk1Var.a;
                t7c t7cVar = wk1Var.d;
                ArrayList arrayList4 = wk1Var.c;
                if (list != null && !list.isEmpty()) {
                    wk1Var.n = true;
                    arrayList4.clear();
                    arrayList4.add(0, new zi2((f64) list.get(0)));
                    if (wk1Var.w != null && wk1Var.f) {
                        arrayList4.add(0, new zi2(f64.a(i9)));
                    }
                    z6c z6cVar = wk1Var.b;
                    int a = z6cVar != null ? z6cVar.a() : d7c.I.o();
                    for (int i10 = 1; i10 < list.size(); i10++) {
                        f64 f64Var = (f64) list.get(i10);
                        zi2 zi2Var = new zi2(f64Var);
                        f64Var.n(i9);
                        zi2Var.c = a;
                        arrayList4.add(zi2Var);
                    }
                    for (int i11 = 0; i11 < arrayList4.size(); i11++) {
                        zi2 zi2Var2 = (zi2) arrayList4.get(i11);
                        boolean z = TextUtils.equals(wk1Var.s, zi2Var2.a()) || (TextUtils.isEmpty(wk1Var.s) && zi2Var2.a.a);
                        zi2Var2.d = z;
                        if (z) {
                            i = i11;
                        }
                    }
                    uk1 uk1Var = wk1Var.h;
                    if (uk1Var != null) {
                        uk1Var.f();
                    }
                    t7cVar.animate().alpha(1.0f).setDuration(150L).start();
                    boolean z2 = wk1Var.n;
                    nt4 nt4Var = wk1Var.e;
                    if (z2) {
                        cn.X3(nt4Var, false, 1.0f, true, true);
                    } else {
                        cn.X3(nt4Var, true, 1.0f, true, true);
                    }
                    if (i >= 0 && (t7cVar.getLayoutManager() instanceof bi6)) {
                        ((bi6) t7cVar.getLayoutManager()).g1(i, (cn.q.x - cn.M(83.0f)) / 2);
                        break;
                    }
                }
                break;
            case 28:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                ((jl1) obj2).n0 = tL_error == null || !tL_error.text.equals("CHANNELS_ADMIN_PUBLIC_TOO_MUCH");
                break;
            default:
                jl1 jl1Var = (jl1) obj2;
                TLObject tLObject3 = (TLObject) obj;
                ArrayList arrayList5 = jl1Var.j0;
                jl1Var.h0 = false;
                if (tLObject3 != null && jl1Var.getParentActivity() != null) {
                    for (int i12 = 0; i12 < arrayList5.size(); i12++) {
                        jl1Var.P.removeView((View) arrayList5.get(i12));
                    }
                    arrayList5.clear();
                    TLRPC.TL_messages_chats tL_messages_chats = (TLRPC.TL_messages_chats) tLObject3;
                    int i13 = 0;
                    while (i13 < tL_messages_chats.chats.size()) {
                        nb nbVar = new nb(jl1Var.getParentActivity(), new cl1(jl1Var, b2), false, 0);
                        nbVar.a(tL_messages_chats.chats.get(i13), i13 == tL_messages_chats.chats.size() - 1);
                        arrayList5.add(nbVar);
                        jl1Var.P.addView(nbVar, eff.o(-1, 72));
                        i13++;
                    }
                    jl1Var.t0();
                    break;
                }
                break;
        }
    }
}
