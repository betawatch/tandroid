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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class s65 {
    public final int a;
    public final c b;
    public final HashSet c = new HashSet();
    public final ArrayList d = new ArrayList();
    public int e;
    public final ConnectionsManager f;
    public o65 g;
    public boolean h;

    public s65(c cVar) {
        this.e = -1;
        int i = cVar.a;
        this.a = i;
        this.b = cVar;
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
        this.f = connectionsManager;
        if (this.e >= 0) {
            return;
        }
        this.e = connectionsManager.sendRequestTyped(new TL_wallet.tonConnectGetSessions(), new lc((byte) 0), new iv4((Object) this, (byte) 7));
    }

    public static String C(String str) {
        if (TextUtils.isEmpty(str)) {
            return nd6.M0(2131742571, null);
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
    /* JADX WARN: Type inference failed for: r2v27, types: [kp7, u55] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static pn7 D(Context context, final int i, final n65 n65Var, final TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest, final wqb wqbVar, final g65 g65Var, final Runnable runnable) {
        TLRPC.WebDocument webDocument;
        boolean z;
        TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr;
        String J0;
        String M0;
        kuc kucVar;
        boolean isAttachedToWindow;
        int i2;
        TextView textView;
        c cVar;
        final c C = c.C(i);
        boolean z2 = tL_urlAuthResultRequest != null;
        final TL_wallet.tonConnectSession tonconnectsession = z2 ? null : n65Var.e;
        TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr2 = {null};
        LinearLayout j = mk9.j(context, 1);
        FrameLayout frameLayout = new FrameLayout(context);
        final ImageView k = te4.k(context, R.drawable.ic_ab_close);
        k.setScaleType(ImageView.ScaleType.CENTER);
        int i3 = brb.i6;
        hg0 f0 = brb.f0(brb.v0(i3, wqbVar), 1, -1);
        wrb M = asb.M(i3);
        k.setBackground(f0);
        asb.j(k, f0, null, M, wqbVar);
        int i4 = brb.G6;
        asb.s(k, i4, wqbVar, PorterDuff.Mode.SRC_IN);
        s1f.a(k);
        frameLayout.addView(k, dve.d(48, 48.0f, 51, 4.0f, 0.0f, 0.0f, 0.0f));
        df0 df0Var = new df0(context);
        df0Var.setRoundRadius(hm.L(38.0f));
        if (z2) {
            rc0 rc0Var = new rc0((wqb) null);
            rc0Var.q(tL_urlAuthResultRequest.bot);
            df0Var.g(tL_urlAuthResultRequest.bot, rc0Var);
        } else {
            TL_wallet.tonConnectManifest tonconnectmanifest = tonconnectsession.manifest;
            if (tonconnectmanifest != null && (webDocument = tonconnectmanifest.icon) != null) {
                z = z2;
                inputtonconnectoauthsessionArr = inputtonconnectoauthsessionArr2;
                df0Var.q(ep5.p(r0d.c(webDocument)), "76_76", null, tonconnectsession.manifest);
                frameLayout.addView(df0Var, dve.d(76, 76.0f, 49, 0.0f, 32.0f, 0.0f, 0.0f));
                j.addView(frameLayout, dve.o(-1, -2));
                TextView textView2 = new TextView(context);
                textView2.setTypeface(hm.o());
                textView2.setTextSize(1, 20.0f);
                textView2.setGravity(17);
                if (z) {
                    TL_wallet.tonConnectManifest tonconnectmanifest2 = tonconnectsession.manifest;
                    if (tonconnectmanifest2 != null) {
                        textView2.setText(nd6.V(null, null, 2131742779, tonconnectmanifest2.name));
                    } else {
                        textView2.setText(nd6.M0(2131742778, null));
                    }
                } else {
                    textView2.setText(nd6.V(null, null, 2131742779, nec.r(tL_urlAuthResultRequest.bot)));
                }
                asb.X(textView2, i4, wqbVar);
                j.addView(textView2, dve.t(-2, -2, 49, 36, 16, 36, 0));
                J0 = !z ? tL_urlAuthResultRequest.domain : hm.J0(n65Var.b, false);
                if (!TextUtils.isEmpty(J0)) {
                    j.addView(g(context, J0, wqbVar), dve.t(-2, -2, 49, 36, 6, 36, 0));
                }
                TextView textView3 = new TextView(context);
                textView3.setTextSize(1, 14.0f);
                textView3.setGravity(17);
                if (!z) {
                    C.g.getClass();
                    if (!w(n65Var)) {
                        M0 = nd6.M0(2131742782, null);
                        textView3.setText(M0);
                        asb.X(textView3, i4, wqbVar);
                        j.addView(textView3, dve.t(-2, -2, 49, 36, 16, 36, 28));
                        FrameLayout frameLayout2 = new FrameLayout(context);
                        j.addView(frameLayout2, dve.k(0.0f, -12.0f, 0.0f, -12.0f, -1, -2));
                        kucVar = new kuc(context, R.drawable.wallet_card_qr, 46);
                        kucVar.l(C);
                        isAttachedToWindow = kucVar.isAttachedToWindow();
                        i2 = op7.d4;
                        if (isAttachedToWindow || (cVar = kucVar.a0) == null) {
                            textView = textView3;
                        } else {
                            textView = textView3;
                            int i5 = kucVar.W;
                            if (i5 != i || cVar != C) {
                                op7.f(i5).n(kucVar, i2);
                            }
                        }
                        kucVar.W = i;
                        kucVar.a0 = C;
                        if (kucVar.isAttachedToWindow() && kucVar.a0 != null) {
                            op7.f(i).b(kucVar, i2);
                        }
                        frameLayout2.addView(kucVar);
                        TextView textView4 = new TextView(context);
                        textView4.setTextSize(1, 14.0f);
                        mk9.q(textView4, 17, null, 2131742781);
                        asb.X(textView4, brb.z6, wqbVar);
                        j.addView(textView4, dve.t(-2, -2, 49, 36, 16, 36, 28));
                        LinearLayout linearLayout = new LinearLayout(context);
                        linearLayout.setOrientation(0);
                        linearLayout.setPadding(hm.L(16.0f), 0, hm.L(16.0f), 0);
                        j.addView(linearLayout, dve.k(0.0f, 0.0f, 0.0f, 16.0f, -1, -2));
                        final c61 c61Var = new c61(wqbVar, context, true);
                        c61Var.setRoundRadius(24);
                        c61Var.e();
                        c61Var.setText(nd6.M0(2131742798, null));
                        linearLayout.addView(c61Var, dve.m(1.0f, 0, 44, 0, 6, 0));
                        final c61 i6 = yqb.i(24, wqbVar, context, true);
                        i6.setText(nd6.M0(2131742783, null));
                        linearLayout.addView(i6, dve.m(1.0f, 0, 44, 6, 0, 0));
                        final pn7 pn7Var = new pn7(context, j, wqbVar);
                        pn7Var.z0 = new l65(i6);
                        final boolean z3 = z;
                        final ms6 ms6Var = new ms6(z3, i6, C, tonconnectsession, n65Var, textView2, df0Var, textView);
                        final ?? r2 = new kp7() { // from class: u55
                            @Override // kp7
                            public final void didReceivedNotification(int i7, int i8, Object[] objArr) {
                                if (!z3 && objArr.length > 1) {
                                    Object obj = objArr[1];
                                    if (obj instanceof TL_wallet.tonConnectSession) {
                                        TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj;
                                        if (tonconnectsession2.id == tonconnectsession.id) {
                                            n65Var.e = tonconnectsession2;
                                        }
                                    }
                                }
                                ms6Var.run();
                            }
                        };
                        op7.f(i).a(r2, i2);
                        ms6Var.run();
                        final boolean[] zArr = {false};
                        final TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr3 = inputtonconnectoauthsessionArr;
                        pn7Var.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: v55
                            @Override // android.content.DialogInterface.OnDismissListener
                            public final void onDismiss(DialogInterface dialogInterface) {
                                TL_wallet.inputTonConnectOauthSession inputtonconnectoauthsession;
                                op7.f(i).n(r2, op7.d4);
                                boolean[] zArr2 = zArr;
                                if (zArr2[0]) {
                                    return;
                                }
                                zArr2[0] = true;
                                if (!z3 || (inputtonconnectoauthsession = inputtonconnectoauthsessionArr3[0]) == null) {
                                    runnable.run();
                                } else {
                                    g65Var.a(inputtonconnectoauthsession);
                                }
                            }
                        });
                        pn7Var.show();
                        k.setOnClickListener(new w55(pn7Var, (byte) 0));
                        c61Var.setOnClickListener(new sf3(i6, pn7Var, (byte) 21));
                        final TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr4 = inputtonconnectoauthsessionArr;
                        i6.setOnClickListener(new View.OnClickListener() { // from class: x55
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                c cVar2 = C;
                                s65 s65Var = cVar2.g;
                                c61 c61Var2 = c61.this;
                                if (c61Var2.R) {
                                    return;
                                }
                                c61Var2.setLoading(true);
                                c61 c61Var3 = c61Var;
                                c61Var3.setEnabled(false);
                                ImageView imageView = k;
                                imageView.setEnabled(false);
                                g65 g65Var2 = new g65(c61Var2, c61Var3, imageView, pn7Var, wqbVar, ms6Var, (byte) 0);
                                if (!z3) {
                                    s65Var.getClass();
                                    hm.c3(new wf4((Object) s65Var, (Object) n65Var, (Object) g65Var2, (byte) 19));
                                    return;
                                }
                                String x = cVar2.x();
                                byte[] D = cVar2.D();
                                byte[] bArr = D == null ? null : (byte[]) D.clone();
                                wf2 wf2Var = new wf2((Object) inputtonconnectoauthsessionArr4, (Object) g65Var2, (byte) 24);
                                s65Var.getClass();
                                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest2 = tL_urlAuthResultRequest;
                                if (!tL_urlAuthResultRequest2.request_wallet || tL_urlAuthResultRequest2.bot == null || TextUtils.isEmpty(tL_urlAuthResultRequest2.domain) || !TLObject.hasFlag(tL_urlAuthResultRequest2.flags, 512) || !TLObject.hasFlag(tL_urlAuthResultRequest2.flags, 1024) || TextUtils.isEmpty(tL_urlAuthResultRequest2.tc_client_id) || x == null || bArr == null) {
                                    wf2Var.a(null, "Missing wallet login request data");
                                    return;
                                }
                                try {
                                    JSONArray put = new JSONArray().put(new JSONObject().put("name", "ton_addr")).put(new JSONObject().put("name", "ton_proof").put("payload", "tc-login:" + tL_urlAuthResultRequest2.bot.id + ":" + tL_urlAuthResultRequest2.tc_client_id + ":" + tL_urlAuthResultRequest2.tc_session_id));
                                    TL_wallet.tonConnectCreateSession tonconnectcreatesession = new TL_wallet.tonConnectCreateSession();
                                    tonconnectcreatesession.dapp_client_id = tL_urlAuthResultRequest2.tc_client_id;
                                    tonconnectcreatesession.manifest_url = b10.k(new StringBuilder("https://"), tL_urlAuthResultRequest2.domain, "/tonconnect-manifest.json");
                                    s65Var.f.sendRequestTyped(tonconnectcreatesession, new lc((byte) 0), new s55(s65Var, (Object) wf2Var, (TLObject) tL_urlAuthResultRequest2, x, bArr, (Object) put, (byte) 2));
                                } catch (JSONException e) {
                                    wf2Var.a(null, s65.h("prepare OAuth request", e));
                                }
                            }
                        });
                        return pn7Var;
                    }
                }
                M0 = nd6.M0(2131742780, null);
                textView3.setText(M0);
                asb.X(textView3, i4, wqbVar);
                j.addView(textView3, dve.t(-2, -2, 49, 36, 16, 36, 28));
                FrameLayout frameLayout22 = new FrameLayout(context);
                j.addView(frameLayout22, dve.k(0.0f, -12.0f, 0.0f, -12.0f, -1, -2));
                kucVar = new kuc(context, R.drawable.wallet_card_qr, 46);
                kucVar.l(C);
                isAttachedToWindow = kucVar.isAttachedToWindow();
                i2 = op7.d4;
                if (isAttachedToWindow) {
                }
                textView = textView3;
                kucVar.W = i;
                kucVar.a0 = C;
                if (kucVar.isAttachedToWindow()) {
                    op7.f(i).b(kucVar, i2);
                }
                frameLayout22.addView(kucVar);
                TextView textView42 = new TextView(context);
                textView42.setTextSize(1, 14.0f);
                mk9.q(textView42, 17, null, 2131742781);
                asb.X(textView42, brb.z6, wqbVar);
                j.addView(textView42, dve.t(-2, -2, 49, 36, 16, 36, 28));
                LinearLayout linearLayout2 = new LinearLayout(context);
                linearLayout2.setOrientation(0);
                linearLayout2.setPadding(hm.L(16.0f), 0, hm.L(16.0f), 0);
                j.addView(linearLayout2, dve.k(0.0f, 0.0f, 0.0f, 16.0f, -1, -2));
                final c61 c61Var2 = new c61(wqbVar, context, true);
                c61Var2.setRoundRadius(24);
                c61Var2.e();
                c61Var2.setText(nd6.M0(2131742798, null));
                linearLayout2.addView(c61Var2, dve.m(1.0f, 0, 44, 0, 6, 0));
                final c61 i62 = yqb.i(24, wqbVar, context, true);
                i62.setText(nd6.M0(2131742783, null));
                linearLayout2.addView(i62, dve.m(1.0f, 0, 44, 6, 0, 0));
                final pn7 pn7Var2 = new pn7(context, j, wqbVar);
                pn7Var2.z0 = new l65(i62);
                final boolean z32 = z;
                final ms6 ms6Var2 = new ms6(z32, i62, C, tonconnectsession, n65Var, textView2, df0Var, textView);
                final u55 r22 = new kp7() { // from class: u55
                    @Override // kp7
                    public final void didReceivedNotification(int i7, int i8, Object[] objArr) {
                        if (!z32 && objArr.length > 1) {
                            Object obj = objArr[1];
                            if (obj instanceof TL_wallet.tonConnectSession) {
                                TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj;
                                if (tonconnectsession2.id == tonconnectsession.id) {
                                    n65Var.e = tonconnectsession2;
                                }
                            }
                        }
                        ms6Var2.run();
                    }
                };
                op7.f(i).a(r22, i2);
                ms6Var2.run();
                final boolean[] zArr2 = {false};
                final TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr32 = inputtonconnectoauthsessionArr;
                pn7Var2.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: v55
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        TL_wallet.inputTonConnectOauthSession inputtonconnectoauthsession;
                        op7.f(i).n(r22, op7.d4);
                        boolean[] zArr22 = zArr2;
                        if (zArr22[0]) {
                            return;
                        }
                        zArr22[0] = true;
                        if (!z32 || (inputtonconnectoauthsession = inputtonconnectoauthsessionArr32[0]) == null) {
                            runnable.run();
                        } else {
                            g65Var.a(inputtonconnectoauthsession);
                        }
                    }
                });
                pn7Var2.show();
                k.setOnClickListener(new w55(pn7Var2, (byte) 0));
                c61Var2.setOnClickListener(new sf3(i62, pn7Var2, (byte) 21));
                final TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr42 = inputtonconnectoauthsessionArr;
                i62.setOnClickListener(new View.OnClickListener() { // from class: x55
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        c cVar2 = C;
                        s65 s65Var = cVar2.g;
                        c61 c61Var22 = c61.this;
                        if (c61Var22.R) {
                            return;
                        }
                        c61Var22.setLoading(true);
                        c61 c61Var3 = c61Var2;
                        c61Var3.setEnabled(false);
                        ImageView imageView = k;
                        imageView.setEnabled(false);
                        g65 g65Var2 = new g65(c61Var22, c61Var3, imageView, pn7Var2, wqbVar, ms6Var2, (byte) 0);
                        if (!z32) {
                            s65Var.getClass();
                            hm.c3(new wf4((Object) s65Var, (Object) n65Var, (Object) g65Var2, (byte) 19));
                            return;
                        }
                        String x = cVar2.x();
                        byte[] D = cVar2.D();
                        byte[] bArr = D == null ? null : (byte[]) D.clone();
                        wf2 wf2Var = new wf2((Object) inputtonconnectoauthsessionArr42, (Object) g65Var2, (byte) 24);
                        s65Var.getClass();
                        TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest2 = tL_urlAuthResultRequest;
                        if (!tL_urlAuthResultRequest2.request_wallet || tL_urlAuthResultRequest2.bot == null || TextUtils.isEmpty(tL_urlAuthResultRequest2.domain) || !TLObject.hasFlag(tL_urlAuthResultRequest2.flags, 512) || !TLObject.hasFlag(tL_urlAuthResultRequest2.flags, 1024) || TextUtils.isEmpty(tL_urlAuthResultRequest2.tc_client_id) || x == null || bArr == null) {
                            wf2Var.a(null, "Missing wallet login request data");
                            return;
                        }
                        try {
                            JSONArray put = new JSONArray().put(new JSONObject().put("name", "ton_addr")).put(new JSONObject().put("name", "ton_proof").put("payload", "tc-login:" + tL_urlAuthResultRequest2.bot.id + ":" + tL_urlAuthResultRequest2.tc_client_id + ":" + tL_urlAuthResultRequest2.tc_session_id));
                            TL_wallet.tonConnectCreateSession tonconnectcreatesession = new TL_wallet.tonConnectCreateSession();
                            tonconnectcreatesession.dapp_client_id = tL_urlAuthResultRequest2.tc_client_id;
                            tonconnectcreatesession.manifest_url = b10.k(new StringBuilder("https://"), tL_urlAuthResultRequest2.domain, "/tonconnect-manifest.json");
                            s65Var.f.sendRequestTyped(tonconnectcreatesession, new lc((byte) 0), new s55(s65Var, (Object) wf2Var, (TLObject) tL_urlAuthResultRequest2, x, bArr, (Object) put, (byte) 2));
                        } catch (JSONException e) {
                            wf2Var.a(null, s65.h("prepare OAuth request", e));
                        }
                    }
                });
                return pn7Var2;
            }
        }
        z = z2;
        inputtonconnectoauthsessionArr = inputtonconnectoauthsessionArr2;
        frameLayout.addView(df0Var, dve.d(76, 76.0f, 49, 0.0f, 32.0f, 0.0f, 0.0f));
        j.addView(frameLayout, dve.o(-1, -2));
        TextView textView22 = new TextView(context);
        textView22.setTypeface(hm.o());
        textView22.setTextSize(1, 20.0f);
        textView22.setGravity(17);
        if (z) {
        }
        asb.X(textView22, i4, wqbVar);
        j.addView(textView22, dve.t(-2, -2, 49, 36, 16, 36, 0));
        if (!z) {
        }
        if (!TextUtils.isEmpty(J0)) {
        }
        TextView textView32 = new TextView(context);
        textView32.setTextSize(1, 14.0f);
        textView32.setGravity(17);
        if (!z) {
        }
        M0 = nd6.M0(2131742780, null);
        textView32.setText(M0);
        asb.X(textView32, i4, wqbVar);
        j.addView(textView32, dve.t(-2, -2, 49, 36, 16, 36, 28));
        FrameLayout frameLayout222 = new FrameLayout(context);
        j.addView(frameLayout222, dve.k(0.0f, -12.0f, 0.0f, -12.0f, -1, -2));
        kucVar = new kuc(context, R.drawable.wallet_card_qr, 46);
        kucVar.l(C);
        isAttachedToWindow = kucVar.isAttachedToWindow();
        i2 = op7.d4;
        if (isAttachedToWindow) {
        }
        textView = textView32;
        kucVar.W = i;
        kucVar.a0 = C;
        if (kucVar.isAttachedToWindow()) {
        }
        frameLayout222.addView(kucVar);
        TextView textView422 = new TextView(context);
        textView422.setTextSize(1, 14.0f);
        mk9.q(textView422, 17, null, 2131742781);
        asb.X(textView422, brb.z6, wqbVar);
        j.addView(textView422, dve.t(-2, -2, 49, 36, 16, 36, 28));
        LinearLayout linearLayout22 = new LinearLayout(context);
        linearLayout22.setOrientation(0);
        linearLayout22.setPadding(hm.L(16.0f), 0, hm.L(16.0f), 0);
        j.addView(linearLayout22, dve.k(0.0f, 0.0f, 0.0f, 16.0f, -1, -2));
        final c61 c61Var22 = new c61(wqbVar, context, true);
        c61Var22.setRoundRadius(24);
        c61Var22.e();
        c61Var22.setText(nd6.M0(2131742798, null));
        linearLayout22.addView(c61Var22, dve.m(1.0f, 0, 44, 0, 6, 0));
        final c61 i622 = yqb.i(24, wqbVar, context, true);
        i622.setText(nd6.M0(2131742783, null));
        linearLayout22.addView(i622, dve.m(1.0f, 0, 44, 6, 0, 0));
        final pn7 pn7Var22 = new pn7(context, j, wqbVar);
        pn7Var22.z0 = new l65(i622);
        final boolean z322 = z;
        final ms6 ms6Var22 = new ms6(z322, i622, C, tonconnectsession, n65Var, textView22, df0Var, textView);
        final u55 r222 = new kp7() { // from class: u55
            @Override // kp7
            public final void didReceivedNotification(int i7, int i8, Object[] objArr) {
                if (!z322 && objArr.length > 1) {
                    Object obj = objArr[1];
                    if (obj instanceof TL_wallet.tonConnectSession) {
                        TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj;
                        if (tonconnectsession2.id == tonconnectsession.id) {
                            n65Var.e = tonconnectsession2;
                        }
                    }
                }
                ms6Var22.run();
            }
        };
        op7.f(i).a(r222, i2);
        ms6Var22.run();
        final boolean[] zArr22 = {false};
        final TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr322 = inputtonconnectoauthsessionArr;
        pn7Var22.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: v55
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                TL_wallet.inputTonConnectOauthSession inputtonconnectoauthsession;
                op7.f(i).n(r222, op7.d4);
                boolean[] zArr222 = zArr22;
                if (zArr222[0]) {
                    return;
                }
                zArr222[0] = true;
                if (!z322 || (inputtonconnectoauthsession = inputtonconnectoauthsessionArr322[0]) == null) {
                    runnable.run();
                } else {
                    g65Var.a(inputtonconnectoauthsession);
                }
            }
        });
        pn7Var22.show();
        k.setOnClickListener(new w55(pn7Var22, (byte) 0));
        c61Var22.setOnClickListener(new sf3(i622, pn7Var22, (byte) 21));
        final TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr422 = inputtonconnectoauthsessionArr;
        i622.setOnClickListener(new View.OnClickListener() { // from class: x55
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                c cVar2 = C;
                s65 s65Var = cVar2.g;
                c61 c61Var222 = c61.this;
                if (c61Var222.R) {
                    return;
                }
                c61Var222.setLoading(true);
                c61 c61Var3 = c61Var22;
                c61Var3.setEnabled(false);
                ImageView imageView = k;
                imageView.setEnabled(false);
                g65 g65Var2 = new g65(c61Var222, c61Var3, imageView, pn7Var22, wqbVar, ms6Var22, (byte) 0);
                if (!z322) {
                    s65Var.getClass();
                    hm.c3(new wf4((Object) s65Var, (Object) n65Var, (Object) g65Var2, (byte) 19));
                    return;
                }
                String x = cVar2.x();
                byte[] D = cVar2.D();
                byte[] bArr = D == null ? null : (byte[]) D.clone();
                wf2 wf2Var = new wf2((Object) inputtonconnectoauthsessionArr422, (Object) g65Var2, (byte) 24);
                s65Var.getClass();
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest2 = tL_urlAuthResultRequest;
                if (!tL_urlAuthResultRequest2.request_wallet || tL_urlAuthResultRequest2.bot == null || TextUtils.isEmpty(tL_urlAuthResultRequest2.domain) || !TLObject.hasFlag(tL_urlAuthResultRequest2.flags, 512) || !TLObject.hasFlag(tL_urlAuthResultRequest2.flags, 1024) || TextUtils.isEmpty(tL_urlAuthResultRequest2.tc_client_id) || x == null || bArr == null) {
                    wf2Var.a(null, "Missing wallet login request data");
                    return;
                }
                try {
                    JSONArray put = new JSONArray().put(new JSONObject().put("name", "ton_addr")).put(new JSONObject().put("name", "ton_proof").put("payload", "tc-login:" + tL_urlAuthResultRequest2.bot.id + ":" + tL_urlAuthResultRequest2.tc_client_id + ":" + tL_urlAuthResultRequest2.tc_session_id));
                    TL_wallet.tonConnectCreateSession tonconnectcreatesession = new TL_wallet.tonConnectCreateSession();
                    tonconnectcreatesession.dapp_client_id = tL_urlAuthResultRequest2.tc_client_id;
                    tonconnectcreatesession.manifest_url = b10.k(new StringBuilder("https://"), tL_urlAuthResultRequest2.domain, "/tonconnect-manifest.json");
                    s65Var.f.sendRequestTyped(tonconnectcreatesession, new lc((byte) 0), new s55(s65Var, (Object) wf2Var, (TLObject) tL_urlAuthResultRequest2, x, bArr, (Object) put, (byte) 2));
                } catch (JSONException e) {
                    wf2Var.a(null, s65.h("prepare OAuth request", e));
                }
            }
        });
        return pn7Var22;
    }

    public static LinearLayout F(Context context, String str, wqb wqbVar) {
        LinearLayout j = mk9.j(context, 1);
        int L = hm.L(16.0f);
        int i = brb.d6;
        ShapeDrawable b0 = brb.b0(L, brb.v0(i, wqbVar));
        wrb M = asb.M(i);
        j.setBackground(b0);
        asb.j(j, b0, M, null, wqbVar);
        fh5 fh5Var = new fh5(context, wqbVar);
        fh5Var.setText(str);
        j.addView(fh5Var, dve.o(-1, -2));
        return j;
    }

    public static void G(String str, JSONObject jSONObject) {
        H(str, jSONObject);
        switch (x(TeXSymbolParser.TYPE_ATTR, jSONObject)) {
            case "binary":
                String x = x("bytes", jSONObject);
                if (!x.matches("[A-Za-z0-9+/]*={0,2}") || !Base64.encodeToString(Base64.decode(x, 2), 2).replace("=", "").equals(x.replace("=", ""))) {
                    no5.i("Invalid base64 data");
                    break;
                }
                break;
            case "cell":
                x("schema", jSONObject);
                if (!WalletEngine2.isValidCellBoc(x("cell", jSONObject))) {
                    no5.i("Invalid data cell");
                    break;
                }
                break;
            case "text":
                x("text", jSONObject);
                break;
            default:
                no5.i("Unknown signing data type");
                break;
        }
    }

    public static void H(String str, JSONObject jSONObject) {
        if (jSONObject.has("network") && !"-239".equals(x("network", jSONObject))) {
            no5.i("Wrong network");
        } else {
            if (!jSONObject.has("from") || WalletEngine2.sameTonConnectAddress(x("from", jSONObject), str)) {
                return;
            }
            no5.i("Wrong signer");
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
            no5.i("Invalid or expired transaction");
            return;
        }
        if (jSONObject.has("items")) {
            no5.i("Structured transactions are not supported");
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
            q65 q65Var = new q65(jSONArray.getJSONObject(i2));
            long j2 = q65Var.e;
            long j3 = j + j2;
            if (!((j2 ^ j) < 0) && !((j ^ j3) >= 0)) {
                throw new ArithmeticException();
            }
            arrayList.add(q65Var);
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
        do2 do2Var = new do2(R.drawable.wallet_gram_small, 2);
        do2Var.d = false;
        do2Var.c(hm.L(16.0f));
        spannableStringBuilder.setSpan(do2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    public static LinearLayout b(Context context, CharSequence charSequence, CharSequence charSequence2, SpannableStringBuilder spannableStringBuilder, String str, wqb wqbVar) {
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setPadding(hm.L(12.0f), hm.L(5.0f), hm.L(12.0f), hm.L(5.0f));
        ImageView imageView = new ImageView(context);
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TL_BR, new int[]{-14899731, -15431455});
        gradientDrawable.setShape(1);
        imageView.setBackground(gradientDrawable);
        imageView.setImageResource(R.drawable.mini_gram_24);
        imageView.setPadding(hm.L(7.0f), hm.L(7.0f), hm.L(7.0f), hm.L(7.0f));
        linearLayout.addView(imageView, dve.q(46, 46, 0.0f, 16, 0, 0, 12, 0));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(48);
        TextView textView = new TextView(context);
        um8.v(textView, 1, 16.0f);
        int i = brb.G6;
        asb.X(textView, i, wqbVar);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        textView.setText(charSequence);
        LinearLayout.LayoutParams o = dve.o(-1, -2);
        o.weight = 0.0f;
        linearLayout2.addView(textView, o);
        if (!TextUtils.isEmpty(charSequence2)) {
            TextView textView2 = new TextView(context);
            textView2.setTextSize(1, 14.0f);
            asb.X(textView2, brb.z6, wqbVar);
            textView2.setSingleLine(true);
            textView2.setEllipsize(TextUtils.TruncateAt.END);
            textView2.setText(charSequence2);
            linearLayout2.addView(textView2, dve.k(0.0f, 3.0f, 0.0f, 0.0f, -1, -2));
        }
        if (!TextUtils.isEmpty(str)) {
            TextView textView3 = new TextView(context);
            s57 s57Var = new s57(0, false, false, null);
            s57Var.x = false;
            s57Var.w = Integer.valueOf(brb.v0(brb.am, wqbVar));
            textView3.setBackground(s57Var);
            textView3.setPadding(hm.L(19.0f), hm.L(9.0f), hm.L(15.0f), hm.L(8.0f));
            textView3.setTextSize(1, 15.0f);
            asb.X(textView3, i, wqbVar);
            textView3.setMaxLines(2);
            textView3.setText(str);
            linearLayout2.addView(textView3, dve.k(0.0f, 6.0f, 0.0f, 0.0f, -2, -2));
        }
        linearLayout.addView(linearLayout2, dve.p(0, -2, 1.0f, 16));
        if (!TextUtils.isEmpty(spannableStringBuilder)) {
            TextView textView4 = new TextView(context);
            textView4.setTypeface(hm.o());
            textView4.setTextSize(1, 14.0f);
            textView4.setGravity(21);
            textView4.setText(spannableStringBuilder);
            if (spannableStringBuilder.toString().startsWith("+")) {
                i = brb.lk;
            }
            asb.X(textView4, i, wqbVar);
            linearLayout.addView(textView4, dve.q(-2, -2, 0.0f, 16, 8, 0, 0, 0));
        }
        return linearLayout;
    }

    public static JSONObject f(v45 v45Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, byte[] bArr2, int i) {
        if (tonconnectsession.client_id == null) {
            no5.i("Missing registered session key");
            return null;
        }
        JSONObject jSONObject = new JSONObject(WalletEngine2.tonConnectCrypto(v45Var, tonconnectsession, str, bArr, new JSONObject().put("decrypt", Base64.encodeToString(bArr2, 2))).getString("plaintext"));
        Object obj = jSONObject.get("id");
        if (!(obj instanceof String) || !((String) obj).matches("[\\x20-\\x7e]{1,100}")) {
            no5.i("Request ID must contain 1–100 printable ASCII characters");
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

    public static TextView g(Context context, String str, wqb wqbVar) {
        TextView textView = new TextView(context);
        um8.v(textView, 1, 14.0f);
        asb.X(textView, brb.Fi, wqbVar);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) str);
        textView.setText(spannableStringBuilder);
        return textView;
    }

    public static String h(String str, Exception exc) {
        fd4.e("[gram-wallet] TON Connect ".concat(str), exc);
        String message = exc.getMessage();
        return (message == null || message.isEmpty()) ? exc.getClass().getSimpleName() : message;
    }

    public static SpannableStringBuilder j(long j) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        SpannableString spannableString = new SpannableString("GRAM");
        spannableString.setSpan(new do2(R.drawable.wallet_gram_large, 0), 0, spannableString.length(), 33);
        spannableStringBuilder.append((CharSequence) spannableString).append((CharSequence) " ");
        spannableStringBuilder.append((CharSequence) c.s(-j, true)).append((CharSequence) " ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) nd6.M0(2131749255, null));
        spannableStringBuilder.setSpan(new ForegroundColorSpan(-9577217), length, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    public static String k(long j, long j2) {
        StringBuilder o = um8.o(j, "tonconnect_reply.", ".");
        o.append(j2);
        return o.toString();
    }

    public static void m(String str, String str2) {
        if (str2 != null) {
            fd4.d("[gram-wallet] TON Connect " + str + ": " + str2);
        }
    }

    public static String n(String str) {
        URI create = URI.create(str);
        if ("https".equalsIgnoreCase(create.getScheme()) && create.getHost() != null) {
            return create.getHost().toLowerCase(Locale.ROOT);
        }
        no5.i("Manifest URL must use HTTPS and include a host");
        return null;
    }

    public static void q(Context context, int i, long j, int i2, wqb wqbVar, u76 u76Var) {
        c C = c.C(i);
        s65 s65Var = C.g;
        y55 y55Var = new y55(context, i, C, wqbVar, u76Var);
        if (s65Var.h || s65Var.g != null) {
            y55Var.a(null, "A TON Connect request is already open");
            return;
        }
        String string = ye7.t1(s65Var.a).Y3.getString(k(j, i2), null);
        if (string == null) {
            s65Var.h = true;
            s65Var.b.A0(new u97((Object) s65Var, j, (Object) y55Var, i2, (byte) 6));
            return;
        }
        s65Var.h = true;
        i45 i45Var = new i45(s65Var, y55Var, (byte) 3);
        try {
            s65Var.E(j, i2, new JSONObject(string), i45Var);
        } catch (Exception e) {
            i45Var.a(h("restore response", e));
        }
    }

    public static p65 r(v45 v45Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, String str2, String str3, String str4, TL_wallet.tonConnectChallenge tonconnectchallenge, int i) {
        JSONObject jSONObject = new JSONObject(str2);
        if (!str3.equals(jSONObject.getString("manifestUrl"))) {
            no5.i("Manifest URL changed");
            return null;
        }
        String n = n(str3);
        TL_wallet.tonConnectManifest tonconnectmanifest = tonconnectsession.manifest;
        if (tonconnectmanifest != null && n.equals(n(tonconnectmanifest.url))) {
            return s(v45Var, tonconnectsession, str, bArr, jSONObject.getJSONArray("items"), n, str4, tonconnectchallenge, i);
        }
        no5.i("Manifest domain does not match the connection request");
        return null;
    }

    public static p65 s(v45 v45Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, JSONArray jSONArray, String str2, String str3, TL_wallet.tonConnectChallenge tonconnectchallenge, int i) {
        JSONObject jSONObject;
        String str4;
        int i2;
        String str5;
        String str6;
        v45 v45Var2 = v45Var;
        JSONArray jSONArray2 = jSONArray;
        if (jSONArray2.length() == 0) {
            no5.i("Empty connect request");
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
                    no5.i("Missing ton_addr item");
                    return null;
                }
                if (tonconnectchallenge != null) {
                    put.put("challenge", Base64.encodeToString(tonconnectchallenge.challenge, 2));
                }
                JSONObject jSONObject2 = WalletEngine2.tonConnectCrypto(v45Var2, tonconnectsession, str, bArr, put);
                if (tonconnectchallenge == null) {
                    return new p65(jSONObject2);
                }
                if (tonconnectchallenge.event_id < 0) {
                    no5.i("Invalid connect event ID");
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
                        JSONObject jSONObject4 = WalletEngine2.tonConnectCrypto(v45Var2, tonconnectsession, str, bArr, new JSONObject().put("proofDomain", str2).put("proofPayload", string2).put("timestamp", i));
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
                    v45Var2 = v45Var;
                    jSONArray2 = jSONArray;
                    str9 = str4;
                    str7 = str5;
                    str8 = str6;
                    jSONObject2 = jSONObject;
                }
                JSONObject jSONObject5 = jSONObject2;
                JSONObject put2 = new JSONObject().put("event", "connect").put("id", tonconnectchallenge.event_id).put("payload", new JSONObject().put("items", jSONArray3).put("device", new JSONObject().put("platform", "android").put("appName", "telegram").put("appVersion", f21.c).put("maxProtocolVersion", 2).put("features", new JSONArray().put(new JSONObject().put("name", "SendTransaction").put("maxMessages", op7.d4)).put(new JSONObject().put("name", "SignMessage").put("maxMessages", op7.d4)).put(new JSONObject().put("name", "SignData").put("types", new JSONArray().put("text").put("binary").put("cell"))))));
                if (str3 != null) {
                    put2.put("response", new JSONObject().put("error", new JSONObject().put("code", 400).put("message", "Embedded request is not supported")));
                }
                JSONObject jSONObject6 = WalletEngine2.tonConnectCrypto(v45Var, tonconnectsession, str, bArr, new JSONObject().put("encrypt", put2));
                jSONObject6.put("challengeAnswer", jSONObject5.getString("challengeAnswer"));
                p65 p65Var = new p65(jSONObject6);
                p65Var.d = walletownershipproof;
                return p65Var;
            }
            JSONObject jSONObject7 = jSONArray2.getJSONObject(i3);
            int i5 = i3;
            if (!hashSet.add(jSONObject7.getString("name"))) {
                no5.i("Duplicate connect item");
                return null;
            }
            if ("ton_addr".equals(jSONObject7.getString("name")) && jSONObject7.has("network") && !"-239".equals(jSONObject7.getString("network"))) {
                no5.i("Requested network does not match the wallet network");
                return null;
            }
            if ("ton_proof".equals(jSONObject7.getString("name"))) {
                if (str2.replaceFirst("\\.$", "").equals("telegram.org")) {
                    no5.i("The telegram.org proof domain is reserved for wallet import");
                    return null;
                }
                jSONObject7.getString("payload");
            }
            i3 = i5 + 1;
        }
    }

    public static p65 t(v45 v45Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, long j) {
        if (j < 0 || tonconnectsession.client_id == null) {
            no5.i("Invalid disconnect session or event ID");
            return null;
        }
        return new p65(WalletEngine2.tonConnectCrypto(v45Var, tonconnectsession, str, bArr, new JSONObject().put("encrypt", new JSONObject().put("event", "disconnect").put("id", j).put("payload", new JSONObject()))));
    }

    public static TextView v(Context context, CharSequence charSequence, int i, wqb wqbVar) {
        TextView textView = new TextView(context);
        textView.setText(charSequence);
        textView.setTextSize(1, i);
        asb.X(textView, brb.G6, wqbVar);
        textView.setGravity(17);
        return textView;
    }

    public static boolean w(n65 n65Var) {
        if (n65Var != null) {
            try {
                JSONArray jSONArray = new JSONObject(n65Var.a).getJSONArray("items");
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
        no5.i(str.concat(" must be a string"));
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
        StringBuilder p = um8.p("[gram-wallet] TON Connect ", str, ": ");
        p.append(tL_error == null ? "" : mk9.l(new StringBuilder("code="), tL_error.code, " "));
        p.append(str2);
        fd4.d(p.toString());
        return str2;
    }

    public final boolean A(o65 o65Var) {
        if (o65Var.q) {
            return false;
        }
        String str = o65Var.h;
        c cVar = this.b;
        return Objects.equals(str, cVar.x()) && Arrays.equals(o65Var.g, cVar.D());
    }

    public final void B(o65 o65Var, v45 v45Var, rfc rfcVar) {
        WalletEngine2 walletEngine2 = this.b.b;
        if (walletEngine2 != null) {
            boolean A = A(o65Var);
            int i = o65Var.b;
            TL_wallet.tonConnectSession tonconnectsession = o65Var.a;
            if (A && !i(o65Var)) {
                String string = ye7.t1(this.a).Y3.getString(k(tonconnectsession.id, i).concat(".transfer"), null);
                if (string == null) {
                    walletEngine2.prepareTonConnectTransfer(v45Var, o65Var.f, "ton-connect:" + tonconnectsession.id + ":" + i, new nv0((Object) this, (Object) o65Var, (Object) v45Var, (Object) rfcVar, (byte) 9));
                    return;
                }
                try {
                    JSONObject jSONObject = new JSONObject(string);
                    TL_wallet.sendTransfer sendtransfer = new TL_wallet.sendTransfer();
                    sendtransfer.user_id = new TLRPC.TL_inputUserEmpty();
                    sendtransfer.data_normal = Base64.decode(jSONObject.getString("boc"), 2);
                    sendtransfer.random_id = jSONObject.getLong("randomId");
                    this.f.sendRequestTyped(sendtransfer, new lc((byte) 0), new pn1(this, rfcVar, o65Var, v45Var, sendtransfer, (byte) 6));
                    return;
                } catch (Exception e) {
                    rfcVar.a(h("restore transfer", e));
                    return;
                }
            }
        }
        y(o65Var, v45Var, null, 0, "Wallet unavailable or request expired", rfcVar);
    }

    public final void E(long j, int i, JSONObject jSONObject, rfc rfcVar) {
        TL_wallet.tonConnectSubmitResponse tonconnectsubmitresponse = new TL_wallet.tonConnectSubmitResponse();
        tonconnectsubmitresponse.session_id = j;
        tonconnectsubmitresponse.msg_id = i;
        tonconnectsubmitresponse.trace_id = jSONObject.optString("traceId", null);
        tonconnectsubmitresponse.body = Base64.decode(jSONObject.optString("body"), 2);
        this.f.sendRequestTyped(tonconnectsubmitresponse, new lc((byte) 0), new nh(this, rfcVar, jSONObject, j, i));
    }

    public final boolean c(n65 n65Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr) {
        TL_wallet.tonConnectManifest tonconnectmanifest;
        TL_wallet.tonConnectSession tonconnectsession2 = n65Var.e;
        if (tonconnectsession2.closed || tonconnectsession2.closing || tonconnectsession2.manifest_error != null || (tonconnectmanifest = tonconnectsession2.manifest) == null || !Objects.equals(tonconnectmanifest.url, tonconnectsession.manifest.url) || !Objects.equals(n65Var.e.manifest.name, tonconnectsession.manifest.name)) {
            return false;
        }
        TLRPC.WebDocument webDocument = n65Var.e.manifest.icon;
        TLRPC.WebDocument webDocument2 = tonconnectsession.manifest.icon;
        if ((webDocument != webDocument2 && (webDocument == null || webDocument2 == null || !Objects.equals(webDocument.url, webDocument2.url))) || !Arrays.equals(n65Var.e.nonce, tonconnectsession.nonce)) {
            return false;
        }
        c cVar = this.b;
        return str.equals(cVar.x()) && Arrays.equals(bArr, cVar.D());
    }

    public final void d(int i, long j, rfc rfcVar) {
        long j2 = i;
        ye7.t1(this.a).Y3.edit().remove(k(j, j2)).remove(k(j, j2).concat(".transfer")).apply();
        o65 o65Var = this.g;
        if (o65Var != null && o65Var.a.id == j && o65Var.b == i) {
            o65Var.n = true;
        }
        rfcVar.a(null);
    }

    public final void e(o65 o65Var, boolean z, rfc rfcVar) {
        boolean z2 = o65Var.m;
        TL_wallet.tonConnectSession tonconnectsession = o65Var.a;
        if (z2) {
            return;
        }
        if (o65Var.n || i(o65Var) || !A(o65Var) || !(z || o65Var.l >= 0 || "disconnect".equals(o65Var.e) || o65Var.p)) {
            rfcVar.a("Request expired, was processed, or the wallet changed");
            return;
        }
        o65Var.m = true;
        gu guVar = new gu(this, o65Var, rfcVar, (byte) 22);
        String string = ye7.t1(this.a).Y3.getString(k(tonconnectsession.id, o65Var.b), null);
        if (string == null) {
            this.b.E(true, false, false, new g45(this, guVar, o65Var, z, (byte) 1));
            return;
        }
        try {
            try {
                E(tonconnectsession.id, o65Var.b, new JSONObject(string), guVar);
            } catch (Exception e) {
                e = e;
                guVar = guVar;
                guVar.a(h("restore response", e));
            }
        } catch (Exception e2) {
            e = e2;
        }
    }

    public final boolean i(o65 o65Var) {
        long currentTime = this.f.getCurrentTime();
        if (o65Var.c <= currentTime) {
            return true;
        }
        r65 r65Var = o65Var.f;
        if (r65Var == null) {
            return false;
        }
        long j = r65Var.a;
        return j != 0 && j <= currentTime;
    }

    public final /* synthetic */ void l(TL_wallet.tonConnectSession tonconnectsession, String str, p72 p72Var) {
        if (this.c.remove(Long.valueOf(tonconnectsession.id))) {
            if (str == null) {
                Collection.-EL.removeIf(this.d, new t55(tonconnectsession, (byte) 1));
                this.b.T();
            }
            p72Var.a(str);
        }
    }

    public final void o(int i, long j) {
        o65 o65Var = this.g;
        if (o65Var == null || o65Var.a.id != j || o65Var.b != i || o65Var.m) {
            return;
        }
        o65Var.n = true;
        Runnable runnable = o65Var.r;
        if (runnable != null) {
            runnable.run();
        }
    }

    public final void p(TL_wallet.tonConnectSession tonconnectsession) {
        TL_wallet.tonConnectManifest tonconnectmanifest;
        TL_wallet.tonConnectManifest tonconnectmanifest2;
        TLRPC.WebDocument webDocument;
        TLRPC.WebDocument webDocument2;
        t55 t55Var = new t55(tonconnectsession, (byte) 0);
        ArrayList arrayList = this.d;
        Collection.-EL.removeIf(arrayList, t55Var);
        if (!tonconnectsession.closed) {
            arrayList.add(tonconnectsession);
        }
        o65 o65Var = this.g;
        if (o65Var != null) {
            TL_wallet.tonConnectSession tonconnectsession2 = o65Var.a;
            if (tonconnectsession2.id == tonconnectsession.id && (tonconnectsession.closed || tonconnectsession.closing || !Objects.equals(tonconnectsession.client_id, tonconnectsession2.client_id) || !Arrays.equals(tonconnectsession.nonce, tonconnectsession2.nonce) || (tonconnectmanifest = tonconnectsession.manifest) == null || (tonconnectmanifest2 = tonconnectsession2.manifest) == null || !Objects.equals(tonconnectmanifest.url, tonconnectmanifest2.url) || !Objects.equals(tonconnectsession.manifest.name, tonconnectsession2.manifest.name) || ((webDocument = tonconnectsession.manifest.icon) != (webDocument2 = tonconnectsession2.manifest.icon) && (webDocument == null || webDocument2 == null || !Objects.equals(webDocument.url, webDocument2.url))))) {
                o65Var.q = true;
                o(o65Var.b, tonconnectsession.id);
            }
        }
        op7.f(this.a).k(op7.d4, this.b, tonconnectsession);
    }

    public final void u(o65 o65Var) {
        o65Var.r = null;
        if (o65Var.m || this.g != o65Var) {
            return;
        }
        this.g = null;
    }

    public final void y(o65 o65Var, v45 v45Var, Object obj, int i, String str, rfc rfcVar) {
        Utilities.e.c(new ru((Object) this, (Object) o65Var, i, obj, (Object) str, (Object) v45Var, (Object) rfcVar, (byte) 6));
    }
}
