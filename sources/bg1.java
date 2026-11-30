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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bg1 implements View.OnClickListener {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ d51 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ TLRPC.User d;
    public final /* synthetic */ int e;
    public final /* synthetic */ nx0 f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ kqb n;
    public final /* synthetic */ Object r;
    public final /* synthetic */ Object s;
    public final /* synthetic */ Object w;

    public /* synthetic */ bg1(d51 d51Var, hmb hmbVar, ce7 ce7Var, long j, TLRPC.User user, String[] strArr, int i, nx0 nx0Var, boolean z, kqb kqbVar) {
        this.b = d51Var;
        this.r = hmbVar;
        this.s = ce7Var;
        this.c = j;
        this.d = user;
        this.w = strArr;
        this.e = i;
        this.f = nx0Var;
        this.h = z;
        this.n = kqbVar;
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
                final d51 d51Var = this.b;
                if (!d51Var.R) {
                    d51Var.setLoading(true);
                    final long j = jArr[0];
                    TL_payments.connectStarRefBot connectstarrefbot = new TL_payments.connectStarRefBot();
                    final int i = this.e;
                    connectstarrefbot.bot = ce7.s1(i).o1(starrefprogram.bot_id);
                    connectstarrefbot.peer = ce7.s1(i).j1(j);
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
                    final nx0 nx0Var = this.f;
                    final long j2 = this.c;
                    final boolean z = this.h;
                    final kqb kqbVar = this.n;
                    final TLRPC.User user = this.d;
                    connectionsManager.sendRequest(connectstarrefbot, new RequestDelegate() { // from class: cg1
                        @Override // org.telegram.tgnet.RequestDelegate
                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                            gl.d3(new gg1(d51.this, tLObject, i, j, nx0Var, starrefprogram, j2, z, context, kqbVar, user, tL_error));
                        }
                    });
                    break;
                }
                break;
            default:
                hmb hmbVar = (hmb) obj3;
                bk8 bk8Var = hmbVar.h;
                final ce7 ce7Var = (ce7) obj2;
                String[] strArr = (String[]) obj;
                final d51 d51Var2 = this.b;
                if (!d51Var2.R) {
                    EditTextBoldCursor textView = bk8Var.getTextView();
                    if (textView.getText().toString().trim().length() > 16) {
                        float f = -hmbVar.E;
                        hmbVar.E = f;
                        gl.B3(f, textView, null);
                        yw0.E.a();
                        break;
                    } else {
                        d51Var2.setLoading(true);
                        gl.u1(bk8Var);
                        final TLRPC.TL_messages_editChatParticipantRank tL_messages_editChatParticipantRank = new TLRPC.TL_messages_editChatParticipantRank();
                        final long j3 = this.c;
                        tL_messages_editChatParticipantRank.peer = ce7Var.j1(j3);
                        final TLRPC.User user2 = this.d;
                        tL_messages_editChatParticipantRank.participant = ce7.n1(user2);
                        tL_messages_editChatParticipantRank.rank = strArr[0];
                        ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(this.e);
                        hc hcVar = new hc((byte) 0);
                        final nx0 nx0Var2 = this.f;
                        final boolean z2 = this.h;
                        final kqb kqbVar2 = this.n;
                        connectionsManager2.sendRequestTyped(tL_messages_editChatParticipantRank, hcVar, new zec() { // from class: amb
                            @Override // zec
                            public final void a(Object obj4, Object obj5) {
                                TLRPC.Updates updates = (TLRPC.Updates) obj4;
                                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj5;
                                nx0 nx0Var3 = nx0Var2;
                                if (updates == null) {
                                    if (tL_error != null) {
                                        km8.u(nx0Var3.F, kqbVar2, tL_error, false);
                                        d51Var2.setLoading(false);
                                        return;
                                    }
                                    return;
                                }
                                long j4 = -j3;
                                long j5 = user2.id;
                                TLRPC.TL_messages_editChatParticipantRank tL_messages_editChatParticipantRank2 = tL_messages_editChatParticipantRank;
                                String str = tL_messages_editChatParticipantRank2.rank;
                                ce7 ce7Var2 = ce7.this;
                                ce7Var2.D5(j4, j5, str);
                                ce7Var2.Y3(updates, false);
                                nx0Var3.dismiss();
                                e S = LaunchActivity.S();
                                if (TextUtils.isEmpty(tL_messages_editChatParticipantRank2.rank) || S == null) {
                                    return;
                                }
                                w21 I = e31.b0(S).I(R.raw.contact_check, sc6.M0(z2 ? 2131743933 : 2131743932, null), tL_messages_editChatParticipantRank2.rank);
                                a21 a21Var = I.e;
                                if (a21Var.getLayoutParams() instanceof FrameLayout.LayoutParams) {
                                    ((FrameLayout.LayoutParams) a21Var.getLayoutParams()).width = -2;
                                    ((FrameLayout.LayoutParams) a21Var.getLayoutParams()).gravity |= 1;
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

    public /* synthetic */ bg1(d51 d51Var, long[] jArr, int i, TL_payments.starRefProgram starrefprogram, nx0 nx0Var, long j, boolean z, Context context, kqb kqbVar, TLRPC.User user) {
        this.b = d51Var;
        this.r = jArr;
        this.e = i;
        this.s = starrefprogram;
        this.f = nx0Var;
        this.c = j;
        this.h = z;
        this.w = context;
        this.n = kqbVar;
        this.d = user;
    }
}
