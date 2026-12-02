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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class of implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ of(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        Runnable runnable;
        k0d k0dVar;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ol.u1((EditText) obj2);
                ol.u1((EditText) obj);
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
                yg0 yg0Var = (yg0) obj;
                eVar2.onPause();
                eVar2.onFragmentDestroy();
                if (yg0Var != null && (runnable = yg0Var.b) != null) {
                    runnable.run();
                    break;
                }
                break;
            case 4:
                vt vtVar = (vt) obj;
                if (!((AtomicBoolean) obj2).get()) {
                    vtVar.run();
                    break;
                }
                break;
            case 5:
                boolean[] zArr = (boolean[]) obj2;
                iv0 iv0Var = (iv0) obj;
                if (!zArr[0]) {
                    iv0Var.a(Boolean.FALSE);
                    zArr[0] = true;
                    break;
                }
                break;
            case 6:
                boolean[] zArr2 = (boolean[]) obj2;
                fv0 fv0Var = (fv0) obj;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    fv0Var.a(null);
                    break;
                }
                break;
            case 7:
                ((Runnable) obj).run();
                ((ow0) obj2).d0 = null;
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
                pd pdVar = (pd) obj;
                String str = LaunchActivity.C1;
                if (pdVar == launchActivity.G0) {
                    ActionBarLayout actionBarLayout = launchActivity.p0;
                    e lastFragment = actionBarLayout == null ? null : actionBarLayout.getLastFragment();
                    try {
                        String str2 = pf6.D0().B.c;
                        if (lastFragment != null) {
                            t31 Q = b41.b0(lastFragment).Q(R.raw.msg_translate, 36, LaunchActivity.T(2131752518, "ChangeLanguageLater", str2.equals("en") ? launchActivity.J0 : launchActivity.I0));
                            Q.j = 5000;
                            Q.j();
                        } else {
                            t31 Q2 = new b41(m21.a(launchActivity), null).Q(R.raw.msg_translate, 36, LaunchActivity.T(2131752518, "ChangeLanguageLater", str2.equals("en") ? launchActivity.J0 : launchActivity.I0));
                            Q2.j = 5000;
                            Q2.j();
                        }
                    } catch (Exception e) {
                        ve4.g(e, true);
                    }
                    launchActivity.G0 = null;
                } else if (pdVar == launchActivity.E0) {
                    zg7.e1();
                    SharedPreferences.Editor edit = zg7.e1().edit();
                    edit.putBoolean("proxy_enabled", false);
                    edit.commit();
                    ConnectionsManager.setProxySettings(false, null);
                    es7.e().k(es7.D4, new Object[0]);
                    launchActivity.E0 = null;
                }
                launchActivity.D0.remove(pdVar);
                break;
            case 11:
                p57 p57Var = (p57) obj2;
                if (!((boolean[]) obj)[0]) {
                    p57Var.Q();
                    break;
                }
                break;
            case 12:
                ho1 ho1Var = (ho1) obj;
                if (!((boolean[]) obj2)[0]) {
                    ho1Var.run();
                    break;
                }
                break;
            case 13:
                e88 e88Var = (e88) obj;
                if (!((boolean[]) obj2)[0]) {
                    e88Var.a(Boolean.FALSE);
                    break;
                }
                break;
            case 14:
                n5a n5aVar = (n5a) obj2;
                if (!((boolean[]) obj)[0]) {
                    n5aVar.a(true);
                }
                n5aVar.x = null;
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
                aaa aaaVar = (aaa) obj2;
                if (!((boolean[]) obj)[0]) {
                    aaaVar.a(Boolean.FALSE, null);
                    break;
                }
                break;
            case 17:
                qqc qqcVar = (qqc) obj2;
                if (!((boolean[]) obj)[0]) {
                    qqcVar.u0.b();
                    break;
                }
                break;
            default:
                TLRPC.User user = (TLRPC.User) obj2;
                TL_wallet.walletTransactionPeerUser wallettransactionpeeruser = (TL_wallet.walletTransactionPeerUser) obj;
                e S = LaunchActivity.S();
                if (S != null) {
                    if (user != null) {
                        k0dVar = new k0d(user);
                    } else {
                        k0dVar = new k0d(wallettransactionpeeruser.address);
                        k0dVar.A0(wallettransactionpeeruser.domain);
                    }
                    S.presentFragment(k0dVar);
                    break;
                }
                break;
        }
    }
}
