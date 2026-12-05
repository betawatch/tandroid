// default package

import android.content.Context;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class aqa {
    public final int a;
    public final int b;
    public final zpa c;
    public final ypa d;
    public final /* synthetic */ bqa e;

    public aqa(bqa bqaVar, Context context, int i) {
        this.e = bqaVar;
        this.b = i;
        int i2 = bqaVar.q2;
        bqaVar.q2 = i2 + 1;
        this.a = (i2 & 65535) | 65536;
        this.c = new zpa(this, context, i);
        this.d = new ypa(bqaVar, context, i, false);
    }
}
