// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class fib {
    public int a;
    public int b;

    public final int a() {
        if (this.a != 6) {
            return 0;
        }
        int i = this.b;
        if (i == 7) {
            return 1;
        }
        return i == 6 ? 2 : 0;
    }
}
