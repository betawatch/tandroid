// default package

import android.text.style.URLSpan;
import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class np1 implements nkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ np1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // nkc
    public final Object a(Object obj) {
        byte b = this.a;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                gw1 gw1Var = (gw1) obj3;
                View view = (View) obj2;
                gw1Var.m6((URLSpan) obj, false, gw1Var.v5, view instanceof qd2 ? (qd2) view : null);
                return Boolean.TRUE;
            default:
                return wn8.d((View) obj, (String) obj3, (String) obj2, null, null);
        }
    }
}
