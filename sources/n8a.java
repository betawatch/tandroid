// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.Editable;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class n8a extends cu3 {
    public final /* synthetic */ jl0 F;
    public final /* synthetic */ int G;
    public final /* synthetic */ s8a H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n8a(s8a s8aVar, Context context, rqa rqaVar, String str, int i, trb trbVar, jl0 jl0Var, int i2) {
        super(context, rqaVar, str, true, i, trbVar);
        this.H = s8aVar;
        this.F = jl0Var;
        this.G = i2;
    }

    @Override // cu3
    public final void b(Editable editable) {
        TLRPC.TL_textWithEntities tL_textWithEntities;
        s8a s8aVar = this.H;
        a77 a77Var = s8aVar.h2;
        TLRPC.MessageAction messageAction = s8aVar.g2;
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
        CharSequence[] charSequenceArr = {s8aVar.o2.getText()};
        tL_textWithEntities.entities = qu6.d0(this.G).Y(charSequenceArr, true, true);
        tL_textWithEntities.text = charSequenceArr[0].toString();
        a77Var.K5();
        s8aVar.f2.j0(a77Var, true);
        s8aVar.p2.O(true);
        s8aVar.c1(true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int M = hl.M(10.0f);
        int measuredWidth = getMeasuredWidth() - hl.M(10.0f);
        int measuredHeight = getMeasuredHeight();
        jl0 jl0Var = this.F;
        jl0Var.setBounds(M, 0, measuredWidth, measuredHeight);
        jl0Var.draw(canvas);
        super.dispatchDraw(canvas);
    }

    @Override // cu3, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        setPadding(hl.M(16.0f), 0, hl.M(12.0f), 0);
        super.onMeasure(i, i2);
    }
}
