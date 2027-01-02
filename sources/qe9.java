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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class qe9 implements xjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ qe9(Object obj, Object obj2, byte b) {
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
    @Override // xjf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        nn6 a;
        int i;
        int i2;
        z89 N;
        byte b = this.a;
        byte b2 = 2;
        char c = 1;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                ((rn0) obj3).a((HashSet) obj2);
                break;
            case 1:
                kg9 kg9Var = (kg9) obj3;
                Object obj4 = (nn6) obj2;
                String str = (String) obj;
                if (!TextUtils.isEmpty(str)) {
                    Editable text = kg9Var.getText();
                    int spanStart = text.getSpanStart(obj4);
                    int spanEnd = text.getSpanEnd(obj4);
                    if (spanStart >= 0 && spanEnd >= 0 && (a = nn6.a(str, kg9Var.getCurrentTextColor(), pm.M(yda.S0 + 4))) != null) {
                        boolean z = kg9Var.q2;
                        if (z) {
                            kg9Var.setLocked(false);
                        }
                        SpannableString spannableString = new SpannableString(" ");
                        spannableString.setSpan(a, 0, 1, 33);
                        int max = Math.max(0, Math.min(spanStart, kg9Var.length()));
                        text.replace(max, Math.max(max, Math.min(spanEnd, kg9Var.length())), spannableString);
                        kg9Var.setSelection(Math.min(max + 1, kg9Var.length()));
                        if (z) {
                            kg9Var.setLocked(true);
                            break;
                        }
                    }
                }
                break;
            case 2:
                ch9 ch9Var = (ch9) obj3;
                xjc xjcVar = (xjc) obj2;
                String str2 = (String) obj;
                if (xjcVar != null) {
                    xjcVar.source = str2;
                    ch9Var.T.j3.O(false);
                    break;
                } else {
                    xjc xjcVar2 = new xjc();
                    xjcVar2.source = str2;
                    ch9Var.T.W1(xjcVar2);
                    break;
                }
            case 3:
                ni9 ni9Var = (ni9) obj3;
                xjc xjcVar3 = (xjc) obj2;
                String str3 = (String) obj;
                ni9Var.getClass();
                if (!TextUtils.equals(str3, xjcVar3.source)) {
                    gh9 gh9Var = ni9Var.U3;
                    if (gh9Var != null) {
                        gh9Var.d();
                    }
                    xjcVar3.source = str3;
                    ni9Var.j3.O(false);
                    gh9 gh9Var2 = ni9Var.U3;
                    if (gh9Var2 != null) {
                        gh9Var2.h();
                    }
                    ni9Var.s3.onContentChanged();
                    break;
                }
                break;
            case 4:
                ar9 ar9Var = (ar9) obj3;
                zg8 zg8Var = (zg8) obj2;
                SurfaceTexture surfaceTexture = (SurfaceTexture) obj;
                if (zg8Var != null) {
                    zg8Var.a();
                }
                if (surfaceTexture != null) {
                    surfaceTexture.release();
                }
                ar9Var.a();
                break;
            case 5:
                View view = (View) obj3;
                zu4 zu4Var = (zu4) obj2;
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
                pm.i(colorMatrix, eve.I.o() ? 0.04f : 0.25f);
                pm.h(colorMatrix, eve.I.o() ? -0.04f : -0.07f);
                Bitmap l = pm.l(bitmap, colorMatrix);
                l.setHasAlpha(false);
                ColorMatrix colorMatrix2 = new ColorMatrix();
                colorMatrix2.setSaturation(eve.I.o() ? 2.0f : 3.0f);
                pm.h(colorMatrix2, eve.I.o() ? -0.2f : -0.07f);
                Bitmap l2 = pm.l(bitmap, colorMatrix2);
                l2.setHasAlpha(false);
                bitmap.recycle();
                zu4Var.a(l, l2);
                break;
            case 6:
                yx9 yx9Var = (yx9) obj3;
                View view2 = (View) obj2;
                Bitmap bitmap2 = (Bitmap) obj;
                if (view2 != null) {
                    view2.setVisibility(0);
                }
                yx9Var.f = bitmap2;
                Paint paint = new Paint(1);
                yx9Var.n = paint;
                Bitmap bitmap3 = yx9Var.f;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap3, tileMode, tileMode);
                yx9Var.h = bitmapShader;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix3 = new ColorMatrix();
                pm.i(colorMatrix3, eve.I.o() ? 0.05f : 0.25f);
                pm.h(colorMatrix3, eve.I.o() ? -0.02f : -0.04f);
                yx9Var.n.setColorFilter(new ColorMatrixColorFilter(colorMatrix3));
                yx9Var.r = new Matrix();
                break;
            case 7:
                h4a h4aVar = (h4a) obj3;
                w8d w8dVar = (w8d) obj2;
                long j5 = h4aVar.T1;
                Runnable runnable = h4aVar.a2;
                if (runnable != null) {
                    runnable.run();
                }
                h4aVar.dismiss();
                jq7.f(yhf.w0).k(jq7.V2, new Object[0]);
                pm.i3(new yr8(w8dVar, b2), 250L);
                rd7.w1(h4aVar.S1).d4.edit().putBoolean("show_gift_for_" + j5, true).putBoolean(Calendar.getInstance().get(1) + "show_gift_for_" + j5, true).apply();
                break;
            case 8:
                s6a s6aVar = (s6a) obj2;
                s6aVar.S = ((Long) obj).longValue();
                ((u6a) obj3).q0(s6aVar);
                break;
            case 9:
                ((xaa) obj3).n0((efb) obj2);
                break;
            case 10:
                ((yga) obj3).E0((i0d) obj2, (h3b) obj);
                break;
            case 11:
                rd7 rd7Var = (rd7) obj3;
                pv5 pv5Var = (pv5) obj2;
                e T = LaunchActivity.T();
                if (((Boolean) obj).booleanValue()) {
                    rd7Var.X4(true);
                    if (T != null) {
                        d41.b0(T).P(R.raw.chats_infotip, pm.I2(pm.S2(md6.M0(2131745097, null), -1, 2, new yt8(T, (byte) 7), null), true)).k(true);
                    }
                    pv5Var.a(Boolean.TRUE);
                    break;
                } else if (T != null) {
                    d41.b0(T).I(R.raw.error, md6.M0(2131754296, null), md6.M0(2131754297, null)).j();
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
                    sk.r0(eVar, md6.M0(2131744829, null), md6.M0(2131744825, null), null);
                    break;
                } else {
                    eja.l0(eVar, runnable2, false);
                    break;
                }
            case 13:
                bta btaVar = (bta) obj3;
                String str5 = (String) obj2;
                qrd qrdVar = (qrd) obj;
                xsa xsaVar = btaVar.Z1;
                ec[] ecVarArr = btaVar.q2;
                e61 e61Var = btaVar.e2;
                if (qrdVar != null) {
                    xsaVar.setPreviewingAttributes(qrdVar.sample_attributes);
                    btaVar.E2(1, false, null);
                    xsaVar.i(1, md6.M0(2131750014, null), md6.a0(null, null, 2131750015, str5), null);
                    ecVarArr[0].setText(md6.M0(2131749732, null));
                    ecVarArr[1].setText(md6.M0(2131749729, null));
                    ecVarArr[2].setText(md6.M0(2131749726, null));
                    btaVar.s2.setVisibility(8);
                    btaVar.r2.setVisibility(8);
                    e61Var.setFilled(true);
                    e61Var.i(md6.M0(2131747363, null), false, true);
                    e61Var.g(null, false);
                    e61Var.setOnClickListener(new ppa(btaVar, (byte) 16));
                    btaVar.show();
                    break;
                }
                break;
            case 14:
                ((bta) obj3).M1((bf) obj2, (btc) obj);
                break;
            case 15:
                bta btaVar2 = (bta) obj3;
                npa npaVar = (npa) obj2;
                String str6 = (String) obj;
                if (str6 != null) {
                    if (!c.P(str6)) {
                        btaVar2.U0().g0(str6, false);
                    }
                    npaVar.run();
                    break;
                }
                break;
            case 16:
                bta btaVar3 = (bta) obj3;
                rq6 rq6Var = (rq6) obj2;
                btc btcVar = (btc) obj;
                boolean z2 = (btcVar == null || btcVar.can_craft_at == 0) ? false : true;
                if (!z2) {
                    btaVar3.v2();
                }
                rq6Var.a(Boolean.valueOf(z2));
                break;
            case 17:
                ((bsa) obj2).a((cwc) obj, true);
                ((dsa) obj3).e(true);
                break;
            case 18:
                dsa dsaVar = (dsa) obj3;
                cwc cwcVar = (cwc) obj2;
                Boolean bool = (Boolean) obj;
                for (bsa bsaVar : dsaVar.n) {
                    if (bsaVar != null) {
                        cwc cwcVar2 = bsaVar.r;
                        if (cwcVar2 == null) {
                            cwcVar2 = null;
                        }
                        if (cwcVar2 == cwcVar && bsaVar.n) {
                            if (bool.booleanValue()) {
                                bsaVar.c(false);
                            } else {
                                bsaVar.a(null, true);
                                dsaVar.e(true);
                            }
                        }
                    }
                }
                break;
            case 19:
                hsa hsaVar = (hsa) obj3;
                xk xkVar = (xk) obj2;
                oqd oqdVar = (oqd) obj;
                o11 o11Var = hsaVar.o;
                if (o11Var != null && xkVar == hsaVar.t) {
                    o11Var.c(false);
                }
                hsaVar.s.remove(xkVar);
                if (oqdVar != null) {
                    hsaVar.r.put(xkVar, new gsa(xkVar, oqdVar));
                    hsaVar.a(true);
                    break;
                }
                break;
            case 20:
                ((qjf) obj3).a((wk) obj, new kqa(obj2, (byte) 9));
                break;
            case 21:
                e7b e7bVar = (e7b) obj3;
                ((uv5) obj2).v();
                e7bVar.h(true);
                j7b j7bVar = e7bVar.d0;
                o7b o7bVar = j7bVar.Q1;
                if (o7bVar != null) {
                    o7bVar.a(new HashSet(j7bVar.t1));
                    break;
                }
                break;
            case 22:
                e7b e7bVar2 = (e7b) obj3;
                e7bVar2.d0.z1 = true;
                ((d13[]) obj2)[0].dismiss();
                e7bVar2.h(true);
                break;
            case 23:
                f8b f8bVar = (f8b) obj3;
                xjf xjfVar = (xjf) obj2;
                Integer num = (Integer) obj;
                e9b e9bVar = f8bVar.a;
                boolean q0 = e9bVar.q0();
                int i3 = e9bVar.c;
                if (q0) {
                    try {
                        e9bVar.n.performHapticFeedback(3, 1);
                    } catch (Exception unused) {
                    }
                }
                e9bVar.T1 = false;
                e09 e09Var = e9bVar.G0;
                if (e09Var != null) {
                    e09Var.f(false);
                }
                if (e9bVar.K1 != null) {
                    try {
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inJustDecodeBounds = true;
                        BitmapFactory.decodeFile(e9bVar.K1.getAbsolutePath(), options);
                        i = options.outWidth;
                        try {
                            i2 = options.outHeight;
                        } catch (Exception unused2) {
                            i2 = -1;
                            if (num.intValue() != -1) {
                            }
                            if (num.intValue() != -1) {
                            }
                            s5b m = s5b.m(e9bVar.K1, r5);
                            m.J0 = e9bVar.z0;
                            m.K0 = e9bVar.A0;
                            if (e9bVar.E0.i()) {
                            }
                        }
                    } catch (Exception unused3) {
                        i = -1;
                    }
                    int i4 = num.intValue() != -1 ? 0 : 90;
                    if (num.intValue() != -1) {
                        if (i > i2) {
                            i4 = jq7.s4;
                        }
                    } else if (i2 > i && i4 != 0) {
                        i4 = 0;
                    }
                    s5b m2 = s5b.m(e9bVar.K1, i4);
                    m2.J0 = e9bVar.z0;
                    m2.K0 = e9bVar.A0;
                    if (e9bVar.E0.i()) {
                        e9bVar.O1 = m2;
                        la1.a(i3, m2);
                        e9bVar.P1 = false;
                        if (xjfVar != null) {
                            xjfVar.a(new d8b(f8bVar, b2));
                            break;
                        } else {
                            e9bVar.J(1, true);
                            break;
                        }
                    } else {
                        e9bVar.K1 = null;
                        if (e9bVar.E0.l(m2)) {
                            s5b a2 = s5b.a(e9bVar.E0.getLayout(), e9bVar.E0.getContent());
                            e9bVar.O1 = a2;
                            la1.a(i3, a2);
                            e9bVar.P1 = false;
                            if (xjfVar != null) {
                                xjfVar.a(null);
                            }
                        } else if (xjfVar != null) {
                            xjfVar.a(null);
                        }
                        e9bVar.m0(true);
                        break;
                    }
                }
                break;
            case 24:
                ThemeActivity themeActivity = (ThemeActivity) obj3;
                AtomicReference atomicReference = (AtomicReference) obj2;
                themeActivity.getClass();
                if (!((Boolean) obj).booleanValue()) {
                    yda.p0 = false;
                    yda.z();
                    themeActivity.V0 = true;
                    ((Dialog) atomicReference.get()).dismiss();
                    a89 a89Var = themeActivity.b;
                    if (a89Var != null && a89Var.K && (N = a89Var.N(themeActivity.Q)) != null) {
                        themeActivity.a.t(N, themeActivity.Q);
                        break;
                    }
                }
                break;
            case 25:
                ThemeActivity themeActivity2 = (ThemeActivity) obj3;
                l3b l3bVar = (l3b) obj2;
                themeActivity2.getClass();
                if (((Boolean) obj).booleanValue()) {
                    l3bVar.run();
                    break;
                } else {
                    d41.b0(themeActivity2).I(R.raw.error, md6.M0(2131754296, null), md6.M0(2131754297, null)).j();
                    break;
                }
            case 26:
                sze szeVar = (sze) obj3;
                mze mzeVar = (mze) obj2;
                Float f2 = (Float) obj;
                szeVar.getClass();
                mzeVar.i = f2.floatValue();
                lze lzeVar = szeVar.a;
                if (lzeVar != null) {
                    lzeVar.o0(f2.floatValue(), mzeVar.a);
                    break;
                }
                break;
            case 27:
                icf icfVar = (icf) obj3;
                String str7 = (String) obj2;
                if (((Boolean) obj).booleanValue() && str7.equals(icfVar.f) && !icfVar.isFinishing() && icfVar.isLastFragment()) {
                    pm.i3(new hcf(icfVar, str7, c == true ? 1 : 0), 900L);
                    break;
                }
                break;
            case 28:
                ((VoIPDebugToSend) obj3).lambda$done$0((tke) obj2, (qzb) obj);
                break;
            default:
                szf szfVar = (szf) obj3;
                c cVar = (c) obj2;
                String str8 = (String) obj;
                szfVar.N0.setLoading(false);
                if ("NO_LOCAL_BACKUP".equalsIgnoreCase(str8)) {
                    y1g y1gVar = new y1g();
                    y1gVar.s = cVar.G();
                    szfVar.presentFragment(y1gVar);
                    break;
                } else if (str8 != null) {
                    d41.b0(szfVar).g0(str8, false);
                    break;
                } else {
                    szfVar.presentFragment(new j3g());
                    break;
                }
        }
    }
}
