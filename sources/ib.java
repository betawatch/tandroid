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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ib implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ib(Object obj, byte b) {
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
                jb jbVar = (jb) this.b;
                FrameLayout frameLayout = jbVar.a;
                int height = frameLayout.getHeight();
                int i = height - jbVar.i();
                int i2 = jbVar.i;
                if (i == i2 - jbVar.k || height == i2 || jbVar.m != null) {
                    if (jbVar.m == null) {
                        jbVar.i = height;
                        jbVar.j = jbVar.c.getHeight();
                        jbVar.k = jbVar.i();
                        jbVar.e = false;
                    }
                } else if (!jbVar.b() || Math.abs(jbVar.i - height) < ul.M(20.0f)) {
                    jbVar.i = height;
                    jbVar.j = jbVar.c.getHeight();
                    jbVar.k = jbVar.i();
                    jbVar.e = false;
                } else if (jbVar.i == -1 || jbVar.j != jbVar.c.getHeight()) {
                    jbVar.i = height;
                    jbVar.j = jbVar.c.getHeight();
                    jbVar.k = jbVar.i();
                    break;
                } else {
                    boolean z2 = height < jbVar.c.getBottom();
                    jbVar.s = z2;
                    int i3 = jbVar.i;
                    if (jbVar.v) {
                        jbVar.v = false;
                    } else if (jbVar.u) {
                        ValueAnimator valueAnimator = jbVar.m;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                        }
                        int i4 = jbVar.i();
                        ArrayList arrayList = jbVar.o;
                        arrayList.clear();
                        View view = frameLayout;
                        while (view != null) {
                            arrayList.add(view);
                            if (view != jbVar.d) {
                                view = view.getParent() instanceof View ? (View) view.getParent() : null;
                            } else {
                                LaunchActivity launchActivity = LaunchActivity.H1;
                                int expandedHeight = (launchActivity != null || launchActivity.O() == null) ? 0 : LaunchActivity.H1.O().getExpandedHeight();
                                z = jbVar instanceof ia2;
                                if (!z) {
                                    jbVar.h(Math.max(i3, height + expandedHeight));
                                }
                                jbVar.d.requestLayout();
                                jbVar.g(z2);
                                float f = height - i3;
                                jbVar.f = true;
                                if (height <= i3) {
                                    float f2 = f - i4;
                                    if (!z) {
                                        frameLayout.setTranslationY(-f2);
                                    }
                                    jbVar.e(f2, 1.0f, z2);
                                    jbVar.p = -f2;
                                    jbVar.q = -expandedHeight;
                                    jbVar.r = true;
                                } else {
                                    if (!z) {
                                        frameLayout.setTranslationY(jbVar.k);
                                    }
                                    jbVar.e(-jbVar.k, 0.0f, z2);
                                    jbVar.q = -jbVar.k;
                                    jbVar.p = f;
                                    jbVar.r = false;
                                }
                                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                                jbVar.m = ofFloat;
                                jbVar.e = false;
                                ofFloat.addUpdateListener(new g0(jbVar, (byte) 4));
                                jbVar.m.addListener(new h0(jbVar, (byte) 5));
                                jbVar.m.setDuration(250L);
                                jbVar.m.setInterpolator(jb.w);
                                jbVar.n.d();
                                if (jbVar.g) {
                                    jbVar.m.start();
                                } else {
                                    jbVar.g = false;
                                    SystemClock.elapsedRealtime();
                                    ul.f3(jbVar.h, 100L);
                                }
                            }
                        }
                        LaunchActivity launchActivity2 = LaunchActivity.H1;
                        if (launchActivity2 != null) {
                        }
                        z = jbVar instanceof ia2;
                        if (!z) {
                        }
                        jbVar.d.requestLayout();
                        jbVar.g(z2);
                        float f3 = height - i3;
                        jbVar.f = true;
                        if (height <= i3) {
                        }
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                        jbVar.m = ofFloat2;
                        jbVar.e = false;
                        ofFloat2.addUpdateListener(new g0(jbVar, (byte) 4));
                        jbVar.m.addListener(new h0(jbVar, (byte) 5));
                        jbVar.m.setDuration(250L);
                        jbVar.m.setInterpolator(jb.w);
                        jbVar.n.d();
                        if (jbVar.g) {
                        }
                    }
                    jbVar.i = height;
                    jbVar.j = jbVar.c.getHeight();
                    jbVar.k = jbVar.i();
                    break;
                }
                break;
            case 1:
                a91 a91Var = (a91) this.b;
                FrameLayout frameLayout2 = a91Var.c;
                if (!a91Var.E) {
                    float max = Math.max(0.0f, a91Var.y - a91Var.getY());
                    if (frameLayout2.getTranslationY() != max) {
                        frameLayout2.setTranslationY(max);
                        break;
                    }
                }
                break;
            case 2:
                ((mx3) this.b).a.i1.getViewTreeObserver().removeOnPreDrawListener(this);
                break;
            case 3:
                ((e91) this.b).invalidate();
                break;
            case 4:
                af5 af5Var = (af5) this.b;
                ef5 ef5Var = af5Var.f;
                d91 d91Var = af5Var.e;
                d91Var.getViewTreeObserver().removeOnPreDrawListener(this);
                d91Var.getLocationOnScreen(af5Var.I);
                float f4 = af5Var.s.x + af5Var.S;
                gf5 gf5Var = af5Var.W;
                float measuredWidth = ((gf5Var.getMeasuredWidth() / 2.0f) + f4) - r0[0];
                float measuredWidth2 = ((gf5Var.getMeasuredWidth() / 2.0f) + (af5Var.s.y + af5Var.T)) - r0[1];
                Object[] objArr3 = measuredWidth2 - ((float) ul.M(61.0f)) > 0.0f && ((float) ul.M(61.0f)) + measuredWidth2 < ((float) d91Var.getMeasuredHeight());
                if (ul.M(61.0f) + measuredWidth + ef5Var.getMeasuredWidth() >= d91Var.getMeasuredWidth() - ul.M(16.0f) || objArr3 != true) {
                    if ((measuredWidth - ul.M(61.0f)) - ef5Var.getMeasuredWidth() <= ul.M(16.0f) || objArr3 != true) {
                        if (measuredWidth2 > d91Var.getMeasuredHeight() * 0.3f) {
                            float measuredWidth3 = measuredWidth / d91Var.getMeasuredWidth();
                            float M = ul.M(40.0f) / ef5Var.getMeasuredWidth();
                            ef5Var.setTranslationX((int) (measuredWidth - (ef5Var.getMeasuredWidth() * Math.max(M, Math.min(measuredWidth3, 1.0f - M)))));
                            ef5Var.setTranslationY((int) ((measuredWidth2 - ef5Var.getMeasuredHeight()) - ul.M(61.0f)));
                            ef5Var.a(measuredWidth, measuredWidth2, 3);
                            break;
                        } else {
                            float measuredWidth4 = measuredWidth / d91Var.getMeasuredWidth();
                            float M2 = ul.M(40.0f) / ef5Var.getMeasuredWidth();
                            ef5Var.setTranslationX((int) (measuredWidth - (ef5Var.getMeasuredWidth() * Math.max(M2, Math.min(measuredWidth4, 1.0f - M2)))));
                            ef5Var.setTranslationY((int) (ul.M(61.0f) + measuredWidth2));
                            ef5Var.a(measuredWidth, measuredWidth2, 2);
                            break;
                        }
                    } else {
                        float M3 = ul.M(40.0f) / ef5Var.getMeasuredHeight();
                        float max2 = Math.max(M3, Math.min(measuredWidth2 / d91Var.getMeasuredHeight(), 1.0f - M3));
                        ef5Var.setTranslationX((int) ((measuredWidth - ul.M(61.0f)) - ef5Var.getMeasuredWidth()));
                        ef5Var.setTranslationY((int) (measuredWidth2 - (ef5Var.getMeasuredHeight() * max2)));
                        ef5Var.a(measuredWidth, measuredWidth2, 1);
                        break;
                    }
                } else {
                    ef5Var.setTranslationX(ul.M(61.0f) + measuredWidth);
                    float measuredHeight = measuredWidth2 / d91Var.getMeasuredHeight();
                    float M4 = ul.M(40.0f) / ef5Var.getMeasuredHeight();
                    ef5Var.setTranslationY((int) (measuredWidth2 - (ef5Var.getMeasuredHeight() * Math.max(M4, Math.min(measuredHeight, 1.0f - M4)))));
                    ef5Var.a(measuredWidth, measuredWidth2, 0);
                    break;
                }
                break;
            case 5:
                View view2 = ((jq5) this.b).fragmentView;
                if (view2 != null) {
                    view2.getViewTreeObserver().removeOnPreDrawListener(this);
                    int rotation = ((WindowManager) a.b.getSystemService("window")).getDefaultDisplay().getRotation();
                    if (rotation == 3 || rotation == 1) {
                        ((jq5) this.b).f.setOrientation(0);
                    } else {
                        ((jq5) this.b).f.setOrientation(1);
                    }
                    View view3 = ((jq5) this.b).fragmentView;
                    view3.setPadding(view3.getPaddingLeft(), 0, ((jq5) this.b).fragmentView.getPaddingRight(), ((jq5) this.b).fragmentView.getPaddingBottom());
                    break;
                }
                break;
            case 6:
                ((e91) this.b).invalidate();
                break;
            case 7:
                mr7 mr7Var = (mr7) this.b;
                mr7Var.getViewTreeObserver().removeOnPreDrawListener(this);
                ArrayList arrayList2 = new ArrayList();
                for (int i5 = 0; i5 < mr7Var.getChildCount(); i5++) {
                    arrayList2.add(mr7Var.getChildAt(i5));
                }
                Collections.sort(arrayList2, new ir7(objArr == true ? 1 : 0));
                for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                    View view4 = (View) arrayList2.get(i6);
                    view4.animate().cancel();
                    view4.setAlpha(0.0f);
                    view4.setTranslationY(ul.M(24.0f));
                    view4.animate().alpha(1.0f).translationY(0.0f).setStartDelay(i6 * 40).setDuration(360L).setInterpolator(n63.h).start();
                }
                break;
            case 8:
                le8 le8Var = (le8) this.b;
                if (le8Var.getParentActivity() != null) {
                    int rotation2 = ((WindowManager) a.b.getSystemService("window")).getDefaultDisplay().getRotation();
                    le8Var.n = (byte) 2;
                    if (!ul.Q1() && (rotation2 == 3 || rotation2 == 1)) {
                        le8Var.n = (byte) 4;
                    }
                    le8Var.s.f();
                }
                ce9 ce9Var = ((le8) this.b).r;
                if (ce9Var != null) {
                    ce9Var.getViewTreeObserver().removeOnPreDrawListener(this);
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
                        ul.f3(new Runnable(this) { // from class: gj8
                            public final /* synthetic */ ib b;

                            {
                                this.b = this;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b3 = objArr4;
                                ib ibVar = this.b;
                                switch (b3) {
                                    case 0:
                                        PhotoViewer photoViewer2 = (PhotoViewer) ibVar.b;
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
                                        PhotoViewer photoViewer3 = (PhotoViewer) ibVar.b;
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
                ul.e3(new Runnable(this) { // from class: gj8
                    public final /* synthetic */ ib b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        ib ibVar = this.b;
                        switch (b3) {
                            case 0:
                                PhotoViewer photoViewer2 = (PhotoViewer) ibVar.b;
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
                                PhotoViewer photoViewer3 = (PhotoViewer) ibVar.b;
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
                    RectF rectF = ProfileActivity.s7;
                    profileActivity.L1();
                    profileActivity.Y2(true);
                    profileActivity.fragmentView.getViewTreeObserver().removeOnPreDrawListener(this);
                    break;
                }
                break;
            case 11:
                lyb lybVar = (lyb) ((bo3) this.b).b;
                lybVar.getViewTreeObserver().removeOnPreDrawListener(this);
                lybVar.getTransitionParams().e();
                lybVar.getTransitionParams().a();
                lybVar.getTransitionParams().h = true;
                lybVar.getTransitionParams().L1 = 0.0f;
                ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat3.addUpdateListener(new dxb(this, b));
                ofFloat3.addListener(new tcb(this, (byte) 8));
                ofFloat3.start();
                break;
            case 12:
                WallpapersListActivity wallpapersListActivity = (WallpapersListActivity) this.b;
                if (wallpapersListActivity.getParentActivity() != null) {
                    int rotation3 = ((WindowManager) a.b.getSystemService("window")).getDefaultDisplay().getRotation();
                    if (ul.Q1()) {
                        wallpapersListActivity.O = (byte) 3;
                    } else if (rotation3 == 3 || rotation3 == 1) {
                        wallpapersListActivity.O = (byte) 5;
                    } else {
                        wallpapersListActivity.O = (byte) 3;
                    }
                    wallpapersListActivity.H0();
                }
                ce9 ce9Var2 = ((WallpapersListActivity) this.b).G;
                if (ce9Var2 != null) {
                    ce9Var2.getViewTreeObserver().removeOnPreDrawListener(this);
                    break;
                }
                break;
            default:
                v6d v6dVar = (v6d) ((fw5) this.b).b;
                v6dVar.n.getViewTreeObserver().removeOnPreDrawListener(this);
                ImageView imageView2 = v6dVar.e;
                if (imageView2 != null) {
                    imageView2.setVisibility(4);
                    v6dVar.e.setImageDrawable(null);
                    Bitmap bitmap2 = v6dVar.h;
                    if (bitmap2 != null) {
                        bitmap2.recycle();
                        v6dVar.h = null;
                    }
                }
                ul.e3(new p5d(this, (byte) 2));
                v6dVar.r = (byte) 0;
                break;
        }
        return true;
    }
}
