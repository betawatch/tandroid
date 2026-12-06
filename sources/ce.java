// default package

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ce extends wd {
    public static final int[] D1 = {R.attr.windowEnterAnimation, R.attr.windowExitAnimation};
    public boolean A1;
    public short B1;
    public final c1 C1;
    public int t1;
    public int u1;
    public FrameLayout v1;
    public ViewGroup w1;
    public View x1;
    public DialogInterface.OnShowListener y1;
    public DialogInterface.OnDismissListener z1;

    public ce(int i, nvb nvbVar, Context context) {
        super(i, nvbVar, context);
        this.A1 = false;
        this.B1 = (short) 0;
        this.C1 = new c1(this, (byte) 9);
    }

    public static Activity v(Context context) {
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextThemeWrapper) {
            return v(((ContextThemeWrapper) context).getBaseContext());
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0054  */
    @Override // wd, android.app.Dialog, android.content.DialogInterface
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dismiss() {
        Animation animation;
        if (!isShowing() || this.A1) {
            return;
        }
        this.A1 = true;
        ul.r(this.C1);
        if (this.v1.getVisibility() != 0) {
            w().removeView(this.v1);
            return;
        }
        int i = this.u1;
        if (i != 0 && i != -1) {
            try {
                animation = AnimationUtils.loadAnimation(getContext(), i);
            } catch (Resources.NotFoundException e) {
                if4.g(e, true);
            }
            this.w1.clearAnimation();
            if (animation == null) {
                animation.setAnimationListener(new ae(this, (byte) 0));
                this.w1.startAnimation(animation);
            } else {
                this.w1.animate().cancel();
                this.w1.animate().setDuration(300L).alpha(0.0f).start();
            }
            this.x1.animate().setListener(null).cancel();
            this.x1.animate().setDuration(300L).alpha(0.0f).setListener(new zd(this, (byte) 1)).start();
        }
        animation = null;
        this.w1.clearAnimation();
        if (animation == null) {
        }
        this.x1.animate().setListener(null).cancel();
        this.x1.animate().setDuration(300L).alpha(0.0f).setListener(new zd(this, (byte) 1)).start();
    }

    @Override // wd, android.app.Dialog
    public final boolean isShowing() {
        return (w().indexOfChild(this.v1) == -1 || this.A1) ? false : true;
    }

    @Override // android.app.Dialog
    public final void setOnDismissListener(DialogInterface.OnDismissListener onDismissListener) {
        this.z1 = onDismissListener;
    }

    @Override // android.app.Dialog
    public final void setOnShowListener(DialogInterface.OnShowListener onShowListener) {
        this.y1 = onShowListener;
    }

    @Override // wd, android.app.Dialog
    public final void show() {
        TypedValue typedValue = new TypedValue();
        getContext().getTheme().resolveAttribute(R.attr.windowAnimationStyle, typedValue, true);
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(typedValue.resourceId, D1);
        this.t1 = obtainStyledAttributes.getResourceId(0, -1);
        this.u1 = obtainStyledAttributes.getResourceId(1, -1);
        obtainStyledAttributes.recycle();
        this.k0 = true;
        ViewGroup i = i(false);
        this.w1 = i;
        i.setClickable(true);
        WindowManager.LayoutParams attributes = getWindow().getAttributes();
        FrameLayout frameLayout = new FrameLayout(getContext());
        frameLayout.setOnClickListener(new k1(this, (byte) 7));
        View view = new View(getContext());
        this.x1 = view;
        view.setBackgroundColor(svb.r1(attributes.dimAmount, -16777216));
        frameLayout.addView(this.x1, new FrameLayout.LayoutParams(-1, -1));
        FrameLayout frameLayout2 = new FrameLayout(getContext());
        frameLayout2.addView(this.w1, new FrameLayout.LayoutParams(-1, -2, 17));
        frameLayout.addView(frameLayout2, new FrameLayout.LayoutParams(attributes.width, -2, 17));
        this.v1 = frameLayout;
        w().addView(this.v1);
        FrameLayout frameLayout3 = this.v1;
        WeakHashMap weakHashMap = gpc.a;
        woc.c(frameLayout3);
        yoc.i(this.v1, new yd(frameLayout2, (byte) 0));
        this.v1.setVisibility(4);
        long j = this.B1;
        c1 c1Var = this.C1;
        if (j == 0) {
            c1Var.run();
        } else {
            ul.f3(c1Var, j);
        }
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [int, short] */
    @Override // wd
    public final void t(long j) {
        if (isShowing()) {
            return;
        }
        this.B1 = (int) j;
        show();
    }

    public final ViewGroup w() {
        return (ViewGroup) v(getContext()).getWindow().getDecorView();
    }
}
