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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class la5 {
    public final int a;
    public final c b;
    public final HashSet c = new HashSet();
    public final ArrayList d = new ArrayList();
    public int e;
    public final ConnectionsManager f;
    public ha5 g;
    public boolean h;

    public la5(c cVar) {
        this.e = -1;
        int i = cVar.a;
        this.a = i;
        this.b = cVar;
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
        this.f = connectionsManager;
        if (this.e >= 0) {
            return;
        }
        this.e = connectionsManager.sendRequestTyped(new TL_wallet.tonConnectGetSessions(), new sc((byte) 0), new qx4((Object) this, (byte) 8));
    }

    public static String C(String str) {
        if (TextUtils.isEmpty(str)) {
            return jh6.M0(2131742463, null);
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
    /* JADX WARN: Type inference failed for: r2v28, types: [n95, nu7] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static yq7 D(Context context, final int i, final ga5 ga5Var, final TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest, final ewb ewbVar, final z95 z95Var, final Runnable runnable) {
        TLRPC.WebDocument webDocument;
        boolean z;
        TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr;
        String K0;
        String M0;
        tzc tzcVar;
        boolean isAttachedToWindow;
        int i2;
        TextView textView;
        c cVar;
        final c D = c.D(i);
        boolean z2 = tL_urlAuthResultRequest != null;
        final TL_wallet.tonConnectSession tonconnectsession = z2 ? null : ga5Var.e;
        TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr2 = {null};
        LinearLayout j = gp9.j(context, 1);
        FrameLayout frameLayout = new FrameLayout(context);
        final ImageView k = ah4.k(context, R.drawable.ic_ab_close);
        k.setScaleType(ImageView.ScaleType.CENTER);
        int i3 = jwb.i6;
        pg0 f0 = jwb.f0(jwb.w0(i3, ewbVar), 1, -1);
        dxb M = hxb.M(i3);
        k.setBackground(f0);
        hxb.j(k, f0, null, M, ewbVar);
        int i4 = jwb.G6;
        hxb.s(k, i4, ewbVar, PorterDuff.Mode.SRC_IN);
        n7f.a(k);
        frameLayout.addView(k, b1f.d(48, 48.0f, 51, 4.0f, 0.0f, 0.0f, 0.0f));
        lf0 lf0Var = new lf0(context);
        lf0Var.setRoundRadius(am.M(38.0f));
        if (z2) {
            zc0 zc0Var = new zc0((ewb) null);
            zc0Var.q(tL_urlAuthResultRequest.bot);
            lf0Var.g(tL_urlAuthResultRequest.bot, zc0Var);
        } else {
            TL_wallet.tonConnectManifest tonconnectmanifest = tonconnectsession.manifest;
            if (tonconnectmanifest != null && (webDocument = tonconnectmanifest.icon) != null) {
                z = z2;
                inputtonconnectoauthsessionArr = inputtonconnectoauthsessionArr2;
                lf0Var.q(vs5.p(g6d.c(webDocument)), "76_76", null, tonconnectsession.manifest);
                frameLayout.addView(lf0Var, b1f.d(76, 76.0f, 49, 0.0f, 32.0f, 0.0f, 0.0f));
                j.addView(frameLayout, b1f.o(-1, -2));
                TextView textView2 = new TextView(context);
                textView2.setTypeface(am.o());
                textView2.setTextSize(1, 20.0f);
                textView2.setGravity(17);
                if (z) {
                    TL_wallet.tonConnectManifest tonconnectmanifest2 = tonconnectsession.manifest;
                    if (tonconnectmanifest2 != null) {
                        textView2.setText(jh6.V(null, null, 2131742730, tonconnectmanifest2.name));
                    } else {
                        textView2.setText(jh6.M0(2131742729, null));
                    }
                } else {
                    textView2.setText(jh6.V(null, null, 2131742730, rjc.r(tL_urlAuthResultRequest.bot)));
                }
                hxb.X(textView2, i4, ewbVar);
                j.addView(textView2, b1f.t(-2, -2, 49, 36, 16, 36, 0));
                K0 = !z ? tL_urlAuthResultRequest.domain : am.K0(ga5Var.b, false);
                if (!TextUtils.isEmpty(K0)) {
                    j.addView(g(context, K0, ewbVar), b1f.t(-2, -2, 49, 36, 6, 36, 0));
                }
                TextView textView3 = new TextView(context);
                textView3.setTextSize(1, 14.0f);
                textView3.setGravity(17);
                if (!z) {
                    D.g.getClass();
                    if (!w(ga5Var)) {
                        M0 = jh6.M0(2131742733, null);
                        textView3.setText(M0);
                        hxb.X(textView3, i4, ewbVar);
                        j.addView(textView3, b1f.t(-2, -2, 49, 36, 16, 36, 28));
                        FrameLayout frameLayout2 = new FrameLayout(context);
                        j.addView(frameLayout2, b1f.k(0.0f, -12.0f, 0.0f, -12.0f, -1, -2));
                        tzcVar = new tzc(context, R.drawable.wallet_card_qr, 46);
                        tzcVar.l(D);
                        isAttachedToWindow = tzcVar.isAttachedToWindow();
                        i2 = ru7.e4;
                        if (isAttachedToWindow || (cVar = tzcVar.a0) == null) {
                            textView = textView3;
                        } else {
                            textView = textView3;
                            int i5 = tzcVar.W;
                            if (i5 != i || cVar != D) {
                                ru7.f(i5).n(tzcVar, i2);
                            }
                        }
                        tzcVar.W = i;
                        tzcVar.a0 = D;
                        if (tzcVar.isAttachedToWindow() && tzcVar.a0 != null) {
                            ru7.f(i).b(tzcVar, i2);
                        }
                        frameLayout2.addView(tzcVar);
                        TextView textView4 = new TextView(context);
                        textView4.setTextSize(1, 14.0f);
                        gp9.q(textView4, 17, null, 2131742732);
                        hxb.X(textView4, jwb.z6, ewbVar);
                        j.addView(textView4, b1f.t(-2, -2, 49, 36, 16, 36, 28));
                        LinearLayout linearLayout = new LinearLayout(context);
                        linearLayout.setOrientation(0);
                        linearLayout.setPadding(am.M(16.0f), 0, am.M(16.0f), 0);
                        j.addView(linearLayout, b1f.k(0.0f, 0.0f, 0.0f, 16.0f, -1, -2));
                        final l61 l61Var = new l61(ewbVar, context, true);
                        l61Var.setRoundRadius(24);
                        l61Var.e();
                        l61Var.setText(jh6.M0(2131742749, null));
                        linearLayout.addView(l61Var, b1f.m(1.0f, 0, 44, 0, 6, 0));
                        final l61 i6 = gwb.i(24, ewbVar, context, true);
                        i6.setText(jh6.M0(2131742734, null));
                        linearLayout.addView(i6, b1f.m(1.0f, 0, 44, 6, 0, 0));
                        final yq7 yq7Var = new yq7(context, j, ewbVar);
                        yq7Var.x0 = new ea5(i6);
                        final boolean z3 = z;
                        final vv6 vv6Var = new vv6(z3, i6, D, tonconnectsession, ga5Var, textView2, lf0Var, textView);
                        final ?? r2 = new nu7() { // from class: n95
                            @Override // nu7
                            public final void didReceivedNotification(int i7, int i8, Object[] objArr) {
                                if (!z3 && objArr.length > 1) {
                                    Object obj = objArr[1];
                                    if (obj instanceof TL_wallet.tonConnectSession) {
                                        TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj;
                                        if (tonconnectsession2.id == tonconnectsession.id) {
                                            ga5Var.e = tonconnectsession2;
                                        }
                                    }
                                }
                                vv6Var.run();
                            }
                        };
                        ru7.f(i).a(r2, i2);
                        vv6Var.run();
                        final boolean[] zArr = {false};
                        final TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr3 = inputtonconnectoauthsessionArr;
                        yq7Var.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: o95
                            @Override // android.content.DialogInterface.OnDismissListener
                            public final void onDismiss(DialogInterface dialogInterface) {
                                TL_wallet.inputTonConnectOauthSession inputtonconnectoauthsession;
                                ru7.f(i).n(r2, ru7.e4);
                                boolean[] zArr2 = zArr;
                                if (zArr2[0]) {
                                    return;
                                }
                                zArr2[0] = true;
                                if (!z3 || (inputtonconnectoauthsession = inputtonconnectoauthsessionArr3[0]) == null) {
                                    runnable.run();
                                } else {
                                    z95Var.a(inputtonconnectoauthsession);
                                }
                            }
                        });
                        yq7Var.show();
                        k.setOnClickListener(new p95(yq7Var, (byte) 0));
                        l61Var.setOnClickListener(new sg3(i6, yq7Var, (byte) 24));
                        final TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr4 = inputtonconnectoauthsessionArr;
                        i6.setOnClickListener(new View.OnClickListener() { // from class: q95
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                c cVar2 = D;
                                la5 la5Var = cVar2.g;
                                l61 l61Var2 = l61.this;
                                if (l61Var2.R) {
                                    return;
                                }
                                l61Var2.setLoading(true);
                                l61 l61Var3 = l61Var;
                                byte b = 0;
                                l61Var3.setEnabled(false);
                                ImageView imageView = k;
                                imageView.setEnabled(false);
                                z95 z95Var2 = new z95(l61Var2, l61Var3, imageView, yq7Var, ewbVar, vv6Var, (byte) 0);
                                if (!z3) {
                                    la5Var.getClass();
                                    am.f3(new qi4((Object) la5Var, (Object) ga5Var, (Object) z95Var2, (byte) 16));
                                    return;
                                }
                                String y = cVar2.y();
                                byte[] E = cVar2.E();
                                byte[] bArr = E == null ? null : (byte[]) E.clone();
                                og2 og2Var = new og2((Object) inputtonconnectoauthsessionArr4, (Object) z95Var2, (byte) 22);
                                la5Var.getClass();
                                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest2 = tL_urlAuthResultRequest;
                                if (!tL_urlAuthResultRequest2.request_wallet || tL_urlAuthResultRequest2.bot == null || TextUtils.isEmpty(tL_urlAuthResultRequest2.domain) || !TLObject.hasFlag(tL_urlAuthResultRequest2.flags, 512) || !TLObject.hasFlag(tL_urlAuthResultRequest2.flags, 1024) || TextUtils.isEmpty(tL_urlAuthResultRequest2.tc_client_id) || y == null || bArr == null) {
                                    og2Var.a(null, "Missing wallet login request data");
                                    return;
                                }
                                try {
                                    JSONArray put = new JSONArray().put(new JSONObject().put("name", "ton_addr")).put(new JSONObject().put("name", "ton_proof").put("payload", "tc-login:" + tL_urlAuthResultRequest2.bot.id + ":" + tL_urlAuthResultRequest2.tc_client_id + ":" + tL_urlAuthResultRequest2.tc_session_id));
                                    TL_wallet.tonConnectCreateSession tonconnectcreatesession = new TL_wallet.tonConnectCreateSession();
                                    tonconnectcreatesession.dapp_client_id = tL_urlAuthResultRequest2.tc_client_id;
                                    tonconnectcreatesession.manifest_url = j10.k(new StringBuilder("https://"), tL_urlAuthResultRequest2.domain, "/tonconnect-manifest.json");
                                    la5Var.f.sendRequestTyped(tonconnectcreatesession, new sc(b), new l95(la5Var, (Object) og2Var, (TLObject) tL_urlAuthResultRequest2, y, bArr, (Object) put, (byte) 2));
                                } catch (JSONException e) {
                                    og2Var.a(null, la5.h("prepare OAuth request", e));
                                }
                            }
                        });
                        return yq7Var;
                    }
                }
                M0 = jh6.M0(2131742731, null);
                textView3.setText(M0);
                hxb.X(textView3, i4, ewbVar);
                j.addView(textView3, b1f.t(-2, -2, 49, 36, 16, 36, 28));
                FrameLayout frameLayout22 = new FrameLayout(context);
                j.addView(frameLayout22, b1f.k(0.0f, -12.0f, 0.0f, -12.0f, -1, -2));
                tzcVar = new tzc(context, R.drawable.wallet_card_qr, 46);
                tzcVar.l(D);
                isAttachedToWindow = tzcVar.isAttachedToWindow();
                i2 = ru7.e4;
                if (isAttachedToWindow) {
                }
                textView = textView3;
                tzcVar.W = i;
                tzcVar.a0 = D;
                if (tzcVar.isAttachedToWindow()) {
                    ru7.f(i).b(tzcVar, i2);
                }
                frameLayout22.addView(tzcVar);
                TextView textView42 = new TextView(context);
                textView42.setTextSize(1, 14.0f);
                gp9.q(textView42, 17, null, 2131742732);
                hxb.X(textView42, jwb.z6, ewbVar);
                j.addView(textView42, b1f.t(-2, -2, 49, 36, 16, 36, 28));
                LinearLayout linearLayout2 = new LinearLayout(context);
                linearLayout2.setOrientation(0);
                linearLayout2.setPadding(am.M(16.0f), 0, am.M(16.0f), 0);
                j.addView(linearLayout2, b1f.k(0.0f, 0.0f, 0.0f, 16.0f, -1, -2));
                final l61 l61Var2 = new l61(ewbVar, context, true);
                l61Var2.setRoundRadius(24);
                l61Var2.e();
                l61Var2.setText(jh6.M0(2131742749, null));
                linearLayout2.addView(l61Var2, b1f.m(1.0f, 0, 44, 0, 6, 0));
                final l61 i62 = gwb.i(24, ewbVar, context, true);
                i62.setText(jh6.M0(2131742734, null));
                linearLayout2.addView(i62, b1f.m(1.0f, 0, 44, 6, 0, 0));
                final yq7 yq7Var2 = new yq7(context, j, ewbVar);
                yq7Var2.x0 = new ea5(i62);
                final boolean z32 = z;
                final vv6 vv6Var2 = new vv6(z32, i62, D, tonconnectsession, ga5Var, textView2, lf0Var, textView);
                final n95 r22 = new nu7() { // from class: n95
                    @Override // nu7
                    public final void didReceivedNotification(int i7, int i8, Object[] objArr) {
                        if (!z32 && objArr.length > 1) {
                            Object obj = objArr[1];
                            if (obj instanceof TL_wallet.tonConnectSession) {
                                TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj;
                                if (tonconnectsession2.id == tonconnectsession.id) {
                                    ga5Var.e = tonconnectsession2;
                                }
                            }
                        }
                        vv6Var2.run();
                    }
                };
                ru7.f(i).a(r22, i2);
                vv6Var2.run();
                final boolean[] zArr2 = {false};
                final TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr32 = inputtonconnectoauthsessionArr;
                yq7Var2.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: o95
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        TL_wallet.inputTonConnectOauthSession inputtonconnectoauthsession;
                        ru7.f(i).n(r22, ru7.e4);
                        boolean[] zArr22 = zArr2;
                        if (zArr22[0]) {
                            return;
                        }
                        zArr22[0] = true;
                        if (!z32 || (inputtonconnectoauthsession = inputtonconnectoauthsessionArr32[0]) == null) {
                            runnable.run();
                        } else {
                            z95Var.a(inputtonconnectoauthsession);
                        }
                    }
                });
                yq7Var2.show();
                k.setOnClickListener(new p95(yq7Var2, (byte) 0));
                l61Var2.setOnClickListener(new sg3(i62, yq7Var2, (byte) 24));
                final TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr42 = inputtonconnectoauthsessionArr;
                i62.setOnClickListener(new View.OnClickListener() { // from class: q95
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        c cVar2 = D;
                        la5 la5Var = cVar2.g;
                        l61 l61Var22 = l61.this;
                        if (l61Var22.R) {
                            return;
                        }
                        l61Var22.setLoading(true);
                        l61 l61Var3 = l61Var2;
                        byte b = 0;
                        l61Var3.setEnabled(false);
                        ImageView imageView = k;
                        imageView.setEnabled(false);
                        z95 z95Var2 = new z95(l61Var22, l61Var3, imageView, yq7Var2, ewbVar, vv6Var2, (byte) 0);
                        if (!z32) {
                            la5Var.getClass();
                            am.f3(new qi4((Object) la5Var, (Object) ga5Var, (Object) z95Var2, (byte) 16));
                            return;
                        }
                        String y = cVar2.y();
                        byte[] E = cVar2.E();
                        byte[] bArr = E == null ? null : (byte[]) E.clone();
                        og2 og2Var = new og2((Object) inputtonconnectoauthsessionArr42, (Object) z95Var2, (byte) 22);
                        la5Var.getClass();
                        TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest2 = tL_urlAuthResultRequest;
                        if (!tL_urlAuthResultRequest2.request_wallet || tL_urlAuthResultRequest2.bot == null || TextUtils.isEmpty(tL_urlAuthResultRequest2.domain) || !TLObject.hasFlag(tL_urlAuthResultRequest2.flags, 512) || !TLObject.hasFlag(tL_urlAuthResultRequest2.flags, 1024) || TextUtils.isEmpty(tL_urlAuthResultRequest2.tc_client_id) || y == null || bArr == null) {
                            og2Var.a(null, "Missing wallet login request data");
                            return;
                        }
                        try {
                            JSONArray put = new JSONArray().put(new JSONObject().put("name", "ton_addr")).put(new JSONObject().put("name", "ton_proof").put("payload", "tc-login:" + tL_urlAuthResultRequest2.bot.id + ":" + tL_urlAuthResultRequest2.tc_client_id + ":" + tL_urlAuthResultRequest2.tc_session_id));
                            TL_wallet.tonConnectCreateSession tonconnectcreatesession = new TL_wallet.tonConnectCreateSession();
                            tonconnectcreatesession.dapp_client_id = tL_urlAuthResultRequest2.tc_client_id;
                            tonconnectcreatesession.manifest_url = j10.k(new StringBuilder("https://"), tL_urlAuthResultRequest2.domain, "/tonconnect-manifest.json");
                            la5Var.f.sendRequestTyped(tonconnectcreatesession, new sc(b), new l95(la5Var, (Object) og2Var, (TLObject) tL_urlAuthResultRequest2, y, bArr, (Object) put, (byte) 2));
                        } catch (JSONException e) {
                            og2Var.a(null, la5.h("prepare OAuth request", e));
                        }
                    }
                });
                return yq7Var2;
            }
        }
        z = z2;
        inputtonconnectoauthsessionArr = inputtonconnectoauthsessionArr2;
        frameLayout.addView(lf0Var, b1f.d(76, 76.0f, 49, 0.0f, 32.0f, 0.0f, 0.0f));
        j.addView(frameLayout, b1f.o(-1, -2));
        TextView textView22 = new TextView(context);
        textView22.setTypeface(am.o());
        textView22.setTextSize(1, 20.0f);
        textView22.setGravity(17);
        if (z) {
        }
        hxb.X(textView22, i4, ewbVar);
        j.addView(textView22, b1f.t(-2, -2, 49, 36, 16, 36, 0));
        if (!z) {
        }
        if (!TextUtils.isEmpty(K0)) {
        }
        TextView textView32 = new TextView(context);
        textView32.setTextSize(1, 14.0f);
        textView32.setGravity(17);
        if (!z) {
        }
        M0 = jh6.M0(2131742731, null);
        textView32.setText(M0);
        hxb.X(textView32, i4, ewbVar);
        j.addView(textView32, b1f.t(-2, -2, 49, 36, 16, 36, 28));
        FrameLayout frameLayout222 = new FrameLayout(context);
        j.addView(frameLayout222, b1f.k(0.0f, -12.0f, 0.0f, -12.0f, -1, -2));
        tzcVar = new tzc(context, R.drawable.wallet_card_qr, 46);
        tzcVar.l(D);
        isAttachedToWindow = tzcVar.isAttachedToWindow();
        i2 = ru7.e4;
        if (isAttachedToWindow) {
        }
        textView = textView32;
        tzcVar.W = i;
        tzcVar.a0 = D;
        if (tzcVar.isAttachedToWindow()) {
        }
        frameLayout222.addView(tzcVar);
        TextView textView422 = new TextView(context);
        textView422.setTextSize(1, 14.0f);
        gp9.q(textView422, 17, null, 2131742732);
        hxb.X(textView422, jwb.z6, ewbVar);
        j.addView(textView422, b1f.t(-2, -2, 49, 36, 16, 36, 28));
        LinearLayout linearLayout22 = new LinearLayout(context);
        linearLayout22.setOrientation(0);
        linearLayout22.setPadding(am.M(16.0f), 0, am.M(16.0f), 0);
        j.addView(linearLayout22, b1f.k(0.0f, 0.0f, 0.0f, 16.0f, -1, -2));
        final l61 l61Var22 = new l61(ewbVar, context, true);
        l61Var22.setRoundRadius(24);
        l61Var22.e();
        l61Var22.setText(jh6.M0(2131742749, null));
        linearLayout22.addView(l61Var22, b1f.m(1.0f, 0, 44, 0, 6, 0));
        final l61 i622 = gwb.i(24, ewbVar, context, true);
        i622.setText(jh6.M0(2131742734, null));
        linearLayout22.addView(i622, b1f.m(1.0f, 0, 44, 6, 0, 0));
        final yq7 yq7Var22 = new yq7(context, j, ewbVar);
        yq7Var22.x0 = new ea5(i622);
        final boolean z322 = z;
        final vv6 vv6Var22 = new vv6(z322, i622, D, tonconnectsession, ga5Var, textView22, lf0Var, textView);
        final n95 r222 = new nu7() { // from class: n95
            @Override // nu7
            public final void didReceivedNotification(int i7, int i8, Object[] objArr) {
                if (!z322 && objArr.length > 1) {
                    Object obj = objArr[1];
                    if (obj instanceof TL_wallet.tonConnectSession) {
                        TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj;
                        if (tonconnectsession2.id == tonconnectsession.id) {
                            ga5Var.e = tonconnectsession2;
                        }
                    }
                }
                vv6Var22.run();
            }
        };
        ru7.f(i).a(r222, i2);
        vv6Var22.run();
        final boolean[] zArr22 = {false};
        final TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr322 = inputtonconnectoauthsessionArr;
        yq7Var22.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: o95
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                TL_wallet.inputTonConnectOauthSession inputtonconnectoauthsession;
                ru7.f(i).n(r222, ru7.e4);
                boolean[] zArr222 = zArr22;
                if (zArr222[0]) {
                    return;
                }
                zArr222[0] = true;
                if (!z322 || (inputtonconnectoauthsession = inputtonconnectoauthsessionArr322[0]) == null) {
                    runnable.run();
                } else {
                    z95Var.a(inputtonconnectoauthsession);
                }
            }
        });
        yq7Var22.show();
        k.setOnClickListener(new p95(yq7Var22, (byte) 0));
        l61Var22.setOnClickListener(new sg3(i622, yq7Var22, (byte) 24));
        final TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr422 = inputtonconnectoauthsessionArr;
        i622.setOnClickListener(new View.OnClickListener() { // from class: q95
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                c cVar2 = D;
                la5 la5Var = cVar2.g;
                l61 l61Var222 = l61.this;
                if (l61Var222.R) {
                    return;
                }
                l61Var222.setLoading(true);
                l61 l61Var3 = l61Var22;
                byte b = 0;
                l61Var3.setEnabled(false);
                ImageView imageView = k;
                imageView.setEnabled(false);
                z95 z95Var2 = new z95(l61Var222, l61Var3, imageView, yq7Var22, ewbVar, vv6Var22, (byte) 0);
                if (!z322) {
                    la5Var.getClass();
                    am.f3(new qi4((Object) la5Var, (Object) ga5Var, (Object) z95Var2, (byte) 16));
                    return;
                }
                String y = cVar2.y();
                byte[] E = cVar2.E();
                byte[] bArr = E == null ? null : (byte[]) E.clone();
                og2 og2Var = new og2((Object) inputtonconnectoauthsessionArr422, (Object) z95Var2, (byte) 22);
                la5Var.getClass();
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest2 = tL_urlAuthResultRequest;
                if (!tL_urlAuthResultRequest2.request_wallet || tL_urlAuthResultRequest2.bot == null || TextUtils.isEmpty(tL_urlAuthResultRequest2.domain) || !TLObject.hasFlag(tL_urlAuthResultRequest2.flags, 512) || !TLObject.hasFlag(tL_urlAuthResultRequest2.flags, 1024) || TextUtils.isEmpty(tL_urlAuthResultRequest2.tc_client_id) || y == null || bArr == null) {
                    og2Var.a(null, "Missing wallet login request data");
                    return;
                }
                try {
                    JSONArray put = new JSONArray().put(new JSONObject().put("name", "ton_addr")).put(new JSONObject().put("name", "ton_proof").put("payload", "tc-login:" + tL_urlAuthResultRequest2.bot.id + ":" + tL_urlAuthResultRequest2.tc_client_id + ":" + tL_urlAuthResultRequest2.tc_session_id));
                    TL_wallet.tonConnectCreateSession tonconnectcreatesession = new TL_wallet.tonConnectCreateSession();
                    tonconnectcreatesession.dapp_client_id = tL_urlAuthResultRequest2.tc_client_id;
                    tonconnectcreatesession.manifest_url = j10.k(new StringBuilder("https://"), tL_urlAuthResultRequest2.domain, "/tonconnect-manifest.json");
                    la5Var.f.sendRequestTyped(tonconnectcreatesession, new sc(b), new l95(la5Var, (Object) og2Var, (TLObject) tL_urlAuthResultRequest2, y, bArr, (Object) put, (byte) 2));
                } catch (JSONException e) {
                    og2Var.a(null, la5.h("prepare OAuth request", e));
                }
            }
        });
        return yq7Var22;
    }

    public static LinearLayout F(Context context, String str, ewb ewbVar) {
        LinearLayout j = gp9.j(context, 1);
        int M = am.M(16.0f);
        int i = jwb.d6;
        ShapeDrawable b0 = jwb.b0(M, jwb.w0(i, ewbVar));
        dxb M2 = hxb.M(i);
        j.setBackground(b0);
        hxb.j(j, b0, M2, null, ewbVar);
        yk5 yk5Var = new yk5(context, ewbVar);
        yk5Var.setText(str);
        j.addView(yk5Var, b1f.o(-1, -2));
        return j;
    }

    public static void G(String str, JSONObject jSONObject) {
        H(str, jSONObject);
        switch (x(TeXSymbolParser.TYPE_ATTR, jSONObject)) {
            case "binary":
                String x = x("bytes", jSONObject);
                if (!x.matches("[A-Za-z0-9+/]*={0,2}") || !Base64.encodeToString(Base64.decode(x, 2), 2).replace("=", "").equals(x.replace("=", ""))) {
                    ih6.i("Invalid base64 data");
                    break;
                }
                break;
            case "cell":
                x("schema", jSONObject);
                if (!WalletEngine2.isValidCellBoc(x("cell", jSONObject))) {
                    ih6.i("Invalid data cell");
                    break;
                }
                break;
            case "text":
                x("text", jSONObject);
                break;
            default:
                ih6.i("Unknown signing data type");
                break;
        }
    }

    public static void H(String str, JSONObject jSONObject) {
        if (jSONObject.has("network") && !"-239".equals(x("network", jSONObject))) {
            ih6.i("Wrong network");
        } else {
            if (!jSONObject.has("from") || WalletEngine2.sameTonConnectAddress(x("from", jSONObject), str)) {
                return;
            }
            ih6.i("Wrong signer");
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
            ih6.i("Invalid or expired transaction");
            return;
        }
        if (jSONObject.has("items")) {
            ih6.i("Structured transactions are not supported");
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
            ja5 ja5Var = new ja5(jSONArray.getJSONObject(i2));
            long j2 = ja5Var.e;
            long j3 = j + j2;
            if (!((j2 ^ j) < 0) && !((j ^ j3) >= 0)) {
                throw new ArithmeticException();
            }
            arrayList.add(ja5Var);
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
        wo2 wo2Var = new wo2(R.drawable.wallet_gram_small, 2);
        wo2Var.d = false;
        wo2Var.c(am.M(16.0f));
        spannableStringBuilder.setSpan(wo2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    public static LinearLayout b(Context context, CharSequence charSequence, CharSequence charSequence2, SpannableStringBuilder spannableStringBuilder, String str, ewb ewbVar) {
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setPadding(am.M(12.0f), am.M(5.0f), am.M(12.0f), am.M(5.0f));
        ImageView imageView = new ImageView(context);
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TL_BR, new int[]{-14899731, -15431455});
        gradientDrawable.setShape(1);
        imageView.setBackground(gradientDrawable);
        imageView.setImageResource(R.drawable.mini_gram_24);
        imageView.setPadding(am.M(7.0f), am.M(7.0f), am.M(7.0f), am.M(7.0f));
        linearLayout.addView(imageView, b1f.q(46, 46, 0.0f, 16, 0, 0, 12, 0));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(48);
        TextView textView = new TextView(context);
        zr8.v(textView, 1, 16.0f);
        int i = jwb.G6;
        hxb.X(textView, i, ewbVar);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        textView.setText(charSequence);
        LinearLayout.LayoutParams o = b1f.o(-1, -2);
        o.weight = 0.0f;
        linearLayout2.addView(textView, o);
        if (!TextUtils.isEmpty(charSequence2)) {
            TextView textView2 = new TextView(context);
            textView2.setTextSize(1, 14.0f);
            hxb.X(textView2, jwb.z6, ewbVar);
            textView2.setSingleLine(true);
            textView2.setEllipsize(TextUtils.TruncateAt.END);
            textView2.setText(charSequence2);
            linearLayout2.addView(textView2, b1f.k(0.0f, 3.0f, 0.0f, 0.0f, -1, -2));
        }
        if (!TextUtils.isEmpty(str)) {
            TextView textView3 = new TextView(context);
            b97 b97Var = new b97(0, false, false, null);
            b97Var.x = false;
            b97Var.w = Integer.valueOf(jwb.w0(jwb.Yl, ewbVar));
            textView3.setBackground(b97Var);
            textView3.setPadding(am.M(19.0f), am.M(9.0f), am.M(15.0f), am.M(8.0f));
            textView3.setTextSize(1, 15.0f);
            hxb.X(textView3, i, ewbVar);
            textView3.setMaxLines(2);
            textView3.setText(str);
            linearLayout2.addView(textView3, b1f.k(0.0f, 6.0f, 0.0f, 0.0f, -2, -2));
        }
        linearLayout.addView(linearLayout2, b1f.p(0, -2, 1.0f, 16));
        if (!TextUtils.isEmpty(spannableStringBuilder)) {
            TextView textView4 = new TextView(context);
            textView4.setTypeface(am.o());
            textView4.setTextSize(1, 14.0f);
            textView4.setGravity(21);
            textView4.setText(spannableStringBuilder);
            if (spannableStringBuilder.toString().startsWith("+")) {
                i = jwb.jk;
            }
            hxb.X(textView4, i, ewbVar);
            linearLayout.addView(textView4, b1f.q(-2, -2, 0.0f, 16, 8, 0, 0, 0));
        }
        return linearLayout;
    }

    public static JSONObject f(g85 g85Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, byte[] bArr2, int i) {
        if (tonconnectsession.client_id == null) {
            ih6.i("Missing registered session key");
            return null;
        }
        JSONObject jSONObject = new JSONObject(WalletEngine2.tonConnectCrypto(g85Var, tonconnectsession, str, bArr, new JSONObject().put("decrypt", Base64.encodeToString(bArr2, 2))).getString("plaintext"));
        Object obj = jSONObject.get("id");
        if (!(obj instanceof String) || !((String) obj).matches("[\\x20-\\x7e]{1,100}")) {
            ih6.i("Request ID must contain 1–100 printable ASCII characters");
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

    public static TextView g(Context context, String str, ewb ewbVar) {
        TextView textView = new TextView(context);
        zr8.v(textView, 1, 14.0f);
        hxb.X(textView, jwb.Di, ewbVar);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) str);
        textView.setText(spannableStringBuilder);
        return textView;
    }

    public static String h(String str, Exception exc) {
        lf4.e("[gram-wallet] TON Connect ".concat(str), exc);
        String message = exc.getMessage();
        return (message == null || message.isEmpty()) ? exc.getClass().getSimpleName() : message;
    }

    public static SpannableStringBuilder j(long j) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        SpannableString spannableString = new SpannableString("GRAM");
        spannableString.setSpan(new wo2(R.drawable.wallet_gram_large, 0), 0, spannableString.length(), 33);
        spannableStringBuilder.append((CharSequence) spannableString).append((CharSequence) " ");
        spannableStringBuilder.append((CharSequence) c.s(-j, true)).append((CharSequence) " ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) jh6.M0(2131749263, null));
        spannableStringBuilder.setSpan(new ForegroundColorSpan(-9577217), length, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    public static String k(long j, long j2) {
        StringBuilder o = zr8.o(j, "tonconnect_reply.", ".");
        o.append(j2);
        return o.toString();
    }

    public static void m(String str, String str2) {
        if (str2 != null) {
            lf4.d("[gram-wallet] TON Connect " + str + ": " + str2);
        }
    }

    public static String n(String str) {
        URI create = URI.create(str);
        if ("https".equalsIgnoreCase(create.getScheme()) && create.getHost() != null) {
            return create.getHost().toLowerCase(Locale.ROOT);
        }
        ih6.i("Manifest URL must use HTTPS and include a host");
        return null;
    }

    public static void q(Context context, int i, long j, int i2, ewb ewbVar, pb6 pb6Var) {
        c D = c.D(i);
        la5 la5Var = D.g;
        r95 r95Var = new r95(context, i, D, ewbVar, pb6Var);
        if (la5Var.h || la5Var.g != null) {
            r95Var.a(null, "A TON Connect request is already open");
            return;
        }
        String string = li7.s1(la5Var.a).a4.getString(k(j, i2), null);
        if (string == null) {
            la5Var.h = true;
            la5Var.b.D0(new gd7((Object) la5Var, j, (Object) r95Var, i2, (byte) 6));
            return;
        }
        la5Var.h = true;
        t75 t75Var = new t75(la5Var, r95Var, (byte) 4);
        try {
            la5Var.E(j, i2, new JSONObject(string), t75Var);
        } catch (Exception e) {
            t75Var.a(h("restore response", e));
        }
    }

    public static ia5 r(g85 g85Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, String str2, String str3, String str4, TL_wallet.tonConnectChallenge tonconnectchallenge, int i) {
        JSONObject jSONObject = new JSONObject(str2);
        if (!str3.equals(jSONObject.getString("manifestUrl"))) {
            ih6.i("Manifest URL changed");
            return null;
        }
        String n = n(str3);
        TL_wallet.tonConnectManifest tonconnectmanifest = tonconnectsession.manifest;
        if (tonconnectmanifest != null && n.equals(n(tonconnectmanifest.url))) {
            return s(g85Var, tonconnectsession, str, bArr, jSONObject.getJSONArray("items"), n, str4, tonconnectchallenge, i);
        }
        ih6.i("Manifest domain does not match the connection request");
        return null;
    }

    public static ia5 s(g85 g85Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, JSONArray jSONArray, String str2, String str3, TL_wallet.tonConnectChallenge tonconnectchallenge, int i) {
        JSONObject jSONObject;
        String str4;
        int i2;
        String str5;
        String str6;
        g85 g85Var2 = g85Var;
        JSONArray jSONArray2 = jSONArray;
        if (jSONArray2.length() == 0) {
            ih6.i("Empty connect request");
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
                    ih6.i("Missing ton_addr item");
                    return null;
                }
                if (tonconnectchallenge != null) {
                    put.put("challenge", Base64.encodeToString(tonconnectchallenge.challenge, 2));
                }
                JSONObject jSONObject2 = WalletEngine2.tonConnectCrypto(g85Var2, tonconnectsession, str, bArr, put);
                if (tonconnectchallenge == null) {
                    return new ia5(jSONObject2);
                }
                if (tonconnectchallenge.event_id < 0) {
                    ih6.i("Invalid connect event ID");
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
                        JSONObject jSONObject4 = WalletEngine2.tonConnectCrypto(g85Var2, tonconnectsession, str, bArr, new JSONObject().put("proofDomain", str2).put("proofPayload", string2).put("timestamp", i));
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
                    g85Var2 = g85Var;
                    jSONArray2 = jSONArray;
                    str9 = str4;
                    str7 = str5;
                    str8 = str6;
                    jSONObject2 = jSONObject;
                }
                JSONObject jSONObject5 = jSONObject2;
                JSONObject put2 = new JSONObject().put("event", "connect").put("id", tonconnectchallenge.event_id).put("payload", new JSONObject().put("items", jSONArray3).put("device", new JSONObject().put("platform", "android").put("appName", "telegram").put("appVersion", o21.c).put("maxProtocolVersion", 2).put("features", new JSONArray().put(new JSONObject().put("name", "SendTransaction").put("maxMessages", ru7.d4)).put(new JSONObject().put("name", "SignMessage").put("maxMessages", ru7.d4)).put(new JSONObject().put("name", "SignData").put("types", new JSONArray().put("text").put("binary").put("cell"))))));
                if (str3 != null) {
                    put2.put("response", new JSONObject().put("error", new JSONObject().put("code", 400).put("message", "Embedded request is not supported")));
                }
                JSONObject jSONObject6 = WalletEngine2.tonConnectCrypto(g85Var, tonconnectsession, str, bArr, new JSONObject().put("encrypt", put2));
                jSONObject6.put("challengeAnswer", jSONObject5.getString("challengeAnswer"));
                ia5 ia5Var = new ia5(jSONObject6);
                ia5Var.d = walletownershipproof;
                return ia5Var;
            }
            JSONObject jSONObject7 = jSONArray2.getJSONObject(i3);
            int i5 = i3;
            if (!hashSet.add(jSONObject7.getString("name"))) {
                ih6.i("Duplicate connect item");
                return null;
            }
            if ("ton_addr".equals(jSONObject7.getString("name")) && jSONObject7.has("network") && !"-239".equals(jSONObject7.getString("network"))) {
                ih6.i("Requested network does not match the wallet network");
                return null;
            }
            if ("ton_proof".equals(jSONObject7.getString("name"))) {
                if (str2.replaceFirst("\\.$", "").equals("telegram.org")) {
                    ih6.i("The telegram.org proof domain is reserved for wallet import");
                    return null;
                }
                jSONObject7.getString("payload");
            }
            i3 = i5 + 1;
        }
    }

    public static ia5 t(g85 g85Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, long j) {
        if (j < 0 || tonconnectsession.client_id == null) {
            ih6.i("Invalid disconnect session or event ID");
            return null;
        }
        return new ia5(WalletEngine2.tonConnectCrypto(g85Var, tonconnectsession, str, bArr, new JSONObject().put("encrypt", new JSONObject().put("event", "disconnect").put("id", j).put("payload", new JSONObject()))));
    }

    public static TextView v(Context context, CharSequence charSequence, int i, ewb ewbVar) {
        TextView textView = new TextView(context);
        textView.setText(charSequence);
        textView.setTextSize(1, i);
        hxb.X(textView, jwb.G6, ewbVar);
        textView.setGravity(17);
        return textView;
    }

    public static boolean w(ga5 ga5Var) {
        if (ga5Var != null) {
            try {
                JSONArray jSONArray = new JSONObject(ga5Var.a).getJSONArray("items");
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
        ih6.i(str.concat(" must be a string"));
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
        StringBuilder p = zr8.p("[gram-wallet] TON Connect ", str, ": ");
        p.append(tL_error == null ? "" : gp9.l(new StringBuilder("code="), tL_error.code, " "));
        p.append(str2);
        lf4.d(p.toString());
        return str2;
    }

    public final boolean A(ha5 ha5Var) {
        if (ha5Var.q) {
            return false;
        }
        String str = ha5Var.h;
        c cVar = this.b;
        return Objects.equals(str, cVar.y()) && Arrays.equals(ha5Var.g, cVar.E());
    }

    public final void B(ha5 ha5Var, g85 g85Var, xkc xkcVar) {
        WalletEngine2 walletEngine2 = this.b.b;
        if (walletEngine2 != null) {
            boolean A = A(ha5Var);
            int i = ha5Var.b;
            TL_wallet.tonConnectSession tonconnectsession = ha5Var.a;
            if (A && !i(ha5Var)) {
                String string = li7.s1(this.a).a4.getString(k(tonconnectsession.id, i).concat(".transfer"), null);
                if (string == null) {
                    walletEngine2.prepareTonConnectTransfer(g85Var, ha5Var.f, "ton-connect:" + tonconnectsession.id + ":" + i, new wv0((Object) this, (Object) ha5Var, (Object) g85Var, (Object) xkcVar, (byte) 9));
                    return;
                }
                try {
                    JSONObject jSONObject = new JSONObject(string);
                    TL_wallet.sendTransfer sendtransfer = new TL_wallet.sendTransfer();
                    sendtransfer.user_id = new TLRPC.TL_inputUserEmpty();
                    sendtransfer.data_normal = Base64.decode(jSONObject.getString("boc"), 2);
                    sendtransfer.random_id = jSONObject.getLong("randomId");
                    this.f.sendRequestTyped(sendtransfer, new sc((byte) 0), new yn1(this, xkcVar, ha5Var, g85Var, sendtransfer, (byte) 6));
                    return;
                } catch (Exception e) {
                    xkcVar.a(h("restore transfer", e));
                    return;
                }
            }
        }
        y(ha5Var, g85Var, null, 0, "Wallet unavailable or request expired", xkcVar);
    }

    public final void E(long j, int i, JSONObject jSONObject, xkc xkcVar) {
        TL_wallet.tonConnectSubmitResponse tonconnectsubmitresponse = new TL_wallet.tonConnectSubmitResponse();
        tonconnectsubmitresponse.session_id = j;
        tonconnectsubmitresponse.msg_id = i;
        tonconnectsubmitresponse.trace_id = jSONObject.optString("traceId", null);
        tonconnectsubmitresponse.body = Base64.decode(jSONObject.optString("body"), 2);
        this.f.sendRequestTyped(tonconnectsubmitresponse, new sc((byte) 0), new gh(this, xkcVar, jSONObject, j, i));
    }

    public final boolean c(ga5 ga5Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr) {
        TL_wallet.tonConnectManifest tonconnectmanifest;
        TL_wallet.tonConnectSession tonconnectsession2 = ga5Var.e;
        if (tonconnectsession2.closed || tonconnectsession2.closing || tonconnectsession2.manifest_error != null || (tonconnectmanifest = tonconnectsession2.manifest) == null || !Objects.equals(tonconnectmanifest.url, tonconnectsession.manifest.url) || !Objects.equals(ga5Var.e.manifest.name, tonconnectsession.manifest.name)) {
            return false;
        }
        TLRPC.WebDocument webDocument = ga5Var.e.manifest.icon;
        TLRPC.WebDocument webDocument2 = tonconnectsession.manifest.icon;
        if ((webDocument != webDocument2 && (webDocument == null || webDocument2 == null || !Objects.equals(webDocument.url, webDocument2.url))) || !Arrays.equals(ga5Var.e.nonce, tonconnectsession.nonce)) {
            return false;
        }
        c cVar = this.b;
        return str.equals(cVar.y()) && Arrays.equals(bArr, cVar.E());
    }

    public final void d(int i, long j, xkc xkcVar) {
        long j2 = i;
        li7.s1(this.a).a4.edit().remove(k(j, j2)).remove(k(j, j2).concat(".transfer")).apply();
        ha5 ha5Var = this.g;
        if (ha5Var != null && ha5Var.a.id == j && ha5Var.b == i) {
            ha5Var.n = true;
        }
        xkcVar.a(null);
    }

    public final void e(ha5 ha5Var, boolean z, xkc xkcVar) {
        boolean z2 = ha5Var.m;
        TL_wallet.tonConnectSession tonconnectsession = ha5Var.a;
        if (z2) {
            return;
        }
        if (ha5Var.n || i(ha5Var) || !A(ha5Var) || !(z || ha5Var.l >= 0 || "disconnect".equals(ha5Var.e) || ha5Var.p)) {
            xkcVar.a("Request expired, was processed, or the wallet changed");
            return;
        }
        ha5Var.m = true;
        qd qdVar = new qd(this, ha5Var, xkcVar, (byte) 24);
        String string = li7.s1(this.a).a4.getString(k(tonconnectsession.id, ha5Var.b), null);
        if (string == null) {
            this.b.F(true, false, false, new r75(this, qdVar, ha5Var, z, (byte) 1));
            return;
        }
        try {
            try {
                E(tonconnectsession.id, ha5Var.b, new JSONObject(string), qdVar);
            } catch (Exception e) {
                e = e;
                qdVar = qdVar;
                qdVar.a(h("restore response", e));
            }
        } catch (Exception e2) {
            e = e2;
        }
    }

    public final boolean i(ha5 ha5Var) {
        long currentTime = this.f.getCurrentTime();
        if (ha5Var.c <= currentTime) {
            return true;
        }
        ka5 ka5Var = ha5Var.f;
        if (ka5Var == null) {
            return false;
        }
        long j = ka5Var.a;
        return j != 0 && j <= currentTime;
    }

    public final /* synthetic */ void l(TL_wallet.tonConnectSession tonconnectsession, String str, g82 g82Var) {
        if (this.c.remove(Long.valueOf(tonconnectsession.id))) {
            if (str == null) {
                Collection.-EL.removeIf(this.d, new m95(tonconnectsession, (byte) 1));
                this.b.W();
            }
            g82Var.a(str);
        }
    }

    public final void o(int i, long j) {
        ha5 ha5Var = this.g;
        if (ha5Var == null || ha5Var.a.id != j || ha5Var.b != i || ha5Var.m) {
            return;
        }
        ha5Var.n = true;
        Runnable runnable = ha5Var.r;
        if (runnable != null) {
            runnable.run();
        }
    }

    public final void p(TL_wallet.tonConnectSession tonconnectsession) {
        TL_wallet.tonConnectManifest tonconnectmanifest;
        TL_wallet.tonConnectManifest tonconnectmanifest2;
        TLRPC.WebDocument webDocument;
        TLRPC.WebDocument webDocument2;
        m95 m95Var = new m95(tonconnectsession, (byte) 0);
        ArrayList arrayList = this.d;
        Collection.-EL.removeIf(arrayList, m95Var);
        if (!tonconnectsession.closed) {
            arrayList.add(tonconnectsession);
        }
        ha5 ha5Var = this.g;
        if (ha5Var != null) {
            TL_wallet.tonConnectSession tonconnectsession2 = ha5Var.a;
            if (tonconnectsession2.id == tonconnectsession.id && (tonconnectsession.closed || tonconnectsession.closing || !Objects.equals(tonconnectsession.client_id, tonconnectsession2.client_id) || !Arrays.equals(tonconnectsession.nonce, tonconnectsession2.nonce) || (tonconnectmanifest = tonconnectsession.manifest) == null || (tonconnectmanifest2 = tonconnectsession2.manifest) == null || !Objects.equals(tonconnectmanifest.url, tonconnectmanifest2.url) || !Objects.equals(tonconnectsession.manifest.name, tonconnectsession2.manifest.name) || ((webDocument = tonconnectsession.manifest.icon) != (webDocument2 = tonconnectsession2.manifest.icon) && (webDocument == null || webDocument2 == null || !Objects.equals(webDocument.url, webDocument2.url))))) {
                ha5Var.q = true;
                o(ha5Var.b, tonconnectsession.id);
            }
        }
        ru7.f(this.a).k(ru7.e4, this.b, tonconnectsession);
    }

    public final void u(ha5 ha5Var) {
        ha5Var.r = null;
        if (ha5Var.m || this.g != ha5Var) {
            return;
        }
        this.g = null;
    }

    public final void y(ha5 ha5Var, g85 g85Var, Object obj, int i, String str, xkc xkcVar) {
        Utilities.e.b(new ou((Object) this, (Object) ha5Var, i, obj, (Object) str, (Object) g85Var, (Object) xkcVar, (byte) 6));
    }
}
