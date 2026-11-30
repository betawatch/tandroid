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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a88 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ a88(h88 h88Var, g63 g63Var, TL_stories.StoryItem storyItem) {
        this.a = (byte) 1;
        this.c = h88Var;
        this.d = g63Var;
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
        n29 n29Var;
        String str;
        int i2;
        String str2;
        d29 d29Var;
        int i3;
        int i4;
        boolean z2;
        byte b = 4;
        ru1 ru1Var = null;
        int i5 = 0;
        switch (this.a) {
            case 0:
                f8b f8bVar = (f8b) this.c;
                TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) this.b;
                gfc gfcVar = (gfc) this.d;
                while (i5 < f8bVar.i.size()) {
                    y57 y57Var = (y57) f8bVar.i.get(i5);
                    if (y57Var != null && (storyItem = y57Var.l) != null && (messageMedia = storyItem.media) != null && (document = storyItem2.media.document) != null && (document2 = messageMedia.document) != null && document2.id == document.id) {
                        gfcVar.a(document2);
                        break;
                    } else {
                        i5++;
                    }
                }
                gfcVar.a(null);
                break;
            case 1:
                h88 h88Var = (h88) this.c;
                g63 g63Var = (g63) this.d;
                TL_stories.StoryItem storyItem3 = (TL_stories.StoryItem) this.b;
                m88 m88Var = h88Var.x;
                ij.P(m88Var.getContext(), null, g63Var, new n68((Object) h88Var, (Object) storyItem3, (Object) g63Var, (byte) 1));
                h88 h88Var2 = m88Var.d1;
                if (h88Var2 != null) {
                    h88Var2.a();
                    break;
                }
                break;
            case 2:
                u88 u88Var = (u88) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.b;
                TLObject tLObject = (TLObject) this.d;
                if (tL_error == null) {
                    u88Var.r1 = (TLRPC.TL_chatInviteExported) tLObject;
                    TLRPC.ChatFull N0 = ce7.s1(u88Var.a).N0(u88Var.p1);
                    if (N0 != null) {
                        N0.exported_invite = u88Var.r1;
                    }
                    u88Var.o1.setLink(u88Var.r1.link);
                }
                u88Var.q1 = false;
                break;
            case 3:
                PhotoViewer photoViewer = (PhotoViewer) this.c;
                Bitmap bitmap = (Bitmap) this.b;
                yb8 yb8Var = (yb8) this.d;
                Drawable[] drawableArr = PhotoViewer.d9;
                photoViewer.B4.f0(bitmap);
                photoViewer.s5.setUndoCutState(true);
                photoViewer.k2(true, true);
                gl.r(yb8Var);
                gl.e3(yb8Var, 800L);
                break;
            case 4:
                PhotoViewer photoViewer2 = (PhotoViewer) this.c;
                lo5 lo5Var = (lo5) this.b;
                String str3 = (String) this.d;
                Drawable[] drawableArr2 = PhotoViewer.d9;
                lo5Var.a();
                if (str3.equals(photoViewer2.B4.R)) {
                    photoViewer2.v4 = (byte) 2;
                    photoViewer2.w4 = str3;
                    break;
                }
                break;
            case 5:
                PhotoViewer photoViewer3 = (PhotoViewer) this.c;
                boolean[] zArr = (boolean[]) this.b;
                rc8 rc8Var = (rc8) this.d;
                Drawable[] drawableArr3 = PhotoViewer.d9;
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
                    rc8Var.run();
                    break;
                }
                break;
            case 6:
                pe8 pe8Var = (pe8) this.c;
                pe8 pe8Var2 = (pe8) this.b;
                int[] iArr = (int[]) this.d;
                PhotoViewer photoViewer4 = pe8Var.d;
                if (photoViewer4.E != null && pe8Var2 == photoViewer4.C8) {
                    photoViewer4.C8 = null;
                    photoViewer4.v8 = iArr[5];
                    photoViewer4.n8 = iArr[4];
                    photoViewer4.o8 = iArr[7];
                    float f = photoViewer4.l8 / 8;
                    PhotoViewer photoViewer5 = pe8Var.d;
                    photoViewer4.w8 = (long) ((f * photoViewer5.n8) / 1000.0f);
                    boolean z3 = photoViewer5.p8;
                    PhotoViewer photoViewer6 = pe8Var.d;
                    if (z3) {
                        photoViewer6.g8 = iArr[8];
                        photoViewer6.S2();
                        if (pe8Var.d.d8 > pe8Var.d.e8 - 1) {
                            PhotoViewer photoViewer7 = pe8Var.d;
                            photoViewer7.d8 = photoViewer7.e8 - 1;
                        }
                        PhotoViewer photoViewer8 = pe8Var.d;
                        if (!photoViewer8.I4) {
                            zgc zgcVar = photoViewer8.k1;
                            boolean z4 = photoViewer8.e8 > 1;
                            PhotoViewer photoViewer9 = pe8Var.d;
                            zgcVar.a(Math.min(photoViewer9.j8, pe8Var.d.k8), z4, photoViewer9.r);
                        }
                        if (g11.a) {
                            StringBuilder sb = new StringBuilder("compressionsCount = ");
                            sb.append(pe8Var.d.e8);
                            sb.append(" w = ");
                            sb.append(pe8Var.d.h8);
                            sb.append(" h = ");
                            sb.append(pe8Var.d.i8);
                            sb.append(" r = ");
                            b00.q(pe8Var.d.g8, sb);
                        }
                        pe8Var.d.T7.invalidate();
                    } else {
                        if (photoViewer6.I4) {
                            i = 0;
                        } else {
                            i = 0;
                            photoViewer6.k1.a(Math.min(photoViewer6.j8, pe8Var.d.k8), false, photoViewer6.r);
                        }
                        pe8Var.d.e8 = i;
                    }
                    pe8Var.d.P2();
                    pe8Var.d.J2();
                    break;
                }
                break;
            case 7:
                su suVar = (su) this.c;
                String str4 = (String) this.b;
                WebResourceRequest webResourceRequest = (WebResourceRequest) this.d;
                ne8 ne8Var = (ne8) suVar.b;
                try {
                    HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str4).openConnection();
                    httpURLConnection.setRequestMethod("POST");
                    for (Map.Entry<String, String> entry : webResourceRequest.getRequestHeaders().entrySet()) {
                        httpURLConnection.addRequestProperty(entry.getKey(), entry.getValue());
                    }
                    httpURLConnection.setDoOutput(true);
                    OutputStream outputStream = httpURLConnection.getOutputStream();
                    outputStream.write(new JSONObject().put("context", new JSONObject().put("client", new JSONObject().put("userAgent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/105.0.0.0 Safari/537.36,gzip(gfe)").put("clientName", "WEB").put("clientVersion", webResourceRequest.getRequestHeaders().get("X-Youtube-Client-Version")).put("osName", "Windows").put("osVersion", "10.0").put("originalUrl", "https://www.youtube.com/watch?v=" + ne8Var.x).put("platform", "DESKTOP"))).put("videoId", ne8Var.x).toString().getBytes("UTF-8"));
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
                                if (ne8Var.I == 0) {
                                    ne8Var.s = optString;
                                    break;
                                } else {
                                    ne8Var.g(optString);
                                    break;
                                }
                            }
                        } else {
                            byteArrayOutputStream.write(bArr, 0, read);
                        }
                    }
                } catch (Exception e) {
                    yc4.g(e, true);
                    return;
                }
                break;
            case 8:
                lk8 lk8Var = (lk8) this.c;
                cv1 cv1Var = (cv1) this.b;
                TLRPC.PollAnswer pollAnswer = (TLRPC.PollAnswer) this.d;
                y57 y57Var2 = lk8Var.I;
                byte[] bArr2 = pollAnswer.option;
                if (y57Var2 != null && (message = y57Var2.k) != null && (message.media instanceof TLRPC.TL_messageMediaPoll)) {
                    y57.B0(message);
                    ru1Var = new ru1();
                    ru1Var.a = y57Var2;
                    ru1Var.b = -1;
                    ru1Var.c = -1;
                    ru1Var.h = true;
                    ru1Var.e = bArr2;
                    ru1Var.f();
                }
                cv1Var.dc(y57Var2, ru1Var);
                lk8Var.b(false);
                break;
            case 9:
                wk8 wk8Var = (wk8) this.c;
                vk8 vk8Var = (vk8) this.b;
                TLObject tLObject2 = (TLObject) this.d;
                if (wk8Var.isShowing()) {
                    wk8Var.u1.remove(vk8Var);
                    if (tLObject2 != null) {
                        TLRPC.TL_messages_votesList tL_messages_votesList = (TLRPC.TL_messages_votesList) tLObject2;
                        ce7.s1(wk8Var.a).j4(tL_messages_votesList.users, false);
                        vk8Var.b.addAll(tL_messages_votesList.votes);
                        vk8Var.c = tL_messages_votesList.next_offset;
                        wk8Var.E0(null);
                        wk8Var.m1.X(true);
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
                    mqb.x(null, 2131743526, e31.b0(premiumPreviewFragment), null);
                    break;
                }
                break;
            case 11:
                ProfileActivity profileActivity = (ProfileActivity) this.c;
                String str5 = (String) this.b;
                String str6 = (String) this.d;
                RectF rectF = ProfileActivity.Z6;
                if (gl.g(str5)) {
                    e31.b0(profileActivity).i(str6).j();
                    break;
                }
                break;
            case 12:
                ProfileActivity profileActivity2 = (ProfileActivity) this.c;
                sq1 sq1Var = (sq1) this.b;
                cv1 cv1Var2 = (cv1) this.d;
                RectF rectF2 = ProfileActivity.Z6;
                h82 h82Var = sq1Var.e;
                ViewGroup viewGroup = (ViewGroup) cv1Var2.fragmentView;
                RectF rectF3 = plc.h;
                plc.c(h82Var, viewGroup, rectF3);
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
                        if (fd2.T(profileActivity3.F2)) {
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
                            tL_chatParticipant.inviter_id = pdc.h(profileActivity3.getAccountInstance().a).n;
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
                pia piaVar = (pia) this.c;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.b;
                e eVar = (e) this.d;
                piaVar.I = -1;
                if (tL_error3 != null) {
                    e31.b0(eVar).g0(tL_error3, false);
                    break;
                }
                break;
            case 16:
                gw8 gw8Var = (gw8) this.c;
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) this.b;
                gv5 gv5Var = (gv5) this.d;
                pia piaVar2 = gw8Var.a;
                piaVar2.e.k(gw8Var.e.d, savedStarGift);
                gv5Var.v();
                piaVar2.o();
                TL_stars.TL_starGiftCollection c = piaVar2.e.c(gw8Var.e.d);
                if (c != null) {
                    e31.b0(piaVar2.a).R(savedStarGift.gift.getDocument(), gl.T2(sc6.a0(null, null, 2131749987, kxa.u1(savedStarGift.gift), c.title))).j();
                    break;
                }
                break;
            case 17:
                gw8 gw8Var2 = (gw8) this.c;
                TL_stars.SavedStarGift savedStarGift2 = (TL_stars.SavedStarGift) this.b;
                py4 py4Var = (py4) this.d;
                if (gw8Var2.d || !savedStarGift2.pinned_to_top || savedStarGift2.unsaved) {
                    z = true;
                } else {
                    z = true;
                    py4Var.d(false, true);
                    gw8Var2.e.q(savedStarGift2, false, false);
                }
                savedStarGift2.unsaved ^= z;
                py4Var.i(savedStarGift2, z, gw8Var2.d);
                gw8Var2.a.e.m(savedStarGift2, savedStarGift2.unsaved);
                TL_stars.saveStarGift savestargift = new TL_stars.saveStarGift();
                savestargift.stargift = gw8Var2.e.h(savedStarGift2);
                savestargift.unsave = savedStarGift2.unsaved;
                ConnectionsManager.getInstance(gw8Var2.b).sendRequest(savestargift, null);
                break;
            case 18:
                yx8 yx8Var = (yx8) this.c;
                yx8Var.V = new sx8((e) this.b, (TL_wallet.card) this.d, (byte) 0);
                yx8Var.dismiss();
                break;
            case 19:
                z19 z19Var = (z19) this.c;
                x09 x09Var = (x09) this.b;
                ArrayList<TLRPC.TL_shareThemeBackdropOption> arrayList2 = (ArrayList) this.d;
                TLRPC.TL_shareThemeBackdrops tL_shareThemeBackdrops = x09Var.b;
                ArrayList<TLRPC.TL_shareThemeBackdropOption> arrayList3 = tL_shareThemeBackdrops != null ? tL_shareThemeBackdrops.backdrops : null;
                if (arrayList3 != null && arrayList3 != arrayList2 && (n29Var = z19Var.d) != null && !z19Var.isFinished) {
                    l29 l29Var = n29Var.n;
                    if (l29Var != null && l29Var.a == 0 && (i4 = l29Var.f) >= 0) {
                        String[] strArr = nd0.a;
                        if (i4 < strArr.length) {
                            str = strArr[i4];
                            i2 = n29Var.N7;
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
                                        i3 = n29.G9;
                                        n29Var.N7 = i3;
                                        if (str != null) {
                                            if (n29Var.r != null) {
                                                n29Var.r = null;
                                                n29Var.s = 1.0f;
                                            }
                                            int i7 = 0;
                                            while (true) {
                                                String[] strArr4 = nd0.a;
                                                if (i7 >= strArr4.length) {
                                                    i7 = n29.G9;
                                                } else if (!str.equals(strArr4[i7])) {
                                                    i7++;
                                                }
                                            }
                                            n29Var.n = n29.t(i7);
                                            e44 e44Var = n29Var.c;
                                            if (e44Var != null) {
                                                ((z19) e44Var.b).X();
                                            }
                                        }
                                        n29Var.invalidate();
                                    }
                                    d29Var = z19Var.e;
                                    if (d29Var != null && !d29Var.F) {
                                        if (d29Var.E) {
                                            d29Var.j();
                                            break;
                                        } else if (!d29Var.y) {
                                            TLRPC.ShareTheme shareTheme = d29Var.I;
                                            if ((shareTheme instanceof TLRPC.TL_shareThemeEmojiBackdrop) && (((TLRPC.TL_shareThemeEmojiBackdrop) shareTheme).flags & 1) != 0) {
                                                d29Var.a(shareTheme);
                                                break;
                                            }
                                        }
                                    }
                                }
                            }
                            str2 = null;
                            if (nd0.a(arrayList3)) {
                            }
                            d29Var = z19Var.e;
                            if (d29Var != null) {
                            }
                        }
                    }
                    str = null;
                    i2 = n29Var.N7;
                    if (i2 >= 0) {
                    }
                    str2 = null;
                    if (nd0.a(arrayList3)) {
                    }
                    d29Var = z19Var.e;
                    if (d29Var != null) {
                    }
                }
                break;
            case 20:
                n29 n29Var2 = (n29) this.c;
                k29 k29Var = (k29) this.b;
                Bitmap bitmap2 = (Bitmap) this.d;
                if (!k29Var.G && bitmap2 != null) {
                    k29Var.D = bitmap2;
                    n29Var2.invalidate();
                    break;
                }
                break;
            case 21:
                c46 c46Var = (c46) this.c;
                lc9 lc9Var = (lc9) this.b;
                String str7 = (String) this.d;
                if (c46Var != null) {
                    try {
                        if (((m46) c46Var).b.compareTo(b46.c) >= 0) {
                            lc9Var.a();
                            break;
                        }
                    } catch (v31 e2) {
                        Log.e("CarApp.Dispatch", "Serialization failure in ".concat(str7), e2);
                        return;
                    }
                }
                Log.w("CarApp.Dispatch", "Lifecycle is not at least created when dispatching " + lc9Var);
            case 22:
                IOnDoneCallback iOnDoneCallback = (IOnDoneCallback) this.c;
                String str8 = (String) this.b;
                try {
                    androidx.car.app.utils.e.d(str8.concat(" onSuccess"), new n68(iOnDoneCallback, ((lc9) this.d).a(), str8, b));
                    break;
                } catch (RuntimeException e3) {
                    androidx.car.app.utils.e.f(iOnDoneCallback, str8, e3);
                    wtb.m(e3);
                    return;
                } catch (v31 e4) {
                    androidx.car.app.utils.e.f(iOnDoneCallback, str8, e4);
                    return;
                }
            case 23:
                xf9 xf9Var = (xf9) this.c;
                af9 af9Var = (af9) this.b;
                xf9Var.p0(af9Var, af9Var.getContent(), false, (gv5) this.d);
                break;
            case 24:
                of9 of9Var = (of9) this.c;
                TLObject tLObject4 = (TLObject) this.b;
                String str9 = (String) this.d;
                HashMap hashMap = of9Var.n;
                HashMap hashMap2 = of9Var.p;
                HashMap hashMap3 = of9Var.o;
                ArrayList arrayList4 = of9Var.i;
                ArrayList arrayList5 = of9Var.h;
                ArrayList arrayList6 = of9Var.g;
                int i8 = of9Var.a;
                ArrayList arrayList7 = of9Var.e;
                of9Var.B = -1;
                if (tLObject4 instanceof TL_stars.resaleStarGifts) {
                    TL_stars.resaleStarGifts resalestargifts = (TL_stars.resaleStarGifts) tLObject4;
                    ce7.s1(i8).j4(resalestargifts.users, false);
                    ce7.s1(i8).c4(resalestargifts.chats, false);
                    if (TextUtils.isEmpty(str9)) {
                        arrayList7.clear();
                        of9Var.v = 0;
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
                            if (kxa.E1(i8, tL_starGiftUnique) || ((of9Var.x || of9Var.y) && ev7.n(tL_starGiftUnique))) {
                                of9Var.v++;
                            } else {
                                arrayList7.add(tL_starGiftUnique);
                            }
                        }
                        str9 = str10;
                    }
                    String str11 = str9;
                    of9Var.f = Math.max(arrayList7.size(), resalestargifts.count - of9Var.v);
                    of9Var.A = arrayList7.size() >= of9Var.f || TextUtils.isEmpty(resalestargifts.next_offset);
                    of9Var.r = resalestargifts.next_offset;
                    of9Var.z = false;
                    ArrayList<TL_stars.StarGiftAttribute> arrayList9 = resalestargifts.attributes;
                    if (arrayList9 != null && !arrayList9.isEmpty()) {
                        arrayList6.clear();
                        arrayList5.clear();
                        arrayList4.clear();
                        arrayList6.addAll(wza.j(resalestargifts.attributes, TL_stars.starGiftAttributeModel.class));
                        arrayList5.addAll(wza.j(resalestargifts.attributes, TL_stars.starGiftAttributeBackdrop.class));
                        arrayList4.addAll(wza.j(resalestargifts.attributes, TL_stars.starGiftAttributePattern.class));
                        of9Var.j = resalestargifts.attributes_hash;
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
                    gfc gfcVar2 = of9Var.d;
                    if (gfcVar2 != null) {
                        gfcVar2.a(Boolean.valueOf(z2));
                        break;
                    }
                }
                break;
            case 25:
                ve5 ve5Var = (ve5) this.c;
                float[] fArr = (float[]) this.b;
                bh9 bh9Var = (bh9) this.d;
                l99 l99Var = ve5Var.n1;
                float w = uv6.w((l99Var.computeVerticalScrollRange() - l99Var.computeVerticalScrollExtent()) - l99Var.computeVerticalScrollOffset(), gl.M(24.0f), 1.0f, 0.0f);
                if (fArr[0] != w) {
                    fArr[0] = w;
                    bh9Var.invalidate();
                    break;
                }
                break;
            case 26:
                xk9 xk9Var = (xk9) this.c;
                gv5 gv5Var2 = (gv5) this.b;
                fo9 fo9Var = (fo9) this.d;
                if (xk9Var.r4 == gv5Var2) {
                    xk9Var.r4 = null;
                    if (xk9Var.K3 && xk9Var.q4 == fo9Var && !fo9Var.I.isEmpty()) {
                        xk9Var.L2();
                        break;
                    }
                }
                break;
            case 27:
                xk9 xk9Var2 = (xk9) this.c;
                mk0 mk0Var = (mk0) this.b;
                mk0 mk0Var2 = (mk0) this.d;
                ArrayList arrayList11 = xk9Var2.x4;
                lk9 lk9Var = xk9Var2.v3;
                if (lk9Var != null && mk0Var != null && mk0Var2 != null) {
                    int indexOf = arrayList11.indexOf(mk0Var);
                    int indexOf2 = arrayList11.indexOf(mk0Var2);
                    if (indexOf >= 0 && indexOf2 >= 0) {
                        while (i5 < arrayList11.size()) {
                            mk0 mk0Var3 = (mk0) arrayList11.get(i5);
                            long j = mk0Var3.t;
                            if (j != 0) {
                                lk9Var.W(i5, uo9.l((TL_iv.RichText) xk9Var2.u3.get(Long.valueOf(j))));
                            } else {
                                lk9Var.W(i5, so9.y(mk0Var3.b));
                            }
                            i5++;
                        }
                        lk9Var.h0(Math.min(indexOf, indexOf2), Math.max(indexOf, indexOf2));
                        break;
                    }
                }
                break;
            case 28:
                ((xk9) this.c).g5((mk0) this.b, (String) this.d);
                break;
            default:
                no9 no9Var = (no9) this.c;
                mk0 mk0Var4 = (mk0) this.b;
                ro9 ro9Var = (ro9) this.d;
                po9 po9Var = no9Var.a.E;
                if (po9Var != null) {
                    ((hk9) po9Var).d(mk0Var4, ro9Var.a, ro9Var.b, ro9Var.c, ro9Var.d, ro9Var.e);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ a88(u88 u88Var, TLRPC.TL_error tL_error, TLObject tLObject, boolean z) {
        this.a = (byte) 2;
        this.c = u88Var;
        this.b = tL_error;
        this.d = tLObject;
    }

    public /* synthetic */ a88(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = obj3;
    }
}
