// default package

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class g1b extends GestureDetector.SimpleOnGestureListener {
    public final /* synthetic */ View a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ h1b c;
    public final /* synthetic */ wl0 d;

    public g1b(wl0 wl0Var, View view, ArrayList arrayList, h1b h1bVar) {
        this.d = wl0Var;
        this.a = view;
        this.b = arrayList;
        this.c = h1bVar;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        View view = this.a;
        int scrollY = view.getScrollY() + y;
        int paddingLeft = x - view.getPaddingLeft();
        int paddingTop = scrollY - view.getPaddingTop();
        wl0 wl0Var = this.d;
        int i = paddingLeft - wl0Var.b;
        int i2 = paddingTop - wl0Var.c;
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            if (((d1b) obj).getBounds().contains(i, i2)) {
                wl0Var.a = true;
                return true;
            }
        }
        return false;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        wl0 wl0Var = this.d;
        if (wl0Var.a) {
            View view = this.a;
            view.playSoundEffect(0);
            wl0Var.a = false;
            int x = (int) motionEvent.getX();
            int scrollY = view.getScrollY() + ((int) motionEvent.getY());
            int paddingLeft = x - view.getPaddingLeft();
            int paddingTop = scrollY - view.getPaddingTop();
            int i = paddingLeft - wl0Var.b;
            int i2 = paddingTop - wl0Var.c;
            ArrayList arrayList = this.b;
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                d1b d1bVar = (d1b) obj;
                if (d1bVar.getBounds().contains(i, i2)) {
                    this.c.f(d1bVar, i, i2);
                    return true;
                }
            }
        }
        return false;
    }
}
