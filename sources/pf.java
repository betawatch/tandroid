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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pf implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ pf(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        Runnable runnable;
        x1d x1dVar;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                pl.v1((EditText) obj2);
                pl.v1((EditText) obj);
                break;
            case 1:
                lv2 lv2Var = (lv2) obj;
                if (!((AtomicBoolean) obj2).get()) {
                    lv2Var.accept(Boolean.FALSE);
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
                zg0 zg0Var = (zg0) obj;
                eVar2.onPause();
                eVar2.onFragmentDestroy();
                if (zg0Var != null && (runnable = zg0Var.b) != null) {
                    runnable.run();
                    break;
                }
                break;
            case 4:
                wt wtVar = (wt) obj;
                if (!((AtomicBoolean) obj2).get()) {
                    wtVar.run();
                    break;
                }
                break;
            case 5:
                boolean[] zArr = (boolean[]) obj2;
                jv0 jv0Var = (jv0) obj;
                if (!zArr[0]) {
                    jv0Var.a(Boolean.FALSE);
                    zArr[0] = true;
                    break;
                }
                break;
            case 6:
                boolean[] zArr2 = (boolean[]) obj2;
                gv0 gv0Var = (gv0) obj;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    gv0Var.a(null);
                    break;
                }
                break;
            case 7:
                ((Runnable) obj).run();
                ((pw0) obj2).d0 = null;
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
                qd qdVar = (qd) obj;
                String str = LaunchActivity.C1;
                if (qdVar == launchActivity.G0) {
                    ActionBarLayout actionBarLayout = launchActivity.p0;
                    e lastFragment = actionBarLayout == null ? null : actionBarLayout.getLastFragment();
                    try {
                        String str2 = ag6.D0().B.c;
                        if (lastFragment != null) {
                            u31 Q = c41.b0(lastFragment).Q(R.raw.msg_translate, 36, LaunchActivity.T(2131752518, "ChangeLanguageLater", str2.equals("en") ? launchActivity.J0 : launchActivity.I0));
                            Q.j = 5000;
                            Q.j();
                        } else {
                            u31 Q2 = new c41(n21.a(launchActivity), null).Q(R.raw.msg_translate, 36, LaunchActivity.T(2131752518, "ChangeLanguageLater", str2.equals("en") ? launchActivity.J0 : launchActivity.I0));
                            Q2.j = 5000;
                            Q2.j();
                        }
                    } catch (Exception e) {
                        ef4.g(e, true);
                    }
                    launchActivity.G0 = null;
                } else if (qdVar == launchActivity.E0) {
                    kh7.e1();
                    SharedPreferences.Editor edit = kh7.e1().edit();
                    edit.putBoolean("proxy_enabled", false);
                    edit.commit();
                    ConnectionsManager.setProxySettings(false, null);
                    rt7.e().k(rt7.F4, new Object[0]);
                    launchActivity.E0 = null;
                }
                launchActivity.D0.remove(qdVar);
                break;
            case 11:
                a67 a67Var = (a67) obj2;
                if (!((boolean[]) obj)[0]) {
                    a67Var.Q();
                    break;
                }
                break;
            case 12:
                hn1 hn1Var = (hn1) obj;
                if (!((boolean[]) obj2)[0]) {
                    hn1Var.run();
                    break;
                }
                break;
            case 13:
                m98 m98Var = (m98) obj;
                if (!((boolean[]) obj2)[0]) {
                    m98Var.a(Boolean.FALSE);
                    break;
                }
                break;
            case 14:
                v6a v6aVar = (v6a) obj2;
                if (!((boolean[]) obj)[0]) {
                    v6aVar.a(true);
                }
                v6aVar.x = null;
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
                iba ibaVar = (iba) obj2;
                if (!((boolean[]) obj)[0]) {
                    ibaVar.a(Boolean.FALSE, null);
                    break;
                }
                break;
            case 17:
                esc escVar = (esc) obj2;
                if (!((boolean[]) obj)[0]) {
                    escVar.u0.b();
                    break;
                }
                break;
            default:
                TLRPC.User user = (TLRPC.User) obj2;
                TL_wallet.walletTransactionPeerUser wallettransactionpeeruser = (TL_wallet.walletTransactionPeerUser) obj;
                e S = LaunchActivity.S();
                if (S != null) {
                    if (user != null) {
                        x1dVar = new x1d(user);
                    } else {
                        x1dVar = new x1d(wallettransactionpeeruser.address);
                        x1dVar.A0(wallettransactionpeeruser.domain);
                    }
                    S.presentFragment(x1dVar);
                    break;
                }
                break;
        }
    }
}
