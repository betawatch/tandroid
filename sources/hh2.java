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
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class hh2 extends e implements m28 {
    public xi9 H;
    public final ArrayList I;
    public TLRPC.Chat a;
    public TLRPC.ChatFull b;
    public final long c;
    public ArrayList d;
    public FrameLayout e;
    public pn9 f;
    public gh2 h;
    public final ArrayList n;
    public LinearLayout r;
    public int s;
    public byte w;
    public xi9 x;
    public xi9 y;

    public hh2(Bundle bundle) {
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
        this.simpleActionBar.setTitle(oo6.M0(2131745951, null));
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 27));
        FrameLayout frameLayout = new FrameLayout(context);
        this.n.addAll(getMediaDataController().n);
        mr5 mr5Var = new mr5(context);
        mr5Var.setText(oo6.M0(2131753713, null));
        LinearLayout linearLayout = new LinearLayout(context);
        this.r = linearLayout;
        linearLayout.setOrientation(1);
        this.r.setClickable(true);
        xi9 xi9Var = new xi9(context, null);
        this.x = xi9Var;
        final byte b2 = 0;
        xi9Var.c(oo6.M0(2131754244, null), false, true);
        xi9 xi9Var2 = new xi9(context, null);
        this.y = xi9Var2;
        xi9Var2.c(oo6.M0(2131744819, null), false, true);
        xi9 xi9Var3 = new xi9(context, null);
        this.H = xi9Var3;
        xi9Var3.c(oo6.M0(2131747744, null), false, false);
        this.r.addView(mr5Var, hyg.o(-1, -2));
        this.r.addView(this.x, hyg.o(-1, -2));
        this.r.addView(this.y, hyg.o(-1, -2));
        this.r.addView(this.H, hyg.o(-1, -2));
        ArrayList arrayList = this.I;
        arrayList.clear();
        arrayList.add(this.x);
        arrayList.add(this.y);
        arrayList.add(this.H);
        this.x.setOnClickListener(new View.OnClickListener(this) { // from class: eh2
            public final /* synthetic */ hh2 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                final hh2 hh2Var = this.b;
                switch (b3) {
                    case 0:
                        final byte b4 = 2;
                        an.h3(new Runnable() { // from class: fh2
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b5 = b4;
                                hh2 hh2Var2 = hh2Var;
                                switch (b5) {
                                    case 0:
                                        hh2Var2.i0(2, true);
                                        break;
                                    case 1:
                                        hh2Var2.i0(1, true);
                                        break;
                                    default:
                                        hh2Var2.i0(0, true);
                                        break;
                                }
                            }
                        });
                        break;
                    case 1:
                        final byte b5 = 1;
                        an.h3(new Runnable() { // from class: fh2
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b52 = b5;
                                hh2 hh2Var2 = hh2Var;
                                switch (b52) {
                                    case 0:
                                        hh2Var2.i0(2, true);
                                        break;
                                    case 1:
                                        hh2Var2.i0(1, true);
                                        break;
                                    default:
                                        hh2Var2.i0(0, true);
                                        break;
                                }
                            }
                        });
                        break;
                    default:
                        final byte b6 = 0;
                        an.h3(new Runnable() { // from class: fh2
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b52 = b6;
                                hh2 hh2Var2 = hh2Var;
                                switch (b52) {
                                    case 0:
                                        hh2Var2.i0(2, true);
                                        break;
                                    case 1:
                                        hh2Var2.i0(1, true);
                                        break;
                                    default:
                                        hh2Var2.i0(0, true);
                                        break;
                                }
                            }
                        });
                        break;
                }
            }
        });
        this.y.setOnClickListener(new View.OnClickListener(this) { // from class: eh2
            public final /* synthetic */ hh2 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                final hh2 hh2Var = this.b;
                switch (b3) {
                    case 0:
                        final byte b4 = 2;
                        an.h3(new Runnable() { // from class: fh2
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b52 = b4;
                                hh2 hh2Var2 = hh2Var;
                                switch (b52) {
                                    case 0:
                                        hh2Var2.i0(2, true);
                                        break;
                                    case 1:
                                        hh2Var2.i0(1, true);
                                        break;
                                    default:
                                        hh2Var2.i0(0, true);
                                        break;
                                }
                            }
                        });
                        break;
                    case 1:
                        final byte b5 = 1;
                        an.h3(new Runnable() { // from class: fh2
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b52 = b5;
                                hh2 hh2Var2 = hh2Var;
                                switch (b52) {
                                    case 0:
                                        hh2Var2.i0(2, true);
                                        break;
                                    case 1:
                                        hh2Var2.i0(1, true);
                                        break;
                                    default:
                                        hh2Var2.i0(0, true);
                                        break;
                                }
                            }
                        });
                        break;
                    default:
                        final byte b6 = 0;
                        an.h3(new Runnable() { // from class: fh2
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b52 = b6;
                                hh2 hh2Var2 = hh2Var;
                                switch (b52) {
                                    case 0:
                                        hh2Var2.i0(2, true);
                                        break;
                                    case 1:
                                        hh2Var2.i0(1, true);
                                        break;
                                    default:
                                        hh2Var2.i0(0, true);
                                        break;
                                }
                            }
                        });
                        break;
                }
            }
        });
        final byte b3 = 2;
        this.H.setOnClickListener(new View.OnClickListener(this) { // from class: eh2
            public final /* synthetic */ hh2 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                final hh2 hh2Var = this.b;
                switch (b32) {
                    case 0:
                        final byte b4 = 2;
                        an.h3(new Runnable() { // from class: fh2
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b52 = b4;
                                hh2 hh2Var2 = hh2Var;
                                switch (b52) {
                                    case 0:
                                        hh2Var2.i0(2, true);
                                        break;
                                    case 1:
                                        hh2Var2.i0(1, true);
                                        break;
                                    default:
                                        hh2Var2.i0(0, true);
                                        break;
                                }
                            }
                        });
                        break;
                    case 1:
                        final byte b5 = 1;
                        an.h3(new Runnable() { // from class: fh2
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b52 = b5;
                                hh2 hh2Var2 = hh2Var;
                                switch (b52) {
                                    case 0:
                                        hh2Var2.i0(2, true);
                                        break;
                                    case 1:
                                        hh2Var2.i0(1, true);
                                        break;
                                    default:
                                        hh2Var2.i0(0, true);
                                        break;
                                }
                            }
                        });
                        break;
                    default:
                        final byte b6 = 0;
                        an.h3(new Runnable() { // from class: fh2
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b52 = b6;
                                hh2 hh2Var2 = hh2Var;
                                switch (b52) {
                                    case 0:
                                        hh2Var2.i0(2, true);
                                        break;
                                    case 1:
                                        hh2Var2.i0(1, true);
                                        break;
                                    default:
                                        hh2Var2.i0(0, true);
                                        break;
                                }
                            }
                        });
                        break;
                }
            }
        });
        xi9 xi9Var4 = this.x;
        int i = fqd.X5;
        int v0 = fqd.v0(null, i, false);
        int i2 = fqd.c6;
        hrd.R(xi9Var4, fqd.e0(v0, fqd.v0(null, i2, false)), hrd.M(i), hrd.M(i2), null);
        hrd.R(this.y, fqd.e0(fqd.v0(null, i, false), fqd.v0(null, i2, false)), hrd.M(i), hrd.M(i2), null);
        hrd.R(this.H, fqd.e0(fqd.v0(null, i, false), fqd.v0(null, i2, false)), hrd.M(i), hrd.M(i2), null);
        i0(this.w, false);
        pn9 pn9Var = new pn9(context, null);
        this.f = pn9Var;
        pn9Var.setLayoutManager(new vh6());
        pn9 pn9Var2 = this.f;
        gh2 gh2Var = new gh2(this, context);
        this.h = gh2Var;
        pn9Var2.setAdapter(gh2Var);
        this.f.setOnItemClickListener(new t(this, (byte) 12));
        frameLayout.addView(this.f, hyg.g());
        this.f.z1();
        this.f.setSectionsDrawBackground(true);
        this.e = frameLayout;
        this.fragmentView = frameLayout;
        this.h.f();
        return this.e;
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i2 == this.currentAccount) {
            if (i == q28.e5) {
                ArrayList arrayList = this.n;
                arrayList.clear();
                arrayList.addAll(getMediaDataController().n);
                this.h.f();
                return;
            }
            if (i == q28.A1 && ((Long) objArr[0]).longValue() == (-this.c)) {
                ww5 ww5Var = this.parentLayout;
                if (ww5Var == null || ww5Var.getLastFragment() != this) {
                    removeSelfFromStack();
                } else {
                    finishFragment();
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final pn9 getListViewForSimpleGlass() {
        return this.f;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        return o5h.a(new k30(this, (byte) 4), fqd.X5, fqd.A6, fqd.t6, fqd.c6, fqd.U6, fqd.v6, fqd.j7, fqd.Z5, fqd.a6, fqd.I6, fqd.J6, fqd.K6, fqd.L6);
    }

    public final void i0(int i, boolean z) {
        if (this.s != i) {
            this.s = i;
            int i2 = 0;
            while (true) {
                ArrayList arrayList = this.I;
                boolean z2 = true;
                if (i2 >= arrayList.size()) {
                    break;
                }
                xi9 xi9Var = (xi9) arrayList.get(i2);
                if (i != i2) {
                    z2 = false;
                }
                xi9Var.a(z2, z);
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
                gh2 gh2Var = this.h;
                if (gh2Var != null && z) {
                    gh2Var.p(2, arrayList2.size() + 1);
                }
            } else if (!this.d.isEmpty()) {
                this.d.clear();
                gh2 gh2Var2 = this.h;
                if (gh2Var2 != null && z) {
                    gh2Var2.q(2, arrayList2.size() + 1);
                }
            }
            gh2 gh2Var3 = this.h;
            if (gh2Var3 != null && z) {
                gh2Var3.g(1);
            }
            gh2 gh2Var4 = this.h;
            if (gh2Var4 == null || z) {
                return;
            }
            gh2Var4.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        wp7 messagesController = getMessagesController();
        long j = this.c;
        TLRPC.Chat O0 = messagesController.O0(Long.valueOf(j));
        this.a = O0;
        if (O0 == null) {
            TLRPC.Chat R = ms7.b0(this.currentAccount).R(j);
            this.a = R;
            if (R == null) {
                return false;
            }
            getMessagesController().h4(this.a, true);
            if (this.b == null) {
                TLRPC.ChatFull I0 = ms7.b0(this.currentAccount).I0(this.c, xg2.T(this.a), new CountDownLatch(1), false, false, 0);
                this.b = I0;
                if (I0 == null) {
                    return false;
                }
            }
        }
        getNotificationCenter().b(this, q28.e5);
        getNotificationCenter().b(this, q28.A1);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        wp7 messagesController = getMessagesController();
        int i = this.s;
        ArrayList arrayList = this.d;
        messagesController.getClass();
        y9d y9dVar = new y9d();
        long j = this.c;
        y9dVar.peer = messagesController.n1(-j);
        if (i == 2) {
            y9dVar.available_reactions = new z0c();
        } else if (i == 0) {
            y9dVar.available_reactions = new y0c();
        } else {
            a1c a1cVar = new a1c();
            y9dVar.available_reactions = a1cVar;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                TLRPC.TL_reactionEmoji tL_reactionEmoji = new TLRPC.TL_reactionEmoji();
                tL_reactionEmoji.emoticon = (String) arrayList.get(i2);
                a1cVar.reactions.add(tL_reactionEmoji);
            }
        }
        messagesController.getConnectionsManager().sendRequest(y9dVar, new kl7(messagesController, j, y9dVar, (byte) 5));
        getNotificationCenter().n(this, q28.e5);
        getNotificationCenter().n(this, q28.A1);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
