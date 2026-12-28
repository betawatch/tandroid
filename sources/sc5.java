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
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class sc5 {
    public final int a;
    public final c b;
    public final HashSet c = new HashSet();
    public final ArrayList d = new ArrayList();
    public int e;
    public final ConnectionsManager f;
    public pc5 g;
    public boolean h;

    public sc5(c cVar) {
        this.e = -1;
        int i = cVar.a;
        this.a = i;
        this.b = cVar;
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
        this.f = connectionsManager;
        if (this.e >= 0) {
            return;
        }
        this.e = connectionsManager.sendRequestTyped(new wxd((byte) 15), new lc((byte) 0), new iz4((Object) this, (byte) 8));
    }

    public static String C(String str) {
        if (TextUtils.isEmpty(str)) {
            return ki6.M0(2131742332, null);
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
    /* JADX WARN: Type inference failed for: r2v28, types: [ub5, uv7] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static fs7 D(Context context, final int i, final oc5 oc5Var, final pzc pzcVar, final wie wieVar, final gc5 gc5Var, final Runnable runnable) {
        f2d f2dVar;
        boolean z;
        a9c[] a9cVarArr;
        String L0;
        String M0;
        oof oofVar;
        boolean isAttachedToWindow;
        int i2;
        TextView textView;
        c cVar;
        final c F = c.F(i);
        boolean z2 = pzcVar != null;
        final ssc sscVar = z2 ? null : oc5Var.e;
        a9c[] a9cVarArr2 = {null};
        LinearLayout j = g59.j(context, 1);
        FrameLayout frameLayout = new FrameLayout(context);
        final ImageView l = rh4.l(context, R.drawable.ic_ab_close);
        l.setScaleType(ImageView.ScaleType.CENTER);
        int i3 = aje.c6;
        wu9 d0 = aje.d0(aje.u0(i3, wieVar), 1, -1);
        yje M = cke.M(i3);
        l.setBackground(d0);
        cke.j(l, d0, null, M, wieVar);
        int i4 = aje.A6;
        cke.s(l, i4, wieVar, PorterDuff.Mode.SRC_IN);
        cxh.a(l);
        frameLayout.addView(l, nqh.d(48, 48.0f, 51, 4.0f, 0.0f, 0.0f, 0.0f));
        cg0 cg0Var = new cg0(context);
        cg0Var.setRoundRadius(nm.M(38.0f));
        if (z2) {
            sd0 sd0Var = new sd0((wie) null);
            sd0Var.p(pzcVar.bot);
            cg0Var.g(pzcVar.bot, sd0Var);
        } else {
            psc pscVar = sscVar.manifest;
            if (pscVar != null && (f2dVar = pscVar.icon) != null) {
                z = z2;
                a9cVarArr = a9cVarArr2;
                cg0Var.q(yt5.p(zuf.c(f2dVar)), "76_76", null, sscVar.manifest);
                frameLayout.addView(cg0Var, nqh.d(76, 76.0f, 49, 0.0f, 32.0f, 0.0f, 0.0f));
                j.addView(frameLayout, nqh.o(-1, -2));
                TextView textView2 = new TextView(context);
                textView2.setTypeface(nm.o());
                textView2.setTextSize(1, 20.0f);
                textView2.setGravity(17);
                if (z) {
                    psc pscVar2 = sscVar.manifest;
                    if (pscVar2 != null) {
                        textView2.setText(ki6.V(null, null, 2131742603, pscVar2.name));
                    } else {
                        textView2.setText(ki6.M0(2131742602, null));
                    }
                } else {
                    textView2.setText(ki6.V(null, null, 2131742603, n6f.r(pzcVar.bot)));
                }
                cke.X(textView2, i4, wieVar);
                j.addView(textView2, nqh.t(-2, -2, 49, 36, 16, 36, 0));
                L0 = !z ? pzcVar.domain : nm.L0(oc5Var.b, false);
                if (!TextUtils.isEmpty(L0)) {
                    j.addView(g(context, L0, wieVar), nqh.t(-2, -2, 49, 36, 6, 36, 0));
                }
                TextView textView3 = new TextView(context);
                textView3.setTextSize(1, 14.0f);
                textView3.setGravity(17);
                if (!z) {
                    F.g.getClass();
                    if (!w(oc5Var)) {
                        M0 = ki6.M0(2131742606, null);
                        textView3.setText(M0);
                        cke.X(textView3, i4, wieVar);
                        j.addView(textView3, nqh.t(-2, -2, 49, 36, 16, 36, 28));
                        FrameLayout frameLayout2 = new FrameLayout(context);
                        j.addView(frameLayout2, nqh.k(0.0f, -12.0f, 0.0f, -12.0f, -1, -2));
                        oofVar = new oof(context, R.drawable.wallet_card_qr, 46);
                        oofVar.m(F);
                        isAttachedToWindow = oofVar.isAttachedToWindow();
                        i2 = yv7.i4;
                        if (isAttachedToWindow || (cVar = oofVar.e0) == null) {
                            textView = textView3;
                        } else {
                            textView = textView3;
                            int i5 = oofVar.d0;
                            if (i5 != i || cVar != F) {
                                yv7.f(i5).n(oofVar, i2);
                            }
                        }
                        oofVar.d0 = i;
                        oofVar.e0 = F;
                        if (oofVar.isAttachedToWindow() && oofVar.e0 != null) {
                            yv7.f(i).b(oofVar, i2);
                        }
                        frameLayout2.addView(oofVar);
                        TextView textView4 = new TextView(context);
                        textView4.setTextSize(1, 14.0f);
                        g59.p(textView4, 17, null, 2131742605);
                        cke.X(textView4, aje.t6, wieVar);
                        j.addView(textView4, nqh.t(-2, -2, 49, 36, 16, 36, 28));
                        LinearLayout linearLayout = new LinearLayout(context);
                        linearLayout.setOrientation(0);
                        linearLayout.setPadding(nm.M(16.0f), 0, nm.M(16.0f), 0);
                        j.addView(linearLayout, nqh.k(0.0f, 0.0f, 0.0f, 16.0f, -1, -2));
                        final v61 v61Var = new v61(wieVar, context, true);
                        v61Var.setRoundRadius(24);
                        v61Var.e();
                        v61Var.setText(ki6.M0(2131742623, null));
                        linearLayout.addView(v61Var, nqh.m(1.0f, 0, 44, 0, 6, 0));
                        final v61 h = emb.h(24, wieVar, context, true);
                        h.setText(ki6.M0(2131742607, null));
                        linearLayout.addView(h, nqh.m(1.0f, 0, 44, 6, 0, 0));
                        final fs7 fs7Var = new fs7(context, j, wieVar);
                        fs7Var.A0 = new mc5(h, (byte) 0);
                        final boolean z3 = z;
                        final uw6 uw6Var = new uw6(z3, h, F, sscVar, oc5Var, textView2, cg0Var, textView);
                        final ?? r2 = new uv7() { // from class: ub5
                            @Override // uv7
                            public final void didReceivedNotification(int i6, int i7, Object[] objArr) {
                                if (!z3 && objArr.length > 1) {
                                    Object obj = objArr[1];
                                    if (obj instanceof ssc) {
                                        ssc sscVar2 = (ssc) obj;
                                        if (sscVar2.id == sscVar.id) {
                                            oc5Var.e = sscVar2;
                                        }
                                    }
                                }
                                uw6Var.run();
                            }
                        };
                        yv7.f(i).a(r2, i2);
                        uw6Var.run();
                        final boolean[] zArr = {false};
                        final a9c[] a9cVarArr3 = a9cVarArr;
                        fs7Var.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: vb5
                            @Override // android.content.DialogInterface.OnDismissListener
                            public final void onDismiss(DialogInterface dialogInterface) {
                                a9c a9cVar;
                                yv7.f(i).n(r2, yv7.i4);
                                boolean[] zArr2 = zArr;
                                if (zArr2[0]) {
                                    return;
                                }
                                zArr2[0] = true;
                                if (!z3 || (a9cVar = a9cVarArr3[0]) == null) {
                                    runnable.run();
                                } else {
                                    gc5Var.a(a9cVar);
                                }
                            }
                        });
                        fs7Var.show();
                        l.setOnClickListener(new wb5(fs7Var, (byte) 0));
                        v61Var.setOnClickListener(new uh3(h, fs7Var, (byte) 24));
                        final a9c[] a9cVarArr4 = a9cVarArr;
                        h.setOnClickListener(new View.OnClickListener() { // from class: xb5
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                c cVar2 = F;
                                sc5 sc5Var = cVar2.g;
                                v61 v61Var2 = v61.this;
                                if (v61Var2.U) {
                                    return;
                                }
                                v61Var2.setLoading(true);
                                v61 v61Var3 = v61Var;
                                v61Var3.setEnabled(false);
                                ImageView imageView = l;
                                imageView.setEnabled(false);
                                gc5 gc5Var2 = new gc5(v61Var2, v61Var3, imageView, fs7Var, wieVar, uw6Var, (byte) 0);
                                if (!z3) {
                                    sc5Var.getClass();
                                    nm.h3(new rj4((Object) sc5Var, (Object) oc5Var, (Object) gc5Var2, (byte) 18));
                                    return;
                                }
                                String A = cVar2.A();
                                byte[] G = cVar2.G();
                                byte[] bArr = G == null ? null : (byte[]) G.clone();
                                jg2 jg2Var = new jg2((Object) a9cVarArr4, (Object) gc5Var2, (byte) 23);
                                sc5Var.getClass();
                                pzc pzcVar2 = pzcVar;
                                if (!pzcVar2.request_wallet || pzcVar2.bot == null || TextUtils.isEmpty(pzcVar2.domain) || !TLObject.hasFlag(pzcVar2.flags, 512) || !TLObject.hasFlag(pzcVar2.flags, 1024) || TextUtils.isEmpty(pzcVar2.tc_client_id) || A == null || bArr == null) {
                                    jg2Var.a(null, "Missing wallet login request data");
                                    return;
                                }
                                try {
                                    JSONArray put = new JSONArray().put(new JSONObject().put("name", "ton_addr")).put(new JSONObject().put("name", "ton_proof").put("payload", "tc-login:" + pzcVar2.bot.id + ":" + pzcVar2.tc_client_id + ":" + pzcVar2.tc_session_id));
                                    kce kceVar = new kce();
                                    kceVar.dapp_client_id = pzcVar2.tc_client_id;
                                    kceVar.manifest_url = h50.k(new StringBuilder("https://"), pzcVar2.domain, "/tonconnect-manifest.json");
                                    sc5Var.f.sendRequestTyped(kceVar, new lc((byte) 0), new pb5(sc5Var, jg2Var, pzcVar2, A, bArr, put, (byte) 2));
                                } catch (JSONException e) {
                                    jg2Var.a(null, sc5.h("prepare OAuth request", e));
                                }
                            }
                        });
                        return fs7Var;
                    }
                }
                M0 = ki6.M0(2131742604, null);
                textView3.setText(M0);
                cke.X(textView3, i4, wieVar);
                j.addView(textView3, nqh.t(-2, -2, 49, 36, 16, 36, 28));
                FrameLayout frameLayout22 = new FrameLayout(context);
                j.addView(frameLayout22, nqh.k(0.0f, -12.0f, 0.0f, -12.0f, -1, -2));
                oofVar = new oof(context, R.drawable.wallet_card_qr, 46);
                oofVar.m(F);
                isAttachedToWindow = oofVar.isAttachedToWindow();
                i2 = yv7.i4;
                if (isAttachedToWindow) {
                }
                textView = textView3;
                oofVar.d0 = i;
                oofVar.e0 = F;
                if (oofVar.isAttachedToWindow()) {
                    yv7.f(i).b(oofVar, i2);
                }
                frameLayout22.addView(oofVar);
                TextView textView42 = new TextView(context);
                textView42.setTextSize(1, 14.0f);
                g59.p(textView42, 17, null, 2131742605);
                cke.X(textView42, aje.t6, wieVar);
                j.addView(textView42, nqh.t(-2, -2, 49, 36, 16, 36, 28));
                LinearLayout linearLayout2 = new LinearLayout(context);
                linearLayout2.setOrientation(0);
                linearLayout2.setPadding(nm.M(16.0f), 0, nm.M(16.0f), 0);
                j.addView(linearLayout2, nqh.k(0.0f, 0.0f, 0.0f, 16.0f, -1, -2));
                final v61 v61Var2 = new v61(wieVar, context, true);
                v61Var2.setRoundRadius(24);
                v61Var2.e();
                v61Var2.setText(ki6.M0(2131742623, null));
                linearLayout2.addView(v61Var2, nqh.m(1.0f, 0, 44, 0, 6, 0));
                final v61 h2 = emb.h(24, wieVar, context, true);
                h2.setText(ki6.M0(2131742607, null));
                linearLayout2.addView(h2, nqh.m(1.0f, 0, 44, 6, 0, 0));
                final fs7 fs7Var2 = new fs7(context, j, wieVar);
                fs7Var2.A0 = new mc5(h2, (byte) 0);
                final boolean z32 = z;
                final uw6 uw6Var2 = new uw6(z32, h2, F, sscVar, oc5Var, textView2, cg0Var, textView);
                final ub5 r22 = new uv7() { // from class: ub5
                    @Override // uv7
                    public final void didReceivedNotification(int i6, int i7, Object[] objArr) {
                        if (!z32 && objArr.length > 1) {
                            Object obj = objArr[1];
                            if (obj instanceof ssc) {
                                ssc sscVar2 = (ssc) obj;
                                if (sscVar2.id == sscVar.id) {
                                    oc5Var.e = sscVar2;
                                }
                            }
                        }
                        uw6Var2.run();
                    }
                };
                yv7.f(i).a(r22, i2);
                uw6Var2.run();
                final boolean[] zArr2 = {false};
                final a9c[] a9cVarArr32 = a9cVarArr;
                fs7Var2.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: vb5
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        a9c a9cVar;
                        yv7.f(i).n(r22, yv7.i4);
                        boolean[] zArr22 = zArr2;
                        if (zArr22[0]) {
                            return;
                        }
                        zArr22[0] = true;
                        if (!z32 || (a9cVar = a9cVarArr32[0]) == null) {
                            runnable.run();
                        } else {
                            gc5Var.a(a9cVar);
                        }
                    }
                });
                fs7Var2.show();
                l.setOnClickListener(new wb5(fs7Var2, (byte) 0));
                v61Var2.setOnClickListener(new uh3(h2, fs7Var2, (byte) 24));
                final a9c[] a9cVarArr42 = a9cVarArr;
                h2.setOnClickListener(new View.OnClickListener() { // from class: xb5
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        c cVar2 = F;
                        sc5 sc5Var = cVar2.g;
                        v61 v61Var22 = v61.this;
                        if (v61Var22.U) {
                            return;
                        }
                        v61Var22.setLoading(true);
                        v61 v61Var3 = v61Var2;
                        v61Var3.setEnabled(false);
                        ImageView imageView = l;
                        imageView.setEnabled(false);
                        gc5 gc5Var2 = new gc5(v61Var22, v61Var3, imageView, fs7Var2, wieVar, uw6Var2, (byte) 0);
                        if (!z32) {
                            sc5Var.getClass();
                            nm.h3(new rj4((Object) sc5Var, (Object) oc5Var, (Object) gc5Var2, (byte) 18));
                            return;
                        }
                        String A = cVar2.A();
                        byte[] G = cVar2.G();
                        byte[] bArr = G == null ? null : (byte[]) G.clone();
                        jg2 jg2Var = new jg2((Object) a9cVarArr42, (Object) gc5Var2, (byte) 23);
                        sc5Var.getClass();
                        pzc pzcVar2 = pzcVar;
                        if (!pzcVar2.request_wallet || pzcVar2.bot == null || TextUtils.isEmpty(pzcVar2.domain) || !TLObject.hasFlag(pzcVar2.flags, 512) || !TLObject.hasFlag(pzcVar2.flags, 1024) || TextUtils.isEmpty(pzcVar2.tc_client_id) || A == null || bArr == null) {
                            jg2Var.a(null, "Missing wallet login request data");
                            return;
                        }
                        try {
                            JSONArray put = new JSONArray().put(new JSONObject().put("name", "ton_addr")).put(new JSONObject().put("name", "ton_proof").put("payload", "tc-login:" + pzcVar2.bot.id + ":" + pzcVar2.tc_client_id + ":" + pzcVar2.tc_session_id));
                            kce kceVar = new kce();
                            kceVar.dapp_client_id = pzcVar2.tc_client_id;
                            kceVar.manifest_url = h50.k(new StringBuilder("https://"), pzcVar2.domain, "/tonconnect-manifest.json");
                            sc5Var.f.sendRequestTyped(kceVar, new lc((byte) 0), new pb5(sc5Var, jg2Var, pzcVar2, A, bArr, put, (byte) 2));
                        } catch (JSONException e) {
                            jg2Var.a(null, sc5.h("prepare OAuth request", e));
                        }
                    }
                });
                return fs7Var2;
            }
        }
        z = z2;
        a9cVarArr = a9cVarArr2;
        frameLayout.addView(cg0Var, nqh.d(76, 76.0f, 49, 0.0f, 32.0f, 0.0f, 0.0f));
        j.addView(frameLayout, nqh.o(-1, -2));
        TextView textView22 = new TextView(context);
        textView22.setTypeface(nm.o());
        textView22.setTextSize(1, 20.0f);
        textView22.setGravity(17);
        if (z) {
        }
        cke.X(textView22, i4, wieVar);
        j.addView(textView22, nqh.t(-2, -2, 49, 36, 16, 36, 0));
        if (!z) {
        }
        if (!TextUtils.isEmpty(L0)) {
        }
        TextView textView32 = new TextView(context);
        textView32.setTextSize(1, 14.0f);
        textView32.setGravity(17);
        if (!z) {
        }
        M0 = ki6.M0(2131742604, null);
        textView32.setText(M0);
        cke.X(textView32, i4, wieVar);
        j.addView(textView32, nqh.t(-2, -2, 49, 36, 16, 36, 28));
        FrameLayout frameLayout222 = new FrameLayout(context);
        j.addView(frameLayout222, nqh.k(0.0f, -12.0f, 0.0f, -12.0f, -1, -2));
        oofVar = new oof(context, R.drawable.wallet_card_qr, 46);
        oofVar.m(F);
        isAttachedToWindow = oofVar.isAttachedToWindow();
        i2 = yv7.i4;
        if (isAttachedToWindow) {
        }
        textView = textView32;
        oofVar.d0 = i;
        oofVar.e0 = F;
        if (oofVar.isAttachedToWindow()) {
        }
        frameLayout222.addView(oofVar);
        TextView textView422 = new TextView(context);
        textView422.setTextSize(1, 14.0f);
        g59.p(textView422, 17, null, 2131742605);
        cke.X(textView422, aje.t6, wieVar);
        j.addView(textView422, nqh.t(-2, -2, 49, 36, 16, 36, 28));
        LinearLayout linearLayout22 = new LinearLayout(context);
        linearLayout22.setOrientation(0);
        linearLayout22.setPadding(nm.M(16.0f), 0, nm.M(16.0f), 0);
        j.addView(linearLayout22, nqh.k(0.0f, 0.0f, 0.0f, 16.0f, -1, -2));
        final v61 v61Var22 = new v61(wieVar, context, true);
        v61Var22.setRoundRadius(24);
        v61Var22.e();
        v61Var22.setText(ki6.M0(2131742623, null));
        linearLayout22.addView(v61Var22, nqh.m(1.0f, 0, 44, 0, 6, 0));
        final v61 h22 = emb.h(24, wieVar, context, true);
        h22.setText(ki6.M0(2131742607, null));
        linearLayout22.addView(h22, nqh.m(1.0f, 0, 44, 6, 0, 0));
        final fs7 fs7Var22 = new fs7(context, j, wieVar);
        fs7Var22.A0 = new mc5(h22, (byte) 0);
        final boolean z322 = z;
        final uw6 uw6Var22 = new uw6(z322, h22, F, sscVar, oc5Var, textView22, cg0Var, textView);
        final ub5 r222 = new uv7() { // from class: ub5
            @Override // uv7
            public final void didReceivedNotification(int i6, int i7, Object[] objArr) {
                if (!z322 && objArr.length > 1) {
                    Object obj = objArr[1];
                    if (obj instanceof ssc) {
                        ssc sscVar2 = (ssc) obj;
                        if (sscVar2.id == sscVar.id) {
                            oc5Var.e = sscVar2;
                        }
                    }
                }
                uw6Var22.run();
            }
        };
        yv7.f(i).a(r222, i2);
        uw6Var22.run();
        final boolean[] zArr22 = {false};
        final a9c[] a9cVarArr322 = a9cVarArr;
        fs7Var22.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: vb5
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                a9c a9cVar;
                yv7.f(i).n(r222, yv7.i4);
                boolean[] zArr222 = zArr22;
                if (zArr222[0]) {
                    return;
                }
                zArr222[0] = true;
                if (!z322 || (a9cVar = a9cVarArr322[0]) == null) {
                    runnable.run();
                } else {
                    gc5Var.a(a9cVar);
                }
            }
        });
        fs7Var22.show();
        l.setOnClickListener(new wb5(fs7Var22, (byte) 0));
        v61Var22.setOnClickListener(new uh3(h22, fs7Var22, (byte) 24));
        final a9c[] a9cVarArr422 = a9cVarArr;
        h22.setOnClickListener(new View.OnClickListener() { // from class: xb5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                c cVar2 = F;
                sc5 sc5Var = cVar2.g;
                v61 v61Var222 = v61.this;
                if (v61Var222.U) {
                    return;
                }
                v61Var222.setLoading(true);
                v61 v61Var3 = v61Var22;
                v61Var3.setEnabled(false);
                ImageView imageView = l;
                imageView.setEnabled(false);
                gc5 gc5Var2 = new gc5(v61Var222, v61Var3, imageView, fs7Var22, wieVar, uw6Var22, (byte) 0);
                if (!z322) {
                    sc5Var.getClass();
                    nm.h3(new rj4((Object) sc5Var, (Object) oc5Var, (Object) gc5Var2, (byte) 18));
                    return;
                }
                String A = cVar2.A();
                byte[] G = cVar2.G();
                byte[] bArr = G == null ? null : (byte[]) G.clone();
                jg2 jg2Var = new jg2((Object) a9cVarArr422, (Object) gc5Var2, (byte) 23);
                sc5Var.getClass();
                pzc pzcVar2 = pzcVar;
                if (!pzcVar2.request_wallet || pzcVar2.bot == null || TextUtils.isEmpty(pzcVar2.domain) || !TLObject.hasFlag(pzcVar2.flags, 512) || !TLObject.hasFlag(pzcVar2.flags, 1024) || TextUtils.isEmpty(pzcVar2.tc_client_id) || A == null || bArr == null) {
                    jg2Var.a(null, "Missing wallet login request data");
                    return;
                }
                try {
                    JSONArray put = new JSONArray().put(new JSONObject().put("name", "ton_addr")).put(new JSONObject().put("name", "ton_proof").put("payload", "tc-login:" + pzcVar2.bot.id + ":" + pzcVar2.tc_client_id + ":" + pzcVar2.tc_session_id));
                    kce kceVar = new kce();
                    kceVar.dapp_client_id = pzcVar2.tc_client_id;
                    kceVar.manifest_url = h50.k(new StringBuilder("https://"), pzcVar2.domain, "/tonconnect-manifest.json");
                    sc5Var.f.sendRequestTyped(kceVar, new lc((byte) 0), new pb5(sc5Var, jg2Var, pzcVar2, A, bArr, put, (byte) 2));
                } catch (JSONException e) {
                    jg2Var.a(null, sc5.h("prepare OAuth request", e));
                }
            }
        });
        return fs7Var22;
    }

    public static LinearLayout F(Context context, String str, wie wieVar) {
        LinearLayout j = g59.j(context, 1);
        int M = nm.M(16.0f);
        int i = aje.X5;
        ShapeDrawable Z = aje.Z(M, aje.u0(i, wieVar));
        yje M2 = cke.M(i);
        j.setBackground(Z);
        cke.j(j, Z, M2, null, wieVar);
        zl5 zl5Var = new zl5(context, wieVar);
        zl5Var.setText(str);
        j.addView(zl5Var, nqh.o(-1, -2));
        return j;
    }

    public static void G(String str, JSONObject jSONObject) {
        H(str, jSONObject);
        switch (x(TeXSymbolParser.TYPE_ATTR, jSONObject)) {
            case "binary":
                String x = x("bytes", jSONObject);
                if (!x.matches("[A-Za-z0-9+/]*={0,2}") || !Base64.encodeToString(Base64.decode(x, 2), 2).replace("=", "").equals(x.replace("=", ""))) {
                    ji6.l("Invalid base64 data");
                    break;
                }
                break;
            case "cell":
                x("schema", jSONObject);
                if (!WalletEngine2.isValidCellBoc(x("cell", jSONObject))) {
                    ji6.l("Invalid data cell");
                    break;
                }
                break;
            case "text":
                x("text", jSONObject);
                break;
            default:
                ji6.l("Unknown signing data type");
                break;
        }
    }

    public static void H(String str, JSONObject jSONObject) {
        if (jSONObject.has("network") && !"-239".equals(x("network", jSONObject))) {
            ji6.l("Wrong network");
        } else {
            if (!jSONObject.has("from") || WalletEngine2.sameTonConnectAddress(x("from", jSONObject), str)) {
                return;
            }
            ji6.l("Wrong signer");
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
            ji6.l("Invalid or expired transaction");
            return;
        }
        if (jSONObject.has("items")) {
            ji6.l("Structured transactions are not supported");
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
            qc5 qc5Var = new qc5(jSONArray.getJSONObject(i2));
            long j2 = qc5Var.e;
            long j3 = j + j2;
            if (!((j2 ^ j) < 0) && !((j ^ j3) >= 0)) {
                throw new ArithmeticException();
            }
            arrayList.add(qc5Var);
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
        so2 so2Var = new so2(R.drawable.wallet_gram_small, 2);
        so2Var.d = false;
        so2Var.c(nm.M(16.0f));
        spannableStringBuilder.setSpan(so2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    public static LinearLayout b(Context context, CharSequence charSequence, CharSequence charSequence2, SpannableStringBuilder spannableStringBuilder, String str, wie wieVar) {
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setPadding(nm.M(12.0f), nm.M(5.0f), nm.M(12.0f), nm.M(5.0f));
        ImageView imageView = new ImageView(context);
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TL_BR, new int[]{-14899731, -15431455});
        gradientDrawable.setShape(1);
        imageView.setBackground(gradientDrawable);
        imageView.setImageResource(R.drawable.mini_gram_24);
        imageView.setPadding(nm.M(7.0f), nm.M(7.0f), nm.M(7.0f), nm.M(7.0f));
        linearLayout.addView(imageView, nqh.q(46, 46, 0.0f, 16, 0, 0, 12, 0));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(48);
        TextView textView = new TextView(context);
        vs8.w(textView, 1, 16.0f);
        int i = aje.A6;
        cke.X(textView, i, wieVar);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        textView.setText(charSequence);
        LinearLayout.LayoutParams o = nqh.o(-1, -2);
        o.weight = 0.0f;
        linearLayout2.addView(textView, o);
        if (!TextUtils.isEmpty(charSequence2)) {
            TextView k = g59.k(context, 1, 14.0f);
            cke.X(k, aje.t6, wieVar);
            k.setSingleLine(true);
            k.setEllipsize(TextUtils.TruncateAt.END);
            k.setText(charSequence2);
            linearLayout2.addView(k, nqh.k(0.0f, 3.0f, 0.0f, 0.0f, -1, -2));
        }
        if (!TextUtils.isEmpty(str)) {
            TextView textView2 = new TextView(context);
            x97 x97Var = new x97(0, false, false, null);
            x97Var.x = false;
            x97Var.w = Integer.valueOf(aje.u0(aje.Sl, wieVar));
            textView2.setBackground(x97Var);
            textView2.setPadding(nm.M(19.0f), nm.M(9.0f), nm.M(15.0f), nm.M(8.0f));
            textView2.setTextSize(1, 15.0f);
            cke.X(textView2, i, wieVar);
            textView2.setMaxLines(2);
            textView2.setText(str);
            linearLayout2.addView(textView2, nqh.k(0.0f, 6.0f, 0.0f, 0.0f, -2, -2));
        }
        linearLayout.addView(linearLayout2, nqh.p(0, -2, 1.0f, 16));
        if (!TextUtils.isEmpty(spannableStringBuilder)) {
            TextView textView3 = new TextView(context);
            textView3.setTypeface(nm.o());
            textView3.setTextSize(1, 14.0f);
            textView3.setGravity(21);
            textView3.setText(spannableStringBuilder);
            if (spannableStringBuilder.toString().startsWith("+")) {
                i = aje.dk;
            }
            cke.X(textView3, i, wieVar);
            linearLayout.addView(textView3, nqh.q(-2, -2, 0.0f, 16, 8, 0, 0, 0));
        }
        return linearLayout;
    }

    public static JSONObject f(oa5 oa5Var, ssc sscVar, String str, byte[] bArr, byte[] bArr2, int i) {
        if (sscVar.client_id == null) {
            ji6.l("Missing registered session key");
            return null;
        }
        JSONObject c = twh.c(WalletEngine2.tonConnectCrypto(oa5Var, sscVar, str, bArr, new JSONObject().put("decrypt", Base64.encodeToString(bArr2, 2))).getString("plaintext"));
        Object obj = c.get("id");
        if (!(obj instanceof String) || !((String) obj).matches("[\\x20-\\x7e]{1,100}")) {
            ji6.l("Request ID must contain 1–100 printable ASCII characters");
            return null;
        }
        try {
            String string = c.getString("method");
            JSONArray jSONArray = c.getJSONArray("params");
            if ("disconnect".equals(string)) {
                if (jSONArray.length() != 0) {
                    throw new IllegalArgumentException("Disconnect takes no parameters");
                }
            } else if ("sendTransaction".equals(string) || "signMessage".equals(string)) {
                if (jSONArray.length() != 1 || !(jSONArray.get(0) instanceof String)) {
                    throw new IllegalArgumentException("Expected one JSON transaction parameter");
                }
                JSONObject c2 = twh.c(jSONArray.getString(0));
                I(c2, str, i);
                c.put("transaction", c2);
            } else if (!"signData".equals(string)) {
                c.put("errorCode", 400).put("errorMessage", "Method is not supported");
            } else {
                if (jSONArray.length() != 1 || !(jSONArray.get(0) instanceof String)) {
                    throw new IllegalArgumentException("Expected one JSON data parameter");
                }
                JSONObject c3 = twh.c(jSONArray.getString(0));
                G(str, c3);
                c.put("data", c3);
            }
        } catch (Exception e) {
            c.put("errorCode", 1).put("errorMessage", e.getMessage());
        }
        if (sscVar.closed || sscVar.closing || sscVar.pending || sscVar.manifest == null) {
            c.put("errorCode", 100).put("errorMessage", "Unknown app");
        }
        return c;
    }

    public static TextView g(Context context, String str, wie wieVar) {
        TextView textView = new TextView(context);
        vs8.w(textView, 1, 14.0f);
        cke.X(textView, aje.xi, wieVar);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) str);
        textView.setText(spannableStringBuilder);
        return textView;
    }

    public static String h(String str, Exception exc) {
        tg4.e("[gram-wallet] TON Connect ".concat(str), exc);
        String message = exc.getMessage();
        return (message == null || message.isEmpty()) ? exc.getClass().getSimpleName() : message;
    }

    public static SpannableStringBuilder j(long j) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        SpannableString spannableString = new SpannableString("GRAM");
        spannableString.setSpan(new so2(R.drawable.wallet_gram_large, 0), 0, spannableString.length(), 33);
        spannableStringBuilder.append((CharSequence) spannableString).append((CharSequence) " ");
        spannableStringBuilder.append((CharSequence) c.u(-j, true)).append((CharSequence) " ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) ki6.M0(2131749175, null));
        spannableStringBuilder.setSpan(new ForegroundColorSpan(-9577217), length, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    public static String k(long j, long j2) {
        StringBuilder o = vs8.o(j, "tonconnect_reply.", ".");
        o.append(j2);
        return o.toString();
    }

    public static void m(String str, String str2) {
        if (str2 != null) {
            tg4.d("[gram-wallet] TON Connect " + str + ": " + str2);
        }
    }

    public static String n(String str) {
        URI create = URI.create(str);
        if ("https".equalsIgnoreCase(create.getScheme()) && create.getHost() != null) {
            return create.getHost().toLowerCase(Locale.ROOT);
        }
        ji6.l("Manifest URL must use HTTPS and include a host");
        return null;
    }

    public static void q(Context context, int i, long j, int i2, wie wieVar, tc6 tc6Var) {
        c F = c.F(i);
        sc5 sc5Var = F.g;
        yb5 yb5Var = new yb5(context, i, F, wieVar, tc6Var);
        if (sc5Var.h || sc5Var.g != null) {
            yb5Var.a(null, "A TON Connect request is already open");
            return;
        }
        String string = gj7.w1(sc5Var.a).d4.getString(k(j, i2), null);
        if (string == null) {
            sc5Var.h = true;
            sc5Var.b.H0(new xd7((Object) sc5Var, j, (Object) yb5Var, i2, (byte) 6));
            return;
        }
        sc5Var.h = true;
        aa5 aa5Var = new aa5((Object) sc5Var, (Object) yb5Var, (byte) 6);
        try {
            sc5Var.E(j, i2, new JSONObject(string), aa5Var);
        } catch (Exception e) {
            aa5Var.a(h("restore response", e));
        }
    }

    public static ewf r(oa5 oa5Var, ssc sscVar, String str, byte[] bArr, String str2, String str3, String str4, ijd ijdVar, int i) {
        JSONObject c = twh.c(str2);
        if (!str3.equals(c.getString("manifestUrl"))) {
            ji6.l("Manifest URL changed");
            return null;
        }
        String n = n(str3);
        psc pscVar = sscVar.manifest;
        if (pscVar != null && n.equals(n(pscVar.url))) {
            return s(oa5Var, sscVar, str, bArr, c.getJSONArray("items"), n, str4, ijdVar, i);
        }
        ji6.l("Manifest domain does not match the connection request");
        return null;
    }

    public static ewf s(oa5 oa5Var, ssc sscVar, String str, byte[] bArr, JSONArray jSONArray, String str2, String str3, ijd ijdVar, int i) {
        JSONObject jSONObject;
        String str4;
        int i2;
        String str5;
        String str6;
        oa5 oa5Var2 = oa5Var;
        JSONArray jSONArray2 = jSONArray;
        if (jSONArray2.length() == 0) {
            ji6.l("Empty connect request");
            return null;
        }
        String str7 = "account";
        JSONObject put = new JSONObject().put("account", ijdVar != null);
        HashSet hashSet = new HashSet();
        int i3 = 0;
        while (true) {
            String str8 = "ton_proof";
            y1d y1dVar = null;
            String str9 = "ton_addr";
            if (i3 >= jSONArray2.length()) {
                if (!hashSet.contains("ton_addr")) {
                    ji6.l("Missing ton_addr item");
                    return null;
                }
                if (ijdVar != null) {
                    put.put("challenge", Base64.encodeToString(ijdVar.challenge, 2));
                }
                JSONObject jSONObject2 = WalletEngine2.tonConnectCrypto(oa5Var2, sscVar, str, bArr, put);
                if (ijdVar == null) {
                    return new ewf(jSONObject2);
                }
                if (ijdVar.event_id < 0) {
                    ji6.l("Invalid connect event ID");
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
                        JSONObject jSONObject4 = WalletEngine2.tonConnectCrypto(oa5Var2, sscVar, str, bArr, new JSONObject().put("proofDomain", str2).put("proofPayload", string2).put("timestamp", i));
                        str5 = str7;
                        y1d y1dVar2 = new y1d();
                        y1dVar2.timestamp = i;
                        str6 = str8;
                        jSONObject = jSONObject2;
                        y1dVar2.signature = Base64.decode(jSONObject4.getString("signature"), 2);
                        jSONArray3.put(new JSONObject().put("name", string).put("proof", new JSONObject().put("timestamp", i).put("domain", new JSONObject().put("lengthBytes", str2.getBytes(StandardCharsets.UTF_8).length).put("value", str2)).put("payload", string2).put("signature", jSONObject4.getString("signature"))));
                        y1dVar = y1dVar2;
                    } else {
                        jSONObject = jSONObject2;
                        str4 = str9;
                        i2 = i4;
                        str5 = str7;
                        str6 = str8;
                        jSONArray3.put(new JSONObject().put("name", string).put("error", new JSONObject().put("code", 400).put("message", "Method is not supported")));
                    }
                    i4 = i2 + 1;
                    oa5Var2 = oa5Var;
                    jSONArray2 = jSONArray;
                    str9 = str4;
                    str7 = str5;
                    str8 = str6;
                    jSONObject2 = jSONObject;
                }
                JSONObject jSONObject5 = jSONObject2;
                JSONObject put2 = new JSONObject().put("event", "connect").put("id", ijdVar.event_id).put("payload", new JSONObject().put("items", jSONArray3).put("device", new JSONObject().put("platform", "android").put("appName", "telegram").put("appVersion", y21.c).put("maxProtocolVersion", 2).put("features", new JSONArray().put(new JSONObject().put("name", "SendTransaction").put("maxMessages", yv7.d4)).put(new JSONObject().put("name", "SignMessage").put("maxMessages", yv7.d4)).put(new JSONObject().put("name", "SignData").put("types", new JSONArray().put("text").put("binary").put("cell"))))));
                if (str3 != null) {
                    put2.put("response", new JSONObject().put("error", new JSONObject().put("code", 400).put("message", "Embedded request is not supported")));
                }
                JSONObject jSONObject6 = WalletEngine2.tonConnectCrypto(oa5Var, sscVar, str, bArr, new JSONObject().put("encrypt", put2));
                jSONObject6.put("challengeAnswer", jSONObject5.getString("challengeAnswer"));
                ewf ewfVar = new ewf(jSONObject6);
                ewfVar.e = y1dVar;
                return ewfVar;
            }
            JSONObject jSONObject7 = jSONArray2.getJSONObject(i3);
            int i5 = i3;
            if (!hashSet.add(jSONObject7.getString("name"))) {
                ji6.l("Duplicate connect item");
                return null;
            }
            if ("ton_addr".equals(jSONObject7.getString("name")) && jSONObject7.has("network") && !"-239".equals(jSONObject7.getString("network"))) {
                ji6.l("Requested network does not match the wallet network");
                return null;
            }
            if ("ton_proof".equals(jSONObject7.getString("name"))) {
                if (str2.replaceFirst("\\.$", "").equals("telegram.org")) {
                    ji6.l("The telegram.org proof domain is reserved for wallet import");
                    return null;
                }
                jSONObject7.getString("payload");
            }
            i3 = i5 + 1;
        }
    }

    public static ewf t(oa5 oa5Var, ssc sscVar, String str, byte[] bArr, long j) {
        if (j < 0 || sscVar.client_id == null) {
            ji6.l("Invalid disconnect session or event ID");
            return null;
        }
        return new ewf(WalletEngine2.tonConnectCrypto(oa5Var, sscVar, str, bArr, new JSONObject().put("encrypt", new JSONObject().put("event", "disconnect").put("id", j).put("payload", new JSONObject()))));
    }

    public static TextView v(Context context, CharSequence charSequence, int i, wie wieVar) {
        TextView textView = new TextView(context);
        textView.setText(charSequence);
        textView.setTextSize(1, i);
        cke.X(textView, aje.A6, wieVar);
        textView.setGravity(17);
        return textView;
    }

    public static boolean w(oc5 oc5Var) {
        if (oc5Var != null) {
            try {
                JSONArray jSONArray = twh.c(oc5Var.a).getJSONArray("items");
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
        ji6.l(str.concat(" must be a string"));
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
        StringBuilder p = vs8.p("[gram-wallet] TON Connect ", str, ": ");
        p.append(tL_error == null ? "" : emb.k(new StringBuilder("code="), tL_error.code, " "));
        p.append(str2);
        tg4.d(p.toString());
        return str2;
    }

    public final boolean A(pc5 pc5Var) {
        if (pc5Var.q) {
            return false;
        }
        String str = pc5Var.h;
        c cVar = this.b;
        return Objects.equals(str, cVar.A()) && Arrays.equals(pc5Var.g, cVar.G());
    }

    public final void B(pc5 pc5Var, oa5 oa5Var, d8f d8fVar) {
        WalletEngine2 walletEngine2 = this.b.b;
        if (walletEngine2 != null) {
            boolean A = A(pc5Var);
            int i = pc5Var.b;
            ssc sscVar = pc5Var.a;
            if (A && !i(pc5Var)) {
                String string = gj7.w1(this.a).d4.getString(k(sscVar.id, i).concat(".transfer"), null);
                if (string == null) {
                    walletEngine2.prepareTonConnectTransfer(oa5Var, pc5Var.f, "ton-connect:" + sscVar.id + ":" + i, new ew0((Object) this, (Object) pc5Var, (Object) oa5Var, (Object) d8fVar, (byte) 9));
                    return;
                }
                try {
                    JSONObject jSONObject = new JSONObject(string);
                    fce fceVar = new fce();
                    fceVar.user_id = new d9c();
                    fceVar.data_normal = Base64.decode(jSONObject.getString("boc"), 2);
                    fceVar.random_id = jSONObject.getLong("randomId");
                    this.f.sendRequestTyped(fceVar, new lc((byte) 0), new zn1(this, d8fVar, pc5Var, oa5Var, fceVar, (byte) 5));
                    return;
                } catch (Exception e) {
                    d8fVar.a(h("restore transfer", e));
                    return;
                }
            }
        }
        y(pc5Var, oa5Var, null, 0, "Wallet unavailable or request expired", d8fVar);
    }

    public final void E(long j, int i, JSONObject jSONObject, d8f d8fVar) {
        pce pceVar = new pce();
        pceVar.session_id = j;
        pceVar.msg_id = i;
        pceVar.trace_id = jSONObject.optString("traceId", null);
        pceVar.body = Base64.decode(jSONObject.optString("body"), 2);
        this.f.sendRequestTyped(pceVar, new lc((byte) 0), new fi(this, d8fVar, jSONObject, j, i));
    }

    public final boolean c(oc5 oc5Var, ssc sscVar, String str, byte[] bArr) {
        psc pscVar;
        ssc sscVar2 = oc5Var.e;
        if (sscVar2.closed || sscVar2.closing || sscVar2.manifest_error != null || (pscVar = sscVar2.manifest) == null || !Objects.equals(pscVar.url, sscVar.manifest.url) || !Objects.equals(oc5Var.e.manifest.name, sscVar.manifest.name)) {
            return false;
        }
        f2d f2dVar = oc5Var.e.manifest.icon;
        f2d f2dVar2 = sscVar.manifest.icon;
        if ((f2dVar != f2dVar2 && (f2dVar == null || f2dVar2 == null || !Objects.equals(f2dVar.url, f2dVar2.url))) || !Arrays.equals(oc5Var.e.nonce, sscVar.nonce)) {
            return false;
        }
        c cVar = this.b;
        return str.equals(cVar.A()) && Arrays.equals(bArr, cVar.G());
    }

    public final void d(int i, long j, d8f d8fVar) {
        long j2 = i;
        gj7.w1(this.a).d4.edit().remove(k(j, j2)).remove(k(j, j2).concat(".transfer")).apply();
        pc5 pc5Var = this.g;
        if (pc5Var != null && pc5Var.a.id == j && pc5Var.b == i) {
            pc5Var.n = true;
        }
        d8fVar.a(null);
    }

    public final void e(pc5 pc5Var, boolean z, d8f d8fVar) {
        boolean z2 = pc5Var.m;
        ssc sscVar = pc5Var.a;
        if (z2) {
            return;
        }
        if (pc5Var.n || i(pc5Var) || !A(pc5Var) || !(z || pc5Var.l >= 0 || "disconnect".equals(pc5Var.e) || pc5Var.p)) {
            d8fVar.a("Request expired, was processed, or the wallet changed");
            return;
        }
        pc5Var.m = true;
        sh7 sh7Var = new sh7(this, pc5Var, d8fVar, (byte) 25);
        String string = gj7.w1(this.a).d4.getString(k(sscVar.id, pc5Var.b), null);
        if (string == null) {
            this.b.H(true, false, false, new z95(this, sh7Var, pc5Var, z, (byte) 1));
            return;
        }
        try {
            try {
                E(sscVar.id, pc5Var.b, new JSONObject(string), sh7Var);
            } catch (Exception e) {
                e = e;
                sh7Var = sh7Var;
                sh7Var.a(h("restore response", e));
            }
        } catch (Exception e2) {
            e = e2;
        }
    }

    public final boolean i(pc5 pc5Var) {
        long currentTime = this.f.getCurrentTime();
        if (pc5Var.c <= currentTime) {
            return true;
        }
        rc5 rc5Var = pc5Var.f;
        if (rc5Var == null) {
            return false;
        }
        long j = rc5Var.a;
        return j != 0 && j <= currentTime;
    }

    public final /* synthetic */ void l(ssc sscVar, String str, z72 z72Var) {
        if (this.c.remove(Long.valueOf(sscVar.id))) {
            if (str == null) {
                Collection.-EL.removeIf(this.d, new tb5(sscVar, (byte) 1));
                this.b.Z();
            }
            z72Var.a(str);
        }
    }

    public final void o(int i, long j) {
        pc5 pc5Var = this.g;
        if (pc5Var == null || pc5Var.a.id != j || pc5Var.b != i || pc5Var.m) {
            return;
        }
        pc5Var.n = true;
        Runnable runnable = pc5Var.r;
        if (runnable != null) {
            runnable.run();
        }
    }

    public final void p(ssc sscVar) {
        psc pscVar;
        psc pscVar2;
        f2d f2dVar;
        f2d f2dVar2;
        tb5 tb5Var = new tb5(sscVar, (byte) 0);
        ArrayList arrayList = this.d;
        Collection.-EL.removeIf(arrayList, tb5Var);
        if (!sscVar.closed) {
            arrayList.add(sscVar);
        }
        pc5 pc5Var = this.g;
        if (pc5Var != null) {
            ssc sscVar2 = pc5Var.a;
            if (sscVar2.id == sscVar.id && (sscVar.closed || sscVar.closing || !Objects.equals(sscVar.client_id, sscVar2.client_id) || !Arrays.equals(sscVar.nonce, sscVar2.nonce) || (pscVar = sscVar.manifest) == null || (pscVar2 = sscVar2.manifest) == null || !Objects.equals(pscVar.url, pscVar2.url) || !Objects.equals(sscVar.manifest.name, sscVar2.manifest.name) || ((f2dVar = sscVar.manifest.icon) != (f2dVar2 = sscVar2.manifest.icon) && (f2dVar == null || f2dVar2 == null || !Objects.equals(f2dVar.url, f2dVar2.url))))) {
                pc5Var.q = true;
                o(pc5Var.b, sscVar.id);
            }
        }
        yv7.f(this.a).k(yv7.i4, this.b, sscVar);
    }

    public final void u(pc5 pc5Var) {
        pc5Var.r = null;
        if (pc5Var.m || this.g != pc5Var) {
            return;
        }
        this.g = null;
    }

    public final void y(pc5 pc5Var, oa5 oa5Var, Object obj, int i, String str, d8f d8fVar) {
        Utilities.e.b(new bv((Object) this, (Object) pc5Var, i, obj, (Object) str, (Object) oa5Var, (Object) d8fVar, (byte) 6));
    }
}
