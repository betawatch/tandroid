// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class kq1 extends FrameLayout implements tue {
    public s8d a;
    public final aa6 b;
    public final zm4 c;
    public boolean d;
    public int e;
    public final /* synthetic */ wu1 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kq1(wu1 wu1Var, Context context, int i, z77 z77Var) {
        super(context);
        this.f = wu1Var;
        this.a = null;
        if (!z77Var.u4()) {
            z77Var.d5();
        }
        zm4 zm4Var = new zm4(context, null);
        this.c = zm4Var;
        zm4Var.e(ave.A8, ave.c6, -1);
        zm4Var.setViewType(13);
        zm4Var.setIsSingleCell(false);
        addView(zm4Var, g2i.c(-1.0f, -2));
        aa6 aa6Var = new aa6(context, null);
        this.b = aa6Var;
        aa6Var.setTextSize(1, 14.0f);
        aa6Var.setGravity(19);
        bwe.X(aa6Var, ave.y8, null);
        bwe.G(aa6Var, ave.Rc, null);
        aa6Var.setEllipsize(TextUtils.TruncateAt.END);
        aa6Var.setSingleLine();
        aa6Var.setLines(1);
        aa6Var.setMaxLines(1);
        addView(aa6Var, g2i.d(-1, -2.0f, 19, 12.0f, 0.0f, 12.0f, 0.0f));
        t2e t2eVar = new t2e();
        t2eVar.channel = gg7.w1(i).j1(-z77.E0(z77Var.k));
        t2eVar.id = z77Var.j1();
        aa6Var.setAlpha(0.0f);
        ConnectionsManager.getInstance(i).sendRequest(t2eVar, new f22(this, i, (byte) 3));
        setBackground(ave.W(ave.v0(null, ave.C5, false), 6, 0));
        setEnabled(false);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        View view = (View) getParent();
        if (view != null && view.getWidth() > 0) {
            i = View.MeasureSpec.makeMeasureSpec(view.getWidth(), TLObject.FLAG_30);
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(pm.M(36.0f), TLObject.FLAG_30);
        this.d = true;
        zm4 zm4Var = this.c;
        boolean z = zm4Var.getVisibility() == 0;
        aa6 aa6Var = this.b;
        aa6Var.setVisibility(8);
        if (z) {
            zm4Var.setVisibility(8);
        }
        super.onMeasure(i, makeMeasureSpec);
        if (z) {
            zm4Var.getLayoutParams().width = getMeasuredWidth();
            zm4Var.setVisibility(0);
        }
        aa6Var.setVisibility(0);
        aa6Var.getLayoutParams().width = getMeasuredWidth() - pm.M(24.0f);
        this.d = false;
        super.onMeasure(i, makeMeasureSpec);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.d) {
            return;
        }
        super.requestLayout();
    }

    @Override // tue
    public final void updateColors() {
        try {
            int v0 = ave.v0(null, ave.C5, false);
            if (v0 != this.e) {
                this.e = v0;
                ave.G1(getBackground(), v0, true);
            }
            invalidate();
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override // tue
    public final void addColorKeys(HashSet hashSet) {
    }
}
