// default package

import android.view.View;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class bs extends td9 implements nt7 {
    public ArrayList f3;
    public g96 g3;
    public int h3;

    public final void F1() {
        ArrayList arrayList = this.f3;
        arrayList.clear();
        arrayList.addAll(Arrays.asList(n66.values()));
        if (kh7.s1(this.h3).N3()) {
            int i = 0;
            while (i < arrayList.size()) {
                if (((n66) arrayList.get(i)).e) {
                    arrayList.remove(i);
                    i--;
                }
                i++;
            }
        }
        getAdapter().f();
        c0();
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            if (i0f.a((n66) arrayList.get(i2))) {
                this.g3.g1(i2, pl.M(16.0f));
                return;
            }
        }
    }

    @Override // nt7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == rt7.m5) {
            F1();
        }
    }

    @Override // td9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        rt7.e().b(this, rt7.m5);
    }

    @Override // td9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        rt7.e().n(this, rt7.m5);
    }

    @Override // td9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }

    @Override // td9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        c0();
    }
}
