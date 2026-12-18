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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public class UsersSelectActivity extends org.telegram.ui.ActionBar.e implements r18, View.OnClickListener {
    public int H;
    public em I;
    public boolean J;
    public boolean K;
    public boolean L;
    public boolean M;
    public final boolean N;
    public int O;
    public final ArrayList P;
    public boolean Q;
    public boolean R;
    public cu6 S;
    public ArrayList T;
    public eo5 U;
    public int V;
    public int W;
    public kd a;
    public kvc b;
    public n7 c;
    public bn9 d;
    public js4 e;
    public un5 f;
    public jvc h;
    public hvc n;
    public sx4 r;
    public FrameLayout.LayoutParams s;
    public boolean w;
    public int x;
    public byte y;

    public UsersSelectActivity(int i, ArrayList arrayList, boolean z) {
        super(null);
        this.S = new cu6();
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
        hashSet.add(Integer.valueOf(j6c.N7));
        hashSet.add(Integer.valueOf(j6c.Ki));
        hashSet.add(Integer.valueOf(j6c.O7));
        hashSet.add(Integer.valueOf(j6c.M7));
        hashSet.add(Integer.valueOf(j6c.L7));
        hashSet.add(Integer.valueOf(j6c.K7));
        hashSet.add(Integer.valueOf(j6c.J7));
        hashSet.add(Integer.valueOf(j6c.I7));
        hashSet.add(Integer.valueOf(j6c.D7));
        hashSet.add(Integer.valueOf(j6c.s6));
        hashSet.add(Integer.valueOf(j6c.h6));
        hashSet.add(Integer.valueOf(j6c.Y6));
        hashSet.add(Integer.valueOf(j6c.Z6));
        hashSet.add(Integer.valueOf(j6c.X6));
        hashSet.add(Integer.valueOf(j6c.c6));
        hashSet.add(Integer.valueOf(j6c.n8));
        hashSet.add(Integer.valueOf(j6c.u8));
        hashSet.add(Integer.valueOf(j6c.p8));
        hashSet.add(Integer.valueOf(j6c.m8));
        hashSet.add(Integer.valueOf(j6c.X5));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        int i;
        final byte b = 0;
        this.R = false;
        this.Q = false;
        this.T.clear();
        this.S.b();
        f6c f6cVar = null;
        this.U = null;
        if (this.y == 1) {
            Activity parentActivity = getParentActivity();
            em emVar = new em(parentActivity);
            emVar.a = true;
            emVar.b = cm.M(8.0f);
            ko koVar = new ko(parentActivity, true, true, true);
            emVar.c = koVar;
            int i2 = j6c.u8;
            m7c.U(koVar, i2, null);
            koVar.setTextSize(cm.M(18.0f));
            koVar.setGravity(3);
            koVar.setTypeface(cm.o());
            koVar.setPadding(0, cm.M(6.0f), 0, cm.M(12.0f));
            emVar.addView(koVar);
            ko koVar2 = new ko(parentActivity, true, true, true);
            emVar.d = koVar2;
            koVar2.setTag(Integer.valueOf(j6c.v8));
            m7c.U(koVar2, i2, null);
            koVar2.setTextSize(cm.M(14.0f));
            koVar2.setGravity(3);
            koVar2.setPadding(0, 0, cm.M(10.0f), 0);
            emVar.addView(koVar2);
            koVar.getDrawable().K = true;
            koVar2.getDrawable().K = true;
            i83 i83Var = i83.f;
            koVar.b(1.0f, 150L, i83Var);
            koVar2.b(1.0f, 150L, i83Var);
            emVar.setClipChildren(false);
            this.I = emVar;
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            boolean z = on6.a0;
            aVar.addView(emVar, zdf.d(-1, -1.0f, 0, z ? 0.0f : 64.0f, 0.0f, z ? 64.0f : 0.0f, 0.0f));
            this.actionBar.setAllowOverlayTitle(false);
        }
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.actionBar.setAllowOverlayTitle(true);
        byte b2 = this.y;
        boolean z2 = this.N;
        if (b2 == 0 || b2 == 2) {
            org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
            if (z2) {
                aVar2.setTitle(on6.M0(2131750764, null));
            } else {
                aVar2.setTitle(on6.M0(2131750688, null));
            }
        } else if (b2 == 1) {
            k0();
        }
        this.actionBar.setActionBarMenuOnItemClick(new h39(this, (byte) 28));
        final byte b3 = 1;
        v8 v8Var = new v8(this, context, b3);
        this.fragmentView = v8Var;
        kd kdVar = new kd(this, context, (byte) 6);
        this.a = kdVar;
        kdVar.setVerticalScrollBarEnabled(false);
        cm.x3(this.a, j6c.v0(null, j6c.X5, false));
        v8Var.addView(this.a);
        kvc kvcVar = new kvc(this, context);
        this.b = kvcVar;
        this.a.addView(kvcVar, zdf.c(-2.0f, -1));
        this.b.setOnClickListener(new View.OnClickListener(this) { // from class: gvc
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
                        cm.H3(usersSelectActivity.c);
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
        m7c.A(this.c, j6c.Gi, null);
        m7c.X(this.c, j6c.A6, null);
        m7c.v(this.c, j6c.Hi, null);
        this.c.setCursorWidth(1.5f);
        n7 n7Var2 = this.c;
        n7Var2.setInputType(n7Var2.getInputType() | v18.F2);
        this.c.setSingleLine(true);
        this.c.setBackgroundDrawable(null);
        this.c.setVerticalScrollBarEnabled(false);
        this.c.setHorizontalScrollBarEnabled(false);
        this.c.setTextIsSelectable(false);
        this.c.setPadding(0, 0, 0, 0);
        this.c.setImeOptions(268435462);
        this.c.setGravity((on6.a0 ? 5 : 3) | 16);
        this.b.addView(this.c);
        this.c.setHintText(on6.M0(2131745372, null));
        this.c.setCustomSelectionActionModeCallback(new xd8((byte) 4));
        this.c.setOnKeyListener(new pn5(this, b3));
        byte b4 = 25;
        this.c.addTextChangedListener(new xr6(this, b4));
        js4 js4Var = new js4(context, null);
        this.e = js4Var;
        js4Var.setViewType(10);
        js4 js4Var2 = this.e;
        js4Var2.x = false;
        js4Var2.setItemsCount(3);
        js4 js4Var3 = this.e;
        int i3 = j6c.A8;
        int i4 = j6c.c6;
        js4Var3.e(i3, i4, i4);
        v8Var.addView(this.e);
        un5 un5Var = new un5(context, this.e, 1, f6cVar, (byte) 2);
        this.f = un5Var;
        un5Var.e(gz2.r(this.currentAccount).y(), true);
        this.f.d.setText(on6.M0(2131747833, null));
        v8Var.addView(this.f);
        ug6 ug6Var = new ug6(1, false);
        bn9 bn9Var = new bn9(context, null);
        this.d = bn9Var;
        bn9Var.setFastScrollEnabled(0);
        this.d.setEmptyView(this.f);
        bn9 bn9Var2 = this.d;
        jvc jvcVar = new jvc(this, context);
        this.h = jvcVar;
        bn9Var2.setAdapter(jvcVar);
        this.d.setLayoutManager(ug6Var);
        this.d.setVerticalScrollBarEnabled(false);
        this.d.setVerticalScrollbarPosition(on6.a0 ? 1 : 2);
        this.d.i(new bt1((byte) 18));
        v8Var.addView(this.d);
        this.d.setOnItemClickListener(new k0(this, context, b4));
        this.d.setOnScrollListener(new kgb(this, (byte) 12));
        this.s = sx4.b();
        sx4 sx4Var = new sx4(this.resourceProvider, context, false);
        this.r = sx4Var;
        sx4Var.setImageResource(R.drawable.floating_check);
        v8Var.addView(this.r, this.s);
        this.r.setOnClickListener(new View.OnClickListener(this) { // from class: gvc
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
                        cm.H3(usersSelectActivity.c);
                        break;
                    default:
                        usersSelectActivity.j0();
                        break;
                }
            }
        });
        this.r.setContentDescription(on6.M0(2131747860, null));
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
                    int i7 = ep7.z5;
                    i = 1;
                    str = "contacts";
                } else if (i6 == 2) {
                    int i8 = ep7.z5;
                    i = 2;
                } else if (i6 == 3) {
                    int i9 = ep7.z5;
                    str = "groups";
                    i = 4;
                } else if (i6 == 4) {
                    int i10 = ep7.z5;
                    str = "channels";
                    i = 8;
                } else {
                    int i11 = ep7.z5;
                    str = "bots";
                    i = 16;
                }
            } else if (i6 == 1) {
                int i12 = ep7.z5;
                str = "muted";
                i = 32;
            } else if (i6 == 2) {
                int i13 = ep7.z5;
                str = "read";
                i = 64;
            } else {
                int i14 = ep7.z5;
                str = "archived";
                i = 128;
            }
            if ((this.O & i) != 0) {
                eo5 eo5Var = new eo5(this.c.getContext(), str);
                this.b.a(eo5Var, false);
                eo5Var.setOnClickListener(this);
            }
        }
        ArrayList arrayList = this.P;
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i15 = 0; i15 < size; i15++) {
                Long l = (Long) arrayList.get(i15);
                Object X1 = l.longValue() > 0 ? getMessagesController().X1(l) : getMessagesController().M0(Long.valueOf(-l.longValue()));
                if (X1 != null) {
                    eo5 eo5Var2 = new eo5(this.c.getContext(), X1);
                    this.b.a(eo5Var2, false);
                    eo5Var2.setOnClickListener(this);
                }
            }
        }
        k0();
        return this.fragmentView;
    }

    @Override // r18
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v18.N) {
            un5 un5Var = this.f;
            if (un5Var != null) {
                un5Var.e(false, true);
            }
            jvc jvcVar = this.h;
            if (jvcVar != null) {
                jvcVar.f();
                return;
            }
            return;
        }
        if (i != 2) {
            if (i == v18.T) {
                removeSelfFromStack();
            }
        } else if (this.d != null) {
            int intValue = ((Integer) objArr[0]).intValue();
            int childCount = this.d.getChildCount();
            int i3 = ep7.z5;
            if ((intValue & 2) == 0 && (intValue & 1) == 0 && (intValue & 4) == 0) {
                return;
            }
            for (int i4 = 0; i4 < childCount; i4++) {
                View childAt = this.d.getChildAt(i4);
                if (childAt instanceof fo5) {
                    ((fo5) childAt).f(intValue);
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
        arrayList.add(new o7c(this.a, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.X5));
        arrayList.add(new o7c(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.f7));
        arrayList.add(new o7c(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.g7));
        arrayList.add(new o7c(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.h7));
        arrayList.add(new o7c(this.f, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.W6));
        arrayList.add(new o7c(this.f, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.b6));
        arrayList.add(new o7c(this.c, TLObject.FLAG_23, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.Gi));
        arrayList.add(new o7c(this.d, 4, new Class[]{fo5.class}, new String[]{"textView"}, (Drawable[]) null, (n7c) null, j6c.Ji));
        arrayList.add(new o7c(this.d, 4, new Class[]{fo5.class}, new String[]{"checkBox"}, (Drawable[]) null, (n7c) null, j6c.c7));
        arrayList.add(new o7c(this.d, 4, new Class[]{fo5.class}, new String[]{"checkBox"}, (Drawable[]) null, (n7c) null, j6c.d7));
        arrayList.add(new o7c(this.d, 4, new Class[]{fo5.class}, new String[]{"checkBox"}, (Drawable[]) null, (n7c) null, j6c.e7));
        arrayList.add(new o7c(this.b, 0, new Class[]{eo5.class}, (Paint) null, (Drawable[]) null, (n7c) null, j6c.Li));
        arrayList.add(new o7c(this.b, 0, new Class[]{eo5.class}, (Paint) null, (Drawable[]) null, (n7c) null, j6c.Mi));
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
            if (childAt instanceof fo5) {
                fo5 fo5Var = (fo5) childAt;
                Object object = fo5Var.getObject();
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
                    fo5Var.c(this.S.h(j) >= 0, true);
                    fo5Var.setCheckBoxEnabled(true);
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
        cu6 cu6Var = this.S;
        if (view instanceof fo5) {
            fo5 fo5Var = (fo5) view;
            Object object = fo5Var.getObject();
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
                    ck2 ck2Var = fo5Var.d;
                    z = ck2Var == null ? ck2Var.a.q : fo5Var.L;
                    int i3 = this.O;
                    if (z) {
                        this.O = i3 | i2;
                    } else {
                        this.O = i3 & (~i2);
                    }
                } else {
                    if (this.N) {
                        if (i == 1) {
                            int i4 = ep7.z5;
                            i2 = 1;
                            j = Long.MIN_VALUE;
                        } else if (i == 2) {
                            int i5 = ep7.z5;
                            i2 = 2;
                        } else if (i == 3) {
                            int i6 = ep7.z5;
                            j = -9223372036854775806L;
                            i2 = 4;
                        } else if (i == 4) {
                            int i7 = ep7.z5;
                            j = -9223372036854775805L;
                        } else {
                            int i8 = ep7.z5;
                            i2 = 16;
                            j = -9223372036854775804L;
                        }
                    } else if (i == 1) {
                        int i9 = ep7.z5;
                        i2 = 32;
                        j = -9223372036854775803L;
                    } else if (i == 2) {
                        int i10 = ep7.z5;
                        i2 = 64;
                        j = -9223372036854775802L;
                    } else {
                        int i11 = ep7.z5;
                        i2 = 128;
                        j = -9223372036854775801L;
                    }
                    ck2 ck2Var2 = fo5Var.d;
                    if (ck2Var2 == null) {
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
                if (this.y == 1 && !dg2.y(13, chat)) {
                    cyb.v(null, 2131747974, d51.b0(this), null);
                    return;
                }
            }
            boolean z3 = cu6Var.h(j) >= 0;
            if (z3) {
                this.b.b((eo5) cu6Var.f(j));
            } else if ((!z2 && !getUserConfig().p() && this.x >= ep7.s1(this.currentAccount).q4.l1.f()) || this.x >= ep7.s1(this.currentAccount).q4.m1.f()) {
                ig6 ig6Var = new ig6(4, this.currentAccount, null, context, this);
                ig6Var.q2 = this.x;
                showDialog(ig6Var);
                return;
            } else {
                if (object instanceof TLRPC.User) {
                    ep7.s1(this.currentAccount).j4((TLRPC.User) object, !this.R, false);
                } else if (object instanceof TLRPC.Chat) {
                    ep7.s1(this.currentAccount).b4((TLRPC.Chat) object, !this.R);
                }
                eo5 eo5Var = new eo5(this.c.getContext(), object);
                this.b.a(eo5Var, true);
                eo5Var.setOnClickListener(this);
            }
            k0();
            if (this.R || this.Q) {
                cm.H3(this.c);
            } else {
                fo5Var.c(!z3, true);
            }
            if (this.c.length() > 0) {
                this.c.setText((CharSequence) null);
            }
        }
    }

    public final void j0() {
        cu6 cu6Var = this.S;
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < cu6Var.m(); i++) {
            if (cu6Var.j(i) > -9223372036854775799L) {
                arrayList.add(Long.valueOf(cu6Var.j(i)));
            }
        }
        hvc hvcVar = this.n;
        if (hvcVar != null) {
            hvcVar.a(this.O, arrayList);
        }
        finishFragment();
    }

    public final void k0() {
        byte b = this.y;
        if (b == 0) {
            int f = (getUserConfig().p() ? getMessagesController().q4.m1 : getMessagesController().q4.l1).f();
            int i = this.x;
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (i == 0) {
                aVar.setSubtitle(on6.a0("MembersCountZero", null, 2131748301, on6.G(f, "Chats", new Object[0])));
                return;
            } else {
                aVar.setSubtitle(String.format(on6.J0(i, "MembersCountSelected"), Integer.valueOf(this.x), Integer.valueOf(f)));
                return;
            }
        }
        if (b == 1) {
            this.actionBar.setTitle("");
            this.actionBar.setSubtitle("");
            int i2 = this.x;
            em emVar = this.I;
            if (i2 == 0) {
                emVar.getTitle().c(on6.M0(2131745266, null), true, true);
                int i3 = this.W;
                em emVar2 = this.I;
                if (i3 > 0) {
                    emVar2.getSubtitleTextView().c(on6.M0(2131745265, null), true, true);
                    return;
                } else {
                    emVar2.getSubtitleTextView().c(on6.M0(2131745263, null), true, true);
                    return;
                }
            }
            ko title = emVar.getTitle();
            int i4 = this.x;
            title.setText(on6.G(i4, "Chats", Integer.valueOf(i4)));
            int i5 = this.W;
            em emVar3 = this.I;
            if (i5 > 0) {
                emVar3.getSubtitleTextView().setText(on6.M0(2131745264, null));
            } else {
                emVar3.getSubtitleTextView().setText(on6.M0(2131745262, null));
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        eo5 eo5Var = (eo5) view;
        if (!eo5Var.H) {
            eo5 eo5Var2 = this.U;
            if (eo5Var2 != null) {
                eo5Var2.a();
            }
            this.U = eo5Var;
            eo5Var.b();
            return;
        }
        this.U = null;
        this.b.b(eo5Var);
        if (this.y == 2) {
            if (eo5Var.getUid() == -9223372036854775800L) {
                this.O &= -2;
            } else if (eo5Var.getUid() == -9223372036854775799L) {
                this.O &= -3;
            } else if (eo5Var.getUid() == Long.MIN_VALUE) {
                this.O &= -5;
            } else if (eo5Var.getUid() == -9223372036854775807L) {
                this.O &= -9;
            }
        } else if (eo5Var.getUid() == Long.MIN_VALUE) {
            int i = this.O;
            int i2 = ep7.z5;
            this.O = i & (-2);
        } else if (eo5Var.getUid() == -9223372036854775807L) {
            int i3 = this.O;
            int i4 = ep7.z5;
            this.O = i3 & (-3);
        } else if (eo5Var.getUid() == -9223372036854775806L) {
            int i5 = this.O;
            int i6 = ep7.z5;
            this.O = i5 & (-5);
        } else if (eo5Var.getUid() == -9223372036854775805L) {
            int i7 = this.O;
            int i8 = ep7.z5;
            this.O = i7 & (-9);
        } else if (eo5Var.getUid() == -9223372036854775804L) {
            int i9 = this.O;
            int i10 = ep7.z5;
            this.O = i9 & (-17);
        } else if (eo5Var.getUid() == -9223372036854775803L) {
            int i11 = this.O;
            int i12 = ep7.z5;
            this.O = i11 & (-33);
        } else if (eo5Var.getUid() == -9223372036854775802L) {
            int i13 = this.O;
            int i14 = ep7.z5;
            this.O = i13 & (-65);
        } else if (eo5Var.getUid() == -9223372036854775801L) {
            int i15 = this.O;
            int i16 = ep7.z5;
            this.O = i15 & (-129);
        }
        k0();
        h0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        v18.f(this.currentAccount).b(this, v18.N);
        v18.f(this.currentAccount).b(this, 2);
        v18.f(this.currentAccount).b(this, v18.T);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        v18.f(this.currentAccount).n(this, v18.N);
        v18.f(this.currentAccount).n(this, 2);
        v18.f(this.currentAccount).n(this, v18.T);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        n7 n7Var = this.c;
        if (n7Var != null) {
            n7Var.requestFocus();
        }
        cm.Y2(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            n7 n7Var = this.c;
            if (n7Var != null) {
                m7c.l(n7Var, 34, j6c.Gi, null);
                m7c.v(this.c, j6c.Hi, null);
            }
            bn9 bn9Var = this.d;
            if (bn9Var != null) {
                bn9Var.E1();
            }
            kd kdVar = this.a;
            if (kdVar != null) {
                cm.x3(kdVar, j6c.v0(null, j6c.X5, false));
            }
            if (this.b != null) {
                for (int i = 0; i < this.b.getChildCount(); i++) {
                    View childAt = this.b.getChildAt(i);
                    if (childAt instanceof eo5) {
                        childAt.invalidate();
                    }
                }
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    public void setContainerHeight(int i) {
        this.H = i;
        kvc kvcVar = this.b;
        if (kvcVar != null) {
            kvcVar.requestLayout();
        }
    }
}
