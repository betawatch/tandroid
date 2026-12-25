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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class rn7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ rn7(ly0 ly0Var, TLObject tLObject, String[] strArr, TLRPC.TL_error tL_error, ef efVar) {
        this.a = (byte) 8;
        this.b = ly0Var;
        this.d = tLObject;
        this.e = strArr;
        this.c = tL_error;
        this.f = efVar;
    }

    private final void a() {
        xd2 xd2Var = (xd2) this.b;
        String str = (String) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        TLObject tLObject = (TLObject) this.e;
        TLMethod_channels_checkUsername tLMethod_channels_checkUsername = (TLMethod_channels_checkUsername) this.f;
        xd2Var.l0 = 0;
        String str2 = xd2Var.m0;
        if (str2 == null || !str2.equals(str)) {
            return;
        }
        if (tL_error == null) {
            if (tLObject instanceof TLRPC.TL_boolTrue) {
                xd2Var.h.setText(uo6.a0("LinkAvailable", null, 2131748563, str));
                xd2Var.h.setTextColorByKey(d7c.q6);
                xd2Var.o0 = true;
                return;
            }
        } else if ("USERNAME_INVALID".equals(tL_error.text) && tLMethod_channels_checkUsername.username.length() == 4) {
            xd2Var.h.setText(uo6.M0(2131743103, null));
            f8c.X(xd2Var.h.getTextView(), d7c.j7, null);
            xd2Var.o0 = false;
        }
        if (tL_error != null) {
            if ("USERNAME_PURCHASE_AVAILABLE".equals(tL_error.text)) {
                int length = tLMethod_channels_checkUsername.username.length();
                rd2 rd2Var = xd2Var.h;
                if (length == 4) {
                    rd2Var.setText(uo6.M0(2131743102, null));
                } else {
                    rd2Var.setText(uo6.M0(2131743106, null));
                }
                f8c.X(xd2Var.h.getTextView(), d7c.z6, null);
            } else if ("CHANNELS_ADMIN_PUBLIC_TOO_MUCH".equals(tL_error.text)) {
                xd2Var.g0 = false;
                xd2Var.n0();
            }
            xd2Var.o0 = false;
        }
        xd2Var.h.setText(uo6.M0(2131748551, null));
        xd2Var.h.setTextColorByKey(d7c.j7);
        xd2Var.o0 = false;
    }

    private final void b() {
        nk2 nk2Var = (nk2) this.b;
        ArrayList arrayList = (ArrayList) this.d;
        jv6 jv6Var = (jv6) this.e;
        ArrayList arrayList2 = (ArrayList) this.f;
        ArrayList arrayList3 = (ArrayList) this.c;
        wca wcaVar = nk2Var.h;
        ok2 ok2Var = nk2Var.H;
        if (ok2Var.r1) {
            nk2Var.s = false;
            nk2Var.d = arrayList;
            nk2Var.e = jv6Var;
            nk2Var.f = arrayList2;
            wcaVar.f(arrayList, null);
            if (!fh2.T(ok2Var.n)) {
                ArrayList arrayList4 = wcaVar.g;
                arrayList4.clear();
                arrayList4.addAll(arrayList3);
            }
            int i = nk2Var.r;
            nk2Var.f();
            if (nk2Var.r > i) {
                ok2Var.K0(i);
            }
            if (wcaVar.e() || nk2Var.r != 0) {
                return;
            }
            ok2Var.b.e(false, true);
        }
    }

    private final void c() {
        n13 n13Var = (n13) this.b;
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
                    TLRPC.TL_messages_stickerSet o0 = i57.e0(n13Var.r).o0(tL_inputStickerSetID, true);
                    if (o0 == null || o0.documents.size() < 120) {
                        arrayList.add(stickerSetCovered2);
                    }
                }
            }
            if (tL_messages_myStickers.sets.size() == tLMethod_messages_getMyStickers.limit) {
                tLMethod_messages_getMyStickers.offset_id = ((TLRPC.StickerSetCovered) y50.g(1, tL_messages_myStickers.sets)).set.id;
                ConnectionsManager.getInstance(n13Var.r).sendRequest(tLMethod_messages_getMyStickers, new dq0((Object) n13Var, (Object) arrayList, (Object) tLMethod_messages_getMyStickers, (byte) 20));
            }
        }
    }

    private final void d() {
        DictationAsr.b0((String) this.b, (boolean[]) this.d, (hmc) this.e, (z63) this.f, (bt3) this.c);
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
                cq7 cq7Var = (cq7) obj5;
                TLRPC.User user = (TLRPC.User) obj4;
                TLRPC.Chat chat = (TLRPC.Chat) obj3;
                op7 op7Var = (op7) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                e R = LaunchActivity.R();
                if (R != null && R.getParentActivity() != null) {
                    ph6 ph6Var = new ph6(11, cq7Var.currentAccount, null, R.getParentActivity(), R);
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(user);
                    ph6Var.p1(chat, arrayList, null, null, null);
                    ph6Var.show();
                }
                op7Var.b(tL_error);
                break;
            case 1:
                el.c0(((cq7) obj5).currentAccount, (TLRPC.TL_error) obj, (e) obj4, (TLMethod_channels_updateUsername) obj3, new Object[0]);
                ((Runnable) obj2).run();
                break;
            case 2:
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj;
                x0 x0Var = (x0) obj4;
                TLObject tLObject = (TLObject) obj3;
                cq7 cq7Var2 = (cq7) obj5;
                se seVar = (se) obj2;
                if (tL_error2 != null) {
                    x0Var.a(tL_error2);
                    break;
                } else if (tLObject instanceof TL_stories.TL_premium_myBoosts) {
                    TL_stories.TL_premium_myBoosts tL_premium_myBoosts = (TL_stories.TL_premium_myBoosts) tLObject;
                    cq7Var2.p4(tL_premium_myBoosts.users, false);
                    cq7Var2.i4(tL_premium_myBoosts.chats, false);
                    seVar.a(tL_premium_myBoosts);
                    break;
                }
                break;
            case 3:
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj;
                cxc cxcVar = (cxc) obj4;
                TLObject tLObject2 = (TLObject) obj3;
                cq7 cq7Var3 = (cq7) obj5;
                cxc cxcVar2 = (cxc) obj2;
                if (tL_error3 != null) {
                    cxcVar.a(tL_error3);
                    break;
                } else if (tLObject2 instanceof TL_stories.TL_premium_myBoosts) {
                    TL_stories.TL_premium_myBoosts tL_premium_myBoosts2 = (TL_stories.TL_premium_myBoosts) tLObject2;
                    cq7Var3.p4(tL_premium_myBoosts2.users, false);
                    cq7Var3.i4(tL_premium_myBoosts2.chats, false);
                    cxcVar2.a(tL_premium_myBoosts2);
                    break;
                }
                break;
            case 4:
                TLObject tLObject3 = (TLObject) obj4;
                cq7 cq7Var4 = (cq7) obj5;
                fx0 fx0Var = (fx0) obj3;
                mp0 mp0Var = (mp0) obj2;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj;
                if (tLObject3 instanceof TLRPC.TL_payments_checkedGiftCode) {
                    TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode = (TLRPC.TL_payments_checkedGiftCode) tLObject3;
                    cq7Var4.i4(tL_payments_checkedGiftCode.chats, false);
                    cq7Var4.p4(tL_payments_checkedGiftCode.users, false);
                    fx0Var.a(tL_payments_checkedGiftCode);
                }
                mp0Var.a(tL_error4);
                break;
            case 5:
                ly0 ly0Var = (ly0) obj5;
                String str5 = (String) obj4;
                TLRPC.TL_inputInvoiceSlug tL_inputInvoiceSlug = (TLRPC.TL_inputInvoiceSlug) obj3;
                TLObject tLObject4 = (TLObject) obj2;
                if (((TLRPC.TL_error) obj) != null) {
                    ly0Var.D(str5, "failed", false);
                    break;
                } else {
                    ly0Var.c.n(tL_inputInvoiceSlug, str5, tLObject4);
                    break;
                }
            case 6:
                ly0 ly0Var2 = (ly0) obj5;
                iy0 iy0Var = (iy0) obj3;
                String str6 = (String) obj2;
                String str7 = (String) obj;
                if (((TLObject) obj4) instanceof TLRPC.TL_boolTrue) {
                    Context context = ly0Var2.getContext();
                    String r = lvc.r(ly0Var2.b0);
                    final fx0 fx0Var2 = new fx0((Object) ly0Var2, (Object) iy0Var, (Object) str6, (Object) str7, (byte) 1);
                    HashMap hashMap = ks0.g;
                    ?? alertDialog$Builder = new AlertDialog$Builder(context);
                    String M0 = uo6.M0(2131753050, null);
                    ef efVar = alertDialog$Builder.a;
                    efVar.V = M0;
                    efVar.X = cn.W2(uo6.a0(null, null, 2131753051, r));
                    ?? linearLayout = new LinearLayout(context);
                    linearLayout.setPadding(cn.M(22.0f), 0, cn.M(22.0f), 0);
                    linearLayout.setOrientation(0);
                    ImageView imageView = new ImageView(context);
                    imageView.setScaleType(ImageView.ScaleType.CENTER);
                    int M = cn.M(44.0f);
                    int i4 = d7c.xi;
                    ShapeDrawable I = d7c.I(M, d7c.v0(null, i4, false));
                    b8c M2 = f8c.M(i4);
                    imageView.setBackground(I);
                    f8c.j(imageView, I, M2, null, null);
                    imageView.setImageResource(R.drawable.msg_round_file_s);
                    linearLayout.addView(imageView, eff.t(44, 44, 19, 0, 0, 10, 0));
                    ?? linearLayout2 = new LinearLayout(context);
                    linearLayout2.setOrientation(1);
                    TextView k = hd9.k(context, 1, 15.0f);
                    k.setTypeface(cn.o());
                    k.setText(str7);
                    f8c.X(k, d7c.h5, null);
                    linearLayout2.addView(k, eff.k(0.0f, 0.0f, 0.0f, 3.0f, -1, -2));
                    ?? kpVar = new kp(context, true, true, true);
                    kpVar.setTextSize(cn.M(12.0f));
                    SpannableString spannableString = new SpannableString("l");
                    do6 do6Var = new do6(cn.M(55.0f), kpVar);
                    int i5 = d7c.pe;
                    do6Var.a(d7c.q1(0.35f, d7c.v0(null, i5, false)), d7c.q1(0.075f, d7c.v0(null, i5, false)));
                    spannableString.setSpan(do6Var, 0, 1, 33);
                    kpVar.setText(spannableString);
                    c cVar = new c(kpVar, b3);
                    HashMap hashMap2 = ks0.h;
                    if (hashMap2.containsKey(str6)) {
                        Pair pair = (Pair) hashMap2.get(str6);
                        cVar.a((String) pair.first, (Long) pair.second);
                    } else {
                        new es0(str6, cVar).execute(str6);
                    }
                    f8c.U(kpVar, i5, null);
                    linearLayout2.addView(kpVar, eff.o(-1, 15));
                    linearLayout.addView(linearLayout2, eff.t(-1, -2, 23, 0, 0, 0, 2));
                    alertDialog$Builder.n(linearLayout);
                    final boolean[] zArr = new boolean[1];
                    alertDialog$Builder.g(uo6.M0(2131752532, null), new we() { // from class: ds0
                        @Override // we
                        public final void y(ef efVar2, int i6) {
                            byte b7 = b6;
                            fx0 fx0Var3 = fx0Var2;
                            boolean[] zArr2 = zArr;
                            switch (b7) {
                                case 0:
                                    if (!zArr2[0]) {
                                        fx0Var3.a(Boolean.FALSE);
                                        zArr2[0] = true;
                                        break;
                                    }
                                    break;
                                default:
                                    if (!zArr2[0]) {
                                        fx0Var3.a(Boolean.TRUE);
                                        zArr2[0] = true;
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    alertDialog$Builder.j(uo6.M0(2131753052, null), new we() { // from class: ds0
                        @Override // we
                        public final void y(ef efVar2, int i6) {
                            byte b7 = b5;
                            fx0 fx0Var3 = fx0Var2;
                            boolean[] zArr2 = zArr;
                            switch (b7) {
                                case 0:
                                    if (!zArr2[0]) {
                                        fx0Var3.a(Boolean.FALSE);
                                        zArr2[0] = true;
                                        break;
                                    }
                                    break;
                                default:
                                    if (!zArr2[0]) {
                                        fx0Var3.a(Boolean.TRUE);
                                        zArr2[0] = true;
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    efVar.setOnDismissListener(new ch(zArr, fx0Var2, (byte) 5));
                    efVar.show();
                    break;
                } else {
                    ly0Var2.u(iy0Var, "file_download_requested", ly0.x("cancelled", "status"));
                    break;
                }
            case 7:
                ly0 ly0Var3 = (ly0) obj5;
                iy0 iy0Var2 = (iy0) obj3;
                String str8 = (String) obj2;
                String str9 = (String) obj;
                if (((WebView) obj4) != ly0Var3.a || !ly0Var3.m(iy0Var2)) {
                    ly0Var3.e("onBotWebMessage ignored after document change");
                    break;
                } else {
                    ly0Var3.C(ly0Var3.v0, iy0Var2, str8, str9);
                    break;
                }
            case 8:
                ly0 ly0Var4 = (ly0) obj5;
                TLObject tLObject5 = (TLObject) obj4;
                String[] strArr = (String[]) obj3;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj;
                ef efVar2 = (ef) obj2;
                if (tLObject5 != null) {
                    strArr[0] = "allowed";
                    if (tLObject5 instanceof TLRPC.Updates) {
                        cq7.w1(ly0Var4.Q).e4((TLRPC.Updates) tLObject5, false);
                    }
                }
                if (tL_error5 != null) {
                    ly0Var4.Y(tL_error5.text);
                }
                efVar2.dismiss();
                break;
            case 9:
                String str10 = (String) obj4;
                String str11 = (String) obj3;
                String str12 = (String) obj2;
                String str13 = (String) obj;
                gy0 gy0Var = ((fy0) obj5).a;
                try {
                    DownloadManager.Request request = new DownloadManager.Request(Uri.parse(str10));
                    request.setMimeType(str11);
                    request.addRequestHeader("User-Agent", str12);
                    request.setDescription(uo6.M0(2131742274, null));
                    request.setTitle(str13);
                    request.setNotificationVisibility(1);
                    request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, str13);
                    DownloadManager downloadManager = (DownloadManager) gy0Var.getContext().getSystemService("download");
                    if (downloadManager != null) {
                        downloadManager.enqueue(request);
                    }
                    ly0 ly0Var5 = gy0Var.U;
                    if (ly0Var5 != null) {
                        new b61(ly0Var5, ly0Var5.e).Q(R.raw.ic_download, 36, cn.W2(uo6.a0(null, null, 2131742273, str13))).k(true);
                        break;
                    }
                } catch (Exception e) {
                    rk4.g(e, true);
                    return;
                }
                break;
            case 10:
                BotWebViewContainer$WebViewProxy botWebViewContainer$WebViewProxy = (BotWebViewContainer$WebViewProxy) obj5;
                String str14 = (String) obj4;
                byte[] bArr = (byte[]) obj3;
                String str15 = (String) obj2;
                String str16 = (String) obj;
                gy0 gy0Var2 = botWebViewContainer$WebViewProxy.b;
                if (botWebViewContainer$WebViewProxy.a != null) {
                    long currentTimeMillis = System.currentTimeMillis();
                    ly0 ly0Var6 = botWebViewContainer$WebViewProxy.a;
                    if (currentTimeMillis - ly0Var6.T > 10000) {
                        gy0Var2.c("window.navigator.__share__receive(\"security\")");
                        break;
                    } else {
                        ly0Var6.T = 0L;
                        Context context2 = gy0Var2.getContext();
                        Activity X = cn.X(context2);
                        if (X == null && (launchActivity = LaunchActivity.N1) != null) {
                            X = launchActivity;
                        }
                        if (context2 == null || X == null || !(X instanceof LaunchActivity) || X.isFinishing() || !gy0Var2.isAttachedToWindow()) {
                            gy0Var2.c("window.navigator.__share__receive(\"security\")");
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
                                    rk4.g(e, true);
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
                                    launchActivity2.w1 = new fj2(botWebViewContainer$WebViewProxy, (byte) 8);
                                    launchActivity2.startActivityForResult(Intent.createChooser(intent, uo6.M0(2131745015, null)), 521);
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
                                        File B = mk4.B(4);
                                        StringBuilder sb3 = new StringBuilder();
                                        sb3.append(mk4.s(str15 == null ? "file" : str15));
                                        sb3.append(b6 > 0 ? pl4.p(b6, " (", ")") : "");
                                        file = new File(B, sb3.toString());
                                        b6++;
                                    } else {
                                        try {
                                            FileOutputStream fileOutputStream = new FileOutputStream(file);
                                            fileOutputStream.write(bArr);
                                            fileOutputStream.close();
                                        } catch (Exception e5) {
                                            rk4.g(e5, true);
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
                                            rk4.g(e6, true);
                                        }
                                    }
                                }
                            } else {
                                intent2.setType("text/plain");
                            }
                            launchActivity2.w1 = new fj2(botWebViewContainer$WebViewProxy, (byte) 8);
                            launchActivity2.startActivityForResult(Intent.createChooser(intent2, uo6.M0(2131745015, null)), 521);
                        }
                    }
                }
                break;
            case 11:
                ya1 ya1Var = (ya1) obj5;
                ea1 ea1Var = (ea1) obj4;
                TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = (TLRPC.TL_documentAttributeAudio) obj3;
                ea1Var.e.b = false;
                tL_documentAttributeAudio.title = (String) obj2;
                tL_documentAttributeAudio.performer = (String) obj;
                o4d o4dVar = ya1Var.n;
                for (int i6 = 0; i6 < o4dVar.getViewPages().length; i6++) {
                    un9 a = ya1Var.a(o4dVar.getViewPages()[i6]);
                    if (a != null && ((ka1) a.getAdapter()).d == 3) {
                        ka1 ka1Var = (ka1) a.getAdapter();
                        int i7 = 0;
                        while (true) {
                            if (i7 >= ka1Var.e.size()) {
                                break;
                            } else if (((ra1) ka1Var.e.get(i7)).d == ea1Var) {
                                ka1Var.g(i7);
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
                yh1 yh1Var = (yh1) obj5;
                String str17 = (String) obj4;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj;
                TLObject tLObject6 = (TLObject) obj3;
                TLMethod_account_checkUsername tLMethod_account_checkUsername = (TLMethod_account_checkUsername) obj2;
                yh1Var.e = 0;
                String str18 = yh1Var.f;
                if (str18 != null && str18.equals(str17)) {
                    if (tL_error6 != null || !(tLObject6 instanceof TLRPC.TL_boolTrue)) {
                        if (yh1Var.K != null) {
                            if (tL_error6 != null && "USERNAME_INVALID".equals(tL_error6.text) && tLMethod_account_checkUsername.username.length() == 4) {
                                yh1Var.K.setText(uo6.M0(2131743103, null));
                                wh1 wh1Var = yh1Var.K;
                                int i8 = d7c.j7;
                                wh1Var.setTag(Integer.valueOf(i8));
                                f8c.X(yh1Var.K, i8, null);
                            } else if (tL_error6 == null || !"USERNAME_PURCHASE_AVAILABLE".equals(tL_error6.text)) {
                                yh1Var.K.setText(uo6.M0(2131743107, null));
                                wh1 wh1Var2 = yh1Var.K;
                                int i9 = d7c.j7;
                                wh1Var2.setTag(Integer.valueOf(i9));
                                f8c.X(yh1Var.K, i9, null);
                            } else {
                                int length = tLMethod_account_checkUsername.username.length();
                                wh1 wh1Var3 = yh1Var.K;
                                if (length == 4) {
                                    wh1Var3.setText(uo6.M0(2131743102, null));
                                } else {
                                    wh1Var3.setText(uo6.M0(2131743106, null));
                                }
                                wh1 wh1Var4 = yh1Var.K;
                                int i10 = d7c.z6;
                                wh1Var4.setTag(Integer.valueOf(i10));
                                f8c.X(yh1Var.K, i10, null);
                            }
                            xh1 xh1Var = yh1Var.J;
                            if (xh1Var != null) {
                                int i11 = xh1.f;
                                xh1Var.a();
                                break;
                            }
                        }
                    } else {
                        wh1 wh1Var5 = yh1Var.K;
                        if (wh1Var5 != null) {
                            wh1Var5.setText(uo6.a0("UsernameAvailable", null, 2131743116, str17));
                            wh1 wh1Var6 = yh1Var.K;
                            int i12 = d7c.q6;
                            wh1Var6.setTag(Integer.valueOf(i12));
                            f8c.X(yh1Var.K, i12, null);
                            xh1 xh1Var2 = yh1Var.J;
                            if (xh1Var2 != null) {
                                int i13 = xh1.f;
                                xh1Var2.a();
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
                yi1 yi1Var = ((ti1) obj5).a.n;
                yi1Var.F0 = false;
                yi1Var.D0.put(((TLRPC.TL_chatInviteExported) obj4).link, tL_messages_exportedChatInvite == null ? 0 : tL_messages_exportedChatInvite);
                if (!zArr2[0]) {
                    efVar3.dismiss();
                    if (tL_messages_exportedChatInvite != null) {
                        yi1Var.m1(tL_messages_exportedChatInvite, yi1Var.E0);
                        break;
                    } else {
                        yw2.v(null, 2131748552, b61.b0(yi1Var), R.raw.linkbroken, 36);
                        break;
                    }
                }
                break;
            case 15:
                yk1 yk1Var = (yk1) obj5;
                boolean[] zArr3 = (boolean[]) obj4;
                int[] iArr = (int[]) obj3;
                int[] iArr2 = (int[]) obj2;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) obj;
                yk1Var.getClass();
                if (!zArr3[0] && (i = iArr[0]) < iArr2[0]) {
                    if (tL_error7 != null) {
                        zArr3[0] = true;
                        if ("BOOSTS_REQUIRED".equals(tL_error7.text)) {
                            yk1Var.getMessagesController().I0().b(yk1Var.a, yk1Var.c, new ck1(yk1Var, b5));
                            break;
                        } else {
                            yk1Var.T.setLoading(false);
                            b61.b0(yk1Var).Q(R.raw.error, 36, uo6.a0(null, null, 2131743327, tL_error7.text)).j();
                            break;
                        }
                    } else {
                        int i14 = i + 1;
                        iArr[0] = i14;
                        if (i14 == iArr2[0]) {
                            yk1Var.finishFragment();
                            e eVar = yk1Var.p0;
                            if (eVar != null) {
                                if (eVar instanceof id2) {
                                    ((id2) eVar).B0();
                                }
                                yw2.v(null, yk1Var.d ? 2131749140 : 2131752396, b61.b0(yk1Var.p0), R.raw.contact_check, 36);
                                yk1Var.p0 = null;
                            }
                            yk1Var.T.setLoading(false);
                            break;
                        }
                    }
                }
                break;
            case 16:
                jl1 jl1Var = (jl1) obj5;
                String str19 = (String) obj4;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) obj;
                TLObject tLObject7 = (TLObject) obj3;
                TLMethod_channels_checkUsername tLMethod_channels_checkUsername = (TLMethod_channels_checkUsername) obj2;
                jl1Var.a0 = 0;
                String str20 = jl1Var.b0;
                if (str20 != null && str20.equals(str19)) {
                    if (tL_error8 == null) {
                        if (tLObject7 instanceof TLRPC.TL_boolTrue) {
                            jl1Var.Y.setText(uo6.a0("LinkAvailable", null, 2131748563, str19));
                            wh1 wh1Var7 = jl1Var.Y;
                            int i15 = d7c.q6;
                            wh1Var7.setTag(Integer.valueOf(i15));
                            f8c.X(jl1Var.Y, i15, null);
                            jl1Var.d0 = true;
                            break;
                        }
                    } else if ("USERNAME_INVALID".equals(tL_error8.text) && tLMethod_channels_checkUsername.username.length() == 4) {
                        jl1Var.Y.setText(uo6.M0(2131743103, null));
                        f8c.X(jl1Var.Y, d7c.j7, null);
                        jl1Var.d0 = false;
                        break;
                    }
                    if (tL_error8 != null) {
                        if ("USERNAME_PURCHASE_AVAILABLE".equals(tL_error8.text)) {
                            int length2 = tLMethod_channels_checkUsername.username.length();
                            wh1 wh1Var8 = jl1Var.Y;
                            if (length2 == 4) {
                                wh1Var8.setText(uo6.M0(2131743102, null));
                            } else {
                                wh1Var8.setText(uo6.M0(2131743106, null));
                            }
                            f8c.X(jl1Var.Y, d7c.z6, null);
                        } else if ("CHANNELS_ADMIN_PUBLIC_TOO_MUCH".equals(tL_error8.text)) {
                            f8c.X(jl1Var.Y, d7c.j7, null);
                            jl1Var.n0 = false;
                            jl1Var.r0();
                        }
                        jl1Var.d0 = false;
                    }
                    f8c.X(jl1Var.Y, d7c.j7, null);
                    jl1Var.Y.setText(uo6.M0(2131748551, null));
                    jl1Var.d0 = false;
                }
                break;
            case 17:
                ((wx1) obj5).n9((View) obj4, (boolean[]) obj3, (o8) obj2, (View) obj);
                break;
            case 18:
                wx1 wx1Var = (wx1) obj5;
                boolean[] zArr4 = (boolean[]) obj4;
                boolean[] zArr5 = (boolean[]) obj3;
                ImageView imageView2 = (ImageView) obj2;
                ImageView imageView3 = (ImageView) obj;
                if (!zArr4[0]) {
                    zArr4[0] = true;
                    long[] jArr = {-1};
                    br1 br1Var = new br1(jArr, zArr5, imageView2, imageView3);
                    TLMethod_messages_rateTranscribedAudio tLMethod_messages_rateTranscribedAudio = new TLMethod_messages_rateTranscribedAudio();
                    tLMethod_messages_rateTranscribedAudio.msg_id = wx1Var.z5.i1();
                    tLMethod_messages_rateTranscribedAudio.peer = wx1Var.getMessagesController().q1(wx1Var.z5.k.peer_id);
                    tLMethod_messages_rateTranscribedAudio.transcription_id = wx1Var.z5.k.voiceTranscriptionId;
                    tLMethod_messages_rateTranscribedAudio.good = zArr5[0];
                    wx1Var.getConnectionsManager().sendRequest(tLMethod_messages_rateTranscribedAudio, new dq0(wx1Var, br1Var, jArr, b2));
                    cn.h3(br1Var, 150L);
                    break;
                }
                break;
            case 19:
                gx1 gx1Var = (gx1) obj5;
                ef[] efVarArr = (ef[]) obj3;
                qh7 qh7Var = (qh7) obj2;
                n1 n1Var = (n1) obj;
                wx1 wx1Var2 = gx1Var.a;
                if (((TLRPC.Message) obj4).suggested_post.schedule_date == 0) {
                    efVarArr[0].setOnDismissListener(null);
                    h01 h01Var = (h01) el.Q(wx1Var2.getParentActivity(), 0L, new e31((Object) gx1Var, (Object) qh7Var, (byte) 18), wx1Var2.getResourceProvider(), 1).b;
                    h01Var.show();
                    h01Var.setOnDismissListener(n1Var);
                    break;
                } else {
                    wx1Var2.getMessagesController().t(qh7Var.k.id, 0, im3.n(qh7Var.k.peer_id), null, false);
                    break;
                }
            case 20:
                c cVar2 = (c) obj5;
                FrameLayout frameLayout = (FrameLayout) obj4;
                f12 f12Var = (f12) obj3;
                ChatActivityEnterView chatActivityEnterView = cVar2.a;
                float f = ChatActivityEnterView.s9;
                st3 F0 = chatActivityEnterView.F0();
                b12 b12Var = new b12(cVar2, frameLayout, b5);
                fj2 fj2Var = new fj2((p9d) obj2, b2);
                a12 a12Var = new a12((j9d) obj, frameLayout, b4);
                F0.m();
                Context context3 = F0.h;
                z6c z6cVar = F0.n;
                w65 w65Var = new w65(context3, f12Var, z6cVar, b12Var);
                int[] iArr3 = new int[2];
                f12Var.getLocationInWindow(iArr3);
                w65Var.f0 = iArr3[1] > cn.q.y / 2;
                w65Var.d0 = true;
                w65Var.P = cn.M(220.0f);
                w65Var.O = d7c.q1(0.74f, d7c.u0(d7c.X5, z6cVar));
                w65Var.n = cn.M(292.0f);
                int u0 = d7c.u0(d7c.A6, z6cVar);
                ArrayList N = F0.N();
                int size = N.size();
                while (i3 < size) {
                    Object obj6 = N.get(i3);
                    i3++;
                    ls3 ls3Var = (ls3) obj6;
                    w65Var.a(new rt3(F0.h, ls3Var, u0, F0.f.a.U, false), 44, new bk3(fj2Var, ls3Var, (byte) 20));
                }
                w65Var.setFocusableInTouchMode(true);
                w65Var.setOnKeyListener(new c12(w65Var, (byte) 3));
                w65Var.U = a12Var;
                frameLayout.addView(w65Var, new FrameLayout.LayoutParams(-1, -1));
                w65Var.requestFocus();
                w65Var.g();
                break;
            case 21:
                c cVar3 = (c) obj5;
                v9d v9dVar = (v9d) obj4;
                m9d m9dVar = (m9d) obj2;
                x9d x9dVar = (x9d) obj;
                ChatActivityEnterView chatActivityEnterView2 = cVar3.a;
                yt8 g6 = chatActivityEnterView2.H3.g6(v9dVar, (m3a) obj3);
                if (g6 == null) {
                    cn.F2(v9dVar);
                    break;
                } else {
                    int M02 = chatActivityEnterView2.M0(d7c.y8);
                    ArrayList N2 = chatActivityEnterView2.F0().N();
                    int size2 = N2.size();
                    int i16 = 0;
                    while (i16 < size2) {
                        Object obj7 = N2.get(i16);
                        i16++;
                        ls3 ls3Var2 = (ls3) obj7;
                        g6.e(new rt3(chatActivityEnterView2.getContext(), ls3Var2, M02, chatActivityEnterView2.U, false), 48, new a12(m9dVar, ls3Var2, b6));
                    }
                    g6.M = new a12(cVar3, v9dVar, b5);
                    chatActivityEnterView2.w1 = true;
                    ChatActivityEnterView.RecordCircle recordCircle = chatActivityEnterView2.F2;
                    if (recordCircle != null) {
                        recordCircle.invalidate();
                    }
                    Objects.requireNonNull(x9dVar);
                    g6.N = new fj2(x9dVar, b3);
                    int[] iArr4 = new int[2];
                    chatActivityEnterView2.getLocationInWindow(iArr4);
                    g6.I = iArr4[1];
                    g6.K = cn.M(316.0f);
                    g6.o();
                    break;
                }
            case 22:
                a();
                break;
            case 23:
                ((bi2) obj5).s0((TLRPC.TL_error) obj, (TLRPC.TL_inputCheckPasswordSRP) obj4, (TwoStepVerificationActivity) obj3, (TLMethod_channels_editCreator_layer222) obj2);
                break;
            case 24:
                mj2 mj2Var = (mj2) obj5;
                TL_account.Tl_chatThemes tl_chatThemes = (TL_account.Tl_chatThemes) obj4;
                ArrayList arrayList2 = (ArrayList) obj3;
                ArrayList arrayList3 = (ArrayList) obj2;
                wi2 wi2Var = (wi2) obj;
                lj2 lj2Var = mj2Var.f;
                lj2Var.e = tl_chatThemes.next_offset;
                lj2Var.a = tl_chatThemes.hash;
                lj2Var.b = System.currentTimeMillis();
                ArrayList arrayList4 = (ArrayList) lj2Var.d;
                if (arrayList4 == null) {
                    lj2Var.d = new ArrayList(arrayList2);
                } else {
                    arrayList4.addAll(arrayList2);
                }
                if (TextUtils.isEmpty(tl_chatThemes.next_offset)) {
                    lj2Var.c = true;
                }
                int size3 = arrayList2.size();
                int i17 = 0;
                while (i17 < size3) {
                    Object obj8 = arrayList2.get(i17);
                    i17++;
                    f64 f64Var = (f64) obj8;
                    HashMap hashMap3 = mj2Var.e;
                    k8c k8cVar = f64Var.c;
                    if (k8cVar == null) {
                        str4 = null;
                    } else {
                        str4 = k8cVar.b;
                        if (str4 == null) {
                            str4 = k8cVar.a;
                        }
                    }
                    hashMap3.put(str4, f64Var);
                }
                int size4 = arrayList3.size();
                while (i2 < size4) {
                    Object obj9 = arrayList3.get(i2);
                    i2++;
                    TLRPC.TL_chatThemeUniqueGift tL_chatThemeUniqueGift = (TLRPC.TL_chatThemeUniqueGift) obj9;
                    mj2Var.r(im3.n(tL_chatThemeUniqueGift.gift.theme_peer), tL_chatThemeUniqueGift.gift.slug);
                }
                wi2Var.onComplete(null);
                break;
            case 25:
                b();
                break;
            case 26:
                c();
                break;
            case 27:
                ((eq3) obj5).x4((TLObject) obj4, (TLRPC.UserFull) obj3, (TL_account.TL_birthday) obj2, (TLRPC.TL_error) obj);
                break;
            case 28:
                d();
                break;
            default:
                dg4 dg4Var = (dg4) obj5;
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
                    cg4 cg4Var = (cg4) arrayList5.get(i21);
                    Integer num2 = tLMethod_messages_getFactCheck.msg_id.get(i21);
                    num2.getClass();
                    TLRPC.TL_factCheck tL_factCheck = (TLRPC.TL_factCheck) hashMap5.get(num2);
                    cxc cxcVar3 = (cxc) hashMap4.get(cg4Var);
                    if (tL_factCheck != null && !tL_factCheck.need_check && cxcVar3 != null) {
                        cxcVar3.a(tL_factCheck);
                        i20++;
                        dg4Var.d.remove(cg4Var);
                    }
                }
                if (i20 > 0) {
                    v28.f(dg4Var.a).k(v28.H3, new Object[0]);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ rn7(byte b, Object obj, Object obj2, Object obj3, Object obj4, TLRPC.TL_error tL_error) {
        this.a = b;
        this.b = obj;
        this.c = tL_error;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    public /* synthetic */ rn7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.c = obj5;
    }

    public /* synthetic */ rn7(TLObject tLObject, cq7 cq7Var, fx0 fx0Var, mp0 mp0Var, TLRPC.TL_error tL_error) {
        this.a = (byte) 4;
        this.d = tLObject;
        this.b = cq7Var;
        this.e = fx0Var;
        this.f = mp0Var;
        this.c = tL_error;
    }

    public /* synthetic */ rn7(TLRPC.TL_error tL_error, cxc cxcVar, TLObject tLObject, cq7 cq7Var, cxc cxcVar2, byte b) {
        this.a = b;
        this.c = tL_error;
        this.d = cxcVar;
        this.e = tLObject;
        this.b = cq7Var;
        this.f = cxcVar2;
    }

    public /* synthetic */ rn7(e eVar, String str, TLRPC.TL_error tL_error, TLObject tLObject, TLMethod tLMethod, byte b) {
        this.a = b;
        this.b = eVar;
        this.d = str;
        this.c = tL_error;
        this.e = tLObject;
        this.f = tLMethod;
    }
}
