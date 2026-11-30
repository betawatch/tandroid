// default package

import android.content.Context;
import android.graphics.PointF;
import android.graphics.RectF;
import android.hardware.Camera;
import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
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
    /* JADX WARN: Removed duplicated region for block: B:169:0x0387  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x038b A[ADDED_TO_REGION, LOOP:6: B:171:0x038b->B:172:0x038d, LOOP_START, PHI: r11
      0x038b: PHI (r11v1 byte) = (r11v0 byte), (r11v9 byte) binds: [B:168:0x0385, B:172:0x038d] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        jdc jdcVar;
        byte b = this.a;
        byte b2 = 3;
        int i = -1;
        byte b3 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                boolean[] zArr = (boolean[]) obj2;
                ef2 ef2Var = (ef2) obj;
                if (!zArr[0]) {
                    zArr[0] = true;
                    ef2Var.run();
                    break;
                }
                break;
            case 1:
                z31 z31Var = (z31) obj2;
                TLObject tLObject = (TLObject) obj;
                z31Var.e = false;
                TL_account.connectedBots connectedbots = tLObject instanceof TL_account.connectedBots ? (TL_account.connectedBots) tLObject : null;
                z31Var.c = connectedbots;
                if (connectedbots != null) {
                    ef7.s1(z31Var.a).j4(z31Var.c.users, false);
                }
                z31Var.b = System.currentTimeMillis();
                z31Var.f = true;
                z31Var.d();
                break;
            case 2:
                d51 d51Var = (d51) obj2;
                ax0 ax0Var = (ax0) obj;
                int i2 = d51Var.J - 1;
                d51Var.J = i2;
                d51Var.c(i2, true);
                if (d51Var.J > 0) {
                    hl.e3(d51Var.K, 1000L);
                    break;
                } else {
                    d51Var.setClickable(true);
                    ax0Var.run();
                    break;
                }
            case 3:
                e61 e61Var = (e61) obj2;
                v51 v51Var = (v51) obj;
                ArrayList arrayList = e61Var.c;
                int i3 = 0;
                while (true) {
                    if (i3 >= arrayList.size()) {
                        i3 = 0;
                    } else if (((d61) arrayList.get(i3)).c == null || ((d61) arrayList.get(i3)).c.a != v51Var.a) {
                        i3++;
                    }
                }
                ub9 L = e61Var.b.L(i3);
                if (L != null) {
                    View view = L.a;
                    sz5 sz5Var = new sz5(e61Var, e61Var.getParentActivity());
                    sz5Var.h(true);
                    sz5Var.setParentWindow(jj.N(e61Var, sz5Var, view, view.getMeasuredWidth() / 2.0f, view.getMeasuredHeight() / 2.0f));
                    sz5Var.setCallback(new b61(e61Var, v51Var, b3));
                    break;
                }
                break;
            case 4:
                ((a71) obj2).o0((id) obj);
                break;
            case 5:
                z19 z19Var = new z19((Context) obj2, xd6.M0(2131748916, null), ((String[]) obj)[0], xd6.M0(2131746228, null), false);
                z19Var.E0();
                z19Var.show();
                break;
            case 6:
                ((z81) obj2).b.c0(((TLRPC.Message) b00.g(1, ((h91) obj).c)).id, 100);
                break;
            case 7:
                ((CameraController) obj2).lambda$initCamera$2((Runnable) obj);
                break;
            case 8:
                CameraController.lambda$stopVideoRecording$16((Camera) obj2, (CameraSession) obj);
                break;
            case 9:
                na1 na1Var = (na1) obj2;
                wz6 wz6Var = (wz6) obj;
                RectF rectF = (RectF) wz6Var.c;
                PointF[] pointFArr = (PointF[]) wz6Var.d;
                RectF rectF2 = na1Var.L;
                PointF[] pointFArr2 = na1Var.H;
                RectF rectF3 = na1Var.M;
                PointF[] pointFArr3 = na1Var.I;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                long j = na1Var.N;
                if (j == 0) {
                    na1Var.N = elapsedRealtime - 75;
                    rectF3.set(rectF);
                    rectF2.set(rectF);
                    if (pointFArr == null) {
                        na1.h0(rectF, pointFArr2);
                        na1.h0(rectF, pointFArr3);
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
                            hl.W1(min, rectF2, rectF3, rectF2);
                            for (int i5 = 0; i5 < 4; i5++) {
                                PointF pointF5 = pointFArr2[i5];
                                pointF5.set(hl.S1(pointF5.x, pointFArr3[i5].x, min), hl.S1(pointFArr2[i5].y, pointFArr3[i5].y, min));
                            }
                            rectF3.set(rectF);
                            if (pointFArr != null) {
                                na1.h0(rectF3, pointFArr3);
                            } else {
                                while (b3 < 4) {
                                    PointF pointF6 = pointFArr3[b3];
                                    PointF pointF7 = pointFArr[b3];
                                    pointF6.set(pointF7.x, pointF7.y);
                                    b3++;
                                }
                            }
                            na1Var.N = elapsedRealtime;
                        }
                    }
                    rectF2.set(rectF3);
                    for (int i6 = 0; i6 < 4; i6++) {
                        PointF pointF8 = pointFArr2[i6];
                        PointF pointF9 = pointFArr3[i6];
                        pointF8.set(pointF9.x, pointF9.y);
                    }
                    rectF3.set(rectF);
                    if (pointFArr != null) {
                    }
                    na1Var.N = elapsedRealtime;
                }
                na1Var.fragmentView.invalidate();
                break;
            case 10:
                na1 na1Var2 = (na1) obj2;
                String str = (String) obj;
                ma1 ma1Var = na1Var2.O;
                if (ma1Var != null) {
                    ma1Var.s(str);
                }
                if (na1Var2.Y != 3) {
                    na1Var2.finishFragment();
                    break;
                }
                break;
            case 11:
                na1 na1Var3 = (na1) obj2;
                qk7 qk7Var = (qk7) obj;
                na1Var3.h.setText(qk7Var.p);
                na1Var3.h.animate().setDuration(200L).alpha(1.0f).setInterpolator(v43.f).start();
                ma1 ma1Var2 = na1Var3.O;
                if (ma1Var2 != null) {
                    ma1Var2.L0(qk7Var);
                }
                hl.e3(new fa1(na1Var3, (byte) 4), 1200L);
                break;
            case 12:
                ((CameraView) obj2).lambda$createCamera$8((CameraView.CameraGLThread) obj);
                break;
            case 13:
                ((CameraView) obj2).lambda$enableDualInternal$1((Handler) obj);
                break;
            case 14:
                ((wb1) obj2).removeView((ni5) obj);
                break;
            case 15:
                ic1 ic1Var = (ic1) obj2;
                nc1 nc1Var = (nc1) obj;
                ic1Var.b.i();
                if (nc1Var.getParent() != null) {
                    ic1Var.a.M(nc1Var);
                    break;
                }
                break;
            case 16:
                CarResultStub.lambda$notifyResults$1((Map.Entry) obj2, obj);
                break;
            case 17:
                ((xe1) obj2).f0((String) obj);
                break;
            case 18:
                yf1 yf1Var = (yf1) obj2;
                yf1Var.getClass();
                e31.b0(yf1Var).Q(R.raw.ic_ban, 36, hl.T2(xd6.a0(null, null, 2131745776, jfc.k((TLRPC.User) obj, true)))).k(false);
                yf1Var.Y0();
                break;
            case 19:
                yf1 yf1Var2 = (yf1) obj2;
                TLObject tLObject2 = (TLObject) obj;
                yf1Var2.getClass();
                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                    ls2.u(null, 2131752433, e31.b0(yf1Var2), R.raw.msg_antispam, 36);
                    break;
                } else {
                    ls2.u(null, 2131743526, tLObject2 instanceof TLRPC.TL_boolFalse ? e31.b0(yf1Var2) : e31.b0(yf1Var2), R.raw.error, 36);
                    break;
                }
            case 20:
                pg1 pg1Var = (pg1) obj2;
                pg1Var.getMessagesController().G3(null, (TLRPC.User) obj, null, pg1Var.getClassGuid(), null, false, false);
                break;
            case 21:
                ((pg1) obj2).presentFragment(cv1.fa(((TL_payments.connectedBotStarRef) obj).bot_id));
                break;
            case 22:
                vg1 vg1Var = (vg1) obj2;
                vg1Var.d = (TL_stories.TL_premium_boostsStatus) obj;
                vg1Var.I.animate().cancel();
                vg1Var.I.animate().alpha(0.0f).setDuration(100L).setStartDelay(0L).setListener(new lb1(vg1Var, b2));
                vg1Var.d(true);
                vg1Var.c(null);
                break;
            case 23:
                yh1 yh1Var = (yh1) obj2;
                yh1Var.getClass();
                yh1Var.presentFragment(q5b.d0((TLRPC.Chat) obj, true));
                break;
            case 24:
                List list = (List) obj;
                wh1 wh1Var = ((vh1) obj2).b;
                int i7 = wh1Var.a;
                nsb nsbVar = wh1Var.d;
                ArrayList arrayList2 = wh1Var.c;
                if (list != null && !list.isEmpty()) {
                    wh1Var.n = true;
                    arrayList2.clear();
                    arrayList2.add(0, new xe2((qz3) list.get(0)));
                    if (wh1Var.w != null && wh1Var.f) {
                        arrayList2.add(0, new xe2(qz3.a(i7)));
                    }
                    trb trbVar = wh1Var.b;
                    int a = trbVar != null ? trbVar.a() : xrb.I.o();
                    for (int i8 = 1; i8 < list.size(); i8++) {
                        qz3 qz3Var = (qz3) list.get(i8);
                        xe2 xe2Var = new xe2(qz3Var);
                        qz3Var.m(i7);
                        xe2Var.c = a;
                        arrayList2.add(xe2Var);
                    }
                    for (int i9 = 0; i9 < arrayList2.size(); i9++) {
                        xe2 xe2Var2 = (xe2) arrayList2.get(i9);
                        boolean z = TextUtils.equals(wh1Var.s, xe2Var2.a()) || (TextUtils.isEmpty(wh1Var.s) && xe2Var2.a.a);
                        xe2Var2.d = z;
                        if (z) {
                            i = i9;
                        }
                    }
                    uh1 uh1Var = wh1Var.h;
                    if (uh1Var != null) {
                        uh1Var.f();
                    }
                    nsbVar.animate().alpha(1.0f).setDuration(150L).start();
                    boolean z2 = wh1Var.n;
                    ul4 ul4Var = wh1Var.e;
                    if (z2) {
                        hl.U3(ul4Var, false, 1.0f, true, true);
                    } else {
                        hl.U3(ul4Var, true, 1.0f, true, true);
                    }
                    if (i >= 0 && (nsbVar.getLayoutManager() instanceof e76)) {
                        ((e76) nsbVar.getLayoutManager()).g1(i, (hl.q.x - hl.M(83.0f)) / 2);
                        break;
                    }
                }
                break;
            case 25:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                ((ii1) obj2).l0 = tL_error == null || !tL_error.text.equals("CHANNELS_ADMIN_PUBLIC_TOO_MUCH");
                break;
            case 26:
                ii1 ii1Var = (ii1) obj2;
                TLObject tLObject3 = (TLObject) obj;
                ArrayList arrayList3 = ii1Var.h0;
                ii1Var.f0 = false;
                if (tLObject3 != null && ii1Var.getParentActivity() != null) {
                    for (int i10 = 0; i10 < arrayList3.size(); i10++) {
                        ii1Var.M.removeView((View) arrayList3.get(i10));
                    }
                    arrayList3.clear();
                    TLRPC.TL_messages_chats tL_messages_chats = (TLRPC.TL_messages_chats) tLObject3;
                    int i11 = 0;
                    while (i11 < tL_messages_chats.chats.size()) {
                        kb kbVar = new kb(ii1Var.getParentActivity(), new ci1(ii1Var, b3), false, 0);
                        kbVar.a(tL_messages_chats.chats.get(i11), i11 == tL_messages_chats.chats.size() - 1);
                        arrayList3.add(kbVar);
                        ii1Var.N.addView(kbVar, rwe.o(-1, 72));
                        i11++;
                    }
                    ii1Var.m0();
                    break;
                }
                break;
            case 27:
                ((ii1) obj2).e0((String) obj);
                break;
            case 28:
                kj1 kj1Var = (kj1) obj2;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                kj1Var.q0 = tL_premium_boostsStatus;
                if (tL_premium_boostsStatus != null) {
                    kj1Var.r0 = tL_premium_boostsStatus.level;
                }
                odc odcVar = kj1Var.X0;
                if (odcVar != null && (jdcVar = odcVar.g3) != null) {
                    jdcVar.O(true);
                    break;
                }
                break;
            default:
                ((kj1) obj2).E((TLRPC.TL_payments_starsRevenueStats) obj);
                break;
        }
    }
}
