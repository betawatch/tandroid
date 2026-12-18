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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ke extends ee {
    public static final int[] y1 = {R.attr.windowEnterAnimation, R.attr.windowExitAnimation};
    public int o1;
    public int p1;
    public FrameLayout q1;
    public View r1;
    public View s1;
    public DialogInterface.OnShowListener t1;
    public DialogInterface.OnDismissListener u1;
    public boolean v1;
    public short w1;
    public final b1 x1;

    public ke(int i, f6c f6cVar, Context context) {
        super(i, f6cVar, context);
        this.v1 = false;
        this.w1 = (short) 0;
        this.x1 = new b1(this, (byte) 11);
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
    @Override // ee, android.app.Dialog, android.content.DialogInterface
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dismiss() {
        Animation animation;
        if (!isShowing() || this.v1) {
            return;
        }
        this.v1 = true;
        cm.r(this.x1);
        if (this.q1.getVisibility() != 0) {
            u().removeView(this.q1);
            return;
        }
        int i = this.p1;
        if (i != 0 && i != -1) {
            try {
                animation = AnimationUtils.loadAnimation(getContext(), i);
            } catch (Resources.NotFoundException e) {
                pj4.g(e, true);
            }
            this.r1.clearAnimation();
            if (animation == null) {
                animation.setAnimationListener(new ie(this, (byte) 0));
                this.r1.startAnimation(animation);
            } else {
                this.r1.animate().cancel();
                this.r1.animate().setDuration(300L).alpha(0.0f).start();
            }
            this.s1.animate().setListener(null).cancel();
            this.s1.animate().setDuration(300L).alpha(0.0f).setListener(new he(this, (byte) 1)).start();
        }
        animation = null;
        this.r1.clearAnimation();
        if (animation == null) {
        }
        this.s1.animate().setListener(null).cancel();
        this.s1.animate().setDuration(300L).alpha(0.0f).setListener(new he(this, (byte) 1)).start();
    }

    @Override // ee, android.app.Dialog
    public final boolean isShowing() {
        return (u().indexOfChild(this.q1) == -1 || this.v1) ? false : true;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [int, short] */
    @Override // ee
    public final void r(long j) {
        if (isShowing()) {
            return;
        }
        this.w1 = (int) j;
        show();
    }

    @Override // android.app.Dialog
    public final void setOnDismissListener(DialogInterface.OnDismissListener onDismissListener) {
        this.u1 = onDismissListener;
    }

    @Override // android.app.Dialog
    public final void setOnShowListener(DialogInterface.OnShowListener onShowListener) {
        this.t1 = onShowListener;
    }

    @Override // ee, android.app.Dialog
    public final void show() {
        TypedValue typedValue = new TypedValue();
        getContext().getTheme().resolveAttribute(R.attr.windowAnimationStyle, typedValue, true);
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(typedValue.resourceId, y1);
        this.o1 = obtainStyledAttributes.getResourceId(0, -1);
        this.p1 = obtainStyledAttributes.getResourceId(1, -1);
        obtainStyledAttributes.recycle();
        this.n0 = true;
        View g = g(false);
        this.r1 = g;
        g.setClickable(true);
        WindowManager.LayoutParams attributes = getWindow().getAttributes();
        FrameLayout frameLayout = new FrameLayout(getContext());
        frameLayout.setOnClickListener(new j1(this, (byte) 8));
        View view = new View(getContext());
        this.s1 = view;
        view.setBackgroundColor(j6c.p1(attributes.dimAmount, -16777216));
        frameLayout.addView(this.s1, new FrameLayout.LayoutParams(-1, -1));
        FrameLayout frameLayout2 = new FrameLayout(getContext());
        frameLayout2.addView(this.r1, new FrameLayout.LayoutParams(-1, -2, 17));
        frameLayout.addView(frameLayout2, new FrameLayout.LayoutParams(attributes.width, -2, 17));
        this.q1 = frameLayout;
        u().addView(this.q1);
        FrameLayout frameLayout3 = this.q1;
        WeakHashMap weakHashMap = c2d.a;
        s1d.c(frameLayout3);
        u1d.i(this.q1, new ge(frameLayout2, (byte) 0));
        this.q1.setVisibility(4);
        long j = this.w1;
        b1 b1Var = this.x1;
        if (j == 0) {
            b1Var.run();
        } else {
            cm.g3(b1Var, j);
        }
    }

    public final ViewGroup u() {
        return (ViewGroup) t(getContext()).getWindow().getDecorView();
    }
}
