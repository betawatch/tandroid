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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class to9 implements xmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ to9(Object obj, Object obj2, byte b) {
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
    @Override // xmc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        fs6 a;
        int i;
        int i2;
        eh9 M;
        byte b = this.a;
        byte b2 = 2;
        byte b3 = 1;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                yo9 yo9Var = (yo9) obj3;
                fs6 fs6Var = (fs6) obj2;
                String str = (String) obj;
                if (!TextUtils.isEmpty(str)) {
                    Editable text = yo9Var.getText();
                    int spanStart = text.getSpanStart(fs6Var);
                    int spanEnd = text.getSpanEnd(fs6Var);
                    if (spanStart >= 0 && spanEnd >= 0 && (a = fs6.a(str, yo9Var.getCurrentTextColor(), bm.M(goa.S0 + 4))) != null) {
                        boolean z = yo9Var.n2;
                        if (z) {
                            yo9Var.setLocked(false);
                        }
                        SpannableString spannableString = new SpannableString(" ");
                        spannableString.setSpan(a, 0, 1, 33);
                        int max = Math.max(0, Math.min(spanStart, yo9Var.length()));
                        text.replace(max, Math.max(max, Math.min(spanEnd, yo9Var.length())), spannableString);
                        yo9Var.setSelection(Math.min(max + 1, yo9Var.length()));
                        if (z) {
                            yo9Var.setLocked(true);
                            break;
                        }
                    }
                }
                break;
            case 1:
                tp9 tp9Var = (tp9) obj3;
                TL_iv.pageBlockMath pageblockmath = (TL_iv.pageBlockMath) obj2;
                String str2 = (String) obj;
                if (pageblockmath != null) {
                    pageblockmath.source = str2;
                    tp9Var.Q.h3.O(false);
                    break;
                } else {
                    TL_iv.pageBlockMath pageblockmath2 = new TL_iv.pageBlockMath();
                    pageblockmath2.source = str2;
                    tp9Var.Q.U1(pageblockmath2);
                    break;
                }
            case 2:
                jr9 jr9Var = (jr9) obj3;
                TL_iv.pageBlockMath pageblockmath3 = (TL_iv.pageBlockMath) obj2;
                String str3 = (String) obj;
                jr9Var.getClass();
                if (!TextUtils.equals(str3, pageblockmath3.source)) {
                    xp9 xp9Var = jr9Var.S3;
                    if (xp9Var != null) {
                        xp9Var.d();
                    }
                    pageblockmath3.source = str3;
                    jr9Var.h3.O(false);
                    xp9 xp9Var2 = jr9Var.S3;
                    if (xp9Var2 != null) {
                        xp9Var2.h();
                    }
                    jr9Var.q3.onContentChanged();
                    break;
                }
                break;
            case 3:
                g0a g0aVar = (g0a) obj3;
                en8 en8Var = (en8) obj2;
                SurfaceTexture surfaceTexture = (SurfaceTexture) obj;
                if (en8Var != null) {
                    en8Var.a();
                }
                if (surfaceTexture != null) {
                    surfaceTexture.release();
                }
                g0aVar.a();
                break;
            case 4:
                View view = (View) obj3;
                gy4 gy4Var = (gy4) obj2;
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
                bm.i(colorMatrix, cyb.I.o() ? 0.04f : 0.25f);
                bm.h(colorMatrix, cyb.I.o() ? -0.04f : -0.07f);
                Bitmap l = bm.l(bitmap, colorMatrix);
                l.setHasAlpha(false);
                ColorMatrix colorMatrix2 = new ColorMatrix();
                colorMatrix2.setSaturation(cyb.I.o() ? 2.0f : 3.0f);
                bm.h(colorMatrix2, cyb.I.o() ? -0.2f : -0.07f);
                Bitmap l2 = bm.l(bitmap, colorMatrix2);
                l2.setHasAlpha(false);
                bitmap.recycle();
                gy4Var.a(l, l2);
                break;
            case 5:
                g7a g7aVar = (g7a) obj3;
                View view2 = (View) obj2;
                Bitmap bitmap2 = (Bitmap) obj;
                if (view2 != null) {
                    view2.setVisibility(0);
                }
                g7aVar.f = bitmap2;
                Paint paint = new Paint(1);
                g7aVar.n = paint;
                Bitmap bitmap3 = g7aVar.f;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap3, tileMode, tileMode);
                g7aVar.h = bitmapShader;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix3 = new ColorMatrix();
                bm.i(colorMatrix3, cyb.I.o() ? 0.05f : 0.25f);
                bm.h(colorMatrix3, cyb.I.o() ? -0.02f : -0.04f);
                g7aVar.n.setColorFilter(new ColorMatrixColorFilter(colorMatrix3));
                g7aVar.r = new Matrix();
                break;
            case 6:
                yda ydaVar = (yda) obj3;
                TLRPC.User user = (TLRPC.User) obj2;
                long j5 = ydaVar.Q1;
                Runnable runnable = ydaVar.X1;
                if (runnable != null) {
                    runnable.run();
                }
                ydaVar.dismiss();
                rv7.f(dlc.t0).k(rv7.V2, new Object[0]);
                bm.g3(new sy8(user, b3), 250L);
                lj7.s1(ydaVar.P1).a4.edit().putBoolean("show_gift_for_" + j5, true).putBoolean(Calendar.getInstance().get(1) + "show_gift_for_" + j5, true).apply();
                break;
            case 7:
                oga ogaVar = (oga) obj2;
                ogaVar.S = ((Long) obj).longValue();
                ((qga) obj3).q0(ogaVar);
                break;
            case 8:
                ((zka) obj3).i0((TLRPC.TL_attachMenuBot) obj2);
                break;
            case 9:
                ((qsa) obj3).B0((TL_stories.StoryItem) obj2, (vfb) obj);
                break;
            case 10:
                lj7 lj7Var = (lj7) obj3;
                n06 n06Var = (n06) obj2;
                e S = LaunchActivity.S();
                if (((Boolean) obj).booleanValue()) {
                    lj7Var.T4(true);
                    if (S != null) {
                        m41.b0(S).P(R.raw.chats_infotip, bm.G2(bm.Q2(hi6.M0(2131745208, null), -1, 2, new h19(S, (byte) 7), null), true)).k(true);
                    }
                    n06Var.a(Boolean.TRUE);
                    break;
                } else if (S != null) {
                    m41.b0(S).I(R.raw.error, hi6.M0(2131754296, null), hi6.M0(2131754297, null)).j();
                    break;
                }
                break;
            case 11:
                ((s4b) obj3).I1((de) obj2, (TL_stars.SavedStarGift) obj);
                break;
            case 12:
                s4b s4bVar = (s4b) obj3;
                String str4 = (String) obj2;
                TL_stars.starGiftUpgradePreview stargiftupgradepreview = (TL_stars.starGiftUpgradePreview) obj;
                o4b o4bVar = s4bVar.W1;
                ec[] ecVarArr = s4bVar.n2;
                o61 o61Var = s4bVar.b2;
                if (stargiftupgradepreview != null) {
                    o4bVar.setPreviewingAttributes(stargiftupgradepreview.sample_attributes);
                    s4bVar.w2(1, false, null);
                    o4bVar.i(1, hi6.M0(2131750085, null), hi6.a0(null, null, 2131750086, str4), null);
                    ecVarArr[0].setText(hi6.M0(2131749803, null));
                    ecVarArr[1].setText(hi6.M0(2131749800, null));
                    ecVarArr[2].setText(hi6.M0(2131749797, null));
                    s4bVar.p2.setVisibility(8);
                    s4bVar.o2.setVisibility(8);
                    o61Var.setFilled(true);
                    o61Var.i(hi6.M0(2131747473, null), false, true);
                    o61Var.g(null, false);
                    o61Var.setOnClickListener(new y0b(s4bVar, (byte) 20));
                    s4bVar.show();
                    break;
                }
                break;
            case 13:
                ((o3b) obj2).a((TL_stars.StarGift) obj, true);
                ((q3b) obj3).e(true);
                break;
            case 14:
                q3b q3bVar = (q3b) obj3;
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj2;
                Boolean bool = (Boolean) obj;
                for (o3b o3bVar : q3bVar.n) {
                    if (o3bVar != null) {
                        TL_stars.StarGift starGift2 = o3bVar.r;
                        if (starGift2 == null) {
                            starGift2 = null;
                        }
                        if (starGift2 == starGift && o3bVar.n) {
                            if (bool.booleanValue()) {
                                o3bVar.c(false);
                            } else {
                                o3bVar.a(null, true);
                                q3bVar.e(true);
                            }
                        }
                    }
                }
                break;
            case 15:
                w3b w3bVar = (w3b) obj3;
                jk jkVar = (jk) obj2;
                TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift = (TLRPC.TL_payments_paymentFormStarGift) obj;
                u11 u11Var = w3bVar.o;
                if (u11Var != null && jkVar == w3bVar.t) {
                    u11Var.c(false);
                }
                w3bVar.s.remove(jkVar);
                if (tL_payments_paymentFormStarGift != null) {
                    w3bVar.r.put(jkVar, new u3b(jkVar, tL_payments_paymentFormStarGift));
                    w3bVar.a(true);
                    break;
                }
                break;
            case 16:
                ((qmc) obj3).a((ik) obj, new zea((fda[]) obj2, (byte) 29));
                break;
            case 17:
                sjb sjbVar = (sjb) obj3;
                ((s06) obj2).v();
                sjbVar.h(true);
                yjb yjbVar = sjbVar.a0;
                ekb ekbVar = yjbVar.N1;
                if (ekbVar != null) {
                    ekbVar.a(new HashSet(yjbVar.q1));
                    break;
                }
                break;
            case 18:
                sjb sjbVar2 = (sjb) obj3;
                sjbVar2.a0.w1 = true;
                ((r43[]) obj2)[0].dismiss();
                sjbVar2.h(true);
                break;
            case 19:
                ukb ukbVar = (ukb) obj3;
                xmc xmcVar = (xmc) obj2;
                Integer num = (Integer) obj;
                ulb ulbVar = ukbVar.a;
                boolean q0 = ulbVar.q0();
                int i3 = ulbVar.c;
                if (q0) {
                    try {
                        ulbVar.n.performHapticFeedback(3, 1);
                    } catch (Exception unused) {
                    }
                }
                ulbVar.Q1 = false;
                ud1 ud1Var = ulbVar.D0;
                if (ud1Var != null) {
                    ud1Var.h(false);
                }
                if (ulbVar.H1 != null) {
                    try {
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inJustDecodeBounds = true;
                        BitmapFactory.decodeFile(ulbVar.H1.getAbsolutePath(), options);
                        i = options.outWidth;
                        try {
                            i2 = options.outHeight;
                        } catch (Exception unused2) {
                            i2 = -1;
                            if (num.intValue() != -1) {
                            }
                            if (num.intValue() != -1) {
                            }
                            dib m = dib.m(ulbVar.H1, r5);
                            m.J0 = ulbVar.w0;
                            m.K0 = ulbVar.x0;
                            if (ulbVar.B0.i()) {
                            }
                        }
                    } catch (Exception unused3) {
                        i = -1;
                    }
                    int i4 = num.intValue() != -1 ? 0 : 90;
                    if (num.intValue() != -1) {
                        if (i > i2) {
                            i4 = rv7.s4;
                        }
                    } else if (i2 > i && i4 != 0) {
                        i4 = 0;
                    }
                    dib m2 = dib.m(ulbVar.H1, i4);
                    m2.J0 = ulbVar.w0;
                    m2.K0 = ulbVar.x0;
                    if (ulbVar.B0.i()) {
                        ulbVar.L1 = m2;
                        akb.a(i3, m2);
                        ulbVar.M1 = false;
                        if (xmcVar != null) {
                            xmcVar.a(new skb(ukbVar, b2));
                            break;
                        } else {
                            ulbVar.J(1, true);
                            break;
                        }
                    } else {
                        ulbVar.H1 = null;
                        if (ulbVar.B0.l(m2)) {
                            dib a2 = dib.a(ulbVar.B0.getLayout(), ulbVar.B0.getContent());
                            ulbVar.L1 = a2;
                            akb.a(i3, a2);
                            ulbVar.M1 = false;
                            if (xmcVar != null) {
                                xmcVar.a(null);
                            }
                        } else if (xmcVar != null) {
                            xmcVar.a(null);
                        }
                        ulbVar.m0(true);
                        break;
                    }
                }
                break;
            case 20:
                ThemeActivity themeActivity = (ThemeActivity) obj3;
                AtomicReference atomicReference = (AtomicReference) obj2;
                themeActivity.getClass();
                if (!((Boolean) obj).booleanValue()) {
                    goa.q0 = false;
                    goa.x();
                    themeActivity.S0 = true;
                    ((Dialog) atomicReference.get()).dismiss();
                    dg9 dg9Var = themeActivity.b;
                    if (dg9Var != null && dg9Var.H && (M = dg9Var.M(themeActivity.N)) != null) {
                        themeActivity.a.t(M, themeActivity.N);
                        break;
                    }
                }
                break;
            case 21:
                ThemeActivity themeActivity2 = (ThemeActivity) obj3;
                gsb gsbVar = (gsb) obj2;
                themeActivity2.getClass();
                if (((Boolean) obj).booleanValue()) {
                    gsbVar.run();
                    break;
                } else {
                    m41.b0(themeActivity2).I(R.raw.error, hi6.M0(2131754296, null), hi6.M0(2131754297, null)).j();
                    break;
                }
            case 22:
                s2c s2cVar = (s2c) obj3;
                n2c n2cVar = (n2c) obj2;
                Float f2 = (Float) obj;
                s2cVar.getClass();
                n2cVar.i = f2.floatValue();
                m2c m2cVar = s2cVar.a;
                if (m2cVar != null) {
                    m2cVar.I(f2.floatValue(), n2cVar.a);
                    break;
                }
                break;
            case 23:
                ((VoIPDebugToSend) obj3).lambda$done$0((TL_phone.saveCallDebug) obj2, (TLRPC.InputFile) obj);
                break;
            case 24:
                i1d i1dVar = (i1d) obj3;
                c cVar = (c) obj2;
                String str5 = (String) obj;
                i1dVar.K0.setLoading(false);
                if ("NO_LOCAL_BACKUP".equalsIgnoreCase(str5)) {
                    r3d r3dVar = new r3d();
                    r3dVar.s = cVar.E();
                    i1dVar.presentFragment(r3dVar);
                    break;
                } else if (str5 != null) {
                    m41.b0(i1dVar).f0(str5, false);
                    break;
                } else {
                    i1dVar.presentFragment(new b5d());
                    break;
                }
            case 25:
                r3d r3dVar2 = (r3d) obj3;
                c cVar2 = (c) obj2;
                String str6 = (String) obj;
                r3dVar2.d.setLoading(false);
                if (str6 != null) {
                    m41.b0(r3dVar2).f0(str6, false);
                    break;
                } else {
                    r3dVar2.finishFragment();
                    cVar2.W();
                    break;
                }
            case 26:
                x3d x3dVar = (x3d) obj3;
                e eVar = (e) obj2;
                String str7 = (String) obj;
                if (str7 != null) {
                    m41.b0(x3dVar).f0(str7, false);
                    break;
                } else {
                    x3dVar.finishFragment();
                    if (eVar instanceof i1d) {
                        bm.g3(new h19(eVar, (byte) 10), 300L);
                        break;
                    }
                }
                break;
            case 27:
                b5d b5dVar = (b5d) obj3;
                String str8 = (String) obj;
                b5dVar.getClass();
                ((xmc) obj2).a(str8);
                if (str8 == null && !b5dVar.r) {
                    if (b5dVar.getParentLayout() != null) {
                        for (e eVar2 : b5dVar.getParentLayout().getFragmentStack()) {
                            if (eVar2 instanceof i1d) {
                                ((i1d) eVar2).X0();
                            }
                        }
                    }
                    b5dVar.finishFragment();
                    break;
                }
                break;
            case 28:
                ((s5d) obj3).e0((TL_wallet.tonConnectSession) obj2, (xmc) obj);
                break;
            default:
                j8d j8dVar = (j8d) obj3;
                w11 w11Var = (w11) obj;
                ((xm5[]) obj2)[0].finishFragment();
                ut utVar = j8dVar.f;
                if (utVar != null) {
                    j8dVar.finishFragment();
                    utVar.a(w11Var);
                    break;
                } else {
                    v11.u(j8dVar.getParentActivity(), w11Var.c);
                    break;
                }
        }
    }
}
