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
import android.graphics.SurfaceTexture;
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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pw9 implements qic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ pw9(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01ea  */
    @Override // qic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        int i;
        int i2;
        pd9 L;
        byte b = this.a;
        byte b2 = 16;
        byte b3 = 2;
        byte b4 = 0;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                tw9 tw9Var = (tw9) obj3;
                pj8 pj8Var = (pj8) obj2;
                SurfaceTexture surfaceTexture = (SurfaceTexture) obj;
                if (pj8Var != null) {
                    pj8Var.a();
                }
                if (surfaceTexture != null) {
                    surfaceTexture.release();
                }
                tw9Var.a();
                break;
            case 1:
                View view = (View) obj3;
                zw4 zw4Var = (zw4) obj2;
                Bitmap bitmap = (Bitmap) obj;
                if (view.getWidth() > 0 && view.getHeight() > 0) {
                    int[] iArr = new int[2];
                    view.getLocationOnScreen(iArr);
                    float f = iArr[0];
                    Point point = ol.q;
                    int j = Utilities.j((int) ((f / point.x) * bitmap.getWidth()), bitmap.getWidth(), 0);
                    int j2 = Utilities.j((int) ((iArr[1] / ((point.y + ol.m) + ol.n)) * bitmap.getHeight()), bitmap.getHeight(), 0);
                    int j3 = Utilities.j((int) ((view.getWidth() / point.x) * bitmap.getWidth()), bitmap.getWidth() - j, 0);
                    int j4 = Utilities.j((int) ((view.getHeight() / ((point.y + ol.m) + ol.n)) * bitmap.getHeight()), bitmap.getHeight() - j2, 0);
                    if ((j != 0 || j2 != 0 || j3 != bitmap.getWidth() || j4 != bitmap.getHeight()) && j3 > 0 && j4 > 0) {
                        bitmap = Bitmap.createBitmap(bitmap, j, j2, j3, j4);
                    }
                }
                ColorMatrix colorMatrix = new ColorMatrix();
                ol.i(colorMatrix, xtb.I.o() ? 0.04f : 0.25f);
                ol.h(colorMatrix, xtb.I.o() ? -0.04f : -0.07f);
                Bitmap l = ol.l(bitmap, colorMatrix);
                l.setHasAlpha(false);
                ColorMatrix colorMatrix2 = new ColorMatrix();
                colorMatrix2.setSaturation(xtb.I.o() ? 2.0f : 3.0f);
                ol.h(colorMatrix2, xtb.I.o() ? -0.2f : -0.07f);
                Bitmap l2 = ol.l(bitmap, colorMatrix2);
                l2.setHasAlpha(false);
                bitmap.recycle();
                zw4Var.a(l, l2);
                break;
            case 2:
                v3a v3aVar = (v3a) obj3;
                View view2 = (View) obj2;
                Bitmap bitmap2 = (Bitmap) obj;
                if (view2 != null) {
                    view2.setVisibility(0);
                }
                v3aVar.f = bitmap2;
                Paint paint = new Paint(1);
                v3aVar.n = paint;
                Bitmap bitmap3 = v3aVar.f;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap3, tileMode, tileMode);
                v3aVar.h = bitmapShader;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix3 = new ColorMatrix();
                ol.i(colorMatrix3, xtb.I.o() ? 0.05f : 0.25f);
                ol.h(colorMatrix3, xtb.I.o() ? -0.02f : -0.04f);
                v3aVar.n.setColorFilter(new ColorMatrixColorFilter(colorMatrix3));
                v3aVar.r = new Matrix();
                break;
            case 3:
                laa laaVar = (laa) obj3;
                TLRPC.User user = (TLRPC.User) obj2;
                long j5 = laaVar.Q1;
                Runnable runnable = laaVar.X1;
                if (runnable != null) {
                    runnable.run();
                }
                laaVar.dismiss();
                es7.f(ygc.t0).k(es7.T2, new Object[0]);
                ol.e3(new gv8(user, (byte) 1), 250L);
                zg7.s1(laaVar.P1).Y3.edit().putBoolean("show_gift_for_" + j5, true).putBoolean(Calendar.getInstance().get(1) + "show_gift_for_" + j5, true).apply();
                break;
            case 4:
                bda bdaVar = (bda) obj2;
                bdaVar.Q = ((Long) obj).longValue();
                ((dda) obj3).q0(bdaVar);
                break;
            case 5:
                ((gha) obj3).h0((TLRPC.TL_attachMenuBot) obj2);
                break;
            case 6:
                zg7 zg7Var = (zg7) obj3;
                xx5 xx5Var = (xx5) obj2;
                e S = LaunchActivity.S();
                if (((Boolean) obj).booleanValue()) {
                    zg7Var.R4(true);
                    if (S != null) {
                        b41.b0(S).P(R.raw.chats_infotip, ol.E2(ol.O2(pf6.M0(2131745289, null), -1, 2, new nx8(S, (byte) 26), null), true)).k(true);
                    }
                    xx5Var.a(Boolean.TRUE);
                    break;
                } else if (S != null) {
                    b41.b0(S).I(R.raw.error, pf6.M0(2131754296, null), pf6.M0(2131754297, null)).j();
                    break;
                }
                break;
            case 7:
                ((uoa) obj3).x0((TL_stories.StoryItem) obj2, (rbb) obj);
                break;
            case 8:
                ((q0b) obj3).G1((pd) obj2, (TL_stars.SavedStarGift) obj);
                break;
            case 9:
                q0b q0bVar = (q0b) obj3;
                String str = (String) obj2;
                TL_stars.starGiftUpgradePreview stargiftupgradepreview = (TL_stars.starGiftUpgradePreview) obj;
                m0b m0bVar = q0bVar.W1;
                bc[] bcVarArr = q0bVar.k2;
                a61 a61Var = q0bVar.b2;
                if (stargiftupgradepreview != null) {
                    m0bVar.setPreviewingAttributes(stargiftupgradepreview.sample_attributes);
                    q0bVar.u2(1, false, null);
                    m0bVar.i(1, pf6.M0(2131750087, null), pf6.a0(null, null, 2131750088, str), null);
                    bcVarArr[0].setText(pf6.M0(2131749804, null));
                    bcVarArr[1].setText(pf6.M0(2131749801, null));
                    bcVarArr[2].setText(pf6.M0(2131749798, null));
                    q0bVar.m2.setVisibility(8);
                    q0bVar.l2.setVisibility(8);
                    a61Var.setFilled(true);
                    a61Var.i(pf6.M0(2131747545, null), false, true);
                    a61Var.g(null, false);
                    a61Var.setOnClickListener(new zwa(q0bVar, (byte) 17));
                    q0bVar.show();
                    break;
                }
                break;
            case 10:
                q0b q0bVar2 = (q0b) obj3;
                k05[] k05VarArr = (k05[]) obj2;
                Long l3 = (Long) obj;
                if (l3.longValue() == -97) {
                    k05 k05Var = k05VarArr[0];
                    TL_stars.TL_starGiftUnique v1 = q0bVar2.v1();
                    if (q0bVar2.z2() != null && v1 != null && !TextUtils.isEmpty(v1.slug)) {
                        long e = ygc.h(q0bVar2.a).e();
                        TextView textView = new TextView(q0bVar2.getContext());
                        textView.setTextSize(1, 13.0f);
                        int i3 = xtb.r5;
                        vub.X(textView, i3, q0bVar2.H0);
                        textView.setGravity(17);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" ");
                        spannableStringBuilder.setSpan(new ye6(ol.M(160.0f), textView), 0, spannableStringBuilder.length(), 33);
                        textView.setText(spannableStringBuilder);
                        TL_stars.starGiftDepositPayload[] stargiftdepositpayloadArr = new TL_stars.starGiftDepositPayload[1];
                        long[] jArr = new long[1];
                        Runnable[] runnableArr = new Runnable[1];
                        boolean[] zArr = new boolean[1];
                        TL_stars.depositStarGift depositstargift = new TL_stars.depositStarGift();
                        depositstargift.peer = zg7.s1(q0bVar2.a).j1(e);
                        depositstargift.slug = v1.slug;
                        ConnectionsManager.getInstance(q0bVar2.a).sendRequestTyped(depositstargift, new pc(b4), new s75((Object) q0bVar2, (Object) zArr, (Object) textView, (Object) stargiftdepositpayloadArr, (Object) runnableArr, (Object) jArr, (byte) 5));
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, q0bVar2.H0, q0bVar2.getContext());
                        String M0 = pf6.M0(2131750058, null);
                        pd pdVar = alertDialog$Builder.a;
                        pdVar.S = M0;
                        pdVar.U = pf6.M0(2131750056, null);
                        TLRPC.User f2 = ygc.h(q0bVar2.a).f();
                        LinearLayout linearLayout = new LinearLayout(q0bVar2.getContext());
                        linearLayout.setOrientation(1);
                        FrameLayout frameLayout = new FrameLayout(q0bVar2.getContext());
                        int M = ol.M(20.0f);
                        int i4 = xtb.j5;
                        ShapeDrawable b0 = xtb.b0(M, xtb.p1(0.045f, xtb.v0(i4, q0bVar2.H0)));
                        rub K = vub.K(0.045f, i4);
                        stb stbVar = q0bVar2.H0;
                        frameLayout.setBackground(b0);
                        vub.j(frameLayout, b0, K, null, stbVar);
                        af0 af0Var = new af0(q0bVar2.getContext());
                        af0Var.setRoundRadius(ol.M(21.0f));
                        oc0 oc0Var = new oc0((stb) null);
                        oc0Var.q(f2);
                        af0Var.g(f2, oc0Var);
                        frameLayout.addView(af0Var, tye.d(42, 42.0f, 19, 12.0f, 0.0f, 0.0f, 0.0f));
                        TextView textView2 = new TextView(q0bVar2.getContext());
                        wt2.t(textView2, 1, 16.0f);
                        vub.X(textView2, i4, q0bVar2.H0);
                        textView2.setSingleLine();
                        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                        textView2.setEllipsize(truncateAt);
                        textView2.setText(sx3.m(mhc.r(f2), textView2.getPaint().getFontMetricsInt(), false, null, 0));
                        frameLayout.addView(textView2, tye.d(-1, -2.0f, 51, 66.0f, 11.0f, 12.0f, 0.0f));
                        TextView textView3 = new TextView(q0bVar2.getContext());
                        textView3.setTextSize(1, 14.0f);
                        vub.X(textView3, i3, q0bVar2.H0);
                        textView3.setSingleLine();
                        textView3.setEllipsize(truncateAt);
                        if (f2 != null) {
                            if (!TextUtils.isEmpty(f2.phone)) {
                                textView3.setText(fc8.f().e("+" + f2.phone));
                            } else if (mhc.p(f2) != null) {
                                textView3.setText("@" + mhc.p(f2));
                            }
                        }
                        frameLayout.addView(textView3, tye.d(-1, -2.0f, 51, 66.0f, 33.0f, 12.0f, 0.0f));
                        linearLayout.addView(frameLayout, tye.k(20.0f, 0.0f, 20.0f, 16.0f, -1, 62));
                        TextView textView4 = new TextView(q0bVar2.getContext());
                        textView4.setTextSize(1, 15.0f);
                        vub.X(textView4, i4, q0bVar2.H0);
                        dn9.q(textView4, 17, null, 2131750059);
                        linearLayout.addView(textView4, tye.k(24.0f, 0.0f, 24.0f, 0.0f, -1, -2));
                        LinearLayout linearLayout2 = new LinearLayout(q0bVar2.getContext());
                        linearLayout2.setOrientation(0);
                        linearLayout2.setGravity(16);
                        q0bVar2.W0(linearLayout2, R.drawable.msg_openprofile, 14, i3, pf6.M0(2131748045, null), true);
                        q0bVar2.W0(linearLayout2, R.drawable.menu_gift, 14, i3, pf6.M0(2131746390, null), false);
                        linearLayout.addView(linearLayout2, tye.t(-2, -2, 1, 0, 7, 0, 3));
                        linearLayout.addView(textView, tye.k(24.0f, 4.0f, 24.0f, 4.0f, -1, -2));
                        alertDialog$Builder.n(linearLayout);
                        pdVar.H = (byte) 20;
                        alertDialog$Builder.j(pf6.M0(2131750060, null), new pp1(q0bVar2, e, stargiftdepositpayloadArr, jArr, k05Var));
                        alertDialog$Builder.g(pf6.M0(2131752562, null), null);
                        pdVar.setOnDismissListener(new of(zArr, runnableArr, (byte) 15));
                        pdVar.show();
                        break;
                    }
                } else if (l3.longValue() != -99 && l3.longValue() != -98) {
                    long longValue = l3.longValue();
                    k05 k05Var2 = k05VarArr[0];
                    TL_stars.TL_starGiftUnique v12 = q0bVar2.v1();
                    if (q0bVar2.z2() != null && v12 != null && !TextUtils.isEmpty(v12.slug)) {
                        pd pdVar2 = new pd(3, q0bVar2.H0, q0bVar2.getContext());
                        pdVar2.q(300L);
                        TL_stars.depositStarGift depositstargift2 = new TL_stars.depositStarGift();
                        depositstargift2.peer = zg7.s1(q0bVar2.a).j1(longValue);
                        depositstargift2.slug = v12.slug;
                        ConnectionsManager.getInstance(q0bVar2.a).sendRequestTyped(depositstargift2, new pc((byte) 0), new xn3(q0bVar2, pdVar2, k05Var2, longValue));
                        break;
                    }
                }
                break;
            case 11:
                ((nza) obj2).a((TL_stars.StarGift) obj, true);
                ((pza) obj3).d(true);
                break;
            case 12:
                vza vzaVar = (vza) obj3;
                wj wjVar = (wj) obj2;
                TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift = (TLRPC.TL_payments_paymentFormStarGift) obj;
                j11 j11Var = vzaVar.o;
                if (j11Var != null && wjVar == vzaVar.t) {
                    j11Var.c(false);
                }
                vzaVar.s.remove(wjVar);
                if (tL_payments_paymentFormStarGift != null) {
                    vzaVar.r.put(wjVar, new tza(wjVar, tL_payments_paymentFormStarGift));
                    vzaVar.a(true);
                    break;
                }
                break;
            case 13:
                ((jic) obj3).a((vj) obj, new foa((s9a[]) obj2, b2));
                break;
            case 14:
                nfb nfbVar = (nfb) obj3;
                ((cy5) obj2).v();
                nfbVar.h(true);
                sfb sfbVar = nfbVar.a0;
                zfb zfbVar = sfbVar.N1;
                if (zfbVar != null) {
                    zfbVar.a(new HashSet(sfbVar.q1));
                    break;
                }
                break;
            case 15:
                nfb nfbVar2 = (nfb) obj3;
                nfbVar2.a0.w1 = true;
                ((v33[]) obj2)[0].dismiss();
                nfbVar2.h(true);
                break;
            case 16:
                ogb ogbVar = (ogb) obj3;
                qic qicVar = (qic) obj2;
                Integer num = (Integer) obj;
                ohb ohbVar = ogbVar.a;
                boolean q0 = ohbVar.q0();
                int i5 = ohbVar.c;
                if (q0) {
                    try {
                        ohbVar.n.performHapticFeedback(3, 1);
                    } catch (Exception unused) {
                    }
                }
                ohbVar.Q1 = false;
                gd1 gd1Var = ohbVar.D0;
                if (gd1Var != null) {
                    gd1Var.g(false);
                }
                if (ohbVar.H1 != null) {
                    try {
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inJustDecodeBounds = true;
                        BitmapFactory.decodeFile(ohbVar.H1.getAbsolutePath(), options);
                        i = options.outWidth;
                        try {
                            i2 = options.outHeight;
                        } catch (Exception unused2) {
                            i2 = -1;
                            if (num.intValue() != -1) {
                            }
                            if (num.intValue() != -1) {
                            }
                            wdb m = wdb.m(ohbVar.H1, r9);
                            m.J0 = ohbVar.w0;
                            m.K0 = ohbVar.x0;
                            if (ohbVar.B0.i()) {
                            }
                        }
                    } catch (Exception unused3) {
                        i = -1;
                    }
                    int i6 = num.intValue() != -1 ? 0 : 90;
                    if (num.intValue() != -1) {
                        if (i > i2) {
                            i6 = es7.s4;
                        }
                    } else if (i2 > i && i6 != 0) {
                        i6 = 0;
                    }
                    wdb m2 = wdb.m(ohbVar.H1, i6);
                    m2.J0 = ohbVar.w0;
                    m2.K0 = ohbVar.x0;
                    if (ohbVar.B0.i()) {
                        ohbVar.L1 = m2;
                        ufb.a(i5, m2);
                        ohbVar.M1 = false;
                        if (qicVar != null) {
                            qicVar.a(new mgb(ogbVar, b3));
                            break;
                        } else {
                            ohbVar.J(1, true);
                            break;
                        }
                    } else {
                        ohbVar.H1 = null;
                        if (ohbVar.B0.l(m2)) {
                            wdb a = wdb.a(ohbVar.B0.getLayout(), ohbVar.B0.getContent());
                            ohbVar.L1 = a;
                            ufb.a(i5, a);
                            ohbVar.M1 = false;
                            if (qicVar != null) {
                                qicVar.a(null);
                            }
                        } else if (qicVar != null) {
                            qicVar.a(null);
                        }
                        ohbVar.m0(true);
                        break;
                    }
                }
                break;
            case 17:
                ThemeActivity themeActivity = (ThemeActivity) obj3;
                AtomicReference atomicReference = (AtomicReference) obj2;
                themeActivity.getClass();
                if (!((Boolean) obj).booleanValue()) {
                    mka.q0 = false;
                    mka.x();
                    themeActivity.P0 = true;
                    ((Dialog) atomicReference.get()).dismiss();
                    mc9 mc9Var = themeActivity.b;
                    if (mc9Var != null && mc9Var.H && (L = mc9Var.L(themeActivity.N)) != null) {
                        themeActivity.a.t(L, themeActivity.N);
                        break;
                    }
                }
                break;
            case 18:
                ThemeActivity themeActivity2 = (ThemeActivity) obj3;
                ieb iebVar = (ieb) obj2;
                themeActivity2.getClass();
                if (((Boolean) obj).booleanValue()) {
                    iebVar.run();
                    break;
                } else {
                    b41.b0(themeActivity2).I(R.raw.error, pf6.M0(2131754296, null), pf6.M0(2131754297, null)).j();
                    break;
                }
            case 19:
                iyb iybVar = (iyb) obj3;
                cyb cybVar = (cyb) obj2;
                Float f3 = (Float) obj;
                iybVar.getClass();
                cybVar.i = f3.floatValue();
                byb bybVar = iybVar.a;
                if (bybVar != null) {
                    bybVar.B0(f3.floatValue(), cybVar.a);
                    break;
                }
                break;
            case 20:
                ((VoIPDebugToSend) obj3).lambda$done$0((TL_phone.saveCallDebug) obj2, (TLRPC.InputFile) obj);
                break;
            case 21:
                ywc ywcVar = (ywc) obj3;
                c cVar = (c) obj2;
                String str2 = (String) obj;
                ywcVar.K0.setLoading(false);
                if ("NO_LOCAL_BACKUP".equalsIgnoreCase(str2)) {
                    hzc hzcVar = new hzc();
                    hzcVar.s = cVar.E();
                    ywcVar.presentFragment(hzcVar);
                    break;
                } else if (str2 != null) {
                    b41.b0(ywcVar).f0(str2, false);
                    break;
                } else {
                    ywcVar.presentFragment(new s0d());
                    break;
                }
            case 22:
                hzc hzcVar2 = (hzc) obj3;
                c cVar2 = (c) obj2;
                String str3 = (String) obj;
                hzcVar2.d.setLoading(false);
                if (str3 != null) {
                    b41.b0(hzcVar2).f0(str3, false);
                    break;
                } else {
                    hzcVar2.finishFragment();
                    cVar2.W();
                    break;
                }
            case 23:
                nzc nzcVar = (nzc) obj3;
                e eVar = (e) obj2;
                String str4 = (String) obj;
                if (str4 != null) {
                    b41.b0(nzcVar).f0(str4, false);
                    break;
                } else {
                    nzcVar.finishFragment();
                    if (eVar instanceof ywc) {
                        ol.e3(new nx8(eVar, (byte) 29), 300L);
                        break;
                    }
                }
                break;
            case 24:
                s0d s0dVar = (s0d) obj3;
                String str5 = (String) obj;
                s0dVar.getClass();
                ((qic) obj2).a(str5);
                if (str5 == null && !s0dVar.r) {
                    if (s0dVar.getParentLayout() != null) {
                        for (e eVar2 : s0dVar.getParentLayout().getFragmentStack()) {
                            if (eVar2 instanceof ywc) {
                                ((ywc) eVar2).W0();
                            }
                        }
                    }
                    s0dVar.finishFragment();
                    break;
                }
                break;
            case 25:
                ((i1d) obj3).d0((TL_wallet.tonConnectSession) obj2, (qic) obj);
                break;
            case 26:
                a4d a4dVar = (a4d) obj3;
                l11 l11Var = (l11) obj;
                ((ik5[]) obj2)[0].finishFragment();
                gt gtVar = a4dVar.f;
                if (gtVar != null) {
                    a4dVar.finishFragment();
                    gtVar.a(l11Var);
                    break;
                } else {
                    k11.u(a4dVar.getParentActivity(), l11Var.c);
                    break;
                }
            default:
                j4d j4dVar = (j4d) obj3;
                j4dVar.getClass();
                ol.d3(new lyc(j4dVar, (i4d) obj2, (Bitmap) obj, (byte) 7));
                break;
        }
    }
}
