// default package

import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class jg7 extends View {
    public final ArrayList a;
    public final int b;
    public final ViewGroup c;
    public final o47 d;

    public jg7(ViewGroup viewGroup, int i) {
        super(viewGroup.getContext());
        this.a = new ArrayList();
        this.d = new o47(this, (byte) 5);
        this.c = viewGroup;
        this.b = i;
    }

    public final void a() {
        ArrayList arrayList = this.a;
        boolean isEmpty = arrayList.isEmpty();
        o47 o47Var = this.d;
        int i = this.b;
        if (isEmpty && getVisibility() != 8) {
            q28.f(i).e.remove(o47Var);
            q28.f(i).d(o47Var);
        } else {
            if (arrayList.isEmpty() || getVisibility() == 0) {
                return;
            }
            q28.f(i).e.remove(o47Var);
            setVisibility(0);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        ArrayList arrayList = this.a;
        if (arrayList.isEmpty()) {
            return;
        }
        for (int i = 0; i < arrayList.size(); i++) {
            ((ig7) arrayList.get(i)).a(canvas);
        }
    }
}
