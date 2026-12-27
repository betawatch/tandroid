// default package

import android.animation.AnimatorSet;
import android.app.Activity;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import org.json.JSONObject;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.DataAutoDownloadActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hb3 implements View.OnClickListener {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ hb3(y71 y71Var, z8d z8dVar, boolean[] zArr, d01 d01Var, y71 y71Var2, hy0 hy0Var, int i) {
        this.c = y71Var;
        this.d = z8dVar;
        this.e = zArr;
        this.f = d01Var;
        this.h = y71Var2;
        this.n = hy0Var;
        this.b = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        JSONObject jSONObject = null;
        int i = this.b;
        Object obj = this.n;
        Object obj2 = this.h;
        Object obj3 = this.f;
        Object obj4 = this.e;
        Object obj5 = this.d;
        Object obj6 = this.c;
        switch (b) {
            case 0:
                ((DataAutoDownloadActivity) obj6).w0((zmd) obj5, (zmd[]) obj4, this.b, (bz6[]) obj3, (cnd[]) obj2, (AnimatorSet[]) obj, view);
                break;
            case 1:
                z8d z8dVar = (z8d) obj5;
                boolean[] zArr = (boolean[]) obj4;
                d01 d01Var = (d01) obj3;
                y71 y71Var = (y71) obj2;
                hy0 hy0Var = (hy0) obj;
                if (!((y71) obj6).U) {
                    if (z8dVar != null && !TextUtils.isEmpty(z8dVar.url)) {
                        if (!y71Var.U) {
                            y71Var.setLoading(true);
                            if (hy0Var != null) {
                                boolean z = hy0.U0;
                                try {
                                    jSONObject = new JSONObject();
                                } catch (Exception unused) {
                                }
                                hy0Var.v("oauth_result_failed", jSONObject);
                            }
                            r2d r2dVar = new r2d();
                            r2dVar.url = z8dVar.url;
                            ConnectionsManager.getInstance(i).sendRequestTyped(r2dVar, new oc((byte) 0), new pm7(zArr, d01Var, (byte) 5));
                            break;
                        }
                    } else {
                        zArr[0] = true;
                        d01Var.dismiss();
                        break;
                    }
                }
                break;
            case 2:
                y71 y71Var2 = (y71) obj6;
                TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) obj5;
                d01[] d01VarArr = (d01[]) obj4;
                bqd bqdVar = (bqd) obj3;
                boolean[] zArr2 = (boolean[]) obj2;
                Activity activity = (Activity) obj;
                if (!y71Var2.U) {
                    y71Var2.setLoading(true);
                    if (starsSubscription.chat_invite_hash == null) {
                        if (starsSubscription.invoice_slug != null) {
                            zArr2[0] = true;
                            f31.t(activity, Uri.parse("https://t.me/$" + starsSubscription.invoice_slug), true, false, false, new ahb(y71Var2), null, false, true, false, false);
                            break;
                        }
                    } else {
                        g2d g2dVar = new g2d();
                        g2dVar.hash = starsSubscription.chat_invite_hash;
                        int i2 = this.b;
                        ConnectionsManager.getInstance(i2).sendRequest(g2dVar, new vw0(y71Var2, d01VarArr, bqdVar, i2, g2dVar));
                        break;
                    }
                }
                break;
            default:
                boolean[] zArr3 = (boolean[]) obj6;
                xy7[] xy7VarArr = (xy7[]) obj5;
                bqd bqdVar2 = (bqd) obj4;
                y7b y7bVar = (y7b) obj3;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj2;
                String str = (String) obj;
                if (!zArr3[0]) {
                    zArr3[0] = true;
                    ex0 ex0Var = new ex0(zArr3, xy7VarArr, bqdVar2, y7bVar, (byte) 17);
                    if (!wallettransaction.comment_encrypted_preparing) {
                        c F = c.F(i);
                        String str2 = wallettransaction.comment;
                        c.V("decrypting transaction comment");
                        F.H(true, false, false, new o(F, ex0Var, str, str2));
                        break;
                    } else {
                        ex0Var.a(wallettransaction.comment, null);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ hb3(y71 y71Var, TL_stars.StarsSubscription starsSubscription, int i, d01[] d01VarArr, bqd bqdVar, boolean[] zArr, Activity activity) {
        this.c = y71Var;
        this.d = starsSubscription;
        this.b = i;
        this.e = d01VarArr;
        this.f = bqdVar;
        this.h = zArr;
        this.n = activity;
    }

    public /* synthetic */ hb3(DataAutoDownloadActivity dataAutoDownloadActivity, zmd zmdVar, zmd[] zmdVarArr, int i, bz6[] bz6VarArr, cnd[] cndVarArr, AnimatorSet[] animatorSetArr) {
        this.c = dataAutoDownloadActivity;
        this.d = zmdVar;
        this.e = zmdVarArr;
        this.b = i;
        this.f = bz6VarArr;
        this.h = cndVarArr;
        this.n = animatorSetArr;
    }

    public /* synthetic */ hb3(boolean[] zArr, xy7[] xy7VarArr, bqd bqdVar, y7b y7bVar, TL_wallet.walletTransaction wallettransaction, int i, String str) {
        this.c = zArr;
        this.d = xy7VarArr;
        this.e = bqdVar;
        this.f = y7bVar;
        this.h = wallettransaction;
        this.b = i;
        this.n = str;
    }
}
