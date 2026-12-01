// default package

import android.text.style.URLSpan;
import android.view.View;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class so1 implements whc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ so1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // whc
    public final Object a(Object obj) {
        byte b = this.a;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                ov1 ov1Var = (ov1) obj3;
                View view = (View) obj2;
                ov1Var.m6((URLSpan) obj, false, ov1Var.v5, view instanceof yc2 ? (yc2) view : null);
                return Boolean.TRUE;
            default:
                return sl8.d((View) obj, (String) obj3, (String) obj2, null, null);
        }
    }
}
