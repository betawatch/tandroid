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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class dv9 extends e11 {
    public final int R1;
    public final ege S1;
    public kce T1;
    public final FrameLayout U1;
    public final FrameLayout V1;
    public final f0a W1;
    public final FrameLayout X1;
    public final p04 Y1;
    public final y71 Z1;
    public boolean a2;
    public int b2;
    public j6c c2;

    public dv9(int i, bqd bqdVar, ege egeVar, Context context) {
        super(context, (e) null, true, false, bqdVar);
        this.R1 = i;
        this.S1 = egeVar;
        int i2 = fqd.U6;
        q0(i2);
        G(i2);
        FrameLayout frameLayout = new FrameLayout(context);
        this.U1 = frameLayout;
        TextView textView = new TextView(context);
        textView.setText(oo6.M0(2131754013, null));
        final byte b = 1;
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(an.o());
        int i3 = fqd.A6;
        hrd.X(textView, i3, bqdVar);
        textView.setGravity(19);
        frameLayout.addView(textView, hyg.d(-1, 56.0f, 51, 22.0f, 6.0f, 56.0f, 0.0f));
        this.B1 = an.M(-8.0f);
        ImageView l = jl4.l(context, R.drawable.ic_close_white);
        l.setScaleType(ImageView.ScaleType.CENTER);
        hrd.s(l, i3, bqdVar, PorterDuff.Mode.SRC_IN);
        y4h.a(l);
        final byte b2 = 0;
        l.setOnClickListener(new View.OnClickListener(this) { // from class: cv9
            public final /* synthetic */ dv9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                dv9 dv9Var = this.b;
                switch (b3) {
                    case 0:
                        dv9Var.dismiss();
                        break;
                    default:
                        p04 p04Var = dv9Var.Y1;
                        if (!dv9Var.a2) {
                            j6c j6cVar = dv9Var.c2;
                            if (j6cVar == null) {
                                String trim = p04Var.d.getText().toString().trim();
                                if (!TextUtils.isEmpty(trim)) {
                                    dv9Var.a2 = true;
                                    dv9Var.Z1.setLoading(true);
                                    o2d o2dVar = new o2d();
                                    TL_aicompose.inputAiComposeToneSingleUse inputaicomposetonesingleuse = new TL_aicompose.inputAiComposeToneSingleUse();
                                    inputaicomposetonesingleuse.custom_prompt = trim;
                                    o2dVar.tone = inputaicomposetonesingleuse;
                                    dv9Var.b2 = ConnectionsManager.getInstance(dv9Var.R1).sendRequest(o2dVar, new jk5(dv9Var, (byte) 25));
                                    an.x1(p04Var.d);
                                    break;
                                }
                            } else {
                                ege egeVar2 = dv9Var.S1;
                                if (egeVar2 != null) {
                                    egeVar2.a(j6cVar);
                                }
                                dv9Var.dismiss();
                                break;
                            }
                        }
                        break;
                }
            }
        });
        frameLayout.addView(l, hyg.d(48, 48.0f, 53, 0.0f, 10.0f, 12.0f, 0.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.V1 = frameLayout2;
        f0a f0aVar = new f0a(i, bqdVar, context);
        this.W1 = f0aVar;
        f0aVar.setPadding(an.M(14.0f), an.M(12.0f), an.M(14.0f), an.M(12.0f));
        int M = an.M(12.0f);
        int i4 = fqd.X5;
        ShapeDrawable Z = fqd.Z(M, fqd.u0(i4, bqdVar));
        drd M2 = hrd.M(i4);
        f0aVar.setBackground(Z);
        hrd.j(f0aVar, Z, M2, null, bqdVar);
        frameLayout2.addView(f0aVar, hyg.c(-2.0f, -1));
        frameLayout2.setPadding(an.M(12.0f), an.M(12.0f), an.M(12.0f), 0);
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.X1 = frameLayout3;
        p04 p04Var = new p04(context, oo6.M0(2131754011, null), true, false, wp7.w1(i).r4.i0.f(), bqdVar);
        this.Y1 = p04Var;
        o04 o04Var = p04Var.d;
        o04Var.setImeOptions(6);
        o04Var.setMaxLines(5);
        ShapeDrawable Z2 = fqd.Z(an.M(20.0f), fqd.u0(i4, bqdVar));
        drd M3 = hrd.M(i4);
        p04Var.setBackground(Z2);
        hrd.j(p04Var, Z2, M3, null, bqdVar);
        o04Var.addTextChangedListener(new gs6(this, (byte) 11));
        frameLayout3.addView(p04Var, hyg.c(-2.0f, -1));
        frameLayout3.setPadding(an.M(12.0f), 0, an.M(12.0f), 0);
        y71 g = uwb.g(24, bqdVar, context, true);
        this.Z1 = g;
        g.i(oo6.M0(2131754012, null), false, true);
        g.setOnClickListener(new View.OnClickListener(this) { // from class: cv9
            public final /* synthetic */ dv9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                dv9 dv9Var = this.b;
                switch (b3) {
                    case 0:
                        dv9Var.dismiss();
                        break;
                    default:
                        p04 p04Var2 = dv9Var.Y1;
                        if (!dv9Var.a2) {
                            j6c j6cVar = dv9Var.c2;
                            if (j6cVar == null) {
                                String trim = p04Var2.d.getText().toString().trim();
                                if (!TextUtils.isEmpty(trim)) {
                                    dv9Var.a2 = true;
                                    dv9Var.Z1.setLoading(true);
                                    o2d o2dVar = new o2d();
                                    TL_aicompose.inputAiComposeToneSingleUse inputaicomposetonesingleuse = new TL_aicompose.inputAiComposeToneSingleUse();
                                    inputaicomposetonesingleuse.custom_prompt = trim;
                                    o2dVar.tone = inputaicomposetonesingleuse;
                                    dv9Var.b2 = ConnectionsManager.getInstance(dv9Var.R1).sendRequest(o2dVar, new jk5(dv9Var, (byte) 25));
                                    an.x1(p04Var2.d);
                                    break;
                                }
                            } else {
                                ege egeVar2 = dv9Var.S1;
                                if (egeVar2 != null) {
                                    egeVar2.a(j6cVar);
                                }
                                dv9Var.dismiss();
                                break;
                            }
                        }
                        break;
                }
            }
        });
        this.b.addView(g, hyg.d(-1, 48.0f, 87, 12.0f, 12.0f, 12.0f, 12.0f));
        ((ViewGroup.MarginLayoutParams) g.getLayoutParams()).leftMargin += this.v0;
        ((ViewGroup.MarginLayoutParams) g.getLayoutParams()).rightMargin += this.v0;
        kh3 kh3Var = new kh3();
        kh3Var.m = false;
        kh3Var.C = false;
        kh3Var.o(c93.h);
        kh3Var.n(350L);
        this.m1.setItemAnimator(kh3Var);
        pn9 pn9Var = this.m1;
        int i5 = this.v0;
        pn9Var.setPadding(i5, 0, i5, an.M(72.0f));
        this.m1.setClipToPadding(false);
        this.T1.O(false);
        U0();
    }

    @Override // e11
    public final on9 C0(pn9 pn9Var) {
        kce kceVar = new kce(pn9Var, getContext(), this.R1, 0, true, new hy8(this, (byte) 13), this.K0);
        this.T1 = kceVar;
        return kceVar;
    }

    @Override // e11
    public final CharSequence F0() {
        return oo6.M0(2131754013, null);
    }

    public final void U0() {
        j6c j6cVar = this.c2;
        y71 y71Var = this.Z1;
        if (j6cVar != null) {
            y71Var.setEnabled(true);
        } else {
            y71Var.setEnabled(!TextUtils.isEmpty(this.Y1.d.getText().toString().trim()));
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
        an.i3(new e89(this, (byte) 27), 200L);
    }
}
