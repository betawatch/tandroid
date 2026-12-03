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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class rg5 extends e implements zr7, rr5 {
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
    public sr5 O;
    public String P;
    public final int Q;
    public final boolean R;
    public k79 S;
    public final boolean T;
    public String U;
    public final Location V;
    public int W;
    public int X;
    public lg4 Y;
    public qg5 Z;
    public pg5 a;
    public lc9 b;
    public nw3 c;
    public jc0 d;
    public y81 e;
    public ej1 f;
    public AnimatorSet h;
    public fj1 n;
    public final oc0 r;
    public FrameLayout s;
    public qs4 w;
    public m8 x;
    public Drawable y;

    public rg5(Bundle bundle) {
        super(bundle);
        this.Q = bundle.getInt("chatType", 0);
        this.r = new oc0((rtb) null);
        this.U = bundle.getString("address");
        this.V = (Location) bundle.getParcelable("location");
        this.T = bundle.getBoolean("forImport", false);
        this.P = bundle.getString("title", null);
        this.R = bundle.getBoolean("canToggleTopics", true);
    }

    @Override // rr5
    public final void J(float f) {
        fj1 fj1Var = this.n;
        if (fj1Var == null) {
            return;
        }
        fj1Var.setProgress(f);
    }

    @Override // rr5
    public final void P(boolean z, boolean z2) {
        fj1 fj1Var = this.n;
        if (fj1Var == null) {
            return;
        }
        fj1Var.setProgress(0.0f);
    }

    @Override // rr5
    public final void V(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        ol.d3(new zi1((e) this, inputFile, inputFile2, videoSize, str, d, photoSize2, photoSize, (byte) 4));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(wtb.H6));
        hashSet.add(Integer.valueOf(wtb.G6));
        hashSet.add(Integer.valueOf(wtb.U7));
        hashSet.add(Integer.valueOf(wtb.T7));
        hashSet.add(Integer.valueOf(wtb.S7));
        hashSet.add(Integer.valueOf(wtb.R7));
        hashSet.add(Integer.valueOf(wtb.Q7));
        hashSet.add(Integer.valueOf(wtb.P7));
        hashSet.add(Integer.valueOf(wtb.O7));
        hashSet.add(Integer.valueOf(wtb.J7));
        hashSet.add(Integer.valueOf(wtb.y6));
        hashSet.add(Integer.valueOf(wtb.n6));
        hashSet.add(Integer.valueOf(wtb.L6));
        hashSet.add(Integer.valueOf(wtb.b7));
        hashSet.add(Integer.valueOf(wtb.d7));
        hashSet.add(Integer.valueOf(wtb.i6));
        hashSet.add(Integer.valueOf(wtb.t8));
        hashSet.add(Integer.valueOf(wtb.A8));
        hashSet.add(Integer.valueOf(wtb.v8));
        hashSet.add(Integer.valueOf(wtb.s8));
        hashSet.add(Integer.valueOf(wtb.d6));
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
        this.actionBar.setTitle(of6.M0(2131748016, null));
        a aVar = this.actionBar;
        int i = wtb.a7;
        uub.h(i, getResourceProvider(), aVar);
        final byte b2 = 0;
        this.actionBar.setCastShadows(false);
        this.actionBar.setActionBarMenuOnItemClick(new ep2(this, (byte) 24));
        byte b3 = 3;
        gz0 gz0Var = new gz0(this, context, b3);
        uub.h(i, getResourceProvider(), gz0Var);
        this.fragmentView = gz0Var;
        gz0Var.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        byte b4 = 10;
        this.fragmentView.setOnTouchListener(new d12((byte) 10));
        this.y = context.getResources().getDrawable(R.drawable.greydivider_top).mutate();
        kub kubVar = new kub((byte) 8, context, this);
        kubVar.setOrientation(1);
        gz0Var.addView(kubVar, sye.c(-1.0f, -1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.s = frameLayout;
        int M = ol.M(16.0f);
        int i2 = wtb.d6;
        InsetDrawable d0 = wtb.d0(M, getThemedColor(i2));
        qub M2 = uub.M(i2);
        rtb resourceProvider = getResourceProvider();
        frameLayout.setBackground(d0);
        uub.j(frameLayout, d0, M2, null, resourceProvider);
        kubVar.addView(this.s, sye.k(9.0f, 0.0f, 9.0f, 0.0f, -1, -2));
        jc0 jc0Var = new jc0((byte) 5, context, this);
        this.d = jc0Var;
        int i3 = this.Q;
        jc0Var.setRoundRadius(ol.M(i3 == 5 ? 16.0f : 32.0f));
        oc0 oc0Var = this.r;
        oc0Var.j(5L, null, null, null);
        this.d.setImageDrawable(oc0Var);
        this.d.setContentDescription(of6.M0(2131752080, null));
        FrameLayout frameLayout2 = this.s;
        jc0 jc0Var2 = this.d;
        boolean z = of6.a0;
        frameLayout2.addView(jc0Var2, sye.d(64, 64.0f, (z ? 5 : 3) | 48, z ? 0.0f : 16.0f, 16.0f, z ? 16.0f : 0.0f, 16.0f));
        Paint paint = new Paint(1);
        paint.setColor(1426063360);
        y81 y81Var = new y81(this, context, paint, b4);
        this.e = y81Var;
        FrameLayout frameLayout3 = this.s;
        boolean z2 = of6.a0;
        frameLayout3.addView(y81Var, sye.d(64, 64.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : 16.0f, 16.0f, z2 ? 16.0f : 0.0f, 16.0f));
        this.e.setOnClickListener(new View.OnClickListener(this) { // from class: mg5
            public final /* synthetic */ rg5 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (b2) {
                    case 0:
                        rg5 rg5Var = this.b;
                        rg5Var.O.n(rg5Var.E != null, new qc5(rg5Var, (byte) 7), new o1(rg5Var, (byte) 24), 0);
                        rg5Var.S.I(0);
                        rg5Var.S.L(43);
                        rg5Var.f.d();
                        break;
                    default:
                        rg5 rg5Var2 = this.b;
                        if (!rg5Var2.N) {
                            if (rg5Var2.c.a.length() != 0) {
                                rg5Var2.N = true;
                                ol.u1(rg5Var2.c);
                                rg5Var2.c.setEnabled(false);
                                if (!rg5Var2.O.g()) {
                                    qs4 qs4Var = rg5Var2.w;
                                    if (qs4Var != null) {
                                        qs4Var.f(true, true);
                                    }
                                    rg5Var2.W = rg5Var2.getMessagesController().S(rg5Var2.c.getText().toString(), rg5Var2.L, null, rg5Var2.Q, rg5Var2.T, rg5Var2.V, rg5Var2.U, rg5Var2.X, rg5Var2);
                                    break;
                                } else {
                                    rg5Var2.M = true;
                                    break;
                                }
                            } else {
                                Vibrator vibrator = (Vibrator) rg5Var2.getParentActivity().getSystemService("vibrator");
                                if (vibrator != null) {
                                    vibrator.vibrate(200L);
                                }
                                ol.A3(rg5Var2.c);
                                break;
                            }
                        }
                        break;
                }
            }
        });
        this.S = new k79(R.raw.camera, ol.M(60.0f), ol.M(60.0f), false, null);
        ej1 ej1Var = new ej1(b3, context, this);
        this.f = ej1Var;
        ej1Var.setScaleType(ImageView.ScaleType.CENTER);
        this.f.setAnimation(this.S);
        this.f.setEnabled(false);
        this.f.setClickable(false);
        this.f.setPadding(ol.M(0.0f), 0, 0, ol.M(1.0f));
        FrameLayout frameLayout4 = this.s;
        ej1 ej1Var2 = this.f;
        boolean z3 = of6.a0;
        frameLayout4.addView(ej1Var2, sye.d(64, 64.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : 15.0f, 16.0f, z3 ? 15.0f : 0.0f, 16.0f));
        fj1 fj1Var = new fj1(this, context, b);
        this.n = fj1Var;
        fj1Var.setSize(ol.M(30.0f));
        this.n.setProgressColor(-1);
        this.n.setNoProgress(false);
        FrameLayout frameLayout5 = this.s;
        fj1 fj1Var2 = this.n;
        boolean z4 = of6.a0;
        frameLayout5.addView(fj1Var2, sye.d(64, 64.0f, (z4 ? 5 : 3) | 48, z4 ? 0.0f : 16.0f, 16.0f, z4 ? 16.0f : 0.0f, 16.0f));
        e0(false, false);
        nw3 nw3Var2 = new nw3(context, gz0Var, this, 0, false, null);
        this.c = nw3Var2;
        nw3Var2.setHint(of6.M0((i3 == 0 || i3 == 4 || i3 == 5) ? 2131751079 : 2131751078, null));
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
                ue4.g(e, true);
            }
            if (size == 2) {
                str2 = of6.a0("GroupCreateMembersTwo", null, 2131749196, f.first_name, c0(0));
            } else if (size == 3) {
                str2 = of6.a0("GroupCreateMembersThree", null, 2131749197, f.first_name, c0(0), c0(1));
            } else if (size != 4) {
                if (size == 5) {
                    str2 = of6.a0("GroupCreateMembersFive", null, 2131749199, f.first_name, c0(0), c0(1), c0(2), c0(3));
                }
                if (!TextUtils.isEmpty(str2)) {
                    this.c.setText(str2);
                    nw3 nw3Var4 = this.c;
                    nw3Var4.A(0, nw3Var4.getText().length());
                }
            } else {
                str2 = of6.a0("GroupCreateMembersFour", null, 2131749198, f.first_name, c0(0), c0(1), c0(2));
            }
            if (!TextUtils.isEmpty(str2)) {
            }
        }
        this.c.setFilters(new InputFilter[]{new InputFilter.LengthFilter(100)});
        FrameLayout frameLayout6 = this.s;
        nw3 nw3Var5 = this.c;
        boolean z5 = of6.a0;
        frameLayout6.addView(nw3Var5, sye.d(-1, -2.0f, 16, z5 ? 5.0f : 96.0f, 0.0f, z5 ? 96.0f : 5.0f, 0.0f));
        lc9 lc9Var = new lc9(context, null);
        this.b = lc9Var;
        lc9Var.y1();
        this.Y = new lg4(1, this.b);
        lc9 lc9Var2 = this.b;
        pg5 pg5Var = new pg5(this, context);
        this.a = pg5Var;
        lc9Var2.setAdapter(pg5Var);
        this.b.setLayoutManager(this.Y);
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setVerticalScrollbarPosition(of6.a0 ? 1 : 2);
        kubVar.addView(this.b, sye.o(-1, -1));
        this.b.setOnScrollListener(new gq2(this, (byte) 19));
        this.b.setOnItemClickListener(new ng5(this));
        qs4 qs4Var = new qs4(this.resourceProvider, context, false);
        this.w = qs4Var;
        xs9.b(qs4Var);
        gz0Var.addView(this.w, qs4.b());
        this.w.setOnClickListener(new View.OnClickListener(this) { // from class: mg5
            public final /* synthetic */ rg5 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (b) {
                    case 0:
                        rg5 rg5Var = this.b;
                        rg5Var.O.n(rg5Var.E != null, new qc5(rg5Var, (byte) 7), new o1(rg5Var, (byte) 24), 0);
                        rg5Var.S.I(0);
                        rg5Var.S.L(43);
                        rg5Var.f.d();
                        break;
                    default:
                        rg5 rg5Var2 = this.b;
                        if (!rg5Var2.N) {
                            if (rg5Var2.c.a.length() != 0) {
                                rg5Var2.N = true;
                                ol.u1(rg5Var2.c);
                                rg5Var2.c.setEnabled(false);
                                if (!rg5Var2.O.g()) {
                                    qs4 qs4Var2 = rg5Var2.w;
                                    if (qs4Var2 != null) {
                                        qs4Var2.f(true, true);
                                    }
                                    rg5Var2.W = rg5Var2.getMessagesController().S(rg5Var2.c.getText().toString(), rg5Var2.L, null, rg5Var2.Q, rg5Var2.T, rg5Var2.V, rg5Var2.U, rg5Var2.X, rg5Var2);
                                    break;
                                } else {
                                    rg5Var2.M = true;
                                    break;
                                }
                            } else {
                                Vibrator vibrator = (Vibrator) rg5Var2.getParentActivity().getSystemService("vibrator");
                                if (vibrator != null) {
                                    vibrator.vibrate(200L);
                                }
                                ol.A3(rg5Var2.c);
                                break;
                            }
                        }
                        break;
                }
            }
        });
        this.w.setContentDescription(of6.M0(2131751311, null));
        this.w.c.setImageResource(R.drawable.checkbig);
        return this.fragmentView;
    }

    @Override // rr5
    public final boolean d() {
        return true;
    }

    public final /* synthetic */ void d0(ArrayList arrayList, ArrayList arrayList2, CountDownLatch countDownLatch) {
        arrayList.addAll(oj7.a0(this.currentAccount).k0(arrayList2));
        countDownLatch.countDown();
    }

    @Override // zr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == 2) {
            if (this.b != null) {
                int intValue = ((Integer) objArr[0]).intValue();
                int i3 = yg7.s5;
                if ((intValue & 2) == 0 && (intValue & 1) == 0 && (intValue & 4) == 0) {
                    return;
                }
                int childCount = this.b.getChildCount();
                for (int i4 = 0; i4 < childCount; i4++) {
                    View childAt = this.b.getChildAt(i4);
                    if (childAt instanceof ug5) {
                        ((ug5) childAt).f(intValue);
                    }
                }
                return;
            }
            return;
        }
        if (i == ds7.S) {
            this.W = 0;
            this.N = false;
            qs4 qs4Var = this.w;
            if (qs4Var != null) {
                qs4Var.f(false, true);
            }
            nw3 nw3Var = this.c;
            if (nw3Var != null) {
                nw3Var.setEnabled(true);
                return;
            }
            return;
        }
        if (i == ds7.R) {
            this.W = 0;
            long longValue = ((Long) objArr[0]).longValue();
            qg5 qg5Var = this.Z;
            if (qg5Var != null) {
                qg5Var.a(this, longValue);
            } else {
                ds7.f(this.currentAccount).k(ds7.s, new Object[0]);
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
        this.h.addListener(new zh4((byte) 6, this, z));
        this.h.start();
    }

    @Override // rr5
    public final hi8 getCloseIntoObject() {
        return null;
    }

    @Override // rr5
    public final String getInitialSearchString() {
        return this.c.getText().toString();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new wub(this.b, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.l7));
        arrayList.add(new wub(this.b, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.m7));
        arrayList.add(new wub(this.b, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.n7));
        arrayList.add(new wub(this.c, TLObject.FLAG_23, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.Oi));
        arrayList.add(new wub(this.c, 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.Pi));
        arrayList.add(new wub(this.c, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.k6));
        arrayList.add(new wub(this.c, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.l6));
        arrayList.add(new wub(this.b, 4, new Class[]{ug5.class}, new String[]{"textView"}, (Drawable[]) null, (vub) null, wtb.Ri));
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
        rg5 rg5Var;
        ds7.f(this.currentAccount).b(this, 2);
        ds7.f(this.currentAccount).b(this, ds7.R);
        ds7.f(this.currentAccount).b(this, ds7.S);
        sr5 sr5Var = new sr5(2, true, true);
        this.O = sr5Var;
        sr5Var.a = this;
        sr5Var.b = this;
        long[] longArray = getArguments().getLongArray("result");
        if (longArray != null) {
            this.L = new ArrayList(longArray.length);
            int i = 0;
            while (i < longArray.length) {
                i = t5f.c(i, 1, longArray[i], this.L);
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
            rg5Var = this;
        } else {
            CountDownLatch countDownLatch = new CountDownLatch(1);
            ArrayList arrayList2 = new ArrayList();
            rg5Var = this;
            oj7.a0(this.currentAccount).a.c(new y95(rg5Var, arrayList2, arrayList, countDownLatch, (byte) 4));
            try {
                countDownLatch.await();
            } catch (Exception e) {
                ue4.g(e, true);
            }
            if (arrayList.size() != arrayList2.size() || arrayList2.isEmpty()) {
                return false;
            }
            int size = arrayList2.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList2.get(i3);
                i3++;
                rg5Var.getMessagesController().h4((TLRPC.User) obj, true, false);
            }
        }
        rg5Var.X = rg5Var.getUserConfig().q0 * 60;
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ds7.f(this.currentAccount).n(this, 2);
        ds7.f(this.currentAccount).n(this, ds7.R);
        ds7.f(this.currentAccount).n(this, ds7.S);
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
        pg5 pg5Var = this.a;
        if (pg5Var != null) {
            pg5Var.f();
        }
        this.O.k();
        ol.W2(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            qs4 qs4Var = this.w;
            if (qs4Var != null) {
                qs4Var.updateColors();
            }
        } catch (Exception e) {
            ue4.g(e, true);
        }
        try {
            lc9 lc9Var = this.b;
            if (lc9Var != null) {
                lc9Var.E1();
                if (this.b.getFastScroll() != null) {
                    this.b.getFastScroll().invalidate();
                }
            }
            nw3 nw3Var = this.c;
            if (nw3Var == null || nw3Var.getEditText() == null) {
                return;
            }
            this.c.getEditText().setCursorColor(getThemedColor(wtb.G6));
            this.c.getEditText().v(getThemedColor(wtb.k6), getThemedColor(wtb.l6), getThemedColor(wtb.p7));
        } catch (Exception e2) {
            ue4.g(e2, true);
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
                ((w22) ((rfd) mw3Var).a).v(gw3Var);
            } else {
                ol.F3(gw3Var);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void restoreSelfArgs(Bundle bundle) {
        sr5 sr5Var = this.O;
        if (sr5Var != null) {
            sr5Var.f = bundle.getString("path");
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
        sr5 sr5Var = this.O;
        if (sr5Var != null && (str = sr5Var.f) != null) {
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

    @Override // rr5
    public final boolean x() {
        return false;
    }

    @Override // rr5
    public final void U() {
    }
}
