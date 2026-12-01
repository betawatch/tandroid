// default package

import android.content.Intent;
import android.net.Uri;
import org.telegram.messenger.a;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d48 implements ed, nz2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j58 b;

    public /* synthetic */ d48(j58 j58Var, byte b) {
        this.a = b;
        this.b = j58Var;
    }

    @Override // nz2
    public final void l(kz2 kz2Var) {
        byte b = this.a;
        j58 j58Var = this.b;
        switch (b) {
            case 2:
                j58Var.Z[5].setText(kz2Var.a);
                j58Var.s = kz2Var.d;
                break;
            default:
                j58Var.Z[0].setText(kz2Var.a);
                if (j58Var.V0.indexOf(kz2Var.a) != -1) {
                    j58Var.a1 = true;
                    String str = (String) j58Var.W0.get(kz2Var.a);
                    j58Var.Z[1].setText(str);
                    String str2 = (String) j58Var.Y0.get(str);
                    j58Var.Z[2].setHintText(str2 != null ? str2.replace('X', (char) 8211) : null);
                    j58Var.a1 = false;
                }
                gl.e3(new a48(j58Var, (byte) 3), 300L);
                j58Var.Z[2].requestFocus();
                EditTextBoldCursor editTextBoldCursor = j58Var.Z[2];
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
                break;
        }
    }

    @Override // ed
    public final void r(hd hdVar, int i) {
        byte b = this.a;
        j58 j58Var = this.b;
        switch (b) {
            case 0:
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    j58Var.getParentActivity().startActivity(intent);
                    break;
                } catch (Exception e) {
                    ae4.g(e, true);
                    return;
                }
            case 1:
                j58Var.finishFragment();
                break;
            case 2:
            case 3:
            default:
                j58Var.p1();
                break;
            case 4:
                j58Var.q1();
                break;
        }
    }
}
