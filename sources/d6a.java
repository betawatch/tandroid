// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class d6a {
    public int e;
    public final float[] a = new float[4];
    public final c6a[] b = {new c6a(), new c6a()};
    public final int[] c = new int[3];
    public final float[] d = new float[3];
    public final float[] f = new float[4];
    public final float[] g = new float[4];
    public final float[] h = new float[1];
    public final float[] i = new float[2];
    public final float[] j = new float[3];
    public final float[] k = new float[3];
    public final float[] l = new float[3];

    public final void a(float f, int i) {
        int i2;
        if (f > 0.0f) {
            c6a c6aVar = this.b[i];
            if (c6aVar.g <= 0.0f || c6aVar.c <= c6aVar.a || c6aVar.d <= c6aVar.b || (i2 = this.e) >= 3) {
                return;
            }
            this.c[i2] = i;
            this.d[i2] = Math.min(1.0f, f);
            this.e++;
        }
    }
}
