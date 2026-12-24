// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.Editable;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class sfa extends qw3 {
    public final /* synthetic */ qm0 F;
    public final /* synthetic */ int G;
    public final /* synthetic */ xfa H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sfa(xfa xfaVar, Context context, oya oyaVar, String str, int i, k0c k0cVar, qm0 qm0Var, int i2) {
        super(context, oyaVar, str, true, i, k0cVar);
        this.H = xfaVar;
        this.F = qm0Var;
        this.G = i2;
    }

    @Override // qw3
    public final void b(Editable editable) {
        TLRPC.TL_textWithEntities tL_textWithEntities;
        xfa xfaVar = this.H;
        fc7 fc7Var = xfaVar.d2;
        TLRPC.MessageAction messageAction = xfaVar.c2;
        if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
            tL_textWithEntities = new TLRPC.TL_textWithEntities();
            ((TLRPC.TL_messageActionStarGift) messageAction).message = tL_textWithEntities;
        } else if (messageAction instanceof TLRPC.TL_messageActionGiftCode) {
            TLRPC.TL_messageActionGiftCode tL_messageActionGiftCode = (TLRPC.TL_messageActionGiftCode) messageAction;
            tL_messageActionGiftCode.flags |= 16;
            tL_textWithEntities = new TLRPC.TL_textWithEntities();
            tL_messageActionGiftCode.message = tL_textWithEntities;
        } else {
            if (!(messageAction instanceof TLRPC.TL_messageActionGiftPremium)) {
                return;
            }
            TLRPC.TL_messageActionGiftPremium tL_messageActionGiftPremium = (TLRPC.TL_messageActionGiftPremium) messageAction;
            tL_messageActionGiftPremium.flags |= 16;
            tL_textWithEntities = new TLRPC.TL_textWithEntities();
            tL_messageActionGiftPremium.message = tL_textWithEntities;
        }
        CharSequence[] charSequenceArr = {xfaVar.k2.getText()};
        tL_textWithEntities.entities = uz6.e0(this.G).Z(charSequenceArr, true, true);
        tL_textWithEntities.text = charSequenceArr[0].toString();
        fc7Var.X5();
        xfaVar.b2.d0(fc7Var, true);
        xfaVar.l2.O(true);
        xfaVar.X0(true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int M = bm.M(10.0f);
        int measuredWidth = getMeasuredWidth() - bm.M(10.0f);
        int measuredHeight = getMeasuredHeight();
        qm0 qm0Var = this.F;
        qm0Var.setBounds(M, 0, measuredWidth, measuredHeight);
        qm0Var.draw(canvas);
        super.dispatchDraw(canvas);
    }

    @Override // qw3, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        setPadding(bm.M(16.0f), 0, bm.M(12.0f), 0);
        super.onMeasure(i, i2);
    }
}
