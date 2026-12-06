// default package

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.PorterDuff;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.util.Base64;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import j$.util.Collection;
import j$.util.DesugarCollections;
import j$.util.Objects;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class h95 {
    public final int a;
    public final c b;
    public final HashSet c = new HashSet();
    public final ArrayList d = new ArrayList();
    public int e;
    public final ConnectionsManager f;
    public d95 g;
    public boolean h;

    public h95(c cVar) {
        this.e = -1;
        int i = cVar.a;
        this.a = i;
        this.b = cVar;
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
        this.f = connectionsManager;
        if (this.e >= 0) {
            return;
        }
        this.e = connectionsManager.sendRequestTyped(new TL_wallet.tonConnectGetSessions(), new sc((byte) 0), new ox4((Object) this, (byte) 8));
    }

    public static String C(String str) {
        if (TextUtils.isEmpty(str)) {
            return fg6.M0(2131742486, null);
        }
        if (str.length() <= 10) {
            return str;
        }
        return str.substring(0, 4) + "…" + str.substring(str.length() - 4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00fc  */
    /* JADX WARN: Type inference failed for: r2v27, types: [j85, ut7] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static dq7 D(Context context, final int i, final c95 c95Var, final TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest, final nvb nvbVar, final v85 v85Var, final Runnable runnable) {
        TLRPC.WebDocument webDocument;
        boolean z;
        TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr;
        String K0;
        String M0;
        jzc jzcVar;
        boolean isAttachedToWindow;
        int i2;
        TextView textView;
        c cVar;
        final c D = c.D(i);
        boolean z2 = tL_urlAuthResultRequest != null;
        final TL_wallet.tonConnectSession tonconnectsession = z2 ? null : c95Var.e;
        TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr2 = {null};
        LinearLayout j = to9.j(context, 1);
        FrameLayout frameLayout = new FrameLayout(context);
        final ImageView k = xg4.k(context, R.drawable.ic_ab_close);
        k.setScaleType(ImageView.ScaleType.CENTER);
        int i3 = svb.i6;
        kg0 f0 = svb.f0(svb.w0(i3, nvbVar), 1, -1);
        mwb M = qwb.M(i3);
        k.setBackground(f0);
        qwb.j(k, f0, null, M, nvbVar);
        int i4 = svb.G6;
        qwb.s(k, i4, nvbVar, PorterDuff.Mode.SRC_IN);
        b7f.a(k);
        frameLayout.addView(k, n0f.d(48, 48.0f, 51, 4.0f, 0.0f, 0.0f, 0.0f));
        gf0 gf0Var = new gf0(context);
        gf0Var.setRoundRadius(ul.M(38.0f));
        if (z2) {
            uc0 uc0Var = new uc0((nvb) null);
            uc0Var.q(tL_urlAuthResultRequest.bot);
            gf0Var.g(tL_urlAuthResultRequest.bot, uc0Var);
        } else {
            TL_wallet.tonConnectManifest tonconnectmanifest = tonconnectsession.manifest;
            if (tonconnectmanifest != null && (webDocument = tonconnectmanifest.icon) != null) {
                z = z2;
                inputtonconnectoauthsessionArr = inputtonconnectoauthsessionArr2;
                gf0Var.q(sr5.p(x5d.c(webDocument)), "76_76", null, tonconnectsession.manifest);
                frameLayout.addView(gf0Var, n0f.d(76, 76.0f, 49, 0.0f, 32.0f, 0.0f, 0.0f));
                j.addView(frameLayout, n0f.o(-1, -2));
                TextView textView2 = new TextView(context);
                textView2.setTypeface(ul.o());
                textView2.setTextSize(1, 20.0f);
                textView2.setGravity(17);
                if (z) {
                    TL_wallet.tonConnectManifest tonconnectmanifest2 = tonconnectsession.manifest;
                    if (tonconnectmanifest2 != null) {
                        textView2.setText(fg6.V(null, null, 2131742753, tonconnectmanifest2.name));
                    } else {
                        textView2.setText(fg6.M0(2131742752, null));
                    }
                } else {
                    textView2.setText(fg6.V(null, null, 2131742753, ijc.r(tL_urlAuthResultRequest.bot)));
                }
                qwb.X(textView2, i4, nvbVar);
                j.addView(textView2, n0f.t(-2, -2, 49, 36, 16, 36, 0));
                K0 = !z ? tL_urlAuthResultRequest.domain : ul.K0(c95Var.b, false);
                if (!TextUtils.isEmpty(K0)) {
                    j.addView(g(context, K0, nvbVar), n0f.t(-2, -2, 49, 36, 6, 36, 0));
                }
                TextView textView3 = new TextView(context);
                textView3.setTextSize(1, 14.0f);
                textView3.setGravity(17);
                if (!z) {
                    D.g.getClass();
                    if (!w(c95Var)) {
                        M0 = fg6.M0(2131742756, null);
                        textView3.setText(M0);
                        qwb.X(textView3, i4, nvbVar);
                        j.addView(textView3, n0f.t(-2, -2, 49, 36, 16, 36, 28));
                        FrameLayout frameLayout2 = new FrameLayout(context);
                        j.addView(frameLayout2, n0f.k(0.0f, -12.0f, 0.0f, -12.0f, -1, -2));
                        jzcVar = new jzc(context, R.drawable.wallet_card_qr, 46);
                        jzcVar.l(D);
                        isAttachedToWindow = jzcVar.isAttachedToWindow();
                        i2 = yt7.e4;
                        if (isAttachedToWindow || (cVar = jzcVar.a0) == null) {
                            textView = textView3;
                        } else {
                            textView = textView3;
                            int i5 = jzcVar.W;
                            if (i5 != i || cVar != D) {
                                yt7.f(i5).n(jzcVar, i2);
                            }
                        }
                        jzcVar.W = i;
                        jzcVar.a0 = D;
                        if (jzcVar.isAttachedToWindow() && jzcVar.a0 != null) {
                            yt7.f(i).b(jzcVar, i2);
                        }
                        frameLayout2.addView(jzcVar);
                        TextView textView4 = new TextView(context);
                        textView4.setTextSize(1, 14.0f);
                        to9.q(textView4, 17, null, 2131742755);
                        qwb.X(textView4, svb.z6, nvbVar);
                        j.addView(textView4, n0f.t(-2, -2, 49, 36, 16, 36, 28));
                        LinearLayout linearLayout = new LinearLayout(context);
                        linearLayout.setOrientation(0);
                        linearLayout.setPadding(ul.M(16.0f), 0, ul.M(16.0f), 0);
                        j.addView(linearLayout, n0f.k(0.0f, 0.0f, 0.0f, 16.0f, -1, -2));
                        final g61 g61Var = new g61(nvbVar, context, true);
                        g61Var.setRoundRadius(24);
                        g61Var.e();
                        g61Var.setText(fg6.M0(2131742772, null));
                        linearLayout.addView(g61Var, n0f.m(1.0f, 0, 44, 0, 6, 0));
                        final g61 i6 = pvb.i(24, nvbVar, context, true);
                        i6.setText(fg6.M0(2131742757, null));
                        linearLayout.addView(i6, n0f.m(1.0f, 0, 44, 6, 0, 0));
                        final dq7 dq7Var = new dq7(context, j, nvbVar);
                        dq7Var.x0 = new a95(i6);
                        final boolean z3 = z;
                        final cv6 cv6Var = new cv6(z3, i6, D, tonconnectsession, c95Var, textView2, gf0Var, textView);
                        final ?? r2 = new ut7() { // from class: j85
                            @Override // ut7
                            public final void didReceivedNotification(int i7, int i8, Object[] objArr) {
                                if (!z3 && objArr.length > 1) {
                                    Object obj = objArr[1];
                                    if (obj instanceof TL_wallet.tonConnectSession) {
                                        TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj;
                                        if (tonconnectsession2.id == tonconnectsession.id) {
                                            c95Var.e = tonconnectsession2;
                                        }
                                    }
                                }
                                cv6Var.run();
                            }
                        };
                        yt7.f(i).a(r2, i2);
                        cv6Var.run();
                        final boolean[] zArr = {false};
                        final TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr3 = inputtonconnectoauthsessionArr;
                        dq7Var.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: k85
                            @Override // android.content.DialogInterface.OnDismissListener
                            public final void onDismiss(DialogInterface dialogInterface) {
                                TL_wallet.inputTonConnectOauthSession inputtonconnectoauthsession;
                                yt7.f(i).n(r2, yt7.e4);
                                boolean[] zArr2 = zArr;
                                if (zArr2[0]) {
                                    return;
                                }
                                zArr2[0] = true;
                                if (!z3 || (inputtonconnectoauthsession = inputtonconnectoauthsessionArr3[0]) == null) {
                                    runnable.run();
                                } else {
                                    v85Var.a(inputtonconnectoauthsession);
                                }
                            }
                        });
                        dq7Var.show();
                        k.setOnClickListener(new l85(dq7Var, (byte) 0));
                        g61Var.setOnClickListener(new og3(i6, dq7Var, (byte) 22));
                        final TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr4 = inputtonconnectoauthsessionArr;
                        i6.setOnClickListener(new View.OnClickListener() { // from class: m85
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                c cVar2 = D;
                                h95 h95Var = cVar2.g;
                                g61 g61Var2 = g61.this;
                                if (g61Var2.R) {
                                    return;
                                }
                                g61Var2.setLoading(true);
                                g61 g61Var3 = g61Var;
                                byte b = 0;
                                g61Var3.setEnabled(false);
                                ImageView imageView = k;
                                imageView.setEnabled(false);
                                v85 v85Var2 = new v85(g61Var2, g61Var3, imageView, dq7Var, nvbVar, cv6Var, (byte) 0);
                                if (!z3) {
                                    h95Var.getClass();
                                    ul.e3(new ei4((Object) h95Var, (Object) c95Var, (Object) v85Var2, (byte) 18));
                                    return;
                                }
                                String y = cVar2.y();
                                byte[] E = cVar2.E();
                                byte[] bArr = E == null ? null : (byte[]) E.clone();
                                lg2 lg2Var = new lg2((Object) inputtonconnectoauthsessionArr4, (Object) v85Var2, (byte) 22);
                                h95Var.getClass();
                                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest2 = tL_urlAuthResultRequest;
                                if (!tL_urlAuthResultRequest2.request_wallet || tL_urlAuthResultRequest2.bot == null || TextUtils.isEmpty(tL_urlAuthResultRequest2.domain) || !TLObject.hasFlag(tL_urlAuthResultRequest2.flags, 512) || !TLObject.hasFlag(tL_urlAuthResultRequest2.flags, 1024) || TextUtils.isEmpty(tL_urlAuthResultRequest2.tc_client_id) || y == null || bArr == null) {
                                    lg2Var.a(null, "Missing wallet login request data");
                                    return;
                                }
                                try {
                                    JSONArray put = new JSONArray().put(new JSONObject().put("name", "ton_addr")).put(new JSONObject().put("name", "ton_proof").put("payload", "tc-login:" + tL_urlAuthResultRequest2.bot.id + ":" + tL_urlAuthResultRequest2.tc_client_id + ":" + tL_urlAuthResultRequest2.tc_session_id));
                                    TL_wallet.tonConnectCreateSession tonconnectcreatesession = new TL_wallet.tonConnectCreateSession();
                                    tonconnectcreatesession.dapp_client_id = tL_urlAuthResultRequest2.tc_client_id;
                                    tonconnectcreatesession.manifest_url = f10.k(new StringBuilder("https://"), tL_urlAuthResultRequest2.domain, "/tonconnect-manifest.json");
                                    h95Var.f.sendRequestTyped(tonconnectcreatesession, new sc(b), new h85(h95Var, (Object) lg2Var, (TLObject) tL_urlAuthResultRequest2, y, bArr, (Object) put, (byte) 2));
                                } catch (JSONException e) {
                                    lg2Var.a(null, h95.h("prepare OAuth request", e));
                                }
                            }
                        });
                        return dq7Var;
                    }
                }
                M0 = fg6.M0(2131742754, null);
                textView3.setText(M0);
                qwb.X(textView3, i4, nvbVar);
                j.addView(textView3, n0f.t(-2, -2, 49, 36, 16, 36, 28));
                FrameLayout frameLayout22 = new FrameLayout(context);
                j.addView(frameLayout22, n0f.k(0.0f, -12.0f, 0.0f, -12.0f, -1, -2));
                jzcVar = new jzc(context, R.drawable.wallet_card_qr, 46);
                jzcVar.l(D);
                isAttachedToWindow = jzcVar.isAttachedToWindow();
                i2 = yt7.e4;
                if (isAttachedToWindow) {
                }
                textView = textView3;
                jzcVar.W = i;
                jzcVar.a0 = D;
                if (jzcVar.isAttachedToWindow()) {
                    yt7.f(i).b(jzcVar, i2);
                }
                frameLayout22.addView(jzcVar);
                TextView textView42 = new TextView(context);
                textView42.setTextSize(1, 14.0f);
                to9.q(textView42, 17, null, 2131742755);
                qwb.X(textView42, svb.z6, nvbVar);
                j.addView(textView42, n0f.t(-2, -2, 49, 36, 16, 36, 28));
                LinearLayout linearLayout2 = new LinearLayout(context);
                linearLayout2.setOrientation(0);
                linearLayout2.setPadding(ul.M(16.0f), 0, ul.M(16.0f), 0);
                j.addView(linearLayout2, n0f.k(0.0f, 0.0f, 0.0f, 16.0f, -1, -2));
                final g61 g61Var2 = new g61(nvbVar, context, true);
                g61Var2.setRoundRadius(24);
                g61Var2.e();
                g61Var2.setText(fg6.M0(2131742772, null));
                linearLayout2.addView(g61Var2, n0f.m(1.0f, 0, 44, 0, 6, 0));
                final g61 i62 = pvb.i(24, nvbVar, context, true);
                i62.setText(fg6.M0(2131742757, null));
                linearLayout2.addView(i62, n0f.m(1.0f, 0, 44, 6, 0, 0));
                final dq7 dq7Var2 = new dq7(context, j, nvbVar);
                dq7Var2.x0 = new a95(i62);
                final boolean z32 = z;
                final cv6 cv6Var2 = new cv6(z32, i62, D, tonconnectsession, c95Var, textView2, gf0Var, textView);
                final j85 r22 = new ut7() { // from class: j85
                    @Override // ut7
                    public final void didReceivedNotification(int i7, int i8, Object[] objArr) {
                        if (!z32 && objArr.length > 1) {
                            Object obj = objArr[1];
                            if (obj instanceof TL_wallet.tonConnectSession) {
                                TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj;
                                if (tonconnectsession2.id == tonconnectsession.id) {
                                    c95Var.e = tonconnectsession2;
                                }
                            }
                        }
                        cv6Var2.run();
                    }
                };
                yt7.f(i).a(r22, i2);
                cv6Var2.run();
                final boolean[] zArr2 = {false};
                final TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr32 = inputtonconnectoauthsessionArr;
                dq7Var2.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: k85
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        TL_wallet.inputTonConnectOauthSession inputtonconnectoauthsession;
                        yt7.f(i).n(r22, yt7.e4);
                        boolean[] zArr22 = zArr2;
                        if (zArr22[0]) {
                            return;
                        }
                        zArr22[0] = true;
                        if (!z32 || (inputtonconnectoauthsession = inputtonconnectoauthsessionArr32[0]) == null) {
                            runnable.run();
                        } else {
                            v85Var.a(inputtonconnectoauthsession);
                        }
                    }
                });
                dq7Var2.show();
                k.setOnClickListener(new l85(dq7Var2, (byte) 0));
                g61Var2.setOnClickListener(new og3(i62, dq7Var2, (byte) 22));
                final TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr42 = inputtonconnectoauthsessionArr;
                i62.setOnClickListener(new View.OnClickListener() { // from class: m85
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        c cVar2 = D;
                        h95 h95Var = cVar2.g;
                        g61 g61Var22 = g61.this;
                        if (g61Var22.R) {
                            return;
                        }
                        g61Var22.setLoading(true);
                        g61 g61Var3 = g61Var2;
                        byte b = 0;
                        g61Var3.setEnabled(false);
                        ImageView imageView = k;
                        imageView.setEnabled(false);
                        v85 v85Var2 = new v85(g61Var22, g61Var3, imageView, dq7Var2, nvbVar, cv6Var2, (byte) 0);
                        if (!z32) {
                            h95Var.getClass();
                            ul.e3(new ei4((Object) h95Var, (Object) c95Var, (Object) v85Var2, (byte) 18));
                            return;
                        }
                        String y = cVar2.y();
                        byte[] E = cVar2.E();
                        byte[] bArr = E == null ? null : (byte[]) E.clone();
                        lg2 lg2Var = new lg2((Object) inputtonconnectoauthsessionArr42, (Object) v85Var2, (byte) 22);
                        h95Var.getClass();
                        TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest2 = tL_urlAuthResultRequest;
                        if (!tL_urlAuthResultRequest2.request_wallet || tL_urlAuthResultRequest2.bot == null || TextUtils.isEmpty(tL_urlAuthResultRequest2.domain) || !TLObject.hasFlag(tL_urlAuthResultRequest2.flags, 512) || !TLObject.hasFlag(tL_urlAuthResultRequest2.flags, 1024) || TextUtils.isEmpty(tL_urlAuthResultRequest2.tc_client_id) || y == null || bArr == null) {
                            lg2Var.a(null, "Missing wallet login request data");
                            return;
                        }
                        try {
                            JSONArray put = new JSONArray().put(new JSONObject().put("name", "ton_addr")).put(new JSONObject().put("name", "ton_proof").put("payload", "tc-login:" + tL_urlAuthResultRequest2.bot.id + ":" + tL_urlAuthResultRequest2.tc_client_id + ":" + tL_urlAuthResultRequest2.tc_session_id));
                            TL_wallet.tonConnectCreateSession tonconnectcreatesession = new TL_wallet.tonConnectCreateSession();
                            tonconnectcreatesession.dapp_client_id = tL_urlAuthResultRequest2.tc_client_id;
                            tonconnectcreatesession.manifest_url = f10.k(new StringBuilder("https://"), tL_urlAuthResultRequest2.domain, "/tonconnect-manifest.json");
                            h95Var.f.sendRequestTyped(tonconnectcreatesession, new sc(b), new h85(h95Var, (Object) lg2Var, (TLObject) tL_urlAuthResultRequest2, y, bArr, (Object) put, (byte) 2));
                        } catch (JSONException e) {
                            lg2Var.a(null, h95.h("prepare OAuth request", e));
                        }
                    }
                });
                return dq7Var2;
            }
        }
        z = z2;
        inputtonconnectoauthsessionArr = inputtonconnectoauthsessionArr2;
        frameLayout.addView(gf0Var, n0f.d(76, 76.0f, 49, 0.0f, 32.0f, 0.0f, 0.0f));
        j.addView(frameLayout, n0f.o(-1, -2));
        TextView textView22 = new TextView(context);
        textView22.setTypeface(ul.o());
        textView22.setTextSize(1, 20.0f);
        textView22.setGravity(17);
        if (z) {
        }
        qwb.X(textView22, i4, nvbVar);
        j.addView(textView22, n0f.t(-2, -2, 49, 36, 16, 36, 0));
        if (!z) {
        }
        if (!TextUtils.isEmpty(K0)) {
        }
        TextView textView32 = new TextView(context);
        textView32.setTextSize(1, 14.0f);
        textView32.setGravity(17);
        if (!z) {
        }
        M0 = fg6.M0(2131742754, null);
        textView32.setText(M0);
        qwb.X(textView32, i4, nvbVar);
        j.addView(textView32, n0f.t(-2, -2, 49, 36, 16, 36, 28));
        FrameLayout frameLayout222 = new FrameLayout(context);
        j.addView(frameLayout222, n0f.k(0.0f, -12.0f, 0.0f, -12.0f, -1, -2));
        jzcVar = new jzc(context, R.drawable.wallet_card_qr, 46);
        jzcVar.l(D);
        isAttachedToWindow = jzcVar.isAttachedToWindow();
        i2 = yt7.e4;
        if (isAttachedToWindow) {
        }
        textView = textView32;
        jzcVar.W = i;
        jzcVar.a0 = D;
        if (jzcVar.isAttachedToWindow()) {
        }
        frameLayout222.addView(jzcVar);
        TextView textView422 = new TextView(context);
        textView422.setTextSize(1, 14.0f);
        to9.q(textView422, 17, null, 2131742755);
        qwb.X(textView422, svb.z6, nvbVar);
        j.addView(textView422, n0f.t(-2, -2, 49, 36, 16, 36, 28));
        LinearLayout linearLayout22 = new LinearLayout(context);
        linearLayout22.setOrientation(0);
        linearLayout22.setPadding(ul.M(16.0f), 0, ul.M(16.0f), 0);
        j.addView(linearLayout22, n0f.k(0.0f, 0.0f, 0.0f, 16.0f, -1, -2));
        final g61 g61Var22 = new g61(nvbVar, context, true);
        g61Var22.setRoundRadius(24);
        g61Var22.e();
        g61Var22.setText(fg6.M0(2131742772, null));
        linearLayout22.addView(g61Var22, n0f.m(1.0f, 0, 44, 0, 6, 0));
        final g61 i622 = pvb.i(24, nvbVar, context, true);
        i622.setText(fg6.M0(2131742757, null));
        linearLayout22.addView(i622, n0f.m(1.0f, 0, 44, 6, 0, 0));
        final dq7 dq7Var22 = new dq7(context, j, nvbVar);
        dq7Var22.x0 = new a95(i622);
        final boolean z322 = z;
        final cv6 cv6Var22 = new cv6(z322, i622, D, tonconnectsession, c95Var, textView22, gf0Var, textView);
        final j85 r222 = new ut7() { // from class: j85
            @Override // ut7
            public final void didReceivedNotification(int i7, int i8, Object[] objArr) {
                if (!z322 && objArr.length > 1) {
                    Object obj = objArr[1];
                    if (obj instanceof TL_wallet.tonConnectSession) {
                        TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj;
                        if (tonconnectsession2.id == tonconnectsession.id) {
                            c95Var.e = tonconnectsession2;
                        }
                    }
                }
                cv6Var22.run();
            }
        };
        yt7.f(i).a(r222, i2);
        cv6Var22.run();
        final boolean[] zArr22 = {false};
        final TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr322 = inputtonconnectoauthsessionArr;
        dq7Var22.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: k85
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                TL_wallet.inputTonConnectOauthSession inputtonconnectoauthsession;
                yt7.f(i).n(r222, yt7.e4);
                boolean[] zArr222 = zArr22;
                if (zArr222[0]) {
                    return;
                }
                zArr222[0] = true;
                if (!z322 || (inputtonconnectoauthsession = inputtonconnectoauthsessionArr322[0]) == null) {
                    runnable.run();
                } else {
                    v85Var.a(inputtonconnectoauthsession);
                }
            }
        });
        dq7Var22.show();
        k.setOnClickListener(new l85(dq7Var22, (byte) 0));
        g61Var22.setOnClickListener(new og3(i622, dq7Var22, (byte) 22));
        final TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr422 = inputtonconnectoauthsessionArr;
        i622.setOnClickListener(new View.OnClickListener() { // from class: m85
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                c cVar2 = D;
                h95 h95Var = cVar2.g;
                g61 g61Var222 = g61.this;
                if (g61Var222.R) {
                    return;
                }
                g61Var222.setLoading(true);
                g61 g61Var3 = g61Var22;
                byte b = 0;
                g61Var3.setEnabled(false);
                ImageView imageView = k;
                imageView.setEnabled(false);
                v85 v85Var2 = new v85(g61Var222, g61Var3, imageView, dq7Var22, nvbVar, cv6Var22, (byte) 0);
                if (!z322) {
                    h95Var.getClass();
                    ul.e3(new ei4((Object) h95Var, (Object) c95Var, (Object) v85Var2, (byte) 18));
                    return;
                }
                String y = cVar2.y();
                byte[] E = cVar2.E();
                byte[] bArr = E == null ? null : (byte[]) E.clone();
                lg2 lg2Var = new lg2((Object) inputtonconnectoauthsessionArr422, (Object) v85Var2, (byte) 22);
                h95Var.getClass();
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest2 = tL_urlAuthResultRequest;
                if (!tL_urlAuthResultRequest2.request_wallet || tL_urlAuthResultRequest2.bot == null || TextUtils.isEmpty(tL_urlAuthResultRequest2.domain) || !TLObject.hasFlag(tL_urlAuthResultRequest2.flags, 512) || !TLObject.hasFlag(tL_urlAuthResultRequest2.flags, 1024) || TextUtils.isEmpty(tL_urlAuthResultRequest2.tc_client_id) || y == null || bArr == null) {
                    lg2Var.a(null, "Missing wallet login request data");
                    return;
                }
                try {
                    JSONArray put = new JSONArray().put(new JSONObject().put("name", "ton_addr")).put(new JSONObject().put("name", "ton_proof").put("payload", "tc-login:" + tL_urlAuthResultRequest2.bot.id + ":" + tL_urlAuthResultRequest2.tc_client_id + ":" + tL_urlAuthResultRequest2.tc_session_id));
                    TL_wallet.tonConnectCreateSession tonconnectcreatesession = new TL_wallet.tonConnectCreateSession();
                    tonconnectcreatesession.dapp_client_id = tL_urlAuthResultRequest2.tc_client_id;
                    tonconnectcreatesession.manifest_url = f10.k(new StringBuilder("https://"), tL_urlAuthResultRequest2.domain, "/tonconnect-manifest.json");
                    h95Var.f.sendRequestTyped(tonconnectcreatesession, new sc(b), new h85(h95Var, (Object) lg2Var, (TLObject) tL_urlAuthResultRequest2, y, bArr, (Object) put, (byte) 2));
                } catch (JSONException e) {
                    lg2Var.a(null, h95.h("prepare OAuth request", e));
                }
            }
        });
        return dq7Var22;
    }

    public static LinearLayout F(Context context, String str, nvb nvbVar) {
        LinearLayout j = to9.j(context, 1);
        int M = ul.M(16.0f);
        int i = svb.d6;
        ShapeDrawable b0 = svb.b0(M, svb.w0(i, nvbVar));
        mwb M2 = qwb.M(i);
        j.setBackground(b0);
        qwb.j(j, b0, M2, null, nvbVar);
        vj5 vj5Var = new vj5(context, nvbVar);
        vj5Var.setText(str);
        j.addView(vj5Var, n0f.o(-1, -2));
        return j;
    }

    public static void G(String str, JSONObject jSONObject) {
        H(str, jSONObject);
        switch (x(TeXSymbolParser.TYPE_ATTR, jSONObject)) {
            case "binary":
                String x = x("bytes", jSONObject);
                if (!x.matches("[A-Za-z0-9+/]*={0,2}") || !Base64.encodeToString(Base64.decode(x, 2), 2).replace("=", "").equals(x.replace("=", ""))) {
                    eg6.i("Invalid base64 data");
                    break;
                }
                break;
            case "cell":
                x("schema", jSONObject);
                if (!WalletEngine2.isValidCellBoc(x("cell", jSONObject))) {
                    eg6.i("Invalid data cell");
                    break;
                }
                break;
            case "text":
                x("text", jSONObject);
                break;
            default:
                eg6.i("Unknown signing data type");
                break;
        }
    }

    public static void H(String str, JSONObject jSONObject) {
        if (jSONObject.has("network") && !"-239".equals(x("network", jSONObject))) {
            eg6.i("Wrong network");
        } else {
            if (!jSONObject.has("from") || WalletEngine2.sameTonConnectAddress(x("from", jSONObject), str)) {
                return;
            }
            eg6.i("Wrong signer");
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0036, code lost:
    
        if (r0.longValue() <= 4294967295L) goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void I(JSONObject jSONObject, String str, int i) {
        H(str, jSONObject);
        if (jSONObject.has("valid_until")) {
            Object obj = jSONObject.get("valid_until");
            if (obj instanceof Number) {
                Number number = (Number) obj;
                if (number.doubleValue() == number.longValue()) {
                    if (number.longValue() > i) {
                    }
                }
            }
            eg6.i("Invalid or expired transaction");
            return;
        }
        if (jSONObject.has("items")) {
            eg6.i("Structured transactions are not supported");
            return;
        }
        long optLong = jSONObject.optLong("valid_until", 0L);
        JSONArray jSONArray = jSONObject.getJSONArray("messages");
        if (jSONArray.length() == 0 || jSONArray.length() > 255 || optLong < 0) {
            throw new JSONException("Invalid transaction");
        }
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        long j = 0;
        while (i2 < jSONArray.length()) {
            f95 f95Var = new f95(jSONArray.getJSONObject(i2));
            long j2 = f95Var.e;
            long j3 = j + j2;
            if (!((j2 ^ j) < 0) && !((j ^ j3) >= 0)) {
                throw new ArithmeticException();
            }
            arrayList.add(f95Var);
            i2++;
            j = j3;
        }
        DesugarCollections.unmodifiableList(arrayList);
    }

    public static SpannableStringBuilder a(long j) {
        String s = c.s(j, true);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(s);
        int indexOf = s.indexOf(46);
        if (indexOf >= 0) {
            spannableStringBuilder.setSpan(new RelativeSizeSpan(0.6875f), indexOf, spannableStringBuilder.length(), 33);
        }
        if (spannableStringBuilder.length() == 0 || spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) != 'x') {
            spannableStringBuilder.append((CharSequence) " x");
        }
        ro2 ro2Var = new ro2(R.drawable.wallet_gram_small, 2);
        ro2Var.d = false;
        ro2Var.c(ul.M(16.0f));
        spannableStringBuilder.setSpan(ro2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    public static LinearLayout b(Context context, CharSequence charSequence, CharSequence charSequence2, SpannableStringBuilder spannableStringBuilder, String str, nvb nvbVar) {
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setPadding(ul.M(12.0f), ul.M(5.0f), ul.M(12.0f), ul.M(5.0f));
        ImageView imageView = new ImageView(context);
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TL_BR, new int[]{-14899731, -15431455});
        gradientDrawable.setShape(1);
        imageView.setBackground(gradientDrawable);
        imageView.setImageResource(R.drawable.mini_gram_24);
        imageView.setPadding(ul.M(7.0f), ul.M(7.0f), ul.M(7.0f), ul.M(7.0f));
        linearLayout.addView(imageView, n0f.q(46, 46, 0.0f, 16, 0, 0, 12, 0));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(48);
        TextView textView = new TextView(context);
        er8.v(textView, 1, 16.0f);
        int i = svb.G6;
        qwb.X(textView, i, nvbVar);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        textView.setText(charSequence);
        LinearLayout.LayoutParams o = n0f.o(-1, -2);
        o.weight = 0.0f;
        linearLayout2.addView(textView, o);
        if (!TextUtils.isEmpty(charSequence2)) {
            TextView textView2 = new TextView(context);
            textView2.setTextSize(1, 14.0f);
            qwb.X(textView2, svb.z6, nvbVar);
            textView2.setSingleLine(true);
            textView2.setEllipsize(TextUtils.TruncateAt.END);
            textView2.setText(charSequence2);
            linearLayout2.addView(textView2, n0f.k(0.0f, 3.0f, 0.0f, 0.0f, -1, -2));
        }
        if (!TextUtils.isEmpty(str)) {
            TextView textView3 = new TextView(context);
            j87 j87Var = new j87(0, false, false, null);
            j87Var.x = false;
            j87Var.w = Integer.valueOf(svb.w0(svb.Yl, nvbVar));
            textView3.setBackground(j87Var);
            textView3.setPadding(ul.M(19.0f), ul.M(9.0f), ul.M(15.0f), ul.M(8.0f));
            textView3.setTextSize(1, 15.0f);
            qwb.X(textView3, i, nvbVar);
            textView3.setMaxLines(2);
            textView3.setText(str);
            linearLayout2.addView(textView3, n0f.k(0.0f, 6.0f, 0.0f, 0.0f, -2, -2));
        }
        linearLayout.addView(linearLayout2, n0f.p(0, -2, 1.0f, 16));
        if (!TextUtils.isEmpty(spannableStringBuilder)) {
            TextView textView4 = new TextView(context);
            textView4.setTypeface(ul.o());
            textView4.setTextSize(1, 14.0f);
            textView4.setGravity(21);
            textView4.setText(spannableStringBuilder);
            if (spannableStringBuilder.toString().startsWith("+")) {
                i = svb.jk;
            }
            qwb.X(textView4, i, nvbVar);
            linearLayout.addView(textView4, n0f.q(-2, -2, 0.0f, 16, 8, 0, 0, 0));
        }
        return linearLayout;
    }

    public static JSONObject f(b75 b75Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, byte[] bArr2, int i) {
        if (tonconnectsession.client_id == null) {
            eg6.i("Missing registered session key");
            return null;
        }
        JSONObject jSONObject = new JSONObject(WalletEngine2.tonConnectCrypto(b75Var, tonconnectsession, str, bArr, new JSONObject().put("decrypt", Base64.encodeToString(bArr2, 2))).getString("plaintext"));
        Object obj = jSONObject.get("id");
        if (!(obj instanceof String) || !((String) obj).matches("[\\x20-\\x7e]{1,100}")) {
            eg6.i("Request ID must contain 1–100 printable ASCII characters");
            return null;
        }
        try {
            String string = jSONObject.getString("method");
            JSONArray jSONArray = jSONObject.getJSONArray("params");
            if ("disconnect".equals(string)) {
                if (jSONArray.length() != 0) {
                    throw new IllegalArgumentException("Disconnect takes no parameters");
                }
            } else if ("sendTransaction".equals(string) || "signMessage".equals(string)) {
                if (jSONArray.length() != 1 || !(jSONArray.get(0) instanceof String)) {
                    throw new IllegalArgumentException("Expected one JSON transaction parameter");
                }
                JSONObject jSONObject2 = new JSONObject(jSONArray.getString(0));
                I(jSONObject2, str, i);
                jSONObject.put("transaction", jSONObject2);
            } else if (!"signData".equals(string)) {
                jSONObject.put("errorCode", 400).put("errorMessage", "Method is not supported");
            } else {
                if (jSONArray.length() != 1 || !(jSONArray.get(0) instanceof String)) {
                    throw new IllegalArgumentException("Expected one JSON data parameter");
                }
                JSONObject jSONObject3 = new JSONObject(jSONArray.getString(0));
                G(str, jSONObject3);
                jSONObject.put("data", jSONObject3);
            }
        } catch (Exception e) {
            jSONObject.put("errorCode", 1).put("errorMessage", e.getMessage());
        }
        if (tonconnectsession.closed || tonconnectsession.closing || tonconnectsession.pending || tonconnectsession.manifest == null) {
            jSONObject.put("errorCode", 100).put("errorMessage", "Unknown app");
        }
        return jSONObject;
    }

    public static TextView g(Context context, String str, nvb nvbVar) {
        TextView textView = new TextView(context);
        er8.v(textView, 1, 14.0f);
        qwb.X(textView, svb.Di, nvbVar);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) str);
        textView.setText(spannableStringBuilder);
        return textView;
    }

    public static String h(String str, Exception exc) {
        if4.e("[gram-wallet] TON Connect ".concat(str), exc);
        String message = exc.getMessage();
        return (message == null || message.isEmpty()) ? exc.getClass().getSimpleName() : message;
    }

    public static SpannableStringBuilder j(long j) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        SpannableString spannableString = new SpannableString("GRAM");
        spannableString.setSpan(new ro2(R.drawable.wallet_gram_large, 0), 0, spannableString.length(), 33);
        spannableStringBuilder.append((CharSequence) spannableString).append((CharSequence) " ");
        spannableStringBuilder.append((CharSequence) c.s(-j, true)).append((CharSequence) " ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) fg6.M0(2131749280, null));
        spannableStringBuilder.setSpan(new ForegroundColorSpan(-9577217), length, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    public static String k(long j, long j2) {
        StringBuilder o = er8.o(j, "tonconnect_reply.", ".");
        o.append(j2);
        return o.toString();
    }

    public static void m(String str, String str2) {
        if (str2 != null) {
            if4.d("[gram-wallet] TON Connect " + str + ": " + str2);
        }
    }

    public static String n(String str) {
        URI create = URI.create(str);
        if ("https".equalsIgnoreCase(create.getScheme()) && create.getHost() != null) {
            return create.getHost().toLowerCase(Locale.ROOT);
        }
        eg6.i("Manifest URL must use HTTPS and include a host");
        return null;
    }

    public static void q(Context context, int i, long j, int i2, nvb nvbVar, ka6 ka6Var) {
        c D = c.D(i);
        h95 h95Var = D.g;
        n85 n85Var = new n85(context, i, D, nvbVar, ka6Var);
        if (h95Var.h || h95Var.g != null) {
            n85Var.a(null, "A TON Connect request is already open");
            return;
        }
        String string = qh7.s1(h95Var.a).a4.getString(k(j, i2), null);
        if (string == null) {
            h95Var.h = true;
            h95Var.b.D0(new nc7((Object) h95Var, j, (Object) n85Var, i2, (byte) 6));
            return;
        }
        h95Var.h = true;
        j75 j75Var = new j75(h95Var, n85Var, (byte) 3);
        try {
            h95Var.E(j, i2, new JSONObject(string), j75Var);
        } catch (Exception e) {
            j75Var.a(h("restore response", e));
        }
    }

    public static e95 r(b75 b75Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, String str2, String str3, String str4, TL_wallet.tonConnectChallenge tonconnectchallenge, int i) {
        JSONObject jSONObject = new JSONObject(str2);
        if (!str3.equals(jSONObject.getString("manifestUrl"))) {
            eg6.i("Manifest URL changed");
            return null;
        }
        String n = n(str3);
        TL_wallet.tonConnectManifest tonconnectmanifest = tonconnectsession.manifest;
        if (tonconnectmanifest != null && n.equals(n(tonconnectmanifest.url))) {
            return s(b75Var, tonconnectsession, str, bArr, jSONObject.getJSONArray("items"), n, str4, tonconnectchallenge, i);
        }
        eg6.i("Manifest domain does not match the connection request");
        return null;
    }

    public static e95 s(b75 b75Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, JSONArray jSONArray, String str2, String str3, TL_wallet.tonConnectChallenge tonconnectchallenge, int i) {
        JSONObject jSONObject;
        String str4;
        int i2;
        String str5;
        String str6;
        b75 b75Var2 = b75Var;
        JSONArray jSONArray2 = jSONArray;
        if (jSONArray2.length() == 0) {
            eg6.i("Empty connect request");
            return null;
        }
        String str7 = "account";
        JSONObject put = new JSONObject().put("account", tonconnectchallenge != null);
        HashSet hashSet = new HashSet();
        int i3 = 0;
        while (true) {
            String str8 = "ton_proof";
            TL_wallet.walletOwnershipProof walletownershipproof = null;
            String str9 = "ton_addr";
            if (i3 >= jSONArray2.length()) {
                if (!hashSet.contains("ton_addr")) {
                    eg6.i("Missing ton_addr item");
                    return null;
                }
                if (tonconnectchallenge != null) {
                    put.put("challenge", Base64.encodeToString(tonconnectchallenge.challenge, 2));
                }
                JSONObject jSONObject2 = WalletEngine2.tonConnectCrypto(b75Var2, tonconnectsession, str, bArr, put);
                if (tonconnectchallenge == null) {
                    return new e95(jSONObject2);
                }
                if (tonconnectchallenge.event_id < 0) {
                    eg6.i("Invalid connect event ID");
                    return null;
                }
                JSONArray jSONArray3 = new JSONArray();
                int i4 = 0;
                while (i4 < jSONArray2.length()) {
                    JSONObject jSONObject3 = jSONArray2.getJSONObject(i4);
                    String string = jSONObject3.getString("name");
                    if (str9.equals(string)) {
                        jSONArray3.put(jSONObject2.getJSONObject(str7));
                        jSONObject = jSONObject2;
                        str4 = str9;
                        i2 = i4;
                        str5 = str7;
                        str6 = str8;
                    } else if (str8.equals(string)) {
                        String string2 = jSONObject3.getString("payload");
                        str4 = str9;
                        i2 = i4;
                        JSONObject jSONObject4 = WalletEngine2.tonConnectCrypto(b75Var2, tonconnectsession, str, bArr, new JSONObject().put("proofDomain", str2).put("proofPayload", string2).put("timestamp", i));
                        str5 = str7;
                        TL_wallet.walletOwnershipProof walletownershipproof2 = new TL_wallet.walletOwnershipProof();
                        walletownershipproof2.timestamp = i;
                        str6 = str8;
                        jSONObject = jSONObject2;
                        walletownershipproof2.signature = Base64.decode(jSONObject4.getString("signature"), 2);
                        jSONArray3.put(new JSONObject().put("name", string).put("proof", new JSONObject().put("timestamp", i).put("domain", new JSONObject().put("lengthBytes", str2.getBytes(StandardCharsets.UTF_8).length).put("value", str2)).put("payload", string2).put("signature", jSONObject4.getString("signature"))));
                        walletownershipproof = walletownershipproof2;
                    } else {
                        jSONObject = jSONObject2;
                        str4 = str9;
                        i2 = i4;
                        str5 = str7;
                        str6 = str8;
                        jSONArray3.put(new JSONObject().put("name", string).put("error", new JSONObject().put("code", 400).put("message", "Method is not supported")));
                    }
                    i4 = i2 + 1;
                    b75Var2 = b75Var;
                    jSONArray2 = jSONArray;
                    str9 = str4;
                    str7 = str5;
                    str8 = str6;
                    jSONObject2 = jSONObject;
                }
                JSONObject jSONObject5 = jSONObject2;
                JSONObject put2 = new JSONObject().put("event", "connect").put("id", tonconnectchallenge.event_id).put("payload", new JSONObject().put("items", jSONArray3).put("device", new JSONObject().put("platform", "android").put("appName", "telegram").put("appVersion", j21.c).put("maxProtocolVersion", 2).put("features", new JSONArray().put(new JSONObject().put("name", "SendTransaction").put("maxMessages", yt7.d4)).put(new JSONObject().put("name", "SignMessage").put("maxMessages", yt7.d4)).put(new JSONObject().put("name", "SignData").put("types", new JSONArray().put("text").put("binary").put("cell"))))));
                if (str3 != null) {
                    put2.put("response", new JSONObject().put("error", new JSONObject().put("code", 400).put("message", "Embedded request is not supported")));
                }
                JSONObject jSONObject6 = WalletEngine2.tonConnectCrypto(b75Var, tonconnectsession, str, bArr, new JSONObject().put("encrypt", put2));
                jSONObject6.put("challengeAnswer", jSONObject5.getString("challengeAnswer"));
                e95 e95Var = new e95(jSONObject6);
                e95Var.d = walletownershipproof;
                return e95Var;
            }
            JSONObject jSONObject7 = jSONArray2.getJSONObject(i3);
            int i5 = i3;
            if (!hashSet.add(jSONObject7.getString("name"))) {
                eg6.i("Duplicate connect item");
                return null;
            }
            if ("ton_addr".equals(jSONObject7.getString("name")) && jSONObject7.has("network") && !"-239".equals(jSONObject7.getString("network"))) {
                eg6.i("Requested network does not match the wallet network");
                return null;
            }
            if ("ton_proof".equals(jSONObject7.getString("name"))) {
                if (str2.replaceFirst("\\.$", "").equals("telegram.org")) {
                    eg6.i("The telegram.org proof domain is reserved for wallet import");
                    return null;
                }
                jSONObject7.getString("payload");
            }
            i3 = i5 + 1;
        }
    }

    public static e95 t(b75 b75Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, long j) {
        if (j < 0 || tonconnectsession.client_id == null) {
            eg6.i("Invalid disconnect session or event ID");
            return null;
        }
        return new e95(WalletEngine2.tonConnectCrypto(b75Var, tonconnectsession, str, bArr, new JSONObject().put("encrypt", new JSONObject().put("event", "disconnect").put("id", j).put("payload", new JSONObject()))));
    }

    public static TextView v(Context context, CharSequence charSequence, int i, nvb nvbVar) {
        TextView textView = new TextView(context);
        textView.setText(charSequence);
        textView.setTextSize(1, i);
        qwb.X(textView, svb.G6, nvbVar);
        textView.setGravity(17);
        return textView;
    }

    public static boolean w(c95 c95Var) {
        if (c95Var != null) {
            try {
                JSONArray jSONArray = new JSONObject(c95Var.a).getJSONArray("items");
                for (int i = 0; i < jSONArray.length(); i++) {
                    if ("ton_proof".equals(jSONArray.getJSONObject(i).optString("name"))) {
                        return true;
                    }
                }
            } catch (Exception e) {
                h("read proof request", e);
            }
        }
        return false;
    }

    public static String x(String str, JSONObject jSONObject) {
        Object obj = jSONObject.get(str);
        if (obj instanceof String) {
            return (String) obj;
        }
        eg6.i(str.concat(" must be a string"));
        return null;
    }

    public static String z(TLRPC.TL_error tL_error, String str) {
        String str2;
        if (tL_error == null) {
            str2 = str.concat(" returned an empty or unsuccessful response");
        } else {
            str2 = tL_error.text;
            if (str2 == null) {
                str2 = "RPC error " + tL_error.code;
            }
        }
        StringBuilder p = er8.p("[gram-wallet] TON Connect ", str, ": ");
        p.append(tL_error == null ? "" : to9.l(new StringBuilder("code="), tL_error.code, " "));
        p.append(str2);
        if4.d(p.toString());
        return str2;
    }

    public final boolean A(d95 d95Var) {
        if (d95Var.q) {
            return false;
        }
        String str = d95Var.h;
        c cVar = this.b;
        return Objects.equals(str, cVar.y()) && Arrays.equals(d95Var.g, cVar.E());
    }

    public final void B(d95 d95Var, b75 b75Var, mkc mkcVar) {
        WalletEngine2 walletEngine2 = this.b.b;
        if (walletEngine2 != null) {
            boolean A = A(d95Var);
            int i = d95Var.b;
            TL_wallet.tonConnectSession tonconnectsession = d95Var.a;
            if (A && !i(d95Var)) {
                String string = qh7.s1(this.a).a4.getString(k(tonconnectsession.id, i).concat(".transfer"), null);
                if (string == null) {
                    walletEngine2.prepareTonConnectTransfer(b75Var, d95Var.f, "ton-connect:" + tonconnectsession.id + ":" + i, new rv0((Object) this, (Object) d95Var, (Object) b75Var, (Object) mkcVar, (byte) 9));
                    return;
                }
                try {
                    JSONObject jSONObject = new JSONObject(string);
                    TL_wallet.sendTransfer sendtransfer = new TL_wallet.sendTransfer();
                    sendtransfer.user_id = new TLRPC.TL_inputUserEmpty();
                    sendtransfer.data_normal = Base64.decode(jSONObject.getString("boc"), 2);
                    sendtransfer.random_id = jSONObject.getLong("randomId");
                    this.f.sendRequestTyped(sendtransfer, new sc((byte) 0), new wn1(this, mkcVar, d95Var, b75Var, sendtransfer, (byte) 6));
                    return;
                } catch (Exception e) {
                    mkcVar.a(h("restore transfer", e));
                    return;
                }
            }
        }
        y(d95Var, b75Var, null, 0, "Wallet unavailable or request expired", mkcVar);
    }

    public final void E(long j, int i, JSONObject jSONObject, mkc mkcVar) {
        TL_wallet.tonConnectSubmitResponse tonconnectsubmitresponse = new TL_wallet.tonConnectSubmitResponse();
        tonconnectsubmitresponse.session_id = j;
        tonconnectsubmitresponse.msg_id = i;
        tonconnectsubmitresponse.trace_id = jSONObject.optString("traceId", null);
        tonconnectsubmitresponse.body = Base64.decode(jSONObject.optString("body"), 2);
        this.f.sendRequestTyped(tonconnectsubmitresponse, new sc((byte) 0), new bh(this, mkcVar, jSONObject, j, i));
    }

    public final boolean c(c95 c95Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr) {
        TL_wallet.tonConnectManifest tonconnectmanifest;
        TL_wallet.tonConnectSession tonconnectsession2 = c95Var.e;
        if (tonconnectsession2.closed || tonconnectsession2.closing || tonconnectsession2.manifest_error != null || (tonconnectmanifest = tonconnectsession2.manifest) == null || !Objects.equals(tonconnectmanifest.url, tonconnectsession.manifest.url) || !Objects.equals(c95Var.e.manifest.name, tonconnectsession.manifest.name)) {
            return false;
        }
        TLRPC.WebDocument webDocument = c95Var.e.manifest.icon;
        TLRPC.WebDocument webDocument2 = tonconnectsession.manifest.icon;
        if ((webDocument != webDocument2 && (webDocument == null || webDocument2 == null || !Objects.equals(webDocument.url, webDocument2.url))) || !Arrays.equals(c95Var.e.nonce, tonconnectsession.nonce)) {
            return false;
        }
        c cVar = this.b;
        return str.equals(cVar.y()) && Arrays.equals(bArr, cVar.E());
    }

    public final void d(int i, long j, mkc mkcVar) {
        long j2 = i;
        qh7.s1(this.a).a4.edit().remove(k(j, j2)).remove(k(j, j2).concat(".transfer")).apply();
        d95 d95Var = this.g;
        if (d95Var != null && d95Var.a.id == j && d95Var.b == i) {
            d95Var.n = true;
        }
        mkcVar.a(null);
    }

    public final void e(d95 d95Var, boolean z, mkc mkcVar) {
        boolean z2 = d95Var.m;
        TL_wallet.tonConnectSession tonconnectsession = d95Var.a;
        if (z2) {
            return;
        }
        if (d95Var.n || i(d95Var) || !A(d95Var) || !(z || d95Var.l >= 0 || "disconnect".equals(d95Var.e) || d95Var.p)) {
            mkcVar.a("Request expired, was processed, or the wallet changed");
            return;
        }
        d95Var.m = true;
        yt ytVar = new yt(this, d95Var, mkcVar, (byte) 23);
        String string = qh7.s1(this.a).a4.getString(k(tonconnectsession.id, d95Var.b), null);
        if (string == null) {
            this.b.F(true, false, false, new n65(this, ytVar, d95Var, z, (byte) 1));
            return;
        }
        try {
            try {
                E(tonconnectsession.id, d95Var.b, new JSONObject(string), ytVar);
            } catch (Exception e) {
                e = e;
                ytVar = ytVar;
                ytVar.a(h("restore response", e));
            }
        } catch (Exception e2) {
            e = e2;
        }
    }

    public final boolean i(d95 d95Var) {
        long currentTime = this.f.getCurrentTime();
        if (d95Var.c <= currentTime) {
            return true;
        }
        g95 g95Var = d95Var.f;
        if (g95Var == null) {
            return false;
        }
        long j = g95Var.a;
        return j != 0 && j <= currentTime;
    }

    public final /* synthetic */ void l(TL_wallet.tonConnectSession tonconnectsession, String str, f82 f82Var) {
        if (this.c.remove(Long.valueOf(tonconnectsession.id))) {
            if (str == null) {
                Collection.-EL.removeIf(this.d, new i85(tonconnectsession, (byte) 1));
                this.b.W();
            }
            f82Var.a(str);
        }
    }

    public final void o(int i, long j) {
        d95 d95Var = this.g;
        if (d95Var == null || d95Var.a.id != j || d95Var.b != i || d95Var.m) {
            return;
        }
        d95Var.n = true;
        Runnable runnable = d95Var.r;
        if (runnable != null) {
            runnable.run();
        }
    }

    public final void p(TL_wallet.tonConnectSession tonconnectsession) {
        TL_wallet.tonConnectManifest tonconnectmanifest;
        TL_wallet.tonConnectManifest tonconnectmanifest2;
        TLRPC.WebDocument webDocument;
        TLRPC.WebDocument webDocument2;
        i85 i85Var = new i85(tonconnectsession, (byte) 0);
        ArrayList arrayList = this.d;
        Collection.-EL.removeIf(arrayList, i85Var);
        if (!tonconnectsession.closed) {
            arrayList.add(tonconnectsession);
        }
        d95 d95Var = this.g;
        if (d95Var != null) {
            TL_wallet.tonConnectSession tonconnectsession2 = d95Var.a;
            if (tonconnectsession2.id == tonconnectsession.id && (tonconnectsession.closed || tonconnectsession.closing || !Objects.equals(tonconnectsession.client_id, tonconnectsession2.client_id) || !Arrays.equals(tonconnectsession.nonce, tonconnectsession2.nonce) || (tonconnectmanifest = tonconnectsession.manifest) == null || (tonconnectmanifest2 = tonconnectsession2.manifest) == null || !Objects.equals(tonconnectmanifest.url, tonconnectmanifest2.url) || !Objects.equals(tonconnectsession.manifest.name, tonconnectsession2.manifest.name) || ((webDocument = tonconnectsession.manifest.icon) != (webDocument2 = tonconnectsession2.manifest.icon) && (webDocument == null || webDocument2 == null || !Objects.equals(webDocument.url, webDocument2.url))))) {
                d95Var.q = true;
                o(d95Var.b, tonconnectsession.id);
            }
        }
        yt7.f(this.a).k(yt7.e4, this.b, tonconnectsession);
    }

    public final void u(d95 d95Var) {
        d95Var.r = null;
        if (d95Var.m || this.g != d95Var) {
            return;
        }
        this.g = null;
    }

    public final void y(d95 d95Var, b75 b75Var, Object obj, int i, String str, mkc mkcVar) {
        Utilities.e.b(new ju((Object) this, (Object) d95Var, i, obj, (Object) str, (Object) b75Var, (Object) mkcVar, (byte) 6));
    }
}
