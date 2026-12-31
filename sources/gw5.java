// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class gw5 extends rb9 {
    public final /* synthetic */ byte i3;
    public int j3;
    public final /* synthetic */ Object k3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gw5(byte b, Context context, Object obj) {
        super(context, null);
        this.i3 = b;
        this.k3 = obj;
    }

    @Override // rb9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        a4b a4bVar;
        byte b = this.i3;
        Object obj = this.k3;
        switch (b) {
            case 0:
                qw5 qw5Var = (qw5) obj;
                gw5 gw5Var = qw5Var.O1;
                if (this.j3 != View.MeasureSpec.getSize(i2)) {
                    this.j3 = View.MeasureSpec.getSize(i2);
                    qw5Var.T1 = true;
                    gw5Var.setPadding(0, 0, 0, 0);
                    qw5Var.T1 = false;
                    measure(i, View.MeasureSpec.makeMeasureSpec(i2, TLObject.FLAG_31));
                    int measuredHeight = getMeasuredHeight();
                    int i3 = this.j3;
                    int i4 = (int) ((i3 / 5.0f) * 2.0f);
                    if (i4 < pm.M(60.0f) + (i3 - measuredHeight)) {
                        i4 = this.j3 - measuredHeight;
                    }
                    qw5Var.T1 = true;
                    gw5Var.setPadding(0, i4, 0, 0);
                    qw5Var.T1 = false;
                    measure(i, View.MeasureSpec.makeMeasureSpec(i2, TLObject.FLAG_31));
                }
                super.onMeasure(i, i2);
                break;
            default:
                super.onMeasure(i, i2);
                if (this.j3 != getMeasuredHeight() && (a4bVar = ((t4b) obj).a0) != null) {
                    a4bVar.f();
                }
                this.j3 = getMeasuredHeight();
                break;
        }
    }

    @Override // rb9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        switch (this.i3) {
            case 0:
                if (!((qw5) this.k3).T1) {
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
