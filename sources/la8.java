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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class la8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ la8(sa8 sa8Var, d73 d73Var, TL_stories.StoryItem storyItem) {
        this.a = (byte) 1;
        this.c = sa8Var;
        this.d = d73Var;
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
        z49 z49Var;
        String str;
        int i2;
        String str2;
        p49 p49Var;
        int i3;
        int i4;
        boolean z2;
        byte b = 4;
        dv1 dv1Var = null;
        int i5 = 0;
        switch (this.a) {
            case 0:
                rab rabVar = (rab) this.c;
                TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) this.b;
                vhc vhcVar = (vhc) this.d;
                while (i5 < rabVar.i.size()) {
                    z77 z77Var = (z77) rabVar.i.get(i5);
                    if (z77Var != null && (storyItem = z77Var.l) != null && (messageMedia = storyItem.media) != null && (document = storyItem2.media.document) != null && (document2 = messageMedia.document) != null && document2.id == document.id) {
                        vhcVar.a(document2);
                        break;
                    } else {
                        i5++;
                    }
                }
                vhcVar.a(null);
                break;
            case 1:
                sa8 sa8Var = (sa8) this.c;
                d73 d73Var = (d73) this.d;
                TL_stories.StoryItem storyItem3 = (TL_stories.StoryItem) this.b;
                ya8 ya8Var = sa8Var.x;
                ij.P(ya8Var.getContext(), null, d73Var, new y88((Object) sa8Var, (Object) storyItem3, (Object) d73Var, (byte) 1));
                sa8 sa8Var2 = ya8Var.j1;
                if (sa8Var2 != null) {
                    sa8Var2.a();
                    break;
                }
                break;
            case 2:
                gb8 gb8Var = (gb8) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.b;
                TLObject tLObject = (TLObject) this.d;
                if (tL_error == null) {
                    gb8Var.n1 = (TLRPC.TL_chatInviteExported) tLObject;
                    TLRPC.ChatFull N0 = fg7.s1(gb8Var.a).N0(gb8Var.l1);
                    if (N0 != null) {
                        N0.exported_invite = gb8Var.n1;
                    }
                    gb8Var.k1.setLink(gb8Var.n1.link);
                }
                gb8Var.m1 = false;
                break;
            case 3:
                PhotoViewer photoViewer = (PhotoViewer) this.c;
                Bitmap bitmap = (Bitmap) this.b;
                je8 je8Var = (je8) this.d;
                Drawable[] drawableArr = PhotoViewer.e9;
                photoViewer.B4.f0(bitmap);
                photoViewer.s5.setUndoCutState(true);
                photoViewer.k2(true, true);
                gl.r(je8Var);
                gl.e3(je8Var, 800L);
                break;
            case 4:
                PhotoViewer photoViewer2 = (PhotoViewer) this.c;
                lq5 lq5Var = (lq5) this.b;
                String str3 = (String) this.d;
                Drawable[] drawableArr2 = PhotoViewer.e9;
                lq5Var.a();
                if (str3.equals(photoViewer2.B4.R)) {
                    photoViewer2.v4 = (byte) 2;
                    photoViewer2.w4 = str3;
                    break;
                }
                break;
            case 5:
                PhotoViewer photoViewer3 = (PhotoViewer) this.c;
                boolean[] zArr = (boolean[]) this.b;
                ef8 ef8Var = (ef8) this.d;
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
                    ef8Var.run();
                    break;
                }
                break;
            case 6:
                ch8 ch8Var = (ch8) this.c;
                ch8 ch8Var2 = (ch8) this.b;
                int[] iArr = (int[]) this.d;
                PhotoViewer photoViewer4 = ch8Var.d;
                if (photoViewer4.E != null && ch8Var2 == photoViewer4.D8) {
                    photoViewer4.D8 = null;
                    photoViewer4.w8 = iArr[5];
                    photoViewer4.o8 = iArr[4];
                    photoViewer4.p8 = iArr[7];
                    float f = photoViewer4.m8 / 8;
                    PhotoViewer photoViewer5 = ch8Var.d;
                    photoViewer4.x8 = (long) ((f * photoViewer5.o8) / 1000.0f);
                    boolean z3 = photoViewer5.q8;
                    PhotoViewer photoViewer6 = ch8Var.d;
                    if (z3) {
                        photoViewer6.h8 = iArr[8];
                        photoViewer6.S2();
                        if (ch8Var.d.e8 > ch8Var.d.f8 - 1) {
                            PhotoViewer photoViewer7 = ch8Var.d;
                            photoViewer7.e8 = photoViewer7.f8 - 1;
                        }
                        PhotoViewer photoViewer8 = ch8Var.d;
                        if (!photoViewer8.I4) {
                            pjc pjcVar = photoViewer8.k1;
                            boolean z4 = photoViewer8.f8 > 1;
                            PhotoViewer photoViewer9 = ch8Var.d;
                            pjcVar.a(Math.min(photoViewer9.k8, ch8Var.d.l8), z4, photoViewer9.r);
                        }
                        if (r11.a) {
                            StringBuilder sb = new StringBuilder("compressionsCount = ");
                            sb.append(ch8Var.d.f8);
                            sb.append(" w = ");
                            sb.append(ch8Var.d.i8);
                            sb.append(" h = ");
                            sb.append(ch8Var.d.j8);
                            sb.append(" r = ");
                            m00.q(ch8Var.d.h8, sb);
                        }
                        ch8Var.d.U7.invalidate();
                    } else {
                        if (photoViewer6.I4) {
                            i = 0;
                        } else {
                            i = 0;
                            photoViewer6.k1.a(Math.min(photoViewer6.k8, ch8Var.d.l8), false, photoViewer6.r);
                        }
                        ch8Var.d.f8 = i;
                    }
                    ch8Var.d.P2();
                    ch8Var.d.J2();
                    break;
                }
                break;
            case 7:
                ru ruVar = (ru) this.c;
                String str4 = (String) this.b;
                WebResourceRequest webResourceRequest = (WebResourceRequest) this.d;
                ah8 ah8Var = (ah8) ruVar.b;
                try {
                    HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str4).openConnection();
                    httpURLConnection.setRequestMethod("POST");
                    for (Map.Entry<String, String> entry : webResourceRequest.getRequestHeaders().entrySet()) {
                        httpURLConnection.addRequestProperty(entry.getKey(), entry.getValue());
                    }
                    httpURLConnection.setDoOutput(true);
                    OutputStream outputStream = httpURLConnection.getOutputStream();
                    outputStream.write(new JSONObject().put("context", new JSONObject().put("client", new JSONObject().put("userAgent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/105.0.0.0 Safari/537.36,gzip(gfe)").put("clientName", "WEB").put("clientVersion", webResourceRequest.getRequestHeaders().get("X-Youtube-Client-Version")).put("osName", "Windows").put("osVersion", "10.0").put("originalUrl", "https://www.youtube.com/watch?v=" + ah8Var.x).put("platform", "DESKTOP"))).put("videoId", ah8Var.x).toString().getBytes("UTF-8"));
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
                                if (ah8Var.I == 0) {
                                    ah8Var.s = optString;
                                    break;
                                } else {
                                    ah8Var.g(optString);
                                    break;
                                }
                            }
                        } else {
                            byteArrayOutputStream.write(bArr, 0, read);
                        }
                    }
                } catch (Exception e) {
                    zd4.g(e, true);
                    return;
                }
                break;
            case 8:
                an8 an8Var = (an8) this.c;
                ov1 ov1Var = (ov1) this.b;
                TLRPC.PollAnswer pollAnswer = (TLRPC.PollAnswer) this.d;
                z77 z77Var2 = an8Var.I;
                byte[] bArr2 = pollAnswer.option;
                if (z77Var2 != null && (message = z77Var2.k) != null && (message.media instanceof TLRPC.TL_messageMediaPoll)) {
                    z77.B0(message);
                    dv1Var = new dv1();
                    dv1Var.a = z77Var2;
                    dv1Var.b = -1;
                    dv1Var.c = -1;
                    dv1Var.h = true;
                    dv1Var.e = bArr2;
                    dv1Var.f();
                }
                ov1Var.dc(z77Var2, dv1Var);
                an8Var.b(false);
                break;
            case 9:
                mn8 mn8Var = (mn8) this.c;
                ln8 ln8Var = (ln8) this.b;
                TLObject tLObject2 = (TLObject) this.d;
                if (mn8Var.isShowing()) {
                    mn8Var.q1.remove(ln8Var);
                    if (tLObject2 != null) {
                        TLRPC.TL_messages_votesList tL_messages_votesList = (TLRPC.TL_messages_votesList) tLObject2;
                        fg7.s1(mn8Var.a).j4(tL_messages_votesList.users, false);
                        ln8Var.b.addAll(tL_messages_votesList.votes);
                        ln8Var.c = tL_messages_votesList.next_offset;
                        mn8Var.y0(null);
                        mn8Var.i1.X(true);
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
                    p31.e0(tL_error2);
                    break;
                } else if (!(tLObject3 instanceof TLRPC.TL_boolTrue)) {
                    psb.y(null, 2131743524, p31.b0(premiumPreviewFragment), null);
                    break;
                }
                break;
            case 11:
                ProfileActivity profileActivity = (ProfileActivity) this.c;
                String str5 = (String) this.b;
                String str6 = (String) this.d;
                RectF rectF = ProfileActivity.Z6;
                if (gl.g(str5)) {
                    p31.b0(profileActivity).i(str6).j();
                    break;
                }
                break;
            case 12:
                ProfileActivity profileActivity2 = (ProfileActivity) this.c;
                er1 er1Var = (er1) this.b;
                ov1 ov1Var2 = (ov1) this.d;
                RectF rectF2 = ProfileActivity.Z6;
                c92 c92Var = er1Var.e;
                ViewGroup viewGroup = (ViewGroup) ov1Var2.fragmentView;
                RectF rectF3 = eoc.h;
                eoc.c(c92Var, viewGroup, rectF3);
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
                        if (ae2.T(profileActivity3.F2)) {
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
                            tL_chatParticipant.inviter_id = dgc.h(profileActivity3.getAccountInstance().a).n;
                            profileActivity3.v2.participants.participants.add(tL_chatParticipant);
                        }
                        profileActivity3.v2.participants_count++;
                        profileActivity3.getMessagesController().i4(user, false, false);
                    }
                }
                profileActivity3.Z3(true, false);
                break;
            case 14:
                p31.D((kg1) this.c, (TLRPC.User) this.b, ((TLRPC.Chat) this.d).title).j();
                break;
            case 15:
                cla claVar = (cla) this.c;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.b;
                e eVar = (e) this.d;
                claVar.I = -1;
                if (tL_error3 != null) {
                    p31.b0(eVar).g0(tL_error3, false);
                    break;
                }
                break;
            case 16:
                ty8 ty8Var = (ty8) this.c;
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) this.b;
                hx5 hx5Var = (hx5) this.d;
                cla claVar2 = ty8Var.a;
                claVar2.e.k(ty8Var.e.d, savedStarGift);
                hx5Var.v();
                claVar2.o();
                TL_stars.TL_starGiftCollection c = claVar2.e.c(ty8Var.e.d);
                if (c != null) {
                    p31.b0(claVar2.a).R(savedStarGift.gift.getDocument(), gl.T2(ue6.a0(null, null, 2131749987, xza.o1(savedStarGift.gift), c.title))).j();
                    break;
                }
                break;
            case 17:
                ty8 ty8Var2 = (ty8) this.c;
                TL_stars.SavedStarGift savedStarGift2 = (TL_stars.SavedStarGift) this.b;
                g05 g05Var = (g05) this.d;
                if (ty8Var2.d || !savedStarGift2.pinned_to_top || savedStarGift2.unsaved) {
                    z = true;
                } else {
                    z = true;
                    g05Var.d(false, true);
                    ty8Var2.e.q(savedStarGift2, false, false);
                }
                savedStarGift2.unsaved ^= z;
                g05Var.i(savedStarGift2, z, ty8Var2.d);
                ty8Var2.a.e.m(savedStarGift2, savedStarGift2.unsaved);
                TL_stars.saveStarGift savestargift = new TL_stars.saveStarGift();
                savestargift.stargift = ty8Var2.e.h(savedStarGift2);
                savestargift.unsave = savedStarGift2.unsaved;
                ConnectionsManager.getInstance(ty8Var2.b).sendRequest(savestargift, null);
                break;
            case 18:
                l09 l09Var = (l09) this.c;
                l09Var.V = new f09((e) this.b, (TL_wallet.card) this.d, (byte) 0);
                l09Var.dismiss();
                break;
            case 19:
                l49 l49Var = (l49) this.c;
                i39 i39Var = (i39) this.b;
                ArrayList<TLRPC.TL_shareThemeBackdropOption> arrayList2 = (ArrayList) this.d;
                TLRPC.TL_shareThemeBackdrops tL_shareThemeBackdrops = i39Var.b;
                ArrayList<TLRPC.TL_shareThemeBackdropOption> arrayList3 = tL_shareThemeBackdrops != null ? tL_shareThemeBackdrops.backdrops : null;
                if (arrayList3 != null && arrayList3 != arrayList2 && (z49Var = l49Var.d) != null && !l49Var.isFinished) {
                    x49 x49Var = z49Var.n;
                    if (x49Var != null && x49Var.a == 0 && (i4 = x49Var.f) >= 0) {
                        String[] strArr = xd0.a;
                        if (i4 < strArr.length) {
                            str = strArr[i4];
                            i2 = z49Var.N7;
                            if (i2 >= 0) {
                                String[] strArr2 = xd0.a;
                                if (i2 < strArr2.length) {
                                    str2 = strArr2[i2];
                                    if (xd0.a(arrayList3)) {
                                        if (str2 != null) {
                                            i3 = 0;
                                            while (true) {
                                                String[] strArr3 = xd0.a;
                                                if (i3 < strArr3.length) {
                                                    if (!str2.equals(strArr3[i3])) {
                                                        i3++;
                                                    }
                                                }
                                            }
                                        }
                                        i3 = z49.G9;
                                        z49Var.N7 = i3;
                                        if (str != null) {
                                            if (z49Var.r != null) {
                                                z49Var.r = null;
                                                z49Var.s = 1.0f;
                                            }
                                            int i7 = 0;
                                            while (true) {
                                                String[] strArr4 = xd0.a;
                                                if (i7 >= strArr4.length) {
                                                    i7 = z49.G9;
                                                } else if (!str.equals(strArr4[i7])) {
                                                    i7++;
                                                }
                                            }
                                            z49Var.n = z49.t(i7);
                                            ru8 ru8Var = z49Var.c;
                                            if (ru8Var != null) {
                                                ((l49) ru8Var.b).Z();
                                            }
                                        }
                                        z49Var.invalidate();
                                    }
                                    p49Var = l49Var.e;
                                    if (p49Var != null && !p49Var.F) {
                                        if (p49Var.E) {
                                            p49Var.j();
                                            break;
                                        } else if (!p49Var.y) {
                                            TLRPC.ShareTheme shareTheme = p49Var.I;
                                            if ((shareTheme instanceof TLRPC.TL_shareThemeEmojiBackdrop) && (((TLRPC.TL_shareThemeEmojiBackdrop) shareTheme).flags & 1) != 0) {
                                                p49Var.a(shareTheme);
                                                break;
                                            }
                                        }
                                    }
                                }
                            }
                            str2 = null;
                            if (xd0.a(arrayList3)) {
                            }
                            p49Var = l49Var.e;
                            if (p49Var != null) {
                            }
                        }
                    }
                    str = null;
                    i2 = z49Var.N7;
                    if (i2 >= 0) {
                    }
                    str2 = null;
                    if (xd0.a(arrayList3)) {
                    }
                    p49Var = l49Var.e;
                    if (p49Var != null) {
                    }
                }
                break;
            case 20:
                z49 z49Var2 = (z49) this.c;
                w49 w49Var = (w49) this.b;
                Bitmap bitmap2 = (Bitmap) this.d;
                if (!w49Var.G && bitmap2 != null) {
                    w49Var.D = bitmap2;
                    z49Var2.invalidate();
                    break;
                }
                break;
            case 21:
                c66 c66Var = (c66) this.c;
                xe9 xe9Var = (xe9) this.b;
                String str7 = (String) this.d;
                if (c66Var != null) {
                    try {
                        if (((m66) c66Var).b.compareTo(b66.c) >= 0) {
                            xe9Var.a();
                            break;
                        }
                    } catch (g41 e2) {
                        Log.e("CarApp.Dispatch", "Serialization failure in ".concat(str7), e2);
                        return;
                    }
                }
                Log.w("CarApp.Dispatch", "Lifecycle is not at least created when dispatching " + xe9Var);
            case 22:
                IOnDoneCallback iOnDoneCallback = (IOnDoneCallback) this.c;
                String str8 = (String) this.b;
                try {
                    androidx.car.app.utils.e.d(str8.concat(" onSuccess"), new y88(iOnDoneCallback, ((xe9) this.d).a(), str8, b));
                    break;
                } catch (g41 e3) {
                    androidx.car.app.utils.e.f(iOnDoneCallback, str8, e3);
                    return;
                } catch (RuntimeException e4) {
                    androidx.car.app.utils.e.f(iOnDoneCallback, str8, e4);
                    rmb.h(e4);
                    return;
                }
            case 23:
                ii9 ii9Var = (ii9) this.c;
                lh9 lh9Var = (lh9) this.b;
                ii9Var.r0(lh9Var, lh9Var.getContent(), false, (hx5) this.d);
                break;
            case 24:
                zh9 zh9Var = (zh9) this.c;
                TLObject tLObject4 = (TLObject) this.b;
                String str9 = (String) this.d;
                HashMap hashMap = zh9Var.n;
                HashMap hashMap2 = zh9Var.p;
                HashMap hashMap3 = zh9Var.o;
                ArrayList arrayList4 = zh9Var.i;
                ArrayList arrayList5 = zh9Var.h;
                ArrayList arrayList6 = zh9Var.g;
                int i8 = zh9Var.a;
                ArrayList arrayList7 = zh9Var.e;
                zh9Var.B = -1;
                if (tLObject4 instanceof TL_stars.resaleStarGifts) {
                    TL_stars.resaleStarGifts resalestargifts = (TL_stars.resaleStarGifts) tLObject4;
                    fg7.s1(i8).j4(resalestargifts.users, false);
                    fg7.s1(i8).c4(resalestargifts.chats, false);
                    if (TextUtils.isEmpty(str9)) {
                        arrayList7.clear();
                        zh9Var.v = 0;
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
                            if (xza.y1(i8, tL_starGiftUnique) || ((zh9Var.x || zh9Var.y) && qx7.n(tL_starGiftUnique))) {
                                zh9Var.v++;
                            } else {
                                arrayList7.add(tL_starGiftUnique);
                            }
                        }
                        str9 = str10;
                    }
                    String str11 = str9;
                    zh9Var.f = Math.max(arrayList7.size(), resalestargifts.count - zh9Var.v);
                    zh9Var.A = arrayList7.size() >= zh9Var.f || TextUtils.isEmpty(resalestargifts.next_offset);
                    zh9Var.r = resalestargifts.next_offset;
                    zh9Var.z = false;
                    ArrayList<TL_stars.StarGiftAttribute> arrayList9 = resalestargifts.attributes;
                    if (arrayList9 != null && !arrayList9.isEmpty()) {
                        arrayList6.clear();
                        arrayList5.clear();
                        arrayList4.clear();
                        arrayList6.addAll(j2b.j(resalestargifts.attributes, TL_stars.starGiftAttributeModel.class));
                        arrayList5.addAll(j2b.j(resalestargifts.attributes, TL_stars.starGiftAttributeBackdrop.class));
                        arrayList4.addAll(j2b.j(resalestargifts.attributes, TL_stars.starGiftAttributePattern.class));
                        zh9Var.j = resalestargifts.attributes_hash;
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
                    vhc vhcVar2 = zh9Var.d;
                    if (vhcVar2 != null) {
                        vhcVar2.a(Boolean.valueOf(z2));
                        break;
                    }
                }
                break;
            case 25:
                wg5 wg5Var = (wg5) this.c;
                float[] fArr = (float[]) this.b;
                mj9 mj9Var = (mj9) this.d;
                ub9 ub9Var = wg5Var.j1;
                float x = rw6.x((ub9Var.computeVerticalScrollRange() - ub9Var.computeVerticalScrollExtent()) - ub9Var.computeVerticalScrollOffset(), gl.M(24.0f), 1.0f, 0.0f);
                if (fArr[0] != x) {
                    fArr[0] = x;
                    mj9Var.invalidate();
                    break;
                }
                break;
            case 26:
                in9 in9Var = (in9) this.c;
                hx5 hx5Var2 = (hx5) this.b;
                rq9 rq9Var = (rq9) this.d;
                if (in9Var.r4 == hx5Var2) {
                    in9Var.r4 = null;
                    if (in9Var.K3 && in9Var.q4 == rq9Var && !rq9Var.I.isEmpty()) {
                        in9Var.O2();
                        break;
                    }
                }
                break;
            case 27:
                in9 in9Var2 = (in9) this.c;
                xk0 xk0Var = (xk0) this.b;
                xk0 xk0Var2 = (xk0) this.d;
                ArrayList arrayList11 = in9Var2.x4;
                wm9 wm9Var = in9Var2.v3;
                if (wm9Var != null && xk0Var != null && xk0Var2 != null) {
                    int indexOf = arrayList11.indexOf(xk0Var);
                    int indexOf2 = arrayList11.indexOf(xk0Var2);
                    if (indexOf >= 0 && indexOf2 >= 0) {
                        while (i5 < arrayList11.size()) {
                            xk0 xk0Var3 = (xk0) arrayList11.get(i5);
                            long j = xk0Var3.t;
                            if (j != 0) {
                                wm9Var.W(i5, gr9.l((TL_iv.RichText) in9Var2.u3.get(Long.valueOf(j))));
                            } else {
                                wm9Var.W(i5, er9.y(xk0Var3.b));
                            }
                            i5++;
                        }
                        wm9Var.h0(Math.min(indexOf, indexOf2), Math.max(indexOf, indexOf2));
                        break;
                    }
                }
                break;
            case 28:
                ((in9) this.c).j5((xk0) this.b, (String) this.d);
                break;
            default:
                zq9 zq9Var = (zq9) this.c;
                xk0 xk0Var4 = (xk0) this.b;
                dr9 dr9Var = (dr9) this.d;
                br9 br9Var = zq9Var.a.E;
                if (br9Var != null) {
                    ((sm9) br9Var).d(xk0Var4, dr9Var.a, dr9Var.b, dr9Var.c, dr9Var.d, dr9Var.e);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ la8(gb8 gb8Var, TLRPC.TL_error tL_error, TLObject tLObject, boolean z) {
        this.a = (byte) 2;
        this.c = gb8Var;
        this.b = tL_error;
        this.d = tLObject;
    }

    public /* synthetic */ la8(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = obj3;
    }
}
