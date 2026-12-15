// default package

import android.graphics.Bitmap;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.os.Bundle;
import android.view.View;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_fragment;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.v;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bl8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ bl8(qna qnaVar, ro6 ro6Var, int i, byte b) {
        this.a = b;
        this.b = qnaVar;
        this.c = ro6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:149:0x03c1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        vt4 vt4Var;
        vt4 vt4Var2;
        v71 v71Var;
        Object obj = null;
        int i = 0;
        Object[] objArr = 0;
        switch (this.a) {
            case 0:
                v vVar = (v) this.b;
                vl8 vl8Var = (vl8) this.c;
                vVar.r.r4 = false;
                if (vl8Var.s) {
                    return;
                }
                vl8Var.a.v0(false, true);
                return;
            case 1:
                kk8 kk8Var = (kk8) this.b;
                Runnable runnable = (Runnable) this.c;
                if (kk8Var.b.o4 == runnable) {
                    runnable.run();
                    return;
                }
                return;
            case 2:
                en8 en8Var = (en8) this.b;
                SurfaceTexture surfaceTexture = (SurfaceTexture) this.c;
                if (en8Var.a == surfaceTexture && en8Var.getSurfaceTexture() == null) {
                    en8Var.setSurfaceTexture(surfaceTexture);
                    return;
                }
                return;
            case 3:
                ar8 ar8Var = (ar8) this.b;
                bm.g((String) this.c);
                ar8Var.b(true);
                return;
            case 4:
                ar8 ar8Var2 = (ar8) this.b;
                bm.g(xa7.h0(((TLRPC.PollAnswer) this.c).text, false));
                ar8Var2.b(true);
                return;
            case 5:
                ar8 ar8Var3 = (ar8) this.b;
                byte[] bArr = (byte[]) this.c;
                nga B = nga.B(ar8Var3.I.K1);
                xa7 xa7Var = ar8Var3.I;
                if (xa7Var != null && (xa7.n1(xa7Var) instanceof TLRPC.TL_messageMediaPoll)) {
                    long B0 = xa7.B0(xa7Var.k);
                    int f1 = xa7Var.f1();
                    TLRPC.TL_messages_deletePollAnswer tL_messages_deletePollAnswer = new TLRPC.TL_messages_deletePollAnswer();
                    tL_messages_deletePollAnswer.peer = B.getMessagesController().j1(B0);
                    tL_messages_deletePollAnswer.msg_id = f1;
                    tL_messages_deletePollAnswer.option = bArr;
                    ConnectionsManager connectionsManager = B.getConnectionsManager();
                    qr3 qr3Var = Utilities.d;
                    Objects.requireNonNull(qr3Var);
                    connectionsManager.sendRequestTyped(tL_messages_deletePollAnswer, new wg2(qr3Var, objArr == true ? 1 : 0), new cr8(B, (byte) 22));
                }
                ar8Var3.b(true);
                return;
            case 6:
                an2 an2Var = (an2) this.b;
                id2 id2Var = (id2) this.c;
                an2Var.getClass();
                id2Var.run();
                an2Var.a.remove(id2Var);
                return;
            case 7:
                ds8 ds8Var = (ds8) this.b;
                TLObject tLObject = (TLObject) this.c;
                ds8Var.N = false;
                if (tLObject instanceof TLRPC.SearchPostsFlood) {
                    TLRPC.SearchPostsFlood searchPostsFlood = (TLRPC.SearchPostsFlood) tLObject;
                    ds8Var.d = searchPostsFlood;
                    if (searchPostsFlood.query_is_free) {
                        ds8Var.a(false);
                        return;
                    } else {
                        ds8Var.d();
                        ds8Var.c.h3.O(true);
                        return;
                    }
                }
                return;
            case 8:
                ((qmc) this.b).a((Bitmap) this.c);
                return;
            case 9:
                ((gv8) this.b).k((whb) this.c);
                return;
            case 10:
                jp3 jp3Var = (jp3) this.b;
                whb whbVar = (whb) this.c;
                gv8 gv8Var = (gv8) jp3Var.d;
                Bitmap bitmap = gv8Var.a;
                if (bitmap != null) {
                    bitmap.recycle();
                    if (whbVar.M0 == gv8Var.a) {
                        whbVar.M0 = null;
                    }
                    gv8Var.a = null;
                    gv8Var.invalidate();
                    return;
                }
                return;
            case 11:
                qv8 qv8Var = (qv8) this.b;
                ov8 ov8Var = (ov8) this.c;
                synchronized (qv8Var.a) {
                    if (qv8Var.f) {
                        return;
                    }
                    ArrayList arrayList = (ArrayList) qv8Var.d.get(ov8Var);
                    if (arrayList != null) {
                        int size = arrayList.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj2 = arrayList.get(i2);
                            i2++;
                            if (((pv8) obj2).a != null) {
                                mv8 mv8Var = (mv8) qv8Var.c.get(ov8Var);
                                if (mv8Var != null) {
                                    vt4Var2 = mv8Var.a;
                                } else {
                                    byte b = 18;
                                    if (qv8Var.a()) {
                                        try {
                                            w86 c = qv8Var.h.a.c(ov8Var.a, ov8Var.b);
                                            c.b();
                                            vt4Var = new vt4(c, obj, b);
                                        } catch (LinkageError | OutOfMemoryError | RuntimeException e) {
                                            try {
                                                zf4.g(e, true);
                                            } catch (LinkageError | RuntimeException unused) {
                                            }
                                            vt4Var = new vt4(obj, e, b);
                                        }
                                        synchronized (qv8Var.a) {
                                            if (qv8Var.f) {
                                                return;
                                            }
                                            if (mv8Var == null && ((Throwable) vt4Var.c) == null) {
                                                qv8Var.c(ov8Var, vt4Var);
                                            }
                                            ArrayList arrayList2 = (ArrayList) qv8Var.d.remove(ov8Var);
                                            if (arrayList2 != null) {
                                                int size2 = arrayList2.size();
                                                while (i < size2) {
                                                    Object obj3 = arrayList2.get(i);
                                                    i++;
                                                    pv8 pv8Var = (pv8) obj3;
                                                    try {
                                                        nv8 nv8Var = pv8Var.a;
                                                        pv8Var.a = null;
                                                        if (nv8Var != null) {
                                                            nv8Var.a(vt4Var);
                                                        }
                                                    } catch (LinkageError | RuntimeException e2) {
                                                        try {
                                                            zf4.g(e2, true);
                                                        } catch (LinkageError | RuntimeException unused2) {
                                                        }
                                                    }
                                                }
                                                return;
                                            }
                                            return;
                                        }
                                    }
                                    vt4Var2 = new vt4(obj, qv8Var.n, b);
                                }
                                vt4Var = vt4Var2;
                                synchronized (qv8Var.a) {
                                }
                            }
                        }
                    }
                    qv8Var.d.remove(ov8Var);
                    return;
                }
            case 12:
                ((PrivacyControlActivity) this.b).J0((TLObject) this.c);
                return;
            case 13:
                PrivacyControlActivity privacyControlActivity = (PrivacyControlActivity) this.b;
                boolean[] zArr = (boolean[]) this.c;
                privacyControlActivity.getClass();
                zArr[0] = true;
                if (zArr[1]) {
                    privacyControlActivity.C0();
                    return;
                }
                return;
            case 14:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) this.b;
                privacySettingsActivity.d = (TL_account.Password) this.c;
                privacySettingsActivity.C0();
                return;
            case 15:
                PrivacySettingsActivity privacySettingsActivity2 = (PrivacySettingsActivity) this.b;
                tub tubVar = (tub) this.c;
                boolean z = !privacySettingsActivity2.W;
                privacySettingsActivity2.W = z;
                tubVar.setChecked(z);
                return;
            case 16:
                ((nw8) this.b).getMessagesController().u5(null, ((Long) this.c).longValue());
                return;
            case 17:
                sx8 sx8Var = (sx8) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                ArrayList arrayList4 = sx8Var.a;
                int i3 = sx8Var.s;
                int size3 = arrayList3.size();
                sx8Var.s = size3;
                if (i3 != size3 && sx8Var.Q != null) {
                    sx8Var.g();
                }
                int size4 = arrayList4.size();
                for (int i4 = 0; i4 < size4; i4++) {
                    px8 px8Var = (px8) arrayList4.get(i4);
                    if (px8Var.o && !px8Var.p) {
                        arrayList3.add(px8Var);
                    } else if (sx8.i(px8Var.a, arrayList3) == null) {
                        sx8 sx8Var2 = px8Var.y;
                        float f = sx8Var2.L;
                        RectF rectF = px8Var.c;
                        RectF rectF2 = px8Var.f;
                        lh6 lh6Var = px8Var.r;
                        if (lh6Var != null) {
                            lh6Var.a();
                            px8Var.t = false;
                            px8Var.s = false;
                        }
                        px8Var.o = true;
                        Object[] objArr2 = rectF.left - 1.0f <= f;
                        Object[] objArr3 = rectF.right + 1.0f >= ((float) sx8Var2.getMeasuredWidth()) - f;
                        if (objArr2 != false && objArr3 != false) {
                            objArr3 = false;
                            objArr2 = false;
                        }
                        px8Var.g.set(rectF);
                        rectF2.set(rectF);
                        if (objArr2 == true) {
                            rectF2.right = rectF2.left;
                        } else if (objArr3 == true) {
                            rectF2.left = rectF2.right;
                        } else {
                            byte b2 = px8Var.a;
                            if ((b2 == 3 || b2 == 2) && sx8Var2.F == 1) {
                                rectF2.left = rectF2.right;
                            } else {
                                float centerX = rectF2.centerX();
                                rectF2.right = centerX;
                                rectF2.left = centerX;
                            }
                        }
                        px8Var.e.e(true, 0.0f);
                        arrayList3.add(px8Var);
                    }
                }
                arrayList4.clear();
                arrayList4.addAll(arrayList3);
                sx8Var.invalidate();
                return;
            case 18:
                sx8 sx8Var3 = (sx8) this.b;
                px8 px8Var2 = (px8) this.c;
                rx8 rx8Var = sx8Var3.y;
                byte b3 = px8Var2.a;
                RectF rectF3 = px8Var2.d;
                float f2 = rectF3.left;
                float f3 = rectF3.top;
                ProfileActivity profileActivity = ((tx8) rx8Var).b;
                RectF rectF4 = ProfileActivity.s7;
                profileActivity.F2(f2, f3, b3);
                return;
            case 19:
                ProfileActivity profileActivity2 = (ProfileActivity) this.b;
                TLRPC.ChatParticipant chatParticipant = (TLRPC.ChatParticipant) this.c;
                RectF rectF5 = ProfileActivity.s7;
                long j = profileActivity2.B2;
                if (j == 0) {
                    profileActivity2.getNotificationCenter().n(profileActivity2, 4);
                    if (bm.R1()) {
                        profileActivity2.getNotificationCenter().k(4, Long.valueOf(-profileActivity2.f1));
                    } else {
                        profileActivity2.getNotificationCenter().k(4, new Object[0]);
                    }
                    profileActivity2.getMessagesController().d0(profileActivity2.f1, profileActivity2.getMessagesController().X1(Long.valueOf(profileActivity2.getUserConfig().e())));
                    profileActivity2.J1 = (byte) 0;
                    profileActivity2.finishFragment();
                    return;
                }
                TLRPC.User X1 = profileActivity2.getMessagesController().X1(Long.valueOf(j));
                profileActivity2.getMessagesController().d0(profileActivity2.f1, X1);
                if (profileActivity2.F2 != null && X1 != null && m41.a(profileActivity2)) {
                    m41.D(profileActivity2, X1, profileActivity2.F2.title).j();
                }
                if (profileActivity2.v2.participants.participants.remove(chatParticipant)) {
                    profileActivity2.k4(true, false);
                    return;
                }
                return;
            case 20:
                ProfileActivity profileActivity3 = (ProfileActivity) this.b;
                TLRPC.Chat chat = (TLRPC.Chat) this.c;
                RectF rectF6 = ProfileActivity.s7;
                bm.g("https://" + profileActivity3.getMessagesController().P2 + "/" + bf2.K(chat, false));
                return;
            case 21:
                ProfileActivity profileActivity4 = (ProfileActivity) this.b;
                View view = (View) this.c;
                RectF rectF7 = ProfileActivity.s7;
                profileActivity4.getClass();
                ((pub) view).setChecked(profileActivity4.t2.f());
                return;
            case 22:
                ProfileActivity profileActivity5 = (ProfileActivity) this.b;
                TL_fragment.TL_collectibleInfo tL_collectibleInfo = (TL_fragment.TL_collectibleInfo) this.c;
                RectF rectF8 = ProfileActivity.s7;
                e41.e();
                v11.u(profileActivity5.getParentActivity(), tL_collectibleInfo.url);
                return;
            case 23:
                ProfileActivity profileActivity6 = (ProfileActivity) this.b;
                aa2 aa2Var = (aa2) this.c;
                RectF rectF9 = ProfileActivity.s7;
                w92 w92Var = aa2Var.e;
                nm3 nm3Var = profileActivity6.l5;
                View D = (nm3Var == null || nm3Var.getFragmentView() == null) ? profileActivity6.m5.D() : profileActivity6.l5.getFragmentView();
                RectF rectF10 = profileActivity6.D6;
                profileActivity6.C6 = ysc.c(w92Var, D, rectF10) ? rectF10.left : 0.0f;
                profileActivity6.d2();
                return;
            case 24:
                ProfileActivity profileActivity7 = (ProfileActivity) this.b;
                CountDownLatch countDownLatch = (CountDownLatch) this.c;
                RectF rectF11 = ProfileActivity.s7;
                profileActivity7.F2 = profileActivity7.getMessagesStorage().P(profileActivity7.f1);
                countDownLatch.countDown();
                return;
            case 25:
                ProfileActivity profileActivity8 = (ProfileActivity) this.b;
                boolean[] zArr2 = (boolean[]) this.c;
                RectF rectF12 = ProfileActivity.s7;
                if (!zArr2[0] && (v71Var = profileActivity8.D5) != null) {
                    v71Var.run();
                }
                profileActivity8.D5 = null;
                return;
            case 26:
                ProfileActivity profileActivity9 = (ProfileActivity) this.b;
                Object[] objArr4 = (Object[]) this.c;
                RectF rectF13 = ProfileActivity.s7;
                profileActivity9.getNotificationCenter().n(profileActivity9, 4);
                profileActivity9.getNotificationCenter().k(4, new Object[0]);
                TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) objArr4[0];
                Bundle bundle = new Bundle();
                bundle.putInt("enc_id", encryptedChat.id);
                profileActivity9.presentFragment(new gw1(bundle), true);
                return;
            case 27:
                ProfileActivity profileActivity10 = (ProfileActivity) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                RectF rectF14 = ProfileActivity.s7;
                profileActivity10.H2 = ((TLRPC.TL_channels_channelParticipant) tLObject2).participant;
                return;
            case 28:
                yy8 yy8Var = (yy8) this.b;
                ro6 ro6Var = (ro6) this.c;
                ProfileActivity profileActivity11 = yy8Var.Q2.c;
                m41.x(profileActivity11.getParentActivity(), profileActivity11.s5, ro6Var.m(), ro6Var.m() == 1 ? ((TLRPC.Dialog) ro6Var.n(0)).id : 0L, vxb.u0(vxb.oj, yy8Var.H0), vxb.u0(vxb.qj, yy8Var.H0)).j();
                return;
            default:
                sz8 sz8Var = (sz8) this.b;
                ro6 ro6Var2 = (ro6) this.c;
                ProfileActivity profileActivity12 = sz8Var.Q2;
                m41.x(profileActivity12.getParentActivity(), profileActivity12.s5, ro6Var2.m(), ro6Var2.m() == 1 ? ((TLRPC.Dialog) ro6Var2.n(0)).id : 0L, vxb.u0(vxb.oj, sz8Var.H0), vxb.u0(vxb.qj, sz8Var.H0)).j();
                return;
        }
    }

    public /* synthetic */ bl8(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
