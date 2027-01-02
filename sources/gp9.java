// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class gp9 {
    public int e;
    public final float[] a = new float[4];
    public final fp9[] b = {new fp9(), new fp9()};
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
            fp9 fp9Var = this.b[i];
            if (fp9Var.g <= 0.0f || fp9Var.c <= fp9Var.a || fp9Var.d <= fp9Var.b || (i2 = this.e) >= 3) {
                return;
            }
            this.c[i2] = i;
            this.d[i2] = Math.min(1.0f, f);
            this.e++;
        }
    }
}
