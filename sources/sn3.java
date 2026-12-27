// default package

import android.graphics.Point;
import android.graphics.RectF;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class sn3 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ m28 e;
    public final /* synthetic */ TLObject f;
    public final /* synthetic */ TLObject h;

    public /* synthetic */ sn3(yp3 yp3Var, TLRPC.Chat chat, long j, boolean z, TLRPC.User user, boolean z2) {
        this.e = yp3Var;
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
        m28 m28Var = this.e;
        switch (b) {
            case 0:
                yp3 yp3Var = (yp3) m28Var;
                TLRPC.Chat chat = (TLRPC.Chat) tLObject2;
                TLRPC.User user = (TLRPC.User) tLObject;
                long j = this.c;
                boolean z = this.b;
                if (chat == null) {
                    yp3Var.getMessagesController().V(0, j, z);
                    if (user != null && user.bot && this.d) {
                        yp3Var.getMessagesController().u(user.id);
                    }
                } else if (xg2.r0(chat)) {
                    yp3Var.getMessagesController().V(0, j, z);
                } else {
                    yp3Var.getMessagesController().f0(-j, yp3Var.getMessagesController().b2(Long.valueOf(yp3Var.getUserConfig().e())), null, z, z);
                }
                yp3Var.getMessagesController().H(yp3Var.b3);
                break;
            default:
                nub nubVar = (nub) m28Var;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) tLObject2;
                TLRPC.InputGroupCall inputGroupCall = (TLRPC.InputGroupCall) tLObject;
                boolean z2 = this.b;
                long j2 = this.c;
                if (!z2) {
                    wm6.Q = wm6.g(nubVar.b, nubVar.c, storyItem, j2, storyItem.id, z2, inputGroupCall, true, this.d);
                }
                iub iubVar = nubVar.J;
                if (iubVar != null) {
                    iubVar.f(false);
                }
                nubVar.J = null;
                nubVar.N = false;
                RectF rectF = nubVar.L;
                Point point = an.q;
                rectF.set(0.0f, 0.0f, point.x, point.y);
                nubVar.K = an.M(8.0f);
                nubVar.p(true);
                e T = LaunchActivity.T();
                storyItem.dialogId = j2;
                storyItem.justUploaded = true;
                T.getOrCreateStoryViewer().J(nubVar.b, storyItem, null);
                q28.f(nubVar.c).k(q28.H2, Long.valueOf(inputGroupCall.id));
                break;
        }
    }

    public /* synthetic */ sn3(nub nubVar, boolean z, TL_stories.StoryItem storyItem, long j, TLRPC.InputGroupCall inputGroupCall, boolean z2) {
        this.e = nubVar;
        this.b = z;
        this.f = storyItem;
        this.c = j;
        this.h = inputGroupCall;
        this.d = z2;
    }
}
