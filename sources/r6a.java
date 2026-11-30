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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class r6a extends FrameLayout {
    public long E;
    public final m6a F;
    public final ArrayList G;
    public final ArrayList H;
    public final y5a I;
    public float J;
    public final o6a a;
    public float b;
    public float c;
    public float d;
    public final p6a e;
    public float f;
    public final l6a h;
    public float n;
    public final cfb r;
    public final Drawable s;
    public float w;
    public boolean x;
    public int y;

    public r6a(cfb cfbVar, Context context) {
        super(context);
        this.G = new ArrayList();
        this.H = new ArrayList();
        this.I = new y5a();
        g63 g63Var = cfbVar.E;
        this.r = cfbVar;
        l6a l6aVar = new l6a(this, cfbVar, getContext());
        this.h = l6aVar;
        Drawable e = b00.e(context, R.drawable.sheet_shadow_round);
        this.s = e;
        nrb.x(this, e, pqb.h5, g63Var, PorterDuff.Mode.MULTIPLY);
        p6a p6aVar = new p6a(this, context);
        this.e = p6aVar;
        m6a m6aVar = new m6a(this, context);
        this.F = m6aVar;
        m6aVar.b(new lv(this, (byte) 4));
        o6a o6aVar = new o6a(this, cfbVar, context);
        this.a = o6aVar;
        m6aVar.setAdapter(o6aVar);
        p6aVar.addView(m6aVar, que.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        addView(l6aVar, que.c(-1.0f, -1));
        addView(p6aVar);
        setVisibility(4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getCurrentTopOffset() {
        float f = this.d;
        k6a currentPage = getCurrentPage();
        return currentPage != null ? currentPage.getTopOffset() : f;
    }

    public final void b(int i, long j, ArrayList arrayList) {
        ArrayList arrayList2 = this.G;
        arrayList2.clear();
        this.E = j;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            TL_stories.StoryItem storyItem = (TL_stories.StoryItem) arrayList.get(i2);
            q6a q6aVar = new q6a();
            q6aVar.a = storyItem;
            arrayList2.add(q6aVar);
        }
        ArrayList E = ce7.s1(this.r.h).e0.E(pdc.h(pdc.t0).e());
        if (E != null) {
            for (int i3 = 0; i3 < E.size(); i3++) {
                r8b r8bVar = (r8b) E.get(i3);
                q6a q6aVar2 = new q6a();
                q6aVar2.b = r8bVar;
                arrayList2.add(q6aVar2);
            }
        }
        l6a l6aVar = this.h;
        ArrayList arrayList3 = l6aVar.H;
        ArrayList arrayList4 = l6aVar.F;
        arrayList4.clear();
        arrayList4.addAll(arrayList2);
        l6aVar.d();
        if (l6aVar.getMeasuredHeight() > 0) {
            l6aVar.c(i, false, false);
        } else {
            l6aVar.x = i;
        }
        for (int i4 = 0; i4 < arrayList3.size(); i4++) {
            ((r5a) arrayList3.get(i4)).a(((r5a) arrayList3.get(i4)).b);
        }
        m6a m6aVar = this.F;
        m6aVar.setAdapter(null);
        o6a o6aVar = this.a;
        m6aVar.setAdapter(o6aVar);
        o6aVar.g();
        m6aVar.setCurrentItem(i);
    }

    public r5a getCrossfadeToImage() {
        return this.h.getCenteredImageReciever();
    }

    public k6a getCurrentPage() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.H;
            if (i >= arrayList.size()) {
                return null;
            }
            if (((Integer) ((k6a) arrayList.get(i)).getTag()).intValue() == this.F.getCurrentItem()) {
                return (k6a) arrayList.get(i);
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
            return ((q6a) arrayList.get(closestPosition)).a;
        }
        return null;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3 = 0;
        int i4 = this.r.b ? gl.m : 0;
        int size = View.MeasureSpec.getSize(i2);
        l6a l6aVar = this.h;
        ((FrameLayout.LayoutParams) l6aVar.getLayoutParams()).topMargin = i4;
        this.n = l6aVar.getFinalHeight();
        this.b = gl.M(20.0f) + i4;
        ((FrameLayout.LayoutParams) this.e.getLayoutParams()).topMargin = gl.m;
        float M = (((gl.M(20.0f) + i4) + this.n) + gl.M(24.0f)) - gl.m;
        this.d = M;
        this.c = size - M;
        while (true) {
            ArrayList arrayList = this.H;
            if (i3 >= arrayList.size()) {
                super.onMeasure(i, i2);
                return;
            } else {
                ((k6a) arrayList.get(i3)).setListBottomPadding(this.d);
                i3++;
            }
        }
    }

    public void setKeyboardHeight(int i) {
        k6a currentPage;
        boolean z = this.y >= gl.M(20.0f);
        boolean z2 = i >= gl.M(20.0f);
        if (z2 != z) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.J, z2 ? 1.0f : 0.0f);
            ofFloat.addUpdateListener(new k69(this, (byte) 22));
            ofFloat.setInterpolator(gb.w);
            ofFloat.setDuration(250L);
            ofFloat.start();
        }
        this.y = i;
        if (i <= 0 || (currentPage = getCurrentPage()) == null) {
            return;
        }
        currentPage.r.dispatchTouchEvent(gl.S());
        FrameLayout frameLayout = currentPage.c;
        if (frameLayout.getTranslationY() != 0.0f) {
            currentPage.d.A((int) frameLayout.getTranslationY(), 250L, gb.w);
        }
    }

    public void setOffset(float f) {
        int closestPosition;
        if (this.w != f) {
            this.w = f;
            this.e.setTranslationY(((-this.d) + getMeasuredHeight()) - this.w);
            float f2 = this.f;
            this.f = Utilities.i(f / this.c, 1.0f, 0.0f);
            cfb cfbVar = this.r;
            m88 w = cfbVar.w();
            zeb zebVar = cfbVar.t0;
            l6a l6aVar = this.h;
            if (f2 == 1.0f && this.f != 1.0f) {
                if (cfbVar.O0 != null) {
                    y57 y57Var = (y57) cfbVar.O0.i.get(Utilities.j(l6aVar.getClosestPosition(), cfbVar.O0.i.size() - 1, 0));
                    long b = l8b.b(y57Var);
                    ImageReceiver imageReceiver = zebVar.c;
                    if (imageReceiver != null) {
                        imageReceiver.v0(true, true);
                        zebVar.c = null;
                    }
                    seb sebVar = cfbVar.o0;
                    int i = y57Var.l.id;
                    cfb cfbVar2 = sebVar.O0;
                    int i2 = 0;
                    while (true) {
                        if (i2 >= sebVar.y0.size()) {
                            break;
                        }
                        if (b == l8b.b(cfbVar2.O0.f(((Integer) ((ArrayList) sebVar.y0.get(i2)).get(0)).intValue()))) {
                            int size = cfbVar2.R0 ? (sebVar.y0.size() - 1) - i2 : i2;
                            int i3 = 0;
                            while (true) {
                                if (i3 >= ((ArrayList) sebVar.y0.get(i2)).size()) {
                                    i3 = 0;
                                    break;
                                } else if (((Integer) ((ArrayList) sebVar.y0.get(i2)).get(i3)).intValue() == i) {
                                    break;
                                } else {
                                    i3++;
                                }
                            }
                            if (sebVar.getCurrentPeerView() == null || sebVar.getCurrentItem() != size) {
                                sebVar.x(size, false);
                                m88 currentPeerView = sebVar.getCurrentPeerView();
                                if (currentPeerView != null) {
                                    l9b l9bVar = (l9b) currentPeerView.getParent();
                                    l9bVar.a(true);
                                    ArrayList arrayList = sebVar.y0;
                                    m88 m88Var = l9bVar.a;
                                    long j = l9bVar.b;
                                    if (arrayList != null) {
                                        ArrayList arrayList2 = l9bVar.c;
                                        m88Var.l1 = j;
                                        m88Var.j1 = arrayList2;
                                        m88Var.e0(i3);
                                    } else {
                                        m88Var.P0(i3, j);
                                    }
                                }
                            } else {
                                m88 currentPeerView2 = sebVar.getCurrentPeerView();
                                if (currentPeerView2.t1 != i3) {
                                    currentPeerView2.t1 = i3;
                                    currentPeerView2.c1(false);
                                }
                            }
                        } else {
                            i2++;
                        }
                    }
                } else if (w != null && w.t1 != (closestPosition = l6aVar.getClosestPosition())) {
                    w.t1 = closestPosition;
                    w.c1(false);
                }
                l6aVar.d.abortAnimation();
                ValueAnimator valueAnimator = l6aVar.N;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    l6aVar.N = null;
                }
                l6aVar.c(l6aVar.L, false, true);
            }
            if (w != null) {
                s78 s78Var = w.M0;
                l6aVar.a = s78Var.getTop();
                l6aVar.b = s78Var.getMeasuredWidth();
                l6aVar.c = s78Var.getMeasuredHeight();
            }
            l6aVar.setProgressToOpen(this.f);
            m6a m6aVar = this.F;
            if (m6aVar.x0 && this.f != 1.0f) {
                m6aVar.onTouchEvent(gl.S());
            }
            setVisibility(this.f == 0.0f ? 4 : 0);
            if (this.f != 1.0f) {
                m6aVar.x0 = false;
            }
        }
    }
}
