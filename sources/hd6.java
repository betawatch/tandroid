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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hd6 implements Runnable {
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

    public /* synthetic */ hd6(LaunchActivity launchActivity, Bundle bundle, byte[] bArr, int i, Integer num, String str, int i2, long j, sv svVar, e eVar) {
        this.b = launchActivity;
        this.r = bundle;
        this.c = bArr;
        this.d = i;
        this.e = num;
        this.f = str;
        this.h = i2;
        this.n = j;
        this.s = svVar;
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
                if (tLObject instanceof TLRPC.messages_Messages) {
                    ArrayList<TLRPC.Message> arrayList = ((TLRPC.messages_Messages) tLObject).messages;
                    for (int i = 0; i < arrayList.size(); i++) {
                        if (arrayList.get(i) != null && arrayList.get(i).id == this.e.intValue()) {
                            message = arrayList.get(i);
                            LaunchActivity launchActivity = this.b;
                            long j = this.n;
                            if (message == null) {
                                int i2 = launchActivity.S;
                                Integer valueOf = Integer.valueOf(message.id);
                                int i3 = launchActivity.S;
                                launchActivity.A0(i2, null, valueOf, null, Long.valueOf(hh7.i2(i3, message, wp7.w1(i3).z2(hh7.E0(message)), false)), num, this.c, wp7.w1(launchActivity.S).O0(Long.valueOf(-j)), runnable, this.f, this.d, this.h);
                                break;
                            } else {
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", -j);
                                launchActivity.u0(h2e.O0(launchActivity, bundle));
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
                final sv svVar = (sv) obj2;
                final e eVar = (e) obj;
                String str2 = LaunchActivity.I1;
                final LaunchActivity launchActivity3 = this.b;
                launchActivity3.getClass();
                final qx1 qx1Var = new qx1(bundle2);
                final byte[] bArr = this.c;
                final int i4 = this.d;
                final Integer num2 = this.e;
                final String str3 = this.f;
                final int i5 = this.h;
                if (bArr != null) {
                    qx1Var.q8 = bArr;
                    qx1Var.k8 = i4;
                } else if (num2 != null) {
                    qx1Var.p8 = num2;
                    qx1Var.k8 = i4;
                } else {
                    qx1Var.Yb(i4, i5, str3);
                }
                if (!((ActionBarLayout) (an.S1() ? launchActivity3.u0 : launchActivity3.O())).S(qx1Var)) {
                    final long j3 = this.n;
                    if (j3 < 0) {
                        jxc jxcVar = new jxc();
                        TLRPC.TL_inputChannel tL_inputChannel = new TLRPC.TL_inputChannel();
                        tL_inputChannel.channel_id = -j3;
                        jxcVar.id.add(tL_inputChannel);
                        svVar.b = new e53(launchActivity3, ConnectionsManager.getInstance(launchActivity3.S).sendRequest(jxcVar, new RequestDelegate() { // from class: td6
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(final TLObject tLObject2, TLRPC.TL_error tL_error) {
                                String str4 = LaunchActivity.I1;
                                final LaunchActivity launchActivity4 = LaunchActivity.this;
                                launchActivity4.getClass();
                                final sv svVar2 = svVar;
                                final long j4 = j3;
                                final int i6 = i4;
                                final Integer num3 = num2;
                                final byte[] bArr2 = bArr;
                                final e eVar2 = eVar;
                                final Bundle bundle3 = bundle2;
                                final qx1 qx1Var2 = qx1Var;
                                final String str5 = str3;
                                final int i7 = i5;
                                an.h3(new Runnable() { // from class: vd6
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        String str6 = LaunchActivity.I1;
                                        LaunchActivity launchActivity5 = LaunchActivity.this;
                                        launchActivity5.getClass();
                                        svVar2.c(false);
                                        TLObject tLObject3 = tLObject2;
                                        if (tLObject3 instanceof zjc) {
                                            zjc zjcVar = (zjc) tLObject3;
                                            if (!zjcVar.chats.isEmpty()) {
                                                wp7.w1(launchActivity5.S).j4(zjcVar.chats, false);
                                                TLRPC.Chat chat = zjcVar.chats.get(0);
                                                int i8 = i6;
                                                if (chat != null && chat.forum) {
                                                    launchActivity5.m0(-j4, Integer.valueOf(i8), null, num3, bArr2, null, 0, -1);
                                                }
                                                e eVar3 = eVar2;
                                                Bundle bundle4 = bundle3;
                                                if (eVar3 == null || wp7.w1(launchActivity5.S).C(bundle4, eVar3, null, null)) {
                                                    qx1 qx1Var3 = new qx1(bundle4);
                                                    qx1Var2.Yb(i8, i7, str5);
                                                    ((ActionBarLayout) launchActivity5.O()).S(qx1Var3);
                                                    return;
                                                }
                                                return;
                                            }
                                        }
                                        launchActivity5.G0(dl.E(launchActivity5, oo6.M0(2131751377, null), oo6.M0(2131748534, null)));
                                    }
                                });
                            }
                        }), (byte) 19);
                        break;
                    }
                }
                svVar.c(false);
                break;
        }
    }

    public /* synthetic */ hd6(LaunchActivity launchActivity, TLObject tLObject, Integer num, Integer num2, byte[] bArr, long j, Runnable runnable, String str, int i, int i2) {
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
