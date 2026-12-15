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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class gj5 extends e implements nv7, hu5 {
    public TLRPC.InputFile E;
    public TLRPC.InputFile F;
    public TLRPC.VideoSize G;
    public String H;
    public double I;
    public ArrayList J;
    public boolean K;
    public boolean L;
    public iu5 M;
    public String N;
    public final int O;
    public final boolean P;
    public db9 Q;
    public final boolean R;
    public String S;
    public final Location T;
    public int U;
    public int V;
    public nb6 W;
    public fj5 X;
    public ej5 a;
    public dg9 b;
    public qj1 c;
    public vc0 d;
    public n91 e;
    public oj1 f;
    public AnimatorSet h;
    public pj1 n;
    public final ad0 r;
    public FrameLayout s;
    public eva w;
    public TLRPC.FileLocation x;
    public TLRPC.FileLocation y;

    public gj5(Bundle bundle) {
        super(bundle);
        this.O = bundle.getInt("chatType", 0);
        this.r = new ad0((yxb) null);
        this.S = bundle.getString("address");
        this.T = (Location) bundle.getParcelable("location");
        this.R = bundle.getBoolean("forImport", false);
        this.N = bundle.getString("title", null);
        this.P = bundle.getBoolean("canToggleTopics", true);
    }

    @Override // hu5
    public final void J(float f) {
        pj1 pj1Var = this.n;
        if (pj1Var == null) {
            return;
        }
        pj1Var.setProgress(f);
    }

    @Override // hu5
    public final void P(boolean z, boolean z2) {
        pj1 pj1Var = this.n;
        if (pj1Var == null) {
            return;
        }
        pj1Var.setProgress(0.0f);
    }

    @Override // hu5
    public final void V(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        bm.f3(new nj1((e) this, inputFile, inputFile2, videoSize, str, d, photoSize2, photoSize, (byte) 4));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(cyb.B6));
        hashSet.add(Integer.valueOf(cyb.A6));
        hashSet.add(Integer.valueOf(cyb.O7));
        hashSet.add(Integer.valueOf(cyb.N7));
        hashSet.add(Integer.valueOf(cyb.M7));
        hashSet.add(Integer.valueOf(cyb.L7));
        hashSet.add(Integer.valueOf(cyb.K7));
        hashSet.add(Integer.valueOf(cyb.J7));
        hashSet.add(Integer.valueOf(cyb.I7));
        hashSet.add(Integer.valueOf(cyb.D7));
        hashSet.add(Integer.valueOf(cyb.s6));
        hashSet.add(Integer.valueOf(cyb.h6));
        hashSet.add(Integer.valueOf(cyb.F6));
        hashSet.add(Integer.valueOf(cyb.V6));
        hashSet.add(Integer.valueOf(cyb.X6));
        hashSet.add(Integer.valueOf(cyb.c6));
        hashSet.add(Integer.valueOf(cyb.n8));
        hashSet.add(Integer.valueOf(cyb.u8));
        hashSet.add(Integer.valueOf(cyb.p8));
        hashSet.add(Integer.valueOf(cyb.m8));
        hashSet.add(Integer.valueOf(cyb.X5));
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x02b8  */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View createView(Context context) {
        qj1 qj1Var = this.c;
        if (qj1Var != null) {
            qj1Var.q();
        }
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(hi6.M0(2131747984, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new ui2(this, (byte) 25));
        this.w = this.simpleActionBar.C(1, hi6.M0(2131751712, null), null, null);
        byte b = 3;
        rz0 rz0Var = new rz0(this, context, b);
        this.fragmentView = rz0Var;
        rz0Var.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        byte b2 = 8;
        this.fragmentView.setOnTouchListener(new y52((byte) 8));
        FrameLayout frameLayout = new FrameLayout(context);
        this.s = frameLayout;
        frameLayout.setLayoutParams(new qg9(-1, -2));
        vc0 vc0Var = new vc0((byte) 5, context, this);
        this.d = vc0Var;
        int i = this.O;
        vc0Var.setRoundRadius(bm.M(i == 5 ? 16.0f : 32.0f));
        ad0 ad0Var = this.r;
        ad0Var.j(5L, null, null, null);
        this.d.setImageDrawable(ad0Var);
        this.d.setContentDescription(hi6.M0(2131752082, null));
        FrameLayout frameLayout2 = this.s;
        vc0 vc0Var2 = this.d;
        boolean z = hi6.a0;
        frameLayout2.addView(vc0Var2, h3f.d(64, 64.0f, (z ? 5 : 3) | 48, z ? 0.0f : 16.0f, 12.0f, z ? 16.0f : 0.0f, 12.0f));
        Paint paint = new Paint(1);
        paint.setColor(1426063360);
        n91 n91Var = new n91((Object) this, context, (Object) paint, (byte) 9);
        this.e = n91Var;
        FrameLayout frameLayout3 = this.s;
        boolean z2 = hi6.a0;
        frameLayout3.addView(n91Var, h3f.d(64, 64.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : 16.0f, 12.0f, z2 ? 16.0f : 0.0f, 12.0f));
        this.e.setOnClickListener(new qg5(this, b2));
        this.Q = new db9(R.raw.camera, bm.M(60.0f), bm.M(60.0f), false, null);
        oj1 oj1Var = new oj1(b, context, this);
        this.f = oj1Var;
        oj1Var.setScaleType(ImageView.ScaleType.CENTER);
        this.f.setAnimation(this.Q);
        this.f.setEnabled(false);
        this.f.setClickable(false);
        this.f.setPadding(bm.M(0.0f), 0, 0, bm.M(1.0f));
        FrameLayout frameLayout4 = this.s;
        oj1 oj1Var2 = this.f;
        boolean z3 = hi6.a0;
        frameLayout4.addView(oj1Var2, h3f.d(64, 64.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : 15.0f, 12.0f, z3 ? 15.0f : 0.0f, 12.0f));
        pj1 pj1Var = new pj1(this, context, r8);
        this.n = pj1Var;
        pj1Var.setSize(bm.M(30.0f));
        this.n.setProgressColor(-1);
        this.n.setNoProgress(false);
        FrameLayout frameLayout5 = this.s;
        pj1 pj1Var2 = this.n;
        boolean z4 = hi6.a0;
        frameLayout5.addView(pj1Var2, h3f.d(64, 64.0f, (z4 ? 5 : 3) | 48, z4 ? 0.0f : 16.0f, 12.0f, z4 ? 16.0f : 0.0f, 12.0f));
        f0(false, false);
        qj1 qj1Var2 = new qj1(context, rz0Var, this, 0, false, null, (byte) 1);
        this.c = qj1Var2;
        qj1Var2.K = true;
        qj1Var2.setHint(hi6.M0((i == 0 || i == 4 || i == 5) ? 2131751081 : 2131751080, null));
        String str = this.N;
        if (str != null) {
            this.c.setText(str);
            qj1 qj1Var3 = this.c;
            qj1Var3.setSelection(qj1Var3.getText().length());
            this.N = null;
        }
        TLRPC.User f = getUserConfig().f();
        int size = this.J.size() + 1;
        if (size >= 2 && size <= 5 && TextUtils.isEmpty(this.c.getText())) {
            String str2 = "";
            try {
            } catch (Exception e) {
                bg4.g(e, true);
            }
            if (size == 2) {
                str2 = hi6.a0("GroupCreateMembersTwo", null, 2131749171, f.first_name, d0(0));
            } else if (size == 3) {
                str2 = hi6.a0("GroupCreateMembersThree", null, 2131749172, f.first_name, d0(0), d0(1));
            } else if (size != 4) {
                if (size == 5) {
                    str2 = hi6.a0("GroupCreateMembersFive", null, 2131749174, f.first_name, d0(0), d0(1), d0(2), d0(3));
                }
                if (!TextUtils.isEmpty(str2)) {
                    this.c.setText(str2);
                    qj1 qj1Var4 = this.c;
                    qj1Var4.A(0, qj1Var4.getText().length());
                }
            } else {
                str2 = hi6.a0("GroupCreateMembersFour", null, 2131749173, f.first_name, d0(0), d0(1), d0(2));
            }
            if (!TextUtils.isEmpty(str2)) {
            }
        }
        this.c.setFilters(new InputFilter[]{new InputFilter.LengthFilter(100)});
        this.c.getEditText().addTextChangedListener(new d7(this, (byte) 27));
        this.w.a(this.c.a.length() > 0, false);
        FrameLayout frameLayout6 = this.s;
        qj1 qj1Var5 = this.c;
        boolean z5 = hi6.a0;
        frameLayout6.addView(qj1Var5, h3f.d(-1, -2.0f, 16, z5 ? 5.0f : 96.0f, 0.0f, z5 ? 96.0f : 5.0f, 0.0f));
        dg9 dg9Var = new dg9(context, null);
        this.b = dg9Var;
        dg9Var.y1();
        this.b.setSectionsDrawBackground(true);
        this.W = new nb6(1, false);
        dg9 dg9Var2 = this.b;
        ej5 ej5Var = new ej5(this, context);
        this.a = ej5Var;
        dg9Var2.setAdapter(ej5Var);
        this.b.setLayoutManager(this.W);
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setVerticalScrollbarPosition(hi6.a0 ? (byte) 1 : (byte) 2);
        rz0Var.addView(this.b, 0, h3f.c(-1.0f, -1));
        this.b.setOnScrollListener(new br2(this, (byte) 20));
        this.b.setOnItemClickListener(new cj5(this));
        return this.fragmentView;
    }

    public final String d0(int i) {
        return getMessagesController().X1((Long) this.J.get(i)).first_name;
    }

    @Override // nv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == 2) {
            if (this.b != null) {
                int intValue = ((Integer) objArr[0]).intValue();
                int i3 = lj7.w5;
                if ((intValue & 2) == 0 && (intValue & 1) == 0 && (intValue & 4) == 0) {
                    return;
                }
                int childCount = this.b.getChildCount();
                for (int i4 = 0; i4 < childCount; i4++) {
                    View childAt = this.b.getChildAt(i4);
                    if (childAt instanceof jj5) {
                        ((jj5) childAt).f(intValue);
                    }
                }
                return;
            }
            return;
        }
        if (i == rv7.U) {
            this.U = 0;
            this.L = false;
            eva evaVar = this.w;
            if (evaVar != null) {
                evaVar.b(false);
            }
            qj1 qj1Var = this.c;
            if (qj1Var != null) {
                qj1Var.setEnabled(true);
                return;
            }
            return;
        }
        if (i == rv7.T) {
            this.U = 0;
            long longValue = ((Long) objArr[0]).longValue();
            fj5 fj5Var = this.X;
            if (fj5Var != null) {
                fj5Var.a(this, longValue);
            } else {
                rv7.f(this.currentAccount).k(rv7.s, new Object[0]);
                Bundle bundle = new Bundle();
                bundle.putLong("chat_id", longValue);
                bundle.putBoolean("just_created_chat", true);
                presentFragment(new gw1(bundle), true);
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

    @Override // hu5
    public final boolean e() {
        return true;
    }

    public final /* synthetic */ void e0(ArrayList arrayList, ArrayList arrayList2, CountDownLatch countDownLatch) {
        arrayList.addAll(zl7.a0(this.currentAccount).k0(arrayList2));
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
            oj1 oj1Var = this.f;
            if (z) {
                oj1Var.setAlpha(1.0f);
                this.f.setVisibility(4);
                this.n.setAlpha(1.0f);
                this.n.setVisibility(0);
                return;
            }
            oj1Var.setAlpha(1.0f);
            this.f.setVisibility(0);
            this.n.setAlpha(0.0f);
            this.n.setVisibility(4);
            return;
        }
        this.h = new AnimatorSet();
        if (z) {
            this.n.setVisibility(0);
            AnimatorSet animatorSet2 = this.h;
            oj1 oj1Var2 = this.f;
            Property property = View.ALPHA;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(oj1Var2, (Property<oj1, Float>) property, 0.0f), ObjectAnimator.ofFloat(this.n, (Property<pj1, Float>) property, 1.0f));
        } else {
            this.f.setVisibility(0);
            AnimatorSet animatorSet3 = this.h;
            oj1 oj1Var3 = this.f;
            Property property2 = View.ALPHA;
            animatorSet3.playTogether(ObjectAnimator.ofFloat(oj1Var3, (Property<oj1, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.n, (Property<pj1, Float>) property2, 0.0f));
        }
        this.h.setDuration(180L);
        this.h.addListener(new fj4((byte) 6, this, z));
        this.h.start();
    }

    @Override // hu5
    public final yl8 getCloseIntoObject() {
        return null;
    }

    @Override // hu5
    public final String getInitialSearchString() {
        return this.c.getText().toString();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final dg9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new gzb(this.b, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.f7));
        arrayList.add(new gzb(this.b, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.g7));
        arrayList.add(new gzb(this.b, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.h7));
        arrayList.add(new gzb(this.c, TLObject.FLAG_23, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.Gi));
        arrayList.add(new gzb(this.c, 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.Hi));
        arrayList.add(new gzb(this.c, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.e6));
        arrayList.add(new gzb(this.c, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.f6));
        arrayList.add(new gzb(this.b, 4, new Class[]{jj5.class}, new String[]{"textView"}, (Drawable[]) null, (fzb) null, cyb.Ji));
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
        qj1 qj1Var = this.c;
        if (qj1Var == null || !qj1Var.e) {
            return super.onBackPressed(z);
        }
        if (!z) {
            return false;
        }
        qj1Var.m(true);
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        gj5 gj5Var;
        rv7.f(this.currentAccount).b(this, 2);
        rv7.f(this.currentAccount).b(this, rv7.T);
        rv7.f(this.currentAccount).b(this, rv7.U);
        iu5 iu5Var = new iu5(2, true, true);
        this.M = iu5Var;
        iu5Var.a = this;
        iu5Var.b = this;
        long[] longArray = getArguments().getLongArray("result");
        if (longArray != null) {
            this.J = new ArrayList(longArray.length);
            int i = 0;
            while (i < longArray.length) {
                i = caf.c(i, 1, longArray[i], this.J);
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
            gj5Var = this;
        } else {
            CountDownLatch countDownLatch = new CountDownLatch(1);
            ArrayList arrayList2 = new ArrayList();
            gj5Var = this;
            zl7.a0(this.currentAccount).a.b(new gb5(gj5Var, arrayList2, arrayList, countDownLatch, (byte) 5));
            try {
                countDownLatch.await();
            } catch (Exception e) {
                bg4.g(e, true);
            }
            if (arrayList.size() != arrayList2.size() || arrayList2.isEmpty()) {
                return false;
            }
            int size = arrayList2.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList2.get(i3);
                i3++;
                gj5Var.getMessagesController().j4((TLRPC.User) obj, true, false);
            }
        }
        gj5Var.V = gj5Var.getUserConfig().q0 * 60;
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        rv7.f(this.currentAccount).n(this, 2);
        rv7.f(this.currentAccount).n(this, rv7.T);
        rv7.f(this.currentAccount).n(this, rv7.U);
        this.M.c();
        if (this.U != 0) {
            ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.U, true);
        }
        qj1 qj1Var = this.c;
        if (qj1Var != null) {
            qj1Var.q();
        }
        bm.B2(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        qj1 qj1Var = this.c;
        if (qj1Var != null) {
            qj1Var.u();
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
        qj1 qj1Var = this.c;
        if (qj1Var != null) {
            qj1Var.v();
        }
        ej5 ej5Var = this.a;
        if (ej5Var != null) {
            ej5Var.f();
        }
        this.M.k();
        bm.Y2(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
        } catch (Exception e) {
            bg4.g(e, true);
        }
        try {
            dg9 dg9Var = this.b;
            if (dg9Var != null) {
                dg9Var.E1();
                if (this.b.getFastScroll() != null) {
                    this.b.getFastScroll().invalidate();
                }
            }
            qj1 qj1Var = this.c;
            if (qj1Var == null || qj1Var.getEditText() == null) {
                return;
            }
            this.c.getEditText().setCursorColor(getThemedColor(cyb.A6));
            this.c.getEditText().v(getThemedColor(cyb.e6), getThemedColor(cyb.f6), getThemedColor(cyb.j7));
        } catch (Exception e2) {
            bg4.g(e2, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z) {
            qj1 qj1Var = this.c;
            ex3 ex3Var = qj1Var.a;
            ex3Var.requestFocus();
            kx3 kx3Var = qj1Var.Q;
            if (kx3Var != null) {
                ((b32) ((akd) kx3Var).a).w(ex3Var);
            } else {
                bm.H3(ex3Var);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void restoreSelfArgs(Bundle bundle) {
        iu5 iu5Var = this.M;
        if (iu5Var != null) {
            iu5Var.f = bundle.getString("path");
        }
        String string = bundle.getString("nameTextView");
        if (string != null) {
            qj1 qj1Var = this.c;
            if (qj1Var != null) {
                qj1Var.setText(string);
            } else {
                this.N = string;
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void saveSelfArgs(Bundle bundle) {
        String str;
        iu5 iu5Var = this.M;
        if (iu5Var != null && (str = iu5Var.f) != null) {
            bundle.putString("path", str);
        }
        qj1 qj1Var = this.c;
        if (qj1Var != null) {
            String obj = qj1Var.getText().toString();
            if (obj.length() != 0) {
                bundle.putString("nameTextView", obj);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override // hu5
    public final boolean y() {
        return false;
    }

    @Override // hu5
    public final void U() {
    }
}
