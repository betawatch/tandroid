// default package

import android.graphics.Bitmap;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.HandlerThread;
import android.text.TextUtils;
import android.util.Log;
import android.view.SurfaceView;
import android.view.ViewGroup;
import android.webkit.WebResourceRequest;
import android.widget.ImageView;
import androidx.car.app.IOnDoneCallback;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import org.json.JSONObject;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bd8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ bd8(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    /* JADX WARN: Removed duplicated region for block: B:228:0x0419  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0428  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x0476  */
    /* JADX WARN: Removed duplicated region for block: B:281:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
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
        w29 w29Var;
        String str;
        int i2;
        String str2;
        m29 m29Var;
        int i3;
        int i4;
        boolean z2;
        byte b = 4;
        ov1 ov1Var = null;
        byte b2 = 1;
        switch (this.a) {
            case 0:
                PhotoViewer photoViewer = (PhotoViewer) this.b;
                boolean[] zArr = (boolean[]) this.c;
                ad8 ad8Var = (ad8) this.d;
                Drawable[] drawableArr = PhotoViewer.e9;
                if (zArr[0]) {
                    return;
                }
                ImageView imageView = photoViewer.x3;
                if (imageView != null) {
                    imageView.setVisibility(0);
                }
                SurfaceView surfaceView = photoViewer.D2;
                if (surfaceView != null) {
                    surfaceView.setVisibility(4);
                }
                zArr[0] = true;
                ad8Var.run();
                return;
            case 1:
                ze8 ze8Var = (ze8) this.b;
                ze8 ze8Var2 = (ze8) this.c;
                int[] iArr = (int[]) this.d;
                PhotoViewer photoViewer2 = ze8Var.d;
                if (photoViewer2.E == null || ze8Var2 != photoViewer2.D8) {
                    return;
                }
                photoViewer2.D8 = null;
                photoViewer2.w8 = iArr[5];
                photoViewer2.o8 = iArr[4];
                photoViewer2.p8 = iArr[7];
                float f = photoViewer2.m8 / 8;
                PhotoViewer photoViewer3 = ze8Var.d;
                photoViewer2.x8 = (long) ((f * photoViewer3.o8) / 1000.0f);
                boolean z3 = photoViewer3.q8;
                PhotoViewer photoViewer4 = ze8Var.d;
                if (z3) {
                    photoViewer4.h8 = iArr[8];
                    photoViewer4.S2();
                    if (ze8Var.d.e8 > ze8Var.d.f8 - 1) {
                        PhotoViewer photoViewer5 = ze8Var.d;
                        photoViewer5.e8 = photoViewer5.f8 - 1;
                    }
                    PhotoViewer photoViewer6 = ze8Var.d;
                    if (!photoViewer6.I4) {
                        khc khcVar = photoViewer6.k1;
                        boolean z4 = photoViewer6.f8 > 1;
                        PhotoViewer photoViewer7 = ze8Var.d;
                        khcVar.a(Math.min(photoViewer7.k8, ze8Var.d.l8), z4, photoViewer7.r);
                    }
                    if (f21.a) {
                        StringBuilder sb = new StringBuilder("compressionsCount = ");
                        sb.append(ze8Var.d.f8);
                        sb.append(" w = ");
                        sb.append(ze8Var.d.i8);
                        sb.append(" h = ");
                        sb.append(ze8Var.d.j8);
                        sb.append(" r = ");
                        b10.q(ze8Var.d.h8, sb);
                    }
                    ze8Var.d.U7.invalidate();
                } else {
                    if (photoViewer4.I4) {
                        i = 0;
                    } else {
                        khc khcVar2 = photoViewer4.k1;
                        boolean z5 = photoViewer4.r;
                        int min = Math.min(photoViewer4.k8, ze8Var.d.l8);
                        i = 0;
                        khcVar2.a(min, false, z5);
                    }
                    ze8Var.d.f8 = i;
                }
                ze8Var.d.P2();
                ze8Var.d.J2();
                return;
            case 2:
                sv svVar = (sv) this.b;
                String str3 = (String) this.c;
                WebResourceRequest webResourceRequest = (WebResourceRequest) this.d;
                xe8 xe8Var = (xe8) svVar.b;
                try {
                    HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str3).openConnection();
                    httpURLConnection.setRequestMethod("POST");
                    for (Map.Entry<String, String> entry : webResourceRequest.getRequestHeaders().entrySet()) {
                        httpURLConnection.addRequestProperty(entry.getKey(), entry.getValue());
                    }
                    httpURLConnection.setDoOutput(true);
                    OutputStream outputStream = httpURLConnection.getOutputStream();
                    outputStream.write(new JSONObject().put("context", new JSONObject().put("client", new JSONObject().put("userAgent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/105.0.0.0 Safari/537.36,gzip(gfe)").put("clientName", "WEB").put("clientVersion", webResourceRequest.getRequestHeaders().get("X-Youtube-Client-Version")).put("osName", "Windows").put("osVersion", "10.0").put("originalUrl", "https://www.youtube.com/watch?v=" + xe8Var.x).put("platform", "DESKTOP"))).put("videoId", xe8Var.x).toString().getBytes("UTF-8"));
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
                            if (optJSONObject2 == null || (optJSONObject = optJSONObject2.optJSONObject("playerStoryboardSpecRenderer")) == null || (optString = optJSONObject.optString("spec")) == null) {
                                return;
                            }
                            if (xe8Var.I == 0) {
                                xe8Var.s = optString;
                                return;
                            } else {
                                xe8Var.g(optString);
                                return;
                            }
                        }
                        byteArrayOutputStream.write(bArr, 0, read);
                    }
                } catch (Exception e) {
                    fd4.g(e, true);
                    return;
                }
                break;
            case 3:
                vk8 vk8Var = (vk8) this.b;
                zv1 zv1Var = (zv1) this.c;
                TLRPC.PollAnswer pollAnswer = (TLRPC.PollAnswer) this.d;
                s67 s67Var = vk8Var.I;
                byte[] bArr2 = pollAnswer.option;
                if (s67Var != null && (message = s67Var.k) != null && (message.media instanceof TLRPC.TL_messageMediaPoll)) {
                    s67.B0(message);
                    ov1Var = new ov1();
                    ov1Var.a = s67Var;
                    ov1Var.b = -1;
                    ov1Var.c = -1;
                    ov1Var.h = true;
                    ov1Var.e = bArr2;
                    ov1Var.f();
                }
                zv1Var.fc(s67Var, ov1Var);
                vk8Var.b(false);
                return;
            case 4:
                gl8 gl8Var = (gl8) this.b;
                fl8 fl8Var = (fl8) this.c;
                TLObject tLObject = (TLObject) this.d;
                if (gl8Var.isShowing()) {
                    gl8Var.u1.remove(fl8Var);
                    if (tLObject != null) {
                        TLRPC.TL_messages_votesList tL_messages_votesList = (TLRPC.TL_messages_votesList) tLObject;
                        ye7.t1(gl8Var.a).k4(tL_messages_votesList.users, false);
                        fl8Var.b.addAll(tL_messages_votesList.votes);
                        fl8Var.c = tL_messages_votesList.next_offset;
                        gl8Var.E0(null);
                        gl8Var.m1.X(true);
                        return;
                    }
                    return;
                }
                return;
            case 5:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                premiumPreviewFragment.getClass();
                if (tL_error != null) {
                    d41.e0(tL_error);
                    return;
                } else {
                    if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                        return;
                    }
                    yqb.x(null, 2131743502, d41.b0(premiumPreviewFragment), null);
                    return;
                }
            case 6:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                String str4 = (String) this.c;
                String str5 = (String) this.d;
                RectF rectF = ProfileActivity.e7;
                if (hm.g(str4)) {
                    d41.b0(profileActivity).i(str5).j();
                    return;
                }
                return;
            case 7:
                ProfileActivity profileActivity2 = (ProfileActivity) this.b;
                qr1 qr1Var = (qr1) this.c;
                zv1 zv1Var2 = (zv1) this.d;
                RectF rectF2 = ProfileActivity.e7;
                e92 e92Var = qr1Var.e;
                ViewGroup viewGroup = (ViewGroup) zv1Var2.fragmentView;
                RectF rectF3 = amc.h;
                amc.c(e92Var, viewGroup, rectF3);
                profileActivity2.p6 = rectF3.left;
                profileActivity2.X1();
                return;
            case 8:
                ProfileActivity profileActivity3 = (ProfileActivity) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                HashSet hashSet = (HashSet) this.d;
                RectF rectF4 = ProfileActivity.e7;
                int size = arrayList.size();
                for (int i5 = 0; i5 < size; i5++) {
                    TLRPC.User user = (TLRPC.User) arrayList.get(i5);
                    if (!hashSet.contains(Long.valueOf(user.id))) {
                        TLRPC.ChatFull chatFull = profileActivity3.v2;
                        if (chatFull.participants == null) {
                            chatFull.participants = new TLRPC.TL_chatParticipants();
                        }
                        if (de2.T(profileActivity3.F2)) {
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
                            tL_chatParticipant.inviter_id = aec.h(profileActivity3.getAccountInstance().a).n;
                            profileActivity3.v2.participants.participants.add(tL_chatParticipant);
                        }
                        profileActivity3.v2.participants_count++;
                        profileActivity3.getMessagesController().j4(user, false, false);
                    }
                }
                profileActivity3.c4(true, false);
                return;
            case 9:
                d41.D((wg1) this.b, (TLRPC.User) this.c, ((TLRPC.Chat) this.d).title).j();
                return;
            case 10:
                xia xiaVar = (xia) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                e eVar = (e) this.d;
                xiaVar.I = -1;
                if (tL_error2 != null) {
                    d41.b0(eVar).g0(tL_error2, false);
                    return;
                }
                return;
            case 11:
                qw8 qw8Var = (qw8) this.b;
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) this.c;
                bw5 bw5Var = (bw5) this.d;
                xia xiaVar2 = qw8Var.a;
                xiaVar2.e.k(qw8Var.e.d, savedStarGift);
                bw5Var.u();
                xiaVar2.o();
                TL_stars.TL_starGiftCollection c = xiaVar2.e.c(qw8Var.e.d);
                if (c != null) {
                    d41.b0(xiaVar2.a).R(savedStarGift.gift.getDocument(), hm.S2(nd6.a0(null, null, 2131749963, sxa.u1(savedStarGift.gift), c.title))).j();
                    return;
                }
                return;
            case 12:
                qw8 qw8Var2 = (qw8) this.b;
                TL_stars.SavedStarGift savedStarGift2 = (TL_stars.SavedStarGift) this.c;
                lz4 lz4Var = (lz4) this.d;
                if (qw8Var2.d || !savedStarGift2.pinned_to_top || savedStarGift2.unsaved) {
                    z = true;
                } else {
                    z = true;
                    lz4Var.d(false, true);
                    qw8Var2.e.q(savedStarGift2, false, false);
                }
                savedStarGift2.unsaved ^= z;
                lz4Var.i(savedStarGift2, z, qw8Var2.d);
                qw8Var2.a.e.m(savedStarGift2, savedStarGift2.unsaved);
                TL_stars.saveStarGift savestargift = new TL_stars.saveStarGift();
                savestargift.stargift = qw8Var2.e.h(savedStarGift2);
                savestargift.unsave = savedStarGift2.unsaved;
                ConnectionsManager.getInstance(qw8Var2.b).sendRequest(savestargift, null);
                return;
            case 13:
                hy8 hy8Var = (hy8) this.b;
                hy8Var.V = new by8((e) this.c, (TL_wallet.card) this.d, (byte) 0);
                hy8Var.dismiss();
                return;
            case 14:
                i29 i29Var = (i29) this.b;
                f19 f19Var = (f19) this.c;
                ArrayList<TLRPC.TL_shareThemeBackdropOption> arrayList2 = (ArrayList) this.d;
                TLRPC.TL_shareThemeBackdrops tL_shareThemeBackdrops = f19Var.b;
                ArrayList<TLRPC.TL_shareThemeBackdropOption> arrayList3 = tL_shareThemeBackdrops != null ? tL_shareThemeBackdrops.backdrops : null;
                if (arrayList3 == null || arrayList3 == arrayList2 || (w29Var = i29Var.d) == null || i29Var.isFinished) {
                    return;
                }
                u29 u29Var = w29Var.n;
                if (u29Var != null && u29Var.a == 0 && (i4 = u29Var.f) >= 0) {
                    String[] strArr = ne0.a;
                    if (i4 < strArr.length) {
                        str = strArr[i4];
                        i2 = w29Var.N7;
                        if (i2 >= 0) {
                            String[] strArr2 = ne0.a;
                            if (i2 < strArr2.length) {
                                str2 = strArr2[i2];
                                if (ne0.a(arrayList3)) {
                                    if (str2 != null) {
                                        i3 = 0;
                                        while (true) {
                                            String[] strArr3 = ne0.a;
                                            if (i3 < strArr3.length) {
                                                if (!str2.equals(strArr3[i3])) {
                                                    i3++;
                                                }
                                            }
                                        }
                                    }
                                    i3 = w29.G9;
                                    w29Var.N7 = i3;
                                    if (str != null) {
                                        if (w29Var.r != null) {
                                            w29Var.r = null;
                                            w29Var.s = 1.0f;
                                        }
                                        int i6 = 0;
                                        while (true) {
                                            String[] strArr4 = ne0.a;
                                            if (i6 >= strArr4.length) {
                                                i6 = w29.G9;
                                            } else if (!str.equals(strArr4[i6])) {
                                                i6++;
                                            }
                                        }
                                        w29Var.n = w29.t(i6);
                                        e29 e29Var = w29Var.c;
                                        if (e29Var != null) {
                                            ((i29) e29Var.b).Z();
                                        }
                                    }
                                    w29Var.invalidate();
                                }
                                m29Var = i29Var.e;
                                if (m29Var == null || m29Var.F) {
                                    return;
                                }
                                if (m29Var.E) {
                                    m29Var.j();
                                    return;
                                }
                                if (m29Var.y) {
                                    return;
                                }
                                TLRPC.ShareTheme shareTheme = m29Var.I;
                                if (!(shareTheme instanceof TLRPC.TL_shareThemeEmojiBackdrop) || (((TLRPC.TL_shareThemeEmojiBackdrop) shareTheme).flags & 1) == 0) {
                                    return;
                                }
                                m29Var.a(shareTheme);
                                return;
                            }
                        }
                        str2 = null;
                        if (ne0.a(arrayList3)) {
                        }
                        m29Var = i29Var.e;
                        if (m29Var == null) {
                            return;
                        } else {
                            return;
                        }
                    }
                }
                str = null;
                i2 = w29Var.N7;
                if (i2 >= 0) {
                }
                str2 = null;
                if (ne0.a(arrayList3)) {
                }
                m29Var = i29Var.e;
                if (m29Var == null) {
                }
                break;
            case 15:
                w29 w29Var2 = (w29) this.b;
                t29 t29Var = (t29) this.c;
                Bitmap bitmap = (Bitmap) this.d;
                if (t29Var.G || bitmap == null) {
                    return;
                }
                t29Var.D = bitmap;
                w29Var2.invalidate();
                return;
            case 16:
                x46 x46Var = (x46) this.b;
                vc9 vc9Var = (vc9) this.c;
                String str6 = (String) this.d;
                if (x46Var != null) {
                    try {
                        if (((h56) x46Var).b.compareTo(w46.c) >= 0) {
                            vc9Var.a();
                            return;
                        }
                    } catch (u41 e2) {
                        Log.e("CarApp.Dispatch", "Serialization failure in ".concat(str6), e2);
                        return;
                    }
                }
                Log.w("CarApp.Dispatch", "Lifecycle is not at least created when dispatching " + vc9Var);
                return;
            case 17:
                IOnDoneCallback iOnDoneCallback = (IOnDoneCallback) this.b;
                String str7 = (String) this.c;
                try {
                    androidx.car.app.utils.e.d(str7.concat(" onSuccess"), new w68(iOnDoneCallback, ((vc9) this.d).a(), str7, b));
                    return;
                } catch (RuntimeException e3) {
                    androidx.car.app.utils.e.f(iOnDoneCallback, str7, e3);
                    okb.i(e3);
                    return;
                } catch (u41 e4) {
                    androidx.car.app.utils.e.f(iOnDoneCallback, str7, e4);
                    return;
                }
            case 18:
                hg9 hg9Var = (hg9) this.b;
                kf9 kf9Var = (kf9) this.c;
                hg9Var.r0(kf9Var, kf9Var.getContent(), false, (bw5) this.d);
                return;
            case 19:
                yf9 yf9Var = (yf9) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                String str8 = (String) this.d;
                HashMap hashMap = yf9Var.n;
                HashMap hashMap2 = yf9Var.p;
                HashMap hashMap3 = yf9Var.o;
                ArrayList arrayList4 = yf9Var.i;
                ArrayList arrayList5 = yf9Var.h;
                ArrayList arrayList6 = yf9Var.g;
                int i7 = yf9Var.a;
                ArrayList arrayList7 = yf9Var.e;
                yf9Var.B = -1;
                if (tLObject3 instanceof TL_stars.resaleStarGifts) {
                    TL_stars.resaleStarGifts resalestargifts = (TL_stars.resaleStarGifts) tLObject3;
                    ye7.t1(i7).k4(resalestargifts.users, false);
                    ye7.t1(i7).d4(resalestargifts.chats, false);
                    if (TextUtils.isEmpty(str8)) {
                        arrayList7.clear();
                        yf9Var.v = 0;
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
                        String str9 = str8;
                        if (starGift2 instanceof TL_stars.TL_starGiftUnique) {
                            TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift2;
                            if (sxa.E1(i7, tL_starGiftUnique) || ((yf9Var.x || yf9Var.y) && nv7.n(tL_starGiftUnique))) {
                                yf9Var.v++;
                            } else {
                                arrayList7.add(tL_starGiftUnique);
                            }
                        }
                        str8 = str9;
                    }
                    String str10 = str8;
                    yf9Var.f = Math.max(arrayList7.size(), resalestargifts.count - yf9Var.v);
                    yf9Var.A = arrayList7.size() >= yf9Var.f || TextUtils.isEmpty(resalestargifts.next_offset);
                    yf9Var.r = resalestargifts.next_offset;
                    yf9Var.z = false;
                    ArrayList<TL_stars.StarGiftAttribute> arrayList9 = resalestargifts.attributes;
                    if (arrayList9 != null && !arrayList9.isEmpty()) {
                        arrayList6.clear();
                        arrayList5.clear();
                        arrayList4.clear();
                        arrayList6.addAll(e0b.j(resalestargifts.attributes, TL_stars.starGiftAttributeModel.class));
                        arrayList5.addAll(e0b.j(resalestargifts.attributes, TL_stars.starGiftAttributeBackdrop.class));
                        arrayList4.addAll(e0b.j(resalestargifts.attributes, TL_stars.starGiftAttributePattern.class));
                        yf9Var.j = resalestargifts.attributes_hash;
                    }
                    if (!resalestargifts.counters.isEmpty() || TextUtils.isEmpty(str10)) {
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
                    rfc rfcVar = yf9Var.d;
                    if (rfcVar != null) {
                        rfcVar.a(Boolean.valueOf(z2));
                        return;
                    }
                    return;
                }
                return;
            case 20:
                hl9 hl9Var = (hl9) this.b;
                bw5 bw5Var2 = (bw5) this.c;
                po9 po9Var = (po9) this.d;
                if (hl9Var.r4 == bw5Var2) {
                    hl9Var.r4 = null;
                    if (hl9Var.K3 && hl9Var.q4 == po9Var && !po9Var.I.isEmpty()) {
                        hl9Var.K2();
                        return;
                    }
                    return;
                }
                return;
            case 21:
                hl9 hl9Var2 = (hl9) this.b;
                ml0 ml0Var = (ml0) this.c;
                ml0 ml0Var2 = (ml0) this.d;
                ArrayList arrayList11 = hl9Var2.x4;
                vk9 vk9Var = hl9Var2.v3;
                if (vk9Var == null || ml0Var == null || ml0Var2 == null) {
                    return;
                }
                int indexOf = arrayList11.indexOf(ml0Var);
                int indexOf2 = arrayList11.indexOf(ml0Var2);
                if (indexOf < 0 || indexOf2 < 0) {
                    return;
                }
                for (int i10 = 0; i10 < arrayList11.size(); i10++) {
                    ml0 ml0Var3 = (ml0) arrayList11.get(i10);
                    long j = ml0Var3.t;
                    if (j != 0) {
                        vk9Var.W(i10, ep9.l((TL_iv.RichText) hl9Var2.u3.get(Long.valueOf(j))));
                    } else {
                        vk9Var.W(i10, cp9.y(ml0Var3.b));
                    }
                }
                vk9Var.h0(Math.min(indexOf, indexOf2), Math.max(indexOf, indexOf2));
                return;
            case 22:
                ((hl9) this.b).f5((ml0) this.c, (String) this.d);
                return;
            case 23:
                xo9 xo9Var = (xo9) this.b;
                ml0 ml0Var4 = (ml0) this.c;
                bp9 bp9Var = (bp9) this.d;
                zo9 zo9Var = xo9Var.a.E;
                if (zo9Var != null) {
                    ((rk9) zo9Var).d(ml0Var4, bp9Var.a, bp9Var.b, bp9Var.c, bp9Var.d, bp9Var.e);
                    return;
                }
                return;
            case 24:
                rp9 rp9Var = (rp9) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.d;
                String str11 = rp9Var.b;
                int i11 = rp9Var.a;
                if (tLObject4 != null) {
                    iu6.d0(i11).k1(str11, (TLRPC.Document) tLObject4, false);
                } else {
                    rp9Var.a();
                    iu6.d0(i11).k1(str11, null, true);
                    if (tL_error3 != null) {
                        op7.f(i11).d(new op9(rp9Var, tL_error3, b2));
                    }
                }
                rp9Var.a();
                return;
            case 25:
                rq9 rq9Var = (rq9) this.b;
                HandlerThread handlerThread = (HandlerThread) this.c;
                CountDownLatch countDownLatch = (CountDownLatch) this.d;
                try {
                    rq9Var.i();
                    return;
                } finally {
                    handlerThread.quitSafely();
                    countDownLatch.countDown();
                }
            case 26:
                bs9 bs9Var = (bs9) this.b;
                xr9 xr9Var = (xr9) this.c;
                File file = (File) this.d;
                yr9 yr9Var = bs9Var.e;
                long j2 = xr9Var.a;
                inb inbVar = (inb) yr9Var;
                synchronized (inbVar) {
                    if (inbVar.d) {
                        return;
                    }
                    inbVar.c.put(Long.valueOf(j2), new gnb(file));
                    return;
                }
            case 27:
                bs9 bs9Var2 = (bs9) this.b;
                vq9 vq9Var = (vq9) this.c;
                File file2 = (File) this.d;
                Handler handler = bs9Var2.i;
                try {
                    vq9Var.c(file2);
                    bs9Var2.g();
                    long h = vq9Var.h();
                    bs9Var2.m.b("preview snapshot completed: durationMs=" + h + ", size=" + file2.length() + ", elapsedMs=" + bs9.f(bs9Var2.O));
                    handler.post(new pr9(bs9Var2, h, b2));
                    return;
                } catch (Exception e5) {
                    handler.post(new or9(bs9Var2, e5, (byte) 3));
                    return;
                }
            case 28:
                wt9 wt9Var = (wt9) this.b;
                TLObject tLObject5 = (TLObject) this.c;
                String str12 = (String) this.d;
                if (tLObject5 instanceof TL_phone.exportedGroupCallInvite) {
                    TL_phone.exportedGroupCallInvite exportedgroupcallinvite = (TL_phone.exportedGroupCallInvite) tLObject5;
                    if (!TextUtils.isEmpty(exportedgroupcallinvite.link)) {
                        wt9Var.i(exportedgroupcallinvite.link, false);
                        return;
                    }
                }
                wt9Var.i(str12, true);
                return;
            default:
                wt9 wt9Var2 = (wt9) this.b;
                TLObject tLObject6 = (TLObject) this.c;
                TLRPC.ChatFull chatFull2 = (TLRPC.ChatFull) this.d;
                if (tLObject6 instanceof TLRPC.TL_chatInviteExported) {
                    TLRPC.TL_chatInviteExported tL_chatInviteExported = (TLRPC.TL_chatInviteExported) tLObject6;
                    if (chatFull2 != null) {
                        chatFull2.exported_invite = tL_chatInviteExported;
                    }
                    wt9Var2.i(tL_chatInviteExported.link, true);
                    return;
                }
                return;
        }
    }
}
