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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final class c9a extends FrameLayout {
    public long E;
    public final x8a F;
    public final ArrayList G;
    public final ArrayList H;
    public final j8a I;
    public float J;
    public final z8a a;
    public float b;
    public float c;
    public float d;
    public final a9a e;
    public float f;
    public final w8a h;
    public float n;
    public final ohb r;
    public final Drawable s;
    public float w;
    public boolean x;
    public int y;

    public c9a(ohb ohbVar, Context context) {
        super(context);
        this.G = new ArrayList();
        this.H = new ArrayList();
        this.I = new j8a();
        d73 d73Var = ohbVar.E;
        this.r = ohbVar;
        w8a w8aVar = new w8a(this, ohbVar, getContext());
        this.h = w8aVar;
        Drawable e = m00.e(context, R.drawable.sheet_shadow_round);
        this.s = e;
        cub.x(this, e, etb.h5, d73Var, PorterDuff.Mode.MULTIPLY);
        a9a a9aVar = new a9a(this, context);
        this.e = a9aVar;
        x8a x8aVar = new x8a(this, context);
        this.F = x8aVar;
        x8aVar.b(new kv(this, (byte) 4));
        z8a z8aVar = new z8a(this, ohbVar, context);
        this.a = z8aVar;
        x8aVar.setAdapter(z8aVar);
        a9aVar.addView(x8aVar, vxe.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        addView(w8aVar, vxe.c(-1.0f, -1));
        addView(a9aVar);
        setVisibility(4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getCurrentTopOffset() {
        float f = this.d;
        v8a currentPage = getCurrentPage();
        return currentPage != null ? currentPage.getTopOffset() : f;
    }

    public final void b(int i, long j, ArrayList arrayList) {
        ArrayList arrayList2 = this.G;
        arrayList2.clear();
        this.E = j;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            TL_stories.StoryItem storyItem = (TL_stories.StoryItem) arrayList.get(i2);
            b9a b9aVar = new b9a();
            b9aVar.a = storyItem;
            arrayList2.add(b9aVar);
        }
        ArrayList E = fg7.s1(this.r.h).e0.E(dgc.h(dgc.t0).e());
        if (E != null) {
            for (int i3 = 0; i3 < E.size(); i3++) {
                dbb dbbVar = (dbb) E.get(i3);
                b9a b9aVar2 = new b9a();
                b9aVar2.b = dbbVar;
                arrayList2.add(b9aVar2);
            }
        }
        w8a w8aVar = this.h;
        ArrayList arrayList3 = w8aVar.H;
        ArrayList arrayList4 = w8aVar.F;
        arrayList4.clear();
        arrayList4.addAll(arrayList2);
        w8aVar.d();
        if (w8aVar.getMeasuredHeight() > 0) {
            w8aVar.c(i, false, false);
        } else {
            w8aVar.x = i;
        }
        for (int i4 = 0; i4 < arrayList3.size(); i4++) {
            ((c8a) arrayList3.get(i4)).a(((c8a) arrayList3.get(i4)).b);
        }
        x8a x8aVar = this.F;
        x8aVar.setAdapter(null);
        z8a z8aVar = this.a;
        x8aVar.setAdapter(z8aVar);
        z8aVar.g();
        x8aVar.setCurrentItem(i);
    }

    public c8a getCrossfadeToImage() {
        return this.h.getCenteredImageReciever();
    }

    public v8a getCurrentPage() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.H;
            if (i >= arrayList.size()) {
                return null;
            }
            if (((Integer) ((v8a) arrayList.get(i)).getTag()).intValue() == this.F.getCurrentItem()) {
                return (v8a) arrayList.get(i);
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
            return ((b9a) arrayList.get(closestPosition)).a;
        }
        return null;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3 = 0;
        int i4 = this.r.b ? gl.m : 0;
        int size = View.MeasureSpec.getSize(i2);
        w8a w8aVar = this.h;
        ((FrameLayout.LayoutParams) w8aVar.getLayoutParams()).topMargin = i4;
        this.n = w8aVar.getFinalHeight();
        this.b = gl.M(20.0f) + i4;
        ((FrameLayout.LayoutParams) this.e.getLayoutParams()).topMargin = gl.m;
        float M = (((gl.M(20.0f) + i4) + this.n) + gl.M(24.0f)) - gl.m;
        this.d = M;
        this.c = size - M;
        while (true) {
            ArrayList arrayList = this.H;
            if (i3 >= arrayList.size()) {
                super.onMeasure(i, i2);
                return;
            } else {
                ((v8a) arrayList.get(i3)).setListBottomPadding(this.d);
                i3++;
            }
        }
    }

    public void setKeyboardHeight(int i) {
        v8a currentPage;
        boolean z = this.y >= gl.M(20.0f);
        boolean z2 = i >= gl.M(20.0f);
        if (z2 != z) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.J, z2 ? 1.0f : 0.0f);
            ofFloat.addUpdateListener(new x79(this, (byte) 26));
            ofFloat.setInterpolator(gb.w);
            ofFloat.setDuration(250L);
            ofFloat.start();
        }
        this.y = i;
        if (i <= 0 || (currentPage = getCurrentPage()) == null) {
            return;
        }
        currentPage.r.dispatchTouchEvent(gl.S());
        FrameLayout frameLayout = currentPage.c;
        if (frameLayout.getTranslationY() != 0.0f) {
            currentPage.d.A((int) frameLayout.getTranslationY(), 250L, gb.w);
        }
    }

    public void setOffset(float f) {
        int closestPosition;
        if (this.w != f) {
            this.w = f;
            this.e.setTranslationY(((-this.d) + getMeasuredHeight()) - this.w);
            float f2 = this.f;
            this.f = Utilities.i(f / this.c, 1.0f, 0.0f);
            ohb ohbVar = this.r;
            ya8 w = ohbVar.w();
            lhb lhbVar = ohbVar.t0;
            w8a w8aVar = this.h;
            if (f2 == 1.0f && this.f != 1.0f) {
                if (ohbVar.O0 != null) {
                    z77 z77Var = (z77) ohbVar.O0.i.get(Utilities.j(w8aVar.getClosestPosition(), ohbVar.O0.i.size() - 1, 0));
                    long b = xab.b(z77Var);
                    ImageReceiver imageReceiver = lhbVar.c;
                    if (imageReceiver != null) {
                        imageReceiver.v0(true, true);
                        lhbVar.c = null;
                    }
                    ehb ehbVar = ohbVar.o0;
                    int i = z77Var.l.id;
                    ohb ohbVar2 = ehbVar.O0;
                    int i2 = 0;
                    while (true) {
                        if (i2 >= ehbVar.y0.size()) {
                            break;
                        }
                        if (b == xab.b(ohbVar2.O0.f(((Integer) ((ArrayList) ehbVar.y0.get(i2)).get(0)).intValue()))) {
                            int size = ohbVar2.R0 ? (ehbVar.y0.size() - 1) - i2 : i2;
                            int i3 = 0;
                            while (true) {
                                if (i3 >= ((ArrayList) ehbVar.y0.get(i2)).size()) {
                                    i3 = 0;
                                    break;
                                } else if (((Integer) ((ArrayList) ehbVar.y0.get(i2)).get(i3)).intValue() == i) {
                                    break;
                                } else {
                                    i3++;
                                }
                            }
                            if (ehbVar.getCurrentPeerView() == null || ehbVar.getCurrentItem() != size) {
                                ehbVar.x(size, false);
                                ya8 currentPeerView = ehbVar.getCurrentPeerView();
                                if (currentPeerView != null) {
                                    ybb ybbVar = (ybb) currentPeerView.getParent();
                                    ybbVar.a(true);
                                    ArrayList arrayList = ehbVar.y0;
                                    ya8 ya8Var = ybbVar.a;
                                    long j = ybbVar.b;
                                    if (arrayList != null) {
                                        ArrayList arrayList2 = ybbVar.c;
                                        ya8Var.r1 = j;
                                        ya8Var.p1 = arrayList2;
                                        ya8Var.e0(i3);
                                    } else {
                                        ya8Var.P0(i3, j);
                                    }
                                }
                            } else {
                                ya8 currentPeerView2 = ehbVar.getCurrentPeerView();
                                if (currentPeerView2.z1 != i3) {
                                    currentPeerView2.z1 = i3;
                                    currentPeerView2.c1(false);
                                }
                            }
                        } else {
                            i2++;
                        }
                    }
                } else if (w != null && w.z1 != (closestPosition = w8aVar.getClosestPosition())) {
                    w.z1 = closestPosition;
                    w.c1(false);
                }
                w8aVar.d.abortAnimation();
                ValueAnimator valueAnimator = w8aVar.N;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    w8aVar.N = null;
                }
                w8aVar.c(w8aVar.L, false, true);
            }
            if (w != null) {
                da8 da8Var = w.S0;
                w8aVar.a = da8Var.getTop();
                w8aVar.b = da8Var.getMeasuredWidth();
                w8aVar.c = da8Var.getMeasuredHeight();
            }
            w8aVar.setProgressToOpen(this.f);
            x8a x8aVar = this.F;
            if (x8aVar.x0 && this.f != 1.0f) {
                x8aVar.onTouchEvent(gl.S());
            }
            setVisibility(this.f == 0.0f ? 4 : 0);
            if (this.f != 1.0f) {
                x8aVar.x0 = false;
            }
        }
    }
}
