// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.List;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class e2b extends z79 {
    public final Context c;
    public int d;
    public final SparseArray e = new SparseArray();
    public final SparseArray f = new SparseArray();
    public int h;
    public int n;
    public final /* synthetic */ i2b r;

    public e2b(i2b i2bVar, Context context) {
        this.r = i2bVar;
        this.c = context;
    }

    @Override // z79
    public final boolean D(z89 z89Var) {
        return false;
    }

    @Override // d89
    public final int b() {
        return this.h;
    }

    @Override // d89
    public final int d(int i) {
        i2b i2bVar = this.r;
        if (i2bVar.P1 == null) {
            jpd jpdVar = i2bVar.L1;
            return (jpdVar == null || jpdVar.documents.size() != i) ? 0 : 3;
        }
        Object obj = this.e.get(i);
        if (obj != null) {
            return !(obj instanceof dsb) ? 2 : 0;
        }
        return 1;
    }

    @Override // d89
    public final void f() {
        int i;
        int i2;
        int i3;
        i2b i2bVar = this.r;
        if (i2bVar.P1 != null) {
            int measuredWidth = i2bVar.l1.getMeasuredWidth();
            if (measuredWidth == 0) {
                measuredWidth = pm.q.x;
            }
            int M = measuredWidth / pm.M(72.0f);
            this.d = M;
            i2bVar.F1.x1(M);
            SparseArray sparseArray = this.e;
            sparseArray.clear();
            SparseArray sparseArray2 = this.f;
            sparseArray2.clear();
            this.h = 0;
            this.n = 0;
            for (int i4 = 0; i4 < i2bVar.P1.size(); i4++) {
                vzc vzcVar = (vzc) i2bVar.P1.get(i4);
                List list = vzcVar instanceof xzc ? ((xzc) vzcVar).documents : vzcVar.covers;
                if (list != null) {
                    list = list.subList(0, Math.min(list.size(), this.d));
                }
                if (list != null && (!list.isEmpty() || vzcVar.cover != null)) {
                    this.n++;
                    sparseArray2.put(this.h, vzcVar);
                    int i5 = this.h;
                    this.h = i5 + 1;
                    sparseArray.put(i5, Integer.valueOf(i4));
                    int i6 = this.h / this.d;
                    if (list.isEmpty()) {
                        sparseArray.put(this.h, vzcVar.cover);
                        i = 1;
                    } else {
                        i = (int) Math.ceil(list.size() / this.d);
                        for (int i7 = 0; i7 < list.size(); i7++) {
                            sparseArray.put(this.h + i7, list.get(i7));
                        }
                    }
                    int i8 = 0;
                    while (true) {
                        i2 = this.d * i;
                        i3 = this.h;
                        if (i8 >= i2) {
                            break;
                        }
                        sparseArray2.put(i3 + i8, vzcVar);
                        i8++;
                    }
                    this.h = i2 + i3;
                }
            }
        } else {
            ArrayList arrayList = i2bVar.R1;
            if (arrayList != null) {
                this.h = arrayList.size();
            } else {
                jpd jpdVar = i2bVar.L1;
                this.h = jpdVar != null ? jpdVar.documents.size() : 0;
                jpd jpdVar2 = i2bVar.L1;
                if (jpdVar2 != null && jpdVar2.set.creator && jpdVar2.documents.size() < 120) {
                    uzc uzcVar = i2bVar.L1.set;
                    if (!uzcVar.masks && !uzcVar.emojis) {
                        this.h++;
                    }
                }
            }
        }
        super.f();
    }

    @Override // d89
    public final void s(int i) {
        ArrayList arrayList = this.r.R1;
        if (arrayList != null) {
            this.h = arrayList.size();
        }
        super.s(i);
    }

    @Override // d89
    public final void t(z89 z89Var, int i) {
        View view = z89Var.a;
        i2b i2bVar = this.r;
        ArrayList arrayList = i2bVar.P1;
        if (arrayList == null) {
            if (i2bVar.Q1 != null) {
                ((p0b) view).setSticker((o6a) i2bVar.R1.get(i));
                return;
            }
            if (z89Var.f != 3) {
                p0b p0bVar = (p0b) view;
                jpd jpdVar = i2bVar.L1;
                if (jpdVar != null) {
                    p0bVar.d(jpdVar.documents.get(i), null, i2bVar.L1, null, i2bVar.a2, i2bVar.K1);
                    p0bVar.N.setOnClickListener(new pr8(this, p0bVar, (byte) 26));
                    return;
                }
                return;
            }
            return;
        }
        int i2 = z89Var.f;
        SparseArray sparseArray = this.e;
        if (i2 == 0) {
            ((p0b) view).d((dsb) sparseArray.get(i), null, this.f.get(i), null, false, false);
        } else if (i2 == 1) {
            ((i24) view).setHeight(pm.M(82.0f));
        } else if (i2 == 2) {
            ((f94) view).c((vzc) arrayList.get(((Integer) sparseArray.get(i)).intValue()), false, false, 0, 0, false);
        }
    }

    @Override // d89
    public final z89 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        i2b i2bVar = this.r;
        Context context = this.c;
        if (i == 0) {
            d2b d2bVar = new d2b(this, context, i2bVar.K0);
            d2bVar.getImageView().k0(7);
            frameLayout = d2bVar;
        } else if (i == 1) {
            frameLayout = new i24(context);
        } else if (i == 2) {
            frameLayout = new f94(8, i2bVar.K0, this.c, true, false);
        } else if (i != 3) {
            frameLayout = null;
        } else {
            ave aveVar = i2bVar.K0;
            c2b c2bVar = new c2b(context);
            c2bVar.a = aveVar;
            View view = new View(context);
            c2bVar.c = view;
            int M = pm.M(28.0f);
            int i2 = eve.yf;
            ShapeDrawable Z = eve.Z(M, eve.q1(0.12f, eve.u0(i2, aveVar)));
            c2bVar.b = Z;
            Drawable e = b50.e(context, R.drawable.filled_add_sticker);
            fwe.x(c2bVar, e, i2, aveVar, PorterDuff.Mode.MULTIPLY);
            mm2 mm2Var = new mm2(Z, e);
            int M2 = pm.M(56.0f);
            int M3 = pm.M(56.0f);
            mm2Var.h = M2;
            mm2Var.n = M3;
            int M4 = pm.M(24.0f);
            int M5 = pm.M(24.0f);
            mm2Var.e = M4;
            mm2Var.f = M5;
            view.setBackground(mm2Var);
            bai.a(view);
            c2bVar.addView(view, f2i.e(56, 56, 17));
            frameLayout = c2bVar;
        }
        return new k79(frameLayout);
    }
}
