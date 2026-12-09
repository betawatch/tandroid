// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class sb2 extends hf9 {
    public final rb2 g3;
    public boolean h3;
    public final Paint i3;
    public final /* synthetic */ tb2 j3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sb2(tb2 tb2Var, Context context) {
        super(context, null);
        this.j3 = tb2Var;
        this.h3 = false;
        this.i3 = new Paint(1);
        rb2 rb2Var = new rb2(this);
        this.g3 = rb2Var;
        setAdapter(rb2Var);
        setLayoutManager(new ra6());
        setOnItemClickListener(new qb2(this));
        new c06(new a30(this, (byte) 4)).h(this);
    }

    public final void G1(TLRPC.TL_username tL_username, boolean z, boolean z2) {
        TLRPC.TL_username tL_username2;
        int min;
        tb2 tb2Var = this.j3;
        ArrayList arrayList = tb2Var.O;
        int i = 0;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            if (arrayList.get(i2) == tL_username) {
                int i3 = i2 + 1;
                if (i2 < 0 || i2 >= arrayList.size() || (tL_username2 = (TLRPC.TL_username) arrayList.get(i2)) == null) {
                    return;
                }
                int i4 = -1;
                if (tL_username2.active != z) {
                    tL_username2.active = z;
                    if (z) {
                        int i5 = 0;
                        while (true) {
                            if (i5 >= arrayList.size()) {
                                i5 = -1;
                                break;
                            } else if (!((TLRPC.TL_username) arrayList.get(i5)).active) {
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
                            if (((TLRPC.TL_username) arrayList.get(i7)).active) {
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
                    if (RecyclerView.S(childAt) == i3) {
                        if (z2) {
                            bm.C3(childAt);
                        }
                        if (childAt instanceof cg1) {
                            cg1 cg1Var = (cg1) childAt;
                            cg1Var.setLoading(tb2Var.Q.contains(tL_username2.username));
                            TLRPC.TL_username tL_username3 = cg1Var.w;
                            if (tL_username3 != null) {
                                cg1Var.a(tL_username3, cg1Var.x, true, cg1Var.y);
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
                rb2 rb2Var = this.g3;
                ArrayList arrayList2 = rb2Var.c.j3.O;
                if (i2 >= arrayList2.size() || i9 >= arrayList2.size()) {
                    return;
                }
                arrayList2.add(i9, (TLRPC.TL_username) arrayList2.remove(i2));
                rb2Var.j(i3, i4);
                while (i < arrayList2.size()) {
                    i++;
                    rb2Var.g(i);
                }
                return;
            }
        }
    }

    @Override // hf9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        int S;
        int size = this.j3.O.size();
        int i = ConnectionsManager.DEFAULT_DATACENTER_ID;
        int i2 = TLObject.FLAG_31;
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            View childAt = getChildAt(i3);
            if (childAt != null && (S = RecyclerView.S(childAt)) >= 1 && S <= size) {
                i = Math.min(childAt.getTop(), i);
                i2 = Math.max(childAt.getBottom(), i2);
            }
        }
        if (i < i2) {
            int w0 = nwb.w0(nwb.d6, this.o2);
            Paint paint = this.i3;
            paint.setColor(w0);
            canvas2 = canvas;
            canvas2.drawRect(0.0f, i, getWidth(), i2, paint);
        } else {
            canvas2 = canvas;
        }
        super.dispatchDraw(canvas2);
    }

    @Override // hf9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, -2137483649);
    }
}
