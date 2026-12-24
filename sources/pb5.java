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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class pb5 {
    public final int a;
    public final c b;
    public final HashSet c = new HashSet();
    public final ArrayList d = new ArrayList();
    public int e;
    public final ConnectionsManager f;
    public lb5 g;
    public boolean h;

    public pb5(c cVar) {
        this.e = -1;
        int i = cVar.a;
        this.a = i;
        this.b = cVar;
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
        this.f = connectionsManager;
        if (this.e >= 0) {
            return;
        }
        this.e = connectionsManager.sendRequestTyped(new TLMethod_wallet_tonConnectGetSessions(), new tc((byte) 0), new ny4((Object) this, (byte) 8));
    }

    public static String C(String str) {
        if (TextUtils.isEmpty(str)) {
            return wi6.M0(2131742360, null);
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
    /* JADX WARN: Type inference failed for: r2v28, types: [qa5, tw7] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ct7 D(Context context, final int i, final kb5 kb5Var, final TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest, final k0c k0cVar, final db5 db5Var, final Runnable runnable) {
        TLRPC.WebDocument webDocument;
        boolean z;
        TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr;
        String L0;
        String M0;
        f5d f5dVar;
        boolean isAttachedToWindow;
        int i2;
        TextView textView;
        c cVar;
        final c F = c.F(i);
        boolean z2 = tL_urlAuthResultRequest != null;
        final TL_wallet.tonConnectSession tonconnectsession = z2 ? null : kb5Var.e;
        TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr2 = {null};
        LinearLayout i3 = nu9.i(context, 1);
        FrameLayout frameLayout = new FrameLayout(context);
        final ImageView k = ho4.k(context, R.drawable.ic_ab_close);
        k.setScaleType(ImageView.ScaleType.CENTER);
        int i4 = p0c.c6;
        tx9 d0 = p0c.d0(p0c.u0(i4, k0cVar), 1, -1);
        n1c M = r1c.M(i4);
        k.setBackground(d0);
        r1c.j(k, d0, null, M, k0cVar);
        int i5 = p0c.A6;
        r1c.s(k, i5, k0cVar, PorterDuff.Mode.SRC_IN);
        bdf.a(k);
        frameLayout.addView(k, n6f.d(48, 48.0f, 51, 4.0f, 0.0f, 0.0f, 0.0f));
        mf0 mf0Var = new mf0(context);
        mf0Var.setRoundRadius(bm.M(38.0f));
        if (z2) {
            ad0 ad0Var = new ad0((k0c) null);
            ad0Var.q(tL_urlAuthResultRequest.bot);
            mf0Var.g(tL_urlAuthResultRequest.bot, ad0Var);
        } else {
            TL_wallet.tonConnectManifest tonconnectmanifest = tonconnectsession.manifest;
            if (tonconnectmanifest != null && (webDocument = tonconnectmanifest.icon) != null) {
                z = z2;
                inputtonconnectoauthsessionArr = inputtonconnectoauthsessionArr2;
                mf0Var.q(gu5.p(vbd.c(webDocument)), "76_76", null, tonconnectsession.manifest);
                frameLayout.addView(mf0Var, n6f.d(76, 76.0f, 49, 0.0f, 32.0f, 0.0f, 0.0f));
                i3.addView(frameLayout, n6f.o(-1, -2));
                TextView textView2 = new TextView(context);
                textView2.setTypeface(bm.o());
                textView2.setTextSize(1, 20.0f);
                textView2.setGravity(17);
                if (z) {
                    TL_wallet.tonConnectManifest tonconnectmanifest2 = tonconnectsession.manifest;
                    if (tonconnectmanifest2 != null) {
                        textView2.setText(wi6.V(null, null, 2131742631, tonconnectmanifest2.name));
                    } else {
                        textView2.setText(wi6.M0(2131742630, null));
                    }
                } else {
                    textView2.setText(wi6.V(null, null, 2131742631, moc.r(tL_urlAuthResultRequest.bot)));
                }
                r1c.X(textView2, i5, k0cVar);
                i3.addView(textView2, n6f.t(-2, -2, 49, 36, 16, 36, 0));
                L0 = !z ? tL_urlAuthResultRequest.domain : bm.L0(kb5Var.b, false);
                if (!TextUtils.isEmpty(L0)) {
                    i3.addView(g(context, L0, k0cVar), n6f.t(-2, -2, 49, 36, 6, 36, 0));
                }
                TextView textView3 = new TextView(context);
                textView3.setTextSize(1, 14.0f);
                textView3.setGravity(17);
                if (!z) {
                    F.g.getClass();
                    if (!w(kb5Var)) {
                        M0 = wi6.M0(2131742634, null);
                        textView3.setText(M0);
                        r1c.X(textView3, i5, k0cVar);
                        i3.addView(textView3, n6f.t(-2, -2, 49, 36, 16, 36, 28));
                        FrameLayout frameLayout2 = new FrameLayout(context);
                        i3.addView(frameLayout2, n6f.k(0.0f, -12.0f, 0.0f, -12.0f, -1, -2));
                        f5dVar = new f5d(context, R.drawable.wallet_card_qr, 46);
                        f5dVar.m(F);
                        isAttachedToWindow = f5dVar.isAttachedToWindow();
                        i2 = xw7.h4;
                        if (isAttachedToWindow || (cVar = f5dVar.b0) == null) {
                            textView = textView3;
                        } else {
                            textView = textView3;
                            int i6 = f5dVar.a0;
                            if (i6 != i || cVar != F) {
                                xw7.f(i6).n(f5dVar, i2);
                            }
                        }
                        f5dVar.a0 = i;
                        f5dVar.b0 = F;
                        if (f5dVar.isAttachedToWindow() && f5dVar.b0 != null) {
                            xw7.f(i).b(f5dVar, i2);
                        }
                        frameLayout2.addView(f5dVar);
                        TextView textView4 = new TextView(context);
                        textView4.setTextSize(1, 14.0f);
                        nu9.q(textView4, 17, null, 2131742633);
                        r1c.X(textView4, p0c.t6, k0cVar);
                        i3.addView(textView4, n6f.t(-2, -2, 49, 36, 16, 36, 28));
                        LinearLayout linearLayout = new LinearLayout(context);
                        linearLayout.setOrientation(0);
                        linearLayout.setPadding(bm.M(16.0f), 0, bm.M(16.0f), 0);
                        i3.addView(linearLayout, n6f.k(0.0f, 0.0f, 0.0f, 16.0f, -1, -2));
                        final l61 l61Var = new l61(k0cVar, context, true);
                        l61Var.setRoundRadius(24);
                        l61Var.e();
                        l61Var.setText(wi6.M0(2131742651, null));
                        linearLayout.addView(l61Var, n6f.m(1.0f, 0, 44, 0, 6, 0));
                        final l61 i7 = m0c.i(24, k0cVar, context, true);
                        i7.setText(wi6.M0(2131742635, null));
                        linearLayout.addView(i7, n6f.m(1.0f, 0, 44, 6, 0, 0));
                        final ct7 ct7Var = new ct7(context, i3, k0cVar);
                        ct7Var.x0 = new ib5(i7);
                        final boolean z3 = z;
                        final vx6 vx6Var = new vx6(z3, i7, F, tonconnectsession, kb5Var, textView2, mf0Var, textView);
                        final ?? r2 = new tw7() { // from class: qa5
                            @Override // tw7
                            public final void didReceivedNotification(int i8, int i9, Object[] objArr) {
                                if (!z3 && objArr.length > 1) {
                                    Object obj = objArr[1];
                                    if (obj instanceof TL_wallet.tonConnectSession) {
                                        TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj;
                                        if (tonconnectsession2.id == tonconnectsession.id) {
                                            kb5Var.e = tonconnectsession2;
                                        }
                                    }
                                }
                                vx6Var.run();
                            }
                        };
                        xw7.f(i).a(r2, i2);
                        vx6Var.run();
                        final boolean[] zArr = {false};
                        final TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr3 = inputtonconnectoauthsessionArr;
                        ct7Var.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: ra5
                            @Override // android.content.DialogInterface.OnDismissListener
                            public final void onDismiss(DialogInterface dialogInterface) {
                                TL_wallet.inputTonConnectOauthSession inputtonconnectoauthsession;
                                xw7.f(i).n(r2, xw7.h4);
                                boolean[] zArr2 = zArr;
                                if (zArr2[0]) {
                                    return;
                                }
                                zArr2[0] = true;
                                if (!z3 || (inputtonconnectoauthsession = inputtonconnectoauthsessionArr3[0]) == null) {
                                    runnable.run();
                                } else {
                                    db5Var.a(inputtonconnectoauthsession);
                                }
                            }
                        });
                        ct7Var.show();
                        k.setOnClickListener(new sa5(ct7Var, (byte) 0));
                        l61Var.setOnClickListener(new bh3(i7, ct7Var, (byte) 24));
                        final TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr4 = inputtonconnectoauthsessionArr;
                        i7.setOnClickListener(new View.OnClickListener() { // from class: ta5
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                c cVar2 = F;
                                pb5 pb5Var = cVar2.g;
                                l61 l61Var2 = l61.this;
                                if (l61Var2.R) {
                                    return;
                                }
                                l61Var2.setLoading(true);
                                l61 l61Var3 = l61Var;
                                l61Var3.setEnabled(false);
                                ImageView imageView = k;
                                imageView.setEnabled(false);
                                db5 db5Var2 = new db5(l61Var2, l61Var3, imageView, ct7Var, k0cVar, vx6Var, (byte) 0);
                                if (!z3) {
                                    pb5Var.getClass();
                                    bm.g3(new ui4((Object) pb5Var, (Object) kb5Var, (Object) db5Var2, (byte) 18));
                                    return;
                                }
                                String A = cVar2.A();
                                byte[] G = cVar2.G();
                                byte[] bArr = G == null ? null : (byte[]) G.clone();
                                xg2 xg2Var = new xg2((Object) inputtonconnectoauthsessionArr4, (Object) db5Var2, (byte) 21);
                                pb5Var.getClass();
                                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest2 = tL_urlAuthResultRequest;
                                if (!tL_urlAuthResultRequest2.request_wallet || tL_urlAuthResultRequest2.bot == null || TextUtils.isEmpty(tL_urlAuthResultRequest2.domain) || !TLObject.hasFlag(tL_urlAuthResultRequest2.flags, 512) || !TLObject.hasFlag(tL_urlAuthResultRequest2.flags, 1024) || TextUtils.isEmpty(tL_urlAuthResultRequest2.tc_client_id) || A == null || bArr == null) {
                                    xg2Var.a(null, "Missing wallet login request data");
                                    return;
                                }
                                try {
                                    JSONArray put = new JSONArray().put(new JSONObject().put("name", "ton_addr")).put(new JSONObject().put("name", "ton_proof").put("payload", "tc-login:" + tL_urlAuthResultRequest2.bot.id + ":" + tL_urlAuthResultRequest2.tc_client_id + ":" + tL_urlAuthResultRequest2.tc_session_id));
                                    TLMethod_wallet_tonConnectCreateSession tLMethod_wallet_tonConnectCreateSession = new TLMethod_wallet_tonConnectCreateSession();
                                    tLMethod_wallet_tonConnectCreateSession.dapp_client_id = tL_urlAuthResultRequest2.tc_client_id;
                                    tLMethod_wallet_tonConnectCreateSession.manifest_url = o40.l(new StringBuilder("https://"), tL_urlAuthResultRequest2.domain, "/tonconnect-manifest.json");
                                    pb5Var.f.sendRequestTyped(tLMethod_wallet_tonConnectCreateSession, new tc((byte) 0), new oa5(pb5Var, (Object) xg2Var, (TLObject) tL_urlAuthResultRequest2, A, bArr, (Object) put, (byte) 2));
                                } catch (JSONException e) {
                                    xg2Var.a(null, pb5.h("prepare OAuth request", e));
                                }
                            }
                        });
                        return ct7Var;
                    }
                }
                M0 = wi6.M0(2131742632, null);
                textView3.setText(M0);
                r1c.X(textView3, i5, k0cVar);
                i3.addView(textView3, n6f.t(-2, -2, 49, 36, 16, 36, 28));
                FrameLayout frameLayout22 = new FrameLayout(context);
                i3.addView(frameLayout22, n6f.k(0.0f, -12.0f, 0.0f, -12.0f, -1, -2));
                f5dVar = new f5d(context, R.drawable.wallet_card_qr, 46);
                f5dVar.m(F);
                isAttachedToWindow = f5dVar.isAttachedToWindow();
                i2 = xw7.h4;
                if (isAttachedToWindow) {
                }
                textView = textView3;
                f5dVar.a0 = i;
                f5dVar.b0 = F;
                if (f5dVar.isAttachedToWindow()) {
                    xw7.f(i).b(f5dVar, i2);
                }
                frameLayout22.addView(f5dVar);
                TextView textView42 = new TextView(context);
                textView42.setTextSize(1, 14.0f);
                nu9.q(textView42, 17, null, 2131742633);
                r1c.X(textView42, p0c.t6, k0cVar);
                i3.addView(textView42, n6f.t(-2, -2, 49, 36, 16, 36, 28));
                LinearLayout linearLayout2 = new LinearLayout(context);
                linearLayout2.setOrientation(0);
                linearLayout2.setPadding(bm.M(16.0f), 0, bm.M(16.0f), 0);
                i3.addView(linearLayout2, n6f.k(0.0f, 0.0f, 0.0f, 16.0f, -1, -2));
                final l61 l61Var2 = new l61(k0cVar, context, true);
                l61Var2.setRoundRadius(24);
                l61Var2.e();
                l61Var2.setText(wi6.M0(2131742651, null));
                linearLayout2.addView(l61Var2, n6f.m(1.0f, 0, 44, 0, 6, 0));
                final l61 i72 = m0c.i(24, k0cVar, context, true);
                i72.setText(wi6.M0(2131742635, null));
                linearLayout2.addView(i72, n6f.m(1.0f, 0, 44, 6, 0, 0));
                final ct7 ct7Var2 = new ct7(context, i3, k0cVar);
                ct7Var2.x0 = new ib5(i72);
                final boolean z32 = z;
                final vx6 vx6Var2 = new vx6(z32, i72, F, tonconnectsession, kb5Var, textView2, mf0Var, textView);
                final qa5 r22 = new tw7() { // from class: qa5
                    @Override // tw7
                    public final void didReceivedNotification(int i8, int i9, Object[] objArr) {
                        if (!z32 && objArr.length > 1) {
                            Object obj = objArr[1];
                            if (obj instanceof TL_wallet.tonConnectSession) {
                                TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj;
                                if (tonconnectsession2.id == tonconnectsession.id) {
                                    kb5Var.e = tonconnectsession2;
                                }
                            }
                        }
                        vx6Var2.run();
                    }
                };
                xw7.f(i).a(r22, i2);
                vx6Var2.run();
                final boolean[] zArr2 = {false};
                final TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr32 = inputtonconnectoauthsessionArr;
                ct7Var2.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: ra5
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        TL_wallet.inputTonConnectOauthSession inputtonconnectoauthsession;
                        xw7.f(i).n(r22, xw7.h4);
                        boolean[] zArr22 = zArr2;
                        if (zArr22[0]) {
                            return;
                        }
                        zArr22[0] = true;
                        if (!z32 || (inputtonconnectoauthsession = inputtonconnectoauthsessionArr32[0]) == null) {
                            runnable.run();
                        } else {
                            db5Var.a(inputtonconnectoauthsession);
                        }
                    }
                });
                ct7Var2.show();
                k.setOnClickListener(new sa5(ct7Var2, (byte) 0));
                l61Var2.setOnClickListener(new bh3(i72, ct7Var2, (byte) 24));
                final TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr42 = inputtonconnectoauthsessionArr;
                i72.setOnClickListener(new View.OnClickListener() { // from class: ta5
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        c cVar2 = F;
                        pb5 pb5Var = cVar2.g;
                        l61 l61Var22 = l61.this;
                        if (l61Var22.R) {
                            return;
                        }
                        l61Var22.setLoading(true);
                        l61 l61Var3 = l61Var2;
                        l61Var3.setEnabled(false);
                        ImageView imageView = k;
                        imageView.setEnabled(false);
                        db5 db5Var2 = new db5(l61Var22, l61Var3, imageView, ct7Var2, k0cVar, vx6Var2, (byte) 0);
                        if (!z32) {
                            pb5Var.getClass();
                            bm.g3(new ui4((Object) pb5Var, (Object) kb5Var, (Object) db5Var2, (byte) 18));
                            return;
                        }
                        String A = cVar2.A();
                        byte[] G = cVar2.G();
                        byte[] bArr = G == null ? null : (byte[]) G.clone();
                        xg2 xg2Var = new xg2((Object) inputtonconnectoauthsessionArr42, (Object) db5Var2, (byte) 21);
                        pb5Var.getClass();
                        TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest2 = tL_urlAuthResultRequest;
                        if (!tL_urlAuthResultRequest2.request_wallet || tL_urlAuthResultRequest2.bot == null || TextUtils.isEmpty(tL_urlAuthResultRequest2.domain) || !TLObject.hasFlag(tL_urlAuthResultRequest2.flags, 512) || !TLObject.hasFlag(tL_urlAuthResultRequest2.flags, 1024) || TextUtils.isEmpty(tL_urlAuthResultRequest2.tc_client_id) || A == null || bArr == null) {
                            xg2Var.a(null, "Missing wallet login request data");
                            return;
                        }
                        try {
                            JSONArray put = new JSONArray().put(new JSONObject().put("name", "ton_addr")).put(new JSONObject().put("name", "ton_proof").put("payload", "tc-login:" + tL_urlAuthResultRequest2.bot.id + ":" + tL_urlAuthResultRequest2.tc_client_id + ":" + tL_urlAuthResultRequest2.tc_session_id));
                            TLMethod_wallet_tonConnectCreateSession tLMethod_wallet_tonConnectCreateSession = new TLMethod_wallet_tonConnectCreateSession();
                            tLMethod_wallet_tonConnectCreateSession.dapp_client_id = tL_urlAuthResultRequest2.tc_client_id;
                            tLMethod_wallet_tonConnectCreateSession.manifest_url = o40.l(new StringBuilder("https://"), tL_urlAuthResultRequest2.domain, "/tonconnect-manifest.json");
                            pb5Var.f.sendRequestTyped(tLMethod_wallet_tonConnectCreateSession, new tc((byte) 0), new oa5(pb5Var, (Object) xg2Var, (TLObject) tL_urlAuthResultRequest2, A, bArr, (Object) put, (byte) 2));
                        } catch (JSONException e) {
                            xg2Var.a(null, pb5.h("prepare OAuth request", e));
                        }
                    }
                });
                return ct7Var2;
            }
        }
        z = z2;
        inputtonconnectoauthsessionArr = inputtonconnectoauthsessionArr2;
        frameLayout.addView(mf0Var, n6f.d(76, 76.0f, 49, 0.0f, 32.0f, 0.0f, 0.0f));
        i3.addView(frameLayout, n6f.o(-1, -2));
        TextView textView22 = new TextView(context);
        textView22.setTypeface(bm.o());
        textView22.setTextSize(1, 20.0f);
        textView22.setGravity(17);
        if (z) {
        }
        r1c.X(textView22, i5, k0cVar);
        i3.addView(textView22, n6f.t(-2, -2, 49, 36, 16, 36, 0));
        if (!z) {
        }
        if (!TextUtils.isEmpty(L0)) {
        }
        TextView textView32 = new TextView(context);
        textView32.setTextSize(1, 14.0f);
        textView32.setGravity(17);
        if (!z) {
        }
        M0 = wi6.M0(2131742632, null);
        textView32.setText(M0);
        r1c.X(textView32, i5, k0cVar);
        i3.addView(textView32, n6f.t(-2, -2, 49, 36, 16, 36, 28));
        FrameLayout frameLayout222 = new FrameLayout(context);
        i3.addView(frameLayout222, n6f.k(0.0f, -12.0f, 0.0f, -12.0f, -1, -2));
        f5dVar = new f5d(context, R.drawable.wallet_card_qr, 46);
        f5dVar.m(F);
        isAttachedToWindow = f5dVar.isAttachedToWindow();
        i2 = xw7.h4;
        if (isAttachedToWindow) {
        }
        textView = textView32;
        f5dVar.a0 = i;
        f5dVar.b0 = F;
        if (f5dVar.isAttachedToWindow()) {
        }
        frameLayout222.addView(f5dVar);
        TextView textView422 = new TextView(context);
        textView422.setTextSize(1, 14.0f);
        nu9.q(textView422, 17, null, 2131742633);
        r1c.X(textView422, p0c.t6, k0cVar);
        i3.addView(textView422, n6f.t(-2, -2, 49, 36, 16, 36, 28));
        LinearLayout linearLayout22 = new LinearLayout(context);
        linearLayout22.setOrientation(0);
        linearLayout22.setPadding(bm.M(16.0f), 0, bm.M(16.0f), 0);
        i3.addView(linearLayout22, n6f.k(0.0f, 0.0f, 0.0f, 16.0f, -1, -2));
        final l61 l61Var22 = new l61(k0cVar, context, true);
        l61Var22.setRoundRadius(24);
        l61Var22.e();
        l61Var22.setText(wi6.M0(2131742651, null));
        linearLayout22.addView(l61Var22, n6f.m(1.0f, 0, 44, 0, 6, 0));
        final l61 i722 = m0c.i(24, k0cVar, context, true);
        i722.setText(wi6.M0(2131742635, null));
        linearLayout22.addView(i722, n6f.m(1.0f, 0, 44, 6, 0, 0));
        final ct7 ct7Var22 = new ct7(context, i3, k0cVar);
        ct7Var22.x0 = new ib5(i722);
        final boolean z322 = z;
        final vx6 vx6Var22 = new vx6(z322, i722, F, tonconnectsession, kb5Var, textView22, mf0Var, textView);
        final qa5 r222 = new tw7() { // from class: qa5
            @Override // tw7
            public final void didReceivedNotification(int i8, int i9, Object[] objArr) {
                if (!z322 && objArr.length > 1) {
                    Object obj = objArr[1];
                    if (obj instanceof TL_wallet.tonConnectSession) {
                        TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj;
                        if (tonconnectsession2.id == tonconnectsession.id) {
                            kb5Var.e = tonconnectsession2;
                        }
                    }
                }
                vx6Var22.run();
            }
        };
        xw7.f(i).a(r222, i2);
        vx6Var22.run();
        final boolean[] zArr22 = {false};
        final TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr322 = inputtonconnectoauthsessionArr;
        ct7Var22.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: ra5
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                TL_wallet.inputTonConnectOauthSession inputtonconnectoauthsession;
                xw7.f(i).n(r222, xw7.h4);
                boolean[] zArr222 = zArr22;
                if (zArr222[0]) {
                    return;
                }
                zArr222[0] = true;
                if (!z322 || (inputtonconnectoauthsession = inputtonconnectoauthsessionArr322[0]) == null) {
                    runnable.run();
                } else {
                    db5Var.a(inputtonconnectoauthsession);
                }
            }
        });
        ct7Var22.show();
        k.setOnClickListener(new sa5(ct7Var22, (byte) 0));
        l61Var22.setOnClickListener(new bh3(i722, ct7Var22, (byte) 24));
        final TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr422 = inputtonconnectoauthsessionArr;
        i722.setOnClickListener(new View.OnClickListener() { // from class: ta5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                c cVar2 = F;
                pb5 pb5Var = cVar2.g;
                l61 l61Var222 = l61.this;
                if (l61Var222.R) {
                    return;
                }
                l61Var222.setLoading(true);
                l61 l61Var3 = l61Var22;
                l61Var3.setEnabled(false);
                ImageView imageView = k;
                imageView.setEnabled(false);
                db5 db5Var2 = new db5(l61Var222, l61Var3, imageView, ct7Var22, k0cVar, vx6Var22, (byte) 0);
                if (!z322) {
                    pb5Var.getClass();
                    bm.g3(new ui4((Object) pb5Var, (Object) kb5Var, (Object) db5Var2, (byte) 18));
                    return;
                }
                String A = cVar2.A();
                byte[] G = cVar2.G();
                byte[] bArr = G == null ? null : (byte[]) G.clone();
                xg2 xg2Var = new xg2((Object) inputtonconnectoauthsessionArr422, (Object) db5Var2, (byte) 21);
                pb5Var.getClass();
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest2 = tL_urlAuthResultRequest;
                if (!tL_urlAuthResultRequest2.request_wallet || tL_urlAuthResultRequest2.bot == null || TextUtils.isEmpty(tL_urlAuthResultRequest2.domain) || !TLObject.hasFlag(tL_urlAuthResultRequest2.flags, 512) || !TLObject.hasFlag(tL_urlAuthResultRequest2.flags, 1024) || TextUtils.isEmpty(tL_urlAuthResultRequest2.tc_client_id) || A == null || bArr == null) {
                    xg2Var.a(null, "Missing wallet login request data");
                    return;
                }
                try {
                    JSONArray put = new JSONArray().put(new JSONObject().put("name", "ton_addr")).put(new JSONObject().put("name", "ton_proof").put("payload", "tc-login:" + tL_urlAuthResultRequest2.bot.id + ":" + tL_urlAuthResultRequest2.tc_client_id + ":" + tL_urlAuthResultRequest2.tc_session_id));
                    TLMethod_wallet_tonConnectCreateSession tLMethod_wallet_tonConnectCreateSession = new TLMethod_wallet_tonConnectCreateSession();
                    tLMethod_wallet_tonConnectCreateSession.dapp_client_id = tL_urlAuthResultRequest2.tc_client_id;
                    tLMethod_wallet_tonConnectCreateSession.manifest_url = o40.l(new StringBuilder("https://"), tL_urlAuthResultRequest2.domain, "/tonconnect-manifest.json");
                    pb5Var.f.sendRequestTyped(tLMethod_wallet_tonConnectCreateSession, new tc((byte) 0), new oa5(pb5Var, (Object) xg2Var, (TLObject) tL_urlAuthResultRequest2, A, bArr, (Object) put, (byte) 2));
                } catch (JSONException e) {
                    xg2Var.a(null, pb5.h("prepare OAuth request", e));
                }
            }
        });
        return ct7Var22;
    }

    public static LinearLayout F(Context context, String str, k0c k0cVar) {
        LinearLayout i = nu9.i(context, 1);
        int M = bm.M(16.0f);
        int i2 = p0c.X5;
        ShapeDrawable Z = p0c.Z(M, p0c.u0(i2, k0cVar));
        n1c M2 = r1c.M(i2);
        i.setBackground(Z);
        r1c.j(i, Z, M2, null, k0cVar);
        jm5 jm5Var = new jm5(context, k0cVar);
        jm5Var.setText(str);
        i.addView(jm5Var, n6f.o(-1, -2));
        return i;
    }

    public static void G(String str, JSONObject jSONObject) {
        H(str, jSONObject);
        switch (x(TeXSymbolParser.TYPE_ATTR, jSONObject)) {
            case "binary":
                String x = x("bytes", jSONObject);
                if (!x.matches("[A-Za-z0-9+/]*={0,2}") || !Base64.encodeToString(Base64.decode(x, 2), 2).replace("=", "").equals(x.replace("=", ""))) {
                    vi6.i("Invalid base64 data");
                    break;
                }
                break;
            case "cell":
                x("schema", jSONObject);
                if (!WalletEngine2.isValidCellBoc(x("cell", jSONObject))) {
                    vi6.i("Invalid data cell");
                    break;
                }
                break;
            case "text":
                x("text", jSONObject);
                break;
            default:
                vi6.i("Unknown signing data type");
                break;
        }
    }

    public static void H(String str, JSONObject jSONObject) {
        if (jSONObject.has("network") && !"-239".equals(x("network", jSONObject))) {
            vi6.i("Wrong network");
        } else {
            if (!jSONObject.has("from") || WalletEngine2.sameTonConnectAddress(x("from", jSONObject), str)) {
                return;
            }
            vi6.i("Wrong signer");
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
            vi6.i("Invalid or expired transaction");
            return;
        }
        if (jSONObject.has("items")) {
            vi6.i("Structured transactions are not supported");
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
            nb5 nb5Var = new nb5(jSONArray.getJSONObject(i2));
            long j2 = nb5Var.e;
            long j3 = j + j2;
            if (!((j2 ^ j) < 0) && !((j ^ j3) >= 0)) {
                throw new ArithmeticException();
            }
            arrayList.add(nb5Var);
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
        gp2 gp2Var = new gp2(R.drawable.wallet_gram_small, 2);
        gp2Var.d = false;
        gp2Var.c(bm.M(16.0f));
        spannableStringBuilder.setSpan(gp2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    public static LinearLayout b(Context context, CharSequence charSequence, CharSequence charSequence2, SpannableStringBuilder spannableStringBuilder, String str, k0c k0cVar) {
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setPadding(bm.M(12.0f), bm.M(5.0f), bm.M(12.0f), bm.M(5.0f));
        ImageView imageView = new ImageView(context);
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TL_BR, new int[]{-14899731, -15431455});
        gradientDrawable.setShape(1);
        imageView.setBackground(gradientDrawable);
        imageView.setImageResource(R.drawable.mini_gram_24);
        imageView.setPadding(bm.M(7.0f), bm.M(7.0f), bm.M(7.0f), bm.M(7.0f));
        linearLayout.addView(imageView, n6f.q(46, 46, 0.0f, 16, 0, 0, 12, 0));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(48);
        TextView textView = new TextView(context);
        vu8.w(textView, 1, 16.0f);
        int i = p0c.A6;
        r1c.X(textView, i, k0cVar);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        textView.setText(charSequence);
        LinearLayout.LayoutParams o = n6f.o(-1, -2);
        o.weight = 0.0f;
        linearLayout2.addView(textView, o);
        if (!TextUtils.isEmpty(charSequence2)) {
            TextView textView2 = new TextView(context);
            textView2.setTextSize(1, 14.0f);
            r1c.X(textView2, p0c.t6, k0cVar);
            textView2.setSingleLine(true);
            textView2.setEllipsize(TextUtils.TruncateAt.END);
            textView2.setText(charSequence2);
            linearLayout2.addView(textView2, n6f.k(0.0f, 3.0f, 0.0f, 0.0f, -1, -2));
        }
        if (!TextUtils.isEmpty(str)) {
            TextView textView3 = new TextView(context);
            eb7 eb7Var = new eb7(0, false, false, null);
            eb7Var.x = false;
            eb7Var.w = Integer.valueOf(p0c.u0(p0c.Sl, k0cVar));
            textView3.setBackground(eb7Var);
            textView3.setPadding(bm.M(19.0f), bm.M(9.0f), bm.M(15.0f), bm.M(8.0f));
            textView3.setTextSize(1, 15.0f);
            r1c.X(textView3, i, k0cVar);
            textView3.setMaxLines(2);
            textView3.setText(str);
            linearLayout2.addView(textView3, n6f.k(0.0f, 6.0f, 0.0f, 0.0f, -2, -2));
        }
        linearLayout.addView(linearLayout2, n6f.p(0, -2, 1.0f, 16));
        if (!TextUtils.isEmpty(spannableStringBuilder)) {
            TextView textView4 = new TextView(context);
            textView4.setTypeface(bm.o());
            textView4.setTextSize(1, 14.0f);
            textView4.setGravity(21);
            textView4.setText(spannableStringBuilder);
            if (spannableStringBuilder.toString().startsWith("+")) {
                i = p0c.dk;
            }
            r1c.X(textView4, i, k0cVar);
            linearLayout.addView(textView4, n6f.q(-2, -2, 0.0f, 16, 8, 0, 0, 0));
        }
        return linearLayout;
    }

    public static JSONObject f(j95 j95Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, byte[] bArr2, int i) {
        if (tonconnectsession.client_id == null) {
            vi6.i("Missing registered session key");
            return null;
        }
        JSONObject jSONObject = new JSONObject(WalletEngine2.tonConnectCrypto(j95Var, tonconnectsession, str, bArr, new JSONObject().put("decrypt", Base64.encodeToString(bArr2, 2))).getString("plaintext"));
        Object obj = jSONObject.get("id");
        if (!(obj instanceof String) || !((String) obj).matches("[\\x20-\\x7e]{1,100}")) {
            vi6.i("Request ID must contain 1–100 printable ASCII characters");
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

    public static TextView g(Context context, String str, k0c k0cVar) {
        TextView textView = new TextView(context);
        vu8.w(textView, 1, 14.0f);
        r1c.X(textView, p0c.xi, k0cVar);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) str);
        textView.setText(spannableStringBuilder);
        return textView;
    }

    public static String h(String str, Exception exc) {
        zf4.e("[gram-wallet] TON Connect ".concat(str), exc);
        String message = exc.getMessage();
        return (message == null || message.isEmpty()) ? exc.getClass().getSimpleName() : message;
    }

    public static SpannableStringBuilder j(long j) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        SpannableString spannableString = new SpannableString("GRAM");
        spannableString.setSpan(new gp2(R.drawable.wallet_gram_large, 0), 0, spannableString.length(), 33);
        spannableStringBuilder.append((CharSequence) spannableString).append((CharSequence) " ");
        spannableStringBuilder.append((CharSequence) c.u(-j, true)).append((CharSequence) " ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) wi6.M0(2131749205, null));
        spannableStringBuilder.setSpan(new ForegroundColorSpan(-9577217), length, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    public static String k(long j, long j2) {
        StringBuilder o = vu8.o(j, "tonconnect_reply.", ".");
        o.append(j2);
        return o.toString();
    }

    public static void m(String str, String str2) {
        if (str2 != null) {
            zf4.d("[gram-wallet] TON Connect " + str + ": " + str2);
        }
    }

    public static String n(String str) {
        URI create = URI.create(str);
        if ("https".equalsIgnoreCase(create.getScheme()) && create.getHost() != null) {
            return create.getHost().toLowerCase(Locale.ROOT);
        }
        vi6.i("Manifest URL must use HTTPS and include a host");
        return null;
    }

    public static void q(Context context, int i, long j, int i2, k0c k0cVar, cd6 cd6Var) {
        c F = c.F(i);
        pb5 pb5Var = F.g;
        ua5 ua5Var = new ua5(context, i, F, k0cVar, cd6Var);
        if (pb5Var.h || pb5Var.g != null) {
            ua5Var.a(null, "A TON Connect request is already open");
            return;
        }
        String string = pk7.u1(pb5Var.a).a4.getString(k(j, i2), null);
        if (string == null) {
            pb5Var.h = true;
            pb5Var.b.H0(new kf7((Object) pb5Var, j, (Object) ua5Var, i2, (byte) 6));
            return;
        }
        pb5Var.h = true;
        w85 w85Var = new w85((Object) pb5Var, (Object) ua5Var, (byte) 5);
        try {
            pb5Var.E(j, i2, new JSONObject(string), w85Var);
        } catch (Exception e) {
            w85Var.a(h("restore response", e));
        }
    }

    public static mb5 r(j95 j95Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, String str2, String str3, String str4, TL_wallet.tonConnectChallenge tonconnectchallenge, int i) {
        JSONObject jSONObject = new JSONObject(str2);
        if (!str3.equals(jSONObject.getString("manifestUrl"))) {
            vi6.i("Manifest URL changed");
            return null;
        }
        String n = n(str3);
        TL_wallet.tonConnectManifest tonconnectmanifest = tonconnectsession.manifest;
        if (tonconnectmanifest != null && n.equals(n(tonconnectmanifest.url))) {
            return s(j95Var, tonconnectsession, str, bArr, jSONObject.getJSONArray("items"), n, str4, tonconnectchallenge, i);
        }
        vi6.i("Manifest domain does not match the connection request");
        return null;
    }

    public static mb5 s(j95 j95Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, JSONArray jSONArray, String str2, String str3, TL_wallet.tonConnectChallenge tonconnectchallenge, int i) {
        JSONObject jSONObject;
        String str4;
        int i2;
        String str5;
        String str6;
        j95 j95Var2 = j95Var;
        JSONArray jSONArray2 = jSONArray;
        if (jSONArray2.length() == 0) {
            vi6.i("Empty connect request");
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
                    vi6.i("Missing ton_addr item");
                    return null;
                }
                if (tonconnectchallenge != null) {
                    put.put("challenge", Base64.encodeToString(tonconnectchallenge.challenge, 2));
                }
                JSONObject jSONObject2 = WalletEngine2.tonConnectCrypto(j95Var2, tonconnectsession, str, bArr, put);
                if (tonconnectchallenge == null) {
                    return new mb5(jSONObject2);
                }
                if (tonconnectchallenge.event_id < 0) {
                    vi6.i("Invalid connect event ID");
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
                        JSONObject jSONObject4 = WalletEngine2.tonConnectCrypto(j95Var2, tonconnectsession, str, bArr, new JSONObject().put("proofDomain", str2).put("proofPayload", string2).put("timestamp", i));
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
                    j95Var2 = j95Var;
                    jSONArray2 = jSONArray;
                    str9 = str4;
                    str7 = str5;
                    str8 = str6;
                    jSONObject2 = jSONObject;
                }
                JSONObject jSONObject5 = jSONObject2;
                JSONObject put2 = new JSONObject().put("event", "connect").put("id", tonconnectchallenge.event_id).put("payload", new JSONObject().put("items", jSONArray3).put("device", new JSONObject().put("platform", "android").put("appName", "telegram").put("appVersion", l21.c).put("maxProtocolVersion", 2).put("features", new JSONArray().put(new JSONObject().put("name", "SendTransaction").put("maxMessages", xw7.d4)).put(new JSONObject().put("name", "SignMessage").put("maxMessages", xw7.d4)).put(new JSONObject().put("name", "SignData").put("types", new JSONArray().put("text").put("binary").put("cell"))))));
                if (str3 != null) {
                    put2.put("response", new JSONObject().put("error", new JSONObject().put("code", 400).put("message", "Embedded request is not supported")));
                }
                JSONObject jSONObject6 = WalletEngine2.tonConnectCrypto(j95Var, tonconnectsession, str, bArr, new JSONObject().put("encrypt", put2));
                jSONObject6.put("challengeAnswer", jSONObject5.getString("challengeAnswer"));
                mb5 mb5Var = new mb5(jSONObject6);
                mb5Var.d = walletownershipproof;
                return mb5Var;
            }
            JSONObject jSONObject7 = jSONArray2.getJSONObject(i3);
            int i5 = i3;
            if (!hashSet.add(jSONObject7.getString("name"))) {
                vi6.i("Duplicate connect item");
                return null;
            }
            if ("ton_addr".equals(jSONObject7.getString("name")) && jSONObject7.has("network") && !"-239".equals(jSONObject7.getString("network"))) {
                vi6.i("Requested network does not match the wallet network");
                return null;
            }
            if ("ton_proof".equals(jSONObject7.getString("name"))) {
                if (str2.replaceFirst("\\.$", "").equals("telegram.org")) {
                    vi6.i("The telegram.org proof domain is reserved for wallet import");
                    return null;
                }
                jSONObject7.getString("payload");
            }
            i3 = i5 + 1;
        }
    }

    public static mb5 t(j95 j95Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, long j) {
        if (j < 0 || tonconnectsession.client_id == null) {
            vi6.i("Invalid disconnect session or event ID");
            return null;
        }
        return new mb5(WalletEngine2.tonConnectCrypto(j95Var, tonconnectsession, str, bArr, new JSONObject().put("encrypt", new JSONObject().put("event", "disconnect").put("id", j).put("payload", new JSONObject()))));
    }

    public static TextView v(Context context, CharSequence charSequence, int i, k0c k0cVar) {
        TextView textView = new TextView(context);
        textView.setText(charSequence);
        textView.setTextSize(1, i);
        r1c.X(textView, p0c.A6, k0cVar);
        textView.setGravity(17);
        return textView;
    }

    public static boolean w(kb5 kb5Var) {
        if (kb5Var != null) {
            try {
                JSONArray jSONArray = new JSONObject(kb5Var.a).getJSONArray("items");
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
        vi6.i(str.concat(" must be a string"));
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
        StringBuilder p = vu8.p("[gram-wallet] TON Connect ", str, ": ");
        p.append(tL_error == null ? "" : nu9.l(new StringBuilder("code="), tL_error.code, " "));
        p.append(str2);
        zf4.d(p.toString());
        return str2;
    }

    public final boolean A(lb5 lb5Var) {
        if (lb5Var.q) {
            return false;
        }
        String str = lb5Var.h;
        c cVar = this.b;
        return Objects.equals(str, cVar.A()) && Arrays.equals(lb5Var.g, cVar.G());
    }

    public final void B(lb5 lb5Var, j95 j95Var, cqc cqcVar) {
        WalletEngine2 walletEngine2 = this.b.b;
        if (walletEngine2 != null) {
            boolean A = A(lb5Var);
            int i = lb5Var.b;
            TL_wallet.tonConnectSession tonconnectsession = lb5Var.a;
            if (A && !i(lb5Var)) {
                String string = pk7.u1(this.a).a4.getString(k(tonconnectsession.id, i).concat(".transfer"), null);
                if (string == null) {
                    walletEngine2.prepareTonConnectTransfer(j95Var, lb5Var.f, "ton-connect:" + tonconnectsession.id + ":" + i, new sv0((Object) this, (Object) lb5Var, (Object) j95Var, (Object) cqcVar, (byte) 9));
                    return;
                }
                try {
                    JSONObject jSONObject = new JSONObject(string);
                    TLMethod_wallet_sendTransfer tLMethod_wallet_sendTransfer = new TLMethod_wallet_sendTransfer();
                    tLMethod_wallet_sendTransfer.user_id = new TLRPC.TL_inputUserEmpty();
                    tLMethod_wallet_sendTransfer.data_normal = Base64.decode(jSONObject.getString("boc"), 2);
                    tLMethod_wallet_sendTransfer.random_id = jSONObject.getLong("randomId");
                    this.f.sendRequestTyped(tLMethod_wallet_sendTransfer, new tc((byte) 0), new tn1(this, cqcVar, lb5Var, j95Var, tLMethod_wallet_sendTransfer, (byte) 5));
                    return;
                } catch (Exception e) {
                    cqcVar.a(h("restore transfer", e));
                    return;
                }
            }
        }
        y(lb5Var, j95Var, null, 0, "Wallet unavailable or request expired", cqcVar);
    }

    public final void E(long j, int i, JSONObject jSONObject, cqc cqcVar) {
        TLMethod_wallet_tonConnectSubmitResponse tLMethod_wallet_tonConnectSubmitResponse = new TLMethod_wallet_tonConnectSubmitResponse();
        tLMethod_wallet_tonConnectSubmitResponse.session_id = j;
        tLMethod_wallet_tonConnectSubmitResponse.msg_id = i;
        tLMethod_wallet_tonConnectSubmitResponse.trace_id = jSONObject.optString("traceId", null);
        tLMethod_wallet_tonConnectSubmitResponse.body = Base64.decode(jSONObject.optString("body"), 2);
        this.f.sendRequestTyped(tLMethod_wallet_tonConnectSubmitResponse, new tc((byte) 0), new hh(this, cqcVar, jSONObject, j, i));
    }

    public final boolean c(kb5 kb5Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr) {
        TL_wallet.tonConnectManifest tonconnectmanifest;
        TL_wallet.tonConnectSession tonconnectsession2 = kb5Var.e;
        if (tonconnectsession2.closed || tonconnectsession2.closing || tonconnectsession2.manifest_error != null || (tonconnectmanifest = tonconnectsession2.manifest) == null || !Objects.equals(tonconnectmanifest.url, tonconnectsession.manifest.url) || !Objects.equals(kb5Var.e.manifest.name, tonconnectsession.manifest.name)) {
            return false;
        }
        TLRPC.WebDocument webDocument = kb5Var.e.manifest.icon;
        TLRPC.WebDocument webDocument2 = tonconnectsession.manifest.icon;
        if ((webDocument != webDocument2 && (webDocument == null || webDocument2 == null || !Objects.equals(webDocument.url, webDocument2.url))) || !Arrays.equals(kb5Var.e.nonce, tonconnectsession.nonce)) {
            return false;
        }
        c cVar = this.b;
        return str.equals(cVar.A()) && Arrays.equals(bArr, cVar.G());
    }

    public final void d(int i, long j, cqc cqcVar) {
        long j2 = i;
        pk7.u1(this.a).a4.edit().remove(k(j, j2)).remove(k(j, j2).concat(".transfer")).apply();
        lb5 lb5Var = this.g;
        if (lb5Var != null && lb5Var.a.id == j && lb5Var.b == i) {
            lb5Var.n = true;
        }
        cqcVar.a(null);
    }

    public final void e(lb5 lb5Var, boolean z, cqc cqcVar) {
        boolean z2 = lb5Var.m;
        TL_wallet.tonConnectSession tonconnectsession = lb5Var.a;
        if (z2) {
            return;
        }
        if (lb5Var.n || i(lb5Var) || !A(lb5Var) || !(z || lb5Var.l >= 0 || "disconnect".equals(lb5Var.e) || lb5Var.p)) {
            cqcVar.a("Request expired, was processed, or the wallet changed");
            return;
        }
        lb5Var.m = true;
        rd rdVar = new rd(this, lb5Var, cqcVar, (byte) 24);
        String string = pk7.u1(this.a).a4.getString(k(tonconnectsession.id, lb5Var.b), null);
        if (string == null) {
            this.b.H(true, false, false, new u85(this, rdVar, lb5Var, z, (byte) 1));
            return;
        }
        try {
            try {
                E(tonconnectsession.id, lb5Var.b, new JSONObject(string), rdVar);
            } catch (Exception e) {
                e = e;
                rdVar = rdVar;
                rdVar.a(h("restore response", e));
            }
        } catch (Exception e2) {
            e = e2;
        }
    }

    public final boolean i(lb5 lb5Var) {
        long currentTime = this.f.getCurrentTime();
        if (lb5Var.c <= currentTime) {
            return true;
        }
        ob5 ob5Var = lb5Var.f;
        if (ob5Var == null) {
            return false;
        }
        long j = ob5Var.a;
        return j != 0 && j <= currentTime;
    }

    public final /* synthetic */ void l(TL_wallet.tonConnectSession tonconnectsession, String str, b82 b82Var) {
        if (this.c.remove(Long.valueOf(tonconnectsession.id))) {
            if (str == null) {
                Collection.-EL.removeIf(this.d, new pa5(tonconnectsession, (byte) 1));
                this.b.Z();
            }
            b82Var.a(str);
        }
    }

    public final void o(int i, long j) {
        lb5 lb5Var = this.g;
        if (lb5Var == null || lb5Var.a.id != j || lb5Var.b != i || lb5Var.m) {
            return;
        }
        lb5Var.n = true;
        Runnable runnable = lb5Var.r;
        if (runnable != null) {
            runnable.run();
        }
    }

    public final void p(TL_wallet.tonConnectSession tonconnectsession) {
        TL_wallet.tonConnectManifest tonconnectmanifest;
        TL_wallet.tonConnectManifest tonconnectmanifest2;
        TLRPC.WebDocument webDocument;
        TLRPC.WebDocument webDocument2;
        pa5 pa5Var = new pa5(tonconnectsession, (byte) 0);
        ArrayList arrayList = this.d;
        Collection.-EL.removeIf(arrayList, pa5Var);
        if (!tonconnectsession.closed) {
            arrayList.add(tonconnectsession);
        }
        lb5 lb5Var = this.g;
        if (lb5Var != null) {
            TL_wallet.tonConnectSession tonconnectsession2 = lb5Var.a;
            if (tonconnectsession2.id == tonconnectsession.id && (tonconnectsession.closed || tonconnectsession.closing || !Objects.equals(tonconnectsession.client_id, tonconnectsession2.client_id) || !Arrays.equals(tonconnectsession.nonce, tonconnectsession2.nonce) || (tonconnectmanifest = tonconnectsession.manifest) == null || (tonconnectmanifest2 = tonconnectsession2.manifest) == null || !Objects.equals(tonconnectmanifest.url, tonconnectmanifest2.url) || !Objects.equals(tonconnectsession.manifest.name, tonconnectsession2.manifest.name) || ((webDocument = tonconnectsession.manifest.icon) != (webDocument2 = tonconnectsession2.manifest.icon) && (webDocument == null || webDocument2 == null || !Objects.equals(webDocument.url, webDocument2.url))))) {
                lb5Var.q = true;
                o(lb5Var.b, tonconnectsession.id);
            }
        }
        xw7.f(this.a).k(xw7.h4, this.b, tonconnectsession);
    }

    public final void u(lb5 lb5Var) {
        lb5Var.r = null;
        if (lb5Var.m || this.g != lb5Var) {
            return;
        }
        this.g = null;
    }

    public final void y(lb5 lb5Var, j95 j95Var, Object obj, int i, String str, cqc cqcVar) {
        Utilities.e.b(new pu((Object) this, (Object) lb5Var, i, obj, (Object) str, (Object) j95Var, (Object) cqcVar, (byte) 6));
    }
}
