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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class bla extends FrameLayout {
    public long H;
    public final wka I;
    public final ArrayList J;
    public final ArrayList K;
    public final ika L;
    public float M;
    public final yka a;
    public float b;
    public float c;
    public float d;
    public final zka e;
    public float f;
    public final vka h;
    public float n;
    public final kub r;
    public final Drawable s;
    public float w;
    public boolean x;
    public int y;

    public bla(kub kubVar, Context context) {
        super(context);
        this.J = new ArrayList();
        this.K = new ArrayList();
        this.L = new ika();
        y93 y93Var = kubVar.H;
        this.r = kubVar;
        vka vkaVar = new vka(this, kubVar, getContext());
        this.h = vkaVar;
        Drawable e = y40.e(context, R.drawable.sheet_shadow_round);
        this.s = e;
        m7c.x(this, e, j6c.b5, y93Var, PorterDuff.Mode.MULTIPLY);
        zka zkaVar = new zka(this, context);
        this.e = zkaVar;
        wka wkaVar = new wka(this, context);
        this.I = wkaVar;
        wkaVar.b(new kw(this, (byte) 4));
        yka ykaVar = new yka(this, kubVar, context);
        this.a = ykaVar;
        wkaVar.setAdapter(ykaVar);
        zkaVar.addView(wkaVar, zdf.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        addView(vkaVar, zdf.c(-1.0f, -1));
        addView(zkaVar);
        setVisibility(4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getCurrentTopOffset() {
        float f = this.d;
        uka currentPage = getCurrentPage();
        return currentPage != null ? currentPage.getTopOffset() : f;
    }

    public final void b(int i, long j, ArrayList arrayList) {
        ArrayList arrayList2 = this.J;
        arrayList2.clear();
        this.H = j;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            TL_stories.StoryItem storyItem = (TL_stories.StoryItem) arrayList.get(i2);
            ala alaVar = new ala();
            alaVar.a = storyItem;
            arrayList2.add(alaVar);
        }
        ArrayList E = ep7.s1(this.r.h).j0.E(ztc.h(ztc.w0).e());
        if (E != null) {
            for (int i3 = 0; i3 < E.size(); i3++) {
                unb unbVar = (unb) E.get(i3);
                ala alaVar2 = new ala();
                alaVar2.b = unbVar;
                arrayList2.add(alaVar2);
            }
        }
        vka vkaVar = this.h;
        ArrayList arrayList3 = vkaVar.K;
        ArrayList arrayList4 = vkaVar.I;
        arrayList4.clear();
        arrayList4.addAll(arrayList2);
        vkaVar.d();
        if (vkaVar.getMeasuredHeight() > 0) {
            vkaVar.c(i, false, false);
        } else {
            vkaVar.x = i;
        }
        for (int i4 = 0; i4 < arrayList3.size(); i4++) {
            ((aka) arrayList3.get(i4)).a(((aka) arrayList3.get(i4)).b);
        }
        wka wkaVar = this.I;
        wkaVar.setAdapter(null);
        yka ykaVar = this.a;
        wkaVar.setAdapter(ykaVar);
        ykaVar.g();
        wkaVar.setCurrentItem(i);
    }

    public aka getCrossfadeToImage() {
        return this.h.getCenteredImageReciever();
    }

    public uka getCurrentPage() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.K;
            if (i >= arrayList.size()) {
                return null;
            }
            if (((Integer) ((uka) arrayList.get(i)).getTag()).intValue() == this.I.getCurrentItem()) {
                return (uka) arrayList.get(i);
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
            return ((ala) arrayList.get(closestPosition)).a;
        }
        return null;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3 = 0;
        int i4 = this.r.b ? cm.m : 0;
        int size = View.MeasureSpec.getSize(i2);
        vka vkaVar = this.h;
        ((FrameLayout.LayoutParams) vkaVar.getLayoutParams()).topMargin = i4;
        this.n = vkaVar.getFinalHeight();
        this.b = cm.M(20.0f) + i4;
        ((FrameLayout.LayoutParams) this.e.getLayoutParams()).topMargin = cm.m;
        float M = (((cm.M(20.0f) + i4) + this.n) + cm.M(24.0f)) - cm.m;
        this.d = M;
        this.c = size - M;
        while (true) {
            ArrayList arrayList = this.K;
            if (i3 >= arrayList.size()) {
                super.onMeasure(i, i2);
                return;
            } else {
                ((uka) arrayList.get(i3)).setListBottomPadding(this.d);
                i3++;
            }
        }
    }

    public void setKeyboardHeight(int i) {
        uka currentPage;
        boolean z = this.y >= cm.M(20.0f);
        boolean z2 = i >= cm.M(20.0f);
        if (z2 != z) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.M, z2 ? 1.0f : 0.0f);
            ofFloat.addUpdateListener(new vha(this, (byte) 4));
            ofFloat.setInterpolator(kb.w);
            ofFloat.setDuration(250L);
            ofFloat.start();
        }
        this.y = i;
        if (i <= 0 || (currentPage = getCurrentPage()) == null) {
            return;
        }
        currentPage.r.dispatchTouchEvent(cm.S());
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
            kub kubVar = this.r;
            xl8 x = kubVar.x();
            hub hubVar = kubVar.w0;
            vka vkaVar = this.h;
            if (f2 == 1.0f && this.f != 1.0f) {
                if (kubVar.R0 != null) {
                    ug7 ug7Var = (ug7) kubVar.R0.i.get(Utilities.j(vkaVar.getClosestPosition(), kubVar.R0.i.size() - 1, 0));
                    long b = onb.b(ug7Var);
                    ImageReceiver imageReceiver = hubVar.c;
                    if (imageReceiver != null) {
                        imageReceiver.u0(true, true);
                        hubVar.c = null;
                    }
                    aub aubVar = kubVar.r0;
                    int i = ug7Var.l.id;
                    kub kubVar2 = aubVar.R0;
                    int i2 = 0;
                    while (true) {
                        if (i2 >= aubVar.B0.size()) {
                            break;
                        }
                        if (b == onb.b(kubVar2.R0.f(((Integer) ((ArrayList) aubVar.B0.get(i2)).get(0)).intValue()))) {
                            int size = kubVar2.U0 ? (aubVar.B0.size() - 1) - i2 : i2;
                            int i3 = 0;
                            while (true) {
                                if (i3 >= ((ArrayList) aubVar.B0.get(i2)).size()) {
                                    i3 = 0;
                                    break;
                                } else if (((Integer) ((ArrayList) aubVar.B0.get(i2)).get(i3)).intValue() == i) {
                                    break;
                                } else {
                                    i3++;
                                }
                            }
                            if (aubVar.getCurrentPeerView() == null || aubVar.getCurrentItem() != size) {
                                aubVar.x(size, false);
                                xl8 currentPeerView = aubVar.getCurrentPeerView();
                                if (currentPeerView != null) {
                                    pob pobVar = (pob) currentPeerView.getParent();
                                    pobVar.a(true);
                                    ArrayList arrayList = aubVar.B0;
                                    xl8 xl8Var = pobVar.a;
                                    long j = pobVar.b;
                                    if (arrayList != null) {
                                        ArrayList arrayList2 = pobVar.c;
                                        xl8Var.f1 = j;
                                        xl8Var.d1 = arrayList2;
                                        xl8Var.Y(i3);
                                    } else {
                                        xl8Var.J0(i3, j);
                                    }
                                }
                            } else {
                                xl8 currentPeerView2 = aubVar.getCurrentPeerView();
                                if (currentPeerView2.n1 != i3) {
                                    currentPeerView2.n1 = i3;
                                    currentPeerView2.W0(false);
                                }
                            }
                        } else {
                            i2++;
                        }
                    }
                } else if (x != null && x.n1 != (closestPosition = vkaVar.getClosestPosition())) {
                    x.n1 = closestPosition;
                    x.W0(false);
                }
                vkaVar.d.abortAnimation();
                ValueAnimator valueAnimator = vkaVar.Q;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    vkaVar.Q = null;
                }
                vkaVar.c(vkaVar.O, false, true);
            }
            if (x != null) {
                el8 el8Var = x.G0;
                vkaVar.a = el8Var.getTop();
                vkaVar.b = el8Var.getMeasuredWidth();
                vkaVar.c = el8Var.getMeasuredHeight();
            }
            vkaVar.setProgressToOpen(this.f);
            wka wkaVar = this.I;
            if (wkaVar.A0 && this.f != 1.0f) {
                wkaVar.onTouchEvent(cm.S());
            }
            setVisibility(this.f == 0.0f ? 4 : 0);
            if (this.f != 1.0f) {
                wkaVar.A0 = false;
            }
        }
    }
}
