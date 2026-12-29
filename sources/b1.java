// default package

import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.SparseArray;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.EditText;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.h;
import org.telegram.ui.k;
import org.telegram.ui.l;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class b1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ b1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a() {
        int i;
        int i2;
        d1 d1Var = (d1) this.b;
        while (true) {
            synchronized (d1Var.a) {
                while (!d1Var.e) {
                    try {
                        d1Var.a.wait();
                    } catch (InterruptedException unused) {
                    }
                }
                i = d1Var.f;
                i2 = d1Var.g + 1;
                d1Var.g = i2;
            }
            d1Var.b.obtainMessage(1, i2, i).sendToTarget();
            try {
                Thread.sleep(5000L);
                if (d1Var.e && d1Var.f == i && d1Var.h != i2 && !d1Var.i) {
                    d1Var.i = true;
                    try {
                        d1Var.d.run();
                    } catch (Throwable th) {
                        ug4.g(th, true);
                    }
                }
            } catch (InterruptedException unused2) {
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00e1  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        qx qxVar;
        int i;
        int i2;
        int i3;
        int i4 = 0;
        switch (this.a) {
            case 0:
                a();
                return;
            case 1:
                p1 p1Var = (p1) this.b;
                uh6 uh6Var = p1Var.d;
                if (uh6Var != null) {
                    p1Var.h.I.m(uh6Var, true);
                    return;
                }
                return;
            case 2:
                ((qm7) this.b).run();
                return;
            case 3:
                ww6 ww6Var = (ww6) this.b;
                Drawable drawable = ActionBarLayout.z1;
                nm.h3(ww6Var);
                return;
            case 4:
                ((q7) this.b).setSelectedForDelete(false);
                return;
            case 5:
                w7 w7Var = (w7) this.b;
                w7Var.d0 = true;
                nm.n2(new ng2(w7Var, r4), 8.0f);
                return;
            case 6:
                ((gb) this.b).x.j3.O(true);
                return;
            case 7:
                ((ib) this.b).c();
                return;
            case 8:
                ((bd) this.b).o(true);
                return;
            case 9:
                ((xc) this.b).a();
                return;
            case 10:
                ze zeVar = ((me) this.b).w;
                int i5 = nm.q.x;
                zeVar.P = i5;
                int min = Math.min(nm.S1() ? nm.R1() ? nm.M(446.0f) : nm.M(496.0f) : nm.M(356.0f), i5 - nm.M(56.0f));
                Rect rect = zeVar.D0;
                int i6 = min + rect.left + rect.right;
                ye yeVar = zeVar.j1;
                if (yeVar != null) {
                    yeVar.n(i6);
                    return;
                }
                return;
            case 11:
                oe oeVar = (oe) this.b;
                if (oeVar.m) {
                    oeVar.m = false;
                    nm.r(oeVar.n);
                    ValueAnimator r = oeVar.r(oeVar.k);
                    if (r != null) {
                        r.start();
                        return;
                    }
                    return;
                }
                return;
            case 12:
                ye yeVar2 = (ye) this.b;
                yeVar2.d = true;
                yeVar2.g();
                return;
            case 13:
                Animation animation = null;
                ff ffVar = (ff) this.b;
                ffVar.q1.setVisibility(0);
                ffVar.s1.setAlpha(0.0f);
                int i7 = ffVar.o1;
                if (i7 != 0 && i7 != -1) {
                    try {
                        animation = AnimationUtils.loadAnimation(ffVar.getContext(), i7);
                    } catch (Resources.NotFoundException e) {
                        ug4.g(e, true);
                    }
                }
                View view = ffVar.r1;
                if (animation != null) {
                    view.startAnimation(animation);
                } else {
                    view.setAlpha(0.0f);
                    ffVar.r1.animate().setDuration(300L).alpha(1.0f).start();
                }
                ffVar.s1.animate().setDuration(300L).alpha(1.0f).setListener(new cf(ffVar, (byte) 0)).start();
                return;
            case 14:
                pk pkVar = (pk) this.b;
                pkVar.requestFocus();
                nm.J3(pkVar);
                return;
            case 15:
                nm.J3((EditText) this.b);
                return;
            case 16:
                kqa kqaVar = (kqa) this.b;
                if (kqaVar.getAdapter() != null) {
                    kqaVar.getAdapter().f();
                    return;
                }
                return;
            case 17:
                cn cnVar = (cn) this.b;
                SparseArray sparseArray = cn.r;
                cnVar.t();
                return;
            case 18:
                ym ymVar = (ym) this.b;
                ArrayList arrayList = new ArrayList(ymVar.c);
                ymVar.c.clear();
                cn7.c0(ymVar.e).a.b(new um(ymVar, arrayList, (byte) 0));
                ymVar.d = null;
                return;
            case 19:
                ((an) this.b).invalidate();
                return;
            case 20:
                ((sza) this.b).h();
                return;
            case 21:
                ((nt) this.b).presentFragment(new PremiumPreviewFragment(0, "settings"));
                return;
            case 22:
                ((nv) this.b).a(2, false);
                return;
            case 23:
                l lVar = ((jv) this.b).b;
                lVar.W0.e();
                Runnable runnable = lVar.e0;
                if (runnable != null) {
                    runnable.run();
                    lVar.e0 = null;
                    return;
                }
                return;
            case 24:
                l lVar2 = ((h) ((aw) this.b).b).y;
                View view2 = lVar2.S;
                if (view2 != null) {
                    lVar2.T.addView(view2, euh.c(-1.0f, -1));
                    lVar2.T.setVisibility(0);
                    return;
                }
                return;
            case 25:
                f21.u(((h) ((bw) this.b).b).getContext(), "https://play.google.com/store/apps/details?id=com.google.android.webview");
                return;
            case 26:
                ((lw) this.b).requestLayout();
                return;
            case 27:
                ay ayVar = (ay) this.b;
                ayVar.release();
                ayVar.O.p();
                return;
            case 28:
                my myVar = (my) this.b;
                ArrayList arrayList2 = new ArrayList(myVar.d);
                int size = arrayList2.size();
                l lVar3 = myVar.Q;
                int i8 = size + (lVar3.O == null ? (byte) 0 : (byte) 1);
                int[] iArr = new int[i8];
                int[] iArr2 = new int[i8];
                k kVar = lVar3.y0[0];
                if (kVar == null || (qxVar = kVar.b) == null) {
                    return;
                }
                Point point = nm.q;
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(point.x, TLObject.FLAG_31);
                int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31);
                int i9 = 0;
                int i10 = 0;
                while (i9 < i8) {
                    if (!myVar.M) {
                        i = i9;
                    } else if (i9 == 0) {
                        iArr[i4] = i4;
                        i2 = i9;
                        i3 = i10;
                        int i11 = i2 - 1;
                        iArr2[i2] = (i11 < 0 ? 0 : iArr2[i11]) + iArr[i2];
                        i10 = i3 + iArr[i2];
                        i9 = i2 + 1;
                        i4 = 0;
                    } else {
                        i = i9 - 1;
                    }
                    TL_iv.PageBlock pageBlock = (i < 0 || i >= arrayList2.size()) ? null : (TL_iv.PageBlock) arrayList2.get(i);
                    if (pageBlock == null || pageBlock.cachedHeight == 0 || pageBlock.cachedWidth != View.MeasureSpec.getSize(makeMeasureSpec)) {
                        ci9 a = myVar.a(qxVar, my.I(pageBlock));
                        View view3 = a.a;
                        i2 = i9;
                        i3 = i10;
                        myVar.H(a.f, a, pageBlock, i, arrayList2.size(), true);
                        view3.measure(makeMeasureSpec, makeMeasureSpec2);
                        int measuredHeight = view3.getMeasuredHeight();
                        iArr[i2] = measuredHeight;
                        if (pageBlock != null) {
                            pageBlock.cachedHeight = measuredHeight;
                            pageBlock.cachedWidth = View.MeasureSpec.getSize(makeMeasureSpec);
                        }
                        int i112 = i2 - 1;
                        iArr2[i2] = (i112 < 0 ? 0 : iArr2[i112]) + iArr[i2];
                        i10 = i3 + iArr[i2];
                        i9 = i2 + 1;
                        i4 = 0;
                    } else {
                        iArr[i9] = pageBlock.cachedHeight;
                        i2 = i9;
                        i3 = i10;
                        int i1122 = i2 - 1;
                        iArr2[i2] = (i1122 < 0 ? 0 : iArr2[i1122]) + iArr[i2];
                        i10 = i3 + iArr[i2];
                        i9 = i2 + 1;
                        i4 = 0;
                    }
                }
                nm.h3(new qm7(myVar, i10, iArr, iArr2));
                return;
            default:
                gz gzVar = (gz) this.b;
                synchronized (gzVar.a) {
                    if (gzVar.m) {
                        return;
                    }
                    long j = gzVar.l - 1;
                    gzVar.l = j;
                    if (j > 0) {
                        return;
                    }
                    if (j < 0) {
                        gzVar.c(new IllegalStateException());
                        return;
                    } else {
                        gzVar.a();
                        return;
                    }
                }
        }
    }
}
