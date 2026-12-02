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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final /* synthetic */ class bb8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ bb8(ib8 ib8Var, w73 w73Var, TL_stories.StoryItem storyItem) {
        this.a = (byte) 1;
        this.c = ib8Var;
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
        q59 q59Var;
        String str;
        int i2;
        String str2;
        g59 g59Var;
        int i3;
        int i4;
        boolean z2;
        byte b = 4;
        qv1 qv1Var = null;
        int i5 = 0;
        switch (this.a) {
            case 0:
                kbb kbbVar = (kbb) this.c;
                TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) this.b;
                qic qicVar = (qic) this.d;
                while (i5 < kbbVar.i.size()) {
                    t87 t87Var = (t87) kbbVar.i.get(i5);
                    if (t87Var != null && (storyItem = t87Var.l) != null && (messageMedia = storyItem.media) != null && (document = storyItem2.media.document) != null && (document2 = messageMedia.document) != null && document2.id == document.id) {
                        qicVar.a(document2);
                        break;
                    } else {
                        i5++;
                    }
                }
                qicVar.a(null);
                break;
            case 1:
                ib8 ib8Var = (ib8) this.c;
                w73 w73Var = (w73) this.d;
                TL_stories.StoryItem storyItem3 = (TL_stories.StoryItem) this.b;
                ob8 ob8Var = ib8Var.x;
                qj.P(ob8Var.getContext(), null, w73Var, new o98((Object) ib8Var, (Object) storyItem3, (Object) w73Var, (byte) 1));
                ib8 ib8Var2 = ob8Var.n1;
                if (ib8Var2 != null) {
                    ib8Var2.a();
                    break;
                }
                break;
            case 2:
                wb8 wb8Var = (wb8) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.b;
                TLObject tLObject = (TLObject) this.d;
                if (tL_error == null) {
                    wb8Var.n1 = (TLRPC.TL_chatInviteExported) tLObject;
                    TLRPC.ChatFull N0 = zg7.s1(wb8Var.a).N0(wb8Var.l1);
                    if (N0 != null) {
                        N0.exported_invite = wb8Var.n1;
                    }
                    wb8Var.k1.setLink(wb8Var.n1.link);
                }
                wb8Var.m1 = false;
                break;
            case 3:
                PhotoViewer photoViewer = (PhotoViewer) this.c;
                Bitmap bitmap = (Bitmap) this.b;
                ze8 ze8Var = (ze8) this.d;
                Drawable[] drawableArr = PhotoViewer.e9;
                photoViewer.B4.f0(bitmap);
                photoViewer.s5.setUndoCutState(true);
                photoViewer.k2(true, true);
                ol.r(ze8Var);
                ol.e3(ze8Var, 800L);
                break;
            case 4:
                PhotoViewer photoViewer2 = (PhotoViewer) this.c;
                gr5 gr5Var = (gr5) this.b;
                String str3 = (String) this.d;
                Drawable[] drawableArr2 = PhotoViewer.e9;
                gr5Var.a();
                if (str3.equals(photoViewer2.B4.R)) {
                    photoViewer2.v4 = (byte) 2;
                    photoViewer2.w4 = str3;
                    break;
                }
                break;
            case 5:
                PhotoViewer photoViewer3 = (PhotoViewer) this.c;
                boolean[] zArr = (boolean[]) this.b;
                tf8 tf8Var = (tf8) this.d;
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
                    tf8Var.run();
                    break;
                }
                break;
            case 6:
                sh8 sh8Var = (sh8) this.c;
                sh8 sh8Var2 = (sh8) this.b;
                int[] iArr = (int[]) this.d;
                PhotoViewer photoViewer4 = sh8Var.d;
                if (photoViewer4.E != null && sh8Var2 == photoViewer4.D8) {
                    photoViewer4.D8 = null;
                    photoViewer4.w8 = iArr[5];
                    photoViewer4.o8 = iArr[4];
                    photoViewer4.p8 = iArr[7];
                    float f = photoViewer4.m8 / 8;
                    PhotoViewer photoViewer5 = sh8Var.d;
                    photoViewer4.x8 = (long) ((f * photoViewer5.o8) / 1000.0f);
                    boolean z3 = photoViewer5.q8;
                    PhotoViewer photoViewer6 = sh8Var.d;
                    if (z3) {
                        photoViewer6.h8 = iArr[8];
                        photoViewer6.S2();
                        if (sh8Var.d.e8 > sh8Var.d.f8 - 1) {
                            PhotoViewer photoViewer7 = sh8Var.d;
                            photoViewer7.e8 = photoViewer7.f8 - 1;
                        }
                        PhotoViewer photoViewer8 = sh8Var.d;
                        if (!photoViewer8.I4) {
                            jkc jkcVar = photoViewer8.k1;
                            boolean z4 = photoViewer8.f8 > 1;
                            PhotoViewer photoViewer9 = sh8Var.d;
                            jkcVar.a(Math.min(photoViewer9.k8, sh8Var.d.l8), z4, photoViewer9.r);
                        }
                        if (d21.a) {
                            StringBuilder sb = new StringBuilder("compressionsCount = ");
                            sb.append(sh8Var.d.f8);
                            sb.append(" w = ");
                            sb.append(sh8Var.d.i8);
                            sb.append(" h = ");
                            sb.append(sh8Var.d.j8);
                            sb.append(" r = ");
                            z00.q(sh8Var.d.h8, sb);
                        }
                        sh8Var.d.U7.invalidate();
                    } else {
                        if (photoViewer6.I4) {
                            i = 0;
                        } else {
                            i = 0;
                            photoViewer6.k1.a(Math.min(photoViewer6.k8, sh8Var.d.l8), false, photoViewer6.r);
                        }
                        sh8Var.d.f8 = i;
                    }
                    sh8Var.d.P2();
                    sh8Var.d.J2();
                    break;
                }
                break;
            case 7:
                ev evVar = (ev) this.c;
                String str4 = (String) this.b;
                WebResourceRequest webResourceRequest = (WebResourceRequest) this.d;
                qh8 qh8Var = (qh8) evVar.b;
                try {
                    HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str4).openConnection();
                    httpURLConnection.setRequestMethod("POST");
                    for (Map.Entry<String, String> entry : webResourceRequest.getRequestHeaders().entrySet()) {
                        httpURLConnection.addRequestProperty(entry.getKey(), entry.getValue());
                    }
                    httpURLConnection.setDoOutput(true);
                    OutputStream outputStream = httpURLConnection.getOutputStream();
                    outputStream.write(new JSONObject().put("context", new JSONObject().put("client", new JSONObject().put("userAgent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/105.0.0.0 Safari/537.36,gzip(gfe)").put("clientName", "WEB").put("clientVersion", webResourceRequest.getRequestHeaders().get("X-Youtube-Client-Version")).put("osName", "Windows").put("osVersion", "10.0").put("originalUrl", "https://www.youtube.com/watch?v=" + qh8Var.x).put("platform", "DESKTOP"))).put("videoId", qh8Var.x).toString().getBytes("UTF-8"));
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
                                if (qh8Var.I == 0) {
                                    qh8Var.s = optString;
                                    break;
                                } else {
                                    qh8Var.g(optString);
                                    break;
                                }
                            }
                        } else {
                            byteArrayOutputStream.write(bArr, 0, read);
                        }
                    }
                } catch (Exception e) {
                    ve4.g(e, true);
                    return;
                }
                break;
            case 8:
                pn8 pn8Var = (pn8) this.c;
                bw1 bw1Var = (bw1) this.b;
                TLRPC.PollAnswer pollAnswer = (TLRPC.PollAnswer) this.d;
                t87 t87Var2 = pn8Var.I;
                byte[] bArr2 = pollAnswer.option;
                if (t87Var2 != null && (message = t87Var2.k) != null && (message.media instanceof TLRPC.TL_messageMediaPoll)) {
                    t87.B0(message);
                    qv1Var = new qv1();
                    qv1Var.a = t87Var2;
                    qv1Var.b = -1;
                    qv1Var.c = -1;
                    qv1Var.h = true;
                    qv1Var.e = bArr2;
                    qv1Var.f();
                }
                bw1Var.ec(t87Var2, qv1Var);
                pn8Var.b(false);
                break;
            case 9:
                bo8 bo8Var = (bo8) this.c;
                ao8 ao8Var = (ao8) this.b;
                TLObject tLObject2 = (TLObject) this.d;
                if (bo8Var.isShowing()) {
                    bo8Var.q1.remove(ao8Var);
                    if (tLObject2 != null) {
                        TLRPC.TL_messages_votesList tL_messages_votesList = (TLRPC.TL_messages_votesList) tLObject2;
                        zg7.s1(bo8Var.a).i4(tL_messages_votesList.users, false);
                        ao8Var.b.addAll(tL_messages_votesList.votes);
                        ao8Var.c = tL_messages_votesList.next_offset;
                        bo8Var.y0(null);
                        bo8Var.i1.X(true);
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
                    utb.x(null, 2131743520, b41.b0(premiumPreviewFragment), null);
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
                RectF rectF3 = zoc.h;
                zoc.c(p92Var, viewGroup, rectF3);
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
                            tL_chatParticipant.inviter_id = ygc.h(profileActivity3.getAccountInstance().a).n;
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
                rla rlaVar = (rla) this.c;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.b;
                e eVar = (e) this.d;
                rlaVar.I = -1;
                if (tL_error3 != null) {
                    b41.b0(eVar).g0(tL_error3, false);
                    break;
                }
                break;
            case 16:
                kz8 kz8Var = (kz8) this.c;
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) this.b;
                cy5 cy5Var = (cy5) this.d;
                rla rlaVar2 = kz8Var.a;
                rlaVar2.e.k(kz8Var.e.d, savedStarGift);
                cy5Var.v();
                rlaVar2.o();
                TL_stars.TL_starGiftCollection c = rlaVar2.e.c(kz8Var.e.d);
                if (c != null) {
                    b41.b0(rlaVar2.a).R(savedStarGift.gift.getDocument(), ol.T2(pf6.a0(null, null, 2131749987, q0b.o1(savedStarGift.gift), c.title))).j();
                    break;
                }
                break;
            case 17:
                kz8 kz8Var2 = (kz8) this.c;
                TL_stars.SavedStarGift savedStarGift2 = (TL_stars.SavedStarGift) this.b;
                b15 b15Var = (b15) this.d;
                if (kz8Var2.d || !savedStarGift2.pinned_to_top || savedStarGift2.unsaved) {
                    z = true;
                } else {
                    z = true;
                    b15Var.d(false, true);
                    kz8Var2.e.q(savedStarGift2, false, false);
                }
                savedStarGift2.unsaved ^= z;
                b15Var.i(savedStarGift2, z, kz8Var2.d);
                kz8Var2.a.e.m(savedStarGift2, savedStarGift2.unsaved);
                TL_stars.saveStarGift savestargift = new TL_stars.saveStarGift();
                savestargift.stargift = kz8Var2.e.h(savedStarGift2);
                savestargift.unsave = savedStarGift2.unsaved;
                ConnectionsManager.getInstance(kz8Var2.b).sendRequest(savestargift, null);
                break;
            case 18:
                c19 c19Var = (c19) this.c;
                c19Var.V = new w09((e) this.b, (TL_wallet.card) this.d, (byte) 0);
                c19Var.dismiss();
                break;
            case 19:
                c59 c59Var = (c59) this.c;
                z39 z39Var = (z39) this.b;
                ArrayList<TLRPC.TL_shareThemeBackdropOption> arrayList2 = (ArrayList) this.d;
                TLRPC.TL_shareThemeBackdrops tL_shareThemeBackdrops = z39Var.b;
                ArrayList<TLRPC.TL_shareThemeBackdropOption> arrayList3 = tL_shareThemeBackdrops != null ? tL_shareThemeBackdrops.backdrops : null;
                if (arrayList3 != null && arrayList3 != arrayList2 && (q59Var = c59Var.d) != null && !c59Var.isFinished) {
                    o59 o59Var = q59Var.n;
                    if (o59Var != null && o59Var.a == 0 && (i4 = o59Var.f) >= 0) {
                        String[] strArr = ke0.a;
                        if (i4 < strArr.length) {
                            str = strArr[i4];
                            i2 = q59Var.N7;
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
                                        i3 = q59.G9;
                                        q59Var.N7 = i3;
                                        if (str != null) {
                                            if (q59Var.r != null) {
                                                q59Var.r = null;
                                                q59Var.s = 1.0f;
                                            }
                                            int i7 = 0;
                                            while (true) {
                                                String[] strArr4 = ke0.a;
                                                if (i7 >= strArr4.length) {
                                                    i7 = q59.G9;
                                                } else if (!str.equals(strArr4[i7])) {
                                                    i7++;
                                                }
                                            }
                                            q59Var.n = q59.t(i7);
                                            gj4 gj4Var = q59Var.c;
                                            if (gj4Var != null) {
                                                ((c59) gj4Var.b).Z();
                                            }
                                        }
                                        q59Var.invalidate();
                                    }
                                    g59Var = c59Var.e;
                                    if (g59Var != null && !g59Var.F) {
                                        if (g59Var.E) {
                                            g59Var.j();
                                            break;
                                        } else if (!g59Var.y) {
                                            TLRPC.ShareTheme shareTheme = g59Var.I;
                                            if ((shareTheme instanceof TLRPC.TL_shareThemeEmojiBackdrop) && (((TLRPC.TL_shareThemeEmojiBackdrop) shareTheme).flags & 1) != 0) {
                                                g59Var.a(shareTheme);
                                                break;
                                            }
                                        }
                                    }
                                }
                            }
                            str2 = null;
                            if (ke0.a(arrayList3)) {
                            }
                            g59Var = c59Var.e;
                            if (g59Var != null) {
                            }
                        }
                    }
                    str = null;
                    i2 = q59Var.N7;
                    if (i2 >= 0) {
                    }
                    str2 = null;
                    if (ke0.a(arrayList3)) {
                    }
                    g59Var = c59Var.e;
                    if (g59Var != null) {
                    }
                }
                break;
            case 20:
                q59 q59Var2 = (q59) this.c;
                n59 n59Var = (n59) this.b;
                Bitmap bitmap2 = (Bitmap) this.d;
                if (!n59Var.G && bitmap2 != null) {
                    n59Var.D = bitmap2;
                    q59Var2.invalidate();
                    break;
                }
                break;
            case 21:
                x66 x66Var = (x66) this.c;
                nf9 nf9Var = (nf9) this.b;
                String str7 = (String) this.d;
                if (x66Var != null) {
                    try {
                        if (((h76) x66Var).b.compareTo(w66.c) >= 0) {
                            nf9Var.a();
                            break;
                        }
                    } catch (s41 e2) {
                        Log.e("CarApp.Dispatch", "Serialization failure in ".concat(str7), e2);
                        return;
                    }
                }
                Log.w("CarApp.Dispatch", "Lifecycle is not at least created when dispatching " + nf9Var);
            case 22:
                IOnDoneCallback iOnDoneCallback = (IOnDoneCallback) this.c;
                String str8 = (String) this.b;
                try {
                    androidx.car.app.utils.e.d(str8.concat(" onSuccess"), new o98(iOnDoneCallback, ((nf9) this.d).a(), str8, b));
                    break;
                } catch (RuntimeException e3) {
                    androidx.car.app.utils.e.f(iOnDoneCallback, str8, e3);
                    knb.h(e3);
                    return;
                } catch (s41 e4) {
                    androidx.car.app.utils.e.f(iOnDoneCallback, str8, e4);
                    return;
                }
            case 23:
                yi9 yi9Var = (yi9) this.c;
                bi9 bi9Var = (bi9) this.b;
                yi9Var.r0(bi9Var, bi9Var.getContent(), false, (cy5) this.d);
                break;
            case 24:
                pi9 pi9Var = (pi9) this.c;
                TLObject tLObject4 = (TLObject) this.b;
                String str9 = (String) this.d;
                HashMap hashMap = pi9Var.n;
                HashMap hashMap2 = pi9Var.p;
                HashMap hashMap3 = pi9Var.o;
                ArrayList arrayList4 = pi9Var.i;
                ArrayList arrayList5 = pi9Var.h;
                ArrayList arrayList6 = pi9Var.g;
                int i8 = pi9Var.a;
                ArrayList arrayList7 = pi9Var.e;
                pi9Var.B = -1;
                if (tLObject4 instanceof TL_stars.resaleStarGifts) {
                    TL_stars.resaleStarGifts resalestargifts = (TL_stars.resaleStarGifts) tLObject4;
                    zg7.s1(i8).i4(resalestargifts.users, false);
                    zg7.s1(i8).b4(resalestargifts.chats, false);
                    if (TextUtils.isEmpty(str9)) {
                        arrayList7.clear();
                        pi9Var.v = 0;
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
                            if (q0b.y1(i8, tL_starGiftUnique) || ((pi9Var.x || pi9Var.y) && gy7.n(tL_starGiftUnique))) {
                                pi9Var.v++;
                            } else {
                                arrayList7.add(tL_starGiftUnique);
                            }
                        }
                        str9 = str10;
                    }
                    String str11 = str9;
                    pi9Var.f = Math.max(arrayList7.size(), resalestargifts.count - pi9Var.v);
                    pi9Var.A = arrayList7.size() >= pi9Var.f || TextUtils.isEmpty(resalestargifts.next_offset);
                    pi9Var.r = resalestargifts.next_offset;
                    pi9Var.z = false;
                    ArrayList<TL_stars.StarGiftAttribute> arrayList9 = resalestargifts.attributes;
                    if (arrayList9 != null && !arrayList9.isEmpty()) {
                        arrayList6.clear();
                        arrayList5.clear();
                        arrayList4.clear();
                        arrayList6.addAll(c3b.j(resalestargifts.attributes, TL_stars.starGiftAttributeModel.class));
                        arrayList5.addAll(c3b.j(resalestargifts.attributes, TL_stars.starGiftAttributeBackdrop.class));
                        arrayList4.addAll(c3b.j(resalestargifts.attributes, TL_stars.starGiftAttributePattern.class));
                        pi9Var.j = resalestargifts.attributes_hash;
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
                    qic qicVar2 = pi9Var.d;
                    if (qicVar2 != null) {
                        qicVar2.a(Boolean.valueOf(z2));
                        break;
                    }
                }
                break;
            case 25:
                rh5 rh5Var = (rh5) this.c;
                float[] fArr = (float[]) this.b;
                ck9 ck9Var = (ck9) this.d;
                mc9 mc9Var = rh5Var.j1;
                float w = ny6.w((mc9Var.computeVerticalScrollRange() - mc9Var.computeVerticalScrollExtent()) - mc9Var.computeVerticalScrollOffset(), ol.M(24.0f), 1.0f, 0.0f);
                if (fArr[0] != w) {
                    fArr[0] = w;
                    ck9Var.invalidate();
                    break;
                }
                break;
            case 26:
                yn9 yn9Var = (yn9) this.c;
                cy5 cy5Var2 = (cy5) this.b;
                hr9 hr9Var = (hr9) this.d;
                if (yn9Var.r4 == cy5Var2) {
                    yn9Var.r4 = null;
                    if (yn9Var.K3 && yn9Var.q4 == hr9Var && !hr9Var.I.isEmpty()) {
                        yn9Var.P2();
                        break;
                    }
                }
                break;
            case 27:
                yn9 yn9Var2 = (yn9) this.c;
                jl0 jl0Var = (jl0) this.b;
                jl0 jl0Var2 = (jl0) this.d;
                ArrayList arrayList11 = yn9Var2.x4;
                mn9 mn9Var = yn9Var2.v3;
                if (mn9Var != null && jl0Var != null && jl0Var2 != null) {
                    int indexOf = arrayList11.indexOf(jl0Var);
                    int indexOf2 = arrayList11.indexOf(jl0Var2);
                    if (indexOf >= 0 && indexOf2 >= 0) {
                        while (i5 < arrayList11.size()) {
                            jl0 jl0Var3 = (jl0) arrayList11.get(i5);
                            long j = jl0Var3.t;
                            if (j != 0) {
                                mn9Var.W(i5, wr9.l((TL_iv.RichText) yn9Var2.u3.get(Long.valueOf(j))));
                            } else {
                                mn9Var.W(i5, ur9.y(jl0Var3.b));
                            }
                            i5++;
                        }
                        mn9Var.h0(Math.min(indexOf, indexOf2), Math.max(indexOf, indexOf2));
                        break;
                    }
                }
                break;
            case 28:
                ((yn9) this.c).k5((jl0) this.b, (String) this.d);
                break;
            default:
                pr9 pr9Var = (pr9) this.c;
                jl0 jl0Var4 = (jl0) this.b;
                tr9 tr9Var = (tr9) this.d;
                rr9 rr9Var = pr9Var.a.E;
                if (rr9Var != null) {
                    ((in9) rr9Var).d(jl0Var4, tr9Var.a, tr9Var.b, tr9Var.c, tr9Var.d, tr9Var.e);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ bb8(wb8 wb8Var, TLRPC.TL_error tL_error, TLObject tLObject, boolean z) {
        this.a = (byte) 2;
        this.c = wb8Var;
        this.b = tL_error;
        this.d = tLObject;
    }

    public /* synthetic */ bb8(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = obj3;
    }
}
