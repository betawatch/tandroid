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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class hb implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ hb(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:142:0x042e  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0446  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x04aa  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x04b7  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x045b  */
    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onPreDraw() {
        boolean z;
        byte b = 3;
        Object[] objArr = 0;
        final byte b2 = 1;
        switch (this.a) {
            case 0:
                ib ibVar = (ib) this.b;
                FrameLayout frameLayout = ibVar.a;
                int height = frameLayout.getHeight();
                int i = height - ibVar.i();
                int i2 = ibVar.i;
                if (i == i2 - ibVar.k || height == i2 || ibVar.m != null) {
                    if (ibVar.m == null) {
                        ibVar.i = height;
                        ibVar.j = ibVar.c.getHeight();
                        ibVar.k = ibVar.i();
                        ibVar.e = false;
                    }
                } else if (!ibVar.b() || Math.abs(ibVar.i - height) < nm.M(20.0f)) {
                    ibVar.i = height;
                    ibVar.j = ibVar.c.getHeight();
                    ibVar.k = ibVar.i();
                    ibVar.e = false;
                } else if (ibVar.i == -1 || ibVar.j != ibVar.c.getHeight()) {
                    ibVar.i = height;
                    ibVar.j = ibVar.c.getHeight();
                    ibVar.k = ibVar.i();
                    break;
                } else {
                    boolean z2 = height < ibVar.c.getBottom();
                    ibVar.s = z2;
                    int i3 = ibVar.i;
                    if (ibVar.v) {
                        ibVar.v = false;
                    } else if (ibVar.u) {
                        ValueAnimator valueAnimator = ibVar.m;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                        }
                        int i4 = ibVar.i();
                        ArrayList arrayList = ibVar.o;
                        arrayList.clear();
                        View view = frameLayout;
                        while (view != null) {
                            arrayList.add(view);
                            if (view != ibVar.d) {
                                view = view.getParent() instanceof View ? (View) view.getParent() : null;
                            } else {
                                LaunchActivity launchActivity = LaunchActivity.N1;
                                int expandedHeight = (launchActivity != null || launchActivity.P() == null) ? 0 : LaunchActivity.N1.P().getExpandedHeight();
                                z = ibVar instanceof ha2;
                                if (!z) {
                                    ibVar.h(Math.max(i3, height + expandedHeight));
                                }
                                ibVar.d.requestLayout();
                                ibVar.g(z2);
                                float f = height - i3;
                                ibVar.f = true;
                                if (height <= i3) {
                                    float f2 = f - i4;
                                    if (!z) {
                                        frameLayout.setTranslationY(-f2);
                                    }
                                    ibVar.e(f2, 1.0f, z2);
                                    ibVar.p = -f2;
                                    ibVar.q = -expandedHeight;
                                    ibVar.r = true;
                                } else {
                                    if (!z) {
                                        frameLayout.setTranslationY(ibVar.k);
                                    }
                                    ibVar.e(-ibVar.k, 0.0f, z2);
                                    ibVar.q = -ibVar.k;
                                    ibVar.p = f;
                                    ibVar.r = false;
                                }
                                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                                ibVar.m = ofFloat;
                                ibVar.e = false;
                                ofFloat.addUpdateListener(new f0(ibVar, (byte) 4));
                                ibVar.m.addListener(new g0(ibVar, (byte) 5));
                                ibVar.m.setDuration(250L);
                                ibVar.m.setInterpolator(ib.w);
                                ibVar.n.d();
                                if (ibVar.g) {
                                    ibVar.m.start();
                                } else {
                                    ibVar.g = false;
                                    SystemClock.elapsedRealtime();
                                    nm.i3(ibVar.h, 100L);
                                }
                            }
                        }
                        LaunchActivity launchActivity2 = LaunchActivity.N1;
                        if (launchActivity2 != null) {
                        }
                        z = ibVar instanceof ha2;
                        if (!z) {
                        }
                        ibVar.d.requestLayout();
                        ibVar.g(z2);
                        float f3 = height - i3;
                        ibVar.f = true;
                        if (height <= i3) {
                        }
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                        ibVar.m = ofFloat2;
                        ibVar.e = false;
                        ofFloat2.addUpdateListener(new f0(ibVar, (byte) 4));
                        ibVar.m.addListener(new g0(ibVar, (byte) 5));
                        ibVar.m.setDuration(250L);
                        ibVar.m.setInterpolator(ib.w);
                        ibVar.n.d();
                        if (ibVar.g) {
                        }
                    }
                    ibVar.i = height;
                    ibVar.j = ibVar.c.getHeight();
                    ibVar.k = ibVar.i();
                    break;
                }
                break;
            case 1:
                p91 p91Var = (p91) this.b;
                FrameLayout frameLayout2 = p91Var.c;
                if (!p91Var.H) {
                    float max = Math.max(0.0f, p91Var.y - p91Var.getY());
                    if (frameLayout2.getTranslationY() != max) {
                        frameLayout2.setTranslationY(max);
                        break;
                    }
                }
                break;
            case 2:
                ((bz3) this.b).a.l1.getViewTreeObserver().removeOnPreDrawListener(this);
                break;
            case 3:
                ((t91) this.b).invalidate();
                break;
            case 4:
                rh5 rh5Var = (rh5) this.b;
                th5 th5Var = rh5Var.f;
                s91 s91Var = rh5Var.e;
                s91Var.getViewTreeObserver().removeOnPreDrawListener(this);
                s91Var.getLocationOnScreen(rh5Var.L);
                float f4 = rh5Var.s.x + rh5Var.V;
                vh5 vh5Var = rh5Var.Z;
                float measuredWidth = ((vh5Var.getMeasuredWidth() / 2.0f) + f4) - r0[0];
                float measuredWidth2 = ((vh5Var.getMeasuredWidth() / 2.0f) + (rh5Var.s.y + rh5Var.W)) - r0[1];
                Object[] objArr2 = measuredWidth2 - ((float) nm.M(61.0f)) > 0.0f && ((float) nm.M(61.0f)) + measuredWidth2 < ((float) s91Var.getMeasuredHeight());
                if (nm.M(61.0f) + measuredWidth + th5Var.getMeasuredWidth() >= s91Var.getMeasuredWidth() - nm.M(16.0f) || objArr2 != true) {
                    if ((measuredWidth - nm.M(61.0f)) - th5Var.getMeasuredWidth() <= nm.M(16.0f) || objArr2 != true) {
                        if (measuredWidth2 > s91Var.getMeasuredHeight() * 0.3f) {
                            float measuredWidth3 = measuredWidth / s91Var.getMeasuredWidth();
                            float M = nm.M(40.0f) / th5Var.getMeasuredWidth();
                            th5Var.setTranslationX((int) (measuredWidth - (th5Var.getMeasuredWidth() * emb.z(1.0f, M, measuredWidth3, M))));
                            th5Var.setTranslationY((int) ((measuredWidth2 - th5Var.getMeasuredHeight()) - nm.M(61.0f)));
                            th5Var.a(measuredWidth, measuredWidth2, 3);
                            break;
                        } else {
                            float measuredWidth4 = measuredWidth / s91Var.getMeasuredWidth();
                            float M2 = nm.M(40.0f) / th5Var.getMeasuredWidth();
                            th5Var.setTranslationX((int) (measuredWidth - (th5Var.getMeasuredWidth() * emb.z(1.0f, M2, measuredWidth4, M2))));
                            th5Var.setTranslationY((int) (nm.M(61.0f) + measuredWidth2));
                            th5Var.a(measuredWidth, measuredWidth2, 2);
                            break;
                        }
                    } else {
                        float M3 = nm.M(40.0f) / th5Var.getMeasuredHeight();
                        float z3 = emb.z(1.0f, M3, measuredWidth2 / s91Var.getMeasuredHeight(), M3);
                        th5Var.setTranslationX((int) ((measuredWidth - nm.M(61.0f)) - th5Var.getMeasuredWidth()));
                        th5Var.setTranslationY((int) (measuredWidth2 - (th5Var.getMeasuredHeight() * z3)));
                        th5Var.a(measuredWidth, measuredWidth2, 1);
                        break;
                    }
                } else {
                    th5Var.setTranslationX(nm.M(61.0f) + measuredWidth);
                    float measuredHeight = measuredWidth2 / s91Var.getMeasuredHeight();
                    float M4 = nm.M(40.0f) / th5Var.getMeasuredHeight();
                    th5Var.setTranslationY((int) (measuredWidth2 - (th5Var.getMeasuredHeight() * emb.z(1.0f, M4, measuredHeight, M4))));
                    th5Var.a(measuredWidth, measuredWidth2, 0);
                    break;
                }
                break;
            case 5:
                ((t91) this.b).invalidate();
                break;
            case 6:
                nt7 nt7Var = (nt7) this.b;
                nt7Var.getViewTreeObserver().removeOnPreDrawListener(this);
                ArrayList arrayList2 = new ArrayList();
                for (int i5 = 0; i5 < nt7Var.getChildCount(); i5++) {
                    arrayList2.add(nt7Var.getChildAt(i5));
                }
                Collections.sort(arrayList2, new yk7(b));
                for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                    View view2 = (View) arrayList2.get(i6);
                    view2.animate().cancel();
                    view2.setAlpha(0.0f);
                    view2.setTranslationY(nm.M(24.0f));
                    view2.animate().alpha(1.0f).translationY(0.0f).setStartDelay(i6 * 40).setDuration(360L).setInterpolator(h63.h).start();
                }
                break;
            case 7:
                eg8 eg8Var = (eg8) this.b;
                if (eg8Var.getParentActivity() != null) {
                    int rotation = ((WindowManager) a.b.getSystemService("window")).getDefaultDisplay().getRotation();
                    eg8Var.n = (byte) 2;
                    if (!nm.S1() && (rotation == 3 || rotation == 1)) {
                        eg8Var.n = (byte) 4;
                    }
                    eg8Var.s.f();
                }
                kf9 kf9Var = ((eg8) this.b).r;
                if (kf9Var != null) {
                    kf9Var.getViewTreeObserver().removeOnPreDrawListener(this);
                    break;
                }
                break;
            case 8:
                PhotoViewer photoViewer = (PhotoViewer) this.b;
                photoViewer.z3.getViewTreeObserver().removeOnPreDrawListener(this);
                ImageView imageView = photoViewer.A3;
                if (imageView != null) {
                    if (photoViewer.M3) {
                        final Object[] objArr3 = objArr == true ? 1 : 0;
                        nm.i3(new Runnable(this) { // from class: yk8
                            public final /* synthetic */ hb b;

                            {
                                this.b = this;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b3 = objArr3;
                                hb hbVar = this.b;
                                switch (b3) {
                                    case 0:
                                        PhotoViewer photoViewer2 = (PhotoViewer) hbVar.b;
                                        photoViewer2.A3.setVisibility(4);
                                        photoViewer2.A3.setImageDrawable(null);
                                        Bitmap bitmap = photoViewer2.F3;
                                        if (bitmap != null) {
                                            bitmap.recycle();
                                            photoViewer2.F3 = null;
                                            break;
                                        }
                                        break;
                                    default:
                                        PhotoViewer photoViewer3 = (PhotoViewer) hbVar.b;
                                        if (photoViewer3.M3) {
                                            photoViewer3.O();
                                            break;
                                        }
                                        break;
                                }
                            }
                        }, 300L);
                    } else {
                        imageView.setVisibility(4);
                        photoViewer.A3.setImageDrawable(null);
                        Bitmap bitmap = photoViewer.F3;
                        if (bitmap != null) {
                            bitmap.recycle();
                            photoViewer.F3 = null;
                        }
                    }
                }
                nm.h3(new Runnable(this) { // from class: yk8
                    public final /* synthetic */ hb b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        hb hbVar = this.b;
                        switch (b3) {
                            case 0:
                                PhotoViewer photoViewer2 = (PhotoViewer) hbVar.b;
                                photoViewer2.A3.setVisibility(4);
                                photoViewer2.A3.setImageDrawable(null);
                                Bitmap bitmap2 = photoViewer2.F3;
                                if (bitmap2 != null) {
                                    bitmap2.recycle();
                                    photoViewer2.F3 = null;
                                    break;
                                }
                                break;
                            default:
                                PhotoViewer photoViewer3 = (PhotoViewer) hbVar.b;
                                if (photoViewer3.M3) {
                                    photoViewer3.O();
                                    break;
                                }
                                break;
                        }
                    }
                });
                photoViewer.J3 = (byte) 0;
                break;
            case 9:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                if (profileActivity.fragmentView != null) {
                    RectF rectF = ProfileActivity.o7;
                    profileActivity.T1();
                    profileActivity.k3(true);
                    profileActivity.fragmentView.getViewTreeObserver().removeOnPreDrawListener(this);
                    break;
                }
                break;
            case 10:
                rle rleVar = (rle) ((cp3) this.b).b;
                rleVar.getViewTreeObserver().removeOnPreDrawListener(this);
                rleVar.getTransitionParams().e();
                rleVar.getTransitionParams().a();
                rleVar.getTransitionParams().h = true;
                rleVar.getTransitionParams().N1 = 0.0f;
                ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat3.addUpdateListener(new ogb(this, (byte) 9));
                ofFloat3.addListener(new jxa(this, (byte) 16));
                ofFloat3.start();
                break;
            case 11:
                WallpapersListActivity wallpapersListActivity = (WallpapersListActivity) this.b;
                if (wallpapersListActivity.getParentActivity() != null) {
                    int rotation2 = ((WindowManager) a.b.getSystemService("window")).getDefaultDisplay().getRotation();
                    if (nm.S1()) {
                        wallpapersListActivity.R = (byte) 3;
                    } else if (rotation2 == 3 || rotation2 == 1) {
                        wallpapersListActivity.R = (byte) 5;
                    } else {
                        wallpapersListActivity.R = (byte) 3;
                    }
                    wallpapersListActivity.P0();
                }
                kf9 kf9Var2 = ((WallpapersListActivity) this.b).J;
                if (kf9Var2 != null) {
                    kf9Var2.getViewTreeObserver().removeOnPreDrawListener(this);
                    break;
                }
                break;
            default:
                awf awfVar = (awf) ((yy5) this.b).b;
                awfVar.n.getViewTreeObserver().removeOnPreDrawListener(this);
                ImageView imageView2 = awfVar.e;
                if (imageView2 != null) {
                    imageView2.setVisibility(4);
                    awfVar.e.setImageDrawable(null);
                    Bitmap bitmap2 = awfVar.h;
                    if (bitmap2 != null) {
                        bitmap2.recycle();
                        awfVar.h = null;
                    }
                }
                nm.h3(new ehf(this, (byte) 29));
                awfVar.r = (byte) 0;
                break;
        }
        return true;
    }
}
