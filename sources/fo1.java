// default package

import android.text.style.URLSpan;
import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fo1 implements hfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ fo1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // hfc
    public final Object a(Object obj) {
        byte b = this.a;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                cv1 cv1Var = (cv1) obj3;
                View view = (View) obj2;
                cv1Var.l6((URLSpan) obj, false, cv1Var.v5, view instanceof ec2 ? (ec2) view : null);
                return Boolean.TRUE;
            default:
                return ej8.d((View) obj, (String) obj3, (String) obj2, null, null);
        }
    }
}
