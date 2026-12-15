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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class je extends de {
    public static final int[] v1 = {R.attr.windowEnterAnimation, R.attr.windowExitAnimation};
    public int l1;
    public int m1;
    public FrameLayout n1;
    public View o1;
    public View p1;
    public DialogInterface.OnShowListener q1;
    public DialogInterface.OnDismissListener r1;
    public boolean s1;
    public short t1;
    public final c1 u1;

    public je(int i, rxb rxbVar, Context context) {
        super(i, rxbVar, context);
        this.s1 = false;
        this.t1 = (short) 0;
        this.u1 = new c1(this, (byte) 11);
    }

    public static Activity t(Context context) {
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextThemeWrapper) {
            return t(((ContextThemeWrapper) context).getBaseContext());
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0054  */
    @Override // de, android.app.Dialog, android.content.DialogInterface
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dismiss() {
        Animation animation;
        if (!isShowing() || this.s1) {
            return;
        }
        this.s1 = true;
        bm.r(this.u1);
        if (this.n1.getVisibility() != 0) {
            u().removeView(this.n1);
            return;
        }
        int i = this.m1;
        if (i != 0 && i != -1) {
            try {
                animation = AnimationUtils.loadAnimation(getContext(), i);
            } catch (Resources.NotFoundException e) {
                zf4.g(e, true);
            }
            this.o1.clearAnimation();
            if (animation == null) {
                animation.setAnimationListener(new he(this, (byte) 0));
                this.o1.startAnimation(animation);
            } else {
                this.o1.animate().cancel();
                this.o1.animate().setDuration(300L).alpha(0.0f).start();
            }
            this.p1.animate().setListener(null).cancel();
            this.p1.animate().setDuration(300L).alpha(0.0f).setListener(new ge(this, (byte) 1)).start();
        }
        animation = null;
        this.o1.clearAnimation();
        if (animation == null) {
        }
        this.p1.animate().setListener(null).cancel();
        this.p1.animate().setDuration(300L).alpha(0.0f).setListener(new ge(this, (byte) 1)).start();
    }

    @Override // de, android.app.Dialog
    public final boolean isShowing() {
        return (u().indexOfChild(this.n1) == -1 || this.s1) ? false : true;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [int, short] */
    @Override // de
    public final void r(long j) {
        if (isShowing()) {
            return;
        }
        this.t1 = (int) j;
        show();
    }

    @Override // android.app.Dialog
    public final void setOnDismissListener(DialogInterface.OnDismissListener onDismissListener) {
        this.r1 = onDismissListener;
    }

    @Override // android.app.Dialog
    public final void setOnShowListener(DialogInterface.OnShowListener onShowListener) {
        this.q1 = onShowListener;
    }

    @Override // de, android.app.Dialog
    public final void show() {
        TypedValue typedValue = new TypedValue();
        getContext().getTheme().resolveAttribute(R.attr.windowAnimationStyle, typedValue, true);
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(typedValue.resourceId, v1);
        this.l1 = obtainStyledAttributes.getResourceId(0, -1);
        this.m1 = obtainStyledAttributes.getResourceId(1, -1);
        obtainStyledAttributes.recycle();
        this.k0 = true;
        View g = g(false);
        this.o1 = g;
        g.setClickable(true);
        WindowManager.LayoutParams attributes = getWindow().getAttributes();
        FrameLayout frameLayout = new FrameLayout(getContext());
        frameLayout.setOnClickListener(new k1(this, (byte) 8));
        View view = new View(getContext());
        this.p1 = view;
        view.setBackgroundColor(vxb.p1(attributes.dimAmount, -16777216));
        frameLayout.addView(this.p1, new FrameLayout.LayoutParams(-1, -1));
        FrameLayout frameLayout2 = new FrameLayout(getContext());
        frameLayout2.addView(this.o1, new FrameLayout.LayoutParams(-1, -2, 17));
        frameLayout.addView(frameLayout2, new FrameLayout.LayoutParams(attributes.width, -2, 17));
        this.n1 = frameLayout;
        u().addView(this.n1);
        FrameLayout frameLayout3 = this.n1;
        WeakHashMap weakHashMap = jrc.a;
        zqc.c(frameLayout3);
        brc.i(this.n1, new fe(frameLayout2, (byte) 0));
        this.n1.setVisibility(4);
        long j = this.t1;
        c1 c1Var = this.u1;
        if (j == 0) {
            c1Var.run();
        } else {
            bm.g3(c1Var, j);
        }
    }

    public final ViewGroup u() {
        return (ViewGroup) t(getContext()).getWindow().getDecorView();
    }
}
