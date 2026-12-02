// default package

import android.graphics.Point;
import android.graphics.RectF;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lj3 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ as7 e;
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
        as7 as7Var = this.e;
        switch (b) {
            case 0:
                rl3 rl3Var = (rl3) as7Var;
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
                ohb ohbVar = (ohb) as7Var;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) tLObject2;
                TLRPC.InputGroupCall inputGroupCall = (TLRPC.InputGroupCall) tLObject;
                boolean z2 = this.b;
                long j2 = this.c;
                if (!z2) {
                    xd6.N = xd6.g(ohbVar.b, ohbVar.c, storyItem, j2, storyItem.id, z2, inputGroupCall, true, this.d);
                }
                jhb jhbVar = ohbVar.G;
                if (jhbVar != null) {
                    jhbVar.f(false);
                }
                ohbVar.G = null;
                ohbVar.K = false;
                RectF rectF = ohbVar.I;
                Point point = ol.q;
                rectF.set(0.0f, 0.0f, point.x, point.y);
                ohbVar.H = ol.M(8.0f);
                ohbVar.p(true);
                e S = LaunchActivity.S();
                storyItem.dialogId = j2;
                storyItem.justUploaded = true;
                S.getOrCreateStoryViewer().J(ohbVar.b, storyItem, null);
                es7.f(ohbVar.c).k(es7.F2, Long.valueOf(inputGroupCall.id));
                break;
        }
    }

    public /* synthetic */ lj3(ohb ohbVar, boolean z, TL_stories.StoryItem storyItem, long j, TLRPC.InputGroupCall inputGroupCall, boolean z2) {
        this.e = ohbVar;
        this.b = z;
        this.f = storyItem;
        this.c = j;
        this.h = inputGroupCall;
        this.d = z2;
    }
}
