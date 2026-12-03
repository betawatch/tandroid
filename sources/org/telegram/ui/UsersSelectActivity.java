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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public class UsersSelectActivity extends org.telegram.ui.ActionBar.e implements as7, View.OnClickListener {
    public int E;
    public ql F;
    public boolean G;
    public boolean H;
    public boolean I;
    public boolean J;
    public final boolean K;
    public int L;
    public final ArrayList M;
    public boolean N;
    public boolean O;
    public am6 P;
    public ArrayList Q;
    public ug5 R;
    public int S;
    public int T;
    public fd a;
    public dic b;
    public l7 c;
    public mc9 d;
    public ln4 e;
    public jg5 f;
    public cic h;
    public aic n;
    public rs4 r;
    public FrameLayout.LayoutParams s;
    public boolean w;
    public int x;
    public byte y;

    public UsersSelectActivity(int i, ArrayList arrayList, boolean z) {
        super(null);
        this.P = new am6();
        this.Q = new ArrayList();
        this.K = z;
        this.L = i;
        this.M = arrayList;
        this.y = (byte) 0;
        this.H = true;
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
    public final void a0() {
        long j;
        int childCount = this.d.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.d.getChildAt(i);
            if (childAt instanceof vg5) {
                vg5 vg5Var = (vg5) childAt;
                Object object = vg5Var.getObject();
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
                    vg5Var.c(this.P.h(j) >= 0, true);
                    vg5Var.setCheckBoxEnabled(true);
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(xtb.T7));
        hashSet.add(Integer.valueOf(xtb.Si));
        hashSet.add(Integer.valueOf(xtb.U7));
        hashSet.add(Integer.valueOf(xtb.S7));
        hashSet.add(Integer.valueOf(xtb.R7));
        hashSet.add(Integer.valueOf(xtb.Q7));
        hashSet.add(Integer.valueOf(xtb.P7));
        hashSet.add(Integer.valueOf(xtb.O7));
        hashSet.add(Integer.valueOf(xtb.J7));
        hashSet.add(Integer.valueOf(xtb.y6));
        hashSet.add(Integer.valueOf(xtb.n6));
        hashSet.add(Integer.valueOf(xtb.e7));
        hashSet.add(Integer.valueOf(xtb.f7));
        hashSet.add(Integer.valueOf(xtb.d7));
        hashSet.add(Integer.valueOf(xtb.i6));
        hashSet.add(Integer.valueOf(xtb.t8));
        hashSet.add(Integer.valueOf(xtb.A8));
        hashSet.add(Integer.valueOf(xtb.v8));
        hashSet.add(Integer.valueOf(xtb.s8));
        hashSet.add(Integer.valueOf(xtb.d6));
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00a0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b0(Context context, View view, int i) {
        long j;
        boolean z;
        am6 am6Var = this.P;
        if (view instanceof vg5) {
            vg5 vg5Var = (vg5) view;
            Object object = vg5Var.getObject();
            boolean z2 = object instanceof String;
            if (z2) {
                j = -9223372036854775807L;
                int i2 = 8;
                if (this.y == 2) {
                    if (i == 1) {
                        j = -9223372036854775800L;
                        i2 = 1;
                    } else if (i == 2 && !this.J) {
                        j = -9223372036854775799L;
                        i2 = 2;
                    } else if (i == (!this.J ? 1 : 0) + 2) {
                        j = Long.MIN_VALUE;
                        i2 = 4;
                    }
                    di2 di2Var = vg5Var.d;
                    z = di2Var == null ? di2Var.a.q : vg5Var.I;
                    int i3 = this.L;
                    if (z) {
                        this.L = i3 | i2;
                    } else {
                        this.L = i3 & (~i2);
                    }
                } else {
                    if (this.K) {
                        if (i == 1) {
                            int i4 = zg7.s5;
                            i2 = 1;
                            j = Long.MIN_VALUE;
                        } else if (i == 2) {
                            int i5 = zg7.s5;
                            i2 = 2;
                        } else if (i == 3) {
                            int i6 = zg7.s5;
                            j = -9223372036854775806L;
                            i2 = 4;
                        } else if (i == 4) {
                            int i7 = zg7.s5;
                            j = -9223372036854775805L;
                        } else {
                            int i8 = zg7.s5;
                            i2 = 16;
                            j = -9223372036854775804L;
                        }
                    } else if (i == 1) {
                        int i9 = zg7.s5;
                        i2 = 32;
                        j = -9223372036854775803L;
                    } else if (i == 2) {
                        int i10 = zg7.s5;
                        i2 = 64;
                        j = -9223372036854775802L;
                    } else {
                        int i11 = zg7.s5;
                        i2 = 128;
                        j = -9223372036854775801L;
                    }
                    di2 di2Var2 = vg5Var.d;
                    if (di2Var2 == null) {
                    }
                    int i32 = this.L;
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
                if (this.y == 1 && !ne2.y(13, chat)) {
                    utb.x(null, 2131748042, b41.b0(this), null);
                    return;
                }
            }
            boolean z3 = am6Var.h(j) >= 0;
            if (z3) {
                this.b.b((ug5) am6Var.f(j));
            } else if ((!z2 && !getUserConfig().p() && this.x >= zg7.s1(this.currentAccount).l4.k1.f()) || this.x >= zg7.s1(this.currentAccount).l4.l1.f()) {
                j86 j86Var = new j86(4, this.currentAccount, null, context, this);
                j86Var.n2 = this.x;
                showDialog(j86Var);
                return;
            } else {
                if (object instanceof TLRPC.User) {
                    zg7.s1(this.currentAccount).h4((TLRPC.User) object, !this.O, false);
                } else if (object instanceof TLRPC.Chat) {
                    zg7.s1(this.currentAccount).Z3((TLRPC.Chat) object, !this.O);
                }
                ug5 ug5Var = new ug5(this.c.getContext(), object);
                this.b.a(ug5Var, true);
                ug5Var.setOnClickListener(this);
            }
            d0();
            if (this.O || this.N) {
                ol.F3(this.c);
            } else {
                vg5Var.c(!z3, true);
            }
            if (this.c.length() > 0) {
                this.c.setText((CharSequence) null);
            }
        }
    }

    public final void c0() {
        am6 am6Var = this.P;
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < am6Var.m(); i++) {
            if (am6Var.j(i) > -9223372036854775799L) {
                arrayList.add(Long.valueOf(am6Var.j(i)));
            }
        }
        aic aicVar = this.n;
        if (aicVar != null) {
            aicVar.a(this.L, arrayList);
        }
        finishFragment();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        int i;
        final byte b = 0;
        this.O = false;
        this.N = false;
        this.Q.clear();
        this.P.b();
        stb stbVar = null;
        this.R = null;
        if (this.y == 1) {
            Activity parentActivity = getParentActivity();
            ql qlVar = new ql(parentActivity);
            qlVar.a = true;
            qlVar.b = ol.M(8.0f);
            un unVar = new un(parentActivity, true, true, true);
            qlVar.c = unVar;
            int i2 = xtb.A8;
            vub.U(unVar, i2, null);
            unVar.setTextSize(ol.M(18.0f));
            unVar.setGravity(3);
            unVar.setTypeface(ol.o());
            unVar.setPadding(0, ol.M(6.0f), 0, ol.M(12.0f));
            qlVar.addView(unVar);
            un unVar2 = new un(parentActivity, true, true, true);
            qlVar.d = unVar2;
            unVar2.setTag(Integer.valueOf(xtb.B8));
            vub.U(unVar2, i2, null);
            unVar2.setTextSize(ol.M(14.0f));
            unVar2.setGravity(3);
            unVar2.setPadding(0, 0, ol.M(10.0f), 0);
            qlVar.addView(unVar2);
            unVar.getDrawable().K = true;
            unVar2.getDrawable().K = true;
            j63 j63Var = j63.f;
            unVar.b(1.0f, 150L, j63Var);
            unVar2.b(1.0f, 150L, j63Var);
            qlVar.setClipChildren(false);
            this.F = qlVar;
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            boolean z = pf6.a0;
            aVar.addView(qlVar, tye.d(-1, -1.0f, 0, z ? 0.0f : 64.0f, 0.0f, z ? 64.0f : 0.0f, 0.0f));
            this.actionBar.setAllowOverlayTitle(false);
        }
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.actionBar.setAllowOverlayTitle(true);
        byte b2 = this.y;
        boolean z2 = this.K;
        byte b3 = 2;
        if (b2 == 0 || b2 == 2) {
            org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
            if (z2) {
                aVar2.setTitle(pf6.M0(2131750762, null));
            } else {
                aVar2.setTitle(pf6.M0(2131750686, null));
            }
        } else if (b2 == 1) {
            d0();
        }
        this.actionBar.setActionBarMenuOnItemClick(new bt8(this, (byte) 26));
        s8 s8Var = new s8(this, context, b3);
        this.fragmentView = s8Var;
        fd fdVar = new fd(this, context, (byte) 6);
        this.a = fdVar;
        fdVar.setVerticalScrollBarEnabled(false);
        ol.v3(this.a, xtb.w0(null, xtb.d6, false));
        s8Var.addView(this.a);
        dic dicVar = new dic(this, context);
        this.b = dicVar;
        this.a.addView(dicVar, tye.c(-2.0f, -1));
        this.b.setOnClickListener(new View.OnClickListener(this) { // from class: zhc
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
                        ol.F3(usersSelectActivity.c);
                        break;
                    default:
                        usersSelectActivity.c0();
                        break;
                }
            }
        });
        byte b4 = 9;
        l7 l7Var = new l7((byte) 9, context, this);
        this.c = l7Var;
        l7Var.setTextSize(1, 16.0f);
        vub.A(this.c, xtb.Oi, null);
        vub.X(this.c, xtb.G6, null);
        vub.v(this.c, xtb.Pi, null);
        this.c.setCursorWidth(1.5f);
        l7 l7Var2 = this.c;
        l7Var2.setInputType(l7Var2.getInputType() | es7.F2);
        this.c.setSingleLine(true);
        this.c.setBackgroundDrawable(null);
        this.c.setVerticalScrollBarEnabled(false);
        this.c.setHorizontalScrollBarEnabled(false);
        this.c.setTextIsSelectable(false);
        this.c.setPadding(0, 0, 0, 0);
        this.c.setImeOptions(268435462);
        byte b5 = 16;
        this.c.setGravity((pf6.a0 ? 5 : 3) | 16);
        this.b.addView(this.c);
        this.c.setHintText(pf6.M0(2131745483, null));
        this.c.setCustomSelectionActionModeCallback(new q38((byte) 4));
        final byte b6 = 1;
        this.c.setOnKeyListener(new eg5(this, b6));
        this.c.addTextChangedListener(new pl6(this, (byte) 23));
        ln4 ln4Var = new ln4(context, null);
        this.e = ln4Var;
        ln4Var.setViewType(10);
        ln4 ln4Var2 = this.e;
        ln4Var2.x = false;
        ln4Var2.setItemsCount(3);
        ln4 ln4Var3 = this.e;
        int i3 = xtb.G8;
        int i4 = xtb.i6;
        ln4Var3.e(i3, i4, i4);
        s8Var.addView(this.e);
        jg5 jg5Var = new jg5(context, this.e, 1, stbVar, (byte) 2);
        this.f = jg5Var;
        jg5Var.e(ix2.r(this.currentAccount).y(), true);
        this.f.d.setText(pf6.M0(2131747941, null));
        s8Var.addView(this.f);
        v86 v86Var = new v86(1, false);
        mc9 mc9Var = new mc9(context, null);
        this.d = mc9Var;
        mc9Var.setFastScrollEnabled(0);
        this.d.setEmptyView(this.f);
        mc9 mc9Var2 = this.d;
        cic cicVar = new cic(this, context);
        this.h = cicVar;
        mc9Var2.setAdapter(cicVar);
        this.d.setLayoutManager(v86Var);
        this.d.setVerticalScrollBarEnabled(false);
        this.d.setVerticalScrollbarPosition(pf6.a0 ? 1 : 2);
        this.d.i(new bs1(b5));
        s8Var.addView(this.d);
        this.d.setOnItemClickListener(new l0(this, context, (byte) 24));
        this.d.setOnScrollListener(new q6b(this, b4));
        this.s = rs4.b();
        rs4 rs4Var = new rs4(this.resourceProvider, context, false);
        this.r = rs4Var;
        rs4Var.setImageResource(R.drawable.floating_check);
        s8Var.addView(this.r, this.s);
        this.r.setOnClickListener(new View.OnClickListener(this) { // from class: zhc
            public final /* synthetic */ UsersSelectActivity b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b42 = b6;
                UsersSelectActivity usersSelectActivity = this.b;
                switch (b42) {
                    case 0:
                        usersSelectActivity.c.clearFocus();
                        usersSelectActivity.c.requestFocus();
                        ol.F3(usersSelectActivity.c);
                        break;
                    default:
                        usersSelectActivity.c0();
                        break;
                }
            }
        });
        this.r.setContentDescription(pf6.M0(2131747968, null));
        int i5 = z2 ? 5 : 3;
        for (int i6 = 1; i6 <= i5; i6++) {
            String str = "non_contacts";
            if (this.y == 2) {
                if (i6 == 1) {
                    str = "existing_chats";
                    i = 1;
                } else if (i6 != 2 || this.J) {
                    if (i6 == (!this.J ? 1 : 0) + 2) {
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
                    int i7 = zg7.s5;
                    i = 1;
                    str = "contacts";
                } else if (i6 == 2) {
                    int i8 = zg7.s5;
                    i = 2;
                } else if (i6 == 3) {
                    int i9 = zg7.s5;
                    str = "groups";
                    i = 4;
                } else if (i6 == 4) {
                    int i10 = zg7.s5;
                    str = "channels";
                    i = 8;
                } else {
                    int i11 = zg7.s5;
                    str = "bots";
                    i = 16;
                }
            } else if (i6 == 1) {
                int i12 = zg7.s5;
                str = "muted";
                i = 32;
            } else if (i6 == 2) {
                int i13 = zg7.s5;
                str = "read";
                i = 64;
            } else {
                int i14 = zg7.s5;
                str = "archived";
                i = 128;
            }
            if ((this.L & i) != 0) {
                ug5 ug5Var = new ug5(this.c.getContext(), str);
                this.b.a(ug5Var, false);
                ug5Var.setOnClickListener(this);
            }
        }
        ArrayList arrayList = this.M;
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i15 = 0; i15 < size; i15++) {
                Long l = (Long) arrayList.get(i15);
                Object X1 = l.longValue() > 0 ? getMessagesController().X1(l) : getMessagesController().M0(Long.valueOf(-l.longValue()));
                if (X1 != null) {
                    ug5 ug5Var2 = new ug5(this.c.getContext(), X1);
                    this.b.a(ug5Var2, false);
                    ug5Var2.setOnClickListener(this);
                }
            }
        }
        d0();
        return this.fragmentView;
    }

    public final void d0() {
        byte b = this.y;
        if (b == 0) {
            int f = (getUserConfig().p() ? getMessagesController().l4.l1 : getMessagesController().l4.k1).f();
            int i = this.x;
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (i == 0) {
                aVar.setSubtitle(pf6.a0("MembersCountZero", null, 2131748362, pf6.G(f, "Chats", new Object[0])));
                return;
            } else {
                aVar.setSubtitle(String.format(pf6.J0(i, "MembersCountSelected"), Integer.valueOf(this.x), Integer.valueOf(f)));
                return;
            }
        }
        if (b == 1) {
            this.actionBar.setTitle("");
            this.actionBar.setSubtitle("");
            int i2 = this.x;
            ql qlVar = this.F;
            if (i2 == 0) {
                qlVar.getTitle().c(pf6.M0(2131745383, null), true, true);
                int i3 = this.T;
                ql qlVar2 = this.F;
                if (i3 > 0) {
                    qlVar2.getSubtitleTextView().c(pf6.M0(2131745382, null), true, true);
                    return;
                } else {
                    qlVar2.getSubtitleTextView().c(pf6.M0(2131745380, null), true, true);
                    return;
                }
            }
            un title = qlVar.getTitle();
            int i4 = this.x;
            title.setText(pf6.G(i4, "Chats", Integer.valueOf(i4)));
            int i5 = this.T;
            ql qlVar3 = this.F;
            if (i5 > 0) {
                qlVar3.getSubtitleTextView().setText(pf6.M0(2131745381, null));
            } else {
                qlVar3.getSubtitleTextView().setText(pf6.M0(2131745379, null));
            }
        }
    }

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == es7.N) {
            jg5 jg5Var = this.f;
            if (jg5Var != null) {
                jg5Var.e(false, true);
            }
            cic cicVar = this.h;
            if (cicVar != null) {
                cicVar.f();
                return;
            }
            return;
        }
        if (i != 2) {
            if (i == es7.R) {
                removeSelfFromStack();
            }
        } else if (this.d != null) {
            int intValue = ((Integer) objArr[0]).intValue();
            int childCount = this.d.getChildCount();
            int i3 = zg7.s5;
            if ((intValue & 2) == 0 && (intValue & 1) == 0 && (intValue & 4) == 0) {
                return;
            }
            for (int i4 = 0; i4 < childCount; i4++) {
                View childAt = this.d.getChildAt(i4);
                if (childAt instanceof vg5) {
                    ((vg5) childAt).f(intValue);
                }
            }
        }
    }

    public int getContainerHeight() {
        return this.E;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new xub(this.a, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.d6));
        arrayList.add(new xub(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.l7));
        arrayList.add(new xub(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.m7));
        arrayList.add(new xub(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.n7));
        arrayList.add(new xub(this.f, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.c7));
        arrayList.add(new xub(this.f, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.h6));
        arrayList.add(new xub(this.c, TLObject.FLAG_23, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.Oi));
        arrayList.add(new xub(this.d, 4, new Class[]{vg5.class}, new String[]{"textView"}, (Drawable[]) null, (wub) null, xtb.Ri));
        arrayList.add(new xub(this.d, 4, new Class[]{vg5.class}, new String[]{"checkBox"}, (Drawable[]) null, (wub) null, xtb.i7));
        arrayList.add(new xub(this.d, 4, new Class[]{vg5.class}, new String[]{"checkBox"}, (Drawable[]) null, (wub) null, xtb.j7));
        arrayList.add(new xub(this.d, 4, new Class[]{vg5.class}, new String[]{"checkBox"}, (Drawable[]) null, (wub) null, xtb.k7));
        arrayList.add(new xub(this.b, 0, new Class[]{ug5.class}, (Paint) null, (Drawable[]) null, (wub) null, xtb.Ti));
        arrayList.add(new xub(this.b, 0, new Class[]{ug5.class}, (Paint) null, (Drawable[]) null, (wub) null, xtb.Ui));
        return arrayList;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ug5 ug5Var = (ug5) view;
        if (!ug5Var.E) {
            ug5 ug5Var2 = this.R;
            if (ug5Var2 != null) {
                ug5Var2.a();
            }
            this.R = ug5Var;
            ug5Var.b();
            return;
        }
        this.R = null;
        this.b.b(ug5Var);
        if (this.y == 2) {
            if (ug5Var.getUid() == -9223372036854775800L) {
                this.L &= -2;
            } else if (ug5Var.getUid() == -9223372036854775799L) {
                this.L &= -3;
            } else if (ug5Var.getUid() == Long.MIN_VALUE) {
                this.L &= -5;
            } else if (ug5Var.getUid() == -9223372036854775807L) {
                this.L &= -9;
            }
        } else if (ug5Var.getUid() == Long.MIN_VALUE) {
            int i = this.L;
            int i2 = zg7.s5;
            this.L = i & (-2);
        } else if (ug5Var.getUid() == -9223372036854775807L) {
            int i3 = this.L;
            int i4 = zg7.s5;
            this.L = i3 & (-3);
        } else if (ug5Var.getUid() == -9223372036854775806L) {
            int i5 = this.L;
            int i6 = zg7.s5;
            this.L = i5 & (-5);
        } else if (ug5Var.getUid() == -9223372036854775805L) {
            int i7 = this.L;
            int i8 = zg7.s5;
            this.L = i7 & (-9);
        } else if (ug5Var.getUid() == -9223372036854775804L) {
            int i9 = this.L;
            int i10 = zg7.s5;
            this.L = i9 & (-17);
        } else if (ug5Var.getUid() == -9223372036854775803L) {
            int i11 = this.L;
            int i12 = zg7.s5;
            this.L = i11 & (-33);
        } else if (ug5Var.getUid() == -9223372036854775802L) {
            int i13 = this.L;
            int i14 = zg7.s5;
            this.L = i13 & (-65);
        } else if (ug5Var.getUid() == -9223372036854775801L) {
            int i15 = this.L;
            int i16 = zg7.s5;
            this.L = i15 & (-129);
        }
        d0();
        a0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        es7.f(this.currentAccount).b(this, es7.N);
        es7.f(this.currentAccount).b(this, 2);
        es7.f(this.currentAccount).b(this, es7.R);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        es7.f(this.currentAccount).n(this, es7.N);
        es7.f(this.currentAccount).n(this, 2);
        es7.f(this.currentAccount).n(this, es7.R);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        l7 l7Var = this.c;
        if (l7Var != null) {
            l7Var.requestFocus();
        }
        ol.W2(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            l7 l7Var = this.c;
            if (l7Var != null) {
                vub.l(l7Var, 34, xtb.Oi, null);
                vub.v(this.c, xtb.Pi, null);
            }
            mc9 mc9Var = this.d;
            if (mc9Var != null) {
                mc9Var.E1();
            }
            fd fdVar = this.a;
            if (fdVar != null) {
                ol.v3(fdVar, xtb.w0(null, xtb.d6, false));
            }
            if (this.b != null) {
                for (int i = 0; i < this.b.getChildCount(); i++) {
                    View childAt = this.b.getChildAt(i);
                    if (childAt instanceof ug5) {
                        childAt.invalidate();
                    }
                }
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    public void setContainerHeight(int i) {
        this.E = i;
        dic dicVar = this.b;
        if (dicVar != null) {
            dicVar.requestLayout();
        }
    }
}
