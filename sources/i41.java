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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i41 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ i41(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0380  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0384 A[ADDED_TO_REGION, LOOP:6: B:169:0x0384->B:170:0x0386, LOOP_START, PHI: r10
      0x0384: PHI (r10v1 byte) = (r10v0 byte), (r10v9 byte) binds: [B:166:0x037e, B:170:0x0386] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        rjc rjcVar;
        byte b = this.a;
        int i = -1;
        byte b2 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                e41 e41Var = (e41) obj2;
                CharSequence charSequence = (CharSequence) obj;
                e41Var.o = true;
                i31 i31Var = e41Var.e;
                if (i31Var instanceof j31) {
                    j31 j31Var = (j31) i31Var;
                    j31Var.b.setText(charSequence);
                    bm.S3(j31Var.d, false, false);
                    bm.S3(j31Var.b, true, false);
                }
                e41Var.i(true);
                break;
            case 1:
                boolean[] zArr = (boolean[]) obj2;
                bh2 bh2Var = (bh2) obj;
                if (!zArr[0]) {
                    zArr[0] = true;
                    bh2Var.run();
                    break;
                }
                break;
            case 2:
                h51 h51Var = (h51) obj2;
                TLObject tLObject = (TLObject) obj;
                h51Var.e = false;
                TL_account.connectedBots connectedbots = tLObject instanceof TL_account.connectedBots ? (TL_account.connectedBots) tLObject : null;
                h51Var.c = connectedbots;
                if (connectedbots != null) {
                    lj7.s1(h51Var.a).k4(h51Var.c.users, false);
                }
                h51Var.b = System.currentTimeMillis();
                h51Var.f = true;
                h51Var.d();
                break;
            case 3:
                o61 o61Var = (o61) obj2;
                iy0 iy0Var = (iy0) obj;
                int i2 = o61Var.J - 1;
                o61Var.J = i2;
                o61Var.c(i2, true);
                if (o61Var.J > 0) {
                    bm.g3(o61Var.K, 1000L);
                    break;
                } else {
                    o61Var.setClickable(true);
                    iy0Var.run();
                    break;
                }
            case 4:
                p71 p71Var = (p71) obj2;
                g71 g71Var = (g71) obj;
                ArrayList arrayList = p71Var.c;
                int i3 = 0;
                while (true) {
                    if (i3 >= arrayList.size()) {
                        i3 = 0;
                    } else if (((o71) arrayList.get(i3)).c == null || ((o71) arrayList.get(i3)).c.a != g71Var.a) {
                        i3++;
                    }
                }
                eh9 M = p71Var.b.M(i3);
                if (M != null) {
                    View view = M.a;
                    a46 a46Var = new a46(p71Var, p71Var.getParentActivity());
                    a46Var.h(true);
                    a46Var.setParentWindow(dk.N(p71Var, a46Var, view, view.getMeasuredWidth() / 2.0f, view.getMeasuredHeight() / 2.0f));
                    a46Var.setCallback(new m71(p71Var, g71Var, b2));
                    break;
                }
                break;
            case 5:
                ((l81) obj2).q0((de) obj);
                break;
            case 6:
                o79 o79Var = new o79((Context) obj2, hi6.M0(2131748891, null), ((String[]) obj)[0], hi6.M0(2131746151, null), false);
                o79Var.y0();
                o79Var.show();
                break;
            case 7:
                ((la1) obj2).b.e0(((TLRPC.Message) o40.h(1, ((ta1) obj).c)).id, 100);
                break;
            case 8:
                ((CameraController) obj2).lambda$initCamera$2((Runnable) obj);
                break;
            case 9:
                CameraController.lambda$stopVideoRecording$16((Camera) obj2, (CameraSession) obj);
                break;
            case 10:
                zb1 zb1Var = (zb1) obj2;
                v37 v37Var = (v37) obj;
                RectF rectF = (RectF) v37Var.c;
                PointF[] pointFArr = (PointF[]) v37Var.d;
                RectF rectF2 = zb1Var.L;
                PointF[] pointFArr2 = zb1Var.H;
                RectF rectF3 = zb1Var.M;
                PointF[] pointFArr3 = zb1Var.I;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                long j = zb1Var.N;
                if (j == 0) {
                    zb1Var.N = elapsedRealtime - 75;
                    rectF3.set(rectF);
                    rectF2.set(rectF);
                    if (pointFArr == null) {
                        zb1.j0(rectF, pointFArr2);
                        zb1.j0(rectF, pointFArr3);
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
                            bm.Y1(min, rectF2, rectF3, rectF2);
                            for (int i5 = 0; i5 < 4; i5++) {
                                PointF pointF5 = pointFArr2[i5];
                                pointF5.set(bm.U1(pointF5.x, pointFArr3[i5].x, min), bm.U1(pointFArr2[i5].y, pointFArr3[i5].y, min));
                            }
                            rectF3.set(rectF);
                            if (pointFArr != null) {
                                zb1.j0(rectF3, pointFArr3);
                            } else {
                                while (b2 < 4) {
                                    PointF pointF6 = pointFArr3[b2];
                                    PointF pointF7 = pointFArr[b2];
                                    pointF6.set(pointF7.x, pointF7.y);
                                    b2++;
                                }
                            }
                            zb1Var.N = elapsedRealtime;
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
                    zb1Var.N = elapsedRealtime;
                }
                zb1Var.fragmentView.invalidate();
                break;
            case 11:
                zb1 zb1Var2 = (zb1) obj2;
                String str = (String) obj;
                yb1 yb1Var = zb1Var2.O;
                if (yb1Var != null) {
                    yb1Var.I(str);
                }
                if (zb1Var2.Y != 3) {
                    zb1Var2.finishFragment();
                    break;
                }
                break;
            case 12:
                zb1 zb1Var3 = (zb1) obj2;
                ro7 ro7Var = (ro7) obj;
                zb1Var3.h.setText(ro7Var.p);
                zb1Var3.h.animate().setDuration(200L).alpha(1.0f).setInterpolator(f73.f).start();
                yb1 yb1Var2 = zb1Var3.O;
                if (yb1Var2 != null) {
                    yb1Var2.P1(ro7Var);
                }
                bm.g3(new rb1(zb1Var3, (byte) 4), 1200L);
                break;
            case 13:
                ((CameraView) obj2).lambda$createCamera$8((CameraView.CameraGLThread) obj);
                break;
            case 14:
                ((CameraView) obj2).lambda$enableDualInternal$1((Handler) obj);
                break;
            case 15:
                ((hd1) obj2).removeView((um5) obj);
                break;
            case 16:
                td1 td1Var = (td1) obj2;
                yd1 yd1Var = (yd1) obj;
                td1Var.b.o();
                if (yd1Var.getParent() != null) {
                    td1Var.a.g0(yd1Var);
                    break;
                }
                break;
            case 17:
                CarResultStub.lambda$notifyResults$1((Map.Entry) obj2, obj);
                break;
            case 18:
                ((ig1) obj2).h0((String) obj);
                break;
            case 19:
                ih1 ih1Var = (ih1) obj2;
                ih1Var.getClass();
                m41.b0(ih1Var).Q(R.raw.ic_ban, 36, bm.V2(hi6.a0(null, null, 2131745696, rlc.k((TLRPC.User) obj, true)))).k(false);
                ih1Var.a1();
                break;
            case 20:
                ih1 ih1Var2 = (ih1) obj2;
                TLObject tLObject2 = (TLObject) obj;
                ih1Var2.getClass();
                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                    zu2.u(null, 2131752435, m41.b0(ih1Var2), R.raw.msg_antispam, 36);
                    break;
                } else {
                    zu2.u(null, 2131743437, tLObject2 instanceof TLRPC.TL_boolFalse ? m41.b0(ih1Var2) : m41.b0(ih1Var2), R.raw.error, 36);
                    break;
                }
            case 21:
                zh1 zh1Var = (zh1) obj2;
                zh1Var.getMessagesController().H3(null, (TLRPC.User) obj, null, zh1Var.getClassGuid(), null, false, false);
                break;
            case 22:
                ((zh1) obj2).presentFragment(gw1.da(((TL_payments.connectedBotStarRef) obj).bot_id));
                break;
            case 23:
                fi1 fi1Var = (fi1) obj2;
                fi1Var.d = (TL_stories.TL_premium_boostsStatus) obj;
                fi1Var.I.animate().cancel();
                fi1Var.I.animate().alpha(0.0f).setDuration(100L).setStartDelay(0L).setListener(new o91((Object) fi1Var, (byte) 5));
                fi1Var.d(true);
                fi1Var.c(null);
                break;
            case 24:
                ij1 ij1Var = (ij1) obj2;
                ij1Var.getClass();
                ij1Var.presentFragment(sbb.f0((TLRPC.Chat) obj, true));
                break;
            case 25:
                List list = (List) obj;
                gj1 gj1Var = ((fj1) obj2).b;
                int i7 = gj1Var.a;
                syb sybVar = gj1Var.d;
                ArrayList arrayList2 = gj1Var.c;
                if (list != null && !list.isEmpty()) {
                    gj1Var.n = true;
                    arrayList2.clear();
                    arrayList2.add(0, new ug2((e24) list.get(0)));
                    if (gj1Var.w != null && gj1Var.f) {
                        arrayList2.add(0, new ug2(e24.a(i7)));
                    }
                    yxb yxbVar = gj1Var.b;
                    int a = yxbVar != null ? yxbVar.a() : cyb.I.o();
                    for (int i8 = 1; i8 < list.size(); i8++) {
                        e24 e24Var = (e24) list.get(i8);
                        ug2 ug2Var = new ug2(e24Var);
                        e24Var.m(i7);
                        ug2Var.c = a;
                        arrayList2.add(ug2Var);
                    }
                    for (int i9 = 0; i9 < arrayList2.size(); i9++) {
                        ug2 ug2Var2 = (ug2) arrayList2.get(i9);
                        boolean z = TextUtils.equals(gj1Var.s, ug2Var2.a()) || (TextUtils.isEmpty(gj1Var.s) && ug2Var2.a.a);
                        ug2Var2.d = z;
                        if (z) {
                            i = i9;
                        }
                    }
                    ej1 ej1Var = gj1Var.h;
                    if (ej1Var != null) {
                        ej1Var.f();
                    }
                    sybVar.animate().alpha(1.0f).setDuration(150L).start();
                    boolean z2 = gj1Var.n;
                    qo4 qo4Var = gj1Var.e;
                    if (z2) {
                        bm.W3(qo4Var, false, 1.0f, true, true);
                    } else {
                        bm.W3(qo4Var, true, 1.0f, true, true);
                    }
                    if (i >= 0 && (sybVar.getLayoutManager() instanceof nb6)) {
                        ((nb6) sybVar.getLayoutManager()).g1(i, (bm.q.x - bm.M(83.0f)) / 2);
                        break;
                    }
                }
                break;
            case 26:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                ((sj1) obj2).k0 = tL_error == null || !tL_error.text.equals("CHANNELS_ADMIN_PUBLIC_TOO_MUCH");
                break;
            case 27:
                sj1 sj1Var = (sj1) obj2;
                TLObject tLObject3 = (TLObject) obj;
                ArrayList arrayList3 = sj1Var.g0;
                sj1Var.e0 = false;
                if (tLObject3 != null && sj1Var.getParentActivity() != null) {
                    for (int i10 = 0; i10 < arrayList3.size(); i10++) {
                        sj1Var.M.removeView((View) arrayList3.get(i10));
                    }
                    arrayList3.clear();
                    TLRPC.TL_messages_chats tL_messages_chats = (TLRPC.TL_messages_chats) tLObject3;
                    int i11 = 0;
                    while (i11 < tL_messages_chats.chats.size()) {
                        nb nbVar = new nb(sj1Var.getParentActivity(), new lj1(sj1Var, b2), false, 0);
                        nbVar.a(tL_messages_chats.chats.get(i11), i11 == tL_messages_chats.chats.size() - 1);
                        arrayList3.add(nbVar);
                        sj1Var.M.addView(nbVar, h3f.o(-1, 72));
                        i11++;
                    }
                    sj1Var.n0();
                    break;
                }
                break;
            case 28:
                ((sj1) obj2).e0((String) obj);
                break;
            default:
                vk1 vk1Var = (vk1) obj2;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                vk1Var.q0 = tL_premium_boostsStatus;
                if (tL_premium_boostsStatus != null) {
                    vk1Var.r0 = tL_premium_boostsStatus.level;
                }
                wjc wjcVar = vk1Var.X0;
                if (wjcVar != null && (rjcVar = wjcVar.h3) != null) {
                    rjcVar.O(true);
                    break;
                }
                break;
        }
    }
}
