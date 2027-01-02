// default package

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class hc9 extends FrameLayout implements xue {
    public int a;
    public rhd b;
    public crc c;
    public brc d;
    public final FrameLayout e;
    public final ogf f;
    public final up0 h;
    public ef1 n;
    public FrameLayout r;
    public e61 s;
    public final /* synthetic */ ic9 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hc9(ic9 ic9Var, Context context) {
        super(context);
        this.w = ic9Var;
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setPadding(0, pm.m, 0, 0);
        frameLayout.setClipToPadding(true);
        addView(frameLayout, f2i.e(-1, -1, jq7.D1));
        int i = ic9.u1;
        up0 up0Var = new up0(context, ic9Var.K0);
        TextView textView = (TextView) up0Var.b;
        this.h = up0Var;
        up0Var.e = new gc9(this, (byte) 0);
        if (ic9Var.n1) {
            textView.setText(md6.M0(2131745763, null));
        } else if (ic9Var.o1) {
            textView.setText(md6.M0(2131745724, null));
        } else {
            textView.setText(md6.M0(2131745772, null));
        }
        ((ye0) up0Var.d).a(eve.u0(eve.A6, ic9Var.K0));
        fwe.h(eve.b5, ic9Var.K0, up0Var);
        addView(up0Var, f2i.e(-1, -2, 55));
        byte b = 9;
        ogf ogfVar = new ogf(context, ic9Var.a, 0, true, new uk8(this, b), new jx8(this, b), null, ic9Var.K0);
        this.f = ogfVar;
        ogfVar.setClipToPadding(false);
        ogfVar.i3.j1(true);
        ogfVar.setOnScrollListener(new d67(this, (byte) 16));
        frameLayout.addView(ogfVar, f2i.c(-1.0f, -1));
    }

    public final void a(int i) {
        this.a = i;
        this.h.a(i != 0);
        ogf ogfVar = this.f;
        if (ogfVar != null) {
            ogfVar.j3.O(true);
        }
    }

    public final void b(brc brcVar) {
        this.b = null;
        this.c = null;
        this.d = brcVar;
        this.f.j3.O(false);
        if (this.n != null) {
            pm.i3(new gc9(this, (byte) 1), 120L);
        }
    }

    @Override // xue
    public final void updateColors() {
        ye0 ye0Var;
        try {
            up0 up0Var = this.h;
            if (up0Var == null || (ye0Var = (ye0) up0Var.d) == null) {
                return;
            }
            int i = eve.A6;
            ic9 ic9Var = this.w;
            int i2 = ic9.u1;
            ye0Var.a(eve.u0(i, ic9Var.K0));
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
    }
}
