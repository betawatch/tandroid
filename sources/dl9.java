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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class dl9 extends FrameLayout {
    public bl9 H;
    public cl9 I;
    public cl9 J;
    public al9 K;
    public final ArrayList L;
    public final ArrayList M;
    public rg7 N;
    public final krd O;
    public int a;
    public final int b;
    public final vh7 c;
    public final TLRPC.Reaction d;
    public final vk9 e;
    public final wk9 f;
    public final yk9 h;
    public final ArrayList n;
    public final LongSparseArray r;
    public String s;
    public boolean w;
    public boolean x;
    public boolean y;

    public dl9(Context context, krd krdVar, int i, vh7 vh7Var, TLRPC.ReactionCount reactionCount, boolean z) {
        super(context);
        this.n = new ArrayList();
        this.r = new LongSparseArray();
        byte b = 1;
        this.y = true;
        ArrayList arrayList = new ArrayList();
        this.L = arrayList;
        this.M = new ArrayList();
        this.b = i;
        this.c = vh7Var;
        TLRPC.Reaction reaction = reactionCount == null ? null : reactionCount.reaction;
        this.d = reaction;
        this.O = krdVar;
        this.a = reactionCount == null ? 6 : reactionCount.count;
        vk9 vk9Var = new vk9(this, context, krdVar);
        this.e = vk9Var;
        xh6 xh6Var = new xh6();
        vk9Var.setLayoutManager(xh6Var);
        if (Build.VERSION.SDK_INT >= 29) {
            vk9Var.setVerticalScrollbarThumbDrawable(new ColorDrawable(ord.v0(null, ord.c6, false)));
        }
        wk9 wk9Var = new wk9(this, i, context, krdVar, z);
        this.f = wk9Var;
        vk9Var.setAdapter(wk9Var);
        vk9Var.setOnItemClickListener(new ig9(this, b));
        vk9Var.setOnItemLongClickListener(new ui9((Object) this, (byte) 2));
        vk9Var.l(new xk9(this, xh6Var));
        vk9Var.setVerticalScrollBarEnabled(true);
        vk9Var.setAlpha(0.0f);
        addView(vk9Var, tzg.c(-1.0f, -1));
        yk9 yk9Var = new yk9(this, context, krdVar);
        this.h = yk9Var;
        yk9Var.e(ord.A8, ord.c6, -1);
        yk9Var.setIsSingleCell(true);
        yk9Var.setItemsCount(this.a);
        addView(yk9Var, tzg.c(-1.0f, -1));
        if (reaction != null && (reaction instanceof TLRPC.TL_reactionCustomEmoji) && !kq7.w1(i).T3()) {
            arrayList.clear();
            arrayList.add(jm9.d(reaction));
            e();
        }
        yk9Var.setViewType(arrayList.isEmpty() ? 16 : 23);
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
        kq7.w1(i).q4(tL_messages_messageReactionsList.users, false);
        kq7.w1(i).j4(tL_messages_messageReactionsList.chats, false);
        HashSet hashSet = new HashSet();
        int i2 = 0;
        while (true) {
            int size = tL_messages_messageReactionsList.reactions.size();
            arrayList = this.n;
            if (i2 >= size) {
                break;
            }
            arrayList.add(tL_messages_messageReactionsList.reactions.get(i2));
            long F1 = vh7.F1(tL_messages_messageReactionsList.reactions.get(i2).peer_id);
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
            jm9 d = jm9.d(tL_messages_messageReactionsList.reactions.get(i2).reaction);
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
            duration.setInterpolator(d93.f);
            duration.addUpdateListener(new d79(this, (byte) 10));
            duration.addListener(new e59((Object) this, (byte) 6));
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
        kq7 w1 = kq7.w1(i);
        a7d a7dVar = new a7d();
        vh7 vh7Var = this.c;
        a7dVar.peer = w1.n1(vh7.E0(vh7Var.k));
        a7dVar.id = vh7Var.i1();
        a7dVar.limit = getLoadCount();
        a7dVar.reaction = this.d;
        a7dVar.offset = this.s;
        ConnectionsManager.getInstance(i).sendRequest(a7dVar, new lk5(this, (byte) 24), 64);
    }

    public final void d(List list) {
        ArrayList arrayList = this.n;
        if (arrayList != null && !arrayList.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                qk9 qk9Var = (qk9) it.next();
                TLObject tLObject = qk9Var.a;
                if (qk9Var.c > 0) {
                    int i = 0;
                    while (true) {
                        if (i < arrayList.size()) {
                            TLRPC.MessagePeerReaction messagePeerReaction = (TLRPC.MessagePeerReaction) arrayList.get(i);
                            if (messagePeerReaction != null && messagePeerReaction.date <= 0 && vh7.F1(messagePeerReaction.peer_id) == qk9Var.b) {
                                messagePeerReaction.date = qk9Var.c;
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
            qk9 qk9Var2 = (qk9) it2.next();
            long j = qk9Var2.b;
            TLObject tLObject2 = qk9Var2.a;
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
                tL_messagePeerReaction.date = qk9Var2.c;
                tL_messagePeerReaction.dateIsSeen = true;
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(tL_messagePeerReaction);
                longSparseArray.put(vh7.F1(tL_messagePeerReaction.peer_id), arrayList3);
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
            TLRPC.InputStickerSet m1 = vh7.m1(pn.e(i, ((jm9) arrayList3.get(i2)).g));
            if (m1 != null && !hashSet.contains(Long.valueOf(m1.id))) {
                arrayList2.add(m1);
                hashSet.add(Long.valueOf(m1.id));
            }
            i2++;
        }
        if (kq7.w1(i).T3()) {
            return;
        }
        arrayList.addAll(arrayList2);
        rg7 rg7Var = new rg7(this.b, 1, this.O, getContext(), arrayList2);
        this.N = rg7Var;
        rg7Var.O = false;
    }

    public final void f() {
        if (this.H != null) {
            int size = this.n.size();
            if (size == 0) {
                size = this.a;
            }
            int M = an.M(size * 50);
            rg7 rg7Var = this.N;
            if (rg7Var != null) {
                M = de9.v(8.0f, rg7Var.getMeasuredHeight(), M);
            }
            vk9 vk9Var = this.e;
            if (vk9Var.getMeasuredHeight() != 0) {
                M = Math.min(vk9Var.getMeasuredHeight(), M);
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
