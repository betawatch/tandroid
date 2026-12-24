// default package

import android.content.Intent;
import android.net.Uri;
import org.telegram.messenger.a;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ca8 implements vd, x03 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jb8 b;

    public /* synthetic */ ca8(jb8 jb8Var, byte b) {
        this.a = b;
        this.b = jb8Var;
    }

    @Override // x03
    public final void t(u03 u03Var) {
        byte b = this.a;
        jb8 jb8Var = this.b;
        switch (b) {
            case 2:
                jb8Var.Z[5].setText(u03Var.a);
                jb8Var.s = u03Var.d;
                break;
            default:
                jb8Var.Z[0].setText(u03Var.a);
                if (jb8Var.V0.indexOf(u03Var.a) != -1) {
                    jb8Var.a1 = true;
                    String str = (String) jb8Var.W0.get(u03Var.a);
                    jb8Var.Z[1].setText(str);
                    String str2 = (String) jb8Var.Y0.get(str);
                    jb8Var.Z[2].setHintText(str2 != null ? str2.replace('X', (char) 8211) : null);
                    jb8Var.a1 = false;
                }
                bm.h3(new z98(jb8Var, (byte) 3), 300L);
                jb8Var.Z[2].requestFocus();
                EditTextBoldCursor editTextBoldCursor = jb8Var.Z[2];
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
                break;
        }
    }

    @Override // vd
    public final void u(de deVar, int i) {
        byte b = this.a;
        jb8 jb8Var = this.b;
        switch (b) {
            case 0:
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    jb8Var.getParentActivity().startActivity(intent);
                    break;
                } catch (Exception e) {
                    zf4.g(e, true);
                    return;
                }
            case 1:
                jb8Var.finishFragment();
                break;
            case 2:
            case 3:
            default:
                jb8Var.r1();
                break;
            case 4:
                jb8Var.s1();
                break;
        }
    }
}
