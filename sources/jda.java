// default package

import android.content.Context;
import android.text.TextUtils;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class jda extends b6a {
    public t8a f;
    public final /* synthetic */ wda h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jda(wda wdaVar, Context context, y73 y73Var) {
        super(context, 13.0f, y73Var);
        this.h = wdaVar;
    }

    @Override // b6a
    public final void a(String str) {
        t8a t8aVar = this.f;
        if (t8aVar != null) {
            nm.r(t8aVar);
        }
        this.f = new t8a((Object) this, (Object) str, (byte) 4);
        boolean isEmpty = TextUtils.isEmpty(str);
        t8a t8aVar2 = this.f;
        if (isEmpty) {
            t8aVar2.run();
        } else {
            nm.i3(t8aVar2, 300L);
        }
        if (this.f != null) {
            wda wdaVar = this.h;
            if (wdaVar.U) {
                return;
            }
            wdaVar.U = true;
            wdaVar.x.E();
            wdaVar.y.g1(0, -wdaVar.r.getPaddingTop());
        }
    }
}
