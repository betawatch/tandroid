// default package

import android.content.Context;
import android.graphics.Paint;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class ck4 extends sd9 {
    public final Context c;
    public final /* synthetic */ ek4 d;

    public ck4(ek4 ek4Var, Context context) {
        this.d = ek4Var;
        this.c = context;
    }

    @Override // sd9
    public final boolean D(ue9 ue9Var) {
        return false;
    }

    @Override // yd9
    public final int b() {
        ek4 ek4Var = this.d;
        if (ek4Var.f.isEmpty()) {
            return 0;
        }
        return ((int) Math.ceil(r0.size() / ek4Var.s)) + (!ek4Var.O ? 1 : 0);
    }

    @Override // yd9
    public final int d(int i) {
        ek4 ek4Var = this.d;
        return i < ((int) Math.ceil((double) (((float) ek4Var.f.size()) / ((float) ek4Var.s)))) ? 0 : 1;
    }

    @Override // yd9
    public final void t(ue9 ue9Var, int i) {
        ek4 ek4Var = this.d;
        wj4 wj4Var = ek4Var.T;
        ArrayList arrayList = ek4Var.f;
        int i2 = ue9Var.f;
        View view = ue9Var.a;
        if (i2 != 0) {
            if (i2 != 3) {
                if (i2 == 1) {
                    int ceil = (int) Math.ceil(arrayList.size() / ek4Var.s);
                    byte b = ek4Var.s;
                    ((vn4) view).w = b - ((ceil * b) - arrayList.size());
                    return;
                }
                return;
            }
            mh3 mh3Var = (mh3) view;
            mh3Var.t2 = i != b() - 1;
            e97 e97Var = (e97) arrayList.get(i);
            boolean z = mh3Var.getMessage() != null && mh3Var.getMessage().f1() == e97Var.f1();
            mh3Var.P = ek4Var.q0;
            mh3Var.e0(e97.B0(e97Var.k), e97Var, e97Var.k.date, false, false);
            if (!ek4Var.p0.A0()) {
                mh3Var.d0(false, z);
                return;
            }
            int f1 = e97Var.f1();
            wj4Var.a = e97.B0(e97Var.k);
            wj4Var.b = f1;
            mh3Var.d0(ek4Var.p0.f(wj4Var), z);
            return;
        }
        gqa gqaVar = (gqa) view;
        gqaVar.setItemsCount(ek4Var.s);
        gqaVar.setIsFirst(i == 0);
        int i3 = 0;
        while (true) {
            byte b2 = ek4Var.s;
            if (i3 >= b2) {
                gqaVar.requestLayout();
                return;
            }
            int i4 = (b2 * i) + i3;
            if (i4 < arrayList.size()) {
                e97 e97Var2 = (e97) arrayList.get(i4);
                gqaVar.c(i3, arrayList.indexOf(e97Var2), e97Var2);
                if (ek4Var.p0.A0()) {
                    int f12 = e97Var2.f1();
                    wj4Var.a = e97.B0(e97Var2.k);
                    wj4Var.b = f12;
                    gqaVar.b(i3, ek4Var.p0.f(wj4Var), true);
                } else {
                    gqaVar.b(i3, false, true);
                }
            } else {
                gqaVar.c(i3, i4, null);
            }
            i3++;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v10, types: [rj4, vn4] */
    @Override // yd9
    public final ue9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        Context context = this.c;
        if (i == 0) {
            gqa gqaVar = new gqa(context);
            Paint paint = new Paint();
            gqaVar.n = paint;
            gqaVar.s = nic.t0;
            gqaVar.r = true;
            paint.setColor(lvb.w0(null, lvb.Ci, false));
            gqaVar.b = new e97[6];
            gqaVar.a = new cqa[6];
            gqaVar.c = new int[6];
            for (int i2 = 0; i2 < 6; i2++) {
                gqaVar.a[i2] = new cqa(gqaVar, context);
                gqaVar.addView(gqaVar.a[i2]);
                gqaVar.a[i2].setVisibility(4);
                gqaVar.a[i2].setTag(Integer.valueOf(i2));
                gqaVar.a[i2].setOnClickListener(new au8(gqaVar, (byte) 28));
                gqaVar.a[i2].setOnLongClickListener(new mt(gqaVar, (byte) 17));
            }
            gqaVar.setDelegate(new ap3(this));
            frameLayout = gqaVar;
        } else if (i != 2) {
            ?? rj4Var = new rj4((byte) 1, context, this);
            rj4Var.setIsSingleCell(true);
            rj4Var.setViewType(2);
            frameLayout = rj4Var;
        } else {
            FrameLayout q95Var = new q95(context, null);
            q95Var.setBackgroundColor(lvb.w0(null, lvb.e7, false) & (-218103809));
            frameLayout = q95Var;
        }
        return wx6.h(frameLayout, frameLayout, -1, -2);
    }
}
