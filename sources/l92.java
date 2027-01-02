// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class l92 extends a89 {
    public static final /* synthetic */ int m3 = 0;
    public final xc i3;
    public boolean j3;
    public final Paint k3;
    public final /* synthetic */ m92 l3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l92(m92 m92Var, Context context) {
        super(context, null);
        this.l3 = m92Var;
        this.j3 = false;
        this.k3 = new Paint(1);
        byte b = 4;
        xc xcVar = new xc(this, b);
        this.i3 = xcVar;
        setAdapter(xcVar);
        setLayoutManager(new h66());
        setOnItemClickListener(new kf1(this, (byte) 2));
        new zv5(new n30(this, b)).h(this);
    }

    public final void I1(wad wadVar, boolean z, boolean z2) {
        wad wadVar2;
        int min;
        m92 m92Var = this.l3;
        ArrayList arrayList = m92Var.R;
        int i = 0;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            if (arrayList.get(i2) == wadVar) {
                int i3 = i2 + 1;
                if (i2 < 0 || i2 >= arrayList.size() || (wadVar2 = (wad) arrayList.get(i2)) == null) {
                    return;
                }
                int i4 = -1;
                if (wadVar2.active != z) {
                    wadVar2.active = z;
                    if (z) {
                        int i5 = 0;
                        while (true) {
                            if (i5 >= arrayList.size()) {
                                i5 = -1;
                                break;
                            } else if (!((wad) arrayList.get(i5)).active) {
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
                            if (((wad) arrayList.get(i7)).active) {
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
                            pm.E3(childAt);
                        }
                        if (childAt instanceof of1) {
                            of1 of1Var = (of1) childAt;
                            of1Var.setLoading(m92Var.T.contains(wadVar2.username));
                            wad wadVar3 = of1Var.w;
                            if (wadVar3 != null) {
                                of1Var.a(wadVar3, of1Var.x, true, of1Var.y);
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
                xc xcVar = this.i3;
                ArrayList arrayList2 = ((l92) xcVar.d).l3.R;
                if (i2 >= arrayList2.size() || i9 >= arrayList2.size()) {
                    return;
                }
                arrayList2.add(i9, (wad) arrayList2.remove(i2));
                xcVar.j(i3, i4);
                while (i < arrayList2.size()) {
                    i++;
                    xcVar.g(i);
                }
                return;
            }
        }
    }

    @Override // a89, android.view.ViewGroup, android.view.View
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
            int u0 = eve.u0(eve.X5, this.r2);
            Paint paint = this.k3;
            paint.setColor(u0);
            canvas2 = canvas;
            canvas2.drawRect(0.0f, i, getWidth(), i2, paint);
        } else {
            canvas2 = canvas;
        }
        super.dispatchDraw(canvas2);
    }

    @Override // a89, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, -2137483649);
    }
}
