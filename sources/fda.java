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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class fda extends FrameLayout {
    public long E;
    public final ada F;
    public final ArrayList G;
    public final ArrayList H;
    public final mca I;
    public float J;
    public final cda a;
    public float b;
    public float c;
    public float d;
    public final dda e;
    public float f;
    public final zca h;
    public float n;
    public final qmb r;
    public final Drawable s;
    public float w;
    public boolean x;
    public int y;

    public fda(qmb qmbVar, Context context) {
        super(context);
        this.G = new ArrayList();
        this.H = new ArrayList();
        this.I = new mca();
        s83 s83Var = qmbVar.E;
        this.r = qmbVar;
        zca zcaVar = new zca(this, qmbVar, getContext());
        this.h = zcaVar;
        Drawable e = o40.e(context, R.drawable.sheet_shadow_round);
        this.s = e;
        gzb.x(this, e, eyb.b5, s83Var, PorterDuff.Mode.MULTIPLY);
        dda ddaVar = new dda(this, context);
        this.e = ddaVar;
        ada adaVar = new ada(this, context);
        this.F = adaVar;
        adaVar.b(new iw(this, (byte) 4));
        cda cdaVar = new cda(this, qmbVar, context);
        this.a = cdaVar;
        adaVar.setAdapter(cdaVar);
        ddaVar.addView(adaVar, j3f.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        addView(zcaVar, j3f.c(-1.0f, -1));
        addView(ddaVar);
        setVisibility(4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getCurrentTopOffset() {
        float f = this.d;
        yca currentPage = getCurrentPage();
        return currentPage != null ? currentPage.getTopOffset() : f;
    }

    public final void b(int i, long j, ArrayList arrayList) {
        ArrayList arrayList2 = this.G;
        arrayList2.clear();
        this.E = j;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            TL_stories.StoryItem storyItem = (TL_stories.StoryItem) arrayList.get(i2);
            eda edaVar = new eda();
            edaVar.a = storyItem;
            arrayList2.add(edaVar);
        }
        ArrayList E = mj7.s1(this.r.h).g0.E(glc.h(glc.t0).e());
        if (E != null) {
            for (int i3 = 0; i3 < E.size(); i3++) {
                bgb bgbVar = (bgb) E.get(i3);
                eda edaVar2 = new eda();
                edaVar2.b = bgbVar;
                arrayList2.add(edaVar2);
            }
        }
        zca zcaVar = this.h;
        ArrayList arrayList3 = zcaVar.H;
        ArrayList arrayList4 = zcaVar.F;
        arrayList4.clear();
        arrayList4.addAll(arrayList2);
        zcaVar.d();
        if (zcaVar.getMeasuredHeight() > 0) {
            zcaVar.c(i, false, false);
        } else {
            zcaVar.x = i;
        }
        for (int i4 = 0; i4 < arrayList3.size(); i4++) {
            ((fca) arrayList3.get(i4)).a(((fca) arrayList3.get(i4)).b);
        }
        ada adaVar = this.F;
        adaVar.setAdapter(null);
        cda cdaVar = this.a;
        adaVar.setAdapter(cdaVar);
        cdaVar.g();
        adaVar.setCurrentItem(i);
    }

    public fca getCrossfadeToImage() {
        return this.h.getCenteredImageReciever();
    }

    public yca getCurrentPage() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.H;
            if (i >= arrayList.size()) {
                return null;
            }
            if (((Integer) ((yca) arrayList.get(i)).getTag()).intValue() == this.F.getCurrentItem()) {
                return (yca) arrayList.get(i);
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
            return ((eda) arrayList.get(closestPosition)).a;
        }
        return null;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3 = 0;
        int i4 = this.r.b ? bm.m : 0;
        int size = View.MeasureSpec.getSize(i2);
        zca zcaVar = this.h;
        ((FrameLayout.LayoutParams) zcaVar.getLayoutParams()).topMargin = i4;
        this.n = zcaVar.getFinalHeight();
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
                ((yca) arrayList.get(i3)).setListBottomPadding(this.d);
                i3++;
            }
        }
    }

    public void setKeyboardHeight(int i) {
        yca currentPage;
        boolean z = this.y >= bm.M(20.0f);
        boolean z2 = i >= bm.M(20.0f);
        if (z2 != z) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.J, z2 ? 1.0f : 0.0f);
            ofFloat.addUpdateListener(new eaa(this, (byte) 3));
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
            currentPage.d.z((int) frameLayout.getTranslationY(), 250L, kb.w);
        }
    }

    public void setOffset(float f) {
        int closestPosition;
        if (this.w != f) {
            this.w = f;
            this.e.setTranslationY(((-this.d) + getMeasuredHeight()) - this.w);
            float f2 = this.f;
            this.f = Utilities.i(f / this.c, 1.0f, 0.0f);
            qmb qmbVar = this.r;
            ff8 w = qmbVar.w();
            nmb nmbVar = qmbVar.t0;
            zca zcaVar = this.h;
            if (f2 == 1.0f && this.f != 1.0f) {
                if (qmbVar.O0 != null) {
                    bb7 bb7Var = (bb7) qmbVar.O0.i.get(Utilities.j(zcaVar.getClosestPosition(), qmbVar.O0.i.size() - 1, 0));
                    long b = vfb.b(bb7Var);
                    ImageReceiver imageReceiver = nmbVar.c;
                    if (imageReceiver != null) {
                        imageReceiver.v0(true, true);
                        nmbVar.c = null;
                    }
                    gmb gmbVar = qmbVar.o0;
                    int i = bb7Var.l.id;
                    qmb qmbVar2 = gmbVar.O0;
                    int i2 = 0;
                    while (true) {
                        if (i2 >= gmbVar.y0.size()) {
                            break;
                        }
                        if (b == vfb.b(qmbVar2.O0.f(((Integer) ((ArrayList) gmbVar.y0.get(i2)).get(0)).intValue()))) {
                            int size = qmbVar2.R0 ? (gmbVar.y0.size() - 1) - i2 : i2;
                            int i3 = 0;
                            while (true) {
                                if (i3 >= ((ArrayList) gmbVar.y0.get(i2)).size()) {
                                    i3 = 0;
                                    break;
                                } else if (((Integer) ((ArrayList) gmbVar.y0.get(i2)).get(i3)).intValue() == i) {
                                    break;
                                } else {
                                    i3++;
                                }
                            }
                            if (gmbVar.getCurrentPeerView() == null || gmbVar.getCurrentItem() != size) {
                                gmbVar.x(size, false);
                                ff8 currentPeerView = gmbVar.getCurrentPeerView();
                                if (currentPeerView != null) {
                                    vgb vgbVar = (vgb) currentPeerView.getParent();
                                    vgbVar.a(true);
                                    ArrayList arrayList = gmbVar.y0;
                                    ff8 ff8Var = vgbVar.a;
                                    long j = vgbVar.b;
                                    if (arrayList != null) {
                                        ArrayList arrayList2 = vgbVar.c;
                                        ff8Var.c1 = j;
                                        ff8Var.a1 = arrayList2;
                                        ff8Var.Y(i3);
                                    } else {
                                        ff8Var.J0(i3, j);
                                    }
                                }
                            } else {
                                ff8 currentPeerView2 = gmbVar.getCurrentPeerView();
                                if (currentPeerView2.k1 != i3) {
                                    currentPeerView2.k1 = i3;
                                    currentPeerView2.W0(false);
                                }
                            }
                        } else {
                            i2++;
                        }
                    }
                } else if (w != null && w.k1 != (closestPosition = zcaVar.getClosestPosition())) {
                    w.k1 = closestPosition;
                    w.W0(false);
                }
                zcaVar.d.abortAnimation();
                ValueAnimator valueAnimator = zcaVar.N;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    zcaVar.N = null;
                }
                zcaVar.c(zcaVar.L, false, true);
            }
            if (w != null) {
                le8 le8Var = w.D0;
                zcaVar.a = le8Var.getTop();
                zcaVar.b = le8Var.getMeasuredWidth();
                zcaVar.c = le8Var.getMeasuredHeight();
            }
            zcaVar.setProgressToOpen(this.f);
            ada adaVar = this.F;
            if (adaVar.x0 && this.f != 1.0f) {
                adaVar.onTouchEvent(bm.S());
            }
            setVisibility(this.f == 0.0f ? 4 : 0);
            if (this.f != 1.0f) {
                adaVar.x0 = false;
            }
        }
    }
}
