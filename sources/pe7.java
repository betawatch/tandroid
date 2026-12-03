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
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.web.BotWebViewContainer$WebViewProxy;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class pe7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ pe7(ow0 ow0Var, TLObject tLObject, String[] strArr, TLRPC.TL_error tL_error, pd pdVar) {
        this.a = (byte) 8;
        this.b = ow0Var;
        this.d = tLObject;
        this.e = strArr;
        this.c = tL_error;
        this.f = pdVar;
    }

    private final void a() {
        qg2 qg2Var = (qg2) this.b;
        TL_account.Tl_chatThemes tl_chatThemes = (TL_account.Tl_chatThemes) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        ArrayList arrayList2 = (ArrayList) this.f;
        bg2 bg2Var = (bg2) this.c;
        pg2 pg2Var = qg2Var.f;
        pg2Var.e = tl_chatThemes.next_offset;
        pg2Var.a = tl_chatThemes.hash;
        pg2Var.b = System.currentTimeMillis();
        ArrayList arrayList3 = (ArrayList) pg2Var.d;
        if (arrayList3 == null) {
            pg2Var.d = new ArrayList(arrayList);
        } else {
            arrayList3.addAll(arrayList);
        }
        if (TextUtils.isEmpty(tl_chatThemes.next_offset)) {
            pg2Var.c = true;
        }
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (true) {
            String str = null;
            if (i2 >= size) {
                break;
            }
            Object obj = arrayList.get(i2);
            i2++;
            h14 h14Var = (h14) obj;
            HashMap hashMap = qg2Var.e;
            avb avbVar = h14Var.c;
            if (avbVar != null && (str = avbVar.b) == null) {
                str = avbVar.a;
            }
            hashMap.put(str, h14Var);
        }
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj2 = arrayList2.get(i);
            i++;
            TLRPC.TL_chatThemeUniqueGift tL_chatThemeUniqueGift = (TLRPC.TL_chatThemeUniqueGift) obj2;
            qg2Var.r(uh3.n(tL_chatThemeUniqueGift.gift.theme_peer), tL_chatThemeUniqueGift.gift.slug);
        }
        bg2Var.onComplete(null);
    }

    private final void b() {
        qh2 qh2Var = (qh2) this.b;
        ArrayList arrayList = (ArrayList) this.d;
        am6 am6Var = (am6) this.e;
        ArrayList arrayList2 = (ArrayList) this.f;
        ArrayList arrayList3 = (ArrayList) this.c;
        c1a c1aVar = qh2Var.h;
        rh2 rh2Var = qh2Var.E;
        if (rh2Var.o1) {
            qh2Var.s = false;
            qh2Var.d = arrayList;
            qh2Var.e = am6Var;
            qh2Var.f = arrayList2;
            c1aVar.f(arrayList, null);
            if (!ne2.T(rh2Var.n)) {
                ArrayList arrayList4 = c1aVar.g;
                arrayList4.clear();
                arrayList4.addAll(arrayList3);
            }
            int i = qh2Var.r;
            qh2Var.f();
            if (qh2Var.r > i) {
                rh2Var.C0(i);
            }
            if (c1aVar.e() || qh2Var.r != 0) {
                return;
            }
            rh2Var.b.e(false, true);
        }
    }

    private final void c() {
        oy2 oy2Var = (oy2) this.b;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        TLObject tLObject = (TLObject) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        TLRPC.TL_messages_getMyStickers tL_messages_getMyStickers = (TLRPC.TL_messages_getMyStickers) this.f;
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
                    TLRPC.TL_messages_stickerSet n0 = hw6.d0(oy2Var.r).n0(tL_inputStickerSetID, true);
                    if (n0 == null || n0.documents.size() < 120) {
                        arrayList.add(stickerSetCovered2);
                    }
                }
            }
            if (tL_messages_myStickers.sets.size() == tL_messages_getMyStickers.limit) {
                tL_messages_getMyStickers.offset_id = ((TLRPC.StickerSetCovered) z00.g(1, tL_messages_myStickers.sets)).set.id;
                ConnectionsManager.getInstance(oy2Var.r).sendRequest(tL_messages_getMyStickers, new co0((Object) oy2Var, (Object) arrayList, (Object) tL_messages_getMyStickers, (byte) 20));
            }
        }
    }

    private final void d() {
        ra4 ra4Var = (ra4) this.b;
        TLObject tLObject = (TLObject) this.d;
        TLRPC.TL_getFactCheck tL_getFactCheck = (TLRPC.TL_getFactCheck) this.e;
        ArrayList arrayList = (ArrayList) this.f;
        HashMap hashMap = (HashMap) this.c;
        ArrayList arrayList2 = new ArrayList();
        if (tLObject instanceof Vector) {
            ArrayList<T> arrayList3 = ((Vector) tLObject).objects;
            for (int i = 0; i < arrayList3.size(); i++) {
                if (arrayList3.get(i) instanceof TLRPC.TL_factCheck) {
                    arrayList2.add((TLRPC.TL_factCheck) arrayList3.get(i));
                }
            }
        }
        HashMap hashMap2 = new HashMap();
        for (int i2 = 0; i2 < Math.min(tL_getFactCheck.msg_id.size(), arrayList2.size()); i2++) {
            Integer num = tL_getFactCheck.msg_id.get(i2);
            num.getClass();
            hashMap2.put(num, (TLRPC.TL_factCheck) arrayList2.get(i2));
        }
        int i3 = 0;
        for (int i4 = 0; i4 < tL_getFactCheck.msg_id.size(); i4++) {
            qa4 qa4Var = (qa4) arrayList.get(i4);
            Integer num2 = tL_getFactCheck.msg_id.get(i4);
            num2.getClass();
            TLRPC.TL_factCheck tL_factCheck = (TLRPC.TL_factCheck) hashMap2.get(num2);
            qic qicVar = (qic) hashMap.get(qa4Var);
            if (tL_factCheck != null && !tL_factCheck.need_check && qicVar != null) {
                qicVar.a(tL_factCheck);
                i3++;
                ra4Var.d.remove(qa4Var);
            }
        }
        if (i3 > 0) {
            es7.f(ra4Var.a).k(es7.C3, new Object[0]);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:258:0x06bc  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x06c3  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x06d1  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x06f1  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x078d  */
    /* JADX WARN: Type inference failed for: r14v4, types: [int] */
    /* JADX WARN: Type inference failed for: r2v9, types: [org.telegram.ui.ActionBar.AlertDialog$Builder] */
    /* JADX WARN: Type inference failed for: r3v13, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r5v18, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r5v5, types: [android.view.View, java.lang.Object, un] */
    /* JADX WARN: Type inference failed for: r8v13, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        String str;
        String str2;
        String str3;
        JSONObject jSONObject;
        LaunchActivity launchActivity;
        int i;
        byte b = this.a;
        final byte b2 = 1;
        Object obj = this.c;
        Object obj2 = this.f;
        Object obj3 = this.e;
        Object obj4 = this.d;
        Object obj5 = this.b;
        final byte b3 = 0;
        int i2 = 0;
        switch (b) {
            case 0:
                zg7 zg7Var = (zg7) obj5;
                TLRPC.User user = (TLRPC.User) obj4;
                TLRPC.Chat chat = (TLRPC.Chat) obj3;
                lg7 lg7Var = (lg7) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                e Q = LaunchActivity.Q();
                if (Q != null && Q.getParentActivity() != null) {
                    j86 j86Var = new j86(11, zg7Var.currentAccount, null, Q.getParentActivity(), Q);
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(user);
                    j86Var.o1(chat, arrayList, null, null, null);
                    j86Var.show();
                }
                lg7Var.b(tL_error);
                break;
            case 1:
                qj.c0(((zg7) obj5).currentAccount, (TLRPC.TL_error) obj, (e) obj4, (TLRPC.TL_channels_updateUsername) obj3, new Object[0]);
                ((Runnable) obj2).run();
                break;
            case 2:
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj;
                y0 y0Var = (y0) obj4;
                TLObject tLObject = (TLObject) obj3;
                zg7 zg7Var2 = (zg7) obj5;
                st stVar = (st) obj2;
                if (tL_error2 != null) {
                    y0Var.a(tL_error2);
                    break;
                } else if (tLObject instanceof TL_stories.TL_premium_myBoosts) {
                    TL_stories.TL_premium_myBoosts tL_premium_myBoosts = (TL_stories.TL_premium_myBoosts) tLObject;
                    zg7Var2.i4(tL_premium_myBoosts.users, false);
                    zg7Var2.b4(tL_premium_myBoosts.chats, false);
                    stVar.a(tL_premium_myBoosts);
                    break;
                }
                break;
            case 3:
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj;
                qic qicVar = (qic) obj4;
                TLObject tLObject2 = (TLObject) obj3;
                zg7 zg7Var3 = (zg7) obj5;
                qic qicVar2 = (qic) obj2;
                if (tL_error3 != null) {
                    qicVar.a(tL_error3);
                    break;
                } else if (tLObject2 instanceof TL_stories.TL_premium_myBoosts) {
                    TL_stories.TL_premium_myBoosts tL_premium_myBoosts2 = (TL_stories.TL_premium_myBoosts) tLObject2;
                    zg7Var3.i4(tL_premium_myBoosts2.users, false);
                    zg7Var3.b4(tL_premium_myBoosts2.chats, false);
                    qicVar2.a(tL_premium_myBoosts2);
                    break;
                }
                break;
            case 4:
                TLObject tLObject3 = (TLObject) obj4;
                zg7 zg7Var4 = (zg7) obj5;
                iv0 iv0Var = (iv0) obj3;
                kn0 kn0Var = (kn0) obj2;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj;
                if (tLObject3 instanceof TLRPC.TL_payments_checkedGiftCode) {
                    TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode = (TLRPC.TL_payments_checkedGiftCode) tLObject3;
                    zg7Var4.b4(tL_payments_checkedGiftCode.chats, false);
                    zg7Var4.i4(tL_payments_checkedGiftCode.users, false);
                    iv0Var.a(tL_payments_checkedGiftCode);
                }
                kn0Var.a(tL_error4);
                break;
            case 5:
                ow0 ow0Var = (ow0) obj5;
                String str4 = (String) obj4;
                TLRPC.TL_inputInvoiceSlug tL_inputInvoiceSlug = (TLRPC.TL_inputInvoiceSlug) obj3;
                TLObject tLObject4 = (TLObject) obj2;
                if (((TLRPC.TL_error) obj) != null) {
                    ow0Var.D(str4, "failed", false);
                    break;
                } else {
                    ow0Var.c.n(tL_inputInvoiceSlug, str4, tLObject4);
                    break;
                }
            case 6:
                ow0 ow0Var2 = (ow0) obj5;
                mw0 mw0Var = (mw0) obj3;
                String str5 = (String) obj2;
                String str6 = (String) obj;
                if (((TLObject) obj4) instanceof TLRPC.TL_boolTrue) {
                    Context context = ow0Var2.getContext();
                    String r = mhc.r(ow0Var2.V);
                    final iv0 iv0Var2 = new iv0((Object) ow0Var2, (Object) mw0Var, (Object) str5, (Object) str6, (byte) 1);
                    HashMap hashMap = jq0.g;
                    ?? alertDialog$Builder = new AlertDialog$Builder(context);
                    String M0 = pf6.M0(2131753080, null);
                    pd pdVar = alertDialog$Builder.a;
                    pdVar.S = M0;
                    pdVar.U = ol.T2(pf6.a0(null, null, 2131753081, r));
                    ?? linearLayout = new LinearLayout(context);
                    linearLayout.setPadding(ol.M(22.0f), 0, ol.M(22.0f), 0);
                    linearLayout.setOrientation(0);
                    ImageView imageView = new ImageView(context);
                    imageView.setScaleType(ImageView.ScaleType.CENTER);
                    int M = ol.M(44.0f);
                    int i3 = xtb.Fi;
                    ShapeDrawable K = xtb.K(M, xtb.w0(null, i3, false));
                    rub M2 = vub.M(i3);
                    imageView.setBackground(K);
                    vub.j(imageView, K, M2, null, null);
                    imageView.setImageResource(R.drawable.msg_round_file_s);
                    linearLayout.addView(imageView, tye.t(44, 44, 19, 0, 0, 10, 0));
                    ?? linearLayout2 = new LinearLayout(context);
                    linearLayout2.setOrientation(1);
                    TextView textView = new TextView(context);
                    textView.setTextSize(1, 15.0f);
                    textView.setTypeface(ol.o());
                    textView.setText(str6);
                    vub.X(textView, xtb.n5, null);
                    linearLayout2.addView(textView, tye.k(0.0f, 0.0f, 0.0f, 3.0f, -1, -2));
                    ?? unVar = new un(context, true, true, true);
                    unVar.setTextSize(ol.M(12.0f));
                    SpannableString spannableString = new SpannableString("l");
                    ye6 ye6Var = new ye6(ol.M(55.0f), unVar);
                    int i4 = xtb.ve;
                    ye6Var.a(xtb.p1(0.35f, xtb.w0(null, i4, false)), xtb.p1(0.075f, xtb.w0(null, i4, false)));
                    spannableString.setSpan(ye6Var, 0, 1, 33);
                    unVar.setText(spannableString);
                    c cVar = new c(unVar, (byte) 16);
                    HashMap hashMap2 = jq0.h;
                    if (hashMap2.containsKey(str5)) {
                        Pair pair = (Pair) hashMap2.get(str5);
                        cVar.a((String) pair.first, (Long) pair.second);
                    } else {
                        new dq0(str5, cVar).execute(str5);
                    }
                    vub.U(unVar, i4, null);
                    linearLayout2.addView(unVar, tye.o(-1, 15));
                    linearLayout.addView(linearLayout2, tye.t(-1, -2, 23, 0, 0, 0, 2));
                    alertDialog$Builder.n(linearLayout);
                    final boolean[] zArr = new boolean[1];
                    alertDialog$Builder.g(pf6.M0(2131752562, null), new md() { // from class: cq0
                        @Override // md
                        public final void n(pd pdVar2, int i5) {
                            byte b4 = b3;
                            iv0 iv0Var3 = iv0Var2;
                            boolean[] zArr2 = zArr;
                            switch (b4) {
                                case 0:
                                    if (!zArr2[0]) {
                                        iv0Var3.a(Boolean.FALSE);
                                        zArr2[0] = true;
                                        break;
                                    }
                                    break;
                                default:
                                    if (!zArr2[0]) {
                                        iv0Var3.a(Boolean.TRUE);
                                        zArr2[0] = true;
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    alertDialog$Builder.j(pf6.M0(2131753082, null), new md() { // from class: cq0
                        @Override // md
                        public final void n(pd pdVar2, int i5) {
                            byte b4 = b2;
                            iv0 iv0Var3 = iv0Var2;
                            boolean[] zArr2 = zArr;
                            switch (b4) {
                                case 0:
                                    if (!zArr2[0]) {
                                        iv0Var3.a(Boolean.FALSE);
                                        zArr2[0] = true;
                                        break;
                                    }
                                    break;
                                default:
                                    if (!zArr2[0]) {
                                        iv0Var3.a(Boolean.TRUE);
                                        zArr2[0] = true;
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    pdVar.setOnDismissListener(new of(zArr, iv0Var2, (byte) 5));
                    pdVar.show();
                    break;
                } else {
                    ow0Var2.u(mw0Var, "file_download_requested", ow0.x("cancelled", "status"));
                    break;
                }
            case 7:
                ow0 ow0Var3 = (ow0) obj5;
                mw0 mw0Var2 = (mw0) obj3;
                String str7 = (String) obj2;
                String str8 = (String) obj;
                if (((WebView) obj4) != ow0Var3.a || !ow0Var3.m(mw0Var2)) {
                    ow0Var3.e("onBotWebMessage ignored after document change");
                    break;
                } else {
                    ow0Var3.C(ow0Var3.s0, mw0Var2, str7, str8);
                    break;
                }
                break;
            case 8:
                ow0 ow0Var4 = (ow0) obj5;
                TLObject tLObject5 = (TLObject) obj4;
                String[] strArr = (String[]) obj3;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj;
                pd pdVar2 = (pd) obj2;
                if (tLObject5 != null) {
                    strArr[0] = "allowed";
                    if (tLObject5 instanceof TLRPC.Updates) {
                        zg7.s1(ow0Var4.N).X3((TLRPC.Updates) tLObject5, false);
                    }
                }
                if (tL_error5 != null) {
                    ow0Var4.Y(tL_error5.text);
                }
                pdVar2.dismiss();
                break;
            case 9:
                String str9 = (String) obj4;
                String str10 = (String) obj3;
                String str11 = (String) obj2;
                String str12 = (String) obj;
                kw0 kw0Var = ((jw0) obj5).a;
                try {
                    DownloadManager.Request request = new DownloadManager.Request(Uri.parse(str9));
                    request.setMimeType(str10);
                    request.addRequestHeader("User-Agent", str11);
                    request.setDescription(pf6.M0(2131742472, null));
                    request.setTitle(str12);
                    request.setNotificationVisibility(1);
                    request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, str12);
                    DownloadManager downloadManager = (DownloadManager) kw0Var.getContext().getSystemService("download");
                    if (downloadManager != null) {
                        downloadManager.enqueue(request);
                    }
                    ow0 ow0Var5 = kw0Var.R;
                    if (ow0Var5 != null) {
                        new b41(ow0Var5, ow0Var5.e).Q(R.raw.ic_download, 36, ol.T2(pf6.a0(null, null, 2131742471, str12))).k(true);
                        break;
                    }
                } catch (Exception e) {
                    ve4.g(e, true);
                    return;
                }
                break;
            case 10:
                BotWebViewContainer$WebViewProxy botWebViewContainer$WebViewProxy = (BotWebViewContainer$WebViewProxy) obj5;
                String str13 = (String) obj4;
                byte[] bArr = (byte[]) obj3;
                String str14 = (String) obj2;
                String str15 = (String) obj;
                kw0 kw0Var2 = botWebViewContainer$WebViewProxy.b;
                if (botWebViewContainer$WebViewProxy.a != null) {
                    long currentTimeMillis = System.currentTimeMillis();
                    ow0 ow0Var6 = botWebViewContainer$WebViewProxy.a;
                    if (currentTimeMillis - ow0Var6.Q > 10000) {
                        kw0Var2.c("window.navigator.__share__receive(\"security\")");
                        break;
                    } else {
                        ow0Var6.Q = 0L;
                        Context context2 = kw0Var2.getContext();
                        Activity X = ol.X(context2);
                        if (X == null && (launchActivity = LaunchActivity.H1) != null) {
                            X = launchActivity;
                        }
                        if (context2 == null || X == null || !(X instanceof LaunchActivity) || X.isFinishing() || !kw0Var2.isAttachedToWindow()) {
                            kw0Var2.c("window.navigator.__share__receive(\"security\")");
                            break;
                        } else {
                            LaunchActivity launchActivity2 = (LaunchActivity) X;
                            try {
                                jSONObject = new JSONObject(str13);
                                str = jSONObject.optString("url", null);
                                try {
                                    str2 = jSONObject.optString("text", null);
                                } catch (Exception e2) {
                                    e = e2;
                                    str2 = null;
                                }
                            } catch (Exception e3) {
                                e = e3;
                                str = null;
                                str2 = null;
                            }
                            try {
                                str3 = jSONObject.optString("title", null);
                            } catch (Exception e4) {
                                e = e4;
                                ve4.g(e, true);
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
                                launchActivity2.q1 = new jg2(botWebViewContainer$WebViewProxy, (byte) 9);
                                launchActivity2.startActivityForResult(Intent.createChooser(intent, pf6.M0(2131745174, null)), 521);
                                return;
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
                                        File A = qe4.A(4);
                                        StringBuilder sb3 = new StringBuilder();
                                        sb3.append(qe4.r(str14 == null ? "file" : str14));
                                        sb3.append(b3 > 0 ? jg4.n(b3, " (", ")") : "");
                                        file = new File(A, sb3.toString());
                                        b3++;
                                    } else {
                                        try {
                                            FileOutputStream fileOutputStream = new FileOutputStream(file);
                                            fileOutputStream.write(bArr);
                                            fileOutputStream.close();
                                        } catch (Exception e5) {
                                            ve4.g(e5, true);
                                        }
                                        try {
                                            if (str15 == null) {
                                                intent2.setType("text/plain");
                                            } else {
                                                intent2.setType(str15);
                                            }
                                            if (str14 != null) {
                                                intent2.putExtra("android.intent.extra.TITLE", str14);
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
                                            ve4.g(e6, true);
                                        }
                                    }
                                }
                            } else {
                                intent2.setType("text/plain");
                            }
                            launchActivity2.q1 = new jg2(botWebViewContainer$WebViewProxy, (byte) 9);
                            launchActivity2.startActivityForResult(Intent.createChooser(intent2, pf6.M0(2131745174, null)), 521);
                        }
                    }
                }
                break;
            case 11:
                u81 u81Var = (u81) obj5;
                a81 a81Var = (a81) obj4;
                TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = (TLRPC.TL_documentAttributeAudio) obj3;
                a81Var.e.b = false;
                tL_documentAttributeAudio.title = (String) obj2;
                tL_documentAttributeAudio.performer = (String) obj;
                woc wocVar = u81Var.n;
                for (int i5 = 0; i5 < wocVar.getViewPages().length; i5++) {
                    mc9 a = u81Var.a(wocVar.getViewPages()[i5]);
                    if (a != null && ((g81) a.getAdapter()).d == 3) {
                        g81 g81Var = (g81) a.getAdapter();
                        int i6 = 0;
                        while (true) {
                            if (i6 >= g81Var.e.size()) {
                                break;
                            } else if (((n81) g81Var.e.get(i6)).d == a81Var) {
                                g81Var.g(i6);
                            } else {
                                i6++;
                            }
                        }
                    }
                }
                break;
            case 12:
                ((CameraController) obj5).lambda$open$10((CameraSession) obj4, (Runnable) obj3, (SurfaceTexture) obj2, (Runnable) obj);
                break;
            case 13:
                wf1 wf1Var = (wf1) obj5;
                String str16 = (String) obj4;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj;
                TLObject tLObject6 = (TLObject) obj3;
                TL_account.checkUsername checkusername = (TL_account.checkUsername) obj2;
                wf1Var.e = 0;
                String str17 = wf1Var.f;
                if (str17 != null && str17.equals(str16)) {
                    if (tL_error6 != null || !(tLObject6 instanceof TLRPC.TL_boolTrue)) {
                        if (wf1Var.H != null) {
                            if (tL_error6 != null && "USERNAME_INVALID".equals(tL_error6.text) && checkusername.username.length() == 4) {
                                wf1Var.H.setText(pf6.M0(2131743295, null));
                                uf1 uf1Var = wf1Var.H;
                                int i7 = xtb.p7;
                                uf1Var.setTag(Integer.valueOf(i7));
                                vub.X(wf1Var.H, i7, null);
                            } else if (tL_error6 == null || !"USERNAME_PURCHASE_AVAILABLE".equals(tL_error6.text)) {
                                wf1Var.H.setText(pf6.M0(2131743299, null));
                                uf1 uf1Var2 = wf1Var.H;
                                int i8 = xtb.p7;
                                uf1Var2.setTag(Integer.valueOf(i8));
                                vub.X(wf1Var.H, i8, null);
                            } else {
                                int length = checkusername.username.length();
                                uf1 uf1Var3 = wf1Var.H;
                                if (length == 4) {
                                    uf1Var3.setText(pf6.M0(2131743294, null));
                                } else {
                                    uf1Var3.setText(pf6.M0(2131743298, null));
                                }
                                uf1 uf1Var4 = wf1Var.H;
                                int i9 = xtb.F6;
                                uf1Var4.setTag(Integer.valueOf(i9));
                                vub.X(wf1Var.H, i9, null);
                            }
                            vf1 vf1Var = wf1Var.G;
                            if (vf1Var != null) {
                                int i10 = vf1.f;
                                vf1Var.a();
                                break;
                            }
                        }
                    } else {
                        uf1 uf1Var5 = wf1Var.H;
                        if (uf1Var5 != null) {
                            uf1Var5.setText(pf6.a0("UsernameAvailable", null, 2131743308, str16));
                            uf1 uf1Var6 = wf1Var.H;
                            int i11 = xtb.w6;
                            uf1Var6.setTag(Integer.valueOf(i11));
                            vub.X(wf1Var.H, i11, null);
                            vf1 vf1Var2 = wf1Var.G;
                            if (vf1Var2 != null) {
                                int i12 = vf1.f;
                                vf1Var2.a();
                                break;
                            }
                        }
                    }
                }
                break;
            case 14:
                TLRPC.TL_messages_exportedChatInvite tL_messages_exportedChatInvite = (TLRPC.TL_messages_exportedChatInvite) obj3;
                boolean[] zArr2 = (boolean[]) obj2;
                pd pdVar3 = (pd) obj;
                xg1 xg1Var = ((sg1) obj5).a.n;
                xg1Var.C0 = false;
                xg1Var.A0.put(((TLRPC.TL_chatInviteExported) obj4).link, tL_messages_exportedChatInvite == null ? 0 : tL_messages_exportedChatInvite);
                if (!zArr2[0]) {
                    pdVar3.dismiss();
                    if (tL_messages_exportedChatInvite != null) {
                        xg1Var.e1(tL_messages_exportedChatInvite, xg1Var.B0);
                        break;
                    } else {
                        wt2.v(null, 2131748656, b41.b0(xg1Var), R.raw.linkbroken, 36);
                        break;
                    }
                }
                break;
            case 15:
                xi1 xi1Var = (xi1) obj5;
                boolean[] zArr3 = (boolean[]) obj4;
                int[] iArr = (int[]) obj3;
                int[] iArr2 = (int[]) obj2;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) obj;
                xi1Var.getClass();
                if (!zArr3[0] && (i = iArr[0]) < iArr2[0]) {
                    if (tL_error7 != null) {
                        zArr3[0] = true;
                        if ("BOOSTS_REQUIRED".equals(tL_error7.text)) {
                            xi1Var.getMessagesController().G0().b(xi1Var.a, xi1Var.c, new bi1(xi1Var, b2));
                            break;
                        } else {
                            xi1Var.Q.setLoading(false);
                            b41.b0(xi1Var).Q(R.raw.error, 36, pf6.a0(null, null, 2131743519, tL_error7.text)).j();
                            break;
                        }
                    } else {
                        int i13 = i + 1;
                        iArr[0] = i13;
                        if (i13 == iArr2[0]) {
                            xi1Var.finishFragment();
                            e eVar = xi1Var.m0;
                            if (eVar != null) {
                                if (eVar instanceof ua2) {
                                    ((ua2) eVar).t0();
                                }
                                wt2.v(null, xi1Var.d ? 2131749244 : 2131752426, b41.b0(xi1Var.m0), R.raw.contact_check, 36);
                                xi1Var.m0 = null;
                            }
                            xi1Var.Q.setLoading(false);
                            break;
                        }
                    }
                }
                break;
            case 16:
                hj1 hj1Var = (hj1) obj5;
                String str18 = (String) obj4;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) obj;
                TLObject tLObject7 = (TLObject) obj3;
                TLRPC.TL_channels_checkUsername tL_channels_checkUsername = (TLRPC.TL_channels_checkUsername) obj2;
                hj1Var.Y = 0;
                String str19 = hj1Var.Z;
                if (str19 != null && str19.equals(str18)) {
                    if (tL_error8 == null) {
                        if (tLObject7 instanceof TLRPC.TL_boolTrue) {
                            hj1Var.W.setText(pf6.a0("LinkAvailable", null, 2131748667, str18));
                            uf1 uf1Var7 = hj1Var.W;
                            int i14 = xtb.w6;
                            uf1Var7.setTag(Integer.valueOf(i14));
                            vub.X(hj1Var.W, i14, null);
                            hj1Var.b0 = true;
                            break;
                        }
                    } else if ("USERNAME_INVALID".equals(tL_error8.text) && tL_channels_checkUsername.username.length() == 4) {
                        hj1Var.W.setText(pf6.M0(2131743295, null));
                        vub.X(hj1Var.W, xtb.p7, null);
                        hj1Var.b0 = false;
                        break;
                    }
                    if (tL_error8 != null) {
                        if ("USERNAME_PURCHASE_AVAILABLE".equals(tL_error8.text)) {
                            int length2 = tL_channels_checkUsername.username.length();
                            uf1 uf1Var8 = hj1Var.W;
                            if (length2 == 4) {
                                uf1Var8.setText(pf6.M0(2131743294, null));
                            } else {
                                uf1Var8.setText(pf6.M0(2131743298, null));
                            }
                            vub.X(hj1Var.W, xtb.F6, null);
                        } else if ("CHANNELS_ADMIN_PUBLIC_TOO_MUCH".equals(tL_error8.text)) {
                            vub.X(hj1Var.W, xtb.p7, null);
                            hj1Var.l0 = false;
                            hj1Var.l0();
                        }
                        hj1Var.b0 = false;
                    }
                    vub.X(hj1Var.W, xtb.p7, null);
                    hj1Var.W.setText(pf6.M0(2131748655, null));
                    hj1Var.b0 = false;
                }
                break;
            case 17:
                ((bw1) obj5).f9((View) obj4, (boolean[]) obj3, (m8) obj2, (View) obj);
                break;
            case 18:
                bw1 bw1Var = (bw1) obj5;
                boolean[] zArr4 = (boolean[]) obj4;
                boolean[] zArr5 = (boolean[]) obj3;
                ImageView imageView2 = (ImageView) obj2;
                ImageView imageView3 = (ImageView) obj;
                if (!zArr4[0]) {
                    zArr4[0] = true;
                    long[] jArr = {-1};
                    cp1 cp1Var = new cp1(jArr, zArr5, imageView2, imageView3, (byte) 1);
                    TLRPC.TL_messages_rateTranscribedAudio tL_messages_rateTranscribedAudio = new TLRPC.TL_messages_rateTranscribedAudio();
                    tL_messages_rateTranscribedAudio.msg_id = bw1Var.v5.e1();
                    tL_messages_rateTranscribedAudio.peer = bw1Var.getMessagesController().m1(bw1Var.v5.k.peer_id);
                    tL_messages_rateTranscribedAudio.transcription_id = bw1Var.v5.k.voiceTranscriptionId;
                    tL_messages_rateTranscribedAudio.good = zArr5[0];
                    bw1Var.getConnectionsManager().sendRequest(tL_messages_rateTranscribedAudio, new co0((Object) bw1Var, (Object) cp1Var, (Object) jArr, (byte) 17));
                    ol.e3(cp1Var, 150L);
                    break;
                }
                break;
            case 19:
                lv1 lv1Var = (lv1) obj5;
                pd[] pdVarArr = (pd[]) obj3;
                t87 t87Var = (t87) obj2;
                o1 o1Var = (o1) obj;
                bw1 bw1Var2 = lv1Var.a;
                if (((TLRPC.Message) obj4).suggested_post.schedule_date == 0) {
                    pdVarArr[0].setOnDismissListener(null);
                    ky0 ky0Var = (ky0) qj.Q(bw1Var2.getParentActivity(), 0L, new f11((Object) lv1Var, (Object) t87Var, (byte) 18), bw1Var2.getResourceProvider(), 1).a;
                    ky0Var.show();
                    ky0Var.setOnDismissListener(o1Var);
                    break;
                } else {
                    bw1Var2.getMessagesController().t(t87Var.k.id, 0, uh3.n(t87Var.k.peer_id), null, false);
                    break;
                }
            case 20:
                c cVar2 = (c) obj5;
                FrameLayout frameLayout = (FrameLayout) obj4;
                gz1 gz1Var = (gz1) obj3;
                ChatActivityEnterView chatActivityEnterView = cVar2.a;
                int i15 = ChatActivityEnterView.Y7;
                cp3 D0 = chatActivityEnterView.D0();
                cz1 cz1Var = new cz1(cVar2, frameLayout, b2);
                jg2 jg2Var = new jg2((bn9) obj2, (byte) 16);
                kk1 kk1Var = new kk1((otc) obj, frameLayout, (byte) 29);
                D0.n();
                Context context3 = D0.h;
                stb stbVar = D0.n;
                iz4 iz4Var = new iz4(context3, gz1Var, stbVar, cz1Var);
                int[] iArr3 = new int[2];
                gz1Var.getLocationInWindow(iArr3);
                iz4Var.c0 = iArr3[1] > ol.q.y / 2;
                iz4Var.a0 = true;
                iz4Var.M = ol.M(220.0f);
                iz4Var.L = xtb.p1(0.74f, xtb.v0(xtb.d6, stbVar));
                iz4Var.n = ol.M(292.0f);
                int v0 = xtb.v0(xtb.G6, stbVar);
                ArrayList N = D0.N();
                int size = N.size();
                while (i2 < size) {
                    Object obj6 = N.get(i2);
                    i2++;
                    zn3 zn3Var = (zn3) obj6;
                    iz4Var.a(new bp3(D0.h, zn3Var, v0, D0.f.a.R, false), 44, new ui3(jg2Var, zn3Var, (byte) 18));
                }
                iz4Var.setFocusableInTouchMode(true);
                iz4Var.setOnKeyListener(new dz1(iz4Var, (byte) 3));
                iz4Var.R = kk1Var;
                frameLayout.addView(iz4Var, new FrameLayout.LayoutParams(-1, -1));
                iz4Var.requestFocus();
                iz4Var.g();
                break;
            case 21:
                c cVar3 = (c) obj5;
                xtc xtcVar = (xtc) obj4;
                qtc qtcVar = (qtc) obj2;
                ztc ztcVar = (ztc) obj;
                ChatActivityEnterView chatActivityEnterView2 = cVar3.a;
                ej8 a6 = chatActivityEnterView2.E3.a6(xtcVar, (ls9) obj3);
                if (a6 == null) {
                    ol.C2(xtcVar);
                    break;
                } else {
                    int J0 = chatActivityEnterView2.J0(xtb.E8);
                    ArrayList N2 = chatActivityEnterView2.D0().N();
                    int size2 = N2.size();
                    int i16 = 0;
                    while (i16 < size2) {
                        Object obj7 = N2.get(i16);
                        i16++;
                        zn3 zn3Var2 = (zn3) obj7;
                        a6.f(new bp3(chatActivityEnterView2.getContext(), zn3Var2, J0, chatActivityEnterView2.R, false), 48, new fz1(qtcVar, zn3Var2, b3));
                    }
                    a6.J = new fz1(cVar3, xtcVar, b2);
                    chatActivityEnterView2.t1 = true;
                    ChatActivityEnterView.RecordCircle recordCircle = chatActivityEnterView2.C2;
                    if (recordCircle != null) {
                        recordCircle.invalidate();
                    }
                    Objects.requireNonNull(ztcVar);
                    a6.K = new jg2(ztcVar, (byte) 17);
                    int[] iArr4 = new int[2];
                    chatActivityEnterView2.getLocationInWindow(iArr4);
                    a6.F = iArr4[1];
                    a6.H = ol.M(316.0f);
                    a6.m();
                    break;
                }
            case 22:
                jb2 jb2Var = (jb2) obj5;
                String str20 = (String) obj4;
                TLRPC.TL_error tL_error9 = (TLRPC.TL_error) obj;
                TLObject tLObject8 = (TLObject) obj3;
                TLRPC.TL_channels_checkUsername tL_channels_checkUsername2 = (TLRPC.TL_channels_checkUsername) obj2;
                jb2Var.i0 = 0;
                String str21 = jb2Var.j0;
                if (str21 != null && str21.equals(str20)) {
                    if (tL_error9 == null) {
                        if (tLObject8 instanceof TLRPC.TL_boolTrue) {
                            jb2Var.h.setText(pf6.a0("LinkAvailable", null, 2131748667, str20));
                            jb2Var.h.setTextColorByKey(xtb.w6);
                            jb2Var.l0 = true;
                            break;
                        }
                    } else if ("USERNAME_INVALID".equals(tL_error9.text) && tL_channels_checkUsername2.username.length() == 4) {
                        jb2Var.h.setText(pf6.M0(2131743295, null));
                        vub.X(jb2Var.h.getTextView(), xtb.p7, null);
                        jb2Var.l0 = false;
                        break;
                    }
                    if (tL_error9 != null) {
                        if ("USERNAME_PURCHASE_AVAILABLE".equals(tL_error9.text)) {
                            int length3 = tL_channels_checkUsername2.username.length();
                            db2 db2Var = jb2Var.h;
                            if (length3 == 4) {
                                db2Var.setText(pf6.M0(2131743294, null));
                            } else {
                                db2Var.setText(pf6.M0(2131743298, null));
                            }
                            vub.X(jb2Var.h.getTextView(), xtb.F6, null);
                        } else if ("CHANNELS_ADMIN_PUBLIC_TOO_MUCH".equals(tL_error9.text)) {
                            jb2Var.d0 = false;
                            jb2Var.f0();
                        }
                        jb2Var.l0 = false;
                    }
                    jb2Var.h.setText(pf6.M0(2131748655, null));
                    jb2Var.h.setTextColorByKey(xtb.p7);
                    jb2Var.l0 = false;
                }
                break;
            case 23:
                ((gf2) obj5).l0((TLRPC.TL_error) obj, (TLRPC.TL_inputCheckPasswordSRP) obj4, (TwoStepVerificationActivity) obj3, (TLRPC.TL_channels_editCreator) obj2);
                break;
            case 24:
                a();
                break;
            case 25:
                b();
                break;
            case 26:
                c();
                break;
            case 27:
                ((rl3) obj5).p4((TLObject) obj4, (TLRPC.UserFull) obj3, (TL_account.TL_birthday) obj2, (TLRPC.TL_error) obj);
                break;
            case 28:
                d();
                break;
            default:
                xz4 xz4Var = (xz4) obj5;
                j11 j11Var = (j11) obj4;
                pd pdVar4 = (pd) obj3;
                TLRPC.Updates updates = (TLRPC.Updates) obj2;
                TLRPC.TL_error tL_error10 = (TLRPC.TL_error) obj;
                bxa bxaVar = xz4Var.z1;
                if (bxaVar != null) {
                    bxaVar.run();
                }
                j11Var.c(false);
                pdVar4.dismiss();
                xz4Var.dismiss();
                e S = LaunchActivity.S();
                if (S != null) {
                    if (updates != null) {
                        t31 I = b41.b0(S).I(R.raw.forward, pf6.M0(2131749637, null), ol.T2(pf6.a0(null, null, 2131749638, xz4Var.j1, uh3.s(xz4Var.k1))));
                        I.u = true;
                        I.j();
                        break;
                    } else {
                        b41.b0(S).g0(tL_error10, false);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ pe7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.c = obj5;
    }

    public /* synthetic */ pe7(Object obj, TLRPC.TL_error tL_error, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = tL_error;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    public /* synthetic */ pe7(TLObject tLObject, zg7 zg7Var, iv0 iv0Var, kn0 kn0Var, TLRPC.TL_error tL_error) {
        this.a = (byte) 4;
        this.d = tLObject;
        this.b = zg7Var;
        this.e = iv0Var;
        this.f = kn0Var;
        this.c = tL_error;
    }

    public /* synthetic */ pe7(TLRPC.TL_error tL_error, qic qicVar, TLObject tLObject, zg7 zg7Var, qic qicVar2, byte b) {
        this.a = b;
        this.c = tL_error;
        this.d = qicVar;
        this.e = tLObject;
        this.b = zg7Var;
        this.f = qicVar2;
    }

    public /* synthetic */ pe7(e eVar, String str, TLRPC.TL_error tL_error, TLObject tLObject, TLObject tLObject2, byte b) {
        this.a = b;
        this.b = eVar;
        this.d = str;
        this.c = tL_error;
        this.e = tLObject;
        this.f = tLObject2;
    }
}
