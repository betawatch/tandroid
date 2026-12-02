// default package

import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class u77 extends View {
    public final ArrayList a;
    public final int b;
    public final ViewGroup c;
    public final qc6 d;

    public u77(ViewGroup viewGroup, int i) {
        super(viewGroup.getContext());
        this.a = new ArrayList();
        this.d = new qc6(this, (byte) 25);
        this.c = viewGroup;
        this.b = i;
    }

    public final void a() {
        ArrayList arrayList = this.a;
        boolean isEmpty = arrayList.isEmpty();
        qc6 qc6Var = this.d;
        int i = this.b;
        if (isEmpty && getVisibility() != 8) {
            es7.f(i).e.remove(qc6Var);
            es7.f(i).d(qc6Var);
        } else {
            if (arrayList.isEmpty() || getVisibility() == 0) {
                return;
            }
            es7.f(i).e.remove(qc6Var);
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
            ((t77) arrayList.get(i)).a(canvas);
        }
    }
}
