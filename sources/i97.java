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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public class i97 extends e implements hq7 {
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
    public final rs S;
    public s59 T;
    public LinearLayout U;
    public int V;
    public boolean W;
    public ImageReceiver X;
    public boolean Y;
    public boolean Z;
    public TLRPC.ChatFull a;
    public final l04 a0;
    public final long b;
    public FrameLayout b0;
    public final int c;
    public e97 c0;
    public g97 d;
    public of0 d0;
    public n34 e;
    public final boolean e0;
    public ra9 f;
    public n5b f0;
    public e76 h;
    public final a77 n;
    public c5b r;
    public c5b s;
    public final iq w;
    public p5b x;
    public final ArrayList y;

    public i97(a77 a77Var) {
        super(null);
        long j;
        this.w = new iq(15);
        this.y = new ArrayList();
        this.H = null;
        this.S = new rs(0);
        this.a0 = new l04(this, (byte) 29);
        this.n = a77Var;
        if (a77Var.k.fwd_from == null) {
            j = a77Var.x0();
            this.b = j;
            this.c = a77Var.e1();
        } else {
            j = -a77Var.Z0();
            this.b = j;
            this.c = a77Var.k.fwd_msg_id;
        }
        this.a = getMessagesController().N0(j);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(xrb.U7));
        hashSet.add(Integer.valueOf(xrb.T7));
        hashSet.add(Integer.valueOf(xrb.S7));
        hashSet.add(Integer.valueOf(xrb.R7));
        hashSet.add(Integer.valueOf(xrb.Q7));
        hashSet.add(Integer.valueOf(xrb.P7));
        hashSet.add(Integer.valueOf(xrb.O7));
        hashSet.add(Integer.valueOf(xrb.J7));
        hashSet.add(Integer.valueOf(xrb.L6));
        hashSet.add(Integer.valueOf(xrb.b7));
        hashSet.add(Integer.valueOf(xrb.d7));
        hashSet.add(Integer.valueOf(xrb.i6));
        hashSet.add(Integer.valueOf(xrb.s8));
        hashSet.add(Integer.valueOf(xrb.ik));
    }

    public final void b0() {
        ra9 ra9Var;
        ra9 ra9Var2;
        ra9 ra9Var3;
        ra9 ra9Var4;
        ra9 ra9Var5 = this.f;
        if (ra9Var5 != null) {
            int childCount = ra9Var5.getChildCount();
            int i = 0;
            int i2 = 0;
            while (true) {
                ra9Var = this.f;
                if (i2 >= childCount) {
                    break;
                }
                i0(ra9Var.getChildAt(i2));
                i2++;
            }
            int hiddenChildCount = ra9Var.getHiddenChildCount();
            int i3 = 0;
            while (true) {
                ra9Var2 = this.f;
                if (i3 >= hiddenChildCount) {
                    break;
                }
                i0(ra9Var2.X(i3));
                i3++;
            }
            int cachedChildCount = ra9Var2.getCachedChildCount();
            int i4 = 0;
            while (true) {
                ra9Var3 = this.f;
                if (i4 >= cachedChildCount) {
                    break;
                }
                i0(ra9Var3.Q(i4));
                i4++;
            }
            int attachedScrapChildCount = ra9Var3.getAttachedScrapChildCount();
            while (true) {
                ra9Var4 = this.f;
                if (i >= attachedScrapChildCount) {
                    break;
                }
                i0(ra9Var4.P(i));
                i++;
            }
            ra9Var4.getRecycledViewPool().a();
        }
        of0 of0Var = this.d0;
        if (of0Var != null) {
            of0Var.b = true;
        }
        e97 e97Var = this.c0;
        View subtitleTextView = e97Var == null ? null : e97Var.getSubtitleTextView();
        if (subtitleTextView instanceof xpa) {
            ((xpa) subtitleTextView).setLinkTextColor(xrb.v0(xrb.Gj, getResourceProvider()));
        }
    }

    public final boolean c0(a77 a77Var) {
        if (!a77Var.w4() || !(a77Var.l instanceof TL_stories.TL_storyItemDeleted)) {
            return false;
        }
        ls2.u(null, 2131744252, e31.b0(this), R.raw.story_bomb1, 36);
        return true;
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
        e97 e97Var;
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        vsb.h(xrb.a7, getResourceProvider(), frameLayout);
        FrameLayout frameLayout2 = (FrameLayout) this.fragmentView;
        n34 n34Var = new n34(context, null);
        this.e = n34Var;
        n34Var.setText(xd6.M0(2131747890, null));
        this.e.setVisibility(8);
        LinearLayout linearLayout = new LinearLayout(context);
        this.U = linearLayout;
        linearLayout.setOrientation(1);
        s59 s59Var = new s59(context);
        this.T = s59Var;
        s59Var.setAutoRepeat(true);
        this.T.f(R.raw.statistic_preload, lq7.E1, lq7.E1, null);
        this.T.d();
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(hl.o());
        int i2 = xrb.Fj;
        vsb.X(textView, i2, getResourceProvider());
        textView.setTag(Integer.valueOf(i2));
        textView.setText(xd6.M0(2131748523, null));
        textView.setGravity(1);
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 15.0f);
        int i3 = xrb.Gj;
        vsb.X(textView2, i3, getResourceProvider());
        textView2.setTag(Integer.valueOf(i3));
        textView2.setText(xd6.M0(2131748522, null));
        textView2.setGravity(1);
        this.U.addView(this.T, rwe.t(lq7.E1, lq7.E1, 1, 0, 0, 0, 20));
        this.U.addView(textView, rwe.t(-2, -2, 1, 0, 0, 0, 10));
        this.U.addView(textView2, rwe.r(-2, -2, 1));
        this.U.setAlpha(0.0f);
        frameLayout2.addView(this.U, rwe.d(lq7.O3, -2.0f, 17, 0.0f, 0.0f, 0.0f, 30.0f));
        ra9 ra9Var = new ra9(context, getResourceProvider());
        this.f = ra9Var;
        ra9Var.u1();
        ra9 ra9Var2 = this.f;
        e76 e76Var = new e76(1, false);
        this.h = e76Var;
        ra9Var2.setLayoutManager(e76Var);
        ((vpa) this.f.getItemAnimator()).m = false;
        ra9 ra9Var3 = this.f;
        g97 g97Var = new g97(this, context);
        this.d = g97Var;
        ra9Var3.setAdapter(g97Var);
        this.f.setVerticalScrollbarPosition(xd6.a0 ? 1 : 2);
        this.actionBar.setAdaptiveBackground(this.f);
        this.f.setOnItemClickListener(new di4(this, (byte) 13));
        this.f.setOnItemLongClickListener(new fp6(this, (byte) 10));
        this.f.setOnScrollListener(new dp2(this, (byte) 27));
        this.e.c();
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.b0 = frameLayout3;
        frameLayout3.addView(this.f, rwe.c(-1.0f, -1));
        this.b0.addView(this.e, rwe.c(-1.0f, -1));
        this.b0.setVisibility(8);
        frameLayout2.addView(this.b0, rwe.c(-1.0f, -1));
        hl.e3(this.a0, 300L);
        l0();
        this.f.setEmptyView(this.e);
        this.c0 = new e97(this, context);
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.X = imageReceiver;
        imageReceiver.p0(this.c0);
        this.X.q0(hl.M(9.0f));
        this.Z = false;
        a77 a77Var = this.n;
        int i4 = 50;
        if (a77Var.w4()) {
            i = i3;
        } else {
            if (!a77Var.l5() && (a77.R3(a77Var.k) || a77Var.L3() || a77.K4(a77Var.k))) {
                String str = a77Var.Y4() ? a77Var.k.media.webpage.type : null;
                if (!"app".equals(str) && !"profile".equals(str) && !"article".equals(str) && (str == null || !str.startsWith("telegram_"))) {
                    TLRPC.PhotoSize x = zc4.x(a77Var.p0, 50, false, null, false);
                    TLRPC.PhotoSize x2 = zc4.x(a77Var.p0, hl.Z0(false), false, null, false);
                    if (x == x2) {
                        x2 = null;
                    }
                    if (x != null) {
                        this.Z = true;
                        this.Y = a77.K4(a77Var.k);
                        String s = zc4.s(null, x2);
                        if (a77Var.z0 || yq3.q(this.currentAccount).d(a77Var) || zc4.H(this.currentAccount).T(s)) {
                            int i5 = (a77Var.D != 1 || x2 == null) ? 0 : x2.size;
                            ImageReceiver imageReceiver2 = this.X;
                            mp5 f = mp5.f(x2, a77Var.n0);
                            mp5 f2 = mp5.f(x, a77Var.n0);
                            i = i3;
                            imageReceiver2.Z(f, "50_50", f2, "50_50", null, i5, null, this.n, 0);
                            if (TextUtils.isEmpty(a77Var.z)) {
                                charSequence = a77Var.z;
                            } else {
                                boolean isEmpty = TextUtils.isEmpty(a77Var.k.message);
                                CharSequence charSequence2 = a77Var.v;
                                if (isEmpty) {
                                    charSequence = charSequence2;
                                } else {
                                    if (charSequence2.length() > 150) {
                                        charSequence2 = charSequence2.subSequence(0, lq7.f2);
                                    }
                                    charSequence = bw3.m(charSequence2, this.c0.getSubtitlePaint().getFontMetricsInt(), false, null, 0);
                                }
                            }
                            if (!a77.K4(a77Var.k) || a77.R3(a77Var.k)) {
                                e97Var = this.c0;
                                if (e97Var.getSubtitleTextView() != null) {
                                    e97Var.getSubtitleTextView().setVisibility(8);
                                }
                            } else {
                                this.c0.setSubtitle(charSequence);
                            }
                        } else {
                            this.X.a0(null, null, mp5.f(x, a77Var.n0), "50_50", null, this.n, 0);
                        }
                    }
                }
            }
            i = i3;
            if (TextUtils.isEmpty(a77Var.z)) {
            }
            if (a77.K4(a77Var.k)) {
            }
            e97Var = this.c0;
            if (e97Var.getSubtitleTextView() != null) {
            }
        }
        if (this.Z || a77Var.w4()) {
            this.c0.setRightAvatarPadding(-hl.M(3.0f));
        } else {
            i4 = 56;
        }
        this.actionBar.addView(this.c0, 0, rwe.d(-2, -1.0f, 51, !this.inPreviewMode ? i4 : 0.0f, 0.0f, 40.0f, 0.0f));
        j0();
        this.c0.i(xrb.v0(i2, getResourceProvider()), xrb.v0(i, getResourceProvider()));
        View subtitleTextView = this.c0.getSubtitleTextView();
        if (subtitleTextView instanceof xpa) {
            ((xpa) subtitleTextView).setLinkTextColor(xrb.v0(i, getResourceProvider()));
        }
        vsb.l(this.actionBar, 1, xrb.G6, getResourceProvider());
        vsb.l(this.actionBar, 3, xrb.z8, getResourceProvider());
        this.actionBar.setBackButtonDrawable(new gd0(false));
        this.actionBar.setActionBarMenuOnItemClick(new co5(this, (byte) 11));
        this.c0.setOnClickListener(new uc5(this, (byte) 28));
        k0();
        return this.fragmentView;
    }

    public final /* synthetic */ void d0(TLObject tLObject, TLRPC.TL_error tL_error) {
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
            getMessagesController().c4(tL_publicForwards.chats, false);
            getMessagesController().j4(tL_publicForwards.users, false);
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
                    tL_publicForwardStory.story.dialogId = ig3.n(tL_publicForwardStory.peer);
                    TL_stories.StoryItem storyItem = tL_publicForwardStory.story;
                    storyItem.messageId = storyItem.id;
                    a77 a77Var = new a77(this.currentAccount, storyItem);
                    a77Var.r0(false);
                    arrayList2.add(a77Var);
                } else if (publicForward2 instanceof TL_stats.TL_publicForwardMessage) {
                    arrayList2.add(new a77(this.currentAccount, ((TL_stats.TL_publicForwardMessage) publicForward2).message, false, true));
                }
            }
            n34 n34Var = this.e;
            if (n34Var != null) {
                n34Var.c();
            }
        }
        this.G = true;
        this.F = false;
        l0();
    }

    @Override // hq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == lq7.T) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            if (this.a == null && chatFull.id == this.b) {
                j0();
                this.a = chatFull;
                h0();
                g0();
                k0();
            }
        }
    }

    public final /* synthetic */ void e0(TLObject tLObject, TLRPC.TL_error tL_error) {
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
            getMessagesController().c4(tL_publicForwards.chats, false);
            getMessagesController().j4(tL_publicForwards.users, false);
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
                    tL_publicForwardStory.story.dialogId = ig3.n(tL_publicForwardStory.peer);
                    TL_stories.StoryItem storyItem = tL_publicForwardStory.story;
                    storyItem.messageId = storyItem.id;
                    a77 a77Var = new a77(this.currentAccount, storyItem);
                    a77Var.r0(false);
                    arrayList2.add(a77Var);
                } else if (publicForward2 instanceof TL_stats.TL_publicForwardMessage) {
                    arrayList2.add(new a77(this.currentAccount, ((TL_stats.TL_publicForwardMessage) publicForward2).message, false, true));
                }
            }
            n34 n34Var = this.e;
            if (n34Var != null) {
                n34Var.c();
            }
        }
        this.G = true;
        this.F = false;
        l0();
    }

    public final void f0(TLObject tLObject, TLRPC.TL_error tL_error) {
        TL_stats.StatsGraph statsGraph;
        TL_stats.StatsGraph statsGraph2;
        this.E = true;
        if (tL_error != null) {
            l0();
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
        this.r = q5b.f0(statsGraph, xd6.M0(2131743174, null), 1, false);
        this.s = q5b.f0(statsGraph2, xd6.M0(2131746104, null), 2, false);
        c5b c5bVar = this.r;
        if (c5bVar == null || c5bVar.d.a.length > 5) {
            l0();
            return;
        }
        this.E = false;
        TL_stats.TL_loadAsyncGraph tL_loadAsyncGraph = new TL_stats.TL_loadAsyncGraph();
        c5b c5bVar2 = this.r;
        tL_loadAsyncGraph.token = c5bVar2.g;
        long[] jArr = c5bVar2.d.a;
        tL_loadAsyncGraph.x = jArr[jArr.length - 1];
        tL_loadAsyncGraph.flags |= 1;
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_loadAsyncGraph, new n85(this, this.r.g + "_" + tL_loadAsyncGraph.x, tL_loadAsyncGraph, (byte) 14), null, null, 0, this.a.stats_dc, 1, true), this.classGuid);
    }

    public final void g0() {
        if (this.F) {
            return;
        }
        byte b = 1;
        this.F = true;
        g97 g97Var = this.d;
        if (g97Var != null) {
            g97Var.f();
        }
        a77 a77Var = this.n;
        if (a77Var.w4()) {
            TL_stats.TL_getStoryPublicForwards tL_getStoryPublicForwards = new TL_stats.TL_getStoryPublicForwards();
            tL_getStoryPublicForwards.limit = 100;
            tL_getStoryPublicForwards.id = a77Var.l.id;
            tL_getStoryPublicForwards.peer = getMessagesController().j1(-this.b);
            String str = this.H;
            tL_getStoryPublicForwards.offset = str != null ? str : "";
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_getStoryPublicForwards, new c97(this, b), null, null, 0, this.a.stats_dc, 1, true), this.classGuid);
            return;
        }
        TL_stats.TL_getMessagePublicForwards tL_getMessagePublicForwards = new TL_stats.TL_getMessagePublicForwards();
        tL_getMessagePublicForwards.limit = 100;
        TLRPC.MessageFwdHeader messageFwdHeader = a77Var.k.fwd_from;
        if (messageFwdHeader != null) {
            tL_getMessagePublicForwards.msg_id = messageFwdHeader.saved_from_msg_id;
            tL_getMessagePublicForwards.channel = getMessagesController().h1(-a77Var.Z0());
        } else {
            tL_getMessagePublicForwards.msg_id = a77Var.e1();
            tL_getMessagePublicForwards.channel = getMessagesController().h1(-a77.B0(a77Var.k));
        }
        String str2 = this.H;
        tL_getMessagePublicForwards.offset = str2 != null ? str2 : "";
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_getMessagePublicForwards, new c97(this, (byte) 2), null, null, 0, this.a.stats_dc, 1, true), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        t00 t00Var = new t00(this, (byte) 11);
        e97 e97Var = this.c0;
        arrayList.add(new xsb(e97Var != null ? e97Var.getTitleTextView() : null, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.Fj));
        e97 e97Var2 = this.c0;
        arrayList.add(new xsb(xrb.Gj, e97Var2 != null ? e97Var2.getSubtitleTextView() : null));
        arrayList.add(new xsb(this.f, 0, new Class[]{ul6.class}, new String[]{"statusColor"}, (Drawable[]) null, t00Var, xrb.y6));
        arrayList.add(new xsb(this.f, 0, new Class[]{ul6.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, t00Var, xrb.n6));
        arrayList.add(new xsb(this.actionBar, TLObject.FLAG_31, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.G8));
        arrayList.add(new xsb(this.actionBar, TLObject.FLAG_30, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.E8));
        arrayList.add(new xsb(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.F8));
        q5b.m0(this.r, arrayList, t00Var);
        q5b.m0(this.s, arrayList, t00Var);
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void h0() {
        TL_stats.TL_getMessageStats tL_getMessageStats;
        a77 a77Var = this.n;
        if (a77Var.w4()) {
            TL_stories.TL_stats_getStoryStats tL_stats_getStoryStats = new TL_stories.TL_stats_getStoryStats();
            tL_stats_getStoryStats.id = a77Var.l.id;
            tL_stats_getStoryStats.peer = getMessagesController().j1(-this.b);
            tL_getMessageStats = tL_stats_getStoryStats;
        } else {
            TL_stats.TL_getMessageStats tL_getMessageStats2 = new TL_stats.TL_getMessageStats();
            TLRPC.MessageFwdHeader messageFwdHeader = a77Var.k.fwd_from;
            if (messageFwdHeader != null) {
                tL_getMessageStats2.msg_id = messageFwdHeader.saved_from_msg_id;
                tL_getMessageStats2.channel = getMessagesController().h1(-a77Var.Z0());
                tL_getMessageStats = tL_getMessageStats2;
            } else {
                tL_getMessageStats2.msg_id = a77Var.e1();
                tL_getMessageStats2.channel = getMessagesController().h1(-a77.B0(a77Var.k));
                tL_getMessageStats = tL_getMessageStats2;
            }
        }
        getConnectionsManager().sendRequest(tL_getMessageStats, new c97(this, (byte) 0), null, null, 0, this.a.stats_dc, 1, true);
    }

    public final void i0(View view) {
        if (view instanceof ul6) {
            ul6 ul6Var = (ul6) view;
            int v0 = xrb.v0(xrb.y6, getResourceProvider());
            int v02 = xrb.v0(xrb.n6, getResourceProvider());
            ul6Var.P = true;
            ul6Var.I = v0;
            ul6Var.J = v02;
            ul6Var.d(0);
        } else if (view instanceof a5b) {
            ((a5b) view).d();
            vsb.h(xrb.d6, getResourceProvider(), view);
        } else {
            boolean z = view instanceof kga;
            if (z && (view.getBackground() instanceof jn2) && (((jn2) view.getBackground()).a instanceof ColorDrawable)) {
                ((ColorDrawable) ((jn2) view.getBackground()).a).setColor(xrb.v0(xrb.a7, getResourceProvider()));
                view.invalidate();
            } else if (z) {
                jn2 jn2Var = new jn2(new ColorDrawable(xrb.v0(xrb.a7, getResourceProvider())), xrb.W0(a.b, R.drawable.greydivider, xrb.b7), 0, 0);
                jn2Var.x = true;
                view.setBackground(jn2Var);
            } else if (view instanceof sk1) {
                ((sk1) view).a();
            } else if (view instanceof h97) {
                int i = h97.d;
                ((h97) view).a();
                vsb.h(xrb.d6, getResourceProvider(), view);
            }
        }
        if (view instanceof f34) {
            vsb.h(xrb.d6, getResourceProvider(), view);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public boolean isLightStatusBar() {
        return fn2.h(xrb.v0(xrb.d6, getResourceProvider())) > 0.699999988079071d;
    }

    public final void j0() {
        a77 a77Var = this.n;
        boolean w4 = a77Var.w4();
        e97 e97Var = this.c0;
        if (!w4) {
            e97Var.setTitle(xd6.M0(2131746816, null));
            TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.b));
            if (M0 == null || this.Z) {
                return;
            }
            this.c0.setChatAvatar(M0);
            return;
        }
        e97Var.setTitle(xd6.M0(2131744104, null));
        e97 e97Var2 = this.c0;
        if (e97Var2.getSubtitleTextView() != null) {
            e97Var2.getSubtitleTextView().setVisibility(8);
        }
        e97 e97Var3 = this.c0;
        e97Var3.b = true;
        e97Var3.setStoriesForceState(1);
        ArrayList arrayList = a77Var.p0;
        if (arrayList != null) {
            this.c0.getAvatarImageView().j(mp5.f(zc4.x(arrayList, hl.Z0(false), false, null, false), a77Var.n0), "50_50", mp5.f(zc4.x(a77Var.p0, 50, false, null, false), a77Var.n0), "b1", 0, this.n);
            this.c0.setClipChildren(false);
            this.c0.getAvatarImageView().setScaleX(0.96f);
            this.c0.getAvatarImageView().setScaleY(0.96f);
        }
    }

    public final void k0() {
        TLRPC.ChatFull chatFull;
        if (this.e0 && (chatFull = this.a) != null && chatFull.can_view_stats) {
            r6 t = this.actionBar.t();
            ArrayList arrayList = t.e;
            if (arrayList != null) {
                arrayList.clear();
            }
            t.removeAllViews();
            t.a(0, R.drawable.ic_ab_other).e(1, R.drawable.msg_stats, xd6.M0(2131743203, null));
        }
    }

    public final void l0() {
        rs rsVar = this.S;
        rsVar.clear();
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
            hl.r(this.a0);
            if (this.b0.getVisibility() == 8) {
                this.U.animate().alpha(0.0f).setListener(new cf5((Object) this, (byte) 17));
                this.b0.setVisibility(0);
                this.b0.setAlpha(0.0f);
                this.b0.animate().alpha(1.0f).start();
            }
            int i = this.R;
            this.P = i;
            this.O = i + 1;
            this.R = i + 3;
            rsVar.add(Integer.valueOf(i + 2));
            if (this.r != null) {
                int i2 = this.R;
                this.M = i2;
                this.R = i2 + 2;
                rsVar.add(Integer.valueOf(i2 + 1));
            }
            if (this.s != null) {
                int i3 = this.R;
                this.N = i3;
                this.R = i3 + 2;
                rsVar.add(Integer.valueOf(i3 + 1));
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
                rsVar.add(Integer.valueOf(size + 1));
                if (!this.W) {
                    int i6 = this.R;
                    this.R = i6 + 1;
                    this.L = i6;
                }
            }
        }
        g97 g97Var = this.d;
        if (g97Var != null) {
            g97Var.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        if (this.a != null) {
            h0();
            g0();
        } else {
            ef7.s1(this.currentAccount).e3(this.classGuid, this.b, true);
        }
        lq7.f(this.currentAccount).b(this, lq7.T);
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        lq7.f(this.currentAccount).n(this, lq7.T);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        hl.W2(getParentActivity(), this.classGuid);
        g97 g97Var = this.d;
        if (g97Var != null) {
            g97Var.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            e97 e97Var = this.c0;
            if (e97Var != null) {
                e97Var.i(xrb.v0(xrb.Fj, getResourceProvider()), xrb.v0(xrb.Gj, getResourceProvider()));
            }
            b0();
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    public i97(long j, a77 a77Var, boolean z) {
        super(null);
        this.w = new iq(15);
        this.y = new ArrayList();
        this.H = null;
        this.S = new rs(0);
        this.a0 = new l04(this, (byte) 29);
        this.n = a77Var;
        this.c = 0;
        this.b = j;
        this.a = getMessagesController().N0(j);
        this.e0 = z;
    }
}
