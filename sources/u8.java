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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class u8 extends e6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ u8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // e6
    public final void b(int i) {
        n57 n57Var;
        sja sjaVar;
        sja sjaVar2;
        sja sjaVar3;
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
                    ((pt) obj).finishFragment();
                    break;
                }
                break;
            case 2:
                if (i == -1) {
                    ((tt) obj).finishFragment();
                    break;
                }
                break;
            case 3:
                d40 d40Var = (d40) obj;
                if (i != -1) {
                    d40Var.F0(i);
                    break;
                } else {
                    d40Var.dismiss();
                    break;
                }
            case 4:
                if (i == -1) {
                    ((cp9) obj).finishFragment();
                    break;
                }
                break;
            case 5:
                if (i == -1) {
                    ((s80) obj).finishFragment();
                    break;
                }
                break;
            case 6:
                kd0 kd0Var = (kd0) obj;
                if (i != -1) {
                    if (i == 1) {
                        kd0Var.u0();
                        break;
                    }
                } else if (kd0Var.getParentActivity() != null) {
                    if (!kd0Var.n) {
                        kd0Var.finishFragment();
                        break;
                    } else {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(kd0Var.getParentActivity());
                        String M0 = md6.M0(2131746810, null);
                        bf bfVar = alertDialog$Builder.a;
                        bfVar.X = M0;
                        bfVar.V = md6.M0(2131751328, null);
                        alertDialog$Builder.j(md6.M0(2131747112, null), new vc0(kd0Var, b4));
                        alertDialog$Builder.g(md6.M0(2131752532, null), null);
                        kd0Var.showDialog(bfVar);
                        bfVar.i();
                        break;
                    }
                }
                break;
            case 7:
                we0 we0Var = (we0) obj;
                if (i != -1) {
                    if (i == 1) {
                        we0Var.i0();
                        break;
                    }
                } else if (we0Var.onBackPressed(true)) {
                    we0Var.finishFragment();
                    break;
                }
                break;
            case 8:
                un0 un0Var = (un0) obj;
                if (i != -1) {
                    if (i != R.id.menu_delete) {
                        if (i == R.id.menu_link) {
                            un0Var.n0();
                            break;
                        }
                    } else {
                        HashSet hashSet = new HashSet();
                        ArrayList arrayList = new ArrayList();
                        HashSet hashSet2 = new HashSet();
                        Iterator it = un0Var.x.iterator();
                        while (it.hasNext()) {
                            int intValue = ((Integer) it.next()).intValue();
                            ArrayList arrayList2 = un0Var.e.a;
                            int size = arrayList2.size();
                            int i2 = 0;
                            while (true) {
                                if (i2 < size) {
                                    Object obj2 = arrayList2.get(i2);
                                    i2++;
                                    n57Var = (n57) obj2;
                                    if (n57Var == null || n57Var.j1() != intValue) {
                                    }
                                } else {
                                    n57Var = null;
                                }
                            }
                            gb gbVar = un0Var.f;
                            if (gbVar != null && n57Var == null) {
                                ArrayList arrayList3 = gbVar.a;
                                int size2 = arrayList3.size();
                                int i3 = 0;
                                while (true) {
                                    if (i3 < size2) {
                                        Object obj3 = arrayList3.get(i3);
                                        i3++;
                                        n57 n57Var2 = (n57) obj3;
                                        if (n57Var2 != null && n57Var2.j1() == intValue) {
                                            n57Var = n57Var2;
                                        }
                                    }
                                }
                            }
                            if (n57Var != null) {
                                arrayList.add(n57Var);
                                hashSet2.add(Integer.valueOf(n57Var.j1()));
                                hashSet.add(ib.a(n57Var));
                            }
                        }
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, un0Var.getResourceProvider(), un0Var.getParentActivity());
                        String G = md6.G(hashSet2.size(), "DeleteOptionsTitle", new Object[0]);
                        bf bfVar2 = alertDialog$Builder2.a;
                        bfVar2.V = G;
                        bfVar2.X = md6.N0(hashSet2.size() == 1 ? "AreYouSureUnsaveSingleMessage" : "AreYouSureUnsaveFewMessages");
                        alertDialog$Builder2.j(md6.M0(2131751521, null), new n(un0Var, hashSet2, b2));
                        alertDialog$Builder2.g(md6.M0(2131752532, null), null);
                        alertDialog$Builder2.c(-1);
                        alertDialog$Builder2.o();
                        break;
                    }
                } else {
                    sjaVar = ((e) un0Var).simpleActionBar;
                    if (!sjaVar.N()) {
                        un0Var.finishFragment();
                        break;
                    } else {
                        un0Var.l0();
                        break;
                    }
                }
                break;
            case 9:
                if (i == -1) {
                    ((gq0) obj).finishFragment();
                    break;
                }
                break;
            case 10:
                ((ws0) obj).m0(i);
                break;
            case 11:
                if (i == -1) {
                    ((du0) obj).finishFragment();
                    break;
                }
                break;
            case 12:
                if (i == -1) {
                    ((nz0) obj).dismiss();
                    break;
                }
                break;
            case 13:
                g51 g51Var = (g51) obj;
                if (i != -1) {
                    if (i == 1) {
                        g51Var.s0();
                        break;
                    }
                } else if (g51Var.onBackPressed(true)) {
                    g51Var.finishFragment();
                    break;
                }
                break;
            case 14:
                if (i == -1) {
                    ((e71) obj).finishFragment();
                    break;
                }
                break;
            case 15:
                b81 b81Var = (b81) obj;
                if (i != -1) {
                    if (i != 1) {
                        if (i != 3) {
                            if (i == 4) {
                                b81Var.n0(true);
                                break;
                            }
                        } else {
                            b81Var.n0(false);
                            break;
                        }
                    } else {
                        b81Var.p0();
                        break;
                    }
                } else {
                    sjaVar2 = ((e) b81Var).simpleActionBar;
                    if (!sjaVar2.N()) {
                        b81Var.finishFragment();
                        break;
                    } else {
                        f81 f81Var = b81Var.h0;
                        if (f81Var != null) {
                            f81Var.d();
                        }
                        m71 m71Var = b81Var.Q;
                        if (m71Var != null) {
                            m71Var.f(false);
                            b81Var.Q.e();
                            break;
                        }
                    }
                }
                break;
            case 16:
                k91 k91Var = (k91) obj;
                if (i == -1) {
                    if (k91Var.T != 0 || k91Var.U != 0 || k91Var.K) {
                        k91Var.K = false;
                        k91Var.T = 0;
                        k91Var.U = 0;
                        k91Var.K0();
                        k91Var.B0();
                        break;
                    } else {
                        k91Var.finishFragment();
                        break;
                    }
                }
                break;
            case 17:
                fa1 fa1Var = (fa1) obj;
                if (i != -1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i == 4) {
                                fa1Var.t0(false);
                                w31 J = (fa1Var.s ? d41.Y() : d41.b0(fa1Var)).J(R.raw.contact_check, pm.X2(md6.M0(2131749101, null)), md6.M0(2131743236, null), 5000, true, new zs0(this, b2));
                                J.j = 5000;
                                J.j();
                                break;
                            }
                        } else {
                            fa1Var.v0(true);
                            break;
                        }
                    } else {
                        fa1Var.v0(false);
                        break;
                    }
                } else {
                    sjaVar3 = ((e) fa1Var).simpleActionBar;
                    if (!sjaVar3.N()) {
                        fa1Var.finishFragment();
                        break;
                    } else {
                        fa1Var.k0(true);
                        break;
                    }
                }
                break;
            case 18:
                if (i == -1) {
                    ((hb1) obj).finishFragment();
                    break;
                }
                break;
            case 19:
                ff1 ff1Var = (ff1) obj;
                if (i != -1) {
                    if (i == 1) {
                        ff1Var.e0();
                        break;
                    }
                } else {
                    ff1Var.finishFragment();
                    break;
                }
                break;
            case 20:
                sf1 sf1Var = (sf1) obj;
                if (i != -1) {
                    if (i == 1) {
                        sf1Var.t0();
                        sf1Var.s0();
                        break;
                    }
                } else {
                    sf1Var.finishFragment();
                    break;
                }
                break;
            case 21:
                if (i == -1) {
                    ((pg1) obj).finishFragment();
                    break;
                }
                break;
            case 22:
                mi1 mi1Var = (mi1) obj;
                if (i != -1) {
                    if (i == 1) {
                        FrameLayout frameLayout = (FrameLayout) mi1Var.getParentActivity().getWindow().getDecorView();
                        Bitmap createBitmap = Bitmap.createBitmap(frameLayout.getWidth(), frameLayout.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        mi1Var.P.setAlpha(0.0f);
                        frameLayout.draw(canvas);
                        mi1Var.P.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        mi1Var.P.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + pm.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        yh1 yh1Var = new yh1(mi1Var, mi1Var.getParentActivity(), canvas, (mi1Var.P.getMeasuredWidth() / 2.0f) + f, (mi1Var.P.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 0);
                        mi1Var.q0 = yh1Var;
                        yh1Var.setOnTouchListener(new s8((byte) 23));
                        mi1Var.r0 = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        mi1Var.s0 = ofFloat;
                        ofFloat.addUpdateListener(new zh1(mi1Var, b3));
                        mi1Var.s0.addListener(new cz0(mi1Var, (byte) 7));
                        mi1Var.s0.setDuration(400L);
                        mi1Var.s0.setInterpolator(tt3.e);
                        mi1Var.s0.start();
                        frameLayout.addView(mi1Var.q0, new ViewGroup.LayoutParams(-1, -1));
                        pm.h3(new sh1(mi1Var, b4));
                        break;
                    }
                } else if (mi1Var.b >= mi1Var.h1() && mi1Var.c1()) {
                    mi1Var.k1();
                    break;
                } else {
                    mi1Var.finishFragment();
                    break;
                }
                break;
            case 23:
                xi1 xi1Var = (xi1) obj;
                if (i != -1) {
                    if (i == 1) {
                        xi1Var.n0();
                        break;
                    }
                } else if (!xi1Var.v0) {
                    xi1Var.finishFragment();
                    break;
                } else {
                    xi1Var.r0();
                    break;
                }
                break;
            case 24:
                m82 m82Var = (m82) obj;
                if (i == -1 && !m82Var.j0(true)) {
                    m82Var.finishFragment();
                    break;
                }
                break;
            case 25:
                b92 b92Var = (b92) obj;
                if (i != -1) {
                    if (i == 1) {
                        b92Var.w0();
                        break;
                    }
                } else if (b92Var.i0(true)) {
                    b92Var.finishFragment();
                    break;
                }
                break;
            case 26:
                if (i == -1) {
                    ((ba2) obj).finishFragment();
                    break;
                }
                break;
            case 27:
                if (i == -1) {
                    ((vc2) obj).finishFragment();
                    break;
                }
                break;
            case 28:
                hd2 hd2Var = (hd2) obj;
                if (i != -1) {
                    if (i == 1) {
                        hd2Var.w0(true);
                        break;
                    }
                } else if (hd2Var.i0(true)) {
                    hd2Var.finishFragment();
                    break;
                }
                break;
            default:
                nf2 nf2Var = (nf2) obj;
                if (i != -1) {
                    if (i == 1) {
                        nf2Var.G0();
                        break;
                    }
                } else if (nf2Var.n0(true)) {
                    nf2Var.finishFragment();
                    break;
                }
                break;
        }
    }
}
