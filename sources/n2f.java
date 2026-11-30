// default package

import java.io.Serializable;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class n2f {
    public static cib a(cib cibVar) {
        return !(cibVar instanceof eib) ? cibVar instanceof dib ? cibVar : cibVar instanceof Serializable ? new dib(cibVar) : new eib(cibVar) : cibVar;
    }
}
