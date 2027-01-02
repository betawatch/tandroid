// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class if9 extends nz0 {
    public final int R1;
    public final xjf S1;
    public jgf T1;
    public final FrameLayout U1;
    public final FrameLayout V1;
    public final sj9 W1;
    public final FrameLayout X1;
    public final qu3 Y1;
    public final e61 Z1;
    public boolean a2;
    public int b2;
    public prc c2;

    public if9(int i, ave aveVar, xjf xjfVar, Context context) {
        super(context, (e) null, true, false, aveVar);
        this.R1 = i;
        this.S1 = xjfVar;
        int i2 = eve.U6;
        q0(i2);
        G(i2);
        FrameLayout frameLayout = new FrameLayout(context);
        this.U1 = frameLayout;
        TextView textView = new TextView(context);
        textView.setText(md6.M0(2131754013, null));
        final byte b = 1;
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(pm.o());
        int i3 = eve.A6;
        fwe.X(textView, i3, aveVar);
        textView.setGravity(19);
        frameLayout.addView(textView, f2i.d(-1, 56.0f, 51, 22.0f, 6.0f, 56.0f, 0.0f));
        this.B1 = pm.M(-8.0f);
        ImageView m = vd4.m(context, R.drawable.ic_close_white);
        m.setScaleType(ImageView.ScaleType.CENTER);
        fwe.s(m, i3, aveVar, PorterDuff.Mode.SRC_IN);
        bai.a(m);
        final byte b2 = 0;
        m.setOnClickListener(new View.OnClickListener(this) { // from class: gf9
            public final /* synthetic */ if9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                if9 if9Var = this.b;
                switch (b3) {
                    case 0:
                        if9Var.dismiss();
                        break;
                    default:
                        qu3 qu3Var = if9Var.Y1;
                        if (!if9Var.a2) {
                            prc prcVar = if9Var.c2;
                            if (prcVar == null) {
                                String trim = qu3Var.d.getText().toString().trim();
                                if (!TextUtils.isEmpty(trim)) {
                                    if9Var.a2 = true;
                                    if9Var.Z1.setLoading(true);
                                    z7e z7eVar = new z7e();
                                    txb txbVar = new txb();
                                    txbVar.custom_prompt = trim;
                                    z7eVar.tone = txbVar;
                                    if9Var.b2 = ConnectionsManager.getInstance(if9Var.R1).sendRequest(z7eVar, new df5(if9Var, (byte) 24));
                                    pm.x1(qu3Var.d);
                                    break;
                                }
                            } else {
                                xjf xjfVar2 = if9Var.S1;
                                if (xjfVar2 != null) {
                                    xjfVar2.a(prcVar);
                                }
                                if9Var.dismiss();
                                break;
                            }
                        }
                        break;
                }
            }
        });
        frameLayout.addView(m, f2i.d(48, 48.0f, 53, 0.0f, 10.0f, 12.0f, 0.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.V1 = frameLayout2;
        sj9 sj9Var = new sj9(i, aveVar, context);
        this.W1 = sj9Var;
        sj9Var.setPadding(pm.M(14.0f), pm.M(12.0f), pm.M(14.0f), pm.M(12.0f));
        int M = pm.M(12.0f);
        int i4 = eve.X5;
        ShapeDrawable Z = eve.Z(M, eve.u0(i4, aveVar));
        bwe M2 = fwe.M(i4);
        sj9Var.setBackground(Z);
        fwe.j(sj9Var, Z, M2, null, aveVar);
        frameLayout2.addView(sj9Var, f2i.c(-2.0f, -1));
        frameLayout2.setPadding(pm.M(12.0f), pm.M(12.0f), pm.M(12.0f), 0);
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.X1 = frameLayout3;
        qu3 qu3Var = new qu3(context, md6.M0(2131754011, null), true, false, rd7.w1(i).r4.j0.f(), aveVar);
        this.Y1 = qu3Var;
        pu3 pu3Var = qu3Var.d;
        pu3Var.setImeOptions(6);
        pu3Var.setMaxLines(5);
        ShapeDrawable Z2 = eve.Z(pm.M(20.0f), eve.u0(i4, aveVar));
        bwe M3 = fwe.M(i4);
        qu3Var.setBackground(Z2);
        fwe.j(qu3Var, Z2, M3, null, aveVar);
        pu3Var.addTextChangedListener(new jx4(this, (byte) 20));
        frameLayout3.addView(qu3Var, f2i.c(-2.0f, -1));
        frameLayout3.setPadding(pm.M(12.0f), 0, pm.M(12.0f), 0);
        e61 g = dja.g(24, aveVar, context, true);
        this.Z1 = g;
        g.i(md6.M0(2131754012, null), false, true);
        g.setOnClickListener(new View.OnClickListener(this) { // from class: gf9
            public final /* synthetic */ if9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                if9 if9Var = this.b;
                switch (b3) {
                    case 0:
                        if9Var.dismiss();
                        break;
                    default:
                        qu3 qu3Var2 = if9Var.Y1;
                        if (!if9Var.a2) {
                            prc prcVar = if9Var.c2;
                            if (prcVar == null) {
                                String trim = qu3Var2.d.getText().toString().trim();
                                if (!TextUtils.isEmpty(trim)) {
                                    if9Var.a2 = true;
                                    if9Var.Z1.setLoading(true);
                                    z7e z7eVar = new z7e();
                                    txb txbVar = new txb();
                                    txbVar.custom_prompt = trim;
                                    z7eVar.tone = txbVar;
                                    if9Var.b2 = ConnectionsManager.getInstance(if9Var.R1).sendRequest(z7eVar, new df5(if9Var, (byte) 24));
                                    pm.x1(qu3Var2.d);
                                    break;
                                }
                            } else {
                                xjf xjfVar2 = if9Var.S1;
                                if (xjfVar2 != null) {
                                    xjfVar2.a(prcVar);
                                }
                                if9Var.dismiss();
                                break;
                            }
                        }
                        break;
                }
            }
        });
        this.b.addView(g, f2i.d(-1, 48.0f, 87, 12.0f, 12.0f, 12.0f, 12.0f));
        ((ViewGroup.MarginLayoutParams) g.getLayoutParams()).leftMargin += this.v0;
        ((ViewGroup.MarginLayoutParams) g.getLayoutParams()).rightMargin += this.v0;
        wb3 wb3Var = new wb3();
        wb3Var.m = false;
        wb3Var.C = false;
        wb3Var.o(q33.h);
        wb3Var.n(350L);
        this.m1.setItemAnimator(wb3Var);
        a89 a89Var = this.m1;
        int i5 = this.v0;
        a89Var.setPadding(i5, 0, i5, pm.M(72.0f));
        this.m1.setClipToPadding(false);
        this.T1.O(false);
        U0();
    }

    @Override // nz0
    public final z79 C0(a89 a89Var) {
        jgf jgfVar = new jgf(a89Var, getContext(), this.R1, 0, true, new uk8(this, (byte) 13), this.K0);
        this.T1 = jgfVar;
        return jgfVar;
    }

    @Override // nz0
    public final CharSequence F0() {
        return md6.M0(2131754013, null);
    }

    public final void U0() {
        prc prcVar = this.c2;
        e61 e61Var = this.Z1;
        if (prcVar != null) {
            e61Var.setEnabled(true);
        } else {
            e61Var.setEnabled(!TextUtils.isEmpty(this.Y1.d.getText().toString().trim()));
        }
    }

    @Override // ny0, android.app.Dialog, android.content.DialogInterface, sh0
    public final void dismiss() {
        if (this.b2 != 0) {
            ConnectionsManager.getInstance(this.R1).cancelRequest(this.b2, true);
            this.b2 = 0;
        }
        pm.x1(this.Y1.d);
        super.dismiss();
    }

    @Override // ny0, android.app.Dialog
    public final void show() {
        super.show();
        pm.i3(new xs8(this, (byte) 28), 200L);
    }
}
