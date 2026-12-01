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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class fb implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ fb(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0499  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x04b1  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0515  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0522  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x04c6  */
    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onPreDraw() {
        boolean z;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        final byte b = 1;
        switch (this.a) {
            case 0:
                gb gbVar = (gb) this.b;
                FrameLayout frameLayout = gbVar.a;
                int height = frameLayout.getHeight();
                int i = height - gbVar.i();
                int i2 = gbVar.i;
                if (i == i2 - gbVar.k || height == i2 || gbVar.m != null) {
                    if (gbVar.m == null) {
                        gbVar.i = height;
                        gbVar.j = gbVar.c.getHeight();
                        gbVar.k = gbVar.i();
                        gbVar.e = false;
                    }
                } else if (!gbVar.b() || Math.abs(gbVar.i - height) < gl.M(20.0f)) {
                    gbVar.i = height;
                    gbVar.j = gbVar.c.getHeight();
                    gbVar.k = gbVar.i();
                    gbVar.e = false;
                } else if (gbVar.i == -1 || gbVar.j != gbVar.c.getHeight()) {
                    gbVar.i = height;
                    gbVar.j = gbVar.c.getHeight();
                    gbVar.k = gbVar.i();
                    break;
                } else {
                    boolean z2 = height < gbVar.c.getBottom();
                    gbVar.s = z2;
                    int i3 = gbVar.i;
                    if (gbVar.v) {
                        gbVar.v = false;
                    } else if (gbVar.u) {
                        ValueAnimator valueAnimator = gbVar.m;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                        }
                        int i4 = gbVar.i();
                        ArrayList arrayList = gbVar.o;
                        arrayList.clear();
                        View view = frameLayout;
                        while (view != null) {
                            arrayList.add(view);
                            if (view != gbVar.d) {
                                view = view.getParent() instanceof View ? (View) view.getParent() : null;
                            } else {
                                LaunchActivity launchActivity = LaunchActivity.H1;
                                int expandedHeight = (launchActivity != null || launchActivity.O() == null) ? 0 : LaunchActivity.H1.O().getExpandedHeight();
                                z = gbVar instanceof q92;
                                if (!z) {
                                    gbVar.h(Math.max(i3, height + expandedHeight));
                                }
                                gbVar.d.requestLayout();
                                gbVar.g(z2);
                                float f = height - i3;
                                gbVar.f = true;
                                if (height <= i3) {
                                    float f2 = f - i4;
                                    if (!z) {
                                        frameLayout.setTranslationY(-f2);
                                    }
                                    gbVar.e(f2, 1.0f, z2);
                                    gbVar.p = -f2;
                                    gbVar.q = -expandedHeight;
                                    gbVar.r = true;
                                } else {
                                    if (!z) {
                                        frameLayout.setTranslationY(gbVar.k);
                                    }
                                    gbVar.e(-gbVar.k, 0.0f, z2);
                                    gbVar.q = -gbVar.k;
                                    gbVar.p = f;
                                    gbVar.r = false;
                                }
                                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                                gbVar.m = ofFloat;
                                gbVar.e = false;
                                ofFloat.addUpdateListener(new g0(gbVar, (byte) 4));
                                gbVar.m.addListener(new h0(gbVar, (byte) 5));
                                gbVar.m.setDuration(250L);
                                gbVar.m.setInterpolator(gb.w);
                                gbVar.n.d();
                                if (gbVar.g) {
                                    gbVar.m.start();
                                } else {
                                    gbVar.g = false;
                                    SystemClock.elapsedRealtime();
                                    gl.e3(gbVar.h, 100L);
                                }
                            }
                        }
                        LaunchActivity launchActivity2 = LaunchActivity.H1;
                        if (launchActivity2 != null) {
                        }
                        z = gbVar instanceof q92;
                        if (!z) {
                        }
                        gbVar.d.requestLayout();
                        gbVar.g(z2);
                        float f3 = height - i3;
                        gbVar.f = true;
                        if (height <= i3) {
                        }
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                        gbVar.m = ofFloat2;
                        gbVar.e = false;
                        ofFloat2.addUpdateListener(new g0(gbVar, (byte) 4));
                        gbVar.m.addListener(new h0(gbVar, (byte) 5));
                        gbVar.m.setDuration(250L);
                        gbVar.m.setInterpolator(gb.w);
                        gbVar.n.d();
                        if (gbVar.g) {
                        }
                    }
                    gbVar.i = height;
                    gbVar.j = gbVar.c.getHeight();
                    gbVar.k = gbVar.i();
                    break;
                }
                break;
            case 1:
                i81 i81Var = (i81) this.b;
                FrameLayout frameLayout2 = i81Var.c;
                if (!i81Var.E) {
                    float max = Math.max(0.0f, i81Var.y - i81Var.getY());
                    if (frameLayout2.getTranslationY() != max) {
                        frameLayout2.setTranslationY(max);
                        break;
                    }
                }
                break;
            case 2:
                ((nw3) this.b).a.i1.getViewTreeObserver().removeOnPreDrawListener(this);
                break;
            case 3:
                ((m81) this.b).invalidate();
                break;
            case 4:
                sd5 sd5Var = (sd5) this.b;
                wd5 wd5Var = sd5Var.f;
                l81 l81Var = sd5Var.e;
                l81Var.getViewTreeObserver().removeOnPreDrawListener(this);
                l81Var.getLocationOnScreen(sd5Var.I);
                float f4 = sd5Var.s.x + sd5Var.S;
                yd5 yd5Var = sd5Var.W;
                float measuredWidth = ((yd5Var.getMeasuredWidth() / 2.0f) + f4) - r0[0];
                float measuredWidth2 = ((yd5Var.getMeasuredWidth() / 2.0f) + (sd5Var.s.y + sd5Var.T)) - r0[1];
                Object[] objArr3 = measuredWidth2 - ((float) gl.M(61.0f)) > 0.0f && ((float) gl.M(61.0f)) + measuredWidth2 < ((float) l81Var.getMeasuredHeight());
                if (gl.M(61.0f) + measuredWidth + wd5Var.getMeasuredWidth() >= l81Var.getMeasuredWidth() - gl.M(16.0f) || objArr3 != true) {
                    if ((measuredWidth - gl.M(61.0f)) - wd5Var.getMeasuredWidth() <= gl.M(16.0f) || objArr3 != true) {
                        if (measuredWidth2 > l81Var.getMeasuredHeight() * 0.3f) {
                            float measuredWidth3 = measuredWidth / l81Var.getMeasuredWidth();
                            float M = gl.M(40.0f) / wd5Var.getMeasuredWidth();
                            wd5Var.setTranslationX((int) (measuredWidth - (wd5Var.getMeasuredWidth() * Math.max(M, Math.min(measuredWidth3, 1.0f - M)))));
                            wd5Var.setTranslationY((int) ((measuredWidth2 - wd5Var.getMeasuredHeight()) - gl.M(61.0f)));
                            wd5Var.a(measuredWidth, measuredWidth2, 3);
                            break;
                        } else {
                            float measuredWidth4 = measuredWidth / l81Var.getMeasuredWidth();
                            float M2 = gl.M(40.0f) / wd5Var.getMeasuredWidth();
                            wd5Var.setTranslationX((int) (measuredWidth - (wd5Var.getMeasuredWidth() * Math.max(M2, Math.min(measuredWidth4, 1.0f - M2)))));
                            wd5Var.setTranslationY((int) (gl.M(61.0f) + measuredWidth2));
                            wd5Var.a(measuredWidth, measuredWidth2, 2);
                            break;
                        }
                    } else {
                        float M3 = gl.M(40.0f) / wd5Var.getMeasuredHeight();
                        float max2 = Math.max(M3, Math.min(measuredWidth2 / l81Var.getMeasuredHeight(), 1.0f - M3));
                        wd5Var.setTranslationX((int) ((measuredWidth - gl.M(61.0f)) - wd5Var.getMeasuredWidth()));
                        wd5Var.setTranslationY((int) (measuredWidth2 - (wd5Var.getMeasuredHeight() * max2)));
                        wd5Var.a(measuredWidth, measuredWidth2, 1);
                        break;
                    }
                } else {
                    wd5Var.setTranslationX(gl.M(61.0f) + measuredWidth);
                    float measuredHeight = measuredWidth2 / l81Var.getMeasuredHeight();
                    float M4 = gl.M(40.0f) / wd5Var.getMeasuredHeight();
                    wd5Var.setTranslationY((int) (measuredWidth2 - (wd5Var.getMeasuredHeight() * Math.max(M4, Math.min(measuredHeight, 1.0f - M4)))));
                    wd5Var.a(measuredWidth, measuredWidth2, 0);
                    break;
                }
                break;
            case 5:
                View view2 = ((ap5) this.b).fragmentView;
                if (view2 != null) {
                    view2.getViewTreeObserver().removeOnPreDrawListener(this);
                    int rotation = ((WindowManager) a.b.getSystemService("window")).getDefaultDisplay().getRotation();
                    if (rotation == 3 || rotation == 1) {
                        ((ap5) this.b).f.setOrientation(0);
                    } else {
                        ((ap5) this.b).f.setOrientation(1);
                    }
                    View view3 = ((ap5) this.b).fragmentView;
                    view3.setPadding(view3.getPaddingLeft(), 0, ((ap5) this.b).fragmentView.getPaddingRight(), ((ap5) this.b).fragmentView.getPaddingBottom());
                    break;
                }
                break;
            case 6:
                ((m81) this.b).invalidate();
                break;
            case 7:
                cq7 cq7Var = (cq7) this.b;
                cq7Var.getViewTreeObserver().removeOnPreDrawListener(this);
                ArrayList arrayList2 = new ArrayList();
                for (int i5 = 0; i5 < cq7Var.getChildCount(); i5++) {
                    arrayList2.add(cq7Var.getChildAt(i5));
                }
                Collections.sort(arrayList2, new yp7(objArr == true ? 1 : 0));
                for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                    View view4 = (View) arrayList2.get(i6);
                    view4.animate().cancel();
                    view4.setAlpha(0.0f);
                    view4.setTranslationY(gl.M(24.0f));
                    view4.animate().alpha(1.0f).translationY(0.0f).setStartDelay(i6 * 40).setDuration(360L).setInterpolator(q53.h).start();
                }
                break;
            case 8:
                fc8 fc8Var = (fc8) this.b;
                if (fc8Var.getParentActivity() != null) {
                    int rotation2 = ((WindowManager) a.b.getSystemService("window")).getDefaultDisplay().getRotation();
                    fc8Var.n = (byte) 2;
                    if (!gl.P1() && (rotation2 == 3 || rotation2 == 1)) {
                        fc8Var.n = (byte) 4;
                    }
                    fc8Var.s.f();
                }
                tb9 tb9Var = ((fc8) this.b).r;
                if (tb9Var != null) {
                    tb9Var.getViewTreeObserver().removeOnPreDrawListener(this);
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
                        gl.e3(new Runnable(this) { // from class: ah8
                            public final /* synthetic */ fb b;

                            {
                                this.b = this;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b2 = objArr4;
                                fb fbVar = this.b;
                                switch (b2) {
                                    case 0:
                                        PhotoViewer photoViewer2 = (PhotoViewer) fbVar.b;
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
                                        PhotoViewer photoViewer3 = (PhotoViewer) fbVar.b;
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
                gl.d3(new Runnable(this) { // from class: ah8
                    public final /* synthetic */ fb b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = b;
                        fb fbVar = this.b;
                        switch (b2) {
                            case 0:
                                PhotoViewer photoViewer2 = (PhotoViewer) fbVar.b;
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
                                PhotoViewer photoViewer3 = (PhotoViewer) fbVar.b;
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
                uvb uvbVar = (uvb) ((dn3) this.b).b;
                uvbVar.getViewTreeObserver().removeOnPreDrawListener(this);
                uvbVar.getTransitionParams().e();
                uvbVar.getTransitionParams().a();
                uvbVar.getTransitionParams().h = true;
                uvbVar.getTransitionParams().L1 = 0.0f;
                ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat3.addUpdateListener(new mia(this, (byte) 28));
                ofFloat3.addListener(new qeb(this, (byte) 4));
                ofFloat3.start();
                break;
            case 12:
                WallpapersListActivity wallpapersListActivity = (WallpapersListActivity) this.b;
                if (wallpapersListActivity.getParentActivity() != null) {
                    int rotation3 = ((WindowManager) a.b.getSystemService("window")).getDefaultDisplay().getRotation();
                    if (gl.P1()) {
                        wallpapersListActivity.O = (byte) 3;
                    } else if (rotation3 == 3 || rotation3 == 1) {
                        wallpapersListActivity.O = (byte) 5;
                    } else {
                        wallpapersListActivity.O = (byte) 3;
                    }
                    wallpapersListActivity.G0();
                }
                tb9 tb9Var2 = ((WallpapersListActivity) this.b).G;
                if (tb9Var2 != null) {
                    tb9Var2.getViewTreeObserver().removeOnPreDrawListener(this);
                    break;
                }
                break;
            default:
                z3d z3dVar = (z3d) ((xu5) this.b).b;
                z3dVar.n.getViewTreeObserver().removeOnPreDrawListener(this);
                ImageView imageView2 = z3dVar.e;
                if (imageView2 != null) {
                    imageView2.setVisibility(4);
                    z3dVar.e.setImageDrawable(null);
                    Bitmap bitmap2 = z3dVar.h;
                    if (bitmap2 != null) {
                        bitmap2.recycle();
                        z3dVar.h = null;
                    }
                }
                gl.d3(new kpc(this, (byte) 26));
                z3dVar.r = (byte) 0;
                break;
        }
        return true;
    }
}
