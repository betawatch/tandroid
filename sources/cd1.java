// default package

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class cd1 {
    public final int a;
    public final Drawable b;
    public final v51 c;
    public final mn d;
    public final mn e;
    public final RectF f;
    public String g;
    public qnb h;
    public qnb i;
    public float j;
    public boolean k;
    public final /* synthetic */ dd1 l;

    public cd1(dd1 dd1Var, int i) {
        this.l = dd1Var;
        this.c = new v51(dd1Var);
        r53 r53Var = r53.h;
        this.d = new mn(dd1Var, 0L, 260L, r53Var);
        this.e = new mn(dd1Var, 0L, 260L, r53Var);
        this.f = new RectF();
        this.a = i;
        this.b = dd1Var.getContext().getResources().getDrawable(i < 0 ? R.drawable.caption_arrow_up : R.drawable.caption_arrow_down).mutate();
    }

    public final float a() {
        float L = hm.L(30.0f);
        int i = this.a;
        dd1 dd1Var = this.l;
        if (i < 0) {
            float f = L / 2.0f;
            return Math.max(hm.L(8.0f) + f, (dd1Var.h - hm.L(8.0f)) - f);
        }
        return (L / 2.0f) + dd1Var.n + hm.L(8.0f);
    }

    public final void b(String str) {
        qnb qnbVar;
        if (TextUtils.equals(str, this.g)) {
            return;
        }
        this.g = str;
        dd1 dd1Var = this.l;
        if (str == null) {
            qnbVar = null;
        } else {
            qnb qnbVar2 = new qnb(str, 14.0f, hm.o());
            qnbVar2.p = b10.d(110.0f, dd1Var.getWidth(), hm.L(40.0f));
            qnbVar = qnbVar2;
        }
        this.h = qnbVar;
        dd1Var.invalidate();
    }
}
