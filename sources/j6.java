// default package

import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import org.telegram.ui.ActionBar.ActionBarLayout;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ActionBarLayout b;

    public /* synthetic */ j6(ActionBarLayout actionBarLayout, byte b) {
        this.a = b;
        this.b = actionBarLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ActionBarLayout actionBarLayout = this.b;
        switch (b) {
            case 0:
                actionBarLayout.invalidate();
                break;
            case 1:
                actionBarLayout.requestLayout();
                actionBarLayout.s.requestLayout();
                actionBarLayout.w.requestLayout();
                actionBarLayout.x.requestLayout();
                break;
            case 2:
                Drawable drawable = ActionBarLayout.z1;
                if (actionBarLayout.a && actionBarLayout.getLastFragment() != null && actionBarLayout.s.getChildCount() == 0) {
                    boolean z = g31.a;
                    pj4.g(new RuntimeException(TextUtils.join(", ", actionBarLayout.s1)), true);
                    actionBarLayout.V(true, true);
                    break;
                }
                break;
            case 3:
                Drawable drawable2 = ActionBarLayout.z1;
                actionBarLayout.D(false);
                break;
            case 4:
                Drawable drawable3 = ActionBarLayout.z1;
                actionBarLayout.D(false);
                break;
            default:
                Drawable drawable4 = ActionBarLayout.z1;
                actionBarLayout.L0.setVisibility(8);
                break;
        }
    }
}
