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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lh1 implements View.OnClickListener {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ o61 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ TLRPC.User d;
    public final /* synthetic */ int e;
    public final /* synthetic */ vy0 f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ yxb n;
    public final /* synthetic */ Object r;
    public final /* synthetic */ Object s;
    public final /* synthetic */ Object w;

    public /* synthetic */ lh1(o61 o61Var, ttb ttbVar, lj7 lj7Var, long j, TLRPC.User user, String[] strArr, int i, vy0 vy0Var, boolean z, yxb yxbVar) {
        this.b = o61Var;
        this.r = ttbVar;
        this.s = lj7Var;
        this.c = j;
        this.d = user;
        this.w = strArr;
        this.e = i;
        this.f = vy0Var;
        this.h = z;
        this.n = yxbVar;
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
                final o61 o61Var = this.b;
                if (!o61Var.R) {
                    o61Var.setLoading(true);
                    final long j = jArr[0];
                    TL_payments.connectStarRefBot connectstarrefbot = new TL_payments.connectStarRefBot();
                    final int i = this.e;
                    connectstarrefbot.bot = lj7.s1(i).o1(starrefprogram.bot_id);
                    connectstarrefbot.peer = lj7.s1(i).j1(j);
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
                    final vy0 vy0Var = this.f;
                    final long j2 = this.c;
                    final boolean z = this.h;
                    final yxb yxbVar = this.n;
                    final TLRPC.User user = this.d;
                    connectionsManager.sendRequest(connectstarrefbot, new RequestDelegate() { // from class: mh1
                        @Override // org.telegram.tgnet.RequestDelegate
                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                            bm.f3(new qh1(o61.this, tLObject, i, j, vy0Var, starrefprogram, j2, z, context, yxbVar, user, tL_error));
                        }
                    });
                    break;
                }
                break;
            default:
                ttb ttbVar = (ttb) obj3;
                tq8 tq8Var = ttbVar.f;
                final lj7 lj7Var = (lj7) obj2;
                String[] strArr = (String[]) obj;
                final o61 o61Var2 = this.b;
                if (!o61Var2.R) {
                    EditTextBoldCursor textView = tq8Var.getTextView();
                    if (textView.getText().toString().trim().length() > 16) {
                        float f = -ttbVar.y;
                        ttbVar.y = f;
                        bm.D3(f, textView, null);
                        gy0.E.a();
                        break;
                    } else {
                        o61Var2.setLoading(true);
                        bm.w1(tq8Var);
                        final TLRPC.TL_messages_editChatParticipantRank tL_messages_editChatParticipantRank = new TLRPC.TL_messages_editChatParticipantRank();
                        final long j3 = this.c;
                        tL_messages_editChatParticipantRank.peer = lj7Var.j1(j3);
                        final TLRPC.User user2 = this.d;
                        tL_messages_editChatParticipantRank.participant = lj7.n1(user2);
                        tL_messages_editChatParticipantRank.rank = strArr[0];
                        ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(this.e);
                        tc tcVar = new tc((byte) 0);
                        final vy0 vy0Var2 = this.f;
                        final boolean z2 = this.h;
                        final yxb yxbVar2 = this.n;
                        connectionsManager2.sendRequestTyped(tL_messages_editChatParticipantRank, tcVar, new qmc() { // from class: mtb
                            @Override // qmc
                            public final void a(Object obj4, Object obj5) {
                                TLRPC.Updates updates = (TLRPC.Updates) obj4;
                                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj5;
                                vy0 vy0Var3 = vy0Var2;
                                if (updates == null) {
                                    if (tL_error != null) {
                                        ct8.v(vy0Var3.E, yxbVar2, tL_error, false);
                                        o61Var2.setLoading(false);
                                        return;
                                    }
                                    return;
                                }
                                long j4 = -j3;
                                long j5 = user2.id;
                                TLRPC.TL_messages_editChatParticipantRank tL_messages_editChatParticipantRank2 = tL_messages_editChatParticipantRank;
                                String str = tL_messages_editChatParticipantRank2.rank;
                                lj7 lj7Var2 = lj7.this;
                                lj7Var2.E5(j4, j5, str);
                                lj7Var2.Z3(updates, false);
                                vy0Var3.dismiss();
                                e S = LaunchActivity.S();
                                if (TextUtils.isEmpty(tL_messages_editChatParticipantRank2.rank) || S == null) {
                                    return;
                                }
                                e41 I = m41.b0(S).I(R.raw.contact_check, hi6.M0(z2 ? 2131743844 : 2131743843, null), tL_messages_editChatParticipantRank2.rank);
                                i31 i31Var = I.e;
                                if (i31Var.getLayoutParams() instanceof FrameLayout.LayoutParams) {
                                    ((FrameLayout.LayoutParams) i31Var.getLayoutParams()).width = -2;
                                    ((FrameLayout.LayoutParams) i31Var.getLayoutParams()).gravity |= 1;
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

    public /* synthetic */ lh1(o61 o61Var, long[] jArr, int i, TL_payments.starRefProgram starrefprogram, vy0 vy0Var, long j, boolean z, Context context, yxb yxbVar, TLRPC.User user) {
        this.b = o61Var;
        this.r = jArr;
        this.e = i;
        this.s = starrefprogram;
        this.f = vy0Var;
        this.c = j;
        this.h = z;
        this.w = context;
        this.n = yxbVar;
        this.d = user;
    }
}
