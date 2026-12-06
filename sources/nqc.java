// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class nqc extends m96 {
    public final /* synthetic */ jh2 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nqc(jh2 jh2Var, Context context) {
        super(context);
        this.r = jh2Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0032, code lost:
    
        if ((ul.M(21.0f) + r6.getRight()) > ((sqc) r5.r.J).getMeasuredWidth()) goto L12;
     */
    @Override // m96, af9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(View view, ze9 ze9Var) {
        int j = j(o(), view);
        if (j > 0 || (j == 0 && view.getLeft() - ul.M(21.0f) < 0)) {
            j += ul.M(60.0f);
        } else {
            if (j >= 0) {
                if (j == 0) {
                }
            }
            j -= ul.M(60.0f);
        }
        int k = k(p(), view);
        int max = Math.max(yt7.J2, m((int) Math.sqrt((k * k) + (j * j))));
        if (max > 0) {
            ze9Var.b(-j, -k, max, this.j);
        }
    }
}
