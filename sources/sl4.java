// default package

import android.content.Context;
import android.graphics.Paint;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class sl4 extends jf9 {
    public final Context c;
    public final /* synthetic */ ul4 d;

    public sl4(ul4 ul4Var, Context context) {
        this.d = ul4Var;
        this.c = context;
    }

    @Override // jf9
    public final boolean D(kg9 kg9Var) {
        return false;
    }

    @Override // of9
    public final int b() {
        ul4 ul4Var = this.d;
        if (ul4Var.f.isEmpty()) {
            return 0;
        }
        return ((int) Math.ceil(r0.size() / ul4Var.s)) + (!ul4Var.R ? 1 : 0);
    }

    @Override // of9
    public final int d(int i) {
        ul4 ul4Var = this.d;
        return i < ((int) Math.ceil((double) (((float) ul4Var.f.size()) / ((float) ul4Var.s)))) ? 0 : 1;
    }

    @Override // of9
    public final void t(kg9 kg9Var, int i) {
        ul4 ul4Var = this.d;
        nl4 nl4Var = ul4Var.W;
        ArrayList arrayList = ul4Var.f;
        int i2 = kg9Var.f;
        View view = kg9Var.a;
        if (i2 != 0) {
            if (i2 != 3) {
                if (i2 == 1) {
                    int ceil = (int) Math.ceil(arrayList.size() / ul4Var.s);
                    byte b = ul4Var.s;
                    ((kp4) view).w = b - ((ceil * b) - arrayList.size());
                    return;
                }
                return;
            }
            xi3 xi3Var = (xi3) view;
            xi3Var.w2 = i != b() - 1;
            xa7 xa7Var = (xa7) arrayList.get(i);
            boolean z = xi3Var.getMessage() != null && xi3Var.getMessage().j1() == xa7Var.j1();
            xi3Var.R = ul4Var.t0;
            xi3Var.d0(xa7.E0(xa7Var.k), xa7Var, xa7Var.k.date, false, false);
            if (!ul4Var.s0.q()) {
                xi3Var.c0(false, z);
                return;
            }
            int j1 = xa7Var.j1();
            nl4Var.a = xa7.E0(xa7Var.k);
            nl4Var.b = j1;
            xi3Var.c0(ul4Var.s0.b(nl4Var), z);
            return;
        }
        yqa yqaVar = (yqa) view;
        yqaVar.setItemsCount(ul4Var.s);
        yqaVar.setIsFirst(i == 0);
        int i3 = 0;
        while (true) {
            byte b2 = ul4Var.s;
            if (i3 >= b2) {
                yqaVar.requestLayout();
                return;
            }
            int i4 = (b2 * i) + i3;
            if (i4 < arrayList.size()) {
                xa7 xa7Var2 = (xa7) arrayList.get(i4);
                yqaVar.c(i3, arrayList.indexOf(xa7Var2), xa7Var2);
                if (ul4Var.s0.q()) {
                    int j12 = xa7Var2.j1();
                    nl4Var.a = xa7.E0(xa7Var2.k);
                    nl4Var.b = j12;
                    yqaVar.b(i3, ul4Var.s0.b(nl4Var), true);
                } else {
                    yqaVar.b(i3, false, true);
                }
            } else {
                yqaVar.c(i3, i4, null);
            }
            i3++;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v10, types: [il4, kp4] */
    @Override // of9
    public final kg9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        Context context = this.c;
        if (i == 0) {
            yqa yqaVar = new yqa(context);
            Paint paint = new Paint();
            yqaVar.n = paint;
            yqaVar.s = b6f.w0;
            yqaVar.r = true;
            paint.setColor(aje.v0(null, aje.ui, false));
            yqaVar.b = new xa7[6];
            yqaVar.a = new vqa[6];
            yqaVar.c = new int[6];
            for (int i2 = 0; i2 < 6; i2++) {
                yqaVar.a[i2] = new vqa(yqaVar, context);
                yqaVar.addView(yqaVar.a[i2]);
                yqaVar.a[i2].setVisibility(4);
                yqaVar.a[i2].setTag(Integer.valueOf(i2));
                yqaVar.a[i2].setOnClickListener(new dja(yqaVar, (byte) 4));
                yqaVar.a[i2].setOnLongClickListener(new ku(yqaVar, (byte) 18));
            }
            yqaVar.setDelegate(new mk4(this));
            frameLayout = yqaVar;
        } else if (i != 2) {
            ?? il4Var = new il4((byte) 1, context, this);
            il4Var.setIsSingleCell(true);
            il4Var.setViewType(2);
            frameLayout = il4Var;
        } else {
            FrameLayout id5Var = new id5(context, null);
            id5Var.setBackgroundColor(aje.v0(null, aje.Y6, false) & (-218103809));
            frameLayout = id5Var;
        }
        return ss6.i(frameLayout, frameLayout, -1, -2);
    }
}
