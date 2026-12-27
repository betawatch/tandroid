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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ThemeActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class qt9 implements ege {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ qt9(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x011a  */
    @Override // ege
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        ry6 a;
        int i;
        int i2;
        BitmapFactory.Options options;
        qo9 N;
        byte b = this.a;
        byte b2 = 8;
        byte b3 = 2;
        char c = 1;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                df dfVar = (df) obj2;
                Boolean bool = (Boolean) obj;
                ((ut9) obj3).Z1 = bool.booleanValue();
                if (bool.booleanValue()) {
                    dfVar.r(400L);
                    break;
                } else {
                    dfVar.dismiss();
                    break;
                }
            case 1:
                ((wo0) obj3).a((HashSet) obj2);
                break;
            case 2:
                jw9 jw9Var = (jw9) obj3;
                Object obj4 = (ry6) obj2;
                String str = (String) obj;
                if (!TextUtils.isEmpty(str)) {
                    Editable text = jw9Var.getText();
                    int spanStart = text.getSpanStart(obj4);
                    int spanEnd = text.getSpanEnd(obj4);
                    if (spanStart >= 0 && spanEnd >= 0 && (a = ry6.a(str, jw9Var.getCurrentTextColor(), an.M(pwa.S0 + 4))) != null) {
                        boolean z = jw9Var.q2;
                        if (z) {
                            jw9Var.setLocked(false);
                        }
                        SpannableString spannableString = new SpannableString(" ");
                        spannableString.setSpan(a, 0, 1, 33);
                        int max = Math.max(0, Math.min(spanStart, jw9Var.length()));
                        text.replace(max, Math.max(max, Math.min(spanEnd, jw9Var.length())), spannableString);
                        jw9Var.setSelection(Math.min(max + 1, jw9Var.length()));
                        if (z) {
                            jw9Var.setLocked(true);
                            break;
                        }
                    }
                }
                break;
            case 3:
                fx9 fx9Var = (fx9) obj3;
                TL_iv.pageBlockMath pageblockmath = (TL_iv.pageBlockMath) obj2;
                String str2 = (String) obj;
                if (pageblockmath != null) {
                    pageblockmath.source = str2;
                    fx9Var.T.j3.O(false);
                    break;
                } else {
                    TL_iv.pageBlockMath pageblockmath2 = new TL_iv.pageBlockMath();
                    pageblockmath2.source = str2;
                    fx9Var.T.W1(pageblockmath2);
                    break;
                }
            case 4:
                uy9 uy9Var = (uy9) obj3;
                TL_iv.pageBlockMath pageblockmath3 = (TL_iv.pageBlockMath) obj2;
                String str3 = (String) obj;
                uy9Var.getClass();
                if (!TextUtils.equals(str3, pageblockmath3.source)) {
                    jx9 jx9Var = uy9Var.U3;
                    if (jx9Var != null) {
                        jx9Var.d();
                    }
                    pageblockmath3.source = str3;
                    uy9Var.j3.O(false);
                    jx9 jx9Var2 = uy9Var.U3;
                    if (jx9Var2 != null) {
                        jx9Var2.h();
                    }
                    uy9Var.s3.onContentChanged();
                    break;
                }
                break;
            case 5:
                d8a d8aVar = (d8a) obj3;
                fu8 fu8Var = (fu8) obj2;
                SurfaceTexture surfaceTexture = (SurfaceTexture) obj;
                if (fu8Var != null) {
                    fu8Var.a();
                }
                if (surfaceTexture != null) {
                    surfaceTexture.release();
                }
                d8aVar.a();
                break;
            case 6:
                View view = (View) obj3;
                i35 i35Var = (i35) obj2;
                Bitmap bitmap = (Bitmap) obj;
                if (view.getWidth() > 0 && view.getHeight() > 0) {
                    int[] iArr = new int[2];
                    view.getLocationOnScreen(iArr);
                    float f = iArr[0];
                    Point point = an.q;
                    int j = Utilities.j((int) ((f / point.x) * bitmap.getWidth()), bitmap.getWidth(), 0);
                    int j2 = Utilities.j((int) ((iArr[1] / ((point.y + an.m) + an.n)) * bitmap.getHeight()), bitmap.getHeight(), 0);
                    int j3 = Utilities.j((int) ((view.getWidth() / point.x) * bitmap.getWidth()), bitmap.getWidth() - j, 0);
                    int j4 = Utilities.j((int) ((view.getHeight() / ((point.y + an.m) + an.n)) * bitmap.getHeight()), bitmap.getHeight() - j2, 0);
                    if ((j != 0 || j2 != 0 || j3 != bitmap.getWidth() || j4 != bitmap.getHeight()) && j3 > 0 && j4 > 0) {
                        bitmap = Bitmap.createBitmap(bitmap, j, j2, j3, j4);
                    }
                }
                ColorMatrix colorMatrix = new ColorMatrix();
                an.i(colorMatrix, fqd.I.o() ? 0.04f : 0.25f);
                an.h(colorMatrix, fqd.I.o() ? -0.04f : -0.07f);
                Bitmap l = an.l(bitmap, colorMatrix);
                l.setHasAlpha(false);
                ColorMatrix colorMatrix2 = new ColorMatrix();
                colorMatrix2.setSaturation(fqd.I.o() ? 2.0f : 3.0f);
                an.h(colorMatrix2, fqd.I.o() ? -0.2f : -0.07f);
                Bitmap l2 = an.l(bitmap, colorMatrix2);
                l2.setHasAlpha(false);
                bitmap.recycle();
                i35Var.a(l, l2);
                break;
            case 7:
                jfa jfaVar = (jfa) obj3;
                View view2 = (View) obj2;
                Bitmap bitmap2 = (Bitmap) obj;
                if (view2 != null) {
                    view2.setVisibility(0);
                }
                jfaVar.f = bitmap2;
                Paint paint = new Paint(1);
                jfaVar.n = paint;
                Bitmap bitmap3 = jfaVar.f;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap3, tileMode, tileMode);
                jfaVar.h = bitmapShader;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix3 = new ColorMatrix();
                an.i(colorMatrix3, fqd.I.o() ? 0.05f : 0.25f);
                an.h(colorMatrix3, fqd.I.o() ? -0.02f : -0.04f);
                jfaVar.n.setColorFilter(new ColorMatrixColorFilter(colorMatrix3));
                jfaVar.r = new Matrix();
                break;
            case 8:
                fma fmaVar = (fma) obj3;
                TLRPC.User user = (TLRPC.User) obj2;
                long j5 = fmaVar.T1;
                Runnable runnable = fmaVar.a2;
                if (runnable != null) {
                    runnable.run();
                }
                fmaVar.dismiss();
                q28.f(aee.w0).k(q28.V2, new Object[0]);
                an.i3(new y59(user, c == true ? 1 : 0), 250L);
                wp7.w1(fmaVar.S1).d4.edit().putBoolean("show_gift_for_" + j5, true).putBoolean(Calendar.getInstance().get(1) + "show_gift_for_" + j5, true).apply();
                break;
            case 9:
                voa voaVar = (voa) obj2;
                voaVar.S = ((Long) obj).longValue();
                ((xoa) obj3).q0(voaVar);
                break;
            case 10:
                ((jta) obj3).p0((TLRPC.TL_attachMenuBot) obj2);
                break;
            case 11:
                ((t0b) obj3).D0((TL_stories.StoryItem) obj2, (hob) obj);
                break;
            case 12:
                wp7 wp7Var = (wp7) obj3;
                r66 r66Var = (r66) obj2;
                e T = LaunchActivity.T();
                if (((Boolean) obj).booleanValue()) {
                    wp7Var.Z4(true);
                    if (T != null) {
                        w51.b0(T).P(R.raw.chats_infotip, an.I2(an.S2(oo6.M0(2131745130, null), -1, 2, new l89(T, (byte) 7), null), true)).k(true);
                    }
                    r66Var.a(Boolean.TRUE);
                    break;
                } else if (T != null) {
                    w51.b0(T).I(R.raw.error, oo6.M0(2131754296, null), oo6.M0(2131754297, null)).j();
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
                    dl.r0(eVar, oo6.M0(2131744862, null), oo6.M0(2131744858, null), null);
                    break;
                } else {
                    x2b.n0(eVar, runnable2, false);
                    break;
                }
            case 14:
                ((hdb) obj3).L1((df) obj2, (TL_stars.SavedStarGift) obj);
                break;
            case 15:
                hdb hdbVar = (hdb) obj3;
                String str5 = (String) obj2;
                TL_stars.starGiftUpgradePreview stargiftupgradepreview = (TL_stars.starGiftUpgradePreview) obj;
                ddb ddbVar = hdbVar.Z1;
                ec[] ecVarArr = hdbVar.q2;
                y71 y71Var = hdbVar.e2;
                if (stargiftupgradepreview != null) {
                    ddbVar.setPreviewingAttributes(stargiftupgradepreview.sample_attributes);
                    hdbVar.D2(1, false, null);
                    ddbVar.i(1, oo6.M0(2131750014, null), oo6.a0(null, null, 2131750015, str5), null);
                    ecVarArr[0].setText(oo6.M0(2131749732, null));
                    ecVarArr[1].setText(oo6.M0(2131749729, null));
                    ecVarArr[2].setText(oo6.M0(2131749726, null));
                    hdbVar.s2.setVisibility(8);
                    hdbVar.r2.setVisibility(8);
                    y71Var.setFilled(true);
                    y71Var.i(oo6.M0(2131747396, null), false, true);
                    y71Var.g(null, false);
                    y71Var.setOnClickListener(new k9b(hdbVar, (byte) 20));
                    hdbVar.show();
                    break;
                }
                break;
            case 16:
                hdb hdbVar2 = (hdb) obj3;
                uab uabVar = (uab) obj2;
                String str6 = (String) obj;
                if (str6 != null) {
                    if (!c.P(str6)) {
                        hdbVar2.U0().f0(str6, false);
                    }
                    uabVar.run();
                    break;
                }
                break;
            case 17:
                hdb hdbVar3 = (hdb) obj3;
                xm7 xm7Var = (xm7) obj2;
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj;
                boolean z2 = (savedStarGift == null || savedStarGift.can_craft_at == 0) ? false : true;
                if (!z2) {
                    hdbVar3.u2();
                }
                xm7Var.a(Boolean.valueOf(z2));
                break;
            case 18:
                ((ecb) obj2).a((TL_stars.StarGift) obj, true);
                ((gcb) obj3).e(true);
                break;
            case 19:
                gcb gcbVar = (gcb) obj3;
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj2;
                Boolean bool2 = (Boolean) obj;
                for (ecb ecbVar : gcbVar.n) {
                    if (ecbVar != null) {
                        TL_stars.StarGift starGift2 = ecbVar.r;
                        if (starGift2 == null) {
                            starGift2 = null;
                        }
                        if (starGift2 == starGift && ecbVar.n) {
                            if (bool2.booleanValue()) {
                                ecbVar.c(false);
                            } else {
                                ecbVar.a(null, true);
                                gcbVar.e(true);
                            }
                        }
                    }
                }
                break;
            case 20:
                mcb mcbVar = (mcb) obj3;
                il ilVar = (il) obj2;
                TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift = (TLRPC.TL_payments_paymentFormStarGift) obj;
                e31 e31Var = mcbVar.o;
                if (e31Var != null && ilVar == mcbVar.t) {
                    e31Var.c(false);
                }
                mcbVar.s.remove(ilVar);
                if (tL_payments_paymentFormStarGift != null) {
                    mcbVar.r.put(ilVar, new kcb(ilVar, tL_payments_paymentFormStarGift));
                    mcbVar.a(true);
                    break;
                }
                break;
            case 21:
                ((xfe) obj3).a((hl) obj, new ubb((mla[]) obj2, b2));
                break;
            case 22:
                lsb lsbVar = (lsb) obj3;
                ((w66) obj2).v();
                lsbVar.h(true);
                qsb qsbVar = lsbVar.d0;
                wsb wsbVar = qsbVar.Q1;
                if (wsbVar != null) {
                    wsbVar.a(new HashSet(qsbVar.t1));
                    break;
                }
                break;
            case 23:
                lsb lsbVar2 = (lsb) obj3;
                lsbVar2.d0.z1 = true;
                ((p63[]) obj2)[0].dismiss();
                lsbVar2.h(true);
                break;
            case 24:
                mtb mtbVar = (mtb) obj3;
                ege egeVar = (ege) obj2;
                Integer num = (Integer) obj;
                nub nubVar = mtbVar.a;
                boolean q0 = nubVar.q0();
                int i3 = nubVar.c;
                if (q0) {
                    try {
                        nubVar.n.performHapticFeedback(3, 1);
                    } catch (Exception unused) {
                    }
                }
                nubVar.T1 = false;
                ef1 ef1Var = nubVar.G0;
                if (ef1Var != null) {
                    ef1Var.g(false);
                }
                if (nubVar.K1 != null) {
                    try {
                        options = new BitmapFactory.Options();
                        options.inJustDecodeBounds = true;
                        BitmapFactory.decodeFile(nubVar.K1.getAbsolutePath(), options);
                        i = options.outWidth;
                    } catch (Exception unused2) {
                        i = -1;
                    }
                    try {
                        i2 = options.outHeight;
                    } catch (Exception unused3) {
                        i2 = -1;
                        if (num.intValue() != -1) {
                        }
                        if (num.intValue() != -1) {
                        }
                        vqb m = vqb.m(nubVar.K1, r5);
                        m.J0 = nubVar.z0;
                        m.K0 = nubVar.A0;
                        if (nubVar.E0.i()) {
                        }
                    }
                    int i4 = num.intValue() != -1 ? 0 : 90;
                    if (num.intValue() != -1) {
                        if (i > i2) {
                            i4 = q28.s4;
                        }
                    } else if (i2 > i && i4 != 0) {
                        i4 = 0;
                    }
                    vqb m2 = vqb.m(nubVar.K1, i4);
                    m2.J0 = nubVar.z0;
                    m2.K0 = nubVar.A0;
                    if (nubVar.E0.i()) {
                        nubVar.O1 = m2;
                        ssb.a(i3, m2);
                        nubVar.P1 = false;
                        if (egeVar != null) {
                            egeVar.a(new ktb(mtbVar, b3));
                            break;
                        } else {
                            nubVar.J(1, true);
                            break;
                        }
                    } else {
                        nubVar.K1 = null;
                        if (nubVar.E0.l(m2)) {
                            vqb a2 = vqb.a(nubVar.E0.getLayout(), nubVar.E0.getContent());
                            nubVar.O1 = a2;
                            ssb.a(i3, a2);
                            nubVar.P1 = false;
                            if (egeVar != null) {
                                egeVar.a(null);
                            }
                        } else if (egeVar != null) {
                            egeVar.a(null);
                        }
                        nubVar.m0(true);
                        break;
                    }
                }
                break;
            case 25:
                ThemeActivity themeActivity = (ThemeActivity) obj3;
                AtomicReference atomicReference = (AtomicReference) obj2;
                themeActivity.getClass();
                if (!((Boolean) obj).booleanValue()) {
                    pwa.p0 = false;
                    pwa.z();
                    themeActivity.V0 = true;
                    ((Dialog) atomicReference.get()).dismiss();
                    pn9 pn9Var = themeActivity.b;
                    if (pn9Var != null && pn9Var.K && (N = pn9Var.N(themeActivity.Q)) != null) {
                        themeActivity.a.t(N, themeActivity.Q);
                        break;
                    }
                }
                break;
            case 26:
                ThemeActivity themeActivity2 = (ThemeActivity) obj3;
                yob yobVar = (yob) obj2;
                themeActivity2.getClass();
                if (((Boolean) obj).booleanValue()) {
                    yobVar.run();
                    break;
                } else {
                    w51.b0(themeActivity2).I(R.raw.error, oo6.M0(2131754296, null), oo6.M0(2131754297, null)).j();
                    break;
                }
            case 27:
                bvd bvdVar = (bvd) obj3;
                vud vudVar = (vud) obj2;
                Float f2 = (Float) obj;
                bvdVar.getClass();
                vudVar.i = f2.floatValue();
                uud uudVar = bvdVar.a;
                if (uudVar != null) {
                    uudVar.B0(f2.floatValue(), vudVar.a);
                    break;
                }
                break;
            case 28:
                ((VoIPDebugToSend) obj3).lambda$done$0((ffd) obj2, (TLRPC.InputFile) obj);
                break;
            default:
                bwe bweVar = (bwe) obj3;
                c cVar = (c) obj2;
                String str7 = (String) obj;
                bweVar.N0.setLoading(false);
                if ("NO_LOCAL_BACKUP".equalsIgnoreCase(str7)) {
                    kye kyeVar = new kye();
                    kyeVar.s = cVar.G();
                    bweVar.presentFragment(kyeVar);
                    break;
                } else if (str7 != null) {
                    w51.b0(bweVar).f0(str7, false);
                    break;
                } else {
                    bweVar.presentFragment(new vze());
                    break;
                }
        }
    }
}
