// default package

import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class rra implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dsa b;

    public /* synthetic */ rra(dsa dsaVar, byte b) {
        this.a = b;
        this.b = dsaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        bsa bsaVar;
        byte b = this.a;
        dsa dsaVar = this.b;
        switch (b) {
            case 0:
                if (dsaVar.T.getAlpha() >= 1.0f) {
                    dsaVar.k0.run();
                    break;
                }
                break;
            case 1:
                if (dsaVar.T.getAlpha() >= 1.0f) {
                    dsaVar.k0.run();
                    break;
                }
                break;
            case 2:
                dsaVar.c((tra) view);
                break;
            case 3:
                dsaVar.c((tra) view);
                break;
            default:
                bsa bsaVar2 = (bsa) view;
                if (!bsaVar2.n) {
                    cwc cwcVar = bsaVar2.r;
                    if (cwcVar == null) {
                        cwcVar = null;
                    }
                    boolean z = true;
                    if (cwcVar != null && !bsaVar2.s) {
                        bsaVar2.a(null, true);
                        dsaVar.e(true);
                        break;
                    } else {
                        int i = 0;
                        while (true) {
                            bsa[] bsaVarArr = dsaVar.n;
                            if (i < bsaVarArr.length && (bsaVar = bsaVarArr[i]) != view) {
                                if (bsaVar != null) {
                                    cwc cwcVar2 = bsaVar.r;
                                    if (cwcVar2 == null) {
                                        cwcVar2 = null;
                                    }
                                    if (cwcVar2 != null) {
                                        z = false;
                                    }
                                }
                                i++;
                            }
                        }
                        dsaVar.j0.a(new qe9(dsaVar, bsaVar2, (byte) 17), Boolean.valueOf(z));
                        break;
                    }
                } else {
                    Runnable runnable = dsaVar.l0;
                    if (runnable != null) {
                        runnable.run();
                        break;
                    }
                }
                break;
        }
    }
}
