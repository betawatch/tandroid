// default package

import android.os.Bundle;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class rj6 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ vj6 b;
    public final /* synthetic */ jxb c;
    public final /* synthetic */ Bundle d;
    public final /* synthetic */ TLObject e;

    public /* synthetic */ rj6(vj6 vj6Var, jxb jxbVar, Bundle bundle, TLObject tLObject) {
        this.b = vj6Var;
        this.c = jxbVar;
        this.d = bundle;
        this.e = tLObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        byte b = this.a;
        TLObject tLObject = this.e;
        Bundle bundle = this.d;
        jxb jxbVar = this.c;
        vj6 vj6Var = this.b;
        switch (b) {
            case 0:
                tl6 tl6Var = vj6Var.e0;
                vj6Var.Q = false;
                vj6Var.w.invalidate();
                if (tLObject == null) {
                    if (jxbVar != null && (str = jxbVar.text) != null) {
                        if (!str.contains("PHONE_NUMBER_INVALID")) {
                            if (!jxbVar.text.contains("PHONE_CODE_EMPTY") && !jxbVar.text.contains("PHONE_CODE_INVALID")) {
                                if (!jxbVar.text.contains("PHONE_CODE_EXPIRED")) {
                                    if (!jxbVar.text.startsWith("FLOOD_WAIT")) {
                                        if (jxbVar.code != -1000) {
                                            tl6Var.P1(rf6.M0(2131745599, null), rf6.M0(2131751028, null) + "\n" + jxbVar.text);
                                            break;
                                        }
                                    } else {
                                        tl6Var.P1(rf6.M0(2131745599, null), rf6.M0(2131750605, null));
                                        break;
                                    }
                                } else {
                                    vj6Var.c(true);
                                    tl6Var.a2(0, true, null, true);
                                    tl6Var.P1(rf6.M0(2131745599, null), rf6.M0(2131751944, null));
                                    break;
                                }
                            } else {
                                tl6Var.P1(rf6.M0(2131745599, null), rf6.M0(2131748825, null));
                                break;
                            }
                        } else {
                            tl6Var.P1(rf6.M0(2131745599, null), rf6.M0(2131748821, null));
                            break;
                        }
                    }
                } else {
                    vj6Var.W = bundle;
                    ahd ahdVar = (ahd) tLObject;
                    vj6Var.a0 = ahdVar;
                    tl6Var.F1(bundle, ahdVar, true);
                    break;
                }
                break;
            default:
                tl6 tl6Var2 = vj6Var.e0;
                vj6Var.V = false;
                if (jxbVar == null) {
                    tl6Var2.F1(bundle, (ahd) tLObject, true);
                } else {
                    String str2 = jxbVar.text;
                    if (str2 != null) {
                        if (str2.contains("PHONE_NUMBER_INVALID")) {
                            tl6Var2.P1(rf6.M0(2131745599, null), rf6.M0(2131748821, null));
                        } else if (jxbVar.text.contains("PHONE_CODE_EMPTY") || jxbVar.text.contains("PHONE_CODE_INVALID")) {
                            tl6Var2.P1(rf6.M0(2131745599, null), rf6.M0(2131748825, null));
                        } else if (jxbVar.text.contains("PHONE_CODE_EXPIRED")) {
                            vj6Var.c(true);
                            tl6Var2.a2(0, true, null, true);
                            tl6Var2.P1(rf6.M0(2131745599, null), rf6.M0(2131751944, null));
                        } else if (jxbVar.text.startsWith("FLOOD_WAIT")) {
                            tl6Var2.P1(rf6.M0(2131745599, null), rf6.M0(2131750605, null));
                        } else if (jxbVar.code != -1000) {
                            tl6Var2.P1(rf6.M0(2131745599, null), rf6.M0(2131751028, null) + "\n" + jxbVar.text);
                        }
                    }
                }
                tl6Var2.O1(false, true);
                break;
        }
    }

    public /* synthetic */ rj6(vj6 vj6Var, TLObject tLObject, Bundle bundle, jxb jxbVar) {
        this.b = vj6Var;
        this.e = tLObject;
        this.d = bundle;
        this.c = jxbVar;
    }
}
