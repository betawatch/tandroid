// default package

import java.io.Serializable;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class s8f {
    public static vnb a(vnb vnbVar) {
        return !(vnbVar instanceof xnb) ? vnbVar instanceof wnb ? vnbVar : vnbVar instanceof Serializable ? new wnb(vnbVar) : new xnb(vnbVar) : vnbVar;
    }
}
