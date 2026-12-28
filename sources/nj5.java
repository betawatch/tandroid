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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class nj5 extends e implements uv7, nu5 {
    public p3c H;
    public p3c I;
    public TLRPC.VideoSize J;
    public String K;
    public double L;
    public ArrayList M;
    public boolean N;
    public boolean O;
    public ou5 P;
    public String Q;
    public final int R;
    public final boolean S;
    public pa9 T;
    public final boolean U;
    public String V;
    public final Location W;
    public int X;
    public int Y;
    public tb6 Z;
    public yi1 a;
    public mj5 a0;
    public kf9 b;
    public sj1 c;
    public od0 d;
    public t91 e;
    public qj1 f;
    public AnimatorSet h;
    public rj1 n;
    public final sd0 r;
    public FrameLayout s;
    public pta w;
    public TLRPC.FileLocation x;
    public TLRPC.FileLocation y;

    public nj5(Bundle bundle) {
        super(bundle);
        this.R = bundle.getInt("chatType", 0);
        this.r = new sd0((wie) null);
        this.V = bundle.getString("address");
        this.W = (Location) bundle.getParcelable("location");
        this.U = bundle.getBoolean("forImport", false);
        this.Q = bundle.getString("title", null);
        this.S = bundle.getBoolean("canToggleTopics", true);
    }

    @Override // nu5
    public final boolean B() {
        return false;
    }

    @Override // nu5
    public final void N(float f) {
        rj1 rj1Var = this.n;
        if (rj1Var == null) {
            return;
        }
        rj1Var.setProgress(f);
    }

    @Override // nu5
    public final void V(boolean z, boolean z2) {
        rj1 rj1Var = this.n;
        if (rj1Var == null) {
            return;
        }
        rj1Var.setProgress(0.0f);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(aje.B6));
        hashSet.add(Integer.valueOf(aje.A6));
        hashSet.add(Integer.valueOf(aje.O7));
        hashSet.add(Integer.valueOf(aje.N7));
        hashSet.add(Integer.valueOf(aje.M7));
        hashSet.add(Integer.valueOf(aje.L7));
        hashSet.add(Integer.valueOf(aje.K7));
        hashSet.add(Integer.valueOf(aje.J7));
        hashSet.add(Integer.valueOf(aje.I7));
        hashSet.add(Integer.valueOf(aje.D7));
        hashSet.add(Integer.valueOf(aje.s6));
        hashSet.add(Integer.valueOf(aje.h6));
        hashSet.add(Integer.valueOf(aje.F6));
        hashSet.add(Integer.valueOf(aje.V6));
        hashSet.add(Integer.valueOf(aje.X6));
        hashSet.add(Integer.valueOf(aje.c6));
        hashSet.add(Integer.valueOf(aje.n8));
        hashSet.add(Integer.valueOf(aje.u8));
        hashSet.add(Integer.valueOf(aje.p8));
        hashSet.add(Integer.valueOf(aje.m8));
        hashSet.add(Integer.valueOf(aje.X5));
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x02be  */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View createView(Context context) {
        sj1 sj1Var = this.c;
        if (sj1Var != null) {
            sj1Var.q();
        }
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(ki6.M0(2131747907, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new fi2(this, (byte) 25));
        this.w = this.simpleActionBar.D(1, ki6.M0(2131751676, null), null, null);
        byte b = 3;
        zz0 zz0Var = new zz0(this, context, b);
        this.fragmentView = zz0Var;
        zz0Var.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        this.fragmentView.setOnTouchListener(new q52((byte) 8));
        FrameLayout frameLayout = new FrameLayout(context);
        this.s = frameLayout;
        frameLayout.setLayoutParams(new wf9(-1, -2));
        od0 od0Var = new od0((byte) 5, context, this);
        this.d = od0Var;
        int i = this.R;
        od0Var.setRoundRadius(nm.M(i == 5 ? 16.0f : 32.0f));
        sd0 sd0Var = this.r;
        sd0Var.j(5L, null, null, null);
        this.d.setImageDrawable(sd0Var);
        this.d.setContentDescription(ki6.M0(2131752046, null));
        FrameLayout frameLayout2 = this.s;
        od0 od0Var2 = this.d;
        boolean z = ki6.a0;
        frameLayout2.addView(od0Var2, nqh.d(64, 64.0f, (z ? 5 : 3) | 48, z ? 0.0f : 16.0f, 12.0f, z ? 16.0f : 0.0f, 12.0f));
        Paint paint = new Paint(1);
        paint.setColor(1426063360);
        t91 t91Var = new t91((Object) this, context, (Object) paint, (byte) 9);
        this.e = t91Var;
        FrameLayout frameLayout3 = this.s;
        boolean z2 = ki6.a0;
        frameLayout3.addView(t91Var, nqh.d(64, 64.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : 16.0f, 12.0f, z2 ? 16.0f : 0.0f, 12.0f));
        this.e.setOnClickListener(new s35(this, (byte) 11));
        this.T = new pa9(R.raw.camera, nm.M(60.0f), nm.M(60.0f), false, null);
        qj1 qj1Var = new qj1((byte) 4, context, this);
        this.f = qj1Var;
        qj1Var.setScaleType(ImageView.ScaleType.CENTER);
        this.f.setAnimation(this.T);
        this.f.setEnabled(false);
        this.f.setClickable(false);
        this.f.setPadding(nm.M(0.0f), 0, 0, nm.M(1.0f));
        FrameLayout frameLayout4 = this.s;
        qj1 qj1Var2 = this.f;
        boolean z3 = ki6.a0;
        frameLayout4.addView(qj1Var2, nqh.d(64, 64.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : 15.0f, 12.0f, z3 ? 15.0f : 0.0f, 12.0f));
        rj1 rj1Var = new rj1(this, context, r8);
        this.n = rj1Var;
        rj1Var.setSize(nm.M(30.0f));
        this.n.setProgressColor(-1);
        this.n.setNoProgress(false);
        FrameLayout frameLayout5 = this.s;
        rj1 rj1Var2 = this.n;
        boolean z4 = ki6.a0;
        frameLayout5.addView(rj1Var2, nqh.d(64, 64.0f, (z4 ? 5 : 3) | 48, z4 ? 0.0f : 16.0f, 12.0f, z4 ? 16.0f : 0.0f, 12.0f));
        m0(false, false);
        sj1 sj1Var2 = new sj1(context, zz0Var, this, 0, false, null, (byte) 1);
        this.c = sj1Var2;
        sj1Var2.N = true;
        sj1Var2.setHint(ki6.M0((i == 0 || i == 4 || i == 5) ? 2131751045 : 2131751044, null));
        String str = this.Q;
        if (str != null) {
            this.c.setText(str);
            sj1 sj1Var3 = this.c;
            sj1Var3.setSelection(sj1Var3.getText().length());
            this.Q = null;
        }
        qzc f = getUserConfig().f();
        int size = this.M.size() + 1;
        if (size >= 2 && size <= 5 && TextUtils.isEmpty(this.c.getText())) {
            String str2 = "";
            try {
            } catch (Exception e) {
                tg4.g(e, true);
            }
            if (size == 2) {
                str2 = ki6.a0("GroupCreateMembersTwo", null, 2131749092, f.first_name, k0(0));
            } else if (size == 3) {
                str2 = ki6.a0("GroupCreateMembersThree", null, 2131749093, f.first_name, k0(0), k0(1));
            } else if (size != 4) {
                if (size == 5) {
                    str2 = ki6.a0("GroupCreateMembersFive", null, 2131749095, f.first_name, k0(0), k0(1), k0(2), k0(3));
                }
                if (!TextUtils.isEmpty(str2)) {
                    this.c.setText(str2);
                    sj1 sj1Var4 = this.c;
                    sj1Var4.A(0, sj1Var4.getText().length());
                }
            } else {
                str2 = ki6.a0("GroupCreateMembersFour", null, 2131749094, f.first_name, k0(0), k0(1), k0(2));
            }
            if (!TextUtils.isEmpty(str2)) {
            }
        }
        this.c.setFilters(new InputFilter[]{new InputFilter.LengthFilter(100)});
        this.c.getEditText().addTextChangedListener(new h25(this, b));
        this.w.a(this.c.a.length() > 0, false);
        FrameLayout frameLayout6 = this.s;
        sj1 sj1Var5 = this.c;
        boolean z5 = ki6.a0;
        frameLayout6.addView(sj1Var5, nqh.d(-1, -2.0f, 16, z5 ? 5.0f : 96.0f, 0.0f, z5 ? 96.0f : 5.0f, 0.0f));
        kf9 kf9Var = new kf9(context, null);
        this.b = kf9Var;
        kf9Var.z1();
        this.b.setSectionsDrawBackground(true);
        this.Z = new tb6(1, false);
        kf9 kf9Var2 = this.b;
        yi1 yi1Var = new yi1(this, context);
        this.a = yi1Var;
        kf9Var2.setAdapter(yi1Var);
        this.b.setLayoutManager(this.Z);
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setVerticalScrollbarPosition(ki6.a0 ? (byte) 1 : (byte) 2);
        zz0Var.addView(this.b, 0, nqh.c(-1.0f, -1));
        this.b.setOnScrollListener(new eq2(this, (byte) 21));
        this.b.setOnItemClickListener(new kj5(this));
        return this.fragmentView;
    }

    @Override // nu5
    public final boolean d() {
        return true;
    }

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == 2) {
            if (this.b != null) {
                int intValue = ((Integer) objArr[0]).intValue();
                int i3 = gj7.A5;
                if ((intValue & 2) == 0 && (intValue & 1) == 0 && (intValue & 4) == 0) {
                    return;
                }
                int childCount = this.b.getChildCount();
                for (int i4 = 0; i4 < childCount; i4++) {
                    View childAt = this.b.getChildAt(i4);
                    if (childAt instanceof qj5) {
                        ((qj5) childAt).f(intValue);
                    }
                }
                return;
            }
            return;
        }
        if (i == yv7.U) {
            this.X = 0;
            this.O = false;
            pta ptaVar = this.w;
            if (ptaVar != null) {
                ptaVar.b(false);
            }
            sj1 sj1Var = this.c;
            if (sj1Var != null) {
                sj1Var.setEnabled(true);
                return;
            }
            return;
        }
        if (i == yv7.T) {
            this.X = 0;
            long longValue = ((Long) objArr[0]).longValue();
            mj5 mj5Var = this.a0;
            if (mj5Var != null) {
                mj5Var.d(this, longValue);
            } else {
                yv7.f(this.currentAccount).k(yv7.s, new Object[0]);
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

    @Override // nu5
    public final ol8 getCloseIntoObject() {
        return null;
    }

    @Override // nu5
    public final String getInitialSearchString() {
        return this.c.getText().toString();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final kf9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new eke(this.b, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.f7));
        arrayList.add(new eke(this.b, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.g7));
        arrayList.add(new eke(this.b, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.h7));
        arrayList.add(new eke(this.c, TLObject.FLAG_23, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.Gi));
        arrayList.add(new eke(this.c, 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.Hi));
        arrayList.add(new eke(this.c, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.e6));
        arrayList.add(new eke(this.c, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.f6));
        arrayList.add(new eke(this.b, 4, new Class[]{qj5.class}, new String[]{"textView"}, (Drawable[]) null, (dke) null, aje.Ji));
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
        arrayList.addAll(xl7.b0(this.currentAccount).l0(arrayList2));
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
            qj1 qj1Var = this.f;
            if (z) {
                qj1Var.setAlpha(1.0f);
                this.f.setVisibility(4);
                this.n.setAlpha(1.0f);
                this.n.setVisibility(0);
                return;
            }
            qj1Var.setAlpha(1.0f);
            this.f.setVisibility(0);
            this.n.setAlpha(0.0f);
            this.n.setVisibility(4);
            return;
        }
        this.h = new AnimatorSet();
        if (z) {
            this.n.setVisibility(0);
            AnimatorSet animatorSet2 = this.h;
            qj1 qj1Var2 = this.f;
            Property property = View.ALPHA;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(qj1Var2, (Property<qj1, Float>) property, 0.0f), ObjectAnimator.ofFloat(this.n, (Property<rj1, Float>) property, 1.0f));
        } else {
            this.f.setVisibility(0);
            AnimatorSet animatorSet3 = this.h;
            qj1 qj1Var3 = this.f;
            Property property2 = View.ALPHA;
            animatorSet3.playTogether(ObjectAnimator.ofFloat(qj1Var3, (Property<qj1, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.n, (Property<rj1, Float>) property2, 0.0f));
        }
        this.h.setDuration(180L);
        this.h.addListener(new vl4(this, z, (byte) 5));
        this.h.start();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        this.P.h(i, i2, intent);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        sj1 sj1Var = this.c;
        if (sj1Var == null || !sj1Var.e) {
            return super.onBackPressed(z);
        }
        if (!z) {
            return false;
        }
        sj1Var.m(true);
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        nj5 nj5Var;
        yv7.f(this.currentAccount).b(this, 2);
        yv7.f(this.currentAccount).b(this, yv7.T);
        yv7.f(this.currentAccount).b(this, yv7.U);
        ou5 ou5Var = new ou5(2, true, true);
        this.P = ou5Var;
        ou5Var.a = this;
        ou5Var.b = this;
        long[] longArray = getArguments().getLongArray("result");
        if (longArray != null) {
            this.M = new ArrayList(longArray.length);
            int i = 0;
            while (i < longArray.length) {
                i = fhg.f(i, 1, longArray[i], this.M);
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
            nj5Var = this;
        } else {
            CountDownLatch countDownLatch = new CountDownLatch(1);
            ArrayList arrayList2 = new ArrayList();
            nj5Var = this;
            xl7.b0(this.currentAccount).a.b(new ke5((Object) nj5Var, (Object) arrayList2, (Object) arrayList, (Object) countDownLatch, (byte) 3));
            try {
                countDownLatch.await();
            } catch (Exception e) {
                tg4.g(e, true);
            }
            if (arrayList.size() != arrayList2.size() || arrayList2.isEmpty()) {
                return false;
            }
            int size = arrayList2.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList2.get(i3);
                i3++;
                nj5Var.getMessagesController().p4((qzc) obj, true, false);
            }
        }
        nj5Var.Y = nj5Var.getUserConfig().t0 * 60;
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        yv7.f(this.currentAccount).n(this, 2);
        yv7.f(this.currentAccount).n(this, yv7.T);
        yv7.f(this.currentAccount).n(this, yv7.U);
        this.P.c();
        if (this.X != 0) {
            ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.X, true);
        }
        sj1 sj1Var = this.c;
        if (sj1Var != null) {
            sj1Var.q();
        }
        nm.C2(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        sj1 sj1Var = this.c;
        if (sj1Var != null) {
            sj1Var.u();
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
        sj1 sj1Var = this.c;
        if (sj1Var != null) {
            sj1Var.v();
        }
        yi1 yi1Var = this.a;
        if (yi1Var != null) {
            yi1Var.f();
        }
        this.P.k();
        nm.a3(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
        } catch (Exception e) {
            tg4.g(e, true);
        }
        try {
            kf9 kf9Var = this.b;
            if (kf9Var != null) {
                kf9Var.F1();
                if (this.b.getFastScroll() != null) {
                    this.b.getFastScroll().invalidate();
                }
            }
            sj1 sj1Var = this.c;
            if (sj1Var == null || sj1Var.getEditText() == null) {
                return;
            }
            this.c.getEditText().setCursorColor(getThemedColor(aje.A6));
            this.c.getEditText().v(getThemedColor(aje.e6), getThemedColor(aje.f6), getThemedColor(aje.j7));
        } catch (Exception e2) {
            tg4.g(e2, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z) {
            sj1 sj1Var = this.c;
            tx3 tx3Var = sj1Var.a;
            tx3Var.requestFocus();
            yx3 yx3Var = sj1Var.T;
            if (yx3Var != null) {
                ((v22) ((pp6) yx3Var).b).v(tx3Var);
            } else {
                nm.J3(tx3Var);
            }
        }
    }

    @Override // nu5
    public final void p(p3c p3cVar, p3c p3cVar2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        nm.h3(new kj1((e) this, p3cVar, p3cVar2, videoSize, str, d, photoSize2, photoSize, (byte) 4));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void restoreSelfArgs(Bundle bundle) {
        ou5 ou5Var = this.P;
        if (ou5Var != null) {
            ou5Var.f = bundle.getString("path");
        }
        String string = bundle.getString("nameTextView");
        if (string != null) {
            sj1 sj1Var = this.c;
            if (sj1Var != null) {
                sj1Var.setText(string);
            } else {
                this.Q = string;
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void saveSelfArgs(Bundle bundle) {
        String str;
        ou5 ou5Var = this.P;
        if (ou5Var != null && (str = ou5Var.f) != null) {
            bundle.putString("path", str);
        }
        sj1 sj1Var = this.c;
        if (sj1Var != null) {
            String obj = sj1Var.getText().toString();
            if (obj.length() != 0) {
                bundle.putString("nameTextView", obj);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override // nu5
    public final void c0() {
    }
}
