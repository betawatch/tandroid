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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final class t85 {
    public final int a;
    public final c b;
    public final HashSet c = new HashSet();
    public final ArrayList d = new ArrayList();
    public int e;
    public final ConnectionsManager f;
    public p85 g;
    public boolean h;

    public t85(c cVar) {
        this.e = -1;
        int i = cVar.a;
        this.a = i;
        this.b = cVar;
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
        this.f = connectionsManager;
        if (this.e >= 0) {
            return;
        }
        this.e = connectionsManager.sendRequestTyped(new TL_wallet.tonConnectGetSessions(), new qc((byte) 0), new ax4((Object) this, (byte) 8));
    }

    public static String C(String str) {
        if (TextUtils.isEmpty(str)) {
            return qf6.M0(2131742528, null);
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
    /* JADX WARN: Type inference failed for: r2v27, types: [as7, v75] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static mp7 D(Context context, final int i, final o85 o85Var, final TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest, final stb stbVar, final h85 h85Var, final Runnable runnable) {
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
        final TL_wallet.tonConnectSession tonconnectsession = z2 ? null : o85Var.e;
        TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr2 = {null};
        LinearLayout i3 = ep9.i(context, 1);
        FrameLayout frameLayout = new FrameLayout(context);
        final ImageView k = en4.k(context, R.drawable.ic_ab_close);
        k.setScaleType(ImageView.ScaleType.CENTER);
        int i4 = wtb.i6;
        fg0 f0 = wtb.f0(wtb.v0(i4, stbVar), 1, -1);
        qub M = uub.M(i4);
        k.setBackground(f0);
        uub.j(k, f0, null, M, stbVar);
        int i5 = wtb.G6;
        uub.s(k, i5, stbVar, PorterDuff.Mode.SRC_IN);
        d5f.a(k);
        frameLayout.addView(k, sye.d(48, 48.0f, 51, 4.0f, 0.0f, 0.0f, 0.0f));
        bf0 bf0Var = new bf0(context);
        bf0Var.setRoundRadius(pl.M(38.0f));
        if (z2) {
            pc0 pc0Var = new pc0((stb) null);
            pc0Var.q(tL_urlAuthResultRequest.bot);
            bf0Var.g(tL_urlAuthResultRequest.bot, pc0Var);
        } else {
            TL_wallet.tonConnectManifest tonconnectmanifest = tonconnectsession.manifest;
            if (tonconnectmanifest != null && (webDocument = tonconnectmanifest.icon) != null) {
                z = z2;
                inputtonconnectoauthsessionArr = inputtonconnectoauthsessionArr2;
                bf0Var.q(er5.p(b4d.c(webDocument)), "76_76", null, tonconnectsession.manifest);
                frameLayout.addView(bf0Var, sye.d(76, 76.0f, 49, 0.0f, 32.0f, 0.0f, 0.0f));
                i3.addView(frameLayout, sye.o(-1, -2));
                TextView textView2 = new TextView(context);
                textView2.setTypeface(pl.o());
                textView2.setTextSize(1, 20.0f);
                textView2.setGravity(17);
                if (z) {
                    TL_wallet.tonConnectManifest tonconnectmanifest2 = tonconnectsession.manifest;
                    if (tonconnectmanifest2 != null) {
                        textView2.setText(qf6.V(null, null, 2131742795, tonconnectmanifest2.name));
                    } else {
                        textView2.setText(qf6.M0(2131742794, null));
                    }
                } else {
                    textView2.setText(qf6.V(null, null, 2131742795, mhc.r(tL_urlAuthResultRequest.bot)));
                }
                uub.X(textView2, i5, stbVar);
                i3.addView(textView2, sye.t(-2, -2, 49, 36, 16, 36, 0));
                K0 = !z ? tL_urlAuthResultRequest.domain : pl.K0(o85Var.b, false);
                if (!TextUtils.isEmpty(K0)) {
                    i3.addView(g(context, K0, stbVar), sye.t(-2, -2, 49, 36, 6, 36, 0));
                }
                TextView textView3 = new TextView(context);
                textView3.setTextSize(1, 14.0f);
                textView3.setGravity(17);
                if (!z) {
                    D.g.getClass();
                    if (!w(o85Var)) {
                        M0 = qf6.M0(2131742798, null);
                        textView3.setText(M0);
                        uub.X(textView3, i5, stbVar);
                        i3.addView(textView3, sye.t(-2, -2, 49, 36, 16, 36, 28));
                        FrameLayout frameLayout2 = new FrameLayout(context);
                        i3.addView(frameLayout2, sye.k(0.0f, -12.0f, 0.0f, -12.0f, -1, -2));
                        lxcVar = new lxc(context, R.drawable.wallet_card_qr, 46);
                        lxcVar.l(D);
                        isAttachedToWindow = lxcVar.isAttachedToWindow();
                        i2 = es7.c4;
                        if (isAttachedToWindow || (cVar = lxcVar.a0) == null) {
                            textView = textView3;
                        } else {
                            textView = textView3;
                            int i6 = lxcVar.W;
                            if (i6 != i || cVar != D) {
                                es7.f(i6).n(lxcVar, i2);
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
                        ep9.p(textView4, 17, null, 2131742797);
                        uub.X(textView4, wtb.z6, stbVar);
                        i3.addView(textView4, sye.t(-2, -2, 49, 36, 16, 36, 28));
                        LinearLayout linearLayout = new LinearLayout(context);
                        linearLayout.setOrientation(0);
                        linearLayout.setPadding(pl.M(16.0f), 0, pl.M(16.0f), 0);
                        i3.addView(linearLayout, sye.k(0.0f, 0.0f, 0.0f, 16.0f, -1, -2));
                        final b61 b61Var = new b61(stbVar, context, true);
                        b61Var.setRoundRadius(24);
                        b61Var.e();
                        b61Var.setText(qf6.M0(2131742814, null));
                        linearLayout.addView(b61Var, sye.m(1.0f, 0, 44, 0, 6, 0));
                        final b61 i7 = zzb.i(24, stbVar, context, true);
                        i7.setText(qf6.M0(2131742799, null));
                        linearLayout.addView(i7, sye.m(1.0f, 0, 44, 6, 0, 0));
                        final mp7 mp7Var = new mp7(context, i3, stbVar);
                        mp7Var.x0 = new m85(i7);
                        final boolean z3 = z;
                        final mu6 mu6Var = new mu6(z3, i7, D, tonconnectsession, o85Var, textView2, bf0Var, textView);
                        final ?? r2 = new as7() { // from class: v75
                            @Override // as7
                            public final void didReceivedNotification(int i8, int i9, Object[] objArr) {
                                if (!z3 && objArr.length > 1) {
                                    Object obj = objArr[1];
                                    if (obj instanceof TL_wallet.tonConnectSession) {
                                        TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj;
                                        if (tonconnectsession2.id == tonconnectsession.id) {
                                            o85Var.e = tonconnectsession2;
                                        }
                                    }
                                }
                                mu6Var.run();
                            }
                        };
                        es7.f(i).a(r2, i2);
                        mu6Var.run();
                        final boolean[] zArr = {false};
                        final TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr3 = inputtonconnectoauthsessionArr;
                        mp7Var.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: w75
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
                                    h85Var.a(inputtonconnectoauthsession);
                                }
                            }
                        });
                        mp7Var.show();
                        k.setOnClickListener(new x75(mp7Var, (byte) 0));
                        b61Var.setOnClickListener(new jg3(i7, mp7Var, (byte) 21));
                        final TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr4 = inputtonconnectoauthsessionArr;
                        i7.setOnClickListener(new View.OnClickListener() { // from class: y75
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                c cVar2 = D;
                                t85 t85Var = cVar2.g;
                                b61 b61Var2 = b61.this;
                                if (b61Var2.R) {
                                    return;
                                }
                                b61Var2.setLoading(true);
                                b61 b61Var3 = b61Var;
                                byte b = 0;
                                b61Var3.setEnabled(false);
                                ImageView imageView = k;
                                imageView.setEnabled(false);
                                h85 h85Var2 = new h85(b61Var2, b61Var3, imageView, mp7Var, stbVar, mu6Var, (byte) 0);
                                if (!z3) {
                                    t85Var.getClass();
                                    pl.e3(new ph4((Object) t85Var, (Object) o85Var, (Object) h85Var2, (byte) 18));
                                    return;
                                }
                                String y = cVar2.y();
                                byte[] E = cVar2.E();
                                byte[] bArr = E == null ? null : (byte[]) E.clone();
                                hg2 hg2Var = new hg2((Object) inputtonconnectoauthsessionArr4, (Object) h85Var2, (byte) 22);
                                t85Var.getClass();
                                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest2 = tL_urlAuthResultRequest;
                                if (!tL_urlAuthResultRequest2.request_wallet || tL_urlAuthResultRequest2.bot == null || TextUtils.isEmpty(tL_urlAuthResultRequest2.domain) || !TLObject.hasFlag(tL_urlAuthResultRequest2.flags, 512) || !TLObject.hasFlag(tL_urlAuthResultRequest2.flags, 1024) || TextUtils.isEmpty(tL_urlAuthResultRequest2.tc_client_id) || y == null || bArr == null) {
                                    hg2Var.a(null, "Missing wallet login request data");
                                    return;
                                }
                                try {
                                    JSONArray put = new JSONArray().put(new JSONObject().put("name", "ton_addr")).put(new JSONObject().put("name", "ton_proof").put("payload", "tc-login:" + tL_urlAuthResultRequest2.bot.id + ":" + tL_urlAuthResultRequest2.tc_client_id + ":" + tL_urlAuthResultRequest2.tc_session_id));
                                    TL_wallet.tonConnectCreateSession tonconnectcreatesession = new TL_wallet.tonConnectCreateSession();
                                    tonconnectcreatesession.dapp_client_id = tL_urlAuthResultRequest2.tc_client_id;
                                    tonconnectcreatesession.manifest_url = a10.k(new StringBuilder("https://"), tL_urlAuthResultRequest2.domain, "/tonconnect-manifest.json");
                                    t85Var.f.sendRequestTyped(tonconnectcreatesession, new qc(b), new t75(t85Var, (Object) hg2Var, (TLObject) tL_urlAuthResultRequest2, y, bArr, (Object) put, (byte) 2));
                                } catch (JSONException e) {
                                    hg2Var.a(null, t85.h("prepare OAuth request", e));
                                }
                            }
                        });
                        return mp7Var;
                    }
                }
                M0 = qf6.M0(2131742796, null);
                textView3.setText(M0);
                uub.X(textView3, i5, stbVar);
                i3.addView(textView3, sye.t(-2, -2, 49, 36, 16, 36, 28));
                FrameLayout frameLayout22 = new FrameLayout(context);
                i3.addView(frameLayout22, sye.k(0.0f, -12.0f, 0.0f, -12.0f, -1, -2));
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
                ep9.p(textView42, 17, null, 2131742797);
                uub.X(textView42, wtb.z6, stbVar);
                i3.addView(textView42, sye.t(-2, -2, 49, 36, 16, 36, 28));
                LinearLayout linearLayout2 = new LinearLayout(context);
                linearLayout2.setOrientation(0);
                linearLayout2.setPadding(pl.M(16.0f), 0, pl.M(16.0f), 0);
                i3.addView(linearLayout2, sye.k(0.0f, 0.0f, 0.0f, 16.0f, -1, -2));
                final b61 b61Var2 = new b61(stbVar, context, true);
                b61Var2.setRoundRadius(24);
                b61Var2.e();
                b61Var2.setText(qf6.M0(2131742814, null));
                linearLayout2.addView(b61Var2, sye.m(1.0f, 0, 44, 0, 6, 0));
                final b61 i72 = zzb.i(24, stbVar, context, true);
                i72.setText(qf6.M0(2131742799, null));
                linearLayout2.addView(i72, sye.m(1.0f, 0, 44, 6, 0, 0));
                final mp7 mp7Var2 = new mp7(context, i3, stbVar);
                mp7Var2.x0 = new m85(i72);
                final boolean z32 = z;
                final mu6 mu6Var2 = new mu6(z32, i72, D, tonconnectsession, o85Var, textView2, bf0Var, textView);
                final v75 r22 = new as7() { // from class: v75
                    @Override // as7
                    public final void didReceivedNotification(int i8, int i9, Object[] objArr) {
                        if (!z32 && objArr.length > 1) {
                            Object obj = objArr[1];
                            if (obj instanceof TL_wallet.tonConnectSession) {
                                TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj;
                                if (tonconnectsession2.id == tonconnectsession.id) {
                                    o85Var.e = tonconnectsession2;
                                }
                            }
                        }
                        mu6Var2.run();
                    }
                };
                es7.f(i).a(r22, i2);
                mu6Var2.run();
                final boolean[] zArr2 = {false};
                final TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr32 = inputtonconnectoauthsessionArr;
                mp7Var2.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: w75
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
                            h85Var.a(inputtonconnectoauthsession);
                        }
                    }
                });
                mp7Var2.show();
                k.setOnClickListener(new x75(mp7Var2, (byte) 0));
                b61Var2.setOnClickListener(new jg3(i72, mp7Var2, (byte) 21));
                final TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr42 = inputtonconnectoauthsessionArr;
                i72.setOnClickListener(new View.OnClickListener() { // from class: y75
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        c cVar2 = D;
                        t85 t85Var = cVar2.g;
                        b61 b61Var22 = b61.this;
                        if (b61Var22.R) {
                            return;
                        }
                        b61Var22.setLoading(true);
                        b61 b61Var3 = b61Var2;
                        byte b = 0;
                        b61Var3.setEnabled(false);
                        ImageView imageView = k;
                        imageView.setEnabled(false);
                        h85 h85Var2 = new h85(b61Var22, b61Var3, imageView, mp7Var2, stbVar, mu6Var2, (byte) 0);
                        if (!z32) {
                            t85Var.getClass();
                            pl.e3(new ph4((Object) t85Var, (Object) o85Var, (Object) h85Var2, (byte) 18));
                            return;
                        }
                        String y = cVar2.y();
                        byte[] E = cVar2.E();
                        byte[] bArr = E == null ? null : (byte[]) E.clone();
                        hg2 hg2Var = new hg2((Object) inputtonconnectoauthsessionArr42, (Object) h85Var2, (byte) 22);
                        t85Var.getClass();
                        TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest2 = tL_urlAuthResultRequest;
                        if (!tL_urlAuthResultRequest2.request_wallet || tL_urlAuthResultRequest2.bot == null || TextUtils.isEmpty(tL_urlAuthResultRequest2.domain) || !TLObject.hasFlag(tL_urlAuthResultRequest2.flags, 512) || !TLObject.hasFlag(tL_urlAuthResultRequest2.flags, 1024) || TextUtils.isEmpty(tL_urlAuthResultRequest2.tc_client_id) || y == null || bArr == null) {
                            hg2Var.a(null, "Missing wallet login request data");
                            return;
                        }
                        try {
                            JSONArray put = new JSONArray().put(new JSONObject().put("name", "ton_addr")).put(new JSONObject().put("name", "ton_proof").put("payload", "tc-login:" + tL_urlAuthResultRequest2.bot.id + ":" + tL_urlAuthResultRequest2.tc_client_id + ":" + tL_urlAuthResultRequest2.tc_session_id));
                            TL_wallet.tonConnectCreateSession tonconnectcreatesession = new TL_wallet.tonConnectCreateSession();
                            tonconnectcreatesession.dapp_client_id = tL_urlAuthResultRequest2.tc_client_id;
                            tonconnectcreatesession.manifest_url = a10.k(new StringBuilder("https://"), tL_urlAuthResultRequest2.domain, "/tonconnect-manifest.json");
                            t85Var.f.sendRequestTyped(tonconnectcreatesession, new qc(b), new t75(t85Var, (Object) hg2Var, (TLObject) tL_urlAuthResultRequest2, y, bArr, (Object) put, (byte) 2));
                        } catch (JSONException e) {
                            hg2Var.a(null, t85.h("prepare OAuth request", e));
                        }
                    }
                });
                return mp7Var2;
            }
        }
        z = z2;
        inputtonconnectoauthsessionArr = inputtonconnectoauthsessionArr2;
        frameLayout.addView(bf0Var, sye.d(76, 76.0f, 49, 0.0f, 32.0f, 0.0f, 0.0f));
        i3.addView(frameLayout, sye.o(-1, -2));
        TextView textView22 = new TextView(context);
        textView22.setTypeface(pl.o());
        textView22.setTextSize(1, 20.0f);
        textView22.setGravity(17);
        if (z) {
        }
        uub.X(textView22, i5, stbVar);
        i3.addView(textView22, sye.t(-2, -2, 49, 36, 16, 36, 0));
        if (!z) {
        }
        if (!TextUtils.isEmpty(K0)) {
        }
        TextView textView32 = new TextView(context);
        textView32.setTextSize(1, 14.0f);
        textView32.setGravity(17);
        if (!z) {
        }
        M0 = qf6.M0(2131742796, null);
        textView32.setText(M0);
        uub.X(textView32, i5, stbVar);
        i3.addView(textView32, sye.t(-2, -2, 49, 36, 16, 36, 28));
        FrameLayout frameLayout222 = new FrameLayout(context);
        i3.addView(frameLayout222, sye.k(0.0f, -12.0f, 0.0f, -12.0f, -1, -2));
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
        ep9.p(textView422, 17, null, 2131742797);
        uub.X(textView422, wtb.z6, stbVar);
        i3.addView(textView422, sye.t(-2, -2, 49, 36, 16, 36, 28));
        LinearLayout linearLayout22 = new LinearLayout(context);
        linearLayout22.setOrientation(0);
        linearLayout22.setPadding(pl.M(16.0f), 0, pl.M(16.0f), 0);
        i3.addView(linearLayout22, sye.k(0.0f, 0.0f, 0.0f, 16.0f, -1, -2));
        final b61 b61Var22 = new b61(stbVar, context, true);
        b61Var22.setRoundRadius(24);
        b61Var22.e();
        b61Var22.setText(qf6.M0(2131742814, null));
        linearLayout22.addView(b61Var22, sye.m(1.0f, 0, 44, 0, 6, 0));
        final b61 i722 = zzb.i(24, stbVar, context, true);
        i722.setText(qf6.M0(2131742799, null));
        linearLayout22.addView(i722, sye.m(1.0f, 0, 44, 6, 0, 0));
        final mp7 mp7Var22 = new mp7(context, i3, stbVar);
        mp7Var22.x0 = new m85(i722);
        final boolean z322 = z;
        final mu6 mu6Var22 = new mu6(z322, i722, D, tonconnectsession, o85Var, textView22, bf0Var, textView);
        final v75 r222 = new as7() { // from class: v75
            @Override // as7
            public final void didReceivedNotification(int i8, int i9, Object[] objArr) {
                if (!z322 && objArr.length > 1) {
                    Object obj = objArr[1];
                    if (obj instanceof TL_wallet.tonConnectSession) {
                        TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj;
                        if (tonconnectsession2.id == tonconnectsession.id) {
                            o85Var.e = tonconnectsession2;
                        }
                    }
                }
                mu6Var22.run();
            }
        };
        es7.f(i).a(r222, i2);
        mu6Var22.run();
        final boolean[] zArr22 = {false};
        final TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr322 = inputtonconnectoauthsessionArr;
        mp7Var22.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: w75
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
                    h85Var.a(inputtonconnectoauthsession);
                }
            }
        });
        mp7Var22.show();
        k.setOnClickListener(new x75(mp7Var22, (byte) 0));
        b61Var22.setOnClickListener(new jg3(i722, mp7Var22, (byte) 21));
        final TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr422 = inputtonconnectoauthsessionArr;
        i722.setOnClickListener(new View.OnClickListener() { // from class: y75
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                c cVar2 = D;
                t85 t85Var = cVar2.g;
                b61 b61Var222 = b61.this;
                if (b61Var222.R) {
                    return;
                }
                b61Var222.setLoading(true);
                b61 b61Var3 = b61Var22;
                byte b = 0;
                b61Var3.setEnabled(false);
                ImageView imageView = k;
                imageView.setEnabled(false);
                h85 h85Var2 = new h85(b61Var222, b61Var3, imageView, mp7Var22, stbVar, mu6Var22, (byte) 0);
                if (!z322) {
                    t85Var.getClass();
                    pl.e3(new ph4((Object) t85Var, (Object) o85Var, (Object) h85Var2, (byte) 18));
                    return;
                }
                String y = cVar2.y();
                byte[] E = cVar2.E();
                byte[] bArr = E == null ? null : (byte[]) E.clone();
                hg2 hg2Var = new hg2((Object) inputtonconnectoauthsessionArr422, (Object) h85Var2, (byte) 22);
                t85Var.getClass();
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest2 = tL_urlAuthResultRequest;
                if (!tL_urlAuthResultRequest2.request_wallet || tL_urlAuthResultRequest2.bot == null || TextUtils.isEmpty(tL_urlAuthResultRequest2.domain) || !TLObject.hasFlag(tL_urlAuthResultRequest2.flags, 512) || !TLObject.hasFlag(tL_urlAuthResultRequest2.flags, 1024) || TextUtils.isEmpty(tL_urlAuthResultRequest2.tc_client_id) || y == null || bArr == null) {
                    hg2Var.a(null, "Missing wallet login request data");
                    return;
                }
                try {
                    JSONArray put = new JSONArray().put(new JSONObject().put("name", "ton_addr")).put(new JSONObject().put("name", "ton_proof").put("payload", "tc-login:" + tL_urlAuthResultRequest2.bot.id + ":" + tL_urlAuthResultRequest2.tc_client_id + ":" + tL_urlAuthResultRequest2.tc_session_id));
                    TL_wallet.tonConnectCreateSession tonconnectcreatesession = new TL_wallet.tonConnectCreateSession();
                    tonconnectcreatesession.dapp_client_id = tL_urlAuthResultRequest2.tc_client_id;
                    tonconnectcreatesession.manifest_url = a10.k(new StringBuilder("https://"), tL_urlAuthResultRequest2.domain, "/tonconnect-manifest.json");
                    t85Var.f.sendRequestTyped(tonconnectcreatesession, new qc(b), new t75(t85Var, (Object) hg2Var, (TLObject) tL_urlAuthResultRequest2, y, bArr, (Object) put, (byte) 2));
                } catch (JSONException e) {
                    hg2Var.a(null, t85.h("prepare OAuth request", e));
                }
            }
        });
        return mp7Var22;
    }

    public static LinearLayout F(Context context, String str, stb stbVar) {
        LinearLayout i = ep9.i(context, 1);
        int M = pl.M(16.0f);
        int i2 = wtb.d6;
        ShapeDrawable b0 = wtb.b0(M, wtb.v0(i2, stbVar));
        qub M2 = uub.M(i2);
        i.setBackground(b0);
        uub.j(i, b0, M2, null, stbVar);
        hj5 hj5Var = new hj5(context, stbVar);
        hj5Var.setText(str);
        i.addView(hj5Var, sye.o(-1, -2));
        return i;
    }

    public static void G(String str, JSONObject jSONObject) {
        H(str, jSONObject);
        switch (x(TeXSymbolParser.TYPE_ATTR, jSONObject)) {
            case "binary":
                String x = x("bytes", jSONObject);
                if (!x.matches("[A-Za-z0-9+/]*={0,2}") || !Base64.encodeToString(Base64.decode(x, 2), 2).replace("=", "").equals(x.replace("=", ""))) {
                    pf6.i("Invalid base64 data");
                    break;
                }
                break;
            case "cell":
                x("schema", jSONObject);
                if (!WalletEngine2.isValidCellBoc(x("cell", jSONObject))) {
                    pf6.i("Invalid data cell");
                    break;
                }
                break;
            case "text":
                x("text", jSONObject);
                break;
            default:
                pf6.i("Unknown signing data type");
                break;
        }
    }

    public static void H(String str, JSONObject jSONObject) {
        if (jSONObject.has("network") && !"-239".equals(x("network", jSONObject))) {
            pf6.i("Wrong network");
        } else {
            if (!jSONObject.has("from") || WalletEngine2.sameTonConnectAddress(x("from", jSONObject), str)) {
                return;
            }
            pf6.i("Wrong signer");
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
            pf6.i("Invalid or expired transaction");
            return;
        }
        if (jSONObject.has("items")) {
            pf6.i("Structured transactions are not supported");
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
            r85 r85Var = new r85(jSONArray.getJSONObject(i2));
            long j2 = r85Var.e;
            long j3 = j + j2;
            if (!((j2 ^ j) < 0) && !((j ^ j3) >= 0)) {
                throw new ArithmeticException();
            }
            arrayList.add(r85Var);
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
        no2 no2Var = new no2(R.drawable.wallet_gram_small, 2);
        no2Var.d = false;
        no2Var.c(pl.M(16.0f));
        spannableStringBuilder.setSpan(no2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    public static LinearLayout b(Context context, CharSequence charSequence, CharSequence charSequence2, SpannableStringBuilder spannableStringBuilder, String str, stb stbVar) {
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setPadding(pl.M(12.0f), pl.M(5.0f), pl.M(12.0f), pl.M(5.0f));
        ImageView imageView = new ImageView(context);
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TL_BR, new int[]{-14899731, -15431455});
        gradientDrawable.setShape(1);
        imageView.setBackground(gradientDrawable);
        imageView.setImageResource(R.drawable.mini_gram_24);
        imageView.setPadding(pl.M(7.0f), pl.M(7.0f), pl.M(7.0f), pl.M(7.0f));
        linearLayout.addView(imageView, sye.q(46, 46, 0.0f, 16, 0, 0, 12, 0));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(48);
        TextView textView = new TextView(context);
        op8.v(textView, 1, 16.0f);
        int i = wtb.G6;
        uub.X(textView, i, stbVar);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        textView.setText(charSequence);
        LinearLayout.LayoutParams o = sye.o(-1, -2);
        o.weight = 0.0f;
        linearLayout2.addView(textView, o);
        if (!TextUtils.isEmpty(charSequence2)) {
            TextView textView2 = new TextView(context);
            textView2.setTextSize(1, 14.0f);
            uub.X(textView2, wtb.z6, stbVar);
            textView2.setSingleLine(true);
            textView2.setEllipsize(TextUtils.TruncateAt.END);
            textView2.setText(charSequence2);
            linearLayout2.addView(textView2, sye.k(0.0f, 3.0f, 0.0f, 0.0f, -1, -2));
        }
        if (!TextUtils.isEmpty(str)) {
            TextView textView3 = new TextView(context);
            t77 t77Var = new t77(0, false, false, null);
            t77Var.x = false;
            t77Var.w = Integer.valueOf(wtb.v0(wtb.am, stbVar));
            textView3.setBackground(t77Var);
            textView3.setPadding(pl.M(19.0f), pl.M(9.0f), pl.M(15.0f), pl.M(8.0f));
            textView3.setTextSize(1, 15.0f);
            uub.X(textView3, i, stbVar);
            textView3.setMaxLines(2);
            textView3.setText(str);
            linearLayout2.addView(textView3, sye.k(0.0f, 6.0f, 0.0f, 0.0f, -2, -2));
        }
        linearLayout.addView(linearLayout2, sye.p(0, -2, 1.0f, 16));
        if (!TextUtils.isEmpty(spannableStringBuilder)) {
            TextView textView4 = new TextView(context);
            textView4.setTypeface(pl.o());
            textView4.setTextSize(1, 14.0f);
            textView4.setGravity(21);
            textView4.setText(spannableStringBuilder);
            if (spannableStringBuilder.toString().startsWith("+")) {
                i = wtb.lk;
            }
            uub.X(textView4, i, stbVar);
            linearLayout.addView(textView4, sye.q(-2, -2, 0.0f, 16, 8, 0, 0, 0));
        }
        return linearLayout;
    }

    public static JSONObject f(n65 n65Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, byte[] bArr2, int i) {
        if (tonconnectsession.client_id == null) {
            pf6.i("Missing registered session key");
            return null;
        }
        JSONObject jSONObject = new JSONObject(WalletEngine2.tonConnectCrypto(n65Var, tonconnectsession, str, bArr, new JSONObject().put("decrypt", Base64.encodeToString(bArr2, 2))).getString("plaintext"));
        Object obj = jSONObject.get("id");
        if (!(obj instanceof String) || !((String) obj).matches("[\\x20-\\x7e]{1,100}")) {
            pf6.i("Request ID must contain 1–100 printable ASCII characters");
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
        uub.X(textView, wtb.Fi, stbVar);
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
        spannableString.setSpan(new no2(R.drawable.wallet_gram_large, 0), 0, spannableString.length(), 33);
        spannableStringBuilder.append((CharSequence) spannableString).append((CharSequence) " ");
        spannableStringBuilder.append((CharSequence) c.s(-j, true)).append((CharSequence) " ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) qf6.M0(2131749279, null));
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
        pf6.i("Manifest URL must use HTTPS and include a host");
        return null;
    }

    public static void q(Context context, int i, long j, int i2, stb stbVar, v96 v96Var) {
        c D = c.D(i);
        t85 t85Var = D.g;
        z75 z75Var = new z75(context, i, D, stbVar, v96Var);
        if (t85Var.h || t85Var.g != null) {
            z75Var.a(null, "A TON Connect request is already open");
            return;
        }
        String string = ah7.s1(t85Var.a).a4.getString(k(j, i2), null);
        if (string == null) {
            t85Var.h = true;
            t85Var.b.D0(new ub7((Object) t85Var, j, (Object) z75Var, i2, (byte) 6));
            return;
        }
        t85Var.h = true;
        v65 v65Var = new v65(t85Var, z75Var, (byte) 3);
        try {
            t85Var.E(j, i2, new JSONObject(string), v65Var);
        } catch (Exception e) {
            v65Var.a(h("restore response", e));
        }
    }

    public static q85 r(n65 n65Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, String str2, String str3, String str4, TL_wallet.tonConnectChallenge tonconnectchallenge, int i) {
        JSONObject jSONObject = new JSONObject(str2);
        if (!str3.equals(jSONObject.getString("manifestUrl"))) {
            pf6.i("Manifest URL changed");
            return null;
        }
        String n = n(str3);
        TL_wallet.tonConnectManifest tonconnectmanifest = tonconnectsession.manifest;
        if (tonconnectmanifest != null && n.equals(n(tonconnectmanifest.url))) {
            return s(n65Var, tonconnectsession, str, bArr, jSONObject.getJSONArray("items"), n, str4, tonconnectchallenge, i);
        }
        pf6.i("Manifest domain does not match the connection request");
        return null;
    }

    public static q85 s(n65 n65Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, JSONArray jSONArray, String str2, String str3, TL_wallet.tonConnectChallenge tonconnectchallenge, int i) {
        JSONObject jSONObject;
        String str4;
        int i2;
        String str5;
        String str6;
        n65 n65Var2 = n65Var;
        JSONArray jSONArray2 = jSONArray;
        if (jSONArray2.length() == 0) {
            pf6.i("Empty connect request");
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
                    pf6.i("Missing ton_addr item");
                    return null;
                }
                if (tonconnectchallenge != null) {
                    put.put("challenge", Base64.encodeToString(tonconnectchallenge.challenge, 2));
                }
                JSONObject jSONObject2 = WalletEngine2.tonConnectCrypto(n65Var2, tonconnectsession, str, bArr, put);
                if (tonconnectchallenge == null) {
                    return new q85(jSONObject2);
                }
                if (tonconnectchallenge.event_id < 0) {
                    pf6.i("Invalid connect event ID");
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
                        JSONObject jSONObject4 = WalletEngine2.tonConnectCrypto(n65Var2, tonconnectsession, str, bArr, new JSONObject().put("proofDomain", str2).put("proofPayload", string2).put("timestamp", i));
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
                    n65Var2 = n65Var;
                    jSONArray2 = jSONArray;
                    str9 = str4;
                    str7 = str5;
                    str8 = str6;
                    jSONObject2 = jSONObject;
                }
                JSONObject jSONObject5 = jSONObject2;
                JSONObject put2 = new JSONObject().put("event", "connect").put("id", tonconnectchallenge.event_id).put("payload", new JSONObject().put("items", jSONArray3).put("device", new JSONObject().put("platform", "android").put("appName", "telegram").put("appVersion", e21.c).put("maxProtocolVersion", 2).put("features", new JSONArray().put(new JSONObject().put("name", "SendTransaction").put("maxMessages", es7.d4)).put(new JSONObject().put("name", "SignMessage").put("maxMessages", es7.d4)).put(new JSONObject().put("name", "SignData").put("types", new JSONArray().put("text").put("binary").put("cell"))))));
                if (str3 != null) {
                    put2.put("response", new JSONObject().put("error", new JSONObject().put("code", 400).put("message", "Embedded request is not supported")));
                }
                JSONObject jSONObject6 = WalletEngine2.tonConnectCrypto(n65Var, tonconnectsession, str, bArr, new JSONObject().put("encrypt", put2));
                jSONObject6.put("challengeAnswer", jSONObject5.getString("challengeAnswer"));
                q85 q85Var = new q85(jSONObject6);
                q85Var.d = walletownershipproof;
                return q85Var;
            }
            JSONObject jSONObject7 = jSONArray2.getJSONObject(i3);
            int i5 = i3;
            if (!hashSet.add(jSONObject7.getString("name"))) {
                pf6.i("Duplicate connect item");
                return null;
            }
            if ("ton_addr".equals(jSONObject7.getString("name")) && jSONObject7.has("network") && !"-239".equals(jSONObject7.getString("network"))) {
                pf6.i("Requested network does not match the wallet network");
                return null;
            }
            if ("ton_proof".equals(jSONObject7.getString("name"))) {
                if (str2.replaceFirst("\\.$", "").equals("telegram.org")) {
                    pf6.i("The telegram.org proof domain is reserved for wallet import");
                    return null;
                }
                jSONObject7.getString("payload");
            }
            i3 = i5 + 1;
        }
    }

    public static q85 t(n65 n65Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, long j) {
        if (j < 0 || tonconnectsession.client_id == null) {
            pf6.i("Invalid disconnect session or event ID");
            return null;
        }
        return new q85(WalletEngine2.tonConnectCrypto(n65Var, tonconnectsession, str, bArr, new JSONObject().put("encrypt", new JSONObject().put("event", "disconnect").put("id", j).put("payload", new JSONObject()))));
    }

    public static TextView v(Context context, CharSequence charSequence, int i, stb stbVar) {
        TextView textView = new TextView(context);
        textView.setText(charSequence);
        textView.setTextSize(1, i);
        uub.X(textView, wtb.G6, stbVar);
        textView.setGravity(17);
        return textView;
    }

    public static boolean w(o85 o85Var) {
        if (o85Var != null) {
            try {
                JSONArray jSONArray = new JSONObject(o85Var.a).getJSONArray("items");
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
        pf6.i(str.concat(" must be a string"));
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
        p.append(tL_error == null ? "" : ep9.k(new StringBuilder("code="), tL_error.code, " "));
        p.append(str2);
        ve4.d(p.toString());
        return str2;
    }

    public final boolean A(p85 p85Var) {
        if (p85Var.q) {
            return false;
        }
        String str = p85Var.h;
        c cVar = this.b;
        return Objects.equals(str, cVar.y()) && Arrays.equals(p85Var.g, cVar.E());
    }

    public final void B(p85 p85Var, n65 n65Var, qic qicVar) {
        WalletEngine2 walletEngine2 = this.b.b;
        if (walletEngine2 != null) {
            boolean A = A(p85Var);
            int i = p85Var.b;
            TL_wallet.tonConnectSession tonconnectsession = p85Var.a;
            if (A && !i(p85Var)) {
                String string = ah7.s1(this.a).a4.getString(k(tonconnectsession.id, i).concat(".transfer"), null);
                if (string == null) {
                    walletEngine2.prepareTonConnectTransfer(n65Var, p85Var.f, "ton-connect:" + tonconnectsession.id + ":" + i, new mv0((Object) this, (Object) p85Var, (Object) n65Var, (Object) qicVar, (byte) 9));
                    return;
                }
                try {
                    JSONObject jSONObject = new JSONObject(string);
                    TL_wallet.sendTransfer sendtransfer = new TL_wallet.sendTransfer();
                    sendtransfer.user_id = new TLRPC.TL_inputUserEmpty();
                    sendtransfer.data_normal = Base64.decode(jSONObject.getString("boc"), 2);
                    sendtransfer.random_id = jSONObject.getLong("randomId");
                    this.f.sendRequestTyped(sendtransfer, new qc((byte) 0), new rn1(this, qicVar, p85Var, n65Var, sendtransfer, (byte) 6));
                    return;
                } catch (Exception e) {
                    qicVar.a(h("restore transfer", e));
                    return;
                }
            }
        }
        y(p85Var, n65Var, null, 0, "Wallet unavailable or request expired", qicVar);
    }

    public final void E(long j, int i, JSONObject jSONObject, qic qicVar) {
        TL_wallet.tonConnectSubmitResponse tonconnectsubmitresponse = new TL_wallet.tonConnectSubmitResponse();
        tonconnectsubmitresponse.session_id = j;
        tonconnectsubmitresponse.msg_id = i;
        tonconnectsubmitresponse.trace_id = jSONObject.optString("traceId", null);
        tonconnectsubmitresponse.body = Base64.decode(jSONObject.optString("body"), 2);
        this.f.sendRequestTyped(tonconnectsubmitresponse, new qc((byte) 0), new vg(this, qicVar, jSONObject, j, i));
    }

    public final boolean c(o85 o85Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr) {
        TL_wallet.tonConnectManifest tonconnectmanifest;
        TL_wallet.tonConnectSession tonconnectsession2 = o85Var.e;
        if (tonconnectsession2.closed || tonconnectsession2.closing || tonconnectsession2.manifest_error != null || (tonconnectmanifest = tonconnectsession2.manifest) == null || !Objects.equals(tonconnectmanifest.url, tonconnectsession.manifest.url) || !Objects.equals(o85Var.e.manifest.name, tonconnectsession.manifest.name)) {
            return false;
        }
        TLRPC.WebDocument webDocument = o85Var.e.manifest.icon;
        TLRPC.WebDocument webDocument2 = tonconnectsession.manifest.icon;
        if ((webDocument != webDocument2 && (webDocument == null || webDocument2 == null || !Objects.equals(webDocument.url, webDocument2.url))) || !Arrays.equals(o85Var.e.nonce, tonconnectsession.nonce)) {
            return false;
        }
        c cVar = this.b;
        return str.equals(cVar.y()) && Arrays.equals(bArr, cVar.E());
    }

    public final void d(int i, long j, qic qicVar) {
        long j2 = i;
        ah7.s1(this.a).a4.edit().remove(k(j, j2)).remove(k(j, j2).concat(".transfer")).apply();
        p85 p85Var = this.g;
        if (p85Var != null && p85Var.a.id == j && p85Var.b == i) {
            p85Var.n = true;
        }
        qicVar.a(null);
    }

    public final void e(p85 p85Var, boolean z, qic qicVar) {
        boolean z2 = p85Var.m;
        TL_wallet.tonConnectSession tonconnectsession = p85Var.a;
        if (z2) {
            return;
        }
        if (p85Var.n || i(p85Var) || !A(p85Var) || !(z || p85Var.l >= 0 || "disconnect".equals(p85Var.e) || p85Var.p)) {
            qicVar.a("Request expired, was processed, or the wallet changed");
            return;
        }
        p85Var.m = true;
        tt ttVar = new tt(this, p85Var, qicVar, (byte) 23);
        String string = ah7.s1(this.a).a4.getString(k(tonconnectsession.id, p85Var.b), null);
        if (string == null) {
            this.b.F(true, false, false, new z55(this, ttVar, p85Var, z, (byte) 1));
            return;
        }
        try {
            try {
                E(tonconnectsession.id, p85Var.b, new JSONObject(string), ttVar);
            } catch (Exception e) {
                e = e;
                ttVar = ttVar;
                ttVar.a(h("restore response", e));
            }
        } catch (Exception e2) {
            e = e2;
        }
    }

    public final boolean i(p85 p85Var) {
        long currentTime = this.f.getCurrentTime();
        if (p85Var.c <= currentTime) {
            return true;
        }
        s85 s85Var = p85Var.f;
        if (s85Var == null) {
            return false;
        }
        long j = s85Var.a;
        return j != 0 && j <= currentTime;
    }

    public final /* synthetic */ void l(TL_wallet.tonConnectSession tonconnectsession, String str, b82 b82Var) {
        if (this.c.remove(Long.valueOf(tonconnectsession.id))) {
            if (str == null) {
                Collection.-EL.removeIf(this.d, new u75(tonconnectsession, (byte) 1));
                this.b.W();
            }
            b82Var.a(str);
        }
    }

    public final void o(int i, long j) {
        p85 p85Var = this.g;
        if (p85Var == null || p85Var.a.id != j || p85Var.b != i || p85Var.m) {
            return;
        }
        p85Var.n = true;
        Runnable runnable = p85Var.r;
        if (runnable != null) {
            runnable.run();
        }
    }

    public final void p(TL_wallet.tonConnectSession tonconnectsession) {
        TL_wallet.tonConnectManifest tonconnectmanifest;
        TL_wallet.tonConnectManifest tonconnectmanifest2;
        TLRPC.WebDocument webDocument;
        TLRPC.WebDocument webDocument2;
        u75 u75Var = new u75(tonconnectsession, (byte) 0);
        ArrayList arrayList = this.d;
        Collection.-EL.removeIf(arrayList, u75Var);
        if (!tonconnectsession.closed) {
            arrayList.add(tonconnectsession);
        }
        p85 p85Var = this.g;
        if (p85Var != null) {
            TL_wallet.tonConnectSession tonconnectsession2 = p85Var.a;
            if (tonconnectsession2.id == tonconnectsession.id && (tonconnectsession.closed || tonconnectsession.closing || !Objects.equals(tonconnectsession.client_id, tonconnectsession2.client_id) || !Arrays.equals(tonconnectsession.nonce, tonconnectsession2.nonce) || (tonconnectmanifest = tonconnectsession.manifest) == null || (tonconnectmanifest2 = tonconnectsession2.manifest) == null || !Objects.equals(tonconnectmanifest.url, tonconnectmanifest2.url) || !Objects.equals(tonconnectsession.manifest.name, tonconnectsession2.manifest.name) || ((webDocument = tonconnectsession.manifest.icon) != (webDocument2 = tonconnectsession2.manifest.icon) && (webDocument == null || webDocument2 == null || !Objects.equals(webDocument.url, webDocument2.url))))) {
                p85Var.q = true;
                o(p85Var.b, tonconnectsession.id);
            }
        }
        es7.f(this.a).k(es7.c4, this.b, tonconnectsession);
    }

    public final void u(p85 p85Var) {
        p85Var.r = null;
        if (p85Var.m || this.g != p85Var) {
            return;
        }
        this.g = null;
    }

    public final void y(p85 p85Var, n65 n65Var, Object obj, int i, String str, qic qicVar) {
        Utilities.e.b(new eu((Object) this, (Object) p85Var, i, obj, (Object) str, (Object) n65Var, (Object) qicVar, (byte) 6));
    }
}
