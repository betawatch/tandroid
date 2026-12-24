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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f41 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ f41(Object obj, Object obj2, byte b) {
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
        jmc jmcVar;
        byte b = this.a;
        int i = -1;
        byte b2 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                b41 b41Var = (b41) obj2;
                CharSequence charSequence = (CharSequence) obj;
                b41Var.o = true;
                f31 f31Var = b41Var.e;
                if (f31Var instanceof g31) {
                    g31 g31Var = (g31) f31Var;
                    g31Var.b.setText(charSequence);
                    bm.T3(g31Var.d, false, false);
                    bm.T3(g31Var.b, true, false);
                }
                b41Var.i(true);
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
                e51 e51Var = (e51) obj2;
                TLObject tLObject = (TLObject) obj;
                e51Var.e = false;
                TL_account.connectedBots connectedbots = tLObject instanceof TL_account.connectedBots ? (TL_account.connectedBots) tLObject : null;
                e51Var.c = connectedbots;
                if (connectedbots != null) {
                    pk7.u1(e51Var.a).m4(e51Var.c.users, false);
                }
                e51Var.b = System.currentTimeMillis();
                e51Var.f = true;
                e51Var.d();
                break;
            case 3:
                l61 l61Var = (l61) obj2;
                ey0 ey0Var = (ey0) obj;
                int i2 = l61Var.J - 1;
                l61Var.J = i2;
                l61Var.c(i2, true);
                if (l61Var.J > 0) {
                    bm.h3(l61Var.K, 1000L);
                    break;
                } else {
                    l61Var.setClickable(true);
                    ey0Var.run();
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
                cj9 N = m71Var.b.N(i3);
                if (N != null) {
                    View view = N.a;
                    o46 o46Var = new o46(m71Var, m71Var.getParentActivity());
                    o46Var.h(true);
                    o46Var.setParentWindow(dk.N(m71Var, o46Var, view, view.getMeasuredWidth() / 2.0f, view.getMeasuredHeight() / 2.0f));
                    o46Var.setCallback(new j71(m71Var, d71Var, b2));
                    break;
                }
                break;
            case 5:
                ((i81) obj2).q0((de) obj);
                break;
            case 6:
                m99 m99Var = new m99((Context) obj2, wi6.M0(2131748842, null), ((String[]) obj)[0], wi6.M0(2131746101, null), false);
                m99Var.z0();
                m99Var.show();
                break;
            case 7:
                ((ia1) obj2).b.d0(((TLRPC.Message) o40.h(1, ((qa1) obj).c)).id, 100);
                break;
            case 8:
                ((CameraController) obj2).lambda$initCamera$2((Runnable) obj);
                break;
            case 9:
                CameraController.lambda$stopVideoRecording$16((Camera) obj2, (CameraSession) obj);
                break;
            case 10:
                wb1 wb1Var = (wb1) obj2;
                b57 b57Var = (b57) obj;
                RectF rectF = (RectF) b57Var.c;
                PointF[] pointFArr = (PointF[]) b57Var.d;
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
                            bm.Z1(min, rectF2, rectF3, rectF2);
                            for (int i5 = 0; i5 < 4; i5++) {
                                PointF pointF5 = pointFArr2[i5];
                                pointF5.set(bm.V1(pointF5.x, pointFArr3[i5].x, min), bm.V1(pointFArr2[i5].y, pointFArr3[i5].y, min));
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
                    vb1Var.x(str);
                }
                if (wb1Var2.Y != 3) {
                    wb1Var2.finishFragment();
                    break;
                }
                break;
            case 12:
                wb1 wb1Var3 = (wb1) obj2;
                wp7 wp7Var = (wp7) obj;
                wb1Var3.h.setText(wp7Var.p);
                wb1Var3.h.animate().setDuration(200L).alpha(1.0f).setInterpolator(a73.f).start();
                vb1 vb1Var2 = wb1Var3.O;
                if (vb1Var2 != null) {
                    vb1Var2.F0(wp7Var);
                }
                bm.h3(new ob1(wb1Var3, (byte) 4), 1200L);
                break;
            case 13:
                ((CameraView) obj2).lambda$createCamera$8((CameraView.CameraGLThread) obj);
                break;
            case 14:
                ((CameraView) obj2).lambda$enableDualInternal$1((Handler) obj);
                break;
            case 15:
                ((ed1) obj2).removeView((in5) obj);
                break;
            case 16:
                qd1 qd1Var = (qd1) obj2;
                vd1 vd1Var = (vd1) obj;
                qd1Var.b.u();
                if (vd1Var.getParent() != null) {
                    qd1Var.a.t0(vd1Var);
                    break;
                }
                break;
            case 17:
                CarResultStub.lambda$notifyResults$1((Map.Entry) obj2, obj);
                break;
            case 18:
                ((fg1) obj2).g0((String) obj);
                break;
            case 19:
                fh1 fh1Var = (fh1) obj2;
                fh1Var.getClass();
                j41.b0(fh1Var).Q(R.raw.ic_ban, 36, bm.W2(wi6.a0(null, null, 2131745646, moc.k((TLRPC.User) obj, true)))).k(false);
                fh1Var.a1();
                break;
            case 20:
                fh1 fh1Var2 = (fh1) obj2;
                TLObject tLObject2 = (TLObject) obj;
                fh1Var2.getClass();
                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                    xu2.u(null, 2131752435, j41.b0(fh1Var2), R.raw.msg_antispam, 36);
                    break;
                } else {
                    xu2.u(null, 2131743356, tLObject2 instanceof TLRPC.TL_boolFalse ? j41.b0(fh1Var2) : j41.b0(fh1Var2), R.raw.error, 36);
                    break;
                }
            case 21:
                wh1 wh1Var = (wh1) obj2;
                wh1Var.getMessagesController().J3(null, (TLRPC.User) obj, null, wh1Var.getClassGuid(), null, false, false);
                break;
            case 22:
                ((wh1) obj2).presentFragment(zv1.fa(((TL_payments.connectedBotStarRef) obj).bot_id));
                break;
            case 23:
                ci1 ci1Var = (ci1) obj2;
                ci1Var.d = (TL_stories.TL_premium_boostsStatus) obj;
                ci1Var.I.animate().cancel();
                ci1Var.I.animate().alpha(0.0f).setDuration(100L).setStartDelay(0L).setListener(new l91((Object) ci1Var, (byte) 5));
                ci1Var.d(true);
                ci1Var.c(null);
                break;
            case 24:
                fj1 fj1Var = (fj1) obj2;
                fj1Var.getClass();
                fj1Var.presentFragment(pdb.e0((TLRPC.Chat) obj, true));
                break;
            case 25:
                List list = (List) obj;
                dj1 dj1Var = ((cj1) obj2).b;
                int i7 = dj1Var.a;
                f1c f1cVar = dj1Var.d;
                ArrayList arrayList2 = dj1Var.c;
                if (list != null && !list.isEmpty()) {
                    dj1Var.n = true;
                    arrayList2.clear();
                    arrayList2.add(0, new ug2((e24) list.get(0)));
                    if (dj1Var.w != null && dj1Var.f) {
                        arrayList2.add(0, new ug2(e24.a(i7)));
                    }
                    k0c k0cVar = dj1Var.b;
                    int a = k0cVar != null ? k0cVar.a() : p0c.I.o();
                    for (int i8 = 1; i8 < list.size(); i8++) {
                        e24 e24Var = (e24) list.get(i8);
                        ug2 ug2Var = new ug2(e24Var);
                        e24Var.m(i7);
                        ug2Var.c = a;
                        arrayList2.add(ug2Var);
                    }
                    for (int i9 = 0; i9 < arrayList2.size(); i9++) {
                        ug2 ug2Var2 = (ug2) arrayList2.get(i9);
                        boolean z = TextUtils.equals(dj1Var.s, ug2Var2.a()) || (TextUtils.isEmpty(dj1Var.s) && ug2Var2.a.a);
                        ug2Var2.d = z;
                        if (z) {
                            i = i9;
                        }
                    }
                    bj1 bj1Var = dj1Var.h;
                    if (bj1Var != null) {
                        bj1Var.f();
                    }
                    f1cVar.animate().alpha(1.0f).setDuration(150L).start();
                    boolean z2 = dj1Var.n;
                    po4 po4Var = dj1Var.e;
                    if (z2) {
                        bm.X3(po4Var, false, 1.0f, true, true);
                    } else {
                        bm.X3(po4Var, true, 1.0f, true, true);
                    }
                    if (i >= 0 && (f1cVar.getLayoutManager() instanceof cc6)) {
                        ((cc6) f1cVar.getLayoutManager()).g1(i, (bm.q.x - bm.M(83.0f)) / 2);
                        break;
                    }
                }
                break;
            case 26:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                ((pj1) obj2).k0 = tL_error == null || !tL_error.text.equals("CHANNELS_ADMIN_PUBLIC_TOO_MUCH");
                break;
            case 27:
                pj1 pj1Var = (pj1) obj2;
                TLObject tLObject3 = (TLObject) obj;
                ArrayList arrayList3 = pj1Var.g0;
                pj1Var.e0 = false;
                if (tLObject3 != null && pj1Var.getParentActivity() != null) {
                    for (int i10 = 0; i10 < arrayList3.size(); i10++) {
                        pj1Var.M.removeView((View) arrayList3.get(i10));
                    }
                    arrayList3.clear();
                    TLRPC.TL_messages_chats tL_messages_chats = (TLRPC.TL_messages_chats) tLObject3;
                    int i11 = 0;
                    while (i11 < tL_messages_chats.chats.size()) {
                        nb nbVar = new nb(pj1Var.getParentActivity(), new ij1(pj1Var, b2), false, 0);
                        nbVar.a(tL_messages_chats.chats.get(i11), i11 == tL_messages_chats.chats.size() - 1);
                        arrayList3.add(nbVar);
                        pj1Var.M.addView(nbVar, o6f.o(-1, 72));
                        i11++;
                    }
                    pj1Var.m0();
                    break;
                }
                break;
            case 28:
                ((pj1) obj2).d0((String) obj);
                break;
            default:
                sk1 sk1Var = (sk1) obj2;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                sk1Var.q0 = tL_premium_boostsStatus;
                if (tL_premium_boostsStatus != null) {
                    sk1Var.r0 = tL_premium_boostsStatus.level;
                }
                pmc pmcVar = sk1Var.X0;
                if (pmcVar != null && (jmcVar = pmcVar.g3) != null) {
                    jmcVar.O(true);
                    break;
                }
                break;
        }
    }
}
