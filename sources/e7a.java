// default package

import android.content.Context;
import android.text.TextUtils;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class e7a extends tz9 {
    public fp9 f;
    public final /* synthetic */ r7a h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e7a(r7a r7aVar, Context context, j63 j63Var) {
        super(context, 13.0f, j63Var);
        this.h = r7aVar;
    }

    @Override // tz9
    public final void a(String str) {
        fp9 fp9Var = this.f;
        if (fp9Var != null) {
            hl.r(fp9Var);
        }
        this.f = new fp9(this, str, (byte) 27);
        boolean isEmpty = TextUtils.isEmpty(str);
        fp9 fp9Var2 = this.f;
        if (isEmpty) {
            fp9Var2.run();
        } else {
            hl.e3(fp9Var2, 300L);
        }
        if (this.f != null) {
            r7a r7aVar = this.h;
            if (r7aVar.R) {
                return;
            }
            r7aVar.R = true;
            r7aVar.x.E();
            r7aVar.y.g1(0, -r7aVar.r.getPaddingTop());
        }
    }
}
