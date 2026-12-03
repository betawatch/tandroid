// default package

import java.io.Serializable;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public abstract class i6f {
    public static ilb a(ilb ilbVar) {
        return !(ilbVar instanceof klb) ? ilbVar instanceof jlb ? ilbVar : ilbVar instanceof Serializable ? new jlb(ilbVar) : new klb(ilbVar) : ilbVar;
    }
}
