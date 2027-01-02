// default package

import android.graphics.Rect;
import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class fl1 implements View.OnLayoutChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ fl1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        byte b = this.a;
        byte b2 = 1;
        Object obj = this.b;
        switch (b) {
            case 0:
                gl1 gl1Var = (gl1) obj;
                gl1Var.c.setPivotX(r4.getMeasuredWidth() * 0.7f);
                gl1Var.b.setPivotX(r3.getMeasuredWidth() * 0.7f);
                break;
            case 1:
                view.post((ib7) obj);
                break;
            case 2:
                ((ku1) obj).ld();
                break;
            case 3:
                pz pzVar = ((f12) obj).b;
                if (pzVar != null) {
                    if (i != i5 || i2 != i6 || i3 != i7 || i4 != i8) {
                        pzVar.requestLayout();
                        break;
                    }
                }
                break;
            case 4:
                mz4 mz4Var = (mz4) obj;
                if (i4 - i2 != i8 - i6) {
                    pm.h3(new dz4(mz4Var, (byte) 3));
                    break;
                }
                break;
            case 5:
                m43 m43Var = (m43) obj;
                if (i4 - i2 != i8 - i6) {
                    m43Var.post(new c55(m43Var, (byte) 22));
                    break;
                }
                break;
            case 6:
                uv5 uv5Var = (uv5) obj;
                if (uv5Var.G()) {
                    uv5Var.R();
                    break;
                }
                break;
            case 7:
                ((bz5) obj).d();
                break;
            case 8:
                ((qv8) obj).run();
                break;
            case 9:
                ((cn9) obj).f0();
                break;
            case 10:
                ((xaa) obj).x0();
                break;
            case 11:
                yga ygaVar = (yga) obj;
                if (i4 - i2 != i8 - i6 && ygaVar.D1 != 0) {
                    view.post(new hea(ygaVar, b2));
                    break;
                }
                break;
            case 12:
                o1b o1bVar = (o1b) obj;
                k27 k27Var = o1bVar.h;
                if (k27Var != null && k27Var.getLayout() != null) {
                    o1bVar.J = k27Var.getLayout().getLineWidth(0);
                    break;
                }
                break;
            case 13:
                zif zifVar = (zif) obj;
                if (i4 - i2 != i8 - i6) {
                    pm.h3(new tif(zifVar, b2));
                    break;
                }
                break;
            case 14:
                u1g u1gVar = (u1g) obj;
                if (i3 - i != i7 - i5 || i4 - i2 != i8 - i6) {
                    Iterator it = u1gVar.f.values().iterator();
                    while (it.hasNext()) {
                        ((t1g) it.next()).K = false;
                    }
                    u1gVar.h0();
                    break;
                }
                break;
            default:
                y1g y1gVar = (y1g) obj;
                if (i4 - i2 < i8 - i6) {
                    ArrayList arrayList = y1gVar.w;
                    int size = arrayList.size();
                    int i9 = 0;
                    while (i9 < size) {
                        Object obj2 = arrayList.get(i9);
                        i9++;
                        a4g a4gVar = (a4g) obj2;
                        if (a4gVar.hasFocus()) {
                            a4gVar.requestRectangleOnScreen(new Rect(0, 0, a4gVar.getWidth(), a4gVar.getHeight()), true);
                            break;
                        }
                    }
                    break;
                }
                break;
        }
    }
}
