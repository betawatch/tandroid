// default package

import android.content.Context;
import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class qx8 extends zbc {
    public static final /* synthetic */ int b = 0;

    static {
        zbc.h(new qx8());
    }

    @Override // zbc
    public final void b(View view, acc accVar, boolean z, jdc jdcVar, odc odcVar) {
        v86 v86Var = (v86) view;
        v86Var.setGravity(accVar.A);
        Object obj = accVar.I;
        if (obj instanceof Integer) {
            int intValue = ((Integer) obj).intValue();
            Object obj2 = accVar.H;
            vsb.X(v86Var, intValue, obj2 instanceof trb ? (trb) obj2 : null);
        } else {
            usb usbVar = vsb.a;
            v86Var.setTag(R.id.theme_bind, null);
            v86Var.setTextColor((int) accVar.C);
        }
        v86Var.setTextSize(1, accVar.B);
        v86Var.setTypeface(accVar.r ? hl.o() : null);
        int i = accVar.i;
        v86Var.setPadding(i, 0, i, accVar.k);
        v86Var.setText(accVar.m);
    }

    @Override // zbc
    public final View d(Context context, ra9 ra9Var, int i, trb trbVar) {
        return new c21(context, null, (byte) 7);
    }
}
