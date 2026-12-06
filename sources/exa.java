// default package

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class exa extends GestureDetector.SimpleOnGestureListener {
    public final /* synthetic */ View a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ fxa c;
    public final /* synthetic */ rl0 d;

    public exa(rl0 rl0Var, View view, ArrayList arrayList, fxa fxaVar) {
        this.d = rl0Var;
        this.a = view;
        this.b = arrayList;
        this.c = fxaVar;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        View view = this.a;
        int scrollY = view.getScrollY() + y;
        int paddingLeft = x - view.getPaddingLeft();
        int paddingTop = scrollY - view.getPaddingTop();
        rl0 rl0Var = this.d;
        int i = paddingLeft - rl0Var.b;
        int i2 = paddingTop - rl0Var.c;
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            if (((axa) obj).getBounds().contains(i, i2)) {
                rl0Var.a = true;
                return true;
            }
        }
        return false;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        rl0 rl0Var = this.d;
        if (rl0Var.a) {
            View view = this.a;
            view.playSoundEffect(0);
            rl0Var.a = false;
            int x = (int) motionEvent.getX();
            int scrollY = view.getScrollY() + ((int) motionEvent.getY());
            int paddingLeft = x - view.getPaddingLeft();
            int paddingTop = scrollY - view.getPaddingTop();
            int i = paddingLeft - rl0Var.b;
            int i2 = paddingTop - rl0Var.c;
            ArrayList arrayList = this.b;
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                axa axaVar = (axa) obj;
                if (axaVar.getBounds().contains(i, i2)) {
                    this.c.e(axaVar, i, i2);
                    return true;
                }
            }
        }
        return false;
    }
}
