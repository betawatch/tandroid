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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class b95 {
    public final int a;
    public final c b;
    public final HashSet c = new HashSet();
    public final ArrayList d = new ArrayList();
    public int e;
    public final ConnectionsManager f;
    public x85 g;
    public boolean h;

    public b95(c cVar) {
        this.e = -1;
        int i = cVar.a;
        this.a = i;
        this.b = cVar;
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
        this.f = connectionsManager;
        if (this.e >= 0) {
            return;
        }
        this.e = connectionsManager.sendRequestTyped(new TL_wallet.tonConnectGetSessions(), new qc((byte) 0), new ix4((Object) this, (byte) 8));
    }

    public static String C(String str) {
        if (TextUtils.isEmpty(str)) {
            return ag6.M0(2131742485, null);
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
    /* JADX WARN: Type inference failed for: r2v27, types: [d85, nt7] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static xp7 D(Context context, final int i, final w85 w85Var, final TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest, final hvb hvbVar, final p85 p85Var, final Runnable runnable) {
        TLRPC.WebDocument webDocument;
        boolean z;
        TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr;
        String K0;
        String M0;
        czc czcVar;
        boolean isAttachedToWindow;
        int i2;
        TextView textView;
        c cVar;
        final c D = c.D(i);
        boolean z2 = tL_urlAuthResultRequest != null;
        final TL_wallet.tonConnectSession tonconnectsession = z2 ? null : w85Var.e;
        TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr2 = {null};
        LinearLayout i3 = io9.i(context, 1);
        FrameLayout frameLayout = new FrameLayout(context);
        final ImageView k = tg4.k(context, R.drawable.ic_ab_close);
        k.setScaleType(ImageView.ScaleType.CENTER);
        int i4 = lvb.i6;
        fg0 f0 = lvb.f0(lvb.v0(i4, hvbVar), 1, -1);
        fwb M = jwb.M(i4);
        k.setBackground(f0);
        jwb.j(k, f0, null, M, hvbVar);
        int i5 = lvb.G6;
        jwb.s(k, i5, hvbVar, PorterDuff.Mode.SRC_IN);
        x6f.a(k);
        frameLayout.addView(k, j0f.d(48, 48.0f, 51, 4.0f, 0.0f, 0.0f, 0.0f));
        bf0 bf0Var = new bf0(context);
        bf0Var.setRoundRadius(pl.M(38.0f));
        if (z2) {
            pc0 pc0Var = new pc0((hvb) null);
            pc0Var.q(tL_urlAuthResultRequest.bot);
            bf0Var.g(tL_urlAuthResultRequest.bot, pc0Var);
        } else {
            TL_wallet.tonConnectManifest tonconnectmanifest = tonconnectsession.manifest;
            if (tonconnectmanifest != null && (webDocument = tonconnectmanifest.icon) != null) {
                z = z2;
                inputtonconnectoauthsessionArr = inputtonconnectoauthsessionArr2;
                bf0Var.q(lr5.p(q5d.c(webDocument)), "76_76", null, tonconnectsession.manifest);
                frameLayout.addView(bf0Var, j0f.d(76, 76.0f, 49, 0.0f, 32.0f, 0.0f, 0.0f));
                i3.addView(frameLayout, j0f.o(-1, -2));
                TextView textView2 = new TextView(context);
                textView2.setTypeface(pl.o());
                textView2.setTextSize(1, 20.0f);
                textView2.setGravity(17);
                if (z) {
                    TL_wallet.tonConnectManifest tonconnectmanifest2 = tonconnectsession.manifest;
                    if (tonconnectmanifest2 != null) {
                        textView2.setText(ag6.V(null, null, 2131742752, tonconnectmanifest2.name));
                    } else {
                        textView2.setText(ag6.M0(2131742751, null));
                    }
                } else {
                    textView2.setText(ag6.V(null, null, 2131742752, bjc.r(tL_urlAuthResultRequest.bot)));
                }
                jwb.X(textView2, i5, hvbVar);
                i3.addView(textView2, j0f.t(-2, -2, 49, 36, 16, 36, 0));
                K0 = !z ? tL_urlAuthResultRequest.domain : pl.K0(w85Var.b, false);
                if (!TextUtils.isEmpty(K0)) {
                    i3.addView(g(context, K0, hvbVar), j0f.t(-2, -2, 49, 36, 6, 36, 0));
                }
                TextView textView3 = new TextView(context);
                textView3.setTextSize(1, 14.0f);
                textView3.setGravity(17);
                if (!z) {
                    D.g.getClass();
                    if (!w(w85Var)) {
                        M0 = ag6.M0(2131742755, null);
                        textView3.setText(M0);
                        jwb.X(textView3, i5, hvbVar);
                        i3.addView(textView3, j0f.t(-2, -2, 49, 36, 16, 36, 28));
                        FrameLayout frameLayout2 = new FrameLayout(context);
                        i3.addView(frameLayout2, j0f.k(0.0f, -12.0f, 0.0f, -12.0f, -1, -2));
                        czcVar = new czc(context, R.drawable.wallet_card_qr, 46);
                        czcVar.l(D);
                        isAttachedToWindow = czcVar.isAttachedToWindow();
                        i2 = rt7.e4;
                        if (isAttachedToWindow || (cVar = czcVar.a0) == null) {
                            textView = textView3;
                        } else {
                            textView = textView3;
                            int i6 = czcVar.W;
                            if (i6 != i || cVar != D) {
                                rt7.f(i6).n(czcVar, i2);
                            }
                        }
                        czcVar.W = i;
                        czcVar.a0 = D;
                        if (czcVar.isAttachedToWindow() && czcVar.a0 != null) {
                            rt7.f(i).b(czcVar, i2);
                        }
                        frameLayout2.addView(czcVar);
                        TextView textView4 = new TextView(context);
                        textView4.setTextSize(1, 14.0f);
                        io9.p(textView4, 17, null, 2131742754);
                        jwb.X(textView4, lvb.z6, hvbVar);
                        i3.addView(textView4, j0f.t(-2, -2, 49, 36, 16, 36, 28));
                        LinearLayout linearLayout = new LinearLayout(context);
                        linearLayout.setOrientation(0);
                        linearLayout.setPadding(pl.M(16.0f), 0, pl.M(16.0f), 0);
                        i3.addView(linearLayout, j0f.k(0.0f, 0.0f, 0.0f, 16.0f, -1, -2));
                        final b61 b61Var = new b61(hvbVar, context, true);
                        b61Var.setRoundRadius(24);
                        b61Var.e();
                        b61Var.setText(ag6.M0(2131742771, null));
                        linearLayout.addView(b61Var, j0f.m(1.0f, 0, 44, 0, 6, 0));
                        final b61 i7 = wub.i(24, hvbVar, context, true);
                        i7.setText(ag6.M0(2131742756, null));
                        linearLayout.addView(i7, j0f.m(1.0f, 0, 44, 6, 0, 0));
                        final xp7 xp7Var = new xp7(context, i3, hvbVar);
                        xp7Var.x0 = new u85(i7);
                        final boolean z3 = z;
                        final wu6 wu6Var = new wu6(z3, i7, D, tonconnectsession, w85Var, textView2, bf0Var, textView);
                        final ?? r2 = new nt7() { // from class: d85
                            @Override // nt7
                            public final void didReceivedNotification(int i8, int i9, Object[] objArr) {
                                if (!z3 && objArr.length > 1) {
                                    Object obj = objArr[1];
                                    if (obj instanceof TL_wallet.tonConnectSession) {
                                        TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj;
                                        if (tonconnectsession2.id == tonconnectsession.id) {
                                            w85Var.e = tonconnectsession2;
                                        }
                                    }
                                }
                                wu6Var.run();
                            }
                        };
                        rt7.f(i).a(r2, i2);
                        wu6Var.run();
                        final boolean[] zArr = {false};
                        final TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr3 = inputtonconnectoauthsessionArr;
                        xp7Var.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: e85
                            @Override // android.content.DialogInterface.OnDismissListener
                            public final void onDismiss(DialogInterface dialogInterface) {
                                TL_wallet.inputTonConnectOauthSession inputtonconnectoauthsession;
                                rt7.f(i).n(r2, rt7.e4);
                                boolean[] zArr2 = zArr;
                                if (zArr2[0]) {
                                    return;
                                }
                                zArr2[0] = true;
                                if (!z3 || (inputtonconnectoauthsession = inputtonconnectoauthsessionArr3[0]) == null) {
                                    runnable.run();
                                } else {
                                    p85Var.a(inputtonconnectoauthsession);
                                }
                            }
                        });
                        xp7Var.show();
                        k.setOnClickListener(new f85(xp7Var, (byte) 0));
                        b61Var.setOnClickListener(new ig3(i7, xp7Var, (byte) 22));
                        final TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr4 = inputtonconnectoauthsessionArr;
                        i7.setOnClickListener(new View.OnClickListener() { // from class: g85
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                c cVar2 = D;
                                b95 b95Var = cVar2.g;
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
                                p85 p85Var2 = new p85(b61Var2, b61Var3, imageView, xp7Var, hvbVar, wu6Var, (byte) 0);
                                if (!z3) {
                                    b95Var.getClass();
                                    pl.e3(new ai4((Object) b95Var, (Object) w85Var, (Object) p85Var2, (byte) 18));
                                    return;
                                }
                                String y = cVar2.y();
                                byte[] E = cVar2.E();
                                byte[] bArr = E == null ? null : (byte[]) E.clone();
                                gg2 gg2Var = new gg2((Object) inputtonconnectoauthsessionArr4, (Object) p85Var2, (byte) 22);
                                b95Var.getClass();
                                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest2 = tL_urlAuthResultRequest;
                                if (!tL_urlAuthResultRequest2.request_wallet || tL_urlAuthResultRequest2.bot == null || TextUtils.isEmpty(tL_urlAuthResultRequest2.domain) || !TLObject.hasFlag(tL_urlAuthResultRequest2.flags, 512) || !TLObject.hasFlag(tL_urlAuthResultRequest2.flags, 1024) || TextUtils.isEmpty(tL_urlAuthResultRequest2.tc_client_id) || y == null || bArr == null) {
                                    gg2Var.a(null, "Missing wallet login request data");
                                    return;
                                }
                                try {
                                    JSONArray put = new JSONArray().put(new JSONObject().put("name", "ton_addr")).put(new JSONObject().put("name", "ton_proof").put("payload", "tc-login:" + tL_urlAuthResultRequest2.bot.id + ":" + tL_urlAuthResultRequest2.tc_client_id + ":" + tL_urlAuthResultRequest2.tc_session_id));
                                    TL_wallet.tonConnectCreateSession tonconnectcreatesession = new TL_wallet.tonConnectCreateSession();
                                    tonconnectcreatesession.dapp_client_id = tL_urlAuthResultRequest2.tc_client_id;
                                    tonconnectcreatesession.manifest_url = a10.k(new StringBuilder("https://"), tL_urlAuthResultRequest2.domain, "/tonconnect-manifest.json");
                                    b95Var.f.sendRequestTyped(tonconnectcreatesession, new qc(b), new b85(b95Var, (Object) gg2Var, (TLObject) tL_urlAuthResultRequest2, y, bArr, (Object) put, (byte) 2));
                                } catch (JSONException e) {
                                    gg2Var.a(null, b95.h("prepare OAuth request", e));
                                }
                            }
                        });
                        return xp7Var;
                    }
                }
                M0 = ag6.M0(2131742753, null);
                textView3.setText(M0);
                jwb.X(textView3, i5, hvbVar);
                i3.addView(textView3, j0f.t(-2, -2, 49, 36, 16, 36, 28));
                FrameLayout frameLayout22 = new FrameLayout(context);
                i3.addView(frameLayout22, j0f.k(0.0f, -12.0f, 0.0f, -12.0f, -1, -2));
                czcVar = new czc(context, R.drawable.wallet_card_qr, 46);
                czcVar.l(D);
                isAttachedToWindow = czcVar.isAttachedToWindow();
                i2 = rt7.e4;
                if (isAttachedToWindow) {
                }
                textView = textView3;
                czcVar.W = i;
                czcVar.a0 = D;
                if (czcVar.isAttachedToWindow()) {
                    rt7.f(i).b(czcVar, i2);
                }
                frameLayout22.addView(czcVar);
                TextView textView42 = new TextView(context);
                textView42.setTextSize(1, 14.0f);
                io9.p(textView42, 17, null, 2131742754);
                jwb.X(textView42, lvb.z6, hvbVar);
                i3.addView(textView42, j0f.t(-2, -2, 49, 36, 16, 36, 28));
                LinearLayout linearLayout2 = new LinearLayout(context);
                linearLayout2.setOrientation(0);
                linearLayout2.setPadding(pl.M(16.0f), 0, pl.M(16.0f), 0);
                i3.addView(linearLayout2, j0f.k(0.0f, 0.0f, 0.0f, 16.0f, -1, -2));
                final b61 b61Var2 = new b61(hvbVar, context, true);
                b61Var2.setRoundRadius(24);
                b61Var2.e();
                b61Var2.setText(ag6.M0(2131742771, null));
                linearLayout2.addView(b61Var2, j0f.m(1.0f, 0, 44, 0, 6, 0));
                final b61 i72 = wub.i(24, hvbVar, context, true);
                i72.setText(ag6.M0(2131742756, null));
                linearLayout2.addView(i72, j0f.m(1.0f, 0, 44, 6, 0, 0));
                final xp7 xp7Var2 = new xp7(context, i3, hvbVar);
                xp7Var2.x0 = new u85(i72);
                final boolean z32 = z;
                final wu6 wu6Var2 = new wu6(z32, i72, D, tonconnectsession, w85Var, textView2, bf0Var, textView);
                final d85 r22 = new nt7() { // from class: d85
                    @Override // nt7
                    public final void didReceivedNotification(int i8, int i9, Object[] objArr) {
                        if (!z32 && objArr.length > 1) {
                            Object obj = objArr[1];
                            if (obj instanceof TL_wallet.tonConnectSession) {
                                TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj;
                                if (tonconnectsession2.id == tonconnectsession.id) {
                                    w85Var.e = tonconnectsession2;
                                }
                            }
                        }
                        wu6Var2.run();
                    }
                };
                rt7.f(i).a(r22, i2);
                wu6Var2.run();
                final boolean[] zArr2 = {false};
                final TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr32 = inputtonconnectoauthsessionArr;
                xp7Var2.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: e85
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        TL_wallet.inputTonConnectOauthSession inputtonconnectoauthsession;
                        rt7.f(i).n(r22, rt7.e4);
                        boolean[] zArr22 = zArr2;
                        if (zArr22[0]) {
                            return;
                        }
                        zArr22[0] = true;
                        if (!z32 || (inputtonconnectoauthsession = inputtonconnectoauthsessionArr32[0]) == null) {
                            runnable.run();
                        } else {
                            p85Var.a(inputtonconnectoauthsession);
                        }
                    }
                });
                xp7Var2.show();
                k.setOnClickListener(new f85(xp7Var2, (byte) 0));
                b61Var2.setOnClickListener(new ig3(i72, xp7Var2, (byte) 22));
                final TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr42 = inputtonconnectoauthsessionArr;
                i72.setOnClickListener(new View.OnClickListener() { // from class: g85
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        c cVar2 = D;
                        b95 b95Var = cVar2.g;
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
                        p85 p85Var2 = new p85(b61Var22, b61Var3, imageView, xp7Var2, hvbVar, wu6Var2, (byte) 0);
                        if (!z32) {
                            b95Var.getClass();
                            pl.e3(new ai4((Object) b95Var, (Object) w85Var, (Object) p85Var2, (byte) 18));
                            return;
                        }
                        String y = cVar2.y();
                        byte[] E = cVar2.E();
                        byte[] bArr = E == null ? null : (byte[]) E.clone();
                        gg2 gg2Var = new gg2((Object) inputtonconnectoauthsessionArr42, (Object) p85Var2, (byte) 22);
                        b95Var.getClass();
                        TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest2 = tL_urlAuthResultRequest;
                        if (!tL_urlAuthResultRequest2.request_wallet || tL_urlAuthResultRequest2.bot == null || TextUtils.isEmpty(tL_urlAuthResultRequest2.domain) || !TLObject.hasFlag(tL_urlAuthResultRequest2.flags, 512) || !TLObject.hasFlag(tL_urlAuthResultRequest2.flags, 1024) || TextUtils.isEmpty(tL_urlAuthResultRequest2.tc_client_id) || y == null || bArr == null) {
                            gg2Var.a(null, "Missing wallet login request data");
                            return;
                        }
                        try {
                            JSONArray put = new JSONArray().put(new JSONObject().put("name", "ton_addr")).put(new JSONObject().put("name", "ton_proof").put("payload", "tc-login:" + tL_urlAuthResultRequest2.bot.id + ":" + tL_urlAuthResultRequest2.tc_client_id + ":" + tL_urlAuthResultRequest2.tc_session_id));
                            TL_wallet.tonConnectCreateSession tonconnectcreatesession = new TL_wallet.tonConnectCreateSession();
                            tonconnectcreatesession.dapp_client_id = tL_urlAuthResultRequest2.tc_client_id;
                            tonconnectcreatesession.manifest_url = a10.k(new StringBuilder("https://"), tL_urlAuthResultRequest2.domain, "/tonconnect-manifest.json");
                            b95Var.f.sendRequestTyped(tonconnectcreatesession, new qc(b), new b85(b95Var, (Object) gg2Var, (TLObject) tL_urlAuthResultRequest2, y, bArr, (Object) put, (byte) 2));
                        } catch (JSONException e) {
                            gg2Var.a(null, b95.h("prepare OAuth request", e));
                        }
                    }
                });
                return xp7Var2;
            }
        }
        z = z2;
        inputtonconnectoauthsessionArr = inputtonconnectoauthsessionArr2;
        frameLayout.addView(bf0Var, j0f.d(76, 76.0f, 49, 0.0f, 32.0f, 0.0f, 0.0f));
        i3.addView(frameLayout, j0f.o(-1, -2));
        TextView textView22 = new TextView(context);
        textView22.setTypeface(pl.o());
        textView22.setTextSize(1, 20.0f);
        textView22.setGravity(17);
        if (z) {
        }
        jwb.X(textView22, i5, hvbVar);
        i3.addView(textView22, j0f.t(-2, -2, 49, 36, 16, 36, 0));
        if (!z) {
        }
        if (!TextUtils.isEmpty(K0)) {
        }
        TextView textView32 = new TextView(context);
        textView32.setTextSize(1, 14.0f);
        textView32.setGravity(17);
        if (!z) {
        }
        M0 = ag6.M0(2131742753, null);
        textView32.setText(M0);
        jwb.X(textView32, i5, hvbVar);
        i3.addView(textView32, j0f.t(-2, -2, 49, 36, 16, 36, 28));
        FrameLayout frameLayout222 = new FrameLayout(context);
        i3.addView(frameLayout222, j0f.k(0.0f, -12.0f, 0.0f, -12.0f, -1, -2));
        czcVar = new czc(context, R.drawable.wallet_card_qr, 46);
        czcVar.l(D);
        isAttachedToWindow = czcVar.isAttachedToWindow();
        i2 = rt7.e4;
        if (isAttachedToWindow) {
        }
        textView = textView32;
        czcVar.W = i;
        czcVar.a0 = D;
        if (czcVar.isAttachedToWindow()) {
        }
        frameLayout222.addView(czcVar);
        TextView textView422 = new TextView(context);
        textView422.setTextSize(1, 14.0f);
        io9.p(textView422, 17, null, 2131742754);
        jwb.X(textView422, lvb.z6, hvbVar);
        i3.addView(textView422, j0f.t(-2, -2, 49, 36, 16, 36, 28));
        LinearLayout linearLayout22 = new LinearLayout(context);
        linearLayout22.setOrientation(0);
        linearLayout22.setPadding(pl.M(16.0f), 0, pl.M(16.0f), 0);
        i3.addView(linearLayout22, j0f.k(0.0f, 0.0f, 0.0f, 16.0f, -1, -2));
        final b61 b61Var22 = new b61(hvbVar, context, true);
        b61Var22.setRoundRadius(24);
        b61Var22.e();
        b61Var22.setText(ag6.M0(2131742771, null));
        linearLayout22.addView(b61Var22, j0f.m(1.0f, 0, 44, 0, 6, 0));
        final b61 i722 = wub.i(24, hvbVar, context, true);
        i722.setText(ag6.M0(2131742756, null));
        linearLayout22.addView(i722, j0f.m(1.0f, 0, 44, 6, 0, 0));
        final xp7 xp7Var22 = new xp7(context, i3, hvbVar);
        xp7Var22.x0 = new u85(i722);
        final boolean z322 = z;
        final wu6 wu6Var22 = new wu6(z322, i722, D, tonconnectsession, w85Var, textView22, bf0Var, textView);
        final d85 r222 = new nt7() { // from class: d85
            @Override // nt7
            public final void didReceivedNotification(int i8, int i9, Object[] objArr) {
                if (!z322 && objArr.length > 1) {
                    Object obj = objArr[1];
                    if (obj instanceof TL_wallet.tonConnectSession) {
                        TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj;
                        if (tonconnectsession2.id == tonconnectsession.id) {
                            w85Var.e = tonconnectsession2;
                        }
                    }
                }
                wu6Var22.run();
            }
        };
        rt7.f(i).a(r222, i2);
        wu6Var22.run();
        final boolean[] zArr22 = {false};
        final TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr322 = inputtonconnectoauthsessionArr;
        xp7Var22.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: e85
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                TL_wallet.inputTonConnectOauthSession inputtonconnectoauthsession;
                rt7.f(i).n(r222, rt7.e4);
                boolean[] zArr222 = zArr22;
                if (zArr222[0]) {
                    return;
                }
                zArr222[0] = true;
                if (!z322 || (inputtonconnectoauthsession = inputtonconnectoauthsessionArr322[0]) == null) {
                    runnable.run();
                } else {
                    p85Var.a(inputtonconnectoauthsession);
                }
            }
        });
        xp7Var22.show();
        k.setOnClickListener(new f85(xp7Var22, (byte) 0));
        b61Var22.setOnClickListener(new ig3(i722, xp7Var22, (byte) 22));
        final TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr422 = inputtonconnectoauthsessionArr;
        i722.setOnClickListener(new View.OnClickListener() { // from class: g85
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                c cVar2 = D;
                b95 b95Var = cVar2.g;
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
                p85 p85Var2 = new p85(b61Var222, b61Var3, imageView, xp7Var22, hvbVar, wu6Var22, (byte) 0);
                if (!z322) {
                    b95Var.getClass();
                    pl.e3(new ai4((Object) b95Var, (Object) w85Var, (Object) p85Var2, (byte) 18));
                    return;
                }
                String y = cVar2.y();
                byte[] E = cVar2.E();
                byte[] bArr = E == null ? null : (byte[]) E.clone();
                gg2 gg2Var = new gg2((Object) inputtonconnectoauthsessionArr422, (Object) p85Var2, (byte) 22);
                b95Var.getClass();
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest2 = tL_urlAuthResultRequest;
                if (!tL_urlAuthResultRequest2.request_wallet || tL_urlAuthResultRequest2.bot == null || TextUtils.isEmpty(tL_urlAuthResultRequest2.domain) || !TLObject.hasFlag(tL_urlAuthResultRequest2.flags, 512) || !TLObject.hasFlag(tL_urlAuthResultRequest2.flags, 1024) || TextUtils.isEmpty(tL_urlAuthResultRequest2.tc_client_id) || y == null || bArr == null) {
                    gg2Var.a(null, "Missing wallet login request data");
                    return;
                }
                try {
                    JSONArray put = new JSONArray().put(new JSONObject().put("name", "ton_addr")).put(new JSONObject().put("name", "ton_proof").put("payload", "tc-login:" + tL_urlAuthResultRequest2.bot.id + ":" + tL_urlAuthResultRequest2.tc_client_id + ":" + tL_urlAuthResultRequest2.tc_session_id));
                    TL_wallet.tonConnectCreateSession tonconnectcreatesession = new TL_wallet.tonConnectCreateSession();
                    tonconnectcreatesession.dapp_client_id = tL_urlAuthResultRequest2.tc_client_id;
                    tonconnectcreatesession.manifest_url = a10.k(new StringBuilder("https://"), tL_urlAuthResultRequest2.domain, "/tonconnect-manifest.json");
                    b95Var.f.sendRequestTyped(tonconnectcreatesession, new qc(b), new b85(b95Var, (Object) gg2Var, (TLObject) tL_urlAuthResultRequest2, y, bArr, (Object) put, (byte) 2));
                } catch (JSONException e) {
                    gg2Var.a(null, b95.h("prepare OAuth request", e));
                }
            }
        });
        return xp7Var22;
    }

    public static LinearLayout F(Context context, String str, hvb hvbVar) {
        LinearLayout i = io9.i(context, 1);
        int M = pl.M(16.0f);
        int i2 = lvb.d6;
        ShapeDrawable b0 = lvb.b0(M, lvb.v0(i2, hvbVar));
        fwb M2 = jwb.M(i2);
        i.setBackground(b0);
        jwb.j(i, b0, M2, null, hvbVar);
        pj5 pj5Var = new pj5(context, hvbVar);
        pj5Var.setText(str);
        i.addView(pj5Var, j0f.o(-1, -2));
        return i;
    }

    public static void G(String str, JSONObject jSONObject) {
        H(str, jSONObject);
        switch (x(TeXSymbolParser.TYPE_ATTR, jSONObject)) {
            case "binary":
                String x = x("bytes", jSONObject);
                if (!x.matches("[A-Za-z0-9+/]*={0,2}") || !Base64.encodeToString(Base64.decode(x, 2), 2).replace("=", "").equals(x.replace("=", ""))) {
                    zf6.i("Invalid base64 data");
                    break;
                }
                break;
            case "cell":
                x("schema", jSONObject);
                if (!WalletEngine2.isValidCellBoc(x("cell", jSONObject))) {
                    zf6.i("Invalid data cell");
                    break;
                }
                break;
            case "text":
                x("text", jSONObject);
                break;
            default:
                zf6.i("Unknown signing data type");
                break;
        }
    }

    public static void H(String str, JSONObject jSONObject) {
        if (jSONObject.has("network") && !"-239".equals(x("network", jSONObject))) {
            zf6.i("Wrong network");
        } else {
            if (!jSONObject.has("from") || WalletEngine2.sameTonConnectAddress(x("from", jSONObject), str)) {
                return;
            }
            zf6.i("Wrong signer");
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
            zf6.i("Invalid or expired transaction");
            return;
        }
        if (jSONObject.has("items")) {
            zf6.i("Structured transactions are not supported");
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
            z85 z85Var = new z85(jSONArray.getJSONObject(i2));
            long j2 = z85Var.e;
            long j3 = j + j2;
            if (!((j2 ^ j) < 0) && !((j ^ j3) >= 0)) {
                throw new ArithmeticException();
            }
            arrayList.add(z85Var);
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

    public static LinearLayout b(Context context, CharSequence charSequence, CharSequence charSequence2, SpannableStringBuilder spannableStringBuilder, String str, hvb hvbVar) {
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
        linearLayout.addView(imageView, j0f.q(46, 46, 0.0f, 16, 0, 0, 12, 0));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(48);
        TextView textView = new TextView(context);
        xq8.v(textView, 1, 16.0f);
        int i = lvb.G6;
        jwb.X(textView, i, hvbVar);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        textView.setText(charSequence);
        LinearLayout.LayoutParams o = j0f.o(-1, -2);
        o.weight = 0.0f;
        linearLayout2.addView(textView, o);
        if (!TextUtils.isEmpty(charSequence2)) {
            TextView textView2 = new TextView(context);
            textView2.setTextSize(1, 14.0f);
            jwb.X(textView2, lvb.z6, hvbVar);
            textView2.setSingleLine(true);
            textView2.setEllipsize(TextUtils.TruncateAt.END);
            textView2.setText(charSequence2);
            linearLayout2.addView(textView2, j0f.k(0.0f, 3.0f, 0.0f, 0.0f, -1, -2));
        }
        if (!TextUtils.isEmpty(str)) {
            TextView textView3 = new TextView(context);
            d87 d87Var = new d87(0, false, false, null);
            d87Var.x = false;
            d87Var.w = Integer.valueOf(lvb.v0(lvb.am, hvbVar));
            textView3.setBackground(d87Var);
            textView3.setPadding(pl.M(19.0f), pl.M(9.0f), pl.M(15.0f), pl.M(8.0f));
            textView3.setTextSize(1, 15.0f);
            jwb.X(textView3, i, hvbVar);
            textView3.setMaxLines(2);
            textView3.setText(str);
            linearLayout2.addView(textView3, j0f.k(0.0f, 6.0f, 0.0f, 0.0f, -2, -2));
        }
        linearLayout.addView(linearLayout2, j0f.p(0, -2, 1.0f, 16));
        if (!TextUtils.isEmpty(spannableStringBuilder)) {
            TextView textView4 = new TextView(context);
            textView4.setTypeface(pl.o());
            textView4.setTextSize(1, 14.0f);
            textView4.setGravity(21);
            textView4.setText(spannableStringBuilder);
            if (spannableStringBuilder.toString().startsWith("+")) {
                i = lvb.lk;
            }
            jwb.X(textView4, i, hvbVar);
            linearLayout.addView(textView4, j0f.q(-2, -2, 0.0f, 16, 8, 0, 0, 0));
        }
        return linearLayout;
    }

    public static JSONObject f(v65 v65Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, byte[] bArr2, int i) {
        if (tonconnectsession.client_id == null) {
            zf6.i("Missing registered session key");
            return null;
        }
        JSONObject jSONObject = new JSONObject(WalletEngine2.tonConnectCrypto(v65Var, tonconnectsession, str, bArr, new JSONObject().put("decrypt", Base64.encodeToString(bArr2, 2))).getString("plaintext"));
        Object obj = jSONObject.get("id");
        if (!(obj instanceof String) || !((String) obj).matches("[\\x20-\\x7e]{1,100}")) {
            zf6.i("Request ID must contain 1–100 printable ASCII characters");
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

    public static TextView g(Context context, String str, hvb hvbVar) {
        TextView textView = new TextView(context);
        xq8.v(textView, 1, 14.0f);
        jwb.X(textView, lvb.Fi, hvbVar);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) str);
        textView.setText(spannableStringBuilder);
        return textView;
    }

    public static String h(String str, Exception exc) {
        ef4.e("[gram-wallet] TON Connect ".concat(str), exc);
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
        spannableStringBuilder.append((CharSequence) ag6.M0(2131749279, null));
        spannableStringBuilder.setSpan(new ForegroundColorSpan(-9577217), length, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    public static String k(long j, long j2) {
        StringBuilder o = xq8.o(j, "tonconnect_reply.", ".");
        o.append(j2);
        return o.toString();
    }

    public static void m(String str, String str2) {
        if (str2 != null) {
            ef4.d("[gram-wallet] TON Connect " + str + ": " + str2);
        }
    }

    public static String n(String str) {
        URI create = URI.create(str);
        if ("https".equalsIgnoreCase(create.getScheme()) && create.getHost() != null) {
            return create.getHost().toLowerCase(Locale.ROOT);
        }
        zf6.i("Manifest URL must use HTTPS and include a host");
        return null;
    }

    public static void q(Context context, int i, long j, int i2, hvb hvbVar, fa6 fa6Var) {
        c D = c.D(i);
        b95 b95Var = D.g;
        h85 h85Var = new h85(context, i, D, hvbVar, fa6Var);
        if (b95Var.h || b95Var.g != null) {
            h85Var.a(null, "A TON Connect request is already open");
            return;
        }
        String string = kh7.s1(b95Var.a).a4.getString(k(j, i2), null);
        if (string == null) {
            b95Var.h = true;
            b95Var.b.D0(new fc7((Object) b95Var, j, (Object) h85Var, i2, (byte) 6));
            return;
        }
        b95Var.h = true;
        d75 d75Var = new d75(b95Var, h85Var, (byte) 3);
        try {
            b95Var.E(j, i2, new JSONObject(string), d75Var);
        } catch (Exception e) {
            d75Var.a(h("restore response", e));
        }
    }

    public static y85 r(v65 v65Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, String str2, String str3, String str4, TL_wallet.tonConnectChallenge tonconnectchallenge, int i) {
        JSONObject jSONObject = new JSONObject(str2);
        if (!str3.equals(jSONObject.getString("manifestUrl"))) {
            zf6.i("Manifest URL changed");
            return null;
        }
        String n = n(str3);
        TL_wallet.tonConnectManifest tonconnectmanifest = tonconnectsession.manifest;
        if (tonconnectmanifest != null && n.equals(n(tonconnectmanifest.url))) {
            return s(v65Var, tonconnectsession, str, bArr, jSONObject.getJSONArray("items"), n, str4, tonconnectchallenge, i);
        }
        zf6.i("Manifest domain does not match the connection request");
        return null;
    }

    public static y85 s(v65 v65Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, JSONArray jSONArray, String str2, String str3, TL_wallet.tonConnectChallenge tonconnectchallenge, int i) {
        JSONObject jSONObject;
        String str4;
        int i2;
        String str5;
        String str6;
        v65 v65Var2 = v65Var;
        JSONArray jSONArray2 = jSONArray;
        if (jSONArray2.length() == 0) {
            zf6.i("Empty connect request");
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
                    zf6.i("Missing ton_addr item");
                    return null;
                }
                if (tonconnectchallenge != null) {
                    put.put("challenge", Base64.encodeToString(tonconnectchallenge.challenge, 2));
                }
                JSONObject jSONObject2 = WalletEngine2.tonConnectCrypto(v65Var2, tonconnectsession, str, bArr, put);
                if (tonconnectchallenge == null) {
                    return new y85(jSONObject2);
                }
                if (tonconnectchallenge.event_id < 0) {
                    zf6.i("Invalid connect event ID");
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
                        JSONObject jSONObject4 = WalletEngine2.tonConnectCrypto(v65Var2, tonconnectsession, str, bArr, new JSONObject().put("proofDomain", str2).put("proofPayload", string2).put("timestamp", i));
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
                    v65Var2 = v65Var;
                    jSONArray2 = jSONArray;
                    str9 = str4;
                    str7 = str5;
                    str8 = str6;
                    jSONObject2 = jSONObject;
                }
                JSONObject jSONObject5 = jSONObject2;
                JSONObject put2 = new JSONObject().put("event", "connect").put("id", tonconnectchallenge.event_id).put("payload", new JSONObject().put("items", jSONArray3).put("device", new JSONObject().put("platform", "android").put("appName", "telegram").put("appVersion", e21.c).put("maxProtocolVersion", 2).put("features", new JSONArray().put(new JSONObject().put("name", "SendTransaction").put("maxMessages", rt7.d4)).put(new JSONObject().put("name", "SignMessage").put("maxMessages", rt7.d4)).put(new JSONObject().put("name", "SignData").put("types", new JSONArray().put("text").put("binary").put("cell"))))));
                if (str3 != null) {
                    put2.put("response", new JSONObject().put("error", new JSONObject().put("code", 400).put("message", "Embedded request is not supported")));
                }
                JSONObject jSONObject6 = WalletEngine2.tonConnectCrypto(v65Var, tonconnectsession, str, bArr, new JSONObject().put("encrypt", put2));
                jSONObject6.put("challengeAnswer", jSONObject5.getString("challengeAnswer"));
                y85 y85Var = new y85(jSONObject6);
                y85Var.d = walletownershipproof;
                return y85Var;
            }
            JSONObject jSONObject7 = jSONArray2.getJSONObject(i3);
            int i5 = i3;
            if (!hashSet.add(jSONObject7.getString("name"))) {
                zf6.i("Duplicate connect item");
                return null;
            }
            if ("ton_addr".equals(jSONObject7.getString("name")) && jSONObject7.has("network") && !"-239".equals(jSONObject7.getString("network"))) {
                zf6.i("Requested network does not match the wallet network");
                return null;
            }
            if ("ton_proof".equals(jSONObject7.getString("name"))) {
                if (str2.replaceFirst("\\.$", "").equals("telegram.org")) {
                    zf6.i("The telegram.org proof domain is reserved for wallet import");
                    return null;
                }
                jSONObject7.getString("payload");
            }
            i3 = i5 + 1;
        }
    }

    public static y85 t(v65 v65Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, long j) {
        if (j < 0 || tonconnectsession.client_id == null) {
            zf6.i("Invalid disconnect session or event ID");
            return null;
        }
        return new y85(WalletEngine2.tonConnectCrypto(v65Var, tonconnectsession, str, bArr, new JSONObject().put("encrypt", new JSONObject().put("event", "disconnect").put("id", j).put("payload", new JSONObject()))));
    }

    public static TextView v(Context context, CharSequence charSequence, int i, hvb hvbVar) {
        TextView textView = new TextView(context);
        textView.setText(charSequence);
        textView.setTextSize(1, i);
        jwb.X(textView, lvb.G6, hvbVar);
        textView.setGravity(17);
        return textView;
    }

    public static boolean w(w85 w85Var) {
        if (w85Var != null) {
            try {
                JSONArray jSONArray = new JSONObject(w85Var.a).getJSONArray("items");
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
        zf6.i(str.concat(" must be a string"));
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
        StringBuilder p = xq8.p("[gram-wallet] TON Connect ", str, ": ");
        p.append(tL_error == null ? "" : io9.k(new StringBuilder("code="), tL_error.code, " "));
        p.append(str2);
        ef4.d(p.toString());
        return str2;
    }

    public final boolean A(x85 x85Var) {
        if (x85Var.q) {
            return false;
        }
        String str = x85Var.h;
        c cVar = this.b;
        return Objects.equals(str, cVar.y()) && Arrays.equals(x85Var.g, cVar.E());
    }

    public final void B(x85 x85Var, v65 v65Var, fkc fkcVar) {
        WalletEngine2 walletEngine2 = this.b.b;
        if (walletEngine2 != null) {
            boolean A = A(x85Var);
            int i = x85Var.b;
            TL_wallet.tonConnectSession tonconnectsession = x85Var.a;
            if (A && !i(x85Var)) {
                String string = kh7.s1(this.a).a4.getString(k(tonconnectsession.id, i).concat(".transfer"), null);
                if (string == null) {
                    walletEngine2.prepareTonConnectTransfer(v65Var, x85Var.f, "ton-connect:" + tonconnectsession.id + ":" + i, new mv0((Object) this, (Object) x85Var, (Object) v65Var, (Object) fkcVar, (byte) 9));
                    return;
                }
                try {
                    JSONObject jSONObject = new JSONObject(string);
                    TL_wallet.sendTransfer sendtransfer = new TL_wallet.sendTransfer();
                    sendtransfer.user_id = new TLRPC.TL_inputUserEmpty();
                    sendtransfer.data_normal = Base64.decode(jSONObject.getString("boc"), 2);
                    sendtransfer.random_id = jSONObject.getLong("randomId");
                    this.f.sendRequestTyped(sendtransfer, new qc((byte) 0), new qn1(this, fkcVar, x85Var, v65Var, sendtransfer, (byte) 6));
                    return;
                } catch (Exception e) {
                    fkcVar.a(h("restore transfer", e));
                    return;
                }
            }
        }
        y(x85Var, v65Var, null, 0, "Wallet unavailable or request expired", fkcVar);
    }

    public final void E(long j, int i, JSONObject jSONObject, fkc fkcVar) {
        TL_wallet.tonConnectSubmitResponse tonconnectsubmitresponse = new TL_wallet.tonConnectSubmitResponse();
        tonconnectsubmitresponse.session_id = j;
        tonconnectsubmitresponse.msg_id = i;
        tonconnectsubmitresponse.trace_id = jSONObject.optString("traceId", null);
        tonconnectsubmitresponse.body = Base64.decode(jSONObject.optString("body"), 2);
        this.f.sendRequestTyped(tonconnectsubmitresponse, new qc((byte) 0), new vg(this, fkcVar, jSONObject, j, i));
    }

    public final boolean c(w85 w85Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr) {
        TL_wallet.tonConnectManifest tonconnectmanifest;
        TL_wallet.tonConnectSession tonconnectsession2 = w85Var.e;
        if (tonconnectsession2.closed || tonconnectsession2.closing || tonconnectsession2.manifest_error != null || (tonconnectmanifest = tonconnectsession2.manifest) == null || !Objects.equals(tonconnectmanifest.url, tonconnectsession.manifest.url) || !Objects.equals(w85Var.e.manifest.name, tonconnectsession.manifest.name)) {
            return false;
        }
        TLRPC.WebDocument webDocument = w85Var.e.manifest.icon;
        TLRPC.WebDocument webDocument2 = tonconnectsession.manifest.icon;
        if ((webDocument != webDocument2 && (webDocument == null || webDocument2 == null || !Objects.equals(webDocument.url, webDocument2.url))) || !Arrays.equals(w85Var.e.nonce, tonconnectsession.nonce)) {
            return false;
        }
        c cVar = this.b;
        return str.equals(cVar.y()) && Arrays.equals(bArr, cVar.E());
    }

    public final void d(int i, long j, fkc fkcVar) {
        long j2 = i;
        kh7.s1(this.a).a4.edit().remove(k(j, j2)).remove(k(j, j2).concat(".transfer")).apply();
        x85 x85Var = this.g;
        if (x85Var != null && x85Var.a.id == j && x85Var.b == i) {
            x85Var.n = true;
        }
        fkcVar.a(null);
    }

    public final void e(x85 x85Var, boolean z, fkc fkcVar) {
        boolean z2 = x85Var.m;
        TL_wallet.tonConnectSession tonconnectsession = x85Var.a;
        if (z2) {
            return;
        }
        if (x85Var.n || i(x85Var) || !A(x85Var) || !(z || x85Var.l >= 0 || "disconnect".equals(x85Var.e) || x85Var.p)) {
            fkcVar.a("Request expired, was processed, or the wallet changed");
            return;
        }
        x85Var.m = true;
        tt ttVar = new tt(this, x85Var, fkcVar, (byte) 23);
        String string = kh7.s1(this.a).a4.getString(k(tonconnectsession.id, x85Var.b), null);
        if (string == null) {
            this.b.F(true, false, false, new h65(this, ttVar, x85Var, z, (byte) 1));
            return;
        }
        try {
            try {
                E(tonconnectsession.id, x85Var.b, new JSONObject(string), ttVar);
            } catch (Exception e) {
                e = e;
                ttVar = ttVar;
                ttVar.a(h("restore response", e));
            }
        } catch (Exception e2) {
            e = e2;
        }
    }

    public final boolean i(x85 x85Var) {
        long currentTime = this.f.getCurrentTime();
        if (x85Var.c <= currentTime) {
            return true;
        }
        a95 a95Var = x85Var.f;
        if (a95Var == null) {
            return false;
        }
        long j = a95Var.a;
        return j != 0 && j <= currentTime;
    }

    public final /* synthetic */ void l(TL_wallet.tonConnectSession tonconnectsession, String str, a82 a82Var) {
        if (this.c.remove(Long.valueOf(tonconnectsession.id))) {
            if (str == null) {
                Collection.-EL.removeIf(this.d, new c85(tonconnectsession, (byte) 1));
                this.b.W();
            }
            a82Var.a(str);
        }
    }

    public final void o(int i, long j) {
        x85 x85Var = this.g;
        if (x85Var == null || x85Var.a.id != j || x85Var.b != i || x85Var.m) {
            return;
        }
        x85Var.n = true;
        Runnable runnable = x85Var.r;
        if (runnable != null) {
            runnable.run();
        }
    }

    public final void p(TL_wallet.tonConnectSession tonconnectsession) {
        TL_wallet.tonConnectManifest tonconnectmanifest;
        TL_wallet.tonConnectManifest tonconnectmanifest2;
        TLRPC.WebDocument webDocument;
        TLRPC.WebDocument webDocument2;
        c85 c85Var = new c85(tonconnectsession, (byte) 0);
        ArrayList arrayList = this.d;
        Collection.-EL.removeIf(arrayList, c85Var);
        if (!tonconnectsession.closed) {
            arrayList.add(tonconnectsession);
        }
        x85 x85Var = this.g;
        if (x85Var != null) {
            TL_wallet.tonConnectSession tonconnectsession2 = x85Var.a;
            if (tonconnectsession2.id == tonconnectsession.id && (tonconnectsession.closed || tonconnectsession.closing || !Objects.equals(tonconnectsession.client_id, tonconnectsession2.client_id) || !Arrays.equals(tonconnectsession.nonce, tonconnectsession2.nonce) || (tonconnectmanifest = tonconnectsession.manifest) == null || (tonconnectmanifest2 = tonconnectsession2.manifest) == null || !Objects.equals(tonconnectmanifest.url, tonconnectmanifest2.url) || !Objects.equals(tonconnectsession.manifest.name, tonconnectsession2.manifest.name) || ((webDocument = tonconnectsession.manifest.icon) != (webDocument2 = tonconnectsession2.manifest.icon) && (webDocument == null || webDocument2 == null || !Objects.equals(webDocument.url, webDocument2.url))))) {
                x85Var.q = true;
                o(x85Var.b, tonconnectsession.id);
            }
        }
        rt7.f(this.a).k(rt7.e4, this.b, tonconnectsession);
    }

    public final void u(x85 x85Var) {
        x85Var.r = null;
        if (x85Var.m || this.g != x85Var) {
            return;
        }
        this.g = null;
    }

    public final void y(x85 x85Var, v65 v65Var, Object obj, int i, String str, fkc fkcVar) {
        Utilities.e.b(new eu((Object) this, (Object) x85Var, i, obj, (Object) str, (Object) v65Var, (Object) fkcVar, (byte) 6));
    }
}
