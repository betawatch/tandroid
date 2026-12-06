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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class kba extends FrameLayout {
    public long E;
    public final fba F;
    public final ArrayList G;
    public final ArrayList H;
    public final qaa I;
    public float J;
    public final hba a;
    public float b;
    public float c;
    public float d;
    public final iba e;
    public float f;
    public final eba h;
    public float n;
    public final dkb r;
    public final Drawable s;
    public float w;
    public boolean x;
    public int y;

    public kba(dkb dkbVar, Context context) {
        super(context);
        this.G = new ArrayList();
        this.H = new ArrayList();
        this.I = new qaa();
        b83 b83Var = dkbVar.E;
        this.r = dkbVar;
        eba ebaVar = new eba(this, dkbVar, getContext());
        this.h = ebaVar;
        Drawable e = f10.e(context, R.drawable.sheet_shadow_round);
        this.s = e;
        qwb.x(this, e, svb.h5, b83Var, PorterDuff.Mode.MULTIPLY);
        iba ibaVar = new iba(this, context);
        this.e = ibaVar;
        fba fbaVar = new fba(this, context);
        this.F = fbaVar;
        fbaVar.b(new dw(this, (byte) 4));
        hba hbaVar = new hba(this, dkbVar, context);
        this.a = hbaVar;
        fbaVar.setAdapter(hbaVar);
        ibaVar.addView(fbaVar, n0f.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        addView(ebaVar, n0f.c(-1.0f, -1));
        addView(ibaVar);
        setVisibility(4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getCurrentTopOffset() {
        float f = this.d;
        cba currentPage = getCurrentPage();
        return currentPage != null ? currentPage.getTopOffset() : f;
    }

    public final void b(int i, long j, ArrayList arrayList) {
        ArrayList arrayList2 = this.G;
        arrayList2.clear();
        this.E = j;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            TL_stories.StoryItem storyItem = (TL_stories.StoryItem) arrayList.get(i2);
            jba jbaVar = new jba();
            jbaVar.a = storyItem;
            arrayList2.add(jbaVar);
        }
        ArrayList E = qh7.s1(this.r.h).g0.E(uic.h(uic.t0).e());
        if (E != null) {
            for (int i3 = 0; i3 < E.size(); i3++) {
                udb udbVar = (udb) E.get(i3);
                jba jbaVar2 = new jba();
                jbaVar2.b = udbVar;
                arrayList2.add(jbaVar2);
            }
        }
        eba ebaVar = this.h;
        ArrayList arrayList3 = ebaVar.H;
        ArrayList arrayList4 = ebaVar.F;
        arrayList4.clear();
        arrayList4.addAll(arrayList2);
        ebaVar.d();
        if (ebaVar.getMeasuredHeight() > 0) {
            ebaVar.c(i, false, false);
        } else {
            ebaVar.x = i;
        }
        for (int i4 = 0; i4 < arrayList3.size(); i4++) {
            ((jaa) arrayList3.get(i4)).a(((jaa) arrayList3.get(i4)).b);
        }
        fba fbaVar = this.F;
        fbaVar.setAdapter(null);
        hba hbaVar = this.a;
        fbaVar.setAdapter(hbaVar);
        hbaVar.g();
        fbaVar.setCurrentItem(i);
    }

    public jaa getCrossfadeToImage() {
        return this.h.getCenteredImageReciever();
    }

    public cba getCurrentPage() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.H;
            if (i >= arrayList.size()) {
                return null;
            }
            if (((Integer) ((cba) arrayList.get(i)).getTag()).intValue() == this.F.getCurrentItem()) {
                return (cba) arrayList.get(i);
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
            return ((jba) arrayList.get(closestPosition)).a;
        }
        return null;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3 = 0;
        int i4 = this.r.b ? ul.m : 0;
        int size = View.MeasureSpec.getSize(i2);
        eba ebaVar = this.h;
        ((FrameLayout.LayoutParams) ebaVar.getLayoutParams()).topMargin = i4;
        this.n = ebaVar.getFinalHeight();
        this.b = ul.M(20.0f) + i4;
        ((FrameLayout.LayoutParams) this.e.getLayoutParams()).topMargin = ul.m;
        float M = (((ul.M(20.0f) + i4) + this.n) + ul.M(24.0f)) - ul.m;
        this.d = M;
        this.c = size - M;
        while (true) {
            ArrayList arrayList = this.H;
            if (i3 >= arrayList.size()) {
                super.onMeasure(i, i2);
                return;
            } else {
                ((cba) arrayList.get(i3)).setListBottomPadding(this.d);
                i3++;
            }
        }
    }

    public void setKeyboardHeight(int i) {
        cba currentPage;
        byte b = 0;
        boolean z = this.y >= ul.M(20.0f);
        boolean z2 = i >= ul.M(20.0f);
        if (z2 != z) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.J, z2 ? 1.0f : 0.0f);
            ofFloat.addUpdateListener(new dba(this, b));
            ofFloat.setInterpolator(jb.w);
            ofFloat.setDuration(250L);
            ofFloat.start();
        }
        this.y = i;
        if (i <= 0 || (currentPage = getCurrentPage()) == null) {
            return;
        }
        currentPage.r.dispatchTouchEvent(ul.S());
        FrameLayout frameLayout = currentPage.c;
        if (frameLayout.getTranslationY() != 0.0f) {
            currentPage.d.B((int) frameLayout.getTranslationY(), 250L, jb.w);
        }
    }

    public void setOffset(float f) {
        int closestPosition;
        if (this.w != f) {
            this.w = f;
            this.e.setTranslationY(((-this.d) + getMeasuredHeight()) - this.w);
            float f2 = this.f;
            this.f = Utilities.i(f / this.c, 1.0f, 0.0f);
            dkb dkbVar = this.r;
            dd8 w = dkbVar.w();
            akb akbVar = dkbVar.t0;
            eba ebaVar = this.h;
            if (f2 == 1.0f && this.f != 1.0f) {
                if (dkbVar.O0 != null) {
                    k97 k97Var = (k97) dkbVar.O0.i.get(Utilities.j(ebaVar.getClosestPosition(), dkbVar.O0.i.size() - 1, 0));
                    long b = odb.b(k97Var);
                    ImageReceiver imageReceiver = akbVar.c;
                    if (imageReceiver != null) {
                        imageReceiver.v0(true, true);
                        akbVar.c = null;
                    }
                    tjb tjbVar = dkbVar.o0;
                    int i = k97Var.l.id;
                    dkb dkbVar2 = tjbVar.O0;
                    int i2 = 0;
                    while (true) {
                        if (i2 >= tjbVar.y0.size()) {
                            break;
                        }
                        if (b == odb.b(dkbVar2.O0.f(((Integer) ((ArrayList) tjbVar.y0.get(i2)).get(0)).intValue()))) {
                            int size = dkbVar2.R0 ? (tjbVar.y0.size() - 1) - i2 : i2;
                            int i3 = 0;
                            while (true) {
                                if (i3 >= ((ArrayList) tjbVar.y0.get(i2)).size()) {
                                    i3 = 0;
                                    break;
                                } else if (((Integer) ((ArrayList) tjbVar.y0.get(i2)).get(i3)).intValue() == i) {
                                    break;
                                } else {
                                    i3++;
                                }
                            }
                            if (tjbVar.getCurrentPeerView() == null || tjbVar.getCurrentItem() != size) {
                                tjbVar.x(size, false);
                                dd8 currentPeerView = tjbVar.getCurrentPeerView();
                                if (currentPeerView != null) {
                                    peb pebVar = (peb) currentPeerView.getParent();
                                    pebVar.a(true);
                                    ArrayList arrayList = tjbVar.y0;
                                    dd8 dd8Var = pebVar.a;
                                    long j = pebVar.b;
                                    if (arrayList != null) {
                                        ArrayList arrayList2 = pebVar.c;
                                        dd8Var.b1 = j;
                                        dd8Var.Z0 = arrayList2;
                                        dd8Var.Y(i3);
                                    } else {
                                        dd8Var.J0(i3, j);
                                    }
                                }
                            } else {
                                dd8 currentPeerView2 = tjbVar.getCurrentPeerView();
                                if (currentPeerView2.j1 != i3) {
                                    currentPeerView2.j1 = i3;
                                    currentPeerView2.W0(false);
                                }
                            }
                        } else {
                            i2++;
                        }
                    }
                } else if (w != null && w.j1 != (closestPosition = ebaVar.getClosestPosition())) {
                    w.j1 = closestPosition;
                    w.W0(false);
                }
                ebaVar.d.abortAnimation();
                ValueAnimator valueAnimator = ebaVar.N;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    ebaVar.N = null;
                }
                ebaVar.c(ebaVar.L, false, true);
            }
            if (w != null) {
                kc8 kc8Var = w.C0;
                ebaVar.a = kc8Var.getTop();
                ebaVar.b = kc8Var.getMeasuredWidth();
                ebaVar.c = kc8Var.getMeasuredHeight();
            }
            ebaVar.setProgressToOpen(this.f);
            fba fbaVar = this.F;
            if (fbaVar.x0 && this.f != 1.0f) {
                fbaVar.onTouchEvent(ul.S());
            }
            setVisibility(this.f == 0.0f ? 4 : 0);
            if (this.f != 1.0f) {
                fbaVar.x0 = false;
            }
        }
    }
}
