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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class eca extends FrameLayout {
    public long E;
    public final zba F;
    public final ArrayList G;
    public final ArrayList H;
    public final lba I;
    public float J;
    public final bca a;
    public float b;
    public float c;
    public float d;
    public final cca e;
    public float f;
    public final yba h;
    public float n;
    public final zkb r;
    public final Drawable s;
    public float w;
    public boolean x;
    public int y;

    public eca(zkb zkbVar, Context context) {
        super(context);
        this.G = new ArrayList();
        this.H = new ArrayList();
        this.I = new lba();
        g83 g83Var = zkbVar.E;
        this.r = zkbVar;
        yba ybaVar = new yba(this, zkbVar, getContext());
        this.h = ybaVar;
        Drawable e = k10.e(context, R.drawable.sheet_shadow_round);
        this.s = e;
        lxb.x(this, e, nwb.h5, g83Var, PorterDuff.Mode.MULTIPLY);
        cca ccaVar = new cca(this, context);
        this.e = ccaVar;
        zba zbaVar = new zba(this, context);
        this.F = zbaVar;
        zbaVar.b(new iw(this, (byte) 4));
        bca bcaVar = new bca(this, zkbVar, context);
        this.a = bcaVar;
        zbaVar.setAdapter(bcaVar);
        ccaVar.addView(zbaVar, k1f.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        addView(ybaVar, k1f.c(-1.0f, -1));
        addView(ccaVar);
        setVisibility(4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getCurrentTopOffset() {
        float f = this.d;
        xba currentPage = getCurrentPage();
        return currentPage != null ? currentPage.getTopOffset() : f;
    }

    public final void b(int i, long j, ArrayList arrayList) {
        ArrayList arrayList2 = this.G;
        arrayList2.clear();
        this.E = j;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            TL_stories.StoryItem storyItem = (TL_stories.StoryItem) arrayList.get(i2);
            dca dcaVar = new dca();
            dcaVar.a = storyItem;
            arrayList2.add(dcaVar);
        }
        ArrayList E = xi7.s1(this.r.h).g0.E(njc.h(njc.t0).e());
        if (E != null) {
            for (int i3 = 0; i3 < E.size(); i3++) {
                qeb qebVar = (qeb) E.get(i3);
                dca dcaVar2 = new dca();
                dcaVar2.b = qebVar;
                arrayList2.add(dcaVar2);
            }
        }
        yba ybaVar = this.h;
        ArrayList arrayList3 = ybaVar.H;
        ArrayList arrayList4 = ybaVar.F;
        arrayList4.clear();
        arrayList4.addAll(arrayList2);
        ybaVar.d();
        if (ybaVar.getMeasuredHeight() > 0) {
            ybaVar.c(i, false, false);
        } else {
            ybaVar.x = i;
        }
        for (int i4 = 0; i4 < arrayList3.size(); i4++) {
            ((eba) arrayList3.get(i4)).a(((eba) arrayList3.get(i4)).b);
        }
        zba zbaVar = this.F;
        zbaVar.setAdapter(null);
        bca bcaVar = this.a;
        zbaVar.setAdapter(bcaVar);
        bcaVar.g();
        zbaVar.setCurrentItem(i);
    }

    public eba getCrossfadeToImage() {
        return this.h.getCenteredImageReciever();
    }

    public xba getCurrentPage() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.H;
            if (i >= arrayList.size()) {
                return null;
            }
            if (((Integer) ((xba) arrayList.get(i)).getTag()).intValue() == this.F.getCurrentItem()) {
                return (xba) arrayList.get(i);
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
            return ((dca) arrayList.get(closestPosition)).a;
        }
        return null;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3 = 0;
        int i4 = this.r.b ? bm.m : 0;
        int size = View.MeasureSpec.getSize(i2);
        yba ybaVar = this.h;
        ((FrameLayout.LayoutParams) ybaVar.getLayoutParams()).topMargin = i4;
        this.n = ybaVar.getFinalHeight();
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
                ((xba) arrayList.get(i3)).setListBottomPadding(this.d);
                i3++;
            }
        }
    }

    public void setKeyboardHeight(int i) {
        xba currentPage;
        boolean z = this.y >= bm.M(20.0f);
        boolean z2 = i >= bm.M(20.0f);
        if (z2 != z) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.J, z2 ? 1.0f : 0.0f);
            ofFloat.addUpdateListener(new y8a(this, (byte) 4));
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
            zkb zkbVar = this.r;
            ie8 w = zkbVar.w();
            wkb wkbVar = zkbVar.t0;
            yba ybaVar = this.h;
            if (f2 == 1.0f && this.f != 1.0f) {
                if (zkbVar.O0 != null) {
                    pa7 pa7Var = (pa7) zkbVar.O0.i.get(Utilities.j(ybaVar.getClosestPosition(), zkbVar.O0.i.size() - 1, 0));
                    long b = keb.b(pa7Var);
                    ImageReceiver imageReceiver = wkbVar.c;
                    if (imageReceiver != null) {
                        imageReceiver.v0(true, true);
                        wkbVar.c = null;
                    }
                    pkb pkbVar = zkbVar.o0;
                    int i = pa7Var.l.id;
                    zkb zkbVar2 = pkbVar.O0;
                    int i2 = 0;
                    while (true) {
                        if (i2 >= pkbVar.y0.size()) {
                            break;
                        }
                        if (b == keb.b(zkbVar2.O0.f(((Integer) ((ArrayList) pkbVar.y0.get(i2)).get(0)).intValue()))) {
                            int size = zkbVar2.R0 ? (pkbVar.y0.size() - 1) - i2 : i2;
                            int i3 = 0;
                            while (true) {
                                if (i3 >= ((ArrayList) pkbVar.y0.get(i2)).size()) {
                                    i3 = 0;
                                    break;
                                } else if (((Integer) ((ArrayList) pkbVar.y0.get(i2)).get(i3)).intValue() == i) {
                                    break;
                                } else {
                                    i3++;
                                }
                            }
                            if (pkbVar.getCurrentPeerView() == null || pkbVar.getCurrentItem() != size) {
                                pkbVar.x(size, false);
                                ie8 currentPeerView = pkbVar.getCurrentPeerView();
                                if (currentPeerView != null) {
                                    kfb kfbVar = (kfb) currentPeerView.getParent();
                                    kfbVar.a(true);
                                    ArrayList arrayList = pkbVar.y0;
                                    ie8 ie8Var = kfbVar.a;
                                    long j = kfbVar.b;
                                    if (arrayList != null) {
                                        ArrayList arrayList2 = kfbVar.c;
                                        ie8Var.b1 = j;
                                        ie8Var.Z0 = arrayList2;
                                        ie8Var.Y(i3);
                                    } else {
                                        ie8Var.J0(i3, j);
                                    }
                                }
                            } else {
                                ie8 currentPeerView2 = pkbVar.getCurrentPeerView();
                                if (currentPeerView2.j1 != i3) {
                                    currentPeerView2.j1 = i3;
                                    currentPeerView2.W0(false);
                                }
                            }
                        } else {
                            i2++;
                        }
                    }
                } else if (w != null && w.j1 != (closestPosition = ybaVar.getClosestPosition())) {
                    w.j1 = closestPosition;
                    w.W0(false);
                }
                ybaVar.d.abortAnimation();
                ValueAnimator valueAnimator = ybaVar.N;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    ybaVar.N = null;
                }
                ybaVar.c(ybaVar.L, false, true);
            }
            if (w != null) {
                od8 od8Var = w.C0;
                ybaVar.a = od8Var.getTop();
                ybaVar.b = od8Var.getMeasuredWidth();
                ybaVar.c = od8Var.getMeasuredHeight();
            }
            ybaVar.setProgressToOpen(this.f);
            zba zbaVar = this.F;
            if (zbaVar.x0 && this.f != 1.0f) {
                zbaVar.onTouchEvent(bm.S());
            }
            setVisibility(this.f == 0.0f ? 4 : 0);
            if (this.f != 1.0f) {
                zbaVar.x0 = false;
            }
        }
    }
}
