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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class fp5 extends e implements r28, h06 {
    public TLRPC.InputFile H;
    public TLRPC.InputFile I;
    public TLRPC.VideoSize J;
    public String K;
    public double L;
    public ArrayList M;
    public boolean N;
    public boolean O;
    public i06 P;
    public String Q;
    public final int R;
    public final boolean S;
    public vi9 T;
    public final boolean U;
    public String V;
    public final Location W;
    public int X;
    public int Y;
    public bi6 Z;
    public dp5 a;
    public ep5 a0;
    public un9 b;
    public hl1 c;
    public ge0 d;
    public cb1 e;
    public fl1 f;
    public AnimatorSet h;
    public gl1 n;
    public final le0 r;
    public FrameLayout s;
    public y3b w;
    public TLRPC.FileLocation x;
    public TLRPC.FileLocation y;

    public fp5(Bundle bundle) {
        super(bundle);
        this.R = bundle.getInt("chatType", 0);
        this.r = new le0((z6c) null);
        this.V = bundle.getString("address");
        this.W = (Location) bundle.getParcelable("location");
        this.U = bundle.getBoolean("forImport", false);
        this.Q = bundle.getString("title", null);
        this.S = bundle.getBoolean("canToggleTopics", true);
    }

    @Override // h06
    public final boolean C() {
        return false;
    }

    @Override // h06
    public final void M(float f) {
        gl1 gl1Var = this.n;
        if (gl1Var == null) {
            return;
        }
        gl1Var.setProgress(f);
    }

    @Override // h06
    public final void U(boolean z, boolean z2) {
        gl1 gl1Var = this.n;
        if (gl1Var == null) {
            return;
        }
        gl1Var.setProgress(0.0f);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(d7c.B6));
        hashSet.add(Integer.valueOf(d7c.A6));
        hashSet.add(Integer.valueOf(d7c.O7));
        hashSet.add(Integer.valueOf(d7c.N7));
        hashSet.add(Integer.valueOf(d7c.M7));
        hashSet.add(Integer.valueOf(d7c.L7));
        hashSet.add(Integer.valueOf(d7c.K7));
        hashSet.add(Integer.valueOf(d7c.J7));
        hashSet.add(Integer.valueOf(d7c.I7));
        hashSet.add(Integer.valueOf(d7c.D7));
        hashSet.add(Integer.valueOf(d7c.s6));
        hashSet.add(Integer.valueOf(d7c.h6));
        hashSet.add(Integer.valueOf(d7c.F6));
        hashSet.add(Integer.valueOf(d7c.V6));
        hashSet.add(Integer.valueOf(d7c.X6));
        hashSet.add(Integer.valueOf(d7c.c6));
        hashSet.add(Integer.valueOf(d7c.n8));
        hashSet.add(Integer.valueOf(d7c.u8));
        hashSet.add(Integer.valueOf(d7c.p8));
        hashSet.add(Integer.valueOf(d7c.m8));
        hashSet.add(Integer.valueOf(d7c.X5));
    }

    @Override // h06
    public final void b0(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        cn.g3(new el1((e) this, inputFile, inputFile2, videoSize, str, d, photoSize2, photoSize, (byte) 4));
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x02ba  */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View createView(Context context) {
        hl1 hl1Var = this.c;
        if (hl1Var != null) {
            hl1Var.q();
        }
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(uo6.M0(2131747907, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new zk2(this, (byte) 25));
        this.w = this.simpleActionBar.E(1, uo6.M0(2131751676, null), null, null);
        byte b = 3;
        e11 e11Var = new e11(this, context, b);
        this.fragmentView = e11Var;
        e11Var.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        this.fragmentView.setOnTouchListener(new v72((byte) 8));
        FrameLayout frameLayout = new FrameLayout(context);
        this.s = frameLayout;
        frameLayout.setLayoutParams(new ho9(-1, -2));
        ge0 ge0Var = new ge0((byte) 5, context, this);
        this.d = ge0Var;
        int i = this.R;
        ge0Var.setRoundRadius(cn.M(i == 5 ? 16.0f : 32.0f));
        le0 le0Var = this.r;
        le0Var.j(5L, null, null, null);
        this.d.setImageDrawable(le0Var);
        this.d.setContentDescription(uo6.M0(2131752046, null));
        FrameLayout frameLayout2 = this.s;
        ge0 ge0Var2 = this.d;
        boolean z = uo6.a0;
        frameLayout2.addView(ge0Var2, eff.d(64, 64.0f, (z ? 5 : 3) | 48, z ? 0.0f : 16.0f, 12.0f, z ? 16.0f : 0.0f, 12.0f));
        Paint paint = new Paint(1);
        paint.setColor(1426063360);
        cb1 cb1Var = new cb1((Object) this, context, (Object) paint, (byte) 9);
        this.e = cb1Var;
        FrameLayout frameLayout3 = this.s;
        boolean z2 = uo6.a0;
        frameLayout3.addView(cb1Var, eff.d(64, 64.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : 16.0f, 12.0f, z2 ? 16.0f : 0.0f, 12.0f));
        this.e.setOnClickListener(new w75(this, (byte) 11));
        this.T = new vi9(R.raw.camera, cn.M(60.0f), cn.M(60.0f), false, null);
        fl1 fl1Var = new fl1(b, context, this);
        this.f = fl1Var;
        fl1Var.setScaleType(ImageView.ScaleType.CENTER);
        this.f.setAnimation(this.T);
        this.f.setEnabled(false);
        this.f.setClickable(false);
        this.f.setPadding(cn.M(0.0f), 0, 0, cn.M(1.0f));
        FrameLayout frameLayout4 = this.s;
        fl1 fl1Var2 = this.f;
        boolean z3 = uo6.a0;
        frameLayout4.addView(fl1Var2, eff.d(64, 64.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : 15.0f, 12.0f, z3 ? 15.0f : 0.0f, 12.0f));
        gl1 gl1Var = new gl1(this, context, r8);
        this.n = gl1Var;
        gl1Var.setSize(cn.M(30.0f));
        this.n.setProgressColor(-1);
        this.n.setNoProgress(false);
        FrameLayout frameLayout5 = this.s;
        gl1 gl1Var2 = this.n;
        boolean z4 = uo6.a0;
        frameLayout5.addView(gl1Var2, eff.d(64, 64.0f, (z4 ? 5 : 3) | 48, z4 ? 0.0f : 16.0f, 12.0f, z4 ? 16.0f : 0.0f, 12.0f));
        l0(false, false);
        hl1 hl1Var2 = new hl1(context, e11Var, this, 0, false, null, (byte) 1);
        this.c = hl1Var2;
        hl1Var2.N = true;
        hl1Var2.setHint(uo6.M0((i == 0 || i == 4 || i == 5) ? 2131751045 : 2131751044, null));
        String str = this.Q;
        if (str != null) {
            this.c.setText(str);
            hl1 hl1Var3 = this.c;
            hl1Var3.setSelection(hl1Var3.getText().length());
            this.Q = null;
        }
        TLRPC.User f = getUserConfig().f();
        int size = this.M.size() + 1;
        if (size >= 2 && size <= 5 && TextUtils.isEmpty(this.c.getText())) {
            String str2 = "";
            try {
            } catch (Exception e) {
                rk4.g(e, true);
            }
            if (size == 2) {
                str2 = uo6.a0("GroupCreateMembersTwo", null, 2131749092, f.first_name, j0(0));
            } else if (size == 3) {
                str2 = uo6.a0("GroupCreateMembersThree", null, 2131749093, f.first_name, j0(0), j0(1));
            } else if (size != 4) {
                if (size == 5) {
                    str2 = uo6.a0("GroupCreateMembersFive", null, 2131749095, f.first_name, j0(0), j0(1), j0(2), j0(3));
                }
                if (!TextUtils.isEmpty(str2)) {
                    this.c.setText(str2);
                    hl1 hl1Var4 = this.c;
                    hl1Var4.A(0, hl1Var4.getText().length());
                }
            } else {
                str2 = uo6.a0("GroupCreateMembersFour", null, 2131749094, f.first_name, j0(0), j0(1), j0(2));
            }
            if (!TextUtils.isEmpty(str2)) {
            }
        }
        this.c.setFilters(new InputFilter[]{new InputFilter.LengthFilter(100)});
        this.c.getEditText().addTextChangedListener(new d7(this, (byte) 28));
        this.w.a(this.c.a.length() > 0, false);
        FrameLayout frameLayout6 = this.s;
        hl1 hl1Var5 = this.c;
        boolean z5 = uo6.a0;
        frameLayout6.addView(hl1Var5, eff.d(-1, -2.0f, 16, z5 ? 5.0f : 96.0f, 0.0f, z5 ? 96.0f : 5.0f, 0.0f));
        un9 un9Var = new un9(context, null);
        this.b = un9Var;
        un9Var.z1();
        this.b.setSectionsDrawBackground(true);
        this.Z = new bi6(1, false);
        un9 un9Var2 = this.b;
        dp5 dp5Var = new dp5(this, context);
        this.a = dp5Var;
        un9Var2.setAdapter(dp5Var);
        this.b.setLayoutManager(this.Z);
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setVerticalScrollbarPosition(uo6.a0 ? (byte) 1 : (byte) 2);
        e11Var.addView(this.b, 0, eff.c(-1.0f, -1));
        this.b.setOnScrollListener(new zs2(this, (byte) 21));
        this.b.setOnItemClickListener(new bp5(this));
        return this.fragmentView;
    }

    @Override // r28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == 2) {
            if (this.b != null) {
                int intValue = ((Integer) objArr[0]).intValue();
                int i3 = cq7.A5;
                if ((intValue & 2) == 0 && (intValue & 1) == 0 && (intValue & 4) == 0) {
                    return;
                }
                int childCount = this.b.getChildCount();
                for (int i4 = 0; i4 < childCount; i4++) {
                    View childAt = this.b.getChildAt(i4);
                    if (childAt instanceof ip5) {
                        ((ip5) childAt).f(intValue);
                    }
                }
                return;
            }
            return;
        }
        if (i == v28.U) {
            this.X = 0;
            this.O = false;
            y3b y3bVar = this.w;
            if (y3bVar != null) {
                y3bVar.b(false);
            }
            hl1 hl1Var = this.c;
            if (hl1Var != null) {
                hl1Var.setEnabled(true);
                return;
            }
            return;
        }
        if (i == v28.T) {
            this.X = 0;
            long longValue = ((Long) objArr[0]).longValue();
            ep5 ep5Var = this.a0;
            if (ep5Var != null) {
                ep5Var.a(this, longValue);
            } else {
                v28.f(this.currentAccount).k(v28.s, new Object[0]);
                Bundle bundle = new Bundle();
                bundle.putLong("chat_id", longValue);
                bundle.putBoolean("just_created_chat", true);
                presentFragment(new wx1(bundle), true);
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

    @Override // h06
    public final boolean f() {
        return true;
    }

    @Override // h06
    public final dt8 getCloseIntoObject() {
        return null;
    }

    @Override // h06
    public final String getInitialSearchString() {
        return this.c.getText().toString();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final un9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new h8c(this.b, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.f7));
        arrayList.add(new h8c(this.b, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.g7));
        arrayList.add(new h8c(this.b, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.h7));
        arrayList.add(new h8c(this.c, TLObject.FLAG_23, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.Gi));
        arrayList.add(new h8c(this.c, 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.Hi));
        arrayList.add(new h8c(this.c, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.e6));
        arrayList.add(new h8c(this.c, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.f6));
        arrayList.add(new h8c(this.b, 4, new Class[]{ip5.class}, new String[]{"textView"}, (Drawable[]) null, (g8c) null, d7c.Ji));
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
        return getMessagesController().b2((Long) this.M.get(i)).first_name;
    }

    public final /* synthetic */ void k0(ArrayList arrayList, ArrayList arrayList2, CountDownLatch countDownLatch) {
        arrayList.addAll(qs7.a0(this.currentAccount).k0(arrayList2));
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
            fl1 fl1Var = this.f;
            if (z) {
                fl1Var.setAlpha(1.0f);
                this.f.setVisibility(4);
                this.n.setAlpha(1.0f);
                this.n.setVisibility(0);
                return;
            }
            fl1Var.setAlpha(1.0f);
            this.f.setVisibility(0);
            this.n.setAlpha(0.0f);
            this.n.setVisibility(4);
            return;
        }
        this.h = new AnimatorSet();
        if (z) {
            this.n.setVisibility(0);
            AnimatorSet animatorSet2 = this.h;
            fl1 fl1Var2 = this.f;
            Property property = View.ALPHA;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(fl1Var2, (Property<fl1, Float>) property, 0.0f), ObjectAnimator.ofFloat(this.n, (Property<gl1, Float>) property, 1.0f));
        } else {
            this.f.setVisibility(0);
            AnimatorSet animatorSet3 = this.h;
            fl1 fl1Var3 = this.f;
            Property property2 = View.ALPHA;
            animatorSet3.playTogether(ObjectAnimator.ofFloat(fl1Var3, (Property<fl1, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.n, (Property<gl1, Float>) property2, 0.0f));
        }
        this.h.setDuration(180L);
        this.h.addListener(new wp4((byte) 5, this, z));
        this.h.start();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        this.P.h(i, i2, intent);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        hl1 hl1Var = this.c;
        if (hl1Var == null || !hl1Var.e) {
            return super.onBackPressed(z);
        }
        if (!z) {
            return false;
        }
        hl1Var.m(true);
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        fp5 fp5Var;
        v28.f(this.currentAccount).b(this, 2);
        v28.f(this.currentAccount).b(this, v28.T);
        v28.f(this.currentAccount).b(this, v28.U);
        i06 i06Var = new i06(2, true, true);
        this.P = i06Var;
        i06Var.a = this;
        i06Var.b = this;
        long[] longArray = getArguments().getLongArray("result");
        if (longArray != null) {
            this.M = new ArrayList(longArray.length);
            int i = 0;
            while (i < longArray.length) {
                i = u9e.f(i, 1, longArray[i], this.M);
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
            fp5Var = this;
        } else {
            CountDownLatch countDownLatch = new CountDownLatch(1);
            ArrayList arrayList2 = new ArrayList();
            fp5Var = this;
            qs7.a0(this.currentAccount).a.b(new ti5((Object) fp5Var, (Object) arrayList2, (Object) arrayList, (Object) countDownLatch, (byte) 3));
            try {
                countDownLatch.await();
            } catch (Exception e) {
                rk4.g(e, true);
            }
            if (arrayList.size() != arrayList2.size() || arrayList2.isEmpty()) {
                return false;
            }
            int size = arrayList2.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList2.get(i3);
                i3++;
                fp5Var.getMessagesController().o4((TLRPC.User) obj, true, false);
            }
        }
        fp5Var.Y = fp5Var.getUserConfig().t0 * 60;
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        v28.f(this.currentAccount).n(this, 2);
        v28.f(this.currentAccount).n(this, v28.T);
        v28.f(this.currentAccount).n(this, v28.U);
        this.P.c();
        if (this.X != 0) {
            ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.X, true);
        }
        hl1 hl1Var = this.c;
        if (hl1Var != null) {
            hl1Var.q();
        }
        cn.C2(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        hl1 hl1Var = this.c;
        if (hl1Var != null) {
            hl1Var.u();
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
        hl1 hl1Var = this.c;
        if (hl1Var != null) {
            hl1Var.v();
        }
        dp5 dp5Var = this.a;
        if (dp5Var != null) {
            dp5Var.f();
        }
        this.P.k();
        cn.Z2(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
        } catch (Exception e) {
            rk4.g(e, true);
        }
        try {
            un9 un9Var = this.b;
            if (un9Var != null) {
                un9Var.F1();
                if (this.b.getFastScroll() != null) {
                    this.b.getFastScroll().invalidate();
                }
            }
            hl1 hl1Var = this.c;
            if (hl1Var == null || hl1Var.getEditText() == null) {
                return;
            }
            this.c.getEditText().setCursorColor(getThemedColor(d7c.A6));
            this.c.getEditText().v(getThemedColor(d7c.e6), getThemedColor(d7c.f6), getThemedColor(d7c.j7));
        } catch (Exception e2) {
            rk4.g(e2, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z) {
            hl1 hl1Var = this.c;
            y04 y04Var = hl1Var.a;
            y04Var.requestFocus();
            d14 d14Var = hl1Var.T;
            if (d14Var != null) {
                ((y42) ((wvd) d14Var).b).v(y04Var);
            } else {
                cn.I3(y04Var);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void restoreSelfArgs(Bundle bundle) {
        i06 i06Var = this.P;
        if (i06Var != null) {
            i06Var.f = bundle.getString("path");
        }
        String string = bundle.getString("nameTextView");
        if (string != null) {
            hl1 hl1Var = this.c;
            if (hl1Var != null) {
                hl1Var.setText(string);
            } else {
                this.Q = string;
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void saveSelfArgs(Bundle bundle) {
        String str;
        i06 i06Var = this.P;
        if (i06Var != null && (str = i06Var.f) != null) {
            bundle.putString("path", str);
        }
        hl1 hl1Var = this.c;
        if (hl1Var != null) {
            String obj = hl1Var.getText().toString();
            if (obj.length() != 0) {
                bundle.putString("nameTextView", obj);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override // h06
    public final void a0() {
    }
}
