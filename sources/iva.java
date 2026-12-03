// default package

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class iva extends GestureDetector.SimpleOnGestureListener {
    public final /* synthetic */ View a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ jva c;
    public final /* synthetic */ ll0 d;

    public iva(ll0 ll0Var, View view, ArrayList arrayList, jva jvaVar) {
        this.d = ll0Var;
        this.a = view;
        this.b = arrayList;
        this.c = jvaVar;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        View view = this.a;
        int scrollY = view.getScrollY() + y;
        int paddingLeft = x - view.getPaddingLeft();
        int paddingTop = scrollY - view.getPaddingTop();
        ll0 ll0Var = this.d;
        int i = paddingLeft - ll0Var.b;
        int i2 = paddingTop - ll0Var.c;
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            if (((fva) obj).getBounds().contains(i, i2)) {
                ll0Var.a = true;
                return true;
            }
        }
        return false;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        ll0 ll0Var = this.d;
        if (ll0Var.a) {
            View view = this.a;
            view.playSoundEffect(0);
            ll0Var.a = false;
            int x = (int) motionEvent.getX();
            int scrollY = view.getScrollY() + ((int) motionEvent.getY());
            int paddingLeft = x - view.getPaddingLeft();
            int paddingTop = scrollY - view.getPaddingTop();
            int i = paddingLeft - ll0Var.b;
            int i2 = paddingTop - ll0Var.c;
            ArrayList arrayList = this.b;
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                fva fvaVar = (fva) obj;
                if (fvaVar.getBounds().contains(i, i2)) {
                    this.c.d(fvaVar, i, i2);
                    return true;
                }
            }
        }
        return false;
    }
}
