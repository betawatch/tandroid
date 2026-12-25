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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public class UsersSelectActivity extends org.telegram.ui.ActionBar.e implements r28, View.OnClickListener {
    public int H;
    public en I;
    public boolean J;
    public boolean K;
    public boolean L;
    public boolean M;
    public final boolean N;
    public int O;
    public final ArrayList P;
    public boolean Q;
    public boolean R;
    public jv6 S;
    public ArrayList T;
    public hp5 U;
    public int V;
    public int W;
    public le a;
    public owc b;
    public n7 c;
    public un9 d;
    public nt4 e;
    public xo5 f;
    public nwc h;
    public lwc n;
    public uy4 r;
    public FrameLayout.LayoutParams s;
    public boolean w;
    public int x;
    public byte y;

    public UsersSelectActivity(int i, ArrayList arrayList, boolean z) {
        super(null);
        this.S = new jv6();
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
        hashSet.add(Integer.valueOf(d7c.N7));
        hashSet.add(Integer.valueOf(d7c.Ki));
        hashSet.add(Integer.valueOf(d7c.O7));
        hashSet.add(Integer.valueOf(d7c.M7));
        hashSet.add(Integer.valueOf(d7c.L7));
        hashSet.add(Integer.valueOf(d7c.K7));
        hashSet.add(Integer.valueOf(d7c.J7));
        hashSet.add(Integer.valueOf(d7c.I7));
        hashSet.add(Integer.valueOf(d7c.D7));
        hashSet.add(Integer.valueOf(d7c.s6));
        hashSet.add(Integer.valueOf(d7c.h6));
        hashSet.add(Integer.valueOf(d7c.Y6));
        hashSet.add(Integer.valueOf(d7c.Z6));
        hashSet.add(Integer.valueOf(d7c.X6));
        hashSet.add(Integer.valueOf(d7c.c6));
        hashSet.add(Integer.valueOf(d7c.n8));
        hashSet.add(Integer.valueOf(d7c.u8));
        hashSet.add(Integer.valueOf(d7c.p8));
        hashSet.add(Integer.valueOf(d7c.m8));
        hashSet.add(Integer.valueOf(d7c.X5));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        int i;
        final byte b = 0;
        this.R = false;
        this.Q = false;
        this.T.clear();
        this.S.b();
        z6c z6cVar = null;
        this.U = null;
        int i2 = 1;
        if (this.y == 1) {
            Activity parentActivity = getParentActivity();
            en enVar = new en(parentActivity);
            enVar.a = true;
            enVar.b = cn.M(8.0f);
            kp kpVar = new kp(parentActivity, true, true, true);
            enVar.c = kpVar;
            int i3 = d7c.u8;
            f8c.U(kpVar, i3, null);
            kpVar.setTextSize(cn.M(18.0f));
            kpVar.setGravity(3);
            kpVar.setTypeface(cn.o());
            kpVar.setPadding(0, cn.M(6.0f), 0, cn.M(12.0f));
            enVar.addView(kpVar);
            kp kpVar2 = new kp(parentActivity, true, true, true);
            enVar.d = kpVar2;
            kpVar2.setTag(Integer.valueOf(d7c.v8));
            f8c.U(kpVar2, i3, null);
            kpVar2.setTextSize(cn.M(14.0f));
            kpVar2.setGravity(3);
            kpVar2.setPadding(0, 0, cn.M(10.0f), 0);
            enVar.addView(kpVar2);
            kpVar.getDrawable().K = true;
            kpVar2.getDrawable().K = true;
            k93 k93Var = k93.f;
            kpVar.b(1.0f, 150L, k93Var);
            kpVar2.b(1.0f, 150L, k93Var);
            enVar.setClipChildren(false);
            this.I = enVar;
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            boolean z = uo6.a0;
            aVar.addView(enVar, eff.d(-1, -1.0f, 0, z ? 0.0f : 64.0f, 0.0f, z ? 64.0f : 0.0f, 0.0f));
            this.actionBar.setAllowOverlayTitle(false);
        }
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.actionBar.setAllowOverlayTitle(true);
        byte b2 = this.y;
        boolean z2 = this.N;
        if (b2 == 0 || b2 == 2) {
            org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
            if (z2) {
                aVar2.setTitle(uo6.M0(2131750728, null));
            } else {
                aVar2.setTitle(uo6.M0(2131750652, null));
            }
        } else if (b2 == 1) {
            k0();
        }
        this.actionBar.setActionBarMenuOnItemClick(new y39(this, (byte) 28));
        final byte b3 = 1;
        v8 v8Var = new v8(this, context, b3);
        this.fragmentView = v8Var;
        le leVar = new le(this, context, (byte) 6);
        this.a = leVar;
        leVar.setVerticalScrollBarEnabled(false);
        cn.y3(this.a, d7c.v0(null, d7c.X5, false));
        v8Var.addView(this.a);
        owc owcVar = new owc(this, context);
        this.b = owcVar;
        this.a.addView(owcVar, eff.c(-2.0f, -1));
        this.b.setOnClickListener(new View.OnClickListener(this) { // from class: kwc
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
                        cn.I3(usersSelectActivity.c);
                        break;
                    default:
                        usersSelectActivity.j0();
                        break;
                }
            }
        });
        n7 n7Var = new n7((byte) 9, context, this);
        this.c = n7Var;
        n7Var.setTextSize(1, 16.0f);
        f8c.A(this.c, d7c.Gi, null);
        f8c.X(this.c, d7c.A6, null);
        f8c.v(this.c, d7c.Hi, null);
        this.c.setCursorWidth(1.5f);
        n7 n7Var2 = this.c;
        n7Var2.setInputType(n7Var2.getInputType() | v28.F2);
        this.c.setSingleLine(true);
        this.c.setBackgroundDrawable(null);
        this.c.setVerticalScrollBarEnabled(false);
        this.c.setHorizontalScrollBarEnabled(false);
        this.c.setTextIsSelectable(false);
        this.c.setPadding(0, 0, 0, 0);
        this.c.setImeOptions(268435462);
        byte b4 = 16;
        this.c.setGravity((uo6.a0 ? 5 : 3) | 16);
        this.b.addView(this.c);
        this.c.setHintText(uo6.M0(2131745330, null));
        this.c.setCustomSelectionActionModeCallback(new le8((byte) 4));
        this.c.setOnKeyListener(new so5(this, b3));
        this.c.addTextChangedListener(new ms6(this, (byte) 26));
        nt4 nt4Var = new nt4(context, null);
        this.e = nt4Var;
        nt4Var.setViewType(10);
        nt4 nt4Var2 = this.e;
        nt4Var2.x = false;
        nt4Var2.setItemsCount(3);
        nt4 nt4Var3 = this.e;
        int i4 = d7c.A8;
        int i5 = d7c.c6;
        nt4Var3.e(i4, i5, i5);
        v8Var.addView(this.e);
        xo5 xo5Var = new xo5(context, this.e, i2, z6cVar, (byte) 2);
        this.f = xo5Var;
        xo5Var.e(h03.r(this.currentAccount).y(), true);
        this.f.d.setText(uo6.M0(2131747792, null));
        v8Var.addView(this.f);
        bi6 bi6Var = new bi6(1, false);
        un9 un9Var = new un9(context, null);
        this.d = un9Var;
        un9Var.setFastScrollEnabled(0);
        this.d.setEmptyView(this.f);
        un9 un9Var2 = this.d;
        nwc nwcVar = new nwc(this, context);
        this.h = nwcVar;
        un9Var2.setAdapter(nwcVar);
        this.d.setLayoutManager(bi6Var);
        this.d.setVerticalScrollBarEnabled(false);
        this.d.setVerticalScrollbarPosition(uo6.a0 ? 1 : 2);
        this.d.i(new wm3(b4));
        v8Var.addView(this.d);
        this.d.setOnItemClickListener(new k0(this, context, (byte) 25));
        this.d.setOnScrollListener(new wbb(this, (byte) 14));
        this.s = uy4.b();
        uy4 uy4Var = new uy4(this.resourceProvider, context, false);
        this.r = uy4Var;
        uy4Var.setImageResource(R.drawable.floating_check);
        v8Var.addView(this.r, this.s);
        this.r.setOnClickListener(new View.OnClickListener(this) { // from class: kwc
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
                        cn.I3(usersSelectActivity.c);
                        break;
                    default:
                        usersSelectActivity.j0();
                        break;
                }
            }
        });
        this.r.setContentDescription(uo6.M0(2131747819, null));
        int i6 = z2 ? 5 : 3;
        for (int i7 = 1; i7 <= i6; i7++) {
            String str = "non_contacts";
            if (this.y == 2) {
                if (i7 == 1) {
                    str = "existing_chats";
                    i = 1;
                } else if (i7 != 2 || this.M) {
                    if (i7 == (!this.M ? 1 : 0) + 2) {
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
                    int i8 = cq7.A5;
                    i = 1;
                    str = "contacts";
                } else if (i7 == 2) {
                    int i9 = cq7.A5;
                    i = 2;
                } else if (i7 == 3) {
                    int i10 = cq7.A5;
                    str = "groups";
                    i = 4;
                } else if (i7 == 4) {
                    int i11 = cq7.A5;
                    str = "channels";
                    i = 8;
                } else {
                    int i12 = cq7.A5;
                    str = "bots";
                    i = 16;
                }
            } else if (i7 == 1) {
                int i13 = cq7.A5;
                str = "muted";
                i = 32;
            } else if (i7 == 2) {
                int i14 = cq7.A5;
                str = "read";
                i = 64;
            } else {
                int i15 = cq7.A5;
                str = "archived";
                i = 128;
            }
            if ((this.O & i) != 0) {
                hp5 hp5Var = new hp5(this.c.getContext(), str);
                this.b.a(hp5Var, false);
                hp5Var.setOnClickListener(this);
            }
        }
        ArrayList arrayList = this.P;
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i16 = 0; i16 < size; i16++) {
                Long l = (Long) arrayList.get(i16);
                Object b22 = l.longValue() > 0 ? getMessagesController().b2(l) : getMessagesController().O0(Long.valueOf(-l.longValue()));
                if (b22 != null) {
                    hp5 hp5Var2 = new hp5(this.c.getContext(), b22);
                    this.b.a(hp5Var2, false);
                    hp5Var2.setOnClickListener(this);
                }
            }
        }
        k0();
        return this.fragmentView;
    }

    @Override // r28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v28.N) {
            xo5 xo5Var = this.f;
            if (xo5Var != null) {
                xo5Var.e(false, true);
            }
            nwc nwcVar = this.h;
            if (nwcVar != null) {
                nwcVar.f();
                return;
            }
            return;
        }
        if (i != 2) {
            if (i == v28.T) {
                removeSelfFromStack();
            }
        } else if (this.d != null) {
            int intValue = ((Integer) objArr[0]).intValue();
            int childCount = this.d.getChildCount();
            int i3 = cq7.A5;
            if ((intValue & 2) == 0 && (intValue & 1) == 0 && (intValue & 4) == 0) {
                return;
            }
            for (int i4 = 0; i4 < childCount; i4++) {
                View childAt = this.d.getChildAt(i4);
                if (childAt instanceof ip5) {
                    ((ip5) childAt).f(intValue);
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
        arrayList.add(new h8c(this.a, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.X5));
        arrayList.add(new h8c(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.f7));
        arrayList.add(new h8c(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.g7));
        arrayList.add(new h8c(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.h7));
        arrayList.add(new h8c(this.f, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.W6));
        arrayList.add(new h8c(this.f, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.b6));
        arrayList.add(new h8c(this.c, TLObject.FLAG_23, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.Gi));
        arrayList.add(new h8c(this.d, 4, new Class[]{ip5.class}, new String[]{"textView"}, (Drawable[]) null, (g8c) null, d7c.Ji));
        arrayList.add(new h8c(this.d, 4, new Class[]{ip5.class}, new String[]{"checkBox"}, (Drawable[]) null, (g8c) null, d7c.c7));
        arrayList.add(new h8c(this.d, 4, new Class[]{ip5.class}, new String[]{"checkBox"}, (Drawable[]) null, (g8c) null, d7c.d7));
        arrayList.add(new h8c(this.d, 4, new Class[]{ip5.class}, new String[]{"checkBox"}, (Drawable[]) null, (g8c) null, d7c.e7));
        arrayList.add(new h8c(this.b, 0, new Class[]{hp5.class}, (Paint) null, (Drawable[]) null, (g8c) null, d7c.Li));
        arrayList.add(new h8c(this.b, 0, new Class[]{hp5.class}, (Paint) null, (Drawable[]) null, (g8c) null, d7c.Mi));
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
    public final void h0() {
        long j;
        int childCount = this.d.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.d.getChildAt(i);
            if (childAt instanceof ip5) {
                ip5 ip5Var = (ip5) childAt;
                Object object = ip5Var.getObject();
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
                    ip5Var.c(this.S.h(j) >= 0, true);
                    ip5Var.setCheckBoxEnabled(true);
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
    public final void i0(Context context, View view, int i) {
        long j;
        boolean z;
        jv6 jv6Var = this.S;
        if (view instanceof ip5) {
            ip5 ip5Var = (ip5) view;
            Object object = ip5Var.getObject();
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
                    dl2 dl2Var = ip5Var.d;
                    z = dl2Var == null ? dl2Var.a.q : ip5Var.L;
                    int i3 = this.O;
                    if (z) {
                        this.O = i3 | i2;
                    } else {
                        this.O = i3 & (~i2);
                    }
                } else {
                    if (this.N) {
                        if (i == 1) {
                            int i4 = cq7.A5;
                            i2 = 1;
                            j = Long.MIN_VALUE;
                        } else if (i == 2) {
                            int i5 = cq7.A5;
                            i2 = 2;
                        } else if (i == 3) {
                            int i6 = cq7.A5;
                            j = -9223372036854775806L;
                            i2 = 4;
                        } else if (i == 4) {
                            int i7 = cq7.A5;
                            j = -9223372036854775805L;
                        } else {
                            int i8 = cq7.A5;
                            i2 = 16;
                            j = -9223372036854775804L;
                        }
                    } else if (i == 1) {
                        int i9 = cq7.A5;
                        i2 = 32;
                        j = -9223372036854775803L;
                    } else if (i == 2) {
                        int i10 = cq7.A5;
                        i2 = 64;
                        j = -9223372036854775802L;
                    } else {
                        int i11 = cq7.A5;
                        i2 = 128;
                        j = -9223372036854775801L;
                    }
                    dl2 dl2Var2 = ip5Var.d;
                    if (dl2Var2 == null) {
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
                if (this.y == 1 && !fh2.y(13, chat)) {
                    bxb.v(null, 2131747933, b61.b0(this), null);
                    return;
                }
            }
            boolean z3 = jv6Var.h(j) >= 0;
            if (z3) {
                this.b.b((hp5) jv6Var.f(j));
            } else if ((!z2 && !getUserConfig().p() && this.x >= cq7.w1(this.currentAccount).r4.q1.f()) || this.x >= cq7.w1(this.currentAccount).r4.r1.f()) {
                ph6 ph6Var = new ph6(4, this.currentAccount, null, context, this);
                ph6Var.q2 = this.x;
                showDialog(ph6Var);
                return;
            } else {
                if (object instanceof TLRPC.User) {
                    cq7.w1(this.currentAccount).o4((TLRPC.User) object, !this.R, false);
                } else if (object instanceof TLRPC.Chat) {
                    cq7.w1(this.currentAccount).g4((TLRPC.Chat) object, !this.R);
                }
                hp5 hp5Var = new hp5(this.c.getContext(), object);
                this.b.a(hp5Var, true);
                hp5Var.setOnClickListener(this);
            }
            k0();
            if (this.R || this.Q) {
                cn.I3(this.c);
            } else {
                ip5Var.c(!z3, true);
            }
            if (this.c.length() > 0) {
                this.c.setText((CharSequence) null);
            }
        }
    }

    public final void j0() {
        jv6 jv6Var = this.S;
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jv6Var.m(); i++) {
            if (jv6Var.j(i) > -9223372036854775799L) {
                arrayList.add(Long.valueOf(jv6Var.j(i)));
            }
        }
        lwc lwcVar = this.n;
        if (lwcVar != null) {
            lwcVar.a(this.O, arrayList);
        }
        finishFragment();
    }

    public final void k0() {
        byte b = this.y;
        if (b == 0) {
            int f = (getUserConfig().p() ? getMessagesController().r4.r1 : getMessagesController().r4.q1).f();
            int i = this.x;
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (i == 0) {
                aVar.setSubtitle(uo6.a0("MembersCountZero", null, 2131748258, uo6.G(f, "Chats", new Object[0])));
                return;
            } else {
                aVar.setSubtitle(String.format(uo6.J0(i, "MembersCountSelected"), Integer.valueOf(this.x), Integer.valueOf(f)));
                return;
            }
        }
        if (b == 1) {
            this.actionBar.setTitle("");
            this.actionBar.setSubtitle("");
            int i2 = this.x;
            en enVar = this.I;
            if (i2 == 0) {
                enVar.getTitle().c(uo6.M0(2131745224, null), true, true);
                int i3 = this.W;
                en enVar2 = this.I;
                if (i3 > 0) {
                    enVar2.getSubtitleTextView().c(uo6.M0(2131745223, null), true, true);
                    return;
                } else {
                    enVar2.getSubtitleTextView().c(uo6.M0(2131745221, null), true, true);
                    return;
                }
            }
            kp title = enVar.getTitle();
            int i4 = this.x;
            title.setText(uo6.G(i4, "Chats", Integer.valueOf(i4)));
            int i5 = this.W;
            en enVar3 = this.I;
            if (i5 > 0) {
                enVar3.getSubtitleTextView().setText(uo6.M0(2131745222, null));
            } else {
                enVar3.getSubtitleTextView().setText(uo6.M0(2131745220, null));
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        hp5 hp5Var = (hp5) view;
        if (!hp5Var.H) {
            hp5 hp5Var2 = this.U;
            if (hp5Var2 != null) {
                hp5Var2.a();
            }
            this.U = hp5Var;
            hp5Var.b();
            return;
        }
        this.U = null;
        this.b.b(hp5Var);
        if (this.y == 2) {
            if (hp5Var.getUid() == -9223372036854775800L) {
                this.O &= -2;
            } else if (hp5Var.getUid() == -9223372036854775799L) {
                this.O &= -3;
            } else if (hp5Var.getUid() == Long.MIN_VALUE) {
                this.O &= -5;
            } else if (hp5Var.getUid() == -9223372036854775807L) {
                this.O &= -9;
            }
        } else if (hp5Var.getUid() == Long.MIN_VALUE) {
            int i = this.O;
            int i2 = cq7.A5;
            this.O = i & (-2);
        } else if (hp5Var.getUid() == -9223372036854775807L) {
            int i3 = this.O;
            int i4 = cq7.A5;
            this.O = i3 & (-3);
        } else if (hp5Var.getUid() == -9223372036854775806L) {
            int i5 = this.O;
            int i6 = cq7.A5;
            this.O = i5 & (-5);
        } else if (hp5Var.getUid() == -9223372036854775805L) {
            int i7 = this.O;
            int i8 = cq7.A5;
            this.O = i7 & (-9);
        } else if (hp5Var.getUid() == -9223372036854775804L) {
            int i9 = this.O;
            int i10 = cq7.A5;
            this.O = i9 & (-17);
        } else if (hp5Var.getUid() == -9223372036854775803L) {
            int i11 = this.O;
            int i12 = cq7.A5;
            this.O = i11 & (-33);
        } else if (hp5Var.getUid() == -9223372036854775802L) {
            int i13 = this.O;
            int i14 = cq7.A5;
            this.O = i13 & (-65);
        } else if (hp5Var.getUid() == -9223372036854775801L) {
            int i15 = this.O;
            int i16 = cq7.A5;
            this.O = i15 & (-129);
        }
        k0();
        h0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        v28.f(this.currentAccount).b(this, v28.N);
        v28.f(this.currentAccount).b(this, 2);
        v28.f(this.currentAccount).b(this, v28.T);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        v28.f(this.currentAccount).n(this, v28.N);
        v28.f(this.currentAccount).n(this, 2);
        v28.f(this.currentAccount).n(this, v28.T);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        n7 n7Var = this.c;
        if (n7Var != null) {
            n7Var.requestFocus();
        }
        cn.Z2(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            n7 n7Var = this.c;
            if (n7Var != null) {
                f8c.l(n7Var, 34, d7c.Gi, null);
                f8c.v(this.c, d7c.Hi, null);
            }
            un9 un9Var = this.d;
            if (un9Var != null) {
                un9Var.F1();
            }
            le leVar = this.a;
            if (leVar != null) {
                cn.y3(leVar, d7c.v0(null, d7c.X5, false));
            }
            if (this.b != null) {
                for (int i = 0; i < this.b.getChildCount(); i++) {
                    View childAt = this.b.getChildAt(i);
                    if (childAt instanceof hp5) {
                        childAt.invalidate();
                    }
                }
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    public void setContainerHeight(int i) {
        this.H = i;
        owc owcVar = this.b;
        if (owcVar != null) {
            owcVar.requestLayout();
        }
    }
}
