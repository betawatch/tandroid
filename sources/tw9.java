// default package

import android.app.Dialog;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapShader;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Shader;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.Calendar;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.VoIPDebugToSend;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ThemeActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tw9 implements gfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ tw9(v0a v0aVar, View view) {
        this.a = (byte) 1;
        this.c = v0aVar;
        this.b = view;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01ea  */
    @Override // gfc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        int i;
        int i2;
        na9 L;
        byte b = this.a;
        byte b2 = 2;
        byte b3 = 0;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                View view = (View) obj3;
                vu4 vu4Var = (vu4) obj2;
                Bitmap bitmap = (Bitmap) obj;
                if (view.getWidth() > 0 && view.getHeight() > 0) {
                    int[] iArr = new int[2];
                    view.getLocationOnScreen(iArr);
                    float f = iArr[0];
                    Point point = gl.q;
                    int j = Utilities.j((int) ((f / point.x) * bitmap.getWidth()), bitmap.getWidth(), 0);
                    int j2 = Utilities.j((int) ((iArr[1] / ((point.y + gl.m) + gl.n)) * bitmap.getHeight()), bitmap.getHeight(), 0);
                    int j3 = Utilities.j((int) ((view.getWidth() / point.x) * bitmap.getWidth()), bitmap.getWidth() - j, 0);
                    int j4 = Utilities.j((int) ((view.getHeight() / ((point.y + gl.m) + gl.n)) * bitmap.getHeight()), bitmap.getHeight() - j2, 0);
                    if ((j != 0 || j2 != 0 || j3 != bitmap.getWidth() || j4 != bitmap.getHeight()) && j3 > 0 && j4 > 0) {
                        bitmap = Bitmap.createBitmap(bitmap, j, j2, j3, j4);
                    }
                }
                ColorMatrix colorMatrix = new ColorMatrix();
                gl.i(colorMatrix, pqb.I.o() ? 0.04f : 0.25f);
                gl.h(colorMatrix, pqb.I.o() ? -0.04f : -0.07f);
                Bitmap l = gl.l(bitmap, colorMatrix);
                l.setHasAlpha(false);
                ColorMatrix colorMatrix2 = new ColorMatrix();
                colorMatrix2.setSaturation(pqb.I.o() ? 2.0f : 3.0f);
                gl.h(colorMatrix2, pqb.I.o() ? -0.2f : -0.07f);
                Bitmap l2 = gl.l(bitmap, colorMatrix2);
                l2.setHasAlpha(false);
                bitmap.recycle();
                vu4Var.a(l, l2);
                break;
            case 1:
                v0a v0aVar = (v0a) obj2;
                View view2 = (View) obj3;
                Bitmap bitmap2 = (Bitmap) obj;
                if (view2 != null) {
                    view2.setVisibility(0);
                }
                v0aVar.f = bitmap2;
                Paint paint = new Paint(1);
                v0aVar.n = paint;
                Bitmap bitmap3 = v0aVar.f;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap3, tileMode, tileMode);
                v0aVar.h = bitmapShader;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix3 = new ColorMatrix();
                gl.i(colorMatrix3, pqb.I.o() ? 0.05f : 0.25f);
                gl.h(colorMatrix3, pqb.I.o() ? -0.02f : -0.04f);
                v0aVar.n.setColorFilter(new ColorMatrixColorFilter(colorMatrix3));
                v0aVar.r = new Matrix();
                break;
            case 2:
                l7a l7aVar = (l7a) obj3;
                TLRPC.User user = (TLRPC.User) obj2;
                long j5 = l7aVar.U1;
                Runnable runnable = l7aVar.b2;
                if (runnable != null) {
                    runnable.run();
                }
                l7aVar.dismiss();
                ep7.f(pdc.t0).k(ep7.U2, new Object[0]);
                gl.e3(new cs8(user, (byte) 1), 250L);
                ce7.s1(l7aVar.T1).Y3.edit().putBoolean("show_gift_for_" + j5, true).putBoolean(Calendar.getInstance().get(1) + "show_gift_for_" + j5, true).apply();
                break;
            case 3:
                caa caaVar = (caa) obj2;
                caaVar.Q = ((Long) obj).longValue();
                ((eaa) obj3).q0(caaVar);
                break;
            case 4:
                ((gea) obj3).f0((TLRPC.TL_attachMenuBot) obj2);
                break;
            case 5:
                ce7 ce7Var = (ce7) obj3;
                bv5 bv5Var = (bv5) obj2;
                e S = LaunchActivity.S();
                if (((Boolean) obj).booleanValue()) {
                    ce7Var.S4(true);
                    if (S != null) {
                        e31.b0(S).P(R.raw.chats_infotip, gl.E2(gl.O2(sc6.M0(2131745294, null), -1, 2, new ju8(S, (byte) 26), null), true)).k(true);
                    }
                    bv5Var.a(Boolean.TRUE);
                    break;
                } else if (S != null) {
                    e31.b0(S).I(R.raw.error, sc6.M0(2131754296, null), sc6.M0(2131754297, null)).j();
                    break;
                }
                break;
            case 6:
                ((sla) obj3).x0((TL_stories.StoryItem) obj2, (m8b) obj);
                break;
            case 7:
                ((kxa) obj3).M1((hd) obj2, (TL_stars.SavedStarGift) obj);
                break;
            case 8:
                kxa kxaVar = (kxa) obj3;
                String str = (String) obj2;
                TL_stars.starGiftUpgradePreview stargiftupgradepreview = (TL_stars.starGiftUpgradePreview) obj;
                gxa gxaVar = kxaVar.a2;
                ac[] acVarArr = kxaVar.o2;
                d51 d51Var = kxaVar.f2;
                if (stargiftupgradepreview != null) {
                    gxaVar.setPreviewingAttributes(stargiftupgradepreview.sample_attributes);
                    kxaVar.A2(1, false, null);
                    gxaVar.i(1, sc6.M0(2131750087, null), sc6.a0(null, null, 2131750088, str), null);
                    acVarArr[0].setText(sc6.M0(2131749804, null));
                    acVarArr[1].setText(sc6.M0(2131749801, null));
                    acVarArr[2].setText(sc6.M0(2131749798, null));
                    kxaVar.q2.setVisibility(8);
                    kxaVar.p2.setVisibility(8);
                    d51Var.setFilled(true);
                    d51Var.i(sc6.M0(2131747550, null), false, true);
                    d51Var.g(null, false);
                    d51Var.setOnClickListener(new tta(kxaVar, (byte) 17));
                    kxaVar.show();
                    break;
                }
                break;
            case 9:
                kxa kxaVar2 = (kxa) obj3;
                yx4[] yx4VarArr = (yx4[]) obj2;
                Long l3 = (Long) obj;
                if (l3.longValue() == -97) {
                    yx4 yx4Var = yx4VarArr[0];
                    TL_stars.TL_starGiftUnique B1 = kxaVar2.B1();
                    if (kxaVar2.F2() != null && B1 != null && !TextUtils.isEmpty(B1.slug)) {
                        long e = pdc.h(kxaVar2.a).e();
                        TextView textView = new TextView(kxaVar2.getContext());
                        textView.setTextSize(1, 13.0f);
                        int i3 = pqb.r5;
                        nrb.X(textView, i3, kxaVar2.J0);
                        textView.setGravity(17);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" ");
                        spannableStringBuilder.setSpan(new cc6(gl.M(160.0f), textView), 0, spannableStringBuilder.length(), 33);
                        textView.setText(spannableStringBuilder);
                        TL_stars.starGiftDepositPayload[] stargiftdepositpayloadArr = new TL_stars.starGiftDepositPayload[1];
                        long[] jArr = new long[1];
                        Runnable[] runnableArr = new Runnable[1];
                        boolean[] zArr = new boolean[1];
                        TL_stars.depositStarGift depositstargift = new TL_stars.depositStarGift();
                        depositstargift.peer = ce7.s1(kxaVar2.a).j1(e);
                        depositstargift.slug = B1.slug;
                        ConnectionsManager.getInstance(kxaVar2.a).sendRequestTyped(depositstargift, new hc(b3), new x45((Object) kxaVar2, (Object) zArr, (Object) textView, (Object) stargiftdepositpayloadArr, (Object) runnableArr, (Object) jArr, (byte) 5));
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, kxaVar2.J0, kxaVar2.getContext());
                        String M0 = sc6.M0(2131750058, null);
                        hd hdVar = alertDialog$Builder.a;
                        hdVar.S = M0;
                        hdVar.U = sc6.M0(2131750056, null);
                        TLRPC.User f2 = pdc.h(kxaVar2.a).f();
                        LinearLayout linearLayout = new LinearLayout(kxaVar2.getContext());
                        linearLayout.setOrientation(1);
                        FrameLayout frameLayout = new FrameLayout(kxaVar2.getContext());
                        int M = gl.M(20.0f);
                        int i4 = pqb.j5;
                        ShapeDrawable b0 = pqb.b0(M, pqb.p1(0.045f, pqb.v0(i4, kxaVar2.J0)));
                        jrb K = nrb.K(0.045f, i4);
                        kqb kqbVar = kxaVar2.J0;
                        frameLayout.setBackground(b0);
                        nrb.j(frameLayout, b0, K, null, kqbVar);
                        de0 de0Var = new de0(kxaVar2.getContext());
                        de0Var.setRoundRadius(gl.M(21.0f));
                        rb0 rb0Var = new rb0((kqb) null);
                        rb0Var.q(f2);
                        de0Var.g(f2, rb0Var);
                        frameLayout.addView(de0Var, que.d(42, 42.0f, 19, 12.0f, 0.0f, 0.0f, 0.0f));
                        TextView textView2 = new TextView(kxaVar2.getContext());
                        ks2.t(textView2, 1, 16.0f);
                        nrb.X(textView2, i4, kxaVar2.J0);
                        textView2.setSingleLine();
                        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                        textView2.setEllipsize(truncateAt);
                        textView2.setText(yv3.m(cec.r(f2), textView2.getPaint().getFontMetricsInt(), false, null, 0));
                        frameLayout.addView(textView2, que.d(-1, -2.0f, 51, 66.0f, 11.0f, 12.0f, 0.0f));
                        TextView textView3 = new TextView(kxaVar2.getContext());
                        textView3.setTextSize(1, 14.0f);
                        nrb.X(textView3, i3, kxaVar2.J0);
                        textView3.setSingleLine();
                        textView3.setEllipsize(truncateAt);
                        if (f2 != null) {
                            if (!TextUtils.isEmpty(f2.phone)) {
                                textView3.setText(d98.f().e("+" + f2.phone));
                            } else if (cec.p(f2) != null) {
                                textView3.setText("@" + cec.p(f2));
                            }
                        }
                        frameLayout.addView(textView3, que.d(-1, -2.0f, 51, 66.0f, 33.0f, 12.0f, 0.0f));
                        linearLayout.addView(frameLayout, que.k(20.0f, 0.0f, 20.0f, 16.0f, -1, 62));
                        TextView textView4 = new TextView(kxaVar2.getContext());
                        textView4.setTextSize(1, 15.0f);
                        nrb.X(textView4, i4, kxaVar2.J0);
                        ck9.q(textView4, 17, null, 2131750059);
                        linearLayout.addView(textView4, que.k(24.0f, 0.0f, 24.0f, 0.0f, -1, -2));
                        LinearLayout linearLayout2 = new LinearLayout(kxaVar2.getContext());
                        linearLayout2.setOrientation(0);
                        linearLayout2.setGravity(16);
                        kxaVar2.c1(linearLayout2, R.drawable.msg_openprofile, 14, i3, sc6.M0(2131748048, null), true);
                        kxaVar2.c1(linearLayout2, R.drawable.menu_gift, 14, i3, sc6.M0(2131746395, null), false);
                        linearLayout.addView(linearLayout2, que.t(-2, -2, 1, 0, 7, 0, 3));
                        linearLayout.addView(textView, que.k(24.0f, 4.0f, 24.0f, 4.0f, -1, -2));
                        alertDialog$Builder.n(linearLayout);
                        hdVar.H = (byte) 20;
                        alertDialog$Builder.j(sc6.M0(2131750060, null), new qo1(kxaVar2, e, stargiftdepositpayloadArr, jArr, yx4Var));
                        alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                        hdVar.setOnDismissListener(new ff(zArr, runnableArr, (byte) 15));
                        hdVar.show();
                        break;
                    }
                } else if (l3.longValue() != -99 && l3.longValue() != -98) {
                    long longValue = l3.longValue();
                    yx4 yx4Var2 = yx4VarArr[0];
                    TL_stars.TL_starGiftUnique B12 = kxaVar2.B1();
                    if (kxaVar2.F2() != null && B12 != null && !TextUtils.isEmpty(B12.slug)) {
                        hd hdVar2 = new hd(3, kxaVar2.J0, kxaVar2.getContext());
                        hdVar2.q(300L);
                        TL_stars.depositStarGift depositstargift2 = new TL_stars.depositStarGift();
                        depositstargift2.peer = ce7.s1(kxaVar2.a).j1(longValue);
                        depositstargift2.slug = B12.slug;
                        ConnectionsManager.getInstance(kxaVar2.a).sendRequestTyped(depositstargift2, new hc((byte) 0), new km3(kxaVar2, hdVar2, yx4Var2, longValue));
                        break;
                    }
                }
                break;
            case 10:
                ((hwa) obj2).a((TL_stars.StarGift) obj, true);
                ((jwa) obj3).d(true);
                break;
            case 11:
                pwa pwaVar = (pwa) obj3;
                oj ojVar = (oj) obj2;
                TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift = (TLRPC.TL_payments_paymentFormStarGift) obj;
                m01 m01Var = pwaVar.o;
                if (m01Var != null && ojVar == pwaVar.t) {
                    m01Var.c(false);
                }
                pwaVar.s.remove(ojVar);
                if (tL_payments_paymentFormStarGift != null) {
                    pwaVar.r.put(ojVar, new nwa(ojVar, tL_payments_paymentFormStarGift));
                    pwaVar.a(true);
                    break;
                }
                break;
            case 12:
                ((zec) obj3).a((nj) obj, new epa(obj2, (byte) 13));
                break;
            case 13:
                jcb jcbVar = (jcb) obj3;
                ((gv5) obj2).v();
                jcbVar.h(true);
                ocb ocbVar = jcbVar.a0;
                vcb vcbVar = ocbVar.R1;
                if (vcbVar != null) {
                    vcbVar.a(new HashSet(ocbVar.u1));
                    break;
                }
                break;
            case 14:
                jcb jcbVar2 = (jcb) obj3;
                jcbVar2.a0.A1 = true;
                ((h23[]) obj2)[0].dismiss();
                jcbVar2.h(true);
                break;
            case 15:
                jdb jdbVar = (jdb) obj3;
                gfc gfcVar = (gfc) obj2;
                Integer num = (Integer) obj;
                jeb jebVar = jdbVar.a;
                boolean q0 = jebVar.q0();
                int i5 = jebVar.c;
                if (q0) {
                    try {
                        jebVar.n.performHapticFeedback(3, 1);
                    } catch (Exception unused) {
                    }
                }
                jebVar.Q1 = false;
                v09 v09Var = jebVar.D0;
                if (v09Var != null) {
                    v09Var.f(false);
                }
                if (jebVar.H1 != null) {
                    try {
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inJustDecodeBounds = true;
                        BitmapFactory.decodeFile(jebVar.H1.getAbsolutePath(), options);
                        i = options.outWidth;
                        try {
                            i2 = options.outHeight;
                        } catch (Exception unused2) {
                            i2 = -1;
                            if (num.intValue() != -1) {
                            }
                            if (num.intValue() != -1) {
                            }
                            rab m = rab.m(jebVar.H1, r8);
                            m.J0 = jebVar.w0;
                            m.K0 = jebVar.x0;
                            if (jebVar.B0.i()) {
                            }
                        }
                    } catch (Exception unused3) {
                        i = -1;
                    }
                    int i6 = num.intValue() != -1 ? 0 : 90;
                    if (num.intValue() != -1) {
                        if (i > i2) {
                            i6 = ep7.s4;
                        }
                    } else if (i2 > i && i6 != 0) {
                        i6 = 0;
                    }
                    rab m2 = rab.m(jebVar.H1, i6);
                    m2.J0 = jebVar.w0;
                    m2.K0 = jebVar.x0;
                    if (jebVar.B0.i()) {
                        jebVar.L1 = m2;
                        qcb.a(i5, m2);
                        jebVar.M1 = false;
                        if (gfcVar != null) {
                            gfcVar.a(new hdb(jdbVar, b2));
                            break;
                        } else {
                            jebVar.J(1, true);
                            break;
                        }
                    } else {
                        jebVar.H1 = null;
                        if (jebVar.B0.l(m2)) {
                            rab a = rab.a(jebVar.B0.getLayout(), jebVar.B0.getContent());
                            jebVar.L1 = a;
                            qcb.a(i5, a);
                            jebVar.M1 = false;
                            if (gfcVar != null) {
                                gfcVar.a(null);
                            }
                        } else if (gfcVar != null) {
                            gfcVar.a(null);
                        }
                        jebVar.m0(true);
                        break;
                    }
                }
                break;
            case 16:
                ThemeActivity themeActivity = (ThemeActivity) obj3;
                AtomicReference atomicReference = (AtomicReference) obj2;
                themeActivity.getClass();
                if (!((Boolean) obj).booleanValue()) {
                    kha.r0 = false;
                    kha.x();
                    themeActivity.P0 = true;
                    ((Dialog) atomicReference.get()).dismiss();
                    l99 l99Var = themeActivity.b;
                    if (l99Var != null && l99Var.H && (L = l99Var.L(themeActivity.N)) != null) {
                        themeActivity.a.t(L, themeActivity.N);
                        break;
                    }
                }
                break;
            case 17:
                ThemeActivity themeActivity2 = (ThemeActivity) obj3;
                pbb pbbVar = (pbb) obj2;
                themeActivity2.getClass();
                if (((Boolean) obj).booleanValue()) {
                    pbbVar.run();
                    break;
                } else {
                    e31.b0(themeActivity2).I(R.raw.error, sc6.M0(2131754296, null), sc6.M0(2131754297, null)).j();
                    break;
                }
            case 18:
                avb avbVar = (avb) obj3;
                vub vubVar = (vub) obj2;
                Float f3 = (Float) obj;
                avbVar.getClass();
                vubVar.i = f3.floatValue();
                uub uubVar = avbVar.a;
                if (uubVar != null) {
                    uubVar.B0(f3.floatValue(), vubVar.a);
                    break;
                }
                break;
            case 19:
                ((VoIPDebugToSend) obj3).lambda$done$0((TL_phone.saveCallDebug) obj2, (TLRPC.InputFile) obj);
                break;
            case 20:
                otc otcVar = (otc) obj3;
                c cVar = (c) obj2;
                String str2 = (String) obj;
                otcVar.F0.setLoading(false);
                if ("NO_LOCAL_BACKUP".equalsIgnoreCase(str2)) {
                    wvc wvcVar = new wvc();
                    wvcVar.s = cVar.D();
                    otcVar.presentFragment(wvcVar);
                    break;
                } else if (str2 != null) {
                    e31.b0(otcVar).f0(str2, false);
                    break;
                } else {
                    otcVar.presentFragment(new hxc());
                    break;
                }
            case 21:
                wvc wvcVar2 = (wvc) obj3;
                c cVar2 = (c) obj2;
                String str3 = (String) obj;
                wvcVar2.d.setLoading(false);
                if (str3 != null) {
                    e31.b0(wvcVar2).f0(str3, false);
                    break;
                } else {
                    wvcVar2.finishFragment();
                    cVar2.T();
                    break;
                }
            case 22:
                cwc cwcVar = (cwc) obj3;
                e eVar = (e) obj2;
                String str4 = (String) obj;
                if (str4 != null) {
                    e31.b0(cwcVar).f0(str4, false);
                    break;
                } else {
                    cwcVar.finishFragment();
                    if (eVar instanceof otc) {
                        gl.e3(new ju8(eVar, (byte) 29), 300L);
                        break;
                    }
                }
                break;
            case 23:
                hxc hxcVar = (hxc) obj3;
                String str5 = (String) obj;
                hxcVar.getClass();
                ((gfc) obj2).a(str5);
                if (str5 == null && !hxcVar.r) {
                    if (hxcVar.getParentLayout() != null) {
                        for (e eVar2 : hxcVar.getParentLayout().getFragmentStack()) {
                            if (eVar2 instanceof otc) {
                                ((otc) eVar2).R0();
                            }
                        }
                    }
                    hxcVar.finishFragment();
                    break;
                }
                break;
            case 24:
                ((rxc) obj3).b0((TL_wallet.tonConnectSession) obj2, (gfc) obj);
                break;
            case 25:
                f0d f0dVar = (f0d) obj3;
                o01 o01Var = (o01) obj;
                ((mh5[]) obj2)[0].finishFragment();
                us usVar = f0dVar.f;
                if (usVar != null) {
                    f0dVar.finishFragment();
                    usVar.a(o01Var);
                    break;
                } else {
                    n01.u(f0dVar.getParentActivity(), o01Var.c);
                    break;
                }
            default:
                o0d o0dVar = (o0d) obj3;
                o0dVar.getClass();
                gl.d3(new avc(o0dVar, (n0d) obj2, (Bitmap) obj, (byte) 7));
                break;
        }
    }

    public /* synthetic */ tw9(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
