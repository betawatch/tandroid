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
import org.telegram.tlgen.TLMethod_stats_getMessagePublicForwards;
import org.telegram.tlgen.TLMethod_stats_getMessageStats;
import org.telegram.tlgen.TLMethod_stats_getStoryPublicForwards;
import org.telegram.tlgen.TLMethod_stats_getStoryStats;
import org.telegram.tlgen.TLMethod_stats_loadAsyncGraph;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public class bk7 extends e implements r28 {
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
    public final tu V;
    public yi9 W;
    public LinearLayout X;
    public int Y;
    public boolean Z;
    public TLRPC.ChatFull a;
    public ImageReceiver a0;
    public final long b;
    public boolean b0;
    public final int c;
    public boolean c0;
    public zj7 d;
    public final vj7 d0;
    public aa4 e;
    public FrameLayout e0;
    public un9 f;
    public xj7 f0;
    public ii0 g0;
    public bi6 h;
    public final boolean h0;
    public kkb i0;
    public final qh7 n;
    public zjb r;
    public zjb s;
    public final js w;
    public lz x;
    public final ArrayList y;

    public bk7(qh7 qh7Var) {
        super(null);
        long j;
        this.w = new js(15);
        this.y = new ArrayList();
        this.K = null;
        this.V = new tu(0);
        this.d0 = new vj7(this, (byte) 0);
        this.n = qh7Var;
        if (qh7Var.k.fwd_from == null) {
            j = qh7Var.y0();
            this.b = j;
            this.c = qh7Var.i1();
        } else {
            j = -qh7Var.d1();
            this.b = j;
            this.c = qh7Var.k.fwd_msg_id;
        }
        this.a = getMessagesController().P0(j);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(d7c.O7));
        hashSet.add(Integer.valueOf(d7c.N7));
        hashSet.add(Integer.valueOf(d7c.M7));
        hashSet.add(Integer.valueOf(d7c.L7));
        hashSet.add(Integer.valueOf(d7c.K7));
        hashSet.add(Integer.valueOf(d7c.J7));
        hashSet.add(Integer.valueOf(d7c.I7));
        hashSet.add(Integer.valueOf(d7c.D7));
        hashSet.add(Integer.valueOf(d7c.F6));
        hashSet.add(Integer.valueOf(d7c.V6));
        hashSet.add(Integer.valueOf(d7c.X6));
        hashSet.add(Integer.valueOf(d7c.c6));
        hashSet.add(Integer.valueOf(d7c.m8));
        hashSet.add(Integer.valueOf(d7c.ak));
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
        xj7 xj7Var;
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        f8c.h(d7c.U6, getResourceProvider(), frameLayout);
        FrameLayout frameLayout2 = (FrameLayout) this.fragmentView;
        aa4 aa4Var = new aa4(context, null);
        this.e = aa4Var;
        aa4Var.setText(uo6.M0(2131747736, null));
        this.e.setVisibility(8);
        LinearLayout linearLayout = new LinearLayout(context);
        this.X = linearLayout;
        linearLayout.setOrientation(1);
        yi9 yi9Var = new yi9(context);
        this.W = yi9Var;
        yi9Var.setAutoRepeat(true);
        this.W.f(R.raw.statistic_preload, v28.E1, v28.E1, null);
        this.W.d();
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(cn.o());
        int i2 = d7c.xj;
        f8c.X(textView, i2, getResourceProvider());
        textView.setTag(Integer.valueOf(i2));
        textView.setText(uo6.M0(2131748416, null));
        textView.setGravity(1);
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 15.0f);
        int i3 = d7c.yj;
        f8c.X(textView2, i3, getResourceProvider());
        textView2.setTag(Integer.valueOf(i3));
        textView2.setText(uo6.M0(2131748415, null));
        textView2.setGravity(1);
        this.X.addView(this.W, eff.t(v28.E1, v28.E1, 1, 0, 0, 0, 20));
        this.X.addView(textView, eff.t(-2, -2, 1, 0, 0, 0, 10));
        this.X.addView(textView2, eff.r(-2, -2, 1));
        this.X.setAlpha(0.0f);
        frameLayout2.addView(this.X, eff.d(v28.P3, -2.0f, 17, 0.0f, 0.0f, 0.0f, 30.0f));
        un9 un9Var = new un9(context, getResourceProvider());
        this.f = un9Var;
        un9Var.z1();
        un9 un9Var2 = this.f;
        byte b = 0;
        bi6 bi6Var = new bi6(1, false);
        this.h = bi6Var;
        un9Var2.setLayoutManager(bi6Var);
        ((o4b) this.f.getItemAnimator()).m = false;
        un9 un9Var3 = this.f;
        zj7 zj7Var = new zj7(this, context);
        this.d = zj7Var;
        un9Var3.setAdapter(zj7Var);
        this.f.setVerticalScrollbarPosition(uo6.a0 ? 1 : 2);
        this.actionBar.setAdaptiveBackground(this.f);
        byte b2 = 15;
        this.f.setOnItemClickListener(new cp4(this, b2));
        this.f.setOnItemLongClickListener(new gs6(this, b2));
        this.f.setOnScrollListener(new wj7(this, b));
        this.e.c();
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.e0 = frameLayout3;
        frameLayout3.addView(this.f, eff.c(-1.0f, -1));
        this.e0.addView(this.e, eff.c(-1.0f, -1));
        this.e0.setVisibility(8);
        frameLayout2.addView(this.e0, eff.c(-1.0f, -1));
        cn.h3(this.d0, 300L);
        t0();
        this.f.setEmptyView(this.e);
        this.f0 = new xj7(this, context);
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.a0 = imageReceiver;
        imageReceiver.o0(this.f0);
        this.a0.p0(cn.M(9.0f));
        this.c0 = false;
        qh7 qh7Var = this.n;
        int i4 = 50;
        if (qh7Var.I4()) {
            i = i3;
        } else {
            if (!qh7Var.A5() && (qh7.d4(qh7Var.k) || qh7Var.X3() || qh7.X4(qh7Var.k))) {
                String str = qh7Var.l5() ? qh7Var.k.media.webpage.type : null;
                if (!"app".equals(str) && !"profile".equals(str) && !"article".equals(str) && (str == null || !str.startsWith("telegram_"))) {
                    TLRPC.PhotoSize y = mk4.y(qh7Var.p0, 50, false, null, false);
                    TLRPC.PhotoSize y2 = mk4.y(qh7Var.p0, cn.b1(false), false, null, false);
                    if (y == y2) {
                        y2 = null;
                    }
                    if (y != null) {
                        this.c0 = true;
                        this.b0 = qh7.X4(qh7Var.k);
                        String t = mk4.t(null, y2);
                        if (qh7Var.z0 || gx3.q(this.currentAccount).d(qh7Var) || mk4.I(this.currentAccount).V(t)) {
                            int i5 = (qh7Var.D != 1 || y2 == null) ? 0 : y2.size;
                            ImageReceiver imageReceiver2 = this.a0;
                            tz5 f = tz5.f(y2, qh7Var.n0);
                            tz5 f2 = tz5.f(y, qh7Var.n0);
                            i = i3;
                            imageReceiver2.Y(f, "50_50", f2, "50_50", null, i5, null, this.n, 0);
                            if (TextUtils.isEmpty(qh7Var.z)) {
                                charSequence = qh7Var.z;
                            } else {
                                boolean isEmpty = TextUtils.isEmpty(qh7Var.k.message);
                                CharSequence charSequence2 = qh7Var.v;
                                if (isEmpty) {
                                    charSequence = charSequence2;
                                } else {
                                    if (charSequence2.length() > 150) {
                                        charSequence2 = charSequence2.subSequence(0, v28.f2);
                                    }
                                    charSequence = s24.m(charSequence2, this.f0.getSubtitlePaint().getFontMetricsInt(), false, null, 0);
                                }
                            }
                            if (!qh7.X4(qh7Var.k) || qh7.d4(qh7Var.k)) {
                                xj7Var = this.f0;
                                if (xj7Var.getSubtitleTextView() != null) {
                                    xj7Var.getSubtitleTextView().setVisibility(8);
                                }
                            } else {
                                this.f0.setSubtitle(charSequence);
                            }
                        } else {
                            this.a0.Z(null, null, tz5.f(y, qh7Var.n0), "50_50", null, this.n, 0);
                        }
                    }
                }
            }
            i = i3;
            if (TextUtils.isEmpty(qh7Var.z)) {
            }
            if (qh7.X4(qh7Var.k)) {
            }
            xj7Var = this.f0;
            if (xj7Var.getSubtitleTextView() != null) {
            }
        }
        if (this.c0 || qh7Var.I4()) {
            this.f0.setRightAvatarPadding(-cn.M(3.0f));
        } else {
            i4 = 56;
        }
        this.actionBar.addView(this.f0, 0, eff.d(-2, -1.0f, 51, !this.inPreviewMode ? i4 : 0.0f, 0.0f, 40.0f, 0.0f));
        r0();
        this.f0.i(d7c.u0(i2, getResourceProvider()), d7c.u0(i, getResourceProvider()));
        View subtitleTextView = this.f0.getSubtitleTextView();
        if (subtitleTextView instanceof q4b) {
            ((q4b) subtitleTextView).setLinkTextColor(d7c.u0(i, getResourceProvider()));
        }
        f8c.l(this.actionBar, 1, d7c.A6, getResourceProvider());
        f8c.l(this.actionBar, 3, d7c.t8, getResourceProvider());
        this.actionBar.setBackButtonDrawable(new ag0(false));
        this.actionBar.setActionBarMenuOnItemClick(new y46(this, (byte) 10));
        this.f0.setOnClickListener(new tw6(this, (byte) 4));
        s0();
        return this.fragmentView;
    }

    @Override // r28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v28.V) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            if (this.a == null && chatFull.id == this.b) {
                r0();
                this.a = chatFull;
                p0();
                o0();
                s0();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        m30 m30Var = new m30(this, (byte) 11);
        xj7 xj7Var = this.f0;
        arrayList.add(new h8c(xj7Var != null ? xj7Var.getTitleTextView() : null, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.xj));
        xj7 xj7Var2 = this.f0;
        arrayList.add(new h8c(d7c.yj, xj7Var2 != null ? xj7Var2.getSubtitleTextView() : null));
        arrayList.add(new h8c(this.f, 0, new Class[]{ww6.class}, new String[]{"statusColor"}, (Drawable[]) null, m30Var, d7c.s6));
        arrayList.add(new h8c(this.f, 0, new Class[]{ww6.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, m30Var, d7c.h6));
        arrayList.add(new h8c(this.actionBar, TLObject.FLAG_31, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.A8));
        arrayList.add(new h8c(this.actionBar, TLObject.FLAG_30, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.y8));
        arrayList.add(new h8c(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.z8));
        mkb.v0(this.r, arrayList, m30Var);
        mkb.v0(this.s, arrayList, m30Var);
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public boolean isLightStatusBar() {
        return mr2.h(d7c.u0(d7c.X5, getResourceProvider())) > 0.699999988079071d;
    }

    public final void j0() {
        un9 un9Var;
        un9 un9Var2;
        un9 un9Var3;
        un9 un9Var4;
        un9 un9Var5 = this.f;
        if (un9Var5 != null) {
            int childCount = un9Var5.getChildCount();
            int i = 0;
            int i2 = 0;
            while (true) {
                un9Var = this.f;
                if (i2 >= childCount) {
                    break;
                }
                q0(un9Var.getChildAt(i2));
                i2++;
            }
            int hiddenChildCount = un9Var.getHiddenChildCount();
            int i3 = 0;
            while (true) {
                un9Var2 = this.f;
                if (i3 >= hiddenChildCount) {
                    break;
                }
                q0(un9Var2.Z(i3));
                i3++;
            }
            int cachedChildCount = un9Var2.getCachedChildCount();
            int i4 = 0;
            while (true) {
                un9Var3 = this.f;
                if (i4 >= cachedChildCount) {
                    break;
                }
                q0(un9Var3.S(i4));
                i4++;
            }
            int attachedScrapChildCount = un9Var3.getAttachedScrapChildCount();
            while (true) {
                un9Var4 = this.f;
                if (i >= attachedScrapChildCount) {
                    break;
                }
                q0(un9Var4.R(i));
                i++;
            }
            un9Var4.getRecycledViewPool().a();
        }
        ii0 ii0Var = this.g0;
        if (ii0Var != null) {
            ii0Var.b = true;
        }
        xj7 xj7Var = this.f0;
        View subtitleTextView = xj7Var == null ? null : xj7Var.getSubtitleTextView();
        if (subtitleTextView instanceof q4b) {
            ((q4b) subtitleTextView).setLinkTextColor(d7c.u0(d7c.yj, getResourceProvider()));
        }
    }

    public final boolean k0(qh7 qh7Var) {
        if (!qh7Var.I4() || !(qh7Var.l instanceof TL_stories.TL_storyItemDeleted)) {
            return false;
        }
        yw2.v(null, 2131744056, b61.b0(this), R.raw.story_bomb1, 36);
        return true;
    }

    public final /* synthetic */ void l0(TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tL_error == null) {
            TL_stats.TL_publicForwards tL_publicForwards = (TL_stats.TL_publicForwards) tLObject;
            if ((tL_publicForwards.flags & 1) != 0) {
                this.K = tL_publicForwards.next_offset;
            } else {
                this.K = null;
            }
            int i = tL_publicForwards.count;
            if (i != 0) {
                this.Y = i;
            } else if (this.Y == 0) {
                this.Y = tL_publicForwards.forwards.size();
            }
            this.Z = this.K == null;
            getMessagesController().i4(tL_publicForwards.chats, false);
            getMessagesController().p4(tL_publicForwards.users, false);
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
                    tL_publicForwardStory.story.dialogId = im3.n(tL_publicForwardStory.peer);
                    TL_stories.StoryItem storyItem = tL_publicForwardStory.story;
                    storyItem.messageId = storyItem.id;
                    qh7 qh7Var = new qh7(this.currentAccount, storyItem);
                    qh7Var.s0(false);
                    arrayList2.add(qh7Var);
                } else if (publicForward2 instanceof TL_stats.TL_publicForwardMessage) {
                    arrayList2.add(new qh7(this.currentAccount, ((TL_stats.TL_publicForwardMessage) publicForward2).message, false, true));
                }
            }
            aa4 aa4Var = this.e;
            if (aa4Var != null) {
                aa4Var.c();
            }
        }
        this.J = true;
        this.I = false;
        t0();
    }

    public final /* synthetic */ void m0(TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tL_error == null) {
            TL_stats.TL_publicForwards tL_publicForwards = (TL_stats.TL_publicForwards) tLObject;
            if ((tL_publicForwards.flags & 1) != 0) {
                this.K = tL_publicForwards.next_offset;
            } else {
                this.K = null;
            }
            int i = tL_publicForwards.count;
            if (i != 0) {
                this.Y = i;
            } else if (this.Y == 0) {
                this.Y = tL_publicForwards.forwards.size();
            }
            this.Z = this.K == null;
            getMessagesController().i4(tL_publicForwards.chats, false);
            getMessagesController().p4(tL_publicForwards.users, false);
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
                    tL_publicForwardStory.story.dialogId = im3.n(tL_publicForwardStory.peer);
                    TL_stories.StoryItem storyItem = tL_publicForwardStory.story;
                    storyItem.messageId = storyItem.id;
                    qh7 qh7Var = new qh7(this.currentAccount, storyItem);
                    qh7Var.s0(false);
                    arrayList2.add(qh7Var);
                } else if (publicForward2 instanceof TL_stats.TL_publicForwardMessage) {
                    arrayList2.add(new qh7(this.currentAccount, ((TL_stats.TL_publicForwardMessage) publicForward2).message, false, true));
                }
            }
            aa4 aa4Var = this.e;
            if (aa4Var != null) {
                aa4Var.c();
            }
        }
        this.J = true;
        this.I = false;
        t0();
    }

    public final void n0(TLObject tLObject, TLRPC.TL_error tL_error) {
        TL_stats.StatsGraph statsGraph;
        TL_stats.StatsGraph statsGraph2;
        this.H = true;
        if (tL_error != null) {
            t0();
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
        this.r = mkb.n0(statsGraph, uo6.M0(2131742976, null), 1, false);
        this.s = mkb.n0(statsGraph2, uo6.M0(2131745949, null), 2, false);
        zjb zjbVar = this.r;
        if (zjbVar == null || zjbVar.d.a.length > 5) {
            t0();
            return;
        }
        this.H = false;
        TLMethod_stats_loadAsyncGraph tLMethod_stats_loadAsyncGraph = new TLMethod_stats_loadAsyncGraph();
        zjb zjbVar2 = this.r;
        tLMethod_stats_loadAsyncGraph.token = zjbVar2.g;
        long[] jArr = zjbVar2.d.a;
        tLMethod_stats_loadAsyncGraph.x = jArr[jArr.length - 1];
        tLMethod_stats_loadAsyncGraph.flags |= 1;
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_stats_loadAsyncGraph, new vi5(this, this.r.g + "_" + tLMethod_stats_loadAsyncGraph.x, tLMethod_stats_loadAsyncGraph, (byte) 14), null, null, 0, this.a.stats_dc, 1, true), this.classGuid);
    }

    public final void o0() {
        if (this.I) {
            return;
        }
        byte b = 1;
        this.I = true;
        zj7 zj7Var = this.d;
        if (zj7Var != null) {
            zj7Var.f();
        }
        qh7 qh7Var = this.n;
        if (qh7Var.I4()) {
            TLMethod_stats_getStoryPublicForwards tLMethod_stats_getStoryPublicForwards = new TLMethod_stats_getStoryPublicForwards();
            tLMethod_stats_getStoryPublicForwards.limit = 100;
            tLMethod_stats_getStoryPublicForwards.id = qh7Var.l.id;
            tLMethod_stats_getStoryPublicForwards.peer = getMessagesController().n1(-this.b);
            String str = this.K;
            tLMethod_stats_getStoryPublicForwards.offset = str != null ? str : "";
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tLMethod_stats_getStoryPublicForwards, new tj7(this, b), null, null, 0, this.a.stats_dc, 1, true), this.classGuid);
            return;
        }
        TLMethod_stats_getMessagePublicForwards tLMethod_stats_getMessagePublicForwards = new TLMethod_stats_getMessagePublicForwards();
        tLMethod_stats_getMessagePublicForwards.limit = 100;
        TLRPC.MessageFwdHeader messageFwdHeader = qh7Var.k.fwd_from;
        if (messageFwdHeader != null) {
            tLMethod_stats_getMessagePublicForwards.msg_id = messageFwdHeader.saved_from_msg_id;
            tLMethod_stats_getMessagePublicForwards.channel = getMessagesController().j1(-qh7Var.d1());
        } else {
            tLMethod_stats_getMessagePublicForwards.msg_id = qh7Var.i1();
            tLMethod_stats_getMessagePublicForwards.channel = getMessagesController().j1(-qh7.E0(qh7Var.k));
        }
        String str2 = this.K;
        tLMethod_stats_getMessagePublicForwards.offset = str2 != null ? str2 : "";
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tLMethod_stats_getMessagePublicForwards, new tj7(this, (byte) 2), null, null, 0, this.a.stats_dc, 1, true), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        if (this.a != null) {
            p0();
            o0();
        } else {
            cq7.w1(this.currentAccount).j3(this.classGuid, this.b, true);
        }
        v28.f(this.currentAccount).b(this, v28.V);
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        v28.f(this.currentAccount).n(this, v28.V);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        cn.Z2(getParentActivity(), this.classGuid);
        zj7 zj7Var = this.d;
        if (zj7Var != null) {
            zj7Var.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            xj7 xj7Var = this.f0;
            if (xj7Var != null) {
                xj7Var.i(d7c.u0(d7c.xj, getResourceProvider()), d7c.u0(d7c.yj, getResourceProvider()));
            }
            j0();
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void p0() {
        TLMethod_stats_getMessageStats tLMethod_stats_getMessageStats;
        qh7 qh7Var = this.n;
        if (qh7Var.I4()) {
            TLMethod_stats_getStoryStats tLMethod_stats_getStoryStats = new TLMethod_stats_getStoryStats();
            tLMethod_stats_getStoryStats.id = qh7Var.l.id;
            tLMethod_stats_getStoryStats.peer = getMessagesController().n1(-this.b);
            tLMethod_stats_getMessageStats = tLMethod_stats_getStoryStats;
        } else {
            TLMethod_stats_getMessageStats tLMethod_stats_getMessageStats2 = new TLMethod_stats_getMessageStats();
            TLRPC.MessageFwdHeader messageFwdHeader = qh7Var.k.fwd_from;
            if (messageFwdHeader != null) {
                tLMethod_stats_getMessageStats2.msg_id = messageFwdHeader.saved_from_msg_id;
                tLMethod_stats_getMessageStats2.channel = getMessagesController().j1(-qh7Var.d1());
                tLMethod_stats_getMessageStats = tLMethod_stats_getMessageStats2;
            } else {
                tLMethod_stats_getMessageStats2.msg_id = qh7Var.i1();
                tLMethod_stats_getMessageStats2.channel = getMessagesController().j1(-qh7.E0(qh7Var.k));
                tLMethod_stats_getMessageStats = tLMethod_stats_getMessageStats2;
            }
        }
        getConnectionsManager().sendRequest(tLMethod_stats_getMessageStats, new tj7(this, (byte) 0), null, null, 0, this.a.stats_dc, 1, true);
    }

    public final void q0(View view) {
        if (view instanceof ww6) {
            ww6 ww6Var = (ww6) view;
            int u0 = d7c.u0(d7c.s6, getResourceProvider());
            int u02 = d7c.u0(d7c.h6, getResourceProvider());
            ww6Var.S = true;
            ww6Var.L = u0;
            ww6Var.M = u02;
            ww6Var.d(0);
        } else if (view instanceof xjb) {
            ((xjb) view).d();
            f8c.h(d7c.X5, getResourceProvider(), view);
        } else {
            boolean z = view instanceof qua;
            if (z && (view.getBackground() instanceof qr2) && (((qr2) view.getBackground()).a instanceof ColorDrawable)) {
                ((ColorDrawable) ((qr2) view.getBackground()).a).setColor(d7c.u0(d7c.U6, getResourceProvider()));
                view.invalidate();
            } else if (z) {
                qr2 qr2Var = new qr2(new ColorDrawable(d7c.u0(d7c.U6, getResourceProvider())), d7c.Y0(a.b, R.drawable.greydivider, d7c.V6), 0, 0);
                qr2Var.x = true;
                view.setBackground(qr2Var);
            } else if (view instanceof un1) {
                ((un1) view).a();
            } else if (view instanceof ak7) {
                int i = ak7.d;
                ((ak7) view).a();
                f8c.h(d7c.X5, getResourceProvider(), view);
            }
        }
        if (view instanceof s94) {
            f8c.h(d7c.X5, getResourceProvider(), view);
        }
    }

    public final void r0() {
        qh7 qh7Var = this.n;
        boolean I4 = qh7Var.I4();
        xj7 xj7Var = this.f0;
        if (!I4) {
            xj7Var.setTitle(uo6.M0(2131746661, null));
            TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(this.b));
            if (O0 == null || this.c0) {
                return;
            }
            this.f0.setChatAvatar(O0);
            return;
        }
        xj7Var.setTitle(uo6.M0(2131743908, null));
        xj7 xj7Var2 = this.f0;
        if (xj7Var2.getSubtitleTextView() != null) {
            xj7Var2.getSubtitleTextView().setVisibility(8);
        }
        xj7 xj7Var3 = this.f0;
        xj7Var3.b = true;
        xj7Var3.setStoriesForceState(1);
        ArrayList arrayList = qh7Var.p0;
        if (arrayList != null) {
            this.f0.getAvatarImageView().j(tz5.f(mk4.y(arrayList, cn.b1(false), false, null, false), qh7Var.n0), "50_50", tz5.f(mk4.y(qh7Var.p0, 50, false, null, false), qh7Var.n0), "b1", 0, this.n);
            this.f0.setClipChildren(false);
            this.f0.getAvatarImageView().setScaleX(0.96f);
            this.f0.getAvatarImageView().setScaleY(0.96f);
        }
    }

    public final void s0() {
        TLRPC.ChatFull chatFull;
        if (this.h0 && (chatFull = this.a) != null && chatFull.can_view_stats) {
            s6 z = this.actionBar.z();
            ArrayList arrayList = z.e;
            if (arrayList != null) {
                arrayList.clear();
            }
            z.removeAllViews();
            z.a(0, R.drawable.ic_ab_other).e(1, R.drawable.msg_stats, uo6.M0(2131743005, null));
        }
    }

    public final void t0() {
        tu tuVar = this.V;
        tuVar.clear();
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
            cn.r(this.d0);
            if (this.e0.getVisibility() == 8) {
                this.X.animate().alpha(0.0f).setListener(new qo4((Object) this, (byte) 28));
                this.e0.setVisibility(0);
                this.e0.setAlpha(0.0f);
                this.e0.animate().alpha(1.0f).start();
            }
            int i = this.U;
            this.S = i;
            this.R = i + 1;
            this.U = i + 3;
            tuVar.add(Integer.valueOf(i + 2));
            if (this.r != null) {
                int i2 = this.U;
                this.P = i2;
                this.U = i2 + 2;
                tuVar.add(Integer.valueOf(i2 + 1));
            }
            if (this.s != null) {
                int i3 = this.U;
                this.Q = i3;
                this.U = i3 + 2;
                tuVar.add(Integer.valueOf(i3 + 1));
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
                tuVar.add(Integer.valueOf(size + 1));
                if (!this.Z) {
                    int i6 = this.U;
                    this.U = i6 + 1;
                    this.O = i6;
                }
            }
        }
        zj7 zj7Var = this.d;
        if (zj7Var != null) {
            zj7Var.f();
        }
    }

    public bk7(long j, qh7 qh7Var, boolean z) {
        super(null);
        this.w = new js(15);
        this.y = new ArrayList();
        this.K = null;
        this.V = new tu(0);
        this.d0 = new vj7(this, (byte) 0);
        this.n = qh7Var;
        this.c = 0;
        this.b = j;
        this.a = getMessagesController().P0(j);
        this.h0 = z;
    }
}
