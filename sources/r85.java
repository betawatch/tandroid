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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class r85 {
    public final int a;
    public final c b;
    public final HashSet c = new HashSet();
    public final ArrayList d = new ArrayList();
    public int e;
    public final ConnectionsManager f;
    public n85 g;
    public boolean h;

    public r85(c cVar) {
        this.e = -1;
        int i = cVar.a;
        this.a = i;
        this.b = cVar;
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
        this.f = connectionsManager;
        if (this.e >= 0) {
            return;
        }
        this.e = connectionsManager.sendRequestTyped(new TL_wallet.tonConnectGetSessions(), new pc((byte) 0), new yw4((Object) this, (byte) 8));
    }

    public static String C(String str) {
        if (TextUtils.isEmpty(str)) {
            return of6.M0(2131742530, null);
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
    /* JADX WARN: Type inference failed for: r2v27, types: [t75, zr7] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static lp7 D(Context context, final int i, final m85 m85Var, final TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest, final rtb rtbVar, final f85 f85Var, final Runnable runnable) {
        TLRPC.WebDocument webDocument;
        boolean z;
        TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr;
        String K0;
        String M0;
        kxc kxcVar;
        boolean isAttachedToWindow;
        int i2;
        TextView textView;
        c cVar;
        final c D = c.D(i);
        boolean z2 = tL_urlAuthResultRequest != null;
        final TL_wallet.tonConnectSession tonconnectsession = z2 ? null : m85Var.e;
        TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr2 = {null};
        LinearLayout j = cn9.j(context, 1);
        FrameLayout frameLayout = new FrameLayout(context);
        final ImageView k = ig4.k(context, R.drawable.ic_ab_close);
        k.setScaleType(ImageView.ScaleType.CENTER);
        int i3 = wtb.i6;
        eg0 f0 = wtb.f0(wtb.v0(i3, rtbVar), 1, -1);
        qub M = uub.M(i3);
        k.setBackground(f0);
        uub.j(k, f0, null, M, rtbVar);
        int i4 = wtb.G6;
        uub.s(k, i4, rtbVar, PorterDuff.Mode.SRC_IN);
        d5f.a(k);
        frameLayout.addView(k, sye.d(48, 48.0f, 51, 4.0f, 0.0f, 0.0f, 0.0f));
        af0 af0Var = new af0(context);
        af0Var.setRoundRadius(ol.M(38.0f));
        if (z2) {
            oc0 oc0Var = new oc0((rtb) null);
            oc0Var.q(tL_urlAuthResultRequest.bot);
            af0Var.g(tL_urlAuthResultRequest.bot, oc0Var);
        } else {
            TL_wallet.tonConnectManifest tonconnectmanifest = tonconnectsession.manifest;
            if (tonconnectmanifest != null && (webDocument = tonconnectmanifest.icon) != null) {
                z = z2;
                inputtonconnectoauthsessionArr = inputtonconnectoauthsessionArr2;
                af0Var.q(cr5.p(a4d.c(webDocument)), "76_76", null, tonconnectsession.manifest);
                frameLayout.addView(af0Var, sye.d(76, 76.0f, 49, 0.0f, 32.0f, 0.0f, 0.0f));
                j.addView(frameLayout, sye.o(-1, -2));
                TextView textView2 = new TextView(context);
                textView2.setTypeface(ol.o());
                textView2.setTextSize(1, 20.0f);
                textView2.setGravity(17);
                if (z) {
                    TL_wallet.tonConnectManifest tonconnectmanifest2 = tonconnectsession.manifest;
                    if (tonconnectmanifest2 != null) {
                        textView2.setText(of6.V(null, null, 2131742797, tonconnectmanifest2.name));
                    } else {
                        textView2.setText(of6.M0(2131742796, null));
                    }
                } else {
                    textView2.setText(of6.V(null, null, 2131742797, lhc.r(tL_urlAuthResultRequest.bot)));
                }
                uub.X(textView2, i4, rtbVar);
                j.addView(textView2, sye.t(-2, -2, 49, 36, 16, 36, 0));
                K0 = !z ? tL_urlAuthResultRequest.domain : ol.K0(m85Var.b, false);
                if (!TextUtils.isEmpty(K0)) {
                    j.addView(g(context, K0, rtbVar), sye.t(-2, -2, 49, 36, 6, 36, 0));
                }
                TextView textView3 = new TextView(context);
                textView3.setTextSize(1, 14.0f);
                textView3.setGravity(17);
                if (!z) {
                    D.g.getClass();
                    if (!w(m85Var)) {
                        M0 = of6.M0(2131742800, null);
                        textView3.setText(M0);
                        uub.X(textView3, i4, rtbVar);
                        j.addView(textView3, sye.t(-2, -2, 49, 36, 16, 36, 28));
                        FrameLayout frameLayout2 = new FrameLayout(context);
                        j.addView(frameLayout2, sye.k(0.0f, -12.0f, 0.0f, -12.0f, -1, -2));
                        kxcVar = new kxc(context, R.drawable.wallet_card_qr, 46);
                        kxcVar.l(D);
                        isAttachedToWindow = kxcVar.isAttachedToWindow();
                        i2 = ds7.c4;
                        if (isAttachedToWindow || (cVar = kxcVar.a0) == null) {
                            textView = textView3;
                        } else {
                            textView = textView3;
                            int i5 = kxcVar.W;
                            if (i5 != i || cVar != D) {
                                ds7.f(i5).n(kxcVar, i2);
                            }
                        }
                        kxcVar.W = i;
                        kxcVar.a0 = D;
                        if (kxcVar.isAttachedToWindow() && kxcVar.a0 != null) {
                            ds7.f(i).b(kxcVar, i2);
                        }
                        frameLayout2.addView(kxcVar);
                        TextView textView4 = new TextView(context);
                        textView4.setTextSize(1, 14.0f);
                        cn9.q(textView4, 17, null, 2131742799);
                        uub.X(textView4, wtb.z6, rtbVar);
                        j.addView(textView4, sye.t(-2, -2, 49, 36, 16, 36, 28));
                        LinearLayout linearLayout = new LinearLayout(context);
                        linearLayout.setOrientation(0);
                        linearLayout.setPadding(ol.M(16.0f), 0, ol.M(16.0f), 0);
                        j.addView(linearLayout, sye.k(0.0f, 0.0f, 0.0f, 16.0f, -1, -2));
                        final a61 a61Var = new a61(rtbVar, context, true);
                        a61Var.setRoundRadius(24);
                        a61Var.e();
                        a61Var.setText(of6.M0(2131742816, null));
                        linearLayout.addView(a61Var, sye.m(1.0f, 0, 44, 0, 6, 0));
                        final a61 i6 = ttb.i(24, rtbVar, context, true);
                        i6.setText(of6.M0(2131742801, null));
                        linearLayout.addView(i6, sye.m(1.0f, 0, 44, 6, 0, 0));
                        final lp7 lp7Var = new lp7(context, j, rtbVar);
                        lp7Var.x0 = new k85(i6);
                        final boolean z3 = z;
                        final ku6 ku6Var = new ku6(z3, i6, D, tonconnectsession, m85Var, textView2, af0Var, textView);
                        final ?? r2 = new zr7() { // from class: t75
                            @Override // zr7
                            public final void didReceivedNotification(int i7, int i8, Object[] objArr) {
                                if (!z3 && objArr.length > 1) {
                                    Object obj = objArr[1];
                                    if (obj instanceof TL_wallet.tonConnectSession) {
                                        TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj;
                                        if (tonconnectsession2.id == tonconnectsession.id) {
                                            m85Var.e = tonconnectsession2;
                                        }
                                    }
                                }
                                ku6Var.run();
                            }
                        };
                        ds7.f(i).a(r2, i2);
                        ku6Var.run();
                        final boolean[] zArr = {false};
                        final TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr3 = inputtonconnectoauthsessionArr;
                        lp7Var.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: u75
                            @Override // android.content.DialogInterface.OnDismissListener
                            public final void onDismiss(DialogInterface dialogInterface) {
                                TL_wallet.inputTonConnectOauthSession inputtonconnectoauthsession;
                                ds7.f(i).n(r2, ds7.c4);
                                boolean[] zArr2 = zArr;
                                if (zArr2[0]) {
                                    return;
                                }
                                zArr2[0] = true;
                                if (!z3 || (inputtonconnectoauthsession = inputtonconnectoauthsessionArr3[0]) == null) {
                                    runnable.run();
                                } else {
                                    f85Var.a(inputtonconnectoauthsession);
                                }
                            }
                        });
                        lp7Var.show();
                        k.setOnClickListener(new v75(lp7Var, (byte) 0));
                        a61Var.setOnClickListener(new ig3(i6, lp7Var, (byte) 21));
                        final TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr4 = inputtonconnectoauthsessionArr;
                        i6.setOnClickListener(new View.OnClickListener() { // from class: w75
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                c cVar2 = D;
                                r85 r85Var = cVar2.g;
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
                                f85 f85Var2 = new f85(a61Var2, a61Var3, imageView, lp7Var, rtbVar, ku6Var, (byte) 0);
                                if (!z3) {
                                    r85Var.getClass();
                                    ol.d3(new oh4((Object) r85Var, (Object) m85Var, (Object) f85Var2, (byte) 18));
                                    return;
                                }
                                String y = cVar2.y();
                                byte[] E = cVar2.E();
                                byte[] bArr = E == null ? null : (byte[]) E.clone();
                                gg2 gg2Var = new gg2((Object) inputtonconnectoauthsessionArr4, (Object) f85Var2, (byte) 22);
                                r85Var.getClass();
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
                                    r85Var.f.sendRequestTyped(tonconnectcreatesession, new pc(b), new r75(r85Var, (Object) gg2Var, (TLObject) tL_urlAuthResultRequest2, y, bArr, (Object) put, (byte) 2));
                                } catch (JSONException e) {
                                    gg2Var.a(null, r85.h("prepare OAuth request", e));
                                }
                            }
                        });
                        return lp7Var;
                    }
                }
                M0 = of6.M0(2131742798, null);
                textView3.setText(M0);
                uub.X(textView3, i4, rtbVar);
                j.addView(textView3, sye.t(-2, -2, 49, 36, 16, 36, 28));
                FrameLayout frameLayout22 = new FrameLayout(context);
                j.addView(frameLayout22, sye.k(0.0f, -12.0f, 0.0f, -12.0f, -1, -2));
                kxcVar = new kxc(context, R.drawable.wallet_card_qr, 46);
                kxcVar.l(D);
                isAttachedToWindow = kxcVar.isAttachedToWindow();
                i2 = ds7.c4;
                if (isAttachedToWindow) {
                }
                textView = textView3;
                kxcVar.W = i;
                kxcVar.a0 = D;
                if (kxcVar.isAttachedToWindow()) {
                    ds7.f(i).b(kxcVar, i2);
                }
                frameLayout22.addView(kxcVar);
                TextView textView42 = new TextView(context);
                textView42.setTextSize(1, 14.0f);
                cn9.q(textView42, 17, null, 2131742799);
                uub.X(textView42, wtb.z6, rtbVar);
                j.addView(textView42, sye.t(-2, -2, 49, 36, 16, 36, 28));
                LinearLayout linearLayout2 = new LinearLayout(context);
                linearLayout2.setOrientation(0);
                linearLayout2.setPadding(ol.M(16.0f), 0, ol.M(16.0f), 0);
                j.addView(linearLayout2, sye.k(0.0f, 0.0f, 0.0f, 16.0f, -1, -2));
                final a61 a61Var2 = new a61(rtbVar, context, true);
                a61Var2.setRoundRadius(24);
                a61Var2.e();
                a61Var2.setText(of6.M0(2131742816, null));
                linearLayout2.addView(a61Var2, sye.m(1.0f, 0, 44, 0, 6, 0));
                final a61 i62 = ttb.i(24, rtbVar, context, true);
                i62.setText(of6.M0(2131742801, null));
                linearLayout2.addView(i62, sye.m(1.0f, 0, 44, 6, 0, 0));
                final lp7 lp7Var2 = new lp7(context, j, rtbVar);
                lp7Var2.x0 = new k85(i62);
                final boolean z32 = z;
                final ku6 ku6Var2 = new ku6(z32, i62, D, tonconnectsession, m85Var, textView2, af0Var, textView);
                final t75 r22 = new zr7() { // from class: t75
                    @Override // zr7
                    public final void didReceivedNotification(int i7, int i8, Object[] objArr) {
                        if (!z32 && objArr.length > 1) {
                            Object obj = objArr[1];
                            if (obj instanceof TL_wallet.tonConnectSession) {
                                TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj;
                                if (tonconnectsession2.id == tonconnectsession.id) {
                                    m85Var.e = tonconnectsession2;
                                }
                            }
                        }
                        ku6Var2.run();
                    }
                };
                ds7.f(i).a(r22, i2);
                ku6Var2.run();
                final boolean[] zArr2 = {false};
                final TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr32 = inputtonconnectoauthsessionArr;
                lp7Var2.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: u75
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        TL_wallet.inputTonConnectOauthSession inputtonconnectoauthsession;
                        ds7.f(i).n(r22, ds7.c4);
                        boolean[] zArr22 = zArr2;
                        if (zArr22[0]) {
                            return;
                        }
                        zArr22[0] = true;
                        if (!z32 || (inputtonconnectoauthsession = inputtonconnectoauthsessionArr32[0]) == null) {
                            runnable.run();
                        } else {
                            f85Var.a(inputtonconnectoauthsession);
                        }
                    }
                });
                lp7Var2.show();
                k.setOnClickListener(new v75(lp7Var2, (byte) 0));
                a61Var2.setOnClickListener(new ig3(i62, lp7Var2, (byte) 21));
                final TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr42 = inputtonconnectoauthsessionArr;
                i62.setOnClickListener(new View.OnClickListener() { // from class: w75
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        c cVar2 = D;
                        r85 r85Var = cVar2.g;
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
                        f85 f85Var2 = new f85(a61Var22, a61Var3, imageView, lp7Var2, rtbVar, ku6Var2, (byte) 0);
                        if (!z32) {
                            r85Var.getClass();
                            ol.d3(new oh4((Object) r85Var, (Object) m85Var, (Object) f85Var2, (byte) 18));
                            return;
                        }
                        String y = cVar2.y();
                        byte[] E = cVar2.E();
                        byte[] bArr = E == null ? null : (byte[]) E.clone();
                        gg2 gg2Var = new gg2((Object) inputtonconnectoauthsessionArr42, (Object) f85Var2, (byte) 22);
                        r85Var.getClass();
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
                            r85Var.f.sendRequestTyped(tonconnectcreatesession, new pc(b), new r75(r85Var, (Object) gg2Var, (TLObject) tL_urlAuthResultRequest2, y, bArr, (Object) put, (byte) 2));
                        } catch (JSONException e) {
                            gg2Var.a(null, r85.h("prepare OAuth request", e));
                        }
                    }
                });
                return lp7Var2;
            }
        }
        z = z2;
        inputtonconnectoauthsessionArr = inputtonconnectoauthsessionArr2;
        frameLayout.addView(af0Var, sye.d(76, 76.0f, 49, 0.0f, 32.0f, 0.0f, 0.0f));
        j.addView(frameLayout, sye.o(-1, -2));
        TextView textView22 = new TextView(context);
        textView22.setTypeface(ol.o());
        textView22.setTextSize(1, 20.0f);
        textView22.setGravity(17);
        if (z) {
        }
        uub.X(textView22, i4, rtbVar);
        j.addView(textView22, sye.t(-2, -2, 49, 36, 16, 36, 0));
        if (!z) {
        }
        if (!TextUtils.isEmpty(K0)) {
        }
        TextView textView32 = new TextView(context);
        textView32.setTextSize(1, 14.0f);
        textView32.setGravity(17);
        if (!z) {
        }
        M0 = of6.M0(2131742798, null);
        textView32.setText(M0);
        uub.X(textView32, i4, rtbVar);
        j.addView(textView32, sye.t(-2, -2, 49, 36, 16, 36, 28));
        FrameLayout frameLayout222 = new FrameLayout(context);
        j.addView(frameLayout222, sye.k(0.0f, -12.0f, 0.0f, -12.0f, -1, -2));
        kxcVar = new kxc(context, R.drawable.wallet_card_qr, 46);
        kxcVar.l(D);
        isAttachedToWindow = kxcVar.isAttachedToWindow();
        i2 = ds7.c4;
        if (isAttachedToWindow) {
        }
        textView = textView32;
        kxcVar.W = i;
        kxcVar.a0 = D;
        if (kxcVar.isAttachedToWindow()) {
        }
        frameLayout222.addView(kxcVar);
        TextView textView422 = new TextView(context);
        textView422.setTextSize(1, 14.0f);
        cn9.q(textView422, 17, null, 2131742799);
        uub.X(textView422, wtb.z6, rtbVar);
        j.addView(textView422, sye.t(-2, -2, 49, 36, 16, 36, 28));
        LinearLayout linearLayout22 = new LinearLayout(context);
        linearLayout22.setOrientation(0);
        linearLayout22.setPadding(ol.M(16.0f), 0, ol.M(16.0f), 0);
        j.addView(linearLayout22, sye.k(0.0f, 0.0f, 0.0f, 16.0f, -1, -2));
        final a61 a61Var22 = new a61(rtbVar, context, true);
        a61Var22.setRoundRadius(24);
        a61Var22.e();
        a61Var22.setText(of6.M0(2131742816, null));
        linearLayout22.addView(a61Var22, sye.m(1.0f, 0, 44, 0, 6, 0));
        final a61 i622 = ttb.i(24, rtbVar, context, true);
        i622.setText(of6.M0(2131742801, null));
        linearLayout22.addView(i622, sye.m(1.0f, 0, 44, 6, 0, 0));
        final lp7 lp7Var22 = new lp7(context, j, rtbVar);
        lp7Var22.x0 = new k85(i622);
        final boolean z322 = z;
        final ku6 ku6Var22 = new ku6(z322, i622, D, tonconnectsession, m85Var, textView22, af0Var, textView);
        final t75 r222 = new zr7() { // from class: t75
            @Override // zr7
            public final void didReceivedNotification(int i7, int i8, Object[] objArr) {
                if (!z322 && objArr.length > 1) {
                    Object obj = objArr[1];
                    if (obj instanceof TL_wallet.tonConnectSession) {
                        TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj;
                        if (tonconnectsession2.id == tonconnectsession.id) {
                            m85Var.e = tonconnectsession2;
                        }
                    }
                }
                ku6Var22.run();
            }
        };
        ds7.f(i).a(r222, i2);
        ku6Var22.run();
        final boolean[] zArr22 = {false};
        final TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr322 = inputtonconnectoauthsessionArr;
        lp7Var22.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: u75
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                TL_wallet.inputTonConnectOauthSession inputtonconnectoauthsession;
                ds7.f(i).n(r222, ds7.c4);
                boolean[] zArr222 = zArr22;
                if (zArr222[0]) {
                    return;
                }
                zArr222[0] = true;
                if (!z322 || (inputtonconnectoauthsession = inputtonconnectoauthsessionArr322[0]) == null) {
                    runnable.run();
                } else {
                    f85Var.a(inputtonconnectoauthsession);
                }
            }
        });
        lp7Var22.show();
        k.setOnClickListener(new v75(lp7Var22, (byte) 0));
        a61Var22.setOnClickListener(new ig3(i622, lp7Var22, (byte) 21));
        final TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr422 = inputtonconnectoauthsessionArr;
        i622.setOnClickListener(new View.OnClickListener() { // from class: w75
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                c cVar2 = D;
                r85 r85Var = cVar2.g;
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
                f85 f85Var2 = new f85(a61Var222, a61Var3, imageView, lp7Var22, rtbVar, ku6Var22, (byte) 0);
                if (!z322) {
                    r85Var.getClass();
                    ol.d3(new oh4((Object) r85Var, (Object) m85Var, (Object) f85Var2, (byte) 18));
                    return;
                }
                String y = cVar2.y();
                byte[] E = cVar2.E();
                byte[] bArr = E == null ? null : (byte[]) E.clone();
                gg2 gg2Var = new gg2((Object) inputtonconnectoauthsessionArr422, (Object) f85Var2, (byte) 22);
                r85Var.getClass();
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
                    r85Var.f.sendRequestTyped(tonconnectcreatesession, new pc(b), new r75(r85Var, (Object) gg2Var, (TLObject) tL_urlAuthResultRequest2, y, bArr, (Object) put, (byte) 2));
                } catch (JSONException e) {
                    gg2Var.a(null, r85.h("prepare OAuth request", e));
                }
            }
        });
        return lp7Var22;
    }

    public static LinearLayout F(Context context, String str, rtb rtbVar) {
        LinearLayout j = cn9.j(context, 1);
        int M = ol.M(16.0f);
        int i = wtb.d6;
        ShapeDrawable b0 = wtb.b0(M, wtb.v0(i, rtbVar));
        qub M2 = uub.M(i);
        j.setBackground(b0);
        uub.j(j, b0, M2, null, rtbVar);
        fj5 fj5Var = new fj5(context, rtbVar);
        fj5Var.setText(str);
        j.addView(fj5Var, sye.o(-1, -2));
        return j;
    }

    public static void G(String str, JSONObject jSONObject) {
        H(str, jSONObject);
        switch (x(TeXSymbolParser.TYPE_ATTR, jSONObject)) {
            case "binary":
                String x = x("bytes", jSONObject);
                if (!x.matches("[A-Za-z0-9+/]*={0,2}") || !Base64.encodeToString(Base64.decode(x, 2), 2).replace("=", "").equals(x.replace("=", ""))) {
                    nf6.i("Invalid base64 data");
                    break;
                }
                break;
            case "cell":
                x("schema", jSONObject);
                if (!WalletEngine2.isValidCellBoc(x("cell", jSONObject))) {
                    nf6.i("Invalid data cell");
                    break;
                }
                break;
            case "text":
                x("text", jSONObject);
                break;
            default:
                nf6.i("Unknown signing data type");
                break;
        }
    }

    public static void H(String str, JSONObject jSONObject) {
        if (jSONObject.has("network") && !"-239".equals(x("network", jSONObject))) {
            nf6.i("Wrong network");
        } else {
            if (!jSONObject.has("from") || WalletEngine2.sameTonConnectAddress(x("from", jSONObject), str)) {
                return;
            }
            nf6.i("Wrong signer");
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
            nf6.i("Invalid or expired transaction");
            return;
        }
        if (jSONObject.has("items")) {
            nf6.i("Structured transactions are not supported");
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
            p85 p85Var = new p85(jSONArray.getJSONObject(i2));
            long j2 = p85Var.e;
            long j3 = j + j2;
            if (!((j2 ^ j) < 0) && !((j ^ j3) >= 0)) {
                throw new ArithmeticException();
            }
            arrayList.add(p85Var);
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

    public static LinearLayout b(Context context, CharSequence charSequence, CharSequence charSequence2, SpannableStringBuilder spannableStringBuilder, String str, rtb rtbVar) {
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
        linearLayout.addView(imageView, sye.q(46, 46, 0.0f, 16, 0, 0, 12, 0));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(48);
        TextView textView = new TextView(context);
        np8.v(textView, 1, 16.0f);
        int i = wtb.G6;
        uub.X(textView, i, rtbVar);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        textView.setText(charSequence);
        LinearLayout.LayoutParams o = sye.o(-1, -2);
        o.weight = 0.0f;
        linearLayout2.addView(textView, o);
        if (!TextUtils.isEmpty(charSequence2)) {
            TextView textView2 = new TextView(context);
            textView2.setTextSize(1, 14.0f);
            uub.X(textView2, wtb.z6, rtbVar);
            textView2.setSingleLine(true);
            textView2.setEllipsize(TextUtils.TruncateAt.END);
            textView2.setText(charSequence2);
            linearLayout2.addView(textView2, sye.k(0.0f, 3.0f, 0.0f, 0.0f, -1, -2));
        }
        if (!TextUtils.isEmpty(str)) {
            TextView textView3 = new TextView(context);
            r77 r77Var = new r77(0, false, false, null);
            r77Var.x = false;
            r77Var.w = Integer.valueOf(wtb.v0(wtb.am, rtbVar));
            textView3.setBackground(r77Var);
            textView3.setPadding(ol.M(19.0f), ol.M(9.0f), ol.M(15.0f), ol.M(8.0f));
            textView3.setTextSize(1, 15.0f);
            uub.X(textView3, i, rtbVar);
            textView3.setMaxLines(2);
            textView3.setText(str);
            linearLayout2.addView(textView3, sye.k(0.0f, 6.0f, 0.0f, 0.0f, -2, -2));
        }
        linearLayout.addView(linearLayout2, sye.p(0, -2, 1.0f, 16));
        if (!TextUtils.isEmpty(spannableStringBuilder)) {
            TextView textView4 = new TextView(context);
            textView4.setTypeface(ol.o());
            textView4.setTextSize(1, 14.0f);
            textView4.setGravity(21);
            textView4.setText(spannableStringBuilder);
            if (spannableStringBuilder.toString().startsWith("+")) {
                i = wtb.lk;
            }
            uub.X(textView4, i, rtbVar);
            linearLayout.addView(textView4, sye.q(-2, -2, 0.0f, 16, 8, 0, 0, 0));
        }
        return linearLayout;
    }

    public static JSONObject f(l65 l65Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, byte[] bArr2, int i) {
        if (tonconnectsession.client_id == null) {
            nf6.i("Missing registered session key");
            return null;
        }
        JSONObject jSONObject = new JSONObject(WalletEngine2.tonConnectCrypto(l65Var, tonconnectsession, str, bArr, new JSONObject().put("decrypt", Base64.encodeToString(bArr2, 2))).getString("plaintext"));
        Object obj = jSONObject.get("id");
        if (!(obj instanceof String) || !((String) obj).matches("[\\x20-\\x7e]{1,100}")) {
            nf6.i("Request ID must contain 1–100 printable ASCII characters");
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

    public static TextView g(Context context, String str, rtb rtbVar) {
        TextView textView = new TextView(context);
        np8.v(textView, 1, 14.0f);
        uub.X(textView, wtb.Fi, rtbVar);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) str);
        textView.setText(spannableStringBuilder);
        return textView;
    }

    public static String h(String str, Exception exc) {
        ue4.e("[gram-wallet] TON Connect ".concat(str), exc);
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
        spannableStringBuilder.append((CharSequence) of6.M0(2131749279, null));
        spannableStringBuilder.setSpan(new ForegroundColorSpan(-9577217), length, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    public static String k(long j, long j2) {
        StringBuilder o = np8.o(j, "tonconnect_reply.", ".");
        o.append(j2);
        return o.toString();
    }

    public static void m(String str, String str2) {
        if (str2 != null) {
            ue4.d("[gram-wallet] TON Connect " + str + ": " + str2);
        }
    }

    public static String n(String str) {
        URI create = URI.create(str);
        if ("https".equalsIgnoreCase(create.getScheme()) && create.getHost() != null) {
            return create.getHost().toLowerCase(Locale.ROOT);
        }
        nf6.i("Manifest URL must use HTTPS and include a host");
        return null;
    }

    public static void q(Context context, int i, long j, int i2, rtb rtbVar, t96 t96Var) {
        c D = c.D(i);
        r85 r85Var = D.g;
        x75 x75Var = new x75(context, i, D, rtbVar, t96Var);
        if (r85Var.h || r85Var.g != null) {
            x75Var.a(null, "A TON Connect request is already open");
            return;
        }
        String string = yg7.s1(r85Var.a).Y3.getString(k(j, i2), null);
        if (string == null) {
            r85Var.h = true;
            r85Var.b.D0(new tb7((Object) r85Var, j, (Object) x75Var, i2, (byte) 6));
            return;
        }
        r85Var.h = true;
        t65 t65Var = new t65(r85Var, x75Var, (byte) 3);
        try {
            r85Var.E(j, i2, new JSONObject(string), t65Var);
        } catch (Exception e) {
            t65Var.a(h("restore response", e));
        }
    }

    public static o85 r(l65 l65Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, String str2, String str3, String str4, TL_wallet.tonConnectChallenge tonconnectchallenge, int i) {
        JSONObject jSONObject = new JSONObject(str2);
        if (!str3.equals(jSONObject.getString("manifestUrl"))) {
            nf6.i("Manifest URL changed");
            return null;
        }
        String n = n(str3);
        TL_wallet.tonConnectManifest tonconnectmanifest = tonconnectsession.manifest;
        if (tonconnectmanifest != null && n.equals(n(tonconnectmanifest.url))) {
            return s(l65Var, tonconnectsession, str, bArr, jSONObject.getJSONArray("items"), n, str4, tonconnectchallenge, i);
        }
        nf6.i("Manifest domain does not match the connection request");
        return null;
    }

    public static o85 s(l65 l65Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, JSONArray jSONArray, String str2, String str3, TL_wallet.tonConnectChallenge tonconnectchallenge, int i) {
        JSONObject jSONObject;
        String str4;
        int i2;
        String str5;
        String str6;
        l65 l65Var2 = l65Var;
        JSONArray jSONArray2 = jSONArray;
        if (jSONArray2.length() == 0) {
            nf6.i("Empty connect request");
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
                    nf6.i("Missing ton_addr item");
                    return null;
                }
                if (tonconnectchallenge != null) {
                    put.put("challenge", Base64.encodeToString(tonconnectchallenge.challenge, 2));
                }
                JSONObject jSONObject2 = WalletEngine2.tonConnectCrypto(l65Var2, tonconnectsession, str, bArr, put);
                if (tonconnectchallenge == null) {
                    return new o85(jSONObject2);
                }
                if (tonconnectchallenge.event_id < 0) {
                    nf6.i("Invalid connect event ID");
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
                        JSONObject jSONObject4 = WalletEngine2.tonConnectCrypto(l65Var2, tonconnectsession, str, bArr, new JSONObject().put("proofDomain", str2).put("proofPayload", string2).put("timestamp", i));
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
                    l65Var2 = l65Var;
                    jSONArray2 = jSONArray;
                    str9 = str4;
                    str7 = str5;
                    str8 = str6;
                    jSONObject2 = jSONObject;
                }
                JSONObject jSONObject5 = jSONObject2;
                JSONObject put2 = new JSONObject().put("event", "connect").put("id", tonconnectchallenge.event_id).put("payload", new JSONObject().put("items", jSONArray3).put("device", new JSONObject().put("platform", "android").put("appName", "telegram").put("appVersion", d21.c).put("maxProtocolVersion", 2).put("features", new JSONArray().put(new JSONObject().put("name", "SendTransaction").put("maxMessages", ds7.d4)).put(new JSONObject().put("name", "SignMessage").put("maxMessages", ds7.d4)).put(new JSONObject().put("name", "SignData").put("types", new JSONArray().put("text").put("binary").put("cell"))))));
                if (str3 != null) {
                    put2.put("response", new JSONObject().put("error", new JSONObject().put("code", 400).put("message", "Embedded request is not supported")));
                }
                JSONObject jSONObject6 = WalletEngine2.tonConnectCrypto(l65Var, tonconnectsession, str, bArr, new JSONObject().put("encrypt", put2));
                jSONObject6.put("challengeAnswer", jSONObject5.getString("challengeAnswer"));
                o85 o85Var = new o85(jSONObject6);
                o85Var.d = walletownershipproof;
                return o85Var;
            }
            JSONObject jSONObject7 = jSONArray2.getJSONObject(i3);
            int i5 = i3;
            if (!hashSet.add(jSONObject7.getString("name"))) {
                nf6.i("Duplicate connect item");
                return null;
            }
            if ("ton_addr".equals(jSONObject7.getString("name")) && jSONObject7.has("network") && !"-239".equals(jSONObject7.getString("network"))) {
                nf6.i("Requested network does not match the wallet network");
                return null;
            }
            if ("ton_proof".equals(jSONObject7.getString("name"))) {
                if (str2.replaceFirst("\\.$", "").equals("telegram.org")) {
                    nf6.i("The telegram.org proof domain is reserved for wallet import");
                    return null;
                }
                jSONObject7.getString("payload");
            }
            i3 = i5 + 1;
        }
    }

    public static o85 t(l65 l65Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, long j) {
        if (j < 0 || tonconnectsession.client_id == null) {
            nf6.i("Invalid disconnect session or event ID");
            return null;
        }
        return new o85(WalletEngine2.tonConnectCrypto(l65Var, tonconnectsession, str, bArr, new JSONObject().put("encrypt", new JSONObject().put("event", "disconnect").put("id", j).put("payload", new JSONObject()))));
    }

    public static TextView v(Context context, CharSequence charSequence, int i, rtb rtbVar) {
        TextView textView = new TextView(context);
        textView.setText(charSequence);
        textView.setTextSize(1, i);
        uub.X(textView, wtb.G6, rtbVar);
        textView.setGravity(17);
        return textView;
    }

    public static boolean w(m85 m85Var) {
        if (m85Var != null) {
            try {
                JSONArray jSONArray = new JSONObject(m85Var.a).getJSONArray("items");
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
        nf6.i(str.concat(" must be a string"));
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
        StringBuilder p = np8.p("[gram-wallet] TON Connect ", str, ": ");
        p.append(tL_error == null ? "" : cn9.l(new StringBuilder("code="), tL_error.code, " "));
        p.append(str2);
        ue4.d(p.toString());
        return str2;
    }

    public final boolean A(n85 n85Var) {
        if (n85Var.q) {
            return false;
        }
        String str = n85Var.h;
        c cVar = this.b;
        return Objects.equals(str, cVar.y()) && Arrays.equals(n85Var.g, cVar.E());
    }

    public final void B(n85 n85Var, l65 l65Var, pic picVar) {
        WalletEngine2 walletEngine2 = this.b.b;
        if (walletEngine2 != null) {
            boolean A = A(n85Var);
            int i = n85Var.b;
            TL_wallet.tonConnectSession tonconnectsession = n85Var.a;
            if (A && !i(n85Var)) {
                String string = yg7.s1(this.a).Y3.getString(k(tonconnectsession.id, i).concat(".transfer"), null);
                if (string == null) {
                    walletEngine2.prepareTonConnectTransfer(l65Var, n85Var.f, "ton-connect:" + tonconnectsession.id + ":" + i, new lv0((Object) this, (Object) n85Var, (Object) l65Var, (Object) picVar, (byte) 9));
                    return;
                }
                try {
                    JSONObject jSONObject = new JSONObject(string);
                    TL_wallet.sendTransfer sendtransfer = new TL_wallet.sendTransfer();
                    sendtransfer.user_id = new TLRPC.TL_inputUserEmpty();
                    sendtransfer.data_normal = Base64.decode(jSONObject.getString("boc"), 2);
                    sendtransfer.random_id = jSONObject.getLong("randomId");
                    this.f.sendRequestTyped(sendtransfer, new pc((byte) 0), new qn1(this, picVar, n85Var, l65Var, sendtransfer, (byte) 6));
                    return;
                } catch (Exception e) {
                    picVar.a(h("restore transfer", e));
                    return;
                }
            }
        }
        y(n85Var, l65Var, null, 0, "Wallet unavailable or request expired", picVar);
    }

    public final void E(long j, int i, JSONObject jSONObject, pic picVar) {
        TL_wallet.tonConnectSubmitResponse tonconnectsubmitresponse = new TL_wallet.tonConnectSubmitResponse();
        tonconnectsubmitresponse.session_id = j;
        tonconnectsubmitresponse.msg_id = i;
        tonconnectsubmitresponse.trace_id = jSONObject.optString("traceId", null);
        tonconnectsubmitresponse.body = Base64.decode(jSONObject.optString("body"), 2);
        this.f.sendRequestTyped(tonconnectsubmitresponse, new pc((byte) 0), new ug(this, picVar, jSONObject, j, i));
    }

    public final boolean c(m85 m85Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr) {
        TL_wallet.tonConnectManifest tonconnectmanifest;
        TL_wallet.tonConnectSession tonconnectsession2 = m85Var.e;
        if (tonconnectsession2.closed || tonconnectsession2.closing || tonconnectsession2.manifest_error != null || (tonconnectmanifest = tonconnectsession2.manifest) == null || !Objects.equals(tonconnectmanifest.url, tonconnectsession.manifest.url) || !Objects.equals(m85Var.e.manifest.name, tonconnectsession.manifest.name)) {
            return false;
        }
        TLRPC.WebDocument webDocument = m85Var.e.manifest.icon;
        TLRPC.WebDocument webDocument2 = tonconnectsession.manifest.icon;
        if ((webDocument != webDocument2 && (webDocument == null || webDocument2 == null || !Objects.equals(webDocument.url, webDocument2.url))) || !Arrays.equals(m85Var.e.nonce, tonconnectsession.nonce)) {
            return false;
        }
        c cVar = this.b;
        return str.equals(cVar.y()) && Arrays.equals(bArr, cVar.E());
    }

    public final void d(int i, long j, pic picVar) {
        long j2 = i;
        yg7.s1(this.a).Y3.edit().remove(k(j, j2)).remove(k(j, j2).concat(".transfer")).apply();
        n85 n85Var = this.g;
        if (n85Var != null && n85Var.a.id == j && n85Var.b == i) {
            n85Var.n = true;
        }
        picVar.a(null);
    }

    public final void e(n85 n85Var, boolean z, pic picVar) {
        boolean z2 = n85Var.m;
        TL_wallet.tonConnectSession tonconnectsession = n85Var.a;
        if (z2) {
            return;
        }
        if (n85Var.n || i(n85Var) || !A(n85Var) || !(z || n85Var.l >= 0 || "disconnect".equals(n85Var.e) || n85Var.p)) {
            picVar.a("Request expired, was processed, or the wallet changed");
            return;
        }
        n85Var.m = true;
        st stVar = new st(this, n85Var, picVar, (byte) 23);
        String string = yg7.s1(this.a).Y3.getString(k(tonconnectsession.id, n85Var.b), null);
        if (string == null) {
            this.b.F(true, false, false, new x55(this, stVar, n85Var, z, (byte) 1));
            return;
        }
        try {
            try {
                E(tonconnectsession.id, n85Var.b, new JSONObject(string), stVar);
            } catch (Exception e) {
                e = e;
                stVar = stVar;
                stVar.a(h("restore response", e));
            }
        } catch (Exception e2) {
            e = e2;
        }
    }

    public final boolean i(n85 n85Var) {
        long currentTime = this.f.getCurrentTime();
        if (n85Var.c <= currentTime) {
            return true;
        }
        q85 q85Var = n85Var.f;
        if (q85Var == null) {
            return false;
        }
        long j = q85Var.a;
        return j != 0 && j <= currentTime;
    }

    public final /* synthetic */ void l(TL_wallet.tonConnectSession tonconnectsession, String str, a82 a82Var) {
        if (this.c.remove(Long.valueOf(tonconnectsession.id))) {
            if (str == null) {
                Collection.-EL.removeIf(this.d, new s75(tonconnectsession, (byte) 1));
                this.b.W();
            }
            a82Var.a(str);
        }
    }

    public final void o(int i, long j) {
        n85 n85Var = this.g;
        if (n85Var == null || n85Var.a.id != j || n85Var.b != i || n85Var.m) {
            return;
        }
        n85Var.n = true;
        Runnable runnable = n85Var.r;
        if (runnable != null) {
            runnable.run();
        }
    }

    public final void p(TL_wallet.tonConnectSession tonconnectsession) {
        TL_wallet.tonConnectManifest tonconnectmanifest;
        TL_wallet.tonConnectManifest tonconnectmanifest2;
        TLRPC.WebDocument webDocument;
        TLRPC.WebDocument webDocument2;
        s75 s75Var = new s75(tonconnectsession, (byte) 0);
        ArrayList arrayList = this.d;
        Collection.-EL.removeIf(arrayList, s75Var);
        if (!tonconnectsession.closed) {
            arrayList.add(tonconnectsession);
        }
        n85 n85Var = this.g;
        if (n85Var != null) {
            TL_wallet.tonConnectSession tonconnectsession2 = n85Var.a;
            if (tonconnectsession2.id == tonconnectsession.id && (tonconnectsession.closed || tonconnectsession.closing || !Objects.equals(tonconnectsession.client_id, tonconnectsession2.client_id) || !Arrays.equals(tonconnectsession.nonce, tonconnectsession2.nonce) || (tonconnectmanifest = tonconnectsession.manifest) == null || (tonconnectmanifest2 = tonconnectsession2.manifest) == null || !Objects.equals(tonconnectmanifest.url, tonconnectmanifest2.url) || !Objects.equals(tonconnectsession.manifest.name, tonconnectsession2.manifest.name) || ((webDocument = tonconnectsession.manifest.icon) != (webDocument2 = tonconnectsession2.manifest.icon) && (webDocument == null || webDocument2 == null || !Objects.equals(webDocument.url, webDocument2.url))))) {
                n85Var.q = true;
                o(n85Var.b, tonconnectsession.id);
            }
        }
        ds7.f(this.a).k(ds7.c4, this.b, tonconnectsession);
    }

    public final void u(n85 n85Var) {
        n85Var.r = null;
        if (n85Var.m || this.g != n85Var) {
            return;
        }
        this.g = null;
    }

    public final void y(n85 n85Var, l65 l65Var, Object obj, int i, String str, pic picVar) {
        Utilities.e.c(new du((Object) this, (Object) n85Var, i, obj, (Object) str, (Object) l65Var, (Object) picVar, (byte) 6));
    }
}
