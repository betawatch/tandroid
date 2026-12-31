// default package

import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class owa implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ axa b;

    public /* synthetic */ owa(axa axaVar, byte b) {
        this.a = b;
        this.b = axaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ywa ywaVar;
        byte b = this.a;
        axa axaVar = this.b;
        switch (b) {
            case 0:
                if (axaVar.T.getAlpha() >= 1.0f) {
                    axaVar.k0.run();
                    break;
                }
                break;
            case 1:
                if (axaVar.T.getAlpha() >= 1.0f) {
                    axaVar.k0.run();
                    break;
                }
                break;
            case 2:
                axaVar.c((qwa) view);
                break;
            case 3:
                axaVar.c((qwa) view);
                break;
            default:
                ywa ywaVar2 = (ywa) view;
                if (!ywaVar2.n) {
                    fwc fwcVar = ywaVar2.r;
                    if (fwcVar == null) {
                        fwcVar = null;
                    }
                    boolean z = true;
                    if (fwcVar != null && !ywaVar2.s) {
                        ywaVar2.a(null, true);
                        axaVar.e(true);
                        break;
                    } else {
                        int i = 0;
                        while (true) {
                            ywa[] ywaVarArr = axaVar.n;
                            if (i < ywaVarArr.length && (ywaVar = ywaVarArr[i]) != view) {
                                if (ywaVar != null) {
                                    fwc fwcVar2 = ywaVar.r;
                                    if (fwcVar2 == null) {
                                        fwcVar2 = null;
                                    }
                                    if (fwcVar2 != null) {
                                        z = false;
                                    }
                                }
                                i++;
                            }
                        }
                        axaVar.j0.a(new li9(axaVar, ywaVar2, (byte) 17), Boolean.valueOf(z));
                        break;
                    }
                } else {
                    Runnable runnable = axaVar.l0;
                    if (runnable != null) {
                        runnable.run();
                        break;
                    }
                }
                break;
        }
    }
}
