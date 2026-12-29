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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class pj5 extends e implements ax7, pu5 {
    public g6c H;
    public g6c I;
    public TLRPC.VideoSize J;
    public String K;
    public double L;
    public ArrayList M;
    public boolean N;
    public boolean O;
    public qu5 P;
    public String Q;
    public final int R;
    public final boolean S;
    public ic9 T;
    public final boolean U;
    public String V;
    public final Location W;
    public int X;
    public int Y;
    public xb6 Z;
    public zi1 a;
    public oj5 a0;
    public ch9 b;
    public tj1 c;
    public od0 d;
    public u91 e;
    public rj1 f;
    public AnimatorSet h;
    public sj1 n;
    public final sd0 r;
    public FrameLayout s;
    public jva w;
    public TLRPC.FileLocation x;
    public TLRPC.FileLocation y;

    public pj5(Bundle bundle) {
        super(bundle);
        this.R = bundle.getInt("chatType", 0);
        this.r = new sd0((ule) null);
        this.V = bundle.getString("address");
        this.W = (Location) bundle.getParcelable("location");
        this.U = bundle.getBoolean("forImport", false);
        this.Q = bundle.getString("title", null);
        this.S = bundle.getBoolean("canToggleTopics", true);
    }

    @Override // pu5
    public final boolean B() {
        return false;
    }

    @Override // pu5
    public final void N(float f) {
        sj1 sj1Var = this.n;
        if (sj1Var == null) {
            return;
        }
        sj1Var.setProgress(f);
    }

    @Override // pu5
    public final void W(boolean z, boolean z2) {
        sj1 sj1Var = this.n;
        if (sj1Var == null) {
            return;
        }
        sj1Var.setProgress(0.0f);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(yle.B6));
        hashSet.add(Integer.valueOf(yle.A6));
        hashSet.add(Integer.valueOf(yle.O7));
        hashSet.add(Integer.valueOf(yle.N7));
        hashSet.add(Integer.valueOf(yle.M7));
        hashSet.add(Integer.valueOf(yle.L7));
        hashSet.add(Integer.valueOf(yle.K7));
        hashSet.add(Integer.valueOf(yle.J7));
        hashSet.add(Integer.valueOf(yle.I7));
        hashSet.add(Integer.valueOf(yle.D7));
        hashSet.add(Integer.valueOf(yle.s6));
        hashSet.add(Integer.valueOf(yle.h6));
        hashSet.add(Integer.valueOf(yle.F6));
        hashSet.add(Integer.valueOf(yle.V6));
        hashSet.add(Integer.valueOf(yle.X6));
        hashSet.add(Integer.valueOf(yle.c6));
        hashSet.add(Integer.valueOf(yle.n8));
        hashSet.add(Integer.valueOf(yle.u8));
        hashSet.add(Integer.valueOf(yle.p8));
        hashSet.add(Integer.valueOf(yle.m8));
        hashSet.add(Integer.valueOf(yle.X5));
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x02be  */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View createView(Context context) {
        tj1 tj1Var = this.c;
        if (tj1Var != null) {
            tj1Var.q();
        }
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(fj6.M0(2131747874, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new gi2(this, (byte) 25));
        this.w = this.simpleActionBar.D(1, fj6.M0(2131751676, null), null, null);
        byte b = 3;
        zz0 zz0Var = new zz0(this, context, b);
        this.fragmentView = zz0Var;
        zz0Var.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        this.fragmentView.setOnTouchListener(new r52((byte) 8));
        FrameLayout frameLayout = new FrameLayout(context);
        this.s = frameLayout;
        frameLayout.setLayoutParams(new oh9(-1, -2));
        od0 od0Var = new od0((byte) 5, context, this);
        this.d = od0Var;
        int i = this.R;
        od0Var.setRoundRadius(nm.M(i == 5 ? 16.0f : 32.0f));
        sd0 sd0Var = this.r;
        sd0Var.j(5L, null, null, null);
        this.d.setImageDrawable(sd0Var);
        this.d.setContentDescription(fj6.M0(2131752046, null));
        FrameLayout frameLayout2 = this.s;
        od0 od0Var2 = this.d;
        boolean z = fj6.a0;
        frameLayout2.addView(od0Var2, euh.d(64, 64.0f, (z ? 5 : 3) | 48, z ? 0.0f : 16.0f, 12.0f, z ? 16.0f : 0.0f, 12.0f));
        Paint paint = new Paint(1);
        paint.setColor(1426063360);
        u91 u91Var = new u91((Object) this, context, (Object) paint, (byte) 9);
        this.e = u91Var;
        FrameLayout frameLayout3 = this.s;
        boolean z2 = fj6.a0;
        frameLayout3.addView(u91Var, euh.d(64, 64.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : 16.0f, 12.0f, z2 ? 16.0f : 0.0f, 12.0f));
        this.e.setOnClickListener(new t35(this, (byte) 11));
        this.T = new ic9(R.raw.camera, nm.M(60.0f), nm.M(60.0f), false, null);
        rj1 rj1Var = new rj1((byte) 4, context, this);
        this.f = rj1Var;
        rj1Var.setScaleType(ImageView.ScaleType.CENTER);
        this.f.setAnimation(this.T);
        this.f.setEnabled(false);
        this.f.setClickable(false);
        this.f.setPadding(nm.M(0.0f), 0, 0, nm.M(1.0f));
        FrameLayout frameLayout4 = this.s;
        rj1 rj1Var2 = this.f;
        boolean z3 = fj6.a0;
        frameLayout4.addView(rj1Var2, euh.d(64, 64.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : 15.0f, 12.0f, z3 ? 15.0f : 0.0f, 12.0f));
        sj1 sj1Var = new sj1(this, context, r8);
        this.n = sj1Var;
        sj1Var.setSize(nm.M(30.0f));
        this.n.setProgressColor(-1);
        this.n.setNoProgress(false);
        FrameLayout frameLayout5 = this.s;
        sj1 sj1Var2 = this.n;
        boolean z4 = fj6.a0;
        frameLayout5.addView(sj1Var2, euh.d(64, 64.0f, (z4 ? 5 : 3) | 48, z4 ? 0.0f : 16.0f, 12.0f, z4 ? 16.0f : 0.0f, 12.0f));
        m0(false, false);
        tj1 tj1Var2 = new tj1(context, zz0Var, this, 0, false, null, (byte) 1);
        this.c = tj1Var2;
        tj1Var2.N = true;
        tj1Var2.setHint(fj6.M0((i == 0 || i == 4 || i == 5) ? 2131751045 : 2131751044, null));
        String str = this.Q;
        if (str != null) {
            this.c.setText(str);
            tj1 tj1Var3 = this.c;
            tj1Var3.setSelection(tj1Var3.getText().length());
            this.Q = null;
        }
        k2d f = getUserConfig().f();
        int size = this.M.size() + 1;
        if (size >= 2 && size <= 5 && TextUtils.isEmpty(this.c.getText())) {
            String str2 = "";
            try {
            } catch (Exception e) {
                ug4.g(e, true);
            }
            if (size == 2) {
                str2 = fj6.a0("GroupCreateMembersTwo", null, 2131749092, f.first_name, k0(0));
            } else if (size == 3) {
                str2 = fj6.a0("GroupCreateMembersThree", null, 2131749093, f.first_name, k0(0), k0(1));
            } else if (size != 4) {
                if (size == 5) {
                    str2 = fj6.a0("GroupCreateMembersFive", null, 2131749095, f.first_name, k0(0), k0(1), k0(2), k0(3));
                }
                if (!TextUtils.isEmpty(str2)) {
                    this.c.setText(str2);
                    tj1 tj1Var4 = this.c;
                    tj1Var4.A(0, tj1Var4.getText().length());
                }
            } else {
                str2 = fj6.a0("GroupCreateMembersFour", null, 2131749094, f.first_name, k0(0), k0(1), k0(2));
            }
            if (!TextUtils.isEmpty(str2)) {
            }
        }
        this.c.setFilters(new InputFilter[]{new InputFilter.LengthFilter(100)});
        this.c.getEditText().addTextChangedListener(new i25(this, b));
        this.w.a(this.c.a.length() > 0, false);
        FrameLayout frameLayout6 = this.s;
        tj1 tj1Var5 = this.c;
        boolean z5 = fj6.a0;
        frameLayout6.addView(tj1Var5, euh.d(-1, -2.0f, 16, z5 ? 5.0f : 96.0f, 0.0f, z5 ? 96.0f : 5.0f, 0.0f));
        ch9 ch9Var = new ch9(context, null);
        this.b = ch9Var;
        ch9Var.z1();
        this.b.setSectionsDrawBackground(true);
        this.Z = new xb6(1, false);
        ch9 ch9Var2 = this.b;
        zi1 zi1Var = new zi1(this, context);
        this.a = zi1Var;
        ch9Var2.setAdapter(zi1Var);
        this.b.setLayoutManager(this.Z);
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setVerticalScrollbarPosition(fj6.a0 ? (byte) 1 : (byte) 2);
        zz0Var.addView(this.b, 0, euh.c(-1.0f, -1));
        this.b.setOnScrollListener(new fq2(this, (byte) 21));
        this.b.setOnItemClickListener(new mj5(this));
        return this.fragmentView;
    }

    @Override // pu5
    public final boolean d() {
        return true;
    }

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == 2) {
            if (this.b != null) {
                int intValue = ((Integer) objArr[0]).intValue();
                int i3 = mk7.A5;
                if ((intValue & 2) == 0 && (intValue & 1) == 0 && (intValue & 4) == 0) {
                    return;
                }
                int childCount = this.b.getChildCount();
                for (int i4 = 0; i4 < childCount; i4++) {
                    View childAt = this.b.getChildAt(i4);
                    if (childAt instanceof sj5) {
                        ((sj5) childAt).f(intValue);
                    }
                }
                return;
            }
            return;
        }
        if (i == ex7.U) {
            this.X = 0;
            this.O = false;
            jva jvaVar = this.w;
            if (jvaVar != null) {
                jvaVar.b(false);
            }
            tj1 tj1Var = this.c;
            if (tj1Var != null) {
                tj1Var.setEnabled(true);
                return;
            }
            return;
        }
        if (i == ex7.T) {
            this.X = 0;
            long longValue = ((Long) objArr[0]).longValue();
            oj5 oj5Var = this.a0;
            if (oj5Var != null) {
                oj5Var.d(this, longValue);
            } else {
                ex7.f(this.currentAccount).k(ex7.s, new Object[0]);
                Bundle bundle = new Bundle();
                bundle.putLong("chat_id", longValue);
                bundle.putBoolean("just_created_chat", true);
                presentFragment(new yv1(bundle), true);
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

    @Override // pu5
    public final gn8 getCloseIntoObject() {
        return null;
    }

    @Override // pu5
    public final String getInitialSearchString() {
        return this.c.getText().toString();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ch9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new cne(this.b, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.f7));
        arrayList.add(new cne(this.b, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.g7));
        arrayList.add(new cne(this.b, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.h7));
        arrayList.add(new cne(this.c, TLObject.FLAG_23, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.Gi));
        arrayList.add(new cne(this.c, 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.Hi));
        arrayList.add(new cne(this.c, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.e6));
        arrayList.add(new cne(this.c, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.f6));
        arrayList.add(new cne(this.b, 4, new Class[]{sj5.class}, new String[]{"textView"}, (Drawable[]) null, (bne) null, yle.Ji));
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

    public final String k0(int i) {
        return getMessagesController().b2((Long) this.M.get(i)).first_name;
    }

    public final /* synthetic */ void l0(ArrayList arrayList, ArrayList arrayList2, CountDownLatch countDownLatch) {
        arrayList.addAll(cn7.c0(this.currentAccount).m0(arrayList2));
        countDownLatch.countDown();
    }

    public final void m0(boolean z, boolean z2) {
        if (this.f == null) {
            return;
        }
        AnimatorSet animatorSet = this.h;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.h = null;
        }
        if (!z2) {
            rj1 rj1Var = this.f;
            if (z) {
                rj1Var.setAlpha(1.0f);
                this.f.setVisibility(4);
                this.n.setAlpha(1.0f);
                this.n.setVisibility(0);
                return;
            }
            rj1Var.setAlpha(1.0f);
            this.f.setVisibility(0);
            this.n.setAlpha(0.0f);
            this.n.setVisibility(4);
            return;
        }
        this.h = new AnimatorSet();
        if (z) {
            this.n.setVisibility(0);
            AnimatorSet animatorSet2 = this.h;
            rj1 rj1Var2 = this.f;
            Property property = View.ALPHA;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(rj1Var2, (Property<rj1, Float>) property, 0.0f), ObjectAnimator.ofFloat(this.n, (Property<sj1, Float>) property, 1.0f));
        } else {
            this.f.setVisibility(0);
            AnimatorSet animatorSet3 = this.h;
            rj1 rj1Var3 = this.f;
            Property property2 = View.ALPHA;
            animatorSet3.playTogether(ObjectAnimator.ofFloat(rj1Var3, (Property<rj1, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.n, (Property<sj1, Float>) property2, 0.0f));
        }
        this.h.setDuration(180L);
        this.h.addListener(new wl4(this, z, (byte) 5));
        this.h.start();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        this.P.h(i, i2, intent);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        tj1 tj1Var = this.c;
        if (tj1Var == null || !tj1Var.e) {
            return super.onBackPressed(z);
        }
        if (!z) {
            return false;
        }
        tj1Var.m(true);
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        pj5 pj5Var;
        ex7.f(this.currentAccount).b(this, 2);
        ex7.f(this.currentAccount).b(this, ex7.T);
        ex7.f(this.currentAccount).b(this, ex7.U);
        qu5 qu5Var = new qu5(2, true, true);
        this.P = qu5Var;
        qu5Var.a = this;
        qu5Var.b = this;
        long[] longArray = getArguments().getLongArray("result");
        if (longArray != null) {
            this.M = new ArrayList(longArray.length);
            int i = 0;
            while (i < longArray.length) {
                i = zkg.f(i, 1, longArray[i], this.M);
            }
        }
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < this.M.size(); i2++) {
            Long l = (Long) this.M.get(i2);
            if (getMessagesController().b2(l) == null) {
                arrayList.add(l);
            }
        }
        if (arrayList.isEmpty()) {
            pj5Var = this;
        } else {
            CountDownLatch countDownLatch = new CountDownLatch(1);
            ArrayList arrayList2 = new ArrayList();
            pj5Var = this;
            cn7.c0(this.currentAccount).a.b(new me5((Object) pj5Var, (Object) arrayList2, (Object) arrayList, (Object) countDownLatch, (byte) 3));
            try {
                countDownLatch.await();
            } catch (Exception e) {
                ug4.g(e, true);
            }
            if (arrayList.size() != arrayList2.size() || arrayList2.isEmpty()) {
                return false;
            }
            int size = arrayList2.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList2.get(i3);
                i3++;
                pj5Var.getMessagesController().n4((k2d) obj, true, false);
            }
        }
        pj5Var.Y = pj5Var.getUserConfig().t0 * 60;
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ex7.f(this.currentAccount).n(this, 2);
        ex7.f(this.currentAccount).n(this, ex7.T);
        ex7.f(this.currentAccount).n(this, ex7.U);
        this.P.c();
        if (this.X != 0) {
            ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.X, true);
        }
        tj1 tj1Var = this.c;
        if (tj1Var != null) {
            tj1Var.q();
        }
        nm.C2(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        tj1 tj1Var = this.c;
        if (tj1Var != null) {
            tj1Var.u();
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
        tj1 tj1Var = this.c;
        if (tj1Var != null) {
            tj1Var.v();
        }
        zi1 zi1Var = this.a;
        if (zi1Var != null) {
            zi1Var.f();
        }
        this.P.k();
        nm.a3(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
        } catch (Exception e) {
            ug4.g(e, true);
        }
        try {
            ch9 ch9Var = this.b;
            if (ch9Var != null) {
                ch9Var.F1();
                if (this.b.getFastScroll() != null) {
                    this.b.getFastScroll().invalidate();
                }
            }
            tj1 tj1Var = this.c;
            if (tj1Var == null || tj1Var.getEditText() == null) {
                return;
            }
            this.c.getEditText().setCursorColor(getThemedColor(yle.A6));
            this.c.getEditText().v(getThemedColor(yle.e6), getThemedColor(yle.f6), getThemedColor(yle.j7));
        } catch (Exception e2) {
            ug4.g(e2, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z) {
            tj1 tj1Var = this.c;
            ux3 ux3Var = tj1Var.a;
            ux3Var.requestFocus();
            zx3 zx3Var = tj1Var.T;
            if (zx3Var != null) {
                ((w22) ((kq6) zx3Var).b).v(ux3Var);
            } else {
                nm.J3(ux3Var);
            }
        }
    }

    @Override // pu5
    public final void p(g6c g6cVar, g6c g6cVar2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        nm.h3(new lj1((e) this, g6cVar, g6cVar2, videoSize, str, d, photoSize2, photoSize, (byte) 4));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void restoreSelfArgs(Bundle bundle) {
        qu5 qu5Var = this.P;
        if (qu5Var != null) {
            qu5Var.f = bundle.getString("path");
        }
        String string = bundle.getString("nameTextView");
        if (string != null) {
            tj1 tj1Var = this.c;
            if (tj1Var != null) {
                tj1Var.setText(string);
            } else {
                this.Q = string;
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void saveSelfArgs(Bundle bundle) {
        String str;
        qu5 qu5Var = this.P;
        if (qu5Var != null && (str = qu5Var.f) != null) {
            bundle.putString("path", str);
        }
        tj1 tj1Var = this.c;
        if (tj1Var != null) {
            String obj = tj1Var.getText().toString();
            if (obj.length() != 0) {
                bundle.putString("nameTextView", obj);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override // pu5
    public final void c0() {
    }
}
