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
import org.telegram.ui.j;
import org.telegram.ui.m;
import org.telegram.ui.o;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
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
                        lk4.g(th, true);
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
        fy fyVar;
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
                un6 un6Var = p1Var.d;
                if (un6Var != null) {
                    p1Var.h.I.m(un6Var, true);
                    return;
                }
                return;
            case 2:
                ((bs7) this.b).run();
                return;
            case 3:
                z17 z17Var = (z17) this.b;
                Drawable drawable = ActionBarLayout.z1;
                an.h3(z17Var);
                return;
            case 4:
                ((s7) this.b).setSelectedForDelete(false);
                return;
            case 5:
                y7 y7Var = (y7) this.b;
                y7Var.d0 = true;
                an.n2(new xi2(y7Var, r4), 8.0f);
                return;
            case 6:
                ((ib) this.b).x.j3.O(true);
                return;
            case 7:
                ((kb) this.b).c();
                return;
            case 8:
                ((fd) this.b).o(true);
                return;
            case 9:
                ((bd) this.b).a();
                return;
            case 10:
                df dfVar = ((qe) this.b).w;
                int i5 = an.q.x;
                dfVar.P = i5;
                int min = Math.min(an.S1() ? an.R1() ? an.M(446.0f) : an.M(496.0f) : an.M(356.0f), i5 - an.M(56.0f));
                Rect rect = dfVar.D0;
                int i6 = min + rect.left + rect.right;
                cf cfVar = dfVar.j1;
                if (cfVar != null) {
                    cfVar.n(i6);
                    return;
                }
                return;
            case 11:
                se seVar = (se) this.b;
                if (seVar.m) {
                    seVar.m = false;
                    an.r(seVar.n);
                    ValueAnimator r = seVar.r(seVar.k);
                    if (r != null) {
                        r.start();
                        return;
                    }
                    return;
                }
                return;
            case 12:
                cf cfVar2 = (cf) this.b;
                cfVar2.d = true;
                cfVar2.g();
                return;
            case 13:
                Animation animation = null;
                kf kfVar = (kf) this.b;
                kfVar.q1.setVisibility(0);
                kfVar.s1.setAlpha(0.0f);
                int i7 = kfVar.o1;
                if (i7 != 0 && i7 != -1) {
                    try {
                        animation = AnimationUtils.loadAnimation(kfVar.getContext(), i7);
                    } catch (Resources.NotFoundException e) {
                        lk4.g(e, true);
                    }
                }
                View view = kfVar.r1;
                if (animation != null) {
                    view.startAnimation(animation);
                } else {
                    view.setAlpha(0.0f);
                    kfVar.r1.animate().setDuration(300L).alpha(1.0f).start();
                }
                kfVar.s1.animate().setDuration(300L).alpha(1.0f).setListener(new gf(kfVar, (byte) 0)).start();
                return;
            case 14:
                cl clVar = (cl) this.b;
                clVar.requestFocus();
                an.J3(clVar);
                return;
            case 15:
                an.J3((EditText) this.b);
                return;
            case 16:
                cya cyaVar = (cya) this.b;
                if (cyaVar.getAdapter() != null) {
                    cyaVar.getAdapter().f();
                    return;
                }
                return;
            case 17:
                pn pnVar = (pn) this.b;
                SparseArray sparseArray = pn.r;
                pnVar.t();
                return;
            case 18:
                ln lnVar = (ln) this.b;
                ArrayList arrayList = new ArrayList(lnVar.c);
                lnVar.c.clear();
                ms7.b0(lnVar.e).a.b(new hn(lnVar, arrayList, (byte) 0));
                lnVar.d = null;
                return;
            case 19:
                ((nn) this.b).invalidate();
                return;
            case 20:
                ((a8b) this.b).h();
                return;
            case 21:
                ((bu) this.b).presentFragment(new PremiumPreviewFragment(0, "settings"));
                return;
            case 22:
                ((bw) this.b).a(2, false);
                return;
            case 23:
                o oVar = ((xv) this.b).a;
                oVar.W0.e();
                Runnable runnable = oVar.e0;
                if (runnable != null) {
                    runnable.run();
                    oVar.e0 = null;
                    return;
                }
                return;
            case 24:
                o oVar2 = ((j) ((ow) this.b).b).y;
                View view2 = oVar2.S;
                if (view2 != null) {
                    oVar2.T.addView(view2, hyg.c(-1.0f, -1));
                    oVar2.T.setVisibility(0);
                    return;
                }
                return;
            case 25:
                f31.u(((j) ((pw) this.b).b).getContext(), "https://play.google.com/store/apps/details?id=com.google.android.webview");
                return;
            case 26:
                ((zw) this.b).requestLayout();
                return;
            case 27:
                qy qyVar = (qy) this.b;
                qyVar.release();
                qyVar.O.p();
                return;
            case 28:
                bz bzVar = (bz) this.b;
                ArrayList arrayList2 = new ArrayList(bzVar.d);
                int size = arrayList2.size();
                o oVar3 = bzVar.Q;
                int i8 = size + (oVar3.O == null ? (byte) 0 : (byte) 1);
                int[] iArr = new int[i8];
                int[] iArr2 = new int[i8];
                m mVar = oVar3.y0[0];
                if (mVar == null || (fyVar = mVar.b) == null) {
                    return;
                }
                Point point = an.q;
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(point.x, TLObject.FLAG_31);
                int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31);
                int i9 = 0;
                int i10 = 0;
                while (i9 < i8) {
                    if (!bzVar.M) {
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
                        qo9 a = bzVar.a(fyVar, bz.I(pageBlock));
                        View view3 = a.a;
                        i2 = i9;
                        i3 = i10;
                        bzVar.H(a.f, a, pageBlock, i, arrayList2.size(), true);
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
                an.h3(new bs7(bzVar, i10, iArr, iArr2));
                return;
            default:
                vz vzVar = (vz) this.b;
                synchronized (vzVar.a) {
                    if (vzVar.m) {
                        return;
                    }
                    long j = vzVar.l - 1;
                    vzVar.l = j;
                    if (j > 0) {
                        return;
                    }
                    if (j < 0) {
                        vzVar.c(new IllegalStateException());
                        return;
                    } else {
                        vzVar.a();
                        return;
                    }
                }
        }
    }
}
