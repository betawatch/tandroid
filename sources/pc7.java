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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pc7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ pc7(qw0 qw0Var, TLObject tLObject, String[] strArr, TLRPC.TL_error tL_error, ie ieVar) {
        this.a = (byte) 8;
        this.b = qw0Var;
        this.d = tLObject;
        this.e = strArr;
        this.c = tL_error;
        this.f = ieVar;
    }

    private final void a() {
        gg2 gg2Var = (gg2) this.b;
        TL_account.Tl_chatThemes tl_chatThemes = (TL_account.Tl_chatThemes) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        ArrayList arrayList2 = (ArrayList) this.f;
        rf2 rf2Var = (rf2) this.c;
        fg2 fg2Var = gg2Var.f;
        fg2Var.e = tl_chatThemes.next_offset;
        fg2Var.a = tl_chatThemes.hash;
        fg2Var.b = System.currentTimeMillis();
        ArrayList arrayList3 = (ArrayList) fg2Var.d;
        if (arrayList3 == null) {
            fg2Var.d = new ArrayList(arrayList);
        } else {
            arrayList3.addAll(arrayList);
        }
        if (TextUtils.isEmpty(tl_chatThemes.next_offset)) {
            fg2Var.c = true;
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
            j04 j04Var = (j04) obj;
            HashMap hashMap = gg2Var.e;
            fsb fsbVar = j04Var.c;
            if (fsbVar != null && (str = fsbVar.b) == null) {
                str = fsbVar.a;
            }
            hashMap.put(str, j04Var);
        }
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj2 = arrayList2.get(i);
            i++;
            TLRPC.TL_chatThemeUniqueGift tL_chatThemeUniqueGift = (TLRPC.TL_chatThemeUniqueGift) obj2;
            gg2Var.r(fh3.n(tL_chatThemeUniqueGift.gift.theme_peer), tL_chatThemeUniqueGift.gift.slug);
        }
        rf2Var.onComplete(null);
    }

    private final void b() {
        gh2 gh2Var = (gh2) this.b;
        ArrayList arrayList = (ArrayList) this.d;
        zj6 zj6Var = (zj6) this.e;
        ArrayList arrayList2 = (ArrayList) this.f;
        ArrayList arrayList3 = (ArrayList) this.c;
        ky9 ky9Var = gh2Var.h;
        hh2 hh2Var = gh2Var.E;
        if (hh2Var.o1) {
            gh2Var.s = false;
            gh2Var.d = arrayList;
            gh2Var.e = zj6Var;
            gh2Var.f = arrayList2;
            ky9Var.f(arrayList, null);
            if (!de2.T(hh2Var.n)) {
                ArrayList arrayList4 = ky9Var.g;
                arrayList4.clear();
                arrayList4.addAll(arrayList3);
            }
            int i = gh2Var.r;
            gh2Var.f();
            if (gh2Var.r > i) {
                hh2Var.C0(i);
            }
            if (ky9Var.e() || gh2Var.r != 0) {
                return;
            }
            hh2Var.b.e(false, true);
        }
    }

    private final void c() {
        xx2 xx2Var = (xx2) this.b;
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
                    TLRPC.TL_messages_stickerSet n0 = iu6.d0(xx2Var.r).n0(tL_inputStickerSetID, true);
                    if (n0 == null || n0.documents.size() < 120) {
                        arrayList.add(stickerSetCovered2);
                    }
                }
            }
            if (tL_messages_myStickers.sets.size() == tL_messages_getMyStickers.limit) {
                tL_messages_getMyStickers.offset_id = ((TLRPC.StickerSetCovered) b10.g(1, tL_messages_myStickers.sets)).set.id;
                ConnectionsManager.getInstance(xx2Var.r).sendRequest(tL_messages_getMyStickers, new fo0((Object) xx2Var, (Object) arrayList, (Object) tL_messages_getMyStickers, (byte) 20));
            }
        }
    }

    private final void d() {
        t94 t94Var = (t94) this.b;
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
            s94 s94Var = (s94) arrayList.get(i4);
            Integer num2 = tL_getFactCheck.msg_id.get(i4);
            num2.getClass();
            TLRPC.TL_factCheck tL_factCheck = (TLRPC.TL_factCheck) hashMap2.get(num2);
            rfc rfcVar = (rfc) hashMap.get(s94Var);
            if (tL_factCheck != null && !tL_factCheck.need_check && rfcVar != null) {
                rfcVar.a(tL_factCheck);
                i3++;
                t94Var.d.remove(s94Var);
            }
        }
        if (i3 > 0) {
            op7.f(t94Var.a).k(op7.C3, new Object[0]);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:258:0x06b8  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x06bf  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x06cd  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x06ed  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x078a  */
    /* JADX WARN: Type inference failed for: r13v11, types: [int] */
    /* JADX WARN: Type inference failed for: r1v7, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r2v10, types: [android.view.View, java.lang.Object, jo] */
    /* JADX WARN: Type inference failed for: r5v15, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r5v2, types: [org.telegram.ui.ActionBar.AlertDialog$Builder] */
    /* JADX WARN: Type inference failed for: r8v15, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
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
        byte b2 = 2;
        final byte b3 = 1;
        Object obj = this.c;
        Object obj2 = this.f;
        Object obj3 = this.e;
        Object obj4 = this.d;
        Object obj5 = this.b;
        byte b4 = 0;
        int i2 = 0;
        switch (b) {
            case 0:
                ye7 ye7Var = (ye7) obj5;
                TLRPC.User user = (TLRPC.User) obj4;
                TLRPC.Chat chat = (TLRPC.Chat) obj3;
                ke7 ke7Var = (ke7) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                e Q = LaunchActivity.Q();
                if (Q != null && Q.getParentActivity() != null) {
                    j66 j66Var = new j66(11, ye7Var.currentAccount, null, Q.getParentActivity(), Q);
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(user);
                    j66Var.u1(chat, arrayList, null, null, null);
                    j66Var.show();
                }
                ke7Var.b(tL_error);
                break;
            case 1:
                jk.c0(((ye7) obj5).currentAccount, (TLRPC.TL_error) obj, (e) obj4, (TLRPC.TL_channels_updateUsername) obj3, new Object[0]);
                ((Runnable) obj2).run();
                break;
            case 2:
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj;
                y0 y0Var = (y0) obj4;
                TLObject tLObject = (TLObject) obj3;
                ye7 ye7Var2 = (ye7) obj5;
                gu guVar = (gu) obj2;
                if (tL_error2 != null) {
                    y0Var.a(tL_error2);
                    break;
                } else if (tLObject instanceof TL_stories.TL_premium_myBoosts) {
                    TL_stories.TL_premium_myBoosts tL_premium_myBoosts = (TL_stories.TL_premium_myBoosts) tLObject;
                    ye7Var2.k4(tL_premium_myBoosts.users, false);
                    ye7Var2.d4(tL_premium_myBoosts.chats, false);
                    guVar.a(tL_premium_myBoosts);
                    break;
                }
                break;
            case 3:
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj;
                rfc rfcVar = (rfc) obj4;
                TLObject tLObject2 = (TLObject) obj3;
                ye7 ye7Var3 = (ye7) obj5;
                rfc rfcVar2 = (rfc) obj2;
                if (tL_error3 != null) {
                    rfcVar.a(tL_error3);
                    break;
                } else if (tLObject2 instanceof TL_stories.TL_premium_myBoosts) {
                    TL_stories.TL_premium_myBoosts tL_premium_myBoosts2 = (TL_stories.TL_premium_myBoosts) tLObject2;
                    ye7Var3.k4(tL_premium_myBoosts2.users, false);
                    ye7Var3.d4(tL_premium_myBoosts2.chats, false);
                    rfcVar2.a(tL_premium_myBoosts2);
                    break;
                }
                break;
            case 4:
                TLObject tLObject3 = (TLObject) obj4;
                ye7 ye7Var4 = (ye7) obj5;
                kv0 kv0Var = (kv0) obj3;
                nn0 nn0Var = (nn0) obj2;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj;
                if (tLObject3 instanceof TLRPC.TL_payments_checkedGiftCode) {
                    TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode = (TLRPC.TL_payments_checkedGiftCode) tLObject3;
                    ye7Var4.d4(tL_payments_checkedGiftCode.chats, false);
                    ye7Var4.k4(tL_payments_checkedGiftCode.users, false);
                    kv0Var.a(tL_payments_checkedGiftCode);
                }
                nn0Var.a(tL_error4);
                break;
            case 5:
                qw0 qw0Var = (qw0) obj5;
                String str4 = (String) obj4;
                TLRPC.TL_inputInvoiceSlug tL_inputInvoiceSlug = (TLRPC.TL_inputInvoiceSlug) obj3;
                TLObject tLObject4 = (TLObject) obj2;
                if (((TLRPC.TL_error) obj) != null) {
                    qw0Var.D(str4, "failed", false);
                    break;
                } else {
                    qw0Var.c.n(tL_inputInvoiceSlug, str4, tLObject4);
                    break;
                }
            case 6:
                qw0 qw0Var2 = (qw0) obj5;
                ow0 ow0Var = (ow0) obj3;
                String str5 = (String) obj2;
                String str6 = (String) obj;
                if (((TLObject) obj4) instanceof TLRPC.TL_boolTrue) {
                    Context context = qw0Var2.getContext();
                    String r = nec.r(qw0Var2.V);
                    final kv0 kv0Var2 = new kv0((Object) qw0Var2, (Object) ow0Var, (Object) str5, (Object) str6, (byte) 1);
                    HashMap hashMap = mq0.g;
                    ?? alertDialog$Builder = new AlertDialog$Builder(context);
                    String M0 = nd6.M0(2131753056, null);
                    ie ieVar = alertDialog$Builder.a;
                    ieVar.S = M0;
                    ieVar.U = hm.S2(nd6.a0(null, null, 2131753057, r));
                    ?? linearLayout = new LinearLayout(context);
                    linearLayout.setPadding(hm.L(22.0f), 0, hm.L(22.0f), 0);
                    linearLayout.setOrientation(0);
                    ImageView imageView = new ImageView(context);
                    imageView.setScaleType(ImageView.ScaleType.CENTER);
                    int L = hm.L(44.0f);
                    int i3 = brb.Fi;
                    ShapeDrawable K = brb.K(L, brb.w0(null, i3, false));
                    wrb M = asb.M(i3);
                    imageView.setBackground(K);
                    asb.j(imageView, K, M, null, null);
                    imageView.setImageResource(R.drawable.msg_round_file_s);
                    linearLayout.addView(imageView, dve.t(44, 44, 19, 0, 0, 10, 0));
                    ?? linearLayout2 = new LinearLayout(context);
                    linearLayout2.setOrientation(1);
                    TextView textView = new TextView(context);
                    textView.setTextSize(1, 15.0f);
                    textView.setTypeface(hm.o());
                    textView.setText(str6);
                    asb.X(textView, brb.n5, null);
                    linearLayout2.addView(textView, dve.k(0.0f, 0.0f, 0.0f, 3.0f, -1, -2));
                    ?? joVar = new jo(context, true, true, true);
                    joVar.setTextSize(hm.L(12.0f));
                    SpannableString spannableString = new SpannableString("l");
                    xc6 xc6Var = new xc6(hm.L(55.0f), joVar);
                    int i4 = brb.ve;
                    xc6Var.a(brb.p1(0.35f, brb.w0(null, i4, false)), brb.p1(0.075f, brb.w0(null, i4, false)));
                    spannableString.setSpan(xc6Var, 0, 1, 33);
                    joVar.setText(spannableString);
                    c cVar = new c(joVar, (byte) 16);
                    HashMap hashMap2 = mq0.h;
                    if (hashMap2.containsKey(str5)) {
                        Pair pair = (Pair) hashMap2.get(str5);
                        cVar.a((String) pair.first, (Long) pair.second);
                    } else {
                        new gq0(str5, cVar).execute(str5);
                    }
                    asb.U(joVar, i4, null);
                    linearLayout2.addView(joVar, dve.o(-1, 15));
                    linearLayout.addView(linearLayout2, dve.t(-1, -2, 23, 0, 0, 0, 2));
                    alertDialog$Builder.n(linearLayout);
                    final boolean[] zArr = new boolean[1];
                    final byte b5 = 0;
                    alertDialog$Builder.g(nd6.M0(2131752538, null), new fe() { // from class: fq0
                        @Override // fe
                        public final void v(ie ieVar2, int i5) {
                            byte b6 = b5;
                            kv0 kv0Var3 = kv0Var2;
                            boolean[] zArr2 = zArr;
                            switch (b6) {
                                case 0:
                                    if (!zArr2[0]) {
                                        kv0Var3.a(Boolean.FALSE);
                                        zArr2[0] = true;
                                        break;
                                    }
                                    break;
                                default:
                                    if (!zArr2[0]) {
                                        kv0Var3.a(Boolean.TRUE);
                                        zArr2[0] = true;
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    alertDialog$Builder.j(nd6.M0(2131753058, null), new fe() { // from class: fq0
                        @Override // fe
                        public final void v(ie ieVar2, int i5) {
                            byte b6 = b3;
                            kv0 kv0Var3 = kv0Var2;
                            boolean[] zArr2 = zArr;
                            switch (b6) {
                                case 0:
                                    if (!zArr2[0]) {
                                        kv0Var3.a(Boolean.FALSE);
                                        zArr2[0] = true;
                                        break;
                                    }
                                    break;
                                default:
                                    if (!zArr2[0]) {
                                        kv0Var3.a(Boolean.TRUE);
                                        zArr2[0] = true;
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    ieVar.setOnDismissListener(new hg(zArr, kv0Var2, (byte) 5));
                    ieVar.show();
                    break;
                } else {
                    qw0Var2.u(ow0Var, "file_download_requested", qw0.x("cancelled", "status"));
                    break;
                }
            case 7:
                qw0 qw0Var3 = (qw0) obj5;
                ow0 ow0Var2 = (ow0) obj3;
                String str7 = (String) obj2;
                String str8 = (String) obj;
                if (((WebView) obj4) != qw0Var3.a || !qw0Var3.m(ow0Var2)) {
                    qw0Var3.e("onBotWebMessage ignored after document change");
                    break;
                } else {
                    qw0Var3.C(qw0Var3.s0, ow0Var2, str7, str8);
                    break;
                }
                break;
            case 8:
                qw0 qw0Var4 = (qw0) obj5;
                TLObject tLObject5 = (TLObject) obj4;
                String[] strArr = (String[]) obj3;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj;
                ie ieVar2 = (ie) obj2;
                if (tLObject5 != null) {
                    strArr[0] = "allowed";
                    if (tLObject5 instanceof TLRPC.Updates) {
                        ye7.t1(qw0Var4.N).Z3((TLRPC.Updates) tLObject5, false);
                    }
                }
                if (tL_error5 != null) {
                    qw0Var4.Y(tL_error5.text);
                }
                ieVar2.dismiss();
                break;
            case 9:
                String str9 = (String) obj4;
                String str10 = (String) obj3;
                String str11 = (String) obj2;
                String str12 = (String) obj;
                mw0 mw0Var = ((lw0) obj5).a;
                try {
                    DownloadManager.Request request = new DownloadManager.Request(Uri.parse(str9));
                    request.setMimeType(str10);
                    request.addRequestHeader("User-Agent", str11);
                    request.setDescription(nd6.M0(2131742527, null));
                    request.setTitle(str12);
                    request.setNotificationVisibility(1);
                    request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, str12);
                    DownloadManager downloadManager = (DownloadManager) mw0Var.getContext().getSystemService("download");
                    if (downloadManager != null) {
                        downloadManager.enqueue(request);
                    }
                    qw0 qw0Var5 = mw0Var.R;
                    if (qw0Var5 != null) {
                        new d41(qw0Var5, qw0Var5.e).Q(R.raw.ic_download, 36, hm.S2(nd6.a0(null, null, 2131742526, str12))).k(true);
                        break;
                    }
                } catch (Exception e) {
                    fd4.g(e, true);
                    return;
                }
                break;
            case 10:
                BotWebViewContainer$WebViewProxy botWebViewContainer$WebViewProxy = (BotWebViewContainer$WebViewProxy) obj5;
                String str13 = (String) obj4;
                byte[] bArr = (byte[]) obj3;
                String str14 = (String) obj2;
                String str15 = (String) obj;
                mw0 mw0Var2 = botWebViewContainer$WebViewProxy.b;
                if (botWebViewContainer$WebViewProxy.a != null) {
                    long currentTimeMillis = System.currentTimeMillis();
                    qw0 qw0Var6 = botWebViewContainer$WebViewProxy.a;
                    if (currentTimeMillis - qw0Var6.Q > 10000) {
                        mw0Var2.c("window.navigator.__share__receive(\"security\")");
                        break;
                    } else {
                        qw0Var6.Q = 0L;
                        Context context2 = mw0Var2.getContext();
                        Activity W = hm.W(context2);
                        if (W == null && (launchActivity = LaunchActivity.H1) != null) {
                            W = launchActivity;
                        }
                        if (context2 == null || W == null || !(W instanceof LaunchActivity) || W.isFinishing() || !mw0Var2.isAttachedToWindow()) {
                            mw0Var2.c("window.navigator.__share__receive(\"security\")");
                            break;
                        } else {
                            LaunchActivity launchActivity2 = (LaunchActivity) W;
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
                                fd4.g(e, true);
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
                                launchActivity2.q1 = new zf2(botWebViewContainer$WebViewProxy, (byte) 9);
                                launchActivity2.startActivityForResult(Intent.createChooser(intent, nd6.M0(2131745155, null)), 521);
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
                                int i5 = 0;
                                File file = null;
                                while (true) {
                                    if (file == null || file.exists()) {
                                        File z = ad4.z(4);
                                        StringBuilder sb3 = new StringBuilder();
                                        sb3.append(ad4.q(str14 == null ? "file" : str14));
                                        sb3.append(i5 > 0 ? te4.n(i5, " (", ")") : "");
                                        file = new File(z, sb3.toString());
                                        i5++;
                                    } else {
                                        try {
                                            FileOutputStream fileOutputStream = new FileOutputStream(file);
                                            fileOutputStream.write(bArr);
                                            fileOutputStream.close();
                                        } catch (Exception e5) {
                                            fd4.g(e5, true);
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
                                            fd4.g(e6, true);
                                        }
                                    }
                                }
                            } else {
                                intent2.setType("text/plain");
                            }
                            launchActivity2.q1 = new zf2(botWebViewContainer$WebViewProxy, (byte) 9);
                            launchActivity2.startActivityForResult(Intent.createChooser(intent2, nd6.M0(2131745155, null)), 521);
                        }
                    }
                }
                break;
            case 11:
                x81 x81Var = (x81) obj5;
                c81 c81Var = (c81) obj4;
                TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = (TLRPC.TL_documentAttributeAudio) obj3;
                c81Var.e.b = false;
                tL_documentAttributeAudio.title = (String) obj2;
                tL_documentAttributeAudio.performer = (String) obj;
                xlc xlcVar = x81Var.n;
                for (int i6 = 0; i6 < xlcVar.getViewPages().length; i6++) {
                    u99 a = x81Var.a(xlcVar.getViewPages()[i6]);
                    if (a != null && ((i81) a.getAdapter()).d == 3) {
                        i81 i81Var = (i81) a.getAdapter();
                        int i7 = 0;
                        while (true) {
                            if (i7 >= i81Var.e.size()) {
                                break;
                            } else if (((q81) i81Var.e.get(i7)).d == c81Var) {
                                i81Var.g(i7);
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
                vf1 vf1Var = (vf1) obj5;
                String str16 = (String) obj4;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj;
                TLObject tLObject6 = (TLObject) obj3;
                TL_account.checkUsername checkusername = (TL_account.checkUsername) obj2;
                vf1Var.e = 0;
                String str17 = vf1Var.f;
                if (str17 != null && str17.equals(str16)) {
                    if (tL_error6 != null || !(tLObject6 instanceof TLRPC.TL_boolTrue)) {
                        if (vf1Var.H != null) {
                            if (tL_error6 != null && "USERNAME_INVALID".equals(tL_error6.text) && checkusername.username.length() == 4) {
                                vf1Var.H.setText(nd6.M0(2131743277, null));
                                tf1 tf1Var = vf1Var.H;
                                int i8 = brb.p7;
                                tf1Var.setTag(Integer.valueOf(i8));
                                asb.X(vf1Var.H, i8, null);
                            } else if (tL_error6 == null || !"USERNAME_PURCHASE_AVAILABLE".equals(tL_error6.text)) {
                                vf1Var.H.setText(nd6.M0(2131743281, null));
                                tf1 tf1Var2 = vf1Var.H;
                                int i9 = brb.p7;
                                tf1Var2.setTag(Integer.valueOf(i9));
                                asb.X(vf1Var.H, i9, null);
                            } else {
                                int length = checkusername.username.length();
                                tf1 tf1Var3 = vf1Var.H;
                                if (length == 4) {
                                    tf1Var3.setText(nd6.M0(2131743276, null));
                                } else {
                                    tf1Var3.setText(nd6.M0(2131743280, null));
                                }
                                tf1 tf1Var4 = vf1Var.H;
                                int i10 = brb.F6;
                                tf1Var4.setTag(Integer.valueOf(i10));
                                asb.X(vf1Var.H, i10, null);
                            }
                            uf1 uf1Var = vf1Var.G;
                            if (uf1Var != null) {
                                int i11 = uf1.f;
                                uf1Var.a();
                                break;
                            }
                        }
                    } else {
                        tf1 tf1Var5 = vf1Var.H;
                        if (tf1Var5 != null) {
                            tf1Var5.setText(nd6.a0("UsernameAvailable", null, 2131743290, str16));
                            tf1 tf1Var6 = vf1Var.H;
                            int i12 = brb.w6;
                            tf1Var6.setTag(Integer.valueOf(i12));
                            asb.X(vf1Var.H, i12, null);
                            uf1 uf1Var2 = vf1Var.G;
                            if (uf1Var2 != null) {
                                int i13 = uf1.f;
                                uf1Var2.a();
                                break;
                            }
                        }
                    }
                }
                break;
            case 14:
                TLRPC.TL_messages_exportedChatInvite tL_messages_exportedChatInvite = (TLRPC.TL_messages_exportedChatInvite) obj3;
                boolean[] zArr2 = (boolean[]) obj2;
                ie ieVar3 = (ie) obj;
                wg1 wg1Var = ((rg1) obj5).a.n;
                wg1Var.C0 = false;
                wg1Var.A0.put(((TLRPC.TL_chatInviteExported) obj4).link, tL_messages_exportedChatInvite == null ? 0 : tL_messages_exportedChatInvite);
                if (!zArr2[0]) {
                    ieVar3.dismiss();
                    if (tL_messages_exportedChatInvite != null) {
                        wg1Var.e1(tL_messages_exportedChatInvite, wg1Var.B0);
                        break;
                    } else {
                        ht2.v(null, 2131748635, d41.b0(wg1Var), R.raw.linkbroken, 36);
                        break;
                    }
                }
                break;
            case 15:
                wi1 wi1Var = (wi1) obj5;
                boolean[] zArr3 = (boolean[]) obj4;
                int[] iArr = (int[]) obj3;
                int[] iArr2 = (int[]) obj2;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) obj;
                wi1Var.getClass();
                if (!zArr3[0] && (i = iArr[0]) < iArr2[0]) {
                    if (tL_error7 != null) {
                        zArr3[0] = true;
                        if ("BOOSTS_REQUIRED".equals(tL_error7.text)) {
                            wi1Var.getMessagesController().H0().b(wi1Var.a, wi1Var.c, new ai1(wi1Var, b3));
                            break;
                        } else {
                            wi1Var.Q.setLoading(false);
                            d41.b0(wi1Var).Q(R.raw.error, 36, nd6.a0(null, null, 2131743501, tL_error7.text)).j();
                            break;
                        }
                    } else {
                        int i14 = i + 1;
                        iArr[0] = i14;
                        if (i14 == iArr2[0]) {
                            wi1Var.finishFragment();
                            e eVar = wi1Var.m0;
                            if (eVar != null) {
                                if (eVar instanceof ja2) {
                                    ((ja2) eVar).t0();
                                }
                                ht2.v(null, wi1Var.d ? 2131749220 : 2131752402, d41.b0(wi1Var.m0), R.raw.contact_check, 36);
                                wi1Var.m0 = null;
                            }
                            wi1Var.Q.setLoading(false);
                            break;
                        }
                    }
                }
                break;
            case 16:
                gj1 gj1Var = (gj1) obj5;
                String str18 = (String) obj4;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) obj;
                TLObject tLObject7 = (TLObject) obj3;
                TLRPC.TL_channels_checkUsername tL_channels_checkUsername = (TLRPC.TL_channels_checkUsername) obj2;
                gj1Var.Y = 0;
                String str19 = gj1Var.Z;
                if (str19 != null && str19.equals(str18)) {
                    if (tL_error8 == null) {
                        if (tLObject7 instanceof TLRPC.TL_boolTrue) {
                            gj1Var.W.setText(nd6.a0("LinkAvailable", null, 2131748646, str18));
                            tf1 tf1Var7 = gj1Var.W;
                            int i15 = brb.w6;
                            tf1Var7.setTag(Integer.valueOf(i15));
                            asb.X(gj1Var.W, i15, null);
                            gj1Var.b0 = true;
                            break;
                        }
                    } else if ("USERNAME_INVALID".equals(tL_error8.text) && tL_channels_checkUsername.username.length() == 4) {
                        gj1Var.W.setText(nd6.M0(2131743277, null));
                        asb.X(gj1Var.W, brb.p7, null);
                        gj1Var.b0 = false;
                        break;
                    }
                    if (tL_error8 != null) {
                        if ("USERNAME_PURCHASE_AVAILABLE".equals(tL_error8.text)) {
                            int length2 = tL_channels_checkUsername.username.length();
                            tf1 tf1Var8 = gj1Var.W;
                            if (length2 == 4) {
                                tf1Var8.setText(nd6.M0(2131743276, null));
                            } else {
                                tf1Var8.setText(nd6.M0(2131743280, null));
                            }
                            asb.X(gj1Var.W, brb.F6, null);
                        } else if ("CHANNELS_ADMIN_PUBLIC_TOO_MUCH".equals(tL_error8.text)) {
                            asb.X(gj1Var.W, brb.p7, null);
                            gj1Var.l0 = false;
                            gj1Var.l0();
                        }
                        gj1Var.b0 = false;
                    }
                    asb.X(gj1Var.W, brb.p7, null);
                    gj1Var.W.setText(nd6.M0(2131748634, null));
                    gj1Var.b0 = false;
                }
                break;
            case 17:
                ((zv1) obj5).g9((View) obj4, (boolean[]) obj3, (m8) obj2, (View) obj);
                break;
            case 18:
                zv1 zv1Var = (zv1) obj5;
                boolean[] zArr4 = (boolean[]) obj4;
                boolean[] zArr5 = (boolean[]) obj3;
                ImageView imageView2 = (ImageView) obj2;
                ImageView imageView3 = (ImageView) obj;
                if (!zArr4[0]) {
                    zArr4[0] = true;
                    long[] jArr = {-1};
                    bp1 bp1Var = new bp1(jArr, zArr5, imageView2, imageView3, (byte) 1);
                    TLRPC.TL_messages_rateTranscribedAudio tL_messages_rateTranscribedAudio = new TLRPC.TL_messages_rateTranscribedAudio();
                    tL_messages_rateTranscribedAudio.msg_id = zv1Var.v5.e1();
                    tL_messages_rateTranscribedAudio.peer = zv1Var.getMessagesController().n1(zv1Var.v5.k.peer_id);
                    tL_messages_rateTranscribedAudio.transcription_id = zv1Var.v5.k.voiceTranscriptionId;
                    tL_messages_rateTranscribedAudio.good = zArr5[0];
                    zv1Var.getConnectionsManager().sendRequest(tL_messages_rateTranscribedAudio, new fo0((Object) zv1Var, (Object) bp1Var, (Object) jArr, (byte) 17));
                    hm.d3(bp1Var, 150L);
                    break;
                }
                break;
            case 19:
                jv1 jv1Var = (jv1) obj5;
                ie[] ieVarArr = (ie[]) obj3;
                s67 s67Var = (s67) obj2;
                o1 o1Var = (o1) obj;
                zv1 zv1Var2 = jv1Var.a;
                if (((TLRPC.Message) obj4).suggested_post.schedule_date == 0) {
                    ieVarArr[0].setOnDismissListener(null);
                    my0 my0Var = (my0) jk.Q(zv1Var2.getParentActivity(), 0L, new h11((Object) jv1Var, (Object) s67Var, (byte) 18), zv1Var2.getResourceProvider(), 1).b;
                    my0Var.show();
                    my0Var.setOnDismissListener(o1Var);
                    break;
                } else {
                    zv1Var2.getMessagesController().t(s67Var.k.id, 0, fh3.n(s67Var.k.peer_id), null, false);
                    break;
                }
            case 20:
                c cVar2 = (c) obj5;
                FrameLayout frameLayout = (FrameLayout) obj4;
                ez1 ez1Var = (ez1) obj3;
                ChatActivityEnterView chatActivityEnterView = cVar2.a;
                int i16 = ChatActivityEnterView.f8;
                io3 D0 = chatActivityEnterView.D0();
                bz1 bz1Var = new bz1(cVar2, frameLayout, b3);
                zf2 zf2Var = new zf2((kk9) obj2, (byte) 16);
                zy1 zy1Var = new zy1((oqc) obj, frameLayout, b4);
                D0.n();
                Context context3 = D0.h;
                wqb wqbVar = D0.n;
                rx4 rx4Var = new rx4(context3, ez1Var, wqbVar, bz1Var);
                int[] iArr3 = new int[2];
                ez1Var.getLocationInWindow(iArr3);
                rx4Var.c0 = iArr3[1] > hm.q.y / 2;
                rx4Var.a0 = true;
                rx4Var.M = hm.L(220.0f);
                rx4Var.L = brb.p1(0.74f, brb.v0(brb.d6, wqbVar));
                rx4Var.n = hm.L(292.0f);
                int v0 = brb.v0(brb.G6, wqbVar);
                ArrayList N = D0.N();
                int size = N.size();
                while (b4 < size) {
                    jn3 jn3Var = (jn3) N.get(b4);
                    rx4Var.a(new ho3(D0.h, jn3Var, v0, D0.f.a.R, false), 44, new ye3(zf2Var, jn3Var, (byte) 20));
                    b4++;
                }
                rx4Var.setFocusableInTouchMode(true);
                rx4Var.setOnKeyListener(new cz1(rx4Var, (byte) 3));
                rx4Var.R = zy1Var;
                frameLayout.addView(rx4Var, new FrameLayout.LayoutParams(-1, -1));
                rx4Var.requestFocus();
                rx4Var.g();
                break;
            case 21:
                c cVar3 = (c) obj5;
                xqc xqcVar = (xqc) obj4;
                qqc qqcVar = (qqc) obj2;
                zqc zqcVar = (zqc) obj;
                ChatActivityEnterView chatActivityEnterView2 = cVar3.a;
                kg8 a6 = chatActivityEnterView2.E3.a6(xqcVar, (tp9) obj3);
                if (a6 == null) {
                    hm.B2(xqcVar);
                    break;
                } else {
                    int J0 = chatActivityEnterView2.J0(brb.E8);
                    ArrayList N2 = chatActivityEnterView2.D0().N();
                    int size2 = N2.size();
                    while (i2 < size2) {
                        Object obj6 = N2.get(i2);
                        i2++;
                        jn3 jn3Var2 = (jn3) obj6;
                        a6.f(new ho3(chatActivityEnterView2.getContext(), jn3Var2, J0, chatActivityEnterView2.R, false), 48, new zy1(qqcVar, jn3Var2, b3));
                    }
                    a6.J = new zy1(cVar3, xqcVar, b2);
                    chatActivityEnterView2.t1 = true;
                    ChatActivityEnterView.RecordCircle recordCircle = chatActivityEnterView2.C2;
                    if (recordCircle != null) {
                        recordCircle.invalidate();
                    }
                    Objects.requireNonNull(zqcVar);
                    a6.K = new zf2(zqcVar, (byte) 17);
                    int[] iArr4 = new int[2];
                    chatActivityEnterView2.getLocationInWindow(iArr4);
                    a6.F = iArr4[1];
                    a6.H = hm.L(316.0f);
                    a6.k();
                    break;
                }
            case 22:
                ya2 ya2Var = (ya2) obj5;
                String str20 = (String) obj4;
                TLRPC.TL_error tL_error9 = (TLRPC.TL_error) obj;
                TLObject tLObject8 = (TLObject) obj3;
                TLRPC.TL_channels_checkUsername tL_channels_checkUsername2 = (TLRPC.TL_channels_checkUsername) obj2;
                ya2Var.i0 = 0;
                String str21 = ya2Var.j0;
                if (str21 != null && str21.equals(str20)) {
                    if (tL_error9 == null) {
                        if (tLObject8 instanceof TLRPC.TL_boolTrue) {
                            ya2Var.h.setText(nd6.a0("LinkAvailable", null, 2131748646, str20));
                            ya2Var.h.setTextColorByKey(brb.w6);
                            ya2Var.l0 = true;
                            break;
                        }
                    } else if ("USERNAME_INVALID".equals(tL_error9.text) && tL_channels_checkUsername2.username.length() == 4) {
                        ya2Var.h.setText(nd6.M0(2131743277, null));
                        asb.X(ya2Var.h.getTextView(), brb.p7, null);
                        ya2Var.l0 = false;
                        break;
                    }
                    if (tL_error9 != null) {
                        if ("USERNAME_PURCHASE_AVAILABLE".equals(tL_error9.text)) {
                            int length3 = tL_channels_checkUsername2.username.length();
                            sa2 sa2Var = ya2Var.h;
                            if (length3 == 4) {
                                sa2Var.setText(nd6.M0(2131743276, null));
                            } else {
                                sa2Var.setText(nd6.M0(2131743280, null));
                            }
                            asb.X(ya2Var.h.getTextView(), brb.F6, null);
                        } else if ("CHANNELS_ADMIN_PUBLIC_TOO_MUCH".equals(tL_error9.text)) {
                            ya2Var.d0 = false;
                            ya2Var.f0();
                        }
                        ya2Var.l0 = false;
                    }
                    ya2Var.h.setText(nd6.M0(2131748634, null));
                    ya2Var.h.setTextColorByKey(brb.p7);
                    ya2Var.l0 = false;
                }
                break;
            case 23:
                ((we2) obj5).l0((TLRPC.TL_error) obj, (TLRPC.TL_inputCheckPasswordSRP) obj4, (TwoStepVerificationActivity) obj3, (TLRPC.TL_channels_editCreator) obj2);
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
                ((bl3) obj5).p4((TLObject) obj4, (TLRPC.UserFull) obj3, (TL_account.TL_birthday) obj2, (TLRPC.TL_error) obj);
                break;
            case 28:
                d();
                break;
            default:
                hy4 hy4Var = (hy4) obj5;
                l11 l11Var = (l11) obj4;
                ie ieVar4 = (ie) obj3;
                TLRPC.Updates updates = (TLRPC.Updates) obj2;
                TLRPC.TL_error tL_error10 = (TLRPC.TL_error) obj;
                eua euaVar = hy4Var.D1;
                if (euaVar != null) {
                    euaVar.run();
                }
                l11Var.c(false);
                ieVar4.dismiss();
                hy4Var.dismiss();
                e S = LaunchActivity.S();
                if (S != null) {
                    if (updates != null) {
                        v31 I = d41.b0(S).I(R.raw.forward, nd6.M0(2131749613, null), hm.S2(nd6.a0(null, null, 2131749614, hy4Var.n1, fh3.s(hy4Var.o1))));
                        I.u = true;
                        I.j();
                        break;
                    } else {
                        d41.b0(S).g0(tL_error10, false);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ pc7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.c = obj5;
    }

    public /* synthetic */ pc7(Object obj, TLRPC.TL_error tL_error, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = tL_error;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    public /* synthetic */ pc7(TLObject tLObject, ye7 ye7Var, kv0 kv0Var, nn0 nn0Var, TLRPC.TL_error tL_error) {
        this.a = (byte) 4;
        this.d = tLObject;
        this.b = ye7Var;
        this.e = kv0Var;
        this.f = nn0Var;
        this.c = tL_error;
    }

    public /* synthetic */ pc7(TLRPC.TL_error tL_error, rfc rfcVar, TLObject tLObject, ye7 ye7Var, rfc rfcVar2, byte b) {
        this.a = b;
        this.c = tL_error;
        this.d = rfcVar;
        this.e = tLObject;
        this.b = ye7Var;
        this.f = rfcVar2;
    }

    public /* synthetic */ pc7(e eVar, String str, TLRPC.TL_error tL_error, TLObject tLObject, TLObject tLObject2, byte b) {
        this.a = b;
        this.b = eVar;
        this.d = str;
        this.c = tL_error;
        this.e = tLObject;
        this.f = tLObject2;
    }
}
