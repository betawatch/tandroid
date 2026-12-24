// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.location.Location;
import android.os.Bundle;
import android.text.InputFilter;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class jp5 extends e implements f38, l06 {
    public TLRPC.InputFile H;
    public TLRPC.InputFile I;
    public TLRPC.VideoSize J;
    public String K;
    public double L;
    public ArrayList M;
    public boolean N;
    public boolean O;
    public m06 P;
    public String Q;
    public final int R;
    public final boolean S;
    public vj9 T;
    public final boolean U;
    public String V;
    public final Location W;
    public int X;
    public int Y;
    public di6 Z;
    public hp5 a;
    public ip5 a0;
    public uo9 b;
    public jl1 c;
    public ge0 d;
    public eb1 e;
    public hl1 f;
    public AnimatorSet h;
    public il1 n;
    public final le0 r;
    public FrameLayout s;
    public y4b w;
    public TLRPC.FileLocation x;
    public TLRPC.FileLocation y;

    public jp5(Bundle bundle) {
        super(bundle);
        this.R = bundle.getInt("chatType", 0);
        this.r = new le0((h8c) null);
        this.V = bundle.getString("address");
        this.W = (Location) bundle.getParcelable("location");
        this.U = bundle.getBoolean("forImport", false);
        this.Q = bundle.getString("title", null);
        this.S = bundle.getBoolean("canToggleTopics", true);
    }

    @Override // l06
    public final boolean C() {
        return false;
    }

    @Override // l06
    public final void M(float f) {
        il1 il1Var = this.n;
        if (il1Var == null) {
            return;
        }
        il1Var.setProgress(f);
    }

    @Override // l06
    public final void U(boolean z, boolean z2) {
        il1 il1Var = this.n;
        if (il1Var == null) {
            return;
        }
        il1Var.setProgress(0.0f);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(l8c.B6));
        hashSet.add(Integer.valueOf(l8c.A6));
        hashSet.add(Integer.valueOf(l8c.O7));
        hashSet.add(Integer.valueOf(l8c.N7));
        hashSet.add(Integer.valueOf(l8c.M7));
        hashSet.add(Integer.valueOf(l8c.L7));
        hashSet.add(Integer.valueOf(l8c.K7));
        hashSet.add(Integer.valueOf(l8c.J7));
        hashSet.add(Integer.valueOf(l8c.I7));
        hashSet.add(Integer.valueOf(l8c.D7));
        hashSet.add(Integer.valueOf(l8c.s6));
        hashSet.add(Integer.valueOf(l8c.h6));
        hashSet.add(Integer.valueOf(l8c.F6));
        hashSet.add(Integer.valueOf(l8c.V6));
        hashSet.add(Integer.valueOf(l8c.X6));
        hashSet.add(Integer.valueOf(l8c.c6));
        hashSet.add(Integer.valueOf(l8c.n8));
        hashSet.add(Integer.valueOf(l8c.u8));
        hashSet.add(Integer.valueOf(l8c.p8));
        hashSet.add(Integer.valueOf(l8c.m8));
        hashSet.add(Integer.valueOf(l8c.X5));
    }

    @Override // l06
    public final void b0(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        cn.g3(new gl1((e) this, inputFile, inputFile2, videoSize, str, d, photoSize2, photoSize, (byte) 4));
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x02ba  */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View createView(Context context) {
        jl1 jl1Var = this.c;
        if (jl1Var != null) {
            jl1Var.q();
        }
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(xo6.M0(2131747904, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new bl2(this, (byte) 25));
        this.w = this.simpleActionBar.D(1, xo6.M0(2131751676, null), null, null);
        byte b = 3;
        f11 f11Var = new f11(this, context, b);
        this.fragmentView = f11Var;
        f11Var.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        this.fragmentView.setOnTouchListener(new x72((byte) 8));
        FrameLayout frameLayout = new FrameLayout(context);
        this.s = frameLayout;
        frameLayout.setLayoutParams(new hp9(-1, -2));
        ge0 ge0Var = new ge0((byte) 5, context, this);
        this.d = ge0Var;
        int i = this.R;
        ge0Var.setRoundRadius(cn.M(i == 5 ? 16.0f : 32.0f));
        le0 le0Var = this.r;
        le0Var.j(5L, null, null, null);
        this.d.setImageDrawable(le0Var);
        this.d.setContentDescription(xo6.M0(2131752046, null));
        FrameLayout frameLayout2 = this.s;
        ge0 ge0Var2 = this.d;
        boolean z = xo6.a0;
        frameLayout2.addView(ge0Var2, mgf.d(64, 64.0f, (z ? 5 : 3) | 48, z ? 0.0f : 16.0f, 12.0f, z ? 16.0f : 0.0f, 12.0f));
        Paint paint = new Paint(1);
        paint.setColor(1426063360);
        eb1 eb1Var = new eb1((Object) this, context, (Object) paint, (byte) 9);
        this.e = eb1Var;
        FrameLayout frameLayout3 = this.s;
        boolean z2 = xo6.a0;
        frameLayout3.addView(eb1Var, mgf.d(64, 64.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : 16.0f, 12.0f, z2 ? 16.0f : 0.0f, 12.0f));
        this.e.setOnClickListener(new e95(this, (byte) 10));
        this.T = new vj9(R.raw.camera, cn.M(60.0f), cn.M(60.0f), false, null);
        hl1 hl1Var = new hl1(b, context, this);
        this.f = hl1Var;
        hl1Var.setScaleType(ImageView.ScaleType.CENTER);
        this.f.setAnimation(this.T);
        this.f.setEnabled(false);
        this.f.setClickable(false);
        this.f.setPadding(cn.M(0.0f), 0, 0, cn.M(1.0f));
        FrameLayout frameLayout4 = this.s;
        hl1 hl1Var2 = this.f;
        boolean z3 = xo6.a0;
        frameLayout4.addView(hl1Var2, mgf.d(64, 64.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : 15.0f, 12.0f, z3 ? 15.0f : 0.0f, 12.0f));
        il1 il1Var = new il1(this, context, r8);
        this.n = il1Var;
        il1Var.setSize(cn.M(30.0f));
        this.n.setProgressColor(-1);
        this.n.setNoProgress(false);
        FrameLayout frameLayout5 = this.s;
        il1 il1Var2 = this.n;
        boolean z4 = xo6.a0;
        frameLayout5.addView(il1Var2, mgf.d(64, 64.0f, (z4 ? 5 : 3) | 48, z4 ? 0.0f : 16.0f, 12.0f, z4 ? 16.0f : 0.0f, 12.0f));
        l0(false, false);
        jl1 jl1Var2 = new jl1(context, f11Var, this, 0, false, null, (byte) 1);
        this.c = jl1Var2;
        jl1Var2.N = true;
        jl1Var2.setHint(xo6.M0((i == 0 || i == 4 || i == 5) ? 2131751045 : 2131751044, null));
        String str = this.Q;
        if (str != null) {
            this.c.setText(str);
            jl1 jl1Var3 = this.c;
            jl1Var3.setSelection(jl1Var3.getText().length());
            this.Q = null;
        }
        TLRPC.User f = getUserConfig().f();
        int size = this.M.size() + 1;
        if (size >= 2 && size <= 5 && TextUtils.isEmpty(this.c.getText())) {
            String str2 = "";
            try {
            } catch (Exception e) {
                tk4.g(e, true);
            }
            if (size == 2) {
                str2 = xo6.a0("GroupCreateMembersTwo", null, 2131749089, f.first_name, j0(0));
            } else if (size == 3) {
                str2 = xo6.a0("GroupCreateMembersThree", null, 2131749090, f.first_name, j0(0), j0(1));
            } else if (size != 4) {
                if (size == 5) {
                    str2 = xo6.a0("GroupCreateMembersFive", null, 2131749092, f.first_name, j0(0), j0(1), j0(2), j0(3));
                }
                if (!TextUtils.isEmpty(str2)) {
                    this.c.setText(str2);
                    jl1 jl1Var4 = this.c;
                    jl1Var4.A(0, jl1Var4.getText().length());
                }
            } else {
                str2 = xo6.a0("GroupCreateMembersFour", null, 2131749091, f.first_name, j0(0), j0(1), j0(2));
            }
            if (!TextUtils.isEmpty(str2)) {
            }
        }
        this.c.setFilters(new InputFilter[]{new InputFilter.LengthFilter(100)});
        this.c.getEditText().addTextChangedListener(new d7(this, (byte) 28));
        this.w.a(this.c.a.length() > 0, false);
        FrameLayout frameLayout6 = this.s;
        jl1 jl1Var5 = this.c;
        boolean z5 = xo6.a0;
        frameLayout6.addView(jl1Var5, mgf.d(-1, -2.0f, 16, z5 ? 5.0f : 96.0f, 0.0f, z5 ? 96.0f : 5.0f, 0.0f));
        uo9 uo9Var = new uo9(context, null);
        this.b = uo9Var;
        uo9Var.z1();
        this.b.setSectionsDrawBackground(true);
        this.Z = new di6(1, false);
        uo9 uo9Var2 = this.b;
        hp5 hp5Var = new hp5(this, context);
        this.a = hp5Var;
        uo9Var2.setAdapter(hp5Var);
        this.b.setLayoutManager(this.Z);
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setVerticalScrollbarPosition(xo6.a0 ? (byte) 1 : (byte) 2);
        f11Var.addView(this.b, 0, mgf.c(-1.0f, -1));
        this.b.setOnScrollListener(new bt2(this, (byte) 21));
        this.b.setOnItemClickListener(new fp5(this));
        return this.fragmentView;
    }

    @Override // f38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == 2) {
            if (this.b != null) {
                int intValue = ((Integer) objArr[0]).intValue();
                int i3 = pq7.A5;
                if ((intValue & 2) == 0 && (intValue & 1) == 0 && (intValue & 4) == 0) {
                    return;
                }
                int childCount = this.b.getChildCount();
                for (int i4 = 0; i4 < childCount; i4++) {
                    View childAt = this.b.getChildAt(i4);
                    if (childAt instanceof mp5) {
                        ((mp5) childAt).f(intValue);
                    }
                }
                return;
            }
            return;
        }
        if (i == j38.U) {
            this.X = 0;
            this.O = false;
            y4b y4bVar = this.w;
            if (y4bVar != null) {
                y4bVar.b(false);
            }
            jl1 jl1Var = this.c;
            if (jl1Var != null) {
                jl1Var.setEnabled(true);
                return;
            }
            return;
        }
        if (i == j38.T) {
            this.X = 0;
            long longValue = ((Long) objArr[0]).longValue();
            ip5 ip5Var = this.a0;
            if (ip5Var != null) {
                ip5Var.a(this, longValue);
            } else {
                j38.f(this.currentAccount).k(j38.s, new Object[0]);
                Bundle bundle = new Bundle();
                bundle.putLong("chat_id", longValue);
                bundle.putBoolean("just_created_chat", true);
                presentFragment(new yx1(bundle), true);
            }
            if (this.H == null && this.I == null && this.J == null) {
                return;
            }
            getMessagesController().z(longValue, null, this.H, this.I, this.J, this.L, this.K, this.x, this.y, null);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void dismissCurrentDialog() {
        if (this.P.f(this.visibleDialog)) {
            return;
        }
        super.dismissCurrentDialog();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean dismissDialogOnPause(Dialog dialog) {
        return dialog != this.P.c && super.dismissDialogOnPause(dialog);
    }

    @Override // l06
    public final boolean f() {
        return true;
    }

    @Override // l06
    public final du8 getCloseIntoObject() {
        return null;
    }

    @Override // l06
    public final String getInitialSearchString() {
        return this.c.getText().toString();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final uo9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new p9c(this.b, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.f7));
        arrayList.add(new p9c(this.b, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.g7));
        arrayList.add(new p9c(this.b, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.h7));
        arrayList.add(new p9c(this.c, TLObject.FLAG_23, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.Gi));
        arrayList.add(new p9c(this.c, 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.Hi));
        arrayList.add(new p9c(this.c, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.e6));
        arrayList.add(new p9c(this.c, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.f6));
        arrayList.add(new p9c(this.b, 4, new Class[]{mp5.class}, new String[]{"textView"}, (Drawable[]) null, (o9c) null, l8c.Ji));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean hideKeyboardOnShow() {
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final String j0(int i) {
        return getMessagesController().a2((Long) this.M.get(i)).first_name;
    }

    public final /* synthetic */ void k0(ArrayList arrayList, ArrayList arrayList2, CountDownLatch countDownLatch) {
        arrayList.addAll(et7.a0(this.currentAccount).k0(arrayList2));
        countDownLatch.countDown();
    }

    public final void l0(boolean z, boolean z2) {
        if (this.f == null) {
            return;
        }
        AnimatorSet animatorSet = this.h;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.h = null;
        }
        if (!z2) {
            hl1 hl1Var = this.f;
            if (z) {
                hl1Var.setAlpha(1.0f);
                this.f.setVisibility(4);
                this.n.setAlpha(1.0f);
                this.n.setVisibility(0);
                return;
            }
            hl1Var.setAlpha(1.0f);
            this.f.setVisibility(0);
            this.n.setAlpha(0.0f);
            this.n.setVisibility(4);
            return;
        }
        this.h = new AnimatorSet();
        if (z) {
            this.n.setVisibility(0);
            AnimatorSet animatorSet2 = this.h;
            hl1 hl1Var2 = this.f;
            Property property = View.ALPHA;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(hl1Var2, (Property<hl1, Float>) property, 0.0f), ObjectAnimator.ofFloat(this.n, (Property<il1, Float>) property, 1.0f));
        } else {
            this.f.setVisibility(0);
            AnimatorSet animatorSet3 = this.h;
            hl1 hl1Var3 = this.f;
            Property property2 = View.ALPHA;
            animatorSet3.playTogether(ObjectAnimator.ofFloat(hl1Var3, (Property<hl1, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.n, (Property<il1, Float>) property2, 0.0f));
        }
        this.h.setDuration(180L);
        this.h.addListener(new yp4((byte) 5, this, z));
        this.h.start();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        this.P.h(i, i2, intent);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        jl1 jl1Var = this.c;
        if (jl1Var == null || !jl1Var.e) {
            return super.onBackPressed(z);
        }
        if (!z) {
            return false;
        }
        jl1Var.m(true);
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        jp5 jp5Var;
        j38.f(this.currentAccount).b(this, 2);
        j38.f(this.currentAccount).b(this, j38.T);
        j38.f(this.currentAccount).b(this, j38.U);
        m06 m06Var = new m06(2, true, true);
        this.P = m06Var;
        m06Var.a = this;
        m06Var.b = this;
        long[] longArray = getArguments().getLongArray("result");
        if (longArray != null) {
            this.M = new ArrayList(longArray.length);
            int i = 0;
            while (i < longArray.length) {
                i = ide.f(i, 1, longArray[i], this.M);
            }
        }
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < this.M.size(); i2++) {
            Long l = (Long) this.M.get(i2);
            if (getMessagesController().a2(l) == null) {
                arrayList.add(l);
            }
        }
        if (arrayList.isEmpty()) {
            jp5Var = this;
        } else {
            CountDownLatch countDownLatch = new CountDownLatch(1);
            ArrayList arrayList2 = new ArrayList();
            jp5Var = this;
            et7.a0(this.currentAccount).a.b(new xi5((Object) jp5Var, (Object) arrayList2, (Object) arrayList, (Object) countDownLatch, (byte) 3));
            try {
                countDownLatch.await();
            } catch (Exception e) {
                tk4.g(e, true);
            }
            if (arrayList.size() != arrayList2.size() || arrayList2.isEmpty()) {
                return false;
            }
            int size = arrayList2.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList2.get(i3);
                i3++;
                jp5Var.getMessagesController().n4((TLRPC.User) obj, true, false);
            }
        }
        jp5Var.Y = jp5Var.getUserConfig().t0 * 60;
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        j38.f(this.currentAccount).n(this, 2);
        j38.f(this.currentAccount).n(this, j38.T);
        j38.f(this.currentAccount).n(this, j38.U);
        this.P.c();
        if (this.X != 0) {
            ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.X, true);
        }
        jl1 jl1Var = this.c;
        if (jl1Var != null) {
            jl1Var.q();
        }
        cn.C2(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        jl1 jl1Var = this.c;
        if (jl1Var != null) {
            jl1Var.u();
        }
        this.P.i();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        this.P.j(i, strArr, iArr);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        jl1 jl1Var = this.c;
        if (jl1Var != null) {
            jl1Var.v();
        }
        hp5 hp5Var = this.a;
        if (hp5Var != null) {
            hp5Var.f();
        }
        this.P.k();
        cn.Z2(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
        } catch (Exception e) {
            tk4.g(e, true);
        }
        try {
            uo9 uo9Var = this.b;
            if (uo9Var != null) {
                uo9Var.F1();
                if (this.b.getFastScroll() != null) {
                    this.b.getFastScroll().invalidate();
                }
            }
            jl1 jl1Var = this.c;
            if (jl1Var == null || jl1Var.getEditText() == null) {
                return;
            }
            this.c.getEditText().setCursorColor(getThemedColor(l8c.A6));
            this.c.getEditText().v(getThemedColor(l8c.e6), getThemedColor(l8c.f6), getThemedColor(l8c.j7));
        } catch (Exception e2) {
            tk4.g(e2, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z) {
            jl1 jl1Var = this.c;
            a14 a14Var = jl1Var.a;
            a14Var.requestFocus();
            f14 f14Var = jl1Var.T;
            if (f14Var != null) {
                ((a52) ((fxd) f14Var).b).v(a14Var);
            } else {
                cn.I3(a14Var);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void restoreSelfArgs(Bundle bundle) {
        m06 m06Var = this.P;
        if (m06Var != null) {
            m06Var.f = bundle.getString("path");
        }
        String string = bundle.getString("nameTextView");
        if (string != null) {
            jl1 jl1Var = this.c;
            if (jl1Var != null) {
                jl1Var.setText(string);
            } else {
                this.Q = string;
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void saveSelfArgs(Bundle bundle) {
        String str;
        m06 m06Var = this.P;
        if (m06Var != null && (str = m06Var.f) != null) {
            bundle.putString("path", str);
        }
        jl1 jl1Var = this.c;
        if (jl1Var != null) {
            String obj = jl1Var.getText().toString();
            if (obj.length() != 0) {
                bundle.putString("nameTextView", obj);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override // l06
    public final void a0() {
    }
}
