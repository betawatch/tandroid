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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class gh1 implements View.OnClickListener {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ g61 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ TLRPC.User d;
    public final /* synthetic */ int e;
    public final /* synthetic */ qy0 f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ nvb n;
    public final /* synthetic */ Object r;
    public final /* synthetic */ Object s;
    public final /* synthetic */ Object w;

    public /* synthetic */ gh1(g61 g61Var, jrb jrbVar, qh7 qh7Var, long j, TLRPC.User user, String[] strArr, int i, qy0 qy0Var, boolean z, nvb nvbVar) {
        this.b = g61Var;
        this.r = jrbVar;
        this.s = qh7Var;
        this.c = j;
        this.d = user;
        this.w = strArr;
        this.e = i;
        this.f = qy0Var;
        this.h = z;
        this.n = nvbVar;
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
                final g61 g61Var = this.b;
                if (!g61Var.R) {
                    g61Var.setLoading(true);
                    final long j = jArr[0];
                    TL_payments.connectStarRefBot connectstarrefbot = new TL_payments.connectStarRefBot();
                    final int i = this.e;
                    connectstarrefbot.bot = qh7.s1(i).o1(starrefprogram.bot_id);
                    connectstarrefbot.peer = qh7.s1(i).j1(j);
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
                    final qy0 qy0Var = this.f;
                    final long j2 = this.c;
                    final boolean z = this.h;
                    final nvb nvbVar = this.n;
                    final TLRPC.User user = this.d;
                    connectionsManager.sendRequest(connectstarrefbot, new RequestDelegate() { // from class: hh1
                        @Override // org.telegram.tgnet.RequestDelegate
                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                            ul.e3(new lh1(g61.this, tLObject, i, j, qy0Var, starrefprogram, j2, z, context, nvbVar, user, tL_error));
                        }
                    });
                    break;
                }
                break;
            default:
                jrb jrbVar = (jrb) obj3;
                to8 to8Var = jrbVar.f;
                final qh7 qh7Var = (qh7) obj2;
                String[] strArr = (String[]) obj;
                final g61 g61Var2 = this.b;
                if (!g61Var2.R) {
                    EditTextBoldCursor textView = to8Var.getTextView();
                    if (textView.getText().toString().trim().length() > 16) {
                        float f = -jrbVar.y;
                        jrbVar.y = f;
                        ul.C3(f, textView, null);
                        by0.E.a();
                        break;
                    } else {
                        g61Var2.setLoading(true);
                        ul.v1(to8Var);
                        final TLRPC.TL_messages_editChatParticipantRank tL_messages_editChatParticipantRank = new TLRPC.TL_messages_editChatParticipantRank();
                        final long j3 = this.c;
                        tL_messages_editChatParticipantRank.peer = qh7Var.j1(j3);
                        final TLRPC.User user2 = this.d;
                        tL_messages_editChatParticipantRank.participant = qh7.n1(user2);
                        tL_messages_editChatParticipantRank.rank = strArr[0];
                        ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(this.e);
                        sc scVar = new sc((byte) 0);
                        final qy0 qy0Var2 = this.f;
                        final boolean z2 = this.h;
                        final nvb nvbVar2 = this.n;
                        connectionsManager2.sendRequestTyped(tL_messages_editChatParticipantRank, scVar, new fkc() { // from class: crb
                            @Override // fkc
                            public final void a(Object obj4, Object obj5) {
                                TLRPC.Updates updates = (TLRPC.Updates) obj4;
                                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj5;
                                qy0 qy0Var3 = qy0Var2;
                                if (updates == null) {
                                    if (tL_error != null) {
                                        er8.u(qy0Var3.E, nvbVar2, tL_error, false);
                                        g61Var2.setLoading(false);
                                        return;
                                    }
                                    return;
                                }
                                long j4 = -j3;
                                long j5 = user2.id;
                                TLRPC.TL_messages_editChatParticipantRank tL_messages_editChatParticipantRank2 = tL_messages_editChatParticipantRank;
                                String str = tL_messages_editChatParticipantRank2.rank;
                                qh7 qh7Var2 = qh7.this;
                                qh7Var2.E5(j4, j5, str);
                                qh7Var2.Z3(updates, false);
                                qy0Var3.dismiss();
                                e S = LaunchActivity.S();
                                if (TextUtils.isEmpty(tL_messages_editChatParticipantRank2.rank) || S == null) {
                                    return;
                                }
                                z31 I = h41.b0(S).I(R.raw.contact_check, fg6.M0(z2 ? 2131743883 : 2131743882, null), tL_messages_editChatParticipantRank2.rank);
                                d31 d31Var = I.e;
                                if (d31Var.getLayoutParams() instanceof FrameLayout.LayoutParams) {
                                    ((FrameLayout.LayoutParams) d31Var.getLayoutParams()).width = -2;
                                    ((FrameLayout.LayoutParams) d31Var.getLayoutParams()).gravity |= 1;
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

    public /* synthetic */ gh1(g61 g61Var, long[] jArr, int i, TL_payments.starRefProgram starrefprogram, qy0 qy0Var, long j, boolean z, Context context, nvb nvbVar, TLRPC.User user) {
        this.b = g61Var;
        this.r = jArr;
        this.e = i;
        this.s = starrefprogram;
        this.f = qy0Var;
        this.c = j;
        this.h = z;
        this.w = context;
        this.n = nvbVar;
        this.d = user;
    }
}
