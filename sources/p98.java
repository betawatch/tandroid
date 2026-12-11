// default package

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebResourceRequest;
import android.widget.ImageView;
import androidx.car.app.IOnDoneCallback;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import org.json.JSONObject;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.p;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class p98 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ p98(he8 he8Var, TLRPC.TL_error tL_error, TLObject tLObject, boolean z) {
        this.a = (byte) 4;
        this.b = he8Var;
        this.c = tL_error;
        this.d = tLObject;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:398:0x0923  */
    /* JADX WARN: Removed duplicated region for block: B:406:0x094e  */
    /* JADX WARN: Removed duplicated region for block: B:411:0x09a3  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        TLRPC.TL_availableReaction tL_availableReaction;
        boolean[] zArr;
        boolean z;
        ImageReceiver imageReceiver;
        TLRPC.TL_availableReaction tL_availableReaction2;
        pm pmVar;
        TL_stories.StoryItem storyItem;
        TLRPC.MessageMedia messageMedia;
        TLRPC.Document document;
        TLRPC.Document document2;
        JSONObject optJSONObject;
        String optString;
        TLRPC.Message message;
        f89 f89Var;
        String str;
        int i;
        String str2;
        v79 v79Var;
        int i2;
        int i3;
        byte b = 4;
        wv1 wv1Var = null;
        byte b2 = 0;
        int i4 = 0;
        switch (this.a) {
            case 0:
                ((p) this.b).v0((TLRPC.TL_error) this.c, (TLRPC.TL_payments_sendPaymentForm) this.d);
                break;
            case 1:
                ed8 ed8Var = (ed8) this.b;
                sc9 sc9Var = (sc9) this.c;
                View view = (View) this.d;
                zd8 zd8Var = ed8Var.a;
                zd8Var.U2 = true;
                yd8 yd8Var = zd8Var.o1;
                ImageReceiver imageReceiver2 = zd8Var.L2;
                boolean[] zArr2 = {false};
                qeb qebVar = zd8Var.e0;
                qebVar.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setListener(new ol(qebVar, (byte) 2)).setDuration(150L).start();
                int M = am.M(8.0f);
                qeb qebVar2 = new qeb(zd8Var.getContext(), zd8Var.X0);
                zd8Var.e0 = qebVar2;
                qebVar2.setPadding(M, M, M, M);
                zd8Var.d0.addView(zd8Var.e0, b1f.e(40, 40, 3));
                pm pmVar2 = zd8Var.O2;
                if (pmVar2 != null) {
                    pmVar2.o(zd8Var);
                    zd8Var.O2 = null;
                }
                rm rmVar = zd8Var.M2;
                if (rmVar != null) {
                    rmVar.d(zd8Var);
                    zd8Var.M2 = null;
                }
                zd8Var.P2 = false;
                if (sc9Var.g != 0) {
                    zd8Var.P2 = true;
                    pm pmVar3 = new pm(2, zd8Var.c2, sc9Var.g);
                    zd8Var.O2 = pmVar3;
                    pmVar3.b(zd8Var);
                } else if (sc9Var.f != null && (tL_availableReaction = (TLRPC.TL_availableReaction) rx6.d0(zd8Var.c2).r.get(sc9Var.f)) != null) {
                    zd8Var.N2.Y(null, null, vs5.b(tL_availableReaction.select_animation), "60_60", null, null, null, 0L, null, null, 0);
                    TLRPC.Document document3 = tL_availableReaction.around_animation;
                    String a = oc9.a();
                    vs5 b3 = vs5.b(document3);
                    zArr = zArr2;
                    imageReceiver2.d0(b3, a, null, null, null, 0);
                    if (imageReceiver2.y() != null) {
                        imageReceiver2.y().J(0, false, true);
                    }
                    zd8Var.e0.setReaction(sc9Var);
                    if (zd8Var.d1) {
                        TL_stories.StoryItem storyItem2 = yd8Var.a;
                        if (storyItem2.sent_reaction == null) {
                            if (storyItem2.views == null) {
                                storyItem2.views = new TL_stories.TL_storyViews();
                            }
                            TL_stories.StoryItem storyItem3 = yd8Var.a;
                            TL_stories.StoryViews storyViews = storyItem3.views;
                            z = true;
                            storyViews.reactions_count++;
                            vc9.b(null, storyItem3.sent_reaction, storyViews);
                            zd8Var.c1(true);
                            if (sc9Var.g != 0 && (pmVar = zd8Var.e0.f) != null) {
                                rm a2 = rm.a(pmVar, false, z);
                                zd8Var.M2 = a2;
                                a2.f(zd8Var);
                            }
                            zd8Var.s1.i0(zd8Var.b1, yd8Var.a, sc9Var);
                            int[] iArr = new int[2];
                            view.getLocationInWindow(iArr);
                            int[] iArr2 = new int[2];
                            zd8Var.getLocationInWindow(iArr2);
                            zd8Var.W2 = iArr[0] - iArr2[0];
                            zd8Var.X2 = iArr[1] - iArr2[1];
                            zd8Var.Y2 = view.getMeasuredHeight();
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                            zd8Var.V2 = 0.0f;
                            zd8Var.invalidate();
                            qeb qebVar3 = zd8Var.e0;
                            qebVar3.setAllowDrawReaction(false);
                            imageReceiver = qebVar3.e;
                            if (sc9Var.g == 0 && (tL_availableReaction2 = (TLRPC.TL_availableReaction) rx6.d0(djc.t0).r.get(sc9Var.f)) != null) {
                                imageReceiver.d0(vs5.b(tL_availableReaction2.center_icon), "40_40_nolimit", null, "tgs", tL_availableReaction2, 1);
                                imageReceiver.M(0);
                            }
                            ofFloat.addUpdateListener(new gl(ed8Var, ofFloat, zArr, (byte) 4));
                            ofFloat.addListener(new k8(ed8Var, zArr, qebVar3, (byte) 10));
                            ofFloat.setDuration(220L);
                            ofFloat.start();
                            zd8Var.Q0(false);
                            break;
                        }
                    }
                    z = true;
                    if (sc9Var.g != 0) {
                        rm a22 = rm.a(pmVar, false, z);
                        zd8Var.M2 = a22;
                        a22.f(zd8Var);
                    }
                    zd8Var.s1.i0(zd8Var.b1, yd8Var.a, sc9Var);
                    int[] iArr3 = new int[2];
                    view.getLocationInWindow(iArr3);
                    int[] iArr22 = new int[2];
                    zd8Var.getLocationInWindow(iArr22);
                    zd8Var.W2 = iArr3[0] - iArr22[0];
                    zd8Var.X2 = iArr3[1] - iArr22[1];
                    zd8Var.Y2 = view.getMeasuredHeight();
                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                    zd8Var.V2 = 0.0f;
                    zd8Var.invalidate();
                    qeb qebVar32 = zd8Var.e0;
                    qebVar32.setAllowDrawReaction(false);
                    imageReceiver = qebVar32.e;
                    if (sc9Var.g == 0) {
                        imageReceiver.d0(vs5.b(tL_availableReaction2.center_icon), "40_40_nolimit", null, "tgs", tL_availableReaction2, 1);
                        imageReceiver.M(0);
                    }
                    ofFloat2.addUpdateListener(new gl(ed8Var, ofFloat2, zArr, (byte) 4));
                    ofFloat2.addListener(new k8(ed8Var, zArr, qebVar32, (byte) 10));
                    ofFloat2.setDuration(220L);
                    ofFloat2.start();
                    zd8Var.Q0(false);
                }
                zArr = zArr2;
                zd8Var.e0.setReaction(sc9Var);
                if (zd8Var.d1) {
                }
                z = true;
                if (sc9Var.g != 0) {
                }
                zd8Var.s1.i0(zd8Var.b1, yd8Var.a, sc9Var);
                int[] iArr32 = new int[2];
                view.getLocationInWindow(iArr32);
                int[] iArr222 = new int[2];
                zd8Var.getLocationInWindow(iArr222);
                zd8Var.W2 = iArr32[0] - iArr222[0];
                zd8Var.X2 = iArr32[1] - iArr222[1];
                zd8Var.Y2 = view.getMeasuredHeight();
                ValueAnimator ofFloat22 = ValueAnimator.ofFloat(0.0f, 1.0f);
                zd8Var.V2 = 0.0f;
                zd8Var.invalidate();
                qeb qebVar322 = zd8Var.e0;
                qebVar322.setAllowDrawReaction(false);
                imageReceiver = qebVar322.e;
                if (sc9Var.g == 0) {
                }
                ofFloat22.addUpdateListener(new gl(ed8Var, ofFloat22, zArr, (byte) 4));
                ofFloat22.addListener(new k8(ed8Var, zArr, qebVar322, (byte) 10));
                ofFloat22.setDuration(220L);
                ofFloat22.start();
                zd8Var.Q0(false);
                break;
            case 2:
                zdb zdbVar = (zdb) this.b;
                TL_stories.StoryItem storyItem4 = (TL_stories.StoryItem) this.c;
                xkc xkcVar = (xkc) this.d;
                while (b2 < zdbVar.i.size()) {
                    ca7 ca7Var = (ca7) zdbVar.i.get(b2);
                    if (ca7Var != null && (storyItem = ca7Var.l) != null && (messageMedia = storyItem.media) != null && (document = storyItem4.media.document) != null && (document2 = messageMedia.document) != null && document2.id == document.id) {
                        xkcVar.a(document2);
                        break;
                    } else {
                        b2++;
                    }
                }
                xkcVar.a(null);
                break;
            case 3:
                ud8 ud8Var = (ud8) this.b;
                e83 e83Var = (e83) this.c;
                TL_stories.StoryItem storyItem5 = (TL_stories.StoryItem) this.d;
                zd8 zd8Var2 = ud8Var.x;
                ck.P(zd8Var2.getContext(), null, e83Var, new zb8(ud8Var, storyItem5, e83Var, r11 ? (byte) 1 : (byte) 0));
                ud8 ud8Var2 = zd8Var2.T0;
                if (ud8Var2 != null) {
                    ud8Var2.a();
                    break;
                }
                break;
            case 4:
                he8 he8Var = (he8) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                TLObject tLObject = (TLObject) this.d;
                if (tL_error == null) {
                    he8Var.n1 = (TLRPC.TL_chatInviteExported) tLObject;
                    TLRPC.ChatFull N0 = li7.s1(he8Var.a).N0(he8Var.l1);
                    if (N0 != null) {
                        N0.exported_invite = he8Var.n1;
                    }
                    he8Var.k1.setLink(he8Var.n1.link);
                }
                he8Var.m1 = false;
                break;
            case 5:
                PhotoViewer photoViewer = (PhotoViewer) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                kh8 kh8Var = (kh8) this.d;
                Drawable[] drawableArr = PhotoViewer.f9;
                photoViewer.B4.f0(bitmap);
                photoViewer.s5.setUndoCutState(true);
                photoViewer.k2(true, true);
                am.r(kh8Var);
                am.g3(kh8Var, 800L);
                break;
            case 6:
                PhotoViewer photoViewer2 = (PhotoViewer) this.b;
                ys5 ys5Var = (ys5) this.c;
                String str3 = (String) this.d;
                Drawable[] drawableArr2 = PhotoViewer.f9;
                ys5Var.a();
                if (str3.equals(photoViewer2.B4.R)) {
                    photoViewer2.v4 = (byte) 2;
                    photoViewer2.w4 = str3;
                    break;
                }
                break;
            case 7:
                PhotoViewer photoViewer3 = (PhotoViewer) this.b;
                boolean[] zArr3 = (boolean[]) this.c;
                ei8 ei8Var = (ei8) this.d;
                Drawable[] drawableArr3 = PhotoViewer.f9;
                if (!zArr3[0]) {
                    ImageView imageView = photoViewer3.x3;
                    if (imageView != null) {
                        imageView.setVisibility(0);
                    }
                    SurfaceView surfaceView = photoViewer3.D2;
                    if (surfaceView != null) {
                        surfaceView.setVisibility(4);
                    }
                    zArr3[0] = true;
                    ei8Var.run();
                    break;
                }
                break;
            case 8:
                ek8 ek8Var = (ek8) this.b;
                ek8 ek8Var2 = (ek8) this.c;
                int[] iArr4 = (int[]) this.d;
                PhotoViewer photoViewer4 = ek8Var.d;
                if (photoViewer4.E != null && ek8Var2 == photoViewer4.E8) {
                    photoViewer4.E8 = null;
                    photoViewer4.x8 = iArr4[5];
                    photoViewer4.p8 = iArr4[4];
                    photoViewer4.q8 = iArr4[7];
                    float f = photoViewer4.n8 / 8;
                    PhotoViewer photoViewer5 = ek8Var.d;
                    photoViewer4.y8 = (long) ((f * photoViewer5.p8) / 1000.0f);
                    boolean z2 = photoViewer5.r8;
                    PhotoViewer photoViewer6 = ek8Var.d;
                    if (z2) {
                        photoViewer6.i8 = iArr4[8];
                        photoViewer6.S2();
                        if (ek8Var.d.f8 > ek8Var.d.g8 - 1) {
                            PhotoViewer photoViewer7 = ek8Var.d;
                            photoViewer7.f8 = photoViewer7.g8 - 1;
                        }
                        PhotoViewer photoViewer8 = ek8Var.d;
                        if (!photoViewer8.I4) {
                            qmc qmcVar = photoViewer8.k1;
                            r11 = photoViewer8.g8 > 1;
                            PhotoViewer photoViewer9 = ek8Var.d;
                            qmcVar.a(Math.min(photoViewer9.l8, ek8Var.d.m8), r11, photoViewer9.r);
                        }
                        if (o21.a) {
                            StringBuilder sb = new StringBuilder("compressionsCount = ");
                            sb.append(ek8Var.d.g8);
                            sb.append(" w = ");
                            sb.append(ek8Var.d.j8);
                            sb.append(" h = ");
                            sb.append(ek8Var.d.k8);
                            sb.append(" r = ");
                            j10.q(ek8Var.d.i8, sb);
                        }
                        ek8Var.d.V7.invalidate();
                    } else {
                        if (!photoViewer6.I4) {
                            photoViewer6.k1.a(Math.min(photoViewer6.l8, ek8Var.d.m8), false, photoViewer6.r);
                        }
                        ek8Var.d.g8 = 0;
                    }
                    ek8Var.d.P2();
                    ek8Var.d.J2();
                    break;
                }
                break;
            case 9:
                ov ovVar = (ov) this.b;
                String str4 = (String) this.c;
                WebResourceRequest webResourceRequest = (WebResourceRequest) this.d;
                ck8 ck8Var = (ck8) ovVar.b;
                try {
                    HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str4).openConnection();
                    httpURLConnection.setRequestMethod("POST");
                    for (Map.Entry<String, String> entry : webResourceRequest.getRequestHeaders().entrySet()) {
                        httpURLConnection.addRequestProperty(entry.getKey(), entry.getValue());
                    }
                    httpURLConnection.setDoOutput(true);
                    OutputStream outputStream = httpURLConnection.getOutputStream();
                    outputStream.write(new JSONObject().put("context", new JSONObject().put("client", new JSONObject().put("userAgent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/105.0.0.0 Safari/537.36,gzip(gfe)").put("clientName", "WEB").put("clientVersion", webResourceRequest.getRequestHeaders().get("X-Youtube-Client-Version")).put("osName", "Windows").put("osVersion", "10.0").put("originalUrl", "https://www.youtube.com/watch?v=" + ck8Var.x).put("platform", "DESKTOP"))).put("videoId", ck8Var.x).toString().getBytes("UTF-8"));
                    outputStream.close();
                    InputStream inputStream = httpURLConnection.getResponseCode() == 200 ? httpURLConnection.getInputStream() : httpURLConnection.getErrorStream();
                    byte[] bArr = new byte[10240];
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    while (true) {
                        int read = inputStream.read(bArr);
                        if (read == -1) {
                            byteArrayOutputStream.close();
                            inputStream.close();
                            JSONObject optJSONObject2 = new JSONObject(byteArrayOutputStream.toString("UTF-8")).optJSONObject("storyboards");
                            if (optJSONObject2 != null && (optJSONObject = optJSONObject2.optJSONObject("playerStoryboardSpecRenderer")) != null && (optString = optJSONObject.optString("spec")) != null) {
                                if (ck8Var.I == 0) {
                                    ck8Var.s = optString;
                                    break;
                                } else {
                                    ck8Var.g(optString);
                                    break;
                                }
                            }
                        } else {
                            byteArrayOutputStream.write(bArr, 0, read);
                        }
                    }
                } catch (Exception e) {
                    lf4.g(e, true);
                    return;
                }
                break;
            case 10:
                aq8 aq8Var = (aq8) this.b;
                hw1 hw1Var = (hw1) this.c;
                TLRPC.PollAnswer pollAnswer = (TLRPC.PollAnswer) this.d;
                ca7 ca7Var2 = aq8Var.I;
                byte[] bArr2 = pollAnswer.option;
                if (ca7Var2 != null && (message = ca7Var2.k) != null && (message.media instanceof TLRPC.TL_messageMediaPoll)) {
                    ca7.B0(message);
                    wv1Var = new wv1();
                    wv1Var.a = ca7Var2;
                    wv1Var.b = -1;
                    wv1Var.c = -1;
                    wv1Var.h = true;
                    wv1Var.e = bArr2;
                    wv1Var.f();
                }
                hw1Var.gc(ca7Var2, wv1Var);
                aq8Var.b(false);
                break;
            case 11:
                mq8 mq8Var = (mq8) this.b;
                lq8 lq8Var = (lq8) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                if (mq8Var.isShowing()) {
                    mq8Var.q1.remove(lq8Var);
                    if (tLObject2 != null) {
                        TLRPC.TL_messages_votesList tL_messages_votesList = (TLRPC.TL_messages_votesList) tLObject2;
                        li7.s1(mq8Var.a).k4(tL_messages_votesList.users, false);
                        lq8Var.b.addAll(tL_messages_votesList.votes);
                        lq8Var.c = tL_messages_votesList.next_offset;
                        mq8Var.y0(null);
                        mq8Var.i1.X(true);
                        break;
                    }
                }
                break;
            case 12:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                premiumPreviewFragment.getClass();
                if (tL_error2 != null) {
                    m41.e0(tL_error2);
                    break;
                } else if (!(tLObject3 instanceof TLRPC.TL_boolTrue)) {
                    gwb.x(null, 2131743453, m41.b0(premiumPreviewFragment), null);
                    break;
                }
                break;
            case 13:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                HashSet hashSet = (HashSet) this.d;
                RectF rectF = ProfileActivity.s7;
                int size = arrayList.size();
                for (int i5 = 0; i5 < size; i5++) {
                    TLRPC.User user = (TLRPC.User) arrayList.get(i5);
                    if (!hashSet.contains(Long.valueOf(user.id))) {
                        TLRPC.ChatFull chatFull = profileActivity.v2;
                        if (chatFull.participants == null) {
                            chatFull.participants = new TLRPC.TL_chatParticipants();
                        }
                        if (ve2.T(profileActivity.F2)) {
                            TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant = new TLRPC.TL_chatChannelParticipant();
                            TLRPC.TL_channelParticipant tL_channelParticipant = new TLRPC.TL_channelParticipant();
                            tL_chatChannelParticipant.channelParticipant = tL_channelParticipant;
                            tL_channelParticipant.inviter_id = profileActivity.getUserConfig().e();
                            tL_chatChannelParticipant.channelParticipant.peer = new TLRPC.TL_peerUser();
                            TLRPC.ChannelParticipant channelParticipant = tL_chatChannelParticipant.channelParticipant;
                            channelParticipant.peer.user_id = user.id;
                            channelParticipant.date = profileActivity.getConnectionsManager().getCurrentTime();
                            tL_chatChannelParticipant.user_id = user.id;
                            profileActivity.v2.participants.participants.add(tL_chatChannelParticipant);
                        } else {
                            TLRPC.TL_chatParticipant tL_chatParticipant = new TLRPC.TL_chatParticipant();
                            tL_chatParticipant.user_id = user.id;
                            tL_chatParticipant.inviter_id = djc.h(profileActivity.getAccountInstance().a).n;
                            profileActivity.v2.participants.participants.add(tL_chatParticipant);
                        }
                        profileActivity.v2.participants_count++;
                        profileActivity.getMessagesController().j4(user, false, false);
                    }
                }
                profileActivity.k4(true, false);
                break;
            case 14:
                ProfileActivity profileActivity2 = (ProfileActivity) this.b;
                String str5 = (String) this.c;
                String str6 = (String) this.d;
                RectF rectF2 = ProfileActivity.s7;
                if (am.g(str5)) {
                    m41.b0(profileActivity2).i(str6).j();
                    break;
                }
                break;
            case 15:
                ProfileActivity profileActivity3 = (ProfileActivity) this.b;
                as1 as1Var = (as1) this.c;
                hw1 hw1Var2 = (hw1) this.d;
                RectF rectF3 = ProfileActivity.s7;
                w92 w92Var = as1Var.e;
                ViewGroup viewGroup = (ViewGroup) hw1Var2.fragmentView;
                RectF rectF4 = frc.h;
                frc.c(w92Var, viewGroup, rectF4);
                profileActivity3.C6 = rectF4.left;
                profileActivity3.d2();
                break;
            case 16:
                m41.D((fh1) this.b, (TLRPC.User) this.c, ((TLRPC.Chat) this.d).title).j();
                break;
            case 17:
                aoa aoaVar = (aoa) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                e eVar = (e) this.d;
                aoaVar.J = -1;
                if (tL_error3 != null) {
                    m41.b0(eVar).g0(tL_error3, false);
                    break;
                }
                break;
            case 18:
                z19 z19Var = (z19) this.b;
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) this.c;
                u25 u25Var = (u25) this.d;
                if (!z19Var.d && savedStarGift.pinned_to_top && !savedStarGift.unsaved) {
                    u25Var.d(false, true);
                    z19Var.e.r(savedStarGift, false, false);
                }
                savedStarGift.unsaved = !savedStarGift.unsaved;
                u25Var.i(savedStarGift, true, z19Var.d);
                z19Var.a.e.n(savedStarGift, savedStarGift.unsaved);
                TL_stars.saveStarGift savestargift = new TL_stars.saveStarGift();
                savestargift.stargift = z19Var.e.h(savedStarGift);
                savestargift.unsave = savedStarGift.unsaved;
                ConnectionsManager.getInstance(z19Var.b).sendRequest(savestargift, null);
                break;
            case 19:
                z19 z19Var2 = (z19) this.b;
                TL_stars.SavedStarGift savedStarGift2 = (TL_stars.SavedStarGift) this.c;
                uz5 uz5Var = (uz5) this.d;
                aoa aoaVar2 = z19Var2.a;
                aoaVar2.e.k(z19Var2.e.d, savedStarGift2);
                uz5Var.v();
                aoaVar2.r();
                TL_stars.TL_starGiftCollection c = aoaVar2.e.c(z19Var2.e.d);
                if (c != null) {
                    m41.b0(aoaVar2.a).R(savedStarGift2.gift.getDocument(), am.V2(jh6.a0(null, null, 2131749989, d3b.p1(savedStarGift2.gift), c.title))).j();
                    break;
                }
                break;
            case 20:
                s39 s39Var = (s39) this.b;
                s39Var.V = new m39((e) this.c, (TL_wallet.card) this.d, b2);
                s39Var.dismiss();
                break;
            case 21:
                r79 r79Var = (r79) this.b;
                p69 p69Var = (p69) this.c;
                ArrayList<TLRPC.TL_shareThemeBackdropOption> arrayList2 = (ArrayList) this.d;
                TLRPC.TL_shareThemeBackdrops tL_shareThemeBackdrops = p69Var.b;
                ArrayList<TLRPC.TL_shareThemeBackdropOption> arrayList3 = tL_shareThemeBackdrops != null ? tL_shareThemeBackdrops.backdrops : null;
                if (arrayList3 != null && arrayList3 != arrayList2 && (f89Var = r79Var.d) != null && !r79Var.isFinished) {
                    d89 d89Var = f89Var.n;
                    if (d89Var != null && d89Var.a == 0 && (i3 = d89Var.f) >= 0) {
                        String[] strArr = ve0.a;
                        if (i3 < strArr.length) {
                            str = strArr[i3];
                            i = f89Var.N7;
                            if (i >= 0) {
                                String[] strArr2 = ve0.a;
                                if (i < strArr2.length) {
                                    str2 = strArr2[i];
                                    if (ve0.a(arrayList3)) {
                                        if (str2 != null) {
                                            i2 = 0;
                                            while (true) {
                                                String[] strArr3 = ve0.a;
                                                if (i2 < strArr3.length) {
                                                    if (!str2.equals(strArr3[i2])) {
                                                        i2++;
                                                    }
                                                }
                                            }
                                        }
                                        i2 = f89.G9;
                                        f89Var.N7 = i2;
                                        if (str != null) {
                                            if (f89Var.r != null) {
                                                f89Var.r = null;
                                                f89Var.s = 1.0f;
                                            }
                                            while (true) {
                                                String[] strArr4 = ve0.a;
                                                if (i4 >= strArr4.length) {
                                                    i4 = f89.G9;
                                                } else if (!str.equals(strArr4[i4])) {
                                                    i4++;
                                                }
                                            }
                                            f89Var.n = f89.t(i4);
                                            fu8 fu8Var = f89Var.c;
                                            if (fu8Var != null) {
                                                ((r79) fu8Var.b).a0();
                                            }
                                        }
                                        f89Var.invalidate();
                                    }
                                    v79Var = r79Var.e;
                                    if (v79Var != null && !v79Var.F) {
                                        if (v79Var.E) {
                                            v79Var.j();
                                            break;
                                        } else if (!v79Var.y) {
                                            TLRPC.ShareTheme shareTheme = v79Var.I;
                                            if ((shareTheme instanceof TLRPC.TL_shareThemeEmojiBackdrop) && (((TLRPC.TL_shareThemeEmojiBackdrop) shareTheme).flags & 1) != 0) {
                                                v79Var.a(shareTheme);
                                                break;
                                            }
                                        }
                                    }
                                }
                            }
                            str2 = null;
                            if (ve0.a(arrayList3)) {
                            }
                            v79Var = r79Var.e;
                            if (v79Var != null) {
                            }
                        }
                    }
                    str = null;
                    i = f89Var.N7;
                    if (i >= 0) {
                    }
                    str2 = null;
                    if (ve0.a(arrayList3)) {
                    }
                    v79Var = r79Var.e;
                    if (v79Var != null) {
                    }
                }
                break;
            case 22:
                f89 f89Var2 = (f89) this.b;
                c89 c89Var = (c89) this.c;
                Bitmap bitmap2 = (Bitmap) this.d;
                if (!c89Var.G && bitmap2 != null) {
                    c89Var.D = bitmap2;
                    f89Var2.invalidate();
                    break;
                }
                break;
            case 23:
                r86 r86Var = (r86) this.b;
                xh9 xh9Var = (xh9) this.c;
                String str7 = (String) this.d;
                if (r86Var != null) {
                    try {
                        if (((b96) r86Var).b.compareTo(q86.c) >= 0) {
                            xh9Var.a();
                            break;
                        }
                    } catch (d51 e2) {
                        Log.e("CarApp.Dispatch", "Serialization failure in ".concat(str7), e2);
                        return;
                    }
                }
                Log.w("CarApp.Dispatch", "Lifecycle is not at least created when dispatching " + xh9Var);
            case 24:
                IOnDoneCallback iOnDoneCallback = (IOnDoneCallback) this.b;
                String str8 = (String) this.c;
                try {
                    androidx.car.app.utils.e.d(str8.concat(" onSuccess"), new zb8(iOnDoneCallback, ((xh9) this.d).a(), str8, b));
                    break;
                } catch (d51 e3) {
                    androidx.car.app.utils.e.f(iOnDoneCallback, str8, e3);
                    return;
                } catch (RuntimeException e4) {
                    androidx.car.app.utils.e.f(iOnDoneCallback, str8, e4);
                    xpb.f(e4);
                    return;
                }
            case 25:
                bl9 bl9Var = (bl9) this.b;
                HashMap hashMap = (HashMap) this.c;
                g05 g05Var = (g05) this.d;
                bl9Var.getClass();
                ArrayList arrayList4 = new ArrayList();
                sk9 sk9Var = bl9Var.d;
                ArrayList arrayList5 = sk9Var.g;
                int size2 = arrayList5.size();
                int i6 = 0;
                while (i6 < size2) {
                    Object obj = arrayList5.get(i6);
                    i6++;
                    TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj;
                    TLRPC.Document document4 = stargiftattributemodel.document;
                    if (document4 != null) {
                        c05 c05Var = new c05();
                        long j = document4.id;
                        c05Var.a = j;
                        c05Var.b = stargiftattributemodel.name;
                        c05Var.d = document4;
                        Integer num = (Integer) sk9Var.n.get(Long.valueOf(j));
                        c05Var.c = num == null ? -1 : num.intValue();
                        Integer[] numArr = new Integer[1];
                        c05Var.f = d3b.v1(stargiftattributemodel.rarity, numArr);
                        c05Var.g = numArr[0];
                        Double d = (Double) hashMap.get(Long.valueOf(stargiftattributemodel.document.id));
                        c05Var.h = d != null ? d.doubleValue() : -1.0d;
                        arrayList4.add(c05Var);
                    }
                }
                g05Var.D0(arrayList4);
                break;
            case 26:
                bl9 bl9Var2 = (bl9) this.b;
                uz5 uz5Var2 = (uz5) this.c;
                c8[] c8VarArr = (c8[]) this.d;
                sk9 sk9Var2 = bl9Var2.d;
                uz5Var2.G0 = true;
                c8 c8Var = c8VarArr[1];
                if (c8Var != null) {
                    c8Var.setChecked(sk9Var2.s);
                }
                c8 c8Var2 = c8VarArr[2];
                if (c8Var2 != null) {
                    c8Var2.setChecked(sk9Var2.t);
                }
                c8 c8Var3 = c8VarArr[3];
                if (c8Var3 != null) {
                    c8Var3.setChecked(sk9Var2.u);
                    break;
                }
                break;
            case 27:
                jj5 jj5Var = (jj5) this.b;
                float[] fArr = (float[]) this.c;
                fm9 fm9Var = (fm9) this.d;
                ye9 ye9Var = jj5Var.j1;
                float w = xz6.w((ye9Var.computeVerticalScrollRange() - ye9Var.computeVerticalScrollExtent()) - ye9Var.computeVerticalScrollOffset(), am.M(24.0f), 1.0f, 0.0f);
                if (fArr[0] != w) {
                    fArr[0] = w;
                    fm9Var.invalidate();
                    break;
                }
                break;
            case 28:
                cq9 cq9Var = (cq9) this.b;
                uz5 uz5Var3 = (uz5) this.c;
                kt9 kt9Var = (kt9) this.d;
                if (cq9Var.s4 == uz5Var3) {
                    cq9Var.s4 = null;
                    if (cq9Var.L3 && cq9Var.r4 == kt9Var && !kt9Var.I.isEmpty()) {
                        cq9Var.P2();
                        break;
                    }
                }
                break;
            default:
                cq9 cq9Var2 = (cq9) this.b;
                wl0 wl0Var = (wl0) this.c;
                wl0 wl0Var2 = (wl0) this.d;
                ArrayList arrayList6 = cq9Var2.y4;
                qp9 qp9Var = cq9Var2.w3;
                if (qp9Var != null && wl0Var != null && wl0Var2 != null) {
                    int indexOf = arrayList6.indexOf(wl0Var);
                    int indexOf2 = arrayList6.indexOf(wl0Var2);
                    if (indexOf >= 0 && indexOf2 >= 0) {
                        for (int i7 = 0; i7 < arrayList6.size(); i7++) {
                            wl0 wl0Var3 = (wl0) arrayList6.get(i7);
                            long j2 = wl0Var3.t;
                            if (j2 != 0) {
                                qp9Var.W(i7, zt9.l((TL_iv.RichText) cq9Var2.v3.get(Long.valueOf(j2))));
                            } else {
                                qp9Var.W(i7, xt9.y(wl0Var3.b));
                            }
                        }
                        qp9Var.h0(Math.min(indexOf, indexOf2), Math.max(indexOf, indexOf2));
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ p98(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
