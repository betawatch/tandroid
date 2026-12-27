// default package

import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import java.util.WeakHashMap;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class i41 extends Dialog {
    public final h41 a;
    public final WindowManager.LayoutParams b;

    public i41(Context context, d10 d10Var) {
        super(context);
        an.T(getWindow());
        h41 h41Var = new h41(this, context);
        this.a = h41Var;
        setContentView(h41Var, new ViewGroup.LayoutParams(-1, -1));
        tg0 tg0Var = new tg0(this, (byte) 20);
        WeakHashMap weakHashMap = dme.a;
        vle.i(h41Var, tg0Var);
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            h41Var.setSystemUiVisibility(1792);
        } else {
            h41Var.setSystemUiVisibility(1280);
        }
        h41Var.setTag(R.id.bulletin_delegate_tag, new i00(d10Var, (byte) 4));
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
            an.n3(this, an.B(fqd.v0(null, fqd.U6, false)) > 0.721f);
        } catch (Exception unused) {
        }
    }

    public static h41 a(Context context) {
        return new i41(context, null).a;
    }

    @Override // android.app.Dialog
    public final void show() {
        if (an.O1(getContext())) {
            super.show();
        }
    }
}
