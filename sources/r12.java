// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class r12 extends View {
    public final /* synthetic */ byte a = 0;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;

    public r12(ViewGroup viewGroup, int i) {
        super(viewGroup.getContext());
        this.c = new ArrayList();
        this.e = new gb6(this, (byte) 22);
        this.d = viewGroup;
        this.b = i;
    }

    public final void a() {
        gb6 gb6Var = (gb6) this.e;
        ArrayList arrayList = (ArrayList) this.c;
        boolean isEmpty = arrayList.isEmpty();
        int i = this.b;
        if (isEmpty && getVisibility() != 8) {
            ep7.f(i).e.remove(gb6Var);
            ep7.f(i).d(gb6Var);
        } else {
            if (arrayList.isEmpty() || getVisibility() == 0) {
                return;
            }
            ep7.f(i).e.remove(gb6Var);
            setVisibility(0);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                k25 k25Var = (k25) this.d;
                kqb kqbVar = (kqb) obj;
                int i = this.b;
                k25Var.b(pqb.p1(0.5f, pqb.v0(i, kqbVar)));
                k25Var.draw(canvas);
                k25 k25Var2 = (k25) this.e;
                k25Var2.b(pqb.p1(0.95f, pqb.v0(i, kqbVar)));
                k25Var2.draw(canvas);
                break;
            default:
                ArrayList arrayList = (ArrayList) obj;
                if (!arrayList.isEmpty()) {
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        ((z47) arrayList.get(i2)).a(canvas);
                    }
                    break;
                }
                break;
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 0:
                super.onSizeChanged(i, i2, i3, i4);
                int i5 = gl.m;
                k25 k25Var = (k25) this.d;
                k25Var.c(gl.M(12.0f) + i5, 0);
                k25Var.setBounds(0, 0, i, gl.M(52.0f) + i5);
                k25 k25Var2 = (k25) this.e;
                k25Var2.c(i5 / 3, 0);
                k25Var2.setBounds(0, 0, i, i5);
                break;
            default:
                super.onSizeChanged(i, i2, i3, i4);
                break;
        }
    }

    public r12(int i, kqb kqbVar, Context context) {
        super(context);
        this.d = new k25(2);
        this.e = new k25(2);
        this.c = kqbVar;
        this.b = i;
    }
}
