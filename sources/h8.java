// default package

import android.content.Context;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import java.util.Calendar;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.FiltersSetupActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h8 implements View.OnTouchListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ h8(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        int i;
        int i2;
        String M0;
        int i3;
        int i4;
        int i5;
        int i6;
        c76 c76Var;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                o8 o8Var = (o8) obj2;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) obj;
                if (motionEvent.getAction() == 0) {
                    Drawable backgroundDrawable = actionBarPopupWindow$ActionBarPopupWindowLayout.getBackgroundDrawable();
                    RectF rectF = an.P;
                    rectF.set(backgroundDrawable.getBounds());
                    rectF.offset(actionBarPopupWindow$ActionBarPopupWindowLayout.getX(), actionBarPopupWindow$ActionBarPopupWindowLayout.getY());
                    if (!rectF.contains(motionEvent.getX(), motionEvent.getY())) {
                        o8Var.dismiss();
                        return true;
                    }
                }
                return false;
            case 1:
                x40 x40Var = (x40) obj2;
                z40 z40Var = (z40) obj;
                if (motionEvent.getAction() == 0) {
                    y40 y40Var = x40Var.n;
                    y40Var.z1.s(y40Var.q1.W(z40Var));
                }
                return false;
            case 2:
                f14 f14Var = (f14) obj2;
                bp5 bp5Var = (bp5) obj;
                if (motionEvent.getAction() == 0) {
                    i14 i14Var = f14Var.f;
                    i14Var.c.s(i14Var.b.W(bp5Var));
                }
                return false;
            case 3:
                g34 g34Var = (g34) obj2;
                g13 e = g13.e();
                cw cwVar = g34Var.b;
                c34 c34Var = g34Var.f;
                x34 x34Var = g34Var.r;
                int i7 = x34.B1;
                return e.i(motionEvent, cwVar, (t) obj, c34Var, x34Var.K0);
            case 4:
                h54 h54Var = (h54) obj2;
                return g13.e().i(motionEvent, h54Var.p1, (t92) obj, h54Var.G1, h54Var.K0);
            case 5:
                wp4 wp4Var = (wp4) obj2;
                sp4 sp4Var = (sp4) obj;
                if (motionEvent.getAction() == 0) {
                    FiltersSetupActivity filtersSetupActivity = wp4Var.e;
                    filtersSetupActivity.c.s(filtersSetupActivity.a.W(sp4Var));
                }
                return false;
            case 6:
                rg8 rg8Var = (rg8) obj2;
                Context context = (Context) obj;
                if (rg8Var.getParentActivity() == null) {
                    return false;
                }
                if (motionEvent.getAction() != 1) {
                    return true;
                }
                Calendar calendar = Calendar.getInstance();
                calendar.get(1);
                calendar.get(2);
                calendar.get(5);
                try {
                    EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) view;
                    int intValue = ((Integer) editTextBoldCursor.getTag()).intValue();
                    if (intValue == 8) {
                        i2 = 0;
                        M0 = oo6.M0(2131747032, null);
                        i3 = 20;
                        i = 0;
                    } else {
                        i = -120;
                        i2 = -18;
                        M0 = oo6.M0(2131747033, null);
                        i3 = 0;
                    }
                    String[] split = editTextBoldCursor.getText().toString().split("\\.");
                    if (split.length == 3) {
                        i4 = Utilities.z(split[0]).intValue();
                        i6 = Utilities.z(split[1]).intValue();
                        i5 = Utilities.z(split[2]).intValue();
                    } else {
                        i4 = -1;
                        i5 = -1;
                        i6 = -1;
                    }
                    AlertDialog$Builder w = dl.w(context, i, i3, i2, i4, i6, i5, M0, intValue == 8, new wg((Object) rg8Var, intValue, (Object) editTextBoldCursor, (byte) 13));
                    if (intValue == 8) {
                        w.g(oo6.M0(2131747030, null), new rt6(rg8Var, editTextBoldCursor, (byte) 18));
                    }
                    rg8Var.showDialog(w.a);
                    return true;
                } catch (Exception e2) {
                    lk4.g(e2, true);
                    return true;
                }
            case 7:
                qce qceVar = (qce) obj2;
                amb ambVar = (amb) obj;
                if (motionEvent.getAction() == 0 && (c76Var = qceVar.k3) != null) {
                    c76Var.s(qceVar.W(ambVar));
                }
                return false;
            default:
                return ((vxb) obj2).g((if9) obj, motionEvent);
        }
    }
}
