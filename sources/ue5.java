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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ue5 extends e implements fq7, ip5 {
    public qzb H;
    public qzb I;
    public hbd J;
    public String K;
    public double L;
    public ArrayList M;
    public boolean N;
    public boolean O;
    public jp5 P;
    public String Q;
    public final int R;
    public final boolean S;
    public n39 T;
    public final boolean U;
    public String V;
    public final Location W;
    public int X;
    public int Y;
    public h66 Z;
    public ci1 a;
    public te5 a0;
    public a89 b;
    public vi1 c;
    public id0 d;
    public c91 e;
    public ti1 f;
    public AnimatorSet h;
    public ui1 n;
    public final md0 r;
    public FrameLayout s;
    public vja w;
    public TLRPC.FileLocation x;
    public TLRPC.FileLocation y;

    public ue5(Bundle bundle) {
        super(bundle);
        this.R = bundle.getInt("chatType", 0);
        this.r = new md0((ave) null);
        this.V = bundle.getString("address");
        this.W = (Location) bundle.getParcelable("location");
        this.U = bundle.getBoolean("forImport", false);
        this.Q = bundle.getString("title", null);
        this.S = bundle.getBoolean("canToggleTopics", true);
    }

    @Override // ip5
    public final boolean A() {
        return false;
    }

    @Override // ip5
    public final void M(float f) {
        ui1 ui1Var = this.n;
        if (ui1Var == null) {
            return;
        }
        ui1Var.setProgress(f);
    }

    @Override // ip5
    public final void N(qzb qzbVar, qzb qzbVar2, double d, String str, qnc qncVar, qnc qncVar2, boolean z, hbd hbdVar) {
        pm.h3(new ni1((e) this, qzbVar, qzbVar2, hbdVar, str, d, qncVar2, qncVar, (byte) 4));
    }

    @Override // ip5
    public final void V(boolean z, boolean z2) {
        ui1 ui1Var = this.n;
        if (ui1Var == null) {
            return;
        }
        ui1Var.setProgress(0.0f);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(eve.B6));
        hashSet.add(Integer.valueOf(eve.A6));
        hashSet.add(Integer.valueOf(eve.O7));
        hashSet.add(Integer.valueOf(eve.N7));
        hashSet.add(Integer.valueOf(eve.M7));
        hashSet.add(Integer.valueOf(eve.L7));
        hashSet.add(Integer.valueOf(eve.K7));
        hashSet.add(Integer.valueOf(eve.J7));
        hashSet.add(Integer.valueOf(eve.I7));
        hashSet.add(Integer.valueOf(eve.D7));
        hashSet.add(Integer.valueOf(eve.s6));
        hashSet.add(Integer.valueOf(eve.h6));
        hashSet.add(Integer.valueOf(eve.F6));
        hashSet.add(Integer.valueOf(eve.V6));
        hashSet.add(Integer.valueOf(eve.X6));
        hashSet.add(Integer.valueOf(eve.c6));
        hashSet.add(Integer.valueOf(eve.n8));
        hashSet.add(Integer.valueOf(eve.u8));
        hashSet.add(Integer.valueOf(eve.p8));
        hashSet.add(Integer.valueOf(eve.m8));
        hashSet.add(Integer.valueOf(eve.X5));
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x02bd  */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View createView(Context context) {
        vi1 vi1Var = this.c;
        if (vi1Var != null) {
            vi1Var.q();
        }
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(md6.M0(2131747874, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new yf2(this, (byte) 26));
        this.w = this.simpleActionBar.D(1, md6.M0(2131751676, null), null, null);
        jz0 jz0Var = new jz0(this, context, (byte) 3);
        this.fragmentView = jz0Var;
        jz0Var.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        this.fragmentView.setOnTouchListener(new a42((byte) 8));
        FrameLayout frameLayout = new FrameLayout(context);
        this.s = frameLayout;
        frameLayout.setLayoutParams(new l89(-1, -2));
        byte b = 5;
        id0 id0Var = new id0(b, context, this);
        this.d = id0Var;
        int i = this.R;
        id0Var.setRoundRadius(pm.M(i == 5 ? 16.0f : 32.0f));
        md0 md0Var = this.r;
        md0Var.j(5L, null, null, null);
        this.d.setImageDrawable(md0Var);
        this.d.setContentDescription(md6.M0(2131752046, null));
        FrameLayout frameLayout2 = this.s;
        id0 id0Var2 = this.d;
        boolean z = md6.a0;
        frameLayout2.addView(id0Var2, f2i.d(64, 64.0f, (z ? 5 : 3) | 48, z ? 0.0f : 16.0f, 12.0f, z ? 16.0f : 0.0f, 12.0f));
        Paint paint = new Paint(1);
        paint.setColor(1426063360);
        c91 c91Var = new c91((Object) this, context, (Object) paint, (byte) 9);
        this.e = c91Var;
        FrameLayout frameLayout3 = this.s;
        boolean z2 = md6.a0;
        frameLayout3.addView(c91Var, f2i.d(64, 64.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : 16.0f, 12.0f, z2 ? 16.0f : 0.0f, 12.0f));
        this.e.setOnClickListener(new gz4(this, (byte) 11));
        this.T = new n39(R.raw.camera, pm.M(60.0f), pm.M(60.0f), false, null);
        ti1 ti1Var = new ti1((byte) 4, context, this);
        this.f = ti1Var;
        ti1Var.setScaleType(ImageView.ScaleType.CENTER);
        this.f.setAnimation(this.T);
        this.f.setEnabled(false);
        this.f.setClickable(false);
        this.f.setPadding(pm.M(0.0f), 0, 0, pm.M(1.0f));
        FrameLayout frameLayout4 = this.s;
        ti1 ti1Var2 = this.f;
        boolean z3 = md6.a0;
        frameLayout4.addView(ti1Var2, f2i.d(64, 64.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : 15.0f, 12.0f, z3 ? 15.0f : 0.0f, 12.0f));
        ui1 ui1Var = new ui1(this, context, r8);
        this.n = ui1Var;
        ui1Var.setSize(pm.M(30.0f));
        this.n.setProgressColor(-1);
        this.n.setNoProgress(false);
        FrameLayout frameLayout5 = this.s;
        ui1 ui1Var2 = this.n;
        boolean z4 = md6.a0;
        frameLayout5.addView(ui1Var2, f2i.d(64, 64.0f, (z4 ? 5 : 3) | 48, z4 ? 0.0f : 16.0f, 12.0f, z4 ? 16.0f : 0.0f, 12.0f));
        k0(false, false);
        vi1 vi1Var2 = new vi1(context, jz0Var, this, 0, false, null, (byte) 1);
        this.c = vi1Var2;
        vi1Var2.N = true;
        vi1Var2.setHint(md6.M0((i == 0 || i == 4 || i == 5) ? 2131751045 : 2131751044, null));
        String str = this.Q;
        if (str != null) {
            this.c.setText(str);
            vi1 vi1Var3 = this.c;
            vi1Var3.setSelection(vi1Var3.getText().length());
            this.Q = null;
        }
        w8d f = getUserConfig().f();
        int size = this.M.size() + 1;
        if (size >= 2 && size <= 5 && TextUtils.isEmpty(this.c.getText())) {
            String str2 = "";
            try {
            } catch (Exception e) {
                xc4.g(e, true);
            }
            if (size == 2) {
                str2 = md6.a0("GroupCreateMembersTwo", null, 2131749092, f.first_name, i0(0));
            } else if (size == 3) {
                str2 = md6.a0("GroupCreateMembersThree", null, 2131749093, f.first_name, i0(0), i0(1));
            } else if (size != 4) {
                if (size == 5) {
                    str2 = md6.a0("GroupCreateMembersFive", null, 2131749095, f.first_name, i0(0), i0(1), i0(2), i0(3));
                }
                if (!TextUtils.isEmpty(str2)) {
                    this.c.setText(str2);
                    vi1 vi1Var4 = this.c;
                    vi1Var4.A(0, vi1Var4.getText().length());
                }
            } else {
                str2 = md6.a0("GroupCreateMembersFour", null, 2131749094, f.first_name, i0(0), i0(1), i0(2));
            }
            if (!TextUtils.isEmpty(str2)) {
            }
        }
        this.c.setFilters(new InputFilter[]{new InputFilter.LengthFilter(100)});
        this.c.getEditText().addTextChangedListener(new jx4(this, b));
        this.w.a(this.c.a.length() > 0, false);
        FrameLayout frameLayout6 = this.s;
        vi1 vi1Var5 = this.c;
        boolean z5 = md6.a0;
        frameLayout6.addView(vi1Var5, f2i.d(-1, -2.0f, 16, z5 ? 5.0f : 96.0f, 0.0f, z5 ? 96.0f : 5.0f, 0.0f));
        a89 a89Var = new a89(context, null);
        this.b = a89Var;
        a89Var.z1();
        this.b.setSectionsDrawBackground(true);
        this.Z = new h66(1, false);
        a89 a89Var2 = this.b;
        ci1 ci1Var = new ci1(this, context);
        this.a = ci1Var;
        a89Var2.setAdapter(ci1Var);
        this.b.setLayoutManager(this.Z);
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setVerticalScrollbarPosition(md6.a0 ? (byte) 1 : (byte) 2);
        jz0Var.addView(this.b, 0, f2i.c(-1.0f, -1));
        this.b.setOnScrollListener(new un2(this, (byte) 22));
        this.b.setOnItemClickListener(new re5(this));
        return this.fragmentView;
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == 2) {
            if (this.b != null) {
                int intValue = ((Integer) objArr[0]).intValue();
                int i3 = rd7.A5;
                if ((intValue & 2) == 0 && (intValue & 1) == 0 && (intValue & 4) == 0) {
                    return;
                }
                int childCount = this.b.getChildCount();
                for (int i4 = 0; i4 < childCount; i4++) {
                    View childAt = this.b.getChildAt(i4);
                    if (childAt instanceof xe5) {
                        ((xe5) childAt).f(intValue);
                    }
                }
                return;
            }
            return;
        }
        if (i == jq7.U) {
            this.X = 0;
            this.O = false;
            vja vjaVar = this.w;
            if (vjaVar != null) {
                vjaVar.b(false);
            }
            vi1 vi1Var = this.c;
            if (vi1Var != null) {
                vi1Var.setEnabled(true);
                return;
            }
            return;
        }
        if (i == jq7.T) {
            this.X = 0;
            long longValue = ((Long) objArr[0]).longValue();
            te5 te5Var = this.a0;
            if (te5Var != null) {
                te5Var.d(this, longValue);
            } else {
                jq7.f(this.currentAccount).k(jq7.s, new Object[0]);
                Bundle bundle = new Bundle();
                bundle.putLong("chat_id", longValue);
                bundle.putBoolean("just_created_chat", true);
                presentFragment(new ku1(bundle), true);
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

    @Override // ip5
    public final boolean g() {
        return true;
    }

    @Override // ip5
    public final rf8 getCloseIntoObject() {
        return null;
    }

    @Override // ip5
    public final String getInitialSearchString() {
        return this.c.getText().toString();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final a89 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new hwe(this.b, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.f7));
        arrayList.add(new hwe(this.b, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.g7));
        arrayList.add(new hwe(this.b, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.h7));
        arrayList.add(new hwe(this.c, TLObject.FLAG_23, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.Gi));
        arrayList.add(new hwe(this.c, 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.Hi));
        arrayList.add(new hwe(this.c, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.e6));
        arrayList.add(new hwe(this.c, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.f6));
        arrayList.add(new hwe(this.b, 4, new Class[]{xe5.class}, new String[]{"textView"}, (Drawable[]) null, (gwe) null, eve.Ji));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean hideKeyboardOnShow() {
        return false;
    }

    public final String i0(int i) {
        return getMessagesController().b2((Long) this.M.get(i)).first_name;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final /* synthetic */ void j0(ArrayList arrayList, ArrayList arrayList2, CountDownLatch countDownLatch) {
        arrayList.addAll(hg7.c0(this.currentAccount).m0(arrayList2));
        countDownLatch.countDown();
    }

    public final void k0(boolean z, boolean z2) {
        if (this.f == null) {
            return;
        }
        AnimatorSet animatorSet = this.h;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.h = null;
        }
        if (!z2) {
            ti1 ti1Var = this.f;
            if (z) {
                ti1Var.setAlpha(1.0f);
                this.f.setVisibility(4);
                this.n.setAlpha(1.0f);
                this.n.setVisibility(0);
                return;
            }
            ti1Var.setAlpha(1.0f);
            this.f.setVisibility(0);
            this.n.setAlpha(0.0f);
            this.n.setVisibility(4);
            return;
        }
        this.h = new AnimatorSet();
        if (z) {
            this.n.setVisibility(0);
            AnimatorSet animatorSet2 = this.h;
            ti1 ti1Var2 = this.f;
            Property property = View.ALPHA;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(ti1Var2, (Property<ti1, Float>) property, 0.0f), ObjectAnimator.ofFloat(this.n, (Property<ui1, Float>) property, 1.0f));
        } else {
            this.f.setVisibility(0);
            AnimatorSet animatorSet3 = this.h;
            ti1 ti1Var3 = this.f;
            Property property2 = View.ALPHA;
            animatorSet3.playTogether(ObjectAnimator.ofFloat(ti1Var3, (Property<ti1, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.n, (Property<ui1, Float>) property2, 0.0f));
        }
        this.h.setDuration(180L);
        this.h.addListener(new ph4(this, z, (byte) 5));
        this.h.start();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        this.P.h(i, i2, intent);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        vi1 vi1Var = this.c;
        if (vi1Var == null || !vi1Var.e) {
            return super.onBackPressed(z);
        }
        if (!z) {
            return false;
        }
        vi1Var.m(true);
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        ue5 ue5Var;
        jq7.f(this.currentAccount).b(this, 2);
        jq7.f(this.currentAccount).b(this, jq7.T);
        jq7.f(this.currentAccount).b(this, jq7.U);
        jp5 jp5Var = new jp5(2, true, true);
        this.P = jp5Var;
        jp5Var.a = this;
        jp5Var.b = this;
        long[] longArray = getArguments().getLongArray("result");
        if (longArray != null) {
            this.M = new ArrayList(longArray.length);
            int i = 0;
            while (i < longArray.length) {
                i = zlg.f(i, 1, longArray[i], this.M);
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
            ue5Var = this;
        } else {
            CountDownLatch countDownLatch = new CountDownLatch(1);
            ArrayList arrayList2 = new ArrayList();
            ue5Var = this;
            hg7.c0(this.currentAccount).a.b(new x95((Object) ue5Var, (Object) arrayList2, (Object) arrayList, (Object) countDownLatch, (byte) 3));
            try {
                countDownLatch.await();
            } catch (Exception e) {
                xc4.g(e, true);
            }
            if (arrayList.size() != arrayList2.size() || arrayList2.isEmpty()) {
                return false;
            }
            int size = arrayList2.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList2.get(i3);
                i3++;
                ue5Var.getMessagesController().n4((w8d) obj, true, false);
            }
        }
        ue5Var.Y = ue5Var.getUserConfig().t0 * 60;
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        jq7.f(this.currentAccount).n(this, 2);
        jq7.f(this.currentAccount).n(this, jq7.T);
        jq7.f(this.currentAccount).n(this, jq7.U);
        this.P.c();
        if (this.X != 0) {
            ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.X, true);
        }
        vi1 vi1Var = this.c;
        if (vi1Var != null) {
            vi1Var.q();
        }
        pm.C2(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        vi1 vi1Var = this.c;
        if (vi1Var != null) {
            vi1Var.u();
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
        vi1 vi1Var = this.c;
        if (vi1Var != null) {
            vi1Var.v();
        }
        ci1 ci1Var = this.a;
        if (ci1Var != null) {
            ci1Var.f();
        }
        this.P.k();
        pm.a3(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
        } catch (Exception e) {
            xc4.g(e, true);
        }
        try {
            a89 a89Var = this.b;
            if (a89Var != null) {
                a89Var.F1();
                if (this.b.getFastScroll() != null) {
                    this.b.getFastScroll().invalidate();
                }
            }
            vi1 vi1Var = this.c;
            if (vi1Var == null || vi1Var.getEditText() == null) {
                return;
            }
            this.c.getEditText().setCursorColor(getThemedColor(eve.A6));
            this.c.getEditText().v(getThemedColor(eve.e6), getThemedColor(eve.f6), getThemedColor(eve.j7));
        } catch (Exception e2) {
            xc4.g(e2, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z) {
            vi1 vi1Var = this.c;
            uu3 uu3Var = vi1Var.a;
            uu3Var.requestFocus();
            yu3 yu3Var = vi1Var.T;
            if (yu3Var != null) {
                ((f12) ((mm9) yu3Var).b).v(uu3Var);
            } else {
                pm.J3(uu3Var);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void restoreSelfArgs(Bundle bundle) {
        jp5 jp5Var = this.P;
        if (jp5Var != null) {
            jp5Var.f = bundle.getString("path");
        }
        String string = bundle.getString("nameTextView");
        if (string != null) {
            vi1 vi1Var = this.c;
            if (vi1Var != null) {
                vi1Var.setText(string);
            } else {
                this.Q = string;
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void saveSelfArgs(Bundle bundle) {
        String str;
        jp5 jp5Var = this.P;
        if (jp5Var != null && (str = jp5Var.f) != null) {
            bundle.putString("path", str);
        }
        vi1 vi1Var = this.c;
        if (vi1Var != null) {
            String obj = vi1Var.getText().toString();
            if (obj.length() != 0) {
                bundle.putString("nameTextView", obj);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override // ip5
    public final void b0() {
    }
}
