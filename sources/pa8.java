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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pa8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ pa8(fb8 fb8Var, TLRPC.TL_error tL_error, TLObject tLObject, boolean z) {
        this.a = (byte) 1;
        this.b = fb8Var;
        this.c = tL_error;
        this.d = tLObject;
    }

    /* JADX WARN: Removed duplicated region for block: B:186:0x036c  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x037b  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0394  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x03c7  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        JSONObject optJSONObject;
        String optString;
        TLRPC.Message message;
        boolean z;
        x49 x49Var;
        String str;
        int i2;
        String str2;
        n49 n49Var;
        int i3;
        int i4;
        boolean z2;
        byte b = 4;
        dv1 dv1Var = null;
        switch (this.a) {
            case 0:
                ra8 ra8Var = (ra8) this.b;
                d73 d73Var = (d73) this.c;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.d;
                xa8 xa8Var = ra8Var.x;
                ij.P(xa8Var.getContext(), null, d73Var, new x88((Object) ra8Var, (Object) storyItem, (Object) d73Var, (byte) 1));
                ra8 ra8Var2 = xa8Var.j1;
                if (ra8Var2 != null) {
                    ra8Var2.a();
                    break;
                }
                break;
            case 1:
                fb8 fb8Var = (fb8) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                TLObject tLObject = (TLObject) this.d;
                if (tL_error == null) {
                    fb8Var.n1 = (TLRPC.TL_chatInviteExported) tLObject;
                    TLRPC.ChatFull N0 = fg7.s1(fb8Var.a).N0(fb8Var.l1);
                    if (N0 != null) {
                        N0.exported_invite = fb8Var.n1;
                    }
                    fb8Var.k1.setLink(fb8Var.n1.link);
                }
                fb8Var.m1 = false;
                break;
            case 2:
                PhotoViewer photoViewer = (PhotoViewer) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                ie8 ie8Var = (ie8) this.d;
                Drawable[] drawableArr = PhotoViewer.e9;
                photoViewer.B4.f0(bitmap);
                photoViewer.s5.setUndoCutState(true);
                photoViewer.k2(true, true);
                gl.r(ie8Var);
                gl.e3(ie8Var, 800L);
                break;
            case 3:
                PhotoViewer photoViewer2 = (PhotoViewer) this.b;
                mq5 mq5Var = (mq5) this.c;
                String str3 = (String) this.d;
                Drawable[] drawableArr2 = PhotoViewer.e9;
                mq5Var.a();
                if (str3.equals(photoViewer2.B4.R)) {
                    photoViewer2.v4 = (byte) 2;
                    photoViewer2.w4 = str3;
                    break;
                }
                break;
            case 4:
                PhotoViewer photoViewer3 = (PhotoViewer) this.b;
                boolean[] zArr = (boolean[]) this.c;
                df8 df8Var = (df8) this.d;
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
                    df8Var.run();
                    break;
                }
                break;
            case 5:
                bh8 bh8Var = (bh8) this.b;
                bh8 bh8Var2 = (bh8) this.c;
                int[] iArr = (int[]) this.d;
                PhotoViewer photoViewer4 = bh8Var.d;
                if (photoViewer4.E != null && bh8Var2 == photoViewer4.D8) {
                    photoViewer4.D8 = null;
                    photoViewer4.w8 = iArr[5];
                    photoViewer4.o8 = iArr[4];
                    photoViewer4.p8 = iArr[7];
                    float f = photoViewer4.m8 / 8;
                    PhotoViewer photoViewer5 = bh8Var.d;
                    photoViewer4.x8 = (long) ((f * photoViewer5.o8) / 1000.0f);
                    boolean z3 = photoViewer5.q8;
                    PhotoViewer photoViewer6 = bh8Var.d;
                    if (z3) {
                        photoViewer6.h8 = iArr[8];
                        photoViewer6.S2();
                        if (bh8Var.d.e8 > bh8Var.d.f8 - 1) {
                            PhotoViewer photoViewer7 = bh8Var.d;
                            photoViewer7.e8 = photoViewer7.f8 - 1;
                        }
                        PhotoViewer photoViewer8 = bh8Var.d;
                        if (!photoViewer8.I4) {
                            mjc mjcVar = photoViewer8.k1;
                            boolean z4 = photoViewer8.f8 > 1;
                            PhotoViewer photoViewer9 = bh8Var.d;
                            mjcVar.a(Math.min(photoViewer9.k8, bh8Var.d.l8), z4, photoViewer9.r);
                        }
                        if (r11.a) {
                            StringBuilder sb = new StringBuilder("compressionsCount = ");
                            sb.append(bh8Var.d.f8);
                            sb.append(" w = ");
                            sb.append(bh8Var.d.i8);
                            sb.append(" h = ");
                            sb.append(bh8Var.d.j8);
                            sb.append(" r = ");
                            m00.q(bh8Var.d.h8, sb);
                        }
                        bh8Var.d.U7.invalidate();
                    } else {
                        if (photoViewer6.I4) {
                            i = 0;
                        } else {
                            i = 0;
                            photoViewer6.k1.a(Math.min(photoViewer6.k8, bh8Var.d.l8), false, photoViewer6.r);
                        }
                        bh8Var.d.f8 = i;
                    }
                    bh8Var.d.P2();
                    bh8Var.d.J2();
                    break;
                }
                break;
            case 6:
                ru ruVar = (ru) this.b;
                String str4 = (String) this.c;
                WebResourceRequest webResourceRequest = (WebResourceRequest) this.d;
                zg8 zg8Var = (zg8) ruVar.b;
                try {
                    HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str4).openConnection();
                    httpURLConnection.setRequestMethod("POST");
                    for (Map.Entry<String, String> entry : webResourceRequest.getRequestHeaders().entrySet()) {
                        httpURLConnection.addRequestProperty(entry.getKey(), entry.getValue());
                    }
                    httpURLConnection.setDoOutput(true);
                    OutputStream outputStream = httpURLConnection.getOutputStream();
                    outputStream.write(new JSONObject().put("context", new JSONObject().put("client", new JSONObject().put("userAgent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/105.0.0.0 Safari/537.36,gzip(gfe)").put("clientName", "WEB").put("clientVersion", webResourceRequest.getRequestHeaders().get("X-Youtube-Client-Version")).put("osName", "Windows").put("osVersion", "10.0").put("originalUrl", "https://www.youtube.com/watch?v=" + zg8Var.x).put("platform", "DESKTOP"))).put("videoId", zg8Var.x).toString().getBytes("UTF-8"));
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
                                if (zg8Var.I == 0) {
                                    zg8Var.s = optString;
                                    break;
                                } else {
                                    zg8Var.g(optString);
                                    break;
                                }
                            }
                        } else {
                            byteArrayOutputStream.write(bArr, 0, read);
                        }
                    }
                } catch (Exception e) {
                    ae4.g(e, true);
                    return;
                }
                break;
            case 7:
                zm8 zm8Var = (zm8) this.b;
                ov1 ov1Var = (ov1) this.c;
                TLRPC.PollAnswer pollAnswer = (TLRPC.PollAnswer) this.d;
                a87 a87Var = zm8Var.I;
                byte[] bArr2 = pollAnswer.option;
                if (a87Var != null && (message = a87Var.k) != null && (message.media instanceof TLRPC.TL_messageMediaPoll)) {
                    a87.B0(message);
                    dv1Var = new dv1();
                    dv1Var.a = a87Var;
                    dv1Var.b = -1;
                    dv1Var.c = -1;
                    dv1Var.h = true;
                    dv1Var.e = bArr2;
                    dv1Var.f();
                }
                ov1Var.cc(a87Var, dv1Var);
                zm8Var.b(false);
                break;
            case 8:
                ln8 ln8Var = (ln8) this.b;
                kn8 kn8Var = (kn8) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                if (ln8Var.isShowing()) {
                    ln8Var.q1.remove(kn8Var);
                    if (tLObject2 != null) {
                        TLRPC.TL_messages_votesList tL_messages_votesList = (TLRPC.TL_messages_votesList) tLObject2;
                        fg7.s1(ln8Var.a).j4(tL_messages_votesList.users, false);
                        kn8Var.b.addAll(tL_messages_votesList.votes);
                        kn8Var.c = tL_messages_votesList.next_offset;
                        ln8Var.y0(null);
                        ln8Var.i1.X(true);
                        break;
                    }
                }
                break;
            case 9:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                premiumPreviewFragment.getClass();
                if (tL_error2 != null) {
                    p31.e0(tL_error2);
                    break;
                } else if (!(tLObject3 instanceof TLRPC.TL_boolTrue)) {
                    nsb.y(null, 2131743526, p31.b0(premiumPreviewFragment), null);
                    break;
                }
                break;
            case 10:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                String str5 = (String) this.c;
                String str6 = (String) this.d;
                RectF rectF = ProfileActivity.Z6;
                if (gl.g(str5)) {
                    p31.b0(profileActivity).i(str6).j();
                    break;
                }
                break;
            case 11:
                ProfileActivity profileActivity2 = (ProfileActivity) this.b;
                er1 er1Var = (er1) this.c;
                ov1 ov1Var2 = (ov1) this.d;
                RectF rectF2 = ProfileActivity.Z6;
                c92 c92Var = er1Var.e;
                ViewGroup viewGroup = (ViewGroup) ov1Var2.fragmentView;
                RectF rectF3 = aoc.h;
                aoc.c(c92Var, viewGroup, rectF3);
                profileActivity2.k6 = rectF3.left;
                profileActivity2.V1();
                break;
            case 12:
                ProfileActivity profileActivity3 = (ProfileActivity) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                HashSet hashSet = (HashSet) this.d;
                RectF rectF4 = ProfileActivity.Z6;
                int size = arrayList.size();
                for (int i5 = 0; i5 < size; i5++) {
                    TLRPC.User user = (TLRPC.User) arrayList.get(i5);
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
                            tL_chatParticipant.inviter_id = bgc.h(profileActivity3.getAccountInstance().a).n;
                            profileActivity3.v2.participants.participants.add(tL_chatParticipant);
                        }
                        profileActivity3.v2.participants_count++;
                        profileActivity3.getMessagesController().i4(user, false, false);
                    }
                }
                profileActivity3.Y3(true, false);
                break;
            case 13:
                p31.D((kg1) this.b, (TLRPC.User) this.c, ((TLRPC.Chat) this.d).title).j();
                break;
            case 14:
                bla blaVar = (bla) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                e eVar = (e) this.d;
                blaVar.I = -1;
                if (tL_error3 != null) {
                    p31.b0(eVar).g0(tL_error3, false);
                    break;
                }
                break;
            case 15:
                sy8 sy8Var = (sy8) this.b;
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) this.c;
                ix5 ix5Var = (ix5) this.d;
                bla blaVar2 = sy8Var.a;
                blaVar2.e.k(sy8Var.e.d, savedStarGift);
                ix5Var.v();
                blaVar2.o();
                TL_stars.TL_starGiftCollection c = blaVar2.e.c(sy8Var.e.d);
                if (c != null) {
                    p31.b0(blaVar2.a).R(savedStarGift.gift.getDocument(), gl.T2(ve6.a0(null, null, 2131749987, wza.o1(savedStarGift.gift), c.title))).j();
                    break;
                }
                break;
            case 16:
                sy8 sy8Var2 = (sy8) this.b;
                TL_stars.SavedStarGift savedStarGift2 = (TL_stars.SavedStarGift) this.c;
                h05 h05Var = (h05) this.d;
                if (sy8Var2.d || !savedStarGift2.pinned_to_top || savedStarGift2.unsaved) {
                    z = true;
                } else {
                    z = true;
                    h05Var.d(false, true);
                    sy8Var2.e.q(savedStarGift2, false, false);
                }
                savedStarGift2.unsaved ^= z;
                h05Var.i(savedStarGift2, z, sy8Var2.d);
                sy8Var2.a.e.m(savedStarGift2, savedStarGift2.unsaved);
                TL_stars.saveStarGift savestargift = new TL_stars.saveStarGift();
                savestargift.stargift = sy8Var2.e.h(savedStarGift2);
                savestargift.unsave = savedStarGift2.unsaved;
                ConnectionsManager.getInstance(sy8Var2.b).sendRequest(savestargift, null);
                break;
            case 17:
                k09 k09Var = (k09) this.b;
                k09Var.V = new e09((e) this.c, (TL_wallet.card) this.d, (byte) 0);
                k09Var.dismiss();
                break;
            case 18:
                j49 j49Var = (j49) this.b;
                h39 h39Var = (h39) this.c;
                ArrayList<TLRPC.TL_shareThemeBackdropOption> arrayList2 = (ArrayList) this.d;
                TLRPC.TL_shareThemeBackdrops tL_shareThemeBackdrops = h39Var.b;
                ArrayList<TLRPC.TL_shareThemeBackdropOption> arrayList3 = tL_shareThemeBackdrops != null ? tL_shareThemeBackdrops.backdrops : null;
                if (arrayList3 != null && arrayList3 != arrayList2 && (x49Var = j49Var.d) != null && !j49Var.isFinished) {
                    v49 v49Var = x49Var.n;
                    if (v49Var != null && v49Var.a == 0 && (i4 = v49Var.f) >= 0) {
                        String[] strArr = xd0.a;
                        if (i4 < strArr.length) {
                            str = strArr[i4];
                            i2 = x49Var.N7;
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
                                            x49Var.N7 = i3;
                                            if (str != null) {
                                                if (x49Var.r != null) {
                                                    x49Var.r = null;
                                                    x49Var.s = 1.0f;
                                                }
                                                int i6 = 0;
                                                while (true) {
                                                    String[] strArr4 = xd0.a;
                                                    if (i6 >= strArr4.length) {
                                                        i6 = x49.G9;
                                                    } else if (!str.equals(strArr4[i6])) {
                                                        i6++;
                                                    }
                                                }
                                                x49Var.n = x49.t(i6);
                                                qu8 qu8Var = x49Var.c;
                                                if (qu8Var != null) {
                                                    ((j49) qu8Var.b).Y();
                                                }
                                            }
                                            x49Var.invalidate();
                                        }
                                        i3 = x49.G9;
                                        x49Var.N7 = i3;
                                        if (str != null) {
                                        }
                                        x49Var.invalidate();
                                    }
                                    n49Var = j49Var.e;
                                    if (n49Var != null && !n49Var.F) {
                                        if (n49Var.E) {
                                            n49Var.j();
                                            break;
                                        } else if (!n49Var.y) {
                                            TLRPC.ShareTheme shareTheme = n49Var.I;
                                            if ((shareTheme instanceof TLRPC.TL_shareThemeEmojiBackdrop) && (((TLRPC.TL_shareThemeEmojiBackdrop) shareTheme).flags & 1) != 0) {
                                                n49Var.a(shareTheme);
                                                break;
                                            }
                                        }
                                    }
                                }
                            }
                            str2 = null;
                            if (xd0.a(arrayList3)) {
                            }
                            n49Var = j49Var.e;
                            if (n49Var != null) {
                            }
                        }
                    }
                    str = null;
                    i2 = x49Var.N7;
                    if (i2 >= 0) {
                    }
                    str2 = null;
                    if (xd0.a(arrayList3)) {
                    }
                    n49Var = j49Var.e;
                    if (n49Var != null) {
                    }
                }
                break;
            case 19:
                x49 x49Var2 = (x49) this.b;
                u49 u49Var = (u49) this.c;
                Bitmap bitmap2 = (Bitmap) this.d;
                if (!u49Var.G && bitmap2 != null) {
                    u49Var.D = bitmap2;
                    x49Var2.invalidate();
                    break;
                }
                break;
            case 20:
                d66 d66Var = (d66) this.b;
                we9 we9Var = (we9) this.c;
                String str7 = (String) this.d;
                if (d66Var != null) {
                    try {
                        if (((n66) d66Var).b.compareTo(c66.c) >= 0) {
                            we9Var.a();
                            break;
                        }
                    } catch (g41 e2) {
                        Log.e("CarApp.Dispatch", "Serialization failure in ".concat(str7), e2);
                        return;
                    }
                }
                Log.w("CarApp.Dispatch", "Lifecycle is not at least created when dispatching " + we9Var);
            case 21:
                IOnDoneCallback iOnDoneCallback = (IOnDoneCallback) this.b;
                String str8 = (String) this.c;
                try {
                    androidx.car.app.utils.e.d(str8.concat(" onSuccess"), new x88(iOnDoneCallback, ((we9) this.d).a(), str8, b));
                    break;
                } catch (g41 e3) {
                    androidx.car.app.utils.e.f(iOnDoneCallback, str8, e3);
                    return;
                } catch (RuntimeException e4) {
                    androidx.car.app.utils.e.f(iOnDoneCallback, str8, e4);
                    qmb.h(e4);
                    return;
                }
            case 22:
                ii9 ii9Var = (ii9) this.b;
                lh9 lh9Var = (lh9) this.c;
                ii9Var.q0(lh9Var, lh9Var.getContent(), false, (ix5) this.d);
                break;
            case 23:
                zh9 zh9Var = (zh9) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                String str9 = (String) this.d;
                HashMap hashMap = zh9Var.n;
                HashMap hashMap2 = zh9Var.p;
                HashMap hashMap3 = zh9Var.o;
                ArrayList arrayList4 = zh9Var.i;
                ArrayList arrayList5 = zh9Var.h;
                ArrayList arrayList6 = zh9Var.g;
                int i7 = zh9Var.a;
                ArrayList arrayList7 = zh9Var.e;
                zh9Var.B = -1;
                if (tLObject4 instanceof TL_stars.resaleStarGifts) {
                    TL_stars.resaleStarGifts resalestargifts = (TL_stars.resaleStarGifts) tLObject4;
                    fg7.s1(i7).j4(resalestargifts.users, false);
                    fg7.s1(i7).c4(resalestargifts.chats, false);
                    if (TextUtils.isEmpty(str9)) {
                        arrayList7.clear();
                        zh9Var.v = 0;
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    ArrayList<TL_stars.StarGift> arrayList8 = resalestargifts.gifts;
                    int size2 = arrayList8.size();
                    int i8 = 0;
                    while (i8 < size2) {
                        TL_stars.StarGift starGift = arrayList8.get(i8);
                        i8++;
                        TL_stars.StarGift starGift2 = starGift;
                        String str10 = str9;
                        if (starGift2 instanceof TL_stars.TL_starGiftUnique) {
                            TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift2;
                            if (wza.y1(i7, tL_starGiftUnique) || ((zh9Var.x || zh9Var.y) && px7.n(tL_starGiftUnique))) {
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
                        arrayList6.addAll(i2b.j(resalestargifts.attributes, TL_stars.starGiftAttributeModel.class));
                        arrayList5.addAll(i2b.j(resalestargifts.attributes, TL_stars.starGiftAttributeBackdrop.class));
                        arrayList4.addAll(i2b.j(resalestargifts.attributes, TL_stars.starGiftAttributePattern.class));
                        zh9Var.j = resalestargifts.attributes_hash;
                    }
                    if (!resalestargifts.counters.isEmpty() || TextUtils.isEmpty(str11)) {
                        hashMap3.clear();
                        hashMap2.clear();
                        hashMap.clear();
                        ArrayList<TL_stars.starGiftAttributeCounter> arrayList10 = resalestargifts.counters;
                        int size3 = arrayList10.size();
                        int i9 = 0;
                        while (i9 < size3) {
                            TL_stars.starGiftAttributeCounter stargiftattributecounter = arrayList10.get(i9);
                            i9++;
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
                    shc shcVar = zh9Var.d;
                    if (shcVar != null) {
                        shcVar.a(Boolean.valueOf(z2));
                        break;
                    }
                }
                break;
            case 24:
                xg5 xg5Var = (xg5) this.b;
                float[] fArr = (float[]) this.c;
                mj9 mj9Var = (mj9) this.d;
                tb9 tb9Var = xg5Var.j1;
                float x = sw6.x((tb9Var.computeVerticalScrollRange() - tb9Var.computeVerticalScrollExtent()) - tb9Var.computeVerticalScrollOffset(), gl.M(24.0f), 1.0f, 0.0f);
                if (fArr[0] != x) {
                    fArr[0] = x;
                    mj9Var.invalidate();
                    break;
                }
                break;
            case 25:
                hn9 hn9Var = (hn9) this.b;
                ix5 ix5Var2 = (ix5) this.c;
                qq9 qq9Var = (qq9) this.d;
                if (hn9Var.r4 == ix5Var2) {
                    hn9Var.r4 = null;
                    if (hn9Var.K3 && hn9Var.q4 == qq9Var && !qq9Var.I.isEmpty()) {
                        hn9Var.O2();
                        break;
                    }
                }
                break;
            case 26:
                hn9 hn9Var2 = (hn9) this.b;
                xk0 xk0Var = (xk0) this.c;
                xk0 xk0Var2 = (xk0) this.d;
                ArrayList arrayList11 = hn9Var2.x4;
                vm9 vm9Var = hn9Var2.v3;
                if (vm9Var != null && xk0Var != null && xk0Var2 != null) {
                    int indexOf = arrayList11.indexOf(xk0Var);
                    int indexOf2 = arrayList11.indexOf(xk0Var2);
                    if (indexOf >= 0 && indexOf2 >= 0) {
                        for (int i10 = 0; i10 < arrayList11.size(); i10++) {
                            xk0 xk0Var3 = (xk0) arrayList11.get(i10);
                            long j = xk0Var3.t;
                            if (j != 0) {
                                vm9Var.W(i10, fr9.l((TL_iv.RichText) hn9Var2.u3.get(Long.valueOf(j))));
                            } else {
                                vm9Var.W(i10, dr9.y(xk0Var3.b));
                            }
                        }
                        vm9Var.h0(Math.min(indexOf, indexOf2), Math.max(indexOf, indexOf2));
                        break;
                    }
                }
                break;
            case 27:
                ((hn9) this.b).j5((xk0) this.c, (String) this.d);
                break;
            case 28:
                yq9 yq9Var = (yq9) this.b;
                xk0 xk0Var4 = (xk0) this.c;
                cr9 cr9Var = (cr9) this.d;
                ar9 ar9Var = yq9Var.a.E;
                if (ar9Var != null) {
                    ((rm9) ar9Var).d(xk0Var4, cr9Var.a, cr9Var.b, cr9Var.c, cr9Var.d, cr9Var.e);
                    break;
                }
                break;
            default:
                rr9 rr9Var = (rr9) this.b;
                TLObject tLObject5 = (TLObject) this.c;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.d;
                String str12 = rr9Var.b;
                int i11 = rr9Var.a;
                if (tLObject5 != null) {
                    ov6.d0(i11).k1(str12, (TLRPC.Document) tLObject5, false);
                } else {
                    rr9Var.a();
                    ov6.d0(i11).k1(str12, null, true);
                    if (tL_error4 != null) {
                        nr7.f(i11).d(new iq9(rr9Var, tL_error4, b));
                    }
                }
                rr9Var.a();
                break;
        }
    }

    public /* synthetic */ pa8(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
