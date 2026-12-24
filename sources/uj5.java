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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class uj5 extends e implements tw7, uu5 {
    public TLRPC.InputFile E;
    public TLRPC.InputFile F;
    public TLRPC.VideoSize G;
    public String H;
    public double I;
    public ArrayList J;
    public boolean K;
    public boolean L;
    public vu5 M;
    public String N;
    public final int O;
    public final boolean P;
    public cd9 Q;
    public final boolean R;
    public String S;
    public final Location T;
    public int U;
    public int V;
    public cc6 W;
    public tj5 X;
    public sj5 a;
    public bi9 b;
    public nj1 c;
    public vc0 d;
    public k91 e;
    public lj1 f;
    public AnimatorSet h;
    public mj1 n;
    public final ad0 r;
    public FrameLayout s;
    public gxa w;
    public TLRPC.FileLocation x;
    public TLRPC.FileLocation y;

    public uj5(Bundle bundle) {
        super(bundle);
        this.O = bundle.getInt("chatType", 0);
        this.r = new ad0((k0c) null);
        this.S = bundle.getString("address");
        this.T = (Location) bundle.getParcelable("location");
        this.R = bundle.getBoolean("forImport", false);
        this.N = bundle.getString("title", null);
        this.P = bundle.getBoolean("canToggleTopics", true);
    }

    @Override // uu5
    public final void I(float f) {
        mj1 mj1Var = this.n;
        if (mj1Var == null) {
            return;
        }
        mj1Var.setProgress(f);
    }

    @Override // uu5
    public final void O(boolean z, boolean z2) {
        mj1 mj1Var = this.n;
        if (mj1Var == null) {
            return;
        }
        mj1Var.setProgress(0.0f);
    }

    @Override // uu5
    public final void U(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        bm.g3(new kj1((e) this, inputFile, inputFile2, videoSize, str, d, photoSize2, photoSize, (byte) 4));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(p0c.B6));
        hashSet.add(Integer.valueOf(p0c.A6));
        hashSet.add(Integer.valueOf(p0c.O7));
        hashSet.add(Integer.valueOf(p0c.N7));
        hashSet.add(Integer.valueOf(p0c.M7));
        hashSet.add(Integer.valueOf(p0c.L7));
        hashSet.add(Integer.valueOf(p0c.K7));
        hashSet.add(Integer.valueOf(p0c.J7));
        hashSet.add(Integer.valueOf(p0c.I7));
        hashSet.add(Integer.valueOf(p0c.D7));
        hashSet.add(Integer.valueOf(p0c.s6));
        hashSet.add(Integer.valueOf(p0c.h6));
        hashSet.add(Integer.valueOf(p0c.F6));
        hashSet.add(Integer.valueOf(p0c.V6));
        hashSet.add(Integer.valueOf(p0c.X6));
        hashSet.add(Integer.valueOf(p0c.c6));
        hashSet.add(Integer.valueOf(p0c.n8));
        hashSet.add(Integer.valueOf(p0c.u8));
        hashSet.add(Integer.valueOf(p0c.p8));
        hashSet.add(Integer.valueOf(p0c.m8));
        hashSet.add(Integer.valueOf(p0c.X5));
    }

    public final String c0(int i) {
        return getMessagesController().Z1((Long) this.J.get(i)).first_name;
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x02b8  */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View createView(Context context) {
        nj1 nj1Var = this.c;
        if (nj1Var != null) {
            nj1Var.q();
        }
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(wi6.M0(2131747935, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new ui2(this, (byte) 25));
        this.w = this.simpleActionBar.C(1, wi6.M0(2131751709, null), null, null);
        byte b = 3;
        nz0 nz0Var = new nz0(this, context, b);
        this.fragmentView = nz0Var;
        nz0Var.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        this.fragmentView.setOnTouchListener(new s52((byte) 8));
        FrameLayout frameLayout = new FrameLayout(context);
        this.s = frameLayout;
        frameLayout.setLayoutParams(new oi9(-1, -2));
        vc0 vc0Var = new vc0((byte) 5, context, this);
        this.d = vc0Var;
        int i = this.O;
        vc0Var.setRoundRadius(bm.M(i == 5 ? 16.0f : 32.0f));
        ad0 ad0Var = this.r;
        ad0Var.j(5L, null, null, null);
        this.d.setImageDrawable(ad0Var);
        this.d.setContentDescription(wi6.M0(2131752079, null));
        FrameLayout frameLayout2 = this.s;
        vc0 vc0Var2 = this.d;
        boolean z = wi6.a0;
        frameLayout2.addView(vc0Var2, o6f.d(64, 64.0f, (z ? 5 : 3) | 48, z ? 0.0f : 16.0f, 12.0f, z ? 16.0f : 0.0f, 12.0f));
        Paint paint = new Paint(1);
        paint.setColor(1426063360);
        byte b2 = 9;
        k91 k91Var = new k91(this, context, paint, b2);
        this.e = k91Var;
        FrameLayout frameLayout3 = this.s;
        boolean z2 = wi6.a0;
        frameLayout3.addView(k91Var, o6f.d(64, 64.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : 16.0f, 12.0f, z2 ? 16.0f : 0.0f, 12.0f));
        this.e.setOnClickListener(new uf5(this, b2));
        this.Q = new cd9(R.raw.camera, bm.M(60.0f), bm.M(60.0f), false, null);
        lj1 lj1Var = new lj1(b, context, this);
        this.f = lj1Var;
        lj1Var.setScaleType(ImageView.ScaleType.CENTER);
        this.f.setAnimation(this.Q);
        this.f.setEnabled(false);
        this.f.setClickable(false);
        this.f.setPadding(bm.M(0.0f), 0, 0, bm.M(1.0f));
        FrameLayout frameLayout4 = this.s;
        lj1 lj1Var2 = this.f;
        boolean z3 = wi6.a0;
        frameLayout4.addView(lj1Var2, o6f.d(64, 64.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : 15.0f, 12.0f, z3 ? 15.0f : 0.0f, 12.0f));
        mj1 mj1Var = new mj1(this, context, r8);
        this.n = mj1Var;
        mj1Var.setSize(bm.M(30.0f));
        this.n.setProgressColor(-1);
        this.n.setNoProgress(false);
        FrameLayout frameLayout5 = this.s;
        mj1 mj1Var2 = this.n;
        boolean z4 = wi6.a0;
        frameLayout5.addView(mj1Var2, o6f.d(64, 64.0f, (z4 ? 5 : 3) | 48, z4 ? 0.0f : 16.0f, 12.0f, z4 ? 16.0f : 0.0f, 12.0f));
        e0(false, false);
        nj1 nj1Var2 = new nj1(context, nz0Var, this, 0, false, null, (byte) 1);
        this.c = nj1Var2;
        nj1Var2.K = true;
        nj1Var2.setHint(wi6.M0((i == 0 || i == 4 || i == 5) ? 2131751078 : 2131751077, null));
        String str = this.N;
        if (str != null) {
            this.c.setText(str);
            nj1 nj1Var3 = this.c;
            nj1Var3.setSelection(nj1Var3.getText().length());
            this.N = null;
        }
        TLRPC.User f = getUserConfig().f();
        int size = this.J.size() + 1;
        if (size >= 2 && size <= 5 && TextUtils.isEmpty(this.c.getText())) {
            String str2 = "";
            try {
            } catch (Exception e) {
                zf4.g(e, true);
            }
            if (size == 2) {
                str2 = wi6.a0("GroupCreateMembersTwo", null, 2131749122, f.first_name, c0(0));
            } else if (size == 3) {
                str2 = wi6.a0("GroupCreateMembersThree", null, 2131749123, f.first_name, c0(0), c0(1));
            } else if (size != 4) {
                if (size == 5) {
                    str2 = wi6.a0("GroupCreateMembersFive", null, 2131749125, f.first_name, c0(0), c0(1), c0(2), c0(3));
                }
                if (!TextUtils.isEmpty(str2)) {
                    this.c.setText(str2);
                    nj1 nj1Var4 = this.c;
                    nj1Var4.A(0, nj1Var4.getText().length());
                }
            } else {
                str2 = wi6.a0("GroupCreateMembersFour", null, 2131749124, f.first_name, c0(0), c0(1), c0(2));
            }
            if (!TextUtils.isEmpty(str2)) {
            }
        }
        this.c.setFilters(new InputFilter[]{new InputFilter.LengthFilter(100)});
        this.c.getEditText().addTextChangedListener(new d7(this, (byte) 27));
        this.w.a(this.c.a.length() > 0, false);
        FrameLayout frameLayout6 = this.s;
        nj1 nj1Var5 = this.c;
        boolean z5 = wi6.a0;
        frameLayout6.addView(nj1Var5, o6f.d(-1, -2.0f, 16, z5 ? 5.0f : 96.0f, 0.0f, z5 ? 96.0f : 5.0f, 0.0f));
        bi9 bi9Var = new bi9(context, null);
        this.b = bi9Var;
        bi9Var.z1();
        this.b.setSectionsDrawBackground(true);
        this.W = new cc6(1, false);
        bi9 bi9Var2 = this.b;
        sj5 sj5Var = new sj5(this, context);
        this.a = sj5Var;
        bi9Var2.setAdapter(sj5Var);
        this.b.setLayoutManager(this.W);
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setVerticalScrollbarPosition(wi6.a0 ? (byte) 1 : (byte) 2);
        nz0Var.addView(this.b, 0, o6f.c(-1.0f, -1));
        this.b.setOnScrollListener(new zq2(this, (byte) 20));
        this.b.setOnItemClickListener(new qj5(this));
        return this.fragmentView;
    }

    @Override // uu5
    public final boolean d() {
        return true;
    }

    public final /* synthetic */ void d0(ArrayList arrayList, ArrayList arrayList2, CountDownLatch countDownLatch) {
        arrayList.addAll(en7.a0(this.currentAccount).k0(arrayList2));
        countDownLatch.countDown();
    }

    @Override // tw7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == 2) {
            if (this.b != null) {
                int intValue = ((Integer) objArr[0]).intValue();
                int i3 = pk7.w5;
                if ((intValue & 2) == 0 && (intValue & 1) == 0 && (intValue & 4) == 0) {
                    return;
                }
                int childCount = this.b.getChildCount();
                for (int i4 = 0; i4 < childCount; i4++) {
                    View childAt = this.b.getChildAt(i4);
                    if (childAt instanceof xj5) {
                        ((xj5) childAt).f(intValue);
                    }
                }
                return;
            }
            return;
        }
        if (i == xw7.U) {
            this.U = 0;
            this.L = false;
            gxa gxaVar = this.w;
            if (gxaVar != null) {
                gxaVar.b(false);
            }
            nj1 nj1Var = this.c;
            if (nj1Var != null) {
                nj1Var.setEnabled(true);
                return;
            }
            return;
        }
        if (i == xw7.T) {
            this.U = 0;
            long longValue = ((Long) objArr[0]).longValue();
            tj5 tj5Var = this.X;
            if (tj5Var != null) {
                tj5Var.a(this, longValue);
            } else {
                xw7.f(this.currentAccount).k(xw7.s, new Object[0]);
                Bundle bundle = new Bundle();
                bundle.putLong("chat_id", longValue);
                bundle.putBoolean("just_created_chat", true);
                presentFragment(new zv1(bundle), true);
            }
            if (this.E == null && this.F == null && this.G == null) {
                return;
            }
            getMessagesController().z(longValue, null, this.E, this.F, this.G, this.I, this.H, this.x, this.y, null);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void dismissCurrentDialog() {
        if (this.M.f(this.visibleDialog)) {
            return;
        }
        super.dismissCurrentDialog();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean dismissDialogOnPause(Dialog dialog) {
        return dialog != this.M.c && super.dismissDialogOnPause(dialog);
    }

    public final void e0(boolean z, boolean z2) {
        if (this.f == null) {
            return;
        }
        AnimatorSet animatorSet = this.h;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.h = null;
        }
        if (!z2) {
            lj1 lj1Var = this.f;
            if (z) {
                lj1Var.setAlpha(1.0f);
                this.f.setVisibility(4);
                this.n.setAlpha(1.0f);
                this.n.setVisibility(0);
                return;
            }
            lj1Var.setAlpha(1.0f);
            this.f.setVisibility(0);
            this.n.setAlpha(0.0f);
            this.n.setVisibility(4);
            return;
        }
        this.h = new AnimatorSet();
        if (z) {
            this.n.setVisibility(0);
            AnimatorSet animatorSet2 = this.h;
            lj1 lj1Var2 = this.f;
            Property property = View.ALPHA;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(lj1Var2, (Property<lj1, Float>) property, 0.0f), ObjectAnimator.ofFloat(this.n, (Property<mj1, Float>) property, 1.0f));
        } else {
            this.f.setVisibility(0);
            AnimatorSet animatorSet3 = this.h;
            lj1 lj1Var3 = this.f;
            Property property2 = View.ALPHA;
            animatorSet3.playTogether(ObjectAnimator.ofFloat(lj1Var3, (Property<lj1, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.n, (Property<mj1, Float>) property2, 0.0f));
        }
        this.h.setDuration(180L);
        this.h.addListener(new xk4((byte) 5, this, z));
        this.h.start();
    }

    @Override // uu5
    public final rn8 getCloseIntoObject() {
        return null;
    }

    @Override // uu5
    public final String getInitialSearchString() {
        return this.c.getText().toString();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final bi9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new t1c(this.b, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.f7));
        arrayList.add(new t1c(this.b, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.g7));
        arrayList.add(new t1c(this.b, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.h7));
        arrayList.add(new t1c(this.c, TLObject.FLAG_23, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.Gi));
        arrayList.add(new t1c(this.c, 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.Hi));
        arrayList.add(new t1c(this.c, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.e6));
        arrayList.add(new t1c(this.c, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.f6));
        arrayList.add(new t1c(this.b, 4, new Class[]{xj5.class}, new String[]{"textView"}, (Drawable[]) null, (s1c) null, p0c.Ji));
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

    @Override // org.telegram.ui.ActionBar.e
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        this.M.h(i, i2, intent);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        nj1 nj1Var = this.c;
        if (nj1Var == null || !nj1Var.e) {
            return super.onBackPressed(z);
        }
        if (!z) {
            return false;
        }
        nj1Var.m(true);
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        uj5 uj5Var;
        xw7.f(this.currentAccount).b(this, 2);
        xw7.f(this.currentAccount).b(this, xw7.T);
        xw7.f(this.currentAccount).b(this, xw7.U);
        vu5 vu5Var = new vu5(2, true, true);
        this.M = vu5Var;
        vu5Var.a = this;
        vu5Var.b = this;
        long[] longArray = getArguments().getLongArray("result");
        if (longArray != null) {
            this.J = new ArrayList(longArray.length);
            int i = 0;
            while (i < longArray.length) {
                i = pdf.c(i, 1, longArray[i], this.J);
            }
        }
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < this.J.size(); i2++) {
            Long l = (Long) this.J.get(i2);
            if (getMessagesController().Z1(l) == null) {
                arrayList.add(l);
            }
        }
        if (arrayList.isEmpty()) {
            uj5Var = this;
        } else {
            CountDownLatch countDownLatch = new CountDownLatch(1);
            ArrayList arrayList2 = new ArrayList();
            uj5Var = this;
            en7.a0(this.currentAccount).a.b(new hd5((Object) uj5Var, (Object) arrayList2, (Object) arrayList, (Object) countDownLatch, (byte) 3));
            try {
                countDownLatch.await();
            } catch (Exception e) {
                zf4.g(e, true);
            }
            if (arrayList.size() != arrayList2.size() || arrayList2.isEmpty()) {
                return false;
            }
            int size = arrayList2.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList2.get(i3);
                i3++;
                uj5Var.getMessagesController().l4((TLRPC.User) obj, true, false);
            }
        }
        uj5Var.V = uj5Var.getUserConfig().q0 * 60;
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        xw7.f(this.currentAccount).n(this, 2);
        xw7.f(this.currentAccount).n(this, xw7.T);
        xw7.f(this.currentAccount).n(this, xw7.U);
        this.M.c();
        if (this.U != 0) {
            ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.U, true);
        }
        nj1 nj1Var = this.c;
        if (nj1Var != null) {
            nj1Var.q();
        }
        bm.C2(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        nj1 nj1Var = this.c;
        if (nj1Var != null) {
            nj1Var.u();
        }
        this.M.i();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        this.M.j(i, strArr, iArr);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        nj1 nj1Var = this.c;
        if (nj1Var != null) {
            nj1Var.v();
        }
        sj5 sj5Var = this.a;
        if (sj5Var != null) {
            sj5Var.f();
        }
        this.M.k();
        bm.Z2(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
        } catch (Exception e) {
            zf4.g(e, true);
        }
        try {
            bi9 bi9Var = this.b;
            if (bi9Var != null) {
                bi9Var.F1();
                if (this.b.getFastScroll() != null) {
                    this.b.getFastScroll().invalidate();
                }
            }
            nj1 nj1Var = this.c;
            if (nj1Var == null || nj1Var.getEditText() == null) {
                return;
            }
            this.c.getEditText().setCursorColor(getThemedColor(p0c.A6));
            this.c.getEditText().v(getThemedColor(p0c.e6), getThemedColor(p0c.f6), getThemedColor(p0c.j7));
        } catch (Exception e2) {
            zf4.g(e2, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z) {
            nj1 nj1Var = this.c;
            hx3 hx3Var = nj1Var.a;
            hx3Var.requestFocus();
            mx3 mx3Var = nj1Var.Q;
            if (mx3Var != null) {
                ((u22) ((mnd) mx3Var).b).v(hx3Var);
            } else {
                bm.I3(hx3Var);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void restoreSelfArgs(Bundle bundle) {
        vu5 vu5Var = this.M;
        if (vu5Var != null) {
            vu5Var.f = bundle.getString("path");
        }
        String string = bundle.getString("nameTextView");
        if (string != null) {
            nj1 nj1Var = this.c;
            if (nj1Var != null) {
                nj1Var.setText(string);
            } else {
                this.N = string;
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void saveSelfArgs(Bundle bundle) {
        String str;
        vu5 vu5Var = this.M;
        if (vu5Var != null && (str = vu5Var.f) != null) {
            bundle.putString("path", str);
        }
        nj1 nj1Var = this.c;
        if (nj1Var != null) {
            String obj = nj1Var.getText().toString();
            if (obj.length() != 0) {
                bundle.putString("nameTextView", obj);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override // uu5
    public final boolean x() {
        return false;
    }

    @Override // uu5
    public final void T() {
    }
}
