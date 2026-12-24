// default package

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_setChatAvailableReactions;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class rh2 extends e implements f38 {
    public ck9 H;
    public final ArrayList I;
    public TLRPC.Chat a;
    public TLRPC.ChatFull b;
    public final long c;
    public ArrayList d;
    public FrameLayout e;
    public uo9 f;
    public qh2 h;
    public final ArrayList n;
    public LinearLayout r;
    public int s;
    public byte w;
    public ck9 x;
    public ck9 y;

    public rh2(Bundle bundle) {
        super(bundle);
        this.d = new ArrayList();
        this.n = new ArrayList();
        this.s = -1;
        this.I = new ArrayList();
        this.c = bundle.getLong("chat_id", 0L);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        final byte b = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setTitle(xo6.M0(2131745948, null));
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 27));
        FrameLayout frameLayout = new FrameLayout(context);
        this.n.addAll(getMediaDataController().n);
        xr5 xr5Var = new xr5(context);
        xr5Var.setText(xo6.M0(2131753713, null));
        LinearLayout linearLayout = new LinearLayout(context);
        this.r = linearLayout;
        linearLayout.setOrientation(1);
        this.r.setClickable(true);
        ck9 ck9Var = new ck9(context, null);
        this.x = ck9Var;
        final byte b2 = 0;
        ck9Var.c(xo6.M0(2131754244, null), false, true);
        ck9 ck9Var2 = new ck9(context, null);
        this.y = ck9Var2;
        ck9Var2.c(xo6.M0(2131744816, null), false, true);
        ck9 ck9Var3 = new ck9(context, null);
        this.H = ck9Var3;
        ck9Var3.c(xo6.M0(2131747741, null), false, false);
        this.r.addView(xr5Var, mgf.o(-1, -2));
        this.r.addView(this.x, mgf.o(-1, -2));
        this.r.addView(this.y, mgf.o(-1, -2));
        this.r.addView(this.H, mgf.o(-1, -2));
        ArrayList arrayList = this.I;
        arrayList.clear();
        arrayList.add(this.x);
        arrayList.add(this.y);
        arrayList.add(this.H);
        this.x.setOnClickListener(new View.OnClickListener(this) { // from class: oh2
            public final /* synthetic */ rh2 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                final rh2 rh2Var = this.b;
                switch (b3) {
                    case 0:
                        final byte b4 = 2;
                        cn.g3(new Runnable() { // from class: ph2
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b5 = b4;
                                rh2 rh2Var2 = rh2Var;
                                switch (b5) {
                                    case 0:
                                        rh2Var2.h0(2, true);
                                        break;
                                    case 1:
                                        rh2Var2.h0(1, true);
                                        break;
                                    default:
                                        rh2Var2.h0(0, true);
                                        break;
                                }
                            }
                        });
                        break;
                    case 1:
                        final byte b5 = 1;
                        cn.g3(new Runnable() { // from class: ph2
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b52 = b5;
                                rh2 rh2Var2 = rh2Var;
                                switch (b52) {
                                    case 0:
                                        rh2Var2.h0(2, true);
                                        break;
                                    case 1:
                                        rh2Var2.h0(1, true);
                                        break;
                                    default:
                                        rh2Var2.h0(0, true);
                                        break;
                                }
                            }
                        });
                        break;
                    default:
                        final byte b6 = 0;
                        cn.g3(new Runnable() { // from class: ph2
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b52 = b6;
                                rh2 rh2Var2 = rh2Var;
                                switch (b52) {
                                    case 0:
                                        rh2Var2.h0(2, true);
                                        break;
                                    case 1:
                                        rh2Var2.h0(1, true);
                                        break;
                                    default:
                                        rh2Var2.h0(0, true);
                                        break;
                                }
                            }
                        });
                        break;
                }
            }
        });
        this.y.setOnClickListener(new View.OnClickListener(this) { // from class: oh2
            public final /* synthetic */ rh2 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                final rh2 rh2Var = this.b;
                switch (b3) {
                    case 0:
                        final byte b4 = 2;
                        cn.g3(new Runnable() { // from class: ph2
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b52 = b4;
                                rh2 rh2Var2 = rh2Var;
                                switch (b52) {
                                    case 0:
                                        rh2Var2.h0(2, true);
                                        break;
                                    case 1:
                                        rh2Var2.h0(1, true);
                                        break;
                                    default:
                                        rh2Var2.h0(0, true);
                                        break;
                                }
                            }
                        });
                        break;
                    case 1:
                        final byte b5 = 1;
                        cn.g3(new Runnable() { // from class: ph2
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b52 = b5;
                                rh2 rh2Var2 = rh2Var;
                                switch (b52) {
                                    case 0:
                                        rh2Var2.h0(2, true);
                                        break;
                                    case 1:
                                        rh2Var2.h0(1, true);
                                        break;
                                    default:
                                        rh2Var2.h0(0, true);
                                        break;
                                }
                            }
                        });
                        break;
                    default:
                        final byte b6 = 0;
                        cn.g3(new Runnable() { // from class: ph2
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b52 = b6;
                                rh2 rh2Var2 = rh2Var;
                                switch (b52) {
                                    case 0:
                                        rh2Var2.h0(2, true);
                                        break;
                                    case 1:
                                        rh2Var2.h0(1, true);
                                        break;
                                    default:
                                        rh2Var2.h0(0, true);
                                        break;
                                }
                            }
                        });
                        break;
                }
            }
        });
        final byte b3 = 2;
        this.H.setOnClickListener(new View.OnClickListener(this) { // from class: oh2
            public final /* synthetic */ rh2 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                final rh2 rh2Var = this.b;
                switch (b32) {
                    case 0:
                        final byte b4 = 2;
                        cn.g3(new Runnable() { // from class: ph2
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b52 = b4;
                                rh2 rh2Var2 = rh2Var;
                                switch (b52) {
                                    case 0:
                                        rh2Var2.h0(2, true);
                                        break;
                                    case 1:
                                        rh2Var2.h0(1, true);
                                        break;
                                    default:
                                        rh2Var2.h0(0, true);
                                        break;
                                }
                            }
                        });
                        break;
                    case 1:
                        final byte b5 = 1;
                        cn.g3(new Runnable() { // from class: ph2
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b52 = b5;
                                rh2 rh2Var2 = rh2Var;
                                switch (b52) {
                                    case 0:
                                        rh2Var2.h0(2, true);
                                        break;
                                    case 1:
                                        rh2Var2.h0(1, true);
                                        break;
                                    default:
                                        rh2Var2.h0(0, true);
                                        break;
                                }
                            }
                        });
                        break;
                    default:
                        final byte b6 = 0;
                        cn.g3(new Runnable() { // from class: ph2
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b52 = b6;
                                rh2 rh2Var2 = rh2Var;
                                switch (b52) {
                                    case 0:
                                        rh2Var2.h0(2, true);
                                        break;
                                    case 1:
                                        rh2Var2.h0(1, true);
                                        break;
                                    default:
                                        rh2Var2.h0(0, true);
                                        break;
                                }
                            }
                        });
                        break;
                }
            }
        });
        ck9 ck9Var4 = this.x;
        int i = l8c.X5;
        int v0 = l8c.v0(null, i, false);
        int i2 = l8c.c6;
        n9c.R(ck9Var4, l8c.e0(v0, l8c.v0(null, i2, false)), n9c.M(i), n9c.M(i2), null);
        n9c.R(this.y, l8c.e0(l8c.v0(null, i, false), l8c.v0(null, i2, false)), n9c.M(i), n9c.M(i2), null);
        n9c.R(this.H, l8c.e0(l8c.v0(null, i, false), l8c.v0(null, i2, false)), n9c.M(i), n9c.M(i2), null);
        h0(this.w, false);
        uo9 uo9Var = new uo9(context, null);
        this.f = uo9Var;
        uo9Var.setLayoutManager(new di6());
        uo9 uo9Var2 = this.f;
        qh2 qh2Var = new qh2(this, context);
        this.h = qh2Var;
        uo9Var2.setAdapter(qh2Var);
        this.f.setOnItemClickListener(new t(this, (byte) 12));
        frameLayout.addView(this.f, mgf.g());
        this.f.z1();
        this.f.setSectionsDrawBackground(true);
        this.e = frameLayout;
        this.fragmentView = frameLayout;
        this.h.f();
        return this.e;
    }

    @Override // f38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i2 == this.currentAccount) {
            if (i == j38.e5) {
                ArrayList arrayList = this.n;
                arrayList.clear();
                arrayList.addAll(getMediaDataController().n);
                this.h.f();
                return;
            }
            if (i == j38.A1 && ((Long) objArr[0]).longValue() == (-this.c)) {
                hx5 hx5Var = this.parentLayout;
                if (hx5Var == null || hx5Var.getLastFragment() != this) {
                    removeSelfFromStack();
                } else {
                    finishFragment();
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final uo9 getListViewForSimpleGlass() {
        return this.f;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        return qnf.a(new m30(this, (byte) 4), l8c.X5, l8c.A6, l8c.t6, l8c.c6, l8c.U6, l8c.v6, l8c.j7, l8c.Z5, l8c.a6, l8c.I6, l8c.J6, l8c.K6, l8c.L6);
    }

    public final void h0(int i, boolean z) {
        if (this.s != i) {
            this.s = i;
            int i2 = 0;
            while (true) {
                ArrayList arrayList = this.I;
                boolean z2 = true;
                if (i2 >= arrayList.size()) {
                    break;
                }
                ck9 ck9Var = (ck9) arrayList.get(i2);
                if (i != i2) {
                    z2 = false;
                }
                ck9Var.a(z2, z);
                i2++;
            }
            ArrayList arrayList2 = this.n;
            if (i == 1) {
                if (z) {
                    this.d.clear();
                    int size = arrayList2.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj = arrayList2.get(i3);
                        i3++;
                        TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) obj;
                        if (tL_availableReaction.reaction.equals("👍") || tL_availableReaction.reaction.equals("👎")) {
                            this.d.add(tL_availableReaction.reaction);
                        }
                    }
                    if (this.d.isEmpty() && arrayList2.size() >= 2) {
                        this.d.add(((TLRPC.TL_availableReaction) arrayList2.get(0)).reaction);
                        this.d.add(((TLRPC.TL_availableReaction) arrayList2.get(1)).reaction);
                    }
                }
                qh2 qh2Var = this.h;
                if (qh2Var != null && z) {
                    qh2Var.p(2, arrayList2.size() + 1);
                }
            } else if (!this.d.isEmpty()) {
                this.d.clear();
                qh2 qh2Var2 = this.h;
                if (qh2Var2 != null && z) {
                    qh2Var2.q(2, arrayList2.size() + 1);
                }
            }
            qh2 qh2Var3 = this.h;
            if (qh2Var3 != null && z) {
                qh2Var3.g(1);
            }
            qh2 qh2Var4 = this.h;
            if (qh2Var4 == null || z) {
                return;
            }
            qh2Var4.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        pq7 messagesController = getMessagesController();
        long j = this.c;
        TLRPC.Chat N0 = messagesController.N0(Long.valueOf(j));
        this.a = N0;
        if (N0 == null) {
            TLRPC.Chat Q = et7.a0(this.currentAccount).Q(j);
            this.a = Q;
            if (Q == null) {
                return false;
            }
            getMessagesController().f4(this.a, true);
            if (this.b == null) {
                TLRPC.ChatFull H0 = et7.a0(this.currentAccount).H0(this.c, hh2.T(this.a), new CountDownLatch(1), false, false, 0);
                this.b = H0;
                if (H0 == null) {
                    return false;
                }
            }
        }
        getNotificationCenter().b(this, j38.e5);
        getNotificationCenter().b(this, j38.A1);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        pq7 messagesController = getMessagesController();
        int i = this.s;
        ArrayList arrayList = this.d;
        messagesController.getClass();
        TLMethod_messages_setChatAvailableReactions tLMethod_messages_setChatAvailableReactions = new TLMethod_messages_setChatAvailableReactions();
        long j = this.c;
        tLMethod_messages_setChatAvailableReactions.peer = messagesController.m1(-j);
        if (i == 2) {
            tLMethod_messages_setChatAvailableReactions.available_reactions = new TLRPC.TL_chatReactionsNone();
        } else if (i == 0) {
            tLMethod_messages_setChatAvailableReactions.available_reactions = new TLRPC.TL_chatReactionsAll();
        } else {
            TLRPC.TL_chatReactionsSome tL_chatReactionsSome = new TLRPC.TL_chatReactionsSome();
            tLMethod_messages_setChatAvailableReactions.available_reactions = tL_chatReactionsSome;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                TLRPC.TL_reactionEmoji tL_reactionEmoji = new TLRPC.TL_reactionEmoji();
                tL_reactionEmoji.emoticon = (String) arrayList.get(i2);
                tL_chatReactionsSome.reactions.add(tL_reactionEmoji);
            }
        }
        messagesController.getConnectionsManager().sendRequest(tLMethod_messages_setChatAvailableReactions, new im7(messagesController, j, tLMethod_messages_setChatAvailableReactions, (byte) 5));
        getNotificationCenter().n(this, j38.e5);
        getNotificationCenter().n(this, j38.A1);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
