// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class b57 extends FrameLayout {
    public final pc0 a;
    public final bf0 b;
    public final gta c;
    public final gta d;
    public TLRPC.TL_chatInviteImporter e;
    public boolean f;

    /* JADX WARN: Multi-variable type inference failed */
    public b57(Context context, final a57 a57Var, boolean z) {
        super(context);
        int i;
        float f;
        this.a = new pc0((hvb) null);
        bf0 bf0Var = new bf0(getContext());
        this.b = bf0Var;
        gta gtaVar = new gta(getContext());
        this.c = gtaVar;
        gta gtaVar2 = new gta(getContext());
        this.d = gtaVar2;
        bf0Var.setRoundRadius(pl.M(23.0f));
        addView(bf0Var, j0f.d(46, 46.0f, ag6.a0 ? 5 : 3, 12.0f, 8.0f, 12.0f, 0.0f));
        gtaVar.setGravity(ag6.a0 ? 5 : 3);
        final byte b = 1;
        gtaVar.setMaxLines(1);
        jwb.W(gtaVar, lvb.G6, null);
        gtaVar.setTextSize(17);
        gtaVar.setTypeface(pl.o());
        boolean z2 = ag6.a0;
        addView(gtaVar, j0f.d(-1, -2.0f, 48, z2 ? 12.0f : 74.0f, 12.0f, z2 ? 74.0f : 12.0f, 0.0f));
        gtaVar2.setGravity(ag6.a0 ? 5 : 3);
        gtaVar2.setMaxLines(1);
        jwb.W(gtaVar2, lvb.y6, null);
        gtaVar2.setTextSize(14);
        boolean z3 = ag6.a0;
        addView(gtaVar2, j0f.d(-1, -2.0f, 48, z3 ? 12.0f : 74.0f, 36.0f, z3 ? 74.0f : 12.0f, 0.0f));
        int M = pl.M(17.0f);
        TextView textView = new TextView(getContext());
        Object[] objArr = 0;
        textView.setBackground(dvb.f(lvb.Fi, 16.0f));
        textView.setGravity((ag6.a0 ? 5 : 3) | 16);
        textView.setMaxLines(1);
        textView.setPadding(M, 0, M, 0);
        textView.setText(ag6.M0(z ? 2131754371 : 2131754366, null));
        jwb.X(textView, lvb.Ji, null);
        textView.setTextSize(14.0f);
        textView.setTypeface(pl.o());
        final Object[] objArr2 = objArr == true ? 1 : 0;
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: z47
            public final /* synthetic */ b57 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = objArr2;
                a57 a57Var2 = a57Var;
                b57 b57Var = this.b;
                switch (b2) {
                    case 0:
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter = b57Var.e;
                        if (tL_chatInviteImporter != null) {
                            ((n57) a57Var2).d(tL_chatInviteImporter, true);
                            break;
                        }
                        break;
                    default:
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter2 = b57Var.e;
                        if (tL_chatInviteImporter2 != null) {
                            ((n57) a57Var2).d(tL_chatInviteImporter2, false);
                            break;
                        }
                        break;
                }
            }
        });
        boolean z4 = ag6.a0;
        if (z4) {
            i = 5;
            f = 0.0f;
        } else {
            i = 3;
            f = 73.0f;
        }
        addView(textView, j0f.d(-2, 32.0f, i, f, 62.0f, z4 ? 73.0f : 0.0f, 0.0f));
        float measureText = textView.getPaint().measureText(textView.getText().toString()) + (M << 1);
        TextView textView2 = new TextView(getContext());
        int M2 = pl.M(16.0f);
        textView2.setBackground(lvb.i0(M2, M2, M2, M2, 0, lvb.w0(null, lvb.i6, false), -16777216));
        textView2.setGravity((ag6.a0 ? 5 : 3) | 16);
        textView2.setMaxLines(1);
        textView2.setPadding(M, 0, M, 0);
        textView2.setText(ag6.M0(2131751326, null));
        jwb.X(textView2, lvb.n6, null);
        textView2.setTextSize(14.0f);
        textView2.setTypeface(pl.o());
        textView2.setOnClickListener(new View.OnClickListener(this) { // from class: z47
            public final /* synthetic */ b57 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                a57 a57Var2 = a57Var;
                b57 b57Var = this.b;
                switch (b2) {
                    case 0:
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter = b57Var.e;
                        if (tL_chatInviteImporter != null) {
                            ((n57) a57Var2).d(tL_chatInviteImporter, true);
                            break;
                        }
                        break;
                    default:
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter2 = b57Var.e;
                        if (tL_chatInviteImporter2 != null) {
                            ((n57) a57Var2).d(tL_chatInviteImporter2, false);
                            break;
                        }
                        break;
                }
            }
        });
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, pl.M(32.0f), ag6.a0 ? 5 : 3);
        layoutParams.topMargin = pl.M(62.0f);
        layoutParams.leftMargin = ag6.a0 ? 0 : (int) (pl.M(79.0f) + measureText);
        layoutParams.rightMargin = ag6.a0 ? (int) (measureText + pl.M(79.0f)) : 0;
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
            canvas.drawLine(ag6.a0 ? 0.0f : pl.M(72.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (ag6.a0 ? pl.M(72.0f) : 0), getMeasuredHeight() - 1, lvb.j0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pl.M(107.0f), TLObject.FLAG_30));
    }
}
