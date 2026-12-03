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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class tg5 extends e implements as7, tr5 {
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
    public ur5 O;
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
    public sg5 Z;
    public rg5 a;
    public mc9 b;
    public ow3 c;
    public kc0 d;
    public z81 e;
    public fj1 f;
    public AnimatorSet h;
    public gj1 n;
    public final pc0 r;
    public FrameLayout s;
    public ss4 w;
    public m8 x;
    public Drawable y;

    public tg5(Bundle bundle) {
        super(bundle);
        this.Q = bundle.getInt("chatType", 0);
        this.r = new pc0((stb) null);
        this.U = bundle.getString("address");
        this.V = (Location) bundle.getParcelable("location");
        this.T = bundle.getBoolean("forImport", false);
        this.P = bundle.getString("title", null);
        this.R = bundle.getBoolean("canToggleTopics", true);
    }

    @Override // tr5
    public final void J(float f) {
        gj1 gj1Var = this.n;
        if (gj1Var == null) {
            return;
        }
        gj1Var.setProgress(f);
    }

    @Override // tr5
    public final void P(boolean z, boolean z2) {
        gj1 gj1Var = this.n;
        if (gj1Var == null) {
            return;
        }
        gj1Var.setProgress(0.0f);
    }

    @Override // tr5
    public final void V(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        pl.e3(new aj1((e) this, inputFile, inputFile2, videoSize, str, d, photoSize2, photoSize, (byte) 4));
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
        ow3 ow3Var = this.c;
        if (ow3Var != null) {
            ow3Var.q();
        }
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        final byte b = 1;
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setTitle(qf6.M0(2131748016, null));
        a aVar = this.actionBar;
        int i = wtb.a7;
        uub.h(i, getResourceProvider(), aVar);
        final byte b2 = 0;
        this.actionBar.setCastShadows(false);
        this.actionBar.setActionBarMenuOnItemClick(new fp2(this, (byte) 24));
        byte b3 = 3;
        hz0 hz0Var = new hz0(this, context, b3);
        uub.h(i, getResourceProvider(), hz0Var);
        this.fragmentView = hz0Var;
        hz0Var.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        byte b4 = 10;
        this.fragmentView.setOnTouchListener(new e12((byte) 10));
        this.y = context.getResources().getDrawable(R.drawable.greydivider_top).mutate();
        kub kubVar = new kub((byte) 8, context, this);
        kubVar.setOrientation(1);
        hz0Var.addView(kubVar, sye.c(-1.0f, -1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.s = frameLayout;
        int M = pl.M(16.0f);
        int i2 = wtb.d6;
        InsetDrawable d0 = wtb.d0(M, getThemedColor(i2));
        qub M2 = uub.M(i2);
        stb resourceProvider = getResourceProvider();
        frameLayout.setBackground(d0);
        uub.j(frameLayout, d0, M2, null, resourceProvider);
        kubVar.addView(this.s, sye.k(9.0f, 0.0f, 9.0f, 0.0f, -1, -2));
        kc0 kc0Var = new kc0((byte) 5, context, this);
        this.d = kc0Var;
        int i3 = this.Q;
        kc0Var.setRoundRadius(pl.M(i3 == 5 ? 16.0f : 32.0f));
        pc0 pc0Var = this.r;
        pc0Var.j(5L, null, null, null);
        this.d.setImageDrawable(pc0Var);
        this.d.setContentDescription(qf6.M0(2131752080, null));
        FrameLayout frameLayout2 = this.s;
        kc0 kc0Var2 = this.d;
        boolean z = qf6.a0;
        frameLayout2.addView(kc0Var2, sye.d(64, 64.0f, (z ? 5 : 3) | 48, z ? 0.0f : 16.0f, 16.0f, z ? 16.0f : 0.0f, 16.0f));
        Paint paint = new Paint(1);
        paint.setColor(1426063360);
        z81 z81Var = new z81(this, context, paint, b4);
        this.e = z81Var;
        FrameLayout frameLayout3 = this.s;
        boolean z2 = qf6.a0;
        frameLayout3.addView(z81Var, sye.d(64, 64.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : 16.0f, 16.0f, z2 ? 16.0f : 0.0f, 16.0f));
        this.e.setOnClickListener(new View.OnClickListener(this) { // from class: og5
            public final /* synthetic */ tg5 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (b2) {
                    case 0:
                        tg5 tg5Var = this.b;
                        tg5Var.O.n(tg5Var.E != null, new sc5(tg5Var, (byte) 7), new o1(tg5Var, (byte) 24), 0);
                        tg5Var.S.I(0);
                        tg5Var.S.L(43);
                        tg5Var.f.d();
                        break;
                    default:
                        tg5 tg5Var2 = this.b;
                        if (!tg5Var2.N) {
                            if (tg5Var2.c.a.length() != 0) {
                                tg5Var2.N = true;
                                pl.v1(tg5Var2.c);
                                tg5Var2.c.setEnabled(false);
                                if (!tg5Var2.O.g()) {
                                    ss4 ss4Var = tg5Var2.w;
                                    if (ss4Var != null) {
                                        ss4Var.f(true, true);
                                    }
                                    tg5Var2.W = tg5Var2.getMessagesController().S(tg5Var2.c.getText().toString(), tg5Var2.L, null, tg5Var2.Q, tg5Var2.T, tg5Var2.V, tg5Var2.U, tg5Var2.X, tg5Var2);
                                    break;
                                } else {
                                    tg5Var2.M = true;
                                    break;
                                }
                            } else {
                                Vibrator vibrator = (Vibrator) tg5Var2.getParentActivity().getSystemService("vibrator");
                                if (vibrator != null) {
                                    vibrator.vibrate(200L);
                                }
                                pl.B3(tg5Var2.c);
                                break;
                            }
                        }
                        break;
                }
            }
        });
        this.S = new l79(R.raw.camera, pl.M(60.0f), pl.M(60.0f), false, null);
        fj1 fj1Var = new fj1(b3, context, this);
        this.f = fj1Var;
        fj1Var.setScaleType(ImageView.ScaleType.CENTER);
        this.f.setAnimation(this.S);
        this.f.setEnabled(false);
        this.f.setClickable(false);
        this.f.setPadding(pl.M(0.0f), 0, 0, pl.M(1.0f));
        FrameLayout frameLayout4 = this.s;
        fj1 fj1Var2 = this.f;
        boolean z3 = qf6.a0;
        frameLayout4.addView(fj1Var2, sye.d(64, 64.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : 15.0f, 16.0f, z3 ? 15.0f : 0.0f, 16.0f));
        gj1 gj1Var = new gj1(this, context, b);
        this.n = gj1Var;
        gj1Var.setSize(pl.M(30.0f));
        this.n.setProgressColor(-1);
        this.n.setNoProgress(false);
        FrameLayout frameLayout5 = this.s;
        gj1 gj1Var2 = this.n;
        boolean z4 = qf6.a0;
        frameLayout5.addView(gj1Var2, sye.d(64, 64.0f, (z4 ? 5 : 3) | 48, z4 ? 0.0f : 16.0f, 16.0f, z4 ? 16.0f : 0.0f, 16.0f));
        e0(false, false);
        ow3 ow3Var2 = new ow3(context, hz0Var, this, 0, false, null);
        this.c = ow3Var2;
        ow3Var2.setHint(qf6.M0((i3 == 0 || i3 == 4 || i3 == 5) ? 2131751079 : 2131751078, null));
        String str = this.P;
        if (str != null) {
            this.c.setText(str);
            ow3 ow3Var3 = this.c;
            ow3Var3.setSelection(ow3Var3.getText().length());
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
                str2 = qf6.a0("GroupCreateMembersTwo", null, 2131749196, f.first_name, c0(0));
            } else if (size == 3) {
                str2 = qf6.a0("GroupCreateMembersThree", null, 2131749197, f.first_name, c0(0), c0(1));
            } else if (size != 4) {
                if (size == 5) {
                    str2 = qf6.a0("GroupCreateMembersFive", null, 2131749199, f.first_name, c0(0), c0(1), c0(2), c0(3));
                }
                if (!TextUtils.isEmpty(str2)) {
                    this.c.setText(str2);
                    ow3 ow3Var4 = this.c;
                    ow3Var4.A(0, ow3Var4.getText().length());
                }
            } else {
                str2 = qf6.a0("GroupCreateMembersFour", null, 2131749198, f.first_name, c0(0), c0(1), c0(2));
            }
            if (!TextUtils.isEmpty(str2)) {
            }
        }
        this.c.setFilters(new InputFilter[]{new InputFilter.LengthFilter(100)});
        FrameLayout frameLayout6 = this.s;
        ow3 ow3Var5 = this.c;
        boolean z5 = qf6.a0;
        frameLayout6.addView(ow3Var5, sye.d(-1, -2.0f, 16, z5 ? 5.0f : 96.0f, 0.0f, z5 ? 96.0f : 5.0f, 0.0f));
        mc9 mc9Var = new mc9(context, null);
        this.b = mc9Var;
        mc9Var.y1();
        this.Y = new mg4(1, this.b);
        mc9 mc9Var2 = this.b;
        rg5 rg5Var = new rg5(this, context);
        this.a = rg5Var;
        mc9Var2.setAdapter(rg5Var);
        this.b.setLayoutManager(this.Y);
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setVerticalScrollbarPosition(qf6.a0 ? 1 : 2);
        kubVar.addView(this.b, sye.o(-1, -1));
        this.b.setOnScrollListener(new hq2(this, (byte) 19));
        this.b.setOnItemClickListener(new pg5(this));
        ss4 ss4Var = new ss4(this.resourceProvider, context, false);
        this.w = ss4Var;
        ys9.b(ss4Var);
        hz0Var.addView(this.w, ss4.b());
        this.w.setOnClickListener(new View.OnClickListener(this) { // from class: og5
            public final /* synthetic */ tg5 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (b) {
                    case 0:
                        tg5 tg5Var = this.b;
                        tg5Var.O.n(tg5Var.E != null, new sc5(tg5Var, (byte) 7), new o1(tg5Var, (byte) 24), 0);
                        tg5Var.S.I(0);
                        tg5Var.S.L(43);
                        tg5Var.f.d();
                        break;
                    default:
                        tg5 tg5Var2 = this.b;
                        if (!tg5Var2.N) {
                            if (tg5Var2.c.a.length() != 0) {
                                tg5Var2.N = true;
                                pl.v1(tg5Var2.c);
                                tg5Var2.c.setEnabled(false);
                                if (!tg5Var2.O.g()) {
                                    ss4 ss4Var2 = tg5Var2.w;
                                    if (ss4Var2 != null) {
                                        ss4Var2.f(true, true);
                                    }
                                    tg5Var2.W = tg5Var2.getMessagesController().S(tg5Var2.c.getText().toString(), tg5Var2.L, null, tg5Var2.Q, tg5Var2.T, tg5Var2.V, tg5Var2.U, tg5Var2.X, tg5Var2);
                                    break;
                                } else {
                                    tg5Var2.M = true;
                                    break;
                                }
                            } else {
                                Vibrator vibrator = (Vibrator) tg5Var2.getParentActivity().getSystemService("vibrator");
                                if (vibrator != null) {
                                    vibrator.vibrate(200L);
                                }
                                pl.B3(tg5Var2.c);
                                break;
                            }
                        }
                        break;
                }
            }
        });
        this.w.setContentDescription(qf6.M0(2131751311, null));
        this.w.c.setImageResource(R.drawable.checkbig);
        return this.fragmentView;
    }

    @Override // tr5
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
                int i3 = ah7.u5;
                if ((intValue & 2) == 0 && (intValue & 1) == 0 && (intValue & 4) == 0) {
                    return;
                }
                int childCount = this.b.getChildCount();
                for (int i4 = 0; i4 < childCount; i4++) {
                    View childAt = this.b.getChildAt(i4);
                    if (childAt instanceof wg5) {
                        ((wg5) childAt).f(intValue);
                    }
                }
                return;
            }
            return;
        }
        if (i == es7.S) {
            this.W = 0;
            this.N = false;
            ss4 ss4Var = this.w;
            if (ss4Var != null) {
                ss4Var.f(false, true);
            }
            ow3 ow3Var = this.c;
            if (ow3Var != null) {
                ow3Var.setEnabled(true);
                return;
            }
            return;
        }
        if (i == es7.R) {
            this.W = 0;
            long longValue = ((Long) objArr[0]).longValue();
            sg5 sg5Var = this.Z;
            if (sg5Var != null) {
                sg5Var.a(this, longValue);
            } else {
                es7.f(this.currentAccount).k(es7.s, new Object[0]);
                Bundle bundle = new Bundle();
                bundle.putLong("chat_id", longValue);
                bundle.putBoolean("just_created_chat", true);
                presentFragment(new cw1(bundle), true);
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
            fj1 fj1Var = this.f;
            if (z) {
                fj1Var.setAlpha(1.0f);
                this.f.setVisibility(4);
                this.n.setAlpha(1.0f);
                this.n.setVisibility(0);
                return;
            }
            fj1Var.setAlpha(1.0f);
            this.f.setVisibility(0);
            this.n.setAlpha(0.0f);
            this.n.setVisibility(4);
            return;
        }
        this.h = new AnimatorSet();
        if (z) {
            this.n.setVisibility(0);
            AnimatorSet animatorSet2 = this.h;
            fj1 fj1Var2 = this.f;
            Property property = View.ALPHA;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(fj1Var2, (Property<fj1, Float>) property, 0.0f), ObjectAnimator.ofFloat(this.n, (Property<gj1, Float>) property, 1.0f));
        } else {
            this.f.setVisibility(0);
            AnimatorSet animatorSet3 = this.h;
            fj1 fj1Var3 = this.f;
            Property property2 = View.ALPHA;
            animatorSet3.playTogether(ObjectAnimator.ofFloat(fj1Var3, (Property<fj1, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.n, (Property<gj1, Float>) property2, 0.0f));
        }
        this.h.setDuration(180L);
        this.h.addListener(new ai4((byte) 6, this, z));
        this.h.start();
    }

    @Override // tr5
    public final ii8 getCloseIntoObject() {
        return null;
    }

    @Override // tr5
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
        arrayList.add(new wub(this.b, 4, new Class[]{wg5.class}, new String[]{"textView"}, (Drawable[]) null, (vub) null, wtb.Ri));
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
        ow3 ow3Var = this.c;
        if (ow3Var == null || !ow3Var.e) {
            return super.onBackPressed(z);
        }
        if (!z) {
            return false;
        }
        ow3Var.m(true);
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        tg5 tg5Var;
        es7.f(this.currentAccount).b(this, 2);
        es7.f(this.currentAccount).b(this, es7.R);
        es7.f(this.currentAccount).b(this, es7.S);
        ur5 ur5Var = new ur5(2, true, true);
        this.O = ur5Var;
        ur5Var.a = this;
        ur5Var.b = this;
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
            tg5Var = this;
        } else {
            CountDownLatch countDownLatch = new CountDownLatch(1);
            ArrayList arrayList2 = new ArrayList();
            tg5Var = this;
            pj7.a0(this.currentAccount).a.b(new aa5(tg5Var, arrayList2, arrayList, countDownLatch, (byte) 4));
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
                tg5Var.getMessagesController().j4((TLRPC.User) obj, true, false);
            }
        }
        tg5Var.X = tg5Var.getUserConfig().q0 * 60;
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
        ow3 ow3Var = this.c;
        if (ow3Var != null) {
            ow3Var.q();
        }
        pl.A2(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        ow3 ow3Var = this.c;
        if (ow3Var != null) {
            ow3Var.u();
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
        ow3 ow3Var = this.c;
        if (ow3Var != null) {
            ow3Var.v();
        }
        rg5 rg5Var = this.a;
        if (rg5Var != null) {
            rg5Var.f();
        }
        this.O.k();
        pl.X2(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            ss4 ss4Var = this.w;
            if (ss4Var != null) {
                ss4Var.updateColors();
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
            ow3 ow3Var = this.c;
            if (ow3Var == null || ow3Var.getEditText() == null) {
                return;
            }
            this.c.getEditText().setCursorColor(getThemedColor(wtb.G6));
            this.c.getEditText().v(getThemedColor(wtb.k6), getThemedColor(wtb.l6), getThemedColor(wtb.p7));
        } catch (Exception e2) {
            ve4.g(e2, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z) {
            ow3 ow3Var = this.c;
            hw3 hw3Var = ow3Var.a;
            hw3Var.requestFocus();
            nw3 nw3Var = ow3Var.Q;
            if (nw3Var != null) {
                ((x22) ((rfd) nw3Var).a).v(hw3Var);
            } else {
                pl.G3(hw3Var);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void restoreSelfArgs(Bundle bundle) {
        ur5 ur5Var = this.O;
        if (ur5Var != null) {
            ur5Var.f = bundle.getString("path");
        }
        String string = bundle.getString("nameTextView");
        if (string != null) {
            ow3 ow3Var = this.c;
            if (ow3Var != null) {
                ow3Var.setText(string);
            } else {
                this.P = string;
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void saveSelfArgs(Bundle bundle) {
        String str;
        ur5 ur5Var = this.O;
        if (ur5Var != null && (str = ur5Var.f) != null) {
            bundle.putString("path", str);
        }
        ow3 ow3Var = this.c;
        if (ow3Var != null) {
            String obj = ow3Var.getText().toString();
            if (obj.length() != 0) {
                bundle.putString("nameTextView", obj);
            }
        }
    }

    @Override // tr5
    public final boolean x() {
        return false;
    }

    @Override // tr5
    public final void U() {
    }
}
