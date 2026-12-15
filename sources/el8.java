// default package

import android.animation.AnimatorSet;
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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class el8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ el8(cz8 cz8Var, to6 to6Var, int i) {
        this.a = (byte) 29;
        this.b = cz8Var;
        this.c = to6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0386 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        xt4 xt4Var;
        xt4 xt4Var2;
        v71 v71Var;
        Object obj = null;
        int i = 0;
        Object[] objArr = 0;
        switch (this.a) {
            case 0:
                v vVar = (v) this.b;
                AnimatorSet animatorSet = (AnimatorSet) this.c;
                vVar.r.r7.d();
                animatorSet.start();
                return;
            case 1:
                v vVar2 = (v) this.b;
                yl8 yl8Var = (yl8) this.c;
                vVar2.r.r4 = false;
                if (yl8Var.s) {
                    return;
                }
                yl8Var.a.v0(false, true);
                return;
            case 2:
                nk8 nk8Var = (nk8) this.b;
                Runnable runnable = (Runnable) this.c;
                if (nk8Var.b.o4 == runnable) {
                    runnable.run();
                    return;
                }
                return;
            case 3:
                hn8 hn8Var = (hn8) this.b;
                SurfaceTexture surfaceTexture = (SurfaceTexture) this.c;
                if (hn8Var.a == surfaceTexture && hn8Var.getSurfaceTexture() == null) {
                    hn8Var.setSurfaceTexture(surfaceTexture);
                    return;
                }
                return;
            case 4:
                dr8 dr8Var = (dr8) this.b;
                bm.g((String) this.c);
                dr8Var.b(true);
                return;
            case 5:
                dr8 dr8Var2 = (dr8) this.b;
                bm.g(ab7.h0(((TLRPC.PollAnswer) this.c).text, false));
                dr8Var2.b(true);
                return;
            case 6:
                dr8 dr8Var3 = (dr8) this.b;
                byte[] bArr = (byte[]) this.c;
                qga B = qga.B(dr8Var3.I.K1);
                ab7 ab7Var = dr8Var3.I;
                if (ab7Var != null && (ab7.n1(ab7Var) instanceof TLRPC.TL_messageMediaPoll)) {
                    long B0 = ab7.B0(ab7Var.k);
                    int f1 = ab7Var.f1();
                    TLRPC.TL_messages_deletePollAnswer tL_messages_deletePollAnswer = new TLRPC.TL_messages_deletePollAnswer();
                    tL_messages_deletePollAnswer.peer = B.getMessagesController().j1(B0);
                    tL_messages_deletePollAnswer.msg_id = f1;
                    tL_messages_deletePollAnswer.option = bArr;
                    ConnectionsManager connectionsManager = B.getConnectionsManager();
                    sr3 sr3Var = Utilities.d;
                    Objects.requireNonNull(sr3Var);
                    connectionsManager.sendRequestTyped(tL_messages_deletePollAnswer, new wg2(sr3Var, objArr == true ? 1 : 0), new fr8(B, (byte) 22));
                }
                dr8Var3.b(true);
                return;
            case 7:
                an2 an2Var = (an2) this.b;
                id2 id2Var = (id2) this.c;
                an2Var.getClass();
                id2Var.run();
                an2Var.a.remove(id2Var);
                return;
            case 8:
                gs8 gs8Var = (gs8) this.b;
                TLObject tLObject = (TLObject) this.c;
                gs8Var.N = false;
                if (tLObject instanceof TLRPC.SearchPostsFlood) {
                    TLRPC.SearchPostsFlood searchPostsFlood = (TLRPC.SearchPostsFlood) tLObject;
                    gs8Var.d = searchPostsFlood;
                    if (searchPostsFlood.query_is_free) {
                        gs8Var.a(false);
                        return;
                    } else {
                        gs8Var.d();
                        gs8Var.c.h3.O(true);
                        return;
                    }
                }
                return;
            case 9:
                ((xmc) this.b).a((Bitmap) this.c);
                return;
            case 10:
                ((jv8) this.b).k((dib) this.c);
                return;
            case 11:
                lp3 lp3Var = (lp3) this.b;
                dib dibVar = (dib) this.c;
                jv8 jv8Var = (jv8) lp3Var.d;
                Bitmap bitmap = jv8Var.a;
                if (bitmap != null) {
                    bitmap.recycle();
                    if (dibVar.M0 == jv8Var.a) {
                        dibVar.M0 = null;
                    }
                    jv8Var.a = null;
                    jv8Var.invalidate();
                    return;
                }
                return;
            case 12:
                tv8 tv8Var = (tv8) this.b;
                rv8 rv8Var = (rv8) this.c;
                synchronized (tv8Var.a) {
                    if (tv8Var.f) {
                        return;
                    }
                    ArrayList arrayList = (ArrayList) tv8Var.d.get(rv8Var);
                    if (arrayList != null) {
                        int size = arrayList.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj2 = arrayList.get(i2);
                            i2++;
                            if (((sv8) obj2).a != null) {
                                pv8 pv8Var = (pv8) tv8Var.c.get(rv8Var);
                                if (pv8Var != null) {
                                    xt4Var2 = pv8Var.a;
                                } else {
                                    byte b = 18;
                                    if (tv8Var.a()) {
                                        try {
                                            y86 c = tv8Var.h.a.c(rv8Var.a, rv8Var.b);
                                            c.b();
                                            xt4Var = new xt4(c, obj, b);
                                        } catch (LinkageError | OutOfMemoryError | RuntimeException e) {
                                            try {
                                                bg4.g(e, true);
                                            } catch (LinkageError | RuntimeException unused) {
                                            }
                                            xt4Var = new xt4(obj, e, b);
                                        }
                                        synchronized (tv8Var.a) {
                                            if (tv8Var.f) {
                                                return;
                                            }
                                            if (pv8Var == null && ((Throwable) xt4Var.c) == null) {
                                                tv8Var.c(rv8Var, xt4Var);
                                            }
                                            ArrayList arrayList2 = (ArrayList) tv8Var.d.remove(rv8Var);
                                            if (arrayList2 != null) {
                                                int size2 = arrayList2.size();
                                                while (i < size2) {
                                                    Object obj3 = arrayList2.get(i);
                                                    i++;
                                                    sv8 sv8Var = (sv8) obj3;
                                                    try {
                                                        qv8 qv8Var = sv8Var.a;
                                                        sv8Var.a = null;
                                                        if (qv8Var != null) {
                                                            qv8Var.a(xt4Var);
                                                        }
                                                    } catch (LinkageError | RuntimeException e2) {
                                                        try {
                                                            bg4.g(e2, true);
                                                        } catch (LinkageError | RuntimeException unused2) {
                                                        }
                                                    }
                                                }
                                                return;
                                            }
                                            return;
                                        }
                                    }
                                    xt4Var2 = new xt4(obj, tv8Var.n, b);
                                }
                                xt4Var = xt4Var2;
                                synchronized (tv8Var.a) {
                                }
                            }
                        }
                    }
                    tv8Var.d.remove(rv8Var);
                    return;
                }
            case 13:
                ((PrivacyControlActivity) this.b).J0((TLObject) this.c);
                return;
            case 14:
                PrivacyControlActivity privacyControlActivity = (PrivacyControlActivity) this.b;
                boolean[] zArr = (boolean[]) this.c;
                privacyControlActivity.getClass();
                zArr[0] = true;
                if (zArr[1]) {
                    privacyControlActivity.C0();
                    return;
                }
                return;
            case 15:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) this.b;
                privacySettingsActivity.d = (TL_account.Password) this.c;
                privacySettingsActivity.C0();
                return;
            case 16:
                PrivacySettingsActivity privacySettingsActivity2 = (PrivacySettingsActivity) this.b;
                avb avbVar = (avb) this.c;
                boolean z = !privacySettingsActivity2.W;
                privacySettingsActivity2.W = z;
                avbVar.setChecked(z);
                return;
            case 17:
                ((qw8) this.b).getMessagesController().u5(null, ((Long) this.c).longValue());
                return;
            case 18:
                vx8 vx8Var = (vx8) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                ArrayList arrayList4 = vx8Var.a;
                int i3 = vx8Var.s;
                int size3 = arrayList3.size();
                vx8Var.s = size3;
                if (i3 != size3 && vx8Var.Q != null) {
                    vx8Var.g();
                }
                int size4 = arrayList4.size();
                for (int i4 = 0; i4 < size4; i4++) {
                    sx8 sx8Var = (sx8) arrayList4.get(i4);
                    if (sx8Var.o && !sx8Var.p) {
                        arrayList3.add(sx8Var);
                    } else if (vx8.i(sx8Var.a, arrayList3) == null) {
                        vx8 vx8Var2 = sx8Var.y;
                        float f = vx8Var2.L;
                        RectF rectF = sx8Var.c;
                        RectF rectF2 = sx8Var.f;
                        nh6 nh6Var = sx8Var.r;
                        if (nh6Var != null) {
                            nh6Var.a();
                            sx8Var.t = false;
                            sx8Var.s = false;
                        }
                        sx8Var.o = true;
                        Object[] objArr2 = rectF.left - 1.0f <= f;
                        Object[] objArr3 = rectF.right + 1.0f >= ((float) vx8Var2.getMeasuredWidth()) - f;
                        if (objArr2 != false && objArr3 != false) {
                            objArr3 = false;
                            objArr2 = false;
                        }
                        sx8Var.g.set(rectF);
                        rectF2.set(rectF);
                        if (objArr2 == true) {
                            rectF2.right = rectF2.left;
                        } else if (objArr3 == true) {
                            rectF2.left = rectF2.right;
                        } else {
                            byte b2 = sx8Var.a;
                            if ((b2 == 3 || b2 == 2) && vx8Var2.F == 1) {
                                rectF2.left = rectF2.right;
                            } else {
                                float centerX = rectF2.centerX();
                                rectF2.right = centerX;
                                rectF2.left = centerX;
                            }
                        }
                        sx8Var.e.e(true, 0.0f);
                        arrayList3.add(sx8Var);
                    }
                }
                arrayList4.clear();
                arrayList4.addAll(arrayList3);
                vx8Var.invalidate();
                return;
            case 19:
                vx8 vx8Var3 = (vx8) this.b;
                sx8 sx8Var2 = (sx8) this.c;
                ux8 ux8Var = vx8Var3.y;
                byte b3 = sx8Var2.a;
                RectF rectF3 = sx8Var2.d;
                float f2 = rectF3.left;
                float f3 = rectF3.top;
                ProfileActivity profileActivity = ((wx8) ux8Var).b;
                RectF rectF4 = ProfileActivity.s7;
                profileActivity.F2(f2, f3, b3);
                return;
            case 20:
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
            case 21:
                ProfileActivity profileActivity3 = (ProfileActivity) this.b;
                TLRPC.Chat chat = (TLRPC.Chat) this.c;
                RectF rectF6 = ProfileActivity.s7;
                bm.g("https://" + profileActivity3.getMessagesController().P2 + "/" + bf2.K(chat, false));
                return;
            case 22:
                ProfileActivity profileActivity4 = (ProfileActivity) this.b;
                View view = (View) this.c;
                RectF rectF7 = ProfileActivity.s7;
                profileActivity4.getClass();
                ((wub) view).setChecked(profileActivity4.t2.f());
                return;
            case 23:
                ProfileActivity profileActivity5 = (ProfileActivity) this.b;
                TL_fragment.TL_collectibleInfo tL_collectibleInfo = (TL_fragment.TL_collectibleInfo) this.c;
                RectF rectF8 = ProfileActivity.s7;
                e41.e();
                v11.u(profileActivity5.getParentActivity(), tL_collectibleInfo.url);
                return;
            case 24:
                ProfileActivity profileActivity6 = (ProfileActivity) this.b;
                aa2 aa2Var = (aa2) this.c;
                RectF rectF9 = ProfileActivity.s7;
                w92 w92Var = aa2Var.e;
                om3 om3Var = profileActivity6.l5;
                View D = (om3Var == null || om3Var.getFragmentView() == null) ? profileActivity6.m5.D() : profileActivity6.l5.getFragmentView();
                RectF rectF10 = profileActivity6.D6;
                profileActivity6.C6 = gtc.c(w92Var, D, rectF10) ? rectF10.left : 0.0f;
                profileActivity6.d2();
                return;
            case 25:
                ProfileActivity profileActivity7 = (ProfileActivity) this.b;
                CountDownLatch countDownLatch = (CountDownLatch) this.c;
                RectF rectF11 = ProfileActivity.s7;
                profileActivity7.F2 = profileActivity7.getMessagesStorage().P(profileActivity7.f1);
                countDownLatch.countDown();
                return;
            case 26:
                ProfileActivity profileActivity8 = (ProfileActivity) this.b;
                boolean[] zArr2 = (boolean[]) this.c;
                RectF rectF12 = ProfileActivity.s7;
                if (!zArr2[0] && (v71Var = profileActivity8.D5) != null) {
                    v71Var.run();
                }
                profileActivity8.D5 = null;
                return;
            case 27:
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
            case 28:
                ProfileActivity profileActivity10 = (ProfileActivity) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                RectF rectF14 = ProfileActivity.s7;
                profileActivity10.H2 = ((TLRPC.TL_channels_channelParticipant) tLObject2).participant;
                return;
            default:
                cz8 cz8Var = (cz8) this.b;
                to6 to6Var = (to6) this.c;
                ProfileActivity profileActivity11 = cz8Var.Q2.c;
                m41.x(profileActivity11.getParentActivity(), profileActivity11.s5, to6Var.m(), to6Var.m() == 1 ? ((TLRPC.Dialog) to6Var.n(0)).id : 0L, cyb.u0(cyb.oj, cz8Var.H0), cyb.u0(cyb.qj, cz8Var.H0)).j();
                return;
        }
    }

    public /* synthetic */ el8(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
