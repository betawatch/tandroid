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
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cj1 implements View.OnClickListener {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ y71 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ TLRPC.User d;
    public final /* synthetic */ int e;
    public final /* synthetic */ d01 f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ bqd n;
    public final /* synthetic */ Object r;
    public final /* synthetic */ Object s;
    public final /* synthetic */ Object w;

    public /* synthetic */ cj1(y71 y71Var, xld xldVar, wp7 wp7Var, long j, TLRPC.User user, String[] strArr, int i, d01 d01Var, boolean z, bqd bqdVar) {
        this.b = y71Var;
        this.r = xldVar;
        this.s = wp7Var;
        this.c = j;
        this.d = user;
        this.w = strArr;
        this.e = i;
        this.f = d01Var;
        this.h = z;
        this.n = bqdVar;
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
                final TL_payments.starRefProgram starrefprogram = (TL_payments.starRefProgram) obj2;
                final Context context = (Context) obj;
                final y71 y71Var = this.b;
                if (!y71Var.U) {
                    y71Var.setLoading(true);
                    final long j = jArr[0];
                    qbd qbdVar = new qbd();
                    final int i = this.e;
                    qbdVar.bot = wp7.w1(i).s1(starrefprogram.bot_id);
                    qbdVar.peer = wp7.w1(i).n1(j);
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
                    final d01 d01Var = this.f;
                    final long j2 = this.c;
                    final boolean z = this.h;
                    final bqd bqdVar = this.n;
                    final TLRPC.User user = this.d;
                    connectionsManager.sendRequest(qbdVar, new RequestDelegate() { // from class: wi1
                        @Override // org.telegram.tgnet.RequestDelegate
                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                            an.h3(new aj1(y71.this, tLObject, i, j, d01Var, starrefprogram, j2, z, context, bqdVar, user, tL_error));
                        }
                    });
                    break;
                }
                break;
            default:
                xld xldVar = (xld) obj3;
                vx8 vx8Var = xldVar.f;
                final wp7 wp7Var = (wp7) obj2;
                String[] strArr = (String[]) obj;
                final y71 y71Var2 = this.b;
                if (!y71Var2.U) {
                    EditTextBoldCursor textView = vx8Var.getTextView();
                    if (textView.getText().toString().trim().length() > 16) {
                        float f = -xldVar.y;
                        xldVar.y = f;
                        an.F3(f, textView, null);
                        oz0.H.a();
                        break;
                    } else {
                        y71Var2.setLoading(true);
                        an.x1(vx8Var);
                        final m3d m3dVar = new m3d();
                        final long j3 = this.c;
                        m3dVar.peer = wp7Var.n1(j3);
                        final TLRPC.User user2 = this.d;
                        m3dVar.participant = wp7.r1(user2);
                        m3dVar.rank = strArr[0];
                        ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(this.e);
                        oc ocVar = new oc((byte) 0);
                        final d01 d01Var2 = this.f;
                        final boolean z2 = this.h;
                        final bqd bqdVar2 = this.n;
                        connectionsManager2.sendRequestTyped(m3dVar, ocVar, new xfe() { // from class: qld
                            @Override // xfe
                            public final void a(Object obj4, Object obj5) {
                                TLRPC.Updates updates = (TLRPC.Updates) obj4;
                                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj5;
                                d01 d01Var3 = d01Var2;
                                if (updates == null) {
                                    if (tL_error != null) {
                                        g09.v(d01Var3.H, bqdVar2, tL_error, false);
                                        y71Var2.setLoading(false);
                                        return;
                                    }
                                    return;
                                }
                                long j4 = -j3;
                                long j5 = user2.id;
                                m3d m3dVar2 = m3dVar;
                                String str = m3dVar2.rank;
                                wp7 wp7Var2 = wp7.this;
                                wp7Var2.K5(j4, j5, str);
                                wp7Var2.f4(updates, false);
                                d01Var3.dismiss();
                                e T = LaunchActivity.T();
                                if (TextUtils.isEmpty(m3dVar2.rank) || T == null) {
                                    return;
                                }
                                p51 I = w51.b0(T).I(R.raw.contact_check, oo6.M0(z2 ? 2131743737 : 2131743736, null), m3dVar2.rank);
                                t41 t41Var = I.e;
                                if (t41Var.getLayoutParams() instanceof FrameLayout.LayoutParams) {
                                    ((FrameLayout.LayoutParams) t41Var.getLayoutParams()).width = -2;
                                    ((FrameLayout.LayoutParams) t41Var.getLayoutParams()).gravity |= 1;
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

    public /* synthetic */ cj1(y71 y71Var, long[] jArr, int i, TL_payments.starRefProgram starrefprogram, d01 d01Var, long j, boolean z, Context context, bqd bqdVar, TLRPC.User user) {
        this.b = y71Var;
        this.r = jArr;
        this.e = i;
        this.s = starrefprogram;
        this.f = d01Var;
        this.c = j;
        this.h = z;
        this.w = context;
        this.n = bqdVar;
        this.d = user;
    }
}
