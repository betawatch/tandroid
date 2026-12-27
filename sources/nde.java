// default package

import android.app.Activity;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.io.File;
import org.telegram.messenger.ApplicationLoaderImpl;
import org.telegram.messenger.a;
import org.telegram.ui.Components.RadialProgress2;
import org.telegram.ui.IUpdateLayout;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class nde extends IUpdateLayout {
    public FrameLayout a;
    public RadialProgress2 b;
    public xk2 c;
    public final Activity d;
    public final ViewGroup e;

    public nde(Activity activity, ViewGroup viewGroup) {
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
        this.a.setTranslationY(an.M(44.0f));
        this.a.setBackground(fqd.d0(1090519039, 2, -1));
        viewGroup.addView(this.a, hyg.e(-1, 44, 83));
        this.a.setOnClickListener(new o0f(this, i, (byte) 1));
        xk2 xk2Var = new xk2(this, activity);
        this.c = xk2Var;
        xk2Var.setTextSize(an.M(15.0f));
        this.c.setTypeface(an.o());
        this.c.setTextColor(-1);
        this.c.setGravity(17);
        this.a.addView(this.c, hyg.g());
        this.c.c(oo6.M0(2131754182, null), false, true);
        RadialProgress2 radialProgress2 = new RadialProgress2(this.c, null);
        this.b = radialProgress2;
        int i2 = fqd.xi;
        radialProgress2.setColors(-1, -1, fqd.v0(null, i2, false), fqd.v0(null, i2, false));
        this.b.o(0, 0, an.M(22.0f), an.M(22.0f));
        this.b.setCircleRadius(an.M(11.0f));
        this.b.setAsMini();
    }

    @Override // org.telegram.ui.IUpdateLayout
    public final void updateAppUpdateViews(int i, boolean z) {
        int i2;
        if (this.e != null) {
            ((ApplicationLoaderImpl) a.a).getClass();
            hk0 e = hk0.e();
            String str = e.a;
            if (((str == null || (i2 = e.b) == 0) ? null : new ek0(str, i2, e.c)) == null) {
                FrameLayout frameLayout = this.a;
                if (frameLayout == null || frameLayout.getTag() == null) {
                    return;
                }
                this.a.setTag(null);
                FrameLayout frameLayout2 = this.a;
                if (z) {
                    frameLayout2.animate().translationY(an.M(44.0f)).setInterpolator(c93.g).setListener(new xbb(this, (byte) 24)).setDuration(180L).start();
                    return;
                } else {
                    frameLayout2.setTranslationY(an.M(44.0f));
                    this.a.setVisibility(4);
                    return;
                }
            }
            createUpdateUI(i);
            File g = a.a.g();
            if (g == null || !g.exists()) {
                ((ApplicationLoaderImpl) a.a).getClass();
                boolean z2 = hk0.e().j;
                RadialProgress2 radialProgress2 = this.b;
                if (z2) {
                    radialProgress2.setIcon(3, true, z);
                    RadialProgress2 radialProgress22 = this.b;
                    ((ApplicationLoaderImpl) a.a).getClass();
                    radialProgress22.n(true, hk0.e().k);
                    ((ApplicationLoaderImpl) a.a).getClass();
                    this.c.c(oo6.a0(null, null, 2131754179, Integer.valueOf((int) (hk0.e().k * 100.0f))), z, true);
                } else {
                    radialProgress2.setIcon(2, true, z);
                    this.c.c(oo6.M0(2131754182, null), z, true);
                }
            } else {
                this.b.setIcon(15, true, z);
                this.c.c(oo6.M0(2131754178, null), z, true);
            }
            if (this.a.getTag() == null) {
                this.a.setVisibility(0);
                this.a.setTag(1);
                FrameLayout frameLayout3 = this.a;
                if (z) {
                    frameLayout3.animate().translationY(0.0f).setInterpolator(c93.g).setListener(null).setDuration(180L).start();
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
        if (hk0.e().j) {
            ((ApplicationLoaderImpl) a.a).getClass();
            float f = hk0.e().k;
            this.b.n(true, f);
            this.c.setText(oo6.a0(null, null, 2131754179, Integer.valueOf((int) (f * 100.0f))));
            this.a.invalidate();
        }
    }
}
