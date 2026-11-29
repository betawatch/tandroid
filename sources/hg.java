// default package

import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.webkit.JsPromptResult;
import android.widget.EditText;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ExternalActionActivity;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hg implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ hg(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        Runnable runnable;
        jxc jxcVar;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                hm.t1((EditText) obj2);
                hm.t1((EditText) obj);
                break;
            case 1:
                uu2 uu2Var = (uu2) obj;
                if (!((AtomicBoolean) obj2).get()) {
                    uu2Var.accept(Boolean.FALSE);
                    break;
                }
                break;
            case 2:
                e eVar = (e) obj2;
                DialogInterface.OnDismissListener onDismissListener = (DialogInterface.OnDismissListener) obj;
                if (onDismissListener != null) {
                    onDismissListener.onDismiss(dialogInterface);
                }
                eVar.onDialogDismiss((Dialog) dialogInterface);
                if (dialogInterface == eVar.visibleDialog) {
                    eVar.visibleDialog = null;
                    break;
                }
                break;
            case 3:
                e eVar2 = (e) obj2;
                ch0 ch0Var = (ch0) obj;
                eVar2.onPause();
                eVar2.onFragmentDestroy();
                if (ch0Var != null && (runnable = ch0Var.b) != null) {
                    runnable.run();
                    break;
                }
                break;
            case 4:
                ju juVar = (ju) obj;
                if (!((AtomicBoolean) obj2).get()) {
                    juVar.run();
                    break;
                }
                break;
            case 5:
                boolean[] zArr = (boolean[]) obj2;
                kv0 kv0Var = (kv0) obj;
                if (!zArr[0]) {
                    kv0Var.a(Boolean.FALSE);
                    zArr[0] = true;
                    break;
                }
                break;
            case 6:
                boolean[] zArr2 = (boolean[]) obj2;
                hv0 hv0Var = (hv0) obj;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    hv0Var.a(null);
                    break;
                }
                break;
            case 7:
                ((Runnable) obj).run();
                ((qw0) obj2).d0 = null;
                break;
            case 8:
                boolean[] zArr3 = (boolean[]) obj2;
                JsPromptResult jsPromptResult = (JsPromptResult) obj;
                if (!zArr3[0]) {
                    zArr3[0] = true;
                    jsPromptResult.cancel();
                    break;
                }
                break;
            case 9:
                ExternalActionActivity externalActionActivity = (ExternalActionActivity) obj2;
                ArrayList arrayList = ExternalActionActivity.y;
                externalActionActivity.setResult(1, new Intent().putExtra("error", ((TLRPC.TL_error) obj).text));
                externalActionActivity.finish();
                break;
            case 10:
                LaunchActivity launchActivity = (LaunchActivity) obj2;
                ie ieVar = (ie) obj;
                String str = LaunchActivity.C1;
                if (ieVar == launchActivity.G0) {
                    ActionBarLayout actionBarLayout = launchActivity.p0;
                    e lastFragment = actionBarLayout == null ? null : actionBarLayout.getLastFragment();
                    try {
                        String str2 = nd6.D0().B.c;
                        if (lastFragment != null) {
                            v31 Q = d41.b0(lastFragment).Q(R.raw.msg_translate, 36, LaunchActivity.T(2131752494, "ChangeLanguageLater", str2.equals("en") ? launchActivity.J0 : launchActivity.I0));
                            Q.j = 5000;
                            Q.j();
                        } else {
                            v31 Q2 = new d41(o21.a(launchActivity), null).Q(R.raw.msg_translate, 36, LaunchActivity.T(2131752494, "ChangeLanguageLater", str2.equals("en") ? launchActivity.J0 : launchActivity.I0));
                            Q2.j = 5000;
                            Q2.j();
                        }
                    } catch (Exception e) {
                        fd4.g(e, true);
                    }
                    launchActivity.G0 = null;
                } else if (ieVar == launchActivity.E0) {
                    ye7.f1();
                    SharedPreferences.Editor edit = ye7.f1().edit();
                    edit.putBoolean("proxy_enabled", false);
                    edit.commit();
                    ConnectionsManager.setProxySettings(false, null);
                    op7.e().k(op7.D4, new Object[0]);
                    launchActivity.E0 = null;
                }
                launchActivity.D0.remove(ieVar);
                break;
            case 11:
                p37 p37Var = (p37) obj2;
                if (!((boolean[]) obj)[0]) {
                    p37Var.Q();
                    break;
                }
                break;
            case 12:
                go1 go1Var = (go1) obj;
                if (!((boolean[]) obj2)[0]) {
                    go1Var.run();
                    break;
                }
                break;
            case 13:
                m58 m58Var = (m58) obj;
                if (!((boolean[]) obj2)[0]) {
                    m58Var.a(Boolean.FALSE);
                    break;
                }
                break;
            case 14:
                v2a v2aVar = (v2a) obj2;
                if (!((boolean[]) obj)[0]) {
                    v2aVar.a(true);
                }
                v2aVar.x = null;
                break;
            case 15:
                ((boolean[]) obj2)[0] = true;
                Runnable runnable2 = ((Runnable[]) obj)[0];
                if (runnable2 != null) {
                    runnable2.run();
                    break;
                }
                break;
            case 16:
                h7a h7aVar = (h7a) obj2;
                if (!((boolean[]) obj)[0]) {
                    h7aVar.a(Boolean.FALSE, null);
                    break;
                }
                break;
            case 17:
                pnc pncVar = (pnc) obj2;
                if (!((boolean[]) obj)[0]) {
                    pncVar.u0.b();
                    break;
                }
                break;
            default:
                TLRPC.User user = (TLRPC.User) obj2;
                TL_wallet.walletTransactionPeerUser wallettransactionpeeruser = (TL_wallet.walletTransactionPeerUser) obj;
                e S = LaunchActivity.S();
                if (S != null) {
                    if (user != null) {
                        jxcVar = new jxc(user);
                    } else {
                        jxcVar = new jxc(wallettransactionpeeruser.address);
                        jxcVar.A0(wallettransactionpeeruser.domain);
                    }
                    S.presentFragment(jxcVar);
                    break;
                }
                break;
        }
    }
}
