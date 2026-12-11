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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ji5 extends e implements nu7, kt5 {
    public TLRPC.InputFile E;
    public TLRPC.InputFile F;
    public TLRPC.VideoSize G;
    public String H;
    public double I;
    public ArrayList J;
    public boolean K;
    public boolean L;
    public lt5 M;
    public String N;
    public final int O;
    public final boolean P;
    public z99 Q;
    public final boolean R;
    public String S;
    public final Location T;
    public int U;
    public int V;
    public pa6 W;
    public ii5 X;
    public hi5 a;
    public ye9 b;
    public nj1 c;
    public uc0 d;
    public k91 e;
    public lj1 f;
    public AnimatorSet h;
    public mj1 n;
    public final zc0 r;
    public FrameLayout s;
    public tta w;
    public TLRPC.FileLocation x;
    public TLRPC.FileLocation y;

    public ji5(Bundle bundle) {
        super(bundle);
        this.O = bundle.getInt("chatType", 0);
        this.r = new zc0((ewb) null);
        this.S = bundle.getString("address");
        this.T = (Location) bundle.getParcelable("location");
        this.R = bundle.getBoolean("forImport", false);
        this.N = bundle.getString("title", null);
        this.P = bundle.getBoolean("canToggleTopics", true);
    }

    @Override // kt5
    public final void J(float f) {
        mj1 mj1Var = this.n;
        if (mj1Var == null) {
            return;
        }
        mj1Var.setProgress(f);
    }

    @Override // kt5
    public final void P(boolean z, boolean z2) {
        mj1 mj1Var = this.n;
        if (mj1Var == null) {
            return;
        }
        mj1Var.setProgress(0.0f);
    }

    @Override // kt5
    public final void V(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        am.f3(new kj1((e) this, inputFile, inputFile2, videoSize, str, d, photoSize2, photoSize, (byte) 4));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(jwb.H6));
        hashSet.add(Integer.valueOf(jwb.G6));
        hashSet.add(Integer.valueOf(jwb.U7));
        hashSet.add(Integer.valueOf(jwb.T7));
        hashSet.add(Integer.valueOf(jwb.S7));
        hashSet.add(Integer.valueOf(jwb.R7));
        hashSet.add(Integer.valueOf(jwb.Q7));
        hashSet.add(Integer.valueOf(jwb.P7));
        hashSet.add(Integer.valueOf(jwb.O7));
        hashSet.add(Integer.valueOf(jwb.J7));
        hashSet.add(Integer.valueOf(jwb.y6));
        hashSet.add(Integer.valueOf(jwb.n6));
        hashSet.add(Integer.valueOf(jwb.L6));
        hashSet.add(Integer.valueOf(jwb.b7));
        hashSet.add(Integer.valueOf(jwb.d7));
        hashSet.add(Integer.valueOf(jwb.i6));
        hashSet.add(Integer.valueOf(jwb.t8));
        hashSet.add(Integer.valueOf(jwb.A8));
        hashSet.add(Integer.valueOf(jwb.v8));
        hashSet.add(Integer.valueOf(jwb.s8));
        hashSet.add(Integer.valueOf(jwb.d6));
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
        this.simpleActionBar.setTitle(jh6.M0(2131748000, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new ii2(this, (byte) 25));
        this.w = this.simpleActionBar.C(1, jh6.M0(2131751712, null), null, null);
        byte b = 3;
        rz0 rz0Var = new rz0(this, context, b);
        this.fragmentView = rz0Var;
        rz0Var.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        byte b2 = 8;
        this.fragmentView.setOnTouchListener(new y52((byte) 8));
        FrameLayout frameLayout = new FrameLayout(context);
        this.s = frameLayout;
        frameLayout.setLayoutParams(new lf9(-1, -2));
        uc0 uc0Var = new uc0((byte) 5, context, this);
        this.d = uc0Var;
        int i = this.O;
        uc0Var.setRoundRadius(am.M(i == 5 ? 16.0f : 32.0f));
        zc0 zc0Var = this.r;
        zc0Var.j(5L, null, null, null);
        this.d.setImageDrawable(zc0Var);
        this.d.setContentDescription(jh6.M0(2131752082, null));
        FrameLayout frameLayout2 = this.s;
        uc0 uc0Var2 = this.d;
        boolean z = jh6.a0;
        frameLayout2.addView(uc0Var2, b1f.d(64, 64.0f, (z ? 5 : 3) | 48, z ? 0.0f : 16.0f, 12.0f, z ? 16.0f : 0.0f, 12.0f));
        Paint paint = new Paint(1);
        paint.setColor(1426063360);
        k91 k91Var = new k91((Object) this, context, (Object) paint, (byte) 10);
        this.e = k91Var;
        FrameLayout frameLayout3 = this.s;
        boolean z2 = jh6.a0;
        frameLayout3.addView(k91Var, b1f.d(64, 64.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : 16.0f, 12.0f, z2 ? 16.0f : 0.0f, 12.0f));
        this.e.setOnClickListener(new tf5(this, b2));
        this.Q = new z99(R.raw.camera, am.M(60.0f), am.M(60.0f), false, null);
        lj1 lj1Var = new lj1(b, context, this);
        this.f = lj1Var;
        lj1Var.setScaleType(ImageView.ScaleType.CENTER);
        this.f.setAnimation(this.Q);
        this.f.setEnabled(false);
        this.f.setClickable(false);
        this.f.setPadding(am.M(0.0f), 0, 0, am.M(1.0f));
        FrameLayout frameLayout4 = this.s;
        lj1 lj1Var2 = this.f;
        boolean z3 = jh6.a0;
        frameLayout4.addView(lj1Var2, b1f.d(64, 64.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : 15.0f, 12.0f, z3 ? 15.0f : 0.0f, 12.0f));
        mj1 mj1Var = new mj1(this, context, r8);
        this.n = mj1Var;
        mj1Var.setSize(am.M(30.0f));
        this.n.setProgressColor(-1);
        this.n.setNoProgress(false);
        FrameLayout frameLayout5 = this.s;
        mj1 mj1Var2 = this.n;
        boolean z4 = jh6.a0;
        frameLayout5.addView(mj1Var2, b1f.d(64, 64.0f, (z4 ? 5 : 3) | 48, z4 ? 0.0f : 16.0f, 12.0f, z4 ? 16.0f : 0.0f, 12.0f));
        f0(false, false);
        nj1 nj1Var2 = new nj1(context, rz0Var, this, 0, false, null, (byte) 1);
        this.c = nj1Var2;
        nj1Var2.K = true;
        nj1Var2.setHint(jh6.M0((i == 0 || i == 4 || i == 5) ? 2131751081 : 2131751080, null));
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
                lf4.g(e, true);
            }
            if (size == 2) {
                str2 = jh6.a0("GroupCreateMembersTwo", null, 2131749180, f.first_name, d0(0));
            } else if (size == 3) {
                str2 = jh6.a0("GroupCreateMembersThree", null, 2131749181, f.first_name, d0(0), d0(1));
            } else if (size != 4) {
                if (size == 5) {
                    str2 = jh6.a0("GroupCreateMembersFive", null, 2131749183, f.first_name, d0(0), d0(1), d0(2), d0(3));
                }
                if (!TextUtils.isEmpty(str2)) {
                    this.c.setText(str2);
                    nj1 nj1Var4 = this.c;
                    nj1Var4.A(0, nj1Var4.getText().length());
                }
            } else {
                str2 = jh6.a0("GroupCreateMembersFour", null, 2131749182, f.first_name, d0(0), d0(1), d0(2));
            }
            if (!TextUtils.isEmpty(str2)) {
            }
        }
        this.c.setFilters(new InputFilter[]{new InputFilter.LengthFilter(100)});
        this.c.getEditText().addTextChangedListener(new d7(this, (byte) 27));
        this.w.a(this.c.a.length() > 0, false);
        FrameLayout frameLayout6 = this.s;
        nj1 nj1Var5 = this.c;
        boolean z5 = jh6.a0;
        frameLayout6.addView(nj1Var5, b1f.d(-1, -2.0f, 16, z5 ? 5.0f : 96.0f, 0.0f, z5 ? 96.0f : 5.0f, 0.0f));
        ye9 ye9Var = new ye9(context, null);
        this.b = ye9Var;
        ye9Var.y1();
        this.b.setSectionsDrawBackground(true);
        this.W = new pa6(1, false);
        ye9 ye9Var2 = this.b;
        hi5 hi5Var = new hi5(this, context);
        this.a = hi5Var;
        ye9Var2.setAdapter(hi5Var);
        this.b.setLayoutManager(this.W);
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setVerticalScrollbarPosition(jh6.a0 ? (byte) 1 : (byte) 2);
        rz0Var.addView(this.b, 0, b1f.c(-1.0f, -1));
        this.b.setOnScrollListener(new pq2(this, (byte) 20));
        this.b.setOnItemClickListener(new fi5(this));
        return this.fragmentView;
    }

    public final String d0(int i) {
        return getMessagesController().X1((Long) this.J.get(i)).first_name;
    }

    @Override // nu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == 2) {
            if (this.b != null) {
                int intValue = ((Integer) objArr[0]).intValue();
                int i3 = li7.w5;
                if ((intValue & 2) == 0 && (intValue & 1) == 0 && (intValue & 4) == 0) {
                    return;
                }
                int childCount = this.b.getChildCount();
                for (int i4 = 0; i4 < childCount; i4++) {
                    View childAt = this.b.getChildAt(i4);
                    if (childAt instanceof mi5) {
                        ((mi5) childAt).f(intValue);
                    }
                }
                return;
            }
            return;
        }
        if (i == ru7.U) {
            this.U = 0;
            this.L = false;
            tta ttaVar = this.w;
            if (ttaVar != null) {
                ttaVar.b(false);
            }
            nj1 nj1Var = this.c;
            if (nj1Var != null) {
                nj1Var.setEnabled(true);
                return;
            }
            return;
        }
        if (i == ru7.T) {
            this.U = 0;
            long longValue = ((Long) objArr[0]).longValue();
            ii5 ii5Var = this.X;
            if (ii5Var != null) {
                ii5Var.a(this, longValue);
            } else {
                ru7.f(this.currentAccount).k(ru7.s, new Object[0]);
                Bundle bundle = new Bundle();
                bundle.putLong("chat_id", longValue);
                bundle.putBoolean("just_created_chat", true);
                presentFragment(new hw1(bundle), true);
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

    @Override // kt5
    public final boolean e() {
        return true;
    }

    public final /* synthetic */ void e0(ArrayList arrayList, ArrayList arrayList2, CountDownLatch countDownLatch) {
        arrayList.addAll(zk7.a0(this.currentAccount).k0(arrayList2));
        countDownLatch.countDown();
    }

    public final void f0(boolean z, boolean z2) {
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
        this.h.addListener(new ri4((byte) 6, this, z));
        this.h.start();
    }

    @Override // kt5
    public final vk8 getCloseIntoObject() {
        return null;
    }

    @Override // kt5
    public final String getInitialSearchString() {
        return this.c.getText().toString();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ye9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new jxb(this.b, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.l7));
        arrayList.add(new jxb(this.b, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.m7));
        arrayList.add(new jxb(this.b, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.n7));
        arrayList.add(new jxb(this.c, TLObject.FLAG_23, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.Mi));
        arrayList.add(new jxb(this.c, 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.Ni));
        arrayList.add(new jxb(this.c, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.k6));
        arrayList.add(new jxb(this.c, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.l6));
        arrayList.add(new jxb(this.b, 4, new Class[]{mi5.class}, new String[]{"textView"}, (Drawable[]) null, (ixb) null, jwb.Pi));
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
        ji5 ji5Var;
        ru7.f(this.currentAccount).b(this, 2);
        ru7.f(this.currentAccount).b(this, ru7.T);
        ru7.f(this.currentAccount).b(this, ru7.U);
        lt5 lt5Var = new lt5(2, true, true);
        this.M = lt5Var;
        lt5Var.a = this;
        lt5Var.b = this;
        long[] longArray = getArguments().getLongArray("result");
        if (longArray != null) {
            this.J = new ArrayList(longArray.length);
            int i = 0;
            while (i < longArray.length) {
                i = z7f.c(i, 1, longArray[i], this.J);
            }
        }
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < this.J.size(); i2++) {
            Long l = (Long) this.J.get(i2);
            if (getMessagesController().X1(l) == null) {
                arrayList.add(l);
            }
        }
        if (arrayList.isEmpty()) {
            ji5Var = this;
        } else {
            CountDownLatch countDownLatch = new CountDownLatch(1);
            ArrayList arrayList2 = new ArrayList();
            ji5Var = this;
            zk7.a0(this.currentAccount).a.b(new tb5(ji5Var, arrayList2, arrayList, countDownLatch, (byte) 4));
            try {
                countDownLatch.await();
            } catch (Exception e) {
                lf4.g(e, true);
            }
            if (arrayList.size() != arrayList2.size() || arrayList2.isEmpty()) {
                return false;
            }
            int size = arrayList2.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList2.get(i3);
                i3++;
                ji5Var.getMessagesController().j4((TLRPC.User) obj, true, false);
            }
        }
        ji5Var.V = ji5Var.getUserConfig().q0 * 60;
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ru7.f(this.currentAccount).n(this, 2);
        ru7.f(this.currentAccount).n(this, ru7.T);
        ru7.f(this.currentAccount).n(this, ru7.U);
        this.M.c();
        if (this.U != 0) {
            ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.U, true);
        }
        nj1 nj1Var = this.c;
        if (nj1Var != null) {
            nj1Var.q();
        }
        am.B2(getParentActivity(), this.classGuid);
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
        hi5 hi5Var = this.a;
        if (hi5Var != null) {
            hi5Var.f();
        }
        this.M.k();
        am.Y2(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
        } catch (Exception e) {
            lf4.g(e, true);
        }
        try {
            ye9 ye9Var = this.b;
            if (ye9Var != null) {
                ye9Var.E1();
                if (this.b.getFastScroll() != null) {
                    this.b.getFastScroll().invalidate();
                }
            }
            nj1 nj1Var = this.c;
            if (nj1Var == null || nj1Var.getEditText() == null) {
                return;
            }
            this.c.getEditText().setCursorColor(getThemedColor(jwb.G6));
            this.c.getEditText().v(getThemedColor(jwb.k6), getThemedColor(jwb.l6), getThemedColor(jwb.p7));
        } catch (Exception e2) {
            lf4.g(e2, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z) {
            nj1 nj1Var = this.c;
            pw3 pw3Var = nj1Var.a;
            pw3Var.requestFocus();
            uw3 uw3Var = nj1Var.Q;
            if (uw3Var != null) {
                ((b32) ((xhd) uw3Var).a).w(pw3Var);
            } else {
                am.H3(pw3Var);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void restoreSelfArgs(Bundle bundle) {
        lt5 lt5Var = this.M;
        if (lt5Var != null) {
            lt5Var.f = bundle.getString("path");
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
        lt5 lt5Var = this.M;
        if (lt5Var != null && (str = lt5Var.f) != null) {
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

    @Override // kt5
    public final boolean y() {
        return false;
    }

    @Override // kt5
    public final void U() {
    }
}
