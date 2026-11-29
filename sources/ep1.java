// default package

import android.text.style.URLSpan;
import android.view.View;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ep1 implements sfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ep1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // sfc
    public final Object a(Object obj) {
        byte b = this.a;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                zv1 zv1Var = (zv1) obj3;
                View view = (View) obj2;
                zv1Var.m6((URLSpan) obj, false, zv1Var.v5, view instanceof bd2 ? (bd2) view : null);
                return Boolean.TRUE;
            default:
                return oj8.d((View) obj, (String) obj3, (String) obj2, null, null);
        }
    }
}
