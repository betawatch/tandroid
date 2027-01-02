// default package

import android.app.Activity;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.io.File;
import org.telegram.messenger.ApplicationLoaderImpl;
import org.telegram.messenger.a;
import org.telegram.ui.Components.RadialProgress2;
import org.telegram.ui.IUpdateLayout;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class khf extends IUpdateLayout {
    public FrameLayout a;
    public RadialProgress2 b;
    public eg2 c;
    public final Activity d;
    public final ViewGroup e;

    public khf(Activity activity, ViewGroup viewGroup) {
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
        this.a.setTranslationY(pm.M(44.0f));
        this.a.setBackground(eve.d0(1090519039, 2, -1));
        viewGroup.addView(this.a, f2i.e(-1, 44, 83));
        this.a.setOnClickListener(new z3g(this, i, (byte) 1));
        eg2 eg2Var = new eg2(this, activity);
        this.c = eg2Var;
        eg2Var.setTextSize(pm.M(15.0f));
        this.c.setTypeface(pm.o());
        this.c.setTextColor(-1);
        this.c.setGravity(17);
        this.a.addView(this.c, f2i.g());
        this.c.c(md6.M0(2131754182, null), false, true);
        RadialProgress2 radialProgress2 = new RadialProgress2(this.c, null);
        this.b = radialProgress2;
        int i2 = eve.xi;
        radialProgress2.setColors(-1, -1, eve.v0(null, i2, false), eve.v0(null, i2, false));
        this.b.o(0, 0, pm.M(22.0f), pm.M(22.0f));
        this.b.setCircleRadius(pm.M(11.0f));
        this.b.setAsMini();
    }

    @Override // org.telegram.ui.IUpdateLayout
    public final void updateAppUpdateViews(int i, boolean z) {
        int i2;
        if (this.e != null) {
            ((ApplicationLoaderImpl) a.a).getClass();
            hj0 e = hj0.e();
            String str = e.a;
            if (((str == null || (i2 = e.b) == 0) ? null : new ej0(str, i2, e.c)) == null) {
                FrameLayout frameLayout = this.a;
                if (frameLayout == null || frameLayout.getTag() == null) {
                    return;
                }
                this.a.setTag(null);
                FrameLayout frameLayout2 = this.a;
                if (z) {
                    frameLayout2.animate().translationY(pm.M(44.0f)).setInterpolator(q33.g).setListener(new qna(this, (byte) 25)).setDuration(180L).start();
                    return;
                } else {
                    frameLayout2.setTranslationY(pm.M(44.0f));
                    this.a.setVisibility(4);
                    return;
                }
            }
            createUpdateUI(i);
            File g = a.a.g();
            if (g == null || !g.exists()) {
                ((ApplicationLoaderImpl) a.a).getClass();
                boolean z2 = hj0.e().j;
                RadialProgress2 radialProgress2 = this.b;
                if (z2) {
                    radialProgress2.setIcon(3, true, z);
                    RadialProgress2 radialProgress22 = this.b;
                    ((ApplicationLoaderImpl) a.a).getClass();
                    radialProgress22.n(true, hj0.e().k);
                    ((ApplicationLoaderImpl) a.a).getClass();
                    this.c.c(md6.a0(null, null, 2131754179, Integer.valueOf((int) (hj0.e().k * 100.0f))), z, true);
                } else {
                    radialProgress2.setIcon(2, true, z);
                    this.c.c(md6.M0(2131754182, null), z, true);
                }
            } else {
                this.b.setIcon(15, true, z);
                this.c.c(md6.M0(2131754178, null), z, true);
            }
            if (this.a.getTag() == null) {
                this.a.setVisibility(0);
                this.a.setTag(1);
                FrameLayout frameLayout3 = this.a;
                if (z) {
                    frameLayout3.animate().translationY(0.0f).setInterpolator(q33.g).setListener(null).setDuration(180L).start();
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
        if (hj0.e().j) {
            ((ApplicationLoaderImpl) a.a).getClass();
            float f = hj0.e().k;
            this.b.n(true, f);
            this.c.setText(md6.a0(null, null, 2131754179, Integer.valueOf((int) (f * 100.0f))));
            this.a.invalidate();
        }
    }
}
