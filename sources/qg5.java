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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class qg5 extends e implements ss7, gr5 {
    public k1c H;
    public k1c I;
    public dbd J;
    public String K;
    public double L;
    public ArrayList M;
    public boolean N;
    public boolean O;
    public hr5 P;
    public String Q;
    public final int R;
    public final boolean S;
    public a79 T;
    public final boolean U;
    public String V;
    public final Location W;
    public int X;
    public int Y;
    public l86 Z;
    public ji1 a;
    public pg5 a0;
    public rb9 b;
    public cj1 c;
    public jd0 d;
    public i91 e;
    public aj1 f;
    public AnimatorSet h;
    public bj1 n;
    public final nd0 r;
    public FrameLayout s;
    public soa w;
    public TLRPC.FileLocation x;
    public TLRPC.FileLocation y;

    public qg5(Bundle bundle) {
        super(bundle);
        this.R = bundle.getInt("chatType", 0);
        this.r = new nd0((wue) null);
        this.V = bundle.getString("address");
        this.W = (Location) bundle.getParcelable("location");
        this.U = bundle.getBoolean("forImport", false);
        this.Q = bundle.getString("title", null);
        this.S = bundle.getBoolean("canToggleTopics", true);
    }

    @Override // gr5
    public final boolean A() {
        return false;
    }

    @Override // gr5
    public final void D(k1c k1cVar, k1c k1cVar2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, dbd dbdVar) {
        pm.h3(new ui1((e) this, k1cVar, k1cVar2, dbdVar, str, d, photoSize2, photoSize, (byte) 4));
    }

    @Override // gr5
    public final void M(float f) {
        bj1 bj1Var = this.n;
        if (bj1Var == null) {
            return;
        }
        bj1Var.setProgress(f);
    }

    @Override // gr5
    public final void V(boolean z, boolean z2) {
        bj1 bj1Var = this.n;
        if (bj1Var == null) {
            return;
        }
        bj1Var.setProgress(0.0f);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ave.B6));
        hashSet.add(Integer.valueOf(ave.A6));
        hashSet.add(Integer.valueOf(ave.O7));
        hashSet.add(Integer.valueOf(ave.N7));
        hashSet.add(Integer.valueOf(ave.M7));
        hashSet.add(Integer.valueOf(ave.L7));
        hashSet.add(Integer.valueOf(ave.K7));
        hashSet.add(Integer.valueOf(ave.J7));
        hashSet.add(Integer.valueOf(ave.I7));
        hashSet.add(Integer.valueOf(ave.D7));
        hashSet.add(Integer.valueOf(ave.s6));
        hashSet.add(Integer.valueOf(ave.h6));
        hashSet.add(Integer.valueOf(ave.F6));
        hashSet.add(Integer.valueOf(ave.V6));
        hashSet.add(Integer.valueOf(ave.X6));
        hashSet.add(Integer.valueOf(ave.c6));
        hashSet.add(Integer.valueOf(ave.n8));
        hashSet.add(Integer.valueOf(ave.u8));
        hashSet.add(Integer.valueOf(ave.p8));
        hashSet.add(Integer.valueOf(ave.m8));
        hashSet.add(Integer.valueOf(ave.X5));
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x02bd  */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View createView(Context context) {
        cj1 cj1Var = this.c;
        if (cj1Var != null) {
            cj1Var.q();
        }
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(rf6.M0(2131747874, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new tg2(this, (byte) 25));
        this.w = this.simpleActionBar.D(1, rf6.M0(2131751676, null), null, null);
        oz0 oz0Var = new oz0(this, context, (byte) 3);
        this.fragmentView = oz0Var;
        oz0Var.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        this.fragmentView.setOnTouchListener(new n42((byte) 8));
        FrameLayout frameLayout = new FrameLayout(context);
        this.s = frameLayout;
        frameLayout.setLayoutParams(new dc9(-1, -2));
        jd0 jd0Var = new jd0((byte) 6, context, this);
        this.d = jd0Var;
        int i = this.R;
        byte b = 5;
        jd0Var.setRoundRadius(pm.M(i == 5 ? 16.0f : 32.0f));
        nd0 nd0Var = this.r;
        nd0Var.j(5L, null, null, null);
        this.d.setImageDrawable(nd0Var);
        this.d.setContentDescription(rf6.M0(2131752046, null));
        FrameLayout frameLayout2 = this.s;
        jd0 jd0Var2 = this.d;
        boolean z = rf6.a0;
        frameLayout2.addView(jd0Var2, g2i.d(64, 64.0f, (z ? 5 : 3) | 48, z ? 0.0f : 16.0f, 12.0f, z ? 16.0f : 0.0f, 12.0f));
        Paint paint = new Paint(1);
        paint.setColor(1426063360);
        i91 i91Var = new i91((Object) this, context, (Object) paint, (byte) 9);
        this.e = i91Var;
        FrameLayout frameLayout3 = this.s;
        boolean z2 = rf6.a0;
        frameLayout3.addView(i91Var, g2i.d(64, 64.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : 16.0f, 12.0f, z2 ? 16.0f : 0.0f, 12.0f));
        this.e.setOnClickListener(new c15(this, (byte) 11));
        this.T = new a79(R.raw.camera, pm.M(60.0f), pm.M(60.0f), false, null);
        aj1 aj1Var = new aj1((byte) 4, context, this);
        this.f = aj1Var;
        aj1Var.setScaleType(ImageView.ScaleType.CENTER);
        this.f.setAnimation(this.T);
        this.f.setEnabled(false);
        this.f.setClickable(false);
        this.f.setPadding(pm.M(0.0f), 0, 0, pm.M(1.0f));
        FrameLayout frameLayout4 = this.s;
        aj1 aj1Var2 = this.f;
        boolean z3 = rf6.a0;
        frameLayout4.addView(aj1Var2, g2i.d(64, 64.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : 15.0f, 12.0f, z3 ? 15.0f : 0.0f, 12.0f));
        bj1 bj1Var = new bj1(this, context, r8);
        this.n = bj1Var;
        bj1Var.setSize(pm.M(30.0f));
        this.n.setProgressColor(-1);
        this.n.setNoProgress(false);
        FrameLayout frameLayout5 = this.s;
        bj1 bj1Var2 = this.n;
        boolean z4 = rf6.a0;
        frameLayout5.addView(bj1Var2, g2i.d(64, 64.0f, (z4 ? 5 : 3) | 48, z4 ? 0.0f : 16.0f, 12.0f, z4 ? 16.0f : 0.0f, 12.0f));
        l0(false, false);
        cj1 cj1Var2 = new cj1(context, oz0Var, this, 0, false, null, (byte) 1);
        this.c = cj1Var2;
        cj1Var2.N = true;
        cj1Var2.setHint(rf6.M0((i == 0 || i == 4 || i == 5) ? 2131751045 : 2131751044, null));
        String str = this.Q;
        if (str != null) {
            this.c.setText(str);
            cj1 cj1Var3 = this.c;
            cj1Var3.setSelection(cj1Var3.getText().length());
            this.Q = null;
        }
        s8d f = getUserConfig().f();
        int size = this.M.size() + 1;
        if (size >= 2 && size <= 5 && TextUtils.isEmpty(this.c.getText())) {
            String str2 = "";
            try {
            } catch (Exception e) {
                qe4.g(e, true);
            }
            if (size == 2) {
                str2 = rf6.a0("GroupCreateMembersTwo", null, 2131749092, f.first_name, j0(0));
            } else if (size == 3) {
                str2 = rf6.a0("GroupCreateMembersThree", null, 2131749093, f.first_name, j0(0), j0(1));
            } else if (size != 4) {
                if (size == 5) {
                    str2 = rf6.a0("GroupCreateMembersFive", null, 2131749095, f.first_name, j0(0), j0(1), j0(2), j0(3));
                }
                if (!TextUtils.isEmpty(str2)) {
                    this.c.setText(str2);
                    cj1 cj1Var4 = this.c;
                    cj1Var4.A(0, cj1Var4.getText().length());
                }
            } else {
                str2 = rf6.a0("GroupCreateMembersFour", null, 2131749094, f.first_name, j0(0), j0(1), j0(2));
            }
            if (!TextUtils.isEmpty(str2)) {
            }
        }
        this.c.setFilters(new InputFilter[]{new InputFilter.LengthFilter(100)});
        this.c.getEditText().addTextChangedListener(new ez4(this, b));
        this.w.a(this.c.a.length() > 0, false);
        FrameLayout frameLayout6 = this.s;
        cj1 cj1Var5 = this.c;
        boolean z5 = rf6.a0;
        frameLayout6.addView(cj1Var5, g2i.d(-1, -2.0f, 16, z5 ? 5.0f : 96.0f, 0.0f, z5 ? 96.0f : 5.0f, 0.0f));
        rb9 rb9Var = new rb9(context, null);
        this.b = rb9Var;
        rb9Var.z1();
        this.b.setSectionsDrawBackground(true);
        this.Z = new l86(1, false);
        rb9 rb9Var2 = this.b;
        ji1 ji1Var = new ji1(this, context);
        this.a = ji1Var;
        rb9Var2.setAdapter(ji1Var);
        this.b.setLayoutManager(this.Z);
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setVerticalScrollbarPosition(rf6.a0 ? (byte) 1 : (byte) 2);
        oz0Var.addView(this.b, 0, g2i.c(-1.0f, -1));
        this.b.setOnScrollListener(new qo2(this, (byte) 22));
        this.b.setOnItemClickListener(new ng5(this));
        return this.fragmentView;
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == 2) {
            if (this.b != null) {
                int intValue = ((Integer) objArr[0]).intValue();
                int i3 = gg7.A5;
                if ((intValue & 2) == 0 && (intValue & 1) == 0 && (intValue & 4) == 0) {
                    return;
                }
                int childCount = this.b.getChildCount();
                for (int i4 = 0; i4 < childCount; i4++) {
                    View childAt = this.b.getChildAt(i4);
                    if (childAt instanceof tg5) {
                        ((tg5) childAt).f(intValue);
                    }
                }
                return;
            }
            return;
        }
        if (i == ws7.U) {
            this.X = 0;
            this.O = false;
            soa soaVar = this.w;
            if (soaVar != null) {
                soaVar.b(false);
            }
            cj1 cj1Var = this.c;
            if (cj1Var != null) {
                cj1Var.setEnabled(true);
                return;
            }
            return;
        }
        if (i == ws7.T) {
            this.X = 0;
            long longValue = ((Long) objArr[0]).longValue();
            pg5 pg5Var = this.a0;
            if (pg5Var != null) {
                pg5Var.h(this, longValue);
            } else {
                ws7.f(this.currentAccount).k(ws7.s, new Object[0]);
                Bundle bundle = new Bundle();
                bundle.putLong("chat_id", longValue);
                bundle.putBoolean("just_created_chat", true);
                presentFragment(new wu1(bundle), true);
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

    @Override // gr5
    public final boolean e() {
        return true;
    }

    @Override // gr5
    public final li8 getCloseIntoObject() {
        return null;
    }

    @Override // gr5
    public final String getInitialSearchString() {
        return this.c.getText().toString();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final rb9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new dwe(this.b, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.f7));
        arrayList.add(new dwe(this.b, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.g7));
        arrayList.add(new dwe(this.b, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.h7));
        arrayList.add(new dwe(this.c, TLObject.FLAG_23, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.Gi));
        arrayList.add(new dwe(this.c, 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.Hi));
        arrayList.add(new dwe(this.c, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.e6));
        arrayList.add(new dwe(this.c, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.f6));
        arrayList.add(new dwe(this.b, 4, new Class[]{tg5.class}, new String[]{"textView"}, (Drawable[]) null, (cwe) null, ave.Ji));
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
        arrayList.addAll(wi7.c0(this.currentAccount).m0(arrayList2));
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
            aj1 aj1Var = this.f;
            if (z) {
                aj1Var.setAlpha(1.0f);
                this.f.setVisibility(4);
                this.n.setAlpha(1.0f);
                this.n.setVisibility(0);
                return;
            }
            aj1Var.setAlpha(1.0f);
            this.f.setVisibility(0);
            this.n.setAlpha(0.0f);
            this.n.setVisibility(4);
            return;
        }
        this.h = new AnimatorSet();
        if (z) {
            this.n.setVisibility(0);
            AnimatorSet animatorSet2 = this.h;
            aj1 aj1Var2 = this.f;
            Property property = View.ALPHA;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(aj1Var2, (Property<aj1, Float>) property, 0.0f), ObjectAnimator.ofFloat(this.n, (Property<bj1, Float>) property, 1.0f));
        } else {
            this.f.setVisibility(0);
            AnimatorSet animatorSet3 = this.h;
            aj1 aj1Var3 = this.f;
            Property property2 = View.ALPHA;
            animatorSet3.playTogether(ObjectAnimator.ofFloat(aj1Var3, (Property<aj1, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.n, (Property<bj1, Float>) property2, 0.0f));
        }
        this.h.setDuration(180L);
        this.h.addListener(new ij4(this, z, (byte) 5));
        this.h.start();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        this.P.h(i, i2, intent);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        cj1 cj1Var = this.c;
        if (cj1Var == null || !cj1Var.e) {
            return super.onBackPressed(z);
        }
        if (!z) {
            return false;
        }
        cj1Var.m(true);
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        qg5 qg5Var;
        ws7.f(this.currentAccount).b(this, 2);
        ws7.f(this.currentAccount).b(this, ws7.T);
        ws7.f(this.currentAccount).b(this, ws7.U);
        hr5 hr5Var = new hr5(2, true, true);
        this.P = hr5Var;
        hr5Var.a = this;
        hr5Var.b = this;
        long[] longArray = getArguments().getLongArray("result");
        if (longArray != null) {
            this.M = new ArrayList(longArray.length);
            int i = 0;
            while (i < longArray.length) {
                i = emg.f(i, 1, longArray[i], this.M);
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
            qg5Var = this;
        } else {
            CountDownLatch countDownLatch = new CountDownLatch(1);
            ArrayList arrayList2 = new ArrayList();
            qg5Var = this;
            wi7.c0(this.currentAccount).a.b(new tb5((Object) qg5Var, (Object) arrayList2, (Object) arrayList, (Object) countDownLatch, (byte) 3));
            try {
                countDownLatch.await();
            } catch (Exception e) {
                qe4.g(e, true);
            }
            if (arrayList.size() != arrayList2.size() || arrayList2.isEmpty()) {
                return false;
            }
            int size = arrayList2.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList2.get(i3);
                i3++;
                qg5Var.getMessagesController().n4((s8d) obj, true, false);
            }
        }
        qg5Var.Y = qg5Var.getUserConfig().t0 * 60;
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ws7.f(this.currentAccount).n(this, 2);
        ws7.f(this.currentAccount).n(this, ws7.T);
        ws7.f(this.currentAccount).n(this, ws7.U);
        this.P.c();
        if (this.X != 0) {
            ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.X, true);
        }
        cj1 cj1Var = this.c;
        if (cj1Var != null) {
            cj1Var.q();
        }
        pm.C2(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        cj1 cj1Var = this.c;
        if (cj1Var != null) {
            cj1Var.u();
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
        cj1 cj1Var = this.c;
        if (cj1Var != null) {
            cj1Var.v();
        }
        ji1 ji1Var = this.a;
        if (ji1Var != null) {
            ji1Var.f();
        }
        this.P.k();
        pm.a3(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
        } catch (Exception e) {
            qe4.g(e, true);
        }
        try {
            rb9 rb9Var = this.b;
            if (rb9Var != null) {
                rb9Var.F1();
                if (this.b.getFastScroll() != null) {
                    this.b.getFastScroll().invalidate();
                }
            }
            cj1 cj1Var = this.c;
            if (cj1Var == null || cj1Var.getEditText() == null) {
                return;
            }
            this.c.getEditText().setCursorColor(getThemedColor(ave.A6));
            this.c.getEditText().v(getThemedColor(ave.e6), getThemedColor(ave.f6), getThemedColor(ave.j7));
        } catch (Exception e2) {
            qe4.g(e2, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z) {
            cj1 cj1Var = this.c;
            dw3 dw3Var = cj1Var.a;
            dw3Var.requestFocus();
            iw3 iw3Var = cj1Var.T;
            if (iw3Var != null) {
                ((s12) ((jt2) iw3Var).b).v(dw3Var);
            } else {
                pm.J3(dw3Var);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void restoreSelfArgs(Bundle bundle) {
        hr5 hr5Var = this.P;
        if (hr5Var != null) {
            hr5Var.f = bundle.getString("path");
        }
        String string = bundle.getString("nameTextView");
        if (string != null) {
            cj1 cj1Var = this.c;
            if (cj1Var != null) {
                cj1Var.setText(string);
            } else {
                this.Q = string;
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void saveSelfArgs(Bundle bundle) {
        String str;
        hr5 hr5Var = this.P;
        if (hr5Var != null && (str = hr5Var.f) != null) {
            bundle.putString("path", str);
        }
        cj1 cj1Var = this.c;
        if (cj1Var != null) {
            String obj = cj1Var.getText().toString();
            if (obj.length() != 0) {
                bundle.putString("nameTextView", obj);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override // gr5
    public final void b0() {
    }
}
