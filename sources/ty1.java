// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ty1 implements av3 {
    public boolean a = false;
    public final /* synthetic */ float b;
    public final /* synthetic */ bua c;

    public ty1(float f, bua buaVar) {
        this.b = f;
        this.c = buaVar;
    }

    @Override // av3
    public final void a(zxa zxaVar, float f, float f2) {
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
