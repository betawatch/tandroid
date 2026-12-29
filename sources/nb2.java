// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class nb2 extends ch9 {
    public static final /* synthetic */ int m3 = 0;
    public final vc i3;
    public boolean j3;
    public final Paint k3;
    public final /* synthetic */ ob2 l3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nb2(ob2 ob2Var, Context context) {
        super(context, null);
        this.l3 = ob2Var;
        this.j3 = false;
        this.k3 = new Paint(1);
        vc vcVar = new vc(this, (byte) 3);
        this.i3 = vcVar;
        setAdapter(vcVar);
        setLayoutManager(new xb6());
        setOnItemClickListener(new mb2(this));
        new n16(new t30(this, (byte) 4)).h(this);
    }

    public final void I1(a4d a4dVar, boolean z, boolean z2) {
        a4d a4dVar2;
        int min;
        ob2 ob2Var = this.l3;
        ArrayList arrayList = ob2Var.R;
        int i = 0;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            if (arrayList.get(i2) == a4dVar) {
                int i3 = i2 + 1;
                if (i2 < 0 || i2 >= arrayList.size() || (a4dVar2 = (a4d) arrayList.get(i2)) == null) {
                    return;
                }
                int i4 = -1;
                if (a4dVar2.active != z) {
                    a4dVar2.active = z;
                    if (z) {
                        int i5 = 0;
                        while (true) {
                            if (i5 >= arrayList.size()) {
                                i5 = -1;
                                break;
                            } else if (!((a4d) arrayList.get(i5)).active) {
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
                            if (((a4d) arrayList.get(i7)).active) {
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
                            nm.E3(childAt);
                        }
                        if (childAt instanceof jg1) {
                            jg1 jg1Var = (jg1) childAt;
                            jg1Var.setLoading(ob2Var.T.contains(a4dVar2.username));
                            a4d a4dVar3 = jg1Var.w;
                            if (a4dVar3 != null) {
                                jg1Var.a(a4dVar3, jg1Var.x, true, jg1Var.y);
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
                vc vcVar = this.i3;
                ArrayList arrayList2 = ((nb2) vcVar.d).l3.R;
                if (i2 >= arrayList2.size() || i9 >= arrayList2.size()) {
                    return;
                }
                arrayList2.add(i9, (a4d) arrayList2.remove(i2));
                vcVar.j(i3, i4);
                while (i < arrayList2.size()) {
                    i++;
                    vcVar.g(i);
                }
                return;
            }
        }
    }

    @Override // ch9, android.view.ViewGroup, android.view.View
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
            int u0 = yle.u0(yle.X5, this.r2);
            Paint paint = this.k3;
            paint.setColor(u0);
            canvas2 = canvas;
            canvas2.drawRect(0.0f, i, getWidth(), i2, paint);
        } else {
            canvas2 = canvas;
        }
        super.dispatchDraw(canvas2);
    }

    @Override // ch9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, -2137483649);
    }
}
