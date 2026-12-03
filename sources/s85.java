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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final class s85 {
    public final int a;
    public final c b;
    public final HashSet c = new HashSet();
    public final ArrayList d = new ArrayList();
    public int e;
    public final ConnectionsManager f;
    public o85 g;
    public boolean h;

    public s85(c cVar) {
        this.e = -1;
        int i = cVar.a;
        this.a = i;
        this.b = cVar;
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
        this.f = connectionsManager;
        if (this.e >= 0) {
            return;
        }
        this.e = connectionsManager.sendRequestTyped(new TL_wallet.tonConnectGetSessions(), new pc((byte) 0), new zw4((Object) this, (byte) 8));
    }

    public static String C(String str) {
        if (TextUtils.isEmpty(str)) {
            return pf6.M0(2131742530, null);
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
    /* JADX WARN: Type inference failed for: r2v27, types: [as7, u75] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static mp7 D(Context context, final int i, final n85 n85Var, final TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest, final stb stbVar, final g85 g85Var, final Runnable runnable) {
        TLRPC.WebDocument webDocument;
        boolean z;
        TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr;
        String K0;
        String M0;
        lxc lxcVar;
        boolean isAttachedToWindow;
        int i2;
        TextView textView;
        c cVar;
        final c D = c.D(i);
        boolean z2 = tL_urlAuthResultRequest != null;
        final TL_wallet.tonConnectSession tonconnectsession = z2 ? null : n85Var.e;
        TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr2 = {null};
        LinearLayout j = dn9.j(context, 1);
        FrameLayout frameLayout = new FrameLayout(context);
        final ImageView k = jg4.k(context, R.drawable.ic_ab_close);
        k.setScaleType(ImageView.ScaleType.CENTER);
        int i3 = xtb.i6;
        eg0 f0 = xtb.f0(xtb.v0(i3, stbVar), 1, -1);
        rub M = vub.M(i3);
        k.setBackground(f0);
        vub.j(k, f0, null, M, stbVar);
        int i4 = xtb.G6;
        vub.s(k, i4, stbVar, PorterDuff.Mode.SRC_IN);
        e5f.a(k);
        frameLayout.addView(k, tye.d(48, 48.0f, 51, 4.0f, 0.0f, 0.0f, 0.0f));
        af0 af0Var = new af0(context);
        af0Var.setRoundRadius(ol.M(38.0f));
        if (z2) {
            oc0 oc0Var = new oc0((stb) null);
            oc0Var.q(tL_urlAuthResultRequest.bot);
            af0Var.g(tL_urlAuthResultRequest.bot, oc0Var);
        } else {
            TL_wallet.tonConnectManifest tonconnectmanifest = tonconnectsession.manifest;
            if (tonconnectmanifest != null && (webDocument = tonconnectmanifest.icon) != null) {
                z = z2;
                inputtonconnectoauthsessionArr = inputtonconnectoauthsessionArr2;
                af0Var.q(dr5.p(b4d.c(webDocument)), "76_76", null, tonconnectsession.manifest);
                frameLayout.addView(af0Var, tye.d(76, 76.0f, 49, 0.0f, 32.0f, 0.0f, 0.0f));
                j.addView(frameLayout, tye.o(-1, -2));
                TextView textView2 = new TextView(context);
                textView2.setTypeface(ol.o());
                textView2.setTextSize(1, 20.0f);
                textView2.setGravity(17);
                if (z) {
                    TL_wallet.tonConnectManifest tonconnectmanifest2 = tonconnectsession.manifest;
                    if (tonconnectmanifest2 != null) {
                        textView2.setText(pf6.V(null, null, 2131742797, tonconnectmanifest2.name));
                    } else {
                        textView2.setText(pf6.M0(2131742796, null));
                    }
                } else {
                    textView2.setText(pf6.V(null, null, 2131742797, mhc.r(tL_urlAuthResultRequest.bot)));
                }
                vub.X(textView2, i4, stbVar);
                j.addView(textView2, tye.t(-2, -2, 49, 36, 16, 36, 0));
                K0 = !z ? tL_urlAuthResultRequest.domain : ol.K0(n85Var.b, false);
                if (!TextUtils.isEmpty(K0)) {
                    j.addView(g(context, K0, stbVar), tye.t(-2, -2, 49, 36, 6, 36, 0));
                }
                TextView textView3 = new TextView(context);
                textView3.setTextSize(1, 14.0f);
                textView3.setGravity(17);
                if (!z) {
                    D.g.getClass();
                    if (!w(n85Var)) {
                        M0 = pf6.M0(2131742800, null);
                        textView3.setText(M0);
                        vub.X(textView3, i4, stbVar);
                        j.addView(textView3, tye.t(-2, -2, 49, 36, 16, 36, 28));
                        FrameLayout frameLayout2 = new FrameLayout(context);
                        j.addView(frameLayout2, tye.k(0.0f, -12.0f, 0.0f, -12.0f, -1, -2));
                        lxcVar = new lxc(context, R.drawable.wallet_card_qr, 46);
                        lxcVar.l(D);
                        isAttachedToWindow = lxcVar.isAttachedToWindow();
                        i2 = es7.c4;
                        if (isAttachedToWindow || (cVar = lxcVar.a0) == null) {
                            textView = textView3;
                        } else {
                            textView = textView3;
                            int i5 = lxcVar.W;
                            if (i5 != i || cVar != D) {
                                es7.f(i5).n(lxcVar, i2);
                            }
                        }
                        lxcVar.W = i;
                        lxcVar.a0 = D;
                        if (lxcVar.isAttachedToWindow() && lxcVar.a0 != null) {
                            es7.f(i).b(lxcVar, i2);
                        }
                        frameLayout2.addView(lxcVar);
                        TextView textView4 = new TextView(context);
                        textView4.setTextSize(1, 14.0f);
                        dn9.q(textView4, 17, null, 2131742799);
                        vub.X(textView4, xtb.z6, stbVar);
                        j.addView(textView4, tye.t(-2, -2, 49, 36, 16, 36, 28));
                        LinearLayout linearLayout = new LinearLayout(context);
                        linearLayout.setOrientation(0);
                        linearLayout.setPadding(ol.M(16.0f), 0, ol.M(16.0f), 0);
                        j.addView(linearLayout, tye.k(0.0f, 0.0f, 0.0f, 16.0f, -1, -2));
                        final a61 a61Var = new a61(stbVar, context, true);
                        a61Var.setRoundRadius(24);
                        a61Var.e();
                        a61Var.setText(pf6.M0(2131742816, null));
                        linearLayout.addView(a61Var, tye.m(1.0f, 0, 44, 0, 6, 0));
                        final a61 i6 = utb.i(24, stbVar, context, true);
                        i6.setText(pf6.M0(2131742801, null));
                        linearLayout.addView(i6, tye.m(1.0f, 0, 44, 6, 0, 0));
                        final mp7 mp7Var = new mp7(context, j, stbVar);
                        mp7Var.x0 = new l85(i6);
                        final boolean z3 = z;
                        final lu6 lu6Var = new lu6(z3, i6, D, tonconnectsession, n85Var, textView2, af0Var, textView);
                        final ?? r2 = new as7() { // from class: u75
                            @Override // as7
                            public final void didReceivedNotification(int i7, int i8, Object[] objArr) {
                                if (!z3 && objArr.length > 1) {
                                    Object obj = objArr[1];
                                    if (obj instanceof TL_wallet.tonConnectSession) {
                                        TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj;
                                        if (tonconnectsession2.id == tonconnectsession.id) {
                                            n85Var.e = tonconnectsession2;
                                        }
                                    }
                                }
                                lu6Var.run();
                            }
                        };
                        es7.f(i).a(r2, i2);
                        lu6Var.run();
                        final boolean[] zArr = {false};
                        final TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr3 = inputtonconnectoauthsessionArr;
                        mp7Var.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: v75
                            @Override // android.content.DialogInterface.OnDismissListener
                            public final void onDismiss(DialogInterface dialogInterface) {
                                TL_wallet.inputTonConnectOauthSession inputtonconnectoauthsession;
                                es7.f(i).n(r2, es7.c4);
                                boolean[] zArr2 = zArr;
                                if (zArr2[0]) {
                                    return;
                                }
                                zArr2[0] = true;
                                if (!z3 || (inputtonconnectoauthsession = inputtonconnectoauthsessionArr3[0]) == null) {
                                    runnable.run();
                                } else {
                                    g85Var.a(inputtonconnectoauthsession);
                                }
                            }
                        });
                        mp7Var.show();
                        k.setOnClickListener(new w75(mp7Var, (byte) 0));
                        a61Var.setOnClickListener(new ig3(i6, mp7Var, (byte) 21));
                        final TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr4 = inputtonconnectoauthsessionArr;
                        i6.setOnClickListener(new View.OnClickListener() { // from class: x75
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                c cVar2 = D;
                                s85 s85Var = cVar2.g;
                                a61 a61Var2 = a61.this;
                                if (a61Var2.R) {
                                    return;
                                }
                                a61Var2.setLoading(true);
                                a61 a61Var3 = a61Var;
                                byte b = 0;
                                a61Var3.setEnabled(false);
                                ImageView imageView = k;
                                imageView.setEnabled(false);
                                g85 g85Var2 = new g85(a61Var2, a61Var3, imageView, mp7Var, stbVar, lu6Var, (byte) 0);
                                if (!z3) {
                                    s85Var.getClass();
                                    ol.d3(new ph4((Object) s85Var, (Object) n85Var, (Object) g85Var2, (byte) 18));
                                    return;
                                }
                                String y = cVar2.y();
                                byte[] E = cVar2.E();
                                byte[] bArr = E == null ? null : (byte[]) E.clone();
                                gg2 gg2Var = new gg2((Object) inputtonconnectoauthsessionArr4, (Object) g85Var2, (byte) 22);
                                s85Var.getClass();
                                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest2 = tL_urlAuthResultRequest;
                                if (!tL_urlAuthResultRequest2.request_wallet || tL_urlAuthResultRequest2.bot == null || TextUtils.isEmpty(tL_urlAuthResultRequest2.domain) || !TLObject.hasFlag(tL_urlAuthResultRequest2.flags, 512) || !TLObject.hasFlag(tL_urlAuthResultRequest2.flags, 1024) || TextUtils.isEmpty(tL_urlAuthResultRequest2.tc_client_id) || y == null || bArr == null) {
                                    gg2Var.a(null, "Missing wallet login request data");
                                    return;
                                }
                                try {
                                    JSONArray put = new JSONArray().put(new JSONObject().put("name", "ton_addr")).put(new JSONObject().put("name", "ton_proof").put("payload", "tc-login:" + tL_urlAuthResultRequest2.bot.id + ":" + tL_urlAuthResultRequest2.tc_client_id + ":" + tL_urlAuthResultRequest2.tc_session_id));
                                    TL_wallet.tonConnectCreateSession tonconnectcreatesession = new TL_wallet.tonConnectCreateSession();
                                    tonconnectcreatesession.dapp_client_id = tL_urlAuthResultRequest2.tc_client_id;
                                    tonconnectcreatesession.manifest_url = z00.k(new StringBuilder("https://"), tL_urlAuthResultRequest2.domain, "/tonconnect-manifest.json");
                                    s85Var.f.sendRequestTyped(tonconnectcreatesession, new pc(b), new s75(s85Var, (Object) gg2Var, (TLObject) tL_urlAuthResultRequest2, y, bArr, (Object) put, (byte) 2));
                                } catch (JSONException e) {
                                    gg2Var.a(null, s85.h("prepare OAuth request", e));
                                }
                            }
                        });
                        return mp7Var;
                    }
                }
                M0 = pf6.M0(2131742798, null);
                textView3.setText(M0);
                vub.X(textView3, i4, stbVar);
                j.addView(textView3, tye.t(-2, -2, 49, 36, 16, 36, 28));
                FrameLayout frameLayout22 = new FrameLayout(context);
                j.addView(frameLayout22, tye.k(0.0f, -12.0f, 0.0f, -12.0f, -1, -2));
                lxcVar = new lxc(context, R.drawable.wallet_card_qr, 46);
                lxcVar.l(D);
                isAttachedToWindow = lxcVar.isAttachedToWindow();
                i2 = es7.c4;
                if (isAttachedToWindow) {
                }
                textView = textView3;
                lxcVar.W = i;
                lxcVar.a0 = D;
                if (lxcVar.isAttachedToWindow()) {
                    es7.f(i).b(lxcVar, i2);
                }
                frameLayout22.addView(lxcVar);
                TextView textView42 = new TextView(context);
                textView42.setTextSize(1, 14.0f);
                dn9.q(textView42, 17, null, 2131742799);
                vub.X(textView42, xtb.z6, stbVar);
                j.addView(textView42, tye.t(-2, -2, 49, 36, 16, 36, 28));
                LinearLayout linearLayout2 = new LinearLayout(context);
                linearLayout2.setOrientation(0);
                linearLayout2.setPadding(ol.M(16.0f), 0, ol.M(16.0f), 0);
                j.addView(linearLayout2, tye.k(0.0f, 0.0f, 0.0f, 16.0f, -1, -2));
                final a61 a61Var2 = new a61(stbVar, context, true);
                a61Var2.setRoundRadius(24);
                a61Var2.e();
                a61Var2.setText(pf6.M0(2131742816, null));
                linearLayout2.addView(a61Var2, tye.m(1.0f, 0, 44, 0, 6, 0));
                final a61 i62 = utb.i(24, stbVar, context, true);
                i62.setText(pf6.M0(2131742801, null));
                linearLayout2.addView(i62, tye.m(1.0f, 0, 44, 6, 0, 0));
                final mp7 mp7Var2 = new mp7(context, j, stbVar);
                mp7Var2.x0 = new l85(i62);
                final boolean z32 = z;
                final lu6 lu6Var2 = new lu6(z32, i62, D, tonconnectsession, n85Var, textView2, af0Var, textView);
                final u75 r22 = new as7() { // from class: u75
                    @Override // as7
                    public final void didReceivedNotification(int i7, int i8, Object[] objArr) {
                        if (!z32 && objArr.length > 1) {
                            Object obj = objArr[1];
                            if (obj instanceof TL_wallet.tonConnectSession) {
                                TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj;
                                if (tonconnectsession2.id == tonconnectsession.id) {
                                    n85Var.e = tonconnectsession2;
                                }
                            }
                        }
                        lu6Var2.run();
                    }
                };
                es7.f(i).a(r22, i2);
                lu6Var2.run();
                final boolean[] zArr2 = {false};
                final TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr32 = inputtonconnectoauthsessionArr;
                mp7Var2.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: v75
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        TL_wallet.inputTonConnectOauthSession inputtonconnectoauthsession;
                        es7.f(i).n(r22, es7.c4);
                        boolean[] zArr22 = zArr2;
                        if (zArr22[0]) {
                            return;
                        }
                        zArr22[0] = true;
                        if (!z32 || (inputtonconnectoauthsession = inputtonconnectoauthsessionArr32[0]) == null) {
                            runnable.run();
                        } else {
                            g85Var.a(inputtonconnectoauthsession);
                        }
                    }
                });
                mp7Var2.show();
                k.setOnClickListener(new w75(mp7Var2, (byte) 0));
                a61Var2.setOnClickListener(new ig3(i62, mp7Var2, (byte) 21));
                final TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr42 = inputtonconnectoauthsessionArr;
                i62.setOnClickListener(new View.OnClickListener() { // from class: x75
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        c cVar2 = D;
                        s85 s85Var = cVar2.g;
                        a61 a61Var22 = a61.this;
                        if (a61Var22.R) {
                            return;
                        }
                        a61Var22.setLoading(true);
                        a61 a61Var3 = a61Var2;
                        byte b = 0;
                        a61Var3.setEnabled(false);
                        ImageView imageView = k;
                        imageView.setEnabled(false);
                        g85 g85Var2 = new g85(a61Var22, a61Var3, imageView, mp7Var2, stbVar, lu6Var2, (byte) 0);
                        if (!z32) {
                            s85Var.getClass();
                            ol.d3(new ph4((Object) s85Var, (Object) n85Var, (Object) g85Var2, (byte) 18));
                            return;
                        }
                        String y = cVar2.y();
                        byte[] E = cVar2.E();
                        byte[] bArr = E == null ? null : (byte[]) E.clone();
                        gg2 gg2Var = new gg2((Object) inputtonconnectoauthsessionArr42, (Object) g85Var2, (byte) 22);
                        s85Var.getClass();
                        TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest2 = tL_urlAuthResultRequest;
                        if (!tL_urlAuthResultRequest2.request_wallet || tL_urlAuthResultRequest2.bot == null || TextUtils.isEmpty(tL_urlAuthResultRequest2.domain) || !TLObject.hasFlag(tL_urlAuthResultRequest2.flags, 512) || !TLObject.hasFlag(tL_urlAuthResultRequest2.flags, 1024) || TextUtils.isEmpty(tL_urlAuthResultRequest2.tc_client_id) || y == null || bArr == null) {
                            gg2Var.a(null, "Missing wallet login request data");
                            return;
                        }
                        try {
                            JSONArray put = new JSONArray().put(new JSONObject().put("name", "ton_addr")).put(new JSONObject().put("name", "ton_proof").put("payload", "tc-login:" + tL_urlAuthResultRequest2.bot.id + ":" + tL_urlAuthResultRequest2.tc_client_id + ":" + tL_urlAuthResultRequest2.tc_session_id));
                            TL_wallet.tonConnectCreateSession tonconnectcreatesession = new TL_wallet.tonConnectCreateSession();
                            tonconnectcreatesession.dapp_client_id = tL_urlAuthResultRequest2.tc_client_id;
                            tonconnectcreatesession.manifest_url = z00.k(new StringBuilder("https://"), tL_urlAuthResultRequest2.domain, "/tonconnect-manifest.json");
                            s85Var.f.sendRequestTyped(tonconnectcreatesession, new pc(b), new s75(s85Var, (Object) gg2Var, (TLObject) tL_urlAuthResultRequest2, y, bArr, (Object) put, (byte) 2));
                        } catch (JSONException e) {
                            gg2Var.a(null, s85.h("prepare OAuth request", e));
                        }
                    }
                });
                return mp7Var2;
            }
        }
        z = z2;
        inputtonconnectoauthsessionArr = inputtonconnectoauthsessionArr2;
        frameLayout.addView(af0Var, tye.d(76, 76.0f, 49, 0.0f, 32.0f, 0.0f, 0.0f));
        j.addView(frameLayout, tye.o(-1, -2));
        TextView textView22 = new TextView(context);
        textView22.setTypeface(ol.o());
        textView22.setTextSize(1, 20.0f);
        textView22.setGravity(17);
        if (z) {
        }
        vub.X(textView22, i4, stbVar);
        j.addView(textView22, tye.t(-2, -2, 49, 36, 16, 36, 0));
        if (!z) {
        }
        if (!TextUtils.isEmpty(K0)) {
        }
        TextView textView32 = new TextView(context);
        textView32.setTextSize(1, 14.0f);
        textView32.setGravity(17);
        if (!z) {
        }
        M0 = pf6.M0(2131742798, null);
        textView32.setText(M0);
        vub.X(textView32, i4, stbVar);
        j.addView(textView32, tye.t(-2, -2, 49, 36, 16, 36, 28));
        FrameLayout frameLayout222 = new FrameLayout(context);
        j.addView(frameLayout222, tye.k(0.0f, -12.0f, 0.0f, -12.0f, -1, -2));
        lxcVar = new lxc(context, R.drawable.wallet_card_qr, 46);
        lxcVar.l(D);
        isAttachedToWindow = lxcVar.isAttachedToWindow();
        i2 = es7.c4;
        if (isAttachedToWindow) {
        }
        textView = textView32;
        lxcVar.W = i;
        lxcVar.a0 = D;
        if (lxcVar.isAttachedToWindow()) {
        }
        frameLayout222.addView(lxcVar);
        TextView textView422 = new TextView(context);
        textView422.setTextSize(1, 14.0f);
        dn9.q(textView422, 17, null, 2131742799);
        vub.X(textView422, xtb.z6, stbVar);
        j.addView(textView422, tye.t(-2, -2, 49, 36, 16, 36, 28));
        LinearLayout linearLayout22 = new LinearLayout(context);
        linearLayout22.setOrientation(0);
        linearLayout22.setPadding(ol.M(16.0f), 0, ol.M(16.0f), 0);
        j.addView(linearLayout22, tye.k(0.0f, 0.0f, 0.0f, 16.0f, -1, -2));
        final a61 a61Var22 = new a61(stbVar, context, true);
        a61Var22.setRoundRadius(24);
        a61Var22.e();
        a61Var22.setText(pf6.M0(2131742816, null));
        linearLayout22.addView(a61Var22, tye.m(1.0f, 0, 44, 0, 6, 0));
        final a61 i622 = utb.i(24, stbVar, context, true);
        i622.setText(pf6.M0(2131742801, null));
        linearLayout22.addView(i622, tye.m(1.0f, 0, 44, 6, 0, 0));
        final mp7 mp7Var22 = new mp7(context, j, stbVar);
        mp7Var22.x0 = new l85(i622);
        final boolean z322 = z;
        final lu6 lu6Var22 = new lu6(z322, i622, D, tonconnectsession, n85Var, textView22, af0Var, textView);
        final u75 r222 = new as7() { // from class: u75
            @Override // as7
            public final void didReceivedNotification(int i7, int i8, Object[] objArr) {
                if (!z322 && objArr.length > 1) {
                    Object obj = objArr[1];
                    if (obj instanceof TL_wallet.tonConnectSession) {
                        TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj;
                        if (tonconnectsession2.id == tonconnectsession.id) {
                            n85Var.e = tonconnectsession2;
                        }
                    }
                }
                lu6Var22.run();
            }
        };
        es7.f(i).a(r222, i2);
        lu6Var22.run();
        final boolean[] zArr22 = {false};
        final TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr322 = inputtonconnectoauthsessionArr;
        mp7Var22.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: v75
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                TL_wallet.inputTonConnectOauthSession inputtonconnectoauthsession;
                es7.f(i).n(r222, es7.c4);
                boolean[] zArr222 = zArr22;
                if (zArr222[0]) {
                    return;
                }
                zArr222[0] = true;
                if (!z322 || (inputtonconnectoauthsession = inputtonconnectoauthsessionArr322[0]) == null) {
                    runnable.run();
                } else {
                    g85Var.a(inputtonconnectoauthsession);
                }
            }
        });
        mp7Var22.show();
        k.setOnClickListener(new w75(mp7Var22, (byte) 0));
        a61Var22.setOnClickListener(new ig3(i622, mp7Var22, (byte) 21));
        final TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr422 = inputtonconnectoauthsessionArr;
        i622.setOnClickListener(new View.OnClickListener() { // from class: x75
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                c cVar2 = D;
                s85 s85Var = cVar2.g;
                a61 a61Var222 = a61.this;
                if (a61Var222.R) {
                    return;
                }
                a61Var222.setLoading(true);
                a61 a61Var3 = a61Var22;
                byte b = 0;
                a61Var3.setEnabled(false);
                ImageView imageView = k;
                imageView.setEnabled(false);
                g85 g85Var2 = new g85(a61Var222, a61Var3, imageView, mp7Var22, stbVar, lu6Var22, (byte) 0);
                if (!z322) {
                    s85Var.getClass();
                    ol.d3(new ph4((Object) s85Var, (Object) n85Var, (Object) g85Var2, (byte) 18));
                    return;
                }
                String y = cVar2.y();
                byte[] E = cVar2.E();
                byte[] bArr = E == null ? null : (byte[]) E.clone();
                gg2 gg2Var = new gg2((Object) inputtonconnectoauthsessionArr422, (Object) g85Var2, (byte) 22);
                s85Var.getClass();
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest2 = tL_urlAuthResultRequest;
                if (!tL_urlAuthResultRequest2.request_wallet || tL_urlAuthResultRequest2.bot == null || TextUtils.isEmpty(tL_urlAuthResultRequest2.domain) || !TLObject.hasFlag(tL_urlAuthResultRequest2.flags, 512) || !TLObject.hasFlag(tL_urlAuthResultRequest2.flags, 1024) || TextUtils.isEmpty(tL_urlAuthResultRequest2.tc_client_id) || y == null || bArr == null) {
                    gg2Var.a(null, "Missing wallet login request data");
                    return;
                }
                try {
                    JSONArray put = new JSONArray().put(new JSONObject().put("name", "ton_addr")).put(new JSONObject().put("name", "ton_proof").put("payload", "tc-login:" + tL_urlAuthResultRequest2.bot.id + ":" + tL_urlAuthResultRequest2.tc_client_id + ":" + tL_urlAuthResultRequest2.tc_session_id));
                    TL_wallet.tonConnectCreateSession tonconnectcreatesession = new TL_wallet.tonConnectCreateSession();
                    tonconnectcreatesession.dapp_client_id = tL_urlAuthResultRequest2.tc_client_id;
                    tonconnectcreatesession.manifest_url = z00.k(new StringBuilder("https://"), tL_urlAuthResultRequest2.domain, "/tonconnect-manifest.json");
                    s85Var.f.sendRequestTyped(tonconnectcreatesession, new pc(b), new s75(s85Var, (Object) gg2Var, (TLObject) tL_urlAuthResultRequest2, y, bArr, (Object) put, (byte) 2));
                } catch (JSONException e) {
                    gg2Var.a(null, s85.h("prepare OAuth request", e));
                }
            }
        });
        return mp7Var22;
    }

    public static LinearLayout F(Context context, String str, stb stbVar) {
        LinearLayout j = dn9.j(context, 1);
        int M = ol.M(16.0f);
        int i = xtb.d6;
        ShapeDrawable b0 = xtb.b0(M, xtb.v0(i, stbVar));
        rub M2 = vub.M(i);
        j.setBackground(b0);
        vub.j(j, b0, M2, null, stbVar);
        gj5 gj5Var = new gj5(context, stbVar);
        gj5Var.setText(str);
        j.addView(gj5Var, tye.o(-1, -2));
        return j;
    }

    public static void G(String str, JSONObject jSONObject) {
        H(str, jSONObject);
        switch (x(TeXSymbolParser.TYPE_ATTR, jSONObject)) {
            case "binary":
                String x = x("bytes", jSONObject);
                if (!x.matches("[A-Za-z0-9+/]*={0,2}") || !Base64.encodeToString(Base64.decode(x, 2), 2).replace("=", "").equals(x.replace("=", ""))) {
                    of6.i("Invalid base64 data");
                    break;
                }
                break;
            case "cell":
                x("schema", jSONObject);
                if (!WalletEngine2.isValidCellBoc(x("cell", jSONObject))) {
                    of6.i("Invalid data cell");
                    break;
                }
                break;
            case "text":
                x("text", jSONObject);
                break;
            default:
                of6.i("Unknown signing data type");
                break;
        }
    }

    public static void H(String str, JSONObject jSONObject) {
        if (jSONObject.has("network") && !"-239".equals(x("network", jSONObject))) {
            of6.i("Wrong network");
        } else {
            if (!jSONObject.has("from") || WalletEngine2.sameTonConnectAddress(x("from", jSONObject), str)) {
                return;
            }
            of6.i("Wrong signer");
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
            of6.i("Invalid or expired transaction");
            return;
        }
        if (jSONObject.has("items")) {
            of6.i("Structured transactions are not supported");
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
            q85 q85Var = new q85(jSONArray.getJSONObject(i2));
            long j2 = q85Var.e;
            long j3 = j + j2;
            if (!((j2 ^ j) < 0) && !((j ^ j3) >= 0)) {
                throw new ArithmeticException();
            }
            arrayList.add(q85Var);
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
        mo2 mo2Var = new mo2(R.drawable.wallet_gram_small, 2);
        mo2Var.d = false;
        mo2Var.c(ol.M(16.0f));
        spannableStringBuilder.setSpan(mo2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    public static LinearLayout b(Context context, CharSequence charSequence, CharSequence charSequence2, SpannableStringBuilder spannableStringBuilder, String str, stb stbVar) {
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setPadding(ol.M(12.0f), ol.M(5.0f), ol.M(12.0f), ol.M(5.0f));
        ImageView imageView = new ImageView(context);
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TL_BR, new int[]{-14899731, -15431455});
        gradientDrawable.setShape(1);
        imageView.setBackground(gradientDrawable);
        imageView.setImageResource(R.drawable.mini_gram_24);
        imageView.setPadding(ol.M(7.0f), ol.M(7.0f), ol.M(7.0f), ol.M(7.0f));
        linearLayout.addView(imageView, tye.q(46, 46, 0.0f, 16, 0, 0, 12, 0));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(48);
        TextView textView = new TextView(context);
        op8.v(textView, 1, 16.0f);
        int i = xtb.G6;
        vub.X(textView, i, stbVar);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        textView.setText(charSequence);
        LinearLayout.LayoutParams o = tye.o(-1, -2);
        o.weight = 0.0f;
        linearLayout2.addView(textView, o);
        if (!TextUtils.isEmpty(charSequence2)) {
            TextView textView2 = new TextView(context);
            textView2.setTextSize(1, 14.0f);
            vub.X(textView2, xtb.z6, stbVar);
            textView2.setSingleLine(true);
            textView2.setEllipsize(TextUtils.TruncateAt.END);
            textView2.setText(charSequence2);
            linearLayout2.addView(textView2, tye.k(0.0f, 3.0f, 0.0f, 0.0f, -1, -2));
        }
        if (!TextUtils.isEmpty(str)) {
            TextView textView3 = new TextView(context);
            s77 s77Var = new s77(0, false, false, null);
            s77Var.x = false;
            s77Var.w = Integer.valueOf(xtb.v0(xtb.am, stbVar));
            textView3.setBackground(s77Var);
            textView3.setPadding(ol.M(19.0f), ol.M(9.0f), ol.M(15.0f), ol.M(8.0f));
            textView3.setTextSize(1, 15.0f);
            vub.X(textView3, i, stbVar);
            textView3.setMaxLines(2);
            textView3.setText(str);
            linearLayout2.addView(textView3, tye.k(0.0f, 6.0f, 0.0f, 0.0f, -2, -2));
        }
        linearLayout.addView(linearLayout2, tye.p(0, -2, 1.0f, 16));
        if (!TextUtils.isEmpty(spannableStringBuilder)) {
            TextView textView4 = new TextView(context);
            textView4.setTypeface(ol.o());
            textView4.setTextSize(1, 14.0f);
            textView4.setGravity(21);
            textView4.setText(spannableStringBuilder);
            if (spannableStringBuilder.toString().startsWith("+")) {
                i = xtb.lk;
            }
            vub.X(textView4, i, stbVar);
            linearLayout.addView(textView4, tye.q(-2, -2, 0.0f, 16, 8, 0, 0, 0));
        }
        return linearLayout;
    }

    public static JSONObject f(m65 m65Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, byte[] bArr2, int i) {
        if (tonconnectsession.client_id == null) {
            of6.i("Missing registered session key");
            return null;
        }
        JSONObject jSONObject = new JSONObject(WalletEngine2.tonConnectCrypto(m65Var, tonconnectsession, str, bArr, new JSONObject().put("decrypt", Base64.encodeToString(bArr2, 2))).getString("plaintext"));
        Object obj = jSONObject.get("id");
        if (!(obj instanceof String) || !((String) obj).matches("[\\x20-\\x7e]{1,100}")) {
            of6.i("Request ID must contain 1–100 printable ASCII characters");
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

    public static TextView g(Context context, String str, stb stbVar) {
        TextView textView = new TextView(context);
        op8.v(textView, 1, 14.0f);
        vub.X(textView, xtb.Fi, stbVar);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) str);
        textView.setText(spannableStringBuilder);
        return textView;
    }

    public static String h(String str, Exception exc) {
        ve4.e("[gram-wallet] TON Connect ".concat(str), exc);
        String message = exc.getMessage();
        return (message == null || message.isEmpty()) ? exc.getClass().getSimpleName() : message;
    }

    public static SpannableStringBuilder j(long j) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        SpannableString spannableString = new SpannableString("GRAM");
        spannableString.setSpan(new mo2(R.drawable.wallet_gram_large, 0), 0, spannableString.length(), 33);
        spannableStringBuilder.append((CharSequence) spannableString).append((CharSequence) " ");
        spannableStringBuilder.append((CharSequence) c.s(-j, true)).append((CharSequence) " ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) pf6.M0(2131749279, null));
        spannableStringBuilder.setSpan(new ForegroundColorSpan(-9577217), length, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    public static String k(long j, long j2) {
        StringBuilder o = op8.o(j, "tonconnect_reply.", ".");
        o.append(j2);
        return o.toString();
    }

    public static void m(String str, String str2) {
        if (str2 != null) {
            ve4.d("[gram-wallet] TON Connect " + str + ": " + str2);
        }
    }

    public static String n(String str) {
        URI create = URI.create(str);
        if ("https".equalsIgnoreCase(create.getScheme()) && create.getHost() != null) {
            return create.getHost().toLowerCase(Locale.ROOT);
        }
        of6.i("Manifest URL must use HTTPS and include a host");
        return null;
    }

    public static void q(Context context, int i, long j, int i2, stb stbVar, u96 u96Var) {
        c D = c.D(i);
        s85 s85Var = D.g;
        y75 y75Var = new y75(context, i, D, stbVar, u96Var);
        if (s85Var.h || s85Var.g != null) {
            y75Var.a(null, "A TON Connect request is already open");
            return;
        }
        String string = zg7.s1(s85Var.a).Y3.getString(k(j, i2), null);
        if (string == null) {
            s85Var.h = true;
            s85Var.b.D0(new ub7((Object) s85Var, j, (Object) y75Var, i2, (byte) 6));
            return;
        }
        s85Var.h = true;
        u65 u65Var = new u65(s85Var, y75Var, (byte) 3);
        try {
            s85Var.E(j, i2, new JSONObject(string), u65Var);
        } catch (Exception e) {
            u65Var.a(h("restore response", e));
        }
    }

    public static p85 r(m65 m65Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, String str2, String str3, String str4, TL_wallet.tonConnectChallenge tonconnectchallenge, int i) {
        JSONObject jSONObject = new JSONObject(str2);
        if (!str3.equals(jSONObject.getString("manifestUrl"))) {
            of6.i("Manifest URL changed");
            return null;
        }
        String n = n(str3);
        TL_wallet.tonConnectManifest tonconnectmanifest = tonconnectsession.manifest;
        if (tonconnectmanifest != null && n.equals(n(tonconnectmanifest.url))) {
            return s(m65Var, tonconnectsession, str, bArr, jSONObject.getJSONArray("items"), n, str4, tonconnectchallenge, i);
        }
        of6.i("Manifest domain does not match the connection request");
        return null;
    }

    public static p85 s(m65 m65Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, JSONArray jSONArray, String str2, String str3, TL_wallet.tonConnectChallenge tonconnectchallenge, int i) {
        JSONObject jSONObject;
        String str4;
        int i2;
        String str5;
        String str6;
        m65 m65Var2 = m65Var;
        JSONArray jSONArray2 = jSONArray;
        if (jSONArray2.length() == 0) {
            of6.i("Empty connect request");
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
                    of6.i("Missing ton_addr item");
                    return null;
                }
                if (tonconnectchallenge != null) {
                    put.put("challenge", Base64.encodeToString(tonconnectchallenge.challenge, 2));
                }
                JSONObject jSONObject2 = WalletEngine2.tonConnectCrypto(m65Var2, tonconnectsession, str, bArr, put);
                if (tonconnectchallenge == null) {
                    return new p85(jSONObject2);
                }
                if (tonconnectchallenge.event_id < 0) {
                    of6.i("Invalid connect event ID");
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
                        JSONObject jSONObject4 = WalletEngine2.tonConnectCrypto(m65Var2, tonconnectsession, str, bArr, new JSONObject().put("proofDomain", str2).put("proofPayload", string2).put("timestamp", i));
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
                    m65Var2 = m65Var;
                    jSONArray2 = jSONArray;
                    str9 = str4;
                    str7 = str5;
                    str8 = str6;
                    jSONObject2 = jSONObject;
                }
                JSONObject jSONObject5 = jSONObject2;
                JSONObject put2 = new JSONObject().put("event", "connect").put("id", tonconnectchallenge.event_id).put("payload", new JSONObject().put("items", jSONArray3).put("device", new JSONObject().put("platform", "android").put("appName", "telegram").put("appVersion", d21.c).put("maxProtocolVersion", 2).put("features", new JSONArray().put(new JSONObject().put("name", "SendTransaction").put("maxMessages", es7.d4)).put(new JSONObject().put("name", "SignMessage").put("maxMessages", es7.d4)).put(new JSONObject().put("name", "SignData").put("types", new JSONArray().put("text").put("binary").put("cell"))))));
                if (str3 != null) {
                    put2.put("response", new JSONObject().put("error", new JSONObject().put("code", 400).put("message", "Embedded request is not supported")));
                }
                JSONObject jSONObject6 = WalletEngine2.tonConnectCrypto(m65Var, tonconnectsession, str, bArr, new JSONObject().put("encrypt", put2));
                jSONObject6.put("challengeAnswer", jSONObject5.getString("challengeAnswer"));
                p85 p85Var = new p85(jSONObject6);
                p85Var.d = walletownershipproof;
                return p85Var;
            }
            JSONObject jSONObject7 = jSONArray2.getJSONObject(i3);
            int i5 = i3;
            if (!hashSet.add(jSONObject7.getString("name"))) {
                of6.i("Duplicate connect item");
                return null;
            }
            if ("ton_addr".equals(jSONObject7.getString("name")) && jSONObject7.has("network") && !"-239".equals(jSONObject7.getString("network"))) {
                of6.i("Requested network does not match the wallet network");
                return null;
            }
            if ("ton_proof".equals(jSONObject7.getString("name"))) {
                if (str2.replaceFirst("\\.$", "").equals("telegram.org")) {
                    of6.i("The telegram.org proof domain is reserved for wallet import");
                    return null;
                }
                jSONObject7.getString("payload");
            }
            i3 = i5 + 1;
        }
    }

    public static p85 t(m65 m65Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, long j) {
        if (j < 0 || tonconnectsession.client_id == null) {
            of6.i("Invalid disconnect session or event ID");
            return null;
        }
        return new p85(WalletEngine2.tonConnectCrypto(m65Var, tonconnectsession, str, bArr, new JSONObject().put("encrypt", new JSONObject().put("event", "disconnect").put("id", j).put("payload", new JSONObject()))));
    }

    public static TextView v(Context context, CharSequence charSequence, int i, stb stbVar) {
        TextView textView = new TextView(context);
        textView.setText(charSequence);
        textView.setTextSize(1, i);
        vub.X(textView, xtb.G6, stbVar);
        textView.setGravity(17);
        return textView;
    }

    public static boolean w(n85 n85Var) {
        if (n85Var != null) {
            try {
                JSONArray jSONArray = new JSONObject(n85Var.a).getJSONArray("items");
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
        of6.i(str.concat(" must be a string"));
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
        StringBuilder p = op8.p("[gram-wallet] TON Connect ", str, ": ");
        p.append(tL_error == null ? "" : dn9.l(new StringBuilder("code="), tL_error.code, " "));
        p.append(str2);
        ve4.d(p.toString());
        return str2;
    }

    public final boolean A(o85 o85Var) {
        if (o85Var.q) {
            return false;
        }
        String str = o85Var.h;
        c cVar = this.b;
        return Objects.equals(str, cVar.y()) && Arrays.equals(o85Var.g, cVar.E());
    }

    public final void B(o85 o85Var, m65 m65Var, qic qicVar) {
        WalletEngine2 walletEngine2 = this.b.b;
        if (walletEngine2 != null) {
            boolean A = A(o85Var);
            int i = o85Var.b;
            TL_wallet.tonConnectSession tonconnectsession = o85Var.a;
            if (A && !i(o85Var)) {
                String string = zg7.s1(this.a).Y3.getString(k(tonconnectsession.id, i).concat(".transfer"), null);
                if (string == null) {
                    walletEngine2.prepareTonConnectTransfer(m65Var, o85Var.f, "ton-connect:" + tonconnectsession.id + ":" + i, new lv0((Object) this, (Object) o85Var, (Object) m65Var, (Object) qicVar, (byte) 9));
                    return;
                }
                try {
                    JSONObject jSONObject = new JSONObject(string);
                    TL_wallet.sendTransfer sendtransfer = new TL_wallet.sendTransfer();
                    sendtransfer.user_id = new TLRPC.TL_inputUserEmpty();
                    sendtransfer.data_normal = Base64.decode(jSONObject.getString("boc"), 2);
                    sendtransfer.random_id = jSONObject.getLong("randomId");
                    this.f.sendRequestTyped(sendtransfer, new pc((byte) 0), new qn1(this, qicVar, o85Var, m65Var, sendtransfer, (byte) 6));
                    return;
                } catch (Exception e) {
                    qicVar.a(h("restore transfer", e));
                    return;
                }
            }
        }
        y(o85Var, m65Var, null, 0, "Wallet unavailable or request expired", qicVar);
    }

    public final void E(long j, int i, JSONObject jSONObject, qic qicVar) {
        TL_wallet.tonConnectSubmitResponse tonconnectsubmitresponse = new TL_wallet.tonConnectSubmitResponse();
        tonconnectsubmitresponse.session_id = j;
        tonconnectsubmitresponse.msg_id = i;
        tonconnectsubmitresponse.trace_id = jSONObject.optString("traceId", null);
        tonconnectsubmitresponse.body = Base64.decode(jSONObject.optString("body"), 2);
        this.f.sendRequestTyped(tonconnectsubmitresponse, new pc((byte) 0), new ug(this, qicVar, jSONObject, j, i));
    }

    public final boolean c(n85 n85Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr) {
        TL_wallet.tonConnectManifest tonconnectmanifest;
        TL_wallet.tonConnectSession tonconnectsession2 = n85Var.e;
        if (tonconnectsession2.closed || tonconnectsession2.closing || tonconnectsession2.manifest_error != null || (tonconnectmanifest = tonconnectsession2.manifest) == null || !Objects.equals(tonconnectmanifest.url, tonconnectsession.manifest.url) || !Objects.equals(n85Var.e.manifest.name, tonconnectsession.manifest.name)) {
            return false;
        }
        TLRPC.WebDocument webDocument = n85Var.e.manifest.icon;
        TLRPC.WebDocument webDocument2 = tonconnectsession.manifest.icon;
        if ((webDocument != webDocument2 && (webDocument == null || webDocument2 == null || !Objects.equals(webDocument.url, webDocument2.url))) || !Arrays.equals(n85Var.e.nonce, tonconnectsession.nonce)) {
            return false;
        }
        c cVar = this.b;
        return str.equals(cVar.y()) && Arrays.equals(bArr, cVar.E());
    }

    public final void d(int i, long j, qic qicVar) {
        long j2 = i;
        zg7.s1(this.a).Y3.edit().remove(k(j, j2)).remove(k(j, j2).concat(".transfer")).apply();
        o85 o85Var = this.g;
        if (o85Var != null && o85Var.a.id == j && o85Var.b == i) {
            o85Var.n = true;
        }
        qicVar.a(null);
    }

    public final void e(o85 o85Var, boolean z, qic qicVar) {
        boolean z2 = o85Var.m;
        TL_wallet.tonConnectSession tonconnectsession = o85Var.a;
        if (z2) {
            return;
        }
        if (o85Var.n || i(o85Var) || !A(o85Var) || !(z || o85Var.l >= 0 || "disconnect".equals(o85Var.e) || o85Var.p)) {
            qicVar.a("Request expired, was processed, or the wallet changed");
            return;
        }
        o85Var.m = true;
        st stVar = new st(this, o85Var, qicVar, (byte) 23);
        String string = zg7.s1(this.a).Y3.getString(k(tonconnectsession.id, o85Var.b), null);
        if (string == null) {
            this.b.F(true, false, false, new y55(this, stVar, o85Var, z, (byte) 1));
            return;
        }
        try {
            try {
                E(tonconnectsession.id, o85Var.b, new JSONObject(string), stVar);
            } catch (Exception e) {
                e = e;
                stVar = stVar;
                stVar.a(h("restore response", e));
            }
        } catch (Exception e2) {
            e = e2;
        }
    }

    public final boolean i(o85 o85Var) {
        long currentTime = this.f.getCurrentTime();
        if (o85Var.c <= currentTime) {
            return true;
        }
        r85 r85Var = o85Var.f;
        if (r85Var == null) {
            return false;
        }
        long j = r85Var.a;
        return j != 0 && j <= currentTime;
    }

    public final /* synthetic */ void l(TL_wallet.tonConnectSession tonconnectsession, String str, a82 a82Var) {
        if (this.c.remove(Long.valueOf(tonconnectsession.id))) {
            if (str == null) {
                Collection.-EL.removeIf(this.d, new t75(tonconnectsession, (byte) 1));
                this.b.W();
            }
            a82Var.a(str);
        }
    }

    public final void o(int i, long j) {
        o85 o85Var = this.g;
        if (o85Var == null || o85Var.a.id != j || o85Var.b != i || o85Var.m) {
            return;
        }
        o85Var.n = true;
        Runnable runnable = o85Var.r;
        if (runnable != null) {
            runnable.run();
        }
    }

    public final void p(TL_wallet.tonConnectSession tonconnectsession) {
        TL_wallet.tonConnectManifest tonconnectmanifest;
        TL_wallet.tonConnectManifest tonconnectmanifest2;
        TLRPC.WebDocument webDocument;
        TLRPC.WebDocument webDocument2;
        t75 t75Var = new t75(tonconnectsession, (byte) 0);
        ArrayList arrayList = this.d;
        Collection.-EL.removeIf(arrayList, t75Var);
        if (!tonconnectsession.closed) {
            arrayList.add(tonconnectsession);
        }
        o85 o85Var = this.g;
        if (o85Var != null) {
            TL_wallet.tonConnectSession tonconnectsession2 = o85Var.a;
            if (tonconnectsession2.id == tonconnectsession.id && (tonconnectsession.closed || tonconnectsession.closing || !Objects.equals(tonconnectsession.client_id, tonconnectsession2.client_id) || !Arrays.equals(tonconnectsession.nonce, tonconnectsession2.nonce) || (tonconnectmanifest = tonconnectsession.manifest) == null || (tonconnectmanifest2 = tonconnectsession2.manifest) == null || !Objects.equals(tonconnectmanifest.url, tonconnectmanifest2.url) || !Objects.equals(tonconnectsession.manifest.name, tonconnectsession2.manifest.name) || ((webDocument = tonconnectsession.manifest.icon) != (webDocument2 = tonconnectsession2.manifest.icon) && (webDocument == null || webDocument2 == null || !Objects.equals(webDocument.url, webDocument2.url))))) {
                o85Var.q = true;
                o(o85Var.b, tonconnectsession.id);
            }
        }
        es7.f(this.a).k(es7.c4, this.b, tonconnectsession);
    }

    public final void u(o85 o85Var) {
        o85Var.r = null;
        if (o85Var.m || this.g != o85Var) {
            return;
        }
        this.g = null;
    }

    public final void y(o85 o85Var, m65 m65Var, Object obj, int i, String str, qic qicVar) {
        Utilities.e.c(new du((Object) this, (Object) o85Var, i, obj, (Object) str, (Object) m65Var, (Object) qicVar, (byte) 6));
    }
}
