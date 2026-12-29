// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class rz5 extends ch9 {
    public final /* synthetic */ byte i3;
    public int j3;
    public final /* synthetic */ Object k3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rz5(byte b, Context context, Object obj) {
        super(context, null);
        this.i3 = b;
        this.k3 = obj;
    }

    @Override // ch9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        yab yabVar;
        byte b = this.i3;
        Object obj = this.k3;
        switch (b) {
            case 0:
                c06 c06Var = (c06) obj;
                rz5 rz5Var = c06Var.O1;
                if (this.j3 != View.MeasureSpec.getSize(i2)) {
                    this.j3 = View.MeasureSpec.getSize(i2);
                    c06Var.T1 = true;
                    rz5Var.setPadding(0, 0, 0, 0);
                    c06Var.T1 = false;
                    measure(i, View.MeasureSpec.makeMeasureSpec(i2, TLObject.FLAG_31));
                    int measuredHeight = getMeasuredHeight();
                    int i3 = this.j3;
                    int i4 = (int) ((i3 / 5.0f) * 2.0f);
                    if (i4 < nm.M(60.0f) + (i3 - measuredHeight)) {
                        i4 = this.j3 - measuredHeight;
                    }
                    c06Var.T1 = true;
                    rz5Var.setPadding(0, i4, 0, 0);
                    c06Var.T1 = false;
                    measure(i, View.MeasureSpec.makeMeasureSpec(i2, TLObject.FLAG_31));
                }
                super.onMeasure(i, i2);
                break;
            default:
                super.onMeasure(i, i2);
                if (this.j3 != getMeasuredHeight() && (yabVar = ((sbb) obj).a0) != null) {
                    yabVar.f();
                }
                this.j3 = getMeasuredHeight();
                break;
        }
    }

    @Override // ch9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        switch (this.i3) {
            case 0:
                if (!((c06) this.k3).T1) {
                    super.requestLayout();
                    break;
                }
                break;
            default:
                super.requestLayout();
                break;
        }
    }
}
