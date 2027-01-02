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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class p3a extends FrameLayout {
    public long H;
    public final k3a I;
    public final ArrayList J;
    public final ArrayList K;
    public final x2a L;
    public float M;
    public final m3a a;
    public float b;
    public float c;
    public float d;
    public final n3a e;
    public float f;
    public final j3a h;
    public float n;
    public final v9b r;
    public final Drawable s;
    public float w;
    public boolean x;
    public int y;

    public p3a(v9b v9bVar, Context context) {
        super(context);
        this.J = new ArrayList();
        this.K = new ArrayList();
        this.L = new x2a();
        e53 e53Var = v9bVar.H;
        this.r = v9bVar;
        j3a j3aVar = new j3a(this, v9bVar, getContext());
        this.h = j3aVar;
        Drawable e = b50.e(context, R.drawable.sheet_shadow_round);
        this.s = e;
        fwe.x(this, e, eve.b5, e53Var, PorterDuff.Mode.MULTIPLY);
        n3a n3aVar = new n3a(this, context);
        this.e = n3aVar;
        k3a k3aVar = new k3a(this, context);
        this.I = k3aVar;
        k3aVar.b(new sw(this, (byte) 6));
        m3a m3aVar = new m3a(this, v9bVar, context);
        this.a = m3aVar;
        k3aVar.setAdapter(m3aVar);
        n3aVar.addView(k3aVar, f2i.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        addView(j3aVar, f2i.c(-1.0f, -1));
        addView(n3aVar);
        setVisibility(4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getCurrentTopOffset() {
        float f = this.d;
        i3a currentPage = getCurrentPage();
        return currentPage != null ? currentPage.getTopOffset() : f;
    }

    public final void b(int i, long j, ArrayList arrayList) {
        ArrayList arrayList2 = this.J;
        arrayList2.clear();
        this.H = j;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            i0d i0dVar = (i0d) arrayList.get(i2);
            o3a o3aVar = new o3a();
            o3aVar.a = i0dVar;
            arrayList2.add(o3aVar);
        }
        ArrayList E = rd7.w1(this.r.h).j0.E(yhf.h(yhf.w0).e());
        if (E != null) {
            for (int i3 = 0; i3 < E.size(); i3++) {
                n3b n3bVar = (n3b) E.get(i3);
                o3a o3aVar2 = new o3a();
                o3aVar2.b = n3bVar;
                arrayList2.add(o3aVar2);
            }
        }
        j3a j3aVar = this.h;
        ArrayList arrayList3 = j3aVar.K;
        ArrayList arrayList4 = j3aVar.I;
        arrayList4.clear();
        arrayList4.addAll(arrayList2);
        j3aVar.d();
        if (j3aVar.getMeasuredHeight() > 0) {
            j3aVar.c(i, false, false);
        } else {
            j3aVar.x = i;
        }
        for (int i4 = 0; i4 < arrayList3.size(); i4++) {
            ((r2a) arrayList3.get(i4)).a(((r2a) arrayList3.get(i4)).b);
        }
        k3a k3aVar = this.I;
        k3aVar.setAdapter(null);
        m3a m3aVar = this.a;
        k3aVar.setAdapter(m3aVar);
        m3aVar.g();
        k3aVar.setCurrentItem(i);
    }

    public r2a getCrossfadeToImage() {
        return this.h.getCenteredImageReciever();
    }

    public i3a getCurrentPage() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.K;
            if (i >= arrayList.size()) {
                return null;
            }
            if (((Integer) ((i3a) arrayList.get(i)).getTag()).intValue() == this.I.getCurrentItem()) {
                return (i3a) arrayList.get(i);
            }
            i++;
        }
    }

    public i0d getSelectedStory() {
        int closestPosition = this.h.getClosestPosition();
        if (closestPosition < 0) {
            return null;
        }
        ArrayList arrayList = this.J;
        if (closestPosition < arrayList.size()) {
            return ((o3a) arrayList.get(closestPosition)).a;
        }
        return null;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3 = 0;
        int i4 = this.r.b ? pm.m : 0;
        int size = View.MeasureSpec.getSize(i2);
        j3a j3aVar = this.h;
        ((FrameLayout.LayoutParams) j3aVar.getLayoutParams()).topMargin = i4;
        this.n = j3aVar.getFinalHeight();
        this.b = pm.M(20.0f) + i4;
        ((FrameLayout.LayoutParams) this.e.getLayoutParams()).topMargin = pm.m;
        float M = (((pm.M(20.0f) + i4) + this.n) + pm.M(24.0f)) - pm.m;
        this.d = M;
        this.c = size - M;
        while (true) {
            ArrayList arrayList = this.K;
            if (i3 >= arrayList.size()) {
                super.onMeasure(i, i2);
                return;
            } else {
                ((i3a) arrayList.get(i3)).setListBottomPadding(this.d);
                i3++;
            }
        }
    }

    public void setKeyboardHeight(int i) {
        i3a currentPage;
        boolean z = this.y >= pm.M(20.0f);
        boolean z2 = i >= pm.M(20.0f);
        if (z2 != z) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.M, z2 ? 1.0f : 0.0f);
            ofFloat.addUpdateListener(new vx9(this, (byte) 6));
            ofFloat.setInterpolator(kb.w);
            ofFloat.setDuration(250L);
            ofFloat.start();
        }
        this.y = i;
        if (i <= 0 || (currentPage = getCurrentPage()) == null) {
            return;
        }
        currentPage.r.dispatchTouchEvent(pm.S());
        FrameLayout frameLayout = currentPage.c;
        if (frameLayout.getTranslationY() != 0.0f) {
            currentPage.d.S((int) frameLayout.getTranslationY(), 250L, kb.w);
        }
    }

    public void setOffset(float f) {
        int closestPosition;
        if (this.w != f) {
            this.w = f;
            this.e.setTranslationY(((-this.d) + getMeasuredHeight()) - this.w);
            float f2 = this.f;
            this.f = Utilities.i(f / this.c, 1.0f, 0.0f);
            v9b v9bVar = this.r;
            f98 x = v9bVar.x();
            s9b s9bVar = v9bVar.w0;
            j3a j3aVar = this.h;
            if (f2 == 1.0f && this.f != 1.0f) {
                if (v9bVar.R0 != null) {
                    n57 n57Var = (n57) v9bVar.R0.i.get(Utilities.j(j3aVar.getClosestPosition(), v9bVar.R0.i.size() - 1, 0));
                    long b = g3b.b(n57Var);
                    ImageReceiver imageReceiver = s9bVar.c;
                    if (imageReceiver != null) {
                        imageReceiver.t0(true, true);
                        s9bVar.c = null;
                    }
                    m9b m9bVar = v9bVar.r0;
                    int i = n57Var.l.id;
                    v9b v9bVar2 = m9bVar.R0;
                    int i2 = 0;
                    while (true) {
                        if (i2 >= m9bVar.B0.size()) {
                            break;
                        }
                        if (b == g3b.b(v9bVar2.R0.f(((Integer) ((ArrayList) m9bVar.B0.get(i2)).get(0)).intValue()))) {
                            int size = v9bVar2.U0 ? (m9bVar.B0.size() - 1) - i2 : i2;
                            int i3 = 0;
                            while (true) {
                                if (i3 >= ((ArrayList) m9bVar.B0.get(i2)).size()) {
                                    i3 = 0;
                                    break;
                                } else if (((Integer) ((ArrayList) m9bVar.B0.get(i2)).get(i3)).intValue() == i) {
                                    break;
                                } else {
                                    i3++;
                                }
                            }
                            if (m9bVar.getCurrentPeerView() == null || m9bVar.getCurrentItem() != size) {
                                m9bVar.x(size, false);
                                f98 currentPeerView = m9bVar.getCurrentPeerView();
                                if (currentPeerView != null) {
                                    g4b g4bVar = (g4b) currentPeerView.getParent();
                                    g4bVar.a(true);
                                    ArrayList arrayList = m9bVar.B0;
                                    f98 f98Var = g4bVar.a;
                                    long j = g4bVar.b;
                                    if (arrayList != null) {
                                        ArrayList arrayList2 = g4bVar.c;
                                        f98Var.f1 = j;
                                        f98Var.d1 = arrayList2;
                                        f98Var.Y(i3);
                                    } else {
                                        f98Var.J0(i3, j);
                                    }
                                }
                            } else {
                                f98 currentPeerView2 = m9bVar.getCurrentPeerView();
                                if (currentPeerView2.n1 != i3) {
                                    currentPeerView2.n1 = i3;
                                    currentPeerView2.W0(false);
                                }
                            }
                        } else {
                            i2++;
                        }
                    }
                } else if (x != null && x.n1 != (closestPosition = j3aVar.getClosestPosition())) {
                    x.n1 = closestPosition;
                    x.W0(false);
                }
                j3aVar.d.abortAnimation();
                ValueAnimator valueAnimator = j3aVar.Q;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    j3aVar.Q = null;
                }
                j3aVar.c(j3aVar.O, false, true);
            }
            if (x != null) {
                m88 m88Var = x.G0;
                j3aVar.a = m88Var.getTop();
                j3aVar.b = m88Var.getMeasuredWidth();
                j3aVar.c = m88Var.getMeasuredHeight();
            }
            j3aVar.setProgressToOpen(this.f);
            k3a k3aVar = this.I;
            if (k3aVar.A0 && this.f != 1.0f) {
                k3aVar.onTouchEvent(pm.S());
            }
            setVisibility(this.f == 0.0f ? 4 : 0);
            if (this.f != 1.0f) {
                k3aVar.A0 = false;
            }
        }
    }
}
