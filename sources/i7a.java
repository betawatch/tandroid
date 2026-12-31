// default package

import android.content.Context;
import android.text.TextUtils;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class i7a extends d0a {
    public s2a f;
    public final /* synthetic */ u7a h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i7a(u7a u7aVar, Context context, j63 j63Var) {
        super(context, 13.0f, j63Var);
        this.h = u7aVar;
    }

    @Override // d0a
    public final void a(String str) {
        s2a s2aVar = this.f;
        if (s2aVar != null) {
            pm.r(s2aVar);
        }
        this.f = new s2a(this, str, (byte) 4);
        boolean isEmpty = TextUtils.isEmpty(str);
        s2a s2aVar2 = this.f;
        if (isEmpty) {
            s2aVar2.run();
        } else {
            pm.i3(s2aVar2, 300L);
        }
        if (this.f != null) {
            u7a u7aVar = this.h;
            if (u7aVar.U) {
                return;
            }
            u7aVar.U = true;
            u7aVar.x.j0();
            u7aVar.y.g1(0, -u7aVar.r.getPaddingTop());
        }
    }
}
