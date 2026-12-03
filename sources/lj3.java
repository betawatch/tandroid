// default package

import android.graphics.Point;
import android.graphics.RectF;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lj3 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ zr7 e;
    public final /* synthetic */ TLObject f;
    public final /* synthetic */ TLObject h;

    public /* synthetic */ lj3(rl3 rl3Var, TLRPC.Chat chat, long j, boolean z, TLRPC.User user, boolean z2) {
        this.e = rl3Var;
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
        zr7 zr7Var = this.e;
        switch (b) {
            case 0:
                rl3 rl3Var = (rl3) zr7Var;
                TLRPC.Chat chat = (TLRPC.Chat) tLObject2;
                TLRPC.User user = (TLRPC.User) tLObject;
                long j = this.c;
                boolean z = this.b;
                if (chat == null) {
                    rl3Var.getMessagesController().V(0, j, z);
                    if (user != null && user.bot && this.d) {
                        rl3Var.getMessagesController().u(user.id);
                    }
                } else if (ne2.r0(chat)) {
                    rl3Var.getMessagesController().V(0, j, z);
                } else {
                    rl3Var.getMessagesController().e0(-j, rl3Var.getMessagesController().X1(Long.valueOf(rl3Var.getUserConfig().e())), null, z, z);
                }
                rl3Var.getMessagesController().H(rl3Var.Y2);
                break;
            default:
                nhb nhbVar = (nhb) zr7Var;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) tLObject2;
                TLRPC.InputGroupCall inputGroupCall = (TLRPC.InputGroupCall) tLObject;
                boolean z2 = this.b;
                long j2 = this.c;
                if (!z2) {
                    wd6.N = wd6.g(nhbVar.b, nhbVar.c, storyItem, j2, storyItem.id, z2, inputGroupCall, true, this.d);
                }
                ihb ihbVar = nhbVar.G;
                if (ihbVar != null) {
                    ihbVar.f(false);
                }
                nhbVar.G = null;
                nhbVar.K = false;
                RectF rectF = nhbVar.I;
                Point point = ol.q;
                rectF.set(0.0f, 0.0f, point.x, point.y);
                nhbVar.H = ol.M(8.0f);
                nhbVar.p(true);
                e S = LaunchActivity.S();
                storyItem.dialogId = j2;
                storyItem.justUploaded = true;
                S.getOrCreateStoryViewer().J(nhbVar.b, storyItem, null);
                ds7.f(nhbVar.c).k(ds7.F2, Long.valueOf(inputGroupCall.id));
                break;
        }
    }

    public /* synthetic */ lj3(nhb nhbVar, boolean z, TL_stories.StoryItem storyItem, long j, TLRPC.InputGroupCall inputGroupCall, boolean z2) {
        this.e = nhbVar;
        this.b = z;
        this.f = storyItem;
        this.c = j;
        this.h = inputGroupCall;
        this.d = z2;
    }
}
