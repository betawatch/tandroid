// default package

import android.content.Intent;
import android.net.Uri;
import org.telegram.messenger.a;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class l68 implements td, l03 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r78 b;

    public /* synthetic */ l68(r78 r78Var, byte b) {
        this.a = b;
        this.b = r78Var;
    }

    @Override // l03
    public final void C(i03 i03Var) {
        byte b = this.a;
        r78 r78Var = this.b;
        switch (b) {
            case 2:
                r78Var.Z[5].setText(i03Var.a);
                r78Var.s = i03Var.d;
                break;
            default:
                r78Var.Z[0].setText(i03Var.a);
                if (r78Var.V0.indexOf(i03Var.a) != -1) {
                    r78Var.a1 = true;
                    String str = (String) r78Var.W0.get(i03Var.a);
                    r78Var.Z[1].setText(str);
                    String str2 = (String) r78Var.Y0.get(str);
                    r78Var.Z[2].setHintText(str2 != null ? str2.replace('X', (char) 8211) : null);
                    r78Var.a1 = false;
                }
                ul.f3(new i68(r78Var, (byte) 3), 300L);
                r78Var.Z[2].requestFocus();
                EditTextBoldCursor editTextBoldCursor = r78Var.Z[2];
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
                break;
        }
    }

    @Override // td
    public final void r(wd wdVar, int i) {
        byte b = this.a;
        r78 r78Var = this.b;
        switch (b) {
            case 0:
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    r78Var.getParentActivity().startActivity(intent);
                    break;
                } catch (Exception e) {
                    if4.g(e, true);
                    return;
                }
            case 1:
                r78Var.finishFragment();
                break;
            case 2:
            case 3:
            default:
                r78Var.q1();
                break;
            case 4:
                r78Var.r1();
                break;
        }
    }
}
