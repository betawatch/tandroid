// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public class sj7 extends e implements m28 {
    public boolean H;
    public boolean I;
    public boolean J;
    public String K;
    public int L;
    public int M;
    public int N;
    public int O;
    public int P;
    public int Q;
    public int R;
    public int S;
    public int T;
    public int U;
    public final ru V;
    public ti9 W;
    public LinearLayout X;
    public int Y;
    public boolean Z;
    public TLRPC.ChatFull a;
    public ImageReceiver a0;
    public final long b;
    public boolean b0;
    public final int c;
    public boolean c0;
    public qj7 d;
    public final mj7 d0;
    public v94 e;
    public FrameLayout e0;
    public pn9 f;
    public oj7 f0;
    public fi0 g0;
    public vh6 h;
    public final boolean h0;
    public dkb i0;
    public final hh7 n;
    public sjb r;
    public sjb s;
    public final hs w;
    public jz x;
    public final ArrayList y;

    public sj7(hh7 hh7Var) {
        super(null);
        long j;
        this.w = new hs(15);
        this.y = new ArrayList();
        this.K = null;
        this.V = new ru(0);
        this.d0 = new mj7(this, (byte) 0);
        this.n = hh7Var;
        if (hh7Var.k.fwd_from == null) {
            j = hh7Var.y0();
            this.b = j;
            this.c = hh7Var.i1();
        } else {
            j = -hh7Var.d1();
            this.b = j;
            this.c = hh7Var.k.fwd_msg_id;
        }
        this.a = getMessagesController().P0(j);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(fqd.O7));
        hashSet.add(Integer.valueOf(fqd.N7));
        hashSet.add(Integer.valueOf(fqd.M7));
        hashSet.add(Integer.valueOf(fqd.L7));
        hashSet.add(Integer.valueOf(fqd.K7));
        hashSet.add(Integer.valueOf(fqd.J7));
        hashSet.add(Integer.valueOf(fqd.I7));
        hashSet.add(Integer.valueOf(fqd.D7));
        hashSet.add(Integer.valueOf(fqd.F6));
        hashSet.add(Integer.valueOf(fqd.V6));
        hashSet.add(Integer.valueOf(fqd.X6));
        hashSet.add(Integer.valueOf(fqd.c6));
        hashSet.add(Integer.valueOf(fqd.m8));
        hashSet.add(Integer.valueOf(fqd.ak));
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x02a7  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x02f0  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x02aa  */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View createView(Context context) {
        int i;
        CharSequence charSequence;
        oj7 oj7Var;
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        hrd.h(fqd.U6, getResourceProvider(), frameLayout);
        FrameLayout frameLayout2 = (FrameLayout) this.fragmentView;
        v94 v94Var = new v94(context, null);
        this.e = v94Var;
        v94Var.setText(oo6.M0(2131747736, null));
        this.e.setVisibility(8);
        LinearLayout linearLayout = new LinearLayout(context);
        this.X = linearLayout;
        linearLayout.setOrientation(1);
        ti9 ti9Var = new ti9(context);
        this.W = ti9Var;
        ti9Var.setAutoRepeat(true);
        this.W.f(R.raw.statistic_preload, q28.E1, q28.E1, null);
        this.W.d();
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(an.o());
        int i2 = fqd.xj;
        hrd.X(textView, i2, getResourceProvider());
        textView.setTag(Integer.valueOf(i2));
        textView.setText(oo6.M0(2131748416, null));
        textView.setGravity(1);
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 15.0f);
        int i3 = fqd.yj;
        hrd.X(textView2, i3, getResourceProvider());
        textView2.setTag(Integer.valueOf(i3));
        textView2.setText(oo6.M0(2131748415, null));
        textView2.setGravity(1);
        this.X.addView(this.W, hyg.t(q28.E1, q28.E1, 1, 0, 0, 0, 20));
        this.X.addView(textView, hyg.t(-2, -2, 1, 0, 0, 0, 10));
        this.X.addView(textView2, hyg.r(-2, -2, 1));
        this.X.setAlpha(0.0f);
        frameLayout2.addView(this.X, hyg.d(q28.P3, -2.0f, 17, 0.0f, 0.0f, 0.0f, 30.0f));
        pn9 pn9Var = new pn9(context, getResourceProvider());
        this.f = pn9Var;
        pn9Var.z1();
        pn9 pn9Var2 = this.f;
        byte b = 0;
        vh6 vh6Var = new vh6(1, false);
        this.h = vh6Var;
        pn9Var2.setLayoutManager(vh6Var);
        ((h4b) this.f.getItemAnimator()).m = false;
        pn9 pn9Var3 = this.f;
        qj7 qj7Var = new qj7(this, context);
        this.d = qj7Var;
        pn9Var3.setAdapter(qj7Var);
        this.f.setVerticalScrollbarPosition(oo6.a0 ? 1 : 2);
        this.actionBar.setAdaptiveBackground(this.f);
        byte b2 = 15;
        this.f.setOnItemClickListener(new to4(this, b2));
        this.f.setOnItemLongClickListener(new as6(this, b2));
        this.f.setOnScrollListener(new nj7(this, b));
        this.e.c();
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.e0 = frameLayout3;
        frameLayout3.addView(this.f, hyg.c(-1.0f, -1));
        this.e0.addView(this.e, hyg.c(-1.0f, -1));
        this.e0.setVisibility(8);
        frameLayout2.addView(this.e0, hyg.c(-1.0f, -1));
        an.i3(this.d0, 300L);
        u0();
        this.f.setEmptyView(this.e);
        this.f0 = new oj7(this, context);
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.a0 = imageReceiver;
        imageReceiver.o0(this.f0);
        this.a0.p0(an.M(9.0f));
        this.c0 = false;
        hh7 hh7Var = this.n;
        int i4 = 50;
        if (hh7Var.I4()) {
            i = i3;
        } else {
            if (!hh7Var.A5() && (hh7.d4(hh7Var.k) || hh7Var.X3() || hh7.X4(hh7Var.k))) {
                String str = hh7Var.l5() ? hh7Var.k.media.webpage.type : null;
                if (!"app".equals(str) && !"profile".equals(str) && !"article".equals(str) && (str == null || !str.startsWith("telegram_"))) {
                    TLRPC.PhotoSize y = gk4.y(hh7Var.p0, 50, false, null, false);
                    TLRPC.PhotoSize y2 = gk4.y(hh7Var.p0, an.b1(false), false, null, false);
                    if (y == y2) {
                        y2 = null;
                    }
                    if (y != null) {
                        this.c0 = true;
                        this.b0 = hh7.X4(hh7Var.k);
                        String t = gk4.t(null, y2);
                        if (hh7Var.z0 || bx3.q(this.currentAccount).d(hh7Var) || gk4.I(this.currentAccount).V(t)) {
                            int i5 = (hh7Var.D != 1 || y2 == null) ? 0 : y2.size;
                            ImageReceiver imageReceiver2 = this.a0;
                            mz5 f = mz5.f(y2, hh7Var.n0);
                            mz5 f2 = mz5.f(y, hh7Var.n0);
                            i = i3;
                            imageReceiver2.Y(f, "50_50", f2, "50_50", null, i5, null, this.n, 0);
                            if (TextUtils.isEmpty(hh7Var.z)) {
                                charSequence = hh7Var.z;
                            } else {
                                boolean isEmpty = TextUtils.isEmpty(hh7Var.k.message);
                                CharSequence charSequence2 = hh7Var.v;
                                if (isEmpty) {
                                    charSequence = charSequence2;
                                } else {
                                    if (charSequence2.length() > 150) {
                                        charSequence2 = charSequence2.subSequence(0, q28.f2);
                                    }
                                    charSequence = o24.m(charSequence2, this.f0.getSubtitlePaint().getFontMetricsInt(), false, null, 0);
                                }
                            }
                            if (!hh7.X4(hh7Var.k) || hh7.d4(hh7Var.k)) {
                                oj7Var = this.f0;
                                if (oj7Var.getSubtitleTextView() != null) {
                                    oj7Var.getSubtitleTextView().setVisibility(8);
                                }
                            } else {
                                this.f0.setSubtitle(charSequence);
                            }
                        } else {
                            this.a0.Z(null, null, mz5.f(y, hh7Var.n0), "50_50", null, this.n, 0);
                        }
                    }
                }
            }
            i = i3;
            if (TextUtils.isEmpty(hh7Var.z)) {
            }
            if (hh7.X4(hh7Var.k)) {
            }
            oj7Var = this.f0;
            if (oj7Var.getSubtitleTextView() != null) {
            }
        }
        if (this.c0 || hh7Var.I4()) {
            this.f0.setRightAvatarPadding(-an.M(3.0f));
        } else {
            i4 = 56;
        }
        this.actionBar.addView(this.f0, 0, hyg.d(-2, -1.0f, 51, !this.inPreviewMode ? i4 : 0.0f, 0.0f, 40.0f, 0.0f));
        s0();
        this.f0.i(fqd.u0(i2, getResourceProvider()), fqd.u0(i, getResourceProvider()));
        View subtitleTextView = this.f0.getSubtitleTextView();
        if (subtitleTextView instanceof j4b) {
            ((j4b) subtitleTextView).setLinkTextColor(fqd.u0(i, getResourceProvider()));
        }
        hrd.l(this.actionBar, 1, fqd.A6, getResourceProvider());
        hrd.l(this.actionBar, 3, fqd.t8, getResourceProvider());
        this.actionBar.setBackButtonDrawable(new yf0(false));
        this.actionBar.setActionBarMenuOnItemClick(new r46(this, (byte) 10));
        this.f0.setOnClickListener(new nw6(this, (byte) 4));
        t0();
        return this.fragmentView;
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == q28.V) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            if (this.a == null && chatFull.id == this.b) {
                s0();
                this.a = chatFull;
                q0();
                p0();
                t0();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        k30 k30Var = new k30(this, (byte) 11);
        oj7 oj7Var = this.f0;
        arrayList.add(new jrd(oj7Var != null ? oj7Var.getTitleTextView() : null, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.xj));
        oj7 oj7Var2 = this.f0;
        arrayList.add(new jrd(fqd.yj, oj7Var2 != null ? oj7Var2.getSubtitleTextView() : null));
        arrayList.add(new jrd(this.f, 0, new Class[]{qw6.class}, new String[]{"statusColor"}, (Drawable[]) null, k30Var, fqd.s6));
        arrayList.add(new jrd(this.f, 0, new Class[]{qw6.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, k30Var, fqd.h6));
        arrayList.add(new jrd(this.actionBar, TLObject.FLAG_31, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.A8));
        arrayList.add(new jrd(this.actionBar, TLObject.FLAG_30, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.y8));
        arrayList.add(new jrd(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.z8));
        fkb.v0(this.r, arrayList, k30Var);
        fkb.v0(this.s, arrayList, k30Var);
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public boolean isLightStatusBar() {
        return fr2.h(fqd.u0(fqd.X5, getResourceProvider())) > 0.699999988079071d;
    }

    public final void k0() {
        pn9 pn9Var;
        pn9 pn9Var2;
        pn9 pn9Var3;
        pn9 pn9Var4;
        pn9 pn9Var5 = this.f;
        if (pn9Var5 != null) {
            int childCount = pn9Var5.getChildCount();
            int i = 0;
            int i2 = 0;
            while (true) {
                pn9Var = this.f;
                if (i2 >= childCount) {
                    break;
                }
                r0(pn9Var.getChildAt(i2));
                i2++;
            }
            int hiddenChildCount = pn9Var.getHiddenChildCount();
            int i3 = 0;
            while (true) {
                pn9Var2 = this.f;
                if (i3 >= hiddenChildCount) {
                    break;
                }
                r0(pn9Var2.Z(i3));
                i3++;
            }
            int cachedChildCount = pn9Var2.getCachedChildCount();
            int i4 = 0;
            while (true) {
                pn9Var3 = this.f;
                if (i4 >= cachedChildCount) {
                    break;
                }
                r0(pn9Var3.S(i4));
                i4++;
            }
            int attachedScrapChildCount = pn9Var3.getAttachedScrapChildCount();
            while (true) {
                pn9Var4 = this.f;
                if (i >= attachedScrapChildCount) {
                    break;
                }
                r0(pn9Var4.R(i));
                i++;
            }
            pn9Var4.getRecycledViewPool().a();
        }
        fi0 fi0Var = this.g0;
        if (fi0Var != null) {
            fi0Var.b = true;
        }
        oj7 oj7Var = this.f0;
        View subtitleTextView = oj7Var == null ? null : oj7Var.getSubtitleTextView();
        if (subtitleTextView instanceof j4b) {
            ((j4b) subtitleTextView).setLinkTextColor(fqd.u0(fqd.yj, getResourceProvider()));
        }
    }

    public final boolean l0(hh7 hh7Var) {
        if (!hh7Var.I4() || !(hh7Var.l instanceof TL_stories.TL_storyItemDeleted)) {
            return false;
        }
        rw2.v(null, 2131744056, w51.b0(this), R.raw.story_bomb1, 36);
        return true;
    }

    public final /* synthetic */ void m0(TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tL_error == null) {
            koc kocVar = (koc) tLObject;
            this.K = kocVar.next_offset;
            int i = kocVar.count;
            if (i != 0) {
                this.Y = i;
            } else if (this.Y == 0) {
                this.Y = kocVar.forwards.size();
            }
            this.Z = this.K == null;
            getMessagesController().j4(kocVar.chats, false);
            getMessagesController().q4(kocVar.users, false);
            ArrayList<x5c> arrayList = kocVar.forwards;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                x5c x5cVar = arrayList.get(i2);
                i2++;
                x5c x5cVar2 = x5cVar;
                boolean z = x5cVar2 instanceof z5c;
                ArrayList arrayList2 = this.y;
                if (z) {
                    z5c z5cVar = (z5c) x5cVar2;
                    z5cVar.story.dialogId = cm3.n(z5cVar.peer);
                    TL_stories.StoryItem storyItem = z5cVar.story;
                    storyItem.messageId = storyItem.id;
                    hh7 hh7Var = new hh7(this.currentAccount, storyItem);
                    hh7Var.s0(false);
                    arrayList2.add(hh7Var);
                } else if (x5cVar2 instanceof y5c) {
                    arrayList2.add(new hh7(this.currentAccount, ((y5c) x5cVar2).message, false, true));
                }
            }
            v94 v94Var = this.e;
            if (v94Var != null) {
                v94Var.c();
            }
        }
        this.J = true;
        this.I = false;
        u0();
    }

    public final /* synthetic */ void n0(TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tL_error == null) {
            koc kocVar = (koc) tLObject;
            this.K = kocVar.next_offset;
            int i = kocVar.count;
            if (i != 0) {
                this.Y = i;
            } else if (this.Y == 0) {
                this.Y = kocVar.forwards.size();
            }
            this.Z = this.K == null;
            getMessagesController().j4(kocVar.chats, false);
            getMessagesController().q4(kocVar.users, false);
            ArrayList<x5c> arrayList = kocVar.forwards;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                x5c x5cVar = arrayList.get(i2);
                i2++;
                x5c x5cVar2 = x5cVar;
                boolean z = x5cVar2 instanceof z5c;
                ArrayList arrayList2 = this.y;
                if (z) {
                    z5c z5cVar = (z5c) x5cVar2;
                    z5cVar.story.dialogId = cm3.n(z5cVar.peer);
                    TL_stories.StoryItem storyItem = z5cVar.story;
                    storyItem.messageId = storyItem.id;
                    hh7 hh7Var = new hh7(this.currentAccount, storyItem);
                    hh7Var.s0(false);
                    arrayList2.add(hh7Var);
                } else if (x5cVar2 instanceof y5c) {
                    arrayList2.add(new hh7(this.currentAccount, ((y5c) x5cVar2).message, false, true));
                }
            }
            v94 v94Var = this.e;
            if (v94Var != null) {
                v94Var.c();
            }
        }
        this.J = true;
        this.I = false;
        u0();
    }

    public final void o0(TLObject tLObject, TLRPC.TL_error tL_error) {
        TL_stats.StatsGraph statsGraph;
        TL_stats.StatsGraph statsGraph2;
        this.H = true;
        if (tL_error != null) {
            u0();
            return;
        }
        if (tLObject instanceof loc) {
            loc locVar = (loc) tLObject;
            statsGraph = locVar.views_graph;
            statsGraph2 = locVar.reactions_by_emotion_graph;
        } else {
            TL_stats.TL_messageStats tL_messageStats = (TL_stats.TL_messageStats) tLObject;
            statsGraph = tL_messageStats.views_graph;
            statsGraph2 = tL_messageStats.reactions_by_emotion_graph;
        }
        this.r = fkb.o0(statsGraph, oo6.M0(2131742976, null), 1, false);
        this.s = fkb.o0(statsGraph2, oo6.M0(2131745949, null), 2, false);
        sjb sjbVar = this.r;
        if (sjbVar == null || sjbVar.d.a.length > 5) {
            u0();
            return;
        }
        this.H = false;
        hgd hgdVar = new hgd();
        sjb sjbVar2 = this.r;
        hgdVar.token = sjbVar2.g;
        long[] jArr = sjbVar2.d.a;
        hgdVar.x = jArr[jArr.length - 1];
        hgdVar.flags |= 1;
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(hgdVar, new oi5(this, this.r.g + "_" + hgdVar.x, hgdVar, (byte) 14), null, null, 0, this.a.stats_dc, 1, true), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        if (this.a != null) {
            q0();
            p0();
        } else {
            wp7.w1(this.currentAccount).j3(this.classGuid, this.b, true);
        }
        q28.f(this.currentAccount).b(this, q28.V);
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        q28.f(this.currentAccount).n(this, q28.V);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        an.a3(getParentActivity(), this.classGuid);
        qj7 qj7Var = this.d;
        if (qj7Var != null) {
            qj7Var.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            oj7 oj7Var = this.f0;
            if (oj7Var != null) {
                oj7Var.i(fqd.u0(fqd.xj, getResourceProvider()), fqd.u0(fqd.yj, getResourceProvider()));
            }
            k0();
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    public final void p0() {
        if (this.I) {
            return;
        }
        byte b = 1;
        this.I = true;
        qj7 qj7Var = this.d;
        if (qj7Var != null) {
            qj7Var.f();
        }
        hh7 hh7Var = this.n;
        if (hh7Var.I4()) {
            fgd fgdVar = new fgd();
            fgdVar.limit = 100;
            fgdVar.id = hh7Var.l.id;
            fgdVar.peer = getMessagesController().n1(-this.b);
            String str = this.K;
            fgdVar.offset = str != null ? str : "";
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(fgdVar, new kj7(this, b), null, null, 0, this.a.stats_dc, 1, true), this.classGuid);
            return;
        }
        cgd cgdVar = new cgd();
        cgdVar.limit = 100;
        TLRPC.MessageFwdHeader messageFwdHeader = hh7Var.k.fwd_from;
        if (messageFwdHeader != null) {
            cgdVar.msg_id = messageFwdHeader.saved_from_msg_id;
            cgdVar.channel = getMessagesController().j1(-hh7Var.d1());
        } else {
            cgdVar.msg_id = hh7Var.i1();
            cgdVar.channel = getMessagesController().j1(-hh7.E0(hh7Var.k));
        }
        String str2 = this.K;
        cgdVar.offset = str2 != null ? str2 : "";
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(cgdVar, new kj7(this, (byte) 2), null, null, 0, this.a.stats_dc, 1, true), this.classGuid);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void q0() {
        dgd dgdVar;
        hh7 hh7Var = this.n;
        if (hh7Var.I4()) {
            ggd ggdVar = new ggd();
            ggdVar.id = hh7Var.l.id;
            ggdVar.peer = getMessagesController().n1(-this.b);
            dgdVar = ggdVar;
        } else {
            dgd dgdVar2 = new dgd();
            TLRPC.MessageFwdHeader messageFwdHeader = hh7Var.k.fwd_from;
            if (messageFwdHeader != null) {
                dgdVar2.msg_id = messageFwdHeader.saved_from_msg_id;
                dgdVar2.channel = getMessagesController().j1(-hh7Var.d1());
                dgdVar = dgdVar2;
            } else {
                dgdVar2.msg_id = hh7Var.i1();
                dgdVar2.channel = getMessagesController().j1(-hh7.E0(hh7Var.k));
                dgdVar = dgdVar2;
            }
        }
        getConnectionsManager().sendRequest(dgdVar, new kj7(this, (byte) 0), null, null, 0, this.a.stats_dc, 1, true);
    }

    public final void r0(View view) {
        if (view instanceof qw6) {
            qw6 qw6Var = (qw6) view;
            int u0 = fqd.u0(fqd.s6, getResourceProvider());
            int u02 = fqd.u0(fqd.h6, getResourceProvider());
            qw6Var.S = true;
            qw6Var.L = u0;
            qw6Var.M = u02;
            qw6Var.d(0);
        } else if (view instanceof qjb) {
            ((qjb) view).d();
            hrd.h(fqd.X5, getResourceProvider(), view);
        } else {
            boolean z = view instanceof iua;
            if (z && (view.getBackground() instanceof jr2) && (((jr2) view.getBackground()).a instanceof ColorDrawable)) {
                ((ColorDrawable) ((jr2) view.getBackground()).a).setColor(fqd.u0(fqd.U6, getResourceProvider()));
                view.invalidate();
            } else if (z) {
                jr2 jr2Var = new jr2(new ColorDrawable(fqd.u0(fqd.U6, getResourceProvider())), fqd.Y0(a.b, R.drawable.greydivider, fqd.V6), 0, 0);
                jr2Var.x = true;
                view.setBackground(jr2Var);
            } else if (view instanceof pn1) {
                ((pn1) view).a();
            } else if (view instanceof rj7) {
                int i = rj7.d;
                ((rj7) view).a();
                hrd.h(fqd.X5, getResourceProvider(), view);
            }
        }
        if (view instanceof n94) {
            hrd.h(fqd.X5, getResourceProvider(), view);
        }
    }

    public final void s0() {
        hh7 hh7Var = this.n;
        boolean I4 = hh7Var.I4();
        oj7 oj7Var = this.f0;
        if (!I4) {
            oj7Var.setTitle(oo6.M0(2131746661, null));
            TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(this.b));
            if (O0 == null || this.c0) {
                return;
            }
            this.f0.setChatAvatar(O0);
            return;
        }
        oj7Var.setTitle(oo6.M0(2131743908, null));
        oj7 oj7Var2 = this.f0;
        if (oj7Var2.getSubtitleTextView() != null) {
            oj7Var2.getSubtitleTextView().setVisibility(8);
        }
        oj7 oj7Var3 = this.f0;
        oj7Var3.b = true;
        oj7Var3.setStoriesForceState(1);
        ArrayList arrayList = hh7Var.p0;
        if (arrayList != null) {
            this.f0.getAvatarImageView().j(mz5.f(gk4.y(arrayList, an.b1(false), false, null, false), hh7Var.n0), "50_50", mz5.f(gk4.y(hh7Var.p0, 50, false, null, false), hh7Var.n0), "b1", 0, this.n);
            this.f0.setClipChildren(false);
            this.f0.getAvatarImageView().setScaleX(0.96f);
            this.f0.getAvatarImageView().setScaleY(0.96f);
        }
    }

    public final void t0() {
        TLRPC.ChatFull chatFull;
        if (this.h0 && (chatFull = this.a) != null && chatFull.can_view_stats) {
            s6 y = this.actionBar.y();
            ArrayList arrayList = y.e;
            if (arrayList != null) {
                arrayList.clear();
            }
            y.removeAllViews();
            y.a(0, R.drawable.ic_ab_other).e(1, R.drawable.msg_stats, oo6.M0(2131743005, null));
        }
    }

    public final void u0() {
        ru ruVar = this.V;
        ruVar.clear();
        this.L = -1;
        this.M = -1;
        this.N = -1;
        this.O = -1;
        this.P = -1;
        this.Q = -1;
        this.S = -1;
        this.R = -1;
        this.U = 0;
        if (this.J && this.H) {
            an.r(this.d0);
            if (this.e0.getVisibility() == 8) {
                this.X.animate().alpha(0.0f).setListener(new io4((Object) this, (byte) 28));
                this.e0.setVisibility(0);
                this.e0.setAlpha(0.0f);
                this.e0.animate().alpha(1.0f).start();
            }
            int i = this.U;
            this.S = i;
            this.R = i + 1;
            this.U = i + 3;
            ruVar.add(Integer.valueOf(i + 2));
            if (this.r != null) {
                int i2 = this.U;
                this.P = i2;
                this.U = i2 + 2;
                ruVar.add(Integer.valueOf(i2 + 1));
            }
            if (this.s != null) {
                int i3 = this.U;
                this.Q = i3;
                this.U = i3 + 2;
                ruVar.add(Integer.valueOf(i3 + 1));
            }
            ArrayList arrayList = this.y;
            if (!arrayList.isEmpty()) {
                int i4 = this.U;
                int i5 = i4 + 1;
                this.U = i5;
                this.L = i4;
                this.M = i5;
                int size = arrayList.size() + i5;
                this.N = size;
                this.T = size;
                this.U = size + 2;
                ruVar.add(Integer.valueOf(size + 1));
                if (!this.Z) {
                    int i6 = this.U;
                    this.U = i6 + 1;
                    this.O = i6;
                }
            }
        }
        qj7 qj7Var = this.d;
        if (qj7Var != null) {
            qj7Var.f();
        }
    }

    public sj7(long j, hh7 hh7Var, boolean z) {
        super(null);
        this.w = new hs(15);
        this.y = new ArrayList();
        this.K = null;
        this.V = new ru(0);
        this.d0 = new mj7(this, (byte) 0);
        this.n = hh7Var;
        this.c = 0;
        this.b = j;
        this.a = getMessagesController().P0(j);
        this.h0 = z;
    }
}
