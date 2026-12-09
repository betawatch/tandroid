// default package

import java.io.Serializable;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class b9f {
    public static znb a(znb znbVar) {
        return !(znbVar instanceof bob) ? znbVar instanceof aob ? znbVar : znbVar instanceof Serializable ? new aob(znbVar) : new bob(znbVar) : znbVar;
    }
}
