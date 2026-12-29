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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class s8 extends c6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ s8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // c6
    public final void b(int i) {
        dc7 dc7Var;
        gva gvaVar;
        gva gvaVar2;
        gva gvaVar3;
        byte b = this.a;
        byte b2 = 18;
        byte b3 = 0;
        byte b4 = 1;
        Object obj = this.b;
        switch (b) {
            case 0:
                if (i == -1) {
                    ((v8) obj).finishFragment();
                    break;
                }
                break;
            case 1:
                if (i == -1) {
                    ((nt) obj).finishFragment();
                    break;
                }
                break;
            case 2:
                if (i == -1) {
                    ((st) obj).finishFragment();
                    break;
                }
                break;
            case 3:
                j40 j40Var = (j40) obj;
                if (i != -1) {
                    j40Var.F0(i);
                    break;
                } else {
                    j40Var.dismiss();
                    break;
                }
            case 4:
                if (i == -1) {
                    ((jz9) obj).finishFragment();
                    break;
                }
                break;
            case 5:
                if (i == -1) {
                    ((y80) obj).finishFragment();
                    break;
                }
                break;
            case 6:
                qd0 qd0Var = (qd0) obj;
                if (i != -1) {
                    if (i == 1) {
                        qd0Var.u0();
                        break;
                    }
                } else if (qd0Var.getParentActivity() != null) {
                    if (!qd0Var.n) {
                        qd0Var.finishFragment();
                        break;
                    } else {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(qd0Var.getParentActivity());
                        String M0 = fj6.M0(2131746810, null);
                        ze zeVar = alertDialog$Builder.a;
                        zeVar.X = M0;
                        zeVar.V = fj6.M0(2131751328, null);
                        alertDialog$Builder.j(fj6.M0(2131747112, null), new bd0(qd0Var, b4));
                        alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                        qd0Var.showDialog(zeVar);
                        zeVar.i();
                        break;
                    }
                }
                break;
            case 7:
                cf0 cf0Var = (cf0) obj;
                if (i != -1) {
                    if (i == 1) {
                        cf0Var.k0();
                        break;
                    }
                } else if (cf0Var.onBackPressed(true)) {
                    cf0Var.finishFragment();
                    break;
                }
                break;
            case 8:
                do0 do0Var = (do0) obj;
                if (i != -1) {
                    if (i != R.id.menu_delete) {
                        if (i == R.id.menu_link) {
                            do0Var.p0();
                            break;
                        }
                    } else {
                        HashSet hashSet = new HashSet();
                        ArrayList arrayList = new ArrayList();
                        HashSet hashSet2 = new HashSet();
                        Iterator it = do0Var.x.iterator();
                        while (it.hasNext()) {
                            int intValue = ((Integer) it.next()).intValue();
                            ArrayList arrayList2 = do0Var.e.a;
                            int size = arrayList2.size();
                            int i2 = 0;
                            while (true) {
                                if (i2 < size) {
                                    Object obj2 = arrayList2.get(i2);
                                    i2++;
                                    dc7Var = (dc7) obj2;
                                    if (dc7Var == null || dc7Var.j1() != intValue) {
                                    }
                                } else {
                                    dc7Var = null;
                                }
                            }
                            eb ebVar = do0Var.f;
                            if (ebVar != null && dc7Var == null) {
                                ArrayList arrayList3 = ebVar.a;
                                int size2 = arrayList3.size();
                                int i3 = 0;
                                while (true) {
                                    if (i3 < size2) {
                                        Object obj3 = arrayList3.get(i3);
                                        i3++;
                                        dc7 dc7Var2 = (dc7) obj3;
                                        if (dc7Var2 != null && dc7Var2.j1() == intValue) {
                                            dc7Var = dc7Var2;
                                        }
                                    }
                                }
                            }
                            if (dc7Var != null) {
                                arrayList.add(dc7Var);
                                hashSet2.add(Integer.valueOf(dc7Var.j1()));
                                hashSet.add(gb.a(dc7Var));
                            }
                        }
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, do0Var.getResourceProvider(), do0Var.getParentActivity());
                        String G = fj6.G(hashSet2.size(), "DeleteOptionsTitle", new Object[0]);
                        ze zeVar2 = alertDialog$Builder2.a;
                        zeVar2.V = G;
                        zeVar2.X = fj6.N0(hashSet2.size() == 1 ? "AreYouSureUnsaveSingleMessage" : "AreYouSureUnsaveFewMessages");
                        alertDialog$Builder2.j(fj6.M0(2131751521, null), new n(do0Var, hashSet2, b2));
                        alertDialog$Builder2.g(fj6.M0(2131752532, null), null);
                        alertDialog$Builder2.c(-1);
                        alertDialog$Builder2.o();
                        break;
                    }
                } else {
                    gvaVar = ((e) do0Var).simpleActionBar;
                    if (!gvaVar.N()) {
                        do0Var.finishFragment();
                        break;
                    } else {
                        do0Var.n0();
                        break;
                    }
                }
                break;
            case 9:
                if (i == -1) {
                    ((rq0) obj).finishFragment();
                    break;
                }
                break;
            case 10:
                ((kt0) obj).o0(i);
                break;
            case 11:
                if (i == -1) {
                    ((ru0) obj).finishFragment();
                    break;
                }
                break;
            case 12:
                if (i == -1) {
                    ((d01) obj).dismiss();
                    break;
                }
                break;
            case 13:
                y51 y51Var = (y51) obj;
                if (i != -1) {
                    if (i == 1) {
                        y51Var.s0();
                        break;
                    }
                } else if (y51Var.onBackPressed(true)) {
                    y51Var.finishFragment();
                    break;
                }
                break;
            case 14:
                if (i == -1) {
                    ((w71) obj).finishFragment();
                    break;
                }
                break;
            case 15:
                t81 t81Var = (t81) obj;
                if (i != -1) {
                    if (i != 1) {
                        if (i != 3) {
                            if (i == 4) {
                                t81Var.p0(true);
                                break;
                            }
                        } else {
                            t81Var.p0(false);
                            break;
                        }
                    } else {
                        t81Var.q0();
                        break;
                    }
                } else {
                    gvaVar2 = ((e) t81Var).simpleActionBar;
                    if (!gvaVar2.N()) {
                        t81Var.finishFragment();
                        break;
                    } else {
                        x81 x81Var = t81Var.h0;
                        if (x81Var != null) {
                            x81Var.d();
                        }
                        e81 e81Var = t81Var.Q;
                        if (e81Var != null) {
                            e81Var.f(false);
                            t81Var.Q.e();
                            break;
                        }
                    }
                }
                break;
            case 16:
                ea1 ea1Var = (ea1) obj;
                if (i == -1) {
                    if (ea1Var.T != 0 || ea1Var.U != 0 || ea1Var.K) {
                        ea1Var.K = false;
                        ea1Var.T = 0;
                        ea1Var.U = 0;
                        ea1Var.K0();
                        ea1Var.B0();
                        break;
                    } else {
                        ea1Var.finishFragment();
                        break;
                    }
                }
                break;
            case 17:
                ab1 ab1Var = (ab1) obj;
                if (i != -1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i == 4) {
                                ab1Var.t0(false);
                                o41 J = (ab1Var.s ? v41.Y() : v41.b0(ab1Var)).J(R.raw.contact_check, nm.X2(fj6.M0(2131749101, null)), fj6.M0(2131743300, null), 5000, true, new nt0(this, b2));
                                J.j = 5000;
                                J.j();
                                break;
                            }
                        } else {
                            ab1Var.v0(true);
                            break;
                        }
                    } else {
                        ab1Var.v0(false);
                        break;
                    }
                } else {
                    gvaVar3 = ((e) ab1Var).simpleActionBar;
                    if (!gvaVar3.N()) {
                        ab1Var.finishFragment();
                        break;
                    } else {
                        ab1Var.m0(true);
                        break;
                    }
                }
                break;
            case 18:
                if (i == -1) {
                    ((cc1) obj).finishFragment();
                    break;
                }
                break;
            case 19:
                ag1 ag1Var = (ag1) obj;
                if (i != -1) {
                    if (i == 1) {
                        ag1Var.h0();
                        break;
                    }
                } else {
                    ag1Var.finishFragment();
                    break;
                }
                break;
            case 20:
                ng1 ng1Var = (ng1) obj;
                if (i != -1) {
                    if (i == 1) {
                        ng1Var.t0();
                        ng1Var.s0();
                        break;
                    }
                } else {
                    ng1Var.finishFragment();
                    break;
                }
                break;
            case 21:
                if (i == -1) {
                    ((kh1) obj).finishFragment();
                    break;
                }
                break;
            case 22:
                kj1 kj1Var = (kj1) obj;
                if (i != -1) {
                    if (i == 1) {
                        FrameLayout frameLayout = (FrameLayout) kj1Var.getParentActivity().getWindow().getDecorView();
                        Bitmap createBitmap = Bitmap.createBitmap(frameLayout.getWidth(), frameLayout.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        kj1Var.P.setAlpha(0.0f);
                        frameLayout.draw(canvas);
                        kj1Var.P.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        kj1Var.P.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + nm.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        ui1 ui1Var = new ui1(kj1Var, kj1Var.getParentActivity(), canvas, (kj1Var.P.getMeasuredWidth() / 2.0f) + f, (kj1Var.P.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 0);
                        kj1Var.q0 = ui1Var;
                        ui1Var.setOnTouchListener(new q8((byte) 23));
                        kj1Var.r0 = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        kj1Var.s0 = ofFloat;
                        ofFloat.addUpdateListener(new vi1(kj1Var, b3));
                        kj1Var.s0.addListener(new sz0(kj1Var, (byte) 7));
                        kj1Var.s0.setDuration(400L);
                        kj1Var.s0.setInterpolator(tw3.e);
                        kj1Var.s0.start();
                        frameLayout.addView(kj1Var.q0, new ViewGroup.LayoutParams(-1, -1));
                        nm.h3(new oi1(kj1Var, b4));
                        break;
                    }
                } else if (kj1Var.b >= kj1Var.h1() && kj1Var.c1()) {
                    kj1Var.k1();
                    break;
                } else {
                    kj1Var.finishFragment();
                    break;
                }
                break;
            case 23:
                vj1 vj1Var = (vj1) obj;
                if (i != -1) {
                    if (i == 1) {
                        vj1Var.p0();
                        break;
                    }
                } else if (!vj1Var.v0) {
                    vj1Var.finishFragment();
                    break;
                } else {
                    vj1Var.r0();
                    break;
                }
                break;
            case 24:
                ma2 ma2Var = (ma2) obj;
                if (i == -1 && !ma2Var.l0(true)) {
                    ma2Var.finishFragment();
                    break;
                }
                break;
            case 25:
                bb2 bb2Var = (bb2) obj;
                if (i != -1) {
                    if (i == 1) {
                        bb2Var.w0();
                        break;
                    }
                } else if (bb2Var.k0(true)) {
                    bb2Var.finishFragment();
                    break;
                }
                break;
            case 26:
                if (i == -1) {
                    ((ec2) obj).finishFragment();
                    break;
                }
                break;
            case 27:
                if (i == -1) {
                    ((af2) obj).finishFragment();
                    break;
                }
                break;
            case 28:
                mf2 mf2Var = (mf2) obj;
                if (i != -1) {
                    if (i == 1) {
                        mf2Var.w0(true);
                        break;
                    }
                } else if (mf2Var.k0(true)) {
                    mf2Var.finishFragment();
                    break;
                }
                break;
            default:
                vh2 vh2Var = (vh2) obj;
                if (i != -1) {
                    if (i == 1) {
                        vh2Var.G0();
                        break;
                    }
                } else if (vh2Var.p0(true)) {
                    vh2Var.finishFragment();
                    break;
                }
                break;
        }
    }
}
