// default package

import android.animation.AnimatorSet;
import android.app.Activity;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import org.json.JSONObject;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.DataAutoDownloadActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l83 implements View.OnClickListener {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ l83(b61 b61Var, TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth, boolean[] zArr, ly0 ly0Var, b61 b61Var2, pw0 pw0Var, int i) {
        this.c = b61Var;
        this.d = tL_messages_requestUrlAuth;
        this.e = zArr;
        this.f = ly0Var;
        this.h = b61Var2;
        this.n = pw0Var;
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
                ((DataAutoDownloadActivity) obj6).o0((rqb) obj5, (rqb[]) obj4, this.b, (wp6[]) obj3, (uqb[]) obj2, (AnimatorSet[]) obj, view);
                break;
            case 1:
                TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth = (TLRPC.TL_messages_requestUrlAuth) obj5;
                boolean[] zArr = (boolean[]) obj4;
                ly0 ly0Var = (ly0) obj3;
                b61 b61Var = (b61) obj2;
                pw0 pw0Var = (pw0) obj;
                if (!((b61) obj6).R) {
                    if (tL_messages_requestUrlAuth != null && !TextUtils.isEmpty(tL_messages_requestUrlAuth.url)) {
                        if (!b61Var.R) {
                            b61Var.setLoading(true);
                            if (pw0Var != null) {
                                boolean z = pw0.R0;
                                try {
                                    jSONObject = new JSONObject();
                                } catch (Exception unused) {
                                }
                                pw0Var.v("oauth_result_failed", jSONObject);
                            }
                            TLRPC.TL_messages_declineUrlAuth tL_messages_declineUrlAuth = new TLRPC.TL_messages_declineUrlAuth();
                            tL_messages_declineUrlAuth.url = tL_messages_requestUrlAuth.url;
                            ConnectionsManager.getInstance(i).sendRequestTyped(tL_messages_declineUrlAuth, new qc((byte) 0), new ne7(zArr, ly0Var, (byte) 4));
                            break;
                        }
                    } else {
                        zArr[0] = true;
                        ly0Var.dismiss();
                        break;
                    }
                }
                break;
            case 2:
                b61 b61Var2 = (b61) obj6;
                TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) obj5;
                ly0[] ly0VarArr = (ly0[]) obj4;
                stb stbVar = (stb) obj3;
                boolean[] zArr2 = (boolean[]) obj2;
                Activity activity = (Activity) obj;
                if (!b61Var2.R) {
                    b61Var2.setLoading(true);
                    if (starsSubscription.chat_invite_hash == null) {
                        if (starsSubscription.invoice_slug != null) {
                            zArr2[0] = true;
                            l11.t(activity, Uri.parse("https://t.me/$" + starsSubscription.invoice_slug), true, false, false, new j4b(b61Var2), null, false, true, false, false);
                            break;
                        }
                    } else {
                        TLRPC.TL_messages_checkChatInvite tL_messages_checkChatInvite = new TLRPC.TL_messages_checkChatInvite();
                        tL_messages_checkChatInvite.hash = starsSubscription.chat_invite_hash;
                        int i2 = this.b;
                        ConnectionsManager.getInstance(i2).sendRequest(tL_messages_checkChatInvite, new dv0(b61Var2, ly0VarArr, stbVar, i2, tL_messages_checkChatInvite));
                        break;
                    }
                }
                break;
            default:
                boolean[] zArr3 = (boolean[]) obj6;
                mp7[] mp7VarArr = (mp7[]) obj5;
                stb stbVar2 = (stb) obj4;
                lva lvaVar = (lva) obj3;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj2;
                String str = (String) obj;
                if (!zArr3[0]) {
                    zArr3[0] = true;
                    mv0 mv0Var = new mv0(zArr3, mp7VarArr, stbVar2, lvaVar, (byte) 17);
                    if (!wallettransaction.comment_encrypted_preparing) {
                        c D = c.D(i);
                        String str2 = wallettransaction.comment;
                        c.S("decrypting transaction comment");
                        D.F(true, false, false, new p(D, mv0Var, str, str2));
                        break;
                    } else {
                        mv0Var.a(wallettransaction.comment, null);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ l83(b61 b61Var, TL_stars.StarsSubscription starsSubscription, int i, ly0[] ly0VarArr, stb stbVar, boolean[] zArr, Activity activity) {
        this.c = b61Var;
        this.d = starsSubscription;
        this.b = i;
        this.e = ly0VarArr;
        this.f = stbVar;
        this.h = zArr;
        this.n = activity;
    }

    public /* synthetic */ l83(DataAutoDownloadActivity dataAutoDownloadActivity, rqb rqbVar, rqb[] rqbVarArr, int i, wp6[] wp6VarArr, uqb[] uqbVarArr, AnimatorSet[] animatorSetArr) {
        this.c = dataAutoDownloadActivity;
        this.d = rqbVar;
        this.e = rqbVarArr;
        this.b = i;
        this.f = wp6VarArr;
        this.h = uqbVarArr;
        this.n = animatorSetArr;
    }

    public /* synthetic */ l83(boolean[] zArr, mp7[] mp7VarArr, stb stbVar, lva lvaVar, TL_wallet.walletTransaction wallettransaction, int i, String str) {
        this.c = zArr;
        this.d = mp7VarArr;
        this.e = stbVar;
        this.f = lvaVar;
        this.h = wallettransaction;
        this.b = i;
        this.n = str;
    }
}
