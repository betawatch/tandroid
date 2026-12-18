// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class qcb {
    public final float a;
    public final y2c b;
    public final y2c c;

    public qcb(float f, String str, CharSequence charSequence) {
        this.b = new y2c(str, 12.0f, null);
        this.c = new y2c(charSequence, 12.0f, cm.o());
        this.a = (a() / 2.0f) + f;
    }

    public final float a() {
        return Math.max(this.b.h(), this.c.h());
    }
}
