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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public abstract class bz7 {
    public static vy0 a;

    public static m41 a() {
        Context context;
        Context context2;
        e S = LaunchActivity.S();
        HashSet hashSet = fy0.b1;
        if (!hashSet.isEmpty()) {
            Iterator it = hashSet.iterator();
            fy0 fy0Var = null;
            while (it.hasNext()) {
                fy0 fy0Var2 = (fy0) it.next();
                if (fy0Var2.a1) {
                    fy0Var = fy0Var2;
                }
            }
            if (fy0Var != null) {
                if (S == null || S.getParentActivity() == null) {
                    context2 = LaunchActivity.I1;
                    if (context2 == null) {
                        context2 = a.b;
                    }
                } else {
                    context2 = S.getParentActivity();
                }
                return new m41(x21.a(context2), null);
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
                    context = LaunchActivity.I1;
                    if (context == null) {
                        context = a.b;
                    }
                } else {
                    context = S.getParentActivity();
                }
                return new m41(x21.a(context), null);
            }
        }
        return (S == null || S.getLastSheet() == null || S.getLastSheet().j() == null) ? m41.b0(S) : S.getLastSheet().j();
    }

    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v15, types: [ayb, java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v16 */
    public static void b(boolean z, int i, TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth, TLRPC.UrlAuthResult urlAuthResult, String str, TLRPC.UrlAuthResult urlAuthResult2, String str2, boolean z2, zw0 zw0Var) {
        final Context context;
        ayb aybVar;
        String str3;
        FrameLayout frameLayout;
        boolean z3;
        ?? r9;
        cvb cvbVar;
        String str4;
        o61 o61Var;
        o61 o61Var2;
        ArrayList arrayList;
        e S;
        String str5;
        e S2;
        Context context2;
        if (urlAuthResult instanceof TLRPC.TL_urlAuthResultAccepted) {
            TLRPC.TL_urlAuthResultAccepted tL_urlAuthResultAccepted = (TLRPC.TL_urlAuthResultAccepted) urlAuthResult;
            if (zw0Var == null || (!TextUtils.isEmpty(tL_messages_requestUrlAuth.in_app_origin) && TextUtils.equals(zw0Var.getOriginHost(), tL_messages_requestUrlAuth.in_app_origin))) {
                if (!TextUtils.isEmpty(tL_urlAuthResultAccepted.url)) {
                    if (zw0Var != null) {
                        zw0Var.v("oauth_result_confirmed", zw0.x(tL_urlAuthResultAccepted.url, "result_url"));
                        return;
                    }
                    e S3 = LaunchActivity.S();
                    if (S3 != null) {
                        v11.w(S3.getContext(), tL_urlAuthResultAccepted.url, true);
                        return;
                    }
                    return;
                }
                boolean z4 = urlAuthResult2 instanceof TLRPC.TL_urlAuthResultRequest;
                if (z4) {
                    TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = (TLRPC.TL_urlAuthResultRequest) urlAuthResult2;
                    str5 = tL_urlAuthResultRequest.is_app ? !TextUtils.isEmpty(tL_urlAuthResultRequest.verified_app_name) ? tL_urlAuthResultRequest.verified_app_name : ii6.M0(2131743383, null) : tL_urlAuthResultRequest.domain;
                } else {
                    str5 = null;
                }
                if (!TextUtils.isEmpty(str5)) {
                    a().I(R.raw.contact_check, ii6.M0(2131753113, null), bm.O2(eyb.v0(null, eyb.pj, false), ii6.a0(null, null, z4 && ((TLRPC.TL_urlAuthResultRequest) urlAuthResult2).request_phone_number && !z2 ? 2131753112 : 2131753114, str5))).j();
                }
                if (zw0Var != null) {
                    zw0Var.v("oauth_result_confirmed", zw0.x(null, "result_url"));
                    return;
                } else {
                    if (!z || (S2 = LaunchActivity.S()) == null || (context2 = S2.getContext()) == null) {
                        return;
                    }
                    bm.g3(new jh1(context2, (byte) 5), 800L);
                    return;
                }
            }
            return;
        }
        if (urlAuthResult instanceof TLRPC.TL_urlAuthResultDefault) {
            if (zw0Var != null) {
                return;
            }
            if (TextUtils.isEmpty(tL_messages_requestUrlAuth.url)) {
                if (TextUtils.isEmpty(str) || (S = LaunchActivity.S()) == null) {
                    return;
                }
                dk.n0(S, str, false, urlAuthResult2 == null);
                return;
            }
            e S4 = LaunchActivity.S();
            if (S4 != null) {
                dk.n0(S4, tL_messages_requestUrlAuth.url, false, urlAuthResult2 == null);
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
            ayb resourceProvider = S5.getResourceProvider();
            vy0 g = qs9.g(1, S5.getResourceProvider(), context, false);
            FrameLayout frameLayout2 = new FrameLayout(context);
            g.N = frameLayout2;
            ArrayList arrayList2 = new ArrayList();
            boolean isTestBackend = ConnectionsManager.getInstance(i).isTestBackend();
            arrayList2.clear();
            for (int i2 = 0; i2 < 4; i2++) {
                if (glc.h(i2).o() && ConnectionsManager.getInstance(i2).isTestBackend() == isTestBackend) {
                    arrayList2.add(Integer.valueOf(i2));
                }
            }
            Collections.sort(arrayList2, new os7((byte) 2));
            boolean z5 = tL_messages_requestUrlAuth.peer != null;
            final boolean z6 = tL_urlAuthResultRequest2.is_app;
            FrameLayout frameLayout3 = new FrameLayout(context);
            FrameLayout frameLayout4 = new FrameLayout(context);
            int M = bm.M(14.0f);
            int i3 = eyb.c5;
            Drawable Y = eyb.Y(M, S5.getThemedColor(i3));
            czb M2 = gzb.M(i3);
            frameLayout4.setBackground(Y);
            gzb.j(frameLayout4, Y, M2, null, resourceProvider);
            mf0 mf0Var = new mf0(context);
            mf0Var.setRoundRadius(bm.M(14.0f));
            mf0Var.getImageReceiver().B0 = true;
            ad0 ad0Var = new ad0((ayb) null);
            final int[] iArr = {i};
            TLRPC.User f = glc.h(iArr[0]).f();
            ad0Var.q(f);
            mf0Var.g(f, ad0Var);
            frameLayout4.addView(mf0Var, j3f.e(28, 28, sv7.z1));
            ImageView imageView = new ImageView(context);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            int i4 = eyb.l5;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            gzb.s(imageView, i4, resourceProvider, mode);
            imageView.setImageResource(R.drawable.arrows_select);
            frameLayout4.addView(imageView, j3f.d(18, 18.0f, 21, 0.0f, 0.0f, 4.0f, 0.0f));
            frameLayout3.addView(frameLayout4, j3f.e(52, 28, 17));
            frameLayout3.setPadding(bm.M(8.0f), bm.M(4.0f), bm.M(8.0f), 0);
            frameLayout2.addView(frameLayout3, j3f.q(-2, -2, 0.0f, 51, 6, 4, 6, 0));
            t9f.a(frameLayout3);
            if (arrayList2.size() <= 1 || tL_messages_requestUrlAuth.peer != null) {
                frameLayout3.setVisibility(8);
            }
            LinearLayout i5 = qs9.i(context, 1);
            frameLayout2.addView(i5, j3f.e(-1, -1, sv7.D1));
            mf0 mf0Var2 = new mf0(context);
            mf0Var2.setRoundRadius(bm.M(40.0f));
            ad0 ad0Var2 = new ad0((ayb) null);
            ad0Var2.q(tL_urlAuthResultRequest2.bot);
            mf0Var2.g(tL_urlAuthResultRequest2.bot, ad0Var2);
            i5.addView(mf0Var2, j3f.t(80, 80, 49, 0, 21, 0, 16));
            if (!tL_urlAuthResultRequest2.is_app) {
                aybVar = null;
                str3 = tL_urlAuthResultRequest2.domain;
            } else if (TextUtils.isEmpty(tL_urlAuthResultRequest2.verified_app_name)) {
                aybVar = null;
                str3 = ii6.M0(2131743383, null);
            } else {
                str3 = tL_urlAuthResultRequest2.verified_app_name;
                aybVar = null;
            }
            final String str6 = str3;
            int i6 = eyb.d5;
            TextView b = mbf.b(context, 20.0f, i6, true, aybVar);
            b.setGravity(17);
            b.setText(bm.P2(ii6.a0(null, null, 2131753100, str6), eyb.xi, S5.getResourceProvider(), null, false));
            i5.addView(b, j3f.s(-1, -2, 49, 32.0f, 0.0f, 32.0f, 9.66f));
            TextView b2 = mbf.b(context, 14.0f, i6, false, null);
            b2.setGravity(17);
            b2.setText(bm.V2(ii6.M0(z6 ? 2131753121 : z5 ? 2131753119 : 2131753101, null)));
            i5.addView(b2, j3f.t(-1, -2, 49, 32, 0, 32, 24));
            if (TextUtils.isEmpty(tL_urlAuthResultRequest2.platform) && TextUtils.isEmpty(tL_urlAuthResultRequest2.browser) && TextUtils.isEmpty(tL_urlAuthResultRequest2.region) && TextUtils.isEmpty(tL_urlAuthResultRequest2.ip)) {
                frameLayout = frameLayout4;
            } else {
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setClipToPadding(false);
                linearLayout.setClipChildren(false);
                linearLayout.setOrientation(1);
                int M3 = bm.M(16.0f);
                int i7 = eyb.X5;
                Drawable a0 = eyb.a0(M3, S5.getThemedColor(i7));
                czb M4 = gzb.M(i7);
                linearLayout.setBackground(a0);
                gzb.j(linearLayout, a0, M4, null, resourceProvider);
                i5.addView(linearLayout, j3f.t(-1, -2, 55, 9, -3, 9, -3));
                if (TextUtils.isEmpty(tL_urlAuthResultRequest2.platform) && TextUtils.isEmpty(tL_urlAuthResultRequest2.browser)) {
                    frameLayout = frameLayout4;
                } else {
                    LinearLayout i8 = qs9.i(context, 0);
                    ImageView imageView2 = new ImageView(context);
                    imageView2.setImageResource(R.drawable.msg2_devices);
                    gzb.s(imageView2, i6, resourceProvider, mode);
                    i8.addView(imageView2, j3f.t(24, 24, 19, 17, 0, 20, 0));
                    LinearLayout linearLayout2 = new LinearLayout(context);
                    linearLayout2.setOrientation(1);
                    i8.addView(linearLayout2, j3f.s(-1, -2, 55, 0.0f, 10.66f, 20.0f, 11.0f));
                    TextView b3 = mbf.b(context, 16.0f, i6, false, null);
                    b3.setText(TextUtils.isEmpty(tL_urlAuthResultRequest2.platform) ? "—" : tL_urlAuthResultRequest2.platform);
                    linearLayout2.addView(b3, j3f.s(-1, -2, 55, 0.0f, 0.0f, 0.0f, 4.33f));
                    TextView b4 = mbf.b(context, 13.0f, eyb.s6, false, null);
                    b4.setText(TextUtils.isEmpty(tL_urlAuthResultRequest2.browser) ? "—" : tL_urlAuthResultRequest2.browser);
                    frameLayout = frameLayout4;
                    linearLayout2.addView(b4, j3f.r(-1, -2, 55));
                    linearLayout.addView(i8, j3f.o(-1, -2));
                }
                if (TextUtils.isEmpty(tL_urlAuthResultRequest2.region) && TextUtils.isEmpty(tL_urlAuthResultRequest2.ip)) {
                    z3 = false;
                    r9 = 0;
                } else {
                    LinearLayout i9 = qs9.i(context, 0);
                    ImageView imageView3 = new ImageView(context);
                    imageView3.setImageResource(R.drawable.msg2_language);
                    gzb.s(imageView3, i6, resourceProvider, mode);
                    i9.addView(imageView3, j3f.t(24, 24, 19, 17, 0, 20, 0));
                    LinearLayout linearLayout3 = new LinearLayout(context);
                    linearLayout3.setOrientation(1);
                    i9.addView(linearLayout3, j3f.s(-1, -2, 55, 0.0f, 10.66f, 20.0f, 11.0f));
                    TextView b5 = mbf.b(context, 16.0f, i6, false, null);
                    b5.setText(TextUtils.isEmpty(tL_urlAuthResultRequest2.region) ? "—" : tL_urlAuthResultRequest2.region);
                    linearLayout3.addView(b5, j3f.s(-1, -2, 55, 0.0f, 0.0f, 0.0f, 4.33f));
                    z3 = false;
                    r9 = 0;
                    TextView b6 = mbf.b(context, 13.0f, eyb.s6, false, null);
                    b6.setText(TextUtils.isEmpty(tL_urlAuthResultRequest2.ip) ? "—" : ii6.a0(null, null, 2131753120, tL_urlAuthResultRequest2.ip));
                    linearLayout3.addView(b6, j3f.r(-1, -2, 55));
                    linearLayout.addView(i9, j3f.o(-1, -2));
                }
                TextView b7 = mbf.b(context, 14.0f, eyb.s6, z3, r9);
                b7.setText(ii6.M0(2131753118, r9));
                i5.addView(b7, j3f.t(-1, -2, 55, 22, 5, 22, 20));
            }
            if (tL_urlAuthResultRequest2.request_write_access) {
                FrameLayout frameLayout5 = new FrameLayout(context);
                int M5 = bm.M(16.0f);
                int i10 = eyb.X5;
                InsetDrawable a02 = eyb.a0(M5, S5.getThemedColor(i10));
                czb M6 = gzb.M(i10);
                frameLayout5.setBackground(a02);
                gzb.j(frameLayout5, a02, M6, null, resourceProvider);
                cvb cvbVar2 = new cvb(context, S5.getResourceProvider());
                cvbVar2.f(ii6.M0(2131753123, null), true, false);
                int themedColor = S5.getThemedColor(i10);
                int i11 = eyb.c6;
                xv9 W = eyb.W(themedColor, S5.getThemedColor(i11), 16, 16);
                czb M7 = gzb.M(i10);
                czb M8 = gzb.M(i11);
                cvbVar2.setBackground(W);
                gzb.j(cvbVar2, W, M7, M8, resourceProvider);
                cvbVar2.setOnClickListener(new ec7(cvbVar2, (byte) 4));
                frameLayout5.addView(cvbVar2, j3f.e(-1, -1, sv7.D1));
                i5.addView(frameLayout5, j3f.t(-1, -2, 7, 9, -3, 9, -3));
                TextView b8 = mbf.b(context, 14.0f, eyb.s6, false, null);
                b8.setText(ii6.a0(null, null, 2131753122, tlc.r(tL_urlAuthResultRequest2.bot)));
                i5.addView(b8, j3f.t(-1, -2, 55, 22, 6, 22, 20));
                cvbVar = cvbVar2;
            } else {
                cvbVar = null;
            }
            LinearLayout i12 = qs9.i(context, 0);
            o61 o61Var3 = new o61(S5.getResourceProvider(), context, true);
            o61Var3.setRoundRadius(24);
            int i13 = eyb.j7;
            o61Var3.setColor(S5.getThemedColor(i13));
            if (o61Var3.getBackground() != null) {
                Drawable background = o61Var3.getBackground();
                czb M9 = gzb.M(i13);
                o61Var3.setBackground(background);
                str4 = null;
                gzb.j(o61Var3, background, M9, null, resourceProvider);
            } else {
                str4 = null;
            }
            o61Var3.setText(ii6.M0(2131751563, str4));
            i12.addView(o61Var3, j3f.q(-1, 48, 1.0f, sv7.D1, 0, 0, 5, 0));
            o61 o61Var4 = new o61(S5.getResourceProvider(), context, true);
            o61Var4.setRoundRadius(24);
            o61Var4.setText(ii6.M0(2131753111, null));
            i12.addView(o61Var4, j3f.q(-1, 48, 1.0f, sv7.D1, 5, 0, 0, 0));
            i5.addView(i12, j3f.t(-1, -2, 7, 12, 12, 12, 8));
            g.x0 = new az7(o61Var4);
            boolean[] zArr = {false};
            vy0[] vy0VarArr = {null};
            TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr = {null};
            g.p0(eyb.U6);
            String[] strArr = {str2};
            cvb cvbVar3 = cvbVar;
            final boolean z7 = z5;
            ArrayList arrayList3 = arrayList2;
            yy7 yy7Var = new yy7(iArr, o61Var4, o61Var3, tL_messages_requestUrlAuth, g, z, str, urlAuthResult2, strArr, z2, zw0Var, str6, resourceProvider);
            o61 o61Var5 = o61Var4;
            o61 o61Var6 = o61Var3;
            if (tL_urlAuthResultRequest2.user_id_hint != 0 && glc.h(i).e() != tL_urlAuthResultRequest2.user_id_hint) {
                int size = arrayList3.size();
                int i14 = 0;
                while (i14 < size) {
                    arrayList = arrayList3;
                    Object obj = arrayList.get(i14);
                    i14++;
                    Integer num = (Integer) obj;
                    o61Var = o61Var5;
                    o61Var2 = o61Var6;
                    if (glc.h(num.intValue()).e() == tL_urlAuthResultRequest2.user_id_hint) {
                        yy7Var.a(num);
                        break;
                    } else {
                        o61Var6 = o61Var2;
                        o61Var5 = o61Var;
                        arrayList3 = arrayList;
                    }
                }
            }
            o61Var = o61Var5;
            o61Var2 = o61Var6;
            arrayList = arrayList3;
            frameLayout3.setOnClickListener(new hi(g, frameLayout, arrayList, iArr, yy7Var, (byte) 11));
            boolean[] zArr2 = new boolean[1];
            final o61 o61Var7 = o61Var2;
            final o61 o61Var8 = o61Var;
            o61Var7.setOnClickListener(new g93(o61Var8, tL_messages_requestUrlAuth, zArr2, g, o61Var7, zw0Var, i));
            final boolean[] zArr3 = new boolean[1];
            final of ofVar = new of((Object) tL_urlAuthResultRequest2, (Object) strArr, (Object) context, i, (Object) new zy7(o61Var8, o61Var7, tL_urlAuthResultRequest2, inputtonconnectoauthsessionArr, tL_messages_requestUrlAuth, strArr, cvbVar3, zArr3, zArr, iArr, zArr2, g, str6, resourceProvider, z, str, zw0Var), (Object) S5, (byte) 7);
            o61Var8.setOnClickListener(new View.OnClickListener() { // from class: ty7
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    if (o61.this.R || o61Var7.R) {
                        return;
                    }
                    TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest3 = tL_urlAuthResultRequest2;
                    boolean z8 = tL_urlAuthResultRequest3.request_phone_number;
                    final of ofVar2 = ofVar;
                    if (!z8) {
                        ofVar2.run();
                        return;
                    }
                    final byte b9 = 0;
                    TLRPC.User f2 = glc.h(iArr[0]).f();
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, S5.getResourceProvider(), context);
                    String M0 = ii6.M0(2131753107, null);
                    de deVar = alertDialog$Builder.a;
                    deVar.S = M0;
                    String r = (!z7 || z6) ? str6 : tlc.r(tL_urlAuthResultRequest3.bot);
                    final byte b10 = 1;
                    deVar.U = bm.V2(ii6.a0(null, null, 2131753104, r, wf8.g().f("+" + f2.phone).replaceAll(" ", " ")));
                    String M02 = ii6.M0(2131753105, null);
                    final boolean[] zArr4 = zArr3;
                    alertDialog$Builder.g(M02, new vd() { // from class: uy7
                        @Override // vd
                        public final void o(de deVar2, int i15) {
                            byte b11 = b9;
                            of ofVar3 = ofVar2;
                            boolean[] zArr5 = zArr4;
                            switch (b11) {
                                case 0:
                                    zArr5[0] = false;
                                    ofVar3.run();
                                    break;
                                default:
                                    zArr5[0] = true;
                                    ofVar3.run();
                                    break;
                            }
                        }
                    });
                    alertDialog$Builder.j(ii6.M0(2131753106, null), new vd() { // from class: uy7
                        @Override // vd
                        public final void o(de deVar2, int i15) {
                            byte b11 = b10;
                            of ofVar3 = ofVar2;
                            boolean[] zArr5 = zArr4;
                            switch (b11) {
                                case 0:
                                    zArr5[0] = false;
                                    ofVar3.run();
                                    break;
                                default:
                                    zArr5[0] = true;
                                    ofVar3.run();
                                    break;
                            }
                        }
                    });
                    alertDialog$Builder.c(-2);
                    alertDialog$Builder.o();
                }
            });
            g.setOnDismissListener(new vv0(zArr, inputtonconnectoauthsessionArr, vy0VarArr, new vy0[1]));
            vy0 vy0Var = a;
            if (vy0Var != null) {
                vy0Var.dismiss();
                a = null;
            }
            ca5 ca5Var = new ca5(tL_urlAuthResultRequest2, g, vy0VarArr, context, iArr, resourceProvider, zArr, inputtonconnectoauthsessionArr, ofVar);
            if (tL_urlAuthResultRequest2.match_codes_first && !tL_urlAuthResultRequest2.match_codes.isEmpty() && TextUtils.isEmpty(strArr[0])) {
                a = c(context, i, tL_urlAuthResultRequest2.match_codes, str6, new xy7(context, strArr, tL_messages_requestUrlAuth, i, ca5Var, str6, resourceProvider), false, new oa6((Object) zArr2, (Object) zw0Var, (Object) tL_messages_requestUrlAuth, i, (byte) 17), S5.getResourceProvider());
            } else {
                ca5Var.run();
            }
        }
    }

    public static vy0 c(Context context, int i, ArrayList arrayList, String str, zmc zmcVar, boolean z, Runnable runnable, ayb aybVar) {
        int i2;
        Drawable drawable;
        vy0[] vy0VarArr = new vy0[1];
        vy0 g = qs9.g(1, null, context, false);
        LinearLayout i3 = qs9.i(context, 1);
        g.N = i3;
        TextView textView = new TextView(context);
        textView.setTypeface(bm.o());
        textView.setGravity(17);
        textView.setTextSize(1, 18.0f);
        gzb.X(textView, eyb.A6, aybVar);
        i3.addView(textView, j3f.t(-1, -2, 1, 0, 25, 0, 19));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(17);
        linearLayout.setPadding(0, bm.M(19.0f), 0, bm.M(19.0f));
        i3.addView(linearLayout, j3f.t(-1, -2, 1, 0, 0, 0, 0));
        if (ConnectionsManager.getInstance(i).isTestBackend()) {
            i2 = 0;
            while (i2 < 4) {
                if (glc.h(i2).o() && !ConnectionsManager.getInstance(i2).isTestBackend()) {
                    break;
                }
                i2++;
            }
        }
        i2 = i;
        mf0[] mf0VarArr = new mf0[arrayList.size()];
        boolean z2 = true;
        int i4 = 0;
        while (i4 < arrayList.size()) {
            String str2 = (String) arrayList.get(i4);
            FrameLayout frameLayout = new FrameLayout(context);
            int M = bm.M(70.0f);
            int i5 = eyb.A6;
            vy0 vy0Var = g;
            int i6 = i4;
            ShapeDrawable H = eyb.H(M, eyb.p1(0.05f, eyb.u0(i5, aybVar)));
            czb K = gzb.K(0.05f, i5);
            frameLayout.setBackground(H);
            gzb.j(frameLayout, H, K, null, aybVar);
            ny3 f = ry3.f(str2);
            if (f == null) {
                drawable = new mc1(new vub(str2, 30.0f, bm.o()), aybVar, (byte) 3);
                z2 = false;
            } else {
                drawable = f;
            }
            mf0 mf0Var = new mf0(context);
            mf0VarArr[i6] = mf0Var;
            mf0Var.getImageReceiver().d = i2;
            mf0Var.k(null, null, null, null, drawable, null);
            sv7.i(mf0Var);
            frameLayout.addView(mf0Var, j3f.e(40, 40, 17));
            linearLayout.addView(frameLayout, j3f.t(70, 70, 16, i6 == 0 ? 0 : 24, 0, 0, 0));
            t9f.a(frameLayout);
            frameLayout.setOnClickListener(new ux4(vy0VarArr, zmcVar, str2, (byte) 11));
            i4 = i6 + 1;
            g = vy0Var;
        }
        vy0 vy0Var2 = g;
        TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
        tL_inputStickerSetShortName.short_name = "RestrictedEmoji";
        qy6.d0(i2).m0(tL_inputStickerSetShortName, null, false, false, new m85(arrayList, mf0VarArr, (byte) 14));
        textView.setText(ii6.M0(z2 ? 2131753102 : 2131753103, null));
        TextView textView2 = new TextView(context);
        textView2.setGravity(17);
        textView2.setTextSize(1, 12.0f);
        gzb.X(textView2, eyb.s6, aybVar);
        textView2.setText(bm.P2(ii6.a0(null, null, 2131753110, str), eyb.xi, null, null, false));
        i3.addView(textView2, j3f.t(-1, -2, 1, 0, 23, 0, 11));
        o61 i7 = l4c.i(24, aybVar, context, true);
        if (z) {
            i7.e();
            i7.setText(ii6.M0(2131752564, null));
        } else {
            int i8 = eyb.j7;
            i7.setColor(eyb.u0(i8, aybVar));
            if (i7.getBackground() != null) {
                Drawable background = i7.getBackground();
                czb M2 = gzb.M(i8);
                i7.setBackground(background);
                gzb.j(i7, background, M2, null, aybVar);
            }
            i7.setText(ii6.M0(2131751563, null));
        }
        i3.addView(i7, j3f.t(-1, 48, 7, 12, 12, 12, 12));
        i7.setOnClickListener(new ux4(i7, vy0VarArr, runnable, (byte) 12));
        vy0Var2.show();
        vy0VarArr[0] = vy0Var2;
        return vy0Var2;
    }
}
