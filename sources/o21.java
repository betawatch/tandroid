// default package

import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import java.util.WeakHashMap;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class o21 extends Dialog {
    public final n21 a;
    public final WindowManager.LayoutParams b;

    public o21(Context context, oz ozVar) {
        super(context);
        hm.S(getWindow());
        n21 n21Var = new n21(this, context);
        this.a = n21Var;
        setContentView(n21Var, new ViewGroup.LayoutParams(-1, -1));
        zg0 zg0Var = new zg0(this, (byte) 19);
        WeakHashMap weakHashMap = lkc.a;
        dkc.i(n21Var, zg0Var);
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            n21Var.setSystemUiVisibility(1792);
        } else {
            n21Var.setSystemUiVisibility(1280);
        }
        n21Var.setTag(R.id.bulletin_delegate_tag, new s20(ozVar, (byte) 2));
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
            hm.i3(this, hm.B(brb.w0(null, brb.a7, false)) > 0.721f);
        } catch (Exception unused) {
        }
    }

    public static n21 a(Context context) {
        return new o21(context, null).a;
    }

    @Override // android.app.Dialog
    public final void show() {
        if (hm.K1(getContext())) {
            super.show();
        }
    }
}
