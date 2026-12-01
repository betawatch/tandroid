// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ia8 implements phc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ra8 b;
    public final /* synthetic */ va8 c;

    public /* synthetic */ ia8(ra8 ra8Var, va8 va8Var, byte b) {
        this.a = b;
        this.b = ra8Var;
        this.c = va8Var;
    }

    @Override // phc
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.a;
        va8 va8Var = this.c;
        ra8 ra8Var = this.b;
        switch (b) {
            case 0:
                Long l = (Long) obj;
                Runnable runnable = (Runnable) obj2;
                Boolean bool = (Boolean) obj3;
                long currentTimeMillis = System.currentTimeMillis();
                xa8 xa8Var = ra8Var.x;
                m30 m30Var = xa8Var.C2;
                mhb mhbVar = (mhb) m30Var.c;
                if (mhbVar != null) {
                    mhbVar.firstFrameRendered = false;
                    m30Var.a = false;
                    mhbVar.setOnReadyListener(new i98(runnable, currentTimeMillis, (byte) 1));
                    ((ehb) xa8Var.G1).g(false);
                    u69 u69Var = xa8Var.p0;
                    if (u69Var != null) {
                        u69Var.setAnimation(va8Var.u);
                    }
                    if (xa8Var.H2 > 0 && l.longValue() > xa8Var.H2 - 1400) {
                        l = 0L;
                    }
                    xa8Var.O0(l.longValue(), true);
                    xa8Var.J3 = false;
                    gl.e3(runnable, 400L);
                    if (bool.booleanValue()) {
                        xa8Var.c1(false);
                        break;
                    }
                } else {
                    ((ehb) xa8Var.G1).g(false);
                    xa8Var.setActive(true);
                    xa8Var.J3 = false;
                    xa8Var.Y0 = new gu2(runnable, (byte) 6);
                    if (bool.booleanValue()) {
                        xa8Var.c1(false);
                    }
                    gl.e3(runnable, 400L);
                    break;
                }
                break;
            default:
                Long l2 = (Long) obj;
                Runnable runnable2 = (Runnable) obj2;
                Boolean bool2 = (Boolean) obj3;
                long currentTimeMillis2 = System.currentTimeMillis();
                xa8 xa8Var2 = ra8Var.x;
                m30 m30Var2 = xa8Var2.C2;
                mhb mhbVar2 = (mhb) m30Var2.c;
                if (mhbVar2 != null) {
                    mhbVar2.firstFrameRendered = false;
                    m30Var2.a = false;
                    mhbVar2.setOnReadyListener(new i98(runnable2, currentTimeMillis2, (byte) 2));
                    ((ehb) xa8Var2.G1).g(false);
                    u69 u69Var2 = xa8Var2.p0;
                    if (u69Var2 != null) {
                        u69Var2.setAnimation(va8Var.u);
                    }
                    if (xa8Var2.H2 > 0 && l2.longValue() > xa8Var2.H2 - 1400) {
                        l2 = 0L;
                    }
                    xa8Var2.O0(l2.longValue(), true);
                    xa8Var2.J3 = false;
                    gl.e3(runnable2, 400L);
                    if (bool2.booleanValue()) {
                        xa8Var2.c1(false);
                        break;
                    }
                } else {
                    ((ehb) xa8Var2.G1).g(false);
                    xa8Var2.setActive(true);
                    xa8Var2.J3 = false;
                    xa8Var2.Y0 = new gu2(runnable2, (byte) 7);
                    if (bool2.booleanValue()) {
                        xa8Var2.c1(false);
                    }
                    gl.e3(runnable2, 400L);
                    break;
                }
                break;
        }
    }
}
