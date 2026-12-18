// default package

import android.animation.ValueAnimator;
import android.content.DialogInterface;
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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ b1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a() {
        xy xyVar = (xy) this.b;
        synchronized (xyVar.a) {
            if (xyVar.m) {
                return;
            }
            long j = xyVar.l - 1;
            xyVar.l = j;
            if (j > 0) {
                return;
            }
            if (j < 0) {
                xyVar.c(new IllegalStateException());
            } else {
                xyVar.a();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00db  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        int i2;
        gx gxVar;
        int i3;
        int i4;
        int i5;
        int i6 = 0;
        switch (this.a) {
            case 0:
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
                                pj4.g(th, true);
                            }
                        }
                    } catch (InterruptedException unused2) {
                    }
                }
                break;
            case 1:
                p1 p1Var = (p1) this.b;
                um6 um6Var = p1Var.d;
                if (um6Var != null) {
                    p1Var.h.I.m(um6Var, true);
                    return;
                }
                return;
            case 2:
                ((ir7) this.b).run();
                return;
            case 3:
                i17 i17Var = (i17) this.b;
                Drawable drawable = ActionBarLayout.z1;
                cm.f3(i17Var);
                return;
            case 4:
                ((s7) this.b).setSelectedForDelete(false);
                return;
            case 5:
                y7 y7Var = (y7) this.b;
                y7Var.d0 = true;
                cm.m2(new di2(y7Var, r5), 8.0f);
                return;
            case 6:
                ((ib) this.b).x.k3.O(true);
                return;
            case 7:
                ((kb) this.b).c();
                return;
            case 8:
                ee eeVar = ((qd) this.b).w;
                int i7 = cm.q.x;
                eeVar.P = i7;
                int min = Math.min(cm.R1() ? cm.Q1() ? cm.M(446.0f) : cm.M(496.0f) : cm.M(356.0f), i7 - cm.M(56.0f));
                Rect rect = eeVar.D0;
                int i8 = min + rect.left + rect.right;
                de deVar = eeVar.j1;
                if (deVar != null) {
                    deVar.n(i8);
                    return;
                }
                return;
            case 9:
                td tdVar = (td) this.b;
                if (tdVar.m) {
                    tdVar.m = false;
                    cm.r(tdVar.n);
                    ValueAnimator r = tdVar.r(tdVar.k);
                    if (r != null) {
                        r.start();
                        return;
                    }
                    return;
                }
                return;
            case 10:
                de deVar2 = (de) this.b;
                deVar2.d = true;
                deVar2.g();
                return;
            case 11:
                Animation animation = null;
                ke keVar = (ke) this.b;
                keVar.q1.setVisibility(0);
                keVar.s1.setAlpha(0.0f);
                int i9 = keVar.o1;
                if (i9 != 0 && i9 != -1) {
                    try {
                        animation = AnimationUtils.loadAnimation(keVar.getContext(), i9);
                    } catch (Resources.NotFoundException e) {
                        pj4.g(e, true);
                    }
                }
                View view = keVar.r1;
                if (animation != null) {
                    view.startAnimation(animation);
                } else {
                    view.setAlpha(0.0f);
                    keVar.r1.animate().setDuration(300L).alpha(1.0f).start();
                }
                keVar.s1.animate().setDuration(300L).alpha(1.0f).setListener(new he(keVar, (byte) 0)).start();
                return;
            case 12:
                dk dkVar = (dk) this.b;
                dkVar.requestFocus();
                cm.H3(dkVar);
                return;
            case 13:
                cm.H3((EditText) this.b);
                return;
            case 14:
                txa txaVar = (txa) this.b;
                if (txaVar.getAdapter() != null) {
                    txaVar.getAdapter().f();
                    return;
                }
                return;
            case 15:
                rm rmVar = (rm) this.b;
                SparseArray sparseArray = rm.r;
                rmVar.t();
                return;
            case 16:
                nm nmVar = (nm) this.b;
                ArrayList arrayList = new ArrayList(nmVar.c);
                nmVar.c.clear();
                sr7.a0(nmVar.e).a.b(new jm(nmVar, arrayList, (byte) 0));
                nmVar.d = null;
                return;
            case 17:
                ((pm) this.b).invalidate();
                return;
            case 18:
                ((j7b) this.b).h();
                return;
            case 19:
                ((ct) this.b).presentFragment(new PremiumPreviewFragment(0, "settings"));
                return;
            case 20:
                ((dv) this.b).a(2, false);
                return;
            case 21:
                o oVar = ((zu) this.b).a;
                oVar.W0.e();
                Runnable runnable = oVar.e0;
                if (runnable != null) {
                    runnable.run();
                    oVar.e0 = null;
                    return;
                }
                return;
            case 22:
                o oVar2 = ((j) ((qv) this.b).b).y;
                View view2 = oVar2.S;
                if (view2 != null) {
                    oVar2.T.addView(view2, zdf.c(-1.0f, -1));
                    oVar2.T.setVisibility(0);
                    return;
                }
                return;
            case 23:
                l21.u(((j) ((rv) this.b).b).getContext(), "https://play.google.com/store/apps/details?id=com.google.android.webview");
                return;
            case 24:
                ((bw) this.b).requestLayout();
                return;
            case 25:
                rx rxVar = (rx) this.b;
                rxVar.release();
                rxVar.O.p();
                return;
            case 26:
                dy dyVar = (dy) this.b;
                ArrayList arrayList2 = new ArrayList(dyVar.d);
                int size = arrayList2.size();
                o oVar3 = dyVar.Q;
                int i10 = size + (oVar3.O == null ? (byte) 0 : (byte) 1);
                int[] iArr = new int[i10];
                int[] iArr2 = new int[i10];
                m mVar = oVar3.y0[0];
                if (mVar == null || (gxVar = mVar.b) == null) {
                    return;
                }
                Point point = cm.q;
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(point.x, TLObject.FLAG_31);
                int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31);
                int i11 = 0;
                int i12 = 0;
                while (i11 < i10) {
                    if (!dyVar.M) {
                        i3 = i11;
                    } else if (i11 == 0) {
                        iArr[i6] = i6;
                        i4 = i11;
                        i5 = i12;
                        int i13 = i4 - 1;
                        iArr2[i4] = (i13 < 0 ? 0 : iArr2[i13]) + iArr[i4];
                        i12 = i5 + iArr[i4];
                        i11 = i4 + 1;
                        i6 = 0;
                    } else {
                        i3 = i11 - 1;
                    }
                    TL_iv.PageBlock pageBlock = (i3 < 0 || i3 >= arrayList2.size()) ? null : (TL_iv.PageBlock) arrayList2.get(i3);
                    if (pageBlock == null || pageBlock.cachedHeight == 0 || pageBlock.cachedWidth != View.MeasureSpec.getSize(makeMeasureSpec)) {
                        co9 a = dyVar.a(gxVar, dy.I(pageBlock));
                        View view3 = a.a;
                        i4 = i11;
                        i5 = i12;
                        dyVar.H(a.f, a, pageBlock, i3, arrayList2.size(), true);
                        view3.measure(makeMeasureSpec, makeMeasureSpec2);
                        int measuredHeight = view3.getMeasuredHeight();
                        iArr[i4] = measuredHeight;
                        if (pageBlock != null) {
                            pageBlock.cachedHeight = measuredHeight;
                            pageBlock.cachedWidth = View.MeasureSpec.getSize(makeMeasureSpec);
                        }
                        int i132 = i4 - 1;
                        iArr2[i4] = (i132 < 0 ? 0 : iArr2[i132]) + iArr[i4];
                        i12 = i5 + iArr[i4];
                        i11 = i4 + 1;
                        i6 = 0;
                    } else {
                        iArr[i11] = pageBlock.cachedHeight;
                        i4 = i11;
                        i5 = i12;
                        int i1322 = i4 - 1;
                        iArr2[i4] = (i1322 < 0 ? 0 : iArr2[i1322]) + iArr[i4];
                        i12 = i5 + iArr[i4];
                        i11 = i4 + 1;
                        i6 = 0;
                    }
                }
                cm.f3(new ir7(dyVar, i12, iArr, iArr2));
                return;
            case 27:
                a();
                return;
            case 28:
                try {
                    ((mz) ((g0) this.b).b).d();
                    return;
                } catch (Exception e2) {
                    pj4.g(e2, true);
                    return;
                }
            default:
                d42 d42Var = ((gz) this.b).b;
                DialogInterface.OnDismissListener onDismissListener = d42Var.U;
                if (onDismissListener != null) {
                    onDismissListener.onDismiss(d42Var);
                }
                try {
                    d42Var.d();
                    return;
                } catch (Exception e3) {
                    pj4.g(e3, true);
                    return;
                }
        }
    }
}
