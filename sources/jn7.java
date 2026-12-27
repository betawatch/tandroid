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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.web.BotWebViewContainer$WebViewProxy;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jn7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ jn7(hy0 hy0Var, TLObject tLObject, String[] strArr, TLRPC.TL_error tL_error, df dfVar) {
        this.a = (byte) 8;
        this.b = hy0Var;
        this.d = tLObject;
        this.e = strArr;
        this.c = tL_error;
        this.f = dfVar;
    }

    private final void a() {
        ((th2) this.b).t0((TLRPC.TL_error) this.c, (w2c) this.d, (TwoStepVerificationActivity) this.e, (bxc) this.f);
    }

    private final void b() {
        ej2 ej2Var = (ej2) this.b;
        pfc pfcVar = (pfc) this.c;
        ArrayList arrayList = (ArrayList) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        oi2 oi2Var = (oi2) this.f;
        dj2 dj2Var = ej2Var.f;
        dj2Var.e = pfcVar.next_offset;
        dj2Var.a = pfcVar.hash;
        dj2Var.b = System.currentTimeMillis();
        ArrayList arrayList3 = (ArrayList) dj2Var.d;
        if (arrayList3 == null) {
            dj2Var.d = new ArrayList(arrayList);
        } else {
            arrayList3.addAll(arrayList);
        }
        if (TextUtils.isEmpty(pfcVar.next_offset)) {
            dj2Var.c = true;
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
            a64 a64Var = (a64) obj;
            HashMap hashMap = ej2Var.e;
            mrd mrdVar = a64Var.c;
            if (mrdVar != null && (str = mrdVar.b) == null) {
                str = mrdVar.a;
            }
            hashMap.put(str, a64Var);
        }
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj2 = arrayList2.get(i);
            i++;
            TLRPC.TL_chatThemeUniqueGift tL_chatThemeUniqueGift = (TLRPC.TL_chatThemeUniqueGift) obj2;
            ej2Var.r(cm3.n(tL_chatThemeUniqueGift.gift.theme_peer), tL_chatThemeUniqueGift.gift.slug);
        }
        oi2Var.onComplete(null);
    }

    private final void c() {
        fk2 fk2Var = (fk2) this.b;
        ArrayList arrayList = (ArrayList) this.c;
        dv6 dv6Var = (dv6) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        ArrayList arrayList3 = (ArrayList) this.f;
        pca pcaVar = fk2Var.h;
        gk2 gk2Var = fk2Var.H;
        if (gk2Var.r1) {
            fk2Var.s = false;
            fk2Var.d = arrayList;
            fk2Var.e = dv6Var;
            fk2Var.f = arrayList2;
            pcaVar.f(arrayList, null);
            if (!xg2.T(gk2Var.n)) {
                ArrayList arrayList4 = pcaVar.g;
                arrayList4.clear();
                arrayList4.addAll(arrayList3);
            }
            int i = fk2Var.r;
            fk2Var.f();
            if (fk2Var.r > i) {
                gk2Var.K0(i);
            }
            if (pcaVar.e() || fk2Var.r != 0) {
                return;
            }
            gk2Var.b.e(false, true);
        }
    }

    private final void d() {
        g13 g13Var = (g13) this.b;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        TLObject tLObject = (TLObject) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        v5d v5dVar = (v5d) this.f;
        if (tL_error == null && (tLObject instanceof flc)) {
            flc flcVar = (flc) tLObject;
            ArrayList<TLRPC.StickerSetCovered> arrayList2 = flcVar.sets;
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
                    TLRPC.TL_messages_stickerSet o0 = c57.e0(g13Var.r).o0(tL_inputStickerSetID, true);
                    if (o0 == null || o0.documents.size() < 120) {
                        arrayList.add(stickerSetCovered2);
                    }
                }
            }
            if (flcVar.sets.size() == v5dVar.limit) {
                v5dVar.offset_id = ((TLRPC.StickerSetCovered) w50.g(1, flcVar.sets)).set.id;
                ConnectionsManager.getInstance(g13Var.r).sendRequest(v5dVar, new aq0((Object) g13Var, (Object) arrayList, (Object) v5dVar, (byte) 20));
            }
        }
    }

    private final void e() {
        ((yp3) this.b).x4((TLObject) this.d, (TLRPC.UserFull) this.e, (TL_account.TL_birthday) this.f, (TLRPC.TL_error) this.c);
    }

    private final void f() {
        DictationAsr.b0((String) this.b, (boolean[]) this.c, (h5e) this.d, (s63) this.e, (vs3) this.f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:283:0x06e4  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x06eb  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x06f9  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x0719  */
    /* JADX WARN: Removed duplicated region for block: B:335:0x07b4  */
    /* JADX WARN: Type inference failed for: r1v7, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r4v2, types: [org.telegram.ui.ActionBar.AlertDialog$Builder] */
    /* JADX WARN: Type inference failed for: r5v20, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r5v7, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r8v10, types: [android.view.View, ip, java.lang.Object] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        String str;
        String str2;
        String str3;
        JSONObject c;
        LaunchActivity launchActivity;
        int i;
        byte b = this.a;
        final byte b2 = 1;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        Object obj4 = this.c;
        Object obj5 = this.b;
        int i2 = 0;
        switch (b) {
            case 0:
                dl.c0(((wp7) obj5).currentAccount, (TLRPC.TL_error) obj4, (e) obj3, (tyc) obj2, new Object[0]);
                ((Runnable) obj).run();
                break;
            case 1:
                wp7 wp7Var = (wp7) obj5;
                TLRPC.User user = (TLRPC.User) obj3;
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                ip7 ip7Var = (ip7) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj4;
                e R = LaunchActivity.R();
                if (R != null && R.getParentActivity() != null) {
                    ih6 ih6Var = new ih6(11, wp7Var.currentAccount, null, R.getParentActivity(), R);
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(user);
                    ih6Var.p1(chat, arrayList, null, null, null);
                    ih6Var.show();
                }
                ip7Var.b(tL_error);
                break;
            case 2:
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj4;
                x0 x0Var = (x0) obj3;
                TLObject tLObject = (TLObject) obj2;
                wp7 wp7Var2 = (wp7) obj5;
                ho7 ho7Var = (ho7) obj;
                if (tL_error2 != null) {
                    x0Var.a(tL_error2);
                    break;
                } else if (tLObject instanceof hoc) {
                    hoc hocVar = (hoc) tLObject;
                    wp7Var2.q4(hocVar.users, false);
                    wp7Var2.j4(hocVar.chats, false);
                    ho7Var.a(hocVar);
                    break;
                }
                break;
            case 3:
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj4;
                ege egeVar = (ege) obj3;
                TLObject tLObject2 = (TLObject) obj2;
                wp7 wp7Var3 = (wp7) obj5;
                ege egeVar2 = (ege) obj;
                if (tL_error3 != null) {
                    egeVar.a(tL_error3);
                    break;
                } else if (tLObject2 instanceof hoc) {
                    hoc hocVar2 = (hoc) tLObject2;
                    wp7Var3.q4(hocVar2.users, false);
                    wp7Var3.j4(hocVar2.chats, false);
                    egeVar2.a(hocVar2);
                    break;
                }
                break;
            case 4:
                TLObject tLObject3 = (TLObject) obj3;
                wp7 wp7Var4 = (wp7) obj5;
                bx0 bx0Var = (bx0) obj2;
                jp0 jp0Var = (jp0) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj4;
                if (tLObject3 instanceof TLRPC.TL_payments_checkedGiftCode) {
                    TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode = (TLRPC.TL_payments_checkedGiftCode) tLObject3;
                    wp7Var4.j4(tL_payments_checkedGiftCode.chats, false);
                    wp7Var4.q4(tL_payments_checkedGiftCode.users, false);
                    bx0Var.a(tL_payments_checkedGiftCode);
                }
                jp0Var.a(tL_error4);
                break;
            case 5:
                hy0 hy0Var = (hy0) obj5;
                String str4 = (String) obj3;
                TLRPC.TL_inputInvoiceSlug tL_inputInvoiceSlug = (TLRPC.TL_inputInvoiceSlug) obj2;
                TLObject tLObject4 = (TLObject) obj;
                if (((TLRPC.TL_error) obj4) != null) {
                    hy0Var.D(str4, "failed", false);
                    break;
                } else {
                    hy0Var.c.n(tL_inputInvoiceSlug, str4, tLObject4);
                    break;
                }
            case 6:
                hy0 hy0Var2 = (hy0) obj5;
                ey0 ey0Var = (ey0) obj3;
                String str5 = (String) obj2;
                String str6 = (String) obj;
                if (((TLObject) obj4) instanceof TLRPC.TL_boolTrue) {
                    Context context = hy0Var2.getContext();
                    String r = nee.r(hy0Var2.b0);
                    final bx0 bx0Var2 = new bx0((Object) hy0Var2, (Object) ey0Var, (Object) str5, (Object) str6, (byte) 1);
                    HashMap hashMap = gs0.g;
                    ?? alertDialog$Builder = new AlertDialog$Builder(context);
                    String M0 = oo6.M0(2131753050, null);
                    df dfVar = alertDialog$Builder.a;
                    dfVar.V = M0;
                    dfVar.X = an.X2(oo6.a0(null, null, 2131753051, r));
                    ?? linearLayout = new LinearLayout(context);
                    linearLayout.setPadding(an.M(22.0f), 0, an.M(22.0f), 0);
                    linearLayout.setOrientation(0);
                    ImageView imageView = new ImageView(context);
                    imageView.setScaleType(ImageView.ScaleType.CENTER);
                    int M = an.M(44.0f);
                    int i3 = fqd.xi;
                    ShapeDrawable I = fqd.I(M, fqd.v0(null, i3, false));
                    drd M2 = hrd.M(i3);
                    imageView.setBackground(I);
                    hrd.j(imageView, I, M2, null, null);
                    imageView.setImageResource(R.drawable.msg_round_file_s);
                    linearLayout.addView(imageView, hyg.t(44, 44, 19, 0, 0, 10, 0));
                    ?? linearLayout2 = new LinearLayout(context);
                    linearLayout2.setOrientation(1);
                    TextView k = dd9.k(context, 1, 15.0f);
                    k.setTypeface(an.o());
                    k.setText(str6);
                    hrd.X(k, fqd.h5, null);
                    linearLayout2.addView(k, hyg.k(0.0f, 0.0f, 0.0f, 3.0f, -1, -2));
                    ?? ipVar = new ip(context, true, true, true);
                    ipVar.setTextSize(an.M(12.0f));
                    SpannableString spannableString = new SpannableString("l");
                    xn6 xn6Var = new xn6(an.M(55.0f), ipVar);
                    int i4 = fqd.pe;
                    xn6Var.a(fqd.q1(0.35f, fqd.v0(null, i4, false)), fqd.q1(0.075f, fqd.v0(null, i4, false)));
                    spannableString.setSpan(xn6Var, 0, 1, 33);
                    ipVar.setText(spannableString);
                    d dVar = new d(ipVar, (byte) 16);
                    HashMap hashMap2 = gs0.h;
                    if (hashMap2.containsKey(str5)) {
                        Pair pair = (Pair) hashMap2.get(str5);
                        dVar.a((String) pair.first, (Long) pair.second);
                    } else {
                        new as0(str5, dVar).execute(str5);
                    }
                    hrd.U(ipVar, i4, null);
                    linearLayout2.addView(ipVar, hyg.o(-1, 15));
                    linearLayout.addView(linearLayout2, hyg.t(-1, -2, 23, 0, 0, 0, 2));
                    alertDialog$Builder.n(linearLayout);
                    final boolean[] zArr = new boolean[1];
                    final byte b3 = 0;
                    alertDialog$Builder.g(oo6.M0(2131752532, null), new ve() { // from class: zr0
                        @Override // ve
                        public final void o(df dfVar2, int i5) {
                            byte b4 = b3;
                            bx0 bx0Var3 = bx0Var2;
                            boolean[] zArr2 = zArr;
                            switch (b4) {
                                case 0:
                                    if (!zArr2[0]) {
                                        bx0Var3.a(Boolean.FALSE);
                                        zArr2[0] = true;
                                        break;
                                    }
                                    break;
                                default:
                                    if (!zArr2[0]) {
                                        bx0Var3.a(Boolean.TRUE);
                                        zArr2[0] = true;
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    alertDialog$Builder.j(oo6.M0(2131753052, null), new ve() { // from class: zr0
                        @Override // ve
                        public final void o(df dfVar2, int i5) {
                            byte b4 = b2;
                            bx0 bx0Var3 = bx0Var2;
                            boolean[] zArr2 = zArr;
                            switch (b4) {
                                case 0:
                                    if (!zArr2[0]) {
                                        bx0Var3.a(Boolean.FALSE);
                                        zArr2[0] = true;
                                        break;
                                    }
                                    break;
                                default:
                                    if (!zArr2[0]) {
                                        bx0Var3.a(Boolean.TRUE);
                                        zArr2[0] = true;
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    dfVar.setOnDismissListener(new bh(zArr, bx0Var2, (byte) 5));
                    dfVar.show();
                    break;
                } else {
                    hy0Var2.u(ey0Var, "file_download_requested", hy0.x("cancelled", "status"));
                    break;
                }
            case 7:
                hy0 hy0Var3 = (hy0) obj5;
                ey0 ey0Var2 = (ey0) obj3;
                String str7 = (String) obj2;
                String str8 = (String) obj;
                if (((WebView) obj4) != hy0Var3.a || !hy0Var3.m(ey0Var2)) {
                    hy0Var3.e("onBotWebMessage ignored after document change");
                    break;
                } else {
                    hy0Var3.C(hy0Var3.v0, ey0Var2, str7, str8);
                    break;
                }
            case 8:
                hy0 hy0Var4 = (hy0) obj5;
                TLObject tLObject5 = (TLObject) obj3;
                String[] strArr = (String[]) obj2;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj4;
                df dfVar2 = (df) obj;
                if (tLObject5 != null) {
                    strArr[0] = "allowed";
                    if (tLObject5 instanceof TLRPC.Updates) {
                        wp7.w1(hy0Var4.Q).f4((TLRPC.Updates) tLObject5, false);
                    }
                }
                if (tL_error5 != null) {
                    hy0Var4.Y(tL_error5.text);
                }
                dfVar2.dismiss();
                break;
            case 9:
                String str9 = (String) obj4;
                String str10 = (String) obj3;
                String str11 = (String) obj2;
                String str12 = (String) obj;
                cy0 cy0Var = ((by0) obj5).a;
                try {
                    DownloadManager.Request request = new DownloadManager.Request(Uri.parse(str9));
                    request.setMimeType(str10);
                    request.addRequestHeader("User-Agent", str11);
                    request.setDescription(oo6.M0(2131742274, null));
                    request.setTitle(str12);
                    request.setNotificationVisibility(1);
                    request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, str12);
                    DownloadManager downloadManager = (DownloadManager) cy0Var.getContext().getSystemService("download");
                    if (downloadManager != null) {
                        downloadManager.enqueue(request);
                    }
                    hy0 hy0Var5 = cy0Var.U;
                    if (hy0Var5 != null) {
                        new w51(hy0Var5, hy0Var5.e).Q(R.raw.ic_download, 36, an.X2(oo6.a0(null, null, 2131742273, str12))).k(true);
                        break;
                    }
                } catch (Exception e) {
                    lk4.g(e, true);
                    return;
                }
                break;
            case 10:
                BotWebViewContainer$WebViewProxy botWebViewContainer$WebViewProxy = (BotWebViewContainer$WebViewProxy) obj5;
                String str13 = (String) obj4;
                byte[] bArr = (byte[]) obj3;
                String str14 = (String) obj2;
                String str15 = (String) obj;
                cy0 cy0Var2 = botWebViewContainer$WebViewProxy.b;
                if (botWebViewContainer$WebViewProxy.a != null) {
                    long currentTimeMillis = System.currentTimeMillis();
                    hy0 hy0Var6 = botWebViewContainer$WebViewProxy.a;
                    if (currentTimeMillis - hy0Var6.T > 10000) {
                        cy0Var2.c("window.navigator.__share__receive(\"security\")");
                        break;
                    } else {
                        hy0Var6.T = 0L;
                        Context context2 = cy0Var2.getContext();
                        Activity X = an.X(context2);
                        if (X == null && (launchActivity = LaunchActivity.N1) != null) {
                            X = launchActivity;
                        }
                        if (context2 == null || X == null || !(X instanceof LaunchActivity) || X.isFinishing() || !cy0Var2.isAttachedToWindow()) {
                            cy0Var2.c("window.navigator.__share__receive(\"security\")");
                            break;
                        } else {
                            LaunchActivity launchActivity2 = (LaunchActivity) X;
                            try {
                                c = p4h.c(str13);
                                str = c.optString("url", null);
                                try {
                                    str2 = c.optString("text", null);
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
                                str3 = c.optString("title", null);
                            } catch (Exception e4) {
                                e = e4;
                                lk4.g(e, true);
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
                                launchActivity2.w1 = new xi2(botWebViewContainer$WebViewProxy, (byte) 8);
                                launchActivity2.startActivityForResult(Intent.createChooser(intent, oo6.M0(2131745015, null)), 521);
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
                                        File B = gk4.B(4);
                                        StringBuilder sb3 = new StringBuilder();
                                        sb3.append(gk4.s(str14 == null ? "file" : str14));
                                        sb3.append(i5 > 0 ? jl4.p(i5, " (", ")") : "");
                                        file = new File(B, sb3.toString());
                                        i5++;
                                    } else {
                                        try {
                                            FileOutputStream fileOutputStream = new FileOutputStream(file);
                                            fileOutputStream.write(bArr);
                                            fileOutputStream.close();
                                        } catch (Exception e5) {
                                            lk4.g(e5, true);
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
                                            lk4.g(e6, true);
                                        }
                                    }
                                }
                            } else {
                                intent2.setType("text/plain");
                            }
                            launchActivity2.w1 = new xi2(botWebViewContainer$WebViewProxy, (byte) 8);
                            launchActivity2.startActivityForResult(Intent.createChooser(intent2, oo6.M0(2131745015, null)), 521);
                        }
                    }
                }
                break;
            case 11:
                ta1 ta1Var = (ta1) obj5;
                z91 z91Var = (z91) obj4;
                TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = (TLRPC.TL_documentAttributeAudio) obj3;
                z91Var.e.b = false;
                tL_documentAttributeAudio.title = (String) obj2;
                tL_documentAttributeAudio.performer = (String) obj;
                qne qneVar = ta1Var.n;
                for (int i6 = 0; i6 < qneVar.getViewPages().length; i6++) {
                    pn9 a = ta1Var.a(qneVar.getViewPages()[i6]);
                    if (a != null && ((fa1) a.getAdapter()).d == 3) {
                        fa1 fa1Var = (fa1) a.getAdapter();
                        int i7 = 0;
                        while (true) {
                            if (i7 >= fa1Var.e.size()) {
                                break;
                            } else if (((ma1) fa1Var.e.get(i7)).d == z91Var) {
                                fa1Var.g(i7);
                            } else {
                                i7++;
                            }
                        }
                    }
                }
                break;
            case 12:
                ((CameraController) obj5).lambda$open$10((CameraSession) obj4, (Runnable) obj, (SurfaceTexture) obj3, (Runnable) obj2);
                break;
            case 13:
                th1 th1Var = (th1) obj5;
                String str16 = (String) obj3;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj4;
                TLObject tLObject6 = (TLObject) obj2;
                bqc bqcVar = (bqc) obj;
                th1Var.e = 0;
                String str17 = th1Var.f;
                if (str17 != null && str17.equals(str16)) {
                    if (tL_error6 != null || !(tLObject6 instanceof TLRPC.TL_boolTrue)) {
                        if (th1Var.K != null) {
                            if (tL_error6 != null && "USERNAME_INVALID".equals(tL_error6.text) && bqcVar.username.length() == 4) {
                                th1Var.K.setText(oo6.M0(2131743103, null));
                                rh1 rh1Var = th1Var.K;
                                int i8 = fqd.j7;
                                rh1Var.setTag(Integer.valueOf(i8));
                                hrd.X(th1Var.K, i8, null);
                            } else if (tL_error6 == null || !"USERNAME_PURCHASE_AVAILABLE".equals(tL_error6.text)) {
                                th1Var.K.setText(oo6.M0(2131743107, null));
                                rh1 rh1Var2 = th1Var.K;
                                int i9 = fqd.j7;
                                rh1Var2.setTag(Integer.valueOf(i9));
                                hrd.X(th1Var.K, i9, null);
                            } else {
                                int length = bqcVar.username.length();
                                rh1 rh1Var3 = th1Var.K;
                                if (length == 4) {
                                    rh1Var3.setText(oo6.M0(2131743102, null));
                                } else {
                                    rh1Var3.setText(oo6.M0(2131743106, null));
                                }
                                rh1 rh1Var4 = th1Var.K;
                                int i10 = fqd.z6;
                                rh1Var4.setTag(Integer.valueOf(i10));
                                hrd.X(th1Var.K, i10, null);
                            }
                            sh1 sh1Var = th1Var.J;
                            if (sh1Var != null) {
                                int i11 = sh1.f;
                                sh1Var.a();
                                break;
                            }
                        }
                    } else {
                        rh1 rh1Var5 = th1Var.K;
                        if (rh1Var5 != null) {
                            rh1Var5.setText(oo6.a0("UsernameAvailable", null, 2131743116, str16));
                            rh1 rh1Var6 = th1Var.K;
                            int i12 = fqd.q6;
                            rh1Var6.setTag(Integer.valueOf(i12));
                            hrd.X(th1Var.K, i12, null);
                            sh1 sh1Var2 = th1Var.J;
                            if (sh1Var2 != null) {
                                int i13 = sh1.f;
                                sh1Var2.a();
                                break;
                            }
                        }
                    }
                }
                break;
            case 14:
                kkc kkcVar = (kkc) obj3;
                boolean[] zArr2 = (boolean[]) obj2;
                df dfVar3 = (df) obj;
                ti1 ti1Var = ((oi1) obj5).a.n;
                ti1Var.F0 = false;
                ti1Var.D0.put(((TLRPC.TL_chatInviteExported) obj4).link, kkcVar == null ? 0 : kkcVar);
                if (!zArr2[0]) {
                    dfVar3.dismiss();
                    if (kkcVar != null) {
                        ti1Var.m1(kkcVar, ti1Var.E0);
                        break;
                    } else {
                        rw2.v(null, 2131748552, w51.b0(ti1Var), R.raw.linkbroken, 36);
                        break;
                    }
                }
                break;
            case 15:
                tk1 tk1Var = (tk1) obj5;
                boolean[] zArr3 = (boolean[]) obj3;
                int[] iArr = (int[]) obj2;
                int[] iArr2 = (int[]) obj;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) obj4;
                tk1Var.getClass();
                if (!zArr3[0] && (i = iArr[0]) < iArr2[0]) {
                    if (tL_error7 != null) {
                        zArr3[0] = true;
                        if ("BOOSTS_REQUIRED".equals(tL_error7.text)) {
                            tk1Var.getMessagesController().I0().b(tk1Var.a, tk1Var.c, new xj1(tk1Var, b2));
                            break;
                        } else {
                            tk1Var.T.setLoading(false);
                            w51.b0(tk1Var).Q(R.raw.error, 36, oo6.a0(null, null, 2131743327, tL_error7.text)).j();
                            break;
                        }
                    } else {
                        int i14 = i + 1;
                        iArr[0] = i14;
                        if (i14 == iArr2[0]) {
                            tk1Var.finishFragment();
                            e eVar = tk1Var.p0;
                            if (eVar != null) {
                                if (eVar instanceof bd2) {
                                    ((bd2) eVar).B0();
                                }
                                rw2.v(null, tk1Var.d ? 2131749140 : 2131752396, w51.b0(tk1Var.p0), R.raw.contact_check, 36);
                                tk1Var.p0 = null;
                            }
                            tk1Var.T.setLoading(false);
                            break;
                        }
                    }
                }
                break;
            case 16:
                el1 el1Var = (el1) obj5;
                String str18 = (String) obj3;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) obj4;
                TLObject tLObject7 = (TLObject) obj2;
                qwc qwcVar = (qwc) obj;
                el1Var.a0 = 0;
                String str19 = el1Var.b0;
                if (str19 != null && str19.equals(str18)) {
                    if (tL_error8 == null) {
                        if (tLObject7 instanceof TLRPC.TL_boolTrue) {
                            el1Var.Y.setText(oo6.a0("LinkAvailable", null, 2131748563, str18));
                            rh1 rh1Var7 = el1Var.Y;
                            int i15 = fqd.q6;
                            rh1Var7.setTag(Integer.valueOf(i15));
                            hrd.X(el1Var.Y, i15, null);
                            el1Var.d0 = true;
                            break;
                        }
                    } else if ("USERNAME_INVALID".equals(tL_error8.text) && qwcVar.username.length() == 4) {
                        el1Var.Y.setText(oo6.M0(2131743103, null));
                        hrd.X(el1Var.Y, fqd.j7, null);
                        el1Var.d0 = false;
                        break;
                    }
                    if (tL_error8 != null) {
                        if ("USERNAME_PURCHASE_AVAILABLE".equals(tL_error8.text)) {
                            int length2 = qwcVar.username.length();
                            rh1 rh1Var8 = el1Var.Y;
                            if (length2 == 4) {
                                rh1Var8.setText(oo6.M0(2131743102, null));
                            } else {
                                rh1Var8.setText(oo6.M0(2131743106, null));
                            }
                            hrd.X(el1Var.Y, fqd.z6, null);
                        } else if ("CHANNELS_ADMIN_PUBLIC_TOO_MUCH".equals(tL_error8.text)) {
                            hrd.X(el1Var.Y, fqd.j7, null);
                            el1Var.n0 = false;
                            el1Var.s0();
                        }
                        el1Var.d0 = false;
                    }
                    hrd.X(el1Var.Y, fqd.j7, null);
                    el1Var.Y.setText(oo6.M0(2131748551, null));
                    el1Var.d0 = false;
                }
                break;
            case 17:
                ((qx1) obj5).q9((View) obj4, (boolean[]) obj3, (o8) obj2, (View) obj);
                break;
            case 18:
                qx1 qx1Var = (qx1) obj5;
                boolean[] zArr4 = (boolean[]) obj4;
                boolean[] zArr5 = (boolean[]) obj3;
                ImageView imageView2 = (ImageView) obj2;
                ImageView imageView3 = (ImageView) obj;
                if (!zArr4[0]) {
                    zArr4[0] = true;
                    long[] jArr = {-1};
                    wq1 wq1Var = new wq1(jArr, zArr5, imageView2, imageView3);
                    u7d u7dVar = new u7d();
                    u7dVar.msg_id = qx1Var.A5.i1();
                    u7dVar.peer = qx1Var.getMessagesController().q1(qx1Var.A5.k.peer_id);
                    u7dVar.transcription_id = qx1Var.A5.k.voiceTranscriptionId;
                    u7dVar.good = zArr5[0];
                    qx1Var.getConnectionsManager().sendRequest(u7dVar, new aq0((Object) qx1Var, (Object) wq1Var, (Object) jArr, (byte) 17));
                    an.i3(wq1Var, 150L);
                    break;
                }
                break;
            case 19:
                ax1 ax1Var = (ax1) obj5;
                df[] dfVarArr = (df[]) obj3;
                hh7 hh7Var = (hh7) obj2;
                n1 n1Var = (n1) obj;
                qx1 qx1Var2 = ax1Var.a;
                if (((TLRPC.Message) obj4).suggested_post.schedule_date == 0) {
                    dfVarArr[0].setOnDismissListener(null);
                    d01 d01Var = (d01) dl.Q(qx1Var2.getParentActivity(), 0L, new z21((Object) ax1Var, (Object) hh7Var, (byte) 18), qx1Var2.getResourceProvider(), 1).b;
                    d01Var.show();
                    d01Var.setOnDismissListener(n1Var);
                    break;
                } else {
                    qx1Var2.getMessagesController().t(hh7Var.k.id, 0, cm3.n(hh7Var.k.peer_id), null, false);
                    break;
                }
            case 20:
                c cVar = (c) obj5;
                FrameLayout frameLayout = (FrameLayout) obj4;
                z02 z02Var = (z02) obj3;
                ChatActivityEnterView chatActivityEnterView = cVar.a;
                float f = ChatActivityEnterView.s9;
                mt3 F0 = chatActivityEnterView.F0();
                v02 v02Var = new v02(cVar, frameLayout, b2);
                xi2 xi2Var = new xi2((sse) obj2, (byte) 17);
                u02 u02Var = new u02((mse) obj, frameLayout, (byte) 2);
                F0.n();
                Context context3 = F0.h;
                bqd bqdVar = F0.n;
                s65 s65Var = new s65(context3, z02Var, bqdVar, v02Var);
                int[] iArr3 = new int[2];
                z02Var.getLocationInWindow(iArr3);
                s65Var.f0 = iArr3[1] > an.q.y / 2;
                s65Var.d0 = true;
                s65Var.P = an.M(220.0f);
                s65Var.O = fqd.q1(0.74f, fqd.u0(fqd.X5, bqdVar));
                s65Var.n = an.M(292.0f);
                int u0 = fqd.u0(fqd.A6, bqdVar);
                ArrayList N = F0.N();
                int size = N.size();
                while (i2 < size) {
                    Object obj6 = N.get(i2);
                    i2++;
                    gs3 gs3Var = (gs3) obj6;
                    s65Var.a(new lt3(F0.h, gs3Var, u0, F0.f.a.U, false), 44, new tj3(xi2Var, gs3Var, (byte) 20));
                }
                s65Var.setFocusableInTouchMode(true);
                s65Var.setOnKeyListener(new w02(s65Var, (byte) 3));
                s65Var.U = u02Var;
                frameLayout.addView(s65Var, new FrameLayout.LayoutParams(-1, -1));
                s65Var.requestFocus();
                s65Var.g();
                break;
            case 21:
                c cVar2 = (c) obj5;
                yse yseVar = (yse) obj4;
                ose oseVar = (ose) obj2;
                ate ateVar = (ate) obj;
                ChatActivityEnterView chatActivityEnterView2 = cVar2.a;
                ut8 h6 = chatActivityEnterView2.H3.h6(yseVar, (h3a) obj3);
                if (h6 == null) {
                    an.F2(yseVar);
                    break;
                } else {
                    int M02 = chatActivityEnterView2.M0(fqd.y8);
                    ArrayList N2 = chatActivityEnterView2.F0().N();
                    int size2 = N2.size();
                    int i16 = 0;
                    while (i16 < size2) {
                        Object obj7 = N2.get(i16);
                        i16++;
                        gs3 gs3Var2 = (gs3) obj7;
                        h6.e(new lt3(chatActivityEnterView2.getContext(), gs3Var2, M02, chatActivityEnterView2.U, false), 48, new u02(oseVar, gs3Var2, false ? 1 : 0));
                    }
                    h6.M = new u02(cVar2, yseVar, b2);
                    chatActivityEnterView2.w1 = true;
                    ChatActivityEnterView.RecordCircle recordCircle = chatActivityEnterView2.F2;
                    if (recordCircle != null) {
                        recordCircle.invalidate();
                    }
                    Objects.requireNonNull(ateVar);
                    h6.N = new xi2(ateVar, (byte) 16);
                    int[] iArr4 = new int[2];
                    chatActivityEnterView2.getLocationInWindow(iArr4);
                    h6.I = iArr4[1];
                    h6.K = an.M(316.0f);
                    h6.o();
                    break;
                }
            case 22:
                pd2 pd2Var = (pd2) obj5;
                String str20 = (String) obj3;
                TLRPC.TL_error tL_error9 = (TLRPC.TL_error) obj4;
                TLObject tLObject8 = (TLObject) obj2;
                qwc qwcVar2 = (qwc) obj;
                pd2Var.l0 = 0;
                String str21 = pd2Var.m0;
                if (str21 != null && str21.equals(str20)) {
                    if (tL_error9 == null) {
                        if (tLObject8 instanceof TLRPC.TL_boolTrue) {
                            pd2Var.h.setText(oo6.a0("LinkAvailable", null, 2131748563, str20));
                            pd2Var.h.setTextColorByKey(fqd.q6);
                            pd2Var.o0 = true;
                            break;
                        }
                    } else if ("USERNAME_INVALID".equals(tL_error9.text) && qwcVar2.username.length() == 4) {
                        pd2Var.h.setText(oo6.M0(2131743103, null));
                        hrd.X(pd2Var.h.getTextView(), fqd.j7, null);
                        pd2Var.o0 = false;
                        break;
                    }
                    if (tL_error9 != null) {
                        if ("USERNAME_PURCHASE_AVAILABLE".equals(tL_error9.text)) {
                            int length3 = qwcVar2.username.length();
                            kd2 kd2Var = pd2Var.h;
                            if (length3 == 4) {
                                kd2Var.setText(oo6.M0(2131743102, null));
                            } else {
                                kd2Var.setText(oo6.M0(2131743106, null));
                            }
                            hrd.X(pd2Var.h.getTextView(), fqd.z6, null);
                        } else if ("CHANNELS_ADMIN_PUBLIC_TOO_MUCH".equals(tL_error9.text)) {
                            pd2Var.g0 = false;
                            pd2Var.o0();
                        }
                        pd2Var.o0 = false;
                    }
                    pd2Var.h.setText(oo6.M0(2131748551, null));
                    pd2Var.h.setTextColorByKey(fqd.j7);
                    pd2Var.o0 = false;
                }
                break;
            case 23:
                a();
                break;
            case 24:
                b();
                break;
            case 25:
                c();
                break;
            case 26:
                d();
                break;
            case 27:
                e();
                break;
            case 28:
                f();
                break;
            default:
                xf4 xf4Var = (xf4) obj5;
                TLObject tLObject9 = (TLObject) obj4;
                e5d e5dVar = (e5d) obj3;
                ArrayList arrayList2 = (ArrayList) obj2;
                HashMap hashMap3 = (HashMap) obj;
                ArrayList arrayList3 = new ArrayList();
                if (tLObject9 instanceof Vector) {
                    ArrayList arrayList4 = ((Vector) tLObject9).objects;
                    for (int i17 = 0; i17 < arrayList4.size(); i17++) {
                        if (arrayList4.get(i17) instanceof v1c) {
                            arrayList3.add((v1c) arrayList4.get(i17));
                        }
                    }
                }
                HashMap hashMap4 = new HashMap();
                for (int i18 = 0; i18 < Math.min(e5dVar.msg_id.size(), arrayList3.size()); i18++) {
                    Integer num = e5dVar.msg_id.get(i18);
                    num.getClass();
                    hashMap4.put(num, (v1c) arrayList3.get(i18));
                }
                int i19 = 0;
                for (int i20 = 0; i20 < e5dVar.msg_id.size(); i20++) {
                    wf4 wf4Var = (wf4) arrayList2.get(i20);
                    Integer num2 = e5dVar.msg_id.get(i20);
                    num2.getClass();
                    v1c v1cVar = (v1c) hashMap4.get(num2);
                    ege egeVar3 = (ege) hashMap3.get(wf4Var);
                    if (v1cVar != null && !v1cVar.need_check && egeVar3 != null) {
                        egeVar3.a(v1cVar);
                        i19++;
                        xf4Var.d.remove(wf4Var);
                    }
                }
                if (i19 > 0) {
                    q28.f(xf4Var.a).k(q28.H3, new Object[0]);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ jn7(m28 m28Var, Object obj, Object obj2, Object obj3, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = m28Var;
        this.d = obj;
        this.e = obj2;
        this.f = obj3;
        this.c = tL_error;
    }

    public /* synthetic */ jn7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public /* synthetic */ jn7(CameraController cameraController, CameraSession cameraSession, Runnable runnable, SurfaceTexture surfaceTexture, Runnable runnable2) {
        this.a = (byte) 12;
        this.b = cameraController;
        this.c = cameraSession;
        this.f = runnable;
        this.d = surfaceTexture;
        this.e = runnable2;
    }

    public /* synthetic */ jn7(TLObject tLObject, wp7 wp7Var, bx0 bx0Var, jp0 jp0Var, TLRPC.TL_error tL_error) {
        this.a = (byte) 4;
        this.d = tLObject;
        this.b = wp7Var;
        this.e = bx0Var;
        this.f = jp0Var;
        this.c = tL_error;
    }

    public /* synthetic */ jn7(TLRPC.TL_error tL_error, ege egeVar, TLObject tLObject, wp7 wp7Var, ege egeVar2, byte b) {
        this.a = b;
        this.c = tL_error;
        this.d = egeVar;
        this.e = tLObject;
        this.b = wp7Var;
        this.f = egeVar2;
    }

    public /* synthetic */ jn7(e eVar, String str, TLRPC.TL_error tL_error, TLObject tLObject, TLMethod tLMethod, byte b) {
        this.a = b;
        this.b = eVar;
        this.d = str;
        this.c = tL_error;
        this.e = tLObject;
        this.f = tLMethod;
    }
}
