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
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public class dd7 extends e implements uv7 {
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
    public final du V;
    public sa9 W;
    public LinearLayout X;
    public int Y;
    public boolean Z;
    public vub a;
    public ImageReceiver a0;
    public final long b;
    public boolean b0;
    public final int c;
    public boolean c0;
    public bd7 d;
    public final bv6 d0;
    public g64 e;
    public FrameLayout e0;
    public kf9 f;
    public xr1 f0;
    public mh0 g0;
    public tb6 h;
    public final boolean h0;
    public x9b i0;
    public final xa7 n;
    public m9b r;
    public m9b s;
    public final ur w;
    public uy x;
    public final ArrayList y;

    public dd7(xa7 xa7Var) {
        super(null);
        long j;
        this.w = new ur(15);
        this.y = new ArrayList();
        this.K = null;
        this.V = new du(0);
        this.d0 = new bv6(this, (byte) 4);
        this.n = xa7Var;
        if (xa7Var.k.fwd_from == null) {
            j = xa7Var.y0();
            this.b = j;
            this.c = xa7Var.j1();
        } else {
            j = -xa7Var.d1();
            this.b = j;
            this.c = xa7Var.k.fwd_msg_id;
        }
        this.a = getMessagesController().P0(j);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(aje.O7));
        hashSet.add(Integer.valueOf(aje.N7));
        hashSet.add(Integer.valueOf(aje.M7));
        hashSet.add(Integer.valueOf(aje.L7));
        hashSet.add(Integer.valueOf(aje.K7));
        hashSet.add(Integer.valueOf(aje.J7));
        hashSet.add(Integer.valueOf(aje.I7));
        hashSet.add(Integer.valueOf(aje.D7));
        hashSet.add(Integer.valueOf(aje.F6));
        hashSet.add(Integer.valueOf(aje.V6));
        hashSet.add(Integer.valueOf(aje.X6));
        hashSet.add(Integer.valueOf(aje.c6));
        hashSet.add(Integer.valueOf(aje.m8));
        hashSet.add(Integer.valueOf(aje.ak));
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
        xr1 xr1Var;
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        cke.h(aje.U6, getResourceProvider(), frameLayout);
        FrameLayout frameLayout2 = (FrameLayout) this.fragmentView;
        g64 g64Var = new g64(context, null);
        this.e = g64Var;
        g64Var.setText(ki6.M0(2131747736, null));
        this.e.setVisibility(8);
        LinearLayout linearLayout = new LinearLayout(context);
        this.X = linearLayout;
        byte b = 1;
        linearLayout.setOrientation(1);
        sa9 sa9Var = new sa9(context);
        this.W = sa9Var;
        sa9Var.setAutoRepeat(true);
        this.W.f(R.raw.statistic_preload, yv7.E1, yv7.E1, null);
        this.W.d();
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(nm.o());
        int i2 = aje.xj;
        cke.X(textView, i2, getResourceProvider());
        textView.setTag(Integer.valueOf(i2));
        textView.setText(ki6.M0(2131748416, null));
        textView.setGravity(1);
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 15.0f);
        int i3 = aje.yj;
        cke.X(textView2, i3, getResourceProvider());
        textView2.setTag(Integer.valueOf(i3));
        textView2.setText(ki6.M0(2131748415, null));
        textView2.setGravity(1);
        this.X.addView(this.W, nqh.t(yv7.E1, yv7.E1, 1, 0, 0, 0, 20));
        this.X.addView(textView, nqh.t(-2, -2, 1, 0, 0, 0, 10));
        this.X.addView(textView2, nqh.r(-2, -2, 1));
        this.X.setAlpha(0.0f);
        frameLayout2.addView(this.X, nqh.d(yv7.P3, -2.0f, 17, 0.0f, 0.0f, 0.0f, 30.0f));
        kf9 kf9Var = new kf9(context, getResourceProvider());
        this.f = kf9Var;
        kf9Var.z1();
        kf9 kf9Var2 = this.f;
        tb6 tb6Var = new tb6(1, false);
        this.h = tb6Var;
        kf9Var2.setLayoutManager(tb6Var);
        ((fua) this.f.getItemAnimator()).m = false;
        kf9 kf9Var3 = this.f;
        bd7 bd7Var = new bd7(this, context);
        this.d = bd7Var;
        kf9Var3.setAdapter(bd7Var);
        this.f.setVerticalScrollbarPosition(ki6.a0 ? 1 : 2);
        this.actionBar.setAdaptiveBackground(this.f);
        byte b2 = 15;
        this.f.setOnItemClickListener(new dl4(this, b2));
        this.f.setOnItemLongClickListener(new vl6(this, b2));
        this.f.setOnScrollListener(new rc7(this, b));
        this.e.c();
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.e0 = frameLayout3;
        frameLayout3.addView(this.f, nqh.c(-1.0f, -1));
        this.e0.addView(this.e, nqh.c(-1.0f, -1));
        this.e0.setVisibility(8);
        frameLayout2.addView(this.e0, nqh.c(-1.0f, -1));
        nm.i3(this.d0, 300L);
        u0();
        this.f.setEmptyView(this.e);
        this.f0 = new xr1(this, context);
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.a0 = imageReceiver;
        imageReceiver.n0(this.f0);
        this.a0.o0(nm.M(9.0f));
        this.c0 = false;
        xa7 xa7Var = this.n;
        int i4 = 50;
        if (xa7Var.J4()) {
            i = i3;
        } else {
            if (!xa7Var.B5() && (xa7.e4(xa7Var.k) || xa7Var.Y3() || xa7.Y4(xa7Var.k))) {
                String str = xa7Var.m5() ? xa7Var.k.media.webpage.type : null;
                if (!"app".equals(str) && !"profile".equals(str) && !"article".equals(str) && (str == null || !str.startsWith("telegram_"))) {
                    TLRPC.PhotoSize y = og4.y(xa7Var.p0, 50, false, null, false);
                    TLRPC.PhotoSize y2 = og4.y(xa7Var.p0, nm.b1(false), false, null, false);
                    if (y == y2) {
                        y2 = null;
                    }
                    if (y != null) {
                        this.c0 = true;
                        this.b0 = xa7.Y4(xa7Var.k);
                        String t = og4.t(null, y2);
                        if (xa7Var.z0 || au3.q(this.currentAccount).d(xa7Var) || og4.I(this.currentAccount).V(t)) {
                            int i5 = (xa7Var.D != 1 || y2 == null) ? 0 : y2.size;
                            ImageReceiver imageReceiver2 = this.a0;
                            yt5 f = yt5.f(y2, xa7Var.n0);
                            yt5 f2 = yt5.f(y, xa7Var.n0);
                            i = i3;
                            imageReceiver2.X(f, "50_50", f2, "50_50", null, i5, null, this.n, 0);
                            if (TextUtils.isEmpty(xa7Var.z)) {
                                charSequence = xa7Var.z;
                            } else {
                                boolean isEmpty = TextUtils.isEmpty(xa7Var.k.message);
                                CharSequence charSequence2 = xa7Var.v;
                                if (isEmpty) {
                                    charSequence = charSequence2;
                                } else {
                                    if (charSequence2.length() > 150) {
                                        charSequence2 = charSequence2.subSequence(0, yv7.f2);
                                    }
                                    charSequence = nz3.m(charSequence2, this.f0.getSubtitlePaint().getFontMetricsInt(), false, null, 0);
                                }
                            }
                            if (!xa7.Y4(xa7Var.k) || xa7.e4(xa7Var.k)) {
                                xr1Var = this.f0;
                                if (xr1Var.getSubtitleTextView() != null) {
                                    xr1Var.getSubtitleTextView().setVisibility(8);
                                }
                            } else {
                                this.f0.setSubtitle(charSequence);
                            }
                        } else {
                            this.a0.Y(null, null, yt5.f(y, xa7Var.n0), "50_50", null, this.n, 0);
                        }
                    }
                }
            }
            i = i3;
            if (TextUtils.isEmpty(xa7Var.z)) {
            }
            if (xa7.Y4(xa7Var.k)) {
            }
            xr1Var = this.f0;
            if (xr1Var.getSubtitleTextView() != null) {
            }
        }
        if (this.c0 || xa7Var.J4()) {
            this.f0.setRightAvatarPadding(-nm.M(3.0f));
        } else {
            i4 = 56;
        }
        this.actionBar.addView(this.f0, 0, nqh.d(-2, -1.0f, 51, !this.inPreviewMode ? i4 : 0.0f, 0.0f, 40.0f, 0.0f));
        s0();
        this.f0.i(aje.u0(i2, getResourceProvider()), aje.u0(i, getResourceProvider()));
        View subtitleTextView = this.f0.getSubtitleTextView();
        if (subtitleTextView instanceof hua) {
            ((hua) subtitleTextView).setLinkTextColor(aje.u0(i, getResourceProvider()));
        }
        cke.l(this.actionBar, 1, aje.A6, getResourceProvider());
        cke.l(this.actionBar, 3, aje.t8, getResourceProvider());
        this.actionBar.setBackButtonDrawable(new ff0(false));
        this.actionBar.setActionBarMenuOnItemClick(new fz5(this, (byte) 10));
        this.f0.setOnClickListener(new hq6(this, (byte) 4));
        t0();
        return this.fragmentView;
    }

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yv7.V) {
            vub vubVar = (vub) objArr[0];
            if (this.a == null && vubVar.id == this.b) {
                s0();
                this.a = vubVar;
                q0();
                p0();
                t0();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        v20 v20Var = new v20(this, (byte) 11);
        xr1 xr1Var = this.f0;
        arrayList.add(new eke(xr1Var != null ? xr1Var.getTitleTextView() : null, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.xj));
        xr1 xr1Var2 = this.f0;
        arrayList.add(new eke(aje.yj, xr1Var2 != null ? xr1Var2.getSubtitleTextView() : null));
        arrayList.add(new eke(this.f, 0, new Class[]{kq6.class}, new String[]{"statusColor"}, (Drawable[]) null, v20Var, aje.s6));
        arrayList.add(new eke(this.f, 0, new Class[]{kq6.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, v20Var, aje.h6));
        arrayList.add(new eke(this.actionBar, TLObject.FLAG_31, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.A8));
        arrayList.add(new eke(this.actionBar, TLObject.FLAG_30, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.y8));
        arrayList.add(new eke(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.z8));
        z9b.v0(this.r, arrayList, v20Var);
        z9b.v0(this.s, arrayList, v20Var);
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public boolean isLightStatusBar() {
        return ro2.h(aje.u0(aje.X5, getResourceProvider())) > 0.699999988079071d;
    }

    public final void k0() {
        kf9 kf9Var;
        kf9 kf9Var2;
        kf9 kf9Var3;
        kf9 kf9Var4;
        kf9 kf9Var5 = this.f;
        if (kf9Var5 != null) {
            int childCount = kf9Var5.getChildCount();
            int i = 0;
            int i2 = 0;
            while (true) {
                kf9Var = this.f;
                if (i2 >= childCount) {
                    break;
                }
                r0(kf9Var.getChildAt(i2));
                i2++;
            }
            int hiddenChildCount = kf9Var.getHiddenChildCount();
            int i3 = 0;
            while (true) {
                kf9Var2 = this.f;
                if (i3 >= hiddenChildCount) {
                    break;
                }
                r0(kf9Var2.Z(i3));
                i3++;
            }
            int cachedChildCount = kf9Var2.getCachedChildCount();
            int i4 = 0;
            while (true) {
                kf9Var3 = this.f;
                if (i4 >= cachedChildCount) {
                    break;
                }
                r0(kf9Var3.S(i4));
                i4++;
            }
            int attachedScrapChildCount = kf9Var3.getAttachedScrapChildCount();
            while (true) {
                kf9Var4 = this.f;
                if (i >= attachedScrapChildCount) {
                    break;
                }
                r0(kf9Var4.R(i));
                i++;
            }
            kf9Var4.getRecycledViewPool().a();
        }
        mh0 mh0Var = this.g0;
        if (mh0Var != null) {
            mh0Var.b = true;
        }
        xr1 xr1Var = this.f0;
        View subtitleTextView = xr1Var == null ? null : xr1Var.getSubtitleTextView();
        if (subtitleTextView instanceof hua) {
            ((hua) subtitleTextView).setLinkTextColor(aje.u0(aje.yj, getResourceProvider()));
        }
    }

    public final boolean l0(xa7 xa7Var) {
        if (!xa7Var.J4() || !(xa7Var.l instanceof TL_stories.TL_storyItemDeleted)) {
            return false;
        }
        du2.v(null, 2131744056, u41.b0(this), R.raw.story_bomb1, 36);
        return true;
    }

    public final /* synthetic */ void m0(TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tL_error == null) {
            hhd hhdVar = (hhd) tLObject;
            this.K = hhdVar.next_offset;
            int i = hhdVar.count;
            if (i != 0) {
                this.Y = i;
            } else if (this.Y == 0) {
                this.Y = hhdVar.forwards.size();
            }
            this.Z = this.K == null;
            getMessagesController().j4(hhdVar.chats, false);
            getMessagesController().q4(hhdVar.users, false);
            ArrayList<ykc> arrayList = hhdVar.forwards;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                ykc ykcVar = arrayList.get(i2);
                i2++;
                ykc ykcVar2 = ykcVar;
                boolean z = ykcVar2 instanceof alc;
                ArrayList arrayList2 = this.y;
                if (z) {
                    alc alcVar = (alc) ykcVar2;
                    alcVar.story.dialogId = fj3.n(alcVar.peer);
                    TL_stories.StoryItem storyItem = alcVar.story;
                    storyItem.messageId = storyItem.id;
                    xa7 xa7Var = new xa7(this.currentAccount, storyItem);
                    xa7Var.s0(false);
                    arrayList2.add(xa7Var);
                } else if (ykcVar2 instanceof zkc) {
                    arrayList2.add(new xa7(this.currentAccount, ((zkc) ykcVar2).message, false, true));
                }
            }
            g64 g64Var = this.e;
            if (g64Var != null) {
                g64Var.c();
            }
        }
        this.J = true;
        this.I = false;
        u0();
    }

    public final /* synthetic */ void n0(TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tL_error == null) {
            hhd hhdVar = (hhd) tLObject;
            this.K = hhdVar.next_offset;
            int i = hhdVar.count;
            if (i != 0) {
                this.Y = i;
            } else if (this.Y == 0) {
                this.Y = hhdVar.forwards.size();
            }
            this.Z = this.K == null;
            getMessagesController().j4(hhdVar.chats, false);
            getMessagesController().q4(hhdVar.users, false);
            ArrayList<ykc> arrayList = hhdVar.forwards;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                ykc ykcVar = arrayList.get(i2);
                i2++;
                ykc ykcVar2 = ykcVar;
                boolean z = ykcVar2 instanceof alc;
                ArrayList arrayList2 = this.y;
                if (z) {
                    alc alcVar = (alc) ykcVar2;
                    alcVar.story.dialogId = fj3.n(alcVar.peer);
                    TL_stories.StoryItem storyItem = alcVar.story;
                    storyItem.messageId = storyItem.id;
                    xa7 xa7Var = new xa7(this.currentAccount, storyItem);
                    xa7Var.s0(false);
                    arrayList2.add(xa7Var);
                } else if (ykcVar2 instanceof zkc) {
                    arrayList2.add(new xa7(this.currentAccount, ((zkc) ykcVar2).message, false, true));
                }
            }
            g64 g64Var = this.e;
            if (g64Var != null) {
                g64Var.c();
            }
        }
        this.J = true;
        this.I = false;
        u0();
    }

    public final void o0(TLObject tLObject, TLRPC.TL_error tL_error) {
        grc grcVar;
        grc grcVar2;
        this.H = true;
        if (tL_error != null) {
            u0();
            return;
        }
        if (tLObject instanceof ihd) {
            ihd ihdVar = (ihd) tLObject;
            grcVar = ihdVar.views_graph;
            grcVar2 = ihdVar.reactions_by_emotion_graph;
        } else {
            fhd fhdVar = (fhd) tLObject;
            grcVar = fhdVar.views_graph;
            grcVar2 = fhdVar.reactions_by_emotion_graph;
        }
        this.r = z9b.o0(grcVar, ki6.M0(2131742976, null), 1, false);
        this.s = z9b.o0(grcVar2, ki6.M0(2131745949, null), 2, false);
        m9b m9bVar = this.r;
        if (m9bVar == null || m9bVar.d.a.length > 5) {
            u0();
            return;
        }
        this.H = false;
        p9e p9eVar = new p9e();
        m9b m9bVar2 = this.r;
        p9eVar.token = m9bVar2.g;
        long[] jArr = m9bVar2.d.a;
        p9eVar.x = jArr[jArr.length - 1];
        p9eVar.flags |= 1;
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(p9eVar, new me5(this, this.r.g + "_" + p9eVar.x, p9eVar, (byte) 14), null, null, 0, this.a.stats_dc, 1, true), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        if (this.a != null) {
            q0();
            p0();
        } else {
            gj7.w1(this.currentAccount).j3(this.classGuid, this.b, true);
        }
        yv7.f(this.currentAccount).b(this, yv7.V);
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        yv7.f(this.currentAccount).n(this, yv7.V);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        nm.a3(getParentActivity(), this.classGuid);
        bd7 bd7Var = this.d;
        if (bd7Var != null) {
            bd7Var.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            xr1 xr1Var = this.f0;
            if (xr1Var != null) {
                xr1Var.i(aje.u0(aje.xj, getResourceProvider()), aje.u0(aje.yj, getResourceProvider()));
            }
            k0();
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    public final void p0() {
        if (this.I) {
            return;
        }
        byte b = 1;
        this.I = true;
        bd7 bd7Var = this.d;
        if (bd7Var != null) {
            bd7Var.f();
        }
        xa7 xa7Var = this.n;
        if (xa7Var.J4()) {
            n9e n9eVar = new n9e();
            n9eVar.limit = 100;
            n9eVar.id = xa7Var.l.id;
            n9eVar.peer = getMessagesController().n1(-this.b);
            String str = this.K;
            n9eVar.offset = str != null ? str : "";
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(n9eVar, new yc7(this, b), null, null, 0, this.a.stats_dc, 1, true), this.classGuid);
            return;
        }
        k9e k9eVar = new k9e();
        k9eVar.limit = 100;
        hfc hfcVar = xa7Var.k.fwd_from;
        if (hfcVar != null) {
            k9eVar.msg_id = hfcVar.saved_from_msg_id;
            k9eVar.channel = getMessagesController().j1(-xa7Var.d1());
        } else {
            k9eVar.msg_id = xa7Var.j1();
            k9eVar.channel = getMessagesController().j1(-xa7.E0(xa7Var.k));
        }
        String str2 = this.K;
        k9eVar.offset = str2 != null ? str2 : "";
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(k9eVar, new yc7(this, (byte) 2), null, null, 0, this.a.stats_dc, 1, true), this.classGuid);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void q0() {
        l9e l9eVar;
        xa7 xa7Var = this.n;
        if (xa7Var.J4()) {
            o9e o9eVar = new o9e();
            o9eVar.id = xa7Var.l.id;
            o9eVar.peer = getMessagesController().n1(-this.b);
            l9eVar = o9eVar;
        } else {
            l9e l9eVar2 = new l9e();
            hfc hfcVar = xa7Var.k.fwd_from;
            if (hfcVar != null) {
                l9eVar2.msg_id = hfcVar.saved_from_msg_id;
                l9eVar2.channel = getMessagesController().j1(-xa7Var.d1());
                l9eVar = l9eVar2;
            } else {
                l9eVar2.msg_id = xa7Var.j1();
                l9eVar2.channel = getMessagesController().j1(-xa7.E0(xa7Var.k));
                l9eVar = l9eVar2;
            }
        }
        getConnectionsManager().sendRequest(l9eVar, new yc7(this, (byte) 0), null, null, 0, this.a.stats_dc, 1, true);
    }

    public final void r0(View view) {
        if (view instanceof kq6) {
            kq6 kq6Var = (kq6) view;
            int u0 = aje.u0(aje.s6, getResourceProvider());
            int u02 = aje.u0(aje.h6, getResourceProvider());
            kq6Var.S = true;
            kq6Var.L = u0;
            kq6Var.M = u02;
            kq6Var.d(0);
        } else if (view instanceof k9b) {
            ((k9b) view).d();
            cke.h(aje.X5, getResourceProvider(), view);
        } else {
            boolean z = view instanceof yka;
            if (z && (view.getBackground() instanceof vo2) && (((vo2) view.getBackground()).a instanceof ColorDrawable)) {
                ((ColorDrawable) ((vo2) view.getBackground()).a).setColor(aje.u0(aje.U6, getResourceProvider()));
                view.invalidate();
            } else if (z) {
                vo2 vo2Var = new vo2(new ColorDrawable(aje.u0(aje.U6, getResourceProvider())), aje.Y0(a.b, R.drawable.greydivider, aje.V6), 0, 0);
                vo2Var.x = true;
                view.setBackground(vo2Var);
            } else if (view instanceof fm1) {
                ((fm1) view).a();
            } else if (view instanceof cd7) {
                int i = cd7.d;
                ((cd7) view).a();
                cke.h(aje.X5, getResourceProvider(), view);
            }
        }
        if (view instanceof y54) {
            cke.h(aje.X5, getResourceProvider(), view);
        }
    }

    public final void s0() {
        xa7 xa7Var = this.n;
        boolean J4 = xa7Var.J4();
        xr1 xr1Var = this.f0;
        if (!J4) {
            xr1Var.setTitle(ki6.M0(2131746661, null));
            tub O0 = getMessagesController().O0(Long.valueOf(this.b));
            if (O0 == null || this.c0) {
                return;
            }
            this.f0.setChatAvatar(O0);
            return;
        }
        xr1Var.setTitle(ki6.M0(2131743908, null));
        xr1 xr1Var2 = this.f0;
        if (xr1Var2.getSubtitleTextView() != null) {
            xr1Var2.getSubtitleTextView().setVisibility(8);
        }
        xr1 xr1Var3 = this.f0;
        xr1Var3.b = true;
        xr1Var3.setStoriesForceState(1);
        ArrayList arrayList = xa7Var.p0;
        if (arrayList != null) {
            this.f0.getAvatarImageView().i(yt5.f(og4.y(arrayList, nm.b1(false), false, null, false), xa7Var.n0), "50_50", yt5.f(og4.y(xa7Var.p0, 50, false, null, false), xa7Var.n0), "b1", 0, this.n);
            this.f0.setClipChildren(false);
            this.f0.getAvatarImageView().setScaleX(0.96f);
            this.f0.getAvatarImageView().setScaleY(0.96f);
        }
    }

    public final void t0() {
        vub vubVar;
        if (this.h0 && (vubVar = this.a) != null && vubVar.can_view_stats) {
            r6 y = this.actionBar.y();
            ArrayList arrayList = y.e;
            if (arrayList != null) {
                arrayList.clear();
            }
            y.removeAllViews();
            y.a(0, R.drawable.ic_ab_other).e(1, R.drawable.msg_stats, ki6.M0(2131743005, null));
        }
    }

    public final void u0() {
        du duVar = this.V;
        duVar.clear();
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
            nm.r(this.d0);
            if (this.e0.getVisibility() == 8) {
                this.X.animate().alpha(0.0f).setListener(new ti4((Object) this, (byte) 29));
                this.e0.setVisibility(0);
                this.e0.setAlpha(0.0f);
                this.e0.animate().alpha(1.0f).start();
            }
            int i = this.U;
            this.S = i;
            this.R = i + 1;
            this.U = i + 3;
            duVar.add(Integer.valueOf(i + 2));
            if (this.r != null) {
                int i2 = this.U;
                this.P = i2;
                this.U = i2 + 2;
                duVar.add(Integer.valueOf(i2 + 1));
            }
            if (this.s != null) {
                int i3 = this.U;
                this.Q = i3;
                this.U = i3 + 2;
                duVar.add(Integer.valueOf(i3 + 1));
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
                duVar.add(Integer.valueOf(size + 1));
                if (!this.Z) {
                    int i6 = this.U;
                    this.U = i6 + 1;
                    this.O = i6;
                }
            }
        }
        bd7 bd7Var = this.d;
        if (bd7Var != null) {
            bd7Var.f();
        }
    }

    public dd7(long j, xa7 xa7Var, boolean z) {
        super(null);
        this.w = new ur(15);
        this.y = new ArrayList();
        this.K = null;
        this.V = new du(0);
        this.d0 = new bv6(this, (byte) 4);
        this.n = xa7Var;
        this.c = 0;
        this.b = j;
        this.a = getMessagesController().P0(j);
        this.h0 = z;
    }
}
