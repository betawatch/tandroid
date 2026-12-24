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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class fh5 {
    public final int a;
    public final c b;
    public final HashSet c = new HashSet();
    public final ArrayList d = new ArrayList();
    public int e;
    public final ConnectionsManager f;
    public bh5 g;
    public boolean h;

    public fh5(c cVar) {
        this.e = -1;
        int i = cVar.a;
        this.a = i;
        this.b = cVar;
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
        this.f = connectionsManager;
        if (this.e >= 0) {
            return;
        }
        this.e = connectionsManager.sendRequestTyped(new TLMethod_wallet_tonConnectGetSessions(), new oc((byte) 0), new o35((Object) this, (byte) 8));
    }

    public static String C(String str) {
        if (TextUtils.isEmpty(str)) {
            return xo6.M0(2131742329, null);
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
    /* JADX WARN: Type inference failed for: r2v28, types: [f38, hg5] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static oz7 D(Context context, final int i, final ah5 ah5Var, final TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest, final h8c h8cVar, final tg5 tg5Var, final Runnable runnable) {
        TLRPC.WebDocument webDocument;
        boolean z;
        TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr;
        String L0;
        String M0;
        ved vedVar;
        boolean isAttachedToWindow;
        int i2;
        TextView textView;
        c cVar;
        final c F = c.F(i);
        boolean z2 = tL_urlAuthResultRequest != null;
        final TL_wallet.tonConnectSession tonconnectsession = z2 ? null : ah5Var.e;
        TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr2 = {null};
        LinearLayout j = dg9.j(context, 1);
        FrameLayout frameLayout = new FrameLayout(context);
        final ImageView l = rl4.l(context, R.drawable.ic_ab_close);
        l.setScaleType(ImageView.ScaleType.CENTER);
        int i3 = l8c.c6;
        l4a d0 = l8c.d0(l8c.u0(i3, h8cVar), 1, -1);
        j9c M = n9c.M(i3);
        l.setBackground(d0);
        n9c.j(l, d0, null, M, h8cVar);
        int i4 = l8c.A6;
        n9c.s(l, i4, h8cVar, PorterDuff.Mode.SRC_IN);
        anf.a(l);
        frameLayout.addView(l, mgf.d(48, 48.0f, 51, 4.0f, 0.0f, 0.0f, 0.0f));
        yg0 yg0Var = new yg0(context);
        yg0Var.setRoundRadius(cn.M(38.0f));
        if (z2) {
            le0 le0Var = new le0((h8c) null);
            le0Var.q(tL_urlAuthResultRequest.bot);
            yg0Var.g(tL_urlAuthResultRequest.bot, le0Var);
        } else {
            TL_wallet.tonConnectManifest tonconnectmanifest = tonconnectsession.manifest;
            if (tonconnectmanifest != null && (webDocument = tonconnectmanifest.icon) != null) {
                z = z2;
                inputtonconnectoauthsessionArr = inputtonconnectoauthsessionArr2;
                yg0Var.q(xz5.p(kld.c(webDocument)), "76_76", null, tonconnectsession.manifest);
                frameLayout.addView(yg0Var, mgf.d(76, 76.0f, 49, 0.0f, 32.0f, 0.0f, 0.0f));
                j.addView(frameLayout, mgf.o(-1, -2));
                TextView textView2 = new TextView(context);
                textView2.setTypeface(cn.o());
                textView2.setTextSize(1, 20.0f);
                textView2.setGravity(17);
                if (z) {
                    TL_wallet.tonConnectManifest tonconnectmanifest2 = tonconnectsession.manifest;
                    if (tonconnectmanifest2 != null) {
                        textView2.setText(xo6.V(null, null, 2131742600, tonconnectmanifest2.name));
                    } else {
                        textView2.setText(xo6.M0(2131742599, null));
                    }
                } else {
                    textView2.setText(xo6.V(null, null, 2131742600, uwc.r(tL_urlAuthResultRequest.bot)));
                }
                n9c.X(textView2, i4, h8cVar);
                j.addView(textView2, mgf.t(-2, -2, 49, 36, 16, 36, 0));
                L0 = !z ? tL_urlAuthResultRequest.domain : cn.L0(ah5Var.b, false);
                if (!TextUtils.isEmpty(L0)) {
                    j.addView(g(context, L0, h8cVar), mgf.t(-2, -2, 49, 36, 6, 36, 0));
                }
                TextView textView3 = new TextView(context);
                textView3.setTextSize(1, 14.0f);
                textView3.setGravity(17);
                if (!z) {
                    F.g.getClass();
                    if (!w(ah5Var)) {
                        M0 = xo6.M0(2131742603, null);
                        textView3.setText(M0);
                        n9c.X(textView3, i4, h8cVar);
                        j.addView(textView3, mgf.t(-2, -2, 49, 36, 16, 36, 28));
                        FrameLayout frameLayout2 = new FrameLayout(context);
                        j.addView(frameLayout2, mgf.k(0.0f, -12.0f, 0.0f, -12.0f, -1, -2));
                        vedVar = new ved(context, R.drawable.wallet_card_qr, 46);
                        vedVar.m(F);
                        isAttachedToWindow = vedVar.isAttachedToWindow();
                        i2 = j38.i4;
                        if (isAttachedToWindow || (cVar = vedVar.e0) == null) {
                            textView = textView3;
                        } else {
                            textView = textView3;
                            int i5 = vedVar.d0;
                            if (i5 != i || cVar != F) {
                                j38.f(i5).n(vedVar, i2);
                            }
                        }
                        vedVar.d0 = i;
                        vedVar.e0 = F;
                        if (vedVar.isAttachedToWindow() && vedVar.e0 != null) {
                            j38.f(i).b(vedVar, i2);
                        }
                        frameLayout2.addView(vedVar);
                        TextView textView4 = new TextView(context);
                        textView4.setTextSize(1, 14.0f);
                        dg9.q(textView4, 17, null, 2131742602);
                        n9c.X(textView4, l8c.t6, h8cVar);
                        j.addView(textView4, mgf.t(-2, -2, 49, 36, 16, 36, 28));
                        LinearLayout linearLayout = new LinearLayout(context);
                        linearLayout.setOrientation(0);
                        linearLayout.setPadding(cn.M(16.0f), 0, cn.M(16.0f), 0);
                        j.addView(linearLayout, mgf.k(0.0f, 0.0f, 0.0f, 16.0f, -1, -2));
                        final f81 f81Var = new f81(h8cVar, context, true);
                        f81Var.setRoundRadius(24);
                        f81Var.e();
                        f81Var.setText(xo6.M0(2131742620, null));
                        linearLayout.addView(f81Var, mgf.m(1.0f, 0, 44, 0, 6, 0));
                        final f81 g = xyb.g(24, h8cVar, context, true);
                        g.setText(xo6.M0(2131742604, null));
                        linearLayout.addView(g, mgf.m(1.0f, 0, 44, 6, 0, 0));
                        final oz7 oz7Var = new oz7(context, j, h8cVar);
                        oz7Var.A0 = new yg5(g);
                        final boolean z3 = z;
                        final x37 x37Var = new x37(z3, g, F, tonconnectsession, ah5Var, textView2, yg0Var, textView);
                        final ?? r2 = new f38() { // from class: hg5
                            @Override // f38
                            public final void didReceivedNotification(int i6, int i7, Object[] objArr) {
                                if (!z3 && objArr.length > 1) {
                                    Object obj = objArr[1];
                                    if (obj instanceof TL_wallet.tonConnectSession) {
                                        TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj;
                                        if (tonconnectsession2.id == tonconnectsession.id) {
                                            ah5Var.e = tonconnectsession2;
                                        }
                                    }
                                }
                                x37Var.run();
                            }
                        };
                        j38.f(i).a(r2, i2);
                        x37Var.run();
                        final boolean[] zArr = {false};
                        final TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr3 = inputtonconnectoauthsessionArr;
                        oz7Var.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: ig5
                            @Override // android.content.DialogInterface.OnDismissListener
                            public final void onDismiss(DialogInterface dialogInterface) {
                                TL_wallet.inputTonConnectOauthSession inputtonconnectoauthsession;
                                j38.f(i).n(r2, j38.i4);
                                boolean[] zArr2 = zArr;
                                if (zArr2[0]) {
                                    return;
                                }
                                zArr2[0] = true;
                                if (!z3 || (inputtonconnectoauthsession = inputtonconnectoauthsessionArr3[0]) == null) {
                                    runnable.run();
                                } else {
                                    tg5Var.a(inputtonconnectoauthsession);
                                }
                            }
                        });
                        oz7Var.show();
                        l.setOnClickListener(new jg5(oz7Var, (byte) 0));
                        f81Var.setOnClickListener(new yk3(g, oz7Var, (byte) 24));
                        final TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr4 = inputtonconnectoauthsessionArr;
                        g.setOnClickListener(new View.OnClickListener() { // from class: kg5
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                c cVar2 = F;
                                fh5 fh5Var = cVar2.g;
                                f81 f81Var2 = f81.this;
                                if (f81Var2.U) {
                                    return;
                                }
                                f81Var2.setLoading(true);
                                f81 f81Var3 = f81Var;
                                f81Var3.setEnabled(false);
                                ImageView imageView = l;
                                imageView.setEnabled(false);
                                tg5 tg5Var2 = new tg5(f81Var2, f81Var3, imageView, oz7Var, h8cVar, x37Var, (byte) 0);
                                if (!z3) {
                                    fh5Var.getClass();
                                    cn.g3(new qn4((Object) fh5Var, (Object) ah5Var, (Object) tg5Var2, (byte) 18));
                                    return;
                                }
                                String A = cVar2.A();
                                byte[] G = cVar2.G();
                                byte[] bArr = G == null ? null : (byte[]) G.clone();
                                ej2 ej2Var = new ej2((Object) inputtonconnectoauthsessionArr4, (Object) tg5Var2, (byte) 23);
                                fh5Var.getClass();
                                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest2 = tL_urlAuthResultRequest;
                                if (!tL_urlAuthResultRequest2.request_wallet || tL_urlAuthResultRequest2.bot == null || TextUtils.isEmpty(tL_urlAuthResultRequest2.domain) || !TLObject.hasFlag(tL_urlAuthResultRequest2.flags, 512) || !TLObject.hasFlag(tL_urlAuthResultRequest2.flags, 1024) || TextUtils.isEmpty(tL_urlAuthResultRequest2.tc_client_id) || A == null || bArr == null) {
                                    ej2Var.a(null, "Missing wallet login request data");
                                    return;
                                }
                                try {
                                    JSONArray put = new JSONArray().put(new JSONObject().put("name", "ton_addr")).put(new JSONObject().put("name", "ton_proof").put("payload", "tc-login:" + tL_urlAuthResultRequest2.bot.id + ":" + tL_urlAuthResultRequest2.tc_client_id + ":" + tL_urlAuthResultRequest2.tc_session_id));
                                    TLMethod_wallet_tonConnectCreateSession tLMethod_wallet_tonConnectCreateSession = new TLMethod_wallet_tonConnectCreateSession();
                                    tLMethod_wallet_tonConnectCreateSession.dapp_client_id = tL_urlAuthResultRequest2.tc_client_id;
                                    tLMethod_wallet_tonConnectCreateSession.manifest_url = y50.k(new StringBuilder("https://"), tL_urlAuthResultRequest2.domain, "/tonconnect-manifest.json");
                                    fh5Var.f.sendRequestTyped(tLMethod_wallet_tonConnectCreateSession, new oc((byte) 0), new fg5(fh5Var, (Object) ej2Var, (TLObject) tL_urlAuthResultRequest2, A, bArr, (Object) put, (byte) 2));
                                } catch (JSONException e) {
                                    ej2Var.a(null, fh5.h("prepare OAuth request", e));
                                }
                            }
                        });
                        return oz7Var;
                    }
                }
                M0 = xo6.M0(2131742601, null);
                textView3.setText(M0);
                n9c.X(textView3, i4, h8cVar);
                j.addView(textView3, mgf.t(-2, -2, 49, 36, 16, 36, 28));
                FrameLayout frameLayout22 = new FrameLayout(context);
                j.addView(frameLayout22, mgf.k(0.0f, -12.0f, 0.0f, -12.0f, -1, -2));
                vedVar = new ved(context, R.drawable.wallet_card_qr, 46);
                vedVar.m(F);
                isAttachedToWindow = vedVar.isAttachedToWindow();
                i2 = j38.i4;
                if (isAttachedToWindow) {
                }
                textView = textView3;
                vedVar.d0 = i;
                vedVar.e0 = F;
                if (vedVar.isAttachedToWindow()) {
                    j38.f(i).b(vedVar, i2);
                }
                frameLayout22.addView(vedVar);
                TextView textView42 = new TextView(context);
                textView42.setTextSize(1, 14.0f);
                dg9.q(textView42, 17, null, 2131742602);
                n9c.X(textView42, l8c.t6, h8cVar);
                j.addView(textView42, mgf.t(-2, -2, 49, 36, 16, 36, 28));
                LinearLayout linearLayout2 = new LinearLayout(context);
                linearLayout2.setOrientation(0);
                linearLayout2.setPadding(cn.M(16.0f), 0, cn.M(16.0f), 0);
                j.addView(linearLayout2, mgf.k(0.0f, 0.0f, 0.0f, 16.0f, -1, -2));
                final f81 f81Var2 = new f81(h8cVar, context, true);
                f81Var2.setRoundRadius(24);
                f81Var2.e();
                f81Var2.setText(xo6.M0(2131742620, null));
                linearLayout2.addView(f81Var2, mgf.m(1.0f, 0, 44, 0, 6, 0));
                final f81 g2 = xyb.g(24, h8cVar, context, true);
                g2.setText(xo6.M0(2131742604, null));
                linearLayout2.addView(g2, mgf.m(1.0f, 0, 44, 6, 0, 0));
                final oz7 oz7Var2 = new oz7(context, j, h8cVar);
                oz7Var2.A0 = new yg5(g2);
                final boolean z32 = z;
                final x37 x37Var2 = new x37(z32, g2, F, tonconnectsession, ah5Var, textView2, yg0Var, textView);
                final hg5 r22 = new f38() { // from class: hg5
                    @Override // f38
                    public final void didReceivedNotification(int i6, int i7, Object[] objArr) {
                        if (!z32 && objArr.length > 1) {
                            Object obj = objArr[1];
                            if (obj instanceof TL_wallet.tonConnectSession) {
                                TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj;
                                if (tonconnectsession2.id == tonconnectsession.id) {
                                    ah5Var.e = tonconnectsession2;
                                }
                            }
                        }
                        x37Var2.run();
                    }
                };
                j38.f(i).a(r22, i2);
                x37Var2.run();
                final boolean[] zArr2 = {false};
                final TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr32 = inputtonconnectoauthsessionArr;
                oz7Var2.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: ig5
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        TL_wallet.inputTonConnectOauthSession inputtonconnectoauthsession;
                        j38.f(i).n(r22, j38.i4);
                        boolean[] zArr22 = zArr2;
                        if (zArr22[0]) {
                            return;
                        }
                        zArr22[0] = true;
                        if (!z32 || (inputtonconnectoauthsession = inputtonconnectoauthsessionArr32[0]) == null) {
                            runnable.run();
                        } else {
                            tg5Var.a(inputtonconnectoauthsession);
                        }
                    }
                });
                oz7Var2.show();
                l.setOnClickListener(new jg5(oz7Var2, (byte) 0));
                f81Var2.setOnClickListener(new yk3(g2, oz7Var2, (byte) 24));
                final TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr42 = inputtonconnectoauthsessionArr;
                g2.setOnClickListener(new View.OnClickListener() { // from class: kg5
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        c cVar2 = F;
                        fh5 fh5Var = cVar2.g;
                        f81 f81Var22 = f81.this;
                        if (f81Var22.U) {
                            return;
                        }
                        f81Var22.setLoading(true);
                        f81 f81Var3 = f81Var2;
                        f81Var3.setEnabled(false);
                        ImageView imageView = l;
                        imageView.setEnabled(false);
                        tg5 tg5Var2 = new tg5(f81Var22, f81Var3, imageView, oz7Var2, h8cVar, x37Var2, (byte) 0);
                        if (!z32) {
                            fh5Var.getClass();
                            cn.g3(new qn4((Object) fh5Var, (Object) ah5Var, (Object) tg5Var2, (byte) 18));
                            return;
                        }
                        String A = cVar2.A();
                        byte[] G = cVar2.G();
                        byte[] bArr = G == null ? null : (byte[]) G.clone();
                        ej2 ej2Var = new ej2((Object) inputtonconnectoauthsessionArr42, (Object) tg5Var2, (byte) 23);
                        fh5Var.getClass();
                        TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest2 = tL_urlAuthResultRequest;
                        if (!tL_urlAuthResultRequest2.request_wallet || tL_urlAuthResultRequest2.bot == null || TextUtils.isEmpty(tL_urlAuthResultRequest2.domain) || !TLObject.hasFlag(tL_urlAuthResultRequest2.flags, 512) || !TLObject.hasFlag(tL_urlAuthResultRequest2.flags, 1024) || TextUtils.isEmpty(tL_urlAuthResultRequest2.tc_client_id) || A == null || bArr == null) {
                            ej2Var.a(null, "Missing wallet login request data");
                            return;
                        }
                        try {
                            JSONArray put = new JSONArray().put(new JSONObject().put("name", "ton_addr")).put(new JSONObject().put("name", "ton_proof").put("payload", "tc-login:" + tL_urlAuthResultRequest2.bot.id + ":" + tL_urlAuthResultRequest2.tc_client_id + ":" + tL_urlAuthResultRequest2.tc_session_id));
                            TLMethod_wallet_tonConnectCreateSession tLMethod_wallet_tonConnectCreateSession = new TLMethod_wallet_tonConnectCreateSession();
                            tLMethod_wallet_tonConnectCreateSession.dapp_client_id = tL_urlAuthResultRequest2.tc_client_id;
                            tLMethod_wallet_tonConnectCreateSession.manifest_url = y50.k(new StringBuilder("https://"), tL_urlAuthResultRequest2.domain, "/tonconnect-manifest.json");
                            fh5Var.f.sendRequestTyped(tLMethod_wallet_tonConnectCreateSession, new oc((byte) 0), new fg5(fh5Var, (Object) ej2Var, (TLObject) tL_urlAuthResultRequest2, A, bArr, (Object) put, (byte) 2));
                        } catch (JSONException e) {
                            ej2Var.a(null, fh5.h("prepare OAuth request", e));
                        }
                    }
                });
                return oz7Var2;
            }
        }
        z = z2;
        inputtonconnectoauthsessionArr = inputtonconnectoauthsessionArr2;
        frameLayout.addView(yg0Var, mgf.d(76, 76.0f, 49, 0.0f, 32.0f, 0.0f, 0.0f));
        j.addView(frameLayout, mgf.o(-1, -2));
        TextView textView22 = new TextView(context);
        textView22.setTypeface(cn.o());
        textView22.setTextSize(1, 20.0f);
        textView22.setGravity(17);
        if (z) {
        }
        n9c.X(textView22, i4, h8cVar);
        j.addView(textView22, mgf.t(-2, -2, 49, 36, 16, 36, 0));
        if (!z) {
        }
        if (!TextUtils.isEmpty(L0)) {
        }
        TextView textView32 = new TextView(context);
        textView32.setTextSize(1, 14.0f);
        textView32.setGravity(17);
        if (!z) {
        }
        M0 = xo6.M0(2131742601, null);
        textView32.setText(M0);
        n9c.X(textView32, i4, h8cVar);
        j.addView(textView32, mgf.t(-2, -2, 49, 36, 16, 36, 28));
        FrameLayout frameLayout222 = new FrameLayout(context);
        j.addView(frameLayout222, mgf.k(0.0f, -12.0f, 0.0f, -12.0f, -1, -2));
        vedVar = new ved(context, R.drawable.wallet_card_qr, 46);
        vedVar.m(F);
        isAttachedToWindow = vedVar.isAttachedToWindow();
        i2 = j38.i4;
        if (isAttachedToWindow) {
        }
        textView = textView32;
        vedVar.d0 = i;
        vedVar.e0 = F;
        if (vedVar.isAttachedToWindow()) {
        }
        frameLayout222.addView(vedVar);
        TextView textView422 = new TextView(context);
        textView422.setTextSize(1, 14.0f);
        dg9.q(textView422, 17, null, 2131742602);
        n9c.X(textView422, l8c.t6, h8cVar);
        j.addView(textView422, mgf.t(-2, -2, 49, 36, 16, 36, 28));
        LinearLayout linearLayout22 = new LinearLayout(context);
        linearLayout22.setOrientation(0);
        linearLayout22.setPadding(cn.M(16.0f), 0, cn.M(16.0f), 0);
        j.addView(linearLayout22, mgf.k(0.0f, 0.0f, 0.0f, 16.0f, -1, -2));
        final f81 f81Var22 = new f81(h8cVar, context, true);
        f81Var22.setRoundRadius(24);
        f81Var22.e();
        f81Var22.setText(xo6.M0(2131742620, null));
        linearLayout22.addView(f81Var22, mgf.m(1.0f, 0, 44, 0, 6, 0));
        final f81 g22 = xyb.g(24, h8cVar, context, true);
        g22.setText(xo6.M0(2131742604, null));
        linearLayout22.addView(g22, mgf.m(1.0f, 0, 44, 6, 0, 0));
        final oz7 oz7Var22 = new oz7(context, j, h8cVar);
        oz7Var22.A0 = new yg5(g22);
        final boolean z322 = z;
        final x37 x37Var22 = new x37(z322, g22, F, tonconnectsession, ah5Var, textView22, yg0Var, textView);
        final hg5 r222 = new f38() { // from class: hg5
            @Override // f38
            public final void didReceivedNotification(int i6, int i7, Object[] objArr) {
                if (!z322 && objArr.length > 1) {
                    Object obj = objArr[1];
                    if (obj instanceof TL_wallet.tonConnectSession) {
                        TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj;
                        if (tonconnectsession2.id == tonconnectsession.id) {
                            ah5Var.e = tonconnectsession2;
                        }
                    }
                }
                x37Var22.run();
            }
        };
        j38.f(i).a(r222, i2);
        x37Var22.run();
        final boolean[] zArr22 = {false};
        final TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr322 = inputtonconnectoauthsessionArr;
        oz7Var22.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: ig5
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                TL_wallet.inputTonConnectOauthSession inputtonconnectoauthsession;
                j38.f(i).n(r222, j38.i4);
                boolean[] zArr222 = zArr22;
                if (zArr222[0]) {
                    return;
                }
                zArr222[0] = true;
                if (!z322 || (inputtonconnectoauthsession = inputtonconnectoauthsessionArr322[0]) == null) {
                    runnable.run();
                } else {
                    tg5Var.a(inputtonconnectoauthsession);
                }
            }
        });
        oz7Var22.show();
        l.setOnClickListener(new jg5(oz7Var22, (byte) 0));
        f81Var22.setOnClickListener(new yk3(g22, oz7Var22, (byte) 24));
        final TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr422 = inputtonconnectoauthsessionArr;
        g22.setOnClickListener(new View.OnClickListener() { // from class: kg5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                c cVar2 = F;
                fh5 fh5Var = cVar2.g;
                f81 f81Var222 = f81.this;
                if (f81Var222.U) {
                    return;
                }
                f81Var222.setLoading(true);
                f81 f81Var3 = f81Var22;
                f81Var3.setEnabled(false);
                ImageView imageView = l;
                imageView.setEnabled(false);
                tg5 tg5Var2 = new tg5(f81Var222, f81Var3, imageView, oz7Var22, h8cVar, x37Var22, (byte) 0);
                if (!z322) {
                    fh5Var.getClass();
                    cn.g3(new qn4((Object) fh5Var, (Object) ah5Var, (Object) tg5Var2, (byte) 18));
                    return;
                }
                String A = cVar2.A();
                byte[] G = cVar2.G();
                byte[] bArr = G == null ? null : (byte[]) G.clone();
                ej2 ej2Var = new ej2((Object) inputtonconnectoauthsessionArr422, (Object) tg5Var2, (byte) 23);
                fh5Var.getClass();
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest2 = tL_urlAuthResultRequest;
                if (!tL_urlAuthResultRequest2.request_wallet || tL_urlAuthResultRequest2.bot == null || TextUtils.isEmpty(tL_urlAuthResultRequest2.domain) || !TLObject.hasFlag(tL_urlAuthResultRequest2.flags, 512) || !TLObject.hasFlag(tL_urlAuthResultRequest2.flags, 1024) || TextUtils.isEmpty(tL_urlAuthResultRequest2.tc_client_id) || A == null || bArr == null) {
                    ej2Var.a(null, "Missing wallet login request data");
                    return;
                }
                try {
                    JSONArray put = new JSONArray().put(new JSONObject().put("name", "ton_addr")).put(new JSONObject().put("name", "ton_proof").put("payload", "tc-login:" + tL_urlAuthResultRequest2.bot.id + ":" + tL_urlAuthResultRequest2.tc_client_id + ":" + tL_urlAuthResultRequest2.tc_session_id));
                    TLMethod_wallet_tonConnectCreateSession tLMethod_wallet_tonConnectCreateSession = new TLMethod_wallet_tonConnectCreateSession();
                    tLMethod_wallet_tonConnectCreateSession.dapp_client_id = tL_urlAuthResultRequest2.tc_client_id;
                    tLMethod_wallet_tonConnectCreateSession.manifest_url = y50.k(new StringBuilder("https://"), tL_urlAuthResultRequest2.domain, "/tonconnect-manifest.json");
                    fh5Var.f.sendRequestTyped(tLMethod_wallet_tonConnectCreateSession, new oc((byte) 0), new fg5(fh5Var, (Object) ej2Var, (TLObject) tL_urlAuthResultRequest2, A, bArr, (Object) put, (byte) 2));
                } catch (JSONException e) {
                    ej2Var.a(null, fh5.h("prepare OAuth request", e));
                }
            }
        });
        return oz7Var22;
    }

    public static LinearLayout F(Context context, String str, h8c h8cVar) {
        LinearLayout j = dg9.j(context, 1);
        int M = cn.M(16.0f);
        int i = l8c.X5;
        ShapeDrawable Z = l8c.Z(M, l8c.u0(i, h8cVar));
        j9c M2 = n9c.M(i);
        j.setBackground(Z);
        n9c.j(j, Z, M2, null, h8cVar);
        xr5 xr5Var = new xr5(context, h8cVar);
        xr5Var.setText(str);
        j.addView(xr5Var, mgf.o(-1, -2));
        return j;
    }

    public static void G(String str, JSONObject jSONObject) {
        H(str, jSONObject);
        switch (x(TeXSymbolParser.TYPE_ATTR, jSONObject)) {
            case "binary":
                String x = x("bytes", jSONObject);
                if (!x.matches("[A-Za-z0-9+/]*={0,2}") || !Base64.encodeToString(Base64.decode(x, 2), 2).replace("=", "").equals(x.replace("=", ""))) {
                    wo6.j("Invalid base64 data");
                    break;
                }
                break;
            case "cell":
                x("schema", jSONObject);
                if (!WalletEngine2.isValidCellBoc(x("cell", jSONObject))) {
                    wo6.j("Invalid data cell");
                    break;
                }
                break;
            case "text":
                x("text", jSONObject);
                break;
            default:
                wo6.j("Unknown signing data type");
                break;
        }
    }

    public static void H(String str, JSONObject jSONObject) {
        if (jSONObject.has("network") && !"-239".equals(x("network", jSONObject))) {
            wo6.j("Wrong network");
        } else {
            if (!jSONObject.has("from") || WalletEngine2.sameTonConnectAddress(x("from", jSONObject), str)) {
                return;
            }
            wo6.j("Wrong signer");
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
            wo6.j("Invalid or expired transaction");
            return;
        }
        if (jSONObject.has("items")) {
            wo6.j("Structured transactions are not supported");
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
            dh5 dh5Var = new dh5(jSONArray.getJSONObject(i2));
            long j2 = dh5Var.e;
            long j3 = j + j2;
            if (!((j2 ^ j) < 0) && !((j ^ j3) >= 0)) {
                throw new ArithmeticException();
            }
            arrayList.add(dh5Var);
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
        pr2 pr2Var = new pr2(R.drawable.wallet_gram_small, 2);
        pr2Var.d = false;
        pr2Var.c(cn.M(16.0f));
        spannableStringBuilder.setSpan(pr2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    public static LinearLayout b(Context context, CharSequence charSequence, CharSequence charSequence2, SpannableStringBuilder spannableStringBuilder, String str, h8c h8cVar) {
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
        linearLayout.addView(imageView, mgf.q(46, 46, 0.0f, 16, 0, 0, 12, 0));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(48);
        TextView textView = new TextView(context);
        j19.w(textView, 1, 16.0f);
        int i = l8c.A6;
        n9c.X(textView, i, h8cVar);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        textView.setText(charSequence);
        LinearLayout.LayoutParams o = mgf.o(-1, -2);
        o.weight = 0.0f;
        linearLayout2.addView(textView, o);
        if (!TextUtils.isEmpty(charSequence2)) {
            TextView k = dg9.k(context, 1, 14.0f);
            n9c.X(k, l8c.t6, h8cVar);
            k.setSingleLine(true);
            k.setEllipsize(TextUtils.TruncateAt.END);
            k.setText(charSequence2);
            linearLayout2.addView(k, mgf.k(0.0f, 3.0f, 0.0f, 0.0f, -1, -2));
        }
        if (!TextUtils.isEmpty(str)) {
            TextView textView2 = new TextView(context);
            fh7 fh7Var = new fh7(0, false, false, null);
            fh7Var.x = false;
            fh7Var.w = Integer.valueOf(l8c.u0(l8c.Sl, h8cVar));
            textView2.setBackground(fh7Var);
            textView2.setPadding(cn.M(19.0f), cn.M(9.0f), cn.M(15.0f), cn.M(8.0f));
            textView2.setTextSize(1, 15.0f);
            n9c.X(textView2, i, h8cVar);
            textView2.setMaxLines(2);
            textView2.setText(str);
            linearLayout2.addView(textView2, mgf.k(0.0f, 6.0f, 0.0f, 0.0f, -2, -2));
        }
        linearLayout.addView(linearLayout2, mgf.p(0, -2, 1.0f, 16));
        if (!TextUtils.isEmpty(spannableStringBuilder)) {
            TextView textView3 = new TextView(context);
            textView3.setTypeface(cn.o());
            textView3.setTextSize(1, 14.0f);
            textView3.setGravity(21);
            textView3.setText(spannableStringBuilder);
            if (spannableStringBuilder.toString().startsWith("+")) {
                i = l8c.dk;
            }
            n9c.X(textView3, i, h8cVar);
            linearLayout.addView(textView3, mgf.q(-2, -2, 0.0f, 16, 8, 0, 0, 0));
        }
        return linearLayout;
    }

    public static JSONObject f(ye5 ye5Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, byte[] bArr2, int i) {
        if (tonconnectsession.client_id == null) {
            wo6.j("Missing registered session key");
            return null;
        }
        JSONObject jSONObject = new JSONObject(WalletEngine2.tonConnectCrypto(ye5Var, tonconnectsession, str, bArr, new JSONObject().put("decrypt", Base64.encodeToString(bArr2, 2))).getString("plaintext"));
        Object obj = jSONObject.get("id");
        if (!(obj instanceof String) || !((String) obj).matches("[\\x20-\\x7e]{1,100}")) {
            wo6.j("Request ID must contain 1–100 printable ASCII characters");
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

    public static TextView g(Context context, String str, h8c h8cVar) {
        TextView textView = new TextView(context);
        j19.w(textView, 1, 14.0f);
        n9c.X(textView, l8c.xi, h8cVar);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) str);
        textView.setText(spannableStringBuilder);
        return textView;
    }

    public static String h(String str, Exception exc) {
        tk4.e("[gram-wallet] TON Connect ".concat(str), exc);
        String message = exc.getMessage();
        return (message == null || message.isEmpty()) ? exc.getClass().getSimpleName() : message;
    }

    public static SpannableStringBuilder j(long j) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        SpannableString spannableString = new SpannableString("GRAM");
        spannableString.setSpan(new pr2(R.drawable.wallet_gram_large, 0), 0, spannableString.length(), 33);
        spannableStringBuilder.append((CharSequence) spannableString).append((CharSequence) " ");
        spannableStringBuilder.append((CharSequence) c.u(-j, true)).append((CharSequence) " ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) xo6.M0(2131749172, null));
        spannableStringBuilder.setSpan(new ForegroundColorSpan(-9577217), length, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    public static String k(long j, long j2) {
        StringBuilder o = j19.o(j, "tonconnect_reply.", ".");
        o.append(j2);
        return o.toString();
    }

    public static void m(String str, String str2) {
        if (str2 != null) {
            tk4.d("[gram-wallet] TON Connect " + str + ": " + str2);
        }
    }

    public static String n(String str) {
        URI create = URI.create(str);
        if ("https".equalsIgnoreCase(create.getScheme()) && create.getHost() != null) {
            return create.getHost().toLowerCase(Locale.ROOT);
        }
        wo6.j("Manifest URL must use HTTPS and include a host");
        return null;
    }

    public static void q(Context context, int i, long j, int i2, h8c h8cVar, dj6 dj6Var) {
        c F = c.F(i);
        fh5 fh5Var = F.g;
        lg5 lg5Var = new lg5(context, i, F, h8cVar, dj6Var);
        if (fh5Var.h || fh5Var.g != null) {
            lg5Var.a(null, "A TON Connect request is already open");
            return;
        }
        String string = pq7.v1(fh5Var.a).d4.getString(k(j, i2), null);
        if (string == null) {
            fh5Var.h = true;
            fh5Var.b.H0(new ll7((Object) fh5Var, j, (Object) lg5Var, i2, (byte) 6));
            return;
        }
        fh5Var.h = true;
        je5 je5Var = new je5((Object) fh5Var, (Object) lg5Var, (byte) 6);
        try {
            fh5Var.E(j, i2, new JSONObject(string), je5Var);
        } catch (Exception e) {
            je5Var.a(h("restore response", e));
        }
    }

    public static ch5 r(ye5 ye5Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, String str2, String str3, String str4, TL_wallet.tonConnectChallenge tonconnectchallenge, int i) {
        JSONObject jSONObject = new JSONObject(str2);
        if (!str3.equals(jSONObject.getString("manifestUrl"))) {
            wo6.j("Manifest URL changed");
            return null;
        }
        String n = n(str3);
        TL_wallet.tonConnectManifest tonconnectmanifest = tonconnectsession.manifest;
        if (tonconnectmanifest != null && n.equals(n(tonconnectmanifest.url))) {
            return s(ye5Var, tonconnectsession, str, bArr, jSONObject.getJSONArray("items"), n, str4, tonconnectchallenge, i);
        }
        wo6.j("Manifest domain does not match the connection request");
        return null;
    }

    public static ch5 s(ye5 ye5Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, JSONArray jSONArray, String str2, String str3, TL_wallet.tonConnectChallenge tonconnectchallenge, int i) {
        JSONObject jSONObject;
        String str4;
        int i2;
        String str5;
        String str6;
        ye5 ye5Var2 = ye5Var;
        JSONArray jSONArray2 = jSONArray;
        if (jSONArray2.length() == 0) {
            wo6.j("Empty connect request");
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
                    wo6.j("Missing ton_addr item");
                    return null;
                }
                if (tonconnectchallenge != null) {
                    put.put("challenge", Base64.encodeToString(tonconnectchallenge.challenge, 2));
                }
                JSONObject jSONObject2 = WalletEngine2.tonConnectCrypto(ye5Var2, tonconnectsession, str, bArr, put);
                if (tonconnectchallenge == null) {
                    return new ch5(jSONObject2);
                }
                if (tonconnectchallenge.event_id < 0) {
                    wo6.j("Invalid connect event ID");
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
                        JSONObject jSONObject4 = WalletEngine2.tonConnectCrypto(ye5Var2, tonconnectsession, str, bArr, new JSONObject().put("proofDomain", str2).put("proofPayload", string2).put("timestamp", i));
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
                    ye5Var2 = ye5Var;
                    jSONArray2 = jSONArray;
                    str9 = str4;
                    str7 = str5;
                    str8 = str6;
                    jSONObject2 = jSONObject;
                }
                JSONObject jSONObject5 = jSONObject2;
                JSONObject put2 = new JSONObject().put("event", "connect").put("id", tonconnectchallenge.event_id).put("payload", new JSONObject().put("items", jSONArray3).put("device", new JSONObject().put("platform", "android").put("appName", "telegram").put("appVersion", g41.c).put("maxProtocolVersion", 2).put("features", new JSONArray().put(new JSONObject().put("name", "SendTransaction").put("maxMessages", j38.d4)).put(new JSONObject().put("name", "SignMessage").put("maxMessages", j38.d4)).put(new JSONObject().put("name", "SignData").put("types", new JSONArray().put("text").put("binary").put("cell"))))));
                if (str3 != null) {
                    put2.put("response", new JSONObject().put("error", new JSONObject().put("code", 400).put("message", "Embedded request is not supported")));
                }
                JSONObject jSONObject6 = WalletEngine2.tonConnectCrypto(ye5Var, tonconnectsession, str, bArr, new JSONObject().put("encrypt", put2));
                jSONObject6.put("challengeAnswer", jSONObject5.getString("challengeAnswer"));
                ch5 ch5Var = new ch5(jSONObject6);
                ch5Var.d = walletownershipproof;
                return ch5Var;
            }
            JSONObject jSONObject7 = jSONArray2.getJSONObject(i3);
            int i5 = i3;
            if (!hashSet.add(jSONObject7.getString("name"))) {
                wo6.j("Duplicate connect item");
                return null;
            }
            if ("ton_addr".equals(jSONObject7.getString("name")) && jSONObject7.has("network") && !"-239".equals(jSONObject7.getString("network"))) {
                wo6.j("Requested network does not match the wallet network");
                return null;
            }
            if ("ton_proof".equals(jSONObject7.getString("name"))) {
                if (str2.replaceFirst("\\.$", "").equals("telegram.org")) {
                    wo6.j("The telegram.org proof domain is reserved for wallet import");
                    return null;
                }
                jSONObject7.getString("payload");
            }
            i3 = i5 + 1;
        }
    }

    public static ch5 t(ye5 ye5Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, long j) {
        if (j < 0 || tonconnectsession.client_id == null) {
            wo6.j("Invalid disconnect session or event ID");
            return null;
        }
        return new ch5(WalletEngine2.tonConnectCrypto(ye5Var, tonconnectsession, str, bArr, new JSONObject().put("encrypt", new JSONObject().put("event", "disconnect").put("id", j).put("payload", new JSONObject()))));
    }

    public static TextView v(Context context, CharSequence charSequence, int i, h8c h8cVar) {
        TextView textView = new TextView(context);
        textView.setText(charSequence);
        textView.setTextSize(1, i);
        n9c.X(textView, l8c.A6, h8cVar);
        textView.setGravity(17);
        return textView;
    }

    public static boolean w(ah5 ah5Var) {
        if (ah5Var != null) {
            try {
                JSONArray jSONArray = new JSONObject(ah5Var.a).getJSONArray("items");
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
        wo6.j(str.concat(" must be a string"));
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
        StringBuilder p = j19.p("[gram-wallet] TON Connect ", str, ": ");
        p.append(tL_error == null ? "" : xyb.i(new StringBuilder("code="), tL_error.code, " "));
        p.append(str2);
        tk4.d(p.toString());
        return str2;
    }

    public final boolean A(bh5 bh5Var) {
        if (bh5Var.q) {
            return false;
        }
        String str = bh5Var.h;
        c cVar = this.b;
        return Objects.equals(str, cVar.A()) && Arrays.equals(bh5Var.g, cVar.G());
    }

    public final void B(bh5 bh5Var, ye5 ye5Var, kyc kycVar) {
        WalletEngine2 walletEngine2 = this.b.b;
        if (walletEngine2 != null) {
            boolean A = A(bh5Var);
            int i = bh5Var.b;
            TL_wallet.tonConnectSession tonconnectsession = bh5Var.a;
            if (A && !i(bh5Var)) {
                String string = pq7.v1(this.a).d4.getString(k(tonconnectsession.id, i).concat(".transfer"), null);
                if (string == null) {
                    walletEngine2.prepareTonConnectTransfer(ye5Var, bh5Var.f, "ton-connect:" + tonconnectsession.id + ":" + i, new jx0((Object) this, (Object) bh5Var, (Object) ye5Var, (Object) kycVar, (byte) 9));
                    return;
                }
                try {
                    JSONObject jSONObject = new JSONObject(string);
                    TLMethod_wallet_sendTransfer tLMethod_wallet_sendTransfer = new TLMethod_wallet_sendTransfer();
                    tLMethod_wallet_sendTransfer.user_id = new TLRPC.TL_inputUserEmpty();
                    tLMethod_wallet_sendTransfer.data_normal = Base64.decode(jSONObject.getString("boc"), 2);
                    tLMethod_wallet_sendTransfer.random_id = jSONObject.getLong("randomId");
                    this.f.sendRequestTyped(tLMethod_wallet_sendTransfer, new oc((byte) 0), new qp1(this, kycVar, bh5Var, ye5Var, tLMethod_wallet_sendTransfer, (byte) 5));
                    return;
                } catch (Exception e) {
                    kycVar.a(h("restore transfer", e));
                    return;
                }
            }
        }
        y(bh5Var, ye5Var, null, 0, "Wallet unavailable or request expired", kycVar);
    }

    public final void E(long j, int i, JSONObject jSONObject, kyc kycVar) {
        TLMethod_wallet_tonConnectSubmitResponse tLMethod_wallet_tonConnectSubmitResponse = new TLMethod_wallet_tonConnectSubmitResponse();
        tLMethod_wallet_tonConnectSubmitResponse.session_id = j;
        tLMethod_wallet_tonConnectSubmitResponse.msg_id = i;
        tLMethod_wallet_tonConnectSubmitResponse.trace_id = jSONObject.optString("traceId", null);
        tLMethod_wallet_tonConnectSubmitResponse.body = Base64.decode(jSONObject.optString("body"), 2);
        this.f.sendRequestTyped(tLMethod_wallet_tonConnectSubmitResponse, new oc((byte) 0), new ii(this, kycVar, jSONObject, j, i));
    }

    public final boolean c(ah5 ah5Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr) {
        TL_wallet.tonConnectManifest tonconnectmanifest;
        TL_wallet.tonConnectSession tonconnectsession2 = ah5Var.e;
        if (tonconnectsession2.closed || tonconnectsession2.closing || tonconnectsession2.manifest_error != null || (tonconnectmanifest = tonconnectsession2.manifest) == null || !Objects.equals(tonconnectmanifest.url, tonconnectsession.manifest.url) || !Objects.equals(ah5Var.e.manifest.name, tonconnectsession.manifest.name)) {
            return false;
        }
        TLRPC.WebDocument webDocument = ah5Var.e.manifest.icon;
        TLRPC.WebDocument webDocument2 = tonconnectsession.manifest.icon;
        if ((webDocument != webDocument2 && (webDocument == null || webDocument2 == null || !Objects.equals(webDocument.url, webDocument2.url))) || !Arrays.equals(ah5Var.e.nonce, tonconnectsession.nonce)) {
            return false;
        }
        c cVar = this.b;
        return str.equals(cVar.A()) && Arrays.equals(bArr, cVar.G());
    }

    public final void d(int i, long j, kyc kycVar) {
        long j2 = i;
        pq7.v1(this.a).d4.edit().remove(k(j, j2)).remove(k(j, j2).concat(".transfer")).apply();
        bh5 bh5Var = this.g;
        if (bh5Var != null && bh5Var.a.id == j && bh5Var.b == i) {
            bh5Var.n = true;
        }
        kycVar.a(null);
    }

    public final void e(bh5 bh5Var, boolean z, kyc kycVar) {
        boolean z2 = bh5Var.m;
        TL_wallet.tonConnectSession tonconnectsession = bh5Var.a;
        if (z2) {
            return;
        }
        if (bh5Var.n || i(bh5Var) || !A(bh5Var) || !(z || bh5Var.l >= 0 || "disconnect".equals(bh5Var.e) || bh5Var.p)) {
            kycVar.a("Request expired, was processed, or the wallet changed");
            return;
        }
        bh5Var.m = true;
        se seVar = new se(this, bh5Var, kycVar, (byte) 24);
        String string = pq7.v1(this.a).d4.getString(k(tonconnectsession.id, bh5Var.b), null);
        if (string == null) {
            this.b.H(true, false, false, new ke5(this, seVar, bh5Var, z, (byte) 1));
            return;
        }
        try {
            try {
                E(tonconnectsession.id, bh5Var.b, new JSONObject(string), seVar);
            } catch (Exception e) {
                e = e;
                seVar = seVar;
                seVar.a(h("restore response", e));
            }
        } catch (Exception e2) {
            e = e2;
        }
    }

    public final boolean i(bh5 bh5Var) {
        long currentTime = this.f.getCurrentTime();
        if (bh5Var.c <= currentTime) {
            return true;
        }
        eh5 eh5Var = bh5Var.f;
        if (eh5Var == null) {
            return false;
        }
        long j = eh5Var.a;
        return j != 0 && j <= currentTime;
    }

    public final /* synthetic */ void l(TL_wallet.tonConnectSession tonconnectsession, String str, ga2 ga2Var) {
        if (this.c.remove(Long.valueOf(tonconnectsession.id))) {
            if (str == null) {
                Collection.-EL.removeIf(this.d, new gg5(tonconnectsession, (byte) 1));
                this.b.Z();
            }
            ga2Var.a(str);
        }
    }

    public final void o(int i, long j) {
        bh5 bh5Var = this.g;
        if (bh5Var == null || bh5Var.a.id != j || bh5Var.b != i || bh5Var.m) {
            return;
        }
        bh5Var.n = true;
        Runnable runnable = bh5Var.r;
        if (runnable != null) {
            runnable.run();
        }
    }

    public final void p(TL_wallet.tonConnectSession tonconnectsession) {
        TL_wallet.tonConnectManifest tonconnectmanifest;
        TL_wallet.tonConnectManifest tonconnectmanifest2;
        TLRPC.WebDocument webDocument;
        TLRPC.WebDocument webDocument2;
        gg5 gg5Var = new gg5(tonconnectsession, (byte) 0);
        ArrayList arrayList = this.d;
        Collection.-EL.removeIf(arrayList, gg5Var);
        if (!tonconnectsession.closed) {
            arrayList.add(tonconnectsession);
        }
        bh5 bh5Var = this.g;
        if (bh5Var != null) {
            TL_wallet.tonConnectSession tonconnectsession2 = bh5Var.a;
            if (tonconnectsession2.id == tonconnectsession.id && (tonconnectsession.closed || tonconnectsession.closing || !Objects.equals(tonconnectsession.client_id, tonconnectsession2.client_id) || !Arrays.equals(tonconnectsession.nonce, tonconnectsession2.nonce) || (tonconnectmanifest = tonconnectsession.manifest) == null || (tonconnectmanifest2 = tonconnectsession2.manifest) == null || !Objects.equals(tonconnectmanifest.url, tonconnectmanifest2.url) || !Objects.equals(tonconnectsession.manifest.name, tonconnectsession2.manifest.name) || ((webDocument = tonconnectsession.manifest.icon) != (webDocument2 = tonconnectsession2.manifest.icon) && (webDocument == null || webDocument2 == null || !Objects.equals(webDocument.url, webDocument2.url))))) {
                bh5Var.q = true;
                o(bh5Var.b, tonconnectsession.id);
            }
        }
        j38.f(this.a).k(j38.i4, this.b, tonconnectsession);
    }

    public final void u(bh5 bh5Var) {
        bh5Var.r = null;
        if (bh5Var.m || this.g != bh5Var) {
            return;
        }
        this.g = null;
    }

    public final void y(bh5 bh5Var, ye5 ye5Var, Object obj, int i, String str, kyc kycVar) {
        Utilities.e.b(new rv((Object) this, (Object) bh5Var, i, obj, (Object) str, (Object) ye5Var, (Object) kycVar, (byte) 6));
    }
}
