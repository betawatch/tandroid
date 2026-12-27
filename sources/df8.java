// default package

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.util.Base64;
import org.json.JSONObject;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class df8 implements z63 {
    public final /* synthetic */ ou6 a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ int c;

    public df8(ou6 ou6Var, Context context, int i) {
        this.a = ou6Var;
        this.b = context;
        this.c = i;
    }

    @Override // z63
    public final void onResult(Object obj) {
        final ou6 ou6Var = this.a;
        w63 w63Var = ((t45) obj).a;
        dvc dvcVar = new dvc();
        dvcVar.credential = new TL_account.inputPasskeyCredentialPublicKey();
        try {
            JSONObject jSONObject = new JSONObject(((Bundle) w63Var.a).getString("androidx.credentials.BUNDLE_KEY_AUTHENTICATION_RESPONSE_JSON"));
            dvcVar.credential.id = jSONObject.getString("id");
            dvcVar.credential.raw_id = jSONObject.getString("rawId");
            JSONObject jSONObject2 = jSONObject.getJSONObject("response");
            TL_account.inputPasskeyResponseLogin inputpasskeyresponselogin = new TL_account.inputPasskeyResponseLogin();
            e1c e1cVar = new e1c();
            inputpasskeyresponselogin.client_data = e1cVar;
            e1cVar.data = new String(Base64.decode(jSONObject2.getString("clientDataJSON"), 8));
            inputpasskeyresponselogin.authenticator_data = Base64.decode(jSONObject2.getString("authenticatorData"), 8);
            inputpasskeyresponselogin.signature = Base64.decode(jSONObject2.getString("signature"), 8);
            String str = new String(Base64.decode(jSONObject2.getString("userHandle"), 8));
            inputpasskeyresponselogin.user_handle = str;
            int parseInt = Integer.parseInt(str.split(":")[0]);
            final long parseLong = Long.parseLong(inputpasskeyresponselogin.user_handle.split(":")[1]);
            dvcVar.credential.response = inputpasskeyresponselogin;
            df dfVar = new df(3, null, this.b);
            dfVar.r(500L);
            int i = this.c;
            if (parseInt != ConnectionsManager.getInstance(i).getCurrentDatacenterId()) {
                int currentDatacenterId = ConnectionsManager.getInstance(i).getCurrentDatacenterId();
                long currentAuthKeyId = ConnectionsManager.getInstance(i).getCurrentAuthKeyId();
                ConnectionsManager.getInstance(i).setDefaultDatacenterId(parseInt);
                dvcVar.flags |= 1;
                dvcVar.from_dc_id = currentDatacenterId;
                dvcVar.from_auth_key_id = currentAuthKeyId;
            }
            final int sendRequestTyped = ConnectionsManager.getInstance(i).sendRequestTyped(dvcVar, new oc((byte) 0), new a55(dfVar, ou6Var, parseLong, (byte) 4), parseInt, 72);
            final int i2 = this.c;
            dfVar.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: cf8
                @Override // android.content.DialogInterface.OnCancelListener
                public final void onCancel(DialogInterface dialogInterface) {
                    ConnectionsManager.getInstance(i2).cancelRequest(sendRequestTyped, true);
                    ou6Var.a(Long.valueOf(parseLong), null, "CANCELLED");
                }
            });
        } catch (Exception e) {
            lk4.g(e, true);
            ou6Var.a(0L, null, e.getMessage());
        }
    }

    @Override // z63
    public final void v(Object obj) {
        q45 q45Var = (q45) obj;
        boolean z = q45Var instanceof t18;
        ou6 ou6Var = this.a;
        if (z) {
            ou6Var.a(0L, null, "EMPTY");
            return;
        }
        if (q45Var instanceof n45) {
            ou6Var.a(0L, null, "CANCELLED");
        } else if (q45Var instanceof r45) {
            ou6Var.a(0L, null, "CANCELLED");
        } else if (q45Var != null) {
            ou6Var.a(0L, null, q45Var.getMessage());
        }
    }
}
