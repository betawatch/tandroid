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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ah1 implements View.OnClickListener {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ a61 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ TLRPC.User d;
    public final /* synthetic */ int e;
    public final /* synthetic */ ky0 f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ stb n;
    public final /* synthetic */ Object r;
    public final /* synthetic */ Object s;
    public final /* synthetic */ Object w;

    public /* synthetic */ ah1(a61 a61Var, ppb ppbVar, zg7 zg7Var, long j, TLRPC.User user, String[] strArr, int i, ky0 ky0Var, boolean z, stb stbVar) {
        this.b = a61Var;
        this.r = ppbVar;
        this.s = zg7Var;
        this.c = j;
        this.d = user;
        this.w = strArr;
        this.e = i;
        this.f = ky0Var;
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
                final a61 a61Var = this.b;
                if (!a61Var.R) {
                    a61Var.setLoading(true);
                    final long j = jArr[0];
                    TL_payments.connectStarRefBot connectstarrefbot = new TL_payments.connectStarRefBot();
                    final int i = this.e;
                    connectstarrefbot.bot = zg7.s1(i).o1(starrefprogram.bot_id);
                    connectstarrefbot.peer = zg7.s1(i).j1(j);
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
                    final ky0 ky0Var = this.f;
                    final long j2 = this.c;
                    final boolean z = this.h;
                    final stb stbVar = this.n;
                    final TLRPC.User user = this.d;
                    connectionsManager.sendRequest(connectstarrefbot, new RequestDelegate() { // from class: bh1
                        @Override // org.telegram.tgnet.RequestDelegate
                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                            ol.d3(new fh1(a61.this, tLObject, i, j, ky0Var, starrefprogram, j2, z, context, stbVar, user, tL_error));
                        }
                    });
                    break;
                }
                break;
            default:
                ppb ppbVar = (ppb) obj3;
                fn8 fn8Var = ppbVar.h;
                final zg7 zg7Var = (zg7) obj2;
                String[] strArr = (String[]) obj;
                final a61 a61Var2 = this.b;
                if (!a61Var2.R) {
                    EditTextBoldCursor textView = fn8Var.getTextView();
                    if (textView.getText().toString().trim().length() > 16) {
                        float f = -ppbVar.E;
                        ppbVar.E = f;
                        ol.B3(f, textView, null);
                        vx0.E.a();
                        break;
                    } else {
                        a61Var2.setLoading(true);
                        ol.u1(fn8Var);
                        final TLRPC.TL_messages_editChatParticipantRank tL_messages_editChatParticipantRank = new TLRPC.TL_messages_editChatParticipantRank();
                        final long j3 = this.c;
                        tL_messages_editChatParticipantRank.peer = zg7Var.j1(j3);
                        final TLRPC.User user2 = this.d;
                        tL_messages_editChatParticipantRank.participant = zg7.n1(user2);
                        tL_messages_editChatParticipantRank.rank = strArr[0];
                        ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(this.e);
                        pc pcVar = new pc((byte) 0);
                        final ky0 ky0Var2 = this.f;
                        final boolean z2 = this.h;
                        final stb stbVar2 = this.n;
                        connectionsManager2.sendRequestTyped(tL_messages_editChatParticipantRank, pcVar, new jic() { // from class: hpb
                            @Override // jic
                            public final void a(Object obj4, Object obj5) {
                                TLRPC.Updates updates = (TLRPC.Updates) obj4;
                                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj5;
                                ky0 ky0Var3 = ky0Var2;
                                if (updates == null) {
                                    if (tL_error != null) {
                                        op8.u(ky0Var3.E, stbVar2, tL_error, false);
                                        a61Var2.setLoading(false);
                                        return;
                                    }
                                    return;
                                }
                                long j4 = -j3;
                                long j5 = user2.id;
                                TLRPC.TL_messages_editChatParticipantRank tL_messages_editChatParticipantRank2 = tL_messages_editChatParticipantRank;
                                String str = tL_messages_editChatParticipantRank2.rank;
                                zg7 zg7Var2 = zg7.this;
                                zg7Var2.C5(j4, j5, str);
                                zg7Var2.X3(updates, false);
                                ky0Var3.dismiss();
                                e S = LaunchActivity.S();
                                if (TextUtils.isEmpty(tL_messages_editChatParticipantRank2.rank) || S == null) {
                                    return;
                                }
                                t31 I = b41.b0(S).I(R.raw.contact_check, pf6.M0(z2 ? 2131743927 : 2131743926, null), tL_messages_editChatParticipantRank2.rank);
                                x21 x21Var = I.e;
                                if (x21Var.getLayoutParams() instanceof FrameLayout.LayoutParams) {
                                    ((FrameLayout.LayoutParams) x21Var.getLayoutParams()).width = -2;
                                    ((FrameLayout.LayoutParams) x21Var.getLayoutParams()).gravity |= 1;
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

    public /* synthetic */ ah1(a61 a61Var, long[] jArr, int i, TL_payments.starRefProgram starrefprogram, ky0 ky0Var, long j, boolean z, Context context, stb stbVar, TLRPC.User user) {
        this.b = a61Var;
        this.r = jArr;
        this.e = i;
        this.s = starrefprogram;
        this.f = ky0Var;
        this.c = j;
        this.h = z;
        this.w = context;
        this.n = stbVar;
        this.d = user;
    }
}
