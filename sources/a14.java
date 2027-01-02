// default package

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class a14 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b14 b;

    public /* synthetic */ a14(b14 b14Var, byte b) {
        this.a = b;
        this.b = b14Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        uzc uzcVar;
        uzc uzcVar2;
        Integer num;
        View view2;
        int U;
        int i;
        uzc uzcVar3;
        byte b = this.a;
        b14 b14Var = this.b;
        switch (b) {
            case 0:
                x04 x04Var = b14Var.x;
                if (x04Var != null && (uzcVar = x04Var.b) != null) {
                    d24 d24Var = b14Var.K;
                    if (!d24Var.y2) {
                        d24Var.y2 = true;
                        ArrayList arrayList = new ArrayList(1);
                        k5c k5cVar = new k5c();
                        k5cVar.id = uzcVar.id;
                        k5cVar.access_hash = uzcVar.access_hash;
                        arrayList.add(k5cVar);
                        new k04(d24Var, d24Var.c2, d24Var.getContext(), d24Var.d2, arrayList, uzcVar).show();
                        break;
                    }
                }
                break;
            case 1:
                xm8 xm8Var = b14Var.r;
                TextView textView = b14Var.n;
                TextView textView2 = b14Var.h;
                if (textView2 == null || textView2.getVisibility() != 0 || !textView2.isEnabled()) {
                    if (textView == null || textView.getVisibility() != 0 || !textView.isEnabled()) {
                        if (xm8Var != null && xm8Var.getVisibility() == 0 && xm8Var.y.isEnabled()) {
                            xm8Var.performClick();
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
                d24 d24Var2 = b14Var.K;
                ArrayList arrayList2 = d24Var2.t1;
                x04 x04Var2 = b14Var.x;
                if (x04Var2 != null && (uzcVar2 = x04Var2.b) != null) {
                    x04Var2.f = true;
                    u04 u04Var = d24Var2.V;
                    int i2 = d24Var2.g1;
                    ArrayList arrayList3 = d24Var2.u1;
                    w04 w04Var = d24Var2.T;
                    if (!arrayList2.contains(Long.valueOf(uzcVar2.id))) {
                        arrayList2.add(Long.valueOf(b14Var.x.b.id));
                    }
                    b14Var.a(true);
                    int i3 = 0;
                    while (true) {
                        if (i3 >= w04Var.getChildCount()) {
                            num = null;
                            view2 = null;
                        } else if (!(w04Var.getChildAt(i3) instanceof z04) || (U = RecyclerView.U((view2 = w04Var.getChildAt(i3)))) < 0 || (i = u04Var.x.get(U)) < 0 || i >= arrayList3.size() || arrayList3.get(i) == null || b14Var.x == null || ((x04) arrayList3.get(i)).b.id != b14Var.x.b.id) {
                            i3++;
                        } else {
                            num = Integer.valueOf(U);
                        }
                    }
                    if (num != null) {
                        u04Var.E(num.intValue(), view2);
                    }
                    if (b14Var.s == null) {
                        k5c k5cVar2 = new k5c();
                        uzc uzcVar4 = b14Var.x.b;
                        k5cVar2.id = uzcVar4.id;
                        k5cVar2.access_hash = uzcVar4.access_hash;
                        jpd o0 = ut6.e0(i2).o0(k5cVar2, true);
                        if (o0 != null && o0.set != null) {
                            e eVar = d24Var2.c2;
                            if (eVar == null) {
                                eVar = new sv0(b14Var, (byte) 5);
                            }
                            wy3.A0(eVar, o0, true, null, new mw3((Object) b14Var, (byte) 9));
                            break;
                        } else {
                            jq7.f(i2).b(b14Var, 67);
                            ut6 e0 = ut6.e0(i2);
                            b14Var.s = k5cVar2;
                            e0.o0(k5cVar2, false);
                            break;
                        }
                    }
                }
                break;
            case 3:
                d24 d24Var3 = b14Var.K;
                x04 x04Var3 = b14Var.x;
                if (x04Var3 != null && (uzcVar3 = x04Var3.b) != null) {
                    x04Var3.f = false;
                    ArrayList arrayList4 = d24Var3.t1;
                    int i4 = d24Var3.g1;
                    arrayList4.remove(Long.valueOf(uzcVar3.id));
                    b14Var.a(true);
                    ex3 ex3Var = d24Var3.M;
                    if (ex3Var != null) {
                        ex3Var.p(d24Var3.getEmojipacks());
                    }
                    d24Var3.U(d24Var3.U.H0());
                    if (b14Var.w == null) {
                        k5c k5cVar3 = new k5c();
                        uzc uzcVar5 = b14Var.x.b;
                        k5cVar3.id = uzcVar5.id;
                        k5cVar3.access_hash = uzcVar5.access_hash;
                        jpd o02 = ut6.e0(i4).o0(k5cVar3, true);
                        if (o02 != null && o02.set != null) {
                            e eVar2 = d24Var3.c2;
                            if (eVar2 == null) {
                                eVar2 = new sv0(b14Var, (byte) 5);
                            }
                            e eVar3 = eVar2;
                            yw3 yw3Var = new yw3(b14Var, o02, (byte) 4);
                            Pattern pattern = wy3.O1;
                            if (eVar3.getFragmentView() != null) {
                                ut6.e0(eVar3.getCurrentAccount()).k2(eVar3.getFragmentView().getContext(), o02, null, 0, eVar3, null, true, true, yw3Var, false);
                                break;
                            }
                        } else {
                            jq7.f(i4).b(b14Var, 67);
                            ut6 e02 = ut6.e0(i4);
                            b14Var.w = k5cVar3;
                            e02.o0(k5cVar3, false);
                            break;
                        }
                    }
                }
                break;
            case 4:
                i14 i14Var = b14Var.K.x1;
                if (i14Var != null) {
                    i14Var.B1();
                    break;
                }
                break;
            case 5:
                i14 i14Var2 = b14Var.K.x1;
                if (i14Var2 != null) {
                    i14Var2.B1();
                    break;
                }
                break;
            default:
                i14 i14Var3 = b14Var.K.x1;
                if (i14Var3 != null) {
                    i14Var3.B1();
                    break;
                }
                break;
        }
    }
}
