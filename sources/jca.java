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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class jca extends FrameLayout {
    public long H;
    public final eca I;
    public final ArrayList J;
    public final ArrayList K;
    public final qba L;
    public float M;
    public final gca a;
    public float b;
    public float c;
    public float d;
    public final hca e;
    public float f;
    public final dca h;
    public float n;
    public final qkb r;
    public final Drawable s;
    public float w;
    public boolean x;
    public int y;

    public jca(qkb qkbVar, Context context) {
        super(context);
        this.J = new ArrayList();
        this.K = new ArrayList();
        this.L = new qba();
        x73 x73Var = qkbVar.H;
        this.r = qkbVar;
        dca dcaVar = new dca(this, qkbVar, getContext());
        this.h = dcaVar;
        Drawable e = h50.e(context, R.drawable.sheet_shadow_round);
        this.s = e;
        cke.x(this, e, aje.b5, x73Var, PorterDuff.Mode.MULTIPLY);
        hca hcaVar = new hca(this, context);
        this.e = hcaVar;
        eca ecaVar = new eca(this, context);
        this.I = ecaVar;
        ecaVar.b(new uw(this, (byte) 6));
        gca gcaVar = new gca(this, qkbVar, context);
        this.a = gcaVar;
        ecaVar.setAdapter(gcaVar);
        hcaVar.addView(ecaVar, nqh.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        addView(dcaVar, nqh.c(-1.0f, -1));
        addView(hcaVar);
        setVisibility(4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getCurrentTopOffset() {
        float f = this.d;
        cca currentPage = getCurrentPage();
        return currentPage != null ? currentPage.getTopOffset() : f;
    }

    public final void b(int i, long j, ArrayList arrayList) {
        ArrayList arrayList2 = this.J;
        arrayList2.clear();
        this.H = j;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            TL_stories.StoryItem storyItem = (TL_stories.StoryItem) arrayList.get(i2);
            ica icaVar = new ica();
            icaVar.a = storyItem;
            arrayList2.add(icaVar);
        }
        ArrayList E = gj7.w1(this.r.h).j0.E(b6f.h(b6f.w0).e());
        if (E != null) {
            for (int i3 = 0; i3 < E.size(); i3++) {
                ceb cebVar = (ceb) E.get(i3);
                ica icaVar2 = new ica();
                icaVar2.b = cebVar;
                arrayList2.add(icaVar2);
            }
        }
        dca dcaVar = this.h;
        ArrayList arrayList3 = dcaVar.K;
        ArrayList arrayList4 = dcaVar.I;
        arrayList4.clear();
        arrayList4.addAll(arrayList2);
        dcaVar.d();
        if (dcaVar.getMeasuredHeight() > 0) {
            dcaVar.c(i, false, false);
        } else {
            dcaVar.x = i;
        }
        for (int i4 = 0; i4 < arrayList3.size(); i4++) {
            ((jba) arrayList3.get(i4)).a(((jba) arrayList3.get(i4)).b);
        }
        eca ecaVar = this.I;
        ecaVar.setAdapter(null);
        gca gcaVar = this.a;
        ecaVar.setAdapter(gcaVar);
        gcaVar.g();
        ecaVar.setCurrentItem(i);
    }

    public jba getCrossfadeToImage() {
        return this.h.getCenteredImageReciever();
    }

    public cca getCurrentPage() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.K;
            if (i >= arrayList.size()) {
                return null;
            }
            if (((Integer) ((cca) arrayList.get(i)).getTag()).intValue() == this.I.getCurrentItem()) {
                return (cca) arrayList.get(i);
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
            return ((ica) arrayList.get(closestPosition)).a;
        }
        return null;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3 = 0;
        int i4 = this.r.b ? nm.m : 0;
        int size = View.MeasureSpec.getSize(i2);
        dca dcaVar = this.h;
        ((FrameLayout.LayoutParams) dcaVar.getLayoutParams()).topMargin = i4;
        this.n = dcaVar.getFinalHeight();
        this.b = nm.M(20.0f) + i4;
        ((FrameLayout.LayoutParams) this.e.getLayoutParams()).topMargin = nm.m;
        float M = (((nm.M(20.0f) + i4) + this.n) + nm.M(24.0f)) - nm.m;
        this.d = M;
        this.c = size - M;
        while (true) {
            ArrayList arrayList = this.K;
            if (i3 >= arrayList.size()) {
                super.onMeasure(i, i2);
                return;
            } else {
                ((cca) arrayList.get(i3)).setListBottomPadding(this.d);
                i3++;
            }
        }
    }

    public void setKeyboardHeight(int i) {
        cca currentPage;
        boolean z = this.y >= nm.M(20.0f);
        boolean z2 = i >= nm.M(20.0f);
        if (z2 != z) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.M, z2 ? 1.0f : 0.0f);
            ofFloat.addUpdateListener(new k6a(this, (byte) 6));
            ofFloat.setInterpolator(ib.w);
            ofFloat.setDuration(250L);
            ofFloat.start();
        }
        this.y = i;
        if (i <= 0 || (currentPage = getCurrentPage()) == null) {
            return;
        }
        currentPage.r.dispatchTouchEvent(nm.S());
        FrameLayout frameLayout = currentPage.c;
        if (frameLayout.getTranslationY() != 0.0f) {
            currentPage.d.A((int) frameLayout.getTranslationY(), 250L, ib.w);
        }
    }

    public void setOffset(float f) {
        int closestPosition;
        if (this.w != f) {
            this.w = f;
            this.e.setTranslationY(((-this.d) + getMeasuredHeight()) - this.w);
            float f2 = this.f;
            this.f = Utilities.i(f / this.c, 1.0f, 0.0f);
            qkb qkbVar = this.r;
            bf8 x = qkbVar.x();
            nkb nkbVar = qkbVar.w0;
            dca dcaVar = this.h;
            if (f2 == 1.0f && this.f != 1.0f) {
                if (qkbVar.R0 != null) {
                    xa7 xa7Var = (xa7) qkbVar.R0.i.get(Utilities.j(dcaVar.getClosestPosition(), qkbVar.R0.i.size() - 1, 0));
                    long b = wdb.b(xa7Var);
                    ImageReceiver imageReceiver = nkbVar.c;
                    if (imageReceiver != null) {
                        imageReceiver.t0(true, true);
                        nkbVar.c = null;
                    }
                    gkb gkbVar = qkbVar.r0;
                    int i = xa7Var.l.id;
                    qkb qkbVar2 = gkbVar.R0;
                    int i2 = 0;
                    while (true) {
                        if (i2 >= gkbVar.B0.size()) {
                            break;
                        }
                        if (b == wdb.b(qkbVar2.R0.f(((Integer) ((ArrayList) gkbVar.B0.get(i2)).get(0)).intValue()))) {
                            int size = qkbVar2.U0 ? (gkbVar.B0.size() - 1) - i2 : i2;
                            int i3 = 0;
                            while (true) {
                                if (i3 >= ((ArrayList) gkbVar.B0.get(i2)).size()) {
                                    i3 = 0;
                                    break;
                                } else if (((Integer) ((ArrayList) gkbVar.B0.get(i2)).get(i3)).intValue() == i) {
                                    break;
                                } else {
                                    i3++;
                                }
                            }
                            if (gkbVar.getCurrentPeerView() == null || gkbVar.getCurrentItem() != size) {
                                gkbVar.x(size, false);
                                bf8 currentPeerView = gkbVar.getCurrentPeerView();
                                if (currentPeerView != null) {
                                    web webVar = (web) currentPeerView.getParent();
                                    webVar.a(true);
                                    ArrayList arrayList = gkbVar.B0;
                                    bf8 bf8Var = webVar.a;
                                    long j = webVar.b;
                                    if (arrayList != null) {
                                        ArrayList arrayList2 = webVar.c;
                                        bf8Var.f1 = j;
                                        bf8Var.d1 = arrayList2;
                                        bf8Var.Y(i3);
                                    } else {
                                        bf8Var.J0(i3, j);
                                    }
                                }
                            } else {
                                bf8 currentPeerView2 = gkbVar.getCurrentPeerView();
                                if (currentPeerView2.n1 != i3) {
                                    currentPeerView2.n1 = i3;
                                    currentPeerView2.W0(false);
                                }
                            }
                        } else {
                            i2++;
                        }
                    }
                } else if (x != null && x.n1 != (closestPosition = dcaVar.getClosestPosition())) {
                    x.n1 = closestPosition;
                    x.W0(false);
                }
                dcaVar.d.abortAnimation();
                ValueAnimator valueAnimator = dcaVar.Q;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    dcaVar.Q = null;
                }
                dcaVar.c(dcaVar.O, false, true);
            }
            if (x != null) {
                ie8 ie8Var = x.G0;
                dcaVar.a = ie8Var.getTop();
                dcaVar.b = ie8Var.getMeasuredWidth();
                dcaVar.c = ie8Var.getMeasuredHeight();
            }
            dcaVar.setProgressToOpen(this.f);
            eca ecaVar = this.I;
            if (ecaVar.A0 && this.f != 1.0f) {
                ecaVar.onTouchEvent(nm.S());
            }
            setVisibility(this.f == 0.0f ? 4 : 0);
            if (this.f != 1.0f) {
                ecaVar.A0 = false;
            }
        }
    }
}
