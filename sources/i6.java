// default package

import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Base64;
import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class i6 implements by7, td, q25 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e b;

    public /* synthetic */ i6(e eVar, byte b) {
        this.a = b;
        this.b = eVar;
    }

    @Override // q25
    public final int i() {
        return this.b.getThemedColor(svb.a7);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0090  */
    @Override // td
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void r(wd wdVar, int i) {
        TLRPC.User user;
        String string;
        byte b = this.a;
        e eVar = this.b;
        switch (b) {
            case 2:
                qh7.s1(eVar.getCurrentAccount()).I3("spambot", eVar, 1, null);
                break;
            case 3:
                e eVar2 = this.b;
                int currentAccount = eVar2.getCurrentAccount();
                SharedPreferences sharedPreferences = qh7.s1(currentAccount).a4;
                long c1 = ul.c1(sharedPreferences, "support_id2", 0L);
                if (c1 != 0) {
                    user = qh7.s1(currentAccount).X1(Long.valueOf(c1));
                    if (user == null && (string = sharedPreferences.getString("support_user", null)) != null) {
                        try {
                            byte[] decode = Base64.decode(string, 0);
                            if (decode != null) {
                                SerializedData serializedData = new SerializedData(decode);
                                TLRPC.User TLdeserialize = TLRPC.User.TLdeserialize(serializedData, serializedData.readInt32(false), false);
                                if (TLdeserialize != null && TLdeserialize.id == 333000) {
                                    TLdeserialize = null;
                                }
                                serializedData.cleanup();
                                user = TLdeserialize;
                            }
                        } catch (Exception e) {
                            if4.g(e, true);
                        }
                    }
                    if (user == null) {
                        qh7.s1(currentAccount).j4(user, true, false);
                        Bundle bundle = new Bundle();
                        bundle.putLong("user_id", user.id);
                        eVar2.presentFragment(new gw1(bundle));
                        break;
                    } else {
                        wd wdVar2 = new wd(3, null, eVar2.getParentActivity());
                        wdVar2.j0 = false;
                        wdVar2.show();
                        ConnectionsManager.getInstance(currentAccount).sendRequest(new TLRPC.TL_help_getSupport(), new zh((Object) sharedPreferences, (Object) wdVar2, currentAccount, (Object) eVar2, (byte) 0));
                        break;
                    }
                }
                user = null;
                if (user == null) {
                }
                break;
            default:
                eVar.presentFragment(new lfc(6, null));
                break;
        }
    }

    @Override // by7
    public final zad w0(View view, zad zadVar) {
        byte b = this.a;
        return this.b.onInsetsInternal(view, zadVar);
    }
}
