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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class oa1 extends e implements ut7, vn6 {
    public boolean E;
    public boolean F;
    public ArrayList G;
    public final ArrayList H;
    public am3 I;
    public FrameLayout J;
    public ea1 K;
    public TLRPC.User L;
    public TLRPC.Chat M;
    public Long N;
    public zfa O;
    public int P;
    public int Q;
    public float R;
    public int S;
    public mp0 a;
    public l96 b;
    public mhc c;
    public View d;
    public v07 e;
    public ct4 f;
    public wn4 h;
    public ca1 n;
    public boolean r;
    public boolean s;
    public hta w;
    public final ArrayList x;
    public boolean y;

    public oa1(Bundle bundle) {
        super(bundle);
        this.r = true;
        this.x = new ArrayList();
        this.H = new ArrayList();
    }

    public static void k0(e eVar) {
        eVar.presentFragment(new ia1(gu2.k("isCall", true), eVar.getCurrentAccount(), eVar));
    }

    public static void m0(final Context context, int i, TLRPC.InputGroupCall inputGroupCall, String str, final nvb nvbVar, boolean z, final boolean z2) {
        int i2;
        final byte b;
        int i3 = svb.h5;
        int w0 = svb.w0(i3, nvbVar);
        final qy0 qy0Var = new qy0(1, nvbVar, context, false);
        qy0Var.o0(w0);
        qy0Var.G(w0);
        qy0Var.p0(i3);
        qy0Var.H(i3);
        final String[] strArr = {str};
        LinearLayout j = to9.j(context, 1);
        j.setPadding(0, 0, 0, ul.M(8.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        j.addView(frameLayout, n0f.t(-1, 92, 17, 0, 0, 0, 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        ImageView imageView = new ImageView(context);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(R.drawable.story_link);
        imageView.setScaleX(2.0f);
        imageView.setScaleY(2.0f);
        frameLayout2.addView(imageView, n0f.e(-1, -1, 17));
        int M = ul.M(80.0f);
        int i4 = svb.Di;
        ShapeDrawable K = svb.K(M, svb.w0(i4, nvbVar));
        mwb M2 = qwb.M(i4);
        frameLayout2.setBackground(K);
        qwb.j(frameLayout2, K, M2, null, nvbVar);
        frameLayout.addView(frameLayout2, n0f.d(80, 80.0f, 1, 0.0f, 12.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(R.drawable.ic_ab_other);
        int i5 = svb.y6;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        qwb.s(imageView2, i5, nvbVar, mode);
        int i6 = svb.i6;
        kg0 f0 = svb.f0(svb.w0(i6, nvbVar), 1, -1);
        mwb M3 = qwb.M(i6);
        imageView2.setBackground(f0);
        qwb.j(imageView2, f0, null, M3, nvbVar);
        if (z2) {
            frameLayout.addView(imageView2, n0f.d(56, 56.0f, 53, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        int i7 = svb.G6;
        db6 a = s8f.a(context, 20.0f, i7, true, nvbVar);
        a.setText(fg6.M0(2131749219, null));
        a.setGravity(17);
        j.addView(a, n0f.t(-1, -2, 17, 32, 16, 32, 8));
        db6 a2 = s8f.a(context, 14.0f, i7, false, nvbVar);
        a2.setText(fg6.M0(2131749220, null));
        a2.setGravity(17);
        a2.setMaxWidth(uk5.a(a2.getText(), a2.getPaint()));
        j.addView(a2, n0f.t(-1, -2, 17, 32, 0, 32, 18));
        String substring = str.startsWith("https://") ? str.substring(8) : str;
        final FrameLayout frameLayout3 = new FrameLayout(context);
        b7f.b(frameLayout3, 0.01f, 1.2f);
        int i8 = svb.a7;
        kg0 Z = svb.Z(svb.w0(i8, nvbVar), svb.v(svb.w0(i8, nvbVar), svb.w0(i6, nvbVar)), 12, 12);
        mwb M4 = qwb.M(i8);
        mwb p = qwb.p(i8, i6);
        frameLayout3.setBackground(Z);
        qwb.j(frameLayout3, Z, M4, p, nvbVar);
        j.addView(frameLayout3, n0f.t(-1, -2, 7, 16, 0, 16, 0));
        db6 a3 = s8f.a(context, 13.0f, i7, false, nvbVar);
        a3.setPadding(ul.M(16.0f), ul.M(14.0f), 0, ul.M(14.0f));
        a3.setText(substring);
        frameLayout3.addView(a3, n0f.d(-1, -1.0f, yt7.D1, 0.0f, 0.0f, 30.0f, 0.0f));
        ImageView imageView3 = new ImageView(context);
        imageView3.setImageDrawable(context.getDrawable(R.drawable.ic_ab_other));
        imageView3.setContentDescription(fg6.M0(2131754834, null));
        imageView3.setScaleType(scaleType);
        qwb.s(imageView3, svb.r5, nvbVar, mode);
        frameLayout3.addView(imageView3, n0f.e(40, 48, 21));
        LinearLayout j2 = to9.j(context, 0);
        j.addView(j2, n0f.k(16.0f, 12.0f, 16.0f, 0.0f, -1, -2));
        g61 g61Var = new g61(nvbVar, context, true);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("c ");
        spannableStringBuilder.append((CharSequence) fg6.M0(2131749227, null));
        spannableStringBuilder.setSpan(new ro2(R.drawable.msg_copy_filled, 0), 0, 1, 33);
        g61Var.i(spannableStringBuilder, false, true);
        j2.addView(g61Var, n0f.q(-1, 48, 1.0f, 51, 0, 0, 6, 0));
        g61 g61Var2 = new g61(nvbVar, context, true);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("c ");
        spannableStringBuilder2.append((CharSequence) fg6.M0(2131749221, null));
        spannableStringBuilder2.setSpan(new ro2(R.drawable.msg_share_filled, 0), 0, 1, 33);
        g61Var2.i(spannableStringBuilder2, false, true);
        j2.addView(g61Var2, n0f.q(-1, 48, 1.0f, 51, 6, 0, 0, 0));
        qy0[] qy0VarArr = new qy0[1];
        if (z) {
            fa1 fa1Var = new fa1(context, nvbVar);
            fa1Var.setGravity(17);
            qwb.X(fa1Var, svb.z6, nvbVar);
            fa1Var.setText(" " + fg6.M0(2131749226, null) + " ");
            fa1Var.setTextSize(14.0f);
            j.addView(fa1Var, n0f.t(yt7.T2, -2, 1, 28, 12, 28, 8));
            i2 = i;
            wj7 wj7Var = new wj7((Object) str, i2, (Object) qy0VarArr, (byte) 9);
            db6 a4 = s8f.a(context, 14.0f, i7, false, nvbVar);
            a4.setText(ul.F2(ul.P2(fg6.M0(2131749225, null), -1, 0, wj7Var, null), true));
            a4.setGravity(17);
            a4.setMaxWidth(uk5.a(a4.getText(), a4.getPaint()));
            j.addView(a4, n0f.t(-1, -2, 17, 32, 8, 32, 12));
            b7f.b(a4, 0.05f, 1.2f);
            b = 0;
            a4.setOnClickListener(new x91(wj7Var, b));
        } else {
            i2 = i;
            b = 0;
        }
        qy0Var.N = j;
        qy0Var.show();
        qy0VarArr[b] = qy0Var;
        frameLayout3.setOnClickListener(new View.OnClickListener() { // from class: y91
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                nvb nvbVar2 = nvbVar;
                qy0 qy0Var2 = qy0Var;
                String[] strArr2 = strArr;
                switch (b2) {
                    case 0:
                        ul.g(strArr2[0]);
                        new h41(qy0Var2.E, nvbVar2).i(fg6.M0(2131748665, null)).j();
                        break;
                    default:
                        ul.g(strArr2[0]);
                        new h41(qy0Var2.E, nvbVar2).i(fg6.M0(2131748665, null)).j();
                        break;
                }
            }
        });
        final byte b2 = 1;
        g61Var.setOnClickListener(new View.OnClickListener() { // from class: y91
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = b2;
                nvb nvbVar2 = nvbVar;
                qy0 qy0Var2 = qy0Var;
                String[] strArr2 = strArr;
                switch (b22) {
                    case 0:
                        ul.g(strArr2[0]);
                        new h41(qy0Var2.E, nvbVar2).i(fg6.M0(2131748665, null)).j();
                        break;
                    default:
                        ul.g(strArr2[0]);
                        new h41(qy0Var2.E, nvbVar2).i(fg6.M0(2131748665, null)).j();
                        break;
                }
            }
        });
        final ju juVar = new ju((Object) inputGroupCall, i2, (Object) strArr, (Object) frameLayout3, (Object) a3, (Object) qy0Var, (Object) nvbVar, (byte) 3);
        imageView3.setOnClickListener(new View.OnClickListener() { // from class: z91
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                qy0 qy0Var2 = qy0.this;
                hy0 hy0Var = qy0Var2.c;
                nvb nvbVar2 = nvbVar;
                sy5 I = sy5.I(hy0Var, nvbVar2, frameLayout3);
                String M0 = fg6.M0(2131751725, null);
                String[] strArr2 = strArr;
                I.b(R.drawable.msg_copy, M0, new xv0(strArr2, qy0Var2, nvbVar2, (byte) 14), false);
                I.b(R.drawable.msg_qrcode, fg6.M0(2131750426, null), new d41(context, strArr2, (byte) 5), false);
                I.m(R.drawable.msg_delete, juVar, fg6.M0(2131745695, null), z2, true);
                I.c0();
            }
        });
        g61Var2.setOnClickListener(new bi(context, str, strArr, nvbVar, qy0Var, (byte) 3));
        if (z2) {
            imageView2.setOnClickListener(new qg((Object) qy0Var, (Object) nvbVar, (Object) imageView2, (Object) juVar, (byte) 7));
        }
    }

    @Override // vn6
    public final q35 B() {
        return getBaseSimpleGlass().f();
    }

    @Override // org.telegram.ui.ActionBar.e, vn6
    public final boolean X(MotionEvent motionEvent, boolean z) {
        return true;
    }

    public final void a0(ArrayList arrayList, ka1 ka1Var) {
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
            ii2 ii2Var = ka1Var.e;
            if (ii2Var != null) {
                ii2Var.a(false, true);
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
        ii2 ii2Var2 = ka1Var.e;
        if (ii2Var2 != null) {
            ii2Var2.a(true, true);
        }
        o0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(svb.L6));
        hashSet.add(Integer.valueOf(svb.b7));
        hashSet.add(Integer.valueOf(svb.r7));
        hashSet.add(Integer.valueOf(svb.A6));
        hashSet.add(Integer.valueOf(svb.U7));
        hashSet.add(Integer.valueOf(svb.T7));
        hashSet.add(Integer.valueOf(svb.S7));
        hashSet.add(Integer.valueOf(svb.R7));
        hashSet.add(Integer.valueOf(svb.Q7));
        hashSet.add(Integer.valueOf(svb.P7));
        hashSet.add(Integer.valueOf(svb.O7));
        hashSet.add(Integer.valueOf(svb.J7));
        hashSet.add(Integer.valueOf(svb.Z8));
        hashSet.add(Integer.valueOf(svb.X8));
        hashSet.add(Integer.valueOf(svb.p6));
        hashSet.add(Integer.valueOf(svb.z9));
        hashSet.add(Integer.valueOf(svb.A9));
        hashSet.add(Integer.valueOf(svb.Xl));
        hashSet.add(Integer.valueOf(svb.B6));
        hashSet.add(Integer.valueOf(svb.c7));
        hashSet.add(Integer.valueOf(svb.G6));
        hashSet.add(Integer.valueOf(svb.d7));
        hashSet.add(Integer.valueOf(svb.t8));
        hashSet.add(Integer.valueOf(svb.A8));
        hashSet.add(Integer.valueOf(svb.v8));
        hashSet.add(Integer.valueOf(svb.s8));
    }

    public final void b0() {
        this.f.setTranslationY(((-this.S) - this.Q) - this.R);
    }

    public final void c0() {
        mhc mhcVar = this.c;
        uu5 uu5Var = this.mSystemInsets;
        hh0.i(mhcVar, uu5Var.b, uu5Var.d, a.getCurrentActionBarHeight() + ((int) this.I.c(ul.M(7.0f))), this.P);
        this.d.getLayoutParams().height = this.simpleActionBar.getExtraHeight() + a.getCurrentActionBarHeight() + this.mSystemInsets.b + ((int) this.I.c(ul.M(7.0f)));
        ((ViewGroup.MarginLayoutParams) this.I.getLayoutParams()).topMargin = (hh0.h(this.mSystemInsets.b) - ul.M(14.0f)) - ul.M(7.0f);
        ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).topMargin = a.getCurrentActionBarHeight() + this.mSystemInsets.b;
        this.a.setPadding(0, 0, 0, this.S + this.P);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 1;
        setHasOwnBackground(true);
        byte b2 = 0;
        if (!this.s) {
            this.simpleActionBar.setBackButtonDrawable(new je0(false));
        }
        this.simpleActionBar.setTitle(fg6.M0(2131752570, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new t8(this, (byte) 16));
        hta a = this.simpleActionBar.D().a(10, R.drawable.ic_ab_other);
        this.w = a;
        a.setContentDescription(fg6.M0(2131754834, null));
        byte b3 = 4;
        this.w.e(4, R.drawable.msg_archive_hide, fg6.M0(2131749069, null));
        this.w.Q(4, getMessagesController().w());
        c8 e = this.w.e(3, R.drawable.msg_delete, fg6.M0(2131751547, null));
        int i = svb.p7;
        e.d(getThemedColor(i), getThemedColor(i));
        mhc mhcVar = new mhc(this, new c(this, (byte) 21), new ba1(this), new ba1(this));
        this.c = mhcVar;
        mhcVar.setCaptureSectionsDecoratorAllowed(true);
        this.c.y1();
        this.c.setSectionsDrawBackground(true);
        this.c.h3.r = false;
        ca1 ca1Var = new ca1(b2, context, this);
        this.n = ca1Var;
        this.fragmentView = ca1Var;
        wn4 wn4Var = new wn4(context, null);
        this.h = wn4Var;
        wn4Var.setViewType(8);
        qwb.h(svb.a7, null, this.h);
        this.h.x = false;
        this.a = new mp0(this, context, this.h);
        this.c.setClipToPadding(false);
        this.c.setEmptyView(this.a);
        mhc mhcVar2 = this.c;
        l96 l96Var = new l96(1, false);
        this.b = l96Var;
        mhcVar2.setLayoutManager(l96Var);
        this.c.setVerticalScrollbarPosition(fg6.a0 ? 1 : 2);
        v07 v07Var = new v07(this.c, this.b);
        this.e = v07Var;
        t25 t25Var = this.glassEngine;
        Objects.requireNonNull(t25Var);
        v07Var.n = new wh0(t25Var, (byte) 25);
        this.n.addView(this.c, n0f.e(-1, -1, 3));
        this.n.addView(this.a, n0f.c(-1.0f, -1));
        View view = new View(context);
        this.d = view;
        view.setBackground(getBaseSimpleGlass().b(this.d));
        this.n.addView(this.d, n0f.e(-1, 0, 48));
        this.c.setOnScrollListener(new da1(this));
        boolean z = this.y;
        mp0 mp0Var = this.a;
        if (z) {
            mp0Var.c();
        } else {
            mp0Var.d();
        }
        ct4 ct4Var = new ct4(this.resourceProvider, context, false);
        this.f = ct4Var;
        ct4Var.c.setImageResource(R.drawable.filled_calls_plus);
        this.f.setContentDescription(fg6.M0(2131752608, null));
        this.f.setOnClickListener(new q91(this, b));
        this.n.addView(this.f, ct4.b());
        am3 am3Var = new am3(context);
        this.I = am3Var;
        am3Var.setPadding(ul.M(11.0f), ul.M(7.0f) + ul.M(14.0f), ul.M(11.0f), ul.M(7.0f) + ul.M(14.0f));
        this.I.setOnAnimatedHeightChangedListener(new r91(this, (byte) 1));
        am3 am3Var2 = this.I;
        lm0 c = getBaseSimpleGlass().c.c(this.I, null, false);
        c.q(c2e.n(this.resourceProvider));
        c.s(ul.M(24.0f));
        c.r(ul.M(7.0f));
        am3Var2.setBlurredBackground(c);
        FrameLayout frameLayout = new FrameLayout(context);
        this.J = frameLayout;
        this.I.addView(frameLayout);
        this.I.j(this.J, true, false);
        ea1 ea1Var = new ea1(this, context, this, this.n, this.resourceProvider);
        this.K = ea1Var;
        this.J.addView(ea1Var);
        this.I.setCallFragmentContextView(this.K);
        this.n.addView(this.I, n0f.d(-1, -2.0f, 48, -5.0f, -14.0f, -5.0f, 0.0f));
        this.n.addView(this.simpleActionBar);
        setBulletinDelegate(new yy(this, b3));
        if (this.s) {
            View view2 = this.fragmentView;
            ba1 ba1Var = new ba1(this);
            WeakHashMap weakHashMap = gpc.a;
            yoc.i(view2, ba1Var);
        }
        return this.fragmentView;
    }

    public final void d0(int i, int i2) {
        if (this.y) {
            return;
        }
        this.y = true;
        mp0 mp0Var = this.a;
        if (mp0Var != null && !this.E) {
            mp0Var.c();
        }
        mhc mhcVar = this.c;
        if (mhcVar != null) {
            mhcVar.h3.O(true);
        }
        TLRPC.TL_messages_search tL_messages_search = new TLRPC.TL_messages_search();
        tL_messages_search.limit = i2;
        tL_messages_search.peer = new TLRPC.TL_inputPeerEmpty();
        tL_messages_search.filter = new TLRPC.TL_inputMessagesFilterPhoneCalls();
        tL_messages_search.q = "";
        tL_messages_search.offset_id = i;
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_messages_search, new nf(this, (byte) 10), 2), this.classGuid);
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x00cd  */
    @Override // ut7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        Long l;
        mhc mhcVar;
        int i3;
        TLRPC.User X1;
        byte b;
        ArrayList arrayList;
        la1 la1Var;
        byte b2 = 2;
        ArrayList arrayList2 = this.x;
        byte b3 = 1;
        if (i != 1) {
            if (i == yt7.v) {
                if (!this.E || ((Boolean) objArr[2]).booleanValue()) {
                    return;
                }
                ArrayList arrayList3 = (ArrayList) objArr[0];
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    la1 la1Var2 = (la1) it.next();
                    Iterator it2 = la1Var2.c.iterator();
                    while (it2.hasNext()) {
                        if (arrayList3.contains(Integer.valueOf(((TLRPC.Message) it2.next()).id))) {
                            it2.remove();
                            r3 = 1;
                        }
                    }
                    if (la1Var2.c.isEmpty()) {
                        it.remove();
                    }
                }
                if (r3 == 0 || (mhcVar = this.c) == null) {
                    return;
                }
                mhcVar.h3.O(true);
                return;
            }
            if (i == yt7.B2) {
                qh7 messagesController = getMessagesController();
                messagesController.getClass();
                this.G = new ArrayList(messagesController.h.keySet());
                mhc mhcVar2 = this.c;
                if (mhcVar2 != null) {
                    mhcVar2.h3.O(true);
                    return;
                }
                return;
            }
            if (i != yt7.V) {
                if (i == yt7.x2 && (l = this.N) != null && l.equals((Long) objArr[0])) {
                    xsc.l(this.M, null, false, null, getParentActivity(), this, getAccountInstance());
                    this.N = null;
                    return;
                }
                return;
            }
            Long l2 = this.N;
            if (l2 == null || ((TLRPC.ChatFull) objArr[0]).id != l2.longValue() || getMessagesController().g1(this.N.longValue(), true, null) == null) {
                return;
            }
            xsc.l(this.M, null, false, null, getParentActivity(), this, getAccountInstance());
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
            k97 k97Var = (k97) obj;
            TLRPC.MessageAction messageAction = k97Var.k.action;
            if (messageAction instanceof TLRPC.TL_messageActionPhoneCall) {
                long a1 = k97Var.a1();
                long j = a1 == getUserConfig().e() ? k97Var.k.peer_id.user_id : a1;
                byte b4 = a1 == getUserConfig().e() ? (byte) 0 : (byte) 1;
                TLRPC.PhoneCallDiscardReason phoneCallDiscardReason = k97Var.k.action.reason;
                if (b4 == 1 && ((phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonMissed) || (phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonBusy))) {
                    b4 = b2;
                }
                if (b4 != 0 || (!(phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonMissed) && !(phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonBusy))) {
                    r12 = b4;
                }
                if (!arrayList2.isEmpty()) {
                    la1 la1Var3 = (la1) arrayList2.get(0);
                    ArrayList arrayList5 = la1Var3.b;
                    if (arrayList5.size() == 1) {
                        i3 = i5;
                        if (((TLRPC.User) arrayList5.get(0)).id == j && la1Var3.d == r12) {
                            la1Var3.c.add(0, k97Var.k);
                            i4 = i3;
                        }
                        la1 la1Var4 = new la1();
                        ArrayList arrayList6 = la1Var4.c;
                        arrayList6.clear();
                        arrayList6.add(k97Var.k);
                        ArrayList arrayList7 = la1Var4.b;
                        arrayList7.clear();
                        X1 = getMessagesController().X1(Long.valueOf(j));
                        if (X1 != null) {
                            arrayList7.add(X1);
                        }
                        la1Var4.d = r12;
                        la1Var4.e = k97Var.J4();
                        arrayList2.add(0, la1Var4);
                        this.c.h3.O(true);
                        b = b2;
                    }
                }
                i3 = i5;
                la1 la1Var42 = new la1();
                ArrayList arrayList62 = la1Var42.c;
                arrayList62.clear();
                arrayList62.add(k97Var.k);
                ArrayList arrayList72 = la1Var42.b;
                arrayList72.clear();
                X1 = getMessagesController().X1(Long.valueOf(j));
                if (X1 != null) {
                }
                la1Var42.d = r12;
                la1Var42.e = k97Var.J4();
                arrayList2.add(0, la1Var42);
                this.c.h3.O(true);
                b = b2;
            } else {
                i3 = i5;
                if (messageAction instanceof TLRPC.TL_messageActionConferenceCall) {
                    TLRPC.TL_messageActionConferenceCall tL_messageActionConferenceCall = (TLRPC.TL_messageActionConferenceCall) messageAction;
                    long a12 = k97Var.a1();
                    Set<Long> set = (Set) Collection.-EL.stream(tL_messageActionConferenceCall.other_participants).map(new c10(b3)).collect(Collectors.toSet());
                    set.add(Long.valueOf(a12 == getUserConfig().e() ? k97Var.k.peer_id.user_id : a12));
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
                                la1Var = null;
                                break;
                            }
                            la1Var = (la1) arrayList2.get(i6);
                            b = b2;
                            arrayList = arrayList2;
                            if (la1Var.a == tL_messageActionConferenceCall.call_id) {
                                break;
                            }
                            i6++;
                            b2 = b;
                            arrayList2 = arrayList;
                        }
                        if (la1Var != null) {
                            ArrayList arrayList8 = la1Var.b;
                            la1Var.c.add(0, k97Var.k);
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
                    la1 la1Var5 = new la1();
                    la1Var5.a = tL_messageActionConferenceCall.call_id;
                    ArrayList arrayList9 = la1Var5.c;
                    arrayList9.clear();
                    arrayList9.add(k97Var.k);
                    ArrayList arrayList10 = la1Var5.b;
                    arrayList10.clear();
                    for (Long l4 : set) {
                        l4.getClass();
                        TLRPC.User X13 = getMessagesController().X1(l4);
                        if (X13 != null) {
                            arrayList10.add(X13);
                        }
                    }
                    la1Var5.d = r12;
                    la1Var5.e = k97Var.J4();
                    arrayList2 = arrayList;
                    arrayList2.add(0, la1Var5);
                    this.c.h3.O(true);
                } else {
                    b = b2;
                }
            }
            i4 = i3;
            b2 = b;
        }
        hta htaVar = this.w;
        if (htaVar != null) {
            htaVar.setVisibility(arrayList2.isEmpty() ? 8 : 0);
        }
    }

    public final void e0(boolean z) {
        ii2 ii2Var;
        this.simpleActionBar.L();
        this.H.clear();
        int childCount = this.c.getChildCount();
        int i = 0;
        while (true) {
            mhc mhcVar = this.c;
            if (i >= childCount) {
                mhcVar.h3.O(true);
                return;
            }
            View childAt = mhcVar.getChildAt(i);
            if ((childAt instanceof ka1) && (ii2Var = ((ka1) childAt).e) != null) {
                ii2Var.a(false, z);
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
        la1 la1Var;
        TLRPC.User X12;
        ArrayList arrayList = this.x;
        byte b2 = 0;
        byte b3 = 1;
        if (tL_error == null) {
            TLRPC.messages_Messages messages_messages2 = (TLRPC.messages_Messages) tLObject;
            qh7.s1(this.currentAccount).k4(messages_messages2.users, false);
            qh7.s1(this.currentAccount).d4(messages_messages2.chats, false);
            this.F = messages_messages2.messages.isEmpty();
            la1 la1Var2 = !arrayList.isEmpty() ? (la1) f10.g(1, arrayList) : null;
            int i = 0;
            while (i < messages_messages2.messages.size()) {
                TLRPC.Message message = messages_messages2.messages.get(i);
                TLRPC.MessageAction messageAction = message.action;
                if (messageAction == null || (messageAction instanceof TLRPC.TL_messageActionHistoryClear)) {
                    messages_messages = messages_messages2;
                } else {
                    long C1 = k97.C1(message.from_id);
                    if (C1 == getUserConfig().e()) {
                        C1 = message.peer_id.user_id;
                    }
                    HashSet hashSet = new HashSet();
                    byte b4 = k97.C1(message.from_id) == getUserConfig().e() ? b2 : b3;
                    TLRPC.MessageAction messageAction2 = message.action;
                    byte b5 = 2;
                    if (messageAction2 instanceof TLRPC.TL_messageActionConferenceCall) {
                        TLRPC.TL_messageActionConferenceCall tL_messageActionConferenceCall = (TLRPC.TL_messageActionConferenceCall) messageAction2;
                        hashSet.add(Long.valueOf(C1));
                        hashSet.addAll((java.util.Collection) Collection.-EL.stream(tL_messageActionConferenceCall.other_participants).map(new c10(b3)).collect(Collectors.toSet()));
                        if (b4 == b3 && tL_messageActionConferenceCall.missed) {
                            b4 = 2;
                        }
                        byte b6 = (b4 == 0 && tL_messageActionConferenceCall.missed) ? (byte) 3 : b4;
                        messages_messages = messages_messages2;
                        if (la1Var2 != null) {
                            b = b6;
                            if (la1Var2.a == tL_messageActionConferenceCall.call_id) {
                                la1Var = la1Var2;
                                if (la1Var == null) {
                                    ArrayList arrayList2 = la1Var.b;
                                    la1Var.c.add(0, message);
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
                                    if (la1Var2 != null && !arrayList.contains(la1Var2)) {
                                        arrayList.add(la1Var2);
                                    }
                                    la1Var2 = new la1();
                                    la1Var2.a = tL_messageActionConferenceCall.call_id;
                                    ArrayList arrayList3 = la1Var2.c;
                                    arrayList3.clear();
                                    arrayList3.add(message);
                                    Iterator it2 = hashSet.iterator();
                                    while (it2.hasNext()) {
                                        Long l2 = (Long) it2.next();
                                        l2.getClass();
                                        ArrayList arrayList4 = la1Var2.b;
                                        if (Collection.-EL.stream(arrayList4).noneMatch(new vh((byte) 1, C1)) && (X12 = getMessagesController().X1(l2)) != null) {
                                            arrayList4.add(X12);
                                        }
                                    }
                                    la1Var2.d = b;
                                    TLRPC.MessageAction messageAction3 = message.action;
                                    la1Var2.e = messageAction3 != null && messageAction3.video;
                                }
                            }
                        } else {
                            b = b6;
                        }
                        int i3 = b2;
                        while (true) {
                            if (i3 >= arrayList.size()) {
                                la1Var = null;
                                break;
                            }
                            la1Var = (la1) arrayList.get(i3);
                            int i4 = i3;
                            if (la1Var.a == tL_messageActionConferenceCall.call_id) {
                                break;
                            } else {
                                i3 = i4 + 1;
                            }
                        }
                        if (la1Var == null) {
                        }
                    } else {
                        messages_messages = messages_messages2;
                        hashSet.add(Long.valueOf(C1));
                        TLRPC.PhoneCallDiscardReason phoneCallDiscardReason = message.action.reason;
                        if (b4 == 1 && ((phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonMissed) || (phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonBusy))) {
                            b4 = 2;
                        }
                        byte b7 = (b4 == 0 && ((phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonMissed) || (phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonBusy))) ? (byte) 3 : b4;
                        if (la1Var2 != null) {
                            ArrayList arrayList5 = la1Var2.b;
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
                        if (la1Var2 != null && !arrayList.contains(la1Var2)) {
                            arrayList.add(la1Var2);
                        }
                        la1Var2 = new la1();
                        la1Var2.c.clear();
                        Iterator it3 = hashSet.iterator();
                        while (it3.hasNext()) {
                            Long l3 = (Long) it3.next();
                            l3.getClass();
                            ArrayList arrayList6 = la1Var2.b;
                            if (Collection.-EL.stream(arrayList6).noneMatch(new vh(b5, C1)) && (X1 = getMessagesController().X1(l3)) != null) {
                                arrayList6.add(X1);
                            }
                        }
                        la1Var2.d = b7;
                        TLRPC.MessageAction messageAction4 = message.action;
                        la1Var2.e = messageAction4 != null && messageAction4.video;
                        la1Var2.c.add(message);
                    }
                }
                i++;
                messages_messages2 = messages_messages;
                b2 = 0;
                b3 = 1;
            }
            if (la1Var2 != null && !la1Var2.c.isEmpty() && !arrayList.contains(la1Var2)) {
                arrayList.add(la1Var2);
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
        mp0 mp0Var = this.a;
        if (mp0Var != null) {
            mp0Var.d();
        }
        mhc mhcVar = this.c;
        if (mhcVar != null) {
            mhcVar.h3.O(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ce9 getListViewForSimpleGlass() {
        return this.c;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new swb(this.c, 0, new Class[]{kf6.class}, new String[]{"progressBar"}, (Drawable[]) null, (rwb) null, svb.h6));
        ct4 ct4Var = this.f;
        if (ct4Var != null) {
            arrayList.add(new swb(ct4Var.c, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.O9));
            arrayList.add(new swb(this.f.c, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.P9));
            arrayList.add(new swb(this.f.c, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.Q9));
        }
        return arrayList;
    }

    public final void h0(wd wdVar, TLObject tLObject, HashSet hashSet, TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage, boolean z, TLRPC.TL_error tL_error) {
        wdVar.dismiss();
        if (!(tLObject instanceof TL_phone.groupCall)) {
            if (tL_error != null) {
                if ("GROUPCALL_INVALID".equalsIgnoreCase(tL_error.text)) {
                    showDialog(new l33(getParentActivity(), hashSet));
                    return;
                } else {
                    h41.b0(this).g0(tL_error, false);
                    return;
                }
            }
            return;
        }
        TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
        getMessagesController().k4(groupcall.users, false);
        getMessagesController().d4(groupcall.chats, false);
        if (groupcall.participants.isEmpty()) {
            showDialog(new l33(getParentActivity(), hashSet));
        } else {
            xsc.g(getParentActivity(), this.currentAccount, tL_inputGroupCallInviteMessage, z, groupcall.call, null);
        }
    }

    public final void i0(wd wdVar, TLObject tLObject, HashSet hashSet, TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage, boolean z, TLRPC.TL_error tL_error) {
        wdVar.dismiss();
        if (!(tLObject instanceof TL_phone.groupCall)) {
            if (tL_error != null) {
                if ("GROUPCALL_INVALID".equalsIgnoreCase(tL_error.text)) {
                    showDialog(new l33(getParentActivity(), hashSet));
                    return;
                } else {
                    h41.b0(this).g0(tL_error, false);
                    return;
                }
            }
            return;
        }
        TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
        getMessagesController().k4(groupcall.users, false);
        getMessagesController().d4(groupcall.chats, false);
        if (groupcall.participants.isEmpty()) {
            showDialog(new l33(getParentActivity(), hashSet));
        } else {
            xsc.g(getParentActivity(), this.currentAccount, tL_inputGroupCallInviteMessage, z, groupcall.call, null);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // vn6
    public final q35 j() {
        return getBaseSimpleGlass().e();
    }

    public final void j0(yfc yfcVar, View view) {
        int i = yfcVar.d;
        byte b = 0;
        if (i == 2) {
            l0(true);
            z31 J = h41.b0(this).J(R.raw.contact_check, ul.U2(fg6.M0(2131749205, null)), fg6.M0(2131743482, null), 5000, true, new r91(this, (byte) 0));
            J.j = 5000;
            J.j();
            return;
        }
        if (i == 1) {
            k0(this);
            return;
        }
        Object obj = yfcVar.H;
        boolean z = obj instanceof la1;
        int i2 = yt7.s;
        if (!z) {
            if (view instanceof na1) {
                Bundle bundle = new Bundle();
                bundle.putLong("chat_id", ((na1) view).c.id);
                getNotificationCenter().k(i2, new Object[0]);
                presentFragment(new gw1(bundle), this.r);
                return;
            }
            return;
        }
        la1 la1Var = (la1) obj;
        ArrayList arrayList = la1Var.c;
        if (this.simpleActionBar.M()) {
            a0(arrayList, (ka1) view);
            return;
        }
        if (la1Var.a == 0 || arrayList.isEmpty()) {
            Bundle bundle2 = new Bundle();
            bundle2.putLong("user_id", k97.B0((TLRPC.Message) arrayList.get(0)));
            bundle2.putInt("message_id", ((TLRPC.Message) arrayList.get(0)).id);
            getNotificationCenter().k(i2, new Object[0]);
            presentFragment(new gw1(bundle2), this.r);
            return;
        }
        boolean z2 = la1Var.e;
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = la1Var.b;
        int size = arrayList2.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj2 = arrayList2.get(i3);
            i3++;
            hashSet.add(Long.valueOf(((TLRPC.User) obj2).id));
        }
        TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage = new TLRPC.TL_inputGroupCallInviteMessage();
        tL_inputGroupCallInviteMessage.msg_id = ((TLRPC.Message) arrayList.get(0)).id;
        wd wdVar = new wd(3, null, getParentActivity());
        TL_phone.getGroupCall getgroupcall = new TL_phone.getGroupCall();
        getgroupcall.call = tL_inputGroupCallInviteMessage;
        getgroupcall.limit = getMessagesController().n4.H3.f();
        wdVar.setOnCancelListener(new t91(this, getConnectionsManager().sendRequest(getgroupcall, new s91(this, wdVar, hashSet, tL_inputGroupCallInviteMessage, z2, (byte) 0)), b));
        wdVar.t(600L);
    }

    public final void l0(boolean z) {
        if (z == getUserConfig().X) {
            return;
        }
        uic userConfig = getUserConfig();
        if (userConfig.X != z) {
            userConfig.X = z;
            userConfig.u(false);
        }
        this.c.h3.O(true);
        hta htaVar = this.w;
        if (htaVar != null) {
            htaVar.Q(4, getMessagesController().w());
        }
        yt7.f(this.currentAccount).k(yt7.T5, new Object[0]);
    }

    public final void n0(boolean z) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        wd wdVar = alertDialog$Builder.a;
        if (z) {
            wdVar.S = fg6.M0(2131751547, null);
            wdVar.U = fg6.M0(2131751546, null);
        } else {
            wdVar.S = fg6.M0(2131751517, null);
            wdVar.U = fg6.M0(2131751457, null);
        }
        boolean[] zArr = {false};
        FrameLayout frameLayout = new FrameLayout(getParentActivity());
        ni2 ni2Var = new ni2(getParentActivity(), 1);
        ni2Var.setBackground(svb.M0(false));
        ni2Var.e(fg6.M0(2131751516, null), "", false, false, false);
        ni2Var.setPadding(fg6.a0 ? ul.M(8.0f) : 0, 0, fg6.a0 ? 0 : ul.M(8.0f), 0);
        frameLayout.addView(ni2Var, n0f.d(-1, 48.0f, 51, 8.0f, 0.0f, 8.0f, 0.0f));
        ni2Var.setOnClickListener(new re(zArr, (byte) 6));
        alertDialog$Builder.n(frameLayout);
        alertDialog$Builder.j(fg6.M0(2131751556, null), new ph((Object) this, z, (Object) zArr, (byte) 2));
        alertDialog$Builder.g(fg6.M0(2131752563, null), null);
        showDialog(wdVar);
        TextView textView = (TextView) wdVar.f(-1);
        if (textView != null) {
            qwb.X(textView, svb.q7, null);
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
            ata ataVar = this.simpleActionBar;
            if (ataVar.e == null) {
                ataVar.A().c(2, R.drawable.msg_delete, ul.M(54.0f), fg6.M0(2131751556, null));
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
        qh7 messagesController = getMessagesController();
        messagesController.getClass();
        this.G = new ArrayList(messagesController.h.keySet());
        zfa zfaVar = this.O;
        if (zfaVar != null) {
            zfaVar.a();
            this.O = null;
        }
        yt7 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        zfa zfaVar2 = new zfa(notificationCenter, this);
        zfaVar2.b(1);
        zfaVar2.b(yt7.v);
        zfaVar2.b(yt7.B2);
        zfaVar2.b(yt7.V);
        zfaVar2.b(yt7.x2);
        this.O = zfaVar2;
        Bundle bundle = this.arguments;
        if (bundle != null) {
            this.r = bundle.getBoolean("needFinishFragment", true);
            this.s = this.arguments.getBoolean("hasMainTabs", false);
        }
        this.P = this.s ? ul.M(72.0f) : 0;
        this.Q = this.s ? ul.M(64.0f) : 0;
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        zfa zfaVar = this.O;
        if (zfaVar != null) {
            zfaVar.a();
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
                xsc.h(getParentActivity(), null, i);
            } else if (i == 103) {
                xsc.l(this.M, null, false, null, getParentActivity(), this, getAccountInstance());
            } else {
                TLRPC.UserFull Y1 = this.L != null ? getMessagesController().Y1(this.L.id) : null;
                xsc.m(this.L, i == 102, i == 102 || (Y1 != null && Y1.video_calls_available), getParentActivity(), null, getAccountInstance());
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        mhc mhcVar = this.c;
        if (mhcVar != null) {
            mhcVar.h3.O(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            mhc mhcVar = this.c;
            if (mhcVar != null) {
                int childCount = mhcVar.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = this.c.getChildAt(i);
                    if (childAt instanceof ka1) {
                        ((ka1) childAt).d.A(0);
                    }
                }
            }
        } catch (Exception e) {
            if4.g(e, true);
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

    @Override // vn6
    public final void w() {
        if (this.b.K0() < 15) {
            this.c.C0(0);
            return;
        }
        v07 v07Var = this.e;
        v07Var.b = 1;
        v07Var.o(0, 0, false, false);
    }

    public oa1() {
        this(null);
    }

    @Override // vn6
    public final void G() {
    }
}
