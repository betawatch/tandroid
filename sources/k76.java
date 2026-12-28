// default package

import android.os.Bundle;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k76 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ LaunchActivity b;
    public final /* synthetic */ byte[] c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Integer e;
    public final /* synthetic */ String f;
    public final /* synthetic */ int h;
    public final /* synthetic */ long n;
    public final /* synthetic */ Object r;
    public final /* synthetic */ Object s;
    public final /* synthetic */ Object w;

    public /* synthetic */ k76(LaunchActivity launchActivity, Bundle bundle, byte[] bArr, int i, Integer num, String str, int i2, long j, ev evVar, e eVar) {
        this.b = launchActivity;
        this.r = bundle;
        this.c = bArr;
        this.d = i;
        this.e = num;
        this.f = str;
        this.h = i2;
        this.n = j;
        this.s = evVar;
        this.w = eVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0111  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        TLRPC.Message message;
        byte b = this.a;
        Object obj = this.w;
        Object obj2 = this.s;
        Object obj3 = this.r;
        switch (b) {
            case 0:
                TLObject tLObject = (TLObject) obj3;
                Integer num = (Integer) obj2;
                Runnable runnable = (Runnable) obj;
                String str = LaunchActivity.I1;
                if (tLObject instanceof pcd) {
                    ArrayList<TLRPC.Message> arrayList = ((pcd) tLObject).messages;
                    for (int i = 0; i < arrayList.size(); i++) {
                        if (arrayList.get(i) != null && arrayList.get(i).id == this.e.intValue()) {
                            message = arrayList.get(i);
                            LaunchActivity launchActivity = this.b;
                            long j = this.n;
                            if (message == null) {
                                int i2 = launchActivity.S;
                                Integer valueOf = Integer.valueOf(message.id);
                                int i3 = launchActivity.S;
                                launchActivity.A0(i2, null, valueOf, null, Long.valueOf(xa7.j2(i3, message, gj7.w1(i3).z2(xa7.E0(message)), false)), num, this.c, gj7.w1(launchActivity.S).O0(Long.valueOf(-j)), runnable, this.f, this.d, this.h);
                                break;
                            } else {
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", -j);
                                launchActivity.u0(uue.O0(launchActivity, bundle));
                                if (runnable != null) {
                                    runnable.run();
                                    break;
                                }
                            }
                        }
                    }
                }
                message = null;
                LaunchActivity launchActivity2 = this.b;
                long j2 = this.n;
                if (message == null) {
                }
                break;
            default:
                final Bundle bundle2 = (Bundle) obj3;
                final ev evVar = (ev) obj2;
                final e eVar = (e) obj;
                String str2 = LaunchActivity.I1;
                final LaunchActivity launchActivity3 = this.b;
                launchActivity3.getClass();
                final yv1 yv1Var = new yv1(bundle2);
                final byte[] bArr = this.c;
                final int i4 = this.d;
                final Integer num2 = this.e;
                final String str3 = this.f;
                final int i5 = this.h;
                if (bArr != null) {
                    yv1Var.q8 = bArr;
                    yv1Var.k8 = i4;
                } else if (num2 != null) {
                    yv1Var.p8 = num2;
                    yv1Var.k8 = i4;
                } else {
                    yv1Var.Yb(i4, i5, str3);
                }
                if (!((ActionBarLayout) (nm.S1() ? launchActivity3.u0 : launchActivity3.O())).S(yv1Var)) {
                    final long j3 = this.n;
                    if (j3 < 0) {
                        uqd uqdVar = new uqd();
                        i2c i2cVar = new i2c();
                        i2cVar.channel_id = -j3;
                        uqdVar.id.add(i2cVar);
                        evVar.b = new k23(launchActivity3, ConnectionsManager.getInstance(launchActivity3.S).sendRequest(uqdVar, new RequestDelegate() { // from class: w76
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(final TLObject tLObject2, TLRPC.TL_error tL_error) {
                                String str4 = LaunchActivity.I1;
                                final LaunchActivity launchActivity4 = LaunchActivity.this;
                                launchActivity4.getClass();
                                final ev evVar2 = evVar;
                                final long j4 = j3;
                                final int i6 = i4;
                                final Integer num3 = num2;
                                final byte[] bArr2 = bArr;
                                final e eVar2 = eVar;
                                final Bundle bundle3 = bundle2;
                                final yv1 yv1Var2 = yv1Var;
                                final String str5 = str3;
                                final int i7 = i5;
                                nm.h3(new Runnable() { // from class: y76
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        String str6 = LaunchActivity.I1;
                                        LaunchActivity launchActivity5 = LaunchActivity.this;
                                        launchActivity5.getClass();
                                        evVar2.c(false);
                                        TLObject tLObject3 = tLObject2;
                                        if (tLObject3 instanceof vad) {
                                            vad vadVar = (vad) tLObject3;
                                            if (!vadVar.chats.isEmpty()) {
                                                gj7.w1(launchActivity5.S).j4(vadVar.chats, false);
                                                tub tubVar = vadVar.chats.get(0);
                                                int i8 = i6;
                                                if (tubVar != null && tubVar.forum) {
                                                    launchActivity5.m0(-j4, Integer.valueOf(i8), null, num3, bArr2, null, 0, -1);
                                                }
                                                e eVar3 = eVar2;
                                                Bundle bundle4 = bundle3;
                                                if (eVar3 == null || gj7.w1(launchActivity5.S).C(bundle4, eVar3, null, null)) {
                                                    yv1 yv1Var3 = new yv1(bundle4);
                                                    yv1Var2.Yb(i8, i7, str5);
                                                    ((ActionBarLayout) launchActivity5.O()).S(yv1Var3);
                                                    return;
                                                }
                                                return;
                                            }
                                        }
                                        launchActivity5.G0(qk.E(launchActivity5, ki6.M0(2131751377, null), ki6.M0(2131748534, null)));
                                    }
                                });
                            }
                        }), (byte) 19);
                        break;
                    }
                }
                evVar.c(false);
                break;
        }
    }

    public /* synthetic */ k76(LaunchActivity launchActivity, TLObject tLObject, Integer num, Integer num2, byte[] bArr, long j, Runnable runnable, String str, int i, int i2) {
        this.b = launchActivity;
        this.r = tLObject;
        this.e = num;
        this.s = num2;
        this.c = bArr;
        this.n = j;
        this.w = runnable;
        this.f = str;
        this.d = i;
        this.h = i2;
    }
}
