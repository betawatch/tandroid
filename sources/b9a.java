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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class b9a extends FrameLayout {
    public long E;
    public final w8a F;
    public final ArrayList G;
    public final ArrayList H;
    public final i8a I;
    public float J;
    public final y8a a;
    public float b;
    public float c;
    public float d;
    public final z8a e;
    public float f;
    public final v8a h;
    public float n;
    public final nhb r;
    public final Drawable s;
    public float w;
    public boolean x;
    public int y;

    public b9a(nhb nhbVar, Context context) {
        super(context);
        this.G = new ArrayList();
        this.H = new ArrayList();
        this.I = new i8a();
        d73 d73Var = nhbVar.E;
        this.r = nhbVar;
        v8a v8aVar = new v8a(this, nhbVar, getContext());
        this.h = v8aVar;
        Drawable e = m00.e(context, R.drawable.sheet_shadow_round);
        this.s = e;
        aub.x(this, e, ctb.h5, d73Var, PorterDuff.Mode.MULTIPLY);
        z8a z8aVar = new z8a(this, context);
        this.e = z8aVar;
        w8a w8aVar = new w8a(this, context);
        this.F = w8aVar;
        w8aVar.b(new kv(this, (byte) 4));
        y8a y8aVar = new y8a(this, nhbVar, context);
        this.a = y8aVar;
        w8aVar.setAdapter(y8aVar);
        z8aVar.addView(w8aVar, uxe.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        addView(v8aVar, uxe.c(-1.0f, -1));
        addView(z8aVar);
        setVisibility(4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getCurrentTopOffset() {
        float f = this.d;
        u8a currentPage = getCurrentPage();
        return currentPage != null ? currentPage.getTopOffset() : f;
    }

    public final void b(int i, long j, ArrayList arrayList) {
        ArrayList arrayList2 = this.G;
        arrayList2.clear();
        this.E = j;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            TL_stories.StoryItem storyItem = (TL_stories.StoryItem) arrayList.get(i2);
            a9a a9aVar = new a9a();
            a9aVar.a = storyItem;
            arrayList2.add(a9aVar);
        }
        ArrayList E = fg7.s1(this.r.h).e0.E(bgc.h(bgc.t0).e());
        if (E != null) {
            for (int i3 = 0; i3 < E.size(); i3++) {
                cbb cbbVar = (cbb) E.get(i3);
                a9a a9aVar2 = new a9a();
                a9aVar2.b = cbbVar;
                arrayList2.add(a9aVar2);
            }
        }
        v8a v8aVar = this.h;
        ArrayList arrayList3 = v8aVar.H;
        ArrayList arrayList4 = v8aVar.F;
        arrayList4.clear();
        arrayList4.addAll(arrayList2);
        v8aVar.d();
        if (v8aVar.getMeasuredHeight() > 0) {
            v8aVar.c(i, false, false);
        } else {
            v8aVar.x = i;
        }
        for (int i4 = 0; i4 < arrayList3.size(); i4++) {
            ((b8a) arrayList3.get(i4)).a(((b8a) arrayList3.get(i4)).b);
        }
        w8a w8aVar = this.F;
        w8aVar.setAdapter(null);
        y8a y8aVar = this.a;
        w8aVar.setAdapter(y8aVar);
        y8aVar.g();
        w8aVar.setCurrentItem(i);
    }

    public b8a getCrossfadeToImage() {
        return this.h.getCenteredImageReciever();
    }

    public u8a getCurrentPage() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.H;
            if (i >= arrayList.size()) {
                return null;
            }
            if (((Integer) ((u8a) arrayList.get(i)).getTag()).intValue() == this.F.getCurrentItem()) {
                return (u8a) arrayList.get(i);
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
            return ((a9a) arrayList.get(closestPosition)).a;
        }
        return null;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3 = 0;
        int i4 = this.r.b ? gl.m : 0;
        int size = View.MeasureSpec.getSize(i2);
        v8a v8aVar = this.h;
        ((FrameLayout.LayoutParams) v8aVar.getLayoutParams()).topMargin = i4;
        this.n = v8aVar.getFinalHeight();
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
                ((u8a) arrayList.get(i3)).setListBottomPadding(this.d);
                i3++;
            }
        }
    }

    public void setKeyboardHeight(int i) {
        u8a currentPage;
        boolean z = this.y >= gl.M(20.0f);
        boolean z2 = i >= gl.M(20.0f);
        if (z2 != z) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.J, z2 ? 1.0f : 0.0f);
            ofFloat.addUpdateListener(new w79(this, (byte) 26));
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
            nhb nhbVar = this.r;
            xa8 w = nhbVar.w();
            khb khbVar = nhbVar.t0;
            v8a v8aVar = this.h;
            if (f2 == 1.0f && this.f != 1.0f) {
                if (nhbVar.O0 != null) {
                    a87 a87Var = (a87) nhbVar.O0.i.get(Utilities.j(v8aVar.getClosestPosition(), nhbVar.O0.i.size() - 1, 0));
                    long b = wab.b(a87Var);
                    ImageReceiver imageReceiver = khbVar.c;
                    if (imageReceiver != null) {
                        imageReceiver.v0(true, true);
                        khbVar.c = null;
                    }
                    dhb dhbVar = nhbVar.o0;
                    int i = a87Var.l.id;
                    nhb nhbVar2 = dhbVar.O0;
                    int i2 = 0;
                    while (true) {
                        if (i2 >= dhbVar.y0.size()) {
                            break;
                        }
                        if (b == wab.b(nhbVar2.O0.f(((Integer) ((ArrayList) dhbVar.y0.get(i2)).get(0)).intValue()))) {
                            int size = nhbVar2.R0 ? (dhbVar.y0.size() - 1) - i2 : i2;
                            int i3 = 0;
                            while (true) {
                                if (i3 >= ((ArrayList) dhbVar.y0.get(i2)).size()) {
                                    i3 = 0;
                                    break;
                                } else if (((Integer) ((ArrayList) dhbVar.y0.get(i2)).get(i3)).intValue() == i) {
                                    break;
                                } else {
                                    i3++;
                                }
                            }
                            if (dhbVar.getCurrentPeerView() == null || dhbVar.getCurrentItem() != size) {
                                dhbVar.x(size, false);
                                xa8 currentPeerView = dhbVar.getCurrentPeerView();
                                if (currentPeerView != null) {
                                    xbb xbbVar = (xbb) currentPeerView.getParent();
                                    xbbVar.a(true);
                                    ArrayList arrayList = dhbVar.y0;
                                    xa8 xa8Var = xbbVar.a;
                                    long j = xbbVar.b;
                                    if (arrayList != null) {
                                        ArrayList arrayList2 = xbbVar.c;
                                        xa8Var.r1 = j;
                                        xa8Var.p1 = arrayList2;
                                        xa8Var.e0(i3);
                                    } else {
                                        xa8Var.P0(i3, j);
                                    }
                                }
                            } else {
                                xa8 currentPeerView2 = dhbVar.getCurrentPeerView();
                                if (currentPeerView2.z1 != i3) {
                                    currentPeerView2.z1 = i3;
                                    currentPeerView2.c1(false);
                                }
                            }
                        } else {
                            i2++;
                        }
                    }
                } else if (w != null && w.z1 != (closestPosition = v8aVar.getClosestPosition())) {
                    w.z1 = closestPosition;
                    w.c1(false);
                }
                v8aVar.d.abortAnimation();
                ValueAnimator valueAnimator = v8aVar.N;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    v8aVar.N = null;
                }
                v8aVar.c(v8aVar.L, false, true);
            }
            if (w != null) {
                ca8 ca8Var = w.S0;
                v8aVar.a = ca8Var.getTop();
                v8aVar.b = ca8Var.getMeasuredWidth();
                v8aVar.c = ca8Var.getMeasuredHeight();
            }
            v8aVar.setProgressToOpen(this.f);
            w8a w8aVar = this.F;
            if (w8aVar.x0 && this.f != 1.0f) {
                w8aVar.onTouchEvent(gl.S());
            }
            setVisibility(this.f == 0.0f ? 4 : 0);
            if (this.f != 1.0f) {
                w8aVar.x0 = false;
            }
        }
    }
}
