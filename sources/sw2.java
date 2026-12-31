// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class sw2 implements View.OnClickListener {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ ww2 c;

    public sw2(ww2 ww2Var, ArrayList arrayList, boolean z) {
        this.c = ww2Var;
        this.a = arrayList;
        this.b = z;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        zw2 zw2Var = this.c.a;
        if (zw2Var.w != null) {
            int intValue = ((Integer) view.getTag()).intValue();
            ArrayList arrayList = this.a;
            if (((Integer) arrayList.get(intValue)).intValue() == 0 || ((Integer) arrayList.get(intValue)).intValue() == 6) {
                xw2 xw2Var = zw2Var.l;
                if (xw2Var != null) {
                    TLRPC.Document document = zw2Var.W;
                    String str = zw2Var.Y;
                    boolean z = true;
                    Object obj = zw2Var.b0;
                    if (((Integer) arrayList.get(intValue)).intValue() != 0) {
                        z = false;
                    }
                    xw2Var.y(document, str, obj, z, 0, 0);
                }
            } else if (((Integer) arrayList.get(intValue)).intValue() == 1) {
                xw2 xw2Var2 = zw2Var.l;
                if (xw2Var2 != null) {
                    xw2Var2.z(zw2Var.a0, zw2Var.i);
                }
            } else if (((Integer) arrayList.get(intValue)).intValue() == 2) {
                cw6.e0(zw2Var.r).d(2, zw2Var.b0, zw2Var.W, (int) (System.currentTimeMillis() / 1000), this.b);
            } else if (((Integer) arrayList.get(intValue)).intValue() == 3) {
                TLRPC.Document document2 = zw2Var.W;
                Object obj2 = zw2Var.b0;
                String str2 = zw2Var.Y;
                xw2 xw2Var3 = zw2Var.l;
                if (xw2Var3 == null) {
                    return;
                } else {
                    sk.J(zw2Var.w, xw2Var3.a(), new zu((Object) xw2Var3, (Object) document2, str2, obj2, (byte) 8));
                }
            } else if (((Integer) arrayList.get(intValue)).intValue() == 4) {
                cw6.e0(zw2Var.r).d(0, zw2Var.b0, zw2Var.W, (int) (System.currentTimeMillis() / 1000), true);
            } else if (((Integer) arrayList.get(intValue)).intValue() == 5) {
                zw2Var.l.k1(zw2Var.X);
            } else if (((Integer) arrayList.get(intValue)).intValue() == 7) {
                zw2Var.l.F(zw2Var.W);
            } else if (((Integer) arrayList.get(intValue)).intValue() == 8) {
                zw2Var.l.T0(zw2Var.W);
            }
            zw2Var.d();
        }
    }
}
