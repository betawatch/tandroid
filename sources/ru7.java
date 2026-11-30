// default package

import android.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class ru7 extends f16 implements ws4 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ yu7 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ru7(yu7 yu7Var, byte b) {
        super(1);
        this.b = b;
        this.c = yu7Var;
    }

    @Override // ws4
    public final Object invoke(Object obj) {
        Object obj2;
        byte b = this.b;
        edc edcVar = edc.a;
        yu7 yu7Var = this.c;
        Object obj3 = null;
        switch (b) {
            case 0:
                ((hd0) obj).getClass();
                ks ksVar = yu7Var.b;
                ListIterator listIterator = ksVar.listIterator(ksVar.c);
                while (true) {
                    if (listIterator.hasPrevious()) {
                        Object previous = listIterator.previous();
                        if (((er4) previous).a) {
                            obj3 = previous;
                        }
                    }
                }
                er4 er4Var = (er4) obj3;
                yu7Var.c = er4Var;
                if (er4Var != null) {
                    mr4 mr4Var = er4Var.d;
                    if (mr4.K(3)) {
                        Log.d("FragmentManager", "handleOnBackStarted. PREDICTIVE_BACK = true fragment manager " + mr4Var);
                    }
                    mr4Var.x();
                    mr4Var.y(new lr4(mr4Var), false);
                }
                return edcVar;
            default:
                hd0 hd0Var = (hd0) obj;
                hd0Var.getClass();
                er4 er4Var2 = yu7Var.c;
                if (er4Var2 == null) {
                    ks ksVar2 = yu7Var.b;
                    ListIterator listIterator2 = ksVar2.listIterator(ksVar2.c);
                    while (true) {
                        if (listIterator2.hasPrevious()) {
                            obj2 = listIterator2.previous();
                            if (((er4) obj2).a) {
                            }
                        } else {
                            obj2 = null;
                        }
                    }
                    er4Var2 = (er4) obj2;
                }
                if (er4Var2 != null) {
                    mr4 mr4Var2 = er4Var2.d;
                    if (mr4.K(2)) {
                        Log.v("FragmentManager", "handleOnBackProgressed. PREDICTIVE_BACK = true fragment manager " + mr4Var2);
                    }
                    if (mr4Var2.h != null) {
                        Iterator it = mr4Var2.f(0, 1, new ArrayList(Collections.singletonList(mr4Var2.h))).iterator();
                        while (it.hasNext()) {
                            fd3 fd3Var = (fd3) it.next();
                            fd3Var.getClass();
                            if (mr4.K(2)) {
                                Log.v("FragmentManager", "SpecialEffectsController: Processing Progress " + hd0Var.c);
                            }
                            ArrayList arrayList = fd3Var.c;
                            ArrayList arrayList2 = new ArrayList();
                            int size = arrayList.size();
                            int i = 0;
                            while (i < size) {
                                Object obj4 = arrayList.get(i);
                                i++;
                                ((ksa) obj4).getClass();
                                im2.d(null, arrayList2);
                            }
                            List k = cm2.k(cm2.m(arrayList2));
                            int size2 = k.size();
                            for (int i2 = 0; i2 < size2; i2++) {
                                ((jsa) k.get(i2)).b(hd0Var, fd3Var.a);
                            }
                        }
                        Iterator it2 = mr4Var2.n.iterator();
                        if (it2.hasNext()) {
                            throw uv6.l(it2);
                        }
                    }
                }
                return edcVar;
        }
    }
}
