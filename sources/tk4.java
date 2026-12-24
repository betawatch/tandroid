// default package

import android.content.Context;
import android.graphics.Paint;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class tk4 extends ai9 {
    public final Context c;
    public final /* synthetic */ vk4 d;

    public tk4(vk4 vk4Var, Context context) {
        this.d = vk4Var;
        this.c = context;
    }

    @Override // ai9
    public final boolean D(cj9 cj9Var) {
        return false;
    }

    @Override // gi9
    public final int b() {
        vk4 vk4Var = this.d;
        if (vk4Var.f.isEmpty()) {
            return 0;
        }
        return ((int) Math.ceil(r0.size() / vk4Var.s)) + (!vk4Var.O ? 1 : 0);
    }

    @Override // gi9
    public final int d(int i) {
        vk4 vk4Var = this.d;
        return i < ((int) Math.ceil((double) (((float) vk4Var.f.size()) / ((float) vk4Var.s)))) ? 0 : 1;
    }

    @Override // gi9
    public final void t(cj9 cj9Var, int i) {
        vk4 vk4Var = this.d;
        nk4 nk4Var = vk4Var.T;
        ArrayList arrayList = vk4Var.f;
        int i2 = cj9Var.f;
        View view = cj9Var.a;
        if (i2 != 0) {
            if (i2 != 3) {
                if (i2 == 1) {
                    int ceil = (int) Math.ceil(arrayList.size() / vk4Var.s);
                    byte b = vk4Var.s;
                    ((po4) view).w = b - ((ceil * b) - arrayList.size());
                    return;
                }
                return;
            }
            ii3 ii3Var = (ii3) view;
            ii3Var.s2 = i != b() - 1;
            fc7 fc7Var = (fc7) arrayList.get(i);
            boolean z = ii3Var.getMessage() != null && ii3Var.getMessage().i1() == fc7Var.i1();
            ii3Var.O = vk4Var.q0;
            ii3Var.c0(fc7.E0(fc7Var.k), fc7Var, fc7Var.k.date, false, false);
            if (!vk4Var.p0.m()) {
                ii3Var.b0(false, z);
                return;
            }
            int i1 = fc7Var.i1();
            nk4Var.a = fc7.E0(fc7Var.k);
            nk4Var.b = i1;
            ii3Var.b0(vk4Var.p0.b(nk4Var), z);
            return;
        }
        oua ouaVar = (oua) view;
        ouaVar.setItemsCount(vk4Var.s);
        ouaVar.setIsFirst(i == 0);
        int i3 = 0;
        while (true) {
            byte b2 = vk4Var.s;
            if (i3 >= b2) {
                ouaVar.requestLayout();
                return;
            }
            int i4 = (b2 * i) + i3;
            if (i4 < arrayList.size()) {
                fc7 fc7Var2 = (fc7) arrayList.get(i4);
                ouaVar.c(i3, arrayList.indexOf(fc7Var2), fc7Var2);
                if (vk4Var.p0.m()) {
                    int i12 = fc7Var2.i1();
                    nk4Var.a = fc7.E0(fc7Var2.k);
                    nk4Var.b = i12;
                    ouaVar.b(i3, vk4Var.p0.b(nk4Var), true);
                } else {
                    ouaVar.b(i3, false, true);
                }
            } else {
                ouaVar.c(i3, i4, null);
            }
            i3++;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v10, types: [ik4, po4] */
    @Override // gi9
    public final cj9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        byte b = 2;
        Context context = this.c;
        if (i == 0) {
            oua ouaVar = new oua(context);
            Paint paint = new Paint();
            ouaVar.n = paint;
            ouaVar.s = znc.t0;
            ouaVar.r = true;
            paint.setColor(p0c.v0(null, p0c.ui, false));
            ouaVar.b = new fc7[6];
            ouaVar.a = new lua[6];
            ouaVar.c = new int[6];
            for (int i2 = 0; i2 < 6; i2++) {
                ouaVar.a[i2] = new lua(ouaVar, context);
                ouaVar.addView(ouaVar.a[i2]);
                ouaVar.a[i2].setVisibility(4);
                ouaVar.a[i2].setTag(Integer.valueOf(i2));
                ouaVar.a[i2].setOnClickListener(new wsa(ouaVar, b));
                ouaVar.a[i2].setOnLongClickListener(new yt(ouaVar, (byte) 17));
            }
            ouaVar.setDelegate(new d65(this));
            frameLayout = ouaVar;
        } else if (i != 2) {
            ?? ik4Var = new ik4((byte) 1, context, this);
            ik4Var.setIsSingleCell(true);
            ik4Var.setViewType(2);
            frameLayout = ik4Var;
        } else {
            FrameLayout ec5Var = new ec5(context, null);
            ec5Var.setBackgroundColor(p0c.v0(null, p0c.Y6, false) & (-218103809));
            frameLayout = ec5Var;
        }
        return j47.h(frameLayout, frameLayout, -1, -2);
    }
}
