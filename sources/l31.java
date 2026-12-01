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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l31 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ l31(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0388  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x038c A[ADDED_TO_REGION, LOOP:6: B:171:0x038c->B:172:0x038e, LOOP_START, PHI: r10
      0x038c: PHI (r10v1 byte) = (r10v0 byte), (r10v9 byte) binds: [B:168:0x0386, B:172:0x038e] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        oec oecVar;
        byte b = this.a;
        int i = -1;
        byte b2 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                boolean[] zArr = (boolean[]) obj2;
                xf2 xf2Var = (xf2) obj;
                if (!zArr[0]) {
                    zArr[0] = true;
                    xf2Var.run();
                    break;
                }
                break;
            case 1:
                k41 k41Var = (k41) obj2;
                TLObject tLObject = (TLObject) obj;
                k41Var.e = false;
                TL_account.connectedBots connectedbots = tLObject instanceof TL_account.connectedBots ? (TL_account.connectedBots) tLObject : null;
                k41Var.c = connectedbots;
                if (connectedbots != null) {
                    fg7.s1(k41Var.a).j4(k41Var.c.users, false);
                }
                k41Var.b = System.currentTimeMillis();
                k41Var.f = true;
                k41Var.d();
                break;
            case 2:
                o51 o51Var = (o51) obj2;
                lx0 lx0Var = (lx0) obj;
                int i2 = o51Var.J - 1;
                o51Var.J = i2;
                o51Var.c(i2, true);
                if (o51Var.J > 0) {
                    gl.e3(o51Var.K, 1000L);
                    break;
                } else {
                    o51Var.setClickable(true);
                    lx0Var.run();
                    break;
                }
            case 3:
                p61 p61Var = (p61) obj2;
                g61 g61Var = (g61) obj;
                ArrayList arrayList = p61Var.c;
                int i3 = 0;
                while (true) {
                    if (i3 >= arrayList.size()) {
                        i3 = 0;
                    } else if (((o61) arrayList.get(i3)).c == null || ((o61) arrayList.get(i3)).c.a != g61Var.a) {
                        i3++;
                    }
                }
                yc9 L = p61Var.b.L(i3);
                if (L != null) {
                    View view = L.a;
                    q06 q06Var = new q06(p61Var, p61Var.getParentActivity());
                    q06Var.h(true);
                    q06Var.setParentWindow(ij.N(p61Var, q06Var, view, view.getMeasuredWidth() / 2.0f, view.getMeasuredHeight() / 2.0f));
                    q06Var.setCallback(new m61(p61Var, g61Var, b2));
                    break;
                }
                break;
            case 4:
                ((l71) obj2).o0((hd) obj);
                break;
            case 5:
                c39 c39Var = new c39((Context) obj2, ve6.M0(2131748916, null), ((String[]) obj)[0], ve6.M0(2131746228, null), false);
                c39Var.y0();
                c39Var.show();
                break;
            case 6:
                ((l91) obj2).b.c0(((TLRPC.Message) m00.g(1, ((t91) obj).c)).id, 100);
                break;
            case 7:
                ((CameraController) obj2).lambda$initCamera$2((Runnable) obj);
                break;
            case 8:
                CameraController.lambda$stopVideoRecording$16((Camera) obj2, (CameraSession) obj);
                break;
            case 9:
                za1 za1Var = (za1) obj2;
                v07 v07Var = (v07) obj;
                RectF rectF = (RectF) v07Var.c;
                PointF[] pointFArr = (PointF[]) v07Var.d;
                RectF rectF2 = za1Var.L;
                PointF[] pointFArr2 = za1Var.H;
                RectF rectF3 = za1Var.M;
                PointF[] pointFArr3 = za1Var.I;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                long j = za1Var.N;
                if (j == 0) {
                    za1Var.N = elapsedRealtime - 75;
                    rectF3.set(rectF);
                    rectF2.set(rectF);
                    if (pointFArr == null) {
                        za1.h0(rectF, pointFArr2);
                        za1.h0(rectF, pointFArr3);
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
                            gl.W1(min, rectF2, rectF3, rectF2);
                            for (int i5 = 0; i5 < 4; i5++) {
                                PointF pointF5 = pointFArr2[i5];
                                pointF5.set(gl.S1(pointF5.x, pointFArr3[i5].x, min), gl.S1(pointFArr2[i5].y, pointFArr3[i5].y, min));
                            }
                            rectF3.set(rectF);
                            if (pointFArr != null) {
                                za1.h0(rectF3, pointFArr3);
                            } else {
                                while (b2 < 4) {
                                    PointF pointF6 = pointFArr3[b2];
                                    PointF pointF7 = pointFArr[b2];
                                    pointF6.set(pointF7.x, pointF7.y);
                                    b2++;
                                }
                            }
                            za1Var.N = elapsedRealtime;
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
                    za1Var.N = elapsedRealtime;
                }
                za1Var.fragmentView.invalidate();
                break;
            case 10:
                za1 za1Var2 = (za1) obj2;
                String str = (String) obj;
                ya1 ya1Var = za1Var2.O;
                if (ya1Var != null) {
                    ya1Var.v(str);
                }
                if (za1Var2.Y != 3) {
                    za1Var2.finishFragment();
                    break;
                }
                break;
            case 11:
                za1 za1Var3 = (za1) obj2;
                rl7 rl7Var = (rl7) obj;
                za1Var3.h.setText(rl7Var.p);
                za1Var3.h.animate().setDuration(200L).alpha(1.0f).setInterpolator(q53.f).start();
                ya1 ya1Var2 = za1Var3.O;
                if (ya1Var2 != null) {
                    ya1Var2.u0(rl7Var);
                }
                gl.e3(new ra1(za1Var3, (byte) 4), 1200L);
                break;
            case 12:
                ((CameraView) obj2).lambda$createCamera$8((CameraView.CameraGLThread) obj);
                break;
            case 13:
                ((CameraView) obj2).lambda$enableDualInternal$1((Handler) obj);
                break;
            case 14:
                ((hc1) obj2).removeView((lj5) obj);
                break;
            case 15:
                tc1 tc1Var = (tc1) obj2;
                yc1 yc1Var = (yc1) obj;
                tc1Var.b.i();
                if (yc1Var.getParent() != null) {
                    tc1Var.a.K(yc1Var);
                    break;
                }
                break;
            case 16:
                CarResultStub.lambda$notifyResults$1((Map.Entry) obj2, obj);
                break;
            case 17:
                ((jf1) obj2).f0((String) obj);
                break;
            case 18:
                kg1 kg1Var = (kg1) obj2;
                kg1Var.getClass();
                p31.b0(kg1Var).Q(R.raw.ic_ban, 36, gl.T2(ve6.a0(null, null, 2131745776, ogc.k((TLRPC.User) obj, true)))).k(false);
                kg1Var.Y0();
                break;
            case 19:
                kg1 kg1Var2 = (kg1) obj2;
                TLObject tLObject2 = (TLObject) obj;
                kg1Var2.getClass();
                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                    et2.u(null, 2131752433, p31.b0(kg1Var2), R.raw.msg_antispam, 36);
                    break;
                } else {
                    et2.u(null, 2131743526, tLObject2 instanceof TLRPC.TL_boolFalse ? p31.b0(kg1Var2) : p31.b0(kg1Var2), R.raw.error, 36);
                    break;
                }
            case 20:
                bh1 bh1Var = (bh1) obj2;
                bh1Var.getMessagesController().G3(null, (TLRPC.User) obj, null, bh1Var.getClassGuid(), null, false, false);
                break;
            case 21:
                ((bh1) obj2).presentFragment(ov1.fa(((TL_payments.connectedBotStarRef) obj).bot_id));
                break;
            case 22:
                hh1 hh1Var = (hh1) obj2;
                hh1Var.d = (TL_stories.TL_premium_boostsStatus) obj;
                hh1Var.I.animate().cancel();
                hh1Var.I.animate().alpha(0.0f).setDuration(100L).setStartDelay(0L).setListener(new n81((Object) hh1Var, (byte) 5));
                hh1Var.d(true);
                hh1Var.c(null);
                break;
            case 23:
                ki1 ki1Var = (ki1) obj2;
                ki1Var.getClass();
                ki1Var.presentFragment(v6b.d0((TLRPC.Chat) obj, true));
                break;
            case 24:
                List list = (List) obj;
                ii1 ii1Var = ((hi1) obj2).b;
                int i7 = ii1Var.a;
                stb stbVar = ii1Var.d;
                ArrayList arrayList2 = ii1Var.c;
                if (list != null && !list.isEmpty()) {
                    ii1Var.n = true;
                    arrayList2.clear();
                    arrayList2.add(0, new qf2((n04) list.get(0)));
                    if (ii1Var.w != null && ii1Var.f) {
                        arrayList2.add(0, new qf2(n04.a(i7)));
                    }
                    ysb ysbVar = ii1Var.b;
                    int b3 = ysbVar != null ? ysbVar.b() : ctb.I.o();
                    for (int i8 = 1; i8 < list.size(); i8++) {
                        n04 n04Var = (n04) list.get(i8);
                        qf2 qf2Var = new qf2(n04Var);
                        n04Var.m(i7);
                        qf2Var.c = b3;
                        arrayList2.add(qf2Var);
                    }
                    for (int i9 = 0; i9 < arrayList2.size(); i9++) {
                        qf2 qf2Var2 = (qf2) arrayList2.get(i9);
                        boolean z = TextUtils.equals(ii1Var.s, qf2Var2.a()) || (TextUtils.isEmpty(ii1Var.s) && qf2Var2.a.a);
                        qf2Var2.d = z;
                        if (z) {
                            i = i9;
                        }
                    }
                    gi1 gi1Var = ii1Var.h;
                    if (gi1Var != null) {
                        gi1Var.f();
                    }
                    stbVar.animate().alpha(1.0f).setDuration(150L).start();
                    boolean z2 = ii1Var.n;
                    sm4 sm4Var = ii1Var.e;
                    if (z2) {
                        gl.U3(sm4Var, false, 1.0f, true, true);
                    } else {
                        gl.U3(sm4Var, true, 1.0f, true, true);
                    }
                    if (i >= 0 && (stbVar.getLayoutManager() instanceof b86)) {
                        ((b86) stbVar.getLayoutManager()).g1(i, (gl.q.x - gl.M(83.0f)) / 2);
                        break;
                    }
                }
                break;
            case 25:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                ((ui1) obj2).l0 = tL_error == null || !tL_error.text.equals("CHANNELS_ADMIN_PUBLIC_TOO_MUCH");
                break;
            case 26:
                ui1 ui1Var = (ui1) obj2;
                TLObject tLObject3 = (TLObject) obj;
                ArrayList arrayList3 = ui1Var.h0;
                ui1Var.f0 = false;
                if (tLObject3 != null && ui1Var.getParentActivity() != null) {
                    for (int i10 = 0; i10 < arrayList3.size(); i10++) {
                        ui1Var.M.removeView((View) arrayList3.get(i10));
                    }
                    arrayList3.clear();
                    TLRPC.TL_messages_chats tL_messages_chats = (TLRPC.TL_messages_chats) tLObject3;
                    int i11 = 0;
                    while (i11 < tL_messages_chats.chats.size()) {
                        jb jbVar = new jb(ui1Var.getParentActivity(), new oi1(ui1Var, b2), false, 0);
                        jbVar.a(tL_messages_chats.chats.get(i11), i11 == tL_messages_chats.chats.size() - 1);
                        arrayList3.add(jbVar);
                        ui1Var.N.addView(jbVar, uxe.o(-1, 72));
                        i11++;
                    }
                    ui1Var.m0();
                    break;
                }
                break;
            case 27:
                ((ui1) obj2).e0((String) obj);
                break;
            case 28:
                wj1 wj1Var = (wj1) obj2;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                wj1Var.q0 = tL_premium_boostsStatus;
                if (tL_premium_boostsStatus != null) {
                    wj1Var.r0 = tL_premium_boostsStatus.level;
                }
                tec tecVar = wj1Var.X0;
                if (tecVar != null && (oecVar = tecVar.g3) != null) {
                    oecVar.O(true);
                    break;
                }
                break;
            default:
                ((wj1) obj2).E((TLRPC.TL_payments_starsRevenueStats) obj);
                break;
        }
    }
}
