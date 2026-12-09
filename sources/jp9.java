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
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ThemeActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jp9 implements glc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ jp9(Object obj, Object obj2, byte b) {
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
    @Override // glc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        int i;
        int i2;
        ig9 L;
        byte b = this.a;
        byte b2 = 9;
        byte b3 = 2;
        byte b4 = 0;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                jq9 jq9Var = (jq9) obj3;
                TL_iv.pageBlockMath pageblockmath = (TL_iv.pageBlockMath) obj2;
                String str = (String) obj;
                jq9Var.getClass();
                if (!TextUtils.equals(str, pageblockmath.source)) {
                    wo9 wo9Var = jq9Var.S3;
                    if (wo9Var != null) {
                        wo9Var.d();
                    }
                    pageblockmath.source = str;
                    jq9Var.h3.O(false);
                    wo9 wo9Var2 = jq9Var.S3;
                    if (wo9Var2 != null) {
                        wo9Var2.h();
                    }
                    jq9Var.q3.onContentChanged();
                    break;
                }
                break;
            case 1:
                hz9 hz9Var = (hz9) obj3;
                lm8 lm8Var = (lm8) obj2;
                SurfaceTexture surfaceTexture = (SurfaceTexture) obj;
                if (lm8Var != null) {
                    lm8Var.a();
                }
                if (surfaceTexture != null) {
                    surfaceTexture.release();
                }
                hz9Var.a();
                break;
            case 2:
                View view = (View) obj3;
                sx4 sx4Var = (sx4) obj2;
                Bitmap bitmap = (Bitmap) obj;
                if (view.getWidth() > 0 && view.getHeight() > 0) {
                    int[] iArr = new int[2];
                    view.getLocationOnScreen(iArr);
                    float f = iArr[0];
                    Point point = bm.q;
                    int j = Utilities.j((int) ((f / point.x) * bitmap.getWidth()), bitmap.getWidth(), 0);
                    int j2 = Utilities.j((int) ((iArr[1] / ((point.y + bm.m) + bm.n)) * bitmap.getHeight()), bitmap.getHeight(), 0);
                    int j3 = Utilities.j((int) ((view.getWidth() / point.x) * bitmap.getWidth()), bitmap.getWidth() - j, 0);
                    int j4 = Utilities.j((int) ((view.getHeight() / ((point.y + bm.m) + bm.n)) * bitmap.getHeight()), bitmap.getHeight() - j2, 0);
                    if ((j != 0 || j2 != 0 || j3 != bitmap.getWidth() || j4 != bitmap.getHeight()) && j3 > 0 && j4 > 0) {
                        bitmap = Bitmap.createBitmap(bitmap, j, j2, j3, j4);
                    }
                }
                ColorMatrix colorMatrix = new ColorMatrix();
                bm.i(colorMatrix, nwb.I.o() ? 0.04f : 0.25f);
                bm.h(colorMatrix, nwb.I.o() ? -0.04f : -0.07f);
                Bitmap l = bm.l(bitmap, colorMatrix);
                l.setHasAlpha(false);
                ColorMatrix colorMatrix2 = new ColorMatrix();
                colorMatrix2.setSaturation(nwb.I.o() ? 2.0f : 3.0f);
                bm.h(colorMatrix2, nwb.I.o() ? -0.2f : -0.07f);
                Bitmap l2 = bm.l(bitmap, colorMatrix2);
                l2.setHasAlpha(false);
                bitmap.recycle();
                sx4Var.a(l, l2);
                break;
            case 3:
                h6a h6aVar = (h6a) obj3;
                View view2 = (View) obj2;
                Bitmap bitmap2 = (Bitmap) obj;
                if (view2 != null) {
                    view2.setVisibility(0);
                }
                h6aVar.f = bitmap2;
                Paint paint = new Paint(1);
                h6aVar.n = paint;
                Bitmap bitmap3 = h6aVar.f;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap3, tileMode, tileMode);
                h6aVar.h = bitmapShader;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix3 = new ColorMatrix();
                bm.i(colorMatrix3, nwb.I.o() ? 0.05f : 0.25f);
                bm.h(colorMatrix3, nwb.I.o() ? -0.02f : -0.04f);
                h6aVar.n.setColorFilter(new ColorMatrixColorFilter(colorMatrix3));
                h6aVar.r = new Matrix();
                break;
            case 4:
                yca ycaVar = (yca) obj3;
                TLRPC.User user = (TLRPC.User) obj2;
                long j5 = ycaVar.Q1;
                Runnable runnable = ycaVar.X1;
                if (runnable != null) {
                    runnable.run();
                }
                ycaVar.dismiss();
                dv7.f(njc.t0).k(dv7.V2, new Object[0]);
                bm.g3(new xx8(user, (byte) 1), 250L);
                xi7.s1(ycaVar.P1).a4.edit().putBoolean("show_gift_for_" + j5, true).putBoolean(Calendar.getInstance().get(1) + "show_gift_for_" + j5, true).apply();
                break;
            case 5:
                ofa ofaVar = (ofa) obj2;
                ofaVar.Q = ((Long) obj).longValue();
                ((qfa) obj3).q0(ofaVar);
                break;
            case 6:
                ((tja) obj3).h0((TLRPC.TL_attachMenuBot) obj2);
                break;
            case 7:
                ((kra) obj3).B0((TL_stories.StoryItem) obj2, (leb) obj);
                break;
            case 8:
                xi7 xi7Var = (xi7) obj3;
                rz5 rz5Var = (rz5) obj2;
                e S = LaunchActivity.S();
                if (((Boolean) obj).booleanValue()) {
                    xi7Var.T4(true);
                    if (S != null) {
                        m41.b0(S).P(R.raw.chats_infotip, bm.G2(bm.Q2(kh6.M0(2131745238, null), -1, 2, new m09(S, (byte) 6), null), true)).k(true);
                    }
                    rz5Var.a(Boolean.TRUE);
                    break;
                } else if (S != null) {
                    m41.b0(S).I(R.raw.error, kh6.M0(2131754296, null), kh6.M0(2131754297, null)).j();
                    break;
                }
                break;
            case 9:
                ((h3b) obj3).G1((de) obj2, (TL_stars.SavedStarGift) obj);
                break;
            case 10:
                h3b h3bVar = (h3b) obj3;
                String str2 = (String) obj2;
                TL_stars.starGiftUpgradePreview stargiftupgradepreview = (TL_stars.starGiftUpgradePreview) obj;
                d3b d3bVar = h3bVar.W1;
                ec[] ecVarArr = h3bVar.k2;
                l61 l61Var = h3bVar.b2;
                if (stargiftupgradepreview != null) {
                    d3bVar.setPreviewingAttributes(stargiftupgradepreview.sample_attributes);
                    h3bVar.v2(1, false, null);
                    d3bVar.i(1, kh6.M0(2131750088, null), kh6.a0(null, null, 2131750089, str2), null);
                    ecVarArr[0].setText(kh6.M0(2131749806, null));
                    ecVarArr[1].setText(kh6.M0(2131749803, null));
                    ecVarArr[2].setText(kh6.M0(2131749800, null));
                    h3bVar.m2.setVisibility(8);
                    h3bVar.l2.setVisibility(8);
                    l61Var.setFilled(true);
                    l61Var.i(kh6.M0(2131747497, null), false, true);
                    l61Var.g(null, false);
                    l61Var.setOnClickListener(new rza(h3bVar, (byte) 18));
                    h3bVar.show();
                    break;
                }
                break;
            case 11:
                h3b h3bVar2 = (h3b) obj3;
                d25[] d25VarArr = (d25[]) obj2;
                Long l3 = (Long) obj;
                if (l3.longValue() == -97) {
                    d25 d25Var = d25VarArr[0];
                    TL_stars.TL_starGiftUnique v1 = h3bVar2.v1();
                    if (h3bVar2.A2() != null && v1 != null && !TextUtils.isEmpty(v1.slug)) {
                        long e = njc.h(h3bVar2.a).e();
                        TextView textView = new TextView(h3bVar2.getContext());
                        textView.setTextSize(1, 13.0f);
                        int i3 = nwb.r5;
                        lxb.X(textView, i3, h3bVar2.H0);
                        textView.setGravity(17);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" ");
                        spannableStringBuilder.setSpan(new tg6(bm.M(160.0f), textView), 0, spannableStringBuilder.length(), 33);
                        textView.setText(spannableStringBuilder);
                        TL_stars.starGiftDepositPayload[] stargiftdepositpayloadArr = new TL_stars.starGiftDepositPayload[1];
                        long[] jArr = new long[1];
                        Runnable[] runnableArr = new Runnable[1];
                        boolean[] zArr = new boolean[1];
                        TL_stars.depositStarGift depositstargift = new TL_stars.depositStarGift();
                        depositstargift.peer = xi7.s1(h3bVar2.a).j1(e);
                        depositstargift.slug = v1.slug;
                        ConnectionsManager.getInstance(h3bVar2.a).sendRequestTyped(depositstargift, new tc(b4), new m95((Object) h3bVar2, (Object) zArr, (Object) textView, (Object) stargiftdepositpayloadArr, (Object) runnableArr, (Object) jArr, (byte) 5));
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, h3bVar2.H0, h3bVar2.getContext());
                        String M0 = kh6.M0(2131750059, null);
                        de deVar = alertDialog$Builder.a;
                        deVar.S = M0;
                        deVar.U = kh6.M0(2131750057, null);
                        TLRPC.User f2 = njc.h(h3bVar2.a).f();
                        LinearLayout linearLayout = new LinearLayout(h3bVar2.getContext());
                        linearLayout.setOrientation(1);
                        FrameLayout frameLayout = new FrameLayout(h3bVar2.getContext());
                        int M = bm.M(20.0f);
                        int i4 = nwb.j5;
                        ShapeDrawable b0 = nwb.b0(M, nwb.r1(0.045f, nwb.w0(i4, h3bVar2.H0)));
                        hxb K = lxb.K(0.045f, i4);
                        iwb iwbVar = h3bVar2.H0;
                        frameLayout.setBackground(b0);
                        lxb.j(frameLayout, b0, K, null, iwbVar);
                        lf0 lf0Var = new lf0(h3bVar2.getContext());
                        lf0Var.setRoundRadius(bm.M(21.0f));
                        zc0 zc0Var = new zc0((iwb) null);
                        zc0Var.q(f2);
                        lf0Var.g(f2, zc0Var);
                        frameLayout.addView(lf0Var, k1f.d(42, 42.0f, 19, 12.0f, 0.0f, 0.0f, 0.0f));
                        TextView textView2 = new TextView(h3bVar2.getContext());
                        lu2.s(textView2, 1, 16.0f);
                        lxb.X(textView2, i4, h3bVar2.H0);
                        textView2.setSingleLine();
                        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                        textView2.setEllipsize(truncateAt);
                        textView2.setText(dy3.m(bkc.r(f2), textView2.getPaint().getFontMetricsInt(), false, null, 0));
                        frameLayout.addView(textView2, k1f.d(-1, -2.0f, 51, 66.0f, 11.0f, 12.0f, 0.0f));
                        TextView textView3 = new TextView(h3bVar2.getContext());
                        textView3.setTextSize(1, 14.0f);
                        lxb.X(textView3, i3, h3bVar2.H0);
                        textView3.setSingleLine();
                        textView3.setEllipsize(truncateAt);
                        if (f2 != null) {
                            if (!TextUtils.isEmpty(f2.phone)) {
                                textView3.setText(ze8.g().f("+" + f2.phone));
                            } else if (bkc.p(f2) != null) {
                                textView3.setText("@" + bkc.p(f2));
                            }
                        }
                        frameLayout.addView(textView3, k1f.d(-1, -2.0f, 51, 66.0f, 33.0f, 12.0f, 0.0f));
                        linearLayout.addView(frameLayout, k1f.k(20.0f, 0.0f, 20.0f, 16.0f, -1, 62));
                        TextView textView4 = new TextView(h3bVar2.getContext());
                        textView4.setTextSize(1, 15.0f);
                        lxb.X(textView4, i4, h3bVar2.H0);
                        op9.q(textView4, 17, null, 2131750060);
                        linearLayout.addView(textView4, k1f.k(24.0f, 0.0f, 24.0f, 0.0f, -1, -2));
                        LinearLayout linearLayout2 = new LinearLayout(h3bVar2.getContext());
                        linearLayout2.setOrientation(0);
                        linearLayout2.setGravity(16);
                        h3bVar2.W0(linearLayout2, R.drawable.msg_openprofile, 14, i3, kh6.M0(2131748037, null), true);
                        h3bVar2.W0(linearLayout2, R.drawable.menu_gift, 14, i3, kh6.M0(2131746342, null), false);
                        linearLayout.addView(linearLayout2, k1f.t(-2, -2, 1, 0, 7, 0, 3));
                        linearLayout.addView(textView, k1f.k(24.0f, 4.0f, 24.0f, 4.0f, -1, -2));
                        alertDialog$Builder.n(linearLayout);
                        deVar.H = (byte) 20;
                        alertDialog$Builder.j(kh6.M0(2131750061, null), new aq1(h3bVar2, e, stargiftdepositpayloadArr, jArr, d25Var));
                        alertDialog$Builder.g(kh6.M0(2131752563, null), null);
                        deVar.setOnDismissListener(new bg(zArr, runnableArr, (byte) 15));
                        deVar.show();
                        break;
                    }
                } else if (l3.longValue() != -99 && l3.longValue() != -98) {
                    long longValue = l3.longValue();
                    d25 d25Var2 = d25VarArr[0];
                    TL_stars.TL_starGiftUnique v12 = h3bVar2.v1();
                    if (h3bVar2.A2() != null && v12 != null && !TextUtils.isEmpty(v12.slug)) {
                        de deVar2 = new de(3, h3bVar2.H0, h3bVar2.getContext());
                        deVar2.r(300L);
                        TL_stars.depositStarGift depositstargift2 = new TL_stars.depositStarGift();
                        depositstargift2.peer = xi7.s1(h3bVar2.a).j1(longValue);
                        depositstargift2.slug = v12.slug;
                        ConnectionsManager.getInstance(h3bVar2.a).sendRequestTyped(depositstargift2, new tc((byte) 0), new go3(h3bVar2, deVar2, d25Var2, longValue));
                        break;
                    }
                }
                break;
            case 12:
                ((e2b) obj2).a((TL_stars.StarGift) obj, true);
                ((g2b) obj3).d(true);
                break;
            case 13:
                m2b m2bVar = (m2b) obj3;
                jk jkVar = (jk) obj2;
                TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift = (TLRPC.TL_payments_paymentFormStarGift) obj;
                u11 u11Var = m2bVar.o;
                if (u11Var != null && jkVar == m2bVar.t) {
                    u11Var.c(false);
                }
                m2bVar.s.remove(jkVar);
                if (tL_payments_paymentFormStarGift != null) {
                    m2bVar.r.put(jkVar, new k2b(jkVar, tL_payments_paymentFormStarGift));
                    m2bVar.a(true);
                    break;
                }
                break;
            case 14:
                ((zkc) obj3).a((ik) obj, new jea((fca[]) obj2, (byte) 28));
                break;
            case 15:
                fib fibVar = (fib) obj3;
                ((wz5) obj2).v();
                fibVar.h(true);
                kib kibVar = fibVar.a0;
                rib ribVar = kibVar.N1;
                if (ribVar != null) {
                    ribVar.a(new HashSet(kibVar.q1));
                    break;
                }
                break;
            case 16:
                fib fibVar2 = (fib) obj3;
                fibVar2.a0.w1 = true;
                ((g43[]) obj2)[0].dismiss();
                fibVar2.h(true);
                break;
            case 17:
                gjb gjbVar = (gjb) obj3;
                glc glcVar = (glc) obj2;
                Integer num = (Integer) obj;
                gkb gkbVar = gjbVar.a;
                boolean q0 = gkbVar.q0();
                int i5 = gkbVar.c;
                if (q0) {
                    try {
                        gkbVar.n.performHapticFeedback(3, 1);
                    } catch (Exception unused) {
                    }
                }
                gkbVar.Q1 = false;
                rd1 rd1Var = gkbVar.D0;
                if (rd1Var != null) {
                    rd1Var.g(false);
                }
                if (gkbVar.H1 != null) {
                    try {
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inJustDecodeBounds = true;
                        BitmapFactory.decodeFile(gkbVar.H1.getAbsolutePath(), options);
                        i = options.outWidth;
                        try {
                            i2 = options.outHeight;
                        } catch (Exception unused2) {
                            i2 = -1;
                            if (num.intValue() != -1) {
                            }
                            if (num.intValue() != -1) {
                            }
                            pgb m = pgb.m(gkbVar.H1, r8);
                            m.J0 = gkbVar.w0;
                            m.K0 = gkbVar.x0;
                            if (gkbVar.B0.i()) {
                            }
                        }
                    } catch (Exception unused3) {
                        i = -1;
                    }
                    int i6 = num.intValue() != -1 ? 0 : 90;
                    if (num.intValue() != -1) {
                        if (i > i2) {
                            i6 = dv7.s4;
                        }
                    } else if (i2 > i && i6 != 0) {
                        i6 = 0;
                    }
                    pgb m2 = pgb.m(gkbVar.H1, i6);
                    m2.J0 = gkbVar.w0;
                    m2.K0 = gkbVar.x0;
                    if (gkbVar.B0.i()) {
                        gkbVar.L1 = m2;
                        mib.a(i5, m2);
                        gkbVar.M1 = false;
                        if (glcVar != null) {
                            glcVar.a(new ejb(gjbVar, b3));
                            break;
                        } else {
                            gkbVar.J(1, true);
                            break;
                        }
                    } else {
                        gkbVar.H1 = null;
                        if (gkbVar.B0.l(m2)) {
                            pgb a = pgb.a(gkbVar.B0.getLayout(), gkbVar.B0.getContent());
                            gkbVar.L1 = a;
                            mib.a(i5, a);
                            gkbVar.M1 = false;
                            if (glcVar != null) {
                                glcVar.a(null);
                            }
                        } else if (glcVar != null) {
                            glcVar.a(null);
                        }
                        gkbVar.m0(true);
                        break;
                    }
                }
                break;
            case 18:
                ThemeActivity themeActivity = (ThemeActivity) obj3;
                AtomicReference atomicReference = (AtomicReference) obj2;
                themeActivity.getClass();
                if (!((Boolean) obj).booleanValue()) {
                    bna.q0 = false;
                    bna.x();
                    themeActivity.O0 = true;
                    ((Dialog) atomicReference.get()).dismiss();
                    hf9 hf9Var = themeActivity.b;
                    if (hf9Var != null && hf9Var.H && (L = hf9Var.L(themeActivity.N)) != null) {
                        themeActivity.a.t(L, themeActivity.N);
                        break;
                    }
                }
                break;
            case 19:
                ThemeActivity themeActivity2 = (ThemeActivity) obj3;
                rqb rqbVar = (rqb) obj2;
                themeActivity2.getClass();
                if (((Boolean) obj).booleanValue()) {
                    rqbVar.run();
                    break;
                } else {
                    m41.b0(themeActivity2).I(R.raw.error, kh6.M0(2131754296, null), kh6.M0(2131754297, null)).j();
                    break;
                }
            case 20:
                y0c y0cVar = (y0c) obj3;
                t0c t0cVar = (t0c) obj2;
                Float f3 = (Float) obj;
                y0cVar.getClass();
                t0cVar.i = f3.floatValue();
                s0c s0cVar = y0cVar.a;
                if (s0cVar != null) {
                    s0cVar.C0(f3.floatValue(), t0cVar.a);
                    break;
                }
                break;
            case 21:
                ((VoIPDebugToSend) obj3).lambda$done$0((TL_phone.saveCallDebug) obj2, (TLRPC.InputFile) obj);
                break;
            case 22:
                ozc ozcVar = (ozc) obj3;
                c cVar = (c) obj2;
                String str3 = (String) obj;
                ozcVar.K0.setLoading(false);
                if ("NO_LOCAL_BACKUP".equalsIgnoreCase(str3)) {
                    w1d w1dVar = new w1d();
                    w1dVar.s = cVar.E();
                    ozcVar.presentFragment(w1dVar);
                    break;
                } else if (str3 != null) {
                    m41.b0(ozcVar).f0(str3, false);
                    break;
                } else {
                    ozcVar.presentFragment(new i3d());
                    break;
                }
            case 23:
                w1d w1dVar2 = (w1d) obj3;
                c cVar2 = (c) obj2;
                String str4 = (String) obj;
                w1dVar2.d.setLoading(false);
                if (str4 != null) {
                    m41.b0(w1dVar2).f0(str4, false);
                    break;
                } else {
                    w1dVar2.finishFragment();
                    cVar2.W();
                    break;
                }
            case 24:
                c2d c2dVar = (c2d) obj3;
                e eVar = (e) obj2;
                String str5 = (String) obj;
                if (str5 != null) {
                    m41.b0(c2dVar).f0(str5, false);
                    break;
                } else {
                    c2dVar.finishFragment();
                    if (eVar instanceof ozc) {
                        bm.g3(new m09(eVar, b2), 300L);
                        break;
                    }
                }
                break;
            case 25:
                i3d i3dVar = (i3d) obj3;
                String str6 = (String) obj;
                i3dVar.getClass();
                ((glc) obj2).a(str6);
                if (str6 == null && !i3dVar.r) {
                    if (i3dVar.getParentLayout() != null) {
                        for (e eVar2 : i3dVar.getParentLayout().getFragmentStack()) {
                            if (eVar2 instanceof ozc) {
                                ((ozc) eVar2).W0();
                            }
                        }
                    }
                    i3dVar.finishFragment();
                    break;
                }
                break;
            case 26:
                ((z3d) obj3).d0((TL_wallet.tonConnectSession) obj2, (glc) obj);
                break;
            case 27:
                p6d p6dVar = (p6d) obj3;
                w11 w11Var = (w11) obj;
                ((bm5[]) obj2)[0].finishFragment();
                tt ttVar = p6dVar.f;
                if (ttVar != null) {
                    p6dVar.finishFragment();
                    ttVar.a(w11Var);
                    break;
                } else {
                    v11.u(p6dVar.getParentActivity(), w11Var.c);
                    break;
                }
            default:
                z6d z6dVar = (z6d) obj3;
                z6dVar.getClass();
                bm.f3(new szc(z6dVar, (y6d) obj2, (Bitmap) obj, b2));
                break;
        }
    }
}
