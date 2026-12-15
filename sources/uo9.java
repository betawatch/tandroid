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
import android.text.Editable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import java.util.Calendar;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.VoIPDebugToSend;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ThemeActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uo9 implements zmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ uo9(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01be  */
    @Override // zmc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        gs6 a;
        int i;
        int i2;
        fh9 M;
        byte b = this.a;
        byte b2 = 2;
        byte b3 = 1;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                zo9 zo9Var = (zo9) obj3;
                gs6 gs6Var = (gs6) obj2;
                String str = (String) obj;
                if (!TextUtils.isEmpty(str)) {
                    Editable text = zo9Var.getText();
                    int spanStart = text.getSpanStart(gs6Var);
                    int spanEnd = text.getSpanEnd(gs6Var);
                    if (spanStart >= 0 && spanEnd >= 0 && (a = gs6.a(str, zo9Var.getCurrentTextColor(), bm.M(hoa.S0 + 4))) != null) {
                        boolean z = zo9Var.n2;
                        if (z) {
                            zo9Var.setLocked(false);
                        }
                        SpannableString spannableString = new SpannableString(" ");
                        spannableString.setSpan(a, 0, 1, 33);
                        int max = Math.max(0, Math.min(spanStart, zo9Var.length()));
                        text.replace(max, Math.max(max, Math.min(spanEnd, zo9Var.length())), spannableString);
                        zo9Var.setSelection(Math.min(max + 1, zo9Var.length()));
                        if (z) {
                            zo9Var.setLocked(true);
                            break;
                        }
                    }
                }
                break;
            case 1:
                up9 up9Var = (up9) obj3;
                TL_iv.pageBlockMath pageblockmath = (TL_iv.pageBlockMath) obj2;
                String str2 = (String) obj;
                if (pageblockmath != null) {
                    pageblockmath.source = str2;
                    up9Var.Q.h3.O(false);
                    break;
                } else {
                    TL_iv.pageBlockMath pageblockmath2 = new TL_iv.pageBlockMath();
                    pageblockmath2.source = str2;
                    up9Var.Q.U1(pageblockmath2);
                    break;
                }
            case 2:
                kr9 kr9Var = (kr9) obj3;
                TL_iv.pageBlockMath pageblockmath3 = (TL_iv.pageBlockMath) obj2;
                String str3 = (String) obj;
                kr9Var.getClass();
                if (!TextUtils.equals(str3, pageblockmath3.source)) {
                    yp9 yp9Var = kr9Var.S3;
                    if (yp9Var != null) {
                        yp9Var.d();
                    }
                    pageblockmath3.source = str3;
                    kr9Var.h3.O(false);
                    yp9 yp9Var2 = kr9Var.S3;
                    if (yp9Var2 != null) {
                        yp9Var2.h();
                    }
                    kr9Var.q3.onContentChanged();
                    break;
                }
                break;
            case 3:
                h0a h0aVar = (h0a) obj3;
                fn8 fn8Var = (fn8) obj2;
                SurfaceTexture surfaceTexture = (SurfaceTexture) obj;
                if (fn8Var != null) {
                    fn8Var.a();
                }
                if (surfaceTexture != null) {
                    surfaceTexture.release();
                }
                h0aVar.a();
                break;
            case 4:
                View view = (View) obj3;
                hy4 hy4Var = (hy4) obj2;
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
                bm.i(colorMatrix, eyb.I.o() ? 0.04f : 0.25f);
                bm.h(colorMatrix, eyb.I.o() ? -0.04f : -0.07f);
                Bitmap l = bm.l(bitmap, colorMatrix);
                l.setHasAlpha(false);
                ColorMatrix colorMatrix2 = new ColorMatrix();
                colorMatrix2.setSaturation(eyb.I.o() ? 2.0f : 3.0f);
                bm.h(colorMatrix2, eyb.I.o() ? -0.2f : -0.07f);
                Bitmap l2 = bm.l(bitmap, colorMatrix2);
                l2.setHasAlpha(false);
                bitmap.recycle();
                hy4Var.a(l, l2);
                break;
            case 5:
                h7a h7aVar = (h7a) obj3;
                View view2 = (View) obj2;
                Bitmap bitmap2 = (Bitmap) obj;
                if (view2 != null) {
                    view2.setVisibility(0);
                }
                h7aVar.f = bitmap2;
                Paint paint = new Paint(1);
                h7aVar.n = paint;
                Bitmap bitmap3 = h7aVar.f;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap3, tileMode, tileMode);
                h7aVar.h = bitmapShader;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix3 = new ColorMatrix();
                bm.i(colorMatrix3, eyb.I.o() ? 0.05f : 0.25f);
                bm.h(colorMatrix3, eyb.I.o() ? -0.02f : -0.04f);
                h7aVar.n.setColorFilter(new ColorMatrixColorFilter(colorMatrix3));
                h7aVar.r = new Matrix();
                break;
            case 6:
                zda zdaVar = (zda) obj3;
                TLRPC.User user = (TLRPC.User) obj2;
                long j5 = zdaVar.Q1;
                Runnable runnable = zdaVar.X1;
                if (runnable != null) {
                    runnable.run();
                }
                zdaVar.dismiss();
                sv7.f(glc.t0).k(sv7.V2, new Object[0]);
                bm.g3(new ty8(user, b3), 250L);
                mj7.s1(zdaVar.P1).a4.edit().putBoolean("show_gift_for_" + j5, true).putBoolean(Calendar.getInstance().get(1) + "show_gift_for_" + j5, true).apply();
                break;
            case 7:
                pga pgaVar = (pga) obj2;
                pgaVar.S = ((Long) obj).longValue();
                ((rga) obj3).q0(pgaVar);
                break;
            case 8:
                ((ala) obj3).i0((TLRPC.TL_attachMenuBot) obj2);
                break;
            case 9:
                ((rsa) obj3).B0((TL_stories.StoryItem) obj2, (wfb) obj);
                break;
            case 10:
                mj7 mj7Var = (mj7) obj3;
                o06 o06Var = (o06) obj2;
                e S = LaunchActivity.S();
                if (((Boolean) obj).booleanValue()) {
                    mj7Var.T4(true);
                    if (S != null) {
                        m41.b0(S).P(R.raw.chats_infotip, bm.G2(bm.Q2(ii6.M0(2131745208, null), -1, 2, new i19(S, (byte) 7), null), true)).k(true);
                    }
                    o06Var.a(Boolean.TRUE);
                    break;
                } else if (S != null) {
                    m41.b0(S).I(R.raw.error, ii6.M0(2131754296, null), ii6.M0(2131754297, null)).j();
                    break;
                }
                break;
            case 11:
                ((t4b) obj3).I1((de) obj2, (TL_stars.SavedStarGift) obj);
                break;
            case 12:
                t4b t4bVar = (t4b) obj3;
                String str4 = (String) obj2;
                TL_stars.starGiftUpgradePreview stargiftupgradepreview = (TL_stars.starGiftUpgradePreview) obj;
                p4b p4bVar = t4bVar.W1;
                ec[] ecVarArr = t4bVar.n2;
                o61 o61Var = t4bVar.b2;
                if (stargiftupgradepreview != null) {
                    p4bVar.setPreviewingAttributes(stargiftupgradepreview.sample_attributes);
                    t4bVar.w2(1, false, null);
                    p4bVar.i(1, ii6.M0(2131750085, null), ii6.a0(null, null, 2131750086, str4), null);
                    ecVarArr[0].setText(ii6.M0(2131749803, null));
                    ecVarArr[1].setText(ii6.M0(2131749800, null));
                    ecVarArr[2].setText(ii6.M0(2131749797, null));
                    t4bVar.p2.setVisibility(8);
                    t4bVar.o2.setVisibility(8);
                    o61Var.setFilled(true);
                    o61Var.i(ii6.M0(2131747473, null), false, true);
                    o61Var.g(null, false);
                    o61Var.setOnClickListener(new z0b(t4bVar, (byte) 20));
                    t4bVar.show();
                    break;
                }
                break;
            case 13:
                ((p3b) obj2).a((TL_stars.StarGift) obj, true);
                ((r3b) obj3).e(true);
                break;
            case 14:
                r3b r3bVar = (r3b) obj3;
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj2;
                Boolean bool = (Boolean) obj;
                for (p3b p3bVar : r3bVar.n) {
                    if (p3bVar != null) {
                        TL_stars.StarGift starGift2 = p3bVar.r;
                        if (starGift2 == null) {
                            starGift2 = null;
                        }
                        if (starGift2 == starGift && p3bVar.n) {
                            if (bool.booleanValue()) {
                                p3bVar.c(false);
                            } else {
                                p3bVar.a(null, true);
                                r3bVar.e(true);
                            }
                        }
                    }
                }
                break;
            case 15:
                x3b x3bVar = (x3b) obj3;
                jk jkVar = (jk) obj2;
                TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift = (TLRPC.TL_payments_paymentFormStarGift) obj;
                u11 u11Var = x3bVar.o;
                if (u11Var != null && jkVar == x3bVar.t) {
                    u11Var.c(false);
                }
                x3bVar.s.remove(jkVar);
                if (tL_payments_paymentFormStarGift != null) {
                    x3bVar.r.put(jkVar, new v3b(jkVar, tL_payments_paymentFormStarGift));
                    x3bVar.a(true);
                    break;
                }
                break;
            case 16:
                ((smc) obj3).a((ik) obj, new afa((gda[]) obj2, (byte) 29));
                break;
            case 17:
                vjb vjbVar = (vjb) obj3;
                ((t06) obj2).v();
                vjbVar.h(true);
                bkb bkbVar = vjbVar.a0;
                hkb hkbVar = bkbVar.N1;
                if (hkbVar != null) {
                    hkbVar.a(new HashSet(bkbVar.q1));
                    break;
                }
                break;
            case 18:
                vjb vjbVar2 = (vjb) obj3;
                vjbVar2.a0.w1 = true;
                ((r43[]) obj2)[0].dismiss();
                vjbVar2.h(true);
                break;
            case 19:
                xkb xkbVar = (xkb) obj3;
                zmc zmcVar = (zmc) obj2;
                Integer num = (Integer) obj;
                xlb xlbVar = xkbVar.a;
                boolean q0 = xlbVar.q0();
                int i3 = xlbVar.c;
                if (q0) {
                    try {
                        xlbVar.n.performHapticFeedback(3, 1);
                    } catch (Exception unused) {
                    }
                }
                xlbVar.Q1 = false;
                ud1 ud1Var = xlbVar.D0;
                if (ud1Var != null) {
                    ud1Var.h(false);
                }
                if (xlbVar.H1 != null) {
                    try {
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inJustDecodeBounds = true;
                        BitmapFactory.decodeFile(xlbVar.H1.getAbsolutePath(), options);
                        i = options.outWidth;
                        try {
                            i2 = options.outHeight;
                        } catch (Exception unused2) {
                            i2 = -1;
                            if (num.intValue() != -1) {
                            }
                            if (num.intValue() != -1) {
                            }
                            gib m = gib.m(xlbVar.H1, r5);
                            m.J0 = xlbVar.w0;
                            m.K0 = xlbVar.x0;
                            if (xlbVar.B0.i()) {
                            }
                        }
                    } catch (Exception unused3) {
                        i = -1;
                    }
                    int i4 = num.intValue() != -1 ? 0 : 90;
                    if (num.intValue() != -1) {
                        if (i > i2) {
                            i4 = sv7.s4;
                        }
                    } else if (i2 > i && i4 != 0) {
                        i4 = 0;
                    }
                    gib m2 = gib.m(xlbVar.H1, i4);
                    m2.J0 = xlbVar.w0;
                    m2.K0 = xlbVar.x0;
                    if (xlbVar.B0.i()) {
                        xlbVar.L1 = m2;
                        dkb.a(i3, m2);
                        xlbVar.M1 = false;
                        if (zmcVar != null) {
                            zmcVar.a(new vkb(xkbVar, b2));
                            break;
                        } else {
                            xlbVar.J(1, true);
                            break;
                        }
                    } else {
                        xlbVar.H1 = null;
                        if (xlbVar.B0.l(m2)) {
                            gib a2 = gib.a(xlbVar.B0.getLayout(), xlbVar.B0.getContent());
                            xlbVar.L1 = a2;
                            dkb.a(i3, a2);
                            xlbVar.M1 = false;
                            if (zmcVar != null) {
                                zmcVar.a(null);
                            }
                        } else if (zmcVar != null) {
                            zmcVar.a(null);
                        }
                        xlbVar.m0(true);
                        break;
                    }
                }
                break;
            case 20:
                ThemeActivity themeActivity = (ThemeActivity) obj3;
                AtomicReference atomicReference = (AtomicReference) obj2;
                themeActivity.getClass();
                if (!((Boolean) obj).booleanValue()) {
                    hoa.q0 = false;
                    hoa.x();
                    themeActivity.S0 = true;
                    ((Dialog) atomicReference.get()).dismiss();
                    eg9 eg9Var = themeActivity.b;
                    if (eg9Var != null && eg9Var.H && (M = eg9Var.M(themeActivity.N)) != null) {
                        themeActivity.a.t(M, themeActivity.N);
                        break;
                    }
                }
                break;
            case 21:
                ThemeActivity themeActivity2 = (ThemeActivity) obj3;
                apb apbVar = (apb) obj2;
                themeActivity2.getClass();
                if (((Boolean) obj).booleanValue()) {
                    apbVar.run();
                    break;
                } else {
                    m41.b0(themeActivity2).I(R.raw.error, ii6.M0(2131754296, null), ii6.M0(2131754297, null)).j();
                    break;
                }
            case 22:
                u2c u2cVar = (u2c) obj3;
                p2c p2cVar = (p2c) obj2;
                Float f2 = (Float) obj;
                u2cVar.getClass();
                p2cVar.i = f2.floatValue();
                o2c o2cVar = u2cVar.a;
                if (o2cVar != null) {
                    o2cVar.I(f2.floatValue(), p2cVar.a);
                    break;
                }
                break;
            case 23:
                ((VoIPDebugToSend) obj3).lambda$done$0((TL_phone.saveCallDebug) obj2, (TLRPC.InputFile) obj);
                break;
            case 24:
                k1d k1dVar = (k1d) obj3;
                c cVar = (c) obj2;
                String str5 = (String) obj;
                k1dVar.K0.setLoading(false);
                if ("NO_LOCAL_BACKUP".equalsIgnoreCase(str5)) {
                    t3d t3dVar = new t3d();
                    t3dVar.s = cVar.E();
                    k1dVar.presentFragment(t3dVar);
                    break;
                } else if (str5 != null) {
                    m41.b0(k1dVar).f0(str5, false);
                    break;
                } else {
                    k1dVar.presentFragment(new d5d());
                    break;
                }
            case 25:
                t3d t3dVar2 = (t3d) obj3;
                c cVar2 = (c) obj2;
                String str6 = (String) obj;
                t3dVar2.d.setLoading(false);
                if (str6 != null) {
                    m41.b0(t3dVar2).f0(str6, false);
                    break;
                } else {
                    t3dVar2.finishFragment();
                    cVar2.W();
                    break;
                }
            case 26:
                z3d z3dVar = (z3d) obj3;
                e eVar = (e) obj2;
                String str7 = (String) obj;
                if (str7 != null) {
                    m41.b0(z3dVar).f0(str7, false);
                    break;
                } else {
                    z3dVar.finishFragment();
                    if (eVar instanceof k1d) {
                        bm.g3(new i19(eVar, (byte) 10), 300L);
                        break;
                    }
                }
                break;
            case 27:
                d5d d5dVar = (d5d) obj3;
                String str8 = (String) obj;
                d5dVar.getClass();
                ((zmc) obj2).a(str8);
                if (str8 == null && !d5dVar.r) {
                    if (d5dVar.getParentLayout() != null) {
                        for (e eVar2 : d5dVar.getParentLayout().getFragmentStack()) {
                            if (eVar2 instanceof k1d) {
                                ((k1d) eVar2).X0();
                            }
                        }
                    }
                    d5dVar.finishFragment();
                    break;
                }
                break;
            case 28:
                ((u5d) obj3).e0((TL_wallet.tonConnectSession) obj2, (zmc) obj);
                break;
            default:
                m8d m8dVar = (m8d) obj3;
                w11 w11Var = (w11) obj;
                ((ym5[]) obj2)[0].finishFragment();
                ut utVar = m8dVar.f;
                if (utVar != null) {
                    m8dVar.finishFragment();
                    utVar.a(w11Var);
                    break;
                } else {
                    v11.u(m8dVar.getParentActivity(), w11Var.c);
                    break;
                }
        }
    }
}
