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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final /* synthetic */ class co9 implements cqc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ co9(Object obj, Object obj2, byte b) {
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
    @Override // cqc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        lt6 a;
        int i;
        int i2;
        cj9 N;
        byte b = this.a;
        byte b2 = 2;
        char c = 1;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                de deVar = (de) obj2;
                Boolean bool = (Boolean) obj;
                ((go9) obj3).W1 = bool.booleanValue();
                if (bool.booleanValue()) {
                    deVar.r(400L);
                    break;
                } else {
                    deVar.dismiss();
                    break;
                }
            case 1:
                ((hn0) obj3).a((HashSet) obj2);
                break;
            case 2:
                wq9 wq9Var = (wq9) obj3;
                Object obj4 = (lt6) obj2;
                String str = (String) obj;
                if (!TextUtils.isEmpty(str)) {
                    Editable text = wq9Var.getText();
                    int spanStart = text.getSpanStart(obj4);
                    int spanEnd = text.getSpanEnd(obj4);
                    if (spanStart >= 0 && spanEnd >= 0 && (a = lt6.a(str, wq9Var.getCurrentTextColor(), bm.M(hqa.T0 + 4))) != null) {
                        boolean z = wq9Var.n2;
                        if (z) {
                            wq9Var.setLocked(false);
                        }
                        SpannableString spannableString = new SpannableString(" ");
                        spannableString.setSpan(a, 0, 1, 33);
                        int max = Math.max(0, Math.min(spanStart, wq9Var.length()));
                        text.replace(max, Math.max(max, Math.min(spanEnd, wq9Var.length())), spannableString);
                        wq9Var.setSelection(Math.min(max + 1, wq9Var.length()));
                        if (z) {
                            wq9Var.setLocked(true);
                            break;
                        }
                    }
                }
                break;
            case 3:
                sr9 sr9Var = (sr9) obj3;
                TL_iv.pageBlockMath pageblockmath = (TL_iv.pageBlockMath) obj2;
                String str2 = (String) obj;
                if (pageblockmath != null) {
                    pageblockmath.source = str2;
                    sr9Var.Q.g3.O(false);
                    break;
                } else {
                    TL_iv.pageBlockMath pageblockmath2 = new TL_iv.pageBlockMath();
                    pageblockmath2.source = str2;
                    sr9Var.Q.V1(pageblockmath2);
                    break;
                }
            case 4:
                ht9 ht9Var = (ht9) obj3;
                TL_iv.pageBlockMath pageblockmath3 = (TL_iv.pageBlockMath) obj2;
                String str3 = (String) obj;
                ht9Var.getClass();
                if (!TextUtils.equals(str3, pageblockmath3.source)) {
                    wr9 wr9Var = ht9Var.R3;
                    if (wr9Var != null) {
                        wr9Var.d();
                    }
                    pageblockmath3.source = str3;
                    ht9Var.g3.O(false);
                    wr9 wr9Var2 = ht9Var.R3;
                    if (wr9Var2 != null) {
                        wr9Var2.h();
                    }
                    ht9Var.p3.onContentChanged();
                    break;
                }
                break;
            case 5:
                c2a c2aVar = (c2a) obj3;
                xo8 xo8Var = (xo8) obj2;
                SurfaceTexture surfaceTexture = (SurfaceTexture) obj;
                if (xo8Var != null) {
                    xo8Var.a();
                }
                if (surfaceTexture != null) {
                    surfaceTexture.release();
                }
                c2aVar.a();
                break;
            case 6:
                View view = (View) obj3;
                ny4 ny4Var = (ny4) obj2;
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
                bm.i(colorMatrix, p0c.I.o() ? 0.04f : 0.25f);
                bm.h(colorMatrix, p0c.I.o() ? -0.04f : -0.07f);
                Bitmap l = bm.l(bitmap, colorMatrix);
                l.setHasAlpha(false);
                ColorMatrix colorMatrix2 = new ColorMatrix();
                colorMatrix2.setSaturation(p0c.I.o() ? 2.0f : 3.0f);
                bm.h(colorMatrix2, p0c.I.o() ? -0.2f : -0.07f);
                Bitmap l2 = bm.l(bitmap, colorMatrix2);
                l2.setHasAlpha(false);
                bitmap.recycle();
                ny4Var.a(l, l2);
                break;
            case 7:
                e9a e9aVar = (e9a) obj3;
                View view2 = (View) obj2;
                Bitmap bitmap2 = (Bitmap) obj;
                if (view2 != null) {
                    view2.setVisibility(0);
                }
                e9aVar.f = bitmap2;
                Paint paint = new Paint(1);
                e9aVar.n = paint;
                Bitmap bitmap3 = e9aVar.f;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap3, tileMode, tileMode);
                e9aVar.h = bitmapShader;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix3 = new ColorMatrix();
                bm.i(colorMatrix3, p0c.I.o() ? 0.05f : 0.25f);
                bm.h(colorMatrix3, p0c.I.o() ? -0.02f : -0.04f);
                e9aVar.n.setColorFilter(new ColorMatrixColorFilter(colorMatrix3));
                e9aVar.r = new Matrix();
                break;
            case 8:
                xfa xfaVar = (xfa) obj3;
                TLRPC.User user = (TLRPC.User) obj2;
                long j5 = xfaVar.Q1;
                Runnable runnable = xfaVar.X1;
                if (runnable != null) {
                    runnable.run();
                }
                xfaVar.dismiss();
                xw7.f(znc.t0).k(xw7.V2, new Object[0]);
                bm.h3(new m09(user, c == true ? 1 : 0), 250L);
                pk7.u1(xfaVar.P1).a4.edit().putBoolean("show_gift_for_" + j5, true).putBoolean(Calendar.getInstance().get(1) + "show_gift_for_" + j5, true).apply();
                break;
            case 9:
                nia niaVar = (nia) obj2;
                niaVar.S = ((Long) obj).longValue();
                ((pia) obj3).q0(niaVar);
                break;
            case 10:
                ((bna) obj3).h0((TLRPC.TL_attachMenuBot) obj2);
                break;
            case 11:
                ((kua) obj3).D0((TL_stories.StoryItem) obj2, (shb) obj);
                break;
            case 12:
                pk7 pk7Var = (pk7) obj3;
                b16 b16Var = (b16) obj2;
                e T = LaunchActivity.T();
                if (((Boolean) obj).booleanValue()) {
                    pk7Var.V4(true);
                    if (T != null) {
                        j41.b0(T).P(R.raw.chats_infotip, bm.H2(bm.R2(wi6.M0(2131745158, null), -1, 2, new w29(T, (byte) 7), null), true)).k(true);
                    }
                    b16Var.a(Boolean.TRUE);
                    break;
                } else if (T != null) {
                    j41.b0(T).I(R.raw.error, wi6.M0(2131754296, null), wi6.M0(2131754297, null)).j();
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
                    dk.r0(eVar, wi6.M0(2131744890, null), wi6.M0(2131744886, null), null);
                    break;
                } else {
                    mwa.f0(eVar, runnable2, false);
                    break;
                }
            case 14:
                ((o6b) obj3).L1((de) obj2, (TL_stars.SavedStarGift) obj);
                break;
            case 15:
                o6b o6bVar = (o6b) obj3;
                String str5 = (String) obj2;
                TL_stars.starGiftUpgradePreview stargiftupgradepreview = (TL_stars.starGiftUpgradePreview) obj;
                k6b k6bVar = o6bVar.W1;
                ec[] ecVarArr = o6bVar.n2;
                l61 l61Var = o6bVar.b2;
                if (stargiftupgradepreview != null) {
                    k6bVar.setPreviewingAttributes(stargiftupgradepreview.sample_attributes);
                    o6bVar.D2(1, false, null);
                    k6bVar.i(1, wi6.M0(2131750048, null), wi6.a0(null, null, 2131750049, str5), null);
                    ecVarArr[0].setText(wi6.M0(2131749766, null));
                    ecVarArr[1].setText(wi6.M0(2131749763, null));
                    ecVarArr[2].setText(wi6.M0(2131749760, null));
                    o6bVar.p2.setVisibility(8);
                    o6bVar.o2.setVisibility(8);
                    l61Var.setFilled(true);
                    l61Var.i(wi6.M0(2131747424, null), false, true);
                    l61Var.g(null, false);
                    l61Var.setOnClickListener(new v2b(o6bVar, (byte) 21));
                    o6bVar.show();
                    break;
                }
                break;
            case 16:
                o6b o6bVar2 = (o6b) obj3;
                qma qmaVar = (qma) obj2;
                String str6 = (String) obj;
                if (str6 != null) {
                    if (!c.P(str6)) {
                        o6bVar2.U0().f0(str6, false);
                    }
                    qmaVar.run();
                    break;
                }
                break;
            case 17:
                o6b o6bVar3 = (o6b) obj3;
                dv7 dv7Var = (dv7) obj2;
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj;
                boolean z2 = (savedStarGift == null || savedStarGift.can_craft_at == 0) ? false : true;
                if (!z2) {
                    o6bVar3.u2();
                }
                dv7Var.a(Boolean.valueOf(z2));
                break;
            case 18:
                ((l5b) obj2).a((TL_stars.StarGift) obj, true);
                ((n5b) obj3).e(true);
                break;
            case 19:
                n5b n5bVar = (n5b) obj3;
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj2;
                Boolean bool2 = (Boolean) obj;
                for (l5b l5bVar : n5bVar.n) {
                    if (l5bVar != null) {
                        TL_stars.StarGift starGift2 = l5bVar.r;
                        if (starGift2 == null) {
                            starGift2 = null;
                        }
                        if (starGift2 == starGift && l5bVar.n) {
                            if (bool2.booleanValue()) {
                                l5bVar.c(false);
                            } else {
                                l5bVar.a(null, true);
                                n5bVar.e(true);
                            }
                        }
                    }
                }
                break;
            case 20:
                t5b t5bVar = (t5b) obj3;
                jk jkVar = (jk) obj2;
                TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift = (TLRPC.TL_payments_paymentFormStarGift) obj;
                r11 r11Var = t5bVar.o;
                if (r11Var != null && jkVar == t5bVar.t) {
                    r11Var.c(false);
                }
                t5bVar.s.remove(jkVar);
                if (tL_payments_paymentFormStarGift != null) {
                    t5bVar.r.put(jkVar, new r5b(jkVar, tL_payments_paymentFormStarGift));
                    t5bVar.a(true);
                    break;
                }
                break;
            case 21:
                ((vpc) obj3).a((ik) obj, new jha((efa[]) obj2, (byte) 27));
                break;
            case 22:
                vlb vlbVar = (vlb) obj3;
                ((g16) obj2).v();
                vlbVar.h(true);
                bmb bmbVar = vlbVar.a0;
                hmb hmbVar = bmbVar.N1;
                if (hmbVar != null) {
                    hmbVar.a(new HashSet(bmbVar.q1));
                    break;
                }
                break;
            case 23:
                vlb vlbVar2 = (vlb) obj3;
                vlbVar2.a0.w1 = true;
                ((n43[]) obj2)[0].dismiss();
                vlbVar2.h(true);
                break;
            case 24:
                xmb xmbVar = (xmb) obj3;
                cqc cqcVar = (cqc) obj2;
                Integer num = (Integer) obj;
                xnb xnbVar = xmbVar.a;
                boolean q0 = xnbVar.q0();
                int i3 = xnbVar.c;
                if (q0) {
                    try {
                        xnbVar.n.performHapticFeedback(3, 1);
                    } catch (Exception unused) {
                    }
                }
                xnbVar.Q1 = false;
                rd1 rd1Var = xnbVar.D0;
                if (rd1Var != null) {
                    rd1Var.g(false);
                }
                if (xnbVar.H1 != null) {
                    try {
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inJustDecodeBounds = true;
                        BitmapFactory.decodeFile(xnbVar.H1.getAbsolutePath(), options);
                        i = options.outWidth;
                        try {
                            i2 = options.outHeight;
                        } catch (Exception unused2) {
                            i2 = -1;
                            if (num.intValue() != -1) {
                            }
                            if (num.intValue() != -1) {
                            }
                            hkb m = hkb.m(xnbVar.H1, r5);
                            m.J0 = xnbVar.w0;
                            m.K0 = xnbVar.x0;
                            if (xnbVar.B0.i()) {
                            }
                        }
                    } catch (Exception unused3) {
                        i = -1;
                    }
                    int i4 = num.intValue() != -1 ? 0 : 90;
                    if (num.intValue() != -1) {
                        if (i > i2) {
                            i4 = xw7.s4;
                        }
                    } else if (i2 > i && i4 != 0) {
                        i4 = 0;
                    }
                    hkb m2 = hkb.m(xnbVar.H1, i4);
                    m2.J0 = xnbVar.w0;
                    m2.K0 = xnbVar.x0;
                    if (xnbVar.B0.i()) {
                        xnbVar.L1 = m2;
                        dmb.a(i3, m2);
                        xnbVar.M1 = false;
                        if (cqcVar != null) {
                            cqcVar.a(new vmb(xmbVar, b2));
                            break;
                        } else {
                            xnbVar.J(1, true);
                            break;
                        }
                    } else {
                        xnbVar.H1 = null;
                        if (xnbVar.B0.l(m2)) {
                            hkb a2 = hkb.a(xnbVar.B0.getLayout(), xnbVar.B0.getContent());
                            xnbVar.L1 = a2;
                            dmb.a(i3, a2);
                            xnbVar.M1 = false;
                            if (cqcVar != null) {
                                cqcVar.a(null);
                            }
                        } else if (cqcVar != null) {
                            cqcVar.a(null);
                        }
                        xnbVar.m0(true);
                        break;
                    }
                }
                break;
            case 25:
                ThemeActivity themeActivity = (ThemeActivity) obj3;
                AtomicReference atomicReference = (AtomicReference) obj2;
                themeActivity.getClass();
                if (!((Boolean) obj).booleanValue()) {
                    hqa.p0 = false;
                    hqa.z();
                    themeActivity.S0 = true;
                    ((Dialog) atomicReference.get()).dismiss();
                    bi9 bi9Var = themeActivity.b;
                    if (bi9Var != null && bi9Var.H && (N = bi9Var.N(themeActivity.N)) != null) {
                        themeActivity.a.t(N, themeActivity.N);
                        break;
                    }
                }
                break;
            case 26:
                ThemeActivity themeActivity2 = (ThemeActivity) obj3;
                ijb ijbVar = (ijb) obj2;
                themeActivity2.getClass();
                if (((Boolean) obj).booleanValue()) {
                    ijbVar.run();
                    break;
                } else {
                    j41.b0(themeActivity2).I(R.raw.error, wi6.M0(2131754296, null), wi6.M0(2131754297, null)).j();
                    break;
                }
            case 27:
                m5c m5cVar = (m5c) obj3;
                g5c g5cVar = (g5c) obj2;
                Float f2 = (Float) obj;
                m5cVar.getClass();
                g5cVar.i = f2.floatValue();
                f5c f5cVar = m5cVar.a;
                if (f5cVar != null) {
                    f5cVar.H(f2.floatValue(), g5cVar.a);
                    break;
                }
                break;
            case 28:
                ((VoIPDebugToSend) obj3).lambda$done$0((TLMethod_phone_saveCallDebug) obj2, (TLRPC.InputFile) obj);
                break;
            default:
                s4d s4dVar = (s4d) obj3;
                c cVar = (c) obj2;
                String str7 = (String) obj;
                s4dVar.K0.setLoading(false);
                if ("NO_LOCAL_BACKUP".equalsIgnoreCase(str7)) {
                    b7d b7dVar = new b7d();
                    b7dVar.s = cVar.G();
                    s4dVar.presentFragment(b7dVar);
                    break;
                } else if (str7 != null) {
                    j41.b0(s4dVar).f0(str7, false);
                    break;
                } else {
                    s4dVar.presentFragment(new m8d());
                    break;
                }
        }
    }
}
