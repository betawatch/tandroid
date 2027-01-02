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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class e85 {
    public final int a;
    public final c b;
    public final HashSet c = new HashSet();
    public final ArrayList d = new ArrayList();
    public int e;
    public final ConnectionsManager f;
    public b85 g;
    public boolean h;

    public e85(c cVar) {
        this.e = -1;
        int i = cVar.a;
        this.a = i;
        this.b = cVar;
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
        this.f = connectionsManager;
        if (this.e >= 0) {
            return;
        }
        this.e = connectionsManager.sendRequestTyped(new j9e((byte) 17), new mc((byte) 0), new zu4((Object) this, (byte) 8));
    }

    public static String C(String str) {
        if (TextUtils.isEmpty(str)) {
            return md6.M0(2131742233, null);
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
    /* JADX WARN: Type inference failed for: r2v28, types: [fq7, g75] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static qm7 D(Context context, final int i, final a85 a85Var, final v8d v8dVar, final ave aveVar, final s75 s75Var, final Runnable runnable) {
        scd scdVar;
        boolean z;
        f6c[] f6cVarArr;
        String L0;
        String M0;
        e0g e0gVar;
        boolean isAttachedToWindow;
        int i2;
        TextView textView;
        c cVar;
        final c F = c.F(i);
        boolean z2 = v8dVar != null;
        final y1d y1dVar = z2 ? null : a85Var.e;
        f6c[] f6cVarArr2 = {null};
        LinearLayout j = s98.j(context, 1);
        FrameLayout frameLayout = new FrameLayout(context);
        final ImageView m = vd4.m(context, R.drawable.ic_ab_close);
        m.setScaleType(ImageView.ScaleType.CENTER);
        int i3 = eve.c6;
        km9 d0 = eve.d0(eve.u0(i3, aveVar), 1, -1);
        bwe M = fwe.M(i3);
        m.setBackground(d0);
        fwe.j(m, d0, null, M, aveVar);
        int i4 = eve.A6;
        fwe.s(m, i4, aveVar, PorterDuff.Mode.SRC_IN);
        bai.a(m);
        frameLayout.addView(m, f2i.d(48, 48.0f, 51, 4.0f, 0.0f, 0.0f, 0.0f));
        vf0 vf0Var = new vf0(context);
        vf0Var.setRoundRadius(pm.M(38.0f));
        if (z2) {
            md0 md0Var = new md0((ave) null);
            md0Var.p(v8dVar.bot);
            vf0Var.h(v8dVar.bot, md0Var);
        } else {
            v1d v1dVar = y1dVar.manifest;
            if (v1dVar != null && (scdVar = v1dVar.icon) != null) {
                z = z2;
                f6cVarArr = f6cVarArr2;
                vf0Var.q(vo5.p(k6g.c(scdVar)), "76_76", null, y1dVar.manifest);
                frameLayout.addView(vf0Var, f2i.d(76, 76.0f, 49, 0.0f, 32.0f, 0.0f, 0.0f));
                j.addView(frameLayout, f2i.o(-1, -2));
                TextView textView2 = new TextView(context);
                textView2.setTypeface(pm.o());
                textView2.setTextSize(1, 20.0f);
                textView2.setGravity(17);
                if (z) {
                    v1d v1dVar2 = y1dVar.manifest;
                    if (v1dVar2 != null) {
                        textView2.setText(md6.V(null, null, 2131742504, v1dVar2.name));
                    } else {
                        textView2.setText(md6.M0(2131742503, null));
                    }
                } else {
                    textView2.setText(md6.V(null, null, 2131742504, hif.r(v8dVar.bot)));
                }
                fwe.X(textView2, i4, aveVar);
                j.addView(textView2, f2i.t(-2, -2, 49, 36, 16, 36, 0));
                L0 = !z ? v8dVar.domain : pm.L0(a85Var.b, false);
                if (!TextUtils.isEmpty(L0)) {
                    j.addView(g(context, L0, aveVar), f2i.t(-2, -2, 49, 36, 6, 36, 0));
                }
                TextView textView3 = new TextView(context);
                textView3.setTextSize(1, 14.0f);
                textView3.setGravity(17);
                if (!z) {
                    F.g.getClass();
                    if (!w(a85Var)) {
                        M0 = md6.M0(2131742507, null);
                        textView3.setText(M0);
                        fwe.X(textView3, i4, aveVar);
                        j.addView(textView3, f2i.t(-2, -2, 49, 36, 16, 36, 28));
                        FrameLayout frameLayout2 = new FrameLayout(context);
                        j.addView(frameLayout2, f2i.k(0.0f, -12.0f, 0.0f, -12.0f, -1, -2));
                        e0gVar = new e0g(context, R.drawable.wallet_card_qr, 46);
                        e0gVar.m(F);
                        isAttachedToWindow = e0gVar.isAttachedToWindow();
                        i2 = jq7.i4;
                        if (isAttachedToWindow || (cVar = e0gVar.e0) == null) {
                            textView = textView3;
                        } else {
                            textView = textView3;
                            int i5 = e0gVar.d0;
                            if (i5 != i || cVar != F) {
                                jq7.f(i5).n(e0gVar, i2);
                            }
                        }
                        e0gVar.d0 = i;
                        e0gVar.e0 = F;
                        if (e0gVar.isAttachedToWindow() && e0gVar.e0 != null) {
                            jq7.f(i).b(e0gVar, i2);
                        }
                        frameLayout2.addView(e0gVar);
                        TextView textView4 = new TextView(context);
                        textView4.setTextSize(1, 14.0f);
                        s98.o(textView4, 17, null, 2131742506);
                        fwe.X(textView4, eve.t6, aveVar);
                        j.addView(textView4, f2i.t(-2, -2, 49, 36, 16, 36, 28));
                        LinearLayout linearLayout = new LinearLayout(context);
                        linearLayout.setOrientation(0);
                        linearLayout.setPadding(pm.M(16.0f), 0, pm.M(16.0f), 0);
                        j.addView(linearLayout, f2i.k(0.0f, 0.0f, 0.0f, 16.0f, -1, -2));
                        final e61 e61Var = new e61(aveVar, context, true);
                        e61Var.setRoundRadius(24);
                        e61Var.e();
                        e61Var.setText(md6.M0(2131742524, null));
                        linearLayout.addView(e61Var, f2i.m(1.0f, 0, 44, 0, 6, 0));
                        final e61 g = dja.g(24, aveVar, context, true);
                        g.setText(md6.M0(2131742508, null));
                        linearLayout.addView(g, f2i.m(1.0f, 0, 44, 6, 0, 0));
                        final qm7 qm7Var = new qm7(context, j, aveVar);
                        qm7Var.A0 = new y75(g, (byte) 0);
                        final boolean z3 = z;
                        final wr6 wr6Var = new wr6(z3, g, F, y1dVar, a85Var, textView2, vf0Var, textView);
                        final ?? r2 = new fq7() { // from class: g75
                            @Override // fq7
                            public final void didReceivedNotification(int i6, int i7, Object[] objArr) {
                                if (!z3 && objArr.length > 1) {
                                    Object obj = objArr[1];
                                    if (obj instanceof y1d) {
                                        y1d y1dVar2 = (y1d) obj;
                                        if (y1dVar2.id == y1dVar.id) {
                                            a85Var.e = y1dVar2;
                                        }
                                    }
                                }
                                wr6Var.run();
                            }
                        };
                        jq7.f(i).a(r2, i2);
                        wr6Var.run();
                        final boolean[] zArr = {false};
                        final f6c[] f6cVarArr3 = f6cVarArr;
                        qm7Var.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: h75
                            @Override // android.content.DialogInterface.OnDismissListener
                            public final void onDismiss(DialogInterface dialogInterface) {
                                f6c f6cVar;
                                jq7.f(i).n(r2, jq7.i4);
                                boolean[] zArr2 = zArr;
                                if (zArr2[0]) {
                                    return;
                                }
                                zArr2[0] = true;
                                if (!z3 || (f6cVar = f6cVarArr3[0]) == null) {
                                    runnable.run();
                                } else {
                                    s75Var.a(f6cVar);
                                }
                            }
                        });
                        qm7Var.show();
                        m.setOnClickListener(new i75(qm7Var, (byte) 0));
                        e61Var.setOnClickListener(new sf3(g, qm7Var, (byte) 23));
                        final f6c[] f6cVarArr4 = f6cVarArr;
                        g.setOnClickListener(new View.OnClickListener() { // from class: j75
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                c cVar2 = F;
                                e85 e85Var = cVar2.g;
                                e61 e61Var2 = e61.this;
                                if (e61Var2.U) {
                                    return;
                                }
                                e61Var2.setLoading(true);
                                e61 e61Var3 = e61Var;
                                byte b = 0;
                                e61Var3.setEnabled(false);
                                ImageView imageView = m;
                                imageView.setEnabled(false);
                                s75 s75Var2 = new s75(e61Var2, e61Var3, imageView, qm7Var, aveVar, wr6Var, (byte) 0);
                                if (!z3) {
                                    e85Var.getClass();
                                    pm.h3(new pf4((Object) e85Var, (Object) a85Var, (Object) s75Var2, (byte) 19));
                                    return;
                                }
                                String A = cVar2.A();
                                byte[] G = cVar2.G();
                                byte[] bArr = G == null ? null : (byte[]) G.clone();
                                de2 de2Var = new de2((Object) f6cVarArr4, (Object) s75Var2, (byte) 23);
                                e85Var.getClass();
                                v8d v8dVar2 = v8dVar;
                                if (!v8dVar2.request_wallet || v8dVar2.bot == null || TextUtils.isEmpty(v8dVar2.domain) || !TLObject.hasFlag(v8dVar2.flags, 512) || !TLObject.hasFlag(v8dVar2.flags, 1024) || TextUtils.isEmpty(v8dVar2.tc_client_id) || A == null || bArr == null) {
                                    de2Var.a(null, "Missing wallet login request data");
                                    return;
                                }
                                try {
                                    JSONArray put = new JSONArray().put(new JSONObject().put("name", "ton_addr")).put(new JSONObject().put("name", "ton_proof").put("payload", "tc-login:" + v8dVar2.bot.id + ":" + v8dVar2.tc_client_id + ":" + v8dVar2.tc_session_id));
                                    ooe ooeVar = new ooe();
                                    ooeVar.dapp_client_id = v8dVar2.tc_client_id;
                                    ooeVar.manifest_url = b50.k(new StringBuilder("https://"), v8dVar2.domain, "/tonconnect-manifest.json");
                                    e85Var.f.sendRequestTyped(ooeVar, new mc(b), new e75(e85Var, de2Var, v8dVar2, A, bArr, put, (byte) 2));
                                } catch (JSONException e) {
                                    de2Var.a(null, e85.h("prepare OAuth request", e));
                                }
                            }
                        });
                        return qm7Var;
                    }
                }
                M0 = md6.M0(2131742505, null);
                textView3.setText(M0);
                fwe.X(textView3, i4, aveVar);
                j.addView(textView3, f2i.t(-2, -2, 49, 36, 16, 36, 28));
                FrameLayout frameLayout22 = new FrameLayout(context);
                j.addView(frameLayout22, f2i.k(0.0f, -12.0f, 0.0f, -12.0f, -1, -2));
                e0gVar = new e0g(context, R.drawable.wallet_card_qr, 46);
                e0gVar.m(F);
                isAttachedToWindow = e0gVar.isAttachedToWindow();
                i2 = jq7.i4;
                if (isAttachedToWindow) {
                }
                textView = textView3;
                e0gVar.d0 = i;
                e0gVar.e0 = F;
                if (e0gVar.isAttachedToWindow()) {
                    jq7.f(i).b(e0gVar, i2);
                }
                frameLayout22.addView(e0gVar);
                TextView textView42 = new TextView(context);
                textView42.setTextSize(1, 14.0f);
                s98.o(textView42, 17, null, 2131742506);
                fwe.X(textView42, eve.t6, aveVar);
                j.addView(textView42, f2i.t(-2, -2, 49, 36, 16, 36, 28));
                LinearLayout linearLayout2 = new LinearLayout(context);
                linearLayout2.setOrientation(0);
                linearLayout2.setPadding(pm.M(16.0f), 0, pm.M(16.0f), 0);
                j.addView(linearLayout2, f2i.k(0.0f, 0.0f, 0.0f, 16.0f, -1, -2));
                final e61 e61Var2 = new e61(aveVar, context, true);
                e61Var2.setRoundRadius(24);
                e61Var2.e();
                e61Var2.setText(md6.M0(2131742524, null));
                linearLayout2.addView(e61Var2, f2i.m(1.0f, 0, 44, 0, 6, 0));
                final e61 g2 = dja.g(24, aveVar, context, true);
                g2.setText(md6.M0(2131742508, null));
                linearLayout2.addView(g2, f2i.m(1.0f, 0, 44, 6, 0, 0));
                final qm7 qm7Var2 = new qm7(context, j, aveVar);
                qm7Var2.A0 = new y75(g2, (byte) 0);
                final boolean z32 = z;
                final wr6 wr6Var2 = new wr6(z32, g2, F, y1dVar, a85Var, textView2, vf0Var, textView);
                final g75 r22 = new fq7() { // from class: g75
                    @Override // fq7
                    public final void didReceivedNotification(int i6, int i7, Object[] objArr) {
                        if (!z32 && objArr.length > 1) {
                            Object obj = objArr[1];
                            if (obj instanceof y1d) {
                                y1d y1dVar2 = (y1d) obj;
                                if (y1dVar2.id == y1dVar.id) {
                                    a85Var.e = y1dVar2;
                                }
                            }
                        }
                        wr6Var2.run();
                    }
                };
                jq7.f(i).a(r22, i2);
                wr6Var2.run();
                final boolean[] zArr2 = {false};
                final f6c[] f6cVarArr32 = f6cVarArr;
                qm7Var2.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: h75
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        f6c f6cVar;
                        jq7.f(i).n(r22, jq7.i4);
                        boolean[] zArr22 = zArr2;
                        if (zArr22[0]) {
                            return;
                        }
                        zArr22[0] = true;
                        if (!z32 || (f6cVar = f6cVarArr32[0]) == null) {
                            runnable.run();
                        } else {
                            s75Var.a(f6cVar);
                        }
                    }
                });
                qm7Var2.show();
                m.setOnClickListener(new i75(qm7Var2, (byte) 0));
                e61Var2.setOnClickListener(new sf3(g2, qm7Var2, (byte) 23));
                final f6c[] f6cVarArr42 = f6cVarArr;
                g2.setOnClickListener(new View.OnClickListener() { // from class: j75
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        c cVar2 = F;
                        e85 e85Var = cVar2.g;
                        e61 e61Var22 = e61.this;
                        if (e61Var22.U) {
                            return;
                        }
                        e61Var22.setLoading(true);
                        e61 e61Var3 = e61Var2;
                        byte b = 0;
                        e61Var3.setEnabled(false);
                        ImageView imageView = m;
                        imageView.setEnabled(false);
                        s75 s75Var2 = new s75(e61Var22, e61Var3, imageView, qm7Var2, aveVar, wr6Var2, (byte) 0);
                        if (!z32) {
                            e85Var.getClass();
                            pm.h3(new pf4((Object) e85Var, (Object) a85Var, (Object) s75Var2, (byte) 19));
                            return;
                        }
                        String A = cVar2.A();
                        byte[] G = cVar2.G();
                        byte[] bArr = G == null ? null : (byte[]) G.clone();
                        de2 de2Var = new de2((Object) f6cVarArr42, (Object) s75Var2, (byte) 23);
                        e85Var.getClass();
                        v8d v8dVar2 = v8dVar;
                        if (!v8dVar2.request_wallet || v8dVar2.bot == null || TextUtils.isEmpty(v8dVar2.domain) || !TLObject.hasFlag(v8dVar2.flags, 512) || !TLObject.hasFlag(v8dVar2.flags, 1024) || TextUtils.isEmpty(v8dVar2.tc_client_id) || A == null || bArr == null) {
                            de2Var.a(null, "Missing wallet login request data");
                            return;
                        }
                        try {
                            JSONArray put = new JSONArray().put(new JSONObject().put("name", "ton_addr")).put(new JSONObject().put("name", "ton_proof").put("payload", "tc-login:" + v8dVar2.bot.id + ":" + v8dVar2.tc_client_id + ":" + v8dVar2.tc_session_id));
                            ooe ooeVar = new ooe();
                            ooeVar.dapp_client_id = v8dVar2.tc_client_id;
                            ooeVar.manifest_url = b50.k(new StringBuilder("https://"), v8dVar2.domain, "/tonconnect-manifest.json");
                            e85Var.f.sendRequestTyped(ooeVar, new mc(b), new e75(e85Var, de2Var, v8dVar2, A, bArr, put, (byte) 2));
                        } catch (JSONException e) {
                            de2Var.a(null, e85.h("prepare OAuth request", e));
                        }
                    }
                });
                return qm7Var2;
            }
        }
        z = z2;
        f6cVarArr = f6cVarArr2;
        frameLayout.addView(vf0Var, f2i.d(76, 76.0f, 49, 0.0f, 32.0f, 0.0f, 0.0f));
        j.addView(frameLayout, f2i.o(-1, -2));
        TextView textView22 = new TextView(context);
        textView22.setTypeface(pm.o());
        textView22.setTextSize(1, 20.0f);
        textView22.setGravity(17);
        if (z) {
        }
        fwe.X(textView22, i4, aveVar);
        j.addView(textView22, f2i.t(-2, -2, 49, 36, 16, 36, 0));
        if (!z) {
        }
        if (!TextUtils.isEmpty(L0)) {
        }
        TextView textView32 = new TextView(context);
        textView32.setTextSize(1, 14.0f);
        textView32.setGravity(17);
        if (!z) {
        }
        M0 = md6.M0(2131742505, null);
        textView32.setText(M0);
        fwe.X(textView32, i4, aveVar);
        j.addView(textView32, f2i.t(-2, -2, 49, 36, 16, 36, 28));
        FrameLayout frameLayout222 = new FrameLayout(context);
        j.addView(frameLayout222, f2i.k(0.0f, -12.0f, 0.0f, -12.0f, -1, -2));
        e0gVar = new e0g(context, R.drawable.wallet_card_qr, 46);
        e0gVar.m(F);
        isAttachedToWindow = e0gVar.isAttachedToWindow();
        i2 = jq7.i4;
        if (isAttachedToWindow) {
        }
        textView = textView32;
        e0gVar.d0 = i;
        e0gVar.e0 = F;
        if (e0gVar.isAttachedToWindow()) {
        }
        frameLayout222.addView(e0gVar);
        TextView textView422 = new TextView(context);
        textView422.setTextSize(1, 14.0f);
        s98.o(textView422, 17, null, 2131742506);
        fwe.X(textView422, eve.t6, aveVar);
        j.addView(textView422, f2i.t(-2, -2, 49, 36, 16, 36, 28));
        LinearLayout linearLayout22 = new LinearLayout(context);
        linearLayout22.setOrientation(0);
        linearLayout22.setPadding(pm.M(16.0f), 0, pm.M(16.0f), 0);
        j.addView(linearLayout22, f2i.k(0.0f, 0.0f, 0.0f, 16.0f, -1, -2));
        final e61 e61Var22 = new e61(aveVar, context, true);
        e61Var22.setRoundRadius(24);
        e61Var22.e();
        e61Var22.setText(md6.M0(2131742524, null));
        linearLayout22.addView(e61Var22, f2i.m(1.0f, 0, 44, 0, 6, 0));
        final e61 g22 = dja.g(24, aveVar, context, true);
        g22.setText(md6.M0(2131742508, null));
        linearLayout22.addView(g22, f2i.m(1.0f, 0, 44, 6, 0, 0));
        final qm7 qm7Var22 = new qm7(context, j, aveVar);
        qm7Var22.A0 = new y75(g22, (byte) 0);
        final boolean z322 = z;
        final wr6 wr6Var22 = new wr6(z322, g22, F, y1dVar, a85Var, textView22, vf0Var, textView);
        final g75 r222 = new fq7() { // from class: g75
            @Override // fq7
            public final void didReceivedNotification(int i6, int i7, Object[] objArr) {
                if (!z322 && objArr.length > 1) {
                    Object obj = objArr[1];
                    if (obj instanceof y1d) {
                        y1d y1dVar2 = (y1d) obj;
                        if (y1dVar2.id == y1dVar.id) {
                            a85Var.e = y1dVar2;
                        }
                    }
                }
                wr6Var22.run();
            }
        };
        jq7.f(i).a(r222, i2);
        wr6Var22.run();
        final boolean[] zArr22 = {false};
        final f6c[] f6cVarArr322 = f6cVarArr;
        qm7Var22.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: h75
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                f6c f6cVar;
                jq7.f(i).n(r222, jq7.i4);
                boolean[] zArr222 = zArr22;
                if (zArr222[0]) {
                    return;
                }
                zArr222[0] = true;
                if (!z322 || (f6cVar = f6cVarArr322[0]) == null) {
                    runnable.run();
                } else {
                    s75Var.a(f6cVar);
                }
            }
        });
        qm7Var22.show();
        m.setOnClickListener(new i75(qm7Var22, (byte) 0));
        e61Var22.setOnClickListener(new sf3(g22, qm7Var22, (byte) 23));
        final f6c[] f6cVarArr422 = f6cVarArr;
        g22.setOnClickListener(new View.OnClickListener() { // from class: j75
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                c cVar2 = F;
                e85 e85Var = cVar2.g;
                e61 e61Var222 = e61.this;
                if (e61Var222.U) {
                    return;
                }
                e61Var222.setLoading(true);
                e61 e61Var3 = e61Var22;
                byte b = 0;
                e61Var3.setEnabled(false);
                ImageView imageView = m;
                imageView.setEnabled(false);
                s75 s75Var2 = new s75(e61Var222, e61Var3, imageView, qm7Var22, aveVar, wr6Var22, (byte) 0);
                if (!z322) {
                    e85Var.getClass();
                    pm.h3(new pf4((Object) e85Var, (Object) a85Var, (Object) s75Var2, (byte) 19));
                    return;
                }
                String A = cVar2.A();
                byte[] G = cVar2.G();
                byte[] bArr = G == null ? null : (byte[]) G.clone();
                de2 de2Var = new de2((Object) f6cVarArr422, (Object) s75Var2, (byte) 23);
                e85Var.getClass();
                v8d v8dVar2 = v8dVar;
                if (!v8dVar2.request_wallet || v8dVar2.bot == null || TextUtils.isEmpty(v8dVar2.domain) || !TLObject.hasFlag(v8dVar2.flags, 512) || !TLObject.hasFlag(v8dVar2.flags, 1024) || TextUtils.isEmpty(v8dVar2.tc_client_id) || A == null || bArr == null) {
                    de2Var.a(null, "Missing wallet login request data");
                    return;
                }
                try {
                    JSONArray put = new JSONArray().put(new JSONObject().put("name", "ton_addr")).put(new JSONObject().put("name", "ton_proof").put("payload", "tc-login:" + v8dVar2.bot.id + ":" + v8dVar2.tc_client_id + ":" + v8dVar2.tc_session_id));
                    ooe ooeVar = new ooe();
                    ooeVar.dapp_client_id = v8dVar2.tc_client_id;
                    ooeVar.manifest_url = b50.k(new StringBuilder("https://"), v8dVar2.domain, "/tonconnect-manifest.json");
                    e85Var.f.sendRequestTyped(ooeVar, new mc(b), new e75(e85Var, de2Var, v8dVar2, A, bArr, put, (byte) 2));
                } catch (JSONException e) {
                    de2Var.a(null, e85.h("prepare OAuth request", e));
                }
            }
        });
        return qm7Var22;
    }

    public static LinearLayout F(Context context, String str, ave aveVar) {
        LinearLayout j = s98.j(context, 1);
        int M = pm.M(16.0f);
        int i = eve.X5;
        ShapeDrawable Z = eve.Z(M, eve.u0(i, aveVar));
        bwe M2 = fwe.M(i);
        j.setBackground(Z);
        fwe.j(j, Z, M2, null, aveVar);
        bh5 bh5Var = new bh5(context, aveVar);
        bh5Var.setText(str);
        j.addView(bh5Var, f2i.o(-1, -2));
        return j;
    }

    public static void G(String str, JSONObject jSONObject) {
        H(str, jSONObject);
        switch (x(TeXSymbolParser.TYPE_ATTR, jSONObject)) {
            case "binary":
                String x = x("bytes", jSONObject);
                if (!x.matches("[A-Za-z0-9+/]*={0,2}") || !Base64.encodeToString(Base64.decode(x, 2), 2).replace("=", "").equals(x.replace("=", ""))) {
                    ld6.l("Invalid base64 data");
                    break;
                }
                break;
            case "cell":
                x("schema", jSONObject);
                if (!WalletEngine2.isValidCellBoc(x("cell", jSONObject))) {
                    ld6.l("Invalid data cell");
                    break;
                }
                break;
            case "text":
                x("text", jSONObject);
                break;
            default:
                ld6.l("Unknown signing data type");
                break;
        }
    }

    public static void H(String str, JSONObject jSONObject) {
        if (jSONObject.has("network") && !"-239".equals(x("network", jSONObject))) {
            ld6.l("Wrong network");
        } else {
            if (!jSONObject.has("from") || WalletEngine2.sameTonConnectAddress(x("from", jSONObject), str)) {
                return;
            }
            ld6.l("Wrong signer");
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
            ld6.l("Invalid or expired transaction");
            return;
        }
        if (jSONObject.has("items")) {
            ld6.l("Structured transactions are not supported");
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
            c85 c85Var = new c85(jSONArray.getJSONObject(i2));
            long j2 = c85Var.e;
            long j3 = j + j2;
            if (!((j2 ^ j) < 0) && !((j ^ j3) >= 0)) {
                throw new ArithmeticException();
            }
            arrayList.add(c85Var);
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
        jm2 jm2Var = new jm2(R.drawable.wallet_gram_small, 2);
        jm2Var.d = false;
        jm2Var.c(pm.M(16.0f));
        spannableStringBuilder.setSpan(jm2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    public static LinearLayout b(Context context, CharSequence charSequence, CharSequence charSequence2, SpannableStringBuilder spannableStringBuilder, String str, ave aveVar) {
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
        linearLayout.addView(imageView, f2i.q(46, 46, 0.0f, 16, 0, 0, 12, 0));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(48);
        TextView textView = new TextView(context);
        qm8.w(textView, 1, 16.0f);
        int i = eve.A6;
        fwe.X(textView, i, aveVar);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        textView.setText(charSequence);
        LinearLayout.LayoutParams o = f2i.o(-1, -2);
        o.weight = 0.0f;
        linearLayout2.addView(textView, o);
        if (!TextUtils.isEmpty(charSequence2)) {
            TextView k = s98.k(context, 1, 14.0f);
            fwe.X(k, eve.t6, aveVar);
            k.setSingleLine(true);
            k.setEllipsize(TextUtils.TruncateAt.END);
            k.setText(charSequence2);
            linearLayout2.addView(k, f2i.k(0.0f, 3.0f, 0.0f, 0.0f, -1, -2));
        }
        if (!TextUtils.isEmpty(str)) {
            TextView textView2 = new TextView(context);
            q47 q47Var = new q47(0, false, false, null);
            q47Var.x = false;
            q47Var.w = Integer.valueOf(eve.u0(eve.Sl, aveVar));
            textView2.setBackground(q47Var);
            textView2.setPadding(pm.M(19.0f), pm.M(9.0f), pm.M(15.0f), pm.M(8.0f));
            textView2.setTextSize(1, 15.0f);
            fwe.X(textView2, i, aveVar);
            textView2.setMaxLines(2);
            textView2.setText(str);
            linearLayout2.addView(textView2, f2i.k(0.0f, 6.0f, 0.0f, 0.0f, -2, -2));
        }
        linearLayout.addView(linearLayout2, f2i.p(0, -2, 1.0f, 16));
        if (!TextUtils.isEmpty(spannableStringBuilder)) {
            TextView textView3 = new TextView(context);
            textView3.setTypeface(pm.o());
            textView3.setTextSize(1, 14.0f);
            textView3.setGravity(21);
            textView3.setText(spannableStringBuilder);
            if (spannableStringBuilder.toString().startsWith("+")) {
                i = eve.dk;
            }
            fwe.X(textView3, i, aveVar);
            linearLayout.addView(textView3, f2i.q(-2, -2, 0.0f, 16, 8, 0, 0, 0));
        }
        return linearLayout;
    }

    public static JSONObject f(z55 z55Var, y1d y1dVar, String str, byte[] bArr, byte[] bArr2, int i) {
        if (y1dVar.client_id == null) {
            ld6.l("Missing registered session key");
            return null;
        }
        JSONObject c = y8i.c(WalletEngine2.tonConnectCrypto(z55Var, y1dVar, str, bArr, new JSONObject().put("decrypt", Base64.encodeToString(bArr2, 2))).getString("plaintext"));
        Object obj = c.get("id");
        if (!(obj instanceof String) || !((String) obj).matches("[\\x20-\\x7e]{1,100}")) {
            ld6.l("Request ID must contain 1–100 printable ASCII characters");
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
                JSONObject c2 = y8i.c(jSONArray.getString(0));
                I(c2, str, i);
                c.put("transaction", c2);
            } else if (!"signData".equals(string)) {
                c.put("errorCode", 400).put("errorMessage", "Method is not supported");
            } else {
                if (jSONArray.length() != 1 || !(jSONArray.get(0) instanceof String)) {
                    throw new IllegalArgumentException("Expected one JSON data parameter");
                }
                JSONObject c3 = y8i.c(jSONArray.getString(0));
                G(str, c3);
                c.put("data", c3);
            }
        } catch (Exception e) {
            c.put("errorCode", 1).put("errorMessage", e.getMessage());
        }
        if (y1dVar.closed || y1dVar.closing || y1dVar.pending || y1dVar.manifest == null) {
            c.put("errorCode", 100).put("errorMessage", "Unknown app");
        }
        return c;
    }

    public static TextView g(Context context, String str, ave aveVar) {
        TextView textView = new TextView(context);
        qm8.w(textView, 1, 14.0f);
        fwe.X(textView, eve.xi, aveVar);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) str);
        textView.setText(spannableStringBuilder);
        return textView;
    }

    public static String h(String str, Exception exc) {
        xc4.e("[gram-wallet] TON Connect ".concat(str), exc);
        String message = exc.getMessage();
        return (message == null || message.isEmpty()) ? exc.getClass().getSimpleName() : message;
    }

    public static SpannableStringBuilder j(long j) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        SpannableString spannableString = new SpannableString("GRAM");
        spannableString.setSpan(new jm2(R.drawable.wallet_gram_large, 0), 0, spannableString.length(), 33);
        spannableStringBuilder.append((CharSequence) spannableString).append((CharSequence) " ");
        spannableStringBuilder.append((CharSequence) c.u(-j, true)).append((CharSequence) " ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) md6.M0(2131749175, null));
        spannableStringBuilder.setSpan(new ForegroundColorSpan(-9577217), length, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    public static String k(long j, long j2) {
        StringBuilder o = qm8.o(j, "tonconnect_reply.", ".");
        o.append(j2);
        return o.toString();
    }

    public static void m(String str, String str2) {
        if (str2 != null) {
            xc4.d("[gram-wallet] TON Connect " + str + ": " + str2);
        }
    }

    public static String n(String str) {
        URI create = URI.create(str);
        if ("https".equalsIgnoreCase(create.getScheme()) && create.getHost() != null) {
            return create.getHost().toLowerCase(Locale.ROOT);
        }
        ld6.l("Manifest URL must use HTTPS and include a host");
        return null;
    }

    public static void q(Context context, int i, long j, int i2, ave aveVar, g76 g76Var) {
        c F = c.F(i);
        e85 e85Var = F.g;
        k75 k75Var = new k75(context, i, F, aveVar, g76Var);
        if (e85Var.h || e85Var.g != null) {
            k75Var.a(null, "A TON Connect request is already open");
            return;
        }
        String string = rd7.w1(e85Var.a).d4.getString(k(j, i2), null);
        if (string == null) {
            e85Var.h = true;
            e85Var.b.H0(new o87((Object) e85Var, j, (Object) k75Var, i2, (byte) 6));
            return;
        }
        e85Var.h = true;
        m55 m55Var = new m55((Object) e85Var, (Object) k75Var, (byte) 5);
        try {
            e85Var.E(j, i2, new JSONObject(string), m55Var);
        } catch (Exception e) {
            m55Var.a(h("restore response", e));
        }
    }

    public static f8a r(z55 z55Var, y1d y1dVar, String str, byte[] bArr, String str2, String str3, String str4, jvd jvdVar, int i) {
        JSONObject c = y8i.c(str2);
        if (!str3.equals(c.getString("manifestUrl"))) {
            ld6.l("Manifest URL changed");
            return null;
        }
        String n = n(str3);
        v1d v1dVar = y1dVar.manifest;
        if (v1dVar != null && n.equals(n(v1dVar.url))) {
            return s(z55Var, y1dVar, str, bArr, c.getJSONArray("items"), n, str4, jvdVar, i);
        }
        ld6.l("Manifest domain does not match the connection request");
        return null;
    }

    public static f8a s(z55 z55Var, y1d y1dVar, String str, byte[] bArr, JSONArray jSONArray, String str2, String str3, jvd jvdVar, int i) {
        JSONObject jSONObject;
        String str4;
        int i2;
        String str5;
        String str6;
        z55 z55Var2 = z55Var;
        JSONArray jSONArray2 = jSONArray;
        if (jSONArray2.length() == 0) {
            ld6.l("Empty connect request");
            return null;
        }
        String str7 = "account";
        JSONObject put = new JSONObject().put("account", jvdVar != null);
        HashSet hashSet = new HashSet();
        int i3 = 0;
        while (true) {
            String str8 = "ton_proof";
            ccd ccdVar = null;
            String str9 = "ton_addr";
            if (i3 >= jSONArray2.length()) {
                if (!hashSet.contains("ton_addr")) {
                    ld6.l("Missing ton_addr item");
                    return null;
                }
                if (jvdVar != null) {
                    put.put("challenge", Base64.encodeToString(jvdVar.challenge, 2));
                }
                JSONObject jSONObject2 = WalletEngine2.tonConnectCrypto(z55Var2, y1dVar, str, bArr, put);
                if (jvdVar == null) {
                    return new f8a(jSONObject2);
                }
                if (jvdVar.event_id < 0) {
                    ld6.l("Invalid connect event ID");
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
                        JSONObject jSONObject4 = WalletEngine2.tonConnectCrypto(z55Var2, y1dVar, str, bArr, new JSONObject().put("proofDomain", str2).put("proofPayload", string2).put("timestamp", i));
                        str5 = str7;
                        ccd ccdVar2 = new ccd();
                        ccdVar2.timestamp = i;
                        str6 = str8;
                        jSONObject = jSONObject2;
                        ccdVar2.signature = Base64.decode(jSONObject4.getString("signature"), 2);
                        jSONArray3.put(new JSONObject().put("name", string).put("proof", new JSONObject().put("timestamp", i).put("domain", new JSONObject().put("lengthBytes", str2.getBytes(StandardCharsets.UTF_8).length).put("value", str2)).put("payload", string2).put("signature", jSONObject4.getString("signature"))));
                        ccdVar = ccdVar2;
                    } else {
                        jSONObject = jSONObject2;
                        str4 = str9;
                        i2 = i4;
                        str5 = str7;
                        str6 = str8;
                        jSONArray3.put(new JSONObject().put("name", string).put("error", new JSONObject().put("code", 400).put("message", "Method is not supported")));
                    }
                    i4 = i2 + 1;
                    z55Var2 = z55Var;
                    jSONArray2 = jSONArray;
                    str9 = str4;
                    str7 = str5;
                    str8 = str6;
                    jSONObject2 = jSONObject;
                }
                JSONObject jSONObject5 = jSONObject2;
                JSONObject put2 = new JSONObject().put("event", "connect").put("id", jvdVar.event_id).put("payload", new JSONObject().put("items", jSONArray3).put("device", new JSONObject().put("platform", "android").put("appName", "telegram").put("appVersion", i21.c).put("maxProtocolVersion", 2).put("features", new JSONArray().put(new JSONObject().put("name", "SendTransaction").put("maxMessages", jq7.d4)).put(new JSONObject().put("name", "SignMessage").put("maxMessages", jq7.d4)).put(new JSONObject().put("name", "SignData").put("types", new JSONArray().put("text").put("binary").put("cell"))))));
                if (str3 != null) {
                    put2.put("response", new JSONObject().put("error", new JSONObject().put("code", 400).put("message", "Embedded request is not supported")));
                }
                JSONObject jSONObject6 = WalletEngine2.tonConnectCrypto(z55Var, y1dVar, str, bArr, new JSONObject().put("encrypt", put2));
                jSONObject6.put("challengeAnswer", jSONObject5.getString("challengeAnswer"));
                f8a f8aVar = new f8a(jSONObject6);
                f8aVar.d = ccdVar;
                return f8aVar;
            }
            JSONObject jSONObject7 = jSONArray2.getJSONObject(i3);
            int i5 = i3;
            if (!hashSet.add(jSONObject7.getString("name"))) {
                ld6.l("Duplicate connect item");
                return null;
            }
            if ("ton_addr".equals(jSONObject7.getString("name")) && jSONObject7.has("network") && !"-239".equals(jSONObject7.getString("network"))) {
                ld6.l("Requested network does not match the wallet network");
                return null;
            }
            if ("ton_proof".equals(jSONObject7.getString("name"))) {
                if (str2.replaceFirst("\\.$", "").equals("telegram.org")) {
                    ld6.l("The telegram.org proof domain is reserved for wallet import");
                    return null;
                }
                jSONObject7.getString("payload");
            }
            i3 = i5 + 1;
        }
    }

    public static f8a t(z55 z55Var, y1d y1dVar, String str, byte[] bArr, long j) {
        if (j < 0 || y1dVar.client_id == null) {
            ld6.l("Invalid disconnect session or event ID");
            return null;
        }
        return new f8a(WalletEngine2.tonConnectCrypto(z55Var, y1dVar, str, bArr, new JSONObject().put("encrypt", new JSONObject().put("event", "disconnect").put("id", j).put("payload", new JSONObject()))));
    }

    public static TextView v(Context context, CharSequence charSequence, int i, ave aveVar) {
        TextView textView = new TextView(context);
        textView.setText(charSequence);
        textView.setTextSize(1, i);
        fwe.X(textView, eve.A6, aveVar);
        textView.setGravity(17);
        return textView;
    }

    public static boolean w(a85 a85Var) {
        if (a85Var != null) {
            try {
                JSONArray jSONArray = y8i.c(a85Var.a).getJSONArray("items");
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
        ld6.l(str.concat(" must be a string"));
        return null;
    }

    public static String z(bvb bvbVar, String str) {
        String str2;
        if (bvbVar == null) {
            str2 = str.concat(" returned an empty or unsuccessful response");
        } else {
            str2 = bvbVar.text;
            if (str2 == null) {
                str2 = "RPC error " + bvbVar.code;
            }
        }
        StringBuilder p = qm8.p("[gram-wallet] TON Connect ", str, ": ");
        p.append(bvbVar == null ? "" : dja.k(new StringBuilder("code="), bvbVar.code, " "));
        p.append(str2);
        xc4.d(p.toString());
        return str2;
    }

    public final boolean A(b85 b85Var) {
        if (b85Var.q) {
            return false;
        }
        String str = b85Var.h;
        c cVar = this.b;
        return Objects.equals(str, cVar.A()) && Arrays.equals(b85Var.g, cVar.G());
    }

    public final void B(b85 b85Var, z55 z55Var, xjf xjfVar) {
        WalletEngine2 walletEngine2 = this.b.b;
        if (walletEngine2 != null) {
            boolean A = A(b85Var);
            int i = b85Var.b;
            y1d y1dVar = b85Var.a;
            if (A && !i(b85Var)) {
                String string = rd7.w1(this.a).d4.getString(k(y1dVar.id, i).concat(".transfer"), null);
                if (string == null) {
                    walletEngine2.prepareTonConnectTransfer(z55Var, b85Var.f, "ton-connect:" + y1dVar.id + ":" + i, new pv0((Object) this, (Object) b85Var, (Object) z55Var, (Object) xjfVar, (byte) 9));
                    return;
                }
                try {
                    JSONObject jSONObject = new JSONObject(string);
                    joe joeVar = new joe();
                    joeVar.user_id = new i6c();
                    joeVar.data_normal = Base64.decode(jSONObject.getString("boc"), 2);
                    joeVar.random_id = jSONObject.getLong("randomId");
                    this.f.sendRequestTyped(joeVar, new mc((byte) 0), new um1(this, xjfVar, b85Var, z55Var, joeVar, (byte) 5));
                    return;
                } catch (Exception e) {
                    xjfVar.a(h("restore transfer", e));
                    return;
                }
            }
        }
        y(b85Var, z55Var, null, 0, "Wallet unavailable or request expired", xjfVar);
    }

    public final void E(long j, int i, JSONObject jSONObject, xjf xjfVar) {
        toe toeVar = new toe();
        toeVar.session_id = j;
        toeVar.msg_id = i;
        toeVar.trace_id = jSONObject.optString("traceId", null);
        toeVar.body = Base64.decode(jSONObject.optString("body"), 2);
        this.f.sendRequestTyped(toeVar, new mc((byte) 0), new ji(this, xjfVar, jSONObject, j, i));
    }

    public final boolean c(a85 a85Var, y1d y1dVar, String str, byte[] bArr) {
        v1d v1dVar;
        y1d y1dVar2 = a85Var.e;
        if (y1dVar2.closed || y1dVar2.closing || y1dVar2.manifest_error != null || (v1dVar = y1dVar2.manifest) == null || !Objects.equals(v1dVar.url, y1dVar.manifest.url) || !Objects.equals(a85Var.e.manifest.name, y1dVar.manifest.name)) {
            return false;
        }
        scd scdVar = a85Var.e.manifest.icon;
        scd scdVar2 = y1dVar.manifest.icon;
        if ((scdVar != scdVar2 && (scdVar == null || scdVar2 == null || !Objects.equals(scdVar.url, scdVar2.url))) || !Arrays.equals(a85Var.e.nonce, y1dVar.nonce)) {
            return false;
        }
        c cVar = this.b;
        return str.equals(cVar.A()) && Arrays.equals(bArr, cVar.G());
    }

    public final void d(int i, long j, xjf xjfVar) {
        long j2 = i;
        rd7.w1(this.a).d4.edit().remove(k(j, j2)).remove(k(j, j2).concat(".transfer")).apply();
        b85 b85Var = this.g;
        if (b85Var != null && b85Var.a.id == j && b85Var.b == i) {
            b85Var.n = true;
        }
        xjfVar.a(null);
    }

    public final void e(b85 b85Var, boolean z, xjf xjfVar) {
        boolean z2 = b85Var.m;
        y1d y1dVar = b85Var.a;
        if (z2) {
            return;
        }
        if (b85Var.n || i(b85Var) || !A(b85Var) || !(z || b85Var.l >= 0 || "disconnect".equals(b85Var.e) || b85Var.p)) {
            xjfVar.a("Request expired, was processed, or the wallet changed");
            return;
        }
        b85Var.m = true;
        ec7 ec7Var = new ec7(this, b85Var, xjfVar, (byte) 26);
        String string = rd7.w1(this.a).d4.getString(k(y1dVar.id, b85Var.b), null);
        if (string == null) {
            this.b.H(true, false, false, new k55(this, ec7Var, b85Var, z, (byte) 1));
            return;
        }
        try {
            try {
                E(y1dVar.id, b85Var.b, new JSONObject(string), ec7Var);
            } catch (Exception e) {
                e = e;
                ec7Var = ec7Var;
                ec7Var.a(h("restore response", e));
            }
        } catch (Exception e2) {
            e = e2;
        }
    }

    public final boolean i(b85 b85Var) {
        long currentTime = this.f.getCurrentTime();
        if (b85Var.c <= currentTime) {
            return true;
        }
        d85 d85Var = b85Var.f;
        if (d85Var == null) {
            return false;
        }
        long j = d85Var.a;
        return j != 0 && j <= currentTime;
    }

    public final /* synthetic */ void l(y1d y1dVar, String str, h62 h62Var) {
        if (this.c.remove(Long.valueOf(y1dVar.id))) {
            if (str == null) {
                Collection.-EL.removeIf(this.d, new f75(y1dVar, (byte) 1));
                this.b.Z();
            }
            h62Var.a(str);
        }
    }

    public final void o(int i, long j) {
        b85 b85Var = this.g;
        if (b85Var == null || b85Var.a.id != j || b85Var.b != i || b85Var.m) {
            return;
        }
        b85Var.n = true;
        Runnable runnable = b85Var.r;
        if (runnable != null) {
            runnable.run();
        }
    }

    public final void p(y1d y1dVar) {
        v1d v1dVar;
        v1d v1dVar2;
        scd scdVar;
        scd scdVar2;
        f75 f75Var = new f75(y1dVar, (byte) 0);
        ArrayList arrayList = this.d;
        Collection.-EL.removeIf(arrayList, f75Var);
        if (!y1dVar.closed) {
            arrayList.add(y1dVar);
        }
        b85 b85Var = this.g;
        if (b85Var != null) {
            y1d y1dVar2 = b85Var.a;
            if (y1dVar2.id == y1dVar.id && (y1dVar.closed || y1dVar.closing || !Objects.equals(y1dVar.client_id, y1dVar2.client_id) || !Arrays.equals(y1dVar.nonce, y1dVar2.nonce) || (v1dVar = y1dVar.manifest) == null || (v1dVar2 = y1dVar2.manifest) == null || !Objects.equals(v1dVar.url, v1dVar2.url) || !Objects.equals(y1dVar.manifest.name, y1dVar2.manifest.name) || ((scdVar = y1dVar.manifest.icon) != (scdVar2 = y1dVar2.manifest.icon) && (scdVar == null || scdVar2 == null || !Objects.equals(scdVar.url, scdVar2.url))))) {
                b85Var.q = true;
                o(b85Var.b, y1dVar.id);
            }
        }
        jq7.f(this.a).k(jq7.i4, this.b, y1dVar);
    }

    public final void u(b85 b85Var) {
        b85Var.r = null;
        if (b85Var.m || this.g != b85Var) {
            return;
        }
        this.g = null;
    }

    public final void y(b85 b85Var, z55 z55Var, Object obj, int i, String str, xjf xjfVar) {
        Utilities.e.b(new cv((Object) this, (Object) b85Var, i, obj, (Object) str, (Object) z55Var, (Object) xjfVar, (byte) 6));
    }
}
