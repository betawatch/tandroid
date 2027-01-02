// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class dq1 extends FrameLayout implements xue {
    public w8d a;
    public final x76 b;
    public final fl4 c;
    public boolean d;
    public int e;
    public final /* synthetic */ ku1 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dq1(ku1 ku1Var, Context context, int i, n57 n57Var) {
        super(context);
        this.f = ku1Var;
        this.a = null;
        if (!n57Var.u4()) {
            n57Var.d5();
        }
        fl4 fl4Var = new fl4(context, null);
        this.c = fl4Var;
        fl4Var.e(eve.A8, eve.c6, -1);
        fl4Var.setViewType(13);
        fl4Var.setIsSingleCell(false);
        addView(fl4Var, f2i.c(-1.0f, -2));
        x76 x76Var = new x76(context, null);
        this.b = x76Var;
        x76Var.setTextSize(1, 14.0f);
        x76Var.setGravity(19);
        fwe.X(x76Var, eve.y8, null);
        fwe.G(x76Var, eve.Rc, null);
        x76Var.setEllipsize(TextUtils.TruncateAt.END);
        x76Var.setSingleLine();
        x76Var.setLines(1);
        x76Var.setMaxLines(1);
        addView(x76Var, f2i.d(-1, -2.0f, 19, 12.0f, 0.0f, 12.0f, 0.0f));
        y2e y2eVar = new y2e();
        y2eVar.channel = rd7.w1(i).j1(-n57.E0(n57Var.k));
        y2eVar.id = n57Var.j1();
        x76Var.setAlpha(0.0f);
        ConnectionsManager.getInstance(i).sendRequest(y2eVar, new s12(this, i, (byte) 3));
        setBackground(eve.W(eve.v0(null, eve.C5, false), 6, 0));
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
        fl4 fl4Var = this.c;
        boolean z = fl4Var.getVisibility() == 0;
        x76 x76Var = this.b;
        x76Var.setVisibility(8);
        if (z) {
            fl4Var.setVisibility(8);
        }
        super.onMeasure(i, makeMeasureSpec);
        if (z) {
            fl4Var.getLayoutParams().width = getMeasuredWidth();
            fl4Var.setVisibility(0);
        }
        x76Var.setVisibility(0);
        x76Var.getLayoutParams().width = getMeasuredWidth() - pm.M(24.0f);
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

    @Override // xue
    public final void updateColors() {
        try {
            int v0 = eve.v0(null, eve.C5, false);
            if (v0 != this.e) {
                this.e = v0;
                eve.G1(getBackground(), v0, true);
            }
            invalidate();
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
    }
}
