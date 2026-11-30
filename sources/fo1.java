// default package

import android.text.style.URLSpan;
import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fo1 implements ogc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ fo1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // ogc
    public final Object a(Object obj) {
        byte b = this.a;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                cv1 cv1Var = (cv1) obj3;
                View view = (View) obj2;
                cv1Var.l6((URLSpan) obj, false, cv1Var.v5, view instanceof fc2 ? (fc2) view : null);
                return Boolean.TRUE;
            default:
                return nk8.d((View) obj, (String) obj3, (String) obj2, null, null);
        }
    }
}
