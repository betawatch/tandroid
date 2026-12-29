// default package

import android.content.Intent;
import android.net.Uri;
import org.telegram.messenger.a;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class ha8 implements re, g03 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mb8 b;

    public /* synthetic */ ha8(mb8 mb8Var, byte b) {
        this.a = b;
        this.b = mb8Var;
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        byte b = this.a;
        mb8 mb8Var = this.b;
        switch (b) {
            case 0:
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    mb8Var.getParentActivity().startActivity(intent);
                    break;
                } catch (Exception e) {
                    ug4.g(e, true);
                    return;
                }
            case 1:
                mb8Var.finishFragment();
                break;
            case 2:
            case 3:
            default:
                mb8Var.y1();
                break;
            case 4:
                mb8Var.z1();
                break;
        }
    }

    @Override // g03
    public final void z0(d03 d03Var) {
        byte b = this.a;
        mb8 mb8Var = this.b;
        switch (b) {
            case 2:
                mb8Var.c0[5].setText(d03Var.a);
                mb8Var.s = d03Var.d;
                break;
            default:
                mb8Var.c0[0].setText(d03Var.a);
                if (mb8Var.Y0.indexOf(d03Var.a) != -1) {
                    mb8Var.d1 = true;
                    String str = (String) mb8Var.Z0.get(d03Var.a);
                    mb8Var.c0[1].setText(str);
                    String str2 = (String) mb8Var.b1.get(str);
                    mb8Var.c0[2].setHintText(str2 != null ? str2.replace('X', (char) 8211) : null);
                    mb8Var.d1 = false;
                }
                nm.i3(new ea8(mb8Var, (byte) 3), 300L);
                mb8Var.c0[2].requestFocus();
                EditTextBoldCursor editTextBoldCursor = mb8Var.c0[2];
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
                break;
        }
    }
}
