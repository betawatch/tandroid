// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class ij7 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u81 b;

    public /* synthetic */ ij7(u81 u81Var, byte b) {
        this.a = b;
        this.b = u81Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        int i;
        int i2;
        byte b = this.a;
        boolean z = true;
        String str = "";
        u81 u81Var = this.b;
        switch (b) {
            case 0:
                if (!(tLObject instanceof gbd)) {
                    if (!(tLObject instanceof fbd)) {
                        if (tL_error != null) {
                            str = tL_error.code + " " + tL_error.text;
                        }
                        ug4.d("getting appconfig error ".concat(str));
                        Boolean bool = Boolean.FALSE;
                        if (tL_error != null && ((i = tL_error.code) == -2000 || i == -2001)) {
                            z = false;
                        }
                        u81Var.a(bool, null, 0L, Boolean.valueOf(z));
                        break;
                    } else {
                        u81Var.a(Boolean.FALSE, (fbd) tLObject, Long.valueOf(r11.hash), Boolean.TRUE);
                        break;
                    }
                } else {
                    Boolean bool2 = Boolean.TRUE;
                    u81Var.a(bool2, null, 0L, bool2);
                    break;
                }
                break;
            case 1:
                if (!(tLObject instanceof ycd)) {
                    if (!(tLObject instanceof xcd)) {
                        if (tL_error != null) {
                            str = tL_error.code + " " + tL_error.text;
                        }
                        ug4.d("getting available effects error ".concat(str));
                        Boolean bool3 = Boolean.FALSE;
                        if (tL_error != null && ((i2 = tL_error.code) == -2000 || i2 == -2001)) {
                            z = false;
                        }
                        u81Var.a(bool3, null, 0L, Boolean.valueOf(z));
                        break;
                    } else {
                        u81Var.a(Boolean.FALSE, (xcd) tLObject, Long.valueOf(r11.hash), Boolean.TRUE);
                        break;
                    }
                } else {
                    Boolean bool4 = Boolean.TRUE;
                    u81Var.a(bool4, null, 0L, bool4);
                    break;
                }
                break;
            case 2:
                if (!(tLObject instanceof jed)) {
                    boolean z2 = tLObject instanceof ied;
                    Boolean bool5 = Boolean.FALSE;
                    if (!z2) {
                        u81Var.a(bool5, null, 0L, Boolean.TRUE);
                        break;
                    } else {
                        u81Var.a(bool5, (ied) tLObject, Long.valueOf(r11.hash), Boolean.TRUE);
                        break;
                    }
                } else {
                    Boolean bool6 = Boolean.TRUE;
                    u81Var.a(bool6, null, 0L, bool6);
                    break;
                }
            default:
                if (!(tLObject instanceof b2c)) {
                    boolean z3 = tLObject instanceof a2c;
                    Boolean bool7 = Boolean.FALSE;
                    if (!z3) {
                        u81Var.a(bool7, null, 0L, Boolean.TRUE);
                        break;
                    } else {
                        a2c a2cVar = (a2c) tLObject;
                        u81Var.a(bool7, a2cVar, Long.valueOf(a2cVar.hash), Boolean.TRUE);
                        break;
                    }
                } else {
                    Boolean bool8 = Boolean.TRUE;
                    u81Var.a(bool8, null, 0L, bool8);
                    break;
                }
        }
    }
}
