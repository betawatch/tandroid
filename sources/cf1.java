// default package

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class cf1 {
    public final int a;
    public final Drawable b;
    public final t71 c;
    public final io d;
    public final io e;
    public final RectF f;
    public String g;
    public t3c h;
    public t3c i;
    public float j;
    public boolean k;
    public final /* synthetic */ df1 l;

    public cf1(df1 df1Var, int i) {
        this.l = df1Var;
        this.c = new t71(df1Var);
        k93 k93Var = k93.h;
        this.d = new io(df1Var, 0L, 260L, k93Var);
        this.e = new io(df1Var, 0L, 260L, k93Var);
        this.f = new RectF();
        this.a = i;
        this.b = df1Var.getContext().getResources().getDrawable(i < 0 ? R.drawable.caption_arrow_up : R.drawable.caption_arrow_down).mutate();
    }

    public final float a() {
        float M = cn.M(30.0f);
        int i = this.a;
        df1 df1Var = this.l;
        if (i < 0) {
            float f = M / 2.0f;
            return Math.max(cn.M(8.0f) + f, (df1Var.h - cn.M(8.0f)) - f);
        }
        return (M / 2.0f) + df1Var.n + cn.M(8.0f);
    }

    public final void b(String str) {
        t3c t3cVar;
        if (TextUtils.equals(str, this.g)) {
            return;
        }
        this.g = str;
        df1 df1Var = this.l;
        if (str == null) {
            t3cVar = null;
        } else {
            t3c t3cVar2 = new t3c(str, 14.0f, cn.o());
            t3cVar2.p = y50.d(110.0f, df1Var.getWidth(), cn.M(40.0f));
            t3cVar = t3cVar2;
        }
        this.h = t3cVar;
        df1Var.invalidate();
    }
}
