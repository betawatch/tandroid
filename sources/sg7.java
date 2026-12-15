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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class sg7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ sg7(zw0 zw0Var, TLObject tLObject, String[] strArr, TLRPC.TL_error tL_error, de deVar) {
        this.a = (byte) 8;
        this.b = zw0Var;
        this.d = tLObject;
        this.e = strArr;
        this.c = tL_error;
        this.f = deVar;
    }

    private final void a() {
        hh2 hh2Var = (hh2) this.b;
        TL_account.Tl_chatThemes tl_chatThemes = (TL_account.Tl_chatThemes) this.c;
        ArrayList arrayList = (ArrayList) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        sg2 sg2Var = (sg2) this.f;
        gh2 gh2Var = hh2Var.f;
        gh2Var.e = tl_chatThemes.next_offset;
        gh2Var.a = tl_chatThemes.hash;
        gh2Var.b = System.currentTimeMillis();
        ArrayList arrayList3 = (ArrayList) gh2Var.d;
        if (arrayList3 == null) {
            gh2Var.d = new ArrayList(arrayList);
        } else {
            arrayList3.addAll(arrayList);
        }
        if (TextUtils.isEmpty(tl_chatThemes.next_offset)) {
            gh2Var.c = true;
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
            c24 c24Var = (c24) obj;
            HashMap hashMap = hh2Var.e;
            czb czbVar = c24Var.c;
            if (czbVar != null && (str = czbVar.b) == null) {
                str = czbVar.a;
            }
            hashMap.put(str, c24Var);
        }
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj2 = arrayList2.get(i);
            i++;
            TLRPC.TL_chatThemeUniqueGift tL_chatThemeUniqueGift = (TLRPC.TL_chatThemeUniqueGift) obj2;
            hh2Var.r(ri3.n(tL_chatThemeUniqueGift.gift.theme_peer), tL_chatThemeUniqueGift.gift.slug);
        }
        sg2Var.onComplete(null);
    }

    private final void b() {
        ii2 ii2Var = (ii2) this.b;
        ArrayList arrayList = (ArrayList) this.c;
        ro6 ro6Var = (ro6) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        ArrayList arrayList3 = (ArrayList) this.f;
        m4a m4aVar = ii2Var.h;
        ji2 ji2Var = ii2Var.E;
        if (ji2Var.o1) {
            ii2Var.s = false;
            ii2Var.d = arrayList;
            ii2Var.e = ro6Var;
            ii2Var.f = arrayList2;
            m4aVar.f(arrayList, null);
            if (!bf2.T(ji2Var.n)) {
                ArrayList arrayList4 = m4aVar.g;
                arrayList4.clear();
                arrayList4.addAll(arrayList3);
            }
            int i = ii2Var.r;
            ii2Var.f();
            if (ii2Var.r > i) {
                ji2Var.D0(i);
            }
            if (m4aVar.e() || ii2Var.r != 0) {
                return;
            }
            ji2Var.b.e(false, true);
        }
    }

    private final void c() {
        iz2 iz2Var = (iz2) this.b;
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
                    TLRPC.TL_messages_stickerSet n0 = my6.d0(iz2Var.r).n0(tL_inputStickerSetID, true);
                    if (n0 == null || n0.documents.size() < 120) {
                        arrayList.add(stickerSetCovered2);
                    }
                }
            }
            if (tL_messages_myStickers.sets.size() == tL_messages_getMyStickers.limit) {
                tL_messages_getMyStickers.offset_id = ((TLRPC.StickerSetCovered) o40.h(1, tL_messages_myStickers.sets)).set.id;
                ConnectionsManager.getInstance(iz2Var.r).sendRequest(tL_messages_getMyStickers, new oo0((Object) iz2Var, (Object) arrayList, (Object) tL_messages_getMyStickers, (byte) 20));
            }
        }
    }

    private final void d() {
        lb4 lb4Var = (lb4) this.b;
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
            kb4 kb4Var = (kb4) arrayList.get(i4);
            Integer num2 = tL_getFactCheck.msg_id.get(i4);
            num2.getClass();
            TLRPC.TL_factCheck tL_factCheck = (TLRPC.TL_factCheck) hashMap2.get(num2);
            qmc qmcVar = (qmc) hashMap.get(kb4Var);
            if (tL_factCheck != null && !tL_factCheck.need_check && qmcVar != null) {
                qmcVar.a(tL_factCheck);
                i3++;
                lb4Var.d.remove(kb4Var);
            }
        }
        if (i3 > 0) {
            ov7.f(lb4Var.a).k(ov7.E3, new Object[0]);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:257:0x06c3  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x06ca  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x06d8  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x06f8  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x0794  */
    /* JADX WARN: Type inference failed for: r14v4, types: [int] */
    /* JADX WARN: Type inference failed for: r1v7, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r2v10, types: [android.view.View, java.lang.Object, jo] */
    /* JADX WARN: Type inference failed for: r4v2, types: [org.telegram.ui.ActionBar.AlertDialog$Builder] */
    /* JADX WARN: Type inference failed for: r4v24, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r5v7, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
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
                dk.c0(((ij7) obj5).currentAccount, (TLRPC.TL_error) obj, (e) obj4, (TLRPC.TL_channels_updateUsername) obj3, new Object[0]);
                ((Runnable) obj2).run();
                break;
            case 1:
                ij7 ij7Var = (ij7) obj5;
                TLRPC.User user = (TLRPC.User) obj4;
                TLRPC.Chat chat = (TLRPC.Chat) obj3;
                ti7 ti7Var = (ti7) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                e Q = LaunchActivity.Q();
                if (Q != null && Q.getParentActivity() != null) {
                    za6 za6Var = new za6(11, ij7Var.currentAccount, null, Q.getParentActivity(), Q);
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(user);
                    za6Var.o1(chat, arrayList, null, null, null);
                    za6Var.show();
                }
                ti7Var.b(tL_error);
                break;
            case 2:
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj;
                y0 y0Var = (y0) obj4;
                TLObject tLObject = (TLObject) obj3;
                ij7 ij7Var2 = (ij7) obj5;
                rd rdVar = (rd) obj2;
                if (tL_error2 != null) {
                    y0Var.a(tL_error2);
                    break;
                } else if (tLObject instanceof TL_stories.TL_premium_myBoosts) {
                    TL_stories.TL_premium_myBoosts tL_premium_myBoosts = (TL_stories.TL_premium_myBoosts) tLObject;
                    ij7Var2.k4(tL_premium_myBoosts.users, false);
                    ij7Var2.d4(tL_premium_myBoosts.chats, false);
                    rdVar.a(tL_premium_myBoosts);
                    break;
                }
                break;
            case 3:
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj;
                qmc qmcVar = (qmc) obj4;
                TLObject tLObject2 = (TLObject) obj3;
                ij7 ij7Var3 = (ij7) obj5;
                qmc qmcVar2 = (qmc) obj2;
                if (tL_error3 != null) {
                    qmcVar.a(tL_error3);
                    break;
                } else if (tLObject2 instanceof TL_stories.TL_premium_myBoosts) {
                    TL_stories.TL_premium_myBoosts tL_premium_myBoosts2 = (TL_stories.TL_premium_myBoosts) tLObject2;
                    ij7Var3.k4(tL_premium_myBoosts2.users, false);
                    ij7Var3.d4(tL_premium_myBoosts2.chats, false);
                    qmcVar2.a(tL_premium_myBoosts2);
                    break;
                }
                break;
            case 4:
                TLObject tLObject3 = (TLObject) obj4;
                ij7 ij7Var4 = (ij7) obj5;
                tv0 tv0Var = (tv0) obj3;
                wn0 wn0Var = (wn0) obj2;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj;
                if (tLObject3 instanceof TLRPC.TL_payments_checkedGiftCode) {
                    TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode = (TLRPC.TL_payments_checkedGiftCode) tLObject3;
                    ij7Var4.d4(tL_payments_checkedGiftCode.chats, false);
                    ij7Var4.k4(tL_payments_checkedGiftCode.users, false);
                    tv0Var.a(tL_payments_checkedGiftCode);
                }
                wn0Var.a(tL_error4);
                break;
            case 5:
                zw0 zw0Var = (zw0) obj5;
                String str4 = (String) obj4;
                TLRPC.TL_inputInvoiceSlug tL_inputInvoiceSlug = (TLRPC.TL_inputInvoiceSlug) obj3;
                TLObject tLObject4 = (TLObject) obj2;
                if (((TLRPC.TL_error) obj) != null) {
                    zw0Var.D(str4, "failed", false);
                    break;
                } else {
                    zw0Var.c.n(tL_inputInvoiceSlug, str4, tLObject4);
                    break;
                }
            case 6:
                zw0 zw0Var2 = (zw0) obj5;
                ww0 ww0Var = (ww0) obj4;
                String str5 = (String) obj3;
                String str6 = (String) obj2;
                if (((TLObject) obj) instanceof TLRPC.TL_boolTrue) {
                    Context context = zw0Var2.getContext();
                    String r = klc.r(zw0Var2.V);
                    final tv0 tv0Var2 = new tv0((Object) zw0Var2, (Object) ww0Var, (Object) str5, (Object) str6, (byte) 1);
                    HashMap hashMap = vq0.g;
                    ?? alertDialog$Builder = new AlertDialog$Builder(context);
                    String M0 = fi6.M0(2131753082, null);
                    de deVar = alertDialog$Builder.a;
                    deVar.S = M0;
                    deVar.U = bm.V2(fi6.a0(null, null, 2131753083, r));
                    ?? linearLayout = new LinearLayout(context);
                    linearLayout.setPadding(bm.M(22.0f), 0, bm.M(22.0f), 0);
                    linearLayout.setOrientation(0);
                    ImageView imageView = new ImageView(context);
                    imageView.setScaleType(ImageView.ScaleType.CENTER);
                    int M = bm.M(44.0f);
                    int i3 = vxb.xi;
                    ShapeDrawable H = vxb.H(M, vxb.v0(null, i3, false));
                    tyb M2 = xyb.M(i3);
                    imageView.setBackground(H);
                    xyb.j(imageView, H, M2, null, null);
                    imageView.setImageResource(R.drawable.msg_round_file_s);
                    linearLayout.addView(imageView, x2f.t(44, 44, 19, 0, 0, 10, 0));
                    ?? linearLayout2 = new LinearLayout(context);
                    linearLayout2.setOrientation(1);
                    TextView textView = new TextView(context);
                    textView.setTextSize(1, 15.0f);
                    textView.setTypeface(bm.o());
                    textView.setText(str6);
                    xyb.X(textView, vxb.h5, null);
                    linearLayout2.addView(textView, x2f.k(0.0f, 0.0f, 0.0f, 3.0f, -1, -2));
                    ?? joVar = new jo(context, true, true, true);
                    joVar.setTextSize(bm.M(12.0f));
                    SpannableString spannableString = new SpannableString("l");
                    oh6 oh6Var = new oh6(bm.M(55.0f), joVar);
                    int i4 = vxb.pe;
                    oh6Var.a(vxb.p1(0.35f, vxb.v0(null, i4, false)), vxb.p1(0.075f, vxb.v0(null, i4, false)));
                    spannableString.setSpan(oh6Var, 0, 1, 33);
                    joVar.setText(spannableString);
                    c cVar = new c(joVar, (byte) 16);
                    HashMap hashMap2 = vq0.h;
                    if (hashMap2.containsKey(str5)) {
                        Pair pair = (Pair) hashMap2.get(str5);
                        cVar.a((String) pair.first, (Long) pair.second);
                    } else {
                        new pq0(str5, cVar).execute(str5);
                    }
                    xyb.U(joVar, i4, null);
                    linearLayout2.addView(joVar, x2f.o(-1, 15));
                    linearLayout.addView(linearLayout2, x2f.t(-1, -2, 23, 0, 0, 0, 2));
                    alertDialog$Builder.n(linearLayout);
                    final boolean[] zArr = new boolean[1];
                    alertDialog$Builder.g(fi6.M0(2131752564, null), new vd() { // from class: oq0
                        @Override // vd
                        public final void o(de deVar2, int i5) {
                            byte b4 = b3;
                            tv0 tv0Var3 = tv0Var2;
                            boolean[] zArr2 = zArr;
                            switch (b4) {
                                case 0:
                                    if (!zArr2[0]) {
                                        tv0Var3.a(Boolean.FALSE);
                                        zArr2[0] = true;
                                        break;
                                    }
                                    break;
                                default:
                                    if (!zArr2[0]) {
                                        tv0Var3.a(Boolean.TRUE);
                                        zArr2[0] = true;
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    alertDialog$Builder.j(fi6.M0(2131753084, null), new vd() { // from class: oq0
                        @Override // vd
                        public final void o(de deVar2, int i5) {
                            byte b4 = b2;
                            tv0 tv0Var3 = tv0Var2;
                            boolean[] zArr2 = zArr;
                            switch (b4) {
                                case 0:
                                    if (!zArr2[0]) {
                                        tv0Var3.a(Boolean.FALSE);
                                        zArr2[0] = true;
                                        break;
                                    }
                                    break;
                                default:
                                    if (!zArr2[0]) {
                                        tv0Var3.a(Boolean.TRUE);
                                        zArr2[0] = true;
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    deVar.setOnDismissListener(new bg(zArr, tv0Var2, (byte) 5));
                    deVar.show();
                    break;
                } else {
                    zw0Var2.u(ww0Var, "file_download_requested", zw0.x("cancelled", "status"));
                    break;
                }
            case 7:
                zw0 zw0Var3 = (zw0) obj5;
                ww0 ww0Var2 = (ww0) obj4;
                String str7 = (String) obj3;
                String str8 = (String) obj2;
                if (((WebView) obj) != zw0Var3.a || !zw0Var3.m(ww0Var2)) {
                    zw0Var3.e("onBotWebMessage ignored after document change");
                    break;
                } else {
                    zw0Var3.C(zw0Var3.s0, ww0Var2, str7, str8);
                    break;
                }
            case 8:
                zw0 zw0Var4 = (zw0) obj5;
                TLObject tLObject5 = (TLObject) obj4;
                String[] strArr = (String[]) obj3;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj;
                de deVar2 = (de) obj2;
                if (tLObject5 != null) {
                    strArr[0] = "allowed";
                    if (tLObject5 instanceof TLRPC.Updates) {
                        ij7.s1(zw0Var4.N).Z3((TLRPC.Updates) tLObject5, false);
                    }
                }
                if (tL_error5 != null) {
                    zw0Var4.Y(tL_error5.text);
                }
                deVar2.dismiss();
                break;
            case 9:
                String str9 = (String) obj;
                String str10 = (String) obj4;
                String str11 = (String) obj3;
                String str12 = (String) obj2;
                uw0 uw0Var = ((tw0) obj5).a;
                try {
                    DownloadManager.Request request = new DownloadManager.Request(Uri.parse(str9));
                    request.setMimeType(str10);
                    request.addRequestHeader("User-Agent", str11);
                    request.setDescription(fi6.M0(2131742385, null));
                    request.setTitle(str12);
                    request.setNotificationVisibility(1);
                    request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, str12);
                    DownloadManager downloadManager = (DownloadManager) uw0Var.getContext().getSystemService("download");
                    if (downloadManager != null) {
                        downloadManager.enqueue(request);
                    }
                    zw0 zw0Var5 = uw0Var.R;
                    if (zw0Var5 != null) {
                        new m41(zw0Var5, zw0Var5.e).Q(R.raw.ic_download, 36, bm.V2(fi6.a0(null, null, 2131742384, str12))).k(true);
                        break;
                    }
                } catch (Exception e) {
                    zf4.g(e, true);
                    return;
                }
                break;
            case 10:
                BotWebViewContainer$WebViewProxy botWebViewContainer$WebViewProxy = (BotWebViewContainer$WebViewProxy) obj5;
                String str13 = (String) obj;
                byte[] bArr = (byte[]) obj4;
                String str14 = (String) obj3;
                String str15 = (String) obj2;
                uw0 uw0Var2 = botWebViewContainer$WebViewProxy.b;
                if (botWebViewContainer$WebViewProxy.a != null) {
                    long currentTimeMillis = System.currentTimeMillis();
                    zw0 zw0Var6 = botWebViewContainer$WebViewProxy.a;
                    if (currentTimeMillis - zw0Var6.Q > 10000) {
                        uw0Var2.c("window.navigator.__share__receive(\"security\")");
                        break;
                    } else {
                        zw0Var6.Q = 0L;
                        Context context2 = uw0Var2.getContext();
                        Activity X = bm.X(context2);
                        if (X == null && (launchActivity = LaunchActivity.I1) != null) {
                            X = launchActivity;
                        }
                        if (context2 == null || X == null || !(X instanceof LaunchActivity) || X.isFinishing() || !uw0Var2.isAttachedToWindow()) {
                            uw0Var2.c("window.navigator.__share__receive(\"security\")");
                            break;
                        } else {
                            LaunchActivity launchActivity2 = (LaunchActivity) X;
                            try {
                                JSONObject jSONObject = new JSONObject(str13);
                                str = jSONObject.optString("url", null);
                                try {
                                    str2 = jSONObject.optString("text", null);
                                    try {
                                        str3 = jSONObject.optString("title", null);
                                    } catch (Exception e2) {
                                        e = e2;
                                        zf4.g(e, true);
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
                                        launchActivity2.q1 = new ah2(botWebViewContainer$WebViewProxy, (byte) 9);
                                        launchActivity2.startActivityForResult(Intent.createChooser(intent, fi6.M0(2131745093, null)), 521);
                                        return;
                                    }
                                } catch (Exception e3) {
                                    e = e3;
                                    str2 = null;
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
                                        File A = uf4.A(4);
                                        StringBuilder sb3 = new StringBuilder();
                                        sb3.append(uf4.r(str14 == null ? "file" : str14));
                                        sb3.append(b3 > 0 ? go4.n(b3, " (", ")") : "");
                                        file = new File(A, sb3.toString());
                                        b3++;
                                    } else {
                                        try {
                                            FileOutputStream fileOutputStream = new FileOutputStream(file);
                                            fileOutputStream.write(bArr);
                                            fileOutputStream.close();
                                        } catch (Exception e5) {
                                            zf4.g(e5, true);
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
                                            zf4.g(e6, true);
                                        }
                                    }
                                }
                            } else {
                                intent2.setType("text/plain");
                            }
                            launchActivity2.q1 = new ah2(botWebViewContainer$WebViewProxy, (byte) 9);
                            launchActivity2.startActivityForResult(Intent.createChooser(intent2, fi6.M0(2131745093, null)), 521);
                        }
                    }
                }
                break;
            case 11:
                j91 j91Var = (j91) obj5;
                o81 o81Var = (o81) obj;
                TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = (TLRPC.TL_documentAttributeAudio) obj4;
                o81Var.e.b = false;
                tL_documentAttributeAudio.title = (String) obj3;
                tL_documentAttributeAudio.performer = (String) obj2;
                vsc vscVar = j91Var.n;
                for (int i5 = 0; i5 < vscVar.getViewPages().length; i5++) {
                    ag9 a = j91Var.a(vscVar.getViewPages()[i5]);
                    if (a != null && ((u81) a.getAdapter()).d == 3) {
                        u81 u81Var = (u81) a.getAdapter();
                        int i6 = 0;
                        while (true) {
                            if (i6 >= u81Var.e.size()) {
                                break;
                            } else if (((c91) u81Var.e.get(i6)).d == o81Var) {
                                u81Var.g(i6);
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
                ig1 ig1Var = (ig1) obj5;
                String str16 = (String) obj4;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj;
                TLObject tLObject6 = (TLObject) obj3;
                TL_account.checkUsername checkusername = (TL_account.checkUsername) obj2;
                ig1Var.e = 0;
                String str17 = ig1Var.f;
                if (str17 != null && str17.equals(str16)) {
                    if (tL_error6 != null || !(tLObject6 instanceof TLRPC.TL_boolTrue)) {
                        if (ig1Var.H != null) {
                            if (tL_error6 != null && "USERNAME_INVALID".equals(tL_error6.text) && checkusername.username.length() == 4) {
                                ig1Var.H.setText(fi6.M0(2131743212, null));
                                gg1 gg1Var = ig1Var.H;
                                int i7 = vxb.j7;
                                gg1Var.setTag(Integer.valueOf(i7));
                                xyb.X(ig1Var.H, i7, null);
                            } else if (tL_error6 == null || !"USERNAME_PURCHASE_AVAILABLE".equals(tL_error6.text)) {
                                ig1Var.H.setText(fi6.M0(2131743216, null));
                                gg1 gg1Var2 = ig1Var.H;
                                int i8 = vxb.j7;
                                gg1Var2.setTag(Integer.valueOf(i8));
                                xyb.X(ig1Var.H, i8, null);
                            } else {
                                int length = checkusername.username.length();
                                gg1 gg1Var3 = ig1Var.H;
                                if (length == 4) {
                                    gg1Var3.setText(fi6.M0(2131743211, null));
                                } else {
                                    gg1Var3.setText(fi6.M0(2131743215, null));
                                }
                                gg1 gg1Var4 = ig1Var.H;
                                int i9 = vxb.z6;
                                gg1Var4.setTag(Integer.valueOf(i9));
                                xyb.X(ig1Var.H, i9, null);
                            }
                            hg1 hg1Var = ig1Var.G;
                            if (hg1Var != null) {
                                int i10 = hg1.f;
                                hg1Var.a();
                                break;
                            }
                        }
                    } else {
                        gg1 gg1Var5 = ig1Var.H;
                        if (gg1Var5 != null) {
                            gg1Var5.setText(fi6.a0("UsernameAvailable", null, 2131743225, str16));
                            gg1 gg1Var6 = ig1Var.H;
                            int i11 = vxb.q6;
                            gg1Var6.setTag(Integer.valueOf(i11));
                            xyb.X(ig1Var.H, i11, null);
                            hg1 hg1Var2 = ig1Var.G;
                            if (hg1Var2 != null) {
                                int i12 = hg1.f;
                                hg1Var2.a();
                                break;
                            }
                        }
                    }
                }
                break;
            case 14:
                TLRPC.TL_messages_exportedChatInvite tL_messages_exportedChatInvite = (TLRPC.TL_messages_exportedChatInvite) obj4;
                boolean[] zArr2 = (boolean[]) obj3;
                de deVar3 = (de) obj2;
                ih1 ih1Var = ((dh1) obj5).a.n;
                ih1Var.C0 = false;
                ih1Var.A0.put(((TLRPC.TL_chatInviteExported) obj).link, tL_messages_exportedChatInvite == null ? 0 : tL_messages_exportedChatInvite);
                if (!zArr2[0]) {
                    deVar3.dismiss();
                    if (tL_messages_exportedChatInvite != null) {
                        ih1Var.f1(tL_messages_exportedChatInvite, ih1Var.B0);
                        break;
                    } else {
                        zu2.u(null, 2131748631, m41.b0(ih1Var), R.raw.linkbroken, 36);
                        break;
                    }
                }
                break;
            case 15:
                ij1 ij1Var = (ij1) obj5;
                boolean[] zArr3 = (boolean[]) obj4;
                int[] iArr = (int[]) obj3;
                int[] iArr2 = (int[]) obj2;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) obj;
                ij1Var.getClass();
                if (!zArr3[0] && (i = iArr[0]) < iArr2[0]) {
                    if (tL_error7 != null) {
                        zArr3[0] = true;
                        if ("BOOSTS_REQUIRED".equals(tL_error7.text)) {
                            ij1Var.getMessagesController().G0().b(ij1Var.a, ij1Var.c, new mi1(ij1Var, b2));
                            break;
                        } else {
                            ij1Var.Q.setLoading(false);
                            m41.b0(ij1Var).Q(R.raw.error, 36, fi6.a0(null, null, 2131743436, tL_error7.text)).j();
                            break;
                        }
                    } else {
                        int i13 = i + 1;
                        iArr[0] = i13;
                        if (i13 == iArr2[0]) {
                            ij1Var.finishFragment();
                            e eVar = ij1Var.m0;
                            if (eVar != null) {
                                if (eVar instanceof fb2) {
                                    ((fb2) eVar).u0();
                                }
                                zu2.u(null, ij1Var.d ? 2131749219 : 2131752428, m41.b0(ij1Var.m0), R.raw.contact_check, 36);
                                ij1Var.m0 = null;
                            }
                            ij1Var.Q.setLoading(false);
                            break;
                        }
                    }
                }
                break;
            case 16:
                sj1 sj1Var = (sj1) obj5;
                String str18 = (String) obj4;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) obj;
                TLObject tLObject7 = (TLObject) obj3;
                TLRPC.TL_channels_checkUsername tL_channels_checkUsername = (TLRPC.TL_channels_checkUsername) obj2;
                sj1Var.X = 0;
                String str19 = sj1Var.Y;
                if (str19 != null && str19.equals(str18)) {
                    if (tL_error8 == null) {
                        if (tLObject7 instanceof TLRPC.TL_boolTrue) {
                            sj1Var.V.setText(fi6.a0("LinkAvailable", null, 2131748642, str18));
                            gg1 gg1Var7 = sj1Var.V;
                            int i14 = vxb.q6;
                            gg1Var7.setTag(Integer.valueOf(i14));
                            xyb.X(sj1Var.V, i14, null);
                            sj1Var.a0 = true;
                            break;
                        }
                    } else if ("USERNAME_INVALID".equals(tL_error8.text) && tL_channels_checkUsername.username.length() == 4) {
                        sj1Var.V.setText(fi6.M0(2131743212, null));
                        xyb.X(sj1Var.V, vxb.j7, null);
                        sj1Var.a0 = false;
                        break;
                    }
                    if (tL_error8 != null) {
                        if ("USERNAME_PURCHASE_AVAILABLE".equals(tL_error8.text)) {
                            int length2 = tL_channels_checkUsername.username.length();
                            gg1 gg1Var8 = sj1Var.V;
                            if (length2 == 4) {
                                gg1Var8.setText(fi6.M0(2131743211, null));
                            } else {
                                gg1Var8.setText(fi6.M0(2131743215, null));
                            }
                            xyb.X(sj1Var.V, vxb.z6, null);
                        } else if ("CHANNELS_ADMIN_PUBLIC_TOO_MUCH".equals(tL_error8.text)) {
                            xyb.X(sj1Var.V, vxb.j7, null);
                            sj1Var.k0 = false;
                            sj1Var.l0();
                        }
                        sj1Var.a0 = false;
                    }
                    xyb.X(sj1Var.V, vxb.j7, null);
                    sj1Var.V.setText(fi6.M0(2131748630, null));
                    sj1Var.a0 = false;
                }
                break;
            case 17:
                ((gw1) obj5).c9((View) obj, (boolean[]) obj4, (o8) obj3, (View) obj2);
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
                    kp1 kp1Var = new kp1(jArr, zArr5, imageView2, imageView3, (byte) 1);
                    TLRPC.TL_messages_rateTranscribedAudio tL_messages_rateTranscribedAudio = new TLRPC.TL_messages_rateTranscribedAudio();
                    tL_messages_rateTranscribedAudio.msg_id = gw1Var.v5.f1();
                    tL_messages_rateTranscribedAudio.peer = gw1Var.getMessagesController().m1(gw1Var.v5.k.peer_id);
                    tL_messages_rateTranscribedAudio.transcription_id = gw1Var.v5.k.voiceTranscriptionId;
                    tL_messages_rateTranscribedAudio.good = zArr5[0];
                    gw1Var.getConnectionsManager().sendRequest(tL_messages_rateTranscribedAudio, new oo0((Object) gw1Var, (Object) kp1Var, (Object) jArr, (byte) 17));
                    bm.g3(kp1Var, 150L);
                    break;
                }
                break;
            case 19:
                qv1 qv1Var = (qv1) obj5;
                de[] deVarArr = (de[]) obj4;
                xa7 xa7Var = (xa7) obj3;
                o1 o1Var = (o1) obj2;
                gw1 gw1Var2 = qv1Var.a;
                if (((TLRPC.Message) obj).suggested_post.schedule_date == 0) {
                    deVarArr[0].setOnDismissListener(null);
                    vy0 vy0Var = (vy0) dk.Q(gw1Var2.getParentActivity(), 0L, new q11((Object) qv1Var, (Object) xa7Var, (byte) 18), gw1Var2.getResourceProvider(), 1).a;
                    vy0Var.show();
                    vy0Var.setOnDismissListener(o1Var);
                    break;
                } else {
                    gw1Var2.getMessagesController().t(xa7Var.k.id, 0, ri3.n(xa7Var.k.peer_id), null, false);
                    break;
                }
            case 20:
                c cVar2 = (c) obj5;
                FrameLayout frameLayout = (FrameLayout) obj;
                lz1 lz1Var = (lz1) obj4;
                ChatActivityEnterView chatActivityEnterView = cVar2.a;
                int i15 = ChatActivityEnterView.U7;
                xp3 C0 = chatActivityEnterView.C0();
                hz1 hz1Var = new hz1(cVar2, frameLayout, b2);
                ah2 ah2Var = new ah2((kq9) obj3, (byte) 16);
                hk1 hk1Var = new hk1((nxc) obj2, frameLayout, (byte) 28);
                C0.n();
                Context context3 = C0.h;
                rxb rxbVar = C0.n;
                m15 m15Var = new m15(context3, lz1Var, rxbVar, hz1Var);
                int[] iArr3 = new int[2];
                lz1Var.getLocationInWindow(iArr3);
                m15Var.c0 = iArr3[1] > bm.q.y / 2;
                m15Var.a0 = true;
                m15Var.M = bm.M(220.0f);
                m15Var.L = vxb.p1(0.74f, vxb.u0(vxb.X5, rxbVar));
                m15Var.n = bm.M(292.0f);
                int u0 = vxb.u0(vxb.A6, rxbVar);
                ArrayList N = C0.N();
                int size = N.size();
                while (i2 < size) {
                    Object obj6 = N.get(i2);
                    i2++;
                    uo3 uo3Var = (uo3) obj6;
                    m15Var.a(new wp3(C0.h, uo3Var, u0, C0.f.a.R, false), 44, new uj3(ah2Var, uo3Var, (byte) 17));
                }
                m15Var.setFocusableInTouchMode(true);
                m15Var.setOnKeyListener(new iz1(m15Var, (byte) 3));
                m15Var.R = hk1Var;
                frameLayout.addView(m15Var, new FrameLayout.LayoutParams(-1, -1));
                m15Var.requestFocus();
                m15Var.g();
                break;
            case 21:
                c cVar3 = (c) obj5;
                xxc xxcVar = (xxc) obj;
                pxc pxcVar = (pxc) obj3;
                zxc zxcVar = (zxc) obj2;
                ChatActivityEnterView chatActivityEnterView2 = cVar3.a;
                qm8 Z5 = chatActivityEnterView2.E3.Z5(xxcVar, (vv9) obj4);
                if (Z5 == null) {
                    bm.E2(xxcVar);
                    break;
                } else {
                    int I0 = chatActivityEnterView2.I0(vxb.y8);
                    ArrayList N2 = chatActivityEnterView2.C0().N();
                    int size2 = N2.size();
                    int i16 = 0;
                    while (i16 < size2) {
                        Object obj7 = N2.get(i16);
                        i16++;
                        uo3 uo3Var2 = (uo3) obj7;
                        Z5.d(new wp3(chatActivityEnterView2.getContext(), uo3Var2, I0, chatActivityEnterView2.R, false), 48, new hk1(pxcVar, uo3Var2, (byte) 29));
                    }
                    Z5.J = new kz1(cVar3, xxcVar, b3);
                    chatActivityEnterView2.t1 = true;
                    ChatActivityEnterView.RecordCircle recordCircle = chatActivityEnterView2.C2;
                    if (recordCircle != null) {
                        recordCircle.invalidate();
                    }
                    Objects.requireNonNull(zxcVar);
                    Z5.K = new ah2(zxcVar, (byte) 17);
                    int[] iArr4 = new int[2];
                    chatActivityEnterView2.getLocationInWindow(iArr4);
                    Z5.F = iArr4[1];
                    Z5.H = bm.M(316.0f);
                    Z5.m();
                    break;
                }
            case 22:
                ub2 ub2Var = (ub2) obj5;
                String str20 = (String) obj4;
                TLRPC.TL_error tL_error9 = (TLRPC.TL_error) obj;
                TLObject tLObject8 = (TLObject) obj3;
                TLRPC.TL_channels_checkUsername tL_channels_checkUsername2 = (TLRPC.TL_channels_checkUsername) obj2;
                ub2Var.i0 = 0;
                String str21 = ub2Var.j0;
                if (str21 != null && str21.equals(str20)) {
                    if (tL_error9 == null) {
                        if (tLObject8 instanceof TLRPC.TL_boolTrue) {
                            ub2Var.h.setText(fi6.a0("LinkAvailable", null, 2131748642, str20));
                            ub2Var.h.setTextColorByKey(vxb.q6);
                            ub2Var.l0 = true;
                            break;
                        }
                    } else if ("USERNAME_INVALID".equals(tL_error9.text) && tL_channels_checkUsername2.username.length() == 4) {
                        ub2Var.h.setText(fi6.M0(2131743212, null));
                        xyb.X(ub2Var.h.getTextView(), vxb.j7, null);
                        ub2Var.l0 = false;
                        break;
                    }
                    if (tL_error9 != null) {
                        if ("USERNAME_PURCHASE_AVAILABLE".equals(tL_error9.text)) {
                            int length3 = tL_channels_checkUsername2.username.length();
                            ob2 ob2Var = ub2Var.h;
                            if (length3 == 4) {
                                ob2Var.setText(fi6.M0(2131743211, null));
                            } else {
                                ob2Var.setText(fi6.M0(2131743215, null));
                            }
                            xyb.X(ub2Var.h.getTextView(), vxb.z6, null);
                        } else if ("CHANNELS_ADMIN_PUBLIC_TOO_MUCH".equals(tL_error9.text)) {
                            ub2Var.d0 = false;
                            ub2Var.g0();
                        }
                        ub2Var.l0 = false;
                    }
                    ub2Var.h.setText(fi6.M0(2131748630, null));
                    ub2Var.h.setTextColorByKey(vxb.j7);
                    ub2Var.l0 = false;
                }
                break;
            case 23:
                ((xf2) obj5).m0((TLRPC.TL_error) obj, (TLRPC.TL_inputCheckPasswordSRP) obj4, (TwoStepVerificationActivity) obj3, (TLRPC.TL_channels_editCreator) obj2);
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
                ((nm3) obj5).q4((TLObject) obj4, (TLRPC.UserFull) obj3, (TL_account.TL_birthday) obj2, (TLRPC.TL_error) obj);
                break;
            case 28:
                d();
                break;
            default:
                e25 e25Var = (e25) obj5;
                u11 u11Var = (u11) obj4;
                de deVar4 = (de) obj3;
                TLRPC.Updates updates = (TLRPC.Updates) obj2;
                TLRPC.TL_error tL_error10 = (TLRPC.TL_error) obj;
                x0b x0bVar = e25Var.z1;
                if (x0bVar != null) {
                    x0bVar.run();
                }
                u11Var.c(false);
                deVar4.dismiss();
                e25Var.dismiss();
                e S = LaunchActivity.S();
                if (S != null) {
                    if (updates != null) {
                        e41 I = m41.b0(S).I(R.raw.forward, fi6.M0(2131749615, null), bm.V2(fi6.a0(null, null, 2131749616, e25Var.j1, ri3.s(e25Var.k1))));
                        I.u = true;
                        I.j();
                        break;
                    } else {
                        m41.b0(S).g0(tL_error10, false);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ sg7(byte b, Object obj, Object obj2, Object obj3, Object obj4, TLRPC.TL_error tL_error) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.c = tL_error;
    }

    public /* synthetic */ sg7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public /* synthetic */ sg7(CameraController cameraController, CameraSession cameraSession, Runnable runnable, SurfaceTexture surfaceTexture, Runnable runnable2) {
        this.a = (byte) 12;
        this.b = cameraController;
        this.c = cameraSession;
        this.f = runnable;
        this.d = surfaceTexture;
        this.e = runnable2;
    }

    public /* synthetic */ sg7(TLObject tLObject, ij7 ij7Var, tv0 tv0Var, wn0 wn0Var, TLRPC.TL_error tL_error) {
        this.a = (byte) 4;
        this.d = tLObject;
        this.b = ij7Var;
        this.e = tv0Var;
        this.f = wn0Var;
        this.c = tL_error;
    }

    public /* synthetic */ sg7(TLRPC.TL_error tL_error, qmc qmcVar, TLObject tLObject, ij7 ij7Var, qmc qmcVar2, byte b) {
        this.a = b;
        this.c = tL_error;
        this.d = qmcVar;
        this.e = tLObject;
        this.b = ij7Var;
        this.f = qmcVar2;
    }

    public /* synthetic */ sg7(e eVar, String str, TLRPC.TL_error tL_error, TLObject tLObject, TLObject tLObject2, byte b) {
        this.a = b;
        this.b = eVar;
        this.d = str;
        this.c = tL_error;
        this.e = tLObject;
        this.f = tLObject2;
    }
}
