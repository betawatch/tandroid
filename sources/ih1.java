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
import org.telegram.tlgen.TLMethod_messages_editChatParticipantRank;
import org.telegram.tlgen.TLMethod_payments_connectStarRefBot;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ih1 implements View.OnClickListener {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ l61 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ TLRPC.User d;
    public final /* synthetic */ int e;
    public final /* synthetic */ ry0 f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ k0c n;
    public final /* synthetic */ Object r;
    public final /* synthetic */ Object s;
    public final /* synthetic */ Object w;

    public /* synthetic */ ih1(l61 l61Var, gwb gwbVar, pk7 pk7Var, long j, TLRPC.User user, String[] strArr, int i, ry0 ry0Var, boolean z, k0c k0cVar) {
        this.b = l61Var;
        this.r = gwbVar;
        this.s = pk7Var;
        this.c = j;
        this.d = user;
        this.w = strArr;
        this.e = i;
        this.f = ry0Var;
        this.h = z;
        this.n = k0cVar;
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
                final l61 l61Var = this.b;
                if (!l61Var.R) {
                    l61Var.setLoading(true);
                    final long j = jArr[0];
                    TLMethod_payments_connectStarRefBot tLMethod_payments_connectStarRefBot = new TLMethod_payments_connectStarRefBot();
                    final int i = this.e;
                    tLMethod_payments_connectStarRefBot.bot = pk7.u1(i).q1(starrefprogram.bot_id);
                    tLMethod_payments_connectStarRefBot.peer = pk7.u1(i).l1(j);
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
                    final ry0 ry0Var = this.f;
                    final long j2 = this.c;
                    final boolean z = this.h;
                    final k0c k0cVar = this.n;
                    final TLRPC.User user = this.d;
                    connectionsManager.sendRequest(tLMethod_payments_connectStarRefBot, new RequestDelegate() { // from class: jh1
                        @Override // org.telegram.tgnet.RequestDelegate
                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                            bm.g3(new nh1(l61.this, tLObject, i, j, ry0Var, starrefprogram, j2, z, context, k0cVar, user, tL_error));
                        }
                    });
                    break;
                }
                break;
            default:
                gwb gwbVar = (gwb) obj3;
                ms8 ms8Var = gwbVar.f;
                final pk7 pk7Var = (pk7) obj2;
                String[] strArr = (String[]) obj;
                final l61 l61Var2 = this.b;
                if (!l61Var2.R) {
                    EditTextBoldCursor textView = ms8Var.getTextView();
                    if (textView.getText().toString().trim().length() > 16) {
                        float f = -gwbVar.y;
                        gwbVar.y = f;
                        bm.E3(f, textView, null);
                        cy0.E.a();
                        break;
                    } else {
                        l61Var2.setLoading(true);
                        bm.x1(ms8Var);
                        final TLMethod_messages_editChatParticipantRank tLMethod_messages_editChatParticipantRank = new TLMethod_messages_editChatParticipantRank();
                        final long j3 = this.c;
                        tLMethod_messages_editChatParticipantRank.peer = pk7Var.l1(j3);
                        final TLRPC.User user2 = this.d;
                        tLMethod_messages_editChatParticipantRank.participant = pk7.p1(user2);
                        tLMethod_messages_editChatParticipantRank.rank = strArr[0];
                        ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(this.e);
                        tc tcVar = new tc((byte) 0);
                        final ry0 ry0Var2 = this.f;
                        final boolean z2 = this.h;
                        final k0c k0cVar2 = this.n;
                        connectionsManager2.sendRequestTyped(tLMethod_messages_editChatParticipantRank, tcVar, new vpc() { // from class: yvb
                            @Override // vpc
                            public final void a(Object obj4, Object obj5) {
                                TLRPC.Updates updates = (TLRPC.Updates) obj4;
                                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj5;
                                ry0 ry0Var3 = ry0Var2;
                                if (updates == null) {
                                    if (tL_error != null) {
                                        vu8.v(ry0Var3.E, k0cVar2, tL_error, false);
                                        l61Var2.setLoading(false);
                                        return;
                                    }
                                    return;
                                }
                                long j4 = -j3;
                                long j5 = user2.id;
                                TLMethod_messages_editChatParticipantRank tLMethod_messages_editChatParticipantRank2 = tLMethod_messages_editChatParticipantRank;
                                String str = tLMethod_messages_editChatParticipantRank2.rank;
                                pk7 pk7Var2 = pk7.this;
                                pk7Var2.G5(j4, j5, str);
                                pk7Var2.b4(updates, false);
                                ry0Var3.dismiss();
                                e T = LaunchActivity.T();
                                if (TextUtils.isEmpty(tLMethod_messages_editChatParticipantRank2.rank) || T == null) {
                                    return;
                                }
                                b41 I = j41.b0(T).I(R.raw.contact_check, wi6.M0(z2 ? 2131743765 : 2131743764, null), tLMethod_messages_editChatParticipantRank2.rank);
                                f31 f31Var = I.e;
                                if (f31Var.getLayoutParams() instanceof FrameLayout.LayoutParams) {
                                    ((FrameLayout.LayoutParams) f31Var.getLayoutParams()).width = -2;
                                    ((FrameLayout.LayoutParams) f31Var.getLayoutParams()).gravity |= 1;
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

    public /* synthetic */ ih1(l61 l61Var, long[] jArr, int i, TL_payments.starRefProgram starrefprogram, ry0 ry0Var, long j, boolean z, Context context, k0c k0cVar, TLRPC.User user) {
        this.b = l61Var;
        this.r = jArr;
        this.e = i;
        this.s = starrefprogram;
        this.f = ry0Var;
        this.c = j;
        this.h = z;
        this.w = context;
        this.n = k0cVar;
        this.d = user;
    }
}
