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
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tlgen.TLMethod_phone_saveCallDebug;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ThemeActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class ut9 implements cxc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ut9(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0118  */
    @Override // cxc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        yy6 a;
        int i;
        int i2;
        vo9 N;
        byte b = this.a;
        byte b2 = 2;
        char c = 1;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                ef efVar = (ef) obj2;
                Boolean bool = (Boolean) obj;
                ((yt9) obj3).Z1 = bool.booleanValue();
                if (bool.booleanValue()) {
                    efVar.r(400L);
                    break;
                } else {
                    efVar.dismiss();
                    break;
                }
            case 1:
                ((zo0) obj3).a((HashSet) obj2);
                break;
            case 2:
                pw9 pw9Var = (pw9) obj3;
                Object obj4 = (yy6) obj2;
                String str = (String) obj;
                if (!TextUtils.isEmpty(str)) {
                    Editable text = pw9Var.getText();
                    int spanStart = text.getSpanStart(obj4);
                    int spanEnd = text.getSpanEnd(obj4);
                    if (spanStart >= 0 && spanEnd >= 0 && (a = yy6.a(str, pw9Var.getCurrentTextColor(), cn.M(xwa.S0 + 4))) != null) {
                        boolean z = pw9Var.q2;
                        if (z) {
                            pw9Var.setLocked(false);
                        }
                        SpannableString spannableString = new SpannableString(" ");
                        spannableString.setSpan(a, 0, 1, 33);
                        int max = Math.max(0, Math.min(spanStart, pw9Var.length()));
                        text.replace(max, Math.max(max, Math.min(spanEnd, pw9Var.length())), spannableString);
                        pw9Var.setSelection(Math.min(max + 1, pw9Var.length()));
                        if (z) {
                            pw9Var.setLocked(true);
                            break;
                        }
                    }
                }
                break;
            case 3:
                kx9 kx9Var = (kx9) obj3;
                TL_iv.pageBlockMath pageblockmath = (TL_iv.pageBlockMath) obj2;
                String str2 = (String) obj;
                if (pageblockmath != null) {
                    pageblockmath.source = str2;
                    kx9Var.T.j3.O(false);
                    break;
                } else {
                    TL_iv.pageBlockMath pageblockmath2 = new TL_iv.pageBlockMath();
                    pageblockmath2.source = str2;
                    kx9Var.T.W1(pageblockmath2);
                    break;
                }
            case 4:
                az9 az9Var = (az9) obj3;
                TL_iv.pageBlockMath pageblockmath3 = (TL_iv.pageBlockMath) obj2;
                String str3 = (String) obj;
                az9Var.getClass();
                if (!TextUtils.equals(str3, pageblockmath3.source)) {
                    ox9 ox9Var = az9Var.U3;
                    if (ox9Var != null) {
                        ox9Var.d();
                    }
                    pageblockmath3.source = str3;
                    az9Var.j3.O(false);
                    ox9 ox9Var2 = az9Var.U3;
                    if (ox9Var2 != null) {
                        ox9Var2.h();
                    }
                    az9Var.s3.onContentChanged();
                    break;
                }
                break;
            case 5:
                j8a j8aVar = (j8a) obj3;
                ju8 ju8Var = (ju8) obj2;
                SurfaceTexture surfaceTexture = (SurfaceTexture) obj;
                if (ju8Var != null) {
                    ju8Var.a();
                }
                if (surfaceTexture != null) {
                    surfaceTexture.release();
                }
                j8aVar.b();
                break;
            case 6:
                View view = (View) obj3;
                m35 m35Var = (m35) obj2;
                Bitmap bitmap = (Bitmap) obj;
                if (view.getWidth() > 0 && view.getHeight() > 0) {
                    int[] iArr = new int[2];
                    view.getLocationOnScreen(iArr);
                    float f = iArr[0];
                    Point point = cn.q;
                    int j = Utilities.j((int) ((f / point.x) * bitmap.getWidth()), bitmap.getWidth(), 0);
                    int j2 = Utilities.j((int) ((iArr[1] / ((point.y + cn.m) + cn.n)) * bitmap.getHeight()), bitmap.getHeight(), 0);
                    int j3 = Utilities.j((int) ((view.getWidth() / point.x) * bitmap.getWidth()), bitmap.getWidth() - j, 0);
                    int j4 = Utilities.j((int) ((view.getHeight() / ((point.y + cn.m) + cn.n)) * bitmap.getHeight()), bitmap.getHeight() - j2, 0);
                    if ((j != 0 || j2 != 0 || j3 != bitmap.getWidth() || j4 != bitmap.getHeight()) && j3 > 0 && j4 > 0) {
                        bitmap = Bitmap.createBitmap(bitmap, j, j2, j3, j4);
                    }
                }
                ColorMatrix colorMatrix = new ColorMatrix();
                cn.i(colorMatrix, d7c.I.o() ? 0.04f : 0.25f);
                cn.h(colorMatrix, d7c.I.o() ? -0.04f : -0.07f);
                Bitmap l = cn.l(bitmap, colorMatrix);
                l.setHasAlpha(false);
                ColorMatrix colorMatrix2 = new ColorMatrix();
                colorMatrix2.setSaturation(d7c.I.o() ? 2.0f : 3.0f);
                cn.h(colorMatrix2, d7c.I.o() ? -0.2f : -0.07f);
                Bitmap l2 = cn.l(bitmap, colorMatrix2);
                l2.setHasAlpha(false);
                bitmap.recycle();
                m35Var.a(l, l2);
                break;
            case 7:
                qfa qfaVar = (qfa) obj3;
                View view2 = (View) obj2;
                Bitmap bitmap2 = (Bitmap) obj;
                if (view2 != null) {
                    view2.setVisibility(0);
                }
                qfaVar.f = bitmap2;
                Paint paint = new Paint(1);
                qfaVar.n = paint;
                Bitmap bitmap3 = qfaVar.f;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap3, tileMode, tileMode);
                qfaVar.h = bitmapShader;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix3 = new ColorMatrix();
                cn.i(colorMatrix3, d7c.I.o() ? 0.05f : 0.25f);
                cn.h(colorMatrix3, d7c.I.o() ? -0.02f : -0.04f);
                qfaVar.n.setColorFilter(new ColorMatrixColorFilter(colorMatrix3));
                qfaVar.r = new Matrix();
                break;
            case 8:
                nma nmaVar = (nma) obj3;
                TLRPC.User user = (TLRPC.User) obj2;
                long j5 = nmaVar.T1;
                Runnable runnable = nmaVar.a2;
                if (runnable != null) {
                    runnable.run();
                }
                nmaVar.dismiss();
                v28.f(yuc.w0).k(v28.V2, new Object[0]);
                cn.h3(new d69(user, c == true ? 1 : 0), 250L);
                cq7.w1(nmaVar.S1).d4.edit().putBoolean("show_gift_for_" + j5, true).putBoolean(Calendar.getInstance().get(1) + "show_gift_for_" + j5, true).apply();
                break;
            case 9:
                cpa cpaVar = (cpa) obj2;
                cpaVar.S = ((Long) obj).longValue();
                ((epa) obj3).q0(cpaVar);
                break;
            case 10:
                ((rta) obj3).o0((TLRPC.TL_attachMenuBot) obj2);
                break;
            case 11:
                ((a1b) obj3).D0((TL_stories.StoryItem) obj2, (oob) obj);
                break;
            case 12:
                cq7 cq7Var = (cq7) obj3;
                y66 y66Var = (y66) obj2;
                e T = LaunchActivity.T();
                if (((Boolean) obj).booleanValue()) {
                    cq7Var.Y4(true);
                    if (T != null) {
                        b61.b0(T).P(R.raw.chats_infotip, cn.H2(cn.R2(uo6.M0(2131745130, null), -1, 2, new p89(T, (byte) 7), null), true)).k(true);
                    }
                    y66Var.a(Boolean.TRUE);
                    break;
                } else if (T != null) {
                    b61.b0(T).I(R.raw.error, uo6.M0(2131754296, null), uo6.M0(2131754297, null)).j();
                    break;
                }
                break;
            case 13:
                Runnable runnable2 = (Runnable) obj3;
                e eVar = (e) obj2;
                String str4 = (String) obj;
                if ("ok".equals(str4)) {
                    runnable2.run();
                    break;
                } else if ("strong_primary".equals(str4)) {
                    runnable2.run();
                    el.r0(eVar, uo6.M0(2131744862, null), uo6.M0(2131744858, null), null);
                    break;
                } else {
                    e3b.m0(eVar, runnable2, false);
                    break;
                }
            case 14:
                ((ndb) obj3).L1((ef) obj2, (TL_stars.SavedStarGift) obj);
                break;
            case 15:
                ndb ndbVar = (ndb) obj3;
                String str5 = (String) obj2;
                TL_stars.starGiftUpgradePreview stargiftupgradepreview = (TL_stars.starGiftUpgradePreview) obj;
                jdb jdbVar = ndbVar.Z1;
                ec[] ecVarArr = ndbVar.q2;
                d81 d81Var = ndbVar.e2;
                if (stargiftupgradepreview != null) {
                    jdbVar.setPreviewingAttributes(stargiftupgradepreview.sample_attributes);
                    ndbVar.D2(1, false, null);
                    jdbVar.i(1, uo6.M0(2131750014, null), uo6.a0(null, null, 2131750015, str5), null);
                    ecVarArr[0].setText(uo6.M0(2131749732, null));
                    ecVarArr[1].setText(uo6.M0(2131749729, null));
                    ecVarArr[2].setText(uo6.M0(2131749726, null));
                    ndbVar.s2.setVisibility(8);
                    ndbVar.r2.setVisibility(8);
                    d81Var.setFilled(true);
                    d81Var.i(uo6.M0(2131747396, null), false, true);
                    d81Var.g(null, false);
                    d81Var.setOnClickListener(new r9b(ndbVar, (byte) 20));
                    ndbVar.show();
                    break;
                }
                break;
            case 16:
                ndb ndbVar2 = (ndb) obj3;
                xab xabVar = (xab) obj2;
                String str6 = (String) obj;
                if (str6 != null) {
                    if (!c.P(str6)) {
                        ndbVar2.U0().f0(str6, false);
                    }
                    xabVar.run();
                    break;
                }
                break;
            case 17:
                ndb ndbVar3 = (ndb) obj3;
                z08 z08Var = (z08) obj2;
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj;
                boolean z2 = (savedStarGift == null || savedStarGift.can_craft_at == 0) ? false : true;
                if (!z2) {
                    ndbVar3.u2();
                }
                z08Var.a(Boolean.valueOf(z2));
                break;
            case 18:
                ((kcb) obj2).a((TL_stars.StarGift) obj, true);
                ((mcb) obj3).e(true);
                break;
            case 19:
                mcb mcbVar = (mcb) obj3;
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj2;
                Boolean bool2 = (Boolean) obj;
                for (kcb kcbVar : mcbVar.n) {
                    if (kcbVar != null) {
                        TL_stars.StarGift starGift2 = kcbVar.r;
                        if (starGift2 == null) {
                            starGift2 = null;
                        }
                        if (starGift2 == starGift && kcbVar.n) {
                            if (bool2.booleanValue()) {
                                kcbVar.c(false);
                            } else {
                                kcbVar.a(null, true);
                                mcbVar.e(true);
                            }
                        }
                    }
                }
                break;
            case 20:
                scb scbVar = (scb) obj3;
                kl klVar = (kl) obj2;
                TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift = (TLRPC.TL_payments_paymentFormStarGift) obj;
                j31 j31Var = scbVar.o;
                if (j31Var != null && klVar == scbVar.t) {
                    j31Var.c(false);
                }
                scbVar.s.remove(klVar);
                if (tL_payments_paymentFormStarGift != null) {
                    scbVar.r.put(klVar, new qcb(klVar, tL_payments_paymentFormStarGift));
                    scbVar.a(true);
                    break;
                }
                break;
            case 21:
                ((vwc) obj3).a((jl) obj, new gab(obj2, (byte) 10));
                break;
            case 22:
                ssb ssbVar = (ssb) obj3;
                ((d76) obj2).v();
                ssbVar.h(true);
                ysb ysbVar = ssbVar.d0;
                ftb ftbVar = ysbVar.Q1;
                if (ftbVar != null) {
                    ftbVar.a(new HashSet(ysbVar.t1));
                    break;
                }
                break;
            case 23:
                ssb ssbVar2 = (ssb) obj3;
                ssbVar2.d0.z1 = true;
                ((w63[]) obj2)[0].dismiss();
                ssbVar2.h(true);
                break;
            case 24:
                utb utbVar = (utb) obj3;
                cxc cxcVar = (cxc) obj2;
                Integer num = (Integer) obj;
                uub uubVar = utbVar.a;
                boolean q0 = uubVar.q0();
                int i3 = uubVar.c;
                if (q0) {
                    try {
                        uubVar.n.performHapticFeedback(3, 1);
                    } catch (Exception unused) {
                    }
                }
                uubVar.T1 = false;
                jf1 jf1Var = uubVar.G0;
                if (jf1Var != null) {
                    jf1Var.g(false);
                }
                if (uubVar.K1 != null) {
                    try {
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inJustDecodeBounds = true;
                        BitmapFactory.decodeFile(uubVar.K1.getAbsolutePath(), options);
                        i = options.outWidth;
                        try {
                            i2 = options.outHeight;
                        } catch (Exception unused2) {
                            i2 = -1;
                            if (num.intValue() != -1) {
                            }
                            if (num.intValue() != -1) {
                            }
                            crb m = crb.m(uubVar.K1, r5);
                            m.J0 = uubVar.z0;
                            m.K0 = uubVar.A0;
                            if (uubVar.E0.i()) {
                            }
                        }
                    } catch (Exception unused3) {
                        i = -1;
                    }
                    int i4 = num.intValue() != -1 ? 0 : 90;
                    if (num.intValue() != -1) {
                        if (i > i2) {
                            i4 = v28.s4;
                        }
                    } else if (i2 > i && i4 != 0) {
                        i4 = 0;
                    }
                    crb m2 = crb.m(uubVar.K1, i4);
                    m2.J0 = uubVar.z0;
                    m2.K0 = uubVar.A0;
                    if (uubVar.E0.i()) {
                        uubVar.O1 = m2;
                        atb.a(i3, m2);
                        uubVar.P1 = false;
                        if (cxcVar != null) {
                            cxcVar.a(new stb(utbVar, b2));
                            break;
                        } else {
                            uubVar.J(1, true);
                            break;
                        }
                    } else {
                        uubVar.K1 = null;
                        if (uubVar.E0.l(m2)) {
                            crb a2 = crb.a(uubVar.E0.getLayout(), uubVar.E0.getContent());
                            uubVar.O1 = a2;
                            atb.a(i3, a2);
                            uubVar.P1 = false;
                            if (cxcVar != null) {
                                cxcVar.a(null);
                            }
                        } else if (cxcVar != null) {
                            cxcVar.a(null);
                        }
                        uubVar.m0(true);
                        break;
                    }
                }
                break;
            case 25:
                ThemeActivity themeActivity = (ThemeActivity) obj3;
                AtomicReference atomicReference = (AtomicReference) obj2;
                themeActivity.getClass();
                if (!((Boolean) obj).booleanValue()) {
                    xwa.p0 = false;
                    xwa.z();
                    themeActivity.V0 = true;
                    ((Dialog) atomicReference.get()).dismiss();
                    un9 un9Var = themeActivity.b;
                    if (un9Var != null && un9Var.K && (N = un9Var.N(themeActivity.Q)) != null) {
                        themeActivity.a.t(N, themeActivity.Q);
                        break;
                    }
                }
                break;
            case 26:
                ThemeActivity themeActivity2 = (ThemeActivity) obj3;
                epb epbVar = (epb) obj2;
                themeActivity2.getClass();
                if (((Boolean) obj).booleanValue()) {
                    epbVar.run();
                    break;
                } else {
                    b61.b0(themeActivity2).I(R.raw.error, uo6.M0(2131754296, null), uo6.M0(2131754297, null)).j();
                    break;
                }
            case 27:
                acc accVar = (acc) obj3;
                tbc tbcVar = (tbc) obj2;
                Float f2 = (Float) obj;
                accVar.getClass();
                tbcVar.i = f2.floatValue();
                sbc sbcVar = accVar.a;
                if (sbcVar != null) {
                    sbcVar.P(f2.floatValue(), tbcVar.a);
                    break;
                }
                break;
            case 28:
                ((VoIPDebugToSend) obj3).lambda$done$0((TLMethod_phone_saveCallDebug) obj2, (TLRPC.InputFile) obj);
                break;
            default:
                ycd ycdVar = (ycd) obj3;
                c cVar = (c) obj2;
                String str7 = (String) obj;
                ycdVar.N0.setLoading(false);
                if ("NO_LOCAL_BACKUP".equalsIgnoreCase(str7)) {
                    hfd hfdVar = new hfd();
                    hfdVar.s = cVar.G();
                    ycdVar.presentFragment(hfdVar);
                    break;
                } else if (str7 != null) {
                    b61.b0(ycdVar).f0(str7, false);
                    break;
                } else {
                    ycdVar.presentFragment(new tgd());
                    break;
                }
        }
    }
}
