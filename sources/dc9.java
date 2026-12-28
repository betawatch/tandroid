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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class dc9 extends FrameLayout {
    public bc9 H;
    public cc9 I;
    public cc9 J;
    public ac9 K;
    public final ArrayList L;
    public final ArrayList M;
    public t97 N;
    public final wie O;
    public int a;
    public final int b;
    public final xa7 c;
    public final TLRPC.Reaction d;
    public final vb9 e;
    public final wb9 f;
    public final yb9 h;
    public final ArrayList n;
    public final LongSparseArray r;
    public String s;
    public boolean w;
    public boolean x;
    public boolean y;

    public dc9(Context context, wie wieVar, int i, xa7 xa7Var, TLRPC.ReactionCount reactionCount, boolean z) {
        super(context);
        this.n = new ArrayList();
        this.r = new LongSparseArray();
        byte b = 1;
        this.y = true;
        ArrayList arrayList = new ArrayList();
        this.L = arrayList;
        this.M = new ArrayList();
        this.b = i;
        this.c = xa7Var;
        TLRPC.Reaction reaction = reactionCount == null ? null : reactionCount.reaction;
        this.d = reaction;
        this.O = wieVar;
        this.a = reactionCount == null ? 6 : reactionCount.count;
        vb9 vb9Var = new vb9(this, context, wieVar);
        this.e = vb9Var;
        tb6 tb6Var = new tb6();
        vb9Var.setLayoutManager(tb6Var);
        byte b2 = 0;
        if (Build.VERSION.SDK_INT >= 29) {
            vb9Var.setVerticalScrollbarThumbDrawable(new ColorDrawable(aje.v0(null, aje.c6, false)));
        }
        wb9 wb9Var = new wb9(this, i, context, wieVar, z);
        this.f = wb9Var;
        vb9Var.setAdapter(wb9Var);
        vb9Var.setOnItemClickListener(new i79(this, b));
        vb9Var.setOnItemLongClickListener(new tb9(this, b2));
        vb9Var.l(new xb9(this, tb6Var));
        vb9Var.setVerticalScrollBarEnabled(true);
        vb9Var.setAlpha(0.0f);
        addView(vb9Var, nqh.c(-1.0f, -1));
        yb9 yb9Var = new yb9(this, context, wieVar);
        this.h = yb9Var;
        yb9Var.e(aje.A8, aje.c6, -1);
        yb9Var.setIsSingleCell(true);
        yb9Var.setItemsCount(this.a);
        addView(yb9Var, nqh.c(-1.0f, -1));
        if (reaction != null && (reaction instanceof TLRPC.TL_reactionCustomEmoji) && !gj7.w1(i).T3()) {
            arrayList.clear();
            arrayList.add(id9.e(reaction));
            e();
        }
        yb9Var.setViewType(arrayList.isEmpty() ? 16 : 23);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getLoadCount() {
        return this.d == null ? 100 : 50;
    }

    public final /* synthetic */ void b(TLObject tLObject) {
        ArrayList arrayList;
        if (!(tLObject instanceof mcd)) {
            this.w = false;
            return;
        }
        mcd mcdVar = (mcd) tLObject;
        int i = this.b;
        gj7.w1(i).q4(mcdVar.users, false);
        gj7.w1(i).j4(mcdVar.chats, false);
        HashSet hashSet = new HashSet();
        int i2 = 0;
        while (true) {
            int size = mcdVar.reactions.size();
            arrayList = this.n;
            if (i2 >= size) {
                break;
            }
            arrayList.add(mcdVar.reactions.get(i2));
            long G1 = xa7.G1(mcdVar.reactions.get(i2).peer_id);
            LongSparseArray longSparseArray = this.r;
            ArrayList arrayList2 = (ArrayList) longSparseArray.get(G1);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
            }
            int i3 = 0;
            while (i3 < arrayList2.size()) {
                if (((kfc) arrayList2.get(i3)).reaction == null) {
                    arrayList2.remove(i3);
                    i3--;
                }
                i3++;
            }
            id9 e = id9.e(mcdVar.reactions.get(i2).reaction);
            if (e.g != 0) {
                hashSet.add(e);
            }
            arrayList2.add(mcdVar.reactions.get(i2));
            longSparseArray.put(G1, arrayList2);
            i2++;
        }
        if (this.d == null) {
            ArrayList arrayList3 = this.L;
            arrayList3.clear();
            arrayList3.addAll(hashSet);
            e();
        }
        Collections.sort(arrayList, Comparator$-CC.comparingInt(new tn((byte) 12)));
        this.f.f();
        if (!this.x) {
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
            duration.setInterpolator(h63.f);
            duration.addUpdateListener(new py8(this, (byte) 10));
            duration.addListener(new kw8((Object) this, (byte) 7));
            duration.start();
            f();
            this.x = true;
        }
        String str = mcdVar.next_offset;
        this.s = str;
        if (str == null) {
            this.y = false;
        }
        this.w = false;
    }

    public final void c() {
        this.w = true;
        int i = this.b;
        gj7 w1 = gj7.w1(i);
        zyd zydVar = new zyd();
        xa7 xa7Var = this.c;
        zydVar.peer = w1.n1(xa7.E0(xa7Var.k));
        zydVar.id = xa7Var.j1();
        zydVar.limit = getLoadCount();
        zydVar.reaction = this.d;
        zydVar.offset = this.s;
        ConnectionsManager.getInstance(i).sendRequest(zydVar, new wj5(this, (byte) 23), 64);
    }

    public final void d(List list) {
        ArrayList arrayList = this.n;
        if (arrayList != null && !arrayList.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                pb9 pb9Var = (pb9) it.next();
                TLObject tLObject = pb9Var.a;
                if (pb9Var.c > 0) {
                    int i = 0;
                    while (true) {
                        if (i < arrayList.size()) {
                            kfc kfcVar = (kfc) arrayList.get(i);
                            if (kfcVar != null && kfcVar.date <= 0 && xa7.G1(kfcVar.peer_id) == pb9Var.b) {
                                kfcVar.date = pb9Var.c;
                                kfcVar.dateIsSeen = true;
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
            pb9 pb9Var2 = (pb9) it2.next();
            long j = pb9Var2.b;
            TLObject tLObject2 = pb9Var2.a;
            LongSparseArray longSparseArray = this.r;
            if (((ArrayList) longSparseArray.get(j)) == null) {
                lfc lfcVar = new lfc();
                lfcVar.reaction = null;
                if (tLObject2 instanceof qzc) {
                    tic ticVar = new tic();
                    lfcVar.peer_id = ticVar;
                    ticVar.user_id = ((qzc) tLObject2).id;
                } else if (tLObject2 instanceof tub) {
                    ric ricVar = new ric();
                    lfcVar.peer_id = ricVar;
                    ricVar.chat_id = ((tub) tLObject2).id;
                }
                lfcVar.date = pb9Var2.c;
                lfcVar.dateIsSeen = true;
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(lfcVar);
                longSparseArray.put(xa7.G1(lfcVar.peer_id), arrayList3);
                arrayList2.add(lfcVar);
            }
        }
        arrayList.isEmpty();
        arrayList.addAll(arrayList2);
        Collections.sort(arrayList, Comparator$-CC.comparingInt(new tn((byte) 11)));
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
            x7c n1 = xa7.n1(cn.e(i, ((id9) arrayList3.get(i2)).g));
            if (n1 != null && !hashSet.contains(Long.valueOf(n1.id))) {
                arrayList2.add(n1);
                hashSet.add(Long.valueOf(n1.id));
            }
            i2++;
        }
        if (gj7.w1(i).T3()) {
            return;
        }
        arrayList.addAll(arrayList2);
        t97 t97Var = new t97(this.b, 1, this.O, getContext(), arrayList2);
        this.N = t97Var;
        t97Var.O = false;
    }

    public final void f() {
        if (this.H != null) {
            int size = this.n.size();
            if (size == 0) {
                size = this.a;
            }
            int M = nm.M(size * 50);
            t97 t97Var = this.N;
            if (t97Var != null) {
                M = g59.v(8.0f, t97Var.getMeasuredHeight(), M);
            }
            vb9 vb9Var = this.e;
            if (vb9Var.getMeasuredHeight() != 0) {
                M = Math.min(vb9Var.getMeasuredHeight(), M);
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
