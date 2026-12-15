// default package

import android.content.Intent;
import android.text.TextUtils;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class bl implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Intent b;

    public /* synthetic */ bl(Intent intent, byte b) {
        this.a = b;
        this.b = intent;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Intent intent = this.b;
        switch (b) {
            case 0:
                try {
                    int i = dlc.t0;
                    a.v();
                    byte b2 = 0;
                    if (!bm.q2(false) && !goa.B) {
                        String stringExtra = intent.getStringExtra("android.intent.extra.TEXT");
                        if (!TextUtils.isEmpty(stringExtra)) {
                            String stringExtra2 = intent.getStringExtra("com.google.android.voicesearch.extra.RECIPIENT_CONTACT_URI");
                            long parseLong = Long.parseLong(intent.getStringExtra("com.google.android.voicesearch.extra.RECIPIENT_CONTACT_CHAT_ID"));
                            TLRPC.User X1 = lj7.s1(i).X1(Long.valueOf(parseLong));
                            if (X1 == null && (X1 = zl7.a0(i).j0(parseLong)) != null) {
                                lj7.s1(i).j4(X1, true, false);
                            }
                            if (X1 != null) {
                                by2.r(i);
                                if (stringExtra2 != null) {
                                    Utilities.h.b(new ix2(stringExtra2, b2));
                                }
                                qga.B(i).q0(oga.b(stringExtra, X1.id, null, null, null, true, null, null, null, true, 0, 0, null, false));
                                break;
                            }
                        }
                    }
                } catch (Exception e) {
                    bg4.g(e, true);
                    return;
                }
                break;
            case 1:
                a.b.sendBroadcast(intent);
                break;
            case 2:
                a.b.sendBroadcast(intent);
                break;
            case 3:
                a.b.sendBroadcast(intent);
                break;
            case 4:
                try {
                    a.b.sendBroadcast(intent);
                    break;
                } catch (Exception unused) {
                    return;
                }
            default:
                a.b.sendBroadcast(intent);
                break;
        }
    }
}
