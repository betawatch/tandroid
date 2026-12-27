// default package

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class u8b extends GestureDetector.SimpleOnGestureListener {
    public final /* synthetic */ View a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ v8b c;
    public final /* synthetic */ kn0 d;

    public u8b(kn0 kn0Var, View view, ArrayList arrayList, v8b v8bVar) {
        this.d = kn0Var;
        this.a = view;
        this.b = arrayList;
        this.c = v8bVar;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        View view = this.a;
        int scrollY = view.getScrollY() + y;
        int paddingLeft = x - view.getPaddingLeft();
        int paddingTop = scrollY - view.getPaddingTop();
        kn0 kn0Var = this.d;
        int i = paddingLeft - kn0Var.b;
        int i2 = paddingTop - kn0Var.c;
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            if (((r8b) obj).getBounds().contains(i, i2)) {
                kn0Var.a = true;
                return true;
            }
        }
        return false;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        kn0 kn0Var = this.d;
        if (kn0Var.a) {
            View view = this.a;
            view.playSoundEffect(0);
            kn0Var.a = false;
            int x = (int) motionEvent.getX();
            int scrollY = view.getScrollY() + ((int) motionEvent.getY());
            int paddingLeft = x - view.getPaddingLeft();
            int paddingTop = scrollY - view.getPaddingTop();
            int i = paddingLeft - kn0Var.b;
            int i2 = paddingTop - kn0Var.c;
            ArrayList arrayList = this.b;
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                r8b r8bVar = (r8b) obj;
                if (r8bVar.getBounds().contains(i, i2)) {
                    this.c.i(r8bVar, i, i2);
                    return true;
                }
            }
        }
        return false;
    }
}
