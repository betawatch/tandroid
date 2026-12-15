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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public class UsersSelectActivity extends org.telegram.ui.ActionBar.e implements nv7, View.OnClickListener {
    public int E;
    public dm F;
    public boolean G;
    public boolean H;
    public boolean I;
    public boolean J;
    public final boolean K;
    public int L;
    public final ArrayList M;
    public boolean N;
    public boolean O;
    public to6 P;
    public ArrayList Q;
    public ij5 R;
    public int S;
    public int T;
    public jd a;
    public jmc b;
    public n7 c;
    public dg9 d;
    public qo4 e;
    public yi5 f;
    public imc h;
    public gmc n;
    public vt4 r;
    public FrameLayout.LayoutParams s;
    public boolean w;
    public int x;
    public byte y;

    public UsersSelectActivity(int i, ArrayList arrayList, boolean z) {
        super(null);
        this.P = new to6();
        this.Q = new ArrayList();
        this.K = z;
        this.L = i;
        this.M = arrayList;
        this.y = (byte) 0;
        this.H = true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(cyb.N7));
        hashSet.add(Integer.valueOf(cyb.Ki));
        hashSet.add(Integer.valueOf(cyb.O7));
        hashSet.add(Integer.valueOf(cyb.M7));
        hashSet.add(Integer.valueOf(cyb.L7));
        hashSet.add(Integer.valueOf(cyb.K7));
        hashSet.add(Integer.valueOf(cyb.J7));
        hashSet.add(Integer.valueOf(cyb.I7));
        hashSet.add(Integer.valueOf(cyb.D7));
        hashSet.add(Integer.valueOf(cyb.s6));
        hashSet.add(Integer.valueOf(cyb.h6));
        hashSet.add(Integer.valueOf(cyb.Y6));
        hashSet.add(Integer.valueOf(cyb.Z6));
        hashSet.add(Integer.valueOf(cyb.X6));
        hashSet.add(Integer.valueOf(cyb.c6));
        hashSet.add(Integer.valueOf(cyb.n8));
        hashSet.add(Integer.valueOf(cyb.u8));
        hashSet.add(Integer.valueOf(cyb.p8));
        hashSet.add(Integer.valueOf(cyb.m8));
        hashSet.add(Integer.valueOf(cyb.X5));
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
    public final void b0() {
        long j;
        int childCount = this.d.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.d.getChildAt(i);
            if (childAt instanceof jj5) {
                jj5 jj5Var = (jj5) childAt;
                Object object = jj5Var.getObject();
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
                    jj5Var.c(this.P.h(j) >= 0, true);
                    jj5Var.setCheckBoxEnabled(true);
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
    public final void c0(Context context, View view, int i) {
        long j;
        boolean z;
        to6 to6Var = this.P;
        if (view instanceof jj5) {
            jj5 jj5Var = (jj5) view;
            Object object = jj5Var.getObject();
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
                    yi2 yi2Var = jj5Var.d;
                    z = yi2Var == null ? yi2Var.a.q : jj5Var.I;
                    int i3 = this.L;
                    if (z) {
                        this.L = i3 | i2;
                    } else {
                        this.L = i3 & (~i2);
                    }
                } else {
                    if (this.K) {
                        if (i == 1) {
                            int i4 = lj7.w5;
                            i2 = 1;
                            j = Long.MIN_VALUE;
                        } else if (i == 2) {
                            int i5 = lj7.w5;
                            i2 = 2;
                        } else if (i == 3) {
                            int i6 = lj7.w5;
                            j = -9223372036854775806L;
                            i2 = 4;
                        } else if (i == 4) {
                            int i7 = lj7.w5;
                            j = -9223372036854775805L;
                        } else {
                            int i8 = lj7.w5;
                            i2 = 16;
                            j = -9223372036854775804L;
                        }
                    } else if (i == 1) {
                        int i9 = lj7.w5;
                        i2 = 32;
                        j = -9223372036854775803L;
                    } else if (i == 2) {
                        int i10 = lj7.w5;
                        i2 = 64;
                        j = -9223372036854775802L;
                    } else {
                        int i11 = lj7.w5;
                        i2 = 128;
                        j = -9223372036854775801L;
                    }
                    yi2 yi2Var2 = jj5Var.d;
                    if (yi2Var2 == null) {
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
                if (this.y == 1 && !bf2.y(13, chat)) {
                    j4c.x(null, 2131748010, m41.b0(this), null);
                    return;
                }
            }
            boolean z3 = to6Var.h(j) >= 0;
            if (z3) {
                this.b.b((ij5) to6Var.f(j));
            } else if ((!z2 && !getUserConfig().p() && this.x >= lj7.s1(this.currentAccount).n4.k1.f()) || this.x >= lj7.s1(this.currentAccount).n4.l1.f()) {
                bb6 bb6Var = new bb6(4, this.currentAccount, null, context, this);
                bb6Var.n2 = this.x;
                showDialog(bb6Var);
                return;
            } else {
                if (object instanceof TLRPC.User) {
                    lj7.s1(this.currentAccount).j4((TLRPC.User) object, !this.O, false);
                } else if (object instanceof TLRPC.Chat) {
                    lj7.s1(this.currentAccount).b4((TLRPC.Chat) object, !this.O);
                }
                ij5 ij5Var = new ij5(this.c.getContext(), object);
                this.b.a(ij5Var, true);
                ij5Var.setOnClickListener(this);
            }
            e0();
            if (this.O || this.N) {
                bm.H3(this.c);
            } else {
                jj5Var.c(!z3, true);
            }
            if (this.c.length() > 0) {
                this.c.setText((CharSequence) null);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        int i;
        final byte b = 0;
        this.O = false;
        this.N = false;
        this.Q.clear();
        this.P.b();
        yxb yxbVar = null;
        this.R = null;
        int i2 = 1;
        if (this.y == 1) {
            Activity parentActivity = getParentActivity();
            dm dmVar = new dm(parentActivity);
            dmVar.a = true;
            dmVar.b = bm.M(8.0f);
            jo joVar = new jo(parentActivity, true, true, true);
            dmVar.c = joVar;
            int i3 = cyb.u8;
            ezb.U(joVar, i3, null);
            joVar.setTextSize(bm.M(18.0f));
            joVar.setGravity(3);
            joVar.setTypeface(bm.o());
            joVar.setPadding(0, bm.M(6.0f), 0, bm.M(12.0f));
            dmVar.addView(joVar);
            jo joVar2 = new jo(parentActivity, true, true, true);
            dmVar.d = joVar2;
            joVar2.setTag(Integer.valueOf(cyb.v8));
            ezb.U(joVar2, i3, null);
            joVar2.setTextSize(bm.M(14.0f));
            joVar2.setGravity(3);
            joVar2.setPadding(0, 0, bm.M(10.0f), 0);
            dmVar.addView(joVar2);
            joVar.getDrawable().K = true;
            joVar2.getDrawable().K = true;
            f73 f73Var = f73.f;
            joVar.b(1.0f, 150L, f73Var);
            joVar2.b(1.0f, 150L, f73Var);
            dmVar.setClipChildren(false);
            this.F = dmVar;
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            boolean z = hi6.a0;
            aVar.addView(dmVar, h3f.d(-1, -1.0f, 0, z ? 0.0f : 64.0f, 0.0f, z ? 64.0f : 0.0f, 0.0f));
            this.actionBar.setAllowOverlayTitle(false);
        }
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.actionBar.setAllowOverlayTitle(true);
        byte b2 = this.y;
        boolean z2 = this.K;
        if (b2 == 0 || b2 == 2) {
            org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
            if (z2) {
                aVar2.setTitle(hi6.M0(2131750764, null));
            } else {
                aVar2.setTitle(hi6.M0(2131750688, null));
            }
        } else if (b2 == 1) {
            e0();
        }
        this.actionBar.setActionBarMenuOnItemClick(new ow8(this, (byte) 26));
        final byte b3 = 1;
        v8 v8Var = new v8(this, context, b3);
        this.fragmentView = v8Var;
        jd jdVar = new jd(this, context, (byte) 6);
        this.a = jdVar;
        jdVar.setVerticalScrollBarEnabled(false);
        bm.x3(this.a, cyb.v0(null, cyb.X5, false));
        v8Var.addView(this.a);
        jmc jmcVar = new jmc(this, context);
        this.b = jmcVar;
        this.a.addView(jmcVar, h3f.c(-2.0f, -1));
        this.b.setOnClickListener(new View.OnClickListener(this) { // from class: fmc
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
                        bm.H3(usersSelectActivity.c);
                        break;
                    default:
                        usersSelectActivity.d0();
                        break;
                }
            }
        });
        n7 n7Var = new n7((byte) 9, context, this);
        this.c = n7Var;
        n7Var.setTextSize(1, 16.0f);
        ezb.A(this.c, cyb.Gi, null);
        ezb.X(this.c, cyb.A6, null);
        ezb.v(this.c, cyb.Hi, null);
        this.c.setCursorWidth(1.5f);
        n7 n7Var2 = this.c;
        n7Var2.setInputType(n7Var2.getInputType() | rv7.F2);
        this.c.setSingleLine(true);
        this.c.setBackgroundDrawable(null);
        this.c.setVerticalScrollBarEnabled(false);
        this.c.setHorizontalScrollBarEnabled(false);
        this.c.setTextIsSelectable(false);
        this.c.setPadding(0, 0, 0, 0);
        this.c.setImeOptions(268435462);
        this.c.setGravity((hi6.a0 ? 5 : 3) | 16);
        this.b.addView(this.c);
        this.c.setHintText(hi6.M0(2131745408, null));
        this.c.setCustomSelectionActionModeCallback(new f78((byte) 4));
        this.c.setOnKeyListener(new ti5(this, b3));
        this.c.addTextChangedListener(new pm6(this, (byte) 25));
        qo4 qo4Var = new qo4(context, null);
        this.e = qo4Var;
        qo4Var.setViewType(10);
        qo4 qo4Var2 = this.e;
        qo4Var2.x = false;
        qo4Var2.setItemsCount(3);
        qo4 qo4Var3 = this.e;
        int i4 = cyb.A8;
        int i5 = cyb.c6;
        qo4Var3.e(i4, i5, i5);
        v8Var.addView(this.e);
        yi5 yi5Var = new yi5(context, this.e, i2, yxbVar, (byte) 2);
        this.f = yi5Var;
        yi5Var.e(by2.r(this.currentAccount).y(), true);
        this.f.d.setText(hi6.M0(2131747869, null));
        v8Var.addView(this.f);
        nb6 nb6Var = new nb6(1, false);
        dg9 dg9Var = new dg9(context, null);
        this.d = dg9Var;
        dg9Var.setFastScrollEnabled(0);
        this.d.setEmptyView(this.f);
        dg9 dg9Var2 = this.d;
        imc imcVar = new imc(this, context);
        this.h = imcVar;
        dg9Var2.setAdapter(imcVar);
        this.d.setLayoutManager(nb6Var);
        this.d.setVerticalScrollBarEnabled(false);
        this.d.setVerticalScrollbarPosition(hi6.a0 ? 1 : 2);
        this.d.i(new js1((byte) 17));
        v8Var.addView(this.d);
        this.d.setOnItemClickListener(new l0(this, context, (byte) 24));
        this.d.setOnScrollListener(new n8b(this, (byte) 11));
        this.s = vt4.b();
        vt4 vt4Var = new vt4(this.resourceProvider, context, false);
        this.r = vt4Var;
        vt4Var.setImageResource(R.drawable.floating_check);
        v8Var.addView(this.r, this.s);
        this.r.setOnClickListener(new View.OnClickListener(this) { // from class: fmc
            public final /* synthetic */ UsersSelectActivity b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b3;
                UsersSelectActivity usersSelectActivity = this.b;
                switch (b4) {
                    case 0:
                        usersSelectActivity.c.clearFocus();
                        usersSelectActivity.c.requestFocus();
                        bm.H3(usersSelectActivity.c);
                        break;
                    default:
                        usersSelectActivity.d0();
                        break;
                }
            }
        });
        this.r.setContentDescription(hi6.M0(2131747896, null));
        int i6 = z2 ? 5 : 3;
        for (int i7 = 1; i7 <= i6; i7++) {
            String str = "non_contacts";
            if (this.y == 2) {
                if (i7 == 1) {
                    str = "existing_chats";
                    i = 1;
                } else if (i7 != 2 || this.J) {
                    if (i7 == (!this.J ? 1 : 0) + 2) {
                        str = "contacts";
                        i = 4;
                    }
                    i = 8;
                } else {
                    str = "new_chats";
                    i = 2;
                }
            } else if (z2) {
                if (i7 == 1) {
                    int i8 = lj7.w5;
                    i = 1;
                    str = "contacts";
                } else if (i7 == 2) {
                    int i9 = lj7.w5;
                    i = 2;
                } else if (i7 == 3) {
                    int i10 = lj7.w5;
                    str = "groups";
                    i = 4;
                } else if (i7 == 4) {
                    int i11 = lj7.w5;
                    str = "channels";
                    i = 8;
                } else {
                    int i12 = lj7.w5;
                    str = "bots";
                    i = 16;
                }
            } else if (i7 == 1) {
                int i13 = lj7.w5;
                str = "muted";
                i = 32;
            } else if (i7 == 2) {
                int i14 = lj7.w5;
                str = "read";
                i = 64;
            } else {
                int i15 = lj7.w5;
                str = "archived";
                i = 128;
            }
            if ((this.L & i) != 0) {
                ij5 ij5Var = new ij5(this.c.getContext(), str);
                this.b.a(ij5Var, false);
                ij5Var.setOnClickListener(this);
            }
        }
        ArrayList arrayList = this.M;
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i16 = 0; i16 < size; i16++) {
                Long l = (Long) arrayList.get(i16);
                Object X1 = l.longValue() > 0 ? getMessagesController().X1(l) : getMessagesController().M0(Long.valueOf(-l.longValue()));
                if (X1 != null) {
                    ij5 ij5Var2 = new ij5(this.c.getContext(), X1);
                    this.b.a(ij5Var2, false);
                    ij5Var2.setOnClickListener(this);
                }
            }
        }
        e0();
        return this.fragmentView;
    }

    public final void d0() {
        to6 to6Var = this.P;
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < to6Var.m(); i++) {
            if (to6Var.j(i) > -9223372036854775799L) {
                arrayList.add(Long.valueOf(to6Var.j(i)));
            }
        }
        gmc gmcVar = this.n;
        if (gmcVar != null) {
            gmcVar.a(this.L, arrayList);
        }
        finishFragment();
    }

    @Override // nv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == rv7.N) {
            yi5 yi5Var = this.f;
            if (yi5Var != null) {
                yi5Var.e(false, true);
            }
            imc imcVar = this.h;
            if (imcVar != null) {
                imcVar.f();
                return;
            }
            return;
        }
        if (i != 2) {
            if (i == rv7.T) {
                removeSelfFromStack();
            }
        } else if (this.d != null) {
            int intValue = ((Integer) objArr[0]).intValue();
            int childCount = this.d.getChildCount();
            int i3 = lj7.w5;
            if ((intValue & 2) == 0 && (intValue & 1) == 0 && (intValue & 4) == 0) {
                return;
            }
            for (int i4 = 0; i4 < childCount; i4++) {
                View childAt = this.d.getChildAt(i4);
                if (childAt instanceof jj5) {
                    ((jj5) childAt).f(intValue);
                }
            }
        }
    }

    public final void e0() {
        byte b = this.y;
        if (b == 0) {
            int f = (getUserConfig().p() ? getMessagesController().n4.l1 : getMessagesController().n4.k1).f();
            int i = this.x;
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (i == 0) {
                aVar.setSubtitle(hi6.a0("MembersCountZero", null, 2131748337, hi6.G(f, "Chats", new Object[0])));
                return;
            } else {
                aVar.setSubtitle(String.format(hi6.J0(i, "MembersCountSelected"), Integer.valueOf(this.x), Integer.valueOf(f)));
                return;
            }
        }
        if (b == 1) {
            this.actionBar.setTitle("");
            this.actionBar.setSubtitle("");
            int i2 = this.x;
            dm dmVar = this.F;
            if (i2 == 0) {
                dmVar.getTitle().c(hi6.M0(2131745302, null), true, true);
                int i3 = this.T;
                dm dmVar2 = this.F;
                if (i3 > 0) {
                    dmVar2.getSubtitleTextView().c(hi6.M0(2131745301, null), true, true);
                    return;
                } else {
                    dmVar2.getSubtitleTextView().c(hi6.M0(2131745299, null), true, true);
                    return;
                }
            }
            jo title = dmVar.getTitle();
            int i4 = this.x;
            title.setText(hi6.G(i4, "Chats", Integer.valueOf(i4)));
            int i5 = this.T;
            dm dmVar3 = this.F;
            if (i5 > 0) {
                dmVar3.getSubtitleTextView().setText(hi6.M0(2131745300, null));
            } else {
                dmVar3.getSubtitleTextView().setText(hi6.M0(2131745298, null));
            }
        }
    }

    public int getContainerHeight() {
        return this.E;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new gzb(this.a, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.X5));
        arrayList.add(new gzb(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.f7));
        arrayList.add(new gzb(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.g7));
        arrayList.add(new gzb(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.h7));
        arrayList.add(new gzb(this.f, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.W6));
        arrayList.add(new gzb(this.f, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.b6));
        arrayList.add(new gzb(this.c, TLObject.FLAG_23, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.Gi));
        arrayList.add(new gzb(this.d, 4, new Class[]{jj5.class}, new String[]{"textView"}, (Drawable[]) null, (fzb) null, cyb.Ji));
        arrayList.add(new gzb(this.d, 4, new Class[]{jj5.class}, new String[]{"checkBox"}, (Drawable[]) null, (fzb) null, cyb.c7));
        arrayList.add(new gzb(this.d, 4, new Class[]{jj5.class}, new String[]{"checkBox"}, (Drawable[]) null, (fzb) null, cyb.d7));
        arrayList.add(new gzb(this.d, 4, new Class[]{jj5.class}, new String[]{"checkBox"}, (Drawable[]) null, (fzb) null, cyb.e7));
        arrayList.add(new gzb(this.b, 0, new Class[]{ij5.class}, (Paint) null, (Drawable[]) null, (fzb) null, cyb.Li));
        arrayList.add(new gzb(this.b, 0, new Class[]{ij5.class}, (Paint) null, (Drawable[]) null, (fzb) null, cyb.Mi));
        return arrayList;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ij5 ij5Var = (ij5) view;
        if (!ij5Var.E) {
            ij5 ij5Var2 = this.R;
            if (ij5Var2 != null) {
                ij5Var2.a();
            }
            this.R = ij5Var;
            ij5Var.b();
            return;
        }
        this.R = null;
        this.b.b(ij5Var);
        if (this.y == 2) {
            if (ij5Var.getUid() == -9223372036854775800L) {
                this.L &= -2;
            } else if (ij5Var.getUid() == -9223372036854775799L) {
                this.L &= -3;
            } else if (ij5Var.getUid() == Long.MIN_VALUE) {
                this.L &= -5;
            } else if (ij5Var.getUid() == -9223372036854775807L) {
                this.L &= -9;
            }
        } else if (ij5Var.getUid() == Long.MIN_VALUE) {
            int i = this.L;
            int i2 = lj7.w5;
            this.L = i & (-2);
        } else if (ij5Var.getUid() == -9223372036854775807L) {
            int i3 = this.L;
            int i4 = lj7.w5;
            this.L = i3 & (-3);
        } else if (ij5Var.getUid() == -9223372036854775806L) {
            int i5 = this.L;
            int i6 = lj7.w5;
            this.L = i5 & (-5);
        } else if (ij5Var.getUid() == -9223372036854775805L) {
            int i7 = this.L;
            int i8 = lj7.w5;
            this.L = i7 & (-9);
        } else if (ij5Var.getUid() == -9223372036854775804L) {
            int i9 = this.L;
            int i10 = lj7.w5;
            this.L = i9 & (-17);
        } else if (ij5Var.getUid() == -9223372036854775803L) {
            int i11 = this.L;
            int i12 = lj7.w5;
            this.L = i11 & (-33);
        } else if (ij5Var.getUid() == -9223372036854775802L) {
            int i13 = this.L;
            int i14 = lj7.w5;
            this.L = i13 & (-65);
        } else if (ij5Var.getUid() == -9223372036854775801L) {
            int i15 = this.L;
            int i16 = lj7.w5;
            this.L = i15 & (-129);
        }
        e0();
        b0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        rv7.f(this.currentAccount).b(this, rv7.N);
        rv7.f(this.currentAccount).b(this, 2);
        rv7.f(this.currentAccount).b(this, rv7.T);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        rv7.f(this.currentAccount).n(this, rv7.N);
        rv7.f(this.currentAccount).n(this, 2);
        rv7.f(this.currentAccount).n(this, rv7.T);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        n7 n7Var = this.c;
        if (n7Var != null) {
            n7Var.requestFocus();
        }
        bm.Y2(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            n7 n7Var = this.c;
            if (n7Var != null) {
                ezb.l(n7Var, 34, cyb.Gi, null);
                ezb.v(this.c, cyb.Hi, null);
            }
            dg9 dg9Var = this.d;
            if (dg9Var != null) {
                dg9Var.E1();
            }
            jd jdVar = this.a;
            if (jdVar != null) {
                bm.x3(jdVar, cyb.v0(null, cyb.X5, false));
            }
            if (this.b != null) {
                for (int i = 0; i < this.b.getChildCount(); i++) {
                    View childAt = this.b.getChildAt(i);
                    if (childAt instanceof ij5) {
                        childAt.invalidate();
                    }
                }
            }
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }

    public void setContainerHeight(int i) {
        this.E = i;
        jmc jmcVar = this.b;
        if (jmcVar != null) {
            jmcVar.requestLayout();
        }
    }
}
