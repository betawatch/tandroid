// default package

import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class gb7 extends View {
    public final ArrayList a;
    public final int b;
    public final ViewGroup c;
    public final v86 d;

    public gb7(ViewGroup viewGroup, int i) {
        super(viewGroup.getContext());
        this.a = new ArrayList();
        this.d = new v86(this, (byte) 29);
        this.c = viewGroup;
        this.b = i;
    }

    public final void a() {
        ArrayList arrayList = this.a;
        boolean isEmpty = arrayList.isEmpty();
        v86 v86Var = this.d;
        int i = this.b;
        if (isEmpty && getVisibility() != 8) {
            xw7.f(i).e.remove(v86Var);
            xw7.f(i).d(v86Var);
        } else {
            if (arrayList.isEmpty() || getVisibility() == 0) {
                return;
            }
            xw7.f(i).e.remove(v86Var);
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
            ((fb7) arrayList.get(i)).a(canvas);
        }
    }
}
