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
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.h;
import org.telegram.ui.k;
import org.telegram.ui.l;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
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
                        xc4.g(th, true);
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
        mx mxVar;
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
                ec6 ec6Var = p1Var.d;
                if (ec6Var != null) {
                    p1Var.h.I.n(ec6Var, true);
                    return;
                }
                return;
            case 2:
                ((ce7) this.b).run();
                return;
            case 3:
                er6 er6Var = (er6) this.b;
                Drawable drawable = ActionBarLayout.z1;
                pm.h3(er6Var);
                return;
            case 4:
                ((s7) this.b).setSelectedForDelete(false);
                return;
            case 5:
                y7 y7Var = (y7) this.b;
                y7Var.d0 = true;
                pm.n2(new fe2(y7Var, r4), 8.0f);
                return;
            case 6:
                ((ib) this.b).x.j3.O(true);
                return;
            case 7:
                ((kb) this.b).c();
                return;
            case 8:
                ((dd) this.b).o(true);
                return;
            case 9:
                ((zc) this.b).a();
                return;
            case 10:
                bf bfVar = ((oe) this.b).w;
                int i5 = pm.q.x;
                bfVar.P = i5;
                int min = Math.min(pm.S1() ? pm.R1() ? pm.M(446.0f) : pm.M(496.0f) : pm.M(356.0f), i5 - pm.M(56.0f));
                Rect rect = bfVar.D0;
                int i6 = min + rect.left + rect.right;
                af afVar = bfVar.j1;
                if (afVar != null) {
                    afVar.n(i6);
                    return;
                }
                return;
            case 11:
                qe qeVar = (qe) this.b;
                if (qeVar.m) {
                    qeVar.m = false;
                    pm.r(qeVar.n);
                    ValueAnimator r = qeVar.r(qeVar.k);
                    if (r != null) {
                        r.start();
                        return;
                    }
                    return;
                }
                return;
            case 12:
                af afVar2 = (af) this.b;
                afVar2.d = true;
                afVar2.g();
                return;
            case 13:
                Animation animation = null;
                hf hfVar = (hf) this.b;
                hfVar.q1.setVisibility(0);
                hfVar.s1.setAlpha(0.0f);
                int i7 = hfVar.o1;
                if (i7 != 0 && i7 != -1) {
                    try {
                        animation = AnimationUtils.loadAnimation(hfVar.getContext(), i7);
                    } catch (Resources.NotFoundException e) {
                        xc4.g(e, true);
                    }
                }
                View view = hfVar.r1;
                if (animation != null) {
                    view.startAnimation(animation);
                } else {
                    view.setAlpha(0.0f);
                    hfVar.r1.animate().setDuration(300L).alpha(1.0f).start();
                }
                hfVar.s1.animate().setDuration(300L).alpha(1.0f).setListener(new ef(hfVar, (byte) 0)).start();
                return;
            case 14:
                rk rkVar = (rk) this.b;
                rkVar.requestFocus();
                pm.J3(rkVar);
                return;
            case 15:
                pm.J3((EditText) this.b);
                return;
            case 16:
                ifa ifaVar = (ifa) this.b;
                if (ifaVar.getAdapter() != null) {
                    ifaVar.getAdapter().f();
                    return;
                }
                return;
            case 17:
                en enVar = (en) this.b;
                SparseArray sparseArray = en.r;
                enVar.t();
                return;
            case 18:
                an anVar = (an) this.b;
                ArrayList arrayList = new ArrayList(anVar.c);
                anVar.c.clear();
                hg7.c0(anVar.e).a.b(new wm(anVar, arrayList, (byte) 0));
                anVar.d = null;
                return;
            case 19:
                ((cn) this.b).invalidate();
                return;
            case 20:
                ((eoa) this.b).h();
                return;
            case 21:
                ((pt) this.b).presentFragment(new PremiumPreviewFragment(0, "settings"));
                return;
            case 22:
                ((ov) this.b).a(2, false);
                return;
            case 23:
                l lVar = ((kv) this.b).b;
                lVar.W0.e();
                Runnable runnable = lVar.e0;
                if (runnable != null) {
                    runnable.run();
                    lVar.e0 = null;
                    return;
                }
                return;
            case 24:
                l lVar2 = ((h) ((zv) this.b).b).y;
                View view2 = lVar2.S;
                if (view2 != null) {
                    lVar2.T.addView(view2, f2i.c(-1.0f, -1));
                    lVar2.T.setVisibility(0);
                    return;
                }
                return;
            case 25:
                i4h.u(((h) ((aw) this.b).b).getContext(), "https://play.google.com/store/apps/details?id=com.google.android.webview");
                return;
            case 26:
                ((kw) this.b).requestLayout();
                return;
            case 27:
                wx wxVar = (wx) this.b;
                wxVar.release();
                wxVar.O.p();
                return;
            case 28:
                hy hyVar = (hy) this.b;
                ArrayList arrayList2 = new ArrayList(hyVar.d);
                int size = arrayList2.size();
                l lVar3 = hyVar.Q;
                int i8 = size + (lVar3.O == null ? (byte) 0 : (byte) 1);
                int[] iArr = new int[i8];
                int[] iArr2 = new int[i8];
                k kVar = lVar3.y0[0];
                if (kVar == null || (mxVar = kVar.b) == null) {
                    return;
                }
                Point point = pm.q;
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(point.x, TLObject.FLAG_31);
                int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31);
                int i9 = 0;
                int i10 = 0;
                while (i9 < i8) {
                    if (!hyVar.M) {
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
                    oic oicVar = (i < 0 || i >= arrayList2.size()) ? null : (oic) arrayList2.get(i);
                    if (oicVar == null || oicVar.cachedHeight == 0 || oicVar.cachedWidth != View.MeasureSpec.getSize(makeMeasureSpec)) {
                        z89 a = hyVar.a(mxVar, hy.I(oicVar));
                        View view3 = a.a;
                        i2 = i9;
                        i3 = i10;
                        hyVar.H(a.f, a, oicVar, i, arrayList2.size(), true);
                        view3.measure(makeMeasureSpec, makeMeasureSpec2);
                        int measuredHeight = view3.getMeasuredHeight();
                        iArr[i2] = measuredHeight;
                        if (oicVar != null) {
                            oicVar.cachedHeight = measuredHeight;
                            oicVar.cachedWidth = View.MeasureSpec.getSize(makeMeasureSpec);
                        }
                        int i112 = i2 - 1;
                        iArr2[i2] = (i112 < 0 ? 0 : iArr2[i112]) + iArr[i2];
                        i10 = i3 + iArr[i2];
                        i9 = i2 + 1;
                        i4 = 0;
                    } else {
                        iArr[i9] = oicVar.cachedHeight;
                        i2 = i9;
                        i3 = i10;
                        int i1122 = i2 - 1;
                        iArr2[i2] = (i1122 < 0 ? 0 : iArr2[i1122]) + iArr[i2];
                        i10 = i3 + iArr[i2];
                        i9 = i2 + 1;
                        i4 = 0;
                    }
                }
                pm.h3(new ce7(hyVar, i10, iArr, iArr2));
                return;
            default:
                bz bzVar = (bz) this.b;
                synchronized (bzVar.a) {
                    if (bzVar.m) {
                        return;
                    }
                    long j = bzVar.l - 1;
                    bzVar.l = j;
                    if (j > 0) {
                        return;
                    }
                    if (j < 0) {
                        bzVar.c(new IllegalStateException());
                        return;
                    } else {
                        bzVar.a();
                        return;
                    }
                }
        }
    }
}
