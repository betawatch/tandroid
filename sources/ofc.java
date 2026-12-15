// default package

import java.util.Set;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class ofc implements nfc {
    public final Set a;
    public final cc0 b;
    public final rfc c;

    public ofc(Set set, cc0 cc0Var, rfc rfcVar) {
        this.a = set;
        this.b = cc0Var;
        this.c = rfcVar;
    }

    public final qfc a(String str, o64 o64Var, gdc gdcVar) {
        Set set = this.a;
        if (set.contains(o64Var)) {
            return new qfc(this.b, str, o64Var, gdcVar, this.c);
        }
        throw new IllegalArgumentException(String.format("%s is not supported byt this factory. Supported encodings are: %s.", o64Var, set));
    }
}
