// default package

import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class b77 extends View {
    public final ArrayList a;
    public final int b;
    public final ViewGroup c;
    public final ac6 d;

    public b77(ViewGroup viewGroup, int i) {
        super(viewGroup.getContext());
        this.a = new ArrayList();
        this.d = new ac6(this, (byte) 24);
        this.c = viewGroup;
        this.b = i;
    }

    public final void a() {
        ArrayList arrayList = this.a;
        boolean isEmpty = arrayList.isEmpty();
        ac6 ac6Var = this.d;
        int i = this.b;
        if (isEmpty && getVisibility() != 8) {
            nr7.f(i).e.remove(ac6Var);
            nr7.f(i).d(ac6Var);
        } else {
            if (arrayList.isEmpty() || getVisibility() == 0) {
                return;
            }
            nr7.f(i).e.remove(ac6Var);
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
            ((a77) arrayList.get(i)).a(canvas);
        }
    }
}
