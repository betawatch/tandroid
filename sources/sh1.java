// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sh1 implements View.OnClickListener {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ v61 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ qzc d;
    public final /* synthetic */ int e;
    public final /* synthetic */ dz0 f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ wie n;
    public final /* synthetic */ Object r;
    public final /* synthetic */ Object s;
    public final /* synthetic */ Object w;

    public /* synthetic */ sh1(v61 v61Var, tee teeVar, gj7 gj7Var, long j, qzc qzcVar, String[] strArr, int i, dz0 dz0Var, boolean z, wie wieVar) {
        this.b = v61Var;
        this.r = teeVar;
        this.s = gj7Var;
        this.c = j;
        this.d = qzcVar;
        this.w = strArr;
        this.e = i;
        this.f = dz0Var;
        this.h = z;
        this.n = wieVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Object obj = this.w;
        Object obj2 = this.s;
        Object obj3 = this.r;
        switch (b) {
            case 0:
                long[] jArr = (long[]) obj3;
                final kqc kqcVar = (kqc) obj2;
                final Context context = (Context) obj;
                final v61 v61Var = this.b;
                if (!v61Var.U) {
                    v61Var.setLoading(true);
                    final long j = jArr[0];
                    y4e y4eVar = new y4e();
                    final int i = this.e;
                    y4eVar.bot = gj7.w1(i).s1(kqcVar.bot_id);
                    y4eVar.peer = gj7.w1(i).n1(j);
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
                    final dz0 dz0Var = this.f;
                    final long j2 = this.c;
                    final boolean z = this.h;
                    final wie wieVar = this.n;
                    final qzc qzcVar = this.d;
                    connectionsManager.sendRequest(y4eVar, new RequestDelegate() { // from class: mh1
                        @Override // org.telegram.tgnet.RequestDelegate
                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                            nm.h3(new oh1(v61.this, tLObject, i, j, dz0Var, kqcVar, j2, z, context, wieVar, qzcVar, tL_error));
                        }
                    });
                    break;
                }
                break;
            default:
                tee teeVar = (tee) obj3;
                lq8 lq8Var = teeVar.f;
                final gj7 gj7Var = (gj7) obj2;
                String[] strArr = (String[]) obj;
                final v61 v61Var2 = this.b;
                if (!v61Var2.U) {
                    EditTextBoldCursor textView = lq8Var.getTextView();
                    if (textView.getText().toString().trim().length() > 16) {
                        float f = -teeVar.y;
                        teeVar.y = f;
                        nm.F3(f, textView, null);
                        oy0.H.a();
                        break;
                    } else {
                        v61Var2.setLoading(true);
                        nm.x1(lq8Var);
                        final wwd wwdVar = new wwd();
                        final long j3 = this.c;
                        wwdVar.peer = gj7Var.n1(j3);
                        final qzc qzcVar2 = this.d;
                        wwdVar.participant = gj7.q1(qzcVar2);
                        wwdVar.rank = strArr[0];
                        ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(this.e);
                        lc lcVar = new lc((byte) 0);
                        final dz0 dz0Var2 = this.f;
                        final boolean z2 = this.h;
                        final wie wieVar2 = this.n;
                        connectionsManager2.sendRequestTyped(wwdVar, lcVar, new w7f() { // from class: qee
                            @Override // w7f
                            public final void a(Object obj4, Object obj5) {
                                ezc ezcVar = (ezc) obj4;
                                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj5;
                                dz0 dz0Var3 = dz0Var2;
                                if (ezcVar == null) {
                                    if (tL_error != null) {
                                        vs8.v(dz0Var3.H, wieVar2, tL_error, false);
                                        v61Var2.setLoading(false);
                                        return;
                                    }
                                    return;
                                }
                                long j4 = -j3;
                                long j5 = qzcVar2.id;
                                wwd wwdVar2 = wwdVar;
                                String str = wwdVar2.rank;
                                gj7 gj7Var2 = gj7.this;
                                gj7Var2.K5(j4, j5, str);
                                gj7Var2.f4(ezcVar, false);
                                dz0Var3.dismiss();
                                e T = LaunchActivity.T();
                                if (TextUtils.isEmpty(wwdVar2.rank) || T == null) {
                                    return;
                                }
                                n41 I = u41.b0(T).I(R.raw.contact_check, ki6.M0(z2 ? 2131743737 : 2131743736, null), wwdVar2.rank);
                                s31 s31Var = I.e;
                                if (s31Var.getLayoutParams() instanceof FrameLayout.LayoutParams) {
                                    ((FrameLayout.LayoutParams) s31Var.getLayoutParams()).width = -2;
                                    ((FrameLayout.LayoutParams) s31Var.getLayoutParams()).gravity |= 1;
                                }
                                I.j();
                            }
                        });
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ sh1(v61 v61Var, long[] jArr, int i, kqc kqcVar, dz0 dz0Var, long j, boolean z, Context context, wie wieVar, qzc qzcVar) {
        this.b = v61Var;
        this.r = jArr;
        this.e = i;
        this.s = kqcVar;
        this.f = dz0Var;
        this.c = j;
        this.h = z;
        this.w = context;
        this.n = wieVar;
        this.d = qzcVar;
    }
}
