// default package

import java.io.Serializable;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class q7h {
    public static ozb a(ozb ozbVar) {
        return !(ozbVar instanceof qzb) ? ozbVar instanceof pzb ? ozbVar : ozbVar instanceof Serializable ? new pzb(ozbVar) : new qzb(ozbVar) : ozbVar;
    }
}
