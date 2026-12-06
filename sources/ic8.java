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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class ic8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ic8(ld8 ld8Var, TLRPC.TL_error tL_error, TLObject tLObject, boolean z) {
        this.a = (byte) 3;
        this.b = ld8Var;
        this.c = tL_error;
        this.d = tLObject;
    }

    private final void a() {
        gi5 gi5Var = (gi5) this.b;
        float[] fArr = (float[]) this.c;
        tl9 tl9Var = (tl9) this.d;
        ce9 ce9Var = gi5Var.j1;
        float w = ez6.w((ce9Var.computeVerticalScrollRange() - ce9Var.computeVerticalScrollExtent()) - ce9Var.computeVerticalScrollOffset(), ul.M(24.0f), 1.0f, 0.0f);
        if (fArr[0] != w) {
            fArr[0] = w;
            tl9Var.invalidate();
        }
    }

    private final void b() {
        op9 op9Var = (op9) this.b;
        sy5 sy5Var = (sy5) this.c;
        ws9 ws9Var = (ws9) this.d;
        if (op9Var.s4 == sy5Var) {
            op9Var.s4 = null;
            if (op9Var.L3 && op9Var.r4 == ws9Var && !ws9Var.I.isEmpty()) {
                op9Var.P2();
            }
        }
    }

    private final void c() {
        op9 op9Var = (op9) this.b;
        ql0 ql0Var = (ql0) this.c;
        ql0 ql0Var2 = (ql0) this.d;
        ArrayList arrayList = op9Var.y4;
        cp9 cp9Var = op9Var.w3;
        if (cp9Var == null || ql0Var == null || ql0Var2 == null) {
            return;
        }
        int indexOf = arrayList.indexOf(ql0Var);
        int indexOf2 = arrayList.indexOf(ql0Var2);
        if (indexOf < 0 || indexOf2 < 0) {
            return;
        }
        for (int i = 0; i < arrayList.size(); i++) {
            ql0 ql0Var3 = (ql0) arrayList.get(i);
            long j = ql0Var3.t;
            if (j != 0) {
                cp9Var.W(i, mt9.l((TL_iv.RichText) op9Var.v3.get(Long.valueOf(j))));
            } else {
                cp9Var.W(i, kt9.y(ql0Var3.b));
            }
        }
        cp9Var.h0(Math.min(indexOf, indexOf2), Math.max(indexOf, indexOf2));
    }

    /* JADX WARN: Removed duplicated region for block: B:136:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x02ba  */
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
        jm jmVar;
        TL_stories.StoryItem storyItem;
        TLRPC.MessageMedia messageMedia;
        TLRPC.Document document;
        TLRPC.Document document2;
        int i;
        JSONObject optJSONObject;
        String optString;
        TLRPC.Message message;
        boolean z2;
        i79 i79Var;
        String str;
        int i2;
        String str2;
        y69 y69Var;
        int i3;
        int i4;
        boolean z3;
        byte b = 4;
        vv1 vv1Var = null;
        switch (this.a) {
            case 0:
                jc8 jc8Var = (jc8) this.b;
                wb9 wb9Var = (wb9) this.c;
                View view = (View) this.d;
                dd8 dd8Var = jc8Var.a;
                dd8Var.U2 = true;
                cd8 cd8Var = dd8Var.o1;
                ImageReceiver imageReceiver2 = dd8Var.L2;
                boolean[] zArr2 = {false};
                zdb zdbVar = dd8Var.e0;
                zdbVar.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setListener(new il(zdbVar, (byte) 2)).setDuration(150L).start();
                int M = ul.M(8.0f);
                zdb zdbVar2 = new zdb(dd8Var.getContext(), dd8Var.X0);
                dd8Var.e0 = zdbVar2;
                zdbVar2.setPadding(M, M, M, M);
                dd8Var.d0.addView(dd8Var.e0, n0f.e(40, 40, 3));
                jm jmVar2 = dd8Var.O2;
                if (jmVar2 != null) {
                    jmVar2.o(dd8Var);
                    dd8Var.O2 = null;
                }
                lm lmVar = dd8Var.M2;
                if (lmVar != null) {
                    lmVar.d(dd8Var);
                    dd8Var.M2 = null;
                }
                dd8Var.P2 = false;
                if (wb9Var.g != 0) {
                    dd8Var.P2 = true;
                    jm jmVar3 = new jm(2, dd8Var.c2, wb9Var.g);
                    dd8Var.O2 = jmVar3;
                    jmVar3.b(dd8Var);
                } else if (wb9Var.f != null && (tL_availableReaction = (TLRPC.TL_availableReaction) yw6.d0(dd8Var.c2).r.get(wb9Var.f)) != null) {
                    dd8Var.N2.Y(null, null, sr5.b(tL_availableReaction.select_animation), "60_60", null, null, null, 0L, null, null, 0);
                    TLRPC.Document document3 = tL_availableReaction.around_animation;
                    String a = sb9.a();
                    sr5 b2 = sr5.b(document3);
                    zArr = zArr2;
                    f = 0.0f;
                    imageReceiver2.d0(b2, a, null, null, null, 0);
                    if (imageReceiver2.y() != null) {
                        imageReceiver2.y().J(0, false, true);
                    }
                    dd8Var.e0.setReaction(wb9Var);
                    if (dd8Var.d1) {
                        TL_stories.StoryItem storyItem2 = cd8Var.a;
                        if (storyItem2.sent_reaction == null) {
                            if (storyItem2.views == null) {
                                storyItem2.views = new TL_stories.TL_storyViews();
                            }
                            TL_stories.StoryItem storyItem3 = cd8Var.a;
                            TL_stories.StoryViews storyViews = storyItem3.views;
                            z = true;
                            storyViews.reactions_count++;
                            zb9.b(null, storyItem3.sent_reaction, storyViews);
                            dd8Var.c1(true);
                            if (wb9Var.g != 0 && (jmVar = dd8Var.e0.f) != null) {
                                lm a2 = lm.a(jmVar, false, z);
                                dd8Var.M2 = a2;
                                a2.f(dd8Var);
                            }
                            dd8Var.s1.i0(dd8Var.b1, cd8Var.a, wb9Var);
                            int[] iArr = new int[2];
                            view.getLocationInWindow(iArr);
                            int[] iArr2 = new int[2];
                            dd8Var.getLocationInWindow(iArr2);
                            dd8Var.W2 = iArr[0] - iArr2[0];
                            dd8Var.X2 = iArr[1] - iArr2[1];
                            dd8Var.Y2 = view.getMeasuredHeight();
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                            dd8Var.V2 = f;
                            dd8Var.invalidate();
                            zdb zdbVar3 = dd8Var.e0;
                            zdbVar3.setAllowDrawReaction(false);
                            imageReceiver = zdbVar3.e;
                            if (wb9Var.g == 0 && (tL_availableReaction2 = (TLRPC.TL_availableReaction) yw6.d0(uic.t0).r.get(wb9Var.f)) != null) {
                                imageReceiver.d0(sr5.b(tL_availableReaction2.center_icon), "40_40_nolimit", null, "tgs", tL_availableReaction2, 1);
                                imageReceiver.M(0);
                            }
                            ofFloat.addUpdateListener(new id(jc8Var, ofFloat, zArr, (byte) 5));
                            ofFloat.addListener(new k8(jc8Var, zArr, zdbVar3, (byte) 10));
                            ofFloat.setDuration(220L);
                            ofFloat.start();
                            dd8Var.Q0(false);
                            break;
                        }
                    }
                    z = true;
                    if (wb9Var.g != 0) {
                        lm a22 = lm.a(jmVar, false, z);
                        dd8Var.M2 = a22;
                        a22.f(dd8Var);
                    }
                    dd8Var.s1.i0(dd8Var.b1, cd8Var.a, wb9Var);
                    int[] iArr3 = new int[2];
                    view.getLocationInWindow(iArr3);
                    int[] iArr22 = new int[2];
                    dd8Var.getLocationInWindow(iArr22);
                    dd8Var.W2 = iArr3[0] - iArr22[0];
                    dd8Var.X2 = iArr3[1] - iArr22[1];
                    dd8Var.Y2 = view.getMeasuredHeight();
                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                    dd8Var.V2 = f;
                    dd8Var.invalidate();
                    zdb zdbVar32 = dd8Var.e0;
                    zdbVar32.setAllowDrawReaction(false);
                    imageReceiver = zdbVar32.e;
                    if (wb9Var.g == 0) {
                        imageReceiver.d0(sr5.b(tL_availableReaction2.center_icon), "40_40_nolimit", null, "tgs", tL_availableReaction2, 1);
                        imageReceiver.M(0);
                    }
                    ofFloat2.addUpdateListener(new id(jc8Var, ofFloat2, zArr, (byte) 5));
                    ofFloat2.addListener(new k8(jc8Var, zArr, zdbVar32, (byte) 10));
                    ofFloat2.setDuration(220L);
                    ofFloat2.start();
                    dd8Var.Q0(false);
                }
                zArr = zArr2;
                f = 0.0f;
                dd8Var.e0.setReaction(wb9Var);
                if (dd8Var.d1) {
                }
                z = true;
                if (wb9Var.g != 0) {
                }
                dd8Var.s1.i0(dd8Var.b1, cd8Var.a, wb9Var);
                int[] iArr32 = new int[2];
                view.getLocationInWindow(iArr32);
                int[] iArr222 = new int[2];
                dd8Var.getLocationInWindow(iArr222);
                dd8Var.W2 = iArr32[0] - iArr222[0];
                dd8Var.X2 = iArr32[1] - iArr222[1];
                dd8Var.Y2 = view.getMeasuredHeight();
                ValueAnimator ofFloat22 = ValueAnimator.ofFloat(0.0f, 1.0f);
                dd8Var.V2 = f;
                dd8Var.invalidate();
                zdb zdbVar322 = dd8Var.e0;
                zdbVar322.setAllowDrawReaction(false);
                imageReceiver = zdbVar322.e;
                if (wb9Var.g == 0) {
                }
                ofFloat22.addUpdateListener(new id(jc8Var, ofFloat22, zArr, (byte) 5));
                ofFloat22.addListener(new k8(jc8Var, zArr, zdbVar322, (byte) 10));
                ofFloat22.setDuration(220L);
                ofFloat22.start();
                dd8Var.Q0(false);
                break;
            case 1:
                idb idbVar = (idb) this.b;
                TL_stories.StoryItem storyItem4 = (TL_stories.StoryItem) this.c;
                mkc mkcVar = (mkc) this.d;
                for (int i5 = 0; i5 < idbVar.i.size(); i5++) {
                    k97 k97Var = (k97) idbVar.i.get(i5);
                    if (k97Var != null && (storyItem = k97Var.l) != null && (messageMedia = storyItem.media) != null && (document = storyItem4.media.document) != null && (document2 = messageMedia.document) != null && document2.id == document.id) {
                        mkcVar.a(document2);
                        break;
                    }
                }
                mkcVar.a(null);
                break;
            case 2:
                yc8 yc8Var = (yc8) this.b;
                b83 b83Var = (b83) this.c;
                TL_stories.StoryItem storyItem5 = (TL_stories.StoryItem) this.d;
                dd8 dd8Var2 = yc8Var.x;
                xj.P(dd8Var2.getContext(), null, b83Var, new db8((Object) yc8Var, (Object) storyItem5, (Object) b83Var, (byte) 1));
                yc8 yc8Var2 = dd8Var2.T0;
                if (yc8Var2 != null) {
                    yc8Var2.a();
                    break;
                }
                break;
            case 3:
                ld8 ld8Var = (ld8) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                TLObject tLObject = (TLObject) this.d;
                if (tL_error == null) {
                    ld8Var.n1 = (TLRPC.TL_chatInviteExported) tLObject;
                    TLRPC.ChatFull N0 = qh7.s1(ld8Var.a).N0(ld8Var.l1);
                    if (N0 != null) {
                        N0.exported_invite = ld8Var.n1;
                    }
                    ld8Var.k1.setLink(ld8Var.n1.link);
                }
                ld8Var.m1 = false;
                break;
            case 4:
                PhotoViewer photoViewer = (PhotoViewer) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                og8 og8Var = (og8) this.d;
                Drawable[] drawableArr = PhotoViewer.e9;
                photoViewer.B4.f0(bitmap);
                photoViewer.s5.setUndoCutState(true);
                photoViewer.k2(true, true);
                ul.r(og8Var);
                ul.f3(og8Var, 800L);
                break;
            case 5:
                PhotoViewer photoViewer2 = (PhotoViewer) this.b;
                vr5 vr5Var = (vr5) this.c;
                String str3 = (String) this.d;
                Drawable[] drawableArr2 = PhotoViewer.e9;
                vr5Var.a();
                if (str3.equals(photoViewer2.B4.R)) {
                    photoViewer2.v4 = (byte) 2;
                    photoViewer2.w4 = str3;
                    break;
                }
                break;
            case 6:
                PhotoViewer photoViewer3 = (PhotoViewer) this.b;
                boolean[] zArr3 = (boolean[]) this.c;
                ih8 ih8Var = (ih8) this.d;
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
                    ih8Var.run();
                    break;
                }
                break;
            case 7:
                hj8 hj8Var = (hj8) this.b;
                hj8 hj8Var2 = (hj8) this.c;
                int[] iArr4 = (int[]) this.d;
                PhotoViewer photoViewer4 = hj8Var.d;
                if (photoViewer4.E != null && hj8Var2 == photoViewer4.D8) {
                    photoViewer4.D8 = null;
                    photoViewer4.w8 = iArr4[5];
                    photoViewer4.o8 = iArr4[4];
                    photoViewer4.p8 = iArr4[7];
                    float f2 = photoViewer4.m8 / 8;
                    PhotoViewer photoViewer5 = hj8Var.d;
                    photoViewer4.x8 = (long) ((f2 * photoViewer5.o8) / 1000.0f);
                    boolean z4 = photoViewer5.q8;
                    PhotoViewer photoViewer6 = hj8Var.d;
                    if (z4) {
                        photoViewer6.h8 = iArr4[8];
                        photoViewer6.S2();
                        if (hj8Var.d.e8 > hj8Var.d.f8 - 1) {
                            PhotoViewer photoViewer7 = hj8Var.d;
                            photoViewer7.e8 = photoViewer7.f8 - 1;
                        }
                        PhotoViewer photoViewer8 = hj8Var.d;
                        if (!photoViewer8.I4) {
                            fmc fmcVar = photoViewer8.k1;
                            boolean z5 = photoViewer8.f8 > 1;
                            PhotoViewer photoViewer9 = hj8Var.d;
                            fmcVar.a(Math.min(photoViewer9.k8, hj8Var.d.l8), z5, photoViewer9.r);
                        }
                        if (j21.a) {
                            StringBuilder sb = new StringBuilder("compressionsCount = ");
                            sb.append(hj8Var.d.f8);
                            sb.append(" w = ");
                            sb.append(hj8Var.d.i8);
                            sb.append(" h = ");
                            sb.append(hj8Var.d.j8);
                            sb.append(" r = ");
                            f10.q(hj8Var.d.h8, sb);
                        }
                        hj8Var.d.U7.invalidate();
                    } else {
                        if (photoViewer6.I4) {
                            i = 0;
                        } else {
                            fmc fmcVar2 = photoViewer6.k1;
                            boolean z6 = photoViewer6.r;
                            int min = Math.min(photoViewer6.k8, hj8Var.d.l8);
                            i = 0;
                            fmcVar2.a(min, false, z6);
                        }
                        hj8Var.d.f8 = i;
                    }
                    hj8Var.d.P2();
                    hj8Var.d.J2();
                    break;
                }
                break;
            case 8:
                kv kvVar = (kv) this.b;
                String str4 = (String) this.c;
                WebResourceRequest webResourceRequest = (WebResourceRequest) this.d;
                fj8 fj8Var = (fj8) kvVar.b;
                try {
                    HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str4).openConnection();
                    httpURLConnection.setRequestMethod("POST");
                    for (Map.Entry<String, String> entry : webResourceRequest.getRequestHeaders().entrySet()) {
                        httpURLConnection.addRequestProperty(entry.getKey(), entry.getValue());
                    }
                    httpURLConnection.setDoOutput(true);
                    OutputStream outputStream = httpURLConnection.getOutputStream();
                    outputStream.write(new JSONObject().put("context", new JSONObject().put("client", new JSONObject().put("userAgent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/105.0.0.0 Safari/537.36,gzip(gfe)").put("clientName", "WEB").put("clientVersion", webResourceRequest.getRequestHeaders().get("X-Youtube-Client-Version")).put("osName", "Windows").put("osVersion", "10.0").put("originalUrl", "https://www.youtube.com/watch?v=" + fj8Var.x).put("platform", "DESKTOP"))).put("videoId", fj8Var.x).toString().getBytes("UTF-8"));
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
                                if (fj8Var.I == 0) {
                                    fj8Var.s = optString;
                                    break;
                                } else {
                                    fj8Var.g(optString);
                                    break;
                                }
                            }
                        } else {
                            byteArrayOutputStream.write(bArr, 0, read);
                        }
                    }
                } catch (Exception e) {
                    if4.g(e, true);
                    return;
                }
                break;
            case 9:
                fp8 fp8Var = (fp8) this.b;
                gw1 gw1Var = (gw1) this.c;
                TLRPC.PollAnswer pollAnswer = (TLRPC.PollAnswer) this.d;
                k97 k97Var2 = fp8Var.I;
                byte[] bArr2 = pollAnswer.option;
                if (k97Var2 != null && (message = k97Var2.k) != null && (message.media instanceof TLRPC.TL_messageMediaPoll)) {
                    k97.B0(message);
                    vv1Var = new vv1();
                    vv1Var.a = k97Var2;
                    vv1Var.b = -1;
                    vv1Var.c = -1;
                    vv1Var.h = true;
                    vv1Var.e = bArr2;
                    vv1Var.f();
                }
                gw1Var.fc(k97Var2, vv1Var);
                fp8Var.b(false);
                break;
            case 10:
                rp8 rp8Var = (rp8) this.b;
                qp8 qp8Var = (qp8) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                if (rp8Var.isShowing()) {
                    rp8Var.q1.remove(qp8Var);
                    if (tLObject2 != null) {
                        TLRPC.TL_messages_votesList tL_messages_votesList = (TLRPC.TL_messages_votesList) tLObject2;
                        qh7.s1(rp8Var.a).k4(tL_messages_votesList.users, false);
                        qp8Var.b.addAll(tL_messages_votesList.votes);
                        qp8Var.c = tL_messages_votesList.next_offset;
                        rp8Var.y0(null);
                        rp8Var.i1.X(true);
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
                    h41.e0(tL_error2);
                    break;
                } else if (!(tLObject3 instanceof TLRPC.TL_boolTrue)) {
                    pvb.x(null, 2131743476, h41.b0(premiumPreviewFragment), null);
                    break;
                }
                break;
            case 12:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                HashSet hashSet = (HashSet) this.d;
                RectF rectF = ProfileActivity.s7;
                int size = arrayList.size();
                for (int i6 = 0; i6 < size; i6++) {
                    TLRPC.User user = (TLRPC.User) arrayList.get(i6);
                    if (!hashSet.contains(Long.valueOf(user.id))) {
                        TLRPC.ChatFull chatFull = profileActivity.v2;
                        if (chatFull.participants == null) {
                            chatFull.participants = new TLRPC.TL_chatParticipants();
                        }
                        if (se2.T(profileActivity.F2)) {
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
                            tL_chatParticipant.inviter_id = uic.h(profileActivity.getAccountInstance().a).n;
                            profileActivity.v2.participants.participants.add(tL_chatParticipant);
                        }
                        profileActivity.v2.participants_count++;
                        profileActivity.getMessagesController().j4(user, false, false);
                    }
                }
                profileActivity.j4(true, false);
                break;
            case 13:
                ProfileActivity profileActivity2 = (ProfileActivity) this.b;
                String str5 = (String) this.c;
                String str6 = (String) this.d;
                RectF rectF2 = ProfileActivity.s7;
                if (ul.g(str5)) {
                    h41.b0(profileActivity2).i(str6).j();
                    break;
                }
                break;
            case 14:
                ProfileActivity profileActivity3 = (ProfileActivity) this.b;
                xr1 xr1Var = (xr1) this.c;
                gw1 gw1Var2 = (gw1) this.d;
                RectF rectF3 = ProfileActivity.s7;
                u92 u92Var = xr1Var.e;
                ViewGroup viewGroup = (ViewGroup) gw1Var2.fragmentView;
                RectF rectF4 = wqc.h;
                wqc.c(u92Var, viewGroup, rectF4);
                profileActivity3.C6 = rectF4.left;
                profileActivity3.c2();
                break;
            case 15:
                h41.D((dh1) this.b, (TLRPC.User) this.c, ((TLRPC.Chat) this.d).title).j();
                break;
            case 16:
                mna mnaVar = (mna) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                e eVar = (e) this.d;
                mnaVar.J = -1;
                if (tL_error3 != null) {
                    h41.b0(eVar).g0(tL_error3, false);
                    break;
                }
                break;
            case 17:
                b19 b19Var = (b19) this.b;
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) this.c;
                q15 q15Var = (q15) this.d;
                if (b19Var.d || !savedStarGift.pinned_to_top || savedStarGift.unsaved) {
                    z2 = true;
                } else {
                    z2 = true;
                    q15Var.d(false, true);
                    b19Var.e.r(savedStarGift, false, false);
                }
                savedStarGift.unsaved ^= z2;
                q15Var.i(savedStarGift, z2, b19Var.d);
                b19Var.a.e.n(savedStarGift, savedStarGift.unsaved);
                TL_stars.saveStarGift savestargift = new TL_stars.saveStarGift();
                savestargift.stargift = b19Var.e.h(savedStarGift);
                savestargift.unsave = savedStarGift.unsaved;
                ConnectionsManager.getInstance(b19Var.b).sendRequest(savestargift, null);
                break;
            case 18:
                b19 b19Var2 = (b19) this.b;
                TL_stars.SavedStarGift savedStarGift2 = (TL_stars.SavedStarGift) this.c;
                sy5 sy5Var = (sy5) this.d;
                mna mnaVar2 = b19Var2.a;
                mnaVar2.e.k(b19Var2.e.d, savedStarGift2);
                sy5Var.v();
                mnaVar2.r();
                TL_stars.TL_starGiftCollection c = mnaVar2.e.c(b19Var2.e.d);
                if (c != null) {
                    h41.b0(mnaVar2.a).R(savedStarGift2.gift.getDocument(), ul.U2(fg6.a0(null, null, 2131749988, m2b.o1(savedStarGift2.gift), c.title))).j();
                    break;
                }
                break;
            case 19:
                s29 s29Var = (s29) this.b;
                s29Var.V = new m29((e) this.c, (TL_wallet.card) this.d, (byte) 0);
                s29Var.dismiss();
                break;
            case 20:
                u69 u69Var = (u69) this.b;
                s59 s59Var = (s59) this.c;
                ArrayList<TLRPC.TL_shareThemeBackdropOption> arrayList2 = (ArrayList) this.d;
                TLRPC.TL_shareThemeBackdrops tL_shareThemeBackdrops = s59Var.b;
                ArrayList<TLRPC.TL_shareThemeBackdropOption> arrayList3 = tL_shareThemeBackdrops != null ? tL_shareThemeBackdrops.backdrops : null;
                if (arrayList3 != null && arrayList3 != arrayList2 && (i79Var = u69Var.d) != null && !u69Var.isFinished) {
                    g79 g79Var = i79Var.n;
                    if (g79Var != null && g79Var.a == 0 && (i4 = g79Var.f) >= 0) {
                        String[] strArr = qe0.a;
                        if (i4 < strArr.length) {
                            str = strArr[i4];
                            i2 = i79Var.N7;
                            if (i2 >= 0) {
                                String[] strArr2 = qe0.a;
                                if (i2 < strArr2.length) {
                                    str2 = strArr2[i2];
                                    if (qe0.a(arrayList3)) {
                                        if (str2 != null) {
                                            i3 = 0;
                                            while (true) {
                                                String[] strArr3 = qe0.a;
                                                if (i3 < strArr3.length) {
                                                    if (!str2.equals(strArr3[i3])) {
                                                        i3++;
                                                    }
                                                }
                                            }
                                            i79Var.N7 = i3;
                                            if (str != null) {
                                                if (i79Var.r != null) {
                                                    i79Var.r = null;
                                                    i79Var.s = 1.0f;
                                                }
                                                int i7 = 0;
                                                while (true) {
                                                    String[] strArr4 = qe0.a;
                                                    if (i7 >= strArr4.length) {
                                                        i7 = i79.G9;
                                                    } else if (!str.equals(strArr4[i7])) {
                                                        i7++;
                                                    }
                                                }
                                                i79Var.n = i79.t(i7);
                                                xu4 xu4Var = i79Var.c;
                                                if (xu4Var != null) {
                                                    ((u69) xu4Var.b).Z();
                                                }
                                            }
                                            i79Var.invalidate();
                                        }
                                        i3 = i79.G9;
                                        i79Var.N7 = i3;
                                        if (str != null) {
                                        }
                                        i79Var.invalidate();
                                    }
                                    y69Var = u69Var.e;
                                    if (y69Var != null && !y69Var.F) {
                                        if (y69Var.E) {
                                            y69Var.j();
                                            break;
                                        } else if (!y69Var.y) {
                                            TLRPC.ShareTheme shareTheme = y69Var.I;
                                            if ((shareTheme instanceof TLRPC.TL_shareThemeEmojiBackdrop) && (((TLRPC.TL_shareThemeEmojiBackdrop) shareTheme).flags & 1) != 0) {
                                                y69Var.a(shareTheme);
                                                break;
                                            }
                                        }
                                    }
                                }
                            }
                            str2 = null;
                            if (qe0.a(arrayList3)) {
                            }
                            y69Var = u69Var.e;
                            if (y69Var != null) {
                            }
                        }
                    }
                    str = null;
                    i2 = i79Var.N7;
                    if (i2 >= 0) {
                    }
                    str2 = null;
                    if (qe0.a(arrayList3)) {
                    }
                    y69Var = u69Var.e;
                    if (y69Var != null) {
                    }
                }
                break;
            case 21:
                i79 i79Var2 = (i79) this.b;
                f79 f79Var = (f79) this.c;
                Bitmap bitmap2 = (Bitmap) this.d;
                if (!f79Var.G && bitmap2 != null) {
                    f79Var.D = bitmap2;
                    i79Var2.invalidate();
                    break;
                }
                break;
            case 22:
                m76 m76Var = (m76) this.b;
                dh9 dh9Var = (dh9) this.c;
                String str7 = (String) this.d;
                if (m76Var != null) {
                    try {
                        if (((w76) m76Var).b.compareTo(l76.c) >= 0) {
                            dh9Var.a();
                            break;
                        }
                    } catch (y41 e2) {
                        Log.e("CarApp.Dispatch", "Serialization failure in ".concat(str7), e2);
                        return;
                    }
                }
                Log.w("CarApp.Dispatch", "Lifecycle is not at least created when dispatching " + dh9Var);
            case 23:
                IOnDoneCallback iOnDoneCallback = (IOnDoneCallback) this.b;
                String str8 = (String) this.c;
                try {
                    androidx.car.app.utils.e.d(str8.concat(" onSuccess"), new db8(iOnDoneCallback, ((dh9) this.d).a(), str8, b));
                    break;
                } catch (RuntimeException e3) {
                    androidx.car.app.utils.e.f(iOnDoneCallback, str8, e3);
                    fpb.d(e3);
                    return;
                } catch (y41 e4) {
                    androidx.car.app.utils.e.f(iOnDoneCallback, str8, e4);
                    return;
                }
            case 24:
                pk9 pk9Var = (pk9) this.b;
                sj9 sj9Var = (sj9) this.c;
                pk9Var.r0(sj9Var, sj9Var.getContent(), false, (sy5) this.d);
                break;
            case 25:
                gk9 gk9Var = (gk9) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                String str9 = (String) this.d;
                HashMap hashMap = gk9Var.n;
                HashMap hashMap2 = gk9Var.p;
                HashMap hashMap3 = gk9Var.o;
                ArrayList arrayList4 = gk9Var.i;
                ArrayList arrayList5 = gk9Var.h;
                ArrayList arrayList6 = gk9Var.g;
                int i8 = gk9Var.a;
                ArrayList arrayList7 = gk9Var.e;
                gk9Var.B = -1;
                if (tLObject4 instanceof TL_stars.resaleStarGifts) {
                    TL_stars.resaleStarGifts resalestargifts = (TL_stars.resaleStarGifts) tLObject4;
                    qh7.s1(i8).k4(resalestargifts.users, false);
                    qh7.s1(i8).d4(resalestargifts.chats, false);
                    if (TextUtils.isEmpty(str9)) {
                        arrayList7.clear();
                        gk9Var.v = 0;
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
                            if (m2b.y1(i8, tL_starGiftUnique) || ((gk9Var.x || gk9Var.y) && wz7.o(tL_starGiftUnique))) {
                                gk9Var.v++;
                            } else {
                                arrayList7.add(tL_starGiftUnique);
                            }
                        }
                        str9 = str10;
                    }
                    String str11 = str9;
                    gk9Var.f = Math.max(arrayList7.size(), resalestargifts.count - gk9Var.v);
                    gk9Var.A = arrayList7.size() >= gk9Var.f || TextUtils.isEmpty(resalestargifts.next_offset);
                    gk9Var.r = resalestargifts.next_offset;
                    gk9Var.z = false;
                    ArrayList<TL_stars.StarGiftAttribute> arrayList9 = resalestargifts.attributes;
                    if (arrayList9 != null && !arrayList9.isEmpty()) {
                        arrayList6.clear();
                        arrayList5.clear();
                        arrayList4.clear();
                        arrayList6.addAll(x4b.j(resalestargifts.attributes, TL_stars.starGiftAttributeModel.class));
                        arrayList5.addAll(x4b.j(resalestargifts.attributes, TL_stars.starGiftAttributeBackdrop.class));
                        arrayList4.addAll(x4b.j(resalestargifts.attributes, TL_stars.starGiftAttributePattern.class));
                        gk9Var.j = resalestargifts.attributes_hash;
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
                    mkc mkcVar2 = gk9Var.d;
                    if (mkcVar2 != null) {
                        mkcVar2.a(Boolean.valueOf(z3));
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
                ((op9) this.b).k5((ql0) this.c, (String) this.d);
                break;
        }
    }

    public /* synthetic */ ic8(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
