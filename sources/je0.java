// default package

import java.util.Iterator;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class je0 extends rz2 {
    public Iterator a;
    public /* synthetic */ Object b;
    public int c;

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.c |= TLObject.FLAG_31;
        return m3e.b(null, this);
    }
}
