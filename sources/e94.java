// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class e94 {
    public final r7c a;
    public final int[] b;

    public e94(r7c r7cVar, int... iArr) {
        if (iArr.length == 0) {
            bmd.d("ETSDefinition", "Empty tracks are not allowed", new IllegalArgumentException());
        }
        this.a = r7cVar;
        this.b = iArr;
    }
}
