// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class od2 extends pn9 {
    public final zc i3;
    public boolean j3;
    public final Paint k3;
    public final /* synthetic */ pd2 l3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public od2(pd2 pd2Var, Context context) {
        super(context, null);
        this.l3 = pd2Var;
        this.j3 = false;
        this.k3 = new Paint(1);
        zc zcVar = new zc(this, (byte) 3);
        this.i3 = zcVar;
        setAdapter(zcVar);
        setLayoutManager(new vh6());
        setOnItemClickListener(new nd2(this));
        new c76(new i40(this, (byte) 4)).h(this);
    }

    public final void I1(uec uecVar, boolean z, boolean z2) {
        uec uecVar2;
        int min;
        pd2 pd2Var = this.l3;
        ArrayList arrayList = pd2Var.R;
        int i = 0;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            if (arrayList.get(i2) == uecVar) {
                int i3 = i2 + 1;
                if (i2 < 0 || i2 >= arrayList.size() || (uecVar2 = (uec) arrayList.get(i2)) == null) {
                    return;
                }
                int i4 = -1;
                if (uecVar2.active != z) {
                    uecVar2.active = z;
                    if (z) {
                        int i5 = 0;
                        while (true) {
                            if (i5 >= arrayList.size()) {
                                i5 = -1;
                                break;
                            } else if (!((uec) arrayList.get(i5)).active) {
                                break;
                            } else {
                                i5++;
                            }
                        }
                        if (i5 >= 0) {
                            min = Math.max(0, i5 - 1);
                            i4 = min + 1;
                        }
                    } else {
                        int i6 = -1;
                        for (int i7 = 0; i7 < arrayList.size(); i7++) {
                            if (((uec) arrayList.get(i7)).active) {
                                i6 = i7;
                            }
                        }
                        if (i6 >= 0) {
                            min = Math.min(arrayList.size() - 1, i6 + 1);
                            i4 = min + 1;
                        }
                    }
                }
                int i8 = 0;
                while (true) {
                    if (i8 >= getChildCount()) {
                        break;
                    }
                    View childAt = getChildAt(i8);
                    if (RecyclerView.U(childAt) == i3) {
                        if (z2) {
                            an.E3(childAt);
                        }
                        if (childAt instanceof ph1) {
                            ph1 ph1Var = (ph1) childAt;
                            ph1Var.setLoading(pd2Var.T.contains(uecVar2.username));
                            uec uecVar3 = ph1Var.w;
                            if (uecVar3 != null) {
                                ph1Var.a(uecVar3, ph1Var.x, true, ph1Var.y);
                            }
                        }
                    } else {
                        i8++;
                    }
                }
                if (i4 < 0 || i3 == i4) {
                    return;
                }
                int i9 = i4 - 1;
                zc zcVar = this.i3;
                ArrayList arrayList2 = ((od2) zcVar.d).l3.R;
                if (i2 >= arrayList2.size() || i9 >= arrayList2.size()) {
                    return;
                }
                arrayList2.add(i9, (uec) arrayList2.remove(i2));
                zcVar.j(i3, i4);
                while (i < arrayList2.size()) {
                    i++;
                    zcVar.g(i);
                }
                return;
            }
        }
    }

    @Override // pn9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        int U;
        int size = this.l3.R.size();
        int i = ConnectionsManager.DEFAULT_DATACENTER_ID;
        int i2 = TLObject.FLAG_31;
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            View childAt = getChildAt(i3);
            if (childAt != null && (U = RecyclerView.U(childAt)) >= 1 && U <= size) {
                i = Math.min(childAt.getTop(), i);
                i2 = Math.max(childAt.getBottom(), i2);
            }
        }
        if (i < i2) {
            int u0 = fqd.u0(fqd.X5, this.r2);
            Paint paint = this.k3;
            paint.setColor(u0);
            canvas2 = canvas;
            canvas2.drawRect(0.0f, i, getWidth(), i2, paint);
        } else {
            canvas2 = canvas;
        }
        super.dispatchDraw(canvas2);
    }

    @Override // pn9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, -2137483649);
    }
}
