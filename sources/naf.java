// default package

import java.io.Serializable;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class naf {
    public static gpb a(gpb gpbVar) {
        return !(gpbVar instanceof ipb) ? gpbVar instanceof hpb ? gpbVar : gpbVar instanceof Serializable ? new hpb(gpbVar) : new ipb(gpbVar) : gpbVar;
    }
}
