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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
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
                } else if (!kbVar.b() || Math.abs(kbVar.i - height) < cn.M(20.0f)) {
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
                                z = kbVar instanceof pc2;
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
                                    cn.h3(kbVar.h, 100L);
                                }
                            }
                        }
                        LaunchActivity launchActivity2 = LaunchActivity.N1;
                        if (launchActivity2 != null) {
                        }
                        z = kbVar instanceof pc2;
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
                ya1 ya1Var = (ya1) this.b;
                FrameLayout frameLayout2 = ya1Var.c;
                if (!ya1Var.H) {
                    float max = Math.max(0.0f, ya1Var.y - ya1Var.getY());
                    if (frameLayout2.getTranslationY() != max) {
                        frameLayout2.setTranslationY(max);
                        break;
                    }
                }
                break;
            case 2:
                ((g24) this.b).a.l1.getViewTreeObserver().removeOnPreDrawListener(this);
                break;
            case 3:
                ((cb1) this.b).invalidate();
                break;
            case 4:
                bn5 bn5Var = (bn5) this.b;
                en5 en5Var = bn5Var.f;
                bb1 bb1Var = bn5Var.e;
                bb1Var.getViewTreeObserver().removeOnPreDrawListener(this);
                bb1Var.getLocationOnScreen(bn5Var.L);
                float f4 = bn5Var.s.x + bn5Var.V;
                gn5 gn5Var = bn5Var.Z;
                float measuredWidth = ((gn5Var.getMeasuredWidth() / 2.0f) + f4) - r0[0];
                float measuredWidth2 = ((gn5Var.getMeasuredWidth() / 2.0f) + (bn5Var.s.y + bn5Var.W)) - r0[1];
                Object[] objArr2 = measuredWidth2 - ((float) cn.M(61.0f)) > 0.0f && ((float) cn.M(61.0f)) + measuredWidth2 < ((float) bb1Var.getMeasuredHeight());
                if (cn.M(61.0f) + measuredWidth + en5Var.getMeasuredWidth() >= bb1Var.getMeasuredWidth() - cn.M(16.0f) || objArr2 != true) {
                    if ((measuredWidth - cn.M(61.0f)) - en5Var.getMeasuredWidth() <= cn.M(16.0f) || objArr2 != true) {
                        if (measuredWidth2 > bb1Var.getMeasuredHeight() * 0.3f) {
                            float measuredWidth3 = measuredWidth / bb1Var.getMeasuredWidth();
                            float M = cn.M(40.0f) / en5Var.getMeasuredWidth();
                            en5Var.setTranslationX((int) (measuredWidth - (en5Var.getMeasuredWidth() * bxb.z(1.0f, M, measuredWidth3, M))));
                            en5Var.setTranslationY((int) ((measuredWidth2 - en5Var.getMeasuredHeight()) - cn.M(61.0f)));
                            en5Var.a(measuredWidth, measuredWidth2, 3);
                            break;
                        } else {
                            float measuredWidth4 = measuredWidth / bb1Var.getMeasuredWidth();
                            float M2 = cn.M(40.0f) / en5Var.getMeasuredWidth();
                            en5Var.setTranslationX((int) (measuredWidth - (en5Var.getMeasuredWidth() * bxb.z(1.0f, M2, measuredWidth4, M2))));
                            en5Var.setTranslationY((int) (cn.M(61.0f) + measuredWidth2));
                            en5Var.a(measuredWidth, measuredWidth2, 2);
                            break;
                        }
                    } else {
                        float M3 = cn.M(40.0f) / en5Var.getMeasuredHeight();
                        float z3 = bxb.z(1.0f, M3, measuredWidth2 / bb1Var.getMeasuredHeight(), M3);
                        en5Var.setTranslationX((int) ((measuredWidth - cn.M(61.0f)) - en5Var.getMeasuredWidth()));
                        en5Var.setTranslationY((int) (measuredWidth2 - (en5Var.getMeasuredHeight() * z3)));
                        en5Var.a(measuredWidth, measuredWidth2, 1);
                        break;
                    }
                } else {
                    en5Var.setTranslationX(cn.M(61.0f) + measuredWidth);
                    float measuredHeight = measuredWidth2 / bb1Var.getMeasuredHeight();
                    float M4 = cn.M(40.0f) / en5Var.getMeasuredHeight();
                    en5Var.setTranslationY((int) (measuredWidth2 - (en5Var.getMeasuredHeight() * bxb.z(1.0f, M4, measuredHeight, M4))));
                    en5Var.a(measuredWidth, measuredWidth2, 0);
                    break;
                }
                break;
            case 5:
                ((cb1) this.b).invalidate();
                break;
            case 6:
                j08 j08Var = (j08) this.b;
                j08Var.getViewTreeObserver().removeOnPreDrawListener(this);
                ArrayList arrayList2 = new ArrayList();
                for (int i5 = 0; i5 < j08Var.getChildCount(); i5++) {
                    arrayList2.add(j08Var.getChildAt(i5));
                }
                Collections.sort(arrayList2, new iv7((byte) 2));
                for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                    View view2 = (View) arrayList2.get(i6);
                    view2.animate().cancel();
                    view2.setAlpha(0.0f);
                    view2.setTranslationY(cn.M(24.0f));
                    view2.animate().alpha(1.0f).translationY(0.0f).setStartDelay(i6 * 40).setDuration(360L).setInterpolator(k93.h).start();
                }
                break;
            case 7:
                rn8 rn8Var = (rn8) this.b;
                if (rn8Var.getParentActivity() != null) {
                    int rotation = ((WindowManager) a.b.getSystemService("window")).getDefaultDisplay().getRotation();
                    rn8Var.n = (byte) 2;
                    if (!cn.S1() && (rotation == 3 || rotation == 1)) {
                        rn8Var.n = (byte) 4;
                    }
                    rn8Var.s.f();
                }
                un9 un9Var = ((rn8) this.b).r;
                if (un9Var != null) {
                    un9Var.getViewTreeObserver().removeOnPreDrawListener(this);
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
                        cn.h3(new Runnable(this) { // from class: ms8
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
                                            photoViewer3.P();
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
                cn.g3(new Runnable(this) { // from class: ms8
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
                                    photoViewer3.P();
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
                aac aacVar = (aac) ((hs3) this.b).b;
                aacVar.getViewTreeObserver().removeOnPreDrawListener(this);
                aacVar.getTransitionParams().e();
                aacVar.getTransitionParams().a();
                aacVar.getTransitionParams().h = true;
                aacVar.getTransitionParams().N1 = 0.0f;
                ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat3.addUpdateListener(new grb(this, (byte) 9));
                ofFloat3.addListener(new rhb(this, (byte) 14));
                ofFloat3.start();
                break;
            case 11:
                WallpapersListActivity wallpapersListActivity = (WallpapersListActivity) this.b;
                if (wallpapersListActivity.getParentActivity() != null) {
                    int rotation2 = ((WindowManager) a.b.getSystemService("window")).getDefaultDisplay().getRotation();
                    if (cn.S1()) {
                        wallpapersListActivity.R = (byte) 3;
                    } else if (rotation2 == 3 || rotation2 == 1) {
                        wallpapersListActivity.R = (byte) 5;
                    } else {
                        wallpapersListActivity.R = (byte) 3;
                    }
                    wallpapersListActivity.P0();
                }
                un9 un9Var2 = ((WallpapersListActivity) this.b).J;
                if (un9Var2 != null) {
                    un9Var2.getViewTreeObserver().removeOnPreDrawListener(this);
                    break;
                }
                break;
            default:
                bld bldVar = (bld) ((r46) this.b).b;
                bldVar.n.getViewTreeObserver().removeOnPreDrawListener(this);
                ImageView imageView2 = bldVar.e;
                if (imageView2 != null) {
                    imageView2.setVisibility(4);
                    bldVar.e.setImageDrawable(null);
                    Bitmap bitmap2 = bldVar.h;
                    if (bitmap2 != null) {
                        bitmap2.recycle();
                        bldVar.h = null;
                    }
                }
                cn.g3(new z5d(this, (byte) 28));
                bldVar.r = (byte) 0;
                break;
        }
        return true;
    }
}
