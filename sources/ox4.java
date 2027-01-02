// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ox4 extends View {
    public final /* synthetic */ sx4 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ox4(sx4 sx4Var, Context context) {
        super(context);
        this.a = sx4Var;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int M;
        int size = View.MeasureSpec.getSize(i);
        int i3 = sx4.U1;
        sx4 sx4Var = this.a;
        ArrayList arrayList = sx4Var.m1;
        pv pvVar = sx4Var.q1;
        int measuredHeight = pvVar.getMeasuredHeight();
        int i4 = 0;
        if (measuredHeight > 0) {
            if (arrayList.isEmpty()) {
                M = 0;
            } else {
                M = pm.M(44.0f) * (arrayList.size() + 1);
            }
            i4 = Math.max(0, (((measuredHeight + sx4Var.C1) - pvVar.getPaddingTop()) - M) - pvVar.getPaddingBottom());
        }
        setMeasuredDimension(size, i4);
    }
}
