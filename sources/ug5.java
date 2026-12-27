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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class ug5 {
    public final int a;
    public final c b;
    public final HashSet c = new HashSet();
    public final ArrayList d = new ArrayList();
    public int e;
    public final ConnectionsManager f;
    public rg5 g;
    public boolean h;

    public ug5(c cVar) {
        this.e = -1;
        int i = cVar.a;
        this.a = i;
        this.b = cVar;
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
        this.f = connectionsManager;
        if (this.e >= 0) {
            return;
        }
        this.e = connectionsManager.sendRequestTyped(new ijd((byte) 0), new oc((byte) 0), new i35((Object) this, (byte) 8));
    }

    public static String C(String str) {
        if (TextUtils.isEmpty(str)) {
            return oo6.M0(2131742332, null);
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
    /* JADX WARN: Type inference failed for: r2v28, types: [m28, xf5] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static xy7 D(Context context, final int i, final qg5 qg5Var, final TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest, final bqd bqdVar, final jg5 jg5Var, final Runnable runnable) {
        TLRPC.WebDocument webDocument;
        boolean z;
        d4c[] d4cVarArr;
        String L0;
        String M0;
        nwe nweVar;
        boolean isAttachedToWindow;
        int i2;
        TextView textView;
        c cVar;
        final c F = c.F(i);
        boolean z2 = tL_urlAuthResultRequest != null;
        final TL_wallet.tonConnectSession tonconnectsession = z2 ? null : qg5Var.e;
        d4c[] d4cVarArr2 = {null};
        LinearLayout j = dd9.j(context, 1);
        FrameLayout frameLayout = new FrameLayout(context);
        final ImageView l = jl4.l(context, R.drawable.ic_ab_close);
        l.setScaleType(ImageView.ScaleType.CENTER);
        int i3 = fqd.c6;
        f3a d0 = fqd.d0(fqd.u0(i3, bqdVar), 1, -1);
        drd M = hrd.M(i3);
        l.setBackground(d0);
        hrd.j(l, d0, null, M, bqdVar);
        int i4 = fqd.A6;
        hrd.s(l, i4, bqdVar, PorterDuff.Mode.SRC_IN);
        y4h.a(l);
        frameLayout.addView(l, hyg.d(48, 48.0f, 51, 4.0f, 0.0f, 0.0f, 0.0f));
        vg0 vg0Var = new vg0(context);
        vg0Var.setRoundRadius(an.M(38.0f));
        if (z2) {
            je0 je0Var = new je0((bqd) null);
            je0Var.q(tL_urlAuthResultRequest.bot);
            vg0Var.g(tL_urlAuthResultRequest.bot, je0Var);
        } else {
            TL_wallet.tonConnectManifest tonconnectmanifest = tonconnectsession.manifest;
            if (tonconnectmanifest != null && (webDocument = tonconnectmanifest.icon) != null) {
                z = z2;
                d4cVarArr = d4cVarArr2;
                vg0Var.q(mz5.p(b3f.c(webDocument)), "76_76", null, tonconnectsession.manifest);
                frameLayout.addView(vg0Var, hyg.d(76, 76.0f, 49, 0.0f, 32.0f, 0.0f, 0.0f));
                j.addView(frameLayout, hyg.o(-1, -2));
                TextView textView2 = new TextView(context);
                textView2.setTypeface(an.o());
                textView2.setTextSize(1, 20.0f);
                textView2.setGravity(17);
                if (z) {
                    TL_wallet.tonConnectManifest tonconnectmanifest2 = tonconnectsession.manifest;
                    if (tonconnectmanifest2 != null) {
                        textView2.setText(oo6.V(null, null, 2131742603, tonconnectmanifest2.name));
                    } else {
                        textView2.setText(oo6.M0(2131742602, null));
                    }
                } else {
                    textView2.setText(oo6.V(null, null, 2131742603, nee.r(tL_urlAuthResultRequest.bot)));
                }
                hrd.X(textView2, i4, bqdVar);
                j.addView(textView2, hyg.t(-2, -2, 49, 36, 16, 36, 0));
                L0 = !z ? tL_urlAuthResultRequest.domain : an.L0(qg5Var.b, false);
                if (!TextUtils.isEmpty(L0)) {
                    j.addView(g(context, L0, bqdVar), hyg.t(-2, -2, 49, 36, 6, 36, 0));
                }
                TextView textView3 = new TextView(context);
                textView3.setTextSize(1, 14.0f);
                textView3.setGravity(17);
                if (!z) {
                    F.g.getClass();
                    if (!w(qg5Var)) {
                        M0 = oo6.M0(2131742606, null);
                        textView3.setText(M0);
                        hrd.X(textView3, i4, bqdVar);
                        j.addView(textView3, hyg.t(-2, -2, 49, 36, 16, 36, 28));
                        FrameLayout frameLayout2 = new FrameLayout(context);
                        j.addView(frameLayout2, hyg.k(0.0f, -12.0f, 0.0f, -12.0f, -1, -2));
                        nweVar = new nwe(context, R.drawable.wallet_card_qr, 46);
                        nweVar.m(F);
                        isAttachedToWindow = nweVar.isAttachedToWindow();
                        i2 = q28.i4;
                        if (isAttachedToWindow || (cVar = nweVar.e0) == null) {
                            textView = textView3;
                        } else {
                            textView = textView3;
                            int i5 = nweVar.d0;
                            if (i5 != i || cVar != F) {
                                q28.f(i5).n(nweVar, i2);
                            }
                        }
                        nweVar.d0 = i;
                        nweVar.e0 = F;
                        if (nweVar.isAttachedToWindow() && nweVar.e0 != null) {
                            q28.f(i).b(nweVar, i2);
                        }
                        frameLayout2.addView(nweVar);
                        TextView textView4 = new TextView(context);
                        textView4.setTextSize(1, 14.0f);
                        dd9.p(textView4, 17, null, 2131742605);
                        hrd.X(textView4, fqd.t6, bqdVar);
                        j.addView(textView4, hyg.t(-2, -2, 49, 36, 16, 36, 28));
                        LinearLayout linearLayout = new LinearLayout(context);
                        linearLayout.setOrientation(0);
                        linearLayout.setPadding(an.M(16.0f), 0, an.M(16.0f), 0);
                        j.addView(linearLayout, hyg.k(0.0f, 0.0f, 0.0f, 16.0f, -1, -2));
                        final y71 y71Var = new y71(bqdVar, context, true);
                        y71Var.setRoundRadius(24);
                        y71Var.e();
                        y71Var.setText(oo6.M0(2131742623, null));
                        linearLayout.addView(y71Var, hyg.m(1.0f, 0, 44, 0, 6, 0));
                        final y71 g = uwb.g(24, bqdVar, context, true);
                        g.setText(oo6.M0(2131742607, null));
                        linearLayout.addView(g, hyg.m(1.0f, 0, 44, 6, 0, 0));
                        final xy7 xy7Var = new xy7(context, j, bqdVar);
                        xy7Var.A0 = new og5(g);
                        final boolean z3 = z;
                        final c37 c37Var = new c37(z3, g, F, tonconnectsession, qg5Var, textView2, vg0Var, textView);
                        final ?? r2 = new m28() { // from class: xf5
                            @Override // m28
                            public final void didReceivedNotification(int i6, int i7, Object[] objArr) {
                                if (!z3 && objArr.length > 1) {
                                    Object obj = objArr[1];
                                    if (obj instanceof TL_wallet.tonConnectSession) {
                                        TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj;
                                        if (tonconnectsession2.id == tonconnectsession.id) {
                                            qg5Var.e = tonconnectsession2;
                                        }
                                    }
                                }
                                c37Var.run();
                            }
                        };
                        q28.f(i).a(r2, i2);
                        c37Var.run();
                        final boolean[] zArr = {false};
                        final d4c[] d4cVarArr3 = d4cVarArr;
                        xy7Var.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: yf5
                            @Override // android.content.DialogInterface.OnDismissListener
                            public final void onDismiss(DialogInterface dialogInterface) {
                                d4c d4cVar;
                                q28.f(i).n(r2, q28.i4);
                                boolean[] zArr2 = zArr;
                                if (zArr2[0]) {
                                    return;
                                }
                                zArr2[0] = true;
                                if (!z3 || (d4cVar = d4cVarArr3[0]) == null) {
                                    runnable.run();
                                } else {
                                    jg5Var.a(d4cVar);
                                }
                            }
                        });
                        xy7Var.show();
                        l.setOnClickListener(new zf5(xy7Var, (byte) 0));
                        y71Var.setOnClickListener(new pk3(g, xy7Var, (byte) 24));
                        final d4c[] d4cVarArr4 = d4cVarArr;
                        g.setOnClickListener(new View.OnClickListener() { // from class: ag5
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                c cVar2 = F;
                                ug5 ug5Var = cVar2.g;
                                y71 y71Var2 = y71.this;
                                if (y71Var2.U) {
                                    return;
                                }
                                y71Var2.setLoading(true);
                                y71 y71Var3 = y71Var;
                                byte b = 0;
                                y71Var3.setEnabled(false);
                                ImageView imageView = l;
                                imageView.setEnabled(false);
                                jg5 jg5Var2 = new jg5(y71Var2, y71Var3, imageView, xy7Var, bqdVar, c37Var, (byte) 0);
                                if (!z3) {
                                    ug5Var.getClass();
                                    an.h3(new in4((Object) ug5Var, (Object) qg5Var, (Object) jg5Var2, (byte) 18));
                                    return;
                                }
                                String A = cVar2.A();
                                byte[] G = cVar2.G();
                                byte[] bArr = G == null ? null : (byte[]) G.clone();
                                ui2 ui2Var = new ui2((Object) d4cVarArr4, (Object) jg5Var2, (byte) 23);
                                ug5Var.getClass();
                                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest2 = tL_urlAuthResultRequest;
                                if (!tL_urlAuthResultRequest2.request_wallet || tL_urlAuthResultRequest2.bot == null || TextUtils.isEmpty(tL_urlAuthResultRequest2.domain) || !TLObject.hasFlag(tL_urlAuthResultRequest2.flags, 512) || !TLObject.hasFlag(tL_urlAuthResultRequest2.flags, 1024) || TextUtils.isEmpty(tL_urlAuthResultRequest2.tc_client_id) || A == null || bArr == null) {
                                    ui2Var.a(null, "Missing wallet login request data");
                                    return;
                                }
                                try {
                                    JSONArray put = new JSONArray().put(new JSONObject().put("name", "ton_addr")).put(new JSONObject().put("name", "ton_proof").put("payload", "tc-login:" + tL_urlAuthResultRequest2.bot.id + ":" + tL_urlAuthResultRequest2.tc_client_id + ":" + tL_urlAuthResultRequest2.tc_session_id));
                                    gjd gjdVar = new gjd();
                                    gjdVar.dapp_client_id = tL_urlAuthResultRequest2.tc_client_id;
                                    gjdVar.manifest_url = w50.k(new StringBuilder("https://"), tL_urlAuthResultRequest2.domain, "/tonconnect-manifest.json");
                                    ug5Var.f.sendRequestTyped(gjdVar, new oc(b), new sf5(ug5Var, ui2Var, tL_urlAuthResultRequest2, A, bArr, put, (byte) 2));
                                } catch (JSONException e) {
                                    ui2Var.a(null, ug5.h("prepare OAuth request", e));
                                }
                            }
                        });
                        return xy7Var;
                    }
                }
                M0 = oo6.M0(2131742604, null);
                textView3.setText(M0);
                hrd.X(textView3, i4, bqdVar);
                j.addView(textView3, hyg.t(-2, -2, 49, 36, 16, 36, 28));
                FrameLayout frameLayout22 = new FrameLayout(context);
                j.addView(frameLayout22, hyg.k(0.0f, -12.0f, 0.0f, -12.0f, -1, -2));
                nweVar = new nwe(context, R.drawable.wallet_card_qr, 46);
                nweVar.m(F);
                isAttachedToWindow = nweVar.isAttachedToWindow();
                i2 = q28.i4;
                if (isAttachedToWindow) {
                }
                textView = textView3;
                nweVar.d0 = i;
                nweVar.e0 = F;
                if (nweVar.isAttachedToWindow()) {
                    q28.f(i).b(nweVar, i2);
                }
                frameLayout22.addView(nweVar);
                TextView textView42 = new TextView(context);
                textView42.setTextSize(1, 14.0f);
                dd9.p(textView42, 17, null, 2131742605);
                hrd.X(textView42, fqd.t6, bqdVar);
                j.addView(textView42, hyg.t(-2, -2, 49, 36, 16, 36, 28));
                LinearLayout linearLayout2 = new LinearLayout(context);
                linearLayout2.setOrientation(0);
                linearLayout2.setPadding(an.M(16.0f), 0, an.M(16.0f), 0);
                j.addView(linearLayout2, hyg.k(0.0f, 0.0f, 0.0f, 16.0f, -1, -2));
                final y71 y71Var2 = new y71(bqdVar, context, true);
                y71Var2.setRoundRadius(24);
                y71Var2.e();
                y71Var2.setText(oo6.M0(2131742623, null));
                linearLayout2.addView(y71Var2, hyg.m(1.0f, 0, 44, 0, 6, 0));
                final y71 g2 = uwb.g(24, bqdVar, context, true);
                g2.setText(oo6.M0(2131742607, null));
                linearLayout2.addView(g2, hyg.m(1.0f, 0, 44, 6, 0, 0));
                final xy7 xy7Var2 = new xy7(context, j, bqdVar);
                xy7Var2.A0 = new og5(g2);
                final boolean z32 = z;
                final c37 c37Var2 = new c37(z32, g2, F, tonconnectsession, qg5Var, textView2, vg0Var, textView);
                final xf5 r22 = new m28() { // from class: xf5
                    @Override // m28
                    public final void didReceivedNotification(int i6, int i7, Object[] objArr) {
                        if (!z32 && objArr.length > 1) {
                            Object obj = objArr[1];
                            if (obj instanceof TL_wallet.tonConnectSession) {
                                TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj;
                                if (tonconnectsession2.id == tonconnectsession.id) {
                                    qg5Var.e = tonconnectsession2;
                                }
                            }
                        }
                        c37Var2.run();
                    }
                };
                q28.f(i).a(r22, i2);
                c37Var2.run();
                final boolean[] zArr2 = {false};
                final d4c[] d4cVarArr32 = d4cVarArr;
                xy7Var2.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: yf5
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        d4c d4cVar;
                        q28.f(i).n(r22, q28.i4);
                        boolean[] zArr22 = zArr2;
                        if (zArr22[0]) {
                            return;
                        }
                        zArr22[0] = true;
                        if (!z32 || (d4cVar = d4cVarArr32[0]) == null) {
                            runnable.run();
                        } else {
                            jg5Var.a(d4cVar);
                        }
                    }
                });
                xy7Var2.show();
                l.setOnClickListener(new zf5(xy7Var2, (byte) 0));
                y71Var2.setOnClickListener(new pk3(g2, xy7Var2, (byte) 24));
                final d4c[] d4cVarArr42 = d4cVarArr;
                g2.setOnClickListener(new View.OnClickListener() { // from class: ag5
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        c cVar2 = F;
                        ug5 ug5Var = cVar2.g;
                        y71 y71Var22 = y71.this;
                        if (y71Var22.U) {
                            return;
                        }
                        y71Var22.setLoading(true);
                        y71 y71Var3 = y71Var2;
                        byte b = 0;
                        y71Var3.setEnabled(false);
                        ImageView imageView = l;
                        imageView.setEnabled(false);
                        jg5 jg5Var2 = new jg5(y71Var22, y71Var3, imageView, xy7Var2, bqdVar, c37Var2, (byte) 0);
                        if (!z32) {
                            ug5Var.getClass();
                            an.h3(new in4((Object) ug5Var, (Object) qg5Var, (Object) jg5Var2, (byte) 18));
                            return;
                        }
                        String A = cVar2.A();
                        byte[] G = cVar2.G();
                        byte[] bArr = G == null ? null : (byte[]) G.clone();
                        ui2 ui2Var = new ui2((Object) d4cVarArr42, (Object) jg5Var2, (byte) 23);
                        ug5Var.getClass();
                        TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest2 = tL_urlAuthResultRequest;
                        if (!tL_urlAuthResultRequest2.request_wallet || tL_urlAuthResultRequest2.bot == null || TextUtils.isEmpty(tL_urlAuthResultRequest2.domain) || !TLObject.hasFlag(tL_urlAuthResultRequest2.flags, 512) || !TLObject.hasFlag(tL_urlAuthResultRequest2.flags, 1024) || TextUtils.isEmpty(tL_urlAuthResultRequest2.tc_client_id) || A == null || bArr == null) {
                            ui2Var.a(null, "Missing wallet login request data");
                            return;
                        }
                        try {
                            JSONArray put = new JSONArray().put(new JSONObject().put("name", "ton_addr")).put(new JSONObject().put("name", "ton_proof").put("payload", "tc-login:" + tL_urlAuthResultRequest2.bot.id + ":" + tL_urlAuthResultRequest2.tc_client_id + ":" + tL_urlAuthResultRequest2.tc_session_id));
                            gjd gjdVar = new gjd();
                            gjdVar.dapp_client_id = tL_urlAuthResultRequest2.tc_client_id;
                            gjdVar.manifest_url = w50.k(new StringBuilder("https://"), tL_urlAuthResultRequest2.domain, "/tonconnect-manifest.json");
                            ug5Var.f.sendRequestTyped(gjdVar, new oc(b), new sf5(ug5Var, ui2Var, tL_urlAuthResultRequest2, A, bArr, put, (byte) 2));
                        } catch (JSONException e) {
                            ui2Var.a(null, ug5.h("prepare OAuth request", e));
                        }
                    }
                });
                return xy7Var2;
            }
        }
        z = z2;
        d4cVarArr = d4cVarArr2;
        frameLayout.addView(vg0Var, hyg.d(76, 76.0f, 49, 0.0f, 32.0f, 0.0f, 0.0f));
        j.addView(frameLayout, hyg.o(-1, -2));
        TextView textView22 = new TextView(context);
        textView22.setTypeface(an.o());
        textView22.setTextSize(1, 20.0f);
        textView22.setGravity(17);
        if (z) {
        }
        hrd.X(textView22, i4, bqdVar);
        j.addView(textView22, hyg.t(-2, -2, 49, 36, 16, 36, 0));
        if (!z) {
        }
        if (!TextUtils.isEmpty(L0)) {
        }
        TextView textView32 = new TextView(context);
        textView32.setTextSize(1, 14.0f);
        textView32.setGravity(17);
        if (!z) {
        }
        M0 = oo6.M0(2131742604, null);
        textView32.setText(M0);
        hrd.X(textView32, i4, bqdVar);
        j.addView(textView32, hyg.t(-2, -2, 49, 36, 16, 36, 28));
        FrameLayout frameLayout222 = new FrameLayout(context);
        j.addView(frameLayout222, hyg.k(0.0f, -12.0f, 0.0f, -12.0f, -1, -2));
        nweVar = new nwe(context, R.drawable.wallet_card_qr, 46);
        nweVar.m(F);
        isAttachedToWindow = nweVar.isAttachedToWindow();
        i2 = q28.i4;
        if (isAttachedToWindow) {
        }
        textView = textView32;
        nweVar.d0 = i;
        nweVar.e0 = F;
        if (nweVar.isAttachedToWindow()) {
        }
        frameLayout222.addView(nweVar);
        TextView textView422 = new TextView(context);
        textView422.setTextSize(1, 14.0f);
        dd9.p(textView422, 17, null, 2131742605);
        hrd.X(textView422, fqd.t6, bqdVar);
        j.addView(textView422, hyg.t(-2, -2, 49, 36, 16, 36, 28));
        LinearLayout linearLayout22 = new LinearLayout(context);
        linearLayout22.setOrientation(0);
        linearLayout22.setPadding(an.M(16.0f), 0, an.M(16.0f), 0);
        j.addView(linearLayout22, hyg.k(0.0f, 0.0f, 0.0f, 16.0f, -1, -2));
        final y71 y71Var22 = new y71(bqdVar, context, true);
        y71Var22.setRoundRadius(24);
        y71Var22.e();
        y71Var22.setText(oo6.M0(2131742623, null));
        linearLayout22.addView(y71Var22, hyg.m(1.0f, 0, 44, 0, 6, 0));
        final y71 g22 = uwb.g(24, bqdVar, context, true);
        g22.setText(oo6.M0(2131742607, null));
        linearLayout22.addView(g22, hyg.m(1.0f, 0, 44, 6, 0, 0));
        final xy7 xy7Var22 = new xy7(context, j, bqdVar);
        xy7Var22.A0 = new og5(g22);
        final boolean z322 = z;
        final c37 c37Var22 = new c37(z322, g22, F, tonconnectsession, qg5Var, textView22, vg0Var, textView);
        final xf5 r222 = new m28() { // from class: xf5
            @Override // m28
            public final void didReceivedNotification(int i6, int i7, Object[] objArr) {
                if (!z322 && objArr.length > 1) {
                    Object obj = objArr[1];
                    if (obj instanceof TL_wallet.tonConnectSession) {
                        TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj;
                        if (tonconnectsession2.id == tonconnectsession.id) {
                            qg5Var.e = tonconnectsession2;
                        }
                    }
                }
                c37Var22.run();
            }
        };
        q28.f(i).a(r222, i2);
        c37Var22.run();
        final boolean[] zArr22 = {false};
        final d4c[] d4cVarArr322 = d4cVarArr;
        xy7Var22.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: yf5
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                d4c d4cVar;
                q28.f(i).n(r222, q28.i4);
                boolean[] zArr222 = zArr22;
                if (zArr222[0]) {
                    return;
                }
                zArr222[0] = true;
                if (!z322 || (d4cVar = d4cVarArr322[0]) == null) {
                    runnable.run();
                } else {
                    jg5Var.a(d4cVar);
                }
            }
        });
        xy7Var22.show();
        l.setOnClickListener(new zf5(xy7Var22, (byte) 0));
        y71Var22.setOnClickListener(new pk3(g22, xy7Var22, (byte) 24));
        final d4c[] d4cVarArr422 = d4cVarArr;
        g22.setOnClickListener(new View.OnClickListener() { // from class: ag5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                c cVar2 = F;
                ug5 ug5Var = cVar2.g;
                y71 y71Var222 = y71.this;
                if (y71Var222.U) {
                    return;
                }
                y71Var222.setLoading(true);
                y71 y71Var3 = y71Var22;
                byte b = 0;
                y71Var3.setEnabled(false);
                ImageView imageView = l;
                imageView.setEnabled(false);
                jg5 jg5Var2 = new jg5(y71Var222, y71Var3, imageView, xy7Var22, bqdVar, c37Var22, (byte) 0);
                if (!z322) {
                    ug5Var.getClass();
                    an.h3(new in4((Object) ug5Var, (Object) qg5Var, (Object) jg5Var2, (byte) 18));
                    return;
                }
                String A = cVar2.A();
                byte[] G = cVar2.G();
                byte[] bArr = G == null ? null : (byte[]) G.clone();
                ui2 ui2Var = new ui2((Object) d4cVarArr422, (Object) jg5Var2, (byte) 23);
                ug5Var.getClass();
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest2 = tL_urlAuthResultRequest;
                if (!tL_urlAuthResultRequest2.request_wallet || tL_urlAuthResultRequest2.bot == null || TextUtils.isEmpty(tL_urlAuthResultRequest2.domain) || !TLObject.hasFlag(tL_urlAuthResultRequest2.flags, 512) || !TLObject.hasFlag(tL_urlAuthResultRequest2.flags, 1024) || TextUtils.isEmpty(tL_urlAuthResultRequest2.tc_client_id) || A == null || bArr == null) {
                    ui2Var.a(null, "Missing wallet login request data");
                    return;
                }
                try {
                    JSONArray put = new JSONArray().put(new JSONObject().put("name", "ton_addr")).put(new JSONObject().put("name", "ton_proof").put("payload", "tc-login:" + tL_urlAuthResultRequest2.bot.id + ":" + tL_urlAuthResultRequest2.tc_client_id + ":" + tL_urlAuthResultRequest2.tc_session_id));
                    gjd gjdVar = new gjd();
                    gjdVar.dapp_client_id = tL_urlAuthResultRequest2.tc_client_id;
                    gjdVar.manifest_url = w50.k(new StringBuilder("https://"), tL_urlAuthResultRequest2.domain, "/tonconnect-manifest.json");
                    ug5Var.f.sendRequestTyped(gjdVar, new oc(b), new sf5(ug5Var, ui2Var, tL_urlAuthResultRequest2, A, bArr, put, (byte) 2));
                } catch (JSONException e) {
                    ui2Var.a(null, ug5.h("prepare OAuth request", e));
                }
            }
        });
        return xy7Var22;
    }

    public static LinearLayout F(Context context, String str, bqd bqdVar) {
        LinearLayout j = dd9.j(context, 1);
        int M = an.M(16.0f);
        int i = fqd.X5;
        ShapeDrawable Z = fqd.Z(M, fqd.u0(i, bqdVar));
        drd M2 = hrd.M(i);
        j.setBackground(Z);
        hrd.j(j, Z, M2, null, bqdVar);
        mr5 mr5Var = new mr5(context, bqdVar);
        mr5Var.setText(str);
        j.addView(mr5Var, hyg.o(-1, -2));
        return j;
    }

    public static void G(String str, JSONObject jSONObject) {
        H(str, jSONObject);
        switch (x(TeXSymbolParser.TYPE_ATTR, jSONObject)) {
            case "binary":
                String x = x("bytes", jSONObject);
                if (!x.matches("[A-Za-z0-9+/]*={0,2}") || !Base64.encodeToString(Base64.decode(x, 2), 2).replace("=", "").equals(x.replace("=", ""))) {
                    no6.j("Invalid base64 data");
                    break;
                }
                break;
            case "cell":
                x("schema", jSONObject);
                if (!WalletEngine2.isValidCellBoc(x("cell", jSONObject))) {
                    no6.j("Invalid data cell");
                    break;
                }
                break;
            case "text":
                x("text", jSONObject);
                break;
            default:
                no6.j("Unknown signing data type");
                break;
        }
    }

    public static void H(String str, JSONObject jSONObject) {
        if (jSONObject.has("network") && !"-239".equals(x("network", jSONObject))) {
            no6.j("Wrong network");
        } else {
            if (!jSONObject.has("from") || WalletEngine2.sameTonConnectAddress(x("from", jSONObject), str)) {
                return;
            }
            no6.j("Wrong signer");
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
            no6.j("Invalid or expired transaction");
            return;
        }
        if (jSONObject.has("items")) {
            no6.j("Structured transactions are not supported");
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
            sg5 sg5Var = new sg5(jSONArray.getJSONObject(i2));
            long j2 = sg5Var.e;
            long j3 = j + j2;
            if (!((j2 ^ j) < 0) && !((j ^ j3) >= 0)) {
                throw new ArithmeticException();
            }
            arrayList.add(sg5Var);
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
        gr2 gr2Var = new gr2(R.drawable.wallet_gram_small, 2);
        gr2Var.d = false;
        gr2Var.c(an.M(16.0f));
        spannableStringBuilder.setSpan(gr2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    public static LinearLayout b(Context context, CharSequence charSequence, CharSequence charSequence2, SpannableStringBuilder spannableStringBuilder, String str, bqd bqdVar) {
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setPadding(an.M(12.0f), an.M(5.0f), an.M(12.0f), an.M(5.0f));
        ImageView imageView = new ImageView(context);
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TL_BR, new int[]{-14899731, -15431455});
        gradientDrawable.setShape(1);
        imageView.setBackground(gradientDrawable);
        imageView.setImageResource(R.drawable.mini_gram_24);
        imageView.setPadding(an.M(7.0f), an.M(7.0f), an.M(7.0f), an.M(7.0f));
        linearLayout.addView(imageView, hyg.q(46, 46, 0.0f, 16, 0, 0, 12, 0));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(48);
        TextView textView = new TextView(context);
        g09.w(textView, 1, 16.0f);
        int i = fqd.A6;
        hrd.X(textView, i, bqdVar);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        textView.setText(charSequence);
        LinearLayout.LayoutParams o = hyg.o(-1, -2);
        o.weight = 0.0f;
        linearLayout2.addView(textView, o);
        if (!TextUtils.isEmpty(charSequence2)) {
            TextView k = dd9.k(context, 1, 14.0f);
            hrd.X(k, fqd.t6, bqdVar);
            k.setSingleLine(true);
            k.setEllipsize(TextUtils.TruncateAt.END);
            k.setText(charSequence2);
            linearLayout2.addView(k, hyg.k(0.0f, 3.0f, 0.0f, 0.0f, -1, -2));
        }
        if (!TextUtils.isEmpty(str)) {
            TextView textView2 = new TextView(context);
            hg7 hg7Var = new hg7(0, false, false, null);
            hg7Var.x = false;
            hg7Var.w = Integer.valueOf(fqd.u0(fqd.Sl, bqdVar));
            textView2.setBackground(hg7Var);
            textView2.setPadding(an.M(19.0f), an.M(9.0f), an.M(15.0f), an.M(8.0f));
            textView2.setTextSize(1, 15.0f);
            hrd.X(textView2, i, bqdVar);
            textView2.setMaxLines(2);
            textView2.setText(str);
            linearLayout2.addView(textView2, hyg.k(0.0f, 6.0f, 0.0f, 0.0f, -2, -2));
        }
        linearLayout.addView(linearLayout2, hyg.p(0, -2, 1.0f, 16));
        if (!TextUtils.isEmpty(spannableStringBuilder)) {
            TextView textView3 = new TextView(context);
            textView3.setTypeface(an.o());
            textView3.setTextSize(1, 14.0f);
            textView3.setGravity(21);
            textView3.setText(spannableStringBuilder);
            if (spannableStringBuilder.toString().startsWith("+")) {
                i = fqd.dk;
            }
            hrd.X(textView3, i, bqdVar);
            linearLayout.addView(textView3, hyg.q(-2, -2, 0.0f, 16, 8, 0, 0, 0));
        }
        return linearLayout;
    }

    public static JSONObject f(qe5 qe5Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, byte[] bArr2, int i) {
        if (tonconnectsession.client_id == null) {
            no6.j("Missing registered session key");
            return null;
        }
        JSONObject c = p4h.c(WalletEngine2.tonConnectCrypto(qe5Var, tonconnectsession, str, bArr, new JSONObject().put("decrypt", Base64.encodeToString(bArr2, 2))).getString("plaintext"));
        Object obj = c.get("id");
        if (!(obj instanceof String) || !((String) obj).matches("[\\x20-\\x7e]{1,100}")) {
            no6.j("Request ID must contain 1–100 printable ASCII characters");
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
                JSONObject c2 = p4h.c(jSONArray.getString(0));
                I(c2, str, i);
                c.put("transaction", c2);
            } else if (!"signData".equals(string)) {
                c.put("errorCode", 400).put("errorMessage", "Method is not supported");
            } else {
                if (jSONArray.length() != 1 || !(jSONArray.get(0) instanceof String)) {
                    throw new IllegalArgumentException("Expected one JSON data parameter");
                }
                JSONObject c3 = p4h.c(jSONArray.getString(0));
                G(str, c3);
                c.put("data", c3);
            }
        } catch (Exception e) {
            c.put("errorCode", 1).put("errorMessage", e.getMessage());
        }
        if (tonconnectsession.closed || tonconnectsession.closing || tonconnectsession.pending || tonconnectsession.manifest == null) {
            c.put("errorCode", 100).put("errorMessage", "Unknown app");
        }
        return c;
    }

    public static TextView g(Context context, String str, bqd bqdVar) {
        TextView textView = new TextView(context);
        g09.w(textView, 1, 14.0f);
        hrd.X(textView, fqd.xi, bqdVar);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) str);
        textView.setText(spannableStringBuilder);
        return textView;
    }

    public static String h(String str, Exception exc) {
        lk4.e("[gram-wallet] TON Connect ".concat(str), exc);
        String message = exc.getMessage();
        return (message == null || message.isEmpty()) ? exc.getClass().getSimpleName() : message;
    }

    public static SpannableStringBuilder j(long j) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        SpannableString spannableString = new SpannableString("GRAM");
        spannableString.setSpan(new gr2(R.drawable.wallet_gram_large, 0), 0, spannableString.length(), 33);
        spannableStringBuilder.append((CharSequence) spannableString).append((CharSequence) " ");
        spannableStringBuilder.append((CharSequence) c.u(-j, true)).append((CharSequence) " ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) oo6.M0(2131749175, null));
        spannableStringBuilder.setSpan(new ForegroundColorSpan(-9577217), length, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    public static String k(long j, long j2) {
        StringBuilder o = g09.o(j, "tonconnect_reply.", ".");
        o.append(j2);
        return o.toString();
    }

    public static void m(String str, String str2) {
        if (str2 != null) {
            lk4.d("[gram-wallet] TON Connect " + str + ": " + str2);
        }
    }

    public static String n(String str) {
        URI create = URI.create(str);
        if ("https".equalsIgnoreCase(create.getScheme()) && create.getHost() != null) {
            return create.getHost().toLowerCase(Locale.ROOT);
        }
        no6.j("Manifest URL must use HTTPS and include a host");
        return null;
    }

    public static void q(Context context, int i, long j, int i2, bqd bqdVar, vi6 vi6Var) {
        c F = c.F(i);
        ug5 ug5Var = F.g;
        bg5 bg5Var = new bg5(context, i, F, bqdVar, vi6Var);
        if (ug5Var.h || ug5Var.g != null) {
            bg5Var.a(null, "A TON Connect request is already open");
            return;
        }
        String string = wp7.w1(ug5Var.a).d4.getString(k(j, i2), null);
        if (string == null) {
            ug5Var.h = true;
            ug5Var.b.H0(new kk7((Object) ug5Var, j, (Object) bg5Var, i2, (byte) 6));
            return;
        }
        ug5Var.h = true;
        de5 de5Var = new de5((Object) ug5Var, (Object) bg5Var, (byte) 6);
        try {
            ug5Var.E(j, i2, new JSONObject(string), de5Var);
        } catch (Exception e) {
            de5Var.a(h("restore response", e));
        }
    }

    public static jqa r(qe5 qe5Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, String str2, String str3, String str4, rpc rpcVar, int i) {
        JSONObject c = p4h.c(str2);
        if (!str3.equals(c.getString("manifestUrl"))) {
            no6.j("Manifest URL changed");
            return null;
        }
        String n = n(str3);
        TL_wallet.tonConnectManifest tonconnectmanifest = tonconnectsession.manifest;
        if (tonconnectmanifest != null && n.equals(n(tonconnectmanifest.url))) {
            return s(qe5Var, tonconnectsession, str, bArr, c.getJSONArray("items"), n, str4, rpcVar, i);
        }
        no6.j("Manifest domain does not match the connection request");
        return null;
    }

    public static jqa s(qe5 qe5Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, JSONArray jSONArray, String str2, String str3, rpc rpcVar, int i) {
        JSONObject jSONObject;
        String str4;
        int i2;
        String str5;
        String str6;
        qe5 qe5Var2 = qe5Var;
        JSONArray jSONArray2 = jSONArray;
        if (jSONArray2.length() == 0) {
            no6.j("Empty connect request");
            return null;
        }
        String str7 = "account";
        JSONObject put = new JSONObject().put("account", rpcVar != null);
        HashSet hashSet = new HashSet();
        int i3 = 0;
        while (true) {
            String str8 = "ton_proof";
            gfc gfcVar = null;
            String str9 = "ton_addr";
            if (i3 >= jSONArray2.length()) {
                if (!hashSet.contains("ton_addr")) {
                    no6.j("Missing ton_addr item");
                    return null;
                }
                if (rpcVar != null) {
                    put.put("challenge", Base64.encodeToString(rpcVar.challenge, 2));
                }
                JSONObject jSONObject2 = WalletEngine2.tonConnectCrypto(qe5Var2, tonconnectsession, str, bArr, put);
                if (rpcVar == null) {
                    return new jqa(jSONObject2);
                }
                if (rpcVar.event_id < 0) {
                    no6.j("Invalid connect event ID");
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
                        JSONObject jSONObject4 = WalletEngine2.tonConnectCrypto(qe5Var2, tonconnectsession, str, bArr, new JSONObject().put("proofDomain", str2).put("proofPayload", string2).put("timestamp", i));
                        str5 = str7;
                        gfc gfcVar2 = new gfc();
                        gfcVar2.timestamp = i;
                        str6 = str8;
                        jSONObject = jSONObject2;
                        gfcVar2.signature = Base64.decode(jSONObject4.getString("signature"), 2);
                        jSONArray3.put(new JSONObject().put("name", string).put("proof", new JSONObject().put("timestamp", i).put("domain", new JSONObject().put("lengthBytes", str2.getBytes(StandardCharsets.UTF_8).length).put("value", str2)).put("payload", string2).put("signature", jSONObject4.getString("signature"))));
                        gfcVar = gfcVar2;
                    } else {
                        jSONObject = jSONObject2;
                        str4 = str9;
                        i2 = i4;
                        str5 = str7;
                        str6 = str8;
                        jSONArray3.put(new JSONObject().put("name", string).put("error", new JSONObject().put("code", 400).put("message", "Method is not supported")));
                    }
                    i4 = i2 + 1;
                    qe5Var2 = qe5Var;
                    jSONArray2 = jSONArray;
                    str9 = str4;
                    str7 = str5;
                    str8 = str6;
                    jSONObject2 = jSONObject;
                }
                JSONObject jSONObject5 = jSONObject2;
                JSONObject put2 = new JSONObject().put("event", "connect").put("id", rpcVar.event_id).put("payload", new JSONObject().put("items", jSONArray3).put("device", new JSONObject().put("platform", "android").put("appName", "telegram").put("appVersion", z31.c).put("maxProtocolVersion", 2).put("features", new JSONArray().put(new JSONObject().put("name", "SendTransaction").put("maxMessages", q28.d4)).put(new JSONObject().put("name", "SignMessage").put("maxMessages", q28.d4)).put(new JSONObject().put("name", "SignData").put("types", new JSONArray().put("text").put("binary").put("cell"))))));
                if (str3 != null) {
                    put2.put("response", new JSONObject().put("error", new JSONObject().put("code", 400).put("message", "Embedded request is not supported")));
                }
                JSONObject jSONObject6 = WalletEngine2.tonConnectCrypto(qe5Var, tonconnectsession, str, bArr, new JSONObject().put("encrypt", put2));
                jSONObject6.put("challengeAnswer", jSONObject5.getString("challengeAnswer"));
                jqa jqaVar = new jqa(jSONObject6);
                jqaVar.e = gfcVar;
                return jqaVar;
            }
            JSONObject jSONObject7 = jSONArray2.getJSONObject(i3);
            int i5 = i3;
            if (!hashSet.add(jSONObject7.getString("name"))) {
                no6.j("Duplicate connect item");
                return null;
            }
            if ("ton_addr".equals(jSONObject7.getString("name")) && jSONObject7.has("network") && !"-239".equals(jSONObject7.getString("network"))) {
                no6.j("Requested network does not match the wallet network");
                return null;
            }
            if ("ton_proof".equals(jSONObject7.getString("name"))) {
                if (str2.replaceFirst("\\.$", "").equals("telegram.org")) {
                    no6.j("The telegram.org proof domain is reserved for wallet import");
                    return null;
                }
                jSONObject7.getString("payload");
            }
            i3 = i5 + 1;
        }
    }

    public static jqa t(qe5 qe5Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, long j) {
        if (j < 0 || tonconnectsession.client_id == null) {
            no6.j("Invalid disconnect session or event ID");
            return null;
        }
        return new jqa(WalletEngine2.tonConnectCrypto(qe5Var, tonconnectsession, str, bArr, new JSONObject().put("encrypt", new JSONObject().put("event", "disconnect").put("id", j).put("payload", new JSONObject()))));
    }

    public static TextView v(Context context, CharSequence charSequence, int i, bqd bqdVar) {
        TextView textView = new TextView(context);
        textView.setText(charSequence);
        textView.setTextSize(1, i);
        hrd.X(textView, fqd.A6, bqdVar);
        textView.setGravity(17);
        return textView;
    }

    public static boolean w(qg5 qg5Var) {
        if (qg5Var != null) {
            try {
                JSONArray jSONArray = p4h.c(qg5Var.a).getJSONArray("items");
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
        no6.j(str.concat(" must be a string"));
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
        StringBuilder p = g09.p("[gram-wallet] TON Connect ", str, ": ");
        p.append(tL_error == null ? "" : uwb.j(new StringBuilder("code="), tL_error.code, " "));
        p.append(str2);
        lk4.d(p.toString());
        return str2;
    }

    public final boolean A(rg5 rg5Var) {
        if (rg5Var.q) {
            return false;
        }
        String str = rg5Var.h;
        c cVar = this.b;
        return Objects.equals(str, cVar.A()) && Arrays.equals(rg5Var.g, cVar.G());
    }

    public final void B(rg5 rg5Var, qe5 qe5Var, ege egeVar) {
        WalletEngine2 walletEngine2 = this.b.b;
        if (walletEngine2 != null) {
            boolean A = A(rg5Var);
            int i = rg5Var.b;
            TL_wallet.tonConnectSession tonconnectsession = rg5Var.a;
            if (A && !i(rg5Var)) {
                String string = wp7.w1(this.a).d4.getString(k(tonconnectsession.id, i).concat(".transfer"), null);
                if (string == null) {
                    walletEngine2.prepareTonConnectTransfer(qe5Var, rg5Var.f, "ton-connect:" + tonconnectsession.id + ":" + i, new ex0((Object) this, (Object) rg5Var, (Object) qe5Var, (Object) egeVar, (byte) 9));
                    return;
                }
                try {
                    JSONObject jSONObject = new JSONObject(string);
                    bjd bjdVar = new bjd();
                    bjdVar.user_id = new TLRPC.TL_inputUserEmpty();
                    bjdVar.data_normal = Base64.decode(jSONObject.getString("boc"), 2);
                    bjdVar.random_id = jSONObject.getLong("randomId");
                    this.f.sendRequestTyped(bjdVar, new oc((byte) 0), new jp1(this, egeVar, rg5Var, qe5Var, bjdVar, (byte) 5));
                    return;
                } catch (Exception e) {
                    egeVar.a(h("restore transfer", e));
                    return;
                }
            }
        }
        y(rg5Var, qe5Var, null, 0, "Wallet unavailable or request expired", egeVar);
    }

    public final void E(long j, int i, JSONObject jSONObject, ege egeVar) {
        mjd mjdVar = new mjd();
        mjdVar.session_id = j;
        mjdVar.msg_id = i;
        mjdVar.trace_id = jSONObject.optString("traceId", null);
        mjdVar.body = Base64.decode(jSONObject.optString("body"), 2);
        this.f.sendRequestTyped(mjdVar, new oc((byte) 0), new hi(this, egeVar, jSONObject, j, i));
    }

    public final boolean c(qg5 qg5Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr) {
        TL_wallet.tonConnectManifest tonconnectmanifest;
        TL_wallet.tonConnectSession tonconnectsession2 = qg5Var.e;
        if (tonconnectsession2.closed || tonconnectsession2.closing || tonconnectsession2.manifest_error != null || (tonconnectmanifest = tonconnectsession2.manifest) == null || !Objects.equals(tonconnectmanifest.url, tonconnectsession.manifest.url) || !Objects.equals(qg5Var.e.manifest.name, tonconnectsession.manifest.name)) {
            return false;
        }
        TLRPC.WebDocument webDocument = qg5Var.e.manifest.icon;
        TLRPC.WebDocument webDocument2 = tonconnectsession.manifest.icon;
        if ((webDocument != webDocument2 && (webDocument == null || webDocument2 == null || !Objects.equals(webDocument.url, webDocument2.url))) || !Arrays.equals(qg5Var.e.nonce, tonconnectsession.nonce)) {
            return false;
        }
        c cVar = this.b;
        return str.equals(cVar.A()) && Arrays.equals(bArr, cVar.G());
    }

    public final void d(int i, long j, ege egeVar) {
        long j2 = i;
        wp7.w1(this.a).d4.edit().remove(k(j, j2)).remove(k(j, j2).concat(".transfer")).apply();
        rg5 rg5Var = this.g;
        if (rg5Var != null && rg5Var.a.id == j && rg5Var.b == i) {
            rg5Var.n = true;
        }
        egeVar.a(null);
    }

    public final void e(rg5 rg5Var, boolean z, ege egeVar) {
        boolean z2 = rg5Var.m;
        TL_wallet.tonConnectSession tonconnectsession = rg5Var.a;
        if (z2) {
            return;
        }
        if (rg5Var.n || i(rg5Var) || !A(rg5Var) || !(z || rg5Var.l >= 0 || "disconnect".equals(rg5Var.e) || rg5Var.p)) {
            egeVar.a("Request expired, was processed, or the wallet changed");
            return;
        }
        rg5Var.m = true;
        ho7 ho7Var = new ho7(this, rg5Var, egeVar, (byte) 25);
        String string = wp7.w1(this.a).d4.getString(k(tonconnectsession.id, rg5Var.b), null);
        if (string == null) {
            this.b.H(true, false, false, new be5(this, ho7Var, rg5Var, z, (byte) 1));
            return;
        }
        try {
            try {
                E(tonconnectsession.id, rg5Var.b, new JSONObject(string), ho7Var);
            } catch (Exception e) {
                e = e;
                ho7Var = ho7Var;
                ho7Var.a(h("restore response", e));
            }
        } catch (Exception e2) {
            e = e2;
        }
    }

    public final boolean i(rg5 rg5Var) {
        long currentTime = this.f.getCurrentTime();
        if (rg5Var.c <= currentTime) {
            return true;
        }
        tg5 tg5Var = rg5Var.f;
        if (tg5Var == null) {
            return false;
        }
        long j = tg5Var.a;
        return j != 0 && j <= currentTime;
    }

    public final /* synthetic */ void l(TL_wallet.tonConnectSession tonconnectsession, String str, y92 y92Var) {
        if (this.c.remove(Long.valueOf(tonconnectsession.id))) {
            if (str == null) {
                Collection.-EL.removeIf(this.d, new wf5(tonconnectsession, (byte) 1));
                this.b.Z();
            }
            y92Var.a(str);
        }
    }

    public final void o(int i, long j) {
        rg5 rg5Var = this.g;
        if (rg5Var == null || rg5Var.a.id != j || rg5Var.b != i || rg5Var.m) {
            return;
        }
        rg5Var.n = true;
        Runnable runnable = rg5Var.r;
        if (runnable != null) {
            runnable.run();
        }
    }

    public final void p(TL_wallet.tonConnectSession tonconnectsession) {
        TL_wallet.tonConnectManifest tonconnectmanifest;
        TL_wallet.tonConnectManifest tonconnectmanifest2;
        TLRPC.WebDocument webDocument;
        TLRPC.WebDocument webDocument2;
        wf5 wf5Var = new wf5(tonconnectsession, (byte) 0);
        ArrayList arrayList = this.d;
        Collection.-EL.removeIf(arrayList, wf5Var);
        if (!tonconnectsession.closed) {
            arrayList.add(tonconnectsession);
        }
        rg5 rg5Var = this.g;
        if (rg5Var != null) {
            TL_wallet.tonConnectSession tonconnectsession2 = rg5Var.a;
            if (tonconnectsession2.id == tonconnectsession.id && (tonconnectsession.closed || tonconnectsession.closing || !Objects.equals(tonconnectsession.client_id, tonconnectsession2.client_id) || !Arrays.equals(tonconnectsession.nonce, tonconnectsession2.nonce) || (tonconnectmanifest = tonconnectsession.manifest) == null || (tonconnectmanifest2 = tonconnectsession2.manifest) == null || !Objects.equals(tonconnectmanifest.url, tonconnectmanifest2.url) || !Objects.equals(tonconnectsession.manifest.name, tonconnectsession2.manifest.name) || ((webDocument = tonconnectsession.manifest.icon) != (webDocument2 = tonconnectsession2.manifest.icon) && (webDocument == null || webDocument2 == null || !Objects.equals(webDocument.url, webDocument2.url))))) {
                rg5Var.q = true;
                o(rg5Var.b, tonconnectsession.id);
            }
        }
        q28.f(this.a).k(q28.i4, this.b, tonconnectsession);
    }

    public final void u(rg5 rg5Var) {
        rg5Var.r = null;
        if (rg5Var.m || this.g != rg5Var) {
            return;
        }
        this.g = null;
    }

    public final void y(rg5 rg5Var, qe5 qe5Var, Object obj, int i, String str, ege egeVar) {
        Utilities.e.b(new pv((Object) this, (Object) rg5Var, i, obj, (Object) str, (Object) qe5Var, (Object) egeVar, (byte) 6));
    }
}
