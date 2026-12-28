package org.telegram.ui;

import android.app.Activity;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.UsersSelectActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public class UsersSelectActivity extends org.telegram.ui.ActionBar.e implements uv7, View.OnClickListener {
    public int H;
    public pm I;
    public boolean J;
    public boolean K;
    public boolean L;
    public boolean M;
    public final boolean N;
    public int O;
    public final ArrayList P;
    public boolean Q;
    public boolean R;
    public xo6 S;
    public ArrayList T;
    public pj5 U;
    public int V;
    public int W;
    public he a;
    public p7f b;
    public l7 c;
    public kf9 d;
    public kp4 e;
    public gj5 f;
    public o7f h;
    public m7f n;
    public qu4 r;
    public FrameLayout.LayoutParams s;
    public boolean w;
    public int x;
    public byte y;

    public UsersSelectActivity(int i, ArrayList arrayList, boolean z) {
        super(null);
        this.S = new xo6();
        this.T = new ArrayList();
        this.N = z;
        this.O = i;
        this.P = arrayList;
        this.y = (byte) 0;
        this.K = true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(aje.N7));
        hashSet.add(Integer.valueOf(aje.Ki));
        hashSet.add(Integer.valueOf(aje.O7));
        hashSet.add(Integer.valueOf(aje.M7));
        hashSet.add(Integer.valueOf(aje.L7));
        hashSet.add(Integer.valueOf(aje.K7));
        hashSet.add(Integer.valueOf(aje.J7));
        hashSet.add(Integer.valueOf(aje.I7));
        hashSet.add(Integer.valueOf(aje.D7));
        hashSet.add(Integer.valueOf(aje.s6));
        hashSet.add(Integer.valueOf(aje.h6));
        hashSet.add(Integer.valueOf(aje.Y6));
        hashSet.add(Integer.valueOf(aje.Z6));
        hashSet.add(Integer.valueOf(aje.X6));
        hashSet.add(Integer.valueOf(aje.c6));
        hashSet.add(Integer.valueOf(aje.n8));
        hashSet.add(Integer.valueOf(aje.u8));
        hashSet.add(Integer.valueOf(aje.p8));
        hashSet.add(Integer.valueOf(aje.m8));
        hashSet.add(Integer.valueOf(aje.X5));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        int i;
        final byte b = 0;
        this.R = false;
        this.Q = false;
        this.T.clear();
        this.S.b();
        this.U = null;
        byte b2 = 3;
        if (this.y == 1) {
            Activity parentActivity = getParentActivity();
            pm pmVar = new pm(parentActivity);
            pmVar.a = true;
            pmVar.b = nm.M(8.0f);
            vo voVar = new vo(parentActivity, true, true, true);
            pmVar.c = voVar;
            int i2 = aje.u8;
            cke.U(voVar, i2, null);
            voVar.setTextSize(nm.M(18.0f));
            voVar.setGravity(3);
            voVar.setTypeface(nm.o());
            voVar.setPadding(0, nm.M(6.0f), 0, nm.M(12.0f));
            pmVar.addView(voVar);
            vo voVar2 = new vo(parentActivity, true, true, true);
            pmVar.d = voVar2;
            voVar2.setTag(Integer.valueOf(aje.v8));
            cke.U(voVar2, i2, null);
            voVar2.setTextSize(nm.M(14.0f));
            voVar2.setGravity(3);
            voVar2.setPadding(0, 0, nm.M(10.0f), 0);
            pmVar.addView(voVar2);
            voVar.getDrawable().K = true;
            voVar2.getDrawable().K = true;
            h63 h63Var = h63.f;
            voVar.b(1.0f, 150L, h63Var);
            voVar2.b(1.0f, 150L, h63Var);
            pmVar.setClipChildren(false);
            this.I = pmVar;
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            boolean z = ki6.a0;
            aVar.addView(pmVar, nqh.d(-1, -1.0f, 0, z ? 0.0f : 64.0f, 0.0f, z ? 64.0f : 0.0f, 0.0f));
            this.actionBar.setAllowOverlayTitle(false);
        }
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.actionBar.setAllowOverlayTitle(true);
        byte b3 = this.y;
        boolean z2 = this.N;
        byte b4 = 2;
        if (b3 == 0 || b3 == 2) {
            org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
            if (z2) {
                aVar2.setTitle(ki6.M0(2131750728, null));
            } else {
                aVar2.setTitle(ki6.M0(2131750652, null));
            }
        } else if (b3 == 1) {
            l0();
        }
        this.actionBar.setActionBarMenuOnItemClick(new y4f(this, b2));
        final byte b5 = 1;
        t8 t8Var = new t8(this, context, b5);
        this.fragmentView = t8Var;
        he heVar = new he(this, context, (byte) 6);
        this.a = heVar;
        heVar.setVerticalScrollBarEnabled(false);
        nm.z3(this.a, aje.v0(null, aje.X5, false));
        t8Var.addView(this.a);
        p7f p7fVar = new p7f(this, context);
        this.b = p7fVar;
        this.a.addView(p7fVar, nqh.c(-2.0f, -1));
        this.b.setOnClickListener(new View.OnClickListener(this) { // from class: l7f
            public final /* synthetic */ UsersSelectActivity b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b6 = b;
                UsersSelectActivity usersSelectActivity = this.b;
                switch (b6) {
                    case 0:
                        usersSelectActivity.c.clearFocus();
                        usersSelectActivity.c.requestFocus();
                        nm.J3(usersSelectActivity.c);
                        break;
                    default:
                        usersSelectActivity.k0();
                        break;
                }
            }
        });
        l7 l7Var = new l7((byte) 9, context, this);
        this.c = l7Var;
        l7Var.setTextSize(1, 16.0f);
        cke.A(this.c, aje.Gi, null);
        cke.X(this.c, aje.A6, null);
        cke.v(this.c, aje.Hi, null);
        this.c.setCursorWidth(1.5f);
        l7 l7Var2 = this.c;
        l7Var2.setInputType(l7Var2.getInputType() | yv7.F2);
        this.c.setSingleLine(true);
        this.c.setBackgroundDrawable(null);
        this.c.setVerticalScrollBarEnabled(false);
        this.c.setHorizontalScrollBarEnabled(false);
        this.c.setTextIsSelectable(false);
        this.c.setPadding(0, 0, 0, 0);
        this.c.setImeOptions(268435462);
        this.c.setGravity((ki6.a0 ? 5 : 3) | 16);
        this.b.addView(this.c);
        this.c.setHintText(ki6.M0(2131745330, null));
        this.c.setCustomSelectionActionModeCallback(new l78((byte) 4));
        this.c.setOnKeyListener(new cj5(this, b5));
        this.c.addTextChangedListener(new e2f(this, b4));
        kp4 kp4Var = new kp4(context, null);
        this.e = kp4Var;
        kp4Var.setViewType(10);
        kp4 kp4Var2 = this.e;
        kp4Var2.x = false;
        kp4Var2.setItemsCount(3);
        kp4 kp4Var3 = this.e;
        int i3 = aje.A8;
        int i4 = aje.c6;
        kp4Var3.e(i3, i4, i4);
        t8Var.addView(this.e);
        gj5 gj5Var = new gj5(context, this.e, 1, null, (byte) 2);
        this.f = gj5Var;
        gj5Var.e(hx2.r(this.currentAccount).y(), true);
        this.f.d.setText(ki6.M0(2131747792, null));
        t8Var.addView(this.f);
        tb6 tb6Var = new tb6(1, false);
        kf9 kf9Var = new kf9(context, null);
        this.d = kf9Var;
        kf9Var.setFastScrollEnabled(0);
        this.d.setEmptyView(this.f);
        kf9 kf9Var2 = this.d;
        o7f o7fVar = new o7f(this, context);
        this.h = o7fVar;
        kf9Var2.setAdapter(o7fVar);
        this.d.setLayoutManager(tb6Var);
        this.d.setVerticalScrollBarEnabled(false);
        this.d.setVerticalScrollbarPosition(ki6.a0 ? 1 : 2);
        this.d.i(new tj3((byte) 17));
        t8Var.addView(this.d);
        this.d.setOnItemClickListener(new k0(this, context, (byte) 25));
        this.d.setOnScrollListener(new hsa(this, (byte) 20));
        this.s = qu4.b();
        qu4 qu4Var = new qu4(this.resourceProvider, context, false);
        this.r = qu4Var;
        qu4Var.setImageResource(R.drawable.floating_check);
        t8Var.addView(this.r, this.s);
        this.r.setOnClickListener(new View.OnClickListener(this) { // from class: l7f
            public final /* synthetic */ UsersSelectActivity b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b6 = b5;
                UsersSelectActivity usersSelectActivity = this.b;
                switch (b6) {
                    case 0:
                        usersSelectActivity.c.clearFocus();
                        usersSelectActivity.c.requestFocus();
                        nm.J3(usersSelectActivity.c);
                        break;
                    default:
                        usersSelectActivity.k0();
                        break;
                }
            }
        });
        this.r.setContentDescription(ki6.M0(2131747819, null));
        int i5 = z2 ? 5 : 3;
        for (int i6 = 1; i6 <= i5; i6++) {
            String str = "non_contacts";
            if (this.y == 2) {
                if (i6 == 1) {
                    str = "existing_chats";
                    i = 1;
                } else if (i6 != 2 || this.M) {
                    if (i6 == (!this.M ? 1 : 0) + 2) {
                        str = "contacts";
                        i = 4;
                    }
                    i = 8;
                } else {
                    str = "new_chats";
                    i = 2;
                }
            } else if (z2) {
                if (i6 == 1) {
                    int i7 = gj7.A5;
                    i = 1;
                    str = "contacts";
                } else if (i6 == 2) {
                    int i8 = gj7.A5;
                    i = 2;
                } else if (i6 == 3) {
                    int i9 = gj7.A5;
                    str = "groups";
                    i = 4;
                } else if (i6 == 4) {
                    int i10 = gj7.A5;
                    str = "channels";
                    i = 8;
                } else {
                    int i11 = gj7.A5;
                    str = "bots";
                    i = 16;
                }
            } else if (i6 == 1) {
                int i12 = gj7.A5;
                str = "muted";
                i = 32;
            } else if (i6 == 2) {
                int i13 = gj7.A5;
                str = "read";
                i = 64;
            } else {
                int i14 = gj7.A5;
                str = "archived";
                i = 128;
            }
            if ((this.O & i) != 0) {
                pj5 pj5Var = new pj5(this.c.getContext(), str);
                this.b.a(pj5Var, false);
                pj5Var.setOnClickListener(this);
            }
        }
        ArrayList arrayList = this.P;
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i15 = 0; i15 < size; i15++) {
                Long l = (Long) arrayList.get(i15);
                Object b22 = l.longValue() > 0 ? getMessagesController().b2(l) : getMessagesController().O0(Long.valueOf(-l.longValue()));
                if (b22 != null) {
                    pj5 pj5Var2 = new pj5(this.c.getContext(), b22);
                    this.b.a(pj5Var2, false);
                    pj5Var2.setOnClickListener(this);
                }
            }
        }
        l0();
        return this.fragmentView;
    }

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yv7.N) {
            gj5 gj5Var = this.f;
            if (gj5Var != null) {
                gj5Var.e(false, true);
            }
            o7f o7fVar = this.h;
            if (o7fVar != null) {
                o7fVar.f();
                return;
            }
            return;
        }
        if (i != 2) {
            if (i == yv7.T) {
                removeSelfFromStack();
            }
        } else if (this.d != null) {
            int intValue = ((Integer) objArr[0]).intValue();
            int childCount = this.d.getChildCount();
            int i3 = gj7.A5;
            if ((intValue & 2) == 0 && (intValue & 1) == 0 && (intValue & 4) == 0) {
                return;
            }
            for (int i4 = 0; i4 < childCount; i4++) {
                View childAt = this.d.getChildAt(i4);
                if (childAt instanceof qj5) {
                    ((qj5) childAt).f(intValue);
                }
            }
        }
    }

    public int getContainerHeight() {
        return this.H;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new eke(this.a, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.X5));
        arrayList.add(new eke(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.f7));
        arrayList.add(new eke(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.g7));
        arrayList.add(new eke(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.h7));
        arrayList.add(new eke(this.f, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.W6));
        arrayList.add(new eke(this.f, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.b6));
        arrayList.add(new eke(this.c, TLObject.FLAG_23, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.Gi));
        arrayList.add(new eke(this.d, 4, new Class[]{qj5.class}, new String[]{"textView"}, (Drawable[]) null, (dke) null, aje.Ji));
        arrayList.add(new eke(this.d, 4, new Class[]{qj5.class}, new String[]{"checkBox"}, (Drawable[]) null, (dke) null, aje.c7));
        arrayList.add(new eke(this.d, 4, new Class[]{qj5.class}, new String[]{"checkBox"}, (Drawable[]) null, (dke) null, aje.d7));
        arrayList.add(new eke(this.d, 4, new Class[]{qj5.class}, new String[]{"checkBox"}, (Drawable[]) null, (dke) null, aje.e7));
        arrayList.add(new eke(this.b, 0, new Class[]{pj5.class}, (Paint) null, (Drawable[]) null, (dke) null, aje.Li));
        arrayList.add(new eke(this.b, 0, new Class[]{pj5.class}, (Paint) null, (Drawable[]) null, (dke) null, aje.Mi));
        return arrayList;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0045, code lost:
    
        if (r4.equals("existing_chats") != false) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x007a, code lost:
    
        if (r4.equals("new_chats") != false) goto L47;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i0() {
        long j;
        int childCount = this.d.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.d.getChildAt(i);
            if (childAt instanceof qj5) {
                qj5 qj5Var = (qj5) childAt;
                Object object = qj5Var.getObject();
                if (object instanceof String) {
                    String str = (String) object;
                    j = -9223372036854775800L;
                    switch (str.hashCode()) {
                        case -1716307998:
                            str.equals("archived");
                            j = -9223372036854775801L;
                            break;
                        case -1237460524:
                            if (str.equals("groups")) {
                                j = -9223372036854775806L;
                                break;
                            }
                            j = -9223372036854775801L;
                            break;
                        case -1197490811:
                            if (str.equals("non_contacts")) {
                                j = -9223372036854775807L;
                                break;
                            }
                            j = -9223372036854775801L;
                            break;
                        case -567451565:
                            if (str.equals("contacts")) {
                                j = Long.MIN_VALUE;
                                break;
                            }
                            j = -9223372036854775801L;
                            break;
                        case -268161860:
                            break;
                        case 3029900:
                            if (str.equals("bots")) {
                                j = -9223372036854775804L;
                                break;
                            }
                            j = -9223372036854775801L;
                            break;
                        case 3496342:
                            if (str.equals("read")) {
                                j = -9223372036854775802L;
                                break;
                            }
                            j = -9223372036854775801L;
                            break;
                        case 104264043:
                            if (str.equals("muted")) {
                                j = -9223372036854775803L;
                                break;
                            }
                            j = -9223372036854775801L;
                            break;
                        case 151051367:
                            break;
                        case 1432626128:
                            if (str.equals("channels")) {
                                j = -9223372036854775805L;
                                break;
                            }
                            j = -9223372036854775801L;
                            break;
                        default:
                            j = -9223372036854775801L;
                            break;
                    }
                } else {
                    j = object instanceof qzc ? ((qzc) object).id : object instanceof tub ? -((tub) object).id : 0L;
                }
                if (j != 0) {
                    qj5Var.c(this.S.h(j) >= 0, true);
                    qj5Var.setCheckBoxEnabled(true);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00a0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j0(Context context, View view, int i) {
        long j;
        boolean z;
        xo6 xo6Var = this.S;
        if (view instanceof qj5) {
            qj5 qj5Var = (qj5) view;
            Object object = qj5Var.getObject();
            boolean z2 = object instanceof String;
            if (z2) {
                j = -9223372036854775807L;
                int i2 = 8;
                if (this.y == 2) {
                    if (i == 1) {
                        j = -9223372036854775800L;
                        i2 = 1;
                    } else if (i == 2 && !this.M) {
                        j = -9223372036854775799L;
                        i2 = 2;
                    } else if (i == (!this.M ? 1 : 0) + 2) {
                        j = Long.MIN_VALUE;
                        i2 = 4;
                    }
                    ji2 ji2Var = qj5Var.d;
                    z = ji2Var == null ? ji2Var.a.q : qj5Var.L;
                    int i3 = this.O;
                    if (z) {
                        this.O = i3 | i2;
                    } else {
                        this.O = i3 & (~i2);
                    }
                } else {
                    if (this.N) {
                        if (i == 1) {
                            int i4 = gj7.A5;
                            i2 = 1;
                            j = Long.MIN_VALUE;
                        } else if (i == 2) {
                            int i5 = gj7.A5;
                            i2 = 2;
                        } else if (i == 3) {
                            int i6 = gj7.A5;
                            j = -9223372036854775806L;
                            i2 = 4;
                        } else if (i == 4) {
                            int i7 = gj7.A5;
                            j = -9223372036854775805L;
                        } else {
                            int i8 = gj7.A5;
                            i2 = 16;
                            j = -9223372036854775804L;
                        }
                    } else if (i == 1) {
                        int i9 = gj7.A5;
                        i2 = 32;
                        j = -9223372036854775803L;
                    } else if (i == 2) {
                        int i10 = gj7.A5;
                        i2 = 64;
                        j = -9223372036854775802L;
                    } else {
                        int i11 = gj7.A5;
                        i2 = 128;
                        j = -9223372036854775801L;
                    }
                    ji2 ji2Var2 = qj5Var.d;
                    if (ji2Var2 == null) {
                    }
                    int i32 = this.O;
                    if (z) {
                    }
                }
            } else if (object instanceof qzc) {
                j = ((qzc) object).id;
            } else {
                if (!(object instanceof tub)) {
                    return;
                }
                tub tubVar = (tub) object;
                j = -tubVar.id;
                if (this.y == 1 && !pe2.y(13, tubVar)) {
                    emb.w(null, 2131747933, u41.b0(this), null);
                    return;
                }
            }
            boolean z3 = xo6Var.h(j) >= 0;
            if (z3) {
                this.b.b((pj5) xo6Var.f(j));
            } else if ((!z2 && !getUserConfig().p() && this.x >= gj7.w1(this.currentAccount).r4.r1.f()) || this.x >= gj7.w1(this.currentAccount).r4.s1.f()) {
                gb6 gb6Var = new gb6(4, this.currentAccount, null, context, this);
                gb6Var.q2 = this.x;
                showDialog(gb6Var);
                return;
            } else {
                if (object instanceof qzc) {
                    gj7.w1(this.currentAccount).p4((qzc) object, !this.R, false);
                } else if (object instanceof tub) {
                    gj7.w1(this.currentAccount).h4((tub) object, !this.R);
                }
                pj5 pj5Var = new pj5(this.c.getContext(), object);
                this.b.a(pj5Var, true);
                pj5Var.setOnClickListener(this);
            }
            l0();
            if (this.R || this.Q) {
                nm.J3(this.c);
            } else {
                qj5Var.c(!z3, true);
            }
            if (this.c.length() > 0) {
                this.c.setText((CharSequence) null);
            }
        }
    }

    public final void k0() {
        xo6 xo6Var = this.S;
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < xo6Var.m(); i++) {
            if (xo6Var.j(i) > -9223372036854775799L) {
                arrayList.add(Long.valueOf(xo6Var.j(i)));
            }
        }
        m7f m7fVar = this.n;
        if (m7fVar != null) {
            m7fVar.a(this.O, arrayList);
        }
        finishFragment();
    }

    public final void l0() {
        byte b = this.y;
        if (b == 0) {
            int f = (getUserConfig().p() ? getMessagesController().r4.s1 : getMessagesController().r4.r1).f();
            int i = this.x;
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (i == 0) {
                aVar.setSubtitle(ki6.a0("MembersCountZero", null, 2131748258, ki6.G(f, "Chats", new Object[0])));
                return;
            } else {
                aVar.setSubtitle(String.format(ki6.J0(i, "MembersCountSelected"), Integer.valueOf(this.x), Integer.valueOf(f)));
                return;
            }
        }
        if (b == 1) {
            this.actionBar.setTitle("");
            this.actionBar.setSubtitle("");
            int i2 = this.x;
            pm pmVar = this.I;
            if (i2 == 0) {
                pmVar.getTitle().c(ki6.M0(2131745224, null), true, true);
                int i3 = this.W;
                pm pmVar2 = this.I;
                if (i3 > 0) {
                    pmVar2.getSubtitleTextView().c(ki6.M0(2131745223, null), true, true);
                    return;
                } else {
                    pmVar2.getSubtitleTextView().c(ki6.M0(2131745221, null), true, true);
                    return;
                }
            }
            vo title = pmVar.getTitle();
            int i4 = this.x;
            title.setText(ki6.G(i4, "Chats", Integer.valueOf(i4)));
            int i5 = this.W;
            pm pmVar3 = this.I;
            if (i5 > 0) {
                pmVar3.getSubtitleTextView().setText(ki6.M0(2131745222, null));
            } else {
                pmVar3.getSubtitleTextView().setText(ki6.M0(2131745220, null));
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        pj5 pj5Var = (pj5) view;
        if (!pj5Var.H) {
            pj5 pj5Var2 = this.U;
            if (pj5Var2 != null) {
                pj5Var2.a();
            }
            this.U = pj5Var;
            pj5Var.b();
            return;
        }
        this.U = null;
        this.b.b(pj5Var);
        if (this.y == 2) {
            if (pj5Var.getUid() == -9223372036854775800L) {
                this.O &= -2;
            } else if (pj5Var.getUid() == -9223372036854775799L) {
                this.O &= -3;
            } else if (pj5Var.getUid() == Long.MIN_VALUE) {
                this.O &= -5;
            } else if (pj5Var.getUid() == -9223372036854775807L) {
                this.O &= -9;
            }
        } else if (pj5Var.getUid() == Long.MIN_VALUE) {
            int i = this.O;
            int i2 = gj7.A5;
            this.O = i & (-2);
        } else if (pj5Var.getUid() == -9223372036854775807L) {
            int i3 = this.O;
            int i4 = gj7.A5;
            this.O = i3 & (-3);
        } else if (pj5Var.getUid() == -9223372036854775806L) {
            int i5 = this.O;
            int i6 = gj7.A5;
            this.O = i5 & (-5);
        } else if (pj5Var.getUid() == -9223372036854775805L) {
            int i7 = this.O;
            int i8 = gj7.A5;
            this.O = i7 & (-9);
        } else if (pj5Var.getUid() == -9223372036854775804L) {
            int i9 = this.O;
            int i10 = gj7.A5;
            this.O = i9 & (-17);
        } else if (pj5Var.getUid() == -9223372036854775803L) {
            int i11 = this.O;
            int i12 = gj7.A5;
            this.O = i11 & (-33);
        } else if (pj5Var.getUid() == -9223372036854775802L) {
            int i13 = this.O;
            int i14 = gj7.A5;
            this.O = i13 & (-65);
        } else if (pj5Var.getUid() == -9223372036854775801L) {
            int i15 = this.O;
            int i16 = gj7.A5;
            this.O = i15 & (-129);
        }
        l0();
        i0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        yv7.f(this.currentAccount).b(this, yv7.N);
        yv7.f(this.currentAccount).b(this, 2);
        yv7.f(this.currentAccount).b(this, yv7.T);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        yv7.f(this.currentAccount).n(this, yv7.N);
        yv7.f(this.currentAccount).n(this, 2);
        yv7.f(this.currentAccount).n(this, yv7.T);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        l7 l7Var = this.c;
        if (l7Var != null) {
            l7Var.requestFocus();
        }
        nm.a3(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            l7 l7Var = this.c;
            if (l7Var != null) {
                cke.l(l7Var, 34, aje.Gi, null);
                cke.v(this.c, aje.Hi, null);
            }
            kf9 kf9Var = this.d;
            if (kf9Var != null) {
                kf9Var.F1();
            }
            he heVar = this.a;
            if (heVar != null) {
                nm.z3(heVar, aje.v0(null, aje.X5, false));
            }
            if (this.b != null) {
                for (int i = 0; i < this.b.getChildCount(); i++) {
                    View childAt = this.b.getChildAt(i);
                    if (childAt instanceof pj5) {
                        childAt.invalidate();
                    }
                }
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    public void setContainerHeight(int i) {
        this.H = i;
        p7f p7fVar = this.b;
        if (p7fVar != null) {
            p7fVar.requestLayout();
        }
    }
}
