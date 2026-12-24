// default package

import android.app.Activity;
import android.app.DownloadManager;
import android.content.Context;
import android.content.Intent;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.ShapeDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.text.SpannableString;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.FileProvider;
import j$.util.Objects;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import org.json.JSONObject;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraSession;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tlgen.TLMethod_account_checkUsername;
import org.telegram.tlgen.TLMethod_channels_checkUsername;
import org.telegram.tlgen.TLMethod_channels_editCreator_layer222;
import org.telegram.tlgen.TLMethod_channels_updateUsername;
import org.telegram.tlgen.TLMethod_messages_getFactCheck;
import org.telegram.tlgen.TLMethod_messages_getMyStickers;
import org.telegram.tlgen.TLMethod_messages_rateTranscribedAudio;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.web.BotWebViewContainer$WebViewProxy;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fo7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ fo7(my0 my0Var, TLObject tLObject, String[] strArr, TLRPC.TL_error tL_error, ef efVar) {
        this.a = (byte) 8;
        this.b = my0Var;
        this.d = tLObject;
        this.e = strArr;
        this.c = tL_error;
        this.f = efVar;
    }

    private final void a() {
        yd2 yd2Var = (yd2) this.b;
        String str = (String) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        TLObject tLObject = (TLObject) this.e;
        TLMethod_channels_checkUsername tLMethod_channels_checkUsername = (TLMethod_channels_checkUsername) this.f;
        yd2Var.l0 = 0;
        String str2 = yd2Var.m0;
        if (str2 == null || !str2.equals(str)) {
            return;
        }
        if (tL_error == null) {
            if (tLObject instanceof TLRPC.TL_boolTrue) {
                yd2Var.h.setText(xo6.a0("LinkAvailable", null, 2131748560, str));
                yd2Var.h.setTextColorByKey(l8c.q6);
                yd2Var.o0 = true;
                return;
            }
        } else if ("USERNAME_INVALID".equals(tL_error.text) && tLMethod_channels_checkUsername.username.length() == 4) {
            yd2Var.h.setText(xo6.M0(2131743100, null));
            n9c.X(yd2Var.h.getTextView(), l8c.j7, null);
            yd2Var.o0 = false;
        }
        if (tL_error != null) {
            if ("USERNAME_PURCHASE_AVAILABLE".equals(tL_error.text)) {
                int length = tLMethod_channels_checkUsername.username.length();
                sd2 sd2Var = yd2Var.h;
                if (length == 4) {
                    sd2Var.setText(xo6.M0(2131743099, null));
                } else {
                    sd2Var.setText(xo6.M0(2131743103, null));
                }
                n9c.X(yd2Var.h.getTextView(), l8c.z6, null);
            } else if ("CHANNELS_ADMIN_PUBLIC_TOO_MUCH".equals(tL_error.text)) {
                yd2Var.g0 = false;
                yd2Var.n0();
            }
            yd2Var.o0 = false;
        }
        yd2Var.h.setText(xo6.M0(2131748548, null));
        yd2Var.h.setTextColorByKey(l8c.j7);
        yd2Var.o0 = false;
    }

    private final void b() {
        pk2 pk2Var = (pk2) this.b;
        ArrayList arrayList = (ArrayList) this.d;
        mv6 mv6Var = (mv6) this.e;
        ArrayList arrayList2 = (ArrayList) this.f;
        ArrayList arrayList3 = (ArrayList) this.c;
        wda wdaVar = pk2Var.h;
        qk2 qk2Var = pk2Var.H;
        if (qk2Var.r1) {
            pk2Var.s = false;
            pk2Var.d = arrayList;
            pk2Var.e = mv6Var;
            pk2Var.f = arrayList2;
            wdaVar.f(arrayList, null);
            if (!hh2.T(qk2Var.n)) {
                ArrayList arrayList4 = wdaVar.g;
                arrayList4.clear();
                arrayList4.addAll(arrayList3);
            }
            int i = pk2Var.r;
            pk2Var.f();
            if (pk2Var.r > i) {
                qk2Var.K0(i);
            }
            if (wdaVar.e() || pk2Var.r != 0) {
                return;
            }
            qk2Var.b.e(false, true);
        }
    }

    private final void c() {
        p13 p13Var = (p13) this.b;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        TLObject tLObject = (TLObject) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        TLMethod_messages_getMyStickers tLMethod_messages_getMyStickers = (TLMethod_messages_getMyStickers) this.f;
        if (tL_error == null && (tLObject instanceof TLRPC.TL_messages_myStickers)) {
            TLRPC.TL_messages_myStickers tL_messages_myStickers = (TLRPC.TL_messages_myStickers) tLObject;
            ArrayList<TLRPC.StickerSetCovered> arrayList2 = tL_messages_myStickers.sets;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                TLRPC.StickerSetCovered stickerSetCovered = arrayList2.get(i);
                i++;
                TLRPC.StickerSetCovered stickerSetCovered2 = stickerSetCovered;
                TLRPC.StickerSet stickerSet = stickerSetCovered2.set;
                if (!stickerSet.emojis && !stickerSet.masks) {
                    TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                    tL_inputStickerSetID.id = stickerSetCovered2.set.id;
                    TLRPC.TL_messages_stickerSet o0 = x57.e0(p13Var.r).o0(tL_inputStickerSetID, true);
                    if (o0 == null || o0.documents.size() < 120) {
                        arrayList.add(stickerSetCovered2);
                    }
                }
            }
            if (tL_messages_myStickers.sets.size() == tLMethod_messages_getMyStickers.limit) {
                tLMethod_messages_getMyStickers.offset_id = ((TLRPC.StickerSetCovered) y50.g(1, tL_messages_myStickers.sets)).set.id;
                ConnectionsManager.getInstance(p13Var.r).sendRequest(tLMethod_messages_getMyStickers, new eq0((Object) p13Var, (Object) arrayList, (Object) tLMethod_messages_getMyStickers, (byte) 20));
            }
        }
    }

    private final void d() {
        DictationAsr.b0((String) this.b, (boolean[]) this.d, (pnc) this.e, (b73) this.f, (dt3) this.c);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:278:0x06c1  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x06c8  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x06d6  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x06f6  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x0792  */
    /* JADX WARN: Type inference failed for: r11v2, types: [int] */
    /* JADX WARN: Type inference failed for: r2v10, types: [org.telegram.ui.ActionBar.AlertDialog$Builder] */
    /* JADX WARN: Type inference failed for: r3v13, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r5v12, types: [android.view.View, java.lang.Object, kp] */
    /* JADX WARN: Type inference failed for: r6v17, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r7v6, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        String str;
        String str2;
        String str3;
        LaunchActivity launchActivity;
        int i;
        String str4;
        byte b = this.a;
        byte b2 = 17;
        byte b3 = 16;
        byte b4 = 2;
        final byte b5 = 1;
        final byte b6 = 0;
        int i2 = 0;
        int i3 = 0;
        Object obj = this.c;
        Object obj2 = this.f;
        Object obj3 = this.e;
        Object obj4 = this.d;
        Object obj5 = this.b;
        switch (b) {
            case 0:
                pq7 pq7Var = (pq7) obj5;
                TLRPC.User user = (TLRPC.User) obj4;
                TLRPC.Chat chat = (TLRPC.Chat) obj3;
                bq7 bq7Var = (bq7) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                e R = LaunchActivity.R();
                if (R != null && R.getParentActivity() != null) {
                    rh6 rh6Var = new rh6(11, pq7Var.currentAccount, null, R.getParentActivity(), R);
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(user);
                    rh6Var.p1(chat, arrayList, null, null, null);
                    rh6Var.show();
                }
                bq7Var.b(tL_error);
                break;
            case 1:
                el.c0(((pq7) obj5).currentAccount, (TLRPC.TL_error) obj, (e) obj4, (TLMethod_channels_updateUsername) obj3, new Object[0]);
                ((Runnable) obj2).run();
                break;
            case 2:
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj;
                x0 x0Var = (x0) obj4;
                TLObject tLObject = (TLObject) obj3;
                pq7 pq7Var2 = (pq7) obj5;
                se seVar = (se) obj2;
                if (tL_error2 != null) {
                    x0Var.a(tL_error2);
                    break;
                } else if (tLObject instanceof TL_stories.TL_premium_myBoosts) {
                    TL_stories.TL_premium_myBoosts tL_premium_myBoosts = (TL_stories.TL_premium_myBoosts) tLObject;
                    pq7Var2.o4(tL_premium_myBoosts.users, false);
                    pq7Var2.h4(tL_premium_myBoosts.chats, false);
                    seVar.a(tL_premium_myBoosts);
                    break;
                }
                break;
            case 3:
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj;
                kyc kycVar = (kyc) obj4;
                TLObject tLObject2 = (TLObject) obj3;
                pq7 pq7Var3 = (pq7) obj5;
                kyc kycVar2 = (kyc) obj2;
                if (tL_error3 != null) {
                    kycVar.a(tL_error3);
                    break;
                } else if (tLObject2 instanceof TL_stories.TL_premium_myBoosts) {
                    TL_stories.TL_premium_myBoosts tL_premium_myBoosts2 = (TL_stories.TL_premium_myBoosts) tLObject2;
                    pq7Var3.o4(tL_premium_myBoosts2.users, false);
                    pq7Var3.h4(tL_premium_myBoosts2.chats, false);
                    kycVar2.a(tL_premium_myBoosts2);
                    break;
                }
                break;
            case 4:
                TLObject tLObject3 = (TLObject) obj4;
                pq7 pq7Var4 = (pq7) obj5;
                gx0 gx0Var = (gx0) obj3;
                np0 np0Var = (np0) obj2;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj;
                if (tLObject3 instanceof TLRPC.TL_payments_checkedGiftCode) {
                    TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode = (TLRPC.TL_payments_checkedGiftCode) tLObject3;
                    pq7Var4.h4(tL_payments_checkedGiftCode.chats, false);
                    pq7Var4.o4(tL_payments_checkedGiftCode.users, false);
                    gx0Var.a(tL_payments_checkedGiftCode);
                }
                np0Var.a(tL_error4);
                break;
            case 5:
                my0 my0Var = (my0) obj5;
                String str5 = (String) obj4;
                TLRPC.TL_inputInvoiceSlug tL_inputInvoiceSlug = (TLRPC.TL_inputInvoiceSlug) obj3;
                TLObject tLObject4 = (TLObject) obj2;
                if (((TLRPC.TL_error) obj) != null) {
                    my0Var.D(str5, "failed", false);
                    break;
                } else {
                    my0Var.c.n(tL_inputInvoiceSlug, str5, tLObject4);
                    break;
                }
            case 6:
                my0 my0Var2 = (my0) obj5;
                jy0 jy0Var = (jy0) obj3;
                String str6 = (String) obj2;
                String str7 = (String) obj;
                if (((TLObject) obj4) instanceof TLRPC.TL_boolTrue) {
                    Context context = my0Var2.getContext();
                    String r = uwc.r(my0Var2.b0);
                    final gx0 gx0Var2 = new gx0((Object) my0Var2, (Object) jy0Var, (Object) str6, (Object) str7, (byte) 1);
                    HashMap hashMap = ls0.g;
                    ?? alertDialog$Builder = new AlertDialog$Builder(context);
                    String M0 = xo6.M0(2131753050, null);
                    ef efVar = alertDialog$Builder.a;
                    efVar.V = M0;
                    efVar.X = cn.W2(xo6.a0(null, null, 2131753051, r));
                    ?? linearLayout = new LinearLayout(context);
                    linearLayout.setPadding(cn.M(22.0f), 0, cn.M(22.0f), 0);
                    linearLayout.setOrientation(0);
                    ImageView imageView = new ImageView(context);
                    imageView.setScaleType(ImageView.ScaleType.CENTER);
                    int M = cn.M(44.0f);
                    int i4 = l8c.xi;
                    ShapeDrawable I = l8c.I(M, l8c.v0(null, i4, false));
                    j9c M2 = n9c.M(i4);
                    imageView.setBackground(I);
                    n9c.j(imageView, I, M2, null, null);
                    imageView.setImageResource(R.drawable.msg_round_file_s);
                    linearLayout.addView(imageView, mgf.t(44, 44, 19, 0, 0, 10, 0));
                    ?? linearLayout2 = new LinearLayout(context);
                    linearLayout2.setOrientation(1);
                    TextView k = dg9.k(context, 1, 15.0f);
                    k.setTypeface(cn.o());
                    k.setText(str7);
                    n9c.X(k, l8c.h5, null);
                    linearLayout2.addView(k, mgf.k(0.0f, 0.0f, 0.0f, 3.0f, -1, -2));
                    ?? kpVar = new kp(context, true, true, true);
                    kpVar.setTextSize(cn.M(12.0f));
                    SpannableString spannableString = new SpannableString("l");
                    go6 go6Var = new go6(cn.M(55.0f), kpVar);
                    int i5 = l8c.pe;
                    go6Var.a(l8c.q1(0.35f, l8c.v0(null, i5, false)), l8c.q1(0.075f, l8c.v0(null, i5, false)));
                    spannableString.setSpan(go6Var, 0, 1, 33);
                    kpVar.setText(spannableString);
                    c cVar = new c(kpVar, b3);
                    HashMap hashMap2 = ls0.h;
                    if (hashMap2.containsKey(str6)) {
                        Pair pair = (Pair) hashMap2.get(str6);
                        cVar.a((String) pair.first, (Long) pair.second);
                    } else {
                        new fs0(str6, cVar).execute(str6);
                    }
                    n9c.U(kpVar, i5, null);
                    linearLayout2.addView(kpVar, mgf.o(-1, 15));
                    linearLayout.addView(linearLayout2, mgf.t(-1, -2, 23, 0, 0, 0, 2));
                    alertDialog$Builder.n(linearLayout);
                    final boolean[] zArr = new boolean[1];
                    alertDialog$Builder.g(xo6.M0(2131752532, null), new we() { // from class: es0
                        @Override // we
                        public final void y(ef efVar2, int i6) {
                            byte b7 = b6;
                            gx0 gx0Var3 = gx0Var2;
                            boolean[] zArr2 = zArr;
                            switch (b7) {
                                case 0:
                                    if (!zArr2[0]) {
                                        gx0Var3.a(Boolean.FALSE);
                                        zArr2[0] = true;
                                        break;
                                    }
                                    break;
                                default:
                                    if (!zArr2[0]) {
                                        gx0Var3.a(Boolean.TRUE);
                                        zArr2[0] = true;
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    alertDialog$Builder.j(xo6.M0(2131753052, null), new we() { // from class: es0
                        @Override // we
                        public final void y(ef efVar2, int i6) {
                            byte b7 = b5;
                            gx0 gx0Var3 = gx0Var2;
                            boolean[] zArr2 = zArr;
                            switch (b7) {
                                case 0:
                                    if (!zArr2[0]) {
                                        gx0Var3.a(Boolean.FALSE);
                                        zArr2[0] = true;
                                        break;
                                    }
                                    break;
                                default:
                                    if (!zArr2[0]) {
                                        gx0Var3.a(Boolean.TRUE);
                                        zArr2[0] = true;
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    efVar.setOnDismissListener(new ch(zArr, gx0Var2, (byte) 5));
                    efVar.show();
                    break;
                } else {
                    my0Var2.u(jy0Var, "file_download_requested", my0.x("cancelled", "status"));
                    break;
                }
            case 7:
                my0 my0Var3 = (my0) obj5;
                jy0 jy0Var2 = (jy0) obj3;
                String str8 = (String) obj2;
                String str9 = (String) obj;
                if (((WebView) obj4) != my0Var3.a || !my0Var3.m(jy0Var2)) {
                    my0Var3.e("onBotWebMessage ignored after document change");
                    break;
                } else {
                    my0Var3.C(my0Var3.v0, jy0Var2, str8, str9);
                    break;
                }
            case 8:
                my0 my0Var4 = (my0) obj5;
                TLObject tLObject5 = (TLObject) obj4;
                String[] strArr = (String[]) obj3;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj;
                ef efVar2 = (ef) obj2;
                if (tLObject5 != null) {
                    strArr[0] = "allowed";
                    if (tLObject5 instanceof TLRPC.Updates) {
                        pq7.v1(my0Var4.Q).d4((TLRPC.Updates) tLObject5, false);
                    }
                }
                if (tL_error5 != null) {
                    my0Var4.Y(tL_error5.text);
                }
                efVar2.dismiss();
                break;
            case 9:
                String str10 = (String) obj4;
                String str11 = (String) obj3;
                String str12 = (String) obj2;
                String str13 = (String) obj;
                hy0 hy0Var = ((gy0) obj5).a;
                try {
                    DownloadManager.Request request = new DownloadManager.Request(Uri.parse(str10));
                    request.setMimeType(str11);
                    request.addRequestHeader("User-Agent", str12);
                    request.setDescription(xo6.M0(2131742271, null));
                    request.setTitle(str13);
                    request.setNotificationVisibility(1);
                    request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, str13);
                    DownloadManager downloadManager = (DownloadManager) hy0Var.getContext().getSystemService("download");
                    if (downloadManager != null) {
                        downloadManager.enqueue(request);
                    }
                    my0 my0Var5 = hy0Var.U;
                    if (my0Var5 != null) {
                        new d61(my0Var5, my0Var5.e).Q(R.raw.ic_download, 36, cn.W2(xo6.a0(null, null, 2131742270, str13))).k(true);
                        break;
                    }
                } catch (Exception e) {
                    tk4.g(e, true);
                    return;
                }
                break;
            case 10:
                BotWebViewContainer$WebViewProxy botWebViewContainer$WebViewProxy = (BotWebViewContainer$WebViewProxy) obj5;
                String str14 = (String) obj4;
                byte[] bArr = (byte[]) obj3;
                String str15 = (String) obj2;
                String str16 = (String) obj;
                hy0 hy0Var2 = botWebViewContainer$WebViewProxy.b;
                if (botWebViewContainer$WebViewProxy.a != null) {
                    long currentTimeMillis = System.currentTimeMillis();
                    my0 my0Var6 = botWebViewContainer$WebViewProxy.a;
                    if (currentTimeMillis - my0Var6.T > 10000) {
                        hy0Var2.c("window.navigator.__share__receive(\"security\")");
                        break;
                    } else {
                        my0Var6.T = 0L;
                        Context context2 = hy0Var2.getContext();
                        Activity X = cn.X(context2);
                        if (X == null && (launchActivity = LaunchActivity.O1) != null) {
                            X = launchActivity;
                        }
                        if (context2 == null || X == null || !(X instanceof LaunchActivity) || X.isFinishing() || !hy0Var2.isAttachedToWindow()) {
                            hy0Var2.c("window.navigator.__share__receive(\"security\")");
                            break;
                        } else {
                            LaunchActivity launchActivity2 = (LaunchActivity) X;
                            try {
                                JSONObject jSONObject = new JSONObject(str14);
                                str = jSONObject.optString("url", null);
                                try {
                                    str2 = jSONObject.optString("text", null);
                                } catch (Exception e2) {
                                    e = e2;
                                    str2 = null;
                                }
                                try {
                                    str3 = jSONObject.optString("title", null);
                                } catch (Exception e3) {
                                    e = e3;
                                    tk4.g(e, true);
                                    str3 = null;
                                    StringBuilder sb = new StringBuilder();
                                    if (str3 != null) {
                                    }
                                    if (str2 != null) {
                                    }
                                    if (str != null) {
                                    }
                                    Intent intent = new Intent("android.intent.action.SEND");
                                    intent.putExtra("android.intent.extra.TEXT", sb.toString());
                                    if (bArr == null) {
                                    }
                                    launchActivity2.w1 = new hj2(botWebViewContainer$WebViewProxy, (byte) 8);
                                    launchActivity2.startActivityForResult(Intent.createChooser(intent, xo6.M0(2131745012, null)), 521);
                                    return;
                                }
                            } catch (Exception e4) {
                                e = e4;
                                str = null;
                                str2 = null;
                            }
                            StringBuilder sb2 = new StringBuilder();
                            if (str3 != null) {
                                sb2.append(str3);
                            }
                            if (str2 != null) {
                                if (sb2.length() > 0) {
                                    sb2.append("\n");
                                }
                                sb2.append(str2);
                            }
                            if (str != null) {
                                if (sb2.length() > 0) {
                                    sb2.append("\n");
                                }
                                sb2.append(str);
                            }
                            Intent intent2 = new Intent("android.intent.action.SEND");
                            intent2.putExtra("android.intent.extra.TEXT", sb2.toString());
                            if (bArr == null) {
                                File file = null;
                                while (true) {
                                    if (file == null || file.exists()) {
                                        File B = ok4.B(4);
                                        StringBuilder sb3 = new StringBuilder();
                                        sb3.append(ok4.s(str15 == null ? "file" : str15));
                                        sb3.append(b6 > 0 ? rl4.p(b6, " (", ")") : "");
                                        file = new File(B, sb3.toString());
                                        b6++;
                                    } else {
                                        try {
                                            FileOutputStream fileOutputStream = new FileOutputStream(file);
                                            fileOutputStream.write(bArr);
                                            fileOutputStream.close();
                                        } catch (Exception e5) {
                                            tk4.g(e5, true);
                                        }
                                        try {
                                            if (str16 == null) {
                                                intent2.setType("text/plain");
                                            } else {
                                                intent2.setType(str16);
                                            }
                                            if (str15 != null) {
                                                intent2.putExtra("android.intent.extra.TITLE", str15);
                                            }
                                            if (Build.VERSION.SDK_INT >= 24) {
                                                try {
                                                    StringBuilder sb4 = new StringBuilder();
                                                    a.d();
                                                    sb4.append("org.telegram.messenger.beta");
                                                    sb4.append(".provider");
                                                    intent2.putExtra("android.intent.extra.STREAM", FileProvider.c(launchActivity2, sb4.toString(), file));
                                                    intent2.setFlags(1);
                                                } catch (Exception unused) {
                                                    intent2.putExtra("android.intent.extra.STREAM", Uri.fromFile(file));
                                                }
                                            } else {
                                                intent2.putExtra("android.intent.extra.STREAM", Uri.fromFile(file));
                                            }
                                        } catch (Exception e6) {
                                            tk4.g(e6, true);
                                        }
                                    }
                                }
                            } else {
                                intent2.setType("text/plain");
                            }
                            launchActivity2.w1 = new hj2(botWebViewContainer$WebViewProxy, (byte) 8);
                            launchActivity2.startActivityForResult(Intent.createChooser(intent2, xo6.M0(2131745012, null)), 521);
                        }
                    }
                }
                break;
            case 11:
                ab1 ab1Var = (ab1) obj5;
                ga1 ga1Var = (ga1) obj4;
                TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = (TLRPC.TL_documentAttributeAudio) obj3;
                ga1Var.e.b = false;
                tL_documentAttributeAudio.title = (String) obj2;
                tL_documentAttributeAudio.performer = (String) obj;
                z5d z5dVar = ab1Var.n;
                for (int i6 = 0; i6 < z5dVar.getViewPages().length; i6++) {
                    uo9 a = ab1Var.a(z5dVar.getViewPages()[i6]);
                    if (a != null && ((ma1) a.getAdapter()).d == 3) {
                        ma1 ma1Var = (ma1) a.getAdapter();
                        int i7 = 0;
                        while (true) {
                            if (i7 >= ma1Var.e.size()) {
                                break;
                            } else if (((ta1) ma1Var.e.get(i7)).d == ga1Var) {
                                ma1Var.g(i7);
                            } else {
                                i7++;
                            }
                        }
                    }
                }
                break;
            case 12:
                ((CameraController) obj5).lambda$open$10((CameraSession) obj4, (Runnable) obj3, (SurfaceTexture) obj2, (Runnable) obj);
                break;
            case 13:
                ai1 ai1Var = (ai1) obj5;
                String str17 = (String) obj4;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj;
                TLObject tLObject6 = (TLObject) obj3;
                TLMethod_account_checkUsername tLMethod_account_checkUsername = (TLMethod_account_checkUsername) obj2;
                ai1Var.e = 0;
                String str18 = ai1Var.f;
                if (str18 != null && str18.equals(str17)) {
                    if (tL_error6 != null || !(tLObject6 instanceof TLRPC.TL_boolTrue)) {
                        if (ai1Var.K != null) {
                            if (tL_error6 != null && "USERNAME_INVALID".equals(tL_error6.text) && tLMethod_account_checkUsername.username.length() == 4) {
                                ai1Var.K.setText(xo6.M0(2131743100, null));
                                yh1 yh1Var = ai1Var.K;
                                int i8 = l8c.j7;
                                yh1Var.setTag(Integer.valueOf(i8));
                                n9c.X(ai1Var.K, i8, null);
                            } else if (tL_error6 == null || !"USERNAME_PURCHASE_AVAILABLE".equals(tL_error6.text)) {
                                ai1Var.K.setText(xo6.M0(2131743104, null));
                                yh1 yh1Var2 = ai1Var.K;
                                int i9 = l8c.j7;
                                yh1Var2.setTag(Integer.valueOf(i9));
                                n9c.X(ai1Var.K, i9, null);
                            } else {
                                int length = tLMethod_account_checkUsername.username.length();
                                yh1 yh1Var3 = ai1Var.K;
                                if (length == 4) {
                                    yh1Var3.setText(xo6.M0(2131743099, null));
                                } else {
                                    yh1Var3.setText(xo6.M0(2131743103, null));
                                }
                                yh1 yh1Var4 = ai1Var.K;
                                int i10 = l8c.z6;
                                yh1Var4.setTag(Integer.valueOf(i10));
                                n9c.X(ai1Var.K, i10, null);
                            }
                            zh1 zh1Var = ai1Var.J;
                            if (zh1Var != null) {
                                int i11 = zh1.f;
                                zh1Var.a();
                                break;
                            }
                        }
                    } else {
                        yh1 yh1Var5 = ai1Var.K;
                        if (yh1Var5 != null) {
                            yh1Var5.setText(xo6.a0("UsernameAvailable", null, 2131743113, str17));
                            yh1 yh1Var6 = ai1Var.K;
                            int i12 = l8c.q6;
                            yh1Var6.setTag(Integer.valueOf(i12));
                            n9c.X(ai1Var.K, i12, null);
                            zh1 zh1Var2 = ai1Var.J;
                            if (zh1Var2 != null) {
                                int i13 = zh1.f;
                                zh1Var2.a();
                                break;
                            }
                        }
                    }
                }
                break;
            case 14:
                TLRPC.TL_messages_exportedChatInvite tL_messages_exportedChatInvite = (TLRPC.TL_messages_exportedChatInvite) obj3;
                boolean[] zArr2 = (boolean[]) obj2;
                ef efVar3 = (ef) obj;
                aj1 aj1Var = ((vi1) obj5).a.n;
                aj1Var.F0 = false;
                aj1Var.D0.put(((TLRPC.TL_chatInviteExported) obj4).link, tL_messages_exportedChatInvite == null ? 0 : tL_messages_exportedChatInvite);
                if (!zArr2[0]) {
                    efVar3.dismiss();
                    if (tL_messages_exportedChatInvite != null) {
                        aj1Var.m1(tL_messages_exportedChatInvite, aj1Var.E0);
                        break;
                    } else {
                        ax2.v(null, 2131748549, d61.b0(aj1Var), R.raw.linkbroken, 36);
                        break;
                    }
                }
                break;
            case 15:
                al1 al1Var = (al1) obj5;
                boolean[] zArr3 = (boolean[]) obj4;
                int[] iArr = (int[]) obj3;
                int[] iArr2 = (int[]) obj2;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) obj;
                al1Var.getClass();
                if (!zArr3[0] && (i = iArr[0]) < iArr2[0]) {
                    if (tL_error7 != null) {
                        zArr3[0] = true;
                        if ("BOOSTS_REQUIRED".equals(tL_error7.text)) {
                            al1Var.getMessagesController().H0().b(al1Var.a, al1Var.c, new ek1(al1Var, b5));
                            break;
                        } else {
                            al1Var.T.setLoading(false);
                            d61.b0(al1Var).Q(R.raw.error, 36, xo6.a0(null, null, 2131743324, tL_error7.text)).j();
                            break;
                        }
                    } else {
                        int i14 = i + 1;
                        iArr[0] = i14;
                        if (i14 == iArr2[0]) {
                            al1Var.finishFragment();
                            e eVar = al1Var.p0;
                            if (eVar != null) {
                                if (eVar instanceof jd2) {
                                    ((jd2) eVar).B0();
                                }
                                ax2.v(null, al1Var.d ? 2131749137 : 2131752396, d61.b0(al1Var.p0), R.raw.contact_check, 36);
                                al1Var.p0 = null;
                            }
                            al1Var.T.setLoading(false);
                            break;
                        }
                    }
                }
                break;
            case 16:
                ll1 ll1Var = (ll1) obj5;
                String str19 = (String) obj4;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) obj;
                TLObject tLObject7 = (TLObject) obj3;
                TLMethod_channels_checkUsername tLMethod_channels_checkUsername = (TLMethod_channels_checkUsername) obj2;
                ll1Var.a0 = 0;
                String str20 = ll1Var.b0;
                if (str20 != null && str20.equals(str19)) {
                    if (tL_error8 == null) {
                        if (tLObject7 instanceof TLRPC.TL_boolTrue) {
                            ll1Var.Y.setText(xo6.a0("LinkAvailable", null, 2131748560, str19));
                            yh1 yh1Var7 = ll1Var.Y;
                            int i15 = l8c.q6;
                            yh1Var7.setTag(Integer.valueOf(i15));
                            n9c.X(ll1Var.Y, i15, null);
                            ll1Var.d0 = true;
                            break;
                        }
                    } else if ("USERNAME_INVALID".equals(tL_error8.text) && tLMethod_channels_checkUsername.username.length() == 4) {
                        ll1Var.Y.setText(xo6.M0(2131743100, null));
                        n9c.X(ll1Var.Y, l8c.j7, null);
                        ll1Var.d0 = false;
                        break;
                    }
                    if (tL_error8 != null) {
                        if ("USERNAME_PURCHASE_AVAILABLE".equals(tL_error8.text)) {
                            int length2 = tLMethod_channels_checkUsername.username.length();
                            yh1 yh1Var8 = ll1Var.Y;
                            if (length2 == 4) {
                                yh1Var8.setText(xo6.M0(2131743099, null));
                            } else {
                                yh1Var8.setText(xo6.M0(2131743103, null));
                            }
                            n9c.X(ll1Var.Y, l8c.z6, null);
                        } else if ("CHANNELS_ADMIN_PUBLIC_TOO_MUCH".equals(tL_error8.text)) {
                            n9c.X(ll1Var.Y, l8c.j7, null);
                            ll1Var.n0 = false;
                            ll1Var.r0();
                        }
                        ll1Var.d0 = false;
                    }
                    n9c.X(ll1Var.Y, l8c.j7, null);
                    ll1Var.Y.setText(xo6.M0(2131748548, null));
                    ll1Var.d0 = false;
                }
                break;
            case 17:
                ((yx1) obj5).m9((View) obj4, (boolean[]) obj3, (o8) obj2, (View) obj);
                break;
            case 18:
                yx1 yx1Var = (yx1) obj5;
                boolean[] zArr4 = (boolean[]) obj4;
                boolean[] zArr5 = (boolean[]) obj3;
                ImageView imageView2 = (ImageView) obj2;
                ImageView imageView3 = (ImageView) obj;
                if (!zArr4[0]) {
                    zArr4[0] = true;
                    long[] jArr = {-1};
                    dr1 dr1Var = new dr1(jArr, zArr5, imageView2, imageView3);
                    TLMethod_messages_rateTranscribedAudio tLMethod_messages_rateTranscribedAudio = new TLMethod_messages_rateTranscribedAudio();
                    tLMethod_messages_rateTranscribedAudio.msg_id = yx1Var.z5.i1();
                    tLMethod_messages_rateTranscribedAudio.peer = yx1Var.getMessagesController().p1(yx1Var.z5.k.peer_id);
                    tLMethod_messages_rateTranscribedAudio.transcription_id = yx1Var.z5.k.voiceTranscriptionId;
                    tLMethod_messages_rateTranscribedAudio.good = zArr5[0];
                    yx1Var.getConnectionsManager().sendRequest(tLMethod_messages_rateTranscribedAudio, new eq0(yx1Var, dr1Var, jArr, b2));
                    cn.h3(dr1Var, 150L);
                    break;
                }
                break;
            case 19:
                ix1 ix1Var = (ix1) obj5;
                ef[] efVarArr = (ef[]) obj3;
                fi7 fi7Var = (fi7) obj2;
                n1 n1Var = (n1) obj;
                yx1 yx1Var2 = ix1Var.a;
                if (((TLRPC.Message) obj4).suggested_post.schedule_date == 0) {
                    efVarArr[0].setOnDismissListener(null);
                    i01 i01Var = (i01) el.Q(yx1Var2.getParentActivity(), 0L, new g31((Object) ix1Var, (Object) fi7Var, (byte) 18), yx1Var2.getResourceProvider(), 1).b;
                    i01Var.show();
                    i01Var.setOnDismissListener(n1Var);
                    break;
                } else {
                    yx1Var2.getMessagesController().t(fi7Var.k.id, 0, km3.n(fi7Var.k.peer_id), null, false);
                    break;
                }
            case 20:
                c cVar2 = (c) obj5;
                FrameLayout frameLayout = (FrameLayout) obj4;
                h12 h12Var = (h12) obj3;
                ChatActivityEnterView chatActivityEnterView = cVar2.a;
                float f = ChatActivityEnterView.s9;
                ut3 F0 = chatActivityEnterView.F0();
                d12 d12Var = new d12(cVar2, frameLayout, b5);
                hj2 hj2Var = new hj2((x8d) obj2, b2);
                c12 c12Var = new c12((vad) obj, frameLayout, b4);
                F0.m();
                Context context3 = F0.h;
                h8c h8cVar = F0.n;
                z65 z65Var = new z65(context3, h12Var, h8cVar, d12Var);
                int[] iArr3 = new int[2];
                h12Var.getLocationInWindow(iArr3);
                z65Var.f0 = iArr3[1] > cn.q.y / 2;
                z65Var.d0 = true;
                z65Var.P = cn.M(220.0f);
                z65Var.O = l8c.q1(0.74f, l8c.u0(l8c.X5, h8cVar));
                z65Var.n = cn.M(292.0f);
                int u0 = l8c.u0(l8c.A6, h8cVar);
                ArrayList N = F0.N();
                int size = N.size();
                while (i3 < size) {
                    Object obj6 = N.get(i3);
                    i3++;
                    ns3 ns3Var = (ns3) obj6;
                    z65Var.a(new tt3(F0.h, ns3Var, u0, F0.f.a.U, false), 44, new dk3(hj2Var, ns3Var, (byte) 20));
                }
                z65Var.setFocusableInTouchMode(true);
                z65Var.setOnKeyListener(new e12(z65Var, (byte) 3));
                z65Var.U = c12Var;
                frameLayout.addView(z65Var, new FrameLayout.LayoutParams(-1, -1));
                z65Var.requestFocus();
                z65Var.g();
                break;
            case 21:
                c cVar3 = (c) obj5;
                fbd fbdVar = (fbd) obj4;
                xad xadVar = (xad) obj2;
                hbd hbdVar = (hbd) obj;
                ChatActivityEnterView chatActivityEnterView2 = cVar3.a;
                yu8 g6 = chatActivityEnterView2.H3.g6(fbdVar, (n4a) obj3);
                if (g6 == null) {
                    cn.F2(fbdVar);
                    break;
                } else {
                    int M02 = chatActivityEnterView2.M0(l8c.y8);
                    ArrayList N2 = chatActivityEnterView2.F0().N();
                    int size2 = N2.size();
                    int i16 = 0;
                    while (i16 < size2) {
                        Object obj7 = N2.get(i16);
                        i16++;
                        ns3 ns3Var2 = (ns3) obj7;
                        g6.e(new tt3(chatActivityEnterView2.getContext(), ns3Var2, M02, chatActivityEnterView2.U, false), 48, new c12(xadVar, ns3Var2, b6));
                    }
                    g6.M = new c12(cVar3, fbdVar, b5);
                    chatActivityEnterView2.w1 = true;
                    ChatActivityEnterView.RecordCircle recordCircle = chatActivityEnterView2.F2;
                    if (recordCircle != null) {
                        recordCircle.invalidate();
                    }
                    Objects.requireNonNull(hbdVar);
                    g6.N = new hj2(hbdVar, b3);
                    int[] iArr4 = new int[2];
                    chatActivityEnterView2.getLocationInWindow(iArr4);
                    g6.I = iArr4[1];
                    g6.K = cn.M(316.0f);
                    g6.n();
                    break;
                }
            case 22:
                a();
                break;
            case 23:
                ((di2) obj5).s0((TLRPC.TL_error) obj, (TLRPC.TL_inputCheckPasswordSRP) obj4, (TwoStepVerificationActivity) obj3, (TLMethod_channels_editCreator_layer222) obj2);
                break;
            case 24:
                oj2 oj2Var = (oj2) obj5;
                TL_account.Tl_chatThemes tl_chatThemes = (TL_account.Tl_chatThemes) obj4;
                ArrayList arrayList2 = (ArrayList) obj3;
                ArrayList arrayList3 = (ArrayList) obj2;
                yi2 yi2Var = (yi2) obj;
                nj2 nj2Var = oj2Var.f;
                nj2Var.e = tl_chatThemes.next_offset;
                nj2Var.a = tl_chatThemes.hash;
                nj2Var.b = System.currentTimeMillis();
                ArrayList arrayList4 = (ArrayList) nj2Var.d;
                if (arrayList4 == null) {
                    nj2Var.d = new ArrayList(arrayList2);
                } else {
                    arrayList4.addAll(arrayList2);
                }
                if (TextUtils.isEmpty(tl_chatThemes.next_offset)) {
                    nj2Var.c = true;
                }
                int size3 = arrayList2.size();
                int i17 = 0;
                while (i17 < size3) {
                    Object obj8 = arrayList2.get(i17);
                    i17++;
                    h64 h64Var = (h64) obj8;
                    HashMap hashMap3 = oj2Var.e;
                    s9c s9cVar = h64Var.c;
                    if (s9cVar == null) {
                        str4 = null;
                    } else {
                        str4 = s9cVar.b;
                        if (str4 == null) {
                            str4 = s9cVar.a;
                        }
                    }
                    hashMap3.put(str4, h64Var);
                }
                int size4 = arrayList3.size();
                while (i2 < size4) {
                    Object obj9 = arrayList3.get(i2);
                    i2++;
                    TLRPC.TL_chatThemeUniqueGift tL_chatThemeUniqueGift = (TLRPC.TL_chatThemeUniqueGift) obj9;
                    oj2Var.r(km3.n(tL_chatThemeUniqueGift.gift.theme_peer), tL_chatThemeUniqueGift.gift.slug);
                }
                yi2Var.onComplete(null);
                break;
            case 25:
                b();
                break;
            case 26:
                c();
                break;
            case 27:
                ((gq3) obj5).x4((TLObject) obj4, (TLRPC.UserFull) obj3, (TL_account.TL_birthday) obj2, (TLRPC.TL_error) obj);
                break;
            case 28:
                d();
                break;
            default:
                fg4 fg4Var = (fg4) obj5;
                TLObject tLObject8 = (TLObject) obj4;
                TLMethod_messages_getFactCheck tLMethod_messages_getFactCheck = (TLMethod_messages_getFactCheck) obj3;
                ArrayList arrayList5 = (ArrayList) obj2;
                HashMap hashMap4 = (HashMap) obj;
                ArrayList arrayList6 = new ArrayList();
                if (tLObject8 instanceof Vector) {
                    ArrayList arrayList7 = ((Vector) tLObject8).objects;
                    for (int i18 = 0; i18 < arrayList7.size(); i18++) {
                        if (arrayList7.get(i18) instanceof TLRPC.TL_factCheck) {
                            arrayList6.add((TLRPC.TL_factCheck) arrayList7.get(i18));
                        }
                    }
                }
                HashMap hashMap5 = new HashMap();
                for (int i19 = 0; i19 < Math.min(tLMethod_messages_getFactCheck.msg_id.size(), arrayList6.size()); i19++) {
                    Integer num = tLMethod_messages_getFactCheck.msg_id.get(i19);
                    num.getClass();
                    hashMap5.put(num, (TLRPC.TL_factCheck) arrayList6.get(i19));
                }
                int i20 = 0;
                for (int i21 = 0; i21 < tLMethod_messages_getFactCheck.msg_id.size(); i21++) {
                    eg4 eg4Var = (eg4) arrayList5.get(i21);
                    Integer num2 = tLMethod_messages_getFactCheck.msg_id.get(i21);
                    num2.getClass();
                    TLRPC.TL_factCheck tL_factCheck = (TLRPC.TL_factCheck) hashMap5.get(num2);
                    kyc kycVar3 = (kyc) hashMap4.get(eg4Var);
                    if (tL_factCheck != null && !tL_factCheck.need_check && kycVar3 != null) {
                        kycVar3.a(tL_factCheck);
                        i20++;
                        fg4Var.d.remove(eg4Var);
                    }
                }
                if (i20 > 0) {
                    j38.f(fg4Var.a).k(j38.H3, new Object[0]);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ fo7(byte b, Object obj, Object obj2, Object obj3, Object obj4, TLRPC.TL_error tL_error) {
        this.a = b;
        this.b = obj;
        this.c = tL_error;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    public /* synthetic */ fo7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.c = obj5;
    }

    public /* synthetic */ fo7(TLObject tLObject, pq7 pq7Var, gx0 gx0Var, np0 np0Var, TLRPC.TL_error tL_error) {
        this.a = (byte) 4;
        this.d = tLObject;
        this.b = pq7Var;
        this.e = gx0Var;
        this.f = np0Var;
        this.c = tL_error;
    }

    public /* synthetic */ fo7(TLRPC.TL_error tL_error, kyc kycVar, TLObject tLObject, pq7 pq7Var, kyc kycVar2, byte b) {
        this.a = b;
        this.c = tL_error;
        this.d = kycVar;
        this.e = tLObject;
        this.b = pq7Var;
        this.f = kycVar2;
    }

    public /* synthetic */ fo7(e eVar, String str, TLRPC.TL_error tL_error, TLObject tLObject, TLMethod tLMethod, byte b) {
        this.a = b;
        this.b = eVar;
        this.d = str;
        this.c = tL_error;
        this.e = tLObject;
        this.f = tLMethod;
    }
}
