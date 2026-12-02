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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f8 implements View.OnTouchListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ f8(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        boolean z;
        int i;
        int i2;
        String M0;
        int i3;
        int i4;
        int i5;
        int i6;
        nx5 nx5Var;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                m8 m8Var = (m8) obj2;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) obj;
                if (motionEvent.getAction() == 0) {
                    Drawable backgroundDrawable = actionBarPopupWindow$ActionBarPopupWindowLayout.getBackgroundDrawable();
                    RectF rectF = gl.P;
                    rectF.set(backgroundDrawable.getBounds());
                    rectF.offset(actionBarPopupWindow$ActionBarPopupWindowLayout.getX(), actionBarPopupWindow$ActionBarPopupWindowLayout.getY());
                    if (!rectF.contains(motionEvent.getX(), motionEvent.getY())) {
                        m8Var.dismiss();
                        return true;
                    }
                }
                return false;
            case 1:
                r20 r20Var = (r20) obj2;
                t20 t20Var = (t20) obj;
                if (motionEvent.getAction() == 0) {
                    s20 s20Var = r20Var.n;
                    s20Var.w1.s(s20Var.n1.U(t20Var));
                }
                return false;
            case 2:
                yv3 yv3Var = (yv3) obj2;
                ag5 ag5Var = (ag5) obj;
                if (motionEvent.getAction() == 0) {
                    bw3 bw3Var = yv3Var.f;
                    bw3Var.c.s(bw3Var.b.U(ag5Var));
                }
                return false;
            case 3:
                rx3 rx3Var = (rx3) obj2;
                vx2 e = vx2.e();
                eu euVar = rx3Var.b;
                ox3 ox3Var = rx3Var.f;
                iy3 iy3Var = rx3Var.r;
                int i7 = iy3.y1;
                return e.i(motionEvent, euVar, (u) obj, ox3Var, iy3Var.H0);
            case 4:
                tz3 tz3Var = (tz3) obj2;
                return vx2.e().i(motionEvent, tz3Var.m1, (i72) obj, tz3Var.D1, tz3Var.H0);
            case 5:
                ij4 ij4Var = (ij4) obj2;
                ej4 ej4Var = (ej4) obj;
                if (motionEvent.getAction() == 0) {
                    FiltersSetupActivity filtersSetupActivity = ij4Var.e;
                    filtersSetupActivity.c.s(filtersSetupActivity.a.U(ej4Var));
                }
                return false;
            case 6:
                l58 l58Var = (l58) obj2;
                Context context = (Context) obj;
                if (l58Var.getParentActivity() == null) {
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
                        try {
                            i2 = 0;
                            M0 = ue6.M0(2131747181, null);
                            i3 = 20;
                            i = 0;
                        } catch (Exception e2) {
                            e = e2;
                            z = true;
                            zd4.g(e, z);
                            return z;
                        }
                    } else {
                        i = -120;
                        i2 = -18;
                        M0 = ue6.M0(2131747182, null);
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
                    byte b2 = 13;
                    AlertDialog$Builder w = ij.w(context, i, i3, i2, i4, i6, i5, M0, intValue == 8, new af(l58Var, intValue, editTextBoldCursor, b2));
                    if (intValue == 8) {
                        w.g(ue6.M0(2131747179, null), new wp6(l58Var, editTextBoldCursor, b2));
                    }
                    l58Var.showDialog(w.a);
                    return true;
                } catch (Exception e3) {
                    e = e3;
                    z = true;
                }
            case 7:
                vec vecVar = (vec) obj2;
                r8b r8bVar = (r8b) obj;
                if (motionEvent.getAction() == 0 && (nx5Var = vecVar.h3) != null) {
                    nx5Var.s(vecVar.U(r8bVar));
                }
                return false;
            default:
                return ((dkb) obj2).g((l89) obj, motionEvent);
        }
    }
}
