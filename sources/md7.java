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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public class md7 extends e implements ov7 {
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
    public hb9 T;
    public LinearLayout U;
    public int V;
    public boolean W;
    public ImageReceiver X;
    public boolean Y;
    public boolean Z;
    public TLRPC.ChatFull a;
    public final hd7 a0;
    public final long b;
    public FrameLayout b0;
    public final int c;
    public id7 c0;
    public kd7 d;
    public wg0 d0;
    public c64 e;
    public final boolean e0;
    public eg9 f;
    public qbb f0;
    public ob6 h;
    public final bb7 n;
    public fbb r;
    public fbb s;
    public final ir w;
    public sbb x;
    public final ArrayList y;

    public md7(bb7 bb7Var) {
        super(null);
        long j;
        this.w = new ir(15);
        this.y = new ArrayList();
        this.H = null;
        this.S = new rt(0);
        this.a0 = new hd7(this, (byte) 0);
        this.n = bb7Var;
        if (bb7Var.k.fwd_from == null) {
            j = bb7Var.x0();
            this.b = j;
            this.c = bb7Var.f1();
        } else {
            j = -bb7Var.a1();
            this.b = j;
            this.c = bb7Var.k.fwd_msg_id;
        }
        this.a = getMessagesController().N0(j);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(eyb.O7));
        hashSet.add(Integer.valueOf(eyb.N7));
        hashSet.add(Integer.valueOf(eyb.M7));
        hashSet.add(Integer.valueOf(eyb.L7));
        hashSet.add(Integer.valueOf(eyb.K7));
        hashSet.add(Integer.valueOf(eyb.J7));
        hashSet.add(Integer.valueOf(eyb.I7));
        hashSet.add(Integer.valueOf(eyb.D7));
        hashSet.add(Integer.valueOf(eyb.F6));
        hashSet.add(Integer.valueOf(eyb.V6));
        hashSet.add(Integer.valueOf(eyb.X6));
        hashSet.add(Integer.valueOf(eyb.c6));
        hashSet.add(Integer.valueOf(eyb.m8));
        hashSet.add(Integer.valueOf(eyb.ak));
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
        id7 id7Var;
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        gzb.h(eyb.U6, getResourceProvider(), frameLayout);
        FrameLayout frameLayout2 = (FrameLayout) this.fragmentView;
        c64 c64Var = new c64(context, null);
        this.e = c64Var;
        c64Var.setText(ii6.M0(2131747813, null));
        this.e.setVisibility(8);
        LinearLayout linearLayout = new LinearLayout(context);
        this.U = linearLayout;
        byte b = 1;
        linearLayout.setOrientation(1);
        hb9 hb9Var = new hb9(context);
        this.T = hb9Var;
        hb9Var.setAutoRepeat(true);
        this.T.f(R.raw.statistic_preload, sv7.E1, sv7.E1, null);
        this.T.d();
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(bm.o());
        int i2 = eyb.xj;
        gzb.X(textView, i2, getResourceProvider());
        textView.setTag(Integer.valueOf(i2));
        textView.setText(ii6.M0(2131748495, null));
        textView.setGravity(1);
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 15.0f);
        int i3 = eyb.yj;
        gzb.X(textView2, i3, getResourceProvider());
        textView2.setTag(Integer.valueOf(i3));
        textView2.setText(ii6.M0(2131748494, null));
        textView2.setGravity(1);
        this.U.addView(this.T, j3f.t(sv7.E1, sv7.E1, 1, 0, 0, 0, 20));
        this.U.addView(textView, j3f.t(-2, -2, 1, 0, 0, 0, 10));
        this.U.addView(textView2, j3f.r(-2, -2, 1));
        this.U.setAlpha(0.0f);
        frameLayout2.addView(this.U, j3f.d(sv7.O3, -2.0f, 17, 0.0f, 0.0f, 0.0f, 30.0f));
        eg9 eg9Var = new eg9(context, getResourceProvider());
        this.f = eg9Var;
        eg9Var.y1();
        eg9 eg9Var2 = this.f;
        ob6 ob6Var = new ob6(1, false);
        this.h = ob6Var;
        eg9Var2.setLayoutManager(ob6Var);
        ((uva) this.f.getItemAnimator()).m = false;
        eg9 eg9Var3 = this.f;
        kd7 kd7Var = new kd7(this, context);
        this.d = kd7Var;
        eg9Var3.setAdapter(kd7Var);
        this.f.setVerticalScrollbarPosition(ii6.a0 ? 1 : 2);
        this.actionBar.setAdaptiveBackground(this.f);
        this.f.setOnItemClickListener(new al4(this, (byte) 14));
        this.f.setOnItemLongClickListener(new us6(this, (byte) 11));
        this.f.setOnScrollListener(new br2(this, (byte) 29));
        this.e.c();
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.b0 = frameLayout3;
        frameLayout3.addView(this.f, j3f.c(-1.0f, -1));
        this.b0.addView(this.e, j3f.c(-1.0f, -1));
        this.b0.setVisibility(8);
        frameLayout2.addView(this.b0, j3f.c(-1.0f, -1));
        bm.g3(this.a0, 300L);
        n0();
        this.f.setEmptyView(this.e);
        this.c0 = new id7(this, context);
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.X = imageReceiver;
        imageReceiver.p0(this.c0);
        this.X.q0(bm.M(9.0f));
        this.Z = false;
        bb7 bb7Var = this.n;
        int i4 = 50;
        if (bb7Var.y4()) {
            i = i3;
        } else {
            if (!bb7Var.q5() && (bb7.T3(bb7Var.k) || bb7Var.N3() || bb7.N4(bb7Var.k))) {
                String str = bb7Var.b5() ? bb7Var.k.media.webpage.type : null;
                if (!"app".equals(str) && !"profile".equals(str) && !"article".equals(str) && (str == null || !str.startsWith("telegram_"))) {
                    TLRPC.PhotoSize x = xf4.x(bb7Var.p0, 50, false, null, false);
                    TLRPC.PhotoSize x2 = xf4.x(bb7Var.p0, bm.a1(false), false, null, false);
                    if (x == x2) {
                        x2 = null;
                    }
                    if (x != null) {
                        this.Z = true;
                        this.Y = bb7.N4(bb7Var.k);
                        String s = xf4.s(null, x2);
                        if (bb7Var.z0 || lt3.q(this.currentAccount).d(bb7Var) || xf4.H(this.currentAccount).U(s)) {
                            int i5 = (bb7Var.D != 1 || x2 == null) ? 0 : x2.size;
                            ImageReceiver imageReceiver2 = this.X;
                            tt5 f = tt5.f(x2, bb7Var.n0);
                            tt5 f2 = tt5.f(x, bb7Var.n0);
                            i = i3;
                            imageReceiver2.Z(f, "50_50", f2, "50_50", null, i5, null, this.n, 0);
                            if (TextUtils.isEmpty(bb7Var.z)) {
                                charSequence = bb7Var.z;
                            } else {
                                boolean isEmpty = TextUtils.isEmpty(bb7Var.k.message);
                                CharSequence charSequence2 = bb7Var.v;
                                if (isEmpty) {
                                    charSequence = charSequence2;
                                } else {
                                    if (charSequence2.length() > 150) {
                                        charSequence2 = charSequence2.subSequence(0, sv7.f2);
                                    }
                                    charSequence = ry3.m(charSequence2, this.c0.getSubtitlePaint().getFontMetricsInt(), false, null, 0);
                                }
                            }
                            if (!bb7.N4(bb7Var.k) || bb7.T3(bb7Var.k)) {
                                id7Var = this.c0;
                                if (id7Var.getSubtitleTextView() != null) {
                                    id7Var.getSubtitleTextView().setVisibility(8);
                                }
                            } else {
                                this.c0.setSubtitle(charSequence);
                            }
                        } else {
                            this.X.a0(null, null, tt5.f(x, bb7Var.n0), "50_50", null, this.n, 0);
                        }
                    }
                }
            }
            i = i3;
            if (TextUtils.isEmpty(bb7Var.z)) {
            }
            if (bb7.N4(bb7Var.k)) {
            }
            id7Var = this.c0;
            if (id7Var.getSubtitleTextView() != null) {
            }
        }
        if (this.Z || bb7Var.y4()) {
            this.c0.setRightAvatarPadding(-bm.M(3.0f));
        } else {
            i4 = 56;
        }
        this.actionBar.addView(this.c0, 0, j3f.d(-2, -1.0f, 51, !this.inPreviewMode ? i4 : 0.0f, 0.0f, 40.0f, 0.0f));
        l0();
        this.c0.i(eyb.u0(i2, getResourceProvider()), eyb.u0(i, getResourceProvider()));
        View subtitleTextView = this.c0.getSubtitleTextView();
        if (subtitleTextView instanceof wva) {
            ((wva) subtitleTextView).setLinkTextColor(eyb.u0(i, getResourceProvider()));
        }
        gzb.l(this.actionBar, 1, eyb.A6, getResourceProvider());
        gzb.l(this.actionBar, 3, eyb.t8, getResourceProvider());
        this.actionBar.setBackButtonDrawable(new pe0(false));
        this.actionBar.setActionBarMenuOnItemClick(new oy5(this, (byte) 10));
        this.c0.setOnClickListener(new ec7(this, b));
        m0();
        return this.fragmentView;
    }

    public final void d0() {
        eg9 eg9Var;
        eg9 eg9Var2;
        eg9 eg9Var3;
        eg9 eg9Var4;
        eg9 eg9Var5 = this.f;
        if (eg9Var5 != null) {
            int childCount = eg9Var5.getChildCount();
            int i = 0;
            int i2 = 0;
            while (true) {
                eg9Var = this.f;
                if (i2 >= childCount) {
                    break;
                }
                k0(eg9Var.getChildAt(i2));
                i2++;
            }
            int hiddenChildCount = eg9Var.getHiddenChildCount();
            int i3 = 0;
            while (true) {
                eg9Var2 = this.f;
                if (i3 >= hiddenChildCount) {
                    break;
                }
                k0(eg9Var2.Y(i3));
                i3++;
            }
            int cachedChildCount = eg9Var2.getCachedChildCount();
            int i4 = 0;
            while (true) {
                eg9Var3 = this.f;
                if (i4 >= cachedChildCount) {
                    break;
                }
                k0(eg9Var3.R(i4));
                i4++;
            }
            int attachedScrapChildCount = eg9Var3.getAttachedScrapChildCount();
            while (true) {
                eg9Var4 = this.f;
                if (i >= attachedScrapChildCount) {
                    break;
                }
                k0(eg9Var4.Q(i));
                i++;
            }
            eg9Var4.getRecycledViewPool().a();
        }
        wg0 wg0Var = this.d0;
        if (wg0Var != null) {
            wg0Var.b = true;
        }
        id7 id7Var = this.c0;
        View subtitleTextView = id7Var == null ? null : id7Var.getSubtitleTextView();
        if (subtitleTextView instanceof wva) {
            ((wva) subtitleTextView).setLinkTextColor(eyb.u0(eyb.yj, getResourceProvider()));
        }
    }

    @Override // ov7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == sv7.V) {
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

    public final boolean e0(bb7 bb7Var) {
        if (!bb7Var.y4() || !(bb7Var.l instanceof TL_stories.TL_storyItemDeleted)) {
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
                    tL_publicForwardStory.story.dialogId = si3.n(tL_publicForwardStory.peer);
                    TL_stories.StoryItem storyItem = tL_publicForwardStory.story;
                    storyItem.messageId = storyItem.id;
                    bb7 bb7Var = new bb7(this.currentAccount, storyItem);
                    bb7Var.r0(false);
                    arrayList2.add(bb7Var);
                } else if (publicForward2 instanceof TL_stats.TL_publicForwardMessage) {
                    arrayList2.add(new bb7(this.currentAccount, ((TL_stats.TL_publicForwardMessage) publicForward2).message, false, true));
                }
            }
            c64 c64Var = this.e;
            if (c64Var != null) {
                c64Var.c();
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
                    tL_publicForwardStory.story.dialogId = si3.n(tL_publicForwardStory.peer);
                    TL_stories.StoryItem storyItem = tL_publicForwardStory.story;
                    storyItem.messageId = storyItem.id;
                    bb7 bb7Var = new bb7(this.currentAccount, storyItem);
                    bb7Var.r0(false);
                    arrayList2.add(bb7Var);
                } else if (publicForward2 instanceof TL_stats.TL_publicForwardMessage) {
                    arrayList2.add(new bb7(this.currentAccount, ((TL_stats.TL_publicForwardMessage) publicForward2).message, false, true));
                }
            }
            c64 c64Var = this.e;
            if (c64Var != null) {
                c64Var.c();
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
        id7 id7Var = this.c0;
        arrayList.add(new izb(id7Var != null ? id7Var.getTitleTextView() : null, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.xj));
        id7 id7Var2 = this.c0;
        arrayList.add(new izb(eyb.yj, id7Var2 != null ? id7Var2.getSubtitleTextView() : null));
        arrayList.add(new izb(this.f, 0, new Class[]{fq6.class}, new String[]{"statusColor"}, (Drawable[]) null, b20Var, eyb.s6));
        arrayList.add(new izb(this.f, 0, new Class[]{fq6.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, b20Var, eyb.h6));
        arrayList.add(new izb(this.actionBar, TLObject.FLAG_31, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.A8));
        arrayList.add(new izb(this.actionBar, TLObject.FLAG_30, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.y8));
        arrayList.add(new izb(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.z8));
        tbb.o0(this.r, arrayList, b20Var);
        tbb.o0(this.s, arrayList, b20Var);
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
        this.r = tbb.h0(statsGraph, ii6.M0(2131743085, null), 1, false);
        this.s = tbb.h0(statsGraph2, ii6.M0(2131746027, null), 2, false);
        fbb fbbVar = this.r;
        if (fbbVar == null || fbbVar.d.a.length > 5) {
            n0();
            return;
        }
        this.E = false;
        TL_stats.TL_loadAsyncGraph tL_loadAsyncGraph = new TL_stats.TL_loadAsyncGraph();
        fbb fbbVar2 = this.r;
        tL_loadAsyncGraph.token = fbbVar2.g;
        long[] jArr = fbbVar2.d.a;
        tL_loadAsyncGraph.x = jArr[jArr.length - 1];
        tL_loadAsyncGraph.flags |= 1;
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_loadAsyncGraph, new xc5(this, this.r.g + "_" + tL_loadAsyncGraph.x, tL_loadAsyncGraph, (byte) 14), null, null, 0, this.a.stats_dc, 1, true), this.classGuid);
    }

    public final void i0() {
        if (this.F) {
            return;
        }
        byte b = 1;
        this.F = true;
        kd7 kd7Var = this.d;
        if (kd7Var != null) {
            kd7Var.f();
        }
        bb7 bb7Var = this.n;
        if (bb7Var.y4()) {
            TL_stats.TL_getStoryPublicForwards tL_getStoryPublicForwards = new TL_stats.TL_getStoryPublicForwards();
            tL_getStoryPublicForwards.limit = 100;
            tL_getStoryPublicForwards.id = bb7Var.l.id;
            tL_getStoryPublicForwards.peer = getMessagesController().j1(-this.b);
            String str = this.H;
            tL_getStoryPublicForwards.offset = str != null ? str : "";
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_getStoryPublicForwards, new fd7(this, b), null, null, 0, this.a.stats_dc, 1, true), this.classGuid);
            return;
        }
        TL_stats.TL_getMessagePublicForwards tL_getMessagePublicForwards = new TL_stats.TL_getMessagePublicForwards();
        tL_getMessagePublicForwards.limit = 100;
        TLRPC.MessageFwdHeader messageFwdHeader = bb7Var.k.fwd_from;
        if (messageFwdHeader != null) {
            tL_getMessagePublicForwards.msg_id = messageFwdHeader.saved_from_msg_id;
            tL_getMessagePublicForwards.channel = getMessagesController().h1(-bb7Var.a1());
        } else {
            tL_getMessagePublicForwards.msg_id = bb7Var.f1();
            tL_getMessagePublicForwards.channel = getMessagesController().h1(-bb7.B0(bb7Var.k));
        }
        String str2 = this.H;
        tL_getMessagePublicForwards.offset = str2 != null ? str2 : "";
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_getMessagePublicForwards, new fd7(this, (byte) 2), null, null, 0, this.a.stats_dc, 1, true), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public boolean isLightStatusBar() {
        return hp2.h(eyb.u0(eyb.X5, getResourceProvider())) > 0.699999988079071d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void j0() {
        TL_stats.TL_getMessageStats tL_getMessageStats;
        bb7 bb7Var = this.n;
        if (bb7Var.y4()) {
            TL_stories.TL_stats_getStoryStats tL_stats_getStoryStats = new TL_stories.TL_stats_getStoryStats();
            tL_stats_getStoryStats.id = bb7Var.l.id;
            tL_stats_getStoryStats.peer = getMessagesController().j1(-this.b);
            tL_getMessageStats = tL_stats_getStoryStats;
        } else {
            TL_stats.TL_getMessageStats tL_getMessageStats2 = new TL_stats.TL_getMessageStats();
            TLRPC.MessageFwdHeader messageFwdHeader = bb7Var.k.fwd_from;
            if (messageFwdHeader != null) {
                tL_getMessageStats2.msg_id = messageFwdHeader.saved_from_msg_id;
                tL_getMessageStats2.channel = getMessagesController().h1(-bb7Var.a1());
                tL_getMessageStats = tL_getMessageStats2;
            } else {
                tL_getMessageStats2.msg_id = bb7Var.f1();
                tL_getMessageStats2.channel = getMessagesController().h1(-bb7.B0(bb7Var.k));
                tL_getMessageStats = tL_getMessageStats2;
            }
        }
        getConnectionsManager().sendRequest(tL_getMessageStats, new fd7(this, (byte) 0), null, null, 0, this.a.stats_dc, 1, true);
    }

    public final void k0(View view) {
        if (view instanceof fq6) {
            fq6 fq6Var = (fq6) view;
            int u0 = eyb.u0(eyb.s6, getResourceProvider());
            int u02 = eyb.u0(eyb.h6, getResourceProvider());
            fq6Var.P = true;
            fq6Var.I = u0;
            fq6Var.J = u02;
            fq6Var.d(0);
        } else if (view instanceof dbb) {
            ((dbb) view).d();
            gzb.h(eyb.X5, getResourceProvider(), view);
        } else {
            boolean z = view instanceof ama;
            if (z && (view.getBackground() instanceof lp2) && (((lp2) view.getBackground()).a instanceof ColorDrawable)) {
                ((ColorDrawable) ((lp2) view.getBackground()).a).setColor(eyb.u0(eyb.U6, getResourceProvider()));
                view.invalidate();
            } else if (z) {
                lp2 lp2Var = new lp2(new ColorDrawable(eyb.u0(eyb.U6, getResourceProvider())), eyb.W0(a.b, R.drawable.greydivider, eyb.V6), 0, 0);
                lp2Var.x = true;
                view.setBackground(lp2Var);
            } else if (view instanceof cm1) {
                ((cm1) view).a();
            } else if (view instanceof ld7) {
                int i = ld7.d;
                ((ld7) view).a();
                gzb.h(eyb.X5, getResourceProvider(), view);
            }
        }
        if (view instanceof u54) {
            gzb.h(eyb.X5, getResourceProvider(), view);
        }
    }

    public final void l0() {
        bb7 bb7Var = this.n;
        boolean y4 = bb7Var.y4();
        id7 id7Var = this.c0;
        if (!y4) {
            id7Var.setTitle(ii6.M0(2131746739, null));
            TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.b));
            if (M0 == null || this.Z) {
                return;
            }
            this.c0.setChatAvatar(M0);
            return;
        }
        id7Var.setTitle(ii6.M0(2131744015, null));
        id7 id7Var2 = this.c0;
        if (id7Var2.getSubtitleTextView() != null) {
            id7Var2.getSubtitleTextView().setVisibility(8);
        }
        id7 id7Var3 = this.c0;
        id7Var3.b = true;
        id7Var3.setStoriesForceState(1);
        ArrayList arrayList = bb7Var.p0;
        if (arrayList != null) {
            this.c0.getAvatarImageView().j(tt5.f(xf4.x(arrayList, bm.a1(false), false, null, false), bb7Var.n0), "50_50", tt5.f(xf4.x(bb7Var.p0, 50, false, null, false), bb7Var.n0), "b1", 0, this.n);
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
            x.a(0, R.drawable.ic_ab_other).e(1, R.drawable.msg_stats, ii6.M0(2131743114, null));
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
                this.U.animate().alpha(0.0f).setListener(new qx4((Object) this, (byte) 26));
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
        kd7 kd7Var = this.d;
        if (kd7Var != null) {
            kd7Var.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        if (this.a != null) {
            j0();
            i0();
        } else {
            mj7.s1(this.currentAccount).e3(this.classGuid, this.b, true);
        }
        sv7.f(this.currentAccount).b(this, sv7.V);
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        sv7.f(this.currentAccount).n(this, sv7.V);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        bm.Y2(getParentActivity(), this.classGuid);
        kd7 kd7Var = this.d;
        if (kd7Var != null) {
            kd7Var.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            id7 id7Var = this.c0;
            if (id7Var != null) {
                id7Var.i(eyb.u0(eyb.xj, getResourceProvider()), eyb.u0(eyb.yj, getResourceProvider()));
            }
            d0();
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    public md7(long j, bb7 bb7Var, boolean z) {
        super(null);
        this.w = new ir(15);
        this.y = new ArrayList();
        this.H = null;
        this.S = new rt(0);
        this.a0 = new hd7(this, (byte) 0);
        this.n = bb7Var;
        this.c = 0;
        this.b = j;
        this.a = getMessagesController().N0(j);
        this.e0 = z;
    }
}
