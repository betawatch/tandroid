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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class fb5 {
    public final int a;
    public final c b;
    public final HashSet c = new HashSet();
    public final ArrayList d = new ArrayList();
    public int e;
    public final ConnectionsManager f;
    public bb5 g;
    public boolean h;

    public fb5(c cVar) {
        this.e = -1;
        int i = cVar.a;
        this.a = i;
        this.b = cVar;
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
        this.f = connectionsManager;
        if (this.e >= 0) {
            return;
        }
        this.e = connectionsManager.sendRequestTyped(new TL_wallet.tonConnectGetSessions(), new tc((byte) 0), new hy4((Object) this, (byte) 8));
    }

    public static String C(String str) {
        if (TextUtils.isEmpty(str)) {
            return ii6.M0(2131742443, null);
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
    /* JADX WARN: Type inference failed for: r2v28, types: [ha5, ov7] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static yr7 D(Context context, final int i, final ab5 ab5Var, final TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest, final ayb aybVar, final ta5 ta5Var, final Runnable runnable) {
        TLRPC.WebDocument webDocument;
        boolean z;
        TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr;
        String K0;
        String M0;
        w1d w1dVar;
        boolean isAttachedToWindow;
        int i2;
        TextView textView;
        c cVar;
        final c D = c.D(i);
        boolean z2 = tL_urlAuthResultRequest != null;
        final TL_wallet.tonConnectSession tonconnectsession = z2 ? null : ab5Var.e;
        TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr2 = {null};
        LinearLayout i3 = qs9.i(context, 1);
        FrameLayout frameLayout = new FrameLayout(context);
        final ImageView k = jo4.k(context, R.drawable.ic_ab_close);
        k.setScaleType(ImageView.ScaleType.CENTER);
        int i4 = eyb.c6;
        xv9 c0 = eyb.c0(eyb.u0(i4, aybVar), 1, -1);
        czb M = gzb.M(i4);
        k.setBackground(c0);
        gzb.j(k, c0, null, M, aybVar);
        int i5 = eyb.A6;
        gzb.s(k, i5, aybVar, PorterDuff.Mode.SRC_IN);
        t9f.a(k);
        frameLayout.addView(k, j3f.d(48, 48.0f, 51, 4.0f, 0.0f, 0.0f, 0.0f));
        mf0 mf0Var = new mf0(context);
        mf0Var.setRoundRadius(bm.M(38.0f));
        if (z2) {
            ad0 ad0Var = new ad0((ayb) null);
            ad0Var.q(tL_urlAuthResultRequest.bot);
            mf0Var.g(tL_urlAuthResultRequest.bot, ad0Var);
        } else {
            TL_wallet.tonConnectManifest tonconnectmanifest = tonconnectsession.manifest;
            if (tonconnectmanifest != null && (webDocument = tonconnectmanifest.icon) != null) {
                z = z2;
                inputtonconnectoauthsessionArr = inputtonconnectoauthsessionArr2;
                mf0Var.q(tt5.p(n8d.c(webDocument)), "76_76", null, tonconnectsession.manifest);
                frameLayout.addView(mf0Var, j3f.d(76, 76.0f, 49, 0.0f, 32.0f, 0.0f, 0.0f));
                i3.addView(frameLayout, j3f.o(-1, -2));
                TextView textView2 = new TextView(context);
                textView2.setTypeface(bm.o());
                textView2.setTextSize(1, 20.0f);
                textView2.setGravity(17);
                if (z) {
                    TL_wallet.tonConnectManifest tonconnectmanifest2 = tonconnectsession.manifest;
                    if (tonconnectmanifest2 != null) {
                        textView2.setText(ii6.V(null, null, 2131742713, tonconnectmanifest2.name));
                    } else {
                        textView2.setText(ii6.M0(2131742712, null));
                    }
                } else {
                    textView2.setText(ii6.V(null, null, 2131742713, tlc.r(tL_urlAuthResultRequest.bot)));
                }
                gzb.X(textView2, i5, aybVar);
                i3.addView(textView2, j3f.t(-2, -2, 49, 36, 16, 36, 0));
                K0 = !z ? tL_urlAuthResultRequest.domain : bm.K0(ab5Var.b, false);
                if (!TextUtils.isEmpty(K0)) {
                    i3.addView(g(context, K0, aybVar), j3f.t(-2, -2, 49, 36, 6, 36, 0));
                }
                TextView textView3 = new TextView(context);
                textView3.setTextSize(1, 14.0f);
                textView3.setGravity(17);
                if (!z) {
                    D.g.getClass();
                    if (!w(ab5Var)) {
                        M0 = ii6.M0(2131742716, null);
                        textView3.setText(M0);
                        gzb.X(textView3, i5, aybVar);
                        i3.addView(textView3, j3f.t(-2, -2, 49, 36, 16, 36, 28));
                        FrameLayout frameLayout2 = new FrameLayout(context);
                        i3.addView(frameLayout2, j3f.k(0.0f, -12.0f, 0.0f, -12.0f, -1, -2));
                        w1dVar = new w1d(context, R.drawable.wallet_card_qr, 46);
                        w1dVar.l(D);
                        isAttachedToWindow = w1dVar.isAttachedToWindow();
                        i2 = sv7.e4;
                        if (isAttachedToWindow || (cVar = w1dVar.a0) == null) {
                            textView = textView3;
                        } else {
                            textView = textView3;
                            int i6 = w1dVar.W;
                            if (i6 != i || cVar != D) {
                                sv7.f(i6).n(w1dVar, i2);
                            }
                        }
                        w1dVar.W = i;
                        w1dVar.a0 = D;
                        if (w1dVar.isAttachedToWindow() && w1dVar.a0 != null) {
                            sv7.f(i).b(w1dVar, i2);
                        }
                        frameLayout2.addView(w1dVar);
                        TextView textView4 = new TextView(context);
                        textView4.setTextSize(1, 14.0f);
                        qs9.p(textView4, 17, null, 2131742715);
                        gzb.X(textView4, eyb.t6, aybVar);
                        i3.addView(textView4, j3f.t(-2, -2, 49, 36, 16, 36, 28));
                        LinearLayout linearLayout = new LinearLayout(context);
                        linearLayout.setOrientation(0);
                        linearLayout.setPadding(bm.M(16.0f), 0, bm.M(16.0f), 0);
                        i3.addView(linearLayout, j3f.k(0.0f, 0.0f, 0.0f, 16.0f, -1, -2));
                        final o61 o61Var = new o61(aybVar, context, true);
                        o61Var.setRoundRadius(24);
                        o61Var.e();
                        o61Var.setText(ii6.M0(2131742732, null));
                        linearLayout.addView(o61Var, j3f.m(1.0f, 0, 44, 0, 6, 0));
                        final o61 i7 = l4c.i(24, aybVar, context, true);
                        i7.setText(ii6.M0(2131742717, null));
                        linearLayout.addView(i7, j3f.m(1.0f, 0, 44, 6, 0, 0));
                        final yr7 yr7Var = new yr7(context, i3, aybVar);
                        yr7Var.x0 = new ya5(i7);
                        final boolean z3 = z;
                        final uw6 uw6Var = new uw6(z3, i7, D, tonconnectsession, ab5Var, textView2, mf0Var, textView);
                        final ?? r2 = new ov7() { // from class: ha5
                            @Override // ov7
                            public final void didReceivedNotification(int i8, int i9, Object[] objArr) {
                                if (!z3 && objArr.length > 1) {
                                    Object obj = objArr[1];
                                    if (obj instanceof TL_wallet.tonConnectSession) {
                                        TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj;
                                        if (tonconnectsession2.id == tonconnectsession.id) {
                                            ab5Var.e = tonconnectsession2;
                                        }
                                    }
                                }
                                uw6Var.run();
                            }
                        };
                        sv7.f(i).a(r2, i2);
                        uw6Var.run();
                        final boolean[] zArr = {false};
                        final TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr3 = inputtonconnectoauthsessionArr;
                        yr7Var.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: ia5
                            @Override // android.content.DialogInterface.OnDismissListener
                            public final void onDismiss(DialogInterface dialogInterface) {
                                TL_wallet.inputTonConnectOauthSession inputtonconnectoauthsession;
                                sv7.f(i).n(r2, sv7.e4);
                                boolean[] zArr2 = zArr;
                                if (zArr2[0]) {
                                    return;
                                }
                                zArr2[0] = true;
                                if (!z3 || (inputtonconnectoauthsession = inputtonconnectoauthsessionArr3[0]) == null) {
                                    runnable.run();
                                } else {
                                    ta5Var.a(inputtonconnectoauthsession);
                                }
                            }
                        });
                        yr7Var.show();
                        k.setOnClickListener(new ja5(yr7Var, (byte) 0));
                        o61Var.setOnClickListener(new eh3(i7, yr7Var, (byte) 24));
                        final TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr4 = inputtonconnectoauthsessionArr;
                        i7.setOnClickListener(new View.OnClickListener() { // from class: ka5
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                c cVar2 = D;
                                fb5 fb5Var = cVar2.g;
                                o61 o61Var2 = o61.this;
                                if (o61Var2.R) {
                                    return;
                                }
                                o61Var2.setLoading(true);
                                o61 o61Var3 = o61Var;
                                byte b = 0;
                                o61Var3.setEnabled(false);
                                ImageView imageView = k;
                                imageView.setEnabled(false);
                                ta5 ta5Var2 = new ta5(o61Var2, o61Var3, imageView, yr7Var, aybVar, uw6Var, (byte) 0);
                                if (!z3) {
                                    fb5Var.getClass();
                                    bm.f3(new pj4((Object) fb5Var, (Object) ab5Var, (Object) ta5Var2, (byte) 16));
                                    return;
                                }
                                String y = cVar2.y();
                                byte[] E = cVar2.E();
                                byte[] bArr = E == null ? null : (byte[]) E.clone();
                                xg2 xg2Var = new xg2((Object) inputtonconnectoauthsessionArr4, (Object) ta5Var2, (byte) 21);
                                fb5Var.getClass();
                                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest2 = tL_urlAuthResultRequest;
                                if (!tL_urlAuthResultRequest2.request_wallet || tL_urlAuthResultRequest2.bot == null || TextUtils.isEmpty(tL_urlAuthResultRequest2.domain) || !TLObject.hasFlag(tL_urlAuthResultRequest2.flags, 512) || !TLObject.hasFlag(tL_urlAuthResultRequest2.flags, 1024) || TextUtils.isEmpty(tL_urlAuthResultRequest2.tc_client_id) || y == null || bArr == null) {
                                    xg2Var.a(null, "Missing wallet login request data");
                                    return;
                                }
                                try {
                                    JSONArray put = new JSONArray().put(new JSONObject().put("name", "ton_addr")).put(new JSONObject().put("name", "ton_proof").put("payload", "tc-login:" + tL_urlAuthResultRequest2.bot.id + ":" + tL_urlAuthResultRequest2.tc_client_id + ":" + tL_urlAuthResultRequest2.tc_session_id));
                                    TL_wallet.tonConnectCreateSession tonconnectcreatesession = new TL_wallet.tonConnectCreateSession();
                                    tonconnectcreatesession.dapp_client_id = tL_urlAuthResultRequest2.tc_client_id;
                                    tonconnectcreatesession.manifest_url = o40.l(new StringBuilder("https://"), tL_urlAuthResultRequest2.domain, "/tonconnect-manifest.json");
                                    fb5Var.f.sendRequestTyped(tonconnectcreatesession, new tc(b), new fa5(fb5Var, (Object) xg2Var, (TLObject) tL_urlAuthResultRequest2, y, bArr, (Object) put, (byte) 2));
                                } catch (JSONException e) {
                                    xg2Var.a(null, fb5.h("prepare OAuth request", e));
                                }
                            }
                        });
                        return yr7Var;
                    }
                }
                M0 = ii6.M0(2131742714, null);
                textView3.setText(M0);
                gzb.X(textView3, i5, aybVar);
                i3.addView(textView3, j3f.t(-2, -2, 49, 36, 16, 36, 28));
                FrameLayout frameLayout22 = new FrameLayout(context);
                i3.addView(frameLayout22, j3f.k(0.0f, -12.0f, 0.0f, -12.0f, -1, -2));
                w1dVar = new w1d(context, R.drawable.wallet_card_qr, 46);
                w1dVar.l(D);
                isAttachedToWindow = w1dVar.isAttachedToWindow();
                i2 = sv7.e4;
                if (isAttachedToWindow) {
                }
                textView = textView3;
                w1dVar.W = i;
                w1dVar.a0 = D;
                if (w1dVar.isAttachedToWindow()) {
                    sv7.f(i).b(w1dVar, i2);
                }
                frameLayout22.addView(w1dVar);
                TextView textView42 = new TextView(context);
                textView42.setTextSize(1, 14.0f);
                qs9.p(textView42, 17, null, 2131742715);
                gzb.X(textView42, eyb.t6, aybVar);
                i3.addView(textView42, j3f.t(-2, -2, 49, 36, 16, 36, 28));
                LinearLayout linearLayout2 = new LinearLayout(context);
                linearLayout2.setOrientation(0);
                linearLayout2.setPadding(bm.M(16.0f), 0, bm.M(16.0f), 0);
                i3.addView(linearLayout2, j3f.k(0.0f, 0.0f, 0.0f, 16.0f, -1, -2));
                final o61 o61Var2 = new o61(aybVar, context, true);
                o61Var2.setRoundRadius(24);
                o61Var2.e();
                o61Var2.setText(ii6.M0(2131742732, null));
                linearLayout2.addView(o61Var2, j3f.m(1.0f, 0, 44, 0, 6, 0));
                final o61 i72 = l4c.i(24, aybVar, context, true);
                i72.setText(ii6.M0(2131742717, null));
                linearLayout2.addView(i72, j3f.m(1.0f, 0, 44, 6, 0, 0));
                final yr7 yr7Var2 = new yr7(context, i3, aybVar);
                yr7Var2.x0 = new ya5(i72);
                final boolean z32 = z;
                final uw6 uw6Var2 = new uw6(z32, i72, D, tonconnectsession, ab5Var, textView2, mf0Var, textView);
                final ha5 r22 = new ov7() { // from class: ha5
                    @Override // ov7
                    public final void didReceivedNotification(int i8, int i9, Object[] objArr) {
                        if (!z32 && objArr.length > 1) {
                            Object obj = objArr[1];
                            if (obj instanceof TL_wallet.tonConnectSession) {
                                TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj;
                                if (tonconnectsession2.id == tonconnectsession.id) {
                                    ab5Var.e = tonconnectsession2;
                                }
                            }
                        }
                        uw6Var2.run();
                    }
                };
                sv7.f(i).a(r22, i2);
                uw6Var2.run();
                final boolean[] zArr2 = {false};
                final TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr32 = inputtonconnectoauthsessionArr;
                yr7Var2.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: ia5
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        TL_wallet.inputTonConnectOauthSession inputtonconnectoauthsession;
                        sv7.f(i).n(r22, sv7.e4);
                        boolean[] zArr22 = zArr2;
                        if (zArr22[0]) {
                            return;
                        }
                        zArr22[0] = true;
                        if (!z32 || (inputtonconnectoauthsession = inputtonconnectoauthsessionArr32[0]) == null) {
                            runnable.run();
                        } else {
                            ta5Var.a(inputtonconnectoauthsession);
                        }
                    }
                });
                yr7Var2.show();
                k.setOnClickListener(new ja5(yr7Var2, (byte) 0));
                o61Var2.setOnClickListener(new eh3(i72, yr7Var2, (byte) 24));
                final TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr42 = inputtonconnectoauthsessionArr;
                i72.setOnClickListener(new View.OnClickListener() { // from class: ka5
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        c cVar2 = D;
                        fb5 fb5Var = cVar2.g;
                        o61 o61Var22 = o61.this;
                        if (o61Var22.R) {
                            return;
                        }
                        o61Var22.setLoading(true);
                        o61 o61Var3 = o61Var2;
                        byte b = 0;
                        o61Var3.setEnabled(false);
                        ImageView imageView = k;
                        imageView.setEnabled(false);
                        ta5 ta5Var2 = new ta5(o61Var22, o61Var3, imageView, yr7Var2, aybVar, uw6Var2, (byte) 0);
                        if (!z32) {
                            fb5Var.getClass();
                            bm.f3(new pj4((Object) fb5Var, (Object) ab5Var, (Object) ta5Var2, (byte) 16));
                            return;
                        }
                        String y = cVar2.y();
                        byte[] E = cVar2.E();
                        byte[] bArr = E == null ? null : (byte[]) E.clone();
                        xg2 xg2Var = new xg2((Object) inputtonconnectoauthsessionArr42, (Object) ta5Var2, (byte) 21);
                        fb5Var.getClass();
                        TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest2 = tL_urlAuthResultRequest;
                        if (!tL_urlAuthResultRequest2.request_wallet || tL_urlAuthResultRequest2.bot == null || TextUtils.isEmpty(tL_urlAuthResultRequest2.domain) || !TLObject.hasFlag(tL_urlAuthResultRequest2.flags, 512) || !TLObject.hasFlag(tL_urlAuthResultRequest2.flags, 1024) || TextUtils.isEmpty(tL_urlAuthResultRequest2.tc_client_id) || y == null || bArr == null) {
                            xg2Var.a(null, "Missing wallet login request data");
                            return;
                        }
                        try {
                            JSONArray put = new JSONArray().put(new JSONObject().put("name", "ton_addr")).put(new JSONObject().put("name", "ton_proof").put("payload", "tc-login:" + tL_urlAuthResultRequest2.bot.id + ":" + tL_urlAuthResultRequest2.tc_client_id + ":" + tL_urlAuthResultRequest2.tc_session_id));
                            TL_wallet.tonConnectCreateSession tonconnectcreatesession = new TL_wallet.tonConnectCreateSession();
                            tonconnectcreatesession.dapp_client_id = tL_urlAuthResultRequest2.tc_client_id;
                            tonconnectcreatesession.manifest_url = o40.l(new StringBuilder("https://"), tL_urlAuthResultRequest2.domain, "/tonconnect-manifest.json");
                            fb5Var.f.sendRequestTyped(tonconnectcreatesession, new tc(b), new fa5(fb5Var, (Object) xg2Var, (TLObject) tL_urlAuthResultRequest2, y, bArr, (Object) put, (byte) 2));
                        } catch (JSONException e) {
                            xg2Var.a(null, fb5.h("prepare OAuth request", e));
                        }
                    }
                });
                return yr7Var2;
            }
        }
        z = z2;
        inputtonconnectoauthsessionArr = inputtonconnectoauthsessionArr2;
        frameLayout.addView(mf0Var, j3f.d(76, 76.0f, 49, 0.0f, 32.0f, 0.0f, 0.0f));
        i3.addView(frameLayout, j3f.o(-1, -2));
        TextView textView22 = new TextView(context);
        textView22.setTypeface(bm.o());
        textView22.setTextSize(1, 20.0f);
        textView22.setGravity(17);
        if (z) {
        }
        gzb.X(textView22, i5, aybVar);
        i3.addView(textView22, j3f.t(-2, -2, 49, 36, 16, 36, 0));
        if (!z) {
        }
        if (!TextUtils.isEmpty(K0)) {
        }
        TextView textView32 = new TextView(context);
        textView32.setTextSize(1, 14.0f);
        textView32.setGravity(17);
        if (!z) {
        }
        M0 = ii6.M0(2131742714, null);
        textView32.setText(M0);
        gzb.X(textView32, i5, aybVar);
        i3.addView(textView32, j3f.t(-2, -2, 49, 36, 16, 36, 28));
        FrameLayout frameLayout222 = new FrameLayout(context);
        i3.addView(frameLayout222, j3f.k(0.0f, -12.0f, 0.0f, -12.0f, -1, -2));
        w1dVar = new w1d(context, R.drawable.wallet_card_qr, 46);
        w1dVar.l(D);
        isAttachedToWindow = w1dVar.isAttachedToWindow();
        i2 = sv7.e4;
        if (isAttachedToWindow) {
        }
        textView = textView32;
        w1dVar.W = i;
        w1dVar.a0 = D;
        if (w1dVar.isAttachedToWindow()) {
        }
        frameLayout222.addView(w1dVar);
        TextView textView422 = new TextView(context);
        textView422.setTextSize(1, 14.0f);
        qs9.p(textView422, 17, null, 2131742715);
        gzb.X(textView422, eyb.t6, aybVar);
        i3.addView(textView422, j3f.t(-2, -2, 49, 36, 16, 36, 28));
        LinearLayout linearLayout22 = new LinearLayout(context);
        linearLayout22.setOrientation(0);
        linearLayout22.setPadding(bm.M(16.0f), 0, bm.M(16.0f), 0);
        i3.addView(linearLayout22, j3f.k(0.0f, 0.0f, 0.0f, 16.0f, -1, -2));
        final o61 o61Var22 = new o61(aybVar, context, true);
        o61Var22.setRoundRadius(24);
        o61Var22.e();
        o61Var22.setText(ii6.M0(2131742732, null));
        linearLayout22.addView(o61Var22, j3f.m(1.0f, 0, 44, 0, 6, 0));
        final o61 i722 = l4c.i(24, aybVar, context, true);
        i722.setText(ii6.M0(2131742717, null));
        linearLayout22.addView(i722, j3f.m(1.0f, 0, 44, 6, 0, 0));
        final yr7 yr7Var22 = new yr7(context, i3, aybVar);
        yr7Var22.x0 = new ya5(i722);
        final boolean z322 = z;
        final uw6 uw6Var22 = new uw6(z322, i722, D, tonconnectsession, ab5Var, textView22, mf0Var, textView);
        final ha5 r222 = new ov7() { // from class: ha5
            @Override // ov7
            public final void didReceivedNotification(int i8, int i9, Object[] objArr) {
                if (!z322 && objArr.length > 1) {
                    Object obj = objArr[1];
                    if (obj instanceof TL_wallet.tonConnectSession) {
                        TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj;
                        if (tonconnectsession2.id == tonconnectsession.id) {
                            ab5Var.e = tonconnectsession2;
                        }
                    }
                }
                uw6Var22.run();
            }
        };
        sv7.f(i).a(r222, i2);
        uw6Var22.run();
        final boolean[] zArr22 = {false};
        final TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr322 = inputtonconnectoauthsessionArr;
        yr7Var22.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: ia5
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                TL_wallet.inputTonConnectOauthSession inputtonconnectoauthsession;
                sv7.f(i).n(r222, sv7.e4);
                boolean[] zArr222 = zArr22;
                if (zArr222[0]) {
                    return;
                }
                zArr222[0] = true;
                if (!z322 || (inputtonconnectoauthsession = inputtonconnectoauthsessionArr322[0]) == null) {
                    runnable.run();
                } else {
                    ta5Var.a(inputtonconnectoauthsession);
                }
            }
        });
        yr7Var22.show();
        k.setOnClickListener(new ja5(yr7Var22, (byte) 0));
        o61Var22.setOnClickListener(new eh3(i722, yr7Var22, (byte) 24));
        final TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr422 = inputtonconnectoauthsessionArr;
        i722.setOnClickListener(new View.OnClickListener() { // from class: ka5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                c cVar2 = D;
                fb5 fb5Var = cVar2.g;
                o61 o61Var222 = o61.this;
                if (o61Var222.R) {
                    return;
                }
                o61Var222.setLoading(true);
                o61 o61Var3 = o61Var22;
                byte b = 0;
                o61Var3.setEnabled(false);
                ImageView imageView = k;
                imageView.setEnabled(false);
                ta5 ta5Var2 = new ta5(o61Var222, o61Var3, imageView, yr7Var22, aybVar, uw6Var22, (byte) 0);
                if (!z322) {
                    fb5Var.getClass();
                    bm.f3(new pj4((Object) fb5Var, (Object) ab5Var, (Object) ta5Var2, (byte) 16));
                    return;
                }
                String y = cVar2.y();
                byte[] E = cVar2.E();
                byte[] bArr = E == null ? null : (byte[]) E.clone();
                xg2 xg2Var = new xg2((Object) inputtonconnectoauthsessionArr422, (Object) ta5Var2, (byte) 21);
                fb5Var.getClass();
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest2 = tL_urlAuthResultRequest;
                if (!tL_urlAuthResultRequest2.request_wallet || tL_urlAuthResultRequest2.bot == null || TextUtils.isEmpty(tL_urlAuthResultRequest2.domain) || !TLObject.hasFlag(tL_urlAuthResultRequest2.flags, 512) || !TLObject.hasFlag(tL_urlAuthResultRequest2.flags, 1024) || TextUtils.isEmpty(tL_urlAuthResultRequest2.tc_client_id) || y == null || bArr == null) {
                    xg2Var.a(null, "Missing wallet login request data");
                    return;
                }
                try {
                    JSONArray put = new JSONArray().put(new JSONObject().put("name", "ton_addr")).put(new JSONObject().put("name", "ton_proof").put("payload", "tc-login:" + tL_urlAuthResultRequest2.bot.id + ":" + tL_urlAuthResultRequest2.tc_client_id + ":" + tL_urlAuthResultRequest2.tc_session_id));
                    TL_wallet.tonConnectCreateSession tonconnectcreatesession = new TL_wallet.tonConnectCreateSession();
                    tonconnectcreatesession.dapp_client_id = tL_urlAuthResultRequest2.tc_client_id;
                    tonconnectcreatesession.manifest_url = o40.l(new StringBuilder("https://"), tL_urlAuthResultRequest2.domain, "/tonconnect-manifest.json");
                    fb5Var.f.sendRequestTyped(tonconnectcreatesession, new tc(b), new fa5(fb5Var, (Object) xg2Var, (TLObject) tL_urlAuthResultRequest2, y, bArr, (Object) put, (byte) 2));
                } catch (JSONException e) {
                    xg2Var.a(null, fb5.h("prepare OAuth request", e));
                }
            }
        });
        return yr7Var22;
    }

    public static LinearLayout F(Context context, String str, ayb aybVar) {
        LinearLayout i = qs9.i(context, 1);
        int M = bm.M(16.0f);
        int i2 = eyb.X5;
        ShapeDrawable Y = eyb.Y(M, eyb.u0(i2, aybVar));
        czb M2 = gzb.M(i2);
        i.setBackground(Y);
        gzb.j(i, Y, M2, null, aybVar);
        wl5 wl5Var = new wl5(context, aybVar);
        wl5Var.setText(str);
        i.addView(wl5Var, j3f.o(-1, -2));
        return i;
    }

    public static void G(String str, JSONObject jSONObject) {
        H(str, jSONObject);
        switch (x(TeXSymbolParser.TYPE_ATTR, jSONObject)) {
            case "binary":
                String x = x("bytes", jSONObject);
                if (!x.matches("[A-Za-z0-9+/]*={0,2}") || !Base64.encodeToString(Base64.decode(x, 2), 2).replace("=", "").equals(x.replace("=", ""))) {
                    hi6.j("Invalid base64 data");
                    break;
                }
                break;
            case "cell":
                x("schema", jSONObject);
                if (!WalletEngine2.isValidCellBoc(x("cell", jSONObject))) {
                    hi6.j("Invalid data cell");
                    break;
                }
                break;
            case "text":
                x("text", jSONObject);
                break;
            default:
                hi6.j("Unknown signing data type");
                break;
        }
    }

    public static void H(String str, JSONObject jSONObject) {
        if (jSONObject.has("network") && !"-239".equals(x("network", jSONObject))) {
            hi6.j("Wrong network");
        } else {
            if (!jSONObject.has("from") || WalletEngine2.sameTonConnectAddress(x("from", jSONObject), str)) {
                return;
            }
            hi6.j("Wrong signer");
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
            hi6.j("Invalid or expired transaction");
            return;
        }
        if (jSONObject.has("items")) {
            hi6.j("Structured transactions are not supported");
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
            db5 db5Var = new db5(jSONArray.getJSONObject(i2));
            long j2 = db5Var.e;
            long j3 = j + j2;
            if (!((j2 ^ j) < 0) && !((j ^ j3) >= 0)) {
                throw new ArithmeticException();
            }
            arrayList.add(db5Var);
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
        ip2 ip2Var = new ip2(R.drawable.wallet_gram_small, 2);
        ip2Var.d = false;
        ip2Var.c(bm.M(16.0f));
        spannableStringBuilder.setSpan(ip2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    public static LinearLayout b(Context context, CharSequence charSequence, CharSequence charSequence2, SpannableStringBuilder spannableStringBuilder, String str, ayb aybVar) {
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
        linearLayout.addView(imageView, j3f.q(46, 46, 0.0f, 16, 0, 0, 12, 0));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(48);
        TextView textView = new TextView(context);
        dt8.w(textView, 1, 16.0f);
        int i = eyb.A6;
        gzb.X(textView, i, aybVar);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        textView.setText(charSequence);
        LinearLayout.LayoutParams o = j3f.o(-1, -2);
        o.weight = 0.0f;
        linearLayout2.addView(textView, o);
        if (!TextUtils.isEmpty(charSequence2)) {
            TextView textView2 = new TextView(context);
            textView2.setTextSize(1, 14.0f);
            gzb.X(textView2, eyb.t6, aybVar);
            textView2.setSingleLine(true);
            textView2.setEllipsize(TextUtils.TruncateAt.END);
            textView2.setText(charSequence2);
            linearLayout2.addView(textView2, j3f.k(0.0f, 3.0f, 0.0f, 0.0f, -1, -2));
        }
        if (!TextUtils.isEmpty(str)) {
            TextView textView3 = new TextView(context);
            aa7 aa7Var = new aa7(0, false, false, null);
            aa7Var.x = false;
            aa7Var.w = Integer.valueOf(eyb.u0(eyb.Sl, aybVar));
            textView3.setBackground(aa7Var);
            textView3.setPadding(bm.M(19.0f), bm.M(9.0f), bm.M(15.0f), bm.M(8.0f));
            textView3.setTextSize(1, 15.0f);
            gzb.X(textView3, i, aybVar);
            textView3.setMaxLines(2);
            textView3.setText(str);
            linearLayout2.addView(textView3, j3f.k(0.0f, 6.0f, 0.0f, 0.0f, -2, -2));
        }
        linearLayout.addView(linearLayout2, j3f.p(0, -2, 1.0f, 16));
        if (!TextUtils.isEmpty(spannableStringBuilder)) {
            TextView textView4 = new TextView(context);
            textView4.setTypeface(bm.o());
            textView4.setTextSize(1, 14.0f);
            textView4.setGravity(21);
            textView4.setText(spannableStringBuilder);
            if (spannableStringBuilder.toString().startsWith("+")) {
                i = eyb.dk;
            }
            gzb.X(textView4, i, aybVar);
            linearLayout.addView(textView4, j3f.q(-2, -2, 0.0f, 16, 8, 0, 0, 0));
        }
        return linearLayout;
    }

    public static JSONObject f(z85 z85Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, byte[] bArr2, int i) {
        if (tonconnectsession.client_id == null) {
            hi6.j("Missing registered session key");
            return null;
        }
        JSONObject jSONObject = new JSONObject(WalletEngine2.tonConnectCrypto(z85Var, tonconnectsession, str, bArr, new JSONObject().put("decrypt", Base64.encodeToString(bArr2, 2))).getString("plaintext"));
        Object obj = jSONObject.get("id");
        if (!(obj instanceof String) || !((String) obj).matches("[\\x20-\\x7e]{1,100}")) {
            hi6.j("Request ID must contain 1–100 printable ASCII characters");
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

    public static TextView g(Context context, String str, ayb aybVar) {
        TextView textView = new TextView(context);
        dt8.w(textView, 1, 14.0f);
        gzb.X(textView, eyb.xi, aybVar);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) str);
        textView.setText(spannableStringBuilder);
        return textView;
    }

    public static String h(String str, Exception exc) {
        cg4.e("[gram-wallet] TON Connect ".concat(str), exc);
        String message = exc.getMessage();
        return (message == null || message.isEmpty()) ? exc.getClass().getSimpleName() : message;
    }

    public static SpannableStringBuilder j(long j) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        SpannableString spannableString = new SpannableString("GRAM");
        spannableString.setSpan(new ip2(R.drawable.wallet_gram_large, 0), 0, spannableString.length(), 33);
        spannableStringBuilder.append((CharSequence) spannableString).append((CharSequence) " ");
        spannableStringBuilder.append((CharSequence) c.s(-j, true)).append((CharSequence) " ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) ii6.M0(2131749254, null));
        spannableStringBuilder.setSpan(new ForegroundColorSpan(-9577217), length, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    public static String k(long j, long j2) {
        StringBuilder o = dt8.o(j, "tonconnect_reply.", ".");
        o.append(j2);
        return o.toString();
    }

    public static void m(String str, String str2) {
        if (str2 != null) {
            cg4.d("[gram-wallet] TON Connect " + str + ": " + str2);
        }
    }

    public static String n(String str) {
        URI create = URI.create(str);
        if ("https".equalsIgnoreCase(create.getScheme()) && create.getHost() != null) {
            return create.getHost().toLowerCase(Locale.ROOT);
        }
        hi6.j("Manifest URL must use HTTPS and include a host");
        return null;
    }

    public static void q(Context context, int i, long j, int i2, ayb aybVar, oc6 oc6Var) {
        c D = c.D(i);
        fb5 fb5Var = D.g;
        la5 la5Var = new la5(context, i, D, aybVar, oc6Var);
        if (fb5Var.h || fb5Var.g != null) {
            la5Var.a(null, "A TON Connect request is already open");
            return;
        }
        String string = mj7.s1(fb5Var.a).a4.getString(k(j, i2), null);
        if (string == null) {
            fb5Var.h = true;
            fb5Var.b.E0(new he7((Object) fb5Var, j, (Object) la5Var, i2, (byte) 6));
            return;
        }
        fb5Var.h = true;
        m85 m85Var = new m85(fb5Var, la5Var, (byte) 4);
        try {
            fb5Var.E(j, i2, new JSONObject(string), m85Var);
        } catch (Exception e) {
            m85Var.a(h("restore response", e));
        }
    }

    public static cb5 r(z85 z85Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, String str2, String str3, String str4, TL_wallet.tonConnectChallenge tonconnectchallenge, int i) {
        JSONObject jSONObject = new JSONObject(str2);
        if (!str3.equals(jSONObject.getString("manifestUrl"))) {
            hi6.j("Manifest URL changed");
            return null;
        }
        String n = n(str3);
        TL_wallet.tonConnectManifest tonconnectmanifest = tonconnectsession.manifest;
        if (tonconnectmanifest != null && n.equals(n(tonconnectmanifest.url))) {
            return s(z85Var, tonconnectsession, str, bArr, jSONObject.getJSONArray("items"), n, str4, tonconnectchallenge, i);
        }
        hi6.j("Manifest domain does not match the connection request");
        return null;
    }

    public static cb5 s(z85 z85Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, JSONArray jSONArray, String str2, String str3, TL_wallet.tonConnectChallenge tonconnectchallenge, int i) {
        JSONObject jSONObject;
        String str4;
        int i2;
        String str5;
        String str6;
        z85 z85Var2 = z85Var;
        JSONArray jSONArray2 = jSONArray;
        if (jSONArray2.length() == 0) {
            hi6.j("Empty connect request");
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
                    hi6.j("Missing ton_addr item");
                    return null;
                }
                if (tonconnectchallenge != null) {
                    put.put("challenge", Base64.encodeToString(tonconnectchallenge.challenge, 2));
                }
                JSONObject jSONObject2 = WalletEngine2.tonConnectCrypto(z85Var2, tonconnectsession, str, bArr, put);
                if (tonconnectchallenge == null) {
                    return new cb5(jSONObject2);
                }
                if (tonconnectchallenge.event_id < 0) {
                    hi6.j("Invalid connect event ID");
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
                        JSONObject jSONObject4 = WalletEngine2.tonConnectCrypto(z85Var2, tonconnectsession, str, bArr, new JSONObject().put("proofDomain", str2).put("proofPayload", string2).put("timestamp", i));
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
                    z85Var2 = z85Var;
                    jSONArray2 = jSONArray;
                    str9 = str4;
                    str7 = str5;
                    str8 = str6;
                    jSONObject2 = jSONObject;
                }
                JSONObject jSONObject5 = jSONObject2;
                JSONObject put2 = new JSONObject().put("event", "connect").put("id", tonconnectchallenge.event_id).put("payload", new JSONObject().put("items", jSONArray3).put("device", new JSONObject().put("platform", "android").put("appName", "telegram").put("appVersion", o21.c).put("maxProtocolVersion", 2).put("features", new JSONArray().put(new JSONObject().put("name", "SendTransaction").put("maxMessages", sv7.d4)).put(new JSONObject().put("name", "SignMessage").put("maxMessages", sv7.d4)).put(new JSONObject().put("name", "SignData").put("types", new JSONArray().put("text").put("binary").put("cell"))))));
                if (str3 != null) {
                    put2.put("response", new JSONObject().put("error", new JSONObject().put("code", 400).put("message", "Embedded request is not supported")));
                }
                JSONObject jSONObject6 = WalletEngine2.tonConnectCrypto(z85Var, tonconnectsession, str, bArr, new JSONObject().put("encrypt", put2));
                jSONObject6.put("challengeAnswer", jSONObject5.getString("challengeAnswer"));
                cb5 cb5Var = new cb5(jSONObject6);
                cb5Var.d = walletownershipproof;
                return cb5Var;
            }
            JSONObject jSONObject7 = jSONArray2.getJSONObject(i3);
            int i5 = i3;
            if (!hashSet.add(jSONObject7.getString("name"))) {
                hi6.j("Duplicate connect item");
                return null;
            }
            if ("ton_addr".equals(jSONObject7.getString("name")) && jSONObject7.has("network") && !"-239".equals(jSONObject7.getString("network"))) {
                hi6.j("Requested network does not match the wallet network");
                return null;
            }
            if ("ton_proof".equals(jSONObject7.getString("name"))) {
                if (str2.replaceFirst("\\.$", "").equals("telegram.org")) {
                    hi6.j("The telegram.org proof domain is reserved for wallet import");
                    return null;
                }
                jSONObject7.getString("payload");
            }
            i3 = i5 + 1;
        }
    }

    public static cb5 t(z85 z85Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, long j) {
        if (j < 0 || tonconnectsession.client_id == null) {
            hi6.j("Invalid disconnect session or event ID");
            return null;
        }
        return new cb5(WalletEngine2.tonConnectCrypto(z85Var, tonconnectsession, str, bArr, new JSONObject().put("encrypt", new JSONObject().put("event", "disconnect").put("id", j).put("payload", new JSONObject()))));
    }

    public static TextView v(Context context, CharSequence charSequence, int i, ayb aybVar) {
        TextView textView = new TextView(context);
        textView.setText(charSequence);
        textView.setTextSize(1, i);
        gzb.X(textView, eyb.A6, aybVar);
        textView.setGravity(17);
        return textView;
    }

    public static boolean w(ab5 ab5Var) {
        if (ab5Var != null) {
            try {
                JSONArray jSONArray = new JSONObject(ab5Var.a).getJSONArray("items");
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
        hi6.j(str.concat(" must be a string"));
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
        StringBuilder p = dt8.p("[gram-wallet] TON Connect ", str, ": ");
        p.append(tL_error == null ? "" : qs9.k(new StringBuilder("code="), tL_error.code, " "));
        p.append(str2);
        cg4.d(p.toString());
        return str2;
    }

    public final boolean A(bb5 bb5Var) {
        if (bb5Var.q) {
            return false;
        }
        String str = bb5Var.h;
        c cVar = this.b;
        return Objects.equals(str, cVar.y()) && Arrays.equals(bb5Var.g, cVar.E());
    }

    public final void B(bb5 bb5Var, z85 z85Var, zmc zmcVar) {
        WalletEngine2 walletEngine2 = this.b.b;
        if (walletEngine2 != null) {
            boolean A = A(bb5Var);
            int i = bb5Var.b;
            TL_wallet.tonConnectSession tonconnectsession = bb5Var.a;
            if (A && !i(bb5Var)) {
                String string = mj7.s1(this.a).a4.getString(k(tonconnectsession.id, i).concat(".transfer"), null);
                if (string == null) {
                    walletEngine2.prepareTonConnectTransfer(z85Var, bb5Var.f, "ton-connect:" + tonconnectsession.id + ":" + i, new wv0((Object) this, (Object) bb5Var, (Object) z85Var, (Object) zmcVar, (byte) 9));
                    return;
                }
                try {
                    JSONObject jSONObject = new JSONObject(string);
                    TL_wallet.sendTransfer sendtransfer = new TL_wallet.sendTransfer();
                    sendtransfer.user_id = new TLRPC.TL_inputUserEmpty();
                    sendtransfer.data_normal = Base64.decode(jSONObject.getString("boc"), 2);
                    sendtransfer.random_id = jSONObject.getLong("randomId");
                    this.f.sendRequestTyped(sendtransfer, new tc((byte) 0), new xn1(this, zmcVar, bb5Var, z85Var, sendtransfer, (byte) 6));
                    return;
                } catch (Exception e) {
                    zmcVar.a(h("restore transfer", e));
                    return;
                }
            }
        }
        y(bb5Var, z85Var, null, 0, "Wallet unavailable or request expired", zmcVar);
    }

    public final void E(long j, int i, JSONObject jSONObject, zmc zmcVar) {
        TL_wallet.tonConnectSubmitResponse tonconnectsubmitresponse = new TL_wallet.tonConnectSubmitResponse();
        tonconnectsubmitresponse.session_id = j;
        tonconnectsubmitresponse.msg_id = i;
        tonconnectsubmitresponse.trace_id = jSONObject.optString("traceId", null);
        tonconnectsubmitresponse.body = Base64.decode(jSONObject.optString("body"), 2);
        this.f.sendRequestTyped(tonconnectsubmitresponse, new tc((byte) 0), new hh(this, zmcVar, jSONObject, j, i));
    }

    public final boolean c(ab5 ab5Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr) {
        TL_wallet.tonConnectManifest tonconnectmanifest;
        TL_wallet.tonConnectSession tonconnectsession2 = ab5Var.e;
        if (tonconnectsession2.closed || tonconnectsession2.closing || tonconnectsession2.manifest_error != null || (tonconnectmanifest = tonconnectsession2.manifest) == null || !Objects.equals(tonconnectmanifest.url, tonconnectsession.manifest.url) || !Objects.equals(ab5Var.e.manifest.name, tonconnectsession.manifest.name)) {
            return false;
        }
        TLRPC.WebDocument webDocument = ab5Var.e.manifest.icon;
        TLRPC.WebDocument webDocument2 = tonconnectsession.manifest.icon;
        if ((webDocument != webDocument2 && (webDocument == null || webDocument2 == null || !Objects.equals(webDocument.url, webDocument2.url))) || !Arrays.equals(ab5Var.e.nonce, tonconnectsession.nonce)) {
            return false;
        }
        c cVar = this.b;
        return str.equals(cVar.y()) && Arrays.equals(bArr, cVar.E());
    }

    public final void d(int i, long j, zmc zmcVar) {
        long j2 = i;
        mj7.s1(this.a).a4.edit().remove(k(j, j2)).remove(k(j, j2).concat(".transfer")).apply();
        bb5 bb5Var = this.g;
        if (bb5Var != null && bb5Var.a.id == j && bb5Var.b == i) {
            bb5Var.n = true;
        }
        zmcVar.a(null);
    }

    public final void e(bb5 bb5Var, boolean z, zmc zmcVar) {
        boolean z2 = bb5Var.m;
        TL_wallet.tonConnectSession tonconnectsession = bb5Var.a;
        if (z2) {
            return;
        }
        if (bb5Var.n || i(bb5Var) || !A(bb5Var) || !(z || bb5Var.l >= 0 || "disconnect".equals(bb5Var.e) || bb5Var.p)) {
            zmcVar.a("Request expired, was processed, or the wallet changed");
            return;
        }
        bb5Var.m = true;
        rd rdVar = new rd(this, bb5Var, zmcVar, (byte) 24);
        String string = mj7.s1(this.a).a4.getString(k(tonconnectsession.id, bb5Var.b), null);
        if (string == null) {
            this.b.F(true, false, false, new k85(this, rdVar, bb5Var, z, (byte) 1));
            return;
        }
        try {
            try {
                E(tonconnectsession.id, bb5Var.b, new JSONObject(string), rdVar);
            } catch (Exception e) {
                e = e;
                rdVar = rdVar;
                rdVar.a(h("restore response", e));
            }
        } catch (Exception e2) {
            e = e2;
        }
    }

    public final boolean i(bb5 bb5Var) {
        long currentTime = this.f.getCurrentTime();
        if (bb5Var.c <= currentTime) {
            return true;
        }
        eb5 eb5Var = bb5Var.f;
        if (eb5Var == null) {
            return false;
        }
        long j = eb5Var.a;
        return j != 0 && j <= currentTime;
    }

    public final /* synthetic */ void l(TL_wallet.tonConnectSession tonconnectsession, String str, g82 g82Var) {
        if (this.c.remove(Long.valueOf(tonconnectsession.id))) {
            if (str == null) {
                Collection.-EL.removeIf(this.d, new ga5(tonconnectsession, (byte) 1));
                this.b.W();
            }
            g82Var.a(str);
        }
    }

    public final void o(int i, long j) {
        bb5 bb5Var = this.g;
        if (bb5Var == null || bb5Var.a.id != j || bb5Var.b != i || bb5Var.m) {
            return;
        }
        bb5Var.n = true;
        Runnable runnable = bb5Var.r;
        if (runnable != null) {
            runnable.run();
        }
    }

    public final void p(TL_wallet.tonConnectSession tonconnectsession) {
        TL_wallet.tonConnectManifest tonconnectmanifest;
        TL_wallet.tonConnectManifest tonconnectmanifest2;
        TLRPC.WebDocument webDocument;
        TLRPC.WebDocument webDocument2;
        ga5 ga5Var = new ga5(tonconnectsession, (byte) 0);
        ArrayList arrayList = this.d;
        Collection.-EL.removeIf(arrayList, ga5Var);
        if (!tonconnectsession.closed) {
            arrayList.add(tonconnectsession);
        }
        bb5 bb5Var = this.g;
        if (bb5Var != null) {
            TL_wallet.tonConnectSession tonconnectsession2 = bb5Var.a;
            if (tonconnectsession2.id == tonconnectsession.id && (tonconnectsession.closed || tonconnectsession.closing || !Objects.equals(tonconnectsession.client_id, tonconnectsession2.client_id) || !Arrays.equals(tonconnectsession.nonce, tonconnectsession2.nonce) || (tonconnectmanifest = tonconnectsession.manifest) == null || (tonconnectmanifest2 = tonconnectsession2.manifest) == null || !Objects.equals(tonconnectmanifest.url, tonconnectmanifest2.url) || !Objects.equals(tonconnectsession.manifest.name, tonconnectsession2.manifest.name) || ((webDocument = tonconnectsession.manifest.icon) != (webDocument2 = tonconnectsession2.manifest.icon) && (webDocument == null || webDocument2 == null || !Objects.equals(webDocument.url, webDocument2.url))))) {
                bb5Var.q = true;
                o(bb5Var.b, tonconnectsession.id);
            }
        }
        sv7.f(this.a).k(sv7.e4, this.b, tonconnectsession);
    }

    public final void u(bb5 bb5Var) {
        bb5Var.r = null;
        if (bb5Var.m || this.g != bb5Var) {
            return;
        }
        this.g = null;
    }

    public final void y(bb5 bb5Var, z85 z85Var, Object obj, int i, String str, zmc zmcVar) {
        Utilities.e.b(new pu((Object) this, (Object) bb5Var, i, obj, (Object) str, (Object) z85Var, (Object) zmcVar, (byte) 6));
    }
}
