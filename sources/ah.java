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
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ExternalActionActivity;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class ah implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ah(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        Runnable runnable;
        e3g e3gVar;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                pm.x1((EditText) obj2);
                pm.x1((EditText) obj);
                break;
            case 1:
                au2 au2Var = (au2) obj;
                if (!((AtomicBoolean) obj2).get()) {
                    au2Var.accept(Boolean.FALSE);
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
                uh0 uh0Var = (uh0) obj;
                eVar2.onPause();
                eVar2.onFragmentDestroy();
                if (uh0Var != null && (runnable = uh0Var.b) != null) {
                    runnable.run();
                    break;
                }
                break;
            case 4:
                ys9 ys9Var = (ys9) obj;
                if (!((AtomicBoolean) obj2).get()) {
                    ys9Var.run();
                    break;
                }
                break;
            case 5:
                boolean[] zArr = (boolean[]) obj2;
                qv0 qv0Var = (qv0) obj;
                if (!zArr[0]) {
                    qv0Var.a(Boolean.FALSE);
                    zArr[0] = true;
                    break;
                }
                break;
            case 6:
                boolean[] zArr2 = (boolean[]) obj2;
                nv0 nv0Var = (nv0) obj;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    nv0Var.a(null);
                    break;
                }
                break;
            case 7:
                ((Runnable) obj).run();
                ((ww0) obj2).g0 = null;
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
                externalActionActivity.setResult(1, new Intent().putExtra("error", ((jxb) obj).text));
                externalActionActivity.finish();
                break;
            case 10:
                LaunchActivity launchActivity = (LaunchActivity) obj2;
                bf bfVar = (bf) obj;
                String str = LaunchActivity.I1;
                if (bfVar == launchActivity.J0) {
                    ActionBarLayout actionBarLayout = launchActivity.s0;
                    e lastFragment = actionBarLayout == null ? null : actionBarLayout.getLastFragment();
                    try {
                        String str2 = rf6.D0().B.c;
                        if (lastFragment != null) {
                            c41 Q = j41.b0(lastFragment).Q(R.raw.msg_translate, 36, LaunchActivity.U(2131752488, "ChangeLanguageLater", str2.equals("en") ? launchActivity.M0 : launchActivity.L0));
                            Q.j = 5000;
                            Q.j();
                        } else {
                            c41 Q2 = new j41(w21.a(launchActivity), null).Q(R.raw.msg_translate, 36, LaunchActivity.U(2131752488, "ChangeLanguageLater", str2.equals("en") ? launchActivity.M0 : launchActivity.L0));
                            Q2.j = 5000;
                            Q2.j();
                        }
                    } catch (Exception e) {
                        qe4.g(e, true);
                    }
                    launchActivity.J0 = null;
                } else if (bfVar == launchActivity.H0) {
                    gg7.g1();
                    SharedPreferences.Editor edit = gg7.g1().edit();
                    edit.putBoolean("proxy_enabled", false);
                    edit.commit();
                    ConnectionsManager.setProxySettings(false, null);
                    ws7.e().k(ws7.J4, new Object[0]);
                    launchActivity.H0 = null;
                }
                launchActivity.G0.remove(bfVar);
                break;
            case 11:
                d57 d57Var = (d57) obj2;
                if (!((boolean[]) obj)[0]) {
                    d57Var.Q();
                    break;
                }
                break;
            case 12:
                om1 om1Var = (om1) obj;
                if (!((boolean[]) obj2)[0]) {
                    om1Var.run();
                    break;
                }
                break;
            case 13:
                v88 v88Var = (v88) obj;
                if (!((boolean[]) obj2)[0]) {
                    v88Var.a(Boolean.FALSE);
                    break;
                }
                break;
            case 14:
                f4a f4aVar = (f4a) obj2;
                if (!((boolean[]) obj)[0]) {
                    f4aVar.a(true);
                }
                f4aVar.x = null;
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
                k8a k8aVar = (k8a) obj2;
                if (!((boolean[]) obj)[0]) {
                    k8aVar.a(Boolean.FALSE, null);
                    break;
                }
                break;
            case 17:
                mtf mtfVar = (mtf) obj2;
                if (!((boolean[]) obj)[0]) {
                    mtfVar.x0.b();
                    break;
                }
                break;
            default:
                s8d s8dVar = (s8d) obj2;
                lcd lcdVar = (lcd) obj;
                e T = LaunchActivity.T();
                if (T != null) {
                    if (s8dVar != null) {
                        e3gVar = new e3g(s8dVar);
                    } else {
                        e3gVar = new e3g(lcdVar.address);
                        e3gVar.I0(lcdVar.domain);
                    }
                    T.presentFragment(e3gVar);
                    break;
                }
                break;
        }
    }
}
