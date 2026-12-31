// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class b8a extends FrameLayout {
    public long H;
    public final w7a I;
    public final ArrayList J;
    public final ArrayList K;
    public final j7a L;
    public float M;
    public final y7a a;
    public float b;
    public float c;
    public float d;
    public final z7a e;
    public float f;
    public final v7a h;
    public float n;
    public final efb r;
    public final Drawable s;
    public float w;
    public boolean x;
    public int y;

    public b8a(efb efbVar, Context context) {
        super(context);
        this.J = new ArrayList();
        this.K = new ArrayList();
        this.L = new j7a();
        j63 j63Var = efbVar.H;
        this.r = efbVar;
        v7a v7aVar = new v7a(this, efbVar, getContext());
        this.h = v7aVar;
        Drawable e = c50.e(context, R.drawable.sheet_shadow_round);
        this.s = e;
        bwe.x(this, e, ave.b5, j63Var, PorterDuff.Mode.MULTIPLY);
        z7a z7aVar = new z7a(this, context);
        this.e = z7aVar;
        w7a w7aVar = new w7a(this, context);
        this.I = w7aVar;
        w7aVar.b(new sw(this, (byte) 6));
        y7a y7aVar = new y7a(this, efbVar, context);
        this.a = y7aVar;
        w7aVar.setAdapter(y7aVar);
        z7aVar.addView(w7aVar, g2i.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        addView(v7aVar, g2i.c(-1.0f, -1));
        addView(z7aVar);
        setVisibility(4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getCurrentTopOffset() {
        float f = this.d;
        u7a currentPage = getCurrentPage();
        return currentPage != null ? currentPage.getTopOffset() : f;
    }

    public final void b(int i, long j, ArrayList arrayList) {
        ArrayList arrayList2 = this.J;
        arrayList2.clear();
        this.H = j;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            e0d e0dVar = (e0d) arrayList.get(i2);
            a8a a8aVar = new a8a();
            a8aVar.a = e0dVar;
            arrayList2.add(a8aVar);
        }
        ArrayList E = gg7.w1(this.r.h).j0.E(zhf.h(zhf.w0).e());
        if (E != null) {
            for (int i3 = 0; i3 < E.size(); i3++) {
                s8b s8bVar = (s8b) E.get(i3);
                a8a a8aVar2 = new a8a();
                a8aVar2.b = s8bVar;
                arrayList2.add(a8aVar2);
            }
        }
        v7a v7aVar = this.h;
        ArrayList arrayList3 = v7aVar.K;
        ArrayList arrayList4 = v7aVar.I;
        arrayList4.clear();
        arrayList4.addAll(arrayList2);
        v7aVar.d();
        if (v7aVar.getMeasuredHeight() > 0) {
            v7aVar.c(i, false, false);
        } else {
            v7aVar.x = i;
        }
        for (int i4 = 0; i4 < arrayList3.size(); i4++) {
            ((d7a) arrayList3.get(i4)).a(((d7a) arrayList3.get(i4)).b);
        }
        w7a w7aVar = this.I;
        w7aVar.setAdapter(null);
        y7a y7aVar = this.a;
        w7aVar.setAdapter(y7aVar);
        y7aVar.g();
        w7aVar.setCurrentItem(i);
    }

    public d7a getCrossfadeToImage() {
        return this.h.getCenteredImageReciever();
    }

    public u7a getCurrentPage() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.K;
            if (i >= arrayList.size()) {
                return null;
            }
            if (((Integer) ((u7a) arrayList.get(i)).getTag()).intValue() == this.I.getCurrentItem()) {
                return (u7a) arrayList.get(i);
            }
            i++;
        }
    }

    public e0d getSelectedStory() {
        int closestPosition = this.h.getClosestPosition();
        if (closestPosition < 0) {
            return null;
        }
        ArrayList arrayList = this.J;
        if (closestPosition < arrayList.size()) {
            return ((a8a) arrayList.get(closestPosition)).a;
        }
        return null;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3 = 0;
        int i4 = this.r.b ? pm.m : 0;
        int size = View.MeasureSpec.getSize(i2);
        v7a v7aVar = this.h;
        ((FrameLayout.LayoutParams) v7aVar.getLayoutParams()).topMargin = i4;
        this.n = v7aVar.getFinalHeight();
        this.b = pm.M(20.0f) + i4;
        ((FrameLayout.LayoutParams) this.e.getLayoutParams()).topMargin = pm.m;
        float M = (((pm.M(20.0f) + i4) + this.n) + pm.M(24.0f)) - pm.m;
        this.d = M;
        this.c = size - M;
        while (true) {
            ArrayList arrayList = this.K;
            if (i3 >= arrayList.size()) {
                super.onMeasure(i, i2);
                return;
            } else {
                ((u7a) arrayList.get(i3)).setListBottomPadding(this.d);
                i3++;
            }
        }
    }

    public void setKeyboardHeight(int i) {
        u7a currentPage;
        boolean z = this.y >= pm.M(20.0f);
        boolean z2 = i >= pm.M(20.0f);
        if (z2 != z) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.M, z2 ? 1.0f : 0.0f);
            ofFloat.addUpdateListener(new f2a(this, (byte) 6));
            ofFloat.setInterpolator(kb.w);
            ofFloat.setDuration(250L);
            ofFloat.start();
        }
        this.y = i;
        if (i <= 0 || (currentPage = getCurrentPage()) == null) {
            return;
        }
        currentPage.r.dispatchTouchEvent(pm.S());
        FrameLayout frameLayout = currentPage.c;
        if (frameLayout.getTranslationY() != 0.0f) {
            currentPage.d.C((int) frameLayout.getTranslationY(), 250L, kb.w);
        }
    }

    public void setOffset(float f) {
        int closestPosition;
        if (this.w != f) {
            this.w = f;
            this.e.setTranslationY(((-this.d) + getMeasuredHeight()) - this.w);
            float f2 = this.f;
            this.f = Utilities.i(f / this.c, 1.0f, 0.0f);
            efb efbVar = this.r;
            xb8 x = efbVar.x();
            bfb bfbVar = efbVar.w0;
            v7a v7aVar = this.h;
            if (f2 == 1.0f && this.f != 1.0f) {
                if (efbVar.R0 != null) {
                    z77 z77Var = (z77) efbVar.R0.i.get(Utilities.j(v7aVar.getClosestPosition(), efbVar.R0.i.size() - 1, 0));
                    long b = l8b.b(z77Var);
                    ImageReceiver imageReceiver = bfbVar.c;
                    if (imageReceiver != null) {
                        imageReceiver.t0(true, true);
                        bfbVar.c = null;
                    }
                    veb vebVar = efbVar.r0;
                    int i = z77Var.l.id;
                    efb efbVar2 = vebVar.R0;
                    int i2 = 0;
                    while (true) {
                        if (i2 >= vebVar.B0.size()) {
                            break;
                        }
                        if (b == l8b.b(efbVar2.R0.f(((Integer) ((ArrayList) vebVar.B0.get(i2)).get(0)).intValue()))) {
                            int size = efbVar2.U0 ? (vebVar.B0.size() - 1) - i2 : i2;
                            int i3 = 0;
                            while (true) {
                                if (i3 >= ((ArrayList) vebVar.B0.get(i2)).size()) {
                                    i3 = 0;
                                    break;
                                } else if (((Integer) ((ArrayList) vebVar.B0.get(i2)).get(i3)).intValue() == i) {
                                    break;
                                } else {
                                    i3++;
                                }
                            }
                            if (vebVar.getCurrentPeerView() == null || vebVar.getCurrentItem() != size) {
                                vebVar.x(size, false);
                                xb8 currentPeerView = vebVar.getCurrentPeerView();
                                if (currentPeerView != null) {
                                    l9b l9bVar = (l9b) currentPeerView.getParent();
                                    l9bVar.a(true);
                                    ArrayList arrayList = vebVar.B0;
                                    xb8 xb8Var = l9bVar.a;
                                    long j = l9bVar.b;
                                    if (arrayList != null) {
                                        ArrayList arrayList2 = l9bVar.c;
                                        xb8Var.f1 = j;
                                        xb8Var.d1 = arrayList2;
                                        xb8Var.Y(i3);
                                    } else {
                                        xb8Var.J0(i3, j);
                                    }
                                }
                            } else {
                                xb8 currentPeerView2 = vebVar.getCurrentPeerView();
                                if (currentPeerView2.n1 != i3) {
                                    currentPeerView2.n1 = i3;
                                    currentPeerView2.W0(false);
                                }
                            }
                        } else {
                            i2++;
                        }
                    }
                } else if (x != null && x.n1 != (closestPosition = v7aVar.getClosestPosition())) {
                    x.n1 = closestPosition;
                    x.W0(false);
                }
                v7aVar.d.abortAnimation();
                ValueAnimator valueAnimator = v7aVar.Q;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    v7aVar.Q = null;
                }
                v7aVar.c(v7aVar.O, false, true);
            }
            if (x != null) {
                eb8 eb8Var = x.G0;
                v7aVar.a = eb8Var.getTop();
                v7aVar.b = eb8Var.getMeasuredWidth();
                v7aVar.c = eb8Var.getMeasuredHeight();
            }
            v7aVar.setProgressToOpen(this.f);
            w7a w7aVar = this.I;
            if (w7aVar.A0 && this.f != 1.0f) {
                w7aVar.onTouchEvent(pm.S());
            }
            setVisibility(this.f == 0.0f ? 4 : 0);
            if (this.f != 1.0f) {
                w7aVar.A0 = false;
            }
        }
    }
}
