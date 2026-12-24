// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class gd1 implements cqc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ onb b;

    public /* synthetic */ gd1(onb onbVar, byte b) {
        this.a = b;
        this.b = onbVar;
    }

    @Override // cqc
    public final void a(Object obj) {
        byte b = this.a;
        onb onbVar = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                onbVar.setPeriod(num.intValue());
                cqc cqcVar = onbVar.B1;
                if (cqcVar != null) {
                    cqcVar.a(num);
                    break;
                }
                break;
            default:
                cqc cqcVar2 = onbVar.C1;
                if (cqcVar2 != null) {
                    cqcVar2.a(num);
                    break;
                }
                break;
        }
    }
}
