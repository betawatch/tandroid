// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class co1 implements rjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wu1 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ zv0 d;

    public /* synthetic */ co1(byte b, zv0 zv0Var, wu1 wu1Var, String str) {
        this.a = b;
        this.b = wu1Var;
        this.c = str;
        this.d = zv0Var;
    }

    @Override // rjf
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        zv0 zv0Var = this.d;
        String str = this.c;
        wu1 wu1Var = this.b;
        Boolean bool = (Boolean) obj;
        Boolean bool2 = (Boolean) obj2;
        wu1Var.getClass();
        switch (b) {
            case 0:
                if (bool.booleanValue()) {
                    if (bool2.booleanValue()) {
                        wu1Var.getMessagesController().m(str, false);
                    }
                    zv0Var.run();
                    wu1Var.getParentActivity();
                    j4h.p(str);
                    break;
                }
                break;
            default:
                if (bool.booleanValue()) {
                    if (bool2.booleanValue()) {
                        wu1Var.getMessagesController().m(str, true);
                    }
                    zv0Var.run();
                    j4h.o(wu1Var.getParentActivity(), str, false, null);
                    break;
                }
                break;
        }
    }
}
