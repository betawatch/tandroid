// default package

import android.content.Context;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.Premium.LimitPreviewView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class mw3 extends on9 {
    public final bqd c;
    public final int d;
    public final boolean e;
    public final ArrayList f;
    public final z09 h;
    public int n;
    public hw3 r;
    public final boolean s;

    public mw3(int i, bqd bqdVar) {
        ArrayList arrayList = new ArrayList();
        this.f = arrayList;
        this.s = true;
        this.c = bqdVar;
        z09 z09Var = new z09(fqd.uk, fqd.vk, fqd.wk, fqd.xk, bqdVar);
        this.h = z09Var;
        z09Var.o = 0.0f;
        z09Var.p = 0.0f;
        z09Var.q = 1.0f;
        wp7 w1 = wp7.w1(i);
        String M0 = oo6.M0(2131749021, null);
        ft ftVar = w1.r4;
        arrayList.add(new nw3(ftVar.B3.f(), ftVar.C3.f(), M0, oo6.a0(null, null, 2131749022, Integer.valueOf(ftVar.C3.f()))));
        String M02 = oo6.M0(2131746812, null);
        tw2 tw2Var = ftVar.u1;
        arrayList.add(new nw3(ftVar.t1.f(), tw2Var.f(), M02, oo6.a0(null, null, 2131746813, Integer.valueOf(tw2Var.f()))));
        String M03 = oo6.M0(2131746153, null);
        tw2 tw2Var2 = ftVar.v1;
        arrayList.add(new nw3(ftVar.x3.f(), tw2Var2.f(), M03, oo6.a0(null, null, 2131746154, Integer.valueOf(tw2Var2.f()))));
        String M04 = oo6.M0(2131745464, null);
        tw2 tw2Var3 = ftVar.k1;
        arrayList.add(new nw3(ftVar.j1.f(), tw2Var3.f(), M04, oo6.a0(null, null, 2131745465, Integer.valueOf(tw2Var3.f()))));
        String M05 = oo6.M0(2131750762, null);
        tw2 tw2Var4 = ftVar.m1;
        arrayList.add(new nw3(ftVar.l1.f(), tw2Var4.f(), M05, oo6.a0(null, null, 2131750763, Integer.valueOf(tw2Var4.f()))));
        arrayList.add(new nw3(ftVar.A1.f(), ftVar.B1.f(), oo6.M0(2131753673, null), oo6.a0(null, null, 2131753674, Integer.valueOf(tw2Var4.f()))));
        arrayList.add(new nw3(ftVar.w1.f(), ftVar.x1.f(), oo6.M0(2131752497, null), oo6.a0(null, null, 2131752498, Integer.valueOf(tw2Var4.f()))));
        String M06 = oo6.M0(2131750529, null);
        tw2 tw2Var5 = ftVar.q1;
        arrayList.add(new nw3(ftVar.p1.f(), tw2Var5.f(), M06, oo6.a0(null, null, 2131750530, Integer.valueOf(tw2Var5.f()))));
        String M07 = oo6.M0(2131752139, null);
        tw2 tw2Var6 = ftVar.s1;
        arrayList.add(new nw3(ftVar.r1.f(), tw2Var6.f(), M07, oo6.a0(null, null, 2131752140, Integer.valueOf(tw2Var6.f()))));
        arrayList.add(new nw3(3, 4, oo6.M0(2131751733, null), oo6.a0(null, null, 2131751734, 4)));
        String M08 = oo6.M0(2131744842, null);
        tw2 tw2Var7 = ftVar.h2;
        arrayList.add(new nw3(ftVar.g2.f(), tw2Var7.f(), M08, oo6.a0(null, null, 2131744843, Integer.valueOf(tw2Var7.f()))));
        this.d = 1;
        this.e = true;
        this.d = arrayList.size() + 1;
    }

    @Override // on9
    public final boolean D(qo9 qo9Var) {
        return false;
    }

    @Override // un9
    public final int b() {
        return this.d;
    }

    @Override // un9
    public final int d(int i) {
        if (i == 0) {
            return 1;
        }
        return i == 0 ? 2 : 0;
    }

    @Override // un9
    public final void t(qo9 qo9Var, int i) {
        if (qo9Var.f == 0) {
            ow3 ow3Var = (ow3) qo9Var.a;
            int i2 = i - (this.e ? 1 : 0);
            ArrayList arrayList = this.f;
            ow3Var.a((nw3) arrayList.get(i2));
            LimitPreviewView limitPreviewView = ow3Var.c;
            limitPreviewView.J = ((nw3) arrayList.get(i2)).e;
            limitPreviewView.c = this.n;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v2, types: [android.view.ViewGroup, b6] */
    /* JADX WARN: Type inference failed for: r15v5, types: [ow3] */
    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        ns4 ns4Var;
        Context context = viewGroup.getContext();
        bqd bqdVar = this.c;
        if (i != 1) {
            if (i != 2) {
                ?? ow3Var = new ow3(context, bqdVar);
                hw3 hw3Var = this.r;
                LimitPreviewView limitPreviewView = ow3Var.c;
                limitPreviewView.setParentViewForGradien(hw3Var);
                limitPreviewView.setStaticGradinet(this.h);
                ns4Var = ow3Var;
            } else {
                ns4Var = new ns4(context, 16, (byte) 0);
            }
        } else if (this.s) {
            ?? b6Var = new b6(context, (byte) 13);
            LinearLayout j = dd9.j(context, 0);
            ImageView imageView = new ImageView(context);
            imageView.setImageDrawable(a19.c(context.getDrawable(R.drawable.other_2x_large), a19.d().a));
            j.addView(imageView, hyg.d(40, 28.0f, 16, 0.0f, 0.0f, 8.0f, 0.0f));
            TextView textView = new TextView(context);
            textView.setText(oo6.M0(2131751272, null));
            textView.setGravity(17);
            textView.setTextSize(1, 20.0f);
            hrd.X(textView, fqd.A6, bqdVar);
            textView.setTypeface(an.o());
            j.addView(textView, hyg.e(-2, -2, 16));
            b6Var.addView(j, hyg.e(-2, -2, 17));
            ns4Var = b6Var;
        } else {
            ns4Var = new ns4(context, 64, (byte) 0);
        }
        return cz6.h(ns4Var, ns4Var, -1, -2);
    }
}
