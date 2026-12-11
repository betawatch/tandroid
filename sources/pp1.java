// default package

import android.text.style.URLSpan;
import android.view.View;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class pp1 implements ykc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ pp1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // ykc
    public final Object a(Object obj) {
        byte b = this.a;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                hw1 hw1Var = (hw1) obj3;
                View view = (View) obj2;
                hw1Var.n6((URLSpan) obj, false, hw1Var.v5, view instanceof td2 ? (td2) view : null);
                return Boolean.TRUE;
            default:
                return to8.d((View) obj, (String) obj3, (String) obj2, null, null);
        }
    }
}
