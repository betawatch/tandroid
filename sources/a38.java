// default package

import android.content.Intent;
import android.net.Uri;
import org.telegram.messenger.a;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a38 implements fd, uy2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g48 b;

    public /* synthetic */ a38(g48 g48Var, byte b) {
        this.a = b;
        this.b = g48Var;
    }

    @Override // fd
    public final void u(id idVar, int i) {
        byte b = this.a;
        g48 g48Var = this.b;
        switch (b) {
            case 0:
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    g48Var.getParentActivity().startActivity(intent);
                    break;
                } catch (Exception e) {
                    ed4.g(e, true);
                    return;
                }
            case 1:
                g48Var.finishFragment();
                break;
            case 2:
            case 3:
            default:
                g48Var.p1();
                break;
            case 4:
                g48Var.q1();
                break;
        }
    }

    @Override // uy2
    public final void v(ry2 ry2Var) {
        byte b = this.a;
        g48 g48Var = this.b;
        switch (b) {
            case 2:
                g48Var.Z[5].setText(ry2Var.a);
                g48Var.s = ry2Var.d;
                break;
            default:
                g48Var.Z[0].setText(ry2Var.a);
                if (g48Var.V0.indexOf(ry2Var.a) != -1) {
                    g48Var.a1 = true;
                    String str = (String) g48Var.W0.get(ry2Var.a);
                    g48Var.Z[1].setText(str);
                    String str2 = (String) g48Var.Y0.get(str);
                    g48Var.Z[2].setHintText(str2 != null ? str2.replace('X', (char) 8211) : null);
                    g48Var.a1 = false;
                }
                hl.e3(new x28(g48Var, (byte) 3), 300L);
                g48Var.Z[2].requestFocus();
                EditTextBoldCursor editTextBoldCursor = g48Var.Z[2];
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
                break;
        }
    }
}
