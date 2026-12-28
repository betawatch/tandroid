// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class di7 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t81 b;

    public /* synthetic */ di7(t81 t81Var, byte b) {
        this.a = b;
        this.b = t81Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        int i;
        int i2;
        byte b = this.a;
        boolean z = true;
        String str = "";
        t81 t81Var = this.b;
        switch (b) {
            case 0:
                if (!(tLObject instanceof m8d)) {
                    if (!(tLObject instanceof l8d)) {
                        if (tL_error != null) {
                            str = tL_error.code + " " + tL_error.text;
                        }
                        tg4.d("getting appconfig error ".concat(str));
                        Boolean bool = Boolean.FALSE;
                        if (tL_error != null && ((i = tL_error.code) == -2000 || i == -2001)) {
                            z = false;
                        }
                        t81Var.a(bool, null, 0L, Boolean.valueOf(z));
                        break;
                    } else {
                        t81Var.a(Boolean.FALSE, (l8d) tLObject, Long.valueOf(r11.hash), Boolean.TRUE);
                        break;
                    }
                } else {
                    Boolean bool2 = Boolean.TRUE;
                    t81Var.a(bool2, null, 0L, bool2);
                    break;
                }
                break;
            case 1:
                if (!(tLObject instanceof ead)) {
                    if (!(tLObject instanceof dad)) {
                        if (tL_error != null) {
                            str = tL_error.code + " " + tL_error.text;
                        }
                        tg4.d("getting available effects error ".concat(str));
                        Boolean bool3 = Boolean.FALSE;
                        if (tL_error != null && ((i2 = tL_error.code) == -2000 || i2 == -2001)) {
                            z = false;
                        }
                        t81Var.a(bool3, null, 0L, Boolean.valueOf(z));
                        break;
                    } else {
                        t81Var.a(Boolean.FALSE, (dad) tLObject, Long.valueOf(r11.hash), Boolean.TRUE);
                        break;
                    }
                } else {
                    Boolean bool4 = Boolean.TRUE;
                    t81Var.a(bool4, null, 0L, bool4);
                    break;
                }
                break;
            case 2:
                if (!(tLObject instanceof pbd)) {
                    boolean z2 = tLObject instanceof obd;
                    Boolean bool5 = Boolean.FALSE;
                    if (!z2) {
                        t81Var.a(bool5, null, 0L, Boolean.TRUE);
                        break;
                    } else {
                        t81Var.a(bool5, (obd) tLObject, Long.valueOf(r11.hash), Boolean.TRUE);
                        break;
                    }
                } else {
                    Boolean bool6 = Boolean.TRUE;
                    t81Var.a(bool6, null, 0L, bool6);
                    break;
                }
            default:
                if (!(tLObject instanceof kzb)) {
                    boolean z3 = tLObject instanceof jzb;
                    Boolean bool7 = Boolean.FALSE;
                    if (!z3) {
                        t81Var.a(bool7, null, 0L, Boolean.TRUE);
                        break;
                    } else {
                        jzb jzbVar = (jzb) tLObject;
                        t81Var.a(bool7, jzbVar, Long.valueOf(jzbVar.hash), Boolean.TRUE);
                        break;
                    }
                } else {
                    Boolean bool8 = Boolean.TRUE;
                    t81Var.a(bool8, null, 0L, bool8);
                    break;
                }
        }
    }
}
