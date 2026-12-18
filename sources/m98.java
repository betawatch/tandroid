// default package

import android.app.Dialog;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class m98 extends Dialog implements wv5 {
    public final ActionBarLayout a;
    public final FrameLayout b;
    public final me8 c;

    public m98(Context context) {
        super(context, R.style.TransparentDialog);
        ActionBarLayout actionBarLayout = new ActionBarLayout(context, false);
        this.a = actionBarLayout;
        actionBarLayout.setFragmentStack(new ArrayList());
        xv5 xv5Var = new xv5(new nw0(this, (byte) 7));
        xv5Var.c = true;
        actionBarLayout.Q(xv5Var);
        actionBarLayout.setDelegate(this);
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        frameLayout.addView(actionBarLayout.getView(), new FrameLayout.LayoutParams(-1, -1, 17));
        if (cm.R1() && !cm.E && !cm.Q1()) {
            frameLayout.setBackgroundColor(-1728053248);
            frameLayout.setOnClickListener(new k67(this, (byte) 6));
            actionBarLayout.setRemoveActionBarExtraHeight(true);
            e29.w(actionBarLayout.getView());
        }
        me8 me8Var = new me8(context);
        this.c = me8Var;
        frameLayout.addView(me8Var, zdf.c(-1.0f, -1));
        setContentView(frameLayout);
    }

    public final void c(e eVar) {
        this.a.S(eVar, (!cm.R1() || cm.E || cm.Q1()) ? false : true);
    }

    @Override // wv5
    public final void e(int[] iArr) {
        if (!cm.R1() || cm.E || cm.Q1()) {
            return;
        }
        iArr[0] = View.MeasureSpec.makeMeasureSpec(Math.min(cm.M(530.0f), View.MeasureSpec.getSize(iArr[0])), TLObject.FLAG_30);
        iArr[1] = View.MeasureSpec.makeMeasureSpec(Math.min(cm.M(528.0f), View.MeasureSpec.getSize(iArr[1])), TLObject.FLAG_30);
    }

    @Override // wv5
    public final boolean h(e eVar, ActionBarLayout actionBarLayout) {
        return true;
    }

    @Override // wv5
    public final boolean j() {
        return false;
    }

    @Override // wv5
    public final boolean k(ActionBarLayout actionBarLayout) {
        if (actionBarLayout.getFragmentStack().size() <= 1) {
            dismiss();
        }
        return true;
    }

    @Override // wv5
    public final boolean l(ActionBarLayout actionBarLayout, xv5 xv5Var) {
        e eVar = xv5Var.a;
        return true;
    }

    @Override // android.app.Dialog
    public final void onBackPressed() {
        if (this.c.getVisibility() == 0) {
            if (getOwnerActivity() != null) {
                getOwnerActivity().finish();
            }
        } else {
            ActionBarLayout actionBarLayout = this.a;
            actionBarLayout.E();
            if (actionBarLayout.getFragmentStack().size() <= 1) {
                dismiss();
            }
        }
    }

    @Override // android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            window.addFlags(-2147483392);
        } else {
            window.addFlags(-2147417856);
        }
        window.setWindowAnimations(R.style.DialogNoAnimation);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.gravity = 51;
        attributes.dimAmount = 0.0f;
        attributes.flags &= -3;
        attributes.softInputMode = 16;
        attributes.height = -1;
        if (i >= 28) {
            attributes.layoutInDisplayCutoutMode = 1;
        }
        window.setAttributes(attributes);
        window.setStatusBarColor(0);
        boolean R1 = cm.R1();
        FrameLayout frameLayout = this.b;
        if (!R1 || cm.E || cm.Q1()) {
            frameLayout.setSystemUiVisibility(1792);
        } else {
            frameLayout.setSystemUiVisibility(1280);
            frameLayout.setOnApplyWindowInsetsListener(new vt((byte) 2));
        }
        if (i >= 26) {
            cm.l3(this, lq2.h(j6c.v0(null, j6c.X5, true)) >= 0.9d);
        }
    }

    @Override // android.app.Dialog
    public final void onStart() {
        super.onStart();
        Context context = getContext();
        if ((context instanceof ContextWrapper) && !(context instanceof LaunchActivity)) {
            context = ((ContextWrapper) context).getBaseContext();
        }
        if (context instanceof LaunchActivity) {
            ((LaunchActivity) context).D0.add(this.c);
        }
    }

    @Override // android.app.Dialog
    public final void onStop() {
        super.onStop();
        Context context = getContext();
        if ((context instanceof ContextWrapper) && !(context instanceof LaunchActivity)) {
            context = ((ContextWrapper) context).getBaseContext();
        }
        if (context instanceof LaunchActivity) {
            ((LaunchActivity) context).D0.remove(this.c);
        }
    }

    @Override // wv5
    public final void a(float f) {
    }

    @Override // wv5
    public final void b(ActionBarLayout actionBarLayout, boolean z) {
    }
}
