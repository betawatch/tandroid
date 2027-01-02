// default package

import android.os.Bundle;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class mh6 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ qh6 b;
    public final /* synthetic */ bvb c;
    public final /* synthetic */ Bundle d;
    public final /* synthetic */ TLObject e;

    public /* synthetic */ mh6(qh6 qh6Var, bvb bvbVar, Bundle bundle, TLObject tLObject) {
        this.b = qh6Var;
        this.c = bvbVar;
        this.d = bundle;
        this.e = tLObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        byte b = this.a;
        TLObject tLObject = this.e;
        Bundle bundle = this.d;
        bvb bvbVar = this.c;
        qh6 qh6Var = this.b;
        switch (b) {
            case 0:
                pj6 pj6Var = qh6Var.e0;
                qh6Var.Q = false;
                qh6Var.w.invalidate();
                if (tLObject == null) {
                    if (bvbVar != null && (str = bvbVar.text) != null) {
                        if (!str.contains("PHONE_NUMBER_INVALID")) {
                            if (!bvbVar.text.contains("PHONE_CODE_EMPTY") && !bvbVar.text.contains("PHONE_CODE_INVALID")) {
                                if (!bvbVar.text.contains("PHONE_CODE_EXPIRED")) {
                                    if (!bvbVar.text.startsWith("FLOOD_WAIT")) {
                                        if (bvbVar.code != -1000) {
                                            pj6Var.P1(md6.M0(2131745599, null), md6.M0(2131751028, null) + "\n" + bvbVar.text);
                                            break;
                                        }
                                    } else {
                                        pj6Var.P1(md6.M0(2131745599, null), md6.M0(2131750605, null));
                                        break;
                                    }
                                } else {
                                    qh6Var.c(true);
                                    pj6Var.a2(0, true, null, true);
                                    pj6Var.P1(md6.M0(2131745599, null), md6.M0(2131751944, null));
                                    break;
                                }
                            } else {
                                pj6Var.P1(md6.M0(2131745599, null), md6.M0(2131748825, null));
                                break;
                            }
                        } else {
                            pj6Var.P1(md6.M0(2131745599, null), md6.M0(2131748821, null));
                            break;
                        }
                    }
                } else {
                    qh6Var.W = bundle;
                    dhd dhdVar = (dhd) tLObject;
                    qh6Var.a0 = dhdVar;
                    pj6Var.F1(bundle, dhdVar, true);
                    break;
                }
                break;
            default:
                pj6 pj6Var2 = qh6Var.e0;
                qh6Var.V = false;
                if (bvbVar == null) {
                    pj6Var2.F1(bundle, (dhd) tLObject, true);
                } else {
                    String str2 = bvbVar.text;
                    if (str2 != null) {
                        if (str2.contains("PHONE_NUMBER_INVALID")) {
                            pj6Var2.P1(md6.M0(2131745599, null), md6.M0(2131748821, null));
                        } else if (bvbVar.text.contains("PHONE_CODE_EMPTY") || bvbVar.text.contains("PHONE_CODE_INVALID")) {
                            pj6Var2.P1(md6.M0(2131745599, null), md6.M0(2131748825, null));
                        } else if (bvbVar.text.contains("PHONE_CODE_EXPIRED")) {
                            qh6Var.c(true);
                            pj6Var2.a2(0, true, null, true);
                            pj6Var2.P1(md6.M0(2131745599, null), md6.M0(2131751944, null));
                        } else if (bvbVar.text.startsWith("FLOOD_WAIT")) {
                            pj6Var2.P1(md6.M0(2131745599, null), md6.M0(2131750605, null));
                        } else if (bvbVar.code != -1000) {
                            pj6Var2.P1(md6.M0(2131745599, null), md6.M0(2131751028, null) + "\n" + bvbVar.text);
                        }
                    }
                }
                pj6Var2.O1(false, true);
                break;
        }
    }

    public /* synthetic */ mh6(qh6 qh6Var, TLObject tLObject, Bundle bundle, bvb bvbVar) {
        this.b = qh6Var;
        this.e = tLObject;
        this.d = bundle;
        this.c = bvbVar;
    }
}
