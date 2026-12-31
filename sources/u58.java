// default package

import android.content.Intent;
import android.net.Uri;
import org.telegram.messenger.a;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class u58 implements te, ry2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x68 b;

    public /* synthetic */ u58(x68 x68Var, byte b) {
        this.a = b;
        this.b = x68Var;
    }

    @Override // te
    public final void q(bf bfVar, int i) {
        byte b = this.a;
        x68 x68Var = this.b;
        switch (b) {
            case 0:
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    x68Var.getParentActivity().startActivity(intent);
                    break;
                } catch (Exception e) {
                    qe4.g(e, true);
                    return;
                }
            case 1:
                x68Var.finishFragment();
                break;
            case 2:
            case 3:
            default:
                x68Var.y1();
                break;
            case 4:
                x68Var.z1();
                break;
        }
    }

    @Override // ry2
    public final void v(oy2 oy2Var) {
        byte b = this.a;
        x68 x68Var = this.b;
        switch (b) {
            case 2:
                x68Var.c0[5].setText(oy2Var.a);
                x68Var.s = oy2Var.d;
                break;
            default:
                x68Var.c0[0].setText(oy2Var.a);
                if (x68Var.Y0.indexOf(oy2Var.a) != -1) {
                    x68Var.d1 = true;
                    String str = (String) x68Var.Z0.get(oy2Var.a);
                    x68Var.c0[1].setText(str);
                    String str2 = (String) x68Var.b1.get(str);
                    x68Var.c0[2].setHintText(str2 != null ? str2.replace('X', (char) 8211) : null);
                    x68Var.d1 = false;
                }
                pm.i3(new r58(x68Var, (byte) 3), 300L);
                x68Var.c0[2].requestFocus();
                EditTextBoldCursor editTextBoldCursor = x68Var.c0[2];
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
                break;
        }
    }
}
