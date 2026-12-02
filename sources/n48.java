// default package

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.util.Base64;
import org.json.JSONObject;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class n48 implements e43 {
    public final /* synthetic */ kl6 a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ int c;

    public n48(kl6 kl6Var, Context context, int i) {
        this.a = kl6Var;
        this.b = context;
        this.c = i;
    }

    @Override // e43
    public final void a(Object obj) {
        hy4 hy4Var = (hy4) obj;
        boolean z = hy4Var instanceof jr7;
        kl6 kl6Var = this.a;
        if (z) {
            kl6Var.a(0L, null, "EMPTY");
            return;
        }
        if (hy4Var instanceof ey4) {
            kl6Var.a(0L, null, "CANCELLED");
        } else if (hy4Var instanceof iy4) {
            kl6Var.a(0L, null, "CANCELLED");
        } else if (hy4Var != null) {
            kl6Var.a(0L, null, hy4Var.getMessage());
        }
    }

    @Override // e43
    public final void onResult(Object obj) {
        final kl6 kl6Var = this.a;
        b43 b43Var = ((ky4) obj).a;
        TL_account.finishPasskeyLogin finishpasskeylogin = new TL_account.finishPasskeyLogin();
        finishpasskeylogin.credential = new TL_account.inputPasskeyCredentialPublicKey();
        try {
            JSONObject jSONObject = new JSONObject(((Bundle) b43Var.a).getString("androidx.credentials.BUNDLE_KEY_AUTHENTICATION_RESPONSE_JSON"));
            finishpasskeylogin.credential.id = jSONObject.getString("id");
            finishpasskeylogin.credential.raw_id = jSONObject.getString("rawId");
            JSONObject jSONObject2 = jSONObject.getJSONObject("response");
            TL_account.inputPasskeyResponseLogin inputpasskeyresponselogin = new TL_account.inputPasskeyResponseLogin();
            TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
            inputpasskeyresponselogin.client_data = tL_dataJSON;
            tL_dataJSON.data = new String(Base64.decode(jSONObject2.getString("clientDataJSON"), 8));
            inputpasskeyresponselogin.authenticator_data = Base64.decode(jSONObject2.getString("authenticatorData"), 8);
            inputpasskeyresponselogin.signature = Base64.decode(jSONObject2.getString("signature"), 8);
            String str = new String(Base64.decode(jSONObject2.getString("userHandle"), 8));
            inputpasskeyresponselogin.user_handle = str;
            int parseInt = Integer.parseInt(str.split(":")[0]);
            final long parseLong = Long.parseLong(inputpasskeyresponselogin.user_handle.split(":")[1]);
            finishpasskeylogin.credential.response = inputpasskeyresponselogin;
            pd pdVar = new pd(3, null, this.b);
            pdVar.q(500L);
            int i = this.c;
            if (parseInt != ConnectionsManager.getInstance(i).getCurrentDatacenterId()) {
                int currentDatacenterId = ConnectionsManager.getInstance(i).getCurrentDatacenterId();
                long currentAuthKeyId = ConnectionsManager.getInstance(i).getCurrentAuthKeyId();
                ConnectionsManager.getInstance(i).setDefaultDatacenterId(parseInt);
                finishpasskeylogin.flags |= 1;
                finishpasskeylogin.from_dc_id = currentDatacenterId;
                finishpasskeylogin.from_auth_key_id = currentAuthKeyId;
            }
            final int sendRequestTyped = ConnectionsManager.getInstance(i).sendRequestTyped(finishpasskeylogin, new pc((byte) 0), new ry4(pdVar, kl6Var, parseLong, (byte) 4), parseInt, 72);
            final int i2 = this.c;
            pdVar.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: m48
                @Override // android.content.DialogInterface.OnCancelListener
                public final void onCancel(DialogInterface dialogInterface) {
                    ConnectionsManager.getInstance(i2).cancelRequest(sendRequestTyped, true);
                    kl6Var.a(Long.valueOf(parseLong), null, "CANCELLED");
                }
            });
        } catch (Exception e) {
            ve4.g(e, true);
            kl6Var.a(0L, null, e.getMessage());
        }
    }
}
