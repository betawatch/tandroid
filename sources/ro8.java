// default package

import android.graphics.Bitmap;
import android.graphics.RectF;
import android.os.Bundle;
import android.view.View;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_fragment;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ro8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ro8(fla flaVar, lm6 lm6Var, int i, byte b) {
        this.a = b;
        this.b = flaVar;
        this.c = lm6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:158:0x040f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        cq4 cq4Var;
        cq4 cq4Var2;
        i71 i71Var;
        Object obj = null;
        int i = 0;
        Object[] objArr = 0;
        switch (this.a) {
            case 0:
                xo8 xo8Var = (xo8) this.b;
                pl.g((String) this.c);
                xo8Var.b(true);
                return;
            case 1:
                xo8 xo8Var2 = (xo8) this.b;
                pl.g(e97.h0(((TLRPC.PollAnswer) this.c).text, false));
                xo8Var2.b(true);
                return;
            case 2:
                xo8 xo8Var3 = (xo8) this.b;
                byte[] bArr = (byte[]) this.c;
                kea B = kea.B(xo8Var3.I.K1);
                e97 e97Var = xo8Var3.I;
                if (e97Var != null && (e97.n1(e97Var) instanceof TLRPC.TL_messageMediaPoll)) {
                    long B0 = e97.B0(e97Var.k);
                    int f1 = e97Var.f1();
                    TLRPC.TL_messages_deletePollAnswer tL_messages_deletePollAnswer = new TLRPC.TL_messages_deletePollAnswer();
                    tL_messages_deletePollAnswer.peer = B.getMessagesController().j1(B0);
                    tL_messages_deletePollAnswer.msg_id = f1;
                    tL_messages_deletePollAnswer.option = bArr;
                    ConnectionsManager connectionsManager = B.getConnectionsManager();
                    vq3 vq3Var = Utilities.d;
                    Objects.requireNonNull(vq3Var);
                    connectionsManager.sendRequestTyped(tL_messages_deletePollAnswer, new fg2(vq3Var, objArr == true ? 1 : 0), new zo8(B, (byte) 22));
                }
                xo8Var3.b(true);
                return;
            case 3:
                vp8 vp8Var = (vp8) this.b;
                vc2 vc2Var = (vc2) this.c;
                vp8Var.getClass();
                vc2Var.run();
                ((HashMap) vp8Var.b).remove(vc2Var);
                return;
            case 4:
                bq8 bq8Var = (bq8) this.b;
                TLObject tLObject = (TLObject) this.c;
                bq8Var.N = false;
                if (tLObject instanceof TLRPC.SearchPostsFlood) {
                    TLRPC.SearchPostsFlood searchPostsFlood = (TLRPC.SearchPostsFlood) tLObject;
                    bq8Var.d = searchPostsFlood;
                    if (searchPostsFlood.query_is_free) {
                        bq8Var.a(false);
                        return;
                    } else {
                        bq8Var.d();
                        bq8Var.c.g3.O(true);
                        return;
                    }
                }
                return;
            case 5:
                ((fkc) this.b).a((Bitmap) this.c);
                return;
            case 6:
                ((dt8) this.b).k((lfb) this.c);
                return;
            case 7:
                oo3 oo3Var = (oo3) this.b;
                lfb lfbVar = (lfb) this.c;
                dt8 dt8Var = (dt8) oo3Var.d;
                Bitmap bitmap = dt8Var.a;
                if (bitmap != null) {
                    bitmap.recycle();
                    if (lfbVar.M0 == dt8Var.a) {
                        lfbVar.M0 = null;
                    }
                    dt8Var.a = null;
                    dt8Var.invalidate();
                    return;
                }
                return;
            case 8:
                nt8 nt8Var = (nt8) this.b;
                lt8 lt8Var = (lt8) this.c;
                synchronized (nt8Var.a) {
                    if (nt8Var.f) {
                        return;
                    }
                    ArrayList arrayList = (ArrayList) nt8Var.d.get(lt8Var);
                    if (arrayList != null) {
                        int size = arrayList.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj2 = arrayList.get(i2);
                            i2++;
                            if (((mt8) obj2).a != null) {
                                jt8 jt8Var = (jt8) nt8Var.c.get(lt8Var);
                                if (jt8Var != null) {
                                    cq4Var2 = jt8Var.a;
                                } else {
                                    byte b = 19;
                                    if (nt8Var.a()) {
                                        try {
                                            q66 c = nt8Var.h.a.c(lt8Var.a, lt8Var.b);
                                            c.b();
                                            cq4Var = new cq4(c, obj, b);
                                        } catch (LinkageError | OutOfMemoryError | RuntimeException e) {
                                            try {
                                                ef4.g(e, true);
                                            } catch (LinkageError | RuntimeException unused) {
                                            }
                                            cq4Var = new cq4(obj, e, b);
                                        }
                                        synchronized (nt8Var.a) {
                                            if (nt8Var.f) {
                                                return;
                                            }
                                            if (jt8Var == null && ((Throwable) cq4Var.c) == null) {
                                                nt8Var.c(lt8Var, cq4Var);
                                            }
                                            ArrayList arrayList2 = (ArrayList) nt8Var.d.remove(lt8Var);
                                            if (arrayList2 != null) {
                                                int size2 = arrayList2.size();
                                                while (i < size2) {
                                                    Object obj3 = arrayList2.get(i);
                                                    i++;
                                                    mt8 mt8Var = (mt8) obj3;
                                                    try {
                                                        kt8 kt8Var = mt8Var.a;
                                                        mt8Var.a = null;
                                                        if (kt8Var != null) {
                                                            kt8Var.a(cq4Var);
                                                        }
                                                    } catch (LinkageError | RuntimeException e2) {
                                                        try {
                                                            ef4.g(e2, true);
                                                        } catch (LinkageError | RuntimeException unused2) {
                                                        }
                                                    }
                                                }
                                                return;
                                            }
                                            return;
                                        }
                                    }
                                    cq4Var2 = new cq4(obj, nt8Var.n, b);
                                }
                                cq4Var = cq4Var2;
                                synchronized (nt8Var.a) {
                                }
                            }
                        }
                    }
                    nt8Var.d.remove(lt8Var);
                    return;
                }
            case 9:
                ((PrivacyControlActivity) this.b).I0((TLObject) this.c);
                return;
            case 10:
                PrivacyControlActivity privacyControlActivity = (PrivacyControlActivity) this.b;
                boolean[] zArr = (boolean[]) this.c;
                privacyControlActivity.getClass();
                zArr[0] = true;
                if (zArr[1]) {
                    privacyControlActivity.B0();
                    return;
                }
                return;
            case 11:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) this.b;
                privacySettingsActivity.d = (TL_account.Password) this.c;
                privacySettingsActivity.B0();
                return;
            case 12:
                PrivacySettingsActivity privacySettingsActivity2 = (PrivacySettingsActivity) this.b;
                hsb hsbVar = (hsb) this.c;
                boolean z = !privacySettingsActivity2.W;
                privacySettingsActivity2.W = z;
                hsbVar.setChecked(z);
                return;
            case 13:
                ((mu8) this.b).getMessagesController().u5(null, ((Long) this.c).longValue());
                return;
            case 14:
                rv8 rv8Var = (rv8) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                ArrayList arrayList4 = rv8Var.a;
                int i3 = rv8Var.s;
                int size3 = arrayList3.size();
                rv8Var.s = size3;
                if (i3 != size3 && rv8Var.Q != null) {
                    rv8Var.g();
                }
                int size4 = arrayList4.size();
                for (int i4 = 0; i4 < size4; i4++) {
                    ov8 ov8Var = (ov8) arrayList4.get(i4);
                    if (ov8Var.o && !ov8Var.p) {
                        arrayList3.add(ov8Var);
                    } else if (rv8.i(ov8Var.a, arrayList3) == null) {
                        rv8 rv8Var2 = ov8Var.y;
                        float f = rv8Var2.L;
                        RectF rectF = ov8Var.c;
                        RectF rectF2 = ov8Var.f;
                        gf6 gf6Var = ov8Var.r;
                        if (gf6Var != null) {
                            gf6Var.a();
                            ov8Var.t = false;
                            ov8Var.s = false;
                        }
                        ov8Var.o = true;
                        Object[] objArr2 = rectF.left - 1.0f <= f;
                        Object[] objArr3 = rectF.right + 1.0f >= ((float) rv8Var2.getMeasuredWidth()) - f;
                        if (objArr2 != false && objArr3 != false) {
                            objArr3 = false;
                            objArr2 = false;
                        }
                        ov8Var.g.set(rectF);
                        rectF2.set(rectF);
                        if (objArr2 == true) {
                            rectF2.right = rectF2.left;
                        } else if (objArr3 == true) {
                            rectF2.left = rectF2.right;
                        } else {
                            byte b2 = ov8Var.a;
                            if ((b2 == 3 || b2 == 2) && rv8Var2.F == 1) {
                                rectF2.left = rectF2.right;
                            } else {
                                float centerX = rectF2.centerX();
                                rectF2.right = centerX;
                                rectF2.left = centerX;
                            }
                        }
                        ov8Var.e.e(true, 0.0f);
                        arrayList3.add(ov8Var);
                    }
                }
                arrayList4.clear();
                arrayList4.addAll(arrayList3);
                rv8Var.invalidate();
                return;
            case 15:
                rv8 rv8Var3 = (rv8) this.b;
                ov8 ov8Var2 = (ov8) this.c;
                qv8 qv8Var = rv8Var3.y;
                byte b3 = ov8Var2.a;
                RectF rectF3 = ov8Var2.d;
                float f2 = rectF3.left;
                float f3 = rectF3.top;
                ProfileActivity profileActivity = ((sv8) qv8Var).b;
                RectF rectF4 = ProfileActivity.a7;
                profileActivity.u2(f2, f3, b3);
                return;
            case 16:
                ProfileActivity profileActivity2 = (ProfileActivity) this.b;
                TLRPC.ChatParticipant chatParticipant = (TLRPC.ChatParticipant) this.c;
                RectF rectF5 = ProfileActivity.a7;
                long j = profileActivity2.B2;
                if (j == 0) {
                    profileActivity2.getNotificationCenter().n(profileActivity2, 4);
                    if (pl.Q1()) {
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
                if (profileActivity2.F2 != null && X1 != null && c41.a(profileActivity2)) {
                    c41.D(profileActivity2, X1, profileActivity2.F2.title).j();
                }
                if (profileActivity2.v2.participants.participants.remove(chatParticipant)) {
                    profileActivity2.Z3(true, false);
                    return;
                }
                return;
            case 17:
                ProfileActivity profileActivity3 = (ProfileActivity) this.b;
                View view = (View) this.c;
                RectF rectF6 = ProfileActivity.a7;
                profileActivity3.getClass();
                ((dsb) view).setChecked(profileActivity3.t2.f());
                return;
            case 18:
                ProfileActivity profileActivity4 = (ProfileActivity) this.b;
                TLRPC.Chat chat = (TLRPC.Chat) this.c;
                RectF rectF7 = ProfileActivity.a7;
                pl.g("https://" + profileActivity4.getMessagesController().P2 + "/" + ne2.K(chat, false));
                return;
            case 19:
                ProfileActivity profileActivity5 = (ProfileActivity) this.b;
                TL_fragment.TL_collectibleInfo tL_collectibleInfo = (TL_fragment.TL_collectibleInfo) this.c;
                RectF rectF8 = ProfileActivity.a7;
                u31.e();
                l11.u(profileActivity5.getParentActivity(), tL_collectibleInfo.url);
                return;
            case 20:
                ProfileActivity profileActivity6 = (ProfileActivity) this.b;
                t92 t92Var = (t92) this.c;
                RectF rectF9 = ProfileActivity.a7;
                p92 p92Var = t92Var.e;
                rl3 rl3Var = profileActivity6.l5;
                View D = (rl3Var == null || rl3Var.getFragmentView() == null) ? profileActivity6.m5.D() : profileActivity6.l5.getFragmentView();
                RectF rectF10 = profileActivity6.l6;
                profileActivity6.k6 = pqc.c(p92Var, D, rectF10) ? rectF10.left : 0.0f;
                profileActivity6.W1();
                return;
            case 21:
                ProfileActivity profileActivity7 = (ProfileActivity) this.b;
                CountDownLatch countDownLatch = (CountDownLatch) this.c;
                RectF rectF11 = ProfileActivity.a7;
                profileActivity7.F2 = profileActivity7.getMessagesStorage().P(profileActivity7.f1);
                countDownLatch.countDown();
                return;
            case 22:
                ProfileActivity profileActivity8 = (ProfileActivity) this.b;
                Object[] objArr4 = (Object[]) this.c;
                RectF rectF12 = ProfileActivity.a7;
                profileActivity8.getNotificationCenter().n(profileActivity8, 4);
                profileActivity8.getNotificationCenter().k(4, new Object[0]);
                TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) objArr4[0];
                Bundle bundle = new Bundle();
                bundle.putInt("enc_id", encryptedChat.id);
                profileActivity8.presentFragment(new bw1(bundle), true);
                return;
            case 23:
                ProfileActivity profileActivity9 = (ProfileActivity) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                RectF rectF13 = ProfileActivity.a7;
                profileActivity9.H2 = ((TLRPC.TL_channels_channelParticipant) tLObject2).participant;
                return;
            case 24:
                ProfileActivity profileActivity10 = (ProfileActivity) this.b;
                boolean[] zArr2 = (boolean[]) this.c;
                RectF rectF14 = ProfileActivity.a7;
                if (!zArr2[0] && (i71Var = profileActivity10.D5) != null) {
                    i71Var.run();
                }
                profileActivity10.D5 = null;
                return;
            case 25:
                tw8 tw8Var = (tw8) this.b;
                lm6 lm6Var = (lm6) this.c;
                ProfileActivity profileActivity11 = tw8Var.Q2.c;
                c41.x(profileActivity11.getParentActivity(), profileActivity11.s5, lm6Var.m(), lm6Var.m() == 1 ? ((TLRPC.Dialog) lm6Var.n(0)).id : 0L, lvb.v0(lvb.wj, tw8Var.H0), lvb.v0(lvb.yj, tw8Var.H0)).j();
                return;
            case 26:
                kx8 kx8Var = (kx8) this.b;
                lm6 lm6Var2 = (lm6) this.c;
                ProfileActivity profileActivity12 = kx8Var.Q2;
                c41.x(profileActivity12.getParentActivity(), profileActivity12.s5, lm6Var2.m(), lm6Var2.m() == 1 ? ((TLRPC.Dialog) lm6Var2.n(0)).id : 0L, lvb.v0(lvb.wj, kx8Var.H0), lvb.v0(lvb.yj, kx8Var.H0)).j();
                return;
            case 27:
                ((my8) this.b).e.presentFragment(ProfileActivity.Q2(((Long) this.c).longValue()));
                return;
            case 28:
                e eVar = (e) this.b;
                hvb hvbVar = (hvb) this.c;
                jf1 jf1Var = new jf1(null);
                jf1Var.d = hvbVar;
                eVar.presentFragment(jf1Var);
                return;
            default:
                xy8 xy8Var = (xy8) this.b;
                ArrayList arrayList5 = (ArrayList) this.c;
                xy8Var.d.addAll(arrayList5);
                int i5 = xy8Var.f;
                kh7.s1(i5).k2 = arrayList5;
                kh7.s1(i5).l2 = xy8Var.F;
                if (xy8Var.x) {
                    return;
                }
                xy8Var.f();
                return;
        }
    }

    public /* synthetic */ ro8(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
