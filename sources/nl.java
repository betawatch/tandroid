// default package

import android.content.Intent;
import android.text.TextUtils;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class nl implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Intent b;

    public /* synthetic */ nl(Intent intent, byte b) {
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
                    int i = b6f.w0;
                    a.v();
                    byte b2 = 0;
                    if (!nm.r2(false) && !fna.A) {
                        String stringExtra = intent.getStringExtra("android.intent.extra.TEXT");
                        if (!TextUtils.isEmpty(stringExtra)) {
                            String stringExtra2 = intent.getStringExtra("com.google.android.voicesearch.extra.RECIPIENT_CONTACT_URI");
                            long parseLong = Long.parseLong(intent.getStringExtra("com.google.android.voicesearch.extra.RECIPIENT_CONTACT_CHAT_ID"));
                            qzc b22 = gj7.w1(i).b2(Long.valueOf(parseLong));
                            if (b22 == null && (b22 = xl7.b0(i).k0(parseLong)) != null) {
                                gj7.w1(i).p4(b22, true, false);
                            }
                            if (b22 != null) {
                                hx2.r(i);
                                if (stringExtra2 != null) {
                                    Utilities.h.b(new nw2(stringExtra2, b2));
                                }
                                vfa.B(i).q0(tfa.c(stringExtra, b22.id, null, null, null, true, null, null, null, true, 0, 0, null, false));
                                break;
                            }
                        }
                    }
                } catch (Exception e) {
                    tg4.g(e, true);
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
