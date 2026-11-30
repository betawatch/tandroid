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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public class UsersSelectActivity extends org.telegram.ui.ActionBar.e implements ap7, View.OnClickListener {
    public int E;
    public il F;
    public boolean G;
    public boolean H;
    public boolean I;
    public boolean J;
    public final boolean K;
    public int L;
    public final ArrayList M;
    public boolean N;
    public boolean O;
    public ej6 P;
    public ArrayList Q;
    public xd5 R;
    public int S;
    public int T;
    public xc a;
    public tec b;
    public l7 c;
    public l99 d;
    public pl4 e;
    public md5 f;
    public sec h;
    public qec n;
    public wq4 r;
    public FrameLayout.LayoutParams s;
    public boolean w;
    public int x;
    public byte y;

    public UsersSelectActivity(int i, ArrayList arrayList, boolean z) {
        super(null);
        this.P = new ej6();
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
    public final void Y() {
        long j;
        int childCount = this.d.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.d.getChildAt(i);
            if (childAt instanceof zd5) {
                zd5 zd5Var = (zd5) childAt;
                Object object = zd5Var.getObject();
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
                    zd5Var.c(this.P.h(j) >= 0, true);
                    zd5Var.setCheckBoxEnabled(true);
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
    public final void Z(Context context, View view, int i) {
        long j;
        boolean z;
        ej6 ej6Var = this.P;
        if (view instanceof zd5) {
            zd5 zd5Var = (zd5) view;
            Object object = zd5Var.getObject();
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
                    xg2 xg2Var = zd5Var.d;
                    z = xg2Var == null ? xg2Var.a.q : zd5Var.I;
                    int i3 = this.L;
                    if (z) {
                        this.L = i3 | i2;
                    } else {
                        this.L = i3 & (~i2);
                    }
                } else {
                    if (this.K) {
                        if (i == 1) {
                            int i4 = ce7.s5;
                            i2 = 1;
                            j = Long.MIN_VALUE;
                        } else if (i == 2) {
                            int i5 = ce7.s5;
                            i2 = 2;
                        } else if (i == 3) {
                            int i6 = ce7.s5;
                            j = -9223372036854775806L;
                            i2 = 4;
                        } else if (i == 4) {
                            int i7 = ce7.s5;
                            j = -9223372036854775805L;
                        } else {
                            int i8 = ce7.s5;
                            i2 = 16;
                            j = -9223372036854775804L;
                        }
                    } else if (i == 1) {
                        int i9 = ce7.s5;
                        i2 = 32;
                        j = -9223372036854775803L;
                    } else if (i == 2) {
                        int i10 = ce7.s5;
                        i2 = 64;
                        j = -9223372036854775802L;
                    } else {
                        int i11 = ce7.s5;
                        i2 = 128;
                        j = -9223372036854775801L;
                    }
                    xg2 xg2Var2 = zd5Var.d;
                    if (xg2Var2 == null) {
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
                if (this.y == 1 && !fd2.y(13, chat)) {
                    mqb.x(null, 2131748045, e31.b0(this), null);
                    return;
                }
            }
            boolean z3 = ej6Var.h(j) >= 0;
            if (z3) {
                this.b.b((xd5) ej6Var.f(j));
            } else if ((!z2 && !getUserConfig().p() && this.x >= ce7.s1(this.currentAccount).l4.j1.f()) || this.x >= ce7.s1(this.currentAccount).l4.k1.f()) {
                o56 o56Var = new o56(4, this.currentAccount, null, context, this);
                o56Var.r2 = this.x;
                showDialog(o56Var);
                return;
            } else {
                if (object instanceof TLRPC.User) {
                    ce7.s1(this.currentAccount).i4((TLRPC.User) object, !this.O, false);
                } else if (object instanceof TLRPC.Chat) {
                    ce7.s1(this.currentAccount).a4((TLRPC.Chat) object, !this.O);
                }
                xd5 xd5Var = new xd5(this.c.getContext(), object);
                this.b.a(xd5Var, true);
                xd5Var.setOnClickListener(this);
            }
            b0();
            if (this.O || this.N) {
                gl.F3(this.c);
            } else {
                zd5Var.c(!z3, true);
            }
            if (this.c.length() > 0) {
                this.c.setText((CharSequence) null);
            }
        }
    }

    public final void a0() {
        ej6 ej6Var = this.P;
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < ej6Var.m(); i++) {
            if (ej6Var.j(i) > -9223372036854775799L) {
                arrayList.add(Long.valueOf(ej6Var.j(i)));
            }
        }
        qec qecVar = this.n;
        if (qecVar != null) {
            qecVar.a(this.L, arrayList);
        }
        finishFragment();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(pqb.T7));
        hashSet.add(Integer.valueOf(pqb.Si));
        hashSet.add(Integer.valueOf(pqb.U7));
        hashSet.add(Integer.valueOf(pqb.S7));
        hashSet.add(Integer.valueOf(pqb.R7));
        hashSet.add(Integer.valueOf(pqb.Q7));
        hashSet.add(Integer.valueOf(pqb.P7));
        hashSet.add(Integer.valueOf(pqb.O7));
        hashSet.add(Integer.valueOf(pqb.J7));
        hashSet.add(Integer.valueOf(pqb.y6));
        hashSet.add(Integer.valueOf(pqb.n6));
        hashSet.add(Integer.valueOf(pqb.e7));
        hashSet.add(Integer.valueOf(pqb.f7));
        hashSet.add(Integer.valueOf(pqb.d7));
        hashSet.add(Integer.valueOf(pqb.i6));
        hashSet.add(Integer.valueOf(pqb.t8));
        hashSet.add(Integer.valueOf(pqb.A8));
        hashSet.add(Integer.valueOf(pqb.v8));
        hashSet.add(Integer.valueOf(pqb.s8));
        hashSet.add(Integer.valueOf(pqb.d6));
    }

    public final void b0() {
        byte b = this.y;
        if (b == 0) {
            int f = (getUserConfig().p() ? getMessagesController().l4.k1 : getMessagesController().l4.j1).f();
            int i = this.x;
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (i == 0) {
                aVar.setSubtitle(sc6.a0("MembersCountZero", null, 2131748365, sc6.G(f, "Chats", new Object[0])));
                return;
            } else {
                aVar.setSubtitle(String.format(sc6.J0(i, "MembersCountSelected"), Integer.valueOf(this.x), Integer.valueOf(f)));
                return;
            }
        }
        if (b == 1) {
            this.actionBar.setTitle("");
            this.actionBar.setSubtitle("");
            int i2 = this.x;
            il ilVar = this.F;
            if (i2 == 0) {
                ilVar.getTitle().c(sc6.M0(2131745388, null), true, true);
                int i3 = this.T;
                il ilVar2 = this.F;
                if (i3 > 0) {
                    ilVar2.getSubtitleTextView().c(sc6.M0(2131745387, null), true, true);
                    return;
                } else {
                    ilVar2.getSubtitleTextView().c(sc6.M0(2131745385, null), true, true);
                    return;
                }
            }
            hn title = ilVar.getTitle();
            int i4 = this.x;
            title.setText(sc6.G(i4, "Chats", Integer.valueOf(i4)));
            int i5 = this.T;
            il ilVar3 = this.F;
            if (i5 > 0) {
                ilVar3.getSubtitleTextView().setText(sc6.M0(2131745386, null));
            } else {
                ilVar3.getSubtitleTextView().setText(sc6.M0(2131745384, null));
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
        kqb kqbVar = null;
        this.R = null;
        int i2 = 1;
        if (this.y == 1) {
            Activity parentActivity = getParentActivity();
            il ilVar = new il(parentActivity);
            ilVar.a = true;
            ilVar.b = gl.M(8.0f);
            hn hnVar = new hn(parentActivity, true, true, true);
            ilVar.c = hnVar;
            int i3 = pqb.A8;
            nrb.U(hnVar, i3, null);
            hnVar.setTextSize(gl.M(18.0f));
            hnVar.setGravity(3);
            hnVar.setTypeface(gl.o());
            hnVar.setPadding(0, gl.M(6.0f), 0, gl.M(12.0f));
            ilVar.addView(hnVar);
            hn hnVar2 = new hn(parentActivity, true, true, true);
            ilVar.d = hnVar2;
            hnVar2.setTag(Integer.valueOf(pqb.B8));
            nrb.U(hnVar2, i3, null);
            hnVar2.setTextSize(gl.M(14.0f));
            hnVar2.setGravity(3);
            hnVar2.setPadding(0, 0, gl.M(10.0f), 0);
            ilVar.addView(hnVar2);
            hnVar.getDrawable().K = true;
            hnVar2.getDrawable().K = true;
            t43 t43Var = t43.f;
            hnVar.b(1.0f, 150L, t43Var);
            hnVar2.b(1.0f, 150L, t43Var);
            ilVar.setClipChildren(false);
            this.F = ilVar;
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            boolean z = sc6.a0;
            aVar.addView(ilVar, que.d(-1, -1.0f, 0, z ? 0.0f : 64.0f, 0.0f, z ? 64.0f : 0.0f, 0.0f));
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
                aVar2.setTitle(sc6.M0(2131750762, null));
            } else {
                aVar2.setTitle(sc6.M0(2131750686, null));
            }
        } else if (b2 == 1) {
            b0();
        }
        this.actionBar.setActionBarMenuOnItemClick(new xp8(this, (byte) 27));
        s8 s8Var = new s8(this, context, b3);
        this.fragmentView = s8Var;
        xc xcVar = new xc(this, context, (byte) 6);
        this.a = xcVar;
        xcVar.setVerticalScrollBarEnabled(false);
        gl.v3(this.a, pqb.w0(null, pqb.d6, false));
        s8Var.addView(this.a);
        tec tecVar = new tec(this, context);
        this.b = tecVar;
        this.a.addView(tecVar, que.c(-2.0f, -1));
        this.b.setOnClickListener(new View.OnClickListener(this) { // from class: pec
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
                        gl.F3(usersSelectActivity.c);
                        break;
                    default:
                        usersSelectActivity.a0();
                        break;
                }
            }
        });
        l7 l7Var = new l7((byte) 9, context, this);
        this.c = l7Var;
        l7Var.setTextSize(1, 16.0f);
        nrb.A(this.c, pqb.Oi, null);
        nrb.X(this.c, pqb.G6, null);
        nrb.v(this.c, pqb.Pi, null);
        this.c.setCursorWidth(1.5f);
        l7 l7Var2 = this.c;
        l7Var2.setInputType(l7Var2.getInputType() | ep7.F2);
        this.c.setSingleLine(true);
        this.c.setBackgroundDrawable(null);
        this.c.setVerticalScrollBarEnabled(false);
        this.c.setHorizontalScrollBarEnabled(false);
        this.c.setTextIsSelectable(false);
        this.c.setPadding(0, 0, 0, 0);
        this.c.setImeOptions(268435462);
        byte b4 = 16;
        this.c.setGravity((sc6.a0 ? 5 : 3) | 16);
        this.b.addView(this.c);
        this.c.setHintText(sc6.M0(2131745488, null));
        this.c.setCustomSelectionActionModeCallback(new p08((byte) 4));
        final byte b5 = 1;
        this.c.setOnKeyListener(new hd5(this, b5));
        this.c.addTextChangedListener(new si6(this, (byte) 23));
        pl4 pl4Var = new pl4(context, null);
        this.e = pl4Var;
        pl4Var.setViewType(10);
        pl4 pl4Var2 = this.e;
        pl4Var2.x = false;
        pl4Var2.setItemsCount(3);
        pl4 pl4Var3 = this.e;
        int i4 = pqb.G8;
        int i5 = pqb.i6;
        pl4Var3.e(i4, i5, i5);
        s8Var.addView(this.e);
        md5 md5Var = new md5(context, this.e, i2, kqbVar, (byte) 2);
        this.f = md5Var;
        md5Var.e(uv2.r(this.currentAccount).y(), true);
        this.f.d.setText(sc6.M0(2131747946, null));
        s8Var.addView(this.f);
        a66 a66Var = new a66(1, false);
        l99 l99Var = new l99(context, null);
        this.d = l99Var;
        l99Var.setFastScrollEnabled(0);
        this.d.setEmptyView(this.f);
        l99 l99Var2 = this.d;
        sec secVar = new sec(this, context);
        this.h = secVar;
        l99Var2.setAdapter(secVar);
        this.d.setLayoutManager(a66Var);
        this.d.setVerticalScrollBarEnabled(false);
        this.d.setVerticalScrollbarPosition(sc6.a0 ? 1 : 2);
        this.d.i(new dr1(b4));
        s8Var.addView(this.d);
        this.d.setOnItemClickListener(new l0(this, context, (byte) 24));
        this.d.setOnScrollListener(new v6b(this, (byte) 8));
        this.s = wq4.b();
        wq4 wq4Var = new wq4(this.resourceProvider, context, false);
        this.r = wq4Var;
        wq4Var.setImageResource(R.drawable.floating_check);
        s8Var.addView(this.r, this.s);
        this.r.setOnClickListener(new View.OnClickListener(this) { // from class: pec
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
                        gl.F3(usersSelectActivity.c);
                        break;
                    default:
                        usersSelectActivity.a0();
                        break;
                }
            }
        });
        this.r.setContentDescription(sc6.M0(2131747973, null));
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
                    int i8 = ce7.s5;
                    i = 1;
                    str = "contacts";
                } else if (i7 == 2) {
                    int i9 = ce7.s5;
                    i = 2;
                } else if (i7 == 3) {
                    int i10 = ce7.s5;
                    str = "groups";
                    i = 4;
                } else if (i7 == 4) {
                    int i11 = ce7.s5;
                    str = "channels";
                    i = 8;
                } else {
                    int i12 = ce7.s5;
                    str = "bots";
                    i = 16;
                }
            } else if (i7 == 1) {
                int i13 = ce7.s5;
                str = "muted";
                i = 32;
            } else if (i7 == 2) {
                int i14 = ce7.s5;
                str = "read";
                i = 64;
            } else {
                int i15 = ce7.s5;
                str = "archived";
                i = 128;
            }
            if ((this.L & i) != 0) {
                xd5 xd5Var = new xd5(this.c.getContext(), str);
                this.b.a(xd5Var, false);
                xd5Var.setOnClickListener(this);
            }
        }
        ArrayList arrayList = this.M;
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i16 = 0; i16 < size; i16++) {
                Long l = (Long) arrayList.get(i16);
                Object X1 = l.longValue() > 0 ? getMessagesController().X1(l) : getMessagesController().M0(Long.valueOf(-l.longValue()));
                if (X1 != null) {
                    xd5 xd5Var2 = new xd5(this.c.getContext(), X1);
                    this.b.a(xd5Var2, false);
                    xd5Var2.setOnClickListener(this);
                }
            }
        }
        b0();
        return this.fragmentView;
    }

    @Override // ap7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ep7.N) {
            md5 md5Var = this.f;
            if (md5Var != null) {
                md5Var.e(false, true);
            }
            sec secVar = this.h;
            if (secVar != null) {
                secVar.f();
                return;
            }
            return;
        }
        if (i != 2) {
            if (i == ep7.R) {
                removeSelfFromStack();
            }
        } else if (this.d != null) {
            int intValue = ((Integer) objArr[0]).intValue();
            int childCount = this.d.getChildCount();
            int i3 = ce7.s5;
            if ((intValue & 2) == 0 && (intValue & 1) == 0 && (intValue & 4) == 0) {
                return;
            }
            for (int i4 = 0; i4 < childCount; i4++) {
                View childAt = this.d.getChildAt(i4);
                if (childAt instanceof zd5) {
                    ((zd5) childAt).f(intValue);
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
        arrayList.add(new prb(this.a, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.d6));
        arrayList.add(new prb(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.l7));
        arrayList.add(new prb(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.m7));
        arrayList.add(new prb(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.n7));
        arrayList.add(new prb(this.f, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.c7));
        arrayList.add(new prb(this.f, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.h6));
        arrayList.add(new prb(this.c, TLObject.FLAG_23, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.Oi));
        arrayList.add(new prb(this.d, 4, new Class[]{zd5.class}, new String[]{"textView"}, (Drawable[]) null, (orb) null, pqb.Ri));
        arrayList.add(new prb(this.d, 4, new Class[]{zd5.class}, new String[]{"checkBox"}, (Drawable[]) null, (orb) null, pqb.i7));
        arrayList.add(new prb(this.d, 4, new Class[]{zd5.class}, new String[]{"checkBox"}, (Drawable[]) null, (orb) null, pqb.j7));
        arrayList.add(new prb(this.d, 4, new Class[]{zd5.class}, new String[]{"checkBox"}, (Drawable[]) null, (orb) null, pqb.k7));
        arrayList.add(new prb(this.b, 0, new Class[]{xd5.class}, (Paint) null, (Drawable[]) null, (orb) null, pqb.Ti));
        arrayList.add(new prb(this.b, 0, new Class[]{xd5.class}, (Paint) null, (Drawable[]) null, (orb) null, pqb.Ui));
        return arrayList;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        xd5 xd5Var = (xd5) view;
        if (!xd5Var.E) {
            xd5 xd5Var2 = this.R;
            if (xd5Var2 != null) {
                xd5Var2.a();
            }
            this.R = xd5Var;
            xd5Var.b();
            return;
        }
        this.R = null;
        this.b.b(xd5Var);
        if (this.y == 2) {
            if (xd5Var.getUid() == -9223372036854775800L) {
                this.L &= -2;
            } else if (xd5Var.getUid() == -9223372036854775799L) {
                this.L &= -3;
            } else if (xd5Var.getUid() == Long.MIN_VALUE) {
                this.L &= -5;
            } else if (xd5Var.getUid() == -9223372036854775807L) {
                this.L &= -9;
            }
        } else if (xd5Var.getUid() == Long.MIN_VALUE) {
            int i = this.L;
            int i2 = ce7.s5;
            this.L = i & (-2);
        } else if (xd5Var.getUid() == -9223372036854775807L) {
            int i3 = this.L;
            int i4 = ce7.s5;
            this.L = i3 & (-3);
        } else if (xd5Var.getUid() == -9223372036854775806L) {
            int i5 = this.L;
            int i6 = ce7.s5;
            this.L = i5 & (-5);
        } else if (xd5Var.getUid() == -9223372036854775805L) {
            int i7 = this.L;
            int i8 = ce7.s5;
            this.L = i7 & (-9);
        } else if (xd5Var.getUid() == -9223372036854775804L) {
            int i9 = this.L;
            int i10 = ce7.s5;
            this.L = i9 & (-17);
        } else if (xd5Var.getUid() == -9223372036854775803L) {
            int i11 = this.L;
            int i12 = ce7.s5;
            this.L = i11 & (-33);
        } else if (xd5Var.getUid() == -9223372036854775802L) {
            int i13 = this.L;
            int i14 = ce7.s5;
            this.L = i13 & (-65);
        } else if (xd5Var.getUid() == -9223372036854775801L) {
            int i15 = this.L;
            int i16 = ce7.s5;
            this.L = i15 & (-129);
        }
        b0();
        Y();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        ep7.f(this.currentAccount).b(this, ep7.N);
        ep7.f(this.currentAccount).b(this, 2);
        ep7.f(this.currentAccount).b(this, ep7.R);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ep7.f(this.currentAccount).n(this, ep7.N);
        ep7.f(this.currentAccount).n(this, 2);
        ep7.f(this.currentAccount).n(this, ep7.R);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        l7 l7Var = this.c;
        if (l7Var != null) {
            l7Var.requestFocus();
        }
        gl.W2(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            l7 l7Var = this.c;
            if (l7Var != null) {
                nrb.l(l7Var, 34, pqb.Oi, null);
                nrb.v(this.c, pqb.Pi, null);
            }
            l99 l99Var = this.d;
            if (l99Var != null) {
                l99Var.A1();
            }
            xc xcVar = this.a;
            if (xcVar != null) {
                gl.v3(xcVar, pqb.w0(null, pqb.d6, false));
            }
            if (this.b != null) {
                for (int i = 0; i < this.b.getChildCount(); i++) {
                    View childAt = this.b.getChildAt(i);
                    if (childAt instanceof xd5) {
                        childAt.invalidate();
                    }
                }
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    public void setContainerHeight(int i) {
        this.E = i;
        tec tecVar = this.b;
        if (tecVar != null) {
            tecVar.requestLayout();
        }
    }
}
