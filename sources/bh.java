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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bh implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ bh(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        Runnable runnable;
        c1f c1fVar;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                an.x1((EditText) obj2);
                an.x1((EditText) obj);
                break;
            case 1:
                gy2 gy2Var = (gy2) obj;
                if (!((AtomicBoolean) obj2).get()) {
                    gy2Var.accept(Boolean.FALSE);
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
                ti0 ti0Var = (ti0) obj;
                eVar2.onPause();
                eVar2.onFragmentDestroy();
                if (ti0Var != null && (runnable = ti0Var.b) != null) {
                    runnable.run();
                    break;
                }
                break;
            case 4:
                l6a l6aVar = (l6a) obj;
                if (!((AtomicBoolean) obj2).get()) {
                    l6aVar.run();
                    break;
                }
                break;
            case 5:
                boolean[] zArr = (boolean[]) obj2;
                bx0 bx0Var = (bx0) obj;
                if (!zArr[0]) {
                    bx0Var.a(Boolean.FALSE);
                    zArr[0] = true;
                    break;
                }
                break;
            case 6:
                boolean[] zArr2 = (boolean[]) obj2;
                yw0 yw0Var = (yw0) obj;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    yw0Var.a(null);
                    break;
                }
                break;
            case 7:
                ((Runnable) obj).run();
                ((hy0) obj2).g0 = null;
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
                df dfVar = (df) obj;
                String str = LaunchActivity.I1;
                if (dfVar == launchActivity.J0) {
                    ActionBarLayout actionBarLayout = launchActivity.s0;
                    e lastFragment = actionBarLayout == null ? null : actionBarLayout.getLastFragment();
                    try {
                        String str2 = qo6.D0().B.c;
                        if (lastFragment != null) {
                            q51 Q = x51.b0(lastFragment).Q(R.raw.msg_translate, 36, LaunchActivity.U(2131752488, "ChangeLanguageLater", str2.equals("en") ? launchActivity.M0 : launchActivity.L0));
                            Q.j = 5000;
                            Q.j();
                        } else {
                            q51 Q2 = new x51(j41.a(launchActivity), null).Q(R.raw.msg_translate, 36, LaunchActivity.U(2131752488, "ChangeLanguageLater", str2.equals("en") ? launchActivity.M0 : launchActivity.L0));
                            Q2.j = 5000;
                            Q2.j();
                        }
                    } catch (Exception e) {
                        mk4.g(e, true);
                    }
                    launchActivity.J0 = null;
                } else if (dfVar == launchActivity.H0) {
                    kq7.g1();
                    SharedPreferences.Editor edit = kq7.g1().edit();
                    edit.putBoolean("proxy_enabled", false);
                    edit.commit();
                    ConnectionsManager.setProxySettings(false, null);
                    e38.e().k(e38.J4, new Object[0]);
                    launchActivity.H0 = null;
                }
                launchActivity.G0.remove(dfVar);
                break;
            case 11:
                ue7 ue7Var = (ue7) obj2;
                if (!((boolean[]) obj)[0]) {
                    ue7Var.Q();
                    break;
                }
                break;
            case 12:
                ro1 ro1Var = (ro1) obj;
                if (!((boolean[]) obj2)[0]) {
                    ro1Var.run();
                    break;
                }
                break;
            case 13:
                wj8 wj8Var = (wj8) obj;
                if (!((boolean[]) obj2)[0]) {
                    wj8Var.a(Boolean.FALSE);
                    break;
                }
                break;
            case 14:
                fia fiaVar = (fia) obj2;
                if (!((boolean[]) obj)[0]) {
                    fiaVar.a(true);
                }
                fiaVar.x = null;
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
                uma umaVar = (uma) obj2;
                if (!((boolean[]) obj)[0]) {
                    umaVar.a(Boolean.FALSE, null);
                    break;
                }
                break;
            case 17:
                yqe yqeVar = (yqe) obj2;
                if (!((boolean[]) obj)[0]) {
                    yqeVar.x0.b();
                    break;
                }
                break;
            default:
                TLRPC.User user = (TLRPC.User) obj2;
                TL_wallet.walletTransactionPeerUser wallettransactionpeeruser = (TL_wallet.walletTransactionPeerUser) obj;
                e T = LaunchActivity.T();
                if (T != null) {
                    if (user != null) {
                        c1fVar = new c1f(user);
                    } else {
                        c1fVar = new c1f(wallettransactionpeeruser.address);
                        c1fVar.I0(wallettransactionpeeruser.domain);
                    }
                    T.presentFragment(c1fVar);
                    break;
                }
                break;
        }
    }
}
