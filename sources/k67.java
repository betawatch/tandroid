// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class k67 extends FrameLayout {
    public final ci6 H;
    public final ArrayList I;
    public final iu1 J;
    public final bn0 K;
    public ylc a;
    public final boolean b;
    public final ku1 c;
    public final r57 d;
    public final i67 e;
    public final lr1 f;
    public ValueAnimator h;
    public final w8d n;
    public final jlb r;
    public boolean s;
    public boolean w;
    public final int x;
    public boolean y;

    public k67(Context context, ku1 ku1Var, bn0 bn0Var, r57 r57Var, w8d w8dVar, jlb jlbVar, int i, iu1 iu1Var, int i2, final boolean z) {
        super(context);
        this.H = new ci6(this, (byte) 6);
        this.I = new ArrayList(10);
        this.b = z;
        this.c = ku1Var;
        this.x = i;
        this.K = bn0Var;
        this.n = w8dVar;
        this.r = jlbVar;
        this.d = r57Var;
        this.J = iu1Var;
        byte b = 3;
        this.f = new lr1(this, context, iu1Var, b);
        i67 i67Var = new i67(context, iu1Var);
        this.e = i67Var;
        zm0 c = bn0Var.c(i67Var, null, false);
        c.q(n3h.k(iu1Var));
        c.V.e = true;
        c.r(pm.M(8.0f));
        c.s(pm.M(16.0f));
        i67Var.setBackground(c);
        int i3 = 0;
        for (int i4 = 0; i4 < 3; i4++) {
            if (i4 == 0 && r57Var.a != null) {
                this.e.a(0, md6.M0(2131748153, null));
            } else if (i4 != 1 || r57Var.b == null || z) {
                if (i4 == 2 && r57Var.c != null && !z) {
                    this.e.a(2, md6.M0(2131748156, null));
                }
            } else {
                this.e.a(1, md6.M0(2131748157, null));
            }
            if (i4 == i2) {
                i3 = this.e.a.size() - 1;
            }
        }
        this.f.setAdapter(new qo0(b, context, this));
        this.f.setPosition(i3);
        this.e.setSelectedTab(i3);
        addView(this.e, f2i.e(-1, 66, 87));
        addView(this.f, f2i.d(-1, -1.0f, jq7.D1, 0.0f, 0.0f, 0.0f, 66.0f));
        this.e.setOnTabClick(new ik3(this, (byte) 29));
        setOnTouchListener(new View.OnTouchListener() { // from class: s57
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                if (motionEvent.getAction() == 1 && !z) {
                    k67.this.a(true);
                }
                return true;
            }
        });
        this.s = true;
        setAlpha(0.0f);
        setScaleX(0.95f);
        setScaleY(0.95f);
        animate().alpha(1.0f).scaleX(1.0f).setDuration(250L).setInterpolator(oa2.V).scaleY(1.0f);
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x007e, code lost:
    
        if (r3.k != null) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x008b, code lost:
    
        r2 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0089, code lost:
    
        r2 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0087, code lost:
    
        if (r3.l != null) goto L38;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(boolean z) {
        int i;
        boolean z2;
        if (this.s) {
            this.s = false;
            animate().alpha(0.0f).scaleX(0.95f).scaleY(0.95f).setDuration(250L).setInterpolator(oa2.V).setListener(new ph4(this, z, (byte) 12));
            int i2 = 0;
            while (true) {
                View[] viewArr = this.f.e;
                if (i2 >= viewArr.length) {
                    break;
                }
                View view = viewArr[i2];
                if (view instanceof f67) {
                    f67 f67Var = (f67) view;
                    if (f67Var.a == 0) {
                        f67Var.k();
                        break;
                    }
                }
                i2++;
            }
            hs1 hs1Var = (hs1) this;
            ku1 ku1Var = hs1Var.L;
            bu1 bu1Var = null;
            ku1Var.ob = null;
            ku1Var.w5();
            r57 r57Var = ku1Var.C5;
            byte b = 1;
            if (r57Var != null) {
                bu1 bu1Var2 = ku1Var.I5;
                if (bu1Var2 == null) {
                    bu1Var2 = r57Var.d;
                    ku1Var.I5 = bu1Var2;
                }
                bu1 bu1Var3 = r57Var.d;
                if (bu1Var3 == null) {
                    ku1Var.I5 = null;
                } else {
                    bu1Var = bu1Var2;
                }
                if (bu1Var != null && bu1Var.m && bu1Var3 != null && bu1Var3.m) {
                    if (!bu1Var3.g) {
                        if (!bu1Var3.h) {
                            z2 = !TextUtils.isEmpty(bu1Var3.i);
                        }
                    }
                    if (z2) {
                        bu1 bu1Var4 = ku1Var.C5.d;
                        ku1Var.I5 = bu1Var4;
                        bu1Var4.f = false;
                        if (ku1Var.wc == 2) {
                            ku1Var.vc(ku1Var.K5, bu1Var4);
                        }
                    }
                }
                bu1 bu1Var5 = ku1Var.I5;
                if (bu1Var5 != null) {
                    bu1Var5.f = false;
                    r57 r57Var2 = ku1Var.C5;
                    bu1Var5.b = r57Var2.e;
                    bu1Var5.c = r57Var2.f;
                    bu1Var5.f();
                    if (ku1Var.wc == 2) {
                        ku1Var.vc(ku1Var.K5, ku1Var.I5);
                    }
                } else {
                    ArrayList arrayList = new ArrayList();
                    p57 p57Var = ku1Var.C5.b;
                    if (p57Var != null) {
                        p57Var.b(arrayList);
                    }
                    ku1Var.L6();
                }
            }
            if (ku1Var.ic && z) {
                pm.i3(new gs1(hs1Var, b), 50L);
                ku1Var.ic = false;
            }
            Activity parentActivity = ku1Var.getParentActivity();
            i = ((e) ku1Var).classGuid;
            pm.a3(parentActivity, i);
        }
    }

    public abstract void b();

    public abstract void c(boolean z);

    public void setSendAsPeer(ylc ylcVar) {
        this.a = ylcVar;
        int i = 0;
        while (true) {
            View[] viewArr = this.f.e;
            if (i >= viewArr.length) {
                return;
            }
            View view = viewArr[i];
            if (view != null) {
                f67 f67Var = (f67) view;
                if (f67Var.a == 1) {
                    f67Var.i();
                }
            }
            i++;
        }
    }
}
