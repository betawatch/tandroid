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
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class aa5 {
    public final int a;
    public final c b;
    public final HashSet c = new HashSet();
    public final ArrayList d = new ArrayList();
    public int e;
    public final ConnectionsManager f;
    public x95 g;
    public boolean h;

    public aa5(c cVar) {
        this.e = -1;
        int i = cVar.a;
        this.a = i;
        this.b = cVar;
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
        this.f = connectionsManager;
        if (this.e >= 0) {
            return;
        }
        this.e = connectionsManager.sendRequestTyped(new e9e((byte) 17), new mc((byte) 0), new tw4((Object) this, (byte) 8));
    }

    public static String C(String str) {
        if (TextUtils.isEmpty(str)) {
            return rf6.M0(2131742295, null);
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
    /* JADX WARN: Type inference failed for: r2v28, types: [c95, ss7] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ep7 D(Context context, final int i, final w95 w95Var, final r8d r8dVar, final wue wueVar, final o95 o95Var, final Runnable runnable) {
        ocd ocdVar;
        boolean z;
        v7c[] v7cVarArr;
        String L0;
        String M0;
        i0g i0gVar;
        boolean isAttachedToWindow;
        int i2;
        TextView textView;
        c cVar;
        final c F = c.F(i);
        boolean z2 = r8dVar != null;
        final u1d u1dVar = z2 ? null : w95Var.e;
        v7c[] v7cVarArr2 = {null};
        LinearLayout j = dd8.j(context, 1);
        FrameLayout frameLayout = new FrameLayout(context);
        final ImageView m = of4.m(context, R.drawable.ic_ab_close);
        m.setScaleType(ImageView.ScaleType.CENTER);
        int i3 = ave.c6;
        rq9 d0 = ave.d0(ave.u0(i3, wueVar), 1, -1);
        xve M = bwe.M(i3);
        m.setBackground(d0);
        bwe.j(m, d0, null, M, wueVar);
        int i4 = ave.A6;
        bwe.s(m, i4, wueVar, PorterDuff.Mode.SRC_IN);
        u8i.a(m);
        frameLayout.addView(m, g2i.d(48, 48.0f, 51, 4.0f, 0.0f, 0.0f, 0.0f));
        wf0 wf0Var = new wf0(context);
        wf0Var.setRoundRadius(pm.M(38.0f));
        if (z2) {
            nd0 nd0Var = new nd0((wue) null);
            nd0Var.p(r8dVar.bot);
            wf0Var.g(r8dVar.bot, nd0Var);
        } else {
            r1d r1dVar = u1dVar.manifest;
            if (r1dVar != null && (ocdVar = r1dVar.icon) != null) {
                z = z2;
                v7cVarArr = v7cVarArr2;
                wf0Var.q(tq5.p(o6g.c(ocdVar)), "76_76", null, u1dVar.manifest);
                frameLayout.addView(wf0Var, g2i.d(76, 76.0f, 49, 0.0f, 32.0f, 0.0f, 0.0f));
                j.addView(frameLayout, g2i.o(-1, -2));
                TextView textView2 = new TextView(context);
                textView2.setTypeface(pm.o());
                textView2.setTextSize(1, 20.0f);
                textView2.setGravity(17);
                if (z) {
                    r1d r1dVar2 = u1dVar.manifest;
                    if (r1dVar2 != null) {
                        textView2.setText(rf6.V(null, null, 2131742566, r1dVar2.name));
                    } else {
                        textView2.setText(rf6.M0(2131742565, null));
                    }
                } else {
                    textView2.setText(rf6.V(null, null, 2131742566, iif.r(r8dVar.bot)));
                }
                bwe.X(textView2, i4, wueVar);
                j.addView(textView2, g2i.t(-2, -2, 49, 36, 16, 36, 0));
                L0 = !z ? r8dVar.domain : pm.L0(w95Var.b, false);
                if (!TextUtils.isEmpty(L0)) {
                    j.addView(g(context, L0, wueVar), g2i.t(-2, -2, 49, 36, 6, 36, 0));
                }
                TextView textView3 = new TextView(context);
                textView3.setTextSize(1, 14.0f);
                textView3.setGravity(17);
                if (!z) {
                    F.g.getClass();
                    if (!w(w95Var)) {
                        M0 = rf6.M0(2131742569, null);
                        textView3.setText(M0);
                        bwe.X(textView3, i4, wueVar);
                        j.addView(textView3, g2i.t(-2, -2, 49, 36, 16, 36, 28));
                        FrameLayout frameLayout2 = new FrameLayout(context);
                        j.addView(frameLayout2, g2i.k(0.0f, -12.0f, 0.0f, -12.0f, -1, -2));
                        i0gVar = new i0g(context, R.drawable.wallet_card_qr, 46);
                        i0gVar.m(F);
                        isAttachedToWindow = i0gVar.isAttachedToWindow();
                        i2 = ws7.i4;
                        if (isAttachedToWindow || (cVar = i0gVar.e0) == null) {
                            textView = textView3;
                        } else {
                            textView = textView3;
                            int i5 = i0gVar.d0;
                            if (i5 != i || cVar != F) {
                                ws7.f(i5).n(i0gVar, i2);
                            }
                        }
                        i0gVar.d0 = i;
                        i0gVar.e0 = F;
                        if (i0gVar.isAttachedToWindow() && i0gVar.e0 != null) {
                            ws7.f(i).b(i0gVar, i2);
                        }
                        frameLayout2.addView(i0gVar);
                        TextView textView4 = new TextView(context);
                        textView4.setTextSize(1, 14.0f);
                        dd8.o(textView4, 17, null, 2131742568);
                        bwe.X(textView4, ave.t6, wueVar);
                        j.addView(textView4, g2i.t(-2, -2, 49, 36, 16, 36, 28));
                        LinearLayout linearLayout = new LinearLayout(context);
                        linearLayout.setOrientation(0);
                        linearLayout.setPadding(pm.M(16.0f), 0, pm.M(16.0f), 0);
                        j.addView(linearLayout, g2i.k(0.0f, 0.0f, 0.0f, 16.0f, -1, -2));
                        final k61 k61Var = new k61(wueVar, context, true);
                        k61Var.setRoundRadius(24);
                        k61Var.e();
                        k61Var.setText(rf6.M0(2131742586, null));
                        linearLayout.addView(k61Var, g2i.m(1.0f, 0, 44, 0, 6, 0));
                        final k61 i6 = loa.i(24, wueVar, context, true);
                        i6.setText(rf6.M0(2131742570, null));
                        linearLayout.addView(i6, g2i.m(1.0f, 0, 44, 6, 0, 0));
                        final ep7 ep7Var = new ep7(context, j, wueVar);
                        ep7Var.A0 = new u95(i6, (byte) 0);
                        final boolean z3 = z;
                        final eu6 eu6Var = new eu6(z3, i6, F, u1dVar, w95Var, textView2, wf0Var, textView);
                        final ?? r2 = new ss7() { // from class: c95
                            @Override // ss7
                            public final void didReceivedNotification(int i7, int i8, Object[] objArr) {
                                if (!z3 && objArr.length > 1) {
                                    Object obj = objArr[1];
                                    if (obj instanceof u1d) {
                                        u1d u1dVar2 = (u1d) obj;
                                        if (u1dVar2.id == u1dVar.id) {
                                            w95Var.e = u1dVar2;
                                        }
                                    }
                                }
                                eu6Var.run();
                            }
                        };
                        ws7.f(i).a(r2, i2);
                        eu6Var.run();
                        final boolean[] zArr = {false};
                        final v7c[] v7cVarArr3 = v7cVarArr;
                        ep7Var.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: d95
                            @Override // android.content.DialogInterface.OnDismissListener
                            public final void onDismiss(DialogInterface dialogInterface) {
                                v7c v7cVar;
                                ws7.f(i).n(r2, ws7.i4);
                                boolean[] zArr2 = zArr;
                                if (zArr2[0]) {
                                    return;
                                }
                                zArr2[0] = true;
                                if (!z3 || (v7cVar = v7cVarArr3[0]) == null) {
                                    runnable.run();
                                } else {
                                    o95Var.a(v7cVar);
                                }
                            }
                        });
                        ep7Var.show();
                        m.setOnClickListener(new e95(ep7Var, (byte) 0));
                        k61Var.setOnClickListener(new ug3(i6, ep7Var, (byte) 23));
                        final v7c[] v7cVarArr4 = v7cVarArr;
                        i6.setOnClickListener(new View.OnClickListener() { // from class: f95
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                c cVar2 = F;
                                aa5 aa5Var = cVar2.g;
                                k61 k61Var2 = k61.this;
                                if (k61Var2.U) {
                                    return;
                                }
                                k61Var2.setLoading(true);
                                k61 k61Var3 = k61Var;
                                byte b = 0;
                                k61Var3.setEnabled(false);
                                ImageView imageView = m;
                                imageView.setEnabled(false);
                                o95 o95Var2 = new o95(k61Var2, k61Var3, imageView, ep7Var, wueVar, eu6Var, (byte) 0);
                                if (!z3) {
                                    aa5Var.getClass();
                                    pm.h3(new ih4((Object) aa5Var, (Object) w95Var, (Object) o95Var2, (byte) 19));
                                    return;
                                }
                                String A = cVar2.A();
                                byte[] G = cVar2.G();
                                byte[] bArr = G == null ? null : (byte[]) G.clone();
                                ye2 ye2Var = new ye2((Object) v7cVarArr4, (Object) o95Var2, (byte) 23);
                                aa5Var.getClass();
                                r8d r8dVar2 = r8dVar;
                                if (!r8dVar2.request_wallet || r8dVar2.bot == null || TextUtils.isEmpty(r8dVar2.domain) || !TLObject.hasFlag(r8dVar2.flags, 512) || !TLObject.hasFlag(r8dVar2.flags, 1024) || TextUtils.isEmpty(r8dVar2.tc_client_id) || A == null || bArr == null) {
                                    ye2Var.a(null, "Missing wallet login request data");
                                    return;
                                }
                                try {
                                    JSONArray put = new JSONArray().put(new JSONObject().put("name", "ton_addr")).put(new JSONObject().put("name", "ton_proof").put("payload", "tc-login:" + r8dVar2.bot.id + ":" + r8dVar2.tc_client_id + ":" + r8dVar2.tc_session_id));
                                    hoe hoeVar = new hoe();
                                    hoeVar.dapp_client_id = r8dVar2.tc_client_id;
                                    hoeVar.manifest_url = c50.k(new StringBuilder("https://"), r8dVar2.domain, "/tonconnect-manifest.json");
                                    aa5Var.f.sendRequestTyped(hoeVar, new mc(b), new a95(aa5Var, ye2Var, r8dVar2, A, bArr, put, (byte) 2));
                                } catch (JSONException e) {
                                    ye2Var.a(null, aa5.h("prepare OAuth request", e));
                                }
                            }
                        });
                        return ep7Var;
                    }
                }
                M0 = rf6.M0(2131742567, null);
                textView3.setText(M0);
                bwe.X(textView3, i4, wueVar);
                j.addView(textView3, g2i.t(-2, -2, 49, 36, 16, 36, 28));
                FrameLayout frameLayout22 = new FrameLayout(context);
                j.addView(frameLayout22, g2i.k(0.0f, -12.0f, 0.0f, -12.0f, -1, -2));
                i0gVar = new i0g(context, R.drawable.wallet_card_qr, 46);
                i0gVar.m(F);
                isAttachedToWindow = i0gVar.isAttachedToWindow();
                i2 = ws7.i4;
                if (isAttachedToWindow) {
                }
                textView = textView3;
                i0gVar.d0 = i;
                i0gVar.e0 = F;
                if (i0gVar.isAttachedToWindow()) {
                    ws7.f(i).b(i0gVar, i2);
                }
                frameLayout22.addView(i0gVar);
                TextView textView42 = new TextView(context);
                textView42.setTextSize(1, 14.0f);
                dd8.o(textView42, 17, null, 2131742568);
                bwe.X(textView42, ave.t6, wueVar);
                j.addView(textView42, g2i.t(-2, -2, 49, 36, 16, 36, 28));
                LinearLayout linearLayout2 = new LinearLayout(context);
                linearLayout2.setOrientation(0);
                linearLayout2.setPadding(pm.M(16.0f), 0, pm.M(16.0f), 0);
                j.addView(linearLayout2, g2i.k(0.0f, 0.0f, 0.0f, 16.0f, -1, -2));
                final k61 k61Var2 = new k61(wueVar, context, true);
                k61Var2.setRoundRadius(24);
                k61Var2.e();
                k61Var2.setText(rf6.M0(2131742586, null));
                linearLayout2.addView(k61Var2, g2i.m(1.0f, 0, 44, 0, 6, 0));
                final k61 i62 = loa.i(24, wueVar, context, true);
                i62.setText(rf6.M0(2131742570, null));
                linearLayout2.addView(i62, g2i.m(1.0f, 0, 44, 6, 0, 0));
                final ep7 ep7Var2 = new ep7(context, j, wueVar);
                ep7Var2.A0 = new u95(i62, (byte) 0);
                final boolean z32 = z;
                final eu6 eu6Var2 = new eu6(z32, i62, F, u1dVar, w95Var, textView2, wf0Var, textView);
                final c95 r22 = new ss7() { // from class: c95
                    @Override // ss7
                    public final void didReceivedNotification(int i7, int i8, Object[] objArr) {
                        if (!z32 && objArr.length > 1) {
                            Object obj = objArr[1];
                            if (obj instanceof u1d) {
                                u1d u1dVar2 = (u1d) obj;
                                if (u1dVar2.id == u1dVar.id) {
                                    w95Var.e = u1dVar2;
                                }
                            }
                        }
                        eu6Var2.run();
                    }
                };
                ws7.f(i).a(r22, i2);
                eu6Var2.run();
                final boolean[] zArr2 = {false};
                final v7c[] v7cVarArr32 = v7cVarArr;
                ep7Var2.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: d95
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        v7c v7cVar;
                        ws7.f(i).n(r22, ws7.i4);
                        boolean[] zArr22 = zArr2;
                        if (zArr22[0]) {
                            return;
                        }
                        zArr22[0] = true;
                        if (!z32 || (v7cVar = v7cVarArr32[0]) == null) {
                            runnable.run();
                        } else {
                            o95Var.a(v7cVar);
                        }
                    }
                });
                ep7Var2.show();
                m.setOnClickListener(new e95(ep7Var2, (byte) 0));
                k61Var2.setOnClickListener(new ug3(i62, ep7Var2, (byte) 23));
                final v7c[] v7cVarArr42 = v7cVarArr;
                i62.setOnClickListener(new View.OnClickListener() { // from class: f95
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        c cVar2 = F;
                        aa5 aa5Var = cVar2.g;
                        k61 k61Var22 = k61.this;
                        if (k61Var22.U) {
                            return;
                        }
                        k61Var22.setLoading(true);
                        k61 k61Var3 = k61Var2;
                        byte b = 0;
                        k61Var3.setEnabled(false);
                        ImageView imageView = m;
                        imageView.setEnabled(false);
                        o95 o95Var2 = new o95(k61Var22, k61Var3, imageView, ep7Var2, wueVar, eu6Var2, (byte) 0);
                        if (!z32) {
                            aa5Var.getClass();
                            pm.h3(new ih4((Object) aa5Var, (Object) w95Var, (Object) o95Var2, (byte) 19));
                            return;
                        }
                        String A = cVar2.A();
                        byte[] G = cVar2.G();
                        byte[] bArr = G == null ? null : (byte[]) G.clone();
                        ye2 ye2Var = new ye2((Object) v7cVarArr42, (Object) o95Var2, (byte) 23);
                        aa5Var.getClass();
                        r8d r8dVar2 = r8dVar;
                        if (!r8dVar2.request_wallet || r8dVar2.bot == null || TextUtils.isEmpty(r8dVar2.domain) || !TLObject.hasFlag(r8dVar2.flags, 512) || !TLObject.hasFlag(r8dVar2.flags, 1024) || TextUtils.isEmpty(r8dVar2.tc_client_id) || A == null || bArr == null) {
                            ye2Var.a(null, "Missing wallet login request data");
                            return;
                        }
                        try {
                            JSONArray put = new JSONArray().put(new JSONObject().put("name", "ton_addr")).put(new JSONObject().put("name", "ton_proof").put("payload", "tc-login:" + r8dVar2.bot.id + ":" + r8dVar2.tc_client_id + ":" + r8dVar2.tc_session_id));
                            hoe hoeVar = new hoe();
                            hoeVar.dapp_client_id = r8dVar2.tc_client_id;
                            hoeVar.manifest_url = c50.k(new StringBuilder("https://"), r8dVar2.domain, "/tonconnect-manifest.json");
                            aa5Var.f.sendRequestTyped(hoeVar, new mc(b), new a95(aa5Var, ye2Var, r8dVar2, A, bArr, put, (byte) 2));
                        } catch (JSONException e) {
                            ye2Var.a(null, aa5.h("prepare OAuth request", e));
                        }
                    }
                });
                return ep7Var2;
            }
        }
        z = z2;
        v7cVarArr = v7cVarArr2;
        frameLayout.addView(wf0Var, g2i.d(76, 76.0f, 49, 0.0f, 32.0f, 0.0f, 0.0f));
        j.addView(frameLayout, g2i.o(-1, -2));
        TextView textView22 = new TextView(context);
        textView22.setTypeface(pm.o());
        textView22.setTextSize(1, 20.0f);
        textView22.setGravity(17);
        if (z) {
        }
        bwe.X(textView22, i4, wueVar);
        j.addView(textView22, g2i.t(-2, -2, 49, 36, 16, 36, 0));
        if (!z) {
        }
        if (!TextUtils.isEmpty(L0)) {
        }
        TextView textView32 = new TextView(context);
        textView32.setTextSize(1, 14.0f);
        textView32.setGravity(17);
        if (!z) {
        }
        M0 = rf6.M0(2131742567, null);
        textView32.setText(M0);
        bwe.X(textView32, i4, wueVar);
        j.addView(textView32, g2i.t(-2, -2, 49, 36, 16, 36, 28));
        FrameLayout frameLayout222 = new FrameLayout(context);
        j.addView(frameLayout222, g2i.k(0.0f, -12.0f, 0.0f, -12.0f, -1, -2));
        i0gVar = new i0g(context, R.drawable.wallet_card_qr, 46);
        i0gVar.m(F);
        isAttachedToWindow = i0gVar.isAttachedToWindow();
        i2 = ws7.i4;
        if (isAttachedToWindow) {
        }
        textView = textView32;
        i0gVar.d0 = i;
        i0gVar.e0 = F;
        if (i0gVar.isAttachedToWindow()) {
        }
        frameLayout222.addView(i0gVar);
        TextView textView422 = new TextView(context);
        textView422.setTextSize(1, 14.0f);
        dd8.o(textView422, 17, null, 2131742568);
        bwe.X(textView422, ave.t6, wueVar);
        j.addView(textView422, g2i.t(-2, -2, 49, 36, 16, 36, 28));
        LinearLayout linearLayout22 = new LinearLayout(context);
        linearLayout22.setOrientation(0);
        linearLayout22.setPadding(pm.M(16.0f), 0, pm.M(16.0f), 0);
        j.addView(linearLayout22, g2i.k(0.0f, 0.0f, 0.0f, 16.0f, -1, -2));
        final k61 k61Var22 = new k61(wueVar, context, true);
        k61Var22.setRoundRadius(24);
        k61Var22.e();
        k61Var22.setText(rf6.M0(2131742586, null));
        linearLayout22.addView(k61Var22, g2i.m(1.0f, 0, 44, 0, 6, 0));
        final k61 i622 = loa.i(24, wueVar, context, true);
        i622.setText(rf6.M0(2131742570, null));
        linearLayout22.addView(i622, g2i.m(1.0f, 0, 44, 6, 0, 0));
        final ep7 ep7Var22 = new ep7(context, j, wueVar);
        ep7Var22.A0 = new u95(i622, (byte) 0);
        final boolean z322 = z;
        final eu6 eu6Var22 = new eu6(z322, i622, F, u1dVar, w95Var, textView22, wf0Var, textView);
        final c95 r222 = new ss7() { // from class: c95
            @Override // ss7
            public final void didReceivedNotification(int i7, int i8, Object[] objArr) {
                if (!z322 && objArr.length > 1) {
                    Object obj = objArr[1];
                    if (obj instanceof u1d) {
                        u1d u1dVar2 = (u1d) obj;
                        if (u1dVar2.id == u1dVar.id) {
                            w95Var.e = u1dVar2;
                        }
                    }
                }
                eu6Var22.run();
            }
        };
        ws7.f(i).a(r222, i2);
        eu6Var22.run();
        final boolean[] zArr22 = {false};
        final v7c[] v7cVarArr322 = v7cVarArr;
        ep7Var22.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: d95
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                v7c v7cVar;
                ws7.f(i).n(r222, ws7.i4);
                boolean[] zArr222 = zArr22;
                if (zArr222[0]) {
                    return;
                }
                zArr222[0] = true;
                if (!z322 || (v7cVar = v7cVarArr322[0]) == null) {
                    runnable.run();
                } else {
                    o95Var.a(v7cVar);
                }
            }
        });
        ep7Var22.show();
        m.setOnClickListener(new e95(ep7Var22, (byte) 0));
        k61Var22.setOnClickListener(new ug3(i622, ep7Var22, (byte) 23));
        final v7c[] v7cVarArr422 = v7cVarArr;
        i622.setOnClickListener(new View.OnClickListener() { // from class: f95
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                c cVar2 = F;
                aa5 aa5Var = cVar2.g;
                k61 k61Var222 = k61.this;
                if (k61Var222.U) {
                    return;
                }
                k61Var222.setLoading(true);
                k61 k61Var3 = k61Var22;
                byte b = 0;
                k61Var3.setEnabled(false);
                ImageView imageView = m;
                imageView.setEnabled(false);
                o95 o95Var2 = new o95(k61Var222, k61Var3, imageView, ep7Var22, wueVar, eu6Var22, (byte) 0);
                if (!z322) {
                    aa5Var.getClass();
                    pm.h3(new ih4((Object) aa5Var, (Object) w95Var, (Object) o95Var2, (byte) 19));
                    return;
                }
                String A = cVar2.A();
                byte[] G = cVar2.G();
                byte[] bArr = G == null ? null : (byte[]) G.clone();
                ye2 ye2Var = new ye2((Object) v7cVarArr422, (Object) o95Var2, (byte) 23);
                aa5Var.getClass();
                r8d r8dVar2 = r8dVar;
                if (!r8dVar2.request_wallet || r8dVar2.bot == null || TextUtils.isEmpty(r8dVar2.domain) || !TLObject.hasFlag(r8dVar2.flags, 512) || !TLObject.hasFlag(r8dVar2.flags, 1024) || TextUtils.isEmpty(r8dVar2.tc_client_id) || A == null || bArr == null) {
                    ye2Var.a(null, "Missing wallet login request data");
                    return;
                }
                try {
                    JSONArray put = new JSONArray().put(new JSONObject().put("name", "ton_addr")).put(new JSONObject().put("name", "ton_proof").put("payload", "tc-login:" + r8dVar2.bot.id + ":" + r8dVar2.tc_client_id + ":" + r8dVar2.tc_session_id));
                    hoe hoeVar = new hoe();
                    hoeVar.dapp_client_id = r8dVar2.tc_client_id;
                    hoeVar.manifest_url = c50.k(new StringBuilder("https://"), r8dVar2.domain, "/tonconnect-manifest.json");
                    aa5Var.f.sendRequestTyped(hoeVar, new mc(b), new a95(aa5Var, ye2Var, r8dVar2, A, bArr, put, (byte) 2));
                } catch (JSONException e) {
                    ye2Var.a(null, aa5.h("prepare OAuth request", e));
                }
            }
        });
        return ep7Var22;
    }

    public static LinearLayout F(Context context, String str, wue wueVar) {
        LinearLayout j = dd8.j(context, 1);
        int M = pm.M(16.0f);
        int i = ave.X5;
        ShapeDrawable Z = ave.Z(M, ave.u0(i, wueVar));
        xve M2 = bwe.M(i);
        j.setBackground(Z);
        bwe.j(j, Z, M2, null, wueVar);
        xi5 xi5Var = new xi5(context, wueVar);
        xi5Var.setText(str);
        j.addView(xi5Var, g2i.o(-1, -2));
        return j;
    }

    public static void G(String str, JSONObject jSONObject) {
        H(str, jSONObject);
        switch (x(TeXSymbolParser.TYPE_ATTR, jSONObject)) {
            case "binary":
                String x = x("bytes", jSONObject);
                if (!x.matches("[A-Za-z0-9+/]*={0,2}") || !Base64.encodeToString(Base64.decode(x, 2), 2).replace("=", "").equals(x.replace("=", ""))) {
                    qf6.j("Invalid base64 data");
                    break;
                }
                break;
            case "cell":
                x("schema", jSONObject);
                if (!WalletEngine2.isValidCellBoc(x("cell", jSONObject))) {
                    qf6.j("Invalid data cell");
                    break;
                }
                break;
            case "text":
                x("text", jSONObject);
                break;
            default:
                qf6.j("Unknown signing data type");
                break;
        }
    }

    public static void H(String str, JSONObject jSONObject) {
        if (jSONObject.has("network") && !"-239".equals(x("network", jSONObject))) {
            qf6.j("Wrong network");
        } else {
            if (!jSONObject.has("from") || WalletEngine2.sameTonConnectAddress(x("from", jSONObject), str)) {
                return;
            }
            qf6.j("Wrong signer");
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
            qf6.j("Invalid or expired transaction");
            return;
        }
        if (jSONObject.has("items")) {
            qf6.j("Structured transactions are not supported");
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
            y95 y95Var = new y95(jSONArray.getJSONObject(i2));
            long j2 = y95Var.e;
            long j3 = j + j2;
            if (!((j2 ^ j) < 0) && !((j ^ j3) >= 0)) {
                throw new ArithmeticException();
            }
            arrayList.add(y95Var);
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
        fn2 fn2Var = new fn2(R.drawable.wallet_gram_small, 2);
        fn2Var.d = false;
        fn2Var.c(pm.M(16.0f));
        spannableStringBuilder.setSpan(fn2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    public static LinearLayout b(Context context, CharSequence charSequence, CharSequence charSequence2, SpannableStringBuilder spannableStringBuilder, String str, wue wueVar) {
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setPadding(pm.M(12.0f), pm.M(5.0f), pm.M(12.0f), pm.M(5.0f));
        ImageView imageView = new ImageView(context);
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TL_BR, new int[]{-14899731, -15431455});
        gradientDrawable.setShape(1);
        imageView.setBackground(gradientDrawable);
        imageView.setImageResource(R.drawable.mini_gram_24);
        imageView.setPadding(pm.M(7.0f), pm.M(7.0f), pm.M(7.0f), pm.M(7.0f));
        linearLayout.addView(imageView, g2i.q(46, 46, 0.0f, 16, 0, 0, 12, 0));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(48);
        TextView textView = new TextView(context);
        qp8.w(textView, 1, 16.0f);
        int i = ave.A6;
        bwe.X(textView, i, wueVar);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        textView.setText(charSequence);
        LinearLayout.LayoutParams o = g2i.o(-1, -2);
        o.weight = 0.0f;
        linearLayout2.addView(textView, o);
        if (!TextUtils.isEmpty(charSequence2)) {
            TextView k = dd8.k(context, 1, 14.0f);
            bwe.X(k, ave.t6, wueVar);
            k.setSingleLine(true);
            k.setEllipsize(TextUtils.TruncateAt.END);
            k.setText(charSequence2);
            linearLayout2.addView(k, g2i.k(0.0f, 3.0f, 0.0f, 0.0f, -1, -2));
        }
        if (!TextUtils.isEmpty(str)) {
            TextView textView2 = new TextView(context);
            c77 c77Var = new c77(0, false, false, null);
            c77Var.x = false;
            c77Var.w = Integer.valueOf(ave.u0(ave.Sl, wueVar));
            textView2.setBackground(c77Var);
            textView2.setPadding(pm.M(19.0f), pm.M(9.0f), pm.M(15.0f), pm.M(8.0f));
            textView2.setTextSize(1, 15.0f);
            bwe.X(textView2, i, wueVar);
            textView2.setMaxLines(2);
            textView2.setText(str);
            linearLayout2.addView(textView2, g2i.k(0.0f, 6.0f, 0.0f, 0.0f, -2, -2));
        }
        linearLayout.addView(linearLayout2, g2i.p(0, -2, 1.0f, 16));
        if (!TextUtils.isEmpty(spannableStringBuilder)) {
            TextView textView3 = new TextView(context);
            textView3.setTypeface(pm.o());
            textView3.setTextSize(1, 14.0f);
            textView3.setGravity(21);
            textView3.setText(spannableStringBuilder);
            if (spannableStringBuilder.toString().startsWith("+")) {
                i = ave.dk;
            }
            bwe.X(textView3, i, wueVar);
            linearLayout.addView(textView3, g2i.q(-2, -2, 0.0f, 16, 8, 0, 0, 0));
        }
        return linearLayout;
    }

    public static JSONObject f(v75 v75Var, u1d u1dVar, String str, byte[] bArr, byte[] bArr2, int i) {
        if (u1dVar.client_id == null) {
            qf6.j("Missing registered session key");
            return null;
        }
        JSONObject c = l8i.c(WalletEngine2.tonConnectCrypto(v75Var, u1dVar, str, bArr, new JSONObject().put("decrypt", Base64.encodeToString(bArr2, 2))).getString("plaintext"));
        Object obj = c.get("id");
        if (!(obj instanceof String) || !((String) obj).matches("[\\x20-\\x7e]{1,100}")) {
            qf6.j("Request ID must contain 1–100 printable ASCII characters");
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
                JSONObject c2 = l8i.c(jSONArray.getString(0));
                I(c2, str, i);
                c.put("transaction", c2);
            } else if (!"signData".equals(string)) {
                c.put("errorCode", 400).put("errorMessage", "Method is not supported");
            } else {
                if (jSONArray.length() != 1 || !(jSONArray.get(0) instanceof String)) {
                    throw new IllegalArgumentException("Expected one JSON data parameter");
                }
                JSONObject c3 = l8i.c(jSONArray.getString(0));
                G(str, c3);
                c.put("data", c3);
            }
        } catch (Exception e) {
            c.put("errorCode", 1).put("errorMessage", e.getMessage());
        }
        if (u1dVar.closed || u1dVar.closing || u1dVar.pending || u1dVar.manifest == null) {
            c.put("errorCode", 100).put("errorMessage", "Unknown app");
        }
        return c;
    }

    public static TextView g(Context context, String str, wue wueVar) {
        TextView textView = new TextView(context);
        qp8.w(textView, 1, 14.0f);
        bwe.X(textView, ave.xi, wueVar);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) str);
        textView.setText(spannableStringBuilder);
        return textView;
    }

    public static String h(String str, Exception exc) {
        qe4.e("[gram-wallet] TON Connect ".concat(str), exc);
        String message = exc.getMessage();
        return (message == null || message.isEmpty()) ? exc.getClass().getSimpleName() : message;
    }

    public static SpannableStringBuilder j(long j) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        SpannableString spannableString = new SpannableString("GRAM");
        spannableString.setSpan(new fn2(R.drawable.wallet_gram_large, 0), 0, spannableString.length(), 33);
        spannableStringBuilder.append((CharSequence) spannableString).append((CharSequence) " ");
        spannableStringBuilder.append((CharSequence) c.u(-j, true)).append((CharSequence) " ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) rf6.M0(2131749175, null));
        spannableStringBuilder.setSpan(new ForegroundColorSpan(-9577217), length, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    public static String k(long j, long j2) {
        StringBuilder o = qp8.o(j, "tonconnect_reply.", ".");
        o.append(j2);
        return o.toString();
    }

    public static void m(String str, String str2) {
        if (str2 != null) {
            qe4.d("[gram-wallet] TON Connect " + str + ": " + str2);
        }
    }

    public static String n(String str) {
        URI create = URI.create(str);
        if ("https".equalsIgnoreCase(create.getScheme()) && create.getHost() != null) {
            return create.getHost().toLowerCase(Locale.ROOT);
        }
        qf6.j("Manifest URL must use HTTPS and include a host");
        return null;
    }

    public static void q(Context context, int i, long j, int i2, wue wueVar, j96 j96Var) {
        c F = c.F(i);
        aa5 aa5Var = F.g;
        g95 g95Var = new g95(context, i, F, wueVar, j96Var);
        if (aa5Var.h || aa5Var.g != null) {
            g95Var.a(null, "A TON Connect request is already open");
            return;
        }
        String string = gg7.w1(aa5Var.a).d4.getString(k(j, i2), null);
        if (string == null) {
            aa5Var.h = true;
            aa5Var.b.H0(new bb7((Object) aa5Var, j, (Object) g95Var, i2, (byte) 6));
            return;
        }
        aa5Var.h = true;
        i75 i75Var = new i75((Object) aa5Var, (Object) g95Var, (byte) 5);
        try {
            aa5Var.E(j, i2, new JSONObject(string), i75Var);
        } catch (Exception e) {
            i75Var.a(h("restore response", e));
        }
    }

    public static r7g r(v75 v75Var, u1d u1dVar, String str, byte[] bArr, String str2, String str3, String str4, evd evdVar, int i) {
        JSONObject c = l8i.c(str2);
        if (!str3.equals(c.getString("manifestUrl"))) {
            qf6.j("Manifest URL changed");
            return null;
        }
        String n = n(str3);
        r1d r1dVar = u1dVar.manifest;
        if (r1dVar != null && n.equals(n(r1dVar.url))) {
            return s(v75Var, u1dVar, str, bArr, c.getJSONArray("items"), n, str4, evdVar, i);
        }
        qf6.j("Manifest domain does not match the connection request");
        return null;
    }

    public static r7g s(v75 v75Var, u1d u1dVar, String str, byte[] bArr, JSONArray jSONArray, String str2, String str3, evd evdVar, int i) {
        JSONObject jSONObject;
        String str4;
        int i2;
        String str5;
        String str6;
        v75 v75Var2 = v75Var;
        JSONArray jSONArray2 = jSONArray;
        if (jSONArray2.length() == 0) {
            qf6.j("Empty connect request");
            return null;
        }
        String str7 = "account";
        JSONObject put = new JSONObject().put("account", evdVar != null);
        HashSet hashSet = new HashSet();
        int i3 = 0;
        while (true) {
            String str8 = "ton_proof";
            ybd ybdVar = null;
            String str9 = "ton_addr";
            if (i3 >= jSONArray2.length()) {
                if (!hashSet.contains("ton_addr")) {
                    qf6.j("Missing ton_addr item");
                    return null;
                }
                if (evdVar != null) {
                    put.put("challenge", Base64.encodeToString(evdVar.challenge, 2));
                }
                JSONObject jSONObject2 = WalletEngine2.tonConnectCrypto(v75Var2, u1dVar, str, bArr, put);
                if (evdVar == null) {
                    return new r7g(jSONObject2);
                }
                if (evdVar.event_id < 0) {
                    qf6.j("Invalid connect event ID");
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
                        JSONObject jSONObject4 = WalletEngine2.tonConnectCrypto(v75Var2, u1dVar, str, bArr, new JSONObject().put("proofDomain", str2).put("proofPayload", string2).put("timestamp", i));
                        str5 = str7;
                        ybd ybdVar2 = new ybd();
                        ybdVar2.timestamp = i;
                        str6 = str8;
                        jSONObject = jSONObject2;
                        ybdVar2.signature = Base64.decode(jSONObject4.getString("signature"), 2);
                        jSONArray3.put(new JSONObject().put("name", string).put("proof", new JSONObject().put("timestamp", i).put("domain", new JSONObject().put("lengthBytes", str2.getBytes(StandardCharsets.UTF_8).length).put("value", str2)).put("payload", string2).put("signature", jSONObject4.getString("signature"))));
                        ybdVar = ybdVar2;
                    } else {
                        jSONObject = jSONObject2;
                        str4 = str9;
                        i2 = i4;
                        str5 = str7;
                        str6 = str8;
                        jSONArray3.put(new JSONObject().put("name", string).put("error", new JSONObject().put("code", 400).put("message", "Method is not supported")));
                    }
                    i4 = i2 + 1;
                    v75Var2 = v75Var;
                    jSONArray2 = jSONArray;
                    str9 = str4;
                    str7 = str5;
                    str8 = str6;
                    jSONObject2 = jSONObject;
                }
                JSONObject jSONObject5 = jSONObject2;
                JSONObject put2 = new JSONObject().put("event", "connect").put("id", evdVar.event_id).put("payload", new JSONObject().put("items", jSONArray3).put("device", new JSONObject().put("platform", "android").put("appName", "telegram").put("appVersion", n21.c).put("maxProtocolVersion", 2).put("features", new JSONArray().put(new JSONObject().put("name", "SendTransaction").put("maxMessages", ws7.d4)).put(new JSONObject().put("name", "SignMessage").put("maxMessages", ws7.d4)).put(new JSONObject().put("name", "SignData").put("types", new JSONArray().put("text").put("binary").put("cell"))))));
                if (str3 != null) {
                    put2.put("response", new JSONObject().put("error", new JSONObject().put("code", 400).put("message", "Embedded request is not supported")));
                }
                JSONObject jSONObject6 = WalletEngine2.tonConnectCrypto(v75Var, u1dVar, str, bArr, new JSONObject().put("encrypt", put2));
                jSONObject6.put("challengeAnswer", jSONObject5.getString("challengeAnswer"));
                r7g r7gVar = new r7g(jSONObject6);
                r7gVar.d = ybdVar;
                return r7gVar;
            }
            JSONObject jSONObject7 = jSONArray2.getJSONObject(i3);
            int i5 = i3;
            if (!hashSet.add(jSONObject7.getString("name"))) {
                qf6.j("Duplicate connect item");
                return null;
            }
            if ("ton_addr".equals(jSONObject7.getString("name")) && jSONObject7.has("network") && !"-239".equals(jSONObject7.getString("network"))) {
                qf6.j("Requested network does not match the wallet network");
                return null;
            }
            if ("ton_proof".equals(jSONObject7.getString("name"))) {
                if (str2.replaceFirst("\\.$", "").equals("telegram.org")) {
                    qf6.j("The telegram.org proof domain is reserved for wallet import");
                    return null;
                }
                jSONObject7.getString("payload");
            }
            i3 = i5 + 1;
        }
    }

    public static r7g t(v75 v75Var, u1d u1dVar, String str, byte[] bArr, long j) {
        if (j < 0 || u1dVar.client_id == null) {
            qf6.j("Invalid disconnect session or event ID");
            return null;
        }
        return new r7g(WalletEngine2.tonConnectCrypto(v75Var, u1dVar, str, bArr, new JSONObject().put("encrypt", new JSONObject().put("event", "disconnect").put("id", j).put("payload", new JSONObject()))));
    }

    public static TextView v(Context context, CharSequence charSequence, int i, wue wueVar) {
        TextView textView = new TextView(context);
        textView.setText(charSequence);
        textView.setTextSize(1, i);
        bwe.X(textView, ave.A6, wueVar);
        textView.setGravity(17);
        return textView;
    }

    public static boolean w(w95 w95Var) {
        if (w95Var != null) {
            try {
                JSONArray jSONArray = l8i.c(w95Var.a).getJSONArray("items");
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
        qf6.j(str.concat(" must be a string"));
        return null;
    }

    public static String z(jxb jxbVar, String str) {
        String str2;
        if (jxbVar == null) {
            str2 = str.concat(" returned an empty or unsuccessful response");
        } else {
            str2 = jxbVar.text;
            if (str2 == null) {
                str2 = "RPC error " + jxbVar.code;
            }
        }
        StringBuilder p = qp8.p("[gram-wallet] TON Connect ", str, ": ");
        p.append(jxbVar == null ? "" : loa.l(new StringBuilder("code="), jxbVar.code, " "));
        p.append(str2);
        qe4.d(p.toString());
        return str2;
    }

    public final boolean A(x95 x95Var) {
        if (x95Var.q) {
            return false;
        }
        String str = x95Var.h;
        c cVar = this.b;
        return Objects.equals(str, cVar.A()) && Arrays.equals(x95Var.g, cVar.G());
    }

    public final void B(x95 x95Var, v75 v75Var, yjf yjfVar) {
        WalletEngine2 walletEngine2 = this.b.b;
        if (walletEngine2 != null) {
            boolean A = A(x95Var);
            int i = x95Var.b;
            u1d u1dVar = x95Var.a;
            if (A && !i(x95Var)) {
                String string = gg7.w1(this.a).d4.getString(k(u1dVar.id, i).concat(".transfer"), null);
                if (string == null) {
                    walletEngine2.prepareTonConnectTransfer(v75Var, x95Var.f, "ton-connect:" + u1dVar.id + ":" + i, new tv0((Object) this, (Object) x95Var, (Object) v75Var, (Object) yjfVar, (byte) 9));
                    return;
                }
                try {
                    JSONObject jSONObject = new JSONObject(string);
                    coe coeVar = new coe();
                    coeVar.user_id = new y7c();
                    coeVar.data_normal = Base64.decode(jSONObject.getString("boc"), 2);
                    coeVar.random_id = jSONObject.getLong("randomId");
                    this.f.sendRequestTyped(coeVar, new mc((byte) 0), new bn1(this, yjfVar, x95Var, v75Var, coeVar, (byte) 5));
                    return;
                } catch (Exception e) {
                    yjfVar.a(h("restore transfer", e));
                    return;
                }
            }
        }
        y(x95Var, v75Var, null, 0, "Wallet unavailable or request expired", yjfVar);
    }

    public final void E(long j, int i, JSONObject jSONObject, yjf yjfVar) {
        moe moeVar = new moe();
        moeVar.session_id = j;
        moeVar.msg_id = i;
        moeVar.trace_id = jSONObject.optString("traceId", null);
        moeVar.body = Base64.decode(jSONObject.optString("body"), 2);
        this.f.sendRequestTyped(moeVar, new mc((byte) 0), new ii(this, yjfVar, jSONObject, j, i));
    }

    public final boolean c(w95 w95Var, u1d u1dVar, String str, byte[] bArr) {
        r1d r1dVar;
        u1d u1dVar2 = w95Var.e;
        if (u1dVar2.closed || u1dVar2.closing || u1dVar2.manifest_error != null || (r1dVar = u1dVar2.manifest) == null || !Objects.equals(r1dVar.url, u1dVar.manifest.url) || !Objects.equals(w95Var.e.manifest.name, u1dVar.manifest.name)) {
            return false;
        }
        ocd ocdVar = w95Var.e.manifest.icon;
        ocd ocdVar2 = u1dVar.manifest.icon;
        if ((ocdVar != ocdVar2 && (ocdVar == null || ocdVar2 == null || !Objects.equals(ocdVar.url, ocdVar2.url))) || !Arrays.equals(w95Var.e.nonce, u1dVar.nonce)) {
            return false;
        }
        c cVar = this.b;
        return str.equals(cVar.A()) && Arrays.equals(bArr, cVar.G());
    }

    public final void d(int i, long j, yjf yjfVar) {
        long j2 = i;
        gg7.w1(this.a).d4.edit().remove(k(j, j2)).remove(k(j, j2).concat(".transfer")).apply();
        x95 x95Var = this.g;
        if (x95Var != null && x95Var.a.id == j && x95Var.b == i) {
            x95Var.n = true;
        }
        yjfVar.a(null);
    }

    public final void e(x95 x95Var, boolean z, yjf yjfVar) {
        boolean z2 = x95Var.m;
        u1d u1dVar = x95Var.a;
        if (z2) {
            return;
        }
        if (x95Var.n || i(x95Var) || !A(x95Var) || !(z || x95Var.l >= 0 || "disconnect".equals(x95Var.e) || x95Var.p)) {
            yjfVar.a("Request expired, was processed, or the wallet changed");
            return;
        }
        x95Var.m = true;
        se7 se7Var = new se7(this, x95Var, yjfVar, (byte) 26);
        String string = gg7.w1(this.a).d4.getString(k(u1dVar.id, x95Var.b), null);
        if (string == null) {
            this.b.H(true, false, false, new g75(this, se7Var, x95Var, z, (byte) 1));
            return;
        }
        try {
            try {
                E(u1dVar.id, x95Var.b, new JSONObject(string), se7Var);
            } catch (Exception e) {
                e = e;
                se7Var = se7Var;
                se7Var.a(h("restore response", e));
            }
        } catch (Exception e2) {
            e = e2;
        }
    }

    public final boolean i(x95 x95Var) {
        long currentTime = this.f.getCurrentTime();
        if (x95Var.c <= currentTime) {
            return true;
        }
        z95 z95Var = x95Var.f;
        if (z95Var == null) {
            return false;
        }
        long j = z95Var.a;
        return j != 0 && j <= currentTime;
    }

    public final /* synthetic */ void l(u1d u1dVar, String str, v62 v62Var) {
        if (this.c.remove(Long.valueOf(u1dVar.id))) {
            if (str == null) {
                Collection.-EL.removeIf(this.d, new b95(u1dVar, (byte) 1));
                this.b.Z();
            }
            v62Var.a(str);
        }
    }

    public final void o(int i, long j) {
        x95 x95Var = this.g;
        if (x95Var == null || x95Var.a.id != j || x95Var.b != i || x95Var.m) {
            return;
        }
        x95Var.n = true;
        Runnable runnable = x95Var.r;
        if (runnable != null) {
            runnable.run();
        }
    }

    public final void p(u1d u1dVar) {
        r1d r1dVar;
        r1d r1dVar2;
        ocd ocdVar;
        ocd ocdVar2;
        b95 b95Var = new b95(u1dVar, (byte) 0);
        ArrayList arrayList = this.d;
        Collection.-EL.removeIf(arrayList, b95Var);
        if (!u1dVar.closed) {
            arrayList.add(u1dVar);
        }
        x95 x95Var = this.g;
        if (x95Var != null) {
            u1d u1dVar2 = x95Var.a;
            if (u1dVar2.id == u1dVar.id && (u1dVar.closed || u1dVar.closing || !Objects.equals(u1dVar.client_id, u1dVar2.client_id) || !Arrays.equals(u1dVar.nonce, u1dVar2.nonce) || (r1dVar = u1dVar.manifest) == null || (r1dVar2 = u1dVar2.manifest) == null || !Objects.equals(r1dVar.url, r1dVar2.url) || !Objects.equals(u1dVar.manifest.name, u1dVar2.manifest.name) || ((ocdVar = u1dVar.manifest.icon) != (ocdVar2 = u1dVar2.manifest.icon) && (ocdVar == null || ocdVar2 == null || !Objects.equals(ocdVar.url, ocdVar2.url))))) {
                x95Var.q = true;
                o(x95Var.b, u1dVar.id);
            }
        }
        ws7.f(this.a).k(ws7.i4, this.b, u1dVar);
    }

    public final void u(x95 x95Var) {
        x95Var.r = null;
        if (x95Var.m || this.g != x95Var) {
            return;
        }
        this.g = null;
    }

    public final void y(x95 x95Var, v75 v75Var, Object obj, int i, String str, yjf yjfVar) {
        Utilities.e.b(new cv((Object) this, (Object) x95Var, i, obj, (Object) str, (Object) v75Var, (Object) yjfVar, (byte) 6));
    }
}
