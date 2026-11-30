// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ox1 implements at3 {
    public boolean a = false;
    public final /* synthetic */ float b;
    public final /* synthetic */ ioa c;

    public ox1(float f, ioa ioaVar) {
        this.b = f;
        this.c = ioaVar;
    }

    @Override // at3
    public final void a(hsa hsaVar, float f, float f2) {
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
