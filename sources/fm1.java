// default package

import android.graphics.Rect;
import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class fm1 implements View.OnLayoutChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ fm1(Object obj, byte b) {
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
                gm1 gm1Var = (gm1) obj;
                gm1Var.c.setPivotX(r4.getMeasuredWidth() * 0.7f);
                gm1Var.b.setPivotX(r3.getMeasuredWidth() * 0.7f);
                break;
            case 1:
                view.post((yh7) obj);
                break;
            case 2:
                ((yv1) obj).ld();
                break;
            case 3:
                uz uzVar = ((w22) obj).b;
                if (uzVar != null) {
                    if (i != i5 || i2 != i6 || i3 != i7 || i4 != i8) {
                        uzVar.requestLayout();
                        break;
                    }
                }
                break;
            case 4:
                a45 a45Var = (a45) obj;
                if (i4 - i2 != i8 - i6) {
                    nm.h3(new q35(a45Var, (byte) 3));
                    break;
                }
                break;
            case 5:
                g73 g73Var = (g73) obj;
                if (i4 - i2 != i8 - i6) {
                    g73Var.post(new s45(g73Var, (byte) 26));
                    break;
                }
                break;
            case 6:
                h16 h16Var = (h16) obj;
                if (h16Var.G()) {
                    h16Var.R();
                    break;
                }
                break;
            case 7:
                ((o46) obj).d();
                break;
            case 8:
                ((e49) obj).run();
                break;
            case 9:
                ((ix9) obj).f0();
                break;
            case 10:
                ((ula) obj).x0();
                break;
            case 11:
                nsa nsaVar = (nsa) obj;
                if (i4 - i2 != i8 - i6 && nsaVar.D1 != 0) {
                    view.post(new jpa(nsaVar, b2));
                    break;
                }
                break;
            case 12:
                pdb pdbVar = (pdb) obj;
                r87 r87Var = pdbVar.h;
                if (r87Var != null && r87Var.getLayout() != null) {
                    pdbVar.J = r87Var.getLayout().getLineWidth(0);
                    break;
                }
                break;
            case 13:
                xaf xafVar = (xaf) obj;
                if (i4 - i2 != i8 - i6) {
                    nm.h3(new raf(xafVar, b2));
                    break;
                }
                break;
            case 14:
                auf aufVar = (auf) obj;
                if (i3 - i != i7 - i5 || i4 - i2 != i8 - i6) {
                    Iterator it = aufVar.f.values().iterator();
                    while (it.hasNext()) {
                        ((ztf) it.next()).K = false;
                    }
                    aufVar.h0();
                    break;
                }
                break;
            default:
                euf eufVar = (euf) obj;
                if (i4 - i2 < i8 - i6) {
                    ArrayList arrayList = eufVar.w;
                    int size = arrayList.size();
                    int i9 = 0;
                    while (i9 < size) {
                        Object obj2 = arrayList.get(i9);
                        i9++;
                        jwf jwfVar = (jwf) obj2;
                        if (jwfVar.hasFocus()) {
                            jwfVar.requestRectangleOnScreen(new Rect(0, 0, jwfVar.getWidth(), jwfVar.getHeight()), true);
                            break;
                        }
                    }
                    break;
                }
                break;
        }
    }
}
