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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tb7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ tb7(rv0 rv0Var, TLObject tLObject, String[] strArr, TLRPC.TL_error tL_error, hd hdVar) {
        this.a = (byte) 8;
        this.b = rv0Var;
        this.d = tLObject;
        this.e = strArr;
        this.c = tL_error;
        this.f = hdVar;
    }

    private final void a() {
        jf2 jf2Var = (jf2) this.b;
        TL_account.Tl_chatThemes tl_chatThemes = (TL_account.Tl_chatThemes) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        ArrayList arrayList2 = (ArrayList) this.f;
        ue2 ue2Var = (ue2) this.c;
        if2 if2Var = jf2Var.f;
        if2Var.e = tl_chatThemes.next_offset;
        if2Var.a = tl_chatThemes.hash;
        if2Var.b = System.currentTimeMillis();
        ArrayList arrayList3 = (ArrayList) if2Var.d;
        if (arrayList3 == null) {
            if2Var.d = new ArrayList(arrayList);
        } else {
            arrayList3.addAll(arrayList);
        }
        if (TextUtils.isEmpty(tl_chatThemes.next_offset)) {
            if2Var.c = true;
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
            nz3 nz3Var = (nz3) obj;
            HashMap hashMap = jf2Var.e;
            srb srbVar = nz3Var.c;
            if (srbVar != null && (str = srbVar.b) == null) {
                str = srbVar.a;
            }
            hashMap.put(str, nz3Var);
        }
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj2 = arrayList2.get(i);
            i++;
            TLRPC.TL_chatThemeUniqueGift tL_chatThemeUniqueGift = (TLRPC.TL_chatThemeUniqueGift) obj2;
            jf2Var.r(fg3.n(tL_chatThemeUniqueGift.gift.theme_peer), tL_chatThemeUniqueGift.gift.slug);
        }
        ue2Var.onComplete(null);
    }

    private final void b() {
        jg2 jg2Var = (jg2) this.b;
        ArrayList arrayList = (ArrayList) this.d;
        ej6 ej6Var = (ej6) this.e;
        ArrayList arrayList2 = (ArrayList) this.f;
        ArrayList arrayList3 = (ArrayList) this.c;
        cy9 cy9Var = jg2Var.h;
        kg2 kg2Var = jg2Var.E;
        if (kg2Var.o1) {
            jg2Var.s = false;
            jg2Var.d = arrayList;
            jg2Var.e = ej6Var;
            jg2Var.f = arrayList2;
            cy9Var.f(arrayList, null);
            if (!fd2.T(kg2Var.n)) {
                ArrayList arrayList4 = cy9Var.g;
                arrayList4.clear();
                arrayList4.addAll(arrayList3);
            }
            int i = jg2Var.r;
            jg2Var.f();
            if (jg2Var.r > i) {
                kg2Var.B0(i);
            }
            if (cy9Var.e() || jg2Var.r != 0) {
                return;
            }
            kg2Var.b.e(false, true);
        }
    }

    private final void c() {
        ax2 ax2Var = (ax2) this.b;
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
                    TLRPC.TL_messages_stickerSet n0 = ot6.d0(ax2Var.r).n0(tL_inputStickerSetID, true);
                    if (n0 == null || n0.documents.size() < 120) {
                        arrayList.add(stickerSetCovered2);
                    }
                }
            }
            if (tL_messages_myStickers.sets.size() == tL_messages_getMyStickers.limit) {
                tL_messages_getMyStickers.offset_id = ((TLRPC.StickerSetCovered) b00.g(1, tL_messages_myStickers.sets)).set.id;
                ConnectionsManager.getInstance(ax2Var.r).sendRequest(tL_messages_getMyStickers, new fn0((Object) ax2Var, (Object) arrayList, (Object) tL_messages_getMyStickers, (byte) 20));
            }
        }
    }

    private final void d() {
        z84 z84Var = (z84) this.b;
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
            y84 y84Var = (y84) arrayList.get(i4);
            Integer num2 = tL_getFactCheck.msg_id.get(i4);
            num2.getClass();
            TLRPC.TL_factCheck tL_factCheck = (TLRPC.TL_factCheck) hashMap2.get(num2);
            gfc gfcVar = (gfc) hashMap.get(y84Var);
            if (tL_factCheck != null && !tL_factCheck.need_check && gfcVar != null) {
                gfcVar.a(tL_factCheck);
                i3++;
                z84Var.d.remove(y84Var);
            }
        }
        if (i3 > 0) {
            ep7.f(z84Var.a).k(ep7.D3, new Object[0]);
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
    /* JADX WARN: Type inference failed for: r5v5, types: [android.view.View, hn, java.lang.Object] */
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
                ce7 ce7Var = (ce7) obj5;
                TLRPC.User user = (TLRPC.User) obj4;
                TLRPC.Chat chat = (TLRPC.Chat) obj3;
                od7 od7Var = (od7) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                e Q = LaunchActivity.Q();
                if (Q != null && Q.getParentActivity() != null) {
                    o56 o56Var = new o56(11, ce7Var.currentAccount, null, Q.getParentActivity(), Q);
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(user);
                    o56Var.u1(chat, arrayList, null, null, null);
                    o56Var.show();
                }
                od7Var.b(tL_error);
                break;
            case 1:
                ij.c0(((ce7) obj5).currentAccount, (TLRPC.TL_error) obj, (e) obj4, (TLRPC.TL_channels_updateUsername) obj3, new Object[0]);
                ((Runnable) obj2).run();
                break;
            case 2:
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj;
                y0 y0Var = (y0) obj4;
                TLObject tLObject = (TLObject) obj3;
                ce7 ce7Var2 = (ce7) obj5;
                ft ftVar = (ft) obj2;
                if (tL_error2 != null) {
                    y0Var.a(tL_error2);
                    break;
                } else if (tLObject instanceof TL_stories.TL_premium_myBoosts) {
                    TL_stories.TL_premium_myBoosts tL_premium_myBoosts = (TL_stories.TL_premium_myBoosts) tLObject;
                    ce7Var2.j4(tL_premium_myBoosts.users, false);
                    ce7Var2.c4(tL_premium_myBoosts.chats, false);
                    ftVar.a(tL_premium_myBoosts);
                    break;
                }
                break;
            case 3:
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj;
                gfc gfcVar = (gfc) obj4;
                TLObject tLObject2 = (TLObject) obj3;
                ce7 ce7Var3 = (ce7) obj5;
                gfc gfcVar2 = (gfc) obj2;
                if (tL_error3 != null) {
                    gfcVar.a(tL_error3);
                    break;
                } else if (tLObject2 instanceof TL_stories.TL_premium_myBoosts) {
                    TL_stories.TL_premium_myBoosts tL_premium_myBoosts2 = (TL_stories.TL_premium_myBoosts) tLObject2;
                    ce7Var3.j4(tL_premium_myBoosts2.users, false);
                    ce7Var3.c4(tL_premium_myBoosts2.chats, false);
                    gfcVar2.a(tL_premium_myBoosts2);
                    break;
                }
                break;
            case 4:
                TLObject tLObject3 = (TLObject) obj4;
                ce7 ce7Var4 = (ce7) obj5;
                ku0 ku0Var = (ku0) obj3;
                nm0 nm0Var = (nm0) obj2;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj;
                if (tLObject3 instanceof TLRPC.TL_payments_checkedGiftCode) {
                    TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode = (TLRPC.TL_payments_checkedGiftCode) tLObject3;
                    ce7Var4.c4(tL_payments_checkedGiftCode.chats, false);
                    ce7Var4.j4(tL_payments_checkedGiftCode.users, false);
                    ku0Var.a(tL_payments_checkedGiftCode);
                }
                nm0Var.a(tL_error4);
                break;
            case 5:
                rv0 rv0Var = (rv0) obj5;
                String str4 = (String) obj4;
                TLRPC.TL_inputInvoiceSlug tL_inputInvoiceSlug = (TLRPC.TL_inputInvoiceSlug) obj3;
                TLObject tLObject4 = (TLObject) obj2;
                if (((TLRPC.TL_error) obj) != null) {
                    rv0Var.D(str4, "failed", false);
                    break;
                } else {
                    rv0Var.c.n(tL_inputInvoiceSlug, str4, tLObject4);
                    break;
                }
            case 6:
                rv0 rv0Var2 = (rv0) obj5;
                pv0 pv0Var = (pv0) obj3;
                String str5 = (String) obj2;
                String str6 = (String) obj;
                if (((TLObject) obj4) instanceof TLRPC.TL_boolTrue) {
                    Context context = rv0Var2.getContext();
                    String r = cec.r(rv0Var2.V);
                    final ku0 ku0Var2 = new ku0((Object) rv0Var2, (Object) pv0Var, (Object) str5, (Object) str6, (byte) 1);
                    HashMap hashMap = mp0.g;
                    ?? alertDialog$Builder = new AlertDialog$Builder(context);
                    String M0 = sc6.M0(2131753080, null);
                    hd hdVar = alertDialog$Builder.a;
                    hdVar.S = M0;
                    hdVar.U = gl.T2(sc6.a0(null, null, 2131753081, r));
                    ?? linearLayout = new LinearLayout(context);
                    linearLayout.setPadding(gl.M(22.0f), 0, gl.M(22.0f), 0);
                    linearLayout.setOrientation(0);
                    ImageView imageView = new ImageView(context);
                    imageView.setScaleType(ImageView.ScaleType.CENTER);
                    int M = gl.M(44.0f);
                    int i3 = pqb.Fi;
                    ShapeDrawable K = pqb.K(M, pqb.w0(null, i3, false));
                    jrb M2 = nrb.M(i3);
                    imageView.setBackground(K);
                    nrb.j(imageView, K, M2, null, null);
                    imageView.setImageResource(R.drawable.msg_round_file_s);
                    linearLayout.addView(imageView, que.t(44, 44, 19, 0, 0, 10, 0));
                    ?? linearLayout2 = new LinearLayout(context);
                    linearLayout2.setOrientation(1);
                    TextView textView = new TextView(context);
                    textView.setTextSize(1, 15.0f);
                    textView.setTypeface(gl.o());
                    textView.setText(str6);
                    nrb.X(textView, pqb.n5, null);
                    linearLayout2.addView(textView, que.k(0.0f, 0.0f, 0.0f, 3.0f, -1, -2));
                    ?? hnVar = new hn(context, true, true, true);
                    hnVar.setTextSize(gl.M(12.0f));
                    SpannableString spannableString = new SpannableString("l");
                    cc6 cc6Var = new cc6(gl.M(55.0f), hnVar);
                    int i4 = pqb.ve;
                    cc6Var.a(pqb.p1(0.35f, pqb.w0(null, i4, false)), pqb.p1(0.075f, pqb.w0(null, i4, false)));
                    spannableString.setSpan(cc6Var, 0, 1, 33);
                    hnVar.setText(spannableString);
                    c cVar = new c(hnVar, (byte) 16);
                    HashMap hashMap2 = mp0.h;
                    if (hashMap2.containsKey(str5)) {
                        Pair pair = (Pair) hashMap2.get(str5);
                        cVar.a((String) pair.first, (Long) pair.second);
                    } else {
                        new gp0(str5, cVar).execute(str5);
                    }
                    nrb.U(hnVar, i4, null);
                    linearLayout2.addView(hnVar, que.o(-1, 15));
                    linearLayout.addView(linearLayout2, que.t(-1, -2, 23, 0, 0, 0, 2));
                    alertDialog$Builder.n(linearLayout);
                    final boolean[] zArr = new boolean[1];
                    alertDialog$Builder.g(sc6.M0(2131752562, null), new ed() { // from class: fp0
                        @Override // ed
                        public final void w(hd hdVar2, int i5) {
                            byte b4 = b3;
                            ku0 ku0Var3 = ku0Var2;
                            boolean[] zArr2 = zArr;
                            switch (b4) {
                                case 0:
                                    if (!zArr2[0]) {
                                        ku0Var3.a(Boolean.FALSE);
                                        zArr2[0] = true;
                                        break;
                                    }
                                    break;
                                default:
                                    if (!zArr2[0]) {
                                        ku0Var3.a(Boolean.TRUE);
                                        zArr2[0] = true;
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    alertDialog$Builder.j(sc6.M0(2131753082, null), new ed() { // from class: fp0
                        @Override // ed
                        public final void w(hd hdVar2, int i5) {
                            byte b4 = b2;
                            ku0 ku0Var3 = ku0Var2;
                            boolean[] zArr2 = zArr;
                            switch (b4) {
                                case 0:
                                    if (!zArr2[0]) {
                                        ku0Var3.a(Boolean.FALSE);
                                        zArr2[0] = true;
                                        break;
                                    }
                                    break;
                                default:
                                    if (!zArr2[0]) {
                                        ku0Var3.a(Boolean.TRUE);
                                        zArr2[0] = true;
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    hdVar.setOnDismissListener(new ff(zArr, ku0Var2, (byte) 5));
                    hdVar.show();
                    break;
                } else {
                    rv0Var2.u(pv0Var, "file_download_requested", rv0.x("cancelled", "status"));
                    break;
                }
            case 7:
                rv0 rv0Var3 = (rv0) obj5;
                pv0 pv0Var2 = (pv0) obj3;
                String str7 = (String) obj2;
                String str8 = (String) obj;
                if (((WebView) obj4) != rv0Var3.a || !rv0Var3.m(pv0Var2)) {
                    rv0Var3.e("onBotWebMessage ignored after document change");
                    break;
                } else {
                    rv0Var3.C(rv0Var3.s0, pv0Var2, str7, str8);
                    break;
                }
                break;
            case 8:
                rv0 rv0Var4 = (rv0) obj5;
                TLObject tLObject5 = (TLObject) obj4;
                String[] strArr = (String[]) obj3;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj;
                hd hdVar2 = (hd) obj2;
                if (tLObject5 != null) {
                    strArr[0] = "allowed";
                    if (tLObject5 instanceof TLRPC.Updates) {
                        ce7.s1(rv0Var4.N).Y3((TLRPC.Updates) tLObject5, false);
                    }
                }
                if (tL_error5 != null) {
                    rv0Var4.Y(tL_error5.text);
                }
                hdVar2.dismiss();
                break;
            case 9:
                String str9 = (String) obj4;
                String str10 = (String) obj3;
                String str11 = (String) obj2;
                String str12 = (String) obj;
                nv0 nv0Var = ((mv0) obj5).a;
                try {
                    DownloadManager.Request request = new DownloadManager.Request(Uri.parse(str9));
                    request.setMimeType(str10);
                    request.addRequestHeader("User-Agent", str11);
                    request.setDescription(sc6.M0(2131742551, null));
                    request.setTitle(str12);
                    request.setNotificationVisibility(1);
                    request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, str12);
                    DownloadManager downloadManager = (DownloadManager) nv0Var.getContext().getSystemService("download");
                    if (downloadManager != null) {
                        downloadManager.enqueue(request);
                    }
                    rv0 rv0Var5 = nv0Var.R;
                    if (rv0Var5 != null) {
                        new e31(rv0Var5, rv0Var5.e).Q(R.raw.ic_download, 36, gl.T2(sc6.a0(null, null, 2131742550, str12))).k(true);
                        break;
                    }
                } catch (Exception e) {
                    yc4.g(e, true);
                    return;
                }
                break;
            case 10:
                BotWebViewContainer$WebViewProxy botWebViewContainer$WebViewProxy = (BotWebViewContainer$WebViewProxy) obj5;
                String str13 = (String) obj4;
                byte[] bArr = (byte[]) obj3;
                String str14 = (String) obj2;
                String str15 = (String) obj;
                nv0 nv0Var2 = botWebViewContainer$WebViewProxy.b;
                if (botWebViewContainer$WebViewProxy.a != null) {
                    long currentTimeMillis = System.currentTimeMillis();
                    rv0 rv0Var6 = botWebViewContainer$WebViewProxy.a;
                    if (currentTimeMillis - rv0Var6.Q > 10000) {
                        nv0Var2.c("window.navigator.__share__receive(\"security\")");
                        break;
                    } else {
                        rv0Var6.Q = 0L;
                        Context context2 = nv0Var2.getContext();
                        Activity X = gl.X(context2);
                        if (X == null && (launchActivity = LaunchActivity.H1) != null) {
                            X = launchActivity;
                        }
                        if (context2 == null || X == null || !(X instanceof LaunchActivity) || X.isFinishing() || !nv0Var2.isAttachedToWindow()) {
                            nv0Var2.c("window.navigator.__share__receive(\"security\")");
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
                                yc4.g(e, true);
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
                                launchActivity2.q1 = new cf2(botWebViewContainer$WebViewProxy, (byte) 9);
                                launchActivity2.startActivityForResult(Intent.createChooser(intent, sc6.M0(2131745179, null)), 521);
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
                                        File A = tc4.A(4);
                                        StringBuilder sb3 = new StringBuilder();
                                        sb3.append(tc4.r(str14 == null ? "file" : str14));
                                        sb3.append(b3 > 0 ? me4.n(b3, " (", ")") : "");
                                        file = new File(A, sb3.toString());
                                        b3++;
                                    } else {
                                        try {
                                            FileOutputStream fileOutputStream = new FileOutputStream(file);
                                            fileOutputStream.write(bArr);
                                            fileOutputStream.close();
                                        } catch (Exception e5) {
                                            yc4.g(e5, true);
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
                                            yc4.g(e6, true);
                                        }
                                    }
                                }
                            } else {
                                intent2.setType("text/plain");
                            }
                            launchActivity2.q1 = new cf2(botWebViewContainer$WebViewProxy, (byte) 9);
                            launchActivity2.startActivityForResult(Intent.createChooser(intent2, sc6.M0(2131745179, null)), 521);
                        }
                    }
                }
                break;
            case 11:
                x71 x71Var = (x71) obj5;
                d71 d71Var = (d71) obj4;
                TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = (TLRPC.TL_documentAttributeAudio) obj3;
                d71Var.e.b = false;
                tL_documentAttributeAudio.title = (String) obj2;
                tL_documentAttributeAudio.performer = (String) obj;
                mlc mlcVar = x71Var.n;
                for (int i5 = 0; i5 < mlcVar.getViewPages().length; i5++) {
                    l99 a = x71Var.a(mlcVar.getViewPages()[i5]);
                    if (a != null && ((j71) a.getAdapter()).d == 3) {
                        j71 j71Var = (j71) a.getAdapter();
                        int i6 = 0;
                        while (true) {
                            if (i6 >= j71Var.e.size()) {
                                break;
                            } else if (((q71) j71Var.e.get(i6)).d == d71Var) {
                                j71Var.g(i6);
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
                xe1 xe1Var = (xe1) obj5;
                String str16 = (String) obj4;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj;
                TLObject tLObject6 = (TLObject) obj3;
                TL_account.checkUsername checkusername = (TL_account.checkUsername) obj2;
                xe1Var.e = 0;
                String str17 = xe1Var.f;
                if (str17 != null && str17.equals(str16)) {
                    if (tL_error6 != null || !(tLObject6 instanceof TLRPC.TL_boolTrue)) {
                        if (xe1Var.H != null) {
                            if (tL_error6 != null && "USERNAME_INVALID".equals(tL_error6.text) && checkusername.username.length() == 4) {
                                xe1Var.H.setText(sc6.M0(2131743301, null));
                                ve1 ve1Var = xe1Var.H;
                                int i7 = pqb.p7;
                                ve1Var.setTag(Integer.valueOf(i7));
                                nrb.X(xe1Var.H, i7, null);
                            } else if (tL_error6 == null || !"USERNAME_PURCHASE_AVAILABLE".equals(tL_error6.text)) {
                                xe1Var.H.setText(sc6.M0(2131743305, null));
                                ve1 ve1Var2 = xe1Var.H;
                                int i8 = pqb.p7;
                                ve1Var2.setTag(Integer.valueOf(i8));
                                nrb.X(xe1Var.H, i8, null);
                            } else {
                                int length = checkusername.username.length();
                                ve1 ve1Var3 = xe1Var.H;
                                if (length == 4) {
                                    ve1Var3.setText(sc6.M0(2131743300, null));
                                } else {
                                    ve1Var3.setText(sc6.M0(2131743304, null));
                                }
                                ve1 ve1Var4 = xe1Var.H;
                                int i9 = pqb.F6;
                                ve1Var4.setTag(Integer.valueOf(i9));
                                nrb.X(xe1Var.H, i9, null);
                            }
                            we1 we1Var = xe1Var.G;
                            if (we1Var != null) {
                                int i10 = we1.f;
                                we1Var.a();
                                break;
                            }
                        }
                    } else {
                        ve1 ve1Var5 = xe1Var.H;
                        if (ve1Var5 != null) {
                            ve1Var5.setText(sc6.a0("UsernameAvailable", null, 2131743314, str16));
                            ve1 ve1Var6 = xe1Var.H;
                            int i11 = pqb.w6;
                            ve1Var6.setTag(Integer.valueOf(i11));
                            nrb.X(xe1Var.H, i11, null);
                            we1 we1Var2 = xe1Var.G;
                            if (we1Var2 != null) {
                                int i12 = we1.f;
                                we1Var2.a();
                                break;
                            }
                        }
                    }
                }
                break;
            case 14:
                TLRPC.TL_messages_exportedChatInvite tL_messages_exportedChatInvite = (TLRPC.TL_messages_exportedChatInvite) obj3;
                boolean[] zArr2 = (boolean[]) obj2;
                hd hdVar3 = (hd) obj;
                yf1 yf1Var = ((tf1) obj5).a.n;
                yf1Var.C0 = false;
                yf1Var.A0.put(((TLRPC.TL_chatInviteExported) obj4).link, tL_messages_exportedChatInvite == null ? 0 : tL_messages_exportedChatInvite);
                if (!zArr2[0]) {
                    hdVar3.dismiss();
                    if (tL_messages_exportedChatInvite != null) {
                        yf1Var.d1(tL_messages_exportedChatInvite, yf1Var.B0);
                        break;
                    } else {
                        ks2.v(null, 2131748659, e31.b0(yf1Var), R.raw.linkbroken, 36);
                        break;
                    }
                }
                break;
            case 15:
                yh1 yh1Var = (yh1) obj5;
                boolean[] zArr3 = (boolean[]) obj4;
                int[] iArr = (int[]) obj3;
                int[] iArr2 = (int[]) obj2;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) obj;
                yh1Var.getClass();
                if (!zArr3[0] && (i = iArr[0]) < iArr2[0]) {
                    if (tL_error7 != null) {
                        zArr3[0] = true;
                        if ("BOOSTS_REQUIRED".equals(tL_error7.text)) {
                            yh1Var.getMessagesController().G0().b(yh1Var.a, yh1Var.c, new ch1(yh1Var, b2));
                            break;
                        } else {
                            yh1Var.Q.setLoading(false);
                            e31.b0(yh1Var).Q(R.raw.error, 36, sc6.a0(null, null, 2131743525, tL_error7.text)).j();
                            break;
                        }
                    } else {
                        int i13 = i + 1;
                        iArr[0] = i13;
                        if (i13 == iArr2[0]) {
                            yh1Var.finishFragment();
                            e eVar = yh1Var.m0;
                            if (eVar != null) {
                                if (eVar instanceof m92) {
                                    ((m92) eVar).r0();
                                }
                                ks2.v(null, yh1Var.d ? 2131749244 : 2131752426, e31.b0(yh1Var.m0), R.raw.contact_check, 36);
                                yh1Var.m0 = null;
                            }
                            yh1Var.Q.setLoading(false);
                            break;
                        }
                    }
                }
                break;
            case 16:
                ii1 ii1Var = (ii1) obj5;
                String str18 = (String) obj4;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) obj;
                TLObject tLObject7 = (TLObject) obj3;
                TLRPC.TL_channels_checkUsername tL_channels_checkUsername = (TLRPC.TL_channels_checkUsername) obj2;
                ii1Var.Y = 0;
                String str19 = ii1Var.Z;
                if (str19 != null && str19.equals(str18)) {
                    if (tL_error8 == null) {
                        if (tLObject7 instanceof TLRPC.TL_boolTrue) {
                            ii1Var.W.setText(sc6.a0("LinkAvailable", null, 2131748670, str18));
                            ve1 ve1Var7 = ii1Var.W;
                            int i14 = pqb.w6;
                            ve1Var7.setTag(Integer.valueOf(i14));
                            nrb.X(ii1Var.W, i14, null);
                            ii1Var.b0 = true;
                            break;
                        }
                    } else if ("USERNAME_INVALID".equals(tL_error8.text) && tL_channels_checkUsername.username.length() == 4) {
                        ii1Var.W.setText(sc6.M0(2131743301, null));
                        nrb.X(ii1Var.W, pqb.p7, null);
                        ii1Var.b0 = false;
                        break;
                    }
                    if (tL_error8 != null) {
                        if ("USERNAME_PURCHASE_AVAILABLE".equals(tL_error8.text)) {
                            int length2 = tL_channels_checkUsername.username.length();
                            ve1 ve1Var8 = ii1Var.W;
                            if (length2 == 4) {
                                ve1Var8.setText(sc6.M0(2131743300, null));
                            } else {
                                ve1Var8.setText(sc6.M0(2131743304, null));
                            }
                            nrb.X(ii1Var.W, pqb.F6, null);
                        } else if ("CHANNELS_ADMIN_PUBLIC_TOO_MUCH".equals(tL_error8.text)) {
                            nrb.X(ii1Var.W, pqb.p7, null);
                            ii1Var.l0 = false;
                            ii1Var.j0();
                        }
                        ii1Var.b0 = false;
                    }
                    nrb.X(ii1Var.W, pqb.p7, null);
                    ii1Var.W.setText(sc6.M0(2131748658, null));
                    ii1Var.b0 = false;
                }
                break;
            case 17:
                ((cv1) obj5).f9((View) obj4, (boolean[]) obj3, (m8) obj2, (View) obj);
                break;
            case 18:
                cv1 cv1Var = (cv1) obj5;
                boolean[] zArr4 = (boolean[]) obj4;
                boolean[] zArr5 = (boolean[]) obj3;
                ImageView imageView2 = (ImageView) obj2;
                ImageView imageView3 = (ImageView) obj;
                if (!zArr4[0]) {
                    zArr4[0] = true;
                    long[] jArr = {-1};
                    co1 co1Var = new co1(jArr, zArr5, imageView2, imageView3, (byte) 1);
                    TLRPC.TL_messages_rateTranscribedAudio tL_messages_rateTranscribedAudio = new TLRPC.TL_messages_rateTranscribedAudio();
                    tL_messages_rateTranscribedAudio.msg_id = cv1Var.v5.e1();
                    tL_messages_rateTranscribedAudio.peer = cv1Var.getMessagesController().m1(cv1Var.v5.k.peer_id);
                    tL_messages_rateTranscribedAudio.transcription_id = cv1Var.v5.k.voiceTranscriptionId;
                    tL_messages_rateTranscribedAudio.good = zArr5[0];
                    cv1Var.getConnectionsManager().sendRequest(tL_messages_rateTranscribedAudio, new fn0((Object) cv1Var, (Object) co1Var, (Object) jArr, (byte) 17));
                    gl.e3(co1Var, 150L);
                    break;
                }
                break;
            case 19:
                mu1 mu1Var = (mu1) obj5;
                hd[] hdVarArr = (hd[]) obj3;
                y57 y57Var = (y57) obj2;
                o1 o1Var = (o1) obj;
                cv1 cv1Var2 = mu1Var.a;
                if (((TLRPC.Message) obj4).suggested_post.schedule_date == 0) {
                    hdVarArr[0].setOnDismissListener(null);
                    nx0 nx0Var = (nx0) ij.Q(cv1Var2.getParentActivity(), 0L, new i01((Object) mu1Var, (Object) y57Var, (byte) 18), cv1Var2.getResourceProvider(), 1).b;
                    nx0Var.show();
                    nx0Var.setOnDismissListener(o1Var);
                    break;
                } else {
                    cv1Var2.getMessagesController().t(y57Var.k.id, 0, fg3.n(y57Var.k.peer_id), null, false);
                    break;
                }
            case 20:
                c cVar2 = (c) obj5;
                FrameLayout frameLayout = (FrameLayout) obj4;
                hy1 hy1Var = (hy1) obj3;
                ChatActivityEnterView chatActivityEnterView = cVar2.a;
                int i15 = ChatActivityEnterView.X7;
                ln3 D0 = chatActivityEnterView.D0();
                dy1 dy1Var = new dy1(cVar2, frameLayout, b2);
                cf2 cf2Var = new cf2((ak9) obj2, (byte) 16);
                lj1 lj1Var = new lj1((eqc) obj, frameLayout, (byte) 29);
                D0.n();
                Context context3 = D0.h;
                kqb kqbVar = D0.n;
                ww4 ww4Var = new ww4(context3, hy1Var, kqbVar, dy1Var);
                int[] iArr3 = new int[2];
                hy1Var.getLocationInWindow(iArr3);
                ww4Var.c0 = iArr3[1] > gl.q.y / 2;
                ww4Var.a0 = true;
                ww4Var.M = gl.M(220.0f);
                ww4Var.L = pqb.p1(0.74f, pqb.v0(pqb.d6, kqbVar));
                ww4Var.n = gl.M(292.0f);
                int v0 = pqb.v0(pqb.G6, kqbVar);
                ArrayList N = D0.N();
                int size = N.size();
                while (i2 < size) {
                    Object obj6 = N.get(i2);
                    i2++;
                    mm3 mm3Var = (mm3) obj6;
                    ww4Var.a(new kn3(D0.h, mm3Var, v0, D0.f.a.R, false), 44, new fe3(cf2Var, mm3Var, (byte) 19));
                }
                ww4Var.setFocusableInTouchMode(true);
                ww4Var.setOnKeyListener(new ey1(ww4Var, (byte) 3));
                ww4Var.R = lj1Var;
                frameLayout.addView(ww4Var, new FrameLayout.LayoutParams(-1, -1));
                ww4Var.requestFocus();
                ww4Var.g();
                break;
            case 21:
                c cVar3 = (c) obj5;
                nqc nqcVar = (nqc) obj4;
                gqc gqcVar = (gqc) obj2;
                pqc pqcVar = (pqc) obj;
                ChatActivityEnterView chatActivityEnterView2 = cVar3.a;
                bg8 Z5 = chatActivityEnterView2.E3.Z5(nqcVar, (kp9) obj3);
                if (Z5 == null) {
                    gl.C2(nqcVar);
                    break;
                } else {
                    int J0 = chatActivityEnterView2.J0(pqb.E8);
                    ArrayList N2 = chatActivityEnterView2.D0().N();
                    int size2 = N2.size();
                    int i16 = 0;
                    while (i16 < size2) {
                        Object obj7 = N2.get(i16);
                        i16++;
                        mm3 mm3Var2 = (mm3) obj7;
                        Z5.e(new kn3(chatActivityEnterView2.getContext(), mm3Var2, J0, chatActivityEnterView2.R, false), 48, new gy1(gqcVar, mm3Var2, b3));
                    }
                    Z5.J = new gy1(cVar3, nqcVar, b2);
                    chatActivityEnterView2.t1 = true;
                    ChatActivityEnterView.RecordCircle recordCircle = chatActivityEnterView2.C2;
                    if (recordCircle != null) {
                        recordCircle.invalidate();
                    }
                    Objects.requireNonNull(pqcVar);
                    Z5.K = new cf2(pqcVar, (byte) 17);
                    int[] iArr4 = new int[2];
                    chatActivityEnterView2.getLocationInWindow(iArr4);
                    Z5.F = iArr4[1];
                    Z5.H = gl.M(316.0f);
                    Z5.j();
                    break;
                }
            case 22:
                ba2 ba2Var = (ba2) obj5;
                String str20 = (String) obj4;
                TLRPC.TL_error tL_error9 = (TLRPC.TL_error) obj;
                TLObject tLObject8 = (TLObject) obj3;
                TLRPC.TL_channels_checkUsername tL_channels_checkUsername2 = (TLRPC.TL_channels_checkUsername) obj2;
                ba2Var.i0 = 0;
                String str21 = ba2Var.j0;
                if (str21 != null && str21.equals(str20)) {
                    if (tL_error9 == null) {
                        if (tLObject8 instanceof TLRPC.TL_boolTrue) {
                            ba2Var.h.setText(sc6.a0("LinkAvailable", null, 2131748670, str20));
                            ba2Var.h.setTextColorByKey(pqb.w6);
                            ba2Var.l0 = true;
                            break;
                        }
                    } else if ("USERNAME_INVALID".equals(tL_error9.text) && tL_channels_checkUsername2.username.length() == 4) {
                        ba2Var.h.setText(sc6.M0(2131743301, null));
                        nrb.X(ba2Var.h.getTextView(), pqb.p7, null);
                        ba2Var.l0 = false;
                        break;
                    }
                    if (tL_error9 != null) {
                        if ("USERNAME_PURCHASE_AVAILABLE".equals(tL_error9.text)) {
                            int length3 = tL_channels_checkUsername2.username.length();
                            v92 v92Var = ba2Var.h;
                            if (length3 == 4) {
                                v92Var.setText(sc6.M0(2131743300, null));
                            } else {
                                v92Var.setText(sc6.M0(2131743304, null));
                            }
                            nrb.X(ba2Var.h.getTextView(), pqb.F6, null);
                        } else if ("CHANNELS_ADMIN_PUBLIC_TOO_MUCH".equals(tL_error9.text)) {
                            ba2Var.d0 = false;
                            ba2Var.d0();
                        }
                        ba2Var.l0 = false;
                    }
                    ba2Var.h.setText(sc6.M0(2131748658, null));
                    ba2Var.h.setTextColorByKey(pqb.p7);
                    ba2Var.l0 = false;
                }
                break;
            case 23:
                ((yd2) obj5).j0((TLRPC.TL_error) obj, (TLRPC.TL_inputCheckPasswordSRP) obj4, (TwoStepVerificationActivity) obj3, (TLRPC.TL_channels_editCreator) obj2);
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
                ((dk3) obj5).o4((TLObject) obj4, (TLRPC.UserFull) obj3, (TL_account.TL_birthday) obj2, (TLRPC.TL_error) obj);
                break;
            case 28:
                d();
                break;
            default:
                lx4 lx4Var = (lx4) obj5;
                m01 m01Var = (m01) obj4;
                hd hdVar4 = (hd) obj3;
                TLRPC.Updates updates = (TLRPC.Updates) obj2;
                TLRPC.TL_error tL_error10 = (TLRPC.TL_error) obj;
                vta vtaVar = lx4Var.D1;
                if (vtaVar != null) {
                    vtaVar.run();
                }
                m01Var.c(false);
                hdVar4.dismiss();
                lx4Var.dismiss();
                e S = LaunchActivity.S();
                if (S != null) {
                    if (updates != null) {
                        w21 I = e31.b0(S).I(R.raw.forward, sc6.M0(2131749637, null), gl.T2(sc6.a0(null, null, 2131749638, lx4Var.n1, fg3.s(lx4Var.o1))));
                        I.u = true;
                        I.j();
                        break;
                    } else {
                        e31.b0(S).g0(tL_error10, false);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ tb7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.c = obj5;
    }

    public /* synthetic */ tb7(Object obj, TLRPC.TL_error tL_error, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = tL_error;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    public /* synthetic */ tb7(TLObject tLObject, ce7 ce7Var, ku0 ku0Var, nm0 nm0Var, TLRPC.TL_error tL_error) {
        this.a = (byte) 4;
        this.d = tLObject;
        this.b = ce7Var;
        this.e = ku0Var;
        this.f = nm0Var;
        this.c = tL_error;
    }

    public /* synthetic */ tb7(TLRPC.TL_error tL_error, gfc gfcVar, TLObject tLObject, ce7 ce7Var, gfc gfcVar2, byte b) {
        this.a = b;
        this.c = tL_error;
        this.d = gfcVar;
        this.e = tLObject;
        this.b = ce7Var;
        this.f = gfcVar2;
    }

    public /* synthetic */ tb7(e eVar, String str, TLRPC.TL_error tL_error, TLObject tLObject, TLObject tLObject2, byte b) {
        this.a = b;
        this.b = eVar;
        this.d = str;
        this.c = tL_error;
        this.e = tLObject;
        this.f = tLObject2;
    }
}
