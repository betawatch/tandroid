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
import org.telegram.tgnet.Vector;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.web.BotWebViewContainer$WebViewProxy;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ib7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ ib7(sw0 sw0Var, TLObject tLObject, String[] strArr, bvb bvbVar, bf bfVar) {
        this.a = (byte) 8;
        this.b = sw0Var;
        this.d = tLObject;
        this.e = strArr;
        this.c = bvbVar;
        this.f = bfVar;
    }

    private final void a() {
        m92 m92Var = (m92) this.b;
        String str = (String) this.d;
        bvb bvbVar = (bvb) this.c;
        TLObject tLObject = (TLObject) this.e;
        d2e d2eVar = (d2e) this.f;
        m92Var.l0 = 0;
        String str2 = m92Var.m0;
        if (str2 == null || !str2.equals(str)) {
            return;
        }
        if (bvbVar == null) {
            if (dja.b(xfb.b, tLObject)) {
                m92Var.h.setText(md6.a0("LinkAvailable", null, 2131748560, str));
                m92Var.h.setTextColorByKey(eve.q6);
                m92Var.o0 = true;
                return;
            }
        } else if ("USERNAME_INVALID".equals(bvbVar.text) && d2eVar.username.length() == 4) {
            m92Var.h.setText(md6.M0(2131743005, null));
            fwe.X(m92Var.h.getTextView(), eve.j7, null);
            m92Var.o0 = false;
        }
        if (bvbVar != null) {
            if ("USERNAME_PURCHASE_AVAILABLE".equals(bvbVar.text)) {
                int length = d2eVar.username.length();
                i92 i92Var = m92Var.h;
                if (length == 4) {
                    i92Var.setText(md6.M0(2131743004, null));
                } else {
                    i92Var.setText(md6.M0(2131743008, null));
                }
                fwe.X(m92Var.h.getTextView(), eve.z6, null);
            } else if ("CHANNELS_ADMIN_PUBLIC_TOO_MUCH".equals(bvbVar.text)) {
                m92Var.g0 = false;
                m92Var.m0();
            }
            m92Var.o0 = false;
        }
        m92Var.h.setText(md6.M0(2131748548, null));
        m92Var.h.setTextColorByKey(eve.j7);
        m92Var.o0 = false;
    }

    private final void b() {
        mf2 mf2Var = (mf2) this.b;
        ArrayList arrayList = (ArrayList) this.c;
        xj6 xj6Var = (xj6) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        ArrayList arrayList3 = (ArrayList) this.f;
        jv9 jv9Var = mf2Var.h;
        nf2 nf2Var = mf2Var.H;
        if (nf2Var.r1) {
            mf2Var.s = false;
            mf2Var.d = arrayList;
            mf2Var.e = xj6Var;
            mf2Var.f = arrayList2;
            jv9Var.f(arrayList, null);
            if (!lc2.T(nf2Var.n)) {
                ArrayList arrayList4 = jv9Var.g;
                arrayList4.clear();
                arrayList4.addAll(arrayList3);
            }
            int i = mf2Var.r;
            mf2Var.f();
            if (mf2Var.r > i) {
                nf2Var.K0(i);
            }
            if (jv9Var.e() || mf2Var.r != 0) {
                return;
            }
            nf2Var.b.e(false, true);
        }
    }

    private final void c() {
        aw2 aw2Var = (aw2) this.b;
        bvb bvbVar = (bvb) this.c;
        TLObject tLObject = (TLObject) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        hbe hbeVar = (hbe) this.f;
        if (bvbVar == null && (tLObject instanceof cod)) {
            cod codVar = (cod) tLObject;
            ArrayList<vzc> arrayList2 = codVar.sets;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                vzc vzcVar = arrayList2.get(i);
                i++;
                vzc vzcVar2 = vzcVar;
                uzc uzcVar = vzcVar2.set;
                if (!uzcVar.emojis && !uzcVar.masks) {
                    k5c k5cVar = new k5c();
                    k5cVar.id = vzcVar2.set.id;
                    jpd o0 = ut6.e0(aw2Var.r).o0(k5cVar, true);
                    if (o0 == null || o0.documents.size() < 120) {
                        arrayList.add(vzcVar2);
                    }
                }
            }
            if (codVar.sets.size() == hbeVar.limit) {
                hbeVar.offset_id = ((vzc) b50.g(1, codVar.sets)).set.id;
                ConnectionsManager.getInstance(aw2Var.r).sendRequest(hbeVar, new to0((Object) aw2Var, (Object) arrayList, (Object) hbeVar, (byte) 20));
            }
        }
    }

    private final void d() {
        DictationAsr.a0((String) this.b, (boolean[]) this.c, (j9f) this.d, (qg2) this.e, (wm3) this.f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:279:0x06be  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x06c5  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x06d3  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x06f3  */
    /* JADX WARN: Removed duplicated region for block: B:331:0x078f  */
    /* JADX WARN: Type inference failed for: r1v7, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r2v10, types: [android.view.View, java.lang.Object, xo] */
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
        JSONObject c;
        LaunchActivity launchActivity;
        int i;
        String str4;
        byte b = this.a;
        byte b2 = 17;
        byte b3 = 16;
        xfb xfbVar = xfb.b;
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
                sk.c0(((rd7) obj5).currentAccount, (bvb) obj4, (e) obj3, (g4e) obj2, new Object[0]);
                ((Runnable) obj).run();
                break;
            case 1:
                rd7 rd7Var = (rd7) obj5;
                w8d w8dVar = (w8d) obj3;
                jlb jlbVar = (jlb) obj2;
                dd7 dd7Var = (dd7) obj;
                bvb bvbVar = (bvb) obj4;
                e R = LaunchActivity.R();
                if (R != null && R.getParentActivity() != null) {
                    u56 u56Var = new u56(11, rd7Var.currentAccount, null, R.getParentActivity(), R);
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(w8dVar);
                    u56Var.p1(jlbVar, arrayList, null, null, null);
                    u56Var.show();
                }
                dd7Var.c(bvbVar);
                break;
            case 2:
                bvb bvbVar2 = (bvb) obj4;
                xjf xjfVar = (xjf) obj3;
                TLObject tLObject = (TLObject) obj2;
                rd7 rd7Var2 = (rd7) obj5;
                xjf xjfVar2 = (xjf) obj;
                if (bvbVar2 != null) {
                    xjfVar.a(bvbVar2);
                    break;
                } else if (tLObject instanceof vsd) {
                    vsd vsdVar = (vsd) tLObject;
                    rd7Var2.o4(vsdVar.users, false);
                    rd7Var2.h4(vsdVar.chats, false);
                    xjfVar2.a(vsdVar);
                    break;
                }
                break;
            case 3:
                bvb bvbVar3 = (bvb) obj4;
                x0 x0Var = (x0) obj3;
                TLObject tLObject2 = (TLObject) obj2;
                rd7 rd7Var3 = (rd7) obj5;
                ec7 ec7Var = (ec7) obj;
                if (bvbVar3 != null) {
                    x0Var.a(bvbVar3);
                    break;
                } else if (tLObject2 instanceof vsd) {
                    vsd vsdVar2 = (vsd) tLObject2;
                    rd7Var3.o4(vsdVar2.users, false);
                    rd7Var3.h4(vsdVar2.chats, false);
                    ec7Var.a(vsdVar2);
                    break;
                }
                break;
            case 4:
                TLObject tLObject3 = (TLObject) obj3;
                rd7 rd7Var4 = (rd7) obj5;
                mv0 mv0Var = (mv0) obj2;
                eo0 eo0Var = (eo0) obj;
                bvb bvbVar4 = (bvb) obj4;
                if (tLObject3 instanceof gqd) {
                    gqd gqdVar = (gqd) tLObject3;
                    rd7Var4.h4(gqdVar.chats, false);
                    rd7Var4.o4(gqdVar.users, false);
                    mv0Var.a(gqdVar);
                }
                eo0Var.a(bvbVar4);
                break;
            case 5:
                sw0 sw0Var = (sw0) obj5;
                String str5 = (String) obj3;
                t0c t0cVar = (t0c) obj2;
                TLObject tLObject4 = (TLObject) obj;
                if (((bvb) obj4) != null) {
                    sw0Var.D(str5, "failed", false);
                    break;
                } else {
                    sw0Var.c.m(t0cVar, str5, tLObject4);
                    break;
                }
            case 6:
                sw0 sw0Var2 = (sw0) obj5;
                qw0 qw0Var = (qw0) obj3;
                String str6 = (String) obj2;
                String str7 = (String) obj;
                if (dja.b(xfbVar, (TLObject) obj4)) {
                    Context context = sw0Var2.getContext();
                    String r = hif.r(sw0Var2.b0);
                    final mv0 mv0Var2 = new mv0((Object) sw0Var2, (Object) qw0Var, (Object) str6, (Object) str7, (byte) 1);
                    HashMap hashMap = xq0.g;
                    ?? alertDialog$Builder = new AlertDialog$Builder(context);
                    String M0 = md6.M0(2131753050, null);
                    bf bfVar = alertDialog$Builder.a;
                    bfVar.V = M0;
                    bfVar.X = pm.X2(md6.a0(null, null, 2131753051, r));
                    ?? linearLayout = new LinearLayout(context);
                    linearLayout.setPadding(pm.M(22.0f), 0, pm.M(22.0f), 0);
                    linearLayout.setOrientation(0);
                    ImageView imageView = new ImageView(context);
                    imageView.setScaleType(ImageView.ScaleType.CENTER);
                    int M = pm.M(44.0f);
                    int i3 = eve.xi;
                    ShapeDrawable I = eve.I(M, eve.v0(null, i3, false));
                    bwe M2 = fwe.M(i3);
                    imageView.setBackground(I);
                    fwe.j(imageView, I, M2, null, null);
                    imageView.setImageResource(R.drawable.msg_round_file_s);
                    linearLayout.addView(imageView, f2i.t(44, 44, 19, 0, 0, 10, 0));
                    ?? linearLayout2 = new LinearLayout(context);
                    linearLayout2.setOrientation(1);
                    TextView k = s98.k(context, 1, 15.0f);
                    k.setTypeface(pm.o());
                    k.setText(str7);
                    fwe.X(k, eve.h5, null);
                    linearLayout2.addView(k, f2i.k(0.0f, 0.0f, 0.0f, 3.0f, -1, -2));
                    ?? xoVar = new xo(context, true, true, true);
                    xoVar.setTextSize(pm.M(12.0f));
                    SpannableString spannableString = new SpannableString("l");
                    hc6 hc6Var = new hc6(pm.M(55.0f), xoVar);
                    int i4 = eve.pe;
                    hc6Var.a(eve.q1(0.35f, eve.v0(null, i4, false)), eve.q1(0.075f, eve.v0(null, i4, false)));
                    spannableString.setSpan(hc6Var, 0, 1, 33);
                    xoVar.setText(spannableString);
                    d dVar = new d(xoVar, b3);
                    HashMap hashMap2 = xq0.h;
                    if (hashMap2.containsKey(str6)) {
                        Pair pair = (Pair) hashMap2.get(str6);
                        dVar.a((String) pair.first, (Long) pair.second);
                    } else {
                        new rq0(str6, dVar).execute(str6);
                    }
                    fwe.U(xoVar, i4, null);
                    linearLayout2.addView(xoVar, f2i.o(-1, 15));
                    linearLayout.addView(linearLayout2, f2i.t(-1, -2, 23, 0, 0, 0, 2));
                    alertDialog$Builder.n(linearLayout);
                    final boolean[] zArr = new boolean[1];
                    final byte b7 = 0;
                    alertDialog$Builder.g(md6.M0(2131752532, null), new te() { // from class: qq0
                        @Override // te
                        public final void r(bf bfVar2, int i5) {
                            byte b8 = b7;
                            mv0 mv0Var3 = mv0Var2;
                            boolean[] zArr2 = zArr;
                            switch (b8) {
                                case 0:
                                    if (!zArr2[0]) {
                                        mv0Var3.a(Boolean.FALSE);
                                        zArr2[0] = true;
                                        break;
                                    }
                                    break;
                                default:
                                    if (!zArr2[0]) {
                                        mv0Var3.a(Boolean.TRUE);
                                        zArr2[0] = true;
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    alertDialog$Builder.j(md6.M0(2131753052, null), new te() { // from class: qq0
                        @Override // te
                        public final void r(bf bfVar2, int i5) {
                            byte b8 = b5;
                            mv0 mv0Var3 = mv0Var2;
                            boolean[] zArr2 = zArr;
                            switch (b8) {
                                case 0:
                                    if (!zArr2[0]) {
                                        mv0Var3.a(Boolean.FALSE);
                                        zArr2[0] = true;
                                        break;
                                    }
                                    break;
                                default:
                                    if (!zArr2[0]) {
                                        mv0Var3.a(Boolean.TRUE);
                                        zArr2[0] = true;
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    bfVar.setOnDismissListener(new ch(zArr, mv0Var2, (byte) 5));
                    bfVar.show();
                    break;
                } else {
                    sw0Var2.u(qw0Var, "file_download_requested", sw0.x("cancelled", "status"));
                    break;
                }
            case 7:
                sw0 sw0Var3 = (sw0) obj5;
                qw0 qw0Var2 = (qw0) obj3;
                String str8 = (String) obj2;
                String str9 = (String) obj;
                if (((WebView) obj4) != sw0Var3.a || !sw0Var3.m(qw0Var2)) {
                    sw0Var3.e("onBotWebMessage ignored after document change");
                    break;
                } else {
                    sw0Var3.C(sw0Var3.v0, qw0Var2, str8, str9);
                    break;
                }
            case 8:
                sw0 sw0Var4 = (sw0) obj5;
                TLObject tLObject5 = (TLObject) obj3;
                String[] strArr = (String[]) obj2;
                bvb bvbVar5 = (bvb) obj4;
                bf bfVar2 = (bf) obj;
                if (tLObject5 != null) {
                    strArr[0] = "allowed";
                    if (tLObject5 instanceof k8d) {
                        rd7.w1(sw0Var4.Q).d4((k8d) tLObject5, false);
                    }
                }
                if (bvbVar5 != null) {
                    sw0Var4.Y(bvbVar5.text);
                }
                bfVar2.dismiss();
                break;
            case 9:
                String str10 = (String) obj4;
                String str11 = (String) obj3;
                String str12 = (String) obj2;
                String str13 = (String) obj;
                ow0 ow0Var = ((nw0) obj5).a;
                try {
                    DownloadManager.Request request = new DownloadManager.Request(Uri.parse(str10));
                    request.setMimeType(str11);
                    request.addRequestHeader("User-Agent", str12);
                    request.setDescription(md6.M0(2131742175, null));
                    request.setTitle(str13);
                    request.setNotificationVisibility(1);
                    request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, str13);
                    DownloadManager downloadManager = (DownloadManager) ow0Var.getContext().getSystemService("download");
                    if (downloadManager != null) {
                        downloadManager.enqueue(request);
                    }
                    sw0 sw0Var5 = ow0Var.U;
                    if (sw0Var5 != null) {
                        new d41(sw0Var5, sw0Var5.e).Q(R.raw.ic_download, 36, pm.X2(md6.a0(null, null, 2131742174, str13))).k(true);
                        break;
                    }
                } catch (Exception e) {
                    xc4.g(e, true);
                    return;
                }
                break;
            case 10:
                BotWebViewContainer$WebViewProxy botWebViewContainer$WebViewProxy = (BotWebViewContainer$WebViewProxy) obj5;
                String str14 = (String) obj4;
                byte[] bArr = (byte[]) obj3;
                String str15 = (String) obj2;
                String str16 = (String) obj;
                ow0 ow0Var2 = botWebViewContainer$WebViewProxy.b;
                if (botWebViewContainer$WebViewProxy.a != null) {
                    long currentTimeMillis = System.currentTimeMillis();
                    sw0 sw0Var6 = botWebViewContainer$WebViewProxy.a;
                    int i5 = 0;
                    if (currentTimeMillis - sw0Var6.T > 10000) {
                        ow0Var2.c("window.navigator.__share__receive(\"security\")");
                        break;
                    } else {
                        sw0Var6.T = 0L;
                        Context context2 = ow0Var2.getContext();
                        Activity X = pm.X(context2);
                        if (X == null && (launchActivity = LaunchActivity.N1) != null) {
                            X = launchActivity;
                        }
                        if (context2 == null || X == null || !(X instanceof LaunchActivity) || X.isFinishing() || !ow0Var2.isAttachedToWindow()) {
                            ow0Var2.c("window.navigator.__share__receive(\"security\")");
                            break;
                        } else {
                            LaunchActivity launchActivity2 = (LaunchActivity) X;
                            try {
                                c = y8i.c(str14);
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
                                xc4.g(e, true);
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
                                launchActivity2.w1 = new fe2(botWebViewContainer$WebViewProxy, (byte) 8);
                                launchActivity2.startActivityForResult(Intent.createChooser(intent, md6.M0(2131744982, null)), 521);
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
                                        File B = sc4.B(4);
                                        StringBuilder sb3 = new StringBuilder();
                                        sb3.append(sc4.s(str15 == null ? "file" : str15));
                                        sb3.append(i5 > 0 ? vd4.q(i5, " (", ")") : "");
                                        file = new File(B, sb3.toString());
                                        i5++;
                                    } else {
                                        try {
                                            FileOutputStream fileOutputStream = new FileOutputStream(file);
                                            fileOutputStream.write(bArr);
                                            fileOutputStream.close();
                                        } catch (Exception e5) {
                                            xc4.g(e5, true);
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
                                            xc4.g(e6, true);
                                        }
                                    }
                                }
                            } else {
                                intent2.setType("text/plain");
                            }
                            launchActivity2.w1 = new fe2(botWebViewContainer$WebViewProxy, (byte) 8);
                            launchActivity2.startActivityForResult(Intent.createChooser(intent2, md6.M0(2131744982, null)), 521);
                        }
                    }
                }
                break;
            case 11:
                y81 y81Var = (y81) obj5;
                e81 e81Var = (e81) obj4;
                gsb gsbVar = (gsb) obj3;
                e81Var.e.b = false;
                gsbVar.title = (String) obj2;
                gsbVar.performer = (String) obj;
                srf srfVar = y81Var.n;
                for (int i6 = 0; i6 < srfVar.getViewPages().length; i6++) {
                    a89 a = y81Var.a(srfVar.getViewPages()[i6]);
                    if (a != null && ((k81) a.getAdapter()).d == 3) {
                        k81 k81Var = (k81) a.getAdapter();
                        int i7 = 0;
                        while (true) {
                            if (i7 >= k81Var.e.size()) {
                                break;
                            } else if (((r81) k81Var.e.get(i7)).d == e81Var) {
                                k81Var.g(i7);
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
                sf1 sf1Var = (sf1) obj5;
                String str17 = (String) obj3;
                bvb bvbVar6 = (bvb) obj4;
                TLObject tLObject6 = (TLObject) obj2;
                vvd vvdVar = (vvd) obj;
                sf1Var.e = 0;
                String str18 = sf1Var.f;
                if (str18 != null && str18.equals(str17)) {
                    if (bvbVar6 != null || !dja.b(xfbVar, tLObject6)) {
                        if (sf1Var.K != null) {
                            if (bvbVar6 != null && "USERNAME_INVALID".equals(bvbVar6.text) && vvdVar.username.length() == 4) {
                                sf1Var.K.setText(md6.M0(2131743005, null));
                                qf1 qf1Var = sf1Var.K;
                                int i8 = eve.j7;
                                qf1Var.setTag(Integer.valueOf(i8));
                                fwe.X(sf1Var.K, i8, null);
                            } else if (bvbVar6 == null || !"USERNAME_PURCHASE_AVAILABLE".equals(bvbVar6.text)) {
                                sf1Var.K.setText(md6.M0(2131743009, null));
                                qf1 qf1Var2 = sf1Var.K;
                                int i9 = eve.j7;
                                qf1Var2.setTag(Integer.valueOf(i9));
                                fwe.X(sf1Var.K, i9, null);
                            } else {
                                int length = vvdVar.username.length();
                                qf1 qf1Var3 = sf1Var.K;
                                if (length == 4) {
                                    qf1Var3.setText(md6.M0(2131743004, null));
                                } else {
                                    qf1Var3.setText(md6.M0(2131743008, null));
                                }
                                qf1 qf1Var4 = sf1Var.K;
                                int i10 = eve.z6;
                                qf1Var4.setTag(Integer.valueOf(i10));
                                fwe.X(sf1Var.K, i10, null);
                            }
                            rf1 rf1Var = sf1Var.J;
                            if (rf1Var != null) {
                                int i11 = rf1.f;
                                rf1Var.a();
                                break;
                            }
                        }
                    } else {
                        qf1 qf1Var5 = sf1Var.K;
                        if (qf1Var5 != null) {
                            qf1Var5.setText(md6.a0("UsernameAvailable", null, 2131743018, str17));
                            qf1 qf1Var6 = sf1Var.K;
                            int i12 = eve.q6;
                            qf1Var6.setTag(Integer.valueOf(i12));
                            fwe.X(sf1Var.K, i12, null);
                            rf1 rf1Var2 = sf1Var.J;
                            if (rf1Var2 != null) {
                                int i13 = rf1.f;
                                rf1Var2.a();
                                break;
                            }
                        }
                    }
                }
                break;
            case 14:
                xmd xmdVar = (xmd) obj3;
                boolean[] zArr2 = (boolean[]) obj2;
                bf bfVar3 = (bf) obj;
                pg1 pg1Var = ((lg1) obj5).a.n;
                pg1Var.F0 = false;
                pg1Var.D0.put(((cvb) obj4).link, xmdVar == null ? 0 : xmdVar);
                if (!zArr2[0]) {
                    bfVar3.dismiss();
                    if (xmdVar != null) {
                        pg1Var.m1(xmdVar, pg1Var.E0);
                        break;
                    } else {
                        sr2.u(null, 2131748549, d41.b0(pg1Var), R.raw.linkbroken, 36);
                        break;
                    }
                }
                break;
            case 15:
                mi1 mi1Var = (mi1) obj5;
                boolean[] zArr3 = (boolean[]) obj3;
                int[] iArr = (int[]) obj2;
                int[] iArr2 = (int[]) obj;
                bvb bvbVar7 = (bvb) obj4;
                mi1Var.getClass();
                if (!zArr3[0] && (i = iArr[0]) < iArr2[0]) {
                    if (bvbVar7 != null) {
                        zArr3[0] = true;
                        if ("BOOSTS_REQUIRED".equals(bvbVar7.text)) {
                            mi1Var.getMessagesController().I0().W(mi1Var.a, mi1Var.c, new rh1(mi1Var, b6));
                            break;
                        } else {
                            mi1Var.T.setLoading(false);
                            d41.b0(mi1Var).Q(R.raw.error, 36, md6.a0(null, null, 2131743229, bvbVar7.text)).j();
                            break;
                        }
                    } else {
                        int i14 = i + 1;
                        iArr[0] = i14;
                        if (i14 == iArr2[0]) {
                            mi1Var.finishFragment();
                            e eVar = mi1Var.p0;
                            if (eVar != null) {
                                if (eVar instanceof b92) {
                                    ((b92) eVar).B0();
                                }
                                sr2.u(null, mi1Var.d ? 2131749140 : 2131752396, d41.b0(mi1Var.p0), R.raw.contact_check, 36);
                                mi1Var.p0 = null;
                            }
                            mi1Var.T.setLoading(false);
                            break;
                        }
                    }
                }
                break;
            case 16:
                xi1 xi1Var = (xi1) obj5;
                String str19 = (String) obj3;
                bvb bvbVar8 = (bvb) obj4;
                TLObject tLObject7 = (TLObject) obj2;
                d2e d2eVar = (d2e) obj;
                xi1Var.a0 = 0;
                String str20 = xi1Var.b0;
                if (str20 != null && str20.equals(str19)) {
                    if (bvbVar8 == null) {
                        if (dja.b(xfbVar, tLObject7)) {
                            xi1Var.Y.setText(md6.a0("LinkAvailable", null, 2131748560, str19));
                            qf1 qf1Var7 = xi1Var.Y;
                            int i15 = eve.q6;
                            qf1Var7.setTag(Integer.valueOf(i15));
                            fwe.X(xi1Var.Y, i15, null);
                            xi1Var.d0 = true;
                            break;
                        }
                    } else if ("USERNAME_INVALID".equals(bvbVar8.text) && d2eVar.username.length() == 4) {
                        xi1Var.Y.setText(md6.M0(2131743005, null));
                        fwe.X(xi1Var.Y, eve.j7, null);
                        xi1Var.d0 = false;
                        break;
                    }
                    if (bvbVar8 != null) {
                        if ("USERNAME_PURCHASE_AVAILABLE".equals(bvbVar8.text)) {
                            int length2 = d2eVar.username.length();
                            qf1 qf1Var8 = xi1Var.Y;
                            if (length2 == 4) {
                                qf1Var8.setText(md6.M0(2131743004, null));
                            } else {
                                qf1Var8.setText(md6.M0(2131743008, null));
                            }
                            fwe.X(xi1Var.Y, eve.z6, null);
                        } else if ("CHANNELS_ADMIN_PUBLIC_TOO_MUCH".equals(bvbVar8.text)) {
                            fwe.X(xi1Var.Y, eve.j7, null);
                            xi1Var.n0 = false;
                            xi1Var.s0();
                        }
                        xi1Var.d0 = false;
                    }
                    fwe.X(xi1Var.Y, eve.j7, null);
                    xi1Var.Y.setText(md6.M0(2131748548, null));
                    xi1Var.d0 = false;
                }
                break;
            case 17:
                ((ku1) obj5).q9((View) obj4, (boolean[]) obj3, (o8) obj2, (View) obj);
                break;
            case 18:
                ku1 ku1Var = (ku1) obj5;
                boolean[] zArr4 = (boolean[]) obj4;
                boolean[] zArr5 = (boolean[]) obj3;
                ImageView imageView2 = (ImageView) obj2;
                ImageView imageView3 = (ImageView) obj;
                if (!zArr4[0]) {
                    zArr4[0] = true;
                    long[] jArr = {-1};
                    po1 po1Var = new po1(jArr, zArr5, imageView2, imageView3);
                    gde gdeVar = new gde();
                    gdeVar.msg_id = ku1Var.A5.j1();
                    gdeVar.peer = ku1Var.getMessagesController().p1(ku1Var.A5.k.peer_id);
                    gdeVar.transcription_id = ku1Var.A5.k.voiceTranscriptionId;
                    gdeVar.good = zArr5[0];
                    ku1Var.getConnectionsManager().sendRequest(gdeVar, new to0(ku1Var, po1Var, jArr, b2));
                    pm.i3(po1Var, 150L);
                    break;
                }
                break;
            case 19:
                wt1 wt1Var = (wt1) obj5;
                bf[] bfVarArr = (bf[]) obj3;
                n57 n57Var = (n57) obj2;
                n1 n1Var = (n1) obj;
                ku1 ku1Var2 = wt1Var.a;
                if (((a9c) obj4).suggested_post.schedule_date == 0) {
                    bfVarArr[0].setOnDismissListener(null);
                    ny0 ny0Var = (ny0) sk.Q(ku1Var2.getParentActivity(), 0L, new j11((Object) wt1Var, (Object) n57Var, (byte) 18), ku1Var2.getResourceProvider(), 1).a;
                    ny0Var.show();
                    ny0Var.setOnDismissListener(n1Var);
                    break;
                } else {
                    ku1Var2.getMessagesController().t(n57Var.k.id, 0, pth.n(n57Var.k.peer_id), null, false);
                    break;
                }
            case 20:
                c cVar = (c) obj5;
                FrameLayout frameLayout = (FrameLayout) obj4;
                sx1 sx1Var = (sx1) obj3;
                ChatActivityEnterView chatActivityEnterView = cVar.a;
                float f = ChatActivityEnterView.s9;
                on3 F0 = chatActivityEnterView.F0();
                ox1 ox1Var = new ox1(cVar, frameLayout, b5);
                fe2 fe2Var = new fe2((owf) obj2, b2);
                nx1 nx1Var = new nx1((jwf) obj, frameLayout, b4);
                F0.k();
                Context context3 = F0.h;
                ave aveVar = F0.n;
                iy4 iy4Var = new iy4(context3, sx1Var, aveVar, ox1Var);
                int[] iArr3 = new int[2];
                sx1Var.getLocationInWindow(iArr3);
                iy4Var.f0 = iArr3[1] > pm.q.y / 2;
                iy4Var.d0 = true;
                iy4Var.i(jq7.w3);
                iy4Var.O = eve.q1(0.74f, eve.u0(eve.X5, aveVar));
                iy4Var.n = pm.M(292.0f);
                int u0 = eve.u0(eve.A6, aveVar);
                ArrayList O = F0.O();
                int size = O.size();
                while (b6 < size) {
                    jm3 jm3Var = (jm3) O.get(b6);
                    iy4Var.a(new nn3(F0.h, jm3Var, u0, F0.f.a.U, false), 44, new fe3(fe2Var, jm3Var, (byte) 20));
                    b6++;
                }
                iy4Var.setFocusableInTouchMode(true);
                iy4Var.setOnKeyListener(new px1(iy4Var, (byte) 3));
                iy4Var.U = nx1Var;
                frameLayout.addView(iy4Var, new FrameLayout.LayoutParams(-1, -1));
                iy4Var.requestFocus();
                iy4Var.g();
                break;
            case 21:
                c cVar2 = (c) obj5;
                uwf uwfVar = (uwf) obj4;
                lwf lwfVar = (lwf) obj2;
                wwf wwfVar = (wwf) obj;
                ChatActivityEnterView chatActivityEnterView2 = cVar2.a;
                og8 h6 = chatActivityEnterView2.H3.h6(uwfVar, (t25) obj3);
                if (h6 == null) {
                    pm.F2(uwfVar);
                    break;
                } else {
                    int M02 = chatActivityEnterView2.M0(eve.y8);
                    ArrayList O2 = chatActivityEnterView2.F0().O();
                    int size2 = O2.size();
                    int i16 = 0;
                    while (i16 < size2) {
                        Object obj6 = O2.get(i16);
                        i16++;
                        jm3 jm3Var2 = (jm3) obj6;
                        h6.e(new nn3(chatActivityEnterView2.getContext(), jm3Var2, M02, chatActivityEnterView2.U, false), 48, new nx1(lwfVar, jm3Var2, b6));
                    }
                    h6.M = new nx1(cVar2, uwfVar, b5);
                    chatActivityEnterView2.w1 = true;
                    ChatActivityEnterView.RecordCircle recordCircle = chatActivityEnterView2.F2;
                    if (recordCircle != null) {
                        recordCircle.invalidate();
                    }
                    Objects.requireNonNull(wwfVar);
                    h6.N = new fe2(wwfVar, b3);
                    int[] iArr4 = new int[2];
                    chatActivityEnterView2.getLocationInWindow(iArr4);
                    h6.I = iArr4[1];
                    h6.K = pm.M(316.0f);
                    h6.o();
                    break;
                }
            case 22:
                a();
                break;
            case 23:
                ((hd2) obj5).t0((bvb) obj4, (yyb) obj3, (TwoStepVerificationActivity) obj2, (o2e) obj);
                break;
            case 24:
                le2 le2Var = (le2) obj5;
                bed bedVar = (bed) obj4;
                ArrayList arrayList2 = (ArrayList) obj3;
                ArrayList arrayList3 = (ArrayList) obj2;
                yg2 yg2Var = (yg2) obj;
                ke2 ke2Var = le2Var.f;
                ke2Var.e = bedVar.next_offset;
                ke2Var.a = bedVar.hash;
                ke2Var.b = System.currentTimeMillis();
                ArrayList arrayList4 = (ArrayList) ke2Var.d;
                if (arrayList4 == null) {
                    ke2Var.d = new ArrayList(arrayList2);
                } else {
                    arrayList4.addAll(arrayList2);
                }
                if (TextUtils.isEmpty(bedVar.next_offset)) {
                    ke2Var.c = true;
                }
                int size3 = arrayList2.size();
                int i17 = 0;
                while (i17 < size3) {
                    Object obj7 = arrayList2.get(i17);
                    i17++;
                    oz3 oz3Var = (oz3) obj7;
                    HashMap hashMap3 = le2Var.e;
                    kwe kweVar = oz3Var.c;
                    if (kweVar == null) {
                        str4 = null;
                    } else {
                        str4 = kweVar.b;
                        if (str4 == null) {
                            str4 = kweVar.a;
                        }
                    }
                    hashMap3.put(str4, oz3Var);
                }
                int size4 = arrayList3.size();
                while (i2 < size4) {
                    Object obj8 = arrayList3.get(i2);
                    i2++;
                    lob lobVar = (lob) obj8;
                    le2Var.r(pth.n(lobVar.gift.theme_peer), lobVar.gift.slug);
                }
                yg2Var.onComplete(null);
                break;
            case 25:
                b();
                break;
            case 26:
                c();
                break;
            case 27:
                ((dk3) obj5).x4((TLObject) obj3, (x8d) obj2, (wfb) obj, (bvb) obj4);
                break;
            case 28:
                d();
                break;
            default:
                q84 q84Var = (q84) obj5;
                TLObject tLObject8 = (TLObject) obj4;
                oae oaeVar = (oae) obj3;
                ArrayList arrayList5 = (ArrayList) obj2;
                HashMap hashMap4 = (HashMap) obj;
                ArrayList arrayList6 = new ArrayList();
                if (tLObject8 instanceof Vector) {
                    ArrayList arrayList7 = ((Vector) tLObject8).objects;
                    for (int i18 = 0; i18 < arrayList7.size(); i18++) {
                        if (arrayList7.get(i18) instanceof mvb) {
                            arrayList6.add((mvb) arrayList7.get(i18));
                        }
                    }
                }
                HashMap hashMap5 = new HashMap();
                for (int i19 = 0; i19 < Math.min(oaeVar.msg_id.size(), arrayList6.size()); i19++) {
                    Integer num = oaeVar.msg_id.get(i19);
                    num.getClass();
                    hashMap5.put(num, (mvb) arrayList6.get(i19));
                }
                int i20 = 0;
                for (int i21 = 0; i21 < oaeVar.msg_id.size(); i21++) {
                    p84 p84Var = (p84) arrayList5.get(i21);
                    Integer num2 = oaeVar.msg_id.get(i21);
                    num2.getClass();
                    mvb mvbVar = (mvb) hashMap5.get(num2);
                    xjf xjfVar3 = (xjf) hashMap4.get(p84Var);
                    if (mvbVar != null && !mvbVar.need_check && xjfVar3 != null) {
                        xjfVar3.a(mvbVar);
                        i20++;
                        q84Var.d.remove(p84Var);
                    }
                }
                if (i20 > 0) {
                    jq7.f(q84Var.a).k(jq7.H3, new Object[0]);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ ib7(fq7 fq7Var, Object obj, Object obj2, Object obj3, bvb bvbVar, byte b) {
        this.a = b;
        this.b = fq7Var;
        this.d = obj;
        this.e = obj2;
        this.f = obj3;
        this.c = bvbVar;
    }

    public /* synthetic */ ib7(bvb bvbVar, xjf xjfVar, TLObject tLObject, rd7 rd7Var, xjf xjfVar2, byte b) {
        this.a = b;
        this.c = bvbVar;
        this.d = xjfVar;
        this.e = tLObject;
        this.b = rd7Var;
        this.f = xjfVar2;
    }

    public /* synthetic */ ib7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public /* synthetic */ ib7(CameraController cameraController, CameraSession cameraSession, Runnable runnable, SurfaceTexture surfaceTexture, Runnable runnable2) {
        this.a = (byte) 12;
        this.b = cameraController;
        this.c = cameraSession;
        this.f = runnable;
        this.d = surfaceTexture;
        this.e = runnable2;
    }

    public /* synthetic */ ib7(TLObject tLObject, rd7 rd7Var, mv0 mv0Var, eo0 eo0Var, bvb bvbVar) {
        this.a = (byte) 4;
        this.d = tLObject;
        this.b = rd7Var;
        this.e = mv0Var;
        this.f = eo0Var;
        this.c = bvbVar;
    }

    public /* synthetic */ ib7(e eVar, String str, bvb bvbVar, TLObject tLObject, TLMethod tLMethod, byte b) {
        this.a = b;
        this.b = eVar;
        this.d = str;
        this.c = bvbVar;
        this.e = tLObject;
        this.f = tLMethod;
    }
}
