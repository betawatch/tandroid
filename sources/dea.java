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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class dea extends FrameLayout {
    public long H;
    public final yda I;
    public final ArrayList J;
    public final ArrayList K;
    public final kda L;
    public float M;
    public final aea a;
    public float b;
    public float c;
    public float d;
    public final bea e;
    public float f;
    public final xda h;
    public float n;
    public final lmb r;
    public final Drawable s;
    public float w;
    public boolean x;
    public int y;

    public dea(lmb lmbVar, Context context) {
        super(context);
        this.J = new ArrayList();
        this.K = new ArrayList();
        this.L = new kda();
        y73 y73Var = lmbVar.H;
        this.r = lmbVar;
        xda xdaVar = new xda(this, lmbVar, getContext());
        this.h = xdaVar;
        Drawable e = h50.e(context, R.drawable.sheet_shadow_round);
        this.s = e;
        ane.x(this, e, yle.b5, y73Var, PorterDuff.Mode.MULTIPLY);
        bea beaVar = new bea(this, context);
        this.e = beaVar;
        yda ydaVar = new yda(this, context);
        this.I = ydaVar;
        ydaVar.b(new uw(this, (byte) 6));
        aea aeaVar = new aea(this, lmbVar, context);
        this.a = aeaVar;
        ydaVar.setAdapter(aeaVar);
        beaVar.addView(ydaVar, euh.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        addView(xdaVar, euh.c(-1.0f, -1));
        addView(beaVar);
        setVisibility(4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getCurrentTopOffset() {
        float f = this.d;
        wda currentPage = getCurrentPage();
        return currentPage != null ? currentPage.getTopOffset() : f;
    }

    public final void b(int i, long j, ArrayList arrayList) {
        ArrayList arrayList2 = this.J;
        arrayList2.clear();
        this.H = j;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            TL_stories.StoryItem storyItem = (TL_stories.StoryItem) arrayList.get(i2);
            cea ceaVar = new cea();
            ceaVar.a = storyItem;
            arrayList2.add(ceaVar);
        }
        ArrayList E = mk7.w1(this.r.h).j0.E(t9f.h(t9f.w0).e());
        if (E != null) {
            for (int i3 = 0; i3 < E.size(); i3++) {
                wfb wfbVar = (wfb) E.get(i3);
                cea ceaVar2 = new cea();
                ceaVar2.b = wfbVar;
                arrayList2.add(ceaVar2);
            }
        }
        xda xdaVar = this.h;
        ArrayList arrayList3 = xdaVar.K;
        ArrayList arrayList4 = xdaVar.I;
        arrayList4.clear();
        arrayList4.addAll(arrayList2);
        xdaVar.d();
        if (xdaVar.getMeasuredHeight() > 0) {
            xdaVar.c(i, false, false);
        } else {
            xdaVar.x = i;
        }
        for (int i4 = 0; i4 < arrayList3.size(); i4++) {
            ((dda) arrayList3.get(i4)).a(((dda) arrayList3.get(i4)).b);
        }
        yda ydaVar = this.I;
        ydaVar.setAdapter(null);
        aea aeaVar = this.a;
        ydaVar.setAdapter(aeaVar);
        aeaVar.g();
        ydaVar.setCurrentItem(i);
    }

    public dda getCrossfadeToImage() {
        return this.h.getCenteredImageReciever();
    }

    public wda getCurrentPage() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.K;
            if (i >= arrayList.size()) {
                return null;
            }
            if (((Integer) ((wda) arrayList.get(i)).getTag()).intValue() == this.I.getCurrentItem()) {
                return (wda) arrayList.get(i);
            }
            i++;
        }
    }

    public TL_stories.StoryItem getSelectedStory() {
        int closestPosition = this.h.getClosestPosition();
        if (closestPosition < 0) {
            return null;
        }
        ArrayList arrayList = this.J;
        if (closestPosition < arrayList.size()) {
            return ((cea) arrayList.get(closestPosition)).a;
        }
        return null;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3 = 0;
        int i4 = this.r.b ? nm.m : 0;
        int size = View.MeasureSpec.getSize(i2);
        xda xdaVar = this.h;
        ((FrameLayout.LayoutParams) xdaVar.getLayoutParams()).topMargin = i4;
        this.n = xdaVar.getFinalHeight();
        this.b = nm.M(20.0f) + i4;
        ((FrameLayout.LayoutParams) this.e.getLayoutParams()).topMargin = nm.m;
        float M = (((nm.M(20.0f) + i4) + this.n) + nm.M(24.0f)) - nm.m;
        this.d = M;
        this.c = size - M;
        while (true) {
            ArrayList arrayList = this.K;
            if (i3 >= arrayList.size()) {
                super.onMeasure(i, i2);
                return;
            } else {
                ((wda) arrayList.get(i3)).setListBottomPadding(this.d);
                i3++;
            }
        }
    }

    public void setKeyboardHeight(int i) {
        wda currentPage;
        boolean z = this.y >= nm.M(20.0f);
        boolean z2 = i >= nm.M(20.0f);
        if (z2 != z) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.M, z2 ? 1.0f : 0.0f);
            ofFloat.addUpdateListener(new f8a(this, (byte) 6));
            ofFloat.setInterpolator(ib.w);
            ofFloat.setDuration(250L);
            ofFloat.start();
        }
        this.y = i;
        if (i <= 0 || (currentPage = getCurrentPage()) == null) {
            return;
        }
        currentPage.r.dispatchTouchEvent(nm.S());
        FrameLayout frameLayout = currentPage.c;
        if (frameLayout.getTranslationY() != 0.0f) {
            currentPage.d.A((int) frameLayout.getTranslationY(), 250L, ib.w);
        }
    }

    public void setOffset(float f) {
        int closestPosition;
        if (this.w != f) {
            this.w = f;
            this.e.setTranslationY(((-this.d) + getMeasuredHeight()) - this.w);
            float f2 = this.f;
            this.f = Utilities.i(f / this.c, 1.0f, 0.0f);
            lmb lmbVar = this.r;
            tg8 x = lmbVar.x();
            imb imbVar = lmbVar.w0;
            xda xdaVar = this.h;
            if (f2 == 1.0f && this.f != 1.0f) {
                if (lmbVar.R0 != null) {
                    dc7 dc7Var = (dc7) lmbVar.R0.i.get(Utilities.j(xdaVar.getClosestPosition(), lmbVar.R0.i.size() - 1, 0));
                    long b = pfb.b(dc7Var);
                    ImageReceiver imageReceiver = imbVar.c;
                    if (imageReceiver != null) {
                        imageReceiver.t0(true, true);
                        imbVar.c = null;
                    }
                    bmb bmbVar = lmbVar.r0;
                    int i = dc7Var.l.id;
                    lmb lmbVar2 = bmbVar.R0;
                    int i2 = 0;
                    while (true) {
                        if (i2 >= bmbVar.B0.size()) {
                            break;
                        }
                        if (b == pfb.b(lmbVar2.R0.f(((Integer) ((ArrayList) bmbVar.B0.get(i2)).get(0)).intValue()))) {
                            int size = lmbVar2.U0 ? (bmbVar.B0.size() - 1) - i2 : i2;
                            int i3 = 0;
                            while (true) {
                                if (i3 >= ((ArrayList) bmbVar.B0.get(i2)).size()) {
                                    i3 = 0;
                                    break;
                                } else if (((Integer) ((ArrayList) bmbVar.B0.get(i2)).get(i3)).intValue() == i) {
                                    break;
                                } else {
                                    i3++;
                                }
                            }
                            if (bmbVar.getCurrentPeerView() == null || bmbVar.getCurrentItem() != size) {
                                bmbVar.x(size, false);
                                tg8 currentPeerView = bmbVar.getCurrentPeerView();
                                if (currentPeerView != null) {
                                    pgb pgbVar = (pgb) currentPeerView.getParent();
                                    pgbVar.a(true);
                                    ArrayList arrayList = bmbVar.B0;
                                    tg8 tg8Var = pgbVar.a;
                                    long j = pgbVar.b;
                                    if (arrayList != null) {
                                        ArrayList arrayList2 = pgbVar.c;
                                        tg8Var.f1 = j;
                                        tg8Var.d1 = arrayList2;
                                        tg8Var.Y(i3);
                                    } else {
                                        tg8Var.J0(i3, j);
                                    }
                                }
                            } else {
                                tg8 currentPeerView2 = bmbVar.getCurrentPeerView();
                                if (currentPeerView2.n1 != i3) {
                                    currentPeerView2.n1 = i3;
                                    currentPeerView2.W0(false);
                                }
                            }
                        } else {
                            i2++;
                        }
                    }
                } else if (x != null && x.n1 != (closestPosition = xdaVar.getClosestPosition())) {
                    x.n1 = closestPosition;
                    x.W0(false);
                }
                xdaVar.d.abortAnimation();
                ValueAnimator valueAnimator = xdaVar.Q;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    xdaVar.Q = null;
                }
                xdaVar.c(xdaVar.O, false, true);
            }
            if (x != null) {
                ag8 ag8Var = x.G0;
                xdaVar.a = ag8Var.getTop();
                xdaVar.b = ag8Var.getMeasuredWidth();
                xdaVar.c = ag8Var.getMeasuredHeight();
            }
            xdaVar.setProgressToOpen(this.f);
            yda ydaVar = this.I;
            if (ydaVar.A0 && this.f != 1.0f) {
                ydaVar.onTouchEvent(nm.S());
            }
            setVisibility(this.f == 0.0f ? 4 : 0);
            if (this.f != 1.0f) {
                ydaVar.A0 = false;
            }
        }
    }
}
