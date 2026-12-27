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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class lla extends FrameLayout {
    public long H;
    public final gla I;
    public final ArrayList J;
    public final ArrayList K;
    public final ska L;
    public float M;
    public final ila a;
    public float b;
    public float c;
    public float d;
    public final jla e;
    public float f;
    public final fla h;
    public float n;
    public final gvb r;
    public final Drawable s;
    public float w;
    public boolean x;
    public int y;

    public lla(gvb gvbVar, Context context) {
        super(context);
        this.J = new ArrayList();
        this.K = new ArrayList();
        this.L = new ska();
        ta3 ta3Var = gvbVar.H;
        this.r = gvbVar;
        fla flaVar = new fla(this, gvbVar, getContext());
        this.h = flaVar;
        Drawable e = w50.e(context, R.drawable.sheet_shadow_round);
        this.s = e;
        hrd.x(this, e, fqd.b5, ta3Var, PorterDuff.Mode.MULTIPLY);
        jla jlaVar = new jla(this, context);
        this.e = jlaVar;
        gla glaVar = new gla(this, context);
        this.I = glaVar;
        glaVar.b(new ix(this, (byte) 4));
        ila ilaVar = new ila(this, gvbVar, context);
        this.a = ilaVar;
        glaVar.setAdapter(ilaVar);
        jlaVar.addView(glaVar, hyg.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        addView(flaVar, hyg.c(-1.0f, -1));
        addView(jlaVar);
        setVisibility(4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getCurrentTopOffset() {
        float f = this.d;
        ela currentPage = getCurrentPage();
        return currentPage != null ? currentPage.getTopOffset() : f;
    }

    public final void b(int i, long j, ArrayList arrayList) {
        ArrayList arrayList2 = this.J;
        arrayList2.clear();
        this.H = j;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            TL_stories.StoryItem storyItem = (TL_stories.StoryItem) arrayList.get(i2);
            kla klaVar = new kla();
            klaVar.a = storyItem;
            arrayList2.add(klaVar);
        }
        ArrayList E = wp7.w1(this.r.h).j0.E(aee.h(aee.w0).e());
        if (E != null) {
            for (int i3 = 0; i3 < E.size(); i3++) {
                mob mobVar = (mob) E.get(i3);
                kla klaVar2 = new kla();
                klaVar2.b = mobVar;
                arrayList2.add(klaVar2);
            }
        }
        fla flaVar = this.h;
        ArrayList arrayList3 = flaVar.K;
        ArrayList arrayList4 = flaVar.I;
        arrayList4.clear();
        arrayList4.addAll(arrayList2);
        flaVar.d();
        if (flaVar.getMeasuredHeight() > 0) {
            flaVar.c(i, false, false);
        } else {
            flaVar.x = i;
        }
        for (int i4 = 0; i4 < arrayList3.size(); i4++) {
            ((lka) arrayList3.get(i4)).a(((lka) arrayList3.get(i4)).b);
        }
        gla glaVar = this.I;
        glaVar.setAdapter(null);
        ila ilaVar = this.a;
        glaVar.setAdapter(ilaVar);
        ilaVar.g();
        glaVar.setCurrentItem(i);
    }

    public lka getCrossfadeToImage() {
        return this.h.getCenteredImageReciever();
    }

    public ela getCurrentPage() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.K;
            if (i >= arrayList.size()) {
                return null;
            }
            if (((Integer) ((ela) arrayList.get(i)).getTag()).intValue() == this.I.getCurrentItem()) {
                return (ela) arrayList.get(i);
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
            return ((kla) arrayList.get(closestPosition)).a;
        }
        return null;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3 = 0;
        int i4 = this.r.b ? an.m : 0;
        int size = View.MeasureSpec.getSize(i2);
        fla flaVar = this.h;
        ((FrameLayout.LayoutParams) flaVar.getLayoutParams()).topMargin = i4;
        this.n = flaVar.getFinalHeight();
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
                ((ela) arrayList.get(i3)).setListBottomPadding(this.d);
                i3++;
            }
        }
    }

    public void setKeyboardHeight(int i) {
        ela currentPage;
        boolean z = this.y >= an.M(20.0f);
        boolean z2 = i >= an.M(20.0f);
        if (z2 != z) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.M, z2 ? 1.0f : 0.0f);
            ofFloat.addUpdateListener(new gfa(this, (byte) 6));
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
            gvb gvbVar = this.r;
            fm8 x = gvbVar.x();
            dvb dvbVar = gvbVar.w0;
            fla flaVar = this.h;
            if (f2 == 1.0f && this.f != 1.0f) {
                if (gvbVar.R0 != null) {
                    hh7 hh7Var = (hh7) gvbVar.R0.i.get(Utilities.j(flaVar.getClosestPosition(), gvbVar.R0.i.size() - 1, 0));
                    long b = gob.b(hh7Var);
                    ImageReceiver imageReceiver = dvbVar.c;
                    if (imageReceiver != null) {
                        imageReceiver.u0(true, true);
                        dvbVar.c = null;
                    }
                    wub wubVar = gvbVar.r0;
                    int i = hh7Var.l.id;
                    gvb gvbVar2 = wubVar.R0;
                    int i2 = 0;
                    while (true) {
                        if (i2 >= wubVar.B0.size()) {
                            break;
                        }
                        if (b == gob.b(gvbVar2.R0.f(((Integer) ((ArrayList) wubVar.B0.get(i2)).get(0)).intValue()))) {
                            int size = gvbVar2.U0 ? (wubVar.B0.size() - 1) - i2 : i2;
                            int i3 = 0;
                            while (true) {
                                if (i3 >= ((ArrayList) wubVar.B0.get(i2)).size()) {
                                    i3 = 0;
                                    break;
                                } else if (((Integer) ((ArrayList) wubVar.B0.get(i2)).get(i3)).intValue() == i) {
                                    break;
                                } else {
                                    i3++;
                                }
                            }
                            if (wubVar.getCurrentPeerView() == null || wubVar.getCurrentItem() != size) {
                                wubVar.x(size, false);
                                fm8 currentPeerView = wubVar.getCurrentPeerView();
                                if (currentPeerView != null) {
                                    hpb hpbVar = (hpb) currentPeerView.getParent();
                                    hpbVar.a(true);
                                    ArrayList arrayList = wubVar.B0;
                                    fm8 fm8Var = hpbVar.a;
                                    long j = hpbVar.b;
                                    if (arrayList != null) {
                                        ArrayList arrayList2 = hpbVar.c;
                                        fm8Var.f1 = j;
                                        fm8Var.d1 = arrayList2;
                                        fm8Var.Y(i3);
                                    } else {
                                        fm8Var.J0(i3, j);
                                    }
                                }
                            } else {
                                fm8 currentPeerView2 = wubVar.getCurrentPeerView();
                                if (currentPeerView2.n1 != i3) {
                                    currentPeerView2.n1 = i3;
                                    currentPeerView2.W0(false);
                                }
                            }
                        } else {
                            i2++;
                        }
                    }
                } else if (x != null && x.n1 != (closestPosition = flaVar.getClosestPosition())) {
                    x.n1 = closestPosition;
                    x.W0(false);
                }
                flaVar.d.abortAnimation();
                ValueAnimator valueAnimator = flaVar.Q;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    flaVar.Q = null;
                }
                flaVar.c(flaVar.O, false, true);
            }
            if (x != null) {
                ml8 ml8Var = x.G0;
                flaVar.a = ml8Var.getTop();
                flaVar.b = ml8Var.getMeasuredWidth();
                flaVar.c = ml8Var.getMeasuredHeight();
            }
            flaVar.setProgressToOpen(this.f);
            gla glaVar = this.I;
            if (glaVar.A0 && this.f != 1.0f) {
                glaVar.onTouchEvent(an.S());
            }
            setVisibility(this.f == 0.0f ? 4 : 0);
            if (this.f != 1.0f) {
                glaVar.A0 = false;
            }
        }
    }
}
