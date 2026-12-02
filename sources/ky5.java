// default package

import java.util.Iterator;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
