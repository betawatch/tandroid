// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class q84 {
    public final i8f a;
    public final int[] b;

    public q84(i8f i8fVar, int... iArr) {
        if (iArr.length == 0) {
            log.e("ETSDefinition", "Empty tracks are not allowed", new IllegalArgumentException());
        }
        this.a = i8fVar;
        this.b = iArr;
    }
}
