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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bh1 implements View.OnClickListener {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ b61 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ TLRPC.User d;
    public final /* synthetic */ int e;
    public final /* synthetic */ ly0 f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ stb n;
    public final /* synthetic */ Object r;
    public final /* synthetic */ Object s;
    public final /* synthetic */ Object w;

    public /* synthetic */ bh1(b61 b61Var, ppb ppbVar, ah7 ah7Var, long j, TLRPC.User user, String[] strArr, int i, ly0 ly0Var, boolean z, stb stbVar) {
        this.b = b61Var;
        this.r = ppbVar;
        this.s = ah7Var;
        this.c = j;
        this.d = user;
        this.w = strArr;
        this.e = i;
        this.f = ly0Var;
        this.h = z;
        this.n = stbVar;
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
                final b61 b61Var = this.b;
                if (!b61Var.R) {
                    b61Var.setLoading(true);
                    final long j = jArr[0];
                    TL_payments.connectStarRefBot connectstarrefbot = new TL_payments.connectStarRefBot();
                    final int i = this.e;
                    connectstarrefbot.bot = ah7.s1(i).o1(starrefprogram.bot_id);
                    connectstarrefbot.peer = ah7.s1(i).j1(j);
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
                    final ly0 ly0Var = this.f;
                    final long j2 = this.c;
                    final boolean z = this.h;
                    final stb stbVar = this.n;
                    final TLRPC.User user = this.d;
                    connectionsManager.sendRequest(connectstarrefbot, new RequestDelegate() { // from class: ch1
                        @Override // org.telegram.tgnet.RequestDelegate
                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                            pl.e3(new gh1(b61.this, tLObject, i, j, ly0Var, starrefprogram, j2, z, context, stbVar, user, tL_error));
                        }
                    });
                    break;
                }
                break;
            default:
                ppb ppbVar = (ppb) obj3;
                fn8 fn8Var = ppbVar.h;
                final ah7 ah7Var = (ah7) obj2;
                String[] strArr = (String[]) obj;
                final b61 b61Var2 = this.b;
                if (!b61Var2.R) {
                    EditTextBoldCursor textView = fn8Var.getTextView();
                    if (textView.getText().toString().trim().length() > 16) {
                        float f = -ppbVar.E;
                        ppbVar.E = f;
                        pl.C3(f, textView, null);
                        wx0.E.a();
                        break;
                    } else {
                        b61Var2.setLoading(true);
                        pl.v1(fn8Var);
                        final TLRPC.TL_messages_editChatParticipantRank tL_messages_editChatParticipantRank = new TLRPC.TL_messages_editChatParticipantRank();
                        final long j3 = this.c;
                        tL_messages_editChatParticipantRank.peer = ah7Var.j1(j3);
                        final TLRPC.User user2 = this.d;
                        tL_messages_editChatParticipantRank.participant = ah7.n1(user2);
                        tL_messages_editChatParticipantRank.rank = strArr[0];
                        ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(this.e);
                        qc qcVar = new qc((byte) 0);
                        final ly0 ly0Var2 = this.f;
                        final boolean z2 = this.h;
                        final stb stbVar2 = this.n;
                        connectionsManager2.sendRequestTyped(tL_messages_editChatParticipantRank, qcVar, new jic() { // from class: hpb
                            @Override // jic
                            public final void a(Object obj4, Object obj5) {
                                TLRPC.Updates updates = (TLRPC.Updates) obj4;
                                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj5;
                                ly0 ly0Var3 = ly0Var2;
                                if (updates == null) {
                                    if (tL_error != null) {
                                        op8.u(ly0Var3.E, stbVar2, tL_error, false);
                                        b61Var2.setLoading(false);
                                        return;
                                    }
                                    return;
                                }
                                long j4 = -j3;
                                long j5 = user2.id;
                                TLRPC.TL_messages_editChatParticipantRank tL_messages_editChatParticipantRank2 = tL_messages_editChatParticipantRank;
                                String str = tL_messages_editChatParticipantRank2.rank;
                                ah7 ah7Var2 = ah7.this;
                                ah7Var2.E5(j4, j5, str);
                                ah7Var2.Z3(updates, false);
                                ly0Var3.dismiss();
                                e S = LaunchActivity.S();
                                if (TextUtils.isEmpty(tL_messages_editChatParticipantRank2.rank) || S == null) {
                                    return;
                                }
                                u31 I = c41.b0(S).I(R.raw.contact_check, qf6.M0(z2 ? 2131743925 : 2131743924, null), tL_messages_editChatParticipantRank2.rank);
                                y21 y21Var = I.e;
                                if (y21Var.getLayoutParams() instanceof FrameLayout.LayoutParams) {
                                    ((FrameLayout.LayoutParams) y21Var.getLayoutParams()).width = -2;
                                    ((FrameLayout.LayoutParams) y21Var.getLayoutParams()).gravity |= 1;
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

    public /* synthetic */ bh1(b61 b61Var, long[] jArr, int i, TL_payments.starRefProgram starrefprogram, ly0 ly0Var, long j, boolean z, Context context, stb stbVar, TLRPC.User user) {
        this.b = b61Var;
        this.r = jArr;
        this.e = i;
        this.s = starrefprogram;
        this.f = ly0Var;
        this.c = j;
        this.h = z;
        this.w = context;
        this.n = stbVar;
        this.d = user;
    }
}
