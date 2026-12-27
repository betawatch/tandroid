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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class lma extends FrameLayout {
    public long H;
    public final gma I;
    public final ArrayList J;
    public final ArrayList K;
    public final sla L;
    public float M;
    public final ima a;
    public float b;
    public float c;
    public float d;
    public final jma e;
    public float f;
    public final fma h;
    public float n;
    public final ewb r;
    public final Drawable s;
    public float w;
    public boolean x;
    public int y;

    public lma(ewb ewbVar, Context context) {
        super(context);
        this.J = new ArrayList();
        this.K = new ArrayList();
        this.L = new sla();
        ua3 ua3Var = ewbVar.H;
        this.r = ewbVar;
        fma fmaVar = new fma(this, ewbVar, getContext());
        this.h = fmaVar;
        Drawable e = w50.e(context, R.drawable.sheet_shadow_round);
        this.s = e;
        qsd.x(this, e, ord.b5, ua3Var, PorterDuff.Mode.MULTIPLY);
        jma jmaVar = new jma(this, context);
        this.e = jmaVar;
        gma gmaVar = new gma(this, context);
        this.I = gmaVar;
        gmaVar.b(new ix(this, (byte) 4));
        ima imaVar = new ima(this, ewbVar, context);
        this.a = imaVar;
        gmaVar.setAdapter(imaVar);
        jmaVar.addView(gmaVar, tzg.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        addView(fmaVar, tzg.c(-1.0f, -1));
        addView(jmaVar);
        setVisibility(4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getCurrentTopOffset() {
        float f = this.d;
        ema currentPage = getCurrentPage();
        return currentPage != null ? currentPage.getTopOffset() : f;
    }

    public final void b(int i, long j, ArrayList arrayList) {
        ArrayList arrayList2 = this.J;
        arrayList2.clear();
        this.H = j;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            TL_stories.StoryItem storyItem = (TL_stories.StoryItem) arrayList.get(i2);
            kma kmaVar = new kma();
            kmaVar.a = storyItem;
            arrayList2.add(kmaVar);
        }
        ArrayList E = kq7.w1(this.r.h).j0.E(mfe.h(mfe.w0).e());
        if (E != null) {
            for (int i3 = 0; i3 < E.size(); i3++) {
                mpb mpbVar = (mpb) E.get(i3);
                kma kmaVar2 = new kma();
                kmaVar2.b = mpbVar;
                arrayList2.add(kmaVar2);
            }
        }
        fma fmaVar = this.h;
        ArrayList arrayList3 = fmaVar.K;
        ArrayList arrayList4 = fmaVar.I;
        arrayList4.clear();
        arrayList4.addAll(arrayList2);
        fmaVar.d();
        if (fmaVar.getMeasuredHeight() > 0) {
            fmaVar.c(i, false, false);
        } else {
            fmaVar.x = i;
        }
        for (int i4 = 0; i4 < arrayList3.size(); i4++) {
            ((lla) arrayList3.get(i4)).a(((lla) arrayList3.get(i4)).b);
        }
        gma gmaVar = this.I;
        gmaVar.setAdapter(null);
        ima imaVar = this.a;
        gmaVar.setAdapter(imaVar);
        imaVar.g();
        gmaVar.setCurrentItem(i);
    }

    public lla getCrossfadeToImage() {
        return this.h.getCenteredImageReciever();
    }

    public ema getCurrentPage() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.K;
            if (i >= arrayList.size()) {
                return null;
            }
            if (((Integer) ((ema) arrayList.get(i)).getTag()).intValue() == this.I.getCurrentItem()) {
                return (ema) arrayList.get(i);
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
            return ((kma) arrayList.get(closestPosition)).a;
        }
        return null;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3 = 0;
        int i4 = this.r.b ? an.m : 0;
        int size = View.MeasureSpec.getSize(i2);
        fma fmaVar = this.h;
        ((FrameLayout.LayoutParams) fmaVar.getLayoutParams()).topMargin = i4;
        this.n = fmaVar.getFinalHeight();
        this.b = an.M(20.0f) + i4;
        ((FrameLayout.LayoutParams) this.e.getLayoutParams()).topMargin = an.m;
        float M = (((an.M(20.0f) + i4) + this.n) + an.M(24.0f)) - an.m;
        this.d = M;
        this.c = size - M;
        while (true) {
            ArrayList arrayList = this.K;
            if (i3 >= arrayList.size()) {
                super.onMeasure(i, i2);
                return;
            } else {
                ((ema) arrayList.get(i3)).setListBottomPadding(this.d);
                i3++;
            }
        }
    }

    public void setKeyboardHeight(int i) {
        ema currentPage;
        boolean z = this.y >= an.M(20.0f);
        boolean z2 = i >= an.M(20.0f);
        if (z2 != z) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.M, z2 ? 1.0f : 0.0f);
            ofFloat.addUpdateListener(new fga(this, (byte) 6));
            ofFloat.setInterpolator(kb.w);
            ofFloat.setDuration(250L);
            ofFloat.start();
        }
        this.y = i;
        if (i <= 0 || (currentPage = getCurrentPage()) == null) {
            return;
        }
        currentPage.r.dispatchTouchEvent(an.S());
        FrameLayout frameLayout = currentPage.c;
        if (frameLayout.getTranslationY() != 0.0f) {
            currentPage.d.B((int) frameLayout.getTranslationY(), 250L, kb.w);
        }
    }

    public void setOffset(float f) {
        int closestPosition;
        if (this.w != f) {
            this.w = f;
            this.e.setTranslationY(((-this.d) + getMeasuredHeight()) - this.w);
            float f2 = this.f;
            this.f = Utilities.i(f / this.c, 1.0f, 0.0f);
            ewb ewbVar = this.r;
            fn8 x = ewbVar.x();
            bwb bwbVar = ewbVar.w0;
            fma fmaVar = this.h;
            if (f2 == 1.0f && this.f != 1.0f) {
                if (ewbVar.R0 != null) {
                    vh7 vh7Var = (vh7) ewbVar.R0.i.get(Utilities.j(fmaVar.getClosestPosition(), ewbVar.R0.i.size() - 1, 0));
                    long b = fpb.b(vh7Var);
                    ImageReceiver imageReceiver = bwbVar.c;
                    if (imageReceiver != null) {
                        imageReceiver.u0(true, true);
                        bwbVar.c = null;
                    }
                    uvb uvbVar = ewbVar.r0;
                    int i = vh7Var.l.id;
                    ewb ewbVar2 = uvbVar.R0;
                    int i2 = 0;
                    while (true) {
                        if (i2 >= uvbVar.B0.size()) {
                            break;
                        }
                        if (b == fpb.b(ewbVar2.R0.f(((Integer) ((ArrayList) uvbVar.B0.get(i2)).get(0)).intValue()))) {
                            int size = ewbVar2.U0 ? (uvbVar.B0.size() - 1) - i2 : i2;
                            int i3 = 0;
                            while (true) {
                                if (i3 >= ((ArrayList) uvbVar.B0.get(i2)).size()) {
                                    i3 = 0;
                                    break;
                                } else if (((Integer) ((ArrayList) uvbVar.B0.get(i2)).get(i3)).intValue() == i) {
                                    break;
                                } else {
                                    i3++;
                                }
                            }
                            if (uvbVar.getCurrentPeerView() == null || uvbVar.getCurrentItem() != size) {
                                uvbVar.x(size, false);
                                fn8 currentPeerView = uvbVar.getCurrentPeerView();
                                if (currentPeerView != null) {
                                    gqb gqbVar = (gqb) currentPeerView.getParent();
                                    gqbVar.a(true);
                                    ArrayList arrayList = uvbVar.B0;
                                    fn8 fn8Var = gqbVar.a;
                                    long j = gqbVar.b;
                                    if (arrayList != null) {
                                        ArrayList arrayList2 = gqbVar.c;
                                        fn8Var.f1 = j;
                                        fn8Var.d1 = arrayList2;
                                        fn8Var.Y(i3);
                                    } else {
                                        fn8Var.J0(i3, j);
                                    }
                                }
                            } else {
                                fn8 currentPeerView2 = uvbVar.getCurrentPeerView();
                                if (currentPeerView2.n1 != i3) {
                                    currentPeerView2.n1 = i3;
                                    currentPeerView2.W0(false);
                                }
                            }
                        } else {
                            i2++;
                        }
                    }
                } else if (x != null && x.n1 != (closestPosition = fmaVar.getClosestPosition())) {
                    x.n1 = closestPosition;
                    x.W0(false);
                }
                fmaVar.d.abortAnimation();
                ValueAnimator valueAnimator = fmaVar.Q;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    fmaVar.Q = null;
                }
                fmaVar.c(fmaVar.O, false, true);
            }
            if (x != null) {
                mm8 mm8Var = x.G0;
                fmaVar.a = mm8Var.getTop();
                fmaVar.b = mm8Var.getMeasuredWidth();
                fmaVar.c = mm8Var.getMeasuredHeight();
            }
            fmaVar.setProgressToOpen(this.f);
            gma gmaVar = this.I;
            if (gmaVar.A0 && this.f != 1.0f) {
                gmaVar.onTouchEvent(an.S());
            }
            setVisibility(this.f == 0.0f ? 4 : 0);
            if (this.f != 1.0f) {
                gmaVar.A0 = false;
            }
        }
    }
}
