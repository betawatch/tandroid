// default package

import android.content.DialogInterface;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mx1 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ tw7 c;

    public /* synthetic */ mx1(tw7 tw7Var, boolean z, byte b) {
        this.a = b;
        this.c = tw7Var;
        this.b = z;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean z = this.b;
        tw7 tw7Var = this.c;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) tw7Var;
                int i = ChatActivityEnterView.V7;
                boolean z2 = qc.b(chatActivityEnterView.R, chatActivityEnterView.m()) != null;
                if (z2 || z) {
                    bm.h3(new ww1(chatActivityEnterView, z2, (byte) 0), 180L);
                    break;
                }
            default:
                xnb xnbVar = (xnb) tw7Var;
                xnbVar.B2 = false;
                xnbVar.Y0.x(7, true);
                if (z) {
                    xnbVar.p(true);
                    break;
                }
                break;
        }
    }
}
