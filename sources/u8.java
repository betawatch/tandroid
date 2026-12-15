// default package

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class u8 extends d6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ u8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // d6
    public final void b(int i) {
        ab7 ab7Var;
        bva bvaVar;
        bva bvaVar2;
        bva bvaVar3;
        byte b = this.a;
        byte b2 = 0;
        byte b3 = 1;
        Object obj = this.b;
        switch (b) {
            case 0:
                if (i == -1) {
                    ((x8) obj).finishFragment();
                    break;
                }
                break;
            case 1:
                if (i == -1) {
                    ((bt) obj).finishFragment();
                    break;
                }
                break;
            case 2:
                if (i == -1) {
                    ((gt) obj).finishFragment();
                    break;
                }
                break;
            case 3:
                p30 p30Var = (p30) obj;
                if (i != -1) {
                    p30Var.E0(i);
                    break;
                } else {
                    p30Var.dismiss();
                    break;
                }
            case 4:
                if (i == -1) {
                    ((iy9) obj).finishFragment();
                    break;
                }
                break;
            case 5:
                if (i == -1) {
                    ((f80) obj).finishFragment();
                    break;
                }
                break;
            case 6:
                xc0 xc0Var = (xc0) obj;
                if (i != -1) {
                    if (i == 1) {
                        xc0Var.n0();
                        break;
                    }
                } else if (xc0Var.getParentActivity() != null) {
                    if (!xc0Var.n) {
                        xc0Var.finishFragment();
                        break;
                    } else {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(xc0Var.getParentActivity());
                        String M0 = hi6.M0(2131746920, null);
                        de deVar = alertDialog$Builder.a;
                        deVar.U = M0;
                        deVar.S = hi6.M0(2131751364, null);
                        alertDialog$Builder.j(hi6.M0(2131747222, null), new ic0(xc0Var, b3));
                        alertDialog$Builder.g(hi6.M0(2131752564, null), null);
                        xc0Var.showDialog(deVar);
                        deVar.i();
                        break;
                    }
                }
                break;
            case 7:
                me0 me0Var = (me0) obj;
                if (i != -1) {
                    if (i == 1) {
                        me0Var.d0();
                        break;
                    }
                } else if (me0Var.onBackPressed(true)) {
                    me0Var.finishFragment();
                    break;
                }
                break;
            case 8:
                mn0 mn0Var = (mn0) obj;
                if (i != -1) {
                    if (i != R.id.menu_delete) {
                        if (i == R.id.menu_link) {
                            mn0Var.i0();
                            break;
                        }
                    } else {
                        HashSet hashSet = new HashSet();
                        ArrayList arrayList = new ArrayList();
                        HashSet hashSet2 = new HashSet();
                        Iterator it = mn0Var.x.iterator();
                        while (it.hasNext()) {
                            int intValue = ((Integer) it.next()).intValue();
                            ArrayList arrayList2 = mn0Var.e.a;
                            int size = arrayList2.size();
                            int i2 = 0;
                            while (true) {
                                if (i2 < size) {
                                    Object obj2 = arrayList2.get(i2);
                                    i2++;
                                    ab7Var = (ab7) obj2;
                                    if (ab7Var == null || ab7Var.f1() != intValue) {
                                    }
                                } else {
                                    ab7Var = null;
                                }
                            }
                            gb gbVar = mn0Var.f;
                            if (gbVar != null && ab7Var == null) {
                                ArrayList arrayList3 = gbVar.a;
                                int size2 = arrayList3.size();
                                int i3 = 0;
                                while (true) {
                                    if (i3 < size2) {
                                        Object obj3 = arrayList3.get(i3);
                                        i3++;
                                        ab7 ab7Var2 = (ab7) obj3;
                                        if (ab7Var2 != null && ab7Var2.f1() == intValue) {
                                            ab7Var = ab7Var2;
                                        }
                                    }
                                }
                            }
                            if (ab7Var != null) {
                                arrayList.add(ab7Var);
                                hashSet2.add(Integer.valueOf(ab7Var.f1()));
                                hashSet.add(ib.a(ab7Var));
                            }
                        }
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, mn0Var.getResourceProvider(), mn0Var.getParentActivity());
                        String G = hi6.G(hashSet2.size(), "DeleteOptionsTitle", new Object[0]);
                        de deVar2 = alertDialog$Builder2.a;
                        deVar2.S = G;
                        deVar2.U = hi6.N0(hashSet2.size() == 1 ? "AreYouSureUnsaveSingleMessage" : "AreYouSureUnsaveFewMessages");
                        alertDialog$Builder2.j(hi6.M0(2131751557, null), new o(mn0Var, hashSet2, (byte) 18));
                        alertDialog$Builder2.g(hi6.M0(2131752564, null), null);
                        alertDialog$Builder2.c(-1);
                        alertDialog$Builder2.o();
                        break;
                    }
                } else {
                    bvaVar = ((e) mn0Var).simpleActionBar;
                    if (!bvaVar.M()) {
                        mn0Var.finishFragment();
                        break;
                    } else {
                        mn0Var.g0();
                        break;
                    }
                }
                break;
            case 9:
                if (i == -1) {
                    ((eq0) obj).finishFragment();
                    break;
                }
                break;
            case 10:
                ((zs0) obj).h0(i);
                break;
            case 11:
                if (i == -1) {
                    ((ju0) obj).finishFragment();
                    break;
                }
                break;
            case 12:
                if (i == -1) {
                    ((wz0) obj).dismiss();
                    break;
                }
                break;
            case 13:
                p51 p51Var = (p51) obj;
                if (i != -1) {
                    if (i == 1) {
                        p51Var.l0();
                        break;
                    }
                } else if (p51Var.onBackPressed(true)) {
                    p51Var.finishFragment();
                    break;
                }
                break;
            case 14:
                if (i == -1) {
                    ((p71) obj).finishFragment();
                    break;
                }
                break;
            case 15:
                l81 l81Var = (l81) obj;
                if (i != -1) {
                    if (i != 1) {
                        if (i != 3) {
                            if (i == 4) {
                                l81Var.i0(true);
                                break;
                            }
                        } else {
                            l81Var.i0(false);
                            break;
                        }
                    } else {
                        l81Var.j0();
                        break;
                    }
                } else {
                    bvaVar2 = ((e) l81Var).simpleActionBar;
                    if (!bvaVar2.M()) {
                        l81Var.finishFragment();
                        break;
                    } else {
                        p81 p81Var = l81Var.e0;
                        if (p81Var != null) {
                            p81Var.d();
                        }
                        x71 x71Var = l81Var.N;
                        if (x71Var != null) {
                            x71Var.f(false);
                            l81Var.N.e();
                            break;
                        }
                    }
                }
                break;
            case 16:
                y91 y91Var = (y91) obj;
                if (i == -1) {
                    if (y91Var.Q != 0 || y91Var.R != 0 || y91Var.H) {
                        y91Var.H = false;
                        y91Var.Q = 0;
                        y91Var.R = 0;
                        y91Var.D0();
                        y91Var.u0();
                        break;
                    } else {
                        y91Var.finishFragment();
                        break;
                    }
                }
                break;
            case 17:
                wa1 wa1Var = (wa1) obj;
                if (i != -1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i == 4) {
                                wa1Var.m0(false);
                                e41 J = (wa1Var.s ? m41.Y() : m41.b0(wa1Var)).J(R.raw.contact_check, bm.V2(hi6.M0(2131749180, null)), hi6.M0(2131743443, null), 5000, true, new ct0(this, (byte) 17));
                                J.j = 5000;
                                J.j();
                                break;
                            }
                        } else {
                            wa1Var.o0(true);
                            break;
                        }
                    } else {
                        wa1Var.o0(false);
                        break;
                    }
                } else {
                    bvaVar3 = ((e) wa1Var).simpleActionBar;
                    if (!bvaVar3.M()) {
                        wa1Var.finishFragment();
                        break;
                    } else {
                        wa1Var.f0(true);
                        break;
                    }
                }
                break;
            case 18:
                if (i == -1) {
                    ((zb1) obj).finishFragment();
                    break;
                }
                break;
            case 19:
                vf1 vf1Var = (vf1) obj;
                if (i != -1) {
                    if (i == 1) {
                        vf1Var.a0();
                        break;
                    }
                } else {
                    vf1Var.finishFragment();
                    break;
                }
                break;
            case 20:
                ig1 ig1Var = (ig1) obj;
                if (i != -1) {
                    if (i == 1) {
                        ig1Var.m0();
                        ig1Var.l0();
                        break;
                    }
                } else {
                    ig1Var.finishFragment();
                    break;
                }
                break;
            case 21:
                if (i == -1) {
                    ((ih1) obj).finishFragment();
                    break;
                }
                break;
            case 22:
                ij1 ij1Var = (ij1) obj;
                if (i != -1) {
                    if (i == 1) {
                        FrameLayout frameLayout = (FrameLayout) ij1Var.getParentActivity().getWindow().getDecorView();
                        Bitmap createBitmap = Bitmap.createBitmap(frameLayout.getWidth(), frameLayout.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        ij1Var.M.setAlpha(0.0f);
                        frameLayout.draw(canvas);
                        ij1Var.M.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        ij1Var.M.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + bm.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        si1 si1Var = new si1(ij1Var, ij1Var.getParentActivity(), canvas, (ij1Var.M.getMeasuredWidth() / 2.0f) + f, (ij1Var.M.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 0);
                        ij1Var.n0 = si1Var;
                        si1Var.setOnTouchListener(new s8((byte) 23));
                        ij1Var.o0 = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        ij1Var.p0 = ofFloat;
                        ofFloat.addUpdateListener(new ti1(ij1Var, b2));
                        ij1Var.p0.addListener(new o91((Object) ij1Var, (byte) 6));
                        ij1Var.p0.setDuration(400L);
                        ij1Var.p0.setInterpolator(dw3.e);
                        ij1Var.p0.start();
                        frameLayout.addView(ij1Var.n0, new ViewGroup.LayoutParams(-1, -1));
                        bm.f3(new ni1(ij1Var, b3));
                        break;
                    }
                } else if (ij1Var.b >= ij1Var.a1() && ij1Var.V0()) {
                    ij1Var.d1();
                    break;
                } else {
                    ij1Var.finishFragment();
                    break;
                }
                break;
            case 23:
                sj1 sj1Var = (sj1) obj;
                if (i != -1) {
                    if (i == 1) {
                        sj1Var.i0();
                        break;
                    }
                } else if (!sj1Var.s0) {
                    sj1Var.finishFragment();
                    break;
                } else {
                    sj1Var.k0();
                    break;
                }
                break;
            case 24:
                ra2 ra2Var = (ra2) obj;
                if (i == -1 && !ra2Var.e0(true)) {
                    ra2Var.finishFragment();
                    break;
                }
                break;
            case 25:
                fb2 fb2Var = (fb2) obj;
                if (i != -1) {
                    if (i == 1) {
                        fb2Var.p0();
                        break;
                    }
                } else if (fb2Var.d0(true)) {
                    fb2Var.finishFragment();
                    break;
                }
                break;
            case 26:
                if (i == -1) {
                    ((pc2) obj).finishFragment();
                    break;
                }
                break;
            case 27:
                if (i == -1) {
                    ((lf2) obj).finishFragment();
                    break;
                }
                break;
            case 28:
                xf2 xf2Var = (xf2) obj;
                if (i != -1) {
                    if (i == 1) {
                        xf2Var.p0(true);
                        break;
                    }
                } else if (xf2Var.d0(true)) {
                    xf2Var.finishFragment();
                    break;
                }
                break;
            default:
                ji2 ji2Var = (ji2) obj;
                if (i != -1) {
                    if (i == 1) {
                        ji2Var.z0();
                        break;
                    }
                } else if (ji2Var.i0(true)) {
                    ji2Var.finishFragment();
                    break;
                }
                break;
        }
    }
}
