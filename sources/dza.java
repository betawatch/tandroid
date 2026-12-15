// default package

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class dza extends GestureDetector.SimpleOnGestureListener {
    public final /* synthetic */ View a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ eza c;
    public final /* synthetic */ xl0 d;

    public dza(xl0 xl0Var, View view, ArrayList arrayList, eza ezaVar) {
        this.d = xl0Var;
        this.a = view;
        this.b = arrayList;
        this.c = ezaVar;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        View view = this.a;
        int scrollY = view.getScrollY() + y;
        int paddingLeft = x - view.getPaddingLeft();
        int paddingTop = scrollY - view.getPaddingTop();
        xl0 xl0Var = this.d;
        int i = paddingLeft - xl0Var.b;
        int i2 = paddingTop - xl0Var.c;
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            if (((zya) obj).getBounds().contains(i, i2)) {
                xl0Var.a = true;
                return true;
            }
        }
        return false;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        xl0 xl0Var = this.d;
        if (xl0Var.a) {
            View view = this.a;
            view.playSoundEffect(0);
            xl0Var.a = false;
            int x = (int) motionEvent.getX();
            int scrollY = view.getScrollY() + ((int) motionEvent.getY());
            int paddingLeft = x - view.getPaddingLeft();
            int paddingTop = scrollY - view.getPaddingTop();
            int i = paddingLeft - xl0Var.b;
            int i2 = paddingTop - xl0Var.c;
            ArrayList arrayList = this.b;
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                zya zyaVar = (zya) obj;
                if (zyaVar.getBounds().contains(i, i2)) {
                    this.c.e(zyaVar, i, i2);
                    return true;
                }
            }
        }
        return false;
    }
}
