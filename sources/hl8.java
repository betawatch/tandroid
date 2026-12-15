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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hl8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ hl8(fz8 fz8Var, wo6 wo6Var, int i) {
        this.a = (byte) 29;
        this.b = fz8Var;
        this.c = wo6Var;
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
                bm8 bm8Var = (bm8) this.c;
                vVar2.r.r4 = false;
                if (bm8Var.s) {
                    return;
                }
                bm8Var.a.v0(false, true);
                return;
            case 2:
                qk8 qk8Var = (qk8) this.b;
                Runnable runnable = (Runnable) this.c;
                if (qk8Var.b.o4 == runnable) {
                    runnable.run();
                    return;
                }
                return;
            case 3:
                kn8 kn8Var = (kn8) this.b;
                SurfaceTexture surfaceTexture = (SurfaceTexture) this.c;
                if (kn8Var.a == surfaceTexture && kn8Var.getSurfaceTexture() == null) {
                    kn8Var.setSurfaceTexture(surfaceTexture);
                    return;
                }
                return;
            case 4:
                gr8 gr8Var = (gr8) this.b;
                bm.g((String) this.c);
                gr8Var.b(true);
                return;
            case 5:
                gr8 gr8Var2 = (gr8) this.b;
                bm.g(db7.h0(((TLRPC.PollAnswer) this.c).text, false));
                gr8Var2.b(true);
                return;
            case 6:
                gr8 gr8Var3 = (gr8) this.b;
                byte[] bArr = (byte[]) this.c;
                tga B = tga.B(gr8Var3.I.K1);
                db7 db7Var = gr8Var3.I;
                if (db7Var != null && (db7.n1(db7Var) instanceof TLRPC.TL_messageMediaPoll)) {
                    long B0 = db7.B0(db7Var.k);
                    int f1 = db7Var.f1();
                    TLRPC.TL_messages_deletePollAnswer tL_messages_deletePollAnswer = new TLRPC.TL_messages_deletePollAnswer();
                    tL_messages_deletePollAnswer.peer = B.getMessagesController().j1(B0);
                    tL_messages_deletePollAnswer.msg_id = f1;
                    tL_messages_deletePollAnswer.option = bArr;
                    ConnectionsManager connectionsManager = B.getConnectionsManager();
                    tr3 tr3Var = Utilities.d;
                    Objects.requireNonNull(tr3Var);
                    connectionsManager.sendRequestTyped(tL_messages_deletePollAnswer, new wg2(tr3Var, objArr == true ? 1 : 0), new ir8(B, (byte) 22));
                }
                gr8Var3.b(true);
                return;
            case 7:
                an2 an2Var = (an2) this.b;
                id2 id2Var = (id2) this.c;
                an2Var.getClass();
                id2Var.run();
                an2Var.a.remove(id2Var);
                return;
            case 8:
                js8 js8Var = (js8) this.b;
                TLObject tLObject = (TLObject) this.c;
                js8Var.N = false;
                if (tLObject instanceof TLRPC.SearchPostsFlood) {
                    TLRPC.SearchPostsFlood searchPostsFlood = (TLRPC.SearchPostsFlood) tLObject;
                    js8Var.d = searchPostsFlood;
                    if (searchPostsFlood.query_is_free) {
                        js8Var.a(false);
                        return;
                    } else {
                        js8Var.d();
                        js8Var.c.h3.O(true);
                        return;
                    }
                }
                return;
            case 9:
                ((cnc) this.b).a((Bitmap) this.c);
                return;
            case 10:
                ((mv8) this.b).k((iib) this.c);
                return;
            case 11:
                lp3 lp3Var = (lp3) this.b;
                iib iibVar = (iib) this.c;
                mv8 mv8Var = (mv8) lp3Var.d;
                Bitmap bitmap = mv8Var.a;
                if (bitmap != null) {
                    bitmap.recycle();
                    if (iibVar.M0 == mv8Var.a) {
                        iibVar.M0 = null;
                    }
                    mv8Var.a = null;
                    mv8Var.invalidate();
                    return;
                }
                return;
            case 12:
                wv8 wv8Var = (wv8) this.b;
                uv8 uv8Var = (uv8) this.c;
                synchronized (wv8Var.a) {
                    if (wv8Var.f) {
                        return;
                    }
                    ArrayList arrayList = (ArrayList) wv8Var.d.get(uv8Var);
                    if (arrayList != null) {
                        int size = arrayList.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj2 = arrayList.get(i2);
                            i2++;
                            if (((vv8) obj2).a != null) {
                                sv8 sv8Var = (sv8) wv8Var.c.get(uv8Var);
                                if (sv8Var != null) {
                                    yt4Var2 = sv8Var.a;
                                } else {
                                    byte b = 18;
                                    if (wv8Var.a()) {
                                        try {
                                            b96 c = wv8Var.h.a.c(uv8Var.a, uv8Var.b);
                                            c.b();
                                            yt4Var = new yt4(c, obj, b);
                                        } catch (LinkageError | OutOfMemoryError | RuntimeException e) {
                                            try {
                                                cg4.g(e, true);
                                            } catch (LinkageError | RuntimeException unused) {
                                            }
                                            yt4Var = new yt4(obj, e, b);
                                        }
                                        synchronized (wv8Var.a) {
                                            if (wv8Var.f) {
                                                return;
                                            }
                                            if (sv8Var == null && ((Throwable) yt4Var.c) == null) {
                                                wv8Var.c(uv8Var, yt4Var);
                                            }
                                            ArrayList arrayList2 = (ArrayList) wv8Var.d.remove(uv8Var);
                                            if (arrayList2 != null) {
                                                int size2 = arrayList2.size();
                                                while (i < size2) {
                                                    Object obj3 = arrayList2.get(i);
                                                    i++;
                                                    vv8 vv8Var = (vv8) obj3;
                                                    try {
                                                        tv8 tv8Var = vv8Var.a;
                                                        vv8Var.a = null;
                                                        if (tv8Var != null) {
                                                            tv8Var.a(yt4Var);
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
                                    yt4Var2 = new yt4(obj, wv8Var.n, b);
                                }
                                yt4Var = yt4Var2;
                                synchronized (wv8Var.a) {
                                }
                            }
                        }
                    }
                    wv8Var.d.remove(uv8Var);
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
                evb evbVar = (evb) this.c;
                boolean z = !privacySettingsActivity2.W;
                privacySettingsActivity2.W = z;
                evbVar.setChecked(z);
                return;
            case 17:
                ((tw8) this.b).getMessagesController().u5(null, ((Long) this.c).longValue());
                return;
            case 18:
                yx8 yx8Var = (yx8) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                ArrayList arrayList4 = yx8Var.a;
                int i3 = yx8Var.s;
                int size3 = arrayList3.size();
                yx8Var.s = size3;
                if (i3 != size3 && yx8Var.Q != null) {
                    yx8Var.g();
                }
                int size4 = arrayList4.size();
                for (int i4 = 0; i4 < size4; i4++) {
                    vx8 vx8Var = (vx8) arrayList4.get(i4);
                    if (vx8Var.o && !vx8Var.p) {
                        arrayList3.add(vx8Var);
                    } else if (yx8.i(vx8Var.a, arrayList3) == null) {
                        yx8 yx8Var2 = vx8Var.y;
                        float f = yx8Var2.L;
                        RectF rectF = vx8Var.c;
                        RectF rectF2 = vx8Var.f;
                        qh6 qh6Var = vx8Var.r;
                        if (qh6Var != null) {
                            qh6Var.a();
                            vx8Var.t = false;
                            vx8Var.s = false;
                        }
                        vx8Var.o = true;
                        Object[] objArr2 = rectF.left - 1.0f <= f;
                        Object[] objArr3 = rectF.right + 1.0f >= ((float) yx8Var2.getMeasuredWidth()) - f;
                        if (objArr2 != false && objArr3 != false) {
                            objArr3 = false;
                            objArr2 = false;
                        }
                        vx8Var.g.set(rectF);
                        rectF2.set(rectF);
                        if (objArr2 == true) {
                            rectF2.right = rectF2.left;
                        } else if (objArr3 == true) {
                            rectF2.left = rectF2.right;
                        } else {
                            byte b2 = vx8Var.a;
                            if ((b2 == 3 || b2 == 2) && yx8Var2.F == 1) {
                                rectF2.left = rectF2.right;
                            } else {
                                float centerX = rectF2.centerX();
                                rectF2.right = centerX;
                                rectF2.left = centerX;
                            }
                        }
                        vx8Var.e.e(true, 0.0f);
                        arrayList3.add(vx8Var);
                    }
                }
                arrayList4.clear();
                arrayList4.addAll(arrayList3);
                yx8Var.invalidate();
                return;
            case 19:
                yx8 yx8Var3 = (yx8) this.b;
                vx8 vx8Var2 = (vx8) this.c;
                xx8 xx8Var = yx8Var3.y;
                byte b3 = vx8Var2.a;
                RectF rectF3 = vx8Var2.d;
                float f2 = rectF3.left;
                float f3 = rectF3.top;
                ProfileActivity profileActivity = ((zx8) xx8Var).b;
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
                ((avb) view).setChecked(profileActivity4.t2.f());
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
                profileActivity6.C6 = ktc.c(w92Var, D, rectF10) ? rectF10.left : 0.0f;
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
                fz8 fz8Var = (fz8) this.b;
                wo6 wo6Var = (wo6) this.c;
                ProfileActivity profileActivity11 = fz8Var.Q2.c;
                m41.x(profileActivity11.getParentActivity(), profileActivity11.s5, wo6Var.m(), wo6Var.m() == 1 ? ((TLRPC.Dialog) wo6Var.n(0)).id : 0L, gyb.u0(gyb.oj, fz8Var.H0), gyb.u0(gyb.qj, fz8Var.H0)).j();
                return;
        }
    }

    public /* synthetic */ hl8(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
