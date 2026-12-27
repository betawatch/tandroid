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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class jb implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ jb(Object obj, byte b) {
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
        byte b = 2;
        Object[] objArr = 0;
        final byte b2 = 1;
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
                } else if (!kbVar.b() || Math.abs(kbVar.i - height) < an.M(20.0f)) {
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
                                LaunchActivity launchActivity = LaunchActivity.N1;
                                int expandedHeight = (launchActivity != null || launchActivity.P() == null) ? 0 : LaunchActivity.N1.P().getExpandedHeight();
                                z = kbVar instanceof jc2;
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
                                ofFloat.addUpdateListener(new f0(kbVar, (byte) 4));
                                kbVar.m.addListener(new g0(kbVar, (byte) 5));
                                kbVar.m.setDuration(250L);
                                kbVar.m.setInterpolator(kb.w);
                                kbVar.n.d();
                                if (kbVar.g) {
                                    kbVar.m.start();
                                } else {
                                    kbVar.g = false;
                                    SystemClock.elapsedRealtime();
                                    an.i3(kbVar.h, 100L);
                                }
                            }
                        }
                        LaunchActivity launchActivity2 = LaunchActivity.N1;
                        if (launchActivity2 != null) {
                        }
                        z = kbVar instanceof jc2;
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
                        ofFloat2.addUpdateListener(new f0(kbVar, (byte) 4));
                        kbVar.m.addListener(new g0(kbVar, (byte) 5));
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
                ua1 ua1Var = (ua1) this.b;
                FrameLayout frameLayout2 = ua1Var.c;
                if (!ua1Var.H) {
                    float max = Math.max(0.0f, ua1Var.y - ua1Var.getY());
                    if (frameLayout2.getTranslationY() != max) {
                        frameLayout2.setTranslationY(max);
                        break;
                    }
                }
                break;
            case 2:
                ((c24) this.b).a.l1.getViewTreeObserver().removeOnPreDrawListener(this);
                break;
            case 3:
                ((ya1) this.b).invalidate();
                break;
            case 4:
                wm5 wm5Var = (wm5) this.b;
                zm5 zm5Var = wm5Var.f;
                xa1 xa1Var = wm5Var.e;
                xa1Var.getViewTreeObserver().removeOnPreDrawListener(this);
                xa1Var.getLocationOnScreen(wm5Var.L);
                float f4 = wm5Var.s.x + wm5Var.V;
                bn5 bn5Var = wm5Var.Z;
                float measuredWidth = ((bn5Var.getMeasuredWidth() / 2.0f) + f4) - r0[0];
                float measuredWidth2 = ((bn5Var.getMeasuredWidth() / 2.0f) + (wm5Var.s.y + wm5Var.W)) - r0[1];
                Object[] objArr2 = measuredWidth2 - ((float) an.M(61.0f)) > 0.0f && ((float) an.M(61.0f)) + measuredWidth2 < ((float) xa1Var.getMeasuredHeight());
                if (an.M(61.0f) + measuredWidth + zm5Var.getMeasuredWidth() >= xa1Var.getMeasuredWidth() - an.M(16.0f) || objArr2 != true) {
                    if ((measuredWidth - an.M(61.0f)) - zm5Var.getMeasuredWidth() <= an.M(16.0f) || objArr2 != true) {
                        if (measuredWidth2 > xa1Var.getMeasuredHeight() * 0.3f) {
                            float measuredWidth3 = measuredWidth / xa1Var.getMeasuredWidth();
                            float M = an.M(40.0f) / zm5Var.getMeasuredWidth();
                            zm5Var.setTranslationX((int) (measuredWidth - (zm5Var.getMeasuredWidth() * ayb.z(1.0f, M, measuredWidth3, M))));
                            zm5Var.setTranslationY((int) ((measuredWidth2 - zm5Var.getMeasuredHeight()) - an.M(61.0f)));
                            zm5Var.a(measuredWidth, measuredWidth2, 3);
                            break;
                        } else {
                            float measuredWidth4 = measuredWidth / xa1Var.getMeasuredWidth();
                            float M2 = an.M(40.0f) / zm5Var.getMeasuredWidth();
                            zm5Var.setTranslationX((int) (measuredWidth - (zm5Var.getMeasuredWidth() * ayb.z(1.0f, M2, measuredWidth4, M2))));
                            zm5Var.setTranslationY((int) (an.M(61.0f) + measuredWidth2));
                            zm5Var.a(measuredWidth, measuredWidth2, 2);
                            break;
                        }
                    } else {
                        float M3 = an.M(40.0f) / zm5Var.getMeasuredHeight();
                        float z3 = ayb.z(1.0f, M3, measuredWidth2 / xa1Var.getMeasuredHeight(), M3);
                        zm5Var.setTranslationX((int) ((measuredWidth - an.M(61.0f)) - zm5Var.getMeasuredWidth()));
                        zm5Var.setTranslationY((int) (measuredWidth2 - (zm5Var.getMeasuredHeight() * z3)));
                        zm5Var.a(measuredWidth, measuredWidth2, 1);
                        break;
                    }
                } else {
                    zm5Var.setTranslationX(an.M(61.0f) + measuredWidth);
                    float measuredHeight = measuredWidth2 / xa1Var.getMeasuredHeight();
                    float M4 = an.M(40.0f) / zm5Var.getMeasuredHeight();
                    zm5Var.setTranslationY((int) (measuredWidth2 - (zm5Var.getMeasuredHeight() * ayb.z(1.0f, M4, measuredHeight, M4))));
                    zm5Var.a(measuredWidth, measuredWidth2, 0);
                    break;
                }
                break;
            case 5:
                ((ya1) this.b).invalidate();
                break;
            case 6:
                t08 t08Var = (t08) this.b;
                t08Var.getViewTreeObserver().removeOnPreDrawListener(this);
                ArrayList arrayList2 = new ArrayList();
                for (int i5 = 0; i5 < t08Var.getChildCount(); i5++) {
                    arrayList2.add(t08Var.getChildAt(i5));
                }
                Collections.sort(arrayList2, new sv7(b));
                for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                    View view2 = (View) arrayList2.get(i6);
                    view2.animate().cancel();
                    view2.setAlpha(0.0f);
                    view2.setTranslationY(an.M(24.0f));
                    view2.animate().alpha(1.0f).translationY(0.0f).setStartDelay(i6 * 40).setDuration(360L).setInterpolator(d93.h).start();
                }
                break;
            case 7:
                no8 no8Var = (no8) this.b;
                if (no8Var.getParentActivity() != null) {
                    int rotation = ((WindowManager) a.b.getSystemService("window")).getDefaultDisplay().getRotation();
                    no8Var.n = (byte) 2;
                    if (!an.S1() && (rotation == 3 || rotation == 1)) {
                        no8Var.n = (byte) 4;
                    }
                    no8Var.s.f();
                }
                oo9 oo9Var = ((no8) this.b).r;
                if (oo9Var != null) {
                    oo9Var.getViewTreeObserver().removeOnPreDrawListener(this);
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
                        an.i3(new Runnable(this) { // from class: it8
                            public final /* synthetic */ jb b;

                            {
                                this.b = this;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b3 = objArr3;
                                jb jbVar = this.b;
                                switch (b3) {
                                    case 0:
                                        PhotoViewer photoViewer2 = (PhotoViewer) jbVar.b;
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
                                        PhotoViewer photoViewer3 = (PhotoViewer) jbVar.b;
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
                an.h3(new Runnable(this) { // from class: it8
                    public final /* synthetic */ jb b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        jb jbVar = this.b;
                        switch (b3) {
                            case 0:
                                PhotoViewer photoViewer2 = (PhotoViewer) jbVar.b;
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
                                PhotoViewer photoViewer3 = (PhotoViewer) jbVar.b;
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
                lud ludVar = (lud) ((ds3) this.b).b;
                ludVar.getViewTreeObserver().removeOnPreDrawListener(this);
                ludVar.getTransitionParams().e();
                ludVar.getTransitionParams().a();
                ludVar.getTransitionParams().h = true;
                ludVar.getTransitionParams().N1 = 0.0f;
                ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat3.addUpdateListener(new yrb(this, (byte) 9));
                ofFloat3.addListener(new wcb(this, (byte) 15));
                ofFloat3.start();
                break;
            case 11:
                WallpapersListActivity wallpapersListActivity = (WallpapersListActivity) this.b;
                if (wallpapersListActivity.getParentActivity() != null) {
                    int rotation2 = ((WindowManager) a.b.getSystemService("window")).getDefaultDisplay().getRotation();
                    if (an.S1()) {
                        wallpapersListActivity.R = (byte) 3;
                    } else if (rotation2 == 3 || rotation2 == 1) {
                        wallpapersListActivity.R = (byte) 5;
                    } else {
                        wallpapersListActivity.R = (byte) 3;
                    }
                    wallpapersListActivity.P0();
                }
                oo9 oo9Var2 = ((WallpapersListActivity) this.b).J;
                if (oo9Var2 != null) {
                    oo9Var2.getViewTreeObserver().removeOnPreDrawListener(this);
                    break;
                }
                break;
            default:
                p5f p5fVar = (p5f) ((l46) this.b).b;
                p5fVar.n.getViewTreeObserver().removeOnPreDrawListener(this);
                ImageView imageView2 = p5fVar.e;
                if (imageView2 != null) {
                    imageView2.setVisibility(4);
                    p5fVar.e.setImageDrawable(null);
                    Bitmap bitmap2 = p5fVar.h;
                    if (bitmap2 != null) {
                        bitmap2.recycle();
                        p5fVar.h = null;
                    }
                }
                an.h3(new mre(this, (byte) 26));
                p5fVar.r = (byte) 0;
                break;
        }
        return true;
    }
}
