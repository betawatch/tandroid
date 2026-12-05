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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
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
        byte b = 2;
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
                } else if (!hbVar.b() || Math.abs(hbVar.i - height) < pl.M(20.0f)) {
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
                                z = hbVar instanceof da2;
                                if (!z) {
                                    hbVar.h(Math.max(i3, height + expandedHeight));
                                }
                                hbVar.d.requestLayout();
                                hbVar.g(z2);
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
                                    pl.f3(hbVar.h, 100L);
                                }
                            }
                        }
                        LaunchActivity launchActivity2 = LaunchActivity.H1;
                        if (launchActivity2 != null) {
                        }
                        z = hbVar instanceof da2;
                        if (!z) {
                        }
                        hbVar.d.requestLayout();
                        hbVar.g(z2);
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
                v81 v81Var = (v81) this.b;
                FrameLayout frameLayout2 = v81Var.c;
                if (!v81Var.E) {
                    float max = Math.max(0.0f, v81Var.y - v81Var.getY());
                    if (frameLayout2.getTranslationY() != max) {
                        frameLayout2.setTranslationY(max);
                        break;
                    }
                }
                break;
            case 2:
                ((ix3) this.b).a.i1.getViewTreeObserver().removeOnPreDrawListener(this);
                break;
            case 3:
                ((z81) this.b).invalidate();
                break;
            case 4:
                ue5 ue5Var = (ue5) this.b;
                ye5 ye5Var = ue5Var.f;
                y81 y81Var = ue5Var.e;
                y81Var.getViewTreeObserver().removeOnPreDrawListener(this);
                y81Var.getLocationOnScreen(ue5Var.I);
                float f4 = ue5Var.s.x + ue5Var.S;
                af5 af5Var = ue5Var.W;
                float measuredWidth = ((af5Var.getMeasuredWidth() / 2.0f) + f4) - r0[0];
                float measuredWidth2 = ((af5Var.getMeasuredWidth() / 2.0f) + (ue5Var.s.y + ue5Var.T)) - r0[1];
                Object[] objArr3 = measuredWidth2 - ((float) pl.M(61.0f)) > 0.0f && ((float) pl.M(61.0f)) + measuredWidth2 < ((float) y81Var.getMeasuredHeight());
                if (pl.M(61.0f) + measuredWidth + ye5Var.getMeasuredWidth() >= y81Var.getMeasuredWidth() - pl.M(16.0f) || objArr3 != true) {
                    if ((measuredWidth - pl.M(61.0f)) - ye5Var.getMeasuredWidth() <= pl.M(16.0f) || objArr3 != true) {
                        if (measuredWidth2 > y81Var.getMeasuredHeight() * 0.3f) {
                            float measuredWidth3 = measuredWidth / y81Var.getMeasuredWidth();
                            float M = pl.M(40.0f) / ye5Var.getMeasuredWidth();
                            ye5Var.setTranslationX((int) (measuredWidth - (ye5Var.getMeasuredWidth() * Math.max(M, Math.min(measuredWidth3, 1.0f - M)))));
                            ye5Var.setTranslationY((int) ((measuredWidth2 - ye5Var.getMeasuredHeight()) - pl.M(61.0f)));
                            ye5Var.a(measuredWidth, measuredWidth2, 3);
                            break;
                        } else {
                            float measuredWidth4 = measuredWidth / y81Var.getMeasuredWidth();
                            float M2 = pl.M(40.0f) / ye5Var.getMeasuredWidth();
                            ye5Var.setTranslationX((int) (measuredWidth - (ye5Var.getMeasuredWidth() * Math.max(M2, Math.min(measuredWidth4, 1.0f - M2)))));
                            ye5Var.setTranslationY((int) (pl.M(61.0f) + measuredWidth2));
                            ye5Var.a(measuredWidth, measuredWidth2, 2);
                            break;
                        }
                    } else {
                        float M3 = pl.M(40.0f) / ye5Var.getMeasuredHeight();
                        float max2 = Math.max(M3, Math.min(measuredWidth2 / y81Var.getMeasuredHeight(), 1.0f - M3));
                        ye5Var.setTranslationX((int) ((measuredWidth - pl.M(61.0f)) - ye5Var.getMeasuredWidth()));
                        ye5Var.setTranslationY((int) (measuredWidth2 - (ye5Var.getMeasuredHeight() * max2)));
                        ye5Var.a(measuredWidth, measuredWidth2, 1);
                        break;
                    }
                } else {
                    ye5Var.setTranslationX(pl.M(61.0f) + measuredWidth);
                    float measuredHeight = measuredWidth2 / y81Var.getMeasuredHeight();
                    float M4 = pl.M(40.0f) / ye5Var.getMeasuredHeight();
                    ye5Var.setTranslationY((int) (measuredWidth2 - (ye5Var.getMeasuredHeight() * Math.max(M4, Math.min(measuredHeight, 1.0f - M4)))));
                    ye5Var.a(measuredWidth, measuredWidth2, 0);
                    break;
                }
                break;
            case 5:
                View view2 = ((cq5) this.b).fragmentView;
                if (view2 != null) {
                    view2.getViewTreeObserver().removeOnPreDrawListener(this);
                    int rotation = ((WindowManager) a.b.getSystemService("window")).getDefaultDisplay().getRotation();
                    if (rotation == 3 || rotation == 1) {
                        ((cq5) this.b).f.setOrientation(0);
                    } else {
                        ((cq5) this.b).f.setOrientation(1);
                    }
                    View view3 = ((cq5) this.b).fragmentView;
                    view3.setPadding(view3.getPaddingLeft(), 0, ((cq5) this.b).fragmentView.getPaddingRight(), ((cq5) this.b).fragmentView.getPaddingBottom());
                    break;
                }
                break;
            case 6:
                ((z81) this.b).invalidate();
                break;
            case 7:
                gr7 gr7Var = (gr7) this.b;
                gr7Var.getViewTreeObserver().removeOnPreDrawListener(this);
                ArrayList arrayList2 = new ArrayList();
                for (int i5 = 0; i5 < gr7Var.getChildCount(); i5++) {
                    arrayList2.add(gr7Var.getChildAt(i5));
                }
                Collections.sort(arrayList2, new cr7(objArr == true ? 1 : 0));
                for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                    View view4 = (View) arrayList2.get(i6);
                    view4.animate().cancel();
                    view4.setAlpha(0.0f);
                    view4.setTranslationY(pl.M(24.0f));
                    view4.animate().alpha(1.0f).translationY(0.0f).setStartDelay(i6 * 40).setDuration(360L).setInterpolator(j63.h).start();
                }
                break;
            case 8:
                ee8 ee8Var = (ee8) this.b;
                if (ee8Var.getParentActivity() != null) {
                    int rotation2 = ((WindowManager) a.b.getSystemService("window")).getDefaultDisplay().getRotation();
                    ee8Var.n = (byte) 2;
                    if (!pl.Q1() && (rotation2 == 3 || rotation2 == 1)) {
                        ee8Var.n = (byte) 4;
                    }
                    ee8Var.s.f();
                }
                td9 td9Var = ((ee8) this.b).r;
                if (td9Var != null) {
                    td9Var.getViewTreeObserver().removeOnPreDrawListener(this);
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
                        pl.f3(new Runnable(this) { // from class: yi8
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
                pl.e3(new Runnable(this) { // from class: yi8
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
                    RectF rectF = ProfileActivity.a7;
                    profileActivity.G1();
                    profileActivity.O2(true);
                    profileActivity.fragmentView.getViewTreeObserver().removeOnPreDrawListener(this);
                    break;
                }
                break;
            case 11:
                eyb eybVar = (eyb) ((vn3) this.b).b;
                eybVar.getViewTreeObserver().removeOnPreDrawListener(this);
                eybVar.getTransitionParams().e();
                eybVar.getTransitionParams().a();
                eybVar.getTransitionParams().h = true;
                eybVar.getTransitionParams().L1 = 0.0f;
                ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat3.addUpdateListener(new wwb(this, b));
                ofFloat3.addListener(new kcb(this, (byte) 8));
                ofFloat3.start();
                break;
            case 12:
                WallpapersListActivity wallpapersListActivity = (WallpapersListActivity) this.b;
                if (wallpapersListActivity.getParentActivity() != null) {
                    int rotation3 = ((WindowManager) a.b.getSystemService("window")).getDefaultDisplay().getRotation();
                    if (pl.Q1()) {
                        wallpapersListActivity.O = (byte) 3;
                    } else if (rotation3 == 3 || rotation3 == 1) {
                        wallpapersListActivity.O = (byte) 5;
                    } else {
                        wallpapersListActivity.O = (byte) 3;
                    }
                    wallpapersListActivity.H0();
                }
                td9 td9Var2 = ((WallpapersListActivity) this.b).G;
                if (td9Var2 != null) {
                    td9Var2.getViewTreeObserver().removeOnPreDrawListener(this);
                    break;
                }
                break;
            default:
                o6d o6dVar = (o6d) ((aw5) this.b).b;
                o6dVar.n.getViewTreeObserver().removeOnPreDrawListener(this);
                ImageView imageView2 = o6dVar.e;
                if (imageView2 != null) {
                    imageView2.setVisibility(4);
                    o6dVar.e.setImageDrawable(null);
                    Bitmap bitmap2 = o6dVar.h;
                    if (bitmap2 != null) {
                        bitmap2.recycle();
                        o6dVar.h = null;
                    }
                }
                pl.e3(new i5d(this, (byte) 2));
                o6dVar.r = (byte) 0;
                break;
        }
        return true;
    }
}
