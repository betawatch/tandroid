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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pe7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ pe7(pw0 pw0Var, TLObject tLObject, String[] strArr, TLRPC.TL_error tL_error, qd qdVar) {
        this.a = (byte) 8;
        this.b = pw0Var;
        this.d = tLObject;
        this.e = strArr;
        this.c = tL_error;
        this.f = qdVar;
    }

    private final void a() {
        rg2 rg2Var = (rg2) this.b;
        TL_account.Tl_chatThemes tl_chatThemes = (TL_account.Tl_chatThemes) this.c;
        ArrayList arrayList = (ArrayList) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        cg2 cg2Var = (cg2) this.f;
        qg2 qg2Var = rg2Var.f;
        qg2Var.e = tl_chatThemes.next_offset;
        qg2Var.a = tl_chatThemes.hash;
        qg2Var.b = System.currentTimeMillis();
        ArrayList arrayList3 = (ArrayList) qg2Var.d;
        if (arrayList3 == null) {
            qg2Var.d = new ArrayList(arrayList);
        } else {
            arrayList3.addAll(arrayList);
        }
        if (TextUtils.isEmpty(tl_chatThemes.next_offset)) {
            qg2Var.c = true;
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
            i14 i14Var = (i14) obj;
            HashMap hashMap = rg2Var.e;
            zub zubVar = i14Var.c;
            if (zubVar != null && (str = zubVar.b) == null) {
                str = zubVar.a;
            }
            hashMap.put(str, i14Var);
        }
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj2 = arrayList2.get(i);
            i++;
            TLRPC.TL_chatThemeUniqueGift tL_chatThemeUniqueGift = (TLRPC.TL_chatThemeUniqueGift) obj2;
            rg2Var.r(vh3.n(tL_chatThemeUniqueGift.gift.theme_peer), tL_chatThemeUniqueGift.gift.slug);
        }
        cg2Var.onComplete(null);
    }

    private final void b() {
        rh2 rh2Var = (rh2) this.b;
        ArrayList arrayList = (ArrayList) this.c;
        bm6 bm6Var = (bm6) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        ArrayList arrayList3 = (ArrayList) this.f;
        c1a c1aVar = rh2Var.h;
        sh2 sh2Var = rh2Var.E;
        if (sh2Var.o1) {
            rh2Var.s = false;
            rh2Var.d = arrayList;
            rh2Var.e = bm6Var;
            rh2Var.f = arrayList2;
            c1aVar.f(arrayList, null);
            if (!oe2.T(sh2Var.n)) {
                ArrayList arrayList4 = c1aVar.g;
                arrayList4.clear();
                arrayList4.addAll(arrayList3);
            }
            int i = rh2Var.r;
            rh2Var.f();
            if (rh2Var.r > i) {
                sh2Var.C0(i);
            }
            if (c1aVar.e() || rh2Var.r != 0) {
                return;
            }
            sh2Var.b.e(false, true);
        }
    }

    private final void c() {
        py2 py2Var = (py2) this.b;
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
                    TLRPC.TL_messages_stickerSet n0 = iw6.d0(py2Var.r).n0(tL_inputStickerSetID, true);
                    if (n0 == null || n0.documents.size() < 120) {
                        arrayList.add(stickerSetCovered2);
                    }
                }
            }
            if (tL_messages_myStickers.sets.size() == tL_messages_getMyStickers.limit) {
                tL_messages_getMyStickers.offset_id = ((TLRPC.StickerSetCovered) a10.g(1, tL_messages_myStickers.sets)).set.id;
                ConnectionsManager.getInstance(py2Var.r).sendRequest(tL_messages_getMyStickers, new do0((Object) py2Var, (Object) arrayList, (Object) tL_messages_getMyStickers, (byte) 20));
            }
        }
    }

    private final void d() {
        ra4 ra4Var = (ra4) this.b;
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
    /* JADX WARN: Removed duplicated region for block: B:257:0x06bf  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x06c6  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x06d4  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x06f4  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x0790  */
    /* JADX WARN: Type inference failed for: r14v4, types: [int] */
    /* JADX WARN: Type inference failed for: r2v10, types: [org.telegram.ui.ActionBar.AlertDialog$Builder] */
    /* JADX WARN: Type inference failed for: r3v13, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r4v26, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r5v5, types: [android.view.View, java.lang.Object, vn] */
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
                rj.c0(((ah7) obj5).currentAccount, (TLRPC.TL_error) obj, (e) obj4, (TLRPC.TL_channels_updateUsername) obj3, new Object[0]);
                ((Runnable) obj2).run();
                break;
            case 1:
                ah7 ah7Var = (ah7) obj5;
                TLRPC.User user = (TLRPC.User) obj4;
                TLRPC.Chat chat = (TLRPC.Chat) obj3;
                mg7 mg7Var = (mg7) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                e Q = LaunchActivity.Q();
                if (Q != null && Q.getParentActivity() != null) {
                    k86 k86Var = new k86(11, ah7Var.currentAccount, null, Q.getParentActivity(), Q);
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(user);
                    k86Var.o1(chat, arrayList, null, null, null);
                    k86Var.show();
                }
                mg7Var.b(tL_error);
                break;
            case 2:
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj;
                y0 y0Var = (y0) obj4;
                TLObject tLObject = (TLObject) obj3;
                ah7 ah7Var2 = (ah7) obj5;
                tt ttVar = (tt) obj2;
                if (tL_error2 != null) {
                    y0Var.a(tL_error2);
                    break;
                } else if (tLObject instanceof TL_stories.TL_premium_myBoosts) {
                    TL_stories.TL_premium_myBoosts tL_premium_myBoosts = (TL_stories.TL_premium_myBoosts) tLObject;
                    ah7Var2.k4(tL_premium_myBoosts.users, false);
                    ah7Var2.d4(tL_premium_myBoosts.chats, false);
                    ttVar.a(tL_premium_myBoosts);
                    break;
                }
                break;
            case 3:
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj;
                qic qicVar = (qic) obj4;
                TLObject tLObject2 = (TLObject) obj3;
                ah7 ah7Var3 = (ah7) obj5;
                qic qicVar2 = (qic) obj2;
                if (tL_error3 != null) {
                    qicVar.a(tL_error3);
                    break;
                } else if (tLObject2 instanceof TL_stories.TL_premium_myBoosts) {
                    TL_stories.TL_premium_myBoosts tL_premium_myBoosts2 = (TL_stories.TL_premium_myBoosts) tLObject2;
                    ah7Var3.k4(tL_premium_myBoosts2.users, false);
                    ah7Var3.d4(tL_premium_myBoosts2.chats, false);
                    qicVar2.a(tL_premium_myBoosts2);
                    break;
                }
                break;
            case 4:
                TLObject tLObject3 = (TLObject) obj4;
                ah7 ah7Var4 = (ah7) obj5;
                jv0 jv0Var = (jv0) obj3;
                ln0 ln0Var = (ln0) obj2;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj;
                if (tLObject3 instanceof TLRPC.TL_payments_checkedGiftCode) {
                    TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode = (TLRPC.TL_payments_checkedGiftCode) tLObject3;
                    ah7Var4.d4(tL_payments_checkedGiftCode.chats, false);
                    ah7Var4.k4(tL_payments_checkedGiftCode.users, false);
                    jv0Var.a(tL_payments_checkedGiftCode);
                }
                ln0Var.a(tL_error4);
                break;
            case 5:
                pw0 pw0Var = (pw0) obj5;
                String str4 = (String) obj4;
                TLRPC.TL_inputInvoiceSlug tL_inputInvoiceSlug = (TLRPC.TL_inputInvoiceSlug) obj3;
                TLObject tLObject4 = (TLObject) obj2;
                if (((TLRPC.TL_error) obj) != null) {
                    pw0Var.D(str4, "failed", false);
                    break;
                } else {
                    pw0Var.c.n(tL_inputInvoiceSlug, str4, tLObject4);
                    break;
                }
            case 6:
                pw0 pw0Var2 = (pw0) obj5;
                nw0 nw0Var = (nw0) obj4;
                String str5 = (String) obj3;
                String str6 = (String) obj2;
                if (((TLObject) obj) instanceof TLRPC.TL_boolTrue) {
                    Context context = pw0Var2.getContext();
                    String r = mhc.r(pw0Var2.V);
                    final jv0 jv0Var2 = new jv0((Object) pw0Var2, (Object) nw0Var, (Object) str5, (Object) str6, (byte) 1);
                    HashMap hashMap = kq0.g;
                    ?? alertDialog$Builder = new AlertDialog$Builder(context);
                    String M0 = qf6.M0(2131753080, null);
                    qd qdVar = alertDialog$Builder.a;
                    qdVar.S = M0;
                    qdVar.U = pl.U2(qf6.a0(null, null, 2131753081, r));
                    ?? linearLayout = new LinearLayout(context);
                    linearLayout.setPadding(pl.M(22.0f), 0, pl.M(22.0f), 0);
                    linearLayout.setOrientation(0);
                    ImageView imageView = new ImageView(context);
                    imageView.setScaleType(ImageView.ScaleType.CENTER);
                    int M = pl.M(44.0f);
                    int i3 = wtb.Fi;
                    ShapeDrawable K = wtb.K(M, wtb.w0(null, i3, false));
                    qub M2 = uub.M(i3);
                    imageView.setBackground(K);
                    uub.j(imageView, K, M2, null, null);
                    imageView.setImageResource(R.drawable.msg_round_file_s);
                    linearLayout.addView(imageView, sye.t(44, 44, 19, 0, 0, 10, 0));
                    ?? linearLayout2 = new LinearLayout(context);
                    linearLayout2.setOrientation(1);
                    TextView textView = new TextView(context);
                    textView.setTextSize(1, 15.0f);
                    textView.setTypeface(pl.o());
                    textView.setText(str6);
                    uub.X(textView, wtb.n5, null);
                    linearLayout2.addView(textView, sye.k(0.0f, 0.0f, 0.0f, 3.0f, -1, -2));
                    ?? vnVar = new vn(context, true, true, true);
                    vnVar.setTextSize(pl.M(12.0f));
                    SpannableString spannableString = new SpannableString("l");
                    ze6 ze6Var = new ze6(pl.M(55.0f), vnVar);
                    int i4 = wtb.ve;
                    ze6Var.a(wtb.p1(0.35f, wtb.w0(null, i4, false)), wtb.p1(0.075f, wtb.w0(null, i4, false)));
                    spannableString.setSpan(ze6Var, 0, 1, 33);
                    vnVar.setText(spannableString);
                    c cVar = new c(vnVar, (byte) 16);
                    HashMap hashMap2 = kq0.h;
                    if (hashMap2.containsKey(str5)) {
                        Pair pair = (Pair) hashMap2.get(str5);
                        cVar.a((String) pair.first, (Long) pair.second);
                    } else {
                        new eq0(str5, cVar).execute(str5);
                    }
                    uub.U(vnVar, i4, null);
                    linearLayout2.addView(vnVar, sye.o(-1, 15));
                    linearLayout.addView(linearLayout2, sye.t(-1, -2, 23, 0, 0, 0, 2));
                    alertDialog$Builder.n(linearLayout);
                    final boolean[] zArr = new boolean[1];
                    alertDialog$Builder.g(qf6.M0(2131752562, null), new nd() { // from class: dq0
                        @Override // nd
                        public final void n(qd qdVar2, int i5) {
                            byte b4 = b3;
                            jv0 jv0Var3 = jv0Var2;
                            boolean[] zArr2 = zArr;
                            switch (b4) {
                                case 0:
                                    if (!zArr2[0]) {
                                        jv0Var3.a(Boolean.FALSE);
                                        zArr2[0] = true;
                                        break;
                                    }
                                    break;
                                default:
                                    if (!zArr2[0]) {
                                        jv0Var3.a(Boolean.TRUE);
                                        zArr2[0] = true;
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    alertDialog$Builder.j(qf6.M0(2131753082, null), new nd() { // from class: dq0
                        @Override // nd
                        public final void n(qd qdVar2, int i5) {
                            byte b4 = b2;
                            jv0 jv0Var3 = jv0Var2;
                            boolean[] zArr2 = zArr;
                            switch (b4) {
                                case 0:
                                    if (!zArr2[0]) {
                                        jv0Var3.a(Boolean.FALSE);
                                        zArr2[0] = true;
                                        break;
                                    }
                                    break;
                                default:
                                    if (!zArr2[0]) {
                                        jv0Var3.a(Boolean.TRUE);
                                        zArr2[0] = true;
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    qdVar.setOnDismissListener(new pf(zArr, jv0Var2, (byte) 5));
                    qdVar.show();
                    break;
                } else {
                    pw0Var2.u(nw0Var, "file_download_requested", pw0.x("cancelled", "status"));
                    break;
                }
            case 7:
                pw0 pw0Var3 = (pw0) obj5;
                nw0 nw0Var2 = (nw0) obj4;
                String str7 = (String) obj3;
                String str8 = (String) obj2;
                if (((WebView) obj) != pw0Var3.a || !pw0Var3.m(nw0Var2)) {
                    pw0Var3.e("onBotWebMessage ignored after document change");
                    break;
                } else {
                    pw0Var3.C(pw0Var3.s0, nw0Var2, str7, str8);
                    break;
                }
                break;
            case 8:
                pw0 pw0Var4 = (pw0) obj5;
                TLObject tLObject5 = (TLObject) obj4;
                String[] strArr = (String[]) obj3;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj;
                qd qdVar2 = (qd) obj2;
                if (tLObject5 != null) {
                    strArr[0] = "allowed";
                    if (tLObject5 instanceof TLRPC.Updates) {
                        ah7.s1(pw0Var4.N).Z3((TLRPC.Updates) tLObject5, false);
                    }
                }
                if (tL_error5 != null) {
                    pw0Var4.Y(tL_error5.text);
                }
                qdVar2.dismiss();
                break;
            case 9:
                String str9 = (String) obj;
                String str10 = (String) obj4;
                String str11 = (String) obj3;
                String str12 = (String) obj2;
                lw0 lw0Var = ((kw0) obj5).a;
                try {
                    DownloadManager.Request request = new DownloadManager.Request(Uri.parse(str9));
                    request.setMimeType(str10);
                    request.addRequestHeader("User-Agent", str11);
                    request.setDescription(qf6.M0(2131742469, null));
                    request.setTitle(str12);
                    request.setNotificationVisibility(1);
                    request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, str12);
                    DownloadManager downloadManager = (DownloadManager) lw0Var.getContext().getSystemService("download");
                    if (downloadManager != null) {
                        downloadManager.enqueue(request);
                    }
                    pw0 pw0Var5 = lw0Var.R;
                    if (pw0Var5 != null) {
                        new c41(pw0Var5, pw0Var5.e).Q(R.raw.ic_download, 36, pl.U2(qf6.a0(null, null, 2131742468, str12))).k(true);
                        break;
                    }
                } catch (Exception e) {
                    ve4.g(e, true);
                    return;
                }
                break;
            case 10:
                BotWebViewContainer$WebViewProxy botWebViewContainer$WebViewProxy = (BotWebViewContainer$WebViewProxy) obj5;
                String str13 = (String) obj;
                byte[] bArr = (byte[]) obj4;
                String str14 = (String) obj3;
                String str15 = (String) obj2;
                lw0 lw0Var2 = botWebViewContainer$WebViewProxy.b;
                if (botWebViewContainer$WebViewProxy.a != null) {
                    long currentTimeMillis = System.currentTimeMillis();
                    pw0 pw0Var6 = botWebViewContainer$WebViewProxy.a;
                    if (currentTimeMillis - pw0Var6.Q > 10000) {
                        lw0Var2.c("window.navigator.__share__receive(\"security\")");
                        break;
                    } else {
                        pw0Var6.Q = 0L;
                        Context context2 = lw0Var2.getContext();
                        Activity X = pl.X(context2);
                        if (X == null && (launchActivity = LaunchActivity.H1) != null) {
                            X = launchActivity;
                        }
                        if (context2 == null || X == null || !(X instanceof LaunchActivity) || X.isFinishing() || !lw0Var2.isAttachedToWindow()) {
                            lw0Var2.c("window.navigator.__share__receive(\"security\")");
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
                                    launchActivity2.q1 = new kg2(botWebViewContainer$WebViewProxy, (byte) 9);
                                    launchActivity2.startActivityForResult(Intent.createChooser(intent, qf6.M0(2131745171, null)), 521);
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
                                        File A = qe4.A(4);
                                        StringBuilder sb3 = new StringBuilder();
                                        sb3.append(qe4.r(str14 == null ? "file" : str14));
                                        sb3.append(b3 > 0 ? en4.n(b3, " (", ")") : "");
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
                            launchActivity2.q1 = new kg2(botWebViewContainer$WebViewProxy, (byte) 9);
                            launchActivity2.startActivityForResult(Intent.createChooser(intent2, qf6.M0(2131745171, null)), 521);
                        }
                    }
                }
                break;
            case 11:
                v81 v81Var = (v81) obj5;
                b81 b81Var = (b81) obj;
                TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = (TLRPC.TL_documentAttributeAudio) obj4;
                b81Var.e.b = false;
                tL_documentAttributeAudio.title = (String) obj3;
                tL_documentAttributeAudio.performer = (String) obj2;
                woc wocVar = v81Var.n;
                for (int i5 = 0; i5 < wocVar.getViewPages().length; i5++) {
                    mc9 a = v81Var.a(wocVar.getViewPages()[i5]);
                    if (a != null && ((h81) a.getAdapter()).d == 3) {
                        h81 h81Var = (h81) a.getAdapter();
                        int i6 = 0;
                        while (true) {
                            if (i6 >= h81Var.e.size()) {
                                break;
                            } else if (((o81) h81Var.e.get(i6)).d == b81Var) {
                                h81Var.g(i6);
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
                xf1 xf1Var = (xf1) obj5;
                String str16 = (String) obj4;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj;
                TLObject tLObject6 = (TLObject) obj3;
                TL_account.checkUsername checkusername = (TL_account.checkUsername) obj2;
                xf1Var.e = 0;
                String str17 = xf1Var.f;
                if (str17 != null && str17.equals(str16)) {
                    if (tL_error6 != null || !(tLObject6 instanceof TLRPC.TL_boolTrue)) {
                        if (xf1Var.H != null) {
                            if (tL_error6 != null && "USERNAME_INVALID".equals(tL_error6.text) && checkusername.username.length() == 4) {
                                xf1Var.H.setText(qf6.M0(2131743292, null));
                                vf1 vf1Var = xf1Var.H;
                                int i7 = wtb.p7;
                                vf1Var.setTag(Integer.valueOf(i7));
                                uub.X(xf1Var.H, i7, null);
                            } else if (tL_error6 == null || !"USERNAME_PURCHASE_AVAILABLE".equals(tL_error6.text)) {
                                xf1Var.H.setText(qf6.M0(2131743296, null));
                                vf1 vf1Var2 = xf1Var.H;
                                int i8 = wtb.p7;
                                vf1Var2.setTag(Integer.valueOf(i8));
                                uub.X(xf1Var.H, i8, null);
                            } else {
                                int length = checkusername.username.length();
                                vf1 vf1Var3 = xf1Var.H;
                                if (length == 4) {
                                    vf1Var3.setText(qf6.M0(2131743291, null));
                                } else {
                                    vf1Var3.setText(qf6.M0(2131743295, null));
                                }
                                vf1 vf1Var4 = xf1Var.H;
                                int i9 = wtb.F6;
                                vf1Var4.setTag(Integer.valueOf(i9));
                                uub.X(xf1Var.H, i9, null);
                            }
                            wf1 wf1Var = xf1Var.G;
                            if (wf1Var != null) {
                                int i10 = wf1.f;
                                wf1Var.a();
                                break;
                            }
                        }
                    } else {
                        vf1 vf1Var5 = xf1Var.H;
                        if (vf1Var5 != null) {
                            vf1Var5.setText(qf6.a0("UsernameAvailable", null, 2131743305, str16));
                            vf1 vf1Var6 = xf1Var.H;
                            int i11 = wtb.w6;
                            vf1Var6.setTag(Integer.valueOf(i11));
                            uub.X(xf1Var.H, i11, null);
                            wf1 wf1Var2 = xf1Var.G;
                            if (wf1Var2 != null) {
                                int i12 = wf1.f;
                                wf1Var2.a();
                                break;
                            }
                        }
                    }
                }
                break;
            case 14:
                TLRPC.TL_messages_exportedChatInvite tL_messages_exportedChatInvite = (TLRPC.TL_messages_exportedChatInvite) obj4;
                boolean[] zArr2 = (boolean[]) obj3;
                qd qdVar3 = (qd) obj2;
                yg1 yg1Var = ((tg1) obj5).a.n;
                yg1Var.C0 = false;
                yg1Var.A0.put(((TLRPC.TL_chatInviteExported) obj).link, tL_messages_exportedChatInvite == null ? 0 : tL_messages_exportedChatInvite);
                if (!zArr2[0]) {
                    qdVar3.dismiss();
                    if (tL_messages_exportedChatInvite != null) {
                        yg1Var.e1(tL_messages_exportedChatInvite, yg1Var.B0);
                        break;
                    } else {
                        zt2.v(null, 2131748656, c41.b0(yg1Var), R.raw.linkbroken, 36);
                        break;
                    }
                }
                break;
            case 15:
                yi1 yi1Var = (yi1) obj5;
                boolean[] zArr3 = (boolean[]) obj4;
                int[] iArr = (int[]) obj3;
                int[] iArr2 = (int[]) obj2;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) obj;
                yi1Var.getClass();
                if (!zArr3[0] && (i = iArr[0]) < iArr2[0]) {
                    if (tL_error7 != null) {
                        zArr3[0] = true;
                        if ("BOOSTS_REQUIRED".equals(tL_error7.text)) {
                            yi1Var.getMessagesController().G0().b(yi1Var.a, yi1Var.c, new ci1(yi1Var, b2));
                            break;
                        } else {
                            yi1Var.Q.setLoading(false);
                            c41.b0(yi1Var).Q(R.raw.error, 36, qf6.a0(null, null, 2131743516, tL_error7.text)).j();
                            break;
                        }
                    } else {
                        int i13 = i + 1;
                        iArr[0] = i13;
                        if (i13 == iArr2[0]) {
                            yi1Var.finishFragment();
                            e eVar = yi1Var.m0;
                            if (eVar != null) {
                                if (eVar instanceof va2) {
                                    ((va2) eVar).t0();
                                }
                                zt2.v(null, yi1Var.d ? 2131749244 : 2131752426, c41.b0(yi1Var.m0), R.raw.contact_check, 36);
                                yi1Var.m0 = null;
                            }
                            yi1Var.Q.setLoading(false);
                            break;
                        }
                    }
                }
                break;
            case 16:
                ij1 ij1Var = (ij1) obj5;
                String str18 = (String) obj4;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) obj;
                TLObject tLObject7 = (TLObject) obj3;
                TLRPC.TL_channels_checkUsername tL_channels_checkUsername = (TLRPC.TL_channels_checkUsername) obj2;
                ij1Var.Y = 0;
                String str19 = ij1Var.Z;
                if (str19 != null && str19.equals(str18)) {
                    if (tL_error8 == null) {
                        if (tLObject7 instanceof TLRPC.TL_boolTrue) {
                            ij1Var.W.setText(qf6.a0("LinkAvailable", null, 2131748667, str18));
                            vf1 vf1Var7 = ij1Var.W;
                            int i14 = wtb.w6;
                            vf1Var7.setTag(Integer.valueOf(i14));
                            uub.X(ij1Var.W, i14, null);
                            ij1Var.b0 = true;
                            break;
                        }
                    } else if ("USERNAME_INVALID".equals(tL_error8.text) && tL_channels_checkUsername.username.length() == 4) {
                        ij1Var.W.setText(qf6.M0(2131743292, null));
                        uub.X(ij1Var.W, wtb.p7, null);
                        ij1Var.b0 = false;
                        break;
                    }
                    if (tL_error8 != null) {
                        if ("USERNAME_PURCHASE_AVAILABLE".equals(tL_error8.text)) {
                            int length2 = tL_channels_checkUsername.username.length();
                            vf1 vf1Var8 = ij1Var.W;
                            if (length2 == 4) {
                                vf1Var8.setText(qf6.M0(2131743291, null));
                            } else {
                                vf1Var8.setText(qf6.M0(2131743295, null));
                            }
                            uub.X(ij1Var.W, wtb.F6, null);
                        } else if ("CHANNELS_ADMIN_PUBLIC_TOO_MUCH".equals(tL_error8.text)) {
                            uub.X(ij1Var.W, wtb.p7, null);
                            ij1Var.l0 = false;
                            ij1Var.l0();
                        }
                        ij1Var.b0 = false;
                    }
                    uub.X(ij1Var.W, wtb.p7, null);
                    ij1Var.W.setText(qf6.M0(2131748655, null));
                    ij1Var.b0 = false;
                }
                break;
            case 17:
                ((cw1) obj5).f9((View) obj, (boolean[]) obj4, (m8) obj3, (View) obj2);
                break;
            case 18:
                cw1 cw1Var = (cw1) obj5;
                boolean[] zArr4 = (boolean[]) obj;
                boolean[] zArr5 = (boolean[]) obj4;
                ImageView imageView2 = (ImageView) obj3;
                ImageView imageView3 = (ImageView) obj2;
                if (!zArr4[0]) {
                    zArr4[0] = true;
                    long[] jArr = {-1};
                    ep1 ep1Var = new ep1(jArr, zArr5, imageView2, imageView3, (byte) 1);
                    TLRPC.TL_messages_rateTranscribedAudio tL_messages_rateTranscribedAudio = new TLRPC.TL_messages_rateTranscribedAudio();
                    tL_messages_rateTranscribedAudio.msg_id = cw1Var.v5.f1();
                    tL_messages_rateTranscribedAudio.peer = cw1Var.getMessagesController().m1(cw1Var.v5.k.peer_id);
                    tL_messages_rateTranscribedAudio.transcription_id = cw1Var.v5.k.voiceTranscriptionId;
                    tL_messages_rateTranscribedAudio.good = zArr5[0];
                    cw1Var.getConnectionsManager().sendRequest(tL_messages_rateTranscribedAudio, new do0((Object) cw1Var, (Object) ep1Var, (Object) jArr, (byte) 17));
                    pl.f3(ep1Var, 150L);
                    break;
                }
                break;
            case 19:
                mv1 mv1Var = (mv1) obj5;
                qd[] qdVarArr = (qd[]) obj4;
                u87 u87Var = (u87) obj3;
                o1 o1Var = (o1) obj2;
                cw1 cw1Var2 = mv1Var.a;
                if (((TLRPC.Message) obj).suggested_post.schedule_date == 0) {
                    qdVarArr[0].setOnDismissListener(null);
                    ly0 ly0Var = (ly0) rj.Q(cw1Var2.getParentActivity(), 0L, new g11((Object) mv1Var, (Object) u87Var, (byte) 18), cw1Var2.getResourceProvider(), 1).a;
                    ly0Var.show();
                    ly0Var.setOnDismissListener(o1Var);
                    break;
                } else {
                    cw1Var2.getMessagesController().t(u87Var.k.id, 0, vh3.n(u87Var.k.peer_id), null, false);
                    break;
                }
            case 20:
                c cVar2 = (c) obj5;
                FrameLayout frameLayout = (FrameLayout) obj;
                hz1 hz1Var = (hz1) obj4;
                ChatActivityEnterView chatActivityEnterView = cVar2.a;
                int i15 = ChatActivityEnterView.Y7;
                dp3 C0 = chatActivityEnterView.C0();
                dz1 dz1Var = new dz1(cVar2, frameLayout, b2);
                kg2 kg2Var = new kg2((bn9) obj3, (byte) 16);
                lk1 lk1Var = new lk1((otc) obj2, frameLayout, (byte) 29);
                C0.n();
                Context context3 = C0.h;
                stb stbVar = C0.n;
                jz4 jz4Var = new jz4(context3, hz1Var, stbVar, dz1Var);
                int[] iArr3 = new int[2];
                hz1Var.getLocationInWindow(iArr3);
                jz4Var.c0 = iArr3[1] > pl.q.y / 2;
                jz4Var.a0 = true;
                jz4Var.M = pl.M(220.0f);
                jz4Var.L = wtb.p1(0.74f, wtb.v0(wtb.d6, stbVar));
                jz4Var.n = pl.M(292.0f);
                int v0 = wtb.v0(wtb.G6, stbVar);
                ArrayList N = C0.N();
                int size = N.size();
                while (i2 < size) {
                    Object obj6 = N.get(i2);
                    i2++;
                    ao3 ao3Var = (ao3) obj6;
                    jz4Var.a(new cp3(C0.h, ao3Var, v0, C0.f.a.R, false), 44, new vi3(kg2Var, ao3Var, (byte) 18));
                }
                jz4Var.setFocusableInTouchMode(true);
                jz4Var.setOnKeyListener(new ez1(jz4Var, (byte) 3));
                jz4Var.R = lk1Var;
                frameLayout.addView(jz4Var, new FrameLayout.LayoutParams(-1, -1));
                jz4Var.requestFocus();
                jz4Var.g();
                break;
            case 21:
                c cVar3 = (c) obj5;
                xtc xtcVar = (xtc) obj;
                qtc qtcVar = (qtc) obj3;
                ztc ztcVar = (ztc) obj2;
                ChatActivityEnterView chatActivityEnterView2 = cVar3.a;
                ej8 a6 = chatActivityEnterView2.E3.a6(xtcVar, (ls9) obj4);
                if (a6 == null) {
                    pl.D2(xtcVar);
                    break;
                } else {
                    int I0 = chatActivityEnterView2.I0(wtb.E8);
                    ArrayList N2 = chatActivityEnterView2.C0().N();
                    int size2 = N2.size();
                    int i16 = 0;
                    while (i16 < size2) {
                        Object obj7 = N2.get(i16);
                        i16++;
                        ao3 ao3Var2 = (ao3) obj7;
                        a6.f(new cp3(chatActivityEnterView2.getContext(), ao3Var2, I0, chatActivityEnterView2.R, false), 48, new gz1(qtcVar, ao3Var2, b3));
                    }
                    a6.J = new gz1(cVar3, xtcVar, b2);
                    chatActivityEnterView2.t1 = true;
                    ChatActivityEnterView.RecordCircle recordCircle = chatActivityEnterView2.C2;
                    if (recordCircle != null) {
                        recordCircle.invalidate();
                    }
                    Objects.requireNonNull(ztcVar);
                    a6.K = new kg2(ztcVar, (byte) 17);
                    int[] iArr4 = new int[2];
                    chatActivityEnterView2.getLocationInWindow(iArr4);
                    a6.F = iArr4[1];
                    a6.H = pl.M(316.0f);
                    a6.m();
                    break;
                }
            case 22:
                kb2 kb2Var = (kb2) obj5;
                String str20 = (String) obj4;
                TLRPC.TL_error tL_error9 = (TLRPC.TL_error) obj;
                TLObject tLObject8 = (TLObject) obj3;
                TLRPC.TL_channels_checkUsername tL_channels_checkUsername2 = (TLRPC.TL_channels_checkUsername) obj2;
                kb2Var.i0 = 0;
                String str21 = kb2Var.j0;
                if (str21 != null && str21.equals(str20)) {
                    if (tL_error9 == null) {
                        if (tLObject8 instanceof TLRPC.TL_boolTrue) {
                            kb2Var.h.setText(qf6.a0("LinkAvailable", null, 2131748667, str20));
                            kb2Var.h.setTextColorByKey(wtb.w6);
                            kb2Var.l0 = true;
                            break;
                        }
                    } else if ("USERNAME_INVALID".equals(tL_error9.text) && tL_channels_checkUsername2.username.length() == 4) {
                        kb2Var.h.setText(qf6.M0(2131743292, null));
                        uub.X(kb2Var.h.getTextView(), wtb.p7, null);
                        kb2Var.l0 = false;
                        break;
                    }
                    if (tL_error9 != null) {
                        if ("USERNAME_PURCHASE_AVAILABLE".equals(tL_error9.text)) {
                            int length3 = tL_channels_checkUsername2.username.length();
                            eb2 eb2Var = kb2Var.h;
                            if (length3 == 4) {
                                eb2Var.setText(qf6.M0(2131743291, null));
                            } else {
                                eb2Var.setText(qf6.M0(2131743295, null));
                            }
                            uub.X(kb2Var.h.getTextView(), wtb.F6, null);
                        } else if ("CHANNELS_ADMIN_PUBLIC_TOO_MUCH".equals(tL_error9.text)) {
                            kb2Var.d0 = false;
                            kb2Var.f0();
                        }
                        kb2Var.l0 = false;
                    }
                    kb2Var.h.setText(qf6.M0(2131748655, null));
                    kb2Var.h.setTextColorByKey(wtb.p7);
                    kb2Var.l0 = false;
                }
                break;
            case 23:
                ((hf2) obj5).l0((TLRPC.TL_error) obj, (TLRPC.TL_inputCheckPasswordSRP) obj4, (TwoStepVerificationActivity) obj3, (TLRPC.TL_channels_editCreator) obj2);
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
                ((sl3) obj5).p4((TLObject) obj4, (TLRPC.UserFull) obj3, (TL_account.TL_birthday) obj2, (TLRPC.TL_error) obj);
                break;
            case 28:
                d();
                break;
            default:
                yz4 yz4Var = (yz4) obj5;
                k11 k11Var = (k11) obj4;
                qd qdVar4 = (qd) obj3;
                TLRPC.Updates updates = (TLRPC.Updates) obj2;
                TLRPC.TL_error tL_error10 = (TLRPC.TL_error) obj;
                bxa bxaVar = yz4Var.z1;
                if (bxaVar != null) {
                    bxaVar.run();
                }
                k11Var.c(false);
                qdVar4.dismiss();
                yz4Var.dismiss();
                e S = LaunchActivity.S();
                if (S != null) {
                    if (updates != null) {
                        u31 I = c41.b0(S).I(R.raw.forward, qf6.M0(2131749637, null), pl.U2(qf6.a0(null, null, 2131749638, yz4Var.j1, vh3.s(yz4Var.k1))));
                        I.u = true;
                        I.j();
                        break;
                    } else {
                        c41.b0(S).g0(tL_error10, false);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ pe7(byte b, Object obj, Object obj2, Object obj3, Object obj4, TLRPC.TL_error tL_error) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.c = tL_error;
    }

    public /* synthetic */ pe7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public /* synthetic */ pe7(CameraController cameraController, CameraSession cameraSession, Runnable runnable, SurfaceTexture surfaceTexture, Runnable runnable2) {
        this.a = (byte) 12;
        this.b = cameraController;
        this.c = cameraSession;
        this.f = runnable;
        this.d = surfaceTexture;
        this.e = runnable2;
    }

    public /* synthetic */ pe7(TLObject tLObject, ah7 ah7Var, jv0 jv0Var, ln0 ln0Var, TLRPC.TL_error tL_error) {
        this.a = (byte) 4;
        this.d = tLObject;
        this.b = ah7Var;
        this.e = jv0Var;
        this.f = ln0Var;
        this.c = tL_error;
    }

    public /* synthetic */ pe7(TLRPC.TL_error tL_error, qic qicVar, TLObject tLObject, ah7 ah7Var, qic qicVar2, byte b) {
        this.a = b;
        this.c = tL_error;
        this.d = qicVar;
        this.e = tLObject;
        this.b = ah7Var;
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
