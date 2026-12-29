// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.view.KeyEvent;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class bk extends LinearLayout {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ KeyEvent.Callback c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bk(i79 i79Var, Activity activity) {
        super(activity);
        this.a = (byte) 3;
        this.c = i79Var;
        this.b = false;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        byte b = this.a;
        KeyEvent.Callback callback = this.c;
        switch (b) {
            case 0:
                ak akVar = (ak) callback;
                this.b = true;
                Point point = nm.q;
                i3 = point.x > point.y ? 3 : 5;
                akVar.setItemCount(i3);
                akVar.getLayoutParams().height = nm.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                break;
            case 1:
                fk fkVar = (fk) callback;
                this.b = true;
                Point point2 = nm.q;
                i3 = point2.x > point2.y ? 3 : 5;
                fkVar.setItemCount(i3);
                fkVar.getLayoutParams().height = nm.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                break;
            case 2:
                z26 z26Var = (z26) callback;
                ArrayList arrayList = z26Var.r1;
                if (z26Var.u1 == 0) {
                    int size = View.MeasureSpec.getSize(i);
                    int M = nm.M(95.0f) * arrayList.size();
                    LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) z26Var.o1.getLayoutParams();
                    if (M > size) {
                        layoutParams.width = -1;
                        layoutParams.gravity = 51;
                        if (!this.b) {
                            ukc ukcVar = z26Var.v1;
                            if (ukcVar != null) {
                                arrayList.remove(ukcVar);
                                arrayList.add(0, z26Var.v1);
                            }
                            this.b = true;
                        }
                    } else {
                        layoutParams.width = -2;
                        layoutParams.gravity = 49;
                        if (!this.b) {
                            if (z26Var.v1 != null) {
                                int max = arrayList.size() % 2 == 0 ? Math.max(0, (arrayList.size() / 2) - 1) : arrayList.size() / 2;
                                arrayList.remove(z26Var.v1);
                                arrayList.add(max, z26Var.v1);
                            }
                            this.b = true;
                        }
                    }
                }
                super.onMeasure(i, i2);
                break;
            default:
                i79 i79Var = (i79) callback;
                c08 c08Var = i79Var.L;
                c08 c08Var2 = i79Var.K;
                this.b = true;
                Point point3 = nm.q;
                i3 = point3.x > point3.y ? 3 : 5;
                c08Var2.setItemCount(i3);
                c08Var.setItemCount(i3);
                c08Var2.getLayoutParams().height = nm.M(54.0f) * i3;
                c08Var.getLayoutParams().height = nm.M(54.0f) * i3;
                this.b = false;
                int size2 = View.MeasureSpec.getSize(i);
                i79Var.R = size2;
                if (size2 != 0) {
                    i79Var.c(false);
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
    public /* synthetic */ bk(Context context, c08 c08Var, byte b) {
        super(context);
        this.a = b;
        this.c = c08Var;
        this.b = false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bk(z26 z26Var, Context context) {
        super(context);
        this.a = (byte) 2;
        this.c = z26Var;
    }
}
