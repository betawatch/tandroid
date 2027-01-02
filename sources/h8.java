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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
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
        zv5 zv5Var;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                o8 o8Var = (o8) obj2;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) obj;
                if (motionEvent.getAction() == 0) {
                    Drawable backgroundDrawable = actionBarPopupWindow$ActionBarPopupWindowLayout.getBackgroundDrawable();
                    RectF rectF = pm.P;
                    rectF.set(backgroundDrawable.getBounds());
                    rectF.offset(actionBarPopupWindow$ActionBarPopupWindowLayout.getX(), actionBarPopupWindow$ActionBarPopupWindowLayout.getY());
                    if (!rectF.contains(motionEvent.getX(), motionEvent.getY())) {
                        o8Var.dismiss();
                        return true;
                    }
                }
                return false;
            case 1:
                c40 c40Var = (c40) obj2;
                e40 e40Var = (e40) obj;
                if (motionEvent.getAction() == 0) {
                    d40 d40Var = (d40) c40Var.r;
                    d40Var.z1.s(d40Var.q1.W(e40Var));
                }
                return false;
            case 2:
                v62 v62Var = (v62) obj2;
                xe5 xe5Var = (xe5) obj;
                if (motionEvent.getAction() == 0) {
                    gv3 gv3Var = (gv3) v62Var.h;
                    gv3Var.c.s(gv3Var.b.W(xe5Var));
                }
                return false;
            case 3:
                bx3 bx3Var = (bx3) obj2;
                aw2 e = aw2.e();
                pv pvVar = bx3Var.b;
                cj2 cj2Var = bx3Var.f;
                sx3 sx3Var = bx3Var.r;
                int i7 = sx3.B1;
                return e.i(motionEvent, pvVar, (t) obj, cj2Var, sx3Var.K0);
            case 4:
                wy3 wy3Var = (wy3) obj2;
                return aw2.e().i(motionEvent, wy3Var.p1, (d62) obj, wy3Var.G1, wy3Var.K0);
            case 5:
                z71 z71Var = (z71) obj2;
                uh4 uh4Var = (uh4) obj;
                if (motionEvent.getAction() == 0) {
                    FiltersSetupActivity filtersSetupActivity = (FiltersSetupActivity) z71Var.f;
                    filtersSetupActivity.c.s(filtersSetupActivity.a.W(uh4Var));
                }
                return false;
            case 6:
                i48 i48Var = (i48) obj2;
                Context context = (Context) obj;
                if (i48Var.getParentActivity() == null) {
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
                        M0 = md6.M0(2131746999, null);
                        i3 = 20;
                        i = 0;
                    } else {
                        i = -120;
                        i2 = -18;
                        M0 = md6.M0(2131747000, null);
                        i3 = 0;
                    }
                    String[] split = editTextBoldCursor.getText().toString().split("\\.");
                    if (split.length == 3) {
                        i4 = Utilities.A(split[0]).intValue();
                        i6 = Utilities.A(split[1]).intValue();
                        i5 = Utilities.A(split[2]).intValue();
                    } else {
                        i4 = -1;
                        i5 = -1;
                        i6 = -1;
                    }
                    AlertDialog$Builder w = sk.w(context, i, i3, i2, i4, i6, i5, M0, intValue == 8, new xg((Object) i48Var, intValue, (Object) editTextBoldCursor, (byte) 13));
                    if (intValue == 8) {
                        w.g(md6.M0(2131746997, null), new fi6(i48Var, editTextBoldCursor, (byte) 18));
                    }
                    i48Var.showDialog(w.a);
                    return true;
                } catch (Exception e2) {
                    xc4.g(e2, true);
                    return true;
                }
            case 7:
                ogf ogfVar = (ogf) obj2;
                j1b j1bVar = (j1b) obj;
                if (motionEvent.getAction() == 0 && (zv5Var = ogfVar.k3) != null) {
                    zv5Var.s(ogfVar.W(j1bVar));
                }
                return false;
            default:
                return ((tcb) obj2).g((k09) obj, motionEvent);
        }
    }
}
