// default package

import java.io.Serializable;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public abstract class k5f {
    public static pkb a(pkb pkbVar) {
        return !(pkbVar instanceof rkb) ? pkbVar instanceof qkb ? pkbVar : pkbVar instanceof Serializable ? new qkb(pkbVar) : new rkb(pkbVar) : pkbVar;
    }
}
