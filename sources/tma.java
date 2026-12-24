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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class tma extends FrameLayout {
    public long H;
    public final oma I;
    public final ArrayList J;
    public final ArrayList K;
    public final ama L;
    public float M;
    public final qma a;
    public float b;
    public float c;
    public float d;
    public final rma e;
    public float f;
    public final nma h;
    public float n;
    public final lwb r;
    public final Drawable s;
    public float w;
    public boolean x;
    public int y;

    public tma(lwb lwbVar, Context context) {
        super(context);
        this.J = new ArrayList();
        this.K = new ArrayList();
        this.L = new ama();
        cb3 cb3Var = lwbVar.H;
        this.r = lwbVar;
        nma nmaVar = new nma(this, lwbVar, getContext());
        this.h = nmaVar;
        Drawable e = y50.e(context, R.drawable.sheet_shadow_round);
        this.s = e;
        n9c.x(this, e, l8c.b5, cb3Var, PorterDuff.Mode.MULTIPLY);
        rma rmaVar = new rma(this, context);
        this.e = rmaVar;
        oma omaVar = new oma(this, context);
        this.I = omaVar;
        omaVar.b(new kx(this, (byte) 4));
        qma qmaVar = new qma(this, lwbVar, context);
        this.a = qmaVar;
        omaVar.setAdapter(qmaVar);
        rmaVar.addView(omaVar, mgf.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        addView(nmaVar, mgf.c(-1.0f, -1));
        addView(rmaVar);
        setVisibility(4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getCurrentTopOffset() {
        float f = this.d;
        mma currentPage = getCurrentPage();
        return currentPage != null ? currentPage.getTopOffset() : f;
    }

    public final void b(int i, long j, ArrayList arrayList) {
        ArrayList arrayList2 = this.J;
        arrayList2.clear();
        this.H = j;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            TL_stories.StoryItem storyItem = (TL_stories.StoryItem) arrayList.get(i2);
            sma smaVar = new sma();
            smaVar.a = storyItem;
            arrayList2.add(smaVar);
        }
        ArrayList E = pq7.v1(this.r.h).j0.E(hwc.h(hwc.w0).e());
        if (E != null) {
            for (int i3 = 0; i3 < E.size(); i3++) {
                tpb tpbVar = (tpb) E.get(i3);
                sma smaVar2 = new sma();
                smaVar2.b = tpbVar;
                arrayList2.add(smaVar2);
            }
        }
        nma nmaVar = this.h;
        ArrayList arrayList3 = nmaVar.K;
        ArrayList arrayList4 = nmaVar.I;
        arrayList4.clear();
        arrayList4.addAll(arrayList2);
        nmaVar.d();
        if (nmaVar.getMeasuredHeight() > 0) {
            nmaVar.c(i, false, false);
        } else {
            nmaVar.x = i;
        }
        for (int i4 = 0; i4 < arrayList3.size(); i4++) {
            ((tla) arrayList3.get(i4)).a(((tla) arrayList3.get(i4)).b);
        }
        oma omaVar = this.I;
        omaVar.setAdapter(null);
        qma qmaVar = this.a;
        omaVar.setAdapter(qmaVar);
        qmaVar.g();
        omaVar.setCurrentItem(i);
    }

    public tla getCrossfadeToImage() {
        return this.h.getCenteredImageReciever();
    }

    public mma getCurrentPage() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.K;
            if (i >= arrayList.size()) {
                return null;
            }
            if (((Integer) ((mma) arrayList.get(i)).getTag()).intValue() == this.I.getCurrentItem()) {
                return (mma) arrayList.get(i);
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
            return ((sma) arrayList.get(closestPosition)).a;
        }
        return null;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3 = 0;
        int i4 = this.r.b ? cn.m : 0;
        int size = View.MeasureSpec.getSize(i2);
        nma nmaVar = this.h;
        ((FrameLayout.LayoutParams) nmaVar.getLayoutParams()).topMargin = i4;
        this.n = nmaVar.getFinalHeight();
        this.b = cn.M(20.0f) + i4;
        ((FrameLayout.LayoutParams) this.e.getLayoutParams()).topMargin = cn.m;
        float M = (((cn.M(20.0f) + i4) + this.n) + cn.M(24.0f)) - cn.m;
        this.d = M;
        this.c = size - M;
        while (true) {
            ArrayList arrayList = this.K;
            if (i3 >= arrayList.size()) {
                super.onMeasure(i, i2);
                return;
            } else {
                ((mma) arrayList.get(i3)).setListBottomPadding(this.d);
                i3++;
            }
        }
    }

    public void setKeyboardHeight(int i) {
        mma currentPage;
        boolean z = this.y >= cn.M(20.0f);
        boolean z2 = i >= cn.M(20.0f);
        if (z2 != z) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.M, z2 ? 1.0f : 0.0f);
            ofFloat.addUpdateListener(new mia(this, (byte) 5));
            ofFloat.setInterpolator(kb.w);
            ofFloat.setDuration(250L);
            ofFloat.start();
        }
        this.y = i;
        if (i <= 0 || (currentPage = getCurrentPage()) == null) {
            return;
        }
        currentPage.r.dispatchTouchEvent(cn.S());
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
            lwb lwbVar = this.r;
            jn8 w = lwbVar.w();
            iwb iwbVar = lwbVar.w0;
            nma nmaVar = this.h;
            if (f2 == 1.0f && this.f != 1.0f) {
                if (lwbVar.R0 != null) {
                    fi7 fi7Var = (fi7) lwbVar.R0.i.get(Utilities.j(nmaVar.getClosestPosition(), lwbVar.R0.i.size() - 1, 0));
                    long b = mpb.b(fi7Var);
                    ImageReceiver imageReceiver = iwbVar.c;
                    if (imageReceiver != null) {
                        imageReceiver.u0(true, true);
                        iwbVar.c = null;
                    }
                    bwb bwbVar = lwbVar.r0;
                    int i = fi7Var.l.id;
                    lwb lwbVar2 = bwbVar.R0;
                    int i2 = 0;
                    while (true) {
                        if (i2 >= bwbVar.B0.size()) {
                            break;
                        }
                        if (b == mpb.b(lwbVar2.R0.f(((Integer) ((ArrayList) bwbVar.B0.get(i2)).get(0)).intValue()))) {
                            int size = lwbVar2.U0 ? (bwbVar.B0.size() - 1) - i2 : i2;
                            int i3 = 0;
                            while (true) {
                                if (i3 >= ((ArrayList) bwbVar.B0.get(i2)).size()) {
                                    i3 = 0;
                                    break;
                                } else if (((Integer) ((ArrayList) bwbVar.B0.get(i2)).get(i3)).intValue() == i) {
                                    break;
                                } else {
                                    i3++;
                                }
                            }
                            if (bwbVar.getCurrentPeerView() == null || bwbVar.getCurrentItem() != size) {
                                bwbVar.x(size, false);
                                jn8 currentPeerView = bwbVar.getCurrentPeerView();
                                if (currentPeerView != null) {
                                    nqb nqbVar = (nqb) currentPeerView.getParent();
                                    nqbVar.a(true);
                                    ArrayList arrayList = bwbVar.B0;
                                    jn8 jn8Var = nqbVar.a;
                                    long j = nqbVar.b;
                                    if (arrayList != null) {
                                        ArrayList arrayList2 = nqbVar.c;
                                        jn8Var.f1 = j;
                                        jn8Var.d1 = arrayList2;
                                        jn8Var.Y(i3);
                                    } else {
                                        jn8Var.J0(i3, j);
                                    }
                                }
                            } else {
                                jn8 currentPeerView2 = bwbVar.getCurrentPeerView();
                                if (currentPeerView2.n1 != i3) {
                                    currentPeerView2.n1 = i3;
                                    currentPeerView2.W0(false);
                                }
                            }
                        } else {
                            i2++;
                        }
                    }
                } else if (w != null && w.n1 != (closestPosition = nmaVar.getClosestPosition())) {
                    w.n1 = closestPosition;
                    w.W0(false);
                }
                nmaVar.d.abortAnimation();
                ValueAnimator valueAnimator = nmaVar.Q;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    nmaVar.Q = null;
                }
                nmaVar.c(nmaVar.O, false, true);
            }
            if (w != null) {
                qm8 qm8Var = w.G0;
                nmaVar.a = qm8Var.getTop();
                nmaVar.b = qm8Var.getMeasuredWidth();
                nmaVar.c = qm8Var.getMeasuredHeight();
            }
            nmaVar.setProgressToOpen(this.f);
            oma omaVar = this.I;
            if (omaVar.A0 && this.f != 1.0f) {
                omaVar.onTouchEvent(cn.S());
            }
            setVisibility(this.f == 0.0f ? 4 : 0);
            if (this.f != 1.0f) {
                omaVar.A0 = false;
            }
        }
    }
}
