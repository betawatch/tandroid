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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class gh5 extends e implements ut7, hs5 {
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
    public is5 O;
    public String P;
    public final int Q;
    public final boolean R;
    public d99 S;
    public final boolean T;
    public String U;
    public final Location V;
    public int W;
    public int X;
    public ah4 Y;
    public fh5 Z;
    public eh5 a;
    public ce9 b;
    public tw3 c;
    public pc0 d;
    public e91 e;
    public kj1 f;
    public AnimatorSet h;
    public lj1 n;
    public final uc0 r;
    public FrameLayout s;
    public ct4 w;
    public o8 x;
    public Drawable y;

    public gh5(Bundle bundle) {
        super(bundle);
        this.Q = bundle.getInt("chatType", 0);
        this.r = new uc0((nvb) null);
        this.U = bundle.getString("address");
        this.V = (Location) bundle.getParcelable("location");
        this.T = bundle.getBoolean("forImport", false);
        this.P = bundle.getString("title", null);
        this.R = bundle.getBoolean("canToggleTopics", true);
    }

    @Override // hs5
    public final void I(float f) {
        lj1 lj1Var = this.n;
        if (lj1Var == null) {
            return;
        }
        lj1Var.setProgress(f);
    }

    @Override // hs5
    public final void P(boolean z, boolean z2) {
        lj1 lj1Var = this.n;
        if (lj1Var == null) {
            return;
        }
        lj1Var.setProgress(0.0f);
    }

    @Override // hs5
    public final void V(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        ul.e3(new fj1((e) this, inputFile, inputFile2, videoSize, str, d, photoSize2, photoSize, (byte) 4));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(svb.H6));
        hashSet.add(Integer.valueOf(svb.G6));
        hashSet.add(Integer.valueOf(svb.U7));
        hashSet.add(Integer.valueOf(svb.T7));
        hashSet.add(Integer.valueOf(svb.S7));
        hashSet.add(Integer.valueOf(svb.R7));
        hashSet.add(Integer.valueOf(svb.Q7));
        hashSet.add(Integer.valueOf(svb.P7));
        hashSet.add(Integer.valueOf(svb.O7));
        hashSet.add(Integer.valueOf(svb.J7));
        hashSet.add(Integer.valueOf(svb.y6));
        hashSet.add(Integer.valueOf(svb.n6));
        hashSet.add(Integer.valueOf(svb.L6));
        hashSet.add(Integer.valueOf(svb.b7));
        hashSet.add(Integer.valueOf(svb.d7));
        hashSet.add(Integer.valueOf(svb.i6));
        hashSet.add(Integer.valueOf(svb.t8));
        hashSet.add(Integer.valueOf(svb.A8));
        hashSet.add(Integer.valueOf(svb.v8));
        hashSet.add(Integer.valueOf(svb.s8));
        hashSet.add(Integer.valueOf(svb.d6));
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
        tw3 tw3Var = this.c;
        if (tw3Var != null) {
            tw3Var.q();
        }
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        final byte b = 1;
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setTitle(fg6.M0(2131748017, null));
        a aVar = this.actionBar;
        int i = svb.a7;
        qwb.h(i, getResourceProvider(), aVar);
        final byte b2 = 0;
        this.actionBar.setCastShadows(false);
        this.actionBar.setActionBarMenuOnItemClick(new jp2(this, (byte) 24));
        byte b3 = 3;
        mz0 mz0Var = new mz0(this, context, b3);
        qwb.h(i, getResourceProvider(), mz0Var);
        this.fragmentView = mz0Var;
        mz0Var.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        byte b4 = 10;
        this.fragmentView.setOnTouchListener(new i12((byte) 10));
        this.y = context.getResources().getDrawable(R.drawable.greydivider_top).mutate();
        gwb gwbVar = new gwb((byte) 8, context, this);
        gwbVar.setOrientation(1);
        mz0Var.addView(gwbVar, n0f.c(-1.0f, -1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.s = frameLayout;
        int M = ul.M(16.0f);
        int i2 = svb.d6;
        InsetDrawable d0 = svb.d0(M, getThemedColor(i2));
        mwb M2 = qwb.M(i2);
        nvb resourceProvider = getResourceProvider();
        frameLayout.setBackground(d0);
        qwb.j(frameLayout, d0, M2, null, resourceProvider);
        gwbVar.addView(this.s, n0f.k(9.0f, 0.0f, 9.0f, 0.0f, -1, -2));
        pc0 pc0Var = new pc0((byte) 5, context, this);
        this.d = pc0Var;
        int i3 = this.Q;
        pc0Var.setRoundRadius(ul.M(i3 == 5 ? 16.0f : 32.0f));
        uc0 uc0Var = this.r;
        uc0Var.j(5L, null, null, null);
        this.d.setImageDrawable(uc0Var);
        this.d.setContentDescription(fg6.M0(2131752081, null));
        FrameLayout frameLayout2 = this.s;
        pc0 pc0Var2 = this.d;
        boolean z = fg6.a0;
        frameLayout2.addView(pc0Var2, n0f.d(64, 64.0f, (z ? 5 : 3) | 48, z ? 0.0f : 16.0f, 16.0f, z ? 16.0f : 0.0f, 16.0f));
        Paint paint = new Paint(1);
        paint.setColor(1426063360);
        e91 e91Var = new e91(this, context, paint, b4);
        this.e = e91Var;
        FrameLayout frameLayout3 = this.s;
        boolean z2 = fg6.a0;
        frameLayout3.addView(e91Var, n0f.d(64, 64.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : 16.0f, 16.0f, z2 ? 16.0f : 0.0f, 16.0f));
        this.e.setOnClickListener(new View.OnClickListener(this) { // from class: bh5
            public final /* synthetic */ gh5 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (b2) {
                    case 0:
                        gh5 gh5Var = this.b;
                        gh5Var.O.n(gh5Var.E != null, new dd5(gh5Var, (byte) 8), new o1(gh5Var, (byte) 24), 0);
                        gh5Var.S.I(0);
                        gh5Var.S.L(43);
                        gh5Var.f.d();
                        break;
                    default:
                        gh5 gh5Var2 = this.b;
                        if (!gh5Var2.N) {
                            if (gh5Var2.c.a.length() != 0) {
                                gh5Var2.N = true;
                                ul.v1(gh5Var2.c);
                                gh5Var2.c.setEnabled(false);
                                if (!gh5Var2.O.g()) {
                                    ct4 ct4Var = gh5Var2.w;
                                    if (ct4Var != null) {
                                        ct4Var.f(true, true);
                                    }
                                    gh5Var2.W = gh5Var2.getMessagesController().S(gh5Var2.c.getText().toString(), gh5Var2.L, null, gh5Var2.Q, gh5Var2.T, gh5Var2.V, gh5Var2.U, gh5Var2.X, gh5Var2);
                                    break;
                                } else {
                                    gh5Var2.M = true;
                                    break;
                                }
                            } else {
                                Vibrator vibrator = (Vibrator) gh5Var2.getParentActivity().getSystemService("vibrator");
                                if (vibrator != null) {
                                    vibrator.vibrate(200L);
                                }
                                ul.B3(gh5Var2.c);
                                break;
                            }
                        }
                        break;
                }
            }
        });
        this.S = new d99(R.raw.camera, ul.M(60.0f), ul.M(60.0f), false, null);
        kj1 kj1Var = new kj1(b3, context, this);
        this.f = kj1Var;
        kj1Var.setScaleType(ImageView.ScaleType.CENTER);
        this.f.setAnimation(this.S);
        this.f.setEnabled(false);
        this.f.setClickable(false);
        this.f.setPadding(ul.M(0.0f), 0, 0, ul.M(1.0f));
        FrameLayout frameLayout4 = this.s;
        kj1 kj1Var2 = this.f;
        boolean z3 = fg6.a0;
        frameLayout4.addView(kj1Var2, n0f.d(64, 64.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : 15.0f, 16.0f, z3 ? 15.0f : 0.0f, 16.0f));
        lj1 lj1Var = new lj1(this, context, b);
        this.n = lj1Var;
        lj1Var.setSize(ul.M(30.0f));
        this.n.setProgressColor(-1);
        this.n.setNoProgress(false);
        FrameLayout frameLayout5 = this.s;
        lj1 lj1Var2 = this.n;
        boolean z4 = fg6.a0;
        frameLayout5.addView(lj1Var2, n0f.d(64, 64.0f, (z4 ? 5 : 3) | 48, z4 ? 0.0f : 16.0f, 16.0f, z4 ? 16.0f : 0.0f, 16.0f));
        e0(false, false);
        tw3 tw3Var2 = new tw3(context, mz0Var, this, 0, false, null);
        this.c = tw3Var2;
        tw3Var2.setHint(fg6.M0((i3 == 0 || i3 == 4 || i3 == 5) ? 2131751080 : 2131751079, null));
        String str = this.P;
        if (str != null) {
            this.c.setText(str);
            tw3 tw3Var3 = this.c;
            tw3Var3.setSelection(tw3Var3.getText().length());
            this.P = null;
        }
        TLRPC.User f = getUserConfig().f();
        int size = this.L.size() + 1;
        if (size >= 2 && size <= 5 && TextUtils.isEmpty(this.c.getText())) {
            String str2 = "";
            try {
            } catch (Exception e) {
                if4.g(e, true);
            }
            if (size == 2) {
                str2 = fg6.a0("GroupCreateMembersTwo", null, 2131749197, f.first_name, c0(0));
            } else if (size == 3) {
                str2 = fg6.a0("GroupCreateMembersThree", null, 2131749198, f.first_name, c0(0), c0(1));
            } else if (size != 4) {
                if (size == 5) {
                    str2 = fg6.a0("GroupCreateMembersFive", null, 2131749200, f.first_name, c0(0), c0(1), c0(2), c0(3));
                }
                if (!TextUtils.isEmpty(str2)) {
                    this.c.setText(str2);
                    tw3 tw3Var4 = this.c;
                    tw3Var4.A(0, tw3Var4.getText().length());
                }
            } else {
                str2 = fg6.a0("GroupCreateMembersFour", null, 2131749199, f.first_name, c0(0), c0(1), c0(2));
            }
            if (!TextUtils.isEmpty(str2)) {
            }
        }
        this.c.setFilters(new InputFilter[]{new InputFilter.LengthFilter(100)});
        FrameLayout frameLayout6 = this.s;
        tw3 tw3Var5 = this.c;
        boolean z5 = fg6.a0;
        frameLayout6.addView(tw3Var5, n0f.d(-1, -2.0f, 16, z5 ? 5.0f : 96.0f, 0.0f, z5 ? 96.0f : 5.0f, 0.0f));
        ce9 ce9Var = new ce9(context, null);
        this.b = ce9Var;
        ce9Var.y1();
        this.Y = new ah4(1, this.b);
        ce9 ce9Var2 = this.b;
        eh5 eh5Var = new eh5(this, context);
        this.a = eh5Var;
        ce9Var2.setAdapter(eh5Var);
        this.b.setLayoutManager(this.Y);
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setVerticalScrollbarPosition(fg6.a0 ? 1 : 2);
        gwbVar.addView(this.b, n0f.o(-1, -1));
        this.b.setOnScrollListener(new lq2(this, (byte) 19));
        this.b.setOnItemClickListener(new ch5(this));
        ct4 ct4Var = new ct4(this.resourceProvider, context, false);
        this.w = ct4Var;
        ou9.e(ct4Var);
        mz0Var.addView(this.w, ct4.b());
        this.w.setOnClickListener(new View.OnClickListener(this) { // from class: bh5
            public final /* synthetic */ gh5 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (b) {
                    case 0:
                        gh5 gh5Var = this.b;
                        gh5Var.O.n(gh5Var.E != null, new dd5(gh5Var, (byte) 8), new o1(gh5Var, (byte) 24), 0);
                        gh5Var.S.I(0);
                        gh5Var.S.L(43);
                        gh5Var.f.d();
                        break;
                    default:
                        gh5 gh5Var2 = this.b;
                        if (!gh5Var2.N) {
                            if (gh5Var2.c.a.length() != 0) {
                                gh5Var2.N = true;
                                ul.v1(gh5Var2.c);
                                gh5Var2.c.setEnabled(false);
                                if (!gh5Var2.O.g()) {
                                    ct4 ct4Var2 = gh5Var2.w;
                                    if (ct4Var2 != null) {
                                        ct4Var2.f(true, true);
                                    }
                                    gh5Var2.W = gh5Var2.getMessagesController().S(gh5Var2.c.getText().toString(), gh5Var2.L, null, gh5Var2.Q, gh5Var2.T, gh5Var2.V, gh5Var2.U, gh5Var2.X, gh5Var2);
                                    break;
                                } else {
                                    gh5Var2.M = true;
                                    break;
                                }
                            } else {
                                Vibrator vibrator = (Vibrator) gh5Var2.getParentActivity().getSystemService("vibrator");
                                if (vibrator != null) {
                                    vibrator.vibrate(200L);
                                }
                                ul.B3(gh5Var2.c);
                                break;
                            }
                        }
                        break;
                }
            }
        });
        this.w.setContentDescription(fg6.M0(2131751312, null));
        this.w.c.setImageResource(R.drawable.checkbig);
        return this.fragmentView;
    }

    public final /* synthetic */ void d0(ArrayList arrayList, ArrayList arrayList2, CountDownLatch countDownLatch) {
        arrayList.addAll(gk7.a0(this.currentAccount).k0(arrayList2));
        countDownLatch.countDown();
    }

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == 2) {
            if (this.b != null) {
                int intValue = ((Integer) objArr[0]).intValue();
                int i3 = qh7.w5;
                if ((intValue & 2) == 0 && (intValue & 1) == 0 && (intValue & 4) == 0) {
                    return;
                }
                int childCount = this.b.getChildCount();
                for (int i4 = 0; i4 < childCount; i4++) {
                    View childAt = this.b.getChildAt(i4);
                    if (childAt instanceof jh5) {
                        ((jh5) childAt).f(intValue);
                    }
                }
                return;
            }
            return;
        }
        if (i == yt7.U) {
            this.W = 0;
            this.N = false;
            ct4 ct4Var = this.w;
            if (ct4Var != null) {
                ct4Var.f(false, true);
            }
            tw3 tw3Var = this.c;
            if (tw3Var != null) {
                tw3Var.setEnabled(true);
                return;
            }
            return;
        }
        if (i == yt7.T) {
            this.W = 0;
            long longValue = ((Long) objArr[0]).longValue();
            fh5 fh5Var = this.Z;
            if (fh5Var != null) {
                fh5Var.a(this, longValue);
            } else {
                yt7.f(this.currentAccount).k(yt7.s, new Object[0]);
                Bundle bundle = new Bundle();
                bundle.putLong("chat_id", longValue);
                bundle.putBoolean("just_created_chat", true);
                presentFragment(new gw1(bundle), true);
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

    @Override // hs5
    public final boolean e() {
        return true;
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
            kj1 kj1Var = this.f;
            if (z) {
                kj1Var.setAlpha(1.0f);
                this.f.setVisibility(4);
                this.n.setAlpha(1.0f);
                this.n.setVisibility(0);
                return;
            }
            kj1Var.setAlpha(1.0f);
            this.f.setVisibility(0);
            this.n.setAlpha(0.0f);
            this.n.setVisibility(4);
            return;
        }
        this.h = new AnimatorSet();
        if (z) {
            this.n.setVisibility(0);
            AnimatorSet animatorSet2 = this.h;
            kj1 kj1Var2 = this.f;
            Property property = View.ALPHA;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(kj1Var2, (Property<kj1, Float>) property, 0.0f), ObjectAnimator.ofFloat(this.n, (Property<lj1, Float>) property, 1.0f));
        } else {
            this.f.setVisibility(0);
            AnimatorSet animatorSet3 = this.h;
            kj1 kj1Var3 = this.f;
            Property property2 = View.ALPHA;
            animatorSet3.playTogether(ObjectAnimator.ofFloat(kj1Var3, (Property<kj1, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.n, (Property<lj1, Float>) property2, 0.0f));
        }
        this.h.setDuration(180L);
        this.h.addListener(new oi4((byte) 6, this, z));
        this.h.start();
    }

    @Override // hs5
    public final xj8 getCloseIntoObject() {
        return null;
    }

    @Override // hs5
    public final String getInitialSearchString() {
        return this.c.getText().toString();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new swb(this.b, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.l7));
        arrayList.add(new swb(this.b, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.m7));
        arrayList.add(new swb(this.b, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.n7));
        arrayList.add(new swb(this.c, TLObject.FLAG_23, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.Mi));
        arrayList.add(new swb(this.c, 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.Ni));
        arrayList.add(new swb(this.c, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.k6));
        arrayList.add(new swb(this.c, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.l6));
        arrayList.add(new swb(this.b, 4, new Class[]{jh5.class}, new String[]{"textView"}, (Drawable[]) null, (rwb) null, svb.Pi));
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
        tw3 tw3Var = this.c;
        if (tw3Var == null || !tw3Var.e) {
            return super.onBackPressed(z);
        }
        if (!z) {
            return false;
        }
        tw3Var.m(true);
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        gh5 gh5Var;
        yt7.f(this.currentAccount).b(this, 2);
        yt7.f(this.currentAccount).b(this, yt7.T);
        yt7.f(this.currentAccount).b(this, yt7.U);
        is5 is5Var = new is5(2, true, true);
        this.O = is5Var;
        is5Var.a = this;
        is5Var.b = this;
        long[] longArray = getArguments().getLongArray("result");
        if (longArray != null) {
            this.L = new ArrayList(longArray.length);
            int i = 0;
            while (i < longArray.length) {
                i = o7f.c(i, 1, longArray[i], this.L);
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
            gh5Var = this;
        } else {
            CountDownLatch countDownLatch = new CountDownLatch(1);
            ArrayList arrayList2 = new ArrayList();
            gh5Var = this;
            gk7.a0(this.currentAccount).a.b(new oa5(gh5Var, arrayList2, arrayList, countDownLatch, (byte) 4));
            try {
                countDownLatch.await();
            } catch (Exception e) {
                if4.g(e, true);
            }
            if (arrayList.size() != arrayList2.size() || arrayList2.isEmpty()) {
                return false;
            }
            int size = arrayList2.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList2.get(i3);
                i3++;
                gh5Var.getMessagesController().j4((TLRPC.User) obj, true, false);
            }
        }
        gh5Var.X = gh5Var.getUserConfig().q0 * 60;
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        yt7.f(this.currentAccount).n(this, 2);
        yt7.f(this.currentAccount).n(this, yt7.T);
        yt7.f(this.currentAccount).n(this, yt7.U);
        this.O.c();
        if (this.W != 0) {
            ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.W, true);
        }
        tw3 tw3Var = this.c;
        if (tw3Var != null) {
            tw3Var.q();
        }
        ul.A2(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        tw3 tw3Var = this.c;
        if (tw3Var != null) {
            tw3Var.u();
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
        tw3 tw3Var = this.c;
        if (tw3Var != null) {
            tw3Var.v();
        }
        eh5 eh5Var = this.a;
        if (eh5Var != null) {
            eh5Var.f();
        }
        this.O.k();
        ul.X2(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            ct4 ct4Var = this.w;
            if (ct4Var != null) {
                ct4Var.updateColors();
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
        try {
            ce9 ce9Var = this.b;
            if (ce9Var != null) {
                ce9Var.E1();
                if (this.b.getFastScroll() != null) {
                    this.b.getFastScroll().invalidate();
                }
            }
            tw3 tw3Var = this.c;
            if (tw3Var == null || tw3Var.getEditText() == null) {
                return;
            }
            this.c.getEditText().setCursorColor(getThemedColor(svb.G6));
            this.c.getEditText().v(getThemedColor(svb.k6), getThemedColor(svb.l6), getThemedColor(svb.p7));
        } catch (Exception e2) {
            if4.g(e2, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z) {
            tw3 tw3Var = this.c;
            mw3 mw3Var = tw3Var.a;
            mw3Var.requestFocus();
            sw3 sw3Var = tw3Var.Q;
            if (sw3Var != null) {
                ((b32) ((in6) sw3Var).a).w(mw3Var);
            } else {
                ul.G3(mw3Var);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void restoreSelfArgs(Bundle bundle) {
        is5 is5Var = this.O;
        if (is5Var != null) {
            is5Var.f = bundle.getString("path");
        }
        String string = bundle.getString("nameTextView");
        if (string != null) {
            tw3 tw3Var = this.c;
            if (tw3Var != null) {
                tw3Var.setText(string);
            } else {
                this.P = string;
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void saveSelfArgs(Bundle bundle) {
        String str;
        is5 is5Var = this.O;
        if (is5Var != null && (str = is5Var.f) != null) {
            bundle.putString("path", str);
        }
        tw3 tw3Var = this.c;
        if (tw3Var != null) {
            String obj = tw3Var.getText().toString();
            if (obj.length() != 0) {
                bundle.putString("nameTextView", obj);
            }
        }
    }

    @Override // hs5
    public final boolean y() {
        return false;
    }

    @Override // hs5
    public final void U() {
    }
}
