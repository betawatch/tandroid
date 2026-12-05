// default package

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bc8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ bc8(ed8 ed8Var, TLRPC.TL_error tL_error, TLObject tLObject, boolean z) {
        this.a = (byte) 3;
        this.b = ed8Var;
        this.c = tL_error;
        this.d = tLObject;
    }

    private final void a() {
        ai5 ai5Var = (ai5) this.b;
        float[] fArr = (float[]) this.c;
        il9 il9Var = (il9) this.d;
        td9 td9Var = ai5Var.j1;
        float x = wx6.x((td9Var.computeVerticalScrollRange() - td9Var.computeVerticalScrollExtent()) - td9Var.computeVerticalScrollOffset(), pl.M(24.0f), 1.0f, 0.0f);
        if (fArr[0] != x) {
            fArr[0] = x;
            il9Var.invalidate();
        }
    }

    private final void b() {
        dp9 dp9Var = (dp9) this.b;
        ny5 ny5Var = (ny5) this.c;
        ls9 ls9Var = (ls9) this.d;
        if (dp9Var.r4 == ny5Var) {
            dp9Var.r4 = null;
            if (dp9Var.K3 && dp9Var.q4 == ls9Var && !ls9Var.I.isEmpty()) {
                dp9Var.O2();
            }
        }
    }

    private final void c() {
        dp9 dp9Var = (dp9) this.b;
        kl0 kl0Var = (kl0) this.c;
        kl0 kl0Var2 = (kl0) this.d;
        ArrayList arrayList = dp9Var.x4;
        ro9 ro9Var = dp9Var.v3;
        if (ro9Var == null || kl0Var == null || kl0Var2 == null) {
            return;
        }
        int indexOf = arrayList.indexOf(kl0Var);
        int indexOf2 = arrayList.indexOf(kl0Var2);
        if (indexOf < 0 || indexOf2 < 0) {
            return;
        }
        for (int i = 0; i < arrayList.size(); i++) {
            kl0 kl0Var3 = (kl0) arrayList.get(i);
            long j = kl0Var3.t;
            if (j != 0) {
                ro9Var.W(i, bt9.l((TL_iv.RichText) dp9Var.u3.get(Long.valueOf(j))));
            } else {
                ro9Var.W(i, zs9.y(kl0Var3.b));
            }
        }
        ro9Var.h0(Math.min(indexOf, indexOf2), Math.max(indexOf, indexOf2));
    }

    /* JADX WARN: Removed duplicated region for block: B:136:0x025c  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x026b  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x02b9  */
    /* JADX WARN: Removed duplicated region for block: B:406:0x0978  */
    /* JADX WARN: Removed duplicated region for block: B:414:0x09a3  */
    /* JADX WARN: Removed duplicated region for block: B:419:0x09fa  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        TLRPC.TL_availableReaction tL_availableReaction;
        boolean[] zArr;
        float f;
        boolean z;
        ImageReceiver imageReceiver;
        TLRPC.TL_availableReaction tL_availableReaction2;
        em emVar;
        TL_stories.StoryItem storyItem;
        TLRPC.MessageMedia messageMedia;
        TLRPC.Document document;
        TLRPC.Document document2;
        int i;
        JSONObject optJSONObject;
        String optString;
        TLRPC.Message message;
        boolean z2;
        z69 z69Var;
        String str;
        int i2;
        String str2;
        p69 p69Var;
        int i3;
        int i4;
        boolean z3;
        byte b = 4;
        qv1 qv1Var = null;
        switch (this.a) {
            case 0:
                cc8 cc8Var = (cc8) this.b;
                nb9 nb9Var = (nb9) this.c;
                View view = (View) this.d;
                wc8 wc8Var = cc8Var.a;
                wc8Var.o3 = true;
                vc8 vc8Var = wc8Var.I1;
                ImageReceiver imageReceiver2 = wc8Var.f3;
                boolean[] zArr2 = {false};
                qdb qdbVar = wc8Var.y0;
                qdbVar.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setListener(new dl(qdbVar, (byte) 2)).setDuration(150L).start();
                int M = pl.M(8.0f);
                qdb qdbVar2 = new qdb(wc8Var.getContext(), wc8Var.r1);
                wc8Var.y0 = qdbVar2;
                qdbVar2.setPadding(M, M, M, M);
                wc8Var.x0.addView(wc8Var.y0, j0f.e(40, 40, 3));
                em emVar2 = wc8Var.i3;
                if (emVar2 != null) {
                    emVar2.o(wc8Var);
                    wc8Var.i3 = null;
                }
                gm gmVar = wc8Var.g3;
                if (gmVar != null) {
                    gmVar.d(wc8Var);
                    wc8Var.g3 = null;
                }
                wc8Var.j3 = false;
                if (nb9Var.g != 0) {
                    wc8Var.j3 = true;
                    em emVar3 = new em(2, wc8Var.w2, nb9Var.g);
                    wc8Var.i3 = emVar3;
                    emVar3.b(wc8Var);
                } else if (nb9Var.f != null && (tL_availableReaction = (TLRPC.TL_availableReaction) sw6.d0(wc8Var.w2).r.get(nb9Var.f)) != null) {
                    wc8Var.h3.Y(null, null, lr5.b(tL_availableReaction.select_animation), "60_60", null, null, null, 0L, null, null, 0);
                    TLRPC.Document document3 = tL_availableReaction.around_animation;
                    String a = jb9.a();
                    lr5 b2 = lr5.b(document3);
                    zArr = zArr2;
                    f = 0.0f;
                    imageReceiver2.d0(b2, a, null, null, null, 0);
                    if (imageReceiver2.y() != null) {
                        imageReceiver2.y().J(0, false, true);
                    }
                    wc8Var.y0.setReaction(nb9Var);
                    if (wc8Var.x1) {
                        TL_stories.StoryItem storyItem2 = vc8Var.a;
                        if (storyItem2.sent_reaction == null) {
                            if (storyItem2.views == null) {
                                storyItem2.views = new TL_stories.TL_storyViews();
                            }
                            TL_stories.StoryItem storyItem3 = vc8Var.a;
                            TL_stories.StoryViews storyViews = storyItem3.views;
                            z = true;
                            storyViews.reactions_count++;
                            qb9.b(null, storyItem3.sent_reaction, storyViews);
                            wc8Var.k1(true);
                            if (nb9Var.g != 0 && (emVar = wc8Var.y0.f) != null) {
                                gm a2 = gm.a(emVar, false, z);
                                wc8Var.g3 = a2;
                                a2.f(wc8Var);
                            }
                            wc8Var.M1.i0(wc8Var.v1, vc8Var.a, nb9Var);
                            int[] iArr = new int[2];
                            view.getLocationInWindow(iArr);
                            int[] iArr2 = new int[2];
                            wc8Var.getLocationInWindow(iArr2);
                            wc8Var.q3 = iArr[0] - iArr2[0];
                            wc8Var.r3 = iArr[1] - iArr2[1];
                            wc8Var.s3 = view.getMeasuredHeight();
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                            wc8Var.p3 = f;
                            wc8Var.invalidate();
                            qdb qdbVar3 = wc8Var.y0;
                            qdbVar3.setAllowDrawReaction(false);
                            imageReceiver = qdbVar3.e;
                            if (nb9Var.g == 0 && (tL_availableReaction2 = (TLRPC.TL_availableReaction) sw6.d0(nic.t0).r.get(nb9Var.f)) != null) {
                                imageReceiver.d0(lr5.b(tL_availableReaction2.center_icon), "40_40_nolimit", null, "tgs", tL_availableReaction2, 1);
                                imageReceiver.M(0);
                            }
                            ofFloat.addUpdateListener(new vk(cc8Var, ofFloat, zArr, (byte) 4));
                            ofFloat.addListener(new j8(cc8Var, zArr, qdbVar3, (byte) 10));
                            ofFloat.setDuration(220L);
                            ofFloat.start();
                            wc8Var.Y0(false);
                            break;
                        }
                    }
                    z = true;
                    if (nb9Var.g != 0) {
                        gm a22 = gm.a(emVar, false, z);
                        wc8Var.g3 = a22;
                        a22.f(wc8Var);
                    }
                    wc8Var.M1.i0(wc8Var.v1, vc8Var.a, nb9Var);
                    int[] iArr3 = new int[2];
                    view.getLocationInWindow(iArr3);
                    int[] iArr22 = new int[2];
                    wc8Var.getLocationInWindow(iArr22);
                    wc8Var.q3 = iArr3[0] - iArr22[0];
                    wc8Var.r3 = iArr3[1] - iArr22[1];
                    wc8Var.s3 = view.getMeasuredHeight();
                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                    wc8Var.p3 = f;
                    wc8Var.invalidate();
                    qdb qdbVar32 = wc8Var.y0;
                    qdbVar32.setAllowDrawReaction(false);
                    imageReceiver = qdbVar32.e;
                    if (nb9Var.g == 0) {
                        imageReceiver.d0(lr5.b(tL_availableReaction2.center_icon), "40_40_nolimit", null, "tgs", tL_availableReaction2, 1);
                        imageReceiver.M(0);
                    }
                    ofFloat2.addUpdateListener(new vk(cc8Var, ofFloat2, zArr, (byte) 4));
                    ofFloat2.addListener(new j8(cc8Var, zArr, qdbVar32, (byte) 10));
                    ofFloat2.setDuration(220L);
                    ofFloat2.start();
                    wc8Var.Y0(false);
                }
                zArr = zArr2;
                f = 0.0f;
                wc8Var.y0.setReaction(nb9Var);
                if (wc8Var.x1) {
                }
                z = true;
                if (nb9Var.g != 0) {
                }
                wc8Var.M1.i0(wc8Var.v1, vc8Var.a, nb9Var);
                int[] iArr32 = new int[2];
                view.getLocationInWindow(iArr32);
                int[] iArr222 = new int[2];
                wc8Var.getLocationInWindow(iArr222);
                wc8Var.q3 = iArr32[0] - iArr222[0];
                wc8Var.r3 = iArr32[1] - iArr222[1];
                wc8Var.s3 = view.getMeasuredHeight();
                ValueAnimator ofFloat22 = ValueAnimator.ofFloat(0.0f, 1.0f);
                wc8Var.p3 = f;
                wc8Var.invalidate();
                qdb qdbVar322 = wc8Var.y0;
                qdbVar322.setAllowDrawReaction(false);
                imageReceiver = qdbVar322.e;
                if (nb9Var.g == 0) {
                }
                ofFloat22.addUpdateListener(new vk(cc8Var, ofFloat22, zArr, (byte) 4));
                ofFloat22.addListener(new j8(cc8Var, zArr, qdbVar322, (byte) 10));
                ofFloat22.setDuration(220L);
                ofFloat22.start();
                wc8Var.Y0(false);
                break;
            case 1:
                zcb zcbVar = (zcb) this.b;
                TL_stories.StoryItem storyItem4 = (TL_stories.StoryItem) this.c;
                fkc fkcVar = (fkc) this.d;
                for (int i5 = 0; i5 < zcbVar.i.size(); i5++) {
                    e97 e97Var = (e97) zcbVar.i.get(i5);
                    if (e97Var != null && (storyItem = e97Var.l) != null && (messageMedia = storyItem.media) != null && (document = storyItem4.media.document) != null && (document2 = messageMedia.document) != null && document2.id == document.id) {
                        fkcVar.a(document2);
                        break;
                    }
                }
                fkcVar.a(null);
                break;
            case 2:
                rc8 rc8Var = (rc8) this.b;
                w73 w73Var = (w73) this.c;
                TL_stories.StoryItem storyItem5 = (TL_stories.StoryItem) this.d;
                wc8 wc8Var2 = rc8Var.x;
                rj.P(wc8Var2.getContext(), null, w73Var, new wa8((Object) rc8Var, (Object) storyItem5, (Object) w73Var, (byte) 1));
                rc8 rc8Var2 = wc8Var2.n1;
                if (rc8Var2 != null) {
                    rc8Var2.a();
                    break;
                }
                break;
            case 3:
                ed8 ed8Var = (ed8) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                TLObject tLObject = (TLObject) this.d;
                if (tL_error == null) {
                    ed8Var.n1 = (TLRPC.TL_chatInviteExported) tLObject;
                    TLRPC.ChatFull N0 = kh7.s1(ed8Var.a).N0(ed8Var.l1);
                    if (N0 != null) {
                        N0.exported_invite = ed8Var.n1;
                    }
                    ed8Var.k1.setLink(ed8Var.n1.link);
                }
                ed8Var.m1 = false;
                break;
            case 4:
                PhotoViewer photoViewer = (PhotoViewer) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                hg8 hg8Var = (hg8) this.d;
                Drawable[] drawableArr = PhotoViewer.e9;
                photoViewer.B4.f0(bitmap);
                photoViewer.s5.setUndoCutState(true);
                photoViewer.k2(true, true);
                pl.r(hg8Var);
                pl.f3(hg8Var, 800L);
                break;
            case 5:
                PhotoViewer photoViewer2 = (PhotoViewer) this.b;
                or5 or5Var = (or5) this.c;
                String str3 = (String) this.d;
                Drawable[] drawableArr2 = PhotoViewer.e9;
                or5Var.a();
                if (str3.equals(photoViewer2.B4.R)) {
                    photoViewer2.v4 = (byte) 2;
                    photoViewer2.w4 = str3;
                    break;
                }
                break;
            case 6:
                PhotoViewer photoViewer3 = (PhotoViewer) this.b;
                boolean[] zArr3 = (boolean[]) this.c;
                bh8 bh8Var = (bh8) this.d;
                Drawable[] drawableArr3 = PhotoViewer.e9;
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
                    bh8Var.run();
                    break;
                }
                break;
            case 7:
                zi8 zi8Var = (zi8) this.b;
                zi8 zi8Var2 = (zi8) this.c;
                int[] iArr4 = (int[]) this.d;
                PhotoViewer photoViewer4 = zi8Var.d;
                if (photoViewer4.E != null && zi8Var2 == photoViewer4.D8) {
                    photoViewer4.D8 = null;
                    photoViewer4.w8 = iArr4[5];
                    photoViewer4.o8 = iArr4[4];
                    photoViewer4.p8 = iArr4[7];
                    float f2 = photoViewer4.m8 / 8;
                    PhotoViewer photoViewer5 = zi8Var.d;
                    photoViewer4.x8 = (long) ((f2 * photoViewer5.o8) / 1000.0f);
                    boolean z4 = photoViewer5.q8;
                    PhotoViewer photoViewer6 = zi8Var.d;
                    if (z4) {
                        photoViewer6.h8 = iArr4[8];
                        photoViewer6.S2();
                        if (zi8Var.d.e8 > zi8Var.d.f8 - 1) {
                            PhotoViewer photoViewer7 = zi8Var.d;
                            photoViewer7.e8 = photoViewer7.f8 - 1;
                        }
                        PhotoViewer photoViewer8 = zi8Var.d;
                        if (!photoViewer8.I4) {
                            ylc ylcVar = photoViewer8.k1;
                            boolean z5 = photoViewer8.f8 > 1;
                            PhotoViewer photoViewer9 = zi8Var.d;
                            ylcVar.a(Math.min(photoViewer9.k8, zi8Var.d.l8), z5, photoViewer9.r);
                        }
                        if (e21.a) {
                            StringBuilder sb = new StringBuilder("compressionsCount = ");
                            sb.append(zi8Var.d.f8);
                            sb.append(" w = ");
                            sb.append(zi8Var.d.i8);
                            sb.append(" h = ");
                            sb.append(zi8Var.d.j8);
                            sb.append(" r = ");
                            a10.q(zi8Var.d.h8, sb);
                        }
                        zi8Var.d.U7.invalidate();
                    } else {
                        if (photoViewer6.I4) {
                            i = 0;
                        } else {
                            ylc ylcVar2 = photoViewer6.k1;
                            boolean z6 = photoViewer6.r;
                            int min = Math.min(photoViewer6.k8, zi8Var.d.l8);
                            i = 0;
                            ylcVar2.a(min, false, z6);
                        }
                        zi8Var.d.f8 = i;
                    }
                    zi8Var.d.P2();
                    zi8Var.d.J2();
                    break;
                }
                break;
            case 8:
                fv fvVar = (fv) this.b;
                String str4 = (String) this.c;
                WebResourceRequest webResourceRequest = (WebResourceRequest) this.d;
                xi8 xi8Var = (xi8) fvVar.b;
                try {
                    HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str4).openConnection();
                    httpURLConnection.setRequestMethod("POST");
                    for (Map.Entry<String, String> entry : webResourceRequest.getRequestHeaders().entrySet()) {
                        httpURLConnection.addRequestProperty(entry.getKey(), entry.getValue());
                    }
                    httpURLConnection.setDoOutput(true);
                    OutputStream outputStream = httpURLConnection.getOutputStream();
                    outputStream.write(new JSONObject().put("context", new JSONObject().put("client", new JSONObject().put("userAgent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/105.0.0.0 Safari/537.36,gzip(gfe)").put("clientName", "WEB").put("clientVersion", webResourceRequest.getRequestHeaders().get("X-Youtube-Client-Version")).put("osName", "Windows").put("osVersion", "10.0").put("originalUrl", "https://www.youtube.com/watch?v=" + xi8Var.x).put("platform", "DESKTOP"))).put("videoId", xi8Var.x).toString().getBytes("UTF-8"));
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
                                if (xi8Var.I == 0) {
                                    xi8Var.s = optString;
                                    break;
                                } else {
                                    xi8Var.g(optString);
                                    break;
                                }
                            }
                        } else {
                            byteArrayOutputStream.write(bArr, 0, read);
                        }
                    }
                } catch (Exception e) {
                    ef4.g(e, true);
                    return;
                }
                break;
            case 9:
                xo8 xo8Var = (xo8) this.b;
                bw1 bw1Var = (bw1) this.c;
                TLRPC.PollAnswer pollAnswer = (TLRPC.PollAnswer) this.d;
                e97 e97Var2 = xo8Var.I;
                byte[] bArr2 = pollAnswer.option;
                if (e97Var2 != null && (message = e97Var2.k) != null && (message.media instanceof TLRPC.TL_messageMediaPoll)) {
                    e97.B0(message);
                    qv1Var = new qv1();
                    qv1Var.a = e97Var2;
                    qv1Var.b = -1;
                    qv1Var.c = -1;
                    qv1Var.h = true;
                    qv1Var.e = bArr2;
                    qv1Var.f();
                }
                bw1Var.ec(e97Var2, qv1Var);
                xo8Var.b(false);
                break;
            case 10:
                jp8 jp8Var = (jp8) this.b;
                ip8 ip8Var = (ip8) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                if (jp8Var.isShowing()) {
                    jp8Var.q1.remove(ip8Var);
                    if (tLObject2 != null) {
                        TLRPC.TL_messages_votesList tL_messages_votesList = (TLRPC.TL_messages_votesList) tLObject2;
                        kh7.s1(jp8Var.a).k4(tL_messages_votesList.users, false);
                        ip8Var.b.addAll(tL_messages_votesList.votes);
                        ip8Var.c = tL_messages_votesList.next_offset;
                        jp8Var.y0(null);
                        jp8Var.i1.X(true);
                        break;
                    }
                }
                break;
            case 11:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                premiumPreviewFragment.getClass();
                if (tL_error2 != null) {
                    c41.e0(tL_error2);
                    break;
                } else if (!(tLObject3 instanceof TLRPC.TL_boolTrue)) {
                    wub.y(null, 2131743475, c41.b0(premiumPreviewFragment), null);
                    break;
                }
                break;
            case 12:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                String str5 = (String) this.c;
                String str6 = (String) this.d;
                RectF rectF = ProfileActivity.a7;
                if (pl.g(str5)) {
                    c41.b0(profileActivity).i(str6).j();
                    break;
                }
                break;
            case 13:
                ProfileActivity profileActivity2 = (ProfileActivity) this.b;
                rr1 rr1Var = (rr1) this.c;
                bw1 bw1Var2 = (bw1) this.d;
                RectF rectF2 = ProfileActivity.a7;
                p92 p92Var = rr1Var.e;
                ViewGroup viewGroup = (ViewGroup) bw1Var2.fragmentView;
                RectF rectF3 = pqc.h;
                pqc.c(p92Var, viewGroup, rectF3);
                profileActivity2.k6 = rectF3.left;
                profileActivity2.W1();
                break;
            case 14:
                ProfileActivity profileActivity3 = (ProfileActivity) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                HashSet hashSet = (HashSet) this.d;
                RectF rectF4 = ProfileActivity.a7;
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
                            tL_chatParticipant.inviter_id = nic.h(profileActivity3.getAccountInstance().a).n;
                            profileActivity3.v2.participants.participants.add(tL_chatParticipant);
                        }
                        profileActivity3.v2.participants_count++;
                        profileActivity3.getMessagesController().j4(user, false, false);
                    }
                }
                profileActivity3.Z3(true, false);
                break;
            case 15:
                c41.D((xg1) this.b, (TLRPC.User) this.c, ((TLRPC.Chat) this.d).title).j();
                break;
            case 16:
                ana anaVar = (ana) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                e eVar = (e) this.d;
                anaVar.I = -1;
                if (tL_error3 != null) {
                    c41.b0(eVar).g0(tL_error3, false);
                    break;
                }
                break;
            case 17:
                s09 s09Var = (s09) this.b;
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) this.c;
                k15 k15Var = (k15) this.d;
                if (s09Var.d || !savedStarGift.pinned_to_top || savedStarGift.unsaved) {
                    z2 = true;
                } else {
                    z2 = true;
                    k15Var.d(false, true);
                    s09Var.e.r(savedStarGift, false, false);
                }
                savedStarGift.unsaved ^= z2;
                k15Var.i(savedStarGift, z2, s09Var.d);
                s09Var.a.e.n(savedStarGift, savedStarGift.unsaved);
                TL_stars.saveStarGift savestargift = new TL_stars.saveStarGift();
                savestargift.stargift = s09Var.e.h(savedStarGift);
                savestargift.unsave = savedStarGift.unsaved;
                ConnectionsManager.getInstance(s09Var.b).sendRequest(savestargift, null);
                break;
            case 18:
                s09 s09Var2 = (s09) this.b;
                TL_stars.SavedStarGift savedStarGift2 = (TL_stars.SavedStarGift) this.c;
                ny5 ny5Var = (ny5) this.d;
                ana anaVar2 = s09Var2.a;
                anaVar2.e.k(s09Var2.e.d, savedStarGift2);
                ny5Var.v();
                anaVar2.q();
                TL_stars.TL_starGiftCollection c = anaVar2.e.c(s09Var2.e.d);
                if (c != null) {
                    c41.b0(anaVar2.a).R(savedStarGift2.gift.getDocument(), pl.U2(ag6.a0(null, null, 2131749987, d2b.o1(savedStarGift2.gift), c.title))).j();
                    break;
                }
                break;
            case 19:
                j29 j29Var = (j29) this.b;
                j29Var.V = new d29((e) this.c, (TL_wallet.card) this.d, (byte) 0);
                j29Var.dismiss();
                break;
            case 20:
                l69 l69Var = (l69) this.b;
                j59 j59Var = (j59) this.c;
                ArrayList<TLRPC.TL_shareThemeBackdropOption> arrayList2 = (ArrayList) this.d;
                TLRPC.TL_shareThemeBackdrops tL_shareThemeBackdrops = j59Var.b;
                ArrayList<TLRPC.TL_shareThemeBackdropOption> arrayList3 = tL_shareThemeBackdrops != null ? tL_shareThemeBackdrops.backdrops : null;
                if (arrayList3 != null && arrayList3 != arrayList2 && (z69Var = l69Var.d) != null && !l69Var.isFinished) {
                    x69 x69Var = z69Var.n;
                    if (x69Var != null && x69Var.a == 0 && (i4 = x69Var.f) >= 0) {
                        String[] strArr = le0.a;
                        if (i4 < strArr.length) {
                            str = strArr[i4];
                            i2 = z69Var.N7;
                            if (i2 >= 0) {
                                String[] strArr2 = le0.a;
                                if (i2 < strArr2.length) {
                                    str2 = strArr2[i2];
                                    if (le0.a(arrayList3)) {
                                        if (str2 != null) {
                                            i3 = 0;
                                            while (true) {
                                                String[] strArr3 = le0.a;
                                                if (i3 < strArr3.length) {
                                                    if (!str2.equals(strArr3[i3])) {
                                                        i3++;
                                                    }
                                                }
                                            }
                                            z69Var.N7 = i3;
                                            if (str != null) {
                                                if (z69Var.r != null) {
                                                    z69Var.r = null;
                                                    z69Var.s = 1.0f;
                                                }
                                                int i7 = 0;
                                                while (true) {
                                                    String[] strArr4 = le0.a;
                                                    if (i7 >= strArr4.length) {
                                                        i7 = z69.G9;
                                                    } else if (!str.equals(strArr4[i7])) {
                                                        i7++;
                                                    }
                                                }
                                                z69Var.n = z69.t(i7);
                                                ct8 ct8Var = z69Var.c;
                                                if (ct8Var != null) {
                                                    ((l69) ct8Var.b).Z();
                                                }
                                            }
                                            z69Var.invalidate();
                                        }
                                        i3 = z69.G9;
                                        z69Var.N7 = i3;
                                        if (str != null) {
                                        }
                                        z69Var.invalidate();
                                    }
                                    p69Var = l69Var.e;
                                    if (p69Var != null && !p69Var.F) {
                                        if (p69Var.E) {
                                            p69Var.j();
                                            break;
                                        } else if (!p69Var.y) {
                                            TLRPC.ShareTheme shareTheme = p69Var.I;
                                            if ((shareTheme instanceof TLRPC.TL_shareThemeEmojiBackdrop) && (((TLRPC.TL_shareThemeEmojiBackdrop) shareTheme).flags & 1) != 0) {
                                                p69Var.a(shareTheme);
                                                break;
                                            }
                                        }
                                    }
                                }
                            }
                            str2 = null;
                            if (le0.a(arrayList3)) {
                            }
                            p69Var = l69Var.e;
                            if (p69Var != null) {
                            }
                        }
                    }
                    str = null;
                    i2 = z69Var.N7;
                    if (i2 >= 0) {
                    }
                    str2 = null;
                    if (le0.a(arrayList3)) {
                    }
                    p69Var = l69Var.e;
                    if (p69Var != null) {
                    }
                }
                break;
            case 21:
                z69 z69Var2 = (z69) this.b;
                w69 w69Var = (w69) this.c;
                Bitmap bitmap2 = (Bitmap) this.d;
                if (!w69Var.G && bitmap2 != null) {
                    w69Var.D = bitmap2;
                    z69Var2.invalidate();
                    break;
                }
                break;
            case 22:
                h76 h76Var = (h76) this.b;
                sg9 sg9Var = (sg9) this.c;
                String str7 = (String) this.d;
                if (h76Var != null) {
                    try {
                        if (((r76) h76Var).b.compareTo(g76.c) >= 0) {
                            sg9Var.a();
                            break;
                        }
                    } catch (t41 e2) {
                        Log.e("CarApp.Dispatch", "Serialization failure in ".concat(str7), e2);
                        return;
                    }
                }
                Log.w("CarApp.Dispatch", "Lifecycle is not at least created when dispatching " + sg9Var);
            case 23:
                IOnDoneCallback iOnDoneCallback = (IOnDoneCallback) this.b;
                String str8 = (String) this.c;
                try {
                    androidx.car.app.utils.e.d(str8.concat(" onSuccess"), new wa8(iOnDoneCallback, ((sg9) this.d).a(), str8, b));
                    break;
                } catch (RuntimeException e3) {
                    androidx.car.app.utils.e.f(iOnDoneCallback, str8, e3);
                    xob.d(e3);
                    return;
                } catch (t41 e4) {
                    androidx.car.app.utils.e.f(iOnDoneCallback, str8, e4);
                    return;
                }
            case 24:
                ek9 ek9Var = (ek9) this.b;
                hj9 hj9Var = (hj9) this.c;
                ek9Var.r0(hj9Var, hj9Var.getContent(), false, (ny5) this.d);
                break;
            case 25:
                vj9 vj9Var = (vj9) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                String str9 = (String) this.d;
                HashMap hashMap = vj9Var.n;
                HashMap hashMap2 = vj9Var.p;
                HashMap hashMap3 = vj9Var.o;
                ArrayList arrayList4 = vj9Var.i;
                ArrayList arrayList5 = vj9Var.h;
                ArrayList arrayList6 = vj9Var.g;
                int i8 = vj9Var.a;
                ArrayList arrayList7 = vj9Var.e;
                vj9Var.B = -1;
                if (tLObject4 instanceof TL_stars.resaleStarGifts) {
                    TL_stars.resaleStarGifts resalestargifts = (TL_stars.resaleStarGifts) tLObject4;
                    kh7.s1(i8).k4(resalestargifts.users, false);
                    kh7.s1(i8).d4(resalestargifts.chats, false);
                    if (TextUtils.isEmpty(str9)) {
                        arrayList7.clear();
                        vj9Var.v = 0;
                        z3 = true;
                    } else {
                        z3 = false;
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
                            if (d2b.y1(i8, tL_starGiftUnique) || ((vj9Var.x || vj9Var.y) && pz7.o(tL_starGiftUnique))) {
                                vj9Var.v++;
                            } else {
                                arrayList7.add(tL_starGiftUnique);
                            }
                        }
                        str9 = str10;
                    }
                    String str11 = str9;
                    vj9Var.f = Math.max(arrayList7.size(), resalestargifts.count - vj9Var.v);
                    vj9Var.A = arrayList7.size() >= vj9Var.f || TextUtils.isEmpty(resalestargifts.next_offset);
                    vj9Var.r = resalestargifts.next_offset;
                    vj9Var.z = false;
                    ArrayList<TL_stars.StarGiftAttribute> arrayList9 = resalestargifts.attributes;
                    if (arrayList9 != null && !arrayList9.isEmpty()) {
                        arrayList6.clear();
                        arrayList5.clear();
                        arrayList4.clear();
                        arrayList6.addAll(o4b.j(resalestargifts.attributes, TL_stars.starGiftAttributeModel.class));
                        arrayList5.addAll(o4b.j(resalestargifts.attributes, TL_stars.starGiftAttributeBackdrop.class));
                        arrayList4.addAll(o4b.j(resalestargifts.attributes, TL_stars.starGiftAttributePattern.class));
                        vj9Var.j = resalestargifts.attributes_hash;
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
                    fkc fkcVar2 = vj9Var.d;
                    if (fkcVar2 != null) {
                        fkcVar2.a(Boolean.valueOf(z3));
                        break;
                    }
                }
                break;
            case 26:
                a();
                break;
            case 27:
                b();
                break;
            case 28:
                c();
                break;
            default:
                ((dp9) this.b).j5((kl0) this.c, (String) this.d);
                break;
        }
    }

    public /* synthetic */ bc8(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
