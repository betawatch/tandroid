// default package

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class aya extends GestureDetector.SimpleOnGestureListener {
    public final /* synthetic */ View a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ bya c;
    public final /* synthetic */ wl0 d;

    public aya(wl0 wl0Var, View view, ArrayList arrayList, bya byaVar) {
        this.d = wl0Var;
        this.a = view;
        this.b = arrayList;
        this.c = byaVar;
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
            if (((wxa) obj).getBounds().contains(i, i2)) {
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
                wxa wxaVar = (wxa) obj;
                if (wxaVar.getBounds().contains(i, i2)) {
                    this.c.j(wxaVar, i, i2);
                    return true;
                }
            }
        }
        return false;
    }
}
