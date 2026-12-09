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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ig7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ ig7(zw0 zw0Var, TLObject tLObject, String[] strArr, TLRPC.TL_error tL_error, de deVar) {
        this.a = (byte) 8;
        this.b = zw0Var;
        this.d = tLObject;
        this.e = strArr;
        this.c = tL_error;
        this.f = deVar;
    }

    private final void a() {
        zg2 zg2Var = (zg2) this.b;
        TL_account.Tl_chatThemes tl_chatThemes = (TL_account.Tl_chatThemes) this.c;
        ArrayList arrayList = (ArrayList) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        kg2 kg2Var = (kg2) this.f;
        yg2 yg2Var = zg2Var.f;
        yg2Var.e = tl_chatThemes.next_offset;
        yg2Var.a = tl_chatThemes.hash;
        yg2Var.b = System.currentTimeMillis();
        ArrayList arrayList3 = (ArrayList) yg2Var.d;
        if (arrayList3 == null) {
            yg2Var.d = new ArrayList(arrayList);
        } else {
            arrayList3.addAll(arrayList);
        }
        if (TextUtils.isEmpty(tl_chatThemes.next_offset)) {
            yg2Var.c = true;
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
            r14 r14Var = (r14) obj;
            HashMap hashMap = zg2Var.e;
            qxb qxbVar = r14Var.c;
            if (qxbVar != null && (str = qxbVar.b) == null) {
                str = qxbVar.a;
            }
            hashMap.put(str, r14Var);
        }
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj2 = arrayList2.get(i);
            i++;
            TLRPC.TL_chatThemeUniqueGift tL_chatThemeUniqueGift = (TLRPC.TL_chatThemeUniqueGift) obj2;
            zg2Var.r(gi3.n(tL_chatThemeUniqueGift.gift.theme_peer), tL_chatThemeUniqueGift.gift.slug);
        }
        kg2Var.onComplete(null);
    }

    private final void b() {
        zh2 zh2Var = (zh2) this.b;
        ArrayList arrayList = (ArrayList) this.c;
        wn6 wn6Var = (wn6) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        ArrayList arrayList3 = (ArrayList) this.f;
        p3a p3aVar = zh2Var.h;
        ai2 ai2Var = zh2Var.E;
        if (ai2Var.o1) {
            zh2Var.s = false;
            zh2Var.d = arrayList;
            zh2Var.e = wn6Var;
            zh2Var.f = arrayList2;
            p3aVar.f(arrayList, null);
            if (!we2.T(ai2Var.n)) {
                ArrayList arrayList4 = p3aVar.g;
                arrayList4.clear();
                arrayList4.addAll(arrayList3);
            }
            int i = zh2Var.r;
            zh2Var.f();
            if (zh2Var.r > i) {
                ai2Var.C0(i);
            }
            if (p3aVar.e() || zh2Var.r != 0) {
                return;
            }
            ai2Var.b.e(false, true);
        }
    }

    private final void c() {
        yy2 yy2Var = (yy2) this.b;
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
                    TLRPC.TL_messages_stickerSet n0 = dy6.d0(yy2Var.r).n0(tL_inputStickerSetID, true);
                    if (n0 == null || n0.documents.size() < 120) {
                        arrayList.add(stickerSetCovered2);
                    }
                }
            }
            if (tL_messages_myStickers.sets.size() == tL_messages_getMyStickers.limit) {
                tL_messages_getMyStickers.offset_id = ((TLRPC.StickerSetCovered) k10.g(1, tL_messages_myStickers.sets)).set.id;
                ConnectionsManager.getInstance(yy2Var.r).sendRequest(tL_messages_getMyStickers, new no0((Object) yy2Var, (Object) arrayList, (Object) tL_messages_getMyStickers, (byte) 20));
            }
        }
    }

    private final void d() {
        ya4 ya4Var = (ya4) this.b;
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
            xa4 xa4Var = (xa4) arrayList.get(i4);
            Integer num2 = tL_getFactCheck.msg_id.get(i4);
            num2.getClass();
            TLRPC.TL_factCheck tL_factCheck = (TLRPC.TL_factCheck) hashMap2.get(num2);
            glc glcVar = (glc) hashMap.get(xa4Var);
            if (tL_factCheck != null && !tL_factCheck.need_check && glcVar != null) {
                glcVar.a(tL_factCheck);
                i3++;
                ya4Var.d.remove(xa4Var);
            }
        }
        if (i3 > 0) {
            dv7.f(ya4Var.a).k(dv7.E3, new Object[0]);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:258:0x06bb  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x06c2  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x06d0  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x06f0  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x078d  */
    /* JADX WARN: Type inference failed for: r13v11, types: [int] */
    /* JADX WARN: Type inference failed for: r1v7, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r3v10, types: [android.view.View, io, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v19, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r4v2, types: [org.telegram.ui.ActionBar.AlertDialog$Builder] */
    /* JADX WARN: Type inference failed for: r5v7, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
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
                dk.c0(((xi7) obj5).currentAccount, (TLRPC.TL_error) obj, (e) obj4, (TLRPC.TL_channels_updateUsername) obj3, new Object[0]);
                ((Runnable) obj2).run();
                break;
            case 1:
                xi7 xi7Var = (xi7) obj5;
                TLRPC.User user = (TLRPC.User) obj4;
                TLRPC.Chat chat = (TLRPC.Chat) obj3;
                ji7 ji7Var = (ji7) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                e Q = LaunchActivity.Q();
                if (Q != null && Q.getParentActivity() != null) {
                    fa6 fa6Var = new fa6(11, xi7Var.currentAccount, null, Q.getParentActivity(), Q);
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(user);
                    fa6Var.o1(chat, arrayList, null, null, null);
                    fa6Var.show();
                }
                ji7Var.b(tL_error);
                break;
            case 2:
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj;
                y0 y0Var = (y0) obj4;
                TLObject tLObject = (TLObject) obj3;
                xi7 xi7Var2 = (xi7) obj5;
                rd rdVar = (rd) obj2;
                if (tL_error2 != null) {
                    y0Var.a(tL_error2);
                    break;
                } else if (tLObject instanceof TL_stories.TL_premium_myBoosts) {
                    TL_stories.TL_premium_myBoosts tL_premium_myBoosts = (TL_stories.TL_premium_myBoosts) tLObject;
                    xi7Var2.k4(tL_premium_myBoosts.users, false);
                    xi7Var2.d4(tL_premium_myBoosts.chats, false);
                    rdVar.a(tL_premium_myBoosts);
                    break;
                }
                break;
            case 3:
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj;
                glc glcVar = (glc) obj4;
                TLObject tLObject2 = (TLObject) obj3;
                xi7 xi7Var3 = (xi7) obj5;
                glc glcVar2 = (glc) obj2;
                if (tL_error3 != null) {
                    glcVar.a(tL_error3);
                    break;
                } else if (tLObject2 instanceof TL_stories.TL_premium_myBoosts) {
                    TL_stories.TL_premium_myBoosts tL_premium_myBoosts2 = (TL_stories.TL_premium_myBoosts) tLObject2;
                    xi7Var3.k4(tL_premium_myBoosts2.users, false);
                    xi7Var3.d4(tL_premium_myBoosts2.chats, false);
                    glcVar2.a(tL_premium_myBoosts2);
                    break;
                }
                break;
            case 4:
                TLObject tLObject3 = (TLObject) obj4;
                xi7 xi7Var4 = (xi7) obj5;
                tv0 tv0Var = (tv0) obj3;
                vn0 vn0Var = (vn0) obj2;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj;
                if (tLObject3 instanceof TLRPC.TL_payments_checkedGiftCode) {
                    TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode = (TLRPC.TL_payments_checkedGiftCode) tLObject3;
                    xi7Var4.d4(tL_payments_checkedGiftCode.chats, false);
                    xi7Var4.k4(tL_payments_checkedGiftCode.users, false);
                    tv0Var.a(tL_payments_checkedGiftCode);
                }
                vn0Var.a(tL_error4);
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
                xw0 xw0Var = (xw0) obj4;
                String str5 = (String) obj3;
                String str6 = (String) obj2;
                if (((TLObject) obj) instanceof TLRPC.TL_boolTrue) {
                    Context context = zw0Var2.getContext();
                    String r = bkc.r(zw0Var2.V);
                    final tv0 tv0Var2 = new tv0((Object) zw0Var2, (Object) xw0Var, (Object) str5, (Object) str6, (byte) 1);
                    HashMap hashMap = uq0.g;
                    ?? alertDialog$Builder = new AlertDialog$Builder(context);
                    String M0 = kh6.M0(2131753081, null);
                    de deVar = alertDialog$Builder.a;
                    deVar.S = M0;
                    deVar.U = bm.V2(kh6.a0(null, null, 2131753082, r));
                    ?? linearLayout = new LinearLayout(context);
                    linearLayout.setPadding(bm.M(22.0f), 0, bm.M(22.0f), 0);
                    linearLayout.setOrientation(0);
                    ImageView imageView = new ImageView(context);
                    imageView.setScaleType(ImageView.ScaleType.CENTER);
                    int M = bm.M(44.0f);
                    int i3 = nwb.Di;
                    ShapeDrawable K = nwb.K(M, nwb.x0(null, i3, false));
                    hxb M2 = lxb.M(i3);
                    imageView.setBackground(K);
                    lxb.j(imageView, K, M2, null, null);
                    imageView.setImageResource(R.drawable.msg_round_file_s);
                    linearLayout.addView(imageView, k1f.t(44, 44, 19, 0, 0, 10, 0));
                    ?? linearLayout2 = new LinearLayout(context);
                    linearLayout2.setOrientation(1);
                    TextView textView = new TextView(context);
                    textView.setTextSize(1, 15.0f);
                    textView.setTypeface(bm.o());
                    textView.setText(str6);
                    lxb.X(textView, nwb.n5, null);
                    linearLayout2.addView(textView, k1f.k(0.0f, 0.0f, 0.0f, 3.0f, -1, -2));
                    ?? ioVar = new io(context, true, true, true);
                    ioVar.setTextSize(bm.M(12.0f));
                    SpannableString spannableString = new SpannableString("l");
                    tg6 tg6Var = new tg6(bm.M(55.0f), ioVar);
                    int i4 = nwb.ve;
                    tg6Var.a(nwb.r1(0.35f, nwb.x0(null, i4, false)), nwb.r1(0.075f, nwb.x0(null, i4, false)));
                    spannableString.setSpan(tg6Var, 0, 1, 33);
                    ioVar.setText(spannableString);
                    c cVar = new c(ioVar, (byte) 16);
                    HashMap hashMap2 = uq0.h;
                    if (hashMap2.containsKey(str5)) {
                        Pair pair = (Pair) hashMap2.get(str5);
                        cVar.a((String) pair.first, (Long) pair.second);
                    } else {
                        new oq0(str5, cVar).execute(str5);
                    }
                    lxb.U(ioVar, i4, null);
                    linearLayout2.addView(ioVar, k1f.o(-1, 15));
                    linearLayout.addView(linearLayout2, k1f.t(-1, -2, 23, 0, 0, 0, 2));
                    alertDialog$Builder.n(linearLayout);
                    final boolean[] zArr = new boolean[1];
                    final byte b5 = 0;
                    alertDialog$Builder.g(kh6.M0(2131752563, null), new vd() { // from class: nq0
                        @Override // vd
                        public final void m(de deVar2, int i5) {
                            byte b6 = b5;
                            tv0 tv0Var3 = tv0Var2;
                            boolean[] zArr2 = zArr;
                            switch (b6) {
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
                    alertDialog$Builder.j(kh6.M0(2131753083, null), new vd() { // from class: nq0
                        @Override // vd
                        public final void m(de deVar2, int i5) {
                            byte b6 = b3;
                            tv0 tv0Var3 = tv0Var2;
                            boolean[] zArr2 = zArr;
                            switch (b6) {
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
                    zw0Var2.u(xw0Var, "file_download_requested", zw0.x("cancelled", "status"));
                    break;
                }
            case 7:
                zw0 zw0Var3 = (zw0) obj5;
                xw0 xw0Var2 = (xw0) obj4;
                String str7 = (String) obj3;
                String str8 = (String) obj2;
                if (((WebView) obj) != zw0Var3.a || !zw0Var3.m(xw0Var2)) {
                    zw0Var3.e("onBotWebMessage ignored after document change");
                    break;
                } else {
                    zw0Var3.C(zw0Var3.s0, xw0Var2, str7, str8);
                    break;
                }
                break;
            case 8:
                zw0 zw0Var4 = (zw0) obj5;
                TLObject tLObject5 = (TLObject) obj4;
                String[] strArr = (String[]) obj3;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj;
                de deVar2 = (de) obj2;
                if (tLObject5 != null) {
                    strArr[0] = "allowed";
                    if (tLObject5 instanceof TLRPC.Updates) {
                        xi7.s1(zw0Var4.N).Z3((TLRPC.Updates) tLObject5, false);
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
                vw0 vw0Var = ((uw0) obj5).a;
                try {
                    DownloadManager.Request request = new DownloadManager.Request(Uri.parse(str9));
                    request.setMimeType(str10);
                    request.addRequestHeader("User-Agent", str11);
                    request.setDescription(kh6.M0(2131742419, null));
                    request.setTitle(str12);
                    request.setNotificationVisibility(1);
                    request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, str12);
                    DownloadManager downloadManager = (DownloadManager) vw0Var.getContext().getSystemService("download");
                    if (downloadManager != null) {
                        downloadManager.enqueue(request);
                    }
                    zw0 zw0Var5 = vw0Var.R;
                    if (zw0Var5 != null) {
                        new m41(zw0Var5, zw0Var5.e).Q(R.raw.ic_download, 36, bm.V2(kh6.a0(null, null, 2131742418, str12))).k(true);
                        break;
                    }
                } catch (Exception e) {
                    mf4.g(e, true);
                    return;
                }
                break;
            case 10:
                BotWebViewContainer$WebViewProxy botWebViewContainer$WebViewProxy = (BotWebViewContainer$WebViewProxy) obj5;
                String str13 = (String) obj;
                byte[] bArr = (byte[]) obj4;
                String str14 = (String) obj3;
                String str15 = (String) obj2;
                vw0 vw0Var2 = botWebViewContainer$WebViewProxy.b;
                if (botWebViewContainer$WebViewProxy.a != null) {
                    long currentTimeMillis = System.currentTimeMillis();
                    zw0 zw0Var6 = botWebViewContainer$WebViewProxy.a;
                    if (currentTimeMillis - zw0Var6.Q > 10000) {
                        vw0Var2.c("window.navigator.__share__receive(\"security\")");
                        break;
                    } else {
                        zw0Var6.Q = 0L;
                        Context context2 = vw0Var2.getContext();
                        Activity X = bm.X(context2);
                        if (X == null && (launchActivity = LaunchActivity.H1) != null) {
                            X = launchActivity;
                        }
                        if (context2 == null || X == null || !(X instanceof LaunchActivity) || X.isFinishing() || !vw0Var2.isAttachedToWindow()) {
                            vw0Var2.c("window.navigator.__share__receive(\"security\")");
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
                                mf4.g(e, true);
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
                                launchActivity2.q1 = new sg2(botWebViewContainer$WebViewProxy, (byte) 9);
                                launchActivity2.startActivityForResult(Intent.createChooser(intent, kh6.M0(2131745123, null)), 521);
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
                                        File A = hf4.A(4);
                                        StringBuilder sb3 = new StringBuilder();
                                        sb3.append(hf4.r(str14 == null ? "file" : str14));
                                        sb3.append(i5 > 0 ? bh4.n(i5, " (", ")") : "");
                                        file = new File(A, sb3.toString());
                                        i5++;
                                    } else {
                                        try {
                                            FileOutputStream fileOutputStream = new FileOutputStream(file);
                                            fileOutputStream.write(bArr);
                                            fileOutputStream.close();
                                        } catch (Exception e5) {
                                            mf4.g(e5, true);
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
                                            mf4.g(e6, true);
                                        }
                                    }
                                }
                            } else {
                                intent2.setType("text/plain");
                            }
                            launchActivity2.q1 = new sg2(botWebViewContainer$WebViewProxy, (byte) 9);
                            launchActivity2.startActivityForResult(Intent.createChooser(intent2, kh6.M0(2131745123, null)), 521);
                        }
                    }
                }
                break;
            case 11:
                g91 g91Var = (g91) obj5;
                l81 l81Var = (l81) obj;
                TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = (TLRPC.TL_documentAttributeAudio) obj4;
                l81Var.e.b = false;
                tL_documentAttributeAudio.title = (String) obj3;
                tL_documentAttributeAudio.performer = (String) obj2;
                mrc mrcVar = g91Var.n;
                for (int i6 = 0; i6 < mrcVar.getViewPages().length; i6++) {
                    hf9 a = g91Var.a(mrcVar.getViewPages()[i6]);
                    if (a != null && ((r81) a.getAdapter()).d == 3) {
                        r81 r81Var = (r81) a.getAdapter();
                        int i7 = 0;
                        while (true) {
                            if (i7 >= r81Var.e.size()) {
                                break;
                            } else if (((z81) r81Var.e.get(i7)).d == l81Var) {
                                r81Var.g(i7);
                            } else {
                                i7++;
                            }
                        }
                    }
                }
                break;
            case 12:
                ((CameraController) obj5).lambda$open$10((CameraSession) obj, (Runnable) obj2, (SurfaceTexture) obj4, (Runnable) obj3);
                break;
            case 13:
                gg1 gg1Var = (gg1) obj5;
                String str16 = (String) obj4;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj;
                TLObject tLObject6 = (TLObject) obj3;
                TL_account.checkUsername checkusername = (TL_account.checkUsername) obj2;
                gg1Var.e = 0;
                String str17 = gg1Var.f;
                if (str17 != null && str17.equals(str16)) {
                    if (tL_error6 != null || !(tLObject6 instanceof TLRPC.TL_boolTrue)) {
                        if (gg1Var.H != null) {
                            if (tL_error6 != null && "USERNAME_INVALID".equals(tL_error6.text) && checkusername.username.length() == 4) {
                                gg1Var.H.setText(kh6.M0(2131743242, null));
                                eg1 eg1Var = gg1Var.H;
                                int i8 = nwb.p7;
                                eg1Var.setTag(Integer.valueOf(i8));
                                lxb.X(gg1Var.H, i8, null);
                            } else if (tL_error6 == null || !"USERNAME_PURCHASE_AVAILABLE".equals(tL_error6.text)) {
                                gg1Var.H.setText(kh6.M0(2131743246, null));
                                eg1 eg1Var2 = gg1Var.H;
                                int i9 = nwb.p7;
                                eg1Var2.setTag(Integer.valueOf(i9));
                                lxb.X(gg1Var.H, i9, null);
                            } else {
                                int length = checkusername.username.length();
                                eg1 eg1Var3 = gg1Var.H;
                                if (length == 4) {
                                    eg1Var3.setText(kh6.M0(2131743241, null));
                                } else {
                                    eg1Var3.setText(kh6.M0(2131743245, null));
                                }
                                eg1 eg1Var4 = gg1Var.H;
                                int i10 = nwb.F6;
                                eg1Var4.setTag(Integer.valueOf(i10));
                                lxb.X(gg1Var.H, i10, null);
                            }
                            fg1 fg1Var = gg1Var.G;
                            if (fg1Var != null) {
                                int i11 = fg1.f;
                                fg1Var.a();
                                break;
                            }
                        }
                    } else {
                        eg1 eg1Var5 = gg1Var.H;
                        if (eg1Var5 != null) {
                            eg1Var5.setText(kh6.a0("UsernameAvailable", null, 2131743255, str16));
                            eg1 eg1Var6 = gg1Var.H;
                            int i12 = nwb.w6;
                            eg1Var6.setTag(Integer.valueOf(i12));
                            lxb.X(gg1Var.H, i12, null);
                            fg1 fg1Var2 = gg1Var.G;
                            if (fg1Var2 != null) {
                                int i13 = fg1.f;
                                fg1Var2.a();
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
                hh1 hh1Var = ((ch1) obj5).a.n;
                hh1Var.C0 = false;
                hh1Var.A0.put(((TLRPC.TL_chatInviteExported) obj).link, tL_messages_exportedChatInvite == null ? 0 : tL_messages_exportedChatInvite);
                if (!zArr2[0]) {
                    deVar3.dismiss();
                    if (tL_messages_exportedChatInvite != null) {
                        hh1Var.e1(tL_messages_exportedChatInvite, hh1Var.B0);
                        break;
                    } else {
                        lu2.u(null, 2131748648, m41.b0(hh1Var), R.raw.linkbroken, 36);
                        break;
                    }
                }
                break;
            case 15:
                hj1 hj1Var = (hj1) obj5;
                boolean[] zArr3 = (boolean[]) obj4;
                int[] iArr = (int[]) obj3;
                int[] iArr2 = (int[]) obj2;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) obj;
                hj1Var.getClass();
                if (!zArr3[0] && (i = iArr[0]) < iArr2[0]) {
                    if (tL_error7 != null) {
                        zArr3[0] = true;
                        if ("BOOSTS_REQUIRED".equals(tL_error7.text)) {
                            hj1Var.getMessagesController().G0().b(hj1Var.a, hj1Var.c, new li1(hj1Var, b3));
                            break;
                        } else {
                            hj1Var.Q.setLoading(false);
                            m41.b0(hj1Var).Q(R.raw.error, 36, kh6.a0(null, null, 2131743466, tL_error7.text)).j();
                            break;
                        }
                    } else {
                        int i14 = i + 1;
                        iArr[0] = i14;
                        if (i14 == iArr2[0]) {
                            hj1Var.finishFragment();
                            e eVar = hj1Var.m0;
                            if (eVar != null) {
                                if (eVar instanceof eb2) {
                                    ((eb2) eVar).t0();
                                }
                                lu2.u(null, hj1Var.d ? 2131749236 : 2131752427, m41.b0(hj1Var.m0), R.raw.contact_check, 36);
                                hj1Var.m0 = null;
                            }
                            hj1Var.Q.setLoading(false);
                            break;
                        }
                    }
                }
                break;
            case 16:
                rj1 rj1Var = (rj1) obj5;
                String str18 = (String) obj4;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) obj;
                TLObject tLObject7 = (TLObject) obj3;
                TLRPC.TL_channels_checkUsername tL_channels_checkUsername = (TLRPC.TL_channels_checkUsername) obj2;
                rj1Var.Y = 0;
                String str19 = rj1Var.Z;
                if (str19 != null && str19.equals(str18)) {
                    if (tL_error8 == null) {
                        if (tLObject7 instanceof TLRPC.TL_boolTrue) {
                            rj1Var.W.setText(kh6.a0("LinkAvailable", null, 2131748659, str18));
                            eg1 eg1Var7 = rj1Var.W;
                            int i15 = nwb.w6;
                            eg1Var7.setTag(Integer.valueOf(i15));
                            lxb.X(rj1Var.W, i15, null);
                            rj1Var.b0 = true;
                            break;
                        }
                    } else if ("USERNAME_INVALID".equals(tL_error8.text) && tL_channels_checkUsername.username.length() == 4) {
                        rj1Var.W.setText(kh6.M0(2131743242, null));
                        lxb.X(rj1Var.W, nwb.p7, null);
                        rj1Var.b0 = false;
                        break;
                    }
                    if (tL_error8 != null) {
                        if ("USERNAME_PURCHASE_AVAILABLE".equals(tL_error8.text)) {
                            int length2 = tL_channels_checkUsername.username.length();
                            eg1 eg1Var8 = rj1Var.W;
                            if (length2 == 4) {
                                eg1Var8.setText(kh6.M0(2131743241, null));
                            } else {
                                eg1Var8.setText(kh6.M0(2131743245, null));
                            }
                            lxb.X(rj1Var.W, nwb.F6, null);
                        } else if ("CHANNELS_ADMIN_PUBLIC_TOO_MUCH".equals(tL_error8.text)) {
                            lxb.X(rj1Var.W, nwb.p7, null);
                            rj1Var.l0 = false;
                            rj1Var.l0();
                        }
                        rj1Var.b0 = false;
                    }
                    lxb.X(rj1Var.W, nwb.p7, null);
                    rj1Var.W.setText(kh6.M0(2131748647, null));
                    rj1Var.b0 = false;
                }
                break;
            case 17:
                ((kw1) obj5).f9((View) obj, (boolean[]) obj4, (o8) obj3, (View) obj2);
                break;
            case 18:
                kw1 kw1Var = (kw1) obj5;
                boolean[] zArr4 = (boolean[]) obj;
                boolean[] zArr5 = (boolean[]) obj4;
                ImageView imageView2 = (ImageView) obj3;
                ImageView imageView3 = (ImageView) obj2;
                if (!zArr4[0]) {
                    zArr4[0] = true;
                    long[] jArr = {-1};
                    np1 np1Var = new np1(jArr, zArr5, imageView2, imageView3, (byte) 1);
                    TLRPC.TL_messages_rateTranscribedAudio tL_messages_rateTranscribedAudio = new TLRPC.TL_messages_rateTranscribedAudio();
                    tL_messages_rateTranscribedAudio.msg_id = kw1Var.v5.f1();
                    tL_messages_rateTranscribedAudio.peer = kw1Var.getMessagesController().m1(kw1Var.v5.k.peer_id);
                    tL_messages_rateTranscribedAudio.transcription_id = kw1Var.v5.k.voiceTranscriptionId;
                    tL_messages_rateTranscribedAudio.good = zArr5[0];
                    kw1Var.getConnectionsManager().sendRequest(tL_messages_rateTranscribedAudio, new no0((Object) kw1Var, (Object) np1Var, (Object) jArr, (byte) 17));
                    bm.g3(np1Var, 150L);
                    break;
                }
                break;
            case 19:
                uv1 uv1Var = (uv1) obj5;
                de[] deVarArr = (de[]) obj4;
                pa7 pa7Var = (pa7) obj3;
                o1 o1Var = (o1) obj2;
                kw1 kw1Var2 = uv1Var.a;
                if (((TLRPC.Message) obj).suggested_post.schedule_date == 0) {
                    deVarArr[0].setOnDismissListener(null);
                    vy0 vy0Var = (vy0) dk.Q(kw1Var2.getParentActivity(), 0L, new q11((Object) uv1Var, (Object) pa7Var, (byte) 18), kw1Var2.getResourceProvider(), 1).a;
                    vy0Var.show();
                    vy0Var.setOnDismissListener(o1Var);
                    break;
                } else {
                    kw1Var2.getMessagesController().t(pa7Var.k.id, 0, gi3.n(pa7Var.k.peer_id), null, false);
                    break;
                }
            case 20:
                c cVar2 = (c) obj5;
                FrameLayout frameLayout = (FrameLayout) obj;
                pz1 pz1Var = (pz1) obj4;
                ChatActivityEnterView chatActivityEnterView = cVar2.a;
                int i16 = ChatActivityEnterView.W7;
                lp3 C0 = chatActivityEnterView.C0();
                mz1 mz1Var = new mz1(cVar2, frameLayout, b3);
                sg2 sg2Var = new sg2((xx9) obj3, (byte) 16);
                kz1 kz1Var = new kz1((dwc) obj2, frameLayout, b4);
                C0.n();
                Context context3 = C0.h;
                iwb iwbVar = C0.n;
                w05 w05Var = new w05(context3, pz1Var, iwbVar, mz1Var);
                int[] iArr3 = new int[2];
                pz1Var.getLocationInWindow(iArr3);
                w05Var.c0 = iArr3[1] > bm.q.y / 2;
                w05Var.a0 = true;
                w05Var.M = bm.M(220.0f);
                w05Var.L = nwb.r1(0.74f, nwb.w0(nwb.d6, iwbVar));
                w05Var.n = bm.M(292.0f);
                int w0 = nwb.w0(nwb.G6, iwbVar);
                ArrayList N = C0.N();
                int size = N.size();
                while (b4 < size) {
                    io3 io3Var = (io3) N.get(b4);
                    w05Var.a(new kp3(C0.h, io3Var, w0, C0.f.a.R, false), 44, new gg3(sg2Var, io3Var, (byte) 19));
                    b4++;
                }
                w05Var.setFocusableInTouchMode(true);
                w05Var.setOnKeyListener(new nz1(w05Var, (byte) 3));
                w05Var.R = kz1Var;
                frameLayout.addView(w05Var, new FrameLayout.LayoutParams(-1, -1));
                w05Var.requestFocus();
                w05Var.g();
                break;
            case 21:
                c cVar3 = (c) obj5;
                nwc nwcVar = (nwc) obj;
                fwc fwcVar = (fwc) obj3;
                pwc pwcVar = (pwc) obj2;
                ChatActivityEnterView chatActivityEnterView2 = cVar3.a;
                am8 a6 = chatActivityEnterView2.E3.a6(nwcVar, (fid) obj4);
                if (a6 == null) {
                    bm.E2(nwcVar);
                    break;
                } else {
                    int I0 = chatActivityEnterView2.I0(nwb.E8);
                    ArrayList N2 = chatActivityEnterView2.C0().N();
                    int size2 = N2.size();
                    while (i2 < size2) {
                        Object obj6 = N2.get(i2);
                        i2++;
                        io3 io3Var2 = (io3) obj6;
                        a6.d(new kp3(chatActivityEnterView2.getContext(), io3Var2, I0, chatActivityEnterView2.R, false), 48, new kz1(fwcVar, io3Var2, b3));
                    }
                    a6.J = new kz1(cVar3, nwcVar, b2);
                    chatActivityEnterView2.t1 = true;
                    ChatActivityEnterView.RecordCircle recordCircle = chatActivityEnterView2.C2;
                    if (recordCircle != null) {
                        recordCircle.invalidate();
                    }
                    Objects.requireNonNull(pwcVar);
                    a6.K = new sg2(pwcVar, (byte) 17);
                    int[] iArr4 = new int[2];
                    chatActivityEnterView2.getLocationInWindow(iArr4);
                    a6.F = iArr4[1];
                    a6.H = bm.M(316.0f);
                    a6.m();
                    break;
                }
            case 22:
                tb2 tb2Var = (tb2) obj5;
                String str20 = (String) obj4;
                TLRPC.TL_error tL_error9 = (TLRPC.TL_error) obj;
                TLObject tLObject8 = (TLObject) obj3;
                TLRPC.TL_channels_checkUsername tL_channels_checkUsername2 = (TLRPC.TL_channels_checkUsername) obj2;
                tb2Var.i0 = 0;
                String str21 = tb2Var.j0;
                if (str21 != null && str21.equals(str20)) {
                    if (tL_error9 == null) {
                        if (tLObject8 instanceof TLRPC.TL_boolTrue) {
                            tb2Var.h.setText(kh6.a0("LinkAvailable", null, 2131748659, str20));
                            tb2Var.h.setTextColorByKey(nwb.w6);
                            tb2Var.l0 = true;
                            break;
                        }
                    } else if ("USERNAME_INVALID".equals(tL_error9.text) && tL_channels_checkUsername2.username.length() == 4) {
                        tb2Var.h.setText(kh6.M0(2131743242, null));
                        lxb.X(tb2Var.h.getTextView(), nwb.p7, null);
                        tb2Var.l0 = false;
                        break;
                    }
                    if (tL_error9 != null) {
                        if ("USERNAME_PURCHASE_AVAILABLE".equals(tL_error9.text)) {
                            int length3 = tL_channels_checkUsername2.username.length();
                            nb2 nb2Var = tb2Var.h;
                            if (length3 == 4) {
                                nb2Var.setText(kh6.M0(2131743241, null));
                            } else {
                                nb2Var.setText(kh6.M0(2131743245, null));
                            }
                            lxb.X(tb2Var.h.getTextView(), nwb.F6, null);
                        } else if ("CHANNELS_ADMIN_PUBLIC_TOO_MUCH".equals(tL_error9.text)) {
                            tb2Var.d0 = false;
                            tb2Var.f0();
                        }
                        tb2Var.l0 = false;
                    }
                    tb2Var.h.setText(kh6.M0(2131748647, null));
                    tb2Var.h.setTextColorByKey(nwb.p7);
                    tb2Var.l0 = false;
                }
                break;
            case 23:
                ((pf2) obj5).l0((TLRPC.TL_error) obj, (TLRPC.TL_inputCheckPasswordSRP) obj4, (TwoStepVerificationActivity) obj3, (TLRPC.TL_channels_editCreator) obj2);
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
                ((bm3) obj5).p4((TLObject) obj4, (TLRPC.UserFull) obj3, (TL_account.TL_birthday) obj2, (TLRPC.TL_error) obj);
                break;
            case 28:
                d();
                break;
            default:
                q15 q15Var = (q15) obj5;
                u11 u11Var = (u11) obj4;
                de deVar4 = (de) obj3;
                TLRPC.Updates updates = (TLRPC.Updates) obj2;
                TLRPC.TL_error tL_error10 = (TLRPC.TL_error) obj;
                tza tzaVar = q15Var.z1;
                if (tzaVar != null) {
                    tzaVar.run();
                }
                u11Var.c(false);
                deVar4.dismiss();
                q15Var.dismiss();
                e S = LaunchActivity.S();
                if (S != null) {
                    if (updates != null) {
                        e41 I = m41.b0(S).I(R.raw.forward, kh6.M0(2131749629, null), bm.V2(kh6.a0(null, null, 2131749630, q15Var.j1, gi3.s(q15Var.k1))));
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

    public /* synthetic */ ig7(byte b, Object obj, Object obj2, Object obj3, Object obj4, TLRPC.TL_error tL_error) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.c = tL_error;
    }

    public /* synthetic */ ig7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public /* synthetic */ ig7(CameraController cameraController, CameraSession cameraSession, Runnable runnable, SurfaceTexture surfaceTexture, Runnable runnable2) {
        this.a = (byte) 12;
        this.b = cameraController;
        this.c = cameraSession;
        this.f = runnable;
        this.d = surfaceTexture;
        this.e = runnable2;
    }

    public /* synthetic */ ig7(TLObject tLObject, xi7 xi7Var, tv0 tv0Var, vn0 vn0Var, TLRPC.TL_error tL_error) {
        this.a = (byte) 4;
        this.d = tLObject;
        this.b = xi7Var;
        this.e = tv0Var;
        this.f = vn0Var;
        this.c = tL_error;
    }

    public /* synthetic */ ig7(TLRPC.TL_error tL_error, glc glcVar, TLObject tLObject, xi7 xi7Var, glc glcVar2, byte b) {
        this.a = b;
        this.c = tL_error;
        this.d = glcVar;
        this.e = tLObject;
        this.b = xi7Var;
        this.f = glcVar2;
    }

    public /* synthetic */ ig7(e eVar, String str, TLRPC.TL_error tL_error, TLObject tLObject, TLObject tLObject2, byte b) {
        this.a = b;
        this.b = eVar;
        this.d = str;
        this.c = tL_error;
        this.e = tLObject;
        this.f = tLObject2;
    }
}
