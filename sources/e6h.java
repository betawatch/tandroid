// default package

import java.io.Serializable;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class e6h {
    public static hyb a(hyb hybVar) {
        return !(hybVar instanceof jyb) ? hybVar instanceof iyb ? hybVar : hybVar instanceof Serializable ? new iyb(hybVar) : new jyb(hybVar) : hybVar;
    }
}
