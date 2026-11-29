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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class re5 extends e implements kp7, tp5 {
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
    public up5 O;
    public String P;
    public final int Q;
    public final boolean R;
    public q49 S;
    public final boolean T;
    public String U;
    public final Location V;
    public int W;
    public int X;
    public we4 Y;
    public qe5 Z;
    public pe5 a;
    public u99 b;
    public qv3 c;
    public mc0 d;
    public b91 e;
    public dj1 f;
    public AnimatorSet h;
    public ej1 n;
    public final rc0 r;
    public FrameLayout s;
    public br4 w;
    public m8 x;
    public Drawable y;

    public re5(Bundle bundle) {
        super(bundle);
        this.Q = bundle.getInt("chatType", 0);
        this.r = new rc0((wqb) null);
        this.U = bundle.getString("address");
        this.V = (Location) bundle.getParcelable("location");
        this.T = bundle.getBoolean("forImport", false);
        this.P = bundle.getString("title", null);
        this.R = bundle.getBoolean("canToggleTopics", true);
    }

    @Override // tp5
    public final void H(float f) {
        ej1 ej1Var = this.n;
        if (ej1Var == null) {
            return;
        }
        ej1Var.setProgress(f);
    }

    @Override // tp5
    public final void O(boolean z, boolean z2) {
        ej1 ej1Var = this.n;
        if (ej1Var == null) {
            return;
        }
        ej1Var.setProgress(0.0f);
    }

    @Override // tp5
    public final void U(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        hm.c3(new yi1((e) this, inputFile, inputFile2, videoSize, str, d, photoSize2, photoSize, (byte) 4));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(brb.H6));
        hashSet.add(Integer.valueOf(brb.G6));
        hashSet.add(Integer.valueOf(brb.U7));
        hashSet.add(Integer.valueOf(brb.T7));
        hashSet.add(Integer.valueOf(brb.S7));
        hashSet.add(Integer.valueOf(brb.R7));
        hashSet.add(Integer.valueOf(brb.Q7));
        hashSet.add(Integer.valueOf(brb.P7));
        hashSet.add(Integer.valueOf(brb.O7));
        hashSet.add(Integer.valueOf(brb.J7));
        hashSet.add(Integer.valueOf(brb.y6));
        hashSet.add(Integer.valueOf(brb.n6));
        hashSet.add(Integer.valueOf(brb.L6));
        hashSet.add(Integer.valueOf(brb.b7));
        hashSet.add(Integer.valueOf(brb.d7));
        hashSet.add(Integer.valueOf(brb.i6));
        hashSet.add(Integer.valueOf(brb.t8));
        hashSet.add(Integer.valueOf(brb.A8));
        hashSet.add(Integer.valueOf(brb.v8));
        hashSet.add(Integer.valueOf(brb.s8));
        hashSet.add(Integer.valueOf(brb.d6));
    }

    public final String c0(int i) {
        return getMessagesController().Y1((Long) this.L.get(i)).first_name;
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x0316  */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View createView(Context context) {
        qv3 qv3Var = this.c;
        if (qv3Var != null) {
            qv3Var.o();
        }
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        final byte b = 1;
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setTitle(nd6.M0(2131747995, null));
        a aVar = this.actionBar;
        int i = brb.a7;
        asb.h(i, getResourceProvider(), aVar);
        final byte b2 = 0;
        this.actionBar.setCastShadows(false);
        this.actionBar.setActionBarMenuOnItemClick(new qh2(this, (byte) 25));
        byte b3 = 3;
        iz0 iz0Var = new iz0(this, context, b3);
        asb.h(i, getResourceProvider(), iz0Var);
        this.fragmentView = iz0Var;
        iz0Var.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        byte b4 = 10;
        this.fragmentView.setOnTouchListener(new a12((byte) 10));
        this.y = context.getResources().getDrawable(R.drawable.greydivider_top).mutate();
        qrb qrbVar = new qrb((byte) 8, context, this);
        qrbVar.setOrientation(1);
        iz0Var.addView(qrbVar, dve.c(-1.0f, -1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.s = frameLayout;
        int L = hm.L(16.0f);
        int i2 = brb.d6;
        InsetDrawable d0 = brb.d0(L, getThemedColor(i2));
        wrb M = asb.M(i2);
        wqb resourceProvider = getResourceProvider();
        frameLayout.setBackground(d0);
        asb.j(frameLayout, d0, M, null, resourceProvider);
        qrbVar.addView(this.s, dve.k(9.0f, 0.0f, 9.0f, 0.0f, -1, -2));
        mc0 mc0Var = new mc0((byte) 5, context, this);
        this.d = mc0Var;
        int i3 = this.Q;
        mc0Var.setRoundRadius(hm.L(i3 == 5 ? 16.0f : 32.0f));
        rc0 rc0Var = this.r;
        rc0Var.j(5L, null, null, null);
        this.d.setImageDrawable(rc0Var);
        this.d.setContentDescription(nd6.M0(2131752056, null));
        FrameLayout frameLayout2 = this.s;
        mc0 mc0Var2 = this.d;
        boolean z = nd6.a0;
        frameLayout2.addView(mc0Var2, dve.d(64, 64.0f, (z ? 5 : 3) | 48, z ? 0.0f : 16.0f, 16.0f, z ? 16.0f : 0.0f, 16.0f));
        Paint paint = new Paint(1);
        paint.setColor(1426063360);
        b91 b91Var = new b91(this, context, paint, b4);
        this.e = b91Var;
        FrameLayout frameLayout3 = this.s;
        boolean z2 = nd6.a0;
        frameLayout3.addView(b91Var, dve.d(64, 64.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : 16.0f, 16.0f, z2 ? 16.0f : 0.0f, 16.0f));
        this.e.setOnClickListener(new View.OnClickListener(this) { // from class: me5
            public final /* synthetic */ re5 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (b2) {
                    case 0:
                        re5 re5Var = this.b;
                        re5Var.O.n(re5Var.E != null, new na5(re5Var, (byte) 8), new o1(re5Var, (byte) 23), 0);
                        re5Var.S.H(0);
                        re5Var.S.K(43);
                        re5Var.f.d();
                        break;
                    default:
                        re5 re5Var2 = this.b;
                        if (!re5Var2.N) {
                            if (re5Var2.c.a.length() != 0) {
                                re5Var2.N = true;
                                hm.t1(re5Var2.c);
                                re5Var2.c.setEnabled(false);
                                if (!re5Var2.O.g()) {
                                    br4 br4Var = re5Var2.w;
                                    if (br4Var != null) {
                                        br4Var.f(true, true);
                                    }
                                    re5Var2.W = re5Var2.getMessagesController().S(re5Var2.c.getText().toString(), re5Var2.L, null, re5Var2.Q, re5Var2.T, re5Var2.V, re5Var2.U, re5Var2.X, re5Var2);
                                    break;
                                } else {
                                    re5Var2.M = true;
                                    break;
                                }
                            } else {
                                Vibrator vibrator = (Vibrator) re5Var2.getParentActivity().getSystemService("vibrator");
                                if (vibrator != null) {
                                    vibrator.vibrate(200L);
                                }
                                hm.z3(re5Var2.c);
                                break;
                            }
                        }
                        break;
                }
            }
        });
        this.S = new q49(R.raw.camera, hm.L(60.0f), hm.L(60.0f), false, null);
        dj1 dj1Var = new dj1(b3, context, this);
        this.f = dj1Var;
        dj1Var.setScaleType(ImageView.ScaleType.CENTER);
        this.f.setAnimation(this.S);
        this.f.setEnabled(false);
        this.f.setClickable(false);
        this.f.setPadding(hm.L(0.0f), 0, 0, hm.L(1.0f));
        FrameLayout frameLayout4 = this.s;
        dj1 dj1Var2 = this.f;
        boolean z3 = nd6.a0;
        frameLayout4.addView(dj1Var2, dve.d(64, 64.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : 15.0f, 16.0f, z3 ? 15.0f : 0.0f, 16.0f));
        ej1 ej1Var = new ej1(this, context, b);
        this.n = ej1Var;
        ej1Var.setSize(hm.L(30.0f));
        this.n.setProgressColor(-1);
        this.n.setNoProgress(false);
        FrameLayout frameLayout5 = this.s;
        ej1 ej1Var2 = this.n;
        boolean z4 = nd6.a0;
        frameLayout5.addView(ej1Var2, dve.d(64, 64.0f, (z4 ? 5 : 3) | 48, z4 ? 0.0f : 16.0f, 16.0f, z4 ? 16.0f : 0.0f, 16.0f));
        e0(false, false);
        qv3 qv3Var2 = new qv3(context, iz0Var, this, 0, false, null);
        this.c = qv3Var2;
        qv3Var2.setHint(nd6.M0((i3 == 0 || i3 == 4 || i3 == 5) ? 2131751055 : 2131751054, null));
        String str = this.P;
        if (str != null) {
            this.c.setText(str);
            qv3 qv3Var3 = this.c;
            qv3Var3.setSelection(qv3Var3.getText().length());
            this.P = null;
        }
        TLRPC.User f = getUserConfig().f();
        int size = this.L.size() + 1;
        if (size >= 2 && size <= 5 && TextUtils.isEmpty(this.c.getText())) {
            String str2 = "";
            try {
            } catch (Exception e) {
                fd4.g(e, true);
            }
            if (size == 2) {
                str2 = nd6.a0("GroupCreateMembersTwo", null, 2131749172, f.first_name, c0(0));
            } else if (size == 3) {
                str2 = nd6.a0("GroupCreateMembersThree", null, 2131749173, f.first_name, c0(0), c0(1));
            } else if (size != 4) {
                if (size == 5) {
                    str2 = nd6.a0("GroupCreateMembersFive", null, 2131749175, f.first_name, c0(0), c0(1), c0(2), c0(3));
                }
                if (!TextUtils.isEmpty(str2)) {
                    this.c.setText(str2);
                    qv3 qv3Var4 = this.c;
                    qv3Var4.w(0, qv3Var4.getText().length());
                }
            } else {
                str2 = nd6.a0("GroupCreateMembersFour", null, 2131749174, f.first_name, c0(0), c0(1), c0(2));
            }
            if (!TextUtils.isEmpty(str2)) {
            }
        }
        this.c.setFilters(new InputFilter[]{new InputFilter.LengthFilter(100)});
        FrameLayout frameLayout6 = this.s;
        qv3 qv3Var5 = this.c;
        boolean z5 = nd6.a0;
        frameLayout6.addView(qv3Var5, dve.d(-1, -2.0f, 16, z5 ? 5.0f : 96.0f, 0.0f, z5 ? 96.0f : 5.0f, 0.0f));
        u99 u99Var = new u99(context, null);
        this.b = u99Var;
        u99Var.t1();
        this.Y = new we4(1, this.b);
        u99 u99Var2 = this.b;
        pe5 pe5Var = new pe5(this, context);
        this.a = pe5Var;
        u99Var2.setAdapter(pe5Var);
        this.b.setLayoutManager(this.Y);
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setVerticalScrollbarPosition(nd6.a0 ? 1 : 2);
        qrbVar.addView(this.b, dve.o(-1, -1));
        this.b.setOnScrollListener(new wp2(this, (byte) 19));
        this.b.setOnItemClickListener(new ne5(this));
        br4 br4Var = new br4(this.resourceProvider, context, false);
        this.w = br4Var;
        gq9.c(br4Var);
        iz0Var.addView(this.w, br4.b());
        this.w.setOnClickListener(new View.OnClickListener(this) { // from class: me5
            public final /* synthetic */ re5 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (b) {
                    case 0:
                        re5 re5Var = this.b;
                        re5Var.O.n(re5Var.E != null, new na5(re5Var, (byte) 8), new o1(re5Var, (byte) 23), 0);
                        re5Var.S.H(0);
                        re5Var.S.K(43);
                        re5Var.f.d();
                        break;
                    default:
                        re5 re5Var2 = this.b;
                        if (!re5Var2.N) {
                            if (re5Var2.c.a.length() != 0) {
                                re5Var2.N = true;
                                hm.t1(re5Var2.c);
                                re5Var2.c.setEnabled(false);
                                if (!re5Var2.O.g()) {
                                    br4 br4Var2 = re5Var2.w;
                                    if (br4Var2 != null) {
                                        br4Var2.f(true, true);
                                    }
                                    re5Var2.W = re5Var2.getMessagesController().S(re5Var2.c.getText().toString(), re5Var2.L, null, re5Var2.Q, re5Var2.T, re5Var2.V, re5Var2.U, re5Var2.X, re5Var2);
                                    break;
                                } else {
                                    re5Var2.M = true;
                                    break;
                                }
                            } else {
                                Vibrator vibrator = (Vibrator) re5Var2.getParentActivity().getSystemService("vibrator");
                                if (vibrator != null) {
                                    vibrator.vibrate(200L);
                                }
                                hm.z3(re5Var2.c);
                                break;
                            }
                        }
                        break;
                }
            }
        });
        this.w.setContentDescription(nd6.M0(2131751287, null));
        this.w.c.setImageResource(R.drawable.checkbig);
        return this.fragmentView;
    }

    public final /* synthetic */ void d0(ArrayList arrayList, ArrayList arrayList2, CountDownLatch countDownLatch) {
        arrayList.addAll(nh7.a0(this.currentAccount).k0(arrayList2));
        countDownLatch.countDown();
    }

    @Override // kp7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == 2) {
            if (this.b != null) {
                int intValue = ((Integer) objArr[0]).intValue();
                int i3 = ye7.t5;
                if ((intValue & 2) == 0 && (intValue & 1) == 0 && (intValue & 4) == 0) {
                    return;
                }
                int childCount = this.b.getChildCount();
                for (int i4 = 0; i4 < childCount; i4++) {
                    View childAt = this.b.getChildAt(i4);
                    if (childAt instanceof ue5) {
                        ((ue5) childAt).f(intValue);
                    }
                }
                return;
            }
            return;
        }
        if (i == op7.S) {
            this.W = 0;
            this.N = false;
            br4 br4Var = this.w;
            if (br4Var != null) {
                br4Var.f(false, true);
            }
            qv3 qv3Var = this.c;
            if (qv3Var != null) {
                qv3Var.setEnabled(true);
                return;
            }
            return;
        }
        if (i == op7.R) {
            this.W = 0;
            long longValue = ((Long) objArr[0]).longValue();
            qe5 qe5Var = this.Z;
            if (qe5Var != null) {
                qe5Var.a(this, longValue);
            } else {
                op7.f(this.currentAccount).k(op7.s, new Object[0]);
                Bundle bundle = new Bundle();
                bundle.putLong("chat_id", longValue);
                bundle.putBoolean("just_created_chat", true);
                presentFragment(new zv1(bundle), true);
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
            dj1 dj1Var = this.f;
            if (z) {
                dj1Var.setAlpha(1.0f);
                this.f.setVisibility(4);
                this.n.setAlpha(1.0f);
                this.n.setVisibility(0);
                return;
            }
            dj1Var.setAlpha(1.0f);
            this.f.setVisibility(0);
            this.n.setAlpha(0.0f);
            this.n.setVisibility(4);
            return;
        }
        this.h = new AnimatorSet();
        if (z) {
            this.n.setVisibility(0);
            AnimatorSet animatorSet2 = this.h;
            dj1 dj1Var2 = this.f;
            Property property = View.ALPHA;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(dj1Var2, (Property<dj1, Float>) property, 0.0f), ObjectAnimator.ofFloat(this.n, (Property<ej1, Float>) property, 1.0f));
        } else {
            this.f.setVisibility(0);
            AnimatorSet animatorSet3 = this.h;
            dj1 dj1Var3 = this.f;
            Property property2 = View.ALPHA;
            animatorSet3.playTogether(ObjectAnimator.ofFloat(dj1Var3, (Property<dj1, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.n, (Property<ej1, Float>) property2, 0.0f));
        }
        this.h.setDuration(180L);
        this.h.addListener(new kg4((byte) 6, this, z));
        this.h.start();
    }

    @Override // tp5
    public final boolean f() {
        return true;
    }

    @Override // tp5
    public final pf8 getCloseIntoObject() {
        return null;
    }

    @Override // tp5
    public final String getInitialSearchString() {
        return this.c.getText().toString();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new csb(this.b, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.l7));
        arrayList.add(new csb(this.b, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.m7));
        arrayList.add(new csb(this.b, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.n7));
        arrayList.add(new csb(this.c, TLObject.FLAG_23, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.Oi));
        arrayList.add(new csb(this.c, 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.Pi));
        arrayList.add(new csb(this.c, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.k6));
        arrayList.add(new csb(this.c, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.l6));
        arrayList.add(new csb(this.b, 4, new Class[]{ue5.class}, new String[]{"textView"}, (Drawable[]) null, (bsb) null, brb.Ri));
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
        qv3 qv3Var = this.c;
        if (qv3Var == null || !qv3Var.e) {
            return super.onBackPressed(z);
        }
        if (!z) {
            return false;
        }
        qv3Var.k(true);
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        re5 re5Var;
        op7.f(this.currentAccount).b(this, 2);
        op7.f(this.currentAccount).b(this, op7.R);
        op7.f(this.currentAccount).b(this, op7.S);
        up5 up5Var = new up5(2, true, true);
        this.O = up5Var;
        up5Var.a = this;
        up5Var.b = this;
        long[] longArray = getArguments().getLongArray("result");
        if (longArray != null) {
            this.L = new ArrayList(longArray.length);
            int i = 0;
            while (i < longArray.length) {
                i = m2f.c(i, 1, longArray[i], this.L);
            }
        }
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < this.L.size(); i2++) {
            Long l = (Long) this.L.get(i2);
            if (getMessagesController().Y1(l) == null) {
                arrayList.add(l);
            }
        }
        if (arrayList.isEmpty()) {
            re5Var = this;
        } else {
            CountDownLatch countDownLatch = new CountDownLatch(1);
            ArrayList arrayList2 = new ArrayList();
            re5Var = this;
            nh7.a0(this.currentAccount).a.c(new y75(re5Var, arrayList2, arrayList, countDownLatch, (byte) 4));
            try {
                countDownLatch.await();
            } catch (Exception e) {
                fd4.g(e, true);
            }
            if (arrayList.size() != arrayList2.size() || arrayList2.isEmpty()) {
                return false;
            }
            int size = arrayList2.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList2.get(i3);
                i3++;
                re5Var.getMessagesController().j4((TLRPC.User) obj, true, false);
            }
        }
        re5Var.X = re5Var.getUserConfig().q0 * 60;
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        op7.f(this.currentAccount).n(this, 2);
        op7.f(this.currentAccount).n(this, op7.R);
        op7.f(this.currentAccount).n(this, op7.S);
        this.O.c();
        if (this.W != 0) {
            ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.W, true);
        }
        qv3 qv3Var = this.c;
        if (qv3Var != null) {
            qv3Var.o();
        }
        hm.y2(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        qv3 qv3Var = this.c;
        if (qv3Var != null) {
            qv3Var.r();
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
        qv3 qv3Var = this.c;
        if (qv3Var != null) {
            qv3Var.s();
        }
        pe5 pe5Var = this.a;
        if (pe5Var != null) {
            pe5Var.f();
        }
        this.O.k();
        hm.V2(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            br4 br4Var = this.w;
            if (br4Var != null) {
                br4Var.updateColors();
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
        try {
            u99 u99Var = this.b;
            if (u99Var != null) {
                u99Var.z1();
                if (this.b.getFastScroll() != null) {
                    this.b.getFastScroll().invalidate();
                }
            }
            qv3 qv3Var = this.c;
            if (qv3Var == null || qv3Var.getEditText() == null) {
                return;
            }
            this.c.getEditText().setCursorColor(getThemedColor(brb.G6));
            this.c.getEditText().u(getThemedColor(brb.k6), getThemedColor(brb.l6), getThemedColor(brb.p7));
        } catch (Exception e2) {
            fd4.g(e2, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z) {
            lv3 lv3Var = this.c.a;
            lv3Var.requestFocus();
            hm.E3(lv3Var);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void restoreSelfArgs(Bundle bundle) {
        up5 up5Var = this.O;
        if (up5Var != null) {
            up5Var.f = bundle.getString("path");
        }
        String string = bundle.getString("nameTextView");
        if (string != null) {
            qv3 qv3Var = this.c;
            if (qv3Var != null) {
                qv3Var.setText(string);
            } else {
                this.P = string;
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void saveSelfArgs(Bundle bundle) {
        String str;
        up5 up5Var = this.O;
        if (up5Var != null && (str = up5Var.f) != null) {
            bundle.putString("path", str);
        }
        qv3 qv3Var = this.c;
        if (qv3Var != null) {
            String obj = qv3Var.getText().toString();
            if (obj.length() != 0) {
                bundle.putString("nameTextView", obj);
            }
        }
    }

    @Override // tp5
    public final boolean w() {
        return false;
    }

    @Override // tp5
    public final void T() {
    }
}
