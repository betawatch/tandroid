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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class eda extends FrameLayout {
    public long E;
    public final zca F;
    public final ArrayList G;
    public final ArrayList H;
    public final lca I;
    public float J;
    public final bda a;
    public float b;
    public float c;
    public float d;
    public final cda e;
    public float f;
    public final yca h;
    public float n;
    public final nmb r;
    public final Drawable s;
    public float w;
    public boolean x;
    public int y;

    public eda(nmb nmbVar, Context context) {
        super(context);
        this.G = new ArrayList();
        this.H = new ArrayList();
        this.I = new lca();
        s83 s83Var = nmbVar.E;
        this.r = nmbVar;
        yca ycaVar = new yca(this, nmbVar, getContext());
        this.h = ycaVar;
        Drawable e = o40.e(context, R.drawable.sheet_shadow_round);
        this.s = e;
        ezb.x(this, e, cyb.b5, s83Var, PorterDuff.Mode.MULTIPLY);
        cda cdaVar = new cda(this, context);
        this.e = cdaVar;
        zca zcaVar = new zca(this, context);
        this.F = zcaVar;
        zcaVar.b(new iw(this, (byte) 4));
        bda bdaVar = new bda(this, nmbVar, context);
        this.a = bdaVar;
        zcaVar.setAdapter(bdaVar);
        cdaVar.addView(zcaVar, h3f.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        addView(ycaVar, h3f.c(-1.0f, -1));
        addView(cdaVar);
        setVisibility(4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getCurrentTopOffset() {
        float f = this.d;
        xca currentPage = getCurrentPage();
        return currentPage != null ? currentPage.getTopOffset() : f;
    }

    public final void b(int i, long j, ArrayList arrayList) {
        ArrayList arrayList2 = this.G;
        arrayList2.clear();
        this.E = j;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            TL_stories.StoryItem storyItem = (TL_stories.StoryItem) arrayList.get(i2);
            dda ddaVar = new dda();
            ddaVar.a = storyItem;
            arrayList2.add(ddaVar);
        }
        ArrayList E = lj7.s1(this.r.h).g0.E(dlc.h(dlc.t0).e());
        if (E != null) {
            for (int i3 = 0; i3 < E.size(); i3++) {
                agb agbVar = (agb) E.get(i3);
                dda ddaVar2 = new dda();
                ddaVar2.b = agbVar;
                arrayList2.add(ddaVar2);
            }
        }
        yca ycaVar = this.h;
        ArrayList arrayList3 = ycaVar.H;
        ArrayList arrayList4 = ycaVar.F;
        arrayList4.clear();
        arrayList4.addAll(arrayList2);
        ycaVar.d();
        if (ycaVar.getMeasuredHeight() > 0) {
            ycaVar.c(i, false, false);
        } else {
            ycaVar.x = i;
        }
        for (int i4 = 0; i4 < arrayList3.size(); i4++) {
            ((eca) arrayList3.get(i4)).a(((eca) arrayList3.get(i4)).b);
        }
        zca zcaVar = this.F;
        zcaVar.setAdapter(null);
        bda bdaVar = this.a;
        zcaVar.setAdapter(bdaVar);
        bdaVar.g();
        zcaVar.setCurrentItem(i);
    }

    public eca getCrossfadeToImage() {
        return this.h.getCenteredImageReciever();
    }

    public xca getCurrentPage() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.H;
            if (i >= arrayList.size()) {
                return null;
            }
            if (((Integer) ((xca) arrayList.get(i)).getTag()).intValue() == this.F.getCurrentItem()) {
                return (xca) arrayList.get(i);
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
            return ((dda) arrayList.get(closestPosition)).a;
        }
        return null;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3 = 0;
        int i4 = this.r.b ? bm.m : 0;
        int size = View.MeasureSpec.getSize(i2);
        yca ycaVar = this.h;
        ((FrameLayout.LayoutParams) ycaVar.getLayoutParams()).topMargin = i4;
        this.n = ycaVar.getFinalHeight();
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
                ((xca) arrayList.get(i3)).setListBottomPadding(this.d);
                i3++;
            }
        }
    }

    public void setKeyboardHeight(int i) {
        xca currentPage;
        boolean z = this.y >= bm.M(20.0f);
        boolean z2 = i >= bm.M(20.0f);
        if (z2 != z) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.J, z2 ? 1.0f : 0.0f);
            ofFloat.addUpdateListener(new daa(this, (byte) 3));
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
            nmb nmbVar = this.r;
            ef8 w = nmbVar.w();
            kmb kmbVar = nmbVar.t0;
            yca ycaVar = this.h;
            if (f2 == 1.0f && this.f != 1.0f) {
                if (nmbVar.O0 != null) {
                    ab7 ab7Var = (ab7) nmbVar.O0.i.get(Utilities.j(ycaVar.getClosestPosition(), nmbVar.O0.i.size() - 1, 0));
                    long b = ufb.b(ab7Var);
                    ImageReceiver imageReceiver = kmbVar.c;
                    if (imageReceiver != null) {
                        imageReceiver.v0(true, true);
                        kmbVar.c = null;
                    }
                    dmb dmbVar = nmbVar.o0;
                    int i = ab7Var.l.id;
                    nmb nmbVar2 = dmbVar.O0;
                    int i2 = 0;
                    while (true) {
                        if (i2 >= dmbVar.y0.size()) {
                            break;
                        }
                        if (b == ufb.b(nmbVar2.O0.f(((Integer) ((ArrayList) dmbVar.y0.get(i2)).get(0)).intValue()))) {
                            int size = nmbVar2.R0 ? (dmbVar.y0.size() - 1) - i2 : i2;
                            int i3 = 0;
                            while (true) {
                                if (i3 >= ((ArrayList) dmbVar.y0.get(i2)).size()) {
                                    i3 = 0;
                                    break;
                                } else if (((Integer) ((ArrayList) dmbVar.y0.get(i2)).get(i3)).intValue() == i) {
                                    break;
                                } else {
                                    i3++;
                                }
                            }
                            if (dmbVar.getCurrentPeerView() == null || dmbVar.getCurrentItem() != size) {
                                dmbVar.x(size, false);
                                ef8 currentPeerView = dmbVar.getCurrentPeerView();
                                if (currentPeerView != null) {
                                    ugb ugbVar = (ugb) currentPeerView.getParent();
                                    ugbVar.a(true);
                                    ArrayList arrayList = dmbVar.y0;
                                    ef8 ef8Var = ugbVar.a;
                                    long j = ugbVar.b;
                                    if (arrayList != null) {
                                        ArrayList arrayList2 = ugbVar.c;
                                        ef8Var.c1 = j;
                                        ef8Var.a1 = arrayList2;
                                        ef8Var.Y(i3);
                                    } else {
                                        ef8Var.J0(i3, j);
                                    }
                                }
                            } else {
                                ef8 currentPeerView2 = dmbVar.getCurrentPeerView();
                                if (currentPeerView2.k1 != i3) {
                                    currentPeerView2.k1 = i3;
                                    currentPeerView2.W0(false);
                                }
                            }
                        } else {
                            i2++;
                        }
                    }
                } else if (w != null && w.k1 != (closestPosition = ycaVar.getClosestPosition())) {
                    w.k1 = closestPosition;
                    w.W0(false);
                }
                ycaVar.d.abortAnimation();
                ValueAnimator valueAnimator = ycaVar.N;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    ycaVar.N = null;
                }
                ycaVar.c(ycaVar.L, false, true);
            }
            if (w != null) {
                ke8 ke8Var = w.D0;
                ycaVar.a = ke8Var.getTop();
                ycaVar.b = ke8Var.getMeasuredWidth();
                ycaVar.c = ke8Var.getMeasuredHeight();
            }
            ycaVar.setProgressToOpen(this.f);
            zca zcaVar = this.F;
            if (zcaVar.x0 && this.f != 1.0f) {
                zcaVar.onTouchEvent(bm.S());
            }
            setVisibility(this.f == 0.0f ? 4 : 0);
            if (this.f != 1.0f) {
                zcaVar.x0 = false;
            }
        }
    }
}
