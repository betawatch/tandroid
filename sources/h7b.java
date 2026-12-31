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
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class h7b extends qb9 {
    public final Context c;
    public int d;
    public final SparseArray e = new SparseArray();
    public final SparseArray f = new SparseArray();
    public int h;
    public int n;
    public final /* synthetic */ l7b r;

    public h7b(l7b l7bVar, Context context) {
        this.r = l7bVar;
        this.c = context;
    }

    @Override // qb9
    public final boolean D(rc9 rc9Var) {
        return false;
    }

    @Override // vb9
    public final int b() {
        return this.h;
    }

    @Override // vb9
    public final int d(int i) {
        l7b l7bVar = this.r;
        if (l7bVar.P1 == null) {
            dpd dpdVar = l7bVar.L1;
            return (dpdVar == null || dpdVar.documents.size() != i) ? 0 : 3;
        }
        Object obj = this.e.get(i);
        if (obj != null) {
            return !(obj instanceof TLRPC.Document) ? 2 : 0;
        }
        return 1;
    }

    @Override // vb9
    public final void f() {
        int i;
        int i2;
        int i3;
        l7b l7bVar = this.r;
        if (l7bVar.P1 != null) {
            int measuredWidth = l7bVar.l1.getMeasuredWidth();
            if (measuredWidth == 0) {
                measuredWidth = pm.q.x;
            }
            int M = measuredWidth / pm.M(72.0f);
            this.d = M;
            l7bVar.F1.x1(M);
            SparseArray sparseArray = this.e;
            sparseArray.clear();
            SparseArray sparseArray2 = this.f;
            sparseArray2.clear();
            this.h = 0;
            this.n = 0;
            for (int i4 = 0; i4 < l7bVar.P1.size(); i4++) {
                szc szcVar = (szc) l7bVar.P1.get(i4);
                List list = szcVar instanceof uzc ? ((uzc) szcVar).documents : szcVar.covers;
                if (list != null) {
                    list = list.subList(0, Math.min(list.size(), this.d));
                }
                if (list != null && (!list.isEmpty() || szcVar.cover != null)) {
                    this.n++;
                    sparseArray2.put(this.h, szcVar);
                    int i5 = this.h;
                    this.h = i5 + 1;
                    sparseArray.put(i5, Integer.valueOf(i4));
                    int i6 = this.h / this.d;
                    if (list.isEmpty()) {
                        sparseArray.put(this.h, szcVar.cover);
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
                        sparseArray2.put(i3 + i8, szcVar);
                        i8++;
                    }
                    this.h = i2 + i3;
                }
            }
        } else {
            ArrayList arrayList = l7bVar.R1;
            if (arrayList != null) {
                this.h = arrayList.size();
            } else {
                dpd dpdVar = l7bVar.L1;
                this.h = dpdVar != null ? dpdVar.documents.size() : 0;
                dpd dpdVar2 = l7bVar.L1;
                if (dpdVar2 != null && dpdVar2.set.creator && dpdVar2.documents.size() < 120) {
                    rzc rzcVar = l7bVar.L1.set;
                    if (!rzcVar.masks && !rzcVar.emojis) {
                        this.h++;
                    }
                }
            }
        }
        super.f();
    }

    @Override // vb9
    public final void s(int i) {
        ArrayList arrayList = this.r.R1;
        if (arrayList != null) {
            this.h = arrayList.size();
        }
        super.s(i);
    }

    @Override // vb9
    public final void t(rc9 rc9Var, int i) {
        View view = rc9Var.a;
        l7b l7bVar = this.r;
        ArrayList arrayList = l7bVar.P1;
        if (arrayList == null) {
            if (l7bVar.Q1 != null) {
                ((p5b) view).setSticker((bba) l7bVar.R1.get(i));
                return;
            }
            if (rc9Var.f != 3) {
                p5b p5bVar = (p5b) view;
                dpd dpdVar = l7bVar.L1;
                if (dpdVar != null) {
                    p5bVar.d(dpdVar.documents.get(i), null, l7bVar.L1, null, l7bVar.a2, l7bVar.K1);
                    p5bVar.N.setOnClickListener(new su8(this, p5bVar, (byte) 26));
                    return;
                }
                return;
            }
            return;
        }
        int i2 = rc9Var.f;
        SparseArray sparseArray = this.e;
        if (i2 == 0) {
            ((p5b) view).d((TLRPC.Document) sparseArray.get(i), null, this.f.get(i), null, false, false);
        } else if (i2 == 1) {
            ((b44) view).setHeight(pm.M(82.0f));
        } else if (i2 == 2) {
            ((xa4) view).c((szc) arrayList.get(((Integer) sparseArray.get(i)).intValue()), false, false, 0, 0, false);
        }
    }

    @Override // vb9
    public final rc9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        l7b l7bVar = this.r;
        Context context = this.c;
        if (i == 0) {
            g7b g7bVar = new g7b(this, context, l7bVar.K0);
            g7bVar.getImageView().k0(7);
            frameLayout = g7bVar;
        } else if (i == 1) {
            frameLayout = new b44(context);
        } else if (i == 2) {
            frameLayout = new xa4(8, l7bVar.K0, this.c, true, false);
        } else if (i != 3) {
            frameLayout = null;
        } else {
            wue wueVar = l7bVar.K0;
            f7b f7bVar = new f7b(context);
            f7bVar.a = wueVar;
            View view = new View(context);
            f7bVar.c = view;
            int M = pm.M(28.0f);
            int i2 = ave.yf;
            ShapeDrawable Z = ave.Z(M, ave.q1(0.12f, ave.u0(i2, wueVar)));
            f7bVar.b = Z;
            Drawable e = c50.e(context, R.drawable.filled_add_sticker);
            bwe.x(f7bVar, e, i2, wueVar, PorterDuff.Mode.MULTIPLY);
            in2 in2Var = new in2(Z, e);
            int M2 = pm.M(56.0f);
            int M3 = pm.M(56.0f);
            in2Var.h = M2;
            in2Var.n = M3;
            int M4 = pm.M(24.0f);
            int M5 = pm.M(24.0f);
            in2Var.e = M4;
            in2Var.f = M5;
            view.setBackground(in2Var);
            u8i.a(view);
            f7bVar.addView(view, g2i.e(56, 56, 17));
            frameLayout = f7bVar;
        }
        return new bb9(frameLayout);
    }
}
