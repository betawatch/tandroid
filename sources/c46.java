// default package

import android.os.Bundle;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class c46 implements Runnable {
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

    public /* synthetic */ c46(LaunchActivity launchActivity, Bundle bundle, byte[] bArr, int i, Integer num, String str, int i2, long j, fv fvVar, e eVar) {
        this.b = launchActivity;
        this.r = bundle;
        this.c = bArr;
        this.d = i;
        this.e = num;
        this.f = str;
        this.h = i2;
        this.n = j;
        this.s = fvVar;
        this.w = eVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0111  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        fac facVar;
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
                if (tLObject instanceof pnd) {
                    ArrayList<fac> arrayList = ((pnd) tLObject).messages;
                    for (int i = 0; i < arrayList.size(); i++) {
                        if (arrayList.get(i) != null && arrayList.get(i).id == this.e.intValue()) {
                            facVar = arrayList.get(i);
                            LaunchActivity launchActivity = this.b;
                            long j = this.n;
                            if (facVar == null) {
                                int i2 = launchActivity.S;
                                Integer valueOf = Integer.valueOf(facVar.id);
                                int i3 = launchActivity.S;
                                launchActivity.A0(i2, null, valueOf, null, Long.valueOf(z77.j2(i3, facVar, gg7.w1(i3).z2(z77.E0(facVar)), false)), num, this.c, gg7.w1(launchActivity.S).O0(Long.valueOf(-j)), runnable, this.f, this.d, this.h);
                                break;
                            } else {
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", -j);
                                launchActivity.u0(l6f.O0(launchActivity, bundle));
                                if (runnable != null) {
                                    runnable.run();
                                    break;
                                }
                            }
                        }
                    }
                }
                facVar = null;
                LaunchActivity launchActivity2 = this.b;
                long j2 = this.n;
                if (facVar == null) {
                }
                break;
            default:
                final Bundle bundle2 = (Bundle) obj3;
                final fv fvVar = (fv) obj2;
                final e eVar = (e) obj;
                String str2 = LaunchActivity.I1;
                final LaunchActivity launchActivity3 = this.b;
                launchActivity3.getClass();
                final wu1 wu1Var = new wu1(bundle2);
                final byte[] bArr = this.c;
                final int i4 = this.d;
                final Integer num2 = this.e;
                final String str3 = this.f;
                final int i5 = this.h;
                if (bArr != null) {
                    wu1Var.q8 = bArr;
                    wu1Var.k8 = i4;
                } else if (num2 != null) {
                    wu1Var.p8 = num2;
                    wu1Var.k8 = i4;
                } else {
                    wu1Var.Yb(i4, i5, str3);
                }
                if (!((ActionBarLayout) (pm.S1() ? launchActivity3.u0 : launchActivity3.O())).S(wu1Var)) {
                    final long j3 = this.n;
                    if (j3 < 0) {
                        r2e r2eVar = new r2e();
                        d0c d0cVar = new d0c();
                        d0cVar.channel_id = -j3;
                        r2eVar.id.add(d0cVar);
                        fvVar.b = new w03(launchActivity3, ConnectionsManager.getInstance(launchActivity3.S).sendRequest(r2eVar, new RequestDelegate() { // from class: p46
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(final TLObject tLObject2, jxb jxbVar) {
                                String str4 = LaunchActivity.I1;
                                final LaunchActivity launchActivity4 = LaunchActivity.this;
                                launchActivity4.getClass();
                                final fv fvVar2 = fvVar;
                                final long j4 = j3;
                                final int i6 = i4;
                                final Integer num3 = num2;
                                final byte[] bArr2 = bArr;
                                final e eVar2 = eVar;
                                final Bundle bundle3 = bundle2;
                                final wu1 wu1Var2 = wu1Var;
                                final String str5 = str3;
                                final int i7 = i5;
                                pm.h3(new Runnable() { // from class: q46
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        String str6 = LaunchActivity.I1;
                                        LaunchActivity launchActivity5 = LaunchActivity.this;
                                        launchActivity5.getClass();
                                        fvVar2.c(false);
                                        TLObject tLObject3 = tLObject2;
                                        if (tLObject3 instanceof wld) {
                                            wld wldVar = (wld) tLObject3;
                                            if (!wldVar.chats.isEmpty()) {
                                                gg7.w1(launchActivity5.S).h4(wldVar.chats, false);
                                                iqb iqbVar = wldVar.chats.get(0);
                                                int i8 = i6;
                                                if (iqbVar != null && iqbVar.forum) {
                                                    launchActivity5.m0(-j4, Integer.valueOf(i8), null, num3, bArr2, null, 0, -1);
                                                }
                                                e eVar3 = eVar2;
                                                Bundle bundle4 = bundle3;
                                                if (eVar3 == null || gg7.w1(launchActivity5.S).C(bundle4, eVar3, null, null)) {
                                                    wu1 wu1Var3 = new wu1(bundle4);
                                                    wu1Var2.Yb(i8, i7, str5);
                                                    ((ActionBarLayout) launchActivity5.O()).S(wu1Var3);
                                                    return;
                                                }
                                                return;
                                            }
                                        }
                                        launchActivity5.G0(sk.E(launchActivity5, rf6.M0(2131751377, null), rf6.M0(2131748531, null)));
                                    }
                                });
                            }
                        }), (byte) 19);
                        break;
                    }
                }
                fvVar.c(false);
                break;
        }
    }

    public /* synthetic */ c46(LaunchActivity launchActivity, TLObject tLObject, Integer num, Integer num2, byte[] bArr, long j, Runnable runnable, String str, int i, int i2) {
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
