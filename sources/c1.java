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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class c1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ c1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a() {
        ny nyVar = (ny) this.b;
        synchronized (nyVar.a) {
            if (nyVar.m) {
                return;
            }
            long j = nyVar.l - 1;
            nyVar.l = j;
            if (j > 0) {
                return;
            }
            if (j < 0) {
                nyVar.c(new IllegalStateException());
            } else {
                nyVar.a();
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
        zw zwVar;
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
                                if4.g(th, true);
                            }
                        }
                    } catch (InterruptedException unused2) {
                    }
                }
                break;
            case 1:
                q1 q1Var = (q1) this.b;
                lf6 lf6Var = q1Var.d;
                if (lf6Var != null) {
                    q1Var.h.F.m(lf6Var, true);
                    return;
                }
                return;
            case 2:
                ((wj7) this.b).run();
                return;
            case 3:
                vt6 vt6Var = (vt6) this.b;
                Drawable drawable = ActionBarLayout.w1;
                ul.e3(vt6Var);
                return;
            case 4:
                ((s7) this.b).setSelectedForDelete(false);
                return;
            case 5:
                y7 y7Var = (y7) this.b;
                y7Var.a0 = true;
                ul.l2(new og2(y7Var, r5), 8.0f);
                return;
            case 6:
                ((hb) this.b).x.h3.O(true);
                return;
            case 7:
                ((jb) this.b).c();
                return;
            case 8:
                qd qdVar = (qd) this.b;
                wd wdVar = qdVar.f;
                int i7 = ul.q.x;
                wdVar.M = i7;
                int min = Math.min(ul.Q1() ? ul.P1() ? ul.M(446.0f) : ul.M(496.0f) : ul.M(356.0f), i7 - ul.M(56.0f));
                Rect rect = wdVar.B0;
                int i8 = min + rect.left + rect.right;
                if (wdVar.V0) {
                    ViewGroup.LayoutParams layoutParams = qdVar.getLayoutParams();
                    if (layoutParams == null || layoutParams.width == i8) {
                        return;
                    }
                    layoutParams.width = i8;
                    qdVar.requestLayout();
                    return;
                }
                Window window = wdVar.getWindow();
                WindowManager.LayoutParams layoutParams2 = new WindowManager.LayoutParams();
                layoutParams2.copyFrom(window.getAttributes());
                layoutParams2.width = i8;
                try {
                    window.setAttributes(layoutParams2);
                    return;
                } catch (Throwable th2) {
                    if4.g(th2, true);
                    return;
                }
            case 9:
                Animation animation = null;
                ce ceVar = (ce) this.b;
                ceVar.v1.setVisibility(0);
                ceVar.x1.setAlpha(0.0f);
                int i9 = ceVar.t1;
                if (i9 != 0 && i9 != -1) {
                    try {
                        animation = AnimationUtils.loadAnimation(ceVar.getContext(), i9);
                    } catch (Resources.NotFoundException e) {
                        if4.g(e, true);
                    }
                }
                ViewGroup viewGroup = ceVar.w1;
                if (animation != null) {
                    viewGroup.startAnimation(animation);
                } else {
                    viewGroup.setAlpha(0.0f);
                    ceVar.w1.animate().setDuration(300L).alpha(1.0f).start();
                }
                ceVar.x1.animate().setDuration(300L).alpha(1.0f).setListener(new zd(ceVar, (byte) 0)).start();
                return;
            case 10:
                wj wjVar = (wj) this.b;
                wjVar.requestFocus();
                ul.G3(wjVar);
                return;
            case 11:
                ul.G3((EditText) this.b);
                return;
            case 12:
                tna tnaVar = (tna) this.b;
                if (tnaVar.getAdapter() != null) {
                    tnaVar.getAdapter().f();
                    return;
                }
                return;
            case 13:
                jm jmVar = (jm) this.b;
                SparseArray sparseArray = jm.r;
                jmVar.u();
                return;
            case 14:
                fm fmVar = (fm) this.b;
                ArrayList arrayList = new ArrayList(fmVar.c);
                fmVar.c.clear();
                gk7.a0(fmVar.e).a.b(new bm(fmVar, arrayList, (byte) 0));
                fmVar.d = null;
                return;
            case 15:
                ((hm) this.b).invalidate();
                return;
            case 16:
                ((jxa) this.b).h();
                return;
            case 17:
                ao aoVar = (ao) this.b;
                CharSequence charSequence = aoVar.f;
                if (charSequence != null) {
                    aoVar.c(charSequence, aoVar.h, true);
                    aoVar.f = null;
                    aoVar.h = false;
                    return;
                }
                return;
            case 18:
                ((us) this.b).presentFragment(new PremiumPreviewFragment(0, "settings"));
                return;
            case 19:
                ((wu) this.b).a(2, false);
                return;
            case 20:
                o oVar = ((su) this.b).a;
                oVar.T0.e();
                Runnable runnable = oVar.b0;
                if (runnable != null) {
                    runnable.run();
                    oVar.b0 = null;
                    return;
                }
                return;
            case 21:
                o oVar2 = ((j) ((jv) this.b).b).y;
                View view = oVar2.P;
                if (view != null) {
                    oVar2.Q.addView(view, n0f.c(-1.0f, -1));
                    oVar2.Q.setVisibility(0);
                    return;
                }
                return;
            case 22:
                q11.u(((j) ((kv) this.b).b).getContext(), "https://play.google.com/store/apps/details?id=com.google.android.webview");
                return;
            case 23:
                ((uv) this.b).requestLayout();
                return;
            case 24:
                kx kxVar = (kx) this.b;
                kxVar.release();
                kxVar.L.p();
                return;
            case 25:
                vx vxVar = (vx) this.b;
                ArrayList arrayList2 = new ArrayList(vxVar.d);
                int size = arrayList2.size();
                o oVar3 = vxVar.N;
                int i10 = size + (oVar3.L == null ? (byte) 0 : (byte) 1);
                int[] iArr = new int[i10];
                int[] iArr2 = new int[i10];
                m mVar = oVar3.v0[0];
                if (mVar == null || (zwVar = mVar.b) == null) {
                    return;
                }
                Point point = ul.q;
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(point.x, TLObject.FLAG_31);
                int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31);
                int i11 = 0;
                int i12 = 0;
                while (i11 < i10) {
                    if (!vxVar.J) {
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
                        ef9 a = vxVar.a(zwVar, vx.I(pageBlock));
                        View view2 = a.a;
                        i4 = i11;
                        i5 = i12;
                        vxVar.H(a.f, a, pageBlock, i3, arrayList2.size(), true);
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
                ul.e3(new wj7(vxVar, i12, iArr, iArr2));
                return;
            case 26:
                a();
                return;
            case 27:
                try {
                    ((cz) ((h0) this.b).b).d();
                    return;
                } catch (Exception e2) {
                    if4.g(e2, true);
                    return;
                }
            case 28:
                b32 b32Var = ((wy) this.b).b;
                DialogInterface.OnDismissListener onDismissListener = b32Var.R;
                if (onDismissListener != null) {
                    onDismissListener.onDismiss(b32Var);
                }
                try {
                    b32Var.d();
                    return;
                } catch (Exception e3) {
                    if4.g(e3, true);
                    return;
                }
            default:
                yz yzVar = (yz) this.b;
                yzVar.Y1.setTranslationX(yzVar.X1.getAnimatedWidth() + ul.M(28.0f));
                return;
        }
    }
}
