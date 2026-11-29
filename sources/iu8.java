// default package

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class iu8 extends View {
    public int a;
    public int b;
    public final /* synthetic */ lu8 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iu8(lu8 lu8Var, Context context) {
        super(context);
        this.c = lu8Var;
        this.a = 0;
        this.b = 0;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int i3 = this.b;
        ProfileActivity profileActivity = this.c.e;
        if (i3 != profileActivity.a.getMeasuredHeight()) {
            this.a = 0;
        }
        this.b = profileActivity.a.getMeasuredHeight();
        int childCount = profileActivity.a.getChildCount();
        if (childCount != profileActivity.d.e.O2) {
            setMeasuredDimension(profileActivity.a.getMeasuredWidth(), this.a);
            return;
        }
        int i4 = 0;
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = profileActivity.a.getChildAt(i5);
            profileActivity.a.getClass();
            int S = RecyclerView.S(childAt);
            if (S >= 0 && S != profileActivity.D3) {
                i4 += profileActivity.a.getChildAt(i5).getMeasuredHeight();
            }
        }
        View view = profileActivity.fragmentView;
        int measuredHeight = (((view == null ? 0 : view.getMeasuredHeight()) - a.getCurrentActionBarHeight()) - hm.m) - i4;
        if (measuredHeight > profileActivity.e2()) {
            measuredHeight = 0;
        }
        int i6 = measuredHeight > 0 ? measuredHeight : 0;
        int measuredWidth = profileActivity.a.getMeasuredWidth();
        this.a = i6;
        setMeasuredDimension(measuredWidth, i6);
    }
}
