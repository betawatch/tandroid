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
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class q9a extends FrameLayout {
    public long E;
    public final l9a F;
    public final ArrayList G;
    public final ArrayList H;
    public final x8a I;
    public float J;
    public final n9a a;
    public float b;
    public float c;
    public float d;
    public final o9a e;
    public float f;
    public final k9a h;
    public float n;
    public final gib r;
    public final Drawable s;
    public float w;
    public boolean x;
    public int y;

    public q9a(gib gibVar, Context context) {
        super(context);
        this.G = new ArrayList();
        this.H = new ArrayList();
        this.I = new x8a();
        w73 w73Var = gibVar.E;
        this.r = gibVar;
        k9a k9aVar = new k9a(this, gibVar, getContext());
        this.h = k9aVar;
        Drawable e = z00.e(context, R.drawable.sheet_shadow_round);
        this.s = e;
        uub.x(this, e, wtb.h5, w73Var, PorterDuff.Mode.MULTIPLY);
        o9a o9aVar = new o9a(this, context);
        this.e = o9aVar;
        l9a l9aVar = new l9a(this, context);
        this.F = l9aVar;
        l9aVar.b(new xv(this, (byte) 4));
        n9a n9aVar = new n9a(this, gibVar, context);
        this.a = n9aVar;
        l9aVar.setAdapter(n9aVar);
        o9aVar.addView(l9aVar, sye.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        addView(k9aVar, sye.c(-1.0f, -1));
        addView(o9aVar);
        setVisibility(4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getCurrentTopOffset() {
        float f = this.d;
        j9a currentPage = getCurrentPage();
        return currentPage != null ? currentPage.getTopOffset() : f;
    }

    public final void b(int i, long j, ArrayList arrayList) {
        ArrayList arrayList2 = this.G;
        arrayList2.clear();
        this.E = j;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            TL_stories.StoryItem storyItem = (TL_stories.StoryItem) arrayList.get(i2);
            p9a p9aVar = new p9a();
            p9aVar.a = storyItem;
            arrayList2.add(p9aVar);
        }
        ArrayList E = yg7.s1(this.r.h).e0.E(xgc.h(xgc.t0).e());
        if (E != null) {
            for (int i3 = 0; i3 < E.size(); i3++) {
                vbb vbbVar = (vbb) E.get(i3);
                p9a p9aVar2 = new p9a();
                p9aVar2.b = vbbVar;
                arrayList2.add(p9aVar2);
            }
        }
        k9a k9aVar = this.h;
        ArrayList arrayList3 = k9aVar.H;
        ArrayList arrayList4 = k9aVar.F;
        arrayList4.clear();
        arrayList4.addAll(arrayList2);
        k9aVar.d();
        if (k9aVar.getMeasuredHeight() > 0) {
            k9aVar.c(i, false, false);
        } else {
            k9aVar.x = i;
        }
        for (int i4 = 0; i4 < arrayList3.size(); i4++) {
            ((q8a) arrayList3.get(i4)).a(((q8a) arrayList3.get(i4)).b);
        }
        l9a l9aVar = this.F;
        l9aVar.setAdapter(null);
        n9a n9aVar = this.a;
        l9aVar.setAdapter(n9aVar);
        n9aVar.g();
        l9aVar.setCurrentItem(i);
    }

    public q8a getCrossfadeToImage() {
        return this.h.getCenteredImageReciever();
    }

    public j9a getCurrentPage() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.H;
            if (i >= arrayList.size()) {
                return null;
            }
            if (((Integer) ((j9a) arrayList.get(i)).getTag()).intValue() == this.F.getCurrentItem()) {
                return (j9a) arrayList.get(i);
            }
            i++;
        }
    }

    public TL_stories.StoryItem getSelectedStory() {
        int closestPosition = this.h.getClosestPosition();
        if (closestPosition < 0) {
            return null;
        }
        ArrayList arrayList = this.G;
        if (closestPosition < arrayList.size()) {
            return ((p9a) arrayList.get(closestPosition)).a;
        }
        return null;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3 = 0;
        int i4 = this.r.b ? ol.m : 0;
        int size = View.MeasureSpec.getSize(i2);
        k9a k9aVar = this.h;
        ((FrameLayout.LayoutParams) k9aVar.getLayoutParams()).topMargin = i4;
        this.n = k9aVar.getFinalHeight();
        this.b = ol.M(20.0f) + i4;
        ((FrameLayout.LayoutParams) this.e.getLayoutParams()).topMargin = ol.m;
        float M = (((ol.M(20.0f) + i4) + this.n) + ol.M(24.0f)) - ol.m;
        this.d = M;
        this.c = size - M;
        while (true) {
            ArrayList arrayList = this.H;
            if (i3 >= arrayList.size()) {
                super.onMeasure(i, i2);
                return;
            } else {
                ((j9a) arrayList.get(i3)).setListBottomPadding(this.d);
                i3++;
            }
        }
    }

    public void setKeyboardHeight(int i) {
        j9a currentPage;
        boolean z = this.y >= ol.M(20.0f);
        boolean z2 = i >= ol.M(20.0f);
        if (z2 != z) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.J, z2 ? 1.0f : 0.0f);
            ofFloat.addUpdateListener(new o89(this, (byte) 26));
            ofFloat.setInterpolator(hb.w);
            ofFloat.setDuration(250L);
            ofFloat.start();
        }
        this.y = i;
        if (i <= 0 || (currentPage = getCurrentPage()) == null) {
            return;
        }
        currentPage.r.dispatchTouchEvent(ol.S());
        FrameLayout frameLayout = currentPage.c;
        if (frameLayout.getTranslationY() != 0.0f) {
            currentPage.d.A((int) frameLayout.getTranslationY(), 250L, hb.w);
        }
    }

    public void setOffset(float f) {
        int closestPosition;
        if (this.w != f) {
            this.w = f;
            this.e.setTranslationY(((-this.d) + getMeasuredHeight()) - this.w);
            float f2 = this.f;
            this.f = Utilities.i(f / this.c, 1.0f, 0.0f);
            gib gibVar = this.r;
            nb8 x = gibVar.x();
            dib dibVar = gibVar.t0;
            k9a k9aVar = this.h;
            if (f2 == 1.0f && this.f != 1.0f) {
                if (gibVar.O0 != null) {
                    s87 s87Var = (s87) gibVar.O0.i.get(Utilities.j(k9aVar.getClosestPosition(), gibVar.O0.i.size() - 1, 0));
                    long b = pbb.b(s87Var);
                    ImageReceiver imageReceiver = dibVar.c;
                    if (imageReceiver != null) {
                        imageReceiver.v0(true, true);
                        dibVar.c = null;
                    }
                    whb whbVar = gibVar.o0;
                    int i = s87Var.l.id;
                    gib gibVar2 = whbVar.O0;
                    int i2 = 0;
                    while (true) {
                        if (i2 >= whbVar.y0.size()) {
                            break;
                        }
                        if (b == pbb.b(gibVar2.O0.f(((Integer) ((ArrayList) whbVar.y0.get(i2)).get(0)).intValue()))) {
                            int size = gibVar2.R0 ? (whbVar.y0.size() - 1) - i2 : i2;
                            int i3 = 0;
                            while (true) {
                                if (i3 >= ((ArrayList) whbVar.y0.get(i2)).size()) {
                                    i3 = 0;
                                    break;
                                } else if (((Integer) ((ArrayList) whbVar.y0.get(i2)).get(i3)).intValue() == i) {
                                    break;
                                } else {
                                    i3++;
                                }
                            }
                            if (whbVar.getCurrentPeerView() == null || whbVar.getCurrentItem() != size) {
                                whbVar.x(size, false);
                                nb8 currentPeerView = whbVar.getCurrentPeerView();
                                if (currentPeerView != null) {
                                    qcb qcbVar = (qcb) currentPeerView.getParent();
                                    qcbVar.a(true);
                                    ArrayList arrayList = whbVar.y0;
                                    nb8 nb8Var = qcbVar.a;
                                    long j = qcbVar.b;
                                    if (arrayList != null) {
                                        ArrayList arrayList2 = qcbVar.c;
                                        nb8Var.v1 = j;
                                        nb8Var.t1 = arrayList2;
                                        nb8Var.g0(i3);
                                    } else {
                                        nb8Var.R0(i3, j);
                                    }
                                }
                            } else {
                                nb8 currentPeerView2 = whbVar.getCurrentPeerView();
                                if (currentPeerView2.D1 != i3) {
                                    currentPeerView2.D1 = i3;
                                    currentPeerView2.e1(false);
                                }
                            }
                        } else {
                            i2++;
                        }
                    }
                } else if (x != null && x.D1 != (closestPosition = k9aVar.getClosestPosition())) {
                    x.D1 = closestPosition;
                    x.e1(false);
                }
                k9aVar.d.abortAnimation();
                ValueAnimator valueAnimator = k9aVar.N;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    k9aVar.N = null;
                }
                k9aVar.c(k9aVar.L, false, true);
            }
            if (x != null) {
                sa8 sa8Var = x.W0;
                k9aVar.a = sa8Var.getTop();
                k9aVar.b = sa8Var.getMeasuredWidth();
                k9aVar.c = sa8Var.getMeasuredHeight();
            }
            k9aVar.setProgressToOpen(this.f);
            l9a l9aVar = this.F;
            if (l9aVar.x0 && this.f != 1.0f) {
                l9aVar.onTouchEvent(ol.S());
            }
            setVisibility(this.f == 0.0f ? 4 : 0);
            if (this.f != 1.0f) {
                l9aVar.x0 = false;
            }
        }
    }
}
