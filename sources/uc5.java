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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class uc5 {
    public final int a;
    public final c b;
    public final HashSet c = new HashSet();
    public final ArrayList d = new ArrayList();
    public int e;
    public final ConnectionsManager f;
    public rc5 g;
    public boolean h;

    public uc5(c cVar) {
        this.e = -1;
        int i = cVar.a;
        this.a = i;
        this.b = cVar;
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
        this.f = connectionsManager;
        if (this.e >= 0) {
            return;
        }
        this.e = connectionsManager.sendRequestTyped(new r0e((byte) 15), new lc((byte) 0), new jz4((Object) this, (byte) 8));
    }

    public static String C(String str) {
        if (TextUtils.isEmpty(str)) {
            return fj6.M0(2131742297, null);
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
    /* JADX WARN: Type inference failed for: r2v28, types: [ax7, wb5] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static kt7 D(Context context, final int i, final qc5 qc5Var, final j2d j2dVar, final ule uleVar, final ic5 ic5Var, final Runnable runnable) {
        z4d z4dVar;
        boolean z;
        rbc[] rbcVarArr;
        String L0;
        String M0;
        isf isfVar;
        boolean isAttachedToWindow;
        int i2;
        TextView textView;
        c cVar;
        final c F = c.F(i);
        boolean z2 = j2dVar != null;
        final lvc lvcVar = z2 ? null : qc5Var.e;
        rbc[] rbcVarArr2 = {null};
        LinearLayout j = y69.j(context, 1);
        FrameLayout frameLayout = new FrameLayout(context);
        final ImageView l = sh4.l(context, R.drawable.ic_ab_close);
        l.setScaleType(ImageView.ScaleType.CENTER);
        int i3 = yle.c6;
        qw9 d0 = yle.d0(yle.u0(i3, uleVar), 1, -1);
        wme M = ane.M(i3);
        l.setBackground(d0);
        ane.j(l, d0, null, M, uleVar);
        int i4 = yle.A6;
        ane.s(l, i4, uleVar, PorterDuff.Mode.SRC_IN);
        u0i.a(l);
        frameLayout.addView(l, euh.d(48, 48.0f, 51, 4.0f, 0.0f, 0.0f, 0.0f));
        cg0 cg0Var = new cg0(context);
        cg0Var.setRoundRadius(nm.M(38.0f));
        if (z2) {
            sd0 sd0Var = new sd0((ule) null);
            sd0Var.p(j2dVar.bot);
            cg0Var.g(j2dVar.bot, sd0Var);
        } else {
            ivc ivcVar = lvcVar.manifest;
            if (ivcVar != null && (z4dVar = ivcVar.icon) != null) {
                z = z2;
                rbcVarArr = rbcVarArr2;
                cg0Var.q(au5.p(wyf.c(z4dVar)), "76_76", null, lvcVar.manifest);
                frameLayout.addView(cg0Var, euh.d(76, 76.0f, 49, 0.0f, 32.0f, 0.0f, 0.0f));
                j.addView(frameLayout, euh.o(-1, -2));
                TextView textView2 = new TextView(context);
                textView2.setTypeface(nm.o());
                textView2.setTextSize(1, 20.0f);
                textView2.setGravity(17);
                if (z) {
                    ivc ivcVar2 = lvcVar.manifest;
                    if (ivcVar2 != null) {
                        textView2.setText(fj6.V(null, null, 2131742568, ivcVar2.name));
                    } else {
                        textView2.setText(fj6.M0(2131742567, null));
                    }
                } else {
                    textView2.setText(fj6.V(null, null, 2131742568, faf.r(j2dVar.bot)));
                }
                ane.X(textView2, i4, uleVar);
                j.addView(textView2, euh.t(-2, -2, 49, 36, 16, 36, 0));
                L0 = !z ? j2dVar.domain : nm.L0(qc5Var.b, false);
                if (!TextUtils.isEmpty(L0)) {
                    j.addView(g(context, L0, uleVar), euh.t(-2, -2, 49, 36, 6, 36, 0));
                }
                TextView textView3 = new TextView(context);
                textView3.setTextSize(1, 14.0f);
                textView3.setGravity(17);
                if (!z) {
                    F.g.getClass();
                    if (!w(qc5Var)) {
                        M0 = fj6.M0(2131742571, null);
                        textView3.setText(M0);
                        ane.X(textView3, i4, uleVar);
                        j.addView(textView3, euh.t(-2, -2, 49, 36, 16, 36, 28));
                        FrameLayout frameLayout2 = new FrameLayout(context);
                        j.addView(frameLayout2, euh.k(0.0f, -12.0f, 0.0f, -12.0f, -1, -2));
                        isfVar = new isf(context, R.drawable.wallet_card_qr, 46);
                        isfVar.m(F);
                        isAttachedToWindow = isfVar.isAttachedToWindow();
                        i2 = ex7.i4;
                        if (isAttachedToWindow || (cVar = isfVar.e0) == null) {
                            textView = textView3;
                        } else {
                            textView = textView3;
                            int i5 = isfVar.d0;
                            if (i5 != i || cVar != F) {
                                ex7.f(i5).n(isfVar, i2);
                            }
                        }
                        isfVar.d0 = i;
                        isfVar.e0 = F;
                        if (isfVar.isAttachedToWindow() && isfVar.e0 != null) {
                            ex7.f(i).b(isfVar, i2);
                        }
                        frameLayout2.addView(isfVar);
                        TextView textView4 = new TextView(context);
                        textView4.setTextSize(1, 14.0f);
                        y69.p(textView4, 17, null, 2131742570);
                        ane.X(textView4, yle.t6, uleVar);
                        j.addView(textView4, euh.t(-2, -2, 49, 36, 16, 36, 28));
                        LinearLayout linearLayout = new LinearLayout(context);
                        linearLayout.setOrientation(0);
                        linearLayout.setPadding(nm.M(16.0f), 0, nm.M(16.0f), 0);
                        j.addView(linearLayout, euh.k(0.0f, 0.0f, 0.0f, 16.0f, -1, -2));
                        final w61 w61Var = new w61(uleVar, context, true);
                        w61Var.setRoundRadius(24);
                        w61Var.e();
                        w61Var.setText(fj6.M0(2131742588, null));
                        linearLayout.addView(w61Var, euh.m(1.0f, 0, 44, 0, 6, 0));
                        final w61 h = mob.h(24, uleVar, context, true);
                        h.setText(fj6.M0(2131742572, null));
                        linearLayout.addView(h, euh.m(1.0f, 0, 44, 6, 0, 0));
                        final kt7 kt7Var = new kt7(context, j, uleVar);
                        kt7Var.A0 = new oc5(h, (byte) 0);
                        final boolean z3 = z;
                        final ay6 ay6Var = new ay6(z3, h, F, lvcVar, qc5Var, textView2, cg0Var, textView);
                        final ?? r2 = new ax7() { // from class: wb5
                            @Override // ax7
                            public final void didReceivedNotification(int i6, int i7, Object[] objArr) {
                                if (!z3 && objArr.length > 1) {
                                    Object obj = objArr[1];
                                    if (obj instanceof lvc) {
                                        lvc lvcVar2 = (lvc) obj;
                                        if (lvcVar2.id == lvcVar.id) {
                                            qc5Var.e = lvcVar2;
                                        }
                                    }
                                }
                                ay6Var.run();
                            }
                        };
                        ex7.f(i).a(r2, i2);
                        ay6Var.run();
                        final boolean[] zArr = {false};
                        final rbc[] rbcVarArr3 = rbcVarArr;
                        kt7Var.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: xb5
                            @Override // android.content.DialogInterface.OnDismissListener
                            public final void onDismiss(DialogInterface dialogInterface) {
                                rbc rbcVar;
                                ex7.f(i).n(r2, ex7.i4);
                                boolean[] zArr2 = zArr;
                                if (zArr2[0]) {
                                    return;
                                }
                                zArr2[0] = true;
                                if (!z3 || (rbcVar = rbcVarArr3[0]) == null) {
                                    runnable.run();
                                } else {
                                    ic5Var.a(rbcVar);
                                }
                            }
                        });
                        kt7Var.show();
                        l.setOnClickListener(new yb5(kt7Var, (byte) 0));
                        w61Var.setOnClickListener(new vh3(h, kt7Var, (byte) 24));
                        final rbc[] rbcVarArr4 = rbcVarArr;
                        h.setOnClickListener(new View.OnClickListener() { // from class: zb5
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                c cVar2 = F;
                                uc5 uc5Var = cVar2.g;
                                w61 w61Var2 = w61.this;
                                if (w61Var2.U) {
                                    return;
                                }
                                w61Var2.setLoading(true);
                                w61 w61Var3 = w61Var;
                                w61Var3.setEnabled(false);
                                ImageView imageView = l;
                                imageView.setEnabled(false);
                                ic5 ic5Var2 = new ic5(w61Var2, w61Var3, imageView, kt7Var, uleVar, ay6Var, (byte) 0);
                                if (!z3) {
                                    uc5Var.getClass();
                                    nm.h3(new oj4((Object) uc5Var, (Object) qc5Var, (Object) ic5Var2, (byte) 19));
                                    return;
                                }
                                String A = cVar2.A();
                                byte[] G = cVar2.G();
                                byte[] bArr = G == null ? null : (byte[]) G.clone();
                                kg2 kg2Var = new kg2((Object) rbcVarArr4, (Object) ic5Var2, (byte) 23);
                                uc5Var.getClass();
                                j2d j2dVar2 = j2dVar;
                                if (!j2dVar2.request_wallet || j2dVar2.bot == null || TextUtils.isEmpty(j2dVar2.domain) || !TLObject.hasFlag(j2dVar2.flags, 512) || !TLObject.hasFlag(j2dVar2.flags, 1024) || TextUtils.isEmpty(j2dVar2.tc_client_id) || A == null || bArr == null) {
                                    kg2Var.a(null, "Missing wallet login request data");
                                    return;
                                }
                                try {
                                    JSONArray put = new JSONArray().put(new JSONObject().put("name", "ton_addr")).put(new JSONObject().put("name", "ton_proof").put("payload", "tc-login:" + j2dVar2.bot.id + ":" + j2dVar2.tc_client_id + ":" + j2dVar2.tc_session_id));
                                    gfe gfeVar = new gfe();
                                    gfeVar.dapp_client_id = j2dVar2.tc_client_id;
                                    gfeVar.manifest_url = h50.k(new StringBuilder("https://"), j2dVar2.domain, "/tonconnect-manifest.json");
                                    uc5Var.f.sendRequestTyped(gfeVar, new lc((byte) 0), new rb5(uc5Var, kg2Var, j2dVar2, A, bArr, put, (byte) 2));
                                } catch (JSONException e) {
                                    kg2Var.a(null, uc5.h("prepare OAuth request", e));
                                }
                            }
                        });
                        return kt7Var;
                    }
                }
                M0 = fj6.M0(2131742569, null);
                textView3.setText(M0);
                ane.X(textView3, i4, uleVar);
                j.addView(textView3, euh.t(-2, -2, 49, 36, 16, 36, 28));
                FrameLayout frameLayout22 = new FrameLayout(context);
                j.addView(frameLayout22, euh.k(0.0f, -12.0f, 0.0f, -12.0f, -1, -2));
                isfVar = new isf(context, R.drawable.wallet_card_qr, 46);
                isfVar.m(F);
                isAttachedToWindow = isfVar.isAttachedToWindow();
                i2 = ex7.i4;
                if (isAttachedToWindow) {
                }
                textView = textView3;
                isfVar.d0 = i;
                isfVar.e0 = F;
                if (isfVar.isAttachedToWindow()) {
                    ex7.f(i).b(isfVar, i2);
                }
                frameLayout22.addView(isfVar);
                TextView textView42 = new TextView(context);
                textView42.setTextSize(1, 14.0f);
                y69.p(textView42, 17, null, 2131742570);
                ane.X(textView42, yle.t6, uleVar);
                j.addView(textView42, euh.t(-2, -2, 49, 36, 16, 36, 28));
                LinearLayout linearLayout2 = new LinearLayout(context);
                linearLayout2.setOrientation(0);
                linearLayout2.setPadding(nm.M(16.0f), 0, nm.M(16.0f), 0);
                j.addView(linearLayout2, euh.k(0.0f, 0.0f, 0.0f, 16.0f, -1, -2));
                final w61 w61Var2 = new w61(uleVar, context, true);
                w61Var2.setRoundRadius(24);
                w61Var2.e();
                w61Var2.setText(fj6.M0(2131742588, null));
                linearLayout2.addView(w61Var2, euh.m(1.0f, 0, 44, 0, 6, 0));
                final w61 h2 = mob.h(24, uleVar, context, true);
                h2.setText(fj6.M0(2131742572, null));
                linearLayout2.addView(h2, euh.m(1.0f, 0, 44, 6, 0, 0));
                final kt7 kt7Var2 = new kt7(context, j, uleVar);
                kt7Var2.A0 = new oc5(h2, (byte) 0);
                final boolean z32 = z;
                final ay6 ay6Var2 = new ay6(z32, h2, F, lvcVar, qc5Var, textView2, cg0Var, textView);
                final wb5 r22 = new ax7() { // from class: wb5
                    @Override // ax7
                    public final void didReceivedNotification(int i6, int i7, Object[] objArr) {
                        if (!z32 && objArr.length > 1) {
                            Object obj = objArr[1];
                            if (obj instanceof lvc) {
                                lvc lvcVar2 = (lvc) obj;
                                if (lvcVar2.id == lvcVar.id) {
                                    qc5Var.e = lvcVar2;
                                }
                            }
                        }
                        ay6Var2.run();
                    }
                };
                ex7.f(i).a(r22, i2);
                ay6Var2.run();
                final boolean[] zArr2 = {false};
                final rbc[] rbcVarArr32 = rbcVarArr;
                kt7Var2.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: xb5
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        rbc rbcVar;
                        ex7.f(i).n(r22, ex7.i4);
                        boolean[] zArr22 = zArr2;
                        if (zArr22[0]) {
                            return;
                        }
                        zArr22[0] = true;
                        if (!z32 || (rbcVar = rbcVarArr32[0]) == null) {
                            runnable.run();
                        } else {
                            ic5Var.a(rbcVar);
                        }
                    }
                });
                kt7Var2.show();
                l.setOnClickListener(new yb5(kt7Var2, (byte) 0));
                w61Var2.setOnClickListener(new vh3(h2, kt7Var2, (byte) 24));
                final rbc[] rbcVarArr42 = rbcVarArr;
                h2.setOnClickListener(new View.OnClickListener() { // from class: zb5
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        c cVar2 = F;
                        uc5 uc5Var = cVar2.g;
                        w61 w61Var22 = w61.this;
                        if (w61Var22.U) {
                            return;
                        }
                        w61Var22.setLoading(true);
                        w61 w61Var3 = w61Var2;
                        w61Var3.setEnabled(false);
                        ImageView imageView = l;
                        imageView.setEnabled(false);
                        ic5 ic5Var2 = new ic5(w61Var22, w61Var3, imageView, kt7Var2, uleVar, ay6Var2, (byte) 0);
                        if (!z32) {
                            uc5Var.getClass();
                            nm.h3(new oj4((Object) uc5Var, (Object) qc5Var, (Object) ic5Var2, (byte) 19));
                            return;
                        }
                        String A = cVar2.A();
                        byte[] G = cVar2.G();
                        byte[] bArr = G == null ? null : (byte[]) G.clone();
                        kg2 kg2Var = new kg2((Object) rbcVarArr42, (Object) ic5Var2, (byte) 23);
                        uc5Var.getClass();
                        j2d j2dVar2 = j2dVar;
                        if (!j2dVar2.request_wallet || j2dVar2.bot == null || TextUtils.isEmpty(j2dVar2.domain) || !TLObject.hasFlag(j2dVar2.flags, 512) || !TLObject.hasFlag(j2dVar2.flags, 1024) || TextUtils.isEmpty(j2dVar2.tc_client_id) || A == null || bArr == null) {
                            kg2Var.a(null, "Missing wallet login request data");
                            return;
                        }
                        try {
                            JSONArray put = new JSONArray().put(new JSONObject().put("name", "ton_addr")).put(new JSONObject().put("name", "ton_proof").put("payload", "tc-login:" + j2dVar2.bot.id + ":" + j2dVar2.tc_client_id + ":" + j2dVar2.tc_session_id));
                            gfe gfeVar = new gfe();
                            gfeVar.dapp_client_id = j2dVar2.tc_client_id;
                            gfeVar.manifest_url = h50.k(new StringBuilder("https://"), j2dVar2.domain, "/tonconnect-manifest.json");
                            uc5Var.f.sendRequestTyped(gfeVar, new lc((byte) 0), new rb5(uc5Var, kg2Var, j2dVar2, A, bArr, put, (byte) 2));
                        } catch (JSONException e) {
                            kg2Var.a(null, uc5.h("prepare OAuth request", e));
                        }
                    }
                });
                return kt7Var2;
            }
        }
        z = z2;
        rbcVarArr = rbcVarArr2;
        frameLayout.addView(cg0Var, euh.d(76, 76.0f, 49, 0.0f, 32.0f, 0.0f, 0.0f));
        j.addView(frameLayout, euh.o(-1, -2));
        TextView textView22 = new TextView(context);
        textView22.setTypeface(nm.o());
        textView22.setTextSize(1, 20.0f);
        textView22.setGravity(17);
        if (z) {
        }
        ane.X(textView22, i4, uleVar);
        j.addView(textView22, euh.t(-2, -2, 49, 36, 16, 36, 0));
        if (!z) {
        }
        if (!TextUtils.isEmpty(L0)) {
        }
        TextView textView32 = new TextView(context);
        textView32.setTextSize(1, 14.0f);
        textView32.setGravity(17);
        if (!z) {
        }
        M0 = fj6.M0(2131742569, null);
        textView32.setText(M0);
        ane.X(textView32, i4, uleVar);
        j.addView(textView32, euh.t(-2, -2, 49, 36, 16, 36, 28));
        FrameLayout frameLayout222 = new FrameLayout(context);
        j.addView(frameLayout222, euh.k(0.0f, -12.0f, 0.0f, -12.0f, -1, -2));
        isfVar = new isf(context, R.drawable.wallet_card_qr, 46);
        isfVar.m(F);
        isAttachedToWindow = isfVar.isAttachedToWindow();
        i2 = ex7.i4;
        if (isAttachedToWindow) {
        }
        textView = textView32;
        isfVar.d0 = i;
        isfVar.e0 = F;
        if (isfVar.isAttachedToWindow()) {
        }
        frameLayout222.addView(isfVar);
        TextView textView422 = new TextView(context);
        textView422.setTextSize(1, 14.0f);
        y69.p(textView422, 17, null, 2131742570);
        ane.X(textView422, yle.t6, uleVar);
        j.addView(textView422, euh.t(-2, -2, 49, 36, 16, 36, 28));
        LinearLayout linearLayout22 = new LinearLayout(context);
        linearLayout22.setOrientation(0);
        linearLayout22.setPadding(nm.M(16.0f), 0, nm.M(16.0f), 0);
        j.addView(linearLayout22, euh.k(0.0f, 0.0f, 0.0f, 16.0f, -1, -2));
        final w61 w61Var22 = new w61(uleVar, context, true);
        w61Var22.setRoundRadius(24);
        w61Var22.e();
        w61Var22.setText(fj6.M0(2131742588, null));
        linearLayout22.addView(w61Var22, euh.m(1.0f, 0, 44, 0, 6, 0));
        final w61 h22 = mob.h(24, uleVar, context, true);
        h22.setText(fj6.M0(2131742572, null));
        linearLayout22.addView(h22, euh.m(1.0f, 0, 44, 6, 0, 0));
        final kt7 kt7Var22 = new kt7(context, j, uleVar);
        kt7Var22.A0 = new oc5(h22, (byte) 0);
        final boolean z322 = z;
        final ay6 ay6Var22 = new ay6(z322, h22, F, lvcVar, qc5Var, textView22, cg0Var, textView);
        final wb5 r222 = new ax7() { // from class: wb5
            @Override // ax7
            public final void didReceivedNotification(int i6, int i7, Object[] objArr) {
                if (!z322 && objArr.length > 1) {
                    Object obj = objArr[1];
                    if (obj instanceof lvc) {
                        lvc lvcVar2 = (lvc) obj;
                        if (lvcVar2.id == lvcVar.id) {
                            qc5Var.e = lvcVar2;
                        }
                    }
                }
                ay6Var22.run();
            }
        };
        ex7.f(i).a(r222, i2);
        ay6Var22.run();
        final boolean[] zArr22 = {false};
        final rbc[] rbcVarArr322 = rbcVarArr;
        kt7Var22.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: xb5
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                rbc rbcVar;
                ex7.f(i).n(r222, ex7.i4);
                boolean[] zArr222 = zArr22;
                if (zArr222[0]) {
                    return;
                }
                zArr222[0] = true;
                if (!z322 || (rbcVar = rbcVarArr322[0]) == null) {
                    runnable.run();
                } else {
                    ic5Var.a(rbcVar);
                }
            }
        });
        kt7Var22.show();
        l.setOnClickListener(new yb5(kt7Var22, (byte) 0));
        w61Var22.setOnClickListener(new vh3(h22, kt7Var22, (byte) 24));
        final rbc[] rbcVarArr422 = rbcVarArr;
        h22.setOnClickListener(new View.OnClickListener() { // from class: zb5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                c cVar2 = F;
                uc5 uc5Var = cVar2.g;
                w61 w61Var222 = w61.this;
                if (w61Var222.U) {
                    return;
                }
                w61Var222.setLoading(true);
                w61 w61Var3 = w61Var22;
                w61Var3.setEnabled(false);
                ImageView imageView = l;
                imageView.setEnabled(false);
                ic5 ic5Var2 = new ic5(w61Var222, w61Var3, imageView, kt7Var22, uleVar, ay6Var22, (byte) 0);
                if (!z322) {
                    uc5Var.getClass();
                    nm.h3(new oj4((Object) uc5Var, (Object) qc5Var, (Object) ic5Var2, (byte) 19));
                    return;
                }
                String A = cVar2.A();
                byte[] G = cVar2.G();
                byte[] bArr = G == null ? null : (byte[]) G.clone();
                kg2 kg2Var = new kg2((Object) rbcVarArr422, (Object) ic5Var2, (byte) 23);
                uc5Var.getClass();
                j2d j2dVar2 = j2dVar;
                if (!j2dVar2.request_wallet || j2dVar2.bot == null || TextUtils.isEmpty(j2dVar2.domain) || !TLObject.hasFlag(j2dVar2.flags, 512) || !TLObject.hasFlag(j2dVar2.flags, 1024) || TextUtils.isEmpty(j2dVar2.tc_client_id) || A == null || bArr == null) {
                    kg2Var.a(null, "Missing wallet login request data");
                    return;
                }
                try {
                    JSONArray put = new JSONArray().put(new JSONObject().put("name", "ton_addr")).put(new JSONObject().put("name", "ton_proof").put("payload", "tc-login:" + j2dVar2.bot.id + ":" + j2dVar2.tc_client_id + ":" + j2dVar2.tc_session_id));
                    gfe gfeVar = new gfe();
                    gfeVar.dapp_client_id = j2dVar2.tc_client_id;
                    gfeVar.manifest_url = h50.k(new StringBuilder("https://"), j2dVar2.domain, "/tonconnect-manifest.json");
                    uc5Var.f.sendRequestTyped(gfeVar, new lc((byte) 0), new rb5(uc5Var, kg2Var, j2dVar2, A, bArr, put, (byte) 2));
                } catch (JSONException e) {
                    kg2Var.a(null, uc5.h("prepare OAuth request", e));
                }
            }
        });
        return kt7Var22;
    }

    public static LinearLayout F(Context context, String str, ule uleVar) {
        LinearLayout j = y69.j(context, 1);
        int M = nm.M(16.0f);
        int i = yle.X5;
        ShapeDrawable Z = yle.Z(M, yle.u0(i, uleVar));
        wme M2 = ane.M(i);
        j.setBackground(Z);
        ane.j(j, Z, M2, null, uleVar);
        bm5 bm5Var = new bm5(context, uleVar);
        bm5Var.setText(str);
        j.addView(bm5Var, euh.o(-1, -2));
        return j;
    }

    public static void G(String str, JSONObject jSONObject) {
        H(str, jSONObject);
        switch (x(TeXSymbolParser.TYPE_ATTR, jSONObject)) {
            case "binary":
                String x = x("bytes", jSONObject);
                if (!x.matches("[A-Za-z0-9+/]*={0,2}") || !Base64.encodeToString(Base64.decode(x, 2), 2).replace("=", "").equals(x.replace("=", ""))) {
                    ej6.j("Invalid base64 data");
                    break;
                }
                break;
            case "cell":
                x("schema", jSONObject);
                if (!WalletEngine2.isValidCellBoc(x("cell", jSONObject))) {
                    ej6.j("Invalid data cell");
                    break;
                }
                break;
            case "text":
                x("text", jSONObject);
                break;
            default:
                ej6.j("Unknown signing data type");
                break;
        }
    }

    public static void H(String str, JSONObject jSONObject) {
        if (jSONObject.has("network") && !"-239".equals(x("network", jSONObject))) {
            ej6.j("Wrong network");
        } else {
            if (!jSONObject.has("from") || WalletEngine2.sameTonConnectAddress(x("from", jSONObject), str)) {
                return;
            }
            ej6.j("Wrong signer");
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
            ej6.j("Invalid or expired transaction");
            return;
        }
        if (jSONObject.has("items")) {
            ej6.j("Structured transactions are not supported");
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
            sc5 sc5Var = new sc5(jSONArray.getJSONObject(i2));
            long j2 = sc5Var.e;
            long j3 = j + j2;
            if (!((j2 ^ j) < 0) && !((j ^ j3) >= 0)) {
                throw new ArithmeticException();
            }
            arrayList.add(sc5Var);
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
        to2 to2Var = new to2(R.drawable.wallet_gram_small, 2);
        to2Var.d = false;
        to2Var.c(nm.M(16.0f));
        spannableStringBuilder.setSpan(to2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    public static LinearLayout b(Context context, CharSequence charSequence, CharSequence charSequence2, SpannableStringBuilder spannableStringBuilder, String str, ule uleVar) {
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
        linearLayout.addView(imageView, euh.q(46, 46, 0.0f, 16, 0, 0, 12, 0));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(48);
        TextView textView = new TextView(context);
        nu8.w(textView, 1, 16.0f);
        int i = yle.A6;
        ane.X(textView, i, uleVar);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        textView.setText(charSequence);
        LinearLayout.LayoutParams o = euh.o(-1, -2);
        o.weight = 0.0f;
        linearLayout2.addView(textView, o);
        if (!TextUtils.isEmpty(charSequence2)) {
            TextView k = y69.k(context, 1, 14.0f);
            ane.X(k, yle.t6, uleVar);
            k.setSingleLine(true);
            k.setEllipsize(TextUtils.TruncateAt.END);
            k.setText(charSequence2);
            linearLayout2.addView(k, euh.k(0.0f, 3.0f, 0.0f, 0.0f, -1, -2));
        }
        if (!TextUtils.isEmpty(str)) {
            TextView textView2 = new TextView(context);
            db7 db7Var = new db7(0, false, false, null);
            db7Var.x = false;
            db7Var.w = Integer.valueOf(yle.u0(yle.Sl, uleVar));
            textView2.setBackground(db7Var);
            textView2.setPadding(nm.M(19.0f), nm.M(9.0f), nm.M(15.0f), nm.M(8.0f));
            textView2.setTextSize(1, 15.0f);
            ane.X(textView2, i, uleVar);
            textView2.setMaxLines(2);
            textView2.setText(str);
            linearLayout2.addView(textView2, euh.k(0.0f, 6.0f, 0.0f, 0.0f, -2, -2));
        }
        linearLayout.addView(linearLayout2, euh.p(0, -2, 1.0f, 16));
        if (!TextUtils.isEmpty(spannableStringBuilder)) {
            TextView textView3 = new TextView(context);
            textView3.setTypeface(nm.o());
            textView3.setTextSize(1, 14.0f);
            textView3.setGravity(21);
            textView3.setText(spannableStringBuilder);
            if (spannableStringBuilder.toString().startsWith("+")) {
                i = yle.dk;
            }
            ane.X(textView3, i, uleVar);
            linearLayout.addView(textView3, euh.q(-2, -2, 0.0f, 16, 8, 0, 0, 0));
        }
        return linearLayout;
    }

    public static JSONObject f(pa5 pa5Var, lvc lvcVar, String str, byte[] bArr, byte[] bArr2, int i) {
        if (lvcVar.client_id == null) {
            ej6.j("Missing registered session key");
            return null;
        }
        JSONObject c = j0i.c(WalletEngine2.tonConnectCrypto(pa5Var, lvcVar, str, bArr, new JSONObject().put("decrypt", Base64.encodeToString(bArr2, 2))).getString("plaintext"));
        Object obj = c.get("id");
        if (!(obj instanceof String) || !((String) obj).matches("[\\x20-\\x7e]{1,100}")) {
            ej6.j("Request ID must contain 1–100 printable ASCII characters");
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
                JSONObject c2 = j0i.c(jSONArray.getString(0));
                I(c2, str, i);
                c.put("transaction", c2);
            } else if (!"signData".equals(string)) {
                c.put("errorCode", 400).put("errorMessage", "Method is not supported");
            } else {
                if (jSONArray.length() != 1 || !(jSONArray.get(0) instanceof String)) {
                    throw new IllegalArgumentException("Expected one JSON data parameter");
                }
                JSONObject c3 = j0i.c(jSONArray.getString(0));
                G(str, c3);
                c.put("data", c3);
            }
        } catch (Exception e) {
            c.put("errorCode", 1).put("errorMessage", e.getMessage());
        }
        if (lvcVar.closed || lvcVar.closing || lvcVar.pending || lvcVar.manifest == null) {
            c.put("errorCode", 100).put("errorMessage", "Unknown app");
        }
        return c;
    }

    public static TextView g(Context context, String str, ule uleVar) {
        TextView textView = new TextView(context);
        nu8.w(textView, 1, 14.0f);
        ane.X(textView, yle.xi, uleVar);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) str);
        textView.setText(spannableStringBuilder);
        return textView;
    }

    public static String h(String str, Exception exc) {
        ug4.e("[gram-wallet] TON Connect ".concat(str), exc);
        String message = exc.getMessage();
        return (message == null || message.isEmpty()) ? exc.getClass().getSimpleName() : message;
    }

    public static SpannableStringBuilder j(long j) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        SpannableString spannableString = new SpannableString("GRAM");
        spannableString.setSpan(new to2(R.drawable.wallet_gram_large, 0), 0, spannableString.length(), 33);
        spannableStringBuilder.append((CharSequence) spannableString).append((CharSequence) " ");
        spannableStringBuilder.append((CharSequence) c.u(-j, true)).append((CharSequence) " ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) fj6.M0(2131749175, null));
        spannableStringBuilder.setSpan(new ForegroundColorSpan(-9577217), length, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    public static String k(long j, long j2) {
        StringBuilder o = nu8.o(j, "tonconnect_reply.", ".");
        o.append(j2);
        return o.toString();
    }

    public static void m(String str, String str2) {
        if (str2 != null) {
            ug4.d("[gram-wallet] TON Connect " + str + ": " + str2);
        }
    }

    public static String n(String str) {
        URI create = URI.create(str);
        if ("https".equalsIgnoreCase(create.getScheme()) && create.getHost() != null) {
            return create.getHost().toLowerCase(Locale.ROOT);
        }
        ej6.j("Manifest URL must use HTTPS and include a host");
        return null;
    }

    public static void q(Context context, int i, long j, int i2, ule uleVar, xc6 xc6Var) {
        c F = c.F(i);
        uc5 uc5Var = F.g;
        ac5 ac5Var = new ac5(context, i, F, uleVar, xc6Var);
        if (uc5Var.h || uc5Var.g != null) {
            ac5Var.a(null, "A TON Connect request is already open");
            return;
        }
        String string = mk7.w1(uc5Var.a).d4.getString(k(j, i2), null);
        if (string == null) {
            uc5Var.h = true;
            uc5Var.b.H0(new ef7((Object) uc5Var, j, (Object) ac5Var, i2, (byte) 6));
            return;
        }
        uc5Var.h = true;
        ca5 ca5Var = new ca5((Object) uc5Var, (Object) ac5Var, (byte) 5);
        try {
            uc5Var.E(j, i2, new JSONObject(string), ca5Var);
        } catch (Exception e) {
            ca5Var.a(h("restore response", e));
        }
    }

    public static zzf r(pa5 pa5Var, lvc lvcVar, String str, byte[] bArr, String str2, String str3, String str4, cmd cmdVar, int i) {
        JSONObject c = j0i.c(str2);
        if (!str3.equals(c.getString("manifestUrl"))) {
            ej6.j("Manifest URL changed");
            return null;
        }
        String n = n(str3);
        ivc ivcVar = lvcVar.manifest;
        if (ivcVar != null && n.equals(n(ivcVar.url))) {
            return s(pa5Var, lvcVar, str, bArr, c.getJSONArray("items"), n, str4, cmdVar, i);
        }
        ej6.j("Manifest domain does not match the connection request");
        return null;
    }

    public static zzf s(pa5 pa5Var, lvc lvcVar, String str, byte[] bArr, JSONArray jSONArray, String str2, String str3, cmd cmdVar, int i) {
        JSONObject jSONObject;
        String str4;
        int i2;
        String str5;
        String str6;
        pa5 pa5Var2 = pa5Var;
        JSONArray jSONArray2 = jSONArray;
        if (jSONArray2.length() == 0) {
            ej6.j("Empty connect request");
            return null;
        }
        String str7 = "account";
        JSONObject put = new JSONObject().put("account", cmdVar != null);
        HashSet hashSet = new HashSet();
        int i3 = 0;
        while (true) {
            String str8 = "ton_proof";
            s4d s4dVar = null;
            String str9 = "ton_addr";
            if (i3 >= jSONArray2.length()) {
                if (!hashSet.contains("ton_addr")) {
                    ej6.j("Missing ton_addr item");
                    return null;
                }
                if (cmdVar != null) {
                    put.put("challenge", Base64.encodeToString(cmdVar.challenge, 2));
                }
                JSONObject jSONObject2 = WalletEngine2.tonConnectCrypto(pa5Var2, lvcVar, str, bArr, put);
                if (cmdVar == null) {
                    return new zzf(jSONObject2);
                }
                if (cmdVar.event_id < 0) {
                    ej6.j("Invalid connect event ID");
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
                        JSONObject jSONObject4 = WalletEngine2.tonConnectCrypto(pa5Var2, lvcVar, str, bArr, new JSONObject().put("proofDomain", str2).put("proofPayload", string2).put("timestamp", i));
                        str5 = str7;
                        s4d s4dVar2 = new s4d();
                        s4dVar2.timestamp = i;
                        str6 = str8;
                        jSONObject = jSONObject2;
                        s4dVar2.signature = Base64.decode(jSONObject4.getString("signature"), 2);
                        jSONArray3.put(new JSONObject().put("name", string).put("proof", new JSONObject().put("timestamp", i).put("domain", new JSONObject().put("lengthBytes", str2.getBytes(StandardCharsets.UTF_8).length).put("value", str2)).put("payload", string2).put("signature", jSONObject4.getString("signature"))));
                        s4dVar = s4dVar2;
                    } else {
                        jSONObject = jSONObject2;
                        str4 = str9;
                        i2 = i4;
                        str5 = str7;
                        str6 = str8;
                        jSONArray3.put(new JSONObject().put("name", string).put("error", new JSONObject().put("code", 400).put("message", "Method is not supported")));
                    }
                    i4 = i2 + 1;
                    pa5Var2 = pa5Var;
                    jSONArray2 = jSONArray;
                    str9 = str4;
                    str7 = str5;
                    str8 = str6;
                    jSONObject2 = jSONObject;
                }
                JSONObject jSONObject5 = jSONObject2;
                JSONObject put2 = new JSONObject().put("event", "connect").put("id", cmdVar.event_id).put("payload", new JSONObject().put("items", jSONArray3).put("device", new JSONObject().put("platform", "android").put("appName", "telegram").put("appVersion", z21.c).put("maxProtocolVersion", 2).put("features", new JSONArray().put(new JSONObject().put("name", "SendTransaction").put("maxMessages", ex7.d4)).put(new JSONObject().put("name", "SignMessage").put("maxMessages", ex7.d4)).put(new JSONObject().put("name", "SignData").put("types", new JSONArray().put("text").put("binary").put("cell"))))));
                if (str3 != null) {
                    put2.put("response", new JSONObject().put("error", new JSONObject().put("code", 400).put("message", "Embedded request is not supported")));
                }
                JSONObject jSONObject6 = WalletEngine2.tonConnectCrypto(pa5Var, lvcVar, str, bArr, new JSONObject().put("encrypt", put2));
                jSONObject6.put("challengeAnswer", jSONObject5.getString("challengeAnswer"));
                zzf zzfVar = new zzf(jSONObject6);
                zzfVar.e = s4dVar;
                return zzfVar;
            }
            JSONObject jSONObject7 = jSONArray2.getJSONObject(i3);
            int i5 = i3;
            if (!hashSet.add(jSONObject7.getString("name"))) {
                ej6.j("Duplicate connect item");
                return null;
            }
            if ("ton_addr".equals(jSONObject7.getString("name")) && jSONObject7.has("network") && !"-239".equals(jSONObject7.getString("network"))) {
                ej6.j("Requested network does not match the wallet network");
                return null;
            }
            if ("ton_proof".equals(jSONObject7.getString("name"))) {
                if (str2.replaceFirst("\\.$", "").equals("telegram.org")) {
                    ej6.j("The telegram.org proof domain is reserved for wallet import");
                    return null;
                }
                jSONObject7.getString("payload");
            }
            i3 = i5 + 1;
        }
    }

    public static zzf t(pa5 pa5Var, lvc lvcVar, String str, byte[] bArr, long j) {
        if (j < 0 || lvcVar.client_id == null) {
            ej6.j("Invalid disconnect session or event ID");
            return null;
        }
        return new zzf(WalletEngine2.tonConnectCrypto(pa5Var, lvcVar, str, bArr, new JSONObject().put("encrypt", new JSONObject().put("event", "disconnect").put("id", j).put("payload", new JSONObject()))));
    }

    public static TextView v(Context context, CharSequence charSequence, int i, ule uleVar) {
        TextView textView = new TextView(context);
        textView.setText(charSequence);
        textView.setTextSize(1, i);
        ane.X(textView, yle.A6, uleVar);
        textView.setGravity(17);
        return textView;
    }

    public static boolean w(qc5 qc5Var) {
        if (qc5Var != null) {
            try {
                JSONArray jSONArray = j0i.c(qc5Var.a).getJSONArray("items");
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
        ej6.j(str.concat(" must be a string"));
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
        StringBuilder p = nu8.p("[gram-wallet] TON Connect ", str, ": ");
        p.append(tL_error == null ? "" : mob.k(new StringBuilder("code="), tL_error.code, " "));
        p.append(str2);
        ug4.d(p.toString());
        return str2;
    }

    public final boolean A(rc5 rc5Var) {
        if (rc5Var.q) {
            return false;
        }
        String str = rc5Var.h;
        c cVar = this.b;
        return Objects.equals(str, cVar.A()) && Arrays.equals(rc5Var.g, cVar.G());
    }

    public final void B(rc5 rc5Var, pa5 pa5Var, ubf ubfVar) {
        WalletEngine2 walletEngine2 = this.b.b;
        if (walletEngine2 != null) {
            boolean A = A(rc5Var);
            int i = rc5Var.b;
            lvc lvcVar = rc5Var.a;
            if (A && !i(rc5Var)) {
                String string = mk7.w1(this.a).d4.getString(k(lvcVar.id, i).concat(".transfer"), null);
                if (string == null) {
                    walletEngine2.prepareTonConnectTransfer(pa5Var, rc5Var.f, "ton-connect:" + lvcVar.id + ":" + i, new ew0((Object) this, (Object) rc5Var, (Object) pa5Var, (Object) ubfVar, (byte) 9));
                    return;
                }
                try {
                    JSONObject jSONObject = new JSONObject(string);
                    bfe bfeVar = new bfe();
                    bfeVar.user_id = new ubc();
                    bfeVar.data_normal = Base64.decode(jSONObject.getString("boc"), 2);
                    bfeVar.random_id = jSONObject.getLong("randomId");
                    this.f.sendRequestTyped(bfeVar, new lc((byte) 0), new ao1(this, ubfVar, rc5Var, pa5Var, bfeVar, (byte) 5));
                    return;
                } catch (Exception e) {
                    ubfVar.a(h("restore transfer", e));
                    return;
                }
            }
        }
        y(rc5Var, pa5Var, null, 0, "Wallet unavailable or request expired", ubfVar);
    }

    public final void E(long j, int i, JSONObject jSONObject, ubf ubfVar) {
        lfe lfeVar = new lfe();
        lfeVar.session_id = j;
        lfeVar.msg_id = i;
        lfeVar.trace_id = jSONObject.optString("traceId", null);
        lfeVar.body = Base64.decode(jSONObject.optString("body"), 2);
        this.f.sendRequestTyped(lfeVar, new lc((byte) 0), new fi(this, ubfVar, jSONObject, j, i));
    }

    public final boolean c(qc5 qc5Var, lvc lvcVar, String str, byte[] bArr) {
        ivc ivcVar;
        lvc lvcVar2 = qc5Var.e;
        if (lvcVar2.closed || lvcVar2.closing || lvcVar2.manifest_error != null || (ivcVar = lvcVar2.manifest) == null || !Objects.equals(ivcVar.url, lvcVar.manifest.url) || !Objects.equals(qc5Var.e.manifest.name, lvcVar.manifest.name)) {
            return false;
        }
        z4d z4dVar = qc5Var.e.manifest.icon;
        z4d z4dVar2 = lvcVar.manifest.icon;
        if ((z4dVar != z4dVar2 && (z4dVar == null || z4dVar2 == null || !Objects.equals(z4dVar.url, z4dVar2.url))) || !Arrays.equals(qc5Var.e.nonce, lvcVar.nonce)) {
            return false;
        }
        c cVar = this.b;
        return str.equals(cVar.A()) && Arrays.equals(bArr, cVar.G());
    }

    public final void d(int i, long j, ubf ubfVar) {
        long j2 = i;
        mk7.w1(this.a).d4.edit().remove(k(j, j2)).remove(k(j, j2).concat(".transfer")).apply();
        rc5 rc5Var = this.g;
        if (rc5Var != null && rc5Var.a.id == j && rc5Var.b == i) {
            rc5Var.n = true;
        }
        ubfVar.a(null);
    }

    public final void e(rc5 rc5Var, boolean z, ubf ubfVar) {
        boolean z2 = rc5Var.m;
        lvc lvcVar = rc5Var.a;
        if (z2) {
            return;
        }
        if (rc5Var.n || i(rc5Var) || !A(rc5Var) || !(z || rc5Var.l >= 0 || "disconnect".equals(rc5Var.e) || rc5Var.p)) {
            ubfVar.a("Request expired, was processed, or the wallet changed");
            return;
        }
        rc5Var.m = true;
        xi7 xi7Var = new xi7(this, rc5Var, ubfVar, (byte) 26);
        String string = mk7.w1(this.a).d4.getString(k(lvcVar.id, rc5Var.b), null);
        if (string == null) {
            this.b.H(true, false, false, new aa5(this, xi7Var, rc5Var, z, (byte) 1));
            return;
        }
        try {
            try {
                E(lvcVar.id, rc5Var.b, new JSONObject(string), xi7Var);
            } catch (Exception e) {
                e = e;
                xi7Var = xi7Var;
                xi7Var.a(h("restore response", e));
            }
        } catch (Exception e2) {
            e = e2;
        }
    }

    public final boolean i(rc5 rc5Var) {
        long currentTime = this.f.getCurrentTime();
        if (rc5Var.c <= currentTime) {
            return true;
        }
        tc5 tc5Var = rc5Var.f;
        if (tc5Var == null) {
            return false;
        }
        long j = tc5Var.a;
        return j != 0 && j <= currentTime;
    }

    public final /* synthetic */ void l(lvc lvcVar, String str, a82 a82Var) {
        if (this.c.remove(Long.valueOf(lvcVar.id))) {
            if (str == null) {
                Collection.-EL.removeIf(this.d, new vb5(lvcVar, (byte) 1));
                this.b.Z();
            }
            a82Var.a(str);
        }
    }

    public final void o(int i, long j) {
        rc5 rc5Var = this.g;
        if (rc5Var == null || rc5Var.a.id != j || rc5Var.b != i || rc5Var.m) {
            return;
        }
        rc5Var.n = true;
        Runnable runnable = rc5Var.r;
        if (runnable != null) {
            runnable.run();
        }
    }

    public final void p(lvc lvcVar) {
        ivc ivcVar;
        ivc ivcVar2;
        z4d z4dVar;
        z4d z4dVar2;
        vb5 vb5Var = new vb5(lvcVar, (byte) 0);
        ArrayList arrayList = this.d;
        Collection.-EL.removeIf(arrayList, vb5Var);
        if (!lvcVar.closed) {
            arrayList.add(lvcVar);
        }
        rc5 rc5Var = this.g;
        if (rc5Var != null) {
            lvc lvcVar2 = rc5Var.a;
            if (lvcVar2.id == lvcVar.id && (lvcVar.closed || lvcVar.closing || !Objects.equals(lvcVar.client_id, lvcVar2.client_id) || !Arrays.equals(lvcVar.nonce, lvcVar2.nonce) || (ivcVar = lvcVar.manifest) == null || (ivcVar2 = lvcVar2.manifest) == null || !Objects.equals(ivcVar.url, ivcVar2.url) || !Objects.equals(lvcVar.manifest.name, lvcVar2.manifest.name) || ((z4dVar = lvcVar.manifest.icon) != (z4dVar2 = lvcVar2.manifest.icon) && (z4dVar == null || z4dVar2 == null || !Objects.equals(z4dVar.url, z4dVar2.url))))) {
                rc5Var.q = true;
                o(rc5Var.b, lvcVar.id);
            }
        }
        ex7.f(this.a).k(ex7.i4, this.b, lvcVar);
    }

    public final void u(rc5 rc5Var) {
        rc5Var.r = null;
        if (rc5Var.m || this.g != rc5Var) {
            return;
        }
        this.g = null;
    }

    public final void y(rc5 rc5Var, pa5 pa5Var, Object obj, int i, String str, ubf ubfVar) {
        Utilities.e.b(new bv((Object) this, (Object) rc5Var, i, obj, (Object) str, (Object) pa5Var, (Object) ubfVar, (byte) 6));
    }
}
