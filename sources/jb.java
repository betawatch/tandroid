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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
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
                                LaunchActivity launchActivity = LaunchActivity.O1;
                                int expandedHeight = (launchActivity != null || launchActivity.P() == null) ? 0 : LaunchActivity.O1.P().getExpandedHeight();
                                z = kbVar instanceof rc2;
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
                        LaunchActivity launchActivity2 = LaunchActivity.O1;
                        if (launchActivity2 != null) {
                        }
                        z = kbVar instanceof rc2;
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
                ab1 ab1Var = (ab1) this.b;
                FrameLayout frameLayout2 = ab1Var.c;
                if (!ab1Var.H) {
                    float max = Math.max(0.0f, ab1Var.y - ab1Var.getY());
                    if (frameLayout2.getTranslationY() != max) {
                        frameLayout2.setTranslationY(max);
                        break;
                    }
                }
                break;
            case 2:
                ((h24) this.b).a.l1.getViewTreeObserver().removeOnPreDrawListener(this);
                break;
            case 3:
                ((eb1) this.b).invalidate();
                break;
            case 4:
                fn5 fn5Var = (fn5) this.b;
                in5 in5Var = fn5Var.f;
                db1 db1Var = fn5Var.e;
                db1Var.getViewTreeObserver().removeOnPreDrawListener(this);
                db1Var.getLocationOnScreen(fn5Var.L);
                float f4 = fn5Var.s.x + fn5Var.V;
                kn5 kn5Var = fn5Var.Z;
                float measuredWidth = ((kn5Var.getMeasuredWidth() / 2.0f) + f4) - r0[0];
                float measuredWidth2 = ((kn5Var.getMeasuredWidth() / 2.0f) + (fn5Var.s.y + fn5Var.W)) - r0[1];
                Object[] objArr2 = measuredWidth2 - ((float) cn.M(61.0f)) > 0.0f && ((float) cn.M(61.0f)) + measuredWidth2 < ((float) db1Var.getMeasuredHeight());
                if (cn.M(61.0f) + measuredWidth + in5Var.getMeasuredWidth() >= db1Var.getMeasuredWidth() - cn.M(16.0f) || objArr2 != true) {
                    if ((measuredWidth - cn.M(61.0f)) - in5Var.getMeasuredWidth() <= cn.M(16.0f) || objArr2 != true) {
                        if (measuredWidth2 > db1Var.getMeasuredHeight() * 0.3f) {
                            float measuredWidth3 = measuredWidth / db1Var.getMeasuredWidth();
                            float M = cn.M(40.0f) / in5Var.getMeasuredWidth();
                            in5Var.setTranslationX((int) (measuredWidth - (in5Var.getMeasuredWidth() * xyb.z(1.0f, M, measuredWidth3, M))));
                            in5Var.setTranslationY((int) ((measuredWidth2 - in5Var.getMeasuredHeight()) - cn.M(61.0f)));
                            in5Var.a(measuredWidth, measuredWidth2, 3);
                            break;
                        } else {
                            float measuredWidth4 = measuredWidth / db1Var.getMeasuredWidth();
                            float M2 = cn.M(40.0f) / in5Var.getMeasuredWidth();
                            in5Var.setTranslationX((int) (measuredWidth - (in5Var.getMeasuredWidth() * xyb.z(1.0f, M2, measuredWidth4, M2))));
                            in5Var.setTranslationY((int) (cn.M(61.0f) + measuredWidth2));
                            in5Var.a(measuredWidth, measuredWidth2, 2);
                            break;
                        }
                    } else {
                        float M3 = cn.M(40.0f) / in5Var.getMeasuredHeight();
                        float z3 = xyb.z(1.0f, M3, measuredWidth2 / db1Var.getMeasuredHeight(), M3);
                        in5Var.setTranslationX((int) ((measuredWidth - cn.M(61.0f)) - in5Var.getMeasuredWidth()));
                        in5Var.setTranslationY((int) (measuredWidth2 - (in5Var.getMeasuredHeight() * z3)));
                        in5Var.a(measuredWidth, measuredWidth2, 1);
                        break;
                    }
                } else {
                    in5Var.setTranslationX(cn.M(61.0f) + measuredWidth);
                    float measuredHeight = measuredWidth2 / db1Var.getMeasuredHeight();
                    float M4 = cn.M(40.0f) / in5Var.getMeasuredHeight();
                    in5Var.setTranslationY((int) (measuredWidth2 - (in5Var.getMeasuredHeight() * xyb.z(1.0f, M4, measuredHeight, M4))));
                    in5Var.a(measuredWidth, measuredWidth2, 0);
                    break;
                }
                break;
            case 5:
                ((eb1) this.b).invalidate();
                break;
            case 6:
                x08 x08Var = (x08) this.b;
                x08Var.getViewTreeObserver().removeOnPreDrawListener(this);
                ArrayList arrayList2 = new ArrayList();
                for (int i5 = 0; i5 < x08Var.getChildCount(); i5++) {
                    arrayList2.add(x08Var.getChildAt(i5));
                }
                Collections.sort(arrayList2, new wv7((byte) 2));
                for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                    View view2 = (View) arrayList2.get(i6);
                    view2.animate().cancel();
                    view2.setAlpha(0.0f);
                    view2.setTranslationY(cn.M(24.0f));
                    view2.animate().alpha(1.0f).translationY(0.0f).setStartDelay(i6 * 40).setDuration(360L).setInterpolator(m93.h).start();
                }
                break;
            case 7:
                ro8 ro8Var = (ro8) this.b;
                if (ro8Var.getParentActivity() != null) {
                    int rotation = ((WindowManager) a.b.getSystemService("window")).getDefaultDisplay().getRotation();
                    ro8Var.n = (byte) 2;
                    if (!cn.S1() && (rotation == 3 || rotation == 1)) {
                        ro8Var.n = (byte) 4;
                    }
                    ro8Var.s.f();
                }
                uo9 uo9Var = ((ro8) this.b).r;
                if (uo9Var != null) {
                    uo9Var.getViewTreeObserver().removeOnPreDrawListener(this);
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
                        cn.h3(new Runnable(this) { // from class: mt8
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
                cn.g3(new Runnable(this) { // from class: mt8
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
                jbc jbcVar = (jbc) ((js3) this.b).b;
                jbcVar.getViewTreeObserver().removeOnPreDrawListener(this);
                jbcVar.getTransitionParams().e();
                jbcVar.getTransitionParams().a();
                jbcVar.getTransitionParams().h = true;
                jbcVar.getTransitionParams().N1 = 0.0f;
                ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat3.addUpdateListener(new usb(this, (byte) 8));
                ofFloat3.addListener(new qib(this, (byte) 14));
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
                uo9 uo9Var2 = ((WallpapersListActivity) this.b).J;
                if (uo9Var2 != null) {
                    uo9Var2.getViewTreeObserver().removeOnPreDrawListener(this);
                    break;
                }
                break;
            default:
                kmd kmdVar = (kmd) ((t46) this.b).b;
                kmdVar.n.getViewTreeObserver().removeOnPreDrawListener(this);
                ImageView imageView2 = kmdVar.e;
                if (imageView2 != null) {
                    imageView2.setVisibility(4);
                    kmdVar.e.setImageDrawable(null);
                    Bitmap bitmap2 = kmdVar.h;
                    if (bitmap2 != null) {
                        bitmap2.recycle();
                        kmdVar.h = null;
                    }
                }
                cn.g3(new g8d(this, (byte) 25));
                kmdVar.r = (byte) 0;
                break;
        }
        return true;
    }
}
