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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class hda extends FrameLayout {
    public long E;
    public final cda F;
    public final ArrayList G;
    public final ArrayList H;
    public final oca I;
    public float J;
    public final eda a;
    public float b;
    public float c;
    public float d;
    public final fda e;
    public float f;
    public final bda h;
    public float n;
    public final smb r;
    public final Drawable s;
    public float w;
    public boolean x;
    public int y;

    public hda(smb smbVar, Context context) {
        super(context);
        this.G = new ArrayList();
        this.H = new ArrayList();
        this.I = new oca();
        s83 s83Var = smbVar.E;
        this.r = smbVar;
        bda bdaVar = new bda(this, smbVar, getContext());
        this.h = bdaVar;
        Drawable e = o40.e(context, R.drawable.sheet_shadow_round);
        this.s = e;
        izb.x(this, e, gyb.b5, s83Var, PorterDuff.Mode.MULTIPLY);
        fda fdaVar = new fda(this, context);
        this.e = fdaVar;
        cda cdaVar = new cda(this, context);
        this.F = cdaVar;
        cdaVar.b(new iw(this, (byte) 4));
        eda edaVar = new eda(this, smbVar, context);
        this.a = edaVar;
        cdaVar.setAdapter(edaVar);
        fdaVar.addView(cdaVar, l3f.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        addView(bdaVar, l3f.c(-1.0f, -1));
        addView(fdaVar);
        setVisibility(4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getCurrentTopOffset() {
        float f = this.d;
        ada currentPage = getCurrentPage();
        return currentPage != null ? currentPage.getTopOffset() : f;
    }

    public final void b(int i, long j, ArrayList arrayList) {
        ArrayList arrayList2 = this.G;
        arrayList2.clear();
        this.E = j;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            TL_stories.StoryItem storyItem = (TL_stories.StoryItem) arrayList.get(i2);
            gda gdaVar = new gda();
            gdaVar.a = storyItem;
            arrayList2.add(gdaVar);
        }
        ArrayList E = oj7.s1(this.r.h).g0.E(ilc.h(ilc.t0).e());
        if (E != null) {
            for (int i3 = 0; i3 < E.size(); i3++) {
                dgb dgbVar = (dgb) E.get(i3);
                gda gdaVar2 = new gda();
                gdaVar2.b = dgbVar;
                arrayList2.add(gdaVar2);
            }
        }
        bda bdaVar = this.h;
        ArrayList arrayList3 = bdaVar.H;
        ArrayList arrayList4 = bdaVar.F;
        arrayList4.clear();
        arrayList4.addAll(arrayList2);
        bdaVar.d();
        if (bdaVar.getMeasuredHeight() > 0) {
            bdaVar.c(i, false, false);
        } else {
            bdaVar.x = i;
        }
        for (int i4 = 0; i4 < arrayList3.size(); i4++) {
            ((hca) arrayList3.get(i4)).a(((hca) arrayList3.get(i4)).b);
        }
        cda cdaVar = this.F;
        cdaVar.setAdapter(null);
        eda edaVar = this.a;
        cdaVar.setAdapter(edaVar);
        edaVar.g();
        cdaVar.setCurrentItem(i);
    }

    public hca getCrossfadeToImage() {
        return this.h.getCenteredImageReciever();
    }

    public ada getCurrentPage() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.H;
            if (i >= arrayList.size()) {
                return null;
            }
            if (((Integer) ((ada) arrayList.get(i)).getTag()).intValue() == this.F.getCurrentItem()) {
                return (ada) arrayList.get(i);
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
            return ((gda) arrayList.get(closestPosition)).a;
        }
        return null;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3 = 0;
        int i4 = this.r.b ? bm.m : 0;
        int size = View.MeasureSpec.getSize(i2);
        bda bdaVar = this.h;
        ((FrameLayout.LayoutParams) bdaVar.getLayoutParams()).topMargin = i4;
        this.n = bdaVar.getFinalHeight();
        this.b = bm.M(20.0f) + i4;
        ((FrameLayout.LayoutParams) this.e.getLayoutParams()).topMargin = bm.m;
        float M = (((bm.M(20.0f) + i4) + this.n) + bm.M(24.0f)) - bm.m;
        this.d = M;
        this.c = size - M;
        while (true) {
            ArrayList arrayList = this.H;
            if (i3 >= arrayList.size()) {
                super.onMeasure(i, i2);
                return;
            } else {
                ((ada) arrayList.get(i3)).setListBottomPadding(this.d);
                i3++;
            }
        }
    }

    public void setKeyboardHeight(int i) {
        ada currentPage;
        boolean z = this.y >= bm.M(20.0f);
        boolean z2 = i >= bm.M(20.0f);
        if (z2 != z) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.J, z2 ? 1.0f : 0.0f);
            ofFloat.addUpdateListener(new gaa(this, (byte) 3));
            ofFloat.setInterpolator(kb.w);
            ofFloat.setDuration(250L);
            ofFloat.start();
        }
        this.y = i;
        if (i <= 0 || (currentPage = getCurrentPage()) == null) {
            return;
        }
        currentPage.r.dispatchTouchEvent(bm.S());
        FrameLayout frameLayout = currentPage.c;
        if (frameLayout.getTranslationY() != 0.0f) {
            currentPage.d.z((int) frameLayout.getTranslationY(), 250L, kb.w);
        }
    }

    public void setOffset(float f) {
        int closestPosition;
        if (this.w != f) {
            this.w = f;
            this.e.setTranslationY(((-this.d) + getMeasuredHeight()) - this.w);
            float f2 = this.f;
            this.f = Utilities.i(f / this.c, 1.0f, 0.0f);
            smb smbVar = this.r;
            hf8 w = smbVar.w();
            pmb pmbVar = smbVar.t0;
            bda bdaVar = this.h;
            if (f2 == 1.0f && this.f != 1.0f) {
                if (smbVar.O0 != null) {
                    db7 db7Var = (db7) smbVar.O0.i.get(Utilities.j(bdaVar.getClosestPosition(), smbVar.O0.i.size() - 1, 0));
                    long b = xfb.b(db7Var);
                    ImageReceiver imageReceiver = pmbVar.c;
                    if (imageReceiver != null) {
                        imageReceiver.v0(true, true);
                        pmbVar.c = null;
                    }
                    imb imbVar = smbVar.o0;
                    int i = db7Var.l.id;
                    smb smbVar2 = imbVar.O0;
                    int i2 = 0;
                    while (true) {
                        if (i2 >= imbVar.y0.size()) {
                            break;
                        }
                        if (b == xfb.b(smbVar2.O0.f(((Integer) ((ArrayList) imbVar.y0.get(i2)).get(0)).intValue()))) {
                            int size = smbVar2.R0 ? (imbVar.y0.size() - 1) - i2 : i2;
                            int i3 = 0;
                            while (true) {
                                if (i3 >= ((ArrayList) imbVar.y0.get(i2)).size()) {
                                    i3 = 0;
                                    break;
                                } else if (((Integer) ((ArrayList) imbVar.y0.get(i2)).get(i3)).intValue() == i) {
                                    break;
                                } else {
                                    i3++;
                                }
                            }
                            if (imbVar.getCurrentPeerView() == null || imbVar.getCurrentItem() != size) {
                                imbVar.x(size, false);
                                hf8 currentPeerView = imbVar.getCurrentPeerView();
                                if (currentPeerView != null) {
                                    xgb xgbVar = (xgb) currentPeerView.getParent();
                                    xgbVar.a(true);
                                    ArrayList arrayList = imbVar.y0;
                                    hf8 hf8Var = xgbVar.a;
                                    long j = xgbVar.b;
                                    if (arrayList != null) {
                                        ArrayList arrayList2 = xgbVar.c;
                                        hf8Var.c1 = j;
                                        hf8Var.a1 = arrayList2;
                                        hf8Var.Y(i3);
                                    } else {
                                        hf8Var.J0(i3, j);
                                    }
                                }
                            } else {
                                hf8 currentPeerView2 = imbVar.getCurrentPeerView();
                                if (currentPeerView2.k1 != i3) {
                                    currentPeerView2.k1 = i3;
                                    currentPeerView2.W0(false);
                                }
                            }
                        } else {
                            i2++;
                        }
                    }
                } else if (w != null && w.k1 != (closestPosition = bdaVar.getClosestPosition())) {
                    w.k1 = closestPosition;
                    w.W0(false);
                }
                bdaVar.d.abortAnimation();
                ValueAnimator valueAnimator = bdaVar.N;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    bdaVar.N = null;
                }
                bdaVar.c(bdaVar.L, false, true);
            }
            if (w != null) {
                ne8 ne8Var = w.D0;
                bdaVar.a = ne8Var.getTop();
                bdaVar.b = ne8Var.getMeasuredWidth();
                bdaVar.c = ne8Var.getMeasuredHeight();
            }
            bdaVar.setProgressToOpen(this.f);
            cda cdaVar = this.F;
            if (cdaVar.x0 && this.f != 1.0f) {
                cdaVar.onTouchEvent(bm.S());
            }
            setVisibility(this.f == 0.0f ? 4 : 0);
            if (this.f != 1.0f) {
                cdaVar.x0 = false;
            }
        }
    }
}
