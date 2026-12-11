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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public class nc7 extends e implements nu7 {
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
    public final qt S;
    public ca9 T;
    public LinearLayout U;
    public int V;
    public boolean W;
    public ImageReceiver X;
    public boolean Y;
    public boolean Z;
    public TLRPC.ChatFull a;
    public final ic7 a0;
    public final long b;
    public FrameLayout b0;
    public final int c;
    public jc7 c0;
    public lc7 d;
    public wg0 d0;
    public l54 e;
    public final boolean e0;
    public ye9 f;
    public z9b f0;
    public pa6 h;
    public final ca7 n;
    public o9b r;
    public o9b s;
    public final hr w;
    public bab x;
    public final ArrayList y;

    public nc7(ca7 ca7Var) {
        super(null);
        long j;
        this.w = new hr(15);
        this.y = new ArrayList();
        this.H = null;
        this.S = new qt(0);
        this.a0 = new ic7(this, (byte) 0);
        this.n = ca7Var;
        if (ca7Var.k.fwd_from == null) {
            j = ca7Var.x0();
            this.b = j;
            this.c = ca7Var.f1();
        } else {
            j = -ca7Var.a1();
            this.b = j;
            this.c = ca7Var.k.fwd_msg_id;
        }
        this.a = getMessagesController().N0(j);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(jwb.U7));
        hashSet.add(Integer.valueOf(jwb.T7));
        hashSet.add(Integer.valueOf(jwb.S7));
        hashSet.add(Integer.valueOf(jwb.R7));
        hashSet.add(Integer.valueOf(jwb.Q7));
        hashSet.add(Integer.valueOf(jwb.P7));
        hashSet.add(Integer.valueOf(jwb.O7));
        hashSet.add(Integer.valueOf(jwb.J7));
        hashSet.add(Integer.valueOf(jwb.L6));
        hashSet.add(Integer.valueOf(jwb.b7));
        hashSet.add(Integer.valueOf(jwb.d7));
        hashSet.add(Integer.valueOf(jwb.i6));
        hashSet.add(Integer.valueOf(jwb.s8));
        hashSet.add(Integer.valueOf(jwb.gk));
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
        jc7 jc7Var;
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        hxb.h(jwb.a7, getResourceProvider(), frameLayout);
        FrameLayout frameLayout2 = (FrameLayout) this.fragmentView;
        l54 l54Var = new l54(context, null);
        this.e = l54Var;
        l54Var.setText(jh6.M0(2131747829, null));
        this.e.setVisibility(8);
        LinearLayout linearLayout = new LinearLayout(context);
        this.U = linearLayout;
        byte b = 1;
        linearLayout.setOrientation(1);
        ca9 ca9Var = new ca9(context);
        this.T = ca9Var;
        ca9Var.setAutoRepeat(true);
        this.T.f(R.raw.statistic_preload, ru7.E1, ru7.E1, null);
        this.T.d();
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(am.o());
        int i2 = jwb.Dj;
        hxb.X(textView, i2, getResourceProvider());
        textView.setTag(Integer.valueOf(i2));
        textView.setText(jh6.M0(2131748504, null));
        textView.setGravity(1);
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 15.0f);
        int i3 = jwb.Ej;
        hxb.X(textView2, i3, getResourceProvider());
        textView2.setTag(Integer.valueOf(i3));
        textView2.setText(jh6.M0(2131748503, null));
        textView2.setGravity(1);
        this.U.addView(this.T, b1f.t(ru7.E1, ru7.E1, 1, 0, 0, 0, 20));
        this.U.addView(textView, b1f.t(-2, -2, 1, 0, 0, 0, 10));
        this.U.addView(textView2, b1f.r(-2, -2, 1));
        this.U.setAlpha(0.0f);
        frameLayout2.addView(this.U, b1f.d(ru7.O3, -2.0f, 17, 0.0f, 0.0f, 0.0f, 30.0f));
        ye9 ye9Var = new ye9(context, getResourceProvider());
        this.f = ye9Var;
        ye9Var.y1();
        ye9 ye9Var2 = this.f;
        pa6 pa6Var = new pa6(1, false);
        this.h = pa6Var;
        ye9Var2.setLayoutManager(pa6Var);
        ((iua) this.f.getItemAnimator()).m = false;
        ye9 ye9Var3 = this.f;
        lc7 lc7Var = new lc7(this, context);
        this.d = lc7Var;
        ye9Var3.setAdapter(lc7Var);
        this.f.setVerticalScrollbarPosition(jh6.a0 ? 1 : 2);
        this.actionBar.setAdaptiveBackground(this.f);
        this.f.setOnItemClickListener(new lk4(this, (byte) 14));
        this.f.setOnItemLongClickListener(new cp6(this, (byte) 12));
        this.f.setOnScrollListener(new pq2(this, (byte) 29));
        this.e.c();
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.b0 = frameLayout3;
        frameLayout3.addView(this.f, b1f.c(-1.0f, -1));
        this.b0.addView(this.e, b1f.c(-1.0f, -1));
        this.b0.setVisibility(8);
        frameLayout2.addView(this.b0, b1f.c(-1.0f, -1));
        am.g3(this.a0, 300L);
        n0();
        this.f.setEmptyView(this.e);
        this.c0 = new jc7(this, context);
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.X = imageReceiver;
        imageReceiver.p0(this.c0);
        this.X.q0(am.M(9.0f));
        this.Z = false;
        ca7 ca7Var = this.n;
        int i4 = 50;
        if (ca7Var.x4()) {
            i = i3;
        } else {
            if (!ca7Var.o5() && (ca7.S3(ca7Var.k) || ca7Var.M3() || ca7.L4(ca7Var.k))) {
                String str = ca7Var.Z4() ? ca7Var.k.media.webpage.type : null;
                if (!"app".equals(str) && !"profile".equals(str) && !"article".equals(str) && (str == null || !str.startsWith("telegram_"))) {
                    TLRPC.PhotoSize x = gf4.x(ca7Var.p0, 50, false, null, false);
                    TLRPC.PhotoSize x2 = gf4.x(ca7Var.p0, am.a1(false), false, null, false);
                    if (x == x2) {
                        x2 = null;
                    }
                    if (x != null) {
                        this.Z = true;
                        this.Y = ca7.L4(ca7Var.k);
                        String s = gf4.s(null, x2);
                        if (ca7Var.z0 || us3.q(this.currentAccount).d(ca7Var) || gf4.H(this.currentAccount).U(s)) {
                            int i5 = (ca7Var.D != 1 || x2 == null) ? 0 : x2.size;
                            ImageReceiver imageReceiver2 = this.X;
                            vs5 f = vs5.f(x2, ca7Var.n0);
                            vs5 f2 = vs5.f(x, ca7Var.n0);
                            i = i3;
                            imageReceiver2.Z(f, "50_50", f2, "50_50", null, i5, null, this.n, 0);
                            if (TextUtils.isEmpty(ca7Var.z)) {
                                charSequence = ca7Var.z;
                            } else {
                                boolean isEmpty = TextUtils.isEmpty(ca7Var.k.message);
                                CharSequence charSequence2 = ca7Var.v;
                                if (isEmpty) {
                                    charSequence = charSequence2;
                                } else {
                                    if (charSequence2.length() > 150) {
                                        charSequence2 = charSequence2.subSequence(0, ru7.f2);
                                    }
                                    charSequence = ay3.m(charSequence2, this.c0.getSubtitlePaint().getFontMetricsInt(), false, null, 0);
                                }
                            }
                            if (!ca7.L4(ca7Var.k) || ca7.S3(ca7Var.k)) {
                                jc7Var = this.c0;
                                if (jc7Var.getSubtitleTextView() != null) {
                                    jc7Var.getSubtitleTextView().setVisibility(8);
                                }
                            } else {
                                this.c0.setSubtitle(charSequence);
                            }
                        } else {
                            this.X.a0(null, null, vs5.f(x, ca7Var.n0), "50_50", null, this.n, 0);
                        }
                    }
                }
            }
            i = i3;
            if (TextUtils.isEmpty(ca7Var.z)) {
            }
            if (ca7.L4(ca7Var.k)) {
            }
            jc7Var = this.c0;
            if (jc7Var.getSubtitleTextView() != null) {
            }
        }
        if (this.Z || ca7Var.x4()) {
            this.c0.setRightAvatarPadding(-am.M(3.0f));
        } else {
            i4 = 56;
        }
        this.actionBar.addView(this.c0, 0, b1f.d(-2, -1.0f, 51, !this.inPreviewMode ? i4 : 0.0f, 0.0f, 40.0f, 0.0f));
        l0();
        this.c0.i(jwb.w0(i2, getResourceProvider()), jwb.w0(i, getResourceProvider()));
        View subtitleTextView = this.c0.getSubtitleTextView();
        if (subtitleTextView instanceof kua) {
            ((kua) subtitleTextView).setLinkTextColor(jwb.w0(i, getResourceProvider()));
        }
        hxb.l(this.actionBar, 1, jwb.G6, getResourceProvider());
        hxb.l(this.actionBar, 3, jwb.z8, getResourceProvider());
        this.actionBar.setBackButtonDrawable(new oe0(false));
        this.actionBar.setActionBarMenuOnItemClick(new px5(this, (byte) 10));
        this.c0.setOnClickListener(new fb7(this, b));
        m0();
        return this.fragmentView;
    }

    public final void d0() {
        ye9 ye9Var;
        ye9 ye9Var2;
        ye9 ye9Var3;
        ye9 ye9Var4;
        ye9 ye9Var5 = this.f;
        if (ye9Var5 != null) {
            int childCount = ye9Var5.getChildCount();
            int i = 0;
            int i2 = 0;
            while (true) {
                ye9Var = this.f;
                if (i2 >= childCount) {
                    break;
                }
                k0(ye9Var.getChildAt(i2));
                i2++;
            }
            int hiddenChildCount = ye9Var.getHiddenChildCount();
            int i3 = 0;
            while (true) {
                ye9Var2 = this.f;
                if (i3 >= hiddenChildCount) {
                    break;
                }
                k0(ye9Var2.X(i3));
                i3++;
            }
            int cachedChildCount = ye9Var2.getCachedChildCount();
            int i4 = 0;
            while (true) {
                ye9Var3 = this.f;
                if (i4 >= cachedChildCount) {
                    break;
                }
                k0(ye9Var3.Q(i4));
                i4++;
            }
            int attachedScrapChildCount = ye9Var3.getAttachedScrapChildCount();
            while (true) {
                ye9Var4 = this.f;
                if (i >= attachedScrapChildCount) {
                    break;
                }
                k0(ye9Var4.P(i));
                i++;
            }
            ye9Var4.getRecycledViewPool().a();
        }
        wg0 wg0Var = this.d0;
        if (wg0Var != null) {
            wg0Var.b = true;
        }
        jc7 jc7Var = this.c0;
        View subtitleTextView = jc7Var == null ? null : jc7Var.getSubtitleTextView();
        if (subtitleTextView instanceof kua) {
            ((kua) subtitleTextView).setLinkTextColor(jwb.w0(jwb.Ej, getResourceProvider()));
        }
    }

    @Override // nu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ru7.V) {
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

    public final boolean e0(ca7 ca7Var) {
        if (!ca7Var.x4() || !(ca7Var.l instanceof TL_stories.TL_storyItemDeleted)) {
            return false;
        }
        ku2.u(null, 2131744179, m41.b0(this), R.raw.story_bomb1, 36);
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
                    tL_publicForwardStory.story.dialogId = fi3.n(tL_publicForwardStory.peer);
                    TL_stories.StoryItem storyItem = tL_publicForwardStory.story;
                    storyItem.messageId = storyItem.id;
                    ca7 ca7Var = new ca7(this.currentAccount, storyItem);
                    ca7Var.r0(false);
                    arrayList2.add(ca7Var);
                } else if (publicForward2 instanceof TL_stats.TL_publicForwardMessage) {
                    arrayList2.add(new ca7(this.currentAccount, ((TL_stats.TL_publicForwardMessage) publicForward2).message, false, true));
                }
            }
            l54 l54Var = this.e;
            if (l54Var != null) {
                l54Var.c();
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
                    tL_publicForwardStory.story.dialogId = fi3.n(tL_publicForwardStory.peer);
                    TL_stories.StoryItem storyItem = tL_publicForwardStory.story;
                    storyItem.messageId = storyItem.id;
                    ca7 ca7Var = new ca7(this.currentAccount, storyItem);
                    ca7Var.r0(false);
                    arrayList2.add(ca7Var);
                } else if (publicForward2 instanceof TL_stats.TL_publicForwardMessage) {
                    arrayList2.add(new ca7(this.currentAccount, ((TL_stats.TL_publicForwardMessage) publicForward2).message, false, true));
                }
            }
            l54 l54Var = this.e;
            if (l54Var != null) {
                l54Var.c();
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
        jc7 jc7Var = this.c0;
        arrayList.add(new jxb(jc7Var != null ? jc7Var.getTitleTextView() : null, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.Dj));
        jc7 jc7Var2 = this.c0;
        arrayList.add(new jxb(jwb.Ej, jc7Var2 != null ? jc7Var2.getSubtitleTextView() : null));
        arrayList.add(new jxb(this.f, 0, new Class[]{ip6.class}, new String[]{"statusColor"}, (Drawable[]) null, b20Var, jwb.y6));
        arrayList.add(new jxb(this.f, 0, new Class[]{ip6.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, b20Var, jwb.n6));
        arrayList.add(new jxb(this.actionBar, TLObject.FLAG_31, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.G8));
        arrayList.add(new jxb(this.actionBar, TLObject.FLAG_30, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.E8));
        arrayList.add(new jxb(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.F8));
        cab.o0(this.r, arrayList, b20Var);
        cab.o0(this.s, arrayList, b20Var);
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
        this.r = cab.h0(statsGraph, jh6.M0(2131743101, null), 1, false);
        this.s = cab.h0(statsGraph2, jh6.M0(2131746043, null), 2, false);
        o9b o9bVar = this.r;
        if (o9bVar == null || o9bVar.d.a.length > 5) {
            n0();
            return;
        }
        this.E = false;
        TL_stats.TL_loadAsyncGraph tL_loadAsyncGraph = new TL_stats.TL_loadAsyncGraph();
        o9b o9bVar2 = this.r;
        tL_loadAsyncGraph.token = o9bVar2.g;
        long[] jArr = o9bVar2.d.a;
        tL_loadAsyncGraph.x = jArr[jArr.length - 1];
        tL_loadAsyncGraph.flags |= 1;
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_loadAsyncGraph, new zb5(this, this.r.g + "_" + tL_loadAsyncGraph.x, tL_loadAsyncGraph, (byte) 14), null, null, 0, this.a.stats_dc, 1, true), this.classGuid);
    }

    public final void i0() {
        if (this.F) {
            return;
        }
        byte b = 1;
        this.F = true;
        lc7 lc7Var = this.d;
        if (lc7Var != null) {
            lc7Var.f();
        }
        ca7 ca7Var = this.n;
        if (ca7Var.x4()) {
            TL_stats.TL_getStoryPublicForwards tL_getStoryPublicForwards = new TL_stats.TL_getStoryPublicForwards();
            tL_getStoryPublicForwards.limit = 100;
            tL_getStoryPublicForwards.id = ca7Var.l.id;
            tL_getStoryPublicForwards.peer = getMessagesController().j1(-this.b);
            String str = this.H;
            tL_getStoryPublicForwards.offset = str != null ? str : "";
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_getStoryPublicForwards, new gc7(this, b), null, null, 0, this.a.stats_dc, 1, true), this.classGuid);
            return;
        }
        TL_stats.TL_getMessagePublicForwards tL_getMessagePublicForwards = new TL_stats.TL_getMessagePublicForwards();
        tL_getMessagePublicForwards.limit = 100;
        TLRPC.MessageFwdHeader messageFwdHeader = ca7Var.k.fwd_from;
        if (messageFwdHeader != null) {
            tL_getMessagePublicForwards.msg_id = messageFwdHeader.saved_from_msg_id;
            tL_getMessagePublicForwards.channel = getMessagesController().h1(-ca7Var.a1());
        } else {
            tL_getMessagePublicForwards.msg_id = ca7Var.f1();
            tL_getMessagePublicForwards.channel = getMessagesController().h1(-ca7.B0(ca7Var.k));
        }
        String str2 = this.H;
        tL_getMessagePublicForwards.offset = str2 != null ? str2 : "";
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_getMessagePublicForwards, new gc7(this, (byte) 2), null, null, 0, this.a.stats_dc, 1, true), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public boolean isLightStatusBar() {
        return vo2.h(jwb.w0(jwb.d6, getResourceProvider())) > 0.699999988079071d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void j0() {
        TL_stats.TL_getMessageStats tL_getMessageStats;
        ca7 ca7Var = this.n;
        if (ca7Var.x4()) {
            TL_stories.TL_stats_getStoryStats tL_stats_getStoryStats = new TL_stories.TL_stats_getStoryStats();
            tL_stats_getStoryStats.id = ca7Var.l.id;
            tL_stats_getStoryStats.peer = getMessagesController().j1(-this.b);
            tL_getMessageStats = tL_stats_getStoryStats;
        } else {
            TL_stats.TL_getMessageStats tL_getMessageStats2 = new TL_stats.TL_getMessageStats();
            TLRPC.MessageFwdHeader messageFwdHeader = ca7Var.k.fwd_from;
            if (messageFwdHeader != null) {
                tL_getMessageStats2.msg_id = messageFwdHeader.saved_from_msg_id;
                tL_getMessageStats2.channel = getMessagesController().h1(-ca7Var.a1());
                tL_getMessageStats = tL_getMessageStats2;
            } else {
                tL_getMessageStats2.msg_id = ca7Var.f1();
                tL_getMessageStats2.channel = getMessagesController().h1(-ca7.B0(ca7Var.k));
                tL_getMessageStats = tL_getMessageStats2;
            }
        }
        getConnectionsManager().sendRequest(tL_getMessageStats, new gc7(this, (byte) 0), null, null, 0, this.a.stats_dc, 1, true);
    }

    public final void k0(View view) {
        if (view instanceof ip6) {
            ip6 ip6Var = (ip6) view;
            int w0 = jwb.w0(jwb.y6, getResourceProvider());
            int w02 = jwb.w0(jwb.n6, getResourceProvider());
            ip6Var.P = true;
            ip6Var.I = w0;
            ip6Var.J = w02;
            ip6Var.d(0);
        } else if (view instanceof m9b) {
            ((m9b) view).d();
            hxb.h(jwb.d6, getResourceProvider(), view);
        } else {
            boolean z = view instanceof mka;
            if (z && (view.getBackground() instanceof zo2) && (((zo2) view.getBackground()).a instanceof ColorDrawable)) {
                ((ColorDrawable) ((zo2) view.getBackground()).a).setColor(jwb.w0(jwb.a7, getResourceProvider()));
                view.invalidate();
            } else if (z) {
                zo2 zo2Var = new zo2(new ColorDrawable(jwb.w0(jwb.a7, getResourceProvider())), jwb.X0(a.b, R.drawable.greydivider, jwb.b7), 0, 0);
                zo2Var.x = true;
                view.setBackground(zo2Var);
            } else if (view instanceof zl1) {
                ((zl1) view).a();
            } else if (view instanceof mc7) {
                int i = mc7.d;
                ((mc7) view).a();
                hxb.h(jwb.d6, getResourceProvider(), view);
            }
        }
        if (view instanceof d54) {
            hxb.h(jwb.d6, getResourceProvider(), view);
        }
    }

    public final void l0() {
        ca7 ca7Var = this.n;
        boolean x4 = ca7Var.x4();
        jc7 jc7Var = this.c0;
        if (!x4) {
            jc7Var.setTitle(jh6.M0(2131746755, null));
            TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.b));
            if (M0 == null || this.Z) {
                return;
            }
            this.c0.setChatAvatar(M0);
            return;
        }
        jc7Var.setTitle(jh6.M0(2131744031, null));
        jc7 jc7Var2 = this.c0;
        if (jc7Var2.getSubtitleTextView() != null) {
            jc7Var2.getSubtitleTextView().setVisibility(8);
        }
        jc7 jc7Var3 = this.c0;
        jc7Var3.b = true;
        jc7Var3.setStoriesForceState(1);
        ArrayList arrayList = ca7Var.p0;
        if (arrayList != null) {
            this.c0.getAvatarImageView().j(vs5.f(gf4.x(arrayList, am.a1(false), false, null, false), ca7Var.n0), "50_50", vs5.f(gf4.x(ca7Var.p0, 50, false, null, false), ca7Var.n0), "b1", 0, this.n);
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
            x.a(0, R.drawable.ic_ab_other).e(1, R.drawable.msg_stats, jh6.M0(2131743130, null));
        }
    }

    public final void n0() {
        qt qtVar = this.S;
        qtVar.clear();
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
            am.r(this.a0);
            if (this.b0.getVisibility() == 8) {
                this.U.animate().alpha(0.0f).setListener(new ax4((Object) this, (byte) 25));
                this.b0.setVisibility(0);
                this.b0.setAlpha(0.0f);
                this.b0.animate().alpha(1.0f).start();
            }
            int i = this.R;
            this.P = i;
            this.O = i + 1;
            this.R = i + 3;
            qtVar.add(Integer.valueOf(i + 2));
            if (this.r != null) {
                int i2 = this.R;
                this.M = i2;
                this.R = i2 + 2;
                qtVar.add(Integer.valueOf(i2 + 1));
            }
            if (this.s != null) {
                int i3 = this.R;
                this.N = i3;
                this.R = i3 + 2;
                qtVar.add(Integer.valueOf(i3 + 1));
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
                qtVar.add(Integer.valueOf(size + 1));
                if (!this.W) {
                    int i6 = this.R;
                    this.R = i6 + 1;
                    this.L = i6;
                }
            }
        }
        lc7 lc7Var = this.d;
        if (lc7Var != null) {
            lc7Var.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        if (this.a != null) {
            j0();
            i0();
        } else {
            li7.s1(this.currentAccount).e3(this.classGuid, this.b, true);
        }
        ru7.f(this.currentAccount).b(this, ru7.V);
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ru7.f(this.currentAccount).n(this, ru7.V);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        am.Y2(getParentActivity(), this.classGuid);
        lc7 lc7Var = this.d;
        if (lc7Var != null) {
            lc7Var.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            jc7 jc7Var = this.c0;
            if (jc7Var != null) {
                jc7Var.i(jwb.w0(jwb.Dj, getResourceProvider()), jwb.w0(jwb.Ej, getResourceProvider()));
            }
            d0();
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    public nc7(long j, ca7 ca7Var, boolean z) {
        super(null);
        this.w = new hr(15);
        this.y = new ArrayList();
        this.H = null;
        this.S = new qt(0);
        this.a0 = new ic7(this, (byte) 0);
        this.n = ca7Var;
        this.c = 0;
        this.b = j;
        this.a = getMessagesController().N0(j);
        this.e0 = z;
    }
}
