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
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ThemeActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jl9 implements d8f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ jl9(Object obj, Object obj2, byte b) {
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
    @Override // d8f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        hs6 a;
        int i;
        int i2;
        kg9 N;
        byte b = this.a;
        byte b2 = 2;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                ze zeVar = (ze) obj2;
                Boolean bool = (Boolean) obj;
                ((nl9) obj3).Z1 = bool.booleanValue();
                if (bool.booleanValue()) {
                    zeVar.r(400L);
                    break;
                } else {
                    zeVar.dismiss();
                    break;
                }
            case 1:
                ((ao0) obj3).a((HashSet) obj2);
                break;
            case 2:
                do9 do9Var = (do9) obj3;
                hs6 hs6Var = (hs6) obj2;
                String str = (String) obj;
                if (!TextUtils.isEmpty(str)) {
                    Editable text = do9Var.getText();
                    int spanStart = text.getSpanStart(hs6Var);
                    int spanEnd = text.getSpanEnd(hs6Var);
                    if (spanStart >= 0 && spanEnd >= 0 && (a = hs6.a(str, do9Var.getCurrentTextColor(), nm.M(fna.S0 + 4))) != null) {
                        boolean z = do9Var.q2;
                        if (z) {
                            do9Var.setLocked(false);
                        }
                        SpannableString spannableString = new SpannableString(" ");
                        spannableString.setSpan(a, 0, 1, 33);
                        int max = Math.max(0, Math.min(spanStart, do9Var.length()));
                        text.replace(max, Math.max(max, Math.min(spanEnd, do9Var.length())), spannableString);
                        do9Var.setSelection(Math.min(max + 1, do9Var.length()));
                        if (z) {
                            do9Var.setLocked(true);
                            break;
                        }
                    }
                }
                break;
            case 3:
                xo9 xo9Var = (xo9) obj3;
                TL_iv.pageBlockMath pageblockmath = (TL_iv.pageBlockMath) obj2;
                String str2 = (String) obj;
                if (pageblockmath != null) {
                    pageblockmath.source = str2;
                    xo9Var.T.j3.O(false);
                    break;
                } else {
                    TL_iv.pageBlockMath pageblockmath2 = new TL_iv.pageBlockMath();
                    pageblockmath2.source = str2;
                    xo9Var.T.W1(pageblockmath2);
                    break;
                }
            case 4:
                mq9 mq9Var = (mq9) obj3;
                TL_iv.pageBlockMath pageblockmath3 = (TL_iv.pageBlockMath) obj2;
                String str3 = (String) obj;
                mq9Var.getClass();
                if (!TextUtils.equals(str3, pageblockmath3.source)) {
                    bp9 bp9Var = mq9Var.U3;
                    if (bp9Var != null) {
                        bp9Var.d();
                    }
                    pageblockmath3.source = str3;
                    mq9Var.j3.O(false);
                    bp9 bp9Var2 = mq9Var.U3;
                    if (bp9Var2 != null) {
                        bp9Var2.h();
                    }
                    mq9Var.s3.onContentChanged();
                    break;
                }
                break;
            case 5:
                oz9 oz9Var = (oz9) obj3;
                vm8 vm8Var = (vm8) obj2;
                SurfaceTexture surfaceTexture = (SurfaceTexture) obj;
                if (vm8Var != null) {
                    vm8Var.a();
                }
                if (surfaceTexture != null) {
                    surfaceTexture.release();
                }
                oz9Var.a();
                break;
            case 6:
                View view = (View) obj3;
                iz4 iz4Var = (iz4) obj2;
                Bitmap bitmap = (Bitmap) obj;
                if (view.getWidth() > 0 && view.getHeight() > 0) {
                    int[] iArr = new int[2];
                    view.getLocationOnScreen(iArr);
                    float f = iArr[0];
                    Point point = nm.q;
                    int j = Utilities.j((int) ((f / point.x) * bitmap.getWidth()), bitmap.getWidth(), 0);
                    int j2 = Utilities.j((int) ((iArr[1] / ((point.y + nm.m) + nm.n)) * bitmap.getHeight()), bitmap.getHeight(), 0);
                    int j3 = Utilities.j((int) ((view.getWidth() / point.x) * bitmap.getWidth()), bitmap.getWidth() - j, 0);
                    int j4 = Utilities.j((int) ((view.getHeight() / ((point.y + nm.m) + nm.n)) * bitmap.getHeight()), bitmap.getHeight() - j2, 0);
                    if ((j != 0 || j2 != 0 || j3 != bitmap.getWidth() || j4 != bitmap.getHeight()) && j3 > 0 && j4 > 0) {
                        bitmap = Bitmap.createBitmap(bitmap, j, j2, j3, j4);
                    }
                }
                ColorMatrix colorMatrix = new ColorMatrix();
                nm.i(colorMatrix, aje.I.o() ? 0.04f : 0.25f);
                nm.h(colorMatrix, aje.I.o() ? -0.04f : -0.07f);
                Bitmap l = nm.l(bitmap, colorMatrix);
                l.setHasAlpha(false);
                ColorMatrix colorMatrix2 = new ColorMatrix();
                colorMatrix2.setSaturation(aje.I.o() ? 2.0f : 3.0f);
                nm.h(colorMatrix2, aje.I.o() ? -0.2f : -0.07f);
                Bitmap l2 = nm.l(bitmap, colorMatrix2);
                l2.setHasAlpha(false);
                bitmap.recycle();
                iz4Var.a(l, l2);
                break;
            case 7:
                n6a n6aVar = (n6a) obj3;
                View view2 = (View) obj2;
                Bitmap bitmap2 = (Bitmap) obj;
                if (view2 != null) {
                    view2.setVisibility(0);
                }
                n6aVar.f = bitmap2;
                Paint paint = new Paint(1);
                n6aVar.n = paint;
                Bitmap bitmap3 = n6aVar.f;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap3, tileMode, tileMode);
                n6aVar.h = bitmapShader;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix3 = new ColorMatrix();
                nm.i(colorMatrix3, aje.I.o() ? 0.05f : 0.25f);
                nm.h(colorMatrix3, aje.I.o() ? -0.02f : -0.04f);
                n6aVar.n.setColorFilter(new ColorMatrixColorFilter(colorMatrix3));
                n6aVar.r = new Matrix();
                break;
            case 8:
                dda ddaVar = (dda) obj3;
                qzc qzcVar = (qzc) obj2;
                long j5 = ddaVar.T1;
                Runnable runnable = ddaVar.a2;
                if (runnable != null) {
                    runnable.run();
                }
                ddaVar.dismiss();
                yv7.f(b6f.w0).k(yv7.V2, new Object[0]);
                nm.i3(new jy8(qzcVar, b2), 250L);
                gj7.w1(ddaVar.S1).d4.edit().putBoolean("show_gift_for_" + j5, true).putBoolean(Calendar.getInstance().get(1) + "show_gift_for_" + j5, true).apply();
                break;
            case 9:
                tfa tfaVar = (tfa) obj2;
                tfaVar.S = ((Long) obj).longValue();
                ((vfa) obj3).q0(tfaVar);
                break;
            case 10:
                ((zja) obj3).p0((ppb) obj2);
                break;
            case 11:
                ((uqa) obj3).E0((TL_stories.StoryItem) obj2, (xdb) obj);
                break;
            case 12:
                gj7 gj7Var = (gj7) obj3;
                b16 b16Var = (b16) obj2;
                e T = LaunchActivity.T();
                if (((Boolean) obj).booleanValue()) {
                    gj7Var.Z4(true);
                    if (T != null) {
                        u41.b0(T).P(R.raw.chats_infotip, nm.I2(nm.S2(ki6.M0(2131745130, null), -1, 2, new q09(T, (byte) 7), null), true)).k(true);
                    }
                    b16Var.a(Boolean.TRUE);
                    break;
                } else if (T != null) {
                    u41.b0(T).I(R.raw.error, ki6.M0(2131754296, null), ki6.M0(2131754297, null)).j();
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
                    qk.r0(eVar, ki6.M0(2131744862, null), ki6.M0(2131744858, null), null);
                    break;
                } else {
                    ysa.n0(eVar, runnable2, false);
                    break;
                }
            case 14:
                ((c3b) obj3).L1((ze) obj2, (dmc) obj);
                break;
            case 15:
                c3b c3bVar = (c3b) obj3;
                String str5 = (String) obj2;
                yfd yfdVar = (yfd) obj;
                y2b y2bVar = c3bVar.Z1;
                cc[] ccVarArr = c3bVar.q2;
                v61 v61Var = c3bVar.e2;
                if (yfdVar != null) {
                    y2bVar.setPreviewingAttributes(yfdVar.sample_attributes);
                    c3bVar.D2(1, false, null);
                    y2bVar.i(1, ki6.M0(2131750014, null), ki6.a0(null, null, 2131750015, str5), null);
                    ccVarArr[0].setText(ki6.M0(2131749732, null));
                    ccVarArr[1].setText(ki6.M0(2131749729, null));
                    ccVarArr[2].setText(ki6.M0(2131749726, null));
                    c3bVar.s2.setVisibility(8);
                    c3bVar.r2.setVisibility(8);
                    v61Var.setFilled(true);
                    v61Var.i(ki6.M0(2131747396, null), false, true);
                    v61Var.g(null, false);
                    v61Var.setOnClickListener(new hza(c3bVar, (byte) 22));
                    c3bVar.show();
                    break;
                }
                break;
            case 16:
                c3b c3bVar2 = (c3b) obj3;
                r0b r0bVar = (r0b) obj2;
                String str6 = (String) obj;
                if (str6 != null) {
                    if (!c.P(str6)) {
                        c3bVar2.U0().f0(str6, false);
                    }
                    r0bVar.run();
                    break;
                }
                break;
            case 17:
                c3b c3bVar3 = (c3b) obj3;
                bg7 bg7Var = (bg7) obj2;
                dmc dmcVar = (dmc) obj;
                boolean z2 = (dmcVar == null || dmcVar.can_craft_at == 0) ? false : true;
                if (!z2) {
                    c3bVar3.u2();
                }
                bg7Var.a(Boolean.valueOf(z2));
                break;
            case 18:
                ((z1b) obj2).a((TL_stars.StarGift) obj, true);
                ((b2b) obj3).e(true);
                break;
            case 19:
                b2b b2bVar = (b2b) obj3;
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj2;
                Boolean bool2 = (Boolean) obj;
                for (z1b z1bVar : b2bVar.n) {
                    if (z1bVar != null) {
                        TL_stars.StarGift starGift2 = z1bVar.r;
                        if (starGift2 == null) {
                            starGift2 = null;
                        }
                        if (starGift2 == starGift && z1bVar.n) {
                            if (bool2.booleanValue()) {
                                z1bVar.c(false);
                            } else {
                                z1bVar.a(null, true);
                                b2bVar.e(true);
                            }
                        }
                    }
                }
                break;
            case 20:
                h2b h2bVar = (h2b) obj3;
                vk vkVar = (vk) obj2;
                afd afdVar = (afd) obj;
                d21 d21Var = h2bVar.o;
                if (d21Var != null && vkVar == h2bVar.t) {
                    d21Var.c(false);
                }
                h2bVar.s.remove(vkVar);
                if (afdVar != null) {
                    h2bVar.r.put(vkVar, new f2b(vkVar, afdVar));
                    h2bVar.a(true);
                    break;
                }
                break;
            case 21:
                ((w7f) obj3).a((uk) obj, new zya(obj2, (byte) 11));
                break;
            case 22:
                xhb xhbVar = (xhb) obj3;
                ((g16) obj2).v();
                xhbVar.h(true);
                cib cibVar = xhbVar.d0;
                iib iibVar = cibVar.Q1;
                if (iibVar != null) {
                    iibVar.a(new HashSet(cibVar.t1));
                    break;
                }
                break;
            case 23:
                xhb xhbVar2 = (xhb) obj3;
                xhbVar2.d0.z1 = true;
                ((t33[]) obj2)[0].dismiss();
                xhbVar2.h(true);
                break;
            case 24:
                xib xibVar = (xib) obj3;
                d8f d8fVar = (d8f) obj2;
                Integer num = (Integer) obj;
                xjb xjbVar = xibVar.a;
                boolean q0 = xjbVar.q0();
                int i3 = xjbVar.c;
                if (q0) {
                    try {
                        xjbVar.n.performHapticFeedback(3, 1);
                    } catch (Exception unused) {
                    }
                }
                xjbVar.T1 = false;
                wd1 wd1Var = xjbVar.G0;
                if (wd1Var != null) {
                    wd1Var.g(false);
                }
                if (xjbVar.K1 != null) {
                    try {
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inJustDecodeBounds = true;
                        BitmapFactory.decodeFile(xjbVar.K1.getAbsolutePath(), options);
                        i = options.outWidth;
                        try {
                            i2 = options.outHeight;
                        } catch (Exception unused2) {
                            i2 = -1;
                            if (num.intValue() != -1) {
                            }
                            if (num.intValue() != -1) {
                            }
                            kgb m = kgb.m(xjbVar.K1, r5);
                            m.J0 = xjbVar.z0;
                            m.K0 = xjbVar.A0;
                            if (xjbVar.E0.i()) {
                            }
                        }
                    } catch (Exception unused3) {
                        i = -1;
                    }
                    int i4 = num.intValue() != -1 ? 0 : 90;
                    if (num.intValue() != -1) {
                        if (i > i2) {
                            i4 = yv7.s4;
                        }
                    } else if (i2 > i && i4 != 0) {
                        i4 = 0;
                    }
                    kgb m2 = kgb.m(xjbVar.K1, i4);
                    m2.J0 = xjbVar.z0;
                    m2.K0 = xjbVar.A0;
                    if (xjbVar.E0.i()) {
                        xjbVar.O1 = m2;
                        fb1.a(i3, m2);
                        xjbVar.P1 = false;
                        if (d8fVar != null) {
                            d8fVar.a(new vib(xibVar, b2));
                            break;
                        } else {
                            xjbVar.J(1, true);
                            break;
                        }
                    } else {
                        xjbVar.K1 = null;
                        if (xjbVar.E0.l(m2)) {
                            kgb a2 = kgb.a(xjbVar.E0.getLayout(), xjbVar.E0.getContent());
                            xjbVar.O1 = a2;
                            fb1.a(i3, a2);
                            xjbVar.P1 = false;
                            if (d8fVar != null) {
                                d8fVar.a(null);
                            }
                        } else if (d8fVar != null) {
                            d8fVar.a(null);
                        }
                        xjbVar.m0(true);
                        break;
                    }
                }
                break;
            case 25:
                ThemeActivity themeActivity = (ThemeActivity) obj3;
                AtomicReference atomicReference = (AtomicReference) obj2;
                themeActivity.getClass();
                if (!((Boolean) obj).booleanValue()) {
                    fna.p0 = false;
                    fna.z();
                    themeActivity.V0 = true;
                    ((Dialog) atomicReference.get()).dismiss();
                    kf9 kf9Var = themeActivity.b;
                    if (kf9Var != null && kf9Var.K && (N = kf9Var.N(themeActivity.Q)) != null) {
                        themeActivity.a.t(N, themeActivity.Q);
                        break;
                    }
                }
                break;
            case 26:
                ThemeActivity themeActivity2 = (ThemeActivity) obj3;
                oeb oebVar = (oeb) obj2;
                themeActivity2.getClass();
                if (((Boolean) obj).booleanValue()) {
                    oebVar.run();
                    break;
                } else {
                    u41.b0(themeActivity2).I(R.raw.error, ki6.M0(2131754296, null), ki6.M0(2131754297, null)).j();
                    break;
                }
            case 27:
                qne qneVar = (qne) obj3;
                kne kneVar = (kne) obj2;
                Float f2 = (Float) obj;
                qneVar.getClass();
                kneVar.i = f2.floatValue();
                jne jneVar = qneVar.a;
                if (jneVar != null) {
                    jneVar.K(f2.floatValue(), kneVar.a);
                    break;
                }
                break;
            case 28:
                ((VoIPDebugToSend) obj3).lambda$done$0((n8e) obj2, (p3c) obj);
                break;
            default:
                cof cofVar = (cof) obj3;
                c cVar = (c) obj2;
                String str7 = (String) obj;
                cofVar.N0.setLoading(false);
                if ("NO_LOCAL_BACKUP".equalsIgnoreCase(str7)) {
                    lqf lqfVar = new lqf();
                    lqfVar.s = cVar.G();
                    cofVar.presentFragment(lqfVar);
                    break;
                } else if (str7 != null) {
                    u41.b0(cofVar).f0(str7, false);
                    break;
                } else {
                    cofVar.presentFragment(new wrf());
                    break;
                }
        }
    }
}
