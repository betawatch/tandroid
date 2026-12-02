// default package

import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import java.util.WeakHashMap;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class m21 extends Dialog {
    public final l21 a;
    public final WindowManager.LayoutParams b;

    public m21(Context context, nz nzVar) {
        super(context);
        ol.T(getWindow());
        l21 l21Var = new l21(this, context);
        this.a = l21Var;
        setContentView(l21Var, new ViewGroup.LayoutParams(-1, -1));
        ah0 ah0Var = new ah0(this, (byte) 18);
        WeakHashMap weakHashMap = knc.a;
        cnc.i(l21Var, ah0Var);
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            l21Var.setSystemUiVisibility(1792);
        } else {
            l21Var.setSystemUiVisibility(1280);
        }
        l21Var.setTag(R.id.bulletin_delegate_tag, new sy(nzVar, (byte) 3));
        try {
            Window window = getWindow();
            window.setWindowAnimations(R.style.DialogNoAnimation);
            window.setBackgroundDrawable(null);
            WindowManager.LayoutParams attributes = window.getAttributes();
            this.b = attributes;
            attributes.width = -1;
            attributes.height = -1;
            attributes.gravity = 51;
            attributes.dimAmount = 0.0f;
            attributes.format = -3;
            attributes.flags = ((attributes.flags & (-3)) | (-1946091240)) & (-1025);
            if (i >= 28) {
                attributes.layoutInDisplayCutoutMode = 1;
            }
            window.setAttributes(attributes);
            ol.j3(this, ol.B(xtb.w0(null, xtb.a7, false)) > 0.721f);
        } catch (Exception unused) {
        }
    }

    public static l21 a(Context context) {
        return new m21(context, null).a;
    }

    @Override // android.app.Dialog
    public final void show() {
        if (ol.L1(getContext())) {
            super.show();
        }
    }
}
