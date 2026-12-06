// default package

import java.io.Serializable;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class g8f {
    public static dnb a(dnb dnbVar) {
        return !(dnbVar instanceof fnb) ? dnbVar instanceof enb ? dnbVar : dnbVar instanceof Serializable ? new enb(dnbVar) : new fnb(dnbVar) : dnbVar;
    }
}
