// default package

import android.graphics.Point;
import android.graphics.RectF;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ui3 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ kp7 e;
    public final /* synthetic */ TLObject f;
    public final /* synthetic */ TLObject h;

    public /* synthetic */ ui3(bl3 bl3Var, TLRPC.Chat chat, long j, boolean z, TLRPC.User user, boolean z2) {
        this.e = bl3Var;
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
        kp7 kp7Var = this.e;
        switch (b) {
            case 0:
                bl3 bl3Var = (bl3) kp7Var;
                TLRPC.Chat chat = (TLRPC.Chat) tLObject2;
                TLRPC.User user = (TLRPC.User) tLObject;
                long j = this.c;
                boolean z = this.b;
                if (chat == null) {
                    bl3Var.getMessagesController().V(0, j, z);
                    if (user != null && user.bot && this.d) {
                        bl3Var.getMessagesController().u(user.id);
                    }
                } else if (de2.r0(chat)) {
                    bl3Var.getMessagesController().V(0, j, z);
                } else {
                    bl3Var.getMessagesController().e0(-j, bl3Var.getMessagesController().Y1(Long.valueOf(bl3Var.getUserConfig().e())), null, z, z);
                }
                bl3Var.getMessagesController().H(bl3Var.Y2);
                break;
            default:
                seb sebVar = (seb) kp7Var;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) tLObject2;
                TLRPC.InputGroupCall inputGroupCall = (TLRPC.InputGroupCall) tLObject;
                boolean z2 = this.b;
                long j2 = this.c;
                if (!z2) {
                    wb6.N = wb6.g(sebVar.b, sebVar.c, storyItem, j2, storyItem.id, z2, inputGroupCall, true, this.d);
                }
                neb nebVar = sebVar.G;
                if (nebVar != null) {
                    nebVar.f(false);
                }
                sebVar.G = null;
                sebVar.K = false;
                RectF rectF = sebVar.I;
                Point point = hm.q;
                rectF.set(0.0f, 0.0f, point.x, point.y);
                sebVar.H = hm.L(8.0f);
                sebVar.p(true);
                e S = LaunchActivity.S();
                storyItem.dialogId = j2;
                storyItem.justUploaded = true;
                S.getOrCreateStoryViewer().J(sebVar.b, storyItem, null);
                op7.f(sebVar.c).k(op7.F2, Long.valueOf(inputGroupCall.id));
                break;
        }
    }

    public /* synthetic */ ui3(seb sebVar, boolean z, TL_stories.StoryItem storyItem, long j, TLRPC.InputGroupCall inputGroupCall, boolean z2) {
        this.e = sebVar;
        this.b = z;
        this.f = storyItem;
        this.c = j;
        this.h = inputGroupCall;
        this.d = z2;
    }
}
