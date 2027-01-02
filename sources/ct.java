// default package

import android.view.View;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ct extends a89 implements fq7 {
    public ArrayList i3;
    public h66 j3;
    public int k3;

    public final void I1() {
        ArrayList arrayList = this.i3;
        arrayList.clear();
        arrayList.addAll(Arrays.asList(p36.values()));
        if (rd7.w1(this.k3).R3()) {
            int i = 0;
            while (i < arrayList.size()) {
                if (((p36) arrayList.get(i)).e) {
                    arrayList.remove(i);
                    i--;
                }
                i++;
            }
        }
        getAdapter().f();
        e0();
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            if (e2i.a((p36) arrayList.get(i2))) {
                this.j3.g1(i2, pm.M(16.0f));
                return;
            }
        }
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == jq7.q5) {
            I1();
        }
    }

    @Override // a89, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        jq7.e().b(this, jq7.q5);
    }

    @Override // a89, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        jq7.e().n(this, jq7.q5);
    }

    @Override // a89, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }

    @Override // a89, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        e0();
    }
}
