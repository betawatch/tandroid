// default package

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class qd1 {
    public final int a;
    public final Drawable b;
    public final m61 c;
    public final sn d;
    public final sn e;
    public final RectF f;
    public String g;
    public mie h;
    public mie i;
    public float j;
    public boolean k;
    public final /* synthetic */ rd1 l;

    public qd1(rd1 rd1Var, int i) {
        this.l = rd1Var;
        this.c = new m61(rd1Var);
        i63 i63Var = i63.h;
        this.d = new sn(rd1Var, 0L, 260L, i63Var);
        this.e = new sn(rd1Var, 0L, 260L, i63Var);
        this.f = new RectF();
        this.a = i;
        this.b = rd1Var.getContext().getResources().getDrawable(i < 0 ? R.drawable.caption_arrow_up : R.drawable.caption_arrow_down).mutate();
    }

    public final float a() {
        float M = nm.M(30.0f);
        int i = this.a;
        rd1 rd1Var = this.l;
        if (i < 0) {
            float f = M / 2.0f;
            return Math.max(nm.M(8.0f) + f, (rd1Var.h - nm.M(8.0f)) - f);
        }
        return (M / 2.0f) + rd1Var.n + nm.M(8.0f);
    }

    public final void b(String str) {
        mie mieVar;
        if (TextUtils.equals(str, this.g)) {
            return;
        }
        this.g = str;
        rd1 rd1Var = this.l;
        if (str == null) {
            mieVar = null;
        } else {
            mie mieVar2 = new mie(str, 14.0f, nm.o());
            mieVar2.p = h50.d(110.0f, rd1Var.getWidth(), nm.M(40.0f));
            mieVar = mieVar2;
        }
        this.h = mieVar;
        rd1Var.invalidate();
    }
}
