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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ag implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ag(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        Runnable runnable;
        p2d p2dVar;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                am.w1((EditText) obj2);
                am.w1((EditText) obj);
                break;
            case 1:
                tv2 tv2Var = (tv2) obj;
                if (!((AtomicBoolean) obj2).get()) {
                    tv2Var.accept(Boolean.FALSE);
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
                gu guVar = (gu) obj;
                if (!((AtomicBoolean) obj2).get()) {
                    guVar.run();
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
                ce ceVar = (ce) obj;
                String str = LaunchActivity.D1;
                if (ceVar == launchActivity.G0) {
                    ActionBarLayout actionBarLayout = launchActivity.p0;
                    e lastFragment = actionBarLayout == null ? null : actionBarLayout.getLastFragment();
                    try {
                        String str2 = jh6.D0().B.c;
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
                        lf4.g(e, true);
                    }
                    launchActivity.G0 = null;
                } else if (ceVar == launchActivity.E0) {
                    li7.e1();
                    SharedPreferences.Editor edit = li7.e1().edit();
                    edit.putBoolean("proxy_enabled", false);
                    edit.commit();
                    ConnectionsManager.setProxySettings(false, null);
                    ru7.e().k(ru7.F4, new Object[0]);
                    launchActivity.E0 = null;
                }
                launchActivity.D0.remove(ceVar);
                break;
            case 11:
                y67 y67Var = (y67) obj2;
                if (!((boolean[]) obj)[0]) {
                    y67Var.Q();
                    break;
                }
                break;
            case 12:
                pn1 pn1Var = (pn1) obj;
                if (!((boolean[]) obj2)[0]) {
                    pn1Var.run();
                    break;
                }
                break;
            case 13:
                pa8 pa8Var = (pa8) obj;
                if (!((boolean[]) obj2)[0]) {
                    pa8Var.a(Boolean.FALSE);
                    break;
                }
                break;
            case 14:
                t7a t7aVar = (t7a) obj2;
                if (!((boolean[]) obj)[0]) {
                    t7aVar.a(true);
                }
                t7aVar.x = null;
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
                gca gcaVar = (gca) obj2;
                if (!((boolean[]) obj)[0]) {
                    gcaVar.a(Boolean.FALSE, null);
                    break;
                }
                break;
            case 17:
                vsc vscVar = (vsc) obj2;
                if (!((boolean[]) obj)[0]) {
                    vscVar.u0.b();
                    break;
                }
                break;
            default:
                TLRPC.User user = (TLRPC.User) obj2;
                TL_wallet.walletTransactionPeerUser wallettransactionpeeruser = (TL_wallet.walletTransactionPeerUser) obj;
                e S = LaunchActivity.S();
                if (S != null) {
                    if (user != null) {
                        p2dVar = new p2d(user);
                    } else {
                        p2dVar = new p2d(wallettransactionpeeruser.address);
                        p2dVar.B0(wallettransactionpeeruser.domain);
                    }
                    S.presentFragment(p2dVar);
                    break;
                }
                break;
        }
    }
}
