// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.Editable;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ama extends d04 {
    public final /* synthetic */ eo0 I;
    public final /* synthetic */ int J;
    public final /* synthetic */ fma K;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ama(fma fmaVar, Context context, c5b c5bVar, String str, int i, bqd bqdVar, eo0 eo0Var, int i2) {
        super(context, c5bVar, str, true, i, bqdVar);
        this.K = fmaVar;
        this.I = eo0Var;
        this.J = i2;
    }

    @Override // d04
    public final void b(Editable editable) {
        TLRPC.TL_textWithEntities tL_textWithEntities;
        fma fmaVar = this.K;
        hh7 hh7Var = fmaVar.g2;
        TLRPC.MessageAction messageAction = fmaVar.f2;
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
        CharSequence[] charSequenceArr = {fmaVar.n2.getText()};
        tL_textWithEntities.entities = c57.e0(this.J).Z(charSequenceArr, true, true);
        tL_textWithEntities.text = charSequenceArr[0].toString();
        hh7Var.Z5();
        fmaVar.e2.c0(hh7Var, true);
        fmaVar.o2.O(true);
        fmaVar.X0(true);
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

    @Override // d04, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        setPadding(an.M(16.0f), 0, an.M(12.0f), 0);
        super.onMeasure(i, i2);
    }
}
