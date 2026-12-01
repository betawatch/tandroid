// default package

import android.graphics.Point;
import android.graphics.RectF;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class si3 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ jr7 e;
    public final /* synthetic */ TLObject f;
    public final /* synthetic */ TLObject h;

    public /* synthetic */ si3(yk3 yk3Var, TLRPC.Chat chat, long j, boolean z, TLRPC.User user, boolean z2) {
        this.e = yk3Var;
        this.f = chat;
        this.c = j;
        this.b = z;
        this.h = user;
        this.d = z2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLObject tLObject = this.h;
        TLObject tLObject2 = this.f;
        jr7 jr7Var = this.e;
        switch (b) {
            case 0:
                yk3 yk3Var = (yk3) jr7Var;
                TLRPC.Chat chat = (TLRPC.Chat) tLObject2;
                TLRPC.User user = (TLRPC.User) tLObject;
                long j = this.c;
                boolean z = this.b;
                if (chat == null) {
                    yk3Var.getMessagesController().V(0, j, z);
                    if (user != null && user.bot && this.d) {
                        yk3Var.getMessagesController().u(user.id);
                    }
                } else if (ae2.r0(chat)) {
                    yk3Var.getMessagesController().V(0, j, z);
                } else {
                    yk3Var.getMessagesController().e0(-j, yk3Var.getMessagesController().X1(Long.valueOf(yk3Var.getUserConfig().e())), null, z, z);
                }
                yk3Var.getMessagesController().H(yk3Var.Y2);
                break;
            default:
                ugb ugbVar = (ugb) jr7Var;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) tLObject2;
                TLRPC.InputGroupCall inputGroupCall = (TLRPC.InputGroupCall) tLObject;
                boolean z2 = this.b;
                long j2 = this.c;
                if (!z2) {
                    dd6.N = dd6.g(ugbVar.b, ugbVar.c, storyItem, j2, storyItem.id, z2, inputGroupCall, true, this.d);
                }
                pgb pgbVar = ugbVar.G;
                if (pgbVar != null) {
                    pgbVar.f(false);
                }
                ugbVar.G = null;
                ugbVar.K = false;
                RectF rectF = ugbVar.I;
                Point point = gl.q;
                rectF.set(0.0f, 0.0f, point.x, point.y);
                ugbVar.H = gl.M(8.0f);
                ugbVar.p(true);
                e S = LaunchActivity.S();
                storyItem.dialogId = j2;
                storyItem.justUploaded = true;
                S.getOrCreateStoryViewer().J(ugbVar.b, storyItem, null);
                nr7.f(ugbVar.c).k(nr7.F2, Long.valueOf(inputGroupCall.id));
                break;
        }
    }

    public /* synthetic */ si3(ugb ugbVar, boolean z, TL_stories.StoryItem storyItem, long j, TLRPC.InputGroupCall inputGroupCall, boolean z2) {
        this.e = ugbVar;
        this.b = z;
        this.f = storyItem;
        this.c = j;
        this.h = inputGroupCall;
        this.d = z2;
    }
}
