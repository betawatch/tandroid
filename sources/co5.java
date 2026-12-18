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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class co5 extends e implements r18, ez5 {
    public TLRPC.InputFile H;
    public TLRPC.InputFile I;
    public TLRPC.VideoSize J;
    public String K;
    public double L;
    public ArrayList M;
    public boolean N;
    public boolean O;
    public fz5 P;
    public String Q;
    public final int R;
    public final boolean S;
    public bi9 T;
    public final boolean U;
    public String V;
    public final Location W;
    public int X;
    public int Y;
    public ug6 Z;
    public ao5 a;
    public bo5 a0;
    public bn9 b;
    public kk1 c;
    public gd0 d;
    public ea1 e;
    public ik1 f;
    public AnimatorSet h;
    public jk1 n;
    public final ld0 r;
    public FrameLayout s;
    public c3b w;
    public TLRPC.FileLocation x;
    public TLRPC.FileLocation y;

    public co5(Bundle bundle) {
        super(bundle);
        this.R = bundle.getInt("chatType", 0);
        this.r = new ld0((f6c) null);
        this.V = bundle.getString("address");
        this.W = (Location) bundle.getParcelable("location");
        this.U = bundle.getBoolean("forImport", false);
        this.Q = bundle.getString("title", null);
        this.S = bundle.getBoolean("canToggleTopics", true);
    }

    @Override // ez5
    public final boolean A() {
        return false;
    }

    @Override // ez5
    public final void M(float f) {
        jk1 jk1Var = this.n;
        if (jk1Var == null) {
            return;
        }
        jk1Var.setProgress(f);
    }

    @Override // ez5
    public final void U(boolean z, boolean z2) {
        jk1 jk1Var = this.n;
        if (jk1Var == null) {
            return;
        }
        jk1Var.setProgress(0.0f);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(j6c.B6));
        hashSet.add(Integer.valueOf(j6c.A6));
        hashSet.add(Integer.valueOf(j6c.O7));
        hashSet.add(Integer.valueOf(j6c.N7));
        hashSet.add(Integer.valueOf(j6c.M7));
        hashSet.add(Integer.valueOf(j6c.L7));
        hashSet.add(Integer.valueOf(j6c.K7));
        hashSet.add(Integer.valueOf(j6c.J7));
        hashSet.add(Integer.valueOf(j6c.I7));
        hashSet.add(Integer.valueOf(j6c.D7));
        hashSet.add(Integer.valueOf(j6c.s6));
        hashSet.add(Integer.valueOf(j6c.h6));
        hashSet.add(Integer.valueOf(j6c.F6));
        hashSet.add(Integer.valueOf(j6c.V6));
        hashSet.add(Integer.valueOf(j6c.X6));
        hashSet.add(Integer.valueOf(j6c.c6));
        hashSet.add(Integer.valueOf(j6c.n8));
        hashSet.add(Integer.valueOf(j6c.u8));
        hashSet.add(Integer.valueOf(j6c.p8));
        hashSet.add(Integer.valueOf(j6c.m8));
        hashSet.add(Integer.valueOf(j6c.X5));
    }

    @Override // ez5
    public final void b0(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        cm.f3(new hk1((e) this, inputFile, inputFile2, videoSize, str, d, photoSize2, photoSize, (byte) 4));
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x02b8  */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View createView(Context context) {
        kk1 kk1Var = this.c;
        if (kk1Var != null) {
            kk1Var.q();
        }
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(on6.M0(2131747948, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new xj2(this, (byte) 25));
        this.w = this.simpleActionBar.B(1, on6.M0(2131751712, null), null, null);
        byte b = 3;
        f01 f01Var = new f01(this, context, b);
        this.fragmentView = f01Var;
        f01Var.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        this.fragmentView.setOnTouchListener(new a72((byte) 8));
        FrameLayout frameLayout = new FrameLayout(context);
        this.s = frameLayout;
        frameLayout.setLayoutParams(new on9(-1, -2));
        gd0 gd0Var = new gd0((byte) 5, context, this);
        this.d = gd0Var;
        int i = this.R;
        gd0Var.setRoundRadius(cm.M(i == 5 ? 16.0f : 32.0f));
        ld0 ld0Var = this.r;
        ld0Var.j(5L, null, null, null);
        this.d.setImageDrawable(ld0Var);
        this.d.setContentDescription(on6.M0(2131752082, null));
        FrameLayout frameLayout2 = this.s;
        gd0 gd0Var2 = this.d;
        boolean z = on6.a0;
        frameLayout2.addView(gd0Var2, zdf.d(64, 64.0f, (z ? 5 : 3) | 48, z ? 0.0f : 16.0f, 12.0f, z ? 16.0f : 0.0f, 12.0f));
        Paint paint = new Paint(1);
        paint.setColor(1426063360);
        byte b2 = 9;
        ea1 ea1Var = new ea1(this, context, paint, b2);
        this.e = ea1Var;
        FrameLayout frameLayout3 = this.s;
        boolean z2 = on6.a0;
        frameLayout3.addView(ea1Var, zdf.d(64, 64.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : 16.0f, 12.0f, z2 ? 16.0f : 0.0f, 12.0f));
        this.e.setOnClickListener(new ck5(this, b2));
        this.T = new bi9(R.raw.camera, cm.M(60.0f), cm.M(60.0f), false, null);
        ik1 ik1Var = new ik1(b, context, this);
        this.f = ik1Var;
        ik1Var.setScaleType(ImageView.ScaleType.CENTER);
        this.f.setAnimation(this.T);
        this.f.setEnabled(false);
        this.f.setClickable(false);
        this.f.setPadding(cm.M(0.0f), 0, 0, cm.M(1.0f));
        FrameLayout frameLayout4 = this.s;
        ik1 ik1Var2 = this.f;
        boolean z3 = on6.a0;
        frameLayout4.addView(ik1Var2, zdf.d(64, 64.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : 15.0f, 12.0f, z3 ? 15.0f : 0.0f, 12.0f));
        jk1 jk1Var = new jk1(this, context, r8);
        this.n = jk1Var;
        jk1Var.setSize(cm.M(30.0f));
        this.n.setProgressColor(-1);
        this.n.setNoProgress(false);
        FrameLayout frameLayout5 = this.s;
        jk1 jk1Var2 = this.n;
        boolean z4 = on6.a0;
        frameLayout5.addView(jk1Var2, zdf.d(64, 64.0f, (z4 ? 5 : 3) | 48, z4 ? 0.0f : 16.0f, 12.0f, z4 ? 16.0f : 0.0f, 12.0f));
        l0(false, false);
        kk1 kk1Var2 = new kk1(context, f01Var, this, 0, false, null, (byte) 1);
        this.c = kk1Var2;
        kk1Var2.N = true;
        kk1Var2.setHint(on6.M0((i == 0 || i == 4 || i == 5) ? 2131751081 : 2131751080, null));
        String str = this.Q;
        if (str != null) {
            this.c.setText(str);
            kk1 kk1Var3 = this.c;
            kk1Var3.setSelection(kk1Var3.getText().length());
            this.Q = null;
        }
        TLRPC.User f = getUserConfig().f();
        int size = this.M.size() + 1;
        if (size >= 2 && size <= 5 && TextUtils.isEmpty(this.c.getText())) {
            String str2 = "";
            try {
            } catch (Exception e) {
                pj4.g(e, true);
            }
            if (size == 2) {
                str2 = on6.a0("GroupCreateMembersTwo", null, 2131749135, f.first_name, j0(0));
            } else if (size == 3) {
                str2 = on6.a0("GroupCreateMembersThree", null, 2131749136, f.first_name, j0(0), j0(1));
            } else if (size != 4) {
                if (size == 5) {
                    str2 = on6.a0("GroupCreateMembersFive", null, 2131749138, f.first_name, j0(0), j0(1), j0(2), j0(3));
                }
                if (!TextUtils.isEmpty(str2)) {
                    this.c.setText(str2);
                    kk1 kk1Var4 = this.c;
                    kk1Var4.A(0, kk1Var4.getText().length());
                }
            } else {
                str2 = on6.a0("GroupCreateMembersFour", null, 2131749137, f.first_name, j0(0), j0(1), j0(2));
            }
            if (!TextUtils.isEmpty(str2)) {
            }
        }
        this.c.setFilters(new InputFilter[]{new InputFilter.LengthFilter(100)});
        this.c.getEditText().addTextChangedListener(new d7(this, (byte) 27));
        this.w.a(this.c.a.length() > 0, false);
        FrameLayout frameLayout6 = this.s;
        kk1 kk1Var5 = this.c;
        boolean z5 = on6.a0;
        frameLayout6.addView(kk1Var5, zdf.d(-1, -2.0f, 16, z5 ? 5.0f : 96.0f, 0.0f, z5 ? 96.0f : 5.0f, 0.0f));
        bn9 bn9Var = new bn9(context, null);
        this.b = bn9Var;
        bn9Var.y1();
        this.b.setSectionsDrawBackground(true);
        this.Z = new ug6(1, false);
        bn9 bn9Var2 = this.b;
        ao5 ao5Var = new ao5(this, context);
        this.a = ao5Var;
        bn9Var2.setAdapter(ao5Var);
        this.b.setLayoutManager(this.Z);
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setVerticalScrollbarPosition(on6.a0 ? (byte) 1 : (byte) 2);
        f01Var.addView(this.b, 0, zdf.c(-1.0f, -1));
        this.b.setOnScrollListener(new gs2(this, (byte) 20));
        this.b.setOnItemClickListener(new yn5(this));
        return this.fragmentView;
    }

    @Override // r18
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == 2) {
            if (this.b != null) {
                int intValue = ((Integer) objArr[0]).intValue();
                int i3 = ep7.z5;
                if ((intValue & 2) == 0 && (intValue & 1) == 0 && (intValue & 4) == 0) {
                    return;
                }
                int childCount = this.b.getChildCount();
                for (int i4 = 0; i4 < childCount; i4++) {
                    View childAt = this.b.getChildAt(i4);
                    if (childAt instanceof fo5) {
                        ((fo5) childAt).f(intValue);
                    }
                }
                return;
            }
            return;
        }
        if (i == v18.U) {
            this.X = 0;
            this.O = false;
            c3b c3bVar = this.w;
            if (c3bVar != null) {
                c3bVar.b(false);
            }
            kk1 kk1Var = this.c;
            if (kk1Var != null) {
                kk1Var.setEnabled(true);
                return;
            }
            return;
        }
        if (i == v18.T) {
            this.X = 0;
            long longValue = ((Long) objArr[0]).longValue();
            bo5 bo5Var = this.a0;
            if (bo5Var != null) {
                bo5Var.a(this, longValue);
            } else {
                v18.f(this.currentAccount).k(v18.s, new Object[0]);
                Bundle bundle = new Bundle();
                bundle.putLong("chat_id", longValue);
                bundle.putBoolean("just_created_chat", true);
                presentFragment(new zw1(bundle), true);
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

    @Override // ez5
    public final boolean f() {
        return true;
    }

    @Override // ez5
    public final qs8 getCloseIntoObject() {
        return null;
    }

    @Override // ez5
    public final String getInitialSearchString() {
        return this.c.getText().toString();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final bn9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new o7c(this.b, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.f7));
        arrayList.add(new o7c(this.b, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.g7));
        arrayList.add(new o7c(this.b, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.h7));
        arrayList.add(new o7c(this.c, TLObject.FLAG_23, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.Gi));
        arrayList.add(new o7c(this.c, 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.Hi));
        arrayList.add(new o7c(this.c, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.e6));
        arrayList.add(new o7c(this.c, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.f6));
        arrayList.add(new o7c(this.b, 4, new Class[]{fo5.class}, new String[]{"textView"}, (Drawable[]) null, (n7c) null, j6c.Ji));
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
        return getMessagesController().X1((Long) this.M.get(i)).first_name;
    }

    public final /* synthetic */ void k0(ArrayList arrayList, ArrayList arrayList2, CountDownLatch countDownLatch) {
        arrayList.addAll(sr7.a0(this.currentAccount).k0(arrayList2));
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
            ik1 ik1Var = this.f;
            if (z) {
                ik1Var.setAlpha(1.0f);
                this.f.setVisibility(4);
                this.n.setAlpha(1.0f);
                this.n.setVisibility(0);
                return;
            }
            ik1Var.setAlpha(1.0f);
            this.f.setVisibility(0);
            this.n.setAlpha(0.0f);
            this.n.setVisibility(4);
            return;
        }
        this.h = new AnimatorSet();
        if (z) {
            this.n.setVisibility(0);
            AnimatorSet animatorSet2 = this.h;
            ik1 ik1Var2 = this.f;
            Property property = View.ALPHA;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(ik1Var2, (Property<ik1, Float>) property, 0.0f), ObjectAnimator.ofFloat(this.n, (Property<jk1, Float>) property, 1.0f));
        } else {
            this.f.setVisibility(0);
            AnimatorSet animatorSet3 = this.h;
            ik1 ik1Var3 = this.f;
            Property property2 = View.ALPHA;
            animatorSet3.playTogether(ObjectAnimator.ofFloat(ik1Var3, (Property<ik1, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.n, (Property<jk1, Float>) property2, 0.0f));
        }
        this.h.setDuration(180L);
        this.h.addListener(new ro4((byte) 5, this, z));
        this.h.start();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        this.P.h(i, i2, intent);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        kk1 kk1Var = this.c;
        if (kk1Var == null || !kk1Var.e) {
            return super.onBackPressed(z);
        }
        if (!z) {
            return false;
        }
        kk1Var.m(true);
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        co5 co5Var;
        v18.f(this.currentAccount).b(this, 2);
        v18.f(this.currentAccount).b(this, v18.T);
        v18.f(this.currentAccount).b(this, v18.U);
        fz5 fz5Var = new fz5(2, true, true);
        this.P = fz5Var;
        fz5Var.a = this;
        fz5Var.b = this;
        long[] longArray = getArguments().getLongArray("result");
        if (longArray != null) {
            this.M = new ArrayList(longArray.length);
            int i = 0;
            while (i < longArray.length) {
                i = mke.f(i, 1, longArray[i], this.M);
            }
        }
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < this.M.size(); i2++) {
            Long l = (Long) this.M.get(i2);
            if (getMessagesController().X1(l) == null) {
                arrayList.add(l);
            }
        }
        if (arrayList.isEmpty()) {
            co5Var = this;
        } else {
            CountDownLatch countDownLatch = new CountDownLatch(1);
            ArrayList arrayList2 = new ArrayList();
            co5Var = this;
            sr7.a0(this.currentAccount).a.b(new yf5(co5Var, arrayList2, arrayList, countDownLatch, (byte) 5));
            try {
                countDownLatch.await();
            } catch (Exception e) {
                pj4.g(e, true);
            }
            if (arrayList.size() != arrayList2.size() || arrayList2.isEmpty()) {
                return false;
            }
            int size = arrayList2.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList2.get(i3);
                i3++;
                co5Var.getMessagesController().j4((TLRPC.User) obj, true, false);
            }
        }
        co5Var.Y = co5Var.getUserConfig().t0 * 60;
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        v18.f(this.currentAccount).n(this, 2);
        v18.f(this.currentAccount).n(this, v18.T);
        v18.f(this.currentAccount).n(this, v18.U);
        this.P.c();
        if (this.X != 0) {
            ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.X, true);
        }
        kk1 kk1Var = this.c;
        if (kk1Var != null) {
            kk1Var.q();
        }
        cm.B2(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        kk1 kk1Var = this.c;
        if (kk1Var != null) {
            kk1Var.u();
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
        kk1 kk1Var = this.c;
        if (kk1Var != null) {
            kk1Var.v();
        }
        ao5 ao5Var = this.a;
        if (ao5Var != null) {
            ao5Var.f();
        }
        this.P.k();
        cm.Y2(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
        } catch (Exception e) {
            pj4.g(e, true);
        }
        try {
            bn9 bn9Var = this.b;
            if (bn9Var != null) {
                bn9Var.E1();
                if (this.b.getFastScroll() != null) {
                    this.b.getFastScroll().invalidate();
                }
            }
            kk1 kk1Var = this.c;
            if (kk1Var == null || kk1Var.getEditText() == null) {
                return;
            }
            this.c.getEditText().setCursorColor(getThemedColor(j6c.A6));
            this.c.getEditText().v(getThemedColor(j6c.e6), getThemedColor(j6c.f6), getThemedColor(j6c.j7));
        } catch (Exception e2) {
            pj4.g(e2, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z) {
            kk1 kk1Var = this.c;
            sz3 sz3Var = kk1Var.a;
            sz3Var.requestFocus();
            xz3 xz3Var = kk1Var.T;
            if (xz3Var != null) {
                ((d42) ((sud) xz3Var).b).v(sz3Var);
            } else {
                cm.H3(sz3Var);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void restoreSelfArgs(Bundle bundle) {
        fz5 fz5Var = this.P;
        if (fz5Var != null) {
            fz5Var.f = bundle.getString("path");
        }
        String string = bundle.getString("nameTextView");
        if (string != null) {
            kk1 kk1Var = this.c;
            if (kk1Var != null) {
                kk1Var.setText(string);
            } else {
                this.Q = string;
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void saveSelfArgs(Bundle bundle) {
        String str;
        fz5 fz5Var = this.P;
        if (fz5Var != null && (str = fz5Var.f) != null) {
            bundle.putString("path", str);
        }
        kk1 kk1Var = this.c;
        if (kk1Var != null) {
            String obj = kk1Var.getText().toString();
            if (obj.length() != 0) {
                bundle.putString("nameTextView", obj);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override // ez5
    public final void a0() {
    }
}
