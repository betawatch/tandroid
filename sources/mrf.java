// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class mrf extends i66 {
    public final /* synthetic */ bf2 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mrf(bf2 bf2Var, Context context) {
        super(context);
        this.r = bf2Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0032, code lost:
    
        if ((pm.M(21.0f) + r6.getRight()) > ((rrf) r5.r.J).getMeasuredWidth()) goto L12;
     */
    @Override // i66, v89
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(View view, u89 u89Var) {
        int j = j(o(), view);
        if (j > 0 || (j == 0 && view.getLeft() - pm.M(21.0f) < 0)) {
            j += pm.M(60.0f);
        } else {
            if (j >= 0) {
                if (j == 0) {
                }
            }
            j -= pm.M(60.0f);
        }
        int k = k(p(), view);
        int max = Math.max(jq7.J2, m((int) Math.sqrt((k * k) + (j * j))));
        if (max > 0) {
            u89Var.b(-j, -k, max, this.j);
        }
    }
}
