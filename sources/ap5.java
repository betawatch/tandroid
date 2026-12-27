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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ap5 extends e implements a38, d06 {
    public TLRPC.InputFile H;
    public TLRPC.InputFile I;
    public TLRPC.VideoSize J;
    public String K;
    public double L;
    public ArrayList M;
    public boolean N;
    public boolean O;
    public e06 P;
    public String Q;
    public final int R;
    public final boolean S;
    public qj9 T;
    public final boolean U;
    public String V;
    public final Location W;
    public int X;
    public int Y;
    public xh6 Z;
    public yo5 a;
    public zo5 a0;
    public oo9 b;
    public dl1 c;
    public ee0 d;
    public ya1 e;
    public bl1 f;
    public AnimatorSet h;
    public cl1 n;
    public final je0 r;
    public FrameLayout s;
    public q4b w;
    public TLRPC.FileLocation x;
    public TLRPC.FileLocation y;

    public ap5(Bundle bundle) {
        super(bundle);
        this.R = bundle.getInt("chatType", 0);
        this.r = new je0((krd) null);
        this.V = bundle.getString("address");
        this.W = (Location) bundle.getParcelable("location");
        this.U = bundle.getBoolean("forImport", false);
        this.Q = bundle.getString("title", null);
        this.S = bundle.getBoolean("canToggleTopics", true);
    }

    @Override // d06
    public final boolean A() {
        return false;
    }

    @Override // d06
    public final void L(float f) {
        cl1 cl1Var = this.n;
        if (cl1Var == null) {
            return;
        }
        cl1Var.setProgress(f);
    }

    @Override // d06
    public final void U(boolean z, boolean z2) {
        cl1 cl1Var = this.n;
        if (cl1Var == null) {
            return;
        }
        cl1Var.setProgress(0.0f);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ord.B6));
        hashSet.add(Integer.valueOf(ord.A6));
        hashSet.add(Integer.valueOf(ord.O7));
        hashSet.add(Integer.valueOf(ord.N7));
        hashSet.add(Integer.valueOf(ord.M7));
        hashSet.add(Integer.valueOf(ord.L7));
        hashSet.add(Integer.valueOf(ord.K7));
        hashSet.add(Integer.valueOf(ord.J7));
        hashSet.add(Integer.valueOf(ord.I7));
        hashSet.add(Integer.valueOf(ord.D7));
        hashSet.add(Integer.valueOf(ord.s6));
        hashSet.add(Integer.valueOf(ord.h6));
        hashSet.add(Integer.valueOf(ord.F6));
        hashSet.add(Integer.valueOf(ord.V6));
        hashSet.add(Integer.valueOf(ord.X6));
        hashSet.add(Integer.valueOf(ord.c6));
        hashSet.add(Integer.valueOf(ord.n8));
        hashSet.add(Integer.valueOf(ord.u8));
        hashSet.add(Integer.valueOf(ord.p8));
        hashSet.add(Integer.valueOf(ord.m8));
        hashSet.add(Integer.valueOf(ord.X5));
    }

    @Override // d06
    public final void b0(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        an.h3(new al1((e) this, inputFile, inputFile2, videoSize, str, d, photoSize2, photoSize, (byte) 4));
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x02ba  */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View createView(Context context) {
        dl1 dl1Var = this.c;
        if (dl1Var != null) {
            dl1Var.q();
        }
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(qo6.M0(2131747907, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new sk2(this, (byte) 25));
        this.w = this.simpleActionBar.D(1, qo6.M0(2131751676, null), null, null);
        byte b = 3;
        z01 z01Var = new z01(this, context, b);
        this.fragmentView = z01Var;
        z01Var.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        this.fragmentView.setOnTouchListener(new q72((byte) 8));
        FrameLayout frameLayout = new FrameLayout(context);
        this.s = frameLayout;
        frameLayout.setLayoutParams(new bp9(-1, -2));
        ee0 ee0Var = new ee0((byte) 5, context, this);
        this.d = ee0Var;
        int i = this.R;
        ee0Var.setRoundRadius(an.M(i == 5 ? 16.0f : 32.0f));
        je0 je0Var = this.r;
        je0Var.j(5L, null, null, null);
        this.d.setImageDrawable(je0Var);
        this.d.setContentDescription(qo6.M0(2131752046, null));
        FrameLayout frameLayout2 = this.s;
        ee0 ee0Var2 = this.d;
        boolean z = qo6.a0;
        frameLayout2.addView(ee0Var2, tzg.d(64, 64.0f, (z ? 5 : 3) | 48, z ? 0.0f : 16.0f, 12.0f, z ? 16.0f : 0.0f, 12.0f));
        Paint paint = new Paint(1);
        paint.setColor(1426063360);
        ya1 ya1Var = new ya1((Object) this, context, (Object) paint, (byte) 9);
        this.e = ya1Var;
        FrameLayout frameLayout3 = this.s;
        boolean z2 = qo6.a0;
        frameLayout3.addView(ya1Var, tzg.d(64, 64.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : 16.0f, 12.0f, z2 ? 16.0f : 0.0f, 12.0f));
        this.e.setOnClickListener(new t75(this, (byte) 11));
        this.T = new qj9(R.raw.camera, an.M(60.0f), an.M(60.0f), false, null);
        bl1 bl1Var = new bl1(b, context, this);
        this.f = bl1Var;
        bl1Var.setScaleType(ImageView.ScaleType.CENTER);
        this.f.setAnimation(this.T);
        this.f.setEnabled(false);
        this.f.setClickable(false);
        this.f.setPadding(an.M(0.0f), 0, 0, an.M(1.0f));
        FrameLayout frameLayout4 = this.s;
        bl1 bl1Var2 = this.f;
        boolean z3 = qo6.a0;
        frameLayout4.addView(bl1Var2, tzg.d(64, 64.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : 15.0f, 12.0f, z3 ? 15.0f : 0.0f, 12.0f));
        cl1 cl1Var = new cl1(this, context, r8);
        this.n = cl1Var;
        cl1Var.setSize(an.M(30.0f));
        this.n.setProgressColor(-1);
        this.n.setNoProgress(false);
        FrameLayout frameLayout5 = this.s;
        cl1 cl1Var2 = this.n;
        boolean z4 = qo6.a0;
        frameLayout5.addView(cl1Var2, tzg.d(64, 64.0f, (z4 ? 5 : 3) | 48, z4 ? 0.0f : 16.0f, 12.0f, z4 ? 16.0f : 0.0f, 12.0f));
        m0(false, false);
        dl1 dl1Var2 = new dl1(context, z01Var, this, 0, false, null, (byte) 1);
        this.c = dl1Var2;
        dl1Var2.N = true;
        dl1Var2.setHint(qo6.M0((i == 0 || i == 4 || i == 5) ? 2131751045 : 2131751044, null));
        String str = this.Q;
        if (str != null) {
            this.c.setText(str);
            dl1 dl1Var3 = this.c;
            dl1Var3.setSelection(dl1Var3.getText().length());
            this.Q = null;
        }
        TLRPC.User f = getUserConfig().f();
        int size = this.M.size() + 1;
        if (size >= 2 && size <= 5 && TextUtils.isEmpty(this.c.getText())) {
            String str2 = "";
            try {
            } catch (Exception e) {
                mk4.g(e, true);
            }
            if (size == 2) {
                str2 = qo6.a0("GroupCreateMembersTwo", null, 2131749092, f.first_name, k0(0));
            } else if (size == 3) {
                str2 = qo6.a0("GroupCreateMembersThree", null, 2131749093, f.first_name, k0(0), k0(1));
            } else if (size != 4) {
                if (size == 5) {
                    str2 = qo6.a0("GroupCreateMembersFive", null, 2131749095, f.first_name, k0(0), k0(1), k0(2), k0(3));
                }
                if (!TextUtils.isEmpty(str2)) {
                    this.c.setText(str2);
                    dl1 dl1Var4 = this.c;
                    dl1Var4.A(0, dl1Var4.getText().length());
                }
            } else {
                str2 = qo6.a0("GroupCreateMembersFour", null, 2131749094, f.first_name, k0(0), k0(1), k0(2));
            }
            if (!TextUtils.isEmpty(str2)) {
            }
        }
        this.c.setFilters(new InputFilter[]{new InputFilter.LengthFilter(100)});
        this.c.getEditText().addTextChangedListener(new d7(this, (byte) 28));
        this.w.a(this.c.a.length() > 0, false);
        FrameLayout frameLayout6 = this.s;
        dl1 dl1Var5 = this.c;
        boolean z5 = qo6.a0;
        frameLayout6.addView(dl1Var5, tzg.d(-1, -2.0f, 16, z5 ? 5.0f : 96.0f, 0.0f, z5 ? 96.0f : 5.0f, 0.0f));
        oo9 oo9Var = new oo9(context, null);
        this.b = oo9Var;
        oo9Var.z1();
        this.b.setSectionsDrawBackground(true);
        this.Z = new xh6(1, false);
        oo9 oo9Var2 = this.b;
        yo5 yo5Var = new yo5(this, context);
        this.a = yo5Var;
        oo9Var2.setAdapter(yo5Var);
        this.b.setLayoutManager(this.Z);
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setVerticalScrollbarPosition(qo6.a0 ? (byte) 1 : (byte) 2);
        z01Var.addView(this.b, 0, tzg.c(-1.0f, -1));
        this.b.setOnScrollListener(new ts2(this, (byte) 21));
        this.b.setOnItemClickListener(new wo5(this));
        return this.fragmentView;
    }

    @Override // a38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == 2) {
            if (this.b != null) {
                int intValue = ((Integer) objArr[0]).intValue();
                int i3 = kq7.A5;
                if ((intValue & 2) == 0 && (intValue & 1) == 0 && (intValue & 4) == 0) {
                    return;
                }
                int childCount = this.b.getChildCount();
                for (int i4 = 0; i4 < childCount; i4++) {
                    View childAt = this.b.getChildAt(i4);
                    if (childAt instanceof dp5) {
                        ((dp5) childAt).f(intValue);
                    }
                }
                return;
            }
            return;
        }
        if (i == e38.U) {
            this.X = 0;
            this.O = false;
            q4b q4bVar = this.w;
            if (q4bVar != null) {
                q4bVar.b(false);
            }
            dl1 dl1Var = this.c;
            if (dl1Var != null) {
                dl1Var.setEnabled(true);
                return;
            }
            return;
        }
        if (i == e38.T) {
            this.X = 0;
            long longValue = ((Long) objArr[0]).longValue();
            zo5 zo5Var = this.a0;
            if (zo5Var != null) {
                zo5Var.a(this, longValue);
            } else {
                e38.f(this.currentAccount).k(e38.s, new Object[0]);
                Bundle bundle = new Bundle();
                bundle.putLong("chat_id", longValue);
                bundle.putBoolean("just_created_chat", true);
                presentFragment(new rx1(bundle), true);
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

    @Override // d06
    public final boolean g() {
        return true;
    }

    @Override // d06
    public final zt8 getCloseIntoObject() {
        return null;
    }

    @Override // d06
    public final String getInitialSearchString() {
        return this.c.getText().toString();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final oo9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new ssd(this.b, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.f7));
        arrayList.add(new ssd(this.b, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.g7));
        arrayList.add(new ssd(this.b, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.h7));
        arrayList.add(new ssd(this.c, TLObject.FLAG_23, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.Gi));
        arrayList.add(new ssd(this.c, 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.Hi));
        arrayList.add(new ssd(this.c, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.e6));
        arrayList.add(new ssd(this.c, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.f6));
        arrayList.add(new ssd(this.b, 4, new Class[]{dp5.class}, new String[]{"textView"}, (Drawable[]) null, (rsd) null, ord.Ji));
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
        arrayList.addAll(at7.b0(this.currentAccount).l0(arrayList2));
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
            bl1 bl1Var = this.f;
            if (z) {
                bl1Var.setAlpha(1.0f);
                this.f.setVisibility(4);
                this.n.setAlpha(1.0f);
                this.n.setVisibility(0);
                return;
            }
            bl1Var.setAlpha(1.0f);
            this.f.setVisibility(0);
            this.n.setAlpha(0.0f);
            this.n.setVisibility(4);
            return;
        }
        this.h = new AnimatorSet();
        if (z) {
            this.n.setVisibility(0);
            AnimatorSet animatorSet2 = this.h;
            bl1 bl1Var2 = this.f;
            Property property = View.ALPHA;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(bl1Var2, (Property<bl1, Float>) property, 0.0f), ObjectAnimator.ofFloat(this.n, (Property<cl1, Float>) property, 1.0f));
        } else {
            this.f.setVisibility(0);
            AnimatorSet animatorSet3 = this.h;
            bl1 bl1Var3 = this.f;
            Property property2 = View.ALPHA;
            animatorSet3.playTogether(ObjectAnimator.ofFloat(bl1Var3, (Property<bl1, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.n, (Property<cl1, Float>) property2, 0.0f));
        }
        this.h.setDuration(180L);
        this.h.addListener(new pp4((byte) 5, this, z));
        this.h.start();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        this.P.h(i, i2, intent);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        dl1 dl1Var = this.c;
        if (dl1Var == null || !dl1Var.e) {
            return super.onBackPressed(z);
        }
        if (!z) {
            return false;
        }
        dl1Var.m(true);
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        ap5 ap5Var;
        e38.f(this.currentAccount).b(this, 2);
        e38.f(this.currentAccount).b(this, e38.T);
        e38.f(this.currentAccount).b(this, e38.U);
        e06 e06Var = new e06(2, true, true);
        this.P = e06Var;
        e06Var.a = this;
        e06Var.b = this;
        long[] longArray = getArguments().getLongArray("result");
        if (longArray != null) {
            this.M = new ArrayList(longArray.length);
            int i = 0;
            while (i < longArray.length) {
                i = kuf.f(i, 1, longArray[i], this.M);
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
            ap5Var = this;
        } else {
            CountDownLatch countDownLatch = new CountDownLatch(1);
            ArrayList arrayList2 = new ArrayList();
            ap5Var = this;
            at7.b0(this.currentAccount).a.b(new oi5((Object) ap5Var, (Object) arrayList2, (Object) arrayList, (Object) countDownLatch, (byte) 3));
            try {
                countDownLatch.await();
            } catch (Exception e) {
                mk4.g(e, true);
            }
            if (arrayList.size() != arrayList2.size() || arrayList2.isEmpty()) {
                return false;
            }
            int size = arrayList2.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList2.get(i3);
                i3++;
                ap5Var.getMessagesController().p4((TLRPC.User) obj, true, false);
            }
        }
        ap5Var.Y = ap5Var.getUserConfig().t0 * 60;
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        e38.f(this.currentAccount).n(this, 2);
        e38.f(this.currentAccount).n(this, e38.T);
        e38.f(this.currentAccount).n(this, e38.U);
        this.P.c();
        if (this.X != 0) {
            ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.X, true);
        }
        dl1 dl1Var = this.c;
        if (dl1Var != null) {
            dl1Var.q();
        }
        an.C2(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        dl1 dl1Var = this.c;
        if (dl1Var != null) {
            dl1Var.u();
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
        dl1 dl1Var = this.c;
        if (dl1Var != null) {
            dl1Var.v();
        }
        yo5 yo5Var = this.a;
        if (yo5Var != null) {
            yo5Var.f();
        }
        this.P.k();
        an.a3(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
        } catch (Exception e) {
            mk4.g(e, true);
        }
        try {
            oo9 oo9Var = this.b;
            if (oo9Var != null) {
                oo9Var.F1();
                if (this.b.getFastScroll() != null) {
                    this.b.getFastScroll().invalidate();
                }
            }
            dl1 dl1Var = this.c;
            if (dl1Var == null || dl1Var.getEditText() == null) {
                return;
            }
            this.c.getEditText().setCursorColor(getThemedColor(ord.A6));
            this.c.getEditText().v(getThemedColor(ord.e6), getThemedColor(ord.f6), getThemedColor(ord.j7));
        } catch (Exception e2) {
            mk4.g(e2, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z) {
            dl1 dl1Var = this.c;
            v04 v04Var = dl1Var.a;
            v04Var.requestFocus();
            a14 a14Var = dl1Var.T;
            if (a14Var != null) {
                ((t42) ((mgf) a14Var).b).v(v04Var);
            } else {
                an.J3(v04Var);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void restoreSelfArgs(Bundle bundle) {
        e06 e06Var = this.P;
        if (e06Var != null) {
            e06Var.f = bundle.getString("path");
        }
        String string = bundle.getString("nameTextView");
        if (string != null) {
            dl1 dl1Var = this.c;
            if (dl1Var != null) {
                dl1Var.setText(string);
            } else {
                this.Q = string;
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void saveSelfArgs(Bundle bundle) {
        String str;
        e06 e06Var = this.P;
        if (e06Var != null && (str = e06Var.f) != null) {
            bundle.putString("path", str);
        }
        dl1 dl1Var = this.c;
        if (dl1Var != null) {
            String obj = dl1Var.getText().toString();
            if (obj.length() != 0) {
                bundle.putString("nameTextView", obj);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override // d06
    public final void a0() {
    }
}
