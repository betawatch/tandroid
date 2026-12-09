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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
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
        bic bicVar;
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
                tg2 tg2Var = (tg2) obj;
                if (!zArr[0]) {
                    zArr[0] = true;
                    tg2Var.run();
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
                    xi7.s1(h51Var.a).k4(h51Var.c.users, false);
                }
                h51Var.b = System.currentTimeMillis();
                h51Var.f = true;
                h51Var.d();
                break;
            case 3:
                l61 l61Var = (l61) obj2;
                iy0 iy0Var = (iy0) obj;
                int i2 = l61Var.J - 1;
                l61Var.J = i2;
                l61Var.c(i2, true);
                if (l61Var.J > 0) {
                    bm.g3(l61Var.K, 1000L);
                    break;
                } else {
                    l61Var.setClickable(true);
                    iy0Var.run();
                    break;
                }
            case 4:
                m71 m71Var = (m71) obj2;
                d71 d71Var = (d71) obj;
                ArrayList arrayList = m71Var.c;
                int i3 = 0;
                while (true) {
                    if (i3 >= arrayList.size()) {
                        i3 = 0;
                    } else if (((l71) arrayList.get(i3)).c == null || ((l71) arrayList.get(i3)).c.a != d71Var.a) {
                        i3++;
                    }
                }
                ig9 L = m71Var.b.L(i3);
                if (L != null) {
                    View view = L.a;
                    e36 e36Var = new e36(m71Var, m71Var.getParentActivity());
                    e36Var.h(true);
                    e36Var.setParentWindow(dk.N(m71Var, e36Var, view, view.getMeasuredWidth() / 2.0f, view.getMeasuredHeight() / 2.0f));
                    e36Var.setCallback(new j71(m71Var, d71Var, b2));
                    break;
                }
                break;
            case 5:
                ((i81) obj2).p0((de) obj);
                break;
            case 6:
                u69 u69Var = new u69((Context) obj2, kh6.M0(2131748908, null), ((String[]) obj)[0], kh6.M0(2131746175, null), false);
                u69Var.y0();
                u69Var.show();
                break;
            case 7:
                ((ia1) obj2).b.d0(((TLRPC.Message) k10.g(1, ((qa1) obj).c)).id, 100);
                break;
            case 8:
                ((CameraController) obj2).lambda$initCamera$2((Runnable) obj);
                break;
            case 9:
                CameraController.lambda$stopVideoRecording$16((Camera) obj2, (CameraSession) obj);
                break;
            case 10:
                wb1 wb1Var = (wb1) obj2;
                j37 j37Var = (j37) obj;
                RectF rectF = (RectF) j37Var.c;
                PointF[] pointFArr = (PointF[]) j37Var.d;
                RectF rectF2 = wb1Var.L;
                PointF[] pointFArr2 = wb1Var.H;
                RectF rectF3 = wb1Var.M;
                PointF[] pointFArr3 = wb1Var.I;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                long j = wb1Var.N;
                if (j == 0) {
                    wb1Var.N = elapsedRealtime - 75;
                    rectF3.set(rectF);
                    rectF2.set(rectF);
                    if (pointFArr == null) {
                        wb1.i0(rectF, pointFArr2);
                        wb1.i0(rectF, pointFArr3);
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
                                wb1.i0(rectF3, pointFArr3);
                            } else {
                                while (b2 < 4) {
                                    PointF pointF6 = pointFArr3[b2];
                                    PointF pointF7 = pointFArr[b2];
                                    pointF6.set(pointF7.x, pointF7.y);
                                    b2++;
                                }
                            }
                            wb1Var.N = elapsedRealtime;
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
                    wb1Var.N = elapsedRealtime;
                }
                wb1Var.fragmentView.invalidate();
                break;
            case 11:
                wb1 wb1Var2 = (wb1) obj2;
                String str = (String) obj;
                vb1 vb1Var = wb1Var2.O;
                if (vb1Var != null) {
                    vb1Var.C(str);
                }
                if (wb1Var2.Y != 3) {
                    wb1Var2.finishFragment();
                    break;
                }
                break;
            case 12:
                wb1 wb1Var3 = (wb1) obj2;
                eo7 eo7Var = (eo7) obj;
                wb1Var3.h.setText(eo7Var.p);
                wb1Var3.h.animate().setDuration(200L).alpha(1.0f).setInterpolator(t63.f).start();
                vb1 vb1Var2 = wb1Var3.O;
                if (vb1Var2 != null) {
                    vb1Var2.w0(eo7Var);
                }
                bm.g3(new ob1(wb1Var3, (byte) 4), 1200L);
                break;
            case 13:
                ((CameraView) obj2).lambda$createCamera$8((CameraView.CameraGLThread) obj);
                break;
            case 14:
                ((CameraView) obj2).lambda$enableDualInternal$1((Handler) obj);
                break;
            case 15:
                ((ed1) obj2).removeView((yl5) obj);
                break;
            case 16:
                qd1 qd1Var = (qd1) obj2;
                vd1 vd1Var = (vd1) obj;
                qd1Var.b.i();
                if (vd1Var.getParent() != null) {
                    qd1Var.a.V(vd1Var);
                    break;
                }
                break;
            case 17:
                CarResultStub.lambda$notifyResults$1((Map.Entry) obj2, obj);
                break;
            case 18:
                ((gg1) obj2).g0((String) obj);
                break;
            case 19:
                hh1 hh1Var = (hh1) obj2;
                hh1Var.getClass();
                m41.b0(hh1Var).Q(R.raw.ic_ban, 36, bm.V2(kh6.a0(null, null, 2131745720, bkc.k((TLRPC.User) obj, true)))).k(false);
                hh1Var.Z0();
                break;
            case 20:
                hh1 hh1Var2 = (hh1) obj2;
                TLObject tLObject2 = (TLObject) obj;
                hh1Var2.getClass();
                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                    lu2.u(null, 2131752434, m41.b0(hh1Var2), R.raw.msg_antispam, 36);
                    break;
                } else {
                    lu2.u(null, 2131743467, tLObject2 instanceof TLRPC.TL_boolFalse ? m41.b0(hh1Var2) : m41.b0(hh1Var2), R.raw.error, 36);
                    break;
                }
            case 21:
                yh1 yh1Var = (yh1) obj2;
                yh1Var.getMessagesController().H3(null, (TLRPC.User) obj, null, yh1Var.getClassGuid(), null, false, false);
                break;
            case 22:
                ((yh1) obj2).presentFragment(kw1.ga(((TL_payments.connectedBotStarRef) obj).bot_id));
                break;
            case 23:
                ei1 ei1Var = (ei1) obj2;
                ei1Var.d = (TL_stories.TL_premium_boostsStatus) obj;
                ei1Var.I.animate().cancel();
                ei1Var.I.animate().alpha(0.0f).setDuration(100L).setStartDelay(0L).setListener(new l91((Object) ei1Var, (byte) 5));
                ei1Var.d(true);
                ei1Var.c(null);
                break;
            case 24:
                hj1 hj1Var = (hj1) obj2;
                hj1Var.getClass();
                hj1Var.presentFragment(hab.e0((TLRPC.Chat) obj, true));
                break;
            case 25:
                List list = (List) obj;
                fj1 fj1Var = ((ej1) obj2).b;
                int i7 = fj1Var.a;
                dxb dxbVar = fj1Var.d;
                ArrayList arrayList2 = fj1Var.c;
                if (list != null && !list.isEmpty()) {
                    fj1Var.n = true;
                    arrayList2.clear();
                    arrayList2.add(0, new mg2((r14) list.get(0)));
                    if (fj1Var.w != null && fj1Var.f) {
                        arrayList2.add(0, new mg2(r14.a(i7)));
                    }
                    iwb iwbVar = fj1Var.b;
                    int b3 = iwbVar != null ? iwbVar.b() : nwb.I.o();
                    for (int i8 = 1; i8 < list.size(); i8++) {
                        r14 r14Var = (r14) list.get(i8);
                        mg2 mg2Var = new mg2(r14Var);
                        r14Var.m(i7);
                        mg2Var.c = b3;
                        arrayList2.add(mg2Var);
                    }
                    for (int i9 = 0; i9 < arrayList2.size(); i9++) {
                        mg2 mg2Var2 = (mg2) arrayList2.get(i9);
                        boolean z = TextUtils.equals(fj1Var.s, mg2Var2.a()) || (TextUtils.isEmpty(fj1Var.s) && mg2Var2.a.a);
                        mg2Var2.d = z;
                        if (z) {
                            i = i9;
                        }
                    }
                    dj1 dj1Var = fj1Var.h;
                    if (dj1Var != null) {
                        dj1Var.f();
                    }
                    dxbVar.animate().alpha(1.0f).setDuration(150L).start();
                    boolean z2 = fj1Var.n;
                    bo4 bo4Var = fj1Var.e;
                    if (z2) {
                        bm.W3(bo4Var, false, 1.0f, true, true);
                    } else {
                        bm.W3(bo4Var, true, 1.0f, true, true);
                    }
                    if (i >= 0 && (dxbVar.getLayoutManager() instanceof ra6)) {
                        ((ra6) dxbVar.getLayoutManager()).g1(i, (bm.q.x - bm.M(83.0f)) / 2);
                        break;
                    }
                }
                break;
            case 26:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                ((rj1) obj2).l0 = tL_error == null || !tL_error.text.equals("CHANNELS_ADMIN_PUBLIC_TOO_MUCH");
                break;
            case 27:
                rj1 rj1Var = (rj1) obj2;
                TLObject tLObject3 = (TLObject) obj;
                ArrayList arrayList3 = rj1Var.h0;
                rj1Var.f0 = false;
                if (tLObject3 != null && rj1Var.getParentActivity() != null) {
                    for (int i10 = 0; i10 < arrayList3.size(); i10++) {
                        rj1Var.M.removeView((View) arrayList3.get(i10));
                    }
                    arrayList3.clear();
                    TLRPC.TL_messages_chats tL_messages_chats = (TLRPC.TL_messages_chats) tLObject3;
                    int i11 = 0;
                    while (i11 < tL_messages_chats.chats.size()) {
                        nb nbVar = new nb(rj1Var.getParentActivity(), new lj1(rj1Var, b2), false, 0);
                        nbVar.a(tL_messages_chats.chats.get(i11), i11 == tL_messages_chats.chats.size() - 1);
                        arrayList3.add(nbVar);
                        rj1Var.N.addView(nbVar, k1f.o(-1, 72));
                        i11++;
                    }
                    rj1Var.n0();
                    break;
                }
                break;
            case 28:
                ((rj1) obj2).f0((String) obj);
                break;
            default:
                vk1 vk1Var = (vk1) obj2;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                vk1Var.q0 = tL_premium_boostsStatus;
                if (tL_premium_boostsStatus != null) {
                    vk1Var.r0 = tL_premium_boostsStatus.level;
                }
                gic gicVar = vk1Var.X0;
                if (gicVar != null && (bicVar = gicVar.h3) != null) {
                    bicVar.O(true);
                    break;
                }
                break;
        }
    }
}
