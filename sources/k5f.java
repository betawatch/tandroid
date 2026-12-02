// default package

import java.io.Serializable;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public abstract class k5f {
    public static pkb a(pkb pkbVar) {
        return !(pkbVar instanceof rkb) ? pkbVar instanceof qkb ? pkbVar : pkbVar instanceof Serializable ? new qkb(pkbVar) : new rkb(pkbVar) : pkbVar;
    }
}
