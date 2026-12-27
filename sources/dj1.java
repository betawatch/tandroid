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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dj1 implements View.OnClickListener {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ z71 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ TLRPC.User d;
    public final /* synthetic */ int e;
    public final /* synthetic */ d01 f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ krd n;
    public final /* synthetic */ Object r;
    public final /* synthetic */ Object s;
    public final /* synthetic */ Object w;

    public /* synthetic */ dj1(z71 z71Var, gnd gndVar, kq7 kq7Var, long j, TLRPC.User user, String[] strArr, int i, d01 d01Var, boolean z, krd krdVar) {
        this.b = z71Var;
        this.r = gndVar;
        this.s = kq7Var;
        this.c = j;
        this.d = user;
        this.w = strArr;
        this.e = i;
        this.f = d01Var;
        this.h = z;
        this.n = krdVar;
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
                final z71 z71Var = this.b;
                if (!z71Var.U) {
                    z71Var.setLoading(true);
                    final long j = jArr[0];
                    add addVar = new add();
                    final int i = this.e;
                    addVar.bot = kq7.w1(i).s1(starrefprogram.bot_id);
                    addVar.peer = kq7.w1(i).n1(j);
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
                    final d01 d01Var = this.f;
                    final long j2 = this.c;
                    final boolean z = this.h;
                    final krd krdVar = this.n;
                    final TLRPC.User user = this.d;
                    connectionsManager.sendRequest(addVar, new RequestDelegate() { // from class: xi1
                        @Override // org.telegram.tgnet.RequestDelegate
                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                            an.h3(new bj1(z71.this, tLObject, i, j, d01Var, starrefprogram, j2, z, context, krdVar, user, tL_error));
                        }
                    });
                    break;
                }
                break;
            default:
                gnd gndVar = (gnd) obj3;
                vy8 vy8Var = gndVar.f;
                final kq7 kq7Var = (kq7) obj2;
                String[] strArr = (String[]) obj;
                final z71 z71Var2 = this.b;
                if (!z71Var2.U) {
                    EditTextBoldCursor textView = vy8Var.getTextView();
                    if (textView.getText().toString().trim().length() > 16) {
                        float f = -gndVar.y;
                        gndVar.y = f;
                        an.F3(f, textView, null);
                        oz0.H.a();
                        break;
                    } else {
                        z71Var2.setLoading(true);
                        an.x1(vy8Var);
                        final u4d u4dVar = new u4d();
                        final long j3 = this.c;
                        u4dVar.peer = kq7Var.n1(j3);
                        final TLRPC.User user2 = this.d;
                        u4dVar.participant = kq7.r1(user2);
                        u4dVar.rank = strArr[0];
                        ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(this.e);
                        oc ocVar = new oc((byte) 0);
                        final d01 d01Var2 = this.f;
                        final boolean z2 = this.h;
                        final krd krdVar2 = this.n;
                        connectionsManager2.sendRequestTyped(u4dVar, ocVar, new jhe() { // from class: zmd
                            @Override // jhe
                            public final void a(Object obj4, Object obj5) {
                                TLRPC.Updates updates = (TLRPC.Updates) obj4;
                                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj5;
                                d01 d01Var3 = d01Var2;
                                if (updates == null) {
                                    if (tL_error != null) {
                                        g19.v(d01Var3.H, krdVar2, tL_error, false);
                                        z71Var2.setLoading(false);
                                        return;
                                    }
                                    return;
                                }
                                long j4 = -j3;
                                long j5 = user2.id;
                                u4d u4dVar2 = u4dVar;
                                String str = u4dVar2.rank;
                                kq7 kq7Var2 = kq7.this;
                                kq7Var2.K5(j4, j5, str);
                                kq7Var2.f4(updates, false);
                                d01Var3.dismiss();
                                e T = LaunchActivity.T();
                                if (TextUtils.isEmpty(u4dVar2.rank) || T == null) {
                                    return;
                                }
                                q51 I = x51.b0(T).I(R.raw.contact_check, qo6.M0(z2 ? 2131743737 : 2131743736, null), u4dVar2.rank);
                                u41 u41Var = I.e;
                                if (u41Var.getLayoutParams() instanceof FrameLayout.LayoutParams) {
                                    ((FrameLayout.LayoutParams) u41Var.getLayoutParams()).width = -2;
                                    ((FrameLayout.LayoutParams) u41Var.getLayoutParams()).gravity |= 1;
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

    public /* synthetic */ dj1(z71 z71Var, long[] jArr, int i, TL_payments.starRefProgram starrefprogram, d01 d01Var, long j, boolean z, Context context, krd krdVar, TLRPC.User user) {
        this.b = z71Var;
        this.r = jArr;
        this.e = i;
        this.s = starrefprogram;
        this.f = d01Var;
        this.c = j;
        this.h = z;
        this.w = context;
        this.n = krdVar;
        this.d = user;
    }
}
