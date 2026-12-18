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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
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
                } else if (!kbVar.b() || Math.abs(kbVar.i - height) < cm.M(20.0f)) {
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
                                LaunchActivity launchActivity = LaunchActivity.L1;
                                int expandedHeight = (launchActivity != null || launchActivity.O() == null) ? 0 : LaunchActivity.L1.O().getExpandedHeight();
                                z = kbVar instanceof qb2;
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
                                    cm.g3(kbVar.h, 100L);
                                }
                            }
                        }
                        LaunchActivity launchActivity2 = LaunchActivity.L1;
                        if (launchActivity2 != null) {
                        }
                        z = kbVar instanceof qb2;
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
                aa1 aa1Var = (aa1) this.b;
                FrameLayout frameLayout2 = aa1Var.c;
                if (!aa1Var.H) {
                    float max = Math.max(0.0f, aa1Var.y - aa1Var.getY());
                    if (frameLayout2.getTranslationY() != max) {
                        frameLayout2.setTranslationY(max);
                        break;
                    }
                }
                break;
            case 2:
                ((a14) this.b).a.l1.getViewTreeObserver().removeOnPreDrawListener(this);
                break;
            case 3:
                ((ea1) this.b).invalidate();
                break;
            case 4:
                yl5 yl5Var = (yl5) this.b;
                bm5 bm5Var = yl5Var.f;
                da1 da1Var = yl5Var.e;
                da1Var.getViewTreeObserver().removeOnPreDrawListener(this);
                da1Var.getLocationOnScreen(yl5Var.L);
                float f4 = yl5Var.s.x + yl5Var.V;
                dm5 dm5Var = yl5Var.Z;
                float measuredWidth = ((dm5Var.getMeasuredWidth() / 2.0f) + f4) - r0[0];
                float measuredWidth2 = ((dm5Var.getMeasuredWidth() / 2.0f) + (yl5Var.s.y + yl5Var.W)) - r0[1];
                Object[] objArr2 = measuredWidth2 - ((float) cm.M(61.0f)) > 0.0f && ((float) cm.M(61.0f)) + measuredWidth2 < ((float) da1Var.getMeasuredHeight());
                if (cm.M(61.0f) + measuredWidth + bm5Var.getMeasuredWidth() >= da1Var.getMeasuredWidth() - cm.M(16.0f) || objArr2 != true) {
                    if ((measuredWidth - cm.M(61.0f)) - bm5Var.getMeasuredWidth() <= cm.M(16.0f) || objArr2 != true) {
                        if (measuredWidth2 > da1Var.getMeasuredHeight() * 0.3f) {
                            float measuredWidth3 = measuredWidth / da1Var.getMeasuredWidth();
                            float M = cm.M(40.0f) / bm5Var.getMeasuredWidth();
                            bm5Var.setTranslationX((int) (measuredWidth - (bm5Var.getMeasuredWidth() * cyb.z(1.0f, M, measuredWidth3, M))));
                            bm5Var.setTranslationY((int) ((measuredWidth2 - bm5Var.getMeasuredHeight()) - cm.M(61.0f)));
                            bm5Var.a(measuredWidth, measuredWidth2, 3);
                            break;
                        } else {
                            float measuredWidth4 = measuredWidth / da1Var.getMeasuredWidth();
                            float M2 = cm.M(40.0f) / bm5Var.getMeasuredWidth();
                            bm5Var.setTranslationX((int) (measuredWidth - (bm5Var.getMeasuredWidth() * cyb.z(1.0f, M2, measuredWidth4, M2))));
                            bm5Var.setTranslationY((int) (cm.M(61.0f) + measuredWidth2));
                            bm5Var.a(measuredWidth, measuredWidth2, 2);
                            break;
                        }
                    } else {
                        float M3 = cm.M(40.0f) / bm5Var.getMeasuredHeight();
                        float z3 = cyb.z(1.0f, M3, measuredWidth2 / da1Var.getMeasuredHeight(), M3);
                        bm5Var.setTranslationX((int) ((measuredWidth - cm.M(61.0f)) - bm5Var.getMeasuredWidth()));
                        bm5Var.setTranslationY((int) (measuredWidth2 - (bm5Var.getMeasuredHeight() * z3)));
                        bm5Var.a(measuredWidth, measuredWidth2, 1);
                        break;
                    }
                } else {
                    bm5Var.setTranslationX(cm.M(61.0f) + measuredWidth);
                    float measuredHeight = measuredWidth2 / da1Var.getMeasuredHeight();
                    float M4 = cm.M(40.0f) / bm5Var.getMeasuredHeight();
                    bm5Var.setTranslationY((int) (measuredWidth2 - (bm5Var.getMeasuredHeight() * cyb.z(1.0f, M4, measuredHeight, M4))));
                    bm5Var.a(measuredWidth, measuredWidth2, 0);
                    break;
                }
                break;
            case 5:
                ((ea1) this.b).invalidate();
                break;
            case 6:
                kz7 kz7Var = (kz7) this.b;
                kz7Var.getViewTreeObserver().removeOnPreDrawListener(this);
                ArrayList arrayList2 = new ArrayList();
                for (int i5 = 0; i5 < kz7Var.getChildCount(); i5++) {
                    arrayList2.add(kz7Var.getChildAt(i5));
                }
                Collections.sort(arrayList2, new ku7((byte) 2));
                for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                    View view2 = (View) arrayList2.get(i6);
                    view2.animate().cancel();
                    view2.setAlpha(0.0f);
                    view2.setTranslationY(cm.M(24.0f));
                    view2.animate().alpha(1.0f).translationY(0.0f).setStartDelay(i6 * 40).setDuration(360L).setInterpolator(i83.h).start();
                }
                break;
            case 7:
                fn8 fn8Var = (fn8) this.b;
                if (fn8Var.getParentActivity() != null) {
                    int rotation = ((WindowManager) a.b.getSystemService("window")).getDefaultDisplay().getRotation();
                    fn8Var.n = (byte) 2;
                    if (!cm.R1() && (rotation == 3 || rotation == 1)) {
                        fn8Var.n = (byte) 4;
                    }
                    fn8Var.s.f();
                }
                bn9 bn9Var = ((fn8) this.b).r;
                if (bn9Var != null) {
                    bn9Var.getViewTreeObserver().removeOnPreDrawListener(this);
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
                        cm.g3(new Runnable(this) { // from class: zr8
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
                cm.f3(new Runnable(this) { // from class: zr8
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
                    RectF rectF = ProfileActivity.v7;
                    profileActivity.T1();
                    profileActivity.g3(true);
                    profileActivity.fragmentView.getViewTreeObserver().removeOnPreDrawListener(this);
                    break;
                }
                break;
            case 10:
                h9c h9cVar = (h9c) ((fr3) this.b).b;
                h9cVar.getViewTreeObserver().removeOnPreDrawListener(this);
                h9cVar.getTransitionParams().e();
                h9cVar.getTransitionParams().a();
                h9cVar.getTransitionParams().h = true;
                h9cVar.getTransitionParams().L1 = 0.0f;
                ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat3.addUpdateListener(new grb(this, (byte) 7));
                ofFloat3.addListener(new ckb(this, (byte) 12));
                ofFloat3.start();
                break;
            case 11:
                WallpapersListActivity wallpapersListActivity = (WallpapersListActivity) this.b;
                if (wallpapersListActivity.getParentActivity() != null) {
                    int rotation2 = ((WindowManager) a.b.getSystemService("window")).getDefaultDisplay().getRotation();
                    if (cm.R1()) {
                        wallpapersListActivity.R = (byte) 3;
                    } else if (rotation2 == 3 || rotation2 == 1) {
                        wallpapersListActivity.R = (byte) 5;
                    } else {
                        wallpapersListActivity.R = (byte) 3;
                    }
                    wallpapersListActivity.P0();
                }
                bn9 bn9Var2 = ((WallpapersListActivity) this.b).J;
                if (bn9Var2 != null) {
                    bn9Var2.getViewTreeObserver().removeOnPreDrawListener(this);
                    break;
                }
                break;
            default:
                vjd vjdVar = (vjd) ((m36) this.b).b;
                vjdVar.n.getViewTreeObserver().removeOnPreDrawListener(this);
                ImageView imageView2 = vjdVar.e;
                if (imageView2 != null) {
                    imageView2.setVisibility(4);
                    vjdVar.e.setImageDrawable(null);
                    Bitmap bitmap2 = vjdVar.h;
                    if (bitmap2 != null) {
                        bitmap2.recycle();
                        vjdVar.h = null;
                    }
                }
                cm.f3(new m6d(this, (byte) 22));
                vjdVar.r = (byte) 0;
                break;
        }
        return true;
    }
}
