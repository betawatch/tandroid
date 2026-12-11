// default package

import android.content.Intent;
import android.net.Uri;
import org.telegram.messenger.a;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class f78 implements ud, n03 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m88 b;

    public /* synthetic */ f78(m88 m88Var, byte b) {
        this.a = b;
        this.b = m88Var;
    }

    @Override // n03
    public final void D(k03 k03Var) {
        byte b = this.a;
        m88 m88Var = this.b;
        switch (b) {
            case 2:
                m88Var.Z[5].setText(k03Var.a);
                m88Var.s = k03Var.d;
                break;
            default:
                m88Var.Z[0].setText(k03Var.a);
                if (m88Var.V0.indexOf(k03Var.a) != -1) {
                    m88Var.a1 = true;
                    String str = (String) m88Var.W0.get(k03Var.a);
                    m88Var.Z[1].setText(str);
                    String str2 = (String) m88Var.Y0.get(str);
                    m88Var.Z[2].setHintText(str2 != null ? str2.replace('X', (char) 8211) : null);
                    m88Var.a1 = false;
                }
                am.g3(new c78(m88Var, (byte) 3), 300L);
                m88Var.Z[2].requestFocus();
                EditTextBoldCursor editTextBoldCursor = m88Var.Z[2];
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
                break;
        }
    }

    @Override // ud
    public final void p(ce ceVar, int i) {
        byte b = this.a;
        m88 m88Var = this.b;
        switch (b) {
            case 0:
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    m88Var.getParentActivity().startActivity(intent);
                    break;
                } catch (Exception e) {
                    lf4.g(e, true);
                    return;
                }
            case 1:
                m88Var.finishFragment();
                break;
            case 2:
            case 3:
            default:
                m88Var.r1();
                break;
            case 4:
                m88Var.s1();
                break;
        }
    }
}
