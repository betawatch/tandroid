// default package

import android.content.Context;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.Premium.LimitPreviewView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class mq3 extends z79 {
    public final ave c;
    public final int d;
    public final boolean e;
    public final ArrayList f;
    public final jn8 h;
    public int n;
    public hq3 r;
    public final boolean s;

    public mq3(int i, ave aveVar) {
        ArrayList arrayList = new ArrayList();
        this.f = arrayList;
        this.s = true;
        this.c = aveVar;
        jn8 jn8Var = new jn8(eve.uk, eve.vk, eve.wk, eve.xk, aveVar);
        this.h = jn8Var;
        jn8Var.o = 0.0f;
        jn8Var.p = 0.0f;
        jn8Var.q = 1.0f;
        rd7 w1 = rd7.w1(i);
        String M0 = md6.M0(2131749021, null);
        us usVar = w1.r4;
        arrayList.add(new nq3(usVar.D3.f(), usVar.E3.f(), M0, md6.a0(null, null, 2131749022, Integer.valueOf(usVar.E3.f()))));
        String M02 = md6.M0(2131746779, null);
        ur2 ur2Var = usVar.w1;
        arrayList.add(new nq3(usVar.v1.f(), ur2Var.f(), M02, md6.a0(null, null, 2131746780, Integer.valueOf(ur2Var.f()))));
        String M03 = md6.M0(2131746120, null);
        ur2 ur2Var2 = usVar.x1;
        arrayList.add(new nq3(usVar.z3.f(), ur2Var2.f(), M03, md6.a0(null, null, 2131746121, Integer.valueOf(ur2Var2.f()))));
        String M04 = md6.M0(2131745431, null);
        ur2 ur2Var3 = usVar.m1;
        arrayList.add(new nq3(usVar.l1.f(), ur2Var3.f(), M04, md6.a0(null, null, 2131745432, Integer.valueOf(ur2Var3.f()))));
        String M05 = md6.M0(2131750762, null);
        ur2 ur2Var4 = usVar.o1;
        arrayList.add(new nq3(usVar.n1.f(), ur2Var4.f(), M05, md6.a0(null, null, 2131750763, Integer.valueOf(ur2Var4.f()))));
        arrayList.add(new nq3(usVar.C1.f(), usVar.D1.f(), md6.M0(2131753673, null), md6.a0(null, null, 2131753674, Integer.valueOf(ur2Var4.f()))));
        arrayList.add(new nq3(usVar.y1.f(), usVar.z1.f(), md6.M0(2131752497, null), md6.a0(null, null, 2131752498, Integer.valueOf(ur2Var4.f()))));
        String M06 = md6.M0(2131750529, null);
        ur2 ur2Var5 = usVar.s1;
        arrayList.add(new nq3(usVar.r1.f(), ur2Var5.f(), M06, md6.a0(null, null, 2131750530, Integer.valueOf(ur2Var5.f()))));
        String M07 = md6.M0(2131752139, null);
        ur2 ur2Var6 = usVar.u1;
        arrayList.add(new nq3(usVar.t1.f(), ur2Var6.f(), M07, md6.a0(null, null, 2131752140, Integer.valueOf(ur2Var6.f()))));
        arrayList.add(new nq3(3, 4, md6.M0(2131751733, null), md6.a0(null, null, 2131751734, 4)));
        String M08 = md6.M0(2131744807, null);
        ur2 ur2Var7 = usVar.j2;
        arrayList.add(new nq3(usVar.i2.f(), ur2Var7.f(), M08, md6.a0(null, null, 2131744808, Integer.valueOf(ur2Var7.f()))));
        this.d = 1;
        this.e = true;
        this.d = arrayList.size() + 1;
    }

    @Override // z79
    public final boolean D(z89 z89Var) {
        return false;
    }

    @Override // d89
    public final int b() {
        return this.d;
    }

    @Override // d89
    public final int d(int i) {
        if (i == 0) {
            return 1;
        }
        return i == 0 ? 2 : 0;
    }

    @Override // d89
    public final void t(z89 z89Var, int i) {
        if (z89Var.f == 0) {
            oq3 oq3Var = (oq3) z89Var.a;
            int i2 = i - (this.e ? 1 : 0);
            ArrayList arrayList = this.f;
            oq3Var.a((nq3) arrayList.get(i2));
            LimitPreviewView limitPreviewView = oq3Var.c;
            limitPreviewView.J = ((nq3) arrayList.get(i2)).e;
            limitPreviewView.c = this.n;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v2, types: [android.view.ViewGroup, c6] */
    /* JADX WARN: Type inference failed for: r15v5, types: [oq3] */
    @Override // d89
    public final z89 x(ViewGroup viewGroup, int i) {
        nk4 nk4Var;
        Context context = viewGroup.getContext();
        ave aveVar = this.c;
        if (i != 1) {
            if (i != 2) {
                ?? oq3Var = new oq3(context, aveVar);
                hq3 hq3Var = this.r;
                LimitPreviewView limitPreviewView = oq3Var.c;
                limitPreviewView.setParentViewForGradien(hq3Var);
                limitPreviewView.setStaticGradinet(this.h);
                nk4Var = oq3Var;
            } else {
                nk4Var = new nk4(context, 16, (byte) 0);
            }
        } else if (this.s) {
            ?? c6Var = new c6(context, (byte) 14);
            LinearLayout j = s98.j(context, 0);
            ImageView imageView = new ImageView(context);
            imageView.setImageDrawable(kn8.c(context.getDrawable(R.drawable.other_2x_large), kn8.d().a));
            j.addView(imageView, f2i.d(40, 28.0f, 16, 0.0f, 0.0f, 8.0f, 0.0f));
            TextView textView = new TextView(context);
            textView.setText(md6.M0(2131751272, null));
            textView.setGravity(17);
            textView.setTextSize(1, 20.0f);
            fwe.X(textView, eve.A6, aveVar);
            textView.setTypeface(pm.o());
            j.addView(textView, f2i.e(-2, -2, 16));
            c6Var.addView(j, f2i.e(-2, -2, 17));
            nk4Var = c6Var;
        } else {
            nk4Var = new nk4(context, 64, (byte) 0);
        }
        return tm6.k(nk4Var, nk4Var, -1, -2);
    }
}
