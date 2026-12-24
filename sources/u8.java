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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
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
        fi7 fi7Var;
        v4b v4bVar;
        v4b v4bVar2;
        v4b v4bVar3;
        byte b = this.a;
        byte b2 = 18;
        byte b3 = 0;
        byte b4 = 1;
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
                    ((du) obj).finishFragment();
                    break;
                }
                break;
            case 2:
                if (i == -1) {
                    ((iu) obj).finishFragment();
                    break;
                }
                break;
            case 3:
                a50 a50Var = (a50) obj;
                if (i != -1) {
                    a50Var.F0(i);
                    break;
                } else {
                    a50Var.dismiss();
                    break;
                }
            case 4:
                if (i == -1) {
                    ((g7a) obj).finishFragment();
                    break;
                }
                break;
            case 5:
                if (i == -1) {
                    ((q90) obj).finishFragment();
                    break;
                }
                break;
            case 6:
                ie0 ie0Var = (ie0) obj;
                if (i != -1) {
                    if (i == 1) {
                        ie0Var.t0();
                        break;
                    }
                } else if (ie0Var.getParentActivity() != null) {
                    if (!ie0Var.n) {
                        ie0Var.finishFragment();
                        break;
                    } else {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ie0Var.getParentActivity());
                        String M0 = xo6.M0(2131746840, null);
                        ef efVar = alertDialog$Builder.a;
                        efVar.X = M0;
                        efVar.V = xo6.M0(2131751328, null);
                        alertDialog$Builder.j(xo6.M0(2131747142, null), new td0(ie0Var, b4));
                        alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                        ie0Var.showDialog(efVar);
                        efVar.i();
                        break;
                    }
                }
                break;
            case 7:
                xf0 xf0Var = (xf0) obj;
                if (i != -1) {
                    if (i == 1) {
                        xf0Var.j0();
                        break;
                    }
                } else if (xf0Var.onBackPressed(true)) {
                    xf0Var.finishFragment();
                    break;
                }
                break;
            case 8:
                dp0 dp0Var = (dp0) obj;
                if (i != -1) {
                    if (i != R.id.menu_delete) {
                        if (i == R.id.menu_link) {
                            dp0Var.o0();
                            break;
                        }
                    } else {
                        HashSet hashSet = new HashSet();
                        ArrayList arrayList = new ArrayList();
                        HashSet hashSet2 = new HashSet();
                        Iterator it = dp0Var.x.iterator();
                        while (it.hasNext()) {
                            int intValue = ((Integer) it.next()).intValue();
                            ArrayList arrayList2 = dp0Var.e.a;
                            int size = arrayList2.size();
                            int i2 = 0;
                            while (true) {
                                if (i2 < size) {
                                    Object obj2 = arrayList2.get(i2);
                                    i2++;
                                    fi7Var = (fi7) obj2;
                                    if (fi7Var == null || fi7Var.i1() != intValue) {
                                    }
                                } else {
                                    fi7Var = null;
                                }
                            }
                            gb gbVar = dp0Var.f;
                            if (gbVar != null && fi7Var == null) {
                                ArrayList arrayList3 = gbVar.a;
                                int size2 = arrayList3.size();
                                int i3 = 0;
                                while (true) {
                                    if (i3 < size2) {
                                        Object obj3 = arrayList3.get(i3);
                                        i3++;
                                        fi7 fi7Var2 = (fi7) obj3;
                                        if (fi7Var2 != null && fi7Var2.i1() == intValue) {
                                            fi7Var = fi7Var2;
                                        }
                                    }
                                }
                            }
                            if (fi7Var != null) {
                                arrayList.add(fi7Var);
                                hashSet2.add(Integer.valueOf(fi7Var.i1()));
                                hashSet.add(ib.a(fi7Var));
                            }
                        }
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, dp0Var.getResourceProvider(), dp0Var.getParentActivity());
                        String G = xo6.G(hashSet2.size(), "DeleteOptionsTitle", new Object[0]);
                        ef efVar2 = alertDialog$Builder2.a;
                        efVar2.V = G;
                        efVar2.X = xo6.N0(hashSet2.size() == 1 ? "AreYouSureUnsaveSingleMessage" : "AreYouSureUnsaveFewMessages");
                        alertDialog$Builder2.j(xo6.M0(2131751521, null), new n(dp0Var, hashSet2, b2));
                        alertDialog$Builder2.g(xo6.M0(2131752532, null), null);
                        alertDialog$Builder2.c(-1);
                        alertDialog$Builder2.o();
                        break;
                    }
                } else {
                    v4bVar = ((e) dp0Var).simpleActionBar;
                    if (!v4bVar.M()) {
                        dp0Var.finishFragment();
                        break;
                    } else {
                        dp0Var.m0();
                        break;
                    }
                }
                break;
            case 9:
                if (i == -1) {
                    ((ur0) obj).finishFragment();
                    break;
                }
                break;
            case 10:
                ((nu0) obj).n0(i);
                break;
            case 11:
                if (i == -1) {
                    ((wv0) obj).finishFragment();
                    break;
                }
                break;
            case 12:
                if (i == -1) {
                    ((k11) obj).dismiss();
                    break;
                }
                break;
            case 13:
                g71 g71Var = (g71) obj;
                if (i != -1) {
                    if (i == 1) {
                        g71Var.r0();
                        break;
                    }
                } else if (g71Var.onBackPressed(true)) {
                    g71Var.finishFragment();
                    break;
                }
                break;
            case 14:
                if (i == -1) {
                    ((g91) obj).finishFragment();
                    break;
                }
                break;
            case 15:
                da1 da1Var = (da1) obj;
                if (i != -1) {
                    if (i != 1) {
                        if (i != 3) {
                            if (i == 4) {
                                da1Var.o0(true);
                                break;
                            }
                        } else {
                            da1Var.o0(false);
                            break;
                        }
                    } else {
                        da1Var.p0();
                        break;
                    }
                } else {
                    v4bVar2 = ((e) da1Var).simpleActionBar;
                    if (!v4bVar2.M()) {
                        da1Var.finishFragment();
                        break;
                    } else {
                        ha1 ha1Var = da1Var.h0;
                        if (ha1Var != null) {
                            ha1Var.d();
                        }
                        o91 o91Var = da1Var.Q;
                        if (o91Var != null) {
                            o91Var.f(false);
                            da1Var.Q.e();
                            break;
                        }
                    }
                }
                break;
            case 16:
                ob1 ob1Var = (ob1) obj;
                if (i == -1) {
                    if (ob1Var.T != 0 || ob1Var.U != 0 || ob1Var.K) {
                        ob1Var.K = false;
                        ob1Var.T = 0;
                        ob1Var.U = 0;
                        ob1Var.K0();
                        ob1Var.B0();
                        break;
                    } else {
                        ob1Var.finishFragment();
                        break;
                    }
                }
                break;
            case 17:
                mc1 mc1Var = (mc1) obj;
                if (i != -1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i == 4) {
                                mc1Var.s0(false);
                                w51 J = (mc1Var.s ? d61.Y() : d61.b0(mc1Var)).J(R.raw.contact_check, cn.W2(xo6.M0(2131749098, null)), xo6.M0(2131743331, null), 5000, true, new qu0(this, b2));
                                J.j = 5000;
                                J.j();
                                break;
                            }
                        } else {
                            mc1Var.u0(true);
                            break;
                        }
                    } else {
                        mc1Var.u0(false);
                        break;
                    }
                } else {
                    v4bVar3 = ((e) mc1Var).simpleActionBar;
                    if (!v4bVar3.M()) {
                        mc1Var.finishFragment();
                        break;
                    } else {
                        mc1Var.l0(true);
                        break;
                    }
                }
                break;
            case 18:
                if (i == -1) {
                    ((pd1) obj).finishFragment();
                    break;
                }
                break;
            case 19:
                nh1 nh1Var = (nh1) obj;
                if (i != -1) {
                    if (i == 1) {
                        nh1Var.g0();
                        break;
                    }
                } else {
                    nh1Var.finishFragment();
                    break;
                }
                break;
            case 20:
                ai1 ai1Var = (ai1) obj;
                if (i != -1) {
                    if (i == 1) {
                        ai1Var.s0();
                        ai1Var.r0();
                        break;
                    }
                } else {
                    ai1Var.finishFragment();
                    break;
                }
                break;
            case 21:
                if (i == -1) {
                    ((aj1) obj).finishFragment();
                    break;
                }
                break;
            case 22:
                al1 al1Var = (al1) obj;
                if (i != -1) {
                    if (i == 1) {
                        FrameLayout frameLayout = (FrameLayout) al1Var.getParentActivity().getWindow().getDecorView();
                        Bitmap createBitmap = Bitmap.createBitmap(frameLayout.getWidth(), frameLayout.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        al1Var.P.setAlpha(0.0f);
                        frameLayout.draw(canvas);
                        al1Var.P.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        al1Var.P.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + cn.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        kk1 kk1Var = new kk1(al1Var, al1Var.getParentActivity(), canvas, (al1Var.P.getMeasuredWidth() / 2.0f) + f, (al1Var.P.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 0);
                        al1Var.q0 = kk1Var;
                        kk1Var.setOnTouchListener(new s8((byte) 23));
                        al1Var.r0 = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        al1Var.s0 = ofFloat;
                        ofFloat.addUpdateListener(new lk1(al1Var, b3));
                        al1Var.s0.addListener(new q01(al1Var, (byte) 8));
                        al1Var.s0.setDuration(400L);
                        al1Var.s0.setInterpolator(zz3.e);
                        al1Var.s0.start();
                        frameLayout.addView(al1Var.q0, new ViewGroup.LayoutParams(-1, -1));
                        cn.g3(new fk1(al1Var, b4));
                        break;
                    }
                } else if (al1Var.b >= al1Var.h1() && al1Var.c1()) {
                    al1Var.k1();
                    break;
                } else {
                    al1Var.finishFragment();
                    break;
                }
                break;
            case 23:
                ll1 ll1Var = (ll1) obj;
                if (i != -1) {
                    if (i == 1) {
                        ll1Var.o0();
                        break;
                    }
                } else if (!ll1Var.v0) {
                    ll1Var.finishFragment();
                    break;
                } else {
                    ll1Var.q0();
                    break;
                }
                break;
            case 24:
                vc2 vc2Var = (vc2) obj;
                if (i == -1 && !vc2Var.k0(true)) {
                    vc2Var.finishFragment();
                    break;
                }
                break;
            case 25:
                jd2 jd2Var = (jd2) obj;
                if (i != -1) {
                    if (i == 1) {
                        jd2Var.w0();
                        break;
                    }
                } else if (jd2Var.j0(true)) {
                    jd2Var.finishFragment();
                    break;
                }
                break;
            case 26:
                if (i == -1) {
                    ((te2) obj).finishFragment();
                    break;
                }
                break;
            case 27:
                if (i == -1) {
                    ((rh2) obj).finishFragment();
                    break;
                }
                break;
            default:
                di2 di2Var = (di2) obj;
                if (i != -1) {
                    if (i == 1) {
                        di2Var.w0(true);
                        break;
                    }
                } else if (di2Var.j0(true)) {
                    di2Var.finishFragment();
                    break;
                }
                break;
        }
    }
}
