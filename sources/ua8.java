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
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.p;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ua8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ua8(mf8 mf8Var, TLRPC.TL_error tL_error, TLObject tLObject, boolean z) {
        this.a = (byte) 6;
        this.b = mf8Var;
        this.c = tL_error;
        this.d = tLObject;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:363:0x08a1  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01b9  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        TLRPC.TL_availableReaction tL_availableReaction;
        boolean[] zArr;
        ImageReceiver imageReceiver;
        TLRPC.TL_availableReaction tL_availableReaction2;
        qm qmVar;
        TL_stories.StoryItem storyItem;
        TLRPC.MessageMedia messageMedia;
        TLRPC.Document document;
        TLRPC.Document document2;
        JSONObject optJSONObject;
        String optString;
        TLRPC.Message message;
        j99 j99Var;
        String str;
        int i;
        String str2;
        z89 z89Var;
        int i2;
        int i3;
        byte b = 4;
        vv1 vv1Var = null;
        byte b2 = 0;
        int i4 = 0;
        switch (this.a) {
            case 0:
                p pVar = (p) this.b;
                TLRPC.TL_payments_validatedRequestedInfo tL_payments_validatedRequestedInfo = (TLRPC.TL_payments_validatedRequestedInfo) this.c;
                g28 g28Var = (g28) this.d;
                pVar.getClass();
                pVar.F0 = tL_payments_validatedRequestedInfo;
                g28Var.run();
                pVar.K0(false);
                pVar.O0(true, false);
                break;
            case 1:
                ((p) this.b).n0((TL_account.Password) this.c, (byte[]) this.d);
                break;
            case 2:
                ((p) this.b).v0((TLRPC.TL_error) this.c, (TLRPC.TL_payments_sendPaymentForm) this.d);
                break;
            case 3:
                je8 je8Var = (je8) this.b;
                xd9 xd9Var = (xd9) this.c;
                View view = (View) this.d;
                ef8 ef8Var = je8Var.a;
                ef8Var.V2 = true;
                df8 df8Var = ef8Var.p1;
                ImageReceiver imageReceiver2 = ef8Var.M2;
                boolean[] zArr2 = {false};
                fgb fgbVar = ef8Var.f0;
                fgbVar.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setListener(new pl(fgbVar, (byte) 2)).setDuration(150L).start();
                int M = bm.M(8.0f);
                fgb fgbVar2 = new fgb(ef8Var.getContext(), ef8Var.Y0);
                ef8Var.f0 = fgbVar2;
                fgbVar2.setPadding(M, M, M, M);
                ef8Var.e0.addView(ef8Var.f0, h3f.e(40, 40, 3));
                qm qmVar2 = ef8Var.P2;
                if (qmVar2 != null) {
                    qmVar2.o(ef8Var);
                    ef8Var.P2 = null;
                }
                sm smVar = ef8Var.N2;
                if (smVar != null) {
                    smVar.d(ef8Var);
                    ef8Var.N2 = null;
                }
                ef8Var.Q2 = false;
                if (xd9Var.g != 0) {
                    ef8Var.Q2 = true;
                    qm qmVar3 = new qm(2, ef8Var.d2, xd9Var.g);
                    ef8Var.P2 = qmVar3;
                    qmVar3.b(ef8Var);
                } else if (xd9Var.f != null && (tL_availableReaction = (TLRPC.TL_availableReaction) py6.d0(ef8Var.d2).r.get(xd9Var.f)) != null) {
                    ef8Var.O2.Y(null, null, st5.b(tL_availableReaction.select_animation), "60_60", null, null, null, 0L, null, null, 0);
                    TLRPC.Document document3 = tL_availableReaction.around_animation;
                    String a = td9.a();
                    st5 b3 = st5.b(document3);
                    zArr = zArr2;
                    imageReceiver2.d0(b3, a, null, null, null, 0);
                    if (imageReceiver2.y() != null) {
                        imageReceiver2.y().J(0, false, true);
                    }
                    ef8Var.f0.setReaction(xd9Var);
                    if (ef8Var.e1) {
                        TL_stories.StoryItem storyItem2 = df8Var.a;
                        if (storyItem2.sent_reaction == null) {
                            if (storyItem2.views == null) {
                                storyItem2.views = new TL_stories.TL_storyViews();
                            }
                            TL_stories.StoryItem storyItem3 = df8Var.a;
                            TL_stories.StoryViews storyViews = storyItem3.views;
                            storyViews.reactions_count++;
                            ae9.b(null, storyItem3.sent_reaction, storyViews);
                            ef8Var.c1(true);
                        }
                    }
                    if (xd9Var.g != 0 && (qmVar = ef8Var.f0.f) != null) {
                        sm a2 = sm.a(qmVar, false, true);
                        ef8Var.N2 = a2;
                        a2.f(ef8Var);
                    }
                    ef8Var.t1.i0(ef8Var.c1, df8Var.a, xd9Var);
                    int[] iArr = new int[2];
                    view.getLocationInWindow(iArr);
                    int[] iArr2 = new int[2];
                    ef8Var.getLocationInWindow(iArr2);
                    ef8Var.X2 = iArr[0] - iArr2[0];
                    ef8Var.Y2 = iArr[1] - iArr2[1];
                    ef8Var.Z2 = view.getMeasuredHeight();
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ef8Var.W2 = 0.0f;
                    ef8Var.invalidate();
                    fgb fgbVar3 = ef8Var.f0;
                    fgbVar3.setAllowDrawReaction(false);
                    imageReceiver = fgbVar3.e;
                    if (xd9Var.g == 0 && (tL_availableReaction2 = (TLRPC.TL_availableReaction) py6.d0(dlc.t0).r.get(xd9Var.f)) != null) {
                        imageReceiver.d0(st5.b(tL_availableReaction2.center_icon), "40_40_nolimit", null, "tgs", tL_availableReaction2, 1);
                        imageReceiver.M(0);
                    }
                    ofFloat.addUpdateListener(new hl(je8Var, ofFloat, zArr, (byte) 4));
                    ofFloat.addListener(new k8(je8Var, zArr, fgbVar3, (byte) 10));
                    ofFloat.setDuration(220L);
                    ofFloat.start();
                    ef8Var.Q0(false);
                    break;
                }
                zArr = zArr2;
                ef8Var.f0.setReaction(xd9Var);
                if (ef8Var.e1) {
                }
                if (xd9Var.g != 0) {
                    sm a22 = sm.a(qmVar, false, true);
                    ef8Var.N2 = a22;
                    a22.f(ef8Var);
                }
                ef8Var.t1.i0(ef8Var.c1, df8Var.a, xd9Var);
                int[] iArr3 = new int[2];
                view.getLocationInWindow(iArr3);
                int[] iArr22 = new int[2];
                ef8Var.getLocationInWindow(iArr22);
                ef8Var.X2 = iArr3[0] - iArr22[0];
                ef8Var.Y2 = iArr3[1] - iArr22[1];
                ef8Var.Z2 = view.getMeasuredHeight();
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                ef8Var.W2 = 0.0f;
                ef8Var.invalidate();
                fgb fgbVar32 = ef8Var.f0;
                fgbVar32.setAllowDrawReaction(false);
                imageReceiver = fgbVar32.e;
                if (xd9Var.g == 0) {
                    imageReceiver.d0(st5.b(tL_availableReaction2.center_icon), "40_40_nolimit", null, "tgs", tL_availableReaction2, 1);
                    imageReceiver.M(0);
                }
                ofFloat2.addUpdateListener(new hl(je8Var, ofFloat2, zArr, (byte) 4));
                ofFloat2.addListener(new k8(je8Var, zArr, fgbVar32, (byte) 10));
                ofFloat2.setDuration(220L);
                ofFloat2.start();
                ef8Var.Q0(false);
                break;
            case 4:
                ofb ofbVar = (ofb) this.b;
                TL_stories.StoryItem storyItem4 = (TL_stories.StoryItem) this.c;
                xmc xmcVar = (xmc) this.d;
                while (b2 < ofbVar.i.size()) {
                    ab7 ab7Var = (ab7) ofbVar.i.get(b2);
                    if (ab7Var != null && (storyItem = ab7Var.l) != null && (messageMedia = storyItem.media) != null && (document = storyItem4.media.document) != null && (document2 = messageMedia.document) != null && document2.id == document.id) {
                        xmcVar.a(document2);
                        break;
                    } else {
                        b2++;
                    }
                }
                xmcVar.a(null);
                break;
            case 5:
                ze8 ze8Var = (ze8) this.b;
                s83 s83Var = (s83) this.c;
                TL_stories.StoryItem storyItem5 = (TL_stories.StoryItem) this.d;
                ef8 ef8Var2 = ze8Var.x;
                dk.P(ef8Var2.getContext(), null, s83Var, new ed8(ze8Var, storyItem5, s83Var, r9 ? (byte) 1 : (byte) 0));
                ze8 ze8Var2 = ef8Var2.U0;
                if (ze8Var2 != null) {
                    ze8Var2.a();
                    break;
                }
                break;
            case 6:
                mf8 mf8Var = (mf8) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                TLObject tLObject = (TLObject) this.d;
                if (tL_error == null) {
                    mf8Var.n1 = (TLRPC.TL_chatInviteExported) tLObject;
                    TLRPC.ChatFull N0 = lj7.s1(mf8Var.a).N0(mf8Var.l1);
                    if (N0 != null) {
                        N0.exported_invite = mf8Var.n1;
                    }
                    mf8Var.k1.setLink(mf8Var.n1.link);
                }
                mf8Var.m1 = false;
                break;
            case 7:
                PhotoViewer photoViewer = (PhotoViewer) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                oi8 oi8Var = (oi8) this.d;
                Drawable[] drawableArr = PhotoViewer.f9;
                photoViewer.B4.f0(bitmap);
                photoViewer.s5.setUndoCutState(true);
                photoViewer.k2(true, true);
                bm.r(oi8Var);
                bm.g3(oi8Var, 800L);
                break;
            case 8:
                PhotoViewer photoViewer2 = (PhotoViewer) this.b;
                vt5 vt5Var = (vt5) this.c;
                String str3 = (String) this.d;
                Drawable[] drawableArr2 = PhotoViewer.f9;
                vt5Var.a();
                if (str3.equals(photoViewer2.B4.R)) {
                    photoViewer2.v4 = (byte) 2;
                    photoViewer2.w4 = str3;
                    break;
                }
                break;
            case 9:
                PhotoViewer photoViewer3 = (PhotoViewer) this.b;
                boolean[] zArr3 = (boolean[]) this.c;
                ij8 ij8Var = (ij8) this.d;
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
                    ij8Var.run();
                    break;
                }
                break;
            case 10:
                il8 il8Var = (il8) this.b;
                il8 il8Var2 = (il8) this.c;
                int[] iArr4 = (int[]) this.d;
                PhotoViewer photoViewer4 = il8Var.d;
                if (photoViewer4.E != null && il8Var2 == photoViewer4.E8) {
                    photoViewer4.E8 = null;
                    photoViewer4.x8 = iArr4[5];
                    photoViewer4.p8 = iArr4[4];
                    photoViewer4.q8 = iArr4[7];
                    float f = photoViewer4.n8 / 8;
                    PhotoViewer photoViewer5 = il8Var.d;
                    photoViewer4.y8 = (long) ((f * photoViewer5.p8) / 1000.0f);
                    boolean z = photoViewer5.r8;
                    PhotoViewer photoViewer6 = il8Var.d;
                    if (z) {
                        photoViewer6.i8 = iArr4[8];
                        photoViewer6.S2();
                        if (il8Var.d.f8 > il8Var.d.g8 - 1) {
                            PhotoViewer photoViewer7 = il8Var.d;
                            photoViewer7.f8 = photoViewer7.g8 - 1;
                        }
                        PhotoViewer photoViewer8 = il8Var.d;
                        if (!photoViewer8.I4) {
                            qoc qocVar = photoViewer8.k1;
                            r9 = photoViewer8.g8 > 1;
                            PhotoViewer photoViewer9 = il8Var.d;
                            qocVar.a(Math.min(photoViewer9.l8, il8Var.d.m8), r9, photoViewer9.r);
                        }
                        if (o21.a) {
                            StringBuilder sb = new StringBuilder("compressionsCount = ");
                            sb.append(il8Var.d.g8);
                            sb.append(" w = ");
                            sb.append(il8Var.d.j8);
                            sb.append(" h = ");
                            sb.append(il8Var.d.k8);
                            sb.append(" r = ");
                            o40.q(il8Var.d.i8, sb);
                        }
                        il8Var.d.V7.invalidate();
                    } else {
                        if (!photoViewer6.I4) {
                            photoViewer6.k1.a(Math.min(photoViewer6.l8, il8Var.d.m8), false, photoViewer6.r);
                        }
                        il8Var.d.g8 = 0;
                    }
                    il8Var.d.P2();
                    il8Var.d.J2();
                    break;
                }
                break;
            case 11:
                pv pvVar = (pv) this.b;
                String str4 = (String) this.c;
                WebResourceRequest webResourceRequest = (WebResourceRequest) this.d;
                fl8 fl8Var = (fl8) pvVar.b;
                try {
                    HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str4).openConnection();
                    httpURLConnection.setRequestMethod("POST");
                    for (Map.Entry<String, String> entry : webResourceRequest.getRequestHeaders().entrySet()) {
                        httpURLConnection.addRequestProperty(entry.getKey(), entry.getValue());
                    }
                    httpURLConnection.setDoOutput(true);
                    OutputStream outputStream = httpURLConnection.getOutputStream();
                    outputStream.write(new JSONObject().put("context", new JSONObject().put("client", new JSONObject().put("userAgent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/105.0.0.0 Safari/537.36,gzip(gfe)").put("clientName", "WEB").put("clientVersion", webResourceRequest.getRequestHeaders().get("X-Youtube-Client-Version")).put("osName", "Windows").put("osVersion", "10.0").put("originalUrl", "https://www.youtube.com/watch?v=" + fl8Var.x).put("platform", "DESKTOP"))).put("videoId", fl8Var.x).toString().getBytes("UTF-8"));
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
                                if (fl8Var.I == 0) {
                                    fl8Var.s = optString;
                                    break;
                                } else {
                                    fl8Var.g(optString);
                                    break;
                                }
                            }
                        } else {
                            byteArrayOutputStream.write(bArr, 0, read);
                        }
                    }
                } catch (Exception e) {
                    bg4.g(e, true);
                    return;
                }
                break;
            case 12:
                dr8 dr8Var = (dr8) this.b;
                gw1 gw1Var = (gw1) this.c;
                TLRPC.PollAnswer pollAnswer = (TLRPC.PollAnswer) this.d;
                ab7 ab7Var2 = dr8Var.I;
                byte[] bArr2 = pollAnswer.option;
                if (ab7Var2 != null && (message = ab7Var2.k) != null && (message.media instanceof TLRPC.TL_messageMediaPoll)) {
                    ab7.B0(message);
                    vv1Var = new vv1();
                    vv1Var.a = ab7Var2;
                    vv1Var.b = -1;
                    vv1Var.c = -1;
                    vv1Var.h = true;
                    vv1Var.e = bArr2;
                    vv1Var.f();
                }
                gw1Var.dc(ab7Var2, vv1Var);
                dr8Var.b(false);
                break;
            case 13:
                pr8 pr8Var = (pr8) this.b;
                or8 or8Var = (or8) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                if (pr8Var.isShowing()) {
                    pr8Var.q1.remove(or8Var);
                    if (tLObject2 != null) {
                        TLRPC.TL_messages_votesList tL_messages_votesList = (TLRPC.TL_messages_votesList) tLObject2;
                        lj7.s1(pr8Var.a).k4(tL_messages_votesList.users, false);
                        or8Var.b.addAll(tL_messages_votesList.votes);
                        or8Var.c = tL_messages_votesList.next_offset;
                        pr8Var.y0(null);
                        pr8Var.i1.X(true);
                        break;
                    }
                }
                break;
            case 14:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                premiumPreviewFragment.getClass();
                if (tL_error2 != null) {
                    m41.e0(tL_error2);
                    break;
                } else if (!(tLObject3 instanceof TLRPC.TL_boolTrue)) {
                    j4c.x(null, 2131743437, m41.b0(premiumPreviewFragment), null);
                    break;
                }
                break;
            case 15:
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
                        if (bf2.T(profileActivity.F2)) {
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
                            tL_chatParticipant.inviter_id = dlc.h(profileActivity.getAccountInstance().a).n;
                            profileActivity.v2.participants.participants.add(tL_chatParticipant);
                        }
                        profileActivity.v2.participants_count++;
                        profileActivity.getMessagesController().j4(user, false, false);
                    }
                }
                profileActivity.k4(true, false);
                break;
            case 16:
                ProfileActivity profileActivity2 = (ProfileActivity) this.b;
                String str5 = (String) this.c;
                String str6 = (String) this.d;
                RectF rectF2 = ProfileActivity.s7;
                if (bm.g(str5)) {
                    m41.b0(profileActivity2).i(str6).j();
                    break;
                }
                break;
            case 17:
                ProfileActivity profileActivity3 = (ProfileActivity) this.b;
                yr1 yr1Var = (yr1) this.c;
                gw1 gw1Var2 = (gw1) this.d;
                RectF rectF3 = ProfileActivity.s7;
                w92 w92Var = yr1Var.e;
                ViewGroup viewGroup = (ViewGroup) gw1Var2.fragmentView;
                RectF rectF4 = gtc.h;
                gtc.c(w92Var, viewGroup, rectF4);
                profileActivity3.C6 = rectF4.left;
                profileActivity3.d2();
                break;
            case 18:
                m41.D((ih1) this.b, (TLRPC.User) this.c, ((TLRPC.Chat) this.d).title).j();
                break;
            case 19:
                lpa lpaVar = (lpa) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                e eVar = (e) this.d;
                lpaVar.J = -1;
                if (tL_error3 != null) {
                    m41.b0(eVar).g0(tL_error3, false);
                    break;
                }
                break;
            case 20:
                f39 f39Var = (f39) this.b;
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) this.c;
                j35 j35Var = (j35) this.d;
                if (!f39Var.d && savedStarGift.pinned_to_top && !savedStarGift.unsaved) {
                    j35Var.d(false, true);
                    f39Var.e.r(savedStarGift, false, false);
                }
                savedStarGift.unsaved = !savedStarGift.unsaved;
                j35Var.i(savedStarGift, true, f39Var.d);
                f39Var.a.e.n(savedStarGift, savedStarGift.unsaved);
                TL_stars.saveStarGift savestargift = new TL_stars.saveStarGift();
                savestargift.stargift = f39Var.e.h(savedStarGift);
                savestargift.unsave = savedStarGift.unsaved;
                ConnectionsManager.getInstance(f39Var.b).sendRequest(savestargift, null);
                break;
            case 21:
                f39 f39Var2 = (f39) this.b;
                TL_stars.SavedStarGift savedStarGift2 = (TL_stars.SavedStarGift) this.c;
                s06 s06Var = (s06) this.d;
                lpa lpaVar2 = f39Var2.a;
                lpaVar2.e.k(f39Var2.e.d, savedStarGift2);
                s06Var.v();
                lpaVar2.r();
                TL_stars.TL_starGiftCollection c = lpaVar2.e.c(f39Var2.e.d);
                if (c != null) {
                    m41.b0(lpaVar2.a).R(savedStarGift2.gift.getDocument(), bm.V2(hi6.a0(null, null, 2131749985, s4b.p1(savedStarGift2.gift), c.title))).j();
                    break;
                }
                break;
            case 22:
                x49 x49Var = (x49) this.b;
                x49Var.V = new r49((e) this.c, (TL_wallet.card) this.d, b2);
                x49Var.dismiss();
                break;
            case 23:
                v89 v89Var = (v89) this.b;
                t79 t79Var = (t79) this.c;
                ArrayList<TLRPC.TL_shareThemeBackdropOption> arrayList2 = (ArrayList) this.d;
                TLRPC.TL_shareThemeBackdrops tL_shareThemeBackdrops = t79Var.b;
                ArrayList<TLRPC.TL_shareThemeBackdropOption> arrayList3 = tL_shareThemeBackdrops != null ? tL_shareThemeBackdrops.backdrops : null;
                if (arrayList3 != null && arrayList3 != arrayList2 && (j99Var = v89Var.d) != null && !v89Var.isFinished) {
                    h99 h99Var = j99Var.n;
                    if (h99Var != null && h99Var.a == 0 && (i3 = h99Var.f) >= 0) {
                        String[] strArr = we0.a;
                        if (i3 < strArr.length) {
                            str = strArr[i3];
                            i = j99Var.N7;
                            if (i >= 0) {
                                String[] strArr2 = we0.a;
                                if (i < strArr2.length) {
                                    str2 = strArr2[i];
                                    if (we0.a(arrayList3)) {
                                        if (str2 != null) {
                                            i2 = 0;
                                            while (true) {
                                                String[] strArr3 = we0.a;
                                                if (i2 < strArr3.length) {
                                                    if (!str2.equals(strArr3[i2])) {
                                                        i2++;
                                                    }
                                                }
                                            }
                                        }
                                        i2 = j99.G9;
                                        j99Var.N7 = i2;
                                        if (str != null) {
                                            if (j99Var.r != null) {
                                                j99Var.r = null;
                                                j99Var.s = 1.0f;
                                            }
                                            while (true) {
                                                String[] strArr4 = we0.a;
                                                if (i4 >= strArr4.length) {
                                                    i4 = j99.G9;
                                                } else if (!str.equals(strArr4[i4])) {
                                                    i4++;
                                                }
                                            }
                                            j99Var.n = j99.t(i4);
                                            zz8 zz8Var = j99Var.c;
                                            if (zz8Var != null) {
                                                ((v89) zz8Var.b).a0();
                                            }
                                        }
                                        j99Var.invalidate();
                                    }
                                    z89Var = v89Var.e;
                                    if (z89Var != null && !z89Var.F) {
                                        if (z89Var.E) {
                                            z89Var.j();
                                            break;
                                        } else if (!z89Var.y) {
                                            TLRPC.ShareTheme shareTheme = z89Var.I;
                                            if ((shareTheme instanceof TLRPC.TL_shareThemeEmojiBackdrop) && (((TLRPC.TL_shareThemeEmojiBackdrop) shareTheme).flags & 1) != 0) {
                                                z89Var.a(shareTheme);
                                                break;
                                            }
                                        }
                                    }
                                }
                            }
                            str2 = null;
                            if (we0.a(arrayList3)) {
                            }
                            z89Var = v89Var.e;
                            if (z89Var != null) {
                            }
                        }
                    }
                    str = null;
                    i = j99Var.N7;
                    if (i >= 0) {
                    }
                    str2 = null;
                    if (we0.a(arrayList3)) {
                    }
                    z89Var = v89Var.e;
                    if (z89Var != null) {
                    }
                }
                break;
            case 24:
                j99 j99Var2 = (j99) this.b;
                g99 g99Var = (g99) this.c;
                Bitmap bitmap2 = (Bitmap) this.d;
                if (!g99Var.G && bitmap2 != null) {
                    g99Var.D = bitmap2;
                    j99Var2.invalidate();
                    break;
                }
                break;
            case 25:
                p96 p96Var = (p96) this.b;
                cj9 cj9Var = (cj9) this.c;
                String str7 = (String) this.d;
                if (p96Var != null) {
                    try {
                        if (((z96) p96Var).b.compareTo(o96.c) >= 0) {
                            cj9Var.a();
                            break;
                        }
                    } catch (d51 e2) {
                        Log.e("CarApp.Dispatch", "Serialization failure in ".concat(str7), e2);
                        return;
                    }
                }
                Log.w("CarApp.Dispatch", "Lifecycle is not at least created when dispatching " + cj9Var);
            case 26:
                IOnDoneCallback iOnDoneCallback = (IOnDoneCallback) this.b;
                String str8 = (String) this.c;
                try {
                    androidx.car.app.utils.e.d(str8.concat(" onSuccess"), new ed8(iOnDoneCallback, ((cj9) this.d).a(), str8, b));
                    break;
                } catch (d51 e3) {
                    androidx.car.app.utils.e.f(iOnDoneCallback, str8, e3);
                    return;
                } catch (RuntimeException e4) {
                    androidx.car.app.utils.e.f(iOnDoneCallback, str8, e4);
                    prb.c(e4);
                    return;
                }
            case 27:
                hm9 hm9Var = (hm9) this.b;
                HashMap hashMap = (HashMap) this.c;
                y05 y05Var = (y05) this.d;
                hm9Var.getClass();
                ArrayList arrayList4 = new ArrayList();
                xl9 xl9Var = hm9Var.d;
                ArrayList arrayList5 = xl9Var.g;
                int size2 = arrayList5.size();
                int i6 = 0;
                while (i6 < size2) {
                    Object obj = arrayList5.get(i6);
                    i6++;
                    TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj;
                    TLRPC.Document document4 = stargiftattributemodel.document;
                    if (document4 != null) {
                        u05 u05Var = new u05();
                        long j = document4.id;
                        u05Var.a = j;
                        u05Var.b = stargiftattributemodel.name;
                        u05Var.d = document4;
                        Integer num = (Integer) xl9Var.n.get(Long.valueOf(j));
                        u05Var.c = num == null ? -1 : num.intValue();
                        Integer[] numArr = new Integer[1];
                        u05Var.f = s4b.v1(stargiftattributemodel.rarity, numArr);
                        u05Var.g = numArr[0];
                        Double d = (Double) hashMap.get(Long.valueOf(stargiftattributemodel.document.id));
                        u05Var.h = d != null ? d.doubleValue() : -1.0d;
                        arrayList4.add(u05Var);
                    }
                }
                y05Var.D0(arrayList4);
                break;
            case 28:
                hm9 hm9Var2 = (hm9) this.b;
                s06 s06Var2 = (s06) this.c;
                c8[] c8VarArr = (c8[]) this.d;
                xl9 xl9Var2 = hm9Var2.d;
                s06Var2.G0 = true;
                yi2 yi2Var = hm9Var2.s;
                if (yi2Var != null) {
                    yi2Var.a(xl9Var2.o(), true);
                }
                c8 c8Var = c8VarArr[1];
                if (c8Var != null) {
                    c8Var.setChecked(xl9Var2.s);
                }
                c8 c8Var2 = c8VarArr[2];
                if (c8Var2 != null) {
                    c8Var2.setChecked(xl9Var2.t);
                }
                c8 c8Var3 = c8VarArr[3];
                if (c8Var3 != null) {
                    c8Var3.setChecked(xl9Var2.u);
                    break;
                }
                break;
            default:
                gk5 gk5Var = (gk5) this.b;
                float[] fArr = (float[]) this.c;
                mn9 mn9Var = (mn9) this.d;
                dg9 dg9Var = gk5Var.j1;
                float d2 = d37.d((dg9Var.computeVerticalScrollRange() - dg9Var.computeVerticalScrollExtent()) - dg9Var.computeVerticalScrollOffset(), bm.M(24.0f), 1.0f, 0.0f);
                if (fArr[0] != d2) {
                    fArr[0] = d2;
                    mn9Var.invalidate();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ ua8(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
