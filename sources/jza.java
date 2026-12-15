// default package

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class jza extends GestureDetector.SimpleOnGestureListener {
    public final /* synthetic */ View a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ kza c;
    public final /* synthetic */ xl0 d;

    public jza(xl0 xl0Var, View view, ArrayList arrayList, kza kzaVar) {
        this.d = xl0Var;
        this.a = view;
        this.b = arrayList;
        this.c = kzaVar;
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
            if (((fza) obj).getBounds().contains(i, i2)) {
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
                fza fzaVar = (fza) obj;
                if (fzaVar.getBounds().contains(i, i2)) {
                    this.c.e(fzaVar, i, i2);
                    return true;
                }
            }
        }
        return false;
    }
}
