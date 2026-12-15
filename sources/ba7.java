// default package

import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class ba7 extends View {
    public final ArrayList a;
    public final int b;
    public final ViewGroup c;
    public final f86 d;

    public ba7(ViewGroup viewGroup, int i) {
        super(viewGroup.getContext());
        this.a = new ArrayList();
        this.d = new f86(this, (byte) 29);
        this.c = viewGroup;
        this.b = i;
    }

    public final void a() {
        ArrayList arrayList = this.a;
        boolean isEmpty = arrayList.isEmpty();
        f86 f86Var = this.d;
        int i = this.b;
        if (isEmpty && getVisibility() != 8) {
            rv7.f(i).e.remove(f86Var);
            rv7.f(i).d(f86Var);
        } else {
            if (arrayList.isEmpty() || getVisibility() == 0) {
                return;
            }
            rv7.f(i).e.remove(f86Var);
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
            ((aa7) arrayList.get(i)).a(canvas);
        }
    }
}
