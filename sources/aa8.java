// default package

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.util.Base64;
import org.json.JSONObject;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class aa8 implements d43 {
    public final /* synthetic */ dp6 a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ int c;

    public aa8(dp6 dp6Var, Context context, int i) {
        this.a = dp6Var;
        this.b = context;
        this.c = i;
    }

    @Override // d43
    public final void onResult(Object obj) {
        final dp6 dp6Var = this.a;
        a43 a43Var = ((u05) obj).a;
        krd krdVar = new krd();
        krdVar.credential = new y7c();
        try {
            JSONObject jSONObject = new JSONObject(((Bundle) a43Var.a).getString("androidx.credentials.BUNDLE_KEY_AUTHENTICATION_RESPONSE_JSON"));
            krdVar.credential.id = jSONObject.getString("id");
            krdVar.credential.raw_id = jSONObject.getString("rawId");
            JSONObject jSONObject2 = jSONObject.getJSONObject("response");
            a8c a8cVar = new a8c();
            d0c d0cVar = new d0c();
            a8cVar.client_data = d0cVar;
            d0cVar.data = new String(Base64.decode(jSONObject2.getString("clientDataJSON"), 8));
            a8cVar.authenticator_data = Base64.decode(jSONObject2.getString("authenticatorData"), 8);
            a8cVar.signature = Base64.decode(jSONObject2.getString("signature"), 8);
            String str = new String(Base64.decode(jSONObject2.getString("userHandle"), 8));
            a8cVar.user_handle = str;
            int parseInt = Integer.parseInt(str.split(":")[0]);
            final long parseLong = Long.parseLong(a8cVar.user_handle.split(":")[1]);
            krdVar.credential.response = a8cVar;
            ze zeVar = new ze(3, null, this.b);
            zeVar.r(500L);
            int i = this.c;
            if (parseInt != ConnectionsManager.getInstance(i).getCurrentDatacenterId()) {
                int currentDatacenterId = ConnectionsManager.getInstance(i).getCurrentDatacenterId();
                long currentAuthKeyId = ConnectionsManager.getInstance(i).getCurrentAuthKeyId();
                ConnectionsManager.getInstance(i).setDefaultDatacenterId(parseInt);
                krdVar.flags |= 1;
                krdVar.from_dc_id = currentDatacenterId;
                krdVar.from_auth_key_id = currentAuthKeyId;
            }
            final int sendRequestTyped = ConnectionsManager.getInstance(i).sendRequestTyped(krdVar, new lc((byte) 0), new b15(zeVar, dp6Var, parseLong, (byte) 4), parseInt, 72);
            final int i2 = this.c;
            zeVar.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: z98
                @Override // android.content.DialogInterface.OnCancelListener
                public final void onCancel(DialogInterface dialogInterface) {
                    ConnectionsManager.getInstance(i2).cancelRequest(sendRequestTyped, true);
                    dp6Var.a(Long.valueOf(parseLong), null, "CANCELLED");
                }
            });
        } catch (Exception e) {
            ug4.g(e, true);
            dp6Var.a(0L, null, e.getMessage());
        }
    }

    @Override // d43
    public final void r(Object obj) {
        r05 r05Var = (r05) obj;
        boolean z = r05Var instanceof iw7;
        dp6 dp6Var = this.a;
        if (z) {
            dp6Var.a(0L, null, "EMPTY");
            return;
        }
        if (r05Var instanceof o05) {
            dp6Var.a(0L, null, "CANCELLED");
        } else if (r05Var instanceof s05) {
            dp6Var.a(0L, null, "CANCELLED");
        } else if (r05Var != null) {
            dp6Var.a(0L, null, r05Var.getMessage());
        }
    }
}
