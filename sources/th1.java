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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class th1 implements View.OnClickListener {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ w61 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ k2d d;
    public final /* synthetic */ int e;
    public final /* synthetic */ dz0 f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ ule n;
    public final /* synthetic */ Object r;
    public final /* synthetic */ Object s;
    public final /* synthetic */ Object w;

    public /* synthetic */ th1(w61 w61Var, phe pheVar, mk7 mk7Var, long j, k2d k2dVar, String[] strArr, int i, dz0 dz0Var, boolean z, ule uleVar) {
        this.b = w61Var;
        this.r = pheVar;
        this.s = mk7Var;
        this.c = j;
        this.d = k2dVar;
        this.w = strArr;
        this.e = i;
        this.f = dz0Var;
        this.h = z;
        this.n = uleVar;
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
                final ctc ctcVar = (ctc) obj2;
                final Context context = (Context) obj;
                final w61 w61Var = this.b;
                if (!w61Var.U) {
                    w61Var.setLoading(true);
                    final long j = jArr[0];
                    v7e v7eVar = new v7e();
                    final int i = this.e;
                    v7eVar.bot = mk7.w1(i).s1(ctcVar.bot_id);
                    v7eVar.peer = mk7.w1(i).n1(j);
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
                    final dz0 dz0Var = this.f;
                    final long j2 = this.c;
                    final boolean z = this.h;
                    final ule uleVar = this.n;
                    final k2d k2dVar = this.d;
                    connectionsManager.sendRequest(v7eVar, new RequestDelegate() { // from class: nh1
                        @Override // org.telegram.tgnet.RequestDelegate
                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                            nm.h3(new ph1(w61.this, tLObject, i, j, dz0Var, ctcVar, j2, z, context, uleVar, k2dVar, tL_error));
                        }
                    });
                    break;
                }
                break;
            default:
                phe pheVar = (phe) obj3;
                ds8 ds8Var = pheVar.f;
                final mk7 mk7Var = (mk7) obj2;
                String[] strArr = (String[]) obj;
                final w61 w61Var2 = this.b;
                if (!w61Var2.U) {
                    EditTextBoldCursor textView = ds8Var.getTextView();
                    if (textView.getText().toString().trim().length() > 16) {
                        float f = -pheVar.y;
                        pheVar.y = f;
                        nm.F3(f, textView, null);
                        oy0.H.a();
                        break;
                    } else {
                        w61Var2.setLoading(true);
                        nm.x1(ds8Var);
                        final rzd rzdVar = new rzd();
                        final long j3 = this.c;
                        rzdVar.peer = mk7Var.n1(j3);
                        final k2d k2dVar2 = this.d;
                        rzdVar.participant = mk7.q1(k2dVar2);
                        rzdVar.rank = strArr[0];
                        ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(this.e);
                        lc lcVar = new lc((byte) 0);
                        final dz0 dz0Var2 = this.f;
                        final boolean z2 = this.h;
                        final ule uleVar2 = this.n;
                        connectionsManager2.sendRequestTyped(rzdVar, lcVar, new nbf() { // from class: mhe
                            @Override // nbf
                            public final void a(Object obj4, Object obj5) {
                                y1d y1dVar = (y1d) obj4;
                                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj5;
                                dz0 dz0Var3 = dz0Var2;
                                if (y1dVar == null) {
                                    if (tL_error != null) {
                                        nu8.v(dz0Var3.H, uleVar2, tL_error, false);
                                        w61Var2.setLoading(false);
                                        return;
                                    }
                                    return;
                                }
                                long j4 = -j3;
                                long j5 = k2dVar2.id;
                                rzd rzdVar2 = rzdVar;
                                String str = rzdVar2.rank;
                                mk7 mk7Var2 = mk7.this;
                                mk7Var2.I5(j4, j5, str);
                                mk7Var2.d4(y1dVar, false);
                                dz0Var3.dismiss();
                                e T = LaunchActivity.T();
                                if (TextUtils.isEmpty(rzdVar2.rank) || T == null) {
                                    return;
                                }
                                o41 I = v41.b0(T).I(R.raw.contact_check, fj6.M0(z2 ? 2131743703 : 2131743702, null), rzdVar2.rank);
                                t31 t31Var = I.e;
                                if (t31Var.getLayoutParams() instanceof FrameLayout.LayoutParams) {
                                    ((FrameLayout.LayoutParams) t31Var.getLayoutParams()).width = -2;
                                    ((FrameLayout.LayoutParams) t31Var.getLayoutParams()).gravity |= 1;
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

    public /* synthetic */ th1(w61 w61Var, long[] jArr, int i, ctc ctcVar, dz0 dz0Var, long j, boolean z, Context context, ule uleVar, k2d k2dVar) {
        this.b = w61Var;
        this.r = jArr;
        this.e = i;
        this.s = ctcVar;
        this.f = dz0Var;
        this.c = j;
        this.h = z;
        this.w = context;
        this.n = uleVar;
        this.d = k2dVar;
    }
}
