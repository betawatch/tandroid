// default package

import java.io.Serializable;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public abstract class gef {
    public static zrb a(zrb zrbVar) {
        return !(zrbVar instanceof bsb) ? zrbVar instanceof asb ? zrbVar : zrbVar instanceof Serializable ? new asb(zrbVar) : new bsb(zrbVar) : zrbVar;
    }
}
