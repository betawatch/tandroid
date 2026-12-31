// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.Editable;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class p8a extends nv3 {
    public final /* synthetic */ cn0 I;
    public final /* synthetic */ int J;
    public final /* synthetic */ t8a K;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p8a(t8a t8aVar, Context context, cqa cqaVar, String str, int i, wue wueVar, cn0 cn0Var, int i2) {
        super(context, cqaVar, str, true, i, wueVar);
        this.K = t8aVar;
        this.I = cn0Var;
        this.J = i2;
    }

    @Override // nv3
    public final void b(Editable editable) {
        TLRPC.TL_textWithEntities tL_textWithEntities;
        t8a t8aVar = this.K;
        z77 z77Var = t8aVar.g2;
        gac gacVar = t8aVar.f2;
        if (gacVar instanceof hdc) {
            tL_textWithEntities = new TLRPC.TL_textWithEntities();
            ((hdc) gacVar).message = tL_textWithEntities;
        } else if (gacVar instanceof mbc) {
            mbc mbcVar = (mbc) gacVar;
            mbcVar.flags |= 16;
            tL_textWithEntities = new TLRPC.TL_textWithEntities();
            mbcVar.message = tL_textWithEntities;
        } else {
            if (!(gacVar instanceof obc)) {
                return;
            }
            obc obcVar = (obc) gacVar;
            obcVar.flags |= 16;
            tL_textWithEntities = new TLRPC.TL_textWithEntities();
            obcVar.message = tL_textWithEntities;
        }
        CharSequence[] charSequenceArr = {t8aVar.n2.getText()};
        tL_textWithEntities.entities = cw6.e0(this.J).Z(charSequenceArr, true, true);
        tL_textWithEntities.text = charSequenceArr[0].toString();
        z77Var.b6();
        t8aVar.e2.c0(z77Var, true);
        t8aVar.o2.O(true);
        t8aVar.X0(true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int M = pm.M(10.0f);
        int measuredWidth = getMeasuredWidth() - pm.M(10.0f);
        int measuredHeight = getMeasuredHeight();
        cn0 cn0Var = this.I;
        cn0Var.setBounds(M, 0, measuredWidth, measuredHeight);
        cn0Var.draw(canvas);
        super.dispatchDraw(canvas);
    }

    @Override // nv3, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        setPadding(pm.M(16.0f), 0, pm.M(12.0f), 0);
        super.onMeasure(i, i2);
    }
}
