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
import java.io.Serializable;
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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class nm7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ nm7(nx0 nx0Var, TLObject tLObject, String[] strArr, TLRPC.TL_error tL_error, ee eeVar) {
        this.a = (byte) 8;
        this.b = nx0Var;
        this.d = tLObject;
        this.e = strArr;
        this.c = tL_error;
        this.f = eeVar;
    }

    private final void a() {
        ki2 ki2Var = (ki2) this.b;
        TL_account.Tl_chatThemes tl_chatThemes = (TL_account.Tl_chatThemes) this.c;
        ArrayList arrayList = (ArrayList) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        vh2 vh2Var = (vh2) this.f;
        ji2 ji2Var = ki2Var.f;
        ji2Var.e = tl_chatThemes.next_offset;
        ji2Var.a = tl_chatThemes.hash;
        ji2Var.b = System.currentTimeMillis();
        ArrayList arrayList3 = (ArrayList) ji2Var.d;
        if (arrayList3 == null) {
            ji2Var.d = new ArrayList(arrayList);
        } else {
            arrayList3.addAll(arrayList);
        }
        if (TextUtils.isEmpty(tl_chatThemes.next_offset)) {
            ji2Var.c = true;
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
            a54 a54Var = (a54) obj;
            HashMap hashMap = ki2Var.e;
            r7c r7cVar = a54Var.c;
            if (r7cVar != null && (str = r7cVar.b) == null) {
                str = r7cVar.a;
            }
            hashMap.put(str, a54Var);
        }
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj2 = arrayList2.get(i);
            i++;
            TLRPC.TL_chatThemeUniqueGift tL_chatThemeUniqueGift = (TLRPC.TL_chatThemeUniqueGift) obj2;
            ki2Var.r(gl3.n(tL_chatThemeUniqueGift.gift.theme_peer), tL_chatThemeUniqueGift.gift.slug);
        }
        vh2Var.onComplete(null);
    }

    private final void b() {
        lj2 lj2Var = (lj2) this.b;
        ArrayList arrayList = (ArrayList) this.c;
        cu6 cu6Var = (cu6) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        ArrayList arrayList3 = (ArrayList) this.f;
        ica icaVar = lj2Var.h;
        mj2 mj2Var = lj2Var.H;
        if (mj2Var.r1) {
            lj2Var.s = false;
            lj2Var.d = arrayList;
            lj2Var.e = cu6Var;
            lj2Var.f = arrayList2;
            icaVar.f(arrayList, null);
            if (!dg2.T(mj2Var.n)) {
                ArrayList arrayList4 = icaVar.g;
                arrayList4.clear();
                arrayList4.addAll(arrayList3);
            }
            int i = lj2Var.r;
            lj2Var.f();
            if (lj2Var.r > i) {
                mj2Var.K0(i);
            }
            if (icaVar.e() || lj2Var.r != 0) {
                return;
            }
            mj2Var.b.e(false, true);
        }
    }

    private final void c() {
        n03 n03Var = (n03) this.b;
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
                    TLRPC.TL_messages_stickerSet n0 = l47.d0(n03Var.r).n0(tL_inputStickerSetID, true);
                    if (n0 == null || n0.documents.size() < 120) {
                        arrayList.add(stickerSetCovered2);
                    }
                }
            }
            if (tL_messages_myStickers.sets.size() == tL_messages_getMyStickers.limit) {
                tL_messages_getMyStickers.offset_id = ((TLRPC.StickerSetCovered) y40.g(1, tL_messages_myStickers.sets)).set.id;
                ConnectionsManager.getInstance(n03Var.r).sendRequest(tL_messages_getMyStickers, new ep0((Object) n03Var, (Object) arrayList, (Object) tL_messages_getMyStickers, (byte) 20));
            }
        }
    }

    private final void d() {
        bf4 bf4Var = (bf4) this.b;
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
            af4 af4Var = (af4) arrayList.get(i4);
            Integer num2 = tL_getFactCheck.msg_id.get(i4);
            num2.getClass();
            TLRPC.TL_factCheck tL_factCheck = (TLRPC.TL_factCheck) hashMap2.get(num2);
            yvc yvcVar = (yvc) hashMap.get(af4Var);
            if (tL_factCheck != null && !tL_factCheck.need_check && yvcVar != null) {
                yvcVar.a(tL_factCheck);
                i3++;
                bf4Var.d.remove(af4Var);
            }
        }
        if (i3 > 0) {
            v18.f(bf4Var.a).k(v18.E3, new Object[0]);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:258:0x06bd  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x06c4  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x06d2  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x06f2  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x078e  */
    /* JADX WARN: Type inference failed for: r0v149, types: [java.io.Serializable, java.lang.Object, long[]] */
    /* JADX WARN: Type inference failed for: r14v4, types: [int] */
    /* JADX WARN: Type inference failed for: r2v10, types: [org.telegram.ui.ActionBar.AlertDialog$Builder] */
    /* JADX WARN: Type inference failed for: r3v13, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r4v26, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r5v5, types: [android.view.View, java.lang.Object, ko] */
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
                ek.c0(((ep7) obj5).currentAccount, (TLRPC.TL_error) obj, (e) obj4, (TLRPC.TL_channels_updateUsername) obj3, new Object[0]);
                ((Runnable) obj2).run();
                break;
            case 1:
                ep7 ep7Var = (ep7) obj5;
                TLRPC.User user = (TLRPC.User) obj4;
                TLRPC.Chat chat = (TLRPC.Chat) obj3;
                qo7 qo7Var = (qo7) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                e Q = LaunchActivity.Q();
                if (Q != null && Q.getParentActivity() != null) {
                    ig6 ig6Var = new ig6(11, ep7Var.currentAccount, null, Q.getParentActivity(), Q);
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(user);
                    ig6Var.o1(chat, arrayList, null, null, null);
                    ig6Var.show();
                }
                qo7Var.b(tL_error);
                break;
            case 2:
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj;
                x0 x0Var = (x0) obj4;
                TLObject tLObject = (TLObject) obj3;
                ep7 ep7Var2 = (ep7) obj5;
                sd sdVar = (sd) obj2;
                if (tL_error2 != null) {
                    x0Var.a(tL_error2);
                    break;
                } else if (tLObject instanceof TL_stories.TL_premium_myBoosts) {
                    TL_stories.TL_premium_myBoosts tL_premium_myBoosts = (TL_stories.TL_premium_myBoosts) tLObject;
                    ep7Var2.k4(tL_premium_myBoosts.users, false);
                    ep7Var2.d4(tL_premium_myBoosts.chats, false);
                    sdVar.a(tL_premium_myBoosts);
                    break;
                }
                break;
            case 3:
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj;
                yvc yvcVar = (yvc) obj4;
                TLObject tLObject2 = (TLObject) obj3;
                ep7 ep7Var3 = (ep7) obj5;
                yvc yvcVar2 = (yvc) obj2;
                if (tL_error3 != null) {
                    yvcVar.a(tL_error3);
                    break;
                } else if (tLObject2 instanceof TL_stories.TL_premium_myBoosts) {
                    TL_stories.TL_premium_myBoosts tL_premium_myBoosts2 = (TL_stories.TL_premium_myBoosts) tLObject2;
                    ep7Var3.k4(tL_premium_myBoosts2.users, false);
                    ep7Var3.d4(tL_premium_myBoosts2.chats, false);
                    yvcVar2.a(tL_premium_myBoosts2);
                    break;
                }
                break;
            case 4:
                TLObject tLObject3 = (TLObject) obj4;
                ep7 ep7Var4 = (ep7) obj5;
                hw0 hw0Var = (hw0) obj3;
                no0 no0Var = (no0) obj2;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj;
                if (tLObject3 instanceof TLRPC.TL_payments_checkedGiftCode) {
                    TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode = (TLRPC.TL_payments_checkedGiftCode) tLObject3;
                    ep7Var4.d4(tL_payments_checkedGiftCode.chats, false);
                    ep7Var4.k4(tL_payments_checkedGiftCode.users, false);
                    hw0Var.a(tL_payments_checkedGiftCode);
                }
                no0Var.a(tL_error4);
                break;
            case 5:
                nx0 nx0Var = (nx0) obj5;
                String str4 = (String) obj4;
                TLRPC.TL_inputInvoiceSlug tL_inputInvoiceSlug = (TLRPC.TL_inputInvoiceSlug) obj3;
                TLObject tLObject4 = (TLObject) obj2;
                if (((TLRPC.TL_error) obj) != null) {
                    nx0Var.D(str4, "failed", false);
                    break;
                } else {
                    nx0Var.c.n(tL_inputInvoiceSlug, str4, tLObject4);
                    break;
                }
            case 6:
                nx0 nx0Var2 = (nx0) obj5;
                kx0 kx0Var = (kx0) obj4;
                String str5 = (String) obj3;
                String str6 = (String) obj2;
                if (((TLObject) obj) instanceof TLRPC.TL_boolTrue) {
                    Context context = nx0Var2.getContext();
                    String r = muc.r(nx0Var2.b0);
                    final hw0 hw0Var2 = new hw0((Object) nx0Var2, (Object) kx0Var, (Object) str5, (Object) str6, (byte) 1);
                    HashMap hashMap = lr0.g;
                    ?? alertDialog$Builder = new AlertDialog$Builder(context);
                    String M0 = on6.M0(2131753082, null);
                    ee eeVar = alertDialog$Builder.a;
                    eeVar.V = M0;
                    eeVar.X = cm.V2(on6.a0(null, null, 2131753083, r));
                    ?? linearLayout = new LinearLayout(context);
                    linearLayout.setPadding(cm.M(22.0f), 0, cm.M(22.0f), 0);
                    linearLayout.setOrientation(0);
                    ImageView imageView = new ImageView(context);
                    imageView.setScaleType(ImageView.ScaleType.CENTER);
                    int M = cm.M(44.0f);
                    int i3 = j6c.xi;
                    ShapeDrawable H = j6c.H(M, j6c.v0(null, i3, false));
                    i7c M2 = m7c.M(i3);
                    imageView.setBackground(H);
                    m7c.j(imageView, H, M2, null, null);
                    imageView.setImageResource(R.drawable.msg_round_file_s);
                    linearLayout.addView(imageView, zdf.t(44, 44, 19, 0, 0, 10, 0));
                    ?? linearLayout2 = new LinearLayout(context);
                    linearLayout2.setOrientation(1);
                    TextView textView = new TextView(context);
                    textView.setTextSize(1, 15.0f);
                    textView.setTypeface(cm.o());
                    textView.setText(str6);
                    m7c.X(textView, j6c.h5, null);
                    linearLayout2.addView(textView, zdf.k(0.0f, 0.0f, 0.0f, 3.0f, -1, -2));
                    ?? koVar = new ko(context, true, true, true);
                    koVar.setTextSize(cm.M(12.0f));
                    SpannableString spannableString = new SpannableString("l");
                    xm6 xm6Var = new xm6(cm.M(55.0f), koVar);
                    int i4 = j6c.pe;
                    xm6Var.a(j6c.p1(0.35f, j6c.v0(null, i4, false)), j6c.p1(0.075f, j6c.v0(null, i4, false)));
                    spannableString.setSpan(xm6Var, 0, 1, 33);
                    koVar.setText(spannableString);
                    c cVar = new c(koVar, (byte) 16);
                    HashMap hashMap2 = lr0.h;
                    if (hashMap2.containsKey(str5)) {
                        Pair pair = (Pair) hashMap2.get(str5);
                        cVar.a((String) pair.first, (Long) pair.second);
                    } else {
                        new fr0(str5, cVar).execute(str5);
                    }
                    m7c.U(koVar, i4, null);
                    linearLayout2.addView(koVar, zdf.o(-1, 15));
                    linearLayout.addView(linearLayout2, zdf.t(-1, -2, 23, 0, 0, 0, 2));
                    alertDialog$Builder.n(linearLayout);
                    final boolean[] zArr = new boolean[1];
                    alertDialog$Builder.g(on6.M0(2131752564, null), new wd() { // from class: er0
                        @Override // wd
                        public final void p(ee eeVar2, int i5) {
                            byte b4 = b3;
                            hw0 hw0Var3 = hw0Var2;
                            boolean[] zArr2 = zArr;
                            switch (b4) {
                                case 0:
                                    if (!zArr2[0]) {
                                        hw0Var3.a(Boolean.FALSE);
                                        zArr2[0] = true;
                                        break;
                                    }
                                    break;
                                default:
                                    if (!zArr2[0]) {
                                        hw0Var3.a(Boolean.TRUE);
                                        zArr2[0] = true;
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    alertDialog$Builder.j(on6.M0(2131753084, null), new wd() { // from class: er0
                        @Override // wd
                        public final void p(ee eeVar2, int i5) {
                            byte b4 = b2;
                            hw0 hw0Var3 = hw0Var2;
                            boolean[] zArr2 = zArr;
                            switch (b4) {
                                case 0:
                                    if (!zArr2[0]) {
                                        hw0Var3.a(Boolean.FALSE);
                                        zArr2[0] = true;
                                        break;
                                    }
                                    break;
                                default:
                                    if (!zArr2[0]) {
                                        hw0Var3.a(Boolean.TRUE);
                                        zArr2[0] = true;
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    eeVar.setOnDismissListener(new cg(zArr, hw0Var2, (byte) 5));
                    eeVar.show();
                    break;
                } else {
                    nx0Var2.u(kx0Var, "file_download_requested", nx0.x("cancelled", "status"));
                    break;
                }
            case 7:
                nx0 nx0Var3 = (nx0) obj5;
                kx0 kx0Var2 = (kx0) obj4;
                String str7 = (String) obj3;
                String str8 = (String) obj2;
                if (((WebView) obj) != nx0Var3.a || !nx0Var3.m(kx0Var2)) {
                    nx0Var3.e("onBotWebMessage ignored after document change");
                    break;
                } else {
                    nx0Var3.C(nx0Var3.v0, kx0Var2, str7, str8);
                    break;
                }
                break;
            case 8:
                nx0 nx0Var4 = (nx0) obj5;
                TLObject tLObject5 = (TLObject) obj4;
                String[] strArr = (String[]) obj3;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj;
                ee eeVar2 = (ee) obj2;
                if (tLObject5 != null) {
                    strArr[0] = "allowed";
                    if (tLObject5 instanceof TLRPC.Updates) {
                        ep7.s1(nx0Var4.Q).Z3((TLRPC.Updates) tLObject5, false);
                    }
                }
                if (tL_error5 != null) {
                    nx0Var4.Y(tL_error5.text);
                }
                eeVar2.dismiss();
                break;
            case 9:
                String str9 = (String) obj;
                String str10 = (String) obj4;
                String str11 = (String) obj3;
                String str12 = (String) obj2;
                ix0 ix0Var = ((hx0) obj5).a;
                try {
                    DownloadManager.Request request = new DownloadManager.Request(Uri.parse(str9));
                    request.setMimeType(str10);
                    request.addRequestHeader("User-Agent", str11);
                    request.setDescription(on6.M0(2131742347, null));
                    request.setTitle(str12);
                    request.setNotificationVisibility(1);
                    request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, str12);
                    DownloadManager downloadManager = (DownloadManager) ix0Var.getContext().getSystemService("download");
                    if (downloadManager != null) {
                        downloadManager.enqueue(request);
                    }
                    nx0 nx0Var5 = ix0Var.U;
                    if (nx0Var5 != null) {
                        new d51(nx0Var5, nx0Var5.e).Q(R.raw.ic_download, 36, cm.V2(on6.a0(null, null, 2131742346, str12))).k(true);
                        break;
                    }
                } catch (Exception e) {
                    pj4.g(e, true);
                    return;
                }
                break;
            case 10:
                BotWebViewContainer$WebViewProxy botWebViewContainer$WebViewProxy = (BotWebViewContainer$WebViewProxy) obj5;
                String str13 = (String) obj;
                byte[] bArr = (byte[]) obj4;
                String str14 = (String) obj3;
                String str15 = (String) obj2;
                ix0 ix0Var2 = botWebViewContainer$WebViewProxy.b;
                if (botWebViewContainer$WebViewProxy.a != null) {
                    long currentTimeMillis = System.currentTimeMillis();
                    nx0 nx0Var6 = botWebViewContainer$WebViewProxy.a;
                    if (currentTimeMillis - nx0Var6.T > 10000) {
                        ix0Var2.c("window.navigator.__share__receive(\"security\")");
                        break;
                    } else {
                        nx0Var6.T = 0L;
                        Context context2 = ix0Var2.getContext();
                        Activity X = cm.X(context2);
                        if (X == null && (launchActivity = LaunchActivity.L1) != null) {
                            X = launchActivity;
                        }
                        if (context2 == null || X == null || !(X instanceof LaunchActivity) || X.isFinishing() || !ix0Var2.isAttachedToWindow()) {
                            ix0Var2.c("window.navigator.__share__receive(\"security\")");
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
                                pj4.g(e, true);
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
                                launchActivity2.t1 = new di2(botWebViewContainer$WebViewProxy, (byte) 8);
                                launchActivity2.startActivityForResult(Intent.createChooser(intent, on6.M0(2131745057, null)), 521);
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
                                        File A = kj4.A(4);
                                        StringBuilder sb3 = new StringBuilder();
                                        sb3.append(kj4.r(str14 == null ? "file" : str14));
                                        sb3.append(b3 > 0 ? nk4.p(b3, " (", ")") : "");
                                        file = new File(A, sb3.toString());
                                        b3++;
                                    } else {
                                        try {
                                            FileOutputStream fileOutputStream = new FileOutputStream(file);
                                            fileOutputStream.write(bArr);
                                            fileOutputStream.close();
                                        } catch (Exception e5) {
                                            pj4.g(e5, true);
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
                                            pj4.g(e6, true);
                                        }
                                    }
                                }
                            } else {
                                intent2.setType("text/plain");
                            }
                            launchActivity2.t1 = new di2(botWebViewContainer$WebViewProxy, (byte) 8);
                            launchActivity2.startActivityForResult(Intent.createChooser(intent2, on6.M0(2131745057, null)), 521);
                        }
                    }
                }
                break;
            case 11:
                aa1 aa1Var = (aa1) obj5;
                f91 f91Var = (f91) obj;
                TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = (TLRPC.TL_documentAttributeAudio) obj4;
                f91Var.e.b = false;
                tL_documentAttributeAudio.title = (String) obj3;
                tL_documentAttributeAudio.performer = (String) obj2;
                p3d p3dVar = aa1Var.n;
                for (int i5 = 0; i5 < p3dVar.getViewPages().length; i5++) {
                    bn9 a = aa1Var.a(p3dVar.getViewPages()[i5]);
                    if (a != null && ((l91) a.getAdapter()).d == 3) {
                        l91 l91Var = (l91) a.getAdapter();
                        int i6 = 0;
                        while (true) {
                            if (i6 >= l91Var.e.size()) {
                                break;
                            } else if (((t91) l91Var.e.get(i6)).d == f91Var) {
                                l91Var.g(i6);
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
                ch1 ch1Var = (ch1) obj5;
                String str16 = (String) obj4;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj;
                TLObject tLObject6 = (TLObject) obj3;
                TL_account.checkUsername checkusername = (TL_account.checkUsername) obj2;
                ch1Var.e = 0;
                String str17 = ch1Var.f;
                if (str17 != null && str17.equals(str16)) {
                    if (tL_error6 != null || !(tLObject6 instanceof TLRPC.TL_boolTrue)) {
                        if (ch1Var.K != null) {
                            if (tL_error6 != null && "USERNAME_INVALID".equals(tL_error6.text) && checkusername.username.length() == 4) {
                                ch1Var.K.setText(on6.M0(2131743176, null));
                                ah1 ah1Var = ch1Var.K;
                                int i7 = j6c.j7;
                                ah1Var.setTag(Integer.valueOf(i7));
                                m7c.X(ch1Var.K, i7, null);
                            } else if (tL_error6 == null || !"USERNAME_PURCHASE_AVAILABLE".equals(tL_error6.text)) {
                                ch1Var.K.setText(on6.M0(2131743180, null));
                                ah1 ah1Var2 = ch1Var.K;
                                int i8 = j6c.j7;
                                ah1Var2.setTag(Integer.valueOf(i8));
                                m7c.X(ch1Var.K, i8, null);
                            } else {
                                int length = checkusername.username.length();
                                ah1 ah1Var3 = ch1Var.K;
                                if (length == 4) {
                                    ah1Var3.setText(on6.M0(2131743175, null));
                                } else {
                                    ah1Var3.setText(on6.M0(2131743179, null));
                                }
                                ah1 ah1Var4 = ch1Var.K;
                                int i9 = j6c.z6;
                                ah1Var4.setTag(Integer.valueOf(i9));
                                m7c.X(ch1Var.K, i9, null);
                            }
                            bh1 bh1Var = ch1Var.J;
                            if (bh1Var != null) {
                                int i10 = bh1.f;
                                bh1Var.a();
                                break;
                            }
                        }
                    } else {
                        ah1 ah1Var5 = ch1Var.K;
                        if (ah1Var5 != null) {
                            ah1Var5.setText(on6.a0("UsernameAvailable", null, 2131743189, str16));
                            ah1 ah1Var6 = ch1Var.K;
                            int i11 = j6c.q6;
                            ah1Var6.setTag(Integer.valueOf(i11));
                            m7c.X(ch1Var.K, i11, null);
                            bh1 bh1Var2 = ch1Var.J;
                            if (bh1Var2 != null) {
                                int i12 = bh1.f;
                                bh1Var2.a();
                                break;
                            }
                        }
                    }
                }
                break;
            case 14:
                TLRPC.TL_messages_exportedChatInvite tL_messages_exportedChatInvite = (TLRPC.TL_messages_exportedChatInvite) obj4;
                boolean[] zArr2 = (boolean[]) obj3;
                ee eeVar3 = (ee) obj2;
                ci1 ci1Var = ((xh1) obj5).a.n;
                ci1Var.F0 = false;
                ci1Var.D0.put(((TLRPC.TL_chatInviteExported) obj).link, tL_messages_exportedChatInvite == null ? 0 : tL_messages_exportedChatInvite);
                if (!zArr2[0]) {
                    eeVar3.dismiss();
                    if (tL_messages_exportedChatInvite != null) {
                        ci1Var.m1(tL_messages_exportedChatInvite, ci1Var.E0);
                        break;
                    } else {
                        xv2.v(null, 2131748595, d51.b0(ci1Var), R.raw.linkbroken, 36);
                        break;
                    }
                }
                break;
            case 15:
                ck1 ck1Var = (ck1) obj5;
                boolean[] zArr3 = (boolean[]) obj4;
                int[] iArr = (int[]) obj3;
                int[] iArr2 = (int[]) obj2;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) obj;
                ck1Var.getClass();
                if (!zArr3[0] && (i = iArr[0]) < iArr2[0]) {
                    if (tL_error7 != null) {
                        zArr3[0] = true;
                        if ("BOOSTS_REQUIRED".equals(tL_error7.text)) {
                            ck1Var.getMessagesController().G0().b(ck1Var.a, ck1Var.c, new gj1(ck1Var, b2));
                            break;
                        } else {
                            ck1Var.T.setLoading(false);
                            d51.b0(ck1Var).Q(R.raw.error, 36, on6.a0(null, null, 2131743400, tL_error7.text)).j();
                            break;
                        }
                    } else {
                        int i13 = i + 1;
                        iArr[0] = i13;
                        if (i13 == iArr2[0]) {
                            ck1Var.finishFragment();
                            e eVar = ck1Var.p0;
                            if (eVar != null) {
                                if (eVar instanceof ic2) {
                                    ((ic2) eVar).B0();
                                }
                                xv2.v(null, ck1Var.d ? 2131749183 : 2131752428, d51.b0(ck1Var.p0), R.raw.contact_check, 36);
                                ck1Var.p0 = null;
                            }
                            ck1Var.T.setLoading(false);
                            break;
                        }
                    }
                }
                break;
            case 16:
                mk1 mk1Var = (mk1) obj5;
                String str18 = (String) obj4;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) obj;
                TLObject tLObject7 = (TLObject) obj3;
                TLRPC.TL_channels_checkUsername tL_channels_checkUsername = (TLRPC.TL_channels_checkUsername) obj2;
                mk1Var.a0 = 0;
                String str19 = mk1Var.b0;
                if (str19 != null && str19.equals(str18)) {
                    if (tL_error8 == null) {
                        if (tLObject7 instanceof TLRPC.TL_boolTrue) {
                            mk1Var.Y.setText(on6.a0("LinkAvailable", null, 2131748606, str18));
                            ah1 ah1Var7 = mk1Var.Y;
                            int i14 = j6c.q6;
                            ah1Var7.setTag(Integer.valueOf(i14));
                            m7c.X(mk1Var.Y, i14, null);
                            mk1Var.d0 = true;
                            break;
                        }
                    } else if ("USERNAME_INVALID".equals(tL_error8.text) && tL_channels_checkUsername.username.length() == 4) {
                        mk1Var.Y.setText(on6.M0(2131743176, null));
                        m7c.X(mk1Var.Y, j6c.j7, null);
                        mk1Var.d0 = false;
                        break;
                    }
                    if (tL_error8 != null) {
                        if ("USERNAME_PURCHASE_AVAILABLE".equals(tL_error8.text)) {
                            int length2 = tL_channels_checkUsername.username.length();
                            ah1 ah1Var8 = mk1Var.Y;
                            if (length2 == 4) {
                                ah1Var8.setText(on6.M0(2131743175, null));
                            } else {
                                ah1Var8.setText(on6.M0(2131743179, null));
                            }
                            m7c.X(mk1Var.Y, j6c.z6, null);
                        } else if ("CHANNELS_ADMIN_PUBLIC_TOO_MUCH".equals(tL_error8.text)) {
                            m7c.X(mk1Var.Y, j6c.j7, null);
                            mk1Var.n0 = false;
                            mk1Var.r0();
                        }
                        mk1Var.d0 = false;
                    }
                    m7c.X(mk1Var.Y, j6c.j7, null);
                    mk1Var.Y.setText(on6.M0(2131748594, null));
                    mk1Var.d0 = false;
                }
                break;
            case 17:
                ((zw1) obj5).j9((View) obj, (boolean[]) obj4, (o8) obj3, (View) obj2);
                break;
            case 18:
                zw1 zw1Var = (zw1) obj5;
                boolean[] zArr4 = (boolean[]) obj;
                boolean[] zArr5 = (boolean[]) obj4;
                ImageView imageView2 = (ImageView) obj3;
                ImageView imageView3 = (ImageView) obj2;
                if (!zArr4[0]) {
                    zArr4[0] = true;
                    ?? r0 = {-1};
                    eq1 eq1Var = new eq1((Serializable) r0, zArr5, (Object) imageView2, (Object) imageView3, (byte) 1);
                    TLRPC.TL_messages_rateTranscribedAudio tL_messages_rateTranscribedAudio = new TLRPC.TL_messages_rateTranscribedAudio();
                    tL_messages_rateTranscribedAudio.msg_id = zw1Var.y5.f1();
                    tL_messages_rateTranscribedAudio.peer = zw1Var.getMessagesController().m1(zw1Var.y5.k.peer_id);
                    tL_messages_rateTranscribedAudio.transcription_id = zw1Var.y5.k.voiceTranscriptionId;
                    tL_messages_rateTranscribedAudio.good = zArr5[0];
                    zw1Var.getConnectionsManager().sendRequest(tL_messages_rateTranscribedAudio, new ep0((Object) zw1Var, (Object) eq1Var, (Object) r0, (byte) 17));
                    cm.g3(eq1Var, 150L);
                    break;
                }
                break;
            case 19:
                jw1 jw1Var = (jw1) obj5;
                ee[] eeVarArr = (ee[]) obj4;
                ug7 ug7Var = (ug7) obj3;
                n1 n1Var = (n1) obj2;
                zw1 zw1Var2 = jw1Var.a;
                if (((TLRPC.Message) obj).suggested_post.schedule_date == 0) {
                    eeVarArr[0].setOnDismissListener(null);
                    jz0 jz0Var = (jz0) ek.Q(zw1Var2.getParentActivity(), 0L, new g21((Object) jw1Var, (Object) ug7Var, (byte) 18), zw1Var2.getResourceProvider(), 1).b;
                    jz0Var.show();
                    jz0Var.setOnDismissListener(n1Var);
                    break;
                } else {
                    zw1Var2.getMessagesController().t(ug7Var.k.id, 0, gl3.n(ug7Var.k.peer_id), null, false);
                    break;
                }
            case 20:
                c cVar2 = (c) obj5;
                FrameLayout frameLayout = (FrameLayout) obj;
                j02 j02Var = (j02) obj4;
                ChatActivityEnterView chatActivityEnterView = cVar2.a;
                float f = ChatActivityEnterView.j9;
                ns3 E0 = chatActivityEnterView.E0();
                f02 f02Var = new f02(cVar2, frameLayout, b2);
                di2 di2Var = new di2((nx9) obj3, (byte) 17);
                e02 e02Var = new e02((j8d) obj2, frameLayout, b2);
                E0.l();
                Context context3 = E0.h;
                f6c f6cVar = E0.n;
                s55 s55Var = new s55(context3, j02Var, f6cVar, f02Var);
                int[] iArr3 = new int[2];
                j02Var.getLocationInWindow(iArr3);
                s55Var.f0 = iArr3[1] > cm.q.y / 2;
                s55Var.d0 = true;
                s55Var.P = cm.M(220.0f);
                s55Var.O = j6c.p1(0.74f, j6c.u0(j6c.X5, f6cVar));
                s55Var.n = cm.M(292.0f);
                int u0 = j6c.u0(j6c.A6, f6cVar);
                ArrayList N = E0.N();
                int size = N.size();
                while (i2 < size) {
                    Object obj6 = N.get(i2);
                    i2++;
                    jr3 jr3Var = (jr3) obj6;
                    s55Var.a(new ms3(E0.h, jr3Var, u0, E0.f.a.U, false), 44, new gj3(di2Var, jr3Var, (byte) 19));
                }
                s55Var.setFocusableInTouchMode(true);
                s55Var.setOnKeyListener(new g02(s55Var, (byte) 3));
                s55Var.U = e02Var;
                frameLayout.addView(s55Var, new FrameLayout.LayoutParams(-1, -1));
                s55Var.requestFocus();
                s55Var.g();
                break;
            case 21:
                c cVar3 = (c) obj5;
                t8d t8dVar = (t8d) obj;
                l8d l8dVar = (l8d) obj3;
                v8d v8dVar = (v8d) obj2;
                ChatActivityEnterView chatActivityEnterView2 = cVar3.a;
                mt8 g6 = chatActivityEnterView2.H3.g6(t8dVar, (y2a) obj4);
                if (g6 == null) {
                    cm.E2(t8dVar);
                    break;
                } else {
                    int L0 = chatActivityEnterView2.L0(j6c.y8);
                    ArrayList N2 = chatActivityEnterView2.E0().N();
                    int size2 = N2.size();
                    int i15 = 0;
                    while (i15 < size2) {
                        Object obj7 = N2.get(i15);
                        i15++;
                        jr3 jr3Var2 = (jr3) obj7;
                        g6.d(new ms3(chatActivityEnterView2.getContext(), jr3Var2, L0, chatActivityEnterView2.U, false), 48, new bl1(l8dVar, jr3Var2, (byte) 29));
                    }
                    g6.M = new e02(cVar3, t8dVar, b3);
                    chatActivityEnterView2.w1 = true;
                    ChatActivityEnterView.RecordCircle recordCircle = chatActivityEnterView2.F2;
                    if (recordCircle != null) {
                        recordCircle.invalidate();
                    }
                    Objects.requireNonNull(v8dVar);
                    g6.N = new di2(v8dVar, (byte) 16);
                    int[] iArr4 = new int[2];
                    chatActivityEnterView2.getLocationInWindow(iArr4);
                    g6.I = iArr4[1];
                    g6.K = cm.M(316.0f);
                    g6.m();
                    break;
                }
            case 22:
                xc2 xc2Var = (xc2) obj5;
                String str20 = (String) obj4;
                TLRPC.TL_error tL_error9 = (TLRPC.TL_error) obj;
                TLObject tLObject8 = (TLObject) obj3;
                TLRPC.TL_channels_checkUsername tL_channels_checkUsername2 = (TLRPC.TL_channels_checkUsername) obj2;
                xc2Var.l0 = 0;
                String str21 = xc2Var.m0;
                if (str21 != null && str21.equals(str20)) {
                    if (tL_error9 == null) {
                        if (tLObject8 instanceof TLRPC.TL_boolTrue) {
                            xc2Var.h.setText(on6.a0("LinkAvailable", null, 2131748606, str20));
                            xc2Var.h.setTextColorByKey(j6c.q6);
                            xc2Var.o0 = true;
                            break;
                        }
                    } else if ("USERNAME_INVALID".equals(tL_error9.text) && tL_channels_checkUsername2.username.length() == 4) {
                        xc2Var.h.setText(on6.M0(2131743176, null));
                        m7c.X(xc2Var.h.getTextView(), j6c.j7, null);
                        xc2Var.o0 = false;
                        break;
                    }
                    if (tL_error9 != null) {
                        if ("USERNAME_PURCHASE_AVAILABLE".equals(tL_error9.text)) {
                            int length3 = tL_channels_checkUsername2.username.length();
                            rc2 rc2Var = xc2Var.h;
                            if (length3 == 4) {
                                rc2Var.setText(on6.M0(2131743175, null));
                            } else {
                                rc2Var.setText(on6.M0(2131743179, null));
                            }
                            m7c.X(xc2Var.h.getTextView(), j6c.z6, null);
                        } else if ("CHANNELS_ADMIN_PUBLIC_TOO_MUCH".equals(tL_error9.text)) {
                            xc2Var.g0 = false;
                            xc2Var.m0();
                        }
                        xc2Var.o0 = false;
                    }
                    xc2Var.h.setText(on6.M0(2131748594, null));
                    xc2Var.h.setTextColorByKey(j6c.j7);
                    xc2Var.o0 = false;
                }
                break;
            case 23:
                ((ah2) obj5).s0((TLRPC.TL_error) obj, (TLRPC.TL_inputCheckPasswordSRP) obj4, (TwoStepVerificationActivity) obj3, (TLRPC.TL_channels_editCreator) obj2);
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
                ((bp3) obj5).x4((TLObject) obj4, (TLRPC.UserFull) obj3, (TL_account.TL_birthday) obj2, (TLRPC.TL_error) obj);
                break;
            case 28:
                d();
                break;
            default:
                l65 l65Var = (l65) obj5;
                k21 k21Var = (k21) obj4;
                ee eeVar4 = (ee) obj3;
                TLRPC.Updates updates = (TLRPC.Updates) obj2;
                TLRPC.TL_error tL_error10 = (TLRPC.TL_error) obj;
                u8b u8bVar = l65Var.C1;
                if (u8bVar != null) {
                    u8bVar.run();
                }
                k21Var.c(false);
                eeVar4.dismiss();
                l65Var.dismiss();
                e S = LaunchActivity.S();
                if (S != null) {
                    if (updates != null) {
                        w41 I = d51.b0(S).I(R.raw.forward, on6.M0(2131749591, null), cm.V2(on6.a0(null, null, 2131749592, l65Var.m1, gl3.s(l65Var.n1))));
                        I.u = true;
                        I.j();
                        break;
                    } else {
                        d51.b0(S).g0(tL_error10, false);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ nm7(byte b, Object obj, Object obj2, Object obj3, Object obj4, TLRPC.TL_error tL_error) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.c = tL_error;
    }

    public /* synthetic */ nm7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public /* synthetic */ nm7(CameraController cameraController, CameraSession cameraSession, Runnable runnable, SurfaceTexture surfaceTexture, Runnable runnable2) {
        this.a = (byte) 12;
        this.b = cameraController;
        this.c = cameraSession;
        this.f = runnable;
        this.d = surfaceTexture;
        this.e = runnable2;
    }

    public /* synthetic */ nm7(TLObject tLObject, ep7 ep7Var, hw0 hw0Var, no0 no0Var, TLRPC.TL_error tL_error) {
        this.a = (byte) 4;
        this.d = tLObject;
        this.b = ep7Var;
        this.e = hw0Var;
        this.f = no0Var;
        this.c = tL_error;
    }

    public /* synthetic */ nm7(TLRPC.TL_error tL_error, yvc yvcVar, TLObject tLObject, ep7 ep7Var, yvc yvcVar2, byte b) {
        this.a = b;
        this.c = tL_error;
        this.d = yvcVar;
        this.e = tLObject;
        this.b = ep7Var;
        this.f = yvcVar2;
    }

    public /* synthetic */ nm7(e eVar, String str, TLRPC.TL_error tL_error, TLObject tLObject, TLObject tLObject2, byte b) {
        this.a = b;
        this.b = eVar;
        this.d = str;
        this.c = tL_error;
        this.e = tLObject;
        this.f = tLObject2;
    }
}
