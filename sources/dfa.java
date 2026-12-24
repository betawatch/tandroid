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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class dfa extends FrameLayout {
    public long E;
    public final yea F;
    public final ArrayList G;
    public final ArrayList H;
    public final kea I;
    public float J;
    public final afa a;
    public float b;
    public float c;
    public float d;
    public final bfa e;
    public float f;
    public final xea h;
    public float n;
    public final qob r;
    public final Drawable s;
    public float w;
    public boolean x;
    public int y;

    public dfa(qob qobVar, Context context) {
        super(context);
        this.G = new ArrayList();
        this.H = new ArrayList();
        this.I = new kea();
        n83 n83Var = qobVar.E;
        this.r = qobVar;
        xea xeaVar = new xea(this, qobVar, getContext());
        this.h = xeaVar;
        Drawable e = o40.e(context, R.drawable.sheet_shadow_round);
        this.s = e;
        r1c.x(this, e, p0c.b5, n83Var, PorterDuff.Mode.MULTIPLY);
        bfa bfaVar = new bfa(this, context);
        this.e = bfaVar;
        yea yeaVar = new yea(this, context);
        this.F = yeaVar;
        yeaVar.b(new iw(this, (byte) 4));
        afa afaVar = new afa(this, qobVar, context);
        this.a = afaVar;
        yeaVar.setAdapter(afaVar);
        bfaVar.addView(yeaVar, o6f.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        addView(xeaVar, o6f.c(-1.0f, -1));
        addView(bfaVar);
        setVisibility(4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getCurrentTopOffset() {
        float f = this.d;
        wea currentPage = getCurrentPage();
        return currentPage != null ? currentPage.getTopOffset() : f;
    }

    public final void b(int i, long j, ArrayList arrayList) {
        ArrayList arrayList2 = this.G;
        arrayList2.clear();
        this.E = j;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            TL_stories.StoryItem storyItem = (TL_stories.StoryItem) arrayList.get(i2);
            cfa cfaVar = new cfa();
            cfaVar.a = storyItem;
            arrayList2.add(cfaVar);
        }
        ArrayList E = pk7.u1(this.r.h).g0.E(znc.h(znc.t0).e());
        if (E != null) {
            for (int i3 = 0; i3 < E.size(); i3++) {
                xhb xhbVar = (xhb) E.get(i3);
                cfa cfaVar2 = new cfa();
                cfaVar2.b = xhbVar;
                arrayList2.add(cfaVar2);
            }
        }
        xea xeaVar = this.h;
        ArrayList arrayList3 = xeaVar.H;
        ArrayList arrayList4 = xeaVar.F;
        arrayList4.clear();
        arrayList4.addAll(arrayList2);
        xeaVar.d();
        if (xeaVar.getMeasuredHeight() > 0) {
            xeaVar.c(i, false, false);
        } else {
            xeaVar.x = i;
        }
        for (int i4 = 0; i4 < arrayList3.size(); i4++) {
            ((cea) arrayList3.get(i4)).a(((cea) arrayList3.get(i4)).b);
        }
        yea yeaVar = this.F;
        yeaVar.setAdapter(null);
        afa afaVar = this.a;
        yeaVar.setAdapter(afaVar);
        afaVar.g();
        yeaVar.setCurrentItem(i);
    }

    public cea getCrossfadeToImage() {
        return this.h.getCenteredImageReciever();
    }

    public wea getCurrentPage() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.H;
            if (i >= arrayList.size()) {
                return null;
            }
            if (((Integer) ((wea) arrayList.get(i)).getTag()).intValue() == this.F.getCurrentItem()) {
                return (wea) arrayList.get(i);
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
            return ((cfa) arrayList.get(closestPosition)).a;
        }
        return null;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3 = 0;
        int i4 = this.r.b ? bm.m : 0;
        int size = View.MeasureSpec.getSize(i2);
        xea xeaVar = this.h;
        ((FrameLayout.LayoutParams) xeaVar.getLayoutParams()).topMargin = i4;
        this.n = xeaVar.getFinalHeight();
        this.b = bm.M(20.0f) + i4;
        ((FrameLayout.LayoutParams) this.e.getLayoutParams()).topMargin = bm.m;
        float M = (((bm.M(20.0f) + i4) + this.n) + bm.M(24.0f)) - bm.m;
        this.d = M;
        this.c = size - M;
        while (true) {
            ArrayList arrayList = this.H;
            if (i3 >= arrayList.size()) {
                super.onMeasure(i, i2);
                return;
            } else {
                ((wea) arrayList.get(i3)).setListBottomPadding(this.d);
                i3++;
            }
        }
    }

    public void setKeyboardHeight(int i) {
        wea currentPage;
        boolean z = this.y >= bm.M(20.0f);
        boolean z2 = i >= bm.M(20.0f);
        if (z2 != z) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.J, z2 ? 1.0f : 0.0f);
            ofFloat.addUpdateListener(new bca(this, (byte) 3));
            ofFloat.setInterpolator(kb.w);
            ofFloat.setDuration(250L);
            ofFloat.start();
        }
        this.y = i;
        if (i <= 0 || (currentPage = getCurrentPage()) == null) {
            return;
        }
        currentPage.r.dispatchTouchEvent(bm.S());
        FrameLayout frameLayout = currentPage.c;
        if (frameLayout.getTranslationY() != 0.0f) {
            currentPage.d.A((int) frameLayout.getTranslationY(), 250L, kb.w);
        }
    }

    public void setOffset(float f) {
        int closestPosition;
        if (this.w != f) {
            this.w = f;
            this.e.setTranslationY(((-this.d) + getMeasuredHeight()) - this.w);
            float f2 = this.f;
            this.f = Utilities.i(f / this.c, 1.0f, 0.0f);
            qob qobVar = this.r;
            vg8 x = qobVar.x();
            nob nobVar = qobVar.t0;
            xea xeaVar = this.h;
            if (f2 == 1.0f && this.f != 1.0f) {
                if (qobVar.O0 != null) {
                    fc7 fc7Var = (fc7) qobVar.O0.i.get(Utilities.j(xeaVar.getClosestPosition(), qobVar.O0.i.size() - 1, 0));
                    long b = rhb.b(fc7Var);
                    ImageReceiver imageReceiver = nobVar.c;
                    if (imageReceiver != null) {
                        imageReceiver.t0(true, true);
                        nobVar.c = null;
                    }
                    gob gobVar = qobVar.o0;
                    int i = fc7Var.l.id;
                    qob qobVar2 = gobVar.O0;
                    int i2 = 0;
                    while (true) {
                        if (i2 >= gobVar.y0.size()) {
                            break;
                        }
                        if (b == rhb.b(qobVar2.O0.f(((Integer) ((ArrayList) gobVar.y0.get(i2)).get(0)).intValue()))) {
                            int size = qobVar2.R0 ? (gobVar.y0.size() - 1) - i2 : i2;
                            int i3 = 0;
                            while (true) {
                                if (i3 >= ((ArrayList) gobVar.y0.get(i2)).size()) {
                                    i3 = 0;
                                    break;
                                } else if (((Integer) ((ArrayList) gobVar.y0.get(i2)).get(i3)).intValue() == i) {
                                    break;
                                } else {
                                    i3++;
                                }
                            }
                            if (gobVar.getCurrentPeerView() == null || gobVar.getCurrentItem() != size) {
                                gobVar.x(size, false);
                                vg8 currentPeerView = gobVar.getCurrentPeerView();
                                if (currentPeerView != null) {
                                    rib ribVar = (rib) currentPeerView.getParent();
                                    ribVar.a(true);
                                    ArrayList arrayList = gobVar.y0;
                                    vg8 vg8Var = ribVar.a;
                                    long j = ribVar.b;
                                    if (arrayList != null) {
                                        ArrayList arrayList2 = ribVar.c;
                                        vg8Var.c1 = j;
                                        vg8Var.a1 = arrayList2;
                                        vg8Var.Y(i3);
                                    } else {
                                        vg8Var.J0(i3, j);
                                    }
                                }
                            } else {
                                vg8 currentPeerView2 = gobVar.getCurrentPeerView();
                                if (currentPeerView2.k1 != i3) {
                                    currentPeerView2.k1 = i3;
                                    currentPeerView2.W0(false);
                                }
                            }
                        } else {
                            i2++;
                        }
                    }
                } else if (x != null && x.k1 != (closestPosition = xeaVar.getClosestPosition())) {
                    x.k1 = closestPosition;
                    x.W0(false);
                }
                xeaVar.d.abortAnimation();
                ValueAnimator valueAnimator = xeaVar.N;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    xeaVar.N = null;
                }
                xeaVar.c(xeaVar.L, false, true);
            }
            if (x != null) {
                cg8 cg8Var = x.D0;
                xeaVar.a = cg8Var.getTop();
                xeaVar.b = cg8Var.getMeasuredWidth();
                xeaVar.c = cg8Var.getMeasuredHeight();
            }
            xeaVar.setProgressToOpen(this.f);
            yea yeaVar = this.F;
            if (yeaVar.x0 && this.f != 1.0f) {
                yeaVar.onTouchEvent(bm.S());
            }
            setVisibility(this.f == 0.0f ? 4 : 0);
            if (this.f != 1.0f) {
                yeaVar.x0 = false;
            }
        }
    }
}
