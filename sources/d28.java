// default package

import android.content.Intent;
import android.net.Uri;
import org.telegram.messenger.a;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d28 implements fe, pz2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j38 b;

    public /* synthetic */ d28(j38 j38Var, byte b) {
        this.a = b;
        this.b = j38Var;
    }

    @Override // pz2
    public final void E(mz2 mz2Var) {
        byte b = this.a;
        j38 j38Var = this.b;
        switch (b) {
            case 2:
                j38Var.Z[5].setText(mz2Var.a);
                j38Var.s = mz2Var.d;
                break;
            default:
                j38Var.Z[0].setText(mz2Var.a);
                if (j38Var.V0.indexOf(mz2Var.a) != -1) {
                    j38Var.a1 = true;
                    String str = (String) j38Var.W0.get(mz2Var.a);
                    j38Var.Z[1].setText(str);
                    String str2 = (String) j38Var.Y0.get(str);
                    j38Var.Z[2].setHintText(str2 != null ? str2.replace('X', (char) 8211) : null);
                    j38Var.a1 = false;
                }
                hm.d3(new a28(j38Var, (byte) 3), 300L);
                j38Var.Z[2].requestFocus();
                EditTextBoldCursor editTextBoldCursor = j38Var.Z[2];
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
                break;
        }
    }

    @Override // fe
    public final void v(ie ieVar, int i) {
        byte b = this.a;
        j38 j38Var = this.b;
        switch (b) {
            case 0:
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    j38Var.getParentActivity().startActivity(intent);
                    break;
                } catch (Exception e) {
                    fd4.g(e, true);
                    return;
                }
            case 1:
                j38Var.finishFragment();
                break;
            case 2:
            case 3:
            default:
                j38Var.q1();
                break;
            case 4:
                j38Var.r1();
                break;
        }
    }
}
