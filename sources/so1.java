// default package

import android.text.style.URLSpan;
import android.view.View;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class so1 implements thc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ so1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // thc
    public final Object a(Object obj) {
        byte b = this.a;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                ov1 ov1Var = (ov1) obj3;
                View view = (View) obj2;
                ov1Var.l6((URLSpan) obj, false, ov1Var.v5, view instanceof yc2 ? (yc2) view : null);
                return Boolean.TRUE;
            default:
                return rl8.d((View) obj, (String) obj3, (String) obj2, null, null);
        }
    }
}
