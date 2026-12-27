// default package

import android.os.Bundle;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ed6 implements Runnable {
    public final /* synthetic */ Object H;
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ LaunchActivity b;
    public final /* synthetic */ Bundle c;
    public final /* synthetic */ Long d;
    public final /* synthetic */ fc6 e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ e31 h;
    public final /* synthetic */ Long n;
    public final /* synthetic */ Integer r;
    public final /* synthetic */ Integer s;
    public final /* synthetic */ byte[] w;
    public final /* synthetic */ e x;
    public final /* synthetic */ int y;

    public /* synthetic */ ed6(LaunchActivity launchActivity, fc6 fc6Var, TLObject tLObject, boolean z, Long l, e31 e31Var, Long l2, Integer num, Integer num2, byte[] bArr, e eVar, int i, Bundle bundle) {
        this.b = launchActivity;
        this.e = fc6Var;
        this.H = tLObject;
        this.f = z;
        this.d = l;
        this.h = e31Var;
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
        Object obj = this.H;
        switch (b) {
            case 0:
                fc6 fc6Var = this.e;
                TLObject tLObject = (TLObject) obj;
                String str = LaunchActivity.I1;
                try {
                    fc6Var.run();
                } catch (Exception e) {
                    lk4.g(e, true);
                }
                boolean z = tLObject instanceof zjc;
                LaunchActivity launchActivity = this.b;
                if (z) {
                    zjc zjcVar = (zjc) tLObject;
                    if (!zjcVar.chats.isEmpty()) {
                        wp7.w1(launchActivity.S).j4(zjcVar.chats, false);
                        TLRPC.Chat chat = zjcVar.chats.get(0);
                        Long l = this.d;
                        if (chat != null && this.f && xg2.R(chat)) {
                            launchActivity.x0(Long.valueOf(-l.longValue()), null, this.h, null);
                        } else if (chat != null && chat.forum) {
                            Long l2 = this.n;
                            Integer num = this.s;
                            byte[] bArr = this.w;
                            if (l2 != null) {
                                launchActivity.m0(-l.longValue(), this.r, null, num, bArr, null, 0, -1);
                            } else {
                                launchActivity.m0(-l.longValue(), null, null, num, bArr, null, 0, -1);
                            }
                        }
                        e eVar = this.x;
                        Bundle bundle = this.c;
                        if (eVar == null || wp7.w1(this.y).C(bundle, eVar, null, null)) {
                            ((ActionBarLayout) launchActivity.O()).S(new qx1(bundle));
                            break;
                        }
                    }
                }
                launchActivity.G0(dl.E(launchActivity, oo6.M0(2131751377, null), oo6.M0(2131748534, null)));
                break;
            default:
                int[] iArr = (int[]) obj;
                String str2 = LaunchActivity.I1;
                LaunchActivity launchActivity2 = this.b;
                ww5 O = launchActivity2.O();
                Bundle bundle2 = this.c;
                if (!((ActionBarLayout) O).S(new qx1(bundle2))) {
                    jxc jxcVar = new jxc();
                    TLRPC.TL_inputChannel tL_inputChannel = new TLRPC.TL_inputChannel();
                    Long l3 = this.d;
                    tL_inputChannel.channel_id = l3.longValue();
                    jxcVar.id.add(tL_inputChannel);
                    iArr[0] = ConnectionsManager.getInstance(launchActivity2.S).sendRequest(jxcVar, new kz2(launchActivity2, this.e, this.f, l3, this.h, this.n, this.r, this.s, this.w, this.x, this.y, bundle2));
                    break;
                }
                break;
        }
    }

    public /* synthetic */ ed6(LaunchActivity launchActivity, Bundle bundle, Long l, int[] iArr, fc6 fc6Var, boolean z, e31 e31Var, Long l2, Integer num, Integer num2, byte[] bArr, e eVar, int i) {
        this.b = launchActivity;
        this.c = bundle;
        this.d = l;
        this.H = iArr;
        this.e = fc6Var;
        this.f = z;
        this.h = e31Var;
        this.n = l2;
        this.r = num;
        this.s = num2;
        this.w = bArr;
        this.x = eVar;
        this.y = i;
    }
}
