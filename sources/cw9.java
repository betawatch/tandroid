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
import org.telegram.tgnet.tl.TL_aicompose;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class cw9 extends e11 {
    public final int R1;
    public final qhe S1;
    public wde T1;
    public final FrameLayout U1;
    public final FrameLayout V1;
    public final e1a W1;
    public final FrameLayout X1;
    public final q04 Y1;
    public final z71 Z1;
    public boolean a2;
    public int b2;
    public r7c c2;

    public cw9(int i, krd krdVar, qhe qheVar, Context context) {
        super(context, (e) null, true, false, krdVar);
        this.R1 = i;
        this.S1 = qheVar;
        int i2 = ord.U6;
        q0(i2);
        G(i2);
        FrameLayout frameLayout = new FrameLayout(context);
        this.U1 = frameLayout;
        TextView textView = new TextView(context);
        textView.setText(qo6.M0(2131754013, null));
        final byte b = 1;
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(an.o());
        int i3 = ord.A6;
        qsd.X(textView, i3, krdVar);
        textView.setGravity(19);
        frameLayout.addView(textView, tzg.d(-1, 56.0f, 51, 22.0f, 6.0f, 56.0f, 0.0f));
        this.B1 = an.M(-8.0f);
        ImageView l = kl4.l(context, R.drawable.ic_close_white);
        l.setScaleType(ImageView.ScaleType.CENTER);
        qsd.s(l, i3, krdVar, PorterDuff.Mode.SRC_IN);
        m6h.a(l);
        final byte b2 = 0;
        l.setOnClickListener(new View.OnClickListener(this) { // from class: bw9
            public final /* synthetic */ cw9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                cw9 cw9Var = this.b;
                switch (b3) {
                    case 0:
                        cw9Var.dismiss();
                        break;
                    default:
                        q04 q04Var = cw9Var.Y1;
                        if (!cw9Var.a2) {
                            r7c r7cVar = cw9Var.c2;
                            if (r7cVar == null) {
                                String trim = q04Var.d.getText().toString().trim();
                                if (!TextUtils.isEmpty(trim)) {
                                    cw9Var.a2 = true;
                                    cw9Var.Z1.setLoading(true);
                                    w3d w3dVar = new w3d();
                                    TL_aicompose.inputAiComposeToneSingleUse inputaicomposetonesingleuse = new TL_aicompose.inputAiComposeToneSingleUse();
                                    inputaicomposetonesingleuse.custom_prompt = trim;
                                    w3dVar.tone = inputaicomposetonesingleuse;
                                    cw9Var.b2 = ConnectionsManager.getInstance(cw9Var.R1).sendRequest(w3dVar, new lk5(cw9Var, (byte) 25));
                                    an.x1(q04Var.d);
                                    break;
                                }
                            } else {
                                qhe qheVar2 = cw9Var.S1;
                                if (qheVar2 != null) {
                                    qheVar2.a(r7cVar);
                                }
                                cw9Var.dismiss();
                                break;
                            }
                        }
                        break;
                }
            }
        });
        frameLayout.addView(l, tzg.d(48, 48.0f, 53, 0.0f, 10.0f, 12.0f, 0.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.V1 = frameLayout2;
        e1a e1aVar = new e1a(i, krdVar, context);
        this.W1 = e1aVar;
        e1aVar.setPadding(an.M(14.0f), an.M(12.0f), an.M(14.0f), an.M(12.0f));
        int M = an.M(12.0f);
        int i4 = ord.X5;
        ShapeDrawable Z = ord.Z(M, ord.u0(i4, krdVar));
        msd M2 = qsd.M(i4);
        e1aVar.setBackground(Z);
        qsd.j(e1aVar, Z, M2, null, krdVar);
        frameLayout2.addView(e1aVar, tzg.c(-2.0f, -1));
        frameLayout2.setPadding(an.M(12.0f), an.M(12.0f), an.M(12.0f), 0);
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.X1 = frameLayout3;
        q04 q04Var = new q04(context, qo6.M0(2131754011, null), true, false, kq7.w1(i).r4.j0.f(), krdVar);
        this.Y1 = q04Var;
        p04 p04Var = q04Var.d;
        p04Var.setImeOptions(6);
        p04Var.setMaxLines(5);
        ShapeDrawable Z2 = ord.Z(an.M(20.0f), ord.u0(i4, krdVar));
        msd M3 = qsd.M(i4);
        q04Var.setBackground(Z2);
        qsd.j(q04Var, Z2, M3, null, krdVar);
        p04Var.addTextChangedListener(new is6(this, (byte) 11));
        frameLayout3.addView(q04Var, tzg.c(-2.0f, -1));
        frameLayout3.setPadding(an.M(12.0f), 0, an.M(12.0f), 0);
        z71 g = ayb.g(24, krdVar, context, true);
        this.Z1 = g;
        g.i(qo6.M0(2131754012, null), false, true);
        g.setOnClickListener(new View.OnClickListener(this) { // from class: bw9
            public final /* synthetic */ cw9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                cw9 cw9Var = this.b;
                switch (b3) {
                    case 0:
                        cw9Var.dismiss();
                        break;
                    default:
                        q04 q04Var2 = cw9Var.Y1;
                        if (!cw9Var.a2) {
                            r7c r7cVar = cw9Var.c2;
                            if (r7cVar == null) {
                                String trim = q04Var2.d.getText().toString().trim();
                                if (!TextUtils.isEmpty(trim)) {
                                    cw9Var.a2 = true;
                                    cw9Var.Z1.setLoading(true);
                                    w3d w3dVar = new w3d();
                                    TL_aicompose.inputAiComposeToneSingleUse inputaicomposetonesingleuse = new TL_aicompose.inputAiComposeToneSingleUse();
                                    inputaicomposetonesingleuse.custom_prompt = trim;
                                    w3dVar.tone = inputaicomposetonesingleuse;
                                    cw9Var.b2 = ConnectionsManager.getInstance(cw9Var.R1).sendRequest(w3dVar, new lk5(cw9Var, (byte) 25));
                                    an.x1(q04Var2.d);
                                    break;
                                }
                            } else {
                                qhe qheVar2 = cw9Var.S1;
                                if (qheVar2 != null) {
                                    qheVar2.a(r7cVar);
                                }
                                cw9Var.dismiss();
                                break;
                            }
                        }
                        break;
                }
            }
        });
        this.b.addView(g, tzg.d(-1, 48.0f, 87, 12.0f, 12.0f, 12.0f, 12.0f));
        ((ViewGroup.MarginLayoutParams) g.getLayoutParams()).leftMargin += this.v0;
        ((ViewGroup.MarginLayoutParams) g.getLayoutParams()).rightMargin += this.v0;
        lh3 lh3Var = new lh3();
        lh3Var.m = false;
        lh3Var.C = false;
        lh3Var.o(d93.h);
        lh3Var.n(350L);
        this.m1.setItemAnimator(lh3Var);
        oo9 oo9Var = this.m1;
        int i5 = this.v0;
        oo9Var.setPadding(i5, 0, i5, an.M(72.0f));
        this.m1.setClipToPadding(false);
        this.T1.O(false);
        U0();
    }

    @Override // e11
    public final no9 C0(oo9 oo9Var) {
        wde wdeVar = new wde(oo9Var, getContext(), this.R1, 0, true, new hz8(this, (byte) 13), this.K0);
        this.T1 = wdeVar;
        return wdeVar;
    }

    @Override // e11
    public final CharSequence F0() {
        return qo6.M0(2131754013, null);
    }

    public final void U0() {
        r7c r7cVar = this.c2;
        z71 z71Var = this.Z1;
        if (r7cVar != null) {
            z71Var.setEnabled(true);
        } else {
            z71Var.setEnabled(!TextUtils.isEmpty(this.Y1.d.getText().toString().trim()));
        }
    }

    @Override // d01, android.app.Dialog, android.content.DialogInterface, si0
    public final void dismiss() {
        if (this.b2 != 0) {
            ConnectionsManager.getInstance(this.R1).cancelRequest(this.b2, true);
            this.b2 = 0;
        }
        an.x1(this.Y1.d);
        super.dismiss();
    }

    @Override // d01, android.app.Dialog
    public final void show() {
        super.show();
        an.i3(new d99(this, (byte) 27), 200L);
    }
}
