// default package

import java.io.Serializable;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class rlf {
    public static sxb a(sxb sxbVar) {
        return !(sxbVar instanceof uxb) ? sxbVar instanceof txb ? sxbVar : sxbVar instanceof Serializable ? new txb(sxbVar) : new uxb(sxbVar) : sxbVar;
    }
}
