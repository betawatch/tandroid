// default package

import android.graphics.Rect;
import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class ml1 implements View.OnLayoutChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ml1(Object obj, byte b) {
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
                nl1 nl1Var = (nl1) obj;
                nl1Var.c.setPivotX(r4.getMeasuredWidth() * 0.7f);
                nl1Var.b.setPivotX(r3.getMeasuredWidth() * 0.7f);
                break;
            case 1:
                view.post((vd7) obj);
                break;
            case 2:
                ((wu1) obj).ld();
                break;
            case 3:
                qz qzVar = ((s12) obj).b;
                if (qzVar != null) {
                    if (i != i5 || i2 != i6 || i3 != i7 || i4 != i8) {
                        qzVar.requestLayout();
                        break;
                    }
                }
                break;
            case 4:
                i15 i15Var = (i15) obj;
                if (i4 - i2 != i8 - i6) {
                    pm.h3(new z05(i15Var, (byte) 3));
                    break;
                }
                break;
            case 5:
                q53 q53Var = (q53) obj;
                if (i4 - i2 != i8 - i6) {
                    q53Var.post(new u65(q53Var, (byte) 23));
                    break;
                }
                break;
            case 6:
                wx5 wx5Var = (wx5) obj;
                if (wx5Var.G()) {
                    wx5Var.R();
                    break;
                }
                break;
            case 7:
                ((d16) obj).d();
                break;
            case 8:
                ((yy8) obj).run();
                break;
            case 9:
                ((jr9) obj).f0();
                break;
            case 10:
                ((jfa) obj).w0();
                break;
            case 11:
                tla tlaVar = (tla) obj;
                if (i4 - i2 != i8 - i6 && tlaVar.D1 != 0) {
                    view.post(new xia(tlaVar, b2));
                    break;
                }
                break;
            case 12:
                o6b o6bVar = (o6b) obj;
                s47 s47Var = o6bVar.h;
                if (s47Var != null && s47Var.getLayout() != null) {
                    o6bVar.J = s47Var.getLayout().getLineWidth(0);
                    break;
                }
                break;
            case 13:
                ajf ajfVar = (ajf) obj;
                if (i4 - i2 != i8 - i6) {
                    pm.h3(new uif(ajfVar, b2));
                    break;
                }
                break;
            case 14:
                y1g y1gVar = (y1g) obj;
                if (i3 - i != i7 - i5 || i4 - i2 != i8 - i6) {
                    Iterator it = y1gVar.f.values().iterator();
                    while (it.hasNext()) {
                        ((x1g) it.next()).K = false;
                    }
                    y1gVar.h0();
                    break;
                }
                break;
            default:
                c2g c2gVar = (c2g) obj;
                if (i4 - i2 < i8 - i6) {
                    ArrayList arrayList = c2gVar.w;
                    int size = arrayList.size();
                    int i9 = 0;
                    while (i9 < size) {
                        Object obj2 = arrayList.get(i9);
                        i9++;
                        d4g d4gVar = (d4g) obj2;
                        if (d4gVar.hasFocus()) {
                            d4gVar.requestRectangleOnScreen(new Rect(0, 0, d4gVar.getWidth(), d4gVar.getHeight()), true);
                            break;
                        }
                    }
                    break;
                }
                break;
        }
    }
}
