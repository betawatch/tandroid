// default package

import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import java.util.WeakHashMap;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class r21 extends Dialog {
    public final q21 a;
    public final WindowManager.LayoutParams b;

    public r21(Context context, j00 j00Var) {
        super(context);
        pm.T(getWindow());
        q21 q21Var = new q21(this, context);
        this.a = q21Var;
        setContentView(q21Var, new ViewGroup.LayoutParams(-1, -1));
        tf0 tf0Var = new tf0(this, (byte) 20);
        WeakHashMap weakHashMap = eqf.a;
        wpf.i(q21Var, tf0Var);
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            q21Var.setSystemUiVisibility(1792);
        } else {
            q21Var.setSystemUiVisibility(1280);
        }
        q21Var.setTag(R.id.bulletin_delegate_tag, new oz(j00Var, (byte) 4));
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
            pm.n3(this, pm.B(eve.v0(null, eve.U6, false)) > 0.721f);
        } catch (Exception unused) {
        }
    }

    public static q21 a(Context context) {
        return new r21(context, null).a;
    }

    @Override // android.app.Dialog
    public final void show() {
        if (pm.O1(getContext())) {
            super.show();
        }
    }
}
