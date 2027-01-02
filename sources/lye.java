// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class lye {
    public final int a;
    public final int b;
    public final int c;
    public final float d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public float i;
    public clf j;
    public final /* synthetic */ nye k;

    public lye(nye nyeVar, int i, int i2, int i3) {
        this.k = nyeVar;
        this.i = nyeVar.d;
        this.a = i;
        this.b = i2;
        this.c = i3;
        int i4 = i - 1;
        this.d = i4;
        int max = Math.max(0, Math.min(i4, nyeVar.b.b));
        this.e = max;
        int i5 = i - max;
        this.h = i5;
        this.f = i2 >> i5;
        this.g = i3 >> i5;
    }

    public final float a() {
        return (-(this.b - (this.f << this.h))) * this.k.d;
    }

    public final float b() {
        return (-(this.c - (this.g << this.h))) * this.k.d;
    }

    public final float c(int i) {
        return (this.k.d * (1 << this.h)) / i;
    }
}
