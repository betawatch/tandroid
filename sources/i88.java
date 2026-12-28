// default package

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.util.Base64;
import org.json.JSONObject;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class i88 implements c43 {
    public final /* synthetic */ io6 a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ int c;

    public i88(io6 io6Var, Context context, int i) {
        this.a = io6Var;
        this.b = context;
        this.c = i;
    }

    @Override // c43
    public final void onResult(Object obj) {
        final io6 io6Var = this.a;
        z33 z33Var = ((t05) obj).a;
        pod podVar = new pod();
        podVar.credential = new h5c();
        try {
            JSONObject jSONObject = new JSONObject(((Bundle) z33Var.a).getString("androidx.credentials.BUNDLE_KEY_AUTHENTICATION_RESPONSE_JSON"));
            podVar.credential.id = jSONObject.getString("id");
            podVar.credential.raw_id = jSONObject.getString("rawId");
            JSONObject jSONObject2 = jSONObject.getJSONObject("response");
            j5c j5cVar = new j5c();
            vxb vxbVar = new vxb();
            j5cVar.client_data = vxbVar;
            vxbVar.data = new String(Base64.decode(jSONObject2.getString("clientDataJSON"), 8));
            j5cVar.authenticator_data = Base64.decode(jSONObject2.getString("authenticatorData"), 8);
            j5cVar.signature = Base64.decode(jSONObject2.getString("signature"), 8);
            String str = new String(Base64.decode(jSONObject2.getString("userHandle"), 8));
            j5cVar.user_handle = str;
            int parseInt = Integer.parseInt(str.split(":")[0]);
            final long parseLong = Long.parseLong(j5cVar.user_handle.split(":")[1]);
            podVar.credential.response = j5cVar;
            ze zeVar = new ze(3, null, this.b);
            zeVar.r(500L);
            int i = this.c;
            if (parseInt != ConnectionsManager.getInstance(i).getCurrentDatacenterId()) {
                int currentDatacenterId = ConnectionsManager.getInstance(i).getCurrentDatacenterId();
                long currentAuthKeyId = ConnectionsManager.getInstance(i).getCurrentAuthKeyId();
                ConnectionsManager.getInstance(i).setDefaultDatacenterId(parseInt);
                podVar.flags |= 1;
                podVar.from_dc_id = currentDatacenterId;
                podVar.from_auth_key_id = currentAuthKeyId;
            }
            final int sendRequestTyped = ConnectionsManager.getInstance(i).sendRequestTyped(podVar, new lc((byte) 0), new a15(zeVar, io6Var, parseLong, (byte) 4), parseInt, 72);
            final int i2 = this.c;
            zeVar.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: h88
                @Override // android.content.DialogInterface.OnCancelListener
                public final void onCancel(DialogInterface dialogInterface) {
                    ConnectionsManager.getInstance(i2).cancelRequest(sendRequestTyped, true);
                    io6Var.a(Long.valueOf(parseLong), null, "CANCELLED");
                }
            });
        } catch (Exception e) {
            tg4.g(e, true);
            io6Var.a(0L, null, e.getMessage());
        }
    }

    @Override // c43
    public final void r(Object obj) {
        q05 q05Var = (q05) obj;
        boolean z = q05Var instanceof cv7;
        io6 io6Var = this.a;
        if (z) {
            io6Var.a(0L, null, "EMPTY");
            return;
        }
        if (q05Var instanceof n05) {
            io6Var.a(0L, null, "CANCELLED");
        } else if (q05Var instanceof r05) {
            io6Var.a(0L, null, "CANCELLED");
        } else if (q05Var != null) {
            io6Var.a(0L, null, q05Var.getMessage());
        }
    }
}
