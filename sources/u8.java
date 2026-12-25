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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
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
        qh7 qh7Var;
        v3b v3bVar;
        v3b v3bVar2;
        v3b v3bVar3;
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
                    ((g6a) obj).finishFragment();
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
                        String M0 = uo6.M0(2131746843, null);
                        ef efVar = alertDialog$Builder.a;
                        efVar.X = M0;
                        efVar.V = uo6.M0(2131751328, null);
                        alertDialog$Builder.j(uo6.M0(2131747145, null), new td0(ie0Var, b4));
                        alertDialog$Builder.g(uo6.M0(2131752532, null), null);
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
                cp0 cp0Var = (cp0) obj;
                if (i != -1) {
                    if (i != R.id.menu_delete) {
                        if (i == R.id.menu_link) {
                            cp0Var.o0();
                            break;
                        }
                    } else {
                        HashSet hashSet = new HashSet();
                        ArrayList arrayList = new ArrayList();
                        HashSet hashSet2 = new HashSet();
                        Iterator it = cp0Var.x.iterator();
                        while (it.hasNext()) {
                            int intValue = ((Integer) it.next()).intValue();
                            ArrayList arrayList2 = cp0Var.e.a;
                            int size = arrayList2.size();
                            int i2 = 0;
                            while (true) {
                                if (i2 < size) {
                                    Object obj2 = arrayList2.get(i2);
                                    i2++;
                                    qh7Var = (qh7) obj2;
                                    if (qh7Var == null || qh7Var.i1() != intValue) {
                                    }
                                } else {
                                    qh7Var = null;
                                }
                            }
                            gb gbVar = cp0Var.f;
                            if (gbVar != null && qh7Var == null) {
                                ArrayList arrayList3 = gbVar.a;
                                int size2 = arrayList3.size();
                                int i3 = 0;
                                while (true) {
                                    if (i3 < size2) {
                                        Object obj3 = arrayList3.get(i3);
                                        i3++;
                                        qh7 qh7Var2 = (qh7) obj3;
                                        if (qh7Var2 != null && qh7Var2.i1() == intValue) {
                                            qh7Var = qh7Var2;
                                        }
                                    }
                                }
                            }
                            if (qh7Var != null) {
                                arrayList.add(qh7Var);
                                hashSet2.add(Integer.valueOf(qh7Var.i1()));
                                hashSet.add(ib.a(qh7Var));
                            }
                        }
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, cp0Var.getResourceProvider(), cp0Var.getParentActivity());
                        String G = uo6.G(hashSet2.size(), "DeleteOptionsTitle", new Object[0]);
                        ef efVar2 = alertDialog$Builder2.a;
                        efVar2.V = G;
                        efVar2.X = uo6.N0(hashSet2.size() == 1 ? "AreYouSureUnsaveSingleMessage" : "AreYouSureUnsaveFewMessages");
                        alertDialog$Builder2.j(uo6.M0(2131751521, null), new n(cp0Var, hashSet2, b2));
                        alertDialog$Builder2.g(uo6.M0(2131752532, null), null);
                        alertDialog$Builder2.c(-1);
                        alertDialog$Builder2.o();
                        break;
                    }
                } else {
                    v3bVar = ((e) cp0Var).simpleActionBar;
                    if (!v3bVar.N()) {
                        cp0Var.finishFragment();
                        break;
                    } else {
                        cp0Var.m0();
                        break;
                    }
                }
                break;
            case 9:
                if (i == -1) {
                    ((tr0) obj).finishFragment();
                    break;
                }
                break;
            case 10:
                ((mu0) obj).n0(i);
                break;
            case 11:
                if (i == -1) {
                    ((vv0) obj).finishFragment();
                    break;
                }
                break;
            case 12:
                if (i == -1) {
                    ((j11) obj).dismiss();
                    break;
                }
                break;
            case 13:
                e71 e71Var = (e71) obj;
                if (i != -1) {
                    if (i == 1) {
                        e71Var.r0();
                        break;
                    }
                } else if (e71Var.onBackPressed(true)) {
                    e71Var.finishFragment();
                    break;
                }
                break;
            case 14:
                if (i == -1) {
                    ((e91) obj).finishFragment();
                    break;
                }
                break;
            case 15:
                ba1 ba1Var = (ba1) obj;
                if (i != -1) {
                    if (i != 1) {
                        if (i != 3) {
                            if (i == 4) {
                                ba1Var.o0(true);
                                break;
                            }
                        } else {
                            ba1Var.o0(false);
                            break;
                        }
                    } else {
                        ba1Var.p0();
                        break;
                    }
                } else {
                    v3bVar2 = ((e) ba1Var).simpleActionBar;
                    if (!v3bVar2.N()) {
                        ba1Var.finishFragment();
                        break;
                    } else {
                        fa1 fa1Var = ba1Var.h0;
                        if (fa1Var != null) {
                            fa1Var.d();
                        }
                        m91 m91Var = ba1Var.Q;
                        if (m91Var != null) {
                            m91Var.f(false);
                            ba1Var.Q.e();
                            break;
                        }
                    }
                }
                break;
            case 16:
                mb1 mb1Var = (mb1) obj;
                if (i == -1) {
                    if (mb1Var.T != 0 || mb1Var.U != 0 || mb1Var.K) {
                        mb1Var.K = false;
                        mb1Var.T = 0;
                        mb1Var.U = 0;
                        mb1Var.K0();
                        mb1Var.B0();
                        break;
                    } else {
                        mb1Var.finishFragment();
                        break;
                    }
                }
                break;
            case 17:
                kc1 kc1Var = (kc1) obj;
                if (i != -1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i == 4) {
                                kc1Var.s0(false);
                                u51 J = (kc1Var.s ? b61.Y() : b61.b0(kc1Var)).J(R.raw.contact_check, cn.W2(uo6.M0(2131749101, null)), uo6.M0(2131743334, null), 5000, true, new pu0(this, b2));
                                J.j = 5000;
                                J.j();
                                break;
                            }
                        } else {
                            kc1Var.v0(true);
                            break;
                        }
                    } else {
                        kc1Var.v0(false);
                        break;
                    }
                } else {
                    v3bVar3 = ((e) kc1Var).simpleActionBar;
                    if (!v3bVar3.N()) {
                        kc1Var.finishFragment();
                        break;
                    } else {
                        kc1Var.l0(true);
                        break;
                    }
                }
                break;
            case 18:
                if (i == -1) {
                    ((nd1) obj).finishFragment();
                    break;
                }
                break;
            case 19:
                lh1 lh1Var = (lh1) obj;
                if (i != -1) {
                    if (i == 1) {
                        lh1Var.g0();
                        break;
                    }
                } else {
                    lh1Var.finishFragment();
                    break;
                }
                break;
            case 20:
                yh1 yh1Var = (yh1) obj;
                if (i != -1) {
                    if (i == 1) {
                        yh1Var.s0();
                        yh1Var.r0();
                        break;
                    }
                } else {
                    yh1Var.finishFragment();
                    break;
                }
                break;
            case 21:
                if (i == -1) {
                    ((yi1) obj).finishFragment();
                    break;
                }
                break;
            case 22:
                yk1 yk1Var = (yk1) obj;
                if (i != -1) {
                    if (i == 1) {
                        FrameLayout frameLayout = (FrameLayout) yk1Var.getParentActivity().getWindow().getDecorView();
                        Bitmap createBitmap = Bitmap.createBitmap(frameLayout.getWidth(), frameLayout.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        yk1Var.P.setAlpha(0.0f);
                        frameLayout.draw(canvas);
                        yk1Var.P.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        yk1Var.P.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + cn.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        ik1 ik1Var = new ik1(yk1Var, yk1Var.getParentActivity(), canvas, (yk1Var.P.getMeasuredWidth() / 2.0f) + f, (yk1Var.P.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 0);
                        yk1Var.q0 = ik1Var;
                        ik1Var.setOnTouchListener(new s8((byte) 23));
                        yk1Var.r0 = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        yk1Var.s0 = ofFloat;
                        ofFloat.addUpdateListener(new jk1(yk1Var, b3));
                        yk1Var.s0.addListener(new p01(yk1Var, (byte) 8));
                        yk1Var.s0.setDuration(400L);
                        yk1Var.s0.setInterpolator(xz3.e);
                        yk1Var.s0.start();
                        frameLayout.addView(yk1Var.q0, new ViewGroup.LayoutParams(-1, -1));
                        cn.g3(new dk1(yk1Var, b4));
                        break;
                    }
                } else if (yk1Var.b >= yk1Var.h1() && yk1Var.c1()) {
                    yk1Var.k1();
                    break;
                } else {
                    yk1Var.finishFragment();
                    break;
                }
                break;
            case 23:
                jl1 jl1Var = (jl1) obj;
                if (i != -1) {
                    if (i == 1) {
                        jl1Var.o0();
                        break;
                    }
                } else if (!jl1Var.v0) {
                    jl1Var.finishFragment();
                    break;
                } else {
                    jl1Var.q0();
                    break;
                }
                break;
            case 24:
                tc2 tc2Var = (tc2) obj;
                if (i == -1 && !tc2Var.k0(true)) {
                    tc2Var.finishFragment();
                    break;
                }
                break;
            case 25:
                id2 id2Var = (id2) obj;
                if (i != -1) {
                    if (i == 1) {
                        id2Var.w0();
                        break;
                    }
                } else if (id2Var.j0(true)) {
                    id2Var.finishFragment();
                    break;
                }
                break;
            case 26:
                if (i == -1) {
                    ((se2) obj).finishFragment();
                    break;
                }
                break;
            case 27:
                if (i == -1) {
                    ((ph2) obj).finishFragment();
                    break;
                }
                break;
            case 28:
                bi2 bi2Var = (bi2) obj;
                if (i != -1) {
                    if (i == 1) {
                        bi2Var.w0(true);
                        break;
                    }
                } else if (bi2Var.j0(true)) {
                    bi2Var.finishFragment();
                    break;
                }
                break;
            default:
                ok2 ok2Var = (ok2) obj;
                if (i != -1) {
                    if (i == 1) {
                        ok2Var.G0();
                        break;
                    }
                } else if (ok2Var.o0(true)) {
                    ok2Var.finishFragment();
                    break;
                }
                break;
        }
    }
}
