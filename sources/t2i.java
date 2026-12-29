// default package

import java.io.Serializable;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class t2i {
    public static ypb a(ypb ypbVar) {
        return !(ypbVar instanceof aqb) ? ypbVar instanceof zpb ? ypbVar : ypbVar instanceof Serializable ? new zpb(ypbVar) : new aqb(ypbVar) : ypbVar;
    }
}
