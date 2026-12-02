// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final class l25 {
    public static final l25 b = new l25(-1);
    public final int a;

    public l25(int i) {
        if (i == -1 || i > 0) {
            this.a = i;
        } else {
            of6.i("height must be positive or -1");
            throw null;
        }
    }
}
