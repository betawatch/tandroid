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
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class o77 extends e implements fq7 {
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
    public final eu V;
    public p39 W;
    public LinearLayout X;
    public int Y;
    public boolean Z;
    public nlb a;
    public ImageReceiver a0;
    public final long b;
    public boolean b0;
    public final int c;
    public boolean c0;
    public st d;
    public final ci6 d0;
    public q24 e;
    public FrameLayout e0;
    public a89 f;
    public yq1 f0;
    public fh0 g0;
    public h66 h;
    public final boolean h0;
    public rza i0;
    public final n57 n;
    public hza r;
    public hza s;
    public final wr w;
    public py x;
    public final ArrayList y;

    public o77(n57 n57Var) {
        super(null);
        long j;
        this.w = new wr(15);
        this.y = new ArrayList();
        this.K = null;
        this.V = new eu(0);
        this.d0 = new ci6(this, (byte) 7);
        this.n = n57Var;
        if (n57Var.k.fwd_from == null) {
            j = n57Var.y0();
            this.b = j;
            this.c = n57Var.j1();
        } else {
            j = -n57Var.d1();
            this.b = j;
            this.c = n57Var.k.fwd_msg_id;
        }
        this.a = getMessagesController().P0(j);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(eve.O7));
        hashSet.add(Integer.valueOf(eve.N7));
        hashSet.add(Integer.valueOf(eve.M7));
        hashSet.add(Integer.valueOf(eve.L7));
        hashSet.add(Integer.valueOf(eve.K7));
        hashSet.add(Integer.valueOf(eve.J7));
        hashSet.add(Integer.valueOf(eve.I7));
        hashSet.add(Integer.valueOf(eve.D7));
        hashSet.add(Integer.valueOf(eve.F6));
        hashSet.add(Integer.valueOf(eve.V6));
        hashSet.add(Integer.valueOf(eve.X6));
        hashSet.add(Integer.valueOf(eve.c6));
        hashSet.add(Integer.valueOf(eve.m8));
        hashSet.add(Integer.valueOf(eve.ak));
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x02aa  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x02f3  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x02ad  */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View createView(Context context) {
        int i;
        CharSequence charSequence;
        yq1 yq1Var;
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        fwe.h(eve.U6, getResourceProvider(), frameLayout);
        FrameLayout frameLayout2 = (FrameLayout) this.fragmentView;
        q24 q24Var = new q24(context, null);
        this.e = q24Var;
        q24Var.setText(md6.M0(2131747703, null));
        this.e.setVisibility(8);
        LinearLayout linearLayout = new LinearLayout(context);
        this.X = linearLayout;
        linearLayout.setOrientation(1);
        p39 p39Var = new p39(context);
        this.W = p39Var;
        p39Var.setAutoRepeat(true);
        this.W.f(R.raw.statistic_preload, jq7.E1, jq7.E1, null);
        this.W.d();
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(pm.o());
        int i2 = eve.xj;
        fwe.X(textView, i2, getResourceProvider());
        textView.setTag(Integer.valueOf(i2));
        textView.setText(md6.M0(2131748413, null));
        textView.setGravity(1);
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 15.0f);
        int i3 = eve.yj;
        fwe.X(textView2, i3, getResourceProvider());
        textView2.setTag(Integer.valueOf(i3));
        textView2.setText(md6.M0(2131748412, null));
        textView2.setGravity(1);
        this.X.addView(this.W, f2i.t(jq7.E1, jq7.E1, 1, 0, 0, 0, 20));
        this.X.addView(textView, f2i.t(-2, -2, 1, 0, 0, 0, 10));
        this.X.addView(textView2, f2i.r(-2, -2, 1));
        this.X.setAlpha(0.0f);
        frameLayout2.addView(this.X, f2i.d(240, -2.0f, 17, 0.0f, 0.0f, 0.0f, 30.0f));
        a89 a89Var = new a89(context, getResourceProvider());
        this.f = a89Var;
        a89Var.z1();
        a89 a89Var2 = this.f;
        h66 h66Var = new h66(1, false);
        this.h = h66Var;
        a89Var2.setLayoutManager(h66Var);
        ((lka) this.f.getItemAnimator()).m = false;
        a89 a89Var3 = this.f;
        byte b = 15;
        st stVar = new st(b, context, this);
        this.d = stVar;
        a89Var3.setAdapter(stVar);
        byte b2 = 2;
        this.f.setVerticalScrollbarPosition(md6.a0 ? 1 : 2);
        this.actionBar.setAdaptiveBackground(this.f);
        this.f.setOnItemClickListener(new ah4(this, b));
        this.f.setOnItemLongClickListener(new l36(this, (byte) 19));
        this.f.setOnScrollListener(new d67(this, b2));
        this.e.c();
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.e0 = frameLayout3;
        frameLayout3.addView(this.f, f2i.c(-1.0f, -1));
        this.e0.addView(this.e, f2i.c(-1.0f, -1));
        this.e0.setVisibility(8);
        frameLayout2.addView(this.e0, f2i.c(-1.0f, -1));
        pm.i3(this.d0, 300L);
        u0();
        this.f.setEmptyView(this.e);
        this.f0 = new yq1(this, context);
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.a0 = imageReceiver;
        imageReceiver.n0(this.f0);
        this.a0.o0(pm.M(9.0f));
        this.c0 = false;
        n57 n57Var = this.n;
        int i4 = 50;
        if (n57Var.K4()) {
            i = i3;
        } else {
            if (!n57Var.C5() && (n57.f4(n57Var.k) || n57Var.Z3() || n57.Z4(n57Var.k))) {
                String str = n57Var.n5() ? n57Var.k.media.webpage.type : null;
                if (!"app".equals(str) && !"profile".equals(str) && !"article".equals(str) && (str == null || !str.startsWith("telegram_"))) {
                    qnc y = sc4.y(n57Var.p0, 50, false, null, false);
                    qnc y2 = sc4.y(n57Var.p0, pm.b1(false), false, null, false);
                    if (y == y2) {
                        y2 = null;
                    }
                    if (y != null) {
                        this.c0 = true;
                        this.b0 = n57.Z4(n57Var.k);
                        String t = sc4.t(null, y2);
                        if (n57Var.z0 || cr3.q(this.currentAccount).d(n57Var) || sc4.I(this.currentAccount).V(t)) {
                            int i5 = (n57Var.D != 1 || y2 == null) ? 0 : y2.size;
                            ImageReceiver imageReceiver2 = this.a0;
                            vo5 f = vo5.f(y2, n57Var.n0);
                            vo5 f2 = vo5.f(y, n57Var.n0);
                            i = i3;
                            imageReceiver2.X(f, "50_50", f2, "50_50", null, i5, null, this.n, 0);
                            if (TextUtils.isEmpty(n57Var.z)) {
                                charSequence = n57Var.z;
                            } else {
                                boolean isEmpty = TextUtils.isEmpty(n57Var.k.message);
                                CharSequence charSequence2 = n57Var.v;
                                if (isEmpty) {
                                    charSequence = charSequence2;
                                } else {
                                    if (charSequence2.length() > 150) {
                                        charSequence2 = charSequence2.subSequence(0, jq7.f2);
                                    }
                                    charSequence = lw3.m(charSequence2, this.f0.getSubtitlePaint().getFontMetricsInt(), false, null, 0);
                                }
                            }
                            if (!n57.Z4(n57Var.k) || n57.f4(n57Var.k)) {
                                yq1Var = this.f0;
                                if (yq1Var.getSubtitleTextView() != null) {
                                    yq1Var.getSubtitleTextView().setVisibility(8);
                                }
                            } else {
                                this.f0.setSubtitle(charSequence);
                            }
                        } else {
                            this.a0.Y(null, null, vo5.f(y, n57Var.n0), "50_50", null, this.n, 0);
                        }
                    }
                }
            }
            i = i3;
            if (TextUtils.isEmpty(n57Var.z)) {
            }
            if (n57.Z4(n57Var.k)) {
            }
            yq1Var = this.f0;
            if (yq1Var.getSubtitleTextView() != null) {
            }
        }
        if (this.c0 || n57Var.K4()) {
            this.f0.setRightAvatarPadding(-pm.M(3.0f));
        } else {
            i4 = 56;
        }
        this.actionBar.addView(this.f0, 0, f2i.d(-2, -1.0f, 51, !this.inPreviewMode ? i4 : 0.0f, 0.0f, 40.0f, 0.0f));
        s0();
        this.f0.i(eve.u0(i2, getResourceProvider()), eve.u0(i, getResourceProvider()));
        View subtitleTextView = this.f0.getSubtitleTextView();
        if (subtitleTextView instanceof nka) {
            ((nka) subtitleTextView).setLinkTextColor(eve.u0(i, getResourceProvider()));
        }
        fwe.l(this.actionBar, 1, eve.A6, getResourceProvider());
        fwe.l(this.actionBar, 3, eve.t8, getResourceProvider());
        this.actionBar.setBackButtonDrawable(new ye0(false));
        this.actionBar.setActionBarMenuOnItemClick(new kn5(this, (byte) 12));
        this.f0.setOnClickListener(new gl6(this, (byte) 4));
        t0();
        return this.fragmentView;
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == jq7.V) {
            nlb nlbVar = (nlb) objArr[0];
            if (this.a == null && nlbVar.id == this.b) {
                s0();
                this.a = nlbVar;
                p0();
                n0();
                t0();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        p20 p20Var = new p20(this, (byte) 11);
        yq1 yq1Var = this.f0;
        arrayList.add(new hwe(yq1Var != null ? yq1Var.getTitleTextView() : null, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.xj));
        yq1 yq1Var2 = this.f0;
        arrayList.add(new hwe(eve.yj, yq1Var2 != null ? yq1Var2.getSubtitleTextView() : null));
        arrayList.add(new hwe(this.f, 0, new Class[]{il6.class}, new String[]{"statusColor"}, (Drawable[]) null, p20Var, eve.s6));
        arrayList.add(new hwe(this.f, 0, new Class[]{il6.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, p20Var, eve.h6));
        arrayList.add(new hwe(this.actionBar, TLObject.FLAG_31, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.A8));
        arrayList.add(new hwe(this.actionBar, TLObject.FLAG_30, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.y8));
        arrayList.add(new hwe(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.z8));
        tza.v0(this.r, arrayList, p20Var);
        tza.v0(this.s, arrayList, p20Var);
        return arrayList;
    }

    public final void i0() {
        a89 a89Var;
        a89 a89Var2;
        a89 a89Var3;
        a89 a89Var4;
        a89 a89Var5 = this.f;
        if (a89Var5 != null) {
            int childCount = a89Var5.getChildCount();
            int i = 0;
            int i2 = 0;
            while (true) {
                a89Var = this.f;
                if (i2 >= childCount) {
                    break;
                }
                r0(a89Var.getChildAt(i2));
                i2++;
            }
            int hiddenChildCount = a89Var.getHiddenChildCount();
            int i3 = 0;
            while (true) {
                a89Var2 = this.f;
                if (i3 >= hiddenChildCount) {
                    break;
                }
                r0(a89Var2.Z(i3));
                i3++;
            }
            int cachedChildCount = a89Var2.getCachedChildCount();
            int i4 = 0;
            while (true) {
                a89Var3 = this.f;
                if (i4 >= cachedChildCount) {
                    break;
                }
                r0(a89Var3.S(i4));
                i4++;
            }
            int attachedScrapChildCount = a89Var3.getAttachedScrapChildCount();
            while (true) {
                a89Var4 = this.f;
                if (i >= attachedScrapChildCount) {
                    break;
                }
                r0(a89Var4.R(i));
                i++;
            }
            a89Var4.getRecycledViewPool().a();
        }
        fh0 fh0Var = this.g0;
        if (fh0Var != null) {
            fh0Var.b = true;
        }
        yq1 yq1Var = this.f0;
        View subtitleTextView = yq1Var == null ? null : yq1Var.getSubtitleTextView();
        if (subtitleTextView instanceof nka) {
            ((nka) subtitleTextView).setLinkTextColor(eve.u0(eve.yj, getResourceProvider()));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public boolean isLightStatusBar() {
        return im2.h(eve.u0(eve.X5, getResourceProvider())) > 0.699999988079071d;
    }

    public final boolean j0(n57 n57Var) {
        if (!n57Var.K4() || !(n57Var.l instanceof l0d)) {
            return false;
        }
        sr2.u(null, 2131743985, d41.b0(this), R.raw.story_bomb1, 36);
        return true;
    }

    public final /* synthetic */ void k0(bvb bvbVar, TLObject tLObject) {
        if (bvbVar == null) {
            atd atdVar = (atd) tLObject;
            this.K = atdVar.next_offset;
            int i = atdVar.count;
            if (i != 0) {
                this.Y = i;
            } else if (this.Y == 0) {
                this.Y = atdVar.forwards.size();
            }
            this.Z = this.K == null;
            getMessagesController().h4(atdVar.chats, false);
            getMessagesController().o4(atdVar.users, false);
            ArrayList<vpc> arrayList = atdVar.forwards;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                vpc vpcVar = arrayList.get(i2);
                i2++;
                vpc vpcVar2 = vpcVar;
                boolean z = vpcVar2 instanceof xpc;
                ArrayList arrayList2 = this.y;
                if (z) {
                    xpc xpcVar = (xpc) vpcVar2;
                    xpcVar.story.dialogId = pth.n(xpcVar.peer);
                    i0d i0dVar = xpcVar.story;
                    i0dVar.messageId = i0dVar.id;
                    n57 n57Var = new n57(this.currentAccount, i0dVar);
                    n57Var.s0(false);
                    arrayList2.add(n57Var);
                } else if (vpcVar2 instanceof wpc) {
                    arrayList2.add(new n57(this.currentAccount, ((wpc) vpcVar2).message, false, true));
                }
            }
            q24 q24Var = this.e;
            if (q24Var != null) {
                q24Var.c();
            }
        }
        this.J = true;
        this.I = false;
        u0();
    }

    public final /* synthetic */ void l0(bvb bvbVar, TLObject tLObject) {
        if (bvbVar == null) {
            atd atdVar = (atd) tLObject;
            this.K = atdVar.next_offset;
            int i = atdVar.count;
            if (i != 0) {
                this.Y = i;
            } else if (this.Y == 0) {
                this.Y = atdVar.forwards.size();
            }
            this.Z = this.K == null;
            getMessagesController().h4(atdVar.chats, false);
            getMessagesController().o4(atdVar.users, false);
            ArrayList<vpc> arrayList = atdVar.forwards;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                vpc vpcVar = arrayList.get(i2);
                i2++;
                vpc vpcVar2 = vpcVar;
                boolean z = vpcVar2 instanceof xpc;
                ArrayList arrayList2 = this.y;
                if (z) {
                    xpc xpcVar = (xpc) vpcVar2;
                    xpcVar.story.dialogId = pth.n(xpcVar.peer);
                    i0d i0dVar = xpcVar.story;
                    i0dVar.messageId = i0dVar.id;
                    n57 n57Var = new n57(this.currentAccount, i0dVar);
                    n57Var.s0(false);
                    arrayList2.add(n57Var);
                } else if (vpcVar2 instanceof wpc) {
                    arrayList2.add(new n57(this.currentAccount, ((wpc) vpcVar2).message, false, true));
                }
            }
            q24 q24Var = this.e;
            if (q24Var != null) {
                q24Var.c();
            }
        }
        this.J = true;
        this.I = false;
        u0();
    }

    public final void m0(bvb bvbVar, TLObject tLObject) {
        jzc jzcVar;
        jzc jzcVar2;
        this.H = true;
        if (bvbVar != null) {
            u0();
            return;
        }
        if (tLObject instanceof btd) {
            btd btdVar = (btd) tLObject;
            jzcVar = btdVar.views_graph;
            jzcVar2 = btdVar.reactions_by_emotion_graph;
        } else {
            ysd ysdVar = (ysd) tLObject;
            jzcVar = ysdVar.views_graph;
            jzcVar2 = ysdVar.reactions_by_emotion_graph;
        }
        this.r = tza.m0(jzcVar, md6.M0(2131742877, null), 1, false);
        this.s = tza.m0(jzcVar2, md6.M0(2131745916, null), 2, false);
        hza hzaVar = this.r;
        if (hzaVar == null || hzaVar.d.a.length > 5) {
            u0();
            return;
        }
        this.H = false;
        vle vleVar = new vle();
        hza hzaVar2 = this.r;
        vleVar.token = hzaVar2.g;
        long[] jArr = hzaVar2.d.a;
        vleVar.x = jArr[jArr.length - 1];
        vleVar.flags |= 1;
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(vleVar, new y95(this, this.r.g + "_" + vleVar.x, vleVar, (byte) 17), null, null, 0, this.a.stats_dc, 1, true), this.classGuid);
    }

    public final void n0() {
        if (this.I) {
            return;
        }
        byte b = 1;
        this.I = true;
        st stVar = this.d;
        if (stVar != null) {
            stVar.f();
        }
        n57 n57Var = this.n;
        if (n57Var.K4()) {
            tle tleVar = new tle();
            tleVar.limit = 100;
            tleVar.id = n57Var.l.id;
            tleVar.peer = getMessagesController().n1(-this.b);
            String str = this.K;
            tleVar.offset = str != null ? str : "";
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tleVar, new k77(this, b), null, null, 0, this.a.stats_dc, 1, true), this.classGuid);
            return;
        }
        qle qleVar = new qle();
        qleVar.limit = 100;
        cec cecVar = n57Var.k.fwd_from;
        if (cecVar != null) {
            qleVar.msg_id = cecVar.saved_from_msg_id;
            qleVar.channel = getMessagesController().j1(-n57Var.d1());
        } else {
            qleVar.msg_id = n57Var.j1();
            qleVar.channel = getMessagesController().j1(-n57.E0(n57Var.k));
        }
        String str2 = this.K;
        qleVar.offset = str2 != null ? str2 : "";
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(qleVar, new k77(this, (byte) 2), null, null, 0, this.a.stats_dc, 1, true), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        if (this.a != null) {
            p0();
            n0();
        } else {
            rd7.w1(this.currentAccount).h3(this.classGuid, this.b, true);
        }
        jq7.f(this.currentAccount).b(this, jq7.V);
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        jq7.f(this.currentAccount).n(this, jq7.V);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        pm.a3(getParentActivity(), this.classGuid);
        st stVar = this.d;
        if (stVar != null) {
            stVar.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            yq1 yq1Var = this.f0;
            if (yq1Var != null) {
                yq1Var.i(eve.u0(eve.xj, getResourceProvider()), eve.u0(eve.yj, getResourceProvider()));
            }
            i0();
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void p0() {
        rle rleVar;
        n57 n57Var = this.n;
        if (n57Var.K4()) {
            ule uleVar = new ule();
            uleVar.id = n57Var.l.id;
            uleVar.peer = getMessagesController().n1(-this.b);
            rleVar = uleVar;
        } else {
            rle rleVar2 = new rle();
            cec cecVar = n57Var.k.fwd_from;
            if (cecVar != null) {
                rleVar2.msg_id = cecVar.saved_from_msg_id;
                rleVar2.channel = getMessagesController().j1(-n57Var.d1());
                rleVar = rleVar2;
            } else {
                rleVar2.msg_id = n57Var.j1();
                rleVar2.channel = getMessagesController().j1(-n57.E0(n57Var.k));
                rleVar = rleVar2;
            }
        }
        getConnectionsManager().sendRequest(rleVar, new k77(this, (byte) 0), null, null, 0, this.a.stats_dc, 1, true);
    }

    public final void r0(View view) {
        if (view instanceof il6) {
            il6 il6Var = (il6) view;
            int u0 = eve.u0(eve.s6, getResourceProvider());
            int u02 = eve.u0(eve.h6, getResourceProvider());
            il6Var.S = true;
            il6Var.L = u0;
            il6Var.M = u02;
            il6Var.d(0);
        } else if (view instanceof gza) {
            ((gza) view).d();
            fwe.h(eve.X5, getResourceProvider(), view);
        } else {
            boolean z = view instanceof uba;
            if (z && (view.getBackground() instanceof mm2) && (((mm2) view.getBackground()).a instanceof ColorDrawable)) {
                ((ColorDrawable) ((mm2) view.getBackground()).a).setColor(eve.u0(eve.U6, getResourceProvider()));
                view.invalidate();
            } else if (z) {
                mm2 mm2Var = new mm2(new ColorDrawable(eve.u0(eve.U6, getResourceProvider())), eve.Y0(a.b, R.drawable.greydivider, eve.V6), 0, 0);
                mm2Var.x = true;
                view.setBackground(mm2Var);
            } else if (view instanceof gl1) {
                ((gl1) view).a();
            } else if (view instanceof n77) {
                int i = n77.d;
                ((n77) view).a();
                fwe.h(eve.X5, getResourceProvider(), view);
            }
        }
        if (view instanceof i24) {
            fwe.h(eve.X5, getResourceProvider(), view);
        }
    }

    public final void s0() {
        n57 n57Var = this.n;
        boolean K4 = n57Var.K4();
        yq1 yq1Var = this.f0;
        if (!K4) {
            yq1Var.setTitle(md6.M0(2131746628, null));
            jlb O0 = getMessagesController().O0(Long.valueOf(this.b));
            if (O0 == null || this.c0) {
                return;
            }
            this.f0.setChatAvatar(O0);
            return;
        }
        yq1Var.setTitle(md6.M0(2131743810, null));
        yq1 yq1Var2 = this.f0;
        if (yq1Var2.getSubtitleTextView() != null) {
            yq1Var2.getSubtitleTextView().setVisibility(8);
        }
        yq1 yq1Var3 = this.f0;
        yq1Var3.b = true;
        yq1Var3.setStoriesForceState(1);
        ArrayList arrayList = n57Var.p0;
        if (arrayList != null) {
            this.f0.getAvatarImageView().j(vo5.f(sc4.y(arrayList, pm.b1(false), false, null, false), n57Var.n0), "50_50", vo5.f(sc4.y(n57Var.p0, 50, false, null, false), n57Var.n0), "b1", 0, this.n);
            this.f0.setClipChildren(false);
            this.f0.getAvatarImageView().setScaleX(0.96f);
            this.f0.getAvatarImageView().setScaleY(0.96f);
        }
    }

    public final void t0() {
        nlb nlbVar;
        if (this.h0 && (nlbVar = this.a) != null && nlbVar.can_view_stats) {
            t6 y = this.actionBar.y();
            ArrayList arrayList = y.e;
            if (arrayList != null) {
                arrayList.clear();
            }
            y.removeAllViews();
            y.a(0, R.drawable.ic_ab_other).e(1, R.drawable.msg_stats, md6.M0(2131742906, null));
        }
    }

    public final void u0() {
        eu euVar = this.V;
        euVar.clear();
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
            pm.r(this.d0);
            if (this.e0.getVisibility() == 8) {
                this.X.animate().alpha(0.0f).setListener(new xe4((Object) this, (byte) 29));
                this.e0.setVisibility(0);
                this.e0.setAlpha(0.0f);
                this.e0.animate().alpha(1.0f).start();
            }
            int i = this.U;
            this.S = i;
            this.R = i + 1;
            this.U = i + 3;
            euVar.add(Integer.valueOf(i + 2));
            if (this.r != null) {
                int i2 = this.U;
                this.P = i2;
                this.U = i2 + 2;
                euVar.add(Integer.valueOf(i2 + 1));
            }
            if (this.s != null) {
                int i3 = this.U;
                this.Q = i3;
                this.U = i3 + 2;
                euVar.add(Integer.valueOf(i3 + 1));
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
                euVar.add(Integer.valueOf(size + 1));
                if (!this.Z) {
                    int i6 = this.U;
                    this.U = i6 + 1;
                    this.O = i6;
                }
            }
        }
        st stVar = this.d;
        if (stVar != null) {
            stVar.f();
        }
    }

    public o77(long j, n57 n57Var, boolean z) {
        super(null);
        this.w = new wr(15);
        this.y = new ArrayList();
        this.K = null;
        this.V = new eu(0);
        this.d0 = new ci6(this, (byte) 7);
        this.n = n57Var;
        this.c = 0;
        this.b = j;
        this.a = getMessagesController().P0(j);
        this.h0 = z;
    }
}
