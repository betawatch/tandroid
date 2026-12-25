// default package

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class c8b extends GestureDetector.SimpleOnGestureListener {
    public final /* synthetic */ View a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ d8b c;
    public final /* synthetic */ nn0 d;

    public c8b(nn0 nn0Var, View view, ArrayList arrayList, d8b d8bVar) {
        this.d = nn0Var;
        this.a = view;
        this.b = arrayList;
        this.c = d8bVar;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        View view = this.a;
        int scrollY = view.getScrollY() + y;
        int paddingLeft = x - view.getPaddingLeft();
        int paddingTop = scrollY - view.getPaddingTop();
        nn0 nn0Var = this.d;
        int i = paddingLeft - nn0Var.b;
        int i2 = paddingTop - nn0Var.c;
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            if (((z7b) obj).getBounds().contains(i, i2)) {
                nn0Var.a = true;
                return true;
            }
        }
        return false;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        nn0 nn0Var = this.d;
        if (nn0Var.a) {
            View view = this.a;
            view.playSoundEffect(0);
            nn0Var.a = false;
            int x = (int) motionEvent.getX();
            int scrollY = view.getScrollY() + ((int) motionEvent.getY());
            int paddingLeft = x - view.getPaddingLeft();
            int paddingTop = scrollY - view.getPaddingTop();
            int i = paddingLeft - nn0Var.b;
            int i2 = paddingTop - nn0Var.c;
            ArrayList arrayList = this.b;
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                z7b z7bVar = (z7b) obj;
                if (z7bVar.getBounds().contains(i, i2)) {
                    this.c.g(z7bVar, i, i2);
                    return true;
                }
            }
        }
        return false;
    }
}
