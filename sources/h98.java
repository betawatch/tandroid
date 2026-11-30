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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h98 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ h98(o98 o98Var, j63 j63Var, TL_stories.StoryItem storyItem) {
        this.a = (byte) 1;
        this.c = o98Var;
        this.d = j63Var;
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
        v39 v39Var;
        String str;
        int i2;
        String str2;
        l39 l39Var;
        int i3;
        int i4;
        boolean z2;
        byte b = 4;
        ru1 ru1Var = null;
        int i5 = 0;
        switch (this.a) {
            case 0:
                m9b m9bVar = (m9b) this.c;
                TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) this.b;
                ngc ngcVar = (ngc) this.d;
                while (i5 < m9bVar.i.size()) {
                    a77 a77Var = (a77) m9bVar.i.get(i5);
                    if (a77Var != null && (storyItem = a77Var.l) != null && (messageMedia = storyItem.media) != null && (document = storyItem2.media.document) != null && (document2 = messageMedia.document) != null && document2.id == document.id) {
                        ngcVar.a(document2);
                        break;
                    } else {
                        i5++;
                    }
                }
                ngcVar.a(null);
                break;
            case 1:
                o98 o98Var = (o98) this.c;
                j63 j63Var = (j63) this.d;
                TL_stories.StoryItem storyItem3 = (TL_stories.StoryItem) this.b;
                t98 t98Var = o98Var.x;
                jj.P(t98Var.getContext(), null, j63Var, new u78((Object) o98Var, (Object) storyItem3, (Object) j63Var, (byte) 1));
                o98 o98Var2 = t98Var.j1;
                if (o98Var2 != null) {
                    o98Var2.a();
                    break;
                }
                break;
            case 2:
                ba8 ba8Var = (ba8) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.b;
                TLObject tLObject = (TLObject) this.d;
                if (tL_error == null) {
                    ba8Var.r1 = (TLRPC.TL_chatInviteExported) tLObject;
                    TLRPC.ChatFull N0 = ef7.s1(ba8Var.a).N0(ba8Var.p1);
                    if (N0 != null) {
                        N0.exported_invite = ba8Var.r1;
                    }
                    ba8Var.o1.setLink(ba8Var.r1.link);
                }
                ba8Var.q1 = false;
                break;
            case 3:
                PhotoViewer photoViewer = (PhotoViewer) this.c;
                Bitmap bitmap = (Bitmap) this.b;
                fd8 fd8Var = (fd8) this.d;
                Drawable[] drawableArr = PhotoViewer.e9;
                photoViewer.B4.f0(bitmap);
                photoViewer.s5.setUndoCutState(true);
                photoViewer.k2(true, true);
                hl.r(fd8Var);
                hl.e3(fd8Var, 800L);
                break;
            case 4:
                PhotoViewer photoViewer2 = (PhotoViewer) this.c;
                pp5 pp5Var = (pp5) this.b;
                String str3 = (String) this.d;
                Drawable[] drawableArr2 = PhotoViewer.e9;
                pp5Var.a();
                if (str3.equals(photoViewer2.B4.R)) {
                    photoViewer2.v4 = (byte) 2;
                    photoViewer2.w4 = str3;
                    break;
                }
                break;
            case 5:
                PhotoViewer photoViewer3 = (PhotoViewer) this.c;
                boolean[] zArr = (boolean[]) this.b;
                zd8 zd8Var = (zd8) this.d;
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
                    zd8Var.run();
                    break;
                }
                break;
            case 6:
                xf8 xf8Var = (xf8) this.c;
                xf8 xf8Var2 = (xf8) this.b;
                int[] iArr = (int[]) this.d;
                PhotoViewer photoViewer4 = xf8Var.d;
                if (photoViewer4.E != null && xf8Var2 == photoViewer4.D8) {
                    photoViewer4.D8 = null;
                    photoViewer4.w8 = iArr[5];
                    photoViewer4.o8 = iArr[4];
                    photoViewer4.p8 = iArr[7];
                    float f = photoViewer4.m8 / 8;
                    PhotoViewer photoViewer5 = xf8Var.d;
                    photoViewer4.x8 = (long) ((f * photoViewer5.o8) / 1000.0f);
                    boolean z3 = photoViewer5.q8;
                    PhotoViewer photoViewer6 = xf8Var.d;
                    if (z3) {
                        photoViewer6.h8 = iArr[8];
                        photoViewer6.S2();
                        if (xf8Var.d.e8 > xf8Var.d.f8 - 1) {
                            PhotoViewer photoViewer7 = xf8Var.d;
                            photoViewer7.e8 = photoViewer7.f8 - 1;
                        }
                        PhotoViewer photoViewer8 = xf8Var.d;
                        if (!photoViewer8.I4) {
                            hic hicVar = photoViewer8.k1;
                            boolean z4 = photoViewer8.f8 > 1;
                            PhotoViewer photoViewer9 = xf8Var.d;
                            hicVar.a(Math.min(photoViewer9.k8, xf8Var.d.l8), z4, photoViewer9.r);
                        }
                        if (g11.a) {
                            StringBuilder sb = new StringBuilder("compressionsCount = ");
                            sb.append(xf8Var.d.f8);
                            sb.append(" w = ");
                            sb.append(xf8Var.d.i8);
                            sb.append(" h = ");
                            sb.append(xf8Var.d.j8);
                            sb.append(" r = ");
                            b00.q(xf8Var.d.h8, sb);
                        }
                        xf8Var.d.U7.invalidate();
                    } else {
                        if (photoViewer6.I4) {
                            i = 0;
                        } else {
                            i = 0;
                            photoViewer6.k1.a(Math.min(photoViewer6.k8, xf8Var.d.l8), false, photoViewer6.r);
                        }
                        xf8Var.d.f8 = i;
                    }
                    xf8Var.d.P2();
                    xf8Var.d.J2();
                    break;
                }
                break;
            case 7:
                su suVar = (su) this.c;
                String str4 = (String) this.b;
                WebResourceRequest webResourceRequest = (WebResourceRequest) this.d;
                vf8 vf8Var = (vf8) suVar.b;
                try {
                    HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str4).openConnection();
                    httpURLConnection.setRequestMethod("POST");
                    for (Map.Entry<String, String> entry : webResourceRequest.getRequestHeaders().entrySet()) {
                        httpURLConnection.addRequestProperty(entry.getKey(), entry.getValue());
                    }
                    httpURLConnection.setDoOutput(true);
                    OutputStream outputStream = httpURLConnection.getOutputStream();
                    outputStream.write(new JSONObject().put("context", new JSONObject().put("client", new JSONObject().put("userAgent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/105.0.0.0 Safari/537.36,gzip(gfe)").put("clientName", "WEB").put("clientVersion", webResourceRequest.getRequestHeaders().get("X-Youtube-Client-Version")).put("osName", "Windows").put("osVersion", "10.0").put("originalUrl", "https://www.youtube.com/watch?v=" + vf8Var.x).put("platform", "DESKTOP"))).put("videoId", vf8Var.x).toString().getBytes("UTF-8"));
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
                                if (vf8Var.I == 0) {
                                    vf8Var.s = optString;
                                    break;
                                } else {
                                    vf8Var.g(optString);
                                    break;
                                }
                            }
                        } else {
                            byteArrayOutputStream.write(bArr, 0, read);
                        }
                    }
                } catch (Exception e) {
                    ed4.g(e, true);
                    return;
                }
                break;
            case 8:
                ul8 ul8Var = (ul8) this.c;
                cv1 cv1Var = (cv1) this.b;
                TLRPC.PollAnswer pollAnswer = (TLRPC.PollAnswer) this.d;
                a77 a77Var2 = ul8Var.I;
                byte[] bArr2 = pollAnswer.option;
                if (a77Var2 != null && (message = a77Var2.k) != null && (message.media instanceof TLRPC.TL_messageMediaPoll)) {
                    a77.B0(message);
                    ru1Var = new ru1();
                    ru1Var.a = a77Var2;
                    ru1Var.b = -1;
                    ru1Var.c = -1;
                    ru1Var.h = true;
                    ru1Var.e = bArr2;
                    ru1Var.f();
                }
                cv1Var.dc(a77Var2, ru1Var);
                ul8Var.b(false);
                break;
            case 9:
                gm8 gm8Var = (gm8) this.c;
                fm8 fm8Var = (fm8) this.b;
                TLObject tLObject2 = (TLObject) this.d;
                if (gm8Var.isShowing()) {
                    gm8Var.u1.remove(fm8Var);
                    if (tLObject2 != null) {
                        TLRPC.TL_messages_votesList tL_messages_votesList = (TLRPC.TL_messages_votesList) tLObject2;
                        ef7.s1(gm8Var.a).j4(tL_messages_votesList.users, false);
                        fm8Var.b.addAll(tL_messages_votesList.votes);
                        fm8Var.c = tL_messages_votesList.next_offset;
                        gm8Var.E0(null);
                        gm8Var.m1.X(true);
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
                    e31.e0(tL_error2);
                    break;
                } else if (!(tLObject3 instanceof TLRPC.TL_boolTrue)) {
                    irb.y(null, 2131743526, e31.b0(premiumPreviewFragment), null);
                    break;
                }
                break;
            case 11:
                ProfileActivity profileActivity = (ProfileActivity) this.c;
                String str5 = (String) this.b;
                String str6 = (String) this.d;
                RectF rectF = ProfileActivity.Z6;
                if (hl.g(str5)) {
                    e31.b0(profileActivity).i(str6).j();
                    break;
                }
                break;
            case 12:
                ProfileActivity profileActivity2 = (ProfileActivity) this.c;
                sq1 sq1Var = (sq1) this.b;
                cv1 cv1Var2 = (cv1) this.d;
                RectF rectF2 = ProfileActivity.Z6;
                i82 i82Var = sq1Var.e;
                ViewGroup viewGroup = (ViewGroup) cv1Var2.fragmentView;
                RectF rectF3 = xmc.h;
                xmc.c(i82Var, viewGroup, rectF3);
                profileActivity2.k6 = rectF3.left;
                profileActivity2.V1();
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
                        if (gd2.T(profileActivity3.F2)) {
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
                            tL_chatParticipant.inviter_id = wec.h(profileActivity3.getAccountInstance().a).n;
                            profileActivity3.v2.participants.participants.add(tL_chatParticipant);
                        }
                        profileActivity3.v2.participants_count++;
                        profileActivity3.getMessagesController().i4(user, false, false);
                    }
                }
                profileActivity3.Y3(true, false);
                break;
            case 14:
                e31.D((yf1) this.c, (TLRPC.User) this.b, ((TLRPC.Chat) this.d).title).j();
                break;
            case 15:
                wja wjaVar = (wja) this.c;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.b;
                e eVar = (e) this.d;
                wjaVar.I = -1;
                if (tL_error3 != null) {
                    e31.b0(eVar).g0(tL_error3, false);
                    break;
                }
                break;
            case 16:
                px8 px8Var = (px8) this.c;
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) this.b;
                jw5 jw5Var = (jw5) this.d;
                wja wjaVar2 = px8Var.a;
                wjaVar2.e.k(px8Var.e.d, savedStarGift);
                jw5Var.v();
                wjaVar2.o();
                TL_stars.TL_starGiftCollection c = wjaVar2.e.c(px8Var.e.d);
                if (c != null) {
                    e31.b0(wjaVar2.a).R(savedStarGift.gift.getDocument(), hl.T2(xd6.a0(null, null, 2131749987, sya.u1(savedStarGift.gift), c.title))).j();
                    break;
                }
                break;
            case 17:
                px8 px8Var2 = (px8) this.c;
                TL_stars.SavedStarGift savedStarGift2 = (TL_stars.SavedStarGift) this.b;
                kz4 kz4Var = (kz4) this.d;
                if (px8Var2.d || !savedStarGift2.pinned_to_top || savedStarGift2.unsaved) {
                    z = true;
                } else {
                    z = true;
                    kz4Var.d(false, true);
                    px8Var2.e.q(savedStarGift2, false, false);
                }
                savedStarGift2.unsaved ^= z;
                kz4Var.i(savedStarGift2, z, px8Var2.d);
                px8Var2.a.e.m(savedStarGift2, savedStarGift2.unsaved);
                TL_stars.saveStarGift savestargift = new TL_stars.saveStarGift();
                savestargift.stargift = px8Var2.e.h(savedStarGift2);
                savestargift.unsave = savedStarGift2.unsaved;
                ConnectionsManager.getInstance(px8Var2.b).sendRequest(savestargift, null);
                break;
            case 18:
                hz8 hz8Var = (hz8) this.c;
                hz8Var.V = new bz8((e) this.b, (TL_wallet.card) this.d, (byte) 0);
                hz8Var.dismiss();
                break;
            case 19:
                h39 h39Var = (h39) this.c;
                e29 e29Var = (e29) this.b;
                ArrayList<TLRPC.TL_shareThemeBackdropOption> arrayList2 = (ArrayList) this.d;
                TLRPC.TL_shareThemeBackdrops tL_shareThemeBackdrops = e29Var.b;
                ArrayList<TLRPC.TL_shareThemeBackdropOption> arrayList3 = tL_shareThemeBackdrops != null ? tL_shareThemeBackdrops.backdrops : null;
                if (arrayList3 != null && arrayList3 != arrayList2 && (v39Var = h39Var.d) != null && !h39Var.isFinished) {
                    t39 t39Var = v39Var.n;
                    if (t39Var != null && t39Var.a == 0 && (i4 = t39Var.f) >= 0) {
                        String[] strArr = nd0.a;
                        if (i4 < strArr.length) {
                            str = strArr[i4];
                            i2 = v39Var.N7;
                            if (i2 >= 0) {
                                String[] strArr2 = nd0.a;
                                if (i2 < strArr2.length) {
                                    str2 = strArr2[i2];
                                    if (nd0.a(arrayList3)) {
                                        if (str2 != null) {
                                            i3 = 0;
                                            while (true) {
                                                String[] strArr3 = nd0.a;
                                                if (i3 < strArr3.length) {
                                                    if (!str2.equals(strArr3[i3])) {
                                                        i3++;
                                                    }
                                                }
                                            }
                                        }
                                        i3 = v39.G9;
                                        v39Var.N7 = i3;
                                        if (str != null) {
                                            if (v39Var.r != null) {
                                                v39Var.r = null;
                                                v39Var.s = 1.0f;
                                            }
                                            int i7 = 0;
                                            while (true) {
                                                String[] strArr4 = nd0.a;
                                                if (i7 >= strArr4.length) {
                                                    i7 = v39.G9;
                                                } else if (!str.equals(strArr4[i7])) {
                                                    i7++;
                                                }
                                            }
                                            v39Var.n = v39.t(i7);
                                            d39 d39Var = v39Var.c;
                                            if (d39Var != null) {
                                                ((h39) d39Var.b).Y();
                                            }
                                        }
                                        v39Var.invalidate();
                                    }
                                    l39Var = h39Var.e;
                                    if (l39Var != null && !l39Var.F) {
                                        if (l39Var.E) {
                                            l39Var.j();
                                            break;
                                        } else if (!l39Var.y) {
                                            TLRPC.ShareTheme shareTheme = l39Var.I;
                                            if ((shareTheme instanceof TLRPC.TL_shareThemeEmojiBackdrop) && (((TLRPC.TL_shareThemeEmojiBackdrop) shareTheme).flags & 1) != 0) {
                                                l39Var.a(shareTheme);
                                                break;
                                            }
                                        }
                                    }
                                }
                            }
                            str2 = null;
                            if (nd0.a(arrayList3)) {
                            }
                            l39Var = h39Var.e;
                            if (l39Var != null) {
                            }
                        }
                    }
                    str = null;
                    i2 = v39Var.N7;
                    if (i2 >= 0) {
                    }
                    str2 = null;
                    if (nd0.a(arrayList3)) {
                    }
                    l39Var = h39Var.e;
                    if (l39Var != null) {
                    }
                }
                break;
            case 20:
                v39 v39Var2 = (v39) this.c;
                s39 s39Var = (s39) this.b;
                Bitmap bitmap2 = (Bitmap) this.d;
                if (!s39Var.G && bitmap2 != null) {
                    s39Var.D = bitmap2;
                    v39Var2.invalidate();
                    break;
                }
                break;
            case 21:
                f56 f56Var = (f56) this.c;
                sd9 sd9Var = (sd9) this.b;
                String str7 = (String) this.d;
                if (f56Var != null) {
                    try {
                        if (((p56) f56Var).b.compareTo(e56.c) >= 0) {
                            sd9Var.a();
                            break;
                        }
                    } catch (v31 e2) {
                        Log.e("CarApp.Dispatch", "Serialization failure in ".concat(str7), e2);
                        return;
                    }
                }
                Log.w("CarApp.Dispatch", "Lifecycle is not at least created when dispatching " + sd9Var);
            case 22:
                IOnDoneCallback iOnDoneCallback = (IOnDoneCallback) this.c;
                String str8 = (String) this.b;
                try {
                    androidx.car.app.utils.e.d(str8.concat(" onSuccess"), new u78(iOnDoneCallback, ((sd9) this.d).a(), str8, b));
                    break;
                } catch (RuntimeException e3) {
                    androidx.car.app.utils.e.f(iOnDoneCallback, str8, e3);
                    llb.h(e3);
                    return;
                } catch (v31 e4) {
                    androidx.car.app.utils.e.f(iOnDoneCallback, str8, e4);
                    return;
                }
            case 23:
                eh9 eh9Var = (eh9) this.c;
                hg9 hg9Var = (hg9) this.b;
                eh9Var.q0(hg9Var, hg9Var.getContent(), false, (jw5) this.d);
                break;
            case 24:
                vg9 vg9Var = (vg9) this.c;
                TLObject tLObject4 = (TLObject) this.b;
                String str9 = (String) this.d;
                HashMap hashMap = vg9Var.n;
                HashMap hashMap2 = vg9Var.p;
                HashMap hashMap3 = vg9Var.o;
                ArrayList arrayList4 = vg9Var.i;
                ArrayList arrayList5 = vg9Var.h;
                ArrayList arrayList6 = vg9Var.g;
                int i8 = vg9Var.a;
                ArrayList arrayList7 = vg9Var.e;
                vg9Var.B = -1;
                if (tLObject4 instanceof TL_stars.resaleStarGifts) {
                    TL_stars.resaleStarGifts resalestargifts = (TL_stars.resaleStarGifts) tLObject4;
                    ef7.s1(i8).j4(resalestargifts.users, false);
                    ef7.s1(i8).c4(resalestargifts.chats, false);
                    if (TextUtils.isEmpty(str9)) {
                        arrayList7.clear();
                        vg9Var.v = 0;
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
                            if (sya.E1(i8, tL_starGiftUnique) || ((vg9Var.x || vg9Var.y) && lw7.n(tL_starGiftUnique))) {
                                vg9Var.v++;
                            } else {
                                arrayList7.add(tL_starGiftUnique);
                            }
                        }
                        str9 = str10;
                    }
                    String str11 = str9;
                    vg9Var.f = Math.max(arrayList7.size(), resalestargifts.count - vg9Var.v);
                    vg9Var.A = arrayList7.size() >= vg9Var.f || TextUtils.isEmpty(resalestargifts.next_offset);
                    vg9Var.r = resalestargifts.next_offset;
                    vg9Var.z = false;
                    ArrayList<TL_stars.StarGiftAttribute> arrayList9 = resalestargifts.attributes;
                    if (arrayList9 != null && !arrayList9.isEmpty()) {
                        arrayList6.clear();
                        arrayList5.clear();
                        arrayList4.clear();
                        arrayList6.addAll(e1b.j(resalestargifts.attributes, TL_stars.starGiftAttributeModel.class));
                        arrayList5.addAll(e1b.j(resalestargifts.attributes, TL_stars.starGiftAttributeBackdrop.class));
                        arrayList4.addAll(e1b.j(resalestargifts.attributes, TL_stars.starGiftAttributePattern.class));
                        vg9Var.j = resalestargifts.attributes_hash;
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
                    ngc ngcVar2 = vg9Var.d;
                    if (ngcVar2 != null) {
                        ngcVar2.a(Boolean.valueOf(z2));
                        break;
                    }
                }
                break;
            case 25:
                zf5 zf5Var = (zf5) this.c;
                float[] fArr = (float[]) this.b;
                ii9 ii9Var = (ii9) this.d;
                ra9 ra9Var = zf5Var.n1;
                float x = uv6.x((ra9Var.computeVerticalScrollRange() - ra9Var.computeVerticalScrollExtent()) - ra9Var.computeVerticalScrollOffset(), hl.M(24.0f), 1.0f, 0.0f);
                if (fArr[0] != x) {
                    fArr[0] = x;
                    ii9Var.invalidate();
                    break;
                }
                break;
            case 26:
                em9 em9Var = (em9) this.c;
                jw5 jw5Var2 = (jw5) this.b;
                np9 np9Var = (np9) this.d;
                if (em9Var.r4 == jw5Var2) {
                    em9Var.r4 = null;
                    if (em9Var.K3 && em9Var.q4 == np9Var && !np9Var.I.isEmpty()) {
                        em9Var.L2();
                        break;
                    }
                }
                break;
            case 27:
                em9 em9Var2 = (em9) this.c;
                mk0 mk0Var = (mk0) this.b;
                mk0 mk0Var2 = (mk0) this.d;
                ArrayList arrayList11 = em9Var2.x4;
                sl9 sl9Var = em9Var2.v3;
                if (sl9Var != null && mk0Var != null && mk0Var2 != null) {
                    int indexOf = arrayList11.indexOf(mk0Var);
                    int indexOf2 = arrayList11.indexOf(mk0Var2);
                    if (indexOf >= 0 && indexOf2 >= 0) {
                        while (i5 < arrayList11.size()) {
                            mk0 mk0Var3 = (mk0) arrayList11.get(i5);
                            long j = mk0Var3.t;
                            if (j != 0) {
                                sl9Var.W(i5, cq9.l((TL_iv.RichText) em9Var2.u3.get(Long.valueOf(j))));
                            } else {
                                sl9Var.W(i5, aq9.y(mk0Var3.b));
                            }
                            i5++;
                        }
                        sl9Var.h0(Math.min(indexOf, indexOf2), Math.max(indexOf, indexOf2));
                        break;
                    }
                }
                break;
            case 28:
                ((em9) this.c).g5((mk0) this.b, (String) this.d);
                break;
            default:
                vp9 vp9Var = (vp9) this.c;
                mk0 mk0Var4 = (mk0) this.b;
                zp9 zp9Var = (zp9) this.d;
                xp9 xp9Var = vp9Var.a.E;
                if (xp9Var != null) {
                    ((ol9) xp9Var).d(mk0Var4, zp9Var.a, zp9Var.b, zp9Var.c, zp9Var.d, zp9Var.e);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ h98(ba8 ba8Var, TLRPC.TL_error tL_error, TLObject tLObject, boolean z) {
        this.a = (byte) 2;
        this.c = ba8Var;
        this.b = tL_error;
        this.d = tLObject;
    }

    public /* synthetic */ h98(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = obj3;
    }
}
