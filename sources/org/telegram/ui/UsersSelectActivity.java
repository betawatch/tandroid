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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.UsersSelectActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public class UsersSelectActivity extends org.telegram.ui.ActionBar.e implements m28, View.OnClickListener {
    public int H;
    public cn I;
    public boolean J;
    public boolean K;
    public boolean L;
    public boolean M;
    public final boolean N;
    public int O;
    public final ArrayList P;
    public boolean Q;
    public boolean R;
    public dv6 S;
    public ArrayList T;
    public ap5 U;
    public int V;
    public int W;
    public le a;
    public qfe b;
    public n7 c;
    public pn9 d;
    public ht4 e;
    public qo5 f;
    public pfe h;
    public nfe n;
    public py4 r;
    public FrameLayout.LayoutParams s;
    public boolean w;
    public int x;
    public byte y;

    public UsersSelectActivity(int i, ArrayList arrayList, boolean z) {
        super(null);
        this.S = new dv6();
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
        hashSet.add(Integer.valueOf(fqd.N7));
        hashSet.add(Integer.valueOf(fqd.Ki));
        hashSet.add(Integer.valueOf(fqd.O7));
        hashSet.add(Integer.valueOf(fqd.M7));
        hashSet.add(Integer.valueOf(fqd.L7));
        hashSet.add(Integer.valueOf(fqd.K7));
        hashSet.add(Integer.valueOf(fqd.J7));
        hashSet.add(Integer.valueOf(fqd.I7));
        hashSet.add(Integer.valueOf(fqd.D7));
        hashSet.add(Integer.valueOf(fqd.s6));
        hashSet.add(Integer.valueOf(fqd.h6));
        hashSet.add(Integer.valueOf(fqd.Y6));
        hashSet.add(Integer.valueOf(fqd.Z6));
        hashSet.add(Integer.valueOf(fqd.X6));
        hashSet.add(Integer.valueOf(fqd.c6));
        hashSet.add(Integer.valueOf(fqd.n8));
        hashSet.add(Integer.valueOf(fqd.u8));
        hashSet.add(Integer.valueOf(fqd.p8));
        hashSet.add(Integer.valueOf(fqd.m8));
        hashSet.add(Integer.valueOf(fqd.X5));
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
        if (this.y == 1) {
            Activity parentActivity = getParentActivity();
            cn cnVar = new cn(parentActivity);
            cnVar.a = true;
            cnVar.b = an.M(8.0f);
            ip ipVar = new ip(parentActivity, true, true, true);
            cnVar.c = ipVar;
            int i2 = fqd.u8;
            hrd.U(ipVar, i2, null);
            ipVar.setTextSize(an.M(18.0f));
            ipVar.setGravity(3);
            ipVar.setTypeface(an.o());
            ipVar.setPadding(0, an.M(6.0f), 0, an.M(12.0f));
            cnVar.addView(ipVar);
            ip ipVar2 = new ip(parentActivity, true, true, true);
            cnVar.d = ipVar2;
            ipVar2.setTag(Integer.valueOf(fqd.v8));
            hrd.U(ipVar2, i2, null);
            ipVar2.setTextSize(an.M(14.0f));
            ipVar2.setGravity(3);
            ipVar2.setPadding(0, 0, an.M(10.0f), 0);
            cnVar.addView(ipVar2);
            ipVar.getDrawable().K = true;
            ipVar2.getDrawable().K = true;
            c93 c93Var = c93.f;
            ipVar.b(1.0f, 150L, c93Var);
            ipVar2.b(1.0f, 150L, c93Var);
            cnVar.setClipChildren(false);
            this.I = cnVar;
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            boolean z = oo6.a0;
            aVar.addView(cnVar, hyg.d(-1, -1.0f, 0, z ? 0.0f : 64.0f, 0.0f, z ? 64.0f : 0.0f, 0.0f));
            this.actionBar.setAllowOverlayTitle(false);
        }
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.actionBar.setAllowOverlayTitle(true);
        byte b2 = this.y;
        boolean z2 = this.N;
        if (b2 == 0 || b2 == 2) {
            org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
            if (z2) {
                aVar2.setTitle(oo6.M0(2131750728, null));
            } else {
                aVar2.setTitle(oo6.M0(2131750652, null));
            }
        } else if (b2 == 1) {
            l0();
        }
        this.actionBar.setActionBarMenuOnItemClick(new t39(this, (byte) 28));
        final byte b3 = 1;
        v8 v8Var = new v8(this, context, b3);
        this.fragmentView = v8Var;
        le leVar = new le(this, context, (byte) 6);
        this.a = leVar;
        leVar.setVerticalScrollBarEnabled(false);
        an.z3(this.a, fqd.v0(null, fqd.X5, false));
        v8Var.addView(this.a);
        qfe qfeVar = new qfe(this, context);
        this.b = qfeVar;
        this.a.addView(qfeVar, hyg.c(-2.0f, -1));
        this.b.setOnClickListener(new View.OnClickListener(this) { // from class: mfe
            public final /* synthetic */ UsersSelectActivity b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b;
                UsersSelectActivity usersSelectActivity = this.b;
                switch (b4) {
                    case 0:
                        usersSelectActivity.c.clearFocus();
                        usersSelectActivity.c.requestFocus();
                        an.J3(usersSelectActivity.c);
                        break;
                    default:
                        usersSelectActivity.k0();
                        break;
                }
            }
        });
        n7 n7Var = new n7((byte) 9, context, this);
        this.c = n7Var;
        n7Var.setTextSize(1, 16.0f);
        hrd.A(this.c, fqd.Gi, null);
        hrd.X(this.c, fqd.A6, null);
        hrd.v(this.c, fqd.Hi, null);
        this.c.setCursorWidth(1.5f);
        n7 n7Var2 = this.c;
        n7Var2.setInputType(n7Var2.getInputType() | q28.F2);
        this.c.setSingleLine(true);
        this.c.setBackgroundDrawable(null);
        this.c.setVerticalScrollBarEnabled(false);
        this.c.setHorizontalScrollBarEnabled(false);
        this.c.setTextIsSelectable(false);
        this.c.setPadding(0, 0, 0, 0);
        this.c.setImeOptions(268435462);
        byte b4 = 16;
        this.c.setGravity((oo6.a0 ? 5 : 3) | 16);
        this.b.addView(this.c);
        this.c.setHintText(oo6.M0(2131745330, null));
        this.c.setCustomSelectionActionModeCallback(new ge8((byte) 4));
        this.c.setOnKeyListener(new lo5(this, b3));
        this.c.addTextChangedListener(new gs6(this, (byte) 27));
        ht4 ht4Var = new ht4(context, null);
        this.e = ht4Var;
        ht4Var.setViewType(10);
        ht4 ht4Var2 = this.e;
        ht4Var2.x = false;
        ht4Var2.setItemsCount(3);
        ht4 ht4Var3 = this.e;
        int i3 = fqd.A8;
        int i4 = fqd.c6;
        ht4Var3.e(i3, i4, i4);
        v8Var.addView(this.e);
        qo5 qo5Var = new qo5(context, this.e, 1, null, (byte) 2);
        this.f = qo5Var;
        qo5Var.e(a03.r(this.currentAccount).y(), true);
        this.f.d.setText(oo6.M0(2131747792, null));
        v8Var.addView(this.f);
        vh6 vh6Var = new vh6(1, false);
        pn9 pn9Var = new pn9(context, null);
        this.d = pn9Var;
        pn9Var.setFastScrollEnabled(0);
        this.d.setEmptyView(this.f);
        pn9 pn9Var2 = this.d;
        pfe pfeVar = new pfe(this, context);
        this.h = pfeVar;
        pn9Var2.setAdapter(pfeVar);
        this.d.setLayoutManager(vh6Var);
        this.d.setVerticalScrollBarEnabled(false);
        this.d.setVerticalScrollbarPosition(oo6.a0 ? 1 : 2);
        this.d.i(new qm3(b4));
        v8Var.addView(this.d);
        this.d.setOnItemClickListener(new k0(this, context, (byte) 25));
        this.d.setOnScrollListener(new obb(this, (byte) 14));
        this.s = py4.b();
        py4 py4Var = new py4(this.resourceProvider, context, false);
        this.r = py4Var;
        py4Var.setImageResource(R.drawable.floating_check);
        v8Var.addView(this.r, this.s);
        this.r.setOnClickListener(new View.OnClickListener(this) { // from class: mfe
            public final /* synthetic */ UsersSelectActivity b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b42 = b3;
                UsersSelectActivity usersSelectActivity = this.b;
                switch (b42) {
                    case 0:
                        usersSelectActivity.c.clearFocus();
                        usersSelectActivity.c.requestFocus();
                        an.J3(usersSelectActivity.c);
                        break;
                    default:
                        usersSelectActivity.k0();
                        break;
                }
            }
        });
        this.r.setContentDescription(oo6.M0(2131747819, null));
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
                    int i7 = wp7.A5;
                    i = 1;
                    str = "contacts";
                } else if (i6 == 2) {
                    int i8 = wp7.A5;
                    i = 2;
                } else if (i6 == 3) {
                    int i9 = wp7.A5;
                    str = "groups";
                    i = 4;
                } else if (i6 == 4) {
                    int i10 = wp7.A5;
                    str = "channels";
                    i = 8;
                } else {
                    int i11 = wp7.A5;
                    str = "bots";
                    i = 16;
                }
            } else if (i6 == 1) {
                int i12 = wp7.A5;
                str = "muted";
                i = 32;
            } else if (i6 == 2) {
                int i13 = wp7.A5;
                str = "read";
                i = 64;
            } else {
                int i14 = wp7.A5;
                str = "archived";
                i = 128;
            }
            if ((this.O & i) != 0) {
                ap5 ap5Var = new ap5(this.c.getContext(), str);
                this.b.a(ap5Var, false);
                ap5Var.setOnClickListener(this);
            }
        }
        ArrayList arrayList = this.P;
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i15 = 0; i15 < size; i15++) {
                Long l = (Long) arrayList.get(i15);
                Object b22 = l.longValue() > 0 ? getMessagesController().b2(l) : getMessagesController().O0(Long.valueOf(-l.longValue()));
                if (b22 != null) {
                    ap5 ap5Var2 = new ap5(this.c.getContext(), b22);
                    this.b.a(ap5Var2, false);
                    ap5Var2.setOnClickListener(this);
                }
            }
        }
        l0();
        return this.fragmentView;
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == q28.N) {
            qo5 qo5Var = this.f;
            if (qo5Var != null) {
                qo5Var.e(false, true);
            }
            pfe pfeVar = this.h;
            if (pfeVar != null) {
                pfeVar.f();
                return;
            }
            return;
        }
        if (i != 2) {
            if (i == q28.T) {
                removeSelfFromStack();
            }
        } else if (this.d != null) {
            int intValue = ((Integer) objArr[0]).intValue();
            int childCount = this.d.getChildCount();
            int i3 = wp7.A5;
            if ((intValue & 2) == 0 && (intValue & 1) == 0 && (intValue & 4) == 0) {
                return;
            }
            for (int i4 = 0; i4 < childCount; i4++) {
                View childAt = this.d.getChildAt(i4);
                if (childAt instanceof bp5) {
                    ((bp5) childAt).f(intValue);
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
        arrayList.add(new jrd(this.a, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.X5));
        arrayList.add(new jrd(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.f7));
        arrayList.add(new jrd(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.g7));
        arrayList.add(new jrd(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.h7));
        arrayList.add(new jrd(this.f, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.W6));
        arrayList.add(new jrd(this.f, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.b6));
        arrayList.add(new jrd(this.c, TLObject.FLAG_23, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.Gi));
        arrayList.add(new jrd(this.d, 4, new Class[]{bp5.class}, new String[]{"textView"}, (Drawable[]) null, (ird) null, fqd.Ji));
        arrayList.add(new jrd(this.d, 4, new Class[]{bp5.class}, new String[]{"checkBox"}, (Drawable[]) null, (ird) null, fqd.c7));
        arrayList.add(new jrd(this.d, 4, new Class[]{bp5.class}, new String[]{"checkBox"}, (Drawable[]) null, (ird) null, fqd.d7));
        arrayList.add(new jrd(this.d, 4, new Class[]{bp5.class}, new String[]{"checkBox"}, (Drawable[]) null, (ird) null, fqd.e7));
        arrayList.add(new jrd(this.b, 0, new Class[]{ap5.class}, (Paint) null, (Drawable[]) null, (ird) null, fqd.Li));
        arrayList.add(new jrd(this.b, 0, new Class[]{ap5.class}, (Paint) null, (Drawable[]) null, (ird) null, fqd.Mi));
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
            if (childAt instanceof bp5) {
                bp5 bp5Var = (bp5) childAt;
                Object object = bp5Var.getObject();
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
                    j = object instanceof TLRPC.User ? ((TLRPC.User) object).id : object instanceof TLRPC.Chat ? -((TLRPC.Chat) object).id : 0L;
                }
                if (j != 0) {
                    bp5Var.c(this.S.h(j) >= 0, true);
                    bp5Var.setCheckBoxEnabled(true);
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
        dv6 dv6Var = this.S;
        if (view instanceof bp5) {
            bp5 bp5Var = (bp5) view;
            Object object = bp5Var.getObject();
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
                    vk2 vk2Var = bp5Var.d;
                    z = vk2Var == null ? vk2Var.a.q : bp5Var.L;
                    int i3 = this.O;
                    if (z) {
                        this.O = i3 | i2;
                    } else {
                        this.O = i3 & (~i2);
                    }
                } else {
                    if (this.N) {
                        if (i == 1) {
                            int i4 = wp7.A5;
                            i2 = 1;
                            j = Long.MIN_VALUE;
                        } else if (i == 2) {
                            int i5 = wp7.A5;
                            i2 = 2;
                        } else if (i == 3) {
                            int i6 = wp7.A5;
                            j = -9223372036854775806L;
                            i2 = 4;
                        } else if (i == 4) {
                            int i7 = wp7.A5;
                            j = -9223372036854775805L;
                        } else {
                            int i8 = wp7.A5;
                            i2 = 16;
                            j = -9223372036854775804L;
                        }
                    } else if (i == 1) {
                        int i9 = wp7.A5;
                        i2 = 32;
                        j = -9223372036854775803L;
                    } else if (i == 2) {
                        int i10 = wp7.A5;
                        i2 = 64;
                        j = -9223372036854775802L;
                    } else {
                        int i11 = wp7.A5;
                        i2 = 128;
                        j = -9223372036854775801L;
                    }
                    vk2 vk2Var2 = bp5Var.d;
                    if (vk2Var2 == null) {
                    }
                    int i32 = this.O;
                    if (z) {
                    }
                }
            } else if (object instanceof TLRPC.User) {
                j = ((TLRPC.User) object).id;
            } else {
                if (!(object instanceof TLRPC.Chat)) {
                    return;
                }
                TLRPC.Chat chat = (TLRPC.Chat) object;
                j = -chat.id;
                if (this.y == 1 && !xg2.y(13, chat)) {
                    uwb.v(null, 2131747933, w51.b0(this), null);
                    return;
                }
            }
            boolean z3 = dv6Var.h(j) >= 0;
            if (z3) {
                this.b.b((ap5) dv6Var.f(j));
            } else if ((!z2 && !getUserConfig().p() && this.x >= wp7.w1(this.currentAccount).r4.r1.f()) || this.x >= wp7.w1(this.currentAccount).r4.s1.f()) {
                ih6 ih6Var = new ih6(4, this.currentAccount, null, context, this);
                ih6Var.q2 = this.x;
                showDialog(ih6Var);
                return;
            } else {
                if (object instanceof TLRPC.User) {
                    wp7.w1(this.currentAccount).p4((TLRPC.User) object, !this.R, false);
                } else if (object instanceof TLRPC.Chat) {
                    wp7.w1(this.currentAccount).h4((TLRPC.Chat) object, !this.R);
                }
                ap5 ap5Var = new ap5(this.c.getContext(), object);
                this.b.a(ap5Var, true);
                ap5Var.setOnClickListener(this);
            }
            l0();
            if (this.R || this.Q) {
                an.J3(this.c);
            } else {
                bp5Var.c(!z3, true);
            }
            if (this.c.length() > 0) {
                this.c.setText((CharSequence) null);
            }
        }
    }

    public final void k0() {
        dv6 dv6Var = this.S;
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < dv6Var.m(); i++) {
            if (dv6Var.j(i) > -9223372036854775799L) {
                arrayList.add(Long.valueOf(dv6Var.j(i)));
            }
        }
        nfe nfeVar = this.n;
        if (nfeVar != null) {
            nfeVar.c(this.O, arrayList);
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
                aVar.setSubtitle(oo6.a0("MembersCountZero", null, 2131748258, oo6.G(f, "Chats", new Object[0])));
                return;
            } else {
                aVar.setSubtitle(String.format(oo6.J0(i, "MembersCountSelected"), Integer.valueOf(this.x), Integer.valueOf(f)));
                return;
            }
        }
        if (b == 1) {
            this.actionBar.setTitle("");
            this.actionBar.setSubtitle("");
            int i2 = this.x;
            cn cnVar = this.I;
            if (i2 == 0) {
                cnVar.getTitle().c(oo6.M0(2131745224, null), true, true);
                int i3 = this.W;
                cn cnVar2 = this.I;
                if (i3 > 0) {
                    cnVar2.getSubtitleTextView().c(oo6.M0(2131745223, null), true, true);
                    return;
                } else {
                    cnVar2.getSubtitleTextView().c(oo6.M0(2131745221, null), true, true);
                    return;
                }
            }
            ip title = cnVar.getTitle();
            int i4 = this.x;
            title.setText(oo6.G(i4, "Chats", Integer.valueOf(i4)));
            int i5 = this.W;
            cn cnVar3 = this.I;
            if (i5 > 0) {
                cnVar3.getSubtitleTextView().setText(oo6.M0(2131745222, null));
            } else {
                cnVar3.getSubtitleTextView().setText(oo6.M0(2131745220, null));
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ap5 ap5Var = (ap5) view;
        if (!ap5Var.H) {
            ap5 ap5Var2 = this.U;
            if (ap5Var2 != null) {
                ap5Var2.a();
            }
            this.U = ap5Var;
            ap5Var.b();
            return;
        }
        this.U = null;
        this.b.b(ap5Var);
        if (this.y == 2) {
            if (ap5Var.getUid() == -9223372036854775800L) {
                this.O &= -2;
            } else if (ap5Var.getUid() == -9223372036854775799L) {
                this.O &= -3;
            } else if (ap5Var.getUid() == Long.MIN_VALUE) {
                this.O &= -5;
            } else if (ap5Var.getUid() == -9223372036854775807L) {
                this.O &= -9;
            }
        } else if (ap5Var.getUid() == Long.MIN_VALUE) {
            int i = this.O;
            int i2 = wp7.A5;
            this.O = i & (-2);
        } else if (ap5Var.getUid() == -9223372036854775807L) {
            int i3 = this.O;
            int i4 = wp7.A5;
            this.O = i3 & (-3);
        } else if (ap5Var.getUid() == -9223372036854775806L) {
            int i5 = this.O;
            int i6 = wp7.A5;
            this.O = i5 & (-5);
        } else if (ap5Var.getUid() == -9223372036854775805L) {
            int i7 = this.O;
            int i8 = wp7.A5;
            this.O = i7 & (-9);
        } else if (ap5Var.getUid() == -9223372036854775804L) {
            int i9 = this.O;
            int i10 = wp7.A5;
            this.O = i9 & (-17);
        } else if (ap5Var.getUid() == -9223372036854775803L) {
            int i11 = this.O;
            int i12 = wp7.A5;
            this.O = i11 & (-33);
        } else if (ap5Var.getUid() == -9223372036854775802L) {
            int i13 = this.O;
            int i14 = wp7.A5;
            this.O = i13 & (-65);
        } else if (ap5Var.getUid() == -9223372036854775801L) {
            int i15 = this.O;
            int i16 = wp7.A5;
            this.O = i15 & (-129);
        }
        l0();
        i0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        q28.f(this.currentAccount).b(this, q28.N);
        q28.f(this.currentAccount).b(this, 2);
        q28.f(this.currentAccount).b(this, q28.T);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        q28.f(this.currentAccount).n(this, q28.N);
        q28.f(this.currentAccount).n(this, 2);
        q28.f(this.currentAccount).n(this, q28.T);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        n7 n7Var = this.c;
        if (n7Var != null) {
            n7Var.requestFocus();
        }
        an.a3(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            n7 n7Var = this.c;
            if (n7Var != null) {
                hrd.l(n7Var, 34, fqd.Gi, null);
                hrd.v(this.c, fqd.Hi, null);
            }
            pn9 pn9Var = this.d;
            if (pn9Var != null) {
                pn9Var.F1();
            }
            le leVar = this.a;
            if (leVar != null) {
                an.z3(leVar, fqd.v0(null, fqd.X5, false));
            }
            if (this.b != null) {
                for (int i = 0; i < this.b.getChildCount(); i++) {
                    View childAt = this.b.getChildAt(i);
                    if (childAt instanceof ap5) {
                        childAt.invalidate();
                    }
                }
            }
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    public void setContainerHeight(int i) {
        this.H = i;
        qfe qfeVar = this.b;
        if (qfeVar != null) {
            qfeVar.requestLayout();
        }
    }
}
