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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class ki5 extends e implements zu7, lt5 {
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
    public mt5 O;
    public String P;
    public final int Q;
    public final boolean R;
    public ia9 S;
    public final boolean T;
    public String U;
    public final Location V;
    public int W;
    public int X;
    public eh4 Y;
    public ji5 Z;
    public ii5 a;
    public hf9 b;
    public xw3 c;
    public uc0 d;
    public k91 e;
    public oj1 f;
    public AnimatorSet h;
    public pj1 n;
    public final zc0 r;
    public FrameLayout s;
    public it4 w;
    public o8 x;
    public Drawable y;

    public ki5(Bundle bundle) {
        super(bundle);
        this.Q = bundle.getInt("chatType", 0);
        this.r = new zc0((iwb) null);
        this.U = bundle.getString("address");
        this.V = (Location) bundle.getParcelable("location");
        this.T = bundle.getBoolean("forImport", false);
        this.P = bundle.getString("title", null);
        this.R = bundle.getBoolean("canToggleTopics", true);
    }

    @Override // lt5
    public final void J(float f) {
        pj1 pj1Var = this.n;
        if (pj1Var == null) {
            return;
        }
        pj1Var.setProgress(f);
    }

    @Override // lt5
    public final void P(boolean z, boolean z2) {
        pj1 pj1Var = this.n;
        if (pj1Var == null) {
            return;
        }
        pj1Var.setProgress(0.0f);
    }

    @Override // lt5
    public final void V(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        bm.f3(new jj1((e) this, inputFile, inputFile2, videoSize, str, d, photoSize2, photoSize, (byte) 4));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(nwb.H6));
        hashSet.add(Integer.valueOf(nwb.G6));
        hashSet.add(Integer.valueOf(nwb.U7));
        hashSet.add(Integer.valueOf(nwb.T7));
        hashSet.add(Integer.valueOf(nwb.S7));
        hashSet.add(Integer.valueOf(nwb.R7));
        hashSet.add(Integer.valueOf(nwb.Q7));
        hashSet.add(Integer.valueOf(nwb.P7));
        hashSet.add(Integer.valueOf(nwb.O7));
        hashSet.add(Integer.valueOf(nwb.J7));
        hashSet.add(Integer.valueOf(nwb.y6));
        hashSet.add(Integer.valueOf(nwb.n6));
        hashSet.add(Integer.valueOf(nwb.L6));
        hashSet.add(Integer.valueOf(nwb.b7));
        hashSet.add(Integer.valueOf(nwb.d7));
        hashSet.add(Integer.valueOf(nwb.i6));
        hashSet.add(Integer.valueOf(nwb.t8));
        hashSet.add(Integer.valueOf(nwb.A8));
        hashSet.add(Integer.valueOf(nwb.v8));
        hashSet.add(Integer.valueOf(nwb.s8));
        hashSet.add(Integer.valueOf(nwb.d6));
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
        xw3 xw3Var = this.c;
        if (xw3Var != null) {
            xw3Var.q();
        }
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        final byte b = 1;
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setTitle(kh6.M0(2131748008, null));
        a aVar = this.actionBar;
        int i = nwb.a7;
        lxb.h(i, getResourceProvider(), aVar);
        final byte b2 = 0;
        this.actionBar.setCastShadows(false);
        this.actionBar.setActionBarMenuOnItemClick(new op2(this, (byte) 24));
        byte b3 = 3;
        rz0 rz0Var = new rz0(this, context, b3);
        lxb.h(i, getResourceProvider(), rz0Var);
        this.fragmentView = rz0Var;
        rz0Var.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        byte b4 = 10;
        this.fragmentView.setOnTouchListener(new m12((byte) 10));
        this.y = context.getResources().getDrawable(R.drawable.greydivider_top).mutate();
        bxb bxbVar = new bxb((byte) 8, context, this);
        bxbVar.setOrientation(1);
        rz0Var.addView(bxbVar, k1f.c(-1.0f, -1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.s = frameLayout;
        int M = bm.M(16.0f);
        int i2 = nwb.d6;
        InsetDrawable d0 = nwb.d0(M, getThemedColor(i2));
        hxb M2 = lxb.M(i2);
        iwb resourceProvider = getResourceProvider();
        frameLayout.setBackground(d0);
        lxb.j(frameLayout, d0, M2, null, resourceProvider);
        bxbVar.addView(this.s, k1f.k(9.0f, 0.0f, 9.0f, 0.0f, -1, -2));
        uc0 uc0Var = new uc0((byte) 5, context, this);
        this.d = uc0Var;
        int i3 = this.Q;
        uc0Var.setRoundRadius(bm.M(i3 == 5 ? 16.0f : 32.0f));
        zc0 zc0Var = this.r;
        zc0Var.j(5L, null, null, null);
        this.d.setImageDrawable(zc0Var);
        this.d.setContentDescription(kh6.M0(2131752081, null));
        FrameLayout frameLayout2 = this.s;
        uc0 uc0Var2 = this.d;
        boolean z = kh6.a0;
        frameLayout2.addView(uc0Var2, k1f.d(64, 64.0f, (z ? 5 : 3) | 48, z ? 0.0f : 16.0f, 16.0f, z ? 16.0f : 0.0f, 16.0f));
        Paint paint = new Paint(1);
        paint.setColor(1426063360);
        k91 k91Var = new k91(this, context, paint, b4);
        this.e = k91Var;
        FrameLayout frameLayout3 = this.s;
        boolean z2 = kh6.a0;
        frameLayout3.addView(k91Var, k1f.d(64, 64.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : 16.0f, 16.0f, z2 ? 16.0f : 0.0f, 16.0f));
        this.e.setOnClickListener(new View.OnClickListener(this) { // from class: fi5
            public final /* synthetic */ ki5 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (b2) {
                    case 0:
                        ki5 ki5Var = this.b;
                        ki5Var.O.n(ki5Var.E != null, new k75(ki5Var, (byte) 12), new o1(ki5Var, (byte) 24), 0);
                        ki5Var.S.I(0);
                        ki5Var.S.L(43);
                        ki5Var.f.d();
                        break;
                    default:
                        ki5 ki5Var2 = this.b;
                        if (!ki5Var2.N) {
                            if (ki5Var2.c.a.length() != 0) {
                                ki5Var2.N = true;
                                bm.w1(ki5Var2.c);
                                ki5Var2.c.setEnabled(false);
                                if (!ki5Var2.O.g()) {
                                    it4 it4Var = ki5Var2.w;
                                    if (it4Var != null) {
                                        it4Var.f(true, true);
                                    }
                                    ki5Var2.W = ki5Var2.getMessagesController().S(ki5Var2.c.getText().toString(), ki5Var2.L, null, ki5Var2.Q, ki5Var2.T, ki5Var2.V, ki5Var2.U, ki5Var2.X, ki5Var2);
                                    break;
                                } else {
                                    ki5Var2.M = true;
                                    break;
                                }
                            } else {
                                Vibrator vibrator = (Vibrator) ki5Var2.getParentActivity().getSystemService("vibrator");
                                if (vibrator != null) {
                                    vibrator.vibrate(200L);
                                }
                                bm.C3(ki5Var2.c);
                                break;
                            }
                        }
                        break;
                }
            }
        });
        this.S = new ia9(R.raw.camera, bm.M(60.0f), bm.M(60.0f), false, null);
        oj1 oj1Var = new oj1(b3, context, this);
        this.f = oj1Var;
        oj1Var.setScaleType(ImageView.ScaleType.CENTER);
        this.f.setAnimation(this.S);
        this.f.setEnabled(false);
        this.f.setClickable(false);
        this.f.setPadding(bm.M(0.0f), 0, 0, bm.M(1.0f));
        FrameLayout frameLayout4 = this.s;
        oj1 oj1Var2 = this.f;
        boolean z3 = kh6.a0;
        frameLayout4.addView(oj1Var2, k1f.d(64, 64.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : 15.0f, 16.0f, z3 ? 15.0f : 0.0f, 16.0f));
        pj1 pj1Var = new pj1(this, context, b);
        this.n = pj1Var;
        pj1Var.setSize(bm.M(30.0f));
        this.n.setProgressColor(-1);
        this.n.setNoProgress(false);
        FrameLayout frameLayout5 = this.s;
        pj1 pj1Var2 = this.n;
        boolean z4 = kh6.a0;
        frameLayout5.addView(pj1Var2, k1f.d(64, 64.0f, (z4 ? 5 : 3) | 48, z4 ? 0.0f : 16.0f, 16.0f, z4 ? 16.0f : 0.0f, 16.0f));
        e0(false, false);
        xw3 xw3Var2 = new xw3(context, rz0Var, this, 0, false, null);
        this.c = xw3Var2;
        xw3Var2.setHint(kh6.M0((i3 == 0 || i3 == 4 || i3 == 5) ? 2131751080 : 2131751079, null));
        String str = this.P;
        if (str != null) {
            this.c.setText(str);
            xw3 xw3Var3 = this.c;
            xw3Var3.setSelection(xw3Var3.getText().length());
            this.P = null;
        }
        TLRPC.User f = getUserConfig().f();
        int size = this.L.size() + 1;
        if (size >= 2 && size <= 5 && TextUtils.isEmpty(this.c.getText())) {
            String str2 = "";
            try {
            } catch (Exception e) {
                mf4.g(e, true);
            }
            if (size == 2) {
                str2 = kh6.a0("GroupCreateMembersTwo", null, 2131749188, f.first_name, c0(0));
            } else if (size == 3) {
                str2 = kh6.a0("GroupCreateMembersThree", null, 2131749189, f.first_name, c0(0), c0(1));
            } else if (size != 4) {
                if (size == 5) {
                    str2 = kh6.a0("GroupCreateMembersFive", null, 2131749191, f.first_name, c0(0), c0(1), c0(2), c0(3));
                }
                if (!TextUtils.isEmpty(str2)) {
                    this.c.setText(str2);
                    xw3 xw3Var4 = this.c;
                    xw3Var4.A(0, xw3Var4.getText().length());
                }
            } else {
                str2 = kh6.a0("GroupCreateMembersFour", null, 2131749190, f.first_name, c0(0), c0(1), c0(2));
            }
            if (!TextUtils.isEmpty(str2)) {
            }
        }
        this.c.setFilters(new InputFilter[]{new InputFilter.LengthFilter(100)});
        FrameLayout frameLayout6 = this.s;
        xw3 xw3Var5 = this.c;
        boolean z5 = kh6.a0;
        frameLayout6.addView(xw3Var5, k1f.d(-1, -2.0f, 16, z5 ? 5.0f : 96.0f, 0.0f, z5 ? 96.0f : 5.0f, 0.0f));
        hf9 hf9Var = new hf9(context, null);
        this.b = hf9Var;
        hf9Var.y1();
        this.Y = new eh4(1, this.b);
        hf9 hf9Var2 = this.b;
        ii5 ii5Var = new ii5(this, context);
        this.a = ii5Var;
        hf9Var2.setAdapter(ii5Var);
        this.b.setLayoutManager(this.Y);
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setVerticalScrollbarPosition(kh6.a0 ? 1 : 2);
        bxbVar.addView(this.b, k1f.o(-1, -1));
        this.b.setOnScrollListener(new qq2(this, (byte) 20));
        this.b.setOnItemClickListener(new gi5(this));
        it4 it4Var = new it4(this.resourceProvider, context, false);
        this.w = it4Var;
        kv9.d(it4Var);
        rz0Var.addView(this.w, it4.b());
        this.w.setOnClickListener(new View.OnClickListener(this) { // from class: fi5
            public final /* synthetic */ ki5 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (b) {
                    case 0:
                        ki5 ki5Var = this.b;
                        ki5Var.O.n(ki5Var.E != null, new k75(ki5Var, (byte) 12), new o1(ki5Var, (byte) 24), 0);
                        ki5Var.S.I(0);
                        ki5Var.S.L(43);
                        ki5Var.f.d();
                        break;
                    default:
                        ki5 ki5Var2 = this.b;
                        if (!ki5Var2.N) {
                            if (ki5Var2.c.a.length() != 0) {
                                ki5Var2.N = true;
                                bm.w1(ki5Var2.c);
                                ki5Var2.c.setEnabled(false);
                                if (!ki5Var2.O.g()) {
                                    it4 it4Var2 = ki5Var2.w;
                                    if (it4Var2 != null) {
                                        it4Var2.f(true, true);
                                    }
                                    ki5Var2.W = ki5Var2.getMessagesController().S(ki5Var2.c.getText().toString(), ki5Var2.L, null, ki5Var2.Q, ki5Var2.T, ki5Var2.V, ki5Var2.U, ki5Var2.X, ki5Var2);
                                    break;
                                } else {
                                    ki5Var2.M = true;
                                    break;
                                }
                            } else {
                                Vibrator vibrator = (Vibrator) ki5Var2.getParentActivity().getSystemService("vibrator");
                                if (vibrator != null) {
                                    vibrator.vibrate(200L);
                                }
                                bm.C3(ki5Var2.c);
                                break;
                            }
                        }
                        break;
                }
            }
        });
        this.w.setContentDescription(kh6.M0(2131751312, null));
        this.w.c.setImageResource(R.drawable.checkbig);
        return this.fragmentView;
    }

    public final /* synthetic */ void d0(ArrayList arrayList, ArrayList arrayList2, CountDownLatch countDownLatch) {
        arrayList.addAll(ml7.a0(this.currentAccount).k0(arrayList2));
        countDownLatch.countDown();
    }

    @Override // zu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == 2) {
            if (this.b != null) {
                int intValue = ((Integer) objArr[0]).intValue();
                int i3 = xi7.w5;
                if ((intValue & 2) == 0 && (intValue & 1) == 0 && (intValue & 4) == 0) {
                    return;
                }
                int childCount = this.b.getChildCount();
                for (int i4 = 0; i4 < childCount; i4++) {
                    View childAt = this.b.getChildAt(i4);
                    if (childAt instanceof ni5) {
                        ((ni5) childAt).f(intValue);
                    }
                }
                return;
            }
            return;
        }
        if (i == dv7.U) {
            this.W = 0;
            this.N = false;
            it4 it4Var = this.w;
            if (it4Var != null) {
                it4Var.f(false, true);
            }
            xw3 xw3Var = this.c;
            if (xw3Var != null) {
                xw3Var.setEnabled(true);
                return;
            }
            return;
        }
        if (i == dv7.T) {
            this.W = 0;
            long longValue = ((Long) objArr[0]).longValue();
            ji5 ji5Var = this.Z;
            if (ji5Var != null) {
                ji5Var.a(this, longValue);
            } else {
                dv7.f(this.currentAccount).k(dv7.s, new Object[0]);
                Bundle bundle = new Bundle();
                bundle.putLong("chat_id", longValue);
                bundle.putBoolean("just_created_chat", true);
                presentFragment(new kw1(bundle), true);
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

    @Override // lt5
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
        this.h.addListener(new si4((byte) 6, this, z));
        this.h.start();
    }

    @Override // lt5
    public final el8 getCloseIntoObject() {
        return null;
    }

    @Override // lt5
    public final String getInitialSearchString() {
        return this.c.getText().toString();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new nxb(this.b, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.l7));
        arrayList.add(new nxb(this.b, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.m7));
        arrayList.add(new nxb(this.b, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.n7));
        arrayList.add(new nxb(this.c, TLObject.FLAG_23, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.Mi));
        arrayList.add(new nxb(this.c, 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.Ni));
        arrayList.add(new nxb(this.c, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.k6));
        arrayList.add(new nxb(this.c, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.l6));
        arrayList.add(new nxb(this.b, 4, new Class[]{ni5.class}, new String[]{"textView"}, (Drawable[]) null, (mxb) null, nwb.Pi));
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
        xw3 xw3Var = this.c;
        if (xw3Var == null || !xw3Var.e) {
            return super.onBackPressed(z);
        }
        if (!z) {
            return false;
        }
        xw3Var.m(true);
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        ki5 ki5Var;
        dv7.f(this.currentAccount).b(this, 2);
        dv7.f(this.currentAccount).b(this, dv7.T);
        dv7.f(this.currentAccount).b(this, dv7.U);
        mt5 mt5Var = new mt5(2, true, true);
        this.O = mt5Var;
        mt5Var.a = this;
        mt5Var.b = this;
        long[] longArray = getArguments().getLongArray("result");
        if (longArray != null) {
            this.L = new ArrayList(longArray.length);
            int i = 0;
            while (i < longArray.length) {
                i = i8f.c(i, 1, longArray[i], this.L);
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
            ki5Var = this;
        } else {
            CountDownLatch countDownLatch = new CountDownLatch(1);
            ArrayList arrayList2 = new ArrayList();
            ki5Var = this;
            ml7.a0(this.currentAccount).a.b(new tb5(ki5Var, arrayList2, arrayList, countDownLatch, (byte) 4));
            try {
                countDownLatch.await();
            } catch (Exception e) {
                mf4.g(e, true);
            }
            if (arrayList.size() != arrayList2.size() || arrayList2.isEmpty()) {
                return false;
            }
            int size = arrayList2.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList2.get(i3);
                i3++;
                ki5Var.getMessagesController().j4((TLRPC.User) obj, true, false);
            }
        }
        ki5Var.X = ki5Var.getUserConfig().q0 * 60;
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        dv7.f(this.currentAccount).n(this, 2);
        dv7.f(this.currentAccount).n(this, dv7.T);
        dv7.f(this.currentAccount).n(this, dv7.U);
        this.O.c();
        if (this.W != 0) {
            ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.W, true);
        }
        xw3 xw3Var = this.c;
        if (xw3Var != null) {
            xw3Var.q();
        }
        bm.B2(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        xw3 xw3Var = this.c;
        if (xw3Var != null) {
            xw3Var.u();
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
        xw3 xw3Var = this.c;
        if (xw3Var != null) {
            xw3Var.v();
        }
        ii5 ii5Var = this.a;
        if (ii5Var != null) {
            ii5Var.f();
        }
        this.O.k();
        bm.Y2(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            it4 it4Var = this.w;
            if (it4Var != null) {
                it4Var.updateColors();
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
        try {
            hf9 hf9Var = this.b;
            if (hf9Var != null) {
                hf9Var.E1();
                if (this.b.getFastScroll() != null) {
                    this.b.getFastScroll().invalidate();
                }
            }
            xw3 xw3Var = this.c;
            if (xw3Var == null || xw3Var.getEditText() == null) {
                return;
            }
            this.c.getEditText().setCursorColor(getThemedColor(nwb.G6));
            this.c.getEditText().v(getThemedColor(nwb.k6), getThemedColor(nwb.l6), getThemedColor(nwb.p7));
        } catch (Exception e2) {
            mf4.g(e2, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z) {
            xw3 xw3Var = this.c;
            rw3 rw3Var = xw3Var.a;
            rw3Var.requestFocus();
            ww3 ww3Var = xw3Var.Q;
            if (ww3Var != null) {
                ((f32) ((oo6) ww3Var).a).w(rw3Var);
            } else {
                bm.H3(rw3Var);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void restoreSelfArgs(Bundle bundle) {
        mt5 mt5Var = this.O;
        if (mt5Var != null) {
            mt5Var.f = bundle.getString("path");
        }
        String string = bundle.getString("nameTextView");
        if (string != null) {
            xw3 xw3Var = this.c;
            if (xw3Var != null) {
                xw3Var.setText(string);
            } else {
                this.P = string;
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void saveSelfArgs(Bundle bundle) {
        String str;
        mt5 mt5Var = this.O;
        if (mt5Var != null && (str = mt5Var.f) != null) {
            bundle.putString("path", str);
        }
        xw3 xw3Var = this.c;
        if (xw3Var != null) {
            String obj = xw3Var.getText().toString();
            if (obj.length() != 0) {
                bundle.putString("nameTextView", obj);
            }
        }
    }

    @Override // lt5
    public final boolean y() {
        return false;
    }

    @Override // lt5
    public final void U() {
    }
}
