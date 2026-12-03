// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.location.Location;
import android.os.Bundle;
import android.os.Vibrator;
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
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class sg5 extends e implements as7, sr5 {
    public TLRPC.FileLocation E;
    public TLRPC.FileLocation F;
    public TLRPC.InputFile G;
    public TLRPC.InputFile H;
    public TLRPC.VideoSize I;
    public String J;
    public double K;
    public ArrayList L;
    public boolean M;
    public boolean N;
    public tr5 O;
    public String P;
    public final int Q;
    public final boolean R;
    public l79 S;
    public final boolean T;
    public String U;
    public final Location V;
    public int W;
    public int X;
    public mg4 Y;
    public rg5 Z;
    public qg5 a;
    public mc9 b;
    public nw3 c;
    public jc0 d;
    public y81 e;
    public ej1 f;
    public AnimatorSet h;
    public fj1 n;
    public final oc0 r;
    public FrameLayout s;
    public rs4 w;
    public m8 x;
    public Drawable y;

    public sg5(Bundle bundle) {
        super(bundle);
        this.Q = bundle.getInt("chatType", 0);
        this.r = new oc0((stb) null);
        this.U = bundle.getString("address");
        this.V = (Location) bundle.getParcelable("location");
        this.T = bundle.getBoolean("forImport", false);
        this.P = bundle.getString("title", null);
        this.R = bundle.getBoolean("canToggleTopics", true);
    }

    @Override // sr5
    public final void J(float f) {
        fj1 fj1Var = this.n;
        if (fj1Var == null) {
            return;
        }
        fj1Var.setProgress(f);
    }

    @Override // sr5
    public final void P(boolean z, boolean z2) {
        fj1 fj1Var = this.n;
        if (fj1Var == null) {
            return;
        }
        fj1Var.setProgress(0.0f);
    }

    @Override // sr5
    public final void V(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        ol.d3(new zi1((e) this, inputFile, inputFile2, videoSize, str, d, photoSize2, photoSize, (byte) 4));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(xtb.H6));
        hashSet.add(Integer.valueOf(xtb.G6));
        hashSet.add(Integer.valueOf(xtb.U7));
        hashSet.add(Integer.valueOf(xtb.T7));
        hashSet.add(Integer.valueOf(xtb.S7));
        hashSet.add(Integer.valueOf(xtb.R7));
        hashSet.add(Integer.valueOf(xtb.Q7));
        hashSet.add(Integer.valueOf(xtb.P7));
        hashSet.add(Integer.valueOf(xtb.O7));
        hashSet.add(Integer.valueOf(xtb.J7));
        hashSet.add(Integer.valueOf(xtb.y6));
        hashSet.add(Integer.valueOf(xtb.n6));
        hashSet.add(Integer.valueOf(xtb.L6));
        hashSet.add(Integer.valueOf(xtb.b7));
        hashSet.add(Integer.valueOf(xtb.d7));
        hashSet.add(Integer.valueOf(xtb.i6));
        hashSet.add(Integer.valueOf(xtb.t8));
        hashSet.add(Integer.valueOf(xtb.A8));
        hashSet.add(Integer.valueOf(xtb.v8));
        hashSet.add(Integer.valueOf(xtb.s8));
        hashSet.add(Integer.valueOf(xtb.d6));
    }

    public final String c0(int i) {
        return getMessagesController().X1((Long) this.L.get(i)).first_name;
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x0316  */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View createView(Context context) {
        nw3 nw3Var = this.c;
        if (nw3Var != null) {
            nw3Var.q();
        }
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        final byte b = 1;
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setTitle(pf6.M0(2131748016, null));
        a aVar = this.actionBar;
        int i = xtb.a7;
        vub.h(i, getResourceProvider(), aVar);
        final byte b2 = 0;
        this.actionBar.setCastShadows(false);
        this.actionBar.setActionBarMenuOnItemClick(new ep2(this, (byte) 24));
        byte b3 = 3;
        gz0 gz0Var = new gz0(this, context, b3);
        vub.h(i, getResourceProvider(), gz0Var);
        this.fragmentView = gz0Var;
        gz0Var.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        byte b4 = 10;
        this.fragmentView.setOnTouchListener(new d12((byte) 10));
        this.y = context.getResources().getDrawable(R.drawable.greydivider_top).mutate();
        lub lubVar = new lub((byte) 8, context, this);
        lubVar.setOrientation(1);
        gz0Var.addView(lubVar, tye.c(-1.0f, -1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.s = frameLayout;
        int M = ol.M(16.0f);
        int i2 = xtb.d6;
        InsetDrawable d0 = xtb.d0(M, getThemedColor(i2));
        rub M2 = vub.M(i2);
        stb resourceProvider = getResourceProvider();
        frameLayout.setBackground(d0);
        vub.j(frameLayout, d0, M2, null, resourceProvider);
        lubVar.addView(this.s, tye.k(9.0f, 0.0f, 9.0f, 0.0f, -1, -2));
        jc0 jc0Var = new jc0((byte) 5, context, this);
        this.d = jc0Var;
        int i3 = this.Q;
        jc0Var.setRoundRadius(ol.M(i3 == 5 ? 16.0f : 32.0f));
        oc0 oc0Var = this.r;
        oc0Var.j(5L, null, null, null);
        this.d.setImageDrawable(oc0Var);
        this.d.setContentDescription(pf6.M0(2131752080, null));
        FrameLayout frameLayout2 = this.s;
        jc0 jc0Var2 = this.d;
        boolean z = pf6.a0;
        frameLayout2.addView(jc0Var2, tye.d(64, 64.0f, (z ? 5 : 3) | 48, z ? 0.0f : 16.0f, 16.0f, z ? 16.0f : 0.0f, 16.0f));
        Paint paint = new Paint(1);
        paint.setColor(1426063360);
        y81 y81Var = new y81(this, context, paint, b4);
        this.e = y81Var;
        FrameLayout frameLayout3 = this.s;
        boolean z2 = pf6.a0;
        frameLayout3.addView(y81Var, tye.d(64, 64.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : 16.0f, 16.0f, z2 ? 16.0f : 0.0f, 16.0f));
        this.e.setOnClickListener(new View.OnClickListener(this) { // from class: ng5
            public final /* synthetic */ sg5 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (b2) {
                    case 0:
                        sg5 sg5Var = this.b;
                        sg5Var.O.n(sg5Var.E != null, new rc5(sg5Var, (byte) 7), new o1(sg5Var, (byte) 24), 0);
                        sg5Var.S.H(0);
                        sg5Var.S.K(43);
                        sg5Var.f.d();
                        break;
                    default:
                        sg5 sg5Var2 = this.b;
                        if (!sg5Var2.N) {
                            if (sg5Var2.c.a.length() != 0) {
                                sg5Var2.N = true;
                                ol.u1(sg5Var2.c);
                                sg5Var2.c.setEnabled(false);
                                if (!sg5Var2.O.g()) {
                                    rs4 rs4Var = sg5Var2.w;
                                    if (rs4Var != null) {
                                        rs4Var.f(true, true);
                                    }
                                    sg5Var2.W = sg5Var2.getMessagesController().S(sg5Var2.c.getText().toString(), sg5Var2.L, null, sg5Var2.Q, sg5Var2.T, sg5Var2.V, sg5Var2.U, sg5Var2.X, sg5Var2);
                                    break;
                                } else {
                                    sg5Var2.M = true;
                                    break;
                                }
                            } else {
                                Vibrator vibrator = (Vibrator) sg5Var2.getParentActivity().getSystemService("vibrator");
                                if (vibrator != null) {
                                    vibrator.vibrate(200L);
                                }
                                ol.A3(sg5Var2.c);
                                break;
                            }
                        }
                        break;
                }
            }
        });
        this.S = new l79(R.raw.camera, ol.M(60.0f), ol.M(60.0f), false, null);
        ej1 ej1Var = new ej1(b3, context, this);
        this.f = ej1Var;
        ej1Var.setScaleType(ImageView.ScaleType.CENTER);
        this.f.setAnimation(this.S);
        this.f.setEnabled(false);
        this.f.setClickable(false);
        this.f.setPadding(ol.M(0.0f), 0, 0, ol.M(1.0f));
        FrameLayout frameLayout4 = this.s;
        ej1 ej1Var2 = this.f;
        boolean z3 = pf6.a0;
        frameLayout4.addView(ej1Var2, tye.d(64, 64.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : 15.0f, 16.0f, z3 ? 15.0f : 0.0f, 16.0f));
        fj1 fj1Var = new fj1(this, context, b);
        this.n = fj1Var;
        fj1Var.setSize(ol.M(30.0f));
        this.n.setProgressColor(-1);
        this.n.setNoProgress(false);
        FrameLayout frameLayout5 = this.s;
        fj1 fj1Var2 = this.n;
        boolean z4 = pf6.a0;
        frameLayout5.addView(fj1Var2, tye.d(64, 64.0f, (z4 ? 5 : 3) | 48, z4 ? 0.0f : 16.0f, 16.0f, z4 ? 16.0f : 0.0f, 16.0f));
        e0(false, false);
        nw3 nw3Var2 = new nw3(context, gz0Var, this, 0, false, null);
        this.c = nw3Var2;
        nw3Var2.setHint(pf6.M0((i3 == 0 || i3 == 4 || i3 == 5) ? 2131751079 : 2131751078, null));
        String str = this.P;
        if (str != null) {
            this.c.setText(str);
            nw3 nw3Var3 = this.c;
            nw3Var3.setSelection(nw3Var3.getText().length());
            this.P = null;
        }
        TLRPC.User f = getUserConfig().f();
        int size = this.L.size() + 1;
        if (size >= 2 && size <= 5 && TextUtils.isEmpty(this.c.getText())) {
            String str2 = "";
            try {
            } catch (Exception e) {
                ve4.g(e, true);
            }
            if (size == 2) {
                str2 = pf6.a0("GroupCreateMembersTwo", null, 2131749196, f.first_name, c0(0));
            } else if (size == 3) {
                str2 = pf6.a0("GroupCreateMembersThree", null, 2131749197, f.first_name, c0(0), c0(1));
            } else if (size != 4) {
                if (size == 5) {
                    str2 = pf6.a0("GroupCreateMembersFive", null, 2131749199, f.first_name, c0(0), c0(1), c0(2), c0(3));
                }
                if (!TextUtils.isEmpty(str2)) {
                    this.c.setText(str2);
                    nw3 nw3Var4 = this.c;
                    nw3Var4.A(0, nw3Var4.getText().length());
                }
            } else {
                str2 = pf6.a0("GroupCreateMembersFour", null, 2131749198, f.first_name, c0(0), c0(1), c0(2));
            }
            if (!TextUtils.isEmpty(str2)) {
            }
        }
        this.c.setFilters(new InputFilter[]{new InputFilter.LengthFilter(100)});
        FrameLayout frameLayout6 = this.s;
        nw3 nw3Var5 = this.c;
        boolean z5 = pf6.a0;
        frameLayout6.addView(nw3Var5, tye.d(-1, -2.0f, 16, z5 ? 5.0f : 96.0f, 0.0f, z5 ? 96.0f : 5.0f, 0.0f));
        mc9 mc9Var = new mc9(context, null);
        this.b = mc9Var;
        mc9Var.y1();
        this.Y = new mg4(1, this.b);
        mc9 mc9Var2 = this.b;
        qg5 qg5Var = new qg5(this, context);
        this.a = qg5Var;
        mc9Var2.setAdapter(qg5Var);
        this.b.setLayoutManager(this.Y);
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setVerticalScrollbarPosition(pf6.a0 ? 1 : 2);
        lubVar.addView(this.b, tye.o(-1, -1));
        this.b.setOnScrollListener(new gq2(this, (byte) 19));
        this.b.setOnItemClickListener(new og5(this));
        rs4 rs4Var = new rs4(this.resourceProvider, context, false);
        this.w = rs4Var;
        ys9.b(rs4Var);
        gz0Var.addView(this.w, rs4.b());
        this.w.setOnClickListener(new View.OnClickListener(this) { // from class: ng5
            public final /* synthetic */ sg5 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (b) {
                    case 0:
                        sg5 sg5Var = this.b;
                        sg5Var.O.n(sg5Var.E != null, new rc5(sg5Var, (byte) 7), new o1(sg5Var, (byte) 24), 0);
                        sg5Var.S.H(0);
                        sg5Var.S.K(43);
                        sg5Var.f.d();
                        break;
                    default:
                        sg5 sg5Var2 = this.b;
                        if (!sg5Var2.N) {
                            if (sg5Var2.c.a.length() != 0) {
                                sg5Var2.N = true;
                                ol.u1(sg5Var2.c);
                                sg5Var2.c.setEnabled(false);
                                if (!sg5Var2.O.g()) {
                                    rs4 rs4Var2 = sg5Var2.w;
                                    if (rs4Var2 != null) {
                                        rs4Var2.f(true, true);
                                    }
                                    sg5Var2.W = sg5Var2.getMessagesController().S(sg5Var2.c.getText().toString(), sg5Var2.L, null, sg5Var2.Q, sg5Var2.T, sg5Var2.V, sg5Var2.U, sg5Var2.X, sg5Var2);
                                    break;
                                } else {
                                    sg5Var2.M = true;
                                    break;
                                }
                            } else {
                                Vibrator vibrator = (Vibrator) sg5Var2.getParentActivity().getSystemService("vibrator");
                                if (vibrator != null) {
                                    vibrator.vibrate(200L);
                                }
                                ol.A3(sg5Var2.c);
                                break;
                            }
                        }
                        break;
                }
            }
        });
        this.w.setContentDescription(pf6.M0(2131751311, null));
        this.w.c.setImageResource(R.drawable.checkbig);
        return this.fragmentView;
    }

    @Override // sr5
    public final boolean d() {
        return true;
    }

    public final /* synthetic */ void d0(ArrayList arrayList, ArrayList arrayList2, CountDownLatch countDownLatch) {
        arrayList.addAll(pj7.a0(this.currentAccount).k0(arrayList2));
        countDownLatch.countDown();
    }

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == 2) {
            if (this.b != null) {
                int intValue = ((Integer) objArr[0]).intValue();
                int i3 = zg7.s5;
                if ((intValue & 2) == 0 && (intValue & 1) == 0 && (intValue & 4) == 0) {
                    return;
                }
                int childCount = this.b.getChildCount();
                for (int i4 = 0; i4 < childCount; i4++) {
                    View childAt = this.b.getChildAt(i4);
                    if (childAt instanceof vg5) {
                        ((vg5) childAt).f(intValue);
                    }
                }
                return;
            }
            return;
        }
        if (i == es7.S) {
            this.W = 0;
            this.N = false;
            rs4 rs4Var = this.w;
            if (rs4Var != null) {
                rs4Var.f(false, true);
            }
            nw3 nw3Var = this.c;
            if (nw3Var != null) {
                nw3Var.setEnabled(true);
                return;
            }
            return;
        }
        if (i == es7.R) {
            this.W = 0;
            long longValue = ((Long) objArr[0]).longValue();
            rg5 rg5Var = this.Z;
            if (rg5Var != null) {
                rg5Var.a(this, longValue);
            } else {
                es7.f(this.currentAccount).k(es7.s, new Object[0]);
                Bundle bundle = new Bundle();
                bundle.putLong("chat_id", longValue);
                bundle.putBoolean("just_created_chat", true);
                presentFragment(new bw1(bundle), true);
            }
            if (this.G == null && this.H == null && this.I == null) {
                return;
            }
            getMessagesController().z(longValue, null, this.G, this.H, this.I, this.K, this.J, this.E, this.F, null);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void dismissCurrentDialog() {
        if (this.O.f(this.visibleDialog)) {
            return;
        }
        super.dismissCurrentDialog();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean dismissDialogOnPause(Dialog dialog) {
        return dialog != this.O.c && super.dismissDialogOnPause(dialog);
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
            ej1 ej1Var = this.f;
            if (z) {
                ej1Var.setAlpha(1.0f);
                this.f.setVisibility(4);
                this.n.setAlpha(1.0f);
                this.n.setVisibility(0);
                return;
            }
            ej1Var.setAlpha(1.0f);
            this.f.setVisibility(0);
            this.n.setAlpha(0.0f);
            this.n.setVisibility(4);
            return;
        }
        this.h = new AnimatorSet();
        if (z) {
            this.n.setVisibility(0);
            AnimatorSet animatorSet2 = this.h;
            ej1 ej1Var2 = this.f;
            Property property = View.ALPHA;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(ej1Var2, (Property<ej1, Float>) property, 0.0f), ObjectAnimator.ofFloat(this.n, (Property<fj1, Float>) property, 1.0f));
        } else {
            this.f.setVisibility(0);
            AnimatorSet animatorSet3 = this.h;
            ej1 ej1Var3 = this.f;
            Property property2 = View.ALPHA;
            animatorSet3.playTogether(ObjectAnimator.ofFloat(ej1Var3, (Property<ej1, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.n, (Property<fj1, Float>) property2, 0.0f));
        }
        this.h.setDuration(180L);
        this.h.addListener(new ai4((byte) 6, this, z));
        this.h.start();
    }

    @Override // sr5
    public final ii8 getCloseIntoObject() {
        return null;
    }

    @Override // sr5
    public final String getInitialSearchString() {
        return this.c.getText().toString();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new xub(this.b, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.l7));
        arrayList.add(new xub(this.b, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.m7));
        arrayList.add(new xub(this.b, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.n7));
        arrayList.add(new xub(this.c, TLObject.FLAG_23, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.Oi));
        arrayList.add(new xub(this.c, 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.Pi));
        arrayList.add(new xub(this.c, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.k6));
        arrayList.add(new xub(this.c, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.l6));
        arrayList.add(new xub(this.b, 4, new Class[]{vg5.class}, new String[]{"textView"}, (Drawable[]) null, (wub) null, xtb.Ri));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean hideKeyboardOnShow() {
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        this.O.h(i, i2, intent);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        nw3 nw3Var = this.c;
        if (nw3Var == null || !nw3Var.e) {
            return super.onBackPressed(z);
        }
        if (!z) {
            return false;
        }
        nw3Var.m(true);
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        sg5 sg5Var;
        es7.f(this.currentAccount).b(this, 2);
        es7.f(this.currentAccount).b(this, es7.R);
        es7.f(this.currentAccount).b(this, es7.S);
        tr5 tr5Var = new tr5(2, true, true);
        this.O = tr5Var;
        tr5Var.a = this;
        tr5Var.b = this;
        long[] longArray = getArguments().getLongArray("result");
        if (longArray != null) {
            this.L = new ArrayList(longArray.length);
            int i = 0;
            while (i < longArray.length) {
                i = u5f.c(i, 1, longArray[i], this.L);
            }
        }
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < this.L.size(); i2++) {
            Long l = (Long) this.L.get(i2);
            if (getMessagesController().X1(l) == null) {
                arrayList.add(l);
            }
        }
        if (arrayList.isEmpty()) {
            sg5Var = this;
        } else {
            CountDownLatch countDownLatch = new CountDownLatch(1);
            ArrayList arrayList2 = new ArrayList();
            sg5Var = this;
            pj7.a0(this.currentAccount).a.c(new z95(sg5Var, arrayList2, arrayList, countDownLatch, (byte) 4));
            try {
                countDownLatch.await();
            } catch (Exception e) {
                ve4.g(e, true);
            }
            if (arrayList.size() != arrayList2.size() || arrayList2.isEmpty()) {
                return false;
            }
            int size = arrayList2.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList2.get(i3);
                i3++;
                sg5Var.getMessagesController().h4((TLRPC.User) obj, true, false);
            }
        }
        sg5Var.X = sg5Var.getUserConfig().q0 * 60;
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        es7.f(this.currentAccount).n(this, 2);
        es7.f(this.currentAccount).n(this, es7.R);
        es7.f(this.currentAccount).n(this, es7.S);
        this.O.c();
        if (this.W != 0) {
            ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.W, true);
        }
        nw3 nw3Var = this.c;
        if (nw3Var != null) {
            nw3Var.q();
        }
        ol.z2(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        nw3 nw3Var = this.c;
        if (nw3Var != null) {
            nw3Var.u();
        }
        this.O.i();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        this.O.j(i, strArr, iArr);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        nw3 nw3Var = this.c;
        if (nw3Var != null) {
            nw3Var.v();
        }
        qg5 qg5Var = this.a;
        if (qg5Var != null) {
            qg5Var.f();
        }
        this.O.k();
        ol.W2(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            rs4 rs4Var = this.w;
            if (rs4Var != null) {
                rs4Var.updateColors();
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
        try {
            mc9 mc9Var = this.b;
            if (mc9Var != null) {
                mc9Var.E1();
                if (this.b.getFastScroll() != null) {
                    this.b.getFastScroll().invalidate();
                }
            }
            nw3 nw3Var = this.c;
            if (nw3Var == null || nw3Var.getEditText() == null) {
                return;
            }
            this.c.getEditText().setCursorColor(getThemedColor(xtb.G6));
            this.c.getEditText().v(getThemedColor(xtb.k6), getThemedColor(xtb.l6), getThemedColor(xtb.p7));
        } catch (Exception e2) {
            ve4.g(e2, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z) {
            nw3 nw3Var = this.c;
            gw3 gw3Var = nw3Var.a;
            gw3Var.requestFocus();
            mw3 mw3Var = nw3Var.Q;
            if (mw3Var != null) {
                ((w22) ((sfd) mw3Var).a).v(gw3Var);
            } else {
                ol.F3(gw3Var);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void restoreSelfArgs(Bundle bundle) {
        tr5 tr5Var = this.O;
        if (tr5Var != null) {
            tr5Var.f = bundle.getString("path");
        }
        String string = bundle.getString("nameTextView");
        if (string != null) {
            nw3 nw3Var = this.c;
            if (nw3Var != null) {
                nw3Var.setText(string);
            } else {
                this.P = string;
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void saveSelfArgs(Bundle bundle) {
        String str;
        tr5 tr5Var = this.O;
        if (tr5Var != null && (str = tr5Var.f) != null) {
            bundle.putString("path", str);
        }
        nw3 nw3Var = this.c;
        if (nw3Var != null) {
            String obj = nw3Var.getText().toString();
            if (obj.length() != 0) {
                bundle.putString("nameTextView", obj);
            }
        }
    }

    @Override // sr5
    public final boolean x() {
        return false;
    }

    @Override // sr5
    public final void U() {
    }
}
