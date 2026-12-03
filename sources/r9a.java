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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final class r9a extends FrameLayout {
    public long E;
    public final m9a F;
    public final ArrayList G;
    public final ArrayList H;
    public final y8a I;
    public float J;
    public final o9a a;
    public float b;
    public float c;
    public float d;
    public final p9a e;
    public float f;
    public final l9a h;
    public float n;
    public final hib r;
    public final Drawable s;
    public float w;
    public boolean x;
    public int y;

    public r9a(hib hibVar, Context context) {
        super(context);
        this.G = new ArrayList();
        this.H = new ArrayList();
        this.I = new y8a();
        x73 x73Var = hibVar.E;
        this.r = hibVar;
        l9a l9aVar = new l9a(this, hibVar, getContext());
        this.h = l9aVar;
        Drawable e = a10.e(context, R.drawable.sheet_shadow_round);
        this.s = e;
        uub.x(this, e, wtb.h5, x73Var, PorterDuff.Mode.MULTIPLY);
        p9a p9aVar = new p9a(this, context);
        this.e = p9aVar;
        m9a m9aVar = new m9a(this, context);
        this.F = m9aVar;
        m9aVar.b(new yv(this, (byte) 4));
        o9a o9aVar = new o9a(this, hibVar, context);
        this.a = o9aVar;
        m9aVar.setAdapter(o9aVar);
        p9aVar.addView(m9aVar, sye.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        addView(l9aVar, sye.c(-1.0f, -1));
        addView(p9aVar);
        setVisibility(4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getCurrentTopOffset() {
        float f = this.d;
        k9a currentPage = getCurrentPage();
        return currentPage != null ? currentPage.getTopOffset() : f;
    }

    public final void b(int i, long j, ArrayList arrayList) {
        ArrayList arrayList2 = this.G;
        arrayList2.clear();
        this.E = j;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            TL_stories.StoryItem storyItem = (TL_stories.StoryItem) arrayList.get(i2);
            q9a q9aVar = new q9a();
            q9aVar.a = storyItem;
            arrayList2.add(q9aVar);
        }
        ArrayList E = ah7.s1(this.r.h).g0.E(ygc.h(ygc.t0).e());
        if (E != null) {
            for (int i3 = 0; i3 < E.size(); i3++) {
                wbb wbbVar = (wbb) E.get(i3);
                q9a q9aVar2 = new q9a();
                q9aVar2.b = wbbVar;
                arrayList2.add(q9aVar2);
            }
        }
        l9a l9aVar = this.h;
        ArrayList arrayList3 = l9aVar.H;
        ArrayList arrayList4 = l9aVar.F;
        arrayList4.clear();
        arrayList4.addAll(arrayList2);
        l9aVar.d();
        if (l9aVar.getMeasuredHeight() > 0) {
            l9aVar.c(i, false, false);
        } else {
            l9aVar.x = i;
        }
        for (int i4 = 0; i4 < arrayList3.size(); i4++) {
            ((r8a) arrayList3.get(i4)).a(((r8a) arrayList3.get(i4)).b);
        }
        m9a m9aVar = this.F;
        m9aVar.setAdapter(null);
        o9a o9aVar = this.a;
        m9aVar.setAdapter(o9aVar);
        o9aVar.g();
        m9aVar.setCurrentItem(i);
    }

    public r8a getCrossfadeToImage() {
        return this.h.getCenteredImageReciever();
    }

    public k9a getCurrentPage() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.H;
            if (i >= arrayList.size()) {
                return null;
            }
            if (((Integer) ((k9a) arrayList.get(i)).getTag()).intValue() == this.F.getCurrentItem()) {
                return (k9a) arrayList.get(i);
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
            return ((q9a) arrayList.get(closestPosition)).a;
        }
        return null;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3 = 0;
        int i4 = this.r.b ? pl.m : 0;
        int size = View.MeasureSpec.getSize(i2);
        l9a l9aVar = this.h;
        ((FrameLayout.LayoutParams) l9aVar.getLayoutParams()).topMargin = i4;
        this.n = l9aVar.getFinalHeight();
        this.b = pl.M(20.0f) + i4;
        ((FrameLayout.LayoutParams) this.e.getLayoutParams()).topMargin = pl.m;
        float M = (((pl.M(20.0f) + i4) + this.n) + pl.M(24.0f)) - pl.m;
        this.d = M;
        this.c = size - M;
        while (true) {
            ArrayList arrayList = this.H;
            if (i3 >= arrayList.size()) {
                super.onMeasure(i, i2);
                return;
            } else {
                ((k9a) arrayList.get(i3)).setListBottomPadding(this.d);
                i3++;
            }
        }
    }

    public void setKeyboardHeight(int i) {
        k9a currentPage;
        boolean z = this.y >= pl.M(20.0f);
        boolean z2 = i >= pl.M(20.0f);
        if (z2 != z) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.J, z2 ? 1.0f : 0.0f);
            ofFloat.addUpdateListener(new p89(this, (byte) 26));
            ofFloat.setInterpolator(hb.w);
            ofFloat.setDuration(250L);
            ofFloat.start();
        }
        this.y = i;
        if (i <= 0 || (currentPage = getCurrentPage()) == null) {
            return;
        }
        currentPage.r.dispatchTouchEvent(pl.S());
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
            hib hibVar = this.r;
            ob8 x = hibVar.x();
            eib eibVar = hibVar.t0;
            l9a l9aVar = this.h;
            if (f2 == 1.0f && this.f != 1.0f) {
                if (hibVar.O0 != null) {
                    u87 u87Var = (u87) hibVar.O0.i.get(Utilities.j(l9aVar.getClosestPosition(), hibVar.O0.i.size() - 1, 0));
                    long b = qbb.b(u87Var);
                    ImageReceiver imageReceiver = eibVar.c;
                    if (imageReceiver != null) {
                        imageReceiver.v0(true, true);
                        eibVar.c = null;
                    }
                    xhb xhbVar = hibVar.o0;
                    int i = u87Var.l.id;
                    hib hibVar2 = xhbVar.O0;
                    int i2 = 0;
                    while (true) {
                        if (i2 >= xhbVar.y0.size()) {
                            break;
                        }
                        if (b == qbb.b(hibVar2.O0.f(((Integer) ((ArrayList) xhbVar.y0.get(i2)).get(0)).intValue()))) {
                            int size = hibVar2.R0 ? (xhbVar.y0.size() - 1) - i2 : i2;
                            int i3 = 0;
                            while (true) {
                                if (i3 >= ((ArrayList) xhbVar.y0.get(i2)).size()) {
                                    i3 = 0;
                                    break;
                                } else if (((Integer) ((ArrayList) xhbVar.y0.get(i2)).get(i3)).intValue() == i) {
                                    break;
                                } else {
                                    i3++;
                                }
                            }
                            if (xhbVar.getCurrentPeerView() == null || xhbVar.getCurrentItem() != size) {
                                xhbVar.x(size, false);
                                ob8 currentPeerView = xhbVar.getCurrentPeerView();
                                if (currentPeerView != null) {
                                    rcb rcbVar = (rcb) currentPeerView.getParent();
                                    rcbVar.a(true);
                                    ArrayList arrayList = xhbVar.y0;
                                    ob8 ob8Var = rcbVar.a;
                                    long j = rcbVar.b;
                                    if (arrayList != null) {
                                        ArrayList arrayList2 = rcbVar.c;
                                        ob8Var.v1 = j;
                                        ob8Var.t1 = arrayList2;
                                        ob8Var.g0(i3);
                                    } else {
                                        ob8Var.R0(i3, j);
                                    }
                                }
                            } else {
                                ob8 currentPeerView2 = xhbVar.getCurrentPeerView();
                                if (currentPeerView2.D1 != i3) {
                                    currentPeerView2.D1 = i3;
                                    currentPeerView2.e1(false);
                                }
                            }
                        } else {
                            i2++;
                        }
                    }
                } else if (x != null && x.D1 != (closestPosition = l9aVar.getClosestPosition())) {
                    x.D1 = closestPosition;
                    x.e1(false);
                }
                l9aVar.d.abortAnimation();
                ValueAnimator valueAnimator = l9aVar.N;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    l9aVar.N = null;
                }
                l9aVar.c(l9aVar.L, false, true);
            }
            if (x != null) {
                ta8 ta8Var = x.W0;
                l9aVar.a = ta8Var.getTop();
                l9aVar.b = ta8Var.getMeasuredWidth();
                l9aVar.c = ta8Var.getMeasuredHeight();
            }
            l9aVar.setProgressToOpen(this.f);
            m9a m9aVar = this.F;
            if (m9aVar.x0 && this.f != 1.0f) {
                m9aVar.onTouchEvent(pl.S());
            }
            setVisibility(this.f == 0.0f ? 4 : 0);
            if (this.f != 1.0f) {
                m9aVar.x0 = false;
            }
        }
    }
}
