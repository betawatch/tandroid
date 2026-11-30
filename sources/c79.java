// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.util.LongSparseArray;
import android.widget.FrameLayout;
import j$.util.Comparator$-CC;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class c79 extends FrameLayout {
    public a79 E;
    public b79 F;
    public b79 G;
    public z69 H;
    public final ArrayList I;
    public final ArrayList J;
    public w57 K;
    public final trb L;
    public int a;
    public final int b;
    public final a77 c;
    public final TLRPC.Reaction d;
    public final u69 e;
    public final v69 f;
    public final x69 h;
    public final ArrayList n;
    public final LongSparseArray r;
    public String s;
    public boolean w;
    public boolean x;
    public boolean y;

    public c79(Context context, trb trbVar, int i, a77 a77Var, TLRPC.ReactionCount reactionCount, boolean z) {
        super(context);
        this.n = new ArrayList();
        this.r = new LongSparseArray();
        this.y = true;
        ArrayList arrayList = new ArrayList();
        this.I = arrayList;
        this.J = new ArrayList();
        this.b = i;
        this.c = a77Var;
        TLRPC.Reaction reaction = reactionCount == null ? null : reactionCount.reaction;
        this.d = reaction;
        this.L = trbVar;
        this.a = reactionCount == null ? 6 : reactionCount.count;
        u69 u69Var = new u69(this, context, trbVar);
        this.e = u69Var;
        e76 e76Var = new e76();
        u69Var.setLayoutManager(e76Var);
        byte b = 29;
        if (Build.VERSION.SDK_INT >= 29) {
            u69Var.setVerticalScrollbarThumbDrawable(new ColorDrawable(xrb.w0(null, xrb.i6, false)));
        }
        v69 v69Var = new v69(this, i, context, trbVar, z);
        this.f = v69Var;
        u69Var.setAdapter(v69Var);
        u69Var.setOnItemClickListener(new di4(this, b));
        u69Var.setOnItemLongClickListener(new o28((Object) this, (byte) 26));
        u69Var.j(new w69(this, e76Var));
        u69Var.setVerticalScrollBarEnabled(true);
        u69Var.setAlpha(0.0f);
        addView(u69Var, rwe.c(-1.0f, -1));
        x69 x69Var = new x69(this, context, trbVar);
        this.h = x69Var;
        x69Var.e(xrb.G8, xrb.i6, -1);
        x69Var.setIsSingleCell(true);
        x69Var.setItemsCount(this.a);
        addView(x69Var, rwe.c(-1.0f, -1));
        if (reaction != null && (reaction instanceof TLRPC.TL_reactionCustomEmoji) && !ef7.s1(i).M3()) {
            arrayList.clear();
            arrayList.add(k89.d(reaction));
            e();
        }
        x69Var.setViewType(arrayList.isEmpty() ? 16 : 23);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getLoadCount() {
        return this.d == null ? 100 : 50;
    }

    public final /* synthetic */ void b(TLObject tLObject) {
        ArrayList arrayList;
        if (!(tLObject instanceof TLRPC.TL_messages_messageReactionsList)) {
            this.w = false;
            return;
        }
        TLRPC.TL_messages_messageReactionsList tL_messages_messageReactionsList = (TLRPC.TL_messages_messageReactionsList) tLObject;
        int i = this.b;
        ef7.s1(i).j4(tL_messages_messageReactionsList.users, false);
        ef7.s1(i).c4(tL_messages_messageReactionsList.chats, false);
        HashSet hashSet = new HashSet();
        int i2 = 0;
        while (true) {
            int size = tL_messages_messageReactionsList.reactions.size();
            arrayList = this.n;
            if (i2 >= size) {
                break;
            }
            arrayList.add(tL_messages_messageReactionsList.reactions.get(i2));
            long B1 = a77.B1(tL_messages_messageReactionsList.reactions.get(i2).peer_id);
            LongSparseArray longSparseArray = this.r;
            ArrayList arrayList2 = (ArrayList) longSparseArray.get(B1);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
            }
            int i3 = 0;
            while (i3 < arrayList2.size()) {
                if (((TLRPC.MessagePeerReaction) arrayList2.get(i3)).reaction == null) {
                    arrayList2.remove(i3);
                    i3--;
                }
                i3++;
            }
            k89 d = k89.d(tL_messages_messageReactionsList.reactions.get(i2).reaction);
            if (d.g != 0) {
                hashSet.add(d);
            }
            arrayList2.add(tL_messages_messageReactionsList.reactions.get(i2));
            longSparseArray.put(B1, arrayList2);
            i2++;
        }
        if (this.d == null) {
            ArrayList arrayList3 = this.I;
            arrayList3.clear();
            arrayList3.addAll(hashSet);
            e();
        }
        Collections.sort(arrayList, Comparator$-CC.comparingInt(new nm((byte) 12)));
        this.f.f();
        if (!this.x) {
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
            duration.setInterpolator(v43.f);
            duration.addUpdateListener(new p18(this, (byte) 26));
            duration.addListener(new sb8(this, (byte) 25));
            duration.start();
            f();
            this.x = true;
        }
        String str = tL_messages_messageReactionsList.next_offset;
        this.s = str;
        if (str == null) {
            this.y = false;
        }
        this.w = false;
    }

    public final void c() {
        this.w = true;
        int i = this.b;
        ef7 s1 = ef7.s1(i);
        TLRPC.TL_messages_getMessageReactionsList tL_messages_getMessageReactionsList = new TLRPC.TL_messages_getMessageReactionsList();
        a77 a77Var = this.c;
        tL_messages_getMessageReactionsList.peer = s1.j1(a77.B0(a77Var.k));
        tL_messages_getMessageReactionsList.id = a77Var.e1();
        tL_messages_getMessageReactionsList.limit = getLoadCount();
        TLRPC.Reaction reaction = this.d;
        tL_messages_getMessageReactionsList.reaction = reaction;
        String str = this.s;
        tL_messages_getMessageReactionsList.offset = str;
        if (reaction != null) {
            tL_messages_getMessageReactionsList.flags |= 1;
        }
        if (str != null) {
            tL_messages_getMessageReactionsList.flags |= 2;
        }
        ConnectionsManager.getInstance(i).sendRequest(tL_messages_getMessageReactionsList, new o35(this, (byte) 25), 64);
    }

    public final void d(List list) {
        ArrayList arrayList = this.n;
        if (arrayList != null && !arrayList.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                p69 p69Var = (p69) it.next();
                TLObject tLObject = p69Var.a;
                if (p69Var.c > 0) {
                    int i = 0;
                    while (true) {
                        if (i < arrayList.size()) {
                            TLRPC.MessagePeerReaction messagePeerReaction = (TLRPC.MessagePeerReaction) arrayList.get(i);
                            if (messagePeerReaction != null && messagePeerReaction.date <= 0 && a77.B1(messagePeerReaction.peer_id) == p69Var.b) {
                                messagePeerReaction.date = p69Var.c;
                                messagePeerReaction.dateIsSeen = true;
                                break;
                            }
                            i++;
                        } else {
                            break;
                        }
                    }
                }
            }
        }
        ArrayList arrayList2 = new ArrayList(list.size());
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            p69 p69Var2 = (p69) it2.next();
            long j = p69Var2.b;
            TLObject tLObject2 = p69Var2.a;
            LongSparseArray longSparseArray = this.r;
            if (((ArrayList) longSparseArray.get(j)) == null) {
                TLRPC.TL_messagePeerReaction tL_messagePeerReaction = new TLRPC.TL_messagePeerReaction();
                tL_messagePeerReaction.reaction = null;
                if (tLObject2 instanceof TLRPC.User) {
                    TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                    tL_messagePeerReaction.peer_id = tL_peerUser;
                    tL_peerUser.user_id = ((TLRPC.User) tLObject2).id;
                } else if (tLObject2 instanceof TLRPC.Chat) {
                    TLRPC.TL_peerChat tL_peerChat = new TLRPC.TL_peerChat();
                    tL_messagePeerReaction.peer_id = tL_peerChat;
                    tL_peerChat.chat_id = ((TLRPC.Chat) tLObject2).id;
                }
                tL_messagePeerReaction.date = p69Var2.c;
                tL_messagePeerReaction.dateIsSeen = true;
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(tL_messagePeerReaction);
                longSparseArray.put(a77.B1(tL_messagePeerReaction.peer_id), arrayList3);
                arrayList2.add(tL_messagePeerReaction);
            }
        }
        arrayList.isEmpty();
        arrayList.addAll(arrayList2);
        Collections.sort(arrayList, Comparator$-CC.comparingInt(new nm((byte) 11)));
        this.f.f();
        f();
    }

    public final void e() {
        int i;
        ArrayList arrayList = this.J;
        arrayList.clear();
        ArrayList arrayList2 = new ArrayList();
        HashSet hashSet = new HashSet();
        int i2 = 0;
        while (true) {
            ArrayList arrayList3 = this.I;
            int size = arrayList3.size();
            i = this.b;
            if (i2 >= size) {
                break;
            }
            TLRPC.InputStickerSet i1 = a77.i1(wl.e(i, ((k89) arrayList3.get(i2)).g));
            if (i1 != null && !hashSet.contains(Long.valueOf(i1.id))) {
                arrayList2.add(i1);
                hashSet.add(Long.valueOf(i1.id));
            }
            i2++;
        }
        if (ef7.s1(i).M3()) {
            return;
        }
        arrayList.addAll(arrayList2);
        w57 w57Var = new w57(this.b, 1, this.L, getContext(), arrayList2);
        this.K = w57Var;
        w57Var.L = false;
    }

    public final void f() {
        if (this.E != null) {
            int size = this.n.size();
            if (size == 0) {
                size = this.a;
            }
            int M = hl.M(size * 50);
            w57 w57Var = this.K;
            if (w57Var != null) {
                M = jl9.v(8.0f, w57Var.getMeasuredHeight(), M);
            }
            u69 u69Var = this.e;
            if (u69Var.getMeasuredHeight() != 0) {
                M = Math.min(u69Var.getMeasuredHeight(), M);
            }
            this.E.f(this, M);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.x || this.w) {
            return;
        }
        c();
    }

    public void setPredictiveCount(int i) {
        this.a = i;
        this.h.setItemsCount(i);
    }
}
