// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class id3 implements nib {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ id3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // nib
    public final Object get() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                try {
                    return (j37) ((Class) obj).getConstructor(null).newInstance(null);
                } catch (Exception e) {
                    qba.p(e);
                    return null;
                }
            case 1:
                return (fd3) obj;
            case 2:
                return (kd3) obj;
            case 3:
                return (qe3) obj;
            case 4:
                return (qd3) obj;
            default:
                return (ff9) obj;
        }
    }
}
