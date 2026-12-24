// default package

import java.io.Serializable;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public abstract class hef {
    public static zrb a(zrb zrbVar) {
        return !(zrbVar instanceof bsb) ? zrbVar instanceof asb ? zrbVar : zrbVar instanceof Serializable ? new asb(zrbVar) : new bsb(zrbVar) : zrbVar;
    }
}
