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
import org.telegram.tlgen.TLMethod_wallet_sendTransfer;
import org.telegram.tlgen.TLMethod_wallet_tonConnectCreateSession;
import org.telegram.tlgen.TLMethod_wallet_tonConnectGetSessions;
import org.telegram.tlgen.TLMethod_wallet_tonConnectSubmitResponse;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class bh5 {
    public final int a;
    public final c b;
    public final HashSet c = new HashSet();
    public final ArrayList d = new ArrayList();
    public int e;
    public final ConnectionsManager f;
    public xg5 g;
    public boolean h;

    public bh5(c cVar) {
        this.e = -1;
        int i = cVar.a;
        this.a = i;
        this.b = cVar;
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
        this.f = connectionsManager;
        if (this.e >= 0) {
            return;
        }
        this.e = connectionsManager.sendRequestTyped(new TLMethod_wallet_tonConnectGetSessions(), new oc((byte) 0), new m35((Object) this, (byte) 8));
    }

    public static String C(String str) {
        if (TextUtils.isEmpty(str)) {
            return uo6.M0(2131742332, null);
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
    /* JADX WARN: Type inference failed for: r2v28, types: [dg5, r28] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static az7 D(Context context, final int i, final wg5 wg5Var, final TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest, final z6c z6cVar, final pg5 pg5Var, final Runnable runnable) {
        TLRPC.WebDocument webDocument;
        boolean z;
        TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr;
        String L0;
        String M0;
        kdd kddVar;
        boolean isAttachedToWindow;
        int i2;
        TextView textView;
        c cVar;
        final c F = c.F(i);
        boolean z2 = tL_urlAuthResultRequest != null;
        final TL_wallet.tonConnectSession tonconnectsession = z2 ? null : wg5Var.e;
        TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr2 = {null};
        LinearLayout j = hd9.j(context, 1);
        FrameLayout frameLayout = new FrameLayout(context);
        final ImageView l = pl4.l(context, R.drawable.ic_ab_close);
        l.setScaleType(ImageView.ScaleType.CENTER);
        int i3 = d7c.c6;
        k3a d0 = d7c.d0(d7c.u0(i3, z6cVar), 1, -1);
        b8c M = f8c.M(i3);
        l.setBackground(d0);
        f8c.j(l, d0, null, M, z6cVar);
        int i4 = d7c.A6;
        f8c.s(l, i4, z6cVar, PorterDuff.Mode.SRC_IN);
        slf.a(l);
        frameLayout.addView(l, eff.d(48, 48.0f, 51, 4.0f, 0.0f, 0.0f, 0.0f));
        yg0 yg0Var = new yg0(context);
        yg0Var.setRoundRadius(cn.M(38.0f));
        if (z2) {
            le0 le0Var = new le0((z6c) null);
            le0Var.q(tL_urlAuthResultRequest.bot);
            yg0Var.g(tL_urlAuthResultRequest.bot, le0Var);
        } else {
            TL_wallet.tonConnectManifest tonconnectmanifest = tonconnectsession.manifest;
            if (tonconnectmanifest != null && (webDocument = tonconnectmanifest.icon) != null) {
                z = z2;
                inputtonconnectoauthsessionArr = inputtonconnectoauthsessionArr2;
                yg0Var.q(tz5.p(bkd.c(webDocument)), "76_76", null, tonconnectsession.manifest);
                frameLayout.addView(yg0Var, eff.d(76, 76.0f, 49, 0.0f, 32.0f, 0.0f, 0.0f));
                j.addView(frameLayout, eff.o(-1, -2));
                TextView textView2 = new TextView(context);
                textView2.setTypeface(cn.o());
                textView2.setTextSize(1, 20.0f);
                textView2.setGravity(17);
                if (z) {
                    TL_wallet.tonConnectManifest tonconnectmanifest2 = tonconnectsession.manifest;
                    if (tonconnectmanifest2 != null) {
                        textView2.setText(uo6.V(null, null, 2131742603, tonconnectmanifest2.name));
                    } else {
                        textView2.setText(uo6.M0(2131742602, null));
                    }
                } else {
                    textView2.setText(uo6.V(null, null, 2131742603, lvc.r(tL_urlAuthResultRequest.bot)));
                }
                f8c.X(textView2, i4, z6cVar);
                j.addView(textView2, eff.t(-2, -2, 49, 36, 16, 36, 0));
                L0 = !z ? tL_urlAuthResultRequest.domain : cn.L0(wg5Var.b, false);
                if (!TextUtils.isEmpty(L0)) {
                    j.addView(g(context, L0, z6cVar), eff.t(-2, -2, 49, 36, 6, 36, 0));
                }
                TextView textView3 = new TextView(context);
                textView3.setTextSize(1, 14.0f);
                textView3.setGravity(17);
                if (!z) {
                    F.g.getClass();
                    if (!w(wg5Var)) {
                        M0 = uo6.M0(2131742606, null);
                        textView3.setText(M0);
                        f8c.X(textView3, i4, z6cVar);
                        j.addView(textView3, eff.t(-2, -2, 49, 36, 16, 36, 28));
                        FrameLayout frameLayout2 = new FrameLayout(context);
                        j.addView(frameLayout2, eff.k(0.0f, -12.0f, 0.0f, -12.0f, -1, -2));
                        kddVar = new kdd(context, R.drawable.wallet_card_qr, 46);
                        kddVar.m(F);
                        isAttachedToWindow = kddVar.isAttachedToWindow();
                        i2 = v28.i4;
                        if (isAttachedToWindow || (cVar = kddVar.e0) == null) {
                            textView = textView3;
                        } else {
                            textView = textView3;
                            int i5 = kddVar.d0;
                            if (i5 != i || cVar != F) {
                                v28.f(i5).n(kddVar, i2);
                            }
                        }
                        kddVar.d0 = i;
                        kddVar.e0 = F;
                        if (kddVar.isAttachedToWindow() && kddVar.e0 != null) {
                            v28.f(i).b(kddVar, i2);
                        }
                        frameLayout2.addView(kddVar);
                        TextView textView4 = new TextView(context);
                        textView4.setTextSize(1, 14.0f);
                        hd9.p(textView4, 17, null, 2131742605);
                        f8c.X(textView4, d7c.t6, z6cVar);
                        j.addView(textView4, eff.t(-2, -2, 49, 36, 16, 36, 28));
                        LinearLayout linearLayout = new LinearLayout(context);
                        linearLayout.setOrientation(0);
                        linearLayout.setPadding(cn.M(16.0f), 0, cn.M(16.0f), 0);
                        j.addView(linearLayout, eff.k(0.0f, 0.0f, 0.0f, 16.0f, -1, -2));
                        final d81 d81Var = new d81(z6cVar, context, true);
                        d81Var.setRoundRadius(24);
                        d81Var.e();
                        d81Var.setText(uo6.M0(2131742623, null));
                        linearLayout.addView(d81Var, eff.m(1.0f, 0, 44, 0, 6, 0));
                        final d81 g = bxb.g(24, z6cVar, context, true);
                        g.setText(uo6.M0(2131742607, null));
                        linearLayout.addView(g, eff.m(1.0f, 0, 44, 6, 0, 0));
                        final az7 az7Var = new az7(context, j, z6cVar);
                        az7Var.A0 = new ug5(g);
                        final boolean z3 = z;
                        final j37 j37Var = new j37(z3, g, F, tonconnectsession, wg5Var, textView2, yg0Var, textView);
                        final ?? r2 = new r28() { // from class: dg5
                            @Override // r28
                            public final void didReceivedNotification(int i6, int i7, Object[] objArr) {
                                if (!z3 && objArr.length > 1) {
                                    Object obj = objArr[1];
                                    if (obj instanceof TL_wallet.tonConnectSession) {
                                        TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj;
                                        if (tonconnectsession2.id == tonconnectsession.id) {
                                            wg5Var.e = tonconnectsession2;
                                        }
                                    }
                                }
                                j37Var.run();
                            }
                        };
                        v28.f(i).a(r2, i2);
                        j37Var.run();
                        final boolean[] zArr = {false};
                        final TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr3 = inputtonconnectoauthsessionArr;
                        az7Var.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: eg5
                            @Override // android.content.DialogInterface.OnDismissListener
                            public final void onDismiss(DialogInterface dialogInterface) {
                                TL_wallet.inputTonConnectOauthSession inputtonconnectoauthsession;
                                v28.f(i).n(r2, v28.i4);
                                boolean[] zArr2 = zArr;
                                if (zArr2[0]) {
                                    return;
                                }
                                zArr2[0] = true;
                                if (!z3 || (inputtonconnectoauthsession = inputtonconnectoauthsessionArr3[0]) == null) {
                                    runnable.run();
                                } else {
                                    pg5Var.a(inputtonconnectoauthsession);
                                }
                            }
                        });
                        az7Var.show();
                        l.setOnClickListener(new fg5(az7Var, (byte) 0));
                        d81Var.setOnClickListener(new wk3(g, az7Var, (byte) 24));
                        final TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr4 = inputtonconnectoauthsessionArr;
                        g.setOnClickListener(new View.OnClickListener() { // from class: gg5
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                c cVar2 = F;
                                bh5 bh5Var = cVar2.g;
                                d81 d81Var2 = d81.this;
                                if (d81Var2.U) {
                                    return;
                                }
                                d81Var2.setLoading(true);
                                d81 d81Var3 = d81Var;
                                d81Var3.setEnabled(false);
                                ImageView imageView = l;
                                imageView.setEnabled(false);
                                pg5 pg5Var2 = new pg5(d81Var2, d81Var3, imageView, az7Var, z6cVar, j37Var, (byte) 0);
                                if (!z3) {
                                    bh5Var.getClass();
                                    cn.g3(new on4((Object) bh5Var, (Object) wg5Var, (Object) pg5Var2, (byte) 18));
                                    return;
                                }
                                String A = cVar2.A();
                                byte[] G = cVar2.G();
                                byte[] bArr = G == null ? null : (byte[]) G.clone();
                                cj2 cj2Var = new cj2((Object) inputtonconnectoauthsessionArr4, (Object) pg5Var2, (byte) 23);
                                bh5Var.getClass();
                                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest2 = tL_urlAuthResultRequest;
                                if (!tL_urlAuthResultRequest2.request_wallet || tL_urlAuthResultRequest2.bot == null || TextUtils.isEmpty(tL_urlAuthResultRequest2.domain) || !TLObject.hasFlag(tL_urlAuthResultRequest2.flags, 512) || !TLObject.hasFlag(tL_urlAuthResultRequest2.flags, 1024) || TextUtils.isEmpty(tL_urlAuthResultRequest2.tc_client_id) || A == null || bArr == null) {
                                    cj2Var.a(null, "Missing wallet login request data");
                                    return;
                                }
                                try {
                                    JSONArray put = new JSONArray().put(new JSONObject().put("name", "ton_addr")).put(new JSONObject().put("name", "ton_proof").put("payload", "tc-login:" + tL_urlAuthResultRequest2.bot.id + ":" + tL_urlAuthResultRequest2.tc_client_id + ":" + tL_urlAuthResultRequest2.tc_session_id));
                                    TLMethod_wallet_tonConnectCreateSession tLMethod_wallet_tonConnectCreateSession = new TLMethod_wallet_tonConnectCreateSession();
                                    tLMethod_wallet_tonConnectCreateSession.dapp_client_id = tL_urlAuthResultRequest2.tc_client_id;
                                    tLMethod_wallet_tonConnectCreateSession.manifest_url = y50.k(new StringBuilder("https://"), tL_urlAuthResultRequest2.domain, "/tonconnect-manifest.json");
                                    bh5Var.f.sendRequestTyped(tLMethod_wallet_tonConnectCreateSession, new oc((byte) 0), new bg5(bh5Var, (Object) cj2Var, (TLObject) tL_urlAuthResultRequest2, A, bArr, (Object) put, (byte) 2));
                                } catch (JSONException e) {
                                    cj2Var.a(null, bh5.h("prepare OAuth request", e));
                                }
                            }
                        });
                        return az7Var;
                    }
                }
                M0 = uo6.M0(2131742604, null);
                textView3.setText(M0);
                f8c.X(textView3, i4, z6cVar);
                j.addView(textView3, eff.t(-2, -2, 49, 36, 16, 36, 28));
                FrameLayout frameLayout22 = new FrameLayout(context);
                j.addView(frameLayout22, eff.k(0.0f, -12.0f, 0.0f, -12.0f, -1, -2));
                kddVar = new kdd(context, R.drawable.wallet_card_qr, 46);
                kddVar.m(F);
                isAttachedToWindow = kddVar.isAttachedToWindow();
                i2 = v28.i4;
                if (isAttachedToWindow) {
                }
                textView = textView3;
                kddVar.d0 = i;
                kddVar.e0 = F;
                if (kddVar.isAttachedToWindow()) {
                    v28.f(i).b(kddVar, i2);
                }
                frameLayout22.addView(kddVar);
                TextView textView42 = new TextView(context);
                textView42.setTextSize(1, 14.0f);
                hd9.p(textView42, 17, null, 2131742605);
                f8c.X(textView42, d7c.t6, z6cVar);
                j.addView(textView42, eff.t(-2, -2, 49, 36, 16, 36, 28));
                LinearLayout linearLayout2 = new LinearLayout(context);
                linearLayout2.setOrientation(0);
                linearLayout2.setPadding(cn.M(16.0f), 0, cn.M(16.0f), 0);
                j.addView(linearLayout2, eff.k(0.0f, 0.0f, 0.0f, 16.0f, -1, -2));
                final d81 d81Var2 = new d81(z6cVar, context, true);
                d81Var2.setRoundRadius(24);
                d81Var2.e();
                d81Var2.setText(uo6.M0(2131742623, null));
                linearLayout2.addView(d81Var2, eff.m(1.0f, 0, 44, 0, 6, 0));
                final d81 g2 = bxb.g(24, z6cVar, context, true);
                g2.setText(uo6.M0(2131742607, null));
                linearLayout2.addView(g2, eff.m(1.0f, 0, 44, 6, 0, 0));
                final az7 az7Var2 = new az7(context, j, z6cVar);
                az7Var2.A0 = new ug5(g2);
                final boolean z32 = z;
                final j37 j37Var2 = new j37(z32, g2, F, tonconnectsession, wg5Var, textView2, yg0Var, textView);
                final dg5 r22 = new r28() { // from class: dg5
                    @Override // r28
                    public final void didReceivedNotification(int i6, int i7, Object[] objArr) {
                        if (!z32 && objArr.length > 1) {
                            Object obj = objArr[1];
                            if (obj instanceof TL_wallet.tonConnectSession) {
                                TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj;
                                if (tonconnectsession2.id == tonconnectsession.id) {
                                    wg5Var.e = tonconnectsession2;
                                }
                            }
                        }
                        j37Var2.run();
                    }
                };
                v28.f(i).a(r22, i2);
                j37Var2.run();
                final boolean[] zArr2 = {false};
                final TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr32 = inputtonconnectoauthsessionArr;
                az7Var2.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: eg5
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        TL_wallet.inputTonConnectOauthSession inputtonconnectoauthsession;
                        v28.f(i).n(r22, v28.i4);
                        boolean[] zArr22 = zArr2;
                        if (zArr22[0]) {
                            return;
                        }
                        zArr22[0] = true;
                        if (!z32 || (inputtonconnectoauthsession = inputtonconnectoauthsessionArr32[0]) == null) {
                            runnable.run();
                        } else {
                            pg5Var.a(inputtonconnectoauthsession);
                        }
                    }
                });
                az7Var2.show();
                l.setOnClickListener(new fg5(az7Var2, (byte) 0));
                d81Var2.setOnClickListener(new wk3(g2, az7Var2, (byte) 24));
                final TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr42 = inputtonconnectoauthsessionArr;
                g2.setOnClickListener(new View.OnClickListener() { // from class: gg5
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        c cVar2 = F;
                        bh5 bh5Var = cVar2.g;
                        d81 d81Var22 = d81.this;
                        if (d81Var22.U) {
                            return;
                        }
                        d81Var22.setLoading(true);
                        d81 d81Var3 = d81Var2;
                        d81Var3.setEnabled(false);
                        ImageView imageView = l;
                        imageView.setEnabled(false);
                        pg5 pg5Var2 = new pg5(d81Var22, d81Var3, imageView, az7Var2, z6cVar, j37Var2, (byte) 0);
                        if (!z32) {
                            bh5Var.getClass();
                            cn.g3(new on4((Object) bh5Var, (Object) wg5Var, (Object) pg5Var2, (byte) 18));
                            return;
                        }
                        String A = cVar2.A();
                        byte[] G = cVar2.G();
                        byte[] bArr = G == null ? null : (byte[]) G.clone();
                        cj2 cj2Var = new cj2((Object) inputtonconnectoauthsessionArr42, (Object) pg5Var2, (byte) 23);
                        bh5Var.getClass();
                        TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest2 = tL_urlAuthResultRequest;
                        if (!tL_urlAuthResultRequest2.request_wallet || tL_urlAuthResultRequest2.bot == null || TextUtils.isEmpty(tL_urlAuthResultRequest2.domain) || !TLObject.hasFlag(tL_urlAuthResultRequest2.flags, 512) || !TLObject.hasFlag(tL_urlAuthResultRequest2.flags, 1024) || TextUtils.isEmpty(tL_urlAuthResultRequest2.tc_client_id) || A == null || bArr == null) {
                            cj2Var.a(null, "Missing wallet login request data");
                            return;
                        }
                        try {
                            JSONArray put = new JSONArray().put(new JSONObject().put("name", "ton_addr")).put(new JSONObject().put("name", "ton_proof").put("payload", "tc-login:" + tL_urlAuthResultRequest2.bot.id + ":" + tL_urlAuthResultRequest2.tc_client_id + ":" + tL_urlAuthResultRequest2.tc_session_id));
                            TLMethod_wallet_tonConnectCreateSession tLMethod_wallet_tonConnectCreateSession = new TLMethod_wallet_tonConnectCreateSession();
                            tLMethod_wallet_tonConnectCreateSession.dapp_client_id = tL_urlAuthResultRequest2.tc_client_id;
                            tLMethod_wallet_tonConnectCreateSession.manifest_url = y50.k(new StringBuilder("https://"), tL_urlAuthResultRequest2.domain, "/tonconnect-manifest.json");
                            bh5Var.f.sendRequestTyped(tLMethod_wallet_tonConnectCreateSession, new oc((byte) 0), new bg5(bh5Var, (Object) cj2Var, (TLObject) tL_urlAuthResultRequest2, A, bArr, (Object) put, (byte) 2));
                        } catch (JSONException e) {
                            cj2Var.a(null, bh5.h("prepare OAuth request", e));
                        }
                    }
                });
                return az7Var2;
            }
        }
        z = z2;
        inputtonconnectoauthsessionArr = inputtonconnectoauthsessionArr2;
        frameLayout.addView(yg0Var, eff.d(76, 76.0f, 49, 0.0f, 32.0f, 0.0f, 0.0f));
        j.addView(frameLayout, eff.o(-1, -2));
        TextView textView22 = new TextView(context);
        textView22.setTypeface(cn.o());
        textView22.setTextSize(1, 20.0f);
        textView22.setGravity(17);
        if (z) {
        }
        f8c.X(textView22, i4, z6cVar);
        j.addView(textView22, eff.t(-2, -2, 49, 36, 16, 36, 0));
        if (!z) {
        }
        if (!TextUtils.isEmpty(L0)) {
        }
        TextView textView32 = new TextView(context);
        textView32.setTextSize(1, 14.0f);
        textView32.setGravity(17);
        if (!z) {
        }
        M0 = uo6.M0(2131742604, null);
        textView32.setText(M0);
        f8c.X(textView32, i4, z6cVar);
        j.addView(textView32, eff.t(-2, -2, 49, 36, 16, 36, 28));
        FrameLayout frameLayout222 = new FrameLayout(context);
        j.addView(frameLayout222, eff.k(0.0f, -12.0f, 0.0f, -12.0f, -1, -2));
        kddVar = new kdd(context, R.drawable.wallet_card_qr, 46);
        kddVar.m(F);
        isAttachedToWindow = kddVar.isAttachedToWindow();
        i2 = v28.i4;
        if (isAttachedToWindow) {
        }
        textView = textView32;
        kddVar.d0 = i;
        kddVar.e0 = F;
        if (kddVar.isAttachedToWindow()) {
        }
        frameLayout222.addView(kddVar);
        TextView textView422 = new TextView(context);
        textView422.setTextSize(1, 14.0f);
        hd9.p(textView422, 17, null, 2131742605);
        f8c.X(textView422, d7c.t6, z6cVar);
        j.addView(textView422, eff.t(-2, -2, 49, 36, 16, 36, 28));
        LinearLayout linearLayout22 = new LinearLayout(context);
        linearLayout22.setOrientation(0);
        linearLayout22.setPadding(cn.M(16.0f), 0, cn.M(16.0f), 0);
        j.addView(linearLayout22, eff.k(0.0f, 0.0f, 0.0f, 16.0f, -1, -2));
        final d81 d81Var22 = new d81(z6cVar, context, true);
        d81Var22.setRoundRadius(24);
        d81Var22.e();
        d81Var22.setText(uo6.M0(2131742623, null));
        linearLayout22.addView(d81Var22, eff.m(1.0f, 0, 44, 0, 6, 0));
        final d81 g22 = bxb.g(24, z6cVar, context, true);
        g22.setText(uo6.M0(2131742607, null));
        linearLayout22.addView(g22, eff.m(1.0f, 0, 44, 6, 0, 0));
        final az7 az7Var22 = new az7(context, j, z6cVar);
        az7Var22.A0 = new ug5(g22);
        final boolean z322 = z;
        final j37 j37Var22 = new j37(z322, g22, F, tonconnectsession, wg5Var, textView22, yg0Var, textView);
        final dg5 r222 = new r28() { // from class: dg5
            @Override // r28
            public final void didReceivedNotification(int i6, int i7, Object[] objArr) {
                if (!z322 && objArr.length > 1) {
                    Object obj = objArr[1];
                    if (obj instanceof TL_wallet.tonConnectSession) {
                        TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj;
                        if (tonconnectsession2.id == tonconnectsession.id) {
                            wg5Var.e = tonconnectsession2;
                        }
                    }
                }
                j37Var22.run();
            }
        };
        v28.f(i).a(r222, i2);
        j37Var22.run();
        final boolean[] zArr22 = {false};
        final TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr322 = inputtonconnectoauthsessionArr;
        az7Var22.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: eg5
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                TL_wallet.inputTonConnectOauthSession inputtonconnectoauthsession;
                v28.f(i).n(r222, v28.i4);
                boolean[] zArr222 = zArr22;
                if (zArr222[0]) {
                    return;
                }
                zArr222[0] = true;
                if (!z322 || (inputtonconnectoauthsession = inputtonconnectoauthsessionArr322[0]) == null) {
                    runnable.run();
                } else {
                    pg5Var.a(inputtonconnectoauthsession);
                }
            }
        });
        az7Var22.show();
        l.setOnClickListener(new fg5(az7Var22, (byte) 0));
        d81Var22.setOnClickListener(new wk3(g22, az7Var22, (byte) 24));
        final TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr422 = inputtonconnectoauthsessionArr;
        g22.setOnClickListener(new View.OnClickListener() { // from class: gg5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                c cVar2 = F;
                bh5 bh5Var = cVar2.g;
                d81 d81Var222 = d81.this;
                if (d81Var222.U) {
                    return;
                }
                d81Var222.setLoading(true);
                d81 d81Var3 = d81Var22;
                d81Var3.setEnabled(false);
                ImageView imageView = l;
                imageView.setEnabled(false);
                pg5 pg5Var2 = new pg5(d81Var222, d81Var3, imageView, az7Var22, z6cVar, j37Var22, (byte) 0);
                if (!z322) {
                    bh5Var.getClass();
                    cn.g3(new on4((Object) bh5Var, (Object) wg5Var, (Object) pg5Var2, (byte) 18));
                    return;
                }
                String A = cVar2.A();
                byte[] G = cVar2.G();
                byte[] bArr = G == null ? null : (byte[]) G.clone();
                cj2 cj2Var = new cj2((Object) inputtonconnectoauthsessionArr422, (Object) pg5Var2, (byte) 23);
                bh5Var.getClass();
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest2 = tL_urlAuthResultRequest;
                if (!tL_urlAuthResultRequest2.request_wallet || tL_urlAuthResultRequest2.bot == null || TextUtils.isEmpty(tL_urlAuthResultRequest2.domain) || !TLObject.hasFlag(tL_urlAuthResultRequest2.flags, 512) || !TLObject.hasFlag(tL_urlAuthResultRequest2.flags, 1024) || TextUtils.isEmpty(tL_urlAuthResultRequest2.tc_client_id) || A == null || bArr == null) {
                    cj2Var.a(null, "Missing wallet login request data");
                    return;
                }
                try {
                    JSONArray put = new JSONArray().put(new JSONObject().put("name", "ton_addr")).put(new JSONObject().put("name", "ton_proof").put("payload", "tc-login:" + tL_urlAuthResultRequest2.bot.id + ":" + tL_urlAuthResultRequest2.tc_client_id + ":" + tL_urlAuthResultRequest2.tc_session_id));
                    TLMethod_wallet_tonConnectCreateSession tLMethod_wallet_tonConnectCreateSession = new TLMethod_wallet_tonConnectCreateSession();
                    tLMethod_wallet_tonConnectCreateSession.dapp_client_id = tL_urlAuthResultRequest2.tc_client_id;
                    tLMethod_wallet_tonConnectCreateSession.manifest_url = y50.k(new StringBuilder("https://"), tL_urlAuthResultRequest2.domain, "/tonconnect-manifest.json");
                    bh5Var.f.sendRequestTyped(tLMethod_wallet_tonConnectCreateSession, new oc((byte) 0), new bg5(bh5Var, (Object) cj2Var, (TLObject) tL_urlAuthResultRequest2, A, bArr, (Object) put, (byte) 2));
                } catch (JSONException e) {
                    cj2Var.a(null, bh5.h("prepare OAuth request", e));
                }
            }
        });
        return az7Var22;
    }

    public static LinearLayout F(Context context, String str, z6c z6cVar) {
        LinearLayout j = hd9.j(context, 1);
        int M = cn.M(16.0f);
        int i = d7c.X5;
        ShapeDrawable Z = d7c.Z(M, d7c.u0(i, z6cVar));
        b8c M2 = f8c.M(i);
        j.setBackground(Z);
        f8c.j(j, Z, M2, null, z6cVar);
        tr5 tr5Var = new tr5(context, z6cVar);
        tr5Var.setText(str);
        j.addView(tr5Var, eff.o(-1, -2));
        return j;
    }

    public static void G(String str, JSONObject jSONObject) {
        H(str, jSONObject);
        switch (x(TeXSymbolParser.TYPE_ATTR, jSONObject)) {
            case "binary":
                String x = x("bytes", jSONObject);
                if (!x.matches("[A-Za-z0-9+/]*={0,2}") || !Base64.encodeToString(Base64.decode(x, 2), 2).replace("=", "").equals(x.replace("=", ""))) {
                    to6.k("Invalid base64 data");
                    break;
                }
                break;
            case "cell":
                x("schema", jSONObject);
                if (!WalletEngine2.isValidCellBoc(x("cell", jSONObject))) {
                    to6.k("Invalid data cell");
                    break;
                }
                break;
            case "text":
                x("text", jSONObject);
                break;
            default:
                to6.k("Unknown signing data type");
                break;
        }
    }

    public static void H(String str, JSONObject jSONObject) {
        if (jSONObject.has("network") && !"-239".equals(x("network", jSONObject))) {
            to6.k("Wrong network");
        } else {
            if (!jSONObject.has("from") || WalletEngine2.sameTonConnectAddress(x("from", jSONObject), str)) {
                return;
            }
            to6.k("Wrong signer");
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
            to6.k("Invalid or expired transaction");
            return;
        }
        if (jSONObject.has("items")) {
            to6.k("Structured transactions are not supported");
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
            zg5 zg5Var = new zg5(jSONArray.getJSONObject(i2));
            long j2 = zg5Var.e;
            long j3 = j + j2;
            if (!((j2 ^ j) < 0) && !((j ^ j3) >= 0)) {
                throw new ArithmeticException();
            }
            arrayList.add(zg5Var);
            i2++;
            j = j3;
        }
        DesugarCollections.unmodifiableList(arrayList);
    }

    public static SpannableStringBuilder a(long j) {
        String u = c.u(j, true);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(u);
        int indexOf = u.indexOf(46);
        if (indexOf >= 0) {
            spannableStringBuilder.setSpan(new RelativeSizeSpan(0.6875f), indexOf, spannableStringBuilder.length(), 33);
        }
        if (spannableStringBuilder.length() == 0 || spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) != 'x') {
            spannableStringBuilder.append((CharSequence) " x");
        }
        nr2 nr2Var = new nr2(R.drawable.wallet_gram_small, 2);
        nr2Var.d = false;
        nr2Var.c(cn.M(16.0f));
        spannableStringBuilder.setSpan(nr2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    public static LinearLayout b(Context context, CharSequence charSequence, CharSequence charSequence2, SpannableStringBuilder spannableStringBuilder, String str, z6c z6cVar) {
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setPadding(cn.M(12.0f), cn.M(5.0f), cn.M(12.0f), cn.M(5.0f));
        ImageView imageView = new ImageView(context);
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TL_BR, new int[]{-14899731, -15431455});
        gradientDrawable.setShape(1);
        imageView.setBackground(gradientDrawable);
        imageView.setImageResource(R.drawable.mini_gram_24);
        imageView.setPadding(cn.M(7.0f), cn.M(7.0f), cn.M(7.0f), cn.M(7.0f));
        linearLayout.addView(imageView, eff.q(46, 46, 0.0f, 16, 0, 0, 12, 0));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(48);
        TextView textView = new TextView(context);
        k09.w(textView, 1, 16.0f);
        int i = d7c.A6;
        f8c.X(textView, i, z6cVar);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        textView.setText(charSequence);
        LinearLayout.LayoutParams o = eff.o(-1, -2);
        o.weight = 0.0f;
        linearLayout2.addView(textView, o);
        if (!TextUtils.isEmpty(charSequence2)) {
            TextView k = hd9.k(context, 1, 14.0f);
            f8c.X(k, d7c.t6, z6cVar);
            k.setSingleLine(true);
            k.setEllipsize(TextUtils.TruncateAt.END);
            k.setText(charSequence2);
            linearLayout2.addView(k, eff.k(0.0f, 3.0f, 0.0f, 0.0f, -1, -2));
        }
        if (!TextUtils.isEmpty(str)) {
            TextView textView2 = new TextView(context);
            qg7 qg7Var = new qg7(0, false, false, null);
            qg7Var.x = false;
            qg7Var.w = Integer.valueOf(d7c.u0(d7c.Sl, z6cVar));
            textView2.setBackground(qg7Var);
            textView2.setPadding(cn.M(19.0f), cn.M(9.0f), cn.M(15.0f), cn.M(8.0f));
            textView2.setTextSize(1, 15.0f);
            f8c.X(textView2, i, z6cVar);
            textView2.setMaxLines(2);
            textView2.setText(str);
            linearLayout2.addView(textView2, eff.k(0.0f, 6.0f, 0.0f, 0.0f, -2, -2));
        }
        linearLayout.addView(linearLayout2, eff.p(0, -2, 1.0f, 16));
        if (!TextUtils.isEmpty(spannableStringBuilder)) {
            TextView textView3 = new TextView(context);
            textView3.setTypeface(cn.o());
            textView3.setTextSize(1, 14.0f);
            textView3.setGravity(21);
            textView3.setText(spannableStringBuilder);
            if (spannableStringBuilder.toString().startsWith("+")) {
                i = d7c.dk;
            }
            f8c.X(textView3, i, z6cVar);
            linearLayout.addView(textView3, eff.q(-2, -2, 0.0f, 16, 8, 0, 0, 0));
        }
        return linearLayout;
    }

    public static JSONObject f(ue5 ue5Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, byte[] bArr2, int i) {
        if (tonconnectsession.client_id == null) {
            to6.k("Missing registered session key");
            return null;
        }
        JSONObject jSONObject = new JSONObject(WalletEngine2.tonConnectCrypto(ue5Var, tonconnectsession, str, bArr, new JSONObject().put("decrypt", Base64.encodeToString(bArr2, 2))).getString("plaintext"));
        Object obj = jSONObject.get("id");
        if (!(obj instanceof String) || !((String) obj).matches("[\\x20-\\x7e]{1,100}")) {
            to6.k("Request ID must contain 1–100 printable ASCII characters");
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

    public static TextView g(Context context, String str, z6c z6cVar) {
        TextView textView = new TextView(context);
        k09.w(textView, 1, 14.0f);
        f8c.X(textView, d7c.xi, z6cVar);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) str);
        textView.setText(spannableStringBuilder);
        return textView;
    }

    public static String h(String str, Exception exc) {
        rk4.e("[gram-wallet] TON Connect ".concat(str), exc);
        String message = exc.getMessage();
        return (message == null || message.isEmpty()) ? exc.getClass().getSimpleName() : message;
    }

    public static SpannableStringBuilder j(long j) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        SpannableString spannableString = new SpannableString("GRAM");
        spannableString.setSpan(new nr2(R.drawable.wallet_gram_large, 0), 0, spannableString.length(), 33);
        spannableStringBuilder.append((CharSequence) spannableString).append((CharSequence) " ");
        spannableStringBuilder.append((CharSequence) c.u(-j, true)).append((CharSequence) " ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) uo6.M0(2131749175, null));
        spannableStringBuilder.setSpan(new ForegroundColorSpan(-9577217), length, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    public static String k(long j, long j2) {
        StringBuilder o = k09.o(j, "tonconnect_reply.", ".");
        o.append(j2);
        return o.toString();
    }

    public static void m(String str, String str2) {
        if (str2 != null) {
            rk4.d("[gram-wallet] TON Connect " + str + ": " + str2);
        }
    }

    public static String n(String str) {
        URI create = URI.create(str);
        if ("https".equalsIgnoreCase(create.getScheme()) && create.getHost() != null) {
            return create.getHost().toLowerCase(Locale.ROOT);
        }
        to6.k("Manifest URL must use HTTPS and include a host");
        return null;
    }

    public static void q(Context context, int i, long j, int i2, z6c z6cVar, bj6 bj6Var) {
        c F = c.F(i);
        bh5 bh5Var = F.g;
        hg5 hg5Var = new hg5(context, i, F, z6cVar, bj6Var);
        if (bh5Var.h || bh5Var.g != null) {
            hg5Var.a(null, "A TON Connect request is already open");
            return;
        }
        String string = cq7.w1(bh5Var.a).d4.getString(k(j, i2), null);
        if (string == null) {
            bh5Var.h = true;
            bh5Var.b.H0(new vk7((Object) bh5Var, j, (Object) hg5Var, i2, (byte) 6));
            return;
        }
        bh5Var.h = true;
        fe5 fe5Var = new fe5((Object) bh5Var, (Object) hg5Var, (byte) 6);
        try {
            bh5Var.E(j, i2, new JSONObject(string), fe5Var);
        } catch (Exception e) {
            fe5Var.a(h("restore response", e));
        }
    }

    public static yg5 r(ue5 ue5Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, String str2, String str3, String str4, TL_wallet.tonConnectChallenge tonconnectchallenge, int i) {
        JSONObject jSONObject = new JSONObject(str2);
        if (!str3.equals(jSONObject.getString("manifestUrl"))) {
            to6.k("Manifest URL changed");
            return null;
        }
        String n = n(str3);
        TL_wallet.tonConnectManifest tonconnectmanifest = tonconnectsession.manifest;
        if (tonconnectmanifest != null && n.equals(n(tonconnectmanifest.url))) {
            return s(ue5Var, tonconnectsession, str, bArr, jSONObject.getJSONArray("items"), n, str4, tonconnectchallenge, i);
        }
        to6.k("Manifest domain does not match the connection request");
        return null;
    }

    public static yg5 s(ue5 ue5Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, JSONArray jSONArray, String str2, String str3, TL_wallet.tonConnectChallenge tonconnectchallenge, int i) {
        JSONObject jSONObject;
        String str4;
        int i2;
        String str5;
        String str6;
        ue5 ue5Var2 = ue5Var;
        JSONArray jSONArray2 = jSONArray;
        if (jSONArray2.length() == 0) {
            to6.k("Empty connect request");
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
                    to6.k("Missing ton_addr item");
                    return null;
                }
                if (tonconnectchallenge != null) {
                    put.put("challenge", Base64.encodeToString(tonconnectchallenge.challenge, 2));
                }
                JSONObject jSONObject2 = WalletEngine2.tonConnectCrypto(ue5Var2, tonconnectsession, str, bArr, put);
                if (tonconnectchallenge == null) {
                    return new yg5(jSONObject2);
                }
                if (tonconnectchallenge.event_id < 0) {
                    to6.k("Invalid connect event ID");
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
                        JSONObject jSONObject4 = WalletEngine2.tonConnectCrypto(ue5Var2, tonconnectsession, str, bArr, new JSONObject().put("proofDomain", str2).put("proofPayload", string2).put("timestamp", i));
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
                    ue5Var2 = ue5Var;
                    jSONArray2 = jSONArray;
                    str9 = str4;
                    str7 = str5;
                    str8 = str6;
                    jSONObject2 = jSONObject;
                }
                JSONObject jSONObject5 = jSONObject2;
                JSONObject put2 = new JSONObject().put("event", "connect").put("id", tonconnectchallenge.event_id).put("payload", new JSONObject().put("items", jSONArray3).put("device", new JSONObject().put("platform", "android").put("appName", "telegram").put("appVersion", e41.c).put("maxProtocolVersion", 2).put("features", new JSONArray().put(new JSONObject().put("name", "SendTransaction").put("maxMessages", v28.d4)).put(new JSONObject().put("name", "SignMessage").put("maxMessages", v28.d4)).put(new JSONObject().put("name", "SignData").put("types", new JSONArray().put("text").put("binary").put("cell"))))));
                if (str3 != null) {
                    put2.put("response", new JSONObject().put("error", new JSONObject().put("code", 400).put("message", "Embedded request is not supported")));
                }
                JSONObject jSONObject6 = WalletEngine2.tonConnectCrypto(ue5Var, tonconnectsession, str, bArr, new JSONObject().put("encrypt", put2));
                jSONObject6.put("challengeAnswer", jSONObject5.getString("challengeAnswer"));
                yg5 yg5Var = new yg5(jSONObject6);
                yg5Var.d = walletownershipproof;
                return yg5Var;
            }
            JSONObject jSONObject7 = jSONArray2.getJSONObject(i3);
            int i5 = i3;
            if (!hashSet.add(jSONObject7.getString("name"))) {
                to6.k("Duplicate connect item");
                return null;
            }
            if ("ton_addr".equals(jSONObject7.getString("name")) && jSONObject7.has("network") && !"-239".equals(jSONObject7.getString("network"))) {
                to6.k("Requested network does not match the wallet network");
                return null;
            }
            if ("ton_proof".equals(jSONObject7.getString("name"))) {
                if (str2.replaceFirst("\\.$", "").equals("telegram.org")) {
                    to6.k("The telegram.org proof domain is reserved for wallet import");
                    return null;
                }
                jSONObject7.getString("payload");
            }
            i3 = i5 + 1;
        }
    }

    public static yg5 t(ue5 ue5Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, long j) {
        if (j < 0 || tonconnectsession.client_id == null) {
            to6.k("Invalid disconnect session or event ID");
            return null;
        }
        return new yg5(WalletEngine2.tonConnectCrypto(ue5Var, tonconnectsession, str, bArr, new JSONObject().put("encrypt", new JSONObject().put("event", "disconnect").put("id", j).put("payload", new JSONObject()))));
    }

    public static TextView v(Context context, CharSequence charSequence, int i, z6c z6cVar) {
        TextView textView = new TextView(context);
        textView.setText(charSequence);
        textView.setTextSize(1, i);
        f8c.X(textView, d7c.A6, z6cVar);
        textView.setGravity(17);
        return textView;
    }

    public static boolean w(wg5 wg5Var) {
        if (wg5Var != null) {
            try {
                JSONArray jSONArray = new JSONObject(wg5Var.a).getJSONArray("items");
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
        to6.k(str.concat(" must be a string"));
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
        StringBuilder p = k09.p("[gram-wallet] TON Connect ", str, ": ");
        p.append(tL_error == null ? "" : bxb.j(new StringBuilder("code="), tL_error.code, " "));
        p.append(str2);
        rk4.d(p.toString());
        return str2;
    }

    public final boolean A(xg5 xg5Var) {
        if (xg5Var.q) {
            return false;
        }
        String str = xg5Var.h;
        c cVar = this.b;
        return Objects.equals(str, cVar.A()) && Arrays.equals(xg5Var.g, cVar.G());
    }

    public final void B(xg5 xg5Var, ue5 ue5Var, cxc cxcVar) {
        WalletEngine2 walletEngine2 = this.b.b;
        if (walletEngine2 != null) {
            boolean A = A(xg5Var);
            int i = xg5Var.b;
            TL_wallet.tonConnectSession tonconnectsession = xg5Var.a;
            if (A && !i(xg5Var)) {
                String string = cq7.w1(this.a).d4.getString(k(tonconnectsession.id, i).concat(".transfer"), null);
                if (string == null) {
                    walletEngine2.prepareTonConnectTransfer(ue5Var, xg5Var.f, "ton-connect:" + tonconnectsession.id + ":" + i, new ix0((Object) this, (Object) xg5Var, (Object) ue5Var, (Object) cxcVar, (byte) 9));
                    return;
                }
                try {
                    JSONObject jSONObject = new JSONObject(string);
                    TLMethod_wallet_sendTransfer tLMethod_wallet_sendTransfer = new TLMethod_wallet_sendTransfer();
                    tLMethod_wallet_sendTransfer.user_id = new TLRPC.TL_inputUserEmpty();
                    tLMethod_wallet_sendTransfer.data_normal = Base64.decode(jSONObject.getString("boc"), 2);
                    tLMethod_wallet_sendTransfer.random_id = jSONObject.getLong("randomId");
                    this.f.sendRequestTyped(tLMethod_wallet_sendTransfer, new oc((byte) 0), new op1(this, cxcVar, xg5Var, ue5Var, tLMethod_wallet_sendTransfer, (byte) 5));
                    return;
                } catch (Exception e) {
                    cxcVar.a(h("restore transfer", e));
                    return;
                }
            }
        }
        y(xg5Var, ue5Var, null, 0, "Wallet unavailable or request expired", cxcVar);
    }

    public final void E(long j, int i, JSONObject jSONObject, cxc cxcVar) {
        TLMethod_wallet_tonConnectSubmitResponse tLMethod_wallet_tonConnectSubmitResponse = new TLMethod_wallet_tonConnectSubmitResponse();
        tLMethod_wallet_tonConnectSubmitResponse.session_id = j;
        tLMethod_wallet_tonConnectSubmitResponse.msg_id = i;
        tLMethod_wallet_tonConnectSubmitResponse.trace_id = jSONObject.optString("traceId", null);
        tLMethod_wallet_tonConnectSubmitResponse.body = Base64.decode(jSONObject.optString("body"), 2);
        this.f.sendRequestTyped(tLMethod_wallet_tonConnectSubmitResponse, new oc((byte) 0), new ii(this, cxcVar, jSONObject, j, i));
    }

    public final boolean c(wg5 wg5Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr) {
        TL_wallet.tonConnectManifest tonconnectmanifest;
        TL_wallet.tonConnectSession tonconnectsession2 = wg5Var.e;
        if (tonconnectsession2.closed || tonconnectsession2.closing || tonconnectsession2.manifest_error != null || (tonconnectmanifest = tonconnectsession2.manifest) == null || !Objects.equals(tonconnectmanifest.url, tonconnectsession.manifest.url) || !Objects.equals(wg5Var.e.manifest.name, tonconnectsession.manifest.name)) {
            return false;
        }
        TLRPC.WebDocument webDocument = wg5Var.e.manifest.icon;
        TLRPC.WebDocument webDocument2 = tonconnectsession.manifest.icon;
        if ((webDocument != webDocument2 && (webDocument == null || webDocument2 == null || !Objects.equals(webDocument.url, webDocument2.url))) || !Arrays.equals(wg5Var.e.nonce, tonconnectsession.nonce)) {
            return false;
        }
        c cVar = this.b;
        return str.equals(cVar.A()) && Arrays.equals(bArr, cVar.G());
    }

    public final void d(int i, long j, cxc cxcVar) {
        long j2 = i;
        cq7.w1(this.a).d4.edit().remove(k(j, j2)).remove(k(j, j2).concat(".transfer")).apply();
        xg5 xg5Var = this.g;
        if (xg5Var != null && xg5Var.a.id == j && xg5Var.b == i) {
            xg5Var.n = true;
        }
        cxcVar.a(null);
    }

    public final void e(xg5 xg5Var, boolean z, cxc cxcVar) {
        boolean z2 = xg5Var.m;
        TL_wallet.tonConnectSession tonconnectsession = xg5Var.a;
        if (z2) {
            return;
        }
        if (xg5Var.n || i(xg5Var) || !A(xg5Var) || !(z || xg5Var.l >= 0 || "disconnect".equals(xg5Var.e) || xg5Var.p)) {
            cxcVar.a("Request expired, was processed, or the wallet changed");
            return;
        }
        xg5Var.m = true;
        se seVar = new se(this, xg5Var, cxcVar, (byte) 24);
        String string = cq7.w1(this.a).d4.getString(k(tonconnectsession.id, xg5Var.b), null);
        if (string == null) {
            this.b.H(true, false, false, new ge5(this, seVar, xg5Var, z, (byte) 1));
            return;
        }
        try {
            try {
                E(tonconnectsession.id, xg5Var.b, new JSONObject(string), seVar);
            } catch (Exception e) {
                e = e;
                seVar = seVar;
                seVar.a(h("restore response", e));
            }
        } catch (Exception e2) {
            e = e2;
        }
    }

    public final boolean i(xg5 xg5Var) {
        long currentTime = this.f.getCurrentTime();
        if (xg5Var.c <= currentTime) {
            return true;
        }
        ah5 ah5Var = xg5Var.f;
        if (ah5Var == null) {
            return false;
        }
        long j = ah5Var.a;
        return j != 0 && j <= currentTime;
    }

    public final /* synthetic */ void l(TL_wallet.tonConnectSession tonconnectsession, String str, ea2 ea2Var) {
        if (this.c.remove(Long.valueOf(tonconnectsession.id))) {
            if (str == null) {
                Collection.-EL.removeIf(this.d, new cg5(tonconnectsession, (byte) 1));
                this.b.Z();
            }
            ea2Var.a(str);
        }
    }

    public final void o(int i, long j) {
        xg5 xg5Var = this.g;
        if (xg5Var == null || xg5Var.a.id != j || xg5Var.b != i || xg5Var.m) {
            return;
        }
        xg5Var.n = true;
        Runnable runnable = xg5Var.r;
        if (runnable != null) {
            runnable.run();
        }
    }

    public final void p(TL_wallet.tonConnectSession tonconnectsession) {
        TL_wallet.tonConnectManifest tonconnectmanifest;
        TL_wallet.tonConnectManifest tonconnectmanifest2;
        TLRPC.WebDocument webDocument;
        TLRPC.WebDocument webDocument2;
        cg5 cg5Var = new cg5(tonconnectsession, (byte) 0);
        ArrayList arrayList = this.d;
        Collection.-EL.removeIf(arrayList, cg5Var);
        if (!tonconnectsession.closed) {
            arrayList.add(tonconnectsession);
        }
        xg5 xg5Var = this.g;
        if (xg5Var != null) {
            TL_wallet.tonConnectSession tonconnectsession2 = xg5Var.a;
            if (tonconnectsession2.id == tonconnectsession.id && (tonconnectsession.closed || tonconnectsession.closing || !Objects.equals(tonconnectsession.client_id, tonconnectsession2.client_id) || !Arrays.equals(tonconnectsession.nonce, tonconnectsession2.nonce) || (tonconnectmanifest = tonconnectsession.manifest) == null || (tonconnectmanifest2 = tonconnectsession2.manifest) == null || !Objects.equals(tonconnectmanifest.url, tonconnectmanifest2.url) || !Objects.equals(tonconnectsession.manifest.name, tonconnectsession2.manifest.name) || ((webDocument = tonconnectsession.manifest.icon) != (webDocument2 = tonconnectsession2.manifest.icon) && (webDocument == null || webDocument2 == null || !Objects.equals(webDocument.url, webDocument2.url))))) {
                xg5Var.q = true;
                o(xg5Var.b, tonconnectsession.id);
            }
        }
        v28.f(this.a).k(v28.i4, this.b, tonconnectsession);
    }

    public final void u(xg5 xg5Var) {
        xg5Var.r = null;
        if (xg5Var.m || this.g != xg5Var) {
            return;
        }
        this.g = null;
    }

    public final void y(xg5 xg5Var, ue5 ue5Var, Object obj, int i, String str, cxc cxcVar) {
        Utilities.e.b(new rv((Object) this, (Object) xg5Var, i, obj, (Object) str, (Object) ue5Var, (Object) cxcVar, (byte) 6));
    }
}
