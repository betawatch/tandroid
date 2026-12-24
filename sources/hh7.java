// default package

import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class hh7 extends View {
    public final ArrayList a;
    public final int b;
    public final ViewGroup c;
    public final j57 d;

    public hh7(ViewGroup viewGroup, int i) {
        super(viewGroup.getContext());
        this.a = new ArrayList();
        this.d = new j57(this, (byte) 5);
        this.c = viewGroup;
        this.b = i;
    }

    public final void a() {
        ArrayList arrayList = this.a;
        boolean isEmpty = arrayList.isEmpty();
        j57 j57Var = this.d;
        int i = this.b;
        if (isEmpty && getVisibility() != 8) {
            j38.f(i).e.remove(j57Var);
            j38.f(i).d(j57Var);
        } else {
            if (arrayList.isEmpty() || getVisibility() == 0) {
                return;
            }
            j38.f(i).e.remove(j57Var);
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
            ((gh7) arrayList.get(i)).a(canvas);
        }
    }
}
