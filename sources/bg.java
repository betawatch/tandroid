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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bg implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ bg(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        Runnable runnable;
        x4d x4dVar;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                bm.w1((EditText) obj2);
                bm.w1((EditText) obj);
                break;
            case 1:
                fw2 fw2Var = (fw2) obj;
                if (!((AtomicBoolean) obj2).get()) {
                    fw2Var.accept(Boolean.FALSE);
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
                kh0 kh0Var = (kh0) obj;
                eVar2.onPause();
                eVar2.onFragmentDestroy();
                if (kh0Var != null && (runnable = kh0Var.b) != null) {
                    runnable.run();
                    break;
                }
                break;
            case 4:
                hu huVar = (hu) obj;
                if (!((AtomicBoolean) obj2).get()) {
                    huVar.run();
                    break;
                }
                break;
            case 5:
                boolean[] zArr = (boolean[]) obj2;
                tv0 tv0Var = (tv0) obj;
                if (!zArr[0]) {
                    tv0Var.a(Boolean.FALSE);
                    zArr[0] = true;
                    break;
                }
                break;
            case 6:
                boolean[] zArr2 = (boolean[]) obj2;
                qv0 qv0Var = (qv0) obj;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    qv0Var.a(null);
                    break;
                }
                break;
            case 7:
                ((Runnable) obj).run();
                ((zw0) obj2).d0 = null;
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
                de deVar = (de) obj;
                String str = LaunchActivity.D1;
                if (deVar == launchActivity.G0) {
                    ActionBarLayout actionBarLayout = launchActivity.p0;
                    e lastFragment = actionBarLayout == null ? null : actionBarLayout.getLastFragment();
                    try {
                        String str2 = ki6.D0().B.c;
                        if (lastFragment != null) {
                            e41 Q = m41.b0(lastFragment).Q(R.raw.msg_translate, 36, LaunchActivity.T(2131752520, "ChangeLanguageLater", str2.equals("en") ? launchActivity.J0 : launchActivity.I0));
                            Q.j = 5000;
                            Q.j();
                        } else {
                            e41 Q2 = new m41(x21.a(launchActivity), null).Q(R.raw.msg_translate, 36, LaunchActivity.T(2131752520, "ChangeLanguageLater", str2.equals("en") ? launchActivity.J0 : launchActivity.I0));
                            Q2.j = 5000;
                            Q2.j();
                        }
                    } catch (Exception e) {
                        cg4.g(e, true);
                    }
                    launchActivity.G0 = null;
                } else if (deVar == launchActivity.E0) {
                    oj7.e1();
                    SharedPreferences.Editor edit = oj7.e1().edit();
                    edit.putBoolean("proxy_enabled", false);
                    edit.commit();
                    ConnectionsManager.setProxySettings(false, null);
                    uv7.e().k(uv7.F4, new Object[0]);
                    launchActivity.E0 = null;
                }
                launchActivity.D0.remove(deVar);
                break;
            case 11:
                z77 z77Var = (z77) obj2;
                if (!((boolean[]) obj)[0]) {
                    z77Var.Q();
                    break;
                }
                break;
            case 12:
                on1 on1Var = (on1) obj;
                if (!((boolean[]) obj2)[0]) {
                    on1Var.run();
                    break;
                }
                break;
            case 13:
                xb8 xb8Var = (xb8) obj;
                if (!((boolean[]) obj2)[0]) {
                    xb8Var.a(Boolean.FALSE);
                    break;
                }
                break;
            case 14:
                d9a d9aVar = (d9a) obj2;
                if (!((boolean[]) obj)[0]) {
                    d9aVar.a(true);
                }
                d9aVar.x = null;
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
                qda qdaVar = (qda) obj2;
                if (!((boolean[]) obj)[0]) {
                    qdaVar.a(Boolean.FALSE, null);
                    break;
                }
                break;
            case 17:
                avc avcVar = (avc) obj2;
                if (!((boolean[]) obj)[0]) {
                    avcVar.u0.b();
                    break;
                }
                break;
            default:
                TLRPC.User user = (TLRPC.User) obj2;
                TL_wallet.walletTransactionPeerUser wallettransactionpeeruser = (TL_wallet.walletTransactionPeerUser) obj;
                e S = LaunchActivity.S();
                if (S != null) {
                    if (user != null) {
                        x4dVar = new x4d(user);
                    } else {
                        x4dVar = new x4d(wallettransactionpeeruser.address);
                        x4dVar.B0(wallettransactionpeeruser.domain);
                    }
                    S.presentFragment(x4dVar);
                    break;
                }
                break;
        }
    }
}
