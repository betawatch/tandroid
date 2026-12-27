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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.o;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class a68 {
    public static d01 a;

    public static w51 a() {
        Context context;
        Context context2;
        e T = LaunchActivity.T();
        HashSet hashSet = nz0.e1;
        if (!hashSet.isEmpty()) {
            Iterator it = hashSet.iterator();
            nz0 nz0Var = null;
            while (it.hasNext()) {
                nz0 nz0Var2 = (nz0) it.next();
                if (nz0Var2.d1) {
                    nz0Var = nz0Var2;
                }
            }
            if (nz0Var != null) {
                if (T == null || T.getParentActivity() == null) {
                    context2 = LaunchActivity.N1;
                    if (context2 == null) {
                        context2 = a.b;
                    }
                } else {
                    context2 = T.getParentActivity();
                }
                return new w51(i41.a(context2), null);
            }
        }
        HashSet hashSet2 = o.g1;
        if (!hashSet2.isEmpty()) {
            Iterator it2 = hashSet2.iterator();
            o oVar = null;
            while (it2.hasNext()) {
                o oVar2 = (o) it2.next();
                if (oVar2.Z) {
                    oVar = oVar2;
                }
            }
            if (oVar != null) {
                if (T == null || T.getParentActivity() == null) {
                    context = LaunchActivity.N1;
                    if (context == null) {
                        context = a.b;
                    }
                } else {
                    context = T.getParentActivity();
                }
                return new w51(i41.a(context), null);
            }
        }
        return (T == null || T.getLastSheet() == null || T.getLastSheet().j() == null) ? w51.b0(T) : T.getLastSheet().j();
    }

    /* JADX WARN: Type inference failed for: r8v26 */
    /* JADX WARN: Type inference failed for: r8v27, types: [bqd, java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v28 */
    public static void b(boolean z, int i, z8d z8dVar, TLRPC.UrlAuthResult urlAuthResult, String str, TLRPC.UrlAuthResult urlAuthResult2, String str2, boolean z2, hy0 hy0Var) {
        final Context context;
        bqd bqdVar;
        String str3;
        boolean z3;
        ?? r8;
        boolean z4;
        cnd cndVar;
        String str4;
        y71 y71Var;
        y71 y71Var2;
        ArrayList arrayList;
        e T;
        String str5;
        e T2;
        Context context2;
        if (urlAuthResult instanceof TLRPC.TL_urlAuthResultAccepted) {
            TLRPC.TL_urlAuthResultAccepted tL_urlAuthResultAccepted = (TLRPC.TL_urlAuthResultAccepted) urlAuthResult;
            if (hy0Var == null || (!TextUtils.isEmpty(z8dVar.in_app_origin) && TextUtils.equals(hy0Var.getOriginHost(), z8dVar.in_app_origin))) {
                if (!TextUtils.isEmpty(tL_urlAuthResultAccepted.url)) {
                    if (hy0Var != null) {
                        hy0Var.v("oauth_result_confirmed", hy0.x(tL_urlAuthResultAccepted.url, "result_url"));
                        return;
                    }
                    e T3 = LaunchActivity.T();
                    if (T3 != null) {
                        f31.w(T3.getContext(), tL_urlAuthResultAccepted.url, true);
                        return;
                    }
                    return;
                }
                boolean z5 = urlAuthResult2 instanceof TLRPC.TL_urlAuthResultRequest;
                if (z5) {
                    TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = (TLRPC.TL_urlAuthResultRequest) urlAuthResult2;
                    str5 = tL_urlAuthResultRequest.is_app ? !TextUtils.isEmpty(tL_urlAuthResultRequest.verified_app_name) ? tL_urlAuthResultRequest.verified_app_name : oo6.M0(2131743274, null) : tL_urlAuthResultRequest.domain;
                } else {
                    str5 = null;
                }
                if (!TextUtils.isEmpty(str5)) {
                    a().I(R.raw.contact_check, oo6.M0(2131753081, null), an.Q2(fqd.v0(null, fqd.pj, false), oo6.a0(null, null, z5 && ((TLRPC.TL_urlAuthResultRequest) urlAuthResult2).request_phone_number && !z2 ? 2131753080 : 2131753082, str5))).j();
                }
                if (hy0Var != null) {
                    hy0Var.v("oauth_result_confirmed", hy0.x(null, "result_url"));
                    return;
                } else {
                    if (!z || (T2 = LaunchActivity.T()) == null || (context2 = T2.getContext()) == null) {
                        return;
                    }
                    an.i3(new bj1(context2, (byte) 5), 800L);
                    return;
                }
            }
            return;
        }
        if (urlAuthResult instanceof TLRPC.TL_urlAuthResultDefault) {
            if (hy0Var != null) {
                return;
            }
            if (TextUtils.isEmpty(z8dVar.url)) {
                if (TextUtils.isEmpty(str) || (T = LaunchActivity.T()) == null) {
                    return;
                }
                dl.n0(T, str, false, urlAuthResult2 == null);
                return;
            }
            e T4 = LaunchActivity.T();
            if (T4 != null) {
                dl.n0(T4, z8dVar.url, false, urlAuthResult2 == null);
                return;
            }
            return;
        }
        if (urlAuthResult instanceof TLRPC.TL_urlAuthResultRequest) {
            final TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest2 = (TLRPC.TL_urlAuthResultRequest) urlAuthResult;
            final e T5 = LaunchActivity.T();
            if (T5 == null || (context = T5.getContext()) == null) {
                return;
            }
            bqd resourceProvider = T5.getResourceProvider();
            d01 h = dd9.h(1, T5.getResourceProvider(), context, false);
            FrameLayout frameLayout = new FrameLayout(context);
            h.Q = frameLayout;
            ArrayList arrayList2 = new ArrayList();
            boolean isTestBackend = ConnectionsManager.getInstance(i).isTestBackend();
            arrayList2.clear();
            for (int i2 = 0; i2 < 4; i2++) {
                if (aee.h(i2).o() && ConnectionsManager.getInstance(i2).isTestBackend() == isTestBackend) {
                    arrayList2.add(Integer.valueOf(i2));
                }
            }
            Collections.sort(arrayList2, new ev7((byte) 3));
            boolean z6 = z8dVar.peer != null;
            boolean z7 = tL_urlAuthResultRequest2.is_app;
            FrameLayout frameLayout2 = new FrameLayout(context);
            FrameLayout frameLayout3 = new FrameLayout(context);
            int M = an.M(14.0f);
            int i3 = fqd.c5;
            Drawable Z = fqd.Z(M, T5.getThemedColor(i3));
            drd M2 = hrd.M(i3);
            frameLayout3.setBackground(Z);
            hrd.j(frameLayout3, Z, M2, null, resourceProvider);
            vg0 vg0Var = new vg0(context);
            vg0Var.setRoundRadius(an.M(14.0f));
            vg0Var.getImageReceiver().E0 = true;
            je0 je0Var = new je0((bqd) null);
            final int[] iArr = {i};
            TLRPC.User f = aee.h(iArr[0]).f();
            je0Var.q(f);
            vg0Var.g(f, je0Var);
            frameLayout3.addView(vg0Var, hyg.e(28, 28, q28.z1));
            ImageView imageView = new ImageView(context);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            int i4 = fqd.l5;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            hrd.s(imageView, i4, resourceProvider, mode);
            imageView.setImageResource(R.drawable.arrows_select);
            frameLayout3.addView(imageView, hyg.d(18, 18.0f, 21, 0.0f, 0.0f, 4.0f, 0.0f));
            frameLayout2.addView(frameLayout3, hyg.e(52, 28, 17));
            ArrayList arrayList3 = arrayList2;
            frameLayout2.setPadding(an.M(8.0f), an.M(4.0f), an.M(8.0f), 0);
            frameLayout.addView(frameLayout2, hyg.q(-2, -2, 0.0f, 51, 6, 4, 6, 0));
            y4h.a(frameLayout2);
            if (arrayList3.size() <= 1 || z8dVar.peer != null) {
                frameLayout2.setVisibility(8);
            }
            LinearLayout j = dd9.j(context, 1);
            frameLayout.addView(j, hyg.e(-1, -1, q28.D1));
            vg0 vg0Var2 = new vg0(context);
            vg0Var2.setRoundRadius(an.M(40.0f));
            je0 je0Var2 = new je0((bqd) null);
            je0Var2.q(tL_urlAuthResultRequest2.bot);
            vg0Var2.g(tL_urlAuthResultRequest2.bot, je0Var2);
            j.addView(vg0Var2, hyg.t(80, 80, 49, 0, 21, 0, 16));
            if (!tL_urlAuthResultRequest2.is_app) {
                bqdVar = null;
                str3 = tL_urlAuthResultRequest2.domain;
            } else if (TextUtils.isEmpty(tL_urlAuthResultRequest2.verified_app_name)) {
                bqdVar = null;
                str3 = oo6.M0(2131743274, null);
            } else {
                str3 = tL_urlAuthResultRequest2.verified_app_name;
                bqdVar = null;
            }
            int i5 = fqd.d5;
            TextView b = q7h.b(context, 20.0f, i5, true, bqdVar);
            b.setGravity(17);
            final String str6 = str3;
            b.setText(an.R2(oo6.a0(null, null, 2131753068, str3), fqd.xi, T5.getResourceProvider(), null, false));
            j.addView(b, hyg.s(-1, -2, 49, 32.0f, 0.0f, 32.0f, 9.66f));
            TextView b2 = q7h.b(context, 14.0f, i5, false, null);
            b2.setGravity(17);
            b2.setText(an.X2(oo6.M0(z7 ? 2131753089 : z6 ? 2131753087 : 2131753069, null)));
            j.addView(b2, hyg.t(-1, -2, 49, 32, 0, 32, 24));
            if (TextUtils.isEmpty(tL_urlAuthResultRequest2.platform) && TextUtils.isEmpty(tL_urlAuthResultRequest2.browser) && TextUtils.isEmpty(tL_urlAuthResultRequest2.region) && TextUtils.isEmpty(tL_urlAuthResultRequest2.ip)) {
                z3 = z7;
            } else {
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setClipToPadding(false);
                linearLayout.setClipChildren(false);
                linearLayout.setOrientation(1);
                int M3 = an.M(16.0f);
                int i6 = fqd.X5;
                Drawable b0 = fqd.b0(M3, T5.getThemedColor(i6));
                drd M4 = hrd.M(i6);
                linearLayout.setBackground(b0);
                hrd.j(linearLayout, b0, M4, null, resourceProvider);
                j.addView(linearLayout, hyg.t(-1, -2, 55, 9, -3, 9, -3));
                if (TextUtils.isEmpty(tL_urlAuthResultRequest2.platform) && TextUtils.isEmpty(tL_urlAuthResultRequest2.browser)) {
                    z3 = z7;
                } else {
                    LinearLayout j2 = dd9.j(context, 0);
                    ImageView imageView2 = new ImageView(context);
                    imageView2.setImageResource(R.drawable.msg2_devices);
                    hrd.s(imageView2, i5, resourceProvider, mode);
                    j2.addView(imageView2, hyg.t(24, 24, 19, 17, 0, 20, 0));
                    LinearLayout linearLayout2 = new LinearLayout(context);
                    linearLayout2.setOrientation(1);
                    j2.addView(linearLayout2, hyg.s(-1, -2, 55, 0.0f, 10.66f, 20.0f, 11.0f));
                    TextView b3 = q7h.b(context, 16.0f, i5, false, null);
                    b3.setText(TextUtils.isEmpty(tL_urlAuthResultRequest2.platform) ? "—" : tL_urlAuthResultRequest2.platform);
                    linearLayout2.addView(b3, hyg.s(-1, -2, 55, 0.0f, 0.0f, 0.0f, 4.33f));
                    TextView b4 = q7h.b(context, 13.0f, fqd.s6, false, null);
                    b4.setText(TextUtils.isEmpty(tL_urlAuthResultRequest2.browser) ? "—" : tL_urlAuthResultRequest2.browser);
                    z3 = z7;
                    linearLayout2.addView(b4, hyg.r(-1, -2, 55));
                    linearLayout.addView(j2, hyg.o(-1, -2));
                }
                if (TextUtils.isEmpty(tL_urlAuthResultRequest2.region) && TextUtils.isEmpty(tL_urlAuthResultRequest2.ip)) {
                    r8 = 0;
                    z4 = false;
                } else {
                    LinearLayout j3 = dd9.j(context, 0);
                    ImageView imageView3 = new ImageView(context);
                    imageView3.setImageResource(R.drawable.msg2_language);
                    hrd.s(imageView3, i5, resourceProvider, mode);
                    j3.addView(imageView3, hyg.t(24, 24, 19, 17, 0, 20, 0));
                    LinearLayout linearLayout3 = new LinearLayout(context);
                    linearLayout3.setOrientation(1);
                    j3.addView(linearLayout3, hyg.s(-1, -2, 55, 0.0f, 10.66f, 20.0f, 11.0f));
                    TextView b5 = q7h.b(context, 16.0f, i5, false, null);
                    b5.setText(TextUtils.isEmpty(tL_urlAuthResultRequest2.region) ? "—" : tL_urlAuthResultRequest2.region);
                    linearLayout3.addView(b5, hyg.s(-1, -2, 55, 0.0f, 0.0f, 0.0f, 4.33f));
                    r8 = 0;
                    z4 = false;
                    TextView b6 = q7h.b(context, 13.0f, fqd.s6, false, null);
                    b6.setText(TextUtils.isEmpty(tL_urlAuthResultRequest2.ip) ? "—" : oo6.a0(null, null, 2131753088, tL_urlAuthResultRequest2.ip));
                    linearLayout3.addView(b6, hyg.r(-1, -2, 55));
                    linearLayout.addView(j3, hyg.o(-1, -2));
                }
                TextView b7 = q7h.b(context, 14.0f, fqd.s6, z4, r8);
                b7.setText(oo6.M0(2131753086, r8));
                j.addView(b7, hyg.t(-1, -2, 55, 22, 5, 22, 20));
            }
            if (tL_urlAuthResultRequest2.request_write_access) {
                FrameLayout frameLayout4 = new FrameLayout(context);
                int M5 = an.M(16.0f);
                int i7 = fqd.X5;
                InsetDrawable b02 = fqd.b0(M5, T5.getThemedColor(i7));
                drd M6 = hrd.M(i7);
                frameLayout4.setBackground(b02);
                hrd.j(frameLayout4, b02, M6, null, resourceProvider);
                cnd cndVar2 = new cnd(context, T5.getResourceProvider());
                cndVar2.f(oo6.M0(2131753091, null), true, false);
                int themedColor = T5.getThemedColor(i7);
                int i8 = fqd.c6;
                f3a X = fqd.X(themedColor, T5.getThemedColor(i8), 16, 16);
                drd M7 = hrd.M(i7);
                drd M8 = hrd.M(i8);
                cndVar2.setBackground(X);
                hrd.j(cndVar2, X, M7, M8, resourceProvider);
                cndVar2.setOnClickListener(new nw6(cndVar2, (byte) 7));
                frameLayout4.addView(cndVar2, hyg.e(-1, -1, q28.D1));
                j.addView(frameLayout4, hyg.t(-1, -2, 7, 9, -3, 9, -3));
                TextView b8 = q7h.b(context, 14.0f, fqd.s6, false, null);
                b8.setText(oo6.a0(null, null, 2131753090, nee.r(tL_urlAuthResultRequest2.bot)));
                j.addView(b8, hyg.t(-1, -2, 55, 22, 6, 22, 20));
                cndVar = cndVar2;
            } else {
                cndVar = null;
            }
            LinearLayout j4 = dd9.j(context, 0);
            y71 y71Var3 = new y71(T5.getResourceProvider(), context, true);
            y71Var3.setRoundRadius(24);
            int i9 = fqd.j7;
            y71Var3.setColor(T5.getThemedColor(i9));
            if (y71Var3.getBackground() != null) {
                Drawable background = y71Var3.getBackground();
                drd M9 = hrd.M(i9);
                y71Var3.setBackground(background);
                str4 = null;
                hrd.j(y71Var3, background, M9, null, resourceProvider);
            } else {
                str4 = null;
            }
            y71Var3.setText(oo6.M0(2131751527, str4));
            j4.addView(y71Var3, hyg.q(-1, 48, 1.0f, q28.D1, 0, 0, 5, 0));
            y71 y71Var4 = new y71(T5.getResourceProvider(), context, true);
            y71Var4.setRoundRadius(24);
            y71Var4.setText(oo6.M0(2131753079, null));
            j4.addView(y71Var4, hyg.q(-1, 48, 1.0f, q28.D1, 5, 0, 0, 0));
            j.addView(j4, hyg.t(-1, -2, 7, 12, 12, 12, 8));
            h.A0 = new z58(y71Var4);
            boolean[] zArr = {false};
            d01[] d01VarArr = {null};
            d4c[] d4cVarArr = {null};
            h.q0(fqd.U6);
            String[] strArr = {str2};
            cnd cndVar3 = cndVar;
            x58 x58Var = new x58(iArr, y71Var4, y71Var3, z8dVar, h, z, str, urlAuthResult2, strArr, z2, hy0Var, str6, resourceProvider);
            y71 y71Var5 = y71Var4;
            y71 y71Var6 = y71Var3;
            if (tL_urlAuthResultRequest2.user_id_hint != 0 && aee.h(i).e() != tL_urlAuthResultRequest2.user_id_hint) {
                int size = arrayList3.size();
                int i10 = 0;
                while (i10 < size) {
                    arrayList = arrayList3;
                    Object obj = arrayList.get(i10);
                    i10++;
                    Integer num = (Integer) obj;
                    y71Var = y71Var5;
                    y71Var2 = y71Var6;
                    if (aee.h(num.intValue()).e() == tL_urlAuthResultRequest2.user_id_hint) {
                        x58Var.a(num);
                        break;
                    } else {
                        y71Var6 = y71Var2;
                        y71Var5 = y71Var;
                        arrayList3 = arrayList;
                    }
                }
            }
            y71Var = y71Var5;
            y71Var2 = y71Var6;
            arrayList = arrayList3;
            frameLayout2.setOnClickListener(new hj(h, frameLayout3, arrayList, iArr, x58Var, (byte) 10));
            boolean[] zArr2 = new boolean[1];
            final y71 y71Var7 = y71Var2;
            final y71 y71Var8 = y71Var;
            y71Var7.setOnClickListener(new hb3(y71Var8, z8dVar, zArr2, h, y71Var7, hy0Var, i));
            final boolean[] zArr3 = new boolean[1];
            final og ogVar = new og((Object) tL_urlAuthResultRequest2, (Object) strArr, (Object) context, i, (Object) new y58(y71Var8, y71Var7, tL_urlAuthResultRequest2, d4cVarArr, z8dVar, strArr, cndVar3, zArr3, zArr, iArr, zArr2, h, str6, resourceProvider, z, str, hy0Var), (Object) T5, (byte) 8);
            final boolean z8 = z6;
            final boolean z9 = z3;
            y71Var8.setOnClickListener(new View.OnClickListener() { // from class: s58
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    if (y71.this.U || y71Var7.U) {
                        return;
                    }
                    TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest3 = tL_urlAuthResultRequest2;
                    boolean z10 = tL_urlAuthResultRequest3.request_phone_number;
                    final og ogVar2 = ogVar;
                    if (!z10) {
                        ogVar2.run();
                        return;
                    }
                    final byte b9 = 0;
                    TLRPC.User f2 = aee.h(iArr[0]).f();
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, T5.getResourceProvider(), context);
                    String M0 = oo6.M0(2131753075, null);
                    df dfVar = alertDialog$Builder.a;
                    dfVar.V = M0;
                    String r = (!z8 || z9) ? str6 : nee.r(tL_urlAuthResultRequest3.bot);
                    final byte b10 = 1;
                    dfVar.X = an.X2(oo6.a0(null, null, 2131753072, r, wm8.g().f("+" + f2.phone).replaceAll(" ", " ")));
                    String M02 = oo6.M0(2131753073, null);
                    final boolean[] zArr4 = zArr3;
                    alertDialog$Builder.g(M02, new ve() { // from class: u58
                        @Override // ve
                        public final void o(df dfVar2, int i11) {
                            byte b11 = b9;
                            og ogVar3 = ogVar2;
                            boolean[] zArr5 = zArr4;
                            switch (b11) {
                                case 0:
                                    zArr5[0] = false;
                                    ogVar3.run();
                                    break;
                                default:
                                    zArr5[0] = true;
                                    ogVar3.run();
                                    break;
                            }
                        }
                    });
                    alertDialog$Builder.j(oo6.M0(2131753074, null), new ve() { // from class: u58
                        @Override // ve
                        public final void o(df dfVar2, int i11) {
                            byte b11 = b10;
                            og ogVar3 = ogVar2;
                            boolean[] zArr5 = zArr4;
                            switch (b11) {
                                case 0:
                                    zArr5[0] = false;
                                    ogVar3.run();
                                    break;
                                default:
                                    zArr5[0] = true;
                                    ogVar3.run();
                                    break;
                            }
                        }
                    });
                    alertDialog$Builder.c(-2);
                    alertDialog$Builder.o();
                }
            });
            h.setOnDismissListener(new dx0(zArr, d4cVarArr, d01VarArr, new d01[1]));
            d01 d01Var = a;
            if (d01Var != null) {
                d01Var.dismiss();
                a = null;
            }
            tf5 tf5Var = new tf5(tL_urlAuthResultRequest2, h, d01VarArr, context, iArr, resourceProvider, zArr, d4cVarArr, ogVar);
            if (tL_urlAuthResultRequest2.match_codes_first && !tL_urlAuthResultRequest2.match_codes.isEmpty() && TextUtils.isEmpty(strArr[0])) {
                a = c(context, i, tL_urlAuthResultRequest2.match_codes, str6, new w58(context, strArr, z8dVar, i, tf5Var, str6, resourceProvider), false, new ug6((Object) zArr2, (Object) hy0Var, (Object) z8dVar, i, (byte) 15), T5.getResourceProvider());
            } else {
                tf5Var.run();
            }
        }
    }

    public static d01 c(Context context, int i, ArrayList arrayList, String str, ege egeVar, boolean z, Runnable runnable, bqd bqdVar) {
        int i2;
        Drawable drawable;
        d01[] d01VarArr = new d01[1];
        d01 h = dd9.h(1, null, context, false);
        LinearLayout j = dd9.j(context, 1);
        h.Q = j;
        TextView textView = new TextView(context);
        textView.setTypeface(an.o());
        textView.setGravity(17);
        textView.setTextSize(1, 18.0f);
        hrd.X(textView, fqd.A6, bqdVar);
        j.addView(textView, hyg.t(-1, -2, 1, 0, 25, 0, 19));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(17);
        linearLayout.setPadding(0, an.M(19.0f), 0, an.M(19.0f));
        j.addView(linearLayout, hyg.t(-1, -2, 1, 0, 0, 0, 0));
        if (ConnectionsManager.getInstance(i).isTestBackend()) {
            i2 = 0;
            while (i2 < 4) {
                if (aee.h(i2).o() && !ConnectionsManager.getInstance(i2).isTestBackend()) {
                    break;
                }
                i2++;
            }
        }
        i2 = i;
        vg0[] vg0VarArr = new vg0[arrayList.size()];
        boolean z2 = true;
        int i3 = 0;
        while (i3 < arrayList.size()) {
            String str2 = (String) arrayList.get(i3);
            FrameLayout frameLayout = new FrameLayout(context);
            int M = an.M(70.0f);
            int i4 = fqd.A6;
            d01 d01Var = h;
            int i5 = i3;
            ShapeDrawable I = fqd.I(M, fqd.q1(0.05f, fqd.u0(i4, bqdVar)));
            drd K = hrd.K(0.05f, i4);
            frameLayout.setBackground(I);
            hrd.j(frameLayout, I, K, null, bqdVar);
            k24 f = o24.f(str2);
            if (f == null) {
                drawable = new vd1(new vmd(str2, 30.0f, an.o()), bqdVar, false, (byte) 3);
                z2 = false;
            } else {
                drawable = f;
            }
            vg0 vg0Var = new vg0(context);
            vg0VarArr[i5] = vg0Var;
            vg0Var.getImageReceiver().d = i2;
            vg0Var.k(null, null, null, null, drawable, null);
            q28.i(vg0Var);
            frameLayout.addView(vg0Var, hyg.e(40, 40, 17));
            linearLayout.addView(frameLayout, hyg.t(70, 70, 16, i5 == 0 ? 0 : 24, 0, 0, 0));
            y4h.a(frameLayout);
            frameLayout.setOnClickListener(new k75(d01VarArr, egeVar, str2, (byte) 10));
            i3 = i5 + 1;
            h = d01Var;
        }
        d01 d01Var2 = h;
        TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
        tL_inputStickerSetShortName.short_name = "RestrictedEmoji";
        c57.e0(i2).n0(tL_inputStickerSetShortName, null, false, false, new de5(arrayList, vg0VarArr, (byte) 16));
        textView.setText(oo6.M0(z2 ? 2131753070 : 2131753071, null));
        TextView textView2 = new TextView(context);
        textView2.setGravity(17);
        textView2.setTextSize(1, 12.0f);
        hrd.X(textView2, fqd.s6, bqdVar);
        textView2.setText(an.R2(oo6.a0(null, null, 2131753078, str), fqd.xi, null, null, false));
        j.addView(textView2, hyg.t(-1, -2, 1, 0, 23, 0, 11));
        y71 g = uwb.g(24, bqdVar, context, true);
        if (z) {
            g.e();
            g.setText(oo6.M0(2131752532, null));
        } else {
            int i6 = fqd.j7;
            g.setColor(fqd.u0(i6, bqdVar));
            if (g.getBackground() != null) {
                Drawable background = g.getBackground();
                drd M2 = hrd.M(i6);
                g.setBackground(background);
                hrd.j(g, background, M2, null, bqdVar);
            }
            g.setText(oo6.M0(2131751527, null));
        }
        j.addView(g, hyg.t(-1, 48, 7, 12, 12, 12, 12));
        g.setOnClickListener(new k75(g, d01VarArr, runnable, (byte) 11));
        d01Var2.show();
        d01VarArr[0] = d01Var2;
        return d01Var2;
    }
}
