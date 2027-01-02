// default package

import android.content.Context;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class mx1 extends h77 {
    public final /* synthetic */ jwf H0;
    public final /* synthetic */ ChatActivityEnterView I0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mx1(ChatActivityEnterView chatActivityEnterView, Context context, ave aveVar, jwf jwfVar) {
        super(context, aveVar);
        this.I0 = chatActivityEnterView;
        this.H0 = jwfVar;
    }

    @Override // h77
    public final void m(long j) {
        this.I0.setEffectId(j);
        jwf jwfVar = this.H0;
        if (jwfVar != null) {
            jwfVar.invalidate();
        }
    }
}
