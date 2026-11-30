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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ff implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ff(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        Runnable runnable;
        zwc zwcVar;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                gl.u1((EditText) obj2);
                gl.u1((EditText) obj);
                break;
            case 1:
                yt2 yt2Var = (yt2) obj;
                if (!((AtomicBoolean) obj2).get()) {
                    yt2Var.accept(Boolean.FALSE);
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
                bg0 bg0Var = (bg0) obj;
                eVar2.onPause();
                eVar2.onFragmentDestroy();
                if (bg0Var != null && (runnable = bg0Var.b) != null) {
                    runnable.run();
                    break;
                }
                break;
            case 4:
                jt jtVar = (jt) obj;
                if (!((AtomicBoolean) obj2).get()) {
                    jtVar.run();
                    break;
                }
                break;
            case 5:
                boolean[] zArr = (boolean[]) obj2;
                ku0 ku0Var = (ku0) obj;
                if (!zArr[0]) {
                    ku0Var.a(Boolean.FALSE);
                    zArr[0] = true;
                    break;
                }
                break;
            case 6:
                boolean[] zArr2 = (boolean[]) obj2;
                hu0 hu0Var = (hu0) obj;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    hu0Var.a(null);
                    break;
                }
                break;
            case 7:
                ((Runnable) obj).run();
                ((rv0) obj2).d0 = null;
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
                hd hdVar = (hd) obj;
                String str = LaunchActivity.C1;
                if (hdVar == launchActivity.G0) {
                    ActionBarLayout actionBarLayout = launchActivity.p0;
                    e lastFragment = actionBarLayout == null ? null : actionBarLayout.getLastFragment();
                    try {
                        String str2 = sc6.D0().B.c;
                        if (lastFragment != null) {
                            w21 Q = e31.b0(lastFragment).Q(R.raw.msg_translate, 36, LaunchActivity.T(2131752518, "ChangeLanguageLater", str2.equals("en") ? launchActivity.J0 : launchActivity.I0));
                            Q.j = 5000;
                            Q.j();
                        } else {
                            w21 Q2 = new e31(p11.a(launchActivity), null).Q(R.raw.msg_translate, 36, LaunchActivity.T(2131752518, "ChangeLanguageLater", str2.equals("en") ? launchActivity.J0 : launchActivity.I0));
                            Q2.j = 5000;
                            Q2.j();
                        }
                    } catch (Exception e) {
                        yc4.g(e, true);
                    }
                    launchActivity.G0 = null;
                } else if (hdVar == launchActivity.E0) {
                    ce7.e1();
                    SharedPreferences.Editor edit = ce7.e1().edit();
                    edit.putBoolean("proxy_enabled", false);
                    edit.commit();
                    ConnectionsManager.setProxySettings(false, null);
                    ep7.e().k(ep7.D4, new Object[0]);
                    launchActivity.E0 = null;
                }
                launchActivity.D0.remove(hdVar);
                break;
            case 11:
                v27 v27Var = (v27) obj2;
                if (!((boolean[]) obj)[0]) {
                    v27Var.Q();
                    break;
                }
                break;
            case 12:
                in1 in1Var = (in1) obj;
                if (!((boolean[]) obj2)[0]) {
                    in1Var.run();
                    break;
                }
                break;
            case 13:
                c58 c58Var = (c58) obj;
                if (!((boolean[]) obj2)[0]) {
                    c58Var.a(Boolean.FALSE);
                    break;
                }
                break;
            case 14:
                n2a n2aVar = (n2a) obj2;
                if (!((boolean[]) obj)[0]) {
                    n2aVar.a(true);
                }
                n2aVar.x = null;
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
                a7a a7aVar = (a7a) obj2;
                if (!((boolean[]) obj)[0]) {
                    a7aVar.a(Boolean.FALSE, null);
                    break;
                }
                break;
            case 17:
                enc encVar = (enc) obj2;
                if (!((boolean[]) obj)[0]) {
                    encVar.u0.b();
                    break;
                }
                break;
            default:
                TLRPC.User user = (TLRPC.User) obj2;
                TL_wallet.walletTransactionPeerUser wallettransactionpeeruser = (TL_wallet.walletTransactionPeerUser) obj;
                e S = LaunchActivity.S();
                if (S != null) {
                    if (user != null) {
                        zwcVar = new zwc(user);
                    } else {
                        zwcVar = new zwc(wallettransactionpeeruser.address);
                        zwcVar.z0(wallettransactionpeeruser.domain);
                    }
                    S.presentFragment(zwcVar);
                    break;
                }
                break;
        }
    }
}
