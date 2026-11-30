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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class a75 {
    public final int a;
    public final c b;
    public final HashSet c = new HashSet();
    public final ArrayList d = new ArrayList();
    public int e;
    public final ConnectionsManager f;
    public w65 g;
    public boolean h;

    public a75(c cVar) {
        this.e = -1;
        int i = cVar.a;
        this.a = i;
        this.b = cVar;
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
        this.f = connectionsManager;
        if (this.e >= 0) {
            return;
        }
        this.e = connectionsManager.sendRequestTyped(new TL_wallet.tonConnectGetSessions(), new ic((byte) 0), new iv4((Object) this, (byte) 8));
    }

    public static String C(String str) {
        if (TextUtils.isEmpty(str)) {
            return xd6.M0(2131742536, null);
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
    /* JADX WARN: Type inference failed for: r2v27, types: [c65, hq7] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static wn7 D(Context context, final int i, final v65 v65Var, final TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest, final trb trbVar, final o65 o65Var, final Runnable runnable) {
        TLRPC.WebDocument webDocument;
        boolean z;
        TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr;
        String K0;
        String M0;
        lvc lvcVar;
        boolean isAttachedToWindow;
        int i2;
        TextView textView;
        c cVar;
        final c D = c.D(i);
        boolean z2 = tL_urlAuthResultRequest != null;
        final TL_wallet.tonConnectSession tonconnectsession = z2 ? null : v65Var.e;
        TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr2 = {null};
        LinearLayout i3 = jl9.i(context, 1);
        FrameLayout frameLayout = new FrameLayout(context);
        final ImageView k = se4.k(context, R.drawable.ic_ab_close);
        k.setScaleType(ImageView.ScaleType.CENTER);
        int i4 = xrb.i6;
        hf0 f0 = xrb.f0(xrb.v0(i4, trbVar), 1, -1);
        rsb M = vsb.M(i4);
        k.setBackground(f0);
        vsb.j(k, f0, null, M, trbVar);
        int i5 = xrb.G6;
        vsb.s(k, i5, trbVar, PorterDuff.Mode.SRC_IN);
        c3f.a(k);
        frameLayout.addView(k, rwe.d(48, 48.0f, 51, 4.0f, 0.0f, 0.0f, 0.0f));
        de0 de0Var = new de0(context);
        de0Var.setRoundRadius(hl.M(38.0f));
        if (z2) {
            rb0 rb0Var = new rb0((trb) null);
            rb0Var.q(tL_urlAuthResultRequest.bot);
            de0Var.g(tL_urlAuthResultRequest.bot, rb0Var);
        } else {
            TL_wallet.tonConnectManifest tonconnectmanifest = tonconnectsession.manifest;
            if (tonconnectmanifest != null && (webDocument = tonconnectmanifest.icon) != null) {
                z = z2;
                inputtonconnectoauthsessionArr = inputtonconnectoauthsessionArr2;
                de0Var.q(mp5.p(y1d.c(webDocument)), "76_76", null, tonconnectsession.manifest);
                frameLayout.addView(de0Var, rwe.d(76, 76.0f, 49, 0.0f, 32.0f, 0.0f, 0.0f));
                i3.addView(frameLayout, rwe.o(-1, -2));
                TextView textView2 = new TextView(context);
                textView2.setTypeface(hl.o());
                textView2.setTextSize(1, 20.0f);
                textView2.setGravity(17);
                if (z) {
                    TL_wallet.tonConnectManifest tonconnectmanifest2 = tonconnectsession.manifest;
                    if (tonconnectmanifest2 != null) {
                        textView2.setText(xd6.V(null, null, 2131742803, tonconnectmanifest2.name));
                    } else {
                        textView2.setText(xd6.M0(2131742802, null));
                    }
                } else {
                    textView2.setText(xd6.V(null, null, 2131742803, jfc.r(tL_urlAuthResultRequest.bot)));
                }
                vsb.X(textView2, i5, trbVar);
                i3.addView(textView2, rwe.t(-2, -2, 49, 36, 16, 36, 0));
                K0 = !z ? tL_urlAuthResultRequest.domain : hl.K0(v65Var.b, false);
                if (!TextUtils.isEmpty(K0)) {
                    i3.addView(g(context, K0, trbVar), rwe.t(-2, -2, 49, 36, 6, 36, 0));
                }
                TextView textView3 = new TextView(context);
                textView3.setTextSize(1, 14.0f);
                textView3.setGravity(17);
                if (!z) {
                    D.g.getClass();
                    if (!w(v65Var)) {
                        M0 = xd6.M0(2131742806, null);
                        textView3.setText(M0);
                        vsb.X(textView3, i5, trbVar);
                        i3.addView(textView3, rwe.t(-2, -2, 49, 36, 16, 36, 28));
                        FrameLayout frameLayout2 = new FrameLayout(context);
                        i3.addView(frameLayout2, rwe.k(0.0f, -12.0f, 0.0f, -12.0f, -1, -2));
                        lvcVar = new lvc(context, R.drawable.wallet_card_qr, 46);
                        lvcVar.l(D);
                        isAttachedToWindow = lvcVar.isAttachedToWindow();
                        i2 = lq7.c4;
                        if (isAttachedToWindow || (cVar = lvcVar.a0) == null) {
                            textView = textView3;
                        } else {
                            textView = textView3;
                            int i6 = lvcVar.W;
                            if (i6 != i || cVar != D) {
                                lq7.f(i6).n(lvcVar, i2);
                            }
                        }
                        lvcVar.W = i;
                        lvcVar.a0 = D;
                        if (lvcVar.isAttachedToWindow() && lvcVar.a0 != null) {
                            lq7.f(i).b(lvcVar, i2);
                        }
                        frameLayout2.addView(lvcVar);
                        TextView textView4 = new TextView(context);
                        textView4.setTextSize(1, 14.0f);
                        jl9.p(textView4, 17, null, 2131742805);
                        vsb.X(textView4, xrb.z6, trbVar);
                        i3.addView(textView4, rwe.t(-2, -2, 49, 36, 16, 36, 28));
                        LinearLayout linearLayout = new LinearLayout(context);
                        linearLayout.setOrientation(0);
                        linearLayout.setPadding(hl.M(16.0f), 0, hl.M(16.0f), 0);
                        i3.addView(linearLayout, rwe.k(0.0f, 0.0f, 0.0f, 16.0f, -1, -2));
                        final d51 d51Var = new d51(trbVar, context, true);
                        d51Var.setRoundRadius(24);
                        d51Var.e();
                        d51Var.setText(xd6.M0(2131742822, null));
                        linearLayout.addView(d51Var, rwe.m(1.0f, 0, 44, 0, 6, 0));
                        final d51 i7 = irb.i(24, trbVar, context, true);
                        i7.setText(xd6.M0(2131742807, null));
                        linearLayout.addView(i7, rwe.m(1.0f, 0, 44, 6, 0, 0));
                        final wn7 wn7Var = new wn7(context, i3, trbVar);
                        wn7Var.z0 = new t65(i7);
                        final boolean z3 = z;
                        final us6 us6Var = new us6(z3, i7, D, tonconnectsession, v65Var, textView2, de0Var, textView);
                        final ?? r2 = new hq7() { // from class: c65
                            @Override // hq7
                            public final void didReceivedNotification(int i8, int i9, Object[] objArr) {
                                if (!z3 && objArr.length > 1) {
                                    Object obj = objArr[1];
                                    if (obj instanceof TL_wallet.tonConnectSession) {
                                        TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj;
                                        if (tonconnectsession2.id == tonconnectsession.id) {
                                            v65Var.e = tonconnectsession2;
                                        }
                                    }
                                }
                                us6Var.run();
                            }
                        };
                        lq7.f(i).a(r2, i2);
                        us6Var.run();
                        final boolean[] zArr = {false};
                        final TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr3 = inputtonconnectoauthsessionArr;
                        wn7Var.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: d65
                            @Override // android.content.DialogInterface.OnDismissListener
                            public final void onDismiss(DialogInterface dialogInterface) {
                                TL_wallet.inputTonConnectOauthSession inputtonconnectoauthsession;
                                lq7.f(i).n(r2, lq7.c4);
                                boolean[] zArr2 = zArr;
                                if (zArr2[0]) {
                                    return;
                                }
                                zArr2[0] = true;
                                if (!z3 || (inputtonconnectoauthsession = inputtonconnectoauthsessionArr3[0]) == null) {
                                    runnable.run();
                                } else {
                                    o65Var.a(inputtonconnectoauthsession);
                                }
                            }
                        });
                        wn7Var.show();
                        k.setOnClickListener(new e65(wn7Var, (byte) 0));
                        d51Var.setOnClickListener(new ve3(i7, wn7Var, (byte) 21));
                        final TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr4 = inputtonconnectoauthsessionArr;
                        i7.setOnClickListener(new View.OnClickListener() { // from class: f65
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                c cVar2 = D;
                                a75 a75Var = cVar2.g;
                                d51 d51Var2 = d51.this;
                                if (d51Var2.R) {
                                    return;
                                }
                                d51Var2.setLoading(true);
                                d51 d51Var3 = d51Var;
                                d51Var3.setEnabled(false);
                                ImageView imageView = k;
                                imageView.setEnabled(false);
                                o65 o65Var2 = new o65(d51Var2, d51Var3, imageView, wn7Var, trbVar, us6Var, (byte) 0);
                                if (!z3) {
                                    a75Var.getClass();
                                    hl.d3(new uf4((Object) a75Var, (Object) v65Var, (Object) o65Var2, (byte) 19));
                                    return;
                                }
                                String y = cVar2.y();
                                byte[] E = cVar2.E();
                                byte[] bArr = E == null ? null : (byte[]) E.clone();
                                af2 af2Var = new af2((Object) inputtonconnectoauthsessionArr4, (Object) o65Var2, (byte) 22);
                                a75Var.getClass();
                                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest2 = tL_urlAuthResultRequest;
                                if (!tL_urlAuthResultRequest2.request_wallet || tL_urlAuthResultRequest2.bot == null || TextUtils.isEmpty(tL_urlAuthResultRequest2.domain) || !TLObject.hasFlag(tL_urlAuthResultRequest2.flags, 512) || !TLObject.hasFlag(tL_urlAuthResultRequest2.flags, 1024) || TextUtils.isEmpty(tL_urlAuthResultRequest2.tc_client_id) || y == null || bArr == null) {
                                    af2Var.a(null, "Missing wallet login request data");
                                    return;
                                }
                                try {
                                    JSONArray put = new JSONArray().put(new JSONObject().put("name", "ton_addr")).put(new JSONObject().put("name", "ton_proof").put("payload", "tc-login:" + tL_urlAuthResultRequest2.bot.id + ":" + tL_urlAuthResultRequest2.tc_client_id + ":" + tL_urlAuthResultRequest2.tc_session_id));
                                    TL_wallet.tonConnectCreateSession tonconnectcreatesession = new TL_wallet.tonConnectCreateSession();
                                    tonconnectcreatesession.dapp_client_id = tL_urlAuthResultRequest2.tc_client_id;
                                    tonconnectcreatesession.manifest_url = b00.k(new StringBuilder("https://"), tL_urlAuthResultRequest2.domain, "/tonconnect-manifest.json");
                                    a75Var.f.sendRequestTyped(tonconnectcreatesession, new ic((byte) 0), new a65(a75Var, (Object) af2Var, (TLObject) tL_urlAuthResultRequest2, y, bArr, (Object) put, (byte) 2));
                                } catch (JSONException e) {
                                    af2Var.a(null, a75.h("prepare OAuth request", e));
                                }
                            }
                        });
                        return wn7Var;
                    }
                }
                M0 = xd6.M0(2131742804, null);
                textView3.setText(M0);
                vsb.X(textView3, i5, trbVar);
                i3.addView(textView3, rwe.t(-2, -2, 49, 36, 16, 36, 28));
                FrameLayout frameLayout22 = new FrameLayout(context);
                i3.addView(frameLayout22, rwe.k(0.0f, -12.0f, 0.0f, -12.0f, -1, -2));
                lvcVar = new lvc(context, R.drawable.wallet_card_qr, 46);
                lvcVar.l(D);
                isAttachedToWindow = lvcVar.isAttachedToWindow();
                i2 = lq7.c4;
                if (isAttachedToWindow) {
                }
                textView = textView3;
                lvcVar.W = i;
                lvcVar.a0 = D;
                if (lvcVar.isAttachedToWindow()) {
                    lq7.f(i).b(lvcVar, i2);
                }
                frameLayout22.addView(lvcVar);
                TextView textView42 = new TextView(context);
                textView42.setTextSize(1, 14.0f);
                jl9.p(textView42, 17, null, 2131742805);
                vsb.X(textView42, xrb.z6, trbVar);
                i3.addView(textView42, rwe.t(-2, -2, 49, 36, 16, 36, 28));
                LinearLayout linearLayout2 = new LinearLayout(context);
                linearLayout2.setOrientation(0);
                linearLayout2.setPadding(hl.M(16.0f), 0, hl.M(16.0f), 0);
                i3.addView(linearLayout2, rwe.k(0.0f, 0.0f, 0.0f, 16.0f, -1, -2));
                final d51 d51Var2 = new d51(trbVar, context, true);
                d51Var2.setRoundRadius(24);
                d51Var2.e();
                d51Var2.setText(xd6.M0(2131742822, null));
                linearLayout2.addView(d51Var2, rwe.m(1.0f, 0, 44, 0, 6, 0));
                final d51 i72 = irb.i(24, trbVar, context, true);
                i72.setText(xd6.M0(2131742807, null));
                linearLayout2.addView(i72, rwe.m(1.0f, 0, 44, 6, 0, 0));
                final wn7 wn7Var2 = new wn7(context, i3, trbVar);
                wn7Var2.z0 = new t65(i72);
                final boolean z32 = z;
                final us6 us6Var2 = new us6(z32, i72, D, tonconnectsession, v65Var, textView2, de0Var, textView);
                final c65 r22 = new hq7() { // from class: c65
                    @Override // hq7
                    public final void didReceivedNotification(int i8, int i9, Object[] objArr) {
                        if (!z32 && objArr.length > 1) {
                            Object obj = objArr[1];
                            if (obj instanceof TL_wallet.tonConnectSession) {
                                TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj;
                                if (tonconnectsession2.id == tonconnectsession.id) {
                                    v65Var.e = tonconnectsession2;
                                }
                            }
                        }
                        us6Var2.run();
                    }
                };
                lq7.f(i).a(r22, i2);
                us6Var2.run();
                final boolean[] zArr2 = {false};
                final TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr32 = inputtonconnectoauthsessionArr;
                wn7Var2.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: d65
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        TL_wallet.inputTonConnectOauthSession inputtonconnectoauthsession;
                        lq7.f(i).n(r22, lq7.c4);
                        boolean[] zArr22 = zArr2;
                        if (zArr22[0]) {
                            return;
                        }
                        zArr22[0] = true;
                        if (!z32 || (inputtonconnectoauthsession = inputtonconnectoauthsessionArr32[0]) == null) {
                            runnable.run();
                        } else {
                            o65Var.a(inputtonconnectoauthsession);
                        }
                    }
                });
                wn7Var2.show();
                k.setOnClickListener(new e65(wn7Var2, (byte) 0));
                d51Var2.setOnClickListener(new ve3(i72, wn7Var2, (byte) 21));
                final TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr42 = inputtonconnectoauthsessionArr;
                i72.setOnClickListener(new View.OnClickListener() { // from class: f65
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        c cVar2 = D;
                        a75 a75Var = cVar2.g;
                        d51 d51Var22 = d51.this;
                        if (d51Var22.R) {
                            return;
                        }
                        d51Var22.setLoading(true);
                        d51 d51Var3 = d51Var2;
                        d51Var3.setEnabled(false);
                        ImageView imageView = k;
                        imageView.setEnabled(false);
                        o65 o65Var2 = new o65(d51Var22, d51Var3, imageView, wn7Var2, trbVar, us6Var2, (byte) 0);
                        if (!z32) {
                            a75Var.getClass();
                            hl.d3(new uf4((Object) a75Var, (Object) v65Var, (Object) o65Var2, (byte) 19));
                            return;
                        }
                        String y = cVar2.y();
                        byte[] E = cVar2.E();
                        byte[] bArr = E == null ? null : (byte[]) E.clone();
                        af2 af2Var = new af2((Object) inputtonconnectoauthsessionArr42, (Object) o65Var2, (byte) 22);
                        a75Var.getClass();
                        TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest2 = tL_urlAuthResultRequest;
                        if (!tL_urlAuthResultRequest2.request_wallet || tL_urlAuthResultRequest2.bot == null || TextUtils.isEmpty(tL_urlAuthResultRequest2.domain) || !TLObject.hasFlag(tL_urlAuthResultRequest2.flags, 512) || !TLObject.hasFlag(tL_urlAuthResultRequest2.flags, 1024) || TextUtils.isEmpty(tL_urlAuthResultRequest2.tc_client_id) || y == null || bArr == null) {
                            af2Var.a(null, "Missing wallet login request data");
                            return;
                        }
                        try {
                            JSONArray put = new JSONArray().put(new JSONObject().put("name", "ton_addr")).put(new JSONObject().put("name", "ton_proof").put("payload", "tc-login:" + tL_urlAuthResultRequest2.bot.id + ":" + tL_urlAuthResultRequest2.tc_client_id + ":" + tL_urlAuthResultRequest2.tc_session_id));
                            TL_wallet.tonConnectCreateSession tonconnectcreatesession = new TL_wallet.tonConnectCreateSession();
                            tonconnectcreatesession.dapp_client_id = tL_urlAuthResultRequest2.tc_client_id;
                            tonconnectcreatesession.manifest_url = b00.k(new StringBuilder("https://"), tL_urlAuthResultRequest2.domain, "/tonconnect-manifest.json");
                            a75Var.f.sendRequestTyped(tonconnectcreatesession, new ic((byte) 0), new a65(a75Var, (Object) af2Var, (TLObject) tL_urlAuthResultRequest2, y, bArr, (Object) put, (byte) 2));
                        } catch (JSONException e) {
                            af2Var.a(null, a75.h("prepare OAuth request", e));
                        }
                    }
                });
                return wn7Var2;
            }
        }
        z = z2;
        inputtonconnectoauthsessionArr = inputtonconnectoauthsessionArr2;
        frameLayout.addView(de0Var, rwe.d(76, 76.0f, 49, 0.0f, 32.0f, 0.0f, 0.0f));
        i3.addView(frameLayout, rwe.o(-1, -2));
        TextView textView22 = new TextView(context);
        textView22.setTypeface(hl.o());
        textView22.setTextSize(1, 20.0f);
        textView22.setGravity(17);
        if (z) {
        }
        vsb.X(textView22, i5, trbVar);
        i3.addView(textView22, rwe.t(-2, -2, 49, 36, 16, 36, 0));
        if (!z) {
        }
        if (!TextUtils.isEmpty(K0)) {
        }
        TextView textView32 = new TextView(context);
        textView32.setTextSize(1, 14.0f);
        textView32.setGravity(17);
        if (!z) {
        }
        M0 = xd6.M0(2131742804, null);
        textView32.setText(M0);
        vsb.X(textView32, i5, trbVar);
        i3.addView(textView32, rwe.t(-2, -2, 49, 36, 16, 36, 28));
        FrameLayout frameLayout222 = new FrameLayout(context);
        i3.addView(frameLayout222, rwe.k(0.0f, -12.0f, 0.0f, -12.0f, -1, -2));
        lvcVar = new lvc(context, R.drawable.wallet_card_qr, 46);
        lvcVar.l(D);
        isAttachedToWindow = lvcVar.isAttachedToWindow();
        i2 = lq7.c4;
        if (isAttachedToWindow) {
        }
        textView = textView32;
        lvcVar.W = i;
        lvcVar.a0 = D;
        if (lvcVar.isAttachedToWindow()) {
        }
        frameLayout222.addView(lvcVar);
        TextView textView422 = new TextView(context);
        textView422.setTextSize(1, 14.0f);
        jl9.p(textView422, 17, null, 2131742805);
        vsb.X(textView422, xrb.z6, trbVar);
        i3.addView(textView422, rwe.t(-2, -2, 49, 36, 16, 36, 28));
        LinearLayout linearLayout22 = new LinearLayout(context);
        linearLayout22.setOrientation(0);
        linearLayout22.setPadding(hl.M(16.0f), 0, hl.M(16.0f), 0);
        i3.addView(linearLayout22, rwe.k(0.0f, 0.0f, 0.0f, 16.0f, -1, -2));
        final d51 d51Var22 = new d51(trbVar, context, true);
        d51Var22.setRoundRadius(24);
        d51Var22.e();
        d51Var22.setText(xd6.M0(2131742822, null));
        linearLayout22.addView(d51Var22, rwe.m(1.0f, 0, 44, 0, 6, 0));
        final d51 i722 = irb.i(24, trbVar, context, true);
        i722.setText(xd6.M0(2131742807, null));
        linearLayout22.addView(i722, rwe.m(1.0f, 0, 44, 6, 0, 0));
        final wn7 wn7Var22 = new wn7(context, i3, trbVar);
        wn7Var22.z0 = new t65(i722);
        final boolean z322 = z;
        final us6 us6Var22 = new us6(z322, i722, D, tonconnectsession, v65Var, textView22, de0Var, textView);
        final c65 r222 = new hq7() { // from class: c65
            @Override // hq7
            public final void didReceivedNotification(int i8, int i9, Object[] objArr) {
                if (!z322 && objArr.length > 1) {
                    Object obj = objArr[1];
                    if (obj instanceof TL_wallet.tonConnectSession) {
                        TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj;
                        if (tonconnectsession2.id == tonconnectsession.id) {
                            v65Var.e = tonconnectsession2;
                        }
                    }
                }
                us6Var22.run();
            }
        };
        lq7.f(i).a(r222, i2);
        us6Var22.run();
        final boolean[] zArr22 = {false};
        final TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr322 = inputtonconnectoauthsessionArr;
        wn7Var22.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: d65
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                TL_wallet.inputTonConnectOauthSession inputtonconnectoauthsession;
                lq7.f(i).n(r222, lq7.c4);
                boolean[] zArr222 = zArr22;
                if (zArr222[0]) {
                    return;
                }
                zArr222[0] = true;
                if (!z322 || (inputtonconnectoauthsession = inputtonconnectoauthsessionArr322[0]) == null) {
                    runnable.run();
                } else {
                    o65Var.a(inputtonconnectoauthsession);
                }
            }
        });
        wn7Var22.show();
        k.setOnClickListener(new e65(wn7Var22, (byte) 0));
        d51Var22.setOnClickListener(new ve3(i722, wn7Var22, (byte) 21));
        final TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr422 = inputtonconnectoauthsessionArr;
        i722.setOnClickListener(new View.OnClickListener() { // from class: f65
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                c cVar2 = D;
                a75 a75Var = cVar2.g;
                d51 d51Var222 = d51.this;
                if (d51Var222.R) {
                    return;
                }
                d51Var222.setLoading(true);
                d51 d51Var3 = d51Var22;
                d51Var3.setEnabled(false);
                ImageView imageView = k;
                imageView.setEnabled(false);
                o65 o65Var2 = new o65(d51Var222, d51Var3, imageView, wn7Var22, trbVar, us6Var22, (byte) 0);
                if (!z322) {
                    a75Var.getClass();
                    hl.d3(new uf4((Object) a75Var, (Object) v65Var, (Object) o65Var2, (byte) 19));
                    return;
                }
                String y = cVar2.y();
                byte[] E = cVar2.E();
                byte[] bArr = E == null ? null : (byte[]) E.clone();
                af2 af2Var = new af2((Object) inputtonconnectoauthsessionArr422, (Object) o65Var2, (byte) 22);
                a75Var.getClass();
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest2 = tL_urlAuthResultRequest;
                if (!tL_urlAuthResultRequest2.request_wallet || tL_urlAuthResultRequest2.bot == null || TextUtils.isEmpty(tL_urlAuthResultRequest2.domain) || !TLObject.hasFlag(tL_urlAuthResultRequest2.flags, 512) || !TLObject.hasFlag(tL_urlAuthResultRequest2.flags, 1024) || TextUtils.isEmpty(tL_urlAuthResultRequest2.tc_client_id) || y == null || bArr == null) {
                    af2Var.a(null, "Missing wallet login request data");
                    return;
                }
                try {
                    JSONArray put = new JSONArray().put(new JSONObject().put("name", "ton_addr")).put(new JSONObject().put("name", "ton_proof").put("payload", "tc-login:" + tL_urlAuthResultRequest2.bot.id + ":" + tL_urlAuthResultRequest2.tc_client_id + ":" + tL_urlAuthResultRequest2.tc_session_id));
                    TL_wallet.tonConnectCreateSession tonconnectcreatesession = new TL_wallet.tonConnectCreateSession();
                    tonconnectcreatesession.dapp_client_id = tL_urlAuthResultRequest2.tc_client_id;
                    tonconnectcreatesession.manifest_url = b00.k(new StringBuilder("https://"), tL_urlAuthResultRequest2.domain, "/tonconnect-manifest.json");
                    a75Var.f.sendRequestTyped(tonconnectcreatesession, new ic((byte) 0), new a65(a75Var, (Object) af2Var, (TLObject) tL_urlAuthResultRequest2, y, bArr, (Object) put, (byte) 2));
                } catch (JSONException e) {
                    af2Var.a(null, a75.h("prepare OAuth request", e));
                }
            }
        });
        return wn7Var22;
    }

    public static LinearLayout F(Context context, String str, trb trbVar) {
        LinearLayout i = jl9.i(context, 1);
        int M = hl.M(16.0f);
        int i2 = xrb.d6;
        ShapeDrawable b0 = xrb.b0(M, xrb.v0(i2, trbVar));
        rsb M2 = vsb.M(i2);
        i.setBackground(b0);
        vsb.j(i, b0, M2, null, trbVar);
        oh5 oh5Var = new oh5(context, trbVar);
        oh5Var.setText(str);
        i.addView(oh5Var, rwe.o(-1, -2));
        return i;
    }

    public static void G(String str, JSONObject jSONObject) {
        H(str, jSONObject);
        switch (x(TeXSymbolParser.TYPE_ATTR, jSONObject)) {
            case "binary":
                String x = x("bytes", jSONObject);
                if (!x.matches("[A-Za-z0-9+/]*={0,2}") || !Base64.encodeToString(Base64.decode(x, 2), 2).replace("=", "").equals(x.replace("=", ""))) {
                    wd6.i("Invalid base64 data");
                    break;
                }
                break;
            case "cell":
                x("schema", jSONObject);
                if (!WalletEngine2.isValidCellBoc(x("cell", jSONObject))) {
                    wd6.i("Invalid data cell");
                    break;
                }
                break;
            case "text":
                x("text", jSONObject);
                break;
            default:
                wd6.i("Unknown signing data type");
                break;
        }
    }

    public static void H(String str, JSONObject jSONObject) {
        if (jSONObject.has("network") && !"-239".equals(x("network", jSONObject))) {
            wd6.i("Wrong network");
        } else {
            if (!jSONObject.has("from") || WalletEngine2.sameTonConnectAddress(x("from", jSONObject), str)) {
                return;
            }
            wd6.i("Wrong signer");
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
            wd6.i("Invalid or expired transaction");
            return;
        }
        if (jSONObject.has("items")) {
            wd6.i("Structured transactions are not supported");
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
            y65 y65Var = new y65(jSONArray.getJSONObject(i2));
            long j2 = y65Var.e;
            long j3 = j + j2;
            if (!((j2 ^ j) < 0) && !((j ^ j3) >= 0)) {
                throw new ArithmeticException();
            }
            arrayList.add(y65Var);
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
        gn2 gn2Var = new gn2(R.drawable.wallet_gram_small, 2);
        gn2Var.d = false;
        gn2Var.c(hl.M(16.0f));
        spannableStringBuilder.setSpan(gn2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    public static LinearLayout b(Context context, CharSequence charSequence, CharSequence charSequence2, SpannableStringBuilder spannableStringBuilder, String str, trb trbVar) {
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setPadding(hl.M(12.0f), hl.M(5.0f), hl.M(12.0f), hl.M(5.0f));
        ImageView imageView = new ImageView(context);
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TL_BR, new int[]{-14899731, -15431455});
        gradientDrawable.setShape(1);
        imageView.setBackground(gradientDrawable);
        imageView.setImageResource(R.drawable.mini_gram_24);
        imageView.setPadding(hl.M(7.0f), hl.M(7.0f), hl.M(7.0f), hl.M(7.0f));
        linearLayout.addView(imageView, rwe.q(46, 46, 0.0f, 16, 0, 0, 12, 0));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(48);
        TextView textView = new TextView(context);
        tn8.v(textView, 1, 16.0f);
        int i = xrb.G6;
        vsb.X(textView, i, trbVar);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        textView.setText(charSequence);
        LinearLayout.LayoutParams o = rwe.o(-1, -2);
        o.weight = 0.0f;
        linearLayout2.addView(textView, o);
        if (!TextUtils.isEmpty(charSequence2)) {
            TextView textView2 = new TextView(context);
            textView2.setTextSize(1, 14.0f);
            vsb.X(textView2, xrb.z6, trbVar);
            textView2.setSingleLine(true);
            textView2.setEllipsize(TextUtils.TruncateAt.END);
            textView2.setText(charSequence2);
            linearLayout2.addView(textView2, rwe.k(0.0f, 3.0f, 0.0f, 0.0f, -1, -2));
        }
        if (!TextUtils.isEmpty(str)) {
            TextView textView3 = new TextView(context);
            a67 a67Var = new a67(0, false, false, null);
            a67Var.x = false;
            a67Var.w = Integer.valueOf(xrb.v0(xrb.am, trbVar));
            textView3.setBackground(a67Var);
            textView3.setPadding(hl.M(19.0f), hl.M(9.0f), hl.M(15.0f), hl.M(8.0f));
            textView3.setTextSize(1, 15.0f);
            vsb.X(textView3, i, trbVar);
            textView3.setMaxLines(2);
            textView3.setText(str);
            linearLayout2.addView(textView3, rwe.k(0.0f, 6.0f, 0.0f, 0.0f, -2, -2));
        }
        linearLayout.addView(linearLayout2, rwe.p(0, -2, 1.0f, 16));
        if (!TextUtils.isEmpty(spannableStringBuilder)) {
            TextView textView4 = new TextView(context);
            textView4.setTypeface(hl.o());
            textView4.setTextSize(1, 14.0f);
            textView4.setGravity(21);
            textView4.setText(spannableStringBuilder);
            if (spannableStringBuilder.toString().startsWith("+")) {
                i = xrb.lk;
            }
            vsb.X(textView4, i, trbVar);
            linearLayout.addView(textView4, rwe.q(-2, -2, 0.0f, 16, 8, 0, 0, 0));
        }
        return linearLayout;
    }

    public static JSONObject f(u45 u45Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, byte[] bArr2, int i) {
        if (tonconnectsession.client_id == null) {
            wd6.i("Missing registered session key");
            return null;
        }
        JSONObject jSONObject = new JSONObject(WalletEngine2.tonConnectCrypto(u45Var, tonconnectsession, str, bArr, new JSONObject().put("decrypt", Base64.encodeToString(bArr2, 2))).getString("plaintext"));
        Object obj = jSONObject.get("id");
        if (!(obj instanceof String) || !((String) obj).matches("[\\x20-\\x7e]{1,100}")) {
            wd6.i("Request ID must contain 1–100 printable ASCII characters");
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

    public static TextView g(Context context, String str, trb trbVar) {
        TextView textView = new TextView(context);
        tn8.v(textView, 1, 14.0f);
        vsb.X(textView, xrb.Fi, trbVar);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) str);
        textView.setText(spannableStringBuilder);
        return textView;
    }

    public static String h(String str, Exception exc) {
        ed4.e("[gram-wallet] TON Connect ".concat(str), exc);
        String message = exc.getMessage();
        return (message == null || message.isEmpty()) ? exc.getClass().getSimpleName() : message;
    }

    public static SpannableStringBuilder j(long j) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        SpannableString spannableString = new SpannableString("GRAM");
        spannableString.setSpan(new gn2(R.drawable.wallet_gram_large, 0), 0, spannableString.length(), 33);
        spannableStringBuilder.append((CharSequence) spannableString).append((CharSequence) " ");
        spannableStringBuilder.append((CharSequence) c.s(-j, true)).append((CharSequence) " ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) xd6.M0(2131749279, null));
        spannableStringBuilder.setSpan(new ForegroundColorSpan(-9577217), length, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    public static String k(long j, long j2) {
        StringBuilder o = tn8.o(j, "tonconnect_reply.", ".");
        o.append(j2);
        return o.toString();
    }

    public static void m(String str, String str2) {
        if (str2 != null) {
            ed4.d("[gram-wallet] TON Connect " + str + ": " + str2);
        }
    }

    public static String n(String str) {
        URI create = URI.create(str);
        if ("https".equalsIgnoreCase(create.getScheme()) && create.getHost() != null) {
            return create.getHost().toLowerCase(Locale.ROOT);
        }
        wd6.i("Manifest URL must use HTTPS and include a host");
        return null;
    }

    public static void q(Context context, int i, long j, int i2, trb trbVar, d86 d86Var) {
        c D = c.D(i);
        a75 a75Var = D.g;
        g65 g65Var = new g65(context, i, D, trbVar, d86Var);
        if (a75Var.h || a75Var.g != null) {
            g65Var.a(null, "A TON Connect request is already open");
            return;
        }
        String string = ef7.s1(a75Var.a).Y3.getString(k(j, i2), null);
        if (string == null) {
            a75Var.h = true;
            a75Var.b.D0(new aa7((Object) a75Var, j, (Object) g65Var, i2, (byte) 6));
            return;
        }
        a75Var.h = true;
        c55 c55Var = new c55(a75Var, g65Var, (byte) 3);
        try {
            a75Var.E(j, i2, new JSONObject(string), c55Var);
        } catch (Exception e) {
            c55Var.a(h("restore response", e));
        }
    }

    public static x65 r(u45 u45Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, String str2, String str3, String str4, TL_wallet.tonConnectChallenge tonconnectchallenge, int i) {
        JSONObject jSONObject = new JSONObject(str2);
        if (!str3.equals(jSONObject.getString("manifestUrl"))) {
            wd6.i("Manifest URL changed");
            return null;
        }
        String n = n(str3);
        TL_wallet.tonConnectManifest tonconnectmanifest = tonconnectsession.manifest;
        if (tonconnectmanifest != null && n.equals(n(tonconnectmanifest.url))) {
            return s(u45Var, tonconnectsession, str, bArr, jSONObject.getJSONArray("items"), n, str4, tonconnectchallenge, i);
        }
        wd6.i("Manifest domain does not match the connection request");
        return null;
    }

    public static x65 s(u45 u45Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, JSONArray jSONArray, String str2, String str3, TL_wallet.tonConnectChallenge tonconnectchallenge, int i) {
        JSONObject jSONObject;
        String str4;
        int i2;
        String str5;
        String str6;
        u45 u45Var2 = u45Var;
        JSONArray jSONArray2 = jSONArray;
        if (jSONArray2.length() == 0) {
            wd6.i("Empty connect request");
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
                    wd6.i("Missing ton_addr item");
                    return null;
                }
                if (tonconnectchallenge != null) {
                    put.put("challenge", Base64.encodeToString(tonconnectchallenge.challenge, 2));
                }
                JSONObject jSONObject2 = WalletEngine2.tonConnectCrypto(u45Var2, tonconnectsession, str, bArr, put);
                if (tonconnectchallenge == null) {
                    return new x65(jSONObject2);
                }
                if (tonconnectchallenge.event_id < 0) {
                    wd6.i("Invalid connect event ID");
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
                        JSONObject jSONObject4 = WalletEngine2.tonConnectCrypto(u45Var2, tonconnectsession, str, bArr, new JSONObject().put("proofDomain", str2).put("proofPayload", string2).put("timestamp", i));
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
                    u45Var2 = u45Var;
                    jSONArray2 = jSONArray;
                    str9 = str4;
                    str7 = str5;
                    str8 = str6;
                    jSONObject2 = jSONObject;
                }
                JSONObject jSONObject5 = jSONObject2;
                JSONObject put2 = new JSONObject().put("event", "connect").put("id", tonconnectchallenge.event_id).put("payload", new JSONObject().put("items", jSONArray3).put("device", new JSONObject().put("platform", "android").put("appName", "telegram").put("appVersion", g11.c).put("maxProtocolVersion", 2).put("features", new JSONArray().put(new JSONObject().put("name", "SendTransaction").put("maxMessages", lq7.d4)).put(new JSONObject().put("name", "SignMessage").put("maxMessages", lq7.d4)).put(new JSONObject().put("name", "SignData").put("types", new JSONArray().put("text").put("binary").put("cell"))))));
                if (str3 != null) {
                    put2.put("response", new JSONObject().put("error", new JSONObject().put("code", 400).put("message", "Embedded request is not supported")));
                }
                JSONObject jSONObject6 = WalletEngine2.tonConnectCrypto(u45Var, tonconnectsession, str, bArr, new JSONObject().put("encrypt", put2));
                jSONObject6.put("challengeAnswer", jSONObject5.getString("challengeAnswer"));
                x65 x65Var = new x65(jSONObject6);
                x65Var.d = walletownershipproof;
                return x65Var;
            }
            JSONObject jSONObject7 = jSONArray2.getJSONObject(i3);
            int i5 = i3;
            if (!hashSet.add(jSONObject7.getString("name"))) {
                wd6.i("Duplicate connect item");
                return null;
            }
            if ("ton_addr".equals(jSONObject7.getString("name")) && jSONObject7.has("network") && !"-239".equals(jSONObject7.getString("network"))) {
                wd6.i("Requested network does not match the wallet network");
                return null;
            }
            if ("ton_proof".equals(jSONObject7.getString("name"))) {
                if (str2.replaceFirst("\\.$", "").equals("telegram.org")) {
                    wd6.i("The telegram.org proof domain is reserved for wallet import");
                    return null;
                }
                jSONObject7.getString("payload");
            }
            i3 = i5 + 1;
        }
    }

    public static x65 t(u45 u45Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, long j) {
        if (j < 0 || tonconnectsession.client_id == null) {
            wd6.i("Invalid disconnect session or event ID");
            return null;
        }
        return new x65(WalletEngine2.tonConnectCrypto(u45Var, tonconnectsession, str, bArr, new JSONObject().put("encrypt", new JSONObject().put("event", "disconnect").put("id", j).put("payload", new JSONObject()))));
    }

    public static TextView v(Context context, CharSequence charSequence, int i, trb trbVar) {
        TextView textView = new TextView(context);
        textView.setText(charSequence);
        textView.setTextSize(1, i);
        vsb.X(textView, xrb.G6, trbVar);
        textView.setGravity(17);
        return textView;
    }

    public static boolean w(v65 v65Var) {
        if (v65Var != null) {
            try {
                JSONArray jSONArray = new JSONObject(v65Var.a).getJSONArray("items");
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
        wd6.i(str.concat(" must be a string"));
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
        StringBuilder p = tn8.p("[gram-wallet] TON Connect ", str, ": ");
        p.append(tL_error == null ? "" : jl9.k(new StringBuilder("code="), tL_error.code, " "));
        p.append(str2);
        ed4.d(p.toString());
        return str2;
    }

    public final boolean A(w65 w65Var) {
        if (w65Var.q) {
            return false;
        }
        String str = w65Var.h;
        c cVar = this.b;
        return Objects.equals(str, cVar.y()) && Arrays.equals(w65Var.g, cVar.E());
    }

    public final void B(w65 w65Var, u45 u45Var, ngc ngcVar) {
        WalletEngine2 walletEngine2 = this.b.b;
        if (walletEngine2 != null) {
            boolean A = A(w65Var);
            int i = w65Var.b;
            TL_wallet.tonConnectSession tonconnectsession = w65Var.a;
            if (A && !i(w65Var)) {
                String string = ef7.s1(this.a).Y3.getString(k(tonconnectsession.id, i).concat(".transfer"), null);
                if (string == null) {
                    walletEngine2.prepareTonConnectTransfer(u45Var, w65Var.f, "ton-connect:" + tonconnectsession.id + ":" + i, new nu0((Object) this, (Object) w65Var, (Object) u45Var, (Object) ngcVar, (byte) 9));
                    return;
                }
                try {
                    JSONObject jSONObject = new JSONObject(string);
                    TL_wallet.sendTransfer sendtransfer = new TL_wallet.sendTransfer();
                    sendtransfer.user_id = new TLRPC.TL_inputUserEmpty();
                    sendtransfer.data_normal = Base64.decode(jSONObject.getString("boc"), 2);
                    sendtransfer.random_id = jSONObject.getLong("randomId");
                    this.f.sendRequestTyped(sendtransfer, new ic((byte) 0), new rm1(this, ngcVar, w65Var, u45Var, sendtransfer, (byte) 6));
                    return;
                } catch (Exception e) {
                    ngcVar.a(h("restore transfer", e));
                    return;
                }
            }
        }
        y(w65Var, u45Var, null, 0, "Wallet unavailable or request expired", ngcVar);
    }

    public final void E(long j, int i, JSONObject jSONObject, ngc ngcVar) {
        TL_wallet.tonConnectSubmitResponse tonconnectsubmitresponse = new TL_wallet.tonConnectSubmitResponse();
        tonconnectsubmitresponse.session_id = j;
        tonconnectsubmitresponse.msg_id = i;
        tonconnectsubmitresponse.trace_id = jSONObject.optString("traceId", null);
        tonconnectsubmitresponse.body = Base64.decode(jSONObject.optString("body"), 2);
        this.f.sendRequestTyped(tonconnectsubmitresponse, new ic((byte) 0), new ng(this, ngcVar, jSONObject, j, i));
    }

    public final boolean c(v65 v65Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr) {
        TL_wallet.tonConnectManifest tonconnectmanifest;
        TL_wallet.tonConnectSession tonconnectsession2 = v65Var.e;
        if (tonconnectsession2.closed || tonconnectsession2.closing || tonconnectsession2.manifest_error != null || (tonconnectmanifest = tonconnectsession2.manifest) == null || !Objects.equals(tonconnectmanifest.url, tonconnectsession.manifest.url) || !Objects.equals(v65Var.e.manifest.name, tonconnectsession.manifest.name)) {
            return false;
        }
        TLRPC.WebDocument webDocument = v65Var.e.manifest.icon;
        TLRPC.WebDocument webDocument2 = tonconnectsession.manifest.icon;
        if ((webDocument != webDocument2 && (webDocument == null || webDocument2 == null || !Objects.equals(webDocument.url, webDocument2.url))) || !Arrays.equals(v65Var.e.nonce, tonconnectsession.nonce)) {
            return false;
        }
        c cVar = this.b;
        return str.equals(cVar.y()) && Arrays.equals(bArr, cVar.E());
    }

    public final void d(int i, long j, ngc ngcVar) {
        long j2 = i;
        ef7.s1(this.a).Y3.edit().remove(k(j, j2)).remove(k(j, j2).concat(".transfer")).apply();
        w65 w65Var = this.g;
        if (w65Var != null && w65Var.a.id == j && w65Var.b == i) {
            w65Var.n = true;
        }
        ngcVar.a(null);
    }

    public final void e(w65 w65Var, boolean z, ngc ngcVar) {
        boolean z2 = w65Var.m;
        TL_wallet.tonConnectSession tonconnectsession = w65Var.a;
        if (z2) {
            return;
        }
        if (w65Var.n || i(w65Var) || !A(w65Var) || !(z || w65Var.l >= 0 || "disconnect".equals(w65Var.e) || w65Var.p)) {
            ngcVar.a("Request expired, was processed, or the wallet changed");
            return;
        }
        w65Var.m = true;
        ft ftVar = new ft(this, w65Var, ngcVar, (byte) 23);
        String string = ef7.s1(this.a).Y3.getString(k(tonconnectsession.id, w65Var.b), null);
        if (string == null) {
            this.b.F(true, false, false, new g45(this, ftVar, w65Var, z, (byte) 1));
            return;
        }
        try {
            try {
                E(tonconnectsession.id, w65Var.b, new JSONObject(string), ftVar);
            } catch (Exception e) {
                e = e;
                ftVar = ftVar;
                ftVar.a(h("restore response", e));
            }
        } catch (Exception e2) {
            e = e2;
        }
    }

    public final boolean i(w65 w65Var) {
        long currentTime = this.f.getCurrentTime();
        if (w65Var.c <= currentTime) {
            return true;
        }
        z65 z65Var = w65Var.f;
        if (z65Var == null) {
            return false;
        }
        long j = z65Var.a;
        return j != 0 && j <= currentTime;
    }

    public final /* synthetic */ void l(TL_wallet.tonConnectSession tonconnectsession, String str, t62 t62Var) {
        if (this.c.remove(Long.valueOf(tonconnectsession.id))) {
            if (str == null) {
                Collection.-EL.removeIf(this.d, new b65(tonconnectsession, (byte) 1));
                this.b.W();
            }
            t62Var.a(str);
        }
    }

    public final void o(int i, long j) {
        w65 w65Var = this.g;
        if (w65Var == null || w65Var.a.id != j || w65Var.b != i || w65Var.m) {
            return;
        }
        w65Var.n = true;
        Runnable runnable = w65Var.r;
        if (runnable != null) {
            runnable.run();
        }
    }

    public final void p(TL_wallet.tonConnectSession tonconnectsession) {
        TL_wallet.tonConnectManifest tonconnectmanifest;
        TL_wallet.tonConnectManifest tonconnectmanifest2;
        TLRPC.WebDocument webDocument;
        TLRPC.WebDocument webDocument2;
        b65 b65Var = new b65(tonconnectsession, (byte) 0);
        ArrayList arrayList = this.d;
        Collection.-EL.removeIf(arrayList, b65Var);
        if (!tonconnectsession.closed) {
            arrayList.add(tonconnectsession);
        }
        w65 w65Var = this.g;
        if (w65Var != null) {
            TL_wallet.tonConnectSession tonconnectsession2 = w65Var.a;
            if (tonconnectsession2.id == tonconnectsession.id && (tonconnectsession.closed || tonconnectsession.closing || !Objects.equals(tonconnectsession.client_id, tonconnectsession2.client_id) || !Arrays.equals(tonconnectsession.nonce, tonconnectsession2.nonce) || (tonconnectmanifest = tonconnectsession.manifest) == null || (tonconnectmanifest2 = tonconnectsession2.manifest) == null || !Objects.equals(tonconnectmanifest.url, tonconnectmanifest2.url) || !Objects.equals(tonconnectsession.manifest.name, tonconnectsession2.manifest.name) || ((webDocument = tonconnectsession.manifest.icon) != (webDocument2 = tonconnectsession2.manifest.icon) && (webDocument == null || webDocument2 == null || !Objects.equals(webDocument.url, webDocument2.url))))) {
                w65Var.q = true;
                o(w65Var.b, tonconnectsession.id);
            }
        }
        lq7.f(this.a).k(lq7.c4, this.b, tonconnectsession);
    }

    public final void u(w65 w65Var) {
        w65Var.r = null;
        if (w65Var.m || this.g != w65Var) {
            return;
        }
        this.g = null;
    }

    public final void y(w65 w65Var, u45 u45Var, Object obj, int i, String str, ngc ngcVar) {
        Utilities.e.c(new rt((Object) this, (Object) w65Var, i, obj, (Object) str, (Object) u45Var, (Object) ngcVar, (byte) 6));
    }
}
