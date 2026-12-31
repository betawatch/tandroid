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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class jb implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ jb(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:142:0x042d  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0445  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x04a9  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x04b6  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x045a  */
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
                } else if (!kbVar.b() || Math.abs(kbVar.i - height) < pm.M(20.0f)) {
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
                                z = kbVar instanceof b92;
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
                                    pm.i3(kbVar.h, 100L);
                                }
                            }
                        }
                        LaunchActivity launchActivity2 = LaunchActivity.N1;
                        if (launchActivity2 != null) {
                        }
                        z = kbVar instanceof b92;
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
                e91 e91Var = (e91) this.b;
                FrameLayout frameLayout2 = e91Var.c;
                if (!e91Var.H) {
                    float max = Math.max(0.0f, e91Var.y - e91Var.getY());
                    if (frameLayout2.getTranslationY() != max) {
                        frameLayout2.setTranslationY(max);
                        break;
                    }
                }
                break;
            case 2:
                ((kx3) this.b).a.l1.getViewTreeObserver().removeOnPreDrawListener(this);
                break;
            case 3:
                ((i91) this.b).invalidate();
                break;
            case 4:
                we5 we5Var = (we5) this.b;
                ye5 ye5Var = we5Var.f;
                h91 h91Var = we5Var.e;
                h91Var.getViewTreeObserver().removeOnPreDrawListener(this);
                h91Var.getLocationOnScreen(we5Var.L);
                float f4 = we5Var.s.x + we5Var.V;
                af5 af5Var = we5Var.Z;
                float measuredWidth = ((af5Var.getMeasuredWidth() / 2.0f) + f4) - r0[0];
                float measuredWidth2 = ((af5Var.getMeasuredWidth() / 2.0f) + (we5Var.s.y + we5Var.W)) - r0[1];
                Object[] objArr2 = measuredWidth2 - ((float) pm.M(61.0f)) > 0.0f && ((float) pm.M(61.0f)) + measuredWidth2 < ((float) h91Var.getMeasuredHeight());
                if (pm.M(61.0f) + measuredWidth + ye5Var.getMeasuredWidth() >= h91Var.getMeasuredWidth() - pm.M(16.0f) || objArr2 != true) {
                    if ((measuredWidth - pm.M(61.0f)) - ye5Var.getMeasuredWidth() <= pm.M(16.0f) || objArr2 != true) {
                        if (measuredWidth2 > h91Var.getMeasuredHeight() * 0.3f) {
                            float measuredWidth3 = measuredWidth / h91Var.getMeasuredWidth();
                            float M = pm.M(40.0f) / ye5Var.getMeasuredWidth();
                            ye5Var.setTranslationX((int) (measuredWidth - (ye5Var.getMeasuredWidth() * loa.z(1.0f, M, measuredWidth3, M))));
                            ye5Var.setTranslationY((int) ((measuredWidth2 - ye5Var.getMeasuredHeight()) - pm.M(61.0f)));
                            ye5Var.a(measuredWidth, measuredWidth2, 3);
                            break;
                        } else {
                            float measuredWidth4 = measuredWidth / h91Var.getMeasuredWidth();
                            float M2 = pm.M(40.0f) / ye5Var.getMeasuredWidth();
                            ye5Var.setTranslationX((int) (measuredWidth - (ye5Var.getMeasuredWidth() * loa.z(1.0f, M2, measuredWidth4, M2))));
                            ye5Var.setTranslationY((int) (pm.M(61.0f) + measuredWidth2));
                            ye5Var.a(measuredWidth, measuredWidth2, 2);
                            break;
                        }
                    } else {
                        float M3 = pm.M(40.0f) / ye5Var.getMeasuredHeight();
                        float z3 = loa.z(1.0f, M3, measuredWidth2 / h91Var.getMeasuredHeight(), M3);
                        ye5Var.setTranslationX((int) ((measuredWidth - pm.M(61.0f)) - ye5Var.getMeasuredWidth()));
                        ye5Var.setTranslationY((int) (measuredWidth2 - (ye5Var.getMeasuredHeight() * z3)));
                        ye5Var.a(measuredWidth, measuredWidth2, 1);
                        break;
                    }
                } else {
                    ye5Var.setTranslationX(pm.M(61.0f) + measuredWidth);
                    float measuredHeight = measuredWidth2 / h91Var.getMeasuredHeight();
                    float M4 = pm.M(40.0f) / ye5Var.getMeasuredHeight();
                    ye5Var.setTranslationY((int) (measuredWidth2 - (ye5Var.getMeasuredHeight() * loa.z(1.0f, M4, measuredHeight, M4))));
                    ye5Var.a(measuredWidth, measuredWidth2, 0);
                    break;
                }
                break;
            case 5:
                ((i91) this.b).invalidate();
                break;
            case 6:
                mq7 mq7Var = (mq7) this.b;
                mq7Var.getViewTreeObserver().removeOnPreDrawListener(this);
                ArrayList arrayList2 = new ArrayList();
                for (int i5 = 0; i5 < mq7Var.getChildCount(); i5++) {
                    arrayList2.add(mq7Var.getChildAt(i5));
                }
                Collections.sort(arrayList2, new eh7((byte) 6));
                for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                    View view2 = (View) arrayList2.get(i6);
                    view2.animate().cancel();
                    view2.setAlpha(0.0f);
                    view2.setTranslationY(pm.M(24.0f));
                    view2.animate().alpha(1.0f).translationY(0.0f).setStartDelay(i6 * 40).setDuration(360L).setInterpolator(t43.h).start();
                }
                break;
            case 7:
                ad8 ad8Var = (ad8) this.b;
                if (ad8Var.getParentActivity() != null) {
                    int rotation = ((WindowManager) a.b.getSystemService("window")).getDefaultDisplay().getRotation();
                    ad8Var.n = (byte) 2;
                    if (!pm.S1() && (rotation == 3 || rotation == 1)) {
                        ad8Var.n = (byte) 4;
                    }
                    ad8Var.s.f();
                }
                rb9 rb9Var = ((ad8) this.b).r;
                if (rb9Var != null) {
                    rb9Var.getViewTreeObserver().removeOnPreDrawListener(this);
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
                        pm.i3(new Runnable(this) { // from class: vh8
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
                                            photoViewer3.N();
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
                pm.h3(new Runnable(this) { // from class: vh8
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
                                    photoViewer3.N();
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
                mxe mxeVar = (mxe) ((nn3) this.b).b;
                mxeVar.getViewTreeObserver().removeOnPreDrawListener(this);
                mxeVar.getTransitionParams().e();
                mxeVar.getTransitionParams().a();
                mxeVar.getTransitionParams().h = true;
                mxeVar.getTransitionParams().N1 = 0.0f;
                ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat3.addUpdateListener(new fbb(this, (byte) 9));
                ofFloat3.addListener(new msa(this, (byte) 16));
                ofFloat3.start();
                break;
            case 11:
                WallpapersListActivity wallpapersListActivity = (WallpapersListActivity) this.b;
                if (wallpapersListActivity.getParentActivity() != null) {
                    int rotation2 = ((WindowManager) a.b.getSystemService("window")).getDefaultDisplay().getRotation();
                    if (pm.S1()) {
                        wallpapersListActivity.R = (byte) 3;
                    } else if (rotation2 == 3 || rotation2 == 1) {
                        wallpapersListActivity.R = (byte) 5;
                    } else {
                        wallpapersListActivity.R = (byte) 3;
                    }
                    wallpapersListActivity.P0();
                }
                rb9 rb9Var2 = ((WallpapersListActivity) this.b).J;
                if (rb9Var2 != null) {
                    rb9Var2.getViewTreeObserver().removeOnPreDrawListener(this);
                    break;
                }
                break;
            default:
                n7g n7gVar = (n7g) ((nv5) this.b).b;
                n7gVar.n.getViewTreeObserver().removeOnPreDrawListener(this);
                ImageView imageView2 = n7gVar.e;
                if (imageView2 != null) {
                    imageView2.setVisibility(4);
                    n7gVar.e.setImageDrawable(null);
                    Bitmap bitmap2 = n7gVar.h;
                    if (bitmap2 != null) {
                        bitmap2.recycle();
                        n7gVar.h = null;
                    }
                }
                pm.h3(new b5g(this, (byte) 4));
                n7gVar.r = (byte) 0;
                break;
        }
        return true;
    }
}
