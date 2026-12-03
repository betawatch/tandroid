// default package

import android.text.style.URLSpan;
import android.view.View;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class fp1 implements ric {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ fp1(Object obj, Object obj2, byte b) {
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
                bw1 bw1Var = (bw1) obj3;
                View view = (View) obj2;
                bw1Var.m6((URLSpan) obj, false, bw1Var.v5, view instanceof ld2 ? (ld2) view : null);
                return Boolean.TRUE;
            default:
                return im8.d((View) obj, (String) obj3, (String) obj2, null, null);
        }
    }
}
