// default package

import android.graphics.Point;
import android.graphics.RectF;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ik3 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ ov7 e;
    public final /* synthetic */ TLObject f;
    public final /* synthetic */ TLObject h;

    public /* synthetic */ ik3(om3 om3Var, TLRPC.Chat chat, long j, boolean z, TLRPC.User user, boolean z2) {
        this.e = om3Var;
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
        ov7 ov7Var = this.e;
        switch (b) {
            case 0:
                om3 om3Var = (om3) ov7Var;
                TLRPC.Chat chat = (TLRPC.Chat) tLObject2;
                TLRPC.User user = (TLRPC.User) tLObject;
                long j = this.c;
                boolean z = this.b;
                if (chat == null) {
                    om3Var.getMessagesController().V(0, j, z);
                    if (user != null && user.bot && this.d) {
                        om3Var.getMessagesController().u(user.id);
                    }
                } else if (bf2.r0(chat)) {
                    om3Var.getMessagesController().V(0, j, z);
                } else {
                    om3Var.getMessagesController().e0(-j, om3Var.getMessagesController().X1(Long.valueOf(om3Var.getUserConfig().e())), null, z, z);
                }
                om3Var.getMessagesController().H(om3Var.Y2);
                break;
            default:
                xlb xlbVar = (xlb) ov7Var;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) tLObject2;
                TLRPC.InputGroupCall inputGroupCall = (TLRPC.InputGroupCall) tLObject;
                boolean z2 = this.b;
                long j2 = this.c;
                if (!z2) {
                    qg6.N = qg6.g(xlbVar.b, xlbVar.c, storyItem, j2, storyItem.id, z2, inputGroupCall, true, this.d);
                }
                slb slbVar = xlbVar.G;
                if (slbVar != null) {
                    slbVar.f(false);
                }
                xlbVar.G = null;
                xlbVar.K = false;
                RectF rectF = xlbVar.I;
                Point point = bm.q;
                rectF.set(0.0f, 0.0f, point.x, point.y);
                xlbVar.H = bm.M(8.0f);
                xlbVar.p(true);
                e S = LaunchActivity.S();
                storyItem.dialogId = j2;
                storyItem.justUploaded = true;
                S.getOrCreateStoryViewer().J(xlbVar.b, storyItem, null);
                sv7.f(xlbVar.c).k(sv7.H2, Long.valueOf(inputGroupCall.id));
                break;
        }
    }

    public /* synthetic */ ik3(xlb xlbVar, boolean z, TL_stories.StoryItem storyItem, long j, TLRPC.InputGroupCall inputGroupCall, boolean z2) {
        this.e = xlbVar;
        this.b = z;
        this.f = storyItem;
        this.c = j;
        this.h = inputGroupCall;
        this.d = z2;
    }
}
