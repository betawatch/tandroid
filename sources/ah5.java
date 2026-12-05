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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class ah5 extends e implements nt7, as5 {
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
    public bs5 O;
    public String P;
    public final int Q;
    public final boolean R;
    public u89 S;
    public final boolean T;
    public String U;
    public final Location V;
    public int W;
    public int X;
    public wg4 Y;
    public zg5 Z;
    public yg5 a;
    public td9 b;
    public pw3 c;
    public kc0 d;
    public z81 e;
    public ej1 f;
    public AnimatorSet h;
    public fj1 n;
    public final pc0 r;
    public FrameLayout s;
    public at4 w;
    public n8 x;
    public Drawable y;

    public ah5(Bundle bundle) {
        super(bundle);
        this.Q = bundle.getInt("chatType", 0);
        this.r = new pc0((hvb) null);
        this.U = bundle.getString("address");
        this.V = (Location) bundle.getParcelable("location");
        this.T = bundle.getBoolean("forImport", false);
        this.P = bundle.getString("title", null);
        this.R = bundle.getBoolean("canToggleTopics", true);
    }

    @Override // as5
    public final void I(float f) {
        fj1 fj1Var = this.n;
        if (fj1Var == null) {
            return;
        }
        fj1Var.setProgress(f);
    }

    @Override // as5
    public final void P(boolean z, boolean z2) {
        fj1 fj1Var = this.n;
        if (fj1Var == null) {
            return;
        }
        fj1Var.setProgress(0.0f);
    }

    @Override // as5
    public final void V(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        pl.e3(new zi1((e) this, inputFile, inputFile2, videoSize, str, d, photoSize2, photoSize, (byte) 4));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(lvb.H6));
        hashSet.add(Integer.valueOf(lvb.G6));
        hashSet.add(Integer.valueOf(lvb.U7));
        hashSet.add(Integer.valueOf(lvb.T7));
        hashSet.add(Integer.valueOf(lvb.S7));
        hashSet.add(Integer.valueOf(lvb.R7));
        hashSet.add(Integer.valueOf(lvb.Q7));
        hashSet.add(Integer.valueOf(lvb.P7));
        hashSet.add(Integer.valueOf(lvb.O7));
        hashSet.add(Integer.valueOf(lvb.J7));
        hashSet.add(Integer.valueOf(lvb.y6));
        hashSet.add(Integer.valueOf(lvb.n6));
        hashSet.add(Integer.valueOf(lvb.L6));
        hashSet.add(Integer.valueOf(lvb.b7));
        hashSet.add(Integer.valueOf(lvb.d7));
        hashSet.add(Integer.valueOf(lvb.i6));
        hashSet.add(Integer.valueOf(lvb.t8));
        hashSet.add(Integer.valueOf(lvb.A8));
        hashSet.add(Integer.valueOf(lvb.v8));
        hashSet.add(Integer.valueOf(lvb.s8));
        hashSet.add(Integer.valueOf(lvb.d6));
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
        pw3 pw3Var = this.c;
        if (pw3Var != null) {
            pw3Var.q();
        }
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        final byte b = 1;
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setTitle(ag6.M0(2131748016, null));
        a aVar = this.actionBar;
        int i = lvb.a7;
        jwb.h(i, getResourceProvider(), aVar);
        final byte b2 = 0;
        this.actionBar.setCastShadows(false);
        this.actionBar.setActionBarMenuOnItemClick(new fp2(this, (byte) 24));
        byte b3 = 3;
        hz0 hz0Var = new hz0(this, context, b3);
        jwb.h(i, getResourceProvider(), hz0Var);
        this.fragmentView = hz0Var;
        hz0Var.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        byte b4 = 10;
        this.fragmentView.setOnTouchListener(new d12((byte) 10));
        this.y = context.getResources().getDrawable(R.drawable.greydivider_top).mutate();
        zvb zvbVar = new zvb((byte) 8, context, this);
        zvbVar.setOrientation(1);
        hz0Var.addView(zvbVar, j0f.c(-1.0f, -1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.s = frameLayout;
        int M = pl.M(16.0f);
        int i2 = lvb.d6;
        InsetDrawable d0 = lvb.d0(M, getThemedColor(i2));
        fwb M2 = jwb.M(i2);
        hvb resourceProvider = getResourceProvider();
        frameLayout.setBackground(d0);
        jwb.j(frameLayout, d0, M2, null, resourceProvider);
        zvbVar.addView(this.s, j0f.k(9.0f, 0.0f, 9.0f, 0.0f, -1, -2));
        kc0 kc0Var = new kc0((byte) 5, context, this);
        this.d = kc0Var;
        int i3 = this.Q;
        kc0Var.setRoundRadius(pl.M(i3 == 5 ? 16.0f : 32.0f));
        pc0 pc0Var = this.r;
        pc0Var.j(5L, null, null, null);
        this.d.setImageDrawable(pc0Var);
        this.d.setContentDescription(ag6.M0(2131752080, null));
        FrameLayout frameLayout2 = this.s;
        kc0 kc0Var2 = this.d;
        boolean z = ag6.a0;
        frameLayout2.addView(kc0Var2, j0f.d(64, 64.0f, (z ? 5 : 3) | 48, z ? 0.0f : 16.0f, 16.0f, z ? 16.0f : 0.0f, 16.0f));
        Paint paint = new Paint(1);
        paint.setColor(1426063360);
        z81 z81Var = new z81(this, context, paint, b4);
        this.e = z81Var;
        FrameLayout frameLayout3 = this.s;
        boolean z2 = ag6.a0;
        frameLayout3.addView(z81Var, j0f.d(64, 64.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : 16.0f, 16.0f, z2 ? 16.0f : 0.0f, 16.0f));
        this.e.setOnClickListener(new View.OnClickListener(this) { // from class: vg5
            public final /* synthetic */ ah5 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (b2) {
                    case 0:
                        ah5 ah5Var = this.b;
                        ah5Var.O.n(ah5Var.E != null, new xc5(ah5Var, (byte) 8), new o1(ah5Var, (byte) 24), 0);
                        ah5Var.S.I(0);
                        ah5Var.S.L(43);
                        ah5Var.f.d();
                        break;
                    default:
                        ah5 ah5Var2 = this.b;
                        if (!ah5Var2.N) {
                            if (ah5Var2.c.a.length() != 0) {
                                ah5Var2.N = true;
                                pl.v1(ah5Var2.c);
                                ah5Var2.c.setEnabled(false);
                                if (!ah5Var2.O.g()) {
                                    at4 at4Var = ah5Var2.w;
                                    if (at4Var != null) {
                                        at4Var.f(true, true);
                                    }
                                    ah5Var2.W = ah5Var2.getMessagesController().S(ah5Var2.c.getText().toString(), ah5Var2.L, null, ah5Var2.Q, ah5Var2.T, ah5Var2.V, ah5Var2.U, ah5Var2.X, ah5Var2);
                                    break;
                                } else {
                                    ah5Var2.M = true;
                                    break;
                                }
                            } else {
                                Vibrator vibrator = (Vibrator) ah5Var2.getParentActivity().getSystemService("vibrator");
                                if (vibrator != null) {
                                    vibrator.vibrate(200L);
                                }
                                pl.B3(ah5Var2.c);
                                break;
                            }
                        }
                        break;
                }
            }
        });
        this.S = new u89(R.raw.camera, pl.M(60.0f), pl.M(60.0f), false, null);
        ej1 ej1Var = new ej1(b3, context, this);
        this.f = ej1Var;
        ej1Var.setScaleType(ImageView.ScaleType.CENTER);
        this.f.setAnimation(this.S);
        this.f.setEnabled(false);
        this.f.setClickable(false);
        this.f.setPadding(pl.M(0.0f), 0, 0, pl.M(1.0f));
        FrameLayout frameLayout4 = this.s;
        ej1 ej1Var2 = this.f;
        boolean z3 = ag6.a0;
        frameLayout4.addView(ej1Var2, j0f.d(64, 64.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : 15.0f, 16.0f, z3 ? 15.0f : 0.0f, 16.0f));
        fj1 fj1Var = new fj1(this, context, b);
        this.n = fj1Var;
        fj1Var.setSize(pl.M(30.0f));
        this.n.setProgressColor(-1);
        this.n.setNoProgress(false);
        FrameLayout frameLayout5 = this.s;
        fj1 fj1Var2 = this.n;
        boolean z4 = ag6.a0;
        frameLayout5.addView(fj1Var2, j0f.d(64, 64.0f, (z4 ? 5 : 3) | 48, z4 ? 0.0f : 16.0f, 16.0f, z4 ? 16.0f : 0.0f, 16.0f));
        e0(false, false);
        pw3 pw3Var2 = new pw3(context, hz0Var, this, 0, false, null);
        this.c = pw3Var2;
        pw3Var2.setHint(ag6.M0((i3 == 0 || i3 == 4 || i3 == 5) ? 2131751079 : 2131751078, null));
        String str = this.P;
        if (str != null) {
            this.c.setText(str);
            pw3 pw3Var3 = this.c;
            pw3Var3.setSelection(pw3Var3.getText().length());
            this.P = null;
        }
        TLRPC.User f = getUserConfig().f();
        int size = this.L.size() + 1;
        if (size >= 2 && size <= 5 && TextUtils.isEmpty(this.c.getText())) {
            String str2 = "";
            try {
            } catch (Exception e) {
                ef4.g(e, true);
            }
            if (size == 2) {
                str2 = ag6.a0("GroupCreateMembersTwo", null, 2131749196, f.first_name, c0(0));
            } else if (size == 3) {
                str2 = ag6.a0("GroupCreateMembersThree", null, 2131749197, f.first_name, c0(0), c0(1));
            } else if (size != 4) {
                if (size == 5) {
                    str2 = ag6.a0("GroupCreateMembersFive", null, 2131749199, f.first_name, c0(0), c0(1), c0(2), c0(3));
                }
                if (!TextUtils.isEmpty(str2)) {
                    this.c.setText(str2);
                    pw3 pw3Var4 = this.c;
                    pw3Var4.A(0, pw3Var4.getText().length());
                }
            } else {
                str2 = ag6.a0("GroupCreateMembersFour", null, 2131749198, f.first_name, c0(0), c0(1), c0(2));
            }
            if (!TextUtils.isEmpty(str2)) {
            }
        }
        this.c.setFilters(new InputFilter[]{new InputFilter.LengthFilter(100)});
        FrameLayout frameLayout6 = this.s;
        pw3 pw3Var5 = this.c;
        boolean z5 = ag6.a0;
        frameLayout6.addView(pw3Var5, j0f.d(-1, -2.0f, 16, z5 ? 5.0f : 96.0f, 0.0f, z5 ? 96.0f : 5.0f, 0.0f));
        td9 td9Var = new td9(context, null);
        this.b = td9Var;
        td9Var.x1();
        this.Y = new wg4(1, this.b);
        td9 td9Var2 = this.b;
        yg5 yg5Var = new yg5(this, context);
        this.a = yg5Var;
        td9Var2.setAdapter(yg5Var);
        this.b.setLayoutManager(this.Y);
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setVerticalScrollbarPosition(ag6.a0 ? 1 : 2);
        zvbVar.addView(this.b, j0f.o(-1, -1));
        this.b.setOnScrollListener(new hq2(this, (byte) 19));
        this.b.setOnItemClickListener(new wg5(this));
        at4 at4Var = new at4(this.resourceProvider, context, false);
        this.w = at4Var;
        du9.d(at4Var);
        hz0Var.addView(this.w, at4.b());
        this.w.setOnClickListener(new View.OnClickListener(this) { // from class: vg5
            public final /* synthetic */ ah5 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (b) {
                    case 0:
                        ah5 ah5Var = this.b;
                        ah5Var.O.n(ah5Var.E != null, new xc5(ah5Var, (byte) 8), new o1(ah5Var, (byte) 24), 0);
                        ah5Var.S.I(0);
                        ah5Var.S.L(43);
                        ah5Var.f.d();
                        break;
                    default:
                        ah5 ah5Var2 = this.b;
                        if (!ah5Var2.N) {
                            if (ah5Var2.c.a.length() != 0) {
                                ah5Var2.N = true;
                                pl.v1(ah5Var2.c);
                                ah5Var2.c.setEnabled(false);
                                if (!ah5Var2.O.g()) {
                                    at4 at4Var2 = ah5Var2.w;
                                    if (at4Var2 != null) {
                                        at4Var2.f(true, true);
                                    }
                                    ah5Var2.W = ah5Var2.getMessagesController().S(ah5Var2.c.getText().toString(), ah5Var2.L, null, ah5Var2.Q, ah5Var2.T, ah5Var2.V, ah5Var2.U, ah5Var2.X, ah5Var2);
                                    break;
                                } else {
                                    ah5Var2.M = true;
                                    break;
                                }
                            } else {
                                Vibrator vibrator = (Vibrator) ah5Var2.getParentActivity().getSystemService("vibrator");
                                if (vibrator != null) {
                                    vibrator.vibrate(200L);
                                }
                                pl.B3(ah5Var2.c);
                                break;
                            }
                        }
                        break;
                }
            }
        });
        this.w.setContentDescription(ag6.M0(2131751311, null));
        this.w.c.setImageResource(R.drawable.checkbig);
        return this.fragmentView;
    }

    @Override // as5
    public final boolean d() {
        return true;
    }

    public final /* synthetic */ void d0(ArrayList arrayList, ArrayList arrayList2, CountDownLatch countDownLatch) {
        arrayList.addAll(ak7.a0(this.currentAccount).k0(arrayList2));
        countDownLatch.countDown();
    }

    @Override // nt7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == 2) {
            if (this.b != null) {
                int intValue = ((Integer) objArr[0]).intValue();
                int i3 = kh7.u5;
                if ((intValue & 2) == 0 && (intValue & 1) == 0 && (intValue & 4) == 0) {
                    return;
                }
                int childCount = this.b.getChildCount();
                for (int i4 = 0; i4 < childCount; i4++) {
                    View childAt = this.b.getChildAt(i4);
                    if (childAt instanceof dh5) {
                        ((dh5) childAt).f(intValue);
                    }
                }
                return;
            }
            return;
        }
        if (i == rt7.U) {
            this.W = 0;
            this.N = false;
            at4 at4Var = this.w;
            if (at4Var != null) {
                at4Var.f(false, true);
            }
            pw3 pw3Var = this.c;
            if (pw3Var != null) {
                pw3Var.setEnabled(true);
                return;
            }
            return;
        }
        if (i == rt7.T) {
            this.W = 0;
            long longValue = ((Long) objArr[0]).longValue();
            zg5 zg5Var = this.Z;
            if (zg5Var != null) {
                zg5Var.a(this, longValue);
            } else {
                rt7.f(this.currentAccount).k(rt7.s, new Object[0]);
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
        this.h.addListener(new ki4((byte) 6, this, z));
        this.h.start();
    }

    @Override // as5
    public final pj8 getCloseIntoObject() {
        return null;
    }

    @Override // as5
    public final String getInitialSearchString() {
        return this.c.getText().toString();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new lwb(this.b, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.l7));
        arrayList.add(new lwb(this.b, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.m7));
        arrayList.add(new lwb(this.b, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.n7));
        arrayList.add(new lwb(this.c, TLObject.FLAG_23, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.Oi));
        arrayList.add(new lwb(this.c, 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.Pi));
        arrayList.add(new lwb(this.c, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.k6));
        arrayList.add(new lwb(this.c, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.l6));
        arrayList.add(new lwb(this.b, 4, new Class[]{dh5.class}, new String[]{"textView"}, (Drawable[]) null, (kwb) null, lvb.Ri));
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
        pw3 pw3Var = this.c;
        if (pw3Var == null || !pw3Var.e) {
            return super.onBackPressed(z);
        }
        if (!z) {
            return false;
        }
        pw3Var.m(true);
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        ah5 ah5Var;
        rt7.f(this.currentAccount).b(this, 2);
        rt7.f(this.currentAccount).b(this, rt7.T);
        rt7.f(this.currentAccount).b(this, rt7.U);
        bs5 bs5Var = new bs5(2, true, true);
        this.O = bs5Var;
        bs5Var.a = this;
        bs5Var.b = this;
        long[] longArray = getArguments().getLongArray("result");
        if (longArray != null) {
            this.L = new ArrayList(longArray.length);
            int i = 0;
            while (i < longArray.length) {
                i = iwe.c(i, 1, longArray[i], this.L);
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
            ah5Var = this;
        } else {
            CountDownLatch countDownLatch = new CountDownLatch(1);
            ArrayList arrayList2 = new ArrayList();
            ah5Var = this;
            ak7.a0(this.currentAccount).a.b(new ia5(ah5Var, arrayList2, arrayList, countDownLatch, (byte) 4));
            try {
                countDownLatch.await();
            } catch (Exception e) {
                ef4.g(e, true);
            }
            if (arrayList.size() != arrayList2.size() || arrayList2.isEmpty()) {
                return false;
            }
            int size = arrayList2.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList2.get(i3);
                i3++;
                ah5Var.getMessagesController().j4((TLRPC.User) obj, true, false);
            }
        }
        ah5Var.X = ah5Var.getUserConfig().q0 * 60;
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        rt7.f(this.currentAccount).n(this, 2);
        rt7.f(this.currentAccount).n(this, rt7.T);
        rt7.f(this.currentAccount).n(this, rt7.U);
        this.O.c();
        if (this.W != 0) {
            ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.W, true);
        }
        pw3 pw3Var = this.c;
        if (pw3Var != null) {
            pw3Var.q();
        }
        pl.A2(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        pw3 pw3Var = this.c;
        if (pw3Var != null) {
            pw3Var.u();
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
        pw3 pw3Var = this.c;
        if (pw3Var != null) {
            pw3Var.v();
        }
        yg5 yg5Var = this.a;
        if (yg5Var != null) {
            yg5Var.f();
        }
        this.O.k();
        pl.X2(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            at4 at4Var = this.w;
            if (at4Var != null) {
                at4Var.updateColors();
            }
        } catch (Exception e) {
            ef4.g(e, true);
        }
        try {
            td9 td9Var = this.b;
            if (td9Var != null) {
                td9Var.D1();
                if (this.b.getFastScroll() != null) {
                    this.b.getFastScroll().invalidate();
                }
            }
            pw3 pw3Var = this.c;
            if (pw3Var == null || pw3Var.getEditText() == null) {
                return;
            }
            this.c.getEditText().setCursorColor(getThemedColor(lvb.G6));
            this.c.getEditText().v(getThemedColor(lvb.k6), getThemedColor(lvb.l6), getThemedColor(lvb.p7));
        } catch (Exception e2) {
            ef4.g(e2, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z) {
            pw3 pw3Var = this.c;
            iw3 iw3Var = pw3Var.a;
            iw3Var.requestFocus();
            ow3 ow3Var = pw3Var.Q;
            if (ow3Var != null) {
                ((w22) ((ghd) ow3Var).a).v(iw3Var);
            } else {
                pl.G3(iw3Var);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void restoreSelfArgs(Bundle bundle) {
        bs5 bs5Var = this.O;
        if (bs5Var != null) {
            bs5Var.f = bundle.getString("path");
        }
        String string = bundle.getString("nameTextView");
        if (string != null) {
            pw3 pw3Var = this.c;
            if (pw3Var != null) {
                pw3Var.setText(string);
            } else {
                this.P = string;
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void saveSelfArgs(Bundle bundle) {
        String str;
        bs5 bs5Var = this.O;
        if (bs5Var != null && (str = bs5Var.f) != null) {
            bundle.putString("path", str);
        }
        pw3 pw3Var = this.c;
        if (pw3Var != null) {
            String obj = pw3Var.getText().toString();
            if (obj.length() != 0) {
                bundle.putString("nameTextView", obj);
            }
        }
    }

    @Override // as5
    public final boolean x() {
        return false;
    }

    @Override // as5
    public final void U() {
    }
}
