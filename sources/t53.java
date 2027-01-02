// default package

import android.animation.AnimatorSet;
import android.app.Activity;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import org.json.JSONObject;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.DataAutoDownloadActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class t53 implements View.OnClickListener {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ t53(e61 e61Var, iyc iycVar, int i, ny0[] ny0VarArr, ave aveVar, boolean[] zArr, Activity activity) {
        this.c = e61Var;
        this.d = iycVar;
        this.b = i;
        this.e = ny0VarArr;
        this.f = aveVar;
        this.h = zArr;
        this.n = activity;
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
                ((DataAutoDownloadActivity) obj6).w0((xre) obj5, (xre[]) obj4, this.b, (xn6[]) obj3, (ase[]) obj2, (AnimatorSet[]) obj, view);
                break;
            case 1:
                lee leeVar = (lee) obj5;
                boolean[] zArr = (boolean[]) obj4;
                ny0 ny0Var = (ny0) obj3;
                e61 e61Var = (e61) obj2;
                sw0 sw0Var = (sw0) obj;
                if (!((e61) obj6).U) {
                    if (leeVar != null && !TextUtils.isEmpty(leeVar.url)) {
                        if (!e61Var.U) {
                            e61Var.setLoading(true);
                            if (sw0Var != null) {
                                boolean z = sw0.U0;
                                try {
                                    jSONObject = new JSONObject();
                                } catch (Exception unused) {
                                }
                                sw0Var.v("oauth_result_failed", jSONObject);
                            }
                            c8e c8eVar = new c8e();
                            c8eVar.url = leeVar.url;
                            ConnectionsManager.getInstance(i).sendRequestTyped(c8eVar, new mc((byte) 0), new pa7(zArr, ny0Var, (byte) 5));
                            break;
                        }
                    } else {
                        zArr[0] = true;
                        ny0Var.dismiss();
                        break;
                    }
                }
                break;
            case 2:
                e61 e61Var2 = (e61) obj6;
                iyc iycVar = (iyc) obj5;
                ny0[] ny0VarArr = (ny0[]) obj4;
                ave aveVar = (ave) obj3;
                boolean[] zArr2 = (boolean[]) obj2;
                Activity activity = (Activity) obj;
                if (!e61Var2.U) {
                    e61Var2.setLoading(true);
                    if (iycVar.chat_invite_hash == null) {
                        if (iycVar.invoice_slug != null) {
                            zArr2[0] = true;
                            i4h.t(activity, Uri.parse("https://t.me/$" + iycVar.invoice_slug), true, false, false, new rwa(e61Var2), null, false, true, false, false);
                            break;
                        }
                    } else {
                        r7e r7eVar = new r7e();
                        r7eVar.hash = iycVar.chat_invite_hash;
                        int i2 = this.b;
                        ConnectionsManager.getInstance(i2).sendRequest(r7eVar, new gv0(e61Var2, ny0VarArr, aveVar, i2, r7eVar));
                        break;
                    }
                }
                break;
            default:
                boolean[] zArr3 = (boolean[]) obj6;
                qm7[] qm7VarArr = (qm7[]) obj5;
                ave aveVar2 = (ave) obj4;
                coa coaVar = (coa) obj3;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj2;
                String str = (String) obj;
                if (!zArr3[0]) {
                    zArr3[0] = true;
                    pv0 pv0Var = new pv0(zArr3, qm7VarArr, aveVar2, coaVar, (byte) 17);
                    if (!wallettransaction.comment_encrypted_preparing) {
                        c F = c.F(i);
                        String str2 = wallettransaction.comment;
                        c.V("decrypting transaction comment");
                        F.H(true, false, false, new p(F, pv0Var, str, str2));
                        break;
                    } else {
                        pv0Var.a(wallettransaction.comment, null);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ t53(e61 e61Var, lee leeVar, boolean[] zArr, ny0 ny0Var, e61 e61Var2, sw0 sw0Var, int i) {
        this.c = e61Var;
        this.d = leeVar;
        this.e = zArr;
        this.f = ny0Var;
        this.h = e61Var2;
        this.n = sw0Var;
        this.b = i;
    }

    public /* synthetic */ t53(DataAutoDownloadActivity dataAutoDownloadActivity, xre xreVar, xre[] xreVarArr, int i, xn6[] xn6VarArr, ase[] aseVarArr, AnimatorSet[] animatorSetArr) {
        this.c = dataAutoDownloadActivity;
        this.d = xreVar;
        this.e = xreVarArr;
        this.b = i;
        this.f = xn6VarArr;
        this.h = aseVarArr;
        this.n = animatorSetArr;
    }

    public /* synthetic */ t53(boolean[] zArr, qm7[] qm7VarArr, ave aveVar, coa coaVar, TL_wallet.walletTransaction wallettransaction, int i, String str) {
        this.c = zArr;
        this.d = qm7VarArr;
        this.e = aveVar;
        this.f = coaVar;
        this.h = wallettransaction;
        this.b = i;
        this.n = str;
    }
}
