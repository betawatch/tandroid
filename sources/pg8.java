// default package

import android.content.Intent;
import android.net.Uri;
import org.telegram.messenger.a;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pg8 implements we, h33 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wh8 b;

    public /* synthetic */ pg8(wh8 wh8Var, byte b) {
        this.a = b;
        this.b = wh8Var;
    }

    @Override // h33
    public final void n0(e33 e33Var) {
        byte b = this.a;
        wh8 wh8Var = this.b;
        switch (b) {
            case 2:
                wh8Var.c0[5].setText(e33Var.a);
                wh8Var.s = e33Var.d;
                break;
            default:
                wh8Var.c0[0].setText(e33Var.a);
                if (wh8Var.Y0.indexOf(e33Var.a) != -1) {
                    wh8Var.d1 = true;
                    String str = (String) wh8Var.Z0.get(e33Var.a);
                    wh8Var.c0[1].setText(str);
                    String str2 = (String) wh8Var.b1.get(str);
                    wh8Var.c0[2].setHintText(str2 != null ? str2.replace('X', (char) 8211) : null);
                    wh8Var.d1 = false;
                }
                cn.h3(new mg8(wh8Var, (byte) 3), 300L);
                wh8Var.c0[2].requestFocus();
                EditTextBoldCursor editTextBoldCursor = wh8Var.c0[2];
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
                break;
        }
    }

    @Override // we
    public final void y(ef efVar, int i) {
        byte b = this.a;
        wh8 wh8Var = this.b;
        switch (b) {
            case 0:
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    wh8Var.getParentActivity().startActivity(intent);
                    break;
                } catch (Exception e) {
                    tk4.g(e, true);
                    return;
                }
            case 1:
                wh8Var.finishFragment();
                break;
            case 2:
            case 3:
            default:
                wh8Var.y1();
                break;
            case 4:
                wh8Var.z1();
                break;
        }
    }
}
