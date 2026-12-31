// default package

import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ph4 extends sz0 {
    public int R1;
    public final mf7 S1;
    public final ArrayList T1;
    public final FrameLayout U1;
    public i93 V1;
    public final TextView W1;
    public final ArrayList X1;
    public final ArrayList Y1;

    public ph4(e eVar, mf7 mf7Var, ArrayList arrayList) {
        super(eVar, false);
        ArrayList arrayList2 = new ArrayList();
        this.T1 = arrayList2;
        this.X1 = new ArrayList();
        this.Y1 = new ArrayList();
        this.S1 = mf7Var;
        if (arrayList != null) {
            arrayList2.addAll(arrayList);
        }
        Y0(false);
        this.n1.setTitle(V0(null));
        E(ave.v0(null, ave.b5, false));
        this.R1 = this.I0;
        TextView textView = new TextView(getContext());
        this.W1 = textView;
        textView.setTextSize(1, 14.0f);
        bwe.X(textView, ave.Bi, null);
        textView.setTypeface(pm.o());
        textView.setBackground(sue.f(ave.xi, 8.0f));
        textView.setText(rf6.M0(2131750564, null));
        textView.setGravity(17);
        textView.setOnClickListener(new dg3(this, (byte) 13));
        FrameLayout.LayoutParams d = g2i.d(-1, 48.0f, 87, 16.0f, 10.0f, 16.0f, 10.0f);
        int i = d.leftMargin;
        int i2 = this.v0;
        d.leftMargin = i + i2;
        d.rightMargin += i2;
        this.b.addView(textView, d);
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.U1 = frameLayout;
        this.b.addView(frameLayout, g2i.d(-1, 100.0f, 80, 6.0f, 0.0f, 6.0f, 0.0f));
        X0();
    }

    public static void W0(e eVar, mf7 mf7Var, lj4 lj4Var) {
        long currentTimeMillis = System.currentTimeMillis();
        h4e h4eVar = new h4e();
        q0c q0cVar = new q0c();
        h4eVar.chatlist = q0cVar;
        q0cVar.filter_id = mf7Var.a;
        eVar.getConnectionsManager().sendRequest(h4eVar, new lu0((Object) eVar, (Object) mf7Var, (Object) lj4Var, currentTimeMillis, (byte) 1));
    }

    @Override // sz0
    public final qb9 B0(rb9 rb9Var) {
        i93 i93Var = new i93(this, (byte) 4);
        this.V1 = i93Var;
        return i93Var;
    }

    @Override // sz0
    public final CharSequence E0() {
        return V0(null);
    }

    @Override // sz0
    public final void L0(cqa cqaVar) {
        rb9 rb9Var = this.m1;
        rb9Var.setOverScrollMode(2);
        rb9Var.setOnItemClickListener(new t(this, (byte) 29));
        ad3 ad3Var = new ad3();
        ad3Var.m = false;
        ad3Var.C = false;
        ad3Var.o(t43.h);
        ad3Var.n(350L);
        rb9Var.setItemAnimator(ad3Var);
    }

    public final void U0() {
        mf7 mf7Var;
        e eVar;
        ArrayList<h4c> arrayList = new ArrayList<>();
        int i = 0;
        while (true) {
            mf7Var = this.S1;
            int size = mf7Var.h.size();
            eVar = this.q1;
            if (i >= size) {
                break;
            }
            long longValue = ((Long) mf7Var.h.get(i)).longValue();
            if (longValue < 0 && yh4.q0(eVar.getMessagesController().O0(Long.valueOf(-longValue)))) {
                arrayList.add(eVar.getMessagesController().n1(longValue));
            }
            i++;
        }
        if (arrayList.isEmpty()) {
            dismiss();
            eVar.presentFragment(new zg4(mf7Var, null));
            return;
        }
        f4e f4eVar = new f4e();
        q0c q0cVar = new q0c();
        f4eVar.chatlist = q0cVar;
        q0cVar.filter_id = mf7Var.a;
        f4eVar.peers = arrayList;
        f4eVar.title = "";
        eVar.getConnectionsManager().sendRequest(f4eVar, new hg(this, (byte) 25));
    }

    public final CharSequence V0(ysa ysaVar) {
        Object obj;
        mf7 mf7Var = this.S1;
        if (mf7Var != null) {
            Paint.FontMetricsInt fontMetricsInt = ysaVar == null ? null : ysaVar.getPaint().getFontMetricsInt();
            obj = z77.Q5(wx3.m(new SpannableStringBuilder(mf7Var.b), fontMetricsInt, false, null, 0), mf7Var.c, fontMetricsInt, false);
        } else {
            obj = "";
        }
        return rf6.V(null, null, 2131750561, obj);
    }

    public final void X0() {
        ArrayList arrayList = this.T1;
        this.W1.setVisibility(arrayList.isEmpty() ? 0 : 8);
        this.m1.setPadding(pm.M(6.0f), 0, pm.M(6.0f), arrayList.isEmpty() ? pm.M(68.0f) : 0);
    }

    public final void Y0(boolean z) {
        ArrayList arrayList = this.X1;
        arrayList.clear();
        ArrayList arrayList2 = this.Y1;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        th4 th4Var = new th4(0, false);
        th4Var.d = null;
        arrayList2.add(th4Var);
        ArrayList arrayList3 = this.T1;
        if (!arrayList3.isEmpty()) {
            arrayList2.add(th4.d(null));
            arrayList2.add(new th4(8, false));
            for (int i = 0; i < arrayList3.size(); i++) {
                oxb oxbVar = (oxb) arrayList3.get(i);
                th4 th4Var2 = new th4(7, false);
                th4Var2.m = oxbVar;
                arrayList2.add(th4Var2);
            }
        }
        i93 i93Var = this.V1;
        if (i93Var != null) {
            if (z) {
                i93Var.E(arrayList, arrayList2);
            } else {
                this.m1.getAdapter().f();
            }
        }
    }

    @Override // sy0
    public final void l0() {
        int v0;
        super.l0();
        try {
            if (this.I0 != this.R1 || (v0 = ave.v0(null, ave.b5, false)) == this.I0) {
                return;
            }
            E(v0);
            this.R1 = this.I0;
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }
}
