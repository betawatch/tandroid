// default package

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.util.Base64;
import org.json.JSONObject;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class dg8 implements a73 {
    public final /* synthetic */ qu6 a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ int c;

    public dg8(qu6 qu6Var, Context context, int i) {
        this.a = qu6Var;
        this.b = context;
        this.c = i;
    }

    @Override // a73
    public final void onResult(Object obj) {
        final qu6 qu6Var = this.a;
        x63 x63Var = ((u45) obj).a;
        lwc lwcVar = new lwc();
        lwcVar.credential = new TL_account.inputPasskeyCredentialPublicKey();
        try {
            JSONObject jSONObject = new JSONObject(((Bundle) x63Var.a).getString("androidx.credentials.BUNDLE_KEY_AUTHENTICATION_RESPONSE_JSON"));
            lwcVar.credential.id = jSONObject.getString("id");
            lwcVar.credential.raw_id = jSONObject.getString("rawId");
            JSONObject jSONObject2 = jSONObject.getJSONObject("response");
            TL_account.inputPasskeyResponseLogin inputpasskeyresponselogin = new TL_account.inputPasskeyResponseLogin();
            l2c l2cVar = new l2c();
            inputpasskeyresponselogin.client_data = l2cVar;
            l2cVar.data = new String(Base64.decode(jSONObject2.getString("clientDataJSON"), 8));
            inputpasskeyresponselogin.authenticator_data = Base64.decode(jSONObject2.getString("authenticatorData"), 8);
            inputpasskeyresponselogin.signature = Base64.decode(jSONObject2.getString("signature"), 8);
            String str = new String(Base64.decode(jSONObject2.getString("userHandle"), 8));
            inputpasskeyresponselogin.user_handle = str;
            int parseInt = Integer.parseInt(str.split(":")[0]);
            final long parseLong = Long.parseLong(inputpasskeyresponselogin.user_handle.split(":")[1]);
            lwcVar.credential.response = inputpasskeyresponselogin;
            df dfVar = new df(3, null, this.b);
            dfVar.r(500L);
            int i = this.c;
            if (parseInt != ConnectionsManager.getInstance(i).getCurrentDatacenterId()) {
                int currentDatacenterId = ConnectionsManager.getInstance(i).getCurrentDatacenterId();
                long currentAuthKeyId = ConnectionsManager.getInstance(i).getCurrentAuthKeyId();
                ConnectionsManager.getInstance(i).setDefaultDatacenterId(parseInt);
                lwcVar.flags |= 1;
                lwcVar.from_dc_id = currentDatacenterId;
                lwcVar.from_auth_key_id = currentAuthKeyId;
            }
            final int sendRequestTyped = ConnectionsManager.getInstance(i).sendRequestTyped(lwcVar, new oc((byte) 0), new b55(dfVar, qu6Var, parseLong, (byte) 4), parseInt, 72);
            final int i2 = this.c;
            dfVar.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: cg8
                @Override // android.content.DialogInterface.OnCancelListener
                public final void onCancel(DialogInterface dialogInterface) {
                    ConnectionsManager.getInstance(i2).cancelRequest(sendRequestTyped, true);
                    qu6Var.a(Long.valueOf(parseLong), null, "CANCELLED");
                }
            });
        } catch (Exception e) {
            mk4.g(e, true);
            qu6Var.a(0L, null, e.getMessage());
        }
    }

    @Override // a73
    public final void v(Object obj) {
        r45 r45Var = (r45) obj;
        boolean z = r45Var instanceof h28;
        qu6 qu6Var = this.a;
        if (z) {
            qu6Var.a(0L, null, "EMPTY");
            return;
        }
        if (r45Var instanceof o45) {
            qu6Var.a(0L, null, "CANCELLED");
        } else if (r45Var instanceof s45) {
            qu6Var.a(0L, null, "CANCELLED");
        } else if (r45Var != null) {
            qu6Var.a(0L, null, r45Var.getMessage());
        }
    }
}
