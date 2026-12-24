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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class di7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ di7(vw0 vw0Var, TLObject tLObject, String[] strArr, TLRPC.TL_error tL_error, de deVar) {
        this.a = (byte) 8;
        this.b = vw0Var;
        this.d = tLObject;
        this.e = strArr;
        this.c = tL_error;
        this.f = deVar;
    }

    private final void a() {
        tb2 tb2Var = (tb2) this.b;
        String str = (String) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        TLObject tLObject = (TLObject) this.e;
        TLMethod_channels_checkUsername tLMethod_channels_checkUsername = (TLMethod_channels_checkUsername) this.f;
        tb2Var.i0 = 0;
        String str2 = tb2Var.j0;
        if (str2 == null || !str2.equals(str)) {
            return;
        }
        if (tL_error == null) {
            if (tLObject instanceof TLRPC.TL_boolTrue) {
                tb2Var.h.setText(wi6.a0("LinkAvailable", null, 2131748593, str));
                tb2Var.h.setTextColorByKey(p0c.q6);
                tb2Var.l0 = true;
                return;
            }
        } else if ("USERNAME_INVALID".equals(tL_error.text) && tLMethod_channels_checkUsername.username.length() == 4) {
            tb2Var.h.setText(wi6.M0(2131743131, null));
            r1c.X(tb2Var.h.getTextView(), p0c.j7, null);
            tb2Var.l0 = false;
        }
        if (tL_error != null) {
            if ("USERNAME_PURCHASE_AVAILABLE".equals(tL_error.text)) {
                int length = tLMethod_channels_checkUsername.username.length();
                nb2 nb2Var = tb2Var.h;
                if (length == 4) {
                    nb2Var.setText(wi6.M0(2131743130, null));
                } else {
                    nb2Var.setText(wi6.M0(2131743134, null));
                }
                r1c.X(tb2Var.h.getTextView(), p0c.z6, null);
            } else if ("CHANNELS_ADMIN_PUBLIC_TOO_MUCH".equals(tL_error.text)) {
                tb2Var.d0 = false;
                tb2Var.g0();
            }
            tb2Var.l0 = false;
        }
        tb2Var.h.setText(wi6.M0(2131748581, null));
        tb2Var.h.setTextColorByKey(p0c.j7);
        tb2Var.l0 = false;
    }

    private final void b() {
        ii2 ii2Var = (ii2) this.b;
        ArrayList arrayList = (ArrayList) this.d;
        kp6 kp6Var = (kp6) this.e;
        ArrayList arrayList2 = (ArrayList) this.f;
        ArrayList arrayList3 = (ArrayList) this.c;
        m6a m6aVar = ii2Var.h;
        ji2 ji2Var = ii2Var.E;
        if (ji2Var.o1) {
            ii2Var.s = false;
            ii2Var.d = arrayList;
            ii2Var.e = kp6Var;
            ii2Var.f = arrayList2;
            m6aVar.f(arrayList, null);
            if (!bf2.T(ji2Var.n)) {
                ArrayList arrayList4 = m6aVar.g;
                arrayList4.clear();
                arrayList4.addAll(arrayList3);
            }
            int i = ii2Var.r;
            ii2Var.f();
            if (ii2Var.r > i) {
                ji2Var.D0(i);
            }
            if (m6aVar.e() || ii2Var.r != 0) {
                return;
            }
            ji2Var.b.e(false, true);
        }
    }

    private final void c() {
        fz2 fz2Var = (fz2) this.b;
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
                    TLRPC.TL_messages_stickerSet o0 = uz6.e0(fz2Var.r).o0(tL_inputStickerSetID, true);
                    if (o0 == null || o0.documents.size() < 120) {
                        arrayList.add(stickerSetCovered2);
                    }
                }
            }
            if (tL_messages_myStickers.sets.size() == tLMethod_messages_getMyStickers.limit) {
                tLMethod_messages_getMyStickers.offset_id = ((TLRPC.StickerSetCovered) o40.h(1, tL_messages_myStickers.sets)).set.id;
                ConnectionsManager.getInstance(fz2Var.r).sendRequest(tLMethod_messages_getMyStickers, new mo0((Object) fz2Var, (Object) arrayList, (Object) tLMethod_messages_getMyStickers, (byte) 20));
            }
        }
    }

    private final void d() {
        DictationAsr.b0((String) this.b, (boolean[]) this.d, (rfc) this.e, (ue3) this.f, (lp3) this.c);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:279:0x06ce  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x06d5  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x06e3  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x0703  */
    /* JADX WARN: Removed duplicated region for block: B:331:0x079f  */
    /* JADX WARN: Type inference failed for: r11v2, types: [int] */
    /* JADX WARN: Type inference failed for: r2v10, types: [org.telegram.ui.ActionBar.AlertDialog$Builder] */
    /* JADX WARN: Type inference failed for: r3v13, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r5v12, types: [android.view.View, java.lang.Object, jo] */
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
        JSONObject jSONObject;
        LaunchActivity launchActivity;
        int i;
        String str4;
        byte b = this.a;
        byte b2 = 18;
        byte b3 = 17;
        final byte b4 = 1;
        final byte b5 = 0;
        int i2 = 0;
        int i3 = 0;
        Object obj = this.c;
        Object obj2 = this.f;
        Object obj3 = this.e;
        Object obj4 = this.d;
        Object obj5 = this.b;
        switch (b) {
            case 0:
                pk7 pk7Var = (pk7) obj5;
                TLRPC.User user = (TLRPC.User) obj4;
                TLRPC.Chat chat = (TLRPC.Chat) obj3;
                bk7 bk7Var = (bk7) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                e R = LaunchActivity.R();
                if (R != null && R.getParentActivity() != null) {
                    qb6 qb6Var = new qb6(11, pk7Var.currentAccount, null, R.getParentActivity(), R);
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(user);
                    qb6Var.p1(chat, arrayList, null, null, null);
                    qb6Var.show();
                }
                bk7Var.b(tL_error);
                break;
            case 1:
                dk.c0(((pk7) obj5).currentAccount, (TLRPC.TL_error) obj, (e) obj4, (TLMethod_channels_updateUsername) obj3, new Object[0]);
                ((Runnable) obj2).run();
                break;
            case 2:
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj;
                y0 y0Var = (y0) obj4;
                TLObject tLObject = (TLObject) obj3;
                pk7 pk7Var2 = (pk7) obj5;
                rd rdVar = (rd) obj2;
                if (tL_error2 != null) {
                    y0Var.a(tL_error2);
                    break;
                } else if (tLObject instanceof TL_stories.TL_premium_myBoosts) {
                    TL_stories.TL_premium_myBoosts tL_premium_myBoosts = (TL_stories.TL_premium_myBoosts) tLObject;
                    pk7Var2.m4(tL_premium_myBoosts.users, false);
                    pk7Var2.f4(tL_premium_myBoosts.chats, false);
                    rdVar.a(tL_premium_myBoosts);
                    break;
                }
                break;
            case 3:
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj;
                cqc cqcVar = (cqc) obj4;
                TLObject tLObject2 = (TLObject) obj3;
                pk7 pk7Var3 = (pk7) obj5;
                cqc cqcVar2 = (cqc) obj2;
                if (tL_error3 != null) {
                    cqcVar.a(tL_error3);
                    break;
                } else if (tLObject2 instanceof TL_stories.TL_premium_myBoosts) {
                    TL_stories.TL_premium_myBoosts tL_premium_myBoosts2 = (TL_stories.TL_premium_myBoosts) tLObject2;
                    pk7Var3.m4(tL_premium_myBoosts2.users, false);
                    pk7Var3.f4(tL_premium_myBoosts2.chats, false);
                    cqcVar2.a(tL_premium_myBoosts2);
                    break;
                }
                break;
            case 4:
                TLObject tLObject3 = (TLObject) obj4;
                pk7 pk7Var4 = (pk7) obj5;
                pv0 pv0Var = (pv0) obj3;
                un0 un0Var = (un0) obj2;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj;
                if (tLObject3 instanceof TLRPC.TL_payments_checkedGiftCode) {
                    TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode = (TLRPC.TL_payments_checkedGiftCode) tLObject3;
                    pk7Var4.f4(tL_payments_checkedGiftCode.chats, false);
                    pk7Var4.m4(tL_payments_checkedGiftCode.users, false);
                    pv0Var.a(tL_payments_checkedGiftCode);
                }
                un0Var.a(tL_error4);
                break;
            case 5:
                vw0 vw0Var = (vw0) obj5;
                String str5 = (String) obj4;
                TLRPC.TL_inputInvoiceSlug tL_inputInvoiceSlug = (TLRPC.TL_inputInvoiceSlug) obj3;
                TLObject tLObject4 = (TLObject) obj2;
                if (((TLRPC.TL_error) obj) != null) {
                    vw0Var.D(str5, "failed", false);
                    break;
                } else {
                    vw0Var.c.n(tL_inputInvoiceSlug, str5, tLObject4);
                    break;
                }
            case 6:
                vw0 vw0Var2 = (vw0) obj5;
                sw0 sw0Var = (sw0) obj3;
                String str6 = (String) obj2;
                String str7 = (String) obj;
                if (((TLObject) obj4) instanceof TLRPC.TL_boolTrue) {
                    Context context = vw0Var2.getContext();
                    String r = moc.r(vw0Var2.V);
                    final pv0 pv0Var2 = new pv0((Object) vw0Var2, (Object) sw0Var, (Object) str6, (Object) str7, (byte) 1);
                    HashMap hashMap = tq0.g;
                    ?? alertDialog$Builder = new AlertDialog$Builder(context);
                    String M0 = wi6.M0(2131753082, null);
                    de deVar = alertDialog$Builder.a;
                    deVar.S = M0;
                    deVar.U = bm.W2(wi6.a0(null, null, 2131753083, r));
                    ?? linearLayout = new LinearLayout(context);
                    linearLayout.setPadding(bm.M(22.0f), 0, bm.M(22.0f), 0);
                    linearLayout.setOrientation(0);
                    ImageView imageView = new ImageView(context);
                    imageView.setScaleType(ImageView.ScaleType.CENTER);
                    int M = bm.M(44.0f);
                    int i4 = p0c.xi;
                    ShapeDrawable I = p0c.I(M, p0c.v0(null, i4, false));
                    n1c M2 = r1c.M(i4);
                    imageView.setBackground(I);
                    r1c.j(imageView, I, M2, null, null);
                    imageView.setImageResource(R.drawable.msg_round_file_s);
                    linearLayout.addView(imageView, o6f.t(44, 44, 19, 0, 0, 10, 0));
                    ?? linearLayout2 = new LinearLayout(context);
                    linearLayout2.setOrientation(1);
                    TextView textView = new TextView(context);
                    textView.setTextSize(1, 15.0f);
                    textView.setTypeface(bm.o());
                    textView.setText(str7);
                    r1c.X(textView, p0c.h5, null);
                    linearLayout2.addView(textView, o6f.k(0.0f, 0.0f, 0.0f, 3.0f, -1, -2));
                    ?? joVar = new jo(context, true, true, true);
                    joVar.setTextSize(bm.M(12.0f));
                    SpannableString spannableString = new SpannableString("l");
                    fi6 fi6Var = new fi6(bm.M(55.0f), joVar);
                    int i5 = p0c.pe;
                    fi6Var.a(p0c.p1(0.35f, p0c.v0(null, i5, false)), p0c.p1(0.075f, p0c.v0(null, i5, false)));
                    spannableString.setSpan(fi6Var, 0, 1, 33);
                    joVar.setText(spannableString);
                    c cVar = new c(joVar, (byte) 16);
                    HashMap hashMap2 = tq0.h;
                    if (hashMap2.containsKey(str6)) {
                        Pair pair = (Pair) hashMap2.get(str6);
                        cVar.a((String) pair.first, (Long) pair.second);
                    } else {
                        new nq0(str6, cVar).execute(str6);
                    }
                    r1c.U(joVar, i5, null);
                    linearLayout2.addView(joVar, o6f.o(-1, 15));
                    linearLayout.addView(linearLayout2, o6f.t(-1, -2, 23, 0, 0, 0, 2));
                    alertDialog$Builder.n(linearLayout);
                    final boolean[] zArr = new boolean[1];
                    alertDialog$Builder.g(wi6.M0(2131752564, null), new vd() { // from class: mq0
                        @Override // vd
                        public final void u(de deVar2, int i6) {
                            byte b6 = b5;
                            pv0 pv0Var3 = pv0Var2;
                            boolean[] zArr2 = zArr;
                            switch (b6) {
                                case 0:
                                    if (!zArr2[0]) {
                                        pv0Var3.a(Boolean.FALSE);
                                        zArr2[0] = true;
                                        break;
                                    }
                                    break;
                                default:
                                    if (!zArr2[0]) {
                                        pv0Var3.a(Boolean.TRUE);
                                        zArr2[0] = true;
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    alertDialog$Builder.j(wi6.M0(2131753084, null), new vd() { // from class: mq0
                        @Override // vd
                        public final void u(de deVar2, int i6) {
                            byte b6 = b4;
                            pv0 pv0Var3 = pv0Var2;
                            boolean[] zArr2 = zArr;
                            switch (b6) {
                                case 0:
                                    if (!zArr2[0]) {
                                        pv0Var3.a(Boolean.FALSE);
                                        zArr2[0] = true;
                                        break;
                                    }
                                    break;
                                default:
                                    if (!zArr2[0]) {
                                        pv0Var3.a(Boolean.TRUE);
                                        zArr2[0] = true;
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    deVar.setOnDismissListener(new bg(zArr, pv0Var2, (byte) 5));
                    deVar.show();
                    break;
                } else {
                    vw0Var2.u(sw0Var, "file_download_requested", vw0.x("cancelled", "status"));
                    break;
                }
            case 7:
                vw0 vw0Var3 = (vw0) obj5;
                sw0 sw0Var2 = (sw0) obj3;
                String str8 = (String) obj2;
                String str9 = (String) obj;
                if (((WebView) obj4) != vw0Var3.a || !vw0Var3.m(sw0Var2)) {
                    vw0Var3.e("onBotWebMessage ignored after document change");
                    break;
                } else {
                    vw0Var3.C(vw0Var3.s0, sw0Var2, str8, str9);
                    break;
                }
                break;
            case 8:
                vw0 vw0Var4 = (vw0) obj5;
                TLObject tLObject5 = (TLObject) obj4;
                String[] strArr = (String[]) obj3;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj;
                de deVar2 = (de) obj2;
                if (tLObject5 != null) {
                    strArr[0] = "allowed";
                    if (tLObject5 instanceof TLRPC.Updates) {
                        pk7.u1(vw0Var4.N).b4((TLRPC.Updates) tLObject5, false);
                    }
                }
                if (tL_error5 != null) {
                    vw0Var4.Y(tL_error5.text);
                }
                deVar2.dismiss();
                break;
            case 9:
                String str10 = (String) obj4;
                String str11 = (String) obj3;
                String str12 = (String) obj2;
                String str13 = (String) obj;
                qw0 qw0Var = ((pw0) obj5).a;
                try {
                    DownloadManager.Request request = new DownloadManager.Request(Uri.parse(str10));
                    request.setMimeType(str11);
                    request.addRequestHeader("User-Agent", str12);
                    request.setDescription(wi6.M0(2131742302, null));
                    request.setTitle(str13);
                    request.setNotificationVisibility(1);
                    request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, str13);
                    DownloadManager downloadManager = (DownloadManager) qw0Var.getContext().getSystemService("download");
                    if (downloadManager != null) {
                        downloadManager.enqueue(request);
                    }
                    vw0 vw0Var5 = qw0Var.R;
                    if (vw0Var5 != null) {
                        new j41(vw0Var5, vw0Var5.e).Q(R.raw.ic_download, 36, bm.W2(wi6.a0(null, null, 2131742301, str13))).k(true);
                        break;
                    }
                } catch (Exception e) {
                    zf4.g(e, true);
                    return;
                }
                break;
            case 10:
                BotWebViewContainer$WebViewProxy botWebViewContainer$WebViewProxy = (BotWebViewContainer$WebViewProxy) obj5;
                String str14 = (String) obj4;
                byte[] bArr = (byte[]) obj3;
                String str15 = (String) obj2;
                String str16 = (String) obj;
                qw0 qw0Var2 = botWebViewContainer$WebViewProxy.b;
                if (botWebViewContainer$WebViewProxy.a != null) {
                    long currentTimeMillis = System.currentTimeMillis();
                    vw0 vw0Var6 = botWebViewContainer$WebViewProxy.a;
                    if (currentTimeMillis - vw0Var6.Q > 10000) {
                        qw0Var2.c("window.navigator.__share__receive(\"security\")");
                        break;
                    } else {
                        vw0Var6.Q = 0L;
                        Context context2 = qw0Var2.getContext();
                        Activity X = bm.X(context2);
                        if (X == null && (launchActivity = LaunchActivity.L1) != null) {
                            X = launchActivity;
                        }
                        if (context2 == null || X == null || !(X instanceof LaunchActivity) || X.isFinishing() || !qw0Var2.isAttachedToWindow()) {
                            qw0Var2.c("window.navigator.__share__receive(\"security\")");
                            break;
                        } else {
                            LaunchActivity launchActivity2 = (LaunchActivity) X;
                            try {
                                jSONObject = new JSONObject(str14);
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
                                launchActivity2.t1 = new ah2(botWebViewContainer$WebViewProxy, (byte) 9);
                                launchActivity2.startActivityForResult(Intent.createChooser(intent, wi6.M0(2131745043, null)), 521);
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
                                        File B = uf4.B(4);
                                        StringBuilder sb3 = new StringBuilder();
                                        sb3.append(uf4.s(str15 == null ? "file" : str15));
                                        sb3.append(b5 > 0 ? ho4.n(b5, " (", ")") : "");
                                        file = new File(B, sb3.toString());
                                        b5++;
                                    } else {
                                        try {
                                            FileOutputStream fileOutputStream = new FileOutputStream(file);
                                            fileOutputStream.write(bArr);
                                            fileOutputStream.close();
                                        } catch (Exception e5) {
                                            zf4.g(e5, true);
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
                                            zf4.g(e6, true);
                                        }
                                    }
                                }
                            } else {
                                intent2.setType("text/plain");
                            }
                            launchActivity2.t1 = new ah2(botWebViewContainer$WebViewProxy, (byte) 9);
                            launchActivity2.startActivityForResult(Intent.createChooser(intent2, wi6.M0(2131745043, null)), 521);
                        }
                    }
                }
                break;
            case 11:
                g91 g91Var = (g91) obj5;
                l81 l81Var = (l81) obj4;
                TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = (TLRPC.TL_documentAttributeAudio) obj3;
                l81Var.e.b = false;
                tL_documentAttributeAudio.title = (String) obj2;
                tL_documentAttributeAudio.performer = (String) obj;
                owc owcVar = g91Var.n;
                for (int i6 = 0; i6 < owcVar.getViewPages().length; i6++) {
                    bi9 a = g91Var.a(owcVar.getViewPages()[i6]);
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
                ((CameraController) obj5).lambda$open$10((CameraSession) obj4, (Runnable) obj3, (SurfaceTexture) obj2, (Runnable) obj);
                break;
            case 13:
                fg1 fg1Var = (fg1) obj5;
                String str17 = (String) obj4;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj;
                TLObject tLObject6 = (TLObject) obj3;
                TLMethod_account_checkUsername tLMethod_account_checkUsername = (TLMethod_account_checkUsername) obj2;
                fg1Var.e = 0;
                String str18 = fg1Var.f;
                if (str18 != null && str18.equals(str17)) {
                    if (tL_error6 != null || !(tLObject6 instanceof TLRPC.TL_boolTrue)) {
                        if (fg1Var.H != null) {
                            if (tL_error6 != null && "USERNAME_INVALID".equals(tL_error6.text) && tLMethod_account_checkUsername.username.length() == 4) {
                                fg1Var.H.setText(wi6.M0(2131743131, null));
                                dg1 dg1Var = fg1Var.H;
                                int i8 = p0c.j7;
                                dg1Var.setTag(Integer.valueOf(i8));
                                r1c.X(fg1Var.H, i8, null);
                            } else if (tL_error6 == null || !"USERNAME_PURCHASE_AVAILABLE".equals(tL_error6.text)) {
                                fg1Var.H.setText(wi6.M0(2131743135, null));
                                dg1 dg1Var2 = fg1Var.H;
                                int i9 = p0c.j7;
                                dg1Var2.setTag(Integer.valueOf(i9));
                                r1c.X(fg1Var.H, i9, null);
                            } else {
                                int length = tLMethod_account_checkUsername.username.length();
                                dg1 dg1Var3 = fg1Var.H;
                                if (length == 4) {
                                    dg1Var3.setText(wi6.M0(2131743130, null));
                                } else {
                                    dg1Var3.setText(wi6.M0(2131743134, null));
                                }
                                dg1 dg1Var4 = fg1Var.H;
                                int i10 = p0c.z6;
                                dg1Var4.setTag(Integer.valueOf(i10));
                                r1c.X(fg1Var.H, i10, null);
                            }
                            eg1 eg1Var = fg1Var.G;
                            if (eg1Var != null) {
                                int i11 = eg1.f;
                                eg1Var.a();
                                break;
                            }
                        }
                    } else {
                        dg1 dg1Var5 = fg1Var.H;
                        if (dg1Var5 != null) {
                            dg1Var5.setText(wi6.a0("UsernameAvailable", null, 2131743144, str17));
                            dg1 dg1Var6 = fg1Var.H;
                            int i12 = p0c.q6;
                            dg1Var6.setTag(Integer.valueOf(i12));
                            r1c.X(fg1Var.H, i12, null);
                            eg1 eg1Var2 = fg1Var.G;
                            if (eg1Var2 != null) {
                                int i13 = eg1.f;
                                eg1Var2.a();
                                break;
                            }
                        }
                    }
                }
                break;
            case 14:
                TLRPC.TL_messages_exportedChatInvite tL_messages_exportedChatInvite = (TLRPC.TL_messages_exportedChatInvite) obj3;
                boolean[] zArr2 = (boolean[]) obj2;
                de deVar3 = (de) obj;
                fh1 fh1Var = ((ah1) obj5).a.n;
                fh1Var.C0 = false;
                fh1Var.A0.put(((TLRPC.TL_chatInviteExported) obj4).link, tL_messages_exportedChatInvite == null ? 0 : tL_messages_exportedChatInvite);
                if (!zArr2[0]) {
                    deVar3.dismiss();
                    if (tL_messages_exportedChatInvite != null) {
                        fh1Var.e1(tL_messages_exportedChatInvite, fh1Var.B0);
                        break;
                    } else {
                        xu2.u(null, 2131748582, j41.b0(fh1Var), R.raw.linkbroken, 36);
                        break;
                    }
                }
                break;
            case 15:
                fj1 fj1Var = (fj1) obj5;
                boolean[] zArr3 = (boolean[]) obj4;
                int[] iArr = (int[]) obj3;
                int[] iArr2 = (int[]) obj2;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) obj;
                fj1Var.getClass();
                if (!zArr3[0] && (i = iArr[0]) < iArr2[0]) {
                    if (tL_error7 != null) {
                        zArr3[0] = true;
                        if ("BOOSTS_REQUIRED".equals(tL_error7.text)) {
                            fj1Var.getMessagesController().G0().b(fj1Var.a, fj1Var.c, new ji1(fj1Var, b4));
                            break;
                        } else {
                            fj1Var.Q.setLoading(false);
                            j41.b0(fj1Var).Q(R.raw.error, 36, wi6.a0(null, null, 2131743355, tL_error7.text)).j();
                            break;
                        }
                    } else {
                        int i14 = i + 1;
                        iArr[0] = i14;
                        if (i14 == iArr2[0]) {
                            fj1Var.finishFragment();
                            e eVar = fj1Var.m0;
                            if (eVar != null) {
                                if (eVar instanceof eb2) {
                                    ((eb2) eVar).u0();
                                }
                                xu2.u(null, fj1Var.d ? 2131749170 : 2131752428, j41.b0(fj1Var.m0), R.raw.contact_check, 36);
                                fj1Var.m0 = null;
                            }
                            fj1Var.Q.setLoading(false);
                            break;
                        }
                    }
                }
                break;
            case 16:
                pj1 pj1Var = (pj1) obj5;
                String str19 = (String) obj4;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) obj;
                TLObject tLObject7 = (TLObject) obj3;
                TLMethod_channels_checkUsername tLMethod_channels_checkUsername = (TLMethod_channels_checkUsername) obj2;
                pj1Var.X = 0;
                String str20 = pj1Var.Y;
                if (str20 != null && str20.equals(str19)) {
                    if (tL_error8 == null) {
                        if (tLObject7 instanceof TLRPC.TL_boolTrue) {
                            pj1Var.V.setText(wi6.a0("LinkAvailable", null, 2131748593, str19));
                            dg1 dg1Var7 = pj1Var.V;
                            int i15 = p0c.q6;
                            dg1Var7.setTag(Integer.valueOf(i15));
                            r1c.X(pj1Var.V, i15, null);
                            pj1Var.a0 = true;
                            break;
                        }
                    } else if ("USERNAME_INVALID".equals(tL_error8.text) && tLMethod_channels_checkUsername.username.length() == 4) {
                        pj1Var.V.setText(wi6.M0(2131743131, null));
                        r1c.X(pj1Var.V, p0c.j7, null);
                        pj1Var.a0 = false;
                        break;
                    }
                    if (tL_error8 != null) {
                        if ("USERNAME_PURCHASE_AVAILABLE".equals(tL_error8.text)) {
                            int length2 = tLMethod_channels_checkUsername.username.length();
                            dg1 dg1Var8 = pj1Var.V;
                            if (length2 == 4) {
                                dg1Var8.setText(wi6.M0(2131743130, null));
                            } else {
                                dg1Var8.setText(wi6.M0(2131743134, null));
                            }
                            r1c.X(pj1Var.V, p0c.z6, null);
                        } else if ("CHANNELS_ADMIN_PUBLIC_TOO_MUCH".equals(tL_error8.text)) {
                            r1c.X(pj1Var.V, p0c.j7, null);
                            pj1Var.k0 = false;
                            pj1Var.k0();
                        }
                        pj1Var.a0 = false;
                    }
                    r1c.X(pj1Var.V, p0c.j7, null);
                    pj1Var.V.setText(wi6.M0(2131748581, null));
                    pj1Var.a0 = false;
                }
                break;
            case 17:
                ((zv1) obj5).e9((View) obj4, (boolean[]) obj3, (o8) obj2, (View) obj);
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
                    hp1 hp1Var = new hp1(jArr, zArr5, imageView2, imageView3, (byte) 1);
                    TLMethod_messages_rateTranscribedAudio tLMethod_messages_rateTranscribedAudio = new TLMethod_messages_rateTranscribedAudio();
                    tLMethod_messages_rateTranscribedAudio.msg_id = zv1Var.w5.i1();
                    tLMethod_messages_rateTranscribedAudio.peer = zv1Var.getMessagesController().o1(zv1Var.w5.k.peer_id);
                    tLMethod_messages_rateTranscribedAudio.transcription_id = zv1Var.w5.k.voiceTranscriptionId;
                    tLMethod_messages_rateTranscribedAudio.good = zArr5[0];
                    zv1Var.getConnectionsManager().sendRequest(tLMethod_messages_rateTranscribedAudio, new mo0(zv1Var, hp1Var, jArr, b3));
                    bm.h3(hp1Var, 150L);
                    break;
                }
                break;
            case 19:
                jv1 jv1Var = (jv1) obj5;
                de[] deVarArr = (de[]) obj3;
                fc7 fc7Var = (fc7) obj2;
                o1 o1Var = (o1) obj;
                zv1 zv1Var2 = jv1Var.a;
                if (((TLRPC.Message) obj4).suggested_post.schedule_date == 0) {
                    deVarArr[0].setOnDismissListener(null);
                    ry0 ry0Var = (ry0) dk.Q(zv1Var2.getParentActivity(), 0L, new n11(jv1Var, fc7Var, b2), zv1Var2.getResourceProvider(), 1).b;
                    ry0Var.show();
                    ry0Var.setOnDismissListener(o1Var);
                    break;
                } else {
                    zv1Var2.getMessagesController().t(fc7Var.k.id, 0, qi3.n(fc7Var.k.peer_id), null, false);
                    break;
                }
            case 20:
                c cVar2 = (c) obj5;
                FrameLayout frameLayout = (FrameLayout) obj4;
                ez1 ez1Var = (ez1) obj3;
                ChatActivityEnterView chatActivityEnterView = cVar2.a;
                int i16 = ChatActivityEnterView.V7;
                cq3 D0 = chatActivityEnterView.D0();
                az1 az1Var = new az1(cVar2, frameLayout, b4);
                ah2 ah2Var = new ah2((wxc) obj2, b3);
                ek1 ek1Var = new ek1((h1d) obj, frameLayout, (byte) 28);
                D0.n();
                Context context3 = D0.h;
                k0c k0cVar = D0.n;
                y15 y15Var = new y15(context3, ez1Var, k0cVar, az1Var);
                int[] iArr3 = new int[2];
                ez1Var.getLocationInWindow(iArr3);
                y15Var.c0 = iArr3[1] > bm.q.y / 2;
                y15Var.a0 = true;
                y15Var.M = bm.M(220.0f);
                y15Var.L = p0c.p1(0.74f, p0c.u0(p0c.X5, k0cVar));
                y15Var.n = bm.M(292.0f);
                int u0 = p0c.u0(p0c.A6, k0cVar);
                ArrayList N = D0.N();
                int size = N.size();
                while (i3 < size) {
                    Object obj6 = N.get(i3);
                    i3++;
                    vo3 vo3Var = (vo3) obj6;
                    y15Var.a(new bq3(D0.h, vo3Var, u0, D0.f.a.R, false), 44, new uj3(ah2Var, vo3Var, b3));
                }
                y15Var.setFocusableInTouchMode(true);
                y15Var.setOnKeyListener(new bz1(y15Var, (byte) 3));
                y15Var.R = ek1Var;
                frameLayout.addView(y15Var, new FrameLayout.LayoutParams(-1, -1));
                y15Var.requestFocus();
                y15Var.g();
                break;
            case 21:
                c cVar3 = (c) obj5;
                r1d r1dVar = (r1d) obj4;
                j1d j1dVar = (j1d) obj2;
                t1d t1dVar = (t1d) obj;
                ChatActivityEnterView chatActivityEnterView2 = cVar3.a;
                mo8 Z5 = chatActivityEnterView2.E3.Z5(r1dVar, (vx9) obj3);
                if (Z5 == null) {
                    bm.F2(r1dVar);
                    break;
                } else {
                    int J0 = chatActivityEnterView2.J0(p0c.y8);
                    ArrayList N2 = chatActivityEnterView2.D0().N();
                    int size2 = N2.size();
                    int i17 = 0;
                    while (i17 < size2) {
                        Object obj7 = N2.get(i17);
                        i17++;
                        vo3 vo3Var2 = (vo3) obj7;
                        Z5.d(new bq3(chatActivityEnterView2.getContext(), vo3Var2, J0, chatActivityEnterView2.R, false), 48, new ek1(j1dVar, vo3Var2, (byte) 29));
                    }
                    Z5.J = new dz1(cVar3, r1dVar, b5);
                    chatActivityEnterView2.t1 = true;
                    ChatActivityEnterView.RecordCircle recordCircle = chatActivityEnterView2.C2;
                    if (recordCircle != null) {
                        recordCircle.invalidate();
                    }
                    Objects.requireNonNull(t1dVar);
                    Z5.K = new ah2(t1dVar, b2);
                    int[] iArr4 = new int[2];
                    chatActivityEnterView2.getLocationInWindow(iArr4);
                    Z5.F = iArr4[1];
                    Z5.H = bm.M(316.0f);
                    Z5.m();
                    break;
                }
            case 22:
                a();
                break;
            case 23:
                ((xf2) obj5).l0((TLRPC.TL_error) obj, (TLRPC.TL_inputCheckPasswordSRP) obj4, (TwoStepVerificationActivity) obj3, (TLMethod_channels_editCreator_layer222) obj2);
                break;
            case 24:
                hh2 hh2Var = (hh2) obj5;
                TL_account.Tl_chatThemes tl_chatThemes = (TL_account.Tl_chatThemes) obj4;
                ArrayList arrayList2 = (ArrayList) obj3;
                ArrayList arrayList3 = (ArrayList) obj2;
                sg2 sg2Var = (sg2) obj;
                gh2 gh2Var = hh2Var.f;
                gh2Var.e = tl_chatThemes.next_offset;
                gh2Var.a = tl_chatThemes.hash;
                gh2Var.b = System.currentTimeMillis();
                ArrayList arrayList4 = (ArrayList) gh2Var.d;
                if (arrayList4 == null) {
                    gh2Var.d = new ArrayList(arrayList2);
                } else {
                    arrayList4.addAll(arrayList2);
                }
                if (TextUtils.isEmpty(tl_chatThemes.next_offset)) {
                    gh2Var.c = true;
                }
                int size3 = arrayList2.size();
                int i18 = 0;
                while (i18 < size3) {
                    Object obj8 = arrayList2.get(i18);
                    i18++;
                    e24 e24Var = (e24) obj8;
                    HashMap hashMap3 = hh2Var.e;
                    w1c w1cVar = e24Var.c;
                    if (w1cVar == null) {
                        str4 = null;
                    } else {
                        str4 = w1cVar.b;
                        if (str4 == null) {
                            str4 = w1cVar.a;
                        }
                    }
                    hashMap3.put(str4, e24Var);
                }
                int size4 = arrayList3.size();
                while (i2 < size4) {
                    Object obj9 = arrayList3.get(i2);
                    i2++;
                    TLRPC.TL_chatThemeUniqueGift tL_chatThemeUniqueGift = (TLRPC.TL_chatThemeUniqueGift) obj9;
                    hh2Var.r(qi3.n(tL_chatThemeUniqueGift.gift.theme_peer), tL_chatThemeUniqueGift.gift.slug);
                }
                sg2Var.onComplete(null);
                break;
            case 25:
                b();
                break;
            case 26:
                c();
                break;
            case 27:
                ((om3) obj5).q4((TLObject) obj4, (TLRPC.UserFull) obj3, (TL_account.TL_birthday) obj2, (TLRPC.TL_error) obj);
                break;
            case 28:
                d();
                break;
            default:
                lb4 lb4Var = (lb4) obj5;
                TLObject tLObject8 = (TLObject) obj4;
                TLMethod_messages_getFactCheck tLMethod_messages_getFactCheck = (TLMethod_messages_getFactCheck) obj3;
                ArrayList arrayList5 = (ArrayList) obj2;
                HashMap hashMap4 = (HashMap) obj;
                ArrayList arrayList6 = new ArrayList();
                if (tLObject8 instanceof Vector) {
                    ArrayList arrayList7 = ((Vector) tLObject8).objects;
                    for (int i19 = 0; i19 < arrayList7.size(); i19++) {
                        if (arrayList7.get(i19) instanceof TLRPC.TL_factCheck) {
                            arrayList6.add((TLRPC.TL_factCheck) arrayList7.get(i19));
                        }
                    }
                }
                HashMap hashMap5 = new HashMap();
                for (int i20 = 0; i20 < Math.min(tLMethod_messages_getFactCheck.msg_id.size(), arrayList6.size()); i20++) {
                    Integer num = tLMethod_messages_getFactCheck.msg_id.get(i20);
                    num.getClass();
                    hashMap5.put(num, (TLRPC.TL_factCheck) arrayList6.get(i20));
                }
                int i21 = 0;
                for (int i22 = 0; i22 < tLMethod_messages_getFactCheck.msg_id.size(); i22++) {
                    kb4 kb4Var = (kb4) arrayList5.get(i22);
                    Integer num2 = tLMethod_messages_getFactCheck.msg_id.get(i22);
                    num2.getClass();
                    TLRPC.TL_factCheck tL_factCheck = (TLRPC.TL_factCheck) hashMap5.get(num2);
                    cqc cqcVar3 = (cqc) hashMap4.get(kb4Var);
                    if (tL_factCheck != null && !tL_factCheck.need_check && cqcVar3 != null) {
                        cqcVar3.a(tL_factCheck);
                        i21++;
                        lb4Var.d.remove(kb4Var);
                    }
                }
                if (i21 > 0) {
                    xw7.f(lb4Var.a).k(xw7.H3, new Object[0]);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ di7(byte b, Object obj, Object obj2, Object obj3, Object obj4, TLRPC.TL_error tL_error) {
        this.a = b;
        this.b = obj;
        this.c = tL_error;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    public /* synthetic */ di7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.c = obj5;
    }

    public /* synthetic */ di7(TLObject tLObject, pk7 pk7Var, pv0 pv0Var, un0 un0Var, TLRPC.TL_error tL_error) {
        this.a = (byte) 4;
        this.d = tLObject;
        this.b = pk7Var;
        this.e = pv0Var;
        this.f = un0Var;
        this.c = tL_error;
    }

    public /* synthetic */ di7(TLRPC.TL_error tL_error, cqc cqcVar, TLObject tLObject, pk7 pk7Var, cqc cqcVar2, byte b) {
        this.a = b;
        this.c = tL_error;
        this.d = cqcVar;
        this.e = tLObject;
        this.b = pk7Var;
        this.f = cqcVar2;
    }

    public /* synthetic */ di7(e eVar, String str, TLRPC.TL_error tL_error, TLObject tLObject, TLMethod tLMethod, byte b) {
        this.a = b;
        this.b = eVar;
        this.d = str;
        this.c = tL_error;
        this.e = tLObject;
        this.f = tLMethod;
    }
}
