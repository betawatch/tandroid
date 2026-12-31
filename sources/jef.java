// default package

import android.app.Dialog;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class jef implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nef b;
    public final /* synthetic */ jxb c;

    public /* synthetic */ jef(nef nefVar, jxb jxbVar, byte b) {
        this.a = b;
        this.b = nefVar;
        this.c = jxbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jxb jxbVar = this.c;
        nef nefVar = this.b;
        switch (b) {
            case 0:
                nefVar.D0();
                if (jxbVar != null) {
                    if (!jxbVar.text.startsWith("FLOOD_WAIT")) {
                        nefVar.O0(rf6.M0(2131743344, null), jxbVar.text);
                        break;
                    } else {
                        int intValue = Utilities.A(jxbVar.text).intValue();
                        nefVar.O0(rf6.M0(2131743344, null), rf6.a0("FloodWaitTime", null, 2131750604, intValue < 60 ? rf6.G(intValue, "Seconds", new Object[0]) : rf6.G(intValue / 60, "Minutes", new Object[0])));
                        break;
                    }
                } else {
                    nefVar.getMessagesController().A4(0L, "VALIDATE_PASSWORD");
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(nefVar.getParentActivity());
                    alertDialog$Builder.j(rf6.M0(2131747363, null), new gef(nefVar, (byte) 2));
                    String M0 = rf6.M0(2131746968, null);
                    bf bfVar = alertDialog$Builder.a;
                    bfVar.X = M0;
                    bfVar.V = rf6.M0(2131743344, null);
                    Dialog showDialog = nefVar.showDialog(bfVar);
                    if (showDialog != null) {
                        showDialog.setCanceledOnTouchOutside(false);
                        showDialog.setCancelable(false);
                        break;
                    }
                }
                break;
            case 1:
                nefVar.D0();
                if (jxbVar != null) {
                    if (!jxbVar.text.startsWith("CODE_INVALID")) {
                        if (!jxbVar.text.startsWith("FLOOD_WAIT")) {
                            nefVar.O0(rf6.M0(R.string.AppName, null), jxbVar.text);
                            break;
                        } else {
                            int intValue2 = Utilities.A(jxbVar.text).intValue();
                            nefVar.O0(rf6.M0(R.string.AppName, null), rf6.a0("FloodWaitTime", null, 2131750604, intValue2 < 60 ? rf6.G(intValue2, "Seconds", new Object[0]) : rf6.G(intValue2 / 60, "Minutes", new Object[0])));
                            break;
                        }
                    } else {
                        nefVar.F0();
                        break;
                    }
                } else if (nefVar.getParentActivity() != null) {
                    nefVar.k0(new fef(nefVar, (byte) 5));
                    break;
                }
                break;
            case 2:
                nefVar.s0(jxbVar);
                break;
            default:
                nefVar.x0(jxbVar);
                break;
        }
    }
}
