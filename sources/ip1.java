// default package

import android.text.style.URLSpan;
import android.view.View;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ip1 implements ric {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ip1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // ric
    public final Object a(Object obj) {
        byte b = this.a;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                cw1 cw1Var = (cw1) obj3;
                View view = (View) obj2;
                cw1Var.m6((URLSpan) obj, false, cw1Var.v5, view instanceof md2 ? (md2) view : null);
                return Boolean.TRUE;
            default:
                return im8.d((View) obj, (String) obj3, (String) obj2, null, null);
        }
    }
}
