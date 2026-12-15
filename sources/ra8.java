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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ra8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ra8(jf8 jf8Var, TLRPC.TL_error tL_error, TLObject tLObject, boolean z) {
        this.a = (byte) 6;
        this.b = jf8Var;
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
        g99 g99Var;
        String str;
        int i;
        String str2;
        w89 w89Var;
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
                p48 p48Var = (p48) this.d;
                pVar.getClass();
                pVar.F0 = tL_payments_validatedRequestedInfo;
                p48Var.run();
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
                ge8 ge8Var = (ge8) this.b;
                ud9 ud9Var = (ud9) this.c;
                View view = (View) this.d;
                bf8 bf8Var = ge8Var.a;
                bf8Var.V2 = true;
                af8 af8Var = bf8Var.p1;
                ImageReceiver imageReceiver2 = bf8Var.M2;
                boolean[] zArr2 = {false};
                cgb cgbVar = bf8Var.f0;
                cgbVar.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setListener(new pl(cgbVar, (byte) 2)).setDuration(150L).start();
                int M = bm.M(8.0f);
                cgb cgbVar2 = new cgb(bf8Var.getContext(), bf8Var.Y0);
                bf8Var.f0 = cgbVar2;
                cgbVar2.setPadding(M, M, M, M);
                bf8Var.e0.addView(bf8Var.f0, x2f.e(40, 40, 3));
                qm qmVar2 = bf8Var.P2;
                if (qmVar2 != null) {
                    qmVar2.o(bf8Var);
                    bf8Var.P2 = null;
                }
                sm smVar = bf8Var.N2;
                if (smVar != null) {
                    smVar.d(bf8Var);
                    bf8Var.N2 = null;
                }
                bf8Var.Q2 = false;
                if (ud9Var.g != 0) {
                    bf8Var.Q2 = true;
                    qm qmVar3 = new qm(2, bf8Var.d2, ud9Var.g);
                    bf8Var.P2 = qmVar3;
                    qmVar3.b(bf8Var);
                } else if (ud9Var.f != null && (tL_availableReaction = (TLRPC.TL_availableReaction) my6.d0(bf8Var.d2).r.get(ud9Var.f)) != null) {
                    bf8Var.O2.Y(null, null, qt5.b(tL_availableReaction.select_animation), "60_60", null, null, null, 0L, null, null, 0);
                    TLRPC.Document document3 = tL_availableReaction.around_animation;
                    String a = qd9.a();
                    qt5 b3 = qt5.b(document3);
                    zArr = zArr2;
                    imageReceiver2.d0(b3, a, null, null, null, 0);
                    if (imageReceiver2.y() != null) {
                        imageReceiver2.y().J(0, false, true);
                    }
                    bf8Var.f0.setReaction(ud9Var);
                    if (bf8Var.e1) {
                        TL_stories.StoryItem storyItem2 = af8Var.a;
                        if (storyItem2.sent_reaction == null) {
                            if (storyItem2.views == null) {
                                storyItem2.views = new TL_stories.TL_storyViews();
                            }
                            TL_stories.StoryItem storyItem3 = af8Var.a;
                            TL_stories.StoryViews storyViews = storyItem3.views;
                            storyViews.reactions_count++;
                            xd9.b(null, storyItem3.sent_reaction, storyViews);
                            bf8Var.c1(true);
                        }
                    }
                    if (ud9Var.g != 0 && (qmVar = bf8Var.f0.f) != null) {
                        sm a2 = sm.a(qmVar, false, true);
                        bf8Var.N2 = a2;
                        a2.f(bf8Var);
                    }
                    bf8Var.t1.i0(bf8Var.c1, af8Var.a, ud9Var);
                    int[] iArr = new int[2];
                    view.getLocationInWindow(iArr);
                    int[] iArr2 = new int[2];
                    bf8Var.getLocationInWindow(iArr2);
                    bf8Var.X2 = iArr[0] - iArr2[0];
                    bf8Var.Y2 = iArr[1] - iArr2[1];
                    bf8Var.Z2 = view.getMeasuredHeight();
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    bf8Var.W2 = 0.0f;
                    bf8Var.invalidate();
                    cgb cgbVar3 = bf8Var.f0;
                    cgbVar3.setAllowDrawReaction(false);
                    imageReceiver = cgbVar3.e;
                    if (ud9Var.g == 0 && (tL_availableReaction2 = (TLRPC.TL_availableReaction) my6.d0(wkc.t0).r.get(ud9Var.f)) != null) {
                        imageReceiver.d0(qt5.b(tL_availableReaction2.center_icon), "40_40_nolimit", null, "tgs", tL_availableReaction2, 1);
                        imageReceiver.M(0);
                    }
                    ofFloat.addUpdateListener(new hl(ge8Var, ofFloat, zArr, (byte) 4));
                    ofFloat.addListener(new k8(ge8Var, zArr, cgbVar3, (byte) 10));
                    ofFloat.setDuration(220L);
                    ofFloat.start();
                    bf8Var.Q0(false);
                    break;
                }
                zArr = zArr2;
                bf8Var.f0.setReaction(ud9Var);
                if (bf8Var.e1) {
                }
                if (ud9Var.g != 0) {
                    sm a22 = sm.a(qmVar, false, true);
                    bf8Var.N2 = a22;
                    a22.f(bf8Var);
                }
                bf8Var.t1.i0(bf8Var.c1, af8Var.a, ud9Var);
                int[] iArr3 = new int[2];
                view.getLocationInWindow(iArr3);
                int[] iArr22 = new int[2];
                bf8Var.getLocationInWindow(iArr22);
                bf8Var.X2 = iArr3[0] - iArr22[0];
                bf8Var.Y2 = iArr3[1] - iArr22[1];
                bf8Var.Z2 = view.getMeasuredHeight();
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                bf8Var.W2 = 0.0f;
                bf8Var.invalidate();
                cgb cgbVar32 = bf8Var.f0;
                cgbVar32.setAllowDrawReaction(false);
                imageReceiver = cgbVar32.e;
                if (ud9Var.g == 0) {
                    imageReceiver.d0(qt5.b(tL_availableReaction2.center_icon), "40_40_nolimit", null, "tgs", tL_availableReaction2, 1);
                    imageReceiver.M(0);
                }
                ofFloat2.addUpdateListener(new hl(ge8Var, ofFloat2, zArr, (byte) 4));
                ofFloat2.addListener(new k8(ge8Var, zArr, cgbVar32, (byte) 10));
                ofFloat2.setDuration(220L);
                ofFloat2.start();
                bf8Var.Q0(false);
                break;
            case 4:
                lfb lfbVar = (lfb) this.b;
                TL_stories.StoryItem storyItem4 = (TL_stories.StoryItem) this.c;
                qmc qmcVar = (qmc) this.d;
                while (b2 < lfbVar.i.size()) {
                    xa7 xa7Var = (xa7) lfbVar.i.get(b2);
                    if (xa7Var != null && (storyItem = xa7Var.l) != null && (messageMedia = storyItem.media) != null && (document = storyItem4.media.document) != null && (document2 = messageMedia.document) != null && document2.id == document.id) {
                        qmcVar.a(document2);
                        break;
                    } else {
                        b2++;
                    }
                }
                qmcVar.a(null);
                break;
            case 5:
                we8 we8Var = (we8) this.b;
                s83 s83Var = (s83) this.c;
                TL_stories.StoryItem storyItem5 = (TL_stories.StoryItem) this.d;
                bf8 bf8Var2 = we8Var.x;
                dk.P(bf8Var2.getContext(), null, s83Var, new bd8(we8Var, storyItem5, s83Var, r9 ? (byte) 1 : (byte) 0));
                we8 we8Var2 = bf8Var2.U0;
                if (we8Var2 != null) {
                    we8Var2.a();
                    break;
                }
                break;
            case 6:
                jf8 jf8Var = (jf8) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                TLObject tLObject = (TLObject) this.d;
                if (tL_error == null) {
                    jf8Var.n1 = (TLRPC.TL_chatInviteExported) tLObject;
                    TLRPC.ChatFull N0 = ij7.s1(jf8Var.a).N0(jf8Var.l1);
                    if (N0 != null) {
                        N0.exported_invite = jf8Var.n1;
                    }
                    jf8Var.k1.setLink(jf8Var.n1.link);
                }
                jf8Var.m1 = false;
                break;
            case 7:
                PhotoViewer photoViewer = (PhotoViewer) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                li8 li8Var = (li8) this.d;
                Drawable[] drawableArr = PhotoViewer.f9;
                photoViewer.B4.f0(bitmap);
                photoViewer.s5.setUndoCutState(true);
                photoViewer.k2(true, true);
                bm.r(li8Var);
                bm.g3(li8Var, 800L);
                break;
            case 8:
                PhotoViewer photoViewer2 = (PhotoViewer) this.b;
                tt5 tt5Var = (tt5) this.c;
                String str3 = (String) this.d;
                Drawable[] drawableArr2 = PhotoViewer.f9;
                tt5Var.a();
                if (str3.equals(photoViewer2.B4.R)) {
                    photoViewer2.v4 = (byte) 2;
                    photoViewer2.w4 = str3;
                    break;
                }
                break;
            case 9:
                PhotoViewer photoViewer3 = (PhotoViewer) this.b;
                boolean[] zArr3 = (boolean[]) this.c;
                fj8 fj8Var = (fj8) this.d;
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
                    fj8Var.run();
                    break;
                }
                break;
            case 10:
                fl8 fl8Var = (fl8) this.b;
                fl8 fl8Var2 = (fl8) this.c;
                int[] iArr4 = (int[]) this.d;
                PhotoViewer photoViewer4 = fl8Var.d;
                if (photoViewer4.E != null && fl8Var2 == photoViewer4.E8) {
                    photoViewer4.E8 = null;
                    photoViewer4.x8 = iArr4[5];
                    photoViewer4.p8 = iArr4[4];
                    photoViewer4.q8 = iArr4[7];
                    float f = photoViewer4.n8 / 8;
                    PhotoViewer photoViewer5 = fl8Var.d;
                    photoViewer4.y8 = (long) ((f * photoViewer5.p8) / 1000.0f);
                    boolean z = photoViewer5.r8;
                    PhotoViewer photoViewer6 = fl8Var.d;
                    if (z) {
                        photoViewer6.i8 = iArr4[8];
                        photoViewer6.S2();
                        if (fl8Var.d.f8 > fl8Var.d.g8 - 1) {
                            PhotoViewer photoViewer7 = fl8Var.d;
                            photoViewer7.f8 = photoViewer7.g8 - 1;
                        }
                        PhotoViewer photoViewer8 = fl8Var.d;
                        if (!photoViewer8.I4) {
                            joc jocVar = photoViewer8.k1;
                            r9 = photoViewer8.g8 > 1;
                            PhotoViewer photoViewer9 = fl8Var.d;
                            jocVar.a(Math.min(photoViewer9.l8, fl8Var.d.m8), r9, photoViewer9.r);
                        }
                        if (o21.a) {
                            StringBuilder sb = new StringBuilder("compressionsCount = ");
                            sb.append(fl8Var.d.g8);
                            sb.append(" w = ");
                            sb.append(fl8Var.d.j8);
                            sb.append(" h = ");
                            sb.append(fl8Var.d.k8);
                            sb.append(" r = ");
                            o40.q(fl8Var.d.i8, sb);
                        }
                        fl8Var.d.V7.invalidate();
                    } else {
                        if (!photoViewer6.I4) {
                            photoViewer6.k1.a(Math.min(photoViewer6.l8, fl8Var.d.m8), false, photoViewer6.r);
                        }
                        fl8Var.d.g8 = 0;
                    }
                    fl8Var.d.P2();
                    fl8Var.d.J2();
                    break;
                }
                break;
            case 11:
                pv pvVar = (pv) this.b;
                String str4 = (String) this.c;
                WebResourceRequest webResourceRequest = (WebResourceRequest) this.d;
                cl8 cl8Var = (cl8) pvVar.b;
                try {
                    HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str4).openConnection();
                    httpURLConnection.setRequestMethod("POST");
                    for (Map.Entry<String, String> entry : webResourceRequest.getRequestHeaders().entrySet()) {
                        httpURLConnection.addRequestProperty(entry.getKey(), entry.getValue());
                    }
                    httpURLConnection.setDoOutput(true);
                    OutputStream outputStream = httpURLConnection.getOutputStream();
                    outputStream.write(new JSONObject().put("context", new JSONObject().put("client", new JSONObject().put("userAgent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/105.0.0.0 Safari/537.36,gzip(gfe)").put("clientName", "WEB").put("clientVersion", webResourceRequest.getRequestHeaders().get("X-Youtube-Client-Version")).put("osName", "Windows").put("osVersion", "10.0").put("originalUrl", "https://www.youtube.com/watch?v=" + cl8Var.x).put("platform", "DESKTOP"))).put("videoId", cl8Var.x).toString().getBytes("UTF-8"));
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
                                if (cl8Var.I == 0) {
                                    cl8Var.s = optString;
                                    break;
                                } else {
                                    cl8Var.g(optString);
                                    break;
                                }
                            }
                        } else {
                            byteArrayOutputStream.write(bArr, 0, read);
                        }
                    }
                } catch (Exception e) {
                    zf4.g(e, true);
                    return;
                }
                break;
            case 12:
                ar8 ar8Var = (ar8) this.b;
                gw1 gw1Var = (gw1) this.c;
                TLRPC.PollAnswer pollAnswer = (TLRPC.PollAnswer) this.d;
                xa7 xa7Var2 = ar8Var.I;
                byte[] bArr2 = pollAnswer.option;
                if (xa7Var2 != null && (message = xa7Var2.k) != null && (message.media instanceof TLRPC.TL_messageMediaPoll)) {
                    xa7.B0(message);
                    vv1Var = new vv1();
                    vv1Var.a = xa7Var2;
                    vv1Var.b = -1;
                    vv1Var.c = -1;
                    vv1Var.h = true;
                    vv1Var.e = bArr2;
                    vv1Var.f();
                }
                gw1Var.dc(xa7Var2, vv1Var);
                ar8Var.b(false);
                break;
            case 13:
                mr8 mr8Var = (mr8) this.b;
                lr8 lr8Var = (lr8) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                if (mr8Var.isShowing()) {
                    mr8Var.q1.remove(lr8Var);
                    if (tLObject2 != null) {
                        TLRPC.TL_messages_votesList tL_messages_votesList = (TLRPC.TL_messages_votesList) tLObject2;
                        ij7.s1(mr8Var.a).k4(tL_messages_votesList.users, false);
                        lr8Var.b.addAll(tL_messages_votesList.votes);
                        lr8Var.c = tL_messages_votesList.next_offset;
                        mr8Var.y0(null);
                        mr8Var.i1.X(true);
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
                    c4c.x(null, 2131743437, m41.b0(premiumPreviewFragment), null);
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
                            tL_chatParticipant.inviter_id = wkc.h(profileActivity.getAccountInstance().a).n;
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
                RectF rectF4 = ysc.h;
                ysc.c(w92Var, viewGroup, rectF4);
                profileActivity3.C6 = rectF4.left;
                profileActivity3.d2();
                break;
            case 18:
                m41.D((ih1) this.b, (TLRPC.User) this.c, ((TLRPC.Chat) this.d).title).j();
                break;
            case 19:
                ipa ipaVar = (ipa) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                e eVar = (e) this.d;
                ipaVar.J = -1;
                if (tL_error3 != null) {
                    m41.b0(eVar).g0(tL_error3, false);
                    break;
                }
                break;
            case 20:
                c39 c39Var = (c39) this.b;
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) this.c;
                h35 h35Var = (h35) this.d;
                if (!c39Var.d && savedStarGift.pinned_to_top && !savedStarGift.unsaved) {
                    h35Var.d(false, true);
                    c39Var.e.r(savedStarGift, false, false);
                }
                savedStarGift.unsaved = !savedStarGift.unsaved;
                h35Var.i(savedStarGift, true, c39Var.d);
                c39Var.a.e.n(savedStarGift, savedStarGift.unsaved);
                TL_stars.saveStarGift savestargift = new TL_stars.saveStarGift();
                savestargift.stargift = c39Var.e.h(savedStarGift);
                savestargift.unsave = savedStarGift.unsaved;
                ConnectionsManager.getInstance(c39Var.b).sendRequest(savestargift, null);
                break;
            case 21:
                c39 c39Var2 = (c39) this.b;
                TL_stars.SavedStarGift savedStarGift2 = (TL_stars.SavedStarGift) this.c;
                q06 q06Var = (q06) this.d;
                ipa ipaVar2 = c39Var2.a;
                ipaVar2.e.k(c39Var2.e.d, savedStarGift2);
                q06Var.v();
                ipaVar2.r();
                TL_stars.TL_starGiftCollection c = ipaVar2.e.c(c39Var2.e.d);
                if (c != null) {
                    m41.b0(ipaVar2.a).R(savedStarGift2.gift.getDocument(), bm.V2(fi6.a0(null, null, 2131749985, p4b.p1(savedStarGift2.gift), c.title))).j();
                    break;
                }
                break;
            case 22:
                u49 u49Var = (u49) this.b;
                u49Var.V = new o49((e) this.c, (TL_wallet.card) this.d, b2);
                u49Var.dismiss();
                break;
            case 23:
                s89 s89Var = (s89) this.b;
                q79 q79Var = (q79) this.c;
                ArrayList<TLRPC.TL_shareThemeBackdropOption> arrayList2 = (ArrayList) this.d;
                TLRPC.TL_shareThemeBackdrops tL_shareThemeBackdrops = q79Var.b;
                ArrayList<TLRPC.TL_shareThemeBackdropOption> arrayList3 = tL_shareThemeBackdrops != null ? tL_shareThemeBackdrops.backdrops : null;
                if (arrayList3 != null && arrayList3 != arrayList2 && (g99Var = s89Var.d) != null && !s89Var.isFinished) {
                    e99 e99Var = g99Var.n;
                    if (e99Var != null && e99Var.a == 0 && (i3 = e99Var.f) >= 0) {
                        String[] strArr = we0.a;
                        if (i3 < strArr.length) {
                            str = strArr[i3];
                            i = g99Var.N7;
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
                                        i2 = g99.G9;
                                        g99Var.N7 = i2;
                                        if (str != null) {
                                            if (g99Var.r != null) {
                                                g99Var.r = null;
                                                g99Var.s = 1.0f;
                                            }
                                            while (true) {
                                                String[] strArr4 = we0.a;
                                                if (i4 >= strArr4.length) {
                                                    i4 = g99.G9;
                                                } else if (!str.equals(strArr4[i4])) {
                                                    i4++;
                                                }
                                            }
                                            g99Var.n = g99.t(i4);
                                            uz8 uz8Var = g99Var.c;
                                            if (uz8Var != null) {
                                                ((s89) uz8Var.b).a0();
                                            }
                                        }
                                        g99Var.invalidate();
                                    }
                                    w89Var = s89Var.e;
                                    if (w89Var != null && !w89Var.F) {
                                        if (w89Var.E) {
                                            w89Var.j();
                                            break;
                                        } else if (!w89Var.y) {
                                            TLRPC.ShareTheme shareTheme = w89Var.I;
                                            if ((shareTheme instanceof TLRPC.TL_shareThemeEmojiBackdrop) && (((TLRPC.TL_shareThemeEmojiBackdrop) shareTheme).flags & 1) != 0) {
                                                w89Var.a(shareTheme);
                                                break;
                                            }
                                        }
                                    }
                                }
                            }
                            str2 = null;
                            if (we0.a(arrayList3)) {
                            }
                            w89Var = s89Var.e;
                            if (w89Var != null) {
                            }
                        }
                    }
                    str = null;
                    i = g99Var.N7;
                    if (i >= 0) {
                    }
                    str2 = null;
                    if (we0.a(arrayList3)) {
                    }
                    w89Var = s89Var.e;
                    if (w89Var != null) {
                    }
                }
                break;
            case 24:
                g99 g99Var2 = (g99) this.b;
                d99 d99Var = (d99) this.c;
                Bitmap bitmap2 = (Bitmap) this.d;
                if (!d99Var.G && bitmap2 != null) {
                    d99Var.D = bitmap2;
                    g99Var2.invalidate();
                    break;
                }
                break;
            case 25:
                n96 n96Var = (n96) this.b;
                zi9 zi9Var = (zi9) this.c;
                String str7 = (String) this.d;
                if (n96Var != null) {
                    try {
                        if (((x96) n96Var).b.compareTo(m96.c) >= 0) {
                            zi9Var.a();
                            break;
                        }
                    } catch (d51 e2) {
                        Log.e("CarApp.Dispatch", "Serialization failure in ".concat(str7), e2);
                        return;
                    }
                }
                Log.w("CarApp.Dispatch", "Lifecycle is not at least created when dispatching " + zi9Var);
            case 26:
                IOnDoneCallback iOnDoneCallback = (IOnDoneCallback) this.b;
                String str8 = (String) this.c;
                try {
                    androidx.car.app.utils.e.d(str8.concat(" onSuccess"), new bd8(iOnDoneCallback, ((zi9) this.d).a(), str8, b));
                    break;
                } catch (d51 e3) {
                    androidx.car.app.utils.e.f(iOnDoneCallback, str8, e3);
                    return;
                } catch (RuntimeException e4) {
                    androidx.car.app.utils.e.f(iOnDoneCallback, str8, e4);
                    irb.c(e4);
                    return;
                }
            case 27:
                em9 em9Var = (em9) this.b;
                HashMap hashMap = (HashMap) this.c;
                w05 w05Var = (w05) this.d;
                em9Var.getClass();
                ArrayList arrayList4 = new ArrayList();
                ul9 ul9Var = em9Var.d;
                ArrayList arrayList5 = ul9Var.g;
                int size2 = arrayList5.size();
                int i6 = 0;
                while (i6 < size2) {
                    Object obj = arrayList5.get(i6);
                    i6++;
                    TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj;
                    TLRPC.Document document4 = stargiftattributemodel.document;
                    if (document4 != null) {
                        s05 s05Var = new s05();
                        long j = document4.id;
                        s05Var.a = j;
                        s05Var.b = stargiftattributemodel.name;
                        s05Var.d = document4;
                        Integer num = (Integer) ul9Var.n.get(Long.valueOf(j));
                        s05Var.c = num == null ? -1 : num.intValue();
                        Integer[] numArr = new Integer[1];
                        s05Var.f = p4b.v1(stargiftattributemodel.rarity, numArr);
                        s05Var.g = numArr[0];
                        Double d = (Double) hashMap.get(Long.valueOf(stargiftattributemodel.document.id));
                        s05Var.h = d != null ? d.doubleValue() : -1.0d;
                        arrayList4.add(s05Var);
                    }
                }
                w05Var.D0(arrayList4);
                break;
            case 28:
                em9 em9Var2 = (em9) this.b;
                q06 q06Var2 = (q06) this.c;
                c8[] c8VarArr = (c8[]) this.d;
                ul9 ul9Var2 = em9Var2.d;
                q06Var2.G0 = true;
                yi2 yi2Var = em9Var2.s;
                if (yi2Var != null) {
                    yi2Var.a(ul9Var2.o(), true);
                }
                c8 c8Var = c8VarArr[1];
                if (c8Var != null) {
                    c8Var.setChecked(ul9Var2.s);
                }
                c8 c8Var2 = c8VarArr[2];
                if (c8Var2 != null) {
                    c8Var2.setChecked(ul9Var2.t);
                }
                c8 c8Var3 = c8VarArr[3];
                if (c8Var3 != null) {
                    c8Var3.setChecked(ul9Var2.u);
                    break;
                }
                break;
            default:
                ek5 ek5Var = (ek5) this.b;
                float[] fArr = (float[]) this.c;
                jn9 jn9Var = (jn9) this.d;
                ag9 ag9Var = ek5Var.j1;
                float d2 = a37.d((ag9Var.computeVerticalScrollRange() - ag9Var.computeVerticalScrollExtent()) - ag9Var.computeVerticalScrollOffset(), bm.M(24.0f), 1.0f, 0.0f);
                if (fArr[0] != d2) {
                    fArr[0] = d2;
                    jn9Var.invalidate();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ ra8(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
