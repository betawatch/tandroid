// default package

import android.app.Activity;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.io.File;
import org.telegram.messenger.ApplicationLoaderImpl;
import org.telegram.messenger.a;
import org.telegram.ui.Components.RadialProgress2;
import org.telegram.ui.IUpdateLayout;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class pfc extends IUpdateLayout {
    public FrameLayout a;
    public RadialProgress2 b;
    public th2 c;
    public final Activity d;
    public final ViewGroup e;

    public pfc(Activity activity, ViewGroup viewGroup) {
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
        this.a.setTranslationY(gl.M(44.0f));
        this.a.setBackground(etb.f0(1090519039, 2, -1));
        viewGroup.addView(this.a, vxe.e(-1, 44, 83));
        this.a.setOnClickListener(new w0(this, i, (byte) 28));
        th2 th2Var = new th2(this, activity);
        this.c = th2Var;
        th2Var.setTextSize(gl.M(15.0f));
        this.c.setTypeface(gl.o());
        this.c.setTextColor(-1);
        this.c.setGravity(17);
        this.a.addView(this.c, vxe.g());
        this.c.c(ue6.M0(2131754214, null), false, true);
        RadialProgress2 radialProgress2 = new RadialProgress2(this.c, null);
        this.b = radialProgress2;
        int i2 = etb.Fi;
        radialProgress2.setColors(-1, -1, etb.w0(null, i2, false), etb.w0(null, i2, false));
        this.b.p(0, 0, gl.M(22.0f), gl.M(22.0f));
        this.b.setCircleRadius(gl.M(11.0f));
        this.b.setAsMini();
    }

    @Override // org.telegram.ui.IUpdateLayout
    public final void updateAppUpdateViews(int i, boolean z) {
        int i2;
        if (this.e != null) {
            ((ApplicationLoaderImpl) a.a).getClass();
            zh0 e = zh0.e();
            String str = e.a;
            if (((str == null || (i2 = e.b) == 0) ? null : new wh0(str, i2, e.c)) == null) {
                FrameLayout frameLayout = this.a;
                if (frameLayout == null || frameLayout.getTag() == null) {
                    return;
                }
                this.a.setTag(null);
                FrameLayout frameLayout2 = this.a;
                if (z) {
                    frameLayout2.animate().translationY(gl.M(44.0f)).setInterpolator(q53.g).setListener(new reb(this, (byte) 14)).setDuration(180L).start();
                    return;
                } else {
                    frameLayout2.setTranslationY(gl.M(44.0f));
                    this.a.setVisibility(4);
                    return;
                }
            }
            createUpdateUI(i);
            File g = a.a.g();
            if (g == null || !g.exists()) {
                ((ApplicationLoaderImpl) a.a).getClass();
                boolean z2 = zh0.e().j;
                RadialProgress2 radialProgress2 = this.b;
                if (z2) {
                    radialProgress2.setIcon(3, true, z);
                    RadialProgress2 radialProgress22 = this.b;
                    ((ApplicationLoaderImpl) a.a).getClass();
                    radialProgress22.o(true, zh0.e().k);
                    ((ApplicationLoaderImpl) a.a).getClass();
                    this.c.c(ue6.a0(null, null, 2131754211, Integer.valueOf((int) (zh0.e().k * 100.0f))), z, true);
                } else {
                    radialProgress2.setIcon(2, true, z);
                    this.c.c(ue6.M0(2131754214, null), z, true);
                }
            } else {
                this.b.setIcon(15, true, z);
                this.c.c(ue6.M0(2131754210, null), z, true);
            }
            if (this.a.getTag() == null) {
                this.a.setVisibility(0);
                this.a.setTag(1);
                FrameLayout frameLayout3 = this.a;
                if (z) {
                    frameLayout3.animate().translationY(0.0f).setInterpolator(q53.g).setListener(null).setDuration(180L).start();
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
        if (zh0.e().j) {
            ((ApplicationLoaderImpl) a.a).getClass();
            float f = zh0.e().k;
            this.b.o(true, f);
            this.c.setText(ue6.a0(null, null, 2131754211, Integer.valueOf((int) (f * 100.0f))));
            this.a.invalidate();
        }
    }
}
