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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class gb implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ gb(Object obj, byte b) {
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
                } else if (!hbVar.b() || Math.abs(hbVar.i - height) < hm.L(20.0f)) {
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
                                z = hbVar instanceof s92;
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
                                    hm.d3(hbVar.h, 100L);
                                }
                            }
                        }
                        LaunchActivity launchActivity2 = LaunchActivity.H1;
                        if (launchActivity2 != null) {
                        }
                        z = hbVar instanceof s92;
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
                x81 x81Var = (x81) this.b;
                FrameLayout frameLayout2 = x81Var.c;
                if (!x81Var.E) {
                    float max = Math.max(0.0f, x81Var.y - x81Var.getY());
                    if (frameLayout2.getTranslationY() != max) {
                        frameLayout2.setTranslationY(max);
                        break;
                    }
                }
                break;
            case 2:
                ((iw3) this.b).a.m1.getViewTreeObserver().removeOnPreDrawListener(this);
                break;
            case 3:
                ((b91) this.b).invalidate();
                break;
            case 4:
                mc5 mc5Var = (mc5) this.b;
                pc5 pc5Var = mc5Var.f;
                a91 a91Var = mc5Var.e;
                a91Var.getViewTreeObserver().removeOnPreDrawListener(this);
                a91Var.getLocationOnScreen(mc5Var.I);
                float f4 = mc5Var.s.x + mc5Var.S;
                rc5 rc5Var = mc5Var.W;
                float measuredWidth = ((rc5Var.getMeasuredWidth() / 2.0f) + f4) - r0[0];
                float measuredWidth2 = ((rc5Var.getMeasuredWidth() / 2.0f) + (mc5Var.s.y + mc5Var.T)) - r0[1];
                Object[] objArr3 = measuredWidth2 - ((float) hm.L(61.0f)) > 0.0f && ((float) hm.L(61.0f)) + measuredWidth2 < ((float) a91Var.getMeasuredHeight());
                if (hm.L(61.0f) + measuredWidth + pc5Var.getMeasuredWidth() >= a91Var.getMeasuredWidth() - hm.L(16.0f) || objArr3 != true) {
                    if ((measuredWidth - hm.L(61.0f)) - pc5Var.getMeasuredWidth() <= hm.L(16.0f) || objArr3 != true) {
                        if (measuredWidth2 > a91Var.getMeasuredHeight() * 0.3f) {
                            float measuredWidth3 = measuredWidth / a91Var.getMeasuredWidth();
                            float L = hm.L(40.0f) / pc5Var.getMeasuredWidth();
                            pc5Var.setTranslationX((int) (measuredWidth - (pc5Var.getMeasuredWidth() * Math.max(L, Math.min(measuredWidth3, 1.0f - L)))));
                            pc5Var.setTranslationY((int) ((measuredWidth2 - pc5Var.getMeasuredHeight()) - hm.L(61.0f)));
                            pc5Var.a(measuredWidth, measuredWidth2, 3);
                            break;
                        } else {
                            float measuredWidth4 = measuredWidth / a91Var.getMeasuredWidth();
                            float L2 = hm.L(40.0f) / pc5Var.getMeasuredWidth();
                            pc5Var.setTranslationX((int) (measuredWidth - (pc5Var.getMeasuredWidth() * Math.max(L2, Math.min(measuredWidth4, 1.0f - L2)))));
                            pc5Var.setTranslationY((int) (hm.L(61.0f) + measuredWidth2));
                            pc5Var.a(measuredWidth, measuredWidth2, 2);
                            break;
                        }
                    } else {
                        float L3 = hm.L(40.0f) / pc5Var.getMeasuredHeight();
                        float max2 = Math.max(L3, Math.min(measuredWidth2 / a91Var.getMeasuredHeight(), 1.0f - L3));
                        pc5Var.setTranslationX((int) ((measuredWidth - hm.L(61.0f)) - pc5Var.getMeasuredWidth()));
                        pc5Var.setTranslationY((int) (measuredWidth2 - (pc5Var.getMeasuredHeight() * max2)));
                        pc5Var.a(measuredWidth, measuredWidth2, 1);
                        break;
                    }
                } else {
                    pc5Var.setTranslationX(hm.L(61.0f) + measuredWidth);
                    float measuredHeight = measuredWidth2 / a91Var.getMeasuredHeight();
                    float L4 = hm.L(40.0f) / pc5Var.getMeasuredHeight();
                    pc5Var.setTranslationY((int) (measuredWidth2 - (pc5Var.getMeasuredHeight() * Math.max(L4, Math.min(measuredHeight, 1.0f - L4)))));
                    pc5Var.a(measuredWidth, measuredWidth2, 0);
                    break;
                }
                break;
            case 5:
                View view2 = ((un5) this.b).fragmentView;
                if (view2 != null) {
                    view2.getViewTreeObserver().removeOnPreDrawListener(this);
                    int rotation = ((WindowManager) a.b.getSystemService("window")).getDefaultDisplay().getRotation();
                    if (rotation == 3 || rotation == 1) {
                        ((un5) this.b).f.setOrientation(0);
                    } else {
                        ((un5) this.b).f.setOrientation(1);
                    }
                    View view3 = ((un5) this.b).fragmentView;
                    view3.setPadding(view3.getPaddingLeft(), 0, ((un5) this.b).fragmentView.getPaddingRight(), ((un5) this.b).fragmentView.getPaddingBottom());
                    break;
                }
                break;
            case 6:
                ((b91) this.b).invalidate();
                break;
            case 7:
                no7 no7Var = (no7) this.b;
                no7Var.getViewTreeObserver().removeOnPreDrawListener(this);
                ArrayList arrayList2 = new ArrayList();
                for (int i5 = 0; i5 < no7Var.getChildCount(); i5++) {
                    arrayList2.add(no7Var.getChildAt(i5));
                }
                Collections.sort(arrayList2, new jo7(objArr == true ? 1 : 0));
                for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                    View view4 = (View) arrayList2.get(i6);
                    view4.animate().cancel();
                    view4.setAlpha(0.0f);
                    view4.setTranslationY(hm.L(24.0f));
                    view4.animate().alpha(1.0f).translationY(0.0f).setStartDelay(i6 * 40).setDuration(360L).setInterpolator(r53.h).start();
                }
                break;
            case 8:
                fa8 fa8Var = (fa8) this.b;
                if (fa8Var.getParentActivity() != null) {
                    int rotation2 = ((WindowManager) a.b.getSystemService("window")).getDefaultDisplay().getRotation();
                    fa8Var.n = (byte) 2;
                    if (!hm.O1() && (rotation2 == 3 || rotation2 == 1)) {
                        fa8Var.n = (byte) 4;
                    }
                    fa8Var.s.f();
                }
                u99 u99Var = ((fa8) this.b).r;
                if (u99Var != null) {
                    u99Var.getViewTreeObserver().removeOnPreDrawListener(this);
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
                        hm.d3(new Runnable(this) { // from class: ye8
                            public final /* synthetic */ gb b;

                            {
                                this.b = this;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b2 = objArr4;
                                gb gbVar = this.b;
                                switch (b2) {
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
                hm.c3(new Runnable(this) { // from class: ye8
                    public final /* synthetic */ gb b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = b;
                        gb gbVar = this.b;
                        switch (b2) {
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
                    RectF rectF = ProfileActivity.e7;
                    profileActivity.H1();
                    profileActivity.Q2(true);
                    profileActivity.fragmentView.getViewTreeObserver().removeOnPreDrawListener(this);
                    break;
                }
                break;
            case 11:
                utb utbVar = (utb) ((fn3) this.b).b;
                utbVar.getViewTreeObserver().removeOnPreDrawListener(this);
                utbVar.getTransitionParams().e();
                utbVar.getTransitionParams().a();
                utbVar.getTransitionParams().h = true;
                utbVar.getTransitionParams().L1 = 0.0f;
                ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat3.addUpdateListener(new pia(this, (byte) 26));
                ofFloat3.addListener(new ocb(this, (byte) 4));
                ofFloat3.start();
                break;
            case 12:
                WallpapersListActivity wallpapersListActivity = (WallpapersListActivity) this.b;
                if (wallpapersListActivity.getParentActivity() != null) {
                    int rotation3 = ((WindowManager) a.b.getSystemService("window")).getDefaultDisplay().getRotation();
                    if (hm.O1()) {
                        wallpapersListActivity.O = (byte) 3;
                    } else if (rotation3 == 3 || rotation3 == 1) {
                        wallpapersListActivity.O = (byte) 5;
                    } else {
                        wallpapersListActivity.O = (byte) 3;
                    }
                    wallpapersListActivity.H0();
                }
                u99 u99Var2 = ((WallpapersListActivity) this.b).G;
                if (u99Var2 != null) {
                    u99Var2.getViewTreeObserver().removeOnPreDrawListener(this);
                    break;
                }
                break;
            default:
                p1d p1dVar = (p1d) ((rt5) this.b).b;
                p1dVar.n.getViewTreeObserver().removeOnPreDrawListener(this);
                ImageView imageView2 = p1dVar.e;
                if (imageView2 != null) {
                    imageView2.setVisibility(4);
                    p1dVar.e.setImageDrawable(null);
                    Bitmap bitmap2 = p1dVar.h;
                    if (bitmap2 != null) {
                        bitmap2.recycle();
                        p1dVar.h = null;
                    }
                }
                hm.c3(new boc(this, (byte) 23));
                p1dVar.r = (byte) 0;
                break;
        }
        return true;
    }
}
