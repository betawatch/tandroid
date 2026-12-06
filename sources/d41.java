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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class d41 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ d41(Object obj, Object obj2, byte b) {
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
        hhc hhcVar;
        byte b = this.a;
        int i = -1;
        byte b2 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                boolean[] zArr = (boolean[]) obj2;
                pg2 pg2Var = (pg2) obj;
                if (!zArr[0]) {
                    zArr[0] = true;
                    pg2Var.run();
                    break;
                }
                break;
            case 1:
                c51 c51Var = (c51) obj2;
                TLObject tLObject = (TLObject) obj;
                c51Var.e = false;
                TL_account.connectedBots connectedbots = tLObject instanceof TL_account.connectedBots ? (TL_account.connectedBots) tLObject : null;
                c51Var.c = connectedbots;
                if (connectedbots != null) {
                    qh7.s1(c51Var.a).k4(c51Var.c.users, false);
                }
                c51Var.b = System.currentTimeMillis();
                c51Var.f = true;
                c51Var.d();
                break;
            case 2:
                g61 g61Var = (g61) obj2;
                dy0 dy0Var = (dy0) obj;
                int i2 = g61Var.J - 1;
                g61Var.J = i2;
                g61Var.c(i2, true);
                if (g61Var.J > 0) {
                    ul.f3(g61Var.K, 1000L);
                    break;
                } else {
                    g61Var.setClickable(true);
                    dy0Var.run();
                    break;
                }
            case 3:
                h71 h71Var = (h71) obj2;
                y61 y61Var = (y61) obj;
                ArrayList arrayList = h71Var.c;
                int i3 = 0;
                while (true) {
                    if (i3 >= arrayList.size()) {
                        i3 = 0;
                    } else if (((g71) arrayList.get(i3)).c == null || ((g71) arrayList.get(i3)).c.a != y61Var.a) {
                        i3++;
                    }
                }
                ef9 L = h71Var.b.L(i3);
                if (L != null) {
                    View view = L.a;
                    z16 z16Var = new z16(h71Var, h71Var.getParentActivity());
                    z16Var.h(true);
                    z16Var.setParentWindow(xj.N(h71Var, z16Var, view, view.getMeasuredWidth() / 2.0f, view.getMeasuredHeight() / 2.0f));
                    z16Var.setCallback(new e71(h71Var, y61Var, b2));
                    break;
                }
                break;
            case 4:
                ((d81) obj2).p0((wd) obj);
                break;
            case 5:
                m59 m59Var = new m59((Context) obj2, fg6.M0(2131748917, null), ((String[]) obj)[0], fg6.M0(2131746184, null), false);
                m59Var.y0();
                m59Var.show();
                break;
            case 6:
                ((da1) obj2).b.d0(((TLRPC.Message) f10.g(1, ((la1) obj).c)).id, 100);
                break;
            case 7:
                ((CameraController) obj2).lambda$initCamera$2((Runnable) obj);
                break;
            case 8:
                CameraController.lambda$stopVideoRecording$16((Camera) obj2, (CameraSession) obj);
                break;
            case 9:
                rb1 rb1Var = (rb1) obj2;
                f27 f27Var = (f27) obj;
                RectF rectF = (RectF) f27Var.c;
                PointF[] pointFArr = (PointF[]) f27Var.d;
                RectF rectF2 = rb1Var.L;
                PointF[] pointFArr2 = rb1Var.H;
                RectF rectF3 = rb1Var.M;
                PointF[] pointFArr3 = rb1Var.I;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                long j = rb1Var.N;
                if (j == 0) {
                    rb1Var.N = elapsedRealtime - 75;
                    rectF3.set(rectF);
                    rectF2.set(rectF);
                    if (pointFArr == null) {
                        rb1.i0(rectF, pointFArr2);
                        rb1.i0(rectF, pointFArr3);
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
                            ul.X1(min, rectF2, rectF3, rectF2);
                            for (int i5 = 0; i5 < 4; i5++) {
                                PointF pointF5 = pointFArr2[i5];
                                pointF5.set(ul.T1(pointF5.x, pointFArr3[i5].x, min), ul.T1(pointFArr2[i5].y, pointFArr3[i5].y, min));
                            }
                            rectF3.set(rectF);
                            if (pointFArr != null) {
                                rb1.i0(rectF3, pointFArr3);
                            } else {
                                while (b2 < 4) {
                                    PointF pointF6 = pointFArr3[b2];
                                    PointF pointF7 = pointFArr[b2];
                                    pointF6.set(pointF7.x, pointF7.y);
                                    b2++;
                                }
                            }
                            rb1Var.N = elapsedRealtime;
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
                    rb1Var.N = elapsedRealtime;
                }
                rb1Var.fragmentView.invalidate();
                break;
            case 10:
                rb1 rb1Var2 = (rb1) obj2;
                String str = (String) obj;
                qb1 qb1Var = rb1Var2.O;
                if (qb1Var != null) {
                    qb1Var.C(str);
                }
                if (rb1Var2.Y != 3) {
                    rb1Var2.finishFragment();
                    break;
                }
                break;
            case 11:
                rb1 rb1Var3 = (rb1) obj2;
                ym7 ym7Var = (ym7) obj;
                rb1Var3.h.setText(ym7Var.p);
                rb1Var3.h.animate().setDuration(200L).alpha(1.0f).setInterpolator(n63.f).start();
                qb1 qb1Var2 = rb1Var3.O;
                if (qb1Var2 != null) {
                    qb1Var2.w0(ym7Var);
                }
                ul.f3(new jb1(rb1Var3, (byte) 4), 1200L);
                break;
            case 12:
                ((CameraView) obj2).lambda$createCamera$8((CameraView.CameraGLThread) obj);
                break;
            case 13:
                ((CameraView) obj2).lambda$enableDualInternal$1((Handler) obj);
                break;
            case 14:
                ((zc1) obj2).removeView((uk5) obj);
                break;
            case 15:
                ld1 ld1Var = (ld1) obj2;
                qd1 qd1Var = (qd1) obj;
                ld1Var.b.i();
                if (qd1Var.getParent() != null) {
                    ld1Var.a.S(qd1Var);
                    break;
                }
                break;
            case 16:
                CarResultStub.lambda$notifyResults$1((Map.Entry) obj2, obj);
                break;
            case 17:
                ((cg1) obj2).g0((String) obj);
                break;
            case 18:
                dh1 dh1Var = (dh1) obj2;
                dh1Var.getClass();
                h41.b0(dh1Var).Q(R.raw.ic_ban, 36, ul.U2(fg6.a0(null, null, 2131745729, ijc.k((TLRPC.User) obj, true)))).k(false);
                dh1Var.Z0();
                break;
            case 19:
                dh1 dh1Var2 = (dh1) obj2;
                TLObject tLObject2 = (TLObject) obj;
                dh1Var2.getClass();
                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                    gu2.u(null, 2131752434, h41.b0(dh1Var2), R.raw.msg_antispam, 36);
                    break;
                } else {
                    gu2.u(null, 2131743476, tLObject2 instanceof TLRPC.TL_boolFalse ? h41.b0(dh1Var2) : h41.b0(dh1Var2), R.raw.error, 36);
                    break;
                }
            case 20:
                uh1 uh1Var = (uh1) obj2;
                uh1Var.getMessagesController().H3(null, (TLRPC.User) obj, null, uh1Var.getClassGuid(), null, false, false);
                break;
            case 21:
                ((uh1) obj2).presentFragment(gw1.ga(((TL_payments.connectedBotStarRef) obj).bot_id));
                break;
            case 22:
                ai1 ai1Var = (ai1) obj2;
                ai1Var.d = (TL_stories.TL_premium_boostsStatus) obj;
                ai1Var.I.animate().cancel();
                ai1Var.I.animate().alpha(0.0f).setDuration(100L).setStartDelay(0L).setListener(new f91((Object) ai1Var, (byte) 5));
                ai1Var.d(true);
                ai1Var.c(null);
                break;
            case 23:
                dj1 dj1Var = (dj1) obj2;
                dj1Var.getClass();
                dj1Var.presentFragment(l9b.e0((TLRPC.Chat) obj, true));
                break;
            case 24:
                List list = (List) obj;
                bj1 bj1Var = ((aj1) obj2).b;
                int i7 = bj1Var.a;
                iwb iwbVar = bj1Var.d;
                ArrayList arrayList2 = bj1Var.c;
                if (list != null && !list.isEmpty()) {
                    bj1Var.n = true;
                    arrayList2.clear();
                    arrayList2.add(0, new ig2((m14) list.get(0)));
                    if (bj1Var.w != null && bj1Var.f) {
                        arrayList2.add(0, new ig2(m14.a(i7)));
                    }
                    nvb nvbVar = bj1Var.b;
                    int b3 = nvbVar != null ? nvbVar.b() : svb.I.o();
                    for (int i8 = 1; i8 < list.size(); i8++) {
                        m14 m14Var = (m14) list.get(i8);
                        ig2 ig2Var = new ig2(m14Var);
                        m14Var.m(i7);
                        ig2Var.c = b3;
                        arrayList2.add(ig2Var);
                    }
                    for (int i9 = 0; i9 < arrayList2.size(); i9++) {
                        ig2 ig2Var2 = (ig2) arrayList2.get(i9);
                        boolean z = TextUtils.equals(bj1Var.s, ig2Var2.a()) || (TextUtils.isEmpty(bj1Var.s) && ig2Var2.a.a);
                        ig2Var2.d = z;
                        if (z) {
                            i = i9;
                        }
                    }
                    zi1 zi1Var = bj1Var.h;
                    if (zi1Var != null) {
                        zi1Var.f();
                    }
                    iwbVar.animate().alpha(1.0f).setDuration(150L).start();
                    boolean z2 = bj1Var.n;
                    wn4 wn4Var = bj1Var.e;
                    if (z2) {
                        ul.V3(wn4Var, false, 1.0f, true, true);
                    } else {
                        ul.V3(wn4Var, true, 1.0f, true, true);
                    }
                    if (i >= 0 && (iwbVar.getLayoutManager() instanceof l96)) {
                        ((l96) iwbVar.getLayoutManager()).g1(i, (ul.q.x - ul.M(83.0f)) / 2);
                        break;
                    }
                }
                break;
            case 25:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                ((nj1) obj2).l0 = tL_error == null || !tL_error.text.equals("CHANNELS_ADMIN_PUBLIC_TOO_MUCH");
                break;
            case 26:
                nj1 nj1Var = (nj1) obj2;
                TLObject tLObject3 = (TLObject) obj;
                ArrayList arrayList3 = nj1Var.h0;
                nj1Var.f0 = false;
                if (tLObject3 != null && nj1Var.getParentActivity() != null) {
                    for (int i10 = 0; i10 < arrayList3.size(); i10++) {
                        nj1Var.M.removeView((View) arrayList3.get(i10));
                    }
                    arrayList3.clear();
                    TLRPC.TL_messages_chats tL_messages_chats = (TLRPC.TL_messages_chats) tLObject3;
                    int i11 = 0;
                    while (i11 < tL_messages_chats.chats.size()) {
                        mb mbVar = new mb(nj1Var.getParentActivity(), new hj1(nj1Var, b2), false, 0);
                        mbVar.a(tL_messages_chats.chats.get(i11), i11 == tL_messages_chats.chats.size() - 1);
                        arrayList3.add(mbVar);
                        nj1Var.N.addView(mbVar, n0f.o(-1, 72));
                        i11++;
                    }
                    nj1Var.n0();
                    break;
                }
                break;
            case 27:
                ((nj1) obj2).f0((String) obj);
                break;
            case 28:
                pk1 pk1Var = (pk1) obj2;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                pk1Var.q0 = tL_premium_boostsStatus;
                if (tL_premium_boostsStatus != null) {
                    pk1Var.r0 = tL_premium_boostsStatus.level;
                }
                mhc mhcVar = pk1Var.X0;
                if (mhcVar != null && (hhcVar = mhcVar.h3) != null) {
                    hhcVar.O(true);
                    break;
                }
                break;
            default:
                ((pk1) obj2).E((TLRPC.TL_payments_starsRevenueStats) obj);
                break;
        }
    }
}
