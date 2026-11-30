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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public class UsersSelectActivity extends org.telegram.ui.ActionBar.e implements hq7, View.OnClickListener {
    public int E;
    public jl F;
    public boolean G;
    public boolean H;
    public boolean I;
    public boolean J;
    public final boolean K;
    public int L;
    public final ArrayList M;
    public boolean N;
    public boolean O;
    public ik6 P;
    public ArrayList Q;
    public bf5 R;
    public int S;
    public int T;
    public yc a;
    public agc b;
    public l7 c;
    public ra9 d;
    public ul4 e;
    public qe5 f;
    public zfc h;
    public xfc n;
    public br4 r;
    public FrameLayout.LayoutParams s;
    public boolean w;
    public int x;
    public byte y;

    public UsersSelectActivity(int i, ArrayList arrayList, boolean z) {
        super(null);
        this.P = new ik6();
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
    public final void Z() {
        long j;
        int childCount = this.d.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.d.getChildAt(i);
            if (childAt instanceof df5) {
                df5 df5Var = (df5) childAt;
                Object object = df5Var.getObject();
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
                    df5Var.c(this.P.h(j) >= 0, true);
                    df5Var.setCheckBoxEnabled(true);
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
    public final void a0(Context context, View view, int i) {
        long j;
        boolean z;
        ik6 ik6Var = this.P;
        if (view instanceof df5) {
            df5 df5Var = (df5) view;
            Object object = df5Var.getObject();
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
                    yg2 yg2Var = df5Var.d;
                    z = yg2Var == null ? yg2Var.a.q : df5Var.I;
                    int i3 = this.L;
                    if (z) {
                        this.L = i3 | i2;
                    } else {
                        this.L = i3 & (~i2);
                    }
                } else {
                    if (this.K) {
                        if (i == 1) {
                            int i4 = ef7.s5;
                            i2 = 1;
                            j = Long.MIN_VALUE;
                        } else if (i == 2) {
                            int i5 = ef7.s5;
                            i2 = 2;
                        } else if (i == 3) {
                            int i6 = ef7.s5;
                            j = -9223372036854775806L;
                            i2 = 4;
                        } else if (i == 4) {
                            int i7 = ef7.s5;
                            j = -9223372036854775805L;
                        } else {
                            int i8 = ef7.s5;
                            i2 = 16;
                            j = -9223372036854775804L;
                        }
                    } else if (i == 1) {
                        int i9 = ef7.s5;
                        i2 = 32;
                        j = -9223372036854775803L;
                    } else if (i == 2) {
                        int i10 = ef7.s5;
                        i2 = 64;
                        j = -9223372036854775802L;
                    } else {
                        int i11 = ef7.s5;
                        i2 = 128;
                        j = -9223372036854775801L;
                    }
                    yg2 yg2Var2 = df5Var.d;
                    if (yg2Var2 == null) {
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
                if (this.y == 1 && !gd2.y(13, chat)) {
                    irb.y(null, 2131748045, e31.b0(this), null);
                    return;
                }
            }
            boolean z3 = ik6Var.h(j) >= 0;
            if (z3) {
                this.b.b((bf5) ik6Var.f(j));
            } else if ((!z2 && !getUserConfig().p() && this.x >= ef7.s1(this.currentAccount).l4.k1.f()) || this.x >= ef7.s1(this.currentAccount).l4.l1.f()) {
                s66 s66Var = new s66(4, this.currentAccount, null, context, this);
                s66Var.r2 = this.x;
                showDialog(s66Var);
                return;
            } else {
                if (object instanceof TLRPC.User) {
                    ef7.s1(this.currentAccount).i4((TLRPC.User) object, !this.O, false);
                } else if (object instanceof TLRPC.Chat) {
                    ef7.s1(this.currentAccount).a4((TLRPC.Chat) object, !this.O);
                }
                bf5 bf5Var = new bf5(this.c.getContext(), object);
                this.b.a(bf5Var, true);
                bf5Var.setOnClickListener(this);
            }
            c0();
            if (this.O || this.N) {
                hl.F3(this.c);
            } else {
                df5Var.c(!z3, true);
            }
            if (this.c.length() > 0) {
                this.c.setText((CharSequence) null);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(xrb.T7));
        hashSet.add(Integer.valueOf(xrb.Si));
        hashSet.add(Integer.valueOf(xrb.U7));
        hashSet.add(Integer.valueOf(xrb.S7));
        hashSet.add(Integer.valueOf(xrb.R7));
        hashSet.add(Integer.valueOf(xrb.Q7));
        hashSet.add(Integer.valueOf(xrb.P7));
        hashSet.add(Integer.valueOf(xrb.O7));
        hashSet.add(Integer.valueOf(xrb.J7));
        hashSet.add(Integer.valueOf(xrb.y6));
        hashSet.add(Integer.valueOf(xrb.n6));
        hashSet.add(Integer.valueOf(xrb.e7));
        hashSet.add(Integer.valueOf(xrb.f7));
        hashSet.add(Integer.valueOf(xrb.d7));
        hashSet.add(Integer.valueOf(xrb.i6));
        hashSet.add(Integer.valueOf(xrb.t8));
        hashSet.add(Integer.valueOf(xrb.A8));
        hashSet.add(Integer.valueOf(xrb.v8));
        hashSet.add(Integer.valueOf(xrb.s8));
        hashSet.add(Integer.valueOf(xrb.d6));
    }

    public final void b0() {
        ik6 ik6Var = this.P;
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < ik6Var.m(); i++) {
            if (ik6Var.j(i) > -9223372036854775799L) {
                arrayList.add(Long.valueOf(ik6Var.j(i)));
            }
        }
        xfc xfcVar = this.n;
        if (xfcVar != null) {
            xfcVar.a(this.L, arrayList);
        }
        finishFragment();
    }

    public final void c0() {
        byte b = this.y;
        if (b == 0) {
            int f = (getUserConfig().p() ? getMessagesController().l4.l1 : getMessagesController().l4.k1).f();
            int i = this.x;
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (i == 0) {
                aVar.setSubtitle(xd6.a0("MembersCountZero", null, 2131748365, xd6.G(f, "Chats", new Object[0])));
                return;
            } else {
                aVar.setSubtitle(String.format(xd6.J0(i, "MembersCountSelected"), Integer.valueOf(this.x), Integer.valueOf(f)));
                return;
            }
        }
        if (b == 1) {
            this.actionBar.setTitle("");
            this.actionBar.setSubtitle("");
            int i2 = this.x;
            jl jlVar = this.F;
            if (i2 == 0) {
                jlVar.getTitle().c(xd6.M0(2131745388, null), true, true);
                int i3 = this.T;
                jl jlVar2 = this.F;
                if (i3 > 0) {
                    jlVar2.getSubtitleTextView().c(xd6.M0(2131745387, null), true, true);
                    return;
                } else {
                    jlVar2.getSubtitleTextView().c(xd6.M0(2131745385, null), true, true);
                    return;
                }
            }
            in title = jlVar.getTitle();
            int i4 = this.x;
            title.setText(xd6.G(i4, "Chats", Integer.valueOf(i4)));
            int i5 = this.T;
            jl jlVar3 = this.F;
            if (i5 > 0) {
                jlVar3.getSubtitleTextView().setText(xd6.M0(2131745386, null));
            } else {
                jlVar3.getSubtitleTextView().setText(xd6.M0(2131745384, null));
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
        trb trbVar = null;
        this.R = null;
        int i2 = 1;
        if (this.y == 1) {
            Activity parentActivity = getParentActivity();
            jl jlVar = new jl(parentActivity);
            jlVar.a = true;
            jlVar.b = hl.M(8.0f);
            in inVar = new in(parentActivity, true, true, true);
            jlVar.c = inVar;
            int i3 = xrb.A8;
            vsb.U(inVar, i3, null);
            inVar.setTextSize(hl.M(18.0f));
            inVar.setGravity(3);
            inVar.setTypeface(hl.o());
            inVar.setPadding(0, hl.M(6.0f), 0, hl.M(12.0f));
            jlVar.addView(inVar);
            in inVar2 = new in(parentActivity, true, true, true);
            jlVar.d = inVar2;
            inVar2.setTag(Integer.valueOf(xrb.B8));
            vsb.U(inVar2, i3, null);
            inVar2.setTextSize(hl.M(14.0f));
            inVar2.setGravity(3);
            inVar2.setPadding(0, 0, hl.M(10.0f), 0);
            jlVar.addView(inVar2);
            inVar.getDrawable().K = true;
            inVar2.getDrawable().K = true;
            v43 v43Var = v43.f;
            inVar.b(1.0f, 150L, v43Var);
            inVar2.b(1.0f, 150L, v43Var);
            jlVar.setClipChildren(false);
            this.F = jlVar;
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            boolean z = xd6.a0;
            aVar.addView(jlVar, rwe.d(-1, -1.0f, 0, z ? 0.0f : 64.0f, 0.0f, z ? 64.0f : 0.0f, 0.0f));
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
                aVar2.setTitle(xd6.M0(2131750762, null));
            } else {
                aVar2.setTitle(xd6.M0(2131750686, null));
            }
        } else if (b2 == 1) {
            c0();
        }
        this.actionBar.setActionBarMenuOnItemClick(new fr8(this, (byte) 27));
        s8 s8Var = new s8(this, context, b3);
        this.fragmentView = s8Var;
        yc ycVar = new yc(this, context, (byte) 6);
        this.a = ycVar;
        ycVar.setVerticalScrollBarEnabled(false);
        hl.v3(this.a, xrb.w0(null, xrb.d6, false));
        s8Var.addView(this.a);
        agc agcVar = new agc(this, context);
        this.b = agcVar;
        this.a.addView(agcVar, rwe.c(-2.0f, -1));
        this.b.setOnClickListener(new View.OnClickListener(this) { // from class: wfc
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
                        hl.F3(usersSelectActivity.c);
                        break;
                    default:
                        usersSelectActivity.b0();
                        break;
                }
            }
        });
        l7 l7Var = new l7((byte) 9, context, this);
        this.c = l7Var;
        l7Var.setTextSize(1, 16.0f);
        vsb.A(this.c, xrb.Oi, null);
        vsb.X(this.c, xrb.G6, null);
        vsb.v(this.c, xrb.Pi, null);
        this.c.setCursorWidth(1.5f);
        l7 l7Var2 = this.c;
        l7Var2.setInputType(l7Var2.getInputType() | lq7.F2);
        this.c.setSingleLine(true);
        this.c.setBackgroundDrawable(null);
        this.c.setVerticalScrollBarEnabled(false);
        this.c.setHorizontalScrollBarEnabled(false);
        this.c.setTextIsSelectable(false);
        this.c.setPadding(0, 0, 0, 0);
        this.c.setImeOptions(268435462);
        byte b4 = 16;
        this.c.setGravity((xd6.a0 ? 5 : 3) | 16);
        this.b.addView(this.c);
        this.c.setHintText(xd6.M0(2131745488, null));
        this.c.setCustomSelectionActionModeCallback(new w18((byte) 4));
        final byte b5 = 1;
        this.c.setOnKeyListener(new le5(this, b5));
        this.c.addTextChangedListener(new xj6(this, (byte) 23));
        ul4 ul4Var = new ul4(context, null);
        this.e = ul4Var;
        ul4Var.setViewType(10);
        ul4 ul4Var2 = this.e;
        ul4Var2.x = false;
        ul4Var2.setItemsCount(3);
        ul4 ul4Var3 = this.e;
        int i4 = xrb.G8;
        int i5 = xrb.i6;
        ul4Var3.e(i4, i5, i5);
        s8Var.addView(this.e);
        qe5 qe5Var = new qe5(context, this.e, i2, trbVar, (byte) 2);
        this.f = qe5Var;
        qe5Var.e(wv2.r(this.currentAccount).y(), true);
        this.f.d.setText(xd6.M0(2131747946, null));
        s8Var.addView(this.f);
        e76 e76Var = new e76(1, false);
        ra9 ra9Var = new ra9(context, null);
        this.d = ra9Var;
        ra9Var.setFastScrollEnabled(0);
        this.d.setEmptyView(this.f);
        ra9 ra9Var2 = this.d;
        zfc zfcVar = new zfc(this, context);
        this.h = zfcVar;
        ra9Var2.setAdapter(zfcVar);
        this.d.setLayoutManager(e76Var);
        this.d.setVerticalScrollBarEnabled(false);
        this.d.setVerticalScrollbarPosition(xd6.a0 ? 1 : 2);
        this.d.i(new dr1(b4));
        s8Var.addView(this.d);
        this.d.setOnItemClickListener(new l0(this, context, (byte) 24));
        this.d.setOnScrollListener(new c8b(this, (byte) 8));
        this.s = br4.b();
        br4 br4Var = new br4(this.resourceProvider, context, false);
        this.r = br4Var;
        br4Var.setImageResource(R.drawable.floating_check);
        s8Var.addView(this.r, this.s);
        this.r.setOnClickListener(new View.OnClickListener(this) { // from class: wfc
            public final /* synthetic */ UsersSelectActivity b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b42 = b5;
                UsersSelectActivity usersSelectActivity = this.b;
                switch (b42) {
                    case 0:
                        usersSelectActivity.c.clearFocus();
                        usersSelectActivity.c.requestFocus();
                        hl.F3(usersSelectActivity.c);
                        break;
                    default:
                        usersSelectActivity.b0();
                        break;
                }
            }
        });
        this.r.setContentDescription(xd6.M0(2131747973, null));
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
                    int i8 = ef7.s5;
                    i = 1;
                    str = "contacts";
                } else if (i7 == 2) {
                    int i9 = ef7.s5;
                    i = 2;
                } else if (i7 == 3) {
                    int i10 = ef7.s5;
                    str = "groups";
                    i = 4;
                } else if (i7 == 4) {
                    int i11 = ef7.s5;
                    str = "channels";
                    i = 8;
                } else {
                    int i12 = ef7.s5;
                    str = "bots";
                    i = 16;
                }
            } else if (i7 == 1) {
                int i13 = ef7.s5;
                str = "muted";
                i = 32;
            } else if (i7 == 2) {
                int i14 = ef7.s5;
                str = "read";
                i = 64;
            } else {
                int i15 = ef7.s5;
                str = "archived";
                i = 128;
            }
            if ((this.L & i) != 0) {
                bf5 bf5Var = new bf5(this.c.getContext(), str);
                this.b.a(bf5Var, false);
                bf5Var.setOnClickListener(this);
            }
        }
        ArrayList arrayList = this.M;
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i16 = 0; i16 < size; i16++) {
                Long l = (Long) arrayList.get(i16);
                Object X1 = l.longValue() > 0 ? getMessagesController().X1(l) : getMessagesController().M0(Long.valueOf(-l.longValue()));
                if (X1 != null) {
                    bf5 bf5Var2 = new bf5(this.c.getContext(), X1);
                    this.b.a(bf5Var2, false);
                    bf5Var2.setOnClickListener(this);
                }
            }
        }
        c0();
        return this.fragmentView;
    }

    @Override // hq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == lq7.N) {
            qe5 qe5Var = this.f;
            if (qe5Var != null) {
                qe5Var.e(false, true);
            }
            zfc zfcVar = this.h;
            if (zfcVar != null) {
                zfcVar.f();
                return;
            }
            return;
        }
        if (i != 2) {
            if (i == lq7.R) {
                removeSelfFromStack();
            }
        } else if (this.d != null) {
            int intValue = ((Integer) objArr[0]).intValue();
            int childCount = this.d.getChildCount();
            int i3 = ef7.s5;
            if ((intValue & 2) == 0 && (intValue & 1) == 0 && (intValue & 4) == 0) {
                return;
            }
            for (int i4 = 0; i4 < childCount; i4++) {
                View childAt = this.d.getChildAt(i4);
                if (childAt instanceof df5) {
                    ((df5) childAt).f(intValue);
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
        arrayList.add(new xsb(this.a, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.d6));
        arrayList.add(new xsb(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.l7));
        arrayList.add(new xsb(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.m7));
        arrayList.add(new xsb(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.n7));
        arrayList.add(new xsb(this.f, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.c7));
        arrayList.add(new xsb(this.f, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.h6));
        arrayList.add(new xsb(this.c, TLObject.FLAG_23, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.Oi));
        arrayList.add(new xsb(this.d, 4, new Class[]{df5.class}, new String[]{"textView"}, (Drawable[]) null, (wsb) null, xrb.Ri));
        arrayList.add(new xsb(this.d, 4, new Class[]{df5.class}, new String[]{"checkBox"}, (Drawable[]) null, (wsb) null, xrb.i7));
        arrayList.add(new xsb(this.d, 4, new Class[]{df5.class}, new String[]{"checkBox"}, (Drawable[]) null, (wsb) null, xrb.j7));
        arrayList.add(new xsb(this.d, 4, new Class[]{df5.class}, new String[]{"checkBox"}, (Drawable[]) null, (wsb) null, xrb.k7));
        arrayList.add(new xsb(this.b, 0, new Class[]{bf5.class}, (Paint) null, (Drawable[]) null, (wsb) null, xrb.Ti));
        arrayList.add(new xsb(this.b, 0, new Class[]{bf5.class}, (Paint) null, (Drawable[]) null, (wsb) null, xrb.Ui));
        return arrayList;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        bf5 bf5Var = (bf5) view;
        if (!bf5Var.E) {
            bf5 bf5Var2 = this.R;
            if (bf5Var2 != null) {
                bf5Var2.a();
            }
            this.R = bf5Var;
            bf5Var.b();
            return;
        }
        this.R = null;
        this.b.b(bf5Var);
        if (this.y == 2) {
            if (bf5Var.getUid() == -9223372036854775800L) {
                this.L &= -2;
            } else if (bf5Var.getUid() == -9223372036854775799L) {
                this.L &= -3;
            } else if (bf5Var.getUid() == Long.MIN_VALUE) {
                this.L &= -5;
            } else if (bf5Var.getUid() == -9223372036854775807L) {
                this.L &= -9;
            }
        } else if (bf5Var.getUid() == Long.MIN_VALUE) {
            int i = this.L;
            int i2 = ef7.s5;
            this.L = i & (-2);
        } else if (bf5Var.getUid() == -9223372036854775807L) {
            int i3 = this.L;
            int i4 = ef7.s5;
            this.L = i3 & (-3);
        } else if (bf5Var.getUid() == -9223372036854775806L) {
            int i5 = this.L;
            int i6 = ef7.s5;
            this.L = i5 & (-5);
        } else if (bf5Var.getUid() == -9223372036854775805L) {
            int i7 = this.L;
            int i8 = ef7.s5;
            this.L = i7 & (-9);
        } else if (bf5Var.getUid() == -9223372036854775804L) {
            int i9 = this.L;
            int i10 = ef7.s5;
            this.L = i9 & (-17);
        } else if (bf5Var.getUid() == -9223372036854775803L) {
            int i11 = this.L;
            int i12 = ef7.s5;
            this.L = i11 & (-33);
        } else if (bf5Var.getUid() == -9223372036854775802L) {
            int i13 = this.L;
            int i14 = ef7.s5;
            this.L = i13 & (-65);
        } else if (bf5Var.getUid() == -9223372036854775801L) {
            int i15 = this.L;
            int i16 = ef7.s5;
            this.L = i15 & (-129);
        }
        c0();
        Z();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        lq7.f(this.currentAccount).b(this, lq7.N);
        lq7.f(this.currentAccount).b(this, 2);
        lq7.f(this.currentAccount).b(this, lq7.R);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        lq7.f(this.currentAccount).n(this, lq7.N);
        lq7.f(this.currentAccount).n(this, 2);
        lq7.f(this.currentAccount).n(this, lq7.R);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        l7 l7Var = this.c;
        if (l7Var != null) {
            l7Var.requestFocus();
        }
        hl.W2(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            l7 l7Var = this.c;
            if (l7Var != null) {
                vsb.l(l7Var, 34, xrb.Oi, null);
                vsb.v(this.c, xrb.Pi, null);
            }
            ra9 ra9Var = this.d;
            if (ra9Var != null) {
                ra9Var.A1();
            }
            yc ycVar = this.a;
            if (ycVar != null) {
                hl.v3(ycVar, xrb.w0(null, xrb.d6, false));
            }
            if (this.b != null) {
                for (int i = 0; i < this.b.getChildCount(); i++) {
                    View childAt = this.b.getChildAt(i);
                    if (childAt instanceof bf5) {
                        childAt.invalidate();
                    }
                }
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    public void setContainerHeight(int i) {
        this.E = i;
        agc agcVar = this.b;
        if (agcVar != null) {
            agcVar.requestLayout();
        }
    }
}
