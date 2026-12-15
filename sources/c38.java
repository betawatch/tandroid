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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class c38 extends Dialog implements er5 {
    public final ActionBarLayout a;
    public final FrameLayout b;
    public final w78 c;

    public c38(Context context) {
        super(context, R.style.TransparentDialog);
        ActionBarLayout actionBarLayout = new ActionBarLayout(context, false);
        this.a = actionBarLayout;
        actionBarLayout.setFragmentStack(new ArrayList());
        fr5 fr5Var = new fr5(new zv0(this, (byte) 7));
        fr5Var.c = true;
        actionBarLayout.Q(fr5Var);
        actionBarLayout.setDelegate(this);
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        frameLayout.addView(actionBarLayout.getView(), new FrameLayout.LayoutParams(-1, -1, 17));
        if (bm.R1() && !bm.E && !bm.Q1()) {
            frameLayout.setBackgroundColor(-1728053248);
            frameLayout.setOnClickListener(new gc7(this, (byte) 5));
            actionBarLayout.setRemoveActionBarExtraHeight(true);
            en9.e(actionBarLayout.getView());
        }
        w78 w78Var = new w78(context);
        this.c = w78Var;
        frameLayout.addView(w78Var, l3f.c(-1.0f, -1));
        setContentView(frameLayout);
    }

    public final void c(e eVar) {
        this.a.S(eVar, (!bm.R1() || bm.E || bm.Q1()) ? false : true);
    }

    @Override // er5
    public final void e(int[] iArr) {
        if (!bm.R1() || bm.E || bm.Q1()) {
            return;
        }
        iArr[0] = View.MeasureSpec.makeMeasureSpec(Math.min(bm.M(530.0f), View.MeasureSpec.getSize(iArr[0])), TLObject.FLAG_30);
        iArr[1] = View.MeasureSpec.makeMeasureSpec(Math.min(bm.M(528.0f), View.MeasureSpec.getSize(iArr[1])), TLObject.FLAG_30);
    }

    @Override // er5
    public final boolean h(e eVar, ActionBarLayout actionBarLayout) {
        return true;
    }

    @Override // er5
    public final boolean j() {
        return false;
    }

    @Override // er5
    public final boolean k(ActionBarLayout actionBarLayout) {
        if (actionBarLayout.getFragmentStack().size() <= 1) {
            dismiss();
        }
        return true;
    }

    @Override // er5
    public final boolean l(ActionBarLayout actionBarLayout, fr5 fr5Var) {
        e eVar = fr5Var.a;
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
        boolean R1 = bm.R1();
        FrameLayout frameLayout = this.b;
        if (!R1 || bm.E || bm.Q1()) {
            frameLayout.setSystemUiVisibility(1792);
        } else {
            frameLayout.setSystemUiVisibility(1280);
            frameLayout.setOnApplyWindowInsetsListener(new tt((byte) 2));
        }
        if (i >= 26) {
            bm.l3(this, hp2.h(gyb.v0(null, gyb.X5, true)) >= 0.9d);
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
            ((LaunchActivity) context).A0.add(this.c);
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
            ((LaunchActivity) context).A0.remove(this.c);
        }
    }

    @Override // er5
    public final void a(float f) {
    }

    @Override // er5
    public final void b(ActionBarLayout actionBarLayout, boolean z) {
    }
}
