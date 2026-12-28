// default package

import java.io.Serializable;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class czh {
    public static qnb a(qnb qnbVar) {
        return !(qnbVar instanceof snb) ? qnbVar instanceof rnb ? qnbVar : qnbVar instanceof Serializable ? new rnb(qnbVar) : new snb(qnbVar) : qnbVar;
    }
}
