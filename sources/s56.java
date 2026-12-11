// default package

import android.os.Bundle;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class s56 implements Runnable {
    public final /* synthetic */ Object E;
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ LaunchActivity b;
    public final /* synthetic */ Bundle c;
    public final /* synthetic */ Long d;
    public final /* synthetic */ b76 e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ u11 h;
    public final /* synthetic */ Long n;
    public final /* synthetic */ Integer r;
    public final /* synthetic */ Integer s;
    public final /* synthetic */ byte[] w;
    public final /* synthetic */ e x;
    public final /* synthetic */ int y;

    public /* synthetic */ s56(LaunchActivity launchActivity, b76 b76Var, TLObject tLObject, boolean z, Long l, u11 u11Var, Long l2, Integer num, Integer num2, byte[] bArr, e eVar, int i, Bundle bundle) {
        this.b = launchActivity;
        this.e = b76Var;
        this.E = tLObject;
        this.f = z;
        this.d = l;
        this.h = u11Var;
        this.n = l2;
        this.r = num;
        this.s = num2;
        this.w = bArr;
        this.x = eVar;
        this.y = i;
        this.c = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.E;
        switch (b) {
            case 0:
                b76 b76Var = this.e;
                TLObject tLObject = (TLObject) obj;
                String str = LaunchActivity.D1;
                try {
                    b76Var.run();
                } catch (Exception e) {
                    lf4.g(e, true);
                }
                boolean z = tLObject instanceof TLRPC.TL_messages_chats;
                LaunchActivity launchActivity = this.b;
                if (z) {
                    TLRPC.TL_messages_chats tL_messages_chats = (TLRPC.TL_messages_chats) tLObject;
                    if (!tL_messages_chats.chats.isEmpty()) {
                        li7.s1(launchActivity.P).d4(tL_messages_chats.chats, false);
                        TLRPC.Chat chat = tL_messages_chats.chats.get(0);
                        Long l = this.d;
                        if (chat != null && this.f && ve2.R(chat)) {
                            launchActivity.w0(Long.valueOf(-l.longValue()), null, this.h, null);
                        } else if (chat != null && chat.forum) {
                            Long l2 = this.n;
                            Integer num = this.s;
                            byte[] bArr = this.w;
                            if (l2 != null) {
                                launchActivity.l0(-l.longValue(), this.r, null, num, bArr, null, 0, -1);
                            } else {
                                launchActivity.l0(-l.longValue(), null, null, num, bArr, null, 0, -1);
                            }
                        }
                        e eVar = this.x;
                        Bundle bundle = this.c;
                        if (eVar == null || li7.s1(this.y).C(bundle, eVar, null, null)) {
                            ((ActionBarLayout) launchActivity.N()).R(new hw1(bundle));
                            break;
                        }
                    }
                }
                launchActivity.F0(ck.E(launchActivity, jh6.M0(2131751413, null), jh6.M0(2131748622, null)));
                break;
            default:
                int[] iArr = (int[]) obj;
                String str2 = LaunchActivity.D1;
                LaunchActivity launchActivity2 = this.b;
                iq5 N = launchActivity2.N();
                Bundle bundle2 = this.c;
                if (!((ActionBarLayout) N).R(new hw1(bundle2))) {
                    TLRPC.TL_channels_getChannels tL_channels_getChannels = new TLRPC.TL_channels_getChannels();
                    TLRPC.TL_inputChannel tL_inputChannel = new TLRPC.TL_inputChannel();
                    Long l3 = this.d;
                    tL_inputChannel.channel_id = l3.longValue();
                    tL_channels_getChannels.id.add(tL_inputChannel);
                    iArr[0] = ConnectionsManager.getInstance(launchActivity2.P).sendRequest(tL_channels_getChannels, new zw2(launchActivity2, this.e, this.f, l3, this.h, this.n, this.r, this.s, this.w, this.x, this.y, bundle2));
                    break;
                }
                break;
        }
    }

    public /* synthetic */ s56(LaunchActivity launchActivity, Bundle bundle, Long l, int[] iArr, b76 b76Var, boolean z, u11 u11Var, Long l2, Integer num, Integer num2, byte[] bArr, e eVar, int i) {
        this.b = launchActivity;
        this.c = bundle;
        this.d = l;
        this.E = iArr;
        this.e = b76Var;
        this.f = z;
        this.h = u11Var;
        this.n = l2;
        this.r = num;
        this.s = num2;
        this.w = bArr;
        this.x = eVar;
        this.y = i;
    }
}
