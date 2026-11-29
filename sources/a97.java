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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public class a97 extends e implements kp7 {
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
    public final st S;
    public t49 T;
    public LinearLayout U;
    public int V;
    public boolean W;
    public ImageReceiver X;
    public boolean Y;
    public boolean Z;
    public TLRPC.ChatFull a;
    public final e14 a0;
    public final long b;
    public FrameLayout b0;
    public final int c;
    public w87 c0;
    public y87 d;
    public og0 d0;
    public g44 e;
    public final boolean e0;
    public u99 f;
    public n4b f0;
    public v66 h;
    public final s67 n;
    public c4b r;
    public c4b s;
    public final ir w;
    public p4b x;
    public final ArrayList y;

    public a97(s67 s67Var) {
        super(null);
        long j;
        this.w = new ir(15);
        this.y = new ArrayList();
        this.H = null;
        this.S = new st(0);
        this.a0 = new e14(this, (byte) 29);
        this.n = s67Var;
        if (s67Var.k.fwd_from == null) {
            j = s67Var.x0();
            this.b = j;
            this.c = s67Var.e1();
        } else {
            j = -s67Var.Z0();
            this.b = j;
            this.c = s67Var.k.fwd_msg_id;
        }
        this.a = getMessagesController().O0(j);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(brb.U7));
        hashSet.add(Integer.valueOf(brb.T7));
        hashSet.add(Integer.valueOf(brb.S7));
        hashSet.add(Integer.valueOf(brb.R7));
        hashSet.add(Integer.valueOf(brb.Q7));
        hashSet.add(Integer.valueOf(brb.P7));
        hashSet.add(Integer.valueOf(brb.O7));
        hashSet.add(Integer.valueOf(brb.J7));
        hashSet.add(Integer.valueOf(brb.L6));
        hashSet.add(Integer.valueOf(brb.b7));
        hashSet.add(Integer.valueOf(brb.d7));
        hashSet.add(Integer.valueOf(brb.i6));
        hashSet.add(Integer.valueOf(brb.s8));
        hashSet.add(Integer.valueOf(brb.ik));
    }

    public final void c0() {
        u99 u99Var;
        u99 u99Var2;
        u99 u99Var3;
        u99 u99Var4;
        u99 u99Var5 = this.f;
        if (u99Var5 != null) {
            int childCount = u99Var5.getChildCount();
            int i = 0;
            int i2 = 0;
            while (true) {
                u99Var = this.f;
                if (i2 >= childCount) {
                    break;
                }
                j0(u99Var.getChildAt(i2));
                i2++;
            }
            int hiddenChildCount = u99Var.getHiddenChildCount();
            int i3 = 0;
            while (true) {
                u99Var2 = this.f;
                if (i3 >= hiddenChildCount) {
                    break;
                }
                j0(u99Var2.X(i3));
                i3++;
            }
            int cachedChildCount = u99Var2.getCachedChildCount();
            int i4 = 0;
            while (true) {
                u99Var3 = this.f;
                if (i4 >= cachedChildCount) {
                    break;
                }
                j0(u99Var3.Q(i4));
                i4++;
            }
            int attachedScrapChildCount = u99Var3.getAttachedScrapChildCount();
            while (true) {
                u99Var4 = this.f;
                if (i >= attachedScrapChildCount) {
                    break;
                }
                j0(u99Var4.P(i));
                i++;
            }
            u99Var4.getRecycledViewPool().a();
        }
        og0 og0Var = this.d0;
        if (og0Var != null) {
            og0Var.b = true;
        }
        w87 w87Var = this.c0;
        View subtitleTextView = w87Var == null ? null : w87Var.getSubtitleTextView();
        if (subtitleTextView instanceof yoa) {
            ((yoa) subtitleTextView).setLinkTextColor(brb.v0(brb.Gj, getResourceProvider()));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x02a9  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x02f2  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x02ac  */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View createView(Context context) {
        int i;
        CharSequence charSequence;
        w87 w87Var;
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        asb.h(brb.a7, getResourceProvider(), frameLayout);
        FrameLayout frameLayout2 = (FrameLayout) this.fragmentView;
        g44 g44Var = new g44(context, null);
        this.e = g44Var;
        g44Var.setText(nd6.M0(2131747866, null));
        this.e.setVisibility(8);
        LinearLayout linearLayout = new LinearLayout(context);
        this.U = linearLayout;
        linearLayout.setOrientation(1);
        t49 t49Var = new t49(context);
        this.T = t49Var;
        t49Var.setAutoRepeat(true);
        this.T.f(R.raw.statistic_preload, op7.E1, op7.E1, null);
        this.T.d();
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(hm.o());
        int i2 = brb.Fj;
        asb.X(textView, i2, getResourceProvider());
        textView.setTag(Integer.valueOf(i2));
        textView.setText(nd6.M0(2131748499, null));
        textView.setGravity(1);
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 15.0f);
        int i3 = brb.Gj;
        asb.X(textView2, i3, getResourceProvider());
        textView2.setTag(Integer.valueOf(i3));
        textView2.setText(nd6.M0(2131748498, null));
        textView2.setGravity(1);
        this.U.addView(this.T, dve.t(op7.E1, op7.E1, 1, 0, 0, 0, 20));
        this.U.addView(textView, dve.t(-2, -2, 1, 0, 0, 0, 10));
        this.U.addView(textView2, dve.r(-2, -2, 1));
        this.U.setAlpha(0.0f);
        frameLayout2.addView(this.U, dve.d(op7.O3, -2.0f, 17, 0.0f, 0.0f, 0.0f, 30.0f));
        u99 u99Var = new u99(context, getResourceProvider());
        this.f = u99Var;
        u99Var.t1();
        u99 u99Var2 = this.f;
        v66 v66Var = new v66(1, false);
        this.h = v66Var;
        u99Var2.setLayoutManager(v66Var);
        ((woa) this.f.getItemAnimator()).m = false;
        u99 u99Var3 = this.f;
        y87 y87Var = new y87(this, context);
        this.d = y87Var;
        u99Var3.setAdapter(y87Var);
        this.f.setVerticalScrollbarPosition(nd6.a0 ? 1 : 2);
        this.actionBar.setAdaptiveBackground(this.f);
        byte b = 14;
        this.f.setOnItemClickListener(new mh4(this, b));
        this.f.setOnItemLongClickListener(new lh6(this, b));
        this.f.setOnScrollListener(new wp2(this, (byte) 28));
        this.e.c();
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.b0 = frameLayout3;
        frameLayout3.addView(this.f, dve.c(-1.0f, -1));
        this.b0.addView(this.e, dve.c(-1.0f, -1));
        this.b0.setVisibility(8);
        frameLayout2.addView(this.b0, dve.c(-1.0f, -1));
        hm.d3(this.a0, 300L);
        m0();
        this.f.setEmptyView(this.e);
        this.c0 = new w87(this, context);
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.X = imageReceiver;
        imageReceiver.p0(this.c0);
        this.X.q0(hm.L(9.0f));
        this.Z = false;
        s67 s67Var = this.n;
        int i4 = 50;
        if (s67Var.w4()) {
            i = i3;
        } else {
            if (!s67Var.l5() && (s67.R3(s67Var.k) || s67Var.L3() || s67.K4(s67Var.k))) {
                String str = s67Var.Y4() ? s67Var.k.media.webpage.type : null;
                if (!"app".equals(str) && !"profile".equals(str) && !"article".equals(str) && (str == null || !str.startsWith("telegram_"))) {
                    TLRPC.PhotoSize w = ad4.w(s67Var.p0, 50, false, null, false);
                    TLRPC.PhotoSize w2 = ad4.w(s67Var.p0, hm.Y0(false), false, null, false);
                    if (w == w2) {
                        w2 = null;
                    }
                    if (w != null) {
                        this.Z = true;
                        this.Y = s67.K4(s67Var.k);
                        String r = ad4.r(null, w2);
                        if (s67Var.z0 || sr3.q(this.currentAccount).d(s67Var) || ad4.G(this.currentAccount).S(r)) {
                            int i5 = (s67Var.D != 1 || w2 == null) ? 0 : w2.size;
                            ImageReceiver imageReceiver2 = this.X;
                            ep5 f = ep5.f(w2, s67Var.n0);
                            ep5 f2 = ep5.f(w, s67Var.n0);
                            i = i3;
                            imageReceiver2.Z(f, "50_50", f2, "50_50", null, i5, null, this.n, 0);
                            if (TextUtils.isEmpty(s67Var.z)) {
                                charSequence = s67Var.z;
                            } else {
                                boolean isEmpty = TextUtils.isEmpty(s67Var.k.message);
                                CharSequence charSequence2 = s67Var.v;
                                if (isEmpty) {
                                    charSequence = charSequence2;
                                } else {
                                    if (charSequence2.length() > 150) {
                                        charSequence2 = charSequence2.subSequence(0, op7.f2);
                                    }
                                    charSequence = uw3.m(charSequence2, this.c0.getSubtitlePaint().getFontMetricsInt(), false, null, 0);
                                }
                            }
                            if (!s67.K4(s67Var.k) || s67.R3(s67Var.k)) {
                                w87Var = this.c0;
                                if (w87Var.getSubtitleTextView() != null) {
                                    w87Var.getSubtitleTextView().setVisibility(8);
                                }
                            } else {
                                this.c0.setSubtitle(charSequence);
                            }
                        } else {
                            this.X.a0(null, null, ep5.f(w, s67Var.n0), "50_50", null, this.n, 0);
                        }
                    }
                }
            }
            i = i3;
            if (TextUtils.isEmpty(s67Var.z)) {
            }
            if (s67.K4(s67Var.k)) {
            }
            w87Var = this.c0;
            if (w87Var.getSubtitleTextView() != null) {
            }
        }
        if (this.Z || s67Var.w4()) {
            this.c0.setRightAvatarPadding(-hm.L(3.0f));
        } else {
            i4 = 56;
        }
        this.actionBar.addView(this.c0, 0, dve.d(-2, -1.0f, 51, !this.inPreviewMode ? i4 : 0.0f, 0.0f, 40.0f, 0.0f));
        k0();
        this.c0.i(brb.v0(i2, getResourceProvider()), brb.v0(i, getResourceProvider()));
        View subtitleTextView = this.c0.getSubtitleTextView();
        if (subtitleTextView instanceof yoa) {
            ((yoa) subtitleTextView).setLinkTextColor(brb.v0(i, getResourceProvider()));
        }
        asb.l(this.actionBar, 1, brb.G6, getResourceProvider());
        asb.l(this.actionBar, 3, brb.z8, getResourceProvider());
        this.actionBar.setBackButtonDrawable(new ge0(false));
        this.actionBar.setActionBarMenuOnItemClick(new tn5(this, (byte) 11));
        this.c0.setOnClickListener(new fc5(this, (byte) 29));
        l0();
        return this.fragmentView;
    }

    public final boolean d0(s67 s67Var) {
        if (!s67Var.w4() || !(s67Var.l instanceof TL_stories.TL_storyItemDeleted)) {
            return false;
        }
        ht2.v(null, 2131744228, d41.b0(this), R.raw.story_bomb1, 36);
        return true;
    }

    @Override // kp7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == op7.T) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            if (this.a == null && chatFull.id == this.b) {
                k0();
                this.a = chatFull;
                i0();
                h0();
                l0();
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
                    tL_publicForwardStory.story.dialogId = fh3.n(tL_publicForwardStory.peer);
                    TL_stories.StoryItem storyItem = tL_publicForwardStory.story;
                    storyItem.messageId = storyItem.id;
                    s67 s67Var = new s67(this.currentAccount, storyItem);
                    s67Var.r0(false);
                    arrayList2.add(s67Var);
                } else if (publicForward2 instanceof TL_stats.TL_publicForwardMessage) {
                    arrayList2.add(new s67(this.currentAccount, ((TL_stats.TL_publicForwardMessage) publicForward2).message, false, true));
                }
            }
            g44 g44Var = this.e;
            if (g44Var != null) {
                g44Var.c();
            }
        }
        this.G = true;
        this.F = false;
        m0();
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
                    tL_publicForwardStory.story.dialogId = fh3.n(tL_publicForwardStory.peer);
                    TL_stories.StoryItem storyItem = tL_publicForwardStory.story;
                    storyItem.messageId = storyItem.id;
                    s67 s67Var = new s67(this.currentAccount, storyItem);
                    s67Var.r0(false);
                    arrayList2.add(s67Var);
                } else if (publicForward2 instanceof TL_stats.TL_publicForwardMessage) {
                    arrayList2.add(new s67(this.currentAccount, ((TL_stats.TL_publicForwardMessage) publicForward2).message, false, true));
                }
            }
            g44 g44Var = this.e;
            if (g44Var != null) {
                g44Var.c();
            }
        }
        this.G = true;
        this.F = false;
        m0();
    }

    public final void g0(TLObject tLObject, TLRPC.TL_error tL_error) {
        TL_stats.StatsGraph statsGraph;
        TL_stats.StatsGraph statsGraph2;
        this.E = true;
        if (tL_error != null) {
            m0();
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
        this.r = q4b.g0(statsGraph, nd6.M0(2131743150, null), 1, false);
        this.s = q4b.g0(statsGraph2, nd6.M0(2131746080, null), 2, false);
        c4b c4bVar = this.r;
        if (c4bVar == null || c4bVar.d.a.length > 5) {
            m0();
            return;
        }
        this.E = false;
        TL_stats.TL_loadAsyncGraph tL_loadAsyncGraph = new TL_stats.TL_loadAsyncGraph();
        c4b c4bVar2 = this.r;
        tL_loadAsyncGraph.token = c4bVar2.g;
        long[] jArr = c4bVar2.d.a;
        tL_loadAsyncGraph.x = jArr[jArr.length - 1];
        tL_loadAsyncGraph.flags |= 1;
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_loadAsyncGraph, new e85(this, this.r.g + "_" + tL_loadAsyncGraph.x, tL_loadAsyncGraph, (byte) 14), null, null, 0, this.a.stats_dc, 1, true), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        t10 t10Var = new t10(this, (byte) 11);
        w87 w87Var = this.c0;
        arrayList.add(new csb(w87Var != null ? w87Var.getTitleTextView() : null, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.Fj));
        w87 w87Var2 = this.c0;
        arrayList.add(new csb(brb.Gj, w87Var2 != null ? w87Var2.getSubtitleTextView() : null));
        arrayList.add(new csb(this.f, 0, new Class[]{ll6.class}, new String[]{"statusColor"}, (Drawable[]) null, t10Var, brb.y6));
        arrayList.add(new csb(this.f, 0, new Class[]{ll6.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, t10Var, brb.n6));
        arrayList.add(new csb(this.actionBar, TLObject.FLAG_31, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.G8));
        arrayList.add(new csb(this.actionBar, TLObject.FLAG_30, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.E8));
        arrayList.add(new csb(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.F8));
        q4b.n0(this.r, arrayList, t10Var);
        q4b.n0(this.s, arrayList, t10Var);
        return arrayList;
    }

    public final void h0() {
        if (this.F) {
            return;
        }
        byte b = 1;
        this.F = true;
        y87 y87Var = this.d;
        if (y87Var != null) {
            y87Var.f();
        }
        s67 s67Var = this.n;
        if (s67Var.w4()) {
            TL_stats.TL_getStoryPublicForwards tL_getStoryPublicForwards = new TL_stats.TL_getStoryPublicForwards();
            tL_getStoryPublicForwards.limit = 100;
            tL_getStoryPublicForwards.id = s67Var.l.id;
            tL_getStoryPublicForwards.peer = getMessagesController().k1(-this.b);
            String str = this.H;
            tL_getStoryPublicForwards.offset = str != null ? str : "";
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_getStoryPublicForwards, new u87(this, b), null, null, 0, this.a.stats_dc, 1, true), this.classGuid);
            return;
        }
        TL_stats.TL_getMessagePublicForwards tL_getMessagePublicForwards = new TL_stats.TL_getMessagePublicForwards();
        tL_getMessagePublicForwards.limit = 100;
        TLRPC.MessageFwdHeader messageFwdHeader = s67Var.k.fwd_from;
        if (messageFwdHeader != null) {
            tL_getMessagePublicForwards.msg_id = messageFwdHeader.saved_from_msg_id;
            tL_getMessagePublicForwards.channel = getMessagesController().i1(-s67Var.Z0());
        } else {
            tL_getMessagePublicForwards.msg_id = s67Var.e1();
            tL_getMessagePublicForwards.channel = getMessagesController().i1(-s67.B0(s67Var.k));
        }
        String str2 = this.H;
        tL_getMessagePublicForwards.offset = str2 != null ? str2 : "";
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_getMessagePublicForwards, new u87(this, (byte) 2), null, null, 0, this.a.stats_dc, 1, true), this.classGuid);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void i0() {
        TL_stats.TL_getMessageStats tL_getMessageStats;
        s67 s67Var = this.n;
        if (s67Var.w4()) {
            TL_stories.TL_stats_getStoryStats tL_stats_getStoryStats = new TL_stories.TL_stats_getStoryStats();
            tL_stats_getStoryStats.id = s67Var.l.id;
            tL_stats_getStoryStats.peer = getMessagesController().k1(-this.b);
            tL_getMessageStats = tL_stats_getStoryStats;
        } else {
            TL_stats.TL_getMessageStats tL_getMessageStats2 = new TL_stats.TL_getMessageStats();
            TLRPC.MessageFwdHeader messageFwdHeader = s67Var.k.fwd_from;
            if (messageFwdHeader != null) {
                tL_getMessageStats2.msg_id = messageFwdHeader.saved_from_msg_id;
                tL_getMessageStats2.channel = getMessagesController().i1(-s67Var.Z0());
                tL_getMessageStats = tL_getMessageStats2;
            } else {
                tL_getMessageStats2.msg_id = s67Var.e1();
                tL_getMessageStats2.channel = getMessagesController().i1(-s67.B0(s67Var.k));
                tL_getMessageStats = tL_getMessageStats2;
            }
        }
        getConnectionsManager().sendRequest(tL_getMessageStats, new u87(this, (byte) 0), null, null, 0, this.a.stats_dc, 1, true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public boolean isLightStatusBar() {
        return co2.h(brb.v0(brb.d6, getResourceProvider())) > 0.699999988079071d;
    }

    public final void j0(View view) {
        if (view instanceof ll6) {
            ll6 ll6Var = (ll6) view;
            int v0 = brb.v0(brb.y6, getResourceProvider());
            int v02 = brb.v0(brb.n6, getResourceProvider());
            ll6Var.P = true;
            ll6Var.I = v0;
            ll6Var.J = v02;
            ll6Var.d(0);
        } else if (view instanceof a4b) {
            ((a4b) view).d();
            asb.h(brb.d6, getResourceProvider(), view);
        } else {
            boolean z = view instanceof kfa;
            if (z && (view.getBackground() instanceof go2) && (((go2) view.getBackground()).a instanceof ColorDrawable)) {
                ((ColorDrawable) ((go2) view.getBackground()).a).setColor(brb.v0(brb.a7, getResourceProvider()));
                view.invalidate();
            } else if (z) {
                go2 go2Var = new go2(new ColorDrawable(brb.v0(brb.a7, getResourceProvider())), brb.W0(a.b, R.drawable.greydivider, brb.b7), 0, 0);
                go2Var.x = true;
                view.setBackground(go2Var);
            } else if (view instanceof ql1) {
                ((ql1) view).a();
            } else if (view instanceof z87) {
                int i = z87.d;
                ((z87) view).a();
                asb.h(brb.d6, getResourceProvider(), view);
            }
        }
        if (view instanceof y34) {
            asb.h(brb.d6, getResourceProvider(), view);
        }
    }

    public final void k0() {
        s67 s67Var = this.n;
        boolean w4 = s67Var.w4();
        w87 w87Var = this.c0;
        if (!w4) {
            w87Var.setTitle(nd6.M0(2131746792, null));
            TLRPC.Chat N0 = getMessagesController().N0(Long.valueOf(this.b));
            if (N0 == null || this.Z) {
                return;
            }
            this.c0.setChatAvatar(N0);
            return;
        }
        w87Var.setTitle(nd6.M0(2131744080, null));
        w87 w87Var2 = this.c0;
        if (w87Var2.getSubtitleTextView() != null) {
            w87Var2.getSubtitleTextView().setVisibility(8);
        }
        w87 w87Var3 = this.c0;
        w87Var3.b = true;
        w87Var3.setStoriesForceState(1);
        ArrayList arrayList = s67Var.p0;
        if (arrayList != null) {
            this.c0.getAvatarImageView().j(ep5.f(ad4.w(arrayList, hm.Y0(false), false, null, false), s67Var.n0), "50_50", ep5.f(ad4.w(s67Var.p0, 50, false, null, false), s67Var.n0), "b1", 0, this.n);
            this.c0.setClipChildren(false);
            this.c0.getAvatarImageView().setScaleX(0.96f);
            this.c0.getAvatarImageView().setScaleY(0.96f);
        }
    }

    public final void l0() {
        TLRPC.ChatFull chatFull;
        if (this.e0 && (chatFull = this.a) != null && chatFull.can_view_stats) {
            r6 u = this.actionBar.u();
            ArrayList arrayList = u.e;
            if (arrayList != null) {
                arrayList.clear();
            }
            u.removeAllViews();
            u.a(0, R.drawable.ic_ab_other).e(1, R.drawable.msg_stats, nd6.M0(2131743179, null));
        }
    }

    public final void m0() {
        st stVar = this.S;
        stVar.clear();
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
            hm.r(this.a0);
            if (this.b0.getVisibility() == 8) {
                this.U.animate().alpha(0.0f).setListener(new zb5(this, (byte) 19));
                this.b0.setVisibility(0);
                this.b0.setAlpha(0.0f);
                this.b0.animate().alpha(1.0f).start();
            }
            int i = this.R;
            this.P = i;
            this.O = i + 1;
            this.R = i + 3;
            stVar.add(Integer.valueOf(i + 2));
            if (this.r != null) {
                int i2 = this.R;
                this.M = i2;
                this.R = i2 + 2;
                stVar.add(Integer.valueOf(i2 + 1));
            }
            if (this.s != null) {
                int i3 = this.R;
                this.N = i3;
                this.R = i3 + 2;
                stVar.add(Integer.valueOf(i3 + 1));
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
                stVar.add(Integer.valueOf(size + 1));
                if (!this.W) {
                    int i6 = this.R;
                    this.R = i6 + 1;
                    this.L = i6;
                }
            }
        }
        y87 y87Var = this.d;
        if (y87Var != null) {
            y87Var.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        if (this.a != null) {
            i0();
            h0();
        } else {
            ye7.t1(this.currentAccount).f3(this.classGuid, this.b, true);
        }
        op7.f(this.currentAccount).b(this, op7.T);
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        op7.f(this.currentAccount).n(this, op7.T);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        hm.V2(getParentActivity(), this.classGuid);
        y87 y87Var = this.d;
        if (y87Var != null) {
            y87Var.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            w87 w87Var = this.c0;
            if (w87Var != null) {
                w87Var.i(brb.v0(brb.Fj, getResourceProvider()), brb.v0(brb.Gj, getResourceProvider()));
            }
            c0();
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    public a97(long j, s67 s67Var, boolean z) {
        super(null);
        this.w = new ir(15);
        this.y = new ArrayList();
        this.H = null;
        this.S = new st(0);
        this.a0 = new e14(this, (byte) 29);
        this.n = s67Var;
        this.c = 0;
        this.b = j;
        this.a = getMessagesController().O0(j);
        this.e0 = z;
    }
}
