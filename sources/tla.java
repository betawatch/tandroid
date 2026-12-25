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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class tla extends FrameLayout {
    public long H;
    public final ola I;
    public final ArrayList J;
    public final ArrayList K;
    public final ala L;
    public float M;
    public final qla a;
    public float b;
    public float c;
    public float d;
    public final rla e;
    public float f;
    public final nla h;
    public float n;
    public final nvb r;
    public final Drawable s;
    public float w;
    public boolean x;
    public int y;

    public tla(nvb nvbVar, Context context) {
        super(context);
        this.J = new ArrayList();
        this.K = new ArrayList();
        this.L = new ala();
        ab3 ab3Var = nvbVar.H;
        this.r = nvbVar;
        nla nlaVar = new nla(this, nvbVar, getContext());
        this.h = nlaVar;
        Drawable e = y50.e(context, R.drawable.sheet_shadow_round);
        this.s = e;
        f8c.x(this, e, d7c.b5, ab3Var, PorterDuff.Mode.MULTIPLY);
        rla rlaVar = new rla(this, context);
        this.e = rlaVar;
        ola olaVar = new ola(this, context);
        this.I = olaVar;
        olaVar.b(new kx(this, (byte) 4));
        qla qlaVar = new qla(this, nvbVar, context);
        this.a = qlaVar;
        olaVar.setAdapter(qlaVar);
        rlaVar.addView(olaVar, eff.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        addView(nlaVar, eff.c(-1.0f, -1));
        addView(rlaVar);
        setVisibility(4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getCurrentTopOffset() {
        float f = this.d;
        mla currentPage = getCurrentPage();
        return currentPage != null ? currentPage.getTopOffset() : f;
    }

    public final void b(int i, long j, ArrayList arrayList) {
        ArrayList arrayList2 = this.J;
        arrayList2.clear();
        this.H = j;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            TL_stories.StoryItem storyItem = (TL_stories.StoryItem) arrayList.get(i2);
            sla slaVar = new sla();
            slaVar.a = storyItem;
            arrayList2.add(slaVar);
        }
        ArrayList E = cq7.w1(this.r.h).j0.E(yuc.h(yuc.w0).e());
        if (E != null) {
            for (int i3 = 0; i3 < E.size(); i3++) {
                tob tobVar = (tob) E.get(i3);
                sla slaVar2 = new sla();
                slaVar2.b = tobVar;
                arrayList2.add(slaVar2);
            }
        }
        nla nlaVar = this.h;
        ArrayList arrayList3 = nlaVar.K;
        ArrayList arrayList4 = nlaVar.I;
        arrayList4.clear();
        arrayList4.addAll(arrayList2);
        nlaVar.d();
        if (nlaVar.getMeasuredHeight() > 0) {
            nlaVar.c(i, false, false);
        } else {
            nlaVar.x = i;
        }
        for (int i4 = 0; i4 < arrayList3.size(); i4++) {
            ((ska) arrayList3.get(i4)).a(((ska) arrayList3.get(i4)).b);
        }
        ola olaVar = this.I;
        olaVar.setAdapter(null);
        qla qlaVar = this.a;
        olaVar.setAdapter(qlaVar);
        qlaVar.g();
        olaVar.setCurrentItem(i);
    }

    public ska getCrossfadeToImage() {
        return this.h.getCenteredImageReciever();
    }

    public mla getCurrentPage() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.K;
            if (i >= arrayList.size()) {
                return null;
            }
            if (((Integer) ((mla) arrayList.get(i)).getTag()).intValue() == this.I.getCurrentItem()) {
                return (mla) arrayList.get(i);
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
            return ((sla) arrayList.get(closestPosition)).a;
        }
        return null;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3 = 0;
        int i4 = this.r.b ? cn.m : 0;
        int size = View.MeasureSpec.getSize(i2);
        nla nlaVar = this.h;
        ((FrameLayout.LayoutParams) nlaVar.getLayoutParams()).topMargin = i4;
        this.n = nlaVar.getFinalHeight();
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
                ((mla) arrayList.get(i3)).setListBottomPadding(this.d);
                i3++;
            }
        }
    }

    public void setKeyboardHeight(int i) {
        mla currentPage;
        boolean z = this.y >= cn.M(20.0f);
        boolean z2 = i >= cn.M(20.0f);
        if (z2 != z) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.M, z2 ? 1.0f : 0.0f);
            ofFloat.addUpdateListener(new nfa(this, (byte) 6));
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
            nvb nvbVar = this.r;
            jm8 w = nvbVar.w();
            kvb kvbVar = nvbVar.w0;
            nla nlaVar = this.h;
            if (f2 == 1.0f && this.f != 1.0f) {
                if (nvbVar.R0 != null) {
                    qh7 qh7Var = (qh7) nvbVar.R0.i.get(Utilities.j(nlaVar.getClosestPosition(), nvbVar.R0.i.size() - 1, 0));
                    long b = nob.b(qh7Var);
                    ImageReceiver imageReceiver = kvbVar.c;
                    if (imageReceiver != null) {
                        imageReceiver.u0(true, true);
                        kvbVar.c = null;
                    }
                    dvb dvbVar = nvbVar.r0;
                    int i = qh7Var.l.id;
                    nvb nvbVar2 = dvbVar.R0;
                    int i2 = 0;
                    while (true) {
                        if (i2 >= dvbVar.B0.size()) {
                            break;
                        }
                        if (b == nob.b(nvbVar2.R0.f(((Integer) ((ArrayList) dvbVar.B0.get(i2)).get(0)).intValue()))) {
                            int size = nvbVar2.U0 ? (dvbVar.B0.size() - 1) - i2 : i2;
                            int i3 = 0;
                            while (true) {
                                if (i3 >= ((ArrayList) dvbVar.B0.get(i2)).size()) {
                                    i3 = 0;
                                    break;
                                } else if (((Integer) ((ArrayList) dvbVar.B0.get(i2)).get(i3)).intValue() == i) {
                                    break;
                                } else {
                                    i3++;
                                }
                            }
                            if (dvbVar.getCurrentPeerView() == null || dvbVar.getCurrentItem() != size) {
                                dvbVar.x(size, false);
                                jm8 currentPeerView = dvbVar.getCurrentPeerView();
                                if (currentPeerView != null) {
                                    opb opbVar = (opb) currentPeerView.getParent();
                                    opbVar.a(true);
                                    ArrayList arrayList = dvbVar.B0;
                                    jm8 jm8Var = opbVar.a;
                                    long j = opbVar.b;
                                    if (arrayList != null) {
                                        ArrayList arrayList2 = opbVar.c;
                                        jm8Var.f1 = j;
                                        jm8Var.d1 = arrayList2;
                                        jm8Var.Y(i3);
                                    } else {
                                        jm8Var.J0(i3, j);
                                    }
                                }
                            } else {
                                jm8 currentPeerView2 = dvbVar.getCurrentPeerView();
                                if (currentPeerView2.n1 != i3) {
                                    currentPeerView2.n1 = i3;
                                    currentPeerView2.W0(false);
                                }
                            }
                        } else {
                            i2++;
                        }
                    }
                } else if (w != null && w.n1 != (closestPosition = nlaVar.getClosestPosition())) {
                    w.n1 = closestPosition;
                    w.W0(false);
                }
                nlaVar.d.abortAnimation();
                ValueAnimator valueAnimator = nlaVar.Q;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    nlaVar.Q = null;
                }
                nlaVar.c(nlaVar.O, false, true);
            }
            if (w != null) {
                ql8 ql8Var = w.G0;
                nlaVar.a = ql8Var.getTop();
                nlaVar.b = ql8Var.getMeasuredWidth();
                nlaVar.c = ql8Var.getMeasuredHeight();
            }
            nlaVar.setProgressToOpen(this.f);
            ola olaVar = this.I;
            if (olaVar.A0 && this.f != 1.0f) {
                olaVar.onTouchEvent(cn.S());
            }
            setVisibility(this.f == 0.0f ? 4 : 0);
            if (this.f != 1.0f) {
                olaVar.A0 = false;
            }
        }
    }
}
