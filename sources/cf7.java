// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class cf7 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i81 b;

    public /* synthetic */ cf7(i81 i81Var, byte b) {
        this.a = b;
        this.b = i81Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, jxb jxbVar) {
        int i;
        int i2;
        byte b = this.a;
        boolean z = true;
        String str = "";
        i81 i81Var = this.b;
        switch (b) {
            case 0:
                if (!(tLObject instanceof jjd)) {
                    if (!(tLObject instanceof ijd)) {
                        if (jxbVar != null) {
                            str = jxbVar.code + " " + jxbVar.text;
                        }
                        qe4.d("getting appconfig error ".concat(str));
                        Boolean bool = Boolean.FALSE;
                        if (jxbVar != null && ((i = jxbVar.code) == -2000 || i == -2001)) {
                            z = false;
                        }
                        i81Var.a(bool, null, 0L, Boolean.valueOf(z));
                        break;
                    } else {
                        i81Var.a(Boolean.FALSE, (ijd) tLObject, Long.valueOf(r11.hash), Boolean.TRUE);
                        break;
                    }
                } else {
                    Boolean bool2 = Boolean.TRUE;
                    i81Var.a(bool2, null, 0L, bool2);
                    break;
                }
                break;
            case 1:
                if (!(tLObject instanceof eld)) {
                    if (!(tLObject instanceof dld)) {
                        if (jxbVar != null) {
                            str = jxbVar.code + " " + jxbVar.text;
                        }
                        qe4.d("getting available effects error ".concat(str));
                        Boolean bool3 = Boolean.FALSE;
                        if (jxbVar != null && ((i2 = jxbVar.code) == -2000 || i2 == -2001)) {
                            z = false;
                        }
                        i81Var.a(bool3, null, 0L, Boolean.valueOf(z));
                        break;
                    } else {
                        i81Var.a(Boolean.FALSE, (dld) tLObject, Long.valueOf(r11.hash), Boolean.TRUE);
                        break;
                    }
                } else {
                    Boolean bool4 = Boolean.TRUE;
                    i81Var.a(bool4, null, 0L, bool4);
                    break;
                }
                break;
            case 2:
                if (!(tLObject instanceof qmd)) {
                    boolean z2 = tLObject instanceof pmd;
                    Boolean bool5 = Boolean.FALSE;
                    if (!z2) {
                        i81Var.a(bool5, null, 0L, Boolean.TRUE);
                        break;
                    } else {
                        i81Var.a(bool5, (pmd) tLObject, Long.valueOf(r11.hash), Boolean.TRUE);
                        break;
                    }
                } else {
                    Boolean bool6 = Boolean.TRUE;
                    i81Var.a(bool6, null, 0L, bool6);
                    break;
                }
            default:
                if (!(tLObject instanceof qwb)) {
                    boolean z3 = tLObject instanceof pwb;
                    Boolean bool7 = Boolean.FALSE;
                    if (!z3) {
                        i81Var.a(bool7, null, 0L, Boolean.TRUE);
                        break;
                    } else {
                        pwb pwbVar = (pwb) tLObject;
                        i81Var.a(bool7, pwbVar, Long.valueOf(pwbVar.hash), Boolean.TRUE);
                        break;
                    }
                } else {
                    Boolean bool8 = Boolean.TRUE;
                    i81Var.a(bool8, null, 0L, bool8);
                    break;
                }
        }
    }
}
