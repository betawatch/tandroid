// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class p71 extends FrameLayout implements xue {
    public final ke a;
    public final wo b;
    public final wo c;

    public p71(Context context) {
        super(context);
        ke keVar = new ke((byte) 7, context, this);
        this.a = keVar;
        int i = eve.xi;
        keVar.setBackground(wue.f(i, 24.0f));
        keVar.setImportantForAccessibility(1);
        bai.b(keVar, 0.02f, 1.2f);
        if (md6.a0) {
            TextView textView = new TextView(context);
            textView.setText(md6.M0(2131752021, null));
            textView.setGravity(17);
            sr2.s(textView, 1, 14.0f);
            fwe.X(textView, eve.Bi, null);
            keVar.addView(textView, f2i.e(-2, -1, 17));
        }
        wo woVar = new wo(true, true, true);
        this.b = woVar;
        q33 q33Var = q33.h;
        woVar.n(0.25f, 300L, q33Var);
        woVar.setCallback(keVar);
        woVar.w(pm.M(14.0f));
        woVar.t(md6.M0(2131752021, null), true, true);
        woVar.b = 5;
        woVar.x(pm.o());
        int i2 = eve.Bi;
        woVar.u(eve.v0(null, i2, false));
        wo woVar2 = new wo(true, true, true);
        this.c = woVar2;
        woVar2.n(0.25f, 300L, q33Var);
        woVar2.setCallback(keVar);
        woVar2.w(pm.M(14.0f));
        woVar2.x(pm.o());
        woVar2.u(eve.s(eve.v0(null, i, false), eve.q1(0.7f, eve.v0(null, i2, false))));
        woVar2.t("", true, true);
        keVar.setContentDescription(TextUtils.concat(woVar.i, "\t", woVar2.i));
        addView(keVar, f2i.d(-1, 48.0f, jq7.D1, 16.0f, 16.0f, 16.0f, 16.0f));
    }

    public final void a(long j, boolean z) {
        String M0 = z ? md6.M0(2131752021, null) : md6.M0(2131751973, null);
        wo woVar = this.b;
        woVar.t(M0, true, true);
        String j0 = j <= 0 ? "" : pm.j0(j, false, false);
        wo woVar2 = this.c;
        woVar2.t(j0, true, true);
        setDisabled(j <= 0);
        ke keVar = this.a;
        keVar.invalidate();
        keVar.setContentDescription(TextUtils.concat(woVar.i, "\t", woVar2.i));
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eve.xi));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }

    public void setDisabled(boolean z) {
        ke keVar = this.a;
        keVar.animate().cancel();
        keVar.animate().alpha(z ? 0.65f : 1.0f).start();
        keVar.setClickable(!z);
    }

    @Override // xue
    public final void updateColors() {
        try {
            wo woVar = this.b;
            if (woVar != null) {
                woVar.u(eve.v0(null, eve.Bi, false));
            }
            wo woVar2 = this.c;
            if (woVar2 != null) {
                woVar2.u(eve.s(eve.v0(null, eve.xi, false), eve.q1(0.7f, eve.v0(null, eve.Bi, false))));
            }
            ke keVar = this.a;
            if (keVar != null) {
                keVar.invalidate();
            }
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }
}
