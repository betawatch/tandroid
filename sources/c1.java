// default package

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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ c1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a() {
        int i;
        int i2;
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
                        fd4.g(th, true);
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
        hx hxVar;
        int i;
        int i2;
        int i3;
        int i4 = 0;
        switch (this.a) {
            case 0:
                a();
                return;
            case 1:
                q1 q1Var = (q1) this.b;
                uc6 uc6Var = q1Var.d;
                if (uc6Var != null) {
                    q1Var.h.F.m(uc6Var, true);
                    return;
                }
                return;
            case 2:
                ((eh7) this.b).run();
                return;
            case 3:
                er6 er6Var = (er6) this.b;
                Drawable drawable = ActionBarLayout.w1;
                hm.c3(er6Var);
                return;
            case 4:
                ((q7) this.b).setSelectedForDelete(false);
                return;
            case 5:
                w7 w7Var = (w7) this.b;
                w7Var.a0 = true;
                hm.j2(new zf2(w7Var, r5), 8.0f);
                return;
            case 6:
                ((fb) this.b).x.g3.O(true);
                return;
            case 7:
                ((hb) this.b).c();
                return;
            case 8:
                ((bd) this.b).k(true);
                return;
            case 9:
                ((xc) this.b).a();
                return;
            case 10:
                de deVar = (de) this.b;
                ie ieVar = deVar.d;
                int i5 = hm.q.x;
                ieVar.M = i5;
                int min = Math.min(hm.O1() ? hm.N1() ? hm.L(446.0f) : hm.L(496.0f) : hm.L(356.0f), i5 - hm.L(56.0f));
                Rect rect = ieVar.B0;
                int i6 = min + rect.left + rect.right;
                if (ieVar.Y0) {
                    ViewGroup.LayoutParams layoutParams = deVar.getLayoutParams();
                    if (layoutParams == null || layoutParams.width == i6) {
                        return;
                    }
                    layoutParams.width = i6;
                    deVar.requestLayout();
                    return;
                }
                Window window = ieVar.getWindow();
                WindowManager.LayoutParams layoutParams2 = new WindowManager.LayoutParams();
                layoutParams2.copyFrom(window.getAttributes());
                layoutParams2.width = i6;
                try {
                    window.setAttributes(layoutParams2);
                    return;
                } catch (Throwable th) {
                    fd4.g(th, true);
                    return;
                }
            case 11:
                Animation animation = null;
                oe oeVar = (oe) this.b;
                oeVar.n1.setVisibility(0);
                oeVar.p1.setAlpha(0.0f);
                int i7 = oeVar.l1;
                if (i7 != 0 && i7 != -1) {
                    try {
                        animation = AnimationUtils.loadAnimation(oeVar.getContext(), i7);
                    } catch (Resources.NotFoundException e) {
                        fd4.g(e, true);
                    }
                }
                ViewGroup viewGroup = oeVar.o1;
                if (animation != null) {
                    viewGroup.startAnimation(animation);
                } else {
                    viewGroup.setAlpha(0.0f);
                    oeVar.o1.animate().setDuration(300L).alpha(1.0f).start();
                }
                oeVar.p1.animate().setDuration(300L).alpha(1.0f).setListener(new le(oeVar, (byte) 0)).start();
                return;
            case 12:
                ik ikVar = (ik) this.b;
                ikVar.requestFocus();
                hm.E3(ikVar);
                return;
            case 13:
                hm.E3((EditText) this.b);
                return;
            case 14:
                eja ejaVar = (eja) this.b;
                if (ejaVar.getAdapter() != null) {
                    ejaVar.getAdapter().f();
                    return;
                }
                return;
            case 15:
                wm wmVar = (wm) this.b;
                SparseArray sparseArray = wm.r;
                wmVar.u();
                return;
            case 16:
                sm smVar = (sm) this.b;
                ArrayList arrayList = new ArrayList(smVar.c);
                smVar.c.clear();
                nh7.a0(smVar.e).a.c(new om(smVar, arrayList, (byte) 0));
                smVar.d = null;
                return;
            case 17:
                ((um) this.b).invalidate();
                return;
            case 18:
                ((qsa) this.b).h();
                return;
            case 19:
                jo joVar = (jo) this.b;
                CharSequence charSequence = joVar.f;
                if (charSequence != null) {
                    joVar.c(charSequence, joVar.h, true);
                    joVar.f = null;
                    joVar.h = false;
                    return;
                }
                return;
            case 20:
                ((ct) this.b).presentFragment(new PremiumPreviewFragment(0, "settings"));
                return;
            case 21:
                ((ev) this.b).a(2, false);
                return;
            case 22:
                o oVar = ((av) this.b).a;
                oVar.T0.e();
                Runnable runnable = oVar.b0;
                if (runnable != null) {
                    runnable.run();
                    oVar.b0 = null;
                    return;
                }
                return;
            case 23:
                o oVar2 = ((j) ((rv) this.b).b).y;
                View view = oVar2.P;
                if (view != null) {
                    oVar2.Q.addView(view, dve.c(-1.0f, -1));
                    oVar2.Q.setVisibility(0);
                    return;
                }
                return;
            case 24:
                m11.u(((j) ((sv) this.b).b).getContext(), "https://play.google.com/store/apps/details?id=com.google.android.webview");
                return;
            case 25:
                ((cw) this.b).requestLayout();
                return;
            case 26:
                sx sxVar = (sx) this.b;
                sxVar.release();
                sxVar.L.p();
                return;
            case 27:
                ey eyVar = (ey) this.b;
                ArrayList arrayList2 = new ArrayList(eyVar.d);
                int size = arrayList2.size();
                o oVar3 = eyVar.N;
                int i8 = size + (oVar3.L == null ? (byte) 0 : (byte) 1);
                int[] iArr = new int[i8];
                int[] iArr2 = new int[i8];
                m mVar = oVar3.v0[0];
                if (mVar == null || (hxVar = mVar.b) == null) {
                    return;
                }
                Point point = hm.q;
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(point.x, TLObject.FLAG_31);
                int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31);
                int i9 = 0;
                int i10 = 0;
                while (i9 < i8) {
                    if (!eyVar.J) {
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
                        xa9 a = eyVar.a(hxVar, ey.I(pageBlock));
                        View view2 = a.a;
                        i2 = i9;
                        i3 = i10;
                        eyVar.H(a.f, a, pageBlock, i, arrayList2.size(), true);
                        view2.measure(makeMeasureSpec, makeMeasureSpec2);
                        int measuredHeight = view2.getMeasuredHeight();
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
                hm.c3(new eh7(eyVar, i10, iArr, iArr2));
                return;
            default:
                vy vyVar = (vy) this.b;
                synchronized (vyVar.a) {
                    if (vyVar.m) {
                        return;
                    }
                    long j = vyVar.l - 1;
                    vyVar.l = j;
                    if (j > 0) {
                        return;
                    }
                    if (j < 0) {
                        vyVar.c(new IllegalStateException());
                        return;
                    } else {
                        vyVar.a();
                        return;
                    }
                }
        }
    }
}
