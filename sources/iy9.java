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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class iy9 implements mkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ iy9(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01e7  */
    @Override // mkc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        int i;
        int i2;
        ef9 L;
        byte b = this.a;
        byte b2 = 9;
        byte b3 = 2;
        byte b4 = 0;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                my9 my9Var = (my9) obj3;
                el8 el8Var = (el8) obj2;
                SurfaceTexture surfaceTexture = (SurfaceTexture) obj;
                if (el8Var != null) {
                    el8Var.a();
                }
                if (surfaceTexture != null) {
                    surfaceTexture.release();
                }
                my9Var.a();
                break;
            case 1:
                View view = (View) obj3;
                ox4 ox4Var = (ox4) obj2;
                Bitmap bitmap = (Bitmap) obj;
                if (view.getWidth() > 0 && view.getHeight() > 0) {
                    int[] iArr = new int[2];
                    view.getLocationOnScreen(iArr);
                    float f = iArr[0];
                    Point point = ul.q;
                    int j = Utilities.j((int) ((f / point.x) * bitmap.getWidth()), bitmap.getWidth(), 0);
                    int j2 = Utilities.j((int) ((iArr[1] / ((point.y + ul.m) + ul.n)) * bitmap.getHeight()), bitmap.getHeight(), 0);
                    int j3 = Utilities.j((int) ((view.getWidth() / point.x) * bitmap.getWidth()), bitmap.getWidth() - j, 0);
                    int j4 = Utilities.j((int) ((view.getHeight() / ((point.y + ul.m) + ul.n)) * bitmap.getHeight()), bitmap.getHeight() - j2, 0);
                    if ((j != 0 || j2 != 0 || j3 != bitmap.getWidth() || j4 != bitmap.getHeight()) && j3 > 0 && j4 > 0) {
                        bitmap = Bitmap.createBitmap(bitmap, j, j2, j3, j4);
                    }
                }
                ColorMatrix colorMatrix = new ColorMatrix();
                ul.i(colorMatrix, svb.I.o() ? 0.04f : 0.25f);
                ul.h(colorMatrix, svb.I.o() ? -0.04f : -0.07f);
                Bitmap l = ul.l(bitmap, colorMatrix);
                l.setHasAlpha(false);
                ColorMatrix colorMatrix2 = new ColorMatrix();
                colorMatrix2.setSaturation(svb.I.o() ? 2.0f : 3.0f);
                ul.h(colorMatrix2, svb.I.o() ? -0.2f : -0.07f);
                Bitmap l2 = ul.l(bitmap, colorMatrix2);
                l2.setHasAlpha(false);
                bitmap.recycle();
                ox4Var.a(l, l2);
                break;
            case 2:
                n5a n5aVar = (n5a) obj3;
                View view2 = (View) obj2;
                Bitmap bitmap2 = (Bitmap) obj;
                if (view2 != null) {
                    view2.setVisibility(0);
                }
                n5aVar.f = bitmap2;
                Paint paint = new Paint(1);
                n5aVar.n = paint;
                Bitmap bitmap3 = n5aVar.f;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap3, tileMode, tileMode);
                n5aVar.h = bitmapShader;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix3 = new ColorMatrix();
                ul.i(colorMatrix3, svb.I.o() ? 0.05f : 0.25f);
                ul.h(colorMatrix3, svb.I.o() ? -0.02f : -0.04f);
                n5aVar.n.setColorFilter(new ColorMatrixColorFilter(colorMatrix3));
                n5aVar.r = new Matrix();
                break;
            case 3:
                eca ecaVar = (eca) obj3;
                TLRPC.User user = (TLRPC.User) obj2;
                long j5 = ecaVar.Q1;
                Runnable runnable = ecaVar.X1;
                if (runnable != null) {
                    runnable.run();
                }
                ecaVar.dismiss();
                yt7.f(uic.t0).k(yt7.V2, new Object[0]);
                ul.f3(new rw8(user, (byte) 1), 250L);
                qh7.s1(ecaVar.P1).a4.edit().putBoolean("show_gift_for_" + j5, true).putBoolean(Calendar.getInstance().get(1) + "show_gift_for_" + j5, true).apply();
                break;
            case 4:
                tea teaVar = (tea) obj2;
                teaVar.Q = ((Long) obj).longValue();
                ((vea) obj3).q0(teaVar);
                break;
            case 5:
                ((yia) obj3).h0((TLRPC.TL_attachMenuBot) obj2);
                break;
            case 6:
                ((oqa) obj3).B0((TL_stories.StoryItem) obj2, (pdb) obj);
                break;
            case 7:
                qh7 qh7Var = (qh7) obj3;
                ny5 ny5Var = (ny5) obj2;
                e S = LaunchActivity.S();
                if (((Boolean) obj).booleanValue()) {
                    qh7Var.T4(true);
                    if (S != null) {
                        h41.b0(S).P(R.raw.chats_infotip, ul.F2(ul.P2(fg6.M0(2131745247, null), -1, 2, new ez8(S, (byte) 6), null), true)).k(true);
                    }
                    ny5Var.a(Boolean.TRUE);
                    break;
                } else if (S != null) {
                    h41.b0(S).I(R.raw.error, fg6.M0(2131754296, null), fg6.M0(2131754297, null)).j();
                    break;
                }
                break;
            case 8:
                ((m2b) obj3).G1((wd) obj2, (TL_stars.SavedStarGift) obj);
                break;
            case 9:
                m2b m2bVar = (m2b) obj3;
                String str = (String) obj2;
                TL_stars.starGiftUpgradePreview stargiftupgradepreview = (TL_stars.starGiftUpgradePreview) obj;
                i2b i2bVar = m2bVar.W1;
                dc[] dcVarArr = m2bVar.k2;
                g61 g61Var = m2bVar.b2;
                if (stargiftupgradepreview != null) {
                    i2bVar.setPreviewingAttributes(stargiftupgradepreview.sample_attributes);
                    m2bVar.u2(1, false, null);
                    i2bVar.i(1, fg6.M0(2131750088, null), fg6.a0(null, null, 2131750089, str), null);
                    dcVarArr[0].setText(fg6.M0(2131749805, null));
                    dcVarArr[1].setText(fg6.M0(2131749802, null));
                    dcVarArr[2].setText(fg6.M0(2131749799, null));
                    m2bVar.m2.setVisibility(8);
                    m2bVar.l2.setVisibility(8);
                    g61Var.setFilled(true);
                    g61Var.i(fg6.M0(2131747506, null), false, true);
                    g61Var.g(null, false);
                    g61Var.setOnClickListener(new wya(m2bVar, (byte) 17));
                    m2bVar.show();
                    break;
                }
                break;
            case 10:
                m2b m2bVar2 = (m2b) obj3;
                z05[] z05VarArr = (z05[]) obj2;
                Long l3 = (Long) obj;
                if (l3.longValue() == -97) {
                    z05 z05Var = z05VarArr[0];
                    TL_stars.TL_starGiftUnique v1 = m2bVar2.v1();
                    if (m2bVar2.z2() != null && v1 != null && !TextUtils.isEmpty(v1.slug)) {
                        long e = uic.h(m2bVar2.a).e();
                        TextView textView = new TextView(m2bVar2.getContext());
                        textView.setTextSize(1, 13.0f);
                        int i3 = svb.r5;
                        qwb.X(textView, i3, m2bVar2.H0);
                        textView.setGravity(17);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" ");
                        spannableStringBuilder.setSpan(new of6(ul.M(160.0f), textView), 0, spannableStringBuilder.length(), 33);
                        textView.setText(spannableStringBuilder);
                        TL_stars.starGiftDepositPayload[] stargiftdepositpayloadArr = new TL_stars.starGiftDepositPayload[1];
                        long[] jArr = new long[1];
                        Runnable[] runnableArr = new Runnable[1];
                        boolean[] zArr = new boolean[1];
                        TL_stars.depositStarGift depositstargift = new TL_stars.depositStarGift();
                        depositstargift.peer = qh7.s1(m2bVar2.a).j1(e);
                        depositstargift.slug = v1.slug;
                        ConnectionsManager.getInstance(m2bVar2.a).sendRequestTyped(depositstargift, new sc(b4), new h85((Object) m2bVar2, (Object) zArr, (Object) textView, (Object) stargiftdepositpayloadArr, (Object) runnableArr, (Object) jArr, (byte) 5));
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, m2bVar2.H0, m2bVar2.getContext());
                        String M0 = fg6.M0(2131750059, null);
                        wd wdVar = alertDialog$Builder.a;
                        wdVar.S = M0;
                        wdVar.U = fg6.M0(2131750057, null);
                        TLRPC.User f2 = uic.h(m2bVar2.a).f();
                        LinearLayout linearLayout = new LinearLayout(m2bVar2.getContext());
                        linearLayout.setOrientation(1);
                        FrameLayout frameLayout = new FrameLayout(m2bVar2.getContext());
                        int M = ul.M(20.0f);
                        int i4 = svb.j5;
                        ShapeDrawable b0 = svb.b0(M, svb.r1(0.045f, svb.w0(i4, m2bVar2.H0)));
                        mwb K = qwb.K(0.045f, i4);
                        nvb nvbVar = m2bVar2.H0;
                        frameLayout.setBackground(b0);
                        qwb.j(frameLayout, b0, K, null, nvbVar);
                        gf0 gf0Var = new gf0(m2bVar2.getContext());
                        gf0Var.setRoundRadius(ul.M(21.0f));
                        uc0 uc0Var = new uc0((nvb) null);
                        uc0Var.q(f2);
                        gf0Var.g(f2, uc0Var);
                        frameLayout.addView(gf0Var, n0f.d(42, 42.0f, 19, 12.0f, 0.0f, 0.0f, 0.0f));
                        TextView textView2 = new TextView(m2bVar2.getContext());
                        gu2.s(textView2, 1, 16.0f);
                        qwb.X(textView2, i4, m2bVar2.H0);
                        textView2.setSingleLine();
                        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                        textView2.setEllipsize(truncateAt);
                        textView2.setText(yx3.m(ijc.r(f2), textView2.getPaint().getFontMetricsInt(), false, null, 0));
                        frameLayout.addView(textView2, n0f.d(-1, -2.0f, 51, 66.0f, 11.0f, 12.0f, 0.0f));
                        TextView textView3 = new TextView(m2bVar2.getContext());
                        textView3.setTextSize(1, 14.0f);
                        qwb.X(textView3, i3, m2bVar2.H0);
                        textView3.setSingleLine();
                        textView3.setEllipsize(truncateAt);
                        if (f2 != null) {
                            if (!TextUtils.isEmpty(f2.phone)) {
                                textView3.setText(ud8.g().f("+" + f2.phone));
                            } else if (ijc.p(f2) != null) {
                                textView3.setText("@" + ijc.p(f2));
                            }
                        }
                        frameLayout.addView(textView3, n0f.d(-1, -2.0f, 51, 66.0f, 33.0f, 12.0f, 0.0f));
                        linearLayout.addView(frameLayout, n0f.k(20.0f, 0.0f, 20.0f, 16.0f, -1, 62));
                        TextView textView4 = new TextView(m2bVar2.getContext());
                        textView4.setTextSize(1, 15.0f);
                        qwb.X(textView4, i4, m2bVar2.H0);
                        to9.q(textView4, 17, null, 2131750060);
                        linearLayout.addView(textView4, n0f.k(24.0f, 0.0f, 24.0f, 0.0f, -1, -2));
                        LinearLayout linearLayout2 = new LinearLayout(m2bVar2.getContext());
                        linearLayout2.setOrientation(0);
                        linearLayout2.setGravity(16);
                        m2bVar2.W0(linearLayout2, R.drawable.msg_openprofile, 14, i3, fg6.M0(2131748046, null), true);
                        m2bVar2.W0(linearLayout2, R.drawable.menu_gift, 14, i3, fg6.M0(2131746351, null), false);
                        linearLayout.addView(linearLayout2, n0f.t(-2, -2, 1, 0, 7, 0, 3));
                        linearLayout.addView(textView, n0f.k(24.0f, 4.0f, 24.0f, 4.0f, -1, -2));
                        alertDialog$Builder.n(linearLayout);
                        wdVar.H = (byte) 20;
                        alertDialog$Builder.j(fg6.M0(2131750061, null), new wp1(m2bVar2, e, stargiftdepositpayloadArr, jArr, z05Var));
                        alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                        wdVar.setOnDismissListener(new vf(zArr, runnableArr, (byte) 15));
                        wdVar.show();
                        break;
                    }
                } else if (l3.longValue() != -99 && l3.longValue() != -98) {
                    long longValue = l3.longValue();
                    z05 z05Var2 = z05VarArr[0];
                    TL_stars.TL_starGiftUnique v12 = m2bVar2.v1();
                    if (m2bVar2.z2() != null && v12 != null && !TextUtils.isEmpty(v12.slug)) {
                        wd wdVar2 = new wd(3, m2bVar2.H0, m2bVar2.getContext());
                        wdVar2.t(300L);
                        TL_stars.depositStarGift depositstargift2 = new TL_stars.depositStarGift();
                        depositstargift2.peer = qh7.s1(m2bVar2.a).j1(longValue);
                        depositstargift2.slug = v12.slug;
                        ConnectionsManager.getInstance(m2bVar2.a).sendRequestTyped(depositstargift2, new sc((byte) 0), new do3(m2bVar2, wdVar2, z05Var2, longValue));
                        break;
                    }
                }
                break;
            case 11:
                ((j1b) obj2).a((TL_stars.StarGift) obj, true);
                ((l1b) obj3).d(true);
                break;
            case 12:
                r1b r1bVar = (r1b) obj3;
                dk dkVar = (dk) obj2;
                TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift = (TLRPC.TL_payments_paymentFormStarGift) obj;
                p11 p11Var = r1bVar.o;
                if (p11Var != null && dkVar == r1bVar.t) {
                    p11Var.c(false);
                }
                r1bVar.s.remove(dkVar);
                if (tL_payments_paymentFormStarGift != null) {
                    r1bVar.r.put(dkVar, new p1b(dkVar, tL_payments_paymentFormStarGift));
                    r1bVar.a(true);
                    break;
                }
                break;
            case 13:
                ((fkc) obj3).a((ck) obj, new kna(obj2, (byte) 22));
                break;
            case 14:
                jhb jhbVar = (jhb) obj3;
                ((sy5) obj2).v();
                jhbVar.h(true);
                ohb ohbVar = jhbVar.a0;
                vhb vhbVar = ohbVar.N1;
                if (vhbVar != null) {
                    vhbVar.a(new HashSet(ohbVar.q1));
                    break;
                }
                break;
            case 15:
                jhb jhbVar2 = (jhb) obj3;
                jhbVar2.a0.w1 = true;
                ((a43[]) obj2)[0].dismiss();
                jhbVar2.h(true);
                break;
            case 16:
                kib kibVar = (kib) obj3;
                mkc mkcVar = (mkc) obj2;
                Integer num = (Integer) obj;
                kjb kjbVar = kibVar.a;
                boolean q0 = kjbVar.q0();
                int i5 = kjbVar.c;
                if (q0) {
                    try {
                        kjbVar.n.performHapticFeedback(3, 1);
                    } catch (Exception unused) {
                    }
                }
                kjbVar.Q1 = false;
                md1 md1Var = kjbVar.D0;
                if (md1Var != null) {
                    md1Var.g(false);
                }
                if (kjbVar.H1 != null) {
                    try {
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inJustDecodeBounds = true;
                        BitmapFactory.decodeFile(kjbVar.H1.getAbsolutePath(), options);
                        i = options.outWidth;
                        try {
                            i2 = options.outHeight;
                        } catch (Exception unused2) {
                            i2 = -1;
                            if (num.intValue() != -1) {
                            }
                            if (num.intValue() != -1) {
                            }
                            ufb m = ufb.m(kjbVar.H1, r9);
                            m.J0 = kjbVar.w0;
                            m.K0 = kjbVar.x0;
                            if (kjbVar.B0.i()) {
                            }
                        }
                    } catch (Exception unused3) {
                        i = -1;
                    }
                    int i6 = num.intValue() != -1 ? 0 : 90;
                    if (num.intValue() != -1) {
                        if (i > i2) {
                            i6 = yt7.s4;
                        }
                    } else if (i2 > i && i6 != 0) {
                        i6 = 0;
                    }
                    ufb m2 = ufb.m(kjbVar.H1, i6);
                    m2.J0 = kjbVar.w0;
                    m2.K0 = kjbVar.x0;
                    if (kjbVar.B0.i()) {
                        kjbVar.L1 = m2;
                        qhb.a(i5, m2);
                        kjbVar.M1 = false;
                        if (mkcVar != null) {
                            mkcVar.a(new iib(kibVar, b3));
                            break;
                        } else {
                            kjbVar.J(1, true);
                            break;
                        }
                    } else {
                        kjbVar.H1 = null;
                        if (kjbVar.B0.l(m2)) {
                            ufb a = ufb.a(kjbVar.B0.getLayout(), kjbVar.B0.getContent());
                            kjbVar.L1 = a;
                            qhb.a(i5, a);
                            kjbVar.M1 = false;
                            if (mkcVar != null) {
                                mkcVar.a(null);
                            }
                        } else if (mkcVar != null) {
                            mkcVar.a(null);
                        }
                        kjbVar.m0(true);
                        break;
                    }
                }
                break;
            case 17:
                ThemeActivity themeActivity = (ThemeActivity) obj3;
                AtomicReference atomicReference = (AtomicReference) obj2;
                themeActivity.getClass();
                if (!((Boolean) obj).booleanValue()) {
                    fma.q0 = false;
                    fma.x();
                    themeActivity.O0 = true;
                    ((Dialog) atomicReference.get()).dismiss();
                    ce9 ce9Var = themeActivity.b;
                    if (ce9Var != null && ce9Var.H && (L = ce9Var.L(themeActivity.N)) != null) {
                        themeActivity.a.t(L, themeActivity.N);
                        break;
                    }
                }
                break;
            case 18:
                ThemeActivity themeActivity2 = (ThemeActivity) obj3;
                geb gebVar = (geb) obj2;
                themeActivity2.getClass();
                if (((Boolean) obj).booleanValue()) {
                    gebVar.run();
                    break;
                } else {
                    h41.b0(themeActivity2).I(R.raw.error, fg6.M0(2131754296, null), fg6.M0(2131754297, null)).j();
                    break;
                }
            case 19:
                e0c e0cVar = (e0c) obj3;
                zzb zzbVar = (zzb) obj2;
                Float f3 = (Float) obj;
                e0cVar.getClass();
                zzbVar.i = f3.floatValue();
                yzb yzbVar = e0cVar.a;
                if (yzbVar != null) {
                    yzbVar.A0(f3.floatValue(), zzbVar.a);
                    break;
                }
                break;
            case 20:
                ((VoIPDebugToSend) obj3).lambda$done$0((TL_phone.saveCallDebug) obj2, (TLRPC.InputFile) obj);
                break;
            case 21:
                wyc wycVar = (wyc) obj3;
                c cVar = (c) obj2;
                String str2 = (String) obj;
                wycVar.K0.setLoading(false);
                if ("NO_LOCAL_BACKUP".equalsIgnoreCase(str2)) {
                    d1d d1dVar = new d1d();
                    d1dVar.s = cVar.E();
                    wycVar.presentFragment(d1dVar);
                    break;
                } else if (str2 != null) {
                    h41.b0(wycVar).f0(str2, false);
                    break;
                } else {
                    wycVar.presentFragment(new m2d());
                    break;
                }
            case 22:
                d1d d1dVar2 = (d1d) obj3;
                c cVar2 = (c) obj2;
                String str3 = (String) obj;
                d1dVar2.d.setLoading(false);
                if (str3 != null) {
                    h41.b0(d1dVar2).f0(str3, false);
                    break;
                } else {
                    d1dVar2.finishFragment();
                    cVar2.W();
                    break;
                }
            case 23:
                j1d j1dVar = (j1d) obj3;
                e eVar = (e) obj2;
                String str4 = (String) obj;
                if (str4 != null) {
                    h41.b0(j1dVar).f0(str4, false);
                    break;
                } else {
                    j1dVar.finishFragment();
                    if (eVar instanceof wyc) {
                        ul.f3(new ez8(eVar, b2), 300L);
                        break;
                    }
                }
                break;
            case 24:
                m2d m2dVar = (m2d) obj3;
                String str5 = (String) obj;
                m2dVar.getClass();
                ((mkc) obj2).a(str5);
                if (str5 == null && !m2dVar.r) {
                    if (m2dVar.getParentLayout() != null) {
                        for (e eVar2 : m2dVar.getParentLayout().getFragmentStack()) {
                            if (eVar2 instanceof wyc) {
                                ((wyc) eVar2).W0();
                            }
                        }
                    }
                    m2dVar.finishFragment();
                    break;
                }
                break;
            case 25:
                ((e3d) obj3).d0((TL_wallet.tonConnectSession) obj2, (mkc) obj);
                break;
            case 26:
                w5d w5dVar = (w5d) obj3;
                r11 r11Var = (r11) obj;
                ((xk5[]) obj2)[0].finishFragment();
                nt ntVar = w5dVar.f;
                if (ntVar != null) {
                    w5dVar.finishFragment();
                    ntVar.a(r11Var);
                    break;
                } else {
                    q11.u(w5dVar.getParentActivity(), r11Var.c);
                    break;
                }
            default:
                f6d f6dVar = (f6d) obj3;
                f6dVar.getClass();
                ul.e3(new azc(f6dVar, (e6d) obj2, (Bitmap) obj, b2));
                break;
        }
    }
}
