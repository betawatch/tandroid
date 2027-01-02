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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ch implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ch(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        Runnable runnable;
        b3g b3gVar;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                pm.x1((EditText) obj2);
                pm.x1((EditText) obj);
                break;
            case 1:
                dt2 dt2Var = (dt2) obj;
                if (!((AtomicBoolean) obj2).get()) {
                    dt2Var.accept(Boolean.FALSE);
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
                th0 th0Var = (th0) obj;
                eVar2.onPause();
                eVar2.onFragmentDestroy();
                if (th0Var != null && (runnable = th0Var.b) != null) {
                    runnable.run();
                    break;
                }
                break;
            case 4:
                po9 po9Var = (po9) obj;
                if (!((AtomicBoolean) obj2).get()) {
                    po9Var.run();
                    break;
                }
                break;
            case 5:
                boolean[] zArr = (boolean[]) obj2;
                mv0 mv0Var = (mv0) obj;
                if (!zArr[0]) {
                    mv0Var.a(Boolean.FALSE);
                    zArr[0] = true;
                    break;
                }
                break;
            case 6:
                boolean[] zArr2 = (boolean[]) obj2;
                jv0 jv0Var = (jv0) obj;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    jv0Var.a(null);
                    break;
                }
                break;
            case 7:
                ((Runnable) obj).run();
                ((sw0) obj2).g0 = null;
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
                externalActionActivity.setResult(1, new Intent().putExtra("error", ((bvb) obj).text));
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
                        String str2 = md6.D0().B.c;
                        if (lastFragment != null) {
                            w31 Q = d41.b0(lastFragment).Q(R.raw.msg_translate, 36, LaunchActivity.U(2131752488, "ChangeLanguageLater", str2.equals("en") ? launchActivity.M0 : launchActivity.L0));
                            Q.j = 5000;
                            Q.j();
                        } else {
                            w31 Q2 = new d41(r21.a(launchActivity), null).Q(R.raw.msg_translate, 36, LaunchActivity.U(2131752488, "ChangeLanguageLater", str2.equals("en") ? launchActivity.M0 : launchActivity.L0));
                            Q2.j = 5000;
                            Q2.j();
                        }
                    } catch (Exception e) {
                        xc4.g(e, true);
                    }
                    launchActivity.J0 = null;
                } else if (bfVar == launchActivity.H0) {
                    rd7.g1();
                    SharedPreferences.Editor edit = rd7.g1().edit();
                    edit.putBoolean("proxy_enabled", false);
                    edit.commit();
                    ConnectionsManager.setProxySettings(false, null);
                    jq7.e().k(jq7.J4, new Object[0]);
                    launchActivity.H0 = null;
                }
                launchActivity.G0.remove(bfVar);
                break;
            case 11:
                u27 u27Var = (u27) obj2;
                if (!((boolean[]) obj)[0]) {
                    u27Var.Q();
                    break;
                }
                break;
            case 12:
                hm1 hm1Var = (hm1) obj;
                if (!((boolean[]) obj2)[0]) {
                    hm1Var.run();
                    break;
                }
                break;
            case 13:
                e68 e68Var = (e68) obj;
                if (!((boolean[]) obj2)[0]) {
                    e68Var.a(Boolean.FALSE);
                    break;
                }
                break;
            case 14:
                vz9 vz9Var = (vz9) obj2;
                if (!((boolean[]) obj)[0]) {
                    vz9Var.a(true);
                }
                vz9Var.x = null;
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
                y3a y3aVar = (y3a) obj2;
                if (!((boolean[]) obj)[0]) {
                    y3aVar.a(Boolean.FALSE, null);
                    break;
                }
                break;
            case 17:
                ktf ktfVar = (ktf) obj2;
                if (!((boolean[]) obj)[0]) {
                    ktfVar.x0.b();
                    break;
                }
                break;
            default:
                w8d w8dVar = (w8d) obj2;
                pcd pcdVar = (pcd) obj;
                e T = LaunchActivity.T();
                if (T != null) {
                    if (w8dVar != null) {
                        b3gVar = new b3g(w8dVar);
                    } else {
                        b3gVar = new b3g(pcdVar.address);
                        b3gVar.I0(pcdVar.domain);
                    }
                    T.presentFragment(b3gVar);
                    break;
                }
                break;
        }
    }
}
