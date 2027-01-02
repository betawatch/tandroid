// default package

import android.content.Intent;
import android.net.Uri;
import org.telegram.messenger.a;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class e38 implements te, rx2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i48 b;

    public /* synthetic */ e38(i48 i48Var, byte b) {
        this.a = b;
        this.b = i48Var;
    }

    @Override // rx2
    public final void d0(ox2 ox2Var) {
        byte b = this.a;
        i48 i48Var = this.b;
        switch (b) {
            case 2:
                i48Var.c0[5].setText(ox2Var.a);
                i48Var.s = ox2Var.d;
                break;
            default:
                i48Var.c0[0].setText(ox2Var.a);
                if (i48Var.Y0.indexOf(ox2Var.a) != -1) {
                    i48Var.d1 = true;
                    String str = (String) i48Var.Z0.get(ox2Var.a);
                    i48Var.c0[1].setText(str);
                    String str2 = (String) i48Var.b1.get(str);
                    i48Var.c0[2].setHintText(str2 != null ? str2.replace('X', (char) 8211) : null);
                    i48Var.d1 = false;
                }
                pm.i3(new b38(i48Var, (byte) 3), 300L);
                i48Var.c0[2].requestFocus();
                EditTextBoldCursor editTextBoldCursor = i48Var.c0[2];
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
                break;
        }
    }

    @Override // te
    public final void r(bf bfVar, int i) {
        byte b = this.a;
        i48 i48Var = this.b;
        switch (b) {
            case 0:
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    i48Var.getParentActivity().startActivity(intent);
                    break;
                } catch (Exception e) {
                    xc4.g(e, true);
                    return;
                }
            case 1:
                i48Var.finishFragment();
                break;
            case 2:
            case 3:
            default:
                i48Var.y1();
                break;
            case 4:
                i48Var.z1();
                break;
        }
    }
}
