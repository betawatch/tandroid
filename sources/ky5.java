// default package

import java.util.Iterator;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class ky5 extends v8c {
    public final /* synthetic */ wu4 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ky5(Iterator it, wu4 wu4Var) {
        super(it);
        this.b = wu4Var;
    }

    @Override // v8c
    public final Object a(Object obj) {
        return this.b.apply(obj);
    }
}
