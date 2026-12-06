// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class v26 implements s38 {
    public final /* synthetic */ byte a;
    public final Object b;
    public final float c;

    public /* synthetic */ v26(Object obj, float f, byte b) {
        this.a = b;
        this.b = obj;
        this.c = f;
    }

    @Override // s38
    public final void O(float f) {
        byte b = this.a;
        float f2 = this.c;
        Object obj = this.b;
        switch (b) {
            case 0:
                ktb ktbVar = (ktb) obj;
                ktbVar.B0 = true;
                ktbVar.setBaseFontSize((int) (f2 * f));
                break;
            default:
                ktb ktbVar2 = (ktb) obj;
                ktbVar2.B0 = true;
                ktbVar2.setBaseFontSize((int) (f2 * f));
                break;
        }
    }

    @Override // s38
    public final float get() {
        float baseFontSize;
        float f;
        switch (this.a) {
            case 0:
                baseFontSize = ((ktb) this.b).getBaseFontSize();
                f = this.c;
                break;
            default:
                baseFontSize = ((ktb) this.b).getBaseFontSize();
                f = this.c;
                break;
        }
        return baseFontSize / f;
    }
}
