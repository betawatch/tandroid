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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ThemeActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class li9 implements yjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ li9(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0143  */
    @Override // yjf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        tp6 a;
        int i;
        int i2;
        rc9 N;
        byte b = this.a;
        byte b2 = 2;
        char c = 1;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                ((un0) obj3).a((HashSet) obj2);
                break;
            case 1:
                gk9 gk9Var = (gk9) obj3;
                Object obj4 = (tp6) obj2;
                String str = (String) obj;
                if (!TextUtils.isEmpty(str)) {
                    Editable text = gk9Var.getText();
                    int spanStart = text.getSpanStart(obj4);
                    int spanEnd = text.getSpanEnd(obj4);
                    if (spanStart >= 0 && spanEnd >= 0 && (a = tp6.a(str, gk9Var.getCurrentTextColor(), pm.M(oia.S0 + 4))) != null) {
                        boolean z = gk9Var.q2;
                        if (z) {
                            gk9Var.setLocked(false);
                        }
                        SpannableString spannableString = new SpannableString(" ");
                        spannableString.setSpan(a, 0, 1, 33);
                        int max = Math.max(0, Math.min(spanStart, gk9Var.length()));
                        text.replace(max, Math.max(max, Math.min(spanEnd, gk9Var.length())), spannableString);
                        gk9Var.setSelection(Math.min(max + 1, gk9Var.length()));
                        if (z) {
                            gk9Var.setLocked(true);
                            break;
                        }
                    }
                }
                break;
            case 2:
                zk9 zk9Var = (zk9) obj3;
                flc flcVar = (flc) obj2;
                String str2 = (String) obj;
                if (flcVar != null) {
                    flcVar.source = str2;
                    zk9Var.T.j3.O(false);
                    break;
                } else {
                    flc flcVar2 = new flc();
                    flcVar2.source = str2;
                    zk9Var.T.W1(flcVar2);
                    break;
                }
            case 3:
                om9 om9Var = (om9) obj3;
                flc flcVar3 = (flc) obj2;
                String str3 = (String) obj;
                om9Var.getClass();
                if (!TextUtils.equals(str3, flcVar3.source)) {
                    dl9 dl9Var = om9Var.U3;
                    if (dl9Var != null) {
                        dl9Var.d();
                    }
                    flcVar3.source = str3;
                    om9Var.j3.O(false);
                    dl9 dl9Var2 = om9Var.U3;
                    if (dl9Var2 != null) {
                        dl9Var2.h();
                    }
                    om9Var.s3.onContentChanged();
                    break;
                }
                break;
            case 4:
                iv9 iv9Var = (iv9) obj3;
                tj8 tj8Var = (tj8) obj2;
                SurfaceTexture surfaceTexture = (SurfaceTexture) obj;
                if (tj8Var != null) {
                    tj8Var.a();
                }
                if (surfaceTexture != null) {
                    surfaceTexture.release();
                }
                iv9Var.a();
                break;
            case 5:
                View view = (View) obj3;
                tw4 tw4Var = (tw4) obj2;
                Bitmap bitmap = (Bitmap) obj;
                if (view.getWidth() > 0 && view.getHeight() > 0) {
                    int[] iArr = new int[2];
                    view.getLocationOnScreen(iArr);
                    float f = iArr[0];
                    Point point = pm.q;
                    int j = Utilities.j((int) ((f / point.x) * bitmap.getWidth()), bitmap.getWidth(), 0);
                    int j2 = Utilities.j((int) ((iArr[1] / ((point.y + pm.m) + pm.n)) * bitmap.getHeight()), bitmap.getHeight(), 0);
                    int j3 = Utilities.j((int) ((view.getWidth() / point.x) * bitmap.getWidth()), bitmap.getWidth() - j, 0);
                    int j4 = Utilities.j((int) ((view.getHeight() / ((point.y + pm.m) + pm.n)) * bitmap.getHeight()), bitmap.getHeight() - j2, 0);
                    if ((j != 0 || j2 != 0 || j3 != bitmap.getWidth() || j4 != bitmap.getHeight()) && j3 > 0 && j4 > 0) {
                        bitmap = Bitmap.createBitmap(bitmap, j, j2, j3, j4);
                    }
                }
                ColorMatrix colorMatrix = new ColorMatrix();
                pm.i(colorMatrix, ave.I.o() ? 0.04f : 0.25f);
                pm.h(colorMatrix, ave.I.o() ? -0.04f : -0.07f);
                Bitmap l = pm.l(bitmap, colorMatrix);
                l.setHasAlpha(false);
                ColorMatrix colorMatrix2 = new ColorMatrix();
                colorMatrix2.setSaturation(ave.I.o() ? 2.0f : 3.0f);
                pm.h(colorMatrix2, ave.I.o() ? -0.2f : -0.07f);
                Bitmap l2 = pm.l(bitmap, colorMatrix2);
                l2.setHasAlpha(false);
                bitmap.recycle();
                tw4Var.a(l, l2);
                break;
            case 6:
                i2a i2aVar = (i2a) obj3;
                View view2 = (View) obj2;
                Bitmap bitmap2 = (Bitmap) obj;
                if (view2 != null) {
                    view2.setVisibility(0);
                }
                i2aVar.f = bitmap2;
                Paint paint = new Paint(1);
                i2aVar.n = paint;
                Bitmap bitmap3 = i2aVar.f;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap3, tileMode, tileMode);
                i2aVar.h = bitmapShader;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix3 = new ColorMatrix();
                pm.i(colorMatrix3, ave.I.o() ? 0.05f : 0.25f);
                pm.h(colorMatrix3, ave.I.o() ? -0.02f : -0.04f);
                i2aVar.n.setColorFilter(new ColorMatrixColorFilter(colorMatrix3));
                i2aVar.r = new Matrix();
                break;
            case 7:
                t8a t8aVar = (t8a) obj3;
                s8d s8dVar = (s8d) obj2;
                long j5 = t8aVar.T1;
                Runnable runnable = t8aVar.a2;
                if (runnable != null) {
                    runnable.run();
                }
                t8aVar.dismiss();
                ws7.f(zhf.w0).k(ws7.V2, new Object[0]);
                pm.i3(new bv8(s8dVar, b2), 250L);
                gg7.w1(t8aVar.S1).d4.edit().putBoolean("show_gift_for_" + j5, true).putBoolean(Calendar.getInstance().get(1) + "show_gift_for_" + j5, true).apply();
                break;
            case 8:
                fba fbaVar = (fba) obj2;
                fbaVar.S = ((Long) obj).longValue();
                ((hba) obj3).q0(fbaVar);
                break;
            case 9:
                ((jfa) obj3).o0((mkb) obj2);
                break;
            case 10:
                ((tla) obj3).E0((e0d) obj2, (m8b) obj);
                break;
            case 11:
                gg7 gg7Var = (gg7) obj3;
                rx5 rx5Var = (rx5) obj2;
                e T = LaunchActivity.T();
                if (((Boolean) obj).booleanValue()) {
                    gg7Var.X4(true);
                    if (T != null) {
                        j41.b0(T).P(R.raw.chats_infotip, pm.I2(pm.S2(rf6.M0(2131745097, null), -1, 2, new ex8(T, (byte) 7), null), true)).k(true);
                    }
                    rx5Var.a(Boolean.TRUE);
                    break;
                } else if (T != null) {
                    j41.b0(T).I(R.raw.error, rf6.M0(2131754296, null), rf6.M0(2131754297, null)).j();
                    break;
                }
                break;
            case 12:
                Runnable runnable2 = (Runnable) obj3;
                e eVar = (e) obj2;
                String str4 = (String) obj;
                if ("ok".equals(str4)) {
                    runnable2.run();
                    break;
                } else if ("strong_primary".equals(str4)) {
                    runnable2.run();
                    sk.r0(eVar, rf6.M0(2131744829, null), rf6.M0(2131744825, null), null);
                    break;
                } else {
                    aoa.m0(eVar, runnable2, false);
                    break;
                }
            case 13:
                zxa zxaVar = (zxa) obj3;
                String str5 = (String) obj2;
                lrd lrdVar = (lrd) obj;
                vxa vxaVar = zxaVar.Z1;
                ec[] ecVarArr = zxaVar.q2;
                k61 k61Var = zxaVar.e2;
                if (lrdVar != null) {
                    vxaVar.setPreviewingAttributes(lrdVar.sample_attributes);
                    zxaVar.E2(1, false, null);
                    vxaVar.i(1, rf6.M0(2131750014, null), rf6.a0(null, null, 2131750015, str5), null);
                    ecVarArr[0].setText(rf6.M0(2131749732, null));
                    ecVarArr[1].setText(rf6.M0(2131749729, null));
                    ecVarArr[2].setText(rf6.M0(2131749726, null));
                    zxaVar.s2.setVisibility(8);
                    zxaVar.r2.setVisibility(8);
                    k61Var.setFilled(true);
                    k61Var.i(rf6.M0(2131747363, null), false, true);
                    k61Var.g(null, false);
                    k61Var.setOnClickListener(new mua(zxaVar, (byte) 14));
                    zxaVar.show();
                    break;
                }
                break;
            case 14:
                ((zxa) obj3).M1((bf) obj2, (etc) obj);
                break;
            case 15:
                zxa zxaVar2 = (zxa) obj3;
                jua juaVar = (jua) obj2;
                String str6 = (String) obj;
                if (str6 != null) {
                    if (!c.P(str6)) {
                        zxaVar2.U0().g0(str6, false);
                    }
                    juaVar.run();
                    break;
                }
                break;
            case 16:
                zxa zxaVar3 = (zxa) obj3;
                av6 av6Var = (av6) obj2;
                etc etcVar = (etc) obj;
                boolean z2 = (etcVar == null || etcVar.can_craft_at == 0) ? false : true;
                if (!z2) {
                    zxaVar3.v2();
                }
                av6Var.a(Boolean.valueOf(z2));
                break;
            case 17:
                ((ywa) obj2).a((fwc) obj, true);
                ((axa) obj3).e(true);
                break;
            case 18:
                axa axaVar = (axa) obj3;
                fwc fwcVar = (fwc) obj2;
                Boolean bool = (Boolean) obj;
                for (ywa ywaVar : axaVar.n) {
                    if (ywaVar != null) {
                        fwc fwcVar2 = ywaVar.r;
                        if (fwcVar2 == null) {
                            fwcVar2 = null;
                        }
                        if (fwcVar2 == fwcVar && ywaVar.n) {
                            if (bool.booleanValue()) {
                                ywaVar.c(false);
                            } else {
                                ywaVar.a(null, true);
                                axaVar.e(true);
                            }
                        }
                    }
                }
                break;
            case 19:
                exa exaVar = (exa) obj3;
                xk xkVar = (xk) obj2;
                jqd jqdVar = (jqd) obj;
                t11 t11Var = exaVar.o;
                if (t11Var != null && xkVar == exaVar.t) {
                    t11Var.c(false);
                }
                exaVar.s.remove(xkVar);
                if (jqdVar != null) {
                    exaVar.r.put(xkVar, new dxa(xkVar, jqdVar));
                    exaVar.a(true);
                    break;
                }
                break;
            case 20:
                ((rjf) obj3).a((wk) obj, new jva(obj2, (byte) 10));
                break;
            case 21:
                ncb ncbVar = (ncb) obj3;
                ((wx5) obj2).v();
                ncbVar.h(true);
                tcb tcbVar = ncbVar.d0;
                ycb ycbVar = tcbVar.Q1;
                if (ycbVar != null) {
                    ycbVar.a(new HashSet(tcbVar.t1));
                    break;
                }
                break;
            case 22:
                ncb ncbVar2 = (ncb) obj3;
                ncbVar2.d0.z1 = true;
                ((g23[]) obj2)[0].dismiss();
                ncbVar2.h(true);
                break;
            case 23:
                odb odbVar = (odb) obj3;
                yjf yjfVar = (yjf) obj2;
                Integer num = (Integer) obj;
                neb nebVar = odbVar.a;
                boolean q0 = nebVar.q0();
                int i3 = nebVar.c;
                if (q0) {
                    try {
                        nebVar.n.performHapticFeedback(3, 1);
                    } catch (Exception unused) {
                    }
                }
                nebVar.T1 = false;
                n39 n39Var = nebVar.G0;
                if (n39Var != null) {
                    n39Var.f(false);
                }
                if (nebVar.K1 != null) {
                    try {
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inJustDecodeBounds = true;
                        BitmapFactory.decodeFile(nebVar.K1.getAbsolutePath(), options);
                        i = options.outWidth;
                        try {
                            i2 = options.outHeight;
                        } catch (Exception unused2) {
                            i2 = -1;
                            if (num.intValue() != -1) {
                            }
                            if (num.intValue() != -1) {
                            }
                            bbb m = bbb.m(nebVar.K1, r5);
                            m.J0 = nebVar.z0;
                            m.K0 = nebVar.A0;
                            if (nebVar.E0.i()) {
                            }
                        }
                    } catch (Exception unused3) {
                        i = -1;
                    }
                    int i4 = num.intValue() != -1 ? 0 : 90;
                    if (num.intValue() != -1) {
                        if (i > i2) {
                            i4 = ws7.s4;
                        }
                    } else if (i2 > i && i4 != 0) {
                        i4 = 0;
                    }
                    bbb m2 = bbb.m(nebVar.K1, i4);
                    m2.J0 = nebVar.z0;
                    m2.K0 = nebVar.A0;
                    if (nebVar.E0.i()) {
                        nebVar.O1 = m2;
                        ra1.a(i3, m2);
                        nebVar.P1 = false;
                        if (yjfVar != null) {
                            yjfVar.a(new mdb(odbVar, b2));
                            break;
                        } else {
                            nebVar.J(1, true);
                            break;
                        }
                    } else {
                        nebVar.K1 = null;
                        if (nebVar.E0.l(m2)) {
                            bbb a2 = bbb.a(nebVar.E0.getLayout(), nebVar.E0.getContent());
                            nebVar.O1 = a2;
                            ra1.a(i3, a2);
                            nebVar.P1 = false;
                            if (yjfVar != null) {
                                yjfVar.a(null);
                            }
                        } else if (yjfVar != null) {
                            yjfVar.a(null);
                        }
                        nebVar.m0(true);
                        break;
                    }
                }
                break;
            case 24:
                ThemeActivity themeActivity = (ThemeActivity) obj3;
                AtomicReference atomicReference = (AtomicReference) obj2;
                themeActivity.getClass();
                if (!((Boolean) obj).booleanValue()) {
                    oia.p0 = false;
                    oia.z();
                    themeActivity.V0 = true;
                    ((Dialog) atomicReference.get()).dismiss();
                    rb9 rb9Var = themeActivity.b;
                    if (rb9Var != null && rb9Var.K && (N = rb9Var.N(themeActivity.Q)) != null) {
                        themeActivity.a.t(N, themeActivity.Q);
                        break;
                    }
                }
                break;
            case 25:
                ThemeActivity themeActivity2 = (ThemeActivity) obj3;
                q8b q8bVar = (q8b) obj2;
                themeActivity2.getClass();
                if (((Boolean) obj).booleanValue()) {
                    q8bVar.run();
                    break;
                } else {
                    j41.b0(themeActivity2).I(R.raw.error, rf6.M0(2131754296, null), rf6.M0(2131754297, null)).j();
                    break;
                }
            case 26:
                oze ozeVar = (oze) obj3;
                ize izeVar = (ize) obj2;
                Float f2 = (Float) obj;
                ozeVar.getClass();
                izeVar.i = f2.floatValue();
                hze hzeVar = ozeVar.a;
                if (hzeVar != null) {
                    hzeVar.J(f2.floatValue(), izeVar.a);
                    break;
                }
                break;
            case 27:
                hcf hcfVar = (hcf) obj3;
                String str7 = (String) obj2;
                if (((Boolean) obj).booleanValue() && str7.equals(hcfVar.f) && !hcfVar.isFinishing() && hcfVar.isLastFragment()) {
                    pm.i3(new gcf(hcfVar, str7, c == true ? 1 : 0), 900L);
                    break;
                }
                break;
            case 28:
                ((VoIPDebugToSend) obj3).lambda$done$0((lke) obj2, (k1c) obj);
                break;
            default:
                wzf wzfVar = (wzf) obj3;
                c cVar = (c) obj2;
                String str8 = (String) obj;
                wzfVar.N0.setLoading(false);
                if ("NO_LOCAL_BACKUP".equalsIgnoreCase(str8)) {
                    c2g c2gVar = new c2g();
                    c2gVar.s = cVar.G();
                    wzfVar.presentFragment(c2gVar);
                    break;
                } else if (str8 != null) {
                    j41.b0(wzfVar).g0(str8, false);
                    break;
                } else {
                    wzfVar.presentFragment(new m3g());
                    break;
                }
        }
    }
}
