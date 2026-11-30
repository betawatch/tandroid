// default package

import android.content.Intent;
import android.net.Uri;
import org.telegram.messenger.a;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class t18 implements ed, sy2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z28 b;

    public /* synthetic */ t18(z28 z28Var, byte b) {
        this.a = b;
        this.b = z28Var;
    }

    @Override // sy2
    public final void B(py2 py2Var) {
        byte b = this.a;
        z28 z28Var = this.b;
        switch (b) {
            case 2:
                z28Var.Z[5].setText(py2Var.a);
                z28Var.s = py2Var.d;
                break;
            default:
                z28Var.Z[0].setText(py2Var.a);
                if (z28Var.V0.indexOf(py2Var.a) != -1) {
                    z28Var.a1 = true;
                    String str = (String) z28Var.W0.get(py2Var.a);
                    z28Var.Z[1].setText(str);
                    String str2 = (String) z28Var.Y0.get(str);
                    z28Var.Z[2].setHintText(str2 != null ? str2.replace('X', (char) 8211) : null);
                    z28Var.a1 = false;
                }
                gl.e3(new q18(z28Var, (byte) 3), 300L);
                z28Var.Z[2].requestFocus();
                EditTextBoldCursor editTextBoldCursor = z28Var.Z[2];
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
                break;
        }
    }

    @Override // ed
    public final void w(hd hdVar, int i) {
        byte b = this.a;
        z28 z28Var = this.b;
        switch (b) {
            case 0:
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    z28Var.getParentActivity().startActivity(intent);
                    break;
                } catch (Exception e) {
                    yc4.g(e, true);
                    return;
                }
            case 1:
                z28Var.finishFragment();
                break;
            case 2:
            case 3:
            default:
                z28Var.p1();
                break;
            case 4:
                z28Var.q1();
                break;
        }
    }
}
