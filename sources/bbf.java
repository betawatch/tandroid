// default package

import java.io.Serializable;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class bbf {
    public static tpb a(tpb tpbVar) {
        return !(tpbVar instanceof vpb) ? tpbVar instanceof upb ? tpbVar : tpbVar instanceof Serializable ? new upb(tpbVar) : new vpb(tpbVar) : tpbVar;
    }
}
