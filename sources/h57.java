// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class h57 extends FrameLayout {
    public final uc0 a;
    public final gf0 b;
    public final tta c;
    public final tta d;
    public TLRPC.TL_chatInviteImporter e;
    public boolean f;

    /* JADX WARN: Multi-variable type inference failed */
    public h57(Context context, final g57 g57Var, boolean z) {
        super(context);
        int i;
        float f;
        this.a = new uc0((nvb) null);
        gf0 gf0Var = new gf0(getContext());
        this.b = gf0Var;
        tta ttaVar = new tta(getContext());
        this.c = ttaVar;
        tta ttaVar2 = new tta(getContext());
        this.d = ttaVar2;
        gf0Var.setRoundRadius(ul.M(23.0f));
        addView(gf0Var, n0f.d(46, 46.0f, fg6.a0 ? 5 : 3, 12.0f, 8.0f, 12.0f, 0.0f));
        ttaVar.setGravity(fg6.a0 ? 5 : 3);
        final byte b = 1;
        ttaVar.setMaxLines(1);
        qwb.W(ttaVar, svb.G6, null);
        ttaVar.setTextSize(17);
        ttaVar.setTypeface(ul.o());
        boolean z2 = fg6.a0;
        addView(ttaVar, n0f.d(-1, -2.0f, 48, z2 ? 12.0f : 74.0f, 12.0f, z2 ? 74.0f : 12.0f, 0.0f));
        ttaVar2.setGravity(fg6.a0 ? 5 : 3);
        ttaVar2.setMaxLines(1);
        qwb.W(ttaVar2, svb.y6, null);
        ttaVar2.setTextSize(14);
        boolean z3 = fg6.a0;
        addView(ttaVar2, n0f.d(-1, -2.0f, 48, z3 ? 12.0f : 74.0f, 36.0f, z3 ? 74.0f : 12.0f, 0.0f));
        int M = ul.M(17.0f);
        TextView textView = new TextView(getContext());
        Object[] objArr = 0;
        textView.setBackground(jvb.f(svb.Di, 16.0f));
        textView.setGravity((fg6.a0 ? 5 : 3) | 16);
        textView.setMaxLines(1);
        textView.setPadding(M, 0, M, 0);
        textView.setText(fg6.M0(z ? 2131754371 : 2131754366, null));
        qwb.X(textView, svb.Hi, null);
        textView.setTextSize(14.0f);
        textView.setTypeface(ul.o());
        final Object[] objArr2 = objArr == true ? 1 : 0;
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: f57
            public final /* synthetic */ h57 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = objArr2;
                g57 g57Var2 = g57Var;
                h57 h57Var = this.b;
                switch (b2) {
                    case 0:
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter = h57Var.e;
                        if (tL_chatInviteImporter != null) {
                            ((t57) g57Var2).d(tL_chatInviteImporter, true);
                            break;
                        }
                        break;
                    default:
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter2 = h57Var.e;
                        if (tL_chatInviteImporter2 != null) {
                            ((t57) g57Var2).d(tL_chatInviteImporter2, false);
                            break;
                        }
                        break;
                }
            }
        });
        boolean z4 = fg6.a0;
        if (z4) {
            i = 5;
            f = 0.0f;
        } else {
            i = 3;
            f = 73.0f;
        }
        addView(textView, n0f.d(-2, 32.0f, i, f, 62.0f, z4 ? 73.0f : 0.0f, 0.0f));
        float measureText = textView.getPaint().measureText(textView.getText().toString()) + (M << 1);
        TextView textView2 = new TextView(getContext());
        int M2 = ul.M(16.0f);
        textView2.setBackground(svb.i0(M2, M2, M2, M2, 0, svb.x0(null, svb.i6, false), -16777216));
        textView2.setGravity((fg6.a0 ? 5 : 3) | 16);
        textView2.setMaxLines(1);
        textView2.setPadding(M, 0, M, 0);
        textView2.setText(fg6.M0(2131751327, null));
        qwb.X(textView2, svb.n6, null);
        textView2.setTextSize(14.0f);
        textView2.setTypeface(ul.o());
        textView2.setOnClickListener(new View.OnClickListener(this) { // from class: f57
            public final /* synthetic */ h57 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                g57 g57Var2 = g57Var;
                h57 h57Var = this.b;
                switch (b2) {
                    case 0:
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter = h57Var.e;
                        if (tL_chatInviteImporter != null) {
                            ((t57) g57Var2).d(tL_chatInviteImporter, true);
                            break;
                        }
                        break;
                    default:
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter2 = h57Var.e;
                        if (tL_chatInviteImporter2 != null) {
                            ((t57) g57Var2).d(tL_chatInviteImporter2, false);
                            break;
                        }
                        break;
                }
            }
        });
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, ul.M(32.0f), fg6.a0 ? 5 : 3);
        layoutParams.topMargin = ul.M(62.0f);
        layoutParams.leftMargin = fg6.a0 ? 0 : (int) (ul.M(79.0f) + measureText);
        layoutParams.rightMargin = fg6.a0 ? (int) (measureText + ul.M(79.0f)) : 0;
        addView(textView2, layoutParams);
    }

    public gf0 getAvatarImageView() {
        return this.b;
    }

    public TLRPC.TL_chatInviteImporter getImporter() {
        return this.e;
    }

    public String getStatus() {
        return this.d.getText().toString();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f) {
            canvas.drawLine(fg6.a0 ? 0.0f : ul.M(72.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (fg6.a0 ? ul.M(72.0f) : 0), getMeasuredHeight() - 1, svb.j0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ul.M(107.0f), TLObject.FLAG_30));
    }
}
