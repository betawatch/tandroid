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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.l;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public abstract class q5i {
    public static ny0 a;

    public static d41 a() {
        Context context;
        Context context2;
        e T = LaunchActivity.T();
        HashSet hashSet = xx0.e1;
        if (!hashSet.isEmpty()) {
            Iterator it = hashSet.iterator();
            xx0 xx0Var = null;
            while (it.hasNext()) {
                xx0 xx0Var2 = (xx0) it.next();
                if (xx0Var2.d1) {
                    xx0Var = xx0Var2;
                }
            }
            if (xx0Var != null) {
                if (T == null || T.getParentActivity() == null) {
                    context2 = LaunchActivity.N1;
                    if (context2 == null) {
                        context2 = a.b;
                    }
                } else {
                    context2 = T.getParentActivity();
                }
                return new d41(r21.a(context2), null);
            }
        }
        HashSet hashSet2 = l.g1;
        if (!hashSet2.isEmpty()) {
            Iterator it2 = hashSet2.iterator();
            l lVar = null;
            while (it2.hasNext()) {
                l lVar2 = (l) it2.next();
                if (lVar2.Z) {
                    lVar = lVar2;
                }
            }
            if (lVar != null) {
                if (T == null || T.getParentActivity() == null) {
                    context = LaunchActivity.N1;
                    if (context == null) {
                        context = a.b;
                    }
                } else {
                    context = T.getParentActivity();
                }
                return new d41(r21.a(context), null);
            }
        }
        return (T == null || T.getLastSheet() == null || T.getLastSheet().j() == null) ? d41.b0(T) : T.getLastSheet().j();
    }

    /* JADX WARN: Type inference failed for: r8v26 */
    /* JADX WARN: Type inference failed for: r8v27, types: [ave, java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v28 */
    public static void b(boolean z, int i, lee leeVar, s8d s8dVar, String str, s8d s8dVar2, String str2, boolean z2, sw0 sw0Var) {
        final Context context;
        ave aveVar;
        String str3;
        boolean z3;
        ?? r8;
        boolean z4;
        ase aseVar;
        String str4;
        e61 e61Var;
        e61 e61Var2;
        ArrayList arrayList;
        e T;
        String str5;
        e T2;
        Context context2;
        if (s8dVar instanceof t8d) {
            t8d t8dVar = (t8d) s8dVar;
            if (sw0Var == null || (!TextUtils.isEmpty(leeVar.in_app_origin) && TextUtils.equals(sw0Var.getOriginHost(), leeVar.in_app_origin))) {
                if (!TextUtils.isEmpty(t8dVar.url)) {
                    if (sw0Var != null) {
                        sw0Var.v("oauth_result_confirmed", sw0.x(t8dVar.url, "result_url"));
                        return;
                    }
                    e T3 = LaunchActivity.T();
                    if (T3 != null) {
                        i4h.w(T3.getContext(), t8dVar.url, true);
                        return;
                    }
                    return;
                }
                boolean z5 = s8dVar2 instanceof v8d;
                if (z5) {
                    v8d v8dVar = (v8d) s8dVar2;
                    str5 = v8dVar.is_app ? !TextUtils.isEmpty(v8dVar.verified_app_name) ? v8dVar.verified_app_name : md6.M0(2131743176, null) : v8dVar.domain;
                } else {
                    str5 = null;
                }
                if (!TextUtils.isEmpty(str5)) {
                    a().I(R.raw.contact_check, md6.M0(2131753081, null), pm.Q2(eve.v0(null, eve.pj, false), md6.a0(null, null, z5 && ((v8d) s8dVar2).request_phone_number && !z2 ? 2131753080 : 2131753082, str5))).j();
                }
                if (sw0Var != null) {
                    sw0Var.v("oauth_result_confirmed", sw0.x(null, "result_url"));
                    return;
                } else {
                    if (!z || (T2 = LaunchActivity.T()) == null || (context2 = T2.getContext()) == null) {
                        return;
                    }
                    pm.i3(new wg1(context2, (byte) 5), 800L);
                    return;
                }
            }
            return;
        }
        if (s8dVar instanceof u8d) {
            if (sw0Var != null) {
                return;
            }
            if (TextUtils.isEmpty(leeVar.url)) {
                if (TextUtils.isEmpty(str) || (T = LaunchActivity.T()) == null) {
                    return;
                }
                sk.n0(T, str, false, s8dVar2 == null);
                return;
            }
            e T4 = LaunchActivity.T();
            if (T4 != null) {
                sk.n0(T4, leeVar.url, false, s8dVar2 == null);
                return;
            }
            return;
        }
        if (s8dVar instanceof v8d) {
            final v8d v8dVar2 = (v8d) s8dVar;
            final e T5 = LaunchActivity.T();
            if (T5 == null || (context = T5.getContext()) == null) {
                return;
            }
            ave resourceProvider = T5.getResourceProvider();
            ny0 g = s98.g(1, T5.getResourceProvider(), context, false);
            FrameLayout frameLayout = new FrameLayout(context);
            g.Q = frameLayout;
            ArrayList arrayList2 = new ArrayList();
            boolean isTestBackend = ConnectionsManager.getInstance(i).isTestBackend();
            arrayList2.clear();
            for (int i2 = 0; i2 < 4; i2++) {
                if (yhf.h(i2).o() && ConnectionsManager.getInstance(i2).isTestBackend() == isTestBackend) {
                    arrayList2.add(Integer.valueOf(i2));
                }
            }
            Collections.sort(arrayList2, new pe7((byte) 7));
            boolean z6 = leeVar.peer != null;
            boolean z7 = v8dVar2.is_app;
            FrameLayout frameLayout2 = new FrameLayout(context);
            FrameLayout frameLayout3 = new FrameLayout(context);
            int M = pm.M(14.0f);
            int i3 = eve.c5;
            Drawable Z = eve.Z(M, T5.getThemedColor(i3));
            bwe M2 = fwe.M(i3);
            frameLayout3.setBackground(Z);
            fwe.j(frameLayout3, Z, M2, null, resourceProvider);
            vf0 vf0Var = new vf0(context);
            vf0Var.setRoundRadius(pm.M(14.0f));
            vf0Var.getImageReceiver().E0 = true;
            md0 md0Var = new md0((ave) null);
            final int[] iArr = {i};
            w8d f = yhf.h(iArr[0]).f();
            md0Var.p(f);
            vf0Var.h(f, md0Var);
            frameLayout3.addView(vf0Var, f2i.e(28, 28, jq7.z1));
            ImageView imageView = new ImageView(context);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            int i4 = eve.l5;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            fwe.s(imageView, i4, resourceProvider, mode);
            imageView.setImageResource(R.drawable.arrows_select);
            frameLayout3.addView(imageView, f2i.d(18, 18.0f, 21, 0.0f, 0.0f, 4.0f, 0.0f));
            frameLayout2.addView(frameLayout3, f2i.e(52, 28, 17));
            ArrayList arrayList3 = arrayList2;
            frameLayout2.setPadding(pm.M(8.0f), pm.M(4.0f), pm.M(8.0f), 0);
            frameLayout.addView(frameLayout2, f2i.q(-2, -2, 0.0f, 51, 6, 4, 6, 0));
            bai.a(frameLayout2);
            if (arrayList3.size() <= 1 || leeVar.peer != null) {
                frameLayout2.setVisibility(8);
            }
            LinearLayout j = s98.j(context, 1);
            frameLayout.addView(j, f2i.e(-1, -1, jq7.D1));
            vf0 vf0Var2 = new vf0(context);
            vf0Var2.setRoundRadius(pm.M(40.0f));
            md0 md0Var2 = new md0((ave) null);
            md0Var2.p(v8dVar2.bot);
            vf0Var2.h(v8dVar2.bot, md0Var2);
            j.addView(vf0Var2, f2i.t(80, 80, 49, 0, 21, 0, 16));
            if (!v8dVar2.is_app) {
                aveVar = null;
                str3 = v8dVar2.domain;
            } else if (TextUtils.isEmpty(v8dVar2.verified_app_name)) {
                aveVar = null;
                str3 = md6.M0(2131743176, null);
            } else {
                str3 = v8dVar2.verified_app_name;
                aveVar = null;
            }
            int i5 = eve.d5;
            TextView b = wdi.b(context, 20.0f, i5, true, aveVar);
            b.setGravity(17);
            final String str6 = str3;
            b.setText(pm.R2(md6.a0(null, null, 2131753068, str3), eve.xi, T5.getResourceProvider(), null, false));
            j.addView(b, f2i.s(-1, -2, 49, 32.0f, 0.0f, 32.0f, 9.66f));
            TextView b2 = wdi.b(context, 14.0f, i5, false, null);
            b2.setGravity(17);
            b2.setText(pm.X2(md6.M0(z7 ? 2131753089 : z6 ? 2131753087 : 2131753069, null)));
            j.addView(b2, f2i.t(-1, -2, 49, 32, 0, 32, 24));
            if (TextUtils.isEmpty(v8dVar2.platform) && TextUtils.isEmpty(v8dVar2.browser) && TextUtils.isEmpty(v8dVar2.region) && TextUtils.isEmpty(v8dVar2.ip)) {
                z3 = z7;
            } else {
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setClipToPadding(false);
                linearLayout.setClipChildren(false);
                linearLayout.setOrientation(1);
                int M3 = pm.M(16.0f);
                int i6 = eve.X5;
                Drawable b0 = eve.b0(M3, T5.getThemedColor(i6));
                bwe M4 = fwe.M(i6);
                linearLayout.setBackground(b0);
                fwe.j(linearLayout, b0, M4, null, resourceProvider);
                j.addView(linearLayout, f2i.t(-1, -2, 55, 9, -3, 9, -3));
                if (TextUtils.isEmpty(v8dVar2.platform) && TextUtils.isEmpty(v8dVar2.browser)) {
                    z3 = z7;
                } else {
                    LinearLayout j2 = s98.j(context, 0);
                    ImageView imageView2 = new ImageView(context);
                    imageView2.setImageResource(R.drawable.msg2_devices);
                    fwe.s(imageView2, i5, resourceProvider, mode);
                    j2.addView(imageView2, f2i.t(24, 24, 19, 17, 0, 20, 0));
                    LinearLayout linearLayout2 = new LinearLayout(context);
                    linearLayout2.setOrientation(1);
                    j2.addView(linearLayout2, f2i.s(-1, -2, 55, 0.0f, 10.66f, 20.0f, 11.0f));
                    TextView b3 = wdi.b(context, 16.0f, i5, false, null);
                    b3.setText(TextUtils.isEmpty(v8dVar2.platform) ? "—" : v8dVar2.platform);
                    linearLayout2.addView(b3, f2i.s(-1, -2, 55, 0.0f, 0.0f, 0.0f, 4.33f));
                    TextView b4 = wdi.b(context, 13.0f, eve.s6, false, null);
                    b4.setText(TextUtils.isEmpty(v8dVar2.browser) ? "—" : v8dVar2.browser);
                    z3 = z7;
                    linearLayout2.addView(b4, f2i.r(-1, -2, 55));
                    linearLayout.addView(j2, f2i.o(-1, -2));
                }
                if (TextUtils.isEmpty(v8dVar2.region) && TextUtils.isEmpty(v8dVar2.ip)) {
                    r8 = 0;
                    z4 = false;
                } else {
                    LinearLayout j3 = s98.j(context, 0);
                    ImageView imageView3 = new ImageView(context);
                    imageView3.setImageResource(R.drawable.msg2_language);
                    fwe.s(imageView3, i5, resourceProvider, mode);
                    j3.addView(imageView3, f2i.t(24, 24, 19, 17, 0, 20, 0));
                    LinearLayout linearLayout3 = new LinearLayout(context);
                    linearLayout3.setOrientation(1);
                    j3.addView(linearLayout3, f2i.s(-1, -2, 55, 0.0f, 10.66f, 20.0f, 11.0f));
                    TextView b5 = wdi.b(context, 16.0f, i5, false, null);
                    b5.setText(TextUtils.isEmpty(v8dVar2.region) ? "—" : v8dVar2.region);
                    linearLayout3.addView(b5, f2i.s(-1, -2, 55, 0.0f, 0.0f, 0.0f, 4.33f));
                    r8 = 0;
                    z4 = false;
                    TextView b6 = wdi.b(context, 13.0f, eve.s6, false, null);
                    b6.setText(TextUtils.isEmpty(v8dVar2.ip) ? "—" : md6.a0(null, null, 2131753088, v8dVar2.ip));
                    linearLayout3.addView(b6, f2i.r(-1, -2, 55));
                    linearLayout.addView(j3, f2i.o(-1, -2));
                }
                TextView b7 = wdi.b(context, 14.0f, eve.s6, z4, r8);
                b7.setText(md6.M0(2131753086, r8));
                j.addView(b7, f2i.t(-1, -2, 55, 22, 5, 22, 20));
            }
            if (v8dVar2.request_write_access) {
                FrameLayout frameLayout4 = new FrameLayout(context);
                int M5 = pm.M(16.0f);
                int i7 = eve.X5;
                InsetDrawable b02 = eve.b0(M5, T5.getThemedColor(i7));
                bwe M6 = fwe.M(i7);
                frameLayout4.setBackground(b02);
                fwe.j(frameLayout4, b02, M6, null, resourceProvider);
                ase aseVar2 = new ase(context, T5.getResourceProvider());
                aseVar2.f(md6.M0(2131753091, null), true, false);
                int themedColor = T5.getThemedColor(i7);
                int i8 = eve.c6;
                km9 X = eve.X(themedColor, T5.getThemedColor(i8), 16, 16);
                bwe M7 = fwe.M(i7);
                bwe M8 = fwe.M(i8);
                aseVar2.setBackground(X);
                fwe.j(aseVar2, X, M7, M8, resourceProvider);
                aseVar2.setOnClickListener(new gl6(aseVar2, (byte) 7));
                frameLayout4.addView(aseVar2, f2i.e(-1, -1, jq7.D1));
                j.addView(frameLayout4, f2i.t(-1, -2, 7, 9, -3, 9, -3));
                TextView b8 = wdi.b(context, 14.0f, eve.s6, false, null);
                b8.setText(md6.a0(null, null, 2131753090, hif.r(v8dVar2.bot)));
                j.addView(b8, f2i.t(-1, -2, 55, 22, 6, 22, 20));
                aseVar = aseVar2;
            } else {
                aseVar = null;
            }
            LinearLayout j4 = s98.j(context, 0);
            e61 e61Var3 = new e61(T5.getResourceProvider(), context, true);
            e61Var3.setRoundRadius(24);
            int i9 = eve.j7;
            e61Var3.setColor(T5.getThemedColor(i9));
            if (e61Var3.getBackground() != null) {
                Drawable background = e61Var3.getBackground();
                bwe M9 = fwe.M(i9);
                e61Var3.setBackground(background);
                str4 = null;
                fwe.j(e61Var3, background, M9, null, resourceProvider);
            } else {
                str4 = null;
            }
            e61Var3.setText(md6.M0(2131751527, str4));
            j4.addView(e61Var3, f2i.q(-1, 48, 1.0f, jq7.D1, 0, 0, 5, 0));
            e61 e61Var4 = new e61(T5.getResourceProvider(), context, true);
            e61Var4.setRoundRadius(24);
            e61Var4.setText(md6.M0(2131753079, null));
            j4.addView(e61Var4, f2i.q(-1, 48, 1.0f, jq7.D1, 5, 0, 0, 0));
            j.addView(j4, f2i.t(-1, -2, 7, 12, 12, 12, 8));
            g.A0 = new y75(e61Var4, (byte) 1);
            boolean[] zArr = {false};
            ny0[] ny0VarArr = {null};
            f6c[] f6cVarArr = {null};
            g.q0(eve.U6);
            String[] strArr = {str2};
            ase aseVar3 = aseVar;
            pt7 pt7Var = new pt7(iArr, e61Var4, e61Var3, leeVar, g, z, str, s8dVar2, strArr, z2, sw0Var, str6, resourceProvider);
            e61 e61Var5 = e61Var4;
            e61 e61Var6 = e61Var3;
            if (v8dVar2.user_id_hint != 0 && yhf.h(i).e() != v8dVar2.user_id_hint) {
                int size = arrayList3.size();
                int i10 = 0;
                while (i10 < size) {
                    arrayList = arrayList3;
                    Object obj = arrayList.get(i10);
                    i10++;
                    Integer num = (Integer) obj;
                    e61Var = e61Var5;
                    e61Var2 = e61Var6;
                    if (yhf.h(num.intValue()).e() == v8dVar2.user_id_hint) {
                        pt7Var.a(num);
                        break;
                    } else {
                        e61Var6 = e61Var2;
                        e61Var5 = e61Var;
                        arrayList3 = arrayList;
                    }
                }
            }
            e61Var = e61Var5;
            e61Var2 = e61Var6;
            arrayList = arrayList3;
            frameLayout2.setOnClickListener(new aj(g, frameLayout3, arrayList, iArr, pt7Var, (byte) 10));
            boolean[] zArr2 = new boolean[1];
            final e61 e61Var7 = e61Var2;
            final e61 e61Var8 = e61Var;
            e61Var7.setOnClickListener(new t53(e61Var8, leeVar, zArr2, g, e61Var7, sw0Var, i));
            final boolean[] zArr3 = new boolean[1];
            final ug ugVar = new ug((Object) v8dVar2, (Object) strArr, (Object) context, i, (Object) new qt7(e61Var8, e61Var7, v8dVar2, f6cVarArr, leeVar, strArr, aseVar3, zArr3, zArr, iArr, zArr2, g, str6, resourceProvider, z, str, sw0Var), (Object) T5, (byte) 8);
            final boolean z8 = z6;
            final boolean z9 = z3;
            e61Var8.setOnClickListener(new View.OnClickListener() { // from class: kt7
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    if (e61.this.U || e61Var7.U) {
                        return;
                    }
                    v8d v8dVar3 = v8dVar2;
                    boolean z10 = v8dVar3.request_phone_number;
                    final ug ugVar2 = ugVar;
                    if (!z10) {
                        ugVar2.run();
                        return;
                    }
                    final byte b9 = 0;
                    w8d f2 = yhf.h(iArr[0]).f();
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, T5.getResourceProvider(), context);
                    String M0 = md6.M0(2131753075, null);
                    bf bfVar = alertDialog$Builder.a;
                    bfVar.V = M0;
                    String r = (!z8 || z9) ? str6 : hif.r(v8dVar3.bot);
                    final byte b10 = 1;
                    bfVar.X = pm.X2(md6.a0(null, null, 2131753072, r, x98.g().f("+" + f2.phone).replaceAll(" ", " ")));
                    String M02 = md6.M0(2131753073, null);
                    final boolean[] zArr4 = zArr3;
                    alertDialog$Builder.g(M02, new te() { // from class: mt7
                        @Override // te
                        public final void r(bf bfVar2, int i11) {
                            byte b11 = b9;
                            ug ugVar3 = ugVar2;
                            boolean[] zArr5 = zArr4;
                            switch (b11) {
                                case 0:
                                    zArr5[0] = false;
                                    ugVar3.run();
                                    break;
                                default:
                                    zArr5[0] = true;
                                    ugVar3.run();
                                    break;
                            }
                        }
                    });
                    alertDialog$Builder.j(md6.M0(2131753074, null), new te() { // from class: mt7
                        @Override // te
                        public final void r(bf bfVar2, int i11) {
                            byte b11 = b10;
                            ug ugVar3 = ugVar2;
                            boolean[] zArr5 = zArr4;
                            switch (b11) {
                                case 0:
                                    zArr5[0] = false;
                                    ugVar3.run();
                                    break;
                                default:
                                    zArr5[0] = true;
                                    ugVar3.run();
                                    break;
                            }
                        }
                    });
                    alertDialog$Builder.c(-2);
                    alertDialog$Builder.o();
                }
            });
            g.setOnDismissListener(new ov0(zArr, f6cVarArr, ny0VarArr, new ny0[1]));
            ny0 ny0Var = a;
            if (ny0Var != null) {
                ny0Var.dismiss();
                a = null;
            }
            c75 c75Var = new c75(v8dVar2, g, ny0VarArr, context, iArr, resourceProvider, zArr, f6cVarArr, ugVar);
            if (v8dVar2.match_codes_first && !v8dVar2.match_codes.isEmpty() && TextUtils.isEmpty(strArr[0])) {
                a = c(context, i, v8dVar2.match_codes, str6, new ot7(context, strArr, leeVar, i, c75Var, str6, resourceProvider), false, new g56((Object) zArr2, (Object) sw0Var, (Object) leeVar, i, (byte) 15), T5.getResourceProvider());
            } else {
                c75Var.run();
            }
        }
    }

    public static ny0 c(Context context, int i, ArrayList arrayList, String str, xjf xjfVar, boolean z, Runnable runnable, ave aveVar) {
        int i2;
        Drawable drawable;
        ny0[] ny0VarArr = new ny0[1];
        ny0 g = s98.g(1, null, context, false);
        LinearLayout j = s98.j(context, 1);
        g.Q = j;
        TextView textView = new TextView(context);
        textView.setTypeface(pm.o());
        textView.setGravity(17);
        textView.setTextSize(1, 18.0f);
        fwe.X(textView, eve.A6, aveVar);
        j.addView(textView, f2i.t(-1, -2, 1, 0, 25, 0, 19));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(17);
        linearLayout.setPadding(0, pm.M(19.0f), 0, pm.M(19.0f));
        j.addView(linearLayout, f2i.t(-1, -2, 1, 0, 0, 0, 0));
        if (ConnectionsManager.getInstance(i).isTestBackend()) {
            i2 = 0;
            while (i2 < 4) {
                if (yhf.h(i2).o() && !ConnectionsManager.getInstance(i2).isTestBackend()) {
                    break;
                }
                i2++;
            }
        }
        i2 = i;
        vf0[] vf0VarArr = new vf0[arrayList.size()];
        boolean z2 = true;
        int i3 = 0;
        while (i3 < arrayList.size()) {
            String str2 = (String) arrayList.get(i3);
            FrameLayout frameLayout = new FrameLayout(context);
            int M = pm.M(70.0f);
            int i4 = eve.A6;
            ny0 ny0Var = g;
            int i5 = i3;
            ShapeDrawable I = eve.I(M, eve.q1(0.05f, eve.u0(i4, aveVar)));
            bwe K = fwe.K(0.05f, i4);
            frameLayout.setBackground(I);
            fwe.j(frameLayout, I, K, null, aveVar);
            hw3 f = lw3.f(str2);
            if (f == null) {
                drawable = new ub1(new tre(str2, 30.0f, pm.o()), aveVar, false, (byte) 3);
                z2 = false;
            } else {
                drawable = f;
            }
            vf0 vf0Var = new vf0(context);
            vf0VarArr[i5] = vf0Var;
            vf0Var.getImageReceiver().d = i2;
            vf0Var.k(null, null, null, null, drawable, null);
            jq7.i(vf0Var);
            frameLayout.addView(vf0Var, f2i.e(40, 40, 17));
            linearLayout.addView(frameLayout, f2i.t(70, 70, 16, i5 == 0 ? 0 : 24, 0, 0, 0));
            bai.a(frameLayout);
            frameLayout.setOnClickListener(new zy4(ny0VarArr, xjfVar, str2, (byte) 10));
            i3 = i5 + 1;
            g = ny0Var;
        }
        ny0 ny0Var2 = g;
        m5c m5cVar = new m5c();
        m5cVar.short_name = "RestrictedEmoji";
        ut6.e0(i2).n0(m5cVar, null, false, false, new m55(arrayList, vf0VarArr, (byte) 15));
        textView.setText(md6.M0(z2 ? 2131753070 : 2131753071, null));
        TextView textView2 = new TextView(context);
        textView2.setGravity(17);
        textView2.setTextSize(1, 12.0f);
        fwe.X(textView2, eve.s6, aveVar);
        textView2.setText(pm.R2(md6.a0(null, null, 2131753078, str), eve.xi, null, null, false));
        j.addView(textView2, f2i.t(-1, -2, 1, 0, 23, 0, 11));
        e61 g2 = dja.g(24, aveVar, context, true);
        if (z) {
            g2.e();
            g2.setText(md6.M0(2131752532, null));
        } else {
            int i6 = eve.j7;
            g2.setColor(eve.u0(i6, aveVar));
            if (g2.getBackground() != null) {
                Drawable background = g2.getBackground();
                bwe M2 = fwe.M(i6);
                g2.setBackground(background);
                fwe.j(g2, background, M2, null, aveVar);
            }
            g2.setText(md6.M0(2131751527, null));
        }
        j.addView(g2, f2i.t(-1, 48, 7, 12, 12, 12, 12));
        g2.setOnClickListener(new zy4(g2, ny0VarArr, runnable, (byte) 11));
        ny0Var2.show();
        ny0VarArr[0] = ny0Var2;
        return ny0Var2;
    }
}
