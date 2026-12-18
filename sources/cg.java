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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cg implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ cg(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        Runnable runnable;
        ffd ffdVar;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                cm.w1((EditText) obj2);
                cm.w1((EditText) obj);
                break;
            case 1:
                lx2 lx2Var = (lx2) obj;
                if (!((AtomicBoolean) obj2).get()) {
                    lx2Var.accept(Boolean.FALSE);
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
                vh0 vh0Var = (vh0) obj;
                eVar2.onPause();
                eVar2.onFragmentDestroy();
                if (vh0Var != null && (runnable = vh0Var.b) != null) {
                    runnable.run();
                    break;
                }
                break;
            case 4:
                hw9 hw9Var = (hw9) obj;
                if (!((AtomicBoolean) obj2).get()) {
                    hw9Var.run();
                    break;
                }
                break;
            case 5:
                boolean[] zArr = (boolean[]) obj2;
                hw0 hw0Var = (hw0) obj;
                if (!zArr[0]) {
                    hw0Var.a(Boolean.FALSE);
                    zArr[0] = true;
                    break;
                }
                break;
            case 6:
                boolean[] zArr2 = (boolean[]) obj2;
                ew0 ew0Var = (ew0) obj;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    ew0Var.a(null);
                    break;
                }
                break;
            case 7:
                ((Runnable) obj).run();
                ((nx0) obj2).g0 = null;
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
                ee eeVar = (ee) obj;
                String str = LaunchActivity.G1;
                if (eeVar == launchActivity.J0) {
                    ActionBarLayout actionBarLayout = launchActivity.s0;
                    e lastFragment = actionBarLayout == null ? null : actionBarLayout.getLastFragment();
                    try {
                        String str2 = on6.D0().B.c;
                        if (lastFragment != null) {
                            w41 Q = d51.b0(lastFragment).Q(R.raw.msg_translate, 36, LaunchActivity.T(2131752520, "ChangeLanguageLater", str2.equals("en") ? launchActivity.M0 : launchActivity.L0));
                            Q.j = 5000;
                            Q.j();
                        } else {
                            w41 Q2 = new d51(p31.a(launchActivity), null).Q(R.raw.msg_translate, 36, LaunchActivity.T(2131752520, "ChangeLanguageLater", str2.equals("en") ? launchActivity.M0 : launchActivity.L0));
                            Q2.j = 5000;
                            Q2.j();
                        }
                    } catch (Exception e) {
                        pj4.g(e, true);
                    }
                    launchActivity.J0 = null;
                } else if (eeVar == launchActivity.H0) {
                    ep7.e1();
                    SharedPreferences.Editor edit = ep7.e1().edit();
                    edit.putBoolean("proxy_enabled", false);
                    edit.commit();
                    ConnectionsManager.setProxySettings(false, null);
                    v18.e().k(v18.F4, new Object[0]);
                    launchActivity.H0 = null;
                }
                launchActivity.G0.remove(eeVar);
                break;
            case 11:
                pd7 pd7Var = (pd7) obj2;
                if (!((boolean[]) obj)[0]) {
                    pd7Var.Q();
                    break;
                }
                break;
            case 12:
                ko1 ko1Var = (ko1) obj;
                if (!((boolean[]) obj2)[0]) {
                    ko1Var.run();
                    break;
                }
                break;
            case 13:
                oi8 oi8Var = (oi8) obj;
                if (!((boolean[]) obj2)[0]) {
                    oi8Var.a(Boolean.FALSE);
                    break;
                }
                break;
            case 14:
                xga xgaVar = (xga) obj2;
                if (!((boolean[]) obj)[0]) {
                    xgaVar.a(true);
                }
                xgaVar.x = null;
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
                lla llaVar = (lla) obj2;
                if (!((boolean[]) obj)[0]) {
                    llaVar.a(Boolean.FALSE, null);
                    break;
                }
                break;
            case 17:
                i5d i5dVar = (i5d) obj2;
                if (!((boolean[]) obj)[0]) {
                    i5dVar.x0.b();
                    break;
                }
                break;
            default:
                TLRPC.User user = (TLRPC.User) obj2;
                TL_wallet.walletTransactionPeerUser wallettransactionpeeruser = (TL_wallet.walletTransactionPeerUser) obj;
                e S = LaunchActivity.S();
                if (S != null) {
                    if (user != null) {
                        ffdVar = new ffd(user);
                    } else {
                        ffdVar = new ffd(wallettransactionpeeruser.address);
                        ffdVar.I0(wallettransactionpeeruser.domain);
                    }
                    S.presentFragment(ffdVar);
                    break;
                }
                break;
        }
    }
}
