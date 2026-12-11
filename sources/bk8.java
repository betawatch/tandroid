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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class bk8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ bk8(gma gmaVar, vn6 vn6Var, int i, byte b) {
        this.a = b;
        this.b = gmaVar;
        this.c = vn6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:149:0x03c1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        it4 it4Var;
        it4 it4Var2;
        s71 s71Var;
        Object obj = null;
        int i = 0;
        Object[] objArr = 0;
        switch (this.a) {
            case 0:
                v vVar = (v) this.b;
                vk8 vk8Var = (vk8) this.c;
                vVar.r.r4 = false;
                if (vk8Var.s) {
                    return;
                }
                vk8Var.a.v0(false, true);
                return;
            case 1:
                kj8 kj8Var = (kj8) this.b;
                Runnable runnable = (Runnable) this.c;
                if (kj8Var.b.o4 == runnable) {
                    runnable.run();
                    return;
                }
                return;
            case 2:
                em8 em8Var = (em8) this.b;
                SurfaceTexture surfaceTexture = (SurfaceTexture) this.c;
                if (em8Var.a == surfaceTexture && em8Var.getSurfaceTexture() == null) {
                    em8Var.setSurfaceTexture(surfaceTexture);
                    return;
                }
                return;
            case 3:
                aq8 aq8Var = (aq8) this.b;
                am.g((String) this.c);
                aq8Var.b(true);
                return;
            case 4:
                aq8 aq8Var2 = (aq8) this.b;
                am.g(ca7.h0(((TLRPC.PollAnswer) this.c).text, false));
                aq8Var2.b(true);
                return;
            case 5:
                aq8 aq8Var3 = (aq8) this.b;
                byte[] bArr = (byte[]) this.c;
                ifa B = ifa.B(aq8Var3.I.K1);
                ca7 ca7Var = aq8Var3.I;
                if (ca7Var != null && (ca7.n1(ca7Var) instanceof TLRPC.TL_messageMediaPoll)) {
                    long B0 = ca7.B0(ca7Var.k);
                    int f1 = ca7Var.f1();
                    TLRPC.TL_messages_deletePollAnswer tL_messages_deletePollAnswer = new TLRPC.TL_messages_deletePollAnswer();
                    tL_messages_deletePollAnswer.peer = B.getMessagesController().j1(B0);
                    tL_messages_deletePollAnswer.msg_id = f1;
                    tL_messages_deletePollAnswer.option = bArr;
                    ConnectionsManager connectionsManager = B.getConnectionsManager();
                    cr3 cr3Var = Utilities.d;
                    Objects.requireNonNull(cr3Var);
                    connectionsManager.sendRequestTyped(tL_messages_deletePollAnswer, new ng2(cr3Var, objArr == true ? 1 : 0), new cq8(B, (byte) 22));
                }
                aq8Var3.b(true);
                return;
            case 6:
                om2 om2Var = (om2) this.b;
                dd2 dd2Var = (dd2) this.c;
                om2Var.getClass();
                dd2Var.run();
                om2Var.a.remove(dd2Var);
                return;
            case 7:
                dr8 dr8Var = (dr8) this.b;
                TLObject tLObject = (TLObject) this.c;
                dr8Var.N = false;
                if (tLObject instanceof TLRPC.SearchPostsFlood) {
                    TLRPC.SearchPostsFlood searchPostsFlood = (TLRPC.SearchPostsFlood) tLObject;
                    dr8Var.d = searchPostsFlood;
                    if (searchPostsFlood.query_is_free) {
                        dr8Var.a(false);
                        return;
                    } else {
                        dr8Var.d();
                        dr8Var.c.h3.O(true);
                        return;
                    }
                }
                return;
            case 8:
                ((xkc) this.b).a((Bitmap) this.c);
                return;
            case 9:
                ((gu8) this.b).k((kgb) this.c);
                return;
            case 10:
                wo3 wo3Var = (wo3) this.b;
                kgb kgbVar = (kgb) this.c;
                gu8 gu8Var = (gu8) wo3Var.d;
                Bitmap bitmap = gu8Var.a;
                if (bitmap != null) {
                    bitmap.recycle();
                    if (kgbVar.M0 == gu8Var.a) {
                        kgbVar.M0 = null;
                    }
                    gu8Var.a = null;
                    gu8Var.invalidate();
                    return;
                }
                return;
            case 11:
                qu8 qu8Var = (qu8) this.b;
                ou8 ou8Var = (ou8) this.c;
                synchronized (qu8Var.a) {
                    if (qu8Var.f) {
                        return;
                    }
                    ArrayList arrayList = (ArrayList) qu8Var.d.get(ou8Var);
                    if (arrayList != null) {
                        int size = arrayList.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj2 = arrayList.get(i2);
                            i2++;
                            if (((pu8) obj2).a != null) {
                                mu8 mu8Var = (mu8) qu8Var.c.get(ou8Var);
                                if (mu8Var != null) {
                                    it4Var2 = mu8Var.a;
                                } else {
                                    byte b = 18;
                                    if (qu8Var.a()) {
                                        try {
                                            a86 c = qu8Var.h.a.c(ou8Var.a, ou8Var.b);
                                            c.b();
                                            it4Var = new it4(c, obj, b);
                                        } catch (LinkageError | OutOfMemoryError | RuntimeException e) {
                                            try {
                                                lf4.g(e, true);
                                            } catch (LinkageError | RuntimeException unused) {
                                            }
                                            it4Var = new it4(obj, e, b);
                                        }
                                        synchronized (qu8Var.a) {
                                            if (qu8Var.f) {
                                                return;
                                            }
                                            if (mu8Var == null && ((Throwable) it4Var.c) == null) {
                                                qu8Var.c(ou8Var, it4Var);
                                            }
                                            ArrayList arrayList2 = (ArrayList) qu8Var.d.remove(ou8Var);
                                            if (arrayList2 != null) {
                                                int size2 = arrayList2.size();
                                                while (i < size2) {
                                                    Object obj3 = arrayList2.get(i);
                                                    i++;
                                                    pu8 pu8Var = (pu8) obj3;
                                                    try {
                                                        nu8 nu8Var = pu8Var.a;
                                                        pu8Var.a = null;
                                                        if (nu8Var != null) {
                                                            nu8Var.a(it4Var);
                                                        }
                                                    } catch (LinkageError | RuntimeException e2) {
                                                        try {
                                                            lf4.g(e2, true);
                                                        } catch (LinkageError | RuntimeException unused2) {
                                                        }
                                                    }
                                                }
                                                return;
                                            }
                                            return;
                                        }
                                    }
                                    it4Var2 = new it4(obj, qu8Var.n, b);
                                }
                                it4Var = it4Var2;
                                synchronized (qu8Var.a) {
                                }
                            }
                        }
                    }
                    qu8Var.d.remove(ou8Var);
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
                ftb ftbVar = (ftb) this.c;
                boolean z = !privacySettingsActivity2.W;
                privacySettingsActivity2.W = z;
                ftbVar.setChecked(z);
                return;
            case 16:
                ((ov8) this.b).getMessagesController().u5(null, ((Long) this.c).longValue());
                return;
            case 17:
                sw8 sw8Var = (sw8) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                ArrayList arrayList4 = sw8Var.a;
                int i3 = sw8Var.s;
                int size3 = arrayList3.size();
                sw8Var.s = size3;
                if (i3 != size3 && sw8Var.Q != null) {
                    sw8Var.g();
                }
                int size4 = arrayList4.size();
                for (int i4 = 0; i4 < size4; i4++) {
                    pw8 pw8Var = (pw8) arrayList4.get(i4);
                    if (pw8Var.o && !pw8Var.p) {
                        arrayList3.add(pw8Var);
                    } else if (sw8.i(pw8Var.a, arrayList3) == null) {
                        sw8 sw8Var2 = pw8Var.y;
                        float f = sw8Var2.L;
                        RectF rectF = pw8Var.c;
                        RectF rectF2 = pw8Var.f;
                        pg6 pg6Var = pw8Var.r;
                        if (pg6Var != null) {
                            pg6Var.a();
                            pw8Var.t = false;
                            pw8Var.s = false;
                        }
                        pw8Var.o = true;
                        Object[] objArr2 = rectF.left - 1.0f <= f;
                        Object[] objArr3 = rectF.right + 1.0f >= ((float) sw8Var2.getMeasuredWidth()) - f;
                        if (objArr2 != false && objArr3 != false) {
                            objArr3 = false;
                            objArr2 = false;
                        }
                        pw8Var.g.set(rectF);
                        rectF2.set(rectF);
                        if (objArr2 == true) {
                            rectF2.right = rectF2.left;
                        } else if (objArr3 == true) {
                            rectF2.left = rectF2.right;
                        } else {
                            byte b2 = pw8Var.a;
                            if ((b2 == 3 || b2 == 2) && sw8Var2.F == 1) {
                                rectF2.left = rectF2.right;
                            } else {
                                float centerX = rectF2.centerX();
                                rectF2.right = centerX;
                                rectF2.left = centerX;
                            }
                        }
                        pw8Var.e.e(true, 0.0f);
                        arrayList3.add(pw8Var);
                    }
                }
                arrayList4.clear();
                arrayList4.addAll(arrayList3);
                sw8Var.invalidate();
                return;
            case 18:
                sw8 sw8Var3 = (sw8) this.b;
                pw8 pw8Var2 = (pw8) this.c;
                rw8 rw8Var = sw8Var3.y;
                byte b3 = pw8Var2.a;
                RectF rectF3 = pw8Var2.d;
                float f2 = rectF3.left;
                float f3 = rectF3.top;
                ProfileActivity profileActivity = ((tw8) rw8Var).b;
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
                    if (am.R1()) {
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
                am.g("https://" + profileActivity3.getMessagesController().P2 + "/" + ve2.K(chat, false));
                return;
            case 21:
                ProfileActivity profileActivity4 = (ProfileActivity) this.b;
                View view = (View) this.c;
                RectF rectF7 = ProfileActivity.s7;
                profileActivity4.getClass();
                ((btb) view).setChecked(profileActivity4.t2.f());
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
                am3 am3Var = profileActivity6.l5;
                View D = (am3Var == null || am3Var.getFragmentView() == null) ? profileActivity6.m5.D() : profileActivity6.l5.getFragmentView();
                RectF rectF10 = profileActivity6.D6;
                profileActivity6.C6 = frc.c(w92Var, D, rectF10) ? rectF10.left : 0.0f;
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
                if (!zArr2[0] && (s71Var = profileActivity8.D5) != null) {
                    s71Var.run();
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
                profileActivity9.presentFragment(new hw1(bundle), true);
                return;
            case 27:
                ProfileActivity profileActivity10 = (ProfileActivity) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                RectF rectF14 = ProfileActivity.s7;
                profileActivity10.H2 = ((TLRPC.TL_channels_channelParticipant) tLObject2).participant;
                return;
            case 28:
                yx8 yx8Var = (yx8) this.b;
                vn6 vn6Var = (vn6) this.c;
                ProfileActivity profileActivity11 = yx8Var.Q2.c;
                m41.x(profileActivity11.getParentActivity(), profileActivity11.s5, vn6Var.m(), vn6Var.m() == 1 ? ((TLRPC.Dialog) vn6Var.n(0)).id : 0L, jwb.w0(jwb.uj, yx8Var.H0), jwb.w0(jwb.wj, yx8Var.H0)).j();
                return;
            default:
                sy8 sy8Var = (sy8) this.b;
                vn6 vn6Var2 = (vn6) this.c;
                ProfileActivity profileActivity12 = sy8Var.Q2;
                m41.x(profileActivity12.getParentActivity(), profileActivity12.s5, vn6Var2.m(), vn6Var2.m() == 1 ? ((TLRPC.Dialog) vn6Var2.n(0)).id : 0L, jwb.w0(jwb.uj, sy8Var.H0), jwb.w0(jwb.wj, sy8Var.H0)).j();
                return;
        }
    }

    public /* synthetic */ bk8(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
