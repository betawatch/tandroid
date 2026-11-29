// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.Editable;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class n7a extends xu3 {
    public final /* synthetic */ jm0 F;
    public final /* synthetic */ int G;
    public final /* synthetic */ s7a H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n7a(s7a s7aVar, Context context, rpa rpaVar, String str, int i, wqb wqbVar, jm0 jm0Var, int i2) {
        super(context, rpaVar, str, true, i, wqbVar);
        this.H = s7aVar;
        this.F = jm0Var;
        this.G = i2;
    }

    @Override // xu3
    public final void b(Editable editable) {
        TLRPC.TL_textWithEntities tL_textWithEntities;
        s7a s7aVar = this.H;
        s67 s67Var = s7aVar.h2;
        TLRPC.MessageAction messageAction = s7aVar.g2;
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
        CharSequence[] charSequenceArr = {s7aVar.o2.getText()};
        tL_textWithEntities.entities = iu6.d0(this.G).Y(charSequenceArr, true, true);
        tL_textWithEntities.text = charSequenceArr[0].toString();
        s67Var.K5();
        s7aVar.f2.j0(s67Var, true);
        s7aVar.p2.O(true);
        s7aVar.c1(true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int L = hm.L(10.0f);
        int measuredWidth = getMeasuredWidth() - hm.L(10.0f);
        int measuredHeight = getMeasuredHeight();
        jm0 jm0Var = this.F;
        jm0Var.setBounds(L, 0, measuredWidth, measuredHeight);
        jm0Var.draw(canvas);
        super.dispatchDraw(canvas);
    }

    @Override // xu3, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        setPadding(hm.L(16.0f), 0, hm.L(12.0f), 0);
        super.onMeasure(i, i2);
    }
}
