// default package

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ft8 extends FrameLayout {
    public final bvd a;
    public final y71 b;
    public final zz3 c;
    public cke d;
    public long e;
    public float f;
    public k35 h;
    public ege n;
    public Runnable r;

    public ft8(Context context, bqd bqdVar, po0 po0Var) {
        super(context);
        this.e = -1L;
        this.f = 1.39f;
        a aVar = new a(context, bqdVar);
        aVar.setBackButtonImage(R.drawable.ic_ab_back);
        aVar.setTitle(oo6.M0(2131751128, null));
        aVar.L(-1, false);
        aVar.K(587202559, false);
        aVar.setActionBarMenuOnItemClick(new r46(this, (byte) 22));
        addView(aVar, hyg.e(-1, -2, 55));
        bvd bvdVar = new bvd(context, null, null, bqdVar, po0Var);
        this.a = bvdVar;
        bvdVar.b1 = true;
        addView(bvdVar, hyg.d(-1, 388.0f, 87, 0.0f, 0.0f, 0.0f, 74.0f));
        y71 y71Var = new y71(bqdVar, context, true);
        this.b = y71Var;
        y71Var.i(oo6.M0(2131751129, null), false, true);
        y71Var.f();
        addView(y71Var, hyg.d(-1, 48.0f, 87, 16.0f, 10.0f, 16.0f, 16.0f));
        zz3 zz3Var = new zz3(context, oo6.M0(2131751130, null));
        this.c = zz3Var;
        zz3Var.setOnClickListener(new k75(this, context, bqdVar, (byte) 16));
        addView(zz3Var, hyg.d(-1, 32.0f, 87, 60.0f, 0.0f, 60.0f, 134.0f));
        bvdVar.setDelegate(new ts4(this));
    }

    public final void a(f17 f17Var, cke ckeVar, bqd bqdVar) {
        int i;
        y71 y71Var = this.b;
        y71Var.a = bqdVar;
        y71Var.I = false;
        y71Var.updateColors();
        int i2 = f17Var.F;
        if (i2 <= 0 || (i = f17Var.G) <= 0) {
            this.f = 1.39f;
        } else {
            this.f = Utilities.i(i / i2, 1.39f, 0.85f);
        }
        this.d = ckeVar;
        long j = f17Var.d;
        if (j >= 0) {
            this.e = j;
            ckeVar.p0(j, false);
        } else {
            this.e = ckeVar.S();
        }
        String path = ckeVar.J.getPath();
        long U = ckeVar.U();
        sd4 sd4Var = ckeVar.d;
        sd4Var.B1();
        this.a.u(false, path, U, sd4Var.b0);
        long U2 = ckeVar.U();
        float max = 2.8f / Math.max(60L, U2);
        float max2 = (1.0f - max) * (this.e / Math.max(1L, ckeVar.U()));
        bvd bvdVar = this.a;
        bvdVar.setVideoLeft(max2);
        bvdVar.setVideoRight(max2 + max);
        bvdVar.d1 = 0L;
        bvdVar.e1 = U2;
        vud vudVar = bvdVar.h;
        if (vudVar != null) {
            vudVar.a(true);
        }
        bvdVar.p();
    }

    public long getTime() {
        return this.e;
    }

    public void setOnClose(Runnable runnable) {
        this.r = runnable;
    }

    public void setOnGalleryImage(ege egeVar) {
        this.n = egeVar;
    }
}
