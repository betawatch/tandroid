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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ek9 extends FrameLayout {
    public ck9 H;
    public dk9 I;
    public dk9 J;
    public bk9 K;
    public final ArrayList L;
    public final ArrayList M;
    public dg7 N;
    public final bqd O;
    public int a;
    public final int b;
    public final hh7 c;
    public final TLRPC.Reaction d;
    public final wj9 e;
    public final xj9 f;
    public final zj9 h;
    public final ArrayList n;
    public final LongSparseArray r;
    public String s;
    public boolean w;
    public boolean x;
    public boolean y;

    public ek9(Context context, bqd bqdVar, int i, hh7 hh7Var, TLRPC.ReactionCount reactionCount, boolean z) {
        super(context);
        this.n = new ArrayList();
        this.r = new LongSparseArray();
        byte b = 1;
        this.y = true;
        ArrayList arrayList = new ArrayList();
        this.L = arrayList;
        this.M = new ArrayList();
        this.b = i;
        this.c = hh7Var;
        TLRPC.Reaction reaction = reactionCount == null ? null : reactionCount.reaction;
        this.d = reaction;
        this.O = bqdVar;
        this.a = reactionCount == null ? 6 : reactionCount.count;
        wj9 wj9Var = new wj9(this, context, bqdVar);
        this.e = wj9Var;
        vh6 vh6Var = new vh6();
        wj9Var.setLayoutManager(vh6Var);
        byte b2 = 0;
        if (Build.VERSION.SDK_INT >= 29) {
            wj9Var.setVerticalScrollbarThumbDrawable(new ColorDrawable(fqd.v0(null, fqd.c6, false)));
        }
        xj9 xj9Var = new xj9(this, i, context, bqdVar, z);
        this.f = xj9Var;
        wj9Var.setAdapter(xj9Var);
        wj9Var.setOnItemClickListener(new if9(this, b));
        wj9Var.setOnItemLongClickListener(new uj9(this, b2));
        wj9Var.l(new yj9(this, vh6Var));
        wj9Var.setVerticalScrollBarEnabled(true);
        wj9Var.setAlpha(0.0f);
        addView(wj9Var, hyg.c(-1.0f, -1));
        zj9 zj9Var = new zj9(this, context, bqdVar);
        this.h = zj9Var;
        zj9Var.e(fqd.A8, fqd.c6, -1);
        zj9Var.setIsSingleCell(true);
        zj9Var.setItemsCount(this.a);
        addView(zj9Var, hyg.c(-1.0f, -1));
        if (reaction != null && (reaction instanceof TLRPC.TL_reactionCustomEmoji) && !wp7.w1(i).T3()) {
            arrayList.clear();
            arrayList.add(kl9.d(reaction));
            e();
        }
        zj9Var.setViewType(arrayList.isEmpty() ? 16 : 23);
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
        wp7.w1(i).q4(tL_messages_messageReactionsList.users, false);
        wp7.w1(i).j4(tL_messages_messageReactionsList.chats, false);
        HashSet hashSet = new HashSet();
        int i2 = 0;
        while (true) {
            int size = tL_messages_messageReactionsList.reactions.size();
            arrayList = this.n;
            if (i2 >= size) {
                break;
            }
            arrayList.add(tL_messages_messageReactionsList.reactions.get(i2));
            long F1 = hh7.F1(tL_messages_messageReactionsList.reactions.get(i2).peer_id);
            LongSparseArray longSparseArray = this.r;
            ArrayList arrayList2 = (ArrayList) longSparseArray.get(F1);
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
            kl9 d = kl9.d(tL_messages_messageReactionsList.reactions.get(i2).reaction);
            if (d.g != 0) {
                hashSet.add(d);
            }
            arrayList2.add(tL_messages_messageReactionsList.reactions.get(i2));
            longSparseArray.put(F1, arrayList2);
            i2++;
        }
        if (this.d == null) {
            ArrayList arrayList3 = this.L;
            arrayList3.clear();
            arrayList3.addAll(hashSet);
            e();
        }
        Collections.sort(arrayList, Comparator$-CC.comparingInt(new ho((byte) 12)));
        this.f.f();
        if (!this.x) {
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
            duration.setInterpolator(c93.f);
            duration.addUpdateListener(new e69(this, (byte) 10));
            duration.addListener(new f49((Object) this, (byte) 6));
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
        wp7 w1 = wp7.w1(i);
        q5d q5dVar = new q5d();
        hh7 hh7Var = this.c;
        q5dVar.peer = w1.n1(hh7.E0(hh7Var.k));
        q5dVar.id = hh7Var.i1();
        q5dVar.limit = getLoadCount();
        q5dVar.reaction = this.d;
        q5dVar.offset = this.s;
        ConnectionsManager.getInstance(i).sendRequest(q5dVar, new jk5(this, (byte) 24), 64);
    }

    public final void d(List list) {
        ArrayList arrayList = this.n;
        if (arrayList != null && !arrayList.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                qj9 qj9Var = (qj9) it.next();
                TLObject tLObject = qj9Var.a;
                if (qj9Var.c > 0) {
                    int i = 0;
                    while (true) {
                        if (i < arrayList.size()) {
                            TLRPC.MessagePeerReaction messagePeerReaction = (TLRPC.MessagePeerReaction) arrayList.get(i);
                            if (messagePeerReaction != null && messagePeerReaction.date <= 0 && hh7.F1(messagePeerReaction.peer_id) == qj9Var.b) {
                                messagePeerReaction.date = qj9Var.c;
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
            qj9 qj9Var2 = (qj9) it2.next();
            long j = qj9Var2.b;
            TLObject tLObject2 = qj9Var2.a;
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
                tL_messagePeerReaction.date = qj9Var2.c;
                tL_messagePeerReaction.dateIsSeen = true;
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(tL_messagePeerReaction);
                longSparseArray.put(hh7.F1(tL_messagePeerReaction.peer_id), arrayList3);
                arrayList2.add(tL_messagePeerReaction);
            }
        }
        arrayList.isEmpty();
        arrayList.addAll(arrayList2);
        Collections.sort(arrayList, Comparator$-CC.comparingInt(new ho((byte) 11)));
        this.f.f();
        f();
    }

    public final void e() {
        int i;
        ArrayList arrayList = this.M;
        arrayList.clear();
        ArrayList arrayList2 = new ArrayList();
        HashSet hashSet = new HashSet();
        int i2 = 0;
        while (true) {
            ArrayList arrayList3 = this.L;
            int size = arrayList3.size();
            i = this.b;
            if (i2 >= size) {
                break;
            }
            TLRPC.InputStickerSet m1 = hh7.m1(pn.e(i, ((kl9) arrayList3.get(i2)).g));
            if (m1 != null && !hashSet.contains(Long.valueOf(m1.id))) {
                arrayList2.add(m1);
                hashSet.add(Long.valueOf(m1.id));
            }
            i2++;
        }
        if (wp7.w1(i).T3()) {
            return;
        }
        arrayList.addAll(arrayList2);
        dg7 dg7Var = new dg7(this.b, 1, this.O, getContext(), arrayList2);
        this.N = dg7Var;
        dg7Var.O = false;
    }

    public final void f() {
        if (this.H != null) {
            int size = this.n.size();
            if (size == 0) {
                size = this.a;
            }
            int M = an.M(size * 50);
            dg7 dg7Var = this.N;
            if (dg7Var != null) {
                M = dd9.v(8.0f, dg7Var.getMeasuredHeight(), M);
            }
            wj9 wj9Var = this.e;
            if (wj9Var.getMeasuredHeight() != 0) {
                M = Math.min(wj9Var.getMeasuredHeight(), M);
            }
            this.H.i(this, M);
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
