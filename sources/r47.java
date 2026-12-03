// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class r47 extends FrameLayout {
    public final pc0 a;
    public final bf0 b;
    public final ura c;
    public final ura d;
    public TLRPC.TL_chatInviteImporter e;
    public boolean f;

    /* JADX WARN: Multi-variable type inference failed */
    public r47(Context context, final q47 q47Var, boolean z) {
        super(context);
        int i;
        float f;
        this.a = new pc0((stb) null);
        bf0 bf0Var = new bf0(getContext());
        this.b = bf0Var;
        ura uraVar = new ura(getContext());
        this.c = uraVar;
        ura uraVar2 = new ura(getContext());
        this.d = uraVar2;
        bf0Var.setRoundRadius(pl.M(23.0f));
        addView(bf0Var, sye.d(46, 46.0f, qf6.a0 ? 5 : 3, 12.0f, 8.0f, 12.0f, 0.0f));
        uraVar.setGravity(qf6.a0 ? 5 : 3);
        final byte b = 1;
        uraVar.setMaxLines(1);
        uub.W(uraVar, wtb.G6, null);
        uraVar.setTextSize(17);
        uraVar.setTypeface(pl.o());
        boolean z2 = qf6.a0;
        addView(uraVar, sye.d(-1, -2.0f, 48, z2 ? 12.0f : 74.0f, 12.0f, z2 ? 74.0f : 12.0f, 0.0f));
        uraVar2.setGravity(qf6.a0 ? 5 : 3);
        uraVar2.setMaxLines(1);
        uub.W(uraVar2, wtb.y6, null);
        uraVar2.setTextSize(14);
        boolean z3 = qf6.a0;
        addView(uraVar2, sye.d(-1, -2.0f, 48, z3 ? 12.0f : 74.0f, 36.0f, z3 ? 74.0f : 12.0f, 0.0f));
        int M = pl.M(17.0f);
        TextView textView = new TextView(getContext());
        Object[] objArr = 0;
        textView.setBackground(otb.f(wtb.Fi, 16.0f));
        textView.setGravity((qf6.a0 ? 5 : 3) | 16);
        textView.setMaxLines(1);
        textView.setPadding(M, 0, M, 0);
        textView.setText(qf6.M0(z ? 2131754371 : 2131754366, null));
        uub.X(textView, wtb.Ji, null);
        textView.setTextSize(14.0f);
        textView.setTypeface(pl.o());
        final Object[] objArr2 = objArr == true ? 1 : 0;
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: p47
            public final /* synthetic */ r47 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = objArr2;
                q47 q47Var2 = q47Var;
                r47 r47Var = this.b;
                switch (b2) {
                    case 0:
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter = r47Var.e;
                        if (tL_chatInviteImporter != null) {
                            ((d57) q47Var2).d(tL_chatInviteImporter, true);
                            break;
                        }
                        break;
                    default:
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter2 = r47Var.e;
                        if (tL_chatInviteImporter2 != null) {
                            ((d57) q47Var2).d(tL_chatInviteImporter2, false);
                            break;
                        }
                        break;
                }
            }
        });
        boolean z4 = qf6.a0;
        if (z4) {
            i = 5;
            f = 0.0f;
        } else {
            i = 3;
            f = 73.0f;
        }
        addView(textView, sye.d(-2, 32.0f, i, f, 62.0f, z4 ? 73.0f : 0.0f, 0.0f));
        float measureText = textView.getPaint().measureText(textView.getText().toString()) + (M << 1);
        TextView textView2 = new TextView(getContext());
        int M2 = pl.M(16.0f);
        textView2.setBackground(wtb.i0(M2, M2, M2, M2, 0, wtb.w0(null, wtb.i6, false), -16777216));
        textView2.setGravity((qf6.a0 ? 5 : 3) | 16);
        textView2.setMaxLines(1);
        textView2.setPadding(M, 0, M, 0);
        textView2.setText(qf6.M0(2131751326, null));
        uub.X(textView2, wtb.n6, null);
        textView2.setTextSize(14.0f);
        textView2.setTypeface(pl.o());
        textView2.setOnClickListener(new View.OnClickListener(this) { // from class: p47
            public final /* synthetic */ r47 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                q47 q47Var2 = q47Var;
                r47 r47Var = this.b;
                switch (b2) {
                    case 0:
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter = r47Var.e;
                        if (tL_chatInviteImporter != null) {
                            ((d57) q47Var2).d(tL_chatInviteImporter, true);
                            break;
                        }
                        break;
                    default:
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter2 = r47Var.e;
                        if (tL_chatInviteImporter2 != null) {
                            ((d57) q47Var2).d(tL_chatInviteImporter2, false);
                            break;
                        }
                        break;
                }
            }
        });
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, pl.M(32.0f), qf6.a0 ? 5 : 3);
        layoutParams.topMargin = pl.M(62.0f);
        layoutParams.leftMargin = qf6.a0 ? 0 : (int) (pl.M(79.0f) + measureText);
        layoutParams.rightMargin = qf6.a0 ? (int) (measureText + pl.M(79.0f)) : 0;
        addView(textView2, layoutParams);
    }

    public bf0 getAvatarImageView() {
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
            canvas.drawLine(qf6.a0 ? 0.0f : pl.M(72.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (qf6.a0 ? pl.M(72.0f) : 0), getMeasuredHeight() - 1, wtb.j0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pl.M(107.0f), TLObject.FLAG_30));
    }
}
