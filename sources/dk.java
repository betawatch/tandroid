// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.view.KeyEvent;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class dk extends LinearLayout {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ KeyEvent.Callback c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dk(a29 a29Var, Activity activity) {
        super(activity);
        this.a = (byte) 3;
        this.c = a29Var;
        this.b = false;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        byte b = this.a;
        KeyEvent.Callback callback = this.c;
        switch (b) {
            case 0:
                ck ckVar = (ck) callback;
                this.b = true;
                Point point = pm.q;
                i3 = point.x > point.y ? 3 : 5;
                ckVar.setItemCount(i3);
                ckVar.getLayoutParams().height = pm.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                break;
            case 1:
                hk hkVar = (hk) callback;
                this.b = true;
                Point point2 = pm.q;
                i3 = point2.x > point2.y ? 3 : 5;
                hkVar.setItemCount(i3);
                hkVar.getLayoutParams().height = pm.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                break;
            case 2:
                oz5 oz5Var = (oz5) callback;
                ArrayList arrayList = oz5Var.r1;
                if (oz5Var.u1 == 0) {
                    int size = View.MeasureSpec.getSize(i);
                    int M = pm.M(95.0f) * arrayList.size();
                    LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) oz5Var.o1.getLayoutParams();
                    if (M > size) {
                        layoutParams.width = -1;
                        layoutParams.gravity = 51;
                        if (!this.b) {
                            bnc bncVar = oz5Var.v1;
                            if (bncVar != null) {
                                arrayList.remove(bncVar);
                                arrayList.add(0, oz5Var.v1);
                            }
                            this.b = true;
                        }
                    } else {
                        layoutParams.width = -2;
                        layoutParams.gravity = 49;
                        if (!this.b) {
                            if (oz5Var.v1 != null) {
                                int max = arrayList.size() % 2 == 0 ? Math.max(0, (arrayList.size() / 2) - 1) : arrayList.size() / 2;
                                arrayList.remove(oz5Var.v1);
                                arrayList.add(max, oz5Var.v1);
                            }
                            this.b = true;
                        }
                    }
                }
                super.onMeasure(i, i2);
                break;
            default:
                a29 a29Var = (a29) callback;
                vv7 vv7Var = a29Var.L;
                vv7 vv7Var2 = a29Var.K;
                this.b = true;
                Point point3 = pm.q;
                i3 = point3.x > point3.y ? 3 : 5;
                vv7Var2.setItemCount(i3);
                vv7Var.setItemCount(i3);
                vv7Var2.getLayoutParams().height = pm.M(54.0f) * i3;
                vv7Var.getLayoutParams().height = pm.M(54.0f) * i3;
                this.b = false;
                int size2 = View.MeasureSpec.getSize(i);
                a29Var.R = size2;
                if (size2 != 0) {
                    a29Var.c(false);
                }
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        switch (this.a) {
            case 0:
                if (!this.b) {
                    super.requestLayout();
                    break;
                }
                break;
            case 1:
                if (!this.b) {
                    super.requestLayout();
                    break;
                }
                break;
            case 2:
            default:
                super.requestLayout();
                break;
            case 3:
                if (!this.b) {
                    super.requestLayout();
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dk(Context context, vv7 vv7Var, byte b) {
        super(context);
        this.a = b;
        this.c = vv7Var;
        this.b = false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dk(oz5 oz5Var, Context context) {
        super(context);
        this.a = (byte) 2;
        this.c = oz5Var;
    }
}
