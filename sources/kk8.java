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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kk8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ kk8(nma nmaVar, wn6 wn6Var, int i, byte b) {
        this.a = b;
        this.b = nmaVar;
        this.c = wn6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:149:0x03c1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        kt4 kt4Var;
        kt4 kt4Var2;
        s71 s71Var;
        Object obj = null;
        int i = 0;
        Object[] objArr = 0;
        switch (this.a) {
            case 0:
                v vVar = (v) this.b;
                el8 el8Var = (el8) this.c;
                vVar.r.r4 = false;
                if (el8Var.s) {
                    return;
                }
                el8Var.a.v0(false, true);
                return;
            case 1:
                tj8 tj8Var = (tj8) this.b;
                Runnable runnable = (Runnable) this.c;
                if (tj8Var.b.o4 == runnable) {
                    runnable.run();
                    return;
                }
                return;
            case 2:
                om8 om8Var = (om8) this.b;
                SurfaceTexture surfaceTexture = (SurfaceTexture) this.c;
                if (om8Var.a == surfaceTexture && om8Var.getSurfaceTexture() == null) {
                    om8Var.setSurfaceTexture(surfaceTexture);
                    return;
                }
                return;
            case 3:
                kq8 kq8Var = (kq8) this.b;
                bm.g((String) this.c);
                kq8Var.b(true);
                return;
            case 4:
                kq8 kq8Var2 = (kq8) this.b;
                bm.g(pa7.h0(((TLRPC.PollAnswer) this.c).text, false));
                kq8Var2.b(true);
                return;
            case 5:
                kq8 kq8Var3 = (kq8) this.b;
                byte[] bArr = (byte[]) this.c;
                qfa B = qfa.B(kq8Var3.I.K1);
                pa7 pa7Var = kq8Var3.I;
                if (pa7Var != null && (pa7.n1(pa7Var) instanceof TLRPC.TL_messageMediaPoll)) {
                    long B0 = pa7.B0(pa7Var.k);
                    int f1 = pa7Var.f1();
                    TLRPC.TL_messages_deletePollAnswer tL_messages_deletePollAnswer = new TLRPC.TL_messages_deletePollAnswer();
                    tL_messages_deletePollAnswer.peer = B.getMessagesController().j1(B0);
                    tL_messages_deletePollAnswer.msg_id = f1;
                    tL_messages_deletePollAnswer.option = bArr;
                    ConnectionsManager connectionsManager = B.getConnectionsManager();
                    dr3 dr3Var = Utilities.d;
                    Objects.requireNonNull(dr3Var);
                    connectionsManager.sendRequestTyped(tL_messages_deletePollAnswer, new og2(dr3Var, objArr == true ? 1 : 0), new mq8(B, (byte) 22));
                }
                kq8Var3.b(true);
                return;
            case 6:
                om2 om2Var = (om2) this.b;
                fd2 fd2Var = (fd2) this.c;
                om2Var.getClass();
                fd2Var.run();
                om2Var.a.remove(fd2Var);
                return;
            case 7:
                nr8 nr8Var = (nr8) this.b;
                TLObject tLObject = (TLObject) this.c;
                nr8Var.N = false;
                if (tLObject instanceof TLRPC.SearchPostsFlood) {
                    TLRPC.SearchPostsFlood searchPostsFlood = (TLRPC.SearchPostsFlood) tLObject;
                    nr8Var.d = searchPostsFlood;
                    if (searchPostsFlood.query_is_free) {
                        nr8Var.a(false);
                        return;
                    } else {
                        nr8Var.d();
                        nr8Var.c.h3.O(true);
                        return;
                    }
                }
                return;
            case 8:
                ((glc) this.b).a((Bitmap) this.c);
                return;
            case 9:
                ((pu8) this.b).k((pgb) this.c);
                return;
            case 10:
                xo3 xo3Var = (xo3) this.b;
                pgb pgbVar = (pgb) this.c;
                pu8 pu8Var = (pu8) xo3Var.d;
                Bitmap bitmap = pu8Var.a;
                if (bitmap != null) {
                    bitmap.recycle();
                    if (pgbVar.M0 == pu8Var.a) {
                        pgbVar.M0 = null;
                    }
                    pu8Var.a = null;
                    pu8Var.invalidate();
                    return;
                }
                return;
            case 11:
                zu8 zu8Var = (zu8) this.b;
                xu8 xu8Var = (xu8) this.c;
                synchronized (zu8Var.a) {
                    if (zu8Var.f) {
                        return;
                    }
                    ArrayList arrayList = (ArrayList) zu8Var.d.get(xu8Var);
                    if (arrayList != null) {
                        int size = arrayList.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj2 = arrayList.get(i2);
                            i2++;
                            if (((yu8) obj2).a != null) {
                                vu8 vu8Var = (vu8) zu8Var.c.get(xu8Var);
                                if (vu8Var != null) {
                                    kt4Var2 = vu8Var.a;
                                } else {
                                    byte b = 18;
                                    if (zu8Var.a()) {
                                        try {
                                            c86 c = zu8Var.h.a.c(xu8Var.a, xu8Var.b);
                                            c.b();
                                            kt4Var = new kt4(c, obj, b);
                                        } catch (LinkageError | OutOfMemoryError | RuntimeException e) {
                                            try {
                                                mf4.g(e, true);
                                            } catch (LinkageError | RuntimeException unused) {
                                            }
                                            kt4Var = new kt4(obj, e, b);
                                        }
                                        synchronized (zu8Var.a) {
                                            if (zu8Var.f) {
                                                return;
                                            }
                                            if (vu8Var == null && ((Throwable) kt4Var.c) == null) {
                                                zu8Var.c(xu8Var, kt4Var);
                                            }
                                            ArrayList arrayList2 = (ArrayList) zu8Var.d.remove(xu8Var);
                                            if (arrayList2 != null) {
                                                int size2 = arrayList2.size();
                                                while (i < size2) {
                                                    Object obj3 = arrayList2.get(i);
                                                    i++;
                                                    yu8 yu8Var = (yu8) obj3;
                                                    try {
                                                        wu8 wu8Var = yu8Var.a;
                                                        yu8Var.a = null;
                                                        if (wu8Var != null) {
                                                            wu8Var.a(kt4Var);
                                                        }
                                                    } catch (LinkageError | RuntimeException e2) {
                                                        try {
                                                            mf4.g(e2, true);
                                                        } catch (LinkageError | RuntimeException unused2) {
                                                        }
                                                    }
                                                }
                                                return;
                                            }
                                            return;
                                        }
                                    }
                                    kt4Var2 = new kt4(obj, zu8Var.n, b);
                                }
                                kt4Var = kt4Var2;
                                synchronized (zu8Var.a) {
                                }
                            }
                        }
                    }
                    zu8Var.d.remove(xu8Var);
                    return;
                }
            case 12:
                ((PrivacyControlActivity) this.b).I0((TLObject) this.c);
                return;
            case 13:
                PrivacyControlActivity privacyControlActivity = (PrivacyControlActivity) this.b;
                boolean[] zArr = (boolean[]) this.c;
                privacyControlActivity.getClass();
                zArr[0] = true;
                if (zArr[1]) {
                    privacyControlActivity.B0();
                    return;
                }
                return;
            case 14:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) this.b;
                privacySettingsActivity.d = (TL_account.Password) this.c;
                privacySettingsActivity.B0();
                return;
            case 15:
                PrivacySettingsActivity privacySettingsActivity2 = (PrivacySettingsActivity) this.b;
                ktb ktbVar = (ktb) this.c;
                boolean z = !privacySettingsActivity2.W;
                privacySettingsActivity2.W = z;
                ktbVar.setChecked(z);
                return;
            case 16:
                ((xv8) this.b).getMessagesController().u5(null, ((Long) this.c).longValue());
                return;
            case 17:
                bx8 bx8Var = (bx8) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                ArrayList arrayList4 = bx8Var.a;
                int i3 = bx8Var.s;
                int size3 = arrayList3.size();
                bx8Var.s = size3;
                if (i3 != size3 && bx8Var.Q != null) {
                    bx8Var.g();
                }
                int size4 = arrayList4.size();
                for (int i4 = 0; i4 < size4; i4++) {
                    yw8 yw8Var = (yw8) arrayList4.get(i4);
                    if (yw8Var.o && !yw8Var.p) {
                        arrayList3.add(yw8Var);
                    } else if (bx8.i(yw8Var.a, arrayList3) == null) {
                        bx8 bx8Var2 = yw8Var.y;
                        float f = bx8Var2.L;
                        RectF rectF = yw8Var.c;
                        RectF rectF2 = yw8Var.f;
                        qg6 qg6Var = yw8Var.r;
                        if (qg6Var != null) {
                            qg6Var.a();
                            yw8Var.t = false;
                            yw8Var.s = false;
                        }
                        yw8Var.o = true;
                        Object[] objArr2 = rectF.left - 1.0f <= f;
                        Object[] objArr3 = rectF.right + 1.0f >= ((float) bx8Var2.getMeasuredWidth()) - f;
                        if (objArr2 != false && objArr3 != false) {
                            objArr3 = false;
                            objArr2 = false;
                        }
                        yw8Var.g.set(rectF);
                        rectF2.set(rectF);
                        if (objArr2 == true) {
                            rectF2.right = rectF2.left;
                        } else if (objArr3 == true) {
                            rectF2.left = rectF2.right;
                        } else {
                            byte b2 = yw8Var.a;
                            if ((b2 == 3 || b2 == 2) && bx8Var2.F == 1) {
                                rectF2.left = rectF2.right;
                            } else {
                                float centerX = rectF2.centerX();
                                rectF2.right = centerX;
                                rectF2.left = centerX;
                            }
                        }
                        yw8Var.e.e(true, 0.0f);
                        arrayList3.add(yw8Var);
                    }
                }
                arrayList4.clear();
                arrayList4.addAll(arrayList3);
                bx8Var.invalidate();
                return;
            case 18:
                bx8 bx8Var3 = (bx8) this.b;
                yw8 yw8Var2 = (yw8) this.c;
                ax8 ax8Var = bx8Var3.y;
                byte b3 = yw8Var2.a;
                RectF rectF3 = yw8Var2.d;
                float f2 = rectF3.left;
                float f3 = rectF3.top;
                ProfileActivity profileActivity = ((cx8) ax8Var).b;
                RectF rectF4 = ProfileActivity.s7;
                profileActivity.E2(f2, f3, b3);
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
                    profileActivity2.j4(true, false);
                    return;
                }
                return;
            case 20:
                ProfileActivity profileActivity3 = (ProfileActivity) this.b;
                TLRPC.Chat chat = (TLRPC.Chat) this.c;
                RectF rectF6 = ProfileActivity.s7;
                bm.g("https://" + profileActivity3.getMessagesController().P2 + "/" + we2.K(chat, false));
                return;
            case 21:
                ProfileActivity profileActivity4 = (ProfileActivity) this.b;
                View view = (View) this.c;
                RectF rectF7 = ProfileActivity.s7;
                profileActivity4.getClass();
                ((gtb) view).setChecked(profileActivity4.t2.f());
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
                ca2 ca2Var = (ca2) this.c;
                RectF rectF9 = ProfileActivity.s7;
                y92 y92Var = ca2Var.e;
                bm3 bm3Var = profileActivity6.l5;
                View E = (bm3Var == null || bm3Var.getFragmentView() == null) ? profileActivity6.m5.E() : profileActivity6.l5.getFragmentView();
                RectF rectF10 = profileActivity6.D6;
                profileActivity6.C6 = prc.c(y92Var, E, rectF10) ? rectF10.left : 0.0f;
                profileActivity6.c2();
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
                profileActivity9.presentFragment(new kw1(bundle), true);
                return;
            case 27:
                ProfileActivity profileActivity10 = (ProfileActivity) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                RectF rectF14 = ProfileActivity.s7;
                profileActivity10.H2 = ((TLRPC.TL_channels_channelParticipant) tLObject2).participant;
                return;
            case 28:
                hy8 hy8Var = (hy8) this.b;
                wn6 wn6Var = (wn6) this.c;
                ProfileActivity profileActivity11 = hy8Var.Q2.c;
                m41.x(profileActivity11.getParentActivity(), profileActivity11.s5, wn6Var.m(), wn6Var.m() == 1 ? ((TLRPC.Dialog) wn6Var.n(0)).id : 0L, nwb.w0(nwb.uj, hy8Var.H0), nwb.w0(nwb.wj, hy8Var.H0)).j();
                return;
            default:
                bz8 bz8Var = (bz8) this.b;
                wn6 wn6Var2 = (wn6) this.c;
                ProfileActivity profileActivity12 = bz8Var.Q2;
                m41.x(profileActivity12.getParentActivity(), profileActivity12.s5, wn6Var2.m(), wn6Var2.m() == 1 ? ((TLRPC.Dialog) wn6Var2.n(0)).id : 0L, nwb.w0(nwb.uj, bz8Var.H0), nwb.w0(nwb.wj, bz8Var.H0)).j();
                return;
        }
    }

    public /* synthetic */ kk8(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
