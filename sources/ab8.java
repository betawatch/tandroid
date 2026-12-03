// default package

import android.graphics.Bitmap;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Log;
import android.view.SurfaceView;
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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class ab8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ab8(hb8 hb8Var, w73 w73Var, TL_stories.StoryItem storyItem) {
        this.a = (byte) 1;
        this.c = hb8Var;
        this.d = w73Var;
        this.b = storyItem;
    }

    /* JADX WARN: Removed duplicated region for block: B:178:0x0333  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0342  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x038e  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        TL_stories.StoryItem storyItem;
        TLRPC.MessageMedia messageMedia;
        TLRPC.Document document;
        TLRPC.Document document2;
        int i;
        JSONObject optJSONObject;
        String optString;
        TLRPC.Message message;
        boolean z;
        p59 p59Var;
        String str;
        int i2;
        String str2;
        f59 f59Var;
        int i3;
        int i4;
        boolean z2;
        byte b = 4;
        qv1 qv1Var = null;
        int i5 = 0;
        switch (this.a) {
            case 0:
                jbb jbbVar = (jbb) this.c;
                TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) this.b;
                pic picVar = (pic) this.d;
                while (i5 < jbbVar.i.size()) {
                    s87 s87Var = (s87) jbbVar.i.get(i5);
                    if (s87Var != null && (storyItem = s87Var.l) != null && (messageMedia = storyItem.media) != null && (document = storyItem2.media.document) != null && (document2 = messageMedia.document) != null && document2.id == document.id) {
                        picVar.a(document2);
                        break;
                    } else {
                        i5++;
                    }
                }
                picVar.a(null);
                break;
            case 1:
                hb8 hb8Var = (hb8) this.c;
                w73 w73Var = (w73) this.d;
                TL_stories.StoryItem storyItem3 = (TL_stories.StoryItem) this.b;
                nb8 nb8Var = hb8Var.x;
                qj.P(nb8Var.getContext(), null, w73Var, new n98((Object) hb8Var, (Object) storyItem3, (Object) w73Var, (byte) 1));
                hb8 hb8Var2 = nb8Var.n1;
                if (hb8Var2 != null) {
                    hb8Var2.a();
                    break;
                }
                break;
            case 2:
                vb8 vb8Var = (vb8) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.b;
                TLObject tLObject = (TLObject) this.d;
                if (tL_error == null) {
                    vb8Var.n1 = (TLRPC.TL_chatInviteExported) tLObject;
                    TLRPC.ChatFull N0 = yg7.s1(vb8Var.a).N0(vb8Var.l1);
                    if (N0 != null) {
                        N0.exported_invite = vb8Var.n1;
                    }
                    vb8Var.k1.setLink(vb8Var.n1.link);
                }
                vb8Var.m1 = false;
                break;
            case 3:
                PhotoViewer photoViewer = (PhotoViewer) this.c;
                Bitmap bitmap = (Bitmap) this.b;
                ye8 ye8Var = (ye8) this.d;
                Drawable[] drawableArr = PhotoViewer.e9;
                photoViewer.B4.f0(bitmap);
                photoViewer.s5.setUndoCutState(true);
                photoViewer.k2(true, true);
                ol.r(ye8Var);
                ol.e3(ye8Var, 800L);
                break;
            case 4:
                PhotoViewer photoViewer2 = (PhotoViewer) this.c;
                fr5 fr5Var = (fr5) this.b;
                String str3 = (String) this.d;
                Drawable[] drawableArr2 = PhotoViewer.e9;
                fr5Var.a();
                if (str3.equals(photoViewer2.B4.R)) {
                    photoViewer2.v4 = (byte) 2;
                    photoViewer2.w4 = str3;
                    break;
                }
                break;
            case 5:
                PhotoViewer photoViewer3 = (PhotoViewer) this.c;
                boolean[] zArr = (boolean[]) this.b;
                sf8 sf8Var = (sf8) this.d;
                Drawable[] drawableArr3 = PhotoViewer.e9;
                if (!zArr[0]) {
                    ImageView imageView = photoViewer3.x3;
                    if (imageView != null) {
                        imageView.setVisibility(0);
                    }
                    SurfaceView surfaceView = photoViewer3.D2;
                    if (surfaceView != null) {
                        surfaceView.setVisibility(4);
                    }
                    zArr[0] = true;
                    sf8Var.run();
                    break;
                }
                break;
            case 6:
                rh8 rh8Var = (rh8) this.c;
                rh8 rh8Var2 = (rh8) this.b;
                int[] iArr = (int[]) this.d;
                PhotoViewer photoViewer4 = rh8Var.d;
                if (photoViewer4.E != null && rh8Var2 == photoViewer4.D8) {
                    photoViewer4.D8 = null;
                    photoViewer4.w8 = iArr[5];
                    photoViewer4.o8 = iArr[4];
                    photoViewer4.p8 = iArr[7];
                    float f = photoViewer4.m8 / 8;
                    PhotoViewer photoViewer5 = rh8Var.d;
                    photoViewer4.x8 = (long) ((f * photoViewer5.o8) / 1000.0f);
                    boolean z3 = photoViewer5.q8;
                    PhotoViewer photoViewer6 = rh8Var.d;
                    if (z3) {
                        photoViewer6.h8 = iArr[8];
                        photoViewer6.S2();
                        if (rh8Var.d.e8 > rh8Var.d.f8 - 1) {
                            PhotoViewer photoViewer7 = rh8Var.d;
                            photoViewer7.e8 = photoViewer7.f8 - 1;
                        }
                        PhotoViewer photoViewer8 = rh8Var.d;
                        if (!photoViewer8.I4) {
                            ikc ikcVar = photoViewer8.k1;
                            boolean z4 = photoViewer8.f8 > 1;
                            PhotoViewer photoViewer9 = rh8Var.d;
                            ikcVar.a(Math.min(photoViewer9.k8, rh8Var.d.l8), z4, photoViewer9.r);
                        }
                        if (d21.a) {
                            StringBuilder sb = new StringBuilder("compressionsCount = ");
                            sb.append(rh8Var.d.f8);
                            sb.append(" w = ");
                            sb.append(rh8Var.d.i8);
                            sb.append(" h = ");
                            sb.append(rh8Var.d.j8);
                            sb.append(" r = ");
                            z00.q(rh8Var.d.h8, sb);
                        }
                        rh8Var.d.U7.invalidate();
                    } else {
                        if (photoViewer6.I4) {
                            i = 0;
                        } else {
                            i = 0;
                            photoViewer6.k1.a(Math.min(photoViewer6.k8, rh8Var.d.l8), false, photoViewer6.r);
                        }
                        rh8Var.d.f8 = i;
                    }
                    rh8Var.d.P2();
                    rh8Var.d.J2();
                    break;
                }
                break;
            case 7:
                ev evVar = (ev) this.c;
                String str4 = (String) this.b;
                WebResourceRequest webResourceRequest = (WebResourceRequest) this.d;
                ph8 ph8Var = (ph8) evVar.b;
                try {
                    HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str4).openConnection();
                    httpURLConnection.setRequestMethod("POST");
                    for (Map.Entry<String, String> entry : webResourceRequest.getRequestHeaders().entrySet()) {
                        httpURLConnection.addRequestProperty(entry.getKey(), entry.getValue());
                    }
                    httpURLConnection.setDoOutput(true);
                    OutputStream outputStream = httpURLConnection.getOutputStream();
                    outputStream.write(new JSONObject().put("context", new JSONObject().put("client", new JSONObject().put("userAgent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/105.0.0.0 Safari/537.36,gzip(gfe)").put("clientName", "WEB").put("clientVersion", webResourceRequest.getRequestHeaders().get("X-Youtube-Client-Version")).put("osName", "Windows").put("osVersion", "10.0").put("originalUrl", "https://www.youtube.com/watch?v=" + ph8Var.x).put("platform", "DESKTOP"))).put("videoId", ph8Var.x).toString().getBytes("UTF-8"));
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
                                if (ph8Var.I == 0) {
                                    ph8Var.s = optString;
                                    break;
                                } else {
                                    ph8Var.g(optString);
                                    break;
                                }
                            }
                        } else {
                            byteArrayOutputStream.write(bArr, 0, read);
                        }
                    }
                } catch (Exception e) {
                    ue4.g(e, true);
                    return;
                }
                break;
            case 8:
                on8 on8Var = (on8) this.c;
                bw1 bw1Var = (bw1) this.b;
                TLRPC.PollAnswer pollAnswer = (TLRPC.PollAnswer) this.d;
                s87 s87Var2 = on8Var.I;
                byte[] bArr2 = pollAnswer.option;
                if (s87Var2 != null && (message = s87Var2.k) != null && (message.media instanceof TLRPC.TL_messageMediaPoll)) {
                    s87.B0(message);
                    qv1Var = new qv1();
                    qv1Var.a = s87Var2;
                    qv1Var.b = -1;
                    qv1Var.c = -1;
                    qv1Var.h = true;
                    qv1Var.e = bArr2;
                    qv1Var.f();
                }
                bw1Var.ec(s87Var2, qv1Var);
                on8Var.b(false);
                break;
            case 9:
                ao8 ao8Var = (ao8) this.c;
                zn8 zn8Var = (zn8) this.b;
                TLObject tLObject2 = (TLObject) this.d;
                if (ao8Var.isShowing()) {
                    ao8Var.q1.remove(zn8Var);
                    if (tLObject2 != null) {
                        TLRPC.TL_messages_votesList tL_messages_votesList = (TLRPC.TL_messages_votesList) tLObject2;
                        yg7.s1(ao8Var.a).i4(tL_messages_votesList.users, false);
                        zn8Var.b.addAll(tL_messages_votesList.votes);
                        zn8Var.c = tL_messages_votesList.next_offset;
                        ao8Var.y0(null);
                        ao8Var.i1.X(true);
                        break;
                    }
                }
                break;
            case 10:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) this.c;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.b;
                TLObject tLObject3 = (TLObject) this.d;
                premiumPreviewFragment.getClass();
                if (tL_error2 != null) {
                    b41.e0(tL_error2);
                    break;
                } else if (!(tLObject3 instanceof TLRPC.TL_boolTrue)) {
                    ttb.x(null, 2131743520, b41.b0(premiumPreviewFragment), null);
                    break;
                }
                break;
            case 11:
                ProfileActivity profileActivity = (ProfileActivity) this.c;
                String str5 = (String) this.b;
                String str6 = (String) this.d;
                RectF rectF = ProfileActivity.Z6;
                if (ol.g(str5)) {
                    b41.b0(profileActivity).i(str6).j();
                    break;
                }
                break;
            case 12:
                ProfileActivity profileActivity2 = (ProfileActivity) this.c;
                rr1 rr1Var = (rr1) this.b;
                bw1 bw1Var2 = (bw1) this.d;
                RectF rectF2 = ProfileActivity.Z6;
                p92 p92Var = rr1Var.e;
                ViewGroup viewGroup = (ViewGroup) bw1Var2.fragmentView;
                RectF rectF3 = yoc.h;
                yoc.c(p92Var, viewGroup, rectF3);
                profileActivity2.k6 = rectF3.left;
                profileActivity2.W1();
                break;
            case 13:
                ProfileActivity profileActivity3 = (ProfileActivity) this.c;
                ArrayList arrayList = (ArrayList) this.b;
                HashSet hashSet = (HashSet) this.d;
                RectF rectF4 = ProfileActivity.Z6;
                int size = arrayList.size();
                for (int i6 = 0; i6 < size; i6++) {
                    TLRPC.User user = (TLRPC.User) arrayList.get(i6);
                    if (!hashSet.contains(Long.valueOf(user.id))) {
                        TLRPC.ChatFull chatFull = profileActivity3.v2;
                        if (chatFull.participants == null) {
                            chatFull.participants = new TLRPC.TL_chatParticipants();
                        }
                        if (ne2.T(profileActivity3.F2)) {
                            TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant = new TLRPC.TL_chatChannelParticipant();
                            TLRPC.TL_channelParticipant tL_channelParticipant = new TLRPC.TL_channelParticipant();
                            tL_chatChannelParticipant.channelParticipant = tL_channelParticipant;
                            tL_channelParticipant.inviter_id = profileActivity3.getUserConfig().e();
                            tL_chatChannelParticipant.channelParticipant.peer = new TLRPC.TL_peerUser();
                            TLRPC.ChannelParticipant channelParticipant = tL_chatChannelParticipant.channelParticipant;
                            channelParticipant.peer.user_id = user.id;
                            channelParticipant.date = profileActivity3.getConnectionsManager().getCurrentTime();
                            tL_chatChannelParticipant.user_id = user.id;
                            profileActivity3.v2.participants.participants.add(tL_chatChannelParticipant);
                        } else {
                            TLRPC.TL_chatParticipant tL_chatParticipant = new TLRPC.TL_chatParticipant();
                            tL_chatParticipant.user_id = user.id;
                            tL_chatParticipant.inviter_id = xgc.h(profileActivity3.getAccountInstance().a).n;
                            profileActivity3.v2.participants.participants.add(tL_chatParticipant);
                        }
                        profileActivity3.v2.participants_count++;
                        profileActivity3.getMessagesController().h4(user, false, false);
                    }
                }
                profileActivity3.Z3(true, false);
                break;
            case 14:
                b41.D((xg1) this.c, (TLRPC.User) this.b, ((TLRPC.Chat) this.d).title).j();
                break;
            case 15:
                qla qlaVar = (qla) this.c;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.b;
                e eVar = (e) this.d;
                qlaVar.I = -1;
                if (tL_error3 != null) {
                    b41.b0(eVar).g0(tL_error3, false);
                    break;
                }
                break;
            case 16:
                jz8 jz8Var = (jz8) this.c;
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) this.b;
                by5 by5Var = (by5) this.d;
                qla qlaVar2 = jz8Var.a;
                qlaVar2.e.k(jz8Var.e.d, savedStarGift);
                by5Var.v();
                qlaVar2.o();
                TL_stars.TL_starGiftCollection c = qlaVar2.e.c(jz8Var.e.d);
                if (c != null) {
                    b41.b0(qlaVar2.a).R(savedStarGift.gift.getDocument(), ol.T2(of6.a0(null, null, 2131749987, p0b.o1(savedStarGift.gift), c.title))).j();
                    break;
                }
                break;
            case 17:
                jz8 jz8Var2 = (jz8) this.c;
                TL_stars.SavedStarGift savedStarGift2 = (TL_stars.SavedStarGift) this.b;
                a15 a15Var = (a15) this.d;
                if (jz8Var2.d || !savedStarGift2.pinned_to_top || savedStarGift2.unsaved) {
                    z = true;
                } else {
                    z = true;
                    a15Var.d(false, true);
                    jz8Var2.e.q(savedStarGift2, false, false);
                }
                savedStarGift2.unsaved ^= z;
                a15Var.i(savedStarGift2, z, jz8Var2.d);
                jz8Var2.a.e.m(savedStarGift2, savedStarGift2.unsaved);
                TL_stars.saveStarGift savestargift = new TL_stars.saveStarGift();
                savestargift.stargift = jz8Var2.e.h(savedStarGift2);
                savestargift.unsave = savedStarGift2.unsaved;
                ConnectionsManager.getInstance(jz8Var2.b).sendRequest(savestargift, null);
                break;
            case 18:
                b19 b19Var = (b19) this.c;
                b19Var.V = new v09((e) this.b, (TL_wallet.card) this.d, (byte) 0);
                b19Var.dismiss();
                break;
            case 19:
                b59 b59Var = (b59) this.c;
                y39 y39Var = (y39) this.b;
                ArrayList<TLRPC.TL_shareThemeBackdropOption> arrayList2 = (ArrayList) this.d;
                TLRPC.TL_shareThemeBackdrops tL_shareThemeBackdrops = y39Var.b;
                ArrayList<TLRPC.TL_shareThemeBackdropOption> arrayList3 = tL_shareThemeBackdrops != null ? tL_shareThemeBackdrops.backdrops : null;
                if (arrayList3 != null && arrayList3 != arrayList2 && (p59Var = b59Var.d) != null && !b59Var.isFinished) {
                    n59 n59Var = p59Var.n;
                    if (n59Var != null && n59Var.a == 0 && (i4 = n59Var.f) >= 0) {
                        String[] strArr = ke0.a;
                        if (i4 < strArr.length) {
                            str = strArr[i4];
                            i2 = p59Var.N7;
                            if (i2 >= 0) {
                                String[] strArr2 = ke0.a;
                                if (i2 < strArr2.length) {
                                    str2 = strArr2[i2];
                                    if (ke0.a(arrayList3)) {
                                        if (str2 != null) {
                                            i3 = 0;
                                            while (true) {
                                                String[] strArr3 = ke0.a;
                                                if (i3 < strArr3.length) {
                                                    if (!str2.equals(strArr3[i3])) {
                                                        i3++;
                                                    }
                                                }
                                            }
                                        }
                                        i3 = p59.G9;
                                        p59Var.N7 = i3;
                                        if (str != null) {
                                            if (p59Var.r != null) {
                                                p59Var.r = null;
                                                p59Var.s = 1.0f;
                                            }
                                            int i7 = 0;
                                            while (true) {
                                                String[] strArr4 = ke0.a;
                                                if (i7 >= strArr4.length) {
                                                    i7 = p59.G9;
                                                } else if (!str.equals(strArr4[i7])) {
                                                    i7++;
                                                }
                                            }
                                            p59Var.n = p59.t(i7);
                                            fj4 fj4Var = p59Var.c;
                                            if (fj4Var != null) {
                                                ((b59) fj4Var.b).Z();
                                            }
                                        }
                                        p59Var.invalidate();
                                    }
                                    f59Var = b59Var.e;
                                    if (f59Var != null && !f59Var.F) {
                                        if (f59Var.E) {
                                            f59Var.j();
                                            break;
                                        } else if (!f59Var.y) {
                                            TLRPC.ShareTheme shareTheme = f59Var.I;
                                            if ((shareTheme instanceof TLRPC.TL_shareThemeEmojiBackdrop) && (((TLRPC.TL_shareThemeEmojiBackdrop) shareTheme).flags & 1) != 0) {
                                                f59Var.a(shareTheme);
                                                break;
                                            }
                                        }
                                    }
                                }
                            }
                            str2 = null;
                            if (ke0.a(arrayList3)) {
                            }
                            f59Var = b59Var.e;
                            if (f59Var != null) {
                            }
                        }
                    }
                    str = null;
                    i2 = p59Var.N7;
                    if (i2 >= 0) {
                    }
                    str2 = null;
                    if (ke0.a(arrayList3)) {
                    }
                    f59Var = b59Var.e;
                    if (f59Var != null) {
                    }
                }
                break;
            case 20:
                p59 p59Var2 = (p59) this.c;
                m59 m59Var = (m59) this.b;
                Bitmap bitmap2 = (Bitmap) this.d;
                if (!m59Var.G && bitmap2 != null) {
                    m59Var.D = bitmap2;
                    p59Var2.invalidate();
                    break;
                }
                break;
            case 21:
                w66 w66Var = (w66) this.c;
                mf9 mf9Var = (mf9) this.b;
                String str7 = (String) this.d;
                if (w66Var != null) {
                    try {
                        if (((g76) w66Var).b.compareTo(v66.c) >= 0) {
                            mf9Var.a();
                            break;
                        }
                    } catch (s41 e2) {
                        Log.e("CarApp.Dispatch", "Serialization failure in ".concat(str7), e2);
                        return;
                    }
                }
                Log.w("CarApp.Dispatch", "Lifecycle is not at least created when dispatching " + mf9Var);
            case 22:
                IOnDoneCallback iOnDoneCallback = (IOnDoneCallback) this.c;
                String str8 = (String) this.b;
                try {
                    androidx.car.app.utils.e.d(str8.concat(" onSuccess"), new n98(iOnDoneCallback, ((mf9) this.d).a(), str8, b));
                    break;
                } catch (RuntimeException e3) {
                    androidx.car.app.utils.e.f(iOnDoneCallback, str8, e3);
                    jnb.h(e3);
                    return;
                } catch (s41 e4) {
                    androidx.car.app.utils.e.f(iOnDoneCallback, str8, e4);
                    return;
                }
            case 23:
                xi9 xi9Var = (xi9) this.c;
                ai9 ai9Var = (ai9) this.b;
                xi9Var.r0(ai9Var, ai9Var.getContent(), false, (by5) this.d);
                break;
            case 24:
                oi9 oi9Var = (oi9) this.c;
                TLObject tLObject4 = (TLObject) this.b;
                String str9 = (String) this.d;
                HashMap hashMap = oi9Var.n;
                HashMap hashMap2 = oi9Var.p;
                HashMap hashMap3 = oi9Var.o;
                ArrayList arrayList4 = oi9Var.i;
                ArrayList arrayList5 = oi9Var.h;
                ArrayList arrayList6 = oi9Var.g;
                int i8 = oi9Var.a;
                ArrayList arrayList7 = oi9Var.e;
                oi9Var.B = -1;
                if (tLObject4 instanceof TL_stars.resaleStarGifts) {
                    TL_stars.resaleStarGifts resalestargifts = (TL_stars.resaleStarGifts) tLObject4;
                    yg7.s1(i8).i4(resalestargifts.users, false);
                    yg7.s1(i8).b4(resalestargifts.chats, false);
                    if (TextUtils.isEmpty(str9)) {
                        arrayList7.clear();
                        oi9Var.v = 0;
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    ArrayList<TL_stars.StarGift> arrayList8 = resalestargifts.gifts;
                    int size2 = arrayList8.size();
                    int i9 = 0;
                    while (i9 < size2) {
                        TL_stars.StarGift starGift = arrayList8.get(i9);
                        i9++;
                        TL_stars.StarGift starGift2 = starGift;
                        String str10 = str9;
                        if (starGift2 instanceof TL_stars.TL_starGiftUnique) {
                            TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift2;
                            if (p0b.y1(i8, tL_starGiftUnique) || ((oi9Var.x || oi9Var.y) && fy7.n(tL_starGiftUnique))) {
                                oi9Var.v++;
                            } else {
                                arrayList7.add(tL_starGiftUnique);
                            }
                        }
                        str9 = str10;
                    }
                    String str11 = str9;
                    oi9Var.f = Math.max(arrayList7.size(), resalestargifts.count - oi9Var.v);
                    oi9Var.A = arrayList7.size() >= oi9Var.f || TextUtils.isEmpty(resalestargifts.next_offset);
                    oi9Var.r = resalestargifts.next_offset;
                    oi9Var.z = false;
                    ArrayList<TL_stars.StarGiftAttribute> arrayList9 = resalestargifts.attributes;
                    if (arrayList9 != null && !arrayList9.isEmpty()) {
                        arrayList6.clear();
                        arrayList5.clear();
                        arrayList4.clear();
                        arrayList6.addAll(b3b.j(resalestargifts.attributes, TL_stars.starGiftAttributeModel.class));
                        arrayList5.addAll(b3b.j(resalestargifts.attributes, TL_stars.starGiftAttributeBackdrop.class));
                        arrayList4.addAll(b3b.j(resalestargifts.attributes, TL_stars.starGiftAttributePattern.class));
                        oi9Var.j = resalestargifts.attributes_hash;
                    }
                    if (!resalestargifts.counters.isEmpty() || TextUtils.isEmpty(str11)) {
                        hashMap3.clear();
                        hashMap2.clear();
                        hashMap.clear();
                        ArrayList<TL_stars.starGiftAttributeCounter> arrayList10 = resalestargifts.counters;
                        int size3 = arrayList10.size();
                        int i10 = 0;
                        while (i10 < size3) {
                            TL_stars.starGiftAttributeCounter stargiftattributecounter = arrayList10.get(i10);
                            i10++;
                            TL_stars.starGiftAttributeCounter stargiftattributecounter2 = stargiftattributecounter;
                            TL_stars.StarGiftAttributeId starGiftAttributeId = stargiftattributecounter2.attribute;
                            if (starGiftAttributeId instanceof TL_stars.starGiftAttributeIdBackdrop) {
                                hashMap3.put(Integer.valueOf(starGiftAttributeId.backdrop_id), Integer.valueOf(stargiftattributecounter2.count));
                            } else if (starGiftAttributeId instanceof TL_stars.starGiftAttributeIdPattern) {
                                hashMap2.put(Long.valueOf(starGiftAttributeId.document_id), Integer.valueOf(stargiftattributecounter2.count));
                            } else if (starGiftAttributeId instanceof TL_stars.starGiftAttributeIdModel) {
                                hashMap.put(Long.valueOf(starGiftAttributeId.document_id), Integer.valueOf(stargiftattributecounter2.count));
                            }
                        }
                    }
                    pic picVar2 = oi9Var.d;
                    if (picVar2 != null) {
                        picVar2.a(Boolean.valueOf(z2));
                        break;
                    }
                }
                break;
            case 25:
                qh5 qh5Var = (qh5) this.c;
                float[] fArr = (float[]) this.b;
                bk9 bk9Var = (bk9) this.d;
                lc9 lc9Var = qh5Var.j1;
                float w = my6.w((lc9Var.computeVerticalScrollRange() - lc9Var.computeVerticalScrollExtent()) - lc9Var.computeVerticalScrollOffset(), ol.M(24.0f), 1.0f, 0.0f);
                if (fArr[0] != w) {
                    fArr[0] = w;
                    bk9Var.invalidate();
                    break;
                }
                break;
            case 26:
                xn9 xn9Var = (xn9) this.c;
                by5 by5Var2 = (by5) this.b;
                gr9 gr9Var = (gr9) this.d;
                if (xn9Var.r4 == by5Var2) {
                    xn9Var.r4 = null;
                    if (xn9Var.K3 && xn9Var.q4 == gr9Var && !gr9Var.I.isEmpty()) {
                        xn9Var.P2();
                        break;
                    }
                }
                break;
            case 27:
                xn9 xn9Var2 = (xn9) this.c;
                jl0 jl0Var = (jl0) this.b;
                jl0 jl0Var2 = (jl0) this.d;
                ArrayList arrayList11 = xn9Var2.x4;
                ln9 ln9Var = xn9Var2.v3;
                if (ln9Var != null && jl0Var != null && jl0Var2 != null) {
                    int indexOf = arrayList11.indexOf(jl0Var);
                    int indexOf2 = arrayList11.indexOf(jl0Var2);
                    if (indexOf >= 0 && indexOf2 >= 0) {
                        while (i5 < arrayList11.size()) {
                            jl0 jl0Var3 = (jl0) arrayList11.get(i5);
                            long j = jl0Var3.t;
                            if (j != 0) {
                                ln9Var.W(i5, vr9.l((TL_iv.RichText) xn9Var2.u3.get(Long.valueOf(j))));
                            } else {
                                ln9Var.W(i5, tr9.y(jl0Var3.b));
                            }
                            i5++;
                        }
                        ln9Var.h0(Math.min(indexOf, indexOf2), Math.max(indexOf, indexOf2));
                        break;
                    }
                }
                break;
            case 28:
                ((xn9) this.c).k5((jl0) this.b, (String) this.d);
                break;
            default:
                or9 or9Var = (or9) this.c;
                jl0 jl0Var4 = (jl0) this.b;
                sr9 sr9Var = (sr9) this.d;
                qr9 qr9Var = or9Var.a.E;
                if (qr9Var != null) {
                    ((hn9) qr9Var).d(jl0Var4, sr9Var.a, sr9Var.b, sr9Var.c, sr9Var.d, sr9Var.e);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ ab8(vb8 vb8Var, TLRPC.TL_error tL_error, TLObject tLObject, boolean z) {
        this.a = (byte) 2;
        this.c = vb8Var;
        this.b = tL_error;
        this.d = tLObject;
    }

    public /* synthetic */ ab8(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = obj3;
    }
}
