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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public class id7 extends e implements kv7 {
    public boolean E;
    public boolean F;
    public boolean G;
    public String H;
    public int I;
    public int J;
    public int K;
    public int L;
    public int M;
    public int N;
    public int O;
    public int P;
    public int Q;
    public int R;
    public final rt S;
    public db9 T;
    public LinearLayout U;
    public int V;
    public boolean W;
    public ImageReceiver X;
    public boolean Y;
    public boolean Z;
    public TLRPC.ChatFull a;
    public final dd7 a0;
    public final long b;
    public FrameLayout b0;
    public final int c;
    public ed7 c0;
    public gd7 d;
    public wg0 d0;
    public z54 e;
    public final boolean e0;
    public ag9 f;
    public mbb f0;
    public lb6 h;
    public final xa7 n;
    public bbb r;
    public bbb s;
    public final ir w;
    public obb x;
    public final ArrayList y;

    public id7(xa7 xa7Var) {
        super(null);
        long j;
        this.w = new ir(15);
        this.y = new ArrayList();
        this.H = null;
        this.S = new rt(0);
        this.a0 = new dd7(this, (byte) 0);
        this.n = xa7Var;
        if (xa7Var.k.fwd_from == null) {
            j = xa7Var.x0();
            this.b = j;
            this.c = xa7Var.f1();
        } else {
            j = -xa7Var.a1();
            this.b = j;
            this.c = xa7Var.k.fwd_msg_id;
        }
        this.a = getMessagesController().N0(j);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(vxb.O7));
        hashSet.add(Integer.valueOf(vxb.N7));
        hashSet.add(Integer.valueOf(vxb.M7));
        hashSet.add(Integer.valueOf(vxb.L7));
        hashSet.add(Integer.valueOf(vxb.K7));
        hashSet.add(Integer.valueOf(vxb.J7));
        hashSet.add(Integer.valueOf(vxb.I7));
        hashSet.add(Integer.valueOf(vxb.D7));
        hashSet.add(Integer.valueOf(vxb.F6));
        hashSet.add(Integer.valueOf(vxb.V6));
        hashSet.add(Integer.valueOf(vxb.X6));
        hashSet.add(Integer.valueOf(vxb.c6));
        hashSet.add(Integer.valueOf(vxb.m8));
        hashSet.add(Integer.valueOf(vxb.ak));
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x02ab  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x02f4  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x02ae  */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View createView(Context context) {
        int i;
        CharSequence charSequence;
        ed7 ed7Var;
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        xyb.h(vxb.U6, getResourceProvider(), frameLayout);
        FrameLayout frameLayout2 = (FrameLayout) this.fragmentView;
        z54 z54Var = new z54(context, null);
        this.e = z54Var;
        z54Var.setText(fi6.M0(2131747813, null));
        this.e.setVisibility(8);
        LinearLayout linearLayout = new LinearLayout(context);
        this.U = linearLayout;
        byte b = 1;
        linearLayout.setOrientation(1);
        db9 db9Var = new db9(context);
        this.T = db9Var;
        db9Var.setAutoRepeat(true);
        this.T.f(R.raw.statistic_preload, ov7.E1, ov7.E1, null);
        this.T.d();
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(bm.o());
        int i2 = vxb.xj;
        xyb.X(textView, i2, getResourceProvider());
        textView.setTag(Integer.valueOf(i2));
        textView.setText(fi6.M0(2131748495, null));
        textView.setGravity(1);
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 15.0f);
        int i3 = vxb.yj;
        xyb.X(textView2, i3, getResourceProvider());
        textView2.setTag(Integer.valueOf(i3));
        textView2.setText(fi6.M0(2131748494, null));
        textView2.setGravity(1);
        this.U.addView(this.T, x2f.t(ov7.E1, ov7.E1, 1, 0, 0, 0, 20));
        this.U.addView(textView, x2f.t(-2, -2, 1, 0, 0, 0, 10));
        this.U.addView(textView2, x2f.r(-2, -2, 1));
        this.U.setAlpha(0.0f);
        frameLayout2.addView(this.U, x2f.d(ov7.O3, -2.0f, 17, 0.0f, 0.0f, 0.0f, 30.0f));
        ag9 ag9Var = new ag9(context, getResourceProvider());
        this.f = ag9Var;
        ag9Var.y1();
        ag9 ag9Var2 = this.f;
        lb6 lb6Var = new lb6(1, false);
        this.h = lb6Var;
        ag9Var2.setLayoutManager(lb6Var);
        ((qva) this.f.getItemAnimator()).m = false;
        ag9 ag9Var3 = this.f;
        gd7 gd7Var = new gd7(this, context);
        this.d = gd7Var;
        ag9Var3.setAdapter(gd7Var);
        this.f.setVerticalScrollbarPosition(fi6.a0 ? 1 : 2);
        this.actionBar.setAdaptiveBackground(this.f);
        this.f.setOnItemClickListener(new xk4(this, (byte) 14));
        this.f.setOnItemLongClickListener(new rs6(this, (byte) 11));
        this.f.setOnScrollListener(new br2(this, (byte) 29));
        this.e.c();
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.b0 = frameLayout3;
        frameLayout3.addView(this.f, x2f.c(-1.0f, -1));
        this.b0.addView(this.e, x2f.c(-1.0f, -1));
        this.b0.setVisibility(8);
        frameLayout2.addView(this.b0, x2f.c(-1.0f, -1));
        bm.g3(this.a0, 300L);
        n0();
        this.f.setEmptyView(this.e);
        this.c0 = new ed7(this, context);
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.X = imageReceiver;
        imageReceiver.p0(this.c0);
        this.X.q0(bm.M(9.0f));
        this.Z = false;
        xa7 xa7Var = this.n;
        int i4 = 50;
        if (xa7Var.y4()) {
            i = i3;
        } else {
            if (!xa7Var.q5() && (xa7.T3(xa7Var.k) || xa7Var.N3() || xa7.N4(xa7Var.k))) {
                String str = xa7Var.b5() ? xa7Var.k.media.webpage.type : null;
                if (!"app".equals(str) && !"profile".equals(str) && !"article".equals(str) && (str == null || !str.startsWith("telegram_"))) {
                    TLRPC.PhotoSize x = uf4.x(xa7Var.p0, 50, false, null, false);
                    TLRPC.PhotoSize x2 = uf4.x(xa7Var.p0, bm.a1(false), false, null, false);
                    if (x == x2) {
                        x2 = null;
                    }
                    if (x != null) {
                        this.Z = true;
                        this.Y = xa7.N4(xa7Var.k);
                        String s = uf4.s(null, x2);
                        if (xa7Var.z0 || it3.q(this.currentAccount).d(xa7Var) || uf4.H(this.currentAccount).U(s)) {
                            int i5 = (xa7Var.D != 1 || x2 == null) ? 0 : x2.size;
                            ImageReceiver imageReceiver2 = this.X;
                            qt5 f = qt5.f(x2, xa7Var.n0);
                            qt5 f2 = qt5.f(x, xa7Var.n0);
                            i = i3;
                            imageReceiver2.Z(f, "50_50", f2, "50_50", null, i5, null, this.n, 0);
                            if (TextUtils.isEmpty(xa7Var.z)) {
                                charSequence = xa7Var.z;
                            } else {
                                boolean isEmpty = TextUtils.isEmpty(xa7Var.k.message);
                                CharSequence charSequence2 = xa7Var.v;
                                if (isEmpty) {
                                    charSequence = charSequence2;
                                } else {
                                    if (charSequence2.length() > 150) {
                                        charSequence2 = charSequence2.subSequence(0, ov7.f2);
                                    }
                                    charSequence = oy3.m(charSequence2, this.c0.getSubtitlePaint().getFontMetricsInt(), false, null, 0);
                                }
                            }
                            if (!xa7.N4(xa7Var.k) || xa7.T3(xa7Var.k)) {
                                ed7Var = this.c0;
                                if (ed7Var.getSubtitleTextView() != null) {
                                    ed7Var.getSubtitleTextView().setVisibility(8);
                                }
                            } else {
                                this.c0.setSubtitle(charSequence);
                            }
                        } else {
                            this.X.a0(null, null, qt5.f(x, xa7Var.n0), "50_50", null, this.n, 0);
                        }
                    }
                }
            }
            i = i3;
            if (TextUtils.isEmpty(xa7Var.z)) {
            }
            if (xa7.N4(xa7Var.k)) {
            }
            ed7Var = this.c0;
            if (ed7Var.getSubtitleTextView() != null) {
            }
        }
        if (this.Z || xa7Var.y4()) {
            this.c0.setRightAvatarPadding(-bm.M(3.0f));
        } else {
            i4 = 56;
        }
        this.actionBar.addView(this.c0, 0, x2f.d(-2, -1.0f, 51, !this.inPreviewMode ? i4 : 0.0f, 0.0f, 40.0f, 0.0f));
        l0();
        this.c0.i(vxb.u0(i2, getResourceProvider()), vxb.u0(i, getResourceProvider()));
        View subtitleTextView = this.c0.getSubtitleTextView();
        if (subtitleTextView instanceof sva) {
            ((sva) subtitleTextView).setLinkTextColor(vxb.u0(i, getResourceProvider()));
        }
        xyb.l(this.actionBar, 1, vxb.A6, getResourceProvider());
        xyb.l(this.actionBar, 3, vxb.t8, getResourceProvider());
        this.actionBar.setBackButtonDrawable(new pe0(false));
        this.actionBar.setActionBarMenuOnItemClick(new ly5(this, (byte) 10));
        this.c0.setOnClickListener(new zb7(this, b));
        m0();
        return this.fragmentView;
    }

    public final void d0() {
        ag9 ag9Var;
        ag9 ag9Var2;
        ag9 ag9Var3;
        ag9 ag9Var4;
        ag9 ag9Var5 = this.f;
        if (ag9Var5 != null) {
            int childCount = ag9Var5.getChildCount();
            int i = 0;
            int i2 = 0;
            while (true) {
                ag9Var = this.f;
                if (i2 >= childCount) {
                    break;
                }
                k0(ag9Var.getChildAt(i2));
                i2++;
            }
            int hiddenChildCount = ag9Var.getHiddenChildCount();
            int i3 = 0;
            while (true) {
                ag9Var2 = this.f;
                if (i3 >= hiddenChildCount) {
                    break;
                }
                k0(ag9Var2.Y(i3));
                i3++;
            }
            int cachedChildCount = ag9Var2.getCachedChildCount();
            int i4 = 0;
            while (true) {
                ag9Var3 = this.f;
                if (i4 >= cachedChildCount) {
                    break;
                }
                k0(ag9Var3.R(i4));
                i4++;
            }
            int attachedScrapChildCount = ag9Var3.getAttachedScrapChildCount();
            while (true) {
                ag9Var4 = this.f;
                if (i >= attachedScrapChildCount) {
                    break;
                }
                k0(ag9Var4.Q(i));
                i++;
            }
            ag9Var4.getRecycledViewPool().a();
        }
        wg0 wg0Var = this.d0;
        if (wg0Var != null) {
            wg0Var.b = true;
        }
        ed7 ed7Var = this.c0;
        View subtitleTextView = ed7Var == null ? null : ed7Var.getSubtitleTextView();
        if (subtitleTextView instanceof sva) {
            ((sva) subtitleTextView).setLinkTextColor(vxb.u0(vxb.yj, getResourceProvider()));
        }
    }

    @Override // kv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ov7.V) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            if (this.a == null && chatFull.id == this.b) {
                l0();
                this.a = chatFull;
                j0();
                i0();
                m0();
            }
        }
    }

    public final boolean e0(xa7 xa7Var) {
        if (!xa7Var.y4() || !(xa7Var.l instanceof TL_stories.TL_storyItemDeleted)) {
            return false;
        }
        zu2.u(null, 2131744163, m41.b0(this), R.raw.story_bomb1, 36);
        return true;
    }

    public final /* synthetic */ void f0(TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tL_error == null) {
            TL_stats.TL_publicForwards tL_publicForwards = (TL_stats.TL_publicForwards) tLObject;
            if ((tL_publicForwards.flags & 1) != 0) {
                this.H = tL_publicForwards.next_offset;
            } else {
                this.H = null;
            }
            int i = tL_publicForwards.count;
            if (i != 0) {
                this.V = i;
            } else if (this.V == 0) {
                this.V = tL_publicForwards.forwards.size();
            }
            this.W = this.H == null;
            getMessagesController().d4(tL_publicForwards.chats, false);
            getMessagesController().k4(tL_publicForwards.users, false);
            ArrayList<TL_stats.PublicForward> arrayList = tL_publicForwards.forwards;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                TL_stats.PublicForward publicForward = arrayList.get(i2);
                i2++;
                TL_stats.PublicForward publicForward2 = publicForward;
                boolean z = publicForward2 instanceof TL_stories.TL_publicForwardStory;
                ArrayList arrayList2 = this.y;
                if (z) {
                    TL_stories.TL_publicForwardStory tL_publicForwardStory = (TL_stories.TL_publicForwardStory) publicForward2;
                    tL_publicForwardStory.story.dialogId = ri3.n(tL_publicForwardStory.peer);
                    TL_stories.StoryItem storyItem = tL_publicForwardStory.story;
                    storyItem.messageId = storyItem.id;
                    xa7 xa7Var = new xa7(this.currentAccount, storyItem);
                    xa7Var.r0(false);
                    arrayList2.add(xa7Var);
                } else if (publicForward2 instanceof TL_stats.TL_publicForwardMessage) {
                    arrayList2.add(new xa7(this.currentAccount, ((TL_stats.TL_publicForwardMessage) publicForward2).message, false, true));
                }
            }
            z54 z54Var = this.e;
            if (z54Var != null) {
                z54Var.c();
            }
        }
        this.G = true;
        this.F = false;
        n0();
    }

    public final /* synthetic */ void g0(TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tL_error == null) {
            TL_stats.TL_publicForwards tL_publicForwards = (TL_stats.TL_publicForwards) tLObject;
            if ((tL_publicForwards.flags & 1) != 0) {
                this.H = tL_publicForwards.next_offset;
            } else {
                this.H = null;
            }
            int i = tL_publicForwards.count;
            if (i != 0) {
                this.V = i;
            } else if (this.V == 0) {
                this.V = tL_publicForwards.forwards.size();
            }
            this.W = this.H == null;
            getMessagesController().d4(tL_publicForwards.chats, false);
            getMessagesController().k4(tL_publicForwards.users, false);
            ArrayList<TL_stats.PublicForward> arrayList = tL_publicForwards.forwards;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                TL_stats.PublicForward publicForward = arrayList.get(i2);
                i2++;
                TL_stats.PublicForward publicForward2 = publicForward;
                boolean z = publicForward2 instanceof TL_stories.TL_publicForwardStory;
                ArrayList arrayList2 = this.y;
                if (z) {
                    TL_stories.TL_publicForwardStory tL_publicForwardStory = (TL_stories.TL_publicForwardStory) publicForward2;
                    tL_publicForwardStory.story.dialogId = ri3.n(tL_publicForwardStory.peer);
                    TL_stories.StoryItem storyItem = tL_publicForwardStory.story;
                    storyItem.messageId = storyItem.id;
                    xa7 xa7Var = new xa7(this.currentAccount, storyItem);
                    xa7Var.r0(false);
                    arrayList2.add(xa7Var);
                } else if (publicForward2 instanceof TL_stats.TL_publicForwardMessage) {
                    arrayList2.add(new xa7(this.currentAccount, ((TL_stats.TL_publicForwardMessage) publicForward2).message, false, true));
                }
            }
            z54 z54Var = this.e;
            if (z54Var != null) {
                z54Var.c();
            }
        }
        this.G = true;
        this.F = false;
        n0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        b20 b20Var = new b20(this, (byte) 11);
        ed7 ed7Var = this.c0;
        arrayList.add(new zyb(ed7Var != null ? ed7Var.getTitleTextView() : null, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.xj));
        ed7 ed7Var2 = this.c0;
        arrayList.add(new zyb(vxb.yj, ed7Var2 != null ? ed7Var2.getSubtitleTextView() : null));
        arrayList.add(new zyb(this.f, 0, new Class[]{cq6.class}, new String[]{"statusColor"}, (Drawable[]) null, b20Var, vxb.s6));
        arrayList.add(new zyb(this.f, 0, new Class[]{cq6.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, b20Var, vxb.h6));
        arrayList.add(new zyb(this.actionBar, TLObject.FLAG_31, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.A8));
        arrayList.add(new zyb(this.actionBar, TLObject.FLAG_30, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.y8));
        arrayList.add(new zyb(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.z8));
        pbb.o0(this.r, arrayList, b20Var);
        pbb.o0(this.s, arrayList, b20Var);
        return arrayList;
    }

    public final void h0(TLObject tLObject, TLRPC.TL_error tL_error) {
        TL_stats.StatsGraph statsGraph;
        TL_stats.StatsGraph statsGraph2;
        this.E = true;
        if (tL_error != null) {
            n0();
            return;
        }
        if (tLObject instanceof TL_stories.TL_stats_storyStats) {
            TL_stories.TL_stats_storyStats tL_stats_storyStats = (TL_stories.TL_stats_storyStats) tLObject;
            statsGraph = tL_stats_storyStats.views_graph;
            statsGraph2 = tL_stats_storyStats.reactions_by_emotion_graph;
        } else {
            TL_stats.TL_messageStats tL_messageStats = (TL_stats.TL_messageStats) tLObject;
            statsGraph = tL_messageStats.views_graph;
            statsGraph2 = tL_messageStats.reactions_by_emotion_graph;
        }
        this.r = pbb.h0(statsGraph, fi6.M0(2131743085, null), 1, false);
        this.s = pbb.h0(statsGraph2, fi6.M0(2131746027, null), 2, false);
        bbb bbbVar = this.r;
        if (bbbVar == null || bbbVar.d.a.length > 5) {
            n0();
            return;
        }
        this.E = false;
        TL_stats.TL_loadAsyncGraph tL_loadAsyncGraph = new TL_stats.TL_loadAsyncGraph();
        bbb bbbVar2 = this.r;
        tL_loadAsyncGraph.token = bbbVar2.g;
        long[] jArr = bbbVar2.d.a;
        tL_loadAsyncGraph.x = jArr[jArr.length - 1];
        tL_loadAsyncGraph.flags |= 1;
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_loadAsyncGraph, new uc5(this, this.r.g + "_" + tL_loadAsyncGraph.x, tL_loadAsyncGraph, (byte) 14), null, null, 0, this.a.stats_dc, 1, true), this.classGuid);
    }

    public final void i0() {
        if (this.F) {
            return;
        }
        byte b = 1;
        this.F = true;
        gd7 gd7Var = this.d;
        if (gd7Var != null) {
            gd7Var.f();
        }
        xa7 xa7Var = this.n;
        if (xa7Var.y4()) {
            TL_stats.TL_getStoryPublicForwards tL_getStoryPublicForwards = new TL_stats.TL_getStoryPublicForwards();
            tL_getStoryPublicForwards.limit = 100;
            tL_getStoryPublicForwards.id = xa7Var.l.id;
            tL_getStoryPublicForwards.peer = getMessagesController().j1(-this.b);
            String str = this.H;
            tL_getStoryPublicForwards.offset = str != null ? str : "";
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_getStoryPublicForwards, new bd7(this, b), null, null, 0, this.a.stats_dc, 1, true), this.classGuid);
            return;
        }
        TL_stats.TL_getMessagePublicForwards tL_getMessagePublicForwards = new TL_stats.TL_getMessagePublicForwards();
        tL_getMessagePublicForwards.limit = 100;
        TLRPC.MessageFwdHeader messageFwdHeader = xa7Var.k.fwd_from;
        if (messageFwdHeader != null) {
            tL_getMessagePublicForwards.msg_id = messageFwdHeader.saved_from_msg_id;
            tL_getMessagePublicForwards.channel = getMessagesController().h1(-xa7Var.a1());
        } else {
            tL_getMessagePublicForwards.msg_id = xa7Var.f1();
            tL_getMessagePublicForwards.channel = getMessagesController().h1(-xa7.B0(xa7Var.k));
        }
        String str2 = this.H;
        tL_getMessagePublicForwards.offset = str2 != null ? str2 : "";
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_getMessagePublicForwards, new bd7(this, (byte) 2), null, null, 0, this.a.stats_dc, 1, true), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public boolean isLightStatusBar() {
        return hp2.h(vxb.u0(vxb.X5, getResourceProvider())) > 0.699999988079071d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void j0() {
        TL_stats.TL_getMessageStats tL_getMessageStats;
        xa7 xa7Var = this.n;
        if (xa7Var.y4()) {
            TL_stories.TL_stats_getStoryStats tL_stats_getStoryStats = new TL_stories.TL_stats_getStoryStats();
            tL_stats_getStoryStats.id = xa7Var.l.id;
            tL_stats_getStoryStats.peer = getMessagesController().j1(-this.b);
            tL_getMessageStats = tL_stats_getStoryStats;
        } else {
            TL_stats.TL_getMessageStats tL_getMessageStats2 = new TL_stats.TL_getMessageStats();
            TLRPC.MessageFwdHeader messageFwdHeader = xa7Var.k.fwd_from;
            if (messageFwdHeader != null) {
                tL_getMessageStats2.msg_id = messageFwdHeader.saved_from_msg_id;
                tL_getMessageStats2.channel = getMessagesController().h1(-xa7Var.a1());
                tL_getMessageStats = tL_getMessageStats2;
            } else {
                tL_getMessageStats2.msg_id = xa7Var.f1();
                tL_getMessageStats2.channel = getMessagesController().h1(-xa7.B0(xa7Var.k));
                tL_getMessageStats = tL_getMessageStats2;
            }
        }
        getConnectionsManager().sendRequest(tL_getMessageStats, new bd7(this, (byte) 0), null, null, 0, this.a.stats_dc, 1, true);
    }

    public final void k0(View view) {
        if (view instanceof cq6) {
            cq6 cq6Var = (cq6) view;
            int u0 = vxb.u0(vxb.s6, getResourceProvider());
            int u02 = vxb.u0(vxb.h6, getResourceProvider());
            cq6Var.P = true;
            cq6Var.I = u0;
            cq6Var.J = u02;
            cq6Var.d(0);
        } else if (view instanceof zab) {
            ((zab) view).d();
            xyb.h(vxb.X5, getResourceProvider(), view);
        } else {
            boolean z = view instanceof wla;
            if (z && (view.getBackground() instanceof lp2) && (((lp2) view.getBackground()).a instanceof ColorDrawable)) {
                ((ColorDrawable) ((lp2) view.getBackground()).a).setColor(vxb.u0(vxb.U6, getResourceProvider()));
                view.invalidate();
            } else if (z) {
                lp2 lp2Var = new lp2(new ColorDrawable(vxb.u0(vxb.U6, getResourceProvider())), vxb.W0(a.b, R.drawable.greydivider, vxb.V6), 0, 0);
                lp2Var.x = true;
                view.setBackground(lp2Var);
            } else if (view instanceof cm1) {
                ((cm1) view).a();
            } else if (view instanceof hd7) {
                int i = hd7.d;
                ((hd7) view).a();
                xyb.h(vxb.X5, getResourceProvider(), view);
            }
        }
        if (view instanceof r54) {
            xyb.h(vxb.X5, getResourceProvider(), view);
        }
    }

    public final void l0() {
        xa7 xa7Var = this.n;
        boolean y4 = xa7Var.y4();
        ed7 ed7Var = this.c0;
        if (!y4) {
            ed7Var.setTitle(fi6.M0(2131746739, null));
            TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.b));
            if (M0 == null || this.Z) {
                return;
            }
            this.c0.setChatAvatar(M0);
            return;
        }
        ed7Var.setTitle(fi6.M0(2131744015, null));
        ed7 ed7Var2 = this.c0;
        if (ed7Var2.getSubtitleTextView() != null) {
            ed7Var2.getSubtitleTextView().setVisibility(8);
        }
        ed7 ed7Var3 = this.c0;
        ed7Var3.b = true;
        ed7Var3.setStoriesForceState(1);
        ArrayList arrayList = xa7Var.p0;
        if (arrayList != null) {
            this.c0.getAvatarImageView().j(qt5.f(uf4.x(arrayList, bm.a1(false), false, null, false), xa7Var.n0), "50_50", qt5.f(uf4.x(xa7Var.p0, 50, false, null, false), xa7Var.n0), "b1", 0, this.n);
            this.c0.setClipChildren(false);
            this.c0.getAvatarImageView().setScaleX(0.96f);
            this.c0.getAvatarImageView().setScaleY(0.96f);
        }
    }

    public final void m0() {
        TLRPC.ChatFull chatFull;
        if (this.e0 && (chatFull = this.a) != null && chatFull.can_view_stats) {
            s6 x = this.actionBar.x();
            ArrayList arrayList = x.e;
            if (arrayList != null) {
                arrayList.clear();
            }
            x.removeAllViews();
            x.a(0, R.drawable.ic_ab_other).e(1, R.drawable.msg_stats, fi6.M0(2131743114, null));
        }
    }

    public final void n0() {
        rt rtVar = this.S;
        rtVar.clear();
        this.I = -1;
        this.J = -1;
        this.K = -1;
        this.L = -1;
        this.M = -1;
        this.N = -1;
        this.P = -1;
        this.O = -1;
        this.R = 0;
        if (this.G && this.E) {
            bm.r(this.a0);
            if (this.b0.getVisibility() == 8) {
                this.U.animate().alpha(0.0f).setListener(new nx4((Object) this, (byte) 26));
                this.b0.setVisibility(0);
                this.b0.setAlpha(0.0f);
                this.b0.animate().alpha(1.0f).start();
            }
            int i = this.R;
            this.P = i;
            this.O = i + 1;
            this.R = i + 3;
            rtVar.add(Integer.valueOf(i + 2));
            if (this.r != null) {
                int i2 = this.R;
                this.M = i2;
                this.R = i2 + 2;
                rtVar.add(Integer.valueOf(i2 + 1));
            }
            if (this.s != null) {
                int i3 = this.R;
                this.N = i3;
                this.R = i3 + 2;
                rtVar.add(Integer.valueOf(i3 + 1));
            }
            ArrayList arrayList = this.y;
            if (!arrayList.isEmpty()) {
                int i4 = this.R;
                int i5 = i4 + 1;
                this.R = i5;
                this.I = i4;
                this.J = i5;
                int size = arrayList.size() + i5;
                this.K = size;
                this.Q = size;
                this.R = size + 2;
                rtVar.add(Integer.valueOf(size + 1));
                if (!this.W) {
                    int i6 = this.R;
                    this.R = i6 + 1;
                    this.L = i6;
                }
            }
        }
        gd7 gd7Var = this.d;
        if (gd7Var != null) {
            gd7Var.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        if (this.a != null) {
            j0();
            i0();
        } else {
            ij7.s1(this.currentAccount).e3(this.classGuid, this.b, true);
        }
        ov7.f(this.currentAccount).b(this, ov7.V);
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ov7.f(this.currentAccount).n(this, ov7.V);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        bm.Y2(getParentActivity(), this.classGuid);
        gd7 gd7Var = this.d;
        if (gd7Var != null) {
            gd7Var.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            ed7 ed7Var = this.c0;
            if (ed7Var != null) {
                ed7Var.i(vxb.u0(vxb.xj, getResourceProvider()), vxb.u0(vxb.yj, getResourceProvider()));
            }
            d0();
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    public id7(long j, xa7 xa7Var, boolean z) {
        super(null);
        this.w = new ir(15);
        this.y = new ArrayList();
        this.H = null;
        this.S = new rt(0);
        this.a0 = new dd7(this, (byte) 0);
        this.n = xa7Var;
        this.c = 0;
        this.b = j;
        this.a = getMessagesController().N0(j);
        this.e0 = z;
    }
}
