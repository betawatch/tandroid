// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class hk2 extends Exception {
    public hk2(String str, String str2) {
        super(str2 != null ? str2.toString() : null);
    }

    public hk2(String str) {
        this("android.credentials.ClearCredentialStateException.TYPE_UNKNOWN", str);
    }
}
