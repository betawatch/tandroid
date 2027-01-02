// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class nc7 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c81 b;

    public /* synthetic */ nc7(c81 c81Var, byte b) {
        this.a = b;
        this.b = c81Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, bvb bvbVar) {
        int i;
        int i2;
        byte b = this.a;
        boolean z = true;
        String str = "";
        c81 c81Var = this.b;
        switch (b) {
            case 0:
                if (!(tLObject instanceof njd)) {
                    if (!(tLObject instanceof mjd)) {
                        if (bvbVar != null) {
                            str = bvbVar.code + " " + bvbVar.text;
                        }
                        xc4.d("getting appconfig error ".concat(str));
                        Boolean bool = Boolean.FALSE;
                        if (bvbVar != null && ((i = bvbVar.code) == -2000 || i == -2001)) {
                            z = false;
                        }
                        c81Var.a(bool, null, 0L, Boolean.valueOf(z));
                        break;
                    } else {
                        c81Var.a(Boolean.FALSE, (mjd) tLObject, Long.valueOf(r11.hash), Boolean.TRUE);
                        break;
                    }
                } else {
                    Boolean bool2 = Boolean.TRUE;
                    c81Var.a(bool2, null, 0L, bool2);
                    break;
                }
                break;
            case 1:
                if (!(tLObject instanceof ild)) {
                    if (!(tLObject instanceof hld)) {
                        if (bvbVar != null) {
                            str = bvbVar.code + " " + bvbVar.text;
                        }
                        xc4.d("getting available effects error ".concat(str));
                        Boolean bool3 = Boolean.FALSE;
                        if (bvbVar != null && ((i2 = bvbVar.code) == -2000 || i2 == -2001)) {
                            z = false;
                        }
                        c81Var.a(bool3, null, 0L, Boolean.valueOf(z));
                        break;
                    } else {
                        c81Var.a(Boolean.FALSE, (hld) tLObject, Long.valueOf(r11.hash), Boolean.TRUE);
                        break;
                    }
                } else {
                    Boolean bool4 = Boolean.TRUE;
                    c81Var.a(bool4, null, 0L, bool4);
                    break;
                }
                break;
            case 2:
                if (!(tLObject instanceof vmd)) {
                    boolean z2 = tLObject instanceof umd;
                    Boolean bool5 = Boolean.FALSE;
                    if (!z2) {
                        c81Var.a(bool5, null, 0L, Boolean.TRUE);
                        break;
                    } else {
                        c81Var.a(bool5, (umd) tLObject, Long.valueOf(r11.hash), Boolean.TRUE);
                        break;
                    }
                } else {
                    Boolean bool6 = Boolean.TRUE;
                    c81Var.a(bool6, null, 0L, bool6);
                    break;
                }
            default:
                if (!(tLObject instanceof wtb)) {
                    boolean z3 = tLObject instanceof vtb;
                    Boolean bool7 = Boolean.FALSE;
                    if (!z3) {
                        c81Var.a(bool7, null, 0L, Boolean.TRUE);
                        break;
                    } else {
                        vtb vtbVar = (vtb) tLObject;
                        c81Var.a(bool7, vtbVar, Long.valueOf(vtbVar.hash), Boolean.TRUE);
                        break;
                    }
                } else {
                    Boolean bool8 = Boolean.TRUE;
                    c81Var.a(bool8, null, 0L, bool8);
                    break;
                }
        }
    }
}
