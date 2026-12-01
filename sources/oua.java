// default package

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class oua extends GestureDetector.SimpleOnGestureListener {
    public final /* synthetic */ View a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ pua c;
    public final /* synthetic */ yk0 d;

    public oua(yk0 yk0Var, View view, ArrayList arrayList, pua puaVar) {
        this.d = yk0Var;
        this.a = view;
        this.b = arrayList;
        this.c = puaVar;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        View view = this.a;
        int scrollY = view.getScrollY() + y;
        int paddingLeft = x - view.getPaddingLeft();
        int paddingTop = scrollY - view.getPaddingTop();
        yk0 yk0Var = this.d;
        int i = paddingLeft - yk0Var.b;
        int i2 = paddingTop - yk0Var.c;
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            if (((lua) obj).getBounds().contains(i, i2)) {
                yk0Var.a = true;
                return true;
            }
        }
        return false;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        yk0 yk0Var = this.d;
        if (yk0Var.a) {
            View view = this.a;
            view.playSoundEffect(0);
            yk0Var.a = false;
            int x = (int) motionEvent.getX();
            int scrollY = view.getScrollY() + ((int) motionEvent.getY());
            int paddingLeft = x - view.getPaddingLeft();
            int paddingTop = scrollY - view.getPaddingTop();
            int i = paddingLeft - yk0Var.b;
            int i2 = paddingTop - yk0Var.c;
            ArrayList arrayList = this.b;
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                lua luaVar = (lua) obj;
                if (luaVar.getBounds().contains(i, i2)) {
                    this.c.e(luaVar, i, i2);
                    return true;
                }
            }
        }
        return false;
    }
}
