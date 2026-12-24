// default package

import java.io.Serializable;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class eof {
    public static vzb a(vzb vzbVar) {
        return !(vzbVar instanceof xzb) ? vzbVar instanceof wzb ? vzbVar : vzbVar instanceof Serializable ? new wzb(vzbVar) : new xzb(vzbVar) : vzbVar;
    }
}
