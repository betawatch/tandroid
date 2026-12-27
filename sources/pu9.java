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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class pu9 implements qhe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ pu9(Object obj, Object obj2, byte b) {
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
    @Override // qhe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        fz6 a;
        int i;
        int i2;
        BitmapFactory.Options options;
        pp9 N;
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
                ((tu9) obj3).Z1 = bool.booleanValue();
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
                ix9 ix9Var = (ix9) obj3;
                Object obj4 = (fz6) obj2;
                String str = (String) obj;
                if (!TextUtils.isEmpty(str)) {
                    Editable text = ix9Var.getText();
                    int spanStart = text.getSpanStart(obj4);
                    int spanEnd = text.getSpanEnd(obj4);
                    if (spanStart >= 0 && spanEnd >= 0 && (a = fz6.a(str, ix9Var.getCurrentTextColor(), an.M(pxa.S0 + 4))) != null) {
                        boolean z = ix9Var.q2;
                        if (z) {
                            ix9Var.setLocked(false);
                        }
                        SpannableString spannableString = new SpannableString(" ");
                        spannableString.setSpan(a, 0, 1, 33);
                        int max = Math.max(0, Math.min(spanStart, ix9Var.length()));
                        text.replace(max, Math.max(max, Math.min(spanEnd, ix9Var.length())), spannableString);
                        ix9Var.setSelection(Math.min(max + 1, ix9Var.length()));
                        if (z) {
                            ix9Var.setLocked(true);
                            break;
                        }
                    }
                }
                break;
            case 3:
                ey9 ey9Var = (ey9) obj3;
                TL_iv.pageBlockMath pageblockmath = (TL_iv.pageBlockMath) obj2;
                String str2 = (String) obj;
                if (pageblockmath != null) {
                    pageblockmath.source = str2;
                    ey9Var.T.j3.O(false);
                    break;
                } else {
                    TL_iv.pageBlockMath pageblockmath2 = new TL_iv.pageBlockMath();
                    pageblockmath2.source = str2;
                    ey9Var.T.W1(pageblockmath2);
                    break;
                }
            case 4:
                uz9 uz9Var = (uz9) obj3;
                TL_iv.pageBlockMath pageblockmath3 = (TL_iv.pageBlockMath) obj2;
                String str3 = (String) obj;
                uz9Var.getClass();
                if (!TextUtils.equals(str3, pageblockmath3.source)) {
                    iy9 iy9Var = uz9Var.U3;
                    if (iy9Var != null) {
                        iy9Var.d();
                    }
                    pageblockmath3.source = str3;
                    uz9Var.j3.O(false);
                    iy9 iy9Var2 = uz9Var.U3;
                    if (iy9Var2 != null) {
                        iy9Var2.h();
                    }
                    uz9Var.s3.onContentChanged();
                    break;
                }
                break;
            case 5:
                c9a c9aVar = (c9a) obj3;
                fv8 fv8Var = (fv8) obj2;
                SurfaceTexture surfaceTexture = (SurfaceTexture) obj;
                if (fv8Var != null) {
                    fv8Var.a();
                }
                if (surfaceTexture != null) {
                    surfaceTexture.release();
                }
                c9aVar.a();
                break;
            case 6:
                View view = (View) obj3;
                j35 j35Var = (j35) obj2;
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
                an.i(colorMatrix, ord.I.o() ? 0.04f : 0.25f);
                an.h(colorMatrix, ord.I.o() ? -0.04f : -0.07f);
                Bitmap l = an.l(bitmap, colorMatrix);
                l.setHasAlpha(false);
                ColorMatrix colorMatrix2 = new ColorMatrix();
                colorMatrix2.setSaturation(ord.I.o() ? 2.0f : 3.0f);
                an.h(colorMatrix2, ord.I.o() ? -0.2f : -0.07f);
                Bitmap l2 = an.l(bitmap, colorMatrix2);
                l2.setHasAlpha(false);
                bitmap.recycle();
                j35Var.a(l, l2);
                break;
            case 7:
                iga igaVar = (iga) obj3;
                View view2 = (View) obj2;
                Bitmap bitmap2 = (Bitmap) obj;
                if (view2 != null) {
                    view2.setVisibility(0);
                }
                igaVar.f = bitmap2;
                Paint paint = new Paint(1);
                igaVar.n = paint;
                Bitmap bitmap3 = igaVar.f;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap3, tileMode, tileMode);
                igaVar.h = bitmapShader;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix3 = new ColorMatrix();
                an.i(colorMatrix3, ord.I.o() ? 0.05f : 0.25f);
                an.h(colorMatrix3, ord.I.o() ? -0.02f : -0.04f);
                igaVar.n.setColorFilter(new ColorMatrixColorFilter(colorMatrix3));
                igaVar.r = new Matrix();
                break;
            case 8:
                fna fnaVar = (fna) obj3;
                TLRPC.User user = (TLRPC.User) obj2;
                long j5 = fnaVar.T1;
                Runnable runnable = fnaVar.a2;
                if (runnable != null) {
                    runnable.run();
                }
                fnaVar.dismiss();
                e38.f(mfe.w0).k(e38.V2, new Object[0]);
                an.i3(new x69(user, c == true ? 1 : 0), 250L);
                kq7.w1(fnaVar.S1).d4.edit().putBoolean("show_gift_for_" + j5, true).putBoolean(Calendar.getInstance().get(1) + "show_gift_for_" + j5, true).apply();
                break;
            case 9:
                upa upaVar = (upa) obj2;
                upaVar.S = ((Long) obj).longValue();
                ((wpa) obj3).q0(upaVar);
                break;
            case 10:
                ((jua) obj3).p0((TLRPC.TL_attachMenuBot) obj2);
                break;
            case 11:
                ((s1b) obj3).D0((TL_stories.StoryItem) obj2, (gpb) obj);
                break;
            case 12:
                kq7 kq7Var = (kq7) obj3;
                t66 t66Var = (t66) obj2;
                e T = LaunchActivity.T();
                if (((Boolean) obj).booleanValue()) {
                    kq7Var.Z4(true);
                    if (T != null) {
                        x51.b0(T).P(R.raw.chats_infotip, an.I2(an.S2(qo6.M0(2131745130, null), -1, 2, new k99(T, (byte) 7), null), true)).k(true);
                    }
                    t66Var.a(Boolean.TRUE);
                    break;
                } else if (T != null) {
                    x51.b0(T).I(R.raw.error, qo6.M0(2131754296, null), qo6.M0(2131754297, null)).j();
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
                    dl.r0(eVar, qo6.M0(2131744862, null), qo6.M0(2131744858, null), null);
                    break;
                } else {
                    w3b.n0(eVar, runnable2, false);
                    break;
                }
            case 14:
                ((geb) obj3).L1((df) obj2, (TL_stars.SavedStarGift) obj);
                break;
            case 15:
                geb gebVar = (geb) obj3;
                String str5 = (String) obj2;
                TL_stars.starGiftUpgradePreview stargiftupgradepreview = (TL_stars.starGiftUpgradePreview) obj;
                ceb cebVar = gebVar.Z1;
                ec[] ecVarArr = gebVar.q2;
                z71 z71Var = gebVar.e2;
                if (stargiftupgradepreview != null) {
                    cebVar.setPreviewingAttributes(stargiftupgradepreview.sample_attributes);
                    gebVar.D2(1, false, null);
                    cebVar.i(1, qo6.M0(2131750014, null), qo6.a0(null, null, 2131750015, str5), null);
                    ecVarArr[0].setText(qo6.M0(2131749732, null));
                    ecVarArr[1].setText(qo6.M0(2131749729, null));
                    ecVarArr[2].setText(qo6.M0(2131749726, null));
                    gebVar.s2.setVisibility(8);
                    gebVar.r2.setVisibility(8);
                    z71Var.setFilled(true);
                    z71Var.i(qo6.M0(2131747396, null), false, true);
                    z71Var.g(null, false);
                    z71Var.setOnClickListener(new jab(gebVar, (byte) 20));
                    gebVar.show();
                    break;
                }
                break;
            case 16:
                geb gebVar2 = (geb) obj3;
                jbb jbbVar = (jbb) obj2;
                String str6 = (String) obj;
                if (str6 != null) {
                    if (!c.P(str6)) {
                        gebVar2.U0().f0(str6, false);
                    }
                    jbbVar.run();
                    break;
                }
                break;
            case 17:
                geb gebVar3 = (geb) obj3;
                mn7 mn7Var = (mn7) obj2;
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj;
                boolean z2 = (savedStarGift == null || savedStarGift.can_craft_at == 0) ? false : true;
                if (!z2) {
                    gebVar3.u2();
                }
                mn7Var.a(Boolean.valueOf(z2));
                break;
            case 18:
                ((ddb) obj2).a((TL_stars.StarGift) obj, true);
                ((fdb) obj3).e(true);
                break;
            case 19:
                fdb fdbVar = (fdb) obj3;
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj2;
                Boolean bool2 = (Boolean) obj;
                for (ddb ddbVar : fdbVar.n) {
                    if (ddbVar != null) {
                        TL_stars.StarGift starGift2 = ddbVar.r;
                        if (starGift2 == null) {
                            starGift2 = null;
                        }
                        if (starGift2 == starGift && ddbVar.n) {
                            if (bool2.booleanValue()) {
                                ddbVar.c(false);
                            } else {
                                ddbVar.a(null, true);
                                fdbVar.e(true);
                            }
                        }
                    }
                }
                break;
            case 20:
                ldb ldbVar = (ldb) obj3;
                il ilVar = (il) obj2;
                TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift = (TLRPC.TL_payments_paymentFormStarGift) obj;
                f31 f31Var = ldbVar.o;
                if (f31Var != null && ilVar == ldbVar.t) {
                    f31Var.c(false);
                }
                ldbVar.s.remove(ilVar);
                if (tL_payments_paymentFormStarGift != null) {
                    ldbVar.r.put(ilVar, new jdb(ilVar, tL_payments_paymentFormStarGift));
                    ldbVar.a(true);
                    break;
                }
                break;
            case 21:
                ((jhe) obj3).a((hl) obj, new tcb((mma[]) obj2, b2));
                break;
            case 22:
                ktb ktbVar = (ktb) obj3;
                ((y66) obj2).v();
                ktbVar.h(true);
                ptb ptbVar = ktbVar.d0;
                vtb vtbVar = ptbVar.Q1;
                if (vtbVar != null) {
                    vtbVar.a(new HashSet(ptbVar.t1));
                    break;
                }
                break;
            case 23:
                ktb ktbVar2 = (ktb) obj3;
                ktbVar2.d0.z1 = true;
                ((q63[]) obj2)[0].dismiss();
                ktbVar2.h(true);
                break;
            case 24:
                lub lubVar = (lub) obj3;
                qhe qheVar = (qhe) obj2;
                Integer num = (Integer) obj;
                lvb lvbVar = lubVar.a;
                boolean q0 = lvbVar.q0();
                int i3 = lvbVar.c;
                if (q0) {
                    try {
                        lvbVar.n.performHapticFeedback(3, 1);
                    } catch (Exception unused) {
                    }
                }
                lvbVar.T1 = false;
                ff1 ff1Var = lvbVar.G0;
                if (ff1Var != null) {
                    ff1Var.g(false);
                }
                if (lvbVar.K1 != null) {
                    try {
                        options = new BitmapFactory.Options();
                        options.inJustDecodeBounds = true;
                        BitmapFactory.decodeFile(lvbVar.K1.getAbsolutePath(), options);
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
                        urb m = urb.m(lvbVar.K1, r5);
                        m.J0 = lvbVar.z0;
                        m.K0 = lvbVar.A0;
                        if (lvbVar.E0.i()) {
                        }
                    }
                    int i4 = num.intValue() != -1 ? 0 : 90;
                    if (num.intValue() != -1) {
                        if (i > i2) {
                            i4 = e38.s4;
                        }
                    } else if (i2 > i && i4 != 0) {
                        i4 = 0;
                    }
                    urb m2 = urb.m(lvbVar.K1, i4);
                    m2.J0 = lvbVar.z0;
                    m2.K0 = lvbVar.A0;
                    if (lvbVar.E0.i()) {
                        lvbVar.O1 = m2;
                        rtb.a(i3, m2);
                        lvbVar.P1 = false;
                        if (qheVar != null) {
                            qheVar.a(new jub(lubVar, b3));
                            break;
                        } else {
                            lvbVar.J(1, true);
                            break;
                        }
                    } else {
                        lvbVar.K1 = null;
                        if (lvbVar.E0.l(m2)) {
                            urb a2 = urb.a(lvbVar.E0.getLayout(), lvbVar.E0.getContent());
                            lvbVar.O1 = a2;
                            rtb.a(i3, a2);
                            lvbVar.P1 = false;
                            if (qheVar != null) {
                                qheVar.a(null);
                            }
                        } else if (qheVar != null) {
                            qheVar.a(null);
                        }
                        lvbVar.m0(true);
                        break;
                    }
                }
                break;
            case 25:
                ThemeActivity themeActivity = (ThemeActivity) obj3;
                AtomicReference atomicReference = (AtomicReference) obj2;
                themeActivity.getClass();
                if (!((Boolean) obj).booleanValue()) {
                    pxa.p0 = false;
                    pxa.z();
                    themeActivity.V0 = true;
                    ((Dialog) atomicReference.get()).dismiss();
                    oo9 oo9Var = themeActivity.b;
                    if (oo9Var != null && oo9Var.K && (N = oo9Var.N(themeActivity.Q)) != null) {
                        themeActivity.a.t(N, themeActivity.Q);
                        break;
                    }
                }
                break;
            case 26:
                ThemeActivity themeActivity2 = (ThemeActivity) obj3;
                lpb lpbVar = (lpb) obj2;
                themeActivity2.getClass();
                if (((Boolean) obj).booleanValue()) {
                    lpbVar.run();
                    break;
                } else {
                    x51.b0(themeActivity2).I(R.raw.error, qo6.M0(2131754296, null), qo6.M0(2131754297, null)).j();
                    break;
                }
            case 27:
                owd owdVar = (owd) obj3;
                iwd iwdVar = (iwd) obj2;
                Float f2 = (Float) obj;
                owdVar.getClass();
                iwdVar.i = f2.floatValue();
                hwd hwdVar = owdVar.a;
                if (hwdVar != null) {
                    hwdVar.C0(f2.floatValue(), iwdVar.a);
                    break;
                }
                break;
            case 28:
                ((VoIPDebugToSend) obj3).lambda$done$0((pgd) obj2, (TLRPC.InputFile) obj);
                break;
            default:
                pxe pxeVar = (pxe) obj3;
                c cVar = (c) obj2;
                String str7 = (String) obj;
                pxeVar.N0.setLoading(false);
                if ("NO_LOCAL_BACKUP".equalsIgnoreCase(str7)) {
                    yze yzeVar = new yze();
                    yzeVar.s = cVar.G();
                    pxeVar.presentFragment(yzeVar);
                    break;
                } else if (str7 != null) {
                    x51.b0(pxeVar).f0(str7, false);
                    break;
                } else {
                    pxeVar.presentFragment(new k1f());
                    break;
                }
        }
    }
}
