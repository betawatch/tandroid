// default package

import android.content.DialogInterface;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ c1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a() {
        iy iyVar = (iy) this.b;
        synchronized (iyVar.a) {
            if (iyVar.m) {
                return;
            }
            long j = iyVar.l - 1;
            iyVar.l = j;
            if (j > 0) {
                return;
            }
            if (j < 0) {
                iyVar.c(new IllegalStateException());
            } else {
                iyVar.a();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00f3  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        int i2;
        uw uwVar;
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
                                ef4.g(th, true);
                            }
                        }
                    } catch (InterruptedException unused2) {
                    }
                }
                break;
            case 1:
                q1 q1Var = (q1) this.b;
                gf6 gf6Var = q1Var.d;
                if (gf6Var != null) {
                    q1Var.h.F.m(gf6Var, true);
                    return;
                }
                return;
            case 2:
                ((qj7) this.b).run();
                return;
            case 3:
                pt6 pt6Var = (pt6) this.b;
                Drawable drawable = ActionBarLayout.w1;
                pl.e3(pt6Var);
                return;
            case 4:
                ((r7) this.b).setSelectedForDelete(false);
                return;
            case 5:
                x7 x7Var = (x7) this.b;
                x7Var.a0 = true;
                pl.l2(new jg2(x7Var, r5), 8.0f);
                return;
            case 6:
                ((fb) this.b).x.g3.O(true);
                return;
            case 7:
                ((hb) this.b).c();
                return;
            case 8:
                ld ldVar = (ld) this.b;
                qd qdVar = ldVar.d;
                int i7 = pl.q.x;
                qdVar.M = i7;
                int min = Math.min(pl.Q1() ? pl.P1() ? pl.M(446.0f) : pl.M(496.0f) : pl.M(356.0f), i7 - pl.M(56.0f));
                Rect rect = qdVar.B0;
                int i8 = min + rect.left + rect.right;
                if (qdVar.Y0) {
                    ViewGroup.LayoutParams layoutParams = ldVar.getLayoutParams();
                    if (layoutParams == null || layoutParams.width == i8) {
                        return;
                    }
                    layoutParams.width = i8;
                    ldVar.requestLayout();
                    return;
                }
                Window window = qdVar.getWindow();
                WindowManager.LayoutParams layoutParams2 = new WindowManager.LayoutParams();
                layoutParams2.copyFrom(window.getAttributes());
                layoutParams2.width = i8;
                try {
                    window.setAttributes(layoutParams2);
                    return;
                } catch (Throwable th2) {
                    ef4.g(th2, true);
                    return;
                }
            case 9:
                Animation animation = null;
                wd wdVar = (wd) this.b;
                wdVar.n1.setVisibility(0);
                wdVar.p1.setAlpha(0.0f);
                int i9 = wdVar.l1;
                if (i9 != 0 && i9 != -1) {
                    try {
                        animation = AnimationUtils.loadAnimation(wdVar.getContext(), i9);
                    } catch (Resources.NotFoundException e) {
                        ef4.g(e, true);
                    }
                }
                ViewGroup viewGroup = wdVar.o1;
                if (animation != null) {
                    viewGroup.startAnimation(animation);
                } else {
                    viewGroup.setAlpha(0.0f);
                    wdVar.o1.animate().setDuration(300L).alpha(1.0f).start();
                }
                wdVar.p1.animate().setDuration(300L).alpha(1.0f).setListener(new td(wdVar, (byte) 0)).start();
                return;
            case 10:
                qj qjVar = (qj) this.b;
                qjVar.requestFocus();
                pl.G3(qjVar);
                return;
            case 11:
                pl.G3((EditText) this.b);
                return;
            case 12:
                hna hnaVar = (hna) this.b;
                if (hnaVar.getAdapter() != null) {
                    hnaVar.getAdapter().f();
                    return;
                }
                return;
            case 13:
                em emVar = (em) this.b;
                SparseArray sparseArray = em.r;
                emVar.u();
                return;
            case 14:
                am amVar = (am) this.b;
                ArrayList arrayList = new ArrayList(amVar.c);
                amVar.c.clear();
                ak7.a0(amVar.e).a.b(new wl(amVar, arrayList, (byte) 0));
                amVar.d = null;
                return;
            case 15:
                ((cm) this.b).invalidate();
                return;
            case 16:
                ((axa) this.b).h();
                return;
            case 17:
                vn vnVar = (vn) this.b;
                CharSequence charSequence = vnVar.f;
                if (charSequence != null) {
                    vnVar.c(charSequence, vnVar.h, true);
                    vnVar.f = null;
                    vnVar.h = false;
                    return;
                }
                return;
            case 18:
                ((ps) this.b).presentFragment(new PremiumPreviewFragment(0, "settings"));
                return;
            case 19:
                ((ru) this.b).a(2, false);
                return;
            case 20:
                o oVar = ((nu) this.b).a;
                oVar.T0.e();
                Runnable runnable = oVar.b0;
                if (runnable != null) {
                    runnable.run();
                    oVar.b0 = null;
                    return;
                }
                return;
            case 21:
                o oVar2 = ((j) ((ev) this.b).b).y;
                View view = oVar2.P;
                if (view != null) {
                    oVar2.Q.addView(view, j0f.c(-1.0f, -1));
                    oVar2.Q.setVisibility(0);
                    return;
                }
                return;
            case 22:
                l11.u(((j) ((fv) this.b).b).getContext(), "https://play.google.com/store/apps/details?id=com.google.android.webview");
                return;
            case 23:
                ((pv) this.b).requestLayout();
                return;
            case 24:
                fx fxVar = (fx) this.b;
                fxVar.release();
                fxVar.L.p();
                return;
            case 25:
                qx qxVar = (qx) this.b;
                ArrayList arrayList2 = new ArrayList(qxVar.d);
                int size = arrayList2.size();
                o oVar3 = qxVar.N;
                int i10 = size + (oVar3.L == null ? (byte) 0 : (byte) 1);
                int[] iArr = new int[i10];
                int[] iArr2 = new int[i10];
                m mVar = oVar3.v0[0];
                if (mVar == null || (uwVar = mVar.b) == null) {
                    return;
                }
                Point point = pl.q;
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(point.x, TLObject.FLAG_31);
                int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31);
                int i11 = 0;
                int i12 = 0;
                while (i11 < i10) {
                    if (!qxVar.J) {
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
                        ue9 a = qxVar.a(uwVar, qx.I(pageBlock));
                        View view2 = a.a;
                        i4 = i11;
                        i5 = i12;
                        qxVar.H(a.f, a, pageBlock, i3, arrayList2.size(), true);
                        view2.measure(makeMeasureSpec, makeMeasureSpec2);
                        int measuredHeight = view2.getMeasuredHeight();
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
                pl.e3(new qj7(qxVar, i12, iArr, iArr2));
                return;
            case 26:
                a();
                return;
            case 27:
                try {
                    ((xy) ((h0) this.b).b).d();
                    return;
                } catch (Exception e2) {
                    ef4.g(e2, true);
                    return;
                }
            case 28:
                w22 w22Var = ((ry) this.b).b;
                DialogInterface.OnDismissListener onDismissListener = w22Var.R;
                if (onDismissListener != null) {
                    onDismissListener.onDismiss(w22Var);
                }
                try {
                    w22Var.d();
                    return;
                } catch (Exception e3) {
                    ef4.g(e3, true);
                    return;
                }
            default:
                tz tzVar = (tz) this.b;
                tzVar.Y1.setTranslationX(tzVar.X1.getAnimatedWidth() + pl.M(28.0f));
                return;
        }
    }
}
