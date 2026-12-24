// default package

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class mdc extends CancellationException {
    public final transient ndc a;

    public mdc(String str, ndc ndcVar) {
        super(str);
        this.a = ndcVar;
    }
}
