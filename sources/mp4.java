// default package

import android.content.Context;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class mp4 {
    public final LinearLayout a;
    public final int b;
    public final int c;
    public final Context d;
    public final /* synthetic */ np4 e;

    public mp4(np4 np4Var, Context context, int i) {
        this.e = np4Var;
        this.d = context;
        this.b = i;
        int M = ul.M(18.0f);
        this.c = M;
        pp4 pp4Var = np4Var.Q;
        bp4 bp4Var = pp4.p;
        LinearLayout b = pp4Var.b(context, null, true, false, false);
        b.setPadding(M, 0, M, 0);
        this.a = b;
    }
}
