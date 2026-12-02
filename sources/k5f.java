// default package

import java.io.Serializable;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public abstract class k5f {
    public static pkb a(pkb pkbVar) {
        return !(pkbVar instanceof rkb) ? pkbVar instanceof qkb ? pkbVar : pkbVar instanceof Serializable ? new qkb(pkbVar) : new rkb(pkbVar) : pkbVar;
    }
}
