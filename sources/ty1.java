// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class ty1 implements rv3 {
    public boolean a = false;
    public final /* synthetic */ float b;
    public final /* synthetic */ nva c;

    public ty1(float f, nva nvaVar) {
        this.b = f;
        this.c = nvaVar;
    }

    @Override // rv3
    public final void a(nza nzaVar, float f, float f2) {
        if (this.a || f < this.b) {
            return;
        }
        this.a = true;
        try {
            this.c.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
    }
}
