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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class cf7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ cf7(uw0 uw0Var, TLObject tLObject, String[] strArr, TLRPC.TL_error tL_error, wd wdVar) {
        this.a = (byte) 8;
        this.b = uw0Var;
        this.d = tLObject;
        this.e = strArr;
        this.c = tL_error;
        this.f = wdVar;
    }

    private final void a() {
        vg2 vg2Var = (vg2) this.b;
        TL_account.Tl_chatThemes tl_chatThemes = (TL_account.Tl_chatThemes) this.c;
        ArrayList arrayList = (ArrayList) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        gg2 gg2Var = (gg2) this.f;
        ug2 ug2Var = vg2Var.f;
        ug2Var.e = tl_chatThemes.next_offset;
        ug2Var.a = tl_chatThemes.hash;
        ug2Var.b = System.currentTimeMillis();
        ArrayList arrayList3 = (ArrayList) ug2Var.d;
        if (arrayList3 == null) {
            ug2Var.d = new ArrayList(arrayList);
        } else {
            arrayList3.addAll(arrayList);
        }
        if (TextUtils.isEmpty(tl_chatThemes.next_offset)) {
            ug2Var.c = true;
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
            m14 m14Var = (m14) obj;
            HashMap hashMap = vg2Var.e;
            vwb vwbVar = m14Var.c;
            if (vwbVar != null && (str = vwbVar.b) == null) {
                str = vwbVar.a;
            }
            hashMap.put(str, m14Var);
        }
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj2 = arrayList2.get(i);
            i++;
            TLRPC.TL_chatThemeUniqueGift tL_chatThemeUniqueGift = (TLRPC.TL_chatThemeUniqueGift) obj2;
            vg2Var.r(ai3.n(tL_chatThemeUniqueGift.gift.theme_peer), tL_chatThemeUniqueGift.gift.slug);
        }
        gg2Var.onComplete(null);
    }

    private final void b() {
        vh2 vh2Var = (vh2) this.b;
        ArrayList arrayList = (ArrayList) this.c;
        qm6 qm6Var = (qm6) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        ArrayList arrayList3 = (ArrayList) this.f;
        u2a u2aVar = vh2Var.h;
        wh2 wh2Var = vh2Var.E;
        if (wh2Var.o1) {
            vh2Var.s = false;
            vh2Var.d = arrayList;
            vh2Var.e = qm6Var;
            vh2Var.f = arrayList2;
            u2aVar.f(arrayList, null);
            if (!se2.T(wh2Var.n)) {
                ArrayList arrayList4 = u2aVar.g;
                arrayList4.clear();
                arrayList4.addAll(arrayList3);
            }
            int i = vh2Var.r;
            vh2Var.f();
            if (vh2Var.r > i) {
                wh2Var.C0(i);
            }
            if (u2aVar.e() || vh2Var.r != 0) {
                return;
            }
            wh2Var.b.e(false, true);
        }
    }

    private final void c() {
        ty2 ty2Var = (ty2) this.b;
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
                    TLRPC.TL_messages_stickerSet n0 = yw6.d0(ty2Var.r).n0(tL_inputStickerSetID, true);
                    if (n0 == null || n0.documents.size() < 120) {
                        arrayList.add(stickerSetCovered2);
                    }
                }
            }
            if (tL_messages_myStickers.sets.size() == tL_messages_getMyStickers.limit) {
                tL_messages_getMyStickers.offset_id = ((TLRPC.StickerSetCovered) f10.g(1, tL_messages_myStickers.sets)).set.id;
                ConnectionsManager.getInstance(ty2Var.r).sendRequest(tL_messages_getMyStickers, new io0((Object) ty2Var, (Object) arrayList, (Object) tL_messages_getMyStickers, (byte) 20));
            }
        }
    }

    private final void d() {
        ua4 ua4Var = (ua4) this.b;
        TLObject tLObject = (TLObject) this.c;
        TLRPC.TL_getFactCheck tL_getFactCheck = (TLRPC.TL_getFactCheck) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        HashMap hashMap = (HashMap) this.f;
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
            ta4 ta4Var = (ta4) arrayList.get(i4);
            Integer num2 = tL_getFactCheck.msg_id.get(i4);
            num2.getClass();
            TLRPC.TL_factCheck tL_factCheck = (TLRPC.TL_factCheck) hashMap2.get(num2);
            mkc mkcVar = (mkc) hashMap.get(ta4Var);
            if (tL_factCheck != null && !tL_factCheck.need_check && mkcVar != null) {
                mkcVar.a(tL_factCheck);
                i3++;
                ua4Var.d.remove(ta4Var);
            }
        }
        if (i3 > 0) {
            yt7.f(ua4Var.a).k(yt7.E3, new Object[0]);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:257:0x06bf  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x06c6  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x06d4  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x06f4  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x0790  */
    /* JADX WARN: Type inference failed for: r14v4, types: [int] */
    /* JADX WARN: Type inference failed for: r2v10, types: [org.telegram.ui.ActionBar.AlertDialog$Builder] */
    /* JADX WARN: Type inference failed for: r3v13, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r4v26, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r5v5, types: [android.view.View, ao, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v13, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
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
                xj.c0(((qh7) obj5).currentAccount, (TLRPC.TL_error) obj, (e) obj4, (TLRPC.TL_channels_updateUsername) obj3, new Object[0]);
                ((Runnable) obj2).run();
                break;
            case 1:
                qh7 qh7Var = (qh7) obj5;
                TLRPC.User user = (TLRPC.User) obj4;
                TLRPC.Chat chat = (TLRPC.Chat) obj3;
                ch7 ch7Var = (ch7) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                e Q = LaunchActivity.Q();
                if (Q != null && Q.getParentActivity() != null) {
                    z86 z86Var = new z86(11, qh7Var.currentAccount, null, Q.getParentActivity(), Q);
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(user);
                    z86Var.o1(chat, arrayList, null, null, null);
                    z86Var.show();
                }
                ch7Var.b(tL_error);
                break;
            case 2:
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj;
                y0 y0Var = (y0) obj4;
                TLObject tLObject = (TLObject) obj3;
                qh7 qh7Var2 = (qh7) obj5;
                yt ytVar = (yt) obj2;
                if (tL_error2 != null) {
                    y0Var.a(tL_error2);
                    break;
                } else if (tLObject instanceof TL_stories.TL_premium_myBoosts) {
                    TL_stories.TL_premium_myBoosts tL_premium_myBoosts = (TL_stories.TL_premium_myBoosts) tLObject;
                    qh7Var2.k4(tL_premium_myBoosts.users, false);
                    qh7Var2.d4(tL_premium_myBoosts.chats, false);
                    ytVar.a(tL_premium_myBoosts);
                    break;
                }
                break;
            case 3:
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj;
                mkc mkcVar = (mkc) obj4;
                TLObject tLObject2 = (TLObject) obj3;
                qh7 qh7Var3 = (qh7) obj5;
                mkc mkcVar2 = (mkc) obj2;
                if (tL_error3 != null) {
                    mkcVar.a(tL_error3);
                    break;
                } else if (tLObject2 instanceof TL_stories.TL_premium_myBoosts) {
                    TL_stories.TL_premium_myBoosts tL_premium_myBoosts2 = (TL_stories.TL_premium_myBoosts) tLObject2;
                    qh7Var3.k4(tL_premium_myBoosts2.users, false);
                    qh7Var3.d4(tL_premium_myBoosts2.chats, false);
                    mkcVar2.a(tL_premium_myBoosts2);
                    break;
                }
                break;
            case 4:
                TLObject tLObject3 = (TLObject) obj4;
                qh7 qh7Var4 = (qh7) obj5;
                ov0 ov0Var = (ov0) obj3;
                qn0 qn0Var = (qn0) obj2;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj;
                if (tLObject3 instanceof TLRPC.TL_payments_checkedGiftCode) {
                    TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode = (TLRPC.TL_payments_checkedGiftCode) tLObject3;
                    qh7Var4.d4(tL_payments_checkedGiftCode.chats, false);
                    qh7Var4.k4(tL_payments_checkedGiftCode.users, false);
                    ov0Var.a(tL_payments_checkedGiftCode);
                }
                qn0Var.a(tL_error4);
                break;
            case 5:
                uw0 uw0Var = (uw0) obj5;
                String str4 = (String) obj4;
                TLRPC.TL_inputInvoiceSlug tL_inputInvoiceSlug = (TLRPC.TL_inputInvoiceSlug) obj3;
                TLObject tLObject4 = (TLObject) obj2;
                if (((TLRPC.TL_error) obj) != null) {
                    uw0Var.D(str4, "failed", false);
                    break;
                } else {
                    uw0Var.c.n(tL_inputInvoiceSlug, str4, tLObject4);
                    break;
                }
            case 6:
                uw0 uw0Var2 = (uw0) obj5;
                sw0 sw0Var = (sw0) obj4;
                String str5 = (String) obj3;
                String str6 = (String) obj2;
                if (((TLObject) obj) instanceof TLRPC.TL_boolTrue) {
                    Context context = uw0Var2.getContext();
                    String r = ijc.r(uw0Var2.V);
                    final ov0 ov0Var2 = new ov0((Object) uw0Var2, (Object) sw0Var, (Object) str5, (Object) str6, (byte) 1);
                    HashMap hashMap = pq0.g;
                    ?? alertDialog$Builder = new AlertDialog$Builder(context);
                    String M0 = fg6.M0(2131753081, null);
                    wd wdVar = alertDialog$Builder.a;
                    wdVar.S = M0;
                    wdVar.U = ul.U2(fg6.a0(null, null, 2131753082, r));
                    ?? linearLayout = new LinearLayout(context);
                    linearLayout.setPadding(ul.M(22.0f), 0, ul.M(22.0f), 0);
                    linearLayout.setOrientation(0);
                    ImageView imageView = new ImageView(context);
                    imageView.setScaleType(ImageView.ScaleType.CENTER);
                    int M = ul.M(44.0f);
                    int i3 = svb.Di;
                    ShapeDrawable K = svb.K(M, svb.x0(null, i3, false));
                    mwb M2 = qwb.M(i3);
                    imageView.setBackground(K);
                    qwb.j(imageView, K, M2, null, null);
                    imageView.setImageResource(R.drawable.msg_round_file_s);
                    linearLayout.addView(imageView, n0f.t(44, 44, 19, 0, 0, 10, 0));
                    ?? linearLayout2 = new LinearLayout(context);
                    linearLayout2.setOrientation(1);
                    TextView textView = new TextView(context);
                    textView.setTextSize(1, 15.0f);
                    textView.setTypeface(ul.o());
                    textView.setText(str6);
                    qwb.X(textView, svb.n5, null);
                    linearLayout2.addView(textView, n0f.k(0.0f, 0.0f, 0.0f, 3.0f, -1, -2));
                    ?? aoVar = new ao(context, true, true, true);
                    aoVar.setTextSize(ul.M(12.0f));
                    SpannableString spannableString = new SpannableString("l");
                    of6 of6Var = new of6(ul.M(55.0f), aoVar);
                    int i4 = svb.ve;
                    of6Var.a(svb.r1(0.35f, svb.x0(null, i4, false)), svb.r1(0.075f, svb.x0(null, i4, false)));
                    spannableString.setSpan(of6Var, 0, 1, 33);
                    aoVar.setText(spannableString);
                    c cVar = new c(aoVar, (byte) 16);
                    HashMap hashMap2 = pq0.h;
                    if (hashMap2.containsKey(str5)) {
                        Pair pair = (Pair) hashMap2.get(str5);
                        cVar.a((String) pair.first, (Long) pair.second);
                    } else {
                        new jq0(str5, cVar).execute(str5);
                    }
                    qwb.U(aoVar, i4, null);
                    linearLayout2.addView(aoVar, n0f.o(-1, 15));
                    linearLayout.addView(linearLayout2, n0f.t(-1, -2, 23, 0, 0, 0, 2));
                    alertDialog$Builder.n(linearLayout);
                    final boolean[] zArr = new boolean[1];
                    alertDialog$Builder.g(fg6.M0(2131752563, null), new td() { // from class: iq0
                        @Override // td
                        public final void r(wd wdVar2, int i5) {
                            byte b4 = b3;
                            ov0 ov0Var3 = ov0Var2;
                            boolean[] zArr2 = zArr;
                            switch (b4) {
                                case 0:
                                    if (!zArr2[0]) {
                                        ov0Var3.a(Boolean.FALSE);
                                        zArr2[0] = true;
                                        break;
                                    }
                                    break;
                                default:
                                    if (!zArr2[0]) {
                                        ov0Var3.a(Boolean.TRUE);
                                        zArr2[0] = true;
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    alertDialog$Builder.j(fg6.M0(2131753083, null), new td() { // from class: iq0
                        @Override // td
                        public final void r(wd wdVar2, int i5) {
                            byte b4 = b2;
                            ov0 ov0Var3 = ov0Var2;
                            boolean[] zArr2 = zArr;
                            switch (b4) {
                                case 0:
                                    if (!zArr2[0]) {
                                        ov0Var3.a(Boolean.FALSE);
                                        zArr2[0] = true;
                                        break;
                                    }
                                    break;
                                default:
                                    if (!zArr2[0]) {
                                        ov0Var3.a(Boolean.TRUE);
                                        zArr2[0] = true;
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    wdVar.setOnDismissListener(new vf(zArr, ov0Var2, (byte) 5));
                    wdVar.show();
                    break;
                } else {
                    uw0Var2.u(sw0Var, "file_download_requested", uw0.x("cancelled", "status"));
                    break;
                }
            case 7:
                uw0 uw0Var3 = (uw0) obj5;
                sw0 sw0Var2 = (sw0) obj4;
                String str7 = (String) obj3;
                String str8 = (String) obj2;
                if (((WebView) obj) != uw0Var3.a || !uw0Var3.m(sw0Var2)) {
                    uw0Var3.e("onBotWebMessage ignored after document change");
                    break;
                } else {
                    uw0Var3.C(uw0Var3.s0, sw0Var2, str7, str8);
                    break;
                }
                break;
            case 8:
                uw0 uw0Var4 = (uw0) obj5;
                TLObject tLObject5 = (TLObject) obj4;
                String[] strArr = (String[]) obj3;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj;
                wd wdVar2 = (wd) obj2;
                if (tLObject5 != null) {
                    strArr[0] = "allowed";
                    if (tLObject5 instanceof TLRPC.Updates) {
                        qh7.s1(uw0Var4.N).Z3((TLRPC.Updates) tLObject5, false);
                    }
                }
                if (tL_error5 != null) {
                    uw0Var4.Y(tL_error5.text);
                }
                wdVar2.dismiss();
                break;
            case 9:
                String str9 = (String) obj;
                String str10 = (String) obj4;
                String str11 = (String) obj3;
                String str12 = (String) obj2;
                qw0 qw0Var = ((pw0) obj5).a;
                try {
                    DownloadManager.Request request = new DownloadManager.Request(Uri.parse(str9));
                    request.setMimeType(str10);
                    request.addRequestHeader("User-Agent", str11);
                    request.setDescription(fg6.M0(2131742428, null));
                    request.setTitle(str12);
                    request.setNotificationVisibility(1);
                    request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, str12);
                    DownloadManager downloadManager = (DownloadManager) qw0Var.getContext().getSystemService("download");
                    if (downloadManager != null) {
                        downloadManager.enqueue(request);
                    }
                    uw0 uw0Var5 = qw0Var.R;
                    if (uw0Var5 != null) {
                        new h41(uw0Var5, uw0Var5.e).Q(R.raw.ic_download, 36, ul.U2(fg6.a0(null, null, 2131742427, str12))).k(true);
                        break;
                    }
                } catch (Exception e) {
                    if4.g(e, true);
                    return;
                }
                break;
            case 10:
                BotWebViewContainer$WebViewProxy botWebViewContainer$WebViewProxy = (BotWebViewContainer$WebViewProxy) obj5;
                String str13 = (String) obj;
                byte[] bArr = (byte[]) obj4;
                String str14 = (String) obj3;
                String str15 = (String) obj2;
                qw0 qw0Var2 = botWebViewContainer$WebViewProxy.b;
                if (botWebViewContainer$WebViewProxy.a != null) {
                    long currentTimeMillis = System.currentTimeMillis();
                    uw0 uw0Var6 = botWebViewContainer$WebViewProxy.a;
                    if (currentTimeMillis - uw0Var6.Q > 10000) {
                        qw0Var2.c("window.navigator.__share__receive(\"security\")");
                        break;
                    } else {
                        uw0Var6.Q = 0L;
                        Context context2 = qw0Var2.getContext();
                        Activity X = ul.X(context2);
                        if (X == null && (launchActivity = LaunchActivity.H1) != null) {
                            X = launchActivity;
                        }
                        if (context2 == null || X == null || !(X instanceof LaunchActivity) || X.isFinishing() || !qw0Var2.isAttachedToWindow()) {
                            qw0Var2.c("window.navigator.__share__receive(\"security\")");
                            break;
                        } else {
                            LaunchActivity launchActivity2 = (LaunchActivity) X;
                            try {
                                JSONObject jSONObject = new JSONObject(str13);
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
                                    if4.g(e, true);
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
                                    launchActivity2.q1 = new og2(botWebViewContainer$WebViewProxy, (byte) 9);
                                    launchActivity2.startActivityForResult(Intent.createChooser(intent, fg6.M0(2131745132, null)), 521);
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
                                        File A = df4.A(4);
                                        StringBuilder sb3 = new StringBuilder();
                                        sb3.append(df4.r(str14 == null ? "file" : str14));
                                        sb3.append(b3 > 0 ? xg4.n(b3, " (", ")") : "");
                                        file = new File(A, sb3.toString());
                                        b3++;
                                    } else {
                                        try {
                                            FileOutputStream fileOutputStream = new FileOutputStream(file);
                                            fileOutputStream.write(bArr);
                                            fileOutputStream.close();
                                        } catch (Exception e5) {
                                            if4.g(e5, true);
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
                                            if4.g(e6, true);
                                        }
                                    }
                                }
                            } else {
                                intent2.setType("text/plain");
                            }
                            launchActivity2.q1 = new og2(botWebViewContainer$WebViewProxy, (byte) 9);
                            launchActivity2.startActivityForResult(Intent.createChooser(intent2, fg6.M0(2131745132, null)), 521);
                        }
                    }
                }
                break;
            case 11:
                a91 a91Var = (a91) obj5;
                g81 g81Var = (g81) obj;
                TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = (TLRPC.TL_documentAttributeAudio) obj4;
                g81Var.e.b = false;
                tL_documentAttributeAudio.title = (String) obj3;
                tL_documentAttributeAudio.performer = (String) obj2;
                tqc tqcVar = a91Var.n;
                for (int i5 = 0; i5 < tqcVar.getViewPages().length; i5++) {
                    ce9 a = a91Var.a(tqcVar.getViewPages()[i5]);
                    if (a != null && ((m81) a.getAdapter()).d == 3) {
                        m81 m81Var = (m81) a.getAdapter();
                        int i6 = 0;
                        while (true) {
                            if (i6 >= m81Var.e.size()) {
                                break;
                            } else if (((t81) m81Var.e.get(i6)).d == g81Var) {
                                m81Var.g(i6);
                            } else {
                                i6++;
                            }
                        }
                    }
                }
                break;
            case 12:
                ((CameraController) obj5).lambda$open$10((CameraSession) obj, (Runnable) obj2, (SurfaceTexture) obj4, (Runnable) obj3);
                break;
            case 13:
                cg1 cg1Var = (cg1) obj5;
                String str16 = (String) obj4;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj;
                TLObject tLObject6 = (TLObject) obj3;
                TL_account.checkUsername checkusername = (TL_account.checkUsername) obj2;
                cg1Var.e = 0;
                String str17 = cg1Var.f;
                if (str17 != null && str17.equals(str16)) {
                    if (tL_error6 != null || !(tLObject6 instanceof TLRPC.TL_boolTrue)) {
                        if (cg1Var.H != null) {
                            if (tL_error6 != null && "USERNAME_INVALID".equals(tL_error6.text) && checkusername.username.length() == 4) {
                                cg1Var.H.setText(fg6.M0(2131743251, null));
                                ag1 ag1Var = cg1Var.H;
                                int i7 = svb.p7;
                                ag1Var.setTag(Integer.valueOf(i7));
                                qwb.X(cg1Var.H, i7, null);
                            } else if (tL_error6 == null || !"USERNAME_PURCHASE_AVAILABLE".equals(tL_error6.text)) {
                                cg1Var.H.setText(fg6.M0(2131743255, null));
                                ag1 ag1Var2 = cg1Var.H;
                                int i8 = svb.p7;
                                ag1Var2.setTag(Integer.valueOf(i8));
                                qwb.X(cg1Var.H, i8, null);
                            } else {
                                int length = checkusername.username.length();
                                ag1 ag1Var3 = cg1Var.H;
                                if (length == 4) {
                                    ag1Var3.setText(fg6.M0(2131743250, null));
                                } else {
                                    ag1Var3.setText(fg6.M0(2131743254, null));
                                }
                                ag1 ag1Var4 = cg1Var.H;
                                int i9 = svb.F6;
                                ag1Var4.setTag(Integer.valueOf(i9));
                                qwb.X(cg1Var.H, i9, null);
                            }
                            bg1 bg1Var = cg1Var.G;
                            if (bg1Var != null) {
                                int i10 = bg1.f;
                                bg1Var.a();
                                break;
                            }
                        }
                    } else {
                        ag1 ag1Var5 = cg1Var.H;
                        if (ag1Var5 != null) {
                            ag1Var5.setText(fg6.a0("UsernameAvailable", null, 2131743264, str16));
                            ag1 ag1Var6 = cg1Var.H;
                            int i11 = svb.w6;
                            ag1Var6.setTag(Integer.valueOf(i11));
                            qwb.X(cg1Var.H, i11, null);
                            bg1 bg1Var2 = cg1Var.G;
                            if (bg1Var2 != null) {
                                int i12 = bg1.f;
                                bg1Var2.a();
                                break;
                            }
                        }
                    }
                }
                break;
            case 14:
                TLRPC.TL_messages_exportedChatInvite tL_messages_exportedChatInvite = (TLRPC.TL_messages_exportedChatInvite) obj4;
                boolean[] zArr2 = (boolean[]) obj3;
                wd wdVar3 = (wd) obj2;
                dh1 dh1Var = ((yg1) obj5).a.n;
                dh1Var.C0 = false;
                dh1Var.A0.put(((TLRPC.TL_chatInviteExported) obj).link, tL_messages_exportedChatInvite == null ? 0 : tL_messages_exportedChatInvite);
                if (!zArr2[0]) {
                    wdVar3.dismiss();
                    if (tL_messages_exportedChatInvite != null) {
                        dh1Var.e1(tL_messages_exportedChatInvite, dh1Var.B0);
                        break;
                    } else {
                        gu2.u(null, 2131748657, h41.b0(dh1Var), R.raw.linkbroken, 36);
                        break;
                    }
                }
                break;
            case 15:
                dj1 dj1Var = (dj1) obj5;
                boolean[] zArr3 = (boolean[]) obj4;
                int[] iArr = (int[]) obj3;
                int[] iArr2 = (int[]) obj2;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) obj;
                dj1Var.getClass();
                if (!zArr3[0] && (i = iArr[0]) < iArr2[0]) {
                    if (tL_error7 != null) {
                        zArr3[0] = true;
                        if ("BOOSTS_REQUIRED".equals(tL_error7.text)) {
                            dj1Var.getMessagesController().G0().b(dj1Var.a, dj1Var.c, new hi1(dj1Var, b2));
                            break;
                        } else {
                            dj1Var.Q.setLoading(false);
                            h41.b0(dj1Var).Q(R.raw.error, 36, fg6.a0(null, null, 2131743475, tL_error7.text)).j();
                            break;
                        }
                    } else {
                        int i13 = i + 1;
                        iArr[0] = i13;
                        if (i13 == iArr2[0]) {
                            dj1Var.finishFragment();
                            e eVar = dj1Var.m0;
                            if (eVar != null) {
                                if (eVar instanceof za2) {
                                    ((za2) eVar).t0();
                                }
                                gu2.u(null, dj1Var.d ? 2131749245 : 2131752427, h41.b0(dj1Var.m0), R.raw.contact_check, 36);
                                dj1Var.m0 = null;
                            }
                            dj1Var.Q.setLoading(false);
                            break;
                        }
                    }
                }
                break;
            case 16:
                nj1 nj1Var = (nj1) obj5;
                String str18 = (String) obj4;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) obj;
                TLObject tLObject7 = (TLObject) obj3;
                TLRPC.TL_channels_checkUsername tL_channels_checkUsername = (TLRPC.TL_channels_checkUsername) obj2;
                nj1Var.Y = 0;
                String str19 = nj1Var.Z;
                if (str19 != null && str19.equals(str18)) {
                    if (tL_error8 == null) {
                        if (tLObject7 instanceof TLRPC.TL_boolTrue) {
                            nj1Var.W.setText(fg6.a0("LinkAvailable", null, 2131748668, str18));
                            ag1 ag1Var7 = nj1Var.W;
                            int i14 = svb.w6;
                            ag1Var7.setTag(Integer.valueOf(i14));
                            qwb.X(nj1Var.W, i14, null);
                            nj1Var.b0 = true;
                            break;
                        }
                    } else if ("USERNAME_INVALID".equals(tL_error8.text) && tL_channels_checkUsername.username.length() == 4) {
                        nj1Var.W.setText(fg6.M0(2131743251, null));
                        qwb.X(nj1Var.W, svb.p7, null);
                        nj1Var.b0 = false;
                        break;
                    }
                    if (tL_error8 != null) {
                        if ("USERNAME_PURCHASE_AVAILABLE".equals(tL_error8.text)) {
                            int length2 = tL_channels_checkUsername.username.length();
                            ag1 ag1Var8 = nj1Var.W;
                            if (length2 == 4) {
                                ag1Var8.setText(fg6.M0(2131743250, null));
                            } else {
                                ag1Var8.setText(fg6.M0(2131743254, null));
                            }
                            qwb.X(nj1Var.W, svb.F6, null);
                        } else if ("CHANNELS_ADMIN_PUBLIC_TOO_MUCH".equals(tL_error8.text)) {
                            qwb.X(nj1Var.W, svb.p7, null);
                            nj1Var.l0 = false;
                            nj1Var.l0();
                        }
                        nj1Var.b0 = false;
                    }
                    qwb.X(nj1Var.W, svb.p7, null);
                    nj1Var.W.setText(fg6.M0(2131748656, null));
                    nj1Var.b0 = false;
                }
                break;
            case 17:
                ((gw1) obj5).f9((View) obj, (boolean[]) obj4, (o8) obj3, (View) obj2);
                break;
            case 18:
                gw1 gw1Var = (gw1) obj5;
                boolean[] zArr4 = (boolean[]) obj;
                boolean[] zArr5 = (boolean[]) obj4;
                ImageView imageView2 = (ImageView) obj3;
                ImageView imageView3 = (ImageView) obj2;
                if (!zArr4[0]) {
                    zArr4[0] = true;
                    long[] jArr = {-1};
                    jp1 jp1Var = new jp1(jArr, zArr5, imageView2, imageView3, (byte) 1);
                    TLRPC.TL_messages_rateTranscribedAudio tL_messages_rateTranscribedAudio = new TLRPC.TL_messages_rateTranscribedAudio();
                    tL_messages_rateTranscribedAudio.msg_id = gw1Var.v5.f1();
                    tL_messages_rateTranscribedAudio.peer = gw1Var.getMessagesController().m1(gw1Var.v5.k.peer_id);
                    tL_messages_rateTranscribedAudio.transcription_id = gw1Var.v5.k.voiceTranscriptionId;
                    tL_messages_rateTranscribedAudio.good = zArr5[0];
                    gw1Var.getConnectionsManager().sendRequest(tL_messages_rateTranscribedAudio, new io0((Object) gw1Var, (Object) jp1Var, (Object) jArr, (byte) 17));
                    ul.f3(jp1Var, 150L);
                    break;
                }
                break;
            case 19:
                qv1 qv1Var = (qv1) obj5;
                wd[] wdVarArr = (wd[]) obj4;
                k97 k97Var = (k97) obj3;
                o1 o1Var = (o1) obj2;
                gw1 gw1Var2 = qv1Var.a;
                if (((TLRPC.Message) obj).suggested_post.schedule_date == 0) {
                    wdVarArr[0].setOnDismissListener(null);
                    qy0 qy0Var = (qy0) xj.Q(gw1Var2.getParentActivity(), 0L, new l11((Object) qv1Var, (Object) k97Var, (byte) 18), gw1Var2.getResourceProvider(), 1).a;
                    qy0Var.show();
                    qy0Var.setOnDismissListener(o1Var);
                    break;
                } else {
                    gw1Var2.getMessagesController().t(k97Var.k.id, 0, ai3.n(k97Var.k.peer_id), null, false);
                    break;
                }
            case 20:
                c cVar2 = (c) obj5;
                FrameLayout frameLayout = (FrameLayout) obj;
                lz1 lz1Var = (lz1) obj4;
                ChatActivityEnterView chatActivityEnterView = cVar2.a;
                int i15 = ChatActivityEnterView.W7;
                ip3 C0 = chatActivityEnterView.C0();
                hz1 hz1Var = new hz1(cVar2, frameLayout, b2);
                og2 og2Var = new og2((ax9) obj3, (byte) 16);
                qk1 qk1Var = new qk1((kvc) obj2, frameLayout, (byte) 29);
                C0.n();
                Context context3 = C0.h;
                nvb nvbVar = C0.n;
                xz4 xz4Var = new xz4(context3, lz1Var, nvbVar, hz1Var);
                int[] iArr3 = new int[2];
                lz1Var.getLocationInWindow(iArr3);
                xz4Var.c0 = iArr3[1] > ul.q.y / 2;
                xz4Var.a0 = true;
                xz4Var.M = ul.M(220.0f);
                xz4Var.L = svb.r1(0.74f, svb.w0(svb.d6, nvbVar));
                xz4Var.n = ul.M(292.0f);
                int w0 = svb.w0(svb.G6, nvbVar);
                ArrayList N = C0.N();
                int size = N.size();
                while (i2 < size) {
                    Object obj6 = N.get(i2);
                    i2++;
                    fo3 fo3Var = (fo3) obj6;
                    xz4Var.a(new hp3(C0.h, fo3Var, w0, C0.f.a.R, false), 44, new aj3(og2Var, fo3Var, (byte) 18));
                }
                xz4Var.setFocusableInTouchMode(true);
                xz4Var.setOnKeyListener(new iz1(xz4Var, (byte) 3));
                xz4Var.R = qk1Var;
                frameLayout.addView(xz4Var, new FrameLayout.LayoutParams(-1, -1));
                xz4Var.requestFocus();
                xz4Var.g();
                break;
            case 21:
                c cVar3 = (c) obj5;
                tvc tvcVar = (tvc) obj;
                mvc mvcVar = (mvc) obj3;
                vvc vvcVar = (vvc) obj2;
                ChatActivityEnterView chatActivityEnterView2 = cVar3.a;
                tk8 a6 = chatActivityEnterView2.E3.a6(tvcVar, (mhd) obj4);
                if (a6 == null) {
                    ul.D2(tvcVar);
                    break;
                } else {
                    int I0 = chatActivityEnterView2.I0(svb.E8);
                    ArrayList N2 = chatActivityEnterView2.C0().N();
                    int size2 = N2.size();
                    int i16 = 0;
                    while (i16 < size2) {
                        Object obj7 = N2.get(i16);
                        i16++;
                        fo3 fo3Var2 = (fo3) obj7;
                        a6.f(new hp3(chatActivityEnterView2.getContext(), fo3Var2, I0, chatActivityEnterView2.R, false), 48, new kz1(mvcVar, fo3Var2, b3));
                    }
                    a6.J = new kz1(cVar3, tvcVar, b2);
                    chatActivityEnterView2.t1 = true;
                    ChatActivityEnterView.RecordCircle recordCircle = chatActivityEnterView2.C2;
                    if (recordCircle != null) {
                        recordCircle.invalidate();
                    }
                    Objects.requireNonNull(vvcVar);
                    a6.K = new og2(vvcVar, (byte) 17);
                    int[] iArr4 = new int[2];
                    chatActivityEnterView2.getLocationInWindow(iArr4);
                    a6.F = iArr4[1];
                    a6.H = ul.M(316.0f);
                    a6.m();
                    break;
                }
            case 22:
                ob2 ob2Var = (ob2) obj5;
                String str20 = (String) obj4;
                TLRPC.TL_error tL_error9 = (TLRPC.TL_error) obj;
                TLObject tLObject8 = (TLObject) obj3;
                TLRPC.TL_channels_checkUsername tL_channels_checkUsername2 = (TLRPC.TL_channels_checkUsername) obj2;
                ob2Var.i0 = 0;
                String str21 = ob2Var.j0;
                if (str21 != null && str21.equals(str20)) {
                    if (tL_error9 == null) {
                        if (tLObject8 instanceof TLRPC.TL_boolTrue) {
                            ob2Var.h.setText(fg6.a0("LinkAvailable", null, 2131748668, str20));
                            ob2Var.h.setTextColorByKey(svb.w6);
                            ob2Var.l0 = true;
                            break;
                        }
                    } else if ("USERNAME_INVALID".equals(tL_error9.text) && tL_channels_checkUsername2.username.length() == 4) {
                        ob2Var.h.setText(fg6.M0(2131743251, null));
                        qwb.X(ob2Var.h.getTextView(), svb.p7, null);
                        ob2Var.l0 = false;
                        break;
                    }
                    if (tL_error9 != null) {
                        if ("USERNAME_PURCHASE_AVAILABLE".equals(tL_error9.text)) {
                            int length3 = tL_channels_checkUsername2.username.length();
                            ib2 ib2Var = ob2Var.h;
                            if (length3 == 4) {
                                ib2Var.setText(fg6.M0(2131743250, null));
                            } else {
                                ib2Var.setText(fg6.M0(2131743254, null));
                            }
                            qwb.X(ob2Var.h.getTextView(), svb.F6, null);
                        } else if ("CHANNELS_ADMIN_PUBLIC_TOO_MUCH".equals(tL_error9.text)) {
                            ob2Var.d0 = false;
                            ob2Var.f0();
                        }
                        ob2Var.l0 = false;
                    }
                    ob2Var.h.setText(fg6.M0(2131748656, null));
                    ob2Var.h.setTextColorByKey(svb.p7);
                    ob2Var.l0 = false;
                }
                break;
            case 23:
                ((lf2) obj5).l0((TLRPC.TL_error) obj, (TLRPC.TL_inputCheckPasswordSRP) obj4, (TwoStepVerificationActivity) obj3, (TLRPC.TL_channels_editCreator) obj2);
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
                ((xl3) obj5).p4((TLObject) obj4, (TLRPC.UserFull) obj3, (TL_account.TL_birthday) obj2, (TLRPC.TL_error) obj);
                break;
            case 28:
                d();
                break;
            default:
                m05 m05Var = (m05) obj5;
                p11 p11Var = (p11) obj4;
                wd wdVar4 = (wd) obj3;
                TLRPC.Updates updates = (TLRPC.Updates) obj2;
                TLRPC.TL_error tL_error10 = (TLRPC.TL_error) obj;
                yya yyaVar = m05Var.z1;
                if (yyaVar != null) {
                    yyaVar.run();
                }
                p11Var.c(false);
                wdVar4.dismiss();
                m05Var.dismiss();
                e S = LaunchActivity.S();
                if (S != null) {
                    if (updates != null) {
                        z31 I = h41.b0(S).I(R.raw.forward, fg6.M0(2131749638, null), ul.U2(fg6.a0(null, null, 2131749639, m05Var.j1, ai3.s(m05Var.k1))));
                        I.u = true;
                        I.j();
                        break;
                    } else {
                        h41.b0(S).g0(tL_error10, false);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ cf7(byte b, Object obj, Object obj2, Object obj3, Object obj4, TLRPC.TL_error tL_error) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.c = tL_error;
    }

    public /* synthetic */ cf7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public /* synthetic */ cf7(CameraController cameraController, CameraSession cameraSession, Runnable runnable, SurfaceTexture surfaceTexture, Runnable runnable2) {
        this.a = (byte) 12;
        this.b = cameraController;
        this.c = cameraSession;
        this.f = runnable;
        this.d = surfaceTexture;
        this.e = runnable2;
    }

    public /* synthetic */ cf7(TLObject tLObject, qh7 qh7Var, ov0 ov0Var, qn0 qn0Var, TLRPC.TL_error tL_error) {
        this.a = (byte) 4;
        this.d = tLObject;
        this.b = qh7Var;
        this.e = ov0Var;
        this.f = qn0Var;
        this.c = tL_error;
    }

    public /* synthetic */ cf7(TLRPC.TL_error tL_error, mkc mkcVar, TLObject tLObject, qh7 qh7Var, mkc mkcVar2, byte b) {
        this.a = b;
        this.c = tL_error;
        this.d = mkcVar;
        this.e = tLObject;
        this.b = qh7Var;
        this.f = mkcVar2;
    }

    public /* synthetic */ cf7(e eVar, String str, TLRPC.TL_error tL_error, TLObject tLObject, TLObject tLObject2, byte b) {
        this.a = b;
        this.b = eVar;
        this.d = str;
        this.c = tL_error;
        this.e = tLObject;
        this.f = tLObject2;
    }
}
