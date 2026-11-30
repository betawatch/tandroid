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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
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
                                z = gbVar instanceof v82;
                                if (!z) {
                                    gbVar.h(Math.max(i3, height + expandedHeight));
                                }
                                gbVar.d.requestLayout();
                                gbVar.g(height, z2);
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
                        z = gbVar instanceof v82;
                        if (!z) {
                        }
                        gbVar.d.requestLayout();
                        gbVar.g(height, z2);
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
                ((mv3) this.b).a.m1.getViewTreeObserver().removeOnPreDrawListener(this);
                break;
            case 3:
                ((b81) this.b).invalidate();
                break;
            case 4:
                pb5 pb5Var = (pb5) this.b;
                tb5 tb5Var = pb5Var.f;
                a81 a81Var = pb5Var.e;
                a81Var.getViewTreeObserver().removeOnPreDrawListener(this);
                a81Var.getLocationOnScreen(pb5Var.I);
                float f4 = pb5Var.s.x + pb5Var.S;
                vb5 vb5Var = pb5Var.W;
                float measuredWidth = ((vb5Var.getMeasuredWidth() / 2.0f) + f4) - r0[0];
                float measuredWidth2 = ((vb5Var.getMeasuredWidth() / 2.0f) + (pb5Var.s.y + pb5Var.T)) - r0[1];
                Object[] objArr3 = measuredWidth2 - ((float) gl.M(61.0f)) > 0.0f && ((float) gl.M(61.0f)) + measuredWidth2 < ((float) a81Var.getMeasuredHeight());
                if (gl.M(61.0f) + measuredWidth + tb5Var.getMeasuredWidth() >= a81Var.getMeasuredWidth() - gl.M(16.0f) || objArr3 != true) {
                    if ((measuredWidth - gl.M(61.0f)) - tb5Var.getMeasuredWidth() <= gl.M(16.0f) || objArr3 != true) {
                        if (measuredWidth2 > a81Var.getMeasuredHeight() * 0.3f) {
                            float measuredWidth3 = measuredWidth / a81Var.getMeasuredWidth();
                            float M = gl.M(40.0f) / tb5Var.getMeasuredWidth();
                            tb5Var.setTranslationX((int) (measuredWidth - (tb5Var.getMeasuredWidth() * Math.max(M, Math.min(measuredWidth3, 1.0f - M)))));
                            tb5Var.setTranslationY((int) ((measuredWidth2 - tb5Var.getMeasuredHeight()) - gl.M(61.0f)));
                            tb5Var.a(measuredWidth, measuredWidth2, 3);
                            break;
                        } else {
                            float measuredWidth4 = measuredWidth / a81Var.getMeasuredWidth();
                            float M2 = gl.M(40.0f) / tb5Var.getMeasuredWidth();
                            tb5Var.setTranslationX((int) (measuredWidth - (tb5Var.getMeasuredWidth() * Math.max(M2, Math.min(measuredWidth4, 1.0f - M2)))));
                            tb5Var.setTranslationY((int) (gl.M(61.0f) + measuredWidth2));
                            tb5Var.a(measuredWidth, measuredWidth2, 2);
                            break;
                        }
                    } else {
                        float M3 = gl.M(40.0f) / tb5Var.getMeasuredHeight();
                        float max2 = Math.max(M3, Math.min(measuredWidth2 / a81Var.getMeasuredHeight(), 1.0f - M3));
                        tb5Var.setTranslationX((int) ((measuredWidth - gl.M(61.0f)) - tb5Var.getMeasuredWidth()));
                        tb5Var.setTranslationY((int) (measuredWidth2 - (tb5Var.getMeasuredHeight() * max2)));
                        tb5Var.a(measuredWidth, measuredWidth2, 1);
                        break;
                    }
                } else {
                    tb5Var.setTranslationX(gl.M(61.0f) + measuredWidth);
                    float measuredHeight = measuredWidth2 / a81Var.getMeasuredHeight();
                    float M4 = gl.M(40.0f) / tb5Var.getMeasuredHeight();
                    tb5Var.setTranslationY((int) (measuredWidth2 - (tb5Var.getMeasuredHeight() * Math.max(M4, Math.min(measuredHeight, 1.0f - M4)))));
                    tb5Var.a(measuredWidth, measuredWidth2, 0);
                    break;
                }
                break;
            case 5:
                View view2 = ((zm5) this.b).fragmentView;
                if (view2 != null) {
                    view2.getViewTreeObserver().removeOnPreDrawListener(this);
                    int rotation = ((WindowManager) a.b.getSystemService("window")).getDefaultDisplay().getRotation();
                    if (rotation == 3 || rotation == 1) {
                        ((zm5) this.b).f.setOrientation(0);
                    } else {
                        ((zm5) this.b).f.setOrientation(1);
                    }
                    View view3 = ((zm5) this.b).fragmentView;
                    view3.setPadding(view3.getPaddingLeft(), 0, ((zm5) this.b).fragmentView.getPaddingRight(), ((zm5) this.b).fragmentView.getPaddingBottom());
                    break;
                }
                break;
            case 6:
                ((b81) this.b).invalidate();
                break;
            case 7:
                vn7 vn7Var = (vn7) this.b;
                vn7Var.getViewTreeObserver().removeOnPreDrawListener(this);
                ArrayList arrayList2 = new ArrayList();
                for (int i5 = 0; i5 < vn7Var.getChildCount(); i5++) {
                    arrayList2.add(vn7Var.getChildAt(i5));
                }
                Collections.sort(arrayList2, new sn7(objArr == true ? 1 : 0));
                for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                    View view4 = (View) arrayList2.get(i6);
                    view4.animate().cancel();
                    view4.setAlpha(0.0f);
                    view4.setTranslationY(gl.M(24.0f));
                    view4.animate().alpha(1.0f).translationY(0.0f).setStartDelay(i6 * 40).setDuration(360L).setInterpolator(t43.h).start();
                }
                break;
            case 8:
                u98 u98Var = (u98) this.b;
                if (u98Var.getParentActivity() != null) {
                    int rotation2 = ((WindowManager) a.b.getSystemService("window")).getDefaultDisplay().getRotation();
                    u98Var.f = (byte) 2;
                    if (!gl.P1() && (rotation2 == 3 || rotation2 == 1)) {
                        u98Var.f = (byte) 4;
                    }
                    u98Var.n.f();
                }
                l99 l99Var = ((u98) this.b).h;
                if (l99Var != null) {
                    l99Var.getViewTreeObserver().removeOnPreDrawListener(this);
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
                        gl.e3(new Runnable(this) { // from class: oe8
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
                gl.d3(new Runnable(this) { // from class: oe8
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
                htb htbVar = (htb) ((im3) this.b).b;
                htbVar.getViewTreeObserver().removeOnPreDrawListener(this);
                htbVar.getTransitionParams().e();
                htbVar.getTransitionParams().a();
                htbVar.getTransitionParams().h = true;
                htbVar.getTransitionParams().L1 = 0.0f;
                ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat3.addUpdateListener(new hoa(this, (byte) 24));
                ofFloat3.addListener(new epb(this, (byte) 2));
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
                l99 l99Var2 = ((WallpapersListActivity) this.b).G;
                if (l99Var2 != null) {
                    l99Var2.getViewTreeObserver().removeOnPreDrawListener(this);
                    break;
                }
                break;
            default:
                e1d e1dVar = (e1d) ((ws5) this.b).b;
                e1dVar.n.getViewTreeObserver().removeOnPreDrawListener(this);
                ImageView imageView2 = e1dVar.e;
                if (imageView2 != null) {
                    imageView2.setVisibility(4);
                    e1dVar.e.setImageDrawable(null);
                    Bitmap bitmap2 = e1dVar.h;
                    if (bitmap2 != null) {
                        bitmap2.recycle();
                        e1dVar.h = null;
                    }
                }
                gl.d3(new snc(this, (byte) 21));
                e1dVar.r = (byte) 0;
                break;
        }
        return true;
    }
}
