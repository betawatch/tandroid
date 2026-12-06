// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class sf2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jg2 b;

    public /* synthetic */ sf2(jg2 jg2Var, byte b) {
        this.a = b;
        this.b = jg2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jg2 jg2Var = this.b;
        switch (b) {
            case 0:
                jg2Var.m1.f();
                break;
            case 1:
                jg2Var.z0(true);
                break;
            case 2:
                gw1 gw1Var = jg2Var.q1;
                e e0 = l9b.e0(gw1Var.getMessagesController().M0(Long.valueOf(-gw1Var.a())), true);
                eh0 eh0Var = new eh0();
                eh0Var.a = true;
                e0.setResourceProvider(gw1Var.getResourceProvider());
                eh0Var.c = new uc((byte) 23);
                eh0Var.d = new sf2(jg2Var, (byte) 3);
                eh0Var.b = new sf2(jg2Var, (byte) 4);
                eh0Var.e = true;
                jg2Var.M1 = e0;
                gw1Var.showAsSheet(e0, eh0Var);
                break;
            case 3:
                jg2Var.D0();
                break;
            case 4:
                jg2Var.M1 = null;
                break;
            case 5:
                jg2Var.D0();
                break;
            case 6:
                jg2Var.M1 = null;
                break;
            default:
                jg2Var.J1.c(jg2Var.v1);
                break;
        }
    }
}
