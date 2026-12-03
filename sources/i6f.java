// default package

import java.io.Serializable;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public abstract class i6f {
    public static ilb a(ilb ilbVar) {
        return !(ilbVar instanceof klb) ? ilbVar instanceof jlb ? ilbVar : ilbVar instanceof Serializable ? new jlb(ilbVar) : new klb(ilbVar) : ilbVar;
    }
}
