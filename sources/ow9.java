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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ow9 implements pic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ow9(Object obj, Object obj2, byte b) {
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
    @Override // pic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        int i;
        int i2;
        od9 L;
        byte b = this.a;
        byte b2 = 16;
        byte b3 = 2;
        byte b4 = 0;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                sw9 sw9Var = (sw9) obj3;
                oj8 oj8Var = (oj8) obj2;
                SurfaceTexture surfaceTexture = (SurfaceTexture) obj;
                if (oj8Var != null) {
                    oj8Var.a();
                }
                if (surfaceTexture != null) {
                    surfaceTexture.release();
                }
                sw9Var.a();
                break;
            case 1:
                View view = (View) obj3;
                yw4 yw4Var = (yw4) obj2;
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
                ol.i(colorMatrix, wtb.I.o() ? 0.04f : 0.25f);
                ol.h(colorMatrix, wtb.I.o() ? -0.04f : -0.07f);
                Bitmap l = ol.l(bitmap, colorMatrix);
                l.setHasAlpha(false);
                ColorMatrix colorMatrix2 = new ColorMatrix();
                colorMatrix2.setSaturation(wtb.I.o() ? 2.0f : 3.0f);
                ol.h(colorMatrix2, wtb.I.o() ? -0.2f : -0.07f);
                Bitmap l2 = ol.l(bitmap, colorMatrix2);
                l2.setHasAlpha(false);
                bitmap.recycle();
                yw4Var.a(l, l2);
                break;
            case 2:
                u3a u3aVar = (u3a) obj3;
                View view2 = (View) obj2;
                Bitmap bitmap2 = (Bitmap) obj;
                if (view2 != null) {
                    view2.setVisibility(0);
                }
                u3aVar.f = bitmap2;
                Paint paint = new Paint(1);
                u3aVar.n = paint;
                Bitmap bitmap3 = u3aVar.f;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap3, tileMode, tileMode);
                u3aVar.h = bitmapShader;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix3 = new ColorMatrix();
                ol.i(colorMatrix3, wtb.I.o() ? 0.05f : 0.25f);
                ol.h(colorMatrix3, wtb.I.o() ? -0.02f : -0.04f);
                u3aVar.n.setColorFilter(new ColorMatrixColorFilter(colorMatrix3));
                u3aVar.r = new Matrix();
                break;
            case 3:
                kaa kaaVar = (kaa) obj3;
                TLRPC.User user = (TLRPC.User) obj2;
                long j5 = kaaVar.Q1;
                Runnable runnable = kaaVar.X1;
                if (runnable != null) {
                    runnable.run();
                }
                kaaVar.dismiss();
                ds7.f(xgc.t0).k(ds7.T2, new Object[0]);
                ol.e3(new fv8(user, (byte) 1), 250L);
                yg7.s1(kaaVar.P1).Y3.edit().putBoolean("show_gift_for_" + j5, true).putBoolean(Calendar.getInstance().get(1) + "show_gift_for_" + j5, true).apply();
                break;
            case 4:
                ada adaVar = (ada) obj2;
                adaVar.Q = ((Long) obj).longValue();
                ((cda) obj3).q0(adaVar);
                break;
            case 5:
                ((fha) obj3).h0((TLRPC.TL_attachMenuBot) obj2);
                break;
            case 6:
                yg7 yg7Var = (yg7) obj3;
                wx5 wx5Var = (wx5) obj2;
                e S = LaunchActivity.S();
                if (((Boolean) obj).booleanValue()) {
                    yg7Var.R4(true);
                    if (S != null) {
                        b41.b0(S).P(R.raw.chats_infotip, ol.E2(ol.O2(of6.M0(2131745289, null), -1, 2, new mx8(S, (byte) 26), null), true)).k(true);
                    }
                    wx5Var.a(Boolean.TRUE);
                    break;
                } else if (S != null) {
                    b41.b0(S).I(R.raw.error, of6.M0(2131754296, null), of6.M0(2131754297, null)).j();
                    break;
                }
                break;
            case 7:
                ((toa) obj3).x0((TL_stories.StoryItem) obj2, (qbb) obj);
                break;
            case 8:
                ((p0b) obj3).G1((pd) obj2, (TL_stars.SavedStarGift) obj);
                break;
            case 9:
                p0b p0bVar = (p0b) obj3;
                String str = (String) obj2;
                TL_stars.starGiftUpgradePreview stargiftupgradepreview = (TL_stars.starGiftUpgradePreview) obj;
                l0b l0bVar = p0bVar.W1;
                bc[] bcVarArr = p0bVar.k2;
                a61 a61Var = p0bVar.b2;
                if (stargiftupgradepreview != null) {
                    l0bVar.setPreviewingAttributes(stargiftupgradepreview.sample_attributes);
                    p0bVar.u2(1, false, null);
                    l0bVar.i(1, of6.M0(2131750087, null), of6.a0(null, null, 2131750088, str), null);
                    bcVarArr[0].setText(of6.M0(2131749804, null));
                    bcVarArr[1].setText(of6.M0(2131749801, null));
                    bcVarArr[2].setText(of6.M0(2131749798, null));
                    p0bVar.m2.setVisibility(8);
                    p0bVar.l2.setVisibility(8);
                    a61Var.setFilled(true);
                    a61Var.i(of6.M0(2131747545, null), false, true);
                    a61Var.g(null, false);
                    a61Var.setOnClickListener(new ywa(p0bVar, (byte) 17));
                    p0bVar.show();
                    break;
                }
                break;
            case 10:
                p0b p0bVar2 = (p0b) obj3;
                j05[] j05VarArr = (j05[]) obj2;
                Long l3 = (Long) obj;
                if (l3.longValue() == -97) {
                    j05 j05Var = j05VarArr[0];
                    TL_stars.TL_starGiftUnique v1 = p0bVar2.v1();
                    if (p0bVar2.z2() != null && v1 != null && !TextUtils.isEmpty(v1.slug)) {
                        long e = xgc.h(p0bVar2.a).e();
                        TextView textView = new TextView(p0bVar2.getContext());
                        textView.setTextSize(1, 13.0f);
                        int i3 = wtb.r5;
                        uub.X(textView, i3, p0bVar2.H0);
                        textView.setGravity(17);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" ");
                        spannableStringBuilder.setSpan(new xe6(ol.M(160.0f), textView), 0, spannableStringBuilder.length(), 33);
                        textView.setText(spannableStringBuilder);
                        TL_stars.starGiftDepositPayload[] stargiftdepositpayloadArr = new TL_stars.starGiftDepositPayload[1];
                        long[] jArr = new long[1];
                        Runnable[] runnableArr = new Runnable[1];
                        boolean[] zArr = new boolean[1];
                        TL_stars.depositStarGift depositstargift = new TL_stars.depositStarGift();
                        depositstargift.peer = yg7.s1(p0bVar2.a).j1(e);
                        depositstargift.slug = v1.slug;
                        ConnectionsManager.getInstance(p0bVar2.a).sendRequestTyped(depositstargift, new pc(b4), new r75((Object) p0bVar2, (Object) zArr, (Object) textView, (Object) stargiftdepositpayloadArr, (Object) runnableArr, (Object) jArr, (byte) 5));
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, p0bVar2.H0, p0bVar2.getContext());
                        String M0 = of6.M0(2131750058, null);
                        pd pdVar = alertDialog$Builder.a;
                        pdVar.S = M0;
                        pdVar.U = of6.M0(2131750056, null);
                        TLRPC.User f2 = xgc.h(p0bVar2.a).f();
                        LinearLayout linearLayout = new LinearLayout(p0bVar2.getContext());
                        linearLayout.setOrientation(1);
                        FrameLayout frameLayout = new FrameLayout(p0bVar2.getContext());
                        int M = ol.M(20.0f);
                        int i4 = wtb.j5;
                        ShapeDrawable b0 = wtb.b0(M, wtb.p1(0.045f, wtb.v0(i4, p0bVar2.H0)));
                        qub K = uub.K(0.045f, i4);
                        rtb rtbVar = p0bVar2.H0;
                        frameLayout.setBackground(b0);
                        uub.j(frameLayout, b0, K, null, rtbVar);
                        af0 af0Var = new af0(p0bVar2.getContext());
                        af0Var.setRoundRadius(ol.M(21.0f));
                        oc0 oc0Var = new oc0((rtb) null);
                        oc0Var.q(f2);
                        af0Var.g(f2, oc0Var);
                        frameLayout.addView(af0Var, sye.d(42, 42.0f, 19, 12.0f, 0.0f, 0.0f, 0.0f));
                        TextView textView2 = new TextView(p0bVar2.getContext());
                        wt2.t(textView2, 1, 16.0f);
                        uub.X(textView2, i4, p0bVar2.H0);
                        textView2.setSingleLine();
                        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                        textView2.setEllipsize(truncateAt);
                        textView2.setText(sx3.m(lhc.r(f2), textView2.getPaint().getFontMetricsInt(), false, null, 0));
                        frameLayout.addView(textView2, sye.d(-1, -2.0f, 51, 66.0f, 11.0f, 12.0f, 0.0f));
                        TextView textView3 = new TextView(p0bVar2.getContext());
                        textView3.setTextSize(1, 14.0f);
                        uub.X(textView3, i3, p0bVar2.H0);
                        textView3.setSingleLine();
                        textView3.setEllipsize(truncateAt);
                        if (f2 != null) {
                            if (!TextUtils.isEmpty(f2.phone)) {
                                textView3.setText(ec8.g().f("+" + f2.phone));
                            } else if (lhc.p(f2) != null) {
                                textView3.setText("@" + lhc.p(f2));
                            }
                        }
                        frameLayout.addView(textView3, sye.d(-1, -2.0f, 51, 66.0f, 33.0f, 12.0f, 0.0f));
                        linearLayout.addView(frameLayout, sye.k(20.0f, 0.0f, 20.0f, 16.0f, -1, 62));
                        TextView textView4 = new TextView(p0bVar2.getContext());
                        textView4.setTextSize(1, 15.0f);
                        uub.X(textView4, i4, p0bVar2.H0);
                        cn9.q(textView4, 17, null, 2131750059);
                        linearLayout.addView(textView4, sye.k(24.0f, 0.0f, 24.0f, 0.0f, -1, -2));
                        LinearLayout linearLayout2 = new LinearLayout(p0bVar2.getContext());
                        linearLayout2.setOrientation(0);
                        linearLayout2.setGravity(16);
                        p0bVar2.W0(linearLayout2, R.drawable.msg_openprofile, 14, i3, of6.M0(2131748045, null), true);
                        p0bVar2.W0(linearLayout2, R.drawable.menu_gift, 14, i3, of6.M0(2131746390, null), false);
                        linearLayout.addView(linearLayout2, sye.t(-2, -2, 1, 0, 7, 0, 3));
                        linearLayout.addView(textView, sye.k(24.0f, 4.0f, 24.0f, 4.0f, -1, -2));
                        alertDialog$Builder.n(linearLayout);
                        pdVar.H = (byte) 20;
                        alertDialog$Builder.j(of6.M0(2131750060, null), new pp1(p0bVar2, e, stargiftdepositpayloadArr, jArr, j05Var));
                        alertDialog$Builder.g(of6.M0(2131752562, null), null);
                        pdVar.setOnDismissListener(new of(zArr, runnableArr, (byte) 15));
                        pdVar.show();
                        break;
                    }
                } else if (l3.longValue() != -99 && l3.longValue() != -98) {
                    long longValue = l3.longValue();
                    j05 j05Var2 = j05VarArr[0];
                    TL_stars.TL_starGiftUnique v12 = p0bVar2.v1();
                    if (p0bVar2.z2() != null && v12 != null && !TextUtils.isEmpty(v12.slug)) {
                        pd pdVar2 = new pd(3, p0bVar2.H0, p0bVar2.getContext());
                        pdVar2.q(300L);
                        TL_stars.depositStarGift depositstargift2 = new TL_stars.depositStarGift();
                        depositstargift2.peer = yg7.s1(p0bVar2.a).j1(longValue);
                        depositstargift2.slug = v12.slug;
                        ConnectionsManager.getInstance(p0bVar2.a).sendRequestTyped(depositstargift2, new pc((byte) 0), new xn3(p0bVar2, pdVar2, j05Var2, longValue));
                        break;
                    }
                }
                break;
            case 11:
                ((mza) obj2).a((TL_stars.StarGift) obj, true);
                ((oza) obj3).d(true);
                break;
            case 12:
                uza uzaVar = (uza) obj3;
                wj wjVar = (wj) obj2;
                TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift = (TLRPC.TL_payments_paymentFormStarGift) obj;
                j11 j11Var = uzaVar.o;
                if (j11Var != null && wjVar == uzaVar.t) {
                    j11Var.c(false);
                }
                uzaVar.s.remove(wjVar);
                if (tL_payments_paymentFormStarGift != null) {
                    uzaVar.r.put(wjVar, new sza(wjVar, tL_payments_paymentFormStarGift));
                    uzaVar.a(true);
                    break;
                }
                break;
            case 13:
                ((iic) obj3).a((vj) obj, new eoa((r9a[]) obj2, b2));
                break;
            case 14:
                mfb mfbVar = (mfb) obj3;
                ((by5) obj2).v();
                mfbVar.h(true);
                rfb rfbVar = mfbVar.a0;
                yfb yfbVar = rfbVar.N1;
                if (yfbVar != null) {
                    yfbVar.a(new HashSet(rfbVar.q1));
                    break;
                }
                break;
            case 15:
                mfb mfbVar2 = (mfb) obj3;
                mfbVar2.a0.w1 = true;
                ((v33[]) obj2)[0].dismiss();
                mfbVar2.h(true);
                break;
            case 16:
                ngb ngbVar = (ngb) obj3;
                pic picVar = (pic) obj2;
                Integer num = (Integer) obj;
                nhb nhbVar = ngbVar.a;
                boolean q0 = nhbVar.q0();
                int i5 = nhbVar.c;
                if (q0) {
                    try {
                        nhbVar.n.performHapticFeedback(3, 1);
                    } catch (Exception unused) {
                    }
                }
                nhbVar.Q1 = false;
                gd1 gd1Var = nhbVar.D0;
                if (gd1Var != null) {
                    gd1Var.g(false);
                }
                if (nhbVar.H1 != null) {
                    try {
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inJustDecodeBounds = true;
                        BitmapFactory.decodeFile(nhbVar.H1.getAbsolutePath(), options);
                        i = options.outWidth;
                        try {
                            i2 = options.outHeight;
                        } catch (Exception unused2) {
                            i2 = -1;
                            if (num.intValue() != -1) {
                            }
                            if (num.intValue() != -1) {
                            }
                            vdb m = vdb.m(nhbVar.H1, r9);
                            m.J0 = nhbVar.w0;
                            m.K0 = nhbVar.x0;
                            if (nhbVar.B0.i()) {
                            }
                        }
                    } catch (Exception unused3) {
                        i = -1;
                    }
                    int i6 = num.intValue() != -1 ? 0 : 90;
                    if (num.intValue() != -1) {
                        if (i > i2) {
                            i6 = ds7.s4;
                        }
                    } else if (i2 > i && i6 != 0) {
                        i6 = 0;
                    }
                    vdb m2 = vdb.m(nhbVar.H1, i6);
                    m2.J0 = nhbVar.w0;
                    m2.K0 = nhbVar.x0;
                    if (nhbVar.B0.i()) {
                        nhbVar.L1 = m2;
                        tfb.a(i5, m2);
                        nhbVar.M1 = false;
                        if (picVar != null) {
                            picVar.a(new lgb(ngbVar, b3));
                            break;
                        } else {
                            nhbVar.J(1, true);
                            break;
                        }
                    } else {
                        nhbVar.H1 = null;
                        if (nhbVar.B0.l(m2)) {
                            vdb a = vdb.a(nhbVar.B0.getLayout(), nhbVar.B0.getContent());
                            nhbVar.L1 = a;
                            tfb.a(i5, a);
                            nhbVar.M1 = false;
                            if (picVar != null) {
                                picVar.a(null);
                            }
                        } else if (picVar != null) {
                            picVar.a(null);
                        }
                        nhbVar.m0(true);
                        break;
                    }
                }
                break;
            case 17:
                ThemeActivity themeActivity = (ThemeActivity) obj3;
                AtomicReference atomicReference = (AtomicReference) obj2;
                themeActivity.getClass();
                if (!((Boolean) obj).booleanValue()) {
                    lka.q0 = false;
                    lka.x();
                    themeActivity.P0 = true;
                    ((Dialog) atomicReference.get()).dismiss();
                    lc9 lc9Var = themeActivity.b;
                    if (lc9Var != null && lc9Var.H && (L = lc9Var.L(themeActivity.N)) != null) {
                        themeActivity.a.t(L, themeActivity.N);
                        break;
                    }
                }
                break;
            case 18:
                ThemeActivity themeActivity2 = (ThemeActivity) obj3;
                heb hebVar = (heb) obj2;
                themeActivity2.getClass();
                if (((Boolean) obj).booleanValue()) {
                    hebVar.run();
                    break;
                } else {
                    b41.b0(themeActivity2).I(R.raw.error, of6.M0(2131754296, null), of6.M0(2131754297, null)).j();
                    break;
                }
            case 19:
                hyb hybVar = (hyb) obj3;
                byb bybVar = (byb) obj2;
                Float f3 = (Float) obj;
                hybVar.getClass();
                bybVar.i = f3.floatValue();
                ayb aybVar = hybVar.a;
                if (aybVar != null) {
                    aybVar.B0(f3.floatValue(), bybVar.a);
                    break;
                }
                break;
            case 20:
                ((VoIPDebugToSend) obj3).lambda$done$0((TL_phone.saveCallDebug) obj2, (TLRPC.InputFile) obj);
                break;
            case 21:
                xwc xwcVar = (xwc) obj3;
                c cVar = (c) obj2;
                String str2 = (String) obj;
                xwcVar.K0.setLoading(false);
                if ("NO_LOCAL_BACKUP".equalsIgnoreCase(str2)) {
                    gzc gzcVar = new gzc();
                    gzcVar.s = cVar.E();
                    xwcVar.presentFragment(gzcVar);
                    break;
                } else if (str2 != null) {
                    b41.b0(xwcVar).f0(str2, false);
                    break;
                } else {
                    xwcVar.presentFragment(new r0d());
                    break;
                }
            case 22:
                gzc gzcVar2 = (gzc) obj3;
                c cVar2 = (c) obj2;
                String str3 = (String) obj;
                gzcVar2.d.setLoading(false);
                if (str3 != null) {
                    b41.b0(gzcVar2).f0(str3, false);
                    break;
                } else {
                    gzcVar2.finishFragment();
                    cVar2.W();
                    break;
                }
            case 23:
                mzc mzcVar = (mzc) obj3;
                e eVar = (e) obj2;
                String str4 = (String) obj;
                if (str4 != null) {
                    b41.b0(mzcVar).f0(str4, false);
                    break;
                } else {
                    mzcVar.finishFragment();
                    if (eVar instanceof xwc) {
                        ol.e3(new mx8(eVar, (byte) 29), 300L);
                        break;
                    }
                }
                break;
            case 24:
                r0d r0dVar = (r0d) obj3;
                String str5 = (String) obj;
                r0dVar.getClass();
                ((pic) obj2).a(str5);
                if (str5 == null && !r0dVar.r) {
                    if (r0dVar.getParentLayout() != null) {
                        for (e eVar2 : r0dVar.getParentLayout().getFragmentStack()) {
                            if (eVar2 instanceof xwc) {
                                ((xwc) eVar2).W0();
                            }
                        }
                    }
                    r0dVar.finishFragment();
                    break;
                }
                break;
            case 25:
                ((h1d) obj3).d0((TL_wallet.tonConnectSession) obj2, (pic) obj);
                break;
            case 26:
                z3d z3dVar = (z3d) obj3;
                l11 l11Var = (l11) obj;
                ((hk5[]) obj2)[0].finishFragment();
                gt gtVar = z3dVar.f;
                if (gtVar != null) {
                    z3dVar.finishFragment();
                    gtVar.a(l11Var);
                    break;
                } else {
                    k11.u(z3dVar.getParentActivity(), l11Var.c);
                    break;
                }
            default:
                i4d i4dVar = (i4d) obj3;
                i4dVar.getClass();
                ol.d3(new kyc(i4dVar, (h4d) obj2, (Bitmap) obj, (byte) 7));
                break;
        }
    }
}
