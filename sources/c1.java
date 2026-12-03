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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class c1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ c1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a() {
        hy hyVar = (hy) this.b;
        synchronized (hyVar.a) {
            if (hyVar.m) {
                return;
            }
            long j = hyVar.l - 1;
            hyVar.l = j;
            if (j > 0) {
                return;
            }
            if (j < 0) {
                hyVar.c(new IllegalStateException());
            } else {
                hyVar.a();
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
        tw twVar;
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
                                ve4.g(th, true);
                            }
                        }
                    } catch (InterruptedException unused2) {
                    }
                }
                break;
            case 1:
                q1 q1Var = (q1) this.b;
                ve6 ve6Var = q1Var.d;
                if (ve6Var != null) {
                    q1Var.h.F.m(ve6Var, true);
                    return;
                }
                return;
            case 2:
                ((fj7) this.b).run();
                return;
            case 3:
                et6 et6Var = (et6) this.b;
                Drawable drawable = ActionBarLayout.w1;
                ol.d3(et6Var);
                return;
            case 4:
                ((q7) this.b).setSelectedForDelete(false);
                return;
            case 5:
                w7 w7Var = (w7) this.b;
                w7Var.a0 = true;
                ol.k2(new jg2(w7Var, r5), 8.0f);
                return;
            case 6:
                ((fb) this.b).x.g3.O(true);
                return;
            case 7:
                ((hb) this.b).c();
                return;
            case 8:
                kd kdVar = (kd) this.b;
                pd pdVar = kdVar.d;
                int i7 = ol.q.x;
                pdVar.M = i7;
                int min = Math.min(ol.P1() ? ol.O1() ? ol.M(446.0f) : ol.M(496.0f) : ol.M(356.0f), i7 - ol.M(56.0f));
                Rect rect = pdVar.B0;
                int i8 = min + rect.left + rect.right;
                if (pdVar.Y0) {
                    ViewGroup.LayoutParams layoutParams = kdVar.getLayoutParams();
                    if (layoutParams == null || layoutParams.width == i8) {
                        return;
                    }
                    layoutParams.width = i8;
                    kdVar.requestLayout();
                    return;
                }
                Window window = pdVar.getWindow();
                WindowManager.LayoutParams layoutParams2 = new WindowManager.LayoutParams();
                layoutParams2.copyFrom(window.getAttributes());
                layoutParams2.width = i8;
                try {
                    window.setAttributes(layoutParams2);
                    return;
                } catch (Throwable th2) {
                    ve4.g(th2, true);
                    return;
                }
            case 9:
                Animation animation = null;
                vd vdVar = (vd) this.b;
                vdVar.n1.setVisibility(0);
                vdVar.p1.setAlpha(0.0f);
                int i9 = vdVar.l1;
                if (i9 != 0 && i9 != -1) {
                    try {
                        animation = AnimationUtils.loadAnimation(vdVar.getContext(), i9);
                    } catch (Resources.NotFoundException e) {
                        ve4.g(e, true);
                    }
                }
                ViewGroup viewGroup = vdVar.o1;
                if (animation != null) {
                    viewGroup.startAnimation(animation);
                } else {
                    viewGroup.setAlpha(0.0f);
                    vdVar.o1.animate().setDuration(300L).alpha(1.0f).start();
                }
                vdVar.p1.animate().setDuration(300L).alpha(1.0f).setListener(new sd(vdVar, (byte) 0)).start();
                return;
            case 10:
                pj pjVar = (pj) this.b;
                pjVar.requestFocus();
                ol.F3(pjVar);
                return;
            case 11:
                ol.F3((EditText) this.b);
                return;
            case 12:
                yla ylaVar = (yla) this.b;
                if (ylaVar.getAdapter() != null) {
                    ylaVar.getAdapter().f();
                    return;
                }
                return;
            case 13:
                dm dmVar = (dm) this.b;
                SparseArray sparseArray = dm.r;
                dmVar.u();
                return;
            case 14:
                zl zlVar = (zl) this.b;
                ArrayList arrayList = new ArrayList(zlVar.c);
                zlVar.c.clear();
                pj7.a0(zlVar.e).a.c(new vl(zlVar, arrayList, (byte) 0));
                zlVar.d = null;
                return;
            case 15:
                ((bm) this.b).invalidate();
                return;
            case 16:
                ((nva) this.b).h();
                return;
            case 17:
                un unVar = (un) this.b;
                CharSequence charSequence = unVar.f;
                if (charSequence != null) {
                    unVar.c(charSequence, unVar.h, true);
                    unVar.f = null;
                    unVar.h = false;
                    return;
                }
                return;
            case 18:
                ((os) this.b).presentFragment(new PremiumPreviewFragment(0, "settings"));
                return;
            case 19:
                ((qu) this.b).a(2, false);
                return;
            case 20:
                o oVar = ((mu) this.b).a;
                oVar.T0.e();
                Runnable runnable = oVar.b0;
                if (runnable != null) {
                    runnable.run();
                    oVar.b0 = null;
                    return;
                }
                return;
            case 21:
                o oVar2 = ((j) ((dv) this.b).b).y;
                View view = oVar2.P;
                if (view != null) {
                    oVar2.Q.addView(view, tye.c(-1.0f, -1));
                    oVar2.Q.setVisibility(0);
                    return;
                }
                return;
            case 22:
                k11.u(((j) ((ev) this.b).b).getContext(), "https://play.google.com/store/apps/details?id=com.google.android.webview");
                return;
            case 23:
                ((ov) this.b).requestLayout();
                return;
            case 24:
                ex exVar = (ex) this.b;
                exVar.release();
                exVar.L.p();
                return;
            case 25:
                px pxVar = (px) this.b;
                ArrayList arrayList2 = new ArrayList(pxVar.d);
                int size = arrayList2.size();
                o oVar3 = pxVar.N;
                int i10 = size + (oVar3.L == null ? (byte) 0 : (byte) 1);
                int[] iArr = new int[i10];
                int[] iArr2 = new int[i10];
                m mVar = oVar3.v0[0];
                if (mVar == null || (twVar = mVar.b) == null) {
                    return;
                }
                Point point = ol.q;
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(point.x, TLObject.FLAG_31);
                int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31);
                int i11 = 0;
                int i12 = 0;
                while (i11 < i10) {
                    if (!pxVar.J) {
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
                        pd9 a = pxVar.a(twVar, px.I(pageBlock));
                        View view2 = a.a;
                        i4 = i11;
                        i5 = i12;
                        pxVar.H(a.f, a, pageBlock, i3, arrayList2.size(), true);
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
                ol.d3(new fj7(pxVar, i12, iArr, iArr2));
                return;
            case 26:
                a();
                return;
            case 27:
                try {
                    ((wy) ((h0) this.b).b).d();
                    return;
                } catch (Exception e2) {
                    ve4.g(e2, true);
                    return;
                }
            case 28:
                w22 w22Var = ((qy) this.b).b;
                DialogInterface.OnDismissListener onDismissListener = w22Var.R;
                if (onDismissListener != null) {
                    onDismissListener.onDismiss(w22Var);
                }
                try {
                    w22Var.d();
                    return;
                } catch (Exception e3) {
                    ve4.g(e3, true);
                    return;
                }
            default:
                sz szVar = (sz) this.b;
                szVar.Y1.setTranslationX(szVar.X1.getAnimatedWidth() + ol.M(28.0f));
                return;
        }
    }
}
