// default package

import android.app.Activity;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.io.File;
import org.telegram.messenger.ApplicationLoaderImpl;
import org.telegram.messenger.a;
import org.telegram.ui.Components.RadialProgress2;
import org.telegram.ui.IUpdateLayout;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class qic extends IUpdateLayout {
    public FrameLayout a;
    public RadialProgress2 b;
    public pi2 c;
    public final Activity d;
    public final ViewGroup e;

    public qic(Activity activity, ViewGroup viewGroup) {
        super(activity, viewGroup);
        this.d = activity;
        this.e = viewGroup;
    }

    @Override // org.telegram.ui.IUpdateLayout
    public final void createUpdateUI(int i) {
        ViewGroup viewGroup = this.e;
        if (viewGroup == null || this.a != null) {
            return;
        }
        Activity activity = this.d;
        FrameLayout frameLayout = new FrameLayout(activity);
        this.a = frameLayout;
        frameLayout.setVisibility(4);
        this.a.setTranslationY(am.M(44.0f));
        this.a.setBackground(jwb.f0(1090519039, 2, -1));
        viewGroup.addView(this.a, b1f.e(-1, 44, 83));
        this.a.setOnClickListener(new s3d(this, i, (byte) 1));
        pi2 pi2Var = new pi2(this, activity);
        this.c = pi2Var;
        pi2Var.setTextSize(am.M(15.0f));
        this.c.setTypeface(am.o());
        this.c.setTextColor(-1);
        this.c.setGravity(17);
        this.a.addView(this.c, b1f.g());
        this.c.c(jh6.M0(2131754214, null), false, true);
        RadialProgress2 radialProgress2 = new RadialProgress2(this.c, null);
        this.b = radialProgress2;
        int i2 = jwb.Di;
        radialProgress2.setColors(-1, -1, jwb.x0(null, i2, false), jwb.x0(null, i2, false));
        this.b.p(0, 0, am.M(22.0f), am.M(22.0f));
        this.b.setCircleRadius(am.M(11.0f));
        this.b.setAsMini();
    }

    @Override // org.telegram.ui.IUpdateLayout
    public final void updateAppUpdateViews(int i, boolean z) {
        int i2;
        if (this.e != null) {
            ((ApplicationLoaderImpl) a.a).getClass();
            yi0 e = yi0.e();
            String str = e.a;
            if (((str == null || (i2 = e.b) == 0) ? null : new vi0(str, i2, e.c)) == null) {
                FrameLayout frameLayout = this.a;
                if (frameLayout == null || frameLayout.getTag() == null) {
                    return;
                }
                this.a.setTag(null);
                FrameLayout frameLayout2 = this.a;
                if (z) {
                    frameLayout2.animate().translationY(am.M(44.0f)).setInterpolator(r63.g).setListener(new ocb(this, (byte) 19)).setDuration(180L).start();
                    return;
                } else {
                    frameLayout2.setTranslationY(am.M(44.0f));
                    this.a.setVisibility(4);
                    return;
                }
            }
            createUpdateUI(i);
            File g = a.a.g();
            if (g == null || !g.exists()) {
                ((ApplicationLoaderImpl) a.a).getClass();
                boolean z2 = yi0.e().j;
                RadialProgress2 radialProgress2 = this.b;
                if (z2) {
                    radialProgress2.setIcon(3, true, z);
                    RadialProgress2 radialProgress22 = this.b;
                    ((ApplicationLoaderImpl) a.a).getClass();
                    radialProgress22.o(true, yi0.e().k);
                    ((ApplicationLoaderImpl) a.a).getClass();
                    this.c.c(jh6.a0(null, null, 2131754211, Integer.valueOf((int) (yi0.e().k * 100.0f))), z, true);
                } else {
                    radialProgress2.setIcon(2, true, z);
                    this.c.c(jh6.M0(2131754214, null), z, true);
                }
            } else {
                this.b.setIcon(15, true, z);
                this.c.c(jh6.M0(2131754210, null), z, true);
            }
            if (this.a.getTag() == null) {
                this.a.setVisibility(0);
                this.a.setTag(1);
                FrameLayout frameLayout3 = this.a;
                if (z) {
                    frameLayout3.animate().translationY(0.0f).setInterpolator(r63.g).setListener(null).setDuration(180L).start();
                } else {
                    frameLayout3.setTranslationY(0.0f);
                }
            }
        }
    }

    @Override // org.telegram.ui.IUpdateLayout
    public final void updateFileProgress(Object[] objArr) {
        if (this.a == null || this.c == null) {
            return;
        }
        ((ApplicationLoaderImpl) a.a).getClass();
        if (yi0.e().j) {
            ((ApplicationLoaderImpl) a.a).getClass();
            float f = yi0.e().k;
            this.b.o(true, f);
            this.c.setText(jh6.a0(null, null, 2131754211, Integer.valueOf((int) (f * 100.0f))));
            this.a.invalidate();
        }
    }
}
