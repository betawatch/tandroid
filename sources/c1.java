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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class c1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ c1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a() {
        ry ryVar = (ry) this.b;
        synchronized (ryVar.a) {
            if (ryVar.m) {
                return;
            }
            long j = ryVar.l - 1;
            ryVar.l = j;
            if (j > 0) {
                return;
            }
            if (j < 0) {
                ryVar.c(new IllegalStateException());
            } else {
                ryVar.a();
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
        dx dxVar;
        int i3;
        int i4;
        int i5;
        int i6 = 0;
        switch (this.a) {
            case 0:
                e1 e1Var = (e1) this.b;
                while (true) {
                    synchronized (e1Var.a) {
                        while (!e1Var.e) {
                            try {
                                e1Var.a.wait();
                            } catch (InterruptedException unused) {
                            }
                        }
                        i = e1Var.f;
                        i2 = e1Var.g + 1;
                        e1Var.g = i2;
                    }
                    e1Var.b.obtainMessage(1, i2, i).sendToTarget();
                    try {
                        Thread.sleep(5000L);
                        if (e1Var.e && e1Var.f == i && e1Var.h != i2 && !e1Var.i) {
                            e1Var.i = true;
                            try {
                                e1Var.d.run();
                            } catch (Throwable th) {
                                lf4.g(th, true);
                            }
                        }
                    } catch (InterruptedException unused2) {
                    }
                }
                break;
            case 1:
                q1 q1Var = (q1) this.b;
                pg6 pg6Var = q1Var.d;
                if (pg6Var != null) {
                    q1Var.h.F.m(pg6Var, true);
                    return;
                }
                return;
            case 2:
                ((pk7) this.b).run();
                return;
            case 3:
                ou6 ou6Var = (ou6) this.b;
                Drawable drawable = ActionBarLayout.w1;
                am.f3(ou6Var);
                return;
            case 4:
                ((s7) this.b).setSelectedForDelete(false);
                return;
            case 5:
                y7 y7Var = (y7) this.b;
                y7Var.a0 = true;
                am.m2(new rg2(y7Var, r5), 8.0f);
                return;
            case 6:
                ((hb) this.b).x.h3.O(true);
                return;
            case 7:
                ((jb) this.b).c();
                return;
            case 8:
                ce ceVar = ((od) this.b).w;
                int i7 = am.q.x;
                ceVar.M = i7;
                int min = Math.min(am.R1() ? am.Q1() ? am.M(446.0f) : am.M(496.0f) : am.M(356.0f), i7 - am.M(56.0f));
                Rect rect = ceVar.A0;
                int i8 = min + rect.left + rect.right;
                be beVar = ceVar.g1;
                if (beVar != null) {
                    beVar.n(i8);
                    return;
                }
                return;
            case 9:
                rd rdVar = (rd) this.b;
                if (rdVar.m) {
                    rdVar.m = false;
                    am.r(rdVar.n);
                    ValueAnimator r = rdVar.r(rdVar.k);
                    if (r != null) {
                        r.start();
                        return;
                    }
                    return;
                }
                return;
            case 10:
                be beVar2 = (be) this.b;
                beVar2.d = true;
                beVar2.g();
                return;
            case 11:
                Animation animation = null;
                ie ieVar = (ie) this.b;
                ieVar.n1.setVisibility(0);
                ieVar.p1.setAlpha(0.0f);
                int i9 = ieVar.l1;
                if (i9 != 0 && i9 != -1) {
                    try {
                        animation = AnimationUtils.loadAnimation(ieVar.getContext(), i9);
                    } catch (Resources.NotFoundException e) {
                        lf4.g(e, true);
                    }
                }
                View view = ieVar.o1;
                if (animation != null) {
                    view.startAnimation(animation);
                } else {
                    view.setAlpha(0.0f);
                    ieVar.o1.animate().setDuration(300L).alpha(1.0f).start();
                }
                ieVar.p1.animate().setDuration(300L).alpha(1.0f).setListener(new fe(ieVar, (byte) 0)).start();
                return;
            case 12:
                bk bkVar = (bk) this.b;
                bkVar.requestFocus();
                am.H3(bkVar);
                return;
            case 13:
                am.H3((EditText) this.b);
                return;
            case 14:
                hoa hoaVar = (hoa) this.b;
                if (hoaVar.getAdapter() != null) {
                    hoaVar.getAdapter().f();
                    return;
                }
                return;
            case 15:
                pm pmVar = (pm) this.b;
                SparseArray sparseArray = pm.r;
                pmVar.u();
                return;
            case 16:
                lm lmVar = (lm) this.b;
                ArrayList arrayList = new ArrayList(lmVar.c);
                lmVar.c.clear();
                zk7.a0(lmVar.e).a.b(new hm(lmVar, arrayList, (byte) 0));
                lmVar.d = null;
                return;
            case 17:
                ((nm) this.b).invalidate();
                return;
            case 18:
                ((zxa) this.b).h();
                return;
            case 19:
                ((at) this.b).presentFragment(new PremiumPreviewFragment(0, "settings"));
                return;
            case 20:
                ((av) this.b).a(2, false);
                return;
            case 21:
                o oVar = ((wu) this.b).a;
                oVar.T0.e();
                Runnable runnable = oVar.b0;
                if (runnable != null) {
                    runnable.run();
                    oVar.b0 = null;
                    return;
                }
                return;
            case 22:
                o oVar2 = ((j) ((nv) this.b).b).y;
                View view2 = oVar2.P;
                if (view2 != null) {
                    oVar2.Q.addView(view2, b1f.c(-1.0f, -1));
                    oVar2.Q.setVisibility(0);
                    return;
                }
                return;
            case 23:
                v11.u(((j) ((ov) this.b).b).getContext(), "https://play.google.com/store/apps/details?id=com.google.android.webview");
                return;
            case 24:
                ((yv) this.b).requestLayout();
                return;
            case 25:
                ox oxVar = (ox) this.b;
                oxVar.release();
                oxVar.L.p();
                return;
            case 26:
                zx zxVar = (zx) this.b;
                ArrayList arrayList2 = new ArrayList(zxVar.d);
                int size = arrayList2.size();
                o oVar3 = zxVar.N;
                int i10 = size + (oVar3.L == null ? (byte) 0 : (byte) 1);
                int[] iArr = new int[i10];
                int[] iArr2 = new int[i10];
                m mVar = oVar3.v0[0];
                if (mVar == null || (dxVar = mVar.b) == null) {
                    return;
                }
                Point point = am.q;
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(point.x, TLObject.FLAG_31);
                int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31);
                int i11 = 0;
                int i12 = 0;
                while (i11 < i10) {
                    if (!zxVar.J) {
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
                        zf9 a = zxVar.a(dxVar, zx.I(pageBlock));
                        View view3 = a.a;
                        i4 = i11;
                        i5 = i12;
                        zxVar.H(a.f, a, pageBlock, i3, arrayList2.size(), true);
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
                am.f3(new pk7(zxVar, i12, iArr, iArr2));
                return;
            case 27:
                a();
                return;
            case 28:
                try {
                    ((gz) ((h0) this.b).b).d();
                    return;
                } catch (Exception e2) {
                    lf4.g(e2, true);
                    return;
                }
            default:
                b32 b32Var = ((az) this.b).b;
                DialogInterface.OnDismissListener onDismissListener = b32Var.R;
                if (onDismissListener != null) {
                    onDismissListener.onDismiss(b32Var);
                }
                try {
                    b32Var.d();
                    return;
                } catch (Exception e3) {
                    lf4.g(e3, true);
                    return;
                }
        }
    }
}
