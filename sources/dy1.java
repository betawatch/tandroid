// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class dy1 extends wcf {
    public final /* synthetic */ ey1 o1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dy1(ey1 ey1Var, Context context, e eVar, ddf ddfVar, ave aveVar) {
        super(context, eVar, ddfVar, aveVar);
        this.o1 = ey1Var;
    }

    @Override // wcf, ny0, android.app.Dialog, android.content.DialogInterface, sh0
    public final void dismiss() {
        super.dismiss();
        ChatActivityEnterView chatActivityEnterView = this.o1.a;
        if (chatActivityEnterView.S3 == this) {
            chatActivityEnterView.S3 = null;
        }
        iy1 iy1Var = chatActivityEnterView.R3;
        if (iy1Var != null) {
            iy1Var.D(false);
        }
    }
}
