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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.web.BotWebViewContainer$WebViewProxy;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sg7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ sg7(hx0 hx0Var, TLObject tLObject, String[] strArr, TLRPC.TL_error tL_error, ze zeVar) {
        this.a = (byte) 8;
        this.b = hx0Var;
        this.d = tLObject;
        this.e = strArr;
        this.c = tL_error;
        this.f = zeVar;
    }

    private final void a() {
        nb2 nb2Var = (nb2) this.b;
        String str = (String) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        TLObject tLObject = (TLObject) this.e;
        bqd bqdVar = (bqd) this.f;
        nb2Var.l0 = 0;
        String str2 = nb2Var.m0;
        if (str2 == null || !str2.equals(str)) {
            return;
        }
        if (tL_error == null) {
            if (emb.d(hqb.b, tLObject)) {
                nb2Var.h.setText(ki6.a0("LinkAvailable", null, 2131748563, str));
                nb2Var.h.setTextColorByKey(aje.q6);
                nb2Var.o0 = true;
                return;
            }
        } else if ("USERNAME_INVALID".equals(tL_error.text) && bqdVar.username.length() == 4) {
            nb2Var.h.setText(ki6.M0(2131743103, null));
            cke.X(nb2Var.h.getTextView(), aje.j7, null);
            nb2Var.o0 = false;
        }
        if (tL_error != null) {
            if ("USERNAME_PURCHASE_AVAILABLE".equals(tL_error.text)) {
                int length = bqdVar.username.length();
                ib2 ib2Var = nb2Var.h;
                if (length == 4) {
                    ib2Var.setText(ki6.M0(2131743102, null));
                } else {
                    ib2Var.setText(ki6.M0(2131743106, null));
                }
                cke.X(nb2Var.h.getTextView(), aje.z6, null);
            } else if ("CHANNELS_ADMIN_PUBLIC_TOO_MUCH".equals(tL_error.text)) {
                nb2Var.g0 = false;
                nb2Var.o0();
            }
            nb2Var.o0 = false;
        }
        nb2Var.h.setText(ki6.M0(2131748551, null));
        nb2Var.h.setTextColorByKey(aje.j7);
        nb2Var.o0 = false;
    }

    private final void b() {
        th2 th2Var = (th2) this.b;
        ArrayList arrayList = (ArrayList) this.c;
        xo6 xo6Var = (xo6) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        ArrayList arrayList3 = (ArrayList) this.f;
        v3a v3aVar = th2Var.h;
        uh2 uh2Var = th2Var.H;
        if (uh2Var.r1) {
            th2Var.s = false;
            th2Var.d = arrayList;
            th2Var.e = xo6Var;
            th2Var.f = arrayList2;
            v3aVar.f(arrayList, null);
            if (!pe2.T(uh2Var.n)) {
                ArrayList arrayList4 = v3aVar.g;
                arrayList4.clear();
                arrayList4.addAll(arrayList3);
            }
            int i = th2Var.r;
            th2Var.f();
            if (th2Var.r > i) {
                uh2Var.K0(i);
            }
            if (v3aVar.e() || th2Var.r != 0) {
                return;
            }
            uh2Var.b.e(false, true);
        }
    }

    private final void c() {
        my2 my2Var = (my2) this.b;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        TLObject tLObject = (TLObject) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        ezd ezdVar = (ezd) this.f;
        if (tL_error == null && (tLObject instanceof ucd)) {
            ucd ucdVar = (ucd) tLObject;
            ArrayList<rrc> arrayList2 = ucdVar.sets;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                rrc rrcVar = arrayList2.get(i);
                i++;
                rrc rrcVar2 = rrcVar;
                TLRPC.StickerSet stickerSet = rrcVar2.set;
                if (!stickerSet.emojis && !stickerSet.masks) {
                    f8c f8cVar = new f8c();
                    f8cVar.id = rrcVar2.set.id;
                    TLRPC.TL_messages_stickerSet o0 = sy6.e0(my2Var.r).o0(f8cVar, true);
                    if (o0 == null || o0.documents.size() < 120) {
                        arrayList.add(rrcVar2);
                    }
                }
            }
            if (ucdVar.sets.size() == ezdVar.limit) {
                ezdVar.offset_id = ((rrc) h50.g(1, ucdVar.sets)).set.id;
                ConnectionsManager.getInstance(my2Var.r).sendRequest(ezdVar, new dp0((Object) my2Var, (Object) arrayList, (Object) ezdVar, (byte) 20));
            }
        }
    }

    private final void d() {
        DictationAsr.b0((String) this.b, (boolean[]) this.c, (vxe) this.d, (bl2) this.e, (vp3) this.f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:278:0x06c1  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x06c8  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x06d6  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x06f6  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x0792  */
    /* JADX WARN: Type inference failed for: r1v7, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r2v10, types: [android.view.View, java.lang.Object, vo] */
    /* JADX WARN: Type inference failed for: r6v12, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r6v2, types: [org.telegram.ui.ActionBar.AlertDialog$Builder] */
    /* JADX WARN: Type inference failed for: r7v20, types: [int] */
    /* JADX WARN: Type inference failed for: r7v7, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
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
        hqb hqbVar = hqb.b;
        byte b4 = 2;
        final byte b5 = 1;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        Object obj4 = this.c;
        Object obj5 = this.b;
        byte b6 = 0;
        int i2 = 0;
        switch (b) {
            case 0:
                qk.c0(((gj7) obj5).currentAccount, (TLRPC.TL_error) obj4, (e) obj3, (esd) obj2, new Object[0]);
                ((Runnable) obj).run();
                break;
            case 1:
                gj7 gj7Var = (gj7) obj5;
                qzc qzcVar = (qzc) obj3;
                tub tubVar = (tub) obj2;
                ti7 ti7Var = (ti7) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj4;
                e R = LaunchActivity.R();
                if (R != null && R.getParentActivity() != null) {
                    gb6 gb6Var = new gb6(11, gj7Var.currentAccount, null, R.getParentActivity(), R);
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(qzcVar);
                    gb6Var.p1(tubVar, arrayList, null, null, null);
                    gb6Var.show();
                }
                ti7Var.b(tL_error);
                break;
            case 2:
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj4;
                x0 x0Var = (x0) obj3;
                TLObject tLObject = (TLObject) obj2;
                gj7 gj7Var2 = (gj7) obj5;
                sh7 sh7Var = (sh7) obj;
                if (tL_error2 != null) {
                    x0Var.a(tL_error2);
                    break;
                } else if (tLObject instanceof bhd) {
                    bhd bhdVar = (bhd) tLObject;
                    gj7Var2.q4(bhdVar.users, false);
                    gj7Var2.j4(bhdVar.chats, false);
                    sh7Var.a(bhdVar);
                    break;
                }
                break;
            case 3:
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj4;
                d8f d8fVar = (d8f) obj3;
                TLObject tLObject2 = (TLObject) obj2;
                gj7 gj7Var3 = (gj7) obj5;
                d8f d8fVar2 = (d8f) obj;
                if (tL_error3 != null) {
                    d8fVar.a(tL_error3);
                    break;
                } else if (tLObject2 instanceof bhd) {
                    bhd bhdVar2 = (bhd) tLObject2;
                    gj7Var3.q4(bhdVar2.users, false);
                    gj7Var3.j4(bhdVar2.chats, false);
                    d8fVar2.a(bhdVar2);
                    break;
                }
                break;
            case 4:
                TLObject tLObject3 = (TLObject) obj3;
                gj7 gj7Var4 = (gj7) obj5;
                bw0 bw0Var = (bw0) obj2;
                no0 no0Var = (no0) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj4;
                if (tLObject3 instanceof TLRPC.TL_payments_checkedGiftCode) {
                    TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode = (TLRPC.TL_payments_checkedGiftCode) tLObject3;
                    gj7Var4.j4(tL_payments_checkedGiftCode.chats, false);
                    gj7Var4.q4(tL_payments_checkedGiftCode.users, false);
                    bw0Var.a(tL_payments_checkedGiftCode);
                }
                no0Var.a(tL_error4);
                break;
            case 5:
                hx0 hx0Var = (hx0) obj5;
                String str5 = (String) obj3;
                r4c r4cVar = (r4c) obj2;
                TLObject tLObject4 = (TLObject) obj;
                if (((TLRPC.TL_error) obj4) != null) {
                    hx0Var.D(str5, "failed", false);
                    break;
                } else {
                    hx0Var.c.k(r4cVar, str5, tLObject4);
                    break;
                }
            case 6:
                hx0 hx0Var2 = (hx0) obj5;
                ex0 ex0Var = (ex0) obj3;
                String str6 = (String) obj2;
                String str7 = (String) obj;
                if (emb.d(hqbVar, (TLObject) obj4)) {
                    Context context = hx0Var2.getContext();
                    String r = n6f.r(hx0Var2.b0);
                    final bw0 bw0Var2 = new bw0((Object) hx0Var2, (Object) ex0Var, (Object) str6, (Object) str7, (byte) 1);
                    HashMap hashMap = ir0.g;
                    ?? alertDialog$Builder = new AlertDialog$Builder(context);
                    String M0 = ki6.M0(2131753050, null);
                    ze zeVar = alertDialog$Builder.a;
                    zeVar.V = M0;
                    zeVar.X = nm.X2(ki6.a0(null, null, 2131753051, r));
                    ?? linearLayout = new LinearLayout(context);
                    linearLayout.setPadding(nm.M(22.0f), 0, nm.M(22.0f), 0);
                    linearLayout.setOrientation(0);
                    ImageView imageView = new ImageView(context);
                    imageView.setScaleType(ImageView.ScaleType.CENTER);
                    int M = nm.M(44.0f);
                    int i3 = aje.xi;
                    ShapeDrawable I = aje.I(M, aje.v0(null, i3, false));
                    yje M2 = cke.M(i3);
                    imageView.setBackground(I);
                    cke.j(imageView, I, M2, null, null);
                    imageView.setImageResource(R.drawable.msg_round_file_s);
                    linearLayout.addView(imageView, nqh.t(44, 44, 19, 0, 0, 10, 0));
                    ?? linearLayout2 = new LinearLayout(context);
                    linearLayout2.setOrientation(1);
                    TextView k = g59.k(context, 1, 15.0f);
                    k.setTypeface(nm.o());
                    k.setText(str7);
                    cke.X(k, aje.h5, null);
                    linearLayout2.addView(k, nqh.k(0.0f, 0.0f, 0.0f, 3.0f, -1, -2));
                    ?? voVar = new vo(context, true, true, true);
                    voVar.setTextSize(nm.M(12.0f));
                    SpannableString spannableString = new SpannableString("l");
                    th6 th6Var = new th6(nm.M(55.0f), voVar);
                    int i4 = aje.pe;
                    th6Var.a(aje.q1(0.35f, aje.v0(null, i4, false)), aje.q1(0.075f, aje.v0(null, i4, false)));
                    spannableString.setSpan(th6Var, 0, 1, 33);
                    voVar.setText(spannableString);
                    d dVar = new d(voVar, b3);
                    HashMap hashMap2 = ir0.h;
                    if (hashMap2.containsKey(str6)) {
                        Pair pair = (Pair) hashMap2.get(str6);
                        dVar.a((String) pair.first, (Long) pair.second);
                    } else {
                        new cr0(str6, dVar).execute(str6);
                    }
                    cke.U(voVar, i4, null);
                    linearLayout2.addView(voVar, nqh.o(-1, 15));
                    linearLayout.addView(linearLayout2, nqh.t(-1, -2, 23, 0, 0, 0, 2));
                    alertDialog$Builder.n(linearLayout);
                    final boolean[] zArr = new boolean[1];
                    final byte b7 = 0;
                    alertDialog$Builder.g(ki6.M0(2131752532, null), new re() { // from class: br0
                        @Override // re
                        public final void u(ze zeVar2, int i5) {
                            byte b8 = b7;
                            bw0 bw0Var3 = bw0Var2;
                            boolean[] zArr2 = zArr;
                            switch (b8) {
                                case 0:
                                    if (!zArr2[0]) {
                                        bw0Var3.a(Boolean.FALSE);
                                        zArr2[0] = true;
                                        break;
                                    }
                                    break;
                                default:
                                    if (!zArr2[0]) {
                                        bw0Var3.a(Boolean.TRUE);
                                        zArr2[0] = true;
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    alertDialog$Builder.j(ki6.M0(2131753052, null), new re() { // from class: br0
                        @Override // re
                        public final void u(ze zeVar2, int i5) {
                            byte b8 = b5;
                            bw0 bw0Var3 = bw0Var2;
                            boolean[] zArr2 = zArr;
                            switch (b8) {
                                case 0:
                                    if (!zArr2[0]) {
                                        bw0Var3.a(Boolean.FALSE);
                                        zArr2[0] = true;
                                        break;
                                    }
                                    break;
                                default:
                                    if (!zArr2[0]) {
                                        bw0Var3.a(Boolean.TRUE);
                                        zArr2[0] = true;
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    zeVar.setOnDismissListener(new yg(zArr, bw0Var2, (byte) 5));
                    zeVar.show();
                    break;
                } else {
                    hx0Var2.u(ex0Var, "file_download_requested", hx0.x("cancelled", "status"));
                    break;
                }
            case 7:
                hx0 hx0Var3 = (hx0) obj5;
                ex0 ex0Var2 = (ex0) obj3;
                String str8 = (String) obj2;
                String str9 = (String) obj;
                if (((WebView) obj4) != hx0Var3.a || !hx0Var3.m(ex0Var2)) {
                    hx0Var3.e("onBotWebMessage ignored after document change");
                    break;
                } else {
                    hx0Var3.C(hx0Var3.v0, ex0Var2, str8, str9);
                    break;
                }
            case 8:
                hx0 hx0Var4 = (hx0) obj5;
                TLObject tLObject5 = (TLObject) obj3;
                String[] strArr = (String[]) obj2;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj4;
                ze zeVar2 = (ze) obj;
                if (tLObject5 != null) {
                    strArr[0] = "allowed";
                    if (tLObject5 instanceof ezc) {
                        gj7.w1(hx0Var4.Q).f4((ezc) tLObject5, false);
                    }
                }
                if (tL_error5 != null) {
                    hx0Var4.Y(tL_error5.text);
                }
                zeVar2.dismiss();
                break;
            case 9:
                String str10 = (String) obj4;
                String str11 = (String) obj3;
                String str12 = (String) obj2;
                String str13 = (String) obj;
                cx0 cx0Var = ((bx0) obj5).a;
                try {
                    DownloadManager.Request request = new DownloadManager.Request(Uri.parse(str10));
                    request.setMimeType(str11);
                    request.addRequestHeader("User-Agent", str12);
                    request.setDescription(ki6.M0(2131742274, null));
                    request.setTitle(str13);
                    request.setNotificationVisibility(1);
                    request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, str13);
                    DownloadManager downloadManager = (DownloadManager) cx0Var.getContext().getSystemService("download");
                    if (downloadManager != null) {
                        downloadManager.enqueue(request);
                    }
                    hx0 hx0Var5 = cx0Var.U;
                    if (hx0Var5 != null) {
                        new u41(hx0Var5, hx0Var5.e).Q(R.raw.ic_download, 36, nm.X2(ki6.a0(null, null, 2131742273, str13))).k(true);
                        break;
                    }
                } catch (Exception e) {
                    tg4.g(e, true);
                    return;
                }
                break;
            case 10:
                BotWebViewContainer$WebViewProxy botWebViewContainer$WebViewProxy = (BotWebViewContainer$WebViewProxy) obj5;
                String str14 = (String) obj4;
                byte[] bArr = (byte[]) obj3;
                String str15 = (String) obj2;
                String str16 = (String) obj;
                cx0 cx0Var2 = botWebViewContainer$WebViewProxy.b;
                if (botWebViewContainer$WebViewProxy.a != null) {
                    long currentTimeMillis = System.currentTimeMillis();
                    hx0 hx0Var6 = botWebViewContainer$WebViewProxy.a;
                    int i5 = 0;
                    if (currentTimeMillis - hx0Var6.T > 10000) {
                        cx0Var2.c("window.navigator.__share__receive(\"security\")");
                        break;
                    } else {
                        hx0Var6.T = 0L;
                        Context context2 = cx0Var2.getContext();
                        Activity X = nm.X(context2);
                        if (X == null && (launchActivity = LaunchActivity.N1) != null) {
                            X = launchActivity;
                        }
                        if (context2 == null || X == null || !(X instanceof LaunchActivity) || X.isFinishing() || !cx0Var2.isAttachedToWindow()) {
                            cx0Var2.c("window.navigator.__share__receive(\"security\")");
                            break;
                        } else {
                            LaunchActivity launchActivity2 = (LaunchActivity) X;
                            try {
                                JSONObject c = twh.c(str14);
                                str = c.optString("url", null);
                                try {
                                    str2 = c.optString("text", null);
                                } catch (Exception e2) {
                                    e = e2;
                                    str2 = null;
                                }
                                try {
                                    str3 = c.optString("title", null);
                                } catch (Exception e3) {
                                    e = e3;
                                    tg4.g(e, true);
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
                                    launchActivity2.w1 = new mg2(botWebViewContainer$WebViewProxy, (byte) 8);
                                    launchActivity2.startActivityForResult(Intent.createChooser(intent, ki6.M0(2131745015, null)), 521);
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
                                        File B = og4.B(4);
                                        StringBuilder sb3 = new StringBuilder();
                                        sb3.append(og4.s(str15 == null ? "file" : str15));
                                        sb3.append(i5 > 0 ? rh4.p(i5, " (", ")") : "");
                                        file = new File(B, sb3.toString());
                                        i5++;
                                    } else {
                                        try {
                                            FileOutputStream fileOutputStream = new FileOutputStream(file);
                                            fileOutputStream.write(bArr);
                                            fileOutputStream.close();
                                        } catch (Exception e5) {
                                            tg4.g(e5, true);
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
                                            tg4.g(e6, true);
                                        }
                                    }
                                }
                            } else {
                                intent2.setType("text/plain");
                            }
                            launchActivity2.w1 = new mg2(botWebViewContainer$WebViewProxy, (byte) 8);
                            launchActivity2.startActivityForResult(Intent.createChooser(intent2, ki6.M0(2131745015, null)), 521);
                        }
                    }
                }
                break;
            case 11:
                p91 p91Var = (p91) obj5;
                v81 v81Var = (v81) obj4;
                TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = (TLRPC.TL_documentAttributeAudio) obj3;
                v81Var.e.b = false;
                tL_documentAttributeAudio.title = (String) obj2;
                tL_documentAttributeAudio.performer = (String) obj;
                tff tffVar = p91Var.n;
                for (int i6 = 0; i6 < tffVar.getViewPages().length; i6++) {
                    kf9 a = p91Var.a(tffVar.getViewPages()[i6]);
                    if (a != null && ((b91) a.getAdapter()).d == 3) {
                        b91 b91Var = (b91) a.getAdapter();
                        int i7 = 0;
                        while (true) {
                            if (i7 >= b91Var.e.size()) {
                                break;
                            } else if (((i91) b91Var.e.get(i7)).d == v81Var) {
                                b91Var.g(i7);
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
                mg1 mg1Var = (mg1) obj5;
                String str17 = (String) obj3;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj4;
                TLObject tLObject6 = (TLObject) obj2;
                tjd tjdVar = (tjd) obj;
                mg1Var.e = 0;
                String str18 = mg1Var.f;
                if (str18 != null && str18.equals(str17)) {
                    if (tL_error6 != null || !emb.d(hqbVar, tLObject6)) {
                        if (mg1Var.K != null) {
                            if (tL_error6 != null && "USERNAME_INVALID".equals(tL_error6.text) && tjdVar.username.length() == 4) {
                                mg1Var.K.setText(ki6.M0(2131743103, null));
                                kg1 kg1Var = mg1Var.K;
                                int i8 = aje.j7;
                                kg1Var.setTag(Integer.valueOf(i8));
                                cke.X(mg1Var.K, i8, null);
                            } else if (tL_error6 == null || !"USERNAME_PURCHASE_AVAILABLE".equals(tL_error6.text)) {
                                mg1Var.K.setText(ki6.M0(2131743107, null));
                                kg1 kg1Var2 = mg1Var.K;
                                int i9 = aje.j7;
                                kg1Var2.setTag(Integer.valueOf(i9));
                                cke.X(mg1Var.K, i9, null);
                            } else {
                                int length = tjdVar.username.length();
                                kg1 kg1Var3 = mg1Var.K;
                                if (length == 4) {
                                    kg1Var3.setText(ki6.M0(2131743102, null));
                                } else {
                                    kg1Var3.setText(ki6.M0(2131743106, null));
                                }
                                kg1 kg1Var4 = mg1Var.K;
                                int i10 = aje.z6;
                                kg1Var4.setTag(Integer.valueOf(i10));
                                cke.X(mg1Var.K, i10, null);
                            }
                            lg1 lg1Var = mg1Var.J;
                            if (lg1Var != null) {
                                int i11 = lg1.f;
                                lg1Var.a();
                                break;
                            }
                        }
                    } else {
                        kg1 kg1Var5 = mg1Var.K;
                        if (kg1Var5 != null) {
                            kg1Var5.setText(ki6.a0("UsernameAvailable", null, 2131743116, str17));
                            kg1 kg1Var6 = mg1Var.K;
                            int i12 = aje.q6;
                            kg1Var6.setTag(Integer.valueOf(i12));
                            cke.X(mg1Var.K, i12, null);
                            lg1 lg1Var2 = mg1Var.J;
                            if (lg1Var2 != null) {
                                int i13 = lg1.f;
                                lg1Var2.a();
                                break;
                            }
                        }
                    }
                }
                break;
            case 14:
                rbd rbdVar = (rbd) obj3;
                boolean[] zArr2 = (boolean[]) obj2;
                ze zeVar3 = (ze) obj;
                jh1 jh1Var = ((fh1) obj5).a.n;
                jh1Var.F0 = false;
                jh1Var.D0.put(((xzb) obj4).link, rbdVar == null ? 0 : rbdVar);
                if (!zArr2[0]) {
                    zeVar3.dismiss();
                    if (rbdVar != null) {
                        jh1Var.m1(rbdVar, jh1Var.E0);
                        break;
                    } else {
                        du2.v(null, 2131748552, u41.b0(jh1Var), R.raw.linkbroken, 36);
                        break;
                    }
                }
                break;
            case 15:
                jj1 jj1Var = (jj1) obj5;
                boolean[] zArr3 = (boolean[]) obj3;
                int[] iArr = (int[]) obj2;
                int[] iArr2 = (int[]) obj;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) obj4;
                jj1Var.getClass();
                if (!zArr3[0] && (i = iArr[0]) < iArr2[0]) {
                    if (tL_error7 != null) {
                        zArr3[0] = true;
                        if ("BOOSTS_REQUIRED".equals(tL_error7.text)) {
                            jj1Var.getMessagesController().I0().b(jj1Var.a, jj1Var.c, new mi1(jj1Var, b6));
                            break;
                        } else {
                            jj1Var.T.setLoading(false);
                            u41.b0(jj1Var).Q(R.raw.error, 36, ki6.a0(null, null, 2131743327, tL_error7.text)).j();
                            break;
                        }
                    } else {
                        int i14 = i + 1;
                        iArr[0] = i14;
                        if (i14 == iArr2[0]) {
                            jj1Var.finishFragment();
                            e eVar = jj1Var.p0;
                            if (eVar != null) {
                                if (eVar instanceof ab2) {
                                    ((ab2) eVar).B0();
                                }
                                du2.v(null, jj1Var.d ? 2131749140 : 2131752396, u41.b0(jj1Var.p0), R.raw.contact_check, 36);
                                jj1Var.p0 = null;
                            }
                            jj1Var.T.setLoading(false);
                            break;
                        }
                    }
                }
                break;
            case 16:
                uj1 uj1Var = (uj1) obj5;
                String str19 = (String) obj3;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) obj4;
                TLObject tLObject7 = (TLObject) obj2;
                bqd bqdVar = (bqd) obj;
                uj1Var.a0 = 0;
                String str20 = uj1Var.b0;
                if (str20 != null && str20.equals(str19)) {
                    if (tL_error8 == null) {
                        if (emb.d(hqbVar, tLObject7)) {
                            uj1Var.Y.setText(ki6.a0("LinkAvailable", null, 2131748563, str19));
                            kg1 kg1Var7 = uj1Var.Y;
                            int i15 = aje.q6;
                            kg1Var7.setTag(Integer.valueOf(i15));
                            cke.X(uj1Var.Y, i15, null);
                            uj1Var.d0 = true;
                            break;
                        }
                    } else if ("USERNAME_INVALID".equals(tL_error8.text) && bqdVar.username.length() == 4) {
                        uj1Var.Y.setText(ki6.M0(2131743103, null));
                        cke.X(uj1Var.Y, aje.j7, null);
                        uj1Var.d0 = false;
                        break;
                    }
                    if (tL_error8 != null) {
                        if ("USERNAME_PURCHASE_AVAILABLE".equals(tL_error8.text)) {
                            int length2 = bqdVar.username.length();
                            kg1 kg1Var8 = uj1Var.Y;
                            if (length2 == 4) {
                                kg1Var8.setText(ki6.M0(2131743102, null));
                            } else {
                                kg1Var8.setText(ki6.M0(2131743106, null));
                            }
                            cke.X(uj1Var.Y, aje.z6, null);
                        } else if ("CHANNELS_ADMIN_PUBLIC_TOO_MUCH".equals(tL_error8.text)) {
                            cke.X(uj1Var.Y, aje.j7, null);
                            uj1Var.n0 = false;
                            uj1Var.s0();
                        }
                        uj1Var.d0 = false;
                    }
                    cke.X(uj1Var.Y, aje.j7, null);
                    uj1Var.Y.setText(ki6.M0(2131748551, null));
                    uj1Var.d0 = false;
                }
                break;
            case 17:
                ((yv1) obj5).q9((View) obj4, (boolean[]) obj3, (m8) obj2, (View) obj);
                break;
            case 18:
                yv1 yv1Var = (yv1) obj5;
                boolean[] zArr4 = (boolean[]) obj4;
                boolean[] zArr5 = (boolean[]) obj3;
                ImageView imageView2 = (ImageView) obj2;
                ImageView imageView3 = (ImageView) obj;
                if (!zArr4[0]) {
                    zArr4[0] = true;
                    long[] jArr = {-1};
                    mp1 mp1Var = new mp1(jArr, zArr5, imageView2, imageView3);
                    c1e c1eVar = new c1e();
                    c1eVar.msg_id = yv1Var.A5.j1();
                    c1eVar.peer = yv1Var.getMessagesController().p1(yv1Var.A5.k.peer_id);
                    c1eVar.transcription_id = yv1Var.A5.k.voiceTranscriptionId;
                    c1eVar.good = zArr5[0];
                    yv1Var.getConnectionsManager().sendRequest(c1eVar, new dp0(yv1Var, mp1Var, jArr, b2));
                    nm.i3(mp1Var, 150L);
                    break;
                }
                break;
            case 19:
                kv1 kv1Var = (kv1) obj5;
                ze[] zeVarArr = (ze[]) obj3;
                xa7 xa7Var = (xa7) obj2;
                n1 n1Var = (n1) obj;
                yv1 yv1Var2 = kv1Var.a;
                if (((TLRPC.Message) obj4).suggested_post.schedule_date == 0) {
                    zeVarArr[0].setOnDismissListener(null);
                    dz0 dz0Var = (dz0) qk.Q(yv1Var2.getParentActivity(), 0L, new y11((Object) kv1Var, (Object) xa7Var, (byte) 18), yv1Var2.getResourceProvider(), 1).b;
                    dz0Var.show();
                    dz0Var.setOnDismissListener(n1Var);
                    break;
                } else {
                    yv1Var2.getMessagesController().t(xa7Var.k.id, 0, fj3.n(xa7Var.k.peer_id), null, false);
                    break;
                }
            case 20:
                c cVar = (c) obj5;
                FrameLayout frameLayout = (FrameLayout) obj4;
                fz1 fz1Var = (fz1) obj3;
                ChatActivityEnterView chatActivityEnterView = cVar.a;
                float f = ChatActivityEnterView.s9;
                mq3 F0 = chatActivityEnterView.F0();
                bz1 bz1Var = new bz1(cVar, frameLayout, b5);
                mg2 mg2Var = new mg2((tkf) obj2, b2);
                az1 az1Var = new az1((nkf) obj, frameLayout, b4);
                F0.j();
                Context context3 = F0.h;
                wie wieVar = F0.n;
                s25 s25Var = new s25(context3, fz1Var, wieVar, bz1Var);
                int[] iArr3 = new int[2];
                fz1Var.getLocationInWindow(iArr3);
                s25Var.f0 = iArr3[1] > nm.q.y / 2;
                s25Var.d0 = true;
                s25Var.P = nm.M(220.0f);
                s25Var.O = aje.q1(0.74f, aje.u0(aje.X5, wieVar));
                s25Var.n = nm.M(292.0f);
                int u0 = aje.u0(aje.A6, wieVar);
                ArrayList M3 = F0.M();
                int size = M3.size();
                while (b6 < size) {
                    gp3 gp3Var = (gp3) M3.get(b6);
                    s25Var.a(new lq3(F0.h, gp3Var, u0, F0.f.a.U, false), 44, new zg3(mg2Var, gp3Var, (byte) 20));
                    b6++;
                }
                s25Var.setFocusableInTouchMode(true);
                s25Var.setOnKeyListener(new cz1(s25Var, (byte) 3));
                s25Var.U = az1Var;
                frameLayout.addView(s25Var, new FrameLayout.LayoutParams(-1, -1));
                s25Var.requestFocus();
                s25Var.g();
                break;
            case 21:
                c cVar2 = (c) obj5;
                zkf zkfVar = (zkf) obj4;
                pkf pkfVar = (pkf) obj2;
                blf blfVar = (blf) obj;
                ChatActivityEnterView chatActivityEnterView2 = cVar2.a;
                km8 h6 = chatActivityEnterView2.H3.h6(zkfVar, (u6g) obj3);
                if (h6 == null) {
                    nm.F2(zkfVar);
                    break;
                } else {
                    int M02 = chatActivityEnterView2.M0(aje.y8);
                    ArrayList M4 = chatActivityEnterView2.F0().M();
                    int size2 = M4.size();
                    int i16 = 0;
                    while (i16 < size2) {
                        Object obj6 = M4.get(i16);
                        i16++;
                        gp3 gp3Var2 = (gp3) obj6;
                        h6.e(new lq3(chatActivityEnterView2.getContext(), gp3Var2, M02, chatActivityEnterView2.U, false), 48, new az1(pkfVar, gp3Var2, b6));
                    }
                    h6.M = new az1(cVar2, zkfVar, b5);
                    chatActivityEnterView2.w1 = true;
                    ChatActivityEnterView.RecordCircle recordCircle = chatActivityEnterView2.F2;
                    if (recordCircle != null) {
                        recordCircle.invalidate();
                    }
                    Objects.requireNonNull(blfVar);
                    h6.N = new mg2(blfVar, b3);
                    int[] iArr4 = new int[2];
                    chatActivityEnterView2.getLocationInWindow(iArr4);
                    h6.I = iArr4[1];
                    h6.K = nm.M(316.0f);
                    h6.o();
                    break;
                }
            case 22:
                a();
                break;
            case 23:
                ((lf2) obj5).t0((TLRPC.TL_error) obj4, (y2c) obj3, (TwoStepVerificationActivity) obj2, (mqd) obj);
                break;
            case 24:
                sg2 sg2Var = (sg2) obj5;
                c3d c3dVar = (c3d) obj4;
                ArrayList arrayList2 = (ArrayList) obj3;
                ArrayList arrayList3 = (ArrayList) obj2;
                eg2 eg2Var = (eg2) obj;
                rg2 rg2Var = sg2Var.f;
                rg2Var.e = c3dVar.next_offset;
                rg2Var.a = c3dVar.hash;
                rg2Var.b = System.currentTimeMillis();
                ArrayList arrayList4 = (ArrayList) rg2Var.d;
                if (arrayList4 == null) {
                    rg2Var.d = new ArrayList(arrayList2);
                } else {
                    arrayList4.addAll(arrayList2);
                }
                if (TextUtils.isEmpty(c3dVar.next_offset)) {
                    rg2Var.c = true;
                }
                int size3 = arrayList2.size();
                int i17 = 0;
                while (i17 < size3) {
                    Object obj7 = arrayList2.get(i17);
                    i17++;
                    x24 x24Var = (x24) obj7;
                    HashMap hashMap3 = sg2Var.e;
                    hke hkeVar = x24Var.c;
                    if (hkeVar == null) {
                        str4 = null;
                    } else {
                        str4 = hkeVar.b;
                        if (str4 == null) {
                            str4 = hkeVar.a;
                        }
                    }
                    hashMap3.put(str4, x24Var);
                }
                int size4 = arrayList3.size();
                while (i2 < size4) {
                    Object obj8 = arrayList3.get(i2);
                    i2++;
                    wwb wwbVar = (wwb) obj8;
                    sg2Var.r(fj3.n(wwbVar.gift.theme_peer), wwbVar.gift.slug);
                }
                eg2Var.onComplete(null);
                break;
            case 25:
                b();
                break;
            case 26:
                c();
                break;
            case 27:
                ((zm3) obj5).x4((TLObject) obj3, (rzc) obj2, (gqb) obj, (TLRPC.TL_error) obj4);
                break;
            case 28:
                d();
                break;
            default:
                ic4 ic4Var = (ic4) obj5;
                TLObject tLObject8 = (TLObject) obj4;
                nyd nydVar = (nyd) obj3;
                ArrayList arrayList5 = (ArrayList) obj2;
                HashMap hashMap4 = (HashMap) obj;
                ArrayList arrayList6 = new ArrayList();
                if (tLObject8 instanceof Vector) {
                    ArrayList arrayList7 = ((Vector) tLObject8).objects;
                    for (int i18 = 0; i18 < arrayList7.size(); i18++) {
                        if (arrayList7.get(i18) instanceof g0c) {
                            arrayList6.add((g0c) arrayList7.get(i18));
                        }
                    }
                }
                HashMap hashMap5 = new HashMap();
                for (int i19 = 0; i19 < Math.min(nydVar.msg_id.size(), arrayList6.size()); i19++) {
                    Integer num = nydVar.msg_id.get(i19);
                    num.getClass();
                    hashMap5.put(num, (g0c) arrayList6.get(i19));
                }
                int i20 = 0;
                for (int i21 = 0; i21 < nydVar.msg_id.size(); i21++) {
                    hc4 hc4Var = (hc4) arrayList5.get(i21);
                    Integer num2 = nydVar.msg_id.get(i21);
                    num2.getClass();
                    g0c g0cVar = (g0c) hashMap5.get(num2);
                    d8f d8fVar3 = (d8f) hashMap4.get(hc4Var);
                    if (g0cVar != null && !g0cVar.need_check && d8fVar3 != null) {
                        d8fVar3.a(g0cVar);
                        i20++;
                        ic4Var.d.remove(hc4Var);
                    }
                }
                if (i20 > 0) {
                    yv7.f(ic4Var.a).k(yv7.H3, new Object[0]);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ sg7(uv7 uv7Var, Object obj, Object obj2, Object obj3, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = uv7Var;
        this.d = obj;
        this.e = obj2;
        this.f = obj3;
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

    public /* synthetic */ sg7(TLObject tLObject, gj7 gj7Var, bw0 bw0Var, no0 no0Var, TLRPC.TL_error tL_error) {
        this.a = (byte) 4;
        this.d = tLObject;
        this.b = gj7Var;
        this.e = bw0Var;
        this.f = no0Var;
        this.c = tL_error;
    }

    public /* synthetic */ sg7(TLRPC.TL_error tL_error, d8f d8fVar, TLObject tLObject, gj7 gj7Var, d8f d8fVar2, byte b) {
        this.a = b;
        this.c = tL_error;
        this.d = d8fVar;
        this.e = tLObject;
        this.b = gj7Var;
        this.f = d8fVar2;
    }

    public /* synthetic */ sg7(e eVar, String str, TLRPC.TL_error tL_error, TLObject tLObject, TLMethod tLMethod, byte b) {
        this.a = b;
        this.b = eVar;
        this.d = str;
        this.c = tL_error;
        this.e = tLObject;
        this.f = tLMethod;
    }
}
