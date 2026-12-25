// default package

import android.content.Context;
import android.graphics.Paint;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class tp4 extends tn9 {
    public final Context c;
    public final /* synthetic */ vp4 d;

    public tp4(vp4 vp4Var, Context context) {
        this.d = vp4Var;
        this.c = context;
    }

    @Override // tn9
    public final boolean D(vo9 vo9Var) {
        return false;
    }

    @Override // zn9
    public final int b() {
        vp4 vp4Var = this.d;
        if (vp4Var.f.isEmpty()) {
            return 0;
        }
        return ((int) Math.ceil(r0.size() / vp4Var.s)) + (!vp4Var.R ? 1 : 0);
    }

    @Override // zn9
    public final int d(int i) {
        vp4 vp4Var = this.d;
        return i < ((int) Math.ceil((double) (((float) vp4Var.f.size()) / ((float) vp4Var.s)))) ? 0 : 1;
    }

    @Override // zn9
    public final void t(vo9 vo9Var, int i) {
        vp4 vp4Var = this.d;
        mp4 mp4Var = vp4Var.W;
        ArrayList arrayList = vp4Var.f;
        int i2 = vo9Var.f;
        View view = vo9Var.a;
        if (i2 != 0) {
            if (i2 != 3) {
                if (i2 == 1) {
                    int ceil = (int) Math.ceil(arrayList.size() / vp4Var.s);
                    byte b = vp4Var.s;
                    ((nt4) view).w = b - ((ceil * b) - arrayList.size());
                    return;
                }
                return;
            }
            am3 am3Var = (am3) view;
            am3Var.v2 = i != b() - 1;
            qh7 qh7Var = (qh7) arrayList.get(i);
            boolean z = am3Var.getMessage() != null && am3Var.getMessage().i1() == qh7Var.i1();
            am3Var.R = vp4Var.t0;
            am3Var.b0(qh7.E0(qh7Var.k), qh7Var, qh7Var.k.date, false, false);
            if (!vp4Var.s0.r()) {
                am3Var.a0(false, z);
                return;
            }
            int i1 = qh7Var.i1();
            mp4Var.a = qh7.E0(qh7Var.k);
            mp4Var.b = i1;
            am3Var.a0(vp4Var.s0.b(mp4Var), z);
            return;
        }
        e1b e1bVar = (e1b) view;
        e1bVar.setItemsCount(vp4Var.s);
        e1bVar.setIsFirst(i == 0);
        int i3 = 0;
        while (true) {
            byte b2 = vp4Var.s;
            if (i3 >= b2) {
                e1bVar.requestLayout();
                return;
            }
            int i4 = (b2 * i) + i3;
            if (i4 < arrayList.size()) {
                qh7 qh7Var2 = (qh7) arrayList.get(i4);
                e1bVar.c(i3, arrayList.indexOf(qh7Var2), qh7Var2);
                if (vp4Var.s0.r()) {
                    int i12 = qh7Var2.i1();
                    mp4Var.a = qh7.E0(qh7Var2.k);
                    mp4Var.b = i12;
                    e1bVar.b(i3, vp4Var.s0.b(mp4Var), true);
                } else {
                    e1bVar.b(i3, false, true);
                }
            } else {
                e1bVar.c(i3, i4, null);
            }
            i3++;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v7, types: [hp4, nt4] */
    @Override // zn9
    public final vo9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        Context context = this.c;
        if (i == 0) {
            e1b e1bVar = new e1b(context);
            Paint paint = new Paint();
            e1bVar.n = paint;
            e1bVar.s = yuc.w0;
            e1bVar.r = true;
            paint.setColor(d7c.v0(null, d7c.ui, false));
            e1bVar.b = new qh7[6];
            e1bVar.a = new b1b[6];
            e1bVar.c = new int[6];
            for (int i2 = 0; i2 < 6; i2++) {
                e1bVar.a[i2] = new b1b(e1bVar, context);
                e1bVar.addView(e1bVar.a[i2]);
                e1bVar.a[i2].setVisibility(4);
                e1bVar.a[i2].setTag(Integer.valueOf(i2));
                e1bVar.a[i2].setOnClickListener(new usa(e1bVar, (byte) 4));
                e1bVar.a[i2].setOnLongClickListener(new av(e1bVar, (byte) 18));
            }
            e1bVar.setDelegate(new sp4(this, (byte) 0));
            frameLayout = e1bVar;
        } else if (i != 2) {
            ?? hp4Var = new hp4((byte) 1, context, this);
            hp4Var.setIsSingleCell(true);
            hp4Var.setViewType(2);
            frameLayout = hp4Var;
        } else {
            FrameLayout rh5Var = new rh5(context, null);
            rh5Var.setBackgroundColor(d7c.v0(null, d7c.Y6, false) & (-218103809));
            frameLayout = rh5Var;
        }
        return jz6.h(frameLayout, frameLayout, -1, -2);
    }
}
