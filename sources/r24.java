// default package

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class r24 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s24 b;

    public /* synthetic */ r24(s24 s24Var, byte b) {
        this.a = b;
        this.b = s24Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        rzc rzcVar;
        rzc rzcVar2;
        Integer num;
        View view2;
        int U;
        int i;
        rzc rzcVar3;
        byte b = this.a;
        s24 s24Var = this.b;
        switch (b) {
            case 0:
                o24 o24Var = s24Var.x;
                if (o24Var != null && (rzcVar = o24Var.b) != null) {
                    w34 w34Var = s24Var.K;
                    if (!w34Var.y2) {
                        w34Var.y2 = true;
                        ArrayList arrayList = new ArrayList(1);
                        a7c a7cVar = new a7c();
                        a7cVar.id = rzcVar.id;
                        a7cVar.access_hash = rzcVar.access_hash;
                        arrayList.add(a7cVar);
                        new a24(w34Var, w34Var.c2, w34Var.getContext(), w34Var.d2, arrayList, rzcVar).show();
                        break;
                    }
                }
                break;
            case 1:
                xp8 xp8Var = s24Var.r;
                TextView textView = s24Var.n;
                TextView textView2 = s24Var.h;
                if (textView2 == null || textView2.getVisibility() != 0 || !textView2.isEnabled()) {
                    if (textView == null || textView.getVisibility() != 0 || !textView.isEnabled()) {
                        if (xp8Var != null && xp8Var.getVisibility() == 0 && xp8Var.y.isEnabled()) {
                            xp8Var.performClick();
                            break;
                        }
                    } else {
                        textView.performClick();
                        break;
                    }
                } else {
                    textView2.performClick();
                    break;
                }
                break;
            case 2:
                w34 w34Var2 = s24Var.K;
                ArrayList arrayList2 = w34Var2.t1;
                o24 o24Var2 = s24Var.x;
                if (o24Var2 != null && (rzcVar2 = o24Var2.b) != null) {
                    o24Var2.f = true;
                    l24 l24Var = w34Var2.V;
                    int i2 = w34Var2.g1;
                    ArrayList arrayList3 = w34Var2.u1;
                    n24 n24Var = w34Var2.T;
                    if (!arrayList2.contains(Long.valueOf(rzcVar2.id))) {
                        arrayList2.add(Long.valueOf(s24Var.x.b.id));
                    }
                    s24Var.a(true);
                    int i3 = 0;
                    while (true) {
                        if (i3 >= n24Var.getChildCount()) {
                            num = null;
                            view2 = null;
                        } else if (!(n24Var.getChildAt(i3) instanceof q24) || (U = RecyclerView.U((view2 = n24Var.getChildAt(i3)))) < 0 || (i = l24Var.x.get(U)) < 0 || i >= arrayList3.size() || arrayList3.get(i) == null || s24Var.x == null || ((o24) arrayList3.get(i)).b.id != s24Var.x.b.id) {
                            i3++;
                        } else {
                            num = Integer.valueOf(U);
                        }
                    }
                    if (num != null) {
                        l24Var.E(num.intValue(), view2);
                    }
                    if (s24Var.s == null) {
                        a7c a7cVar2 = new a7c();
                        rzc rzcVar4 = s24Var.x.b;
                        a7cVar2.id = rzcVar4.id;
                        a7cVar2.access_hash = rzcVar4.access_hash;
                        dpd o0 = cw6.e0(i2).o0(a7cVar2, true);
                        if (o0 != null && o0.set != null) {
                            e eVar = w34Var2.c2;
                            if (eVar == null) {
                                eVar = new wv0(s24Var, (byte) 5);
                            }
                            l04.z0(eVar, o0, true, null, new xx3(s24Var, (byte) 9));
                            break;
                        } else {
                            ws7.f(i2).b(s24Var, 67);
                            cw6 e0 = cw6.e0(i2);
                            s24Var.s = a7cVar2;
                            e0.o0(a7cVar2, false);
                            break;
                        }
                    }
                }
                break;
            case 3:
                w34 w34Var3 = s24Var.K;
                o24 o24Var3 = s24Var.x;
                if (o24Var3 != null && (rzcVar3 = o24Var3.b) != null) {
                    o24Var3.f = false;
                    ArrayList arrayList4 = w34Var3.t1;
                    int i4 = w34Var3.g1;
                    arrayList4.remove(Long.valueOf(rzcVar3.id));
                    s24Var.a(true);
                    ry3 ry3Var = w34Var3.M;
                    if (ry3Var != null) {
                        ry3Var.p(w34Var3.getEmojipacks());
                    }
                    w34Var3.U(w34Var3.U.H0());
                    if (s24Var.w == null) {
                        a7c a7cVar3 = new a7c();
                        rzc rzcVar5 = s24Var.x.b;
                        a7cVar3.id = rzcVar5.id;
                        a7cVar3.access_hash = rzcVar5.access_hash;
                        dpd o02 = cw6.e0(i4).o0(a7cVar3, true);
                        if (o02 != null && o02.set != null) {
                            e eVar2 = w34Var3.c2;
                            if (eVar2 == null) {
                                eVar2 = new wv0(s24Var, (byte) 5);
                            }
                            e eVar3 = eVar2;
                            ly3 ly3Var = new ly3(s24Var, o02, (byte) 4);
                            Pattern pattern = l04.O1;
                            if (eVar3.getFragmentView() != null) {
                                cw6.e0(eVar3.getCurrentAccount()).k2(eVar3.getFragmentView().getContext(), o02, null, 0, eVar3, null, true, true, ly3Var, false);
                                break;
                            }
                        } else {
                            ws7.f(i4).b(s24Var, 67);
                            cw6 e02 = cw6.e0(i4);
                            s24Var.w = a7cVar3;
                            e02.o0(a7cVar3, false);
                            break;
                        }
                    }
                }
                break;
            case 4:
                a34 a34Var = s24Var.K.x1;
                if (a34Var != null) {
                    a34Var.o();
                    break;
                }
                break;
            case 5:
                a34 a34Var2 = s24Var.K.x1;
                if (a34Var2 != null) {
                    a34Var2.o();
                    break;
                }
                break;
            default:
                a34 a34Var3 = s24Var.K.x1;
                if (a34Var3 != null) {
                    a34Var3.o();
                    break;
                }
                break;
        }
    }
}
