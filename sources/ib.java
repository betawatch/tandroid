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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ib implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ib(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0440  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0458  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x04bc  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x04c9  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x046d  */
    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onPreDraw() {
        boolean z;
        byte b = 4;
        Object[] objArr = 0;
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
                } else if (!jbVar.b() || Math.abs(jbVar.i - height) < am.M(20.0f)) {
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
                                LaunchActivity launchActivity = LaunchActivity.I1;
                                int expandedHeight = (launchActivity != null || launchActivity.O() == null) ? 0 : LaunchActivity.I1.O().getExpandedHeight();
                                z = jbVar instanceof ka2;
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
                                    am.g3(jbVar.h, 100L);
                                }
                            }
                        }
                        LaunchActivity launchActivity2 = LaunchActivity.I1;
                        if (launchActivity2 != null) {
                        }
                        z = jbVar instanceof ka2;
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
                g91 g91Var = (g91) this.b;
                FrameLayout frameLayout2 = g91Var.c;
                if (!g91Var.E) {
                    float max = Math.max(0.0f, g91Var.y - g91Var.getY());
                    if (frameLayout2.getTranslationY() != max) {
                        frameLayout2.setTranslationY(max);
                        break;
                    }
                }
                break;
            case 2:
                ((ox3) this.b).a.i1.getViewTreeObserver().removeOnPreDrawListener(this);
                break;
            case 3:
                ((k91) this.b).invalidate();
                break;
            case 4:
                fg5 fg5Var = (fg5) this.b;
                ig5 ig5Var = fg5Var.f;
                j91 j91Var = fg5Var.e;
                j91Var.getViewTreeObserver().removeOnPreDrawListener(this);
                j91Var.getLocationOnScreen(fg5Var.I);
                float f4 = fg5Var.s.x + fg5Var.S;
                kg5 kg5Var = fg5Var.W;
                float measuredWidth = ((kg5Var.getMeasuredWidth() / 2.0f) + f4) - r0[0];
                float measuredWidth2 = ((kg5Var.getMeasuredWidth() / 2.0f) + (fg5Var.s.y + fg5Var.T)) - r0[1];
                Object[] objArr2 = measuredWidth2 - ((float) am.M(61.0f)) > 0.0f && ((float) am.M(61.0f)) + measuredWidth2 < ((float) j91Var.getMeasuredHeight());
                if (am.M(61.0f) + measuredWidth + ig5Var.getMeasuredWidth() >= j91Var.getMeasuredWidth() - am.M(16.0f) || objArr2 != true) {
                    if ((measuredWidth - am.M(61.0f)) - ig5Var.getMeasuredWidth() <= am.M(16.0f) || objArr2 != true) {
                        if (measuredWidth2 > j91Var.getMeasuredHeight() * 0.3f) {
                            float measuredWidth3 = measuredWidth / j91Var.getMeasuredWidth();
                            float M = am.M(40.0f) / ig5Var.getMeasuredWidth();
                            ig5Var.setTranslationX((int) (measuredWidth - (ig5Var.getMeasuredWidth() * Math.max(M, Math.min(measuredWidth3, 1.0f - M)))));
                            ig5Var.setTranslationY((int) ((measuredWidth2 - ig5Var.getMeasuredHeight()) - am.M(61.0f)));
                            ig5Var.a(measuredWidth, measuredWidth2, 3);
                            break;
                        } else {
                            float measuredWidth4 = measuredWidth / j91Var.getMeasuredWidth();
                            float M2 = am.M(40.0f) / ig5Var.getMeasuredWidth();
                            ig5Var.setTranslationX((int) (measuredWidth - (ig5Var.getMeasuredWidth() * Math.max(M2, Math.min(measuredWidth4, 1.0f - M2)))));
                            ig5Var.setTranslationY((int) (am.M(61.0f) + measuredWidth2));
                            ig5Var.a(measuredWidth, measuredWidth2, 2);
                            break;
                        }
                    } else {
                        float M3 = am.M(40.0f) / ig5Var.getMeasuredHeight();
                        float max2 = Math.max(M3, Math.min(measuredWidth2 / j91Var.getMeasuredHeight(), 1.0f - M3));
                        ig5Var.setTranslationX((int) ((measuredWidth - am.M(61.0f)) - ig5Var.getMeasuredWidth()));
                        ig5Var.setTranslationY((int) (measuredWidth2 - (ig5Var.getMeasuredHeight() * max2)));
                        ig5Var.a(measuredWidth, measuredWidth2, 1);
                        break;
                    }
                } else {
                    ig5Var.setTranslationX(am.M(61.0f) + measuredWidth);
                    float measuredHeight = measuredWidth2 / j91Var.getMeasuredHeight();
                    float M4 = am.M(40.0f) / ig5Var.getMeasuredHeight();
                    ig5Var.setTranslationY((int) (measuredWidth2 - (ig5Var.getMeasuredHeight() * Math.max(M4, Math.min(measuredHeight, 1.0f - M4)))));
                    ig5Var.a(measuredWidth, measuredWidth2, 0);
                    break;
                }
                break;
            case 5:
                ((k91) this.b).invalidate();
                break;
            case 6:
                hs7 hs7Var = (hs7) this.b;
                hs7Var.getViewTreeObserver().removeOnPreDrawListener(this);
                ArrayList arrayList2 = new ArrayList();
                for (int i5 = 0; i5 < hs7Var.getChildCount(); i5++) {
                    arrayList2.add(hs7Var.getChildAt(i5));
                }
                Collections.sort(arrayList2, new or7(b2));
                for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                    View view2 = (View) arrayList2.get(i6);
                    view2.animate().cancel();
                    view2.setAlpha(0.0f);
                    view2.setTranslationY(am.M(24.0f));
                    view2.animate().alpha(1.0f).translationY(0.0f).setStartDelay(i6 * 40).setDuration(360L).setInterpolator(r63.h).start();
                }
                break;
            case 7:
                hf8 hf8Var = (hf8) this.b;
                if (hf8Var.getParentActivity() != null) {
                    int rotation = ((WindowManager) a.b.getSystemService("window")).getDefaultDisplay().getRotation();
                    hf8Var.n = (byte) 2;
                    if (!am.R1() && (rotation == 3 || rotation == 1)) {
                        hf8Var.n = (byte) 4;
                    }
                    hf8Var.s.f();
                }
                ye9 ye9Var = ((hf8) this.b).r;
                if (ye9Var != null) {
                    ye9Var.getViewTreeObserver().removeOnPreDrawListener(this);
                    break;
                }
                break;
            case 8:
                PhotoViewer photoViewer = (PhotoViewer) this.b;
                photoViewer.w3.getViewTreeObserver().removeOnPreDrawListener(this);
                ImageView imageView = photoViewer.x3;
                if (imageView != null) {
                    if (photoViewer.J3) {
                        final Object[] objArr3 = objArr == true ? 1 : 0;
                        am.g3(new Runnable(this) { // from class: dk8
                            public final /* synthetic */ ib b;

                            {
                                this.b = this;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b3 = objArr3;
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
                am.f3(new Runnable(this) { // from class: dk8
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
            case 9:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                if (profileActivity.fragmentView != null) {
                    RectF rectF = ProfileActivity.s7;
                    profileActivity.M1();
                    profileActivity.Z2(true);
                    profileActivity.fragmentView.getViewTreeObserver().removeOnPreDrawListener(this);
                    break;
                }
                break;
            case 10:
                bzb bzbVar = (bzb) ((do3) this.b).b;
                bzbVar.getViewTreeObserver().removeOnPreDrawListener(this);
                bzbVar.getTransitionParams().e();
                bzbVar.getTransitionParams().a();
                bzbVar.getTransitionParams().h = true;
                bzbVar.getTransitionParams().L1 = 0.0f;
                ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat3.addUpdateListener(new pmb(this, b));
                ofFloat3.addListener(new ocb(this, (byte) 10));
                ofFloat3.start();
                break;
            case 11:
                WallpapersListActivity wallpapersListActivity = (WallpapersListActivity) this.b;
                if (wallpapersListActivity.getParentActivity() != null) {
                    int rotation2 = ((WindowManager) a.b.getSystemService("window")).getDefaultDisplay().getRotation();
                    if (am.R1()) {
                        wallpapersListActivity.O = (byte) 3;
                    } else if (rotation2 == 3 || rotation2 == 1) {
                        wallpapersListActivity.O = (byte) 5;
                    } else {
                        wallpapersListActivity.O = (byte) 3;
                    }
                    wallpapersListActivity.I0();
                }
                ye9 ye9Var2 = ((WallpapersListActivity) this.b).G;
                if (ye9Var2 != null) {
                    ye9Var2.getViewTreeObserver().removeOnPreDrawListener(this);
                    break;
                }
                break;
            default:
                g7d g7dVar = (g7d) ((ix5) this.b).b;
                g7dVar.n.getViewTreeObserver().removeOnPreDrawListener(this);
                ImageView imageView2 = g7dVar.e;
                if (imageView2 != null) {
                    imageView2.setVisibility(4);
                    g7dVar.e.setImageDrawable(null);
                    Bitmap bitmap2 = g7dVar.h;
                    if (bitmap2 != null) {
                        bitmap2.recycle();
                        g7dVar.h = null;
                    }
                }
                am.f3(new j2d(this, (byte) 6));
                g7dVar.r = (byte) 0;
                break;
        }
        return true;
    }
}
