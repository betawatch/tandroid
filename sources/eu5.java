// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class eu5 extends a89 {
    public final /* synthetic */ byte i3;
    public int j3;
    public final /* synthetic */ Object k3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ eu5(byte b, Context context, Object obj) {
        super(context, null);
        this.i3 = b;
        this.k3 = obj;
    }

    @Override // a89, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        bza bzaVar;
        byte b = this.i3;
        Object obj = this.k3;
        switch (b) {
            case 0:
                ou5 ou5Var = (ou5) obj;
                eu5 eu5Var = ou5Var.O1;
                if (this.j3 != View.MeasureSpec.getSize(i2)) {
                    this.j3 = View.MeasureSpec.getSize(i2);
                    ou5Var.T1 = true;
                    eu5Var.setPadding(0, 0, 0, 0);
                    ou5Var.T1 = false;
                    measure(i, View.MeasureSpec.makeMeasureSpec(i2, TLObject.FLAG_31));
                    int measuredHeight = getMeasuredHeight();
                    int i3 = this.j3;
                    int i4 = (int) ((i3 / 5.0f) * 2.0f);
                    if (i4 < pm.M(60.0f) + (i3 - measuredHeight)) {
                        i4 = this.j3 - measuredHeight;
                    }
                    ou5Var.T1 = true;
                    eu5Var.setPadding(0, i4, 0, 0);
                    ou5Var.T1 = false;
                    measure(i, View.MeasureSpec.makeMeasureSpec(i2, TLObject.FLAG_31));
                }
                super.onMeasure(i, i2);
                break;
            default:
                super.onMeasure(i, i2);
                if (this.j3 != getMeasuredHeight() && (bzaVar = ((tza) obj).a0) != null) {
                    bzaVar.f();
                }
                this.j3 = getMeasuredHeight();
                break;
        }
    }

    @Override // a89, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        switch (this.i3) {
            case 0:
                if (!((ou5) this.k3).T1) {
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
