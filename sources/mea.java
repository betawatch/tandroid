// default package

import org.telegram.ui.SessionsActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class mea implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c27 b;

    public /* synthetic */ mea(c27 c27Var, byte b) {
        this.a = b;
        this.b = c27Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        byte b = this.a;
        c27 c27Var = this.b;
        switch (b) {
            case 0:
                String str2 = ((jxb) c27Var.c).text;
                if (str2 == null || !str2.equals("AUTH_TOKEN_EXCEPTION")) {
                    str = rf6.M0(2131751028, null) + "\n" + ((jxb) c27Var.c).text;
                } else {
                    str = rf6.M0(2131754704, null);
                }
                sk.r0((SessionsActivity) c27Var.d, rf6.M0(2131753848, null), str, null);
                break;
            default:
                sk.r0((SessionsActivity) c27Var.d, rf6.M0(2131753848, null), rf6.M0(2131751028, null), null);
                break;
        }
    }
}
