// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.o;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public abstract class sv7 {
    public static ly0 a;

    public static c41 a() {
        Context context;
        Context context2;
        e S = LaunchActivity.S();
        HashSet hashSet = vx0.b1;
        if (!hashSet.isEmpty()) {
            Iterator it = hashSet.iterator();
            vx0 vx0Var = null;
            while (it.hasNext()) {
                vx0 vx0Var2 = (vx0) it.next();
                if (vx0Var2.a1) {
                    vx0Var = vx0Var2;
                }
            }
            if (vx0Var != null) {
                if (S == null || S.getParentActivity() == null) {
                    context2 = LaunchActivity.H1;
                    if (context2 == null) {
                        context2 = a.b;
                    }
                } else {
                    context2 = S.getParentActivity();
                }
                return new c41(n21.a(context2), null);
            }
        }
        HashSet hashSet2 = o.d1;
        if (!hashSet2.isEmpty()) {
            Iterator it2 = hashSet2.iterator();
            o oVar = null;
            while (it2.hasNext()) {
                o oVar2 = (o) it2.next();
                if (oVar2.W) {
                    oVar = oVar2;
                }
            }
            if (oVar != null) {
                if (S == null || S.getParentActivity() == null) {
                    context = LaunchActivity.H1;
                    if (context == null) {
                        context = a.b;
                    }
                } else {
                    context = S.getParentActivity();
                }
                return new c41(n21.a(context), null);
            }
        }
        return (S == null || S.getLastSheet() == null || S.getLastSheet().j() == null) ? c41.b0(S) : S.getLastSheet().j();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v26 */
    /* JADX WARN: Type inference failed for: r8v27, types: [java.lang.String, stb] */
    /* JADX WARN: Type inference failed for: r8v28 */
    public static void b(boolean z, int i, TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth, TLRPC.UrlAuthResult urlAuthResult, String str, TLRPC.UrlAuthResult urlAuthResult2, String str2, boolean z2, pw0 pw0Var) {
        final Context context;
        stb stbVar;
        String str3;
        boolean z3;
        ?? r8;
        boolean z4;
        uqb uqbVar;
        String str4;
        b61 b61Var;
        b61 b61Var2;
        ArrayList arrayList;
        e S;
        String str5;
        e S2;
        Context context2;
        if (urlAuthResult instanceof TLRPC.TL_urlAuthResultAccepted) {
            TLRPC.TL_urlAuthResultAccepted tL_urlAuthResultAccepted = (TLRPC.TL_urlAuthResultAccepted) urlAuthResult;
            if (pw0Var == null || (!TextUtils.isEmpty(tL_messages_requestUrlAuth.in_app_origin) && TextUtils.equals(pw0Var.getOriginHost(), tL_messages_requestUrlAuth.in_app_origin))) {
                if (!TextUtils.isEmpty(tL_urlAuthResultAccepted.url)) {
                    if (pw0Var != null) {
                        pw0Var.v("oauth_result_confirmed", pw0.x(tL_urlAuthResultAccepted.url, "result_url"));
                        return;
                    }
                    e S3 = LaunchActivity.S();
                    if (S3 != null) {
                        l11.w(S3.getContext(), tL_urlAuthResultAccepted.url, true);
                        return;
                    }
                    return;
                }
                boolean z5 = urlAuthResult2 instanceof TLRPC.TL_urlAuthResultRequest;
                if (z5) {
                    TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = (TLRPC.TL_urlAuthResultRequest) urlAuthResult2;
                    str5 = tL_urlAuthResultRequest.is_app ? !TextUtils.isEmpty(tL_urlAuthResultRequest.verified_app_name) ? tL_urlAuthResultRequest.verified_app_name : qf6.M0(2131743464, null) : tL_urlAuthResultRequest.domain;
                } else {
                    str5 = null;
                }
                if (!TextUtils.isEmpty(str5)) {
                    a().I(R.raw.contact_check, qf6.M0(2131753111, null), pl.N2(wtb.w0(null, wtb.xj, false), qf6.a0(null, null, (z5 && ((TLRPC.TL_urlAuthResultRequest) urlAuthResult2).request_phone_number && !z2) != false ? 2131753110 : 2131753112, str5))).j();
                }
                if (pw0Var != null) {
                    pw0Var.v("oauth_result_confirmed", pw0.x(null, "result_url"));
                    return;
                } else {
                    if (!z || (S2 = LaunchActivity.S()) == null || (context2 = S2.getContext()) == null) {
                        return;
                    }
                    pl.f3(new zg1(context2, (byte) 5), 800L);
                    return;
                }
            }
            return;
        }
        if (urlAuthResult instanceof TLRPC.TL_urlAuthResultDefault) {
            if (pw0Var != null) {
                return;
            }
            if (TextUtils.isEmpty(tL_messages_requestUrlAuth.url)) {
                if (TextUtils.isEmpty(str) || (S = LaunchActivity.S()) == null) {
                    return;
                }
                rj.n0(S, str, false, urlAuthResult2 == null);
                return;
            }
            e S4 = LaunchActivity.S();
            if (S4 != null) {
                rj.n0(S4, tL_messages_requestUrlAuth.url, false, urlAuthResult2 == null);
                return;
            }
            return;
        }
        if (urlAuthResult instanceof TLRPC.TL_urlAuthResultRequest) {
            final TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest2 = (TLRPC.TL_urlAuthResultRequest) urlAuthResult;
            final e S5 = LaunchActivity.S();
            if (S5 == null || (context = S5.getContext()) == null) {
                return;
            }
            stb resourceProvider = S5.getResourceProvider();
            ly0 g = ep9.g(1, S5.getResourceProvider(), context, false);
            FrameLayout frameLayout = new FrameLayout(context);
            g.N = frameLayout;
            ArrayList arrayList2 = new ArrayList();
            boolean isTestBackend = ConnectionsManager.getInstance(i).isTestBackend();
            arrayList2.clear();
            for (int i2 = 0; i2 < 4; i2++) {
                if (ygc.h(i2).o() && ConnectionsManager.getInstance(i2).isTestBackend() == isTestBackend) {
                    arrayList2.add(Integer.valueOf(i2));
                }
            }
            Collections.sort(arrayList2, new pq7(r14 ? (byte) 1 : (byte) 0));
            boolean z6 = tL_messages_requestUrlAuth.peer != null;
            boolean z7 = tL_urlAuthResultRequest2.is_app;
            FrameLayout frameLayout2 = new FrameLayout(context);
            FrameLayout frameLayout3 = new FrameLayout(context);
            int M = pl.M(14.0f);
            int i3 = wtb.i5;
            Drawable b0 = wtb.b0(M, S5.getThemedColor(i3));
            qub M2 = uub.M(i3);
            frameLayout3.setBackground(b0);
            uub.j(frameLayout3, b0, M2, null, resourceProvider);
            bf0 bf0Var = new bf0(context);
            bf0Var.setRoundRadius(pl.M(14.0f));
            bf0Var.getImageReceiver().B0 = true;
            pc0 pc0Var = new pc0((stb) null);
            final int[] iArr = {i};
            TLRPC.User f = ygc.h(iArr[0]).f();
            pc0Var.q(f);
            bf0Var.g(f, pc0Var);
            frameLayout3.addView(bf0Var, sye.e(28, 28, es7.z1));
            ImageView imageView = new ImageView(context);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            int i4 = wtb.r5;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            uub.s(imageView, i4, resourceProvider, mode);
            imageView.setImageResource(R.drawable.arrows_select);
            frameLayout3.addView(imageView, sye.d(18, 18.0f, 21, 0.0f, 0.0f, 4.0f, 0.0f));
            frameLayout2.addView(frameLayout3, sye.e(52, 28, 17));
            ArrayList arrayList3 = arrayList2;
            frameLayout2.setPadding(pl.M(8.0f), pl.M(4.0f), pl.M(8.0f), 0);
            frameLayout.addView(frameLayout2, sye.q(-2, -2, 0.0f, 51, 6, 4, 6, 0));
            d5f.a(frameLayout2);
            if (arrayList3.size() <= 1 || tL_messages_requestUrlAuth.peer != null) {
                frameLayout2.setVisibility(8);
            }
            LinearLayout i5 = ep9.i(context, 1);
            frameLayout.addView(i5, sye.e(-1, -1, es7.D1));
            bf0 bf0Var2 = new bf0(context);
            bf0Var2.setRoundRadius(pl.M(40.0f));
            pc0 pc0Var2 = new pc0((stb) null);
            pc0Var2.q(tL_urlAuthResultRequest2.bot);
            bf0Var2.g(tL_urlAuthResultRequest2.bot, pc0Var2);
            i5.addView(bf0Var2, sye.t(80, 80, 49, 0, 21, 0, 16));
            if (!tL_urlAuthResultRequest2.is_app) {
                stbVar = null;
                str3 = tL_urlAuthResultRequest2.domain;
            } else if (TextUtils.isEmpty(tL_urlAuthResultRequest2.verified_app_name)) {
                stbVar = null;
                str3 = qf6.M0(2131743464, null);
            } else {
                str3 = tL_urlAuthResultRequest2.verified_app_name;
                stbVar = null;
            }
            int i6 = wtb.j5;
            TextView b = t6f.b(context, 20.0f, i6, true, stbVar);
            b.setGravity(17);
            final String str6 = str3;
            b.setText(pl.O2(qf6.a0(null, null, 2131753098, str3), wtb.Fi, S5.getResourceProvider(), null, false));
            i5.addView(b, sye.s(-1, -2, 49, 32.0f, 0.0f, 32.0f, 9.66f));
            TextView b2 = t6f.b(context, 14.0f, i6, false, null);
            b2.setGravity(17);
            b2.setText(pl.U2(qf6.M0(z7 ? 2131753119 : z6 ? 2131753117 : 2131753099, null)));
            i5.addView(b2, sye.t(-1, -2, 49, 32, 0, 32, 24));
            if (TextUtils.isEmpty(tL_urlAuthResultRequest2.platform) && TextUtils.isEmpty(tL_urlAuthResultRequest2.browser) && TextUtils.isEmpty(tL_urlAuthResultRequest2.region) && TextUtils.isEmpty(tL_urlAuthResultRequest2.ip)) {
                z3 = z7;
            } else {
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setClipToPadding(false);
                linearLayout.setClipChildren(false);
                linearLayout.setOrientation(1);
                int M3 = pl.M(16.0f);
                int i7 = wtb.d6;
                Drawable d0 = wtb.d0(M3, S5.getThemedColor(i7));
                qub M4 = uub.M(i7);
                linearLayout.setBackground(d0);
                uub.j(linearLayout, d0, M4, null, resourceProvider);
                i5.addView(linearLayout, sye.t(-1, -2, 55, 9, -3, 9, -3));
                if (TextUtils.isEmpty(tL_urlAuthResultRequest2.platform) && TextUtils.isEmpty(tL_urlAuthResultRequest2.browser)) {
                    z3 = z7;
                } else {
                    LinearLayout i8 = ep9.i(context, 0);
                    ImageView imageView2 = new ImageView(context);
                    imageView2.setImageResource(R.drawable.msg2_devices);
                    uub.s(imageView2, i6, resourceProvider, mode);
                    i8.addView(imageView2, sye.t(24, 24, 19, 17, 0, 20, 0));
                    LinearLayout linearLayout2 = new LinearLayout(context);
                    linearLayout2.setOrientation(1);
                    i8.addView(linearLayout2, sye.s(-1, -2, 55, 0.0f, 10.66f, 20.0f, 11.0f));
                    TextView b3 = t6f.b(context, 16.0f, i6, false, null);
                    b3.setText(TextUtils.isEmpty(tL_urlAuthResultRequest2.platform) ? "—" : tL_urlAuthResultRequest2.platform);
                    linearLayout2.addView(b3, sye.s(-1, -2, 55, 0.0f, 0.0f, 0.0f, 4.33f));
                    TextView b4 = t6f.b(context, 13.0f, wtb.y6, false, null);
                    b4.setText(TextUtils.isEmpty(tL_urlAuthResultRequest2.browser) ? "—" : tL_urlAuthResultRequest2.browser);
                    z3 = z7;
                    linearLayout2.addView(b4, sye.r(-1, -2, 55));
                    linearLayout.addView(i8, sye.o(-1, -2));
                }
                if (TextUtils.isEmpty(tL_urlAuthResultRequest2.region) && TextUtils.isEmpty(tL_urlAuthResultRequest2.ip)) {
                    r8 = 0;
                    z4 = false;
                } else {
                    LinearLayout i9 = ep9.i(context, 0);
                    ImageView imageView3 = new ImageView(context);
                    imageView3.setImageResource(R.drawable.msg2_language);
                    uub.s(imageView3, i6, resourceProvider, mode);
                    i9.addView(imageView3, sye.t(24, 24, 19, 17, 0, 20, 0));
                    LinearLayout linearLayout3 = new LinearLayout(context);
                    linearLayout3.setOrientation(1);
                    i9.addView(linearLayout3, sye.s(-1, -2, 55, 0.0f, 10.66f, 20.0f, 11.0f));
                    TextView b5 = t6f.b(context, 16.0f, i6, false, null);
                    b5.setText(TextUtils.isEmpty(tL_urlAuthResultRequest2.region) ? "—" : tL_urlAuthResultRequest2.region);
                    linearLayout3.addView(b5, sye.s(-1, -2, 55, 0.0f, 0.0f, 0.0f, 4.33f));
                    r8 = 0;
                    z4 = false;
                    TextView b6 = t6f.b(context, 13.0f, wtb.y6, false, null);
                    b6.setText(TextUtils.isEmpty(tL_urlAuthResultRequest2.ip) ? "—" : qf6.a0(null, null, 2131753118, tL_urlAuthResultRequest2.ip));
                    linearLayout3.addView(b6, sye.r(-1, -2, 55));
                    linearLayout.addView(i9, sye.o(-1, -2));
                }
                TextView b7 = t6f.b(context, 14.0f, wtb.y6, z4, r8);
                b7.setText(qf6.M0(2131753116, r8));
                i5.addView(b7, sye.t(-1, -2, 55, 22, 5, 22, 20));
            }
            if (tL_urlAuthResultRequest2.request_write_access) {
                FrameLayout frameLayout4 = new FrameLayout(context);
                int M5 = pl.M(16.0f);
                int i10 = wtb.d6;
                InsetDrawable d02 = wtb.d0(M5, S5.getThemedColor(i10));
                qub M6 = uub.M(i10);
                frameLayout4.setBackground(d02);
                uub.j(frameLayout4, d02, M6, null, resourceProvider);
                uqb uqbVar2 = new uqb(context, S5.getResourceProvider());
                uqbVar2.f(qf6.M0(2131753121, null), true, false);
                int themedColor = S5.getThemedColor(i10);
                int i11 = wtb.i6;
                fg0 Z = wtb.Z(themedColor, S5.getThemedColor(i11), 16, 16);
                qub M7 = uub.M(i10);
                qub M8 = uub.M(i11);
                uqbVar2.setBackground(Z);
                uub.j(uqbVar2, Z, M7, M8, resourceProvider);
                uqbVar2.setOnClickListener(new ov7(uqbVar2, (byte) 0));
                frameLayout4.addView(uqbVar2, sye.e(-1, -1, es7.D1));
                i5.addView(frameLayout4, sye.t(-1, -2, 7, 9, -3, 9, -3));
                TextView b8 = t6f.b(context, 14.0f, wtb.y6, false, null);
                b8.setText(qf6.a0(null, null, 2131753120, mhc.r(tL_urlAuthResultRequest2.bot)));
                i5.addView(b8, sye.t(-1, -2, 55, 22, 6, 22, 20));
                uqbVar = uqbVar2;
            } else {
                uqbVar = null;
            }
            LinearLayout i12 = ep9.i(context, 0);
            b61 b61Var3 = new b61(S5.getResourceProvider(), context, true);
            b61Var3.setRoundRadius(24);
            int i13 = wtb.p7;
            b61Var3.setColor(S5.getThemedColor(i13));
            if (b61Var3.getBackground() != null) {
                Drawable background = b61Var3.getBackground();
                qub M9 = uub.M(i13);
                b61Var3.setBackground(background);
                str4 = null;
                uub.j(b61Var3, background, M9, null, resourceProvider);
            } else {
                str4 = null;
            }
            b61Var3.setText(qf6.M0(2131751561, str4));
            i12.addView(b61Var3, sye.q(-1, 48, 1.0f, es7.D1, 0, 0, 5, 0));
            b61 b61Var4 = new b61(S5.getResourceProvider(), context, true);
            b61Var4.setRoundRadius(24);
            b61Var4.setText(qf6.M0(2131753109, null));
            i12.addView(b61Var4, sye.q(-1, 48, 1.0f, es7.D1, 5, 0, 0, 0));
            i5.addView(i12, sye.t(-1, -2, 7, 12, 12, 12, 8));
            g.x0 = new rv7(b61Var4);
            boolean[] zArr = {false};
            ly0[] ly0VarArr = {null};
            TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr = {null};
            g.p0(wtb.a7);
            String[] strArr = {str2};
            uqb uqbVar3 = uqbVar;
            pv7 pv7Var = new pv7(iArr, b61Var4, b61Var3, tL_messages_requestUrlAuth, g, z, str, urlAuthResult2, strArr, z2, pw0Var, str6, resourceProvider);
            b61 b61Var5 = b61Var4;
            b61 b61Var6 = b61Var3;
            if (tL_urlAuthResultRequest2.user_id_hint != 0 && ygc.h(i).e() != tL_urlAuthResultRequest2.user_id_hint) {
                int size = arrayList3.size();
                int i14 = 0;
                while (i14 < size) {
                    arrayList = arrayList3;
                    Object obj = arrayList.get(i14);
                    i14++;
                    Integer num = (Integer) obj;
                    b61Var = b61Var5;
                    b61Var2 = b61Var6;
                    if (ygc.h(num.intValue()).e() == tL_urlAuthResultRequest2.user_id_hint) {
                        pv7Var.a(num);
                        break;
                    } else {
                        b61Var6 = b61Var2;
                        b61Var5 = b61Var;
                        arrayList3 = arrayList;
                    }
                }
            }
            b61Var = b61Var5;
            b61Var2 = b61Var6;
            arrayList = arrayList3;
            frameLayout2.setOnClickListener(new vh(g, frameLayout3, arrayList, iArr, pv7Var, (byte) 10));
            boolean[] zArr2 = new boolean[1];
            final b61 b61Var7 = b61Var2;
            final b61 b61Var8 = b61Var;
            b61Var7.setOnClickListener(new l83(b61Var8, tL_messages_requestUrlAuth, zArr2, g, b61Var7, pw0Var, i));
            final boolean[] zArr3 = new boolean[1];
            final bf bfVar = new bf((Object) tL_urlAuthResultRequest2, (Object) strArr, (Object) context, i, (Object) new qv7(b61Var8, b61Var7, tL_urlAuthResultRequest2, inputtonconnectoauthsessionArr, tL_messages_requestUrlAuth, strArr, uqbVar3, zArr3, zArr, iArr, zArr2, g, str6, resourceProvider, z, str, pw0Var), (Object) S5, (byte) 7);
            final boolean z8 = z6;
            final boolean z9 = z3;
            b61Var8.setOnClickListener(new View.OnClickListener() { // from class: jv7
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    if (b61.this.R || b61Var7.R) {
                        return;
                    }
                    TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest3 = tL_urlAuthResultRequest2;
                    boolean z10 = tL_urlAuthResultRequest3.request_phone_number;
                    final bf bfVar2 = bfVar;
                    if (!z10) {
                        bfVar2.run();
                        return;
                    }
                    final byte b9 = 0;
                    TLRPC.User f2 = ygc.h(iArr[0]).f();
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, S5.getResourceProvider(), context);
                    String M0 = qf6.M0(2131753105, null);
                    qd qdVar = alertDialog$Builder.a;
                    qdVar.S = M0;
                    String r = (!z8 || z9) ? str6 : mhc.r(tL_urlAuthResultRequest3.bot);
                    final byte b10 = 1;
                    qdVar.U = pl.U2(qf6.a0(null, null, 2131753102, r, fc8.g().f("+" + f2.phone).replaceAll(" ", " ")));
                    String M02 = qf6.M0(2131753103, null);
                    final boolean[] zArr4 = zArr3;
                    alertDialog$Builder.g(M02, new nd() { // from class: kv7
                        @Override // nd
                        public final void n(qd qdVar2, int i15) {
                            byte b11 = b9;
                            bf bfVar3 = bfVar2;
                            boolean[] zArr5 = zArr4;
                            switch (b11) {
                                case 0:
                                    zArr5[0] = false;
                                    bfVar3.run();
                                    break;
                                default:
                                    zArr5[0] = true;
                                    bfVar3.run();
                                    break;
                            }
                        }
                    });
                    alertDialog$Builder.j(qf6.M0(2131753104, null), new nd() { // from class: kv7
                        @Override // nd
                        public final void n(qd qdVar2, int i15) {
                            byte b11 = b10;
                            bf bfVar3 = bfVar2;
                            boolean[] zArr5 = zArr4;
                            switch (b11) {
                                case 0:
                                    zArr5[0] = false;
                                    bfVar3.run();
                                    break;
                                default:
                                    zArr5[0] = true;
                                    bfVar3.run();
                                    break;
                            }
                        }
                    });
                    alertDialog$Builder.c(-2);
                    alertDialog$Builder.o();
                }
            });
            g.setOnDismissListener(new lv0(zArr, inputtonconnectoauthsessionArr, ly0VarArr, new ly0[1]));
            ly0 ly0Var = a;
            if (ly0Var != null) {
                ly0Var.dismiss();
                a = null;
            }
            q75 q75Var = new q75(tL_urlAuthResultRequest2, g, ly0VarArr, context, iArr, resourceProvider, zArr, inputtonconnectoauthsessionArr, bfVar);
            if (tL_urlAuthResultRequest2.match_codes_first && !tL_urlAuthResultRequest2.match_codes.isEmpty() && TextUtils.isEmpty(strArr[0])) {
                a = c(context, i, tL_urlAuthResultRequest2.match_codes, str6, new nv7(context, strArr, tL_messages_requestUrlAuth, i, q75Var, str6, resourceProvider), false, new w76((Object) zArr2, (Object) pw0Var, (Object) tL_messages_requestUrlAuth, i, (byte) 15), S5.getResourceProvider());
            } else {
                q75Var.run();
            }
        }
    }

    public static ly0 c(Context context, int i, ArrayList arrayList, String str, qic qicVar, boolean z, Runnable runnable, stb stbVar) {
        int i2;
        Drawable drawable;
        ly0[] ly0VarArr = new ly0[1];
        ly0 g = ep9.g(1, null, context, false);
        LinearLayout i3 = ep9.i(context, 1);
        g.N = i3;
        TextView textView = new TextView(context);
        textView.setTypeface(pl.o());
        textView.setGravity(17);
        textView.setTextSize(1, 18.0f);
        uub.X(textView, wtb.G6, stbVar);
        i3.addView(textView, sye.t(-1, -2, 1, 0, 25, 0, 19));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(17);
        linearLayout.setPadding(0, pl.M(19.0f), 0, pl.M(19.0f));
        i3.addView(linearLayout, sye.t(-1, -2, 1, 0, 0, 0, 0));
        if (ConnectionsManager.getInstance(i).isTestBackend()) {
            i2 = 0;
            while (i2 < 4) {
                if (ygc.h(i2).o() && !ConnectionsManager.getInstance(i2).isTestBackend()) {
                    break;
                }
                i2++;
            }
        }
        i2 = i;
        bf0[] bf0VarArr = new bf0[arrayList.size()];
        boolean z2 = true;
        int i4 = 0;
        while (i4 < arrayList.size()) {
            String str2 = (String) arrayList.get(i4);
            FrameLayout frameLayout = new FrameLayout(context);
            int M = pl.M(70.0f);
            int i5 = wtb.G6;
            ly0 ly0Var = g;
            int i6 = i4;
            ShapeDrawable K = wtb.K(M, wtb.p1(0.05f, wtb.v0(i5, stbVar)));
            qub K2 = uub.K(0.05f, i5);
            frameLayout.setBackground(K);
            uub.j(frameLayout, K, K2, null, stbVar);
            px3 f = tx3.f(str2);
            if (f == null) {
                drawable = new zb1(new nqb(str2, 30.0f, pl.o()), stbVar, (byte) 3);
                z2 = false;
            } else {
                drawable = f;
            }
            bf0 bf0Var = new bf0(context);
            bf0VarArr[i6] = bf0Var;
            bf0Var.getImageReceiver().d = i2;
            bf0Var.k(null, null, null, null, drawable, null);
            es7.i(bf0Var);
            frameLayout.addView(bf0Var, sye.e(40, 40, 17));
            linearLayout.addView(frameLayout, sye.t(70, 70, 16, i6 == 0 ? 0 : 24, 0, 0, 0));
            d5f.a(frameLayout);
            frameLayout.setOnClickListener(new vz4(ly0VarArr, qicVar, str2, (byte) 10));
            i4 = i6 + 1;
            g = ly0Var;
        }
        ly0 ly0Var2 = g;
        TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
        tL_inputStickerSetShortName.short_name = "RestrictedEmoji";
        iw6.d0(i2).m0(tL_inputStickerSetShortName, null, false, false, new v65(arrayList, bf0VarArr, (byte) 12));
        textView.setText(qf6.M0(z2 ? 2131753100 : 2131753101, null));
        TextView textView2 = new TextView(context);
        textView2.setGravity(17);
        textView2.setTextSize(1, 12.0f);
        uub.X(textView2, wtb.y6, stbVar);
        textView2.setText(pl.O2(qf6.a0(null, null, 2131753108, str), wtb.Fi, null, null, false));
        i3.addView(textView2, sye.t(-1, -2, 1, 0, 23, 0, 11));
        b61 i7 = zzb.i(24, stbVar, context, true);
        if (z) {
            i7.e();
            i7.setText(qf6.M0(2131752562, null));
        } else {
            int i8 = wtb.p7;
            i7.setColor(wtb.v0(i8, stbVar));
            if (i7.getBackground() != null) {
                Drawable background = i7.getBackground();
                qub M2 = uub.M(i8);
                i7.setBackground(background);
                uub.j(i7, background, M2, null, stbVar);
            }
            i7.setText(qf6.M0(2131751561, null));
        }
        i3.addView(i7, sye.t(-1, 48, 7, 12, 12, 12, 12));
        i7.setOnClickListener(new vz4(i7, ly0VarArr, runnable, (byte) 11));
        ly0Var2.show();
        ly0VarArr[0] = ly0Var2;
        return ly0Var2;
    }
}
