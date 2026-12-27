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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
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
        hh7 hh7Var;
        o3b o3bVar;
        o3b o3bVar2;
        o3b o3bVar3;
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
                    ((bu) obj).finishFragment();
                    break;
                }
                break;
            case 2:
                if (i == -1) {
                    ((gu) obj).finishFragment();
                    break;
                }
                break;
            case 3:
                y40 y40Var = (y40) obj;
                if (i != -1) {
                    y40Var.F0(i);
                    break;
                } else {
                    y40Var.dismiss();
                    break;
                }
            case 4:
                if (i == -1) {
                    ((z5a) obj).finishFragment();
                    break;
                }
                break;
            case 5:
                if (i == -1) {
                    ((o90) obj).finishFragment();
                    break;
                }
                break;
            case 6:
                ge0 ge0Var = (ge0) obj;
                if (i != -1) {
                    if (i == 1) {
                        ge0Var.u0();
                        break;
                    }
                } else if (ge0Var.getParentActivity() != null) {
                    if (!ge0Var.n) {
                        ge0Var.finishFragment();
                        break;
                    } else {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ge0Var.getParentActivity());
                        String M0 = oo6.M0(2131746843, null);
                        df dfVar = alertDialog$Builder.a;
                        dfVar.X = M0;
                        dfVar.V = oo6.M0(2131751328, null);
                        alertDialog$Builder.j(oo6.M0(2131747145, null), new rd0(ge0Var, b4));
                        alertDialog$Builder.g(oo6.M0(2131752532, null), null);
                        ge0Var.showDialog(dfVar);
                        dfVar.i();
                        break;
                    }
                }
                break;
            case 7:
                vf0 vf0Var = (vf0) obj;
                if (i != -1) {
                    if (i == 1) {
                        vf0Var.k0();
                        break;
                    }
                } else if (vf0Var.onBackPressed(true)) {
                    vf0Var.finishFragment();
                    break;
                }
                break;
            case 8:
                zo0 zo0Var = (zo0) obj;
                if (i != -1) {
                    if (i != R.id.menu_delete) {
                        if (i == R.id.menu_link) {
                            zo0Var.p0();
                            break;
                        }
                    } else {
                        HashSet hashSet = new HashSet();
                        ArrayList arrayList = new ArrayList();
                        HashSet hashSet2 = new HashSet();
                        Iterator it = zo0Var.x.iterator();
                        while (it.hasNext()) {
                            int intValue = ((Integer) it.next()).intValue();
                            ArrayList arrayList2 = zo0Var.e.a;
                            int size = arrayList2.size();
                            int i2 = 0;
                            while (true) {
                                if (i2 < size) {
                                    Object obj2 = arrayList2.get(i2);
                                    i2++;
                                    hh7Var = (hh7) obj2;
                                    if (hh7Var == null || hh7Var.i1() != intValue) {
                                    }
                                } else {
                                    hh7Var = null;
                                }
                            }
                            gb gbVar = zo0Var.f;
                            if (gbVar != null && hh7Var == null) {
                                ArrayList arrayList3 = gbVar.a;
                                int size2 = arrayList3.size();
                                int i3 = 0;
                                while (true) {
                                    if (i3 < size2) {
                                        Object obj3 = arrayList3.get(i3);
                                        i3++;
                                        hh7 hh7Var2 = (hh7) obj3;
                                        if (hh7Var2 != null && hh7Var2.i1() == intValue) {
                                            hh7Var = hh7Var2;
                                        }
                                    }
                                }
                            }
                            if (hh7Var != null) {
                                arrayList.add(hh7Var);
                                hashSet2.add(Integer.valueOf(hh7Var.i1()));
                                hashSet.add(ib.a(hh7Var));
                            }
                        }
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, zo0Var.getResourceProvider(), zo0Var.getParentActivity());
                        String G = oo6.G(hashSet2.size(), "DeleteOptionsTitle", new Object[0]);
                        df dfVar2 = alertDialog$Builder2.a;
                        dfVar2.V = G;
                        dfVar2.X = oo6.N0(hashSet2.size() == 1 ? "AreYouSureUnsaveSingleMessage" : "AreYouSureUnsaveFewMessages");
                        alertDialog$Builder2.j(oo6.M0(2131751521, null), new n(zo0Var, hashSet2, b2));
                        alertDialog$Builder2.g(oo6.M0(2131752532, null), null);
                        alertDialog$Builder2.c(-1);
                        alertDialog$Builder2.o();
                        break;
                    }
                } else {
                    o3bVar = ((e) zo0Var).simpleActionBar;
                    if (!o3bVar.M()) {
                        zo0Var.finishFragment();
                        break;
                    } else {
                        zo0Var.n0();
                        break;
                    }
                }
                break;
            case 9:
                if (i == -1) {
                    ((pr0) obj).finishFragment();
                    break;
                }
                break;
            case 10:
                ((iu0) obj).o0(i);
                break;
            case 11:
                if (i == -1) {
                    ((rv0) obj).finishFragment();
                    break;
                }
                break;
            case 12:
                if (i == -1) {
                    ((e11) obj).dismiss();
                    break;
                }
                break;
            case 13:
                z61 z61Var = (z61) obj;
                if (i != -1) {
                    if (i == 1) {
                        z61Var.s0();
                        break;
                    }
                } else if (z61Var.onBackPressed(true)) {
                    z61Var.finishFragment();
                    break;
                }
                break;
            case 14:
                if (i == -1) {
                    ((z81) obj).finishFragment();
                    break;
                }
                break;
            case 15:
                w91 w91Var = (w91) obj;
                if (i != -1) {
                    if (i != 1) {
                        if (i != 3) {
                            if (i == 4) {
                                w91Var.p0(true);
                                break;
                            }
                        } else {
                            w91Var.p0(false);
                            break;
                        }
                    } else {
                        w91Var.q0();
                        break;
                    }
                } else {
                    o3bVar2 = ((e) w91Var).simpleActionBar;
                    if (!o3bVar2.M()) {
                        w91Var.finishFragment();
                        break;
                    } else {
                        aa1 aa1Var = w91Var.h0;
                        if (aa1Var != null) {
                            aa1Var.d();
                        }
                        h91 h91Var = w91Var.Q;
                        if (h91Var != null) {
                            h91Var.f(false);
                            w91Var.Q.e();
                            break;
                        }
                    }
                }
                break;
            case 16:
                hb1 hb1Var = (hb1) obj;
                if (i == -1) {
                    if (hb1Var.T != 0 || hb1Var.U != 0 || hb1Var.K) {
                        hb1Var.K = false;
                        hb1Var.T = 0;
                        hb1Var.U = 0;
                        hb1Var.K0();
                        hb1Var.B0();
                        break;
                    } else {
                        hb1Var.finishFragment();
                        break;
                    }
                }
                break;
            case 17:
                fc1 fc1Var = (fc1) obj;
                if (i != -1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i == 4) {
                                fc1Var.t0(false);
                                p51 J = (fc1Var.s ? w51.Y() : w51.b0(fc1Var)).J(R.raw.contact_check, an.X2(oo6.M0(2131749101, null)), oo6.M0(2131743334, null), 5000, true, new lu0(this, b2));
                                J.j = 5000;
                                J.j();
                                break;
                            }
                        } else {
                            fc1Var.v0(true);
                            break;
                        }
                    } else {
                        fc1Var.v0(false);
                        break;
                    }
                } else {
                    o3bVar3 = ((e) fc1Var).simpleActionBar;
                    if (!o3bVar3.M()) {
                        fc1Var.finishFragment();
                        break;
                    } else {
                        fc1Var.m0(true);
                        break;
                    }
                }
                break;
            case 18:
                if (i == -1) {
                    ((id1) obj).finishFragment();
                    break;
                }
                break;
            case 19:
                hh1 hh1Var = (hh1) obj;
                if (i != -1) {
                    if (i == 1) {
                        hh1Var.h0();
                        break;
                    }
                } else {
                    hh1Var.finishFragment();
                    break;
                }
                break;
            case 20:
                th1 th1Var = (th1) obj;
                if (i != -1) {
                    if (i == 1) {
                        th1Var.t0();
                        th1Var.s0();
                        break;
                    }
                } else {
                    th1Var.finishFragment();
                    break;
                }
                break;
            case 21:
                if (i == -1) {
                    ((ti1) obj).finishFragment();
                    break;
                }
                break;
            case 22:
                tk1 tk1Var = (tk1) obj;
                if (i != -1) {
                    if (i == 1) {
                        FrameLayout frameLayout = (FrameLayout) tk1Var.getParentActivity().getWindow().getDecorView();
                        Bitmap createBitmap = Bitmap.createBitmap(frameLayout.getWidth(), frameLayout.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        tk1Var.P.setAlpha(0.0f);
                        frameLayout.draw(canvas);
                        tk1Var.P.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        tk1Var.P.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + an.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        dk1 dk1Var = new dk1(tk1Var, tk1Var.getParentActivity(), canvas, (tk1Var.P.getMeasuredWidth() / 2.0f) + f, (tk1Var.P.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 0);
                        tk1Var.q0 = dk1Var;
                        dk1Var.setOnTouchListener(new s8((byte) 23));
                        tk1Var.r0 = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        tk1Var.s0 = ofFloat;
                        ofFloat.addUpdateListener(new ek1(tk1Var, b3));
                        tk1Var.s0.addListener(new k01(tk1Var, (byte) 8));
                        tk1Var.s0.setDuration(400L);
                        tk1Var.s0.setInterpolator(sz3.e);
                        tk1Var.s0.start();
                        frameLayout.addView(tk1Var.q0, new ViewGroup.LayoutParams(-1, -1));
                        an.h3(new yj1(tk1Var, b4));
                        break;
                    }
                } else if (tk1Var.b >= tk1Var.h1() && tk1Var.c1()) {
                    tk1Var.k1();
                    break;
                } else {
                    tk1Var.finishFragment();
                    break;
                }
                break;
            case 23:
                el1 el1Var = (el1) obj;
                if (i != -1) {
                    if (i == 1) {
                        el1Var.p0();
                        break;
                    }
                } else if (!el1Var.v0) {
                    el1Var.finishFragment();
                    break;
                } else {
                    el1Var.r0();
                    break;
                }
                break;
            case 24:
                mc2 mc2Var = (mc2) obj;
                if (i == -1 && !mc2Var.l0(true)) {
                    mc2Var.finishFragment();
                    break;
                }
                break;
            case 25:
                bd2 bd2Var = (bd2) obj;
                if (i != -1) {
                    if (i == 1) {
                        bd2Var.w0();
                        break;
                    }
                } else if (bd2Var.k0(true)) {
                    bd2Var.finishFragment();
                    break;
                }
                break;
            case 26:
                if (i == -1) {
                    ((ke2) obj).finishFragment();
                    break;
                }
                break;
            case 27:
                if (i == -1) {
                    ((hh2) obj).finishFragment();
                    break;
                }
                break;
            case 28:
                th2 th2Var = (th2) obj;
                if (i != -1) {
                    if (i == 1) {
                        th2Var.w0(true);
                        break;
                    }
                } else if (th2Var.k0(true)) {
                    th2Var.finishFragment();
                    break;
                }
                break;
            default:
                gk2 gk2Var = (gk2) obj;
                if (i != -1) {
                    if (i == 1) {
                        gk2Var.G0();
                        break;
                    }
                } else if (gk2Var.p0(true)) {
                    gk2Var.finishFragment();
                    break;
                }
                break;
        }
    }
}
