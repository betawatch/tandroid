// default package

import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class fa7 extends View {
    public final ArrayList a;
    public final int b;
    public final ViewGroup c;
    public final da7 d;

    public fa7(ViewGroup viewGroup, int i) {
        super(viewGroup.getContext());
        this.a = new ArrayList();
        this.d = new da7(this, (byte) 0);
        this.c = viewGroup;
        this.b = i;
    }

    public final void a() {
        ArrayList arrayList = this.a;
        boolean isEmpty = arrayList.isEmpty();
        da7 da7Var = this.d;
        int i = this.b;
        if (isEmpty && getVisibility() != 8) {
            uv7.f(i).e.remove(da7Var);
            uv7.f(i).d(da7Var);
        } else {
            if (arrayList.isEmpty() || getVisibility() == 0) {
                return;
            }
            uv7.f(i).e.remove(da7Var);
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
            ((ea7) arrayList.get(i)).a(canvas);
        }
    }
}
