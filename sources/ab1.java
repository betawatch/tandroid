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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ab1 extends e implements ax7, xq6 {
    public boolean H;
    public boolean I;
    public ArrayList J;
    public final ArrayList K;
    public dn3 L;
    public FrameLayout M;
    public sa1 N;
    public k2d O;
    public bxb P;
    public Long Q;
    public zia R;
    public int S;
    public int T;
    public float U;
    public int V;
    public fq0 a;
    public xb6 b;
    public l8f c;
    public View d;
    public t37 e;
    public ru4 f;
    public lp4 h;
    public qa1 n;
    public boolean r;
    public boolean s;
    public nva w;
    public final ArrayList x;
    public boolean y;

    public ab1(Bundle bundle) {
        super(bundle);
        this.r = true;
        this.x = new ArrayList();
        this.K = new ArrayList();
    }

    public static void s0(e eVar) {
        eVar.presentFragment(new ua1(eu2.m("isCall", true), eVar.getCurrentAccount(), eVar));
    }

    public static void u0(final Context context, int i, y6c y6cVar, String str, final ule uleVar, boolean z, final boolean z2) {
        int i2;
        int i3 = yle.b5;
        int u0 = yle.u0(i3, uleVar);
        final dz0 dz0Var = new dz0(1, uleVar, context, false);
        dz0Var.p0(u0);
        dz0Var.E(u0);
        dz0Var.q0(i3);
        dz0Var.F(i3);
        final String[] strArr = {str};
        LinearLayout j = y69.j(context, 1);
        j.setPadding(0, 0, 0, nm.M(8.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        j.addView(frameLayout, euh.t(-1, 92, 17, 0, 0, 0, 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        ImageView imageView = new ImageView(context);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(R.drawable.story_link);
        imageView.setScaleX(2.0f);
        imageView.setScaleY(2.0f);
        frameLayout2.addView(imageView, euh.e(-1, -1, 17));
        int M = nm.M(80.0f);
        int i4 = yle.xi;
        ShapeDrawable I = yle.I(M, yle.u0(i4, uleVar));
        wme M2 = ane.M(i4);
        frameLayout2.setBackground(I);
        ane.j(frameLayout2, I, M2, null, uleVar);
        frameLayout.addView(frameLayout2, euh.d(80, 80.0f, 1, 0.0f, 12.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(R.drawable.ic_ab_other);
        int i5 = yle.s6;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        ane.s(imageView2, i5, uleVar, mode);
        int i6 = yle.c6;
        qw9 d0 = yle.d0(yle.u0(i6, uleVar), 1, -1);
        wme M3 = ane.M(i6);
        imageView2.setBackground(d0);
        ane.j(imageView2, d0, null, M3, uleVar);
        if (z2) {
            frameLayout.addView(imageView2, euh.d(56, 56.0f, 53, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        int i7 = yle.A6;
        od6 a = s3i.a(context, 20.0f, i7, true, uleVar);
        a.setText(fj6.M0(2131749114, null));
        a.setGravity(17);
        j.addView(a, euh.t(-1, -2, 17, 32, 16, 32, 8));
        od6 a2 = s3i.a(context, 14.0f, i7, false, uleVar);
        a2.setText(fj6.M0(2131749115, null));
        a2.setGravity(17);
        a2.setMaxWidth(an5.a(a2.getText(), a2.getPaint()));
        j.addView(a2, euh.t(-1, -2, 17, 32, 0, 32, 18));
        String substring = str.startsWith("https://") ? str.substring(8) : str;
        final FrameLayout frameLayout3 = new FrameLayout(context);
        u0i.b(frameLayout3, 0.01f, 1.2f);
        int i8 = yle.U6;
        qw9 X = yle.X(yle.u0(i8, uleVar), yle.s(yle.u0(i8, uleVar), yle.u0(i6, uleVar)), 12, 12);
        wme M4 = ane.M(i8);
        wme p = ane.p(i8, i6);
        frameLayout3.setBackground(X);
        ane.j(frameLayout3, X, M4, p, uleVar);
        j.addView(frameLayout3, euh.t(-1, -2, 7, 16, 0, 16, 0));
        od6 a3 = s3i.a(context, 13.0f, i7, false, uleVar);
        a3.setPadding(nm.M(16.0f), nm.M(14.0f), 0, nm.M(14.0f));
        a3.setText(substring);
        frameLayout3.addView(a3, euh.d(-1, -1.0f, ex7.D1, 0.0f, 0.0f, 30.0f, 0.0f));
        ImageView imageView3 = new ImageView(context);
        imageView3.setImageDrawable(context.getDrawable(R.drawable.ic_ab_other));
        imageView3.setContentDescription(fj6.M0(2131754834, null));
        imageView3.setScaleType(scaleType);
        ane.s(imageView3, yle.l5, uleVar, mode);
        frameLayout3.addView(imageView3, euh.e(40, 48, 21));
        LinearLayout j2 = y69.j(context, 0);
        j.addView(j2, euh.k(16.0f, 12.0f, 16.0f, 0.0f, -1, -2));
        w61 w61Var = new w61(uleVar, context, true);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("c ");
        spannableStringBuilder.append((CharSequence) fj6.M0(2131749122, null));
        spannableStringBuilder.setSpan(new to2(R.drawable.msg_copy_filled, 0), 0, 1, 33);
        w61Var.i(spannableStringBuilder, false, true);
        j2.addView(w61Var, euh.q(-1, 48, 1.0f, 51, 0, 0, 6, 0));
        w61 w61Var2 = new w61(uleVar, context, true);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("c ");
        spannableStringBuilder2.append((CharSequence) fj6.M0(2131749116, null));
        spannableStringBuilder2.setSpan(new to2(R.drawable.msg_share_filled, 0), 0, 1, 33);
        w61Var2.i(spannableStringBuilder2, false, true);
        j2.addView(w61Var2, euh.q(-1, 48, 1.0f, 51, 6, 0, 0, 0));
        dz0[] dz0VarArr = new dz0[1];
        if (z) {
            xs0 xs0Var = new xs0(context, uleVar, (byte) 1);
            xs0Var.setGravity(17);
            ane.X(xs0Var, yle.t6, uleVar);
            xs0Var.setText(" " + fj6.M0(2131749121, null) + " ");
            xs0Var.setTextSize(14.0f);
            j.addView(xs0Var, euh.t(ex7.T2, -2, 1, 28, 12, 28, 8));
            i2 = i;
            qm7 qm7Var = new qm7((Object) str, i2, (Object) dz0VarArr, (byte) 9);
            od6 a4 = s3i.a(context, 14.0f, i7, false, uleVar);
            a4.setText(nm.I2(nm.S2(fj6.M0(2131749120, null), -1, 0, qm7Var, null), true));
            a4.setGravity(17);
            a4.setMaxWidth(an5.a(a4.getText(), a4.getPaint()));
            j.addView(a4, euh.t(-1, -2, 17, 32, 8, 32, 12));
            u0i.b(a4, 0.05f, 1.2f);
            a4.setOnClickListener(new p81(qm7Var, (byte) 2));
        } else {
            i2 = i;
        }
        dz0Var.Q = j;
        dz0Var.show();
        final byte b = 0;
        dz0VarArr[0] = dz0Var;
        frameLayout3.setOnClickListener(new View.OnClickListener() { // from class: ma1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                ule uleVar2 = uleVar;
                dz0 dz0Var2 = dz0Var;
                String[] strArr2 = strArr;
                switch (b2) {
                    case 0:
                        nm.g(strArr2[0]);
                        new v41(dz0Var2.H, uleVar2).i(fj6.M0(2131748557, null)).j();
                        break;
                    default:
                        nm.g(strArr2[0]);
                        new v41(dz0Var2.H, uleVar2).i(fj6.M0(2131748557, null)).j();
                        break;
                }
            }
        });
        final byte b2 = 1;
        w61Var.setOnClickListener(new View.OnClickListener() { // from class: ma1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = b2;
                ule uleVar2 = uleVar;
                dz0 dz0Var2 = dz0Var;
                String[] strArr2 = strArr;
                switch (b22) {
                    case 0:
                        nm.g(strArr2[0]);
                        new v41(dz0Var2.H, uleVar2).i(fj6.M0(2131748557, null)).j();
                        break;
                    default:
                        nm.g(strArr2[0]);
                        new v41(dz0Var2.H, uleVar2).i(fj6.M0(2131748557, null)).j();
                        break;
                }
            }
        });
        final bv bvVar = new bv((Object) y6cVar, i2, (Object) strArr, (Object) frameLayout3, (Object) a3, (Object) dz0Var, (Object) uleVar, (byte) 3);
        imageView3.setOnClickListener(new View.OnClickListener() { // from class: na1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                dz0 dz0Var2 = dz0.this;
                uy0 uy0Var = dz0Var2.c;
                ule uleVar2 = uleVar;
                h16 I2 = h16.I(uy0Var, uleVar2, frameLayout3);
                String M0 = fj6.M0(2131751690, null);
                String[] strArr2 = strArr;
                I2.b(R.drawable.msg_copy, M0, new kw0(strArr2, dz0Var2, uleVar2, (byte) 14), false);
                I2.b(R.drawable.msg_qrcode, fj6.M0(2131750352, null), new a21(context, strArr2, (byte) 8), false);
                I2.m(R.drawable.msg_delete, bvVar, fj6.M0(2131745551, null), z2, true);
                I2.c0();
            }
        });
        w61Var2.setOnClickListener(new yi(context, str, strArr, uleVar, dz0Var, (byte) 3));
        if (z2) {
            imageView2.setOnClickListener(new th((Object) dz0Var, (Object) uleVar, (Object) imageView2, (Object) bvVar, (byte) 7));
        }
    }

    @Override // xq6
    public final e75 F() {
        return getBaseSimpleGlass().f();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(yle.F6));
        hashSet.add(Integer.valueOf(yle.V6));
        hashSet.add(Integer.valueOf(yle.l7));
        hashSet.add(Integer.valueOf(yle.u6));
        hashSet.add(Integer.valueOf(yle.O7));
        hashSet.add(Integer.valueOf(yle.N7));
        hashSet.add(Integer.valueOf(yle.M7));
        hashSet.add(Integer.valueOf(yle.L7));
        hashSet.add(Integer.valueOf(yle.K7));
        hashSet.add(Integer.valueOf(yle.J7));
        hashSet.add(Integer.valueOf(yle.I7));
        hashSet.add(Integer.valueOf(yle.D7));
        hashSet.add(Integer.valueOf(yle.T8));
        hashSet.add(Integer.valueOf(yle.R8));
        hashSet.add(Integer.valueOf(yle.j6));
        hashSet.add(Integer.valueOf(yle.t9));
        hashSet.add(Integer.valueOf(yle.u9));
        hashSet.add(Integer.valueOf(yle.Rl));
        hashSet.add(Integer.valueOf(yle.v6));
        hashSet.add(Integer.valueOf(yle.W6));
        hashSet.add(Integer.valueOf(yle.A6));
        hashSet.add(Integer.valueOf(yle.X6));
        hashSet.add(Integer.valueOf(yle.n8));
        hashSet.add(Integer.valueOf(yle.u8));
        hashSet.add(Integer.valueOf(yle.p8));
        hashSet.add(Integer.valueOf(yle.m8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 1;
        setHasOwnBackground(true);
        byte b2 = 0;
        if (!this.s) {
            this.simpleActionBar.setBackButtonDrawable(new ff0(false));
        }
        this.simpleActionBar.setTitle(fj6.M0(2131752539, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new s8(this, (byte) 17));
        nva a = this.simpleActionBar.E().a(10, R.drawable.ic_ab_other);
        this.w = a;
        a.setContentDescription(fj6.M0(2131754834, null));
        this.w.e(4, R.drawable.msg_archive_hide, fj6.M0(2131748964, null));
        this.w.R(4, getMessagesController().w());
        a8 e = this.w.e(3, R.drawable.msg_delete, fj6.M0(2131751512, null));
        int i = yle.j7;
        e.d(getThemedColor(i), getThemedColor(i));
        l8f l8fVar = new l8f(this, new d(this, (byte) 21), new pa1(this), new pa1(this));
        this.c = l8fVar;
        l8fVar.setCaptureSectionsDecoratorAllowed(true);
        this.c.z1();
        this.c.setSectionsDrawBackground(true);
        this.c.j3.r = false;
        qa1 qa1Var = new qa1(b2, context, this);
        this.n = qa1Var;
        this.fragmentView = qa1Var;
        lp4 lp4Var = new lp4(context, null);
        this.h = lp4Var;
        lp4Var.setViewType(8);
        ane.h(yle.U6, null, this.h);
        this.h.x = false;
        this.a = new fq0(this, context, this.h);
        this.c.setClipToPadding(false);
        this.c.setEmptyView(this.a);
        l8f l8fVar2 = this.c;
        xb6 xb6Var = new xb6(1, false);
        this.b = xb6Var;
        l8fVar2.setLayoutManager(xb6Var);
        this.c.setVerticalScrollbarPosition(fj6.a0 ? 1 : 2);
        t37 t37Var = new t37(this.c, this.b);
        this.e = t37Var;
        d65 d65Var = this.glassEngine;
        Objects.requireNonNull(d65Var);
        t37Var.h = new ag0(d65Var, (byte) 28);
        this.n.addView(this.c, euh.e(-1, -1, 3));
        this.n.addView(this.a, euh.c(-1.0f, -1));
        View view = new View(context);
        this.d = view;
        view.setBackground(getBaseSimpleGlass().b(this.d));
        this.n.addView(this.d, euh.e(-1, 0, 48));
        this.c.setOnScrollListener(new ra1(this));
        boolean z = this.y;
        fq0 fq0Var = this.a;
        if (z) {
            fq0Var.c();
        } else {
            fq0Var.d();
        }
        ru4 ru4Var = new ru4(this.resourceProvider, context, false);
        this.f = ru4Var;
        ru4Var.c.setImageResource(R.drawable.filled_calls_plus);
        this.f.setContentDescription(fj6.M0(2131752577, null));
        this.f.setOnClickListener(new fa1(this, b));
        this.n.addView(this.f, ru4.b());
        dn3 dn3Var = new dn3(context);
        this.L = dn3Var;
        dn3Var.setPadding(nm.M(11.0f), nm.M(7.0f) + nm.M(14.0f), nm.M(11.0f), nm.M(7.0f) + nm.M(14.0f));
        this.L.setOnAnimatedHeightChangedListener(new ga1(this, (byte) 1));
        dn3 dn3Var2 = this.L;
        in0 c = getBaseSimpleGlass().c.c(this.L, null, false);
        c.q(awg.o(this.resourceProvider));
        c.s(nm.M(24.0f));
        c.r(nm.M(7.0f));
        dn3Var2.setBlurredBackground(c);
        FrameLayout frameLayout = new FrameLayout(context);
        this.M = frameLayout;
        this.L.addView(frameLayout);
        this.L.j(this.M, true, false);
        sa1 sa1Var = new sa1(this, context, this, this.n, this.resourceProvider, (byte) 0);
        this.N = sa1Var;
        this.M.addView(sa1Var);
        this.L.setCallFragmentContextView(this.N);
        this.n.addView(this.L, euh.d(-1, -2.0f, 48, -5.0f, -14.0f, -5.0f, 0.0f));
        this.n.addView(this.simpleActionBar);
        setBulletinDelegate(new tz(this, (byte) 5));
        if (this.s) {
            View view2 = this.fragmentView;
            pa1 pa1Var = new pa1(this);
            WeakHashMap weakHashMap = cif.a;
            uhf.i(view2, pa1Var);
        }
        return this.fragmentView;
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x00cd  */
    @Override // ax7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        Long l;
        l8f l8fVar;
        int i3;
        k2d b2;
        byte b;
        ArrayList arrayList;
        xa1 xa1Var;
        byte b3 = 2;
        ArrayList arrayList2 = this.x;
        byte b4 = 1;
        if (i != 1) {
            if (i == ex7.v) {
                if (!this.H || ((Boolean) objArr[2]).booleanValue()) {
                    return;
                }
                ArrayList arrayList3 = (ArrayList) objArr[0];
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    xa1 xa1Var2 = (xa1) it.next();
                    Iterator it2 = xa1Var2.c.iterator();
                    while (it2.hasNext()) {
                        if (arrayList3.contains(Integer.valueOf(((TLRPC.Message) it2.next()).id))) {
                            it2.remove();
                            r3 = 1;
                        }
                    }
                    if (xa1Var2.c.isEmpty()) {
                        it.remove();
                    }
                }
                if (r3 == 0 || (l8fVar = this.c) == null) {
                    return;
                }
                l8fVar.j3.O(true);
                return;
            }
            if (i == ex7.B2) {
                mk7 messagesController = getMessagesController();
                messagesController.getClass();
                this.J = new ArrayList(messagesController.h.keySet());
                l8f l8fVar2 = this.c;
                if (l8fVar2 != null) {
                    l8fVar2.j3.O(true);
                    return;
                }
                return;
            }
            if (i != ex7.V) {
                if (i == ex7.x2 && (l = this.Q) != null && l.equals((Long) objArr[0])) {
                    ulf.l(this.P, null, false, null, getParentActivity(), this, getAccountInstance());
                    this.Q = null;
                    return;
                }
                return;
            }
            Long l2 = this.Q;
            if (l2 == null || ((dxb) objArr[0]).id != l2.longValue() || getMessagesController().i1(this.Q.longValue(), true, null) == null) {
                return;
            }
            ulf.l(this.P, null, false, null, getParentActivity(), this, getAccountInstance());
            this.Q = null;
            return;
        }
        if (!this.H || ((Boolean) objArr[2]).booleanValue()) {
            return;
        }
        ArrayList arrayList4 = (ArrayList) objArr[1];
        int size = arrayList4.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList4.get(i4);
            int i5 = i4 + 1;
            dc7 dc7Var = (dc7) obj;
            aec aecVar = dc7Var.k.action;
            if (aecVar instanceof ggc) {
                long d1 = dc7Var.d1();
                long j = d1 == getUserConfig().e() ? dc7Var.k.peer_id.user_id : d1;
                byte b5 = d1 == getUserConfig().e() ? (byte) 0 : (byte) 1;
                plc plcVar = dc7Var.k.action.reason;
                if (b5 == 1 && ((plcVar instanceof tlc) || (plcVar instanceof qlc))) {
                    b5 = b3;
                }
                if (b5 != 0 || (!(plcVar instanceof tlc) && !(plcVar instanceof qlc))) {
                    r12 = b5;
                }
                if (!arrayList2.isEmpty()) {
                    xa1 xa1Var3 = (xa1) arrayList2.get(0);
                    ArrayList arrayList5 = xa1Var3.b;
                    if (arrayList5.size() == 1) {
                        i3 = i5;
                        if (((k2d) arrayList5.get(0)).id == j && xa1Var3.d == r12) {
                            xa1Var3.c.add(0, dc7Var.k);
                            i4 = i3;
                        }
                        xa1 xa1Var4 = new xa1();
                        ArrayList arrayList6 = xa1Var4.c;
                        arrayList6.clear();
                        arrayList6.add(dc7Var.k);
                        ArrayList arrayList7 = xa1Var4.b;
                        arrayList7.clear();
                        b2 = getMessagesController().b2(Long.valueOf(j));
                        if (b2 != null) {
                            arrayList7.add(b2);
                        }
                        xa1Var4.d = r12;
                        xa1Var4.e = dc7Var.X4();
                        arrayList2.add(0, xa1Var4);
                        this.c.j3.O(true);
                        b = b3;
                    }
                }
                i3 = i5;
                xa1 xa1Var42 = new xa1();
                ArrayList arrayList62 = xa1Var42.c;
                arrayList62.clear();
                arrayList62.add(dc7Var.k);
                ArrayList arrayList72 = xa1Var42.b;
                arrayList72.clear();
                b2 = getMessagesController().b2(Long.valueOf(j));
                if (b2 != null) {
                }
                xa1Var42.d = r12;
                xa1Var42.e = dc7Var.X4();
                arrayList2.add(0, xa1Var42);
                this.c.j3.O(true);
                b = b3;
            } else {
                i3 = i5;
                if (aecVar instanceof yec) {
                    yec yecVar = (yec) aecVar;
                    long d12 = dc7Var.d1();
                    Set<Long> set = (Set) Collection.-EL.stream(yecVar.other_participants).map(new v10(b4)).collect(Collectors.toSet());
                    set.add(Long.valueOf(d12 == getUserConfig().e() ? dc7Var.k.peer_id.user_id : d12));
                    byte b6 = d12 == getUserConfig().e() ? (byte) 0 : (byte) 1;
                    if (b6 == 1 && yecVar.missed) {
                        b6 = b3;
                    }
                    r12 = (b6 == 0 && yecVar.missed) ? (byte) 3 : b6;
                    if (arrayList2.isEmpty()) {
                        b = b3;
                        arrayList = arrayList2;
                    } else {
                        int i6 = 0;
                        while (true) {
                            if (i6 >= arrayList2.size()) {
                                b = b3;
                                arrayList = arrayList2;
                                xa1Var = null;
                                break;
                            }
                            xa1Var = (xa1) arrayList2.get(i6);
                            b = b3;
                            arrayList = arrayList2;
                            if (xa1Var.a == yecVar.call_id) {
                                break;
                            }
                            i6++;
                            b3 = b;
                            arrayList2 = arrayList;
                        }
                        if (xa1Var != null) {
                            ArrayList arrayList8 = xa1Var.b;
                            xa1Var.c.add(0, dc7Var.k);
                            for (Long l3 : set) {
                                long longValue = l3.longValue();
                                int size2 = arrayList8.size();
                                int i7 = 0;
                                while (true) {
                                    if (i7 < size2) {
                                        Object obj2 = arrayList8.get(i7);
                                        i7++;
                                        if (longValue == ((k2d) obj2).id) {
                                            break;
                                        }
                                    } else {
                                        k2d b22 = getMessagesController().b2(l3);
                                        if (b22 != null) {
                                            arrayList8.add(b22);
                                        }
                                    }
                                }
                            }
                            this.c.j3.O(true);
                            i4 = i3;
                            b3 = b;
                            arrayList2 = arrayList;
                        }
                    }
                    xa1 xa1Var5 = new xa1();
                    xa1Var5.a = yecVar.call_id;
                    ArrayList arrayList9 = xa1Var5.c;
                    arrayList9.clear();
                    arrayList9.add(dc7Var.k);
                    ArrayList arrayList10 = xa1Var5.b;
                    arrayList10.clear();
                    for (Long l4 : set) {
                        l4.getClass();
                        k2d b23 = getMessagesController().b2(l4);
                        if (b23 != null) {
                            arrayList10.add(b23);
                        }
                    }
                    xa1Var5.d = r12;
                    xa1Var5.e = dc7Var.X4();
                    arrayList2 = arrayList;
                    arrayList2.add(0, xa1Var5);
                    this.c.j3.O(true);
                } else {
                    b = b3;
                }
            }
            i4 = i3;
            b3 = b;
        }
        nva nvaVar = this.w;
        if (nvaVar != null) {
            nvaVar.setVisibility(arrayList2.isEmpty() ? 8 : 0);
        }
    }

    @Override // org.telegram.ui.ActionBar.e, xq6
    public final boolean e0(MotionEvent motionEvent, boolean z) {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ch9 getListViewForSimpleGlass() {
        return this.c;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new cne(this.c, 0, new Class[]{th6.class}, new String[]{"progressBar"}, (Drawable[]) null, (bne) null, yle.b6));
        ru4 ru4Var = this.f;
        if (ru4Var != null) {
            arrayList.add(new cne(ru4Var.c, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.I9));
            arrayList.add(new cne(this.f.c, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.J9));
            arrayList.add(new cne(this.f.c, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.K9));
        }
        return arrayList;
    }

    public final void i0(ArrayList arrayList, wa1 wa1Var) {
        if (arrayList.isEmpty()) {
            return;
        }
        boolean n0 = n0(arrayList);
        ArrayList arrayList2 = this.K;
        if (n0) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                arrayList2.remove(Integer.valueOf(((TLRPC.Message) arrayList.get(i)).id));
            }
            ki2 ki2Var = wa1Var.e;
            if (ki2Var != null) {
                ki2Var.a(false, true);
            }
            w0();
            return;
        }
        int size2 = arrayList.size();
        for (int i2 = 0; i2 < size2; i2++) {
            Integer valueOf = Integer.valueOf(((TLRPC.Message) arrayList.get(i2)).id);
            if (!arrayList2.contains(valueOf)) {
                arrayList2.add(valueOf);
            }
        }
        ki2 ki2Var2 = wa1Var.e;
        if (ki2Var2 != null) {
            ki2Var2.a(true, true);
        }
        w0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        this.f.setTranslationY(((-this.V) - this.T) - this.U);
    }

    @Override // xq6
    public final e75 k() {
        return getBaseSimpleGlass().e();
    }

    public final void k0() {
        l8f l8fVar = this.c;
        ex5 ex5Var = this.mSystemInsets;
        di0.i(l8fVar, ex5Var.b, ex5Var.d, a.getCurrentActionBarHeight() + ((int) this.L.c(nm.M(7.0f))), this.S);
        this.d.getLayoutParams().height = this.simpleActionBar.getExtraHeight() + a.getCurrentActionBarHeight() + this.mSystemInsets.b + ((int) this.L.c(nm.M(7.0f)));
        ((ViewGroup.MarginLayoutParams) this.L.getLayoutParams()).topMargin = (di0.h(this.mSystemInsets.b) - nm.M(14.0f)) - nm.M(7.0f);
        ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).topMargin = a.getCurrentActionBarHeight() + this.mSystemInsets.b;
        this.a.setPadding(0, 0, 0, this.V + this.S);
    }

    public final void l0(int i, int i2) {
        if (this.y) {
            return;
        }
        this.y = true;
        fq0 fq0Var = this.a;
        if (fq0Var != null && !this.H) {
            fq0Var.c();
        }
        l8f l8fVar = this.c;
        if (l8fVar != null) {
            l8fVar.j3.O(true);
        }
        k5e k5eVar = new k5e();
        k5eVar.limit = i2;
        k5eVar.peer = new o8c();
        k5eVar.filter = new xic();
        k5eVar.q = "";
        k5eVar.offset_id = i;
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(k5eVar, new fg(this, (byte) 10), 2), this.classGuid);
    }

    public final void m0(boolean z) {
        ki2 ki2Var;
        this.simpleActionBar.M();
        this.K.clear();
        int childCount = this.c.getChildCount();
        int i = 0;
        while (true) {
            l8f l8fVar = this.c;
            if (i >= childCount) {
                l8fVar.j3.O(true);
                return;
            }
            View childAt = l8fVar.getChildAt(i);
            if ((childAt instanceof wa1) && (ki2Var = ((wa1) childAt).e) != null) {
                ki2Var.a(false, z);
            }
            i++;
        }
    }

    public final boolean n0(ArrayList arrayList) {
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (this.K.contains(Integer.valueOf(((TLRPC.Message) arrayList.get(i)).id))) {
                return true;
            }
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean needDelayOpenAnimation() {
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:117:0x01db, code lost:
    
        if (r5.d != r15) goto L102;
     */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0129  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void o0(TLObject tLObject, TLRPC.TL_error tL_error) {
        boolean z;
        ifd ifdVar;
        k2d b2;
        byte b;
        xa1 xa1Var;
        k2d b22;
        ArrayList arrayList = this.x;
        byte b3 = 0;
        byte b4 = 1;
        if (tL_error == null) {
            ifd ifdVar2 = (ifd) tLObject;
            mk7.w1(this.currentAccount).o4(ifdVar2.users, false);
            mk7.w1(this.currentAccount).h4(ifdVar2.chats, false);
            this.I = ifdVar2.messages.isEmpty();
            xa1 xa1Var2 = !arrayList.isEmpty() ? (xa1) h50.g(1, arrayList) : null;
            int i = 0;
            while (i < ifdVar2.messages.size()) {
                TLRPC.Message message = ifdVar2.messages.get(i);
                aec aecVar = message.action;
                if (aecVar == null || (aecVar instanceof qfc)) {
                    ifdVar = ifdVar2;
                } else {
                    long G1 = dc7.G1(message.from_id);
                    if (G1 == getUserConfig().e()) {
                        G1 = message.peer_id.user_id;
                    }
                    HashSet hashSet = new HashSet();
                    byte b5 = dc7.G1(message.from_id) == getUserConfig().e() ? b3 : b4;
                    aec aecVar2 = message.action;
                    byte b6 = 2;
                    if (aecVar2 instanceof yec) {
                        yec yecVar = (yec) aecVar2;
                        hashSet.add(Long.valueOf(G1));
                        hashSet.addAll((java.util.Collection) Collection.-EL.stream(yecVar.other_participants).map(new v10(b4)).collect(Collectors.toSet()));
                        if (b5 == b4 && yecVar.missed) {
                            b5 = 2;
                        }
                        byte b7 = (b5 == 0 && yecVar.missed) ? (byte) 3 : b5;
                        ifdVar = ifdVar2;
                        if (xa1Var2 != null) {
                            b = b7;
                            if (xa1Var2.a == yecVar.call_id) {
                                xa1Var = xa1Var2;
                                if (xa1Var == null) {
                                    ArrayList arrayList2 = xa1Var.b;
                                    xa1Var.c.add(0, message);
                                    Iterator it = hashSet.iterator();
                                    while (it.hasNext()) {
                                        Long l = (Long) it.next();
                                        long longValue = l.longValue();
                                        int size = arrayList2.size();
                                        int i2 = 0;
                                        while (true) {
                                            if (i2 >= size) {
                                                k2d b23 = getMessagesController().b2(l);
                                                if (b23 != null) {
                                                    arrayList2.add(b23);
                                                }
                                            } else {
                                                Object obj = arrayList2.get(i2);
                                                i2++;
                                                if (longValue == ((k2d) obj).id) {
                                                    break;
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    if (xa1Var2 != null && !arrayList.contains(xa1Var2)) {
                                        arrayList.add(xa1Var2);
                                    }
                                    xa1Var2 = new xa1();
                                    xa1Var2.a = yecVar.call_id;
                                    ArrayList arrayList3 = xa1Var2.c;
                                    arrayList3.clear();
                                    arrayList3.add(message);
                                    Iterator it2 = hashSet.iterator();
                                    while (it2.hasNext()) {
                                        Long l2 = (Long) it2.next();
                                        l2.getClass();
                                        ArrayList arrayList4 = xa1Var2.b;
                                        if (Collection.-EL.stream(arrayList4).noneMatch(new rf((byte) 1, G1)) && (b22 = getMessagesController().b2(l2)) != null) {
                                            arrayList4.add(b22);
                                        }
                                    }
                                    xa1Var2.d = b;
                                    aec aecVar3 = message.action;
                                    xa1Var2.e = aecVar3 != null && aecVar3.video;
                                }
                            }
                        } else {
                            b = b7;
                        }
                        int i3 = b3;
                        while (true) {
                            if (i3 >= arrayList.size()) {
                                xa1Var = null;
                                break;
                            }
                            xa1Var = (xa1) arrayList.get(i3);
                            int i4 = i3;
                            if (xa1Var.a == yecVar.call_id) {
                                break;
                            } else {
                                i3 = i4 + 1;
                            }
                        }
                        if (xa1Var == null) {
                        }
                    } else {
                        ifdVar = ifdVar2;
                        hashSet.add(Long.valueOf(G1));
                        plc plcVar = message.action.reason;
                        if (b5 == 1 && ((plcVar instanceof tlc) || (plcVar instanceof qlc))) {
                            b5 = 2;
                        }
                        byte b8 = (b5 == 0 && ((plcVar instanceof tlc) || (plcVar instanceof qlc))) ? (byte) 3 : b5;
                        if (xa1Var2 != null) {
                            ArrayList arrayList5 = xa1Var2.b;
                            if (hashSet.size() == arrayList5.size()) {
                                int size2 = arrayList5.size();
                                int i5 = 0;
                                while (true) {
                                    if (i5 < size2) {
                                        Object obj2 = arrayList5.get(i5);
                                        i5++;
                                        if (!hashSet.contains(Long.valueOf(((k2d) obj2).id))) {
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                        if (xa1Var2 != null && !arrayList.contains(xa1Var2)) {
                            arrayList.add(xa1Var2);
                        }
                        xa1Var2 = new xa1();
                        xa1Var2.c.clear();
                        Iterator it3 = hashSet.iterator();
                        while (it3.hasNext()) {
                            Long l3 = (Long) it3.next();
                            l3.getClass();
                            ArrayList arrayList6 = xa1Var2.b;
                            if (Collection.-EL.stream(arrayList6).noneMatch(new rf(b6, G1)) && (b2 = getMessagesController().b2(l3)) != null) {
                                arrayList6.add(b2);
                            }
                        }
                        xa1Var2.d = b8;
                        aec aecVar4 = message.action;
                        xa1Var2.e = aecVar4 != null && aecVar4.video;
                        xa1Var2.c.add(message);
                    }
                }
                i++;
                ifdVar2 = ifdVar;
                b3 = 0;
                b4 = 1;
            }
            if (xa1Var2 != null && !xa1Var2.c.isEmpty() && !arrayList.contains(xa1Var2)) {
                arrayList.add(xa1Var2);
            }
            z = true;
        } else {
            z = true;
            this.I = true;
        }
        this.y = false;
        if (!this.H) {
            resumeDelayedFragmentAnimation();
        }
        this.H = z;
        this.w.setVisibility(arrayList.isEmpty() ? 8 : 0);
        fq0 fq0Var = this.a;
        if (fq0Var != null) {
            fq0Var.d();
        }
        l8f l8fVar = this.c;
        if (l8fVar != null) {
            l8fVar.j3.O(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (!this.simpleActionBar.N()) {
            return super.onBackPressed(z);
        }
        if (!z) {
            return false;
        }
        m0(true);
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        l0(0, 50);
        mk7 messagesController = getMessagesController();
        messagesController.getClass();
        this.J = new ArrayList(messagesController.h.keySet());
        zia ziaVar = this.R;
        if (ziaVar != null) {
            ziaVar.a();
            this.R = null;
        }
        ex7 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        zia ziaVar2 = new zia(notificationCenter, this);
        ziaVar2.b(1);
        ziaVar2.b(ex7.v);
        ziaVar2.b(ex7.B2);
        ziaVar2.b(ex7.V);
        ziaVar2.b(ex7.x2);
        this.R = ziaVar2;
        Bundle bundle = this.arguments;
        if (bundle != null) {
            this.r = bundle.getBoolean("needFinishFragment", true);
            this.s = this.arguments.getBoolean("hasMainTabs", false);
        }
        this.S = this.s ? nm.M(72.0f) : 0;
        this.T = this.s ? nm.M(64.0f) : 0;
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        zia ziaVar = this.R;
        if (ziaVar != null) {
            ziaVar.a();
            this.R = null;
        }
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.V = i4;
        k0();
        j0();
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
                ulf.h(getParentActivity(), null, i);
            } else if (i == 103) {
                ulf.l(this.P, null, false, null, getParentActivity(), this, getAccountInstance());
            } else {
                l2d c2 = this.O != null ? getMessagesController().c2(this.O.id) : null;
                ulf.m(this.O, i == 102, i == 102 || (c2 != null && c2.video_calls_available), getParentActivity(), null, getAccountInstance());
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        l8f l8fVar = this.c;
        if (l8fVar != null) {
            l8fVar.j3.O(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            l8f l8fVar = this.c;
            if (l8fVar != null) {
                int childCount = l8fVar.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = this.c.getChildAt(i);
                    if (childAt instanceof wa1) {
                        ((wa1) childAt).d.x(0);
                    }
                }
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    public final void p0(ze zeVar, TLObject tLObject, HashSet hashSet, a7c a7cVar, boolean z, TLRPC.TL_error tL_error) {
        zeVar.dismiss();
        if (!(tLObject instanceof ijd)) {
            if (tL_error != null) {
                if ("GROUPCALL_INVALID".equalsIgnoreCase(tL_error.text)) {
                    showDialog(new f33(getParentActivity(), hashSet));
                    return;
                } else {
                    v41.b0(this).g0(tL_error, false);
                    return;
                }
            }
            return;
        }
        ijd ijdVar = (ijd) tLObject;
        getMessagesController().o4(ijdVar.users, false);
        getMessagesController().h4(ijdVar.chats, false);
        if (ijdVar.participants.isEmpty()) {
            showDialog(new f33(getParentActivity(), hashSet));
        } else {
            ulf.g(getParentActivity(), this.currentAccount, a7cVar, z, ijdVar.call, null);
        }
    }

    public final void q0(ze zeVar, TLObject tLObject, HashSet hashSet, a7c a7cVar, boolean z, TLRPC.TL_error tL_error) {
        zeVar.dismiss();
        if (!(tLObject instanceof ijd)) {
            if (tL_error != null) {
                if ("GROUPCALL_INVALID".equalsIgnoreCase(tL_error.text)) {
                    showDialog(new f33(getParentActivity(), hashSet));
                    return;
                } else {
                    v41.b0(this).g0(tL_error, false);
                    return;
                }
            }
            return;
        }
        ijd ijdVar = (ijd) tLObject;
        getMessagesController().o4(ijdVar.users, false);
        getMessagesController().h4(ijdVar.chats, false);
        if (ijdVar.participants.isEmpty()) {
            showDialog(new f33(getParentActivity(), hashSet));
        } else {
            ulf.g(getParentActivity(), this.currentAccount, a7cVar, z, ijdVar.call, null);
        }
    }

    public final void r0(v6f v6fVar, View view) {
        int i = v6fVar.d;
        byte b = 0;
        if (i == 2) {
            t0(true);
            o41 J = v41.b0(this).J(R.raw.contact_check, nm.X2(fj6.M0(2131749100, null)), fj6.M0(2131743300, null), 5000, true, new ga1(this, (byte) 0));
            J.j = 5000;
            J.j();
            return;
        }
        if (i == 1) {
            s0(this);
            return;
        }
        Object obj = v6fVar.H;
        boolean z = obj instanceof xa1;
        int i2 = ex7.s;
        if (!z) {
            if (view instanceof za1) {
                Bundle bundle = new Bundle();
                bundle.putLong("chat_id", ((za1) view).c.id);
                getNotificationCenter().k(i2, new Object[0]);
                presentFragment(new yv1(bundle), this.r);
                return;
            }
            return;
        }
        xa1 xa1Var = (xa1) obj;
        ArrayList arrayList = xa1Var.c;
        if (this.simpleActionBar.N()) {
            i0(arrayList, (wa1) view);
            return;
        }
        if (xa1Var.a == 0 || arrayList.isEmpty()) {
            Bundle bundle2 = new Bundle();
            bundle2.putLong("user_id", dc7.E0((TLRPC.Message) arrayList.get(0)));
            bundle2.putInt("message_id", ((TLRPC.Message) arrayList.get(0)).id);
            getNotificationCenter().k(i2, new Object[0]);
            presentFragment(new yv1(bundle2), this.r);
            return;
        }
        boolean z2 = xa1Var.e;
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = xa1Var.b;
        int size = arrayList2.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj2 = arrayList2.get(i3);
            i3++;
            hashSet.add(Long.valueOf(((k2d) obj2).id));
        }
        a7c a7cVar = new a7c();
        a7cVar.msg_id = ((TLRPC.Message) arrayList.get(0)).id;
        ze zeVar = new ze(3, null, getParentActivity());
        vae vaeVar = new vae();
        vaeVar.call = a7cVar;
        vaeVar.limit = getMessagesController().r4.O3.f();
        zeVar.setOnCancelListener(new ia1(this, getConnectionsManager().sendRequest(vaeVar, new ha1(this, zeVar, hashSet, a7cVar, z2, (byte) 0)), b));
        zeVar.r(600L);
    }

    public final void t0(boolean z) {
        if (z == getUserConfig().a0) {
            return;
        }
        t9f userConfig = getUserConfig();
        if (userConfig.a0 != z) {
            userConfig.a0 = z;
            userConfig.u(false);
        }
        this.c.j3.O(true);
        nva nvaVar = this.w;
        if (nvaVar != null) {
            nvaVar.R(4, getMessagesController().w());
        }
        ex7.f(this.currentAccount).k(ex7.X5, new Object[0]);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useFadeDrawableForActionBar() {
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0(boolean z) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        ze zeVar = alertDialog$Builder.a;
        if (z) {
            zeVar.V = fj6.M0(2131751512, null);
            zeVar.X = fj6.M0(2131751511, null);
        } else {
            zeVar.V = fj6.M0(2131751482, null);
            zeVar.X = fj6.M0(2131751422, null);
        }
        boolean[] zArr = {false};
        FrameLayout frameLayout = new FrameLayout(getParentActivity());
        oi2 oi2Var = new oi2(getParentActivity(), 1);
        oi2Var.setBackground(yle.L0(false));
        oi2Var.e(fj6.M0(2131751481, null), "", false, false, false);
        oi2Var.setPadding(fj6.a0 ? nm.M(8.0f) : 0, 0, fj6.a0 ? 0 : nm.M(8.0f), 0);
        frameLayout.addView(oi2Var, euh.d(-1, 48.0f, 51, 8.0f, 0.0f, 8.0f, 0.0f));
        oi2Var.setOnClickListener(new kf(zArr, (byte) 6));
        alertDialog$Builder.n(frameLayout);
        alertDialog$Builder.j(fj6.M0(2131751521, null), new ii((Object) this, z, (Object) zArr, (byte) 2));
        alertDialog$Builder.g(fj6.M0(2131752532, null), null);
        showDialog(zeVar);
        TextView textView = (TextView) zeVar.d(-1);
        if (textView != null) {
            ane.X(textView, yle.k7, null);
        }
    }

    public final void w0() {
        boolean z;
        boolean N = this.simpleActionBar.N();
        ArrayList arrayList = this.K;
        if (N) {
            z = true;
            if (arrayList.isEmpty()) {
                m0(true);
                return;
            }
        } else {
            gva gvaVar = this.simpleActionBar;
            if (gvaVar.e == null) {
                gvaVar.B().c(2, R.drawable.msg_delete, nm.M(54.0f), fj6.M0(2131751521, null));
            }
            this.simpleActionBar.h0();
            z = false;
        }
        this.simpleActionBar.a0(arrayList.size(), z);
    }

    @Override // xq6
    public final void y() {
        if (this.b.K0() < 15) {
            this.c.E0(0);
            return;
        }
        t37 t37Var = this.e;
        t37Var.b = 1;
        t37Var.d(0, 0, false, false);
    }

    public ab1() {
        this(null);
    }

    @Override // xq6
    public final void L() {
    }
}
