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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class bda extends FrameLayout {
    public long E;
    public final wca F;
    public final ArrayList G;
    public final ArrayList H;
    public final ica I;
    public float J;
    public final yca a;
    public float b;
    public float c;
    public float d;
    public final zca e;
    public float f;
    public final vca h;
    public float n;
    public final gmb r;
    public final Drawable s;
    public float w;
    public boolean x;
    public int y;

    public bda(gmb gmbVar, Context context) {
        super(context);
        this.G = new ArrayList();
        this.H = new ArrayList();
        this.I = new ica();
        s83 s83Var = gmbVar.E;
        this.r = gmbVar;
        vca vcaVar = new vca(this, gmbVar, getContext());
        this.h = vcaVar;
        Drawable e = o40.e(context, R.drawable.sheet_shadow_round);
        this.s = e;
        xyb.x(this, e, vxb.b5, s83Var, PorterDuff.Mode.MULTIPLY);
        zca zcaVar = new zca(this, context);
        this.e = zcaVar;
        wca wcaVar = new wca(this, context);
        this.F = wcaVar;
        wcaVar.b(new iw(this, (byte) 4));
        yca ycaVar = new yca(this, gmbVar, context);
        this.a = ycaVar;
        wcaVar.setAdapter(ycaVar);
        zcaVar.addView(wcaVar, x2f.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        addView(vcaVar, x2f.c(-1.0f, -1));
        addView(zcaVar);
        setVisibility(4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getCurrentTopOffset() {
        float f = this.d;
        uca currentPage = getCurrentPage();
        return currentPage != null ? currentPage.getTopOffset() : f;
    }

    public final void b(int i, long j, ArrayList arrayList) {
        ArrayList arrayList2 = this.G;
        arrayList2.clear();
        this.E = j;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            TL_stories.StoryItem storyItem = (TL_stories.StoryItem) arrayList.get(i2);
            ada adaVar = new ada();
            adaVar.a = storyItem;
            arrayList2.add(adaVar);
        }
        ArrayList E = ij7.s1(this.r.h).g0.E(wkc.h(wkc.t0).e());
        if (E != null) {
            for (int i3 = 0; i3 < E.size(); i3++) {
                xfb xfbVar = (xfb) E.get(i3);
                ada adaVar2 = new ada();
                adaVar2.b = xfbVar;
                arrayList2.add(adaVar2);
            }
        }
        vca vcaVar = this.h;
        ArrayList arrayList3 = vcaVar.H;
        ArrayList arrayList4 = vcaVar.F;
        arrayList4.clear();
        arrayList4.addAll(arrayList2);
        vcaVar.d();
        if (vcaVar.getMeasuredHeight() > 0) {
            vcaVar.c(i, false, false);
        } else {
            vcaVar.x = i;
        }
        for (int i4 = 0; i4 < arrayList3.size(); i4++) {
            ((bca) arrayList3.get(i4)).a(((bca) arrayList3.get(i4)).b);
        }
        wca wcaVar = this.F;
        wcaVar.setAdapter(null);
        yca ycaVar = this.a;
        wcaVar.setAdapter(ycaVar);
        ycaVar.g();
        wcaVar.setCurrentItem(i);
    }

    public bca getCrossfadeToImage() {
        return this.h.getCenteredImageReciever();
    }

    public uca getCurrentPage() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.H;
            if (i >= arrayList.size()) {
                return null;
            }
            if (((Integer) ((uca) arrayList.get(i)).getTag()).intValue() == this.F.getCurrentItem()) {
                return (uca) arrayList.get(i);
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
            return ((ada) arrayList.get(closestPosition)).a;
        }
        return null;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3 = 0;
        int i4 = this.r.b ? bm.m : 0;
        int size = View.MeasureSpec.getSize(i2);
        vca vcaVar = this.h;
        ((FrameLayout.LayoutParams) vcaVar.getLayoutParams()).topMargin = i4;
        this.n = vcaVar.getFinalHeight();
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
                ((uca) arrayList.get(i3)).setListBottomPadding(this.d);
                i3++;
            }
        }
    }

    public void setKeyboardHeight(int i) {
        uca currentPage;
        boolean z = this.y >= bm.M(20.0f);
        boolean z2 = i >= bm.M(20.0f);
        if (z2 != z) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.J, z2 ? 1.0f : 0.0f);
            ofFloat.addUpdateListener(new aaa(this, (byte) 3));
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
            gmb gmbVar = this.r;
            bf8 w = gmbVar.w();
            dmb dmbVar = gmbVar.t0;
            vca vcaVar = this.h;
            if (f2 == 1.0f && this.f != 1.0f) {
                if (gmbVar.O0 != null) {
                    xa7 xa7Var = (xa7) gmbVar.O0.i.get(Utilities.j(vcaVar.getClosestPosition(), gmbVar.O0.i.size() - 1, 0));
                    long b = rfb.b(xa7Var);
                    ImageReceiver imageReceiver = dmbVar.c;
                    if (imageReceiver != null) {
                        imageReceiver.v0(true, true);
                        dmbVar.c = null;
                    }
                    wlb wlbVar = gmbVar.o0;
                    int i = xa7Var.l.id;
                    gmb gmbVar2 = wlbVar.O0;
                    int i2 = 0;
                    while (true) {
                        if (i2 >= wlbVar.y0.size()) {
                            break;
                        }
                        if (b == rfb.b(gmbVar2.O0.f(((Integer) ((ArrayList) wlbVar.y0.get(i2)).get(0)).intValue()))) {
                            int size = gmbVar2.R0 ? (wlbVar.y0.size() - 1) - i2 : i2;
                            int i3 = 0;
                            while (true) {
                                if (i3 >= ((ArrayList) wlbVar.y0.get(i2)).size()) {
                                    i3 = 0;
                                    break;
                                } else if (((Integer) ((ArrayList) wlbVar.y0.get(i2)).get(i3)).intValue() == i) {
                                    break;
                                } else {
                                    i3++;
                                }
                            }
                            if (wlbVar.getCurrentPeerView() == null || wlbVar.getCurrentItem() != size) {
                                wlbVar.x(size, false);
                                bf8 currentPeerView = wlbVar.getCurrentPeerView();
                                if (currentPeerView != null) {
                                    rgb rgbVar = (rgb) currentPeerView.getParent();
                                    rgbVar.a(true);
                                    ArrayList arrayList = wlbVar.y0;
                                    bf8 bf8Var = rgbVar.a;
                                    long j = rgbVar.b;
                                    if (arrayList != null) {
                                        ArrayList arrayList2 = rgbVar.c;
                                        bf8Var.c1 = j;
                                        bf8Var.a1 = arrayList2;
                                        bf8Var.Y(i3);
                                    } else {
                                        bf8Var.J0(i3, j);
                                    }
                                }
                            } else {
                                bf8 currentPeerView2 = wlbVar.getCurrentPeerView();
                                if (currentPeerView2.k1 != i3) {
                                    currentPeerView2.k1 = i3;
                                    currentPeerView2.W0(false);
                                }
                            }
                        } else {
                            i2++;
                        }
                    }
                } else if (w != null && w.k1 != (closestPosition = vcaVar.getClosestPosition())) {
                    w.k1 = closestPosition;
                    w.W0(false);
                }
                vcaVar.d.abortAnimation();
                ValueAnimator valueAnimator = vcaVar.N;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    vcaVar.N = null;
                }
                vcaVar.c(vcaVar.L, false, true);
            }
            if (w != null) {
                he8 he8Var = w.D0;
                vcaVar.a = he8Var.getTop();
                vcaVar.b = he8Var.getMeasuredWidth();
                vcaVar.c = he8Var.getMeasuredHeight();
            }
            vcaVar.setProgressToOpen(this.f);
            wca wcaVar = this.F;
            if (wcaVar.x0 && this.f != 1.0f) {
                wcaVar.onTouchEvent(bm.S());
            }
            setVisibility(this.f == 0.0f ? 4 : 0);
            if (this.f != 1.0f) {
                wcaVar.x0 = false;
            }
        }
    }
}
