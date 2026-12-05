// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class ge3 implements vmb {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ge3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // vmb
    public final Object get() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                try {
                    return (c47) ((Class) obj).getConstructor(null).newInstance(null);
                } catch (Exception e) {
                    rla.l(e);
                    return null;
                }
            case 1:
                return (de3) obj;
            case 2:
                return (lf3) obj;
            case 3:
                return (ne3) obj;
            default:
                return (gy9) obj;
        }
    }
}
