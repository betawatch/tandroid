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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fl8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ fl8(dz8 dz8Var, uo6 uo6Var, int i) {
        this.a = (byte) 29;
        this.b = dz8Var;
        this.c = uo6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0386 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        yt4 yt4Var;
        yt4 yt4Var2;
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
                zl8 zl8Var = (zl8) this.c;
                vVar2.r.r4 = false;
                if (zl8Var.s) {
                    return;
                }
                zl8Var.a.v0(false, true);
                return;
            case 2:
                ok8 ok8Var = (ok8) this.b;
                Runnable runnable = (Runnable) this.c;
                if (ok8Var.b.o4 == runnable) {
                    runnable.run();
                    return;
                }
                return;
            case 3:
                in8 in8Var = (in8) this.b;
                SurfaceTexture surfaceTexture = (SurfaceTexture) this.c;
                if (in8Var.a == surfaceTexture && in8Var.getSurfaceTexture() == null) {
                    in8Var.setSurfaceTexture(surfaceTexture);
                    return;
                }
                return;
            case 4:
                er8 er8Var = (er8) this.b;
                bm.g((String) this.c);
                er8Var.b(true);
                return;
            case 5:
                er8 er8Var2 = (er8) this.b;
                bm.g(bb7.h0(((TLRPC.PollAnswer) this.c).text, false));
                er8Var2.b(true);
                return;
            case 6:
                er8 er8Var3 = (er8) this.b;
                byte[] bArr = (byte[]) this.c;
                rga B = rga.B(er8Var3.I.K1);
                bb7 bb7Var = er8Var3.I;
                if (bb7Var != null && (bb7.n1(bb7Var) instanceof TLRPC.TL_messageMediaPoll)) {
                    long B0 = bb7.B0(bb7Var.k);
                    int f1 = bb7Var.f1();
                    TLRPC.TL_messages_deletePollAnswer tL_messages_deletePollAnswer = new TLRPC.TL_messages_deletePollAnswer();
                    tL_messages_deletePollAnswer.peer = B.getMessagesController().j1(B0);
                    tL_messages_deletePollAnswer.msg_id = f1;
                    tL_messages_deletePollAnswer.option = bArr;
                    ConnectionsManager connectionsManager = B.getConnectionsManager();
                    tr3 tr3Var = Utilities.d;
                    Objects.requireNonNull(tr3Var);
                    connectionsManager.sendRequestTyped(tL_messages_deletePollAnswer, new wg2(tr3Var, objArr == true ? 1 : 0), new gr8(B, (byte) 22));
                }
                er8Var3.b(true);
                return;
            case 7:
                an2 an2Var = (an2) this.b;
                id2 id2Var = (id2) this.c;
                an2Var.getClass();
                id2Var.run();
                an2Var.a.remove(id2Var);
                return;
            case 8:
                hs8 hs8Var = (hs8) this.b;
                TLObject tLObject = (TLObject) this.c;
                hs8Var.N = false;
                if (tLObject instanceof TLRPC.SearchPostsFlood) {
                    TLRPC.SearchPostsFlood searchPostsFlood = (TLRPC.SearchPostsFlood) tLObject;
                    hs8Var.d = searchPostsFlood;
                    if (searchPostsFlood.query_is_free) {
                        hs8Var.a(false);
                        return;
                    } else {
                        hs8Var.d();
                        hs8Var.c.h3.O(true);
                        return;
                    }
                }
                return;
            case 9:
                ((zmc) this.b).a((Bitmap) this.c);
                return;
            case 10:
                ((kv8) this.b).k((gib) this.c);
                return;
            case 11:
                lp3 lp3Var = (lp3) this.b;
                gib gibVar = (gib) this.c;
                kv8 kv8Var = (kv8) lp3Var.d;
                Bitmap bitmap = kv8Var.a;
                if (bitmap != null) {
                    bitmap.recycle();
                    if (gibVar.M0 == kv8Var.a) {
                        gibVar.M0 = null;
                    }
                    kv8Var.a = null;
                    kv8Var.invalidate();
                    return;
                }
                return;
            case 12:
                uv8 uv8Var = (uv8) this.b;
                sv8 sv8Var = (sv8) this.c;
                synchronized (uv8Var.a) {
                    if (uv8Var.f) {
                        return;
                    }
                    ArrayList arrayList = (ArrayList) uv8Var.d.get(sv8Var);
                    if (arrayList != null) {
                        int size = arrayList.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj2 = arrayList.get(i2);
                            i2++;
                            if (((tv8) obj2).a != null) {
                                qv8 qv8Var = (qv8) uv8Var.c.get(sv8Var);
                                if (qv8Var != null) {
                                    yt4Var2 = qv8Var.a;
                                } else {
                                    byte b = 18;
                                    if (uv8Var.a()) {
                                        try {
                                            z86 c = uv8Var.h.a.c(sv8Var.a, sv8Var.b);
                                            c.b();
                                            yt4Var = new yt4(c, obj, b);
                                        } catch (LinkageError | OutOfMemoryError | RuntimeException e) {
                                            try {
                                                cg4.g(e, true);
                                            } catch (LinkageError | RuntimeException unused) {
                                            }
                                            yt4Var = new yt4(obj, e, b);
                                        }
                                        synchronized (uv8Var.a) {
                                            if (uv8Var.f) {
                                                return;
                                            }
                                            if (qv8Var == null && ((Throwable) yt4Var.c) == null) {
                                                uv8Var.c(sv8Var, yt4Var);
                                            }
                                            ArrayList arrayList2 = (ArrayList) uv8Var.d.remove(sv8Var);
                                            if (arrayList2 != null) {
                                                int size2 = arrayList2.size();
                                                while (i < size2) {
                                                    Object obj3 = arrayList2.get(i);
                                                    i++;
                                                    tv8 tv8Var = (tv8) obj3;
                                                    try {
                                                        rv8 rv8Var = tv8Var.a;
                                                        tv8Var.a = null;
                                                        if (rv8Var != null) {
                                                            rv8Var.a(yt4Var);
                                                        }
                                                    } catch (LinkageError | RuntimeException e2) {
                                                        try {
                                                            cg4.g(e2, true);
                                                        } catch (LinkageError | RuntimeException unused2) {
                                                        }
                                                    }
                                                }
                                                return;
                                            }
                                            return;
                                        }
                                    }
                                    yt4Var2 = new yt4(obj, uv8Var.n, b);
                                }
                                yt4Var = yt4Var2;
                                synchronized (uv8Var.a) {
                                }
                            }
                        }
                    }
                    uv8Var.d.remove(sv8Var);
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
                cvb cvbVar = (cvb) this.c;
                boolean z = !privacySettingsActivity2.W;
                privacySettingsActivity2.W = z;
                cvbVar.setChecked(z);
                return;
            case 17:
                ((rw8) this.b).getMessagesController().u5(null, ((Long) this.c).longValue());
                return;
            case 18:
                wx8 wx8Var = (wx8) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                ArrayList arrayList4 = wx8Var.a;
                int i3 = wx8Var.s;
                int size3 = arrayList3.size();
                wx8Var.s = size3;
                if (i3 != size3 && wx8Var.Q != null) {
                    wx8Var.g();
                }
                int size4 = arrayList4.size();
                for (int i4 = 0; i4 < size4; i4++) {
                    tx8 tx8Var = (tx8) arrayList4.get(i4);
                    if (tx8Var.o && !tx8Var.p) {
                        arrayList3.add(tx8Var);
                    } else if (wx8.i(tx8Var.a, arrayList3) == null) {
                        wx8 wx8Var2 = tx8Var.y;
                        float f = wx8Var2.L;
                        RectF rectF = tx8Var.c;
                        RectF rectF2 = tx8Var.f;
                        oh6 oh6Var = tx8Var.r;
                        if (oh6Var != null) {
                            oh6Var.a();
                            tx8Var.t = false;
                            tx8Var.s = false;
                        }
                        tx8Var.o = true;
                        Object[] objArr2 = rectF.left - 1.0f <= f;
                        Object[] objArr3 = rectF.right + 1.0f >= ((float) wx8Var2.getMeasuredWidth()) - f;
                        if (objArr2 != false && objArr3 != false) {
                            objArr3 = false;
                            objArr2 = false;
                        }
                        tx8Var.g.set(rectF);
                        rectF2.set(rectF);
                        if (objArr2 == true) {
                            rectF2.right = rectF2.left;
                        } else if (objArr3 == true) {
                            rectF2.left = rectF2.right;
                        } else {
                            byte b2 = tx8Var.a;
                            if ((b2 == 3 || b2 == 2) && wx8Var2.F == 1) {
                                rectF2.left = rectF2.right;
                            } else {
                                float centerX = rectF2.centerX();
                                rectF2.right = centerX;
                                rectF2.left = centerX;
                            }
                        }
                        tx8Var.e.e(true, 0.0f);
                        arrayList3.add(tx8Var);
                    }
                }
                arrayList4.clear();
                arrayList4.addAll(arrayList3);
                wx8Var.invalidate();
                return;
            case 19:
                wx8 wx8Var3 = (wx8) this.b;
                tx8 tx8Var2 = (tx8) this.c;
                vx8 vx8Var = wx8Var3.y;
                byte b3 = tx8Var2.a;
                RectF rectF3 = tx8Var2.d;
                float f2 = rectF3.left;
                float f3 = rectF3.top;
                ProfileActivity profileActivity = ((xx8) vx8Var).b;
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
                ((yub) view).setChecked(profileActivity4.t2.f());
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
                profileActivity6.C6 = itc.c(w92Var, D, rectF10) ? rectF10.left : 0.0f;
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
                dz8 dz8Var = (dz8) this.b;
                uo6 uo6Var = (uo6) this.c;
                ProfileActivity profileActivity11 = dz8Var.Q2.c;
                m41.x(profileActivity11.getParentActivity(), profileActivity11.s5, uo6Var.m(), uo6Var.m() == 1 ? ((TLRPC.Dialog) uo6Var.n(0)).id : 0L, eyb.u0(eyb.oj, dz8Var.H0), eyb.u0(eyb.qj, dz8Var.H0)).j();
                return;
        }
    }

    public /* synthetic */ fl8(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
