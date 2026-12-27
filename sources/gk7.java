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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public class gk7 extends e implements a38 {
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
    public tj9 W;
    public LinearLayout X;
    public int Y;
    public boolean Z;
    public TLRPC.ChatFull a;
    public ImageReceiver a0;
    public final long b;
    public boolean b0;
    public final int c;
    public boolean c0;
    public ek7 d;
    public final ak7 d0;
    public w94 e;
    public FrameLayout e0;
    public oo9 f;
    public ck7 f0;
    public fi0 g0;
    public xh6 h;
    public final boolean h0;
    public clb i0;
    public final vh7 n;
    public rkb r;
    public rkb s;
    public final hs w;
    public jz x;
    public final ArrayList y;

    public gk7(vh7 vh7Var) {
        super(null);
        long j;
        this.w = new hs(15);
        this.y = new ArrayList();
        this.K = null;
        this.V = new ru(0);
        this.d0 = new ak7(this, (byte) 0);
        this.n = vh7Var;
        if (vh7Var.k.fwd_from == null) {
            j = vh7Var.y0();
            this.b = j;
            this.c = vh7Var.i1();
        } else {
            j = -vh7Var.d1();
            this.b = j;
            this.c = vh7Var.k.fwd_msg_id;
        }
        this.a = getMessagesController().P0(j);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ord.O7));
        hashSet.add(Integer.valueOf(ord.N7));
        hashSet.add(Integer.valueOf(ord.M7));
        hashSet.add(Integer.valueOf(ord.L7));
        hashSet.add(Integer.valueOf(ord.K7));
        hashSet.add(Integer.valueOf(ord.J7));
        hashSet.add(Integer.valueOf(ord.I7));
        hashSet.add(Integer.valueOf(ord.D7));
        hashSet.add(Integer.valueOf(ord.F6));
        hashSet.add(Integer.valueOf(ord.V6));
        hashSet.add(Integer.valueOf(ord.X6));
        hashSet.add(Integer.valueOf(ord.c6));
        hashSet.add(Integer.valueOf(ord.m8));
        hashSet.add(Integer.valueOf(ord.ak));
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
        ck7 ck7Var;
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        qsd.h(ord.U6, getResourceProvider(), frameLayout);
        FrameLayout frameLayout2 = (FrameLayout) this.fragmentView;
        w94 w94Var = new w94(context, null);
        this.e = w94Var;
        w94Var.setText(qo6.M0(2131747736, null));
        this.e.setVisibility(8);
        LinearLayout linearLayout = new LinearLayout(context);
        this.X = linearLayout;
        linearLayout.setOrientation(1);
        tj9 tj9Var = new tj9(context);
        this.W = tj9Var;
        tj9Var.setAutoRepeat(true);
        this.W.f(R.raw.statistic_preload, e38.E1, e38.E1, null);
        this.W.d();
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(an.o());
        int i2 = ord.xj;
        qsd.X(textView, i2, getResourceProvider());
        textView.setTag(Integer.valueOf(i2));
        textView.setText(qo6.M0(2131748416, null));
        textView.setGravity(1);
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 15.0f);
        int i3 = ord.yj;
        qsd.X(textView2, i3, getResourceProvider());
        textView2.setTag(Integer.valueOf(i3));
        textView2.setText(qo6.M0(2131748415, null));
        textView2.setGravity(1);
        this.X.addView(this.W, tzg.t(e38.E1, e38.E1, 1, 0, 0, 0, 20));
        this.X.addView(textView, tzg.t(-2, -2, 1, 0, 0, 0, 10));
        this.X.addView(textView2, tzg.r(-2, -2, 1));
        this.X.setAlpha(0.0f);
        frameLayout2.addView(this.X, tzg.d(240, -2.0f, 17, 0.0f, 0.0f, 0.0f, 30.0f));
        oo9 oo9Var = new oo9(context, getResourceProvider());
        this.f = oo9Var;
        oo9Var.z1();
        oo9 oo9Var2 = this.f;
        byte b = 0;
        xh6 xh6Var = new xh6(1, false);
        this.h = xh6Var;
        oo9Var2.setLayoutManager(xh6Var);
        ((g5b) this.f.getItemAnimator()).m = false;
        oo9 oo9Var3 = this.f;
        ek7 ek7Var = new ek7(this, context);
        this.d = ek7Var;
        oo9Var3.setAdapter(ek7Var);
        this.f.setVerticalScrollbarPosition(qo6.a0 ? 1 : 2);
        this.actionBar.setAdaptiveBackground(this.f);
        this.f.setOnItemClickListener(new uo4(this, (byte) 15));
        this.f.setOnItemLongClickListener(new cs6(this, (byte) 16));
        this.f.setOnScrollListener(new bk7(this, b));
        this.e.c();
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.e0 = frameLayout3;
        frameLayout3.addView(this.f, tzg.c(-1.0f, -1));
        this.e0.addView(this.e, tzg.c(-1.0f, -1));
        this.e0.setVisibility(8);
        frameLayout2.addView(this.e0, tzg.c(-1.0f, -1));
        an.i3(this.d0, 300L);
        u0();
        this.f.setEmptyView(this.e);
        this.f0 = new ck7(this, context);
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.a0 = imageReceiver;
        imageReceiver.o0(this.f0);
        this.a0.p0(an.M(9.0f));
        this.c0 = false;
        vh7 vh7Var = this.n;
        int i4 = 50;
        if (vh7Var.I4()) {
            i = i3;
        } else {
            if (!vh7Var.A5() && (vh7.d4(vh7Var.k) || vh7Var.X3() || vh7.X4(vh7Var.k))) {
                String str = vh7Var.l5() ? vh7Var.k.media.webpage.type : null;
                if (!"app".equals(str) && !"profile".equals(str) && !"article".equals(str) && (str == null || !str.startsWith("telegram_"))) {
                    TLRPC.PhotoSize y = hk4.y(vh7Var.p0, 50, false, null, false);
                    TLRPC.PhotoSize y2 = hk4.y(vh7Var.p0, an.b1(false), false, null, false);
                    if (y == y2) {
                        y2 = null;
                    }
                    if (y != null) {
                        this.c0 = true;
                        this.b0 = vh7.X4(vh7Var.k);
                        String t = hk4.t(null, y2);
                        if (vh7Var.z0 || cx3.q(this.currentAccount).d(vh7Var) || hk4.I(this.currentAccount).V(t)) {
                            int i5 = (vh7Var.D != 1 || y2 == null) ? 0 : y2.size;
                            ImageReceiver imageReceiver2 = this.a0;
                            oz5 f = oz5.f(y2, vh7Var.n0);
                            oz5 f2 = oz5.f(y, vh7Var.n0);
                            i = i3;
                            imageReceiver2.Y(f, "50_50", f2, "50_50", null, i5, null, this.n, 0);
                            if (TextUtils.isEmpty(vh7Var.z)) {
                                charSequence = vh7Var.z;
                            } else {
                                boolean isEmpty = TextUtils.isEmpty(vh7Var.k.message);
                                CharSequence charSequence2 = vh7Var.v;
                                if (isEmpty) {
                                    charSequence = charSequence2;
                                } else {
                                    if (charSequence2.length() > 150) {
                                        charSequence2 = charSequence2.subSequence(0, e38.f2);
                                    }
                                    charSequence = p24.m(charSequence2, this.f0.getSubtitlePaint().getFontMetricsInt(), false, null, 0);
                                }
                            }
                            if (!vh7.X4(vh7Var.k) || vh7.d4(vh7Var.k)) {
                                ck7Var = this.f0;
                                if (ck7Var.getSubtitleTextView() != null) {
                                    ck7Var.getSubtitleTextView().setVisibility(8);
                                }
                            } else {
                                this.f0.setSubtitle(charSequence);
                            }
                        } else {
                            this.a0.Z(null, null, oz5.f(y, vh7Var.n0), "50_50", null, this.n, 0);
                        }
                    }
                }
            }
            i = i3;
            if (TextUtils.isEmpty(vh7Var.z)) {
            }
            if (vh7.X4(vh7Var.k)) {
            }
            ck7Var = this.f0;
            if (ck7Var.getSubtitleTextView() != null) {
            }
        }
        if (this.c0 || vh7Var.I4()) {
            this.f0.setRightAvatarPadding(-an.M(3.0f));
        } else {
            i4 = 56;
        }
        this.actionBar.addView(this.f0, 0, tzg.d(-2, -1.0f, 51, !this.inPreviewMode ? i4 : 0.0f, 0.0f, 40.0f, 0.0f));
        s0();
        this.f0.i(ord.u0(i2, getResourceProvider()), ord.u0(i, getResourceProvider()));
        View subtitleTextView = this.f0.getSubtitleTextView();
        if (subtitleTextView instanceof i5b) {
            ((i5b) subtitleTextView).setLinkTextColor(ord.u0(i, getResourceProvider()));
        }
        qsd.l(this.actionBar, 1, ord.A6, getResourceProvider());
        qsd.l(this.actionBar, 3, ord.t8, getResourceProvider());
        this.actionBar.setBackButtonDrawable(new yf0(false));
        this.actionBar.setActionBarMenuOnItemClick(new t46(this, (byte) 10));
        this.f0.setOnClickListener(new pw6(this, (byte) 4));
        t0();
        return this.fragmentView;
    }

    @Override // a38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == e38.V) {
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
        ck7 ck7Var = this.f0;
        arrayList.add(new ssd(ck7Var != null ? ck7Var.getTitleTextView() : null, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.xj));
        ck7 ck7Var2 = this.f0;
        arrayList.add(new ssd(ord.yj, ck7Var2 != null ? ck7Var2.getSubtitleTextView() : null));
        arrayList.add(new ssd(this.f, 0, new Class[]{sw6.class}, new String[]{"statusColor"}, (Drawable[]) null, k30Var, ord.s6));
        arrayList.add(new ssd(this.f, 0, new Class[]{sw6.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, k30Var, ord.h6));
        arrayList.add(new ssd(this.actionBar, TLObject.FLAG_31, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.A8));
        arrayList.add(new ssd(this.actionBar, TLObject.FLAG_30, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.y8));
        arrayList.add(new ssd(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.z8));
        elb.v0(this.r, arrayList, k30Var);
        elb.v0(this.s, arrayList, k30Var);
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public boolean isLightStatusBar() {
        return gr2.h(ord.u0(ord.X5, getResourceProvider())) > 0.699999988079071d;
    }

    public final void k0() {
        oo9 oo9Var;
        oo9 oo9Var2;
        oo9 oo9Var3;
        oo9 oo9Var4;
        oo9 oo9Var5 = this.f;
        if (oo9Var5 != null) {
            int childCount = oo9Var5.getChildCount();
            int i = 0;
            int i2 = 0;
            while (true) {
                oo9Var = this.f;
                if (i2 >= childCount) {
                    break;
                }
                r0(oo9Var.getChildAt(i2));
                i2++;
            }
            int hiddenChildCount = oo9Var.getHiddenChildCount();
            int i3 = 0;
            while (true) {
                oo9Var2 = this.f;
                if (i3 >= hiddenChildCount) {
                    break;
                }
                r0(oo9Var2.Z(i3));
                i3++;
            }
            int cachedChildCount = oo9Var2.getCachedChildCount();
            int i4 = 0;
            while (true) {
                oo9Var3 = this.f;
                if (i4 >= cachedChildCount) {
                    break;
                }
                r0(oo9Var3.S(i4));
                i4++;
            }
            int attachedScrapChildCount = oo9Var3.getAttachedScrapChildCount();
            while (true) {
                oo9Var4 = this.f;
                if (i >= attachedScrapChildCount) {
                    break;
                }
                r0(oo9Var4.R(i));
                i++;
            }
            oo9Var4.getRecycledViewPool().a();
        }
        fi0 fi0Var = this.g0;
        if (fi0Var != null) {
            fi0Var.b = true;
        }
        ck7 ck7Var = this.f0;
        View subtitleTextView = ck7Var == null ? null : ck7Var.getSubtitleTextView();
        if (subtitleTextView instanceof i5b) {
            ((i5b) subtitleTextView).setLinkTextColor(ord.u0(ord.yj, getResourceProvider()));
        }
    }

    public final boolean l0(vh7 vh7Var) {
        if (!vh7Var.I4() || !(vh7Var.l instanceof TL_stories.TL_storyItemDeleted)) {
            return false;
        }
        sw2.v(null, 2131744056, x51.b0(this), R.raw.story_bomb1, 36);
        return true;
    }

    public final /* synthetic */ void m0(TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tL_error == null) {
            spc spcVar = (spc) tLObject;
            this.K = spcVar.next_offset;
            int i = spcVar.count;
            if (i != 0) {
                this.Y = i;
            } else if (this.Y == 0) {
                this.Y = spcVar.forwards.size();
            }
            this.Z = this.K == null;
            getMessagesController().j4(spcVar.chats, false);
            getMessagesController().q4(spcVar.users, false);
            ArrayList<f7c> arrayList = spcVar.forwards;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                f7c f7cVar = arrayList.get(i2);
                i2++;
                f7c f7cVar2 = f7cVar;
                boolean z = f7cVar2 instanceof h7c;
                ArrayList arrayList2 = this.y;
                if (z) {
                    h7c h7cVar = (h7c) f7cVar2;
                    h7cVar.story.dialogId = dm3.n(h7cVar.peer);
                    TL_stories.StoryItem storyItem = h7cVar.story;
                    storyItem.messageId = storyItem.id;
                    vh7 vh7Var = new vh7(this.currentAccount, storyItem);
                    vh7Var.s0(false);
                    arrayList2.add(vh7Var);
                } else if (f7cVar2 instanceof g7c) {
                    arrayList2.add(new vh7(this.currentAccount, ((g7c) f7cVar2).message, false, true));
                }
            }
            w94 w94Var = this.e;
            if (w94Var != null) {
                w94Var.c();
            }
        }
        this.J = true;
        this.I = false;
        u0();
    }

    public final /* synthetic */ void n0(TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tL_error == null) {
            spc spcVar = (spc) tLObject;
            this.K = spcVar.next_offset;
            int i = spcVar.count;
            if (i != 0) {
                this.Y = i;
            } else if (this.Y == 0) {
                this.Y = spcVar.forwards.size();
            }
            this.Z = this.K == null;
            getMessagesController().j4(spcVar.chats, false);
            getMessagesController().q4(spcVar.users, false);
            ArrayList<f7c> arrayList = spcVar.forwards;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                f7c f7cVar = arrayList.get(i2);
                i2++;
                f7c f7cVar2 = f7cVar;
                boolean z = f7cVar2 instanceof h7c;
                ArrayList arrayList2 = this.y;
                if (z) {
                    h7c h7cVar = (h7c) f7cVar2;
                    h7cVar.story.dialogId = dm3.n(h7cVar.peer);
                    TL_stories.StoryItem storyItem = h7cVar.story;
                    storyItem.messageId = storyItem.id;
                    vh7 vh7Var = new vh7(this.currentAccount, storyItem);
                    vh7Var.s0(false);
                    arrayList2.add(vh7Var);
                } else if (f7cVar2 instanceof g7c) {
                    arrayList2.add(new vh7(this.currentAccount, ((g7c) f7cVar2).message, false, true));
                }
            }
            w94 w94Var = this.e;
            if (w94Var != null) {
                w94Var.c();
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
        if (tLObject instanceof tpc) {
            tpc tpcVar = (tpc) tLObject;
            statsGraph = tpcVar.views_graph;
            statsGraph2 = tpcVar.reactions_by_emotion_graph;
        } else {
            TL_stats.TL_messageStats tL_messageStats = (TL_stats.TL_messageStats) tLObject;
            statsGraph = tL_messageStats.views_graph;
            statsGraph2 = tL_messageStats.reactions_by_emotion_graph;
        }
        this.r = elb.o0(statsGraph, qo6.M0(2131742976, null), 1, false);
        this.s = elb.o0(statsGraph2, qo6.M0(2131745949, null), 2, false);
        rkb rkbVar = this.r;
        if (rkbVar == null || rkbVar.d.a.length > 5) {
            u0();
            return;
        }
        this.H = false;
        rhd rhdVar = new rhd();
        rkb rkbVar2 = this.r;
        rhdVar.token = rkbVar2.g;
        long[] jArr = rkbVar2.d.a;
        rhdVar.x = jArr[jArr.length - 1];
        rhdVar.flags |= 1;
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(rhdVar, new qi5(this, this.r.g + "_" + rhdVar.x, rhdVar, (byte) 17), null, null, 0, this.a.stats_dc, 1, true), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        if (this.a != null) {
            q0();
            p0();
        } else {
            kq7.w1(this.currentAccount).j3(this.classGuid, this.b, true);
        }
        e38.f(this.currentAccount).b(this, e38.V);
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        e38.f(this.currentAccount).n(this, e38.V);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        an.a3(getParentActivity(), this.classGuid);
        ek7 ek7Var = this.d;
        if (ek7Var != null) {
            ek7Var.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            ck7 ck7Var = this.f0;
            if (ck7Var != null) {
                ck7Var.i(ord.u0(ord.xj, getResourceProvider()), ord.u0(ord.yj, getResourceProvider()));
            }
            k0();
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    public final void p0() {
        if (this.I) {
            return;
        }
        byte b = 1;
        this.I = true;
        ek7 ek7Var = this.d;
        if (ek7Var != null) {
            ek7Var.f();
        }
        vh7 vh7Var = this.n;
        if (vh7Var.I4()) {
            phd phdVar = new phd();
            phdVar.limit = 100;
            phdVar.id = vh7Var.l.id;
            phdVar.peer = getMessagesController().n1(-this.b);
            String str = this.K;
            phdVar.offset = str != null ? str : "";
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(phdVar, new yj7(this, b), null, null, 0, this.a.stats_dc, 1, true), this.classGuid);
            return;
        }
        mhd mhdVar = new mhd();
        mhdVar.limit = 100;
        TLRPC.MessageFwdHeader messageFwdHeader = vh7Var.k.fwd_from;
        if (messageFwdHeader != null) {
            mhdVar.msg_id = messageFwdHeader.saved_from_msg_id;
            mhdVar.channel = getMessagesController().j1(-vh7Var.d1());
        } else {
            mhdVar.msg_id = vh7Var.i1();
            mhdVar.channel = getMessagesController().j1(-vh7.E0(vh7Var.k));
        }
        String str2 = this.K;
        mhdVar.offset = str2 != null ? str2 : "";
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(mhdVar, new yj7(this, (byte) 2), null, null, 0, this.a.stats_dc, 1, true), this.classGuid);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void q0() {
        nhd nhdVar;
        vh7 vh7Var = this.n;
        if (vh7Var.I4()) {
            qhd qhdVar = new qhd();
            qhdVar.id = vh7Var.l.id;
            qhdVar.peer = getMessagesController().n1(-this.b);
            nhdVar = qhdVar;
        } else {
            nhd nhdVar2 = new nhd();
            TLRPC.MessageFwdHeader messageFwdHeader = vh7Var.k.fwd_from;
            if (messageFwdHeader != null) {
                nhdVar2.msg_id = messageFwdHeader.saved_from_msg_id;
                nhdVar2.channel = getMessagesController().j1(-vh7Var.d1());
                nhdVar = nhdVar2;
            } else {
                nhdVar2.msg_id = vh7Var.i1();
                nhdVar2.channel = getMessagesController().j1(-vh7.E0(vh7Var.k));
                nhdVar = nhdVar2;
            }
        }
        getConnectionsManager().sendRequest(nhdVar, new yj7(this, (byte) 0), null, null, 0, this.a.stats_dc, 1, true);
    }

    public final void r0(View view) {
        if (view instanceof sw6) {
            sw6 sw6Var = (sw6) view;
            int u0 = ord.u0(ord.s6, getResourceProvider());
            int u02 = ord.u0(ord.h6, getResourceProvider());
            sw6Var.S = true;
            sw6Var.L = u0;
            sw6Var.M = u02;
            sw6Var.d(0);
        } else if (view instanceof pkb) {
            ((pkb) view).d();
            qsd.h(ord.X5, getResourceProvider(), view);
        } else {
            boolean z = view instanceof iva;
            if (z && (view.getBackground() instanceof kr2) && (((kr2) view.getBackground()).a instanceof ColorDrawable)) {
                ((ColorDrawable) ((kr2) view.getBackground()).a).setColor(ord.u0(ord.U6, getResourceProvider()));
                view.invalidate();
            } else if (z) {
                kr2 kr2Var = new kr2(new ColorDrawable(ord.u0(ord.U6, getResourceProvider())), ord.Y0(a.b, R.drawable.greydivider, ord.V6), 0, 0);
                kr2Var.x = true;
                view.setBackground(kr2Var);
            } else if (view instanceof qn1) {
                ((qn1) view).a();
            } else if (view instanceof fk7) {
                int i = fk7.d;
                ((fk7) view).a();
                qsd.h(ord.X5, getResourceProvider(), view);
            }
        }
        if (view instanceof o94) {
            qsd.h(ord.X5, getResourceProvider(), view);
        }
    }

    public final void s0() {
        vh7 vh7Var = this.n;
        boolean I4 = vh7Var.I4();
        ck7 ck7Var = this.f0;
        if (!I4) {
            ck7Var.setTitle(qo6.M0(2131746661, null));
            TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(this.b));
            if (O0 == null || this.c0) {
                return;
            }
            this.f0.setChatAvatar(O0);
            return;
        }
        ck7Var.setTitle(qo6.M0(2131743908, null));
        ck7 ck7Var2 = this.f0;
        if (ck7Var2.getSubtitleTextView() != null) {
            ck7Var2.getSubtitleTextView().setVisibility(8);
        }
        ck7 ck7Var3 = this.f0;
        ck7Var3.b = true;
        ck7Var3.setStoriesForceState(1);
        ArrayList arrayList = vh7Var.p0;
        if (arrayList != null) {
            this.f0.getAvatarImageView().j(oz5.f(hk4.y(arrayList, an.b1(false), false, null, false), vh7Var.n0), "50_50", oz5.f(hk4.y(vh7Var.p0, 50, false, null, false), vh7Var.n0), "b1", 0, this.n);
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
            y.a(0, R.drawable.ic_ab_other).e(1, R.drawable.msg_stats, qo6.M0(2131743005, null));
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
                this.X.animate().alpha(0.0f).setListener(new jo4((Object) this, (byte) 28));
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
        ek7 ek7Var = this.d;
        if (ek7Var != null) {
            ek7Var.f();
        }
    }

    public gk7(long j, vh7 vh7Var, boolean z) {
        super(null);
        this.w = new hs(15);
        this.y = new ArrayList();
        this.K = null;
        this.V = new ru(0);
        this.d0 = new ak7(this, (byte) 0);
        this.n = vh7Var;
        this.c = 0;
        this.b = j;
        this.a = getMessagesController().P0(j);
        this.h0 = z;
    }
}
