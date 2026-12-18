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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class tv9 implements yvc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ tv9(Object obj, Object obj2, byte b) {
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
    @Override // yvc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        cy6 a;
        int i;
        int i2;
        co9 N;
        byte b = this.a;
        byte b2 = 2;
        byte b3 = 1;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                yv9 yv9Var = (yv9) obj3;
                cy6 cy6Var = (cy6) obj2;
                String str = (String) obj;
                if (!TextUtils.isEmpty(str)) {
                    Editable text = yv9Var.getText();
                    int spanStart = text.getSpanStart(cy6Var);
                    int spanEnd = text.getSpanEnd(cy6Var);
                    if (spanStart >= 0 && spanEnd >= 0 && (a = cy6.a(str, yv9Var.getCurrentTextColor(), cm.M(hwa.S0 + 4))) != null) {
                        boolean z = yv9Var.q2;
                        if (z) {
                            yv9Var.setLocked(false);
                        }
                        SpannableString spannableString = new SpannableString(" ");
                        spannableString.setSpan(a, 0, 1, 33);
                        int max = Math.max(0, Math.min(spanStart, yv9Var.length()));
                        text.replace(max, Math.max(max, Math.min(spanEnd, yv9Var.length())), spannableString);
                        yv9Var.setSelection(Math.min(max + 1, yv9Var.length()));
                        if (z) {
                            yv9Var.setLocked(true);
                            break;
                        }
                    }
                }
                break;
            case 1:
                tw9 tw9Var = (tw9) obj3;
                TL_iv.pageBlockMath pageblockmath = (TL_iv.pageBlockMath) obj2;
                String str2 = (String) obj;
                if (pageblockmath != null) {
                    pageblockmath.source = str2;
                    tw9Var.T.k3.O(false);
                    break;
                } else {
                    TL_iv.pageBlockMath pageblockmath2 = new TL_iv.pageBlockMath();
                    pageblockmath2.source = str2;
                    tw9Var.T.U1(pageblockmath2);
                    break;
                }
            case 2:
                ky9 ky9Var = (ky9) obj3;
                TL_iv.pageBlockMath pageblockmath3 = (TL_iv.pageBlockMath) obj2;
                String str3 = (String) obj;
                ky9Var.getClass();
                if (!TextUtils.equals(str3, pageblockmath3.source)) {
                    xw9 xw9Var = ky9Var.V3;
                    if (xw9Var != null) {
                        xw9Var.d();
                    }
                    pageblockmath3.source = str3;
                    ky9Var.k3.O(false);
                    xw9 xw9Var2 = ky9Var.V3;
                    if (xw9Var2 != null) {
                        xw9Var2.h();
                    }
                    ky9Var.t3.onContentChanged();
                    break;
                }
                break;
            case 3:
                v7a v7aVar = (v7a) obj3;
                xt8 xt8Var = (xt8) obj2;
                SurfaceTexture surfaceTexture = (SurfaceTexture) obj;
                if (xt8Var != null) {
                    xt8Var.a();
                }
                if (surfaceTexture != null) {
                    surfaceTexture.release();
                }
                v7aVar.b();
                break;
            case 4:
                View view = (View) obj3;
                k25 k25Var = (k25) obj2;
                Bitmap bitmap = (Bitmap) obj;
                if (view.getWidth() > 0 && view.getHeight() > 0) {
                    int[] iArr = new int[2];
                    view.getLocationOnScreen(iArr);
                    float f = iArr[0];
                    Point point = cm.q;
                    int j = Utilities.j((int) ((f / point.x) * bitmap.getWidth()), bitmap.getWidth(), 0);
                    int j2 = Utilities.j((int) ((iArr[1] / ((point.y + cm.m) + cm.n)) * bitmap.getHeight()), bitmap.getHeight(), 0);
                    int j3 = Utilities.j((int) ((view.getWidth() / point.x) * bitmap.getWidth()), bitmap.getWidth() - j, 0);
                    int j4 = Utilities.j((int) ((view.getHeight() / ((point.y + cm.m) + cm.n)) * bitmap.getHeight()), bitmap.getHeight() - j2, 0);
                    if ((j != 0 || j2 != 0 || j3 != bitmap.getWidth() || j4 != bitmap.getHeight()) && j3 > 0 && j4 > 0) {
                        bitmap = Bitmap.createBitmap(bitmap, j, j2, j3, j4);
                    }
                }
                ColorMatrix colorMatrix = new ColorMatrix();
                cm.i(colorMatrix, j6c.I.o() ? 0.04f : 0.25f);
                cm.h(colorMatrix, j6c.I.o() ? -0.04f : -0.07f);
                Bitmap l = cm.l(bitmap, colorMatrix);
                l.setHasAlpha(false);
                ColorMatrix colorMatrix2 = new ColorMatrix();
                colorMatrix2.setSaturation(j6c.I.o() ? 2.0f : 3.0f);
                cm.h(colorMatrix2, j6c.I.o() ? -0.2f : -0.07f);
                Bitmap l2 = cm.l(bitmap, colorMatrix2);
                l2.setHasAlpha(false);
                bitmap.recycle();
                k25Var.a(l, l2);
                break;
            case 5:
                zea zeaVar = (zea) obj3;
                View view2 = (View) obj2;
                Bitmap bitmap2 = (Bitmap) obj;
                if (view2 != null) {
                    view2.setVisibility(0);
                }
                zeaVar.f = bitmap2;
                Paint paint = new Paint(1);
                zeaVar.n = paint;
                Bitmap bitmap3 = zeaVar.f;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap3, tileMode, tileMode);
                zeaVar.h = bitmapShader;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix3 = new ColorMatrix();
                cm.i(colorMatrix3, j6c.I.o() ? 0.05f : 0.25f);
                cm.h(colorMatrix3, j6c.I.o() ? -0.02f : -0.04f);
                zeaVar.n.setColorFilter(new ColorMatrixColorFilter(colorMatrix3));
                zeaVar.r = new Matrix();
                break;
            case 6:
                wla wlaVar = (wla) obj3;
                TLRPC.User user = (TLRPC.User) obj2;
                long j5 = wlaVar.T1;
                Runnable runnable = wlaVar.a2;
                if (runnable != null) {
                    runnable.run();
                }
                wlaVar.dismiss();
                v18.f(ztc.w0).k(v18.V2, new Object[0]);
                cm.g3(new o59(user, b3), 250L);
                ep7.s1(wlaVar.S1).d4.edit().putBoolean("show_gift_for_" + j5, true).putBoolean(Calendar.getInstance().get(1) + "show_gift_for_" + j5, true).apply();
                break;
            case 7:
                loa loaVar = (loa) obj2;
                loaVar.S = ((Long) obj).longValue();
                ((noa) obj3).q0(loaVar);
                break;
            case 8:
                ((ata) obj3).o0((TLRPC.TL_attachMenuBot) obj2);
                break;
            case 9:
                ((m0b) obj3).C0((TL_stories.StoryItem) obj2, (pnb) obj);
                break;
            case 10:
                ep7 ep7Var = (ep7) obj3;
                t56 t56Var = (t56) obj2;
                e S = LaunchActivity.S();
                if (((Boolean) obj).booleanValue()) {
                    ep7Var.T4(true);
                    if (S != null) {
                        d51.b0(S).P(R.raw.chats_infotip, cm.G2(cm.Q2(on6.M0(2131745172, null), -1, 2, new c89(S, (byte) 7), null), true)).k(true);
                    }
                    t56Var.a(Boolean.TRUE);
                    break;
                } else if (S != null) {
                    d51.b0(S).I(R.raw.error, on6.M0(2131754296, null), on6.M0(2131754297, null)).j();
                    break;
                }
                break;
            case 11:
                ((pcb) obj3).J1((ee) obj2, (TL_stars.SavedStarGift) obj);
                break;
            case 12:
                pcb pcbVar = (pcb) obj3;
                String str4 = (String) obj2;
                TL_stars.starGiftUpgradePreview stargiftupgradepreview = (TL_stars.starGiftUpgradePreview) obj;
                lcb lcbVar = pcbVar.Z1;
                ec[] ecVarArr = pcbVar.q2;
                f71 f71Var = pcbVar.e2;
                if (stargiftupgradepreview != null) {
                    lcbVar.setPreviewingAttributes(stargiftupgradepreview.sample_attributes);
                    pcbVar.z2(1, false, null);
                    lcbVar.i(1, on6.M0(2131750061, null), on6.a0(null, null, 2131750062, str4), null);
                    ecVarArr[0].setText(on6.M0(2131749779, null));
                    ecVarArr[1].setText(on6.M0(2131749776, null));
                    ecVarArr[2].setText(on6.M0(2131749773, null));
                    pcbVar.s2.setVisibility(8);
                    pcbVar.r2.setVisibility(8);
                    f71Var.setFilled(true);
                    f71Var.i(on6.M0(2131747437, null), false, true);
                    f71Var.g(null, false);
                    f71Var.setOnClickListener(new v8b(pcbVar, (byte) 21));
                    pcbVar.show();
                    break;
                }
                break;
            case 13:
                ((mbb) obj2).a((TL_stars.StarGift) obj, true);
                ((obb) obj3).e(true);
                break;
            case 14:
                obb obbVar = (obb) obj3;
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj2;
                Boolean bool = (Boolean) obj;
                for (mbb mbbVar : obbVar.n) {
                    if (mbbVar != null) {
                        TL_stars.StarGift starGift2 = mbbVar.r;
                        if (starGift2 == null) {
                            starGift2 = null;
                        }
                        if (starGift2 == starGift && mbbVar.n) {
                            if (bool.booleanValue()) {
                                mbbVar.c(false);
                            } else {
                                mbbVar.a(null, true);
                                obbVar.e(true);
                            }
                        }
                    }
                }
                break;
            case 15:
                ubb ubbVar = (ubb) obj3;
                kk kkVar = (kk) obj2;
                TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift = (TLRPC.TL_payments_paymentFormStarGift) obj;
                k21 k21Var = ubbVar.o;
                if (k21Var != null && kkVar == ubbVar.t) {
                    k21Var.c(false);
                }
                ubbVar.s.remove(kkVar);
                if (tL_payments_paymentFormStarGift != null) {
                    ubbVar.r.put(kkVar, new sbb(kkVar, tL_payments_paymentFormStarGift));
                    ubbVar.a(true);
                    break;
                }
                break;
            case 16:
                ((rvc) obj3).a((jk) obj, new ibb(obj2, (byte) 5));
                break;
            case 17:
                prb prbVar = (prb) obj3;
                ((y56) obj2).v();
                prbVar.h(true);
                urb urbVar = prbVar.d0;
                asb asbVar = urbVar.Q1;
                if (asbVar != null) {
                    asbVar.a(new HashSet(urbVar.t1));
                    break;
                }
                break;
            case 18:
                prb prbVar2 = (prb) obj3;
                prbVar2.d0.z1 = true;
                ((v53[]) obj2)[0].dismiss();
                prbVar2.h(true);
                break;
            case 19:
                rsb rsbVar = (rsb) obj3;
                yvc yvcVar = (yvc) obj2;
                Integer num = (Integer) obj;
                qtb qtbVar = rsbVar.a;
                boolean q0 = qtbVar.q0();
                int i3 = qtbVar.c;
                if (q0) {
                    try {
                        qtbVar.n.performHapticFeedback(3, 1);
                    } catch (Exception unused) {
                    }
                }
                qtbVar.T1 = false;
                le1 le1Var = qtbVar.G0;
                if (le1Var != null) {
                    le1Var.h(false);
                }
                if (qtbVar.K1 != null) {
                    try {
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inJustDecodeBounds = true;
                        BitmapFactory.decodeFile(qtbVar.K1.getAbsolutePath(), options);
                        i = options.outWidth;
                        try {
                            i2 = options.outHeight;
                        } catch (Exception unused2) {
                            i2 = -1;
                            if (num.intValue() != -1) {
                            }
                            if (num.intValue() != -1) {
                            }
                            aqb m = aqb.m(qtbVar.K1, r5);
                            m.J0 = qtbVar.z0;
                            m.K0 = qtbVar.A0;
                            if (qtbVar.E0.i()) {
                            }
                        }
                    } catch (Exception unused3) {
                        i = -1;
                    }
                    int i4 = num.intValue() != -1 ? 0 : 90;
                    if (num.intValue() != -1) {
                        if (i > i2) {
                            i4 = v18.s4;
                        }
                    } else if (i2 > i && i4 != 0) {
                        i4 = 0;
                    }
                    aqb m2 = aqb.m(qtbVar.K1, i4);
                    m2.J0 = qtbVar.z0;
                    m2.K0 = qtbVar.A0;
                    if (qtbVar.E0.i()) {
                        qtbVar.O1 = m2;
                        wrb.a(i3, m2);
                        qtbVar.P1 = false;
                        if (yvcVar != null) {
                            yvcVar.a(new psb(rsbVar, b2));
                            break;
                        } else {
                            qtbVar.J(1, true);
                            break;
                        }
                    } else {
                        qtbVar.K1 = null;
                        if (qtbVar.E0.l(m2)) {
                            aqb a2 = aqb.a(qtbVar.E0.getLayout(), qtbVar.E0.getContent());
                            qtbVar.O1 = a2;
                            wrb.a(i3, a2);
                            qtbVar.P1 = false;
                            if (yvcVar != null) {
                                yvcVar.a(null);
                            }
                        } else if (yvcVar != null) {
                            yvcVar.a(null);
                        }
                        qtbVar.m0(true);
                        break;
                    }
                }
                break;
            case 20:
                ThemeActivity themeActivity = (ThemeActivity) obj3;
                AtomicReference atomicReference = (AtomicReference) obj2;
                themeActivity.getClass();
                if (!((Boolean) obj).booleanValue()) {
                    hwa.q0 = false;
                    hwa.x();
                    themeActivity.V0 = true;
                    ((Dialog) atomicReference.get()).dismiss();
                    bn9 bn9Var = themeActivity.b;
                    if (bn9Var != null && bn9Var.K && (N = bn9Var.N(themeActivity.Q)) != null) {
                        themeActivity.a.t(N, themeActivity.Q);
                        break;
                    }
                }
                break;
            case 21:
                ThemeActivity themeActivity2 = (ThemeActivity) obj3;
                hob hobVar = (hob) obj2;
                themeActivity2.getClass();
                if (((Boolean) obj).booleanValue()) {
                    hobVar.run();
                    break;
                } else {
                    d51.b0(themeActivity2).I(R.raw.error, on6.M0(2131754296, null), on6.M0(2131754297, null)).j();
                    break;
                }
            case 22:
                fbc fbcVar = (fbc) obj3;
                abc abcVar = (abc) obj2;
                Float f2 = (Float) obj;
                fbcVar.getClass();
                abcVar.i = f2.floatValue();
                zac zacVar = fbcVar.a;
                if (zacVar != null) {
                    zacVar.R(f2.floatValue(), abcVar.a);
                    break;
                }
                break;
            case 23:
                ((VoIPDebugToSend) obj3).lambda$done$0((TL_phone.saveCallDebug) obj2, (TLRPC.InputFile) obj);
                break;
            case 24:
                vbd vbdVar = (vbd) obj3;
                c cVar = (c) obj2;
                String str5 = (String) obj;
                vbdVar.N0.setLoading(false);
                if ("NO_LOCAL_BACKUP".equalsIgnoreCase(str5)) {
                    ced cedVar = new ced();
                    cedVar.s = cVar.E();
                    vbdVar.presentFragment(cedVar);
                    break;
                } else if (str5 != null) {
                    d51.b0(vbdVar).f0(str5, false);
                    break;
                } else {
                    vbdVar.presentFragment(new nfd());
                    break;
                }
            case 25:
                ced cedVar2 = (ced) obj3;
                c cVar2 = (c) obj2;
                String str6 = (String) obj;
                cedVar2.d.setLoading(false);
                if (str6 != null) {
                    d51.b0(cedVar2).f0(str6, false);
                    break;
                } else {
                    cedVar2.finishFragment();
                    cVar2.W();
                    break;
                }
            case 26:
                jed jedVar = (jed) obj3;
                e eVar = (e) obj2;
                String str7 = (String) obj;
                if (str7 != null) {
                    d51.b0(jedVar).f0(str7, false);
                    break;
                } else {
                    jedVar.finishFragment();
                    if (eVar instanceof vbd) {
                        cm.g3(new c89(eVar, (byte) 10), 300L);
                        break;
                    }
                }
                break;
            case 27:
                nfd nfdVar = (nfd) obj3;
                String str8 = (String) obj;
                nfdVar.getClass();
                ((yvc) obj2).a(str8);
                if (str8 == null && !nfdVar.r) {
                    if (nfdVar.getParentLayout() != null) {
                        for (e eVar2 : nfdVar.getParentLayout().getFragmentStack()) {
                            if (eVar2 instanceof vbd) {
                                ((vbd) eVar2).e1();
                            }
                        }
                    }
                    nfdVar.finishFragment();
                    break;
                }
                break;
            case 28:
                ((egd) obj3).k0((TL_wallet.tonConnectSession) obj2, (yvc) obj);
                break;
            default:
                uid uidVar = (uid) obj3;
                n21 n21Var = (n21) obj;
                ((sr5[]) obj2)[0].finishFragment();
                wt wtVar = uidVar.f;
                if (wtVar != null) {
                    uidVar.finishFragment();
                    wtVar.a(n21Var);
                    break;
                } else {
                    l21.u(uidVar.getParentActivity(), n21Var.c);
                    break;
                }
        }
    }
}
