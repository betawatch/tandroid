// default package

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.messenger.a;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class jb implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ jb(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0442  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x045a  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x04be  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x04cb  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x046f  */
    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onPreDraw() {
        boolean z;
        Object[] objArr = 0;
        final byte b = 1;
        switch (this.a) {
            case 0:
                kb kbVar = (kb) this.b;
                FrameLayout frameLayout = kbVar.a;
                int height = frameLayout.getHeight();
                int i = height - kbVar.i();
                int i2 = kbVar.i;
                if (i == i2 - kbVar.k || height == i2 || kbVar.m != null) {
                    if (kbVar.m == null) {
                        kbVar.i = height;
                        kbVar.j = kbVar.c.getHeight();
                        kbVar.k = kbVar.i();
                        kbVar.e = false;
                    }
                } else if (!kbVar.b() || Math.abs(kbVar.i - height) < bm.M(20.0f)) {
                    kbVar.i = height;
                    kbVar.j = kbVar.c.getHeight();
                    kbVar.k = kbVar.i();
                    kbVar.e = false;
                } else if (kbVar.i == -1 || kbVar.j != kbVar.c.getHeight()) {
                    kbVar.i = height;
                    kbVar.j = kbVar.c.getHeight();
                    kbVar.k = kbVar.i();
                    break;
                } else {
                    boolean z2 = height < kbVar.c.getBottom();
                    kbVar.s = z2;
                    int i3 = kbVar.i;
                    if (kbVar.v) {
                        kbVar.v = false;
                    } else if (kbVar.u) {
                        ValueAnimator valueAnimator = kbVar.m;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                        }
                        int i4 = kbVar.i();
                        ArrayList arrayList = kbVar.o;
                        arrayList.clear();
                        View view = frameLayout;
                        while (view != null) {
                            arrayList.add(view);
                            if (view != kbVar.d) {
                                view = view.getParent() instanceof View ? (View) view.getParent() : null;
                            } else {
                                LaunchActivity launchActivity = LaunchActivity.I1;
                                int expandedHeight = (launchActivity != null || launchActivity.O() == null) ? 0 : LaunchActivity.I1.O().getExpandedHeight();
                                z = kbVar instanceof na2;
                                if (!z) {
                                    kbVar.h(Math.max(i3, height + expandedHeight));
                                }
                                kbVar.d.requestLayout();
                                kbVar.g(z2);
                                float f = height - i3;
                                kbVar.f = true;
                                if (height <= i3) {
                                    float f2 = f - i4;
                                    if (!z) {
                                        frameLayout.setTranslationY(-f2);
                                    }
                                    kbVar.e(f2, 1.0f, z2);
                                    kbVar.p = -f2;
                                    kbVar.q = -expandedHeight;
                                    kbVar.r = true;
                                } else {
                                    if (!z) {
                                        frameLayout.setTranslationY(kbVar.k);
                                    }
                                    kbVar.e(-kbVar.k, 0.0f, z2);
                                    kbVar.q = -kbVar.k;
                                    kbVar.p = f;
                                    kbVar.r = false;
                                }
                                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                                kbVar.m = ofFloat;
                                kbVar.e = false;
                                ofFloat.addUpdateListener(new g0(kbVar, (byte) 4));
                                kbVar.m.addListener(new h0(kbVar, (byte) 5));
                                kbVar.m.setDuration(250L);
                                kbVar.m.setInterpolator(kb.w);
                                kbVar.n.d();
                                if (kbVar.g) {
                                    kbVar.m.start();
                                } else {
                                    kbVar.g = false;
                                    SystemClock.elapsedRealtime();
                                    bm.g3(kbVar.h, 100L);
                                }
                            }
                        }
                        LaunchActivity launchActivity2 = LaunchActivity.I1;
                        if (launchActivity2 != null) {
                        }
                        z = kbVar instanceof na2;
                        if (!z) {
                        }
                        kbVar.d.requestLayout();
                        kbVar.g(z2);
                        float f3 = height - i3;
                        kbVar.f = true;
                        if (height <= i3) {
                        }
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                        kbVar.m = ofFloat2;
                        kbVar.e = false;
                        ofFloat2.addUpdateListener(new g0(kbVar, (byte) 4));
                        kbVar.m.addListener(new h0(kbVar, (byte) 5));
                        kbVar.m.setDuration(250L);
                        kbVar.m.setInterpolator(kb.w);
                        kbVar.n.d();
                        if (kbVar.g) {
                        }
                    }
                    kbVar.i = height;
                    kbVar.j = kbVar.c.getHeight();
                    kbVar.k = kbVar.i();
                    break;
                }
                break;
            case 1:
                j91 j91Var = (j91) this.b;
                FrameLayout frameLayout2 = j91Var.c;
                if (!j91Var.E) {
                    float max = Math.max(0.0f, j91Var.y - j91Var.getY());
                    if (frameLayout2.getTranslationY() != max) {
                        frameLayout2.setTranslationY(max);
                        break;
                    }
                }
                break;
            case 2:
                ((ey3) this.b).a.i1.getViewTreeObserver().removeOnPreDrawListener(this);
                break;
            case 3:
                ((n91) this.b).invalidate();
                break;
            case 4:
                ch5 ch5Var = (ch5) this.b;
                fh5 fh5Var = ch5Var.f;
                m91 m91Var = ch5Var.e;
                m91Var.getViewTreeObserver().removeOnPreDrawListener(this);
                m91Var.getLocationOnScreen(ch5Var.I);
                float f4 = ch5Var.s.x + ch5Var.S;
                hh5 hh5Var = ch5Var.W;
                float measuredWidth = ((hh5Var.getMeasuredWidth() / 2.0f) + f4) - r0[0];
                float measuredWidth2 = ((hh5Var.getMeasuredWidth() / 2.0f) + (ch5Var.s.y + ch5Var.T)) - r0[1];
                Object[] objArr2 = measuredWidth2 - ((float) bm.M(61.0f)) > 0.0f && ((float) bm.M(61.0f)) + measuredWidth2 < ((float) m91Var.getMeasuredHeight());
                if (bm.M(61.0f) + measuredWidth + fh5Var.getMeasuredWidth() >= m91Var.getMeasuredWidth() - bm.M(16.0f) || objArr2 != true) {
                    if ((measuredWidth - bm.M(61.0f)) - fh5Var.getMeasuredWidth() <= bm.M(16.0f) || objArr2 != true) {
                        if (measuredWidth2 > m91Var.getMeasuredHeight() * 0.3f) {
                            float measuredWidth3 = measuredWidth / m91Var.getMeasuredWidth();
                            float M = bm.M(40.0f) / fh5Var.getMeasuredWidth();
                            fh5Var.setTranslationX((int) (measuredWidth - (fh5Var.getMeasuredWidth() * Math.max(M, Math.min(measuredWidth3, 1.0f - M)))));
                            fh5Var.setTranslationY((int) ((measuredWidth2 - fh5Var.getMeasuredHeight()) - bm.M(61.0f)));
                            fh5Var.a(measuredWidth, measuredWidth2, 3);
                            break;
                        } else {
                            float measuredWidth4 = measuredWidth / m91Var.getMeasuredWidth();
                            float M2 = bm.M(40.0f) / fh5Var.getMeasuredWidth();
                            fh5Var.setTranslationX((int) (measuredWidth - (fh5Var.getMeasuredWidth() * Math.max(M2, Math.min(measuredWidth4, 1.0f - M2)))));
                            fh5Var.setTranslationY((int) (bm.M(61.0f) + measuredWidth2));
                            fh5Var.a(measuredWidth, measuredWidth2, 2);
                            break;
                        }
                    } else {
                        float M3 = bm.M(40.0f) / fh5Var.getMeasuredHeight();
                        float max2 = Math.max(M3, Math.min(measuredWidth2 / m91Var.getMeasuredHeight(), 1.0f - M3));
                        fh5Var.setTranslationX((int) ((measuredWidth - bm.M(61.0f)) - fh5Var.getMeasuredWidth()));
                        fh5Var.setTranslationY((int) (measuredWidth2 - (fh5Var.getMeasuredHeight() * max2)));
                        fh5Var.a(measuredWidth, measuredWidth2, 1);
                        break;
                    }
                } else {
                    fh5Var.setTranslationX(bm.M(61.0f) + measuredWidth);
                    float measuredHeight = measuredWidth2 / m91Var.getMeasuredHeight();
                    float M4 = bm.M(40.0f) / fh5Var.getMeasuredHeight();
                    fh5Var.setTranslationY((int) (measuredWidth2 - (fh5Var.getMeasuredHeight() * Math.max(M4, Math.min(measuredHeight, 1.0f - M4)))));
                    fh5Var.a(measuredWidth, measuredWidth2, 0);
                    break;
                }
                break;
            case 5:
                ((n91) this.b).invalidate();
                break;
            case 6:
                ht7 ht7Var = (ht7) this.b;
                ht7Var.getViewTreeObserver().removeOnPreDrawListener(this);
                ArrayList arrayList2 = new ArrayList();
                for (int i5 = 0; i5 < ht7Var.getChildCount(); i5++) {
                    arrayList2.add(ht7Var.getChildAt(i5));
                }
                Collections.sort(arrayList2, new ns7(b));
                for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                    View view2 = (View) arrayList2.get(i6);
                    view2.animate().cancel();
                    view2.setAlpha(0.0f);
                    view2.setTranslationY(bm.M(24.0f));
                    view2.animate().alpha(1.0f).translationY(0.0f).setStartDelay(i6 * 40).setDuration(360L).setInterpolator(f73.h).start();
                }
                break;
            case 7:
                mg8 mg8Var = (mg8) this.b;
                if (mg8Var.getParentActivity() != null) {
                    int rotation = ((WindowManager) a.b.getSystemService("window")).getDefaultDisplay().getRotation();
                    mg8Var.n = (byte) 2;
                    if (!bm.R1() && (rotation == 3 || rotation == 1)) {
                        mg8Var.n = (byte) 4;
                    }
                    mg8Var.s.f();
                }
                dg9 dg9Var = ((mg8) this.b).r;
                if (dg9Var != null) {
                    dg9Var.getViewTreeObserver().removeOnPreDrawListener(this);
                    break;
                }
                break;
            case 8:
                PhotoViewer photoViewer = (PhotoViewer) this.b;
                photoViewer.w3.getViewTreeObserver().removeOnPreDrawListener(this);
                ImageView imageView = photoViewer.x3;
                if (imageView != null) {
                    if (photoViewer.J3) {
                        final Object[] objArr3 = objArr == true ? 1 : 0;
                        bm.g3(new Runnable(this) { // from class: hl8
                            public final /* synthetic */ jb b;

                            {
                                this.b = this;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b2 = objArr3;
                                jb jbVar = this.b;
                                switch (b2) {
                                    case 0:
                                        PhotoViewer photoViewer2 = (PhotoViewer) jbVar.b;
                                        photoViewer2.x3.setVisibility(4);
                                        photoViewer2.x3.setImageDrawable(null);
                                        Bitmap bitmap = photoViewer2.C3;
                                        if (bitmap != null) {
                                            bitmap.recycle();
                                            photoViewer2.C3 = null;
                                            break;
                                        }
                                        break;
                                    default:
                                        PhotoViewer photoViewer3 = (PhotoViewer) jbVar.b;
                                        if (photoViewer3.J3) {
                                            photoViewer3.P();
                                            break;
                                        }
                                        break;
                                }
                            }
                        }, 300L);
                    } else {
                        imageView.setVisibility(4);
                        photoViewer.x3.setImageDrawable(null);
                        Bitmap bitmap = photoViewer.C3;
                        if (bitmap != null) {
                            bitmap.recycle();
                            photoViewer.C3 = null;
                        }
                    }
                }
                bm.f3(new Runnable(this) { // from class: hl8
                    public final /* synthetic */ jb b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = b;
                        jb jbVar = this.b;
                        switch (b2) {
                            case 0:
                                PhotoViewer photoViewer2 = (PhotoViewer) jbVar.b;
                                photoViewer2.x3.setVisibility(4);
                                photoViewer2.x3.setImageDrawable(null);
                                Bitmap bitmap2 = photoViewer2.C3;
                                if (bitmap2 != null) {
                                    bitmap2.recycle();
                                    photoViewer2.C3 = null;
                                    break;
                                }
                                break;
                            default:
                                PhotoViewer photoViewer3 = (PhotoViewer) jbVar.b;
                                if (photoViewer3.J3) {
                                    photoViewer3.P();
                                    break;
                                }
                                break;
                        }
                    }
                });
                photoViewer.G3 = (byte) 0;
                break;
            case 9:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                if (profileActivity.fragmentView != null) {
                    RectF rectF = ProfileActivity.s7;
                    profileActivity.M1();
                    profileActivity.Z2(true);
                    profileActivity.fragmentView.getViewTreeObserver().removeOnPreDrawListener(this);
                    break;
                }
                break;
            case 10:
                y0c y0cVar = (y0c) ((qo3) this.b).b;
                y0cVar.getViewTreeObserver().removeOnPreDrawListener(this);
                y0cVar.getTransitionParams().e();
                y0cVar.getTransitionParams().a();
                y0cVar.getTransitionParams().h = true;
                y0cVar.getTransitionParams().L1 = 0.0f;
                ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat3.addUpdateListener(new tjb(this, (byte) 6));
                ofFloat3.addListener(new hcb(this, (byte) 12));
                ofFloat3.start();
                break;
            case 11:
                WallpapersListActivity wallpapersListActivity = (WallpapersListActivity) this.b;
                if (wallpapersListActivity.getParentActivity() != null) {
                    int rotation2 = ((WindowManager) a.b.getSystemService("window")).getDefaultDisplay().getRotation();
                    if (bm.R1()) {
                        wallpapersListActivity.O = (byte) 3;
                    } else if (rotation2 == 3 || rotation2 == 1) {
                        wallpapersListActivity.O = (byte) 5;
                    } else {
                        wallpapersListActivity.O = (byte) 3;
                    }
                    wallpapersListActivity.I0();
                }
                dg9 dg9Var2 = ((WallpapersListActivity) this.b).G;
                if (dg9Var2 != null) {
                    dg9Var2.getViewTreeObserver().removeOnPreDrawListener(this);
                    break;
                }
                break;
            default:
                k9d k9dVar = (k9d) ((gy5) this.b).b;
                k9dVar.n.getViewTreeObserver().removeOnPreDrawListener(this);
                ImageView imageView2 = k9dVar.e;
                if (imageView2 != null) {
                    imageView2.setVisibility(4);
                    k9dVar.e.setImageDrawable(null);
                    Bitmap bitmap2 = k9dVar.h;
                    if (bitmap2 != null) {
                        bitmap2.recycle();
                        k9dVar.h = null;
                    }
                }
                bm.f3(new z2d(this, (byte) 9));
                k9dVar.r = (byte) 0;
                break;
        }
        return true;
    }
}
