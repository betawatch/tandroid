// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import j$.util.Collection;
import j$.util.Objects;
import j$.util.stream.Collectors;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class ta1 extends e implements zu7, bp6 {
    public boolean E;
    public boolean F;
    public ArrayList G;
    public final ArrayList H;
    public em3 I;
    public FrameLayout J;
    public ja1 K;
    public TLRPC.User L;
    public TLRPC.Chat M;
    public Long N;
    public t7d O;
    public int P;
    public int Q;
    public float R;
    public int S;
    public rp0 a;
    public ra6 b;
    public gic c;
    public View d;
    public z17 e;
    public it4 f;
    public bo4 h;
    public ha1 n;
    public boolean r;
    public boolean s;
    public eua w;
    public final ArrayList x;
    public boolean y;

    public ta1(Bundle bundle) {
        super(bundle);
        this.r = true;
        this.x = new ArrayList();
        this.H = new ArrayList();
    }

    public static void k0(e eVar) {
        eVar.presentFragment(new na1(lu2.k("isCall", true), eVar.getCurrentAccount(), eVar));
    }

    public static void m0(final Context context, int i, TLRPC.InputGroupCall inputGroupCall, String str, final iwb iwbVar, boolean z, final boolean z2) {
        int i2;
        final byte b;
        int i3 = nwb.h5;
        int w0 = nwb.w0(i3, iwbVar);
        final vy0 vy0Var = new vy0(1, iwbVar, context, false);
        vy0Var.o0(w0);
        vy0Var.H(w0);
        vy0Var.p0(i3);
        vy0Var.I(i3);
        final String[] strArr = {str};
        LinearLayout j = op9.j(context, 1);
        j.setPadding(0, 0, 0, bm.M(8.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        j.addView(frameLayout, k1f.t(-1, 92, 17, 0, 0, 0, 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        ImageView imageView = new ImageView(context);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(R.drawable.story_link);
        imageView.setScaleX(2.0f);
        imageView.setScaleY(2.0f);
        frameLayout2.addView(imageView, k1f.e(-1, -1, 17));
        int M = bm.M(80.0f);
        int i4 = nwb.Di;
        ShapeDrawable K = nwb.K(M, nwb.w0(i4, iwbVar));
        hxb M2 = lxb.M(i4);
        frameLayout2.setBackground(K);
        lxb.j(frameLayout2, K, M2, null, iwbVar);
        frameLayout.addView(frameLayout2, k1f.d(80, 80.0f, 1, 0.0f, 12.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(R.drawable.ic_ab_other);
        int i5 = nwb.y6;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        lxb.s(imageView2, i5, iwbVar, mode);
        int i6 = nwb.i6;
        pg0 f0 = nwb.f0(nwb.w0(i6, iwbVar), 1, -1);
        hxb M3 = lxb.M(i6);
        imageView2.setBackground(f0);
        lxb.j(imageView2, f0, null, M3, iwbVar);
        if (z2) {
            frameLayout.addView(imageView2, k1f.d(56, 56.0f, 53, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        int i7 = nwb.G6;
        ic6 a = n9f.a(context, 20.0f, i7, true, iwbVar);
        a.setText(kh6.M0(2131749210, null));
        a.setGravity(17);
        j.addView(a, k1f.t(-1, -2, 17, 32, 16, 32, 8));
        ic6 a2 = n9f.a(context, 14.0f, i7, false, iwbVar);
        a2.setText(kh6.M0(2131749211, null));
        a2.setGravity(17);
        a2.setMaxWidth(yl5.a(a2.getText(), a2.getPaint()));
        j.addView(a2, k1f.t(-1, -2, 17, 32, 0, 32, 18));
        String substring = str.startsWith("https://") ? str.substring(8) : str;
        final FrameLayout frameLayout3 = new FrameLayout(context);
        w7f.b(frameLayout3, 0.01f, 1.2f);
        int i8 = nwb.a7;
        pg0 Z = nwb.Z(nwb.w0(i8, iwbVar), nwb.v(nwb.w0(i8, iwbVar), nwb.w0(i6, iwbVar)), 12, 12);
        hxb M4 = lxb.M(i8);
        hxb p = lxb.p(i8, i6);
        frameLayout3.setBackground(Z);
        lxb.j(frameLayout3, Z, M4, p, iwbVar);
        j.addView(frameLayout3, k1f.t(-1, -2, 7, 16, 0, 16, 0));
        ic6 a3 = n9f.a(context, 13.0f, i7, false, iwbVar);
        a3.setPadding(bm.M(16.0f), bm.M(14.0f), 0, bm.M(14.0f));
        a3.setText(substring);
        frameLayout3.addView(a3, k1f.d(-1, -1.0f, dv7.D1, 0.0f, 0.0f, 30.0f, 0.0f));
        ImageView imageView3 = new ImageView(context);
        imageView3.setImageDrawable(context.getDrawable(R.drawable.ic_ab_other));
        imageView3.setContentDescription(kh6.M0(2131754834, null));
        imageView3.setScaleType(scaleType);
        lxb.s(imageView3, nwb.r5, iwbVar, mode);
        frameLayout3.addView(imageView3, k1f.e(40, 48, 21));
        LinearLayout j2 = op9.j(context, 0);
        j.addView(j2, k1f.k(16.0f, 12.0f, 16.0f, 0.0f, -1, -2));
        l61 l61Var = new l61(iwbVar, context, true);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("c ");
        spannableStringBuilder.append((CharSequence) kh6.M0(2131749218, null));
        spannableStringBuilder.setSpan(new wo2(R.drawable.msg_copy_filled, 0), 0, 1, 33);
        l61Var.i(spannableStringBuilder, false, true);
        j2.addView(l61Var, k1f.q(-1, 48, 1.0f, 51, 0, 0, 6, 0));
        l61 l61Var2 = new l61(iwbVar, context, true);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("c ");
        spannableStringBuilder2.append((CharSequence) kh6.M0(2131749212, null));
        spannableStringBuilder2.setSpan(new wo2(R.drawable.msg_share_filled, 0), 0, 1, 33);
        l61Var2.i(spannableStringBuilder2, false, true);
        j2.addView(l61Var2, k1f.q(-1, 48, 1.0f, 51, 6, 0, 0, 0));
        vy0[] vy0VarArr = new vy0[1];
        if (z) {
            ka1 ka1Var = new ka1(context, iwbVar);
            ka1Var.setGravity(17);
            lxb.X(ka1Var, nwb.z6, iwbVar);
            ka1Var.setText(" " + kh6.M0(2131749217, null) + " ");
            ka1Var.setTextSize(14.0f);
            j.addView(ka1Var, k1f.t(dv7.T2, -2, 1, 28, 12, 28, 8));
            i2 = i;
            cl7 cl7Var = new cl7((Object) str, i2, (Object) vy0VarArr, (byte) 9);
            ic6 a4 = n9f.a(context, 14.0f, i7, false, iwbVar);
            a4.setText(bm.G2(bm.Q2(kh6.M0(2131749216, null), -1, 0, cl7Var, null), true));
            a4.setGravity(17);
            a4.setMaxWidth(yl5.a(a4.getText(), a4.getPaint()));
            j.addView(a4, k1f.t(-1, -2, 17, 32, 8, 32, 12));
            w7f.b(a4, 0.05f, 1.2f);
            b = 1;
            a4.setOnClickListener(new u81(cl7Var, b));
        } else {
            i2 = i;
            b = 1;
        }
        vy0Var.N = j;
        vy0Var.show();
        final byte b2 = 0;
        vy0VarArr[0] = vy0Var;
        frameLayout3.setOnClickListener(new View.OnClickListener() { // from class: da1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                iwb iwbVar2 = iwbVar;
                vy0 vy0Var2 = vy0Var;
                String[] strArr2 = strArr;
                switch (b3) {
                    case 0:
                        bm.g(strArr2[0]);
                        new m41(vy0Var2.E, iwbVar2).i(kh6.M0(2131748656, null)).j();
                        break;
                    default:
                        bm.g(strArr2[0]);
                        new m41(vy0Var2.E, iwbVar2).i(kh6.M0(2131748656, null)).j();
                        break;
                }
            }
        });
        l61Var.setOnClickListener(new View.OnClickListener() { // from class: da1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                iwb iwbVar2 = iwbVar;
                vy0 vy0Var2 = vy0Var;
                String[] strArr2 = strArr;
                switch (b3) {
                    case 0:
                        bm.g(strArr2[0]);
                        new m41(vy0Var2.E, iwbVar2).i(kh6.M0(2131748656, null)).j();
                        break;
                    default:
                        bm.g(strArr2[0]);
                        new m41(vy0Var2.E, iwbVar2).i(kh6.M0(2131748656, null)).j();
                        break;
                }
            }
        });
        final ou ouVar = new ou((Object) inputGroupCall, i2, (Object) strArr, (Object) frameLayout3, (Object) a3, (Object) vy0Var, (Object) iwbVar, (byte) 3);
        imageView3.setOnClickListener(new View.OnClickListener() { // from class: ea1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                vy0 vy0Var2 = vy0.this;
                my0 my0Var = vy0Var2.c;
                iwb iwbVar2 = iwbVar;
                wz5 I = wz5.I(my0Var, iwbVar2, frameLayout3);
                String M0 = kh6.M0(2131751725, null);
                String[] strArr2 = strArr;
                I.b(R.drawable.msg_copy, M0, new cw0(strArr2, vy0Var2, iwbVar2, (byte) 14), false);
                I.b(R.drawable.msg_qrcode, kh6.M0(2131750426, null), new i41(context, strArr2, (byte) 6), false);
                I.m(R.drawable.msg_delete, ouVar, kh6.M0(2131745686, null), z2, true);
                I.c0();
            }
        });
        l61Var2.setOnClickListener(new hi(context, str, strArr, iwbVar, vy0Var, (byte) 3));
        if (z2) {
            imageView2.setOnClickListener(new wg((Object) vy0Var, (Object) iwbVar, (Object) imageView2, (Object) ouVar, (byte) 7));
        }
    }

    @Override // bp6
    public final v45 B() {
        return getBaseSimpleGlass().f();
    }

    @Override // org.telegram.ui.ActionBar.e, bp6
    public final boolean X(MotionEvent motionEvent, boolean z) {
        return true;
    }

    public final void a0(ArrayList arrayList, pa1 pa1Var) {
        if (arrayList.isEmpty()) {
            return;
        }
        boolean f0 = f0(arrayList);
        ArrayList arrayList2 = this.H;
        if (f0) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                arrayList2.remove(Integer.valueOf(((TLRPC.Message) arrayList.get(i)).id));
            }
            mi2 mi2Var = pa1Var.e;
            if (mi2Var != null) {
                mi2Var.a(false, true);
            }
            o0();
            return;
        }
        int size2 = arrayList.size();
        for (int i2 = 0; i2 < size2; i2++) {
            Integer valueOf = Integer.valueOf(((TLRPC.Message) arrayList.get(i2)).id);
            if (!arrayList2.contains(valueOf)) {
                arrayList2.add(valueOf);
            }
        }
        mi2 mi2Var2 = pa1Var.e;
        if (mi2Var2 != null) {
            mi2Var2.a(true, true);
        }
        o0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(nwb.L6));
        hashSet.add(Integer.valueOf(nwb.b7));
        hashSet.add(Integer.valueOf(nwb.r7));
        hashSet.add(Integer.valueOf(nwb.A6));
        hashSet.add(Integer.valueOf(nwb.U7));
        hashSet.add(Integer.valueOf(nwb.T7));
        hashSet.add(Integer.valueOf(nwb.S7));
        hashSet.add(Integer.valueOf(nwb.R7));
        hashSet.add(Integer.valueOf(nwb.Q7));
        hashSet.add(Integer.valueOf(nwb.P7));
        hashSet.add(Integer.valueOf(nwb.O7));
        hashSet.add(Integer.valueOf(nwb.J7));
        hashSet.add(Integer.valueOf(nwb.Z8));
        hashSet.add(Integer.valueOf(nwb.X8));
        hashSet.add(Integer.valueOf(nwb.p6));
        hashSet.add(Integer.valueOf(nwb.z9));
        hashSet.add(Integer.valueOf(nwb.A9));
        hashSet.add(Integer.valueOf(nwb.Xl));
        hashSet.add(Integer.valueOf(nwb.B6));
        hashSet.add(Integer.valueOf(nwb.c7));
        hashSet.add(Integer.valueOf(nwb.G6));
        hashSet.add(Integer.valueOf(nwb.d7));
        hashSet.add(Integer.valueOf(nwb.t8));
        hashSet.add(Integer.valueOf(nwb.A8));
        hashSet.add(Integer.valueOf(nwb.v8));
        hashSet.add(Integer.valueOf(nwb.s8));
    }

    public final void b0() {
        this.f.setTranslationY(((-this.S) - this.Q) - this.R);
    }

    public final void c0() {
        gic gicVar = this.c;
        yv5 yv5Var = this.mSystemInsets;
        nh0.i(gicVar, yv5Var.b, yv5Var.d, a.getCurrentActionBarHeight() + ((int) this.I.c(bm.M(7.0f))), this.P);
        this.d.getLayoutParams().height = this.simpleActionBar.getExtraHeight() + a.getCurrentActionBarHeight() + this.mSystemInsets.b + ((int) this.I.c(bm.M(7.0f)));
        ((ViewGroup.MarginLayoutParams) this.I.getLayoutParams()).topMargin = (nh0.h(this.mSystemInsets.b) - bm.M(14.0f)) - bm.M(7.0f);
        ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).topMargin = a.getCurrentActionBarHeight() + this.mSystemInsets.b;
        this.a.setPadding(0, 0, 0, this.S + this.P);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 1;
        setHasOwnBackground(true);
        byte b2 = 0;
        if (!this.s) {
            this.simpleActionBar.setBackButtonDrawable(new oe0(false));
        }
        this.simpleActionBar.setTitle(kh6.M0(2131752570, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new t8(this, (byte) 16));
        eua a = this.simpleActionBar.E().a(10, R.drawable.ic_ab_other);
        this.w = a;
        a.setContentDescription(kh6.M0(2131754834, null));
        byte b3 = 4;
        this.w.e(4, R.drawable.msg_archive_hide, kh6.M0(2131749060, null));
        this.w.Q(4, getMessagesController().w());
        c8 e = this.w.e(3, R.drawable.msg_delete, kh6.M0(2131751547, null));
        int i = nwb.p7;
        e.d(getThemedColor(i), getThemedColor(i));
        gic gicVar = new gic(this, new c(this, (byte) 21), new ga1(this), new ga1(this));
        this.c = gicVar;
        gicVar.setCaptureSectionsDecoratorAllowed(true);
        this.c.y1();
        this.c.setSectionsDrawBackground(true);
        this.c.h3.r = false;
        ha1 ha1Var = new ha1(b2, context, this);
        this.n = ha1Var;
        this.fragmentView = ha1Var;
        bo4 bo4Var = new bo4(context, null);
        this.h = bo4Var;
        bo4Var.setViewType(8);
        lxb.h(nwb.a7, null, this.h);
        this.h.x = false;
        this.a = new rp0(this, context, this.h);
        this.c.setClipToPadding(false);
        this.c.setEmptyView(this.a);
        gic gicVar2 = this.c;
        ra6 ra6Var = new ra6(1, false);
        this.b = ra6Var;
        gicVar2.setLayoutManager(ra6Var);
        this.c.setVerticalScrollbarPosition(kh6.a0 ? 1 : 2);
        z17 z17Var = new z17(this.c, this.b);
        this.e = z17Var;
        y35 y35Var = this.glassEngine;
        Objects.requireNonNull(y35Var);
        z17Var.n = new lh0(y35Var, (byte) 26);
        this.n.addView(this.c, k1f.e(-1, -1, 3));
        this.n.addView(this.a, k1f.c(-1.0f, -1));
        View view = new View(context);
        this.d = view;
        view.setBackground(getBaseSimpleGlass().b(this.d));
        this.n.addView(this.d, k1f.e(-1, 0, 48));
        this.c.setOnScrollListener(new ia1(this));
        boolean z = this.y;
        rp0 rp0Var = this.a;
        if (z) {
            rp0Var.c();
        } else {
            rp0Var.d();
        }
        it4 it4Var = new it4(this.resourceProvider, context, false);
        this.f = it4Var;
        it4Var.c.setImageResource(R.drawable.filled_calls_plus);
        this.f.setContentDescription(kh6.M0(2131752608, null));
        this.f.setOnClickListener(new w91(this, b));
        this.n.addView(this.f, it4.b());
        em3 em3Var = new em3(context);
        this.I = em3Var;
        em3Var.setPadding(bm.M(11.0f), bm.M(7.0f) + bm.M(14.0f), bm.M(11.0f), bm.M(7.0f) + bm.M(14.0f));
        this.I.setOnAnimatedHeightChangedListener(new x91(this, (byte) 1));
        em3 em3Var2 = this.I;
        qm0 c = getBaseSimpleGlass().c.c(this.I, null, false);
        c.q(v2e.n(this.resourceProvider));
        c.s(bm.M(24.0f));
        c.r(bm.M(7.0f));
        em3Var2.setBlurredBackground(c);
        FrameLayout frameLayout = new FrameLayout(context);
        this.J = frameLayout;
        this.I.addView(frameLayout);
        this.I.j(this.J, true, false);
        ja1 ja1Var = new ja1(this, context, this, this.n, this.resourceProvider);
        this.K = ja1Var;
        this.J.addView(ja1Var);
        this.I.setCallFragmentContextView(this.K);
        this.n.addView(this.I, k1f.d(-1, -2.0f, 48, -5.0f, -14.0f, -5.0f, 0.0f));
        this.n.addView(this.simpleActionBar);
        setBulletinDelegate(new ez(this, b3));
        if (this.s) {
            View view2 = this.fragmentView;
            ga1 ga1Var = new ga1(this);
            WeakHashMap weakHashMap = aqc.a;
            spc.i(view2, ga1Var);
        }
        return this.fragmentView;
    }

    public final void d0(int i, int i2) {
        if (this.y) {
            return;
        }
        this.y = true;
        rp0 rp0Var = this.a;
        if (rp0Var != null && !this.E) {
            rp0Var.c();
        }
        gic gicVar = this.c;
        if (gicVar != null) {
            gicVar.h3.O(true);
        }
        TLRPC.TL_messages_search tL_messages_search = new TLRPC.TL_messages_search();
        tL_messages_search.limit = i2;
        tL_messages_search.peer = new TLRPC.TL_inputPeerEmpty();
        tL_messages_search.filter = new TLRPC.TL_inputMessagesFilterPhoneCalls();
        tL_messages_search.q = "";
        tL_messages_search.offset_id = i;
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_messages_search, new tf(this, (byte) 10), 2), this.classGuid);
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x00cd  */
    @Override // zu7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        Long l;
        gic gicVar;
        int i3;
        TLRPC.User X1;
        byte b;
        ArrayList arrayList;
        qa1 qa1Var;
        byte b2 = 2;
        ArrayList arrayList2 = this.x;
        byte b3 = 1;
        if (i != 1) {
            if (i == dv7.v) {
                if (!this.E || ((Boolean) objArr[2]).booleanValue()) {
                    return;
                }
                ArrayList arrayList3 = (ArrayList) objArr[0];
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    qa1 qa1Var2 = (qa1) it.next();
                    Iterator it2 = qa1Var2.c.iterator();
                    while (it2.hasNext()) {
                        if (arrayList3.contains(Integer.valueOf(((TLRPC.Message) it2.next()).id))) {
                            it2.remove();
                            r3 = 1;
                        }
                    }
                    if (qa1Var2.c.isEmpty()) {
                        it.remove();
                    }
                }
                if (r3 == 0 || (gicVar = this.c) == null) {
                    return;
                }
                gicVar.h3.O(true);
                return;
            }
            if (i == dv7.B2) {
                xi7 messagesController = getMessagesController();
                messagesController.getClass();
                this.G = new ArrayList(messagesController.h.keySet());
                gic gicVar2 = this.c;
                if (gicVar2 != null) {
                    gicVar2.h3.O(true);
                    return;
                }
                return;
            }
            if (i != dv7.V) {
                if (i == dv7.x2 && (l = this.N) != null && l.equals((Long) objArr[0])) {
                    ptc.l(this.M, null, false, null, getParentActivity(), this, getAccountInstance());
                    this.N = null;
                    return;
                }
                return;
            }
            Long l2 = this.N;
            if (l2 == null || ((TLRPC.ChatFull) objArr[0]).id != l2.longValue() || getMessagesController().g1(this.N.longValue(), true, null) == null) {
                return;
            }
            ptc.l(this.M, null, false, null, getParentActivity(), this, getAccountInstance());
            this.N = null;
            return;
        }
        if (!this.E || ((Boolean) objArr[2]).booleanValue()) {
            return;
        }
        ArrayList arrayList4 = (ArrayList) objArr[1];
        int size = arrayList4.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList4.get(i4);
            int i5 = i4 + 1;
            pa7 pa7Var = (pa7) obj;
            TLRPC.MessageAction messageAction = pa7Var.k.action;
            if (messageAction instanceof TLRPC.TL_messageActionPhoneCall) {
                long a1 = pa7Var.a1();
                long j = a1 == getUserConfig().e() ? pa7Var.k.peer_id.user_id : a1;
                byte b4 = a1 == getUserConfig().e() ? (byte) 0 : (byte) 1;
                TLRPC.PhoneCallDiscardReason phoneCallDiscardReason = pa7Var.k.action.reason;
                if (b4 == 1 && ((phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonMissed) || (phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonBusy))) {
                    b4 = b2;
                }
                if (b4 != 0 || (!(phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonMissed) && !(phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonBusy))) {
                    r12 = b4;
                }
                if (!arrayList2.isEmpty()) {
                    qa1 qa1Var3 = (qa1) arrayList2.get(0);
                    ArrayList arrayList5 = qa1Var3.b;
                    if (arrayList5.size() == 1) {
                        i3 = i5;
                        if (((TLRPC.User) arrayList5.get(0)).id == j && qa1Var3.d == r12) {
                            qa1Var3.c.add(0, pa7Var.k);
                            i4 = i3;
                        }
                        qa1 qa1Var4 = new qa1();
                        ArrayList arrayList6 = qa1Var4.c;
                        arrayList6.clear();
                        arrayList6.add(pa7Var.k);
                        ArrayList arrayList7 = qa1Var4.b;
                        arrayList7.clear();
                        X1 = getMessagesController().X1(Long.valueOf(j));
                        if (X1 != null) {
                            arrayList7.add(X1);
                        }
                        qa1Var4.d = r12;
                        qa1Var4.e = pa7Var.J4();
                        arrayList2.add(0, qa1Var4);
                        this.c.h3.O(true);
                        b = b2;
                    }
                }
                i3 = i5;
                qa1 qa1Var42 = new qa1();
                ArrayList arrayList62 = qa1Var42.c;
                arrayList62.clear();
                arrayList62.add(pa7Var.k);
                ArrayList arrayList72 = qa1Var42.b;
                arrayList72.clear();
                X1 = getMessagesController().X1(Long.valueOf(j));
                if (X1 != null) {
                }
                qa1Var42.d = r12;
                qa1Var42.e = pa7Var.J4();
                arrayList2.add(0, qa1Var42);
                this.c.h3.O(true);
                b = b2;
            } else {
                i3 = i5;
                if (messageAction instanceof TLRPC.TL_messageActionConferenceCall) {
                    TLRPC.TL_messageActionConferenceCall tL_messageActionConferenceCall = (TLRPC.TL_messageActionConferenceCall) messageAction;
                    long a12 = pa7Var.a1();
                    Set<Long> set = (Set) Collection.-EL.stream(tL_messageActionConferenceCall.other_participants).map(new h10(b3)).collect(Collectors.toSet());
                    set.add(Long.valueOf(a12 == getUserConfig().e() ? pa7Var.k.peer_id.user_id : a12));
                    byte b5 = a12 == getUserConfig().e() ? (byte) 0 : (byte) 1;
                    if (b5 == 1 && tL_messageActionConferenceCall.missed) {
                        b5 = b2;
                    }
                    r12 = (b5 == 0 && tL_messageActionConferenceCall.missed) ? (byte) 3 : b5;
                    if (arrayList2.isEmpty()) {
                        b = b2;
                        arrayList = arrayList2;
                    } else {
                        int i6 = 0;
                        while (true) {
                            if (i6 >= arrayList2.size()) {
                                b = b2;
                                arrayList = arrayList2;
                                qa1Var = null;
                                break;
                            }
                            qa1Var = (qa1) arrayList2.get(i6);
                            b = b2;
                            arrayList = arrayList2;
                            if (qa1Var.a == tL_messageActionConferenceCall.call_id) {
                                break;
                            }
                            i6++;
                            b2 = b;
                            arrayList2 = arrayList;
                        }
                        if (qa1Var != null) {
                            ArrayList arrayList8 = qa1Var.b;
                            qa1Var.c.add(0, pa7Var.k);
                            for (Long l3 : set) {
                                long longValue = l3.longValue();
                                int size2 = arrayList8.size();
                                int i7 = 0;
                                while (true) {
                                    if (i7 < size2) {
                                        Object obj2 = arrayList8.get(i7);
                                        i7++;
                                        if (longValue == ((TLRPC.User) obj2).id) {
                                            break;
                                        }
                                    } else {
                                        TLRPC.User X12 = getMessagesController().X1(l3);
                                        if (X12 != null) {
                                            arrayList8.add(X12);
                                        }
                                    }
                                }
                            }
                            this.c.h3.O(true);
                            i4 = i3;
                            b2 = b;
                            arrayList2 = arrayList;
                        }
                    }
                    qa1 qa1Var5 = new qa1();
                    qa1Var5.a = tL_messageActionConferenceCall.call_id;
                    ArrayList arrayList9 = qa1Var5.c;
                    arrayList9.clear();
                    arrayList9.add(pa7Var.k);
                    ArrayList arrayList10 = qa1Var5.b;
                    arrayList10.clear();
                    for (Long l4 : set) {
                        l4.getClass();
                        TLRPC.User X13 = getMessagesController().X1(l4);
                        if (X13 != null) {
                            arrayList10.add(X13);
                        }
                    }
                    qa1Var5.d = r12;
                    qa1Var5.e = pa7Var.J4();
                    arrayList2 = arrayList;
                    arrayList2.add(0, qa1Var5);
                    this.c.h3.O(true);
                } else {
                    b = b2;
                }
            }
            i4 = i3;
            b2 = b;
        }
        eua euaVar = this.w;
        if (euaVar != null) {
            euaVar.setVisibility(arrayList2.isEmpty() ? 8 : 0);
        }
    }

    public final void e0(boolean z) {
        mi2 mi2Var;
        this.simpleActionBar.L();
        this.H.clear();
        int childCount = this.c.getChildCount();
        int i = 0;
        while (true) {
            gic gicVar = this.c;
            if (i >= childCount) {
                gicVar.h3.O(true);
                return;
            }
            View childAt = gicVar.getChildAt(i);
            if ((childAt instanceof pa1) && (mi2Var = ((pa1) childAt).e) != null) {
                mi2Var.a(false, z);
            }
            i++;
        }
    }

    public final boolean f0(ArrayList arrayList) {
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (this.H.contains(Integer.valueOf(((TLRPC.Message) arrayList.get(i)).id))) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:117:0x01db, code lost:
    
        if (r5.d != r15) goto L102;
     */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0129  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g0(TLObject tLObject, TLRPC.TL_error tL_error) {
        boolean z;
        TLRPC.messages_Messages messages_messages;
        TLRPC.User X1;
        byte b;
        qa1 qa1Var;
        TLRPC.User X12;
        ArrayList arrayList = this.x;
        byte b2 = 0;
        byte b3 = 1;
        if (tL_error == null) {
            TLRPC.messages_Messages messages_messages2 = (TLRPC.messages_Messages) tLObject;
            xi7.s1(this.currentAccount).k4(messages_messages2.users, false);
            xi7.s1(this.currentAccount).d4(messages_messages2.chats, false);
            this.F = messages_messages2.messages.isEmpty();
            qa1 qa1Var2 = !arrayList.isEmpty() ? (qa1) k10.g(1, arrayList) : null;
            int i = 0;
            while (i < messages_messages2.messages.size()) {
                TLRPC.Message message = messages_messages2.messages.get(i);
                TLRPC.MessageAction messageAction = message.action;
                if (messageAction == null || (messageAction instanceof TLRPC.TL_messageActionHistoryClear)) {
                    messages_messages = messages_messages2;
                } else {
                    long C1 = pa7.C1(message.from_id);
                    if (C1 == getUserConfig().e()) {
                        C1 = message.peer_id.user_id;
                    }
                    HashSet hashSet = new HashSet();
                    byte b4 = pa7.C1(message.from_id) == getUserConfig().e() ? b2 : b3;
                    TLRPC.MessageAction messageAction2 = message.action;
                    byte b5 = 2;
                    if (messageAction2 instanceof TLRPC.TL_messageActionConferenceCall) {
                        TLRPC.TL_messageActionConferenceCall tL_messageActionConferenceCall = (TLRPC.TL_messageActionConferenceCall) messageAction2;
                        hashSet.add(Long.valueOf(C1));
                        hashSet.addAll((java.util.Collection) Collection.-EL.stream(tL_messageActionConferenceCall.other_participants).map(new h10(b3)).collect(Collectors.toSet()));
                        if (b4 == b3 && tL_messageActionConferenceCall.missed) {
                            b4 = 2;
                        }
                        byte b6 = (b4 == 0 && tL_messageActionConferenceCall.missed) ? (byte) 3 : b4;
                        messages_messages = messages_messages2;
                        if (qa1Var2 != null) {
                            b = b6;
                            if (qa1Var2.a == tL_messageActionConferenceCall.call_id) {
                                qa1Var = qa1Var2;
                                if (qa1Var == null) {
                                    ArrayList arrayList2 = qa1Var.b;
                                    qa1Var.c.add(0, message);
                                    Iterator it = hashSet.iterator();
                                    while (it.hasNext()) {
                                        Long l = (Long) it.next();
                                        long longValue = l.longValue();
                                        int size = arrayList2.size();
                                        int i2 = 0;
                                        while (true) {
                                            if (i2 >= size) {
                                                TLRPC.User X13 = getMessagesController().X1(l);
                                                if (X13 != null) {
                                                    arrayList2.add(X13);
                                                }
                                            } else {
                                                Object obj = arrayList2.get(i2);
                                                i2++;
                                                if (longValue == ((TLRPC.User) obj).id) {
                                                    break;
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    if (qa1Var2 != null && !arrayList.contains(qa1Var2)) {
                                        arrayList.add(qa1Var2);
                                    }
                                    qa1Var2 = new qa1();
                                    qa1Var2.a = tL_messageActionConferenceCall.call_id;
                                    ArrayList arrayList3 = qa1Var2.c;
                                    arrayList3.clear();
                                    arrayList3.add(message);
                                    Iterator it2 = hashSet.iterator();
                                    while (it2.hasNext()) {
                                        Long l2 = (Long) it2.next();
                                        l2.getClass();
                                        ArrayList arrayList4 = qa1Var2.b;
                                        if (Collection.-EL.stream(arrayList4).noneMatch(new bi((byte) 1, C1)) && (X12 = getMessagesController().X1(l2)) != null) {
                                            arrayList4.add(X12);
                                        }
                                    }
                                    qa1Var2.d = b;
                                    TLRPC.MessageAction messageAction3 = message.action;
                                    qa1Var2.e = messageAction3 != null && messageAction3.video;
                                }
                            }
                        } else {
                            b = b6;
                        }
                        int i3 = b2;
                        while (true) {
                            if (i3 >= arrayList.size()) {
                                qa1Var = null;
                                break;
                            }
                            qa1Var = (qa1) arrayList.get(i3);
                            int i4 = i3;
                            if (qa1Var.a == tL_messageActionConferenceCall.call_id) {
                                break;
                            } else {
                                i3 = i4 + 1;
                            }
                        }
                        if (qa1Var == null) {
                        }
                    } else {
                        messages_messages = messages_messages2;
                        hashSet.add(Long.valueOf(C1));
                        TLRPC.PhoneCallDiscardReason phoneCallDiscardReason = message.action.reason;
                        if (b4 == 1 && ((phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonMissed) || (phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonBusy))) {
                            b4 = 2;
                        }
                        byte b7 = (b4 == 0 && ((phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonMissed) || (phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonBusy))) ? (byte) 3 : b4;
                        if (qa1Var2 != null) {
                            ArrayList arrayList5 = qa1Var2.b;
                            if (hashSet.size() == arrayList5.size()) {
                                int size2 = arrayList5.size();
                                int i5 = 0;
                                while (true) {
                                    if (i5 < size2) {
                                        Object obj2 = arrayList5.get(i5);
                                        i5++;
                                        if (!hashSet.contains(Long.valueOf(((TLRPC.User) obj2).id))) {
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                        if (qa1Var2 != null && !arrayList.contains(qa1Var2)) {
                            arrayList.add(qa1Var2);
                        }
                        qa1Var2 = new qa1();
                        qa1Var2.c.clear();
                        Iterator it3 = hashSet.iterator();
                        while (it3.hasNext()) {
                            Long l3 = (Long) it3.next();
                            l3.getClass();
                            ArrayList arrayList6 = qa1Var2.b;
                            if (Collection.-EL.stream(arrayList6).noneMatch(new bi(b5, C1)) && (X1 = getMessagesController().X1(l3)) != null) {
                                arrayList6.add(X1);
                            }
                        }
                        qa1Var2.d = b7;
                        TLRPC.MessageAction messageAction4 = message.action;
                        qa1Var2.e = messageAction4 != null && messageAction4.video;
                        qa1Var2.c.add(message);
                    }
                }
                i++;
                messages_messages2 = messages_messages;
                b2 = 0;
                b3 = 1;
            }
            if (qa1Var2 != null && !qa1Var2.c.isEmpty() && !arrayList.contains(qa1Var2)) {
                arrayList.add(qa1Var2);
            }
            z = true;
        } else {
            z = true;
            this.F = true;
        }
        this.y = false;
        if (!this.E) {
            resumeDelayedFragmentAnimation();
        }
        this.E = z;
        this.w.setVisibility(arrayList.isEmpty() ? 8 : 0);
        rp0 rp0Var = this.a;
        if (rp0Var != null) {
            rp0Var.d();
        }
        gic gicVar = this.c;
        if (gicVar != null) {
            gicVar.h3.O(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final hf9 getListViewForSimpleGlass() {
        return this.c;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new nxb(this.c, 0, new Class[]{pg6.class}, new String[]{"progressBar"}, (Drawable[]) null, (mxb) null, nwb.h6));
        it4 it4Var = this.f;
        if (it4Var != null) {
            arrayList.add(new nxb(it4Var.c, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.O9));
            arrayList.add(new nxb(this.f.c, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.P9));
            arrayList.add(new nxb(this.f.c, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.Q9));
        }
        return arrayList;
    }

    public final void h0(de deVar, TLObject tLObject, HashSet hashSet, TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage, boolean z, TLRPC.TL_error tL_error) {
        deVar.dismiss();
        if (!(tLObject instanceof TL_phone.groupCall)) {
            if (tL_error != null) {
                if ("GROUPCALL_INVALID".equalsIgnoreCase(tL_error.text)) {
                    showDialog(new r33(getParentActivity(), hashSet));
                    return;
                } else {
                    m41.b0(this).g0(tL_error, false);
                    return;
                }
            }
            return;
        }
        TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
        getMessagesController().k4(groupcall.users, false);
        getMessagesController().d4(groupcall.chats, false);
        if (groupcall.participants.isEmpty()) {
            showDialog(new r33(getParentActivity(), hashSet));
        } else {
            ptc.g(getParentActivity(), this.currentAccount, tL_inputGroupCallInviteMessage, z, groupcall.call, null);
        }
    }

    public final void i0(de deVar, TLObject tLObject, HashSet hashSet, TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage, boolean z, TLRPC.TL_error tL_error) {
        deVar.dismiss();
        if (!(tLObject instanceof TL_phone.groupCall)) {
            if (tL_error != null) {
                if ("GROUPCALL_INVALID".equalsIgnoreCase(tL_error.text)) {
                    showDialog(new r33(getParentActivity(), hashSet));
                    return;
                } else {
                    m41.b0(this).g0(tL_error, false);
                    return;
                }
            }
            return;
        }
        TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
        getMessagesController().k4(groupcall.users, false);
        getMessagesController().d4(groupcall.chats, false);
        if (groupcall.participants.isEmpty()) {
            showDialog(new r33(getParentActivity(), hashSet));
        } else {
            ptc.g(getParentActivity(), this.currentAccount, tL_inputGroupCallInviteMessage, z, groupcall.call, null);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // bp6
    public final v45 j() {
        return getBaseSimpleGlass().e();
    }

    public final void j0(sgc sgcVar, View view) {
        int i = sgcVar.d;
        byte b = 0;
        if (i == 2) {
            l0(true);
            e41 J = m41.b0(this).J(R.raw.contact_check, bm.V2(kh6.M0(2131749196, null)), kh6.M0(2131743473, null), 5000, true, new x91(this, (byte) 0));
            J.j = 5000;
            J.j();
            return;
        }
        if (i == 1) {
            k0(this);
            return;
        }
        Object obj = sgcVar.H;
        boolean z = obj instanceof qa1;
        int i2 = dv7.s;
        if (!z) {
            if (view instanceof sa1) {
                Bundle bundle = new Bundle();
                bundle.putLong("chat_id", ((sa1) view).c.id);
                getNotificationCenter().k(i2, new Object[0]);
                presentFragment(new kw1(bundle), this.r);
                return;
            }
            return;
        }
        qa1 qa1Var = (qa1) obj;
        ArrayList arrayList = qa1Var.c;
        if (this.simpleActionBar.M()) {
            a0(arrayList, (pa1) view);
            return;
        }
        if (qa1Var.a == 0 || arrayList.isEmpty()) {
            Bundle bundle2 = new Bundle();
            bundle2.putLong("user_id", pa7.B0((TLRPC.Message) arrayList.get(0)));
            bundle2.putInt("message_id", ((TLRPC.Message) arrayList.get(0)).id);
            getNotificationCenter().k(i2, new Object[0]);
            presentFragment(new kw1(bundle2), this.r);
            return;
        }
        boolean z2 = qa1Var.e;
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = qa1Var.b;
        int size = arrayList2.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj2 = arrayList2.get(i3);
            i3++;
            hashSet.add(Long.valueOf(((TLRPC.User) obj2).id));
        }
        TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage = new TLRPC.TL_inputGroupCallInviteMessage();
        tL_inputGroupCallInviteMessage.msg_id = ((TLRPC.Message) arrayList.get(0)).id;
        de deVar = new de(3, null, getParentActivity());
        TL_phone.getGroupCall getgroupcall = new TL_phone.getGroupCall();
        getgroupcall.call = tL_inputGroupCallInviteMessage;
        getgroupcall.limit = getMessagesController().n4.H3.f();
        deVar.setOnCancelListener(new z91(this, getConnectionsManager().sendRequest(getgroupcall, new y91(this, deVar, hashSet, tL_inputGroupCallInviteMessage, z2, (byte) 0)), b));
        deVar.r(600L);
    }

    public final void l0(boolean z) {
        if (z == getUserConfig().X) {
            return;
        }
        njc userConfig = getUserConfig();
        if (userConfig.X != z) {
            userConfig.X = z;
            userConfig.u(false);
        }
        this.c.h3.O(true);
        eua euaVar = this.w;
        if (euaVar != null) {
            euaVar.Q(4, getMessagesController().w());
        }
        dv7.f(this.currentAccount).k(dv7.T5, new Object[0]);
    }

    public final void n0(boolean z) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        de deVar = alertDialog$Builder.a;
        if (z) {
            deVar.S = kh6.M0(2131751547, null);
            deVar.U = kh6.M0(2131751546, null);
        } else {
            deVar.S = kh6.M0(2131751517, null);
            deVar.U = kh6.M0(2131751457, null);
        }
        boolean[] zArr = {false};
        FrameLayout frameLayout = new FrameLayout(getParentActivity());
        ri2 ri2Var = new ri2(getParentActivity(), 1);
        ri2Var.setBackground(nwb.M0(false));
        ri2Var.e(kh6.M0(2131751516, null), "", false, false, false);
        ri2Var.setPadding(kh6.a0 ? bm.M(8.0f) : 0, 0, kh6.a0 ? 0 : bm.M(8.0f), 0);
        frameLayout.addView(ri2Var, k1f.d(-1, 48.0f, 51, 8.0f, 0.0f, 8.0f, 0.0f));
        ri2Var.setOnClickListener(new xe(zArr, (byte) 6));
        alertDialog$Builder.n(frameLayout);
        alertDialog$Builder.j(kh6.M0(2131751556, null), new vh((Object) this, z, (Object) zArr, (byte) 2));
        alertDialog$Builder.g(kh6.M0(2131752563, null), null);
        showDialog(deVar);
        TextView textView = (TextView) deVar.d(-1);
        if (textView != null) {
            lxb.X(textView, nwb.q7, null);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean needDelayOpenAnimation() {
        return true;
    }

    public final void o0() {
        boolean z;
        boolean M = this.simpleActionBar.M();
        ArrayList arrayList = this.H;
        if (M) {
            z = true;
            if (arrayList.isEmpty()) {
                e0(true);
                return;
            }
        } else {
            xta xtaVar = this.simpleActionBar;
            if (xtaVar.e == null) {
                xtaVar.A().c(2, R.drawable.msg_delete, bm.M(54.0f), kh6.M0(2131751556, null));
            }
            this.simpleActionBar.g0();
            z = false;
        }
        this.simpleActionBar.Z(arrayList.size(), z);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (!this.simpleActionBar.M()) {
            return super.onBackPressed(z);
        }
        if (!z) {
            return false;
        }
        e0(true);
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        d0(0, 50);
        xi7 messagesController = getMessagesController();
        messagesController.getClass();
        this.G = new ArrayList(messagesController.h.keySet());
        t7d t7dVar = this.O;
        if (t7dVar != null) {
            t7dVar.a();
            this.O = null;
        }
        dv7 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        t7d t7dVar2 = new t7d(notificationCenter, this);
        t7dVar2.b(1);
        t7dVar2.b(dv7.v);
        t7dVar2.b(dv7.B2);
        t7dVar2.b(dv7.V);
        t7dVar2.b(dv7.x2);
        this.O = t7dVar2;
        Bundle bundle = this.arguments;
        if (bundle != null) {
            this.r = bundle.getBoolean("needFinishFragment", true);
            this.s = this.arguments.getBoolean("hasMainTabs", false);
        }
        this.P = this.s ? bm.M(72.0f) : 0;
        this.Q = this.s ? bm.M(64.0f) : 0;
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        t7d t7dVar = this.O;
        if (t7dVar != null) {
            t7dVar.a();
            this.O = null;
        }
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.S = i4;
        c0();
        b0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        boolean z;
        if (i == 101 || i == 102 || i == 103) {
            int length = iArr.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    z = true;
                    break;
                } else {
                    if (iArr[i2] != 0) {
                        z = false;
                        break;
                    }
                    i2++;
                }
            }
            if (iArr.length <= 0 || !z) {
                ptc.h(getParentActivity(), null, i);
            } else if (i == 103) {
                ptc.l(this.M, null, false, null, getParentActivity(), this, getAccountInstance());
            } else {
                TLRPC.UserFull Y1 = this.L != null ? getMessagesController().Y1(this.L.id) : null;
                ptc.m(this.L, i == 102, i == 102 || (Y1 != null && Y1.video_calls_available), getParentActivity(), null, getAccountInstance());
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        gic gicVar = this.c;
        if (gicVar != null) {
            gicVar.h3.O(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            gic gicVar = this.c;
            if (gicVar != null) {
                int childCount = gicVar.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = this.c.getChildAt(i);
                    if (childAt instanceof pa1) {
                        ((pa1) childAt).d.y(0);
                    }
                }
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useFadeDrawableForActionBar() {
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override // bp6
    public final void w() {
        if (this.b.K0() < 15) {
            this.c.C0(0);
            return;
        }
        z17 z17Var = this.e;
        z17Var.b = 1;
        z17Var.n(0, 0, false, false);
    }

    public ta1() {
        this(null);
    }

    @Override // bp6
    public final void H() {
    }
}
