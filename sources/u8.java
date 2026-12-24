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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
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
        fc7 fc7Var;
        dxa dxaVar;
        dxa dxaVar2;
        dxa dxaVar3;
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
                    p30Var.F0(i);
                    break;
                } else {
                    p30Var.dismiss();
                    break;
                }
            case 4:
                if (i == -1) {
                    ((f0a) obj).finishFragment();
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
                        xc0Var.m0();
                        break;
                    }
                } else if (xc0Var.getParentActivity() != null) {
                    if (!xc0Var.n) {
                        xc0Var.finishFragment();
                        break;
                    } else {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(xc0Var.getParentActivity());
                        String M0 = wi6.M0(2131746871, null);
                        de deVar = alertDialog$Builder.a;
                        deVar.U = M0;
                        deVar.S = wi6.M0(2131751361, null);
                        alertDialog$Builder.j(wi6.M0(2131747173, null), new ic0(xc0Var, b3));
                        alertDialog$Builder.g(wi6.M0(2131752564, null), null);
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
                        me0Var.c0();
                        break;
                    }
                } else if (me0Var.onBackPressed(true)) {
                    me0Var.finishFragment();
                    break;
                }
                break;
            case 8:
                kn0 kn0Var = (kn0) obj;
                if (i != -1) {
                    if (i != R.id.menu_delete) {
                        if (i == R.id.menu_link) {
                            kn0Var.h0();
                            break;
                        }
                    } else {
                        HashSet hashSet = new HashSet();
                        ArrayList arrayList = new ArrayList();
                        HashSet hashSet2 = new HashSet();
                        Iterator it = kn0Var.x.iterator();
                        while (it.hasNext()) {
                            int intValue = ((Integer) it.next()).intValue();
                            ArrayList arrayList2 = kn0Var.e.a;
                            int size = arrayList2.size();
                            int i2 = 0;
                            while (true) {
                                if (i2 < size) {
                                    Object obj2 = arrayList2.get(i2);
                                    i2++;
                                    fc7Var = (fc7) obj2;
                                    if (fc7Var == null || fc7Var.i1() != intValue) {
                                    }
                                } else {
                                    fc7Var = null;
                                }
                            }
                            gb gbVar = kn0Var.f;
                            if (gbVar != null && fc7Var == null) {
                                ArrayList arrayList3 = gbVar.a;
                                int size2 = arrayList3.size();
                                int i3 = 0;
                                while (true) {
                                    if (i3 < size2) {
                                        Object obj3 = arrayList3.get(i3);
                                        i3++;
                                        fc7 fc7Var2 = (fc7) obj3;
                                        if (fc7Var2 != null && fc7Var2.i1() == intValue) {
                                            fc7Var = fc7Var2;
                                        }
                                    }
                                }
                            }
                            if (fc7Var != null) {
                                arrayList.add(fc7Var);
                                hashSet2.add(Integer.valueOf(fc7Var.i1()));
                                hashSet.add(ib.a(fc7Var));
                            }
                        }
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, kn0Var.getResourceProvider(), kn0Var.getParentActivity());
                        String G = wi6.G(hashSet2.size(), "DeleteOptionsTitle", new Object[0]);
                        de deVar2 = alertDialog$Builder2.a;
                        deVar2.S = G;
                        deVar2.U = wi6.N0(hashSet2.size() == 1 ? "AreYouSureUnsaveSingleMessage" : "AreYouSureUnsaveFewMessages");
                        alertDialog$Builder2.j(wi6.M0(2131751554, null), new o(kn0Var, hashSet2, (byte) 18));
                        alertDialog$Builder2.g(wi6.M0(2131752564, null), null);
                        alertDialog$Builder2.c(-1);
                        alertDialog$Builder2.o();
                        break;
                    }
                } else {
                    dxaVar = ((e) kn0Var).simpleActionBar;
                    if (!dxaVar.L()) {
                        kn0Var.finishFragment();
                        break;
                    } else {
                        kn0Var.f0();
                        break;
                    }
                }
                break;
            case 9:
                if (i == -1) {
                    ((cq0) obj).finishFragment();
                    break;
                }
                break;
            case 10:
                ((vs0) obj).g0(i);
                break;
            case 11:
                if (i == -1) {
                    ((fu0) obj).finishFragment();
                    break;
                }
                break;
            case 12:
                if (i == -1) {
                    ((sz0) obj).dismiss();
                    break;
                }
                break;
            case 13:
                m51 m51Var = (m51) obj;
                if (i != -1) {
                    if (i == 1) {
                        m51Var.k0();
                        break;
                    }
                } else if (m51Var.onBackPressed(true)) {
                    m51Var.finishFragment();
                    break;
                }
                break;
            case 14:
                if (i == -1) {
                    ((m71) obj).finishFragment();
                    break;
                }
                break;
            case 15:
                i81 i81Var = (i81) obj;
                if (i != -1) {
                    if (i != 1) {
                        if (i != 3) {
                            if (i == 4) {
                                i81Var.h0(true);
                                break;
                            }
                        } else {
                            i81Var.h0(false);
                            break;
                        }
                    } else {
                        i81Var.i0();
                        break;
                    }
                } else {
                    dxaVar2 = ((e) i81Var).simpleActionBar;
                    if (!dxaVar2.L()) {
                        i81Var.finishFragment();
                        break;
                    } else {
                        m81 m81Var = i81Var.e0;
                        if (m81Var != null) {
                            m81Var.d();
                        }
                        u71 u71Var = i81Var.N;
                        if (u71Var != null) {
                            u71Var.f(false);
                            i81Var.N.e();
                            break;
                        }
                    }
                }
                break;
            case 16:
                v91 v91Var = (v91) obj;
                if (i == -1) {
                    if (v91Var.Q != 0 || v91Var.R != 0 || v91Var.H) {
                        v91Var.H = false;
                        v91Var.Q = 0;
                        v91Var.R = 0;
                        v91Var.D0();
                        v91Var.u0();
                        break;
                    } else {
                        v91Var.finishFragment();
                        break;
                    }
                }
                break;
            case 17:
                ta1 ta1Var = (ta1) obj;
                if (i != -1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i == 4) {
                                ta1Var.l0(false);
                                b41 J = (ta1Var.s ? j41.Y() : j41.b0(ta1Var)).J(R.raw.contact_check, bm.W2(wi6.M0(2131749131, null)), wi6.M0(2131743362, null), 5000, true, new ys0(this, (byte) 17));
                                J.j = 5000;
                                J.j();
                                break;
                            }
                        } else {
                            ta1Var.n0(true);
                            break;
                        }
                    } else {
                        ta1Var.n0(false);
                        break;
                    }
                } else {
                    dxaVar3 = ((e) ta1Var).simpleActionBar;
                    if (!dxaVar3.L()) {
                        ta1Var.finishFragment();
                        break;
                    } else {
                        ta1Var.e0(true);
                        break;
                    }
                }
                break;
            case 18:
                if (i == -1) {
                    ((wb1) obj).finishFragment();
                    break;
                }
                break;
            case 19:
                sf1 sf1Var = (sf1) obj;
                if (i != -1) {
                    if (i == 1) {
                        sf1Var.Z();
                        break;
                    }
                } else {
                    sf1Var.finishFragment();
                    break;
                }
                break;
            case 20:
                fg1 fg1Var = (fg1) obj;
                if (i != -1) {
                    if (i == 1) {
                        fg1Var.l0();
                        fg1Var.k0();
                        break;
                    }
                } else {
                    fg1Var.finishFragment();
                    break;
                }
                break;
            case 21:
                if (i == -1) {
                    ((fh1) obj).finishFragment();
                    break;
                }
                break;
            case 22:
                fj1 fj1Var = (fj1) obj;
                if (i != -1) {
                    if (i == 1) {
                        FrameLayout frameLayout = (FrameLayout) fj1Var.getParentActivity().getWindow().getDecorView();
                        Bitmap createBitmap = Bitmap.createBitmap(frameLayout.getWidth(), frameLayout.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        fj1Var.M.setAlpha(0.0f);
                        frameLayout.draw(canvas);
                        fj1Var.M.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        fj1Var.M.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + bm.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        pi1 pi1Var = new pi1(fj1Var, fj1Var.getParentActivity(), canvas, (fj1Var.M.getMeasuredWidth() / 2.0f) + f, (fj1Var.M.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 0);
                        fj1Var.n0 = pi1Var;
                        pi1Var.setOnTouchListener(new s8((byte) 23));
                        fj1Var.o0 = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        fj1Var.p0 = ofFloat;
                        ofFloat.addUpdateListener(new qi1(fj1Var, b2));
                        fj1Var.p0.addListener(new l91((Object) fj1Var, (byte) 6));
                        fj1Var.p0.setDuration(400L);
                        fj1Var.p0.setInterpolator(fw3.e);
                        fj1Var.p0.start();
                        frameLayout.addView(fj1Var.n0, new ViewGroup.LayoutParams(-1, -1));
                        bm.g3(new ki1(fj1Var, b3));
                        break;
                    }
                } else if (fj1Var.b >= fj1Var.a1() && fj1Var.V0()) {
                    fj1Var.d1();
                    break;
                } else {
                    fj1Var.finishFragment();
                    break;
                }
                break;
            case 23:
                pj1 pj1Var = (pj1) obj;
                if (i != -1) {
                    if (i == 1) {
                        pj1Var.h0();
                        break;
                    }
                } else if (!pj1Var.s0) {
                    pj1Var.finishFragment();
                    break;
                } else {
                    pj1Var.j0();
                    break;
                }
                break;
            case 24:
                qa2 qa2Var = (qa2) obj;
                if (i == -1 && !qa2Var.d0(true)) {
                    qa2Var.finishFragment();
                    break;
                }
                break;
            case 25:
                eb2 eb2Var = (eb2) obj;
                if (i != -1) {
                    if (i == 1) {
                        eb2Var.p0();
                        break;
                    }
                } else if (eb2Var.c0(true)) {
                    eb2Var.finishFragment();
                    break;
                }
                break;
            case 26:
                if (i == -1) {
                    ((oc2) obj).finishFragment();
                    break;
                }
                break;
            case 27:
                if (i == -1) {
                    ((lf2) obj).finishFragment();
                    break;
                }
                break;
            default:
                xf2 xf2Var = (xf2) obj;
                if (i != -1) {
                    if (i == 1) {
                        xf2Var.p0(true);
                        break;
                    }
                } else if (xf2Var.c0(true)) {
                    xf2Var.finishFragment();
                    break;
                }
                break;
        }
    }
}
