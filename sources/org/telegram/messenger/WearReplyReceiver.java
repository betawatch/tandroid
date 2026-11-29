package org.telegram.messenger;

import android.app.RemoteInput;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.WearReplyReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public class WearReplyReceiver extends BroadcastReceiver {
    public static final /* synthetic */ int a = 0;

    public static void a(k5 k5Var, CharSequence charSequence, long j, long j2, int i, int[] iArr) {
        s67 s67Var;
        int i2 = k5Var.a;
        s67 s67Var2 = null;
        if (i != 0) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.message = "";
            tL_message.id = i;
            tL_message.peer_id = ye7.t1(i2).z1(j);
            s67Var = new s67(i2, tL_message, false, false);
        } else {
            s67Var = null;
        }
        if (j2 != 0) {
            TLRPC.TL_message tL_message2 = new TLRPC.TL_message();
            tL_message2.message = "";
            tL_message2.id = (int) j2;
            tL_message2.peer_id = ye7.t1(i2).z1(j);
            TLRPC.TL_messageActionTopicCreate tL_messageActionTopicCreate = new TLRPC.TL_messageActionTopicCreate();
            tL_message2.action = tL_messageActionTopicCreate;
            tL_messageActionTopicCreate.title = "";
            s67Var2 = new s67(i2, tL_message2, false, false);
        }
        jaa.B(i2).q0(haa.b(charSequence.toString(), j, s67Var, s67Var2, null, true, null, null, null, true, 0, 0, null, false));
        if (iArr != null && iArr.length > 0) {
            ArrayList arrayList = new ArrayList(iArr.length);
            int length = iArr.length;
            int i3 = 0;
            while (i3 < length) {
                i3 = te4.g(iArr[i3], i3, 1, arrayList);
            }
            nh7 a0 = nh7.a0(i2);
            if (!arrayList.isEmpty()) {
                a0.a.c(new wg7(a0, arrayList, j, (byte) 0));
            }
        }
        if (j2 == 0) {
            ye7.t1(i2).s3(j, i, i, 0, false, j2, 0, true, 0);
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        a.v();
        Bundle resultsFromIntent = RemoteInput.getResultsFromIntent(intent);
        if (resultsFromIntent != null) {
            final CharSequence charSequence = resultsFromIntent.getCharSequence("extra_voice_reply");
            if (TextUtils.isEmpty(charSequence)) {
                return;
            }
            final long longExtra = intent.getLongExtra("dialog_id", 0L);
            final int intExtra = intent.getIntExtra("max_id", 0);
            final long longExtra2 = intent.getLongExtra("topic_id", 0L);
            int intExtra2 = intent.getIntExtra("currentAccount", 0);
            final int[] intArrayExtra = intent.getIntArrayExtra("voice_msg_ids");
            if (longExtra == 0 || intExtra == 0 || !aec.q(intExtra2)) {
                return;
            }
            final k5 a2 = k5.a(intExtra2);
            if (fh3.D(longExtra)) {
                if (ye7.t1(a2.a).Y1(Long.valueOf(longExtra)) == null) {
                    final byte b = 0;
                    Utilities.e.c(new Runnable(this) { // from class: tzc
                        public final /* synthetic */ WearReplyReceiver b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            switch (b) {
                                case 0:
                                    int i = WearReplyReceiver.a;
                                    k5 k5Var = a2;
                                    nh7 a0 = nh7.a0(k5Var.a);
                                    long j = longExtra;
                                    hm.c3(new lc7(this.b, k5Var, a0.j0(j), charSequence, j, longExtra2, intExtra, intArrayExtra));
                                    break;
                                default:
                                    int i2 = WearReplyReceiver.a;
                                    k5 k5Var2 = a2;
                                    nh7 a02 = nh7.a0(k5Var2.a);
                                    long j2 = longExtra;
                                    hm.c3(new lc7(this.b, k5Var2, a02.Q(-j2), charSequence, j2, longExtra2, intExtra, intArrayExtra));
                                    break;
                            }
                        }
                    });
                    return;
                }
            } else if (fh3.y(longExtra) && ye7.t1(a2.a).N0(Long.valueOf(-longExtra)) == null) {
                final byte b2 = 1;
                Utilities.e.c(new Runnable(this) { // from class: tzc
                    public final /* synthetic */ WearReplyReceiver b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (b2) {
                            case 0:
                                int i = WearReplyReceiver.a;
                                k5 k5Var = a2;
                                nh7 a0 = nh7.a0(k5Var.a);
                                long j = longExtra;
                                hm.c3(new lc7(this.b, k5Var, a0.j0(j), charSequence, j, longExtra2, intExtra, intArrayExtra));
                                break;
                            default:
                                int i2 = WearReplyReceiver.a;
                                k5 k5Var2 = a2;
                                nh7 a02 = nh7.a0(k5Var2.a);
                                long j2 = longExtra;
                                hm.c3(new lc7(this.b, k5Var2, a02.Q(-j2), charSequence, j2, longExtra2, intExtra, intArrayExtra));
                                break;
                        }
                    }
                });
                return;
            }
            a(a2, charSequence, longExtra, longExtra2, intExtra, intArrayExtra);
        }
    }
}
