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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class gb implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ gb(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0497  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x04af  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0513  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0520  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x04c4  */
    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onPreDraw() {
        boolean z;
        byte b = 24;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        final byte b2 = 1;
        switch (this.a) {
            case 0:
                hb hbVar = (hb) this.b;
                FrameLayout frameLayout = hbVar.a;
                int height = frameLayout.getHeight();
                int i = height - hbVar.i();
                int i2 = hbVar.i;
                if (i == i2 - hbVar.k || height == i2 || hbVar.m != null) {
                    if (hbVar.m == null) {
                        hbVar.i = height;
                        hbVar.j = hbVar.c.getHeight();
                        hbVar.k = hbVar.i();
                        hbVar.e = false;
                    }
                } else if (!hbVar.b() || Math.abs(hbVar.i - height) < hl.M(20.0f)) {
                    hbVar.i = height;
                    hbVar.j = hbVar.c.getHeight();
                    hbVar.k = hbVar.i();
                    hbVar.e = false;
                } else if (hbVar.i == -1 || hbVar.j != hbVar.c.getHeight()) {
                    hbVar.i = height;
                    hbVar.j = hbVar.c.getHeight();
                    hbVar.k = hbVar.i();
                    break;
                } else {
                    boolean z2 = height < hbVar.c.getBottom();
                    hbVar.s = z2;
                    int i3 = hbVar.i;
                    if (hbVar.v) {
                        hbVar.v = false;
                    } else if (hbVar.u) {
                        ValueAnimator valueAnimator = hbVar.m;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                        }
                        int i4 = hbVar.i();
                        ArrayList arrayList = hbVar.o;
                        arrayList.clear();
                        View view = frameLayout;
                        while (view != null) {
                            arrayList.add(view);
                            if (view != hbVar.d) {
                                view = view.getParent() instanceof View ? (View) view.getParent() : null;
                            } else {
                                LaunchActivity launchActivity = LaunchActivity.H1;
                                int expandedHeight = (launchActivity != null || launchActivity.O() == null) ? 0 : LaunchActivity.H1.O().getExpandedHeight();
                                z = hbVar instanceof w82;
                                if (!z) {
                                    hbVar.h(Math.max(i3, height + expandedHeight));
                                }
                                hbVar.d.requestLayout();
                                hbVar.g(height, z2);
                                float f = height - i3;
                                hbVar.f = true;
                                if (height <= i3) {
                                    float f2 = f - i4;
                                    if (!z) {
                                        frameLayout.setTranslationY(-f2);
                                    }
                                    hbVar.e(f2, 1.0f, z2);
                                    hbVar.p = -f2;
                                    hbVar.q = -expandedHeight;
                                    hbVar.r = true;
                                } else {
                                    if (!z) {
                                        frameLayout.setTranslationY(hbVar.k);
                                    }
                                    hbVar.e(-hbVar.k, 0.0f, z2);
                                    hbVar.q = -hbVar.k;
                                    hbVar.p = f;
                                    hbVar.r = false;
                                }
                                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                                hbVar.m = ofFloat;
                                hbVar.e = false;
                                ofFloat.addUpdateListener(new g0(hbVar, (byte) 4));
                                hbVar.m.addListener(new h0(hbVar, (byte) 5));
                                hbVar.m.setDuration(250L);
                                hbVar.m.setInterpolator(hb.w);
                                hbVar.n.d();
                                if (hbVar.g) {
                                    hbVar.m.start();
                                } else {
                                    hbVar.g = false;
                                    SystemClock.elapsedRealtime();
                                    hl.e3(hbVar.h, 100L);
                                }
                            }
                        }
                        LaunchActivity launchActivity2 = LaunchActivity.H1;
                        if (launchActivity2 != null) {
                        }
                        z = hbVar instanceof w82;
                        if (!z) {
                        }
                        hbVar.d.requestLayout();
                        hbVar.g(height, z2);
                        float f3 = height - i3;
                        hbVar.f = true;
                        if (height <= i3) {
                        }
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                        hbVar.m = ofFloat2;
                        hbVar.e = false;
                        ofFloat2.addUpdateListener(new g0(hbVar, (byte) 4));
                        hbVar.m.addListener(new h0(hbVar, (byte) 5));
                        hbVar.m.setDuration(250L);
                        hbVar.m.setInterpolator(hb.w);
                        hbVar.n.d();
                        if (hbVar.g) {
                        }
                    }
                    hbVar.i = height;
                    hbVar.j = hbVar.c.getHeight();
                    hbVar.k = hbVar.i();
                    break;
                }
                break;
            case 1:
                x71 x71Var = (x71) this.b;
                FrameLayout frameLayout2 = x71Var.c;
                if (!x71Var.E) {
                    float max = Math.max(0.0f, x71Var.y - x71Var.getY());
                    if (frameLayout2.getTranslationY() != max) {
                        frameLayout2.setTranslationY(max);
                        break;
                    }
                }
                break;
            case 2:
                ((pv3) this.b).a.m1.getViewTreeObserver().removeOnPreDrawListener(this);
                break;
            case 3:
                ((b81) this.b).invalidate();
                break;
            case 4:
                tc5 tc5Var = (tc5) this.b;
                xc5 xc5Var = tc5Var.f;
                a81 a81Var = tc5Var.e;
                a81Var.getViewTreeObserver().removeOnPreDrawListener(this);
                a81Var.getLocationOnScreen(tc5Var.I);
                float f4 = tc5Var.s.x + tc5Var.S;
                zc5 zc5Var = tc5Var.W;
                float measuredWidth = ((zc5Var.getMeasuredWidth() / 2.0f) + f4) - r0[0];
                float measuredWidth2 = ((zc5Var.getMeasuredWidth() / 2.0f) + (tc5Var.s.y + tc5Var.T)) - r0[1];
                Object[] objArr3 = measuredWidth2 - ((float) hl.M(61.0f)) > 0.0f && ((float) hl.M(61.0f)) + measuredWidth2 < ((float) a81Var.getMeasuredHeight());
                if (hl.M(61.0f) + measuredWidth + xc5Var.getMeasuredWidth() >= a81Var.getMeasuredWidth() - hl.M(16.0f) || objArr3 != true) {
                    if ((measuredWidth - hl.M(61.0f)) - xc5Var.getMeasuredWidth() <= hl.M(16.0f) || objArr3 != true) {
                        if (measuredWidth2 > a81Var.getMeasuredHeight() * 0.3f) {
                            float measuredWidth3 = measuredWidth / a81Var.getMeasuredWidth();
                            float M = hl.M(40.0f) / xc5Var.getMeasuredWidth();
                            xc5Var.setTranslationX((int) (measuredWidth - (xc5Var.getMeasuredWidth() * Math.max(M, Math.min(measuredWidth3, 1.0f - M)))));
                            xc5Var.setTranslationY((int) ((measuredWidth2 - xc5Var.getMeasuredHeight()) - hl.M(61.0f)));
                            xc5Var.a(measuredWidth, measuredWidth2, 3);
                            break;
                        } else {
                            float measuredWidth4 = measuredWidth / a81Var.getMeasuredWidth();
                            float M2 = hl.M(40.0f) / xc5Var.getMeasuredWidth();
                            xc5Var.setTranslationX((int) (measuredWidth - (xc5Var.getMeasuredWidth() * Math.max(M2, Math.min(measuredWidth4, 1.0f - M2)))));
                            xc5Var.setTranslationY((int) (hl.M(61.0f) + measuredWidth2));
                            xc5Var.a(measuredWidth, measuredWidth2, 2);
                            break;
                        }
                    } else {
                        float M3 = hl.M(40.0f) / xc5Var.getMeasuredHeight();
                        float max2 = Math.max(M3, Math.min(measuredWidth2 / a81Var.getMeasuredHeight(), 1.0f - M3));
                        xc5Var.setTranslationX((int) ((measuredWidth - hl.M(61.0f)) - xc5Var.getMeasuredWidth()));
                        xc5Var.setTranslationY((int) (measuredWidth2 - (xc5Var.getMeasuredHeight() * max2)));
                        xc5Var.a(measuredWidth, measuredWidth2, 1);
                        break;
                    }
                } else {
                    xc5Var.setTranslationX(hl.M(61.0f) + measuredWidth);
                    float measuredHeight = measuredWidth2 / a81Var.getMeasuredHeight();
                    float M4 = hl.M(40.0f) / xc5Var.getMeasuredHeight();
                    xc5Var.setTranslationY((int) (measuredWidth2 - (xc5Var.getMeasuredHeight() * Math.max(M4, Math.min(measuredHeight, 1.0f - M4)))));
                    xc5Var.a(measuredWidth, measuredWidth2, 0);
                    break;
                }
                break;
            case 5:
                View view2 = ((do5) this.b).fragmentView;
                if (view2 != null) {
                    view2.getViewTreeObserver().removeOnPreDrawListener(this);
                    int rotation = ((WindowManager) a.b.getSystemService("window")).getDefaultDisplay().getRotation();
                    if (rotation == 3 || rotation == 1) {
                        ((do5) this.b).f.setOrientation(0);
                    } else {
                        ((do5) this.b).f.setOrientation(1);
                    }
                    View view3 = ((do5) this.b).fragmentView;
                    view3.setPadding(view3.getPaddingLeft(), 0, ((do5) this.b).fragmentView.getPaddingRight(), ((do5) this.b).fragmentView.getPaddingBottom());
                    break;
                }
                break;
            case 6:
                ((b81) this.b).invalidate();
                break;
            case 7:
                ap7 ap7Var = (ap7) this.b;
                ap7Var.getViewTreeObserver().removeOnPreDrawListener(this);
                ArrayList arrayList2 = new ArrayList();
                for (int i5 = 0; i5 < ap7Var.getChildCount(); i5++) {
                    arrayList2.add(ap7Var.getChildAt(i5));
                }
                Collections.sort(arrayList2, new xo7(objArr == true ? 1 : 0));
                for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                    View view4 = (View) arrayList2.get(i6);
                    view4.animate().cancel();
                    view4.setAlpha(0.0f);
                    view4.setTranslationY(hl.M(24.0f));
                    view4.animate().alpha(1.0f).translationY(0.0f).setStartDelay(i6 * 40).setDuration(360L).setInterpolator(v43.h).start();
                }
                break;
            case 8:
                bb8 bb8Var = (bb8) this.b;
                if (bb8Var.getParentActivity() != null) {
                    int rotation2 = ((WindowManager) a.b.getSystemService("window")).getDefaultDisplay().getRotation();
                    bb8Var.n = (byte) 2;
                    if (!hl.P1() && (rotation2 == 3 || rotation2 == 1)) {
                        bb8Var.n = (byte) 4;
                    }
                    bb8Var.s.f();
                }
                ra9 ra9Var = ((bb8) this.b).r;
                if (ra9Var != null) {
                    ra9Var.getViewTreeObserver().removeOnPreDrawListener(this);
                    break;
                }
                break;
            case 9:
                PhotoViewer photoViewer = (PhotoViewer) this.b;
                photoViewer.w3.getViewTreeObserver().removeOnPreDrawListener(this);
                ImageView imageView = photoViewer.x3;
                if (imageView != null) {
                    if (photoViewer.J3) {
                        final Object[] objArr4 = objArr2 == true ? 1 : 0;
                        hl.e3(new Runnable(this) { // from class: wf8
                            public final /* synthetic */ gb b;

                            {
                                this.b = this;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b3 = objArr4;
                                gb gbVar = this.b;
                                switch (b3) {
                                    case 0:
                                        PhotoViewer photoViewer2 = (PhotoViewer) gbVar.b;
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
                                        PhotoViewer photoViewer3 = (PhotoViewer) gbVar.b;
                                        if (photoViewer3.J3) {
                                            photoViewer3.O();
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
                hl.d3(new Runnable(this) { // from class: wf8
                    public final /* synthetic */ gb b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        gb gbVar = this.b;
                        switch (b3) {
                            case 0:
                                PhotoViewer photoViewer2 = (PhotoViewer) gbVar.b;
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
                                PhotoViewer photoViewer3 = (PhotoViewer) gbVar.b;
                                if (photoViewer3.J3) {
                                    photoViewer3.O();
                                    break;
                                }
                                break;
                        }
                    }
                });
                photoViewer.G3 = (byte) 0;
                break;
            case 10:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                if (profileActivity.fragmentView != null) {
                    RectF rectF = ProfileActivity.Z6;
                    profileActivity.F1();
                    profileActivity.N2(true);
                    profileActivity.fragmentView.getViewTreeObserver().removeOnPreDrawListener(this);
                    break;
                }
                break;
            case 11:
                pub pubVar = (pub) ((km3) this.b).b;
                pubVar.getViewTreeObserver().removeOnPreDrawListener(this);
                pubVar.getTransitionParams().e();
                pubVar.getTransitionParams().a();
                pubVar.getTransitionParams().h = true;
                pubVar.getTransitionParams().L1 = 0.0f;
                ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat3.addUpdateListener(new opa(this, b));
                ofFloat3.addListener(new mqb(this, (byte) 2));
                ofFloat3.start();
                break;
            case 12:
                WallpapersListActivity wallpapersListActivity = (WallpapersListActivity) this.b;
                if (wallpapersListActivity.getParentActivity() != null) {
                    int rotation3 = ((WindowManager) a.b.getSystemService("window")).getDefaultDisplay().getRotation();
                    if (hl.P1()) {
                        wallpapersListActivity.O = (byte) 3;
                    } else if (rotation3 == 3 || rotation3 == 1) {
                        wallpapersListActivity.O = (byte) 5;
                    } else {
                        wallpapersListActivity.O = (byte) 3;
                    }
                    wallpapersListActivity.G0();
                }
                ra9 ra9Var2 = ((WallpapersListActivity) this.b).G;
                if (ra9Var2 != null) {
                    ra9Var2.getViewTreeObserver().removeOnPreDrawListener(this);
                    break;
                }
                break;
            default:
                w2d w2dVar = (w2d) ((zt5) this.b).b;
                w2dVar.n.getViewTreeObserver().removeOnPreDrawListener(this);
                ImageView imageView2 = w2dVar.e;
                if (imageView2 != null) {
                    imageView2.setVisibility(4);
                    w2dVar.e.setImageDrawable(null);
                    Bitmap bitmap2 = w2dVar.h;
                    if (bitmap2 != null) {
                        bitmap2.recycle();
                        w2dVar.h = null;
                    }
                }
                hl.d3(new zoc(this, (byte) 24));
                w2dVar.r = (byte) 0;
                break;
        }
        return true;
    }
}
