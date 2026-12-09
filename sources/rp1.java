// default package

import android.text.style.URLSpan;
import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rp1 implements hlc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ rp1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // hlc
    public final Object a(Object obj) {
        byte b = this.a;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                kw1 kw1Var = (kw1) obj3;
                View view = (View) obj2;
                kw1Var.m6((URLSpan) obj, false, kw1Var.v5, view instanceof vd2 ? (vd2) view : null);
                return Boolean.TRUE;
            default:
                return dp8.d((View) obj, (String) obj3, (String) obj2, null, null);
        }
    }
}
