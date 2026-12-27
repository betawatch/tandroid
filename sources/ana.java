// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.Editable;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ana extends e04 {
    public final /* synthetic */ eo0 I;
    public final /* synthetic */ int J;
    public final /* synthetic */ fna K;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ana(fna fnaVar, Context context, b6b b6bVar, String str, int i, krd krdVar, eo0 eo0Var, int i2) {
        super(context, b6bVar, str, true, i, krdVar);
        this.K = fnaVar;
        this.I = eo0Var;
        this.J = i2;
    }

    @Override // e04
    public final void b(Editable editable) {
        TLRPC.TL_textWithEntities tL_textWithEntities;
        fna fnaVar = this.K;
        vh7 vh7Var = fnaVar.g2;
        TLRPC.MessageAction messageAction = fnaVar.f2;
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
        CharSequence[] charSequenceArr = {fnaVar.n2.getText()};
        tL_textWithEntities.entities = q57.e0(this.J).Z(charSequenceArr, true, true);
        tL_textWithEntities.text = charSequenceArr[0].toString();
        vh7Var.Z5();
        fnaVar.e2.c0(vh7Var, true);
        fnaVar.o2.O(true);
        fnaVar.X0(true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int M = an.M(10.0f);
        int measuredWidth = getMeasuredWidth() - an.M(10.0f);
        int measuredHeight = getMeasuredHeight();
        eo0 eo0Var = this.I;
        eo0Var.setBounds(M, 0, measuredWidth, measuredHeight);
        eo0Var.draw(canvas);
        super.dispatchDraw(canvas);
    }

    @Override // e04, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        setPadding(an.M(16.0f), 0, an.M(12.0f), 0);
        super.onMeasure(i, i2);
    }
}
