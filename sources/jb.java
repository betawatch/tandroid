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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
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
                                z = kbVar instanceof k82;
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
                        z = kbVar instanceof k82;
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
                y81 y81Var = (y81) this.b;
                FrameLayout frameLayout2 = y81Var.c;
                if (!y81Var.H) {
                    float max = Math.max(0.0f, y81Var.y - y81Var.getY());
                    if (frameLayout2.getTranslationY() != max) {
                        frameLayout2.setTranslationY(max);
                        break;
                    }
                }
                break;
            case 2:
                ((zv3) this.b).a.l1.getViewTreeObserver().removeOnPreDrawListener(this);
                break;
            case 3:
                ((c91) this.b).invalidate();
                break;
            case 4:
                ad5 ad5Var = (ad5) this.b;
                cd5 cd5Var = ad5Var.f;
                b91 b91Var = ad5Var.e;
                b91Var.getViewTreeObserver().removeOnPreDrawListener(this);
                b91Var.getLocationOnScreen(ad5Var.L);
                float f4 = ad5Var.s.x + ad5Var.V;
                ed5 ed5Var = ad5Var.Z;
                float measuredWidth = ((ed5Var.getMeasuredWidth() / 2.0f) + f4) - r0[0];
                float measuredWidth2 = ((ed5Var.getMeasuredWidth() / 2.0f) + (ad5Var.s.y + ad5Var.W)) - r0[1];
                Object[] objArr2 = measuredWidth2 - ((float) pm.M(61.0f)) > 0.0f && ((float) pm.M(61.0f)) + measuredWidth2 < ((float) b91Var.getMeasuredHeight());
                if (pm.M(61.0f) + measuredWidth + cd5Var.getMeasuredWidth() >= b91Var.getMeasuredWidth() - pm.M(16.0f) || objArr2 != true) {
                    if ((measuredWidth - pm.M(61.0f)) - cd5Var.getMeasuredWidth() <= pm.M(16.0f) || objArr2 != true) {
                        if (measuredWidth2 > b91Var.getMeasuredHeight() * 0.3f) {
                            float measuredWidth3 = measuredWidth / b91Var.getMeasuredWidth();
                            float M = pm.M(40.0f) / cd5Var.getMeasuredWidth();
                            cd5Var.setTranslationX((int) (measuredWidth - (cd5Var.getMeasuredWidth() * dja.y(1.0f, M, measuredWidth3, M))));
                            cd5Var.setTranslationY((int) ((measuredWidth2 - cd5Var.getMeasuredHeight()) - pm.M(61.0f)));
                            cd5Var.a(measuredWidth, measuredWidth2, 3);
                            break;
                        } else {
                            float measuredWidth4 = measuredWidth / b91Var.getMeasuredWidth();
                            float M2 = pm.M(40.0f) / cd5Var.getMeasuredWidth();
                            cd5Var.setTranslationX((int) (measuredWidth - (cd5Var.getMeasuredWidth() * dja.y(1.0f, M2, measuredWidth4, M2))));
                            cd5Var.setTranslationY((int) (pm.M(61.0f) + measuredWidth2));
                            cd5Var.a(measuredWidth, measuredWidth2, 2);
                            break;
                        }
                    } else {
                        float M3 = pm.M(40.0f) / cd5Var.getMeasuredHeight();
                        float y = dja.y(1.0f, M3, measuredWidth2 / b91Var.getMeasuredHeight(), M3);
                        cd5Var.setTranslationX((int) ((measuredWidth - pm.M(61.0f)) - cd5Var.getMeasuredWidth()));
                        cd5Var.setTranslationY((int) (measuredWidth2 - (cd5Var.getMeasuredHeight() * y)));
                        cd5Var.a(measuredWidth, measuredWidth2, 1);
                        break;
                    }
                } else {
                    cd5Var.setTranslationX(pm.M(61.0f) + measuredWidth);
                    float measuredHeight = measuredWidth2 / b91Var.getMeasuredHeight();
                    float M4 = pm.M(40.0f) / cd5Var.getMeasuredHeight();
                    cd5Var.setTranslationY((int) (measuredWidth2 - (cd5Var.getMeasuredHeight() * dja.y(1.0f, M4, measuredHeight, M4))));
                    cd5Var.a(measuredWidth, measuredWidth2, 0);
                    break;
                }
                break;
            case 5:
                ((c91) this.b).invalidate();
                break;
            case 6:
                zn7 zn7Var = (zn7) this.b;
                zn7Var.getViewTreeObserver().removeOnPreDrawListener(this);
                ArrayList arrayList2 = new ArrayList();
                for (int i5 = 0; i5 < zn7Var.getChildCount(); i5++) {
                    arrayList2.add(zn7Var.getChildAt(i5));
                }
                Collections.sort(arrayList2, new pe7((byte) 6));
                for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                    View view2 = (View) arrayList2.get(i6);
                    view2.animate().cancel();
                    view2.setAlpha(0.0f);
                    view2.setTranslationY(pm.M(24.0f));
                    view2.animate().alpha(1.0f).translationY(0.0f).setStartDelay(i6 * 40).setDuration(360L).setInterpolator(q33.h).start();
                }
                break;
            case 7:
                ja8 ja8Var = (ja8) this.b;
                if (ja8Var.getParentActivity() != null) {
                    int rotation = ((WindowManager) a.b.getSystemService("window")).getDefaultDisplay().getRotation();
                    ja8Var.n = (byte) 2;
                    if (!pm.S1() && (rotation == 3 || rotation == 1)) {
                        ja8Var.n = (byte) 4;
                    }
                    ja8Var.s.f();
                }
                a89 a89Var = ((ja8) this.b).r;
                if (a89Var != null) {
                    a89Var.getViewTreeObserver().removeOnPreDrawListener(this);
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
                        pm.i3(new Runnable(this) { // from class: bf8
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
                pm.h3(new Runnable(this) { // from class: bf8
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
                qxe qxeVar = (qxe) ((fm3) this.b).b;
                qxeVar.getViewTreeObserver().removeOnPreDrawListener(this);
                qxeVar.getTransitionParams().e();
                qxeVar.getTransitionParams().a();
                qxeVar.getTransitionParams().h = true;
                qxeVar.getTransitionParams().N1 = 0.0f;
                ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat3.addUpdateListener(new w5b(this, (byte) 9));
                ofFloat3.addListener(new qna(this, (byte) 16));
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
                a89 a89Var2 = ((WallpapersListActivity) this.b).J;
                if (a89Var2 != null) {
                    a89Var2.getViewTreeObserver().removeOnPreDrawListener(this);
                    break;
                }
                break;
            default:
                i7g i7gVar = (i7g) ((ot5) this.b).b;
                i7gVar.n.getViewTreeObserver().removeOnPreDrawListener(this);
                ImageView imageView2 = i7gVar.e;
                if (imageView2 != null) {
                    imageView2.setVisibility(4);
                    i7gVar.e.setImageDrawable(null);
                    Bitmap bitmap2 = i7gVar.h;
                    if (bitmap2 != null) {
                        bitmap2.recycle();
                        i7gVar.h = null;
                    }
                }
                pm.h3(new e5g(this, (byte) 3));
                i7gVar.r = (byte) 0;
                break;
        }
        return true;
    }
}
