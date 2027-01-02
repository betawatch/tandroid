package org.telegram.messenger;

import android.app.RemoteInput;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.WearReplyReceiver;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class WearReplyReceiver extends BroadcastReceiver {
    public static final /* synthetic */ int a = 0;

    public static void a(l5 l5Var, CharSequence charSequence, long j, long j2, int i, int[] iArr) {
        n57 n57Var;
        int i2 = l5Var.a;
        n57 n57Var2 = null;
        if (i != 0) {
            lgc lgcVar = new lgc();
            lgcVar.message = "";
            lgcVar.id = i;
            lgcVar.peer_id = rd7.w1(i2).C1(j);
            n57Var = new n57(i2, lgcVar, false, false);
        } else {
            n57Var = null;
        }
        if (j2 != 0) {
            lgc lgcVar2 = new lgc();
            lgcVar2.message = "";
            lgcVar2.id = (int) j2;
            lgcVar2.peer_id = rd7.w1(i2).C1(j);
            qcc qccVar = new qcc();
            lgcVar2.action = qccVar;
            qccVar.title = "";
            n57Var2 = new n57(i2, lgcVar2, false, false);
        }
        u6a.B(i2).q0(s6a.f(charSequence.toString(), j, n57Var, n57Var2, null, true, null, null, null, true, 0, 0, null, false));
        if (iArr != null && iArr.length > 0) {
            ArrayList arrayList = new ArrayList(iArr.length);
            int length = iArr.length;
            int i3 = 0;
            while (i3 < length) {
                i3 = tm6.i(iArr[i3], i3, 1, arrayList);
            }
            hg7 c0 = hg7.c0(i2);
            if (!arrayList.isEmpty()) {
                c0.a.b(new of7(c0, arrayList, j, (byte) 0));
            }
        }
        if (j2 == 0) {
            rd7.w1(i2).u3(j, i, i, 0, false, j2, 0, true, 0);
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
            if (longExtra == 0 || intExtra == 0 || !yhf.q(intExtra2)) {
                return;
            }
            final l5 a2 = l5.a(intExtra2);
            if (pth.D(longExtra)) {
                if (rd7.w1(a2.a).b2(Long.valueOf(longExtra)) == null) {
                    final byte b = 0;
                    Utilities.e.b(new Runnable(this) { // from class: p5g
                        public final /* synthetic */ WearReplyReceiver b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            switch (b) {
                                case 0:
                                    int i = WearReplyReceiver.a;
                                    l5 l5Var = a2;
                                    hg7 c0 = hg7.c0(l5Var.a);
                                    long j = longExtra;
                                    pm.h3(new cb7(this.b, l5Var, c0.l0(j), charSequence, j, longExtra2, intExtra, intArrayExtra));
                                    break;
                                default:
                                    int i2 = WearReplyReceiver.a;
                                    l5 l5Var2 = a2;
                                    hg7 c02 = hg7.c0(l5Var2.a);
                                    long j2 = longExtra;
                                    pm.h3(new cb7(this.b, l5Var2, c02.S(-j2), charSequence, j2, longExtra2, intExtra, intArrayExtra));
                                    break;
                            }
                        }
                    });
                    return;
                }
            } else if (pth.y(longExtra) && rd7.w1(a2.a).O0(Long.valueOf(-longExtra)) == null) {
                final byte b2 = 1;
                Utilities.e.b(new Runnable(this) { // from class: p5g
                    public final /* synthetic */ WearReplyReceiver b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (b2) {
                            case 0:
                                int i = WearReplyReceiver.a;
                                l5 l5Var = a2;
                                hg7 c0 = hg7.c0(l5Var.a);
                                long j = longExtra;
                                pm.h3(new cb7(this.b, l5Var, c0.l0(j), charSequence, j, longExtra2, intExtra, intArrayExtra));
                                break;
                            default:
                                int i2 = WearReplyReceiver.a;
                                l5 l5Var2 = a2;
                                hg7 c02 = hg7.c0(l5Var2.a);
                                long j2 = longExtra;
                                pm.h3(new cb7(this.b, l5Var2, c02.S(-j2), charSequence, j2, longExtra2, intExtra, intArrayExtra));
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
